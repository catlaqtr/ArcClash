# ArcClash Implementation Status

**Last verified:** 2026-11-28 by running `./mvnw verify`: 145 tests, all passing, including
PostgreSQL integration and migration tests via Testcontainers.

This page records what the code actually does, verified by tests. Game rules live in
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md`; this page only tracks progress against them. Update it
whenever a feature's status changes.

Legend: **Done** = implemented and covered by tests · **Partial** = exists with known gaps ·
**Not started**

## Rules engine (`backend/.../game`, framework-free)

| Area | Status | Notes |
|---|---|---|
| Stats, stances, counter cycle | Done | 3×3 counter matrix tested |
| Duel Power formula | Done | `DuelEngine`; section 4.4 examples A–C, full stance/power matrix, double counting |
| Counter bonus | Done | `DuelRules.PROTOTYPE` = +4 (PROVISIONAL) |
| Stat floor at 0 | Done | Additive modifiers summed per stat, then floored once (decision D3) |
| Tie-break | Done | Final SPD, then the priority marker. Random holder at set start, passes after every duel (D4) |
| Duel explanation log | Done | Ordered `DuelStep` list in every `DuelResolution` |
| Effect ordering | Done | Source order: roster synergy → battle-order synergy → event → ability → magic; stable within a type |
| Effect types | Partial | Stat modifier and direct power modifier only. Swap, stance change, counter cancel and protection not started; example D's swap therefore not testable yet |
| Set and match scoring | Done | First to 3 duel wins; Quick Duel = 1 set; Championship = first to 2 sets |
| Fighter consumption | Done | Both fighters consumed regardless of result |
| Character draft | Done | 3 never-before-offered cards per pick; 15/5/10/6 property; fresh draft each set |
| Magic selection | Done | Free choice of 2 from 8; once per set; ≤ 1 per duel; fresh selection each set |
| Magic effects | Done | Typed effect data on each card (PROVISIONAL values; see `docs/card-catalog.md`) |
| Battlefield event flow | Partial | Random first event and loser-chooses-one-of-two exist in the domain; events have no effects and are not connected to duels |
| Roster / battle-order synergies | Not started | |
| Character abilities | Not started | |
| Randomness | Done | Injected `RandomSource`: `SecureRandomSource` in production, `SeededRandomSource` in tests |
| PvE opponent | Partial | `CpuDraftService` always takes option 1 and is not called anywhere; no CPU magic or duel choices |

## Backend service, API, persistence

| Area | Status | Notes |
|---|---|---|
| Match create / read | Done | `POST /api/matches`, `GET /api/matches/{id}` |
| Draft over HTTP | Done | Persisted offers (re-requests never re-roll) and picks; set number bounded by mode |
| Magic selection, events, duels over HTTP | Not started | Domain exists; no persistence or endpoints |
| Server-driven match state machine | Not started | `start-playing` / `finish` are client-driven placeholders |
| Persistence | Partial | Flyway V1–V5: `matches`, `match_draft_offers`, `match_draft_picks`. Set-scoped uniqueness enforced by the database |
| Error responses | Done | `{"error": ...}`; 400/404/409/500; no library or internal messages leaked |
| Concurrency | Partial | Duplicate concurrent draft writes are rejected by constraints and return 409. No optimistic locking (`@Version`) or idempotency keys yet |
| Authentication / authorization | Not started | |
| Frontend | Not started | |
| CI | Done | GitHub Actions `backend-ci.yml` runs `./mvnw verify` |
| Deployment | Not started | |

## Known limitations and security notes

These are known issues. They are acceptable only because nothing is deployed:

1. **Private draft state is not protected.** The client sends `playerSide`, so any caller can
   request the CPU's (PLAYER_TWO) private offers or pick for it. To be fixed in the PvE API phase:
   the server assigns seats, and requests never carry a side.
2. **The match lifecycle is client-driven.** `start-playing` and `finish` can be called at any time
   (e.g. finishing with no duels played). To be replaced by server-driven transitions.
3. **No authentication.** Any caller can act on any match.
4. **Error-message filtering is a heuristic.** `ApiExceptionHandler` returns `IllegalArgument`
   and `IllegalState` messages only when ArcClash code threw them. Typed API errors (RFC 9457 problem
   details) should replace this in the PvE API phase.
5. **Retries are not idempotent.** A concurrent duplicate request gets a 409 instead of the
   original result.
6. **Local databases created before V5** may hold repeated draft offers that make V5 fail. The
   failure is rolled back. A manual, opt-in recovery is in
   [docs/upgrades/V5-draft-uniqueness.md](upgrades/V5-draft-uniqueness.md) and is verified by
   `V5DraftUniquenessMigrationTest`.

## Progress against the design roadmap (section 16)

| Milestone | Status |
|---|---|
| M0 Preparation | Done (repo, README, CI, conventions) |
| M1 Pure Duel Engine | Done |
| M2 Set and draft mechanics | Done in the domain; draft also persisted |
| M3 Computer opponent and playable PvE | Not started (event flow exists in the domain only) |
| M4 Effect system | Partial (additive stat and direct power effects; magic) |
| M5 REST + PostgreSQL | Partial (drafting only) |
| M6–M9 | Not started |

## Planned sequence

The design allows milestone order to adapt. Agreed order from the 2026-11-28 audit:

1. ~~Rules-correct core~~ — done (2026-11-28).
2. **Playable PvE Quick Duel via REST.**
   - Persisted sets, magic selections, event offers, duels and results.
   - Server-driven state machine.
   - Server-assigned seats with viewer-specific views; `playerSide` removed from requests.
   - A CPU that drafts, selects magic and plays using only legal, non-hidden information.
   - Optimistic locking and idempotent commands; typed error responses.
   - Minimal event effects.
3. Effect system expansion: synergies, swap, stance change, counter cancel, protection.
4. React + TypeScript frontend with log-driven animations.
5. Championship API, saved decks, first public PvE deployment.
6. Accounts and authentication.
7. PvP.
8. Matchmaking, ranking, social features, scale testing.

Decisions needed before phase 2:
- the persistence model for full match state;
- event content, and whether the current event can be offered again;
- whether magic is consumed when blocked;
- the CPU strategy.
