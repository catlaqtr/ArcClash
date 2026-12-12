import type { CollectionCharacter, CollectionMagic } from '../api/deckSchemas';

/** Filters and sorting of the collection: presentation only, done in the browser (spec 14). */
export type SortKey = 'name' | 'attack' | 'defense' | 'speed' | 'total';
export type Membership = 'all' | 'in-deck' | 'available';

/** Magic faction filter value for universal magic. */
export const UNIVERSAL = 'Universal';

export interface CollectionFilters {
  readonly query: string;
  readonly factions: readonly string[];
  /** Characters: an ability category tag; magic: the magic category. */
  readonly category: string | null;
  readonly effectKind: string | null;
  readonly minAttack: number | null;
  readonly minDefense: number | null;
  readonly minSpeed: number | null;
  readonly minTotal: number | null;
  readonly membership: Membership;
  readonly sort: SortKey;
}

export const NO_FILTERS: CollectionFilters = {
  query: '',
  factions: [],
  category: null,
  effectKind: null,
  minAttack: null,
  minDefense: null,
  minSpeed: null,
  minTotal: null,
  membership: 'all',
  sort: 'name',
};

const matchesQuery = (query: string, ...texts: (string | null | undefined)[]) => {
  const needle = query.trim().toLowerCase();
  return needle === '' || texts.some((text) => text?.toLowerCase().includes(needle) === true);
};

const atLeast = (value: number, minimum: number | null) => minimum === null || value >= minimum;

const membershipOk = (membership: Membership, inDeck: boolean) =>
  membership === 'all' || (membership === 'in-deck') === inDeck;

/** Name search covers the card name and its ability name. */
export function filterCharacters(
  characters: readonly CollectionCharacter[],
  filters: CollectionFilters,
  inDeck: ReadonlySet<string>,
): CollectionCharacter[] {
  const result = characters.filter(
    (c) =>
      matchesQuery(filters.query, c.name, c.ability?.name) &&
      (filters.factions.length === 0 || filters.factions.includes(c.faction)) &&
      (filters.category === null || c.abilityCategories.includes(filters.category)) &&
      (filters.effectKind === null || c.effectKinds.includes(filters.effectKind)) &&
      atLeast(c.attack, filters.minAttack) &&
      atLeast(c.defense, filters.minDefense) &&
      atLeast(c.speed, filters.minSpeed) &&
      atLeast(c.total, filters.minTotal) &&
      membershipOk(filters.membership, inDeck.has(c.id)),
  );
  const byName = (a: CollectionCharacter, b: CollectionCharacter) => a.name.localeCompare(b.name);
  if (filters.sort === 'name') {
    return result.sort(byName);
  }
  const key = filters.sort;
  return result.sort((a, b) => b[key] - a[key] || byName(a, b));
}

export function filterMagic(
  magic: readonly CollectionMagic[],
  filters: CollectionFilters,
  inDeck: ReadonlySet<string>,
): CollectionMagic[] {
  return magic
    .filter(
      (m) =>
        matchesQuery(filters.query, m.name) &&
        (filters.factions.length === 0 || filters.factions.includes(m.faction ?? UNIVERSAL)) &&
        (filters.category === null || m.category === filters.category) &&
        (filters.effectKind === null || m.effectKinds.includes(filters.effectKind)) &&
        membershipOk(filters.membership, inDeck.has(m.id)),
    )
    .sort((a, b) => a.name.localeCompare(b.name));
}

/** "stat-manipulation" → "Stat manipulation", "STAT_STEAL" → "Stat steal". */
export function categoryLabel(value: string): string {
  const words = value.replace(/[-_]+/g, ' ').trim().toLowerCase();
  return words.charAt(0).toUpperCase() + words.slice(1);
}

export function distinctSorted(values: Iterable<string>): string[] {
  return [...new Set(values)].sort((a, b) => a.localeCompare(b));
}
