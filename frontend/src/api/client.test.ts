import { http, HttpResponse } from 'msw';
import { describe, expect, it, vi } from 'vitest';

import { server } from '../test/server';
import { MATCH_ID, view } from '../test/views';
import { createApiClient, isMatchId } from './client';
import { ApiError } from './errors';

const TOKEN = 'secret-token-value-0123456789abcdef';
const KEY = 'AbCdEfGhIjKlMnOpQrStUvWxYz012345';

function failureOf(promise: Promise<unknown>) {
  return promise.then(
    () => {
      throw new Error('expected a failure');
    },
    (error: unknown) => {
      expect(error).toBeInstanceOf(ApiError);
      return error as ApiError;
    },
  );
}

describe('createApiClient', () => {
  it('sends the token only as a Bearer header and asks for no caching or credentials', async () => {
    const fetchSpy = vi.fn<typeof fetch>(() => Promise.resolve(HttpResponse.json(view())));
    const api = createApiClient({ baseUrl: 'http://localhost', fetch: fetchSpy });

    await api.getView(MATCH_ID, TOKEN);

    const [url, init] = fetchSpy.mock.calls[0] ?? [];
    expect(url).toBe(`http://localhost/api/matches/${MATCH_ID}`);
    const headers = new Headers(init?.headers);
    expect(headers.get('Authorization')).toBe(`Bearer ${TOKEN}`);
    expect(init).toMatchObject({
      cache: 'no-store',
      credentials: 'omit',
      referrerPolicy: 'no-referrer',
    });
  });

  it('sends the creation key only in its header and reports 201 and 200 apart', async () => {
    const seen: (string | null)[] = [];
    let status = 201;
    server.use(
      http.post('*/api/matches', ({ request }) => {
        seen.push(request.headers.get('Idempotency-Key'));
        expect(request.url).not.toContain(KEY);
        return HttpResponse.json(
          { matchId: MATCH_ID, participantToken: TOKEN, tokenType: 'Bearer', match: view() },
          { status },
        );
      }),
    );
    const api = createApiClient({ baseUrl: 'http://localhost' });

    expect((await api.createMatch({ mode: 'QUICK_DUEL' }, KEY)).status).toBe(201);
    status = 200;
    expect((await api.createMatch({ mode: 'QUICK_DUEL' }, KEY)).status).toBe(200);
    expect(seen).toEqual([KEY, KEY]);
  });

  it('posts commands as JSON to the command path', async () => {
    let body: unknown;
    server.use(
      http.post('*/api/matches/:id/draft-picks', async ({ request }) => {
        expect(request.headers.get('Content-Type')).toBe('application/json');
        body = await request.json();
        return HttpResponse.json(view({ version: 4 }));
      }),
    );
    const api = createApiClient({ baseUrl: 'http://localhost' });

    const result = await api.sendCommand(MATCH_ID, TOKEN, {
      action: 'draft-picks',
      body: { setNumber: 1, pickNumber: 1, characterId: 'ninja_a' },
    });

    expect(result.version).toBe(4);
    expect(body).toEqual({ setNumber: 1, pickNumber: 1, characterId: 'ninja_a' });
  });

  it('turns a problem response into a typed failure with the server code and fixed text', async () => {
    server.use(
      http.get('*/api/matches/:id', () =>
        HttpResponse.json(
          {
            status: 409,
            code: 'stale-position',
            title: 'Stale position',
            detail: 'Reload the match.',
          },
          { status: 409, headers: { 'Content-Type': 'application/problem+json' } },
        ),
      ),
    );
    const api = createApiClient({ baseUrl: 'http://localhost' });

    const error = await failureOf(api.getView(MATCH_ID, TOKEN));

    expect(error.failure).toEqual({
      kind: 'problem',
      status: 409,
      code: 'stale-position',
      detail: 'Reload the match.',
    });
    expect(error.message).toBe('Reload the match.');
  });

  it('reports an error status without a problem body as an http failure (e.g. a proxy error)', async () => {
    server.use(
      http.get(
        '*/api/matches/:id',
        () => new HttpResponse('<html>Bad gateway</html>', { status: 502 }),
      ),
    );
    const error = await failureOf(
      createApiClient({ baseUrl: 'http://localhost' }).getView(MATCH_ID, TOKEN),
    );
    expect(error.failure).toEqual({ kind: 'http', status: 502 });
    expect(error.message).not.toContain('html');
  });

  it('reports a lost response as a network failure without request details', async () => {
    server.use(http.get('*/api/matches/:id', () => HttpResponse.error()));
    const error = await failureOf(
      createApiClient({ baseUrl: 'http://localhost' }).getView(MATCH_ID, TOKEN),
    );
    expect(error.failure).toEqual({ kind: 'network' });
    expect(JSON.stringify(error.failure) + error.message).not.toContain(TOKEN);
  });

  it('rejects a response that breaks the contract, naming only the field paths', async () => {
    server.use(
      http.get('*/api/matches/:id', () =>
        HttpResponse.json({ ...view(), version: -1, secret: TOKEN }),
      ),
    );
    const error = await failureOf(
      createApiClient({ baseUrl: 'http://localhost' }).getView(MATCH_ID, TOKEN),
    );
    expect(error.failure).toEqual({ kind: 'invalid-response', status: 200, paths: ['version'] });
    expect(error.message).not.toContain(TOKEN);
  });

  it('never puts a malformed match id into a URL', async () => {
    const fetchSpy = vi.fn<typeof fetch>();
    const api = createApiClient({ fetch: fetchSpy });

    const error = await failureOf(api.getView('../admin?x=1', TOKEN));

    expect(fetchSpy).not.toHaveBeenCalled();
    expect(error.failure).toMatchObject({ kind: 'problem', code: 'match-not-found' });
  });

  it('recognizes match ids', () => {
    expect(isMatchId(MATCH_ID)).toBe(true);
    expect(isMatchId(MATCH_ID.toUpperCase())).toBe(true);
    expect(isMatchId(`${MATCH_ID}/x`)).toBe(false);
    expect(isMatchId('')).toBe(false);
  });
});
