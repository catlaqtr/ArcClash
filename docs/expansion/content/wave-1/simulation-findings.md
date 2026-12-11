# Wave 1 simulation findings

> **Measured on the first proposal; Wave 1 is now approved development content (2026-12-10).** Bots played these sets. Their numbers point at cards and
> combinations for **human playtesting**; they are not balance decisions, and no content was changed
> because of them (CLAUDE.md). The recommendations below wait for the owner's decision.

## Decisions of 2026-12-10 and the state after balance iteration 1

The sections from **Run** onwards describe the first proposal, now frozen as `wave1-baseline-1`.
The owner decided on R1–R8 as follows; [balance experiments](balance-experiments.md) part 2 has
the measurements.

| # | Decision | State |
|---|---|---|
| R1 | R1b approved | applied: Stone Wall 4/10/5 MODERATE, Iron Charger 7/8/6, Shield Maiden 6/8/7, Unbroken Line DEF +3 without the shield |
| R2 | R2b approved; Night Hawk unchanged | applied: Cutlass Brawler 8/7/6, Arcane Scholar 8/6/7 |
| R3 | investigate separately | experiments B (`T3b`) and C (`T3b+CP`), playable as `dev-e5-wave1-r3b` and `-r3c`; not applied |
| R4 | held; keep Void Oracle's double negation | stat-budget probes measured (VOa–VOd); Void Oracle 5/7/5 STRONG playable in `dev-e5-wave1-held` (the owner's requested version; 5/7/4 kept as variant `HCb` for comparison); not applied |
| R5 | R5b held as a playtest candidate; Kage Master unchanged until a better proposal exists | R5b without its Kage Master change (variant `R5c`) playable in `dev-e5-wave1-held`; not applied |
| R6 | Plunder approved; Rally Banner unchanged | applied: Plunder steals up to 2 ATK |
| R7 | rejected for now; Ninja identity and Speed stance mechanics kept | — |
| R8 | held as a playtest candidate; Spell Shield unchanged until wave 4 | playable in `dev-e5-wave1-held`; not applied |
| — | under observation: Paper Crane, Kraken Caller, Alchemist, Ember Step | unchanged |

After iteration 1 (`dev-e5-wave1`, same seeds, decks and strategies as the baseline):

- The faction spread falls from 11.4 to 8.9 points pooled and from 22.8 to 17.8 in synergy self-play.
  Knights win 55.4% of duels pooled (57.8% before), 52.1% under random play and 62.1% in synergy
  self-play; the remaining lead comes mostly from the bots' stance rule.
- Stone Wall 72.4% → 55.5%, Iron Charger 67.8% → 60.6%, Shield Maiden 67.0% → 64.7%, Cutlass
  Brawler 64.3% → 55.6%, Arcane Scholar 60.6% → 51.6%; Plunder decisive 31.9% → 23.6%.
- Unchanged cards move with the field: Night Hawk 51.8% → 57.8%, Reef Warden 64.5% → 67.2%, Dawn
  Sentinel 63.0% → 64.8%.
- Five-of-one rosters still win 75.2% of sets in synergy self-play; R3 experiment C lowers that to
  72.4% and lifts 2+2+1 rosters from 25.5% to 30.3% (intervals in the experiments document).
- The 40–60% band is a reading aid, not a target: specialised cards (negation, protection,
  conditional abilities) are expected to sit outside it in bot play.

## Run

| Setting | Value |
|---|---|
| Content | development pack `dev-e5-wave1`, content hash `4ea886fb9fbf…` |
| Command | `./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Djacoco.skip=true` |
| Master seed | 20261209 |
| Sets | 2,000 seeds × 18 sets = 36,000 Quick Duels (six strategy pairings) |
| Decks | per seat world one of: the ready deck, a partnership duo, a non-partner duo, a quad, a random 21 of 60 |
| Strategies | `v3-random` (random legal choices), `v3-greedy` (drafts the highest stat total, plays the stance of its highest stat, ignores synergies), `v3-synergy` (drafts towards tiers and a partnership, plays the fighter with the strongest synergies) |
| Full report | [simulation/report-2000-seeds.md](simulation/report-2000-seeds.md) (every pairing, every table) |

