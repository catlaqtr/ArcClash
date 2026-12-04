import { z } from 'zod';

import {
  ContentSchema,
  DuelResultSchema,
  StanceSchema,
  StatsSchema,
  StepSchema,
  TieBreakSchema,
  PlayerSideSchema,
  type Card,
  type DuelResult,
  type Effect,
  type MagicCard,
  type YourSynergies,
} from '../api/schemas';
import type { MagicLook, MagicTone } from '../art/magicTone';
import type { BattlefieldEvent } from '../components/types';
import contentJson from './fixtures/content-prototype-2.json';
import resolutionV1 from './fixtures/resolution-v1.json';
import resolutionV2 from './fixtures/resolution-v2.json';

/*
 * DEMONSTRATION DATA for the /preview checkpoint only. The content is a snapshot of
 * GET /api/content/current (prototype-2); the duels are the committed backend resolution fixtures,
 * replayed exactly as stored. The real screens always render the server's match view.
 */

export const CONTENT = ContentSchema.parse(contentJson);
export const FACTIONS = ['Ninja', 'Pirate', 'Knight', 'Mage'] as const;

function find<T extends { id: string }>(items: readonly T[], id: string, what: string): T {
  const item = items.find((candidate) => candidate.id === id);
  if (item === undefined) {
    throw new Error(`demo data: unknown ${what} ${id}`);
  }
  return item;
}

export const character = (id: string): Card => find(CONTENT.characters, id, 'character');
export const magic = (id: string): MagicCard => find(CONTENT.magic, id, 'magic');
export const event = (id: string): BattlefieldEvent => find(CONTENT.events, id, 'event');
export const charactersOf = (faction: string): Card[] =>
  CONTENT.characters.filter((c) => c.factions.includes(faction));

/** How a magic card reads at a glance, from its printed effects. */
export function toneOf(effects: readonly Effect[]): MagicTone {
  if (effects.some((e) => e.kind === 'SHIELD')) {
    return 'ward';
  }
  if (effects.some((e) => e.kind === 'SWAP')) {
    return 'warp';
  }
  return effects.some((e) => e.target === 'OPPONENT' || (e.amount ?? 0) < 0) ? 'hex' : 'boon';
}

/** Tone and, for a single-stat card, the stat it changes. */
export function lookOf(effects: readonly Effect[]): MagicLook {
  const stats = new Set(
    effects.flatMap((e) => (e.kind === 'STAT_CHANGE' && e.stat !== undefined ? [e.stat] : [])),
  );
  const [only] = stats;
  return { tone: toneOf(effects), stat: stats.size === 1 && only !== undefined ? only : null };
}

export const magicLook = (id: string): MagicLook =>
  lookOf(find(CONTENT.magic, id, 'magic').effects);

// --- stored resolution fixtures -----------------------------------------------------------------

const FixtureSide = z.object({
  characterId: z.string(),
  magicId: z.string().nullable(),
  baseStats: StatsSchema,
  finalStats: StatsSchema,
  submittedStance: StanceSchema,
  finalStance: StanceSchema,
  counterBonus: z.number().int(),
  directPowerModifier: z.number().int(),
  finalPower: z.number().int(),
});

const Fixture = z.object({
  formatVersion: z.number().int(),
  rulesetVersion: z.string(),
  eventId: z.string(),
  winner: PlayerSideSchema,
  tieBreak: TieBreakSchema,
  playerOne: FixtureSide,
  playerTwo: FixtureSide,
  steps: z.array(StepSchema),
});

/** Presents a stored resolution document the way a match view presents a resolved duel. */
export function fixtureDuel(json: unknown): DuelResult {
  const fixture = Fixture.parse(json);
  const side = (s: z.infer<typeof FixtureSide>) => ({
    // The card shows the base stats stored in the resolution (pinned at the time).
    fighter: {
      ...character(s.characterId),
      attack: s.baseStats.attack,
      defense: s.baseStats.defense,
      speed: s.baseStats.speed,
    },
    stance: s.submittedStance,
    finalStance: s.finalStance,
    magic: s.magicId === null ? null : magic(s.magicId),
    finalStats: s.finalStats,
    finalPower: s.finalPower,
    counterBonus: s.counterBonus,
    directPowerModifier: s.directPowerModifier,
  });
  return DuelResultSchema.parse({
    setNumber: 1,
    duelNumber: 1,
    event: event(fixture.eventId),
    winner: fixture.winner,
    tieBreak: fixture.tieBreak,
    playerOne: side(fixture.playerOne),
    playerTwo: side(fixture.playerTwo),
    steps: fixture.steps,
  });
}

export interface DemoDuel {
  readonly id: string;
  readonly file: string;
  readonly ruleset: string;
  readonly title: string;
  readonly shows: readonly string[];
  readonly duel: DuelResult;
  /** Names of sources in the fixture that are test-only, labelled wherever they appear. */
  readonly fixtureSources: ReadonlySet<string>;
}

