# ArcClash Plan and Result: E9 — Draft Arena

**Status:** implemented on `feature/e9-draft-arena` (2026-12-13), **pending the owner's review**; not
pushed or merged.
**Authorization:** owner, 2026-12-13 ("Merge E8, then begin E9 — Draft Arena").
**Specification:** `docs/expansion/specification.md` 13.4 (APPROVED, Q-16); roadmap E9.

## 1. Rules implemented (no new rules)

- A run drafts one temporary deck: **21 character picks**, then **8 magic picks**, each one of
  **three distinct offers**. The collection is the pinned pack's (today `dev-e5-wave4`: 180
  characters, 60 magic).
- No card is ever offered twice in a run, including rejected offers (character offers 63 of 180;
  magic offers at most 24).
- Magic offers contain universal magic and the faction magic of factions already drafted (at least
  one drafted character of that faction). With 24 universal cards and at most 24 magic offers, every
  offer always has three distinct eligible cards: a legal 21 + 8 deck is guaranteed. No faction
  composition rule is added.
- Every encounter is a normal **Quick Duel** (first to three duel wins, a draft of five, two magic,
  the existing events, synergies and resolution) with the same temporary deck.
- The run ends at **7 wins** or **3 losses**, so a run has at most **9 encounters**. A finished run
  starts nothing.
- **CPU difficulty (PROVISIONAL, spec 13.4):** wins before the encounter 0–1 Easy, 2–3 Normal,
  4–5 Hard, 6 Expert.
- **Opponent:** for each encounter the server draws one of the pack's 24 CPU decks not yet used in
  the run and one of the six personalities different from the previous encounter's. The draw is
  stored with the run and never rerolled. As for any random CPU configuration (E7), the drawn
  personality and deck stay hidden until that encounter's match is over; the difficulty is public.
- After a run is complete or abandoned with its deck drafted, the deck can be **copied into the deck
  builder** as a new, independent deck. Nothing is unlocked, rewarded, paid or ranked.

## 2. Architecture

- **Pure rules** (`game.v3.arena`, no Spring): `ArenaRules` (sizes, limits, difficulty table, the
  character and magic offer draws and eligibility, the opponent draw, the record after an outcome).
  All randomness through `RandomSource`.
- **Service** (`arena` package): `ArenaRunEntity` and its offers, picks and encounters;
  `ArenaAccessService` (run tokens as ADR-0002); `ArenaService` (create, picks, encounters,
  abandonment); `ArenaViewService`; `ArenaController` under `/api/arena/runs`.
- **Encounters are ordinary development matches.** `MatchCreationService.createArenaEncounter`
  creates a Quick Duel in the arena's transaction with the run's deck as the human's custom deck and
  the drawn CPU (`cpu2-<difficulty>-<personality>`, the drawn CPU deck, both flagged randomized).
  The match flow, the CPU code and every existing match path are unchanged.
- **Exactly-once result:** `MatchCommandService` notifies `MatchCompletionListener`s in the very
  transaction in which a match completes. The arena listener locks the run row and records the
  encounter's outcome and the run's record once (the match completes once under its row lock; the
  encounter outcome is written once). Lock order is always match → run; arena commands lock only
  the run row and never a match row, so the two cannot deadlock.
- **Access:** a run has its own participant token (hashed, first use recorded, `Idempotency-Key`
  creation replay exactly as for matches). Each encounter has its own match token, returned when the
  encounter is opened; opening it again re-issues the token only while it has never been used.
  Abandoning a run revokes the open encounter's token. The browser opens a run's encounters under
  one cross-tab lock after re-reading the run, stores every issued token as a candidate and confirms
  only a token the server accepts, so a late superseded token never replaces the valid one (fixed in
  review, 2026-12-15).

## 3. Run states

```
create ──► CHARACTER_DRAFT (pick 1..21) ──► MAGIC_DRAFT (pick 1..8) ──► ENCOUNTERS ──► COMPLETE
              │                                │                          │  (7 wins or 3 losses)
              └────────────────────────────────┴──────────────────────────┴──► ABANDONED (confirmed)

ENCOUNTERS: open encounter n (draw difficulty and opponent, create the match) ─► play the match ─►
            match completes ─► (same transaction) outcome + record ─► next encounter or COMPLETE
```

- The next offer is drawn in the transaction of the pick that makes it due and stored; a reload,
  reconnect or retry reads it, never redraws it.
- Commands are position-keyed: a repeated pick with the same card is an idempotent replay, another
  card is `already-submitted`, an old position is `stale-position`; a finished run is
  `arena-finished`.

## 4. Database (V10, additive)

