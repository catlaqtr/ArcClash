import type { CpuOpponentChoice } from '../../api/client';
import type { CpuOptions } from '../../api/practiceSchemas';

export const RANDOM = 'random';

/** The default opponent: a Normal CPU with a random personality and a random CPU deck. */
export function defaultOpponent(options: CpuOptions): CpuOpponentChoice {
  const normal = options.difficulties.find((d) => d.id === 'normal') ?? options.difficulties[0];
  return { difficulty: normal?.id ?? 'normal', personality: RANDOM, deck: RANDOM };
}
