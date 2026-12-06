import { createContext, use } from 'react';

export type MotionPreference = 'system' | 'reduced' | 'full';
export type ReplaySpeed = 1 | 2 | 'instant';

export interface PresentationSettings {
  readonly motion: MotionPreference;
  readonly speed: ReplaySpeed;
  /** The effective value: the preference, or the operating system's setting for 'system'. */
  readonly reducedMotion: boolean;
  readonly setMotion: (motion: MotionPreference) => void;
  readonly setSpeed: (speed: ReplaySpeed) => void;
}

export const PresentationContext = createContext<PresentationSettings | null>(null);

export function usePresentation(): PresentationSettings {
  const settings = use(PresentationContext);
  if (settings === null) {
    throw new Error('usePresentation must be used inside a PresentationProvider');
  }
  return settings;
}

export const SETTINGS_KEY = 'arcclash.v1.settings';

export function parseSettings(raw: string | null): {
  motion: MotionPreference;
  speed: ReplaySpeed;
} {
  const fallback = { motion: 'system' as const, speed: 1 as const };
  if (raw === null) {
    return fallback;
  }
  try {
    const value = JSON.parse(raw) as { motion?: unknown; speed?: unknown };
    const motion = value.motion === 'reduced' || value.motion === 'full' ? value.motion : 'system';
    const speed = value.speed === 2 || value.speed === 'instant' ? value.speed : 1;
    return { motion, speed };
  } catch {
    return fallback;
  }
}
