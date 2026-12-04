import { AnimatePresence, motion } from 'motion/react';
import { useEffect } from 'react';

import type { BattlefieldEvent } from './types';
import styles from './EventBanner.module.css';

/**
 * The announcement shown when a duel's event is revealed: a ribbon sweeps across the screen.
 *
 * - It sits over the viewport, so it is seen wherever the page is scrolled.
 * - With `onDismiss`, players can close it at once: the Dismiss button, Escape, or a click
 *   anywhere on it. When it hides is the caller's decision (a timer, a replay button).
 * - Screen readers hear the event through a persistent polite live region; the visual ribbon is
 *   hidden from them so it is not read twice.
 */
export function EventBanner({
  event,
  visible,
  label = 'Battlefield event',
  onDismiss,
}: {
  event: BattlefieldEvent | null;
  visible: boolean;
  label?: string;
  onDismiss?: () => void;
}) {
  const shown = visible && event !== null;

  useEffect(() => {
    if (!shown || onDismiss === undefined) {
      return;
    }
    const onKey = (e: KeyboardEvent) => {
      if (e.key === 'Escape') {
        onDismiss();
      }
    };
    document.addEventListener('keydown', onKey);
    return () => {
      document.removeEventListener('keydown', onKey);
    };
  }, [shown, onDismiss]);

  return (
    <div className={styles.region}>
      <p className="visually-hidden" aria-live="polite">
        {shown ? `${label}: ${event.name}. ${event.description}` : ''}
      </p>
      <AnimatePresence>
        {shown && (
          <motion.span
            key="veil"
            className={styles.veil}
            data-dismissible={onDismiss === undefined ? undefined : 'true'}
            aria-hidden="true"
            onClick={onDismiss}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0, transition: { duration: 0.4 } }}
          />
        )}
        {shown && (
          <motion.div
            key={event.id}
            className={styles.banner}
            data-dismissible={onDismiss === undefined ? undefined : 'true'}
            aria-hidden="true"
            onClick={onDismiss}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0, transition: { duration: 0.4 } }}
          >
            <motion.span
              className={styles.ribbon}
              initial={{ scaleX: 0 }}
              animate={{ scaleX: 1 }}
              transition={{ duration: 0.55, ease: [0.2, 0.8, 0.2, 1] }}
            />
            <motion.span
              className={styles.kicker}
              initial={{ opacity: 0, y: 8 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ delay: 0.25, duration: 0.4 }}
            >
              {label}
            </motion.span>
            <motion.span
              className={styles.name}
              initial={{ opacity: 0, letterSpacing: '0.5em' }}
              animate={{ opacity: 1, letterSpacing: '0.08em' }}
              transition={{ delay: 0.35, duration: 0.7, ease: [0.2, 0.8, 0.2, 1] }}
            >
              {event.name}
            </motion.span>
            <motion.span
              className={styles.description}
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              transition={{ delay: 0.75, duration: 0.4 }}
            >
              {event.description}
            </motion.span>
          </motion.div>
        )}
        {shown && onDismiss !== undefined && (
          <motion.button
            key="dismiss"
            type="button"
            className={styles.dismiss}
            aria-label="Dismiss the event announcement"
            onClick={onDismiss}
            initial={{ opacity: 0, y: 6 }}
            animate={{ opacity: 1, y: 0, transition: { delay: 0.6, duration: 0.3 } }}
            exit={{ opacity: 0, transition: { duration: 0.2 } }}
          >
            Dismiss
            <kbd className={styles.key} aria-hidden="true">
              Esc
            </kbd>
          </motion.button>
        )}
      </AnimatePresence>
    </div>
  );
}
