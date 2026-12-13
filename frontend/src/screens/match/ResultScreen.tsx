import { motion } from 'motion/react';

import type { MatchView } from '../../api/schemas';
import { ArcSigil } from '../../art/ArcSigil';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { ScoreBoard } from '../../components/ScoreBoard';
import { SetScore } from '../../components/SetScore';
import { MODE_LABEL, SETS_TO_WIN } from '../../match/championship';
import { orderedDuels } from '../../duel/presentationQueue';
import { useNewMatch } from '../../match/useNewMatch';
import page from '../page.module.css';
import { ArenaNextStep } from '../arena/ArenaNextStep';
import { DuelList } from './DuelList';
import styles from './Result.module.css';

/**
 * `status: MATCH_COMPLETE`: the server's winner, the final score and every duel to replay. A Quick
 * Duel's result is one set's duel score; a Championship's (E8) is its set score, each set's duel
 * score and the duels of each set.
 */
export function ResultScreen({ view }: { view: MatchView }) {
  const creation = useNewMatch();
  const won = view.winner === view.you;
  const opponentName = view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent';
  const championship = view.mode === 'CHAMPIONSHIP';
  const { yourDuelWins, opponentDuelWins, yourSetWins, opponentSetWins } = view.score;
  const winnerName = won ? 'You' : `The ${opponentName}`;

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
        <p className={page.eyebrow}>
          {view.arena === null
            ? `${MODE_LABEL[view.mode]} · complete`
            : `Draft Arena · encounter ${view.arena.encounterNumber.toString()} complete`}
        </p>
        <h1 className={styles.title}>{won ? 'Victory' : 'Defeat'}</h1>
        {championship ? (
          <p className={page.lede}>
            {winnerName} won the Championship {won ? yourSetWins : opponentSetWins}–
            {won ? opponentSetWins : yourSetWins} in sets.
          </p>
        ) : (
          <p className={page.lede}>
            {winnerName} won the set {won ? yourDuelWins : opponentDuelWins}–
            {won ? opponentDuelWins : yourDuelWins} in duels.
          </p>
        )}
        {championship && (
          <SetScore
            score={{
              yours: yourSetWins,
              theirs: opponentSetWins,
              toWin: SETS_TO_WIN.CHAMPIONSHIP,
            }}
            opponentName={opponentName}
          />
        )}
      </motion.header>

      {championship ? (
        <section aria-labelledby="sets-title">
          <h2 id="sets-title" className="visually-hidden">
            Sets
          </h2>
          <ol className={styles.sets}>
            {view.sets.map((set) => {
              const setWon = set.winner === view.you;
              return (
                <li
                  key={set.setNumber}
                  className={styles.setCard}
                  data-outcome={set.winner === null ? undefined : setWon ? 'won' : 'lost'}
                >
                  <span className={styles.setName}>Set {set.setNumber}</span>
                  <span
                    className={styles.setScore}
                    aria-label={`${set.yourDuelWins.toString()} to ${set.opponentDuelWins.toString()} in duels`}
                  >
                    {set.yourDuelWins}–{set.opponentDuelWins}
                  </span>
                  <span className={styles.setWinner}>
                    {setWon ? 'Won' : `Won by the ${opponentName}`}
                  </span>
                </li>
              );
            })}
          </ol>
        </section>
      ) : (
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
      )}

      {view.arena !== null ? (
        <ArenaNextStep runId={view.arena.runId} />
      ) : (
        <nav className={styles.actions} aria-label="What next">
          <PlaqueButton
            variant="primary"
            size="lg"
            disabled={creation.creating}
            aria-busy={creation.creating || undefined}
            onClick={() => {
              void creation.start(view.mode);
            }}
          >
            {creation.creating ? 'Creating the match…' : `New ${MODE_LABEL[view.mode]}`}
          </PlaqueButton>
          <PlaqueLink to="/history">Match history</PlaqueLink>
          <PlaqueLink to="/">Main menu</PlaqueLink>
        </nav>
      )}
      {creation.error !== null && (
        <p className={styles.alert} role="alert">
          {creation.error}
        </p>
      )}

      {championship ? (
        <div className={styles.setDuels}>
          {view.sets.map((set) => (
            <DuelList
              key={set.setNumber}
              matchId={view.matchId}
              duels={orderedDuels(view).filter((d) => d.setNumber === set.setNumber)}
              you={view.you}
              opponentName={opponentName}
              title={`Set ${set.setNumber.toString()} duels`}
            />
          ))}
        </div>
      ) : (
        <DuelList
          matchId={view.matchId}
          duels={orderedDuels(view)}
          you={view.you}
          opponentName={opponentName}
          title="Duels"
        />
      )}
    </div>
  );
}
