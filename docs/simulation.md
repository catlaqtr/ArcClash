# Balance Simulation

A test-scope harness plays complete CPU-versus-CPU Quick Duels through the real rules domain and
*measures* how the content performs.

- It never changes rules or content. Results are recorded as potential balance problems for the
  owner to decide on.
- The current baseline: [`docs/balance/prototype-2-baseline.md`](balance/prototype-2-baseline.md).
- The approved plan: [`docs/plans/balance-simulation.md`](plans/balance-simulation.md).
- Two harnesses share the seed streams, the estimator and the metric store:
  - the **prototype harness** (below), for the playable contract-v2 rulesets;
  - **harness v2** ([below](#harness-v2-contract-v3-and-the-synergy-engine)), for contract v3 and the
    expansion synergy rules on synthetic content (E3).

## Running it

The normal build includes only a small smoke run. Large runs are opt-in. No Docker or database is
needed.

```bash
cd backend
./mvnw test -Dtest=BalanceBaselineSimulation -Dsimulation.seeds=10000 -Djacoco.skip=true
```

| Property | Meaning | Default |
|---|---|---|
| `simulation.seeds` | Seeds per pairing. Required: the run is skipped without it | — |
| `simulation.masterSeed` | Master seed for all random streams; another value draws an independent sample | `20261203` |

**Output:** in `backend/target/simulation/baseline/`. Generated files are never committed.
- `report.md`: the readable report (flags, head-to-head, one section per self-play strategy).
- `metrics.json`: every ratio with its interval, moments, counts and maxima, per pairing.

**Determinism:** the same seed count and master seed always produce byte-identical files,
sequentially or in parallel.

**Runtime:** 10,000 seeds (180,000 games) take about 40 seconds on 4 cores. `-Djacoco.skip=true`
turns off the coverage agent, which slows the run about ninefold and does not change the output.

**What runs where:**
- `./mvnw verify` runs `SimulationSmokeTest`: 12 seeds, 216 games, with every invariant and the
  reconstruction check active. It never asserts balance numbers.

### Content waves (E5): `Wave1Simulation`

The same harness on a real proposed wave, the development pack `dev-e5-wave1` (opt-in, measurement
only):

```bash
cd backend
./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Djacoco.skip=true
```

- Each seat world gets one deck archetype: the pack's `ready` deck, a partnership `duo` (Ninja–Pirate
  or Knight–Mage, 11 + 10 random cards of each), a non-partner `pair-duo`, a `quad` (6 + 5 + 5 + 5) or
  `random` (21 of the 60). `Wave1DeckPlanTest` checks every deck it builds is legal.
- The report adds per-card measures: per character the draft and play counts, duel win rate, set
  win rate when drafted, how often its ability *acted* (changed something in the log, including a
  shield or lock that met an effect) and how often it was *decisive* (the winner changes without the
  ability, `V3Counterfactual.withoutAbility`, same limits as above); per magic card its decisive
  rate; win rates per strength class, stat total and submitted stance.
- Output: `backend/target/simulation/wave1/report.md` and `metrics.json` (2,000 seeds, 36,000 sets,
  take about 15 seconds). The report's header says the content is a provisional proposal.
- The bots draft and play by simple rules (random, stat-greedy, synergy-seeking). Their results flag
  cards and combinations for **human playtesting**; they never decide content on their own.
- It also runs unit tests for the estimator, the collector, the strategies and the match loop.
- **Balance experiments** (measurement only): `-Dsimulation.wave1.base=baseline` runs the frozen
  first proposal `src/test/resources/content/wave1-baseline-1/` (content hash pinned by
  `Wave1BaselineTest`) instead of the pack, and `-Dsimulation.wave1.experiments=R1;T3+CF2;...` adds
  one run per experiment: `Wave1Variants` rewrites content values in memory (variants joined by `+`
  apply left to right), and every run uses the same decks, seeds and strategies. Output per run in
  `target/simulation/wave1/experiments/<run>/` and the side-by-side `comparison.md`
  (`Wave1Comparison`: pooled and per-strategy faction, roster-profile, deck, synergy, chain-activation,
  character and magic measures, each with a 95% interval and its sample size). Results:
  `docs/expansion/content/wave-1/balance-experiments.md`. `I1` is the approved balance iteration 1,
  so `-Dsimulation.wave1.base=baseline -Dsimulation.wave1.experiments=I1` reproduces the current
  pack; `Wave1BaselineTest` checks that the pack equals the baseline with `I1`.

### Content wave 2: `Wave2Simulation`

The same harness and measures on the cumulative Wave 2 pack `dev-e5-wave2` (eight factions,
approved development content since 2026-12-12; opt-in, measurement only):

```bash
cd backend
./mvnw test -Dtest=Wave2Simulation -Dsimulation.wave2.seeds=2000 -Djacoco.skip=true
```

- Deck archetypes as in Wave 1 over 120 cards: the pack's `ready` deck (the four new factions), a
  `duo` of one of the nine available partnerships, a non-partner `pair-duo`, a `quad` of four random
  factions and `random` (21 of the 120). Master seed 20261211.
- Output: `backend/target/simulation/wave2/report.md` and `metrics.json`. The committed reports and
  the comparison with the Wave 1 rerun are in `docs/expansion/content/wave-2/simulation/` and
  `simulation-findings.md`.

### Content wave 3: `Wave3Simulation`

The same harness and measures on the cumulative Wave 3 pack `dev-e5-wave3` (all twelve factions,
approved development content since 2026-12-12; opt-in, measurement only):

```bash
cd backend
./mvnw test -Dtest=Wave3Simulation -Dsimulation.wave3.seeds=2000 -Djacoco.skip=true
```

- Deck archetypes as in Wave 2 over 180 cards: the pack's `ready` deck (the four new factions), a
  `duo` of one of the 24 partnerships, a non-partner `pair-duo`, a `quad` of four random factions
  and `random` (21 of the 180). Master seed 20261211, as for Wave 2, so the committed Wave 2 report
  is the reference.
- An ability *acted* (`V3Collector.abilityActed`) also when its redirect turned an effect or it
  removed event effects from its fighter (Wave 3 is the first content with either).
- Output: `backend/target/simulation/wave3/report.md` and `metrics.json`. The committed reports
  (first proposal, first refinement, final) and the comparison with Wave 2 are in
  `docs/expansion/content/wave-3/simulation/` and `simulation-findings.md`.

### Content wave 4: `Wave4Simulation`

The same harness on the cumulative Wave 4 pack `dev-e5-wave4` (the complete collection; approved
development content since 2026-12-12; opt-in, measurement only):

```bash
cd backend
./mvnw test -Dtest=Wave4Simulation -Dsimulation.wave4.seeds=2000 -Djacoco.skip=true
```

- Deck archetypes as in Wave 3, but every archetype draws its universal magic from all 24
  universal cards (`Wave1Simulation.deck` with a universal pool; the Wave 1 to 3 plans keep the 8
  retained ones), and the ready deck is *Crusade Arsenal*. Master seed 20261211.
- Event measures (added to `V3Collector` in this wave, reported for every pack): per event and
  event category the chooser's (previous loser's) duel win rate, the rate at which the fighter with
  the higher printed stat total wins, the margin, the favoured faction's win rate under its own
  faction event and the activation of event-conditioned abilities; the duel-1 winner's set win rate
  (deliberate-loss check), the counter bonus of countering fighters and the highest winner's Duel
  Power under each event (where the measured extremes happened).
