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
