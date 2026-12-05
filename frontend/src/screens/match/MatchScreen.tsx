import { useNavigate, useParams } from 'react-router';

import { isMatchId } from '../../api/client';
import { problemCode } from '../../api/errors';
import { failureAction } from '../../api/problems';
import type { MatchView } from '../../api/schemas';
import { useServices } from '../../app/servicesContext';
import { useOnline } from '../../app/useOnline';
import { Notice } from '../../components/Notice';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { nextDuelNumber, screenFor } from '../../match/phase';
import { useMatchView } from '../../match/useMatchView';
import { DraftScreen } from './DraftScreen';
import { DuelScreen } from './DuelScreen';
import { EventChoiceScreen } from './EventChoiceScreen';
import { MagicSelectionScreen } from './MagicSelectionScreen';
import styles from './Match.module.css';

/** `/match/:matchId`: loads this browser's token for the match and shows what the server awaits. */
export function MatchScreen() {
  const { matchId = '' } = useParams();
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
  return <MatchLoader key={matchId} matchId={matchId} />;
}

function MatchLoader({ matchId }: { matchId: string }) {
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
      <MatchPhase view={query.data} />
    </div>
  );
}

function MatchPhase({ view }: { view: MatchView }) {
  const screen = screenFor(view, null);
  // Each set, pick and duel gets fresh local selections (the keys below).
  switch (screen) {
    case 'draft':
      return <DraftScreen view={view} />;
    case 'magic':
      return <MagicSelectionScreen key={view.setNumber} view={view} />;
    case 'event-choice':
      return <EventChoiceScreen key={`${view.setNumber}:${nextDuelNumber(view)}`} view={view} />;
    case 'duel':
      return <DuelScreen key={`${view.setNumber}:${String(view.duelNumber)}`} view={view} />;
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
    default:
      return (
        <StatusPanel tone="info" title={`Phase: ${screen}`}>
          <p>This screen arrives in a later step.</p>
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
