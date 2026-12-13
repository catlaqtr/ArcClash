import { useArenaRun, useOpenEncounter } from '../../arena/useArenaRun';
import { difficultyLabel } from '../../arena/arenaText';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import styles from './Arena.module.css';

/**
 * E9: after an arena encounter's match, the run's next step in one click: the next encounter while
 * the run goes on, otherwise the run's result. The record comes from the run's view, which the
 * server updated in the transaction that ended the match.
 */
export function ArenaNextStep({ runId }: { runId: string }) {
  const run = useArenaRun(runId);
  const { opening, error, open } = useOpenEncounter();
  const view = run.data ?? null;

  return (
    <nav className={styles.actions} aria-label="What next">
      {view !== null && view.status === 'ENCOUNTERS' && view.nextEncounter !== null && (
        <PlaqueButton
          variant="primary"
          size="lg"
          disabled={opening}
          aria-busy={opening || undefined}
          onClick={() => {
            if (view.nextEncounter !== null) {
              void open(view, view.nextEncounter.encounterNumber);
            }
          }}
        >
          {opening
            ? 'Opening the encounter…'
            : `Next encounter (${difficultyLabel(view.nextEncounter.difficulty)})`}
        </PlaqueButton>
      )}
      {view !== null && (view.status === 'COMPLETE' || view.status === 'ABANDONED') && (
        <PlaqueLink to={`/arena/${runId}`} variant="primary" size="lg">
          Arena result
        </PlaqueLink>
      )}
      <PlaqueLink to={`/arena/${runId}`}>
        {view === null
          ? 'Back to the arena'
          : `Arena run ${view.wins.toString()}–${view.losses.toString()}`}
      </PlaqueLink>
      <PlaqueLink to="/">Main menu</PlaqueLink>
      {error !== null && (
        <p className={styles.alert} role="alert">
          {error}
        </p>
      )}
    </nav>
  );
}
