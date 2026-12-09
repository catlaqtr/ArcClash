import { AnimatePresence, motion } from 'motion/react';
import { useMemo, useRef, useEffect, type ReactNode } from 'react';

import type { DuelResult, DuelSide, PlayerSide, Stance } from '../api/schemas';
import { ArcSigil } from '../art/ArcSigil';
import {
  DiceIcon,
  PauseIcon,
  PlayIcon,
  ReplayIcon,
  ShieldIcon,
  SkipIcon,
  StanceIcon,
  SwapIcon,
} from '../art/Icons';
import { CardBack } from '../components/CardBack';
import { CharacterCard } from '../components/CharacterCard';
import { EventCard } from '../components/EventCard';
import { MagicCard } from '../components/MagicCard';
import { PowerMeter, type PowerSegment } from '../components/PowerMeter';
import { STANCE_LABEL } from '../components/stances';
import type { MagicLook } from '../art/magicTone';
import { usePresentation, type ReplaySpeed } from '../settings/presentationSettings';
import { stageAt, type Chip, type SideStage } from './stage';
import type { Beat } from './stepTimeline';
import { timelineFor } from './stepTimelineV3';
import { useReplay } from './useReplay';
import styles from './DuelStage.module.css';

export interface DuelStageProps {
  readonly duel: DuelResult;
  /** The viewer's seat: shown on the left (desktop) or bottom (mobile). */
  readonly you: PlayerSide;
  readonly opponentLabel?: string;
  /** How a magic card is drawn (from the content's printed effects). */
  readonly magicLook?: (magicId: string) => MagicLook;
  /** An optional note for a chip's source, e.g. to label test-fixture sources in the preview. */
  readonly annotate?: (chip: Chip) => string | null;
  /** Open on the final state instead of playing from the start. */
  readonly startAtEnd?: boolean;
  /** Shown under the winner once the replay has reached the end (e.g. a Continue button). */
  readonly whenFinished?: ReactNode;
}

const other = (side: PlayerSide): PlayerSide =>
  side === 'PLAYER_ONE' ? 'PLAYER_TWO' : 'PLAYER_ONE';

/**
 * Replays one resolved duel from the server's stored steps. Presentation only: every number
 * shown comes from the steps, and the outcome is already final.
 */
export function DuelStage({
  duel,
  you,
  opponentLabel = 'Opponent',
  magicLook,
  annotate,
  startAtEnd = false,
  whenFinished,
}: DuelStageProps) {
  const settings = usePresentation();
  const opponent = other(you);
  const label = (side: PlayerSide) => (side === you ? 'You' : opponentLabel);
  const fighterOf = (side: PlayerSide): DuelSide =>
    side === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo;

  const beats = useMemo(
    () =>
      timelineFor(duel, {
        fighterName: (id) =>
          [duel.playerOne.fighter, duel.playerTwo.fighter].find((f) => f.id === id)?.name ?? id,
        sideLabel: (side) => (side === you ? 'You' : opponentLabel),
      }),
    [duel, you, opponentLabel],
  );
  const replay = useReplay(beats, settings.speed, { atEnd: startAtEnd });
  const stage = useMemo(() => stageAt(beats, replay.cursor), [beats, replay.cursor]);
  const current: Beat | null = stage.beat;

  return (
    <section className={styles.stage} aria-label={`Duel ${duel.duelNumber} resolution`}>
      <div className={styles.arena}>
        <Fighter
          seat="you"
          label={label(you)}
          side={fighterOf(you)}
          state={stage.sides[you]}
          fresh={stage.fresh.filter((c) => c.side === you)}
          active={current?.side === you}
          outcome={stage.winner === null ? null : stage.winner === you ? 'won' : 'lost'}
          magicLook={magicLook}
          annotate={annotate}
        />
        <div className={styles.center}>
          <EventCard event={duel.event} size="sm" className={styles.event} />
          <Spotlight beat={current} stage={stage} you={you} label={label} />
          <p className={styles.caption} aria-hidden="true">
            {current?.narration ?? 'Both fighters were committed in secret. Revealing…'}
          </p>
          {replay.finished && whenFinished !== undefined && (
            <div className={styles.finished}>{whenFinished}</div>
          )}
        </div>
        <Fighter
          seat="opponent"
          label={label(opponent)}
          side={fighterOf(opponent)}
          state={stage.sides[opponent]}
          fresh={stage.fresh.filter((c) => c.side === opponent)}
          active={current?.side === opponent}
          outcome={stage.winner === null ? null : stage.winner === opponent ? 'won' : 'lost'}
          magicLook={magicLook}
          annotate={annotate}
        />
      </div>

      <Controls
        replay={replay}
        total={beats.length}
        speed={settings.speed}
        setSpeed={settings.setSpeed}
      />

      <p className="visually-hidden" aria-live="polite">
        {current?.narration ?? ''}
      </p>
      <Log
        beats={beats}
        cursor={replay.cursor}
        onSelect={(i) => {
          replay.stepTo(i + 1);
        }}
      />
    </section>
  );
}

