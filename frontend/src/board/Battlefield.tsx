import { AnimatePresence, motion } from 'motion/react';
import { useCallback, useEffect, useState, type ReactNode } from 'react';

import type {
  Card,
  GameEvent,
  MagicCard as MagicCardData,
  Stance,
  YourSynergies,
} from '../api/schemas';
import { ArcSigil } from '../art/ArcSigil';
import { EyeOffIcon, ReplayIcon } from '../art/Icons';
import type { MagicLook } from '../art/magicTone';
import { CardBack } from '../components/CardBack';
import { CharacterCard } from '../components/CharacterCard';
import { CounterDiagram } from '../components/CounterDiagram';
import { effectsText } from '../components/effectText';
import { EventBanner } from '../components/EventBanner';
import { EventCard } from '../components/EventCard';
import { MagicCard } from '../components/MagicCard';
import { ScoreBoard, type Seat } from '../components/ScoreBoard';
import { StancePicker } from '../components/StancePicker';
import { STANCE_LABEL } from '../components/stances';
import type { SetScore as SetScoreData } from '../match/championship';
import styles from './Board.module.css';

/** How long the event announcement stays up unless dismissed. Provisional default (owner, F2). */
export const EVENT_ANNOUNCEMENT_MS = 3200;

/** The player's secret choice for this duel, before it is sent. */
export interface DuelChoice {
  readonly fighter: string | null;
  readonly stance: Stance | null;
  readonly magic: string | null;
}

/** Only what the server reveals about the opponent: never its unplayed cards or its choice. */
export interface OpponentSeat {
  readonly name: string;
  /** It has committed for this duel (readiness only, never what it chose). */
  readonly ready: boolean;
  readonly fightersRemaining: number;
  readonly revealedFighters: readonly Card[];
  readonly revealedMagic: readonly MagicCardData[];
  /** Selected magic not yet revealed: public, as every player selects the same number. */
  readonly unrevealedMagic: number;
}

export interface BattlefieldProps {
  readonly setNumber: number;
  /** E8: the Championship's set score; null or absent for a Quick Duel. */
  readonly sets?: SetScoreData | null;
  readonly duelNumber: number;
  readonly yourWins: number;
  readonly opponentWins: number;
  readonly priority: Seat | null;
  readonly event: GameEvent | null;
  /** Who chose the event, for example. */
  readonly eventNote?: string | null;
  readonly opponent: OpponentSeat;
  readonly roster: readonly { readonly card: Card; readonly played: boolean }[];
  readonly synergies: YourSynergies | null;
  readonly magic: readonly { readonly card: MagicCardData; readonly used: boolean }[];
  readonly magicLook: (magicId: string) => MagicLook;
  /** The counter bonus of the match's ruleset, or null when it is not known to the client. */
  readonly counterBonus: number | null;
  readonly choice: DuelChoice;
  readonly onChoice: (choice: DuelChoice) => void;
  /** The choice is committed or being sent: the controls are read-only. */
  readonly locked: boolean;
  /** The commit area below the summary: the lock-in button, messages. */
  readonly actions: ReactNode;
  /** Shown under the board: the demonstration note, the duels fought so far. */
  readonly footer?: ReactNode;
  /**
   * Contract v3: why the server would refuse a magic card with the current fighter and stance
   * (from the server's own checks), or null when it is allowed. A refused card cannot be chosen.
   */
  readonly magicRefusal?: (magicId: string) => string | null;
  /** Contract v3: the synergy preview, shown in place of the contract-v2 synergy pills. */
  readonly synergyPanel?: ReactNode;
  /** Contract v3: the synergies the server would select for a remaining fighter. */
  readonly fighterSynergies?: (
    characterId: string,
  ) => readonly { id: string; name: string; text: string; type: string }[];
}

/**
 * The duel board: the opponent's public side at the top, the event, score and the two committed
 * slots in the centre, your team and your secret choice below. Presentation only: the caller sends
 * the choice and the server resolves the duel.
 */
