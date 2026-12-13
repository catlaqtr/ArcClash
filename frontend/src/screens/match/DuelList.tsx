import { useId } from 'react';
import { Link } from 'react-router';

import type { DuelResult, DuelSide, PlayerSide } from '../../api/schemas';
import { STANCE_LABEL } from '../../components/stances';
import styles from './DuelList.module.css';

const sideOf = (duel: DuelResult, side: PlayerSide): DuelSide =>
  side === 'PLAYER_ONE' ? duel.playerOne : duel.playerTwo;

function Fighter({ side }: { side: DuelSide }) {
  const final = side.finalStance ?? side.stance;
  return (
    <span className={styles.fighter}>
      <span className={styles.name}>{side.fighter.name}</span>
      <span className={styles.meta}>
        {STANCE_LABEL[side.stance]}
        {final !== side.stance && ` → ${STANCE_LABEL[final]}`}
        {side.magic !== null && ` · ${side.magic.name}`}
      </span>
    </span>
  );
}

/**
 * Resolved duels with their stored outcome and a link to replay each one. Everything shown was
 * revealed by the duel itself.
 */
export function DuelList({
  matchId,
  duels,
  you,
  opponentName,
  title,
}: {
  matchId: string;
  duels: readonly DuelResult[];
  you: PlayerSide;
  opponentName: string;
  title: string;
}) {
  const opponent: PlayerSide = you === 'PLAYER_ONE' ? 'PLAYER_TWO' : 'PLAYER_ONE';
  // A Championship result lists one set per section, so each heading needs its own id.
  const titleId = useId();
  return (
    <section className={styles.list} aria-labelledby={titleId}>
      <h2 id={titleId} className={styles.title}>
        {title}
      </h2>
      <ol className={styles.rows}>
        {duels.map((duel) => {
          const won = duel.winner === you;
          const mine = sideOf(duel, you);
          const theirs = sideOf(duel, opponent);
          return (
            <li
              key={`${duel.setNumber.toString()}-${duel.duelNumber.toString()}`}
              className={styles.row}
              data-outcome={won ? 'won' : 'lost'}
            >
              <span className={styles.number}>
                Duel {duel.duelNumber}
                <span className={styles.event}>{duel.event.name}</span>
              </span>
              <Fighter side={mine} />
              <span className={styles.score}>
                <span className={styles.outcome}>{won ? 'Won' : 'Lost'}</span>
                {mine.finalPower} – {theirs.finalPower}
                {duel.tieBreak !== 'NONE' && (
                  <span className={styles.tie}>
                    tie broken by{' '}
                    {duel.tieBreak === 'FINAL_SPEED' ? 'final Speed' : 'the priority marker'}
                  </span>
                )}
              </span>
              <span className={styles.opponent}>
                <span className={styles.who}>{opponentName}</span>
                <Fighter side={theirs} />
              </span>
              <Link
                className={styles.replay}
                to={`/match/${matchId}/duels/${duel.setNumber.toString()}/${duel.duelNumber.toString()}`}
                aria-label={`Replay duel ${duel.duelNumber.toString()}`}
              >
                Replay
              </Link>
            </li>
          );
        })}
      </ol>
    </section>
  );
}
