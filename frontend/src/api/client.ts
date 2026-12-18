import type { z } from 'zod';

import {
  CollectionSchema,
  DeckAnalysisSchema,
  DeckValidationSchema,
  type Collection,
  type DeckAnalysisResponse,
  type DeckIds,
  type DeckRequest,
  type DeckValidation,
} from './deckSchemas';
import {
  ArenaEncounterResponseSchema,
  ArenaViewSchema,
  CreateArenaRunResponseSchema,
  type ArenaEncounterResponse,
  type ArenaView,
  type CreateArenaRunResponse,
} from './arenaSchemas';
import { ApiError } from './errors';
import {
  DevelopmentContentSchema,
  DuelLabResultSchema,
  type DevelopmentContent,
  type DuelLabRequest,
  type DuelLabResult,
} from './practiceSchemas';
import {
  ContentSchema,
  CreateMatchResponseSchema,
  MatchViewSchema,
  ProblemSchema,
  type Content,
  type CreateMatchResponse,
  type MatchMode,
  type MatchView,
  type Stance,
} from './schemas';

export type MatchCommand =
  | {
      readonly action: 'draft-picks';
      readonly body: { setNumber: number; pickNumber: number; characterId: string };
    }
  | {
      readonly action: 'magic-selection';
      readonly body: { setNumber: number; magicIds: readonly [string, string] };
    }
  | {
      readonly action: 'event-choice';
      readonly body: { setNumber: number; duelNumber: number; eventId: string };
    }
  | {
      readonly action: 'duel-submissions';
      readonly body: {
        setNumber: number;
        duelNumber: number;
        characterId: string;
        stance: Stance;
        magicId?: string;
      };
    };

export interface CreatedMatch {
  readonly status: 200 | 201;
  readonly response: CreateMatchResponse;
}

/**
 * The body of POST /api/matches: Standard content, or a local development pack (E4), optionally
 * with the player's own custom deck (E6), which the server validates and pins, and the CPU
 * opponent (E7).
 */
export interface CreateMatchBody {
  readonly mode: MatchMode;
  readonly developmentPack?: string;
  readonly deck?: DeckIds;
  /** E7: the CPU opponent, only with a development pack that offers CPU options. */
  readonly cpu?: CpuOpponentChoice;
}

/** E7: a difficulty id, and a personality and CPU deck id or 'random'. */
export interface CpuOpponentChoice {
  readonly difficulty: string;
  readonly personality: string;
  readonly deck: string;
}

/** E9: the Draft Arena's run commands (each names the position it fills, so retries replay). */
export type ArenaCommand =
  | {
      readonly action: 'character-picks';
      readonly body: { pickNumber: number; characterId: string };
    }
  | { readonly action: 'magic-picks'; readonly body: { pickNumber: number; magicId: string } }
  | { readonly action: 'abandon'; readonly body: { confirm: true } };

export interface CreatedArenaRun {
  readonly status: 200 | 201;
  readonly response: CreateArenaRunResponse;
}

export interface ApiClient {
  getContent(): Promise<Content>;
  createMatch(body: CreateMatchBody, idempotencyKey: string): Promise<CreatedMatch>;
  /** E4: the enabled development packs, or null when development content is switched off. */
  getDevelopmentContent?(): Promise<DevelopmentContent | null>;
  /** E4: resolves one configured duel on the real engine; stores nothing. */
  duelLab?(request: DuelLabRequest): Promise<DuelLabResult>;
  /** E6: every card of a ruleset that accepts custom decks; null when it is not offered. */
  getCollection?(ruleset: string): Promise<Collection | null>;
  /** E6: the server's verdict on a deck (spec 4.2); stores nothing. */
  validateDeck?(request: DeckRequest): Promise<DeckValidation>;
  /** E6: the validation and what a roster drafted from the deck could reach; stores nothing. */
  analyseDeck?(request: DeckRequest): Promise<DeckAnalysisResponse>;
  getView(matchId: string, token: string): Promise<MatchView>;
  sendCommand(matchId: string, token: string, command: MatchCommand): Promise<MatchView>;
  /** E9: starts a Draft Arena run on a development pack with CPU decks. */
  createArenaRun?(developmentPack: string, idempotencyKey: string): Promise<CreatedArenaRun>;
  getArenaRun?(runId: string, token: string): Promise<ArenaView>;
  sendArenaCommand?(runId: string, token: string, command: ArenaCommand): Promise<ArenaView>;
  /** E9: creates (or re-issues the unused token of) encounter `encounterNumber`. */
  openArenaEncounter?(
    runId: string,
    token: string,
    encounterNumber: number,
  ): Promise<ArenaEncounterResponse>;
}

export interface ApiClientOptions {
  /** Defaults to the page origin: the Vite proxy forwards /api to the backend. */
  readonly baseUrl?: string;
  readonly fetch?: typeof fetch;
  readonly timeoutMs?: number;
}

const UUID = /^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$/i;

/** Match ids come from storage and routes; only a well-formed UUID is ever placed in a path. */
export function isMatchId(value: string): boolean {
  return UUID.test(value);
}

function matchPath(matchId: string): string {
  if (!isMatchId(matchId)) {
    throw new ApiError({
      kind: 'problem',
      status: 404,
      code: 'match-not-found',
      detail: 'Match not found.',
    });
  }
  return `/api/matches/${matchId}`;
}

