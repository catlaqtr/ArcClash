# ADR-0011: Draft Arena runs (E9)

- **Status:** Proposed with E9 (implemented 2026-12-13 on `feature/e9-draft-arena`), pending the owner's review. Implements specification 13.4 (Q-16, approved). Nothing changes for Quick Duel, Championship, `prototype-1`, `prototype-2`, the `cpu2` strategies or the CPU decks.
- **Context:** A Draft Arena run drafts one temporary deck (21 characters, then 8 magic, one of three offers each) and plays it in Quick Duel encounters against CPU opponents of rising difficulty until 7 wins or 3 losses. A run lives across many requests and matches, must survive reloads, reconnects and restarts, and its random draws (offers and opponents) must never be redrawn. The match flow, the CPU and the match views were finished and approved milestones (E4, E7, E8) that the arena must not change.

## Decision

1. **A run is its own aggregate, matches stay matches.**
   - New tables (V10, additive): `arena_runs`, `arena_offers`, `arena_picks` and `arena_encounters`. A run pins its ruleset like a contract-v3 match (`ruleset_version`, `ruleset_hash` → `ruleset_documents`, verified on every load).
   - Each encounter is an ordinary development **Quick Duel** match. The run's completed deck is the player's custom deck snapshot, and the drawn CPU strategy and CPU deck are the CPU's choice, both flagged randomized. The match gets `arena_run_id` and `arena_encounter_number`; nothing else about it differs.
   - The match flow, `CpuTurns`, the CPU views and the `cpu2` strategies are unchanged. The CPU gets exactly what a Quick Duel CPU gets, with no knowledge of the run.
2. **Pure rules in `game.v3.arena`.** `ArenaRules` holds the sizes and limits, the difficulty table (PROVISIONAL, spec 13.4), offer eligibility and drawing, the opponent draw and the record arithmetic. It has no Spring or JPA, and all randomness goes through `RandomSource`.
3. **Every random draw is stored when it is made, never recomputed.**
   - The next offer is drawn in the transaction of the pick that makes it due, and stored as three rows.
   - The opponent (a CPU deck not used in the run, and a personality other than the previous encounter's) is drawn in the transaction that opens the encounter, and stored on the encounter row.
   - The database enforces these properties:
     - no card is offered twice in a run: unique (run, kind, card);
     - only an offered card can be picked: a foreign key to the offer row;
     - no CPU deck repeats: unique (run, CPU deck);
     - there is at most one open encounter: a partial unique index;
     - the record matches the status and the end reason: check constraints.
4. **The result is recorded once, in the match's transaction.**
   - `MatchCommandService` notifies `MatchCompletionListener` beans in the transaction in which a match becomes complete. The arena listener locks the run row and records the outcome only if the encounter is still open.
   - A match completes once under its row lock, so a result can never count twice. A crash before the commit loses both or neither.
   - Lock order is always match → run. Arena commands lock only the run row and never a match row, so the two cannot deadlock.
5. **Access as ADR-0002, one token per run and per encounter.**
   - The run has its own participant token: hashed, first use recorded. `Idempotency-Key` creation replay works only while the token is unused, within the replay window and before the first pick.
   - Opening an encounter returns that match's token. Opening the same encounter again re-issues the token only while the previous one was never used, so a lost response can be retried but a used key cannot be duplicated.
   - The browser keeps an encounter's token as match creation keeps a match's: encounters are opened under one cross-tab lock per run after re-reading the run, every issued token is stored as a candidate of its own attempt, and only a token the server accepts is confirmed. A late response carrying a token that a later request superseded can then never replace the valid one.
   - Abandoning a run (explicit `confirm: true`) marks the open encounter abandoned and revokes its match token. The match keeps its stored state and history.
6. **Information policy.**
   - The run view shows only the owner's own draft, deck and record, plus each encounter's difficulty.
   - As for every randomly drawn CPU (E7), the drawn personality, strategy and CPU deck are hidden until that encounter's match is complete.
   - Offers that were not picked are never listed again: they are private and of no further use.
7. **Statistics and isolation.**
   - `statistics_matches` (and so `statistics_sets` and `statistics_duels`) excludes arena encounters (`arena_run_id IS NULL`).
   - Finished non-development runs would be read through `statistics_arena_runs`. Every run today is a development run, so that view is empty.
   - Runs exist only where development content is enabled and the pack has CPU decks (`dev-e5-wave4`). The `production` profile refuses development content as before.

## Consequences

- Draft Arena needs no change to any finished milestone. Quick Duel and Championship matches have `arena = null` in their views and are otherwise unchanged; historical rulesets, golden files and snapshot fixtures are untouched.
- The arena's guarantees rest on database constraints as well as on code, so a bug or a concurrent request cannot duplicate an offer, a pick, an encounter or a result.
- A run is tied to the browser holding its token until accounts exist (E12), as matches are.
- Run decks are not saved decks. Copying one into the deck builder happens in the browser after the run is over, as a new independent deck with the run's ruleset; the run itself never changes.
- When `expansion-1` is published, a run could pin it the same way. Arena statistics then come from `statistics_arena_runs`, never from the match statistics views.
