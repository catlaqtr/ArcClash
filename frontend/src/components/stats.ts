import type { Stat, Stats } from '../api/schemas';

export const STAT_ORDER: readonly Stat[] = ['ATTACK', 'DEFENSE', 'SPEED'];
export const STAT_LABEL: Record<Stat, string> = {
  ATTACK: 'Attack',
  DEFENSE: 'Defense',
  SPEED: 'Speed',
};
export const STAT_SHORT: Record<Stat, string> = { ATTACK: 'ATK', DEFENSE: 'DEF', SPEED: 'SPD' };

export function statValue(stats: Stats, stat: Stat): number {
  return stat === 'ATTACK' ? stats.attack : stat === 'DEFENSE' ? stats.defense : stats.speed;
}

export function initials(name: string): string {
  return name
    .split(/\s+/)
    .filter((word) => word.length > 0)
    .slice(0, 2)
    .map((word) => word[0]?.toUpperCase() ?? '')
    .join('');
}
