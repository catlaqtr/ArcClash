import { motion } from 'motion/react';
import type { CSSProperties } from 'react';

import { ArcSigil } from '../../art/ArcSigil';
import { FactionEmblem } from '../../art/FactionEmblem';
import { factionStyle } from '../../art/factions';
import { CharacterCard } from '../../components/CharacterCard';
import { PlaqueLink } from '../../components/Plaque';
import { character, FACTIONS } from '../demoData';
import styles from './MenuScene.module.css';

// Offsets in card widths, so the fan keeps its shape at every card size.
const SHOWCASE = [
  { id: 'ninja_shadow_blade', rotate: -12, x: -0.64, y: 0.13 },
  { id: 'pirate_storm_captain', rotate: -4, x: -0.22, y: 0.02 },
  { id: 'knight_sun_lancer', rotate: 4, x: 0.22, y: 0.02 },
  { id: 'mage_storm_caller', rotate: 12, x: 0.64, y: 0.13 },
] as const;

export function MenuScene() {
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
          <PlaqueLink to="/preview/draft" variant="primary" size="lg">
            Quick Duel vs CPU
          </PlaqueLink>
          <PlaqueLink to="/preview/duel" size="lg">
            Watch a duel replay
          </PlaqueLink>
          <PlaqueLink to="/preview/cards" size="lg">
            Card gallery
          </PlaqueLink>
        </nav>
        <p className={styles.note}>Preview: the menu opens the demonstration scenes.</p>
      </section>

      <div className={styles.fan} aria-hidden="true">
        {SHOWCASE.map((entry, index) => (
          <div
            key={entry.id}
            className={styles.fanCard}
            style={
              {
                '--x': entry.x,
                '--y': entry.y,
                '--r': `${entry.rotate}deg`,
                zIndex: index === 1 || index === 2 ? 2 : 1,
              } as CSSProperties
            }
          >
            <motion.div
              initial={{ opacity: 0, y: 140, rotate: -entry.rotate }}
              animate={{ opacity: 1, y: 0, rotate: 0 }}
              transition={{
                delay: 0.25 + index * 0.12,
                type: 'spring',
                stiffness: 110,
                damping: 15,
              }}
            >
              <CharacterCard card={character(entry.id)} size="lg" />
            </motion.div>
          </div>
        ))}
      </div>

      <ul className={styles.factions} aria-label="Factions">
        {FACTIONS.map((faction) => (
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
