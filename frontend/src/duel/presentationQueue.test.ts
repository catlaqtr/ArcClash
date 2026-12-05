import { describe, expect, it } from 'vitest';

import type { DuelResult } from '../api/schemas';
import { DEMO_DUELS } from '../preview/demoData';
import { memoryStore, PREFIX } from '../session/storage';
import { view } from '../test/views';
import { initialQueue, nextPending, orderedDuels, PresentationStore } from './presentationQueue';

const base = DEMO_DUELS[0]!.duel;
const duel = (setNumber: number, duelNumber: number): DuelResult => ({
  ...base,
  setNumber,
  duelNumber,
});

describe('PresentationStore', () => {
  it('stores a count per match that never decreases', () => {
    const store = memoryStore();
    const presentation = new PresentationStore(store);
    expect(presentation.get('m')).toBeNull();
    presentation.set('m', 2);
    presentation.set('m', 1);
    expect(presentation.get('m')).toBe(2);
    expect(store.keys()).toEqual([`${PREFIX}presented.m`]);
    presentation.forget('m');
    expect(presentation.get('m')).toBeNull();
  });

  it('ignores a damaged value', () => {
    const store = memoryStore();
    store.setItem(`${PREFIX}presented.m`, 'nonsense');
    expect(new PresentationStore(store).get('m')).toBeNull();
  });
});

describe('the presentation queue', () => {
  it('orders duels by set, then duel', () => {
    const v = view({ duels: [duel(2, 1), duel(1, 2), duel(1, 1)] });
    expect(orderedDuels(v).map((d) => `${String(d.setNumber)}.${String(d.duelNumber)}`)).toEqual([
      '1.1',
      '1.2',
      '2.1',
    ]);
  });

  it('autoplays a duel resolved after the screen opened', () => {
    const before = view({ duels: [] });
    const queue = initialQueue(0, before);
    expect(nextPending(before, queue)).toBeNull();

    const after = view({ duels: [duel(1, 1)] });
    expect(nextPending(after, queue)).toEqual({ duel: duel(1, 1), resumed: false, behind: 0 });
    expect(nextPending(after, { ...queue, presented: 1 })).toBeNull();
  });

  it('asks before replaying a duel that was unfinished when the page opened', () => {
    const v = view({ duels: [duel(1, 1), duel(1, 2)] });
    const queue = initialQueue(1, v);
    expect(nextPending(v, queue)).toEqual({ duel: duel(1, 2), resumed: true, behind: 0 });
  });

  it('queues several resolved duels in order', () => {
    const v = view({ duels: [duel(1, 2), duel(1, 1)] });
    const queue = initialQueue(0, v);
    expect(nextPending(v, queue)).toMatchObject({ duel: duel(1, 1), behind: 1 });
    expect(nextPending(v, { ...queue, presented: 1 })).toMatchObject({
      duel: duel(1, 2),
      behind: 0,
    });
  });

  it('never replays the duels of a match this browser has not presented before', () => {
    const v = view({ duels: [duel(1, 1), duel(1, 2)] });
    const queue = initialQueue(null, v);
    expect(queue.presented).toBe(2);
    expect(nextPending(v, queue)).toBeNull();
  });
});
