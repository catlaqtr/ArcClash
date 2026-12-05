import { AnimatePresence, motion } from 'motion/react';
import { useCallback, useEffect, useState } from 'react';

import type { Stance } from '../../api/schemas';
import { ArcSigil } from '../../art/ArcSigil';
import { EyeOffIcon, ReplayIcon } from '../../art/Icons';
import { CardBack } from '../../components/CardBack';
import { CharacterCard } from '../../components/CharacterCard';
import { CounterDiagram } from '../../components/CounterDiagram';
import { effectsText } from '../../components/effectText';
import { EventBanner } from '../../components/EventBanner';
import { EventCard } from '../../components/EventCard';
import { MagicCard } from '../../components/MagicCard';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { ScoreBoard } from '../../components/ScoreBoard';
import { StancePicker } from '../../components/StancePicker';
import { STANCE_LABEL } from '../../components/stances';
import {
  BATTLEFIELD_DEMO as DEMO,
  BATTLEFIELD_SYNERGIES as SYNERGIES,
  character,
  CONTENT,
  event,
  magic,
  magicLook,
} from '../demoData';
import scene from '../../screens/page.module.css';
import styles from './BattlefieldScene.module.css';

const OPPONENT_HIDDEN_FIGHTERS = 3;

/** How long the event announcement stays up unless dismissed. Provisional default (owner, F2). */
const EVENT_ANNOUNCEMENT_MS = 3200;

