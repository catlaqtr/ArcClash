import { AnimatePresence, LayoutGroup, motion } from 'motion/react';
import { useCallback, useEffect, useRef, useState } from 'react';

import { ChevronIcon, EyeOffIcon, StanceIcon } from '../../art/Icons';
import { FactionEmblem } from '../../art/FactionEmblem';
import { CharacterCard } from '../../components/CharacterCard';
import { effectsText } from '../../components/effectText';
import { PlaqueButton } from '../../components/Plaque';
import { STAT_LABEL, STAT_ORDER, STAT_SHORT, statValue } from '../../components/stats';
import { usePresentation } from '../../settings/presentationSettings';
import { character, DRAFT_DEMO, DRAFT_SYNERGIES } from '../demoData';
import scene from '../../screens/page.module.css';
import styles from './DraftScene.module.css';

const ROSTER_SIZE = 5;

export function DraftScene() {
  const [selected, setSelected] = useState<string | null>(null);
  const [confirmed, setConfirmed] = useState<string | null>(null);
  const { reducedMotion } = usePresentation();
  const offerRef = useRef<HTMLUListElement>(null);
  // On phones the three offered cards form a swipe row; this is the one in view.
  const [inView, setInView] = useState(0);
  const offerCount = DRAFT_DEMO.offer.length;
  const roster = confirmed === null ? DRAFT_DEMO.roster : [...DRAFT_DEMO.roster, confirmed];
  const pickNumber = DRAFT_DEMO.roster.length + 1;
  const selectedCard = selected === null ? null : character(selected);

  const reset = () => {
    setSelected(null);
    setConfirmed(null);
    setInView(0);
  };

  // Follow the swipe row: the card nearest the centre is in view; the row's two ends count as
  // the first and last card, which can never be centred.
  useEffect(() => {
    const row = offerRef.current;
    if (row === null) {
      return;
    }
    let frame = 0;
    const update = () => {
      frame = 0;
      const end = row.scrollWidth - row.clientWidth;
      if (end <= 1 || row.scrollLeft <= 1) {
        setInView(0);
        return;
      }
      if (row.scrollLeft >= end - 1) {
        setInView(row.children.length - 1);
        return;
      }
      const box = row.getBoundingClientRect();
      const centre = box.left + box.width / 2;
      let nearest = 0;
      let distance = Number.POSITIVE_INFINITY;
      Array.from(row.children).forEach((child, index) => {
        const rect = child.getBoundingClientRect();
        const d = Math.abs(rect.left + rect.width / 2 - centre);
        if (d < distance) {
          nearest = index;
          distance = d;
        }
      });
      setInView(nearest);
    };
    const onScroll = () => {
      if (frame === 0) {
        frame = requestAnimationFrame(update);
      }
    };
    row.addEventListener('scroll', onScroll, { passive: true });
    return () => {
      row.removeEventListener('scroll', onScroll);
      cancelAnimationFrame(frame);
    };
  }, [confirmed]);

  /** Brings an offered card into the middle of the swipe row (moves only the row). */
  const showCard = useCallback(
    (index: number) => {
      const row = offerRef.current;
      const card = row?.children[index];
      if (row === null || card === undefined) {
        return;
      }
      const box = row.getBoundingClientRect();
      const rect = card.getBoundingClientRect();
      row.scrollTo({
        left: row.scrollLeft + rect.left + rect.width / 2 - (box.left + box.width / 2),
        behavior: reducedMotion ? 'auto' : 'smooth',
      });
    },
    [reducedMotion],
  );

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
                ref={offerRef}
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

          {confirmed === null && (
            <>
              {/* Phones only (CSS): where the swipe row cannot show all three cards at once. */}
              <nav className={styles.offerNav} aria-label="Offered cards">
                <button
                  type="button"
                  className={styles.navArrow}
                  aria-label="Previous offered card"
                  disabled={inView === 0}
                  onClick={() => {
                    showCard(inView - 1);
                  }}
                >
                  <ChevronIcon direction="previous" />
                </button>
                <ol className={styles.dots}>
                  {DRAFT_DEMO.offer.map((id, index) => (
                    <li key={id}>
                      <button
                        type="button"
                        className={styles.dot}
                        aria-label={`${character(id).name}, card ${index + 1} of ${offerCount}`}
                        aria-current={inView === index ? 'true' : undefined}
                        data-selected={selected === id ? 'true' : undefined}
                        onClick={() => {
                          showCard(index);
                        }}
                      />
                    </li>
                  ))}
                </ol>
                <span className={styles.position} aria-hidden="true">
                  {inView + 1} / {offerCount}
                </span>
                <button
                  type="button"
                  className={styles.navArrow}
                  aria-label="Next offered card"
                  disabled={inView === offerCount - 1}
                  onClick={() => {
                    showCard(inView + 1);
                  }}
                >
                  <ChevronIcon />
                </button>
              </nav>

              <table className={styles.compare}>
                <caption className={styles.compareCaption}>Compare all three</caption>
                <thead>
                  <tr>
                    <th scope="col">
                      <span className="visually-hidden">Card</span>
                    </th>
                    {STAT_ORDER.map((stat) => (
                      <th key={stat} scope="col" data-stance={stat}>
                        <StanceIcon stance={stat} />
                        <abbr title={STAT_LABEL[stat]}>{STAT_SHORT[stat]}</abbr>
                      </th>
                    ))}
                  </tr>
                </thead>
                <tbody>
                  {DRAFT_DEMO.offer.map((id, index) => {
                    const card = character(id);
                    return (
                      <tr
                        key={id}
                        data-in-view={inView === index ? 'true' : undefined}
                        data-selected={selected === id ? 'true' : undefined}
                      >
                        <th scope="row">
                          <button
                            type="button"
                            className={styles.compareName}
                            aria-pressed={selected === id}
                            onClick={() => {
                              setSelected(selected === id ? null : id);
                              showCard(index);
                            }}
                          >
                            <FactionEmblem faction={card.factions[0] ?? ''} size="1.2em" />
                            <span>{card.name}</span>
                          </button>
                        </th>
                        {STAT_ORDER.map((stat) => (
                          <td key={stat} data-stance={stat}>
                            {statValue(card, stat)}
                          </td>
                        ))}
                      </tr>
                    );
                  })}
                </tbody>
              </table>
            </>
          )}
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
