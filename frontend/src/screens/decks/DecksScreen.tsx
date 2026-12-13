import { useQueryClient } from '@tanstack/react-query';
import { useId, useState } from 'react';
import { Link, useNavigate } from 'react-router';

import type { Collection } from '../../api/deckSchemas';
import type { DevelopmentPack } from '../../api/practiceSchemas';
import { useServices } from '../../app/servicesContext';
import { useDevelopmentContent } from '../../app/useContent';
import { FactionEmblem } from '../../art/FactionEmblem';
import { Notice } from '../../components/Notice';
import { PlaqueButton } from '../../components/Plaque';
import { StatusPanel } from '../../components/StatusPanel';
import { checkImport, MAX_IMPORT_BYTES, parseDeckFile } from '../../decks/deckFile';
import { storeFailureText, type SavedDeck } from '../../decks/deckStore';
import { changedMagic, describeChanges, isComplete, unknownIds } from '../../decks/deckModel';
import { useCollection, useDecks } from '../../decks/hooks';
import page from '../page.module.css';
import { copyDeck, downloadDeck } from './exportDeck';
import styles from './Decks.module.css';

/**
 * `/decks`: the decks saved in this browser (spec 4.4, Q-18), new decks, import and export. Custom
 * decks are offered for rulesets that accept them: today the local development packs.
 */
export function DecksScreen() {
  const services = useServices();
  const navigate = useNavigate();
  const development = useDevelopmentContent();
  const decks = useDecks();
  const packs = development.data?.packs ?? [];
  const [chosenPack, setChosenPack] = useState<string | null>(null);
  const pack =
    packs.find((p) => p.id === chosenPack) ??
    packs.find((p) => p.id === 'dev-e5-wave1') ??
    packs[0];
  const [message, setMessage] = useState<string | null>(null);
  const [importing, setImporting] = useState(false);
  const fieldId = useId();

  const create = (fromReadyMade: boolean) => {
    if (pack === undefined) {
      return;
    }
    const deck = services.decks.create({
      name: fromReadyMade ? `${pack.label.replace(/\s*\(.*\)$/, '')} copy` : 'New deck',
      rulesetVersion: pack.rulesetVersion,
      contentHash: pack.contentHash,
      characterIds: fromReadyMade ? pack.deck.characterIds : [],
      magicIds: fromReadyMade ? pack.deck.magicIds : [],
    });
    if (deck === null) {
      setMessage(storeFailureText(services.decks.lastFailure));
      return;
    }
    void navigate(`/decks/${deck.id}`);
  };

  return (
    <div className={page.scene}>
      <header className={page.header}>
        <p className={page.eyebrow}>Deck builder</p>
        <h1 className={page.title}>Your decks</h1>
        <p className={page.lede}>
          A deck is 21 different characters and 8 different magic cards, from any factions. Every
          card is available. Decks are saved in this browser; a match keeps the exact deck it
          started with, so editing a deck never changes a match.
        </p>
      </header>

      {services.decks.hasUnreadable() && (
        <Notice tone="warning">
          Some saved deck data in this browser could not be read. It was kept aside unchanged and is
          not shown here.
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

      {development.isPending ? (
        <StatusPanel tone="loading" title="Looking for rulesets…">
          <p>Asking the server which cards custom decks can use.</p>
        </StatusPanel>
      ) : pack === undefined ? (
        <StatusPanel tone="info" title="No ruleset accepts custom decks here">
          <p>
            Standard matches use the fixed starter deck. Custom decks are offered for the local
            development content, which this server has switched off. Saved decks stay in this
            browser.
          </p>
        </StatusPanel>
      ) : (
        <section className={styles.newDeck} aria-labelledby={`${fieldId}-new`}>
          <h2 id={`${fieldId}-new`} className={page.sectionTitle}>
            New deck
          </h2>
          {packs.length > 1 && (
            <label className={styles.field}>
              <span>Cards from</span>
              <select
                value={pack.id}
                onChange={(e) => {
                  setChosenPack(e.target.value);
                }}
              >
                {packs.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.label}
                  </option>
                ))}
              </select>
            </label>
          )}
          <p className={page.caption}>
            {pack.label}: development content for local play, subject to balancing.
          </p>
          <div className={styles.buttonRow}>
            <PlaqueButton
              variant="primary"
              onClick={() => {
                create(false);
              }}
            >
              New empty deck
            </PlaqueButton>
            <PlaqueButton
              onClick={() => {
                create(true);
              }}
            >
              Copy the ready-made deck
            </PlaqueButton>
            <PlaqueButton
              aria-expanded={importing}
              onClick={() => {
                setImporting((v) => !v);
              }}
            >
              Import a deck
            </PlaqueButton>
            <Link to="/collection" className={styles.linkButton}>
              Browse the collection
            </Link>
          </div>
          {importing && (
            <ImportPanel
              onImported={(deck, notices) => {
                setImporting(false);
                setMessage([`“${deck.name}” was imported.`, ...notices].join(' '));
              }}
            />
          )}
        </section>
      )}

      <section className={page.section} aria-labelledby={`${fieldId}-saved`}>
        <h2 id={`${fieldId}-saved`} className={page.sectionTitle}>
          Saved decks
        </h2>
        {decks.length === 0 ? (
          <p className={styles.empty}>No deck is saved in this browser yet.</p>
        ) : (
          <ul className={styles.deckList}>
            {decks.map((deck) => (
              <DeckItem
                key={deck.id}
                deck={deck}
                label={
                  packs.find((p) => p.rulesetVersion === deck.rulesetVersion)?.label ??
                  deck.rulesetVersion
                }
                factionsOf={(id) =>
                  packs
                    .find((p) => p.rulesetVersion === deck.rulesetVersion)
                    ?.characters.find((c) => c.id === id)?.factions[0]
                }
                packs={packs}
                onMessage={setMessage}
              />
            ))}
          </ul>
        )}
      </section>
    </div>
  );
}

