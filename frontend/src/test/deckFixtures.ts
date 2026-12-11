import { http, HttpResponse } from 'msw';

import type {
  Collection,
  CollectionCharacter,
  CollectionMagic,
  DeckAnalysisResponse,
  DeckValidation,
} from '../api/deckSchemas';
import { problem } from './scripted';

/*
 * Synthetic deck-builder content for component tests: test names and numbers, not game content.
 * The handlers stand in for the server's deck endpoints with the same rules (sizes, duplicates,
 * unknown cards) and a fixed analysis.
 */

export const TEST_RULESET = 'dev-test-decks';
export const TEST_HASH = 'a'.repeat(64);
const FACTIONS = ['Ninja', 'Pirate', 'Knight', 'Mage'] as const;

function character(faction: string, n: number): CollectionCharacter {
  const attack = 3 + ((n * 3) % 6);
  const defense = 3 + ((n * 5) % 6);
  const speed = 3 + ((n * 7) % 6);
  const withAbility = n % 2 === 0;
  return {
    id: `${faction.toLowerCase()}_test_${String(n)}`,
    name: `${faction} Tester ${String(n)}`,
    faction,
    attack,
    defense,
    speed,
    total: attack + defense + speed,
    strength: withAbility ? 'MODERATE' : 'VANILLA',
    ability: withAbility
      ? { name: `${faction} Trick ${String(n)}`, rulesText: `Gain +${String(n)} ATK.` }
      : null,
    abilityCategories: withAbility
      ? ['stat-manipulation', n % 4 === 0 ? 'battle-order' : 'passive']
      : [],
    effectKinds: withAbility ? ['STAT_CHANGE'] : [],
  };
}

function magic(
  id: string,
  name: string,
  faction: string | null,
  category: string,
): CollectionMagic {
  return {
    id,
    name,
    description: `${name}: a test effect.`,
    faction,
    category,
    unsuppressible: false,
    effectKinds: [category === 'theft' ? 'STAT_STEAL' : 'STAT_CHANGE'],
  };
}

const characters = FACTIONS.flatMap((f) => [1, 2, 3, 4, 5, 6, 7, 8].map((n) => character(f, n)));
const magicCards = [
  magic('test_boost', 'Test Boost', null, 'enhancement'),
  magic('test_guard', 'Test Guard', null, 'protection'),
  magic('test_hex', 'Test Hex', null, 'curse'),
  magic('test_shift', 'Test Shift', null, 'stance'),
  magic('test_grab', 'Test Grab', null, 'theft'),
  magic('test_ninja_art', 'Test Ninja Art', 'Ninja', 'strike'),
  magic('test_pirate_art', 'Test Pirate Art', 'Pirate', 'strike'),
  magic('test_knight_art', 'Test Knight Art', 'Knight', 'protection'),
  magic('test_mage_art', 'Test Mage Art', 'Mage', 'curse'),
  magic('test_spare', 'Test Spare', null, 'enhancement'),
];

export const testCollection: Collection = {
  ruleset: TEST_RULESET,
  label: 'Test decks',
  description: 'Synthetic.',
  contentHash: TEST_HASH,
  development: true,
  counterBonus: 4,
  deckRules: { characters: 21, magic: 8, rosterSize: 5 },
  factions: [...FACTIONS],
  characters,
  magic: magicCards,
  synergies: [
    {
      id: 'syn_ninja_t1',
      name: 'Test Shadow Pair',
      kind: 'ROSTER',
      structure: 'FACTION_TIER',
      factions: ['Ninja'],
      tier: 'I',
      beneficiary: 'Ninja',
      rulesText: 'Ninja fighters gain +1 SPD.',
    },
    {
      id: 'syn_ninja_pirate',
      name: 'Test Ambush',
      kind: 'BATTLE_ORDER',
      structure: 'PAIR',
      factions: ['Ninja', 'Pirate'],
      tier: null,
      beneficiary: 'Pirate',
      rulesText: 'A Pirate after a Ninja gains +1 ATK.',
    },
  ],
  readyMadeDeck: {
    characterIds: characters.slice(0, 21).map((c) => c.id),
    magicIds: magicCards.slice(0, 8).map((m) => m.id),
  },
};

/** The test pack as GET /api/development/content lists it. */
export const testPack = {
  id: TEST_RULESET,
  label: 'Test decks (synthetic)',
  description: 'Synthetic.',
  rulesetVersion: TEST_RULESET,
  contentHash: TEST_HASH,
  counterBonus: 4,
  factions: [],
  characters: characters.map((c) => ({
    id: c.id,
    name: c.name,
    factions: [c.faction],
    attack: c.attack,
    defense: c.defense,
    speed: c.speed,
    ability: c.ability ?? null,
  })),
  magic: [],
  events: [],
  synergies: [],
  deck: testCollection.readyMadeDeck,
  warnings: 0,
};

interface Body {
  ruleset: string;
  characterIds: string[];
  magicIds: string[];
}