// --- fighter column ------------------------------------------------------------------------------

function Fighter({
  seat,
  label,
  side,
  state,
  fresh,
  active,
  outcome,
  magicLook,
  annotate,
}: {
  seat: 'you' | 'opponent';
  label: string;
  side: DuelSide;
  state: SideStage;
  fresh: readonly Chip[];
  active: boolean;
  outcome: 'won' | 'lost' | null;
  magicLook: ((id: string) => MagicLook) | undefined;
  annotate: ((chip: Chip) => string | null) | undefined;
}) {
  const segments: PowerSegment[] =
    state.base === null
      ? []
      : [
          { part: 'ATTACK', value: state.base.stats.attack, label: 'Attack' },
          { part: 'DEFENSE', value: state.base.stats.defense, label: 'Defense' },
          { part: 'SPEED', value: state.base.stats.speed, label: 'Speed' },
          {
            part: 'STANCE',
            value: state.base.stanceStatValue,
            label: `${STANCE_LABEL[state.base.stance]} again`,
          },
          { part: 'COUNTER', value: state.counterBonus ?? 0, label: 'Counter bonus' },
          { part: 'DIRECT', value: Math.max(0, state.direct), label: 'Direct modifiers' },
        ];

  return (
    <div
      className={styles.fighter}
      data-seat={seat}
      data-active={active ? 'true' : undefined}
      data-outcome={outcome ?? undefined}
      aria-label={`${label}: ${state.revealed ? side.fighter.name : 'hidden fighter'}`}
      role="group"
    >
      <header className={styles.fighterHead}>
        <span className={styles.seat}>{label}</span>
        {outcome !== null && (
          <span className={styles.outcome} data-outcome={outcome}>
            {outcome === 'won' ? 'Wins' : 'Defeated'}
          </span>
        )}
      </header>

      <div className={styles.cards}>
        <div className={styles.cardSlot}>
          <motion.div
            className={styles.flipper}
            initial={false}
            animate={{ rotateY: state.revealed ? 180 : 0 }}
            transition={{ duration: 0.8, ease: [0.3, 0.7, 0.2, 1] }}
          >
            <div className={styles.faceBack}>
              <CardBack size="lg" label={`${label}: hidden fighter`} />
            </div>
            <div className={styles.faceFront} aria-hidden={!state.revealed}>
              <CharacterCard
                card={side.fighter}
                size="lg"
                stats={state.stats ?? undefined}
                changes={state.changes}
                doubled={state.base?.stance ?? null}
              />
            </div>
          </motion.div>
          <AnimatePresence>
            {state.shield !== 'none' && (
              <motion.span
                key="shield"
                className={styles.shield}
                data-state={state.shield}
                initial={{ opacity: 0, scale: 0.9 }}
                animate={
                  state.shield === 'active'
                    ? { opacity: 1, scale: 1 }
                    : { opacity: [1, 1, 0], scale: [1, 1.08, 1.2] }
                }
                transition={{ duration: state.shield === 'active' ? 0.5 : 1.1 }}
                aria-hidden="true"
              />
            )}
          </AnimatePresence>
          <div className={styles.chips} aria-hidden="true">
            <AnimatePresence>
              {fresh.map((chip, i) => (
                <motion.span
                  key={chip.key}
                  className={styles.chip}
                  data-tone={chip.tone}
                  initial={{ opacity: 0, y: 18, scale: 0.85 }}
                  animate={{ opacity: 1, y: 0, scale: 1 }}
                  exit={{ opacity: 0, y: -14, transition: { duration: 0.3 } }}
                  transition={{ delay: i * 0.12, type: 'spring', stiffness: 420, damping: 24 }}
                >
                  <ChipIcon chip={chip} />
                  <span className={styles.chipText}>{chip.text}</span>
                  {chip.source !== null && <span className={styles.chipSource}>{chip.source}</span>}
                </motion.span>
              ))}
            </AnimatePresence>
          </div>
        </div>

        <div className={styles.magicSlot}>
          {state.revealed ? (
            side.magic === null ? (
              <span className={styles.noMagic}>No magic</span>
            ) : (
              <motion.div
                initial={{ opacity: 0, y: 10 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: 0.5 }}
              >
                <MagicCard
                  card={side.magic}
                  size="sm"
                  tone={magicLook?.(side.magic.id).tone ?? 'boon'}
                  stat={magicLook?.(side.magic.id).stat ?? null}
                />
              </motion.div>
            )
          ) : (
            <CardBack size="sm" label={`${label}: hidden magic choice`} />
          )}
        </div>
      </div>

      <StanceLine state={state} />
      <PowerMeter
        segments={segments}
        total={state.power}
        align={seat === 'opponent' ? 'end' : 'start'}
        emphasis={outcome === 'won'}
      />
      {state.base !== null && (
        <p className={styles.formula}>
          {state.base.stats.attack} + {state.base.stats.defense} + {state.base.stats.speed}
          <span className={styles.formulaStance} data-stance={state.base.stance}>
            {' '}
            + {state.base.stanceStatValue} {STANCE_LABEL[state.base.stance]}
          </span>
          {state.counterBonus !== null && (
            <span className={styles.formulaCounter}> + {state.counterBonus} counter</span>
          )}
          {state.counterCancelled && state.counterBonus === null && (
            <span className={styles.formulaCancel}> · counter cancelled</span>
          )}
        </p>
      )}
      {state.ledger.length > 0 && (
        <ul className={styles.ledger} aria-label={`Effects on ${label}'s fighter`}>
          {state.ledger.map((chip) => {
            const note = annotate?.(chip) ?? null;
            return (
              <li key={chip.key} className={styles.ledgerItem} data-tone={chip.tone}>
                <ChipIcon chip={chip} />
                <span>
                  {chip.text}
                  {chip.source !== null && (
                    <span className={styles.ledgerSource}> · {chip.source}</span>
                  )}
                  {note !== null && <span className={styles.note}> ({note})</span>}
                </span>
              </li>
            );
          })}
        </ul>
      )}
    </div>
  );
}

