# Balance Baseline: Ruleset prototype-2

**Date:** 2026-12-03 · **Status:** measurement only.

Nothing in the game was changed because of these results: no rule, stat, synergy value, magic or
event effect, or counter bonus. Every finding below is a *potential* balance problem, recorded for
later investigation. All content values remain PROVISIONAL (see `docs/card-catalog.md`).

**Owner decision (2026-12-03):** P1–P9 stay recorded for later investigation. No gameplay value,
card stat, synergy, magic or event effect, counter bonus or CPU behaviour changes because of these
results for now. Balance is revisited after playing the game through the frontend.

How to run and read the simulation: [`docs/simulation.md`](../simulation.md). The approved plan:
[`docs/plans/balance-simulation.md`](../plans/balance-simulation.md).

---

## 1. Run identification

| Item | Value |
|---|---|
| Ruleset and content | `prototype-2`: `StarterContent.PROTOTYPE_2`, the ruleset plus the revised starter deck (21 characters, 8 magic cards, 5 battlefield events, 4 faction synergies, 4 battle-order synergies) |
| Game code and content | Identical to `main` at `c37f5e3` (merge of PR #8). The simulation branch adds test-scope code only |
| Harness source commit | `785ca08` on `feature/balance-simulation` |
| Master seed | `20261203` |
| Seeds | 10,000 per pairing |
| Pairings | 3 self-play (each strategy against itself) and 3 cross-play (each pair of strategies) |
| Games | 20,000 per self-play pairing; 40,000 per cross-play pairing; **180,000 Quick Duels** in total |
| Runtime | About 40 s on 4 cores (Java 21) with `-Djacoco.skip=true`; about 5.5 min with the coverage agent attached (identical output) |
| Output checksums (SHA-256) | `report.md` `237cbdf3d833100157051f1bd435bad75340772eacf166aac4ac6fd4eb214456`; `metrics.json` `22654a282cfe5160f961fb2096a385e8efc2e6c1ecd8c8bb3a55625ec96786d3`. Both were byte-identical in every verification run: four separate JVMs, including runs after a container restart |

The full generated report (about 33 KB) and the machine-readable metrics (about 0.5 MB) are not
committed. Section 8 regenerates them exactly.

## 2. Strategies

| Strategy | Where | Behaviour |
|---|---|---|
| `weighted-v1` | Production CPU, unchanged | Rule-based weighted heuristics with its own decision randomness; sees only its own and public information (ADR-0003) |
| `random-legal` | Test only | Every decision uniformly random among the legal options; in each duel, "no magic" and each available magic card are equally likely |
| `greedy-power` | Test only | Deterministic and opponent-agnostic. It drafts by stat total, selects magic and events by expected own gain, and in each duel picks the fighter, stance and magic with the highest expected Duel Power margin against a uniformly random opposing stance. Swaps and protection are worth nothing to it |

None of them models a skilled human. In particular, none predicts the opponent's hidden fighter,
stance or magic. Each strategy describes how content performs under one style of play.

## 3. Methodology

**Real engine:**
- Every match runs the real rules domain: `DraftSystem`, `MagicSelection`, `EventRules`,
  `GameMatch`/`DuelSet`, `MatchDuelCoordinator` and `DuelEngine`.
- The order is the server's `MatchProgression`: draft, magic selection, a random first event, then
  duels. After each non-final duel the loser chooses one of two offered events, until a seat has
  3 wins.
- The harness only sequences these calls. It contains no rule logic of its own.

**Checks on every one of the 180,000 matches** (a violation fails the run):
- 15 distinct cards offered, 5 picked, 10 rejected and 6 never offered per seat.
- Exactly 2 distinct magic cards, each used at most once, and at most one per duel.
- Each fighter plays at most once.
- The event chooser is the previous loser, and the previous event is never offered.
- The priority marker alternates.
- The score is consistent: first to 3 wins, with 3 to 5 duels.
- **Duel reconstruction:** the harness rebuilds every duel from the effects it collected, with the
  recorded engine randomness. The rebuilt resolution must equal the coordinator's exactly.

**Information boundary:**
- Decision contexts are built like the server's `CpuTurns`: from the seat's own state plus public
  and revealed information.
- A test checks that a seat's private decisions do not depend on the opponent.

**Random streams and mirrored pairing:**
- Each seed derives independent streams with SplitMix64.
- **Two private "worlds" X and Y:** each has its own draft offers and decision randomness.
- **Shared streams:** the event stream, the initial priority marker and the engine randomness.
- **Self-play:** each seed is played twice, with the worlds swapped between the seats.
- **Cross-play:** each seed is played four times, putting every strategy in every seat with every
  world.
- So seat, offer luck and event luck cancel out within each seed.
- A test confirms that mirrored self-play games without a tie-break are exact mirror images.

**Statistics (paired observations):**
- **Cluster:** one seed is one cluster. All games of a seed share its worlds, and a game contains
  several duels. So observations within a seed are correlated and never treated as independent.
- **Rates:** each rate is a ratio estimate (successes ÷ trials, summed over seeds).
- **Variance:** the cluster-robust (linearised) variance gives a *design effect*: the clustered
  variance divided by the binomial variance.
- **Intervals:** each 95% interval is a Wilson score interval on the *effective* sample size
  (trials ÷ design effect).
- **How the pairing shows in practice:**
  - Correlated duels widen the intervals.
  - Mirrored pairs narrow the seat-one interval: when the same world wins both mirrored games, the
    pair contributes exactly 50%.
- **Reading `n`:** the `n` shown next to an interval counts trials (games, duels or fighter-duels),
  not independent observations.
- **Accumulation:** all accumulators are integer sums, so parallel and sequential runs produce
  identical files.

**Counterfactuals:**
- Each duel is resolved again with one group of effects removed. The fighters, stances, priority
  holder and recorded engine randomness stay the same.
- The groups removed:
  - the event;
  - a side's magic card;
  - a side's synergies (together, and each synergy alone);
  - every effect a side controls.
- **Decisive:** the side won, and would have lost without the item. For events: the winner changes
  without the event.
- **Swing:** the change in the side's Duel Power margin (own power minus the opponent's).
- **Own-effect boost:** own final power minus own final power without own effects.
- **Counter decisive:** the winner countered, and without the +4 its power would not have exceeded
  the loser's.

