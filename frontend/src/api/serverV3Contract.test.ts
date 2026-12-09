import { describe, expect, it } from 'vitest';

import { timelineFor } from '../duel/stepTimelineV3';
import serverResults from '../test/fixtures/duel-lab-dev-e4-lab.json';
import { DuelLabResultSchema } from './practiceSchemas';
import { KNOWN_V3_STEP_TYPES, V3Steps } from './schemas';

/*
 * Real Duel Lab responses captured from the backend (dev-e4-lab development fixtures), so the
 * frontend's contract-v3 vocabulary cannot silently drift from the server's: every step must parse
 * as a known type and every field the server sends must be part of the schema (zod would otherwise
 * drop it unnoticed). Recapture with the running backend when the codec gains a field.
 */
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
    }
  });
});
