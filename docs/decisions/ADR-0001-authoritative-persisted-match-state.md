# ADR-0001: PostgreSQL is the authoritative match state

- **Status:** Accepted (owner decision 2026-11-28; implemented in Phase 2)
- **Context:** Phase 1 had two disconnected match models: the in-memory domain objects, and
  partial draft tables driven by client requests. A playable, restart-safe PvE match needs one
  authoritative model that is protected against retries and races, and that keeps the rules engine
  framework-independent.

## Decision

1. **Normalized tables** hold all match state: `matches`, `match_participants`, `match_sets`,
   `match_draft_offers`, `match_draft_picks`, `match_magic_selections`, `match_event_offers`,
   `match_duels` and `match_duel_submissions` (migration V6).
2. **JSONB** holds only immutable documents:
   - the ruleset snapshot pinned on the match (counter bonus and event pool);
   - the deck snapshot pinned on each participant (21 characters and 8 magic cards);
   - the duel resolution written once (final numbers and the ordered explanation steps).

   Running matches therefore never change when catalog or balance values change. Each document
   carries a `formatVersion`. The codec reads every supported version: additive fields are
   tolerated, semantic changes need a new version, and unknown newer versions are rejected. It uses
   its own JSON mapper, independent of the HTTP configuration. Committed fixtures of format 1 must
   keep decoding (`GameSnapshotCodecTest`). Phase 3 added format version 2 and versioned rulesets
   (ADR-0004).
3. **Each command:**
   1. Authorizes the participant in its own short transaction (which records the token's first
      use, ADR-0002).
   2. Then, in one transaction: `SELECT … FOR UPDATE` the match row (5 s lock timeout).
   3. Load the match's rows.
   4. Rebuild the transient domain objects (`restore(...)` factories).
   5. Apply the rules through the existing domain code (`DraftSystem`, `MagicSelection`,
      `EventRules`, `MatchDuelCoordinator`).
   6. Write the new rows.
   7. Commit.

   No match state is kept in memory between requests, so any instance can serve any request and a
   restart loses nothing. Every change moves the match's `updated_at` strictly forward, so its
   `@Version` (the view `version`) increases on every change even if the clock has not advanced.
   **Views** are read in one read-only `REPEATABLE READ` transaction, so all of a view's queries
   see the same snapshot. Under the default `READ COMMITTED` a view could mix the states before
   and after a concurrent command; a regression test reproduced that.
4. **Natural idempotency.** Every command names the slot it fills (set plus pick number or duel
   number).
   - Same content already stored: a replay that returns the current view and changes nothing.
   - Different content: 409 `already-submitted`.
   - Not the current slot: 409 `stale-position`.

   Because of the row lock, identical concurrent requests all succeed with one effect.
5. **Defence in depth.** `@Version` on the match. Database constraints reject:
   - a second submission per side per duel;
   - a fighter or magic card used twice in a set;
   - a submitted fighter the player did not draft in that set, or magic the player did not
     select;
   - more than two magic selections per player and set;
   - a duel whose event was not offered;
   - partially resolved duels;
   - repeated draft or event offers;
   - a set winner that does not match the score.
6. **Server-driven turns.** The CPU and all transient steps (resolution, scoring, set or match
   completion, event offers) run inside the transaction of the human command that makes them due.
   All random outcomes are stored before they are shown.

## Consequences

- Correct under retries, concurrent requests and multiple instances, with no extra infrastructure
  (no cache, queue or distributed lock).
- Each command performs a handful of small indexed reads per match. This is fine for a turn-based
  game; measure before optimising.
- Domain objects are rebuilt per command; the domain stays free of persistence concerns, as
  enforced by `DomainPurityTest`.
- Matches created before V6 cannot be mapped onto this model. They are classified `LEGACY`, kept,
  and never resumed (`docs/upgrades/V6-legacy-matches.md`).
