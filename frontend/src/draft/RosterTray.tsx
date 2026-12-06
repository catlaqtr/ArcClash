import { motion } from 'motion/react';

import type { Card } from '../api/schemas';
import { EyeOffIcon } from '../art/Icons';
import { CharacterCard } from '../components/CharacterCard';
import { ROSTER_SIZE } from './constants';
import styles from './Draft.module.css';

/**
 * The private team being drafted: five slots, filled in pick order. A card keeps the layout id it
 * had on the draft table, so a confirmed pick flies from the table into its slot.
 */
export function RosterTray({ roster }: { roster: readonly Card[] }) {
  return (
    <section className={styles.tray} aria-labelledby="tray-title">
      <h2 id="tray-title" className={styles.panelTitle}>
        Your team
        <span className={styles.private}>
          <EyeOffIcon /> Hidden from your opponent
        </span>
      </h2>
      <ol className={styles.slots}>
        {Array.from({ length: ROSTER_SIZE }, (_, i) => {
          const card = roster[i];
          return (
            <li key={card?.id ?? `empty-${i}`} className={styles.slot}>
              {card === undefined ? (
                <span className={styles.empty}>
                  <span className={styles.emptyNumber}>{i + 1}</span>
                  <span className="visually-hidden">Empty slot</span>
                </span>
              ) : (
                <motion.div
                  layoutId={`draft-${card.id}`}
                  transition={{ type: 'spring', stiffness: 160, damping: 22 }}
                >
                  <CharacterCard card={card} size="sm" />
                </motion.div>
              )}
            </li>
          );
        })}
      </ol>
    </section>
  );
}
