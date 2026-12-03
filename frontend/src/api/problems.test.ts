import { describe, expect, it } from 'vitest';

import { ApiError, problemCode } from './errors';
import { failureAction } from './problems';

const problem = (status: number, code: string) =>
  new ApiError({ kind: 'problem', status, code, detail: 'Fixed text.' });

describe('failureAction', () => {
  it.each([
    [new ApiError({ kind: 'network' }), 'retry'],
    [new ApiError({ kind: 'http', status: 502 }), 'retry'],
    [new ApiError({ kind: 'http', status: 429 }), 'retry'],
    [new ApiError({ kind: 'http', status: 404 }), 'fatal'],
    [new ApiError({ kind: 'invalid-response', status: 200, paths: ['x'] }), 'fatal'],
    [problem(409, 'concurrent-update'), 'retry'],
    [problem(500, 'internal-error'), 'retry'],
    [problem(409, 'stale-position'), 'refetch'],
    [problem(409, 'wrong-phase'), 'refetch'],
    [problem(409, 'already-submitted'), 'refetch'],
    [problem(409, 'match-finished'), 'finished'],
    [problem(401, 'participant-token-required'), 'lost-access'],
    [problem(401, 'participant-token-malformed'), 'lost-access'],
    [problem(404, 'match-not-found'), 'lost-access'],
    [problem(409, 'legacy-match'), 'lost-access'],
    [problem(422, 'character-not-offered'), 'rule-violation'],
    [problem(422, 'magic-already-used'), 'rule-violation'],
    [problem(400, 'validation-failed'), 'fatal'],
    [problem(409, 'creation-replay-expired'), 'fatal'],
    [new Error('bug'), 'fatal'],
    ['not an error', 'fatal'],
  ])('%o → %s', (error, expected) => {
    expect(failureAction(error)).toBe(expected);
  });
});

describe('problemCode', () => {
  it('returns the code of a problem failure only', () => {
    expect(problemCode(problem(409, 'wrong-phase'))).toBe('wrong-phase');
    expect(problemCode(new ApiError({ kind: 'network' }))).toBeNull();
    expect(problemCode(new Error('x'))).toBeNull();
  });
});
