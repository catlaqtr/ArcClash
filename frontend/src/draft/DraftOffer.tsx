import { AnimatePresence, motion } from 'motion/react';
import { useCallback, useEffect, useRef, useState, type ReactNode } from 'react';

import type { Card } from '../api/schemas';
import { FactionEmblem } from '../art/FactionEmblem';
import { ChevronIcon, StanceIcon } from '../art/Icons';
import { CharacterCard } from '../components/CharacterCard';
import { PlaqueButton } from '../components/Plaque';
import { STAT_LABEL, STAT_ORDER, STAT_SHORT, statValue } from '../components/stats';
import { usePresentation } from '../settings/presentationSettings';
import styles from './Draft.module.css';

export interface DraftOfferProps {
  /** The three offered cards, as the server dealt them. */
  readonly offer: readonly Card[];
  readonly selected: string | null;
  readonly onSelect: (characterId: string | null) => void;
  /** While a pick is being sent: the cards cannot be chosen. */
  readonly locked?: boolean;
  /** Shown instead of the cards (the preview's "pick confirmed" state). */
  readonly replacement?: ReactNode;
  /** The live line beside the confirm button. */
  readonly status: string;
  readonly confirmLabel: string;
  readonly confirmDisabled: boolean;
  readonly confirmBusy?: boolean;
  readonly onConfirm: () => void;
}

/**
 * The draft table: three offered cards dealt face up, a confirm bar and, on phones, arrows,
 * position markers and a table comparing all three. Presentation only; the parent sends the pick.
 */
export function DraftOffer({
  offer,
  selected,
  onSelect,
  locked = false,
  replacement,
  status,
  confirmLabel,
  confirmDisabled,
  confirmBusy = false,
  onConfirm,
}: DraftOfferProps) {
  const { reducedMotion } = usePresentation();
  const offerRef = useRef<HTMLUListElement>(null);
  // On phones the three offered cards form a swipe row; this is the one in view.
  const [inView, setInView] = useState(0);
  const offerCount = offer.length;
  const showingOffer = replacement === undefined;
  const offerKey = offer.map((card) => card.id).join(',');

  // A new deal starts at its first card.
  const [shownKey, setShownKey] = useState(offerKey);
  if (shownKey !== offerKey) {
    setShownKey(offerKey);
    setInView(0);
  }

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
  }, [showingOffer, offerKey]);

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

  const toggle = (id: string) => {
    onSelect(selected === id ? null : id);
  };

  return (
    <section className={styles.table} aria-labelledby="offer-title">
      <h2 id="offer-title" className="visually-hidden">
        Offered cards
      </h2>
      <AnimatePresence mode="popLayout">
        {showingOffer ? (
          <motion.ul
            key="offer"
            ref={offerRef}
            className={styles.offer}
            exit={{ opacity: 0, transition: { duration: 0.25 } }}
          >
            {offer.map((card, index) => (
              <motion.li
                key={card.id}
                layoutId={`draft-${card.id}`}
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
                  card={card}
                  size="lg"
                  state={selected === card.id ? 'selected' : locked ? 'disabled' : 'idle'}
                  onSelect={() => {
                    toggle(card.id);
                  }}
                />
              </motion.li>
            ))}
          </motion.ul>
        ) : (
          <motion.div
            key="replacement"
            className={styles.waiting}
            initial={{ opacity: 0 }}
            animate={{ opacity: 1, transition: { delay: 0.35 } }}
          >
            {replacement}
          </motion.div>
        )}
      </AnimatePresence>

      {showingOffer && (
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
              {offer.map((card, index) => (
                <li key={card.id}>
                  <button
                    type="button"
                    className={styles.dot}
                    aria-label={`${card.name}, card ${index + 1} of ${offerCount}`}
                    aria-current={inView === index ? 'true' : undefined}
                    data-selected={selected === card.id ? 'true' : undefined}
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
              {offer.map((card, index) => (
                <tr
                  key={card.id}
                  data-in-view={inView === index ? 'true' : undefined}
                  data-selected={selected === card.id ? 'true' : undefined}
                >
                  <th scope="row">
                    <button
                      type="button"
                      className={styles.compareName}
                      aria-pressed={selected === card.id}
                      disabled={locked}
                      onClick={() => {
                        toggle(card.id);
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
              ))}
            </tbody>
          </table>
        </>
      )}
      <div className={styles.confirmBar}>
        <p className={styles.selection} aria-live="polite">
          {status}
        </p>
        <PlaqueButton
          variant="primary"
          size="lg"
          disabled={confirmDisabled}
          aria-busy={confirmBusy || undefined}
          onClick={onConfirm}
        >
          {confirmLabel}
        </PlaqueButton>
      </div>
    </section>
  );
}
