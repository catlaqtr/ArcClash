import type { ApiClient, MatchCommand } from '../api/client';
import { ApiError } from '../api/errors';
import { failureAction } from '../api/problems';
import type { MatchView } from '../api/schemas';

export type CommandOutcome =
  /** The command took effect (or was an identical replay); `view` is the server's answer. */
  | { readonly kind: 'applied'; readonly view: MatchView }
  /** The client was out of date (stale position, wrong phase, already submitted): reloaded. */
  | { readonly kind: 'refetched'; readonly view: MatchView }
  /** The match is over. */
  | { readonly kind: 'finished'; readonly view: MatchView }
  /** A rule violation the UI should have prevented; `detail` is the server's fixed text. */
  | { readonly kind: 'rule-violation'; readonly detail: string; readonly view: MatchView }
  /** The stored token no longer opens the match. */
  | { readonly kind: 'lost-access' };

export class CommandInFlightError extends Error {
  constructor() {
    super('Another action for this match is still being sent.');
    this.name = 'CommandInFlightError';
  }
}

export interface CommandRunnerDeps {
  readonly api: ApiClient;
  /** The match's confirmed token, or null. Never logged or shown. */
  readonly token: (matchId: string) => string | null;
  /** Receives every view the server returns (keeps the newest by version). */
  readonly onView: (view: MatchView) => void;
  readonly sleep?: (ms: number) => Promise<void>;
  /** Backoff for transient failures (network, 5xx, concurrent-update); its length bounds retries. */
  readonly backoffMs?: readonly number[];
}

const DEFAULT_BACKOFF = [300, 600, 1200, 2400, 4800];
const realSleep = (ms: number) => new Promise<void>((resolve) => setTimeout(resolve, ms));

/**
 * Sends gameplay commands with at most one in flight per match. Commands name their position
 * (set, pick or duel), so resending after a transient failure is a safe server-side replay that
 * never applies twice. A second, different command while one is in flight is refused (the UI
 * disables its controls meanwhile); an identical one shares the in-flight request.
 */
export function createCommandRunner(deps: CommandRunnerDeps) {
  const sleep = deps.sleep ?? realSleep;
  const backoff = deps.backoffMs ?? DEFAULT_BACKOFF;
  const inFlight = new Map<string, { signature: string; promise: Promise<CommandOutcome> }>();

  async function refetch(matchId: string, token: string): Promise<MatchView> {
    for (let attempt = 0; ; attempt++) {
      try {
        const view = await deps.api.getView(matchId, token);
        deps.onView(view);
        return view;
      } catch (error) {
        const delay = backoff[attempt];
        if (failureAction(error) !== 'retry' || delay === undefined) {
          throw error;
        }
        await sleep(delay);
      }
    }
  }

  async function execute(matchId: string, command: MatchCommand): Promise<CommandOutcome> {
    const token = deps.token(matchId);
    if (token === null) {
      return { kind: 'lost-access' };
    }
    for (let attempt = 0; ; attempt++) {
      try {
        const view = await deps.api.sendCommand(matchId, token, command);
        deps.onView(view);
        return { kind: 'applied', view };
      } catch (error) {
        const action = failureAction(error);
        switch (action) {
          case 'retry': {
            const delay = backoff[attempt];
            if (delay === undefined) {
              throw error;
            }
            await sleep(delay);
            continue;
          }
          case 'refetch':
            return { kind: 'refetched', view: await refetch(matchId, token) };
          case 'finished':
            return { kind: 'finished', view: await refetch(matchId, token) };
          case 'rule-violation':
            return {
              kind: 'rule-violation',
              detail: error instanceof ApiError ? error.message : 'The action was not allowed.',
              view: await refetch(matchId, token),
            };
          case 'lost-access':
            return { kind: 'lost-access' };
          case 'fatal':
            throw error;
        }
      }
    }
  }

  return {
    isBusy(matchId: string): boolean {
      return inFlight.has(matchId);
    },
    run(matchId: string, command: MatchCommand): Promise<CommandOutcome> {
      const signature = JSON.stringify(command);
      const current = inFlight.get(matchId);
      if (current !== undefined) {
        if (current.signature === signature) {
          return current.promise;
        }
        return Promise.reject(new CommandInFlightError());
      }
      const promise = execute(matchId, command).finally(() => {
        inFlight.delete(matchId);
      });
      inFlight.set(matchId, { signature, promise });
      return promise;
    },
  };
}

export type CommandRunner = ReturnType<typeof createCommandRunner>;