function ChipIcon({ chip }: { chip: Chip }) {
  switch (chip.tone) {
    case 'shield':
    case 'blocked':
      return <ShieldIcon className={styles.chipIcon} />;
    case 'swap':
      return <SwapIcon className={styles.chipIcon} />;
    case 'stance':
      return <DiceIcon className={styles.chipIcon} />;
    case 'counter':
      return <ArcSigil className={styles.chipIcon} size="1em" />;
    case 'random':
      return <DiceIcon className={styles.chipIcon} />;
    case 'redirect':
      return <SwapIcon className={styles.chipIcon} />;
    default:
      return <span className={styles.chipDot} />;
  }
}

function StanceLine({ state }: { state: SideStage }) {
  if (state.submittedStance === null) {
    return <p className={styles.stanceLine}>Stance hidden</p>;
  }
  const change = state.stanceChange;
  return (
    <p className={styles.stanceLine}>
      <StanceTag
        stance={state.submittedStance}
        struck={change !== null}
        label={change !== null ? 'Chosen' : 'Stance'}
      />
      {change !== null && (
        <>
          <span className={styles.arrow} aria-hidden="true">
            →
          </span>
          <StanceTag stance={change.to} label="Final" />
          {change.random && <DiceIcon className={styles.dice} title="Changed at random" />}
        </>
      )}
    </p>
  );
}

