# ArcClash Implementation Status

**Last verified:** 2026-12-02 with `./mvnw clean verify`: 281 tests, all passing. This includes
PostgreSQL integration, migration, real-HTTP acceptance, concurrency and restart tests via
Testcontainers. Coverage: 95% of instructions, 85% of branches. Server-side randomness in tests is
seeded and the seed is logged; replay a run with `-Darcclash.test.seed=<seed>`.

This page records what the code actually does, verified by tests. Game rules live in
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` and the API contract in `docs/api.md`. Update this page
whenever a feature's status changes.

Legend: **Done** = implemented and covered by tests · **Partial** = exists with known gaps ·
**Not started**

## Playable today

A complete **PvE Quick Duel** over the REST API, from match creation to the final winner,
against a rule-based CPU (see `docs/api.md`).

## Rules engine (`backend/.../game`, framework-free; enforced by `DomainPurityTest`)

| Area | Status | Notes |
|---|---|---|
| Stats, stances, counter cycle, Duel Power formula | Done | Section 4.4 examples A–C, full stance/power matrix |
| Counter bonus, stat floor, tie-break | Done | +4 (PROVISIONAL); summed-then-floored (D3); final SPD, then alternating marker (D4) |
| Duel explanation log | Done | Ordered steps in every resolution, stored as JSONB (Phase 3 step types: engine only, storage pending D10) |
| Effect types | Done in the engine | Additive stat, direct power, stat swaps, forced/random stance changes, counter cancellation, protection; timing contract v2 (design 5.5); example D verified natively. Not yet in play: storage (D10) and rollout (D11) pending |
| Historical behaviour | Done | Golden tests: 500 seeded prototype-1 resolutions and 300 weighted-v1 decision sets from before Phase 3 are reproduced exactly |
| Draft | Done | 3 never-before-offered cards per pick; 15/5/10/6 per set; fresh draft each set |
| Magic | Done | Free choice of 2 of 8; once per set; ≤ 1 per duel; consumed on resolution even if blocked; rejected submissions consume nothing |
| Battlefield events | Done | 4 PROVISIONAL events (all-fighter and faction effects); random first event; loser chooses 1 of 2, never the previous event |
| Set and match scoring | Done | First to 3; Quick Duel 1 set; Championship 2 of 3 in the domain and orchestration |
| CPU opponent | Done | Rule-based weighted strategy (weighted-v1); only its own and public information (ADR-0003) |
| Roster / battle-order synergies, character abilities | Mechanism done | Highest tier only, full drafted roster (D2/D3); own previous fighter, reset per set (D4); typed abilities (D5). No content: synergy values await owner review; no character has an ability |
| Phase 3 content | Defined, not in play | Mirror Curse, Spell Shield, revised starter deck (D1), Chaotic Battlefield (D9) |

## Backend service, API, persistence

| Area | Status | Notes |
|---|---|---|
| Server-authoritative lifecycle | Done | DRAFTING → MAGIC_SELECTION → (EVENT_SELECTION) → AWAITING_DUEL_SUBMISSION → MATCH_COMPLETE; CPU turns run in the same transaction |
| Authoritative persistence | Done | V6 normalized tables + JSONB snapshots and resolution logs (ADR-0001); state survives restarts |
| Pinned rules and cards | Done | Ruleset and deck snapshots per match; duels resolve with the pinned counter bonus, so running matches ignore later catalog and balance changes; versioned snapshot format with committed v1 fixtures |
| Idempotent retries | Done | Position-based replays (token checked first); creation retries via `Idempotency-Key` only until the token's first use |
| Concurrency protection | Done | Per-match row lock, `@Version` (increases on every change), database constraints; one resolution and one consumption under parallel requests; token replacement and first use cannot both win |
| Viewer-specific views | Done | Structural privacy; one consistent snapshot per view; verified exactly against the database in acceptance tests |
| Errors | Done | RFC 9457 problems with typed codes; no leaked internals |
| Access control | Partial — **prototype only** | Per-match participant tokens (ADR-0002). Not production authentication |
| Championship over the API | Not started | Rejected with `unsupported-match-mode`; multi-set orchestration is implemented and tested internally |
| Accounts / authentication / match ownership | Not started | Required before any public deployment |
| Frontend | Not started | |
| CI | Done | GitHub Actions runs `./mvnw verify` |
| Deployment | Not started | |

## Known limitations and security notes

1. **The prototype access control is not production authentication.**
   - Whoever holds a participant token controls that seat.
   - Tokens have no expiry or revocation.
   - There are no accounts and no rate limiting.
   - **Do not deploy publicly before Milestone 7 (accounts, authentication, match ownership).**
2. **Retry window.** A creation retry re-issues the token only while the current token has never
   been used, within 10 minutes and before the first pick. After that a lost token means the match
   cannot be resumed. Until first use, the `Idempotency-Key` is as powerful as the token: clients
   must generate it with at least 128 bits of cryptographically secure randomness (the server can
   only reject obviously non-random keys).
3. **Legacy matches.** Matches created before V6 are classified `LEGACY` and cannot be resumed
   (`docs/upgrades/V6-legacy-matches.md`). Optional manual cleanup scripts are provided.
4. **Local databases from before V5** may need the manual V5 recovery
   (`docs/upgrades/V5-draft-uniqueness.md`).
5. **No timeouts or forfeits.** Abandoned matches stay open indefinitely (timeouts are a PvP-phase
   decision).
6. **Provisional balance.** The CPU heuristics, event, magic and synergy values are untuned; the
   catalog is Ninja-heavy (D8). Nothing has been balance-simulated yet.

## Progress against the design roadmap (section 16)

| Milestone | Status |
|---|---|
| M0 Preparation | Done |
| M1 Pure Duel Engine | Done |
| M2 Set and draft mechanics | Done |
| M3 Computer opponent and playable PvE | Done (Quick Duel over the API) |
| M4 Effect system | Engine done (all effect types, synergies, abilities); storage and rollout pending D10/D11 |
| M5 REST + PostgreSQL | Done for PvE Quick Duel (with prototype access control) |
| M6 React UI | Not started |
| M7 Accounts, authentication, match ownership | Not started — **required before any public deployment** |
| M8 Decks, Championship, public PvE deployment | Not started |
| M9–M10 PvP, social and competitive | Not started |

## Planned sequence

1. ~~Rules-correct core~~ (done 2026-11-28).
2. ~~Playable PvE Quick Duel via REST~~ (done 2026-11-28).
3. Effect system expansion: engine, synergies, abilities and content definitions done (2026-12-02);
   storage format (D10), rollout (D11) and synergy values awaiting owner decisions.
4. React + TypeScript frontend with log-driven animations.
5. Accounts, authentication and match ownership, replacing prototype tokens. **This comes before
   any public deployment.**
6. Championship API, saved decks, first public PvE deployment.
7. PvP.
8. Matchmaking, ranking, social features, scale testing.
