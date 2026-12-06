import type { Effect } from '../api/schemas';
import { STAT_NAME } from '../duel/stepTimeline';

const signed = (amount: number) =>
  `${amount > 0 ? '+' : amount < 0 ? '\u2212' : ''}${String(Math.abs(amount))}`;

/** Short printed text for effects ("+1 SPD", "+1 ATK, +1 DEF"); content data, not rules. */
export function effectsText(effects: readonly Effect[]): string {
  return effects
    .map((effect) => {
      if (effect.stat !== undefined && effect.amount !== undefined) {
        return `${signed(effect.amount)} ${STAT_NAME[effect.stat]}`;
      }
      if (effect.first !== undefined && effect.second !== undefined) {
        return `swap ${STAT_NAME[effect.first]} and ${STAT_NAME[effect.second]}`;
      }
      if (effect.amount !== undefined) {
        return `${signed(effect.amount)} Duel Power`;
      }
      return effect.kind.toLowerCase().replaceAll('_', ' ');
    })
    .join(', ');
}
