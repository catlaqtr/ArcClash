import { useMemo, useState } from 'react';

import { useServices } from '../../app/servicesContext';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { MODE_LABEL } from '../../match/championship';
import type { MatchIndexEntry } from '../../session/matchIndex';
import { formatWhen, isOngoing, phaseLabel } from '../../session/matchLabels';
import page from '../page.module.css';
import styles from './History.module.css';

/**
 * `/history`: the matches this browser knows (owner decision B3, until accounts exist). Opening
 * one always loads the server's view; the status here is only what the server last reported.
 */
export function HistoryScreen() {
  const services = useServices();
  const [revision, setRevision] = useState(0);
  const entries = useMemo(
    () => services.index.list(),
    // `revision` re-reads this browser's index after a match is forgotten.
    // eslint-disable-next-line react-hooks/exhaustive-deps
    [services, revision],
  );

  return (
    <div className={`${page.scene} ${styles.history}`}>
      <header className={page.header}>
        <p className={page.eyebrow}>This browser</p>
        <h1 className={page.title}>Match history</h1>
        <p className={page.lede}>
          The matches started in this browser. Each one is stored on the server; this browser keeps
          the key that opens it. Forgetting a match removes that key, so it cannot be opened here
          again.
        </p>
      </header>

      {entries.length === 0 ? (
        <div className={styles.empty}>
          <p>No matches in this browser yet.</p>
          <PlaqueLink to="/" variant="primary">
            Play a Quick Duel
          </PlaqueLink>
        </div>
      ) : (
        <ul className={styles.list}>
          {entries.map((entry) => (
            <HistoryRow
              key={entry.matchId}
              entry={entry}
              hasKey={services.credentials.token(entry.matchId) !== null}
              onForget={() => {
                services.forgetMatch(entry.matchId);
                setRevision((r) => r + 1);
              }}
            />
          ))}
        </ul>
      )}
    </div>
  );
}

function HistoryRow({
  entry,
  hasKey,
  onForget,
}: {
  entry: MatchIndexEntry;
  hasKey: boolean;
  onForget: () => void;
}) {
  const [confirming, setConfirming] = useState(false);
  const ongoing = isOngoing(entry.status);
  const outcome = entry.result === 'WON' ? 'Victory' : entry.result === 'LOST' ? 'Defeat' : null;

  return (
    <li className={styles.row} data-result={entry.result ?? undefined}>
      <div className={styles.what}>
        <span className={styles.mode}>
          {entry.arena === undefined
            ? MODE_LABEL[entry.mode]
            : `Arena encounter ${entry.arena.encounterNumber.toString()}`}
        </span>
        <span className={styles.when}>
          Started {formatWhen(entry.createdAt)} · ruleset {entry.rulesetVersion}
        </span>
      </div>
      <div className={styles.state}>
        {outcome !== null && <span className={styles.outcome}>{outcome}</span>}
        <span>{phaseLabel(entry.status, entry.awaiting)}</span>
        {entry.mode === 'CHAMPIONSHIP' && entry.sets !== undefined && (
          <span className={styles.score}>
            Sets {entry.sets.you}–{entry.sets.opponent}
            {ongoing && ` · set ${entry.sets.current.toString()}`}
          </span>
        )}
        {entry.score !== undefined &&
          (entry.score.you > 0 || entry.score.opponent > 0) &&
          (entry.mode === 'QUICK_DUEL' || ongoing) && (
            <span className={styles.score}>
              Duels {entry.score.you}–{entry.score.opponent}
              {entry.mode === 'CHAMPIONSHIP' && ' this set'}
            </span>
          )}
        {!hasKey && <span className={styles.warning}>No key in this browser</span>}
      </div>
      <div className={styles.actions}>
        {hasKey && entry.status !== 'LEGACY' && (
          <PlaqueLink to={`/match/${entry.matchId}`} variant={ongoing ? 'primary' : 'secondary'}>
            {ongoing ? 'Continue' : 'View result'}
          </PlaqueLink>
        )}
        {confirming ? (
          <span className={styles.confirm} role="group" aria-label="Forget this match?">
            <span className={styles.confirmText}>Forget it here for good?</span>
            <PlaqueButton onClick={onForget}>Forget</PlaqueButton>
            <PlaqueButton
              onClick={() => {
                setConfirming(false);
              }}
            >
              Keep
            </PlaqueButton>
          </span>
        ) : (
          <PlaqueButton
            aria-label="Forget this match"
            onClick={() => {
              setConfirming(true);
            }}
          >
            Forget
          </PlaqueButton>
        )}
      </div>
    </li>
  );
}
