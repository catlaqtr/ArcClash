import { motion } from 'motion/react';

import type { MatchView } from '../../api/schemas';
import { ArcSigil } from '../../art/ArcSigil';
import { PlaqueButton } from '../../components/Plaque';
import { SetScore } from '../../components/SetScore';
import { SETS_TO_WIN } from '../../match/championship';
import page from '../page.module.css';
import { DuelList } from './DuelList';
import styles from './Result.module.css';

/**
 * E8: between two sets of a Championship, the set that was just decided (the server's stored
 * result), the Championship's set score and what the next set starts with. Presentation only: the
 * server has already started the next set, so a reload simply continues to its draft.
 */
export function SetResultScreen({
  view,
  setNumber,
  onContinue,
}: {
  view: MatchView;
  /** The decided set to show. */
  setNumber: number;
  onContinue: () => void;
}) {
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';
  const set = view.sets.find((s) => s.setNumber === setNumber);
  const decided = view.sets.filter((s) => s.winner !== null && s.setNumber <= setNumber);
  const yours = decided.filter((s) => s.winner === view.you).length;
  const theirs = decided.length - yours;
  const won = set?.winner === view.you;
  const duels = view.duels
    .filter((d) => d.setNumber === setNumber)
    .sort((a, b) => a.duelNumber - b.duelNumber);
  const next = setNumber + 1;
  const deciding =
    yours === SETS_TO_WIN.CHAMPIONSHIP - 1 && theirs === SETS_TO_WIN.CHAMPIONSHIP - 1;

  return (
    <div className={`${page.scene} ${styles.result}`}>
      <motion.header
        className={styles.banner}
        data-outcome={won ? 'won' : 'lost'}
        initial={{ opacity: 0, y: 16 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.5, ease: [0.2, 0.8, 0.2, 1] }}
      >
        <ArcSigil size={56} className={styles.sigil} />
        <p className={page.eyebrow}>Championship · set {setNumber} complete</p>
        <h1 className={styles.title}>{won ? 'Set won' : 'Set lost'}</h1>
        {set !== undefined && (
          <p className={page.lede}>
            {won ? 'You' : `The ${opponentName}`} took set {setNumber}{' '}
            {won ? set.yourDuelWins : set.opponentDuelWins}–
            {won ? set.opponentDuelWins : set.yourDuelWins} in duels.
          </p>
        )}
        <SetScore
          score={{ yours, theirs, toWin: SETS_TO_WIN.CHAMPIONSHIP }}
          opponentName={opponentName}
        />
      </motion.header>

      <section className={styles.next} aria-labelledby="next-set-title">
        <h2 id="next-set-title" className={styles.nextTitle}>
          {deciding ? `Set ${next.toString()} decides the Championship` : `Set ${next.toString()}`}
        </h2>
        <p>
          Both sides keep their decks. Everything else starts again: a new draft of five from your
          21 characters, two magic chosen again from your eight, a new random first event and a new
          priority marker. Fighters and magic used in earlier sets are available again.
        </p>
        <PlaqueButton variant="primary" size="lg" onClick={onContinue}>
          {`Draft set ${next.toString()}`}
        </PlaqueButton>
      </section>

      <DuelList
        matchId={view.matchId}
        duels={duels}
        you={view.you}
        opponentName={opponentName}
        title={`Set ${setNumber.toString()} duels`}
      />
    </div>
  );
}
