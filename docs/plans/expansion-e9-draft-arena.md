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
  Abandoning a run revokes the open encounter's token.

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
