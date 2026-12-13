import type { ApiClient, CpuOpponentChoice } from '../api/client';
import type { DeckIds } from '../api/deckSchemas';
import { ApiError, problemCode } from '../api/errors';
import { failureAction } from '../api/problems';
import type { MatchMode, MatchView } from '../api/schemas';
import type { CredentialStore } from './credentialStore';
import { newIdempotencyKey, randomId } from './idempotency';
import type { MatchIndex } from './matchIndex';
import type { PendingCreation, PendingCreationStore } from './pendingCreation';
import type { LockRunner } from './tabLock';

export const CREATION_LOCK = 'arcclash-match-creation';

/** E6: refusals of a custom deck, whose fixed server texts say what to fix. */
const DECK_PROBLEMS = new Set([
  'deck-size',
  'duplicate-card',
  'unknown-card',
  'custom-deck-unsupported',
  'cpu-options-unsupported',
  'cpu-option-unknown',
]);

export interface CreationDeps {
  readonly api: ApiClient;
  readonly credentials: CredentialStore;
  readonly index: MatchIndex;
  readonly pending: PendingCreationStore;
  readonly lock: LockRunner;
  readonly newKey?: () => string;
  readonly newAttemptId?: () => string;
  readonly sleep?: (ms: number) => Promise<void>;
  readonly now?: () => number;
  /** Backoff between transient failures; its length bounds the retries. */
  readonly backoffMs?: readonly number[];
}

export interface CreatedMatchResult {
  readonly matchId: string;
  readonly view: MatchView;
}

export type CreationFailure =
  /** The server is unreachable or failing; the pending creation is kept and resumes later. */
  | 'unavailable'
  /** The server no longer replays this creation and no stored token works; start a new match. */
  | 'unrecoverable'
  /** The server rejected the request itself (a client bug); nothing is kept. */
  | 'rejected';

export class CreationError extends Error {
  readonly reason: CreationFailure;

  /** @param detail a fixed, client-safe server text that says why (E6: a refused deck) */
  constructor(reason: CreationFailure, detail?: string) {
    super(
      reason === 'unavailable'
        ? 'The server could not be reached. Your new match will be recovered when you try again.'
        : reason === 'unrecoverable'
          ? 'This match could not be recovered. Please start a new match.'
          : (detail ?? 'The server rejected the new match.'),
    );
    this.name = 'CreationError';
    this.reason = reason;
  }
}

const DEFAULT_BACKOFF = [250, 500, 1000, 2000, 4000];
const realSleep = (ms: number) => new Promise<void>((resolve) => setTimeout(resolve, ms));

/**
 * Creates a Quick Duel, or finishes the creation already in progress (after a crash, a lost
 * response or in another tab). One creation runs at a time across tabs (see tabLock).
 */
export function createMatch(
  deps: CreationDeps,
  mode: MatchMode = 'QUICK_DUEL',
  /** E4: a local development pack id; absent for Standard content. */
  developmentPack?: string,
  /** E6: the player's custom deck for the development pack; absent for its ready-made deck. */
  deck?: DeckIds,
  /** E7: the CPU opponent for the development pack; absent for the development CPU. */
  cpu?: CpuOpponentChoice,
): Promise<CreatedMatchResult> {
  return deps.lock(CREATION_LOCK, async () => {
    const body: PendingCreation['body'] =
      developmentPack === undefined
        ? { mode }
        : {
            mode,
            developmentPack,
            ...(deck === undefined
              ? {}
              : { deck: { characterIds: [...deck.characterIds], magicIds: [...deck.magicIds] } }),
            ...(cpu === undefined
              ? {}
              : {
                  cpu: { difficulty: cpu.difficulty, personality: cpu.personality, deck: cpu.deck },
                }),
          };
    const result = await run(deps, body);
    if (result === null) {
      throw new CreationError('unavailable');
    }
    return result;
  });
}

/** Finishes a creation left unfinished by a crash or closed tab. `null` when there is none. */
export async function resumePendingCreation(
  deps: CreationDeps,
): Promise<CreatedMatchResult | null> {
  if (deps.pending.read() === null) {
    return null;
  }
  return deps.lock(CREATION_LOCK, () => run(deps, null));
}

