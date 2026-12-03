# ArcClash Plan: Lightweight Balance Simulation Harness

**Status (2026-12-03): approved by the owner; implemented on `feature/balance-simulation`** (baseline run committed as `docs/balance/prototype-2-baseline.md`).

This plan is the record of what was approved and how it is built. The final documentation is
`docs/simulation.md` (how to run and read it) and the committed baseline report
`docs/balance/prototype-2-baseline.md`.

**Objective:** *measure* gameplay of ruleset `prototype-2` with the real engine and the pinned
content.

**Owner constraints:**
- Change no card stats, synergy values, counter bonus, magic effects, event effects or rules
  because of the results. Potential balance problems are only recorded for later investigation.
- Keep the milestone small and focused: the playable frontend has priority.
- Normal CI stays lightweight. Large runs are opt-in.
- No external infrastructure, and no enormous raw datasets or generated output committed.

---

## 1. Owner decisions (2026-12-03)

| # | Decision |
|---|---|
| S-D1 | Commit a summarised, reproducible baseline report to the repository. It contains: ruleset version and source commit, seeds and sample sizes, strategies, methodology, statistics with confidence intervals, potential balance problems, limitations and interpretation, and reproduction instructions |
| S-D2 | Strategies: the existing `weighted-v1`, `random-legal` and `greedy-power`. These are enough for the baseline; no more sophisticated CPUs in this milestone |
| S-D3 | Use deterministic seeds, mirrored matchups and appropriate statistics, and account for paired observations in confidence intervals. Run the larger baseline and document it |

## 2. Shape

| Aspect | Decision |
|---|---|
| Where | Backend test scope: `backend/src/test/java/com/arcclash/backend/simulation/`. No production code, no new module, no new dependency |
| What it runs | The pure rules domain only (`game.*`): no Spring, database, HTTP or Docker |
| Engine and content | The real `DraftSystem`, `MagicSelection`, `EventRules`, `GameMatch` / `DuelSet`, `MatchDuelCoordinator`, `DuelEngine` and `SynergyRules`, with `StarterContent.PROTOTYPE_2` (ruleset `prototype-2` and the revised starter deck) |
| Output | JSON metrics and a Markdown report in `backend/target/simulation/` (not committed); a console summary |
| CI | A small smoke run inside the normal build checks rules, determinism and report generation, never balance thresholds. The large run is enabled only by `-Dsimulation.seeds=<n>` |

## 3. Match loop

`SimulatedQuickDuel` plays one Quick Duel in memory, in the same order as the server's
`MatchProgression`:
1. **Draft:** each seat drafts 5 picks from its own private 3-card offers.
2. **Magic:** each seat selects 2 of its 8 magic cards.
3. **Events:** duel 1 gets a random public event. After each non-final duel, the loser chooses 1 of
   2 offered events (never the previous one).
4. **Duels:** both seats commit secretly; `MatchDuelCoordinator` resolves the duel with the pinned
   ruleset, consumes fighters and magic, passes the priority marker, and ends the set at 3 wins.

**Information boundary (ADR-0003):**
- Each seat's decision contexts are built from that seat's own state and public information only:
  the public deck list, revealed fighters, stances and magic of resolved duels, the event offers and
  the score.
- This mirrors `CpuTurns`.
- A test checks that a seat's contexts do not change when the other seat's hidden state changes.

**Parity safeguards:**
- Every rule is executed by the real domain classes; the loop only sequences them.
- **Invariants are checked on every simulated match:**
  - 15 distinct offered cards, 5 picked, 10 rejected and 6 never offered per seat;
  - 2 magic cards selected, each used at most once, and at most one per duel;
  - each fighter plays once;
  - the event rules hold;
  - first to 3 wins;
  - the priority marker alternates.
- **Duel reconstruction:** the effect list the harness assembles for counterfactuals must reproduce
  the coordinator's resolution exactly, or the run fails.

## 4. Determinism, mirroring and statistics

**Random streams:** every seed derives independent streams with a SplitMix64 mix of
(master seed, seed index, stream id). Nearby `java.util.Random` seeds are correlated, so raw indexes
are never used as seeds.
- **Seat worlds X and Y** each have their own draft-offer stream and decision-randomness stream.
- **Shared streams:** events, the initial priority marker, and engine randomness.

