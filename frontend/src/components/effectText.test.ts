import { describe, expect, it } from 'vitest';

import { effectsText } from './effectText';

describe('effectsText', () => {
  it('prints stat changes, swaps and direct power with signs', () => {
    expect(
      effectsText([
        { kind: 'STAT_CHANGE', target: 'SELF', stat: 'ATTACK', amount: 1 },
        { kind: 'STAT_CHANGE', target: 'SELF', stat: 'DEFENSE', amount: 1 },
      ]),
    ).toBe('+1 ATK, +1 DEF');
    expect(
      effectsText([{ kind: 'STAT_CHANGE', target: 'OPPONENT', stat: 'SPEED', amount: -3 }]),
    ).toBe('\u22123 SPD');
    expect(
      effectsText([{ kind: 'SWAP', target: 'OPPONENT', first: 'ATTACK', second: 'DEFENSE' }]),
    ).toBe('swap ATK and DEF');
    expect(effectsText([{ kind: 'POWER_CHANGE', target: 'SELF', amount: 2 }])).toBe(
      '+2 Duel Power',
    );
  });

  it('falls back to the effect kind for effects without numbers', () => {
    expect(effectsText([{ kind: 'CANCEL_COUNTER_BONUS', target: 'OPPONENT' }])).toBe(
      'cancel counter bonus',
    );
  });
});