How to read the per-card columns: *duel win* is the win rate of the duels the card was played in;
*acted* is the share of those duels in which its ability changed something in the log; *decisive* is
the share in which removing the ability (same commitments, same random outcomes) changes the winner.
Win rates are associations shaped by when the bots choose to play a card, not causal effects.

## Summary

1. **The engine and content hold.** Every set kept the locked rules (the harness checks its
   invariants on every set), every duel resolved identically from the same inputs, and every
   ability acted in the bots' games (lowest: Ember Step 9.5%, its Speed-stance condition).
2. **Abilities matter without dominating.** Removing a fighter's own ability changes the winner in
   8–12% of duels (by pairing). A side's synergies together decide 20–36% of the duels they apply
   in, committed magic 16–24%.
3. **Knights are the strongest faction for strategic bots** (duel win when played: 52.8% random
   self-play, 61.1% greedy, 64.6% synergy; 54.7–61.0% cross-play). Defense stance wins 63.6–67.5% of
   duels under greedy and synergy play: the bots play their highest stat, Knights' highest is DEF,
   and Defense counters the Attack stance most other fighters choose. Stone Wall (72.4% across all
   pairings), Iron Charger (67.8%), Shield Maiden (67.0%), Oathkeeper (64.1%) and Dawn Sentinel
   (63.0%) lead the table.
4. **Stat total still dominates under random play (P2).** With random choices, WEAK cards (21–22
   points) win 63.2% and EXCEPTIONAL (15–16) 42.0%; stat total 22 wins 65.6%, total 15 wins 36.7%.
   With strategic play the picture reverses (STRONG 57.9–60.2%, EXCEPTIONAL 56.8% in synergy
   self-play): strong abilities need deliberate play, high stats do not.
5. **Mono-faction stacking is the dominant combination.** In synergy self-play, rosters of five of
   one faction win 74.2% of sets (3 + 2 rosters 49.3%, 4 + 1 42.5%). Tier III wins 62.7–83.7% of the
   duels it is selected in and same-faction chains 55.9–79.6%; a mono roster stacks tier III, a
   same-faction pair or chain and the faction's roster abilities. Duo decks win 61–81% of sets, the
   four-faction ready deck 28–43%.
6. **Speed stance underperforms** in every pairing (31.6–43.7% of duels), and **Ninja** is the weakest
   faction for strategic bots (41.8–45.3%). SPD is the lowest stat on average after the P3 limit on
   SPD gains, so Speed's doubled stat is usually the smallest. Bots choose stances by simple rules;
   humans who predict stances may use Speed differently, so this needs human play before any change.
7. **Mage is still slightly below the others** (45.2–48.2% across pairings, P1 partly persists).
   Its weakest cards depend on the opponent bringing something to negate or on its own magic.
8. **Cross-faction chains are untested by the bots**: two-faction chains were selected in 0.6% of
   synergy side-duels and three-faction chains in 0.1%. Their values need human playtests.
9. **Faction magic** is stronger than universal magic: Plunder is decisive in 31.9% of the duels it
   is committed in, Shadow Feint 30.2%, Arcane Surge 25.0%. Spell Shield (7.5%) and Aegis (8.8%)
   are the weakest (P5 persists; universal magic is rebalanced in wave 4).
10. **Counters decide duels.** When only one side gets the counter bonus, it wins 69–81% of duels,
    as in the prototype; Wave 1 keeps +4 (17.2).

## Strongest and weakest characters

Strongest across all pairings (duel win when played): Stone Wall 72.4%, Iron Charger 67.8%, Shield
Maiden 67.0%, Reef Warden 64.5%, Cutlass Brawler 64.3%, Oathkeeper 64.1%, Dawn Sentinel 63.0%,
Lionheart 61.8% (and 90% in synergy self-play; its ability is decisive in 37.3% of its duels, the
highest of all).

Weakest: Void Oracle 22.7%, Paper Crane 30.6%, Powder Monkey 31.2%, Sea Witch 31.9%, Kage Master
34.0%, Hex Binder 34.1%, Flame Weaver 34.3%, Vow Keeper 35.1%, Kraken Caller 37.7%, Alchemist
38.3%. Most are EXCEPTIONAL or negation cards whose abilities need an opponent to negate, a magic
card to amplify or a deliberate stance; bots seldom provide those (Paper Crane acts in only 37.9% of
its duels because the bots rarely choose Speed).

