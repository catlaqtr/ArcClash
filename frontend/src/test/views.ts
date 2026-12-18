import type { Card, MatchView } from '../api/schemas';

export const MATCH_ID = '6f1c2a5e-8b7d-4c3e-9a1f-2b3c4d5e6f70';

export function card(
  id: string,
  factions: string[] = ['Ninja'],
  stats: [number, number, number] = [5, 6, 7],
): Card {
  return { id, name: id, factions, attack: stats[0], defense: stats[1], speed: stats[2] };
}

/** A schema-valid view of a match waiting for the first draft pick; override what a test needs. */
export function view(overrides: Partial<MatchView> = {}): MatchView {
  return {
    matchId: MATCH_ID,
    mode: 'QUICK_DUEL',
    status: 'DRAFTING',
    you: 'PLAYER_ONE',
    rulesetVersion: 'prototype-2',
    setNumber: 1,
    duelNumber: null,
    awaiting: 'YOUR_DRAFT_PICK',
    score: { yourDuelWins: 0, opponentDuelWins: 0, yourSetWins: 0, opponentSetWins: 0 },
    priorityHolder: 'PLAYER_TWO',
    activeEvent: null,
    draft: {
      pickNumber: 1,
      currentOffer: [card('ninja_a'), card('pirate_b', ['Pirate']), card('mage_c', ['Mage'])],
    },
    roster: [],
    magic: { deck: [], selected: [] },
    yourSynergies: { roster: [], previousFighterId: null, battleOrder: [], fighters: [] },
    eventChoice: [],
    opponent: {
      seat: 'PLAYER_TWO',
      kind: 'CPU',
      ready: false,
      fightersRemaining: 5,
      revealedFighters: [],
      revealedMagic: [],
    },
    duels: [],
    sets: [{ setNumber: 1, yourDuelWins: 0, opponentDuelWins: 0, winner: null }],
    arena: null,
    winner: null,
    version: 3,
    ...overrides,
  };
}
