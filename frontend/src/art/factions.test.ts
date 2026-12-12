import { readFileSync } from 'node:fs';
import { describe, expect, it } from 'vitest';

import {
  ALL_FACTION_ORDER,
  FACTION_ORDER,
  FACTION_STYLES,
  factionStyle,
  withArticle,
} from './factions';

describe('faction presentation', () => {
  it('styles every known faction and keeps the standard four first', () => {
    expect(ALL_FACTION_ORDER.slice(0, 4)).toEqual(FACTION_ORDER);
    expect(ALL_FACTION_ORDER).toEqual([
      'Ninja',
      'Pirate',
      'Knight',
      'Mage',
      'Samurai',
      'Demon',
      'Undead',
      'Beast',
      'Celestial',
      'Mech',
      'Dragon',
      'Spirit',
    ]);
    for (const faction of ALL_FACTION_ORDER) {
      expect(factionStyle(faction).key).toBe(faction);
      expect(FACTION_STYLES[faction].motto).not.toBe('');
    }
    expect(factionStyle('Wizard').key).toBe('Neutral');
    expect(factionStyle(undefined).key).toBe('Neutral');
  });

  it('keeps the CSS faction scopes in step with the styles', () => {
    const tokens = readFileSync('src/styles/tokens.css', 'utf8');
    for (const faction of ALL_FACTION_ORDER) {
      const key = faction.toLowerCase();
      expect(tokens).toContain(`[data-faction='${faction}']`);
      expect(tokens).toContain(`--${key}-primary: ${FACTION_STYLES[faction].colors.primary};`);
    }
  });

  it('puts the right article before a faction name', () => {
    expect(withArticle('Ninja')).toBe('a Ninja');
    expect(withArticle('Undead')).toBe('an Undead');
    expect(withArticle('matching')).toBe('a matching');
  });
});
