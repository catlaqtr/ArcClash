import { describe, expect, it } from 'vitest';

import { StepSchema, type PlayerSide, type Step } from '../api/schemas';
import resolutionV1 from '../preview/fixtures/resolution-v1.json';
import resolutionV2 from '../preview/fixtures/resolution-v2.json';
import { stageAt } from './stage';
import { stepTimeline, type NarrationContext } from './stepTimeline';

const ctx: NarrationContext = {
  fighterName: (id) =>
    ({
      knight_iron_guard: 'Iron Guard',
      ninja_moon_veil: 'Moon Veil',
      pirate_blackwake: 'Blackwake',
    })[id] ?? id,
  sideLabel: (side: PlayerSide) => (side === 'PLAYER_ONE' ? 'You' : 'Opponent'),
};

const steps = (fixture: { steps: unknown[] }): Step[] =>
  fixture.steps.map((s) => StepSchema.parse(s));

const source = { type: 'MAGIC', id: 'm', name: 'Some Magic', controller: 'PLAYER_TWO' } as const;

describe('stepTimeline', () => {
  it('plays the v2 fixture as a simultaneous reveal followed by one beat per effect', () => {
    const beats = stepTimeline(steps(resolutionV2), ctx);
    expect(beats.map((b) => b.kind)).toEqual([
      'reveal',
      'shield',
      'stat',
      'stat',
      'stat',
      'swap',
      'swap',
      'negated',
      'stance',
      'counter-cancelled',
      'base-power',
      'base-power',
      'counter-applied',
      'final-power',
      'winner',
    ]);
    expect(beats[0]?.steps).toHaveLength(2);
    expect(beats.at(-2)?.steps).toHaveLength(2);
  });

  it('narrates with the numbers and sources from the steps', () => {
    const text = stepTimeline(steps(resolutionV2), ctx).map((b) => b.narration);
    expect(text[0]).toBe(
      'Iron Guard (You) is revealed in Attack stance. Moon Veil (Opponent) is revealed in Speed stance.',
    );
    expect(text[2]).toBe('Knight Guard II (roster synergy): Iron Guard (You) DEF +2 (10 → 12).');
    expect(text[4]).toBe(
      'Tide Ambush (battle-order synergy): Moon Veil (Opponent) SPD +2 (10 → 12).',
    );
    expect(text[7]).toBe(
      'Spell Shield blocks Mirror Curse (swap ATK and DEF) aimed at Iron Guard (You).',
    );
    expect(text[8]).toContain('from Attack to Defense at random');
    expect(text[10]).toBe(
      'Iron Guard (You): ATK 12 + DEF 5 + SPD 3 = 20, plus Defense stance stat again (5) = 25 Duel Power.',
    );
    expect(text[12]).toBe(
      'Speed beats Defense: Moon Veil (Opponent) gains +4 counter bonus (36 → 40).',
    );
    expect(text.at(-1)).toBe('Moon Veil (Opponent) wins the duel, 40 to 25.');
  });

  it('plays the v1 fixture: event, magic, counter, winner', () => {
    const beats = stepTimeline(steps(resolutionV1), ctx);
    expect(beats.map((b) => b.kind)).toEqual([
      'reveal',
      'stat',
      'stat',
      'stat',
      'base-power',
      'base-power',
      'counter-applied',
      'final-power',
      'winner',
    ]);
    expect(beats[3]?.narration).toBe('Time Snare (magic): Iron Guard (You) SPD -3 (3 → 0).');
  });

  it('covers the step types the fixtures do not contain', () => {
    const synthetic: Step[] = [
      { type: 'STAT_FLOORED', side: 'PLAYER_ONE', stat: 'SPEED', summedValue: -2, after: 0 },
      {
        type: 'COUNTER_BONUS_WITHHELD',
        side: 'PLAYER_TWO',
        stance: 'ATTACK',
        opponentStance: 'SPEED',
        bonus: 4,
      },
      { type: 'POWER_MODIFIED', side: 'PLAYER_ONE', source, amount: 3, before: 20, after: 23 },
      {
        type: 'TIE_BROKEN',
        rule: 'PRIORITY_MARKER',
        winner: 'PLAYER_TWO',
        playerOneFinalSpeed: 6,
        playerTwoFinalSpeed: 6,
        priorityHolder: 'PLAYER_TWO',
      },
      { type: 'A_FUTURE_STEP' },
    ];
    const beats = stepTimeline(synthetic, ctx);
    expect(beats.map((b) => b.kind)).toEqual([
      'floor',
      'counter-withheld',
      'power-modified',
      'tie-broken',
      'unknown',
    ]);
    expect(beats[3]?.narration).toBe(
      'Duel Power is tied. The fighter (Opponent) wins on the priority marker.',
    );
    expect(beats[4]?.narration).toBe('An effect this version cannot show yet (a future step).');
  });
});

describe('stageAt', () => {
  it('shows nothing before the reveal', () => {
    const stage = stageAt(stepTimeline(steps(resolutionV2), ctx), 0);
    expect(stage.sides.PLAYER_ONE.revealed).toBe(false);
    expect(stage.winner).toBeNull();
  });

  it.each([
    ['v1', resolutionV1],
    ['v2', resolutionV2],
  ])('ends on exactly the stored %s results', (_name, fixture) => {
    const beats = stepTimeline(steps(fixture), ctx);
    const stage = stageAt(beats, beats.length);
    for (const [side, stored] of [
      ['PLAYER_ONE', fixture.playerOne],
      ['PLAYER_TWO', fixture.playerTwo],
    ] as const) {
      expect(stage.sides[side].stats).toEqual(stored.finalStats);
      expect(stage.sides[side].stance).toBe(stored.finalStance);
      expect(stage.sides[side].submittedStance).toBe(stored.submittedStance);
      expect(stage.sides[side].finalPower).toBe(stored.finalPower);
      expect(stage.sides[side].base?.baseTotal).toBe(stored.baseTotal);
      expect(stage.sides[side].base?.stanceStatValue).toBe(stored.stanceStatValue);
      expect(stage.sides[side].counterBonus ?? 0).toBe(stored.counterBonus);
    }
    expect(stage.winner).toBe(fixture.winner);
  });

  it('tracks the shield, the stance change and the cancelled counter of the v2 fixture', () => {
    const beats = stepTimeline(steps(resolutionV2), ctx);
    expect(stageAt(beats, 2).sides.PLAYER_ONE.shield).toBe('active');
    const end = stageAt(beats, beats.length).sides.PLAYER_ONE;
    expect(end.shield).toBe('spent');
    expect(end.stanceChange).toEqual({
      from: 'ATTACK',
      to: 'DEFENSE',
      random: true,
      source: 'Fixture Ability',
    });
    expect(end.counterCancelled).toBe(true);
    expect(end.ledger.map((c) => c.tone)).toEqual([
      'shield',
      'up',
      'swap',
      'blocked',
      'stance',
      'cancel',
    ]);
  });

  it('highlights only the stats the latest beat changed', () => {
    const beats = stepTimeline(steps(resolutionV2), ctx);
    expect(stageAt(beats, 3).sides.PLAYER_ONE.changes).toEqual({ DEFENSE: 'up' });
    expect(stageAt(beats, 4).sides.PLAYER_ONE.changes).toEqual({});
    expect(stageAt(beats, 3).fresh.map((c) => c.text)).toEqual(['+2 DEF']);
  });
});