export const DEMO_DUELS: readonly DemoDuel[] = [
  {
    id: 'shield',
    file: 'resolution-v2.json',
    ruleset: 'prototype-2',
    title: 'Spell Shield, synergies and a swap',
    shows: [
      'Roster synergies (Knight Guard II, Ninja Pack I) and a battle-order synergy (Tide Ambush)',
      'Chaotic Battlefield swaps ATK and DEF; Spell Shield blocks Mirror Curse',
      'Original and final stance, a counter bonus cancelled and one applied, Duel Power build-up',
    ],
    duel: fixtureDuel(resolutionV2),
    fixtureSources: new Set(['Fixture Ability', 'Fixture Cancel']),
  },
  {
    id: 'counter',
    file: 'resolution-v1.json',
    ruleset: 'prototype-1',
    title: 'Event, magic and counter',
    shows: [
      "Knight's Kingdom event: +3 DEF for Knights, −1 ATK for Pirates",
      'Time Snare magic: −3 SPD on the opposing fighter',
      'Defense beats Attack: +4 counter bonus decides the duel',
    ],
    duel: fixtureDuel(resolutionV1),
    fixtureSources: new Set(),
  },
];

// --- example board states (hand-written in the shape the server sends) ----------------------------

export const DRAFT_DEMO = {
  roster: ['ninja_moon_veil', 'pirate_tide_raider'],
  offer: ['knight_sun_lancer', 'ninja_mist_runner', 'mage_star_sage'],
};

const tier = (synergyId: string, minimum: number) => {
  const synergy = find(CONTENT.rosterSynergies, synergyId, 'synergy');
  const found = synergy.tiers.find((t) => t.minimumCount === minimum);
  if (found === undefined) {
    throw new Error(`demo data: no tier ${minimum} for ${synergyId}`);
  }
  return found;
};

/** Example `yourSynergies` for the draft scene (two fighters drafted). */
export const DRAFT_SYNERGIES: YourSynergies = {
  roster: [
    {
      id: 'ninja-pack',
      faction: 'Ninja',
      count: 1,
      activeTier: null,
      nextTier: tier('ninja-pack', 2),
    },
    {
      id: 'pirate-crew',
      faction: 'Pirate',
      count: 1,
      activeTier: null,
      nextTier: tier('pirate-crew', 2),
    },
  ],
  previousFighterId: null,
  battleOrder: [],
  fighters: [],
};

export const BATTLEFIELD_DEMO = {
  roster: [
    { id: 'ninja_moon_veil', played: true },
    { id: 'pirate_tide_raider', played: true },
    { id: 'ninja_mist_runner', played: false },
    { id: 'knight_sun_lancer', played: false },
    { id: 'mage_star_sage', played: false },
  ],
  magic: [
    { id: 'lightning-dash', used: true },
    { id: 'spell-shield', used: false },
  ],
  opponentRevealed: ['knight_iron_guard', 'mage_flame_weaver'],
  opponentRevealedMagic: ['time-snare'],
  event: 'wind-festival',
};

/** Example `yourSynergies` for the battlefield scene: Tide Raider fought last. */
export const BATTLEFIELD_SYNERGIES: YourSynergies = {
  roster: [
    {
      id: 'ninja-pack',
      faction: 'Ninja',
      count: 2,
      activeTier: tier('ninja-pack', 2),
      nextTier: tier('ninja-pack', 3),
    },
    {
      id: 'pirate-crew',
      faction: 'Pirate',
      count: 1,
      activeTier: null,
      nextTier: tier('pirate-crew', 2),
    },
    {
      id: 'knight-guard',
      faction: 'Knight',
      count: 1,
      activeTier: null,
      nextTier: tier('knight-guard', 2),
    },
    {
      id: 'mage-circle',
      faction: 'Mage',
      count: 1,
      activeTier: null,
      nextTier: tier('mage-circle', 2),
    },
  ],
  previousFighterId: 'pirate_tide_raider',
  battleOrder: [find(CONTENT.battleOrderSynergies, 'tide-ambush', 'battle-order synergy')],
  fighters: [
    {
      characterId: 'ninja_mist_runner',
      synergies: [
        {
          type: 'ROSTER_SYNERGY',
          id: 'ninja-pack',
          name: 'Ninja Pack I',
          effects: tier('ninja-pack', 2).effects,
        },
        {
          type: 'BATTLE_ORDER_SYNERGY',
          id: 'tide-ambush',
          name: 'Tide Ambush',
          effects: find(CONTENT.battleOrderSynergies, 'tide-ambush', 'battle-order synergy')
            .effects,
        },
      ],
    },
    { characterId: 'knight_sun_lancer', synergies: [] },
    { characterId: 'mage_star_sage', synergies: [] },
  ],
};