- `arena_runs`: id, status, version, pinned ruleset (`ruleset_version`, `ruleset_hash` → 
  `ruleset_documents`), `development`, wins and losses, the completed deck snapshot, end reason,
  token hash and first use, creation key hash, timestamps. Checks tie status, record and end reason
  together (a complete run has exactly 7 wins or 3 losses; an active run fewer).
- `arena_offers`: (run, kind, pick, slot) → card; **unique (run, kind, card)**, so no card can be
  offered twice in a run.
- `arena_picks`: (run, kind, pick) → card; unique (run, kind, card); a foreign key to the offer of
  the same pick, so only an offered card can be picked.
- `arena_encounters`: (run, number 1–9) → match (unique), wins and losses before it, difficulty,
  personality, strategy, CPU deck (**unique per run**), outcome; at most one open encounter per run
  (partial unique index).
- `matches.arena_run_id`, `matches.arena_encounter_number` (nullable): links an encounter's match to
  its run; `statistics_matches` now also excludes arena encounters, and `statistics_arena_runs`
  lists finished non-development runs (none today: every run is development).

## 5. Interface

The development menu offers **Draft Arena** (packs with CPU decks, today `dev-e5-wave4`):
introduction, character draft, magic draft, dashboard (record, encounter history, next difficulty,
deck overview, start or continue an encounter, abandon with confirmation), result (record,
encounters, deck, copy to the deck builder, new run). An encounter's match screen names the run and
its record, and its result offers the next encounter in one click.

## 6. Tests

See section 8 (result).

## 7. Not in scope

Rewards, unlocks, paid entry, ranked Arena, accounts, E10 balancing; changes to `cpu2`, the CPU
decks, content or historical rulesets.

## 8. Result (2026-12-13)

Implemented as planned, with no rule added or changed. Pending the owner's review; not pushed or
merged.

**Backend:**

- `game.v3.arena.ArenaRules` (pure).
- The `arena` package (entities, repositories, access, service, results listener, view, controller).
- Migration V10.
- The `MatchCompletionListener` hook in `MatchCommandService`.
- `MatchCreationService.createArenaEncounter`.
- The `arena` link in the match view (`null` for every other match).

**Frontend:**

- `/arena` (introduction, start, this browser's runs).
- `/arena/<runId>`: character draft, magic draft, dashboard, abandon confirmation, result with the
  deck copy.
- The arena note on the match screen and the one-click next encounter on the encounter result.
- Arena encounters in the history.

**Tests:**

- **Backend:** `./mvnw verify` 1446 tests, all passing (none skipped), the same count as CI; coverage 96.4% of
  instructions, 89.3% of branches. New:
  - `ArenaRulesTest` (18): offer eligibility and distinctness, a legal 21 + 8 deck from every
    seeded draft and when only universal magic qualifies, the difficulty table, opponent draws
    without repeats, every possible record ending at 7 wins or 3 losses within 9 encounters.
  - `V10DraftArenaMigrationTest` (4): constraints, checks, the statistics views, existing data
    unchanged.
  - `ArenaAcceptanceTest` (14, real HTTP and PostgreSQL):
    - complete drafts with reloads; idempotent and refused picks; token access; creation replay;
      an unsupported pack; concurrent picks;
    - a really played run to its end, and controlled records (7–0, 0–3, 7–2, 6–3, mixed) with
      the difficulty of every encounter;
    - pinned decks and opponents, resume and concurrent opens, abandonment, run and encounter
      tokens never standing in for each other;
    - the statistics exclusion, no arena link on ordinary matches.
- **Frontend unit and component tests:** 30 new (12 screen, 18 session and schema).
- **Playwright** (`e2e/arena.spec.ts`, full-stack):
  - a whole run with reloads, every encounter, the result and the deck copy;
  - a run abandoned while drafting.
- **All suites:** frontend format, lint, typecheck, 298 unit and component tests and the production
  build; 12 preview and 49 full-stack Playwright tests (the 47 existing ones and the 2 arena ones),
  all passing.

**Verified unchanged:**

- `dev-e5-wave4` content hash `fd2e747e0752` (database and server).
- Every golden file (including `cpu2-dev-e5-wave4-decisions.txt`), the snapshot fixtures, applied
  migrations V1–V9, all content packs and `StarterContent.FOR_NEW_MATCHES` (`prototype-2`).
- The local database kept every match, set, duel, participant and ruleset document; the statistics
  views count the same rows as before V10.

**Limitations:**

- Every run is a development run (`dev-e5-wave4` is the only pack with CPU decks), so
  `statistics_arena_runs` stays empty until a published pack has CPU decks.
- A run is tied to the browser holding its key until accounts exist (E12).
- The difficulty thresholds are PROVISIONAL (spec 13.4) and belong to E10.

**Outstanding decisions for the owner:** none required. Approval of E9 itself, and later, in E10,
the difficulty thresholds.