## Duel Lab checks (real backend, development content on)

Each unusual ability was resolved on the real engine through `POST /api/practice/duel-lab`:

| Check | Result |
|---|---|
| Paper Crane in Speed against Blackwake in Attack | Blackwake forced to Defense; Paper Crane counters (+4) and wins 27–24 |
| Paper Crane against Stone Wall | the stance change is blocked by Stone Wall's lock (`STANCE_CHANGE_BLOCKED`) |
| Kraken Caller, seeds 1, 2, 3 | a recorded random draw each time: ATK −4, DEF −4, SPD −4 |
| Kraken Caller against Dawn Sentinel | Dawn Ward's shield negates the drawn penalty (`EFFECT_NEGATED`) |
| Lionheart in Knight's Kingdom with tier III | DEF 12 × 1.5 = 18 after the additive changes; power 52 (the highest seen) |
| Hollow Mask against Blackwake | its ATK becomes Blackwake's (+6) |
| Alchemist in Attack | all 3 SPD (after Heavy Fog) converted into ATK |
| Void Oracle against Lionheart with Iron Fortress | both the ability and the magic suppressed |
| Flame Weaver with Flame Blade in a Mage tier III roster | Flame Blade amplified by +2 (ability) and +1 (tier III) |
| Plunder committed by a Knight | refused with 422 `magic-faction-mismatch`; nothing used |

The pack's automated checks (`Wave1PackTest`) also find, for each of the 60 abilities, a legal duel
in which it changes the result log, and pin exact values for Paper Crane, Lionheart, Dread Admiral,
Kraken Caller and Stone Wall.

## Recommended adjustments (not applied; for the owner's decision)

| # | Problem | Recommendation |
|---|---|---|
| R1 | Knight walls dominate strategic play | Stone Wall 5/10/6 WEAK → 4/10/5 MODERATE; Iron Charger 7/8/7 → 7/7/7; Shield Maiden 6/9/6 → 6/8/7; Knight Guard III +1 ATK +2 DEF → +2 DEF +1 SPD; Unbroken Line +3 DEF and shield → +2 DEF and shield; Rally Banner 1 + Knights → 0 + Knights |
| R2 | Stat total dominates random play (P2) | cap Wave 1 WEAK cards at 21 (Cutlass Brawler 9/7/6 → 8/7/6, Arcane Scholar 8/7/7 → 8/6/7, Night Hawk 8/6/8 → 7/6/8, Iron Charger as R1) |
| R3 | Mono-faction stacking (74% set wins) | lower each tier III by one point (Knight as in R1); same-faction pairs to +1 and same-faction chains to +2 in all, so a chain stays worth more than the pair it replaces (specification 10) and cross-faction chains become the stronger ones |
| R4 | Weak negation cards (Void Oracle, Sea Witch, Hex Binder) | Void Oracle 5/6/4 → 5/6/5 and suppress ability + DEF +2 instead of the double suppression; Sea Witch and Hex Binder add ATK +1 as a second component |
| R5 | Abilities that rarely act (Flame Weaver, Kage Master, Vow Keeper, Powder Monkey) | Flame Weaver: amplify +2 and ATK +1; Kage Master: ATK instead of SPD per Ninja; Vow Keeper: one shield charge and DEF +3 with 5/7/4; Powder Monkey: drop its own −1 DEF |
| R6 | Plunder and Rally Banner strongest faction magic | Plunder steals 2 ATK instead of 3; Rally Banner as R1 |
| R7 | Speed stance and Ninja weak for bots | no change before human playtests (bot stance rule); if humans confirm it, Ninja tier I +1 SPD → +1 ATK |
| R8 | Spell Shield and Aegis weak (P5) | Aegis: one charge and DEF +2; Spell Shield is wave-4 content |

If the owner approves any of these, the pack, its sheets and the simulation are regenerated and the
results compared with this run. [Balance experiments](balance-experiments.md) measures each
recommendation and the same-faction options on the frozen baseline `wave1-baseline-1` with identical
seeds, decks and strategies (nothing applied to the pack).

## Limits

