# Contract-v3 simulation report: E5 Wave 3 (dev-e5-wave3, a50c36a1b4cf)

> **Approved Wave 3 development content (2026-12-12) beside the approved Wave 1 and Wave 2 development content, all subject to comprehensive balancing. Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave3` (content hash `a50c36a1b4cf…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 3 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 24.4% [23.2, 25.7] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.7% [11.7, 13.6] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.3% [33.0, 35.5] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16254 |
| Duels per set | 3: 1122 (28.1%); 4: 1502 (37.6%); 5: 1376 (34.4%) |
| Seat 1 wins the set | 50.3% [50.0, 50.6] (n = 4000) |
| Seat 1 wins a duel | 50.1% [50.0, 50.2] (n = 16254) |
| Initial marker holder wins the set | 50.1% [49.8, 50.4] (n = 4000) |
| Marker holder wins a duel | 50.5% [50.4, 50.7] (n = 16254) |
| Tie-breaks | FINAL_SPEED: 827 (5.1%); NONE: 15264 (93.9%); PRIORITY_MARKER: 163 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2796 | 2264 | 50.7% [47.7, 53.6] (n = 2264) |
| Celestial | 14602 | 4874 | 3981 | 50.2% [48.1, 52.3] (n = 3981) |
| Demon | 8428 | 2822 | 2289 | 52.0% [49.2, 54.9] (n = 2289) |
| Dragon | 14370 | 4834 | 3969 | 47.8% [45.7, 49.9] (n = 3969) |
| Knight | 8060 | 2608 | 2109 | 49.7% [46.7, 52.6] (n = 2109) |
| Mage | 7682 | 2560 | 2083 | 44.9% [42.0, 47.9] (n = 2083) |
| Mech | 13450 | 4492 | 3618 | 50.2% [48.0, 52.5] (n = 3618) |
| Ninja | 8206 | 2646 | 2116 | 52.0% [49.0, 55.1] (n = 2116) |
| Pirate | 7680 | 2566 | 2114 | 48.0% [45.0, 50.9] (n = 2114) |
| Samurai | 8100 | 2752 | 2226 | 50.1% [47.2, 53.0] (n = 2226) |
| Spirit | 13498 | 4498 | 3680 | 52.0% [49.8, 54.1] (n = 3680) |
| Undead | 7694 | 2552 | 2059 | 52.3% [49.3, 55.2] (n = 2059) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 650 | 24.3% [20.2, 28.9] (n = 650) |
| 2+1+1+1 | 1758 | 30.3% [27.7, 33.0] (n = 1758) |
| 2+2+1 | 1252 | 45.4% [41.9, 48.8] (n = 1252) |
| 3+1+1 | 752 | 53.2% [48.4, 58.0] (n = 752) |
| 3+2 | 2504 | 65.7% [63.5, 67.9] (n = 2504) |
| 4+1 | 986 | 61.6% [57.5, 65.5] (n = 986) |
| 5 | 98 | 91.8% [80.8, 96.8] (n = 98) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4244 |
| partnership qualifies | 1574 |
| two factions with two fighters, not partners | 2182 |

| Deck archetype | Set win rate |
|---|---|
| duo | 75.2% [72.5, 77.8] (n = 1604) |
| pair-duo | 57.6% [54.6, 60.5] (n = 1638) |
| quad | 43.2% [40.2, 46.3] (n = 1610) |
| random | 27.9% [25.2, 30.7] (n = 1594) |
| ready | 45.7% [42.6, 48.8] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32508 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 10982 | 33.8% | 10897 | 37 | 48 | 49.9% [48.9, 51.0] (n = 10982) |
| tier II | 11173 | 34.4% | 11123 | 50 | 0 | 61.2% [60.1, 62.2] (n = 11173) |
| tier III | 374 | 1.2% | 368 | 6 | 0 | 74.9% [68.4, 80.4] (n = 374) |
| partnership | 5999 | 18.5% | 5960 | 29 | 10 | 64.7% [63.1, 66.3] (n = 5999) |
| pair same-faction | 5555 | 17.1% | 5528 | 15 | 12 | 61.7% [60.1, 63.2] (n = 5555) |
| pair cross-faction | 6075 | 18.7% | 6033 | 20 | 22 | 56.6% [55.1, 58.0] (n = 6075) |
| chain 1-faction | 1633 | 5.0% | 1627 | 6 | 0 | 72.9% [70.0, 75.7] (n = 1633) |
| chain 2-faction | 198 | 0.6% | 196 | 2 | 0 | 70.2% [61.0, 78.0] (n = 198) |
| chain 3-faction | 24 | 0.1% | 24 | 0 | 0 | 75.0% [46.8, 91.1] (n = 24) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11630 / 1855 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 214 (11.5%); pair same-faction: 1633 (88.0%) |
| Most selected synergies | celestial-host-i (1545), dragon-roost-i (1420), mech-assembly-i (1377), spirit-veil-i (1364), dragon-roost-ii (1309), celestial-host-ii (1259), spirit-veil-ii (1069), mech-assembly-ii (1016) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7468 (23.0%); 1: 12368 (38.0%); 2: 8371 (25.8%); 3: 4301 (13.2%) |
| Duel win rate with 0 synergies | 33.4% [32.1, 34.8] (n = 7468) |
| Duel win rate with 1 synergies | 46.2% [45.2, 47.1] (n = 12368) |
| Duel win rate with 2 synergies | 61.7% [60.4, 63.0] (n = 8371) |
| Duel win rate with 3 synergies | 67.1% [65.2, 68.9] (n = 4301) |
| Applied effects on a fighter | mean 3.06, sd 1.53 |
| Own sources with an applied effect | mean 2.16, sd 1.19 |
| Own synergies decided the duel (winner flips without them) | 21.7% [21.1, 22.4] (n = 25040) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 76; magic card: 56; own ability: 76; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 371 (2.3%); no counter: 5430 (33.4%); one side's counter bonus applied: 10453 (64.3%) |
| The sole counter bonus wins the duel | 72.4% [71.2, 73.6] (n = 10453) |
| Counter cycle | normal: 16254 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 31.3% [30.8, 31.9] (n = 32508) |
| Side with magic wins | 60.8% [59.7, 61.9] (n = 10189) |
| Own magic decided the duel | 19.2% [18.2, 20.3] (n = 10133) |
| Suppressed committed magic | armor-shatter: 22; beast-feral-rage: 2; beast-pack-call: 6; beast-savage-bite: 2; celestial-divine-blessing: 4; celestial-last-light: 2; celestial-purify: 10; dragon-dragonscale: 2; flame-blade: 21; iron-fortress: 24; knight-hold-the-line: 2; knight-rally-banner: 6; lightning-dash: 20; mage-arcane-surge: 2; mech-countermeasure: 2; mech-overclock: 2; mirror-curse: 16; ninja-assassins-mark: 2; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 25; spirit-mind-fog: 6; time-snare: 16; undead-deathless: 2; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 18 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1007 | 58.5% [54.2, 62.6] (n = 1007) |
| beast-feral-rage | 78 | 71.8% [56.2, 83.5] (n = 78) |
| beast-pack-call | 92 | 63.0% [48.9, 75.2] (n = 92) |
| beast-savage-bite | 80 | 60.0% [44.6, 73.7] (n = 80) |
| celestial-divine-blessing | 91 | 76.9% [63.0, 86.7] (n = 91) |
| celestial-last-light | 58 | 72.4% [54.3, 85.3] (n = 58) |
| celestial-purify | 251 | 59.0% [50.3, 67.1] (n = 251) |
| demon-blood-pact | 85 | 71.8% [56.9, 83.0] (n = 85) |
| demon-damnation | 90 | 58.9% [44.5, 71.9] (n = 90) |
| demon-hex-of-ruin | 91 | 83.5% [70.5, 91.5] (n = 91) |
| dragon-dragonfire | 247 | 58.7% [49.8, 67.0] (n = 247) |
| dragon-dragonscale | 76 | 73.7% [58.4, 84.8] (n = 76) |
| dragon-tyrants-roar | 101 | 67.3% [53.9, 78.4] (n = 101) |
| flame-blade | 1002 | 65.0% [60.7, 69.0] (n = 1002) |
| iron-fortress | 985 | 69.6% [65.5, 73.5] (n = 985) |
| knight-aegis | 75 | 62.7% [46.7, 76.3] (n = 75) |
| knight-hold-the-line | 88 | 71.6% [57.2, 82.6] (n = 88) |
| knight-rally-banner | 83 | 69.9% [54.8, 81.6] (n = 83) |
| lightning-dash | 686 | 67.1% [62.0, 71.8] (n = 686) |
| mage-arcane-surge | 112 | 65.2% [52.2, 76.3] (n = 112) |
| mage-counterspell | 55 | 49.1% [32.3, 66.1] (n = 55) |
| mage-transmutation | 59 | 33.9% [20.0, 51.2] (n = 59) |
| mech-adaptive-shift | 221 | 44.3% [35.3, 53.8] (n = 221) |
| mech-countermeasure | 97 | 53.6% [40.3, 66.4] (n = 97) |
| mech-overclock | 78 | 51.3% [36.6, 65.8] (n = 78) |
| mirror-curse | 709 | 42.2% [37.4, 47.1] (n = 709) |
| ninja-assassins-mark | 66 | 63.6% [47.2, 77.4] (n = 66) |
| ninja-shadow-feint | 73 | 45.2% [30.5, 60.8] (n = 73) |
| ninja-smoke-screen | 66 | 72.7% [55.8, 84.9] (n = 66) |
| pirate-broadside | 77 | 67.5% [51.9, 80.1] (n = 77) |
| pirate-plunder | 70 | 61.4% [45.2, 75.5] (n = 70) |
| pirate-victory-rum | 58 | 69.0% [51.5, 82.3] (n = 58) |
| samurai-focused-strike | 66 | 69.7% [52.7, 82.6] (n = 66) |
| samurai-perfect-parry | 78 | 69.2% [53.6, 81.4] (n = 78) |
| samurai-unwavering-blade | 76 | 60.5% [44.7, 74.4] (n = 76) |
| spell-shield | 1031 | 46.8% [42.7, 50.9] (n = 1031) |
| spirit-mind-fog | 193 | 67.4% [57.6, 75.8] (n = 193) |
| spirit-phantom-ward | 58 | 70.7% [52.9, 83.8] (n = 58) |
| spirit-spirit-silence | 67 | 56.7% [40.7, 71.5] (n = 67) |
| time-snare | 675 | 65.2% [60.0, 70.0] (n = 675) |
| undead-deathless | 90 | 72.2% [58.0, 83.0] (n = 90) |
| undead-grave-chill | 75 | 65.3% [49.8, 78.1] (n = 75) |
| undead-raise-the-fallen | 87 | 67.8% [53.4, 79.5] (n = 87) |
| weakening-curse | 686 | 64.6% [59.5, 69.3] (n = 686) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3128 (19.2%); chaotic-battlefield: 3340 (20.5%); heavy-fog: 3280 (20.2%); knights-kingdom: 3185 (19.6%); wind-festival: 3321 (20.4%) |
| Chosen by the previous loser | blood-moon: 2362; chaotic-battlefield: 2534; heavy-fog: 2434; knights-kingdom: 2417; wind-festival: 2507 |
| The chooser wins the duel | 47.8% [46.5, 49.0] (n = 12254) |
| The winner of duel 1 wins the set | 68.6% [66.6, 70.6] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.05, sd 0.46; max 8 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 47.0% [45.0, 48.9] (n = 4924) | 60.2% [58.3, 62.0] (n = 5133) | mean 5.50, sd 4.24 | 36.0% [31.6, 40.7] (n = 808) |
| special-mechanic | 49.9% [47.1, 52.6] (n = 2534) | 63.3% [60.8, 65.8] (n = 2679) | mean 5.43, sd 4.25 | 34.0% [28.4, 40.1] (n = 467) |
| universal-stat | 47.5% [45.6, 49.5] (n = 4796) | 59.0% [57.1, 60.8] (n = 5038) | mean 5.70, sd 4.39 | 61.9% [56.9, 66.6] (n = 774) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 3128 | 2362 | 48.1% [45.3, 50.9] (n = 2362) | 58.7% [55.9, 61.5] (n = 2433) | – | 57 |
| heavy-fog | universal-stat | 3280 | 2434 | 46.9% [44.2, 49.7] (n = 2434) | 59.2% [56.6, 61.8] (n = 2605) | – | 53 |
| knights-kingdom | faction | 3185 | 2417 | 45.5% [42.7, 48.3] (n = 2417) | 58.5% [55.8, 61.2] (n = 2556) | 66.4% [59.2, 72.9] (n = 351) | 56 |
| wind-festival | faction | 3321 | 2507 | 48.4% [45.7, 51.2] (n = 2507) | 61.8% [59.1, 64.4] (n = 2577) | 58.7% [51.6, 65.5] (n = 407) | 58 |
| chaotic-battlefield | special-mechanic | 3340 | 2534 | 49.9% [47.1, 52.6] (n = 2534) | 63.3% [60.8, 65.8] (n = 2679) | – | 48 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 33.44, sd 4.96; max 58 |
| Loser's power | mean 27.87, sd 4.43 |
| Margin | mean 5.57, sd 4.31; max 31 |
| Final power quantiles (10/25/50/75/90%) | 24 / 27 / 30 / 34 / 38 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.7% [58.6, 60.7] (n = 11039) |
| strength MODERATE | 47.3% [46.3, 48.3] (n = 12344) |
| strength STRONG | 42.2% [40.6, 43.9] (n = 5615) |
| strength EXCEPTIONAL | 41.5% [39.4, 43.7] (n = 3510) |
| stat total 15 | 38.7% [35.4, 42.0] (n = 1526) |
| stat total 16 | 43.8% [40.8, 46.7] (n = 1984) |
| stat total 17 | 43.9% [40.5, 47.4] (n = 1483) |
| stat total 18 | 41.6% [39.6, 43.6] (n = 4132) |
| stat total 19 | 45.1% [43.9, 46.4] (n = 8775) |
| stat total 20 | 52.7% [50.4, 54.9] (n = 3569) |
| stat total 21 | 59.1% [58.0, 60.2] (n = 10154) |
| stat total 22 | 66.1% [61.7, 70.2] (n = 885) |
| submitted stance ATTACK | 55.4% [54.3, 56.4] (n = 10823) |
| submitted stance DEFENSE | 49.0% [47.9, 50.1] (n = 10911) |
| submitted stance SPEED | 45.6% [44.5, 46.7] (n = 10774) |
| Own ability decisive (all fighters) | 12.2% [11.7, 12.7] (n = 32432) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| undead_bone_archer | Undead | WEAK | 21 | 146 | 108 | 87.0% [75.6, 93.6] (n = 108) | 56.8% [45.5, 67.5] (n = 146) | 61.1% [47.8, 73.0] (n = 108) | 11.1% [5.2, 22.2] (n = 108) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 198 | 172 | 76.7% [67.0, 84.3] (n = 172) | 50.5% [41.0, 60.0] (n = 198) | 98.8% [93.7, 99.8] (n = 172) | 16.3% [10.1, 25.3] (n = 172) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 182 | 143 | 74.8% [63.8, 83.3] (n = 143) | 64.8% [54.8, 73.7] (n = 182) | 34.3% [24.4, 45.7] (n = 143) | 8.4% [3.9, 17.1] (n = 143) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 142 | 118 | 72.0% [59.6, 81.8] (n = 118) | 53.5% [42.2, 64.5] (n = 142) | 94.9% [86.1, 98.3] (n = 118) | 17.8% [10.2, 29.2] (n = 118) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 162 | 137 | 71.5% [60.0, 80.8] (n = 137) | 55.6% [44.9, 65.8] (n = 162) | 20.4% [12.6, 31.4] (n = 137) | 2.9% [0.8, 10.0] (n = 137) | high |
| beast_silverback | Beast | MODERATE | 20 | 176 | 150 | 71.3% [60.4, 80.3] (n = 150) | 59.7% [49.3, 69.2] (n = 176) | 31.3% [22.0, 42.4] (n = 150) | 6.7% [2.9, 14.7] (n = 150) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 198 | 166 | 71.1% [60.5, 79.8] (n = 166) | 60.6% [51.0, 69.5] (n = 198) | 30.1% [21.4, 40.6] (n = 166) | 0.0% [0.0, 2.3] (n = 166) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 172 | 142 | 69.7% [58.3, 79.1] (n = 142) | 55.2% [45.0, 65.0] (n = 172) | 21.8% [13.9, 32.6] (n = 142) | 2.1% [0.5, 7.8] (n = 142) | high |
| undead_restless_shade | Undead | WEAK | 21 | 182 | 151 | 69.5% [58.4, 78.8] (n = 151) | 48.9% [38.9, 59.0] (n = 182) | 70.9% [59.8, 79.9] (n = 151) | 9.3% [4.6, 17.9] (n = 151) | high |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 208 | 174 | 69.0% [58.9, 77.5] (n = 174) | 60.1% [50.7, 68.8] (n = 208) | 42.5% [32.7, 53.0] (n = 174) | 7.5% [3.6, 14.8] (n = 174) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 168 | 130 | 68.5% [56.4, 78.4] (n = 130) | 53.6% [43.2, 63.6] (n = 168) | 20.0% [12.1, 31.3] (n = 130) | 6.9% [2.9, 15.5] (n = 130) | high |
| mech_rivet_trooper | Mech | WEAK | 21 | 156 | 132 | 68.2% [56.2, 78.2] (n = 132) | 61.5% [50.4, 71.6] (n = 156) | 30.3% [20.6, 42.2] (n = 132) | 5.3% [2.0, 13.1] (n = 132) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 174 | 140 | 65.7% [54.0, 75.8] (n = 140) | 69.0% [58.6, 77.7] (n = 174) | 84.3% [74.0, 91.0] (n = 140) | 14.3% [8.1, 24.0] (n = 140) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 166 | 148 | 65.5% [54.3, 75.3] (n = 148) | 59.6% [48.9, 69.5] (n = 166) | 38.5% [28.3, 49.8] (n = 148) | 0.0% [0.0, 2.5] (n = 148) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 154 | 117 | 65.0% [52.2, 75.9] (n = 117) | 57.1% [46.2, 67.5] (n = 154) | 27.4% [17.6, 39.9] (n = 117) | 7.0% [2.7, 16.6] (n = 115) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 536 | 435 | 64.4% [58.0, 70.2] (n = 435) | 50.6% [44.9, 56.2] (n = 536) | 70.3% [63.8, 76.1] (n = 435) | 10.6% [7.2, 15.2] (n = 435) | high |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 145 | 64.1% [52.8, 74.1] (n = 145) | 56.5% [46.5, 65.9] (n = 186) | 34.5% [24.6, 45.9] (n = 145) | 11.0% [5.7, 20.3] (n = 145) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 180 | 138 | 63.8% [52.2, 73.9] (n = 138) | 50.6% [40.8, 60.3] (n = 180) | 60.1% [48.6, 70.6] (n = 138) | 15.9% [9.1, 26.4] (n = 138) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 152 | 137 | 63.5% [51.6, 73.9] (n = 137) | 55.9% [45.1, 66.2] (n = 152) | 9.5% [4.6, 18.5] (n = 137) | 0.7% [0.1, 4.0] (n = 137) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 220 | 185 | 63.2% [53.2, 72.3] (n = 185) | 49.1% [40.2, 58.1] (n = 220) | 31.9% [23.3, 42.0] (n = 185) | 7.6% [3.7, 14.8] (n = 185) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 200 | 154 | 63.0% [51.9, 72.9] (n = 154) | 58.5% [48.9, 67.5] (n = 200) | 35.1% [25.3, 46.2] (n = 154) | 9.1% [4.5, 17.6] (n = 154) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 162 | 129 | 62.8% [50.8, 73.4] (n = 129) | 53.1% [42.6, 63.3] (n = 162) | 33.3% [23.1, 45.4] (n = 129) | 7.8% [3.4, 16.9] (n = 129) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 208 | 161 | 62.1% [51.4, 71.8] (n = 161) | 49.0% [39.8, 58.3] (n = 208) | 98.8% [93.3, 99.8] (n = 161) | 13.5% [7.8, 22.5] (n = 155) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 552 | 456 | 61.8% [55.4, 67.9] (n = 456) | 55.4% [49.7, 61.0] (n = 552) | 23.2% [18.3, 29.1] (n = 456) | 6.6% [4.0, 10.5] (n = 456) | high |
| mage_ley_walker | Mage | WEAK | 21 | 188 | 162 | 61.7% [50.9, 71.5] (n = 162) | 51.6% [41.8, 61.3] (n = 188) | 45.7% [35.4, 56.3] (n = 162) | 2.5% [0.7, 8.6] (n = 162) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 192 | 162 | 61.7% [50.8, 71.6] (n = 162) | 57.8% [48.0, 67.1] (n = 192) | 21.0% [13.5, 31.1] (n = 162) | 3.7% [1.3, 10.3] (n = 162) |  |
| mech_steam_golem | Mech | WEAK | 21 | 176 | 130 | 61.5% [49.4, 72.4] (n = 130) | 59.1% [48.8, 68.7] (n = 176) | 18.5% [10.9, 29.5] (n = 130) | 3.1% [0.8, 10.5] (n = 130) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 188 | 150 | 61.3% [50.2, 71.4] (n = 150) | 52.7% [42.8, 62.3] (n = 188) | 6.7% [2.9, 14.7] (n = 150) | 1.3% [0.2, 7.2] (n = 150) |  |
| beast_wild_boar | Beast | WEAK | 21 | 192 | 144 | 61.1% [49.7, 71.4] (n = 144) | 57.8% [48.0, 67.1] (n = 192) | 13.9% [7.7, 23.7] (n = 144) | 2.8% [0.8, 9.6] (n = 144) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 530 | 410 | 60.7% [54.0, 67.1] (n = 410) | 51.5% [45.7, 57.3] (n = 530) | 75.6% [69.2, 81.0] (n = 410) | 15.6% [11.3, 21.1] (n = 410) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 184 | 154 | 60.4% [49.2, 70.6] (n = 154) | 60.3% [50.3, 69.6] (n = 184) | 20.1% [12.8, 30.1] (n = 154) | 5.2% [2.0, 12.6] (n = 154) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 174 | 121 | 60.3% [47.8, 71.7] (n = 121) | 51.1% [41.0, 61.2] (n = 174) | 88.4% [78.0, 94.3] (n = 121) | 24.0% [15.0, 36.0] (n = 121) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 188 | 153 | 60.1% [49.1, 70.2] (n = 153) | 50.0% [40.2, 59.8] (n = 188) | 17.0% [10.2, 27.0] (n = 153) | 1.3% [0.2, 7.0] (n = 153) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 156 | 120 | 60.0% [47.4, 71.4] (n = 120) | 53.8% [43.1, 64.2] (n = 156) | 43.3% [31.6, 55.9] (n = 120) | 3.3% [0.9, 11.4] (n = 120) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 158 | 124 | 59.7% [47.5, 70.8] (n = 124) | 60.1% [49.2, 70.2] (n = 158) | 96.8% [89.0, 99.1] (n = 124) | 36.3% [25.7, 48.4] (n = 124) |  |
| knight_iron_charger | Knight | WEAK | 21 | 154 | 114 | 59.6% [47.1, 71.0] (n = 114) | 50.6% [39.9, 61.4] (n = 154) | 8.8% [3.8, 18.9] (n = 114) | 1.8% [0.3, 9.3] (n = 114) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 182 | 158 | 58.9% [47.8, 69.1] (n = 158) | 58.8% [48.7, 68.2] (n = 182) | 26.6% [18.1, 37.3] (n = 158) | 5.1% [2.0, 12.3] (n = 158) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 582 | 472 | 58.5% [52.1, 64.6] (n = 472) | 50.2% [44.8, 55.6] (n = 582) | 26.7% [21.4, 32.7] (n = 472) | 4.4% [2.5, 7.8] (n = 472) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 160 | 139 | 58.3% [46.7, 69.0] (n = 139) | 61.3% [50.6, 70.9] (n = 160) | 37.4% [27.1, 49.0] (n = 139) | 3.6% [1.3, 9.3] (n = 139) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 522 | 407 | 58.0% [51.2, 64.5] (n = 407) | 54.6% [48.8, 60.2] (n = 522) | 25.6% [20.1, 31.9] (n = 407) | 4.9% [2.7, 8.7] (n = 407) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 202 | 171 | 57.9% [47.5, 67.6] (n = 171) | 56.9% [47.4, 65.9] (n = 202) | 31.0% [22.3, 41.3] (n = 171) | 7.0% [3.3, 14.4] (n = 171) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 176 | 140 | 57.9% [46.3, 68.6] (n = 140) | 56.3% [45.9, 66.1] (n = 176) | 32.9% [23.0, 44.5] (n = 140) | 10.0% [4.9, 19.2] (n = 140) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 548 | 431 | 57.8% [51.4, 63.9] (n = 431) | 49.6% [44.1, 55.2] (n = 548) | 18.6% [13.9, 24.3] (n = 431) | 3.7% [1.9, 7.0] (n = 429) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 196 | 163 | 57.7% [46.9, 67.8] (n = 163) | 45.9% [36.7, 55.5] (n = 196) | 93.9% [86.4, 97.4] (n = 163) | 36.8% [27.2, 47.6] (n = 163) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 542 | 432 | 57.2% [50.6, 63.5] (n = 432) | 52.2% [46.5, 57.8] (n = 542) | 28.5% [22.8, 35.0] (n = 432) | 12.1% [8.4, 17.2] (n = 428) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 174 | 142 | 57.0% [45.6, 67.8] (n = 142) | 50.0% [39.9, 60.1] (n = 174) | 40.1% [29.6, 51.6] (n = 142) | 12.0% [6.4, 21.4] (n = 142) |  |
| mech_signal_relay | Mech | WEAK | 21 | 186 | 139 | 56.8% [44.9, 68.0] (n = 139) | 50.0% [40.3, 59.7] (n = 186) | 20.9% [13.0, 31.7] (n = 139) | 1.4% [0.3, 7.7] (n = 139) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 196 | 148 | 56.8% [45.4, 67.4] (n = 148) | 61.2% [51.4, 70.2] (n = 196) | 28.4% [19.4, 39.5] (n = 148) | 1.4% [0.2, 7.3] (n = 148) |  |
| mage_battle_mage | Mage | WEAK | 21 | 168 | 136 | 56.6% [44.9, 67.7] (n = 136) | 52.4% [42.0, 62.6] (n = 168) | 35.3% [25.1, 47.0] (n = 136) | 2.9% [0.8, 10.1] (n = 136) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 176 | 140 | 56.4% [45.2, 67.0] (n = 140) | 46.6% [36.9, 56.6] (n = 176) | 41.4% [30.5, 53.2] (n = 140) | 7.1% [3.2, 15.1] (n = 140) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 174 | 133 | 56.4% [44.5, 67.6] (n = 133) | 48.9% [38.7, 59.1] (n = 174) | 69.9% [58.1, 79.6] (n = 133) | 10.5% [5.2, 20.2] (n = 133) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 142 | 123 | 56.1% [43.7, 67.8] (n = 123) | 52.8% [41.4, 63.9] (n = 142) | 34.1% [23.6, 46.6] (n = 123) | 0.8% [0.1, 4.4] (n = 123) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 134 | 56.0% [44.2, 67.1] (n = 134) | 59.6% [49.1, 69.4] (n = 166) | 39.6% [28.8, 51.4] (n = 134) | 8.2% [3.8, 17.0] (n = 134) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 168 | 134 | 56.0% [44.2, 67.1] (n = 134) | 59.5% [49.0, 69.3] (n = 168) | 95.5% [87.6, 98.5] (n = 134) | 23.9% [15.4, 35.1] (n = 134) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 174 | 143 | 55.9% [44.6, 66.7] (n = 143) | 50.0% [39.9, 60.1] (n = 174) | 25.2% [16.7, 36.2] (n = 143) | 1.4% [0.2, 7.5] (n = 143) |  |
| demon_night_terror | Demon | MODERATE | 19 | 162 | 131 | 55.7% [43.8, 67.0] (n = 131) | 48.1% [37.7, 58.7] (n = 162) | 44.3% [32.9, 56.3] (n = 131) | 15.3% [8.7, 25.5] (n = 131) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 146 | 108 | 55.6% [42.6, 67.8] (n = 108) | 47.3% [36.4, 58.3] (n = 146) | 92.6% [82.4, 97.1] (n = 108) | 10.2% [4.7, 20.7] (n = 108) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 176 | 137 | 55.5% [44.2, 66.2] (n = 137) | 59.1% [48.9, 68.6] (n = 176) | 59.1% [47.6, 69.7] (n = 137) | 25.5% [16.9, 36.6] (n = 137) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 182 | 145 | 55.2% [43.8, 66.0] (n = 145) | 51.6% [41.6, 61.5] (n = 182) | 34.5% [24.6, 45.9] (n = 145) | 2.8% [0.8, 9.5] (n = 145) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 190 | 161 | 54.7% [43.7, 65.2] (n = 161) | 50.0% [40.3, 59.7] (n = 190) | 26.1% [17.7, 36.7] (n = 161) | 5.6% [2.4, 12.6] (n = 161) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 158 | 54.4% [43.5, 64.9] (n = 158) | 50.0% [40.6, 59.4] (n = 198) | 97.5% [91.2, 99.3] (n = 158) | 36.7% [27.2, 47.4] (n = 158) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 176 | 136 | 54.4% [42.8, 65.5] (n = 136) | 55.7% [45.4, 65.5] (n = 176) | 13.2% [7.1, 23.3] (n = 136) | 3.7% [1.2, 10.6] (n = 136) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 178 | 149 | 54.4% [43.1, 65.2] (n = 149) | 48.3% [38.5, 58.2] (n = 178) | 98.0% [92.5, 99.5] (n = 149) | 14.8% [8.4, 24.5] (n = 149) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 184 | 149 | 54.4% [43.0, 65.3] (n = 149) | 56.0% [46.0, 65.5] (n = 184) | 26.2% [17.6, 37.0] (n = 149) | 7.4% [3.4, 15.4] (n = 149) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 528 | 414 | 54.1% [47.3, 60.8] (n = 414) | 50.2% [44.5, 55.9] (n = 528) | 16.2% [11.9, 21.7] (n = 414) | 1.9% [0.8, 4.8] (n = 414) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 170 | 135 | 54.1% [42.3, 65.4] (n = 135) | 46.5% [36.4, 56.8] (n = 170) | 97.0% [89.8, 99.2] (n = 135) | 31.9% [22.1, 43.6] (n = 135) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 190 | 152 | 53.9% [42.9, 64.6] (n = 152) | 47.9% [38.2, 57.8] (n = 190) | 75.7% [65.0, 83.9] (n = 152) | 21.1% [13.5, 31.3] (n = 152) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 172 | 143 | 53.8% [42.6, 64.8] (n = 143) | 50.6% [40.5, 60.6] (n = 172) | 100.0% [97.4, 100.0] (n = 143) | 15.4% [9.1, 24.9] (n = 143) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 184 | 145 | 53.8% [42.3, 64.9] (n = 145) | 50.5% [40.8, 60.3] (n = 184) | 98.6% [92.6, 99.8] (n = 145) | 46.0% [35.0, 57.5] (n = 139) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 148 | 128 | 53.1% [41.3, 64.7] (n = 128) | 56.8% [45.4, 67.4] (n = 148) | 28.1% [18.6, 40.1] (n = 128) | 3.1% [0.9, 10.7] (n = 128) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 180 | 160 | 53.1% [42.5, 63.5] (n = 160) | 50.0% [40.1, 59.9] (n = 180) | 28.7% [20.0, 39.5] (n = 160) | 10.6% [5.6, 19.1] (n = 160) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 204 | 157 | 52.9% [41.9, 63.6] (n = 157) | 58.8% [49.3, 67.7] (n = 204) | 40.8% [30.7, 51.6] (n = 157) | 11.5% [6.3, 20.1] (n = 157) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 190 | 161 | 52.8% [42.2, 63.2] (n = 161) | 53.7% [43.7, 63.4] (n = 190) | 97.5% [91.4, 99.3] (n = 161) | 39.1% [29.3, 49.9] (n = 161) |  |
| beast_den_mother | Beast | MODERATE | 20 | 206 | 169 | 52.7% [42.0, 63.1] (n = 169) | 59.7% [50.2, 68.5] (n = 206) | 37.9% [28.2, 48.6] (n = 169) | 1.2% [0.2, 6.6] (n = 165) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 170 | 139 | 52.5% [41.1, 63.6] (n = 139) | 57.6% [47.2, 67.5] (n = 170) | 94.2% [86.1, 97.7] (n = 139) | 20.1% [12.5, 30.8] (n = 139) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 166 | 126 | 52.4% [40.4, 64.1] (n = 126) | 56.0% [45.5, 66.0] (n = 166) | 25.4% [16.4, 37.1] (n = 126) | 3.2% [0.9, 10.9] (n = 126) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 138 | 109 | 52.3% [39.8, 64.5] (n = 109) | 50.7% [39.5, 61.9] (n = 138) | 94.5% [85.0, 98.1] (n = 109) | 13.8% [7.3, 24.5] (n = 109) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 152 | 117 | 52.1% [39.7, 64.3] (n = 117) | 50.7% [39.9, 61.4] (n = 152) | 98.3% [90.9, 99.7] (n = 117) | 31.6% [21.3, 44.2] (n = 117) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 184 | 152 | 52.0% [41.0, 62.8] (n = 152) | 51.1% [41.0, 61.1] (n = 184) | 97.4% [90.9, 99.3] (n = 152) | 42.8% [32.3, 53.9] (n = 152) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 194 | 154 | 51.9% [41.1, 62.6] (n = 154) | 45.4% [36.2, 54.8] (n = 194) | 53.9% [42.6, 64.8] (n = 154) | 10.4% [5.3, 19.2] (n = 154) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 224 | 191 | 51.8% [42.0, 61.5] (n = 191) | 51.8% [42.8, 60.7] (n = 224) | 95.8% [89.7, 98.4] (n = 191) | 8.9% [4.9, 15.6] (n = 191) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 180 | 153 | 51.6% [40.8, 62.3] (n = 153) | 48.3% [38.4, 58.3] (n = 180) | 59.5% [48.1, 69.9] (n = 153) | 8.5% [4.1, 16.7] (n = 153) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 164 | 136 | 51.5% [39.8, 63.0] (n = 136) | 45.1% [34.9, 55.7] (n = 164) | 17.6% [10.4, 28.4] (n = 136) | 1.5% [0.3, 7.9] (n = 136) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 178 | 146 | 51.4% [40.4, 62.2] (n = 146) | 48.3% [38.4, 58.3] (n = 178) | 42.5% [31.7, 54.0] (n = 146) | 5.5% [2.1, 13.3] (n = 146) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 180 | 148 | 51.4% [40.2, 62.4] (n = 148) | 49.4% [39.4, 59.5] (n = 180) | 27.7% [18.9, 38.7] (n = 148) | 10.8% [5.7, 19.5] (n = 148) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 200 | 160 | 51.2% [40.9, 61.5] (n = 160) | 43.0% [34.0, 52.5] (n = 200) | 36.9% [27.1, 47.9] (n = 160) | 3.1% [1.0, 9.1] (n = 160) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 174 | 147 | 51.0% [40.1, 61.9] (n = 147) | 50.6% [40.5, 60.6] (n = 174) | 36.7% [26.8, 48.0] (n = 147) | 4.1% [1.4, 11.3] (n = 147) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 184 | 147 | 51.0% [40.1, 61.8] (n = 147) | 48.9% [39.2, 58.8] (n = 184) | 94.6% [86.8, 97.9] (n = 147) | 13.6% [7.6, 23.3] (n = 147) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 542 | 471 | 51.0% [44.6, 57.3] (n = 471) | 45.9% [40.4, 51.5] (n = 542) | 96.8% [93.8, 98.4] (n = 471) | 17.9% [13.7, 23.1] (n = 469) |  |
| beast_cave_bear | Beast | WEAK | 21 | 222 | 175 | 50.9% [40.9, 60.8] (n = 175) | 57.7% [48.6, 66.2] (n = 222) | 26.9% [18.7, 37.0] (n = 175) | 3.4% [1.2, 9.6] (n = 175) |  |
| undead_revenant | Undead | MODERATE | 19 | 164 | 130 | 50.8% [39.1, 62.4] (n = 130) | 50.0% [39.8, 60.2] (n = 164) | 17.7% [10.3, 28.6] (n = 130) | 6.9% [2.9, 15.5] (n = 130) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 562 | 471 | 50.7% [44.5, 56.9] (n = 471) | 50.5% [44.9, 56.1] (n = 562) | 98.3% [95.7, 99.3] (n = 471) | 18.3% [13.9, 23.8] (n = 469) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 192 | 144 | 50.0% [38.9, 61.1] (n = 144) | 52.1% [42.4, 61.6] (n = 192) | 91.7% [83.0, 96.1] (n = 144) | 24.3% [16.1, 35.0] (n = 144) |  |
| mech_assimilator | Mech | STRONG | 18 | 186 | 138 | 50.0% [38.9, 61.1] (n = 138) | 54.8% [45.2, 64.2] (n = 186) | 69.6% [57.5, 79.4] (n = 138) | 24.6% [16.2, 35.7] (n = 138) |  |
| mech_logic_core | Mech | MODERATE | 20 | 538 | 449 | 49.7% [43.4, 56.0] (n = 449) | 45.2% [39.6, 50.9] (n = 538) | 52.6% [45.8, 59.2] (n = 449) | 11.1% [7.7, 15.9] (n = 449) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 168 | 149 | 49.7% [39.0, 60.4] (n = 149) | 40.5% [30.8, 50.9] (n = 168) | 1.3% [0.2, 7.2] (n = 149) | 1.3% [0.2, 7.2] (n = 149) |  |
| mech_gear_scout | Mech | WEAK | 21 | 582 | 474 | 49.4% [43.2, 55.6] (n = 474) | 46.0% [40.7, 51.5] (n = 582) | 33.3% [27.6, 39.6] (n = 474) | 5.7% [3.4, 9.4] (n = 474) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 194 | 154 | 49.4% [38.5, 60.3] (n = 154) | 50.0% [40.3, 59.7] (n = 194) | 100.0% [97.6, 100.0] (n = 154) | 27.3% [18.6, 38.1] (n = 154) |  |
| undead_grave_digger | Undead | WEAK | 21 | 186 | 154 | 49.4% [38.8, 60.0] (n = 154) | 48.9% [39.2, 58.8] (n = 186) | 34.4% [24.8, 45.5] (n = 154) | 6.5% [2.8, 14.3] (n = 154) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 184 | 142 | 49.3% [37.8, 60.8] (n = 142) | 47.8% [38.1, 57.7] (n = 184) | 100.0% [97.4, 100.0] (n = 142) | 11.4% [5.9, 21.0] (n = 140) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 176 | 140 | 49.3% [38.2, 60.5] (n = 140) | 58.5% [48.5, 67.9] (n = 176) | 54.3% [42.6, 65.6] (n = 140) | 12.1% [6.5, 21.5] (n = 140) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 544 | 467 | 48.6% [42.3, 54.9] (n = 467) | 46.5% [40.9, 52.2] (n = 544) | 30.6% [25.0, 36.9] (n = 467) | 13.3% [9.5, 18.2] (n = 467) |  |
| undead_banshee | Undead | STRONG | 18 | 178 | 142 | 48.6% [37.6, 59.8] (n = 142) | 46.1% [36.3, 56.1] (n = 178) | 95.8% [88.3, 98.6] (n = 142) | 23.9% [15.7, 34.8] (n = 142) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 158 | 130 | 48.5% [37.2, 59.9] (n = 130) | 42.4% [32.4, 53.1] (n = 158) | 90.8% [81.3, 95.7] (n = 130) | 13.8% [7.8, 23.5] (n = 130) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 160 | 122 | 48.4% [36.3, 60.6] (n = 122) | 50.6% [40.0, 61.2] (n = 160) | 44.3% [32.6, 56.6] (n = 122) | 6.6% [2.6, 15.7] (n = 122) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 556 | 447 | 48.3% [42.0, 54.7] (n = 447) | 47.3% [41.7, 52.9] (n = 556) | 36.7% [30.7, 43.1] (n = 447) | 2.9% [1.4, 6.0] (n = 447) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 220 | 154 | 48.1% [37.4, 58.9] (n = 154) | 46.8% [37.9, 56.0] (n = 220) | 31.2% [21.9, 42.2] (n = 154) | 11.7% [6.3, 20.7] (n = 154) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 142 | 47.9% [36.8, 59.2] (n = 142) | 53.6% [43.2, 63.6] (n = 168) | 100.0% [97.4, 100.0] (n = 142) | 29.6% [20.3, 40.9] (n = 142) |  |
| demon_soul_taker | Demon | STRONG | 18 | 216 | 180 | 47.8% [37.9, 57.8] (n = 180) | 45.8% [37.0, 54.9] (n = 216) | 93.3% [86.2, 96.9] (n = 180) | 19.4% [12.7, 28.6] (n = 180) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 188 | 153 | 47.7% [37.0, 58.7] (n = 153) | 48.4% [38.6, 58.3] (n = 188) | 52.9% [41.9, 63.7] (n = 153) | 11.8% [6.3, 20.9] (n = 153) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 148 | 124 | 47.6% [35.7, 59.7] (n = 124) | 48.6% [37.8, 59.7] (n = 148) | 88.7% [78.5, 94.4] (n = 124) | 22.6% [14.1, 34.1] (n = 124) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 540 | 446 | 47.5% [41.2, 53.9] (n = 446) | 48.3% [42.6, 54.1] (n = 540) | 36.5% [30.6, 43.0] (n = 446) | 12.6% [8.9, 17.5] (n = 444) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 178 | 135 | 47.4% [36.1, 59.0] (n = 135) | 53.4% [43.3, 63.2] (n = 178) | 54.8% [43.0, 66.1] (n = 135) | 10.4% [5.1, 19.9] (n = 135) |  |
| mage_storm_caller | Mage | STRONG | 18 | 160 | 122 | 46.7% [34.8, 59.0] (n = 122) | 51.2% [40.9, 61.5] (n = 160) | 96.7% [89.0, 99.1] (n = 122) | 18.9% [11.4, 29.6] (n = 122) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 168 | 135 | 46.7% [35.4, 58.3] (n = 135) | 52.4% [42.0, 62.6] (n = 168) | 77.8% [66.8, 85.9] (n = 135) | 17.8% [10.7, 28.0] (n = 135) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 156 | 125 | 46.4% [34.8, 58.4] (n = 125) | 56.4% [45.4, 66.9] (n = 156) | 33.6% [23.3, 45.8] (n = 125) | 12.0% [6.2, 22.1] (n = 125) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 162 | 134 | 46.3% [34.9, 58.1] (n = 134) | 38.3% [28.4, 49.2] (n = 162) | 41.8% [30.7, 53.7] (n = 134) | 13.4% [7.2, 23.6] (n = 134) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 184 | 147 | 46.3% [35.6, 57.3] (n = 147) | 44.0% [34.5, 54.0] (n = 184) | 100.0% [97.5, 100.0] (n = 147) | 28.0% [19.1, 38.9] (n = 143) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 138 | 45.7% [34.5, 57.3] (n = 138) | 53.2% [43.2, 63.0] (n = 188) | 98.6% [92.2, 99.7] (n = 138) | 34.8% [24.7, 46.4] (n = 138) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 160 | 138 | 44.9% [33.9, 56.5] (n = 138) | 41.3% [31.2, 52.1] (n = 160) | 92.8% [84.1, 96.9] (n = 138) | 10.1% [5.1, 19.0] (n = 138) |  |
| undead_grave_warden | Undead | STRONG | 18 | 142 | 104 | 44.2% [31.8, 57.4] (n = 104) | 43.0% [32.5, 54.1] (n = 142) | 94.2% [84.4, 98.0] (n = 104) | 16.3% [9.2, 27.3] (n = 104) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 178 | 153 | 43.8% [33.2, 55.0] (n = 153) | 52.2% [42.2, 62.2] (n = 178) | 79.1% [68.7, 86.7] (n = 153) | 13.7% [7.8, 23.1] (n = 153) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 174 | 142 | 43.7% [32.8, 55.2] (n = 142) | 47.1% [37.3, 57.2] (n = 174) | 40.8% [30.2, 52.4] (n = 142) | 15.5% [8.9, 25.7] (n = 142) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 156 | 134 | 43.3% [32.3, 55.0] (n = 134) | 38.5% [28.6, 49.4] (n = 156) | 20.9% [12.8, 32.1] (n = 134) | 6.0% [2.3, 14.4] (n = 134) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 188 | 155 | 43.2% [32.9, 54.2] (n = 155) | 50.5% [40.8, 60.3] (n = 188) | 100.0% [97.6, 100.0] (n = 155) | 22.6% [14.8, 32.9] (n = 155) |  |
| mech_power_converter | Mech | MODERATE | 19 | 188 | 158 | 43.0% [33.1, 53.5] (n = 158) | 49.5% [40.2, 58.8] (n = 188) | 36.1% [26.8, 46.5] (n = 158) | 5.1% [2.0, 12.2] (n = 158) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 610 | 516 | 43.0% [37.2, 49.0] (n = 516) | 45.7% [40.5, 51.0] (n = 610) | 88.6% [84.0, 92.0] (n = 516) | 14.9% [11.2, 19.7] (n = 516) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 552 | 466 | 42.9% [36.9, 49.2] (n = 466) | 48.7% [43.1, 54.4] (n = 552) | 39.5% [33.4, 45.9] (n = 466) | 10.5% [7.2, 15.0] (n = 466) |  |
| mage_chronomancer | Mage | STRONG | 17 | 178 | 145 | 42.8% [32.2, 54.1] (n = 145) | 43.8% [34.2, 53.9] (n = 178) | 97.2% [90.5, 99.2] (n = 145) | 17.9% [10.9, 28.0] (n = 145) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 176 | 148 | 42.6% [32.0, 53.8] (n = 148) | 51.1% [41.0, 61.2] (n = 176) | 74.3% [63.3, 82.9] (n = 148) | 14.2% [8.1, 23.8] (n = 148) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 190 | 141 | 42.6% [31.8, 54.1] (n = 141) | 45.3% [35.8, 55.1] (n = 190) | 29.8% [20.4, 41.3] (n = 141) | 11.3% [5.9, 20.8] (n = 141) |  |
| undead_ghoul | Undead | MODERATE | 19 | 180 | 151 | 42.4% [32.0, 53.5] (n = 151) | 47.8% [37.8, 58.0] (n = 180) | 98.7% [92.9, 99.8] (n = 151) | 9.3% [4.7, 17.5] (n = 151) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 182 | 142 | 42.3% [31.7, 53.5] (n = 142) | 54.4% [44.5, 64.0] (n = 182) | 33.1% [23.3, 44.7] (n = 142) | 15.5% [8.9, 25.7] (n = 142) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 183 | 42.1% [32.6, 52.1] (n = 183) | 45.1% [36.0, 54.6] (n = 204) | 96.7% [90.8, 98.9] (n = 183) | 27.9% [19.7, 37.8] (n = 183) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 138 | 42.0% [31.1, 53.8] (n = 138) | 45.2% [35.1, 55.7] (n = 166) | 97.1% [90.0, 99.2] (n = 138) | 29.7% [20.3, 41.2] (n = 138) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 166 | 136 | 41.9% [31.0, 53.7] (n = 136) | 44.0% [33.9, 54.6] (n = 166) | 98.5% [92.1, 99.7] (n = 136) | 36.0% [25.7, 47.8] (n = 136) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 141 | 41.8% [31.1, 53.5] (n = 141) | 50.6% [40.5, 60.6] (n = 180) | 98.6% [92.4, 99.7] (n = 141) | 29.1% [19.8, 40.5] (n = 141) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 192 | 153 | 41.8% [31.6, 52.8] (n = 153) | 55.7% [45.9, 65.1] (n = 192) | 98.7% [93.0, 99.8] (n = 153) | 13.7% [8.0, 22.4] (n = 153) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 182 | 144 | 41.7% [31.4, 52.7] (n = 144) | 51.1% [41.3, 60.9] (n = 182) | 32.6% [23.2, 43.7] (n = 144) | 1.4% [0.2, 7.5] (n = 144) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 186 | 161 | 41.6% [31.5, 52.4] (n = 161) | 48.4% [38.5, 58.4] (n = 186) | 98.8% [93.3, 99.8] (n = 161) | 14.3% [8.3, 23.4] (n = 161) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 168 | 130 | 41.5% [30.5, 53.5] (n = 130) | 42.3% [32.4, 52.7] (n = 168) | 33.8% [23.7, 45.8] (n = 130) | 6.2% [2.4, 14.8] (n = 130) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 176 | 145 | 41.4% [31.3, 52.2] (n = 145) | 50.6% [40.8, 60.3] (n = 176) | 97.9% [92.4, 99.5] (n = 145) | 26.9% [18.4, 37.5] (n = 145) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 182 | 155 | 41.3% [31.2, 52.2] (n = 155) | 48.4% [38.6, 58.3] (n = 182) | 89.7% [80.9, 94.7] (n = 155) | 23.2% [15.4, 33.4] (n = 155) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 176 | 148 | 41.2% [30.8, 52.5] (n = 148) | 42.6% [33.0, 52.9] (n = 176) | 25.7% [17.1, 36.6] (n = 148) | 5.4% [2.1, 13.1] (n = 148) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 198 | 170 | 41.2% [31.4, 51.7] (n = 170) | 53.5% [44.0, 62.9] (n = 198) | 11.8% [6.5, 20.3] (n = 170) | 2.9% [1.0, 8.6] (n = 170) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 168 | 146 | 41.1% [30.5, 52.6] (n = 146) | 46.4% [36.3, 56.9] (n = 168) | 30.1% [20.8, 41.4] (n = 146) | 8.2% [3.8, 16.8] (n = 146) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 194 | 150 | 40.7% [30.3, 51.9] (n = 150) | 50.5% [40.8, 60.2] (n = 194) | 12.7% [7.0, 21.9] (n = 150) | 2.7% [0.7, 9.2] (n = 150) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 186 | 155 | 40.6% [30.5, 51.7] (n = 155) | 44.1% [34.5, 54.1] (n = 186) | 34.8% [25.2, 45.9] (n = 155) | 7.7% [3.6, 15.9] (n = 155) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 156 | 121 | 40.5% [29.2, 52.9] (n = 121) | 39.1% [29.1, 50.1] (n = 156) | 96.7% [88.7, 99.1] (n = 121) | 36.4% [25.6, 48.6] (n = 121) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 202 | 171 | 39.8% [30.0, 50.4] (n = 171) | 48.5% [39.2, 58.0] (n = 202) | 95.3% [88.7, 98.1] (n = 171) | 13.5% [7.7, 22.6] (n = 163) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 178 | 149 | 39.6% [29.6, 50.5] (n = 149) | 44.4% [34.7, 54.6] (n = 178) | 100.0% [97.5, 100.0] (n = 149) | 13.8% [7.8, 23.3] (n = 145) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 166 | 142 | 39.4% [28.9, 51.1] (n = 142) | 46.4% [36.2, 56.8] (n = 166) | 38.0% [27.6, 49.7] (n = 142) | 1.4% [0.2, 7.6] (n = 142) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 132 | 39.4% [28.4, 51.6] (n = 132) | 51.8% [41.4, 62.0] (n = 168) | 100.0% [97.2, 100.0] (n = 132) | 4.8% [1.6, 13.1] (n = 126) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 164 | 138 | 39.1% [28.6, 50.8] (n = 138) | 45.7% [35.6, 56.3] (n = 164) | 98.6% [92.2, 99.7] (n = 138) | 11.6% [6.1, 20.9] (n = 138) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 518 | 423 | 38.8% [32.6, 45.4] (n = 423) | 42.5% [36.9, 48.3] (n = 518) | 71.2% [64.6, 77.0] (n = 423) | 13.7% [9.8, 18.9] (n = 423) |  |
| undead_wraith | Undead | MODERATE | 19 | 170 | 137 | 38.7% [28.1, 50.5] (n = 137) | 46.5% [36.3, 56.9] (n = 170) | 42.3% [31.4, 54.1] (n = 137) | 8.8% [4.1, 17.8] (n = 137) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 204 | 165 | 38.2% [28.8, 48.5] (n = 165) | 50.5% [41.4, 59.6] (n = 204) | 20.0% [12.8, 29.9] (n = 165) | 3.0% [1.0, 8.8] (n = 165) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 192 | 155 | 38.1% [28.2, 49.0] (n = 155) | 46.4% [37.1, 55.9] (n = 192) | 91.0% [82.5, 95.6] (n = 155) | 28.8% [19.8, 39.8] (n = 153) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 156 | 132 | 37.9% [27.3, 49.8] (n = 132) | 57.7% [46.9, 67.8] (n = 156) | 27.3% [18.0, 39.1] (n = 132) | 3.1% [0.8, 10.6] (n = 130) |  |
| mech_siege_frame | Mech | STRONG | 18 | 532 | 422 | 37.7% [31.5, 44.3] (n = 422) | 44.0% [38.3, 49.8] (n = 532) | 68.0% [61.5, 73.8] (n = 422) | 18.0% [13.4, 23.7] (n = 422) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 154 | 37.7% [27.7, 48.8] (n = 154) | 44.9% [35.6, 54.6] (n = 196) | 100.0% [97.6, 100.0] (n = 154) | 17.5% [10.7, 27.4] (n = 154) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 176 | 139 | 37.4% [27.0, 49.2] (n = 139) | 53.4% [43.1, 63.5] (n = 176) | 25.9% [17.1, 37.3] (n = 139) | 7.9% [3.6, 16.4] (n = 139) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 182 | 156 | 37.2% [27.2, 48.4] (n = 156) | 49.5% [39.8, 59.1] (n = 182) | 28.2% [19.5, 38.9] (n = 156) | 5.8% [2.4, 13.0] (n = 156) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 148 | 37.2% [27.2, 48.3] (n = 148) | 48.4% [38.9, 58.1] (n = 192) | 100.0% [97.5, 100.0] (n = 148) | 27.7% [19.0, 38.5] (n = 148) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 202 | 178 | 37.1% [27.8, 47.4] (n = 178) | 55.0% [45.5, 64.1] (n = 202) | 31.5% [22.8, 41.6] (n = 178) | 11.2% [6.2, 19.5] (n = 178) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 220 | 176 | 36.9% [27.7, 47.2] (n = 176) | 51.4% [42.4, 60.2] (n = 220) | 37.5% [28.2, 47.8] (n = 176) | 4.0% [1.5, 10.0] (n = 176) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 590 | 492 | 36.8% [31.2, 42.8] (n = 492) | 44.9% [39.6, 50.4] (n = 590) | 96.3% [93.2, 98.1] (n = 492) | 16.9% [12.8, 21.9] (n = 492) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 162 | 128 | 35.9% [25.2, 48.3] (n = 128) | 39.5% [29.8, 50.1] (n = 162) | 98.4% [91.7, 99.7] (n = 128) | 15.6% [8.8, 26.3] (n = 128) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 184 | 148 | 35.8% [25.9, 47.1] (n = 148) | 44.0% [34.4, 54.1] (n = 184) | 21.6% [13.9, 32.1] (n = 148) | 2.7% [0.8, 9.5] (n = 146) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 125 | 35.2% [24.7, 47.3] (n = 125) | 50.6% [40.2, 61.0] (n = 170) | 16.0% [8.9, 27.0] (n = 125) | 3.2% [0.9, 10.9] (n = 125) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 626 | 539 | 35.1% [29.8, 40.8] (n = 539) | 40.7% [35.7, 46.0] (n = 626) | 100.0% [99.3, 100.0] (n = 539) | 14.5% [10.9, 19.0] (n = 539) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 158 | 114 | 32.5% [22.2, 44.7] (n = 114) | 44.3% [34.1, 55.0] (n = 158) | 100.0% [96.7, 100.0] (n = 114) | 23.7% [14.9, 35.4] (n = 114) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 174 | 133 | 32.3% [22.5, 44.0] (n = 133) | 43.7% [34.0, 53.9] (n = 174) | 97.0% [89.7, 99.2] (n = 133) | 44.3% [33.1, 56.1] (n = 131) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 184 | 158 | 32.3% [23.0, 43.2] (n = 158) | 42.4% [32.9, 52.5] (n = 184) | 17.7% [10.9, 27.6] (n = 158) | 3.8% [1.3, 10.6] (n = 158) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 162 | 137 | 29.2% [19.9, 40.7] (n = 137) | 57.4% [46.7, 67.4] (n = 162) | 36.5% [26.0, 48.4] (n = 137) | 12.4% [6.6, 22.1] (n = 137) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 159 | 25.8% [17.5, 36.3] (n = 159) | 43.4% [34.1, 53.1] (n = 196) | 100.0% [97.6, 100.0] (n = 159) | 23.9% [16.0, 34.2] (n = 159) | low |
| mage_alchemist | Mage | STRONG | 18 | 184 | 148 | 25.0% [16.7, 35.7] (n = 148) | 49.5% [39.8, 59.1] (n = 184) | 92.6% [84.6, 96.6] (n = 148) | 12.8% [7.1, 22.2] (n = 148) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 174 | 141 | 24.8% [16.4, 35.8] (n = 141) | 43.7% [33.8, 54.0] (n = 174) | 38.3% [28.0, 49.8] (n = 141) | 2.8% [0.8, 9.8] (n = 141) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 178 | 141 | 16.3% [9.5, 26.5] (n = 141) | 34.3% [25.5, 44.3] (n = 178) | 22.7% [14.5, 33.7] (n = 141) | 8.5% [4.0, 17.3] (n = 141) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 165 | 15.2% [9.0, 24.3] (n = 165) | 35.4% [26.7, 45.3] (n = 192) | 100.0% [97.7, 100.0] (n = 165) | 7.3% [3.3, 15.2] (n = 151) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1007 | 58.5% [54.2, 62.6] (n = 1007) | 18.4% [15.4, 22.0] (n = 1003) |
| beast-feral-rage | Beast | 78 | 71.8% [56.2, 83.5] (n = 78) | 25.6% [14.6, 41.1] (n = 78) |
| beast-pack-call | Beast | 92 | 63.0% [48.9, 75.2] (n = 92) | 17.4% [9.1, 30.8] (n = 92) |
| beast-savage-bite | Beast | 80 | 60.0% [44.6, 73.7] (n = 80) | 18.8% [9.7, 33.0] (n = 80) |
| celestial-divine-blessing | Celestial | 91 | 76.9% [63.0, 86.7] (n = 91) | 25.3% [15.0, 39.2] (n = 91) |
| celestial-last-light | Celestial | 58 | 72.4% [54.3, 85.3] (n = 58) | 22.4% [11.2, 39.8] (n = 58) |
| celestial-purify | Celestial | 251 | 59.0% [50.3, 67.1] (n = 251) | 14.3% [9.4, 21.3] (n = 251) |
| demon-blood-pact | Demon | 85 | 71.8% [56.9, 83.0] (n = 85) | 23.5% [13.3, 38.1] (n = 85) |
| demon-damnation | Demon | 90 | 58.9% [44.5, 71.9] (n = 90) | 17.4% [9.0, 31.0] (n = 86) |
| demon-hex-of-ruin | Demon | 91 | 83.5% [70.5, 91.5] (n = 91) | 27.5% [16.8, 41.6] (n = 91) |
| dragon-dragonfire | Dragon | 247 | 58.7% [49.8, 67.0] (n = 247) | 22.3% [16.0, 30.2] (n = 247) |
| dragon-dragonscale | Dragon | 76 | 73.7% [58.4, 84.8] (n = 76) | 36.8% [23.2, 53.0] (n = 76) |
| dragon-tyrants-roar | Dragon | 101 | 67.3% [53.9, 78.4] (n = 101) | 19.8% [11.1, 32.8] (n = 101) |
| flame-blade | universal | 1002 | 65.0% [60.7, 69.0] (n = 1002) | 23.5% [19.9, 27.4] (n = 1002) |
| iron-fortress | universal | 985 | 69.6% [65.5, 73.5] (n = 985) | 23.2% [19.9, 27.0] (n = 985) |
| knight-aegis | Knight | 75 | 62.7% [46.7, 76.3] (n = 75) | 16.9% [8.0, 32.3] (n = 71) |
| knight-hold-the-line | Knight | 88 | 71.6% [57.2, 82.6] (n = 88) | 10.5% [4.5, 22.6] (n = 86) |
| knight-rally-banner | Knight | 83 | 69.9% [54.8, 81.6] (n = 83) | 30.1% [18.5, 45.0] (n = 83) |
| lightning-dash | universal | 686 | 67.1% [62.0, 71.8] (n = 686) | 21.4% [17.6, 25.9] (n = 686) |
| mage-arcane-surge | Mage | 112 | 65.2% [52.2, 76.3] (n = 112) | 27.7% [17.7, 40.4] (n = 112) |
| mage-counterspell | Mage | 55 | 49.1% [32.3, 66.1] (n = 55) | 14.5% [6.2, 30.4] (n = 55) |
| mage-transmutation | Mage | 59 | 33.9% [20.0, 51.2] (n = 59) | 15.3% [6.6, 31.4] (n = 59) |
| mech-adaptive-shift | Mech | 221 | 44.3% [35.3, 53.8] (n = 221) | 14.9% [9.5, 22.6] (n = 221) |
| mech-countermeasure | Mech | 97 | 53.6% [40.3, 66.4] (n = 97) | 26.8% [16.9, 39.7] (n = 97) |
| mech-overclock | Mech | 78 | 51.3% [36.6, 65.8] (n = 78) | 6.4% [2.1, 17.7] (n = 78) |
| mirror-curse | universal | 709 | 42.2% [37.4, 47.1] (n = 709) | 9.8% [7.2, 13.1] (n = 707) |
| ninja-assassins-mark | Ninja | 66 | 63.6% [47.2, 77.4] (n = 66) | 22.7% [11.9, 39.0] (n = 66) |
| ninja-shadow-feint | Ninja | 73 | 45.2% [30.5, 60.8] (n = 73) | 38.4% [24.4, 54.5] (n = 73) |
| ninja-smoke-screen | Ninja | 66 | 72.7% [55.8, 84.9] (n = 66) | 31.8% [19.2, 47.9] (n = 66) |
| pirate-broadside | Pirate | 77 | 67.5% [51.9, 80.1] (n = 77) | 15.6% [7.3, 30.1] (n = 77) |
| pirate-plunder | Pirate | 70 | 61.4% [45.2, 75.5] (n = 70) | 34.3% [21.2, 50.3] (n = 70) |
| pirate-victory-rum | Pirate | 58 | 69.0% [51.5, 82.3] (n = 58) | 17.2% [8.0, 33.3] (n = 58) |
| samurai-focused-strike | Samurai | 66 | 69.7% [52.7, 82.6] (n = 66) | 18.2% [8.6, 34.4] (n = 66) |
| samurai-perfect-parry | Samurai | 78 | 69.2% [53.6, 81.4] (n = 78) | 23.1% [12.6, 38.3] (n = 78) |
| samurai-unwavering-blade | Samurai | 76 | 60.5% [44.7, 74.4] (n = 76) | 20.0% [10.0, 35.9] (n = 70) |
| spell-shield | universal | 1031 | 46.8% [42.7, 50.9] (n = 1031) | 4.5% [3.0, 6.6] (n = 1009) |
| spirit-mind-fog | Spirit | 193 | 67.4% [57.6, 75.8] (n = 193) | 31.6% [23.2, 41.4] (n = 193) |
| spirit-phantom-ward | Spirit | 58 | 70.7% [52.9, 83.8] (n = 58) | 17.9% [8.3, 34.3] (n = 56) |
| spirit-spirit-silence | Spirit | 67 | 56.7% [40.7, 71.5] (n = 67) | 30.5% [17.0, 48.5] (n = 59) |
| time-snare | universal | 675 | 65.2% [60.0, 70.0] (n = 675) | 21.5% [17.6, 26.0] (n = 675) |
| undead-deathless | Undead | 90 | 72.2% [58.0, 83.0] (n = 90) | 20.5% [11.4, 34.0] (n = 88) |
| undead-grave-chill | Undead | 75 | 65.3% [49.8, 78.1] (n = 75) | 17.3% [8.9, 31.1] (n = 75) |
| undead-raise-the-fallen | Undead | 87 | 67.8% [53.4, 79.5] (n = 87) | 21.8% [12.5, 35.3] (n = 87) |
| weakening-curse | universal | 686 | 64.6% [59.5, 69.3] (n = 686) | 22.6% [18.6, 27.2] (n = 686) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16043 |
| Duels per set | 3: 1242 (31.1%); 4: 1473 (36.8%); 5: 1285 (32.1%) |
| Seat 1 wins the set | 49.9% [49.5, 50.2] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 16043) |
| Initial marker holder wins the set | 50.2% [49.9, 50.6] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.5, 50.8] (n = 16043) |
| Tie-breaks | FINAL_SPEED: 901 (5.6%); NONE: 14917 (93.0%); PRIORITY_MARKER: 225 (1.4%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3010 | 2566 | 54.3% [51.6, 57.1] (n = 2566) |
| Celestial | 14602 | 4552 | 3626 | 51.2% [49.0, 53.4] (n = 3626) |
| Demon | 8428 | 2488 | 1974 | 43.6% [40.7, 46.6] (n = 1974) |
| Dragon | 14370 | 4512 | 3673 | 49.9% [47.7, 52.1] (n = 3673) |
| Knight | 8060 | 2594 | 2092 | 54.1% [51.3, 56.9] (n = 2092) |
| Mage | 7682 | 2348 | 1842 | 45.1% [41.8, 48.3] (n = 1842) |
| Mech | 13450 | 4622 | 3483 | 46.6% [44.4, 48.8] (n = 3483) |
| Ninja | 8206 | 2902 | 2309 | 51.1% [48.2, 53.9] (n = 2309) |
| Pirate | 7680 | 2564 | 2085 | 47.2% [44.2, 50.3] (n = 2085) |
| Samurai | 8100 | 2952 | 2298 | 49.8% [46.9, 52.8] (n = 2298) |
| Spirit | 13498 | 4916 | 4086 | 51.9% [49.9, 54.0] (n = 4086) |
| Undead | 7694 | 2540 | 2052 | 52.9% [49.9, 55.9] (n = 2052) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 674 | 21.7% [17.8, 26.2] (n = 674) |
| 2+1+1+1 | 1806 | 32.5% [29.9, 35.2] (n = 1806) |
| 2+2+1 | 1354 | 45.2% [41.8, 48.6] (n = 1354) |
| 3+1+1 | 644 | 53.7% [48.6, 58.8] (n = 644) |
| 3+2 | 2620 | 65.1% [62.9, 67.2] (n = 2620) |
| 4+1 | 830 | 64.3% [59.9, 68.5] (n = 830) |
| 5 | 72 | 97.2% [90.6, 99.2] (n = 72) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4026 |
| partnership qualifies | 1684 |
| two factions with two fighters, not partners | 2290 |

| Deck archetype | Set win rate |
|---|---|
| duo | 77.3% [74.6, 79.8] (n = 1604) |
| pair-duo | 54.1% [51.1, 57.0] (n = 1638) |
| quad | 43.9% [40.8, 46.9] (n = 1610) |
| random | 28.4% [25.7, 31.3] (n = 1594) |
| ready | 46.0% [42.9, 49.1] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32086 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11414 | 35.6% | 11303 | 25 | 86 | 50.8% [49.8, 51.9] (n = 11414) |
| tier II | 10449 | 32.6% | 10402 | 47 | 0 | 63.3% [62.2, 64.4] (n = 10449) |
| tier III | 268 | 0.8% | 266 | 2 | 0 | 78.7% [72.6, 83.8] (n = 268) |
| partnership | 6265 | 19.5% | 6240 | 23 | 2 | 66.4% [64.8, 68.0] (n = 6265) |
| pair same-faction | 5264 | 16.4% | 5244 | 18 | 2 | 64.2% [62.5, 65.8] (n = 5264) |
| pair cross-faction | 6233 | 19.4% | 6207 | 13 | 13 | 59.6% [58.1, 61.0] (n = 6233) |
| chain 1-faction | 1299 | 4.0% | 1299 | 0 | 0 | 78.0% [74.7, 80.9] (n = 1299) |
| chain 2-faction | 171 | 0.5% | 171 | 0 | 0 | 78.9% [69.2, 86.2] (n = 171) |
| chain 3-faction | 16 | 0.0% | 16 | 0 | 0 | 50.0% [21.5, 78.5] (n = 16) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11497 / 1486 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 185 (12.4%); pair same-faction: 1299 (87.4%) |
| Most selected synergies | spirit-veil-i (1696), celestial-host-i (1530), dragon-roost-i (1356), mech-assembly-i (1284), spirit-veil-ii (1116), beast-wild-pack-ii (1046), dragon-roost-ii (1012), mech-assembly-ii (979) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7572 (23.6%); 1: 12063 (37.6%); 2: 8037 (25.0%); 3: 4414 (13.8%) |
| Duel win rate with 0 synergies | 30.1% [28.8, 31.4] (n = 7572) |
| Duel win rate with 1 synergies | 45.9% [44.9, 46.9] (n = 12063) |
| Duel win rate with 2 synergies | 64.4% [63.1, 65.6] (n = 8037) |
| Duel win rate with 3 synergies | 69.1% [67.3, 70.9] (n = 4414) |
| Applied effects on a fighter | mean 3.00, sd 1.43 |
| Own sources with an applied effect | mean 2.26, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 27.1% [26.4, 27.8] (n = 24514) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 18; magic card: 24; own ability: 18; own magic: 24 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 222 (1.4%); no counter: 5520 (34.4%); one side's counter bonus applied: 10301 (64.2%) |
| The sole counter bonus wins the duel | 79.0% [77.8, 80.0] (n = 10301) |
| Counter cycle | normal: 16043 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.9% [49.4, 50.3] (n = 32086) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 22.2% [21.5, 23.0] (n = 15976) |
| Suppressed committed magic | armor-shatter: 26; flame-blade: 4; lightning-dash: 2; mirror-curse: 16; time-snare: 24; weakening-curse: 14 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1628 | 50.9% [47.7, 54.1] (n = 1628) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 2 | 100.0% [34.2, 100.0] (n = 2) |
| beast-savage-bite | 2 | 0.0% [0.0, 65.8] (n = 2) |
| celestial-divine-blessing | 2 | 100.0% [34.2, 100.0] (n = 2) |
| celestial-purify | 2 | 100.0% [34.2, 100.0] (n = 2) |
| demon-blood-pact | 2 | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | 6 | 100.0% [61.0, 100.0] (n = 6) |
| dragon-dragonscale | 4 | 50.0% [9.4, 90.6] (n = 4) |
| dragon-tyrants-roar | 2 | 100.0% [34.2, 100.0] (n = 2) |
| flame-blade | 3096 | 54.2% [52.1, 56.3] (n = 3096) |
| iron-fortress | 3072 | 49.5% [47.4, 51.7] (n = 3072) |
| knight-aegis | 6 | 100.0% [61.0, 100.0] (n = 6) |
| knight-hold-the-line | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | 8 | 100.0% [67.6, 100.0] (n = 8) |
| lightning-dash | 1604 | 57.9% [54.6, 61.2] (n = 1604) |
| mage-arcane-surge | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mage-counterspell | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mech-adaptive-shift | 10 | 30.0% [8.6, 66.2] (n = 10) |
| mech-countermeasure | 10 | 50.0% [19.1, 80.9] (n = 10) |
| mirror-curse | 1650 | 37.5% [34.4, 40.6] (n = 1650) |
| ninja-assassins-mark | 6 | 33.3% [6.1, 79.2] (n = 6) |
| ninja-shadow-feint | 10 | 40.0% [11.8, 76.9] (n = 10) |
| ninja-smoke-screen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-broadside | 2 | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-victory-rum | 2 | 0.0% [0.0, 65.8] (n = 2) |
| samurai-focused-strike | 2 | 100.0% [34.2, 100.0] (n = 2) |
| samurai-perfect-parry | 4 | 100.0% [51.0, 100.0] (n = 4) |
| samurai-unwavering-blade | 2 | 100.0% [34.2, 100.0] (n = 2) |
| spell-shield | 1626 | 41.3% [38.2, 44.4] (n = 1626) |
| spirit-mind-fog | 6 | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spirit-spirit-silence | 2 | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | 1568 | 51.5% [48.3, 54.8] (n = 1568) |
| undead-deathless | 6 | 66.7% [20.8, 93.9] (n = 6) |
| undead-grave-chill | 8 | 75.0% [30.1, 95.4] (n = 8) |
| undead-raise-the-fallen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | 1614 | 52.0% [48.7, 55.2] (n = 1614) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3082 (19.2%); chaotic-battlefield: 3241 (20.2%); heavy-fog: 3268 (20.4%); knights-kingdom: 3164 (19.7%); wind-festival: 3288 (20.5%) |
| Chosen by the previous loser | blood-moon: 2316; chaotic-battlefield: 2435; heavy-fog: 2422; knights-kingdom: 2396; wind-festival: 2474 |
| The chooser wins the duel | 46.4% [45.1, 47.7] (n = 12043) |
| The winner of duel 1 wins the set | 70.0% [68.0, 72.0] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.06, sd 0.50; max 8 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 45.9% [44.0, 47.8] (n = 4870) | 51.0% [48.2, 53.8] (n = 2500) | mean 4.80, sd 3.67 | 28.6% [25.5, 32.0] (n = 1449) |
| special-mechanic | 46.7% [43.9, 49.5] (n = 2435) | 53.7% [49.9, 57.4] (n = 1287) | mean 4.57, sd 3.53 | 18.0% [14.4, 22.3] (n = 716) |
| universal-stat | 46.8% [44.8, 48.8] (n = 4738) | 51.7% [49.0, 54.5] (n = 2463) | mean 4.77, sd 3.67 | 66.0% [62.2, 69.5] (n = 1346) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 3082 | 2316 | 49.3% [46.4, 52.1] (n = 2316) | 51.9% [47.8, 55.9] (n = 1174) | – | 58 |
| heavy-fog | universal-stat | 3268 | 2422 | 44.4% [41.7, 47.1] (n = 2422) | 51.6% [47.7, 55.4] (n = 1289) | – | 52 |
| knights-kingdom | faction | 3164 | 2396 | 45.5% [42.7, 48.3] (n = 2396) | 46.5% [42.6, 50.5] (n = 1211) | 85.4% [79.5, 89.8] (n = 355) | 60 |
| wind-festival | faction | 3288 | 2474 | 46.2% [43.6, 48.9] (n = 2474) | 55.2% [51.3, 58.9] (n = 1289) | 56.4% [49.9, 62.7] (n = 468) | 53 |
| chaotic-battlefield | special-mechanic | 3241 | 2435 | 46.7% [43.9, 49.5] (n = 2435) | 53.7% [49.9, 57.4] (n = 1287) | – | 55 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.29, sd 4.56; max 60 |
| Loser's power | mean 31.55, sd 3.99 |
| Margin | mean 4.74, sd 3.65; max 25 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.6% [50.3, 50.9] (n = 26266) |
| strength MODERATE | 47.0% [45.6, 48.4] (n = 5480) |
| strength STRONG | 48.4% [41.4, 55.5] (n = 322) |
| strength EXCEPTIONAL | 61.1% [31.7, 84.2] (n = 18) |
| stat total 16 | 61.1% [31.7, 84.2] (n = 18) |
| stat total 17 | 24.0% [8.6, 51.4] (n = 25) |
| stat total 18 | 50.5% [43.1, 57.9] (n = 297) |
| stat total 19 | 45.9% [43.7, 48.2] (n = 2774) |
| stat total 20 | 48.1% [45.7, 50.5] (n = 2706) |
| stat total 21 | 51.1% [50.7, 51.6] (n = 23102) |
| stat total 22 | 47.0% [44.8, 49.1] (n = 3164) |
| submitted stance ATTACK | 48.9% [48.0, 49.9] (n = 12459) |
| submitted stance DEFENSE | 52.6% [51.5, 53.8] (n = 9784) |
| submitted stance SPEED | 48.7% [47.6, 49.9] (n = 9843) |
| Own ability decisive (all fighters) | 10.5% [10.1, 11.0] (n = 32068) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 8 | 2 | 100.0% [34.2, 100.0] (n = 2) | 75.0% [30.1, 95.4] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 8 | 2 | 100.0% [34.2, 100.0] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 6 | 3 | 100.0% [43.9, 100.0] (n = 3) | 100.0% [61.0, 100.0] (n = 6) | 100.0% [43.9, 100.0] (n = 3) | 33.3% [5.0, 82.7] (n = 3) |  |
| mage_alchemist | Mage | STRONG | 18 | 24 | 4 | 100.0% [51.0, 100.0] (n = 4) | 66.7% [39.1, 86.2] (n = 24) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 22 | 8 | 87.5% [55.6, 97.5] (n = 8) | 77.3% [49.7, 92.1] (n = 22) | 100.0% [67.6, 100.0] (n = 8) | 62.5% [25.8, 88.9] (n = 8) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 34 | 15 | 86.7% [51.0, 97.6] (n = 15) | 55.9% [34.0, 75.7] (n = 34) | 100.0% [79.6, 100.0] (n = 15) | 60.0% [28.2, 85.2] (n = 15) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 122 | 67 | 86.6% [73.1, 93.9] (n = 67) | 62.3% [50.0, 73.2] (n = 122) | 100.0% [94.6, 100.0] (n = 67) | 47.8% [32.7, 63.3] (n = 67) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 118 | 64 | 78.1% [61.9, 88.7] (n = 64) | 51.7% [39.5, 63.7] (n = 118) | 100.0% [94.3, 100.0] (n = 64) | 32.8% [19.7, 49.3] (n = 64) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 30 | 8 | 75.0% [30.1, 95.4] (n = 8) | 60.0% [35.7, 80.2] (n = 30) | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 36 | 11 | 72.7% [35.3, 92.9] (n = 11) | 50.0% [29.0, 71.0] (n = 36) | 100.0% [74.1, 100.0] (n = 11) | 36.4% [10.8, 73.0] (n = 11) |  |
| undead_ghoul | Undead | MODERATE | 19 | 106 | 55 | 72.7% [55.3, 85.2] (n = 55) | 51.9% [38.9, 64.6] (n = 106) | 96.4% [82.0, 99.4] (n = 55) | 32.7% [18.7, 50.8] (n = 55) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 112 | 25 | 72.0% [45.1, 88.9] (n = 25) | 44.6% [32.6, 57.4] (n = 112) | 100.0% [86.7, 100.0] (n = 25) | 28.6% [10.3, 58.3] (n = 21) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 114 | 63 | 71.4% [54.8, 83.8] (n = 63) | 57.0% [44.2, 68.9] (n = 114) | 68.3% [50.8, 81.7] (n = 63) | 19.0% [9.3, 35.0] (n = 63) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 250 | 121 | 68.6% [56.5, 78.6] (n = 121) | 56.8% [48.5, 64.7] (n = 250) | 64.5% [51.7, 75.4] (n = 121) | 24.8% [15.7, 36.8] (n = 121) | high |
| mage_storm_caller | Mage | STRONG | 18 | 26 | 19 | 68.4% [37.8, 88.6] (n = 19) | 61.5% [35.5, 82.3] (n = 26) | 100.0% [83.2, 100.0] (n = 19) | 36.8% [14.8, 66.2] (n = 19) |  |
| beast_cave_bear | Beast | WEAK | 21 | 392 | 382 | 66.5% [59.7, 72.7] (n = 382) | 61.2% [54.5, 67.6] (n = 392) | 100.0% [99.0, 100.0] (n = 382) | 18.6% [13.8, 24.5] (n = 382) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 388 | 338 | 66.0% [58.7, 72.6] (n = 338) | 57.2% [50.5, 63.7] (n = 388) | 100.0% [98.9, 100.0] (n = 338) | 16.6% [11.8, 22.7] (n = 338) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 370 | 353 | 64.9% [57.7, 71.5] (n = 353) | 57.8% [50.7, 64.7] (n = 370) | 94.9% [90.6, 97.3] (n = 353) | 19.3% [14.3, 25.5] (n = 353) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 344 | 340 | 64.7% [57.3, 71.5] (n = 340) | 53.8% [46.4, 61.0] (n = 344) | 61.2% [53.8, 68.1] (n = 340) | 13.5% [9.2, 19.4] (n = 340) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 172 | 62 | 62.9% [46.4, 76.8] (n = 62) | 51.7% [41.9, 61.5] (n = 172) | 96.8% [83.8, 99.4] (n = 62) | 8.1% [2.7, 22.0] (n = 62) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 348 | 346 | 62.7% [55.4, 69.5] (n = 346) | 56.3% [49.2, 63.2] (n = 348) | 93.6% [89.0, 96.4] (n = 346) | 19.4% [14.3, 25.6] (n = 346) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 392 | 390 | 62.6% [55.9, 68.8] (n = 390) | 52.0% [45.4, 58.6] (n = 392) | 34.4% [28.1, 41.3] (n = 390) | 6.9% [4.2, 11.3] (n = 390) | high |
| pirate_blackwake | Pirate | STRONG | 18 | 44 | 26 | 61.5% [35.5, 82.3] (n = 26) | 54.5% [34.7, 73.1] (n = 44) | 46.2% [23.2, 70.9] (n = 26) | 30.8% [12.7, 57.6] (n = 26) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1056 | 936 | 61.5% [57.2, 65.7] (n = 936) | 49.3% [45.4, 53.3] (n = 1056) | 33.2% [29.1, 37.7] (n = 936) | 21.8% [18.3, 25.8] (n = 936) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 398 | 362 | 60.8% [53.6, 67.5] (n = 362) | 54.0% [47.3, 60.6] (n = 398) | 28.7% [22.6, 35.8] (n = 362) | 5.5% [3.0, 9.9] (n = 362) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 22 | 10 | 60.0% [23.1, 88.2] (n = 10) | 45.5% [21.3, 72.0] (n = 22) | 100.0% [72.2, 100.0] (n = 10) | 30.0% [8.6, 66.2] (n = 10) |  |
| mech_siege_frame | Mech | STRONG | 18 | 32 | 10 | 60.0% [23.1, 88.2] (n = 10) | 43.8% [23.1, 66.8] (n = 32) | 60.0% [23.1, 88.2] (n = 10) | 20.0% [3.6, 62.5] (n = 10) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 84 | 45 | 60.0% [40.5, 76.8] (n = 45) | 47.6% [34.0, 61.6] (n = 84) | 51.1% [32.1, 69.8] (n = 45) | 13.3% [5.1, 30.7] (n = 45) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 28 | 10 | 60.0% [23.1, 88.2] (n = 10) | 64.3% [38.8, 83.7] (n = 28) | 100.0% [72.2, 100.0] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 220 | 123 | 59.3% [47.3, 70.4] (n = 123) | 54.1% [45.0, 62.9] (n = 220) | 70.7% [58.4, 80.6] (n = 123) | 28.5% [19.0, 40.3] (n = 123) |  |
| mage_star_sage | Mage | MODERATE | 20 | 216 | 147 | 59.2% [48.3, 69.3] (n = 147) | 54.2% [45.3, 62.8] (n = 216) | 59.9% [48.7, 70.1] (n = 147) | 18.4% [11.4, 28.3] (n = 147) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 96 | 88 | 59.1% [44.7, 72.0] (n = 88) | 60.4% [46.6, 72.8] (n = 96) | 100.0% [95.8, 100.0] (n = 88) | 18.2% [9.5, 32.0] (n = 88) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 40 | 24 | 58.3% [31.9, 80.7] (n = 24) | 60.0% [38.7, 78.1] (n = 40) | 100.0% [86.2, 100.0] (n = 24) | 25.0% [8.9, 53.2] (n = 24) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 114 | 67 | 58.2% [41.6, 73.2] (n = 67) | 60.5% [47.7, 72.1] (n = 114) | 49.3% [33.3, 65.3] (n = 67) | 26.9% [14.8, 43.6] (n = 67) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 402 | 350 | 58.0% [50.7, 65.0] (n = 350) | 53.7% [47.1, 60.3] (n = 402) | 47.1% [40.0, 54.4] (n = 350) | 14.0% [9.8, 19.6] (n = 350) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 106 | 57 | 57.9% [40.6, 73.5] (n = 57) | 60.4% [47.2, 72.2] (n = 106) | 96.5% [82.5, 99.4] (n = 57) | 28.1% [15.7, 45.1] (n = 57) |  |
| beast_silverback | Beast | MODERATE | 20 | 218 | 146 | 57.5% [46.1, 68.2] (n = 146) | 51.8% [42.6, 61.0] (n = 218) | 39.7% [29.3, 51.2] (n = 146) | 16.4% [9.7, 26.6] (n = 146) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 232 | 117 | 57.3% [44.7, 68.9] (n = 117) | 50.4% [41.6, 59.3] (n = 232) | 41.0% [29.4, 53.7] (n = 117) | 13.7% [7.1, 24.7] (n = 117) |  |
| knight_iron_charger | Knight | WEAK | 21 | 356 | 332 | 56.9% [49.5, 64.0] (n = 332) | 58.7% [51.6, 65.5] (n = 356) | 7.8% [4.6, 12.9] (n = 332) | 0.9% [0.2, 3.4] (n = 332) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 418 | 230 | 56.5% [47.2, 65.4] (n = 230) | 50.2% [43.8, 56.7] (n = 418) | 55.2% [46.2, 63.9] (n = 230) | 28.7% [21.3, 37.4] (n = 230) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 382 | 329 | 55.9% [48.4, 63.2] (n = 329) | 51.3% [44.3, 58.2] (n = 382) | 100.0% [98.8, 100.0] (n = 329) | 9.1% [5.8, 14.1] (n = 329) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 398 | 398 | 55.8% [49.0, 62.3] (n = 398) | 50.0% [43.4, 56.6] (n = 398) | 100.0% [99.0, 100.0] (n = 398) | 19.8% [14.9, 26.0] (n = 398) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 174 | 72 | 55.6% [40.1, 70.0] (n = 72) | 42.5% [32.8, 52.9] (n = 174) | 37.5% [24.2, 53.0] (n = 72) | 13.9% [6.1, 28.7] (n = 72) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 40 | 18 | 55.6% [26.7, 81.1] (n = 18) | 57.5% [36.9, 75.8] (n = 40) | 100.0% [82.4, 100.0] (n = 18) | 44.4% [18.9, 73.3] (n = 18) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 22 | 9 | 55.6% [19.7, 86.5] (n = 9) | 36.4% [15.2, 64.6] (n = 22) | 33.3% [8.7, 72.3] (n = 9) | 0.0% [0.0, 29.9] (n = 9) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 188 | 112 | 55.4% [42.5, 67.6] (n = 112) | 53.7% [43.9, 63.3] (n = 188) | 66.1% [53.0, 77.1] (n = 112) | 15.2% [8.1, 26.6] (n = 112) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 120 | 69 | 55.1% [39.8, 69.5] (n = 69) | 50.0% [38.1, 61.9] (n = 120) | 58.0% [41.7, 72.6] (n = 69) | 23.2% [12.8, 38.2] (n = 69) |  |
| beast_wild_boar | Beast | WEAK | 21 | 374 | 368 | 54.9% [47.7, 61.9] (n = 368) | 57.0% [50.0, 63.7] (n = 374) | 19.0% [14.0, 25.3] (n = 368) | 6.0% [3.4, 10.4] (n = 368) |  |
| undead_bone_archer | Undead | WEAK | 21 | 306 | 262 | 54.6% [46.2, 62.8] (n = 262) | 52.0% [44.4, 59.5] (n = 306) | 52.3% [43.8, 60.6] (n = 262) | 13.0% [8.4, 19.5] (n = 262) |  |
| undead_grave_digger | Undead | WEAK | 21 | 350 | 318 | 54.4% [46.7, 61.9] (n = 318) | 57.4% [50.3, 64.3] (n = 350) | 34.9% [27.9, 42.6] (n = 318) | 14.2% [9.6, 20.4] (n = 318) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 112 | 56 | 53.6% [35.8, 70.5] (n = 56) | 51.8% [39.0, 64.3] (n = 112) | 96.4% [82.3, 99.4] (n = 56) | 7.1% [2.0, 22.7] (n = 56) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1132 | 999 | 53.6% [49.3, 57.8] (n = 999) | 49.7% [46.0, 53.5] (n = 1132) | 33.4% [29.6, 37.5] (n = 999) | 11.1% [8.7, 14.0] (n = 999) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1078 | 1078 | 53.5% [49.5, 57.5] (n = 1078) | 48.6% [44.8, 52.5] (n = 1078) | 41.2% [37.0, 45.5] (n = 1078) | 8.6% [6.5, 11.3] (n = 1078) |  |
| mech_steam_golem | Mech | WEAK | 21 | 370 | 368 | 53.3% [46.2, 60.2] (n = 368) | 56.2% [49.2, 62.9] (n = 370) | 8.7% [5.4, 13.7] (n = 368) | 0.5% [0.1, 3.0] (n = 368) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 112 | 64 | 53.1% [36.8, 68.8] (n = 64) | 56.3% [43.4, 68.3] (n = 112) | 96.9% [84.3, 99.4] (n = 64) | 28.1% [16.0, 44.6] (n = 64) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 394 | 373 | 52.8% [45.8, 59.7] (n = 373) | 54.1% [47.5, 60.5] (n = 394) | 45.0% [37.9, 52.4] (n = 373) | 11.5% [7.7, 16.8] (n = 373) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1032 | 919 | 52.6% [48.1, 57.0] (n = 919) | 49.5% [45.5, 53.5] (n = 1032) | 23.8% [20.2, 27.9] (n = 919) | 5.8% [4.0, 8.2] (n = 919) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 548 | 546 | 52.4% [46.6, 58.1] (n = 546) | 51.8% [46.1, 57.5] (n = 548) | 30.8% [25.6, 36.5] (n = 546) | 2.6% [1.3, 5.1] (n = 546) |  |
| undead_wraith | Undead | MODERATE | 19 | 124 | 50 | 52.0% [33.8, 69.7] (n = 50) | 42.7% [31.5, 54.8] (n = 124) | 60.0% [41.1, 76.3] (n = 50) | 30.0% [15.9, 49.2] (n = 50) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 410 | 317 | 51.7% [44.1, 59.3] (n = 317) | 53.9% [47.5, 60.2] (n = 410) | 49.5% [42.0, 57.1] (n = 317) | 7.3% [4.2, 12.3] (n = 317) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 70 | 64 | 51.6% [35.3, 67.5] (n = 64) | 61.4% [45.2, 75.5] (n = 70) | 34.4% [20.4, 51.7] (n = 64) | 9.4% [3.2, 24.2] (n = 64) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1028 | 920 | 51.3% [46.8, 55.7] (n = 920) | 48.9% [45.0, 52.9] (n = 1028) | 92.0% [89.1, 94.1] (n = 920) | 22.8% [19.3, 26.7] (n = 920) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 352 | 265 | 50.9% [42.7, 59.1] (n = 265) | 54.8% [47.6, 61.8] (n = 352) | 47.9% [39.6, 56.4] (n = 265) | 7.9% [4.5, 13.7] (n = 265) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1026 | 860 | 50.8% [46.2, 55.4] (n = 860) | 49.3% [45.3, 53.3] (n = 1026) | 72.1% [67.7, 76.1] (n = 860) | 17.9% [14.6, 21.7] (n = 860) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 362 | 327 | 50.8% [43.3, 58.2] (n = 327) | 55.0% [47.9, 61.9] (n = 362) | 99.4% [96.6, 99.9] (n = 327) | 19.9% [14.6, 26.5] (n = 327) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 200 | 144 | 50.7% [39.6, 61.7] (n = 144) | 51.5% [42.0, 60.9] (n = 200) | 37.5% [27.1, 49.1] (n = 144) | 9.7% [4.8, 18.8] (n = 144) |  |
| undead_restless_shade | Undead | WEAK | 21 | 360 | 322 | 50.6% [43.0, 58.2] (n = 322) | 51.1% [44.0, 58.2] (n = 360) | 82.6% [76.0, 87.7] (n = 322) | 17.7% [12.6, 24.2] (n = 322) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 122 | 89 | 50.6% [36.8, 64.3] (n = 89) | 51.6% [39.7, 63.4] (n = 122) | 24.7% [14.3, 39.2] (n = 89) | 13.5% [6.3, 26.5] (n = 89) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 266 | 164 | 50.0% [39.5, 60.5] (n = 164) | 55.3% [47.0, 63.2] (n = 266) | 100.0% [97.7, 100.0] (n = 164) | 3.2% [1.0, 9.2] (n = 158) |  |
| mech_assimilator | Mech | STRONG | 18 | 16 | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [21.5, 78.5] (n = 16) | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 116 | 62 | 50.0% [33.9, 66.1] (n = 62) | 49.1% [36.8, 61.6] (n = 116) | 96.8% [83.8, 99.4] (n = 62) | 50.0% [33.9, 66.1] (n = 62) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 104 | 42 | 50.0% [30.5, 69.5] (n = 42) | 51.9% [38.7, 64.9] (n = 104) | 42.9% [24.6, 63.3] (n = 42) | 9.5% [2.7, 28.9] (n = 42) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 16 | 8 | 50.0% [15.0, 85.0] (n = 8) | 62.5% [30.6, 86.3] (n = 16) | 100.0% [67.6, 100.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| undead_grave_warden | Undead | STRONG | 18 | 24 | 8 | 50.0% [15.0, 85.0] (n = 8) | 58.3% [31.9, 80.7] (n = 24) | 100.0% [67.6, 100.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 508 | 506 | 49.8% [43.8, 55.8] (n = 506) | 51.0% [45.0, 56.9] (n = 508) | 24.9% [19.9, 30.6] (n = 506) | 1.2% [0.4, 3.4] (n = 506) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 364 | 231 | 49.8% [40.9, 58.6] (n = 231) | 46.7% [39.8, 53.7] (n = 364) | 42.9% [34.1, 52.1] (n = 231) | 3.0% [1.2, 7.7] (n = 231) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 406 | 378 | 49.5% [42.7, 56.3] (n = 378) | 48.8% [42.3, 55.3] (n = 406) | 39.9% [33.1, 47.2] (n = 378) | 10.6% [7.1, 15.6] (n = 378) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1064 | 916 | 49.2% [44.9, 53.6] (n = 916) | 51.6% [47.8, 55.4] (n = 1064) | 19.4% [16.0, 23.3] (n = 916) | 8.1% [5.9, 10.9] (n = 916) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 362 | 330 | 49.1% [41.6, 56.6] (n = 330) | 53.9% [47.0, 60.6] (n = 362) | 24.2% [18.3, 31.3] (n = 330) | 4.2% [2.1, 8.5] (n = 330) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 234 | 157 | 49.0% [38.2, 59.9] (n = 157) | 56.8% [48.1, 65.2] (n = 234) | 42.0% [31.6, 53.2] (n = 157) | 8.3% [4.1, 16.2] (n = 157) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 404 | 378 | 48.9% [42.0, 55.9] (n = 378) | 51.7% [45.1, 58.3] (n = 404) | 88.4% [83.0, 92.2] (n = 378) | 16.9% [12.3, 22.8] (n = 378) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 392 | 348 | 48.9% [41.7, 56.1] (n = 348) | 57.7% [50.9, 64.2] (n = 392) | 11.2% [7.4, 16.7] (n = 348) | 4.9% [2.6, 9.1] (n = 348) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 370 | 336 | 48.8% [41.3, 56.4] (n = 336) | 48.6% [41.7, 55.7] (n = 370) | 31.5% [25.0, 39.0] (n = 336) | 8.6% [5.3, 13.8] (n = 336) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 110 | 73 | 47.9% [33.5, 62.7] (n = 73) | 51.8% [39.5, 63.9] (n = 110) | 49.3% [34.6, 64.2] (n = 73) | 2.7% [0.5, 14.0] (n = 73) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 394 | 354 | 47.5% [40.3, 54.7] (n = 354) | 45.9% [39.3, 52.8] (n = 394) | 42.7% [35.6, 50.0] (n = 354) | 17.8% [12.9, 24.1] (n = 354) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 502 | 500 | 47.4% [41.4, 53.4] (n = 500) | 52.0% [45.9, 58.0] (n = 502) | 23.6% [18.7, 29.3] (n = 500) | 2.4% [1.1, 5.0] (n = 500) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 508 | 506 | 47.2% [41.3, 53.2] (n = 506) | 51.8% [45.9, 57.6] (n = 508) | 0.0% [0.0, 0.8] (n = 506) | 0.0% [0.0, 0.8] (n = 506) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 342 | 340 | 47.1% [40.0, 54.3] (n = 340) | 48.8% [41.8, 55.9] (n = 342) | 47.6% [40.3, 55.1] (n = 340) | 6.2% [3.5, 10.9] (n = 338) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 356 | 328 | 47.0% [39.5, 54.5] (n = 328) | 46.3% [39.4, 53.5] (n = 356) | 48.8% [41.2, 56.4] (n = 328) | 5.8% [3.2, 10.2] (n = 328) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 354 | 354 | 46.3% [39.4, 53.4] (n = 354) | 48.3% [41.4, 55.3] (n = 354) | 33.3% [26.8, 40.5] (n = 354) | 6.2% [3.5, 10.8] (n = 354) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 238 | 134 | 46.3% [35.2, 57.7] (n = 134) | 50.8% [42.2, 59.5] (n = 238) | 53.0% [41.7, 64.0] (n = 134) | 14.9% [8.6, 24.7] (n = 134) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 108 | 52 | 46.2% [28.8, 64.5] (n = 52) | 53.7% [40.6, 66.3] (n = 108) | 0.0% [0.0, 6.9] (n = 52) | 0.0% [0.0, 6.9] (n = 52) |  |
| mech_power_converter | Mech | MODERATE | 19 | 66 | 26 | 46.2% [23.2, 70.9] (n = 26) | 42.4% [27.2, 59.2] (n = 66) | 100.0% [87.1, 100.0] (n = 26) | 23.1% [8.2, 50.3] (n = 26) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 410 | 381 | 45.9% [39.1, 52.9] (n = 381) | 57.8% [51.1, 64.2] (n = 410) | 12.6% [8.6, 18.1] (n = 381) | 5.2% [2.9, 9.4] (n = 381) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 116 | 55 | 45.5% [28.6, 63.4] (n = 55) | 47.4% [35.2, 59.9] (n = 116) | 61.8% [43.4, 77.4] (n = 55) | 14.5% [5.8, 32.0] (n = 55) |  |
| mage_ley_walker | Mage | WEAK | 21 | 360 | 328 | 45.4% [38.2, 52.9] (n = 328) | 44.4% [37.5, 51.6] (n = 360) | 33.5% [26.7, 41.2] (n = 328) | 7.9% [4.7, 13.1] (n = 328) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 326 | 284 | 45.4% [37.6, 53.5] (n = 284) | 44.5% [37.1, 52.1] (n = 326) | 27.5% [20.8, 35.3] (n = 284) | 4.2% [2.0, 8.9] (n = 284) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1082 | 1082 | 45.1% [41.2, 49.1] (n = 1082) | 48.1% [44.1, 52.0] (n = 1082) | 1.7% [0.9, 3.1] (n = 1082) | 0.0% [0.0, 0.4] (n = 1082) |  |
| mech_signal_relay | Mech | WEAK | 21 | 396 | 249 | 45.0% [36.7, 53.5] (n = 249) | 52.0% [45.2, 58.8] (n = 396) | 34.5% [26.8, 43.2] (n = 249) | 8.8% [5.1, 15.0] (n = 249) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 388 | 354 | 44.6% [37.7, 51.8] (n = 354) | 43.6% [37.1, 50.3] (n = 388) | 45.2% [37.9, 52.7] (n = 354) | 7.1% [4.1, 11.8] (n = 354) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 384 | 346 | 44.5% [37.4, 51.9] (n = 346) | 53.4% [46.7, 60.0] (n = 384) | 38.7% [31.7, 46.2] (n = 346) | 5.8% [3.2, 10.3] (n = 346) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 428 | 393 | 44.3% [37.6, 51.1] (n = 393) | 54.0% [47.5, 60.3] (n = 428) | 31.8% [25.8, 38.5] (n = 393) | 11.5% [7.8, 16.5] (n = 393) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 140 | 59 | 44.1% [28.4, 61.0] (n = 59) | 44.3% [33.5, 55.6] (n = 140) | 0.0% [0.0, 6.1] (n = 59) | 0.0% [0.0, 6.1] (n = 59) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 176 | 98 | 43.9% [31.0, 57.6] (n = 98) | 47.7% [37.8, 57.8] (n = 176) | 100.0% [96.2, 100.0] (n = 98) | 12.2% [5.7, 24.2] (n = 98) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1018 | 886 | 43.7% [39.1, 48.4] (n = 886) | 45.7% [41.7, 49.7] (n = 1018) | 99.8% [98.7, 100.0] (n = 886) | 16.5% [13.4, 20.1] (n = 886) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 602 | 602 | 43.4% [38.1, 48.8] (n = 602) | 50.5% [45.1, 55.9] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | 0.0% [0.0, 0.6] (n = 602) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 178 | 97 | 43.3% [30.4, 57.1] (n = 97) | 51.1% [41.0, 61.2] (n = 178) | 77.3% [64.1, 86.7] (n = 97) | 6.2% [2.1, 16.7] (n = 97) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 102 | 58 | 43.1% [27.2, 60.6] (n = 58) | 48.0% [35.1, 61.3] (n = 102) | 100.0% [93.8, 100.0] (n = 58) | 27.6% [14.7, 45.7] (n = 58) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 16 | 7 | 42.9% [11.3, 81.5] (n = 7) | 37.5% [13.7, 69.4] (n = 16) | 71.4% [26.1, 94.7] (n = 7) | 14.3% [2.3, 53.8] (n = 7) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 106 | 45 | 42.2% [24.6, 62.1] (n = 45) | 41.5% [29.3, 54.9] (n = 106) | 37.8% [21.1, 58.0] (n = 45) | 15.6% [6.0, 34.6] (n = 45) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1084 | 913 | 42.1% [37.7, 46.5] (n = 913) | 44.8% [41.0, 48.7] (n = 1084) | 38.7% [34.3, 43.2] (n = 913) | 9.9% [7.5, 12.8] (n = 913) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 504 | 504 | 41.9% [36.2, 47.7] (n = 504) | 47.0% [41.3, 52.9] (n = 504) | 0.4% [0.1, 2.2] (n = 504) | 0.0% [0.0, 0.8] (n = 504) |  |
| mech_logic_core | Mech | MODERATE | 20 | 444 | 207 | 41.5% [32.8, 50.9] (n = 207) | 47.1% [40.9, 53.3] (n = 444) | 50.7% [41.4, 60.0] (n = 207) | 14.5% [9.0, 22.4] (n = 207) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 376 | 355 | 41.4% [34.6, 48.6] (n = 355) | 43.6% [36.9, 50.5] (n = 376) | 24.8% [19.1, 31.5] (n = 355) | 4.5% [2.3, 8.5] (n = 355) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 100 | 34 | 41.2% [21.6, 64.0] (n = 34) | 62.0% [48.4, 73.9] (n = 100) | 100.0% [89.8, 100.0] (n = 34) | 23.5% [9.6, 47.3] (n = 34) |  |
| beast_den_mother | Beast | MODERATE | 20 | 210 | 146 | 41.1% [30.5, 52.6] (n = 146) | 39.5% [30.8, 48.9] (n = 210) | 39.7% [29.3, 51.2] (n = 146) | 5.6% [2.2, 13.4] (n = 144) |  |
| mage_battle_mage | Mage | WEAK | 21 | 348 | 327 | 40.4% [33.3, 47.9] (n = 327) | 44.8% [37.9, 52.0] (n = 348) | 22.0% [16.3, 29.0] (n = 327) | 3.4% [1.5, 7.2] (n = 327) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 226 | 150 | 40.0% [29.8, 51.2] (n = 150) | 49.1% [40.1, 58.2] (n = 226) | 5.3% [2.1, 12.9] (n = 150) | 0.0% [0.0, 2.5] (n = 150) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 476 | 274 | 39.8% [32.3, 47.8] (n = 274) | 46.2% [40.3, 52.3] (n = 476) | 34.7% [27.1, 43.1] (n = 274) | 10.6% [6.5, 16.8] (n = 274) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 96 | 56 | 39.3% [23.6, 57.6] (n = 56) | 52.1% [38.3, 65.5] (n = 96) | 35.7% [20.7, 54.2] (n = 56) | 16.1% [7.0, 32.9] (n = 56) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 198 | 84 | 39.3% [26.2, 54.1] (n = 84) | 47.0% [37.6, 56.6] (n = 198) | 100.0% [95.6, 100.0] (n = 84) | 17.9% [9.3, 31.6] (n = 84) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 114 | 59 | 39.0% [24.2, 56.2] (n = 59) | 52.6% [40.1, 64.8] (n = 114) | 96.6% [83.1, 99.4] (n = 59) | 16.9% [8.0, 32.3] (n = 59) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 118 | 59 | 39.0% [23.7, 56.7] (n = 59) | 50.0% [37.7, 62.3] (n = 118) | 96.6% [83.1, 99.4] (n = 59) | 16.9% [7.5, 34.0] (n = 59) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 212 | 98 | 38.8% [26.7, 52.5] (n = 98) | 47.6% [38.5, 56.9] (n = 212) | 0.0% [0.0, 3.8] (n = 98) | 0.0% [0.0, 3.8] (n = 98) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 100 | 50 | 38.0% [22.1, 57.0] (n = 50) | 57.0% [43.4, 69.6] (n = 100) | 48.0% [30.0, 66.5] (n = 50) | 6.0% [1.6, 20.3] (n = 50) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 104 | 45 | 37.8% [21.7, 57.1] (n = 45) | 44.2% [31.8, 57.4] (n = 104) | 48.9% [29.4, 68.7] (n = 45) | 8.9% [2.5, 27.4] (n = 45) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 110 | 41 | 36.6% [19.6, 57.7] (n = 41) | 49.1% [36.6, 61.7] (n = 110) | 100.0% [91.4, 100.0] (n = 41) | 17.1% [6.6, 37.4] (n = 41) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 42 | 11 | 36.4% [10.8, 73.0] (n = 11) | 50.0% [30.7, 69.3] (n = 42) | 100.0% [74.1, 100.0] (n = 11) | 36.4% [10.8, 73.0] (n = 11) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 94 | 28 | 35.7% [16.3, 61.2] (n = 28) | 31.9% [20.6, 45.9] (n = 94) | 28.6% [11.7, 54.7] (n = 28) | 21.4% [7.6, 47.6] (n = 28) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 128 | 40 | 35.0% [18.1, 56.7] (n = 40) | 39.1% [28.2, 51.1] (n = 128) | 100.0% [91.2, 100.0] (n = 40) | 5.0% [0.9, 23.6] (n = 40) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 392 | 359 | 33.7% [27.3, 40.8] (n = 359) | 41.6% [35.1, 48.3] (n = 392) | 19.5% [14.4, 25.9] (n = 359) | 2.2% [0.9, 5.6] (n = 359) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 12 | 6 | 33.3% [6.1, 79.2] (n = 6) | 50.0% [18.8, 81.2] (n = 12) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |
| undead_banshee | Undead | STRONG | 18 | 36 | 12 | 33.3% [9.7, 70.0] (n = 12) | 44.4% [24.6, 66.3] (n = 36) | 100.0% [75.8, 100.0] (n = 12) | 8.3% [1.6, 33.9] (n = 12) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 102 | 65 | 32.3% [19.0, 49.3] (n = 65) | 42.2% [30.0, 55.4] (n = 102) | 12.3% [4.9, 27.7] (n = 65) | 0.0% [0.0, 5.6] (n = 65) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 200 | 115 | 31.3% [21.0, 43.8] (n = 115) | 42.0% [33.0, 51.6] (n = 200) | 95.7% [87.5, 98.6] (n = 115) | 12.2% [6.2, 22.5] (n = 115) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 112 | 52 | 30.8% [16.5, 50.0] (n = 52) | 40.2% [28.5, 53.1] (n = 112) | 76.9% [57.9, 89.0] (n = 52) | 11.5% [4.0, 29.0] (n = 52) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 126 | 52 | 28.8% [15.3, 47.6] (n = 52) | 43.7% [32.2, 55.8] (n = 126) | 96.2% [81.1, 99.3] (n = 52) | 5.8% [1.5, 19.6] (n = 52) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 94 | 36 | 27.8% [12.5, 50.9] (n = 36) | 38.3% [26.0, 52.3] (n = 94) | 27.8% [12.5, 50.9] (n = 36) | 5.6% [1.0, 25.8] (n = 36) |  |
| demon_night_terror | Demon | MODERATE | 19 | 130 | 58 | 27.6% [15.1, 44.9] (n = 58) | 41.5% [30.8, 53.1] (n = 130) | 29.3% [16.5, 46.5] (n = 58) | 13.8% [5.7, 29.8] (n = 58) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 174 | 121 | 27.3% [17.8, 39.3] (n = 121) | 36.8% [27.7, 46.9] (n = 174) | 34.7% [23.9, 47.4] (n = 121) | 5.0% [1.7, 13.6] (n = 121) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 34 | 15 | 26.7% [7.7, 61.3] (n = 15) | 17.6% [6.2, 41.0] (n = 34) | 0.0% [0.0, 20.4] (n = 15) | 0.0% [0.0, 20.4] (n = 15) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 32 | 16 | 25.0% [7.1, 59.1] (n = 16) | 37.5% [18.5, 61.4] (n = 32) | 25.0% [7.1, 59.1] (n = 16) | 6.3% [1.2, 27.4] (n = 16) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 88 | 32 | 25.0% [10.2, 49.5] (n = 32) | 43.2% [29.7, 57.8] (n = 88) | 18.8% [6.6, 43.0] (n = 32) | 6.3% [1.1, 28.3] (n = 32) |  |
| undead_revenant | Undead | MODERATE | 19 | 108 | 41 | 24.4% [10.9, 45.9] (n = 41) | 36.1% [24.9, 49.1] (n = 108) | 19.5% [7.9, 40.8] (n = 41) | 14.6% [5.1, 35.3] (n = 41) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 40 | 17 | 23.5% [6.8, 56.4] (n = 17) | 40.0% [21.9, 61.3] (n = 40) | 94.1% [72.3, 99.0] (n = 17) | 11.8% [2.1, 45.0] (n = 17) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 106 | 40 | 22.5% [9.8, 43.7] (n = 40) | 43.4% [31.6, 56.0] (n = 106) | 100.0% [91.2, 100.0] (n = 40) | 5.0% [0.9, 23.6] (n = 40) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 120 | 55 | 20.0% [9.6, 37.0] (n = 55) | 39.2% [28.1, 51.5] (n = 120) | 100.0% [93.5, 100.0] (n = 55) | 2.0% [0.4, 10.2] (n = 51) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 122 | 50 | 16.0% [6.4, 34.6] (n = 50) | 34.4% [24.1, 46.5] (n = 122) | 0.0% [0.0, 7.1] (n = 50) | 0.0% [0.0, 7.1] (n = 50) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 82 | 32 | 15.6% [5.2, 38.4] (n = 32) | 28.0% [16.8, 43.0] (n = 82) | 62.5% [38.8, 81.4] (n = 32) | 9.4% [2.4, 30.1] (n = 32) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 20 | 14 | 14.3% [2.6, 51.3] (n = 14) | 40.0% [16.8, 68.7] (n = 20) | 100.0% [78.5, 100.0] (n = 14) | 14.3% [2.6, 51.3] (n = 14) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 116 | 41 | 12.2% [4.0, 31.4] (n = 41) | 40.5% [28.9, 53.2] (n = 116) | 0.0% [0.0, 8.6] (n = 41) | 0.0% [0.0, 8.6] (n = 41) |  |
| demon_soul_taker | Demon | STRONG | 18 | 38 | 13 | 7.7% [1.3, 34.5] (n = 13) | 36.8% [19.1, 59.0] (n = 38) | 100.0% [77.2, 100.0] (n = 13) | 0.0% [0.0, 22.8] (n = 13) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 8 | 1 | 0.0% [0.0, 79.3] (n = 1) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 10 | 4 | 0.0% [0.0, 49.0] (n = 4) | 40.0% [11.8, 76.9] (n = 10) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 8 | 2 | 0.0% [0.0, 65.8] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| mage_chronomancer | Mage | STRONG | 17 | 8 | 4 | 0.0% [0.0, 49.0] (n = 4) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 0.0% [0.0, 79.3] (n = 1) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 18 | 6 | 0.0% [0.0, 39.0] (n = 6) | 33.3% [13.8, 60.9] (n = 18) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1628 | 50.9% [47.7, 54.1] (n = 1628) | 23.1% [20.5, 26.0] (n = 1626) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| beast-pack-call | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| beast-savage-bite | Beast | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-divine-blessing | Celestial | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-purify | Celestial | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| demon-blood-pact | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| demon-hex-of-ruin | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | Dragon | 6 | 100.0% [61.0, 100.0] (n = 6) | 50.0% [16.1, 83.9] (n = 6) |
| dragon-dragonscale | Dragon | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| dragon-tyrants-roar | Dragon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| flame-blade | universal | 3096 | 54.2% [52.1, 56.3] (n = 3096) | 25.5% [23.5, 27.7] (n = 3096) |
| iron-fortress | universal | 3072 | 49.5% [47.4, 51.7] (n = 3072) | 23.1% [21.2, 25.2] (n = 3072) |
| knight-aegis | Knight | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| knight-hold-the-line | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |
| lightning-dash | universal | 1604 | 57.9% [54.6, 61.2] (n = 1604) | 29.2% [26.3, 32.4] (n = 1604) |
| mage-arcane-surge | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| mage-counterspell | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| mech-adaptive-shift | Mech | 10 | 30.0% [8.6, 66.2] (n = 10) | 20.0% [6.6, 46.8] (n = 10) |
| mech-countermeasure | Mech | 10 | 50.0% [19.1, 80.9] (n = 10) | 30.0% [8.6, 66.2] (n = 10) |
| mirror-curse | universal | 1650 | 37.5% [34.4, 40.6] (n = 1650) | 15.1% [12.9, 17.6] (n = 1648) |
| ninja-assassins-mark | Ninja | 6 | 33.3% [6.1, 79.2] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| ninja-shadow-feint | Ninja | 10 | 40.0% [11.8, 76.9] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |
| ninja-smoke-screen | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-broadside | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | Pirate | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| pirate-victory-rum | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-focused-strike | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-perfect-parry | Samurai | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| samurai-unwavering-blade | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| spell-shield | universal | 1626 | 41.3% [38.2, 44.4] (n = 1626) | 10.8% [8.9, 13.1] (n = 1610) |
| spirit-mind-fog | Spirit | 6 | 66.7% [20.8, 93.9] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | Spirit | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spirit-spirit-silence | Spirit | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| time-snare | universal | 1568 | 51.5% [48.3, 54.8] (n = 1568) | 23.2% [20.5, 26.2] (n = 1568) |
| undead-deathless | Undead | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| undead-grave-chill | Undead | 8 | 75.0% [30.1, 95.4] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |
| undead-raise-the-fallen | Undead | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | universal | 1614 | 52.0% [48.7, 55.2] (n = 1614) | 23.5% [20.8, 26.4] (n = 1610) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16080 |
| Duels per set | 3: 1196 (29.9%); 4: 1528 (38.2%); 5: 1276 (31.9%) |
| Seat 1 wins the set | 49.8% [49.4, 50.1] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.7, 50.0] (n = 16080) |
| Initial marker holder wins the set | 50.7% [50.4, 51.1] (n = 4000) |
| Marker holder wins a duel | 50.8% [50.6, 51.0] (n = 16080) |
| Tie-breaks | FINAL_SPEED: 861 (5.4%); NONE: 14972 (93.1%); PRIORITY_MARKER: 247 (1.5%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3136 | 2528 | 55.5% [52.7, 58.3] (n = 2528) |
| Celestial | 14602 | 4706 | 3883 | 49.3% [47.2, 51.3] (n = 3883) |
| Demon | 8428 | 2500 | 2003 | 45.6% [42.6, 48.7] (n = 2003) |
| Dragon | 14370 | 4606 | 3736 | 49.8% [47.7, 51.9] (n = 3736) |
| Knight | 8060 | 2524 | 1962 | 61.5% [58.6, 64.4] (n = 1962) |
| Mage | 7682 | 2316 | 1851 | 44.7% [41.6, 47.8] (n = 1851) |
| Mech | 13450 | 4492 | 3572 | 46.5% [44.3, 48.7] (n = 3572) |
| Ninja | 8206 | 2962 | 2400 | 47.4% [44.6, 50.2] (n = 2400) |
| Pirate | 7680 | 2574 | 2090 | 49.1% [46.2, 52.0] (n = 2090) |
| Samurai | 8100 | 2882 | 2311 | 45.4% [42.4, 48.4] (n = 2311) |
| Spirit | 13498 | 4784 | 3859 | 54.2% [52.2, 56.3] (n = 3859) |
| Undead | 7694 | 2518 | 1965 | 50.3% [47.2, 53.4] (n = 1965) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 94 | 18.1% [9.9, 30.8] (n = 94) |
| 2+1+1+1 | 674 | 16.8% [13.3, 20.9] (n = 674) |
| 2+2+1 | 800 | 33.1% [28.9, 37.6] (n = 800) |
| 3+1+1 | 710 | 36.6% [32.0, 41.5] (n = 710) |
| 3+2 | 2146 | 51.9% [49.3, 54.4] (n = 2146) |
| 4+1 | 1686 | 46.7% [43.8, 49.7] (n = 1686) |
| 5 | 1890 | 76.4% [74.0, 78.7] (n = 1890) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 5054 |
| partnership qualifies | 1516 |
| two factions with two fighters, not partners | 1430 |

| Deck archetype | Set win rate |
|---|---|
| duo | 69.0% [66.0, 71.7] (n = 1604) |
| pair-duo | 62.4% [59.5, 65.2] (n = 1638) |
| quad | 42.4% [39.3, 45.4] (n = 1610) |
| random | 27.0% [24.3, 29.8] (n = 1594) |
| ready | 48.9% [45.8, 52.0] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32160 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6500 | 20.2% | 6446 | 29 | 25 | 41.0% [39.5, 42.5] (n = 6500) |
| tier II | 14871 | 46.2% | 14801 | 70 | 0 | 51.0% [50.2, 51.8] (n = 14871) |
| tier III | 7482 | 23.3% | 7455 | 27 | 0 | 64.6% [63.1, 66.0] (n = 7482) |
| partnership | 5972 | 18.6% | 5937 | 31 | 4 | 54.9% [53.2, 56.6] (n = 5972) |
| pair same-faction | 8742 | 27.2% | 8700 | 28 | 14 | 50.4% [49.9, 51.0] (n = 8742) |
| pair cross-faction | 3184 | 9.9% | 3150 | 16 | 18 | 42.6% [40.4, 44.7] (n = 3184) |
| chain 1-faction | 9489 | 29.5% | 9448 | 41 | 0 | 58.9% [58.2, 59.7] (n = 9489) |
| chain 2-faction | 80 | 0.2% | 78 | 2 | 0 | 76.3% [61.4, 86.6] (n = 80) |
| chain 3-faction | 10 | 0.0% | 10 | 0 | 0 | 60.0% [23.1, 88.2] (n = 10) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11926 / 9579 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 88 (0.9%); pair same-faction: 9489 (99.1%) |
| Most selected synergies | celestial-host-ii (2175), spirit-veil-ii (1916), dragon-roost-ii (1810), mech-assembly-ii (1756), beast-wild-pack-ii (1187), heavenly-chorus (1181), dragonflight (1137), guardian-choir (1097) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1625 (5.1%); 1: 9196 (28.6%); 2: 16883 (52.5%); 3: 4456 (13.9%) |
| Duel win rate with 0 synergies | 24.5% [22.1, 27.1] (n = 1625) |
| Duel win rate with 1 synergies | 43.6% [42.8, 44.5] (n = 9196) |
| Duel win rate with 2 synergies | 54.7% [54.1, 55.3] (n = 16883) |
| Duel win rate with 3 synergies | 54.6% [52.7, 56.5] (n = 4456) |
| Applied effects on a fighter | mean 3.59, sd 1.59 |
| Own sources with an applied effect | mean 2.63, sd 1.11 |
| Own synergies decided the duel (winner flips without them) | 34.7% [34.2, 35.3] (n = 30535) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 42; magic card: 40; own ability: 42; own magic: 40 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 297 (1.8%); no counter: 5741 (35.7%); one side's counter bonus applied: 10042 (62.5%) |
| The sole counter bonus wins the duel | 80.5% [79.4, 81.6] (n = 10042) |
| Counter cycle | normal: 16080 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 35.8% [35.5, 36.2] (n = 32160) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11522) |
| Own magic decided the duel | 20.9% [20.0, 21.8] (n = 11482) |
| Suppressed committed magic | armor-shatter: 30; beast-feral-rage: 1; beast-savage-bite: 5; celestial-divine-blessing: 2; celestial-purify: 2; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-tyrants-roar: 2; flame-blade: 55; iron-fortress: 46; knight-aegis: 2; knight-hold-the-line: 2; lightning-dash: 25; mage-counterspell: 2; mage-transmutation: 2; mech-countermeasure: 2; mech-overclock: 2; mirror-curse: 19; ninja-assassins-mark: 2; pirate-victory-rum: 8; samurai-perfect-parry: 2; samurai-unwavering-blade: 8; spell-shield: 20; spirit-mind-fog: 2; time-snare: 25; undead-deathless: 1; undead-grave-chill: 2; undead-raise-the-fallen: 1; weakening-curse: 26 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 869 | 45.5% [41.0, 50.0] (n = 869) |
| beast-feral-rage | 85 | 78.8% [65.0, 88.2] (n = 85) |
| beast-pack-call | 68 | 83.8% [68.7, 92.5] (n = 68) |
| beast-savage-bite | 55 | 87.3% [71.0, 95.0] (n = 55) |
| celestial-divine-blessing | 76 | 71.1% [55.7, 82.7] (n = 76) |
| celestial-last-light | 58 | 82.8% [65.4, 92.4] (n = 58) |
| celestial-purify | 90 | 73.3% [59.3, 83.8] (n = 90) |
| demon-blood-pact | 72 | 68.1% [52.0, 80.7] (n = 72) |
| demon-damnation | 46 | 60.9% [40.8, 77.8] (n = 46) |
| demon-hex-of-ruin | 74 | 56.8% [40.9, 71.3] (n = 74) |
| dragon-dragonfire | 116 | 73.3% [60.9, 82.9] (n = 116) |
| dragon-dragonscale | 95 | 78.9% [66.1, 87.8] (n = 95) |
| dragon-tyrants-roar | 102 | 52.0% [39.0, 64.7] (n = 102) |
| flame-blade | 2342 | 48.6% [46.1, 51.0] (n = 2342) |
| iron-fortress | 1505 | 49.8% [46.6, 52.9] (n = 1505) |
| knight-aegis | 58 | 62.1% [44.0, 77.3] (n = 58) |
| knight-hold-the-line | 44 | 81.8% [61.5, 92.7] (n = 44) |
| knight-rally-banner | 78 | 94.9% [83.1, 98.6] (n = 78) |
| lightning-dash | 885 | 44.9% [40.5, 49.3] (n = 885) |
| mage-arcane-surge | 65 | 83.1% [67.4, 92.1] (n = 65) |
| mage-counterspell | 76 | 81.6% [67.3, 90.5] (n = 76) |
| mage-transmutation | 58 | 29.3% [16.2, 47.0] (n = 58) |
| mech-adaptive-shift | 74 | 48.6% [33.4, 64.1] (n = 74) |
| mech-countermeasure | 70 | 68.6% [52.1, 81.4] (n = 70) |
| mech-overclock | 87 | 64.4% [49.9, 76.6] (n = 87) |
| mirror-curse | 863 | 32.3% [28.3, 36.6] (n = 863) |
| ninja-assassins-mark | 68 | 58.8% [42.2, 73.6] (n = 68) |
| ninja-shadow-feint | 79 | 64.6% [49.0, 77.5] (n = 79) |
| ninja-smoke-screen | 78 | 66.7% [51.0, 79.4] (n = 78) |
| pirate-broadside | 70 | 62.9% [46.3, 76.8] (n = 70) |
| pirate-plunder | 48 | 83.3% [64.2, 93.3] (n = 48) |
| pirate-victory-rum | 60 | 65.0% [47.5, 79.2] (n = 60) |
| samurai-focused-strike | 64 | 56.3% [39.3, 71.8] (n = 64) |
| samurai-perfect-parry | 90 | 70.0% [55.7, 81.3] (n = 90) |
| samurai-unwavering-blade | 74 | 79.7% [64.6, 89.4] (n = 74) |
| spell-shield | 829 | 34.7% [30.5, 39.2] (n = 829) |
| spirit-mind-fog | 74 | 74.3% [58.7, 85.5] (n = 74) |
| spirit-phantom-ward | 57 | 82.5% [65.0, 92.3] (n = 57) |
| spirit-spirit-silence | 88 | 79.5% [65.5, 88.8] (n = 88) |
| time-snare | 819 | 44.2% [39.7, 48.8] (n = 819) |
| undead-deathless | 69 | 56.5% [40.9, 70.9] (n = 69) |
| undead-grave-chill | 82 | 61.0% [45.7, 74.3] (n = 82) |
| undead-raise-the-fallen | 70 | 65.7% [49.7, 78.8] (n = 70) |
| weakening-curse | 792 | 41.8% [37.2, 46.6] (n = 792) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3116 (19.4%); chaotic-battlefield: 3285 (20.4%); heavy-fog: 3249 (20.2%); knights-kingdom: 3171 (19.7%); wind-festival: 3259 (20.3%) |
| Chosen by the previous loser | blood-moon: 2350; chaotic-battlefield: 2479; heavy-fog: 2403; knights-kingdom: 2403; wind-festival: 2445 |
| The chooser wins the duel | 47.7% [46.4, 49.0] (n = 12080) |
| The winner of duel 1 wins the set | 71.6% [69.6, 73.5] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.13, sd 0.71; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 49.4% [47.4, 51.4] (n = 4848) | 47.5% [45.3, 49.7] (n = 3815) | mean 4.86, sd 3.94 | 29.7% [26.2, 33.5] (n = 1201) |
| special-mechanic | 46.4% [43.7, 49.1] (n = 2479) | 52.5% [49.4, 55.6] (n = 1952) | mean 4.50, sd 3.54 | 22.8% [18.4, 27.8] (n = 602) |
| universal-stat | 46.6% [44.7, 48.6] (n = 4753) | 47.1% [44.9, 49.3] (n = 3902) | mean 4.95, sd 4.11 | 60.5% [56.4, 64.5] (n = 1112) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 3116 | 2350 | 47.4% [44.7, 50.2] (n = 2350) | 46.1% [43.0, 49.2] (n = 1918) | – | 66 |
| heavy-fog | universal-stat | 3249 | 2403 | 45.9% [43.2, 48.7] (n = 2403) | 48.0% [44.9, 51.1] (n = 1984) | – | 58 |
| knights-kingdom | faction | 3171 | 2403 | 49.0% [46.3, 51.8] (n = 2403) | 47.9% [44.7, 51.1] (n = 1848) | 85.0% [78.8, 89.7] (n = 341) | 68 |
| wind-festival | faction | 3259 | 2445 | 49.8% [47.0, 52.5] (n = 2445) | 47.2% [44.1, 50.2] (n = 1967) | 57.5% [51.1, 63.7] (n = 452) | 66 |
| chaotic-battlefield | special-mechanic | 3285 | 2479 | 46.4% [43.7, 49.1] (n = 2479) | 52.5% [49.4, 55.6] (n = 1952) | – | 51 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.71, sd 5.23; max 68 |
| Loser's power | mean 32.88, sd 4.55 |
| Margin | mean 4.82, sd 3.93; max 30 |
| Final power quantiles (10/25/50/75/90%) | 29 / 32 / 35 / 39 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.5% [49.0, 50.0] (n = 19181) |
| strength MODERATE | 48.9% [47.9, 50.0] (n = 9897) |
| strength STRONG | 57.0% [54.3, 59.8] (n = 2214) |
| strength EXCEPTIONAL | 55.1% [50.5, 59.6] (n = 868) |
| stat total 15 | 54.3% [46.9, 61.5] (n = 335) |
| stat total 16 | 55.5% [49.5, 61.4] (n = 533) |
| stat total 17 | 53.6% [47.3, 59.7] (n = 478) |
| stat total 18 | 58.0% [54.8, 61.1] (n = 1736) |
| stat total 19 | 48.2% [46.8, 49.7] (n = 6279) |
| stat total 20 | 50.2% [48.1, 52.2] (n = 3618) |
| stat total 21 | 49.8% [49.1, 50.4] (n = 17185) |
| stat total 22 | 47.2% [44.3, 50.1] (n = 1996) |
| submitted stance ATTACK | 50.2% [49.3, 51.1] (n = 13867) |
| submitted stance DEFENSE | 53.3% [52.0, 54.5] (n = 9195) |
| submitted stance SPEED | 46.4% [45.1, 47.6] (n = 9098) |
| Own ability decisive (all fighters) | 13.7% [13.3, 14.2] (n = 32118) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 102 | 67 | 92.5% [79.7, 97.5] (n = 67) | 69.6% [56.1, 80.4] (n = 102) | 100.0% [94.6, 100.0] (n = 67) | 56.7% [40.4, 71.7] (n = 67) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 48 | 26 | 92.3% [66.7, 98.6] (n = 26) | 75.0% [55.1, 88.0] (n = 48) | 100.0% [87.1, 100.0] (n = 26) | 69.2% [42.4, 87.3] (n = 26) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 30 | 86.7% [62.1, 96.3] (n = 30) | 56.5% [36.8, 74.4] (n = 46) | 100.0% [88.6, 100.0] (n = 30) | 80.0% [54.8, 93.0] (n = 30) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 70 | 51 | 82.4% [64.4, 92.3] (n = 51) | 68.6% [52.6, 81.1] (n = 70) | 100.0% [93.0, 100.0] (n = 51) | 51.0% [33.2, 68.6] (n = 51) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 126 | 88 | 79.5% [65.5, 88.8] (n = 88) | 71.4% [59.3, 81.1] (n = 126) | 53.4% [39.1, 67.1] (n = 88) | 22.7% [12.8, 37.0] (n = 88) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 26 | 76.9% [49.7, 91.8] (n = 26) | 68.0% [49.2, 82.3] (n = 50) | 100.0% [87.1, 100.0] (n = 26) | 76.9% [49.7, 91.8] (n = 26) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 106 | 94 | 76.6% [62.8, 86.4] (n = 94) | 64.2% [50.7, 75.7] (n = 106) | 78.7% [65.1, 88.0] (n = 94) | 18.1% [9.8, 31.1] (n = 94) |  |
| mage_storm_caller | Mage | STRONG | 18 | 88 | 64 | 76.6% [60.0, 87.7] (n = 64) | 44.3% [30.8, 58.7] (n = 88) | 100.0% [94.3, 100.0] (n = 64) | 54.7% [38.1, 70.3] (n = 64) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 276 | 231 | 74.5% [65.9, 81.4] (n = 231) | 50.0% [41.8, 58.2] (n = 276) | 98.7% [95.1, 99.7] (n = 231) | 26.8% [19.8, 35.3] (n = 231) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 62 | 38 | 73.7% [51.2, 88.2] (n = 38) | 69.4% [52.1, 82.5] (n = 62) | 100.0% [90.8, 100.0] (n = 38) | 52.6% [31.7, 72.7] (n = 38) |  |
| demon_soul_taker | Demon | STRONG | 18 | 94 | 68 | 73.5% [56.9, 85.4] (n = 68) | 51.1% [37.2, 64.7] (n = 94) | 97.1% [85.1, 99.5] (n = 68) | 32.4% [19.1, 49.2] (n = 68) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 254 | 172 | 72.7% [62.5, 80.9] (n = 172) | 60.2% [51.6, 68.2] (n = 254) | 97.7% [91.9, 99.4] (n = 172) | 18.0% [11.4, 27.4] (n = 172) | high |
| spirit_wind_kami | Spirit | STRONG | 18 | 108 | 83 | 72.3% [57.2, 83.6] (n = 83) | 64.8% [51.7, 76.0] (n = 108) | 100.0% [95.6, 100.0] (n = 83) | 33.7% [20.8, 49.6] (n = 83) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 106 | 64 | 71.9% [54.6, 84.4] (n = 64) | 60.4% [46.9, 72.4] (n = 106) | 84.4% [68.2, 93.1] (n = 64) | 34.4% [20.4, 51.7] (n = 64) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 92 | 60 | 70.0% [52.1, 83.3] (n = 60) | 59.8% [45.6, 72.5] (n = 92) | 100.0% [94.0, 100.0] (n = 60) | 18.3% [8.6, 34.9] (n = 60) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 138 | 124 | 69.4% [57.1, 79.4] (n = 124) | 56.5% [45.3, 67.1] (n = 138) | 98.4% [91.4, 99.7] (n = 124) | 17.7% [10.3, 28.9] (n = 124) | high |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 56 | 26 | 69.2% [42.4, 87.3] (n = 26) | 44.6% [28.3, 62.3] (n = 56) | 100.0% [87.1, 100.0] (n = 26) | 53.8% [29.1, 76.8] (n = 26) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 856 | 719 | 68.6% [63.7, 73.0] (n = 719) | 55.4% [50.9, 59.8] (n = 856) | 45.1% [39.9, 50.3] (n = 719) | 31.3% [26.7, 36.4] (n = 715) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 136 | 114 | 68.4% [55.8, 78.8] (n = 114) | 42.6% [31.7, 54.3] (n = 136) | 94.7% [85.6, 98.2] (n = 114) | 33.3% [22.4, 46.4] (n = 114) | high |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 206 | 147 | 66.7% [55.5, 76.2] (n = 147) | 61.2% [51.7, 69.9] (n = 206) | 98.6% [92.7, 99.8] (n = 147) | 40.8% [30.6, 51.9] (n = 147) | high |
| mage_chronomancer | Mage | STRONG | 17 | 62 | 36 | 66.7% [43.7, 83.7] (n = 36) | 51.6% [34.8, 68.0] (n = 62) | 100.0% [90.4, 100.0] (n = 36) | 55.6% [33.7, 75.4] (n = 36) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 86 | 60 | 66.7% [48.8, 80.7] (n = 60) | 62.8% [48.6, 75.1] (n = 86) | 96.7% [83.3, 99.4] (n = 60) | 50.0% [33.3, 66.7] (n = 60) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 438 | 383 | 66.3% [59.5, 72.5] (n = 383) | 54.3% [48.0, 60.5] (n = 438) | 97.9% [94.8, 99.2] (n = 383) | 29.8% [23.9, 36.4] (n = 383) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 258 | 214 | 65.4% [56.1, 73.7] (n = 214) | 51.6% [43.1, 59.9] (n = 258) | 98.1% [93.4, 99.5] (n = 214) | 26.6% [19.4, 35.4] (n = 214) | high |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 134 | 101 | 65.3% [51.6, 76.9] (n = 101) | 60.4% [48.6, 71.2] (n = 134) | 100.0% [96.3, 100.0] (n = 101) | 30.7% [19.8, 44.2] (n = 101) |  |
| undead_grave_warden | Undead | STRONG | 18 | 74 | 48 | 64.6% [45.1, 80.2] (n = 48) | 58.1% [42.4, 72.3] (n = 74) | 100.0% [92.6, 100.0] (n = 48) | 33.3% [18.5, 52.4] (n = 48) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 78 | 62 | 64.5% [46.0, 79.5] (n = 62) | 55.1% [40.3, 69.1] (n = 78) | 100.0% [94.2, 100.0] (n = 62) | 21.0% [10.4, 37.8] (n = 62) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 316 | 268 | 63.4% [54.9, 71.2] (n = 268) | 55.7% [48.1, 63.1] (n = 316) | 23.9% [17.5, 31.7] (n = 268) | 6.0% [3.1, 11.3] (n = 268) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 108 | 76 | 63.2% [47.3, 76.6] (n = 76) | 62.0% [48.8, 73.7] (n = 108) | 100.0% [95.2, 100.0] (n = 76) | 48.6% [33.0, 64.4] (n = 70) |  |
| beast_cave_bear | Beast | WEAK | 21 | 312 | 290 | 62.8% [54.7, 70.2] (n = 290) | 53.2% [45.6, 60.7] (n = 312) | 100.0% [98.7, 100.0] (n = 290) | 21.7% [15.8, 29.1] (n = 290) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 32 | 62.5% [39.8, 80.8] (n = 32) | 59.1% [43.0, 73.4] (n = 66) | 100.0% [89.3, 100.0] (n = 32) | 50.0% [29.5, 70.5] (n = 32) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 274 | 240 | 62.5% [53.5, 70.7] (n = 240) | 65.7% [57.7, 72.9] (n = 274) | 11.7% [7.1, 18.6] (n = 240) | 4.2% [1.8, 9.3] (n = 240) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 140 | 102 | 61.8% [48.4, 73.6] (n = 102) | 62.1% [50.5, 72.5] (n = 140) | 87.3% [75.7, 93.8] (n = 102) | 32.4% [21.5, 45.5] (n = 102) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 308 | 282 | 61.7% [53.8, 69.0] (n = 282) | 51.9% [44.5, 59.3] (n = 308) | 41.8% [34.0, 50.1] (n = 282) | 10.6% [6.6, 16.8] (n = 282) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 282 | 258 | 61.6% [53.1, 69.5] (n = 258) | 54.6% [46.6, 62.4] (n = 282) | 69.8% [61.4, 77.0] (n = 258) | 13.2% [8.5, 20.0] (n = 258) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 170 | 112 | 61.6% [48.6, 73.2] (n = 112) | 58.2% [47.8, 68.0] (n = 170) | 67.9% [54.8, 78.6] (n = 112) | 27.7% [17.7, 40.4] (n = 112) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 152 | 112 | 61.6% [48.6, 73.1] (n = 112) | 51.3% [40.4, 62.1] (n = 152) | 100.0% [96.7, 100.0] (n = 112) | 11.6% [5.7, 22.3] (n = 112) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 256 | 177 | 61.6% [51.3, 70.9] (n = 177) | 48.4% [40.0, 57.0] (n = 256) | 100.0% [97.9, 100.0] (n = 177) | 32.2% [23.5, 42.3] (n = 177) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 292 | 246 | 61.4% [52.9, 69.2] (n = 246) | 53.1% [45.3, 60.8] (n = 292) | 100.0% [98.5, 100.0] (n = 246) | 19.5% [13.6, 27.2] (n = 246) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 76 | 46 | 60.9% [40.8, 77.8] (n = 46) | 60.5% [44.7, 74.4] (n = 76) | 91.3% [73.2, 97.6] (n = 46) | 39.1% [22.2, 59.2] (n = 46) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 236 | 166 | 60.8% [50.4, 70.4] (n = 166) | 53.4% [44.9, 61.7] (n = 236) | 53.0% [42.2, 63.6] (n = 166) | 25.3% [17.2, 35.5] (n = 166) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 160 | 132 | 60.6% [48.9, 71.2] (n = 132) | 50.6% [40.4, 60.8] (n = 160) | 80.3% [69.2, 88.1] (n = 132) | 30.3% [20.7, 42.0] (n = 132) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 43 | 60.5% [40.3, 77.6] (n = 43) | 42.2% [27.5, 58.4] (n = 64) | 95.3% [77.8, 99.2] (n = 43) | 41.9% [24.3, 61.7] (n = 43) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 316 | 268 | 60.1% [51.6, 67.9] (n = 268) | 54.7% [47.1, 62.2] (n = 316) | 100.0% [98.6, 100.0] (n = 268) | 11.6% [7.2, 18.0] (n = 268) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 140 | 96 | 59.4% [45.4, 71.9] (n = 96) | 41.4% [30.6, 53.1] (n = 140) | 84.4% [71.9, 91.9] (n = 96) | 36.2% [24.0, 50.5] (n = 94) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 100 | 66 | 59.1% [42.4, 73.9] (n = 66) | 59.0% [45.6, 71.2] (n = 100) | 100.0% [94.5, 100.0] (n = 66) | 48.5% [32.1, 65.2] (n = 66) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 84 | 61 | 59.0% [41.6, 74.4] (n = 61) | 48.8% [34.6, 63.2] (n = 84) | 60.7% [43.1, 75.8] (n = 61) | 23.0% [11.6, 40.3] (n = 61) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 68 | 34 | 58.8% [36.0, 78.4] (n = 34) | 54.4% [38.3, 69.6] (n = 68) | 100.0% [89.8, 100.0] (n = 34) | 37.5% [18.5, 61.4] (n = 32) |  |
| undead_grave_digger | Undead | WEAK | 21 | 270 | 218 | 58.7% [49.2, 67.6] (n = 218) | 55.6% [47.5, 63.3] (n = 270) | 32.1% [24.1, 41.3] (n = 218) | 8.3% [4.4, 14.9] (n = 218) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 136 | 106 | 58.5% [45.3, 70.5] (n = 106) | 60.3% [48.8, 70.8] (n = 136) | 100.0% [96.5, 100.0] (n = 106) | 18.9% [10.6, 31.4] (n = 106) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 324 | 284 | 58.1% [50.0, 65.8] (n = 284) | 51.9% [44.4, 59.2] (n = 324) | 50.4% [42.3, 58.4] (n = 284) | 9.9% [6.0, 15.7] (n = 284) |  |
| mech_signal_relay | Mech | WEAK | 21 | 326 | 262 | 58.0% [49.6, 66.0] (n = 262) | 42.0% [34.9, 49.5] (n = 326) | 69.8% [61.5, 77.1] (n = 262) | 20.6% [14.7, 28.2] (n = 262) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 106 | 64 | 57.8% [41.0, 73.0] (n = 64) | 67.0% [53.7, 78.0] (n = 106) | 56.3% [39.3, 71.8] (n = 64) | 9.4% [3.2, 24.2] (n = 64) |  |
| beast_wild_boar | Beast | WEAK | 21 | 326 | 298 | 57.0% [49.0, 64.7] (n = 298) | 57.1% [49.5, 64.3] (n = 326) | 19.8% [14.2, 26.9] (n = 298) | 7.0% [4.0, 12.2] (n = 298) |  |
| knight_iron_charger | Knight | WEAK | 21 | 282 | 252 | 56.3% [47.8, 64.6] (n = 252) | 62.4% [54.4, 69.8] (n = 282) | 2.4% [0.8, 6.8] (n = 252) | 0.8% [0.1, 4.4] (n = 252) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 54 | 32 | 56.3% [33.2, 76.9] (n = 32) | 48.1% [30.7, 66.0] (n = 54) | 100.0% [89.3, 100.0] (n = 32) | 50.0% [28.0, 72.0] (n = 32) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 220 | 180 | 56.1% [46.0, 65.7] (n = 180) | 49.1% [40.0, 58.2] (n = 220) | 75.6% [66.0, 83.1] (n = 180) | 20.6% [13.6, 29.8] (n = 180) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 36 | 55.6% [33.7, 75.4] (n = 36) | 56.7% [39.2, 72.6] (n = 60) | 100.0% [90.4, 100.0] (n = 36) | 35.3% [17.3, 58.7] (n = 34) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 506 | 421 | 55.3% [48.8, 61.7] (n = 421) | 54.3% [48.4, 60.1] (n = 506) | 41.6% [35.3, 48.2] (n = 421) | 24.2% [19.0, 30.3] (n = 421) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 44 | 29 | 55.2% [31.5, 76.7] (n = 29) | 72.7% [53.1, 86.3] (n = 44) | 100.0% [88.3, 100.0] (n = 29) | 63.0% [37.3, 82.9] (n = 27) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 54.8% [32.5, 75.4] (n = 31) | 67.9% [50.1, 81.6] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 48.4% [27.1, 70.2] (n = 31) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 64 | 42 | 54.8% [34.9, 73.2] (n = 42) | 48.4% [32.5, 64.7] (n = 64) | 100.0% [91.6, 100.0] (n = 42) | 42.5% [24.2, 63.1] (n = 40) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 140 | 95 | 54.7% [40.9, 67.9] (n = 95) | 49.3% [38.2, 60.5] (n = 140) | 81.1% [67.7, 89.7] (n = 95) | 15.8% [8.2, 28.2] (n = 95) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 70 | 44 | 54.5% [34.7, 73.1] (n = 44) | 44.3% [29.4, 60.3] (n = 70) | 100.0% [92.0, 100.0] (n = 44) | 40.9% [23.3, 61.3] (n = 44) |  |
| undead_bone_archer | Undead | WEAK | 21 | 246 | 205 | 54.1% [44.5, 63.5] (n = 205) | 50.4% [41.8, 59.0] (n = 246) | 55.1% [45.4, 64.5] (n = 205) | 21.0% [14.3, 29.7] (n = 205) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 170 | 147 | 53.7% [42.8, 64.3] (n = 147) | 47.6% [37.7, 57.8] (n = 170) | 58.5% [47.2, 69.0] (n = 147) | 21.8% [14.1, 32.1] (n = 147) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 348 | 250 | 53.6% [45.1, 61.9] (n = 250) | 55.5% [48.2, 62.5] (n = 348) | 96.8% [92.1, 98.7] (n = 250) | 27.8% [20.9, 36.0] (n = 248) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 42 | 28 | 53.6% [30.4, 75.3] (n = 28) | 47.6% [28.3, 67.6] (n = 42) | 78.6% [52.4, 92.4] (n = 28) | 32.1% [14.5, 57.0] (n = 28) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 198 | 167 | 53.3% [42.8, 63.5] (n = 167) | 54.5% [44.9, 63.8] (n = 198) | 58.1% [47.4, 68.1] (n = 167) | 20.4% [13.1, 30.2] (n = 167) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 836 | 678 | 53.2% [48.0, 58.4] (n = 678) | 47.1% [42.7, 51.6] (n = 836) | 38.6% [33.6, 43.9] (n = 678) | 8.8% [6.3, 12.2] (n = 678) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 332 | 279 | 53.0% [44.8, 61.1] (n = 279) | 46.1% [39.0, 53.3] (n = 332) | 90.0% [83.8, 93.9] (n = 279) | 16.1% [11.1, 22.8] (n = 279) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 180 | 140 | 52.9% [41.7, 63.8] (n = 140) | 44.4% [34.8, 54.5] (n = 180) | 90.0% [80.8, 95.1] (n = 140) | 21.4% [13.6, 32.1] (n = 140) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 852 | 715 | 52.7% [47.7, 57.7] (n = 715) | 48.1% [43.7, 52.5] (n = 852) | 26.0% [21.8, 30.7] (n = 715) | 9.2% [6.7, 12.6] (n = 715) |  |
| undead_ghoul | Undead | MODERATE | 19 | 150 | 124 | 52.4% [40.3, 64.3] (n = 124) | 42.7% [32.4, 53.6] (n = 150) | 98.4% [91.4, 99.7] (n = 124) | 19.4% [11.6, 30.5] (n = 124) |  |
| mech_logic_core | Mech | MODERATE | 20 | 442 | 348 | 52.3% [45.0, 59.5] (n = 348) | 47.3% [41.1, 53.6] (n = 442) | 60.1% [52.6, 67.0] (n = 348) | 17.2% [12.4, 23.5] (n = 348) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 46 | 25 | 52.0% [27.5, 75.6] (n = 25) | 69.6% [49.1, 84.4] (n = 46) | 100.0% [86.7, 100.0] (n = 25) | 47.8% [23.6, 73.1] (n = 23) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 258 | 226 | 51.8% [42.7, 60.7] (n = 226) | 58.5% [50.1, 66.5] (n = 258) | 24.8% [17.8, 33.4] (n = 226) | 3.5% [1.4, 8.8] (n = 226) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 90 | 62 | 51.6% [34.8, 68.0] (n = 62) | 42.2% [29.0, 56.7] (n = 90) | 83.9% [67.4, 92.9] (n = 62) | 20.0% [9.5, 37.3] (n = 60) |  |
| mage_star_sage | Mage | MODERATE | 20 | 190 | 165 | 51.5% [41.1, 61.8] (n = 165) | 48.9% [39.3, 58.7] (n = 190) | 49.7% [39.2, 60.2] (n = 165) | 15.8% [9.6, 24.9] (n = 165) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 90 | 70 | 51.4% [35.7, 66.9] (n = 70) | 60.0% [46.1, 72.5] (n = 90) | 100.0% [94.8, 100.0] (n = 70) | 24.3% [13.2, 40.3] (n = 70) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 212 | 146 | 51.4% [40.3, 62.3] (n = 146) | 53.3% [44.2, 62.2] (n = 212) | 74.0% [62.9, 82.6] (n = 146) | 16.4% [9.7, 26.4] (n = 146) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 406 | 357 | 51.3% [44.1, 58.4] (n = 357) | 51.0% [44.2, 57.7] (n = 406) | 35.3% [28.6, 42.6] (n = 357) | 1.4% [0.5, 4.2] (n = 357) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 134 | 86 | 51.2% [36.7, 65.4] (n = 86) | 43.3% [32.3, 55.0] (n = 134) | 46.5% [32.8, 60.8] (n = 86) | 17.4% [9.0, 31.0] (n = 86) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 80 | 55 | 50.9% [33.4, 68.2] (n = 55) | 55.0% [39.8, 69.3] (n = 80) | 100.0% [93.5, 100.0] (n = 55) | 34.0% [19.0, 52.9] (n = 53) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 372 | 303 | 50.8% [42.9, 58.7] (n = 303) | 53.5% [46.5, 60.4] (n = 372) | 67.7% [59.8, 74.6] (n = 303) | 12.2% [7.9, 18.3] (n = 303) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 384 | 315 | 50.8% [43.2, 58.3] (n = 315) | 45.1% [38.4, 51.8] (n = 384) | 91.7% [86.5, 95.1] (n = 315) | 17.8% [12.7, 24.3] (n = 315) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 306 | 266 | 50.8% [42.6, 58.9] (n = 266) | 47.4% [39.8, 55.1] (n = 306) | 100.0% [98.6, 100.0] (n = 266) | 13.5% [8.9, 20.1] (n = 266) |  |
| mage_ley_walker | Mage | WEAK | 21 | 304 | 245 | 50.6% [41.9, 59.3] (n = 245) | 51.0% [43.3, 58.6] (n = 304) | 39.6% [31.3, 48.5] (n = 245) | 13.1% [8.3, 19.9] (n = 245) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 820 | 712 | 50.3% [45.3, 55.2] (n = 712) | 51.8% [47.2, 56.4] (n = 820) | 0.8% [0.3, 2.4] (n = 712) | 0.3% [0.0, 1.6] (n = 712) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 444 | 383 | 50.1% [43.4, 56.9] (n = 383) | 58.8% [52.4, 64.8] (n = 444) | 0.0% [0.0, 1.0] (n = 383) | 0.0% [0.0, 1.0] (n = 383) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 142 | 114 | 50.0% [37.7, 62.3] (n = 114) | 49.3% [38.2, 60.5] (n = 142) | 30.7% [20.3, 43.5] (n = 114) | 6.1% [2.4, 15.1] (n = 114) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 96 | 68 | 50.0% [34.1, 65.9] (n = 68) | 51.0% [37.5, 64.4] (n = 96) | 67.6% [50.8, 80.9] (n = 68) | 41.2% [26.4, 57.8] (n = 68) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 370 | 316 | 49.4% [42.0, 56.8] (n = 316) | 42.2% [35.5, 49.1] (n = 370) | 0.0% [0.0, 1.2] (n = 316) | 0.0% [0.0, 1.2] (n = 316) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 70 | 39 | 48.7% [28.8, 69.1] (n = 39) | 54.3% [38.6, 69.1] (n = 70) | 94.9% [75.9, 99.1] (n = 39) | 35.9% [19.1, 57.0] (n = 39) |  |
| beast_silverback | Beast | MODERATE | 20 | 244 | 214 | 48.6% [39.3, 58.0] (n = 214) | 51.2% [42.5, 59.9] (n = 244) | 22.9% [16.0, 31.7] (n = 214) | 6.1% [2.9, 12.1] (n = 214) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 366 | 313 | 48.6% [41.0, 56.2] (n = 313) | 47.5% [40.7, 54.5] (n = 366) | 27.5% [21.0, 35.0] (n = 313) | 2.9% [1.3, 6.4] (n = 313) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 258 | 48.4% [40.0, 57.0] (n = 258) | 46.7% [39.2, 54.4] (n = 306) | 25.6% [18.8, 33.8] (n = 258) | 4.3% [1.9, 9.1] (n = 258) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 360 | 314 | 48.4% [40.9, 56.0] (n = 314) | 54.4% [47.3, 61.4] (n = 360) | 29.0% [22.5, 36.5] (n = 314) | 11.1% [7.2, 16.9] (n = 314) |  |
| undead_banshee | Undead | STRONG | 18 | 102 | 58 | 48.3% [31.4, 65.6] (n = 58) | 42.2% [29.7, 55.7] (n = 102) | 100.0% [93.8, 100.0] (n = 58) | 37.9% [22.7, 56.0] (n = 58) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 398 | 334 | 48.2% [40.9, 55.6] (n = 334) | 53.0% [46.3, 59.6] (n = 398) | 44.6% [37.4, 52.1] (n = 334) | 11.1% [7.2, 16.6] (n = 334) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 316 | 273 | 48.0% [40.1, 55.9] (n = 273) | 46.5% [39.2, 54.0] (n = 316) | 45.1% [37.1, 53.3] (n = 273) | 7.0% [3.9, 12.2] (n = 273) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 146 | 98 | 48.0% [35.0, 61.2] (n = 98) | 53.4% [42.2, 64.3] (n = 146) | 98.0% [89.3, 99.6] (n = 98) | 18.5% [10.1, 31.3] (n = 92) |  |
| mage_alchemist | Mage | STRONG | 18 | 76 | 48 | 47.9% [29.8, 66.6] (n = 48) | 48.7% [34.2, 63.4] (n = 76) | 100.0% [92.6, 100.0] (n = 48) | 18.8% [8.1, 37.7] (n = 48) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 140 | 96 | 47.9% [34.7, 61.5] (n = 96) | 42.9% [32.1, 54.4] (n = 140) | 95.8% [86.0, 98.8] (n = 96) | 19.8% [11.1, 32.8] (n = 96) |  |
| mech_gear_scout | Mech | WEAK | 21 | 774 | 610 | 47.9% [42.5, 53.3] (n = 610) | 46.3% [41.8, 50.8] (n = 774) | 98.0% [95.8, 99.1] (n = 610) | 19.0% [15.2, 23.5] (n = 610) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 146 | 107 | 47.7% [34.9, 60.7] (n = 107) | 47.3% [36.4, 58.3] (n = 146) | 30.8% [20.1, 44.1] (n = 107) | 7.5% [2.9, 17.7] (n = 107) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 42 | 47.6% [28.3, 67.6] (n = 42) | 55.7% [39.7, 70.6] (n = 70) | 95.2% [77.3, 99.2] (n = 42) | 42.9% [24.5, 63.5] (n = 42) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 808 | 687 | 47.6% [42.5, 52.8] (n = 687) | 52.0% [47.4, 56.5] (n = 808) | 17.8% [14.1, 22.2] (n = 687) | 4.2% [2.6, 6.8] (n = 687) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 850 | 686 | 47.5% [42.4, 52.7] (n = 686) | 51.8% [47.3, 56.2] (n = 850) | 23.2% [19.0, 27.9] (n = 686) | 5.1% [3.2, 7.9] (n = 686) |  |
| mech_siege_frame | Mech | STRONG | 18 | 246 | 181 | 47.5% [37.7, 57.5] (n = 181) | 39.4% [31.5, 47.9] (n = 246) | 71.3% [61.2, 79.6] (n = 181) | 22.7% [15.3, 32.1] (n = 181) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 312 | 257 | 47.5% [39.2, 55.9] (n = 257) | 55.8% [48.3, 63.0] (n = 312) | 38.5% [30.6, 47.1] (n = 257) | 8.2% [4.6, 14.1] (n = 257) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 94 | 69 | 46.4% [31.0, 62.5] (n = 69) | 46.8% [33.3, 60.8] (n = 94) | 34.8% [21.2, 51.4] (n = 69) | 13.0% [5.6, 27.4] (n = 69) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 318 | 261 | 46.4% [38.2, 54.8] (n = 261) | 51.3% [43.9, 58.6] (n = 318) | 12.3% [7.7, 19.0] (n = 261) | 7.7% [4.2, 13.5] (n = 261) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 272 | 240 | 46.3% [37.8, 55.0] (n = 240) | 44.5% [36.7, 52.5] (n = 272) | 20.0% [13.8, 28.1] (n = 240) | 3.3% [1.3, 8.3] (n = 240) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 158 | 122 | 45.9% [34.0, 58.3] (n = 122) | 49.4% [38.8, 60.0] (n = 158) | 81.1% [69.8, 88.9] (n = 122) | 13.3% [6.9, 24.2] (n = 120) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 72 | 48 | 45.8% [27.9, 64.9] (n = 48) | 55.6% [39.6, 70.5] (n = 72) | 100.0% [92.6, 100.0] (n = 48) | 25.0% [12.0, 44.9] (n = 48) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 284 | 240 | 45.8% [37.2, 54.8] (n = 240) | 50.0% [42.0, 58.0] (n = 284) | 99.2% [95.4, 99.9] (n = 240) | 21.3% [14.9, 29.3] (n = 240) |  |
| mech_steam_golem | Mech | WEAK | 21 | 296 | 273 | 45.8% [37.9, 53.9] (n = 273) | 50.7% [43.0, 58.3] (n = 296) | 6.6% [3.5, 12.1] (n = 273) | 1.5% [0.4, 5.2] (n = 273) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 300 | 256 | 45.7% [37.4, 54.3] (n = 256) | 50.0% [42.6, 57.4] (n = 300) | 7.4% [4.0, 13.2] (n = 256) | 2.3% [0.8, 6.7] (n = 256) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 136 | 97 | 45.4% [32.5, 58.9] (n = 97) | 55.9% [44.3, 66.9] (n = 136) | 79.4% [66.1, 88.4] (n = 97) | 8.2% [3.3, 19.4] (n = 97) |  |
| beast_den_mother | Beast | MODERATE | 20 | 224 | 170 | 45.3% [35.3, 55.7] (n = 170) | 52.2% [43.1, 61.2] (n = 224) | 67.1% [56.5, 76.1] (n = 170) | 6.5% [3.2, 12.8] (n = 168) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 300 | 261 | 45.2% [37.2, 53.5] (n = 261) | 50.0% [42.5, 57.5] (n = 300) | 38.3% [30.3, 47.0] (n = 261) | 6.9% [3.8, 12.2] (n = 261) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 216 | 162 | 45.1% [34.8, 55.7] (n = 162) | 46.3% [37.3, 55.6] (n = 216) | 24.1% [16.1, 34.4] (n = 162) | 6.8% [3.1, 14.2] (n = 162) |  |
| mech_power_converter | Mech | MODERATE | 19 | 130 | 84 | 44.0% [30.3, 58.8] (n = 84) | 54.6% [42.7, 66.0] (n = 130) | 100.0% [95.6, 100.0] (n = 84) | 20.2% [11.0, 34.3] (n = 84) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 142 | 123 | 43.9% [32.4, 56.1] (n = 123) | 50.0% [38.9, 61.1] (n = 142) | 30.9% [20.5, 43.7] (n = 123) | 13.0% [6.8, 23.4] (n = 123) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 304 | 235 | 43.8% [35.3, 52.8] (n = 235) | 45.1% [37.6, 52.8] (n = 304) | 51.5% [42.6, 60.3] (n = 235) | 14.5% [9.3, 21.8] (n = 235) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 176 | 137 | 43.8% [32.9, 55.4] (n = 137) | 48.9% [39.0, 58.8] (n = 176) | 95.6% [87.9, 98.5] (n = 137) | 27.0% [18.1, 38.2] (n = 137) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 838 | 695 | 43.6% [38.7, 48.6] (n = 695) | 45.3% [41.1, 49.7] (n = 838) | 63.5% [58.3, 68.3] (n = 695) | 16.4% [13.0, 20.5] (n = 695) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 58 | 46 | 43.5% [25.6, 63.2] (n = 46) | 43.1% [27.2, 60.6] (n = 58) | 95.7% [79.0, 99.2] (n = 46) | 34.8% [18.8, 55.1] (n = 46) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 322 | 283 | 43.5% [35.8, 51.4] (n = 283) | 46.6% [39.4, 53.9] (n = 322) | 22.3% [16.1, 30.0] (n = 283) | 3.5% [1.5, 8.0] (n = 283) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 224 | 166 | 43.4% [33.4, 54.0] (n = 166) | 47.8% [39.0, 56.7] (n = 224) | 48.2% [37.9, 58.7] (n = 166) | 12.0% [6.7, 20.8] (n = 166) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 144 | 130 | 43.1% [31.8, 55.2] (n = 130) | 53.5% [42.1, 64.5] (n = 144) | 96.9% [89.5, 99.2] (n = 130) | 18.5% [10.9, 29.6] (n = 130) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 456 | 377 | 42.7% [36.1, 49.6] (n = 377) | 41.2% [35.3, 47.4] (n = 456) | 25.2% [19.4, 32.0] (n = 377) | 9.0% [5.7, 13.9] (n = 377) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 296 | 256 | 42.6% [34.3, 51.3] (n = 256) | 47.0% [39.3, 54.8] (n = 296) | 43.0% [34.9, 51.4] (n = 256) | 9.4% [5.5, 15.6] (n = 256) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 362 | 336 | 42.6% [35.5, 49.9] (n = 336) | 44.5% [37.6, 51.6] (n = 362) | 23.5% [17.8, 30.5] (n = 336) | 0.0% [0.0, 1.1] (n = 336) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 318 | 272 | 42.3% [34.4, 50.6] (n = 272) | 46.9% [39.4, 54.4] (n = 318) | 39.0% [31.2, 47.3] (n = 272) | 8.1% [4.6, 13.7] (n = 272) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 116 | 42.2% [30.4, 55.0] (n = 116) | 51.8% [41.2, 62.2] (n = 166) | 23.3% [14.3, 35.5] (n = 116) | 1.7% [0.3, 9.1] (n = 116) |  |
| undead_wraith | Undead | MODERATE | 19 | 134 | 102 | 42.2% [29.7, 55.7] (n = 102) | 43.3% [32.3, 55.0] (n = 134) | 33.3% [22.0, 47.0] (n = 102) | 12.7% [6.2, 24.2] (n = 102) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 86 | 62 | 41.9% [26.4, 59.2] (n = 62) | 46.5% [32.5, 61.1] (n = 86) | 58.1% [40.8, 73.6] (n = 62) | 25.8% [13.7, 43.3] (n = 62) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 64 | 43 | 41.9% [24.3, 61.7] (n = 43) | 43.8% [28.2, 60.7] (n = 64) | 100.0% [91.8, 100.0] (n = 43) | 9.3% [2.6, 28.3] (n = 43) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 152 | 110 | 41.8% [30.4, 54.2] (n = 110) | 46.7% [36.5, 57.2] (n = 152) | 40.9% [29.6, 53.2] (n = 110) | 6.4% [2.5, 15.4] (n = 110) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 334 | 298 | 41.6% [34.0, 49.6] (n = 298) | 43.1% [36.1, 50.5] (n = 334) | 30.5% [23.7, 38.4] (n = 298) | 10.4% [6.5, 16.2] (n = 298) |  |
| undead_revenant | Undead | MODERATE | 19 | 138 | 94 | 41.5% [28.9, 55.2] (n = 94) | 42.0% [31.6, 53.3] (n = 138) | 25.5% [15.4, 39.2] (n = 94) | 12.8% [6.1, 24.9] (n = 94) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 123 | 41.5% [30.0, 53.9] (n = 123) | 44.9% [34.5, 55.8] (n = 158) | 46.3% [34.5, 58.6] (n = 123) | 13.0% [6.9, 23.2] (n = 123) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 82 | 58 | 41.4% [25.5, 59.3] (n = 58) | 58.5% [43.4, 72.2] (n = 82) | 100.0% [93.8, 100.0] (n = 58) | 17.2% [7.6, 34.6] (n = 58) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 29 | 41.4% [20.7, 65.7] (n = 29) | 40.7% [24.5, 59.3] (n = 54) | 93.1% [69.4, 98.8] (n = 29) | 34.5% [15.8, 59.6] (n = 29) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 816 | 708 | 41.2% [36.4, 46.2] (n = 708) | 45.3% [41.0, 49.7] (n = 816) | 29.5% [25.0, 34.5] (n = 708) | 7.1% [4.8, 10.2] (n = 708) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 126 | 98 | 40.8% [28.2, 54.8] (n = 98) | 39.7% [28.5, 52.0] (n = 126) | 95.9% [86.3, 98.9] (n = 98) | 20.4% [11.5, 33.6] (n = 98) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 144 | 118 | 40.7% [29.3, 53.2] (n = 118) | 50.0% [39.0, 61.0] (n = 144) | 96.6% [88.7, 99.0] (n = 118) | 12.7% [6.5, 23.3] (n = 118) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 316 | 268 | 39.9% [32.2, 48.2] (n = 268) | 50.9% [43.4, 58.5] (n = 316) | 31.7% [24.3, 40.1] (n = 268) | 15.3% [10.2, 22.2] (n = 268) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 336 | 291 | 39.9% [32.4, 47.8] (n = 291) | 43.5% [36.4, 50.8] (n = 336) | 7.6% [4.3, 12.8] (n = 291) | 0.7% [0.1, 3.8] (n = 291) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 288 | 252 | 39.7% [31.7, 48.2] (n = 252) | 45.1% [37.5, 53.0] (n = 288) | 30.2% [22.8, 38.8] (n = 252) | 4.0% [1.7, 9.0] (n = 252) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 28 | 39.3% [19.4, 63.5] (n = 28) | 47.8% [29.2, 67.0] (n = 46) | 100.0% [87.9, 100.0] (n = 28) | 25.0% [10.0, 49.9] (n = 28) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 128 | 101 | 38.6% [26.7, 52.1] (n = 101) | 41.4% [30.7, 52.9] (n = 128) | 52.5% [39.3, 65.3] (n = 101) | 9.9% [4.3, 21.2] (n = 101) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 74 | 52 | 38.5% [22.4, 57.5] (n = 52) | 48.6% [33.4, 64.1] (n = 74) | 96.2% [81.1, 99.3] (n = 52) | 26.9% [13.7, 46.1] (n = 52) |  |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 86 | 38.4% [25.8, 52.8] (n = 86) | 39.8% [29.2, 51.6] (n = 128) | 33.7% [21.1, 49.1] (n = 86) | 10.5% [4.6, 22.2] (n = 86) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 310 | 253 | 37.5% [29.7, 46.2] (n = 253) | 47.7% [40.3, 55.3] (n = 310) | 11.5% [7.1, 18.1] (n = 253) | 4.7% [2.2, 9.9] (n = 253) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 266 | 229 | 37.1% [29.1, 45.9] (n = 229) | 48.1% [40.0, 56.3] (n = 266) | 27.1% [19.9, 35.7] (n = 229) | 4.8% [2.3, 9.8] (n = 229) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 200 | 174 | 36.8% [27.4, 47.3] (n = 174) | 47.0% [37.6, 56.6] (n = 200) | 2.3% [0.6, 8.0] (n = 174) | 1.1% [0.2, 6.2] (n = 174) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 200 | 166 | 36.1% [26.7, 46.8] (n = 166) | 38.5% [29.7, 48.1] (n = 200) | 0.0% [0.0, 2.3] (n = 166) | 0.0% [0.0, 2.3] (n = 166) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 138 | 97 | 36.1% [23.7, 50.6] (n = 97) | 48.6% [37.4, 59.9] (n = 138) | 26.8% [16.3, 40.7] (n = 97) | 4.1% [1.1, 13.9] (n = 97) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 114 | 76 | 35.5% [22.3, 51.4] (n = 76) | 55.3% [42.8, 67.1] (n = 114) | 39.5% [25.4, 55.5] (n = 76) | 13.2% [5.7, 27.4] (n = 76) |  |
| undead_restless_shade | Undead | WEAK | 21 | 266 | 223 | 35.0% [26.9, 44.0] (n = 223) | 38.7% [31.0, 47.0] (n = 266) | 71.3% [62.3, 78.9] (n = 223) | 12.1% [7.5, 18.9] (n = 223) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 62 | 46 | 34.8% [18.8, 55.1] (n = 46) | 45.2% [29.2, 62.2] (n = 62) | 95.7% [79.0, 99.2] (n = 46) | 13.0% [5.0, 29.9] (n = 46) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 132 | 89 | 33.7% [21.6, 48.4] (n = 89) | 40.2% [29.4, 51.9] (n = 132) | 51.7% [37.5, 65.6] (n = 89) | 14.6% [7.2, 27.4] (n = 89) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 120 | 102 | 33.3% [21.9, 47.2] (n = 102) | 49.2% [37.2, 61.2] (n = 120) | 43.1% [30.7, 56.5] (n = 102) | 7.8% [3.1, 18.5] (n = 102) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 168 | 127 | 33.1% [23.0, 45.0] (n = 127) | 45.2% [35.1, 55.7] (n = 168) | 100.0% [97.1, 100.0] (n = 127) | 9.4% [4.6, 18.5] (n = 127) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 840 | 721 | 32.2% [27.7, 37.1] (n = 721) | 48.1% [43.6, 52.6] (n = 840) | 23.7% [19.7, 28.3] (n = 721) | 5.8% [3.9, 8.6] (n = 721) | low |
| mage_battle_mage | Mage | WEAK | 21 | 262 | 220 | 31.8% [23.9, 40.9] (n = 220) | 41.6% [33.8, 49.9] (n = 262) | 25.5% [18.2, 34.4] (n = 220) | 1.8% [0.5, 6.4] (n = 220) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 110 | 98 | 31.6% [20.5, 45.4] (n = 98) | 43.6% [31.6, 56.5] (n = 110) | 37.8% [25.7, 51.6] (n = 98) | 4.1% [1.3, 11.9] (n = 98) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 140 | 90 | 28.9% [17.7, 43.4] (n = 90) | 46.4% [35.5, 57.8] (n = 140) | 64.4% [49.8, 76.8] (n = 90) | 6.7% [2.3, 17.9] (n = 90) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 164 | 116 | 28.4% [18.6, 40.8] (n = 116) | 37.8% [28.3, 48.3] (n = 164) | 51.7% [39.0, 64.2] (n = 116) | 10.3% [5.2, 19.6] (n = 116) | low |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 132 | 92 | 27.2% [16.5, 41.3] (n = 92) | 46.2% [35.1, 57.7] (n = 132) | 78.3% [64.3, 87.8] (n = 92) | 16.3% [8.4, 29.2] (n = 92) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 38 | 26.3% [11.8, 48.8] (n = 38) | 34.4% [20.4, 51.7] (n = 64) | 100.0% [90.8, 100.0] (n = 38) | 11.1% [3.1, 32.8] (n = 36) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 174 | 107 | 26.2% [16.3, 39.2] (n = 107) | 44.8% [35.0, 55.0] (n = 174) | 52.3% [39.3, 65.1] (n = 107) | 9.3% [4.1, 20.1] (n = 107) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 146 | 115 | 26.1% [16.6, 38.4] (n = 115) | 42.5% [31.9, 53.7] (n = 146) | 98.3% [91.0, 99.7] (n = 115) | 6.1% [2.3, 15.0] (n = 115) | low |
| mech_assimilator | Mech | STRONG | 18 | 76 | 52 | 25.0% [12.6, 43.6] (n = 52) | 40.8% [26.9, 56.3] (n = 76) | 84.6% [66.5, 93.9] (n = 52) | 21.2% [10.0, 39.4] (n = 52) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 152 | 108 | 24.1% [14.8, 36.6] (n = 108) | 39.5% [29.4, 50.6] (n = 152) | 71.3% [58.6, 81.3] (n = 108) | 5.6% [2.1, 13.9] (n = 108) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 128 | 84 | 23.8% [13.5, 38.5] (n = 84) | 35.9% [25.4, 48.0] (n = 128) | 100.0% [95.6, 100.0] (n = 84) | 2.4% [0.4, 12.6] (n = 82) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 102 | 54 | 22.2% [10.6, 40.8] (n = 54) | 43.1% [30.5, 56.7] (n = 102) | 100.0% [93.4, 100.0] (n = 54) | 14.8% [5.9, 32.5] (n = 54) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 869 | 45.5% [41.0, 50.0] (n = 869) | 20.5% [17.1, 24.4] (n = 869) |
| beast-feral-rage | Beast | 85 | 78.8% [65.0, 88.2] (n = 85) | 15.3% [7.5, 28.6] (n = 85) |
| beast-pack-call | Beast | 68 | 83.8% [68.7, 92.5] (n = 68) | 33.8% [20.5, 50.4] (n = 68) |
| beast-savage-bite | Beast | 55 | 87.3% [71.0, 95.0] (n = 55) | 25.5% [12.9, 44.0] (n = 55) |
| celestial-divine-blessing | Celestial | 76 | 71.1% [55.7, 82.7] (n = 76) | 25.0% [14.0, 40.5] (n = 76) |
| celestial-last-light | Celestial | 58 | 82.8% [65.4, 92.4] (n = 58) | 29.3% [16.2, 47.1] (n = 58) |
| celestial-purify | Celestial | 90 | 73.3% [59.3, 83.8] (n = 90) | 13.3% [6.2, 26.2] (n = 90) |
| demon-blood-pact | Demon | 72 | 68.1% [52.0, 80.7] (n = 72) | 22.2% [11.7, 38.1] (n = 72) |
| demon-damnation | Demon | 46 | 60.9% [40.8, 77.8] (n = 46) | 27.3% [13.1, 48.2] (n = 44) |
| demon-hex-of-ruin | Demon | 74 | 56.8% [40.9, 71.3] (n = 74) | 10.8% [4.3, 24.7] (n = 74) |
| dragon-dragonfire | Dragon | 116 | 73.3% [60.9, 82.9] (n = 116) | 27.6% [17.9, 39.9] (n = 116) |
| dragon-dragonscale | Dragon | 95 | 78.9% [66.1, 87.8] (n = 95) | 23.2% [13.4, 37.1] (n = 95) |
| dragon-tyrants-roar | Dragon | 102 | 52.0% [39.0, 64.7] (n = 102) | 15.7% [8.1, 28.1] (n = 102) |
| flame-blade | universal | 2342 | 48.6% [46.1, 51.0] (n = 2342) | 19.6% [17.5, 21.8] (n = 2342) |
| iron-fortress | universal | 1505 | 49.8% [46.6, 52.9] (n = 1505) | 22.5% [19.8, 25.4] (n = 1505) |
| knight-aegis | Knight | 58 | 62.1% [44.0, 77.3] (n = 58) | 10.7% [3.7, 27.2] (n = 56) |
| knight-hold-the-line | Knight | 44 | 81.8% [61.5, 92.7] (n = 44) | 15.0% [5.2, 36.0] (n = 40) |
| knight-rally-banner | Knight | 78 | 94.9% [83.1, 98.6] (n = 78) | 43.6% [29.3, 59.0] (n = 78) |
| lightning-dash | universal | 885 | 44.9% [40.5, 49.3] (n = 885) | 22.5% [19.0, 26.5] (n = 885) |
| mage-arcane-surge | Mage | 65 | 83.1% [67.4, 92.1] (n = 65) | 49.2% [33.3, 65.3] (n = 65) |
| mage-counterspell | Mage | 76 | 81.6% [67.3, 90.5] (n = 76) | 55.3% [40.1, 69.5] (n = 76) |
| mage-transmutation | Mage | 58 | 29.3% [16.2, 47.0] (n = 58) | 12.1% [4.7, 27.7] (n = 58) |
| mech-adaptive-shift | Mech | 74 | 48.6% [33.4, 64.1] (n = 74) | 8.1% [2.8, 21.3] (n = 74) |
| mech-countermeasure | Mech | 70 | 68.6% [52.1, 81.4] (n = 70) | 34.3% [21.1, 50.4] (n = 70) |
| mech-overclock | Mech | 87 | 64.4% [49.9, 76.6] (n = 87) | 23.0% [13.2, 37.0] (n = 87) |
| mirror-curse | universal | 863 | 32.3% [28.3, 36.6] (n = 863) | 15.2% [12.2, 18.7] (n = 863) |
| ninja-assassins-mark | Ninja | 68 | 58.8% [42.2, 73.6] (n = 68) | 23.5% [12.4, 40.0] (n = 68) |
| ninja-shadow-feint | Ninja | 79 | 64.6% [49.0, 77.5] (n = 79) | 46.8% [32.5, 61.8] (n = 79) |
| ninja-smoke-screen | Ninja | 78 | 66.7% [51.0, 79.4] (n = 78) | 26.9% [15.7, 42.2] (n = 78) |
| pirate-broadside | Pirate | 70 | 62.9% [46.3, 76.8] (n = 70) | 25.7% [14.2, 42.1] (n = 70) |
| pirate-plunder | Pirate | 48 | 83.3% [64.2, 93.3] (n = 48) | 39.6% [22.9, 59.0] (n = 48) |
| pirate-victory-rum | Pirate | 60 | 65.0% [47.5, 79.2] (n = 60) | 23.3% [11.8, 40.9] (n = 60) |
| samurai-focused-strike | Samurai | 64 | 56.3% [39.3, 71.8] (n = 64) | 21.9% [11.0, 38.8] (n = 64) |
| samurai-perfect-parry | Samurai | 90 | 70.0% [55.7, 81.3] (n = 90) | 17.8% [9.3, 31.3] (n = 90) |
| samurai-unwavering-blade | Samurai | 74 | 79.7% [64.6, 89.4] (n = 74) | 27.0% [15.4, 43.0] (n = 74) |
| spell-shield | universal | 829 | 34.7% [30.5, 39.2] (n = 829) | 12.3% [9.5, 15.8] (n = 812) |
| spirit-mind-fog | Spirit | 74 | 74.3% [58.7, 85.5] (n = 74) | 56.9% [41.1, 71.5] (n = 72) |
| spirit-phantom-ward | Spirit | 57 | 82.5% [65.0, 92.3] (n = 57) | 29.1% [15.6, 47.7] (n = 55) |
| spirit-spirit-silence | Spirit | 88 | 79.5% [65.5, 88.8] (n = 88) | 23.5% [13.3, 38.1] (n = 85) |
| time-snare | universal | 819 | 44.2% [39.7, 48.8] (n = 819) | 19.2% [15.8, 23.1] (n = 819) |
| undead-deathless | Undead | 69 | 56.5% [40.9, 70.9] (n = 69) | 18.5% [9.0, 34.3] (n = 65) |
| undead-grave-chill | Undead | 82 | 61.0% [45.7, 74.3] (n = 82) | 24.4% [13.8, 39.3] (n = 82) |
| undead-raise-the-fallen | Undead | 70 | 65.7% [49.7, 78.8] (n = 70) | 18.6% [9.4, 33.3] (n = 70) |
| weakening-curse | universal | 792 | 41.8% [37.2, 46.6] (n = 792) | 19.5% [16.0, 23.7] (n = 788) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 30781 |
| Duels per set | 3: 3283 (41.0%); 4: 2653 (33.2%); 5: 2064 (25.8%) |
| Seat 1 wins the set | 50.1% [49.8, 50.3] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 30781) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 30781) |
| Tie-breaks | FINAL_SPEED: 1428 (4.6%); NONE: 29078 (94.5%); PRIORITY_MARKER: 275 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5806 | 4666 | 55.2% [53.2, 57.1] (n = 4666) |
| Celestial | 29204 | 9426 | 7256 | 47.8% [46.4, 49.3] (n = 7256) |
| Demon | 16856 | 5310 | 4075 | 47.8% [45.7, 49.9] (n = 4075) |
| Dragon | 28740 | 9346 | 7215 | 48.9% [47.3, 50.4] (n = 7215) |
| Knight | 16120 | 5202 | 3929 | 51.0% [48.8, 53.1] (n = 3929) |
| Mage | 15364 | 4908 | 3720 | 46.6% [44.4, 48.8] (n = 3720) |
| Mech | 26900 | 9114 | 6670 | 46.7% [45.1, 48.3] (n = 6670) |
| Ninja | 16412 | 5548 | 4246 | 52.9% [50.8, 55.1] (n = 4246) |
| Pirate | 15360 | 5130 | 4017 | 50.1% [47.9, 52.3] (n = 4017) |
| Samurai | 16200 | 5704 | 4386 | 50.0% [48.0, 52.1] (n = 4386) |
| Spirit | 26996 | 9414 | 7416 | 53.7% [52.2, 55.3] (n = 7416) |
| Undead | 15388 | 5092 | 3966 | 49.7% [47.6, 51.8] (n = 3966) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 1324 | 29.2% [26.1, 32.4] (n = 1324) |
| 2+1+1+1 | 3564 | 36.1% [34.2, 38.1] (n = 3564) |
| 2+2+1 | 2606 | 47.8% [45.4, 50.2] (n = 2606) |
| 3+1+1 | 1396 | 49.7% [46.2, 53.2] (n = 1396) |
| 3+2 | 5124 | 62.8% [61.2, 64.3] (n = 5124) |
| 4+1 | 1816 | 57.0% [54.0, 60.0] (n = 1816) |
| 5 | 170 | 78.8% [69.2, 86.0] (n = 170) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8270 |
| partnership qualifies | 3258 |
| two factions with two fighters, not partners | 4472 |

| Deck archetype | Set win rate |
|---|---|
| duo | 70.1% [68.2, 71.9] (n = 3208) |
| pair-duo | 54.6% [52.8, 56.4] (n = 3276) |
| quad | 45.0% [43.1, 47.0] (n = 3220) |
| random | 33.7% [31.8, 35.6] (n = 3188) |
| ready | 46.3% [44.4, 48.2] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 61562 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 21315 | 34.6% | 21135 | 59 | 121 | 50.5% [49.7, 51.2] (n = 21315) |
| tier II | 20506 | 33.3% | 20423 | 83 | 0 | 60.4% [59.6, 61.2] (n = 20506) |
| tier III | 643 | 1.0% | 639 | 4 | 0 | 68.1% [62.2, 73.5] (n = 643) |
| partnership | 11733 | 19.1% | 11673 | 46 | 14 | 63.6% [62.3, 64.8] (n = 11733) |
| pair same-faction | 10190 | 16.6% | 10167 | 19 | 4 | 60.8% [59.7, 62.0] (n = 10190) |
| pair cross-faction | 11617 | 18.9% | 11568 | 29 | 20 | 56.4% [55.3, 57.4] (n = 11617) |
| chain 1-faction | 2740 | 4.5% | 2730 | 10 | 0 | 72.2% [69.9, 74.4] (n = 2740) |
| chain 2-faction | 339 | 0.6% | 337 | 2 | 0 | 74.6% [67.3, 80.8] (n = 339) |
| chain 3-faction | 30 | 0.0% | 30 | 0 | 0 | 60.0% [35.7, 80.2] (n = 30) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21807 / 3109 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 361 (11.6%); pair same-faction: 2740 (88.1%) |
| Most selected synergies | celestial-host-i (2923), spirit-veil-i (2887), dragon-roost-i (2644), mech-assembly-i (2423), celestial-host-ii (2155), dragon-roost-ii (2105), spirit-veil-ii (2096), mech-assembly-ii (1940) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 14413 (23.4%); 1: 23406 (38.0%); 2: 15522 (25.2%); 3: 8221 (13.4%) |
| Duel win rate with 0 synergies | 35.0% [34.0, 36.0] (n = 14413) |
| Duel win rate with 1 synergies | 46.5% [45.8, 47.2] (n = 23406) |
| Duel win rate with 2 synergies | 60.7% [59.8, 61.6] (n = 15522) |
| Duel win rate with 3 synergies | 66.1% [64.7, 67.5] (n = 8221) |
| Applied effects on a fighter | mean 3.04, sd 1.49 |
| Own sources with an applied effect | mean 2.22, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 20.7% [20.2, 21.1] (n = 47149) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 68; magic card: 69; own ability: 68; own magic: 69 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 633 (2.1%); no counter: 10330 (33.6%); one side's counter bonus applied: 19818 (64.4%) |
| The sole counter bonus wins the duel | 71.0% [70.1, 71.9] (n = 19818) |
| Counter cycle | normal: 30781 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 42.0% [41.7, 42.3] (n = 61562) |
| Side with magic wins | 63.3% [62.8, 63.9] (n = 25873) |
| Own magic decided the duel | 18.5% [17.8, 19.1] (n = 25804) |
| Suppressed committed magic | armor-shatter: 68; dragon-tyrants-roar: 4; flame-blade: 66; iron-fortress: 100; knight-hold-the-line: 2; lightning-dash: 33; mage-arcane-surge: 2; mirror-curse: 48; ninja-assassins-mark: 2; samurai-perfect-parry: 2; spell-shield: 46; time-snare: 66; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 65 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2616 | 63.7% [61.2, 66.1] (n = 2616) |
| beast-feral-rage | 80 | 72.5% [57.0, 84.0] (n = 80) |
| beast-pack-call | 100 | 60.0% [46.5, 72.2] (n = 100) |
| beast-savage-bite | 68 | 47.1% [31.4, 63.3] (n = 68) |
| celestial-divine-blessing | 84 | 63.1% [48.2, 75.9] (n = 84) |
| celestial-last-light | 72 | 61.1% [44.9, 75.2] (n = 72) |
| celestial-purify | 230 | 30.9% [23.3, 39.6] (n = 230) |
| demon-blood-pact | 82 | 58.5% [43.4, 72.2] (n = 82) |
| demon-damnation | 62 | 32.3% [18.6, 49.9] (n = 62) |
| demon-hex-of-ruin | 86 | 58.1% [43.3, 71.6] (n = 86) |
| dragon-dragonfire | 255 | 39.6% [31.4, 48.4] (n = 255) |
| dragon-dragonscale | 76 | 55.3% [39.2, 70.3] (n = 76) |
| dragon-tyrants-roar | 105 | 50.5% [37.4, 63.5] (n = 105) |
| flame-blade | 4051 | 71.7% [69.8, 73.5] (n = 4051) |
| iron-fortress | 4023 | 70.4% [68.5, 72.3] (n = 4023) |
| knight-aegis | 82 | 42.7% [29.0, 57.6] (n = 82) |
| knight-hold-the-line | 89 | 62.9% [48.4, 75.5] (n = 89) |
| knight-rally-banner | 87 | 60.9% [46.5, 73.7] (n = 87) |
| lightning-dash | 2281 | 72.6% [70.1, 75.0] (n = 2281) |
| mage-arcane-surge | 122 | 45.9% [34.4, 57.9] (n = 122) |
| mage-counterspell | 60 | 46.7% [30.2, 63.9] (n = 60) |
| mage-transmutation | 70 | 27.1% [15.4, 43.3] (n = 70) |
| mech-adaptive-shift | 220 | 27.3% [19.9, 36.1] (n = 220) |
| mech-countermeasure | 101 | 37.6% [25.8, 51.1] (n = 101) |
| mech-overclock | 81 | 53.1% [38.2, 67.5] (n = 81) |
| mirror-curse | 2332 | 51.9% [49.2, 54.6] (n = 2332) |
| ninja-assassins-mark | 73 | 54.8% [38.7, 69.9] (n = 73) |
| ninja-shadow-feint | 68 | 64.7% [47.9, 78.5] (n = 68) |
| ninja-smoke-screen | 74 | 45.9% [31.0, 61.6] (n = 74) |
| pirate-broadside | 76 | 55.3% [40.1, 69.5] (n = 76) |
| pirate-plunder | 64 | 64.1% [47.1, 78.1] (n = 64) |
| pirate-victory-rum | 72 | 37.5% [23.6, 53.8] (n = 72) |
| samurai-focused-strike | 68 | 61.8% [45.0, 76.1] (n = 68) |
| samurai-perfect-parry | 74 | 56.8% [40.9, 71.3] (n = 74) |
| samurai-unwavering-blade | 71 | 49.3% [33.8, 64.9] (n = 71) |
| spell-shield | 2608 | 52.9% [50.3, 55.4] (n = 2608) |
| spirit-mind-fog | 229 | 48.0% [39.1, 57.1] (n = 229) |
| spirit-phantom-ward | 58 | 63.8% [46.6, 78.0] (n = 58) |
| spirit-spirit-silence | 70 | 45.7% [30.1, 62.2] (n = 70) |
| time-snare | 2218 | 67.1% [64.4, 69.7] (n = 2218) |
| undead-deathless | 75 | 46.7% [32.0, 62.0] (n = 75) |
| undead-grave-chill | 80 | 50.0% [35.9, 64.1] (n = 80) |
| undead-raise-the-fallen | 82 | 56.1% [40.8, 70.3] (n = 82) |
| weakening-curse | 2298 | 69.0% [66.3, 71.5] (n = 2298) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5919 (19.2%); chaotic-battlefield: 6335 (20.6%); heavy-fog: 6109 (19.8%); knights-kingdom: 6073 (19.7%); wind-festival: 6345 (20.6%) |
| Chosen by the previous loser | blood-moon: 4387; chaotic-battlefield: 4723; heavy-fog: 4417; knights-kingdom: 4537; wind-festival: 4717 |
| The chooser wins the duel | 41.4% [40.4, 42.3] (n = 22781) |
| The winner of duel 1 wins the set | 77.8% [76.5, 79.0] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.05, sd 0.51; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 41.1% [39.7, 42.5] (n = 9254) | 71.6% [70.3, 72.9] (n = 9069) | mean 6.00, sd 4.40 | 31.1% [28.4, 34.0] (n = 2216) |
| special-mechanic | 44.1% [42.1, 46.0] (n = 4723) | 65.3% [63.4, 67.2] (n = 4664) | mean 5.41, sd 4.01 | 22.2% [18.8, 26.1] (n = 1085) |
| universal-stat | 40.2% [38.7, 41.6] (n = 8804) | 71.8% [70.5, 73.1] (n = 8809) | mean 6.20, sd 4.64 | 65.2% [62.1, 68.2] (n = 2048) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 5919 | 4387 | 39.9% [37.9, 41.9] (n = 4387) | 71.8% [69.9, 73.6] (n = 4356) | – | 58 |
| heavy-fog | universal-stat | 6109 | 4417 | 40.4% [38.4, 42.5] (n = 4417) | 71.9% [70.0, 73.7] (n = 4453) | – | 53 |
| knights-kingdom | faction | 6073 | 4537 | 40.7% [38.7, 42.7] (n = 4537) | 71.5% [69.6, 73.4] (n = 4459) | 70.8% [66.0, 75.1] (n = 664) | 55 |
| wind-festival | faction | 6345 | 4717 | 41.5% [39.5, 43.4] (n = 4717) | 71.6% [69.8, 73.4] (n = 4610) | 59.8% [55.1, 64.4] (n = 829) | 55 |
| chaotic-battlefield | special-mechanic | 6335 | 4723 | 44.1% [42.1, 46.0] (n = 4723) | 65.3% [63.4, 67.2] (n = 4664) | – | 58 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.27, sd 4.67; max 58 |
| Loser's power | mean 29.32, sd 4.41 |
| Margin | mean 5.95, sd 4.43; max 28 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 32 / 36 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 61.9% [61.4, 62.3] (n = 36181) |
| strength MODERATE | 36.1% [35.2, 37.0] (n = 16425) |
| strength STRONG | 27.6% [26.1, 29.3] (n = 5639) |
| strength EXCEPTIONAL | 27.5% [25.4, 29.7] (n = 3317) |
| stat total 15 | 25.6% [22.5, 28.9] (n = 1431) |
| stat total 16 | 28.9% [26.1, 31.9] (n = 1886) |
| stat total 17 | 24.4% [21.4, 27.7] (n = 1404) |
| stat total 18 | 28.7% [26.8, 30.6] (n = 4235) |
| stat total 19 | 33.6% [32.4, 34.8] (n = 10779) |
| stat total 20 | 40.9% [39.2, 42.7] (n = 5646) |
| stat total 21 | 61.0% [60.5, 61.6] (n = 32231) |
| stat total 22 | 68.7% [66.8, 70.6] (n = 3950) |
| submitted stance ATTACK | 52.2% [51.4, 52.9] (n = 22129) |
| submitted stance DEFENSE | 50.9% [50.1, 51.7] (n = 19755) |
| submitted stance SPEED | 46.6% [45.8, 47.5] (n = 19678) |
| Own ability decisive (all fighters) | 9.5% [9.2, 9.8] (n = 61494) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| ninja_mist_runner | Ninja | WEAK | 21 | 592 | 548 | 75.7% [70.6, 80.2] (n = 548) | 62.5% [57.0, 67.7] (n = 592) | 37.2% [32.0, 42.8] (n = 548) | 12.4% [9.1, 16.7] (n = 548) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 518 | 484 | 72.7% [67.2, 77.7] (n = 484) | 66.0% [60.2, 71.4] (n = 518) | 75.2% [69.4, 80.2] (n = 484) | 10.1% [7.0, 14.4] (n = 484) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 490 | 458 | 72.7% [67.0, 77.8] (n = 458) | 62.2% [56.5, 67.6] (n = 490) | 91.3% [86.9, 94.3] (n = 458) | 13.1% [8.9, 18.8] (n = 458) | high |
| beast_cave_bear | Beast | WEAK | 21 | 614 | 567 | 72.1% [66.9, 76.8] (n = 567) | 61.9% [56.5, 67.0] (n = 614) | 73.4% [68.5, 77.7] (n = 567) | 8.3% [5.7, 12.0] (n = 567) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 790 | 730 | 70.1% [65.4, 74.5] (n = 730) | 63.8% [59.3, 68.1] (n = 790) | 4.7% [3.0, 7.2] (n = 730) | 0.5% [0.2, 2.0] (n = 730) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 714 | 678 | 69.3% [64.2, 74.0] (n = 678) | 64.3% [59.4, 68.9] (n = 714) | 30.7% [26.1, 35.7] (n = 678) | 1.8% [0.7, 4.2] (n = 678) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 666 | 620 | 68.7% [63.5, 73.5] (n = 620) | 59.5% [54.3, 64.4] (n = 666) | 2.9% [1.6, 5.4] (n = 620) | 0.3% [0.1, 1.8] (n = 620) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 706 | 654 | 68.7% [63.6, 73.3] (n = 654) | 57.8% [52.7, 62.7] (n = 706) | 31.7% [26.9, 36.8] (n = 654) | 1.8% [0.9, 3.9] (n = 654) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 680 | 644 | 68.6% [63.4, 73.5] (n = 644) | 62.4% [57.5, 67.0] (n = 680) | 3.7% [2.2, 6.3] (n = 644) | 0.3% [0.1, 1.7] (n = 644) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 560 | 459 | 68.4% [62.1, 74.1] (n = 459) | 66.4% [61.1, 71.4] (n = 560) | 32.0% [26.2, 38.5] (n = 459) | 6.5% [3.9, 10.7] (n = 459) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 562 | 469 | 68.2% [62.2, 73.7] (n = 469) | 66.4% [61.0, 71.4] (n = 562) | 80.8% [75.8, 85.0] (n = 469) | 10.7% [7.5, 14.9] (n = 469) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 520 | 481 | 67.6% [61.1, 73.4] (n = 481) | 62.9% [57.3, 68.1] (n = 520) | 44.7% [38.4, 51.1] (n = 481) | 4.6% [2.6, 8.0] (n = 481) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 594 | 541 | 67.5% [61.8, 72.7] (n = 541) | 58.8% [53.1, 64.2] (n = 594) | 81.1% [76.6, 84.9] (n = 541) | 9.4% [6.5, 13.5] (n = 541) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 566 | 492 | 67.1% [61.0, 72.6] (n = 492) | 65.2% [59.8, 70.2] (n = 566) | 40.0% [34.0, 46.4] (n = 492) | 6.9% [4.4, 10.6] (n = 492) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 496 | 464 | 67.0% [60.9, 72.6] (n = 464) | 60.3% [54.2, 66.1] (n = 496) | 31.9% [26.1, 38.4] (n = 464) | 3.9% [2.1, 7.3] (n = 458) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 596 | 509 | 67.0% [61.0, 72.5] (n = 509) | 58.7% [53.4, 63.9] (n = 596) | 70.5% [65.2, 75.4] (n = 509) | 13.2% [9.6, 17.8] (n = 509) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 662 | 624 | 66.7% [61.5, 71.4] (n = 624) | 69.2% [64.4, 73.6] (n = 662) | 35.6% [30.5, 41.0] (n = 624) | 3.0% [1.7, 5.3] (n = 624) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 552 | 456 | 66.2% [60.1, 71.9] (n = 456) | 60.0% [54.5, 65.2] (n = 552) | 72.4% [66.9, 77.3] (n = 456) | 12.3% [8.8, 16.9] (n = 456) | high |
| mech_steam_golem | Mech | WEAK | 21 | 546 | 499 | 66.1% [60.4, 71.5] (n = 499) | 63.0% [57.1, 68.5] (n = 546) | 13.6% [10.0, 18.3] (n = 499) | 2.4% [1.1, 5.1] (n = 499) | high |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 618 | 541 | 65.6% [59.8, 71.0] (n = 541) | 62.9% [57.5, 68.1] (n = 618) | 50.1% [44.5, 55.7] (n = 541) | 9.2% [6.4, 13.2] (n = 541) | high |
| beast_wild_boar | Beast | WEAK | 21 | 566 | 519 | 65.5% [59.4, 71.1] (n = 519) | 64.0% [58.1, 69.4] (n = 566) | 18.9% [14.5, 24.3] (n = 519) | 3.3% [1.7, 6.1] (n = 519) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 584 | 482 | 64.3% [58.4, 69.8] (n = 482) | 64.7% [59.2, 69.9] (n = 584) | 54.4% [48.0, 60.6] (n = 482) | 8.7% [5.7, 13.1] (n = 482) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1598 | 1298 | 64.1% [60.5, 67.6] (n = 1298) | 59.3% [56.2, 62.3] (n = 1598) | 31.0% [27.7, 34.7] (n = 1298) | 14.1% [11.6, 17.1] (n = 1292) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 1660 | 1521 | 63.9% [60.6, 67.1] (n = 1521) | 56.2% [53.2, 59.2] (n = 1660) | 28.5% [25.4, 31.9] (n = 1521) | 5.1% [3.8, 6.9] (n = 1521) | high |
| spirit_dream_walker | Spirit | WEAK | 21 | 1610 | 1480 | 63.8% [60.5, 67.0] (n = 1480) | 60.1% [57.0, 63.2] (n = 1610) | 5.3% [3.9, 7.2] (n = 1480) | 0.8% [0.4, 1.7] (n = 1480) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 576 | 491 | 63.1% [57.4, 68.5] (n = 491) | 63.0% [57.8, 67.9] (n = 576) | 15.7% [11.8, 20.5] (n = 491) | 4.7% [2.7, 8.0] (n = 491) | high |
| mage_arcane_scholar | Mage | WEAK | 21 | 498 | 442 | 63.1% [57.1, 68.8] (n = 442) | 59.8% [54.3, 65.2] (n = 498) | 46.2% [39.8, 52.7] (n = 442) | 7.9% [5.2, 12.0] (n = 442) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 462 | 62.8% [55.9, 69.2] (n = 462) | 64.7% [59.0, 69.9] (n = 538) | 30.5% [25.1, 36.6] (n = 462) | 9.3% [6.2, 13.6] (n = 462) | high |
| spirit_whispering_shade | Spirit | WEAK | 21 | 514 | 443 | 62.3% [56.1, 68.1] (n = 443) | 61.9% [56.1, 67.3] (n = 514) | 16.5% [12.4, 21.6] (n = 443) | 5.9% [3.5, 9.7] (n = 443) | high |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1562 | 1248 | 61.9% [58.0, 65.6] (n = 1248) | 59.1% [55.9, 62.2] (n = 1562) | 71.2% [67.0, 75.0] (n = 1248) | 14.5% [12.0, 17.5] (n = 1248) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 1558 | 1289 | 61.7% [57.9, 65.3] (n = 1289) | 55.6% [52.4, 58.7] (n = 1558) | 85.3% [82.4, 87.7] (n = 1289) | 15.3% [12.7, 18.3] (n = 1289) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 558 | 460 | 60.9% [54.7, 66.8] (n = 460) | 63.1% [57.6, 68.2] (n = 558) | 77.6% [72.2, 82.2] (n = 460) | 8.3% [5.4, 12.5] (n = 460) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 560 | 465 | 60.4% [54.2, 66.4] (n = 465) | 64.1% [58.3, 69.6] (n = 560) | 97.4% [94.5, 98.8] (n = 465) | 12.9% [9.3, 17.7] (n = 465) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1654 | 1330 | 60.3% [56.5, 64.0] (n = 1330) | 60.3% [57.3, 63.3] (n = 1654) | 23.5% [20.6, 26.8] (n = 1330) | 7.0% [5.3, 9.2] (n = 1330) | high |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 614 | 492 | 59.8% [53.5, 65.7] (n = 492) | 55.7% [50.2, 61.0] (n = 614) | 42.9% [36.7, 49.3] (n = 492) | 13.8% [10.1, 18.6] (n = 492) |  |
| knight_iron_charger | Knight | WEAK | 21 | 510 | 450 | 59.6% [53.3, 65.5] (n = 450) | 62.5% [56.9, 67.9] (n = 510) | 8.4% [5.4, 13.0] (n = 450) | 0.4% [0.1, 2.5] (n = 450) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 618 | 445 | 59.6% [53.0, 65.7] (n = 445) | 61.8% [56.7, 66.7] (n = 618) | 49.4% [43.2, 55.7] (n = 445) | 7.9% [5.1, 11.9] (n = 445) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1616 | 1348 | 59.4% [55.7, 63.1] (n = 1348) | 60.7% [57.6, 63.8] (n = 1616) | 22.7% [19.6, 26.1] (n = 1348) | 7.2% [5.5, 9.4] (n = 1348) | high |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 457 | 59.1% [52.6, 65.3] (n = 457) | 59.1% [53.9, 64.1] (n = 548) | 33.3% [27.5, 39.6] (n = 457) | 7.0% [4.3, 11.3] (n = 457) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 550 | 463 | 59.0% [52.6, 65.1] (n = 463) | 61.1% [55.4, 66.5] (n = 550) | 25.9% [20.6, 32.1] (n = 463) | 6.3% [3.9, 10.0] (n = 463) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 196 | 150 | 58.7% [47.4, 69.1] (n = 150) | 37.8% [28.8, 47.6] (n = 196) | 100.0% [97.5, 100.0] (n = 150) | 39.3% [29.2, 50.5] (n = 150) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 544 | 483 | 58.2% [52.1, 64.1] (n = 483) | 60.3% [54.4, 65.9] (n = 544) | 34.4% [28.9, 40.2] (n = 483) | 5.0% [2.9, 8.3] (n = 483) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 210 | 147 | 57.8% [46.3, 68.5] (n = 147) | 40.0% [31.3, 49.3] (n = 210) | 87.8% [78.3, 93.4] (n = 147) | 32.0% [22.2, 43.6] (n = 147) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 594 | 500 | 57.6% [51.4, 63.5] (n = 500) | 60.1% [54.6, 65.3] (n = 594) | 38.0% [32.1, 44.3] (n = 500) | 4.6% [2.7, 7.9] (n = 500) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 608 | 531 | 56.3% [50.2, 62.2] (n = 531) | 56.6% [51.0, 62.0] (n = 608) | 29.9% [24.4, 36.1] (n = 531) | 6.0% [3.7, 9.7] (n = 531) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1580 | 1286 | 55.9% [52.1, 59.7] (n = 1286) | 57.5% [54.3, 60.6] (n = 1580) | 17.3% [14.5, 20.4] (n = 1286) | 3.7% [2.5, 5.3] (n = 1286) |  |
| undead_restless_shade | Undead | WEAK | 21 | 542 | 444 | 55.6% [49.3, 61.8] (n = 444) | 55.7% [50.1, 61.2] (n = 542) | 75.7% [69.3, 81.1] (n = 444) | 14.9% [10.9, 20.0] (n = 444) |  |
| mage_battle_mage | Mage | WEAK | 21 | 516 | 452 | 55.3% [48.6, 61.8] (n = 452) | 56.4% [50.6, 62.0] (n = 516) | 30.1% [24.5, 36.3] (n = 452) | 2.7% [1.2, 5.6] (n = 452) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 474 | 314 | 54.5% [46.8, 61.9] (n = 314) | 57.4% [51.3, 63.2] (n = 474) | 98.7% [95.5, 99.7] (n = 314) | 13.3% [8.7, 19.8] (n = 308) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 508 | 377 | 54.1% [47.3, 60.8] (n = 377) | 61.6% [55.7, 67.2] (n = 508) | 43.0% [36.3, 50.0] (n = 377) | 9.5% [6.3, 14.2] (n = 377) |  |
| undead_bone_archer | Undead | WEAK | 21 | 452 | 376 | 54.0% [47.1, 60.7] (n = 376) | 61.7% [55.7, 67.4] (n = 452) | 55.6% [48.4, 62.5] (n = 376) | 9.3% [6.0, 14.1] (n = 376) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 580 | 505 | 53.9% [47.4, 60.2] (n = 505) | 59.0% [53.2, 64.5] (n = 580) | 16.6% [12.6, 21.7] (n = 505) | 3.6% [1.9, 6.7] (n = 505) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 586 | 514 | 53.5% [47.7, 59.2] (n = 514) | 63.0% [57.7, 68.0] (n = 586) | 10.7% [7.5, 15.1] (n = 514) | 2.7% [1.2, 6.0] (n = 514) |  |
| undead_grave_digger | Undead | WEAK | 21 | 536 | 455 | 53.4% [47.2, 59.5] (n = 455) | 58.8% [53.4, 63.9] (n = 536) | 28.6% [22.9, 35.1] (n = 455) | 6.6% [4.1, 10.4] (n = 455) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1640 | 1321 | 52.8% [49.1, 56.4] (n = 1321) | 53.8% [50.6, 57.0] (n = 1640) | 39.7% [36.0, 43.6] (n = 1321) | 8.3% [6.5, 10.6] (n = 1321) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 280 | 182 | 52.7% [43.0, 62.3] (n = 182) | 47.1% [39.3, 55.1] (n = 280) | 97.3% [91.9, 99.1] (n = 182) | 32.4% [23.9, 42.2] (n = 182) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 430 | 244 | 51.6% [43.0, 60.2] (n = 244) | 55.1% [48.6, 61.5] (n = 430) | 62.7% [53.3, 71.2] (n = 244) | 19.3% [13.2, 27.2] (n = 244) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 506 | 440 | 51.1% [44.6, 57.6] (n = 440) | 56.9% [51.1, 62.6] (n = 506) | 28.4% [23.0, 34.5] (n = 440) | 2.0% [0.9, 4.8] (n = 440) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1600 | 1302 | 50.8% [47.1, 54.6] (n = 1302) | 53.8% [50.7, 56.9] (n = 1600) | 75.8% [72.7, 78.7] (n = 1302) | 7.9% [6.1, 10.1] (n = 1302) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 512 | 325 | 50.8% [42.9, 58.6] (n = 325) | 60.0% [53.9, 65.8] (n = 512) | 37.2% [30.3, 44.7] (n = 325) | 4.9% [2.6, 9.2] (n = 325) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 394 | 265 | 49.1% [40.8, 57.4] (n = 265) | 53.0% [46.7, 59.3] (n = 394) | 27.5% [20.7, 35.7] (n = 265) | 6.4% [3.4, 11.7] (n = 265) |  |
| mech_signal_relay | Mech | WEAK | 21 | 582 | 367 | 48.5% [41.6, 55.4] (n = 367) | 56.4% [50.8, 61.8] (n = 582) | 29.4% [23.5, 36.2] (n = 367) | 2.5% [1.0, 5.7] (n = 367) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 196 | 132 | 48.5% [37.0, 60.1] (n = 132) | 32.1% [23.8, 41.8] (n = 196) | 97.0% [89.6, 99.2] (n = 132) | 25.8% [17.1, 36.8] (n = 132) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 442 | 276 | 48.2% [40.4, 56.0] (n = 276) | 51.4% [45.1, 57.6] (n = 442) | 36.6% [29.3, 44.6] (n = 276) | 14.1% [9.2, 21.2] (n = 276) |  |
| mage_star_sage | Mage | MODERATE | 20 | 402 | 266 | 48.1% [40.0, 56.4] (n = 266) | 50.5% [43.7, 57.3] (n = 402) | 41.0% [32.6, 49.9] (n = 266) | 10.2% [6.2, 16.3] (n = 266) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 400 | 250 | 47.6% [39.4, 56.0] (n = 250) | 60.8% [54.3, 66.8] (n = 400) | 58.8% [49.9, 67.1] (n = 250) | 21.6% [15.5, 29.3] (n = 250) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 292 | 184 | 46.7% [37.0, 56.7] (n = 184) | 45.9% [38.3, 53.6] (n = 292) | 53.8% [43.7, 63.6] (n = 184) | 12.5% [6.9, 21.6] (n = 184) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 264 | 155 | 46.5% [35.4, 57.8] (n = 155) | 42.4% [34.4, 50.9] (n = 264) | 34.8% [25.3, 45.8] (n = 155) | 16.1% [9.7, 25.7] (n = 155) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 306 | 183 | 46.4% [36.5, 56.6] (n = 183) | 46.4% [38.9, 54.1] (n = 306) | 84.7% [76.2, 90.5] (n = 183) | 20.8% [14.0, 29.7] (n = 183) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 406 | 251 | 46.2% [38.1, 54.6] (n = 251) | 56.7% [50.3, 62.8] (n = 406) | 33.9% [26.0, 42.7] (n = 251) | 9.2% [5.4, 15.2] (n = 251) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 252 | 154 | 46.1% [35.7, 56.8] (n = 154) | 50.4% [42.0, 58.8] (n = 252) | 100.0% [97.6, 100.0] (n = 154) | 20.1% [13.2, 29.5] (n = 154) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 230 | 166 | 44.0% [33.7, 54.8] (n = 166) | 43.0% [34.2, 52.3] (n = 230) | 38.0% [27.7, 49.4] (n = 166) | 4.8% [2.0, 11.1] (n = 166) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 286 | 199 | 42.2% [32.9, 52.2] (n = 199) | 50.7% [42.5, 58.9] (n = 286) | 44.2% [35.5, 53.3] (n = 199) | 13.1% [7.7, 21.2] (n = 199) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 264 | 214 | 42.1% [33.3, 51.3] (n = 214) | 44.7% [36.9, 52.8] (n = 264) | 99.1% [95.0, 99.8] (n = 214) | 3.7% [1.5, 9.2] (n = 214) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 270 | 167 | 41.9% [32.1, 52.4] (n = 167) | 51.9% [43.4, 60.2] (n = 270) | 46.7% [36.3, 57.4] (n = 167) | 10.8% [5.8, 19.1] (n = 167) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 188 | 136 | 41.9% [31.1, 53.5] (n = 136) | 27.1% [19.3, 36.7] (n = 188) | 100.0% [97.3, 100.0] (n = 136) | 32.4% [22.7, 43.8] (n = 136) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 398 | 249 | 41.8% [33.5, 50.5] (n = 249) | 58.0% [51.1, 64.7] (n = 398) | 27.7% [20.9, 35.8] (n = 249) | 5.2% [2.5, 10.5] (n = 249) |  |
| beast_silverback | Beast | MODERATE | 20 | 394 | 271 | 41.0% [33.0, 49.5] (n = 271) | 47.7% [40.5, 55.0] (n = 394) | 37.6% [30.2, 45.7] (n = 271) | 7.4% [4.1, 12.8] (n = 271) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 288 | 155 | 40.6% [30.5, 51.6] (n = 155) | 51.7% [43.8, 59.5] (n = 288) | 58.7% [47.8, 68.9] (n = 155) | 23.2% [15.4, 33.4] (n = 155) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 292 | 173 | 40.5% [30.9, 50.8] (n = 173) | 43.5% [36.1, 51.2] (n = 292) | 47.4% [36.9, 58.1] (n = 173) | 6.4% [2.9, 13.4] (n = 173) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 734 | 466 | 40.1% [33.9, 46.7] (n = 466) | 35.0% [30.5, 39.8] (n = 734) | 100.0% [99.2, 100.0] (n = 466) | 17.5% [13.1, 23.0] (n = 458) |  |
| beast_den_mother | Beast | MODERATE | 20 | 416 | 287 | 40.1% [32.4, 48.2] (n = 287) | 51.7% [45.3, 58.0] (n = 416) | 38.7% [30.7, 47.3] (n = 287) | 4.2% [2.0, 8.6] (n = 283) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 166 | 39.8% [30.1, 50.3] (n = 166) | 47.4% [39.2, 55.8] (n = 272) | 27.7% [19.3, 38.1] (n = 166) | 4.8% [1.9, 11.8] (n = 166) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 254 | 176 | 39.2% [30.0, 49.2] (n = 176) | 41.7% [33.4, 50.6] (n = 254) | 46.6% [36.4, 57.1] (n = 176) | 11.4% [6.3, 19.7] (n = 176) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 154 | 116 | 38.8% [27.4, 51.6] (n = 116) | 26.6% [18.4, 36.8] (n = 154) | 99.1% [95.2, 99.8] (n = 116) | 24.1% [15.1, 36.3] (n = 116) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 298 | 197 | 38.6% [29.6, 48.5] (n = 197) | 48.3% [40.6, 56.2] (n = 298) | 57.4% [47.0, 67.1] (n = 197) | 12.2% [7.1, 20.2] (n = 197) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 264 | 153 | 38.6% [28.4, 49.8] (n = 153) | 46.6% [38.7, 54.6] (n = 264) | 88.2% [79.2, 93.7] (n = 153) | 5.9% [2.5, 13.3] (n = 153) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 958 | 612 | 37.6% [32.5, 43.0] (n = 612) | 44.6% [40.5, 48.7] (n = 958) | 51.3% [45.9, 56.7] (n = 612) | 17.4% [13.5, 22.1] (n = 604) | low |
| ninja_jade_viper | Ninja | STRONG | 18 | 212 | 152 | 37.5% [27.5, 48.6] (n = 152) | 38.2% [29.3, 48.0] (n = 212) | 96.1% [89.0, 98.7] (n = 152) | 21.1% [13.4, 31.6] (n = 152) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 147 | 37.4% [27.3, 48.8] (n = 147) | 26.8% [18.9, 36.4] (n = 198) | 100.0% [97.5, 100.0] (n = 147) | 29.3% [20.1, 40.4] (n = 147) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 308 | 222 | 37.4% [29.0, 46.6] (n = 222) | 46.1% [38.7, 53.6] (n = 308) | 92.8% [86.4, 96.3] (n = 222) | 31.4% [23.6, 40.4] (n = 220) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 326 | 230 | 36.5% [28.3, 45.6] (n = 230) | 39.0% [31.8, 46.6] (n = 326) | 35.7% [27.4, 44.9] (n = 230) | 6.1% [3.0, 12.0] (n = 230) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 284 | 176 | 36.4% [26.9, 47.0] (n = 176) | 46.1% [38.4, 54.1] (n = 284) | 100.0% [97.9, 100.0] (n = 176) | 15.3% [9.3, 24.3] (n = 176) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 192 | 146 | 36.3% [26.3, 47.6] (n = 146) | 24.5% [17.0, 33.9] (n = 192) | 100.0% [97.4, 100.0] (n = 146) | 22.2% [14.2, 32.9] (n = 144) |  |
| mage_storm_caller | Mage | STRONG | 18 | 186 | 135 | 36.3% [25.9, 48.1] (n = 135) | 34.4% [26.0, 43.9] (n = 186) | 97.0% [90.0, 99.2] (n = 135) | 26.7% [17.8, 37.9] (n = 135) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 352 | 251 | 36.3% [28.4, 44.9] (n = 251) | 52.0% [45.1, 58.8] (n = 352) | 39.8% [31.0, 49.4] (n = 251) | 5.6% [2.7, 11.0] (n = 251) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 214 | 163 | 36.2% [26.8, 46.8] (n = 163) | 35.0% [26.8, 44.3] (n = 214) | 100.0% [97.7, 100.0] (n = 163) | 14.7% [8.7, 23.8] (n = 163) |  |
| demon_soul_taker | Demon | STRONG | 18 | 254 | 180 | 36.1% [27.1, 46.3] (n = 180) | 34.6% [27.2, 43.0] (n = 254) | 98.9% [94.0, 99.8] (n = 180) | 24.4% [17.0, 33.8] (n = 180) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 180 | 136 | 36.0% [26.0, 47.4] (n = 136) | 25.0% [17.3, 34.8] (n = 180) | 100.0% [97.3, 100.0] (n = 136) | 31.6% [22.1, 42.9] (n = 136) |  |
| undead_wraith | Undead | MODERATE | 19 | 294 | 178 | 36.0% [27.1, 45.9] (n = 178) | 41.2% [33.8, 48.9] (n = 294) | 54.5% [44.8, 63.9] (n = 178) | 11.8% [6.8, 19.7] (n = 178) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 360 | 223 | 35.9% [27.7, 45.0] (n = 223) | 53.9% [47.0, 60.6] (n = 360) | 90.1% [83.3, 94.3] (n = 223) | 9.4% [5.4, 15.9] (n = 223) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 208 | 145 | 35.9% [26.1, 47.0] (n = 145) | 33.2% [25.2, 42.3] (n = 208) | 48.3% [37.4, 59.3] (n = 145) | 14.5% [8.2, 24.3] (n = 145) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 280 | 190 | 35.8% [26.7, 46.0] (n = 190) | 40.4% [33.0, 48.2] (n = 280) | 83.2% [74.5, 89.3] (n = 190) | 12.1% [6.9, 20.5] (n = 190) |  |
| mech_logic_core | Mech | MODERATE | 20 | 982 | 574 | 35.2% [29.9, 40.9] (n = 574) | 42.8% [38.6, 47.0] (n = 982) | 44.1% [38.4, 49.9] (n = 574) | 8.5% [5.9, 12.3] (n = 574) | low |
| mech_signal_jammer | Mech | MODERATE | 20 | 362 | 214 | 35.0% [26.7, 44.4] (n = 214) | 48.1% [41.3, 54.9] (n = 362) | 68.2% [59.0, 76.2] (n = 214) | 9.8% [5.6, 16.7] (n = 214) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 388 | 206 | 35.0% [26.7, 44.2] (n = 206) | 48.2% [41.2, 55.2] (n = 388) | 19.4% [13.0, 27.9] (n = 206) | 1.5% [0.4, 5.4] (n = 206) | low |
| mech_sentry_turret | Mech | MODERATE | 20 | 1020 | 631 | 34.7% [29.7, 40.1] (n = 631) | 44.1% [40.1, 48.3] (n = 1020) | 32.5% [27.6, 37.8] (n = 631) | 9.0% [6.4, 12.5] (n = 631) | low |
| undead_ghoul | Undead | MODERATE | 19 | 286 | 195 | 34.4% [26.0, 43.8] (n = 195) | 40.6% [33.5, 48.0] (n = 286) | 100.0% [98.1, 100.0] (n = 195) | 12.8% [7.8, 20.4] (n = 195) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 394 | 262 | 34.4% [26.9, 42.6] (n = 262) | 56.9% [50.3, 63.2] (n = 394) | 1.5% [0.4, 5.4] (n = 262) | 0.0% [0.0, 1.4] (n = 262) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 304 | 201 | 34.3% [26.0, 43.7] (n = 201) | 43.8% [36.2, 51.6] (n = 304) | 29.4% [21.7, 38.4] (n = 201) | 10.0% [5.7, 16.8] (n = 201) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 170 | 113 | 33.6% [23.0, 46.2] (n = 113) | 33.5% [24.3, 44.2] (n = 170) | 100.0% [96.7, 100.0] (n = 113) | 22.1% [13.7, 33.6] (n = 113) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 304 | 202 | 33.2% [25.1, 42.4] (n = 202) | 42.4% [35.2, 50.1] (n = 304) | 100.0% [98.1, 100.0] (n = 202) | 8.2% [4.2, 15.3] (n = 195) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 298 | 185 | 33.0% [24.3, 42.9] (n = 185) | 45.0% [37.2, 53.0] (n = 298) | 98.9% [94.1, 99.8] (n = 185) | 12.4% [7.3, 20.4] (n = 185) | low |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 718 | 529 | 32.7% [27.4, 38.5] (n = 529) | 37.0% [32.5, 41.9] (n = 718) | 99.2% [97.3, 99.8] (n = 529) | 12.7% [9.2, 17.1] (n = 529) | low |
| undead_plague_bearer | Undead | MODERATE | 19 | 250 | 170 | 32.4% [23.9, 42.1] (n = 170) | 40.8% [32.7, 49.4] (n = 250) | 95.9% [89.7, 98.4] (n = 170) | 18.8% [12.0, 28.3] (n = 170) | low |
| beast_sabertooth | Beast | MODERATE | 19 | 294 | 214 | 31.8% [23.8, 41.0] (n = 214) | 44.9% [37.0, 53.0] (n = 294) | 31.8% [23.7, 41.1] (n = 214) | 7.0% [3.6, 13.2] (n = 214) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 280 | 186 | 31.2% [22.9, 40.9] (n = 186) | 43.2% [35.3, 51.5] (n = 280) | 23.7% [16.2, 33.2] (n = 186) | 8.1% [4.1, 15.3] (n = 186) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 228 | 158 | 31.0% [21.6, 42.3] (n = 158) | 30.7% [23.0, 39.7] (n = 228) | 100.0% [97.6, 100.0] (n = 158) | 17.3% [10.6, 27.0] (n = 156) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 260 | 171 | 31.0% [22.3, 41.2] (n = 171) | 36.5% [29.1, 44.7] (n = 260) | 42.1% [32.4, 52.5] (n = 171) | 6.4% [3.1, 13.1] (n = 171) | low |
| celestial_choir_herald | Celestial | STRONG | 18 | 218 | 155 | 31.0% [22.0, 41.6] (n = 155) | 35.3% [27.1, 44.6] (n = 218) | 84.5% [74.8, 90.9] (n = 155) | 20.6% [13.4, 30.4] (n = 155) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 188 | 147 | 30.6% [21.3, 41.8] (n = 147) | 30.9% [22.5, 40.7] (n = 188) | 100.0% [97.5, 100.0] (n = 147) | 21.1% [13.4, 31.7] (n = 147) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 165 | 30.3% [21.6, 40.7] (n = 165) | 19.6% [13.2, 28.1] (n = 204) | 98.8% [93.4, 99.8] (n = 165) | 27.9% [19.5, 38.1] (n = 165) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 139 | 30.2% [20.7, 41.8] (n = 139) | 32.4% [23.9, 42.4] (n = 188) | 100.0% [97.3, 100.0] (n = 139) | 20.9% [13.0, 31.7] (n = 139) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 194 | 136 | 30.1% [20.6, 41.8] (n = 136) | 38.1% [29.2, 48.0] (n = 194) | 41.2% [30.3, 53.0] (n = 136) | 14.7% [8.2, 25.0] (n = 136) | low |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 726 | 516 | 29.7% [24.3, 35.6] (n = 516) | 32.2% [27.8, 37.0] (n = 726) | 46.3% [40.3, 52.4] (n = 516) | 11.0% [7.8, 15.3] (n = 516) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 142 | 29.6% [20.3, 40.9] (n = 142) | 19.9% [13.3, 28.7] (n = 196) | 100.0% [97.4, 100.0] (n = 142) | 23.9% [15.6, 34.9] (n = 142) | low |
| undead_banshee | Undead | STRONG | 18 | 214 | 150 | 29.3% [20.3, 40.3] (n = 150) | 29.4% [21.8, 38.4] (n = 214) | 91.3% [83.2, 95.7] (n = 150) | 20.7% [13.2, 30.8] (n = 150) | low |
| demon_night_terror | Demon | MODERATE | 19 | 292 | 174 | 29.3% [21.0, 39.3] (n = 174) | 44.9% [37.2, 52.8] (n = 292) | 43.7% [33.4, 54.5] (n = 174) | 10.9% [6.1, 18.8] (n = 174) | low |
| spirit_wind_kami | Spirit | STRONG | 18 | 222 | 179 | 29.1% [20.6, 39.3] (n = 179) | 25.2% [18.2, 33.8] (n = 222) | 100.0% [97.9, 100.0] (n = 179) | 15.3% [9.2, 24.1] (n = 177) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 314 | 200 | 29.0% [21.3, 38.2] (n = 200) | 41.1% [34.1, 48.4] (n = 314) | 38.0% [29.0, 47.9] (n = 200) | 10.5% [5.9, 17.9] (n = 200) | low |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 696 | 470 | 28.9% [23.7, 34.8] (n = 470) | 34.3% [29.7, 39.3] (n = 696) | 66.8% [60.5, 72.5] (n = 470) | 9.4% [6.3, 13.8] (n = 470) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 164 | 111 | 28.8% [18.7, 41.6] (n = 111) | 23.2% [15.5, 33.2] (n = 164) | 100.0% [96.7, 100.0] (n = 111) | 23.4% [14.4, 35.8] (n = 111) | low |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 808 | 532 | 28.8% [23.7, 34.4] (n = 532) | 32.9% [28.6, 37.5] (n = 808) | 91.4% [87.3, 94.2] (n = 532) | 9.8% [6.8, 13.8] (n = 532) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 336 | 220 | 28.6% [21.2, 37.5] (n = 220) | 41.7% [34.9, 48.8] (n = 336) | 99.1% [95.0, 99.8] (n = 220) | 13.2% [8.3, 20.3] (n = 220) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 292 | 154 | 28.6% [19.7, 39.4] (n = 154) | 38.0% [30.7, 45.9] (n = 292) | 45.5% [34.5, 56.9] (n = 154) | 8.4% [4.1, 16.6] (n = 154) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 224 | 162 | 28.4% [19.8, 38.9] (n = 162) | 31.3% [23.7, 40.0] (n = 224) | 48.8% [38.4, 59.2] (n = 162) | 7.4% [3.4, 15.3] (n = 162) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 274 | 175 | 28.0% [19.9, 37.8] (n = 175) | 42.0% [34.1, 50.3] (n = 274) | 96.6% [90.5, 98.8] (n = 175) | 10.3% [5.7, 17.9] (n = 175) | low |
| mech_assimilator | Mech | STRONG | 18 | 202 | 143 | 28.0% [19.2, 38.9] (n = 143) | 25.2% [18.0, 34.3] (n = 202) | 92.3% [84.0, 96.5] (n = 143) | 19.6% [12.3, 29.7] (n = 143) | low |
| undead_revenant | Undead | MODERATE | 19 | 272 | 161 | 28.0% [19.4, 38.5] (n = 161) | 41.2% [33.5, 49.3] (n = 272) | 24.2% [16.4, 34.3] (n = 161) | 8.7% [4.3, 16.8] (n = 161) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 160 | 111 | 27.9% [18.0, 40.7] (n = 111) | 23.8% [16.0, 33.8] (n = 160) | 100.0% [96.7, 100.0] (n = 111) | 21.6% [13.0, 33.7] (n = 111) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 129 | 27.9% [18.7, 39.5] (n = 129) | 24.7% [16.9, 34.6] (n = 166) | 100.0% [97.1, 100.0] (n = 129) | 17.1% [10.0, 27.5] (n = 129) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 218 | 155 | 27.7% [19.2, 38.2] (n = 155) | 35.3% [27.5, 44.1] (n = 218) | 36.8% [26.8, 48.0] (n = 155) | 14.8% [8.7, 24.2] (n = 155) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 306 | 166 | 27.7% [19.4, 37.9] (n = 166) | 41.2% [33.9, 48.8] (n = 306) | 100.0% [97.7, 100.0] (n = 166) | 5.4% [2.3, 12.3] (n = 166) | low |
| undead_grave_warden | Undead | STRONG | 18 | 166 | 120 | 27.5% [17.6, 40.3] (n = 120) | 27.7% [19.2, 38.2] (n = 166) | 98.3% [91.1, 99.7] (n = 120) | 20.8% [12.2, 33.3] (n = 120) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 147 | 27.2% [18.5, 38.1] (n = 147) | 16.0% [10.4, 23.9] (n = 200) | 100.0% [97.5, 100.0] (n = 147) | 22.4% [14.6, 33.0] (n = 147) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 212 | 167 | 26.9% [18.8, 37.1] (n = 167) | 35.8% [27.9, 44.6] (n = 212) | 35.3% [26.1, 45.8] (n = 167) | 9.6% [4.9, 17.8] (n = 167) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 168 | 130 | 26.9% [17.7, 38.6] (n = 130) | 27.4% [19.0, 37.8] (n = 168) | 100.0% [97.1, 100.0] (n = 130) | 21.3% [13.0, 32.7] (n = 127) | low |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 198 | 145 | 26.9% [18.2, 37.9] (n = 145) | 25.3% [17.9, 34.3] (n = 198) | 100.0% [97.4, 100.0] (n = 145) | 20.7% [13.0, 31.2] (n = 145) | low |
| mech_power_converter | Mech | MODERATE | 19 | 254 | 160 | 26.9% [18.3, 37.7] (n = 160) | 33.1% [26.2, 40.7] (n = 254) | 41.9% [31.7, 52.8] (n = 160) | 7.5% [3.5, 15.3] (n = 160) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 166 | 127 | 26.8% [17.4, 38.7] (n = 127) | 21.7% [14.2, 31.7] (n = 166) | 98.4% [91.6, 99.7] (n = 127) | 22.0% [13.6, 33.7] (n = 127) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 290 | 198 | 26.8% [18.7, 36.8] (n = 198) | 36.9% [29.5, 44.9] (n = 290) | 35.9% [26.7, 46.2] (n = 198) | 6.1% [2.8, 12.6] (n = 198) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 278 | 170 | 25.9% [17.8, 36.1] (n = 170) | 40.6% [33.3, 48.5] (n = 278) | 44.7% [34.7, 55.1] (n = 170) | 7.1% [3.3, 14.6] (n = 170) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 151 | 25.8% [17.4, 36.5] (n = 151) | 24.0% [16.8, 33.0] (n = 192) | 98.7% [92.9, 99.8] (n = 151) | 23.2% [15.2, 33.6] (n = 151) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 320 | 226 | 25.7% [18.5, 34.4] (n = 226) | 35.6% [28.7, 43.2] (n = 320) | 33.6% [25.6, 42.7] (n = 226) | 4.9% [2.2, 10.2] (n = 226) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 276 | 203 | 25.6% [17.9, 35.3] (n = 203) | 36.6% [29.4, 44.5] (n = 276) | 26.6% [19.2, 35.7] (n = 203) | 0.0% [0.0, 1.9] (n = 203) | low |
| dragon_blood_drake | Dragon | MODERATE | 19 | 288 | 173 | 25.4% [17.6, 35.2] (n = 173) | 45.5% [38.0, 53.2] (n = 288) | 39.9% [30.6, 50.0] (n = 173) | 6.9% [3.2, 14.2] (n = 173) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 212 | 138 | 25.4% [16.6, 36.7] (n = 138) | 33.0% [25.2, 41.9] (n = 212) | 18.1% [10.9, 28.6] (n = 138) | 2.9% [0.8, 10.0] (n = 138) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 184 | 137 | 24.8% [16.3, 36.0] (n = 137) | 26.6% [18.8, 36.3] (n = 184) | 86.9% [76.9, 92.9] (n = 137) | 19.7% [12.2, 30.2] (n = 137) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 294 | 182 | 24.7% [17.2, 34.3] (n = 182) | 44.9% [37.8, 52.3] (n = 294) | 40.7% [31.5, 50.5] (n = 182) | 3.4% [1.1, 9.5] (n = 178) | low |
| mech_field_engineer | Mech | MODERATE | 19 | 244 | 146 | 24.7% [16.3, 35.4] (n = 146) | 37.7% [29.9, 46.2] (n = 244) | 53.4% [42.4, 64.1] (n = 146) | 9.6% [4.8, 18.2] (n = 146) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 268 | 183 | 24.6% [17.2, 33.8] (n = 183) | 43.3% [35.8, 51.0] (n = 268) | 44.8% [35.1, 54.9] (n = 183) | 4.4% [1.7, 10.7] (n = 183) | low |
| mage_alchemist | Mage | STRONG | 18 | 208 | 146 | 24.0% [15.7, 34.8] (n = 146) | 29.3% [21.8, 38.1] (n = 208) | 100.0% [97.4, 100.0] (n = 146) | 16.4% [9.8, 26.3] (n = 146) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 134 | 23.9% [15.4, 35.1] (n = 134) | 25.0% [17.0, 35.1] (n = 168) | 100.0% [97.2, 100.0] (n = 134) | 17.9% [10.6, 28.6] (n = 134) | low |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 204 | 150 | 23.3% [15.3, 34.0] (n = 150) | 28.4% [20.6, 37.9] (n = 204) | 100.0% [97.5, 100.0] (n = 150) | 17.3% [10.4, 27.4] (n = 150) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 133 | 23.3% [14.9, 34.6] (n = 133) | 22.2% [15.0, 31.7] (n = 180) | 100.0% [97.2, 100.0] (n = 133) | 18.8% [11.3, 29.6] (n = 133) | low |
| mech_siege_frame | Mech | STRONG | 18 | 564 | 424 | 23.1% [18.0, 29.1] (n = 424) | 20.6% [16.2, 25.8] (n = 564) | 69.3% [62.6, 75.3] (n = 424) | 15.6% [11.3, 21.1] (n = 424) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 210 | 148 | 23.0% [15.1, 33.4] (n = 148) | 23.3% [16.6, 31.8] (n = 210) | 33.8% [24.1, 45.0] (n = 148) | 5.4% [2.1, 13.1] (n = 148) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 338 | 231 | 22.5% [16.1, 30.5] (n = 231) | 42.6% [35.3, 50.2] (n = 338) | 11.3% [6.6, 18.4] (n = 231) | 1.7% [0.5, 6.1] (n = 231) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 202 | 152 | 21.1% [13.5, 31.4] (n = 152) | 16.8% [10.8, 25.2] (n = 202) | 98.7% [92.9, 99.8] (n = 152) | 24.0% [15.8, 34.7] (n = 150) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 168 | 129 | 20.9% [12.9, 32.1] (n = 129) | 26.2% [18.1, 36.2] (n = 168) | 100.0% [97.1, 100.0] (n = 129) | 10.1% [5.1, 19.1] (n = 129) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 594 | 461 | 20.4% [15.6, 26.2] (n = 461) | 20.9% [16.6, 25.9] (n = 594) | 99.6% [97.6, 99.9] (n = 461) | 12.8% [9.1, 17.8] (n = 461) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 194 | 134 | 20.1% [12.4, 31.1] (n = 134) | 27.3% [19.5, 36.8] (n = 194) | 100.0% [97.2, 100.0] (n = 134) | 11.2% [5.7, 20.7] (n = 134) | low |
| mage_chronomancer | Mage | STRONG | 17 | 186 | 134 | 18.7% [11.3, 29.1] (n = 134) | 17.2% [10.8, 26.3] (n = 186) | 99.3% [95.9, 99.9] (n = 134) | 11.9% [6.3, 21.4] (n = 134) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 192 | 144 | 18.1% [10.9, 28.5] (n = 144) | 25.0% [17.2, 34.9] (n = 192) | 67.4% [56.0, 77.0] (n = 144) | 11.1% [5.7, 20.4] (n = 144) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 142 | 17.6% [10.6, 27.9] (n = 142) | 20.9% [14.1, 29.8] (n = 196) | 100.0% [97.4, 100.0] (n = 142) | 10.6% [5.4, 19.6] (n = 142) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 186 | 143 | 17.5% [10.5, 27.8] (n = 143) | 22.6% [15.3, 31.9] (n = 186) | 100.0% [97.4, 100.0] (n = 143) | 13.5% [7.4, 23.2] (n = 141) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 662 | 504 | 16.5% [12.4, 21.6] (n = 504) | 19.0% [15.2, 23.6] (n = 662) | 100.0% [99.2, 100.0] (n = 504) | 8.5% [5.7, 12.5] (n = 504) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 182 | 148 | 16.2% [9.7, 26.0] (n = 148) | 25.8% [18.2, 35.2] (n = 182) | 100.0% [97.5, 100.0] (n = 148) | 9.6% [4.9, 18.1] (n = 146) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 149 | 9.4% [4.6, 18.1] (n = 149) | 20.3% [13.5, 29.4] (n = 192) | 100.0% [97.5, 100.0] (n = 149) | 4.1% [1.4, 11.3] (n = 147) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 180 | 139 | 7.9% [3.6, 16.5] (n = 139) | 27.8% [19.4, 38.0] (n = 180) | 29.5% [20.1, 41.1] (n = 139) | 5.0% [1.9, 12.6] (n = 139) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2616 | 63.7% [61.2, 66.1] (n = 2616) | 19.6% [17.6, 21.8] (n = 2612) |
| beast-feral-rage | Beast | 80 | 72.5% [57.0, 84.0] (n = 80) | 31.3% [19.3, 46.4] (n = 80) |
| beast-pack-call | Beast | 100 | 60.0% [46.5, 72.2] (n = 100) | 22.0% [12.9, 35.0] (n = 100) |
| beast-savage-bite | Beast | 68 | 47.1% [31.4, 63.3] (n = 68) | 14.7% [6.4, 30.1] (n = 68) |
| celestial-divine-blessing | Celestial | 84 | 63.1% [48.2, 75.9] (n = 84) | 35.7% [23.3, 50.4] (n = 84) |
| celestial-last-light | Celestial | 72 | 61.1% [44.9, 75.2] (n = 72) | 13.9% [6.4, 27.6] (n = 72) |
| celestial-purify | Celestial | 230 | 30.9% [23.3, 39.6] (n = 230) | 9.6% [5.6, 15.9] (n = 230) |
| demon-blood-pact | Demon | 82 | 58.5% [43.4, 72.2] (n = 82) | 32.9% [20.7, 48.0] (n = 82) |
| demon-damnation | Demon | 62 | 32.3% [18.6, 49.9] (n = 62) | 0.0% [0.0, 6.2] (n = 58) |
| demon-hex-of-ruin | Demon | 86 | 58.1% [43.3, 71.6] (n = 86) | 25.6% [14.9, 40.2] (n = 86) |
| dragon-dragonfire | Dragon | 255 | 39.6% [31.4, 48.4] (n = 255) | 20.8% [14.8, 28.3] (n = 255) |
| dragon-dragonscale | Dragon | 76 | 55.3% [39.2, 70.3] (n = 76) | 18.4% [9.2, 33.5] (n = 76) |
| dragon-tyrants-roar | Dragon | 105 | 50.5% [37.4, 63.5] (n = 105) | 19.0% [10.6, 31.7] (n = 105) |
| flame-blade | universal | 4051 | 71.7% [69.8, 73.5] (n = 4051) | 21.7% [20.0, 23.5] (n = 4051) |
| iron-fortress | universal | 4023 | 70.4% [68.5, 72.3] (n = 4023) | 20.4% [18.8, 22.1] (n = 4023) |
| knight-aegis | Knight | 82 | 42.7% [29.0, 57.6] (n = 82) | 8.8% [3.4, 20.8] (n = 80) |
| knight-hold-the-line | Knight | 89 | 62.9% [48.4, 75.5] (n = 89) | 21.8% [12.2, 35.9] (n = 87) |
| knight-rally-banner | Knight | 87 | 60.9% [46.5, 73.7] (n = 87) | 23.0% [12.9, 37.5] (n = 87) |
| lightning-dash | universal | 2281 | 72.6% [70.1, 75.0] (n = 2281) | 21.7% [19.5, 24.0] (n = 2281) |
| mage-arcane-surge | Mage | 122 | 45.9% [34.4, 57.9] (n = 122) | 26.2% [17.0, 38.2] (n = 122) |
| mage-counterspell | Mage | 60 | 46.7% [30.2, 63.9] (n = 60) | 13.3% [5.3, 29.7] (n = 60) |
| mage-transmutation | Mage | 70 | 27.1% [15.4, 43.3] (n = 70) | 21.4% [11.2, 37.1] (n = 70) |
| mech-adaptive-shift | Mech | 220 | 27.3% [19.9, 36.1] (n = 220) | 10.0% [5.8, 16.8] (n = 220) |
| mech-countermeasure | Mech | 101 | 37.6% [25.8, 51.1] (n = 101) | 16.8% [9.0, 29.3] (n = 101) |
| mech-overclock | Mech | 81 | 53.1% [38.2, 67.5] (n = 81) | 17.3% [8.6, 31.6] (n = 81) |
| mirror-curse | universal | 2332 | 51.9% [49.2, 54.6] (n = 2332) | 12.4% [10.6, 14.4] (n = 2328) |
| ninja-assassins-mark | Ninja | 73 | 54.8% [38.7, 69.9] (n = 73) | 16.4% [7.7, 31.6] (n = 73) |
| ninja-shadow-feint | Ninja | 68 | 64.7% [47.9, 78.5] (n = 68) | 39.7% [25.3, 56.1] (n = 68) |
| ninja-smoke-screen | Ninja | 74 | 45.9% [31.0, 61.6] (n = 74) | 12.2% [5.2, 25.8] (n = 74) |
| pirate-broadside | Pirate | 76 | 55.3% [40.1, 69.5] (n = 76) | 17.1% [8.8, 30.7] (n = 76) |
| pirate-plunder | Pirate | 64 | 64.1% [47.1, 78.1] (n = 64) | 37.5% [23.3, 54.2] (n = 64) |
| pirate-victory-rum | Pirate | 72 | 37.5% [23.6, 53.8] (n = 72) | 25.0% [14.7, 39.2] (n = 72) |
| samurai-focused-strike | Samurai | 68 | 61.8% [45.0, 76.1] (n = 68) | 13.2% [5.7, 27.8] (n = 68) |
| samurai-perfect-parry | Samurai | 74 | 56.8% [40.9, 71.3] (n = 74) | 29.7% [17.5, 45.8] (n = 74) |
| samurai-unwavering-blade | Samurai | 71 | 49.3% [33.8, 64.9] (n = 71) | 34.8% [21.4, 51.1] (n = 69) |
| spell-shield | universal | 2608 | 52.9% [50.3, 55.4] (n = 2608) | 5.3% [4.2, 6.7] (n = 2563) |
| spirit-mind-fog | Spirit | 229 | 48.0% [39.1, 57.1] (n = 229) | 37.4% [29.1, 46.6] (n = 227) |
| spirit-phantom-ward | Spirit | 58 | 63.8% [46.6, 78.0] (n = 58) | 29.3% [16.0, 47.4] (n = 58) |
| spirit-spirit-silence | Spirit | 70 | 45.7% [30.1, 62.2] (n = 70) | 17.1% [8.1, 32.8] (n = 70) |
| time-snare | universal | 2218 | 67.1% [64.4, 69.7] (n = 2218) | 19.9% [17.7, 22.3] (n = 2216) |
| undead-deathless | Undead | 75 | 46.7% [32.0, 62.0] (n = 75) | 14.7% [6.8, 28.8] (n = 75) |
| undead-grave-chill | Undead | 80 | 50.0% [35.9, 64.1] (n = 80) | 7.5% [2.8, 18.4] (n = 80) |
| undead-raise-the-fallen | Undead | 82 | 56.1% [40.8, 70.3] (n = 82) | 31.7% [20.1, 46.1] (n = 82) |
| weakening-curse | universal | 2298 | 69.0% [66.3, 71.5] (n = 2298) | 20.3% [18.0, 22.7] (n = 2296) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29870 |
| Duels per set | 3: 3752 (46.9%); 4: 2626 (32.8%); 5: 1622 (20.3%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 29870) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 29870) |
| Tie-breaks | FINAL_SPEED: 1162 (3.9%); NONE: 28470 (95.3%); PRIORITY_MARKER: 238 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5932 | 4529 | 53.7% [51.8, 55.5] (n = 4529) |
| Celestial | 29204 | 9580 | 7324 | 50.2% [48.6, 51.7] (n = 7324) |
| Demon | 16856 | 5322 | 4001 | 49.1% [46.9, 51.3] (n = 4001) |
| Dragon | 28740 | 9440 | 6968 | 47.1% [45.4, 48.7] (n = 6968) |
| Knight | 16120 | 5132 | 3827 | 55.8% [53.7, 58.0] (n = 3827) |
| Mage | 15364 | 4876 | 3625 | 46.2% [44.0, 48.4] (n = 3625) |
| Mech | 26900 | 8984 | 6580 | 47.6% [46.0, 49.3] (n = 6580) |
| Ninja | 16412 | 5608 | 4141 | 51.1% [49.0, 53.2] (n = 4141) |
| Pirate | 15360 | 5140 | 3859 | 49.1% [46.9, 51.3] (n = 3859) |
| Samurai | 16200 | 5634 | 4298 | 49.3% [47.3, 51.4] (n = 4298) |
| Spirit | 26996 | 9282 | 6841 | 53.2% [51.7, 54.8] (n = 6841) |
| Undead | 15388 | 5070 | 3747 | 48.2% [46.0, 50.4] (n = 3747) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 744 | 8.2% [5.9, 11.4] (n = 744) |
| 2+1+1+1 | 2432 | 21.5% [19.4, 23.7] (n = 2432) |
| 2+2+1 | 2052 | 35.3% [32.6, 38.0] (n = 2052) |
| 3+1+1 | 1462 | 45.6% [42.3, 48.9] (n = 1462) |
| 3+2 | 4650 | 53.5% [51.7, 55.2] (n = 4650) |
| 4+1 | 2672 | 62.2% [59.8, 64.5] (n = 2672) |
| 5 | 1988 | 94.4% [92.9, 95.6] (n = 1988) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9298 |
| partnership qualifies | 3090 |
| two factions with two fighters, not partners | 3612 |

| Deck archetype | Set win rate |
|---|---|
| duo | 62.6% [61.0, 64.2] (n = 3208) |
| pair-duo | 53.3% [52.0, 54.6] (n = 3276) |
| quad | 46.6% [45.2, 48.1] (n = 3220) |
| random | 38.4% [36.8, 40.0] (n = 3188) |
| ready | 48.9% [47.5, 50.2] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59740 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15817 | 26.5% | 15663 | 78 | 76 | 39.3% [38.2, 40.3] (n = 15817) |
| tier II | 25114 | 42.0% | 25016 | 98 | 0 | 59.1% [58.3, 59.9] (n = 25114) |
| tier III | 7049 | 11.8% | 7005 | 44 | 0 | 81.8% [80.4, 83.1] (n = 7049) |
| partnership | 11453 | 19.2% | 11383 | 56 | 14 | 57.1% [55.8, 58.4] (n = 11453) |
| pair same-faction | 13550 | 22.7% | 13492 | 48 | 10 | 57.8% [56.9, 58.6] (n = 13550) |
| pair cross-faction | 8310 | 13.9% | 8249 | 23 | 38 | 43.0% [41.6, 44.3] (n = 8310) |
| chain 1-faction | 9876 | 16.5% | 9840 | 36 | 0 | 78.8% [77.8, 79.8] (n = 9876) |
| chain 2-faction | 263 | 0.4% | 259 | 4 | 0 | 51.7% [43.5, 59.8] (n = 263) |
| chain 3-faction | 30 | 0.1% | 30 | 0 | 0 | 60.0% [35.7, 80.2] (n = 30) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21860 / 10169 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 287 (2.8%); pair same-faction: 9876 (97.1%) |
| Most selected synergies | celestial-host-ii (3314), spirit-veil-ii (2923), dragon-roost-ii (2905), mech-assembly-ii (2693), celestial-host-i (2150), beast-wild-pack-ii (1997), spirit-veil-i (1954), mech-assembly-i (1888) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 8061 (13.5%); 1: 20180 (33.8%); 2: 23215 (38.9%); 3: 8284 (13.9%) |
| Duel win rate with 0 synergies | 19.6% [18.4, 20.8] (n = 8061) |
| Duel win rate with 1 synergies | 42.9% [42.2, 43.6] (n = 20180) |
| Duel win rate with 2 synergies | 64.1% [63.5, 64.8] (n = 23215) |
| Duel win rate with 3 synergies | 57.4% [55.9, 58.8] (n = 8284) |
| Applied effects on a fighter | mean 3.33, sd 1.56 |
| Own sources with an applied effect | mean 2.40, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 23.8% [23.4, 24.3] (n = 51679) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 114; magic card: 52; own ability: 114; own magic: 52 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 662 (2.2%); no counter: 10041 (33.6%); one side's counter bonus applied: 19167 (64.2%) |
| The sole counter bonus wins the duel | 69.9% [69.0, 70.8] (n = 19167) |
| Counter cycle | normal: 29870 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.2% [32.9, 33.4] (n = 59740) |
| Side with magic wins | 60.5% [59.7, 61.2] (n = 19807) |
| Own magic decided the duel | 16.7% [16.0, 17.4] (n = 19755) |
| Suppressed committed magic | armor-shatter: 35; beast-feral-rage: 2; beast-savage-bite: 2; celestial-last-light: 4; celestial-purify: 8; demon-blood-pact: 2; demon-damnation: 4; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-dragonscale: 5; dragon-tyrants-roar: 8; flame-blade: 55; iron-fortress: 37; knight-hold-the-line: 4; knight-rally-banner: 2; lightning-dash: 16; mage-arcane-surge: 1; mage-counterspell: 2; mech-adaptive-shift: 6; mech-countermeasure: 2; mech-overclock: 4; mirror-curse: 42; ninja-assassins-mark: 4; pirate-broadside: 4; pirate-plunder: 2; pirate-victory-rum: 4; samurai-perfect-parry: 2; samurai-unwavering-blade: 6; spell-shield: 26; spirit-mind-fog: 8; spirit-spirit-silence: 4; time-snare: 34; undead-deathless: 2; undead-grave-chill: 4; undead-raise-the-fallen: 2; weakening-curse: 39 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1776 | 59.7% [56.5, 62.8] (n = 1776) |
| beast-feral-rage | 152 | 74.3% [64.0, 82.5] (n = 152) |
| beast-pack-call | 163 | 69.3% [58.9, 78.1] (n = 163) |
| beast-savage-bite | 108 | 57.4% [44.5, 69.4] (n = 108) |
| celestial-divine-blessing | 133 | 69.9% [57.9, 79.7] (n = 133) |
| celestial-last-light | 117 | 70.1% [57.5, 80.2] (n = 117) |
| celestial-purify | 300 | 42.3% [34.9, 50.1] (n = 300) |
| demon-blood-pact | 145 | 66.2% [54.5, 76.2] (n = 145) |
| demon-damnation | 105 | 45.7% [33.1, 58.9] (n = 105) |
| demon-hex-of-ruin | 155 | 71.6% [61.5, 80.0] (n = 155) |
| dragon-dragonfire | 307 | 46.9% [39.1, 54.8] (n = 307) |
| dragon-dragonscale | 145 | 74.5% [63.2, 83.2] (n = 145) |
| dragon-tyrants-roar | 176 | 69.3% [59.4, 77.7] (n = 176) |
| flame-blade | 3244 | 71.9% [69.8, 73.9] (n = 3244) |
| iron-fortress | 2042 | 62.4% [59.5, 65.3] (n = 2042) |
| knight-aegis | 128 | 57.0% [45.2, 68.1] (n = 128) |
| knight-hold-the-line | 122 | 70.5% [58.6, 80.1] (n = 122) |
| knight-rally-banner | 148 | 75.7% [64.7, 84.1] (n = 148) |
| lightning-dash | 1479 | 65.0% [61.5, 68.3] (n = 1479) |
| mage-arcane-surge | 154 | 70.1% [59.3, 79.1] (n = 154) |
| mage-counterspell | 111 | 55.9% [43.2, 67.8] (n = 111) |
| mage-transmutation | 111 | 53.2% [40.9, 65.1] (n = 111) |
| mech-adaptive-shift | 267 | 32.6% [25.3, 40.8] (n = 267) |
| mech-countermeasure | 143 | 53.1% [41.9, 64.0] (n = 143) |
| mech-overclock | 125 | 64.0% [51.4, 75.0] (n = 125) |
| mirror-curse | 1438 | 47.3% [43.7, 50.9] (n = 1438) |
| ninja-assassins-mark | 122 | 68.0% [55.8, 78.2] (n = 122) |
| ninja-shadow-feint | 124 | 72.6% [60.2, 82.2] (n = 124) |
| ninja-smoke-screen | 123 | 59.3% [47.2, 70.4] (n = 123) |
| pirate-broadside | 120 | 60.0% [47.3, 71.5] (n = 120) |
| pirate-plunder | 96 | 75.0% [61.1, 85.1] (n = 96) |
| pirate-victory-rum | 118 | 58.5% [46.8, 69.3] (n = 118) |
| samurai-focused-strike | 118 | 64.4% [51.7, 75.4] (n = 118) |
| samurai-perfect-parry | 150 | 56.0% [44.8, 66.6] (n = 150) |
| samurai-unwavering-blade | 140 | 65.0% [53.4, 75.1] (n = 140) |
| spell-shield | 1703 | 43.5% [40.4, 46.7] (n = 1703) |
| spirit-mind-fog | 278 | 50.7% [42.8, 58.6] (n = 278) |
| spirit-phantom-ward | 94 | 75.5% [61.9, 85.5] (n = 94) |
| spirit-spirit-silence | 132 | 63.6% [51.6, 74.2] (n = 132) |
| time-snare | 1411 | 62.9% [59.4, 66.2] (n = 1411) |
| undead-deathless | 129 | 56.6% [44.9, 67.6] (n = 129) |
| undead-grave-chill | 132 | 68.2% [56.2, 78.1] (n = 132) |
| undead-raise-the-fallen | 123 | 61.0% [48.7, 72.0] (n = 123) |
| weakening-curse | 1400 | 59.7% [56.2, 63.1] (n = 1400) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5732 (19.2%); chaotic-battlefield: 6137 (20.5%); heavy-fog: 5948 (19.9%); knights-kingdom: 5966 (20.0%); wind-festival: 6087 (20.4%) |
| Chosen by the previous loser | blood-moon: 4200; chaotic-battlefield: 4525; heavy-fog: 4256; knights-kingdom: 4430; wind-festival: 4459 |
| The chooser wins the duel | 37.1% [36.1, 38.0] (n = 21870) |
| The winner of duel 1 wins the set | 75.6% [74.3, 76.9] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.10, sd 0.62; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 36.4% [35.0, 37.9] (n = 8889) | 64.9% [63.5, 66.3] (n = 9128) | mean 6.82, sd 5.16 | 30.3% [27.4, 33.3] (n = 2001) |
| special-mechanic | 39.8% [37.9, 41.8] (n = 4525) | 62.5% [60.5, 64.4] (n = 4604) | mean 5.89, sd 4.43 | 28.6% [24.7, 32.8] (n = 966) |
| universal-stat | 36.3% [34.8, 37.7] (n = 8456) | 65.0% [63.6, 66.4] (n = 8846) | mean 6.91, sd 5.21 | 62.7% [59.4, 65.9] (n = 1717) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 5732 | 4200 | 36.8% [34.8, 38.9] (n = 4200) | 64.9% [62.8, 66.9] (n = 4337) | – | 59 |
| heavy-fog | universal-stat | 5948 | 4256 | 35.7% [33.7, 37.7] (n = 4256) | 65.1% [63.1, 67.0] (n = 4509) | – | 61 |
| knights-kingdom | faction | 5966 | 4430 | 35.6% [33.7, 37.5] (n = 4430) | 63.8% [61.8, 65.8] (n = 4477) | 70.4% [65.6, 74.9] (n = 653) | 68 |
| wind-festival | faction | 6087 | 4459 | 37.3% [35.4, 39.3] (n = 4459) | 65.9% [64.0, 67.8] (n = 4651) | 57.4% [52.6, 62.1] (n = 768) | 68 |
| chaotic-battlefield | special-mechanic | 6137 | 4525 | 39.8% [37.9, 41.8] (n = 4525) | 62.5% [60.5, 64.4] (n = 4604) | – | 53 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.31, sd 5.23; max 68 |
| Loser's power | mean 29.65, sd 4.71 |
| Margin | mean 6.66, sd 5.06; max 36 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 14 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.3% [58.7, 59.9] (n = 28498) |
| strength MODERATE | 45.4% [44.7, 46.2] (n = 20144) |
| strength STRONG | 36.1% [34.6, 37.6] (n = 7105) |
| strength EXCEPTIONAL | 31.4% [29.5, 33.4] (n = 3993) |
| stat total 15 | 30.5% [27.6, 33.5] (n = 1716) |
| stat total 16 | 32.1% [29.6, 34.8] (n = 2277) |
| stat total 17 | 32.3% [29.5, 35.3] (n = 1781) |
| stat total 18 | 37.3% [35.6, 39.1] (n = 5324) |
| stat total 19 | 42.9% [41.9, 43.9] (n = 13692) |
| stat total 20 | 50.7% [49.2, 52.3] (n = 6452) |
| stat total 21 | 59.0% [58.4, 59.7] (n = 25781) |
| stat total 22 | 62.1% [59.6, 64.5] (n = 2717) |
| submitted stance ATTACK | 54.1% [53.3, 54.8] (n = 22816) |
| submitted stance DEFENSE | 50.3% [49.4, 51.2] (n = 18666) |
| submitted stance SPEED | 44.6% [43.7, 45.5] (n = 18258) |
| Own ability decisive (all fighters) | 9.1% [8.8, 9.4] (n = 59626) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_shield_maiden | Knight | WEAK | 21 | 478 | 374 | 76.2% [69.6, 81.7] (n = 374) | 66.5% [60.8, 71.8] (n = 478) | 25.7% [20.0, 32.3] (n = 374) | 9.4% [5.9, 14.6] (n = 374) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 400 | 335 | 71.9% [64.8, 78.1] (n = 335) | 63.7% [57.7, 69.4] (n = 400) | 91.6% [86.5, 94.9] (n = 335) | 17.0% [12.2, 23.3] (n = 335) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 458 | 387 | 70.3% [63.4, 76.3] (n = 387) | 65.3% [59.8, 70.4] (n = 458) | 15.0% [10.8, 20.5] (n = 387) | 3.6% [1.8, 7.1] (n = 387) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 456 | 394 | 67.8% [61.2, 73.7] (n = 394) | 63.8% [58.4, 68.9] (n = 456) | 81.5% [75.6, 86.2] (n = 394) | 9.9% [6.6, 14.6] (n = 394) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1398 | 1053 | 67.3% [63.5, 70.9] (n = 1053) | 61.8% [58.8, 64.7] (n = 1398) | 33.4% [29.5, 37.6] (n = 1053) | 19.0% [15.9, 22.7] (n = 1045) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 482 | 380 | 67.1% [60.4, 73.2] (n = 380) | 63.1% [57.8, 68.0] (n = 482) | 42.1% [35.6, 48.9] (n = 380) | 8.4% [5.3, 13.2] (n = 380) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 482 | 380 | 67.1% [60.2, 73.4] (n = 380) | 54.8% [49.6, 59.9] (n = 482) | 98.2% [94.7, 99.4] (n = 380) | 17.9% [13.4, 23.6] (n = 380) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 526 | 435 | 66.2% [59.5, 72.3] (n = 435) | 68.8% [63.7, 73.6] (n = 526) | 30.3% [24.4, 37.0] (n = 435) | 4.1% [2.2, 7.7] (n = 435) | high |
| beast_cave_bear | Beast | WEAK | 21 | 534 | 424 | 65.8% [59.8, 71.4] (n = 424) | 61.8% [57.2, 66.2] (n = 534) | 70.3% [64.6, 75.4] (n = 424) | 10.1% [6.9, 14.7] (n = 424) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 416 | 261 | 64.8% [56.3, 72.4] (n = 261) | 55.0% [48.8, 61.2] (n = 416) | 63.2% [54.8, 70.9] (n = 261) | 25.3% [18.4, 33.7] (n = 261) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 498 | 400 | 64.8% [58.2, 70.8] (n = 400) | 62.2% [56.5, 67.6] (n = 498) | 14.2% [10.0, 19.8] (n = 400) | 4.0% [2.0, 7.7] (n = 400) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 508 | 410 | 64.6% [58.1, 70.6] (n = 410) | 61.8% [56.6, 66.8] (n = 508) | 34.4% [28.4, 41.0] (n = 410) | 9.0% [5.9, 13.6] (n = 410) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 542 | 435 | 64.6% [57.9, 70.7] (n = 435) | 62.0% [56.8, 66.9] (n = 542) | 5.5% [3.2, 9.2] (n = 435) | 0.5% [0.1, 2.5] (n = 435) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 506 | 397 | 64.2% [57.5, 70.4] (n = 397) | 62.5% [57.1, 67.5] (n = 506) | 44.8% [38.0, 51.9] (n = 397) | 5.3% [3.0, 9.3] (n = 397) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 462 | 313 | 64.2% [56.5, 71.2] (n = 313) | 54.5% [48.7, 60.3] (n = 462) | 98.1% [94.5, 99.3] (n = 313) | 8.1% [4.8, 13.2] (n = 309) | high |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1374 | 1085 | 63.9% [59.7, 67.8] (n = 1085) | 60.6% [57.4, 63.7] (n = 1374) | 24.5% [21.2, 28.1] (n = 1085) | 4.9% [3.4, 7.0] (n = 1085) | high |
| knight_iron_charger | Knight | WEAK | 21 | 436 | 370 | 63.5% [56.3, 70.2] (n = 370) | 64.9% [58.8, 70.6] (n = 436) | 4.3% [2.2, 8.3] (n = 370) | 0.0% [0.0, 1.0] (n = 370) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 458 | 355 | 63.1% [56.0, 69.7] (n = 355) | 57.6% [51.7, 63.3] (n = 458) | 68.2% [61.8, 74.0] (n = 355) | 8.7% [5.5, 13.7] (n = 355) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 524 | 413 | 62.7% [56.5, 68.5] (n = 413) | 61.3% [56.0, 66.3] (n = 524) | 68.8% [62.5, 74.4] (n = 413) | 7.7% [4.9, 12.1] (n = 413) | high |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 378 | 284 | 62.7% [54.7, 70.0] (n = 284) | 52.1% [45.9, 58.3] (n = 378) | 60.6% [52.6, 68.0] (n = 284) | 14.1% [9.5, 20.5] (n = 284) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 480 | 376 | 62.5% [55.5, 69.0] (n = 376) | 59.0% [53.0, 64.7] (n = 480) | 27.7% [21.7, 34.5] (n = 376) | 5.6% [3.2, 9.7] (n = 376) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 238 | 163 | 62.0% [51.7, 71.3] (n = 163) | 34.5% [26.8, 43.0] (n = 238) | 96.3% [89.7, 98.7] (n = 163) | 44.8% [34.7, 55.3] (n = 163) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 572 | 460 | 62.0% [55.5, 68.0] (n = 460) | 64.3% [59.1, 69.2] (n = 572) | 30.9% [25.4, 36.9] (n = 460) | 2.6% [1.2, 5.5] (n = 460) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 482 | 381 | 61.9% [55.2, 68.3] (n = 381) | 58.9% [53.4, 64.3] (n = 482) | 76.4% [70.5, 81.4] (n = 381) | 10.8% [7.1, 16.0] (n = 381) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 426 | 339 | 61.7% [54.3, 68.5] (n = 339) | 63.6% [57.8, 69.1] (n = 426) | 31.6% [25.0, 39.0] (n = 339) | 3.6% [1.7, 7.7] (n = 329) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 502 | 417 | 61.6% [55.3, 67.6] (n = 417) | 61.4% [56.1, 66.3] (n = 502) | 34.3% [28.1, 41.0] (n = 417) | 7.9% [5.0, 12.3] (n = 417) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 490 | 402 | 61.4% [55.1, 67.4] (n = 402) | 59.4% [53.9, 64.6] (n = 490) | 78.4% [72.7, 83.1] (n = 402) | 8.0% [5.1, 12.3] (n = 402) | high |
| undead_restless_shade | Undead | WEAK | 21 | 448 | 349 | 61.0% [53.7, 67.9] (n = 349) | 56.7% [50.9, 62.3] (n = 448) | 67.9% [60.6, 74.4] (n = 349) | 9.2% [5.8, 14.2] (n = 349) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 452 | 364 | 60.7% [53.6, 67.4] (n = 364) | 61.1% [55.1, 66.7] (n = 452) | 15.1% [10.4, 21.4] (n = 364) | 0.8% [0.2, 3.1] (n = 364) |  |
| beast_wild_boar | Beast | WEAK | 21 | 518 | 452 | 60.6% [54.2, 66.7] (n = 452) | 63.1% [57.9, 68.1] (n = 518) | 15.9% [11.9, 21.0] (n = 452) | 4.6% [2.6, 8.1] (n = 452) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 512 | 376 | 60.1% [53.2, 66.6] (n = 376) | 61.7% [56.3, 66.8] (n = 512) | 33.8% [27.3, 40.9] (n = 376) | 2.4% [1.0, 5.5] (n = 376) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 272 | 203 | 59.6% [50.1, 68.4] (n = 203) | 51.5% [44.0, 58.8] (n = 272) | 100.0% [98.1, 100.0] (n = 203) | 16.7% [10.4, 25.9] (n = 203) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 632 | 517 | 59.6% [53.7, 65.2] (n = 517) | 66.0% [61.6, 70.1] (n = 632) | 7.0% [4.6, 10.5] (n = 517) | 0.4% [0.1, 2.1] (n = 517) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1402 | 1060 | 59.1% [55.0, 62.9] (n = 1060) | 61.0% [57.9, 64.0] (n = 1402) | 23.3% [19.9, 27.1] (n = 1060) | 7.2% [5.3, 9.7] (n = 1060) | high |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 414 | 302 | 58.9% [51.1, 66.4] (n = 302) | 49.8% [43.7, 55.8] (n = 414) | 49.0% [41.6, 56.5] (n = 302) | 6.6% [3.7, 11.5] (n = 302) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1356 | 1080 | 58.9% [54.7, 62.9] (n = 1080) | 56.7% [53.5, 59.8] (n = 1356) | 22.4% [18.8, 26.5] (n = 1080) | 3.8% [2.5, 5.8] (n = 1080) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 488 | 400 | 58.8% [51.7, 65.5] (n = 400) | 60.5% [55.1, 65.5] (n = 488) | 74.3% [68.3, 79.4] (n = 400) | 12.5% [8.8, 17.5] (n = 400) |  |
| mech_steam_golem | Mech | WEAK | 21 | 472 | 394 | 58.6% [51.7, 65.2] (n = 394) | 58.7% [53.2, 63.9] (n = 472) | 10.2% [6.8, 14.9] (n = 394) | 1.0% [0.3, 3.6] (n = 394) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 524 | 430 | 58.1% [51.4, 64.6] (n = 430) | 59.9% [54.7, 64.9] (n = 524) | 51.4% [44.7, 58.1] (n = 430) | 7.0% [4.4, 10.9] (n = 430) |  |
| undead_bone_archer | Undead | WEAK | 21 | 392 | 302 | 57.9% [50.0, 65.5] (n = 302) | 60.2% [54.0, 66.1] (n = 392) | 53.3% [45.3, 61.2] (n = 302) | 4.6% [2.3, 9.0] (n = 302) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 478 | 399 | 57.9% [51.1, 64.4] (n = 399) | 61.7% [55.9, 67.2] (n = 478) | 32.3% [26.2, 39.1] (n = 399) | 6.5% [3.9, 10.7] (n = 399) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 452 | 330 | 57.9% [50.5, 64.9] (n = 330) | 61.7% [55.8, 67.3] (n = 452) | 34.5% [27.7, 42.1] (n = 330) | 5.2% [2.7, 9.5] (n = 330) |  |
| mech_signal_relay | Mech | WEAK | 21 | 512 | 365 | 57.5% [50.4, 64.4] (n = 365) | 57.2% [51.8, 62.5] (n = 512) | 53.7% [46.5, 60.7] (n = 365) | 10.1% [6.5, 15.4] (n = 365) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 452 | 374 | 57.5% [50.6, 64.1] (n = 374) | 61.9% [56.3, 67.3] (n = 452) | 37.4% [30.9, 44.5] (n = 374) | 5.1% [2.8, 9.1] (n = 374) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 294 | 222 | 56.8% [47.8, 65.3] (n = 222) | 46.6% [39.8, 53.6] (n = 294) | 91.0% [84.5, 94.9] (n = 222) | 23.0% [16.1, 31.7] (n = 222) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 560 | 470 | 56.6% [50.4, 62.6] (n = 470) | 58.9% [54.1, 63.6] (n = 560) | 29.1% [23.5, 35.6] (n = 470) | 0.9% [0.2, 3.0] (n = 470) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 520 | 406 | 56.2% [49.6, 62.5] (n = 406) | 56.5% [51.1, 61.8] (n = 520) | 34.5% [28.4, 41.2] (n = 406) | 3.7% [1.9, 7.0] (n = 406) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 454 | 358 | 56.1% [49.1, 63.0] (n = 358) | 57.7% [52.0, 63.2] (n = 454) | 35.8% [29.1, 43.1] (n = 358) | 4.2% [2.1, 8.1] (n = 358) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 390 | 278 | 56.1% [48.3, 63.6] (n = 278) | 50.8% [44.6, 56.9] (n = 390) | 29.9% [23.0, 37.8] (n = 278) | 6.5% [3.6, 11.4] (n = 278) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 376 | 257 | 56.0% [47.4, 64.4] (n = 257) | 58.0% [51.5, 64.2] (n = 376) | 50.6% [42.8, 58.3] (n = 257) | 5.1% [2.4, 10.2] (n = 257) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 438 | 363 | 55.9% [48.3, 63.3] (n = 363) | 54.3% [48.3, 60.2] (n = 438) | 28.1% [22.3, 34.7] (n = 363) | 3.6% [1.7, 7.2] (n = 363) |  |
| beast_silverback | Beast | MODERATE | 20 | 420 | 325 | 55.7% [48.4, 62.7] (n = 325) | 56.4% [50.2, 62.4] (n = 420) | 24.9% [19.1, 31.8] (n = 325) | 5.2% [2.8, 9.6] (n = 325) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 498 | 396 | 55.6% [48.8, 62.1] (n = 396) | 62.7% [57.1, 67.8] (n = 498) | 12.1% [8.1, 17.8] (n = 396) | 0.5% [0.1, 2.8] (n = 396) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1348 | 1015 | 55.5% [51.3, 59.5] (n = 1015) | 60.2% [57.0, 63.4] (n = 1348) | 6.5% [4.7, 8.9] (n = 1015) | 1.2% [0.5, 2.5] (n = 1015) |  |
| mage_star_sage | Mage | MODERATE | 20 | 376 | 281 | 55.2% [46.6, 63.4] (n = 281) | 50.3% [44.4, 56.1] (n = 376) | 41.3% [33.4, 49.6] (n = 281) | 13.2% [8.7, 19.4] (n = 281) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 550 | 443 | 55.1% [48.9, 61.1] (n = 443) | 62.2% [57.0, 67.1] (n = 550) | 32.5% [26.7, 38.9] (n = 443) | 5.9% [3.5, 9.8] (n = 443) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1376 | 1072 | 54.9% [50.8, 58.9] (n = 1072) | 58.2% [55.0, 61.4] (n = 1376) | 40.8% [36.6, 45.0] (n = 1072) | 4.9% [3.4, 7.0] (n = 1072) |  |
| mage_ley_walker | Mage | WEAK | 21 | 492 | 380 | 53.9% [46.8, 61.0] (n = 380) | 56.9% [51.4, 62.2] (n = 492) | 38.4% [31.9, 45.4] (n = 380) | 3.7% [1.9, 7.2] (n = 380) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 536 | 429 | 53.8% [47.5, 60.1] (n = 429) | 55.0% [50.0, 60.0] (n = 536) | 38.5% [32.2, 45.1] (n = 429) | 8.2% [5.3, 12.4] (n = 429) |  |
| undead_grave_digger | Undead | WEAK | 21 | 456 | 369 | 53.4% [46.2, 60.4] (n = 369) | 59.9% [54.3, 65.2] (n = 456) | 27.9% [21.9, 34.8] (n = 369) | 4.9% [2.7, 8.8] (n = 369) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 354 | 274 | 53.3% [45.3, 61.1] (n = 274) | 48.3% [42.0, 54.7] (n = 354) | 80.3% [72.3, 86.4] (n = 274) | 11.7% [7.3, 18.1] (n = 274) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1368 | 1012 | 53.2% [48.9, 57.4] (n = 1012) | 58.6% [55.2, 61.8] (n = 1368) | 65.2% [61.0, 69.2] (n = 1012) | 9.3% [7.1, 12.1] (n = 1012) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1392 | 1061 | 53.2% [49.1, 57.2] (n = 1061) | 56.4% [53.2, 59.6] (n = 1392) | 37.7% [33.6, 42.0] (n = 1061) | 4.7% [3.3, 6.8] (n = 1061) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1356 | 1008 | 53.1% [49.0, 57.1] (n = 1008) | 54.2% [50.9, 57.4] (n = 1356) | 73.3% [69.6, 76.8] (n = 1008) | 8.7% [6.6, 11.5] (n = 1008) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 494 | 400 | 53.0% [46.4, 59.5] (n = 400) | 60.9% [55.5, 66.1] (n = 494) | 11.5% [7.6, 17.0] (n = 400) | 3.3% [1.6, 6.6] (n = 400) |  |
| mage_battle_mage | Mage | WEAK | 21 | 430 | 329 | 52.6% [45.2, 59.9] (n = 329) | 54.0% [48.0, 59.8] (n = 430) | 32.8% [25.9, 40.6] (n = 329) | 2.4% [1.0, 6.1] (n = 329) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 408 | 318 | 52.5% [45.3, 59.6] (n = 318) | 56.6% [50.7, 62.4] (n = 408) | 28.3% [21.7, 36.0] (n = 318) | 3.8% [1.8, 7.7] (n = 318) |  |
| demon_soul_taker | Demon | STRONG | 18 | 310 | 203 | 51.7% [42.1, 61.2] (n = 203) | 37.1% [30.4, 44.3] (n = 310) | 98.0% [93.2, 99.5] (n = 203) | 30.0% [21.8, 39.9] (n = 203) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 304 | 194 | 51.5% [41.7, 61.3] (n = 194) | 50.7% [43.6, 57.7] (n = 304) | 92.8% [85.9, 96.5] (n = 194) | 12.4% [7.4, 20.0] (n = 194) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 346 | 243 | 50.2% [41.5, 58.9] (n = 243) | 49.7% [42.8, 56.7] (n = 346) | 99.2% [95.5, 99.9] (n = 243) | 8.2% [4.6, 14.4] (n = 243) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 332 | 238 | 50.0% [41.7, 58.3] (n = 238) | 50.6% [44.1, 57.1] (n = 332) | 29.8% [22.4, 38.5] (n = 238) | 1.7% [0.5, 5.9] (n = 238) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1398 | 1075 | 50.0% [46.0, 53.9] (n = 1075) | 55.4% [52.2, 58.5] (n = 1398) | 28.3% [24.5, 32.4] (n = 1075) | 4.7% [3.2, 6.9] (n = 1075) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 326 | 214 | 49.5% [41.0, 58.1] (n = 214) | 43.6% [36.8, 50.6] (n = 326) | 59.3% [50.5, 67.6] (n = 214) | 5.6% [2.6, 11.7] (n = 214) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 336 | 247 | 49.4% [41.1, 57.7] (n = 247) | 45.8% [39.0, 52.9] (n = 336) | 94.3% [88.9, 97.2] (n = 247) | 13.4% [8.4, 20.7] (n = 247) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 266 | 222 | 49.1% [40.1, 58.2] (n = 222) | 50.8% [43.0, 58.4] (n = 266) | 57.7% [48.0, 66.8] (n = 222) | 5.9% [2.8, 11.7] (n = 222) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 980 | 793 | 49.1% [44.5, 53.6] (n = 793) | 47.4% [43.5, 51.4] (n = 980) | 98.0% [96.1, 99.0] (n = 793) | 10.6% [8.0, 13.8] (n = 793) |  |
| mage_storm_caller | Mage | STRONG | 18 | 248 | 190 | 48.9% [39.2, 58.8] (n = 190) | 41.9% [33.9, 50.4] (n = 248) | 97.9% [92.6, 99.4] (n = 190) | 22.6% [15.3, 32.2] (n = 190) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 1046 | 779 | 48.9% [44.1, 53.7] (n = 779) | 50.2% [46.5, 53.9] (n = 1046) | 40.7% [36.0, 45.6] (n = 779) | 12.8% [9.8, 16.5] (n = 766) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 318 | 219 | 47.9% [38.8, 57.2] (n = 219) | 47.8% [40.8, 54.9] (n = 318) | 99.1% [95.0, 99.8] (n = 219) | 14.2% [8.8, 22.1] (n = 219) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 244 | 161 | 47.8% [37.9, 57.9] (n = 161) | 32.8% [25.6, 40.8] (n = 244) | 95.0% [87.9, 98.1] (n = 161) | 27.3% [19.2, 37.3] (n = 161) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 350 | 245 | 47.3% [39.4, 55.4] (n = 245) | 43.7% [37.4, 50.3] (n = 350) | 69.4% [61.2, 76.5] (n = 245) | 8.6% [4.9, 14.5] (n = 245) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 264 | 206 | 47.1% [38.3, 56.1] (n = 206) | 41.3% [33.8, 49.2] (n = 264) | 54.4% [45.3, 63.1] (n = 206) | 18.4% [12.4, 26.6] (n = 206) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 274 | 206 | 47.1% [37.7, 56.7] (n = 206) | 46.7% [39.4, 54.2] (n = 274) | 95.6% [90.0, 98.1] (n = 206) | 16.5% [10.3, 25.4] (n = 206) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 376 | 273 | 46.9% [39.7, 54.2] (n = 273) | 50.8% [44.7, 56.8] (n = 376) | 13.9% [9.2, 20.6] (n = 273) | 2.9% [1.1, 7.3] (n = 273) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 328 | 224 | 46.9% [38.5, 55.5] (n = 224) | 52.4% [45.3, 59.5] (n = 328) | 35.3% [27.1, 44.4] (n = 224) | 11.2% [6.6, 18.2] (n = 224) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 910 | 620 | 46.8% [41.5, 52.2] (n = 620) | 42.6% [38.7, 46.6] (n = 910) | 98.4% [96.3, 99.3] (n = 620) | 12.5% [9.3, 16.6] (n = 614) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 306 | 256 | 46.5% [38.3, 54.8] (n = 256) | 48.0% [40.9, 55.2] (n = 306) | 95.3% [90.2, 97.8] (n = 256) | 5.6% [2.8, 11.1] (n = 248) |  |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 217 | 46.1% [37.6, 54.8] (n = 217) | 45.5% [37.9, 53.3] (n = 290) | 37.8% [29.3, 47.1] (n = 217) | 14.3% [9.0, 21.9] (n = 217) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 1000 | 720 | 46.0% [41.3, 50.7] (n = 720) | 42.1% [38.4, 45.9] (n = 1000) | 29.7% [25.1, 34.8] (n = 720) | 11.5% [8.7, 15.1] (n = 720) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 282 | 196 | 45.9% [36.8, 55.3] (n = 196) | 50.0% [42.2, 57.8] (n = 282) | 41.3% [32.0, 51.3] (n = 196) | 6.1% [2.8, 12.7] (n = 196) |  |
| beast_den_mother | Beast | MODERATE | 20 | 430 | 315 | 45.4% [38.4, 52.6] (n = 315) | 54.2% [48.2, 60.1] (n = 430) | 55.2% [47.0, 63.2] (n = 315) | 5.5% [3.0, 9.7] (n = 311) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 294 | 221 | 45.2% [37.0, 53.8] (n = 221) | 44.9% [37.6, 52.5] (n = 294) | 42.1% [33.3, 51.4] (n = 221) | 8.1% [4.3, 14.7] (n = 221) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 304 | 222 | 45.0% [36.6, 53.8] (n = 222) | 37.8% [31.4, 44.7] (n = 304) | 55.0% [46.3, 63.4] (n = 222) | 14.4% [9.0, 22.4] (n = 222) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 300 | 201 | 44.8% [36.0, 53.8] (n = 201) | 41.3% [34.5, 48.5] (n = 300) | 39.3% [29.8, 49.7] (n = 201) | 7.0% [3.5, 13.5] (n = 201) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 994 | 712 | 44.7% [39.8, 49.6] (n = 712) | 38.9% [35.2, 42.8] (n = 994) | 88.2% [84.5, 91.1] (n = 712) | 9.4% [6.9, 12.7] (n = 712) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 296 | 236 | 44.5% [35.9, 53.5] (n = 236) | 41.2% [34.1, 48.7] (n = 296) | 56.8% [47.9, 65.2] (n = 236) | 10.6% [6.3, 17.3] (n = 236) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 318 | 230 | 44.3% [35.6, 53.5] (n = 230) | 44.3% [37.4, 51.5] (n = 318) | 51.3% [42.7, 59.8] (n = 230) | 7.8% [4.3, 13.8] (n = 230) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 228 | 174 | 44.3% [34.7, 54.3] (n = 174) | 37.3% [29.3, 46.0] (n = 228) | 98.9% [93.8, 99.8] (n = 174) | 22.7% [15.4, 32.1] (n = 172) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 324 | 238 | 44.1% [35.6, 53.0] (n = 238) | 45.1% [38.1, 52.3] (n = 324) | 46.2% [37.8, 54.9] (n = 238) | 6.7% [3.5, 12.4] (n = 238) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 270 | 204 | 44.1% [34.7, 54.0] (n = 204) | 35.2% [28.0, 43.1] (n = 270) | 99.0% [94.6, 99.8] (n = 204) | 14.2% [8.8, 22.2] (n = 204) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 368 | 253 | 43.9% [35.8, 52.3] (n = 253) | 53.3% [46.9, 59.5] (n = 368) | 45.5% [37.2, 54.0] (n = 253) | 13.0% [8.3, 20.0] (n = 253) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 260 | 178 | 43.8% [34.1, 54.0] (n = 178) | 43.1% [35.1, 51.4] (n = 260) | 53.9% [43.8, 63.8] (n = 178) | 9.0% [4.8, 16.3] (n = 178) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 316 | 206 | 43.7% [35.1, 52.7] (n = 206) | 41.5% [34.7, 48.5] (n = 316) | 29.1% [21.2, 38.6] (n = 206) | 4.9% [2.1, 10.9] (n = 206) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 312 | 235 | 43.4% [35.2, 52.0] (n = 235) | 47.4% [40.3, 54.7] (n = 312) | 94.5% [89.1, 97.3] (n = 235) | 10.6% [6.5, 17.0] (n = 235) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 368 | 301 | 43.2% [35.8, 50.9] (n = 301) | 51.1% [44.8, 57.4] (n = 368) | 2.7% [1.0, 6.6] (n = 301) | 1.3% [0.4, 4.7] (n = 301) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 284 | 197 | 43.1% [34.1, 52.6] (n = 197) | 42.6% [35.1, 50.4] (n = 284) | 98.0% [92.9, 99.4] (n = 197) | 17.3% [11.1, 25.8] (n = 197) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 304 | 195 | 43.1% [33.8, 52.9] (n = 195) | 41.1% [34.0, 48.6] (n = 304) | 29.7% [21.4, 39.7] (n = 195) | 2.6% [0.6, 10.5] (n = 193) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 428 | 279 | 43.0% [34.8, 51.6] (n = 279) | 50.5% [44.0, 56.9] (n = 428) | 34.8% [27.5, 42.8] (n = 279) | 6.1% [3.3, 11.1] (n = 279) |  |
| mech_logic_core | Mech | MODERATE | 20 | 980 | 709 | 42.6% [37.8, 47.6] (n = 709) | 44.2% [40.2, 48.2] (n = 980) | 50.1% [44.9, 55.3] (n = 709) | 6.8% [4.5, 10.0] (n = 709) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 260 | 188 | 42.6% [33.3, 52.3] (n = 188) | 40.0% [32.4, 48.1] (n = 260) | 93.6% [86.9, 97.0] (n = 188) | 21.8% [14.6, 31.3] (n = 188) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 348 | 254 | 42.1% [34.2, 50.5] (n = 254) | 46.3% [39.7, 52.9] (n = 348) | 54.7% [45.8, 63.4] (n = 254) | 1.6% [0.4, 5.6] (n = 254) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 950 | 682 | 42.1% [37.2, 47.1] (n = 682) | 40.9% [37.0, 45.0] (n = 950) | 39.3% [34.0, 44.8] (n = 682) | 6.3% [4.2, 9.5] (n = 682) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 272 | 169 | 42.0% [32.3, 52.4] (n = 169) | 41.9% [34.5, 49.7] (n = 272) | 71.6% [61.5, 79.9] (n = 169) | 18.9% [12.1, 28.4] (n = 169) |  |
| undead_banshee | Undead | STRONG | 18 | 280 | 193 | 42.0% [32.8, 51.7] (n = 193) | 36.4% [29.9, 43.6] (n = 280) | 94.8% [88.5, 97.8] (n = 193) | 18.1% [12.0, 26.4] (n = 193) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 332 | 224 | 42.0% [33.3, 51.1] (n = 224) | 42.5% [35.4, 49.8] (n = 332) | 93.3% [86.3, 96.9] (n = 224) | 33.2% [25.3, 42.1] (n = 214) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 210 | 153 | 41.8% [31.6, 52.8] (n = 153) | 27.1% [19.6, 36.3] (n = 210) | 98.7% [93.0, 99.8] (n = 153) | 32.7% [23.1, 44.0] (n = 147) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 890 | 644 | 41.3% [36.3, 46.5] (n = 644) | 40.9% [36.8, 45.1] (n = 890) | 70.8% [65.5, 75.6] (n = 644) | 6.2% [4.1, 9.3] (n = 644) |  |
| undead_ghoul | Undead | MODERATE | 19 | 330 | 244 | 41.0% [33.5, 49.0] (n = 244) | 45.5% [39.0, 52.1] (n = 330) | 97.5% [93.0, 99.2] (n = 244) | 13.1% [8.4, 19.8] (n = 244) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 278 | 194 | 40.7% [31.5, 50.6] (n = 194) | 42.4% [35.3, 49.9] (n = 278) | 85.1% [76.1, 91.0] (n = 194) | 19.1% [12.4, 28.2] (n = 194) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 292 | 200 | 40.5% [31.7, 50.0] (n = 200) | 46.6% [39.6, 53.7] (n = 292) | 51.0% [41.3, 60.6] (n = 200) | 7.0% [3.5, 13.5] (n = 200) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 284 | 233 | 40.3% [32.1, 49.2] (n = 233) | 41.2% [34.2, 48.6] (n = 284) | 39.5% [31.2, 48.4] (n = 233) | 2.6% [0.9, 7.3] (n = 233) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 368 | 315 | 40.3% [33.1, 47.9] (n = 315) | 46.2% [39.5, 53.1] (n = 368) | 98.7% [95.5, 99.6] (n = 315) | 7.9% [4.7, 13.0] (n = 315) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 236 | 162 | 39.5% [29.3, 50.7] (n = 162) | 35.6% [28.0, 44.0] (n = 236) | 97.5% [91.4, 99.3] (n = 162) | 24.7% [15.8, 36.4] (n = 162) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 310 | 231 | 39.4% [31.1, 48.4] (n = 231) | 39.0% [32.2, 46.4] (n = 310) | 100.0% [98.4, 100.0] (n = 231) | 14.8% [9.5, 22.4] (n = 229) |  |
| undead_grave_warden | Undead | STRONG | 18 | 216 | 145 | 39.3% [28.8, 50.9] (n = 145) | 32.4% [24.7, 41.1] (n = 216) | 94.5% [86.6, 97.8] (n = 145) | 16.6% [9.7, 26.8] (n = 145) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 268 | 177 | 39.0% [29.8, 49.1] (n = 177) | 48.5% [40.6, 56.5] (n = 268) | 53.7% [43.5, 63.6] (n = 177) | 8.5% [4.3, 15.9] (n = 177) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 324 | 219 | 38.8% [30.4, 48.0] (n = 219) | 44.4% [37.6, 51.5] (n = 324) | 99.1% [95.0, 99.8] (n = 219) | 7.8% [4.1, 14.2] (n = 219) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 310 | 205 | 38.5% [29.8, 48.1] (n = 205) | 46.5% [39.4, 53.6] (n = 310) | 58.5% [49.0, 67.5] (n = 205) | 11.2% [6.8, 18.0] (n = 205) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 290 | 185 | 38.4% [28.9, 48.9] (n = 185) | 43.1% [35.9, 50.6] (n = 290) | 31.9% [23.6, 41.5] (n = 185) | 2.2% [0.6, 7.6] (n = 183) |  |
| mech_power_converter | Mech | MODERATE | 19 | 318 | 225 | 38.2% [30.3, 46.8] (n = 225) | 44.0% [37.5, 50.8] (n = 318) | 60.9% [52.4, 68.8] (n = 225) | 5.3% [2.6, 10.8] (n = 225) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 360 | 262 | 38.2% [30.6, 46.4] (n = 262) | 39.7% [33.6, 46.2] (n = 360) | 47.3% [39.2, 55.6] (n = 262) | 6.9% [3.7, 12.5] (n = 262) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 346 | 270 | 37.8% [30.1, 46.1] (n = 270) | 43.6% [37.1, 50.4] (n = 346) | 33.0% [25.5, 41.4] (n = 270) | 8.9% [5.2, 14.7] (n = 270) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 260 | 165 | 37.6% [28.3, 47.9] (n = 165) | 43.5% [35.4, 51.8] (n = 260) | 100.0% [97.7, 100.0] (n = 165) | 15.2% [9.0, 24.3] (n = 165) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 350 | 246 | 37.4% [30.1, 45.3] (n = 246) | 49.1% [42.5, 55.8] (n = 350) | 40.2% [32.6, 48.4] (n = 246) | 4.1% [1.7, 9.2] (n = 246) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 254 | 169 | 37.3% [28.3, 47.2] (n = 169) | 31.5% [24.7, 39.2] (n = 254) | 98.8% [93.6, 99.8] (n = 169) | 21.9% [14.6, 31.6] (n = 169) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 320 | 215 | 36.7% [28.2, 46.2] (n = 215) | 48.4% [41.5, 55.5] (n = 320) | 67.4% [58.5, 75.3] (n = 215) | 9.3% [5.3, 15.9] (n = 215) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 272 | 181 | 36.5% [27.6, 46.4] (n = 181) | 33.1% [26.1, 40.9] (n = 272) | 98.9% [94.0, 99.8] (n = 181) | 18.8% [12.2, 27.9] (n = 181) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 340 | 258 | 36.4% [29.2, 44.4] (n = 258) | 44.7% [38.0, 51.7] (n = 340) | 19.4% [13.6, 26.8] (n = 258) | 3.5% [1.5, 8.0] (n = 258) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 268 | 194 | 36.1% [27.5, 45.6] (n = 194) | 34.7% [27.9, 42.2] (n = 268) | 99.0% [94.4, 99.8] (n = 194) | 12.0% [7.1, 19.6] (n = 192) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 262 | 185 | 35.7% [26.9, 45.5] (n = 185) | 38.2% [30.7, 46.2] (n = 262) | 34.6% [26.3, 44.0] (n = 185) | 5.4% [2.4, 11.9] (n = 185) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 238 | 171 | 35.7% [26.6, 45.9] (n = 171) | 40.8% [33.2, 48.8] (n = 238) | 97.7% [91.8, 99.4] (n = 171) | 13.8% [8.0, 22.6] (n = 167) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 312 | 228 | 35.5% [27.7, 44.2] (n = 228) | 44.2% [37.1, 51.6] (n = 312) | 100.0% [98.3, 100.0] (n = 228) | 9.5% [5.3, 16.2] (n = 222) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 328 | 229 | 35.4% [27.6, 44.0] (n = 229) | 45.1% [38.4, 52.1] (n = 328) | 55.0% [46.3, 63.5] (n = 229) | 10.0% [5.8, 16.5] (n = 221) | low |
| mech_siege_frame | Mech | STRONG | 18 | 778 | 523 | 35.2% [29.8, 41.0] (n = 523) | 32.0% [27.9, 36.4] (n = 778) | 68.1% [62.3, 73.3] (n = 523) | 13.2% [9.6, 17.8] (n = 523) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 244 | 168 | 35.1% [25.9, 45.6] (n = 168) | 29.9% [23.0, 37.9] (n = 244) | 100.0% [97.8, 100.0] (n = 168) | 29.2% [20.8, 39.2] (n = 168) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 342 | 246 | 35.0% [26.9, 44.0] (n = 246) | 41.5% [34.8, 48.6] (n = 342) | 39.0% [31.2, 47.5] (n = 246) | 4.9% [2.3, 10.2] (n = 246) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 326 | 221 | 34.8% [26.6, 44.1] (n = 221) | 41.7% [34.8, 49.0] (n = 326) | 48.9% [39.7, 58.1] (n = 221) | 12.7% [7.7, 20.1] (n = 221) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 358 | 243 | 33.3% [25.9, 41.7] (n = 243) | 42.5% [35.9, 49.3] (n = 358) | 35.4% [27.2, 44.6] (n = 243) | 3.7% [1.6, 8.5] (n = 243) | low |
| undead_revenant | Undead | MODERATE | 19 | 302 | 210 | 33.3% [24.8, 43.2] (n = 210) | 47.4% [40.1, 54.8] (n = 302) | 13.3% [8.1, 21.1] (n = 210) | 5.7% [2.6, 11.9] (n = 210) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 252 | 167 | 32.9% [24.2, 43.1] (n = 167) | 30.6% [23.6, 38.5] (n = 252) | 100.0% [97.8, 100.0] (n = 167) | 26.4% [18.1, 36.7] (n = 163) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 320 | 237 | 32.9% [25.6, 41.2] (n = 237) | 51.9% [44.8, 58.8] (n = 320) | 30.0% [22.5, 38.6] (n = 237) | 3.8% [1.6, 8.8] (n = 235) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 194 | 139 | 32.4% [23.1, 43.3] (n = 139) | 27.8% [20.8, 36.2] (n = 194) | 97.1% [90.1, 99.2] (n = 139) | 22.3% [14.2, 33.3] (n = 139) | low |
| mech_assimilator | Mech | STRONG | 18 | 262 | 186 | 32.3% [23.9, 41.9] (n = 186) | 37.8% [30.9, 45.2] (n = 262) | 89.2% [81.4, 94.0] (n = 186) | 21.5% [14.5, 30.7] (n = 186) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 256 | 181 | 32.0% [23.7, 41.8] (n = 181) | 28.9% [22.3, 36.5] (n = 256) | 92.3% [84.9, 96.2] (n = 181) | 15.5% [9.5, 24.2] (n = 181) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 796 | 582 | 31.4% [26.6, 36.7] (n = 582) | 29.8% [25.8, 34.1] (n = 796) | 98.6% [96.5, 99.5] (n = 582) | 14.8% [11.2, 19.2] (n = 582) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 246 | 182 | 31.3% [23.2, 40.7] (n = 182) | 32.9% [25.9, 40.8] (n = 246) | 98.9% [94.0, 99.8] (n = 182) | 19.2% [12.7, 28.0] (n = 182) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 282 | 203 | 31.0% [23.1, 40.3] (n = 203) | 44.7% [37.4, 52.1] (n = 282) | 97.0% [91.7, 99.0] (n = 203) | 31.3% [23.3, 40.7] (n = 201) | low |
| mage_alchemist | Mage | STRONG | 18 | 260 | 187 | 31.0% [23.0, 40.3] (n = 187) | 33.8% [27.0, 41.5] (n = 260) | 97.9% [92.6, 99.4] (n = 187) | 10.7% [5.9, 18.6] (n = 187) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 270 | 188 | 30.9% [22.2, 41.1] (n = 188) | 40.4% [32.5, 48.8] (n = 270) | 97.9% [92.6, 99.4] (n = 188) | 16.0% [9.7, 25.1] (n = 188) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 240 | 170 | 30.6% [21.9, 40.9] (n = 170) | 33.3% [25.9, 41.7] (n = 240) | 98.8% [93.6, 99.8] (n = 170) | 19.4% [12.4, 29.1] (n = 170) | low |
| undead_wraith | Undead | MODERATE | 19 | 304 | 212 | 30.2% [22.7, 38.8] (n = 212) | 44.7% [37.6, 52.1] (n = 304) | 43.4% [34.1, 53.2] (n = 212) | 9.0% [5.0, 15.5] (n = 212) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 210 | 142 | 29.6% [20.5, 40.7] (n = 142) | 26.7% [19.4, 35.5] (n = 210) | 100.0% [97.4, 100.0] (n = 142) | 12.7% [6.8, 22.3] (n = 142) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 224 | 154 | 29.2% [20.6, 39.7] (n = 154) | 29.5% [21.7, 38.7] (n = 224) | 100.0% [97.6, 100.0] (n = 154) | 7.1% [2.9, 16.4] (n = 154) | low |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 232 | 151 | 29.1% [20.5, 39.6] (n = 151) | 34.1% [26.3, 42.8] (n = 232) | 97.4% [91.0, 99.3] (n = 151) | 21.9% [14.3, 31.9] (n = 151) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 248 | 172 | 28.5% [20.4, 38.3] (n = 172) | 31.0% [24.0, 39.1] (n = 248) | 100.0% [97.8, 100.0] (n = 172) | 22.5% [15.0, 32.2] (n = 169) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 266 | 177 | 28.2% [20.2, 37.9] (n = 177) | 27.8% [21.3, 35.5] (n = 266) | 100.0% [97.9, 100.0] (n = 177) | 23.7% [16.3, 33.3] (n = 177) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 250 | 175 | 28.0% [19.7, 38.1] (n = 175) | 26.4% [19.7, 34.4] (n = 250) | 98.9% [93.8, 99.8] (n = 175) | 25.7% [17.8, 35.6] (n = 175) | low |
| mage_chronomancer | Mage | STRONG | 17 | 240 | 156 | 27.6% [19.3, 37.8] (n = 156) | 27.9% [21.0, 36.1] (n = 240) | 98.7% [93.2, 99.8] (n = 156) | 11.5% [6.5, 19.7] (n = 156) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 882 | 616 | 27.4% [22.9, 32.5] (n = 616) | 28.5% [24.8, 32.4] (n = 882) | 100.0% [99.4, 100.0] (n = 616) | 12.2% [8.9, 16.4] (n = 616) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 254 | 172 | 27.3% [19.2, 37.2] (n = 172) | 36.2% [28.7, 44.5] (n = 254) | 97.7% [91.9, 99.4] (n = 172) | 14.5% [8.7, 23.3] (n = 172) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 248 | 176 | 27.3% [18.7, 37.9] (n = 176) | 27.8% [21.1, 35.8] (n = 248) | 98.9% [93.8, 99.8] (n = 176) | 12.5% [7.1, 21.0] (n = 176) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 276 | 186 | 26.3% [18.6, 35.9] (n = 186) | 29.0% [22.4, 36.6] (n = 276) | 47.3% [37.2, 57.6] (n = 186) | 7.5% [3.4, 15.8] (n = 186) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 302 | 200 | 26.0% [18.6, 35.1] (n = 200) | 34.8% [28.4, 41.7] (n = 302) | 48.0% [38.8, 57.4] (n = 200) | 5.0% [2.1, 11.2] (n = 200) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 260 | 183 | 25.7% [18.1, 35.1] (n = 183) | 35.0% [27.9, 42.8] (n = 260) | 72.1% [62.3, 80.2] (n = 183) | 12.0% [7.0, 20.0] (n = 183) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 230 | 161 | 25.5% [17.4, 35.6] (n = 161) | 30.4% [23.5, 38.5] (n = 230) | 98.8% [93.4, 99.8] (n = 161) | 16.8% [10.1, 26.6] (n = 161) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 228 | 147 | 25.2% [17.0, 35.6] (n = 147) | 33.8% [25.9, 42.7] (n = 228) | 100.0% [97.5, 100.0] (n = 147) | 10.9% [5.8, 19.6] (n = 147) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 246 | 170 | 24.1% [16.6, 33.7] (n = 170) | 26.4% [19.7, 34.5] (n = 246) | 99.4% [96.8, 99.9] (n = 170) | 20.0% [12.9, 29.7] (n = 170) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 224 | 156 | 19.9% [12.8, 29.5] (n = 156) | 21.4% [15.1, 29.5] (n = 224) | 100.0% [97.6, 100.0] (n = 156) | 10.0% [5.2, 18.3] (n = 150) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 236 | 175 | 18.3% [11.8, 27.3] (n = 175) | 25.4% [18.8, 33.4] (n = 236) | 38.3% [29.2, 48.3] (n = 175) | 8.6% [4.3, 16.2] (n = 175) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 256 | 178 | 12.4% [7.1, 20.6] (n = 178) | 26.6% [19.8, 34.6] (n = 256) | 100.0% [97.9, 100.0] (n = 178) | 4.5% [1.8, 10.9] (n = 178) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1776 | 59.7% [56.5, 62.8] (n = 1776) | 19.8% [17.3, 22.5] (n = 1773) |
| beast-feral-rage | Beast | 152 | 74.3% [64.0, 82.5] (n = 152) | 19.7% [12.6, 29.6] (n = 152) |
| beast-pack-call | Beast | 163 | 69.3% [58.9, 78.1] (n = 163) | 14.7% [8.7, 23.8] (n = 163) |
| beast-savage-bite | Beast | 108 | 57.4% [44.5, 69.4] (n = 108) | 13.9% [7.2, 25.0] (n = 108) |
| celestial-divine-blessing | Celestial | 133 | 69.9% [57.9, 79.7] (n = 133) | 20.3% [12.4, 31.5] (n = 133) |
| celestial-last-light | Celestial | 117 | 70.1% [57.5, 80.2] (n = 117) | 17.9% [10.3, 29.3] (n = 117) |
| celestial-purify | Celestial | 300 | 42.3% [34.9, 50.1] (n = 300) | 9.0% [5.4, 14.6] (n = 300) |
| demon-blood-pact | Demon | 145 | 66.2% [54.5, 76.2] (n = 145) | 24.1% [15.7, 35.2] (n = 145) |
| demon-damnation | Demon | 105 | 45.7% [33.1, 58.9] (n = 105) | 11.8% [5.6, 23.4] (n = 93) |
| demon-hex-of-ruin | Demon | 155 | 71.6% [61.5, 80.0] (n = 155) | 18.1% [11.2, 27.9] (n = 155) |
| dragon-dragonfire | Dragon | 307 | 46.9% [39.1, 54.8] (n = 307) | 14.3% [9.6, 20.9] (n = 307) |
| dragon-dragonscale | Dragon | 145 | 74.5% [63.2, 83.2] (n = 145) | 17.2% [10.4, 27.3] (n = 145) |
| dragon-tyrants-roar | Dragon | 176 | 69.3% [59.4, 77.7] (n = 176) | 19.3% [12.5, 28.6] (n = 176) |
| flame-blade | universal | 3244 | 71.9% [69.8, 73.9] (n = 3244) | 17.6% [15.9, 19.5] (n = 3244) |
| iron-fortress | universal | 2042 | 62.4% [59.5, 65.3] (n = 2042) | 20.4% [18.0, 22.9] (n = 2042) |
| knight-aegis | Knight | 128 | 57.0% [45.2, 68.1] (n = 128) | 7.1% [3.0, 15.9] (n = 127) |
| knight-hold-the-line | Knight | 122 | 70.5% [58.6, 80.1] (n = 122) | 20.0% [11.9, 31.7] (n = 120) |
| knight-rally-banner | Knight | 148 | 75.7% [64.7, 84.1] (n = 148) | 21.6% [14.1, 31.7] (n = 148) |
| lightning-dash | universal | 1479 | 65.0% [61.5, 68.3] (n = 1479) | 22.9% [20.0, 26.0] (n = 1479) |
| mage-arcane-surge | Mage | 154 | 70.1% [59.3, 79.1] (n = 154) | 27.3% [18.8, 37.8] (n = 154) |
| mage-counterspell | Mage | 111 | 55.9% [43.2, 67.8] (n = 111) | 13.8% [7.2, 24.8] (n = 109) |
| mage-transmutation | Mage | 111 | 53.2% [40.9, 65.1] (n = 111) | 17.1% [9.5, 28.9] (n = 111) |
| mech-adaptive-shift | Mech | 267 | 32.6% [25.3, 40.8] (n = 267) | 6.0% [3.1, 11.2] (n = 267) |
| mech-countermeasure | Mech | 143 | 53.1% [41.9, 64.0] (n = 143) | 28.7% [19.6, 39.9] (n = 143) |
| mech-overclock | Mech | 125 | 64.0% [51.4, 75.0] (n = 125) | 8.0% [3.4, 17.5] (n = 125) |
| mirror-curse | universal | 1438 | 47.3% [43.7, 50.9] (n = 1438) | 12.6% [10.4, 15.2] (n = 1436) |
| ninja-assassins-mark | Ninja | 122 | 68.0% [55.8, 78.2] (n = 122) | 17.2% [10.0, 28.1] (n = 122) |
| ninja-shadow-feint | Ninja | 124 | 72.6% [60.2, 82.2] (n = 124) | 29.8% [19.7, 42.5] (n = 124) |
| ninja-smoke-screen | Ninja | 123 | 59.3% [47.2, 70.4] (n = 123) | 13.8% [7.1, 25.1] (n = 123) |
| pirate-broadside | Pirate | 120 | 60.0% [47.3, 71.5] (n = 120) | 12.5% [6.4, 23.0] (n = 120) |
| pirate-plunder | Pirate | 96 | 75.0% [61.1, 85.1] (n = 96) | 25.0% [15.1, 38.5] (n = 96) |
| pirate-victory-rum | Pirate | 118 | 58.5% [46.8, 69.3] (n = 118) | 16.9% [9.6, 28.3] (n = 118) |
| samurai-focused-strike | Samurai | 118 | 64.4% [51.7, 75.4] (n = 118) | 7.6% [3.2, 17.0] (n = 118) |
| samurai-perfect-parry | Samurai | 150 | 56.0% [44.8, 66.6] (n = 150) | 9.3% [4.6, 18.0] (n = 150) |
| samurai-unwavering-blade | Samurai | 140 | 65.0% [53.4, 75.1] (n = 140) | 9.3% [4.6, 17.9] (n = 140) |
| spell-shield | universal | 1703 | 43.5% [40.4, 46.7] (n = 1703) | 3.0% [2.1, 4.4] (n = 1679) |
| spirit-mind-fog | Spirit | 278 | 50.7% [42.8, 58.6] (n = 278) | 35.6% [28.1, 43.9] (n = 278) |
| spirit-phantom-ward | Spirit | 94 | 75.5% [61.9, 85.5] (n = 94) | 16.3% [8.8, 28.2] (n = 92) |
| spirit-spirit-silence | Spirit | 132 | 63.6% [51.6, 74.2] (n = 132) | 7.7% [3.3, 16.8] (n = 130) |
| time-snare | universal | 1411 | 62.9% [59.4, 66.2] (n = 1411) | 18.2% [15.6, 21.2] (n = 1409) |
| undead-deathless | Undead | 129 | 56.6% [44.9, 67.6] (n = 129) | 9.3% [4.5, 18.4] (n = 129) |
| undead-grave-chill | Undead | 132 | 68.2% [56.2, 78.1] (n = 132) | 10.6% [5.2, 20.3] (n = 132) |
| undead-raise-the-fallen | Undead | 123 | 61.0% [48.7, 72.0] (n = 123) | 4.1% [1.4, 11.3] (n = 123) |
| weakening-curse | universal | 1400 | 59.7% [56.2, 63.1] (n = 1400) | 20.4% [17.6, 23.5] (n = 1400) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33311 |
| Duels per set | 3: 1761 (22.0%); 4: 3167 (39.6%); 5: 3072 (38.4%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 33311) |
| Initial marker holder wins the set | 50.1% [50.0, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 33311) |
| Tie-breaks | FINAL_SPEED: 1592 (4.8%); NONE: 31382 (94.2%); PRIORITY_MARKER: 337 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 6146 | 5365 | 56.3% [54.4, 58.2] (n = 5365) |
| Celestial | 29204 | 9258 | 7689 | 47.4% [45.9, 48.9] (n = 7689) |
| Demon | 16856 | 4988 | 4161 | 49.1% [47.0, 51.2] (n = 4161) |
| Dragon | 28740 | 9118 | 7663 | 50.9% [49.4, 52.4] (n = 7663) |
| Knight | 16120 | 5118 | 4266 | 54.1% [51.9, 56.4] (n = 4266) |
| Mage | 15364 | 4664 | 3824 | 44.0% [41.8, 46.3] (n = 3824) |
| Mech | 26900 | 9114 | 7276 | 45.5% [43.8, 47.1] (n = 7276) |
| Ninja | 16412 | 5864 | 4879 | 49.9% [47.9, 51.9] (n = 4879) |
| Pirate | 15360 | 5138 | 4298 | 48.2% [46.0, 50.4] (n = 4298) |
| Samurai | 16200 | 5834 | 4786 | 49.8% [47.9, 51.7] (n = 4786) |
| Spirit | 26996 | 9700 | 8175 | 53.6% [52.1, 55.0] (n = 8175) |
| Undead | 15388 | 5058 | 4240 | 50.4% [48.3, 52.5] (n = 4240) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 768 | 13.0% [10.0, 16.7] (n = 768) |
| 2+1+1+1 | 2480 | 23.2% [21.1, 25.5] (n = 2480) |
| 2+2+1 | 2154 | 37.6% [34.9, 40.3] (n = 2154) |
| 3+1+1 | 1354 | 43.8% [40.2, 47.4] (n = 1354) |
| 3+2 | 4766 | 57.8% [56.1, 59.5] (n = 4766) |
| 4+1 | 2516 | 56.8% [54.2, 59.3] (n = 2516) |
| 5 | 1962 | 88.6% [86.6, 90.4] (n = 1962) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9080 |
| partnership qualifies | 3200 |
| two factions with two fighters, not partners | 3720 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.4% [69.3, 73.5] (n = 3208) |
| pair-duo | 55.2% [53.1, 57.3] (n = 3276) |
| quad | 44.8% [42.5, 47.0] (n = 3220) |
| random | 30.2% [28.1, 32.4] (n = 3188) |
| ready | 48.2% [45.9, 50.5] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 66622 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18655 | 28.0% | 18471 | 84 | 100 | 46.6% [45.7, 47.4] (n = 18655) |
| tier II | 25894 | 38.9% | 25820 | 74 | 0 | 54.7% [54.0, 55.4] (n = 25894) |
| tier III | 8004 | 12.0% | 7986 | 18 | 0 | 69.0% [67.8, 70.1] (n = 8004) |
| partnership | 12867 | 19.3% | 12793 | 60 | 14 | 59.6% [58.6, 60.7] (n = 12867) |
| pair same-faction | 14345 | 21.5% | 14317 | 22 | 6 | 48.5% [47.5, 49.4] (n = 14345) |
| pair cross-faction | 10111 | 15.2% | 10018 | 59 | 34 | 50.5% [49.3, 51.7] (n = 10111) |
| chain 1-faction | 11180 | 16.8% | 11168 | 12 | 0 | 80.4% [79.4, 81.3] (n = 11180) |
| chain 2-faction | 288 | 0.4% | 288 | 0 | 0 | 55.9% [48.0, 63.5] (n = 288) |
| chain 3-faction | 28 | 0.0% | 28 | 0 | 0 | 50.0% [26.8, 73.2] (n = 28) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 24456 / 11496 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 316 (2.7%); pair same-faction: 11180 (97.3%) |
| Most selected synergies | celestial-host-ii (3190), spirit-veil-ii (3059), dragon-roost-ii (2882), mech-assembly-ii (2794), spirit-veil-i (2733), celestial-host-i (2348), beast-wild-pack-ii (2314), mech-assembly-i (2148) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 9682 (14.5%); 1: 21985 (33.0%); 2: 25478 (38.2%); 3: 9477 (14.2%) |
| Duel win rate with 0 synergies | 31.6% [30.3, 32.8] (n = 9682) |
| Duel win rate with 1 synergies | 40.6% [39.9, 41.3] (n = 21985) |
| Duel win rate with 2 synergies | 61.4% [60.8, 62.0] (n = 25478) |
| Duel win rate with 3 synergies | 60.0% [58.7, 61.2] (n = 9477) |
| Applied effects on a fighter | mean 3.31, sd 1.49 |
| Own sources with an applied effect | mean 2.45, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 28.6% [28.2, 29.1] (n = 56940) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 53; magic card: 58; own ability: 53; own magic: 58 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 545 (1.6%); no counter: 11723 (35.2%); one side's counter bonus applied: 21043 (63.2%) |
| The sole counter bonus wins the duel | 75.5% [74.7, 76.4] (n = 21043) |
| Counter cycle | normal: 33311 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.8% [41.6, 41.9] (n = 66622) |
| Side with magic wins | 68.3% [67.5, 69.0] (n = 27833) |
| Own magic decided the duel | 21.6% [20.9, 22.3] (n = 27775) |
| Suppressed committed magic | armor-shatter: 44; beast-pack-call: 2; celestial-last-light: 2; demon-hex-of-ruin: 2; dragon-tyrants-roar: 8; flame-blade: 18; iron-fortress: 36; knight-rally-banner: 2; lightning-dash: 18; mage-arcane-surge: 4; mirror-curse: 39; ninja-assassins-mark: 2; pirate-victory-rum: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 18; spirit-mind-fog: 4; spirit-spirit-silence: 2; time-snare: 33; undead-deathless: 2; undead-grave-chill: 2; weakening-curse: 41 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2530 | 67.8% [65.1, 70.4] (n = 2530) |
| beast-feral-rage | 88 | 100.0% [95.8, 100.0] (n = 88) |
| beast-pack-call | 76 | 100.0% [95.2, 100.0] (n = 76) |
| beast-savage-bite | 64 | 96.9% [84.2, 99.4] (n = 64) |
| celestial-divine-blessing | 74 | 100.0% [95.1, 100.0] (n = 74) |
| celestial-last-light | 47 | 95.7% [79.4, 99.2] (n = 47) |
| celestial-purify | 80 | 93.8% [82.7, 97.9] (n = 80) |
| demon-blood-pact | 73 | 89.0% [75.0, 95.7] (n = 73) |
| demon-damnation | 50 | 94.0% [79.6, 98.4] (n = 50) |
| demon-hex-of-ruin | 80 | 92.5% [80.1, 97.4] (n = 80) |
| dragon-dragonfire | 115 | 93.0% [83.4, 97.3] (n = 115) |
| dragon-dragonscale | 92 | 93.5% [82.8, 97.7] (n = 92) |
| dragon-tyrants-roar | 100 | 90.0% [76.2, 96.2] (n = 100) |
| flame-blade | 5465 | 72.7% [71.1, 74.3] (n = 5465) |
| iron-fortress | 4696 | 66.8% [64.9, 68.6] (n = 4696) |
| knight-aegis | 68 | 91.2% [77.5, 96.9] (n = 68) |
| knight-hold-the-line | 34 | 88.2% [65.7, 96.7] (n = 34) |
| knight-rally-banner | 88 | 100.0% [95.8, 100.0] (n = 88) |
| lightning-dash | 2505 | 72.9% [70.4, 75.3] (n = 2505) |
| mage-arcane-surge | 69 | 94.2% [81.7, 98.3] (n = 69) |
| mage-counterspell | 79 | 84.8% [70.9, 92.8] (n = 79) |
| mage-transmutation | 61 | 80.3% [65.1, 89.9] (n = 61) |
| mech-adaptive-shift | 84 | 75.0% [59.6, 85.9] (n = 84) |
| mech-countermeasure | 82 | 72.0% [57.5, 83.0] (n = 82) |
| mech-overclock | 84 | 95.2% [84.2, 98.7] (n = 84) |
| mirror-curse | 2547 | 53.6% [50.8, 56.3] (n = 2547) |
| ninja-assassins-mark | 72 | 86.1% [71.7, 93.8] (n = 72) |
| ninja-shadow-feint | 82 | 75.6% [60.7, 86.2] (n = 82) |
| ninja-smoke-screen | 76 | 90.8% [78.2, 96.4] (n = 76) |
| pirate-broadside | 72 | 86.1% [71.8, 93.8] (n = 72) |
| pirate-plunder | 48 | 95.8% [79.7, 99.3] (n = 48) |
| pirate-victory-rum | 56 | 85.7% [69.3, 94.1] (n = 56) |
| samurai-focused-strike | 76 | 92.1% [79.2, 97.3] (n = 76) |
| samurai-perfect-parry | 88 | 95.5% [84.8, 98.7] (n = 88) |
| samurai-unwavering-blade | 74 | 94.6% [82.3, 98.5] (n = 74) |
| spell-shield | 2482 | 48.9% [46.2, 51.7] (n = 2482) |
| spirit-mind-fog | 81 | 97.5% [87.3, 99.6] (n = 81) |
| spirit-phantom-ward | 66 | 90.9% [76.3, 96.9] (n = 66) |
| spirit-spirit-silence | 82 | 87.8% [74.8, 94.6] (n = 82) |
| time-snare | 2469 | 67.8% [65.1, 70.3] (n = 2469) |
| undead-deathless | 80 | 90.0% [77.3, 96.0] (n = 80) |
| undead-grave-chill | 78 | 89.7% [76.3, 96.0] (n = 78) |
| undead-raise-the-fallen | 67 | 97.0% [84.8, 99.5] (n = 67) |
| weakening-curse | 2453 | 67.8% [65.1, 70.3] (n = 2453) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6367 (19.1%); chaotic-battlefield: 6940 (20.8%); heavy-fog: 6721 (20.2%); knights-kingdom: 6615 (19.9%); wind-festival: 6668 (20.0%) |
| Chosen by the previous loser | blood-moon: 4835; chaotic-battlefield: 5328; heavy-fog: 5029; knights-kingdom: 5079; wind-festival: 5040 |
| The chooser wins the duel | 44.5% [43.8, 45.3] (n = 25311) |
| The winner of duel 1 wins the set | 61.4% [59.9, 62.8] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.10, sd 0.62; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 44.1% [42.7, 45.4] (n = 10119) | 42.5% [41.0, 44.1] (n = 7494) | mean 5.74, sd 4.55 | 28.3% [25.7, 31.0] (n = 2753) |
| special-mechanic | 44.2% [42.4, 46.1] (n = 5328) | 45.0% [42.9, 47.2] (n = 4044) | mean 5.31, sd 4.03 | 22.8% [19.7, 26.2] (n = 1387) |
| universal-stat | 45.2% [43.9, 46.5] (n = 9864) | 43.5% [41.8, 45.1] (n = 7448) | mean 5.73, sd 4.66 | 64.2% [61.1, 67.1] (n = 2545) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 6367 | 4835 | 46.0% [44.1, 47.9] (n = 4835) | 42.2% [40.0, 44.5] (n = 3638) | – | 72 |
| heavy-fog | universal-stat | 6721 | 5029 | 44.4% [42.5, 46.3] (n = 5029) | 44.6% [42.4, 46.9] (n = 3810) | – | 59 |
| knights-kingdom | faction | 6615 | 5079 | 44.8% [42.9, 46.7] (n = 5079) | 41.1% [38.9, 43.4] (n = 3763) | 79.5% [74.9, 83.4] (n = 707) | 72 |
| wind-festival | faction | 6668 | 5040 | 43.4% [41.5, 45.3] (n = 5040) | 44.0% [41.7, 46.2] (n = 3731) | 61.0% [56.7, 65.0] (n = 958) | 61 |
| chaotic-battlefield | special-mechanic | 6940 | 5328 | 44.2% [42.4, 46.1] (n = 5328) | 45.0% [42.9, 47.2] (n = 4044) | – | 58 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.36, sd 5.09; max 72 |
| Loser's power | mean 31.72, sd 4.37 |
| Margin | mean 5.64, sd 4.49; max 41 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 47.8% [47.5, 48.1] (n = 46491) |
| strength MODERATE | 51.4% [50.5, 52.4] (n = 16525) |
| strength STRONG | 71.0% [68.5, 73.3] (n = 2661) |
| strength EXCEPTIONAL | 74.8% [70.7, 78.5] (n = 945) |
| stat total 15 | 75.0% [68.3, 80.7] (n = 372) |
| stat total 16 | 74.7% [69.4, 79.4] (n = 573) |
| stat total 17 | 71.2% [65.5, 76.3] (n = 514) |
| stat total 18 | 70.9% [68.2, 73.5] (n = 2147) |
| stat total 19 | 53.3% [52.0, 54.6] (n = 9737) |
| stat total 20 | 48.6% [47.0, 50.3] (n = 6788) |
| stat total 21 | 47.0% [46.6, 47.4] (n = 41263) |
| stat total 22 | 54.1% [52.3, 55.9] (n = 5228) |
| submitted stance ATTACK | 50.5% [49.8, 51.1] (n = 27401) |
| submitted stance DEFENSE | 52.4% [51.6, 53.3] (n = 19567) |
| submitted stance SPEED | 46.9% [46.0, 47.8] (n = 19654) |
| Own ability decisive (all fighters) | 10.2% [9.9, 10.5] (n = 66569) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 54 | 35 | 100.0% [90.1, 100.0] (n = 35) | 79.6% [61.9, 90.4] (n = 54) | 100.0% [90.1, 100.0] (n = 35) | 54.3% [33.0, 74.1] (n = 35) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 118 | 93 | 98.9% [94.4, 99.8] (n = 93) | 77.1% [63.9, 86.5] (n = 118) | 100.0% [96.0, 100.0] (n = 93) | 25.8% [15.8, 39.1] (n = 93) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 26 | 92.3% [66.7, 98.6] (n = 26) | 55.6% [37.3, 72.4] (n = 54) | 100.0% [87.1, 100.0] (n = 26) | 53.8% [29.1, 76.8] (n = 26) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 70 | 45 | 91.1% [74.9, 97.2] (n = 45) | 85.7% [72.1, 93.3] (n = 70) | 100.0% [92.1, 100.0] (n = 45) | 22.2% [10.2, 41.9] (n = 45) |  |
| demon_soul_taker | Demon | STRONG | 18 | 132 | 90 | 88.9% [77.6, 94.9] (n = 90) | 62.1% [48.7, 73.9] (n = 132) | 100.0% [95.9, 100.0] (n = 90) | 27.8% [16.6, 42.7] (n = 90) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 32 | 87.5% [64.0, 96.5] (n = 32) | 78.6% [60.5, 89.8] (n = 56) | 100.0% [89.3, 100.0] (n = 32) | 43.8% [23.1, 66.8] (n = 32) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 210 | 135 | 86.7% [76.5, 92.8] (n = 135) | 73.8% [64.9, 81.1] (n = 210) | 100.0% [97.2, 100.0] (n = 135) | 28.1% [18.9, 39.6] (n = 135) | high |
| undead_gravebound_champion | Undead | STRONG | 18 | 130 | 88 | 86.4% [73.9, 93.4] (n = 88) | 67.7% [55.1, 78.1] (n = 130) | 81.8% [68.6, 90.3] (n = 88) | 29.5% [18.4, 43.8] (n = 88) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 50 | 86.0% [68.6, 94.5] (n = 50) | 75.8% [59.0, 87.2] (n = 66) | 96.0% [80.5, 99.3] (n = 50) | 38.0% [22.1, 57.0] (n = 50) |  |
| mage_storm_caller | Mage | STRONG | 18 | 114 | 85 | 85.9% [70.6, 93.9] (n = 85) | 73.7% [61.8, 82.9] (n = 114) | 100.0% [95.7, 100.0] (n = 85) | 40.0% [26.6, 55.1] (n = 85) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 26 | 84.6% [57.8, 95.7] (n = 26) | 82.6% [62.9, 93.0] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 61.5% [35.5, 82.3] (n = 26) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 100 | 70 | 82.9% [67.8, 91.7] (n = 70) | 84.0% [72.5, 91.3] (n = 100) | 100.0% [94.8, 100.0] (n = 70) | 25.7% [14.1, 42.2] (n = 70) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 90 | 54 | 81.5% [63.3, 91.8] (n = 54) | 68.9% [53.8, 80.8] (n = 90) | 100.0% [93.4, 100.0] (n = 54) | 55.6% [37.3, 72.4] (n = 54) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 132 | 84 | 81.0% [65.4, 90.5] (n = 84) | 66.7% [53.9, 77.4] (n = 132) | 100.0% [95.6, 100.0] (n = 84) | 26.2% [16.2, 39.5] (n = 84) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 70 | 41 | 80.5% [59.2, 92.1] (n = 41) | 77.1% [61.0, 87.9] (n = 70) | 100.0% [91.4, 100.0] (n = 41) | 35.9% [18.7, 57.7] (n = 39) |  |
| mage_chronomancer | Mage | STRONG | 17 | 70 | 46 | 80.4% [61.3, 91.4] (n = 46) | 54.3% [39.1, 68.7] (n = 70) | 100.0% [92.3, 100.0] (n = 46) | 30.4% [15.9, 50.4] (n = 46) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 76 | 50 | 80.0% [60.9, 91.1] (n = 50) | 72.4% [57.3, 83.6] (n = 76) | 100.0% [92.9, 100.0] (n = 50) | 43.2% [25.4, 62.9] (n = 44) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 46 | 24 | 79.2% [52.8, 92.8] (n = 24) | 91.3% [73.1, 97.6] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 62.5% [36.5, 82.9] (n = 24) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 292 | 216 | 78.7% [70.3, 85.3] (n = 216) | 63.4% [55.5, 70.6] (n = 292) | 100.0% [98.3, 100.0] (n = 216) | 21.8% [15.1, 30.3] (n = 216) | high |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 46 | 78.3% [58.1, 90.3] (n = 46) | 66.7% [48.8, 80.8] (n = 60) | 100.0% [92.3, 100.0] (n = 46) | 26.1% [12.5, 46.5] (n = 46) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 46 | 78.3% [58.2, 90.3] (n = 46) | 54.7% [38.1, 70.3] (n = 64) | 100.0% [92.3, 100.0] (n = 46) | 47.8% [29.4, 66.8] (n = 46) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 92 | 64 | 78.1% [63.1, 88.2] (n = 64) | 64.1% [50.2, 76.0] (n = 92) | 96.9% [84.8, 99.4] (n = 64) | 28.1% [15.7, 45.2] (n = 64) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 78 | 45 | 77.8% [57.4, 90.1] (n = 45) | 79.5% [64.5, 89.2] (n = 78) | 100.0% [92.1, 100.0] (n = 45) | 33.3% [17.7, 53.7] (n = 45) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 72 | 50 | 76.0% [56.6, 88.5] (n = 50) | 59.7% [42.9, 74.5] (n = 72) | 100.0% [92.9, 100.0] (n = 50) | 16.0% [6.4, 34.7] (n = 50) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 72 | 50 | 76.0% [54.9, 89.2] (n = 50) | 73.6% [58.8, 84.5] (n = 72) | 92.0% [74.9, 97.8] (n = 50) | 36.0% [19.7, 56.3] (n = 50) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 140 | 85 | 75.3% [61.1, 85.5] (n = 85) | 59.3% [48.1, 69.6] (n = 140) | 100.0% [95.7, 100.0] (n = 85) | 31.8% [20.3, 45.9] (n = 85) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 100 | 72 | 75.0% [59.9, 85.8] (n = 72) | 72.0% [57.6, 82.9] (n = 100) | 61.1% [45.0, 75.1] (n = 72) | 19.4% [9.9, 34.7] (n = 72) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 138 | 80 | 73.8% [59.2, 84.5] (n = 80) | 63.8% [51.9, 74.2] (n = 138) | 75.0% [58.6, 86.4] (n = 80) | 10.0% [4.2, 21.9] (n = 80) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 44 | 30 | 73.3% [48.0, 89.1] (n = 30) | 77.3% [56.6, 89.9] (n = 44) | 100.0% [88.6, 100.0] (n = 30) | 60.0% [35.7, 80.2] (n = 30) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 74 | 48 | 72.9% [53.5, 86.3] (n = 48) | 79.7% [64.5, 89.5] (n = 74) | 95.8% [79.8, 99.3] (n = 48) | 52.1% [33.6, 70.0] (n = 48) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 60 | 29 | 72.4% [46.8, 88.7] (n = 29) | 66.7% [49.1, 80.5] (n = 60) | 93.1% [69.4, 98.8] (n = 29) | 62.1% [37.5, 81.7] (n = 29) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 62 | 42 | 71.4% [51.3, 85.6] (n = 42) | 64.5% [47.2, 78.7] (n = 62) | 100.0% [91.6, 100.0] (n = 42) | 42.9% [25.2, 62.5] (n = 42) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 60 | 45 | 71.1% [51.1, 85.3] (n = 45) | 68.3% [50.5, 82.0] (n = 60) | 86.7% [67.3, 95.4] (n = 45) | 40.0% [23.1, 59.6] (n = 45) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 100 | 77 | 70.1% [55.6, 81.5] (n = 77) | 68.0% [54.0, 79.3] (n = 100) | 100.0% [95.2, 100.0] (n = 77) | 18.2% [9.4, 32.3] (n = 77) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 240 | 157 | 70.1% [58.0, 79.8] (n = 157) | 65.8% [56.1, 74.4] (n = 240) | 53.5% [42.8, 63.9] (n = 157) | 16.6% [10.4, 25.4] (n = 157) | high |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 112 | 73 | 69.9% [53.9, 82.1] (n = 73) | 60.7% [48.7, 71.6] (n = 112) | 100.0% [95.0, 100.0] (n = 73) | 17.8% [9.0, 32.2] (n = 73) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 128 | 99 | 69.7% [54.6, 81.5] (n = 99) | 59.4% [46.8, 70.8] (n = 128) | 100.0% [96.3, 100.0] (n = 99) | 26.3% [16.6, 38.9] (n = 99) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 44 | 68.2% [47.3, 83.6] (n = 44) | 62.9% [46.3, 76.8] (n = 70) | 100.0% [92.0, 100.0] (n = 44) | 45.5% [26.9, 65.3] (n = 44) |  |
| mage_alchemist | Mage | STRONG | 18 | 100 | 67 | 67.2% [52.4, 79.1] (n = 67) | 54.0% [40.1, 67.3] (n = 100) | 100.0% [94.6, 100.0] (n = 67) | 14.9% [6.8, 29.6] (n = 67) |  |
| mech_siege_frame | Mech | STRONG | 18 | 278 | 188 | 67.0% [57.2, 75.6] (n = 188) | 54.3% [45.7, 62.7] (n = 278) | 75.0% [65.5, 82.6] (n = 188) | 18.1% [11.2, 27.8] (n = 188) | high |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 24 | 66.7% [39.1, 86.2] (n = 24) | 71.7% [51.9, 85.7] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 41.7% [19.3, 68.1] (n = 24) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 136 | 84 | 66.7% [52.1, 78.6] (n = 84) | 73.5% [61.5, 82.8] (n = 136) | 100.0% [95.6, 100.0] (n = 84) | 47.6% [33.1, 62.6] (n = 84) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 614 | 477 | 65.8% [59.4, 71.7] (n = 477) | 61.4% [55.9, 66.7] (n = 614) | 99.6% [97.7, 99.9] (n = 477) | 13.2% [9.6, 17.8] (n = 477) | high |
| beast_cave_bear | Beast | WEAK | 21 | 704 | 688 | 65.1% [59.8, 70.0] (n = 688) | 53.4% [48.3, 58.5] (n = 704) | 99.7% [98.4, 99.9] (n = 688) | 18.3% [14.4, 23.0] (n = 688) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 132 | 63 | 65.1% [47.4, 79.4] (n = 63) | 57.6% [44.3, 69.9] (n = 132) | 88.9% [74.0, 95.7] (n = 63) | 27.0% [14.9, 43.8] (n = 63) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 520 | 406 | 64.8% [58.6, 70.5] (n = 406) | 58.7% [52.4, 64.6] (n = 520) | 99.0% [96.5, 99.7] (n = 406) | 15.2% [11.0, 20.6] (n = 402) | high |
| celestial_radiant_archon | Celestial | STRONG | 18 | 120 | 68 | 64.7% [47.4, 78.9] (n = 68) | 56.7% [45.1, 67.5] (n = 120) | 100.0% [94.7, 100.0] (n = 68) | 27.3% [14.6, 45.1] (n = 66) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 258 | 195 | 64.1% [54.6, 72.6] (n = 195) | 46.1% [37.7, 54.8] (n = 258) | 97.9% [92.9, 99.4] (n = 195) | 34.4% [25.8, 44.0] (n = 195) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 486 | 322 | 64.0% [56.4, 70.9] (n = 322) | 52.5% [45.9, 58.9] (n = 486) | 56.2% [48.7, 63.5] (n = 322) | 15.8% [11.1, 22.1] (n = 322) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 606 | 572 | 63.1% [57.3, 68.5] (n = 572) | 48.0% [41.9, 54.2] (n = 606) | 96.2% [93.0, 97.9] (n = 572) | 23.1% [18.9, 27.8] (n = 572) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 520 | 335 | 63.0% [55.3, 70.1] (n = 335) | 57.5% [51.4, 63.4] (n = 520) | 98.2% [94.9, 99.4] (n = 335) | 14.8% [10.4, 20.8] (n = 330) | high |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 924 | 693 | 62.9% [57.8, 67.7] (n = 693) | 55.2% [50.7, 59.6] (n = 924) | 51.9% [46.8, 57.1] (n = 693) | 18.9% [15.3, 23.2] (n = 693) | high |
| mech_power_converter | Mech | MODERATE | 19 | 196 | 115 | 62.6% [50.4, 73.4] (n = 115) | 50.5% [40.3, 60.7] (n = 196) | 100.0% [96.8, 100.0] (n = 115) | 25.2% [16.1, 37.3] (n = 115) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 550 | 414 | 62.6% [56.0, 68.6] (n = 414) | 58.2% [52.1, 64.0] (n = 550) | 66.4% [60.1, 72.2] (n = 414) | 7.0% [4.3, 11.1] (n = 414) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 214 | 128 | 62.5% [50.4, 73.2] (n = 128) | 57.9% [47.4, 67.8] (n = 214) | 50.0% [38.2, 61.8] (n = 128) | 14.1% [7.3, 25.5] (n = 128) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 700 | 677 | 62.5% [56.9, 67.7] (n = 677) | 48.4% [43.2, 53.7] (n = 700) | 36.9% [31.3, 42.9] (n = 677) | 8.4% [5.8, 12.0] (n = 677) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 234 | 215 | 62.3% [52.8, 71.0] (n = 215) | 57.7% [47.7, 67.1] (n = 234) | 100.0% [98.2, 100.0] (n = 215) | 10.7% [6.1, 18.2] (n = 215) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 572 | 408 | 61.8% [55.3, 67.9] (n = 408) | 51.7% [45.9, 57.6] (n = 572) | 48.0% [41.5, 54.6] (n = 408) | 12.3% [8.5, 17.3] (n = 408) | high |
| beast_sabertooth | Beast | MODERATE | 19 | 284 | 202 | 61.4% [51.3, 70.6] (n = 202) | 62.7% [53.5, 71.1] (n = 284) | 65.8% [55.7, 74.7] (n = 202) | 11.9% [6.7, 20.1] (n = 202) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 600 | 61.0% [54.9, 66.7] (n = 600) | 52.2% [46.7, 57.7] (n = 626) | 66.3% [60.3, 71.9] (n = 600) | 12.7% [9.3, 17.0] (n = 600) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 236 | 176 | 60.8% [50.5, 70.2] (n = 176) | 58.5% [49.1, 67.3] (n = 236) | 65.9% [55.2, 75.2] (n = 176) | 13.1% [7.6, 21.5] (n = 176) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 248 | 165 | 60.6% [50.5, 69.9] (n = 165) | 56.5% [47.8, 64.7] (n = 248) | 100.0% [97.7, 100.0] (n = 165) | 20.6% [13.4, 30.3] (n = 165) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1912 | 1700 | 60.6% [57.3, 63.7] (n = 1700) | 50.2% [47.1, 53.4] (n = 1912) | 41.6% [38.1, 45.3] (n = 1700) | 24.3% [21.3, 27.5] (n = 1694) | high |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 582 | 436 | 60.1% [53.5, 66.4] (n = 436) | 56.0% [49.8, 62.1] (n = 582) | 92.0% [87.5, 95.0] (n = 436) | 12.8% [9.1, 17.9] (n = 436) |  |
| undead_grave_warden | Undead | STRONG | 18 | 98 | 64 | 59.4% [41.5, 75.1] (n = 64) | 60.2% [46.5, 72.5] (n = 98) | 93.8% [80.3, 98.2] (n = 64) | 12.5% [5.0, 27.8] (n = 64) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 270 | 177 | 59.3% [48.9, 69.0] (n = 177) | 54.1% [45.2, 62.7] (n = 270) | 97.7% [92.2, 99.4] (n = 177) | 19.8% [12.8, 29.3] (n = 177) |  |
| beast_wild_boar | Beast | WEAK | 21 | 700 | 677 | 58.9% [53.4, 64.2] (n = 677) | 55.0% [49.8, 60.1] (n = 700) | 19.4% [14.9, 24.8] (n = 677) | 6.2% [4.0, 9.5] (n = 677) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 258 | 151 | 58.3% [47.0, 68.7] (n = 151) | 52.3% [43.3, 61.2] (n = 258) | 100.0% [97.5, 100.0] (n = 151) | 11.9% [6.1, 21.9] (n = 151) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 38 | 57.9% [36.3, 76.9] (n = 38) | 56.0% [36.5, 73.8] (n = 50) | 100.0% [90.8, 100.0] (n = 38) | 7.9% [2.1, 25.7] (n = 38) |  |
| undead_ghoul | Undead | MODERATE | 19 | 256 | 189 | 57.1% [47.4, 66.4] (n = 189) | 47.7% [39.0, 56.5] (n = 256) | 100.0% [98.0, 100.0] (n = 189) | 23.3% [15.8, 33.0] (n = 189) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 714 | 639 | 57.1% [51.2, 62.8] (n = 639) | 52.4% [46.9, 57.8] (n = 714) | 28.3% [23.2, 34.0] (n = 639) | 7.0% [4.5, 10.8] (n = 639) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 690 | 653 | 57.0% [51.1, 62.6] (n = 653) | 48.0% [42.7, 53.3] (n = 690) | 99.4% [96.6, 99.9] (n = 653) | 16.4% [12.7, 20.8] (n = 653) |  |
| mech_assimilator | Mech | STRONG | 18 | 92 | 62 | 56.5% [40.1, 71.5] (n = 62) | 47.8% [33.9, 62.1] (n = 92) | 90.3% [75.0, 96.7] (n = 62) | 27.4% [15.6, 43.6] (n = 62) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 704 | 623 | 56.3% [50.7, 61.8] (n = 623) | 54.7% [49.4, 59.9] (n = 704) | 99.7% [98.2, 99.9] (n = 623) | 12.0% [8.9, 16.1] (n = 623) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1046 | 1010 | 56.1% [51.6, 60.6] (n = 1010) | 50.2% [45.8, 54.6] (n = 1046) | 0.0% [0.0, 0.4] (n = 1010) | 0.0% [0.0, 0.4] (n = 1010) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 276 | 196 | 56.1% [46.7, 65.1] (n = 196) | 55.1% [46.7, 63.2] (n = 276) | 83.7% [74.8, 89.8] (n = 196) | 16.3% [10.7, 24.1] (n = 196) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 262 | 191 | 56.0% [46.2, 65.4] (n = 191) | 55.7% [47.6, 63.5] (n = 262) | 44.0% [34.4, 54.0] (n = 191) | 7.3% [3.3, 15.5] (n = 191) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 222 | 129 | 55.8% [44.1, 66.9] (n = 129) | 50.5% [40.7, 60.2] (n = 222) | 34.9% [23.7, 48.0] (n = 129) | 10.9% [5.6, 20.1] (n = 129) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 868 | 816 | 55.5% [50.7, 60.3] (n = 816) | 52.1% [47.3, 56.9] (n = 868) | 25.2% [20.9, 30.2] (n = 816) | 3.4% [2.1, 5.6] (n = 816) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 646 | 595 | 55.3% [49.1, 61.3] (n = 595) | 48.1% [42.3, 54.0] (n = 646) | 95.3% [92.3, 97.2] (n = 595) | 13.9% [10.5, 18.2] (n = 595) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 954 | 916 | 55.2% [50.6, 59.8] (n = 916) | 44.8% [40.5, 49.1] (n = 954) | 33.2% [28.4, 38.3] (n = 916) | 2.7% [1.6, 4.5] (n = 916) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 240 | 136 | 55.1% [43.4, 66.4] (n = 136) | 51.2% [42.7, 59.7] (n = 240) | 98.5% [92.1, 99.7] (n = 136) | 9.6% [4.8, 18.3] (n = 136) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 72 | 40 | 55.0% [33.1, 75.1] (n = 40) | 55.6% [39.0, 71.0] (n = 72) | 100.0% [91.2, 100.0] (n = 40) | 23.7% [10.3, 45.6] (n = 38) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 40 | 55.0% [34.2, 74.2] (n = 40) | 53.1% [36.4, 69.1] (n = 64) | 100.0% [91.2, 100.0] (n = 40) | 20.0% [8.1, 41.6] (n = 40) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 50 | 40 | 55.0% [34.2, 74.2] (n = 40) | 64.0% [43.9, 80.1] (n = 50) | 100.0% [91.2, 100.0] (n = 40) | 12.5% [4.2, 31.7] (n = 40) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1902 | 1822 | 54.7% [51.3, 58.0] (n = 1822) | 49.2% [46.0, 52.3] (n = 1902) | 1.5% [0.9, 2.6] (n = 1822) | 0.3% [0.1, 1.0] (n = 1822) |  |
| mech_steam_golem | Mech | WEAK | 21 | 666 | 650 | 54.5% [49.2, 59.6] (n = 650) | 50.6% [45.1, 56.1] (n = 666) | 7.1% [4.7, 10.5] (n = 650) | 0.3% [0.1, 1.7] (n = 650) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 878 | 836 | 54.3% [49.3, 59.2] (n = 836) | 50.2% [45.4, 55.1] (n = 878) | 0.0% [0.0, 0.5] (n = 836) | 0.0% [0.0, 0.5] (n = 836) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 244 | 144 | 54.2% [43.2, 64.7] (n = 144) | 53.3% [43.7, 62.6] (n = 244) | 59.7% [46.6, 71.5] (n = 144) | 12.5% [6.8, 21.8] (n = 144) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 242 | 185 | 54.1% [45.1, 62.8] (n = 185) | 59.1% [50.1, 67.5] (n = 242) | 100.0% [98.0, 100.0] (n = 185) | 13.5% [8.1, 21.6] (n = 185) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 138 | 97 | 53.6% [39.7, 67.0] (n = 97) | 46.4% [34.9, 58.2] (n = 138) | 40.2% [27.2, 54.8] (n = 97) | 8.2% [3.3, 19.2] (n = 97) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1894 | 1793 | 53.5% [50.2, 56.7] (n = 1793) | 45.1% [42.0, 48.2] (n = 1894) | 33.6% [30.2, 37.3] (n = 1793) | 6.9% [5.5, 8.7] (n = 1793) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 176 | 165 | 53.3% [42.3, 64.0] (n = 165) | 62.5% [51.4, 72.4] (n = 176) | 57.0% [45.3, 67.9] (n = 165) | 17.0% [10.1, 27.1] (n = 165) |  |
| mage_star_sage | Mage | MODERATE | 20 | 406 | 318 | 53.1% [45.2, 60.9] (n = 318) | 51.0% [43.9, 58.1] (n = 406) | 61.0% [53.8, 67.8] (n = 318) | 19.2% [13.9, 25.9] (n = 318) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 666 | 609 | 52.7% [46.8, 58.6] (n = 609) | 55.6% [50.1, 60.9] (n = 666) | 12.0% [8.5, 16.6] (n = 609) | 3.3% [1.7, 6.2] (n = 609) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 136 | 96 | 52.1% [38.6, 65.3] (n = 96) | 56.6% [44.7, 67.8] (n = 136) | 18.8% [10.0, 32.3] (n = 96) | 2.1% [0.4, 10.9] (n = 96) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 214 | 131 | 51.9% [40.6, 63.0] (n = 131) | 45.3% [36.5, 54.5] (n = 214) | 54.2% [42.5, 65.5] (n = 131) | 14.5% [8.2, 24.3] (n = 131) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 840 | 800 | 51.6% [46.9, 56.3] (n = 800) | 42.9% [38.1, 47.8] (n = 840) | 3.3% [1.9, 5.6] (n = 800) | 0.5% [0.1, 1.8] (n = 800) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 870 | 850 | 51.4% [46.6, 56.2] (n = 850) | 43.3% [38.9, 47.9] (n = 870) | 27.8% [23.3, 32.7] (n = 850) | 2.1% [1.1, 4.2] (n = 850) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 256 | 179 | 51.4% [41.0, 61.7] (n = 179) | 43.8% [35.8, 52.1] (n = 256) | 94.4% [87.9, 97.5] (n = 179) | 34.9% [25.7, 45.4] (n = 169) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 368 | 267 | 51.3% [42.2, 60.3] (n = 267) | 46.2% [39.1, 53.5] (n = 368) | 65.9% [56.8, 74.0] (n = 267) | 6.7% [3.4, 12.9] (n = 267) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 232 | 145 | 51.0% [39.9, 62.1] (n = 145) | 43.5% [34.4, 53.2] (n = 232) | 40.0% [29.0, 52.1] (n = 145) | 13.1% [7.3, 22.3] (n = 145) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 282 | 196 | 51.0% [41.3, 60.7] (n = 196) | 47.9% [39.7, 56.2] (n = 282) | 19.9% [13.3, 28.7] (n = 196) | 2.6% [0.8, 7.5] (n = 196) |  |
| undead_revenant | Undead | MODERATE | 19 | 246 | 159 | 50.9% [40.3, 61.5] (n = 159) | 49.2% [39.9, 58.5] (n = 246) | 32.1% [21.9, 44.2] (n = 159) | 14.5% [8.3, 24.1] (n = 159) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 240 | 175 | 50.9% [40.2, 61.4] (n = 175) | 50.4% [42.0, 58.8] (n = 240) | 67.4% [55.3, 77.6] (n = 175) | 9.7% [5.2, 17.4] (n = 175) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 418 | 317 | 50.5% [42.8, 58.1] (n = 317) | 54.5% [47.4, 61.5] (n = 418) | 69.1% [61.1, 76.1] (n = 317) | 19.2% [13.7, 26.4] (n = 317) |  |
| undead_grave_digger | Undead | WEAK | 21 | 620 | 572 | 50.3% [44.0, 56.7] (n = 572) | 48.7% [43.0, 54.4] (n = 620) | 35.8% [30.0, 42.2] (n = 572) | 11.4% [8.3, 15.4] (n = 572) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 240 | 151 | 50.3% [39.6, 61.0] (n = 151) | 48.3% [39.7, 57.1] (n = 240) | 34.4% [25.2, 45.0] (n = 151) | 10.6% [5.5, 19.6] (n = 151) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 120 | 68 | 50.0% [34.5, 65.5] (n = 68) | 49.2% [37.5, 60.9] (n = 120) | 50.0% [34.5, 65.5] (n = 68) | 11.8% [4.6, 26.8] (n = 68) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 68 | 48 | 50.0% [30.8, 69.2] (n = 48) | 61.8% [44.5, 76.5] (n = 68) | 100.0% [92.6, 100.0] (n = 48) | 12.5% [4.3, 31.1] (n = 48) |  |
| undead_banshee | Undead | STRONG | 18 | 138 | 84 | 50.0% [35.4, 64.6] (n = 84) | 54.3% [41.9, 66.3] (n = 138) | 97.6% [87.7, 99.6] (n = 84) | 25.0% [15.1, 38.5] (n = 84) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 242 | 151 | 49.7% [38.1, 61.2] (n = 151) | 48.3% [39.3, 57.5] (n = 242) | 84.8% [75.7, 90.9] (n = 151) | 17.9% [11.3, 27.0] (n = 151) |  |
| knight_iron_charger | Knight | WEAK | 21 | 638 | 584 | 49.5% [43.5, 55.5] (n = 584) | 54.9% [49.6, 60.0] (n = 638) | 5.1% [3.1, 8.5] (n = 584) | 1.4% [0.5, 3.5] (n = 584) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 726 | 653 | 49.0% [43.6, 54.4] (n = 653) | 52.3% [47.0, 57.6] (n = 726) | 49.3% [43.8, 54.8] (n = 653) | 10.7% [7.7, 14.7] (n = 653) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 278 | 193 | 48.7% [39.4, 58.1] (n = 193) | 45.0% [37.4, 52.8] (n = 278) | 45.1% [36.1, 54.4] (n = 193) | 8.3% [4.3, 15.5] (n = 193) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 278 | 175 | 48.6% [38.1, 59.1] (n = 175) | 52.2% [43.8, 60.4] (n = 278) | 52.0% [41.7, 62.1] (n = 175) | 15.4% [9.6, 23.9] (n = 175) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 264 | 227 | 48.5% [39.7, 57.3] (n = 227) | 53.4% [45.3, 61.4] (n = 264) | 27.8% [20.1, 36.9] (n = 227) | 9.7% [5.6, 16.3] (n = 227) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 462 | 312 | 48.4% [40.8, 56.0] (n = 312) | 53.0% [46.7, 59.2] (n = 462) | 39.7% [32.4, 47.6] (n = 312) | 7.1% [4.0, 12.1] (n = 312) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 276 | 182 | 48.4% [38.3, 58.6] (n = 182) | 52.9% [44.5, 61.2] (n = 276) | 91.2% [84.1, 95.3] (n = 182) | 14.3% [8.3, 23.5] (n = 182) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 642 | 609 | 48.3% [42.1, 54.5] (n = 609) | 46.7% [41.3, 52.2] (n = 642) | 34.8% [29.0, 41.1] (n = 609) | 5.3% [3.3, 8.4] (n = 609) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 174 | 48.3% [37.9, 58.8] (n = 174) | 48.2% [38.8, 57.8] (n = 228) | 98.9% [93.8, 99.8] (n = 174) | 20.7% [13.4, 30.5] (n = 174) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 250 | 166 | 48.2% [37.8, 58.8] (n = 166) | 54.0% [45.1, 62.7] (n = 250) | 98.2% [93.2, 99.5] (n = 166) | 6.6% [3.0, 13.9] (n = 166) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 344 | 276 | 48.2% [40.1, 56.4] (n = 276) | 45.6% [38.5, 53.0] (n = 344) | 47.8% [38.1, 57.7] (n = 276) | 9.1% [5.2, 15.3] (n = 276) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 244 | 148 | 48.0% [38.3, 57.8] (n = 148) | 42.2% [34.0, 50.9] (n = 244) | 29.7% [21.1, 40.1] (n = 148) | 5.5% [2.2, 13.3] (n = 146) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 448 | 296 | 48.0% [40.2, 55.9] (n = 296) | 50.0% [43.0, 57.0] (n = 448) | 30.4% [23.6, 38.2] (n = 296) | 6.1% [3.3, 10.9] (n = 296) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1984 | 1764 | 47.4% [44.2, 50.6] (n = 1764) | 47.0% [44.1, 49.9] (n = 1984) | 28.3% [25.3, 31.5] (n = 1764) | 7.5% [5.9, 9.4] (n = 1764) |  |
| undead_wraith | Undead | MODERATE | 19 | 258 | 171 | 47.4% [38.0, 57.0] (n = 171) | 43.8% [35.4, 52.6] (n = 258) | 50.9% [40.6, 61.1] (n = 171) | 9.4% [5.0, 17.0] (n = 171) |  |
| demon_night_terror | Demon | MODERATE | 19 | 258 | 161 | 47.2% [36.6, 58.0] (n = 161) | 44.2% [35.6, 53.1] (n = 258) | 37.3% [28.1, 47.5] (n = 161) | 11.8% [6.6, 20.1] (n = 161) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1840 | 1653 | 46.1% [42.6, 49.6] (n = 1653) | 49.8% [46.6, 53.0] (n = 1840) | 25.8% [22.7, 29.3] (n = 1653) | 5.4% [4.1, 7.1] (n = 1653) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 688 | 614 | 46.1% [40.5, 51.8] (n = 614) | 45.6% [39.9, 51.5] (n = 688) | 100.0% [99.4, 100.0] (n = 614) | 7.7% [5.3, 10.9] (n = 614) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 256 | 198 | 46.0% [36.6, 55.6] (n = 198) | 57.4% [48.5, 65.9] (n = 256) | 100.0% [98.1, 100.0] (n = 198) | 15.7% [10.1, 23.5] (n = 198) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1866 | 1653 | 45.9% [42.6, 49.3] (n = 1653) | 48.9% [45.9, 52.0] (n = 1866) | 79.6% [76.5, 82.3] (n = 1653) | 18.6% [16.0, 21.4] (n = 1653) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 614 | 574 | 45.8% [39.8, 51.9] (n = 574) | 46.7% [41.1, 52.4] (n = 614) | 24.7% [20.0, 30.2] (n = 574) | 4.2% [2.5, 7.1] (n = 570) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 684 | 626 | 45.7% [40.2, 51.2] (n = 626) | 47.1% [41.8, 52.4] (n = 684) | 39.9% [34.3, 45.8] (n = 626) | 6.1% [3.9, 9.4] (n = 626) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 88 | 46 | 45.7% [27.8, 64.7] (n = 46) | 59.1% [43.3, 73.2] (n = 88) | 100.0% [92.3, 100.0] (n = 46) | 34.8% [19.4, 54.2] (n = 46) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 668 | 515 | 45.6% [39.9, 51.5] (n = 515) | 46.7% [41.0, 52.5] (n = 668) | 46.4% [39.9, 53.0] (n = 515) | 5.6% [3.5, 8.9] (n = 515) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 420 | 331 | 45.3% [37.6, 53.2] (n = 331) | 49.8% [42.9, 56.7] (n = 420) | 56.8% [48.5, 64.7] (n = 331) | 8.8% [5.5, 13.8] (n = 331) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 736 | 666 | 45.2% [39.5, 51.0] (n = 666) | 50.3% [45.2, 55.3] (n = 736) | 90.1% [86.5, 92.8] (n = 666) | 15.9% [12.3, 20.3] (n = 666) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1914 | 1661 | 44.9% [41.6, 48.2] (n = 1661) | 50.3% [47.3, 53.3] (n = 1914) | 27.4% [24.2, 30.8] (n = 1661) | 8.9% [7.1, 10.9] (n = 1661) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 248 | 167 | 44.9% [35.4, 54.8] (n = 167) | 50.0% [40.7, 59.3] (n = 248) | 90.4% [82.7, 94.9] (n = 167) | 9.0% [4.4, 17.4] (n = 167) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 648 | 535 | 44.7% [38.9, 50.6] (n = 535) | 50.0% [44.4, 55.6] (n = 648) | 44.1% [37.8, 50.6] (n = 535) | 8.8% [6.1, 12.5] (n = 535) |  |
| undead_bone_archer | Undead | WEAK | 21 | 552 | 497 | 44.7% [38.8, 50.7] (n = 497) | 51.1% [45.3, 56.9] (n = 552) | 50.7% [44.1, 57.2] (n = 497) | 10.9% [7.7, 15.1] (n = 497) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 376 | 276 | 44.6% [36.7, 52.7] (n = 276) | 45.5% [38.4, 52.7] (n = 376) | 89.9% [82.9, 94.2] (n = 276) | 13.0% [8.5, 19.5] (n = 276) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 446 | 352 | 44.3% [37.0, 51.9] (n = 352) | 56.1% [49.5, 62.4] (n = 446) | 56.3% [48.5, 63.7] (n = 352) | 10.8% [7.1, 16.1] (n = 352) |  |
| beast_silverback | Beast | MODERATE | 20 | 462 | 391 | 44.2% [37.7, 51.0] (n = 391) | 50.4% [43.8, 57.0] (n = 462) | 35.3% [28.5, 42.7] (n = 391) | 9.5% [6.2, 14.2] (n = 391) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 724 | 662 | 44.1% [38.9, 49.4] (n = 662) | 48.6% [43.3, 54.0] (n = 724) | 41.1% [35.5, 46.9] (n = 662) | 9.5% [6.7, 13.3] (n = 662) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 646 | 568 | 43.5% [37.8, 49.4] (n = 568) | 48.5% [42.7, 54.2] (n = 646) | 98.9% [96.9, 99.6] (n = 568) | 13.6% [10.1, 18.0] (n = 568) |  |
| mech_logic_core | Mech | MODERATE | 20 | 886 | 582 | 43.3% [37.5, 49.2] (n = 582) | 45.3% [40.6, 50.0] (n = 886) | 49.8% [43.9, 55.8] (n = 582) | 5.8% [3.6, 9.3] (n = 582) |  |
| mech_signal_relay | Mech | WEAK | 21 | 722 | 534 | 43.3% [37.4, 49.4] (n = 534) | 46.4% [41.0, 51.9] (n = 722) | 50.4% [43.9, 56.8] (n = 534) | 13.7% [10.1, 18.3] (n = 534) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 710 | 645 | 43.3% [38.1, 48.6] (n = 645) | 44.1% [38.9, 49.4] (n = 710) | 46.0% [41.4, 50.7] (n = 645) | 7.0% [4.7, 10.3] (n = 645) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 264 | 169 | 43.2% [34.2, 52.7] (n = 169) | 43.2% [35.0, 51.7] (n = 264) | 75.1% [64.1, 83.6] (n = 169) | 14.2% [8.5, 22.7] (n = 169) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 682 | 610 | 42.6% [37.0, 48.4] (n = 610) | 45.5% [39.8, 51.2] (n = 682) | 21.6% [17.1, 27.0] (n = 610) | 3.3% [1.8, 5.9] (n = 610) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 412 | 279 | 42.3% [34.4, 50.6] (n = 279) | 43.9% [36.6, 51.5] (n = 412) | 0.0% [0.0, 1.4] (n = 279) | 0.0% [0.0, 1.4] (n = 279) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 189 | 41.8% [32.9, 51.2] (n = 189) | 45.2% [36.9, 53.9] (n = 272) | 22.2% [14.8, 31.9] (n = 189) | 0.0% [0.0, 2.0] (n = 189) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 788 | 718 | 41.8% [36.7, 47.1] (n = 718) | 52.0% [46.9, 57.1] (n = 788) | 36.5% [31.7, 41.6] (n = 718) | 8.9% [6.5, 12.1] (n = 718) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 584 | 530 | 41.5% [35.8, 47.5] (n = 530) | 47.6% [41.7, 53.5] (n = 584) | 24.9% [19.8, 30.9] (n = 530) | 3.8% [2.1, 6.8] (n = 530) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 710 | 636 | 41.4% [35.9, 47.0] (n = 636) | 51.3% [45.9, 56.6] (n = 710) | 41.2% [35.6, 47.1] (n = 636) | 15.1% [11.5, 19.5] (n = 636) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 114 | 74 | 40.5% [27.0, 55.7] (n = 74) | 55.3% [42.9, 67.0] (n = 114) | 100.0% [95.1, 100.0] (n = 74) | 8.1% [2.8, 21.4] (n = 74) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 932 | 673 | 40.4% [35.4, 45.7] (n = 673) | 39.9% [35.8, 44.2] (n = 932) | 24.7% [20.5, 29.3] (n = 673) | 7.6% [5.2, 10.9] (n = 673) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1920 | 1642 | 40.1% [36.8, 43.4] (n = 1642) | 44.1% [41.2, 47.1] (n = 1920) | 39.6% [36.1, 43.2] (n = 1642) | 9.0% [7.2, 11.0] (n = 1642) | low |
| spirit_whispering_shade | Spirit | WEAK | 21 | 662 | 599 | 40.1% [34.5, 45.9] (n = 599) | 48.5% [43.3, 53.7] (n = 662) | 15.5% [12.1, 19.7] (n = 599) | 4.3% [2.6, 7.2] (n = 599) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 204 | 150 | 40.0% [29.6, 51.4] (n = 150) | 47.5% [37.4, 57.9] (n = 204) | 40.7% [30.4, 51.9] (n = 150) | 3.3% [1.1, 9.6] (n = 150) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 704 | 659 | 39.3% [34.3, 44.6] (n = 659) | 48.2% [43.0, 53.3] (n = 704) | 30.3% [25.1, 36.1] (n = 659) | 6.4% [4.3, 9.3] (n = 659) | low |
| knight_grail_seeker | Knight | WEAK | 21 | 706 | 634 | 39.3% [34.2, 44.6] (n = 634) | 50.8% [45.7, 56.0] (n = 706) | 38.6% [33.0, 44.6] (n = 634) | 8.5% [6.0, 12.0] (n = 634) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 272 | 182 | 39.0% [29.4, 49.6] (n = 182) | 45.2% [36.5, 54.3] (n = 272) | 97.8% [92.4, 99.4] (n = 182) | 8.8% [4.6, 16.2] (n = 182) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 726 | 613 | 38.8% [33.8, 44.1] (n = 613) | 46.7% [41.6, 51.8] (n = 726) | 37.2% [32.1, 42.6] (n = 613) | 4.9% [3.0, 7.9] (n = 613) | low |
| mage_arcane_scholar | Mage | WEAK | 21 | 622 | 571 | 38.2% [33.0, 43.7] (n = 571) | 38.7% [33.2, 44.6] (n = 622) | 38.2% [33.2, 43.5] (n = 571) | 8.2% [5.4, 12.3] (n = 571) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 212 | 166 | 38.0% [28.7, 48.2] (n = 166) | 38.7% [29.4, 48.9] (n = 212) | 35.5% [27.2, 44.8] (n = 166) | 4.2% [1.6, 10.5] (n = 166) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1792 | 1542 | 37.8% [34.4, 41.4] (n = 1542) | 43.5% [40.5, 46.6] (n = 1792) | 99.5% [98.7, 99.8] (n = 1542) | 14.7% [12.5, 17.2] (n = 1542) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 426 | 348 | 37.6% [30.7, 45.1] (n = 348) | 50.9% [44.0, 57.9] (n = 426) | 3.4% [1.4, 8.1] (n = 348) | 1.7% [0.6, 4.9] (n = 348) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 296 | 218 | 37.6% [28.8, 47.4] (n = 218) | 45.3% [37.0, 53.9] (n = 296) | 99.1% [95.0, 99.8] (n = 218) | 11.5% [6.8, 18.6] (n = 218) |  |
| beast_den_mother | Beast | MODERATE | 20 | 434 | 349 | 37.2% [30.7, 44.3] (n = 349) | 45.2% [38.6, 51.9] (n = 434) | 54.4% [46.1, 62.5] (n = 349) | 4.6% [2.4, 8.6] (n = 349) | low |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 728 | 646 | 37.0% [31.9, 42.3] (n = 646) | 48.1% [43.0, 53.2] (n = 728) | 15.9% [11.7, 21.3] (n = 646) | 3.6% [1.7, 7.1] (n = 646) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 702 | 629 | 36.6% [31.7, 41.7] (n = 629) | 46.4% [41.0, 51.9] (n = 702) | 17.8% [13.7, 22.9] (n = 629) | 3.5% [2.0, 6.0] (n = 629) | low |
| mage_battle_mage | Mage | WEAK | 21 | 610 | 530 | 36.4% [30.9, 42.3] (n = 530) | 40.7% [35.5, 46.1] (n = 610) | 22.3% [17.3, 28.2] (n = 530) | 3.4% [1.8, 6.3] (n = 530) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1866 | 1637 | 35.4% [32.1, 38.8] (n = 1637) | 47.4% [44.4, 50.5] (n = 1866) | 50.0% [46.6, 53.5] (n = 1637) | 7.6% [6.0, 9.7] (n = 1637) | low |
| undead_restless_shade | Undead | WEAK | 21 | 626 | 570 | 35.1% [29.6, 40.9] (n = 570) | 43.9% [38.1, 49.9] (n = 626) | 80.4% [74.6, 85.1] (n = 570) | 10.0% [7.1, 13.9] (n = 570) | low |
| mage_ley_walker | Mage | WEAK | 21 | 664 | 614 | 34.9% [29.7, 40.4] (n = 614) | 46.5% [41.3, 51.8] (n = 664) | 35.3% [29.7, 41.4] (n = 614) | 6.0% [4.0, 9.1] (n = 614) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 286 | 176 | 32.4% [23.2, 43.1] (n = 176) | 38.8% [30.8, 47.5] (n = 286) | 33.0% [24.9, 42.2] (n = 176) | 3.4% [1.2, 9.5] (n = 174) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 248 | 152 | 25.0% [16.9, 35.4] (n = 152) | 35.5% [27.5, 44.4] (n = 248) | 100.0% [97.5, 100.0] (n = 152) | 2.1% [0.7, 5.9] (n = 144) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2530 | 67.8% [65.1, 70.4] (n = 2530) | 25.2% [23.0, 27.6] (n = 2530) |
| beast-feral-rage | Beast | 88 | 100.0% [95.8, 100.0] (n = 88) | 11.4% [4.9, 24.1] (n = 88) |
| beast-pack-call | Beast | 76 | 100.0% [95.2, 100.0] (n = 76) | 2.6% [0.5, 13.5] (n = 76) |
| beast-savage-bite | Beast | 64 | 96.9% [84.2, 99.4] (n = 64) | 6.3% [1.7, 20.2] (n = 64) |
| celestial-divine-blessing | Celestial | 74 | 100.0% [95.1, 100.0] (n = 74) | 10.8% [4.4, 24.3] (n = 74) |
| celestial-last-light | Celestial | 47 | 95.7% [79.4, 99.2] (n = 47) | 2.1% [0.4, 11.0] (n = 47) |
| celestial-purify | Celestial | 80 | 93.8% [82.7, 97.9] (n = 80) | 3.8% [1.0, 13.3] (n = 80) |
| demon-blood-pact | Demon | 73 | 89.0% [75.0, 95.7] (n = 73) | 19.2% [9.6, 34.6] (n = 73) |
| demon-damnation | Demon | 50 | 94.0% [79.6, 98.4] (n = 50) | 10.4% [3.5, 27.3] (n = 48) |
| demon-hex-of-ruin | Demon | 80 | 92.5% [80.1, 97.4] (n = 80) | 22.5% [12.5, 37.1] (n = 80) |
| dragon-dragonfire | Dragon | 115 | 93.0% [83.4, 97.3] (n = 115) | 8.7% [3.8, 18.6] (n = 115) |
| dragon-dragonscale | Dragon | 92 | 93.5% [82.8, 97.7] (n = 92) | 13.0% [6.3, 25.2] (n = 92) |
| dragon-tyrants-roar | Dragon | 100 | 90.0% [76.2, 96.2] (n = 100) | 7.0% [2.7, 17.1] (n = 100) |
| flame-blade | universal | 5465 | 72.7% [71.1, 74.3] (n = 5465) | 23.6% [22.1, 25.2] (n = 5465) |
| iron-fortress | universal | 4696 | 66.8% [64.9, 68.6] (n = 4696) | 26.5% [24.8, 28.3] (n = 4696) |
| knight-aegis | Knight | 68 | 91.2% [77.5, 96.9] (n = 68) | 2.9% [0.5, 15.0] (n = 68) |
| knight-hold-the-line | Knight | 34 | 88.2% [65.7, 96.7] (n = 34) | 11.8% [3.3, 34.3] (n = 34) |
| knight-rally-banner | Knight | 88 | 100.0% [95.8, 100.0] (n = 88) | 18.2% [9.6, 31.8] (n = 88) |
| lightning-dash | universal | 2505 | 72.9% [70.4, 75.3] (n = 2505) | 26.9% [24.7, 29.3] (n = 2505) |
| mage-arcane-surge | Mage | 69 | 94.2% [81.7, 98.3] (n = 69) | 14.5% [6.3, 29.8] (n = 69) |
| mage-counterspell | Mage | 79 | 84.8% [70.9, 92.8] (n = 79) | 21.5% [12.6, 34.3] (n = 79) |
| mage-transmutation | Mage | 61 | 80.3% [65.1, 89.9] (n = 61) | 24.6% [13.3, 41.0] (n = 61) |
| mech-adaptive-shift | Mech | 84 | 75.0% [59.6, 85.9] (n = 84) | 9.5% [3.8, 21.9] (n = 84) |
| mech-countermeasure | Mech | 82 | 72.0% [57.5, 83.0] (n = 82) | 20.7% [11.5, 34.5] (n = 82) |
| mech-overclock | Mech | 84 | 95.2% [84.2, 98.7] (n = 84) | 11.9% [5.2, 25.1] (n = 84) |
| mirror-curse | universal | 2547 | 53.6% [50.8, 56.3] (n = 2547) | 15.4% [13.6, 17.5] (n = 2547) |
| ninja-assassins-mark | Ninja | 72 | 86.1% [71.7, 93.8] (n = 72) | 8.3% [2.9, 21.9] (n = 72) |
| ninja-shadow-feint | Ninja | 82 | 75.6% [60.7, 86.2] (n = 82) | 34.1% [22.2, 48.5] (n = 82) |
| ninja-smoke-screen | Ninja | 76 | 90.8% [78.2, 96.4] (n = 76) | 23.7% [13.6, 37.9] (n = 76) |
| pirate-broadside | Pirate | 72 | 86.1% [71.8, 93.8] (n = 72) | 12.5% [5.4, 26.5] (n = 72) |
| pirate-plunder | Pirate | 48 | 95.8% [79.7, 99.3] (n = 48) | 20.8% [9.2, 40.7] (n = 48) |
| pirate-victory-rum | Pirate | 56 | 85.7% [69.3, 94.1] (n = 56) | 3.6% [0.6, 17.7] (n = 56) |
| samurai-focused-strike | Samurai | 76 | 92.1% [79.2, 97.3] (n = 76) | 5.3% [1.5, 17.3] (n = 76) |
| samurai-perfect-parry | Samurai | 88 | 95.5% [84.8, 98.7] (n = 88) | 12.5% [5.8, 25.0] (n = 88) |
| samurai-unwavering-blade | Samurai | 74 | 94.6% [82.3, 98.5] (n = 74) | 16.2% [7.6, 31.1] (n = 74) |
| spell-shield | universal | 2482 | 48.9% [46.2, 51.7] (n = 2482) | 4.2% [3.3, 5.4] (n = 2438) |
| spirit-mind-fog | Spirit | 81 | 97.5% [87.3, 99.6] (n = 81) | 22.2% [11.6, 38.4] (n = 81) |
| spirit-phantom-ward | Spirit | 66 | 90.9% [76.3, 96.9] (n = 66) | 10.6% [4.1, 24.9] (n = 66) |
| spirit-spirit-silence | Spirit | 82 | 87.8% [74.8, 94.6] (n = 82) | 15.8% [7.4, 30.5] (n = 76) |
| time-snare | universal | 2469 | 67.8% [65.1, 70.3] (n = 2469) | 26.0% [23.7, 28.5] (n = 2467) |
| undead-deathless | Undead | 80 | 90.0% [77.3, 96.0] (n = 80) | 16.7% [8.1, 31.1] (n = 78) |
| undead-grave-chill | Undead | 78 | 89.7% [76.3, 96.0] (n = 78) | 26.9% [15.4, 42.6] (n = 78) |
| undead-raise-the-fallen | Undead | 67 | 97.0% [84.8, 99.5] (n = 67) | 22.4% [11.8, 38.3] (n = 67) |
| weakening-curse | universal | 2453 | 67.8% [65.1, 70.3] (n = 2453) | 25.9% [23.5, 28.3] (n = 2451) |