function StanceTag({
  stance,
  struck = false,
  label,
}: {
  stance: Stance;
  struck?: boolean;
  label: string;
}) {
  return (
    <span
      className={styles.stanceTag}
      data-stance={stance}
      data-struck={struck ? 'true' : undefined}
    >
      <span className={styles.stanceTagLabel}>{label}</span>
      <StanceIcon stance={stance} />
      {STANCE_LABEL[stance]}
    </span>
  );
}

// --- centre spotlight ----------------------------------------------------------------------------

function Spotlight({
  beat,
  stage,
  you,
  label,
}: {
  beat: Beat | null;
  stage: ReturnType<typeof stageAt>;
  you: PlayerSide;
  label: (side: PlayerSide) => string;
}) {
  let content: React.ReactNode = <ArcSigil size={72} className={styles.vsSigil} />;
  let tone = 'idle';
  if (stage.winner !== null) {
    const won = stage.winner === you;
    tone = won ? 'victory' : 'defeat';
    const w = stage.sides[stage.winner];
    const l = stage.sides[other(stage.winner)];
    content = (
      <>
        <span className={styles.spotKicker}>
          {label(stage.winner)} take{stage.winner === you ? '' : 's'} the duel
        </span>
        <span className={styles.spotTitle}>{won ? 'Victory' : 'Defeat'}</span>
        <span className={styles.spotScore}>
          {w.finalPower} <span>–</span> {l.finalPower}
        </span>
        {stage.tie !== null && (
          <span className={styles.spotNote}>
            Tie broken by {stage.tie.rule === 'FINAL_SPEED' ? 'final Speed' : 'the priority marker'}
          </span>
        )}
        <span className={styles.spotNote}>
          Both fighters are now spent for the rest of the set.
        </span>
      </>
    );
  } else if (beat !== null) {
    switch (beat.kind) {
      case 'reveal':
        tone = 'reveal';
        content = <span className={styles.spotTitle}>Reveal</span>;
        break;
      case 'negated':
        tone = 'shield';
        content = (
          <>
            <ShieldIcon className={styles.spotIcon} />
            <span className={styles.spotTitle}>Blocked</span>
          </>
        );
        break;
      case 'swap':
        tone = 'swap';
        content = (
          <>
            <SwapIcon className={styles.spotIcon} />
            <span className={styles.spotTitle}>Swap</span>
          </>
        );
        break;
      case 'stance':
        tone = 'stance';
        content = (
          <>
            <DiceIcon className={styles.spotIcon} />
            <span className={styles.spotTitle}>Stance shift</span>
          </>
        );
        break;
      case 'counter-applied': {
        tone = 'counter';
        const side = beat.side ?? you;
        const s = stage.sides[side];
        content = (
          <>
            <span className={styles.spotKicker}>
              {s.stance !== null ? STANCE_LABEL[s.stance] : ''} beats{' '}
              {stage.sides[other(side)].stance !== null
                ? STANCE_LABEL[stage.sides[other(side)].stance as Stance]
                : ''}
            </span>
            <span className={styles.spotTitle}>+{s.counterBonus} Counter</span>
          </>
        );
        break;
      }
      case 'suppressed':
        tone = 'shield';
        content = <span className={styles.spotTitle}>Suppressed</span>;
        break;
      case 'random':
        tone = 'stance';
        content = (
          <>
            <DiceIcon className={styles.spotIcon} />
            <span className={styles.spotTitle}>Random</span>
          </>
        );
        break;
      case 'redirect':
        tone = 'swap';
        content = (
          <>
            <SwapIcon className={styles.spotIcon} />
            <span className={styles.spotTitle}>Redirect</span>
          </>
        );
        break;
      case 'transform':
        tone = 'swap';
        content = <span className={styles.spotTitle}>Transform</span>;
        break;
      case 'base-power':
      case 'final-power':
        tone = 'power';
        content = <span className={styles.spotTitle}>Duel Power</span>;
        break;
      default:
        break;
    }
  }
  return (
    <div className={styles.spotlight} data-tone={tone}>
      <AnimatePresence mode="wait">
        <motion.div
          key={`${tone}-${beat?.kind ?? 'none'}`}
          className={styles.spotInner}
          initial={{ opacity: 0, scale: 0.8 }}
          animate={{ opacity: 1, scale: 1 }}
          exit={{ opacity: 0, scale: 1.1 }}
          transition={{ type: 'spring', stiffness: 300, damping: 22 }}
        >
          {content}
        </motion.div>
      </AnimatePresence>
    </div>
  );
}

