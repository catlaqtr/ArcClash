import type { ArenaView } from '../api/arenaSchemas';

const capitalized = (text: string) => text.charAt(0).toUpperCase() + text.slice(1);

/** E9 (specification 13.4, PROVISIONAL): the difficulty before each win count, for the intro. */
export const DIFFICULTY_STEPS: readonly { readonly wins: string; readonly difficulty: string }[] = [
  { wins: '0–1 wins', difficulty: 'Easy' },
  { wins: '2–3 wins', difficulty: 'Normal' },
  { wins: '4–5 wins', difficulty: 'Hard' },
  { wins: '6 wins', difficulty: 'Expert' },
];

export function difficultyLabel(id: string): string {
  return capitalized(id);
}

export function personalityLabel(id: string | null): string {
  return id === null ? 'Hidden until the encounter ends' : capitalized(id);
}

export function endReasonText(run: ArenaView): string {
  switch (run.endReason) {
    case 'SEVEN_WINS':
      return `Seven wins: the run is complete at ${run.wins.toString()}–${run.losses.toString()}.`;
    case 'THREE_LOSSES':
      return `Three losses: the run ended at ${run.wins.toString()}–${run.losses.toString()}.`;
    case 'ABANDONED':
      return `You abandoned the run at ${run.wins.toString()}–${run.losses.toString()}.`;
    case null:
      return '';
  }
}

/** The name a copied deck gets in the deck builder (renamable there). */
export function copiedDeckName(run: ArenaView, createdAt: Date): string {
  const day = createdAt.toISOString().slice(0, 10);
  return `Arena deck ${run.wins.toString()}–${run.losses.toString()} (${day})`;
}
