import { keepPreviousData, useQuery } from '@tanstack/react-query';
import { useEffect, useMemo, useState, useSyncExternalStore } from 'react';

import type { Collection, DeckAnalysisResponse, DeckIds, DeckValidation } from '../api/deckSchemas';
import { useServices } from '../app/servicesContext';
import { DECKS_KEY, type SavedDeck } from './deckStore';

/** Every saved deck of this browser, kept current across edits and other tabs. */
export function useDecks(): SavedDeck[] {
  const { decks } = useServices();
  const raw = useSyncExternalStore(
    (onChange) => {
      const unsubscribe = decks.subscribe(onChange);
      const onStorage = (event: StorageEvent) => {
        if (event.key === null || event.key === DECKS_KEY) {
          onChange();
        }
      };
      window.addEventListener('storage', onStorage);
      return () => {
        unsubscribe();
        window.removeEventListener('storage', onStorage);
      };
    },
    () => decks.snapshot(),
  );
  // `raw` is the stored text: the list is re-read only when it changed.
  // eslint-disable-next-line react-hooks/exhaustive-deps
  return useMemo(() => decks.list(), [decks, raw]);
}

export function useDeck(id: string | undefined): SavedDeck | null {
  const decks = useDecks();
  return decks.find((d) => d.id === id) ?? null;
}

/** The collection of a ruleset that accepts custom decks; `null` data when it is not offered. */
export function useCollection(ruleset: string | null) {
  const { api } = useServices();
  return useQuery<Collection | null>({
    queryKey: ['deck-collection', ruleset],
    queryFn: async () => (ruleset === null ? null : ((await api.getCollection?.(ruleset)) ?? null)),
    enabled: ruleset !== null,
    staleTime: 60_000,
  });
}

/** The value after it stopped changing for `delayMs`: one request per burst of edits. */
export function useDebounced<T>(value: T, delayMs: number): T {
  const [settled, setSettled] = useState(value);
  useEffect(() => {
    const timer = setTimeout(() => {
      setSettled(value);
    }, delayMs);
    return () => {
      clearTimeout(timer);
    };
  }, [value, delayMs]);
  return settled;
}

const deckKey = (deck: DeckIds) => `${deck.characterIds.join(',')}|${deck.magicIds.join(',')}`;

/**
 * The server's validation and analysis of a deck. The previous answer stays on screen while the
 * player edits; `current` says whether the answer is for the deck as it is now.
 */
export function useDeckAnalysis(ruleset: string | null, deck: DeckIds | null) {
  const { api } = useServices();
  const key = deck === null ? null : deckKey(deck);
  const settledKey = useDebounced(key, 250);
  const settledDeck = useMemo(() => deck, [settledKey]); // eslint-disable-line react-hooks/exhaustive-deps
  const query = useQuery<DeckAnalysisResponse>({
    queryKey: ['deck-analysis', ruleset, settledKey],
    queryFn: () => {
      if (ruleset === null || settledDeck === null || api.analyseDeck === undefined) {
        throw new Error('no deck to analyse');
      }
      return api.analyseDeck({ ruleset, ...settledDeck });
    },
    enabled: ruleset !== null && settledDeck !== null && api.analyseDeck !== undefined,
    placeholderData: keepPreviousData,
    staleTime: 60_000,
  });
  return { ...query, current: key === settledKey && query.isSuccess && !query.isPlaceholderData };
}

/** The server's verdict on a saved deck, for choosing it before a match. */
export function useDeckValidation(deck: SavedDeck | null) {
  const { api } = useServices();
  return useQuery<DeckValidation>({
    queryKey: ['deck-validation', deck?.rulesetVersion, deck === null ? null : deckKey(deck)],
    queryFn: () => {
      if (deck === null || api.validateDeck === undefined) {
        throw new Error('no deck to validate');
      }
      return api.validateDeck({
        ruleset: deck.rulesetVersion,
        characterIds: deck.characterIds,
        magicIds: deck.magicIds,
      });
    },
    enabled: deck !== null && api.validateDeck !== undefined,
    staleTime: 30_000,
  });
}