/** A pack's label without its parenthesised note: "E5 Wave 2 (provisional proposal)" → "E5 Wave 2". */
function shortLabel(pack: DevelopmentPack): string {
  return pack.label.replace(/\s*\(.*\)$/, '');
}

function DeckItem({
  deck,
  label,
  factionsOf,
  packs,
  onMessage,
}: {
  deck: SavedDeck;
  label: string;
  factionsOf: (id: string) => string | undefined;
  packs: readonly DevelopmentPack[];
  onMessage: (message: string) => void;
}) {
  const services = useServices();
  const collection = useCollection(deck.rulesetVersion);
  const rules = collection.data?.deckRules;
  const [confirming, setConfirming] = useState(false);
  const targets = packs.filter((p) => p.rulesetVersion !== deck.rulesetVersion);
  const [copying, setCopying] = useState(false);
  const [targetId, setTargetId] = useState<string | null>(null);
  const target = targets.find((p) => p.id === targetId) ?? targets[targets.length - 1];
  // Magic the target defines differently: shown before copying and repeated after, never applied silently.
  const changes =
    target === undefined || collection.data == null
      ? null
      : changedMagic(deck, collection.data, target);

  /** Copies the deck to the chosen ruleset only if it has every card; the original stays as it is. */
  const copyToTarget = () => {
    if (target === undefined) {
      return;
    }
    const missing = unknownIds(deck, target);
    if (missing.length > 0) {
      const source = packs.find((p) => p.rulesetVersion === deck.rulesetVersion);
      const names = missing.map(
        (id) =>
          source?.characters.find((c) => c.id === id)?.name ??
          source?.magic.find((m) => m.id === id)?.name ??
          id,
      );
      onMessage(
        `“${deck.name}” was not copied: ${shortLabel(target)} does not have ${names.join(', ')}. The deck is unchanged.`,
      );
      return;
    }
    const copy = services.decks.copyToRuleset(deck.id, {
      rulesetVersion: target.rulesetVersion,
      contentHash: target.contentHash,
      name: shortLabel(target),
    });
    setCopying(false);
    onMessage(
      copy === null
        ? storeFailureText(services.decks.lastFailure)
        : `“${copy.name}” was created for ${shortLabel(target)}. The original deck is unchanged.` +
            (changes !== null && changes.length > 0
              ? ` Magic that works differently in ${shortLabel(target)}: ${describeChanges(changes)}.`
              : ''),
    );
  };
  const counts = new Map<string, number>();
  deck.characterIds.forEach((id) => {
    const faction = factionsOf(id);
    if (faction !== undefined) {
      counts.set(faction, (counts.get(faction) ?? 0) + 1);
    }
  });
  const complete = rules !== undefined && isComplete(deck, rules);
  const of = (size: number | undefined) => (size === undefined ? '' : `/${String(size)}`);

  return (
    <li className={styles.deckItem}>
      <div className={styles.deckItemMain}>
        <Link to={`/decks/${deck.id}`} className={styles.deckName}>
          {deck.name}
        </Link>
        <span className={styles.deckMeta}>
          {label} · {deck.characterIds.length}
          {of(rules?.characters)} characters · {deck.magicIds.length}
          {of(rules?.magic)} magic
          {rules !== undefined && !complete && ' · draft'}
        </span>
        <span className={styles.deckFactions} aria-label="Characters per faction">
          {[...counts].map(([faction, count]) => (
            <span key={faction}>
              <FactionEmblem faction={faction} size="1em" /> {count}
            </span>
          ))}
        </span>
      </div>
      <div className={styles.deckItemActions}>
        <Link
          to={`/decks/${deck.id}`}
          className={styles.smallButton}
          aria-label={`Edit ${deck.name}`}
        >
          Edit
        </Link>
        <button
          type="button"
          className={styles.smallButton}
          onClick={() => {
            const copy = services.decks.duplicate(deck.id);
            onMessage(
              copy === null
                ? storeFailureText(services.decks.lastFailure)
                : `“${copy.name}” was created.`,
            );
          }}
          aria-label={`Duplicate ${deck.name}`}
        >
          Duplicate
        </button>
        {targets.length > 0 && (
          <button
            type="button"
            className={styles.smallButton}
            aria-expanded={copying}
            onClick={() => {
              setCopying((v) => !v);
            }}
            aria-label={`Copy ${deck.name} to another ruleset`}
          >
            Copy to…
          </button>
        )}
        <button
          type="button"
          className={styles.smallButton}
          onClick={() => {
            onMessage(
              downloadDeck(deck)
                ? 'The deck file was downloaded.'
                : 'This browser cannot download files.',
            );
          }}
          aria-label={`Export ${deck.name}`}
        >
          Export
        </button>
        <button
          type="button"
          className={styles.smallButton}
          onClick={() => {
            void copyDeck(deck).then((copied) => {
              onMessage(
                copied ? 'The deck code was copied.' : 'The clipboard is not available here.',
              );
            });
          }}
          aria-label={`Copy code of ${deck.name}`}
        >
          Copy code
        </button>
        {copying && target !== undefined && (
          <span
            className={styles.inlineConfirm}
            role="group"
            aria-label={`Copy ${deck.name} to another ruleset`}
          >
            <select
              aria-label="Target ruleset"
              value={target.id}
              onChange={(e) => {
                setTargetId(e.target.value);
              }}
            >
              {targets.map((p) => (
                <option key={p.id} value={p.id}>
                  {p.label}
                </option>
              ))}
            </select>
            <button type="button" className={styles.smallButton} onClick={copyToTarget}>
              Copy as a new deck
            </button>
            {changes !== null && (
              <span role="note" aria-label="Changed magic">
                {changes.length > 0
                  ? `Changed in ${shortLabel(target)}: ${describeChanges(changes)}.`
                  : `Every magic card of this deck works the same in ${shortLabel(target)}.`}
              </span>
            )}
          </span>
        )}
        {confirming ? (
          <span className={styles.inlineConfirm} role="group" aria-label={`Delete ${deck.name}?`}>
            <span>Delete for good?</span>
            <button
              type="button"
              className={styles.smallButton}
              data-variant="remove"
              onClick={() => {
                onMessage(
                  services.decks.remove(deck.id)
                    ? `“${deck.name}” was deleted.`
                    : storeFailureText(services.decks.lastFailure),
                );
              }}
            >
              Delete
            </button>
            <button
              type="button"
              className={styles.smallButton}
              onClick={() => {
                setConfirming(false);
              }}
            >
              Keep
            </button>
          </span>
        ) : (
          <button
            type="button"
            className={styles.smallButton}
            data-variant="remove"
            onClick={() => {
              setConfirming(true);
            }}
            aria-label={`Delete ${deck.name}`}
          >
            Delete
          </button>
        )}
      </div>
    </li>
  );
}

