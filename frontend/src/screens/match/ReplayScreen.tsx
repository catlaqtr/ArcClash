import type { MatchView } from '../../api/schemas';
import { useMagicLook } from '../../app/useMagicLook';
import { PlaqueLink } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { DuelStage } from '../../duel/DuelStage';
import page from '../page.module.css';
import styles from './Reveal.module.css';

/**
 * `/match/:matchId/duels/:setNumber/:duelNumber`: replays one resolved duel from its stored steps.
 * Only duels the server has resolved are in the view, so nothing unrevealed can be replayed.
 */
export function ReplayScreen({
  view,
  setNumber,
  duelNumber,
}: {
  view: MatchView;
  setNumber: number;
  duelNumber: number;
}) {
  const look = useMagicLook();
  const duel = view.duels.find((d) => d.setNumber === setNumber && d.duelNumber === duelNumber);
  const back = `/match/${view.matchId}`;
  const backLabel = view.status === 'MATCH_COMPLETE' ? 'Back to the result' : 'Back to the match';

  if (duel === undefined) {
    return (
      <StatusPanel
        tone="warning"
        title="No such duel"
        actions={
          <PlaqueLink to={back} variant="primary">
            {backLabel}
          </PlaqueLink>
        }
      >
        <p>This duel has not been fought in this match.</p>
      </StatusPanel>
    );
  }

  return (
    <div className={`${page.scene} ${styles.reveal}`}>
      <header className={styles.head}>
        <div className={page.header}>
          <p className={page.eyebrow}>
            Set {duel.setNumber} · Duel {duel.duelNumber} · Replay
          </p>
          <h1 className={styles.title}>{duel.event.name}</h1>
        </div>
        <PlaqueLink to={back}>{backLabel}</PlaqueLink>
      </header>
      <DuelStage
        duel={duel}
        you={view.you}
        opponentLabel={view.opponent.kind === 'CPU' ? 'CPU' : 'Opponent'}
        magicLook={look}
        whenFinished={
          <PlaqueLink to={back} variant="primary">
            {backLabel}
          </PlaqueLink>
        }
      />
    </div>
  );
}
