/** Presentation metadata for the factions the content defines. Unknown factions fall back. */
export type FactionKey = 'Ninja' | 'Pirate' | 'Knight' | 'Mage';

/** The order in which the four factions are presented everywhere. */
export const FACTION_ORDER: readonly FactionKey[] = ['Ninja', 'Pirate', 'Knight', 'Mage'];

export interface FactionStyle {
  readonly key: FactionKey | 'Neutral';
  readonly label: string;
  readonly motto: string;
  /** Hex values for SVG gradients drawn outside a CSS scope (kept in sync with tokens.css). */
  readonly colors: {
    primary: string;
    secondary: string;
    deep: string;
    glow: string;
    metal: string;
  };
}

export const FACTION_STYLES: Record<FactionKey, FactionStyle> = {
  Ninja: {
    key: 'Ninja',
    label: 'Ninja',
    motto: 'Swift as the moonlit blade',
    colors: {
      primary: '#8b5cf6',
      secondary: '#5b2a86',
      deep: '#1d1726',
      glow: '#c9b2ff',
      metal: '#4a4458',
    },
  },
  Pirate: {
    key: 'Pirate',
    label: 'Pirate',
    motto: 'Fortune favours the bold tide',
    colors: {
      primary: '#c2283b',
      secondary: '#a86b32',
      deep: '#2a0d12',
      glow: '#f2c14e',
      metal: '#b8864b',
    },
  },
  Knight: {
    key: 'Knight',
    label: 'Knight',
    motto: 'Steel that does not yield',
    colors: {
      primary: '#5b84b1',
      secondary: '#c9d3dd',
      deep: '#0f1c33',
      glow: '#dbe8f7',
      metal: '#8fa3b8',
    },
  },
  Mage: {
    key: 'Mage',
    label: 'Mage',
    motto: 'Every rune a promise',
    colors: {
      primary: '#14b8a6',
      secondary: '#10b981',
      deep: '#052421',
      glow: '#8ff5ff',
      metal: '#3fa58f',
    },
  },
};

const NEUTRAL: FactionStyle = {
  key: 'Neutral',
  label: 'Unaligned',
  motto: '',
  colors: {
    primary: '#8f88b5',
    secondary: '#d9a441',
    deep: '#161329',
    glow: '#f4dca7',
    metal: '#b5afd4',
  },
};

export function factionStyle(faction: string | undefined): FactionStyle {
  return faction !== undefined && faction in FACTION_STYLES
    ? FACTION_STYLES[faction as FactionKey]
    : NEUTRAL;
}

/** The faction a card is themed by: its first listed faction. */
export function primaryFaction(factions: readonly string[]): string {
  return factions[0] ?? 'Neutral';
}
