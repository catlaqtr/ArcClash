import type { Collection, DeckValidation } from '../../api/deckSchemas';
import { FactionEmblem } from '../../art/FactionEmblem';
import type { SavedDeck } from '../../decks/deckStore';
import { findingText } from '../../decks/findings';
import { deckState, eligibilityText, orderedFactions, STATE_LABEL, type CardRef } from './deckUi';
import styles from './Decks.module.css';

/**
 * The deck being built: its counts, the server's errors and warnings, and its cards. Removing a
 * card here is the same as removing it in the collection.
 */
export function DeckPanel({
  collection,
  deck,
  validation,
  checking,
  failed = false,
  onRemove,
  onDetails,
  onStartFromReadyMade,
  onClear,
}: {
  collection: Collection;
  deck: SavedDeck;
  validation: DeckValidation | undefined;
  /** The validation is for an earlier version of the deck: an answer is on its way. */
  checking: boolean;
  /** The server could not check the deck as it is now; the validation is then not shown. */
  failed?: boolean;
  onRemove: (card: CardRef) => void;
  onDetails: (card: CardRef) => void;
  onStartFromReadyMade: () => void;
  onClear: () => void;
}) {
  const rules = collection.deckRules;
  const state = failed
    ? 'unchecked'
    : checking
      ? 'checking'
      : deckState(deck, collection, validation);
  // Findings belong to the deck as the server last checked it: never shown for another version.
  const current = state !== 'checking' && state !== 'unchecked';
  const characters = deck.characterIds.map((id) => ({
    id,
    card: collection.characters.find((c) => c.id === id),
  }));
  const magic = deck.magicIds.map((id) => ({
    id,
    card: collection.magic.find((m) => m.id === id),
  }));
  const factions = orderedFactions(collection.factions);
  const empty = deck.characterIds.length === 0 && deck.magicIds.length === 0;

  return (
    <section className={styles.deckPanel} aria-labelledby="deck-panel-title">
      <header className={styles.panelHeader}>
        <h2 id="deck-panel-title" className={styles.panelTitle}>
          Deck
        </h2>
        <span className={styles.stateBadge} data-state={state} role="status">
          {STATE_LABEL[state]}
        </span>
      </header>

      <div className={styles.meters}>
        <Meter label="Characters" count={deck.characterIds.length} of={rules.characters} />
        <Meter label="Magic" count={deck.magicIds.length} of={rules.magic} />
      </div>

      {state === 'draft' && (
        <p className={styles.caption}>
          Drafts are saved but cannot start a match. A deck needs exactly {rules.characters}{' '}
          characters and {rules.magic} magic cards, each at most once.
        </p>
      )}
      {state === 'unchecked' && (
        <p className={styles.caption} role="alert">
          The server could not check this deck. Your changes are saved in this browser; it checks
          again when you edit the deck or the connection returns.
        </p>
      )}
      {current && validation !== undefined && validation.errors.length > 0 && state !== 'draft' && (
        <ul className={styles.findings} data-tone="error" aria-label="Problems to fix">
          {validation.errors.map((e) => (
            <li key={`${e.code}-${e.path}`}>{findingText(e, deck, collection)}</li>
          ))}
        </ul>
      )}
      {current && validation !== undefined && validation.warnings.length > 0 && (
        <ul
          className={styles.findings}
          data-tone="warning"
          aria-label="Warnings (they never block a match)"
        >
          {validation.warnings.map((w) => (
            <li key={`${w.code}-${w.path}`}>{findingText(w, deck, collection)}</li>
          ))}
        </ul>
      )}

      {empty ? (
        <div className={styles.emptyDeck}>
          <p>
            This deck is empty. Add cards from the collection, or start from a copy of the
            ready-made deck.
          </p>
          <button type="button" className={styles.smallButton} onClick={onStartFromReadyMade}>
            Start from the ready-made deck
          </button>
        </div>
      ) : (
        <>
          <h3 className={styles.listTitle}>
            Characters {deck.characterIds.length}/{rules.characters}
          </h3>
          {factions.map((faction) => {
            const ofFaction = characters
              .filter((c) => c.card?.faction === faction)
              .sort((a, b) => (a.card?.name ?? '').localeCompare(b.card?.name ?? ''));
            if (ofFaction.length === 0) {
              return null;
            }
            return (
              <div key={faction} className={styles.factionGroup}>
                <p className={styles.factionLabel}>
                  <FactionEmblem faction={faction} size="1.1em" />
                  {faction} · {ofFaction.length}
                </p>
                <ul className={styles.rows}>
                  {ofFaction.map(({ id, card }) => (
                    <Row
                      key={id}
                      name={card?.name ?? id}
                      meta={
                        card === undefined
                          ? ''
                          : `${String(card.attack)} / ${String(card.defense)} / ${String(card.speed)}`
                      }
                      onDetails={() => {
                        onDetails({ kind: 'character', id });
                      }}
                      onRemove={() => {
                        onRemove({ kind: 'character', id });
                      }}
                    />
                  ))}
                </ul>
              </div>
            );
          })}
          <Missing
            ids={characters.filter((c) => c.card === undefined).map((c) => c.id)}
            onRemove={(id) => {
              onRemove({ kind: 'character', id });
            }}
          />
          <h3 className={styles.listTitle}>
            Magic {deck.magicIds.length}/{rules.magic}
          </h3>
          <ul className={styles.rows}>
            {magic
              .filter((m) => m.card !== undefined)
              .map(({ id, card }) => (
                <Row
                  key={id}
                  name={card?.name ?? id}
                  meta={card === undefined ? '' : eligibilityText(card)}
                  onDetails={() => {
                    onDetails({ kind: 'magic', id });
                  }}
                  onRemove={() => {
                    onRemove({ kind: 'magic', id });
                  }}
                />
              ))}
          </ul>
          <Missing
            ids={magic.filter((m) => m.card === undefined).map((m) => m.id)}
            onRemove={(id) => {
              onRemove({ kind: 'magic', id });
            }}
          />
          <button type="button" className={styles.linkButton} onClick={onClear}>
            Remove every card
          </button>
        </>
      )}
    </section>
  );
}

