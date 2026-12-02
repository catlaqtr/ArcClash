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
  - **The key is a sensitive credential until the participant token is first used.** Until then,
    presenting it obtains a new token for the match. Clients must:
    - generate it with a cryptographically secure random generator, with **at least 128 bits of
      entropy** (for example 24 random bytes as 32 base64url characters; one version-4 UUID, with
      122 random bits, is not enough);
    - send it only in the `Idempotency-Key` header, never in a URL;
    - never log it.

    The server stores only its SHA-256 hash and never logs it or puts it in a URL, response or
    error. Tests assert it is absent from the logs.
  - The server rejects keys with fewer than 8 distinct characters (`"0000…"`, the nil UUID,
    repeating patterns) with 400 `idempotency-key-malformed`. This only catches obvious mistakes.
    **Character diversity does not establish entropy**, and the server cannot verify randomness;
    the 128-bit requirement is the client's responsibility.
  - A retry with the same key and body returns the same match with a **newly issued token**. The
    previous token stops working. This is allowed only while **the previous token has never been
    used**, within 10 minutes and before the first draft pick.
  - **First use ends the retry window for good.** The first request a token authorizes is
    recorded (`match_participants.access_token_used_at`) in its own transaction before the request
    does anything else. This happens for every endpoint, including reads, and also when the request
    is then rejected. From then on a retry gets 409 `creation-replay-expired` and the token is
    never replaced. A leaked key, or another client that happens to send the same key, therefore
    cannot take over a match whose owner has already acted on it.
  - **Races are decided by the database.** Recording the first use and replacing the token are
    both conditional updates of the same row. PostgreSQL re-checks each condition after the other
    commits, so exactly one wins: either the retry gets 409 and the token keeps working, or the old
    token gets 404 and only the retry's token works. Concurrent retries are serialized on the match
    row; after they complete, exactly one issued token (the last one) is valid. A client that
    receives 404 for a token from a retry response may retry with the same key again, until its
    first successful request.
  - Later retries fail with 409 `creation-replay-expired`; another body with the same key gets
    422 `idempotency-key-reused`.
  - Without the header, every request creates a new match.
  - The plain token is never stored, so it can never be re-sent; a replay always issues a new one.
- **No stale authorization.** A token that has authorized a request can never be replaced, so the
  authorization checked before a command still holds when the command acquires the match lock.

## Limitations (acceptable only for local and prototype use)

- No accounts, expiry, rotation after first use, revocation or rate limiting.
- A lost token means the match cannot be resumed once it has been used, or after the 10-minute
  window.
- Whoever holds a token is the participant; TLS is required anywhere outside localhost.
- Until its token is first used, the creation `Idempotency-Key` is as powerful as the token: whoever
  presents it can obtain a new token and lock the creator out of a match it has not started.

## Consequences

Unauthorized clients cannot read or control another participant, and the API contract (bearer
header, viewer-specific views) stays compatible with a later account-based scheme. Only the source
of the credential changes.
