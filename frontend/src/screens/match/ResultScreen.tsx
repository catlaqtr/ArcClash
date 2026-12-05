import { motion } from 'motion/react';

import type { MatchView } from '../../api/schemas';
import { ArcSigil } from '../../art/ArcSigil';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { ScoreBoard } from '../../components/ScoreBoard';
import { orderedDuels } from '../../duel/presentationQueue';
import { useNewQuickDuel } from '../../match/useNewQuickDuel';
import page from '../page.module.css';
import { DuelList } from './DuelList';
import styles from './Result.module.css';

/**
 * `status: MATCH_COMPLETE`: the server's winner, the final score and every duel to replay. Quick
 * Duel is the only mode offered, so the result is one set's duel score.
 */
export function ResultScreen({ view }: { view: MatchView }) {
  const creation = useNewQuickDuel();
  const won = view.winner === view.you;
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';
  const { yourDuelWins, opponentDuelWins } = view.score;

  return (
    <div className={`${page.scene} ${styles.result}`}>
      <motion.header
        className={styles.banner}
        data-outcome={won ? 'won' : 'lost'}
        initial={{ opacity: 0, y: 16 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.5, ease: [0.2, 0.8, 0.2, 1] }}
      >
        <ArcSigil size={72} className={styles.sigil} />
        <p className={page.eyebrow}>Quick Duel · complete</p>
        <h1 className={styles.title}>{won ? 'Victory' : 'Defeat'}</h1>
        <p className={page.lede}>
          {won ? 'You' : `The ${opponentName}`} won the set {won ? yourDuelWins : opponentDuelWins}–
          {won ? opponentDuelWins : yourDuelWins} in duels.
        </p>
      </motion.header>

      <div className={styles.score}>
        <ScoreBoard
          setNumber={view.setNumber}
          duelNumber={null}
          yourWins={yourDuelWins}
          opponentWins={opponentDuelWins}
          priority={null}
          opponentName={opponentName}
        />
      </div>

      <nav className={styles.actions} aria-label="What next">
        <PlaqueButton
          variant="primary"
          size="lg"
          disabled={creation.creating}
          aria-busy={creation.creating || undefined}
          onClick={() => {
            void creation.start();
          }}
        >
          {creation.creating ? 'Creating the match…' : 'New Quick Duel'}
        </PlaqueButton>
        <PlaqueLink to="/history">Match history</PlaqueLink>
        <PlaqueLink to="/">Main menu</PlaqueLink>
      </nav>
      {creation.error !== null && (
        <p className={styles.alert} role="alert">
          {creation.error}
        </p>
      )}

      <DuelList
        matchId={view.matchId}
        duels={orderedDuels(view)}
        you={view.you}
        opponentName={opponentName}
        title="Duels"
      />
    </div>
  );
}
