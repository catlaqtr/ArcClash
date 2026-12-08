# ArcClash Plan: E2 — Expanded Effect Engine (resolution contract v3)

**Version:** 1.0, 2026-12-06 — approved with the specification; **done** 2026-12-06 on the local branch `feature/e2-effect-engine` (not pushed or merged; awaiting the owner's review). Result: section 9
**Roadmap:** `docs/plans/expansion-roadmap.md`, milestone E2 (the first implementation milestone)
**Specification:** `docs/expansion/specification.md` (sections 6 and 7; section numbers below refer
to it)
**Start:** authorized by the owner on 2026-12-06. Owner requirements for E2: capture the
`prototype-2` golden results before any engine change and never regenerate them from the expanded
implementation; seat-swap fairness tests account for legitimate priority-marker behaviour and
equivalent random inputs; momentum, victory, defeat and consecutive-attack mechanics are
battle-history activation conditions only.

---

## 1. Goal

Build the pure rules engine for contract v3 and the declarative content format, with no change a
player can see: no new content, no screen, no API change, no change to `prototype-1` or
`prototype-2`. At the end, any `expansion-1` content can be expressed as data, validated, resolved
deterministically and stored, and every rule of specification sections 6 and 7 is covered by tests.

## 2. Scope

| # | Work package | Contents |
|---|---|---|
| WP0 | Regression baseline | Before any engine change: a new golden file of `prototype-2` resolution hashes (seeded duels covering every `prototype-2` effect, event and synergy, both seats), alongside the existing `prototype-1` golden files, which stay untouched. All existing tests green as the reference point. |
| WP1 | Contract selection | Every ruleset resolves under a declared contract; `prototype-1` and `prototype-2` map to v2 without any change to their stored documents. The v2 engine (`DuelEngine` and its effect types) is not modified; v3 is a separate engine chosen by the ruleset. |
| WP2 | Model v3 (pure domain) | Clauses with checkpoints; condition trees (`ALL_OF`, `ANY_OF`, `NOT`) over the leaf conditions of 6.3; the effect kinds of 6.4 (including `MULTI_STAT_CHANGE`, steal, convert, multiply, equalize, stance lock, counter-bonus change, counter-cycle reversal, suppression, amplification, redirection, protection charges and kinds, random choice); scaled amounts (6.5); a duel context carrying score, set history, own roster and revealed information. The ability limit of two effect components (Q-20) as a model invariant. |
| WP3 | Engine v3 | Phases R0–R10 (7.2); per-fighter order without a player-one advantage and simultaneous cross-fighter transformations (7.3); source control (7.4); amplification (7.5); interception with provenance (7.6); the contradiction rules (7.7); random outcomes drawn after commitment and recorded (7.8); the new log steps (7.9). |
| WP4 | Content as data | A JSON content format; a loader outside the pure domain; a pure validator (ids, references, ranges, stat budgets, single faction, component limit, checkpoint/phase consistency, forbidden conditions, unsuppressible count); rules text generated from definitions; a content hash. A test-only ruleset with synthetic content that exercises every effect and condition kind. |
| WP5 | Stored format 3 | Codec support for format 3 ruleset, deck and resolution documents (ADR-0004 rules: versions 1, 2, 3 readable; unknown versions rejected; new fixtures). The database table for content-addressed rulesets is added in E4, when the first match can use a v3 ruleset, so no migration is applied before it is needed. |
| WP6 | Documentation | ADRs: content as data, content-addressed rulesets, resolution contract v3. Master design: contract v3 recorded as implemented in the engine but not yet used by any playable ruleset. `docs/STATUS.md`. |

**Not in scope:** real content and values; synergy tiers, cross-faction synergies, pairs and chains
(E3); the simulation harness v2 (E3); API, views and frontend (E4 onwards); CPU changes (E7); any
database migration (E4); development-content matches (E4).

## 3. Engineering decisions for E2 (decided under the working agreement)

- The JSON loader lives outside `com.arcclash.backend.game` (the domain may import only `java.*` and
  its own packages, enforced by `DomainPurityTest`); the validator and the rules-text generator are
  pure domain code.
- No new dependency: Jackson is already in the project; invariant tests use seeded loops in JUnit.
- The v3 engine records every random draw in the resolution, and the codec persists it, before any
  match can use v3.
- Package and class names, step names and document field names are chosen during implementation and
  documented in the ADRs.

## 4. Acceptance criteria

1. **Effects and conditions:** a unit test for every effect kind and every leaf condition, including
   their behaviour at each allowed checkpoint and their rejection at a forbidden one.
2. **Interaction matrix:** every effect kind against every other, on the same fighter and on opposite
   fighters, with the expected order and result.
3. **Contradiction table (7.7):** one test per row.
4. **Suppression (7.4):** the six rules; simultaneous and mutual suppression; unsuppressible sources;
   event reach for one fighter and for the duel; suppressed amplifiers and amplified targets; shield
   and redirect from suppressed sources never granted; suppressed magic consumed; each interaction in
   the log in the documented order.
5. **Q-25 check:** a pure function that decides, from the public event and the player's own
   submission only, whether a magic card is certain to be suppressed; tested with bypass, immunity and
   opponent-dependent conditions (never certain).
6. **Multiplication (Q-12):** ×0.5, ×1.5, ×2, rounded down; one per fighter stat; the first in
   per-fighter order wins; the stat-floor rule for additive modifiers unchanged.
7. **Redirection (Q-11) and purification (Q-24):** protection first; one redirection; the new
   target's protection; original provenance in the log; no extra pass.
8. **Invariants** (seeded randomized content and choices, thousands of cases): termination; same
   inputs and random stream give the same resolution; stats never negative; exactly one winner; every
   collected effect accounted for in the log (applied, negated, suppressed, redirected or without
   effect); swapping the seats mirrors the outcome except where the priority marker decides a tie.
9. **Reference examples:** master section 4.4 examples give the same results under v3 with no
   effects as under v2.
10. **Content:** the validator accepts the synthetic ruleset and rejects a catalogue of invalid
    definitions, each with a clear message; generated rules text reviewed for every effect kind.
11. **Format 3:** round-trip of ruleset, deck and resolution documents, including random outcomes and
    provenance; fixtures committed; versions 1 and 2 still read byte-identically.

## 5. Regression requirements

- `src/test/resources/golden` (existing `prototype-1` files) unchanged and green; the new
  `prototype-2` golden file from WP0 green after every commit.
- Snapshot fixtures in `src/test/resources/snapshots` unchanged and readable.
- The v2 engine and the effect types it uses unchanged; `prototype-1` and `prototype-2` matches
  resolve, store and render exactly as before.
- `StarterContent.FOR_NEW_MATCHES` stays `prototype-2`; `GET /api/content/current` unchanged.
- `./mvnw verify` green; frontend checks, preview and full-stack Playwright green (no frontend change
  is expected; they prove it).
- No migration; the local database and its existing matches untouched.

## 6. Deliverables

- Code: the v3 model, engine, validator, rules-text generator, content loader, format 3 codec, the
  synthetic test ruleset.
- Tests: as in sections 4 and 5, including the new `prototype-2` golden file and format 3 fixtures.
- Documentation: three ADRs, the master design note, `docs/STATUS.md`, and a short guide to the
  content format for the authoring work of E5.
- A report: what was built, test results, coverage of the v3 packages, and any deviation from the
  specification, with its reason.

## 7. Order of work and commits

1. WP0 regression baseline (one commit, before anything else).
2. WP1 contract selection (behaviour-preserving).
3. WP2 model, in small commits per family (conditions, stat effects, transformations, stances and
   counters, source control, interception, randomness).
4. WP3 engine, phase by phase, each with its tests.
5. WP4 content format, loader, validator, rules text, synthetic ruleset.
6. WP5 format 3 codec and fixtures.
7. WP6 documentation; full verification; report.

All on a new local branch from the then-current base; nothing pushed or merged without the owner.

## 8. Risks

| Risk | Mitigation |
|---|---|
| An accidental change to v2 behaviour | WP0 golden file first; v2 engine untouched; golden checks on every commit |
| Engine complexity | one phase per commit with its tests; the contradiction table and invariants as tests |
| Rules that only show their problems with real content | the synthetic ruleset covers every kind; E3 and E4 bring simulation and the Duel Lab |
| A stored format that later needs change | format 3 fixtures are committed only when the format is complete within E2; a later change of meaning becomes format 4 (ADR-0004), committed fixtures are never edited |

## 9. Result (2026-12-06)

| Work package | Delivered |
|---|---|
| WP0 | `Prototype2GoldenTest`: 1,500 seeded duels of the revised starter content, 500 with the abilities fixture and 300 complete weighted-v1 Quick Duels, captured from the v2 implementation before any engine change (`golden/prototype2-*.txt`); unchanged since |
| WP1 | `ResolutionContract`; `Ruleset.contract()` is V2 for both prototypes; `DuelEngine` untouched |
| WP2, WP3 | `game.v3.model` and `game.v3.engine` (`DuelEngineV3`, `MagicSuppressionCheck`); details in ADR-0007 |
| WP4 | `ContentDocuments`, `ContentValidator`, `RulesText`, content hash, `src/test/resources/content/synthetic-v3.json`; details in ADR-0006 and `docs/content-format.md` |
| WP5 | `ContractV3Codec` and the fixtures `ruleset-v3.json`, `deck-v3.json`, `resolution-v3.json` |
| WP6 | ADR-0006 and ADR-0007 implementation sections, master design 1.5, `docs/STATUS.md`, `docs/content-format.md`, `CLAUDE.md` |

Acceptance criteria 1–11 are covered by `DuelEngineV3ReferenceTest`, `DuelEngineV3EffectsTest`,
`DuelEngineV3InteractionTest`, `DuelEngineV3InteractionMatrixTest`, `DuelEngineV3InvariantTest`,
`MagicSuppressionCheckTest`, `SyntheticRulesetDuelTest`, `ContentValidatorTest`,
`ContentDocumentsTest`, `RulesTextTest` and `ContractV3CodecTest`; the final review added
`CategoryTraceabilityTest` (the 16 ability and 20 magic categories of specification 5.3 and 8.4),
an event-side matrix covering `COUNTER_CYCLE_REVERSE` and an interception-order test (184 new tests;
519 in all).

Deviations and decisions made during implementation (no approved rule changed):

- Order within one fighter's effects adds a last tie-break before the effect id: an original effect
  comes before a redirected one, so that two players using the same card never depend on the seat.
- Interception meets every original effect of a phase before the effects redirected in it, so a
  protection charge goes to an original effect first (this breaks the circular dependency between
  the two fighters' protection and redirection; recorded in ADR-0007).
- An event clause is evaluated fighter by fighter; its random choice is drawn separately for each
  fighter. Only the order of draws follows the seats; seat-swap tests replay the same draws in the
  swapped order.
- The validator also refuses content that would resolve but mean nothing (an amount that is always 0,
  a scaled amount without a per-unit value, a card amplifying only itself) and requires at least three
  events per ruleset (the loser's choice of two events other than the one just active).
- The chance table of specification 8.3 showed 99.8 % for four characters; the exact value is
  1 − 136/54264 ≈ 99.749 %, which the validator's warning prints as 99.7 %. The specification's
  table was corrected to 99.7 % on 2026-12-07 (numerical correction only, authorized by the owner).
- Synergy structure (tiers, partner graph, pairs, chains) is validated with the synergy engine in E3.
