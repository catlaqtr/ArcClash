import { describe, expect, it } from 'vitest';

import { DuelResultSchema, KNOWN_V3_STEP_TYPES } from '../api/schemas';
import { DEMO_DUELS } from '../preview/demoData';
import { V3_STEP_SAMPLES, v3DuelResult } from '../test/v3Steps';
import { stageAt } from './stage';
import { stepTimeline, type NarrationContext } from './stepTimeline';
import { stepTimelineV3, timelineFor } from './stepTimelineV3';

const ctx: NarrationContext = {
  fighterName: (id) => (id === 'lab-ninja-alpha' ? 'Lab Ninja Alpha' : 'Lab Knight Alpha'),
  sideLabel: (side) => (side === 'PLAYER_ONE' ? 'You' : 'CPU'),
};

describe('contract-v3 timeline', () => {
  it('presents and narrates every v3 step type, none as unknown', () => {
    expect(Object.keys(V3_STEP_SAMPLES).sort()).toEqual([...KNOWN_V3_STEP_TYPES].sort());
    for (const step of Object.values(V3_STEP_SAMPLES)) {
      const beats = stepTimelineV3([step], ctx);
      expect(beats, step.type).toHaveLength(1);
      expect(beats[0]!.kind, step.type).not.toBe('unknown');
      expect(beats[0]!.narration.length, step.type).toBeGreaterThan(10);
      expect(beats[0]!.narration, step.type).not.toMatch(/undefined|NaN|\[object/);
    }
  });

  it('the parsed result plays to the server numbers and winner', () => {
    const duel = DuelResultSchema.parse(v3DuelResult());
    expect(duel.contract).toBe('V3');
    const beats = timelineFor(duel, ctx);
    const end = stageAt(beats, beats.length);

    expect(beats[0]!.kind).toBe('reveal');
    expect(beats[0]!.steps).toHaveLength(2); // both fighters revealed together
    expect(end.winner).toBe('PLAYER_ONE');
    expect(end.sides.PLAYER_ONE.finalPower).toBe(45);
    expect(end.sides.PLAYER_TWO.finalPower).toBe(33);
    expect(end.sides.PLAYER_ONE.base?.power).toBe(38);
    expect(end.sides.PLAYER_ONE.counterBonus).toBe(6);
    expect(end.sides.PLAYER_TWO.counterWithheld).toBe(true);
    expect(end.sides.PLAYER_TWO.stance).toBe('SPEED');
    expect(end.sides.PLAYER_TWO.stanceChange?.random).toBe(true);
    // the server's final stats replace every intermediate value at the base power
    expect(end.sides.PLAYER_ONE.stats).toEqual({ attack: 12, defense: 2, speed: 12 });
    const ledger = end.sides.PLAYER_TWO.ledger.map((c) => c.text);
    expect(ledger).toEqual(
      expect.arrayContaining(['Suppressed: Lab Flame Edge', 'Used up: Lab Flame Edge']),
    );
    const narration = beats.map((b) => b.narration).join(' ');
    expect(narration).toContain('reverses the counter cycle');
    expect(narration).toContain('in the reversed cycle');
    expect(narration).toContain('the server drew 2 of 3');
  });

  it('copies transformation values from the steps without computing them', () => {
    const reveal = V3_STEP_SAMPLES.FIGHTER_REVEALED;
    const converted = stageAt(stepTimelineV3([reveal, V3_STEP_SAMPLES.STAT_CONVERTED], ctx), 2);
    expect(converted.sides.PLAYER_ONE.stats).toEqual({ attack: 10, defense: 2, speed: 8 });

    const stolen = stageAt(
      stepTimelineV3([reveal, { ...reveal, side: 'PLAYER_TWO' }, V3_STEP_SAMPLES.STAT_STOLEN], ctx),
      2,
    );
    expect(stolen.sides.PLAYER_ONE.stats?.speed).toBe(10);
    expect(stolen.sides.PLAYER_TWO.stats?.speed).toBe(6);

    const floored = stageAt(
      stepTimelineV3([{ ...reveal, side: 'PLAYER_TWO' }, V3_STEP_SAMPLES.STAT_FLOORED], ctx),
      2,
    );
    expect(floored.sides.PLAYER_TWO.stats?.defense).toBe(0);
  });

  it('narrates an unknown future step type generically', () => {
    const beats = stepTimelineV3([{ type: 'TIME_REWOUND' }], ctx);
    expect(beats[0]!.kind).toBe('unknown');
    expect(beats[0]!.narration).toContain('time rewound');
  });

  it('keeps contract-v2 results on the v2 timeline', () => {
    const v2 = DEMO_DUELS[0]!.duel;
    const parsed = DuelResultSchema.parse(v2);
    expect(parsed.contract).toBeUndefined();
    expect(timelineFor(parsed, ctx)).toEqual(stepTimeline(v2.steps, ctx));
  });

  it('refuses a v3 log under the v2 vocabulary and a v2 log marked v3', () => {
    const v3 = v3DuelResult();
    expect(DuelResultSchema.safeParse({ ...v3, contract: undefined }).success).toBe(false);
    expect(DuelResultSchema.safeParse({ ...DEMO_DUELS[0]!.duel, contract: 'V3' }).success).toBe(
      false,
    );
  });
});
