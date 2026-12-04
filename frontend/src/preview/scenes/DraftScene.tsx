import { AnimatePresence, LayoutGroup, motion } from 'motion/react';
import { useState } from 'react';

import { EyeOffIcon } from '../../art/Icons';
import { FactionEmblem } from '../../art/FactionEmblem';
import { CharacterCard } from '../../components/CharacterCard';
import { effectsText } from '../../components/effectText';
import { PlaqueButton } from '../../components/Plaque';
import { character, DRAFT_DEMO, DRAFT_SYNERGIES } from '../demoData';
import scene from './scene.module.css';
import styles from './DraftScene.module.css';

const ROSTER_SIZE = 5;

export function DraftScene() {
  const [selected, setSelected] = useState<string | null>(null);
  const [confirmed, setConfirmed] = useState<string | null>(null);
  const roster = confirmed === null ? DRAFT_DEMO.roster : [...DRAFT_DEMO.roster, confirmed];
  const pickNumber = DRAFT_DEMO.roster.length + 1;
  const selectedCard = selected === null ? null : character(selected);

  const reset = () => {
    setSelected(null);
    setConfirmed(null);
  };

  return (
    <div className={`${scene.scene} ${styles.draft}`}>
      <header className={styles.head}>
        <div className={scene.header}>
          <p className={scene.eyebrow}>Set 1 · Draft</p>
          <h1 className={scene.title}>
            Pick {pickNumber} <span className={styles.of}>of {ROSTER_SIZE}</span>
          </h1>
          <p className={scene.lede}>
            Choose one of three cards dealt from your 21. The other two leave this set&apos;s draft
            for good.
          </p>
        </div>
        <ol className={styles.progress} aria-label={`Pick ${pickNumber} of ${ROSTER_SIZE}`}>
          {Array.from({ length: ROSTER_SIZE }, (_, i) => (
            <li
              key={i}
              className={styles.step}
              data-state={i < roster.length ? 'done' : i === roster.length ? 'current' : undefined}
            >
              <span className="visually-hidden">
                Pick {i + 1}: {i < roster.length ? 'made' : i === roster.length ? 'now' : 'later'}
              </span>
            </li>
          ))}
        </ol>
      </header>

      <LayoutGroup>
        <section className={styles.table} aria-labelledby="offer-title">
          <h2 id="offer-title" className="visually-hidden">
            Offered cards
          </h2>
          <AnimatePresence mode="popLayout">
            {confirmed === null ? (
              <motion.ul
                key="offer"
                className={styles.offer}
                exit={{ opacity: 0, transition: { duration: 0.25 } }}
              >
                {DRAFT_DEMO.offer.map((id, index) => (
                  <motion.li
                    key={id}
                    layoutId={`draft-${id}`}
                    initial={{ opacity: 0, y: -40, rotateY: 90 }}
                    animate={{ opacity: 1, y: 0, rotateY: 0 }}
                    transition={{
                      delay: 0.15 + index * 0.14,
                      duration: 0.5,
                      ease: [0.2, 0.8, 0.2, 1],
                    }}
                    className={styles.offered}
                  >
                    <CharacterCard
                      card={character(id)}
                      size="lg"
                      state={selected === id ? 'selected' : 'idle'}
                      onSelect={() => {
                        setSelected(selected === id ? null : id);
                      }}
                    />
                  </motion.li>
                ))}
              </motion.ul>
            ) : (
              <motion.div
                key="waiting"
                className={styles.waiting}
                initial={{ opacity: 0 }}
                animate={{ opacity: 1, transition: { delay: 0.35 } }}
              >
                <p className={styles.waitingTitle}>Pick confirmed</p>
                <p className={scene.caption}>
                  In a match the server now deals pick {pickNumber + 1}: three cards never offered
                  before in this set.
                </p>
                <PlaqueButton onClick={reset}>Reset demo</PlaqueButton>
              </motion.div>
            )}
          </AnimatePresence>

          <p className={styles.swipe} aria-hidden="true">
            Swipe to compare all three
          </p>
          <div className={styles.confirmBar}>
            <p className={styles.selection} aria-live="polite">
              {confirmed !== null
                ? `${character(confirmed).name} joins your team.`
                : selectedCard === null
                  ? 'Select a card to draft.'
                  : `${selectedCard.name} · ${selectedCard.factions.join(' · ')}`}
            </p>
            <PlaqueButton
              variant="primary"
              size="lg"
              disabled={selected === null || confirmed !== null}
              onClick={() => {
                setConfirmed(selected);
              }}
            >
              Confirm pick
            </PlaqueButton>
          </div>
        </section>

        <div className={styles.lower}>
          <section className={styles.tray} aria-labelledby="tray-title">
            <h2 id="tray-title" className={styles.panelTitle}>
              Your team
              <span className={styles.private}>
                <EyeOffIcon /> Hidden from your opponent
              </span>
            </h2>
            <ol className={styles.slots}>
              {Array.from({ length: ROSTER_SIZE }, (_, i) => {
                const id = roster[i];
                return (
                  <li key={id ?? `empty-${i}`} className={styles.slot}>
                    {id === undefined ? (
                      <span className={styles.empty}>
                        <span className={styles.emptyNumber}>{i + 1}</span>
                        <span className="visually-hidden">Empty slot</span>
                      </span>
                    ) : (
                      <motion.div
                        layoutId={`draft-${id}`}
                        transition={{ type: 'spring', stiffness: 160, damping: 22 }}
                      >
                        <CharacterCard card={character(id)} size="sm" />
                      </motion.div>
                    )}
                  </li>
                );
              })}
            </ol>
          </section>

          <section className={styles.synergies} aria-labelledby="synergy-title">
            <h2 id="synergy-title" className={styles.panelTitle}>
              Roster synergies
            </h2>
            <ul className={styles.synergyList}>
              {DRAFT_SYNERGIES.roster.map((entry) => {
                const next = entry.nextTier;
                return (
                  <li key={entry.id} className={styles.synergy} data-faction={entry.faction}>
                    <FactionEmblem faction={entry.faction} size={34} />
                    <span className={styles.synergyText}>
                      <span className={styles.synergyName}>
                        {entry.faction} · {entry.count} drafted
                      </span>
                      {next !== null && (
                        <span className={scene.caption}>
                          {next.name} at {next.minimumCount}: {effectsText(next.effects)}
                        </span>
                      )}
                    </span>
                    {next !== null && (
                      <span className={styles.meter} aria-hidden="true">
                        {Array.from({ length: next.minimumCount }, (_, i) => (
                          <span key={i} data-on={i < entry.count ? 'true' : undefined} />
                        ))}
                      </span>
                    )}
                  </li>
                );
              })}
            </ul>
            <p className={scene.demoNote}>
              Demonstration: synergy progress as the server reports it
            </p>
          </section>
        </div>
      </LayoutGroup>
    </div>
  );
}