- Output: `backend/target/simulation/wave4/report.md` and `metrics.json`. The committed reports
  (first proposal, refined proposal and the Wave 3 pack rerun with the event measures) are in
  `docs/expansion/content/wave-4/simulation/`, the comparison in `simulation-findings.md`.

### CPU opponents (E7): `CpuLadderSimulation` and the latency benchmarks

The E7 evaluation suite measures the CPU ladder (ADR-0010) on `dev-e5-wave4`. It is opt-in and
measurement only: its results are never a reason to change content or the pinned `cpu2` strategies.
E7 is approved (owner, 2026-12-13): the 30 `cpu2` strategies are frozen, and a behavioural change is
a new strategy version (specification 12.4). Every run here uses seeded random sources and is
reproducible. A production match is not replayable from a seed: it uses the server's secure random
source and stores every decision instead.

```bash
cd backend
./mvnw test -Dtest=CpuLadderSimulation -Dsimulation.cpu.seeds=500 -Djacoco.skip=true
./mvnw test "-Dtest=CpuLatencyBenchmark,CpuTurnsLatencyBenchmark" -Dsimulation.cpu.latency=40 -Djacoco.skip=true
```

- **Seats and decks:** both seats play one of the 24 CPU decks, drawn per draft world. Each seed
  plays both draft worlds with both seat assignments (4 sets; 2 in self-play), so seat, initial
  marker, deck and draft luck cancel out between the two strategies (common random numbers).
