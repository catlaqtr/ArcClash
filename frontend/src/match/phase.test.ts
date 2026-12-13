import { describe, expect, it } from 'vitest';

import type { DuelResult } from '../api/schemas';
import { view } from '../test/views';
import { duelsOfCurrentSet, nextDuelNumber, screenFor } from './phase';

const duel = (setNumber: number, duelNumber: number) =>
  ({ setNumber, duelNumber }) as unknown as DuelResult;

describe('screenFor', () => {
  it('follows what the server awaits', () => {
    expect(screenFor(view({ awaiting: 'YOUR_DRAFT_PICK' }), null)).toBe('draft');
    expect(
      screenFor(view({ status: 'MAGIC_SELECTION', awaiting: 'YOUR_MAGIC_SELECTION' }), null),
    ).toBe('magic');
    expect(
      screenFor(view({ status: 'EVENT_SELECTION', awaiting: 'YOUR_EVENT_CHOICE' }), null),
    ).toBe('event-choice');
    expect(
      screenFor(
        view({ status: 'AWAITING_DUEL_SUBMISSION', awaiting: 'YOUR_DUEL_SUBMISSION' }),
        null,
      ),
    ).toBe('duel');
    expect(screenFor(view({ status: 'MATCH_COMPLETE', awaiting: 'NOTHING' }), null)).toBe('result');
    expect(screenFor(view({ status: 'AWAITING_DUEL_SUBMISSION', awaiting: 'NOTHING' }), null)).toBe(
      'waiting',
    );
  });

  it('E8: shows a decided set of a Championship once, before the next set, never after the end', () => {
    const between = view({
      mode: 'CHAMPIONSHIP',
      setNumber: 2,
      score: { yourDuelWins: 0, opponentDuelWins: 0, yourSetWins: 1, opponentSetWins: 0 },
      sets: [
        { setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' },
        { setNumber: 2, yourDuelWins: 0, opponentDuelWins: 0, winner: null },
      ],
    });
    expect(screenFor(between, null, 0)).toBe('set-result');
    expect(screenFor(between, null, 1)).toBe('draft');
    expect(screenFor(between, duel(1, 4), 0)).toBe('reveal');
    const over = view({
      ...between,
      status: 'MATCH_COMPLETE',
      awaiting: 'NOTHING',
      sets: [
        { setNumber: 1, yourDuelWins: 3, opponentDuelWins: 1, winner: 'PLAYER_ONE' },
        { setNumber: 2, yourDuelWins: 3, opponentDuelWins: 2, winner: 'PLAYER_ONE' },
      ],
    });
    expect(screenFor(over, null, 1)).toBe('result');
  });

  it('presents an unpresented duel before anything newer, even the result', () => {
    const pending = duel(1, 3);
    expect(screenFor(view({ status: 'MATCH_COMPLETE', awaiting: 'NOTHING' }), pending)).toBe(
      'reveal',
    );
    expect(
      screenFor(view({ status: 'EVENT_SELECTION', awaiting: 'YOUR_EVENT_CHOICE' }), pending),
    ).toBe('reveal');
  });

  it('never resumes a legacy match', () => {
    expect(screenFor(view({ status: 'LEGACY', awaiting: 'NOTHING' }), duel(1, 1))).toBe('legacy');
  });
});

describe('duel numbering', () => {
  it('counts only the current set and orders by duel number', () => {
    const v = view({ setNumber: 2, duels: [duel(1, 1), duel(2, 2), duel(1, 2), duel(2, 1)] });
    expect(duelsOfCurrentSet(v).map((d) => d.duelNumber)).toEqual([1, 2]);
    expect(nextDuelNumber(v)).toBe(3);
    expect(nextDuelNumber(view())).toBe(1);
  });
});
