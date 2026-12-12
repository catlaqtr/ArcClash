import { useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router';

import { useServices } from '../../app/servicesContext';
import { Notice } from '../../components/Notice';
import { PlaqueButton, PlaqueLink } from '../../components/Plaque';
import { Segmented } from '../../components/Segmented';
import { StatusPanel } from '../../components/StatusPanel';
import { addCard, removeCard } from '../../decks/deckModel';
import { DECK_NAME_MAX, storeFailureText, type SavedDeck } from '../../decks/deckStore';
import { useCollection, useDeck, useDeckAnalysis } from '../../decks/hooks';
import type { Collection } from '../../api/deckSchemas';
import page from '../page.module.css';
import { AnalysisPanel } from './AnalysisPanel';
import { CardDetails } from './CardDetails';
import { CollectionBrowser } from './CollectionBrowser';
import { DeckPanel } from './DeckPanel';
import type { CardRef } from './deckUi';
import { copyDeck, downloadDeck } from './exportDeck';
import styles from './Decks.module.css';

type View = 'collection' | 'deck' | 'analysis';

/** `/decks/:deckId`: the collection and the deck side by side (tabs on phones), saved as you go. */
export function DeckEditorScreen() {
  const { deckId } = useParams();
  const deck = useDeck(deckId);
  const collection = useCollection(deck?.rulesetVersion ?? null);

  if (deck === null) {
    return (
      <StatusPanel
        tone="warning"
        title="Deck not found"
        actions={<PlaqueLink to="/decks">Your decks</PlaqueLink>}
      >
        <p>This browser has no saved deck at this address. It may have been deleted.</p>
      </StatusPanel>
    );
  }
  if (collection.data === undefined) {
    return collection.isError ? (
      <StatusPanel
        tone="error"
        title="The cards could not be loaded"
        actions={
          <PlaqueButton
            variant="primary"
            onClick={() => {
              void collection.refetch();
            }}
          >
            Try again
          </PlaqueButton>
        }
      >
        <p>Check that the backend is running, then try again.</p>
      </StatusPanel>
    ) : (
      <StatusPanel tone="loading" title="Loading the collection…">
        <p>Reading every card of {deck.rulesetVersion} from the server.</p>
      </StatusPanel>
    );
  }
  if (collection.data === null) {
    return (
      <StatusPanel
        tone="warning"
        title="This deck's cards are not available"
        actions={<PlaqueLink to="/decks">Your decks</PlaqueLink>}
      >
        <p>
          The deck was built for {deck.rulesetVersion}, which this server does not offer right now.
          It stays saved in this browser unchanged.
        </p>
      </StatusPanel>
    );
  }
  return <Editor key={deck.id} deck={deck} collection={collection.data} />;
}

function Editor({ deck, collection }: { deck: SavedDeck; collection: Collection }) {
  const services = useServices();
  const navigate = useNavigate();
  const [view, setView] = useState<View>('collection');
  const [details, setDetails] = useState<CardRef | null>(null);
  const [name, setName] = useState(deck.name);
  const [confirmDelete, setConfirmDelete] = useState(false);
  const [message, setMessage] = useState<string | null>(null);
  const [problem, setProblem] = useState<string | null>(null);
  const analysis = useDeckAnalysis(deck.rulesetVersion, deck);
  const changedContent = deck.contentHash !== null && deck.contentHash !== collection.contentHash;

  /** Shows why a change was not kept; a change never looks saved when it is not. */
  const kept = (saved: boolean) => {
    setProblem(saved ? null : storeFailureText(services.decks.lastFailure));
    return saved;
  };
  const save = (ids: { characterIds: readonly string[]; magicIds: readonly string[] }) => {
    kept(
      services.decks.update(deck.id, {
        characterIds: [...ids.characterIds],
        magicIds: [...ids.magicIds],
        contentHash: collection.contentHash,
      }) !== null,
    );
  };
  const add = (card: CardRef) => {
    save(addCard(deck, card.kind, card.id, collection.deckRules));
  };
  const remove = (card: CardRef) => {
    save(removeCard(deck, card.kind, card.id));
  };

  return (
    <div className={`${page.scene} ${styles.editorScene}`}>
      <header className={styles.editorHeader}>
        <div className={styles.editorTitle}>
          <p className={page.eyebrow}>
            <Link to="/decks" className={styles.backLink}>
              Your decks
            </Link>{' '}
            · {collection.label}
          </p>
          <label className={styles.nameField}>
            <span className="visually-hidden">Deck name</span>
            <input
              value={name}
              maxLength={DECK_NAME_MAX}
              aria-label="Deck name"
              onChange={(e) => {
                setName(e.target.value);
                kept(services.decks.update(deck.id, { name: e.target.value }) !== null);
              }}
              onKeyDown={(e) => {
                if (e.key === 'Enter') {
                  e.currentTarget.blur();
                }
              }}
            />
          </label>
          <p className={page.caption}>Saved in this browser as you edit.</p>
        </div>
        <div className={styles.editorActions}>
          <button
            type="button"
            className={styles.smallButton}
            onClick={() => {
              const copy = services.decks.duplicate(deck.id);
              if (kept(copy !== null) && copy !== null) {
                void navigate(`/decks/${copy.id}`);
              }
            }}
          >
            Duplicate
          </button>
          <button
            type="button"
            className={styles.smallButton}
            onClick={() => {
              setMessage(
                downloadDeck(deck)
                  ? 'The deck file was downloaded.'
                  : 'This browser cannot download files.',
              );
            }}
          >
            Export file
          </button>
          <button
            type="button"
            className={styles.smallButton}
            onClick={() => {
              void copyDeck(deck).then((copied) => {
                setMessage(
                  copied ? 'The deck code was copied.' : 'The clipboard is not available here.',
                );
              });
            }}
          >
            Copy deck code
          </button>
          <button
            type="button"
            className={styles.smallButton}
            data-variant="remove"
            onClick={() => {
              setConfirmDelete(true);
            }}
          >
            Delete
          </button>
        </div>
      </header>

      {confirmDelete && (
        <div className={styles.confirm} role="group" aria-label={`Delete ${deck.name}?`}>
          <p>
            Delete “{deck.name}” from this browser? This cannot be undone. Matches already played
            with it are not affected.
          </p>
          <PlaqueButton
            onClick={() => {
              if (kept(services.decks.remove(deck.id))) {
                void navigate('/decks');
              } else {
                setConfirmDelete(false);
              }
            }}
          >
            Delete deck
          </PlaqueButton>
          <PlaqueButton
            variant="primary"
            onClick={() => {
              setConfirmDelete(false);
            }}
          >
            Keep it
          </PlaqueButton>
        </div>
      )}
      {problem !== null && (
        <Notice
          tone="error"
          onDismiss={() => {
            setProblem(null);
          }}
        >
          {problem}
        </Notice>
      )}
      {message !== null && (
        <Notice
          tone="info"
          onDismiss={() => {
            setMessage(null);
          }}
        >
          {message}
        </Notice>
      )}
      {changedContent && (
        <Notice tone="warning">
          The cards of {collection.label} changed since this deck was last edited. The deck is kept
          as it was; check the problems and warnings below before playing.
        </Notice>
      )}

      <div className={styles.viewSwitch}>
        <Segmented
          legend="Show"
          hideLegend
          options={[
            { value: 'collection', label: 'Collection' },
            {
              value: 'deck',
              label: `Deck ${String(deck.characterIds.length + deck.magicIds.length)}/${String(collection.deckRules.characters + collection.deckRules.magic)}`,
            },
            { value: 'analysis', label: 'Analysis' },
          ]}
          value={view}
          onChange={setView}
        />
      </div>

      <div className={styles.editor} data-view={view}>
        <div className={styles.collectionColumn}>
          <CollectionBrowser
            collection={collection}
            deck={deck}
            onAdd={add}
            onRemove={remove}
            onDetails={setDetails}
          />
        </div>
        <div className={styles.sideColumn}>
          <div className={styles.deckColumn}>
            <DeckPanel
              collection={collection}
              deck={deck}
              validation={analysis.data?.validation}
              checking={!analysis.current}
              failed={analysis.isError}
              onRemove={remove}
              onDetails={setDetails}
              onStartFromReadyMade={() => {
                save(collection.readyMadeDeck);
              }}
              onClear={() => {
                save({ characterIds: [], magicIds: [] });
              }}
            />
          </div>
          <div className={styles.analysisColumn}>
            <AnalysisPanel
              collection={collection}
              result={analysis.data}
              loading={!analysis.current}
              failed={analysis.isError}
            />
          </div>
        </div>
      </div>

      {details !== null && (
        <CardDetails
          collection={collection}
          card={details}
          deck={deck}
          onAdd={add}
          onRemove={remove}
          onClose={() => {
            setDetails(null);
          }}
        />
      )}
    </div>
  );
}
