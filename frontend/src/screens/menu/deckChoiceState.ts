import type { DeckIds } from '../../api/deckSchemas';

export const READY_MADE = 'ready-made';

/** What the player chose: the pack's ready-made deck, or a saved deck the server accepted. */
export type DeckChoiceState =
  | { readonly kind: 'ready-made' }
  | { readonly kind: 'custom'; readonly deck: DeckIds }
  | { readonly kind: 'blocked' };
