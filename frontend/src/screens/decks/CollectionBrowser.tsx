import { useId, useMemo, useState } from 'react';

import type { Collection, DeckIds } from '../../api/deckSchemas';
import { FactionEmblem } from '../../art/FactionEmblem';
import { CharacterCard } from '../../components/CharacterCard';
import { MagicCard } from '../../components/MagicCard';
import { Segmented } from '../../components/Segmented';
import { hasRoom, type CardKind } from '../../decks/deckModel';
import {
  categoryLabel,
  distinctSorted,
  filterCharacters,
  filterMagic,
  NO_FILTERS,
  UNIVERSAL,
  type CollectionFilters,
  type Membership,
  type SortKey,
} from '../../decks/filters';
import { eligibilityText, magicTone, orderedFactions, toCard, type CardRef } from './deckUi';
import styles from './Decks.module.css';

const SORTS: readonly { value: SortKey; label: string }[] = [
  { value: 'name', label: 'Name' },
  { value: 'attack', label: 'Attack (high first)' },
  { value: 'defense', label: 'Defense (high first)' },
  { value: 'speed', label: 'Speed (high first)' },
  { value: 'total', label: 'Total stats (high first)' },
];

const MEMBERSHIP: readonly { value: Membership; label: string }[] = [
  { value: 'all', label: 'All cards' },
  { value: 'in-deck', label: 'In deck' },
  { value: 'available', label: 'Not in deck' },
];

const STAT_FILTERS = [
  { key: 'minAttack', label: 'ATK at least' },
  { key: 'minDefense', label: 'DEF at least' },
  { key: 'minSpeed', label: 'SPD at least' },
  { key: 'minTotal', label: 'Total at least' },
] as const;

/**
 * The collection of one ruleset: every card is available (nothing is unlocked). With a deck, each
 * card shows whether it is in the deck and can be added or removed; filtering and sorting happen
 * here in the browser, every rule on the server.
 */
