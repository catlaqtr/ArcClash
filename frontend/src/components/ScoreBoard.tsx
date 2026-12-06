import { ArcSigil } from '../art/ArcSigil';
import styles from './ScoreBoard.module.css';

export type Seat = 'you' | 'opponent';

function Pips({ wins, needed, label }: { wins: number; needed: number; label: string }) {
  return (
    <span
      className={styles.pips}
      role="img"
      aria-label={`${label}: ${wins} of ${needed} duel wins`}
    >
      {Array.from({ length: needed }, (_, i) => (
        <span key={i} className={styles.pip} data-won={i < wins ? 'true' : undefined} />
      ))}
    </span>
  );
}

function Marker() {
  return (
    <span
      className={styles.marker}
      title="Priority marker: wins a duel that is tied on Duel Power and final Speed"
    >
      <ArcSigil size="1.2em" />
      <span>Priority</span>
    </span>
  );
}

/** Set and duel number, duel wins toward the set (first to 3) and who holds the priority marker. */
export function ScoreBoard({
  setNumber,
  duelNumber,
  yourWins,
  opponentWins,
  winsNeeded = 3,
  priority,
  opponentName = 'Opponent',
}: {
  setNumber: number;
  duelNumber: number | null;
  yourWins: number;
  opponentWins: number;
  winsNeeded?: number;
  priority: Seat | null;
  opponentName?: string;
}) {
  return (
    <section className={styles.frame} aria-label="Score">
      <div className={styles.board}>
        <div className={styles.side} data-seat="you">
          <span className={styles.who}>You</span>
          <Pips wins={yourWins} needed={winsNeeded} label="You" />
          {priority === 'you' && <Marker />}
        </div>
        <div className={styles.center}>
          <span className={styles.set}>Set {setNumber}</span>
          <span className={styles.score} aria-label={`${yourWins} to ${opponentWins}`}>
            {yourWins}
            <span className={styles.dash}>–</span>
            {opponentWins}
          </span>
          {duelNumber !== null && <span className={styles.duel}>Duel {duelNumber}</span>}
        </div>
        <div className={styles.side} data-seat="opponent">
          <span className={styles.who}>{opponentName}</span>
          <Pips wins={opponentWins} needed={winsNeeded} label={opponentName} />
          {priority === 'opponent' && <Marker />}
        </div>
      </div>
    </section>
  );
}