/** Import from a file or pasted text: checked locally, then against the ruleset's collection. */
function ImportPanel({
  onImported,
}: {
  onImported: (deck: SavedDeck, notices: readonly string[]) => void;
}) {
  const services = useServices();
  const queryClient = useQueryClient();
  const [text, setText] = useState('');
  const [errors, setErrors] = useState<readonly string[]>([]);
  const [busy, setBusy] = useState(false);
  const id = useId();

  const run = async (source: string) => {
    setErrors([]);
    const parsed = parseDeckFile(source);
    if (!parsed.ok) {
      setErrors(parsed.errors);
      return;
    }
    setBusy(true);
    try {
      const version = parsed.file.ruleset.version;
      const collection = await queryClient.query<Collection | null>({
        queryKey: ['deck-collection', version],
        queryFn: async () => (await services.api.getCollection?.(version)) ?? null,
        staleTime: 60_000,
      });
      const checked = checkImport(parsed.file, collection);
      if (!checked.ok) {
        setErrors(checked.errors);
        return;
      }
      const saved = services.decks.create(checked.deck);
      if (saved === null) {
        setErrors([storeFailureText(services.decks.lastFailure)]);
        return;
      }
      onImported(saved, checked.notices);
    } catch {
      setErrors(['The server could not be reached to check the cards. Try again.']);
    } finally {
      setBusy(false);
    }
  };

  return (
    <div className={styles.importPanel}>
      <label className={styles.field}>
        <span>Deck file (.json)</span>
        <input
          type="file"
          accept=".json,application/json"
          onChange={(e) => {
            const file = e.target.files?.[0];
            e.target.value = '';
            if (file === undefined) {
              return;
            }
            if (file.size > MAX_IMPORT_BYTES) {
              setErrors(['The file is too large to be a deck export.']);
              return;
            }
            void file.text().then(run);
          }}
        />
      </label>
      <label className={styles.field} htmlFor={`${id}-code`}>
        <span>Or paste a deck code</span>
      </label>
      <textarea
        id={`${id}-code`}
        className={styles.codeInput}
        rows={5}
        value={text}
        spellCheck={false}
        onChange={(e) => {
          setText(e.target.value);
        }}
      />
      <div className={styles.buttonRow}>
        <PlaqueButton
          variant="primary"
          disabled={busy || text.trim() === ''}
          onClick={() => {
            void run(text);
          }}
        >
          {busy ? 'Checking…' : 'Import pasted code'}
        </PlaqueButton>
      </div>
      {errors.length > 0 && (
        <ul
          className={styles.findings}
          data-tone="error"
          role="alert"
          aria-label="The deck was not imported"
        >
          {errors.map((e) => (
            <li key={e}>{e}</li>
          ))}
        </ul>
      )}
    </div>
  );
}