export function CollectionBrowser({
  collection,
  deck,
  onAdd,
  onRemove,
  onDetails,
}: {
  collection: Collection;
  deck: DeckIds | null;
  onAdd?: (card: CardRef) => void;
  onRemove?: (card: CardRef) => void;
  onDetails: (card: CardRef) => void;
}) {
  const [kind, setKind] = useState<CardKind>('character');
  const [filters, setFilters] = useState<CollectionFilters>(NO_FILTERS);
  const ids = useId();
  const update = (changes: Partial<CollectionFilters>) => {
    setFilters((current) => ({ ...current, ...changes }));
  };

  const inDeck = useMemo(
    () => new Set(deck === null ? [] : [...deck.characterIds, ...deck.magicIds]),
    [deck],
  );
  const characters = useMemo(
    () => filterCharacters(collection.characters, filters, inDeck),
    [collection.characters, filters, inDeck],
  );
  const magic = useMemo(
    () => filterMagic(collection.magic, filters, inDeck),
    [collection.magic, filters, inDeck],
  );
  const categories = useMemo(
    () =>
      kind === 'character'
        ? distinctSorted(collection.characters.flatMap((c) => c.abilityCategories))
        : distinctSorted(collection.magic.flatMap((m) => (m.category == null ? [] : [m.category]))),
    [collection, kind],
  );
  const effectKinds = useMemo(
    () =>
      distinctSorted(
        (kind === 'character' ? collection.characters : collection.magic).flatMap(
          (c) => c.effectKinds,
        ),
      ),
    [collection, kind],
  );
  const factionChoices =
    kind === 'character'
      ? orderedFactions(collection.factions)
      : [...orderedFactions(collection.factions), UNIVERSAL];
  const shown = kind === 'character' ? characters.length : magic.length;
  const total = kind === 'character' ? collection.characters.length : collection.magic.length;
  const filtered = JSON.stringify({ ...filters, sort: 'name' }) !== JSON.stringify(NO_FILTERS);
  const full = deck !== null && !hasRoom(deck, kind, collection.deckRules);

  return (
    <section className={styles.browser} aria-labelledby={`${ids}-title`}>
      <h2 id={`${ids}-title`} className="visually-hidden">
        Card collection
      </h2>
      <Segmented
        legend="Card type"
        hideLegend
        options={[
          { value: 'character', label: `Characters (${String(collection.characters.length)})` },
          { value: 'magic', label: `Magic (${String(collection.magic.length)})` },
        ]}
        value={kind}
        onChange={(value) => {
          setKind(value);
          setFilters((current) => ({
            ...NO_FILTERS,
            query: current.query,
            membership: current.membership,
          }));
        }}
      />

      <div className={styles.filters} role="search" aria-label="Filter the collection">
        <label className={styles.field}>
          <span>Search by name</span>
          <input
            type="search"
            value={filters.query}
            placeholder={kind === 'character' ? 'Card or ability name' : 'Magic name'}
            onChange={(e) => {
              update({ query: e.target.value });
            }}
          />
        </label>
        <fieldset className={styles.chips}>
          <legend>Faction</legend>
          {factionChoices.map((faction) => {
            const on = filters.factions.includes(faction);
            return (
              <button
                key={faction}
                type="button"
                className={styles.chip}
                aria-pressed={on}
                onClick={() => {
                  update({
                    factions: on
                      ? filters.factions.filter((f) => f !== faction)
                      : [...filters.factions, faction],
                  });
                }}
              >
                {faction !== UNIVERSAL && <FactionEmblem faction={faction} size="1.1em" />}
                {faction}
              </button>
            );
          })}
        </fieldset>
        <label className={styles.field}>
          <span>{kind === 'character' ? 'Ability category' : 'Magic category'}</span>
          <select
            value={filters.category ?? ''}
            onChange={(e) => {
              update({ category: e.target.value === '' ? null : e.target.value });
            }}
          >
            <option value="">Any</option>
            {categories.map((c) => (
              <option key={c} value={c}>
                {categoryLabel(c)}
              </option>
            ))}
          </select>
        </label>
        <label className={styles.field}>
          <span>Effect</span>
          <select
            value={filters.effectKind ?? ''}
            onChange={(e) => {
              update({ effectKind: e.target.value === '' ? null : e.target.value });
            }}
          >
            <option value="">Any</option>
            {effectKinds.map((k) => (
              <option key={k} value={k}>
                {categoryLabel(k)}
              </option>
            ))}
          </select>
        </label>
        {kind === 'character' && (
          <>
            {STAT_FILTERS.map(({ key, label }) => (
              <label key={key} className={`${styles.field} ${styles.statField}`}>
                <span>{label}</span>
                <input
                  type="number"
                  inputMode="numeric"
                  min={0}
                  max={30}
                  value={filters[key] ?? ''}
                  onChange={(e) => {
                    const value = e.target.value === '' ? null : Number(e.target.value);
                    update({ [key]: value === null || Number.isNaN(value) ? null : value });
                  }}
                />
              </label>
            ))}
            <label className={styles.field}>
              <span>Sort by</span>
              <select
                value={filters.sort}
                onChange={(e) => {
                  update({ sort: e.target.value as SortKey });
                }}
              >
                {SORTS.map((s) => (
                  <option key={s.value} value={s.value}>
                    {s.label}
                  </option>
                ))}
              </select>
            </label>
          </>
        )}
        {deck !== null && (
          <div className={styles.wide}>
            <Segmented
              legend="Show"
              options={MEMBERSHIP}
              value={filters.membership}
              onChange={(membership) => {
                update({ membership });
              }}
            />
          </div>
        )}
      </div>

      <div className={styles.resultLine}>
        <p role="status" className={styles.resultCount}>
          Showing {shown} of {total} {kind === 'character' ? 'characters' : 'magic cards'}
          {full && ` · the deck has all its ${kind === 'character' ? 'characters' : 'magic cards'}`}
        </p>
        {filtered && (
          <button
            type="button"
            className={styles.linkButton}
            onClick={() => {
              setFilters(NO_FILTERS);
            }}
          >
            Clear filters
          </button>
        )}
      </div>

      {shown === 0 ? (
        <p className={styles.empty}>No card matches these filters.</p>
      ) : (
        <ul
          className={styles.grid}
          aria-label={kind === 'character' ? 'Characters' : 'Magic cards'}
        >
          {kind === 'character'
            ? characters.map((c) => (
                <Tile
                  key={c.id}
                  name={c.name}
                  inDeck={inDeck.has(c.id)}
                  withDeck={deck !== null}
                  full={full}
                  detail={c.ability == null ? 'No ability' : c.ability.name}
                  onDetails={() => {
                    onDetails({ kind, id: c.id });
                  }}
                  onAdd={() => onAdd?.({ kind, id: c.id })}
                  onRemove={() => onRemove?.({ kind, id: c.id })}
                >
                  <CharacterCard
                    card={toCard(c)}
                    size="sm"
                    state={inDeck.has(c.id) ? 'selected' : 'idle'}
                  />
                </Tile>
              ))
            : magic.map((m) => (
                <Tile
                  key={m.id}
                  name={m.name}
                  inDeck={inDeck.has(m.id)}
                  withDeck={deck !== null}
                  full={full}
                  detail={eligibilityText(m)}
                  onDetails={() => {
                    onDetails({ kind, id: m.id });
                  }}
                  onAdd={() => onAdd?.({ kind, id: m.id })}
                  onRemove={() => onRemove?.({ kind, id: m.id })}
                >
                  <MagicCard
                    card={m}
                    tone={magicTone(m)}
                    size="sm"
                    state={inDeck.has(m.id) ? 'selected' : 'idle'}
                  />
                </Tile>
              ))}
        </ul>
      )}
    </section>
  );
}

function Tile({
  name,
  inDeck,
  withDeck,
  full,
  detail,
  onDetails,
  onAdd,
  onRemove,
  children,
}: {
  name: string;
  inDeck: boolean;
  withDeck: boolean;
  full: boolean;
  detail: string;
  onDetails: () => void;
  onAdd: () => void;
  onRemove: () => void;
  children: React.ReactNode;
}) {
  return (
    <li className={styles.tile} data-in-deck={inDeck || undefined}>
      {children}
      <span className={styles.tileDetail}>{detail}</span>
      <span className={styles.tileActions}>
        <button
          type="button"
          className={styles.smallButton}
          onClick={onDetails}
          aria-label={`Details of ${name}`}
        >
          Details
        </button>
        {withDeck &&
          (inDeck ? (
            <button
              type="button"
              className={styles.smallButton}
              data-variant="remove"
              aria-label={`Remove ${name} from the deck`}
              onClick={onRemove}
            >
              Remove
            </button>
          ) : (
            <button
              type="button"
              className={styles.smallButton}
              data-variant="add"
              aria-label={`Add ${name} to the deck`}
              disabled={full}
              onClick={onAdd}
            >
              Add
            </button>
          ))}
      </span>
    </li>
  );
}
