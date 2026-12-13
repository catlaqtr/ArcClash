# E7 — Advanced CPU opponents: implementation plan

> Status: **completed and approved by the owner on 2026-12-13** (specification 0.1 E7-A1 to E7-A5;
> owner authorization 2026-12-12; implemented on `feature/e7-advanced-cpu`, refined 2026-12-13;
> pull request into `main`, not merged). Result: section "Result" at the end. Sources:
> expansion specification 12 (12.1–12.6), roadmap E7, ADR-0003, ADR-0005 (Q-5, Q-19), the E7/E10
> review backlogs of the four content waves, and the owner's E7 brief (difficulty ladder,
> personalities, 24 decks, fairness, versioning, interface, performance, evaluation). Routine
> engineering decisions are made here and listed in "Decisions"; nothing in this plan changes
> approved gameplay, content or architecture.

## Scope

**In:**
- the five difficulties and the six personalities as one production strategy family `cpu2`, for
  contract-v3 matches (development packs; the complete collection `dev-e5-wave4` is the reference);
- the 24 CPU decks, one per approved partnership, as data of `dev-e5-wave4`;
- choosing or randomizing difficulty, personality and CPU deck at development match creation, pinned
  per match;
- the information boundary of ADR-0005 in code and tests;
- golden decisions, latency benchmarks, and a reproducible evaluation suite with a report.

**Out** (unchanged):
- `prototype-1` and `prototype-2` with `weighted-v1`;
- `dev-basic-v3` (the E4 development CPU) for the matches that pinned it;
- published rulesets;
- Championship, Draft Arena and later milestones;
- balance changes: findings go to the E10 backlog.

## Architecture

### Pure domain: `game.v3.cpu.ladder`

The package holds no Spring, JPA or web types.

| Type | Role |
|---|---|
| `CpuDifficulty`, `CpuPersonality`, `PersonalityProfile` | the ladder and the weight profiles |
| `LadderStrategyId` | `cpu2-<difficulty>-<personality>`, for example `cpu2-expert-tactical` (at most 26 characters, within the 40-character column); `parse` for pinned ids |
| `CpuPlayer` | the decision interface: draft pick, magic selection, event choice, duel commitment; each takes its view and the injected `RandomSource` |
| `PublicKnowledge` | the pinned ruleset (the public collection) and its synergy catalog |
| `CpuDraftView`, `CpuMagicView`, `CpuSetState`, `CpuDuelView`, `CpuEventView` | the CPU's own private state plus public and revealed information; no field can hold an opponent's deck, offer, pick, roster, magic selection or pending submission |
| `RevealedDuel` | one resolved duel as both players saw it: event, the opponent's fighter, submitted and final stance, magic, result, and the synergies that visibly applied to the opponent |
| `ActionSpace` | every legal own commitment (faction rule 8.2; certain event suppression, Q-25) |
| `DuelEvaluator` | resolves a hypothetical duel with the real `DuelEngineV3` and `SynergyEngine` |
| `OpponentModel` | candidate fighters from the public collection weighted by revealed factions and partnerships; stance tendencies (counts with a prior, plus per-fighter fit); a magic usage rate; sampling of opponent actions and hidden rosters, from public information only |
| `Planner` components | `Drafting`, `MagicPlanning`, `EventPlanning`, `DuelPlanning`, `Lookahead` (Expert), `MixedStance` |
| `LadderCpu` | composes the components by difficulty and applies the personality |

### Application: `CpuTurns`

`CpuTurns` stays the only place that builds CPU views. For `cpu2-*` matches it reads:
- the CPU's own rows;
- the pinned ruleset;
- the public event and event offers;
- the score;
- the opponent's resolved submissions and stored resolutions (revealed actions and visible synergy steps).

Matches pinned to `dev-basic-v3` keep the unchanged `DevelopmentCpu` path.

## Difficulty algorithms

Every difficulty sees exactly the same information; only the reasoning differs (spec 12.1).

