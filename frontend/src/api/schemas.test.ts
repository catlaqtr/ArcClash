import { readFileSync } from 'node:fs';
import { dirname, resolve } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

import resolutionV1 from '../preview/fixtures/resolution-v1.json';
import resolutionV2 from '../preview/fixtures/resolution-v2.json';
import { card, view } from '../test/views';
import { KnownStepSchema, MatchViewSchema, StepSchema } from './schemas';

const here = dirname(fileURLToPath(import.meta.url));

/**
 * Reads a text file with line endings normalized: the frontend is checked out with LF everywhere
 * (frontend/.gitattributes), while Git for Windows may check the backend fixtures out with CRLF.
 */
function read(...segments: string[]): string {
  return readFileSync(resolve(here, ...segments), 'utf8').replaceAll('\r\n', '\n');
}

describe('resolution fixtures', () => {
  it.each(['resolution-v1.json', 'resolution-v2.json'])(
    '%s is an exact copy of the backend fixture, apart from line endings',
    (name) => {
      const copy = read('../preview/fixtures', name);
      expect(copy).toBe(read('../../../backend/src/test/resources/snapshots', name));
    },
  );

  it.each([
    ['v1', resolutionV1.steps],
    ['v2', resolutionV2.steps],
  ])('every stored %s step parses as a known step type', (_name, steps) => {
    for (const step of steps) {
      const parsed = KnownStepSchema.safeParse(step);
      expect(parsed.success, JSON.stringify(step)).toBe(true);
    }
  });
});

describe('StepSchema', () => {
  it('keeps a step of a type introduced by a newer server instead of failing the view', () => {
    const parsed = StepSchema.parse({ type: 'SHIELD_SHATTERED', side: 'PLAYER_ONE' });
    expect(parsed.type).toBe('SHIELD_SHATTERED');
  });

  it('rejects a known step type with invalid fields', () => {
    expect(StepSchema.safeParse({ type: 'FINAL_POWER', side: 'PLAYER_ONE' }).success).toBe(false);
  });
});

describe('MatchViewSchema', () => {
  const duel = {
    setNumber: 1,
    duelNumber: 1,
    event: { id: 'knights-kingdom', name: "Knight's Kingdom", description: 'd' },
    winner: 'PLAYER_ONE',
    tieBreak: 'NONE',
    playerOne: {
      fighter: card('knight_iron_guard', ['Knight'], [5, 10, 3]),
      stance: 'DEFENSE',
      magic: null,
      finalStats: { attack: 5, defense: 13, speed: 0 },
      finalPower: 35,
      counterBonus: 4,
      directPowerModifier: 0,
    },
    playerTwo: {
      fighter: card('pirate_blackwake', ['Pirate'], [9, 5, 5]),
      stance: 'ATTACK',
      magic: { id: 'time-snare', name: 'Time Snare', description: 'd' },
      finalStats: { attack: 8, defense: 5, speed: 5 },
      finalPower: 26,
      counterBonus: 0,
      directPowerModifier: 0,
    },
    steps: resolutionV1.steps,
  };

  it('accepts a prototype-1 view without the fields added later', () => {
    const { yourSynergies: _omitted, ...older } = view({ duels: [duel] as never });
    const parsed = MatchViewSchema.parse(older);
    expect(parsed.yourSynergies).toBeUndefined();
    expect(parsed.duels[0]?.playerOne.finalStance).toBeUndefined();
  });

  it('ignores unknown additive fields', () => {
    const parsed = MatchViewSchema.parse({ ...view(), futureField: { x: 1 } });
    expect(parsed).not.toHaveProperty('futureField');
  });

  it('rejects a view whose match id is not a UUID', () => {
    expect(MatchViewSchema.safeParse(view({ matchId: '../x' })).success).toBe(false);
  });
});