// --- controls and log ----------------------------------------------------------------------------

function Controls({
  replay,
  total,
  speed,
  setSpeed,
}: {
  replay: ReturnType<typeof useReplay>;
  total: number;
  speed: ReplaySpeed;
  setSpeed: (speed: ReplaySpeed) => void;
}) {
  const speeds: { value: ReplaySpeed; label: string }[] = [
    { value: 1, label: '1×' },
    { value: 2, label: '2×' },
    { value: 'instant', label: 'Instant' },
  ];
  return (
    <div className={styles.controls} role="toolbar" aria-label="Replay controls">
      <div className={styles.buttons}>
        <button
          type="button"
          className={styles.control}
          onClick={replay.replay}
          aria-label="Replay from the start"
        >
          <ReplayIcon />
        </button>
        {replay.playing ? (
          <button
            type="button"
            className={`${styles.control} ${styles.primary}`}
            onClick={replay.pause}
            aria-label="Pause"
          >
            <PauseIcon />
          </button>
        ) : (
          <button
            type="button"
            className={`${styles.control} ${styles.primary}`}
            onClick={replay.play}
            aria-label={replay.finished ? 'Play again' : 'Play'}
          >
            <PlayIcon />
          </button>
        )}
        <button
          type="button"
          className={styles.control}
          onClick={replay.skip}
          aria-label="Skip to the result"
          disabled={replay.finished}
        >
          <SkipIcon />
        </button>
      </div>
      <div className={styles.progress} aria-label={`Step ${replay.cursor} of ${total}`} role="img">
        <span
          className={styles.progressFill}
          style={{ width: `${((replay.cursor / Math.max(1, total)) * 100).toFixed(1)}%` }}
        />
      </div>
      <div className={styles.speeds} role="group" aria-label="Animation speed">
        {speeds.map((s) => (
          <button
            key={String(s.value)}
            type="button"
            className={styles.speed}
            aria-pressed={speed === s.value}
            onClick={() => {
              setSpeed(s.value);
              if (s.value === 'instant') {
                replay.skip();
              }
            }}
          >
            {s.label}
          </button>
        ))}
      </div>
    </div>
  );
}

function Log({
  beats,
  cursor,
  onSelect,
}: {
  beats: readonly Beat[];
  cursor: number;
  onSelect: (index: number) => void;
}) {
  const listRef = useRef<HTMLOListElement>(null);
  useEffect(() => {
    const list = listRef.current;
    const last = list?.lastElementChild;
    if (list !== null && last instanceof HTMLElement) {
      list.scrollTop = last.offsetTop - list.offsetTop;
    }
  }, [cursor]);
  return (
    <details className={styles.log} open>
      <summary className={styles.logSummary}>
        Resolution log · {cursor}/{beats.length}
      </summary>
      <ol className={styles.logList} ref={listRef} aria-label="Resolution steps">
        {beats.slice(0, cursor).map((beat, i) => (
          <li
            key={i}
            className={styles.logItem}
            data-current={i === cursor - 1 ? 'true' : undefined}
          >
            <button
              type="button"
              className={styles.logButton}
              onClick={() => {
                onSelect(i);
              }}
            >
              <span className={styles.logIndex}>{i + 1}</span>
              {beat.narration}
            </button>
          </li>
        ))}
      </ol>
    </details>
  );
}
