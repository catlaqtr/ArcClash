import { http, HttpResponse } from 'msw';

import type { Card, MagicCard, MatchView } from '../api/schemas';
import type { Services } from '../app/services';
import contentJson from '../preview/fixtures/content-prototype-2.json';
import { MATCH_ID, view } from './views';

export const TOKEN = 'scripted-token-0000000000000000000000000';

export interface RecordedCommand {
  readonly action: string;
  readonly body: Record<string, unknown>;
}

/** Decides the server's answer to a command: the next view, or a problem response. */
export type Script = (command: RecordedCommand, current: MatchView) => MatchView | Response;

/**
 * A match whose server answers are written by the test: GET returns the current view, each
 * command is recorded and answered by `script`. For component tests of single screens; complete
 * games run against the real backend in Playwright.
 */
export class ScriptedMatch {
  readonly commands: RecordedCommand[] = [];
  current: MatchView;
  private readonly script: Script;

  constructor(initial: MatchView, script: Script) {
    this.current = initial;
    this.script = script;
  }

  /** Gives `services` the token and index entry a created match would have. */
  install(services: Services): void {
    services.credentials.confirm(this.current.matchId, TOKEN);
    services.index.record(this.current);
  }

  handlers() {
    return [
      http.get('*/api/matches/:id', () => HttpResponse.json(this.current)),
      http.post('*/api/matches/:id/:action', async ({ request, params }) => {
        const command = {
          action: String(params['action']),
          body: (await request.json()) as Record<string, unknown>,
        };
        this.commands.push(command);
        const answer = this.script(command, this.current);
        if (answer instanceof Response) {
          return answer;
        }
        this.current = answer;
        return HttpResponse.json(answer);
      }),
    ];
  }
}

export function problem(status: number, code: string, detail = code) {
  return HttpResponse.json(
    { type: `urn:arcclash:problem:${code}`, title: code, status, detail, code },
    { status, headers: { 'Content-Type': 'application/problem+json' } },
  );
}

const CONTENT = contentJson as unknown as {
  characters: Card[];
  magic: (MagicCard & { effects: unknown[] })[];
  events: { id: string; name: string; description: string }[];
};

export const realCard = (id: string): Card => {
  const card = CONTENT.characters.find((c) => c.id === id);
  if (card === undefined) {
    throw new Error(`no character ${id}`);
  }
  return card;
};

export const realMagic = (id: string): MagicCard => {
  const card = CONTENT.magic.find((m) => m.id === id);
  if (card === undefined) {
    throw new Error(`no magic ${id}`);
  }
  return { id: card.id, name: card.name, description: card.description };
};

export const realEvent = (id: string) => {
  const event = CONTENT.events.find((e) => e.id === id);
  if (event === undefined) {
    throw new Error(`no event ${id}`);
  }
  return { id: event.id, name: event.name, description: event.description };
};

export const ALL_MAGIC: MagicCard[] = CONTENT.magic.map((m) => realMagic(m.id));

/** A view in the magic selection phase with five drafted fighters. */
export function magicSelectionView(overrides: Partial<MatchView> = {}): MatchView {
  return view({
    status: 'MAGIC_SELECTION',
    awaiting: 'YOUR_MAGIC_SELECTION',
    draft: null,
    roster: [
      'ninja_moon_veil',
      'pirate_tide_raider',
      'knight_sun_lancer',
      'mage_star_sage',
      'ninja_mist_runner',
    ].map((id) => ({ character: realCard(id), played: false })),
    magic: { deck: ALL_MAGIC, selected: [] },
    ...overrides,
  });
}

export { MATCH_ID };

const DUEL_ROSTER = [
  'ninja_moon_veil',
  'pirate_tide_raider',
  'knight_sun_lancer',
  'mage_star_sage',
  'ninja_mist_runner',
];

/** A view awaiting the duel submission for `duelNumber`, the CPU already committed. */
export function duelView(overrides: Partial<MatchView> = {}): MatchView {
  return view({
    status: 'AWAITING_DUEL_SUBMISSION',
    awaiting: 'YOUR_DUEL_SUBMISSION',
    draft: null,
    duelNumber: 1,
    activeEvent: realEvent('heavy-fog'),
    roster: DUEL_ROSTER.map((id) => ({ character: realCard(id), played: false })),
    magic: {
      deck: [],
      selected: [
        { card: realMagic('spell-shield'), used: false },
        { card: realMagic('flame-blade'), used: false },
      ],
    },
    opponent: {
      seat: 'PLAYER_TWO',
      kind: 'CPU',
      ready: true,
      fightersRemaining: 5,
      revealedFighters: [],
      revealedMagic: [],
    },
    ...overrides,
  });
}
