# ADR-0002: Temporary per-match participant tokens

- **Status:** Accepted as a **temporary prototype mechanism** (owner decision 2026-11-28). It must
  be replaced by real authentication and match ownership (design Milestone 7) **before any public
  deployment**.
- **Context:** Phase 1 let clients name the player side they acted for, so anyone could read the
  CPU's private draft and act for it. There are no user accounts yet.

## Decision

- **Server-assigned seats.** In PvE the human is `PLAYER_ONE` and the CPU is `PLAYER_TWO`. No
  request field names a side.
- **The token:**
  - generated at match creation from 32 bytes of `SecureRandom`, base64url-encoded (43 characters,
    256 bits);
  - returned **once** in the creation response, which carries `Cache-Control: no-store`;
  - stored only as its SHA-256 hash (`match_participants.access_token_hash`, unique).
- **Transport.** Only in `Authorization: Bearer <token>`, never in URLs. The Spring application
  never logs request headers, and tests assert that tokens are absent from the logs and from
  unrelated responses.
- **Checked on every match-specific request, before any other work** (including idempotent
  replays):
  - missing header: 401 `participant-token-required`;
  - malformed header: 401 `participant-token-malformed`;
  - a token that is not a participant of this match: 404 `match-not-found`, so the existence of
    other matches can't be probed.
- **The CPU has no token**, so nothing can act for it.
- **Retrying match creation.** A client that may retry sends an `Idempotency-Key` header: a
  client-generated secret of 32–128 URL-safe characters, stored only as a hash.
  - A retry with the same key and body **within 10 minutes and before the first draft pick**
    returns the same match with a **newly issued token**. Tokens issued by earlier attempts stop
    working, and concurrent attempts leave exactly one valid token.
  - Later retries fail with 409 `creation-replay-expired`; another body with the same key gets
    422 `idempotency-key-reused`.
  - Without the header, every request creates a new match.
  - The plain token is never stored, so it can never be re-sent; a replay always issues a new one.

## Limitations (acceptable only for local and prototype use)

- No accounts, expiry, rotation after the first pick, revocation or rate limiting.
- A lost token means the match cannot be resumed.
- Whoever holds a token is the participant; TLS is required anywhere outside localhost.
- The creation `Idempotency-Key` is itself a short-lived secret within its 10-minute window.

## Consequences

Unauthorized clients cannot read or control another participant, and the API contract (bearer
header, viewer-specific views) stays compatible with a later account-based scheme. Only the source
of the credential changes.
