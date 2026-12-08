# ArcClash Plan: E3 — Expanded roster and battle-order synergy engine

**Status:** authorized by the owner on 2026-12-07 (implementation without a further approval
checkpoint unless a product decision or an architectural blocker appears).
**Specification:** `docs/expansion/specification.md` v1.0, sections 5.3, 6, 7, 9, 10, 16.3, 17.3 and 18.
**Builds on:** E2 (contract v3 engine, content as data, stored format 3; merged in PR #11).

## 1. Scope

| WP | Work package | Result |
|---|---|---|
| WP1 | Synergy structure as data | A synergy definition declares its structure: a faction tier, one side of a cross-faction partnership, a two-fighter pair or a three-fighter chain. The structure is an optional `synergy` object of a synergy entry in the content format, so E2 documents (and the committed format-3 fixture) keep reading and keep their content hash |
| WP2 | Synergy selection (pure domain, `game.v3.synergy`) | `SynergyEngine.select` decides which synergy sources apply to one side's committed fighter, from that side's own drafted roster, its own history of the current set and the fighter's faction, and returns them with their provenance. The sources go to `DuelEngineV3` unchanged: every effect, condition, suppression, amplification and interception is resolved by the v3 engine only |
| WP3 | Approved partnership map | The 24 partnerships of specification 9.3 as a checked constant |
| WP4 | Validation | Structural checks for every ruleset (development content) and completeness checks for a complete expansion, against the approved map; heuristic authoring warnings for chains |
| WP5 | Previews | An owner-only preview in the domain: own active roster synergies and, per remaining own fighter, the pair or chain it would complete. Exposed in views when v3 matches exist (E4); no API change in E3 |
| WP6 | Simulation harness v2 | A v3 Quick Duel loop with synthetic content, configurable decks and strategies, mirrored seeds and the metrics of specification 17.3; the existing harness and its results stay as they are |
| WP7 | Documentation | ADR-0008, content format, STATUS, roadmap, simulation guide |

## 2. Rules implemented (all APPROVED in the specification)

- **Faction tiers (9.1):** tier I with exactly 2 drafted fighters of the faction, tier II with 3 or 4, tier
  III with 5. Only the highest qualifying tier applies. Consumed fighters count (the complete
  drafted roster). A tier applies only to the owner's committed fighter of that faction.
- **Partnerships (9.2, 9.3):** 24 unordered partnerships, four reciprocal partners per faction.
  A partnership is active when the drafted roster holds at least two fighters of each of its two
  factions; its bonus goes only to a committed fighter of one of the two factions, each faction with
  its own effect list. It stacks with the tier. A legal roster of five can qualify for at most one.
- **Pairs and chains (10):** 12 same-faction pairs, 48 directed cross-faction pairs (the 24
  partnerships in both directions), 24 explicitly authored chains of one, two or three distinct
  factions. Order matters; previous fighters count whatever their result; history is the current
  set's. A matching chain replaces the pair of its last two factions; if that pair does not exist
  the chain simply applies. Effects last the current duel only.

## 3. Design decisions (ENGINEERING)

1. **Selection before resolution.** Synergy selection is a pure pre-pass; the selected sources are
   the `synergies` of `SideSetup`. The v3 engine is not changed.
2. **One source per partnership side.** A partnership is written as two synergy sources sharing the
   two factions, each naming the faction it benefits. Each side keeps its own effects, name and log
   provenance; the validator checks that both sides exist in a complete expansion.
3. **Tier thresholds are rules, not content.** Content names the tier (`I`, `II`, `III`); the counts
   2, 3–4 and 5 are constants of the domain, so content cannot misstate them.
4. **Unstructured synergies** (E2 test content) remain readable; development validation warns that
   the synergy rules never select them, complete validation rejects them.
5. **Information boundary.** Selection and previews take one side's own data only. The duel log names
   an applied synergy (its source) and nothing about the roster behind it.

## 4. Acceptance

- Every tier threshold, highest tier only, consumed fighters counted, partnership activation and
  eligibility, unrelated factions without a bonus, at most one partnership over every legal
  five-fighter faction composition (exhaustive: 4,368 compositions).
- Directional pairs, same-faction and mixed chains, chain replacement, insufficient history, results
  ignored, set-scoped history; every sequence of up to three factions checked exhaustively.
- Stacking with abilities and magic, suppression (roster, battle-order, all synergies), amplification,
  protection; determinism; seat symmetry; hidden-information tests.
- Validator: invalid and duplicate definitions, complete-expansion counts and consistency with the
  approved map; a complete synthetic expansion validates without errors.
- Harness: reproducible runs (same seeds, same report), a smoke run in `./mvnw verify`.
- Golden fixtures unchanged; `./mvnw verify`, frontend checks and Playwright green.

## 5. Not in E3

Public API, frontend, database migrations, Practice mode, real content, deck building, Championship,
Draft Arena, advanced CPU, accounts and multiplayer. `prototype-2` stays the default ruleset.

## 6. Result (2026-12-07, local branch `feature/e3-synergy-engine`, awaiting the owner's review)

- **WP1–WP5** (commit 05d0040):
  - `SynergyShape` and `PartnershipMap` in `game.v3.model`;
  - `ShapedSynergy`, `SynergyCatalog`, `SynergySelection`, `SynergyEngine` and `SynergyPreview` in
    `game.v3.synergy`;
  - the optional `synergy` object in the content format;
  - development and complete validation in `ContentValidator`;
  - "when" sentences in `RulesText`.

  `DuelEngineV3` is unchanged.
- **WP6** (commit 894289e): simulation harness v2 in test scope (`V3QuickDuel`, `V3Strategies`,
  `V3Invariants`, `V3Collector`, `V3SimulationRunner`, `V3SimulationReport`, opt-in
  `ExpansionSimulation`, `V3SimulationTest`). It runs on `SyntheticExpansion`, a complete synthetic
  expansion that `validateComplete` accepts without errors. The prototype harness and its results
  are untouched.
- **WP7:** ADR-0008; notes in ADR-0006 and ADR-0007; `docs/content-format.md`, `docs/simulation.md`,
  STATUS, roadmap, master design and `CLAUDE.md`.
- **Deviation from the roadmap text:** previews stay in the domain (`SynergyPreview`); the owner
  excluded API changes from E3, so views get them with v3 matches in E4.
- **Verification:** see `docs/STATUS.md` (test counts, coverage, frontend and Playwright runs). Golden
  files, snapshot fixtures, migrations, the v2 engine, the v3 engine, match orchestration, the API and
  the frontend are unchanged; new matches still pin `prototype-2`.
- **Limitations:**
  - no real synergy content or values;
  - synthetic simulation numbers say nothing about the balance of the final game;
  - the chain-strength warning compares printed amounts only;
  - counterfactuals that would need a different random draw are left out.

## 7. Final review (2026-12-07, before the pull request)

The owner approved E3 subject to a final targeted review and green CI. The review compared the
branch with specification v1.0 sections 9 and 10 and with this plan.

**Confirmed correct, with tests:**
- **Faction tiers:** the highest tier only, and consumed fighters count.
- **Partnerships:**
  - two of each faction are needed; unrelated fighters get no bonus;
  - exactly one side, the fighter's own, is selected (exhaustive over 4,368 compositions);
  - a missing side is never replaced by the other one.
- **Map:** four reciprocal partners per faction, and the exact map of 9.3.
- **Battle order:**
  - directed pairs;
  - one-, two- and three-faction chains;
  - a chain replaces its pair, or simply applies if no such pair exists;
  - insufficient history; set-scoped history.
- **Engine and boundaries:**
  - deterministic selection;
  - integration with the unchanged `DuelEngineV3`, including suppression, amplification and protection;
  - no combat logic in the synergy package;
  - selection and previews read one side's own data only.
- **Catalog and validation:**
  - a complete expansion is 144 logical synergies in 168 sources (ADR-0008, `SynergyValidationTest`);
  - incomplete development content selects only what exists and never fails selection;
  - E2 hashes and fixtures are unchanged.

**Defects found and fixed:**
1. **Chain rules text.** The text always said a chain replaces its last two factions' pair, even when the
   ruleset has no such pair (where the chain simply applies). `RulesText.of(ruleset, synergy)` now names
   a replaced pair only if it exists. A test ties every chain's and tier's text to what the selection
   does.
2. **Counterfactual replay (harness).** Draws were matched by position and bound only. If a removed
   source had drawn, its outcome could silently pass to another source with the same bound, and the
   real duel's unused draws went unnoticed. `V3Counterfactual` now drops the removed sources' logged
   draws, gives every other source exactly its own outcome, and accepts the result only if the same
   draws recur. Otherwise the case is counted as not replayable and left out of the decisive rate.
   The synthetic content made no such draws, so earlier synthetic numbers were unaffected; real
   content with random synergies or magic would have been.
3. **Report clarity.** The report now has:
   - a "not applied" column;
   - the share base of chains replacing pairs;
   - the count of not-replayable counterfactuals;
   - a "Reading the numbers" note: what is decisive; associations are not causal effects.

**Documented:**
- the publication gate for E4: an `expansion-1` ruleset must pass `validateComplete` before it loads;
- the counterfactual limits and the arithmetic of the set count (`docs/simulation.md`).