export function Battlefield({
  setNumber,
  sets = null,
  duelNumber,
  yourWins,
  opponentWins,
  priority,
  event,
  eventNote = null,
  opponent,
  roster,
  synergies,
  magic,
  magicLook,
  counterBonus,
  choice,
  onChoice,
  locked,
  actions,
  footer,
  magicRefusal,
  synergyPanel,
  fighterSynergies,
}: BattlefieldProps) {
  // The event is announced when the board opens (once per duel: callers key the board by duel).
  const [banner, setBanner] = useState(event !== null);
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
  const dismissBanner = useCallback(() => {
    setBanner(false);
  }, []);

  const chosen = roster.find((entry) => entry.card.id === choice.fighter)?.card ?? null;
  const chosenMagic = magic.find((entry) => entry.card.id === choice.magic)?.card ?? null;
  const synergiesOf = (id: string) =>
    fighterSynergies !== undefined
      ? fighterSynergies(id).map((s) => ({ id: s.id, name: s.name, type: s.type, text: s.text }))
      : (synergies?.fighters.find((f) => f.characterId === id)?.synergies ?? []).map((s) => ({
          id: s.id,
          name: s.name,
          type: s.type,
          text: effectsText(s.effects),
        }));
  const previous =
    synergies?.previousFighterId == null
      ? null
      : (roster.find((entry) => entry.card.id === synergies.previousFighterId)?.card ?? null);

  return (
    <div className={styles.board}>
      <h1 className="visually-hidden">
        Battlefield: set {setNumber}, duel {duelNumber}
      </h1>
      <EventBanner
        event={event}
        visible={banner}
        label={`Duel ${duelNumber} battlefield event`}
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
              {opponent.name} opponent
            </h2>
            <p className={styles.seatMeta}>
              {opponent.fightersRemaining} fighter{opponent.fightersRemaining === 1 ? '' : 's'} left
              · {opponent.unrevealedMagic} magic unrevealed
            </p>
          </div>
          <span
            className={styles.status}
            data-ready={opponent.ready ? 'true' : undefined}
            aria-live="polite"
          >
            {opponent.ready ? 'Locked in' : 'Choosing…'}
          </span>
        </div>
        <div className={styles.oppGroup}>
          <span className={styles.groupLabel}>Hand</span>
          <ul className={styles.oppHand} aria-label="Opponent's unplayed fighters">
            {Array.from({ length: opponent.fightersRemaining }, (_, i) => (
              <li key={i}>
                <CardBack size="sm" label="Unplayed opponent fighter" />
              </li>
            ))}
          </ul>
        </div>
        {opponent.revealedFighters.length > 0 && (
          <div className={styles.oppGroup}>
            <span className={styles.groupLabel}>Fought</span>
            <ul className={styles.oppHand} aria-label="Opponent's revealed fighters">
              {opponent.revealedFighters.map((card) => (
                <li key={card.id}>
                  <CharacterCard card={card} size="sm" state="consumed" />
                </li>
              ))}
            </ul>
          </div>
        )}
        <div className={styles.oppGroup}>
          <span className={styles.groupLabel}>Magic</span>
          <ul className={styles.oppHand} aria-label="Opponent's magic">
            {opponent.revealedMagic.map((card) => (
              <li key={card.id}>
                <MagicCard card={card} {...magicLook(card.id)} size="sm" state="used" />
              </li>
            ))}
            {Array.from({ length: opponent.unrevealedMagic }, (_, i) => (
              <li key={`hidden-${String(i)}`}>
                <CardBack size="sm" label="Unrevealed opponent magic" />
              </li>
            ))}
          </ul>
        </div>
      </section>

      {/* --- the field ------------------------------------------------------------------------ */}
      <section className={styles.field} aria-label="Battlefield">
        <div className={styles.info}>
          <ScoreBoard
            setNumber={setNumber}
            duelNumber={duelNumber}
            yourWins={yourWins}
            opponentWins={opponentWins}
            priority={priority}
            opponentName={opponent.name}
            sets={sets}
          />
          {event !== null && (
            <div className={styles.eventBox}>
              <EventCard event={event} size="sm" />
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
          )}
          {eventNote !== null && <p className={styles.eventNote}>{eventNote}</p>}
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
                  {choice.stance !== null && (
                    <span className={styles.stanceTag} data-stance={choice.stance}>
                      {STANCE_LABEL[choice.stance]}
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
            <span className={styles.slotLabel}>{opponent.name}</span>
            <div className={styles.slotCard} data-locked={opponent.ready ? 'true' : undefined}>
              {opponent.ready ? (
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
          {synergies !== null && synergies.roster.length > 0 && (
            <ul className={styles.pills} aria-label="Roster synergies">
              {synergies.roster.map((entry) => (
                <li
                  key={entry.id}
                  className={styles.pill}
                  data-faction={entry.faction}
                  data-active={entry.activeTier !== null ? 'true' : undefined}
                >
                  {entry.activeTier !== null
                    ? `${entry.activeTier.name} active`
                    : `${entry.faction} ${String(entry.count)}/${entry.nextTier?.minimumCount.toString() ?? '–'}`}
                </li>
              ))}
            </ul>
          )}
        </div>
        {previous !== null && (
          <p className={styles.previous}>
            Last fighter: <strong>{previous.name}</strong>
            {synergies?.battleOrder.map((order) => (
              <span key={order.id}>
                {' '}
                · {order.name} ready for a {order.toFaction}
              </span>
            ))}
          </p>
        )}
        {synergyPanel}
        <ul className={styles.roster}>
          {roster.map(({ card, played }) => {
            const applied = played ? [] : synergiesOf(card.id);
            return (
              <li key={card.id} className={styles.rosterItem}>
                <CharacterCard
                  card={card}
                  size="md"
                  state={
                    played
                      ? 'consumed'
                      : choice.fighter === card.id
                        ? 'selected'
                        : locked
                          ? 'disabled'
                          : 'idle'
                  }
                  onSelect={
                    played || locked
                      ? undefined
                      : () => {
                          onChoice({
                            ...choice,
                            fighter: choice.fighter === card.id ? null : card.id,
                          });
                        }
                  }
                />
                {applied.length > 0 && (
                  <ul className={styles.chips} aria-label={`${card.name} synergies`}>
                    {applied.map((s) => (
                      <li key={s.id} className={styles.chip} data-type={s.type} title={s.text}>
                        <span className={styles.chipName}>{s.name}</span>
                        {fighterSynergies === undefined ? ` ${s.text}` : null}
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
          Your choice for duel {duelNumber}
        </h2>
        <div className={styles.commandGroup}>
          <h3 className={styles.panelTitle}>Stance</h3>
          <CounterDiagram
            highlight={choice.stance}
            counterBonus={counterBonus}
            className={styles.diagram}
          />
          <StancePicker
            value={choice.stance}
            onChange={(stance) => {
              onChoice({ ...choice, stance });
            }}
            disabled={locked}
            label="Stance"
          />
        </div>
        <div className={styles.commandGroup}>
          <h3 className={styles.panelTitle}>Magic · optional</h3>
          {magic.length === 0 ? (
            <p className={styles.previous}>No magic selected for this set.</p>
          ) : (
            <ul className={styles.magicHand}>
              {magic.map(({ card, used }) => {
                const refusal = used ? null : (magicRefusal?.(card.id) ?? null);
                const selected = choice.magic === card.id;
                return (
                  <li key={card.id}>
                    <MagicCard
                      card={card}
                      {...magicLook(card.id)}
                      size="sm"
                      state={
                        used
                          ? 'used'
                          : selected
                            ? 'selected'
                            : locked || refusal !== null
                              ? 'disabled'
                              : 'idle'
                      }
                      onSelect={
                        used || locked || (refusal !== null && !selected)
                          ? undefined
                          : () => {
                              onChoice({
                                ...choice,
                                magic: selected ? null : card.id,
                              });
                            }
                      }
                    />
                    {refusal !== null && (
                      <p className={styles.refusal} role={selected ? 'alert' : undefined}>
                        {refusal}
                      </p>
                    )}
                  </li>
                );
              })}
            </ul>
          )}
        </div>
        <div className={styles.commit}>
          <p className={styles.summary} aria-live="polite">
            {chosen === null || choice.stance === null
              ? 'Choose a fighter and a stance.'
              : `${chosen.name} · ${STANCE_LABEL[choice.stance]} · ${chosenMagic === null ? 'no magic' : chosenMagic.name}`}
          </p>
          {actions}
          <p className={styles.hidden}>
            <EyeOffIcon /> Your choice stays hidden until both sides lock in.
          </p>
        </div>
      </section>

      {footer !== undefined && <div className={styles.note}>{footer}</div>}
    </div>
  );
}
