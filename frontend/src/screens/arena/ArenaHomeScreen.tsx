import { useMemo } from 'react';
import { Link } from 'react-router';

import { arenaStatusLabel } from '../../api/arenaSchemas';
import { useServices } from '../../app/servicesContext';
import { useDevelopmentContent } from '../../app/useContent';
import { DIFFICULTY_STEPS } from '../../arena/arenaText';
import { useStartArenaRun } from '../../arena/useArenaRun';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { formatWhen } from '../../session/matchLabels';
import page from '../page.module.css';
import styles from './Arena.module.css';

/**
 * E9: the Draft Arena's introduction (specification 13.4): how the deck draft and the run work, a
 * new run on the development pack with CPU decks, and this browser's runs.
 */
export function ArenaHomeScreen() {
  const services = useServices();
  const development = useDevelopmentContent();
  const pack = development.data?.packs.find((p) => p.cpu !== undefined) ?? null;
  const { starting, error, start } = useStartArenaRun();
  const runs = useMemo(
    () => services.runs.list().filter((r) => services.credentials.token(r.runId) !== null),
    [services],
  );

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Development content</p>
        <h1 className={page.title}>Draft Arena</h1>
        <p className={page.lede}>
          Draft a temporary deck one pick at a time, then take it as far as it goes against
          increasingly strong CPU opponents.
        </p>
      </header>

      <section className={styles.intro} aria-labelledby="arena-how">
        <h2 id="arena-how" className={page.sectionTitle}>
          How a run works
        </h2>
        <ol className={styles.steps}>
          <li>
            <strong>Draft 21 characters.</strong> Each pick offers three characters from the
            complete collection; take one. A card is never offered twice in a run.
          </li>
          <li>
            <strong>Draft 8 magic cards.</strong> Each pick offers three cards: universal magic, or
            faction magic for a faction you drafted.
          </li>
          <li>
            <strong>Play encounters.</strong> Each encounter is a normal Quick Duel with your arena
            deck: a fresh five-fighter draft and two magic cards, first to three duel wins.
          </li>
          <li>
            <strong>Seven wins or three losses</strong> end the run. Your deck cannot be changed
            during the run.
          </li>
        </ol>
        <div className={styles.difficultyTable}>
          <h3 className={styles.subTitle}>Opponents grow stronger as you win</h3>
          <ul className={styles.difficultySteps}>
            {DIFFICULTY_STEPS.map((step) => (
              <li key={step.wins}>
                <span>{step.wins}</span>
                <strong>{step.difficulty}</strong>
              </li>
            ))}
          </ul>
          <p className={page.caption}>
            Every encounter draws a CPU deck you have not faced in this run and a personality
            different from the last one. Both are revealed when the encounter ends.
          </p>
          <p className={page.caption}>
            When the run is over, you can copy the deck you drafted into the deck builder. There are
            no rewards, entry costs or unlocks: runs are for playtesting.
          </p>
        </div>
      </section>

      <section className={page.section} aria-labelledby="arena-start">
        <h2 id="arena-start" className={page.sectionTitle}>
          Start
        </h2>
        {development.isPending && <p role="status">Checking the development content…</p>}
        {!development.isPending && pack === null && (
          <p role="alert">
            The Draft Arena needs local development content with CPU decks. Start the backend with
            development content enabled.
          </p>
        )}
        {pack !== null && (
          <div className={styles.actions}>
            <p className={page.caption}>
              {pack.label}: provisional test cards, not final game content. Arena runs never count
              in statistics.
            </p>
            <PlaqueButton
              variant="primary"
              size="lg"
              disabled={starting}
              aria-busy={starting || undefined}
              onClick={() => {
                void start(pack.id);
              }}
            >
              {starting ? 'Starting the run…' : 'Start a new run'}
            </PlaqueButton>
          </div>
        )}
        {error !== null && (
          <p className={styles.alert} role="alert">
            {error}
          </p>
        )}
      </section>

      {runs.length > 0 && (
        <section className={page.section} aria-labelledby="arena-runs">
          <h2 id="arena-runs" className={page.sectionTitle}>
            Your runs
          </h2>
          <ul className={styles.runList}>
            {runs.map((run) => (
              <li key={run.runId}>
                <Link to={`/arena/${run.runId}`} className={styles.runLink}>
                  <span className={styles.runStatus}>{arenaStatusLabel(run)}</span>
                  <span className={page.caption}>
                    Started {formatWhen(run.createdAt)} · {run.rulesetVersion}
                  </span>
                </Link>
              </li>
            ))}
          </ul>
        </section>
      )}

      <nav className={styles.actions} aria-label="Leave the arena">
        <PlaqueLink to="/">Main menu</PlaqueLink>
      </nav>
    </div>
  );
}
