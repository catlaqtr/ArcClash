import { ApiError } from './errors';

/**
 * What the client does about a failed request (frontend plan section 5).
 *
 * - `retry`: transient. Commands name their position, so resending the same command is a safe replay.
 * - `refetch`: the client's picture is out of date; load the current view.
 * - `finished`: the match is over; show the result.
 * - `rule-violation`: a 422 the UI should have prevented; refetch and show the server's fixed text.
 * - `lost-access`: the stored token no longer opens the match (offer to remove it from history).
 * - `fatal`: a client bug or a contract mismatch; retrying cannot help.
 */
export type FailureAction =
  'retry' | 'refetch' | 'finished' | 'rule-violation' | 'lost-access' | 'fatal';

const REFETCH_CODES = new Set(['stale-position', 'wrong-phase', 'already-submitted']);
const LOST_ACCESS_CODES = new Set([
  'participant-token-required',
  'participant-token-malformed',
  'match-not-found',
  'legacy-match',
  'arena-run-not-found',
]);

export function failureAction(error: unknown): FailureAction {
  if (!(error instanceof ApiError)) {
    return 'fatal';
  }
  const failure = error.failure;
  switch (failure.kind) {
    case 'network':
      return 'retry';
    case 'http':
      return failure.status >= 500 || failure.status === 429 ? 'retry' : 'fatal';
    case 'invalid-response':
      return 'fatal';
    case 'problem':
      if (failure.code === 'concurrent-update' || failure.status >= 500) {
        return 'retry';
      }
      if (REFETCH_CODES.has(failure.code)) {
        return 'refetch';
      }
      if (failure.code === 'match-finished' || failure.code === 'arena-finished') {
        return 'finished';
      }
      if (LOST_ACCESS_CODES.has(failure.code)) {
        return 'lost-access';
      }
      if (failure.status === 422) {
        return 'rule-violation';
      }
      return 'fatal';
  }
}