**Flagging heuristics:** these are reporting heuristics, not balance targets. A result is flagged
only if its interval excludes the neutral value **and** the effect is practically large:

| Item | Flag condition |
|---|---|
| Character duel win rate | Deviates from 50% by at least 5 points |
| Faction duel win rate | Deviates from 50% by at least 3 points |
| Seat one or marker holder | Deviates from 50% by at least 2 points |
| Magic card, event, synergy | Its "decisive" interval lies at least 10 points from the median of its peers. Synergies are compared within roster tier I, tier II and battle order |
| Stacking | Own-effect boost of 10 or more Duel Power in at least 1% of fighter-duels |
| Selection | A card selected by `weighted-v1` in fewer than 5% of sets |

A flag also needs at least 100 trials. There is no multiple-comparison correction: the practical
thresholds and the cross-strategy consistency check carry that role.

## 4. Key results

Format: estimate [95% interval] (trials).

### 4.1 Fairness, match shape and head-to-head

| Measure | weighted-v1 | random-legal | greedy-power |
|---|---|---|---|
| Player one match win rate | 50.0% [49.8, 50.2] | 49.9% [49.8, 50.1] | 49.9% [49.5, 50.3] |
| Marker holder wins the duel | 51.1% [51.0, 51.2] | 50.5% [50.4, 50.5] | **59.4% [59.1, 59.6]** |
| Initial marker holder wins the set | 50.5% [50.3, 50.7] | 50.4% [50.2, 50.5] | **55.1% [54.8, 55.5]** |
| Duels decided by a tie-break | 7.8% [7.5, 8.0] | 6.6% [6.4, 6.9] | **23.7% [23.2, 24.1]** |
| … of which by the marker (not final SPD) | 27% | 15% | 78% |
| Final score 3-0 / 3-1 / 3-2 | 20.5% / 38.5% / 41.0% | 23.6% / 38.0% / 38.4% | 28.6% / 37.8% / 33.6% |
| Comeback after trailing 0–2 | 12.8% [11.9, 13.7] | 13.2% [12.3, 14.2] | 7.3% [6.7, 8.1] |
| First-duel winner wins the set | 67.7% [66.8, 68.6] | 68.8% [67.9, 69.7] | 67.9% [67.1, 68.6] |
| Event chooser (previous loser) wins the next duel | 53.6% [53.1, 54.2] | 50.8% [50.3, 51.4] | 50.8% [50.3, 51.3] |

