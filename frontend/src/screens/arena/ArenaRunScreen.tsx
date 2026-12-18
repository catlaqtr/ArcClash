import { useEffect, useMemo, useRef, useState } from 'react';
import { useNavigate, useParams } from 'react-router';

import type { ArenaEncounter, ArenaView } from '../../api/arenaSchemas';
import type { Collection, CollectionCharacter, CollectionMagic } from '../../api/deckSchemas';
import { useServices } from '../../app/servicesContext';
import {
  copiedDeckName,
  difficultyLabel,
  endReasonText,
  personalityLabel,
} from '../../arena/arenaText';
import {
  arenaErrorText,
  useArenaCommand,
  useArenaRun,
  useOpenEncounter,
  useStartArenaRun,
} from '../../arena/useArenaRun';
import { CharacterCard } from '../../components/CharacterCard';
import { MagicCard } from '../../components/MagicCard';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { useCollection, useDeckAnalysis } from '../../decks/hooks';
import { AnalysisPanel } from '../decks/AnalysisPanel';
import { eligibilityText, magicTone, orderedFactions, toCard } from '../decks/deckUi';
import page from '../page.module.css';
import styles from './Arena.module.css';

/**
 * E9: one Draft Arena run, as the server reports it: the character draft, the magic draft, the
 * dashboard between encounters, or the result. The browser decides nothing: offers, opponents,
 * difficulty and the record all come from the run's view.
 */
export function ArenaRunScreen() {
  const { runId } = useParams();
  const run = useArenaRun(runId);
  const collection = useCollection(run.data?.rulesetVersion ?? null);

  // A new phase or a new pick starts at the top, like the match screens.
  const screenKey = `${run.data?.status ?? ''}:${run.data?.draft?.pickNumber.toString() ?? ''}`;
  const shownKey = useRef(screenKey);
  useEffect(() => {
    if (shownKey.current === screenKey) {
      return;
    }
    shownKey.current = screenKey;
    window.scrollTo({ top: 0 });
    document.getElementById('main')?.focus({ preventScroll: true });
  }, [screenKey]);

  if (run.isPending || (run.data != null && collection.isPending)) {
    return (
      <div className={page.scene}>
        <p role="status">Loading the run…</p>
      </div>
    );
  }
  if (run.isError || run.data == null || collection.data == null) {
    return (
      <div className={page.scene}>
        <header className={page.header}>
          <p className={page.eyebrow}>Draft Arena</p>
          <h1 className={page.title}>Run unavailable</h1>
          <p className={page.lede} role="alert">
            {run.data === null
              ? 'This browser does not hold the key for this run.'
              : run.isError
                ? arenaErrorText(run.error)
                : 'The run’s cards could not be loaded. Development content may be switched off.'}
          </p>
        </header>
        <nav className={styles.actions}>
          <PlaqueLink to="/arena">Draft Arena</PlaqueLink>
          <PlaqueLink to="/">Main menu</PlaqueLink>
        </nav>
      </div>
    );
  }
  const view = run.data;
  const cards = collection.data;
  switch (view.status) {
    case 'CHARACTER_DRAFT':
    case 'MAGIC_DRAFT':
      return <DraftStage key={view.status} run={view} collection={cards} />;
    case 'ENCOUNTERS':
      return <Dashboard run={view} collection={cards} />;
    case 'COMPLETE':
    case 'ABANDONED':
      return <RunResult run={view} collection={cards} />;
  }
}

// ------------------------------------------------------------------------------------------ draft

