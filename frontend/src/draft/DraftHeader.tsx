import { SetScore } from '../components/SetScore';
import type { SetScore as Score } from '../match/championship';
import page from '../screens/page.module.css';
import { ROSTER_SIZE } from './constants';
import styles from './Draft.module.css';

/**
 * "Set n · Draft", the pick number and one diamond per pick (made, now, later); in a Championship
 * also the set score.
 */
export function DraftHeader({
  setNumber,
  pickNumber,
  picked,
  sets = null,
  opponentName = 'Opponent',
}: {
  setNumber: number;
  /** E8: the Championship's set score; null for a Quick Duel. */
  sets?: Score | null;
  opponentName?: string;
  /** The pick being made (1–5). */
  pickNumber: number;
  /** How many picks are already made. */
  picked: number;
}) {
  return (
    <header className={styles.head}>
      <div className={page.header}>
        <p className={page.eyebrow}>Set {setNumber} · Draft</p>
        {sets !== null && <SetScore score={sets} opponentName={opponentName} />}
        <h1 className={page.title}>
          Pick {pickNumber} <span className={styles.of}>of {ROSTER_SIZE}</span>
        </h1>
        <p className={page.lede}>
          Choose one of three cards dealt from your 21. The other two leave this set&apos;s draft
          for good.
          {setNumber > 1 && ' Every set is drafted afresh from your whole deck.'}
        </p>
      </div>
      <ol className={styles.progress} aria-label={`Pick ${pickNumber} of ${ROSTER_SIZE}`}>
        {Array.from({ length: ROSTER_SIZE }, (_, i) => (
          <li
            key={i}
            className={styles.step}
            data-state={i < picked ? 'done' : i === picked ? 'current' : undefined}
          >
            <span className="visually-hidden">
              Pick {i + 1}: {i < picked ? 'made' : i === picked ? 'now' : 'later'}
            </span>
          </li>
        ))}
      </ol>
    </header>
  );
}