Player one starts with the marker in 49.7% of games in every pairing, from the shared priority
stream.

| Cross-play (40,000 games each) | First strategy's match win rate |
|---|---|
| weighted-v1 vs random-legal | 90.0% [89.5, 90.4] |
| weighted-v1 vs greedy-power | 22.7% [22.2, 23.3] |
| random-legal vs greedy-power | 2.2% [2.0, 2.4] |

### 4.2 Factions and characters

**Faction duel win rate** (and share of picks when offered):

| Faction | weighted-v1 | random-legal | greedy-power |
|---|---|---|---|
| Ninja (6 cards) | 54.7% [54.4, 55.0] | 61.3% [60.8, 61.8] | 49.5% [49.3, 49.7] |
| Pirate | 48.8% [48.2, 49.4] | 47.6% [47.0, 48.2] | 59.9% [59.4, 60.5] |
| Knight | 45.8% [45.1, 46.4] | 47.3% [46.7, 47.9] | 36.5% [35.7, 37.3] |
| Mage | **37.5% [36.6, 38.5]** | **41.6% [41.0, 42.2]** | **40.8% [39.5, 42.1]** |

**Strong or weak in every strategy** (character duel win rate):

| Character | Stats (total) | weighted-v1 | random-legal | greedy-power |
|---|---|---|---|---|
| Mist Runner (Ninja) | 6/5/10 (21) | 63.7% | 64.6% | 57.1% |
| Tide Raider (Pirate) | 8/5/8 (21) | 56.2% | 58.4% | 68.7% |
| Reef Warden (Pirate) | 5/9/5 (19) | 35.8% | 40.5% | 35.8% |
| Star Sage (Mage) | 8/5/6 (19) | 31.4% | 40.7% | 30.0% |
| Rune Keeper (Mage) | 7/8/4 (19) | 27.6% | 41.5% | 20.2% |
| Frost Seer (Mage) | 6/7/6 (19) | 20.7% | 41.4% | 18.6% |

- **Other characters flagged with weighted-v1:**
  - strong: Shadow Blade 56.2% and Moon Veil 55.1%;
  - weak: Flame Weaver 35.1%, Sun Lancer 37.5%, Salt Scout 37.8% and Dawn Sentinel 44.6%.
- **Stat total drives results under random play.** Pooled random-legal duel win rate by stat total
  (n-weighted from the per-character rows; no interval):

  | Stat total | Win rate |
  |---|---|
  | 18 | 35.8% |
  | 19 | 40.9% |
  | 20 | 53.1% |
  | 21 | 63.0% |

  - Each point of total is worth about 9 points of win rate on average.
  - Ninja has four of the five 21-total cards, and six cards instead of five (D8).
  - Mage has totals 18–20 (mean 19.0).
- **Pick rates:**
  - weighted-v1 picks Ninja 52.7% of the time when offered, and Mage 17.5%.
  - 47.6% of its sets draft no Mage at all.

### 4.3 Stances and counters

| Measure | weighted-v1 | random-legal | greedy-power |
|---|---|---|---|
| Submitted ATK / DEF / SPD | 35.5% / 23.8% / 40.7% | 33.0% / 33.4% / 33.6% | 29.2% / 14.4% / 56.4% |
| Mean final power in final stance ATK / DEF / SPD | 33.0 / 33.0 / **34.6** | 30.2 / 29.4 / 28.9 | 38.7 / 36.4 / 38.2 |
| Duels with a counter bonus | 59.3% | 66.8% | 35.6% |
| Win rate when countering | 74.7% [74.2, 75.3] | 76.3% [75.8, 76.8] | 87.9% [87.4, 88.4] |
| Winner's counter was decisive | 41.6% [40.9, 42.3] | 40.3% [39.7, 41.0] | 57.0% [56.2, 57.8] |

