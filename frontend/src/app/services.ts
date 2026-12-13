import { QueryClient } from '@tanstack/react-query';

import { createApiClient, type ApiClient } from '../api/client';
import { failureAction } from '../api/problems';
import type { MatchView } from '../api/schemas';
import { DECKS_KEY, DeckStore } from '../decks/deckStore';
import { PresentationStore } from '../duel/presentationQueue';
import { createCommandRunner, type CommandRunner } from '../match/commands';
import { acceptView, matchQueryKey } from '../match/viewOrdering';
import { ArenaRunIndex, type ArenaDeps } from '../session/arenaSession';
import { CredentialStore } from '../session/credentialStore';
import { MatchIndex } from '../session/matchIndex';
import { PendingCreationStore } from '../session/pendingCreation';
import { defaultStore, forgetEverything, type KeyValueStore } from '../session/storage';
import { defaultLocks, type LockRunner } from '../session/tabLock';
import { SETTINGS_KEY } from '../settings/presentationSettings';
import type { CreationDeps } from '../session/createMatch';

/** Everything the screens need to talk to the backend and the browser's storage. */
export interface Services {
  readonly api: ApiClient;
  readonly store: KeyValueStore;
  readonly credentials: CredentialStore;
  readonly index: MatchIndex;
  readonly pending: PendingCreationStore;
  /** E6: the player's saved decks (browser storage until accounts exist). */
  readonly decks: DeckStore;
  /** Which resolved duels this browser has already presented (presentation state only). */
  readonly presentation: PresentationStore;
  readonly locks: LockRunner;
  readonly queryClient: QueryClient;
  readonly commands: CommandRunner;
  /** Stores a server view unless a newer one is cached, and updates the local match index. */
  readonly acceptView: (view: MatchView) => MatchView;
  readonly creation: CreationDeps;
  /** E9: this browser's Draft Arena runs and what the arena flows need. */
  readonly runs: ArenaRunIndex;
  readonly arena: ArenaDeps;
  /** Removes one match's token, candidates, index entry, replay marker and cached view. */
  readonly forgetMatch: (matchId: string) => void;
  /**
   * Removes every stored ArcClash match, credential and unfinished creation from this browser.
   * Presentation preferences (motion, replay speed) and saved decks are kept.
   */
  readonly forgetAll: () => void;
}

const MAX_QUERY_RETRIES = 4;

export function createQueryClient(): QueryClient {
  return new QueryClient({
    defaultOptions: {
      queries: {
        // Only transient failures are retried; a rejected token or a contract mismatch is final.
        retry: (count, error) => count < MAX_QUERY_RETRIES && failureAction(error) === 'retry',
        refetchOnWindowFocus: true,
        refetchOnReconnect: true,
        staleTime: 2_000,
      },
      mutations: { retry: false },
    },
  });
}

export interface ServiceOverrides {
  readonly api?: ApiClient;
  readonly store?: KeyValueStore;
  readonly locks?: LockRunner;
  readonly queryClient?: QueryClient;
}

export function createServices(overrides: ServiceOverrides = {}): Services {
  const api = overrides.api ?? createApiClient();
  const store = overrides.store ?? defaultStore();
  const credentials = new CredentialStore(store);
  const index = new MatchIndex(store);
  const pending = new PendingCreationStore(store);
  const decks = new DeckStore(store);
  const presentation = new PresentationStore(store);
  const runs = new ArenaRunIndex(store);
  const locks = overrides.locks ?? defaultLocks(store);
  const queryClient = overrides.queryClient ?? createQueryClient();

  const accept = (view: MatchView): MatchView => {
    const kept = acceptView(queryClient, view);
    index.record(kept);
    return kept;
  };

  return {
    api,
    store,
    credentials,
    index,
    pending,
    decks,
    presentation,
    locks,
    queryClient,
    commands: createCommandRunner({ api, token: (id) => credentials.token(id), onView: accept }),
    acceptView: accept,
    creation: { api, credentials, index, pending, lock: locks },
    runs,
    arena: { api, store, credentials, runs, lock: locks },
    forgetMatch(matchId) {
      credentials.forget(matchId);
      index.remove(matchId);
      presentation.forget(matchId);
      queryClient.removeQueries({ queryKey: matchQueryKey(matchId) });
    },
    forgetAll() {
      const kept = store.keys().filter((key) => key === SETTINGS_KEY || key.startsWith(DECKS_KEY));
      forgetEverything(store, kept);
      queryClient.clear();
    },
  };
}
