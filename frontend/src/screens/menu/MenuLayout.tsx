import { motion } from 'motion/react';
import type { CSSProperties, ReactNode } from 'react';

import type { Card } from '../../api/schemas';
import { ArcSigil } from '../../art/ArcSigil';
import { FactionEmblem } from '../../art/FactionEmblem';
import { FACTION_ORDER, factionStyle } from '../../art/factions';
import { CharacterCard } from '../../components/CharacterCard';
import styles from './Menu.module.css';

// Offsets in card widths, so the fan keeps its shape at every card size.
const FAN = [
  { rotate: -12, x: -0.64, y: 0.13 },
  { rotate: -4, x: -0.22, y: 0.02 },
  { rotate: 4, x: 0.22, y: 0.02 },
  { rotate: 12, x: 0.64, y: 0.13 },
] as const;

/**
 * The title screen: the hero with the menu, a fan of four showcase cards and the factions. Used by
 * the main menu (cards from the server's content) and the /preview menu scene (demonstration data).
 */
export function MenuLayout({
  showcase,
  children,
  note,
}: {
  /** Up to four cards for the fan; the fan is left out until they are known. */
  showcase: readonly Card[];
  /** The menu entries. */
  children: ReactNode;
  /** A line under the menu: server status, a message or the preview notice. */
  note?: ReactNode;
}) {
  return (
    <div className={styles.menu}>
      <div className={styles.backdrop} aria-hidden="true">
        <span className={styles.halo} />
        <ArcSigil className={styles.bigSigil} size="100%" />
        <span className={styles.floor} />
      </div>

      <section className={styles.hero} aria-labelledby="menu-title">
        <motion.p
          className={styles.kicker}
          initial={{ opacity: 0, y: 8 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.5 }}
        >
          Draft · Predict · Reveal
        </motion.p>
        <motion.h1
          id="menu-title"
          className={styles.title}
          initial={{ opacity: 0, scale: 0.94, letterSpacing: '0.3em' }}
          animate={{ opacity: 1, scale: 1, letterSpacing: '0.08em' }}
          transition={{ duration: 0.9, ease: [0.2, 0.8, 0.2, 1] }}
        >
          ArcClash
        </motion.h1>
        <span className={styles.ornament} aria-hidden="true" />
        <p className={styles.tagline}>
          Draft a secret team of five. Read your rival&apos;s stance. Reveal together, and one Duel
          Power score decides each clash.
        </p>
        <nav className={styles.menuList} aria-label="Main menu">
          {children}
        </nav>
        {note !== undefined && <div className={styles.note}>{note}</div>}
      </section>

      <div className={styles.fan} aria-hidden="true">
        {showcase.slice(0, FAN.length).map((card, index) => {
          const place = FAN[index] ?? FAN[0];
          return (
            <div
              key={card.id}
              className={styles.fanCard}
              style={
                {
                  '--x': place.x,
                  '--y': place.y,
                  '--r': `${place.rotate}deg`,
                  zIndex: index === 1 || index === 2 ? 2 : 1,
                } as CSSProperties
              }
            >
              <motion.div
                initial={{ opacity: 0, y: 140, rotate: -place.rotate }}
                animate={{ opacity: 1, y: 0, rotate: 0 }}
                transition={{
                  delay: 0.25 + index * 0.12,
                  type: 'spring',
                  stiffness: 110,
                  damping: 15,
                }}
              >
                <CharacterCard card={card} size="lg" />
              </motion.div>
            </div>
          );
        })}
      </div>

      <ul className={styles.factions} aria-label="Factions">
        {FACTION_ORDER.map((faction) => (
          <li key={faction} className={styles.faction} data-faction={faction}>
            <FactionEmblem faction={faction} size={40} />
            <span>
              <span className={styles.factionName}>{faction}</span>
              <span className={styles.motto}>{factionStyle(faction).motto}</span>
            </span>
          </li>
        ))}
      </ul>
    </div>
  );
}