Two observations:
- **Speed is the strongest stance in purposeful play.** It has the highest mean final power for
  weighted-v1, and greedy-power submits Speed 56.4% of the time.
- **Uniform stances make Speed the weakest.** Under random-legal play, Speed has the lowest mean
  power. So the Speed advantage comes from the SPD-boosting content around it (section 4.4), not
  from the stance itself.

### 4.4 Magic cards (weighted-v1 unless noted)

| Card | Selected | Win rate when used | Mean swing | Decisive | random-legal decisive |
|---|---|---|---:|---|---|
| Lightning Dash (+3 SPD) | 36.4% | 70.6% | +5.37 | **40.3% [39.3, 41.4]** | 27.7% |
| Flame Blade (+3 ATK) | 37.9% | 63.5% | +4.99 | 36.4% [35.4, 37.4] | 25.8% |
| Time Snare (opp. −3 SPD) | 29.2% | 63.2% | +4.20 | 33.7% [32.5, 34.9] | 25.7% |
| Iron Fortress (+3 DEF) | 22.4% | 58.0% | +4.58 | 30.3% [29.0, 31.7] | 25.9% |
| Weakening Curse (opp. −3 ATK) | 29.3% | 56.7% | +3.92 | 26.8% [25.7, 27.9] | 23.6% |
| Armor Shatter (opp. −3 DEF) | 29.1% | 52.9% | +3.46 | 23.4% [22.4, 24.5] | 24.4% |
| Mirror Curse (swap opp. ATK/DEF) | **4.4%** | 50.9% | +2.36 | 18.8% [16.1, 21.8] | **8.0%** (swing −0.07) |
| Spell Shield (negate one harmful effect) | 11.3% | 38.7% | +1.08 | **8.4% [7.3, 9.6]** | **5.3%** |

**Spell Shield:**
- It blocked an effect in only 27.3% [25.5, 29.3] of weighted-v1 uses (random-legal: 25.6%).
- It works only if the opponent commits a harmful card in the same duel.

**Lightning Dash vs Flame Blade:**
- Under random play the two cards are almost equal: 27.7% vs 25.8% decisive.
- With greedy-power they are also almost equal: 46.2% vs 46.7%.
- Lightning Dash's lead with weighted-v1 comes from combining it with SPD-peaked fighters and SPD
  synergies.

### 4.5 Synergies (weighted-v1)

**Activation:**
- A roster synergy is active in 72.9% of fighter-duels.
- A battle-order synergy is active in 38.5% of duels 2+.
- Ninja Pack II alone is active in 27.3% of fighter-duels (greedy-power: 48.6%).

**Effect of each synergy alone:**

| Group | Mean swing | Decisive |
|---|---|---|
| Tier I (+1) | +1.7 to +1.8 | 11.8–13.0% |
| Tier II | +2.9 to +3.6 | 20.7–26.0% |
| Battle order (+2) | +3.5 to +3.7 | 25.6–29.3% |

**Mage Circle:**
- Mage Circle II (+1 ATK and +1 DEF) decides 20.7% [16.2, 25.9], against 24–26% for the other
  tier IIs.
- Its mean swing is +2.86, against +3.4 to +3.6.
- With random-legal it is on par (18.6%).
- No synergy was flagged against its peer group.

### 4.6 Battlefield events (weighted-v1 unless noted)

| Event | Changes the duel winner | Mean absolute swing | random-legal |
|---|---|---:|---|
| Knight's Kingdom | 16.5% [15.7, 17.3] | 3.29 | 11.6% |
| Chaotic Battlefield | 15.8% [15.1, 16.6] | 3.15 | **25.9% [25.0, 26.9]** |
| Blood Moon | 8.1% [7.5, 8.7] | 0.97 | 5.4% |
| Wind Festival | 5.2% [4.8, 5.7] | 0.89 | 3.0% |
| Heavy Fog | 5.1% [4.7, 5.6] | 0.79 | 5.1% |

