import { useEffect, useRef, useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router';

import { isMatchId } from '../../api/client';
import { problemCode } from '../../api/errors';
import { failureAction } from '../../api/problems';
import type { MatchView } from '../../api/schemas';
import { useServices } from '../../app/servicesContext';
import { useOnline } from '../../app/useOnline';
import { Notice } from '../../components/Notice';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { initialQueue, nextPending, type QueueState } from '../../duel/presentationQueue';
import { completedSets } from '../../match/championship';
import { nextDuelNumber, screenFor } from '../../match/phase';
import { useMatchView } from '../../match/useMatchView';
import { cpuOpponentLabel } from '../../session/matchLabels';
import { DraftScreen } from './DraftScreen';
import { DuelScreen } from './DuelScreen';
import { EventChoiceScreen } from './EventChoiceScreen';
import { MagicSelectionScreen } from './MagicSelectionScreen';
import { ReplayScreen } from './ReplayScreen';
import { ResultScreen } from './ResultScreen';
import { RevealScreen, type RevealMode } from './RevealScreen';
import { SetResultScreen } from './SetResultScreen';
import styles from './Match.module.css';

/** A positive whole number from the address, or null. */
function positive(raw: string | undefined): number | null {
  return raw !== undefined && /^[1-9]\d{0,3}$/.test(raw) ? Number(raw) : null;
}

/**
 * `/match/:matchId`: loads this browser's token for the match and shows what the server awaits.
 * `/match/:matchId/duels/:setNumber/:duelNumber` replays one resolved duel of it.
 */
export function MatchScreen() {
  const { matchId = '', setNumber, duelNumber } = useParams();
  if (!isMatchId(matchId)) {
    return (
      <StatusPanel
        tone="warning"
        title="No such match"
        actions={
          <PlaqueLink to="/" variant="primary">
            Main menu
          </PlaqueLink>
        }
      >
        <p>This address does not name a match.</p>
      </StatusPanel>
    );
  }
  const replay =
    setNumber === undefined && duelNumber === undefined
      ? null
      : { setNumber: positive(setNumber) ?? 0, duelNumber: positive(duelNumber) ?? 0 };
  return <MatchLoader key={matchId} matchId={matchId} replay={replay} />;
}

function MatchLoader({
  matchId,
  replay,
}: {
  matchId: string;
  replay: { setNumber: number; duelNumber: number } | null;
}) {
  const query = useMatchView(matchId);
  const online = useOnline();

  if (query.data === undefined) {
    if (query.isError) {
      return (
        <LoadFailure
          matchId={matchId}
          error={query.error}
          onRetry={() => {
            void query.refetch();
          }}
        />
      );
    }
    return (
      <StatusPanel tone="loading" title="Opening the match…">
        <p>{online ? 'Loading the latest state from the server.' : 'Waiting for the network.'}</p>
      </StatusPanel>
    );
  }

  // The token stopped working while the match was open (forgotten in another tab, for example).
  if (query.isError && failureAction(query.error) === 'lost-access') {
    return <LoadFailure matchId={matchId} error={query.error} onRetry={undefined} />;
  }

  const reconnecting = query.isError || (query.isFetching && query.failureCount > 0);
  return (
    <div className={styles.match}>
      {query.data.development === true && (
        <p className={styles.development} role="note" data-testid="development-badge">
          <strong>Development match</strong> · ruleset {query.data.rulesetVersion} · provisional
          test content, not final cards or balance · not counted in any statistics
        </p>
      )}
      {query.data.arena !== null && (
        <p className={styles.development} role="note" data-testid="arena-encounter">
          <strong>Draft Arena</strong> · encounter {query.data.arena.encounterNumber} with your
          arena deck · <Link to={`/arena/${query.data.arena.runId}`}>run overview</Link>
        </p>
      )}
      {query.data.opponent.cpu !== undefined && (
        <p className={styles.development} role="note" data-testid="cpu-opponent">
          {cpuOpponentLabel(query.data.opponent.cpu)}
        </p>
      )}
      {reconnecting && (
        <Notice
          tone="warning"
          className={styles.connection}
          action={
            <button
              type="button"
              onClick={() => {
                void query.refetch();
              }}
            >
              Retry now
            </button>
          }
        >
          {online
            ? 'Reconnecting to the server… The board shows the last state it confirmed.'
            : 'You are offline. The board shows the last state the server confirmed.'}
        </Notice>
      )}
      {replay === null ? (
        <MatchPhase view={query.data} />
      ) : (
        <ReplayScreen
          key={`${replay.setNumber.toString()}:${replay.duelNumber.toString()}`}
          view={query.data}
          setNumber={replay.setNumber}
          duelNumber={replay.duelNumber}
        />
      )}
    </div>
  );
}

function MatchPhase({ view }: { view: MatchView }) {
  const services = useServices();
  const matchId = view.matchId;
  const [queue, setQueue] = useState<QueueState>(() =>
    initialQueue(services.presentation.get(matchId), view),
  );
  // The answer to "watch or show the result" for duels resolved before the page opened.
  const [resumeMode, setResumeMode] = useState<RevealMode | null>(null);
  // E8: decided sets whose result this browser has shown (a match never shown starts with all shown).
  const [setsShown, setSetsShown] = useState<number>(
    () => services.presentation.setsShown(matchId) ?? completedSets(view),
  );
  useEffect(() => {
    // Remember where a match this browser had never presented starts (the store never decreases).
    services.presentation.set(matchId, queue.presented);
    services.presentation.setSetsShown(matchId, setsShown);
  }, [services, matchId, queue.presented, setsShown]);

  // Another tab of this browser may have presented duels meanwhile: never show them again here.
  const presented = Math.max(queue.presented, services.presentation.get(matchId) ?? 0);
  const pending = nextPending(view, { ...queue, presented });
  const shownSets = Math.max(setsShown, services.presentation.setsShown(matchId) ?? 0);
  const screen = screenFor(view, pending?.duel ?? null, shownSets);

  // A new screen starts at the top with focus at the start of the content (as a navigation does).
  const screenKey = [
    screen,
    view.setNumber,
    view.duelNumber,
    view.draft?.pickNumber,
    pending?.duel.duelNumber,
    shownSets,
  ].join(':');
  const shownKey = useRef(screenKey);
  useEffect(() => {
    if (shownKey.current === screenKey) {
      return;
    }
    shownKey.current = screenKey;
    window.scrollTo({ top: 0 });
    document.getElementById('main')?.focus({ preventScroll: true });
  }, [screenKey]);

  // Each set, pick and duel gets fresh local selections (the keys below).
  switch (screen) {
    case 'reveal':
      return pending === null ? null : (
        <RevealScreen
          key={`${pending.duel.setNumber.toString()}:${pending.duel.duelNumber.toString()}`}
          view={view}
          pending={pending}
          resumeMode={resumeMode}
          onDone={(mode) => {
            if (pending.resumed) {
              setResumeMode(mode);
            }
            const next = presented + 1;
            services.presentation.set(matchId, next);
            setQueue((current) => ({ ...current, presented: next }));
          }}
        />
      );
    case 'set-result':
      return (
        <SetResultScreen
          key={shownSets + 1}
          view={view}
          setNumber={shownSets + 1}
          onContinue={() => {
            const next = shownSets + 1;
            services.presentation.setSetsShown(matchId, next);
            setSetsShown(next);
          }}
        />
      );
    case 'draft':
      return <DraftScreen view={view} />;
    case 'magic':
      return <MagicSelectionScreen key={view.setNumber} view={view} />;
    case 'event-choice':
      return <EventChoiceScreen key={`${view.setNumber}:${nextDuelNumber(view)}`} view={view} />;
    case 'duel':
      return <DuelScreen key={`${view.setNumber}:${String(view.duelNumber)}`} view={view} />;
    case 'result':
      return <ResultScreen view={view} />;
    case 'legacy':
      return (
        <StatusPanel
          tone="warning"
          title="This match cannot be resumed"
          actions={
            <PlaqueLink to="/" variant="primary">
              Main menu
            </PlaqueLink>
          }
        >
          <p>It was created by an older version of ArcClash, before matches were saved in full.</p>
        </StatusPanel>
      );
    case 'waiting':
      return (
        <StatusPanel tone="loading" title="Waiting for the opponent…">
          <p>The server has not asked you for anything yet.</p>
        </StatusPanel>
      );
  }
}

function LoadFailure({
  matchId,
  error,
  onRetry,
}: {
  matchId: string;
  error: unknown;
  onRetry: (() => void) | undefined;
}) {
  const services = useServices();
  const navigate = useNavigate();
  const action = failureAction(error);

  if (action === 'lost-access') {
    const legacy = problemCode(error) === 'legacy-match';
    return (
      <StatusPanel
        tone="warning"
        title={legacy ? 'This match cannot be resumed' : 'This browser cannot open this match'}
        actions={
          <>
            <PlaqueButton
              onClick={() => {
                services.forgetMatch(matchId);
                void navigate('/');
              }}
            >
              Remove from history
            </PlaqueButton>
            <PlaqueLink to="/" variant="primary">
              Main menu
            </PlaqueLink>
          </>
        }
      >
        <p>
          {legacy
            ? 'It was created by an older version of ArcClash, before matches were saved in full.'
            : 'Matches can only be opened in the browser that started them, and only while it keeps their key. It may have been forgotten here.'}
        </p>
      </StatusPanel>
    );
  }

  const unreachable = action === 'retry';
  return (
    <StatusPanel
      tone="error"
      title={unreachable ? 'The server cannot be reached' : 'The match could not be shown'}
      actions={
        <>
          {onRetry !== undefined && (
            <PlaqueButton variant="primary" onClick={onRetry}>
              Try again
            </PlaqueButton>
          )}
          <PlaqueLink to="/">Main menu</PlaqueLink>
        </>
      }
    >
      <p>
        {unreachable
          ? 'Your match is safe on the server. Check that the backend is running, then try again.'
          : error instanceof Error
            ? error.message
            : 'An unexpected error occurred.'}
      </p>
    </StatusPanel>
  );
}
