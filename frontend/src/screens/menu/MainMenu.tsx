import { useEffect, useMemo, useState } from 'react';
import { useNavigate } from 'react-router';

import type { Card } from '../../api/schemas';
import { useServices } from '../../app/servicesContext';
import { useContent } from '../../app/useContent';
import { FACTION_ORDER } from '../../art/factions';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { createMatch, CreationError, resumePendingCreation } from '../../session/createMatch';
import { isOngoing, phaseLabel } from '../../session/matchLabels';
import { MenuLayout } from './MenuLayout';
import styles from './Menu.module.css';

const SHOWCASE_IDS = [
  'ninja_shadow_blade',
  'pirate_storm_captain',
  'knight_sun_lancer',
  'mage_storm_caller',
];

/** One card per faction for the fan: the usual four, or each faction's first card. */
function showcase(characters: readonly Card[]): Card[] {
  return FACTION_ORDER.flatMap((faction, index) => {
    const preferred = characters.find((c) => c.id === SHOWCASE_IDS[index]);
    const fallback = characters.find((c) => c.factions.includes(faction));
    const card = preferred ?? fallback;
    return card === undefined ? [] : [card];
  });
}

/**
 * The title screen: start a Quick Duel against the CPU, continue the latest unfinished match, or
 * open the deck, history and settings. Finishes a match creation that a closed tab left behind.
 */
export function MainMenu() {
  const services = useServices();
  const navigate = useNavigate();
  const content = useContent();
  const [creating, setCreating] = useState(false);
  const [error, setError] = useState<string | null>(null);
  const [revision, setRevision] = useState(0);
  const [recovering, setRecovering] = useState(() => services.pending.read() !== null);

  // A creation interrupted by a crash or a closed tab resumes with the same key (plan section 5).
  useEffect(() => {
    if (services.pending.read() === null) {
      return;
    }
    let active = true;
    resumePendingCreation(services.creation)
      .then((result) => {
        if (result !== null) {
          services.acceptView(result.view);
        }
      })
      .catch((failure: unknown) => {
        // 'unavailable' keeps the pending creation for the next attempt.
        if (active && failure instanceof CreationError && failure.reason !== 'unavailable') {
          setError(failure.message);
        }
      })
      .finally(() => {
        if (active) {
          setRecovering(false);
          setRevision((r) => r + 1);
        }
      });
    return () => {
      active = false;
    };
  }, [services]);

  const resumable = useMemo(
    () =>
      services.index
        .list()
        .find((e) => isOngoing(e.status) && services.credentials.token(e.matchId) !== null) ?? null,
    // `revision` re-reads this browser's index after a recovered creation.
    // eslint-disable-next-line react-hooks/exhaustive-deps
    [services, revision],
  );

  const start = async () => {
    setCreating(true);
    setError(null);
    try {
      const result = await createMatch(services.creation);
      services.acceptView(result.view);
      await navigate(`/match/${result.matchId}`);
    } catch (failure) {
      setError(
        failure instanceof CreationError ? failure.message : 'The match could not be created.',
      );
      setCreating(false);
    }
  };

  const server = content.isSuccess
    ? { state: 'up', text: `Server online · ruleset ${content.data.rulesetVersion}` }
    : content.isError
      ? { state: 'down', text: 'The server cannot be reached.' }
      : { state: 'connecting', text: 'Connecting to the server…' };

  return (
    <MenuLayout
      showcase={content.data === undefined ? [] : showcase(content.data.characters)}
      note={
        <>
          <span className={styles.serverLine} data-state={server.state} role="status">
            <span className={styles.serverDot} aria-hidden="true" />
            {server.text}
            {content.isError && (
              <button
                type="button"
                className={styles.inlineButton}
                onClick={() => {
                  void content.refetch();
                }}
              >
                Try again
              </button>
            )}
          </span>
          {recovering && <span role="status">Finishing the match you were creating…</span>}
          {error !== null && (
            <p className={styles.alert} role="alert">
              {error}
            </p>
          )}
        </>
      }
    >
      <PlaqueButton
        variant="primary"
        size="lg"
        disabled={creating || recovering}
        aria-busy={creating || undefined}
        onClick={() => {
          void start();
        }}
      >
        {creating ? 'Creating the match…' : 'New Quick Duel'}
      </PlaqueButton>
      {resumable !== null && (
        <PlaqueLink to={`/match/${resumable.matchId}`} size="lg">
          Continue
          <span className={styles.continueMeta}>
            {phaseLabel(resumable.status, resumable.awaiting)}
          </span>
        </PlaqueLink>
      )}
      <PlaqueLink to="/deck" size="lg">
        Starter deck
      </PlaqueLink>
      <PlaqueLink to="/history" size="lg">
        Match history
      </PlaqueLink>
      <PlaqueLink to="/settings" size="lg">
        Settings
      </PlaqueLink>
    </MenuLayout>
  );
}
