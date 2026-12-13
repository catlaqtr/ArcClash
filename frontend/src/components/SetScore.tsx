import type { SetScore as Score } from '../match/championship';
import styles from './SetScore.module.css';

/**
 * A Championship's set score: one diamond per set a side needs, filled for each set won. Shown
 * next to the duel score of the current set, which starts again at 0–0 every set.
 */
export function SetScore({
  score,
  opponentName,
  compact = false,
}: {
  score: Score;
  opponentName: string;
  compact?: boolean;
}) {
  const label = `Championship sets: you ${score.yours.toString()}, ${opponentName} ${score.theirs.toString()}, first to ${score.toWin.toString()}`;
  return (
    <span className={styles.sets} data-compact={compact || undefined} role="img" aria-label={label}>
      <span className={styles.label}>Sets</span>
      <span className={styles.side}>
        {Array.from({ length: score.toWin }, (_, i) => (
          <span key={i} className={styles.pip} data-won={i < score.yours || undefined} />
        ))}
      </span>
      <span className={styles.value} aria-hidden="true">
        {score.yours}–{score.theirs}
      </span>
      <span className={styles.side}>
        {Array.from({ length: score.toWin }, (_, i) => (
          <span key={i} className={styles.pip} data-won={i < score.theirs || undefined} />
        ))}
      </span>
    </span>
  );
}
