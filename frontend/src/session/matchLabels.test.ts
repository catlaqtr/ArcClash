import { describe, expect, it } from 'vitest';

import { cpuOpponentLabel } from './matchLabels';

describe('cpuOpponentLabel (E7)', () => {
  it('names a chosen personality and deck', () => {
    expect(
      cpuOpponentLabel({
        strategy: 'cpu2-hard-tactical',
        difficulty: 'hard',
        personality: 'tactical',
        personalityRandomized: false,
        deck: {
          id: 'cpu-ninja-pirate',
          name: 'Shadow Corsair Cascade',
          archetype: 'cascade',
          primaryFactions: ['Ninja', 'Pirate'],
        },
        deckRandomized: false,
      }),
    ).toBe('CPU opponent: Hard · Tactical personality · Shadow Corsair Cascade (Ninja + Pirate)');
  });

  it('keeps random choices hidden until the server reveals them', () => {
    expect(
      cpuOpponentLabel({
        strategy: null,
        difficulty: 'expert',
        personality: null,
        personalityRandomized: true,
        deck: null,
        deckRandomized: true,
      }),
    ).toBe(
      'CPU opponent: Expert · random personality (revealed after the match) · random deck (revealed after the match)',
    );
    expect(
      cpuOpponentLabel({
        strategy: 'cpu2-expert-gambler',
        difficulty: 'expert',
        personality: 'gambler',
        personalityRandomized: true,
        deck: {
          id: 'cpu-mech-pirate',
          name: 'Ironclad Corsair Gambit',
          archetype: 'gambit',
          primaryFactions: [],
        },
        deckRandomized: true,
      }),
    ).toBe('CPU opponent: Expert · Gambler personality (random) · Ironclad Corsair Gambit, random');
  });
});
