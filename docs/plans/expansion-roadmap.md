# ArcClash Plan: Gameplay Expansion Roadmap

**Version:** 1.0, **approved by the owner on 2026-12-06** (drafts 0.1–0.3: 2026-12-05/06); all 26
owner decisions and the partnership map incorporated (specification v1.0, section 0.1)
**Specification:** `docs/expansion/specification.md` (section numbers below refer to it)
**Status:** E0–E4 done and merged; E5 wave 1 approved as development content and merged into
`main` on 2026-12-10 (PR #14); E6 done and merged into `main` on 2026-12-11 (PR #15); E5 wave 2
approved as development content and merged into `main` on 2026-12-12 (PR #16); E5 wave 3 approved as
development content and merged into `main` on 2026-12-12 (PR #17); E5 wave 4 approved as development
content and merged into `main` on 2026-12-12 (PR #18): **E5 content authoring is completed**, with
all 420 logical gameplay definitions approved as development content, subject to comprehensive
balancing. E7 (advanced CPU opponents) approved by the owner on 2026-12-13 and merged into `main` (PR #19).
E8 (Championship) approved by the owner on 2026-12-13 (E8-A1 to E8-A3) and merged into `main`
(PR #20). E9 (Draft Arena) authorized on 2026-12-13 and implemented on `feature/e9-draft-arena`
(pending the owner's review; plan and result `docs/plans/expansion-e9-draft-arena.md`, ADR-0011).
Every later milestone is
approved future work and starts only when the owner authorizes it. What is implemented is tracked in
`docs/STATUS.md`.

The owner's sixteen milestones are kept, numbered E1–E16 to avoid clashing with the master
design's M0–M10 (spec C-17). Four changes of order were approved, each justified in section 3.

---

## 1. Principles for every milestone

- **Ruleset pinning:** `prototype-1` and `prototype-2` never change; new matches keep pinning
  `prototype-2` until the owner approves the complete `expansion-1` collection (spec Q-15).
- **One milestone, one branch, small commits;** nothing is pushed or merged without the owner.
- **Done means:** `./mvnw verify` green; frontend format, lint, typecheck, unit tests and build
  green; preview and full-stack Playwright green; `docs/STATUS.md`, the API contract and the master
  design updated for what changed; the owner's review.
- **Balance throughout:** every milestone that adds rules or content ends with a simulation report
  against the gates the owner set (spec 17); content changes only by the owner's decision.
- **Approval points:** the owner is asked only for significant product decisions, changes to approved
  rules, major architectural changes, new external services or dependencies, irreversible operations
  and the final approval of each content wave (spec 0.2). Engineering details are decided and
  reported.
- **Hidden information:** the checklist of spec 16.3 is part of every review.
- **No new dependency, infrastructure or cloud product** without the owner's approval (spec TD-11).

---

## 2. Milestones

Size is relative: S (days), M (a week or two), L (several weeks), XL (a long or open-ended track).

### E0 — Before the expansion (owner) · **done**

PR #10 merged into `main` on 2026-12-06. Merge PR #10 into `main` when the owner approves it; human playtesting of the current MVP, as
already planned. Not part of the expansion, and nothing in E1–E16 depends on more than the merged
frontend.

### E1 — Master specification and architecture review (this document set) · S · **done**

- **Deliverables:** the specification, this roadmap; on approval: the owner's answers to Q-1 to
  Q-26 folded into the master design v2.0 with a decision-log entry; ADRs for the CPU information
  boundary with private decks, content as data with content-addressed rulesets, and resolution
  contract v3; `CLAUDE.md` rules updated where a LOCKED summary changes (counter-cycle exception,
  no duplicates).
- **Owner decisions:** all 26 questions and the complete partnership map (spec 9.3) approved on
  2026-12-06. The technical decisions are engineering, except TD-9 (approved with Q-15) and new
  dependencies (TD-11).
- **Done (2026-12-06):** specification and roadmap v1.0; master design v2.0; ADR-0005 to ADR-0007;
  `CLAUDE.md` updated.

### E2 — Expanded effect engine (contract v3) · L · **done** (2026-12-06; merged 2026-12-07, PR #11)

- **Scope:** clauses and checkpoints; the condition vocabulary; the new effect kinds; source control
  (suppression); amplification; interception (protection charges and kinds, redirection, stance
  lock); counter rules (reversal, bonus changes); recorded random outcomes; the new log steps; the
  per-fighter order and simultaneous cross-fighter transformations. Content as data: format, loader,
  validator, generated rules text. Stored format 3 (codec and fixtures). A test-only ruleset with
  synthetic content. A new golden file pins `prototype-2` behaviour before the engine changes.
- **Not in scope:** real content, screens, synergy changes, database migrations.
- **Acceptance:** v2 golden files byte-identical; every primitive and condition unit-tested; the
  pairwise interaction matrix; the contradiction table of spec 7.7 as tests; invariant tests
  (termination, determinism, non-negative stats, one winner, complete log, seat symmetry); format 1,
  2 and 3 fixtures; no migration (the ruleset-document table arrives with E4).
- **Detailed plan:** `docs/plans/expansion-e2-effect-engine.md`.
- **Owner decisions:** none (Q-10 to Q-13, Q-24 and Q-25 approved); implementation authorized on
  2026-12-06.

### E3 — Expanded roster and battle-order synergy engine · M · **done** (2026-12-07; approved and merged 2026-12-09, PR #12)

- **Scope:** three faction tiers; cross-faction roster synergies; same-faction and directed pairs;
  chains replacing pairs; the per-set history (fighters, final stances, results) that history
  conditions also use; the viewer's own synergy previews in views (successor of `yourSynergies`).
  **Simulation harness v2** (spec 17.3): custom decks, pluggable content and strategies, new metrics.
- **Acceptance:** synergy rules tests (tiers, stacking, at most one cross-faction synergy, chain
  replacement, resets between sets); hidden-information tests on views and logs; reproducible
  harness runs.
- **Owner decisions:** none (Q-4, Q-7 structure, Q-8 and Q-9 approved).
- **Detailed plan and result:** `docs/plans/expansion-e3-synergy-engine.md`; ADR-0008.
- **Moved to E4:** the owner excluded public API changes from E3, so the own synergy preview exists
  in the domain (`SynergyPreview`) and reaches views together with v3 matches in E4. Hidden-information
  tests for E3 cover the selection, previews and duel logs.

### E4 — Practice mode: Duel Lab · M (moved up from position 6) · **done** (2026-12-09; approved and merged into `main`, pull request #13)

- **Scope:** the stateless Duel Lab request and its screen; the frontend's explanation timeline for
  every v3 step kind (reused by every later screen); content-addressed ruleset storage (the
  additive migration, spec TD-3); the **local development content path** (spec
  13.5): development rulesets behind a local-only setting, a "Development content" choice next to
  "Standard" (`prototype-2`) in the menu, a badge on development matches, exact content pinned by
  hash, development matches excluded from statistics.
- **Acceptance:** every effect kind and condition can be set up and explained; nothing stored or
  counted; development matches pinned and marked; `prototype-2` unchanged; preview and full-stack
  Playwright.
- **Owner decisions:** none (Q-15 and Q-17 approved).
- **Result:** ADR-0009.
  - Migration V7 adds the immutable `ruleset_documents` table and pins contract-v3 matches by hash.
  - Development packs (`dev-*`) are loaded only when switched on locally.
  - Contract-v3 development matches run through `ExpansionMatchFlow` with the CPU `dev-basic-v3`,
    with submission-time magic refusals and the own synergy preview in views.
  - The Duel Lab endpoint and screen; the v3 explanation timeline for all 35 step types.
  - `prototype-2` stays the default, and `expansion-1` is not playable.
  - Statistics read `statistics_matches`, which excludes development matches.

### E5 — Expanded content collection · XL, in waves

**Status:** wave 1 **approved as development content** on 2026-12-10 (proposed 2026-12-09, branch
`feature/e5-content-wave-1`): development pack `dev-e5-wave1` with balance iteration 1 and the Gilded
Grab rename, design sheets, catalog, simulation findings, final content review and playtesting guide
in `docs/expansion/content/wave-1/`. Its values remain subject to comprehensive balancing after the
remaining factions and advanced CPU strategies (E10); nothing is published. Merged into `main` on
2026-12-10 (PR #14). Wave 2 (Samurai, Demon, Undead, Beast) **approved as development content** on 2026-12-12
(proposed 2026-12-11, branch `feature/e5-content-wave-2`): cumulative development pack `dev-e5-wave2`
with all eight factions, documents in `docs/expansion/content/wave-2/`, the seven review decisions
W2-1 to W2-7 approved, subject to comprehensive balancing (E7/E10 review backlog in its
`final-review.md`); nothing is published. Merged into `main` on 2026-12-12 (PR #16). Wave 3
(Celestial, Mech, Dragon, Spirit) **approved as development content** on 2026-12-12 (branch
`feature/e5-content-wave-3`): cumulative development pack `dev-e5-wave3` with all twelve
factions, documents in `docs/expansion/content/wave-3/`, the seven review decisions W3-1 to W3-7
approved, 22 of the 24 chains (wave 4 adds the final two, chosen for faction coverage and strategic
diversity), subject to comprehensive balancing (Wave 3 additions to the E7/E10 backlog in its
`final-review.md`); nothing is published. Merged into `main` on 2026-12-12 (PR #17). Wave 4
(universal magic, events, the last two chains) **approved as development content** on 2026-12-12
together with the complete collection (branch `feature/e5-content-wave-4`): cumulative development
pack `dev-e5-wave4` (all 420 gameplay definitions: 24 universal and 36 faction magic, 36 events, 24
chains beside the approved characters and synergies), documents in `docs/expansion/content/wave-4/`,
the eight review decisions W4-1 to W4-8 approved, subject to comprehensive balancing with the complete
collection and improved CPU strategies (Wave 4 additions to the E7/E10 backlog in its
`final-review.md`); nothing is published, and publishing `expansion-1` is a separate decision.
Merged into `main` on 2026-12-12 (PR #18). **E5 content authoring is completed** (owner,
2026-12-12): all 420 logical gameplay definitions are approved as development content, subject to
comprehensive balancing.

| Wave | Content |
|---|---|
| 1 | the four existing factions completed: 39 new characters, abilities and rebalanced stats for all 60, their 12 faction magic cards, their tier effects, their pairs and chains among them, a ready-made deck |
| 2 | four new factions with their characters, faction magic, tiers, partnerships, pairs, chains and a ready-made deck |
| 3 | the last four factions, likewise |
| 4 | the 16 new universal magic cards and the 8 retained ones rebalanced, the 31 new events and the 5 retained ones rebalanced, the remaining chains (24 in all) |

- **Each wave:** Claude drafts design sheets, data, tests and provisional values, runs the
  simulation and refines on its own; the owner then reviews **the complete wave** once (spec 19).
  An approved wave becomes playable locally as development content with its ready-made deck.
- **Partnership map:** approved on 2026-12-06 (spec 9.3); the effects of each partnership are
  approved with their wave.
- **Done when:** all 420 definitions are approved; new matches switch to `expansion-1` only then
  (Q-15).
- **Owner decisions:** the partnerships before wave 2, and the approval of each complete wave (Q-2,
  Q-14, Q-21, Q-22 and Q-26 approved).

### E6 — Deck builder and card catalog · L (starts after wave 1) · **done** (2026-12-10, final review 2026-12-11; approved and merged into `main` on 2026-12-11, PR #15 as `4cb79db`)

- **Status:** custom decks for the rulesets new matches can pin with a custom deck, which today are
  the development packs (Wave 1 included); `prototype-2` keeps its fixed starter deck. Plan,
  decisions and result: `docs/plans/expansion-e6-deck-builder.md`.

- **Scope:** collection browser with filters; deck create, name, edit, duplicate, delete in the
  browser with export and import; validation and analysis requests; synergy, pair and chain
  overviews; magic compatibility warnings; choosing a deck when creating a match; the server
  validates and pins it.
- **Acceptance:** deck rules and warnings tested on server and client; no deck stored by the server;
  phone performance measured with 180 cards; Playwright.
- **Owner decisions:** none left (Q-5, Q-6, Q-18 approved).

### E7 — CPU difficulties, personalities and deck archetypes · L · **completed, approved** (owner, 2026-12-13; merged into `main`, PR #19)

- **Status:** the `cpu2` ladder (5 difficulties × 6 personalities, ADR-0010), 24 CPU decks as
  `dev-e5-wave4` pack data (`docs/expansion/content/cpu-decks.md`), migration V8, the opponent
  choice for development matches, the evaluation suite and latency benchmarks
  (`docs/expansion/cpu/`). Plan, decisions and result: `docs/plans/expansion-e7-advanced-cpu.md`.
- **Approval (owner, 2026-12-13):** the 30 `cpu2` strategies (with the refined Expert, E7-D13) and the
  24 CPU decks, as development content subject to comprehensive balancing (specification 0.1 E7-A1
  to E7-A5). `cpu2` is frozen; later behavioural changes are new strategy versions. Remaining
  limitations and the E7/E10 backlog: `docs/expansion/cpu/balance-backlog.md`. Optional future CPU
  improvements wait for human playtesting and E10.

- **Scope:** the information-boundary ADR in code (no opponent deck list); five difficulties; six
  personalities; 24 decks; choosing or randomizing them at match creation; pinned strategy ids.
- **Acceptance:** spec 12.6 (legality, information boundary, golden decisions, the ladder in
  simulation with Normal beating `greedy-power`, personality distinctness, latency, reproducibility).
- **Owner decisions:** none (Q-5 and Q-19 approved); latency targets are engineering and reported.
  The 24 decks are content and are approved with the wave that completes them.
- **Input:** the CPU gaps the content waves measured (stance of the highest printed stat, no stance
  prediction, no battle-order or chain planning, no held interception), recorded in
  `docs/expansion/content/wave-1/final-review.md`, `docs/expansion/content/wave-2/final-review.md`
  and `docs/expansion/content/wave-3/final-review.md`.

### E8 — Championship · M (independent: can be scheduled anywhere after E0) · **completed, approved, merged** (owner, 2026-12-13; PR #20 as `f6fda3d`)

- **Status:** creation for Standard and development matches, set transitions in the deciding
  duel's transaction, view `sets`, migration V9, set and Championship result screens, statistics
  views; plan and result: `docs/plans/expansion-e8-championship.md`.
- **Approval (owner, 2026-12-13):** E8-A1 best of three kept (pacing evaluated in playtesting);
  E8-A2 the CPU may remember legally revealed information from earlier sets, every gameplay
  condition resets; E8-A3 Championship for Standard and development matches, `prototype-2` and
  Quick Duel unchanged.

- **Scope:** creating Championship matches; set transitions and per-set resets; set score in views;
  set and match result screens; the CPU across sets.
- **Acceptance:** state-machine, idempotency and concurrency tests across sets; Playwright for a
  complete best-of-three.

### E9 — Draft Arena · L

- **Scope (Q-16 approved, spec 13.4):** 21 character picks then 8 magic picks, one from three
  distinct offers each; universal and compatible faction magic offers with the valid-deck guarantee;
  Quick Duel encounters with the same temporary deck; the run ends at 7 wins or 3 losses; CPU
  difficulty rising with wins (Easy, Normal, Hard, Expert); a random prebuilt CPU deck and
  personality per encounter, avoiding repetition; copying the arena deck into the deck builder; run
  state in new tables (additive migration); screens.
- **Owner decisions:** none (Q-16 approved); difficulty thresholds stay subject to balancing.
- **Status:** implemented 2026-12-13 on `feature/e9-draft-arena`, pending the owner's review (V10,
  ADR-0011, `docs/plans/expansion-e9-draft-arena.md`).

### E10 — Comprehensive balancing and playtesting · L

- **Scope:** the counter bonus at +4, +6 and +8 in simulation-only rulesets; the tie-break
  re-evaluated with simulation and human playtests, the priority marker in particular (Q-23, P7);
  P1–P9 measured again; event swing and chooser advantage; the value of losing on
  purpose; a human playtest protocol and notes; the owner's decisions published as a new ruleset
  version.
- **Input:** the systemic concerns recorded by the content-wave reviews (same-faction roster
  dominance, defensive stance bias, rare cross-faction chains and the others in
  `docs/expansion/content/wave-1/final-review.md`, `docs/expansion/content/wave-2/final-review.md`,
  `docs/expansion/content/wave-3/final-review.md` and `docs/expansion/content/wave-4/final-review.md`),
  and the E7 measurements and CPU deck findings in `docs/expansion/cpu/balance-backlog.md`. The
  latter also lists optional future CPU improvements, as new strategy versions only.

### E11 — Artwork, sound and presentation · XL (parallel track from E1, integrated here)

- **Early:** art direction, asset naming by card id, formats and sizes, original art only.
  **Procedurally generated placeholders** (faction colour, symbol and card name) for every card,
  event and faction from E4 on, so final artwork never blocks gameplay work.
- **Here:** integration of card art, faction and event visuals, arena backgrounds, sound, with
  reduced-motion and mute settings.

### E12 — Accounts and production security · L

- **Scope:** authentication; accounts; match ownership replacing prototype tokens (successor of
  ADR-0002); decks stored on the server with ownership and import of browser decks; rate limits;
  privacy; secrets handling; a security review.

### E13 — Public PvE deployment · M

- **Scope:** hosting (the Vercel and Render recommendation, or the owner's choice), deployment
  pipeline, backups and restore drills, monitoring without secrets, migration runbook, legal pages,
  a load-test baseline.

### E14 — Online multiplayer · XL

- **Scope:** two human commitments and simultaneous reveal; WebSocket notifications; private
  matches; turn timers; reconnection; surrender; correctness across backend instances.

### E15 — Ranking and matchmaking · L

- **Scope:** MMR; Bronze to Grandmaster; seasons (three months as the initial direction) with a
  pinned ruleset each; casual and ranked queues; leaderboards.

### E16 — Progression and cosmetics · L

- **Scope:** experience, levels, achievements, profile customization; cosmetics that never affect
  gameplay; monetization only if the owner decides it later.

---

## 3. Changes of order and why

| Change | Why |
|---|---|
| **Practice (Duel Lab) from 6 to 4**, before the content | Authoring 420 definitions needs a way to try any interaction in the real engine; the owner can judge abilities before they enter a ruleset; the explanation timeline for the new effects is needed by every later screen anyway |
| **Deck builder starts after content wave 1**, not after the whole collection | The builder is built against the content format; with 60 cards of four factions it can be tested properly; it then grows with each wave |
| **Championship independent** | It needs no expansion content: the persisted model already has sets. It can be done right after E0 if the owner wants a quick win, or in its listed place |
| **Art as a parallel track from E1** | 180 characters, 60 magic cards and 36 events are the longest lead time of the whole expansion |

Balancing is also not only E10: every wave of E5 and E7 has its own gate; E10 is the final pass.
Accounts (E12) stay strictly before public deployment (E13), as the master design already
requires.

## 4. Dependencies

```
E0 → E1 → E2 → E3 → E4 → E5 wave 1 → E5 waves 2–4 → E7 → E9 → E10 → E13 → E14 → E15
                                    ↘ E6 (grows with each wave) ↗          ↗
E8 any time after E0                  E12 after E6 (server decks), before E13
E11 parallel from E1, integrated after E6           E16 after E12 (profiles), best after E15
```

## 5. Rollout of rulesets

1. Until the owner approves the complete collection: new matches pin `prototype-2`.
2. During E4–E5: development rulesets, identified by their content hash, only in the Duel Lab and in
   local matches through a local-only setting (spec 13.5); each approved wave is playable with its
   ready-made deck; every development match stores the exact content it used, so later edits never
   touch it, and never counts in any statistic; `prototype-2` stays available alongside.
3. Publication: one switch of `StarterContent.FOR_NEW_MATCHES` to `expansion-1`, frozen with its
   content hash.
4. Balance passes after that: new versions (`expansion-1.1`, …); running and finished matches keep
   theirs.