**Full rotation per seed:**
- **Self-play (A vs A):** 2 games per seed, with the worlds swapped between seats.
- **Cross-play {A, B}:** 4 games per seed, covering every assignment of strategy and world to the
  two seats.
- So every strategy plays both seats with both worlds, which cancels seat effects and offer luck.

**Paired statistics:**
- One seed is one cluster. The games of a seed share their worlds, so they are not independent.
- Proportions are ratio estimates over clusters. The cluster-robust (linearised) variance gives a
  design effect, and the 95% interval is a Wilson score interval on the effective sample size
  (trials ÷ design effect). So correlated games and repeated plays inside one match are counted
  correctly, and small or extreme rates do not collapse to zero-width intervals.
  *(Implementation refinement: the plan first named a normal-approximation interval.)*
- Every accumulator holds only integer sums, so results do not depend on thread scheduling, and the
  runner can use all CPU cores.

**Samples:**
- Baseline: 10,000 seeds per pairing. That is 20,000 self-play and 40,000 cross-play matches per
  pairing, 180,000 matches in total.
- Configurable with `-Dsimulation.seeds` and `-Dsimulation.masterSeed`.

**Flagging:**
- A result is flagged as a *potential balance problem* only when its interval excludes the neutral
  value **and** the effect exceeds a stated practical threshold. The thresholds are reporting
  heuristics, not balance targets.
- Magic cards, events and synergies are compared with the median of their peers (synergies within
  roster tier I, tier II and battle order), not with an absolute threshold. Findings that hold in
  every self-play strategy are listed first. Each flag needs at least 100 trials.

## 5. Strategies

| Strategy | Scope | Behaviour |
|---|---|---|
| `weighted-v1` | Production, unchanged | The real CPU |
| `random-legal` | Test only | Uniformly random legal choices |
| `greedy-power` | Test only | Deterministic and opponent-agnostic: maximises its own expected Duel Power margin against a uniformly random opposing stance. Drafts by stat total, selects magic and events by expected own gain, and always spends magic when it helps |

## 6. Metrics

All metrics come from the engine's `DuelResolution` and its step log, plus *counterfactual*
re-resolutions of the same duel with one source removed: the event, a side's magic, a side's
synergies (together and each one alone), or every effect a side controls.

| Area | Measured |
|---|---|
| Characters | Offer rate; pick rate when offered; play rate when drafted; duel win rate when played; set win rate when drafted (confidence intervals) |
| Factions | Drafted-count distribution; win rate when played; synergy tier I/II activation |
| Stances | Submitted stance frequency by fighter archetype (highest stat); counter rate; win rate when countering; decisive counters |
| Magic | Selection, usage, duel number of use, win rate when used, mean Duel Power swing, decisive rate; Spell Shield block and waste rates and what it blocks; Mirror Curse swing |
| Synergies | Activation per duel (roster tier I/II, each battle order); mean swing; decisive rate |
| Events | Frequency (random duel 1 vs chosen); chooser win rate; per-event decisive rate |
| Duel Power | Final power distribution by final stance; winning-margin distribution |
| Stacking | Own-sourced Duel Power boost distribution (p50/p90/p99/max) and frequency of large stacks; maximum power seen |
| Tie-breaks | Tie rate; SPD-decided vs marker-decided; marker holder's win rate in ties and overall; initial holder's set win rate |
| Match shape | Duels per set; final score distribution; comeback rate after 0–2; first-duel winner's set win rate |
| Seats and strategies | Seat-one win rate (self-play, paired); head-to-head strategy win rates (cross-play, paired) |

## 7. Work breakdown

| # | Step | Tests |
|---|---|---|
| S1 | Match loop, seat contexts, random streams, invariants, reconstruction check | Invariants, same seed gives the same transcript, information boundary |
| S2 | `random-legal` and `greedy-power` | Legal decisions over many random states; greedy determinism |
| S3 | Clustered ratio estimator, metrics collector, counterfactuals | Estimator against hand-computed values; collector on constructed duels |
| S4 | Runner with full rotation and parallel seeds; JSON and Markdown report; smoke test | Report generated; results independent of thread count |
| S5 | Opt-in baseline run (10,000 seeds); `docs/balance/prototype-2-baseline.md`; `docs/simulation.md`; `docs/STATUS.md` | — |
