/**
 * Every way an API call can fail. Messages are fixed texts or the server's own fixed `detail`
 * (docs/api.md guarantees it never echoes input or secrets); a failure never carries a token, an
 * idempotency key, request headers or a raw response body.
 */
export type ApiFailure =
  /** No response: offline, DNS, connection reset, timeout or a lost response. */
  | { readonly kind: 'network' }
  /** An RFC 9457 problem from the server. */
  | {
      readonly kind: 'problem';
      readonly status: number;
      readonly code: string;
      readonly detail: string;
    }
  /** An error status without a problem body (for example a proxy error while the backend is down). */
  | { readonly kind: 'http'; readonly status: number }
  /** A response that does not match the API contract. Only the paths of the mismatching fields. */
  | {
      readonly kind: 'invalid-response';
      readonly status: number;
      readonly paths: readonly string[];
    };

export class ApiError extends Error {
  readonly failure: ApiFailure;

  constructor(failure: ApiFailure) {
    super(describeFailure(failure));
    this.name = 'ApiError';
    this.failure = failure;
  }
}

export function describeFailure(failure: ApiFailure): string {
  switch (failure.kind) {
    case 'network':
      return 'The server could not be reached.';
    case 'problem':
      return failure.detail;
    case 'http':
      return `The server answered with status ${failure.status}.`;
    case 'invalid-response':
      return 'The server sent a response this client does not understand.';
  }
}

export function problemCode(error: unknown): string | null {
  return error instanceof ApiError && error.failure.kind === 'problem' ? error.failure.code : null;
}
