import type { Effect } from '../api/schemas';

/** How a magic card reads at a glance; derived from its printed effects (see magicTone). */
export type MagicTone = 'boon' | 'hex' | 'ward' | 'warp';

/** How a magic card is drawn: its tone and, for single-stat effects, the stat it changes. */
export interface MagicLook {
  readonly tone: MagicTone;
  readonly stat: 'ATTACK' | 'DEFENSE' | 'SPEED' | null;
}

export const TONE_COLORS: Record<MagicTone, { a: string; b: string; glow: string }> = {
  boon: { a: '#f0cd85', b: '#2fa56f', glow: '#fff1cf' },
  hex: { a: '#e0475b', b: '#5b1d6e', glow: '#ffb3c1' },
  ward: { a: '#9fe6ff', b: '#3a5f9e', glow: '#e8fbff' },
  warp: { a: '#7cf0e0', b: '#8b3fd9', glow: '#e0fffb' },
};

/** How a magic card reads at a glance, from its printed effects. Presentation only. */
export function toneOf(effects: readonly Effect[]): MagicTone {
  if (effects.some((e) => e.kind === 'SHIELD')) {
    return 'ward';
  }
  if (effects.some((e) => e.kind === 'SWAP')) {
    return 'warp';
  }
  return effects.some((e) => e.target === 'OPPONENT' || (e.amount ?? 0) < 0) ? 'hex' : 'boon';
}

/** Tone and, for a single-stat card, the stat it changes. */
export function lookOf(effects: readonly Effect[]): MagicLook {
  const stats = new Set(
    effects.flatMap((e) => (e.kind === 'STAT_CHANGE' && e.stat !== undefined ? [e.stat] : [])),
  );
  const [only] = stats;
  return { tone: toneOf(effects), stat: stats.size === 1 && only !== undefined ? only : null };
}

/** The look of a card whose printed effects this client does not know. */
export const NEUTRAL_LOOK: MagicLook = { tone: 'boon', stat: null };
