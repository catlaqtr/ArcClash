# ArcClash Plan and Result: E8 — Championship

**Status:** implemented on `feature/e8-championship` (2026-12-13); **approved by the owner on
2026-12-13, merged into `main` on 2026-12-13 (PR #20 as `f6fda3d`)** (decisions E8-A1 to E8-A3
below; specification 0.1).

## 0. Approval (owner, 2026-12-13)

| # | Decision |
|---|---|
| E8-A1 | Pacing: the approved best-of-three format stays, at most 15 duels; pacing is evaluated later in human playtesting |
| E8-A2 | CPU memory across sets: the CPU may remember the opponent's legally revealed fighters, stances and other permitted public information from earlier sets. All gameplay conditions, resources, synergies and battle-order history reset between sets, and the CPU never reads information that was not revealed |
| E8-A3 | Championship is offered for Standard and development matches. `prototype-2` content, historical rulesets and existing Quick Duel behaviour stay unchanged; the frozen `cpu2` strategies are not modified |

The final targeted review (section 7) found no implementation defect; the frontend README was
corrected to describe Championship.
**Authorization:** owner, 2026-12-13 ("Merge E7, then begin E8 — Championship Mode").
**Specification:** `docs/expansion/specification.md` 13.2 (APPROVED), Q-9; roadmap E8.

## 1. Rules implemented (no new rules)

- Best of three sets: the first to two set wins wins the match. A Championship ends after 2 or 3
  sets; a third set is created only at 1–1, and no set starts after a second set win.
- Every set is a Quick Duel set: first to three duel wins.
- Both sides keep their pinned decks (and the CPU its pinned strategy and deck) for the whole match.
- Every set starts afresh: a new draft of five from the whole deck under the existing draft rules,
  a new choice of two magic from all eight, a new random first event and a new random tie-priority
  marker. Consumed fighters, used magic, the duel score, battle-order history, previous victory
  and defeat conditions, roster synergies and the event history all belong to their set.
- Only the set score carries over. Nothing else does: no persistent effect between sets (spec
  13.2, CLAUDE.md). Score-based abilities read the current set's duel score (Q-9).

## 2. What already existed and what E8 added

The domain (`MatchMode.CHAMPIONSHIP`, `GameMatch.completeSet`, `DuelSet.withRandomPriority`) and
the persisted set model (`match_sets`, set-keyed picks, offers, magic selections and duels) were in
place since Phase 2, with multi-set orchestration tested internally. Every per-set read is keyed by
set number (picks, offers, selections, duels, roster, history, `latestDuel()`, the opponent
view), so per-set resets are structural, not cleanup steps.

E8 added:

- **Creation:** `MatchModePolicy` now allows both modes (still injectable to narrow;
  `unsupported-match-mode` remains for such a policy). Standard (`prototype-2`, CPU `weighted-v1`)
  and development matches (contract v3, any CPU option, custom decks) can be Championships.
  `prototype-2` and every historical ruleset are unchanged.
- **View:** `sets` — every set started so far with the viewer's and the opponent's duel wins and
  the winner (`null` while open). Additive; Quick Duels have one entry.
- **Migration V9 (additive):** `CHECK (set_number <= 3)` on `match_sets`; views `statistics_sets`
  and `statistics_duels`, both built on `statistics_matches` (development matches excluded).
- **Invariants:** `MatchInvariants` checks the set structure (no gaps, only the last set open, no
  set after the deciding one, 2–3 sets in a finished Championship).
- **Frontend:** the format choice in the menu (with an explanation of both), the set score on the
  draft, magic, event and duel screens, a set-result screen between sets, the Championship result
  (winner, one card per set, one duel list per set), history labels.

## 3. State transitions

```
create ──► set 1: DRAFTING ─► MAGIC_SELECTION ─► (EVENT_SELECTION ─►) AWAITING_DUEL_SUBMISSION ─┐
                ▲                                                                                │
                │                    duel resolved, nobody at 3 ◄────────────────────────────────┤
                │                                                                                │
                │  set decided, nobody at 2 sets:                                                │
                └── complete set n (winner, once) + start set n+1 ◄──────────────────────────────┤
                    (new match_sets row, new priority, CPU drafts,                               │
                     human's first offer) — same transaction                                     │
                                                                                                 │
   MATCH_COMPLETE ◄── set decided with a second set win: complete set n + match winner ◄─────────┘
```

- The deciding duel's command resolves the duel, completes the set and either starts the next set
  or completes the match, all in **one transaction** under the match row lock. There is no
  intermediate "between sets" state to get stuck in: a crash rolls the whole step back.
- **Exactly once:** the set row is completed by that one transaction; `match_sets` is unique on
  (match, set number) and limited to three sets (V9); the version increases once.
