import type { Stance } from '../api/schemas';

export const STANCES: readonly Stance[] = ['ATTACK', 'DEFENSE', 'SPEED'];
export const STANCE_LABEL: Record<Stance, string> = {
  ATTACK: 'Attack',
  DEFENSE: 'Defense',
  SPEED: 'Speed',
};
/** The locked counter cycle (design rule 5): what each stance beats. Display text only. */
export const BEATS: Record<Stance, Stance> = {
  ATTACK: 'SPEED',
  SPEED: 'DEFENSE',
  DEFENSE: 'ATTACK',
};
export const BEATEN_BY: Record<Stance, Stance> = {
  SPEED: 'ATTACK',
  DEFENSE: 'SPEED',
  ATTACK: 'DEFENSE',
};
