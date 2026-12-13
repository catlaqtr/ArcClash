import { describe, expect, it } from 'vitest';

import { PresentationStore } from '../duel/presentationQueue';
import { memoryStore } from '../session/storage';
import { view } from '../test/views';
import { completedSets, SETS_TO_WIN, setScore, setScoreLine } from './championship';

describe('championship helpers', () => {
  it('give a Championship its set score and a Quick Duel none', () => {
    const championship = view({
      mode: 'CHAMPIONSHIP',
      score: { yourDuelWins: 1, opponentDuelWins: 2, yourSetWins: 1, opponentSetWins: 1 },
    });
    expect(setScore(championship)).toEqual({ yours: 1, theirs: 1, toWin: 2 });
    expect(setScoreLine(championship)).toBe('Championship · sets 1–1');
    expect(setScore(view())).toBeNull();
    expect(setScoreLine(view())).toBeNull();
    expect(SETS_TO_WIN).toEqual({ QUICK_DUEL: 1, CHAMPIONSHIP: 2 });
  });

  it('count only decided sets', () => {
    expect(completedSets(view())).toBe(0);
    expect(
      completedSets(
        view({
          sets: [
            { setNumber: 1, yourDuelWins: 1, opponentDuelWins: 3, winner: 'PLAYER_TWO' },
            { setNumber: 2, yourDuelWins: 2, opponentDuelWins: 0, winner: null },
          ],
        }),
      ),
    ).toBe(1);
  });
});

describe('PresentationStore sets shown', () => {
  it('records decided sets shown per match, never decreasing, and forgets them with the match', () => {
    const presentation = new PresentationStore(memoryStore());
    expect(presentation.setsShown('m')).toBeNull();
    presentation.setSetsShown('m', 1);
    presentation.setSetsShown('m', 0);
    expect(presentation.setsShown('m')).toBe(1);
    presentation.setSetsShown('m', 2);
    expect(presentation.setsShown('m')).toBe(2);
    presentation.forget('m');
    expect(presentation.setsShown('m')).toBeNull();
  });
});
