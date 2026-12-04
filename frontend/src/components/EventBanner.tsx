import { AnimatePresence, motion } from 'motion/react';

import type { BattlefieldEvent } from './types';
import styles from './EventBanner.module.css';

/**
 * The announcement shown when a duel's event is revealed: a ribbon sweeps across the arena.
 * Rendered in a polite live region so the event is also read out.
 */
export function EventBanner({
  event,
  visible,
  label = 'Battlefield event',
}: {
  event: BattlefieldEvent | null;
  visible: boolean;
  label?: string;
}) {
  return (
    <div className={styles.region} aria-live="polite">
      <AnimatePresence>
        {visible && event !== null && (
          <motion.span
            key="veil"
            className={styles.veil}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0, transition: { duration: 0.4 } }}
          />
        )}
        {visible && event !== null && (
          <motion.div
            key={event.id}
            className={styles.banner}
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
      </AnimatePresence>
    </div>
  );
}