/** The server's deck checks (sizes, duplicates, unknown cards, unusable faction magic) and paths. */
export function validate(body: Body): DeckValidation {
  const errors: DeckValidation['errors'] = [];
  const warnings: DeckValidation['warnings'] = [];
  if (body.characterIds.length !== 21) {
    errors.push({ code: 'DECK_SIZE', path: 'characterIds', message: 'a deck has 21 characters' });
  }
  if (body.magicIds.length !== 8) {
    errors.push({ code: 'DECK_SIZE', path: 'magicIds', message: 'a deck has 8 magic cards' });
  }
  const check = (list: 'characterIds' | 'magicIds', known: Set<string>) => {
    const seen = new Set<string>();
    body[list].forEach((id, index) => {
      const path = `${list}[${String(index)}]`;
      if (seen.has(id)) {
        errors.push({ code: 'DUPLICATE_CARD', path, message: `'${id}' is already in the deck` });
      } else if (!known.has(id)) {
        errors.push({ code: 'UNKNOWN_CARD', path, message: `no card '${id}'` });
      }
      seen.add(id);
    });
  };
  check('characterIds', new Set(characters.map((c) => c.id)));
  check('magicIds', new Set(magicCards.map((m) => m.id)));
  body.magicIds.forEach((id, index) => {
    const faction = magicCards.find((card) => card.id === id)?.faction;
    if (faction != null && !body.characterIds.some((c) => c.startsWith(faction.toLowerCase()))) {
      warnings.push({
        code: 'FACTION_MAGIC_UNUSABLE',
        path: `magicIds[${String(index)}]`,
        message: `'${id}' needs a ${faction} fighter, and the deck has none`,
      });
    }
  });
  return {
    ruleset: body.ruleset,
    contentHash: TEST_HASH,
    valid: errors.length === 0,
    errors,
    warnings,
  };
}

export function analyse(body: Body): DeckAnalysisResponse {
  const factions = FACTIONS.map((f) => ({
    faction: f,
    characters: body.characterIds.filter((id) => id.startsWith(f.toLowerCase())).length,
    magic: body.magicIds.filter((id) => magicCards.find((m) => m.id === id)?.faction === f).length,
  })).filter((f) => f.characters + f.magic > 0);
  const ninjas = factions.find((f) => f.faction === 'Ninja')?.characters ?? 0;
  const pirates = factions.find((f) => f.faction === 'Pirate')?.characters ?? 0;
  return {
    ruleset: body.ruleset,
    contentHash: TEST_HASH,
    validation: validate(body),
    analysis: {
      characterCount: body.characterIds.length,
      magicCount: body.magicIds.length,
      factions,
      stats: {
        averageAttack: 5,
        averageDefense: 5.5,
        averageSpeed: 6,
        averageTotal: 16.5,
        distribution: [{ stat: 'ATTACK', values: [{ value: 5, count: body.characterIds.length }] }],
      },
      abilityCategories:
        body.characterIds.length > 0 ? [{ category: 'stat-manipulation', count: 3 }] : [],
      tiers:
        ninjas >= 2
          ? [
              {
                synergyId: 'syn_ninja_t1',
                faction: 'Ninja',
                tier: 'I',
                minimumCount: 2,
                maximumCount: 2,
                deckCount: ninjas,
              },
            ]
          : [],
      partnerships: [],
      pairs:
        ninjas >= 1 && pirates >= 1
          ? [{ synergyId: 'syn_ninja_pirate', from: 'Ninja', to: 'Pirate', sameFaction: false }]
          : [],
      chains: [],
      magic: body.magicIds.map((id) => {
        const m = magicCards.find((card) => card.id === id);
        const eligible =
          m?.faction == null
            ? body.characterIds.length
            : body.characterIds.filter((c) => c.startsWith(m.faction!.toLowerCase())).length;
        return {
          magicId: id,
          faction: m?.faction ?? null,
          eligibleCharacters: eligible,
          offeredChance: m?.faction == null ? null : eligible === 0 ? 0 : 0.5,
          status: m?.faction == null ? 'UNIVERSAL' : eligible === 0 ? 'UNUSABLE' : 'USABLE',
        };
      }),
    },
  };
}

/** The deck endpoints and the development content listing for the test pack. */
export function deckHandlers(options: { development?: boolean } = {}) {
  const on = options.development ?? true;
  const notOffered = () =>
    problem(404, 'development-content-unavailable', 'Development content is not available.');
  return [
    http.get('*/api/development/content', () =>
      on ? HttpResponse.json({ packs: [testPack] }) : notOffered(),
    ),
    http.get('*/api/decks/collection/:ruleset', ({ params }) =>
      on && params.ruleset === TEST_RULESET ? HttpResponse.json(testCollection) : notOffered(),
    ),
    http.post('*/api/decks/validation', async ({ request }) =>
      on ? HttpResponse.json(validate((await request.json()) as Body)) : notOffered(),
    ),
    http.post('*/api/decks/analysis', async ({ request }) =>
      on ? HttpResponse.json(analyse((await request.json()) as Body)) : notOffered(),
    ),
  ];
}