function DraftStage({ run, collection }: { run: ArenaView; collection: Collection }) {
  const command = useArenaCommand(run.runId);
  const [chosen, setChosen] = useState<string | null>(null);
  const draft = run.draft;
  if (draft === null) {
    return null;
  }
  const characterDraft = draft.kind === 'CHARACTER';
  const offer = draft.offer;
  const selected = chosen !== null && offer.includes(chosen) ? chosen : null;
  const name = (id: string) =>
    (characterDraft ? collection.characters : collection.magic).find((c) => c.id === id)?.name ??
    id;

  return (
    <div className={`${page.scene} ${styles.draft}`}>
      <header className={page.header}>
        <p className={page.eyebrow}>Draft Arena · {characterDraft ? 'characters' : 'magic'}</p>
        <h1 className={page.title}>
          {characterDraft ? 'Character' : 'Magic'} pick {draft.pickNumber} of {draft.picks}
        </h1>
        <p className={page.lede}>
          {characterDraft
            ? 'Take one of the three characters. The other two are never offered again in this run.'
            : 'Take one of the three magic cards: universal magic, or faction magic for a faction you drafted.'}
        </p>
        <progress
          className={styles.progress}
          max={draft.picks}
          value={draft.pickNumber - 1}
          aria-label={`${(draft.pickNumber - 1).toString()} of ${draft.picks.toString()} picks made`}
        />
      </header>

      <div className={styles.draftLayout}>
        <section aria-labelledby="offer-title" className={styles.offerSection}>
          <h2 id="offer-title" className="visually-hidden">
            Offered cards
          </h2>
          <ul className={styles.offer} aria-label="Offered cards">
            {offer.map((id) => (
              <li key={id} className={styles.offerItem}>
                {characterDraft ? (
                  <OfferedCharacter
                    character={collection.characters.find((c) => c.id === id)}
                    selected={selected === id}
                    onSelect={() => {
                      setChosen(id);
                    }}
                  />
                ) : (
                  <OfferedMagic
                    magic={collection.magic.find((m) => m.id === id)}
                    run={run}
                    collection={collection}
                    selected={selected === id}
                    onSelect={() => {
                      setChosen(id);
                    }}
                  />
                )}
              </li>
            ))}
          </ul>
          <div className={styles.confirm}>
            <PlaqueButton
              variant="primary"
              size="lg"
              disabled={selected === null || command.isPending}
              aria-busy={command.isPending || undefined}
              onClick={() => {
                if (selected === null) {
                  return;
                }
                command.mutate(
                  characterDraft
                    ? {
                        action: 'character-picks',
                        body: { pickNumber: draft.pickNumber, characterId: selected },
                      }
                    : {
                        action: 'magic-picks',
                        body: { pickNumber: draft.pickNumber, magicId: selected },
                      },
                  {
                    onSuccess: () => {
                      setChosen(null);
                    },
                  },
                );
              }}
            >
              {selected === null ? 'Choose a card' : `Take ${name(selected)}`}
            </PlaqueButton>
            {command.isError && (
              <p className={styles.alert} role="alert">
                {arenaErrorText(command.error)}
              </p>
            )}
          </div>
        </section>

        <aside className={styles.sidebar} aria-label="Your arena deck so far">
          <DeckSummary run={run} collection={collection} title="Your picks" />
          <AbandonControl run={run} />
        </aside>
      </div>
      <DeckAnalysisDetails run={run} collection={collection} />
    </div>
  );
}

function OfferedCharacter({
  character,
  selected,
  onSelect,
}: {
  character: CollectionCharacter | undefined;
  selected: boolean;
  onSelect: () => void;
}) {
  if (character === undefined) {
    return null;
  }
  return (
    <button
      type="button"
      className={styles.offerButton}
      aria-pressed={selected}
      aria-label={`${character.name}, ${character.faction}: ATK ${character.attack.toString()}, DEF ${character.defense.toString()}, SPD ${character.speed.toString()}`}
      onClick={onSelect}
    >
      <CharacterCard card={toCard(character)} size="md" state={selected ? 'selected' : 'idle'} />
      <span className={styles.offerFaction}>{character.faction}</span>
      {character.ability != null && (
        <span className={styles.ability}>
          <strong>{character.ability.name}:</strong> {character.ability.rulesText}
        </span>
      )}
    </button>
  );
}

function OfferedMagic({
  magic,
  run,
  collection,
  selected,
  onSelect,
}: {
  magic: CollectionMagic | undefined;
  run: ArenaView;
  collection: Collection;
  selected: boolean;
  onSelect: () => void;
}) {
  if (magic === undefined) {
    return null;
  }
  const fighters = compatibleFighters(magic, run, collection);
  return (
    <button
      type="button"
      className={styles.offerButton}
      aria-pressed={selected}
      aria-label={`${magic.name}: ${eligibilityText(magic)}; ${fighters.toString()} of your fighters can use it`}
      onClick={onSelect}
    >
      <MagicCard
        card={magic}
        tone={magicTone(magic)}
        size="md"
        state={selected ? 'selected' : 'idle'}
      />
      <span className={styles.offerFaction}>{eligibilityText(magic)}</span>
      <span className={styles.compatible}>
        {fighters} of your {run.deck.characterIds.length} fighters can use it
      </span>
    </button>
  );
}

