import { MotionConfig } from 'motion/react';
import { useEffect, useMemo, useState, useSyncExternalStore, type ReactNode } from 'react';

import { defaultStore } from '../session/storage';
import {
  parseSettings,
  PresentationContext,
  SETTINGS_KEY,
  type MotionPreference,
  type PresentationSettings,
  type ReplaySpeed,
} from './presentationSettings';

const QUERY = '(prefers-reduced-motion: reduce)';

function subscribe(callback: () => void) {
  const media = window.matchMedia(QUERY);
  media.addEventListener('change', callback);
  return () => {
    media.removeEventListener('change', callback);
  };
}

/**
 * Motion preference (follow the system, reduced, full) and replay speed. Stored in this browser
 * (not sensitive). Applies `data-motion` to <html> for CSS and configures Motion.
 */
export function PresentationProvider({ children }: { children: ReactNode }) {
  const store = useMemo(() => defaultStore(), []);
  const [state, setState] = useState(() => parseSettings(store.getItem(SETTINGS_KEY)));
  const systemReduced = useSyncExternalStore(
    subscribe,
    () => window.matchMedia(QUERY).matches,
    () => false,
  );
  const reducedMotion = state.motion === 'reduced' || (state.motion === 'system' && systemReduced);

  useEffect(() => {
    const root = document.documentElement;
    if (state.motion === 'system') {
      delete root.dataset['motion'];
    } else {
      root.dataset['motion'] = state.motion;
    }
    store.setItem(SETTINGS_KEY, JSON.stringify(state));
  }, [state, store]);

  const value = useMemo<PresentationSettings>(
    () => ({
      motion: state.motion,
      speed: state.speed,
      reducedMotion,
      setMotion: (motion: MotionPreference) => {
        setState((s) => ({ ...s, motion }));
      },
      setSpeed: (speed: ReplaySpeed) => {
        setState((s) => ({ ...s, speed }));
      },
    }),
    [state, reducedMotion],
  );

  return (
    <PresentationContext value={value}>
      <MotionConfig reducedMotion={reducedMotion ? 'always' : 'never'}>{children}</MotionConfig>
    </PresentationContext>
  );
}
