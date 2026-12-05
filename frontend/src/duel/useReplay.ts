import { useCallback, useEffect, useState } from 'react';

import type { ReplaySpeed } from '../settings/presentationSettings';
import type { Beat } from './stepTimeline';

const INTRO_MS = 700;

export interface ReplayStart {
  /** Start playing at once (default). */
  readonly autoplay?: boolean;
  /** Start on the final state, as after a skip (the player chose to see the result directly). */
  readonly atEnd?: boolean;
}

/**
 * Steps through beats on a timer. `cursor` is the number of beats shown. Presentation only: the
 * outcome is already decided and stored; skipping or replaying never changes it.
 */
export function useReplay(
  beats: readonly Beat[],
  speed: ReplaySpeed,
  { autoplay = true, atEnd = false }: ReplayStart = {},
) {
  const instant = speed === 'instant';
  const [cursor, setCursor] = useState(() => (instant || atEnd ? beats.length : 0));
  const [playing, setPlaying] = useState(autoplay && !instant && !atEnd);
  const finished = cursor >= beats.length;
  const running = playing && !finished;

  useEffect(() => {
    if (!running) {
      return undefined;
    }
    const shown = cursor === 0 ? undefined : beats[cursor - 1];
    const delay = speed === 'instant' ? 0 : (shown?.durationMs ?? INTRO_MS) / speed;
    const timer = setTimeout(() => {
      setCursor((c) => Math.min(c + 1, beats.length));
    }, delay);
    return () => {
      clearTimeout(timer);
    };
  }, [running, cursor, beats, speed]);

  return {
    cursor,
    playing: running,
    finished,
    play: useCallback(() => {
      setCursor((c) => (c >= beats.length ? 0 : c));
      setPlaying(true);
    }, [beats.length]),
    pause: useCallback(() => {
      setPlaying(false);
    }, []),
    skip: useCallback(() => {
      setCursor(beats.length);
      setPlaying(false);
    }, [beats.length]),
    replay: useCallback(() => {
      setCursor(instant ? beats.length : 0);
      setPlaying(!instant);
    }, [beats.length, instant]),
    stepTo: useCallback(
      (next: number) => {
        setPlaying(false);
        setCursor(Math.max(0, Math.min(beats.length, next)));
      },
      [beats.length],
    ),
  };
}
