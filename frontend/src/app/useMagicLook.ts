import { useCallback } from 'react';

import { lookOf, NEUTRAL_LOOK, type MagicLook } from '../art/magicTone';
import { useContent } from './useContent';

/**
 * How to draw a magic card (rune colour and stat badge). Decoration only: the match view gives a
 * card's name and printed text but not its effect list, so the tint comes from the public content
 * and falls back to a neutral look for a card it does not list. Rules text always comes from the
 * match view.
 */
export function useMagicLook(): (magicId: string) => MagicLook {
  const content = useContent();
  const magic = content.data?.magic;
  return useCallback(
    (magicId: string) => {
      const card = magic?.find((m) => m.id === magicId);
      return card === undefined ? NEUTRAL_LOOK : lookOf(card.effects);
    },
    [magic],
  );
}