function runPath(runId: string): string {
  if (!isMatchId(runId)) {
    throw new ApiError({
      kind: 'problem',
      status: 404,
      code: 'arena-run-not-found',
      detail: 'Arena run not found.',
    });
  }
  return `/api/arena/runs/${runId}`;
}

interface RequestOptions {
  readonly token?: string;
  readonly body?: unknown;
  readonly idempotencyKey?: string;
}

/**
 * The only module that talks to the backend. Tokens travel only in the Authorization header and
 * idempotency keys only in their header; neither is ever put in a URL, an error or a log.
 */
export function createApiClient(options: ApiClientOptions = {}): ApiClient {
  const baseUrl = options.baseUrl ?? '';
  const fetchImpl = options.fetch ?? ((input, init) => globalThis.fetch(input, init));
  const timeoutMs = options.timeoutMs ?? 15_000;

  async function request<S extends z.ZodType>(
    method: 'GET' | 'POST',
    path: string,
    schema: S,
    requestOptions: RequestOptions = {},
  ): Promise<{ status: number; data: z.infer<S> }> {
    const headers = new Headers({ Accept: 'application/json, application/problem+json' });
    if (requestOptions.token !== undefined) {
      headers.set('Authorization', `Bearer ${requestOptions.token}`);
    }
    if (requestOptions.idempotencyKey !== undefined) {
      headers.set('Idempotency-Key', requestOptions.idempotencyKey);
    }
    if (requestOptions.body !== undefined) {
      headers.set('Content-Type', 'application/json');
    }

    let response: Response;
    try {
      response = await fetchImpl(baseUrl + path, {
        method,
        headers,
        body: requestOptions.body === undefined ? null : JSON.stringify(requestOptions.body),
        cache: 'no-store',
        credentials: 'omit',
        referrerPolicy: 'no-referrer',
        signal: AbortSignal.timeout(timeoutMs),
      });
    } catch {
      throw new ApiError({ kind: 'network' });
    }

    let json: unknown;
    try {
      json = await response.json();
    } catch {
      json = undefined;
    }

    if (!response.ok) {
      const problem = ProblemSchema.safeParse(json);
      if (problem.success) {
        throw new ApiError({
          kind: 'problem',
          status: response.status,
          code: problem.data.code,
          detail: problem.data.detail ?? problem.data.title ?? 'The request was rejected.',
        });
      }
      throw new ApiError({ kind: 'http', status: response.status });
    }

    const parsed = schema.safeParse(json);
    if (!parsed.success) {
      throw new ApiError({
        kind: 'invalid-response',
        status: response.status,
        paths: parsed.error.issues.map((issue) => issue.path.join('.')),
      });
    }
    return { status: response.status, data: parsed.data };
  }

  return {
    async getContent() {
      return (await request('GET', '/api/content/current', ContentSchema)).data;
    },
    async createMatch(body, idempotencyKey) {
      const { status, data } = await request('POST', '/api/matches', CreateMatchResponseSchema, {
        body,
        idempotencyKey,
      });
      return { status: status === 201 ? 201 : 200, response: data };
    },
    async getDevelopmentContent() {
      try {
        return (await request('GET', '/api/development/content', DevelopmentContentSchema)).data;
      } catch (error) {
        if (
          error instanceof ApiError &&
          error.failure.kind === 'problem' &&
          error.failure.status === 404
        ) {
          return null;
        }
        throw error;
      }
    },
    async getCollection(ruleset) {
      try {
        const path = `/api/decks/collection/${encodeURIComponent(ruleset)}`;
        return (await request('GET', path, CollectionSchema)).data;
      } catch (error) {
        if (
          error instanceof ApiError &&
          error.failure.kind === 'problem' &&
          error.failure.status === 404
        ) {
          return null;
        }
        throw error;
      }
    },
    async validateDeck(body) {
      return (await request('POST', '/api/decks/validation', DeckValidationSchema, { body })).data;
    },
    async analyseDeck(body) {
      return (await request('POST', '/api/decks/analysis', DeckAnalysisSchema, { body })).data;
    },
    async duelLab(body) {
      return (await request('POST', '/api/practice/duel-lab', DuelLabResultSchema, { body })).data;
    },
    async getView(matchId, token) {
      return (await request('GET', matchPath(matchId), MatchViewSchema, { token })).data;
    },
    async sendCommand(matchId, token, command) {
      const path = `${matchPath(matchId)}/${command.action}`;
      return (await request('POST', path, MatchViewSchema, { token, body: command.body })).data;
    },
    async createArenaRun(developmentPack, idempotencyKey) {
      const { status, data } = await request(
        'POST',
        '/api/arena/runs',
        CreateArenaRunResponseSchema,
        { body: { developmentPack }, idempotencyKey },
      );
      return { status: status === 201 ? 201 : 200, response: data };
    },
    async getArenaRun(runId, token) {
      return (await request('GET', runPath(runId), ArenaViewSchema, { token })).data;
    },
    async sendArenaCommand(runId, token, command) {
      const path = `${runPath(runId)}/${command.action}`;
      return (await request('POST', path, ArenaViewSchema, { token, body: command.body })).data;
    },
    async openArenaEncounter(runId, token, encounterNumber) {
      const path = `${runPath(runId)}/encounters`;
      return (
        await request('POST', path, ArenaEncounterResponseSchema, {
          token,
          body: { encounterNumber },
        })
      ).data;
    },
  };
}