- Bots are measuring instruments: random, stat-greedy and synergy-seeking. None predicts stances,
  bluffs or plans an event choice the way a human does.
- `v3-greedy` never drafts low-total cards, so EXCEPTIONAL cards have few greedy games (n < 30).
- Development matches give both players the pack's ready deck; the simulation uses varied decks.
- Universal magic and events are prototype-2 values, to be rebalanced in wave 4.
- **Simulation results are not a substitute for human playtesting** (see
  [playtesting.md](playtesting.md)).

## All characters, pooled over the six pairings

| # | Character | Faction | Strength | Total | Duel win, all pairings (n) | Self-play random / greedy / synergy | Ability acted | Ability decisive | Set win when drafted |
|---|---|---|---|---|---|---|---|---|---|
| 1 | Stone Wall | Knight | WEAK | 21 | 72.4% (6696) | 64 / 70 / 75 | 99.0% | 8.7% | 63.8% |
| 2 | Iron Charger | Knight | WEAK | 22 | 67.8% (8718) | 69 / 65 / 69 | 12.0% | 1.4% | 64.0% |
| 3 | Shield Maiden | Knight | WEAK | 21 | 67.0% (6572) | 67 / 66 / 71 | 21.3% | 4.1% | 62.0% |
| 4 | Reef Warden | Pirate | WEAK | 21 | 64.5% (6303) | 71 / 63 / 63 | 88.3% | 14.4% | 59.8% |
| 5 | Cutlass Brawler | Pirate | WEAK | 22 | 64.3% (9074) | 66 / 53 / 64 | 89.2% | 10.4% | 58.4% |
| 6 | Oathkeeper | Knight | WEAK | 21 | 64.1% (5945) | 64 / 74 / 69 | 17.3% | 4.2% | 62.5% |
| 7 | Dawn Sentinel | Knight | MODERATE | 20 | 63.0% (8261) | 59 / 65 / 69 | 98.6% | 13.2% | 50.4% |
| 8 | Lionheart | Knight | EXCEPTIONAL | 16 | 61.8% (1600) | 64 / – / 90 | 98.9% | 37.3% | 51.7% |
| 9 | Arcane Scholar | Mage | WEAK | 22 | 60.6% (7886) | 63 / 59 / 48 | 52.6% | 9.4% | 57.7% |
| 10 | Mist Runner | Ninja | WEAK | 21 | 59.9% (6563) | 65 / 53 / 55 | 42.2% | 7.8% | 57.1% |
| 11 | Rune Keeper | Mage | WEAK | 21 | 57.8% (6547) | 58 / 55 / 59 | 30.6% | 6.2% | 56.5% |
| 12 | Frost Seer | Mage | MODERATE | 19 | 56.9% (2458) | 55 / 73 / 66 | 86.8% | 20.6% | 49.3% |
| 13 | Storm Caller | Mage | STRONG | 18 | 54.9% (3396) | 50 / 72 / 79 | 98.8% | 27.6% | 42.0% |
| 14 | Gold Tooth | Pirate | STRONG | 18 | 53.3% (3144) | 54 / 74 / 74 | 90.1% | 24.8% | 42.7% |
| 15 | Silver Templar | Knight | MODERATE | 19 | 52.9% (2513) | 49 / 54 / 71 | 36.4% | 5.5% | 54.1% |
| 16 | Ash Paladin | Knight | MODERATE | 19 | 52.7% (2408) | 51 / 78 / 71 | 42.1% | 9.7% | 54.0% |
| 17 | Moon Veil | Ninja | WEAK | 21 | 52.4% (6405) | 65 / 54 / 50 | 19.9% | 4.3% | 56.5% |
| 18 | Steel Leaf | Ninja | WEAK | 21 | 52.4% (5401) | 63 / 61 / 41 | 51.6% | 8.7% | 54.0% |
| 19 | Night Hawk | Ninja | WEAK | 22 | 51.8% (8803) | 64 / 40 / 44 | 21.7% | 1.4% | 54.5% |
| 20 | Iron Hook | Pirate | WEAK | 21 | 51.4% (5913) | 57 / 49 / 51 | 22.7% | 4.5% | 55.2% |
| 21 | Grail Seeker | Knight | WEAK | 21 | 51.3% (5795) | 56 / 55 / 43 | 37.8% | 7.2% | 56.9% |
| 22 | Iron Guard | Knight | MODERATE | 19 | 51.2% (5279) | 43 / 51 / 69 | 45.8% | 7.5% | 47.4% |
| 23 | Bastion Warden | Knight | STRONG | 18 | 50.9% (3328) | 42 / 76 / 85 | 55.6% | 12.6% | 45.5% |
| 24 | Jade Viper | Ninja | STRONG | 18 | 50.8% (2988) | 59 / 57 / 49 | 86.5% | 22.4% | 41.0% |
| 25 | Storm Shuriken | Ninja | WEAK | 21 | 49.1% (6383) | 65 / 44 / 41 | 38.2% | 6.9% | 53.4% |
| 26 | Venom Needle | Ninja | MODERATE | 19 | 48.6% (2622) | 54 / 49 / 41 | 86.5% | 11.3% | 48.6% |
| 27 | Dread Admiral | Pirate | EXCEPTIONAL | 15 | 48.3% (1575) | 52 / – / 73 | 98.0% | 36.9% | 44.8% |
| 28 | Banner Bearer | Knight | STRONG | 17 | 48.2% (1771) | 47 / – / 80 | 99.0% | 16.7% | 47.1% |
| 29 | Salt Scout | Pirate | WEAK | 21 | 48.0% (7010) | 58 / 41 / 35 | 31.1% | 5.8% | 55.4% |
| 30 | Smoke Dancer | Ninja | MODERATE | 19 | 47.8% (4737) | 36 / 61 / 59 | 86.4% | 33.7% | 43.4% |
| 31 | Corsair Duelist | Pirate | WEAK | 21 | 47.3% (6277) | 63 / 43 / 44 | 20.9% | 2.3% | 56.1% |
| 32 | Star Sage | Mage | MODERATE | 20 | 46.7% (9104) | 50 / 50 / 41 | 41.6% | 10.9% | 45.5% |
| 33 | Sun Lancer | Knight | MODERATE | 20 | 45.4% (8335) | 48 / 38 / 46 | 37.5% | 6.3% | 47.7% |
| 34 | Mutineer | Pirate | MODERATE | 19 | 44.9% (4366) | 44 / 28 / 44 | 34.9% | 7.1% | 42.5% |
| 35 | Battle Mage | Mage | WEAK | 21 | 44.8% (6217) | 54 / 45 / 39 | 21.6% | 2.7% | 54.3% |
| 36 | Gate Breaker | Knight | MODERATE | 19 | 44.5% (4252) | 46 / 51 / 43 | 59.9% | 8.0% | 45.0% |
| 37 | Storm Captain | Pirate | MODERATE | 20 | 43.7% (8187) | 47 / 30 / 49 | 40.4% | 6.6% | 46.1% |
| 38 | Mirror Mage | Mage | MODERATE | 20 | 43.4% (7262) | 41 / 44 / 51 | 86.9% | 15.7% | 45.8% |
| 39 | Archmage | Mage | EXCEPTIONAL | 16 | 42.6% (1654) | 47 / – / 61 | 99.0% | 24.1% | 43.2% |
| 40 | Harpoon Hunter | Pirate | MODERATE | 19 | 42.6% (2535) | 38 / 35 / 45 | 19.0% | 5.1% | 48.7% |
| 41 | Null Weaver | Mage | MODERATE | 19 | 42.3% (4449) | 42 / 28 / 47 | 32.6% | 6.3% | 41.3% |
| 42 | Tide Raider | Pirate | MODERATE | 20 | 42.0% (8364) | 49 / 37 / 37 | 13.4% | 4.7% | 45.7% |
| 43 | Ley Walker | Mage | WEAK | 21 | 40.9% (6018) | 69 / 36 / 25 | 40.5% | 7.5% | 53.9% |
| 44 | Blackwake | Pirate | STRONG | 18 | 40.6% (3426) | 34 / 53 / 52 | 37.1% | 8.7% | 41.8% |
| 45 | Twin Kunai | Ninja | MODERATE | 19 | 40.6% (4755) | 42 / 43 / 39 | 34.6% | 7.8% | 41.0% |
| 46 | Chronomancer | Mage | STRONG | 17 | 39.8% (1794) | 39 / – / 57 | 98.7% | 20.0% | 41.6% |
| 47 | Silent Fang | Ninja | STRONG | 18 | 39.6% (3547) | 44 / 44 / 34 | 53.5% | 8.7% | 37.9% |
| 48 | Ember Step | Ninja | MODERATE | 20 | 39.0% (6824) | 55 / 38 / 29 | 9.5% | 1.1% | 44.1% |
| 49 | Hollow Mask | Ninja | STRONG | 17 | 39.0% (1593) | 50 / – / 25 | 98.6% | 20.2% | 40.7% |
| 50 | Shadow Blade | Ninja | MODERATE | 20 | 38.4% (8754) | 53 / 31 / 33 | 23.5% | 3.9% | 44.8% |
| 51 | Alchemist | Mage | STRONG | 18 | 38.3% (1922) | 35 / – / 51 | 98.3% | 14.6% | 43.0% |
| 52 | Kraken Caller | Pirate | EXCEPTIONAL | 16 | 37.7% (1732) | 43 / – / 40 | 88.8% | 19.6% | 43.2% |
| 53 | Vow Keeper | Knight | EXCEPTIONAL | 15 | 35.1% (1482) | 37 / – / 73 | 98.7% | 16.4% | 43.0% |
| 54 | Flame Weaver | Mage | MODERATE | 19 | 34.3% (5154) | 38 / 37 / 26 | 30.4% | 3.7% | 40.2% |
| 55 | Hex Binder | Mage | MODERATE | 19 | 34.1% (2274) | 47 / 15 / 19 | 100.0% | 6.9% | 46.0% |
| 56 | Kage Master | Ninja | EXCEPTIONAL | 15 | 34.0% (1622) | 36 / – / 38 | 98.6% | 20.5% | 36.6% |
| 57 | Sea Witch | Pirate | MODERATE | 19 | 31.9% (2543) | 47 / 17 / 20 | 35.8% | 4.5% | 44.6% |
| 58 | Powder Monkey | Pirate | STRONG | 17 | 31.2% (1857) | 33 / – / 30 | 98.7% | 10.0% | 40.8% |
| 59 | Paper Crane | Ninja | EXCEPTIONAL | 16 | 30.6% (1570) | 33 / – / 44 | 37.9% | 15.0% | 38.0% |
| 60 | Void Oracle | Mage | EXCEPTIONAL | 15 | 22.7% (1553) | 23 / – / 50 | 100.0% | 8.0% | 34.0% |