function Meter({ label, count, of }: { label: string; count: number; of: number }) {
  return (
    <div className={styles.meter} data-complete={count === of || undefined}>
      <span className={styles.meterLabel}>
        {label}
        <strong>
          {count}/{of}
        </strong>
      </span>
      <progress
        max={of}
        value={Math.min(count, of)}
        aria-label={`${label}: ${String(count)} of ${String(of)}`}
      />
    </div>
  );
}

function Row({
  name,
  meta,
  onDetails,
  onRemove,
}: {
  name: string;
  meta: string;
  onDetails: () => void;
  onRemove: () => void;
}) {
  return (
    <li className={styles.row}>
      <button
        type="button"
        className={styles.rowName}
        aria-label={`${name}, show details`}
        onClick={onDetails}
      >
        {name}
      </button>
      <span className={styles.rowMeta}>{meta}</span>
      <button
        type="button"
        className={styles.rowRemove}
        aria-label={`Remove ${name} from the deck`}
        onClick={onRemove}
      >
        ×
      </button>
    </li>
  );
}

/** Ids the ruleset no longer (or never) had: kept as saved, shown so the player can remove them. */
function Missing({ ids, onRemove }: { ids: string[]; onRemove: (id: string) => void }) {
  if (ids.length === 0) {
    return null;
  }
  return (
    <ul className={styles.rows} aria-label="Cards this ruleset does not have">
      {ids.map((id) => (
        <li key={id} className={styles.row} data-missing="true">
          <span className={styles.rowName}>Unknown card: {id}</span>
          <span className={styles.rowMeta}>not in this ruleset</span>
          <button
            type="button"
            className={styles.rowRemove}
            aria-label={`Remove the unknown card ${id} from the deck`}
            onClick={() => {
              onRemove(id);
            }}
          >
            ×
          </button>
        </li>
      ))}
    </ul>
  );
}
