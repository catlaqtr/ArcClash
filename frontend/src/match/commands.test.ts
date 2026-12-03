import { describe, expect, it, vi } from 'vitest';

import type { ApiClient, MatchCommand } from '../api/client';
import { ApiError } from '../api/errors';
import type { MatchView } from '../api/schemas';
import { MATCH_ID, view } from '../test/views';
import { CommandInFlightError, createCommandRunner } from './commands';

const PICK: MatchCommand = {
  action: 'draft-picks',
  body: { setNumber: 1, pickNumber: 1, characterId: 'ninja_a' },
};
const OTHER_PICK: MatchCommand = {
  action: 'draft-picks',
  body: { setNumber: 1, pickNumber: 1, characterId: 'mage_c' },
};

const problem = (status: number, code: string, detail = 'Fixed text.') =>
  new ApiError({ kind: 'problem', status, code, detail });

function fakeApi(overrides: Partial<ApiClient> = {}) {
  return {
    getContent: vi.fn<ApiClient['getContent']>(),
    createMatch: vi.fn<ApiClient['createMatch']>(),
    getView: vi.fn<ApiClient['getView']>(() => Promise.resolve(view({ version: 10 }))),
    sendCommand: vi.fn<ApiClient['sendCommand']>(() => Promise.resolve(view({ version: 4 }))),
    ...overrides,
  };
}

function runner(api: ReturnType<typeof fakeApi>, token: string | null = 'tok') {
  const views: MatchView[] = [];
  const commands = createCommandRunner({
    api,
    token: () => token,
    onView: (v) => views.push(v),
    sleep: () => Promise.resolve(),
    backoffMs: [1, 1, 1],
  });
  return { commands, views };
}

describe('createCommandRunner', () => {
  it('applies a command and hands the server view on', async () => {
    const api = fakeApi();
    const { commands, views } = runner(api);

    const outcome = await commands.run(MATCH_ID, PICK);

    expect(outcome).toEqual({ kind: 'applied', view: view({ version: 4 }) });
    expect(views.map((v) => v.version)).toEqual([4]);
    expect(api.sendCommand).toHaveBeenCalledWith(MATCH_ID, 'tok', PICK);
  });

  it('shares one request between identical commands and refuses a different one while busy', async () => {
    let finish!: (v: MatchView) => void;
    const api = fakeApi({
      sendCommand: vi.fn<ApiClient['sendCommand']>(
        () => new Promise((resolve) => (finish = resolve)),
      ),
    });
    const { commands } = runner(api);

    const first = commands.run(MATCH_ID, PICK);
    const duplicate = commands.run(MATCH_ID, { ...PICK, body: { ...PICK.body } });
    expect(commands.isBusy(MATCH_ID)).toBe(true);
    await expect(commands.run(MATCH_ID, OTHER_PICK)).rejects.toBeInstanceOf(CommandInFlightError);

    finish(view({ version: 4 }));
    expect(await duplicate).toBe(await first);
    expect(api.sendCommand).toHaveBeenCalledTimes(1);
    expect(commands.isBusy(MATCH_ID)).toBe(false);
  });

  it('resends the identical command after transient failures', async () => {
    const sendCommand = vi
      .fn<ApiClient['sendCommand']>()
      .mockRejectedValueOnce(new ApiError({ kind: 'network' }))
      .mockRejectedValueOnce(problem(409, 'concurrent-update'))
      .mockRejectedValueOnce(new ApiError({ kind: 'http', status: 503 }))
      .mockResolvedValue(view({ version: 4 }));
    const { commands } = runner(fakeApi({ sendCommand }));

    expect((await commands.run(MATCH_ID, PICK)).kind).toBe('applied');
    expect(sendCommand).toHaveBeenCalledTimes(4);
    for (const call of sendCommand.mock.calls) {
      expect(call).toEqual([MATCH_ID, 'tok', PICK]);
    }
  });

  it('gives up after the backoff is exhausted and frees the match', async () => {
    const sendCommand = vi.fn<ApiClient['sendCommand']>(() =>
      Promise.reject(new ApiError({ kind: 'network' })),
    );
    const { commands } = runner(fakeApi({ sendCommand }));

    await expect(commands.run(MATCH_ID, PICK)).rejects.toBeInstanceOf(ApiError);
    expect(sendCommand).toHaveBeenCalledTimes(4);
    expect(commands.isBusy(MATCH_ID)).toBe(false);
  });

  it.each([
    ['stale-position', 'refetched'],
    ['wrong-phase', 'refetched'],
    ['already-submitted', 'refetched'],
    ['match-finished', 'finished'],
  ])('reloads the view on %s', async (code, kind) => {
    const api = fakeApi({ sendCommand: vi.fn(() => Promise.reject(problem(409, code))) });
    const { commands, views } = runner(api);

    const outcome = await commands.run(MATCH_ID, PICK);

    expect(outcome).toEqual({ kind, view: view({ version: 10 }) });
    expect(views.map((v) => v.version)).toEqual([10]);
  });

  it('reports a rule violation with the server text and the current view', async () => {
    const api = fakeApi({
      sendCommand: vi.fn(() =>
        Promise.reject(problem(422, 'character-not-offered', 'Not offered.')),
      ),
    });
    const outcome = await runner(api).commands.run(MATCH_ID, PICK);
    expect(outcome).toEqual({
      kind: 'rule-violation',
      detail: 'Not offered.',
      view: view({ version: 10 }),
    });
  });

  it('reports lost access when the token is missing or no longer accepted', async () => {
    const api = fakeApi({
      sendCommand: vi.fn(() => Promise.reject(problem(404, 'match-not-found'))),
    });
    expect(await runner(api).commands.run(MATCH_ID, PICK)).toEqual({ kind: 'lost-access' });

    const noToken = fakeApi();
    expect(await runner(noToken, null).commands.run(MATCH_ID, PICK)).toEqual({
      kind: 'lost-access',
    });
    expect(noToken.sendCommand).not.toHaveBeenCalled();
  });

  it('surfaces client bugs instead of retrying', async () => {
    const sendCommand = vi.fn(() => Promise.reject(problem(400, 'validation-failed')));
    await expect(
      runner(fakeApi({ sendCommand })).commands.run(MATCH_ID, PICK),
    ).rejects.toBeInstanceOf(ApiError);
    expect(sendCommand).toHaveBeenCalledTimes(1);
  });
});
