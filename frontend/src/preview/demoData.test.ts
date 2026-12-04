import { describe, expect, it } from 'vitest';

import { isKnownStep } from '../api/schemas';

import resolutionV1 from './fixtures/resolution-v1.json';
import resolutionV2 from './fixtures/resolution-v2.json';
import {
  BATTLEFIELD_DEMO,
  BATTLEFIELD_SYNERGIES,
  CONTENT,
  DEMO_DUELS,
  DRAFT_DEMO,
  character,
  event,
  lookOf,
  magic,
} from './demoData';

describe('preview demonstration data', () => {
  it('is the prototype-2 content snapshot (21 characters, 8 magic, 5 events)', () => {
    expect(CONTENT.rulesetVersion).toBe('prototype-2');
    expect(CONTENT.characters).toHaveLength(21);
    expect(CONTENT.magic).toHaveLength(8);
    expect(CONTENT.events).toHaveLength(5);
    expect(CONTENT.counterBonus).toBe(4);
  });

  it('presents each stored fixture with its stored final values', () => {
    const fixtures = { 'resolution-v1.json': resolutionV1, 'resolution-v2.json': resolutionV2 };
    for (const demo of DEMO_DUELS) {
      const stored = fixtures[demo.file as keyof typeof fixtures];
      expect(demo.duel.winner).toBe(stored.winner);
      expect(demo.duel.playerOne.finalPower).toBe(stored.playerOne.finalPower);
      expect(demo.duel.playerTwo.finalPower).toBe(stored.playerTwo.finalPower);
      expect(demo.duel.playerOne.finalStance).toBe(stored.playerOne.finalStance);
      expect(demo.duel.steps).toHaveLength(stored.steps.length);
      expect(demo.duel.event.id).toBe(stored.eventId);
    }
  });

  it('labels the test-only character ability sources of the v2 fixture', () => {
    const v2 = DEMO_DUELS.find((d) => d.file === 'resolution-v2.json');
    const abilitySources = (v2?.duel.steps ?? [])
      .filter(isKnownStep)
      .flatMap((step) =>
        'source' in step && step.source.type === 'CHARACTER_ABILITY' ? [step.source.name] : [],
      );
    expect(abilitySources.length).toBeGreaterThan(0);
    for (const name of abilitySources) {
      expect(v2?.fixtureSources.has(name)).toBe(true);
    }
  });

  it('derives how each magic card is drawn from its printed effects', () => {
    const look = (id: string) => lookOf(CONTENT.magic.find((m) => m.id === id)?.effects ?? []);
    expect(look('flame-blade')).toEqual({ tone: 'boon', stat: 'ATTACK' });
    expect(look('iron-fortress')).toEqual({ tone: 'boon', stat: 'DEFENSE' });
    expect(look('lightning-dash')).toEqual({ tone: 'boon', stat: 'SPEED' });
    expect(look('weakening-curse')).toEqual({ tone: 'hex', stat: 'ATTACK' });
    expect(look('time-snare')).toEqual({ tone: 'hex', stat: 'SPEED' });
    expect(look('mirror-curse')).toEqual({ tone: 'warp', stat: null });
    expect(look('spell-shield')).toEqual({ tone: 'ward', stat: null });
  });

  it('only references cards that exist in the content', () => {
    const ids = [
      ...DRAFT_DEMO.roster,
      ...DRAFT_DEMO.offer,
      ...BATTLEFIELD_DEMO.roster.map((r) => r.id),
      ...BATTLEFIELD_DEMO.opponentRevealed,
      ...BATTLEFIELD_SYNERGIES.fighters.map((f) => f.characterId),
    ];
    for (const id of ids) {
      expect(() => character(id)).not.toThrow();
    }
    for (const id of [
      ...BATTLEFIELD_DEMO.magic.map((m) => m.id),
      ...BATTLEFIELD_DEMO.opponentRevealedMagic,
    ]) {
      expect(() => magic(id)).not.toThrow();
    }
    expect(() => event(BATTLEFIELD_DEMO.event)).not.toThrow();
    // A draft never shows the same card twice; the battlefield roster is the five drafted.
    expect(new Set([...DRAFT_DEMO.roster, ...DRAFT_DEMO.offer]).size).toBe(5);
    expect(BATTLEFIELD_DEMO.roster).toHaveLength(5);
  });
});
