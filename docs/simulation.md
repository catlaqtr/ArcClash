# Balance Simulation

A test-scope harness plays complete CPU-versus-CPU Quick Duels through the real rules domain and
*measures* how the content performs.

- It never changes rules or content. Results are recorded as potential balance problems for the
  owner to decide on.
- The current baseline: [`docs/balance/prototype-2-baseline.md`](balance/prototype-2-baseline.md).
- The approved plan: [`docs/plans/balance-simulation.md`](plans/balance-simulation.md).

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
- It also runs unit tests for the estimator, the collector, the strategies and the match loop.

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

## Changing the harness

- **Content changes:** record why. A simulation result alone is never a reason to change content;
  the owner decides.
- **Historical comparisons:** keep metrics backward compatible, or note the change in the next
  baseline report.
- **Simulation-only code:** new strategies stay in test scope. `weighted-v1` is the production CPU
  and is not tuned here.