function compatibleFighters(
  magic: CollectionMagic,
  run: ArenaView,
  collection: Collection,
): number {
  if (magic.faction == null) {
    return run.deck.characterIds.length;
  }
  return run.deck.characterIds.filter(
    (id) => collection.characters.find((c) => c.id === id)?.faction === magic.faction,
  ).length;
}

/** The deck as drafted so far: characters by faction (the faction distribution) and the magic. */
function DeckSummary({
  run,
  collection,
  title,
}: {
  run: ArenaView;
  collection: Collection;
  title: string;
}) {
  const byFaction = useMemo(() => {
    const groups = new Map<string, CollectionCharacter[]>();
    for (const id of run.deck.characterIds) {
      const character = collection.characters.find((c) => c.id === id);
      if (character !== undefined) {
        groups.set(character.faction, [...(groups.get(character.faction) ?? []), character]);
      }
    }
    return orderedFactions([...groups.keys()]).map((faction) => ({
      faction,
      characters: groups.get(faction) ?? [],
    }));
  }, [run.deck.characterIds, collection]);
  const magic = run.deck.magicIds.map(
    (id) => collection.magic.find((m) => m.id === id) ?? { id, name: id, faction: null },
  );

  return (
    <section className={styles.deckSummary} aria-label={title}>
      <h2 className={styles.subTitle}>
        {title}{' '}
        <span className={styles.count}>
          {run.deck.characterIds.length}/21 characters · {run.deck.magicIds.length}/8 magic
        </span>
      </h2>
      {byFaction.length === 0 ? (
        <p className={page.caption}>No characters yet.</p>
      ) : (
        <ul className={styles.factions}>
          {byFaction.map(({ faction, characters }) => (
            <li key={faction} className={styles.factionGroup}>
              <span className={styles.factionName}>
                {faction} <span className={styles.count}>{characters.length}</span>
              </span>
              <span className={styles.factionCards}>
                {characters.map((c) => c.name).join(', ')}
              </span>
            </li>
          ))}
        </ul>
      )}
      {magic.length > 0 && (
        <>
          <h3 className={styles.subTitle}>Magic</h3>
          <ul className={styles.magicList}>
            {magic.map((m) => (
              <li key={m.id}>
                {m.name}
                <span className={styles.count}>
                  {m.faction == null ? ' · universal' : ` · ${m.faction}`}
                </span>
              </li>
            ))}
          </ul>
        </>
      )}
    </section>
  );
}

/** The deck builder's server analysis of the deck so far: factions, reachable synergies, magic. */
function DeckAnalysisDetails({ run, collection }: { run: ArenaView; collection: Collection }) {
  const deck = useMemo(
    () => ({ characterIds: run.deck.characterIds, magicIds: run.deck.magicIds }),
    [run.deck.characterIds, run.deck.magicIds],
  );
  const analysis = useDeckAnalysis(
    run.deck.characterIds.length > 0 ? run.rulesetVersion : null,
    deck,
  );
  if (run.deck.characterIds.length === 0) {
    return null;
  }
  return (
    <details className={styles.analysis}>
      <summary>Synergies and deck analysis</summary>
      <AnalysisPanel
        collection={collection}
        result={analysis.data}
        loading={analysis.isFetching}
        failed={analysis.isError}
      />
    </details>
  );
}

// ------------------------------------------------------------------------------------- dashboard

function RecordPips({ run }: { run: ArenaView }) {
  return (
    <div
      className={styles.record}
      role="img"
      aria-label={`${run.wins.toString()} wins of ${run.winsToComplete.toString()}, ${run.losses.toString()} losses of ${run.lossesToEliminate.toString()}`}
    >
      <span className={styles.recordLabel}>Wins</span>
      <span className={styles.pips}>
        {Array.from({ length: run.winsToComplete }, (_, i) => (
          <span key={i} className={styles.pip} data-filled={i < run.wins ? 'win' : undefined} />
        ))}
      </span>
      <span className={styles.recordLabel}>Losses</span>
      <span className={styles.pips}>
        {Array.from({ length: run.lossesToEliminate }, (_, i) => (
          <span key={i} className={styles.pip} data-filled={i < run.losses ? 'loss' : undefined} />
        ))}
      </span>
    </div>
  );
}

