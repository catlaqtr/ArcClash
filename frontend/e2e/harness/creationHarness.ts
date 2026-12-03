/*
 * Loaded only by e2e/creation.spec.ts through the Vite dev server (never part of the build): runs
 * the real creation code in a real browser tab, with the real storage and lock implementations.
 */
import { createApiClient } from '../../src/api/client';
import { createServices } from '../../src/app/services';
import { createMatch, CreationError, resumePendingCreation } from '../../src/session/createMatch';
import { PREFIX } from '../../src/session/storage';
import type { Harness, HarnessResult } from './types';

const locks = (navigator as { locks?: LockManager }).locks;

const services = createServices({ api: createApiClient({ timeoutMs: 30_000 }) });
const deps = { ...services.creation, backoffMs: [100, 200, 400, 800] };

function failure(error: unknown): HarnessResult {
  return { ok: false, reason: error instanceof CreationError ? error.reason : 'error' };
}

window.arcclash = {
  lockKind: locks === undefined ? 'lease' : 'web-locks',
  async create() {
    try {
      return { ok: true, matchId: (await createMatch(deps)).matchId };
    } catch (error) {
      return failure(error);
    }
  },
  async resume() {
    try {
      const result = await resumePendingCreation(deps);
      return result === null ? null : { ok: true, matchId: result.matchId };
    } catch (error) {
      return failure(error);
    }
  },
  state() {
    const keys = services.store.keys();
    const pending = services.pending.read();
    return {
      pending: pending !== null,
      pendingHasMatch: pending?.matchId !== undefined,
      confirmedMatches: keys
        .filter((key) => key.startsWith(`${PREFIX}token.`))
        .map((key) => key.slice(`${PREFIX}token.`.length))
        .sort(),
      candidateCount: keys.filter((key) => key.startsWith(`${PREFIX}candidate.`)).length,
    };
  },
  async verify(matchId) {
    const token = services.credentials.token(matchId);
    if (token === null) {
      return false;
    }
    try {
      await services.api.getView(matchId, token);
      return true;
    } catch {
      return false;
    }
  },
} satisfies Harness;