- The first-duel event is uniformly distributed (3,880–4,134 of 20,000 per event).
- Greedy-power losers almost never choose Heavy Fog (9 times in 61,009 choices): it lowers SPD on
  their speed-heavy rosters.

### 4.7 Duel Power and stacking

| Measure | weighted-v1 | random-legal | greedy-power |
|---|---|---|---|
| Final power p1 / p50 / p99 | 23 / 34 / 44 | 19 / 29 / 41 | 29 / 38 / 46 |
| Highest final power | 51 | 50 | 51 |
| Winning margin p10 / p50 / p90 | 1 / 4 / 10 | 1 / 4 / 10 | 0 / 2 / 6 |
| Own-effect boost p50 / p90 / p99 | 4 / 8 / 12 | 2 / 6 / 9 | 8 / 10 / 12 |
| Largest own-effect boost | **14** | **14** | **14** |
| Fighter-duels with an own boost ≥ 10 | **6.4% [6.3, 6.6]** | 0.7% [0.7, 0.8] | **29.5% [29.3, 29.8]** |

**Most frequent extreme stacks:**
- With weighted-v1:
  - Lightning Dash + Ninja Pack II (5,774);
  - Flame Blade + Pirate Crew I + Surprise Raid (960);
  - Flame Blade + Surprise Raid (851).
- With greedy-power: Lightning Dash + Ninja Pack II (26,656).

**The recorded stacking risk occurs:**
- The +14 case from design section 4.5 (tier II + battle order + a +3 magic card on the doubled
  stat) occurs with every strategy.
- Boosts of 10 or more are routine for greedy play.
- For comparison, the counter bonus is +4.

## 5. Potential balance problems (for later investigation)

Recorded only. Nothing was changed. Ordered by how consistently the evidence appears. The owner
decided on 2026-12-03 to revisit them after playing through the frontend (see the top of this
report).

| # | Observation | Evidence | Possible areas to investigate later (not decided) |
|---|---|---|---|
| P1 | **The Mage faction underperforms** | Weak in all three strategies (37.5–41.6%). Frost Seer, Rune Keeper and Star Sage are weak in all three. Mage has the lowest stat totals (mean 19.0). Mage Circle II's split bonus has a slightly smaller mean swing in purposeful play (not flagged). weighted-v1 drafts no Mage in 47.6% of sets | Mage stat totals; the Mage Circle II shape; the Mage-related event and battle-order content |
| P2 | **Stat total dominates.** Ninja is the strongest faction under random and weighted play | Random-legal: about +9 win-rate points per stat-total point. Ninja holds four of the five 21-total cards and six cards (D8). Mist Runner (6/5/10) is strong in every strategy | The spread of stat totals (18–21); Ninja card count; the peak stats of the 21-total cards |
| P3 | **Speed-centred stacking** | Speed has the highest mean power in purposeful play. Lightning Dash + Ninja Pack II is the top extreme stack (5,774 with weighted-v1, 26,656 with greedy-power). Lightning Dash is flagged decisive (40.3% vs a peer median of 28.6%) only in combination with SPD content | SPD sources stacking on Ninja: Ninja Pack, Tide Ambush, Lightning Dash, Wind Festival |
| P4 | **The recorded +14 stacking risk occurs in practice** | Maximum own-effect boost 14 in every strategy. A boost of 10 or more occurs in 6.4% (weighted-v1) and 29.5% (greedy-power) of fighter-duels, against a +4 counter bonus | Relative size of synergy and magic bonuses vs the counter bonus (design 4.5) |
| P5 | **Spell Shield has low value** | Decisive 8.4% (weighted-v1) and 5.3% (random-legal), against peer medians of 28.6% and 25.1%. It blocks something in only about a quarter of its uses | Whether the same-duel requirement is intended; its value for predictive human play is unmeasured |
| P6 | **Mirror Curse has low value without stance prediction** | Selected in 4.4% of weighted-v1 sets. Random-legal decisive 8.0% with a mean swing of −0.07. greedy-power never selects it (by design) | Prediction-dependent cards need human playtesting; the bots cannot value them |
| P7 | **The priority marker decides many duels under convergent play** | In greedy-power self-play, 23.7% of duels are ties and 78% of those are decided by the marker. The holder wins 59.4% of duels and the initial holder 55.1% of sets. Negligible with weighted-v1 (50.5%) and random-legal | Tie frequency when both players converge on similar fighters and stances; the tie-break rules are PROVISIONAL (D4) |
| P8 | **Chaotic Battlefield and Knight's Kingdom swing many duels** | They change the winner in 15.8% and 16.5% of weighted-v1 duels, against 5–8% for the other events. Chaotic Battlefield changes 25.9% under random play (flagged) | Whether a high-variance event is intended. The loser chooses events, and the chooser wins 53.6% with weighted-v1 |
| P9 | **The production CPU is weak against a simple greedy policy** (CPU quality, not content) | weighted-v1 wins only 22.7% against greedy-power | CPU difficulty is a product question. Not addressed in this milestone |