type Confirmation =
  | { readonly kind: 'confirmed'; readonly token: string; readonly view: MatchView }
  | { readonly kind: 'no-valid-token' }
  | { readonly kind: 'transient' };

/**
 * Tries every token stored for the match. A token superseded by a later creation retry gets
 * `404 match-not-found` without side effects; the valid one returns the view and, as the token's
 * first use, ends the server's creation replay window.
 */
async function confirm(deps: CreationDeps, matchId: string): Promise<Confirmation> {
  for (const token of deps.credentials.tokensToTry(matchId)) {
    try {
      const view = await deps.api.getView(matchId, token);
      return { kind: 'confirmed', token, view };
    } catch (error) {
      const action = failureAction(error);
      if (action === 'retry') {
        return { kind: 'transient' };
      }
      if (action !== 'lost-access') {
        throw error;
      }
    }
  }
  return { kind: 'no-valid-token' };
}

async function run(
  deps: CreationDeps,
  body: PendingCreation['body'] | null,
): Promise<CreatedMatchResult | null> {
  const sleep = deps.sleep ?? realSleep;
  const now = deps.now ?? Date.now;
  const backoff = deps.backoffMs ?? DEFAULT_BACKOFF;

  let pending: PendingCreation | null = deps.pending.read();
  if (pending === null) {
    if (body === null) {
      return null;
    }
    // Written before the first request: if the tab dies mid-request, the next start resumes
    // with the same key and body, so a request the server already processed is replayed.
    pending = { key: (deps.newKey ?? newIdempotencyKey)(), body, startedAt: now() };
    deps.pending.write(pending);
  }

  let transientFailures = 0;
  const transient = async (): Promise<void> => {
    const delay = backoff[transientFailures];
    transientFailures++;
    if (delay === undefined) {
      throw new CreationError('unavailable');
    }
    await sleep(delay);
  };

  for (;;) {
    if (pending.matchId !== undefined) {
      const confirmation = await confirm(deps, pending.matchId);
      if (confirmation.kind === 'confirmed') {
        return finish(deps, pending, confirmation.token, confirmation.view);
      }
      if (confirmation.kind === 'transient') {
        await transient();
        continue;
      }
      // Every stored token was superseded: ask the server again with the same key and body.
    }

    let created;
    try {
      created = await deps.api.createMatch(pending.body, pending.key);
    } catch (error) {
      if (failureAction(error) === 'retry') {
        await transient();
        continue;
      }
      if (problemCode(error) === 'creation-replay-expired') {
        // The token was used (perhaps by another tab), the window passed or a pick was made.
        if (pending.matchId !== undefined) {
          const late = await confirm(deps, pending.matchId);
          if (late.kind === 'confirmed') {
            return finish(deps, pending, late.token, late.view);
          }
        }
        deps.pending.clear(pending.key);
        throw new CreationError('unrecoverable');
      }
      if (error instanceof ApiError) {
        deps.pending.clear(pending.key);
        const code = problemCode(error);
        throw new CreationError(
          'rejected',
          code !== null && DECK_PROBLEMS.has(code) && error.failure.kind === 'problem'
            ? error.failure.detail
            : undefined,
        );
      }
      throw error;
    }

    const { matchId, participantToken, match } = created.response;
    deps.credentials.saveCandidate(matchId, (deps.newAttemptId ?? randomId)(), participantToken);
    deps.index.record(match);
    if (pending.matchId !== matchId) {
      pending = { ...pending, matchId };
      deps.pending.write(pending);
    }
  }
}

function finish(
  deps: CreationDeps,
  pending: PendingCreation,
  token: string,
  view: MatchView,
): CreatedMatchResult {
  deps.credentials.confirm(view.matchId, token);
  deps.index.record(view);
  // The key is a credential until now; it is never needed again.
  deps.pending.clear(pending.key);
  return { matchId: view.matchId, view };
}