- **Intervals:** cluster-robust 95% intervals with the seed as the cluster. A matchup counts as
  separated only when its whole interval is on one side of 50%. Master seed 2026121207
  (`-Dsimulation.masterSeed`).
- **Matches:**
  - the ladder: each difficulty against the one below, plus Expert against Normal and Hard
    against Easy, with the Adaptive personality;
  - every difficulty against `dev-basic-v3`, `v3-random`, `v3-greedy`, `v3-synergy` and
    `v3-greedy-power`;
  - the ladder in each other personality;
  - each personality at Hard against `v3-greedy-power` (style measures);
  - Hard Adaptive self-play (seats, decks, factions, archetypes and the E7/E10 backlog concerns).
- **`v3-greedy-power`** (test-only, `GreedyPowerV3`, decision E7-D8) is the contract-v3
  counterpart of the prototype `greedy-power`. It maximizes its mean Duel Power margin against a
  typical 6/6/6 opponent in each stance, without modelling the opponent.
- **`-Dsimulation.cpu.only=<regex>`** runs only the matches whose label matches, without writing
  the report. A reproducibility check replays the first match and requires identical sums.
- **Output:** `backend/target/simulation/cpu/report.md`. The latency benchmarks write
  `latency.md` (every decision of complete sets, single-threaded after a warm-up) and
  `latency-cputurns.md` (the `CpuTurns` path from stored match rows at duel 1). The committed
  results are in `docs/expansion/cpu/`.
- **Golden decisions:** `LadderGoldenDecisionsTest` (part of `verify`) replays 240 complete sets of
  the 30 `cpu2` strategies against `golden/cpu2-dev-e5-wave4-decisions.txt`. The file was recorded
  once with `-Darcclash.cpu2golden.write=true`, which only creates a missing file. Never
  regenerate it: a mismatch means a pinned strategy changed. (Its Expert lines were re-recorded
  once, before E7's approval, for the owner's refinement round: E7-D13, recorded as the exception in
  E7-A3. Since the approval the file is frozen.)
- **Expert refinement experiment** (`ExpertRefinementExperiment`, opt-in): compares Expert variants
  (`ExpertVariants`, test-only fixed budgets) with a baseline variant against Hard, paired by
  seed, plus each variant head-to-head against the baseline:
  `./mvnw test -Dtest=ExpertRefinementExperiment -Dsimulation.expert.seeds=250
  -Dsimulation.expert.master=7001 "-Dsimulation.expert.variants=M,ME" -Djacoco.skip=true`
  → `target/simulation/cpu/expert-<master>.md`. Master seed 7001 was used for tuning and
  2026121301 for the one evaluation run (`docs/expansion/cpu/expert-refinement.md`). Do not reuse
  either for a new selection. The experiment is closed: `cpu2` is frozen, so a future candidate can
  only become a new strategy version.

## How it works

Code: `backend/src/test/java/com/arcclash/backend/simulation/`.

