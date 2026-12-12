/** Presentation metadata for the factions the content defines. Unknown factions fall back. */
export type FactionKey =
  | 'Ninja'
  | 'Pirate'
  | 'Knight'
  | 'Mage'
  | 'Samurai'
  | 'Demon'
  | 'Undead'
  | 'Beast'
  | 'Celestial'
  | 'Mech'
  | 'Dragon'
  | 'Spirit';

/**
 * The four factions of the standard game (prototype-2), in the order the title screen and the
 * starter content present them.
 */
export const FACTION_ORDER: readonly FactionKey[] = ['Ninja', 'Pirate', 'Knight', 'Mage'];

/**
 * Every faction with its own style, in the order collections, decks and analyses list them: the
 * standard four, then the development content's expansion factions (Wave 2, then Wave 3).
 */
export const ALL_FACTION_ORDER: readonly FactionKey[] = [
  ...FACTION_ORDER,
  'Samurai',
  'Demon',
  'Undead',
  'Beast',
  'Celestial',
  'Mech',
  'Dragon',
  'Spirit',
];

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
  Samurai: {
    key: 'Samurai',
    label: 'Samurai',
    motto: 'One cut, perfectly timed',
    colors: {
      primary: '#e2557a',
      secondary: '#2f3e66',
      deep: '#1a1424',
      glow: '#ffd1dc',
      metal: '#a7a9b8',
    },
  },
  Demon: {
    key: 'Demon',
    label: 'Demon',
    motto: 'All power has a price',
    colors: {
      primary: '#e0602b',
      secondary: '#7a1f12',
      deep: '#1c0a08',
      glow: '#ffb36b',
      metal: '#6e3b2a',
    },
  },
  Undead: {
    key: 'Undead',
    label: 'Undead',
    motto: 'What falls rises again',
    colors: {
      primary: '#8fb36a',
      secondary: '#4c5a46',
      deep: '#10160f',
      glow: '#d8f0b8',
      metal: '#7d8676',
    },
  },
  Beast: {
    key: 'Beast',
    label: 'Beast',
    motto: 'The pack hunts as one',
    colors: {
      primary: '#c58b2a',
      secondary: '#6b4a26',
      deep: '#1c130a',
      glow: '#ffd98a',
      metal: '#8c6b45',
    },
  },
  Celestial: {
    key: 'Celestial',
    label: 'Celestial',
    motto: 'Light answers every prayer',
    colors: {
      primary: '#f2c94c',
      secondary: '#f5efe0',
      deep: '#1d1a30',
      glow: '#fff4c2',
      metal: '#cbb67a',
    },
  },
  Mech: {
    key: 'Mech',
    label: 'Mech',
    motto: 'Every part upgrades the whole',
    colors: {
      primary: '#22b5e8',
      secondary: '#5d6b78',
      deep: '#0c1720',
      glow: '#a6ecff',
      metal: '#93a3b1',
    },
  },
  Dragon: {
    key: 'Dragon',
    label: 'Dragon',
    motto: 'The sky bows to the crown',
    colors: {
      primary: '#2e9e5b',
      secondary: '#d6a73a',
      deep: '#0b1f14',
      glow: '#a8f0c0',
      metal: '#7a9466',
    },
  },
  Spirit: {
    key: 'Spirit',
    label: 'Spirit',
    motto: 'Nothing is quite where it seems',
    colors: {
      primary: '#9db4ff',
      secondary: '#e9e4ff',
      deep: '#141633',
      glow: '#e6ecff',
      metal: '#a9aed6',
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

/** A faction name with its indefinite article: "a Ninja", "an Undead". */
export function withArticle(faction: string): string {
  return `${/^[AEIOU]/i.test(faction) ? 'an' : 'a'} ${faction}`;
}