export function BattlefieldScene() {
  const activeEvent = event(DEMO.event);
  const [fighter, setFighter] = useState<string | null>('ninja_mist_runner');
  const [stance, setStance] = useState<Stance | null>('SPEED');
  const [magicId, setMagicId] = useState<string | null>(null);
  const [locked, setLocked] = useState(false);
  const [opponentReady, setOpponentReady] = useState(false);
  const [banner, setBanner] = useState(true);

  useEffect(() => {
    if (!banner) {
      return;
    }
    const timer = setTimeout(() => {
      setBanner(false);
    }, EVENT_ANNOUNCEMENT_MS);
    return () => {
      clearTimeout(timer);
    };
  }, [banner]);

  useEffect(() => {
    if (!locked) {
      return;
    }
    const timer = setTimeout(() => {
      setOpponentReady(true);
    }, 1400);
    return () => {
      clearTimeout(timer);
    };
  }, [locked]);

  const reset = () => {
    setLocked(false);
    setOpponentReady(false);
  };
  const dismissBanner = useCallback(() => {
    setBanner(false);
  }, []);

  const chosen = fighter === null ? null : character(fighter);
  const synergiesOf = (id: string) =>
    SYNERGIES.fighters.find((f) => f.characterId === id)?.synergies ?? [];
  const previous =
    SYNERGIES.previousFighterId === null ? null : character(SYNERGIES.previousFighterId);

  return (
    <div className={styles.board}>
      <h1 className="visually-hidden">Battlefield: set 1, duel 3</h1>
      <EventBanner
        event={activeEvent}
        visible={banner}
        label="Duel 3 battlefield event"
        onDismiss={dismissBanner}
      />

      {/* --- opponent ------------------------------------------------------------------------ */}
      <section className={styles.opponent} aria-labelledby="opp-title">
        <div className={styles.seat}>
          <span className={styles.avatar} aria-hidden="true">
            <ArcSigil size={30} />
          </span>
          <div>
            <h2 id="opp-title" className={styles.seatName}>
              CPU opponent
            </h2>
            <p className={styles.seatMeta}>
              {OPPONENT_HIDDEN_FIGHTERS} fighters left · 1 magic unrevealed
            </p>
          </div>
          <span
            className={styles.status}
            data-ready={opponentReady ? 'true' : undefined}
            aria-live="polite"
          >
            {opponentReady ? 'Locked in' : 'Choosing…'}
          </span>
        </div>
        <div className={styles.oppGroup}>
          <span className={styles.groupLabel}>Hand</span>
          <ul className={styles.oppHand}>
            {Array.from({ length: OPPONENT_HIDDEN_FIGHTERS }, (_, i) => (
              <li key={i}>
                <CardBack size="sm" label="Unplayed opponent fighter" />
              </li>
            ))}
          </ul>
        </div>
        <div className={styles.oppGroup}>
          <span className={styles.groupLabel}>Fought</span>
          <ul className={styles.oppHand}>
            {DEMO.opponentRevealed.map((id) => (
              <li key={id}>
                <CharacterCard card={character(id)} size="sm" state="consumed" />
              </li>
            ))}
          </ul>
        </div>
        <div className={styles.oppGroup}>
          <span className={styles.groupLabel}>Magic</span>
          <ul className={styles.oppHand}>
            {DEMO.opponentRevealedMagic.map((id) => (
              <li key={id}>
                <MagicCard card={magic(id)} {...magicLook(id)} size="sm" state="used" />
              </li>
            ))}
            <li>
              <CardBack size="sm" label="Unrevealed opponent magic" />
            </li>
          </ul>
        </div>
      </section>

      {/* --- the field ------------------------------------------------------------------------ */}
      <section className={styles.field} aria-label="Battlefield">
        <div className={styles.info}>
          <ScoreBoard
            setNumber={1}
            duelNumber={3}
            yourWins={1}
            opponentWins={1}
            priority="you"
            opponentName="CPU"
          />
          <div className={styles.eventBox}>
            <EventCard event={activeEvent} size="sm" />
            <button
              type="button"
              className={styles.announce}
              aria-label="Announce the event again"
              title="Announce the event again"
              onClick={() => {
                setBanner(true);
              }}
            >
              <ReplayIcon />
            </button>
          </div>
        </div>

        <div className={styles.arena}>
          <div className={styles.slot}>
            <span className={styles.slotLabel}>You</span>
            <AnimatePresence mode="wait">
              {chosen === null ? (
                <motion.span
                  key="empty"
                  className={styles.slotEmpty}
                  initial={{ opacity: 0 }}
                  animate={{ opacity: 1 }}
                >
                  Choose a fighter
                </motion.span>
              ) : (
                <motion.div
                  key={chosen.id}
                  className={styles.slotCard}
                  data-locked={locked ? 'true' : undefined}
                  initial={{ opacity: 0, y: 30, scale: 0.9 }}
                  animate={{ opacity: 1, y: 0, scale: 1 }}
                  exit={{ opacity: 0, y: 20, scale: 0.92 }}
                  transition={{ type: 'spring', stiffness: 220, damping: 22 }}
                >
                  <CharacterCard card={chosen} size="md" />
                  {stance !== null && (
                    <span className={styles.stanceTag} data-stance={stance}>
                      {STANCE_LABEL[stance]}
                    </span>
                  )}
                  {locked && <span className={styles.seal}>Locked</span>}
                </motion.div>
              )}
            </AnimatePresence>
          </div>

          <div className={styles.versus} aria-hidden="true">
            <ArcSigil size={64} />
            <span>VS</span>
          </div>

          <div className={styles.slot}>
            <span className={styles.slotLabel}>CPU</span>
            <div className={styles.slotCard} data-locked={opponentReady ? 'true' : undefined}>
              {opponentReady ? (
                <CardBack size="md" label="Opponent's committed fighter, hidden until the reveal" />
              ) : (
                <span className={styles.slotEmpty}>
                  <span className={styles.thinking} aria-hidden="true">
                    <span />
                    <span />
                    <span />
                  </span>
                  Choosing…
                </span>
              )}
            </div>
          </div>
        </div>
      </section>

      {/* --- your side ------------------------------------------------------------------------- */}
      <section className={styles.you} aria-labelledby="you-title">
        <div className={styles.rosterHead}>
          <h2 id="you-title" className={styles.panelTitle}>
            Your team
          </h2>
          <ul className={styles.pills} aria-label="Roster synergies">
            {SYNERGIES.roster.map((entry) => (
              <li
                key={entry.id}
                className={styles.pill}
                data-faction={entry.faction}
                data-active={entry.activeTier !== null ? 'true' : undefined}
              >
                {entry.activeTier !== null
                  ? `${entry.activeTier.name} active`
                  : `${entry.faction} ${entry.count}/${entry.nextTier?.minimumCount ?? '–'}`}
              </li>
            ))}
          </ul>
        </div>
        {previous !== null && (
          <p className={styles.previous}>
            Last fighter: <strong>{previous.name}</strong>
            {SYNERGIES.battleOrder.map((order) => (
              <span key={order.id}>
                {' '}
                · {order.name} ready for a {order.toFaction}
              </span>
            ))}
          </p>
        )}
        <ul className={styles.roster}>
          {DEMO.roster.map(({ id, played }) => {
            const card = character(id);
            const synergies = played ? [] : synergiesOf(id);
            return (
              <li key={id} className={styles.rosterItem}>
                <CharacterCard
                  card={card}
                  size="md"
                  state={
                    played ? 'consumed' : fighter === id ? 'selected' : locked ? 'disabled' : 'idle'
                  }
                  onSelect={
                    played || locked
                      ? undefined
                      : () => {
                          setFighter(fighter === id ? null : id);
                        }
                  }
                />
                {synergies.length > 0 && (
                  <ul className={styles.chips} aria-label={`${card.name} synergies`}>
                    {synergies.map((s) => (
                      <li key={s.id} className={styles.chip} data-type={s.type}>
                        <span className={styles.chipName}>{s.name}</span> {effectsText(s.effects)}
                      </li>
                    ))}
                  </ul>
                )}
              </li>
            );
          })}
        </ul>
      </section>

      <section className={styles.command} aria-labelledby="command-title">
        <h2 id="command-title" className="visually-hidden">
          Your choice for duel 3
        </h2>
        <div className={styles.commandGroup}>
          <h3 className={styles.panelTitle} id="stance-title">
            Stance
          </h3>
          <CounterDiagram
            highlight={stance}
            counterBonus={CONTENT.counterBonus}
            className={styles.diagram}
          />
          <StancePicker value={stance} onChange={setStance} disabled={locked} label="Stance" />
        </div>
        <div className={styles.commandGroup}>
          <h3 className={styles.panelTitle}>Magic · optional</h3>
          <ul className={styles.magicHand}>
            {DEMO.magic.map(({ id, used }) => (
              <li key={id}>
                <MagicCard
                  card={magic(id)}
                  {...magicLook(id)}
                  size="sm"
                  state={used ? 'used' : magicId === id ? 'selected' : locked ? 'disabled' : 'idle'}
                  onSelect={
                    used || locked
                      ? undefined
                      : () => {
                          setMagicId(magicId === id ? null : id);
                        }
                  }
                />
              </li>
            ))}
          </ul>
        </div>
        <div className={styles.commit}>
          <p className={styles.summary} aria-live="polite">
            {chosen === null || stance === null
              ? 'Choose a fighter and a stance.'
              : `${chosen.name} · ${STANCE_LABEL[stance]} · ${magicId === null ? 'no magic' : magic(magicId).name}`}
          </p>
          {!locked ? (
            <PlaqueButton
              variant="primary"
              size="lg"
              disabled={chosen === null || stance === null}
              onClick={() => {
                setLocked(true);
              }}
            >
              Lock in
            </PlaqueButton>
          ) : (
            <div className={styles.lockedActions}>
              {opponentReady ? (
                <PlaqueLink to="/preview/duel" variant="primary" size="lg">
                  Reveal
                </PlaqueLink>
              ) : (
                <p className={styles.waitingText}>Waiting for the opponent…</p>
              )}
              <PlaqueButton onClick={reset}>Reset demo</PlaqueButton>
            </div>
          )}
          <p className={styles.hidden}>
            <EyeOffIcon /> Your choice stays hidden until both sides lock in.
          </p>
        </div>
      </section>

      <p className={`${scene.demoNote} ${styles.note}`}>
        Demonstration board: hand-written state in the server&apos;s view shape. In a match, lock-in
        sends a command and the server resolves the duel.
      </p>
    </div>
  );
}