| Class | Role |
|---|---|
| `SimulatedQuickDuel` | Plays one Quick Duel with the real `DraftSystem`, `MagicSelection`, `EventRules`, `MatchDuelCoordinator` and `DuelEngine`, in the server's order. It records each duel and its counterfactual re-resolutions |
| `SeatContexts` | Builds CPU decision contexts from own and public information only, like `CpuTurns` (ADR-0003) |
| `MatchInvariants` | Checks the locked rules on every simulated match |
| `SeedWorld`, `SimulationRunner` | Seed streams, mirrored rotation, and parallel runs over seeds |
| `RandomLegalStrategy`, `GreedyPowerStrategy` | Test-only baseline strategies, next to the production `weighted-v1` |
| `MetricsCollector`, `Metrics`, `Estimate` | Metrics per seed (cluster) and paired confidence intervals |
| `SimulationReport` | `report.md`, `metrics.json` and the heuristic flags |

**Content:**
- The run uses `StarterContent.PROTOTYPE_2`.
- To measure another ruleset, add it to the `Config` in `BalanceBaselineSimulation`. Rulesets and
  decks are never edited (ADR-0004).

**Seeds and pairing:**
- Each seed derives independent SplitMix64 streams: two private worlds (draft offers and decision
  randomness) plus shared event, priority-marker and engine streams.
- Self-play plays each seed twice with the worlds swapped between the seats.
- Cross-play plays each seed four times (every strategy in every seat with every world).

## Reading the report

**Intervals:**
- **Notation:** `57.1% [56.6, 57.6] (n = 28632)` is an estimate, a 95% interval, and the number of
  trials.
- **Clusters:** a seed is a cluster. Its games and duels are correlated, so the interval comes from
  the cluster-robust variance: a Wilson interval on trials ÷ design effect.
- **What `n` counts:** trials, not independent observations.

**Terms:**

| Term | Meaning |
|---|---|
| Duel win rate | Wins ÷ duels in which the character, faction or card was played (or the stance was used) |
| Set win when drafted | Sets won ÷ sets in which the character was drafted |
| Decisive | The side won and would have lost if the item were removed. The same duel is re-resolved with the same fighters, stances and recorded randomness. For events: the winner changes without the event |
| Swing | Change in the side's Duel Power margin (own minus opponent) caused by the item |
| Own-effect boost | Own final power minus own final power without every effect the side controls (synergies, magic, abilities) |
| Counter decisive | The winner countered, and without the counter bonus would not have had more power than the loser |
| Archetype | A fighter's highest stat, or *balanced* when the highest value is shared |

**Flags** (*potential* balance problems):
- **Heuristics, not targets:** the thresholds are reporting heuristics, defined in
  `SimulationReport`.
- **Interval and size:** a rate is flagged only if its interval excludes the neutral value **and**
  the deviation is practically large:
  - characters by 5 points;
  - factions by 3;
  - seat one and the marker by 2;
  - magic, events and synergies by 10 points from the median of their peers;
  - stacking: own boosts of 10+ in at least 1% of fighter-duels;
  - `weighted-v1` card selection below 5%.
- **Minimum sample:** at least 100 trials.
- **Most robust:** findings that appear in every self-play strategy are listed first.

**Caveats:**
- The strategies are bots: they do not predict hidden choices. Prediction-based content is
  probably undervalued.
- "When played" rates are associations: strategies choose when to play a card.
- Counterfactuals keep the decisions fixed.

## Harness v2: contract v3 and the synergy engine

Added in E3 (specification 17.3). It plays one-set Quick Duels of a contract-v3 ruleset:
- the draft (five picks from three never-offered cards of the own 21-card deck);
- the selection of two of eight magic cards;
- a random first event, then the previous loser choosing one of two events (never the one just
  active).

Each duel, both seats commit, then `SynergyEngine` selects each side's synergies from its own roster
and history and `DuelEngineV3` resolves; `DuelSet` keeps the score and the priority marker. The
harness sequences the real rules and checks every submission; it never computes a duel itself.

**Synthetic content only.** Until the first real content wave exists it runs on
`SyntheticExpansion` (test scope): all twelve factions, the approved partnership map, every tier,
partnership side, pair and chain. Its outcomes exercise the rules and the harness. **They are not
evidence about the balance of the final game**, and the report says so at the top.

```bash
cd backend
./mvnw test -Dtest=ExpansionSimulation -Dsimulation.v3.seeds=2000 -Djacoco.skip=true
```