| Difficulty | Draft | Magic selection | Event choice | Duel commitment |
|---|---|---|---|---|
| Beginner | random, mildly weighted by stat total | random, mildly preferring usable cards | random | weighted-random fighter; the strongest stance 60%, else random; magic about 20% of the time when usable |
| Easy | highest stat total, then peak stat | the two most usable cards | the option that most raises its best own Duel Power | maximizes own Duel Power against a neutral opponent (engine, no counter); uses magic whenever it adds power |
| Normal | stats + synergy potential (tiers, partnerships, pairs and chains reachable from its own deck) + ability strength + stance coverage | engine-estimated gain for its roster, compatibility, variety | evaluates both events against plausible opponents | every legal action against the K most plausible public opponent fighters × uniform stances (engine); next-duel battle-order value; magic timing by score and remaining duels |
| Hard | Normal plus the probability of completing tiers and chains from its own never-offered cards | Normal plus a cover for the opponent's revealed factions | evaluates each event's best own actions against the modelled opponents under it | `OpponentModel`: the 10 most plausible public opponent fighters (weighted by revealed factions and partnerships), each in all three stances weighted by the revealed tendencies (how often the opponent played its fighter's peak stance, and its stance habits), on a simple roster; every own action scored on the real engine by weighted win probability and margin; pair and chain planning over the remaining fighters; hold-or-spend magic value; tactical interactions through the real engine; softmax mixing |
| Expert | as Hard (an engine estimate of candidate rosters was measured and gave no gain, so it was removed) | Hard | Hard | Hard's scoring against the 20 most plausible opponent fighters, then a shortlist of 5 fighter-and-magic candidates and a lookahead: 16 sampled hidden opponent worlds (roster and magic consistent with what was revealed, drawn from the public collection with a focus faction) × play-outs of the rest of the set with fast policies; the play-out set-win rate adjusts Hard's utility (weight 0.6); the stance is mixed (blend of the best response to the model, trust 0.6 rising 0.05 per observed duel to 0.9, and an approximate equilibrium of the 3×3 stance game) |

### Budgets

Budgets are fixed counts, never wall-clock time (spec 12.4): `Budget.STANDARD` = 6 Normal
representatives, 10 Hard and 20 Expert modelled fighters, 12 event samples, a shortlist of 5, 16
worlds and 64 equilibrium steps. A budget caps the candidates, opponent samples, worlds and rollout
length. When a cap is reached, the remaining candidates keep
their heuristic order: this is the deterministic fallback. A final legality check replaces any
illegal choice with Easy's choice; it is a defensive check and is never expected to trigger.

## Personalities (`PersonalityProfile`)

A personality is a weight profile over the same scoring: stance biases; magic-category tilts
(enhancement, strike, curse, theft for offence; protection, negation for defence; stance for
tactics); synergy and chain weight; amplification; risk (variance of the outcome); event-category
tilts (high-risk, faction, special); magic eagerness; softmax temperature. Adaptive starts from a
balanced profile and moves towards the counter of the opponent's revealed tendencies. Personality
terms are bounded, so they change the style and never the tier. No personality is fully
deterministic: every difficulty samples among near-equal options with the personality's temperature.

## CPU decks

There are 24 decks, one per partnership of `PartnershipMap.EXPANSION_1`.
- **Data:** `content/development/dev-e5-wave4/cpu-decks.json`. The file is not part of the ruleset,
  so the content hash `fd2e747e0752` is unchanged.
- **Per deck:** id, name, theme, the two primary factions, archetype, suggested personality, the 21
  characters and 8 magic cards, and the documented strengths, weaknesses, combinations, magic
  compatibility, pairs and chains.
- **Validation:** each deck is checked by `ContentValidator.validateDeck`. A test checks that every
  faction is primary in exactly four decks.
- **Documentation:** `docs/expansion/content/cpu-decks.md` is generated by a test and must not be
  edited by hand.
- **Pinning:** the deck is pinned as the CPU's deck snapshot at match creation, so editing a deck
  never changes an existing match.

## Persistence and API

- **Migration `V8__cpu_opponent_configuration.sql`** (additive) adds three nullable columns to
  `match_participants`: `cpu_deck_id`, `cpu_deck_randomized` and `cpu_personality_randomized`. Old
  rows keep `NULL`.
- **Request:** `POST /api/matches` accepts an optional `cpu` object `{difficulty, personality |
  "random", deck | "random"}` for development matches. Without it, a development match keeps
  `dev-basic-v3` and the pack's ready deck, so existing clients are unaffected.
  - Randomized choices come from the injected `RandomSource` and are pinned.
  - An idempotent replay with a different `cpu` body is `idempotency-key-reused`.
- **Response:** `GET /api/development/content` lists, per pack, its CPU decks (public metadata
  without card lists) and the difficulties and personalities with their descriptions.
- **Match views:** views carry `opponent`: the difficulty, plus the personality and deck when the
  player chose them. A randomized personality or deck stays "random" until the match is complete.
  The CPU's roster, magic and pending choices are never shown.

## Interface

- The "New development match" dialog gains an opponent section with five difficulty cards, six
  personalities plus Random, and the 24 decks plus Random, each with its description and archetype.
- The match screen shows the opponent's configuration.
- The existing visual identity and responsive layout are kept.

## Tests

- **Information boundary:**
  - a reflection test on the view types (whitelisted fields, no opponent private types);
  - a source test that only `CpuTurns` constructs the views;
  - behavioural tests: two matches that differ only in the human's private data give identical views
    and decisions, for every difficulty;
  - Expert's sampler receives only `PublicKnowledge` and revealed data, by type;
  - the CPU still commits when the duel opens.
- **Legality:** every decision of every one of the 30 strategy ids across many random states, and
  complete matches for every difficulty and personality.
- **Determinism:** the same seed and an equal view give an equal decision. Golden decisions per
  strategy id are recorded once and never regenerated.
- **Persistence:** pinning of the strategy, deck and randomization flags; replay; historical
  `dev-basic-v3` matches unchanged; development content isolation.
- **Performance:** `CpuLatencyBenchmark` (opt-in) measures p50 and p95 per difficulty over the
  decision states of real simulated sets, complex and late-set states included;
  `CpuTurnsLatencyBenchmark` times the `CpuTurns` path from stored match rows at duel 1.
- **Evaluation suite:** `CpuLadderSimulation` (opt-in, seeded, mirrored seats and decks) produces:
  - the ladder matrix;
  - Normal against `v3-greedy-power`, a test-only contract-v3 reference with the semantics of the
    prototype `greedy-power`;
  - every difficulty against `v3-random`, `v3-greedy`, `v3-synergy` and `dev-basic-v3`;
  - the ladder per personality;
  - personality style metrics (stance shares, magic timing, event-category choice, synergy use, the
    variance of choices);
  - all 24 decks and 12 factions;
  - draft quality, counter prediction, sequencing, magic timing, event selection and pair and chain
    use;
  - cluster-robust 95% intervals throughout (the seed is the cluster);
  - a revisit of the E7/E10 backlog concerns with the complete collection.

  The report is committed under `docs/expansion/cpu/`.
- **Frontend and Playwright:** the opponent form and the opponent display; a complete development
  match against every difficulty.

## Order of work

1. Domain: ids, profiles, views, action space, evaluator, opponent model, the five planners; unit
   tests.
2. CPU decks: data, loader, validation, generated sheet.
3. Persistence and application: V8, creation with the `cpu` option, `CpuTurns`, views; integration
   tests.
4. Frontend: the creation form, the opponent display, tests.
5. Evaluation, latency, golden decisions, reports.
6. Documentation (API, ADR-0010, simulation, STATUS, roadmap) and verification; a Docker rebuild
   that keeps the data; local commits.

## Decisions (engineering, within the approved scope)

| # | Decision | Reason |
|---|---|---|
| E7-D1 | The ladder serves contract-v3 matches; `weighted-v1` and `dev-basic-v3` stay for their matches | spec 12.4: old matches keep their pinned strategy; prototype content is out of scope |
| E7-D2 | Strategy ids `cpu2-<difficulty>-<personality>` | spec 12.4 example; one version token for the generation |
| E7-D3 | A development match without a `cpu` option keeps `dev-basic-v3` and the ready deck | API compatibility; the interface always sends a choice |
| E7-D4 | The CPU decks are pack data beside the ruleset (`cpu-decks.json`), only for packs that contain every faction | the ruleset hash stays; the decks are content subject to approval |
| E7-D5 | A randomized personality or deck is shown as "random" until the match ends | the deck list is private (ADR-0005); revealing a random deck would reveal 21 cards |
| E7-D6 | The CPU's random choices and its search draw from the match's injected `RandomSource`; the evaluation seeds of one decision are drawn once, so every candidate action is compared under the same draws | reproducibility and lower variance |
| E7-D7 | A single-threaded search with fixed budgets | determinism; the CPU decides inside the command transaction (spec 12.4) |
| E7-D8 | `v3-greedy-power` (test-only) is the "greedy-power" reference for contract v3 | spec 12.6 names `greedy-power`, which exists only for contract v2 |
| E7-D9 | When the player picks a specific CPU deck, the player knows that deck; the CPU still never knows the player's deck | the player's own choice; the information boundary binds the CPU |
| E7-D10 | Expert drafts as Hard | an engine estimate of candidate rosters was implemented and measured without gain, so it was removed (simpler, faster) |
| E7-D11 | Expert scores against 20 modelled opponent fighters (Hard 10) before its lookahead | the largest measured lever in the first tuning (Expert against Hard 52.2% ± 2.3, not separated); lookahead weight, stance trust and more worlds made no measurable difference |
| E7-D13 | Expert's modelled opponents also commit magic (2 sampled public cards sharing the opponent's public chance of magic) and their fighters are weighted towards the event's favourites (event focus 0.15) | refinement round 2026-12-13 ([expert-refinement.md](../expansion/cpu/expert-refinement.md)): one candidate, chosen on tuning seeds, evaluated once on independent seeds: against Hard 55.5% ± 2.2 (old Expert 51.1% ± 2.3), paired +4.4 ± 2.4 points; confirmed afterwards as a modest gain (pooled +2.4 ± 1.7 points against Hard, 51.9% ± 1.3 head-to-head; Expert against Hard separated in 5 of 6 personalities on the matrix seeds, Tactical not). The cpu2-expert golden lines were re-recorded once, before the merge; cpu2 is frozen from E7's approval |
| E7-D12 | A randomly drawn personality hides `strategy` too until the match ends | the strategy id contains the personality |

