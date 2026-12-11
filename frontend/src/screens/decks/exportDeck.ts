import { exportDeck, exportFileName } from '../../decks/deckFile';
import type { SavedDeck } from '../../decks/deckStore';

/** Saves the deck's export as a file download. Returns false where the browser cannot. */
export function downloadDeck(deck: SavedDeck): boolean {
  if (typeof URL.createObjectURL !== 'function') {
    return false;
  }
  const url = URL.createObjectURL(new Blob([exportDeck(deck)], { type: 'application/json' }));
  const link = document.createElement('a');
  link.href = url;
  link.download = exportFileName(deck.name);
  document.body.append(link);
  link.click();
  link.remove();
  setTimeout(() => {
    URL.revokeObjectURL(url);
  }, 0);
  return true;
}

/** Copies the deck's export text. Returns false where the clipboard is unavailable. */
export async function copyDeck(deck: SavedDeck): Promise<boolean> {
  try {
    await navigator.clipboard.writeText(exportDeck(deck));
    return true;
  } catch {
    return false;
  }
}
