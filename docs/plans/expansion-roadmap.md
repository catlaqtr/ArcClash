# ArcClash Plan: Gameplay Expansion Roadmap

**Version:** 0.1, proposed 2026-12-05, **not approved**
**Specification:** `docs/expansion/specification.md` (section numbers below refer to it)
**Status:** Planning only. No milestone below has started. Nothing is implemented, pushed or merged
until the owner approves the specification and this plan.

The owner's sixteen milestones are kept, numbered E1–E16 to avoid clashing with the master
design's M0–M10 (spec C-17). Four changes of order are proposed, each justified in section 3.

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
- **Hidden information:** the checklist of spec 16.3 is part of every review.
- **No new dependency, infrastructure or cloud product** without the owner's approval (spec TD-11).

---

## 2. Milestones

Size is relative: S (days), M (a week or two), L (several weeks), XL (a long or open-ended track).

### E0 — Before the expansion (owner)

Merge PR #10 into `main` when the owner approves it; human playtesting of the current MVP, as
already planned. Not part of the expansion, and nothing in E1–E16 depends on more than the merged
frontend.

### E1 — Master specification and architecture review (this document set) · S

- **Deliverables:** the specification, this roadmap; on approval: the owner's answers to Q-1 to
  Q-26 folded into the master design v2.0 with a decision-log entry; ADRs for the CPU information
  boundary with private decks, content as data with content-addressed rulesets, and resolution
  contract v3; `CLAUDE.md` rules updated where a LOCKED summary changes (counter-cycle exception,
  no duplicates).
- **Owner decisions:** all Q-n; all TD-n.
- **Done when:** the owner approves.

### E2 — Expanded effect engine (contract v3) · L

- **Scope:** clauses and checkpoints; the condition vocabulary; the new effect kinds; source control
  (suppression); amplification; interception (protection charges and kinds, redirection, stance
  lock); counter rules (reversal, bonus changes); recorded random outcomes; the new log steps; the
  per-fighter order and simultaneous cross-fighter transformations. Content as data: format, loader,
  validator, generated rules text. Stored format 3 and content-addressed ruleset documents
  (additive migration). A test-only ruleset with synthetic content.
- **Not in scope:** real content, screens, synergy changes.
- **Acceptance:** v2 golden files byte-identical; every primitive and condition unit-tested; the
  pairwise interaction matrix; the contradiction table of spec 7.7 as tests; invariant tests
  (termination, determinism, non-negative stats, one winner, complete log, seat symmetry); format 1,
  2 and 3 fixtures; migration tested on fixture data.
- **Owner decisions:** Q-10, Q-11, Q-12, Q-13, Q-24, Q-25.

### E3 — Expanded roster and battle-order synergy engine · M

- **Scope:** three faction tiers; cross-faction roster synergies; same-faction and directed pairs;
  chains replacing pairs; the per-set history (fighters, final stances, results) that history
  conditions also use; the viewer's own synergy previews in views (successor of `yourSynergies`).
  **Simulation harness v2** (spec 17.3): custom decks, pluggable content and strategies, new metrics.
- **Acceptance:** synergy rules tests (tiers, stacking, at most one cross-faction synergy, chain
  replacement, resets between sets); hidden-information tests on views and logs; reproducible
  harness runs.
- **Owner decisions:** Q-4, Q-7, Q-8.

### E4 — Practice mode: Duel Lab · M (moved up from position 6)

- **Scope:** the stateless Duel Lab request and its screen; the frontend's explanation timeline for
  every v3 step kind (reused by every later screen); development rulesets usable here and in local
  matches only (spec TD-9).
- **Acceptance:** every effect kind and condition can be set up and explained; nothing stored or
  counted; preview and full-stack Playwright.
- **Owner decisions:** Q-17.

### E5 — Expanded content collection · XL, in waves

| Wave | Content |
|---|---|
| 1 | the four existing factions completed: 39 new characters, abilities and rebalanced stats for all 60, their 12 faction magic cards, their tier effects and the pairs between them |
| 2 | four new factions with their characters, faction magic, tiers, partner synergies and pairs |
| 3 | the last four factions, likewise |
| 4 | the 16 new universal magic cards and the 8 retained ones rebalanced, the 31 new events and the 5 retained ones rebalanced, the 24 chains |

- **Each wave:** design sheets → owner review → data → validator → interaction tests → Duel Lab
  checks → simulation report → owner approval (spec 19).
- **Done when:** all 420 definitions are approved; the owner decides the switch of new matches to
  `expansion-1` (Q-15).
- **Owner decisions:** Q-2, Q-3, Q-14, Q-20, Q-21, Q-22, Q-26, and every wave's values.

### E6 — Deck builder and card catalog · L (starts after wave 1)

- **Scope:** collection browser with filters; deck create, name, edit, duplicate, delete in the
  browser with export and import; validation and analysis requests; synergy, pair and chain
  overviews; magic compatibility warnings; choosing a deck when creating a match; the server
  validates and pins it.
- **Acceptance:** deck rules and warnings tested on server and client; no deck stored by the server;
  phone performance measured with 180 cards; Playwright.
- **Owner decisions:** Q-5, Q-6, Q-18.

### E7 — CPU difficulties, personalities and deck archetypes · L

- **Scope:** the information-boundary ADR in code (no opponent deck list); five difficulties; six
  personalities; 24 decks; choosing or randomizing them at match creation; pinned strategy ids.
- **Acceptance:** spec 12.6 (legality, information boundary, golden decisions, the ladder in
  simulation with Normal beating `greedy-power`, personality distinctness, latency, reproducibility).
- **Owner decisions:** Q-19; the latency targets.

### E8 — Championship · M (independent: can be scheduled anywhere after E0)

- **Scope:** creating Championship matches; set transitions and per-set resets; set score in views;
  set and match result screens; the CPU across sets.
- **Acceptance:** state-machine, idempotency and concurrency tests across sets; Playwright for a
  complete best-of-three.

### E9 — Draft Arena · L

- **Scope:** the arena draft; run state (new tables, additive migration); CPU arena drafting;
  screens.
- **Owner decisions:** Q-16 (before the milestone starts).

### E10 — Comprehensive balancing and playtesting · L

- **Scope:** the counter bonus at +4, +6 and +8 in simulation-only rulesets; the tie-break measured
  again (Q-23); P1–P9 measured again; event swing and chooser advantage; the value of losing on
  purpose; a human playtest protocol and notes; the owner's decisions published as a new ruleset
  version.

### E11 — Artwork, sound and presentation · XL (parallel track from E1, integrated here)

- **Early:** art direction, asset naming by card id, formats and sizes, original art only,
  placeholders for every card, event and faction.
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
2. During E2–E5: development rulesets, identified by their content hash, only in the Duel Lab and in
   local matches through a local-only setting (spec TD-9); every match stores the exact content it
   used, so later edits never touch it.
3. Publication: one switch of `StarterContent.FOR_NEW_MATCHES` to `expansion-1`, frozen with its
   content hash.
4. Balance passes after that: new versions (`expansion-1.1`, …); running and finished matches keep
   theirs.
