# Wave 1 balance experiments (R1–R8)

> **Measurement only, nothing applied.** The development pack `dev-e5-wave1` is unchanged. Every
> variant below rewrites content values **in memory** in the simulation (test code), on a frozen copy
> of the pack. The bots' numbers flag candidates for human playtesting; they never decide content
> (CLAUDE.md). The recommendations wait for the owner's decision.

## Baseline and method

| Setting | Value |
|---|---|
| Frozen baseline | `backend/src/test/resources/content/wave1-baseline-1/` (`wave1-baseline-1`), a byte copy of the first Wave 1 proposal |
| Baseline content hash | `4ea886fb9fbfd8da7354509538c87e626fca85ea1e63412777d9aea8ced7b9e8`, pinned by `Wave1BaselineTest` |
| Variants | `Wave1Variants` (test code); `Wave1BaselineTest` checks each is valid content with no `STRENGTH_MISMATCH` or `CHAIN_NOT_STRONGER` warning and the baseline's cards and ready deck |
| Seeds and strategies | master seed 20261209, 2,000 seeds × 18 sets = 36,000 Quick Duels per run; `v3-random`, `v3-greedy`, `v3-synergy`, all six pairings |
| Decks | built once from the baseline with the same deck stream, so every run meets the same decks |
| Full table | [simulation/experiments-2000-seeds.md](simulation/experiments-2000-seeds.md) (every variant, every measure) |

```bash
cd backend
./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Dsimulation.wave1.base=baseline \
  "-Dsimulation.wave1.experiments=R1;R1b;R2;R2b;T3;SF;CF;CF2;T3+SF;T3+CF;T3+CF2;SF+CF;T3+SF+CF;T3+SF+CF2;R4;R5;R5b;R6;R7;R8;PKG" \
  -Djacoco.skip=true
```

Output: `backend/target/simulation/wave1/experiments/<run>/` (report and metrics per run) and
`comparison.md`. Variants combine with `+` and apply left to right. Any later balance iteration is
compared against `wave1-baseline-1` the same way.

## Variant definitions

Stats are ATK / DEF / SPD. "+1 point" means one stat point of printed value.