- **Retries and concurrency:** commands are position-keyed (set, pick or duel). A replay of the
  deciding submission returns the stored outcome; a submission for the old set is `409
  stale-position`; concurrent deciding submissions resolve once (tested with six in parallel).
- **Reloads:** the view is the database state; the frontend only remembers which reveals and set
  results this browser has shown (`localStorage`). A browser that never saw the match does not
  replay old set results.
- **Random outcomes** (event, priority marker, offers, CPU draw) are drawn once when the set starts
  and stored; they are never rerolled on reload.

## 4. The CPU across sets

- The CPU keeps its pinned deck, difficulty, personality and strategy version for the whole match.
  A random personality or deck is drawn once at creation and stays hidden until the match ends.
- Its own state is per set: `CpuTurns` builds its roster, history, remaining fighters and magic
  from the current set only. It commits before the human submits, as in a Quick Duel.
- **Opponent modelling (no change to the frozen `cpu2`):** the `cpu2` opponent model reads the
  opponent's revealed duels of the whole match — public, legally revealed history — for stance
  tendencies and faction evidence, and weights fighters revealed in an earlier set (the opponent
  owns them and may draft them again). Everything that is a gameplay condition (the opponent's
  history, magic used, remaining fighters, previous fighter) is taken from the current set only
  (`CpuSetState.revealedThisSet`). The draft view sees earlier sets' reveals for the same reason.
  `weighted-v1` uses only the current set's reveals. Neither reads hidden data (ADR-0003, ADR-0005,
  ADR-0010); this is compliant with spec 13.2, which resets gameplay state, not public knowledge.

## 5. Statistics

- One Championship is one row in `statistics_matches` (`mode = 'CHAMPIONSHIP'`); sets are rows of
  `statistics_sets`, duels rows of `statistics_duels`. A set is never counted as a match.
- Development matches are excluded from all three views.

## 6. Tests

- Backend: `ChampionshipAcceptanceTest` (HTTP, `dev-e5-wave4`): 2–0 and 2–1 for both seats; all
  five difficulties keep strategy and deck; random configuration pinned and hidden; custom deck
  every set; per-set resets and fresh drafts, magic, event and priority at every set start;
  idempotency, replays and concurrency at the set boundary; reloads; statistics. Plus
  `V9ChampionshipStatisticsMigrationTest`, `MatchModePolicyTest`, updated creation, multi-set and
  Quick Duel acceptance tests; the historical golden files are unchanged and pass.
- Frontend: helpers, phase selection, presentation store, menu creation, set result, reload
  between sets, the Championship result.
- Playwright (`championship.spec.ts`, full stack): a complete Standard Championship and a complete
  development Championship against a Normal CPU with random personality and deck, with reloads
  while drafting, between sets and after completion.

## 7. Final targeted review (2026-12-13)

| Check | Where it holds |
|---|---|
| The match ends at once on a second set win | `GameMatch.completeSet` finishes at `setsToWin`; `afterDuelResolved` completes the match instead of starting a set; acceptance 2–0 and 2–1 |
| A third set only at 1–1 | the same rule; V9 refuses a fourth set; `MatchInvariants` |
| Fresh draft, magic, first event and priority every set | `startSet` (both contracts): new set row with a newly drawn marker, new offers; the first event drawn after the magic selection; acceptance `assertFreshSet`, `everySetStartDrawsItsOwnPriorityMarker` |
| Per-set state resets | every per-set read is keyed by set (`resolvedSubmissions`, roster, history, magic, event offers, the CPU's `setState`) |
| Decks and CPU pinned; random configuration never rerolled | participant, deck and ruleset rows hashed before and after every set; acceptance tests for all five difficulties and a random configuration |
| CPU modelling uses only revealed information | `CpuTurns.revealed` reads resolved duels only; per-set gameplay inputs (E8-A2) |
| No duplicate sets or results | one transaction under the row lock; unique (match, set); position-keyed replays; six concurrent deciding submissions |
| Reload on the set result | the result screen is presentation only (the server is already in the next set's draft); it shows again until continued, never repeats a transition, never skips the draft |
| Historical Quick Duels | golden files and snapshot fixtures unchanged and passing; local database: no Quick Duel with more than one set |
| V9 preserves data | additive constraint and views only; applied to the local database without changes to any row |
| Statistics | one match row per Championship, set rows in `statistics_sets`, duel rows in `statistics_duels`; consistency checked in the local database; development rows excluded |
| Responsive layouts | draft, duel, set result and Championship result at 390 px and 768 px: no horizontal overflow |

## 8. Not in scope

Draft Arena (E9), balancing (E10), ranked play, rewards, accounts and multiplayer.
