import { useEffect, useMemo, useState } from 'react';

import type { CpuOpponentChoice } from '../../api/client';
import type { Card, MatchMode } from '../../api/schemas';
import { useServices } from '../../app/servicesContext';
import { useContent, useDevelopmentContent } from '../../app/useContent';
import { FACTION_ORDER } from '../../art/factions';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { Segmented } from '../../components/Segmented';
import { MODE_EXPLANATION, MODE_LABEL } from '../../match/championship';
import { useNewMatch } from '../../match/useNewMatch';
import { CreationError, resumePendingCreation } from '../../session/createMatch';
import { isOngoing, phaseLabel } from '../../session/matchLabels';
import { DeckChoice } from './DeckChoice';
import { READY_MADE, type DeckChoiceState } from './deckChoiceState';
import { MenuLayout } from './MenuLayout';
import { OpponentChoice } from './OpponentChoice';
import { defaultOpponent } from './opponentChoiceState';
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

const MODES: readonly MatchMode[] = ['QUICK_DUEL', 'CHAMPIONSHIP'];

/**
 * The title screen: start a Quick Duel or (E8) a Championship against the CPU, continue the latest
 * unfinished match, or open the deck, history and settings. Finishes a match creation that a closed
 * tab left behind.
 */
export function MainMenu() {
  const services = useServices();
  const content = useContent();
  const development = useDevelopmentContent();
  const developmentPacks = development.data?.packs ?? [];
  const [chosenPackId, setChosenPackId] = useState<string | null>(null);
  const developmentPack =
    developmentPacks.find((p) => p.id === chosenPackId) ?? developmentPacks[0] ?? null;
  const creation = useNewMatch();
  const [mode, setMode] = useState<MatchMode>('QUICK_DUEL');
  const [deckId, setDeckId] = useState(READY_MADE);
  const [deckChoice, setDeckChoice] = useState<DeckChoiceState>({ kind: 'ready-made' });
  const [opponentChoice, setOpponentChoice] = useState<CpuOpponentChoice | null>(null);
  const cpuOptions = developmentPack?.cpu;
  const opponent =
    cpuOptions === undefined ? undefined : (opponentChoice ?? defaultOpponent(cpuOptions));
  const [recoveryError, setRecoveryError] = useState<string | null>(null);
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
          setRecoveryError(failure.message);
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

  const error = creation.error ?? recoveryError;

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
      <div className={styles.mode}>
        <Segmented
          legend="Match format"
          options={MODES.map((m) => ({ value: m, label: MODE_LABEL[m] }))}
          value={mode}
          onChange={setMode}
        />
        <p className={styles.modeNote} data-testid="mode-explanation">
          {MODE_EXPLANATION[mode]}
        </p>
      </div>
      <PlaqueButton
        variant="primary"
        size="lg"
        disabled={creation.creating || recovering}
        aria-busy={creation.creating || undefined}
        onClick={() => {
          void creation.start(mode);
        }}
      >
        {creation.creating ? 'Creating the match…' : `New ${MODE_LABEL[mode]}`}
      </PlaqueButton>
      {developmentPack !== null && (
        <section className={styles.development} aria-labelledby="development-title">
          <h2 id="development-title" className={styles.developmentTitle}>
            Development content
          </h2>
          {developmentPacks.length > 1 && (
            <label className={styles.developmentField}>
              Development pack
              <select
                value={developmentPack.id}
                onChange={(e) => {
                  setChosenPackId(e.target.value);
                  setDeckId(READY_MADE);
                  setOpponentChoice(null);
                }}
              >
                {developmentPacks.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.label}
                  </option>
                ))}
              </select>
            </label>
          )}
          <p className={styles.developmentNote}>
            {developmentPack.label}: provisional test cards for local testing, not final game
            content. Development matches never count in statistics. The match format above applies
            here too: {MODE_LABEL[mode]}.
          </p>
          <DeckChoice
            pack={developmentPack}
            value={deckId}
            onChange={setDeckId}
            onState={setDeckChoice}
            cpuDecks={cpuOptions !== undefined}
          />
          {cpuOptions !== undefined && opponent !== undefined && (
            <OpponentChoice options={cpuOptions} value={opponent} onChange={setOpponentChoice} />
          )}
          <PlaqueButton
            disabled={creation.creating || recovering || deckChoice.kind === 'blocked'}
            onClick={() => {
              void creation.start(
                mode,
                developmentPack.id,
                deckChoice.kind === 'custom' ? deckChoice.deck : undefined,
                opponent,
              );
            }}
          >
            New development match
          </PlaqueButton>
          <PlaqueLink to="/decks">Deck builder</PlaqueLink>
          <PlaqueLink to="/practice/duel-lab">Duel Lab</PlaqueLink>
          {developmentPacks.some((p) => p.cpu !== undefined) && (
            <PlaqueLink to="/arena">Draft Arena</PlaqueLink>
          )}
        </section>
      )}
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