## Result (2026-12-12)

Implemented as planned, with decisions E7-D10 to E7-D12. Measurements, algorithms and personality
profiles: `docs/expansion/cpu/README.md` (summary), `evaluation.md`, `latency.md`,
`latency-cputurns.md`, `latency-http.md`. The decks are in `docs/expansion/content/cpu-decks.md`.

- **Ladder:** at first every step was separated in simulation except Expert against Hard (52.2% ±
  2.3, Adaptive). After the refinement round (2026-12-13, E7-D13), every Adaptive step is
  separated: Expert against Hard is 52.3% ± 2.3, only just, and Expert against Normal 60.9% ± 2.5.
  Expert against Hard is separated in five of six personalities; Tactical (51.1% ± 2.3) is not.
  The paired estimate of the refinement is +2.4 ± 1.7 points against Hard. Normal beats
  `v3-greedy-power` (57.1% ± 2.7).
- **Latency:** every p95 target is met (2026-12-13, after the refinement; that day's machine was
  about 1.65× slower). Expert p95 is 98.7 ms over all decisions and 114 ms over duel commitments,
  at most 186 ms (target 300 ms). The HTTP figures are in `latency-http.md`.
- **Owner decisions (2026-12-13, specification 0.1 E7-A1 to E7-A5):**
  - E7 is approved;
  - the refined Expert stays, its modest edge accepted (Tactical not separated);
  - the 24 CPU decks are approved unchanged;
  - all 30 `cpu2` strategies are frozen, and later changes are new strategy versions;
  - the backlog is preserved without rebalancing;
  - no further Expert optimization and no `cpu3` now.
