import { http, HttpResponse } from 'msw';

import type { MatchView } from '../api/schemas';
import { isAcceptableKey } from '../session/idempotency';
import { view } from './views';

interface FakeMatch {
  id: string;
  key: string | null;
  body: string;
  token: string;
  used: boolean;
  createdAt: number;
  view: MatchView;
}

type Fault = 'lose-response' | 'unavailable';

const REPLAY_WINDOW_MS = 10 * 60 * 1000;

function problem(status: number, code: string, detail: string) {
  return HttpResponse.json(
    { type: `urn:arcclash:problem:${code}`, title: code, status, detail, code },
    { status, headers: { 'Content-Type': 'application/problem+json' } },
  );
}

/**
 * An in-memory stand-in for the backend's creation and access rules (docs/api.md):
 * - a retry with the same Idempotency-Key and body before the token's first use returns the same
 *   match with a new token and invalidates the earlier one;
 * - the first request with a token ends replays for good (409 creation-replay-expired);
 * - an unknown or superseded token gets 404 match-not-found.
 * Faults can be queued per route: `lose-response` processes the request and then drops the
 * response, `unavailable` answers 503 without processing.
 */
export class FakeBackend {
  readonly matches = new Map<string, FakeMatch>();
  readonly creationRequests: { key: string | null; body: string }[] = [];
  readonly authorizations: string[] = [];
  readonly urls: string[] = [];
  readonly faults: Record<'create' | 'view' | 'command', Fault[]> = {
    create: [],
    view: [],
    command: [],
  };
  now = 0;
  private sequence = 0;

  private nextId(): string {
    this.sequence++;
    return `00000000-0000-4000-8000-${this.sequence.toString(16).padStart(12, '0')}`;
  }

  private newToken(): string {
    this.sequence++;
    return `token-${this.sequence}-${'x'.repeat(30)}`;
  }

  match(id: string): FakeMatch {
    const match = this.matches.get(id);
    if (match === undefined) {
      throw new Error(`no fake match ${id}`);
    }
    return match;
  }

  private authorize(request: Request, id: string): FakeMatch | Response {
    const authorization = request.headers.get('Authorization');
    if (authorization === null) {
      return problem(401, 'participant-token-required', 'A participant token is required.');
    }
    this.authorizations.push(authorization);
    const match = this.matches.get(id);
    if (match === undefined || authorization !== `Bearer ${match.token}`) {
      return problem(404, 'match-not-found', 'Match not found.');
    }
    match.used = true;
    return match;
  }

  handlers() {
    return [
      http.post('*/api/matches', async ({ request }) => {
        this.urls.push(request.url);
        const fault = this.faults.create.shift();
        if (fault === 'unavailable') {
          return problem(503, 'http-503', 'Unavailable.');
        }
        const key = request.headers.get('Idempotency-Key');
        const body = await request.text();
        this.creationRequests.push({ key, body });
        if (key !== null && !isAcceptableKey(key)) {
          return problem(400, 'idempotency-key-malformed', 'Malformed key.');
        }
        let match =
          key === null ? undefined : [...this.matches.values()].find((m) => m.key === key);
        let status = 201;
        if (match !== undefined) {
          if (match.body !== body) {
            return problem(422, 'idempotency-key-reused', 'Key reused with another body.');
          }
          if (match.used || this.now - match.createdAt > REPLAY_WINDOW_MS) {
            return problem(409, 'creation-replay-expired', 'Replay expired.');
          }
          match.token = this.newToken();
          status = 200;
        } else {
          const id = this.nextId();
          match = {
            id,
            key,
            body,
            token: this.newToken(),
            used: false,
            createdAt: this.now,
            view: view({ matchId: id, version: 1 }),
          };
          this.matches.set(id, match);
        }
        if (fault === 'lose-response') {
          return HttpResponse.error();
        }
        return HttpResponse.json(
          {
            matchId: match.id,
            participantToken: match.token,
            tokenType: 'Bearer',
            match: match.view,
          },
          { status },
        );
      }),
      http.get('*/api/matches/:id', ({ request, params }) => {
        this.urls.push(request.url);
        const fault = this.faults.view.shift();
        if (fault === 'unavailable') {
          return problem(503, 'http-503', 'Unavailable.');
        }
        const match = this.authorize(request, String(params['id']));
        if (match instanceof Response) {
          return match;
        }
        return fault === 'lose-response' ? HttpResponse.error() : HttpResponse.json(match.view);
      }),
      http.post('*/api/matches/:id/:action', ({ request, params }) => {
        this.urls.push(request.url);
        const fault = this.faults.command.shift();
        if (fault === 'unavailable') {
          return problem(503, 'http-503', 'Unavailable.');
        }
        const match = this.authorize(request, String(params['id']));
        if (match instanceof Response) {
          return match;
        }
        match.view = { ...match.view, version: match.view.version + 1 };
        return fault === 'lose-response' ? HttpResponse.error() : HttpResponse.json(match.view);
      }),
    ];
  }
}