function Dashboard({ run, collection }: { run: ArenaView; collection: Collection }) {
  const services = useServices();
  const { opening, error, open } = useOpenEncounter();
  const openNumber = run.openEncounter;
  const openEncounter =
    openNumber === null ? undefined : run.encounters.find((e) => e.encounterNumber === openNumber);
  const held =
    openEncounter !== undefined && services.credentials.token(openEncounter.matchId) !== null;

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Draft Arena · encounters</p>
        <h1 className={page.title}>
          Record {run.wins}–{run.losses}
        </h1>
        <p className={page.lede}>
          Seven wins complete the run; three losses end it. Your deck is fixed for the whole run.
        </p>
        <RecordPips run={run} />
      </header>

      <section className={styles.next} aria-labelledby="next-title">
        <h2 id="next-title" className={page.sectionTitle}>
          {openEncounter !== undefined
            ? `Encounter ${openEncounter.encounterNumber.toString()}`
            : 'Next encounter'}
        </h2>
        {openEncounter !== undefined ? (
          <>
            <p>
              Encounter {openEncounter.encounterNumber} against a{' '}
              <strong>{difficultyLabel(openEncounter.difficulty)}</strong> CPU is in progress.
            </p>
            <PlaqueButton
              variant="primary"
              size="lg"
              disabled={opening}
              aria-busy={opening || undefined}
              onClick={() => {
                void open(run, openEncounter.encounterNumber);
              }}
            >
              {held ? 'Continue the encounter' : 'Resume the encounter'}
            </PlaqueButton>
          </>
        ) : (
          run.nextEncounter !== null && (
            <>
              <p>
                Encounter {run.nextEncounter.encounterNumber} of at most {run.maxEncounters}: a{' '}
                <strong>{difficultyLabel(run.nextEncounter.difficulty)}</strong> CPU with a random
                personality and a CPU deck you have not faced in this run.
              </p>
              <PlaqueButton
                variant="primary"
                size="lg"
                disabled={opening}
                aria-busy={opening || undefined}
                onClick={() => {
                  if (run.nextEncounter !== null) {
                    void open(run, run.nextEncounter.encounterNumber);
                  }
                }}
              >
                {opening
                  ? 'Opening the encounter…'
                  : `Start encounter ${run.nextEncounter.encounterNumber.toString()}`}
              </PlaqueButton>
            </>
          )
        )}
        {error !== null && (
          <p className={styles.alert} role="alert">
            {error}
          </p>
        )}
      </section>

      <EncounterHistory run={run} />
      <DeckSummary run={run} collection={collection} title="Your arena deck" />
      <DeckAnalysisDetails run={run} collection={collection} />
      <nav className={styles.actions} aria-label="Leave the run">
        <PlaqueLink to="/arena">Draft Arena</PlaqueLink>
        <PlaqueLink to="/">Main menu</PlaqueLink>
      </nav>
      <AbandonControl run={run} />
    </div>
  );
}

function encounterResult(encounter: ArenaEncounter): string {
  switch (encounter.outcome) {
    case 'WIN':
      return `Won ${encounter.yourDuelWins.toString()}–${encounter.opponentDuelWins.toString()}`;
    case 'LOSS':
      return `Lost ${encounter.yourDuelWins.toString()}–${encounter.opponentDuelWins.toString()}`;
    case 'ABANDONED':
      return 'Abandoned';
    case null:
      return 'In progress';
  }
}

function EncounterHistory({ run }: { run: ArenaView }) {
  if (run.encounters.length === 0) {
    return null;
  }
  return (
    <section className={page.section} aria-labelledby="history-title">
      <h2 id="history-title" className={page.sectionTitle}>
        Encounters
      </h2>
      <ol className={styles.encounters}>
        {run.encounters.map((e) => (
          <li
            key={e.encounterNumber}
            className={styles.encounter}
            data-outcome={e.outcome?.toLowerCase() ?? 'open'}
          >
            <span className={styles.encounterNumber}>{e.encounterNumber}</span>
            <span className={styles.encounterBody}>
              <strong>{encounterResult(e)}</strong>
              <span className={page.caption}>
                {difficultyLabel(e.difficulty)} CPU ·{' '}
                {e.outcome === 'ABANDONED' && e.personality === null
                  ? 'Opponent not revealed'
                  : personalityLabel(e.personality)}
                {e.cpuDeck !== null &&
                  ` · ${e.cpuDeck.name} (${e.cpuDeck.primaryFactions.join(' + ')})`}
              </span>
            </span>
            {e.outcome !== null && e.outcome !== 'ABANDONED' && (
              <PlaqueLink to={`/match/${e.matchId}`} className={styles.smallLink}>
                Duels
              </PlaqueLink>
            )}
          </li>
        ))}
      </ol>
    </section>
  );
}