Not flagged anywhere:
- seat one (50.0%);
- the first-event distribution;
- the tier I synergies against each other;
- the remaining magic cards and events.

## 6. Interpretation

**What the numbers say:**
- For prototype-2, purposeful play (weighted-v1 and greedy-power) concentrates on high-total and
  Speed-peaked fighters, SPD magic and Ninja synergies.
- The Mage faction and some 19-total cards lag in every style of play.

**What they do not say:**
- They are not a statement about competitive human play.
- They are not a recommendation to change any specific value.

**Where the results are robust:**
- A finding that holds under *all three* strategies is the most robust: P1, and the characters in
  section 4.2.
- Random-legal shows the effect of content with no selection bias. The other two strategies show
  what purposeful selection does with it.

## 7. Limitations

1. **Bots are not players.**
   - None of the strategies predicts the opponent's hidden choices, bluffs or adapts.
   - Prediction-based content (stance counters, Mirror Curse, Spell Shield, event choice) is
     probably undervalued.
   - Simple stat-maximising content is probably overvalued.
2. **Associations, not causes.** Win rates when played or drafted mix the card's strength with when
   and why a strategy plays it. Weak cards are often played last, with fewer options. Only the
   counterfactual metrics isolate an effect, and they keep the decisions fixed: a player without a
   card would have decided differently.
3. **One deck and one mode.**
   - Everyone uses the same starter deck (21 + 8).
   - Only Quick Duel (one set) was simulated. Championship repeats the same set rules with fresh
     drafts, so per-set results carry over, but cross-set effects are not measured.
   - Custom decks would change everything.
4. **No abilities.** Character abilities exist only as infrastructure, and no card has one.
5. **Heuristic thresholds and multiplicity.** About a hundred measures are reported per strategy.
   The flags are screening heuristics, without a multiple-comparison correction.
6. **Approximate intervals.** Wilson on the effective sample size is an approximation. It is wide
   for small samples: Frost Seer with greedy-power has n = 172.
7. **Only prototype-2.** prototype-1 (still played by older matches) was not simulated.

## 8. Reproduction

No Docker or database is needed; only the pure rules domain runs.

```bash
cd backend
./mvnw test -Dtest=BalanceBaselineSimulation -Dsimulation.seeds=10000 -Dsimulation.masterSeed=20261203 -Djacoco.skip=true
```

- **Output:** `backend/target/simulation/baseline/report.md` (readable) and `metrics.json`
  (all ratios with intervals, moments, counts and maxima).
- **Determinism:** the same seed count and master seed always produce the same files. Compare them
  with the checksums in section 1. They were also reproduced after a container restart, with and
  without `-Djacoco.skip=true` (that flag only removes the coverage agent, which is about nine times
  slower).
- **Changing the run:**
  - `simulation.seeds` changes the sample size;
  - `simulation.masterSeed` draws an independent sample.
- **Normal build:** `./mvnw verify` runs only a 12-seed smoke test (216 games) with all invariants
  and the reconstruction check active.