| Variant | Exact change against the baseline |
|---|---|
| **R1** | Stone Wall 5/10/6 WEAK → 4/10/5 MODERATE; Iron Charger 7/8/7 → 7/7/7; Shield Maiden 6/9/6 → 6/8/7; Knight Guard III ATK +1 DEF +2 → DEF +2; Unbroken Line DEF +3 and one shield → DEF +3 |
| **R1b** | R1 without the tier III change (tested in T3) and with Iron Charger 7/8/6 instead of 7/7/7 |
| **R2** | Cutlass Brawler 9/7/6 → 8/7/6; Arcane Scholar 8/7/7 → 8/6/7; Night Hawk 8/6/8 → 7/6/8; Iron Charger → 7/7/7 |
| **R2b** | Cutlass Brawler → 8/7/6 and Arcane Scholar → 8/6/7 only |
| **T3** | tier III one point lower: Ninja ATK +2 SPD +1 → ATK +2; Pirate ATK +3 → ATK +2; Knight ATK +1 DEF +2 → ATK +1 DEF +1; Mage ATK +2 DEF +1 + amplify 1 → ATK +1 DEF +1 + amplify 1 |
| **SF** | same-faction pairs and chains one point lower: Shadow Relay ATK +1 SPD +1 → ATK +1; Boarding Wave ATK +2 → ATK +1; Shield Wall DEF +2 → DEF +1; Arcane Resonance ATK +1 DEF +1 → ATK +1; Hundred Shadows → ATK +1 SPD +1; Full Broadside (ATK +2, opposing DEF −2) → ATK +2; Unbroken Line → DEF +2; Grand Ritual (ATK +2 DEF +1 + amplify 1) → ATK +1 DEF +1 |
| **CF** | every cross-faction synergy one point higher: both partnerships (Raiders' Accord Ninja ATK +2, Pirate ATK +1 SPD +1; Warded Arcanum Knight ATK +1 DEF +1, Mage ATK +1 DEF +1), the four cross pairs (Surprise Raid ATK +3, Tide Ambush ATK +2 SPD +1, Warded Charge DEF +3, Shielded Casting ATK +3) and the four cross chains (Hit and Run ATK +3 SPD +1, Spellguard Formation ATK +2 DEF +3, Arcane Ambush ATK +4, Silent Vanguard ATK +3 DEF +1) |
| **CF2** | CF without the partnership changes (cross pairs and chains only) |
| **R4** | Void Oracle 5/6/4 → 5/6/5, suppress opposing ability + DEF +2 (no magic suppression); Sea Witch suppress opposing magic + ATK +1; Hex Binder suppress opposing ability + ATK +1 |
| **R5** | Flame Weaver amplify 2 + ATK +1; Kage Master ATK +1 per drafted Ninja (**its second clause was dropped by mistake; see R5b**); Vow Keeper 5/7/3 → 5/7/4, one shield charge + DEF +3; Powder Monkey opposing DEF −3 only |
| **R5b** | R5 with Kage Master keeping its second clause (ATK +1 per drafted Ninja; ATK +2 after a Ninja) |
| **R6** | Plunder steals 2 ATK instead of 3; Rally Banner DEF +1 + 1 per Knight → DEF +1 per Knight |
| **R7** | Ninja Pack I SPD +1 → ATK +1 |
| **R8** | Aegis two shield charges + DEF +1 → one charge + DEF +2 |
| **PKG** | T3 + SF + CF2 + R1b + R2b + R4 + R5b + R6 + R8 (the candidate package; later entries win on overlaps) |

Two deviations from the R table in [simulation-findings.md](simulation-findings.md): R1 here keeps
Unbroken Line at DEF +3 without a shield rather than DEF +2 with a shield (the validator compares
printed values, so DEF +2 plus a shield against Shield Wall's DEF +2 raises `CHAIN_NOT_STRONGER`), and
Knight Guard III became DEF +2 rather than DEF +2 SPD +1.

## Key results

Pooled = all six pairings; synergy = `v3-synergy` self-play. The full table has every pairing.

| Measure | base | R1 | R1b | R2b | T3 | SF | CF | CF2 | T3+CF | T3+CF2 | T3+SF+CF | T3+SF+CF2 | R4 | R5b | R6 | R7 | R8 | PKG |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Faction spread, pooled (pts) | 11.4 | 5.1 | 6.8 | 13.3 | 11.9 | 11.3 | 11.0 | 11.2 | 11.3 | 11.6 | 11.1 | 11.3 | 11.3 | 11.3 | 11.4 | 11.5 | 11.5 | 9.2 |
| Knight duel win, pooled | 57.8 | 53.1 | 54.4 | 58.5 | 58.1 | 57.8 | 57.5 | 57.7 | 57.7 | 58.0 | 57.6 | 57.8 | 57.7 | 57.8 | 57.9 | 57.8 | 57.9 | 56.3 |
| Knight duel win, synergy | 64.6 | 58.4 | 61.3 | 65.1 | 65.6 | 64.1 | 64.4 | 64.7 | 65.4 | 65.7 | 64.7 | 65.0 | 64.5 | 64.5 | 64.8 | 64.7 | 64.6 | 65.5 |
| Roster 5 set win (synergy) | 74.2 | 74.9 | 75.6 | 74.4 | 64.1 | 73.5 | 69.7 | 73.1 | 58.1 | 62.9 | 54.5 | 60.1 | 74.5 | 74.3 | 73.7 | 74.2 | 74.2 | 57.5 |
| Roster 4+1 | 42.5 | 41.8 | 42.4 | 43.2 | 46.3 | 41.2 | 38.0 | 41.4 | 41.7 | 45.1 | 41.6 | 44.6 | 42.5 | 42.5 | 42.5 | 42.2 | 42.5 | 45.9 |
| Roster 3+2 | 49.3 | 49.1 | 48.1 | 48.5 | 52.6 | 48.4 | 53.5 | 49.4 | 57.4 | 52.8 | 57.7 | 52.8 | 49.2 | 49.2 | 49.5 | 49.3 | 49.3 | 53.3 |
| Roster 3+1+1 | 26.2 | 26.8 | 27.5 | 27.4 | 29.5 | 29.0 | 25.8 | 27.8 | 29.2 | 31.2 | 33.3 | 35.7 | 25.8 | 26.6 | 26.5 | 26.5 | 26.2 | 35.2 |
| Roster 2+2+1 | 26.3 | 26.0 | 25.5 | 25.7 | 28.6 | 33.3 | 37.4 | 31.1 | 41.4 | 33.6 | 47.9 | 39.3 | 26.2 | 25.9 | 26.6 | 26.8 | 26.3 | 41.1 |
| Deck duo set win, pooled | 69.8 | 69.7 | 69.6 | 69.5 | 69.2 | 68.8 | 73.4 | 70.9 | 72.8 | 70.4 | 71.8 | 69.4 | 70.1 | 69.9 | 69.7 | 69.7 | 69.7 | 69.5 |
| Deck pair-duo | 54.3 | 54.3 | 54.5 | 54.7 | 53.5 | 53.5 | 49.7 | 52.3 | 48.8 | 51.4 | 47.7 | 50.3 | 54.4 | 54.3 | 54.3 | 54.5 | 54.4 | 49.8 |
| Deck ready | 36.9 | 37.6 | 37.3 | 37.3 | 37.3 | 37.2 | 37.6 | 37.4 | 38.1 | 37.7 | 38.6 | 38.2 | 36.6 | 37.0 | 36.8 | 37.1 | 36.9 | 39.1 |
| Tier III win (synergy) | 62.7 | 62.1 | 63.0 | 62.5 | 55.8 | 62.3 | 60.0 | 62.0 | 52.6 | 55.2 | 51.0 | 53.9 | 62.7 | 62.7 | 62.4 | 62.7 | 62.7 | 52.3 |
| Partnership win (synergy) | 51.7 | 52.7 | 51.7 | 51.5 | 54.0 | 53.7 | 60.4 | 53.5 | 63.6 | 55.7 | 66.2 | 57.9 | 51.8 | 51.6 | 51.8 | 51.8 | 51.7 | 58.5 |
| Cross pair win (synergy) | 45.6 | 46.8 | 45.3 | 44.0 | 47.5 | 52.3 | 55.5 | 52.2 | 57.0 | 53.6 | 64.6 | 60.4 | 45.3 | 44.9 | 45.9 | 45.2 | 45.6 | 59.5 |
| 2-faction chain win (synergy) | 47.9 | 48.4 | 48.4 | 42.0 | 50.5 | 63.9 | 66.5 | 61.1 | 68.9 | 62.5 | 79.0 | 78.1 | 47.9 | 47.9 | 47.9 | 48.4 | 47.9 | 76.0 |
| SPEED stance win, pooled | 37.8 | 37.9 | 38.4 | 39.3 | 37.7 | 37.6 | 37.7 | 37.7 | 37.5 | 37.5 | 37.5 | 37.4 | 38.0 | 37.7 | 37.8 | 37.3 | 37.8 | 39.1 |
| EXCEPTIONAL win, pooled | 39.2 | 40.1 | 40.0 | 39.6 | 39.6 | 38.7 | 40.0 | 39.6 | 40.4 | 39.9 | 39.4 | 39.0 | 40.9 | 39.7 | 39.2 | 39.0 | 39.3 | 42.6 |
| Characters outside 40–60% | 24 | 22 | 22 | 21 | 22 | 28 | 24 | 24 | 23 | 24 | 25 | 26 | 23 | 22 | 26 | 23 | 24 | 20 |

| Card (pooled duel win; magic: decisive rate) | base | R1 | R1b | R2 | R2b | R4 | R5 | R5b | R6 | R8 | PKG |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Stone Wall | 72.4 | 53.4 | 54.4 | 70.5 | 72.4 | 72.4 | 72.3 | 72.3 | 72.5 | 72.4 | 55.0 |
| Iron Charger | 67.8 | 44.0 | 59.0 | 48.0 | 68.6 | 67.8 | 67.7 | 67.7 | 68.0 | 67.8 | 60.7 |
| Shield Maiden | 67.0 | 61.8 | 62.5 | 67.9 | 68.7 | 66.8 | 66.9 | 66.9 | 67.0 | 66.9 | 63.8 |
| Cutlass Brawler | 64.3 | 68.2 | 67.9 | 56.0 | 54.2 | 64.2 | 64.3 | 64.3 | 64.4 | 64.4 | 55.3 |
| Arcane Scholar | 60.6 | 64.3 | 63.6 | 51.5 | 48.0 | 60.4 | 60.5 | 60.5 | 60.7 | 60.6 | 51.1 |
| Night Hawk | 51.8 | 56.7 | 56.0 | 48.0 | 53.2 | 51.7 | 51.8 | 51.8 | 51.9 | 51.8 | 59.1 |
| Void Oracle | 22.7 | 23.4 | 23.0 | 23.5 | 22.5 | 37.7 | 22.8 | 22.7 | 22.8 | 22.7 | 39.4 |
| Sea Witch | 31.9 | 32.7 | 32.6 | 31.7 | 32.2 | 37.1 | 31.5 | 31.5 | 31.5 | 31.9 | 34.9 |
| Hex Binder | 34.1 | 34.6 | 35.0 | 34.1 | 33.6 | 40.2 | 34.0 | 34.0 | 34.1 | 34.1 | 40.4 |
| Flame Weaver | 34.3 | 35.6 | 35.2 | 35.9 | 34.7 | 34.3 | 41.6 | 41.6 | 34.3 | 34.3 | 43.3 |
| Kage Master | 34.0 | 33.9 | 34.3 | 34.4 | 34.6 | 33.7 | 29.1 | 34.6 | 34.0 | 34.0 | 34.8 |
| Vow Keeper | 35.1 | 37.5 | 35.8 | 36.8 | 34.7 | 35.4 | 41.3 | 41.3 | 35.1 | 35.4 | 43.4 |
| Powder Monkey | 31.2 | 31.5 | 31.2 | 31.4 | 30.9 | 31.0 | 36.6 | 36.6 | 30.7 | 31.0 | 36.2 |
| Plunder (decisive) | 31.9 | 32.1 | 31.9 | 30.3 | 30.8 | 31.7 | 32.3 | 32.2 | 22.7 | 31.9 | 26.7 |
| Rally Banner (decisive) | 18.5 | 21.3 | 20.0 | 18.5 | 18.3 | 18.6 | 18.9 | 19.2 | 15.2 | 18.6 | 18.6 |
| Aegis (decisive) | 8.8 | 11.2 | 10.5 | 8.8 | 9.0 | 8.8 | 9.1 | 9.0 | 8.8 | 12.5 | 15.4 |

The roster-profile shares stay identical across runs (5: 24.9%, 4+1: 26.1%, 3+2: 33.1%, 3+1+1:
7.5%, 2+2+1: 8.5%): the synergy bot drafts by roster shape and does not react to synergy values.

## Additional baseline measures

| Measure | WEAK | MODERATE | STRONG | EXCEPTIONAL |
|---|---|---|---|---|
| Ability acted (pooled) | 40.4% | 46.6% | 78.6% | 90.0% |
| Ability decisive (pooled) | 6.1% | 8.8% | 16.9% | 22.4% |
| Duel win, random self-play | 63.2% | 46.6% | 45.0% | 42.0% |

| Stat | Average (60 cards) | Ninja | Pirate | Knight | Mage |
|---|---|---|---|---|---|
| ATK | 6.77 | 6.53 | 7.00 | 6.47 | 7.07 |
| DEF | 6.27 | 5.13 | 5.80 | 8.00 | 6.13 |
| SPD | 6.08 | 7.47 | 6.33 | 4.73 | 5.80 |

Highest printed stat (the bots' stance; ties go to Attack, then Defense): ATK 33 cards, DEF 17, SPD
10. Knights: DEF 12 of 15. Ninjas: ATK 8, SPD 6, DEF 1.

Three-fighter chain selections (per side-duel): random self-play 2.4% two-faction and 1.0%
three-faction; synergy self-play 0.6% and 0.1%, because that bot drafts single-faction rosters.

## Conclusions

### Card-specific findings

- **Stone Wall** (5/10/6 WEAK, stance lock and DEF +1) is the clearest single outlier: 72.4% pooled
  and 64.0% even under random play, so it is not only a bot artifact. 4/10/5 MODERATE brings it to
  53–55% in every combination tested. **Evidence: strong.**
- **Iron Charger at 7/7/7 is a measurement trap**: with ATK equal to DEF the bots switch it to Attack
  stance, and its rate falls to 44% (R1) or 48% (R2) for that reason alone. 7/8/6 (R1b) gives 59%.
- **Cutlass Brawler and Arcane Scholar** at total 21 (R2b) fall from 64.3 and 60.6 to 54.2 and 48.0.
  Night Hawk at 7/6/8 becomes a Speed-stance card for the bots, so R2's Night Hawk change measures
  the stance rule, not the card: leave Night Hawk out.
- **Negation cards** (R4) improve: Void Oracle 22.7 → 37.7, Hex Binder 34.1 → 40.2, Sea Witch
  31.9 → 37.1. Bots never play around negation, and many of their opponents bring no ability or
  magic worth negating, so negation is undervalued here; it needs human play to judge.
- **R5b**: Flame Weaver 34.3 → 41.6, Vow Keeper 35.1 → 41.3, Powder Monkey 31.2 → 36.6. **Kage Master
  is not fixed by any tested change** (R5: 29.1 because R5 dropped its second clause by mistake; R5b:
  34.6). It needs a different proposal (stats or a different scaling), not R5.
- **Plunder** (R6, steal 2): decisive 31.9% → 22.7%, now beside Arcane Surge (25.0%). A 3-point
  steal moves 6 points of Duel Power and more in Attack stance, larger than the +4 counter bonus.
  **Rally Banner** at base 0 changes little (18.5% → 15.2%); its 74% side-win rate follows Knight
  strength, not the card.
- **Aegis** (R8, one charge + DEF +2): decisive 8.8% → 12.5%. **Spell Shield** (7.5%) is wave 4.
- **Paper Crane** (30.6%), **Kraken Caller** (37.7%), **Alchemist** (38.3%) and **Ember Step**
  (39.0%) were not in R1–R8. Paper Crane's forced Defense often hands a Knight or a high-DEF fighter
  its best stance, so a counter it wins may still lose the duel; it needs its own variant.

### Systemic findings

- **Same-faction dominance comes from tier III, not from pairs.** Lowering tier III by one point (T3)
  moves five-of-one rosters from 74.2% to 64.1%; lowering same-faction pairs and chains (SF) alone
  barely changes them (73.5%). Raising cross-faction synergies alone does less (CF 69.7%, CF2
  73.1%). **The combination works best**: T3 + CF2 62.9%, T3 + SF + CF2 60.1%, T3 + SF + CF 54.5%.
- **Raising the partnerships (CF) moves dominance rather than removing it**: duo decks rise to
  72–73% and non-partner duos fall below 50%, and partnerships win 60–66% when active. CF2 (cross
  pairs and chains, partnerships unchanged) keeps duo and pair-duo decks near their baseline.
- **Cross-faction chains overshoot when stacked**: with SF and CF2 together, two-faction chains win
  78% when active (base 47.9%; n about 200 per run in synergy self-play). That points to raising
  cross pairs and either the chains or the same-faction reduction, not both at full strength.
- **Stat budget versus ability strength**: under random play stat total decides (total 22 wins
  65.6%, total 15 wins 36.7%), and EXCEPTIONAL abilities that act in 90% of duels decide only 22%.
  The approved bands (5.2) stay; within them, WEAK cards at 21 rather than 22 and EXCEPTIONAL at 16
  rather than 15 narrow the gap (PKG lifts EXCEPTIONAL from 39.2% to 42.6%).
- **Speed and Ninja**: Speed stance wins 37.8% pooled in every variant, and R7 changes Ninja by
  0.1 point. Speed doubles the lowest average stat (SPD 6.08 against ATK 6.77), and under the bots'
  stance rule Speed is played mostly by fighters that are weak elsewhere. Ninja wins 51.4% under
  random play, so its weakness is mostly the bots' stance rule.
- **Mage** stays 45–47% in every variant; its weak cards are the negation and magic-dependent ones
  (R4, R5b lift it to 47.1% in PKG).
- **Three-fighter chains are rare by construction**: they need a third or later duel, a roster with
  the right factions and the right order. Their value is not what limits them.

### Limitations of the simulation strategies

- **The bots' stance rule drives the Knight result.** Greedy and synergy bots always play their
  highest printed stat; 33 of 60 cards play Attack, and 12 of 15 Knights play Defense, which counters
  Attack. No bot predicts or counters a stance. Knights win 51–53% under random play in every
  variant, and Defense wins 57–60% pooled in every variant, Knight changes included. The remaining
  Knight lead in synergy self-play (65.5% in PKG) is this artifact, not card strength.
- **The synergy bot drafts by roster shape only**, so the roster shares never change and it never
  plans a chain; mixed rosters appear only from quad and random decks or failed drafts.
- **Bots commit magic at once** and never hold protection or negation for the right duel.
- Win rates are associations shaped by when the bots play a card; per-card measures in combinations
  inherit all of the above.

## Candidate next iteration (proposal, not applied)

PKG (T3 + SF + CF2 + R1b + R2b + R4 + R5b + R6 + R8) against the baseline: faction spread 11.4 →
9.2 points pooled; five-of-one rosters 74.2% → 57.5%; 2 + 2 + 1 rosters 26.3% → 41.1%; characters
outside 40–60% 24 → 20 (range 22.7–72.4% → 30.4–68.2%); Plunder decisive 31.9% → 26.7%; Aegis
8.8% → 15.4%. Two-faction chains at 76% when active are its main new risk. Every number here is bot
play on 2,000 seeds; human playtests decide.