## Magic cards, pooled over the six pairings

Sorted by decisive rate.

| Card | Eligibility | Committed | Side wins | Decisive |
|---|---|---|---|---|
| Plunder | Pirate | 1759 | 76.2% | 31.9% |
| Shadow Feint | Ninja | 1354 | 58.6% | 30.2% |
| Arcane Surge | Mage | 1838 | 63.9% | 25.0% |
| Lightning Dash | any | 9009 | 67.0% | 23.8% |
| Flame Blade | any | 19564 | 63.2% | 23.5% |
| Iron Fortress | any | 17684 | 60.4% | 21.9% |
| Weakening Curse | any | 9132 | 66.4% | 21.5% |
| Armor Shatter | any | 10172 | 62.2% | 20.3% |
| Time Snare | any | 8553 | 63.3% | 19.5% |
| Counterspell | Mage | 1264 | 63.3% | 18.6% |
| Rally Banner | Knight | 1400 | 74.1% | 18.5% |
| Smoke Screen | Ninja | 1218 | 63.9% | 18.5% |
| Mirror Curse | any | 9573 | 52.4% | 17.8% |
| Broadside | Pirate | 1510 | 63.5% | 17.7% |
| Assassin's Mark | Ninja | 1986 | 55.5% | 17.0% |
| Victory Rum | Pirate | 1482 | 66.7% | 16.4% |
| Hold the Line | Knight | 1321 | 68.1% | 15.6% |
| Transmutation | Mage | 1537 | 50.0% | 12.9% |
| Aegis | Knight | 1694 | 55.5% | 8.8% |
| Spell Shield | any | 10121 | 49.4% | 7.5% |
