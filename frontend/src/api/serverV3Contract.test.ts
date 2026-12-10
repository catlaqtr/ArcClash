import { describe, expect, it } from 'vitest';

import { stageAt } from '../duel/stage';
import { stepTimelineV3, timelineFor } from '../duel/stepTimelineV3';
import serverResults from '../test/fixtures/duel-lab-dev-e4-lab.json';
import backendSteps from '../test/fixtures/v3-steps-backend.json';
import { DuelLabResultSchema } from './practiceSchemas';
import { KNOWN_V3_STEP_TYPES, SourceV3Schema, StepV3Schema, V3Steps } from './schemas';

/*
 * Real Duel Lab responses captured from the backend (dev-e4-lab development fixtures), so the
 * frontend's contract-v3 vocabulary cannot silently drift from the server's: every step must parse
 * as a known type and every field the server sends must be part of the schema (zod would otherwise
 * drop it unnoticed). Recapture with the running backend when the codec gains a field.
 */
/** Every field of a step and of the sources it names, against the schema. */
function unknownFields(step: Record<string, unknown>): string[] {
  const type = step['type'] as keyof typeof V3Steps;
  const known = Object.keys(V3Steps[type].shape);
  const sourceKeys = Object.keys(SourceV3Schema.shape);
  const unknown = Object.keys(step).filter((key) => !known.includes(key));
  for (const value of Object.values(step)) {
    const sources: unknown[] = Array.isArray(value) ? (value as unknown[]) : [value];
    for (const source of sources) {
      if (typeof source === 'object' && source !== null && 'kind' in source && 'id' in source) {
        unknown.push(...Object.keys(source).filter((key) => !sourceKeys.includes(key)));
      }
    }
  }
  return unknown;
}

/*
 * Every v3 step type and every combination of its optional fields, as the backend's own engine and
 * codec serialize them (written by V3StepVocabularyExportTest, which fails when the codec changes
 * without this fixture being regenerated).
 */
describe('the backend step vocabulary', () => {
  const steps = backendSteps as Record<string, unknown>[];

  it('covers all 35 step types, each parsed without losing a field', () => {
    expect(new Set(steps.map((s) => s['type']))).toEqual(new Set(KNOWN_V3_STEP_TYPES));
    for (const step of steps) {
      const type = String(step['type']);
      expect(unknownFields(step), type).toEqual([]);
      expect(StepV3Schema.parse(step), type).toEqual(step);
    }
  });

  it('explains every example in words, with no unknown or empty beat', () => {
    for (const step of steps) {
      const parsed = StepV3Schema.parse(step);
      const beats = stepTimelineV3([parsed], {
        fighterName: (id) => id,
        sideLabel: (side) => (side === 'PLAYER_ONE' ? 'Player one' : 'Player two'),
      });
      expect(beats, String(step['type'])).toHaveLength(1);
      expect(beats[0]!.kind, String(step['type'])).not.toBe('unknown');
      expect(beats[0]!.narration, String(step['type'])).not.toMatch(/undefined|NaN|null|\[object/);
    }
  });
});

describe('contract-v3 responses from the real server', () => {
  const results = serverResults as unknown[];

  it('parse completely, with every field known to the schema', () => {
    expect(results.length).toBeGreaterThan(10);
    for (const raw of results) {
      const parsed = DuelLabResultSchema.parse(raw);
      const rawSteps = (raw as { duel: { steps: Record<string, unknown>[] } }).duel.steps;
      rawSteps.forEach((step, i) => {
        const type = step['type'] as keyof typeof V3Steps;
        expect(KNOWN_V3_STEP_TYPES, type).toContain(type);
        const known = Object.keys(V3Steps[type].shape);
        expect(
          Object.keys(step).filter((key) => !known.includes(key)),
          type,
        ).toEqual([]);
        expect(parsed.duel.steps[i]).toEqual(step);
      });
    }
  });

  it('play to the stored winner and power with no unknown beats', () => {
    for (const raw of results) {
      const { duel } = DuelLabResultSchema.parse(raw);
      const beats = timelineFor(duel, {
        fighterName: (id) => id,
        sideLabel: (side) => (side === 'PLAYER_ONE' ? 'Player one' : 'Player two'),
      });
      expect(beats.some((b) => b.kind === 'unknown')).toBe(false);
      expect(beats.at(-1)?.narration ?? '').not.toMatch(/undefined|NaN/);
      // The end of the presentation is exactly the server's stored result: nothing recalculated.
      const end = stageAt(beats, beats.length);
      expect(end.winner).toBe(duel.winner);
      for (const side of ['PLAYER_ONE', 'PLAYER_TWO'] as const) {
        const stored = side === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo;
        expect(end.sides[side].finalPower, side).toBe(stored.finalPower);
        expect(end.sides[side].stats, side).toEqual(stored.finalStats);
        expect(end.sides[side].stance, side).toBe(stored.finalStance);
      }
    }
  });
});