| Property | Meaning | Default |
|---|---|---|
| `simulation.v3.seeds` | Seeds per pairing. Required: the run is skipped without it | — |
| `simulation.masterSeed` | Master seed for all random streams | `20261207` |
| `simulation.v3.decks` | Factions of one fixed deck for every seat, comma-separated, at least two (for example `Ninja,Pirate`) | a random archetype per seat world: duo, trio, quad or spread |

**Output:** `backend/target/simulation/v3/report.md` and `metrics.json`; the same settings always give
byte-identical files. 1,000 seeds (18,000 sets) take under 10 seconds.

**How many sets.** A set is one Quick Duel. Three strategies make six pairings:
- three self-play pairings, 2 sets per seed each;
- three cross-play pairings, 4 sets per seed each.

That is 3 × 2 + 3 × 4 = 18 sets per seed, so 1,000 seeds give 18,000 sets (each pairing's 1,000 seeds
form its own sample).

**Strategies** (test-only measuring instruments, not CPU opponents):
- `v3-random`: uniformly random legal choices.
- `v3-greedy`: stat-greedy and synergy-blind.
- `v3-synergy`: drafts towards tiers and a partnership, plays the fighter with the strongest selected
  synergies (chains first), avoids events that suppress all synergies.

All three get only their own seat's state and public information (`V3Strategy.SeatView`). Pairings
and seat-world rotation are as in the prototype harness. A seat world carries its deck, so deck
effects and seat effects can be told apart.

**Measured per pairing:**
- seat and initial-marker win rates; tie-breaks;
- faction offer, draft, play and win rates; roster profiles; partnership eligibility; deck
  archetypes;
- activation of every synergy type (selected, applied, suppressed, win rate); pairs versus chains,
  and chains replacing their pair;
- stacking (synergies per fighter, applied effects, own sources);
- counter outcomes, reversed cycles;
- magic use, wins and suppression;
- events chosen and the chooser's results;
- Duel Power and margin distributions;
- counterfactual winners without the own synergies or magic (see below).

**Counterfactuals** (`V3Counterfactual`). For each side that had synergies (or committed magic), the
duel is resolved again without all of that side's synergies (or without its magic). It reuses the
same commitments and the duel's own random outcomes. Every draw is logged once with its source, so
the removed sources' draws are dropped and every other source gets exactly its own outcome. The
counterfactual is accepted only if it makes exactly those draws again.

*Decisive* means the winner changes. Limits to keep in mind when reading a balance report:
- **Not replayable:** a counterfactual that would need an outcome the duel never drew (for example
  a removed suppression lets an opposing random ability trigger) is not replayable. It is counted
  in the report and left out of the decisive rate, so that rate covers replayable duels only. On
  the synthetic content no synergy or magic draws randomly, so every counterfactual replays.
- **All together:** all of a side's synergies are removed together. The rate says nothing about one
  synergy alone, nor about how much power it added.
- **No re-decisions:** nobody re-decides. A player without the synergy might have chosen another
  fighter, stance or magic; the counterfactual does not model that.
- **Selection bias:** win rates *when committed* and *with a synergy* are associations. Strategies
  choose when to play them, so they are not causal effects.

**Invariants on every set** (`V3Invariants`):
- the locked draft, magic, event and scoring rules;
- each fighter once, win or lose; set-scoped history;
- the selection reproduced from the side's own data, and the engine given exactly those sources;
- at most one tier, partnership and battle-order synergy;
- a chain never together with its replaced pair;
- every selected synergy accounted for in the log;
- each duel resolving identically from the same inputs.

**In `./mvnw verify`:** `V3SimulationTest` covers:
- a smoke run of every pairing (10 seeds, 180 sets) with a report;
- identical reports sequentially and in parallel;
- rotation and deck plans;
- the information boundary of the strategies.

It never asserts balance numbers.

## Changing the harness

- **Content changes:** record why. A simulation result alone is never a reason to change content;
  the owner decides.
- **Historical comparisons:** keep metrics backward compatible, or note the change in the next
  baseline report.
- **Simulation-only code:** new strategies stay in test scope. `weighted-v1` is the production CPU
  and is not tuned here.