/** Abandoning ends the run for good, so it asks first; the history and deck are kept. */
function AbandonControl({ run }: { run: ArenaView }) {
  const command = useArenaCommand(run.runId);
  const [asking, setAsking] = useState(false);
  const dialog = useRef<HTMLDivElement>(null);
  useEffect(() => {
    // The question takes the focus, so keyboard and screen-reader users land on it.
    if (asking) {
      dialog.current?.focus();
    }
  }, [asking]);
  if (asking) {
    return (
      <div
        ref={dialog}
        tabIndex={-1}
        className={styles.abandon}
        role="alertdialog"
        aria-labelledby="abandon-question"
      >
        <p id="abandon-question">
          Abandon this run? It ends at {run.wins}–{run.losses}
          {run.openEncounter !== null ? ' and the encounter in progress is not finished' : ''}. This
          cannot be undone.
        </p>
        <div className={styles.actions}>
          <PlaqueButton
            disabled={command.isPending}
            onClick={() => {
              command.mutate({ action: 'abandon', body: { confirm: true } });
            }}
          >
            Yes, abandon the run
          </PlaqueButton>
          <PlaqueButton
            variant="primary"
            onClick={() => {
              setAsking(false);
            }}
          >
            Keep playing
          </PlaqueButton>
        </div>
        {command.isError && (
          <p className={styles.alert} role="alert">
            {arenaErrorText(command.error)}
          </p>
        )}
      </div>
    );
  }
  return (
    <button
      type="button"
      className={styles.abandonLink}
      onClick={() => {
        setAsking(true);
      }}
    >
      Abandon run…
    </button>
  );
}

// ---------------------------------------------------------------------------------------- result

function RunResult({ run, collection }: { run: ArenaView; collection: Collection }) {
  const services = useServices();
  const navigate = useNavigate();
  const { starting, error, start } = useStartArenaRun();
  const [copyError, setCopyError] = useState<string | null>(null);
  const complete = run.status === 'COMPLETE';
  const won = run.endReason === 'SEVEN_WINS';

  return (
    <div className={page.scene}>
      <header
        className={styles.resultBanner}
        data-outcome={won ? 'won' : complete ? 'lost' : 'abandoned'}
      >
        <p className={page.eyebrow}>Draft Arena · {complete ? 'run complete' : 'run abandoned'}</p>
        <h1 className={page.title}>
          Final record {run.wins}–{run.losses}
        </h1>
        <p className={page.lede}>{endReasonText(run)}</p>
        <RecordPips run={run} />
      </header>

      <nav className={styles.actions} aria-label="What next">
        {run.deck.complete ? (
          <PlaqueButton
            variant="primary"
            size="lg"
            onClick={() => {
              setCopyError(null);
              const saved = services.decks.create({
                name: copiedDeckName(run, new Date(run.createdAt)),
                rulesetVersion: run.rulesetVersion,
                contentHash: collection.contentHash,
                characterIds: run.deck.characterIds,
                magicIds: run.deck.magicIds,
              });
              if (saved === null) {
                setCopyError(
                  'The deck could not be saved: this browser already holds the most decks it can keep.',
                );
                return;
              }
              void navigate(`/decks/${saved.id}`);
            }}
          >
            Copy the deck to the deck builder
          </PlaqueButton>
        ) : (
          <p className={page.caption}>
            The draft was not finished, so there is no complete deck to copy.
          </p>
        )}
        <PlaqueButton
          disabled={starting}
          aria-busy={starting || undefined}
          onClick={() => {
            void start(run.rulesetVersion);
          }}
        >
          {starting ? 'Starting the run…' : 'Start a new run'}
        </PlaqueButton>
        <PlaqueLink to="/">Main menu</PlaqueLink>
      </nav>
      {(copyError ?? error) !== null && (
        <p className={styles.alert} role="alert">
          {copyError ?? error}
        </p>
      )}

      <EncounterHistory run={run} />
      <DeckSummary
        run={run}
        collection={collection}
        title={run.deck.complete ? 'Your drafted deck' : 'Your picks (incomplete draft)'}
      />
    </div>
  );
}
