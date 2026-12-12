# Contract-v3 simulation report: E5 Wave 3 (dev-e5-wave3, 8accc261079d)

> **Provisional Wave 3 content beside the approved Wave 1 and Wave 2 development content, all subject to comprehensive balancing. Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave3` (content hash `8accc261079d…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 3 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 25.0% [23.7, 26.2] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.7% [11.7, 13.7] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.0% [32.7, 35.3] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16240 |
| Duels per set | 3: 1126 (28.2%); 4: 1508 (37.7%); 5: 1366 (34.2%) |
| Seat 1 wins the set | 50.1% [49.8, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.1% [49.9, 50.2] (n = 16240) |
| Initial marker holder wins the set | 50.1% [49.8, 50.4] (n = 4000) |
| Marker holder wins a duel | 50.5% [50.4, 50.7] (n = 16240) |
| Tie-breaks | FINAL_SPEED: 808 (5.0%); NONE: 15257 (93.9%); PRIORITY_MARKER: 175 (1.1%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2796 | 2268 | 50.6% [47.6, 53.5] (n = 2268) |
| Celestial | 14602 | 4874 | 3985 | 51.8% [49.7, 53.9] (n = 3985) |
| Demon | 8428 | 2822 | 2279 | 51.9% [49.1, 54.7] (n = 2279) |
| Dragon | 14370 | 4834 | 3953 | 47.8% [45.7, 49.9] (n = 3953) |
| Knight | 8060 | 2608 | 2108 | 49.7% [46.7, 52.6] (n = 2108) |
| Mage | 7682 | 2560 | 2081 | 44.4% [41.4, 47.3] (n = 2081) |
| Mech | 13450 | 4492 | 3621 | 49.0% [46.8, 51.3] (n = 3621) |
| Ninja | 8206 | 2646 | 2111 | 51.9% [48.8, 54.9] (n = 2111) |
| Pirate | 7680 | 2566 | 2119 | 48.1% [45.1, 51.1] (n = 2119) |
| Samurai | 8100 | 2752 | 2223 | 50.2% [47.3, 53.1] (n = 2223) |
| Spirit | 13498 | 4498 | 3681 | 52.3% [50.2, 54.5] (n = 3681) |
| Undead | 7694 | 2552 | 2051 | 51.4% [48.5, 54.4] (n = 2051) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 650 | 23.7% [19.6, 28.3] (n = 650) |
| 2+1+1+1 | 1758 | 31.2% [28.5, 33.9] (n = 1758) |
| 2+2+1 | 1252 | 45.0% [41.6, 48.5] (n = 1252) |
| 3+1+1 | 752 | 52.0% [47.2, 56.8] (n = 752) |
| 3+2 | 2504 | 65.6% [63.4, 67.8] (n = 2504) |
| 4+1 | 986 | 61.9% [57.8, 65.8] (n = 986) |
| 5 | 98 | 91.8% [80.8, 96.8] (n = 98) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4244 |
| partnership qualifies | 1574 |
| two factions with two fighters, not partners | 2182 |

| Deck archetype | Set win rate |
|---|---|
| duo | 75.6% [72.8, 78.1] (n = 1604) |
| pair-duo | 57.4% [54.5, 60.4] (n = 1638) |
| quad | 42.9% [39.9, 46.0] (n = 1610) |
| random | 27.9% [25.2, 30.7] (n = 1594) |
| ready | 45.8% [42.7, 48.9] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32480 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 10967 | 33.8% | 10882 | 37 | 48 | 49.9% [48.8, 51.0] (n = 10967) |
| tier II | 11169 | 34.4% | 11117 | 52 | 0 | 61.3% [60.2, 62.3] (n = 11169) |
| tier III | 370 | 1.1% | 364 | 6 | 0 | 75.7% [69.1, 81.2] (n = 370) |
| partnership | 5987 | 18.4% | 5948 | 29 | 10 | 64.8% [63.2, 66.3] (n = 5987) |
| pair same-faction | 5549 | 17.1% | 5526 | 11 | 12 | 62.1% [60.5, 63.6] (n = 5549) |
| pair cross-faction | 6073 | 18.7% | 6033 | 18 | 22 | 56.5% [55.1, 58.0] (n = 6073) |
| chain 1-faction | 1624 | 5.0% | 1616 | 8 | 0 | 72.5% [69.5, 75.3] (n = 1624) |
| chain 2-faction | 193 | 0.6% | 191 | 2 | 0 | 71.0% [61.7, 78.8] (n = 193) |
| chain 3-faction | 24 | 0.1% | 24 | 0 | 0 | 75.0% [46.8, 91.1] (n = 24) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11622 / 1841 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 209 (11.4%); pair same-faction: 1624 (88.2%) |
| Most selected synergies | celestial-host-i (1548), dragon-roost-i (1422), mech-assembly-i (1377), spirit-veil-i (1362), dragon-roost-ii (1306), celestial-host-ii (1264), spirit-veil-ii (1069), mech-assembly-ii (1018) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7465 (23.0%); 1: 12365 (38.1%); 2: 8359 (25.7%); 3: 4291 (13.2%) |
| Duel win rate with 0 synergies | 33.2% [31.9, 34.6] (n = 7465) |
| Duel win rate with 1 synergies | 46.3% [45.3, 47.3] (n = 12365) |
| Duel win rate with 2 synergies | 61.7% [60.4, 63.0] (n = 8359) |
| Duel win rate with 3 synergies | 67.2% [65.3, 69.0] (n = 4291) |
| Applied effects on a fighter | mean 3.06, sd 1.53 |
| Own sources with an applied effect | mean 2.16, sd 1.19 |
| Own synergies decided the duel (winner flips without them) | 21.8% [21.1, 22.5] (n = 25015) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 79; magic card: 56; own ability: 79; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 374 (2.3%); no counter: 5402 (33.3%); one side's counter bonus applied: 10464 (64.4%) |
| The sole counter bonus wins the duel | 72.5% [71.3, 73.7] (n = 10464) |
| Counter cycle | normal: 16240 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 31.4% [30.9, 31.9] (n = 32480) |
| Side with magic wins | 60.7% [59.6, 61.8] (n = 10194) |
| Own magic decided the duel | 19.1% [18.1, 20.1] (n = 10138) |
| Suppressed committed magic | armor-shatter: 22; beast-feral-rage: 2; beast-pack-call: 6; beast-savage-bite: 2; celestial-divine-blessing: 4; celestial-last-light: 2; celestial-purify: 8; dragon-dragonscale: 2; flame-blade: 23; iron-fortress: 24; knight-hold-the-line: 2; knight-rally-banner: 6; lightning-dash: 20; mage-arcane-surge: 2; mech-countermeasure: 2; mech-overclock: 2; mirror-curse: 16; ninja-assassins-mark: 2; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 25; spirit-mind-fog: 5; time-snare: 18; undead-deathless: 2; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 18 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1008 | 58.4% [54.2, 62.5] (n = 1008) |
| beast-feral-rage | 80 | 72.5% [57.2, 83.9] (n = 80) |
| beast-pack-call | 92 | 67.4% [53.3, 78.9] (n = 92) |
| beast-savage-bite | 80 | 60.0% [44.6, 73.7] (n = 80) |
| celestial-divine-blessing | 91 | 76.9% [63.0, 86.7] (n = 91) |
| celestial-last-light | 58 | 72.4% [54.3, 85.3] (n = 58) |
| celestial-purify | 249 | 61.4% [52.8, 69.4] (n = 249) |
| demon-blood-pact | 85 | 71.8% [56.9, 83.0] (n = 85) |
| demon-damnation | 88 | 59.1% [44.7, 72.0] (n = 88) |
| demon-hex-of-ruin | 89 | 85.4% [72.6, 92.8] (n = 89) |
| dragon-dragonfire | 247 | 57.9% [49.0, 66.3] (n = 247) |
| dragon-dragonscale | 76 | 71.1% [55.7, 82.7] (n = 76) |
| dragon-tyrants-roar | 101 | 67.3% [53.9, 78.4] (n = 101) |
| flame-blade | 1008 | 64.9% [60.6, 68.9] (n = 1008) |
| iron-fortress | 984 | 69.7% [65.6, 73.5] (n = 984) |
| knight-aegis | 75 | 62.7% [46.7, 76.3] (n = 75) |
| knight-hold-the-line | 88 | 72.7% [58.6, 83.4] (n = 88) |
| knight-rally-banner | 83 | 71.1% [56.0, 82.6] (n = 83) |
| lightning-dash | 685 | 66.1% [61.1, 70.9] (n = 685) |
| mage-arcane-surge | 112 | 65.2% [52.2, 76.3] (n = 112) |
| mage-counterspell | 55 | 49.1% [32.3, 66.1] (n = 55) |
| mage-transmutation | 59 | 33.9% [20.0, 51.2] (n = 59) |
| mech-adaptive-shift | 224 | 42.9% [34.0, 52.3] (n = 224) |
| mech-countermeasure | 97 | 53.6% [40.3, 66.4] (n = 97) |
| mech-overclock | 82 | 51.2% [36.8, 65.4] (n = 82) |
| mirror-curse | 707 | 42.4% [37.6, 47.4] (n = 707) |
| ninja-assassins-mark | 66 | 63.6% [47.2, 77.4] (n = 66) |
| ninja-shadow-feint | 73 | 45.2% [30.5, 60.8] (n = 73) |
| ninja-smoke-screen | 66 | 72.7% [55.8, 84.9] (n = 66) |
| pirate-broadside | 77 | 70.1% [54.5, 82.1] (n = 77) |
| pirate-plunder | 70 | 58.6% [42.4, 73.1] (n = 70) |
| pirate-victory-rum | 60 | 68.3% [50.8, 81.9] (n = 60) |
| samurai-focused-strike | 66 | 69.7% [52.7, 82.6] (n = 66) |
| samurai-perfect-parry | 78 | 69.2% [53.6, 81.4] (n = 78) |
| samurai-unwavering-blade | 76 | 63.2% [47.3, 76.6] (n = 76) |
| spell-shield | 1029 | 46.2% [42.1, 50.3] (n = 1029) |
| spirit-mind-fog | 191 | 66.0% [56.2, 74.6] (n = 191) |
| spirit-phantom-ward | 60 | 75.0% [57.7, 86.8] (n = 60) |
| spirit-spirit-silence | 67 | 56.7% [40.7, 71.5] (n = 67) |
| time-snare | 671 | 64.8% [59.6, 69.7] (n = 671) |
| undead-deathless | 89 | 71.9% [57.9, 82.6] (n = 89) |
| undead-grave-chill | 77 | 62.3% [46.8, 75.7] (n = 77) |
| undead-raise-the-fallen | 89 | 66.3% [52.0, 78.1] (n = 89) |
| weakening-curse | 686 | 64.1% [59.1, 68.9] (n = 686) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3114 (19.2%); chaotic-battlefield: 3347 (20.6%); heavy-fog: 3283 (20.2%); knights-kingdom: 3188 (19.6%); wind-festival: 3308 (20.4%) |
| Chosen by the previous loser | blood-moon: 2348; chaotic-battlefield: 2541; heavy-fog: 2437; knights-kingdom: 2420; wind-festival: 2494 |
| The chooser wins the duel | 47.7% [46.4, 48.9] (n = 12240) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 33.47, sd 4.96; max 58 |
| Loser's power | mean 27.91, sd 4.42 |
| Margin | mean 5.56, sd 4.31; max 31 |
| Final power quantiles (10/25/50/75/90%) | 24 / 27 / 31 / 34 / 38 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.3% [58.3, 60.3] (n = 11049) |
| strength MODERATE | 47.2% [46.3, 48.2] (n = 12457) |
| strength STRONG | 42.6% [40.9, 44.3] (n = 5466) |
| strength EXCEPTIONAL | 42.0% [39.8, 44.2] (n = 3508) |
| stat total 15 | 38.7% [35.5, 42.1] (n = 1521) |
| stat total 16 | 44.5% [41.6, 47.5] (n = 1987) |
| stat total 17 | 47.1% [42.9, 51.4] (n = 999) |
| stat total 18 | 41.6% [39.7, 43.5] (n = 4467) |
| stat total 19 | 45.3% [44.1, 46.6] (n = 8897) |
| stat total 20 | 52.0% [49.8, 54.2] (n = 3560) |
| stat total 21 | 58.7% [57.6, 59.8] (n = 10165) |
| stat total 22 | 66.0% [61.6, 70.1] (n = 884) |
| submitted stance ATTACK | 55.4% [54.3, 56.5] (n = 10789) |
| submitted stance DEFENSE | 48.9% [47.9, 50.0] (n = 10910) |
| submitted stance SPEED | 45.7% [44.6, 46.7] (n = 10781) |
| Own ability decisive (all fighters) | 12.1% [11.7, 12.6] (n = 32401) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| undead_bone_archer | Undead | WEAK | 21 | 146 | 108 | 87.0% [75.6, 93.6] (n = 108) | 56.2% [44.8, 67.0] (n = 146) | 61.1% [47.8, 73.0] (n = 108) | 9.3% [4.0, 19.9] (n = 108) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 182 | 142 | 75.4% [64.3, 83.8] (n = 142) | 66.5% [56.5, 75.2] (n = 182) | 34.5% [24.6, 46.0] (n = 142) | 8.5% [3.9, 17.2] (n = 142) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 198 | 170 | 75.3% [65.3, 83.1] (n = 170) | 51.5% [42.0, 60.9] (n = 198) | 98.8% [93.6, 99.8] (n = 170) | 16.5% [10.2, 25.5] (n = 170) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 162 | 136 | 72.1% [60.6, 81.2] (n = 136) | 55.6% [44.9, 65.8] (n = 162) | 19.1% [11.5, 30.0] (n = 136) | 2.9% [0.8, 10.1] (n = 136) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 142 | 118 | 72.0% [59.6, 81.8] (n = 118) | 52.1% [40.8, 63.2] (n = 142) | 94.9% [86.1, 98.3] (n = 118) | 17.8% [10.2, 29.2] (n = 118) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 198 | 166 | 71.1% [60.5, 79.8] (n = 166) | 59.6% [49.9, 68.6] (n = 198) | 30.1% [21.4, 40.6] (n = 166) | 0.0% [0.0, 2.3] (n = 166) | high |
| beast_silverback | Beast | MODERATE | 20 | 176 | 150 | 70.0% [59.0, 79.1] (n = 150) | 58.5% [48.1, 68.2] (n = 176) | 31.3% [22.0, 42.4] (n = 150) | 6.7% [2.9, 14.7] (n = 150) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 172 | 144 | 68.8% [57.4, 78.2] (n = 144) | 55.2% [45.0, 65.0] (n = 172) | 21.5% [13.7, 32.2] (n = 144) | 2.1% [0.5, 7.7] (n = 144) | high |
| mech_rivet_trooper | Mech | WEAK | 21 | 156 | 132 | 68.2% [56.2, 78.2] (n = 132) | 61.5% [50.4, 71.6] (n = 156) | 30.3% [20.6, 42.2] (n = 132) | 5.3% [2.0, 13.1] (n = 132) | high |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 208 | 174 | 67.8% [57.7, 76.5] (n = 174) | 59.1% [49.8, 67.9] (n = 208) | 42.5% [32.7, 53.0] (n = 174) | 6.3% [2.9, 13.3] (n = 174) | high |
| undead_restless_shade | Undead | WEAK | 21 | 182 | 148 | 67.6% [56.3, 77.1] (n = 148) | 47.3% [37.4, 57.3] (n = 182) | 71.6% [60.5, 80.6] (n = 148) | 8.1% [3.8, 16.6] (n = 148) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 168 | 130 | 66.9% [54.8, 77.1] (n = 130) | 53.6% [43.2, 63.6] (n = 168) | 20.0% [12.1, 31.3] (n = 130) | 6.9% [2.9, 15.5] (n = 130) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 166 | 148 | 65.5% [54.3, 75.3] (n = 148) | 59.6% [48.9, 69.5] (n = 166) | 38.5% [28.3, 49.8] (n = 148) | 0.0% [0.0, 2.5] (n = 148) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 200 | 154 | 64.3% [53.2, 74.0] (n = 154) | 61.5% [52.0, 70.2] (n = 200) | 35.1% [25.3, 46.2] (n = 154) | 9.1% [4.5, 17.6] (n = 154) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 180 | 139 | 64.0% [52.5, 74.1] (n = 139) | 51.7% [41.9, 61.3] (n = 180) | 60.4% [49.0, 70.8] (n = 139) | 15.8% [9.1, 26.2] (n = 139) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 166 | 136 | 64.0% [52.2, 74.3] (n = 136) | 47.6% [37.2, 58.1] (n = 166) | 98.5% [92.1, 99.7] (n = 136) | 49.3% [37.8, 60.8] (n = 136) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 536 | 437 | 63.8% [57.5, 69.7] (n = 437) | 50.9% [45.2, 56.6] (n = 536) | 70.7% [64.2, 76.5] (n = 437) | 9.4% [6.3, 13.8] (n = 437) | high |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 143 | 63.6% [52.2, 73.7] (n = 143) | 56.5% [46.5, 65.9] (n = 186) | 33.6% [23.8, 45.0] (n = 143) | 12.6% [6.8, 22.2] (n = 143) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 174 | 140 | 63.6% [52.0, 73.8] (n = 140) | 69.0% [58.6, 77.7] (n = 174) | 84.3% [74.0, 91.0] (n = 140) | 12.1% [6.5, 21.6] (n = 140) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 152 | 137 | 63.5% [51.6, 73.9] (n = 137) | 55.3% [44.4, 65.7] (n = 152) | 9.5% [4.6, 18.5] (n = 137) | 0.7% [0.1, 4.0] (n = 137) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 154 | 117 | 63.2% [50.5, 74.4] (n = 117) | 57.1% [46.2, 67.5] (n = 154) | 27.4% [17.6, 39.9] (n = 117) | 7.0% [2.7, 16.6] (n = 115) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 162 | 129 | 62.8% [50.8, 73.4] (n = 129) | 53.1% [42.6, 63.3] (n = 162) | 33.3% [23.1, 45.4] (n = 129) | 7.8% [3.4, 16.9] (n = 129) |  |
| mage_ley_walker | Mage | WEAK | 21 | 188 | 162 | 62.3% [51.6, 72.0] (n = 162) | 50.5% [40.8, 60.3] (n = 188) | 45.7% [35.4, 56.3] (n = 162) | 3.1% [1.0, 9.0] (n = 162) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 208 | 161 | 62.1% [51.4, 71.8] (n = 161) | 49.5% [40.3, 58.8] (n = 208) | 98.8% [93.3, 99.8] (n = 161) | 13.5% [7.8, 22.5] (n = 155) |  |
| beast_wild_boar | Beast | WEAK | 21 | 192 | 142 | 62.0% [50.5, 72.2] (n = 142) | 57.8% [48.0, 67.1] (n = 192) | 14.1% [7.8, 24.0] (n = 142) | 2.8% [0.8, 9.7] (n = 142) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 184 | 156 | 61.5% [50.4, 71.6] (n = 156) | 60.3% [50.3, 69.6] (n = 184) | 21.2% [13.7, 31.2] (n = 156) | 5.1% [2.0, 12.5] (n = 156) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 174 | 119 | 61.3% [48.7, 72.7] (n = 119) | 51.1% [41.0, 61.2] (n = 174) | 88.2% [77.7, 94.2] (n = 119) | 26.1% [16.6, 38.3] (n = 119) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 552 | 456 | 61.0% [54.6, 67.0] (n = 456) | 56.0% [50.3, 61.5] (n = 552) | 23.7% [18.7, 29.6] (n = 456) | 6.6% [4.0, 10.5] (n = 456) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 188 | 148 | 60.8% [49.6, 71.0] (n = 148) | 52.7% [42.8, 62.3] (n = 188) | 6.8% [2.9, 14.9] (n = 148) | 1.4% [0.2, 7.3] (n = 148) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 192 | 158 | 60.8% [49.7, 70.8] (n = 158) | 57.8% [48.0, 67.1] (n = 192) | 21.5% [13.9, 31.8] (n = 158) | 3.8% [1.3, 10.6] (n = 158) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 220 | 185 | 60.5% [50.4, 69.8] (n = 185) | 46.8% [38.0, 55.9] (n = 220) | 32.4% [23.7, 42.6] (n = 185) | 8.6% [4.4, 16.2] (n = 185) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 188 | 153 | 60.1% [49.1, 70.2] (n = 153) | 50.0% [40.2, 59.8] (n = 188) | 17.0% [10.2, 27.0] (n = 153) | 1.3% [0.2, 7.0] (n = 153) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 156 | 120 | 60.0% [47.4, 71.4] (n = 120) | 53.8% [43.1, 64.2] (n = 156) | 43.3% [31.6, 55.9] (n = 120) | 3.3% [0.9, 11.4] (n = 120) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 530 | 417 | 59.5% [52.8, 65.8] (n = 417) | 50.9% [45.1, 56.8] (n = 530) | 76.0% [69.7, 81.4] (n = 417) | 15.3% [11.1, 20.8] (n = 417) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 202 | 171 | 59.1% [48.7, 68.7] (n = 171) | 56.9% [47.4, 65.9] (n = 202) | 31.0% [22.3, 41.3] (n = 171) | 7.0% [3.3, 14.4] (n = 171) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 548 | 433 | 58.9% [52.5, 65.0] (n = 433) | 49.3% [43.7, 54.8] (n = 548) | 18.0% [13.5, 23.7] (n = 433) | 2.3% [1.0, 5.1] (n = 431) |  |
| knight_iron_charger | Knight | WEAK | 21 | 154 | 114 | 58.8% [46.1, 70.4] (n = 114) | 50.6% [39.9, 61.4] (n = 154) | 8.8% [3.8, 18.9] (n = 114) | 1.8% [0.3, 9.3] (n = 114) |  |
| mech_steam_golem | Mech | WEAK | 21 | 176 | 130 | 58.5% [46.4, 69.6] (n = 130) | 59.1% [48.8, 68.7] (n = 176) | 18.5% [10.9, 29.5] (n = 130) | 3.1% [0.8, 10.5] (n = 130) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 582 | 472 | 58.3% [52.0, 64.3] (n = 472) | 49.8% [44.4, 55.2] (n = 582) | 26.7% [21.4, 32.7] (n = 472) | 4.4% [2.5, 7.8] (n = 472) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 196 | 148 | 58.1% [46.7, 68.7] (n = 148) | 60.2% [50.4, 69.2] (n = 196) | 32.4% [22.9, 43.7] (n = 148) | 1.4% [0.2, 7.3] (n = 148) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 136 | 58.1% [46.3, 69.0] (n = 136) | 59.6% [49.1, 69.4] (n = 166) | 39.0% [28.3, 50.8] (n = 136) | 8.1% [3.7, 16.7] (n = 136) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 158 | 124 | 58.1% [45.7, 69.5] (n = 124) | 60.8% [49.7, 70.8] (n = 158) | 96.8% [89.0, 99.1] (n = 124) | 34.7% [24.1, 47.0] (n = 124) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 182 | 159 | 57.9% [47.0, 68.1] (n = 159) | 57.1% [47.1, 66.6] (n = 182) | 26.4% [17.9, 37.1] (n = 159) | 5.0% [2.0, 12.2] (n = 159) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 176 | 140 | 57.9% [46.3, 68.6] (n = 140) | 56.3% [45.9, 66.1] (n = 176) | 32.9% [23.0, 44.5] (n = 140) | 10.0% [4.9, 19.2] (n = 140) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 542 | 437 | 57.7% [51.1, 64.0] (n = 437) | 53.5% [47.8, 59.1] (n = 542) | 29.1% [23.4, 35.5] (n = 437) | 12.2% [8.5, 17.2] (n = 433) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 160 | 137 | 57.7% [46.0, 68.6] (n = 137) | 61.3% [50.6, 70.9] (n = 160) | 35.8% [25.5, 47.6] (n = 137) | 2.9% [0.9, 8.7] (n = 137) |  |
| mech_signal_relay | Mech | WEAK | 21 | 186 | 141 | 57.4% [45.6, 68.5] (n = 141) | 50.0% [40.3, 59.7] (n = 186) | 22.0% [14.0, 32.9] (n = 141) | 1.4% [0.3, 7.6] (n = 141) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 522 | 410 | 57.3% [50.6, 63.8] (n = 410) | 55.2% [49.4, 60.8] (n = 522) | 25.4% [20.0, 31.6] (n = 410) | 5.1% [2.9, 8.9] (n = 410) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 174 | 135 | 57.0% [45.2, 68.1] (n = 135) | 50.0% [39.8, 60.2] (n = 174) | 70.4% [58.6, 79.9] (n = 135) | 11.9% [6.1, 21.7] (n = 135) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 196 | 163 | 56.4% [45.7, 66.6] (n = 163) | 44.9% [35.7, 54.5] (n = 196) | 93.9% [86.4, 97.4] (n = 163) | 35.6% [26.1, 46.3] (n = 163) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 176 | 140 | 56.4% [45.2, 67.0] (n = 140) | 46.6% [36.9, 56.6] (n = 176) | 41.4% [30.5, 53.2] (n = 140) | 7.1% [3.2, 15.1] (n = 140) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 160 | 56.3% [45.4, 66.6] (n = 160) | 52.0% [42.5, 61.4] (n = 198) | 97.5% [91.3, 99.3] (n = 160) | 37.5% [27.9, 48.2] (n = 160) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 182 | 146 | 56.2% [44.9, 66.9] (n = 146) | 52.2% [42.2, 62.0] (n = 182) | 35.6% [25.6, 47.0] (n = 146) | 2.7% [0.8, 9.5] (n = 146) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 142 | 123 | 56.1% [43.7, 67.8] (n = 123) | 51.4% [40.1, 62.6] (n = 142) | 34.1% [23.6, 46.6] (n = 123) | 0.8% [0.1, 4.4] (n = 123) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 168 | 134 | 56.0% [44.2, 67.1] (n = 134) | 59.5% [49.1, 69.2] (n = 168) | 95.5% [87.6, 98.5] (n = 134) | 23.9% [15.4, 35.1] (n = 134) |  |
| demon_night_terror | Demon | MODERATE | 19 | 162 | 131 | 55.7% [43.8, 67.0] (n = 131) | 48.1% [37.7, 58.7] (n = 162) | 45.8% [34.3, 57.7] (n = 131) | 15.3% [8.7, 25.5] (n = 131) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 174 | 142 | 55.6% [44.2, 66.5] (n = 142) | 51.1% [41.0, 61.2] (n = 174) | 40.1% [29.6, 51.6] (n = 142) | 12.0% [6.4, 21.4] (n = 142) |  |
| celestial_choir_herald | Celestial | MODERATE | 19 | 178 | 153 | 55.6% [44.6, 66.0] (n = 153) | 53.4% [43.3, 63.2] (n = 178) | 79.1% [68.7, 86.7] (n = 153) | 19.6% [12.4, 29.5] (n = 153) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 146 | 108 | 55.6% [42.6, 67.8] (n = 108) | 47.3% [36.4, 58.3] (n = 146) | 92.6% [82.4, 97.1] (n = 108) | 10.2% [4.7, 20.7] (n = 108) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 190 | 159 | 55.3% [44.3, 65.9] (n = 159) | 51.1% [41.3, 60.7] (n = 190) | 26.4% [17.9, 37.1] (n = 159) | 5.7% [2.4, 12.8] (n = 159) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 174 | 141 | 55.3% [43.9, 66.2] (n = 141) | 48.9% [38.8, 59.0] (n = 174) | 24.1% [15.7, 35.1] (n = 141) | 1.4% [0.3, 7.6] (n = 141) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 178 | 147 | 55.1% [43.8, 65.9] (n = 147) | 47.8% [38.1, 57.6] (n = 178) | 98.0% [92.4, 99.5] (n = 147) | 13.6% [7.6, 23.3] (n = 147) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 176 | 134 | 54.5% [43.0, 65.5] (n = 134) | 57.4% [47.3, 66.9] (n = 176) | 58.2% [46.5, 69.1] (n = 134) | 23.9% [15.4, 35.1] (n = 134) |  |
| mage_battle_mage | Mage | WEAK | 21 | 168 | 138 | 54.3% [42.8, 65.5] (n = 138) | 51.2% [40.8, 61.5] (n = 168) | 34.8% [24.8, 46.4] (n = 138) | 2.9% [0.8, 10.0] (n = 138) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 176 | 137 | 54.0% [42.5, 65.1] (n = 137) | 55.7% [45.4, 65.5] (n = 176) | 13.1% [7.1, 23.1] (n = 137) | 3.6% [1.2, 10.5] (n = 137) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 170 | 139 | 54.0% [42.5, 65.0] (n = 139) | 57.6% [47.2, 67.5] (n = 170) | 94.2% [86.1, 97.7] (n = 139) | 21.6% [13.6, 32.4] (n = 139) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 528 | 411 | 53.8% [47.0, 60.4] (n = 411) | 50.2% [44.5, 55.9] (n = 528) | 16.3% [12.0, 21.8] (n = 411) | 1.5% [0.5, 4.2] (n = 411) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 184 | 147 | 53.7% [42.3, 64.8] (n = 147) | 56.0% [46.0, 65.5] (n = 184) | 26.5% [17.9, 37.5] (n = 147) | 7.5% [3.4, 15.6] (n = 147) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 190 | 149 | 53.7% [42.6, 64.4] (n = 149) | 48.4% [38.7, 58.2] (n = 190) | 75.2% [64.4, 83.5] (n = 149) | 18.8% [11.6, 28.9] (n = 149) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 148 | 128 | 53.1% [41.3, 64.7] (n = 128) | 56.1% [44.8, 66.7] (n = 148) | 26.6% [17.3, 38.5] (n = 128) | 3.1% [0.9, 10.7] (n = 128) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 184 | 146 | 52.7% [41.3, 63.9] (n = 146) | 52.7% [43.0, 62.2] (n = 184) | 98.6% [92.6, 99.8] (n = 146) | 45.0% [34.2, 56.3] (n = 140) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 184 | 154 | 52.6% [41.7, 63.3] (n = 154) | 50.0% [40.0, 60.0] (n = 184) | 97.4% [91.0, 99.3] (n = 154) | 42.2% [31.9, 53.3] (n = 154) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 164 | 134 | 52.2% [40.5, 63.8] (n = 134) | 46.3% [36.1, 56.9] (n = 164) | 17.9% [10.6, 28.8] (n = 134) | 2.2% [0.6, 8.2] (n = 134) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 176 | 140 | 52.1% [40.9, 63.2] (n = 140) | 57.4% [47.4, 66.8] (n = 176) | 52.9% [41.2, 64.2] (n = 140) | 13.6% [7.6, 23.2] (n = 140) |  |
| beast_den_mother | Beast | MODERATE | 20 | 206 | 169 | 52.1% [41.5, 62.4] (n = 169) | 59.2% [49.8, 68.1] (n = 206) | 37.9% [28.2, 48.6] (n = 169) | 1.2% [0.2, 6.6] (n = 165) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 180 | 146 | 52.1% [40.8, 63.1] (n = 146) | 49.4% [39.4, 59.5] (n = 180) | 28.1% [19.1, 39.2] (n = 146) | 11.0% [5.8, 19.8] (n = 146) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 172 | 141 | 51.8% [40.5, 62.9] (n = 141) | 51.7% [41.6, 61.7] (n = 172) | 100.0% [97.3, 100.0] (n = 141) | 15.6% [9.2, 25.2] (n = 141) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 178 | 145 | 51.7% [40.6, 62.7] (n = 145) | 46.1% [36.3, 56.1] (n = 178) | 43.4% [32.7, 54.8] (n = 145) | 5.5% [2.2, 13.3] (n = 145) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 166 | 128 | 51.6% [39.7, 63.2] (n = 128) | 56.0% [45.5, 66.0] (n = 166) | 26.6% [17.4, 38.3] (n = 128) | 1.6% [0.3, 8.3] (n = 128) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 190 | 161 | 51.6% [41.0, 62.0] (n = 161) | 53.2% [43.2, 62.8] (n = 190) | 97.5% [91.4, 99.3] (n = 161) | 37.9% [28.2, 48.6] (n = 161) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 192 | 144 | 51.4% [40.3, 62.4] (n = 144) | 53.1% [43.4, 62.6] (n = 192) | 91.7% [83.0, 96.1] (n = 144) | 27.1% [18.4, 38.0] (n = 144) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 194 | 156 | 51.3% [40.5, 61.9] (n = 156) | 44.3% [35.2, 53.8] (n = 194) | 53.2% [42.0, 64.1] (n = 156) | 10.3% [5.3, 19.0] (n = 156) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 200 | 160 | 51.2% [40.9, 61.5] (n = 160) | 44.5% [35.4, 54.0] (n = 200) | 35.6% [26.0, 46.6] (n = 160) | 1.9% [0.5, 7.0] (n = 160) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 180 | 162 | 51.2% [40.7, 61.6] (n = 162) | 48.9% [39.0, 58.8] (n = 180) | 28.4% [19.7, 39.0] (n = 162) | 10.5% [5.6, 18.9] (n = 162) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 174 | 147 | 51.0% [40.1, 61.9] (n = 147) | 50.6% [40.5, 60.6] (n = 174) | 36.7% [26.8, 48.0] (n = 147) | 4.1% [1.4, 11.3] (n = 147) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 180 | 151 | 51.0% [40.1, 61.8] (n = 151) | 48.3% [38.4, 58.3] (n = 180) | 60.3% [48.8, 70.7] (n = 151) | 8.6% [4.2, 16.9] (n = 151) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 204 | 157 | 51.0% [40.0, 61.8] (n = 157) | 57.4% [47.8, 66.4] (n = 204) | 40.8% [30.7, 51.6] (n = 157) | 11.5% [6.3, 20.1] (n = 157) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 224 | 191 | 50.8% [41.0, 60.5] (n = 191) | 51.3% [42.4, 60.2] (n = 224) | 95.8% [89.7, 98.4] (n = 191) | 8.9% [4.9, 15.6] (n = 191) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 170 | 138 | 50.7% [39.2, 62.2] (n = 138) | 47.6% [37.5, 58.0] (n = 170) | 97.1% [90.0, 99.2] (n = 138) | 28.3% [19.1, 39.7] (n = 138) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 562 | 469 | 50.5% [44.3, 56.7] (n = 469) | 51.1% [45.5, 56.6] (n = 562) | 98.3% [95.7, 99.3] (n = 469) | 18.0% [13.6, 23.5] (n = 467) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 152 | 117 | 50.4% [38.1, 62.7] (n = 117) | 52.0% [41.3, 62.5] (n = 152) | 98.3% [90.9, 99.7] (n = 117) | 29.9% [19.8, 42.4] (n = 117) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 184 | 149 | 50.3% [39.5, 61.1] (n = 149) | 48.9% [39.2, 58.8] (n = 184) | 94.6% [87.0, 97.9] (n = 149) | 13.4% [7.5, 23.0] (n = 149) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 158 | 130 | 50.0% [38.6, 61.4] (n = 130) | 42.4% [32.4, 53.1] (n = 158) | 90.8% [81.3, 95.7] (n = 130) | 13.8% [7.8, 23.5] (n = 130) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 542 | 472 | 49.8% [43.5, 56.1] (n = 472) | 47.2% [41.7, 52.8] (n = 542) | 96.8% [93.8, 98.4] (n = 472) | 17.7% [13.5, 22.8] (n = 470) |  |
| beast_cave_bear | Beast | WEAK | 21 | 222 | 175 | 49.7% [39.8, 59.7] (n = 175) | 57.7% [48.6, 66.2] (n = 222) | 26.9% [18.7, 37.0] (n = 175) | 3.4% [1.2, 9.6] (n = 175) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 168 | 151 | 49.7% [39.0, 60.4] (n = 151) | 41.7% [31.9, 52.1] (n = 168) | 2.6% [0.7, 9.2] (n = 151) | 1.3% [0.2, 7.1] (n = 151) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 138 | 107 | 49.5% [36.7, 62.5] (n = 107) | 51.4% [40.3, 62.5] (n = 138) | 94.4% [84.7, 98.1] (n = 107) | 12.1% [6.0, 23.0] (n = 107) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 194 | 154 | 49.4% [38.5, 60.3] (n = 154) | 50.0% [40.3, 59.7] (n = 194) | 100.0% [97.6, 100.0] (n = 154) | 27.3% [18.6, 38.1] (n = 154) |  |
| mech_assimilator | Mech | STRONG | 18 | 186 | 136 | 49.3% [38.1, 60.5] (n = 136) | 54.8% [45.2, 64.2] (n = 186) | 70.6% [58.4, 80.4] (n = 136) | 25.0% [16.4, 36.2] (n = 136) |  |
| undead_revenant | Undead | MODERATE | 19 | 164 | 130 | 49.2% [37.6, 60.9] (n = 130) | 49.4% [39.3, 59.6] (n = 164) | 17.7% [10.3, 28.6] (n = 130) | 6.9% [2.9, 15.5] (n = 130) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 556 | 444 | 49.1% [42.7, 55.5] (n = 444) | 47.7% [42.1, 53.3] (n = 556) | 37.2% [31.1, 43.7] (n = 444) | 2.5% [1.1, 5.4] (n = 444) |  |
| undead_grave_digger | Undead | WEAK | 21 | 186 | 153 | 49.0% [38.4, 59.7] (n = 153) | 48.4% [38.7, 58.2] (n = 186) | 34.6% [25.0, 45.8] (n = 153) | 6.5% [2.8, 14.4] (n = 153) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 590 | 496 | 48.6% [42.7, 54.5] (n = 496) | 48.3% [42.9, 53.7] (n = 590) | 96.4% [93.2, 98.1] (n = 496) | 21.4% [16.9, 26.6] (n = 496) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 184 | 140 | 48.6% [37.1, 60.2] (n = 140) | 46.7% [37.1, 56.6] (n = 184) | 100.0% [97.3, 100.0] (n = 140) | 11.6% [6.0, 21.3] (n = 138) |  |
| mech_logic_core | Mech | MODERATE | 20 | 538 | 443 | 48.5% [42.2, 55.0] (n = 443) | 43.3% [37.7, 49.0] (n = 538) | 51.2% [44.6, 57.9] (n = 443) | 11.3% [7.8, 16.1] (n = 443) |  |
| mech_gear_scout | Mech | WEAK | 21 | 582 | 478 | 48.3% [42.2, 54.5] (n = 478) | 45.9% [40.5, 51.3] (n = 582) | 33.3% [27.6, 39.5] (n = 478) | 5.9% [3.6, 9.5] (n = 478) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 188 | 153 | 47.7% [37.0, 58.7] (n = 153) | 47.3% [37.6, 57.3] (n = 188) | 52.9% [41.9, 63.7] (n = 153) | 13.1% [7.3, 22.4] (n = 153) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 544 | 464 | 47.4% [41.2, 53.7] (n = 464) | 46.7% [41.1, 52.3] (n = 544) | 30.6% [25.0, 36.9] (n = 464) | 12.9% [9.2, 17.9] (n = 464) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 178 | 135 | 47.4% [36.1, 59.0] (n = 135) | 53.4% [43.3, 63.2] (n = 178) | 54.8% [43.0, 66.1] (n = 135) | 10.4% [5.1, 19.9] (n = 135) |  |
| demon_soul_taker | Demon | STRONG | 18 | 216 | 182 | 47.3% [37.4, 57.3] (n = 182) | 45.8% [37.0, 54.9] (n = 216) | 93.4% [86.4, 96.9] (n = 182) | 18.1% [11.7, 27.0] (n = 182) |  |
| undead_banshee | Undead | STRONG | 18 | 178 | 142 | 47.2% [36.2, 58.4] (n = 142) | 44.9% [35.2, 55.0] (n = 178) | 95.8% [88.3, 98.6] (n = 142) | 22.5% [14.5, 33.2] (n = 142) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 156 | 123 | 47.2% [35.4, 59.2] (n = 123) | 55.1% [44.1, 65.7] (n = 156) | 34.1% [23.7, 46.5] (n = 123) | 12.2% [6.3, 22.4] (n = 123) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 148 | 123 | 47.2% [35.3, 59.3] (n = 123) | 48.0% [37.2, 59.0] (n = 148) | 88.6% [78.3, 94.4] (n = 123) | 22.8% [14.2, 34.4] (n = 123) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 540 | 448 | 47.1% [40.8, 53.4] (n = 448) | 47.2% [41.5, 53.0] (n = 540) | 37.1% [31.1, 43.5] (n = 448) | 12.4% [8.8, 17.3] (n = 442) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 160 | 122 | 46.7% [34.8, 59.0] (n = 122) | 50.6% [40.0, 61.2] (n = 160) | 44.3% [32.6, 56.6] (n = 122) | 6.6% [2.6, 15.7] (n = 122) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 142 | 46.5% [35.5, 57.8] (n = 142) | 53.6% [43.2, 63.6] (n = 168) | 100.0% [97.4, 100.0] (n = 142) | 28.2% [19.1, 39.4] (n = 142) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 220 | 155 | 46.5% [35.9, 57.3] (n = 155) | 47.7% [38.7, 56.9] (n = 220) | 31.0% [21.8, 41.9] (n = 155) | 11.6% [6.2, 20.6] (n = 155) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 162 | 134 | 46.3% [34.9, 58.1] (n = 134) | 38.3% [28.4, 49.2] (n = 162) | 41.8% [30.7, 53.7] (n = 134) | 13.4% [7.2, 23.6] (n = 134) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 184 | 147 | 46.3% [35.6, 57.3] (n = 147) | 42.9% [33.5, 53.0] (n = 184) | 100.0% [97.5, 100.0] (n = 147) | 29.4% [20.3, 40.4] (n = 143) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 137 | 46.0% [34.7, 57.7] (n = 137) | 53.2% [43.2, 63.0] (n = 188) | 98.5% [92.2, 99.7] (n = 137) | 35.0% [24.9, 46.7] (n = 137) |  |
| mage_storm_caller | Mage | STRONG | 18 | 160 | 124 | 46.0% [34.2, 58.2] (n = 124) | 50.0% [39.7, 60.3] (n = 160) | 96.8% [89.2, 99.1] (n = 124) | 18.5% [11.2, 29.2] (n = 124) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 168 | 135 | 45.9% [34.7, 57.6] (n = 135) | 51.8% [41.4, 62.0] (n = 168) | 77.8% [66.8, 85.9] (n = 135) | 18.5% [11.3, 28.9] (n = 135) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 183 | 44.3% [34.7, 54.3] (n = 183) | 46.1% [36.9, 55.5] (n = 204) | 96.7% [90.8, 98.9] (n = 183) | 30.1% [21.6, 40.1] (n = 183) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 156 | 134 | 44.0% [33.0, 55.7] (n = 134) | 38.5% [28.6, 49.4] (n = 156) | 20.9% [12.8, 32.1] (n = 134) | 6.0% [2.3, 14.4] (n = 134) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 174 | 142 | 43.7% [32.8, 55.2] (n = 142) | 47.1% [37.3, 57.2] (n = 174) | 40.8% [30.2, 52.4] (n = 142) | 15.5% [8.9, 25.7] (n = 142) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 160 | 138 | 43.5% [32.6, 55.0] (n = 138) | 41.3% [31.2, 52.1] (n = 160) | 92.8% [84.1, 96.9] (n = 138) | 8.7% [4.2, 17.2] (n = 138) |  |
| undead_grave_warden | Undead | STRONG | 18 | 142 | 104 | 43.3% [30.8, 56.6] (n = 104) | 42.3% [31.7, 53.5] (n = 142) | 94.2% [84.4, 98.0] (n = 104) | 16.3% [9.0, 27.9] (n = 104) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 141 | 43.3% [32.4, 54.9] (n = 141) | 51.7% [41.5, 61.7] (n = 180) | 98.6% [92.4, 99.7] (n = 141) | 30.5% [21.0, 42.0] (n = 141) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 610 | 511 | 43.2% [37.4, 49.3] (n = 511) | 45.2% [40.1, 50.5] (n = 610) | 88.5% [83.8, 91.9] (n = 511) | 15.3% [11.5, 20.1] (n = 511) |  |
| mech_power_converter | Mech | MODERATE | 19 | 188 | 158 | 43.0% [33.1, 53.5] (n = 158) | 49.5% [40.2, 58.8] (n = 188) | 36.1% [26.8, 46.5] (n = 158) | 5.1% [2.0, 12.2] (n = 158) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 552 | 463 | 43.0% [36.9, 49.3] (n = 463) | 50.4% [44.7, 56.0] (n = 552) | 39.1% [33.0, 45.5] (n = 463) | 10.4% [7.1, 14.8] (n = 463) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 182 | 142 | 43.0% [32.3, 54.3] (n = 142) | 54.4% [44.5, 64.0] (n = 182) | 34.5% [24.5, 46.1] (n = 142) | 16.9% [9.9, 27.3] (n = 142) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 198 | 168 | 42.9% [32.9, 53.4] (n = 168) | 55.1% [45.5, 64.2] (n = 198) | 11.9% [6.6, 20.5] (n = 168) | 3.0% [1.0, 8.7] (n = 168) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 186 | 157 | 42.7% [32.4, 53.6] (n = 157) | 45.2% [35.5, 55.2] (n = 186) | 35.7% [26.0, 46.7] (n = 157) | 7.6% [3.5, 15.7] (n = 157) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 176 | 148 | 42.6% [32.0, 53.8] (n = 148) | 51.1% [41.0, 61.2] (n = 176) | 74.3% [63.3, 82.9] (n = 148) | 14.2% [8.1, 23.8] (n = 148) |  |
| undead_ghoul | Undead | MODERATE | 19 | 180 | 148 | 42.6% [32.0, 53.8] (n = 148) | 46.7% [36.7, 56.9] (n = 180) | 98.6% [92.7, 99.8] (n = 148) | 9.5% [4.8, 17.8] (n = 148) |  |
| mage_chronomancer | Mage | STRONG | 17 | 178 | 147 | 42.2% [31.7, 53.4] (n = 147) | 43.8% [34.2, 53.9] (n = 178) | 97.3% [90.6, 99.3] (n = 147) | 19.0% [11.8, 29.2] (n = 147) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 190 | 140 | 42.1% [31.4, 53.7] (n = 140) | 45.3% [35.8, 55.1] (n = 190) | 30.7% [21.2, 42.2] (n = 140) | 11.4% [5.9, 21.0] (n = 140) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 186 | 164 | 42.1% [32.1, 52.8] (n = 164) | 48.4% [38.5, 58.4] (n = 186) | 98.8% [93.4, 99.8] (n = 164) | 15.2% [9.1, 24.4] (n = 164) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 182 | 145 | 42.1% [31.7, 53.1] (n = 145) | 52.2% [42.3, 61.9] (n = 182) | 32.4% [23.0, 43.5] (n = 145) | 2.8% [0.8, 9.5] (n = 145) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 188 | 155 | 41.9% [31.7, 53.0] (n = 155) | 50.5% [40.8, 60.3] (n = 188) | 100.0% [97.6, 100.0] (n = 155) | 21.3% [13.7, 31.5] (n = 155) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 168 | 130 | 41.5% [30.5, 53.5] (n = 130) | 41.1% [31.3, 51.6] (n = 168) | 33.8% [23.7, 45.8] (n = 130) | 6.2% [2.4, 14.8] (n = 130) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 136 | 41.2% [30.3, 53.0] (n = 136) | 44.0% [34.0, 54.5] (n = 166) | 97.1% [89.9, 99.2] (n = 136) | 28.7% [19.4, 40.2] (n = 136) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 168 | 148 | 40.5% [30.1, 51.9] (n = 148) | 46.4% [36.3, 56.9] (n = 168) | 29.7% [20.5, 40.9] (n = 148) | 8.1% [3.8, 16.6] (n = 148) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 192 | 153 | 40.5% [30.4, 51.5] (n = 153) | 55.2% [45.5, 64.6] (n = 192) | 98.7% [93.0, 99.8] (n = 153) | 13.1% [7.5, 21.8] (n = 153) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 182 | 153 | 40.5% [30.4, 51.5] (n = 153) | 47.3% [37.5, 57.2] (n = 182) | 90.8% [82.3, 95.5] (n = 153) | 22.2% [14.5, 32.4] (n = 153) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 156 | 121 | 40.5% [29.2, 52.9] (n = 121) | 39.1% [29.1, 50.1] (n = 156) | 96.7% [88.7, 99.1] (n = 121) | 36.4% [25.6, 48.6] (n = 121) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 176 | 146 | 40.4% [30.0, 51.7] (n = 146) | 40.3% [30.9, 50.6] (n = 176) | 26.0% [17.3, 37.1] (n = 146) | 5.5% [2.2, 13.3] (n = 146) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 156 | 134 | 40.3% [29.5, 52.1] (n = 134) | 57.7% [46.9, 67.8] (n = 156) | 26.9% [17.7, 38.6] (n = 134) | 3.0% [0.8, 10.3] (n = 133) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 194 | 150 | 39.3% [29.1, 50.6] (n = 150) | 49.5% [39.8, 59.2] (n = 194) | 12.7% [7.0, 21.9] (n = 150) | 2.7% [0.7, 9.2] (n = 150) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 220 | 176 | 39.2% [29.8, 49.5] (n = 176) | 50.5% [41.5, 59.3] (n = 220) | 38.6% [29.2, 49.0] (n = 176) | 4.0% [1.5, 10.0] (n = 176) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 518 | 421 | 39.2% [33.0, 45.8] (n = 421) | 42.9% [37.2, 48.7] (n = 518) | 70.5% [63.9, 76.4] (n = 421) | 14.3% [10.2, 19.5] (n = 421) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 176 | 143 | 39.2% [29.2, 50.1] (n = 143) | 49.4% [39.7, 59.2] (n = 176) | 97.9% [92.2, 99.5] (n = 143) | 25.9% [17.5, 36.4] (n = 143) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 164 | 138 | 39.1% [28.6, 50.8] (n = 138) | 45.7% [35.6, 56.3] (n = 164) | 98.6% [92.2, 99.7] (n = 138) | 11.6% [6.1, 20.9] (n = 138) |  |
| undead_wraith | Undead | MODERATE | 19 | 170 | 137 | 38.7% [28.1, 50.5] (n = 137) | 45.9% [35.8, 56.3] (n = 170) | 42.3% [31.4, 54.1] (n = 137) | 8.8% [4.1, 17.8] (n = 137) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 132 | 38.6% [27.9, 50.6] (n = 132) | 53.6% [43.2, 63.6] (n = 168) | 100.0% [97.2, 100.0] (n = 132) | 1.6% [0.3, 8.5] (n = 126) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 178 | 149 | 38.3% [28.4, 49.2] (n = 149) | 47.8% [37.8, 57.8] (n = 178) | 100.0% [97.5, 100.0] (n = 149) | 12.4% [6.8, 21.6] (n = 145) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 176 | 136 | 38.2% [27.6, 50.1] (n = 136) | 54.5% [44.2, 64.5] (n = 176) | 26.5% [17.4, 38.0] (n = 136) | 5.9% [2.3, 14.2] (n = 136) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 182 | 152 | 38.2% [28.0, 49.5] (n = 152) | 51.6% [42.0, 61.2] (n = 182) | 28.9% [20.1, 39.8] (n = 152) | 5.9% [2.5, 13.3] (n = 152) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 202 | 168 | 38.1% [28.4, 48.8] (n = 168) | 48.0% [38.7, 57.5] (n = 202) | 96.4% [90.1, 98.8] (n = 168) | 13.8% [7.8, 23.0] (n = 160) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 192 | 155 | 38.1% [28.2, 49.0] (n = 155) | 47.4% [38.0, 56.9] (n = 192) | 91.0% [82.5, 95.6] (n = 155) | 28.8% [19.8, 39.8] (n = 153) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 166 | 142 | 38.0% [27.6, 49.7] (n = 142) | 45.2% [35.1, 55.7] (n = 166) | 39.4% [28.9, 51.1] (n = 142) | 2.8% [0.8, 9.7] (n = 142) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 162 | 128 | 37.5% [26.6, 49.9] (n = 128) | 38.3% [28.7, 48.9] (n = 162) | 98.4% [91.7, 99.7] (n = 128) | 17.2% [9.9, 28.1] (n = 128) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 204 | 161 | 37.3% [27.9, 47.7] (n = 161) | 51.0% [41.9, 60.0] (n = 204) | 20.5% [13.1, 30.6] (n = 161) | 3.1% [1.0, 9.0] (n = 161) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 202 | 178 | 37.1% [27.8, 47.4] (n = 178) | 54.0% [44.5, 63.1] (n = 202) | 31.5% [22.8, 41.6] (n = 178) | 11.2% [6.2, 19.5] (n = 178) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 184 | 146 | 37.0% [26.9, 48.4] (n = 146) | 44.6% [34.9, 54.6] (n = 184) | 22.6% [14.6, 33.4] (n = 146) | 2.8% [0.8, 9.6] (n = 144) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 152 | 36.8% [26.9, 48.0] (n = 152) | 44.9% [35.6, 54.6] (n = 196) | 100.0% [97.5, 100.0] (n = 152) | 17.8% [10.8, 27.7] (n = 152) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 127 | 36.2% [25.7, 48.3] (n = 127) | 50.6% [40.2, 61.0] (n = 170) | 17.3% [10.0, 28.4] (n = 127) | 4.7% [1.6, 13.0] (n = 127) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 150 | 36.0% [26.3, 47.0] (n = 150) | 49.5% [39.9, 59.1] (n = 192) | 100.0% [97.5, 100.0] (n = 150) | 26.7% [18.2, 37.3] (n = 150) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 626 | 535 | 34.8% [29.5, 40.5] (n = 535) | 41.1% [36.0, 46.3] (n = 626) | 100.0% [99.3, 100.0] (n = 535) | 14.0% [10.5, 18.5] (n = 535) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 174 | 135 | 33.3% [23.5, 44.9] (n = 135) | 43.7% [34.0, 53.9] (n = 174) | 97.0% [89.8, 99.2] (n = 135) | 42.9% [31.9, 54.5] (n = 133) | low |
| mech_siege_frame | Mech | STRONG | 18 | 532 | 421 | 33.3% [27.3, 39.7] (n = 421) | 42.5% [36.9, 48.3] (n = 532) | 67.7% [61.2, 73.6] (n = 421) | 13.5% [9.6, 18.7] (n = 421) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 184 | 162 | 31.5% [22.4, 42.2] (n = 162) | 40.2% [30.9, 50.3] (n = 184) | 17.3% [10.6, 26.9] (n = 162) | 3.7% [1.3, 10.3] (n = 162) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 158 | 118 | 31.4% [21.4, 43.4] (n = 118) | 41.8% [31.8, 52.5] (n = 158) | 100.0% [96.8, 100.0] (n = 118) | 22.9% [14.4, 34.3] (n = 118) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 162 | 137 | 29.2% [19.9, 40.7] (n = 137) | 56.8% [46.2, 66.8] (n = 162) | 36.5% [26.0, 48.4] (n = 137) | 12.4% [6.6, 22.1] (n = 137) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 157 | 24.8% [16.6, 35.4] (n = 157) | 43.4% [34.1, 53.1] (n = 196) | 100.0% [97.6, 100.0] (n = 157) | 22.9% [15.1, 33.2] (n = 157) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 174 | 141 | 24.8% [16.4, 35.8] (n = 141) | 41.4% [31.7, 51.8] (n = 174) | 38.3% [28.0, 49.8] (n = 141) | 2.8% [0.8, 9.8] (n = 141) | low |
| mage_alchemist | Mage | STRONG | 18 | 184 | 148 | 23.6% [15.6, 34.2] (n = 148) | 48.4% [38.8, 58.1] (n = 184) | 92.6% [84.6, 96.6] (n = 148) | 11.5% [6.1, 20.6] (n = 148) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 178 | 141 | 16.3% [9.5, 26.5] (n = 141) | 34.3% [25.5, 44.3] (n = 178) | 22.7% [14.5, 33.7] (n = 141) | 8.5% [4.0, 17.3] (n = 141) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 163 | 14.1% [8.2, 23.2] (n = 163) | 35.4% [26.7, 45.3] (n = 192) | 100.0% [97.7, 100.0] (n = 163) | 6.0% [2.6, 13.6] (n = 149) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1008 | 58.4% [54.2, 62.5] (n = 1008) | 18.6% [15.6, 22.1] (n = 1004) |
| beast-feral-rage | Beast | 80 | 72.5% [57.2, 83.9] (n = 80) | 25.0% [14.2, 40.2] (n = 80) |
| beast-pack-call | Beast | 92 | 67.4% [53.3, 78.9] (n = 92) | 19.6% [10.6, 33.3] (n = 92) |
| beast-savage-bite | Beast | 80 | 60.0% [44.6, 73.7] (n = 80) | 18.8% [9.7, 33.0] (n = 80) |
| celestial-divine-blessing | Celestial | 91 | 76.9% [63.0, 86.7] (n = 91) | 23.1% [13.6, 36.4] (n = 91) |
| celestial-last-light | Celestial | 58 | 72.4% [54.3, 85.3] (n = 58) | 19.0% [8.9, 35.9] (n = 58) |
| celestial-purify | Celestial | 249 | 61.4% [52.8, 69.4] (n = 249) | 16.5% [11.1, 23.7] (n = 249) |
| demon-blood-pact | Demon | 85 | 71.8% [56.9, 83.0] (n = 85) | 23.5% [13.3, 38.1] (n = 85) |
| demon-damnation | Demon | 88 | 59.1% [44.7, 72.0] (n = 88) | 16.7% [8.6, 29.9] (n = 84) |
| demon-hex-of-ruin | Demon | 89 | 85.4% [72.6, 92.8] (n = 89) | 28.1% [17.2, 42.4] (n = 89) |
| dragon-dragonfire | Dragon | 247 | 57.9% [49.0, 66.3] (n = 247) | 21.1% [14.9, 28.9] (n = 247) |
| dragon-dragonscale | Dragon | 76 | 71.1% [55.7, 82.7] (n = 76) | 34.2% [21.1, 50.3] (n = 76) |
| dragon-tyrants-roar | Dragon | 101 | 67.3% [53.9, 78.4] (n = 101) | 19.8% [11.1, 32.8] (n = 101) |
| flame-blade | universal | 1008 | 64.9% [60.6, 68.9] (n = 1008) | 23.3% [19.8, 27.2] (n = 1008) |
| iron-fortress | universal | 984 | 69.7% [65.6, 73.5] (n = 984) | 23.5% [20.1, 27.2] (n = 984) |
| knight-aegis | Knight | 75 | 62.7% [46.7, 76.3] (n = 75) | 16.9% [8.0, 32.3] (n = 71) |
| knight-hold-the-line | Knight | 88 | 72.7% [58.6, 83.4] (n = 88) | 11.6% [5.3, 23.6] (n = 86) |
| knight-rally-banner | Knight | 83 | 71.1% [56.0, 82.6] (n = 83) | 31.3% [19.5, 46.2] (n = 83) |
| lightning-dash | universal | 685 | 66.1% [61.1, 70.9] (n = 685) | 20.7% [16.9, 25.1] (n = 685) |
| mage-arcane-surge | Mage | 112 | 65.2% [52.2, 76.3] (n = 112) | 27.7% [17.7, 40.4] (n = 112) |
| mage-counterspell | Mage | 55 | 49.1% [32.3, 66.1] (n = 55) | 14.5% [6.2, 30.4] (n = 55) |
| mage-transmutation | Mage | 59 | 33.9% [20.0, 51.2] (n = 59) | 15.3% [6.6, 31.4] (n = 59) |
| mech-adaptive-shift | Mech | 224 | 42.9% [34.0, 52.3] (n = 224) | 16.1% [10.5, 23.8] (n = 224) |
| mech-countermeasure | Mech | 97 | 53.6% [40.3, 66.4] (n = 97) | 26.8% [16.9, 39.7] (n = 97) |
| mech-overclock | Mech | 82 | 51.2% [36.8, 65.4] (n = 82) | 6.1% [2.0, 17.0] (n = 82) |
| mirror-curse | universal | 707 | 42.4% [37.6, 47.4] (n = 707) | 9.4% [6.8, 12.7] (n = 705) |
| ninja-assassins-mark | Ninja | 66 | 63.6% [47.2, 77.4] (n = 66) | 22.7% [11.9, 39.0] (n = 66) |
| ninja-shadow-feint | Ninja | 73 | 45.2% [30.5, 60.8] (n = 73) | 38.4% [24.4, 54.5] (n = 73) |
| ninja-smoke-screen | Ninja | 66 | 72.7% [55.8, 84.9] (n = 66) | 31.8% [19.2, 47.9] (n = 66) |
| pirate-broadside | Pirate | 77 | 70.1% [54.5, 82.1] (n = 77) | 20.8% [10.9, 35.9] (n = 77) |
| pirate-plunder | Pirate | 70 | 58.6% [42.4, 73.1] (n = 70) | 31.4% [18.9, 47.4] (n = 70) |
| pirate-victory-rum | Pirate | 60 | 68.3% [50.8, 81.9] (n = 60) | 15.0% [6.5, 31.0] (n = 60) |
| samurai-focused-strike | Samurai | 66 | 69.7% [52.7, 82.6] (n = 66) | 18.2% [8.6, 34.4] (n = 66) |
| samurai-perfect-parry | Samurai | 78 | 69.2% [53.6, 81.4] (n = 78) | 23.1% [12.6, 38.3] (n = 78) |
| samurai-unwavering-blade | Samurai | 76 | 63.2% [47.3, 76.6] (n = 76) | 22.9% [12.1, 39.0] (n = 70) |
| spell-shield | universal | 1029 | 46.2% [42.1, 50.3] (n = 1029) | 4.5% [3.0, 6.6] (n = 1007) |
| spirit-mind-fog | Spirit | 191 | 66.0% [56.2, 74.6] (n = 191) | 29.8% [21.6, 39.6] (n = 191) |
| spirit-phantom-ward | Spirit | 60 | 75.0% [57.7, 86.8] (n = 60) | 24.1% [12.6, 41.2] (n = 58) |
| spirit-spirit-silence | Spirit | 67 | 56.7% [40.7, 71.5] (n = 67) | 27.1% [14.4, 45.0] (n = 59) |
| time-snare | universal | 671 | 64.8% [59.6, 69.7] (n = 671) | 20.4% [16.6, 24.9] (n = 671) |
| undead-deathless | Undead | 89 | 71.9% [57.9, 82.6] (n = 89) | 19.5% [10.8, 32.7] (n = 87) |
| undead-grave-chill | Undead | 77 | 62.3% [46.8, 75.7] (n = 77) | 14.3% [6.6, 28.1] (n = 77) |
| undead-raise-the-fallen | Undead | 89 | 66.3% [52.0, 78.1] (n = 89) | 21.3% [12.2, 34.6] (n = 89) |
| weakening-curse | universal | 686 | 64.1% [59.1, 68.9] (n = 686) | 22.2% [18.2, 26.7] (n = 686) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16009 |
| Duels per set | 3: 1263 (31.6%); 4: 1465 (36.6%); 5: 1272 (31.8%) |
| Seat 1 wins the set | 50.0% [49.6, 50.3] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 16009) |
| Initial marker holder wins the set | 50.4% [50.1, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.7% [50.5, 50.9] (n = 16009) |
| Tie-breaks | FINAL_SPEED: 887 (5.5%); NONE: 14891 (93.0%); PRIORITY_MARKER: 231 (1.4%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3006 | 2554 | 55.2% [52.4, 57.9] (n = 2554) |
| Celestial | 14602 | 4622 | 3450 | 49.5% [47.3, 51.8] (n = 3450) |
| Demon | 8428 | 2482 | 1958 | 44.1% [41.1, 47.2] (n = 1958) |
| Dragon | 14370 | 4504 | 3696 | 50.1% [47.9, 52.3] (n = 3696) |
| Knight | 8060 | 2590 | 2094 | 54.8% [52.0, 57.6] (n = 2094) |
| Mage | 7682 | 2340 | 1813 | 45.5% [42.2, 48.8] (n = 1813) |
| Mech | 13450 | 4616 | 3552 | 45.7% [43.5, 47.9] (n = 3552) |
| Ninja | 8206 | 2890 | 2314 | 51.6% [48.6, 54.5] (n = 2314) |
| Pirate | 7680 | 2556 | 2081 | 48.6% [45.6, 51.6] (n = 2081) |
| Samurai | 8100 | 2946 | 2293 | 49.2% [46.3, 52.2] (n = 2293) |
| Spirit | 13498 | 4912 | 4159 | 51.6% [49.6, 53.6] (n = 4159) |
| Undead | 7694 | 2536 | 2054 | 53.5% [50.5, 56.5] (n = 2054) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 670 | 22.7% [18.7, 27.3] (n = 670) |
| 2+1+1+1 | 1812 | 32.7% [30.1, 35.4] (n = 1812) |
| 2+2+1 | 1356 | 44.0% [40.6, 47.4] (n = 1356) |
| 3+1+1 | 640 | 52.0% [46.9, 57.1] (n = 640) |
| 3+2 | 2622 | 65.3% [63.2, 67.4] (n = 2622) |
| 4+1 | 830 | 65.7% [61.3, 69.8] (n = 830) |
| 5 | 70 | 97.1% [90.3, 99.2] (n = 70) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4022 |
| partnership qualifies | 1688 |
| two factions with two fighters, not partners | 2290 |

| Deck archetype | Set win rate |
|---|---|
| duo | 77.7% [75.1, 80.2] (n = 1604) |
| pair-duo | 54.9% [52.0, 57.9] (n = 1638) |
| quad | 45.2% [42.2, 48.3] (n = 1610) |
| random | 29.5% [26.8, 32.4] (n = 1594) |
| ready | 42.1% [39.1, 45.2] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32018 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11425 | 35.7% | 11334 | 21 | 70 | 50.8% [49.7, 51.9] (n = 11425) |
| tier II | 10427 | 32.6% | 10378 | 49 | 0 | 63.5% [62.4, 64.6] (n = 10427) |
| tier III | 262 | 0.8% | 260 | 2 | 0 | 78.2% [72.1, 83.3] (n = 262) |
| partnership | 6269 | 19.6% | 6244 | 23 | 2 | 66.2% [64.6, 67.8] (n = 6269) |
| pair same-faction | 5187 | 16.2% | 5169 | 16 | 2 | 64.9% [63.2, 66.5] (n = 5187) |
| pair cross-faction | 6136 | 19.2% | 6111 | 11 | 14 | 59.9% [58.4, 61.4] (n = 6136) |
| chain 1-faction | 1316 | 4.1% | 1314 | 2 | 0 | 78.2% [75.1, 81.0] (n = 1316) |
| chain 2-faction | 182 | 0.6% | 182 | 0 | 0 | 72.5% [62.7, 80.5] (n = 182) |
| chain 3-faction | 16 | 0.0% | 16 | 0 | 0 | 56.3% [27.4, 81.4] (n = 16) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11323 / 1514 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 196 (12.9%); pair same-faction: 1316 (86.9%) |
| Most selected synergies | spirit-veil-i (1738), celestial-host-i (1453), dragon-roost-i (1358), mech-assembly-i (1321), spirit-veil-ii (1124), beast-wild-pack-ii (1037), dragon-roost-ii (1008), celestial-host-ii (988) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7614 (23.8%); 1: 11992 (37.5%); 2: 8008 (25.0%); 3: 4404 (13.8%) |
| Duel win rate with 0 synergies | 29.9% [28.6, 31.2] (n = 7614) |
| Duel win rate with 1 synergies | 45.9% [45.0, 46.9] (n = 11992) |
| Duel win rate with 2 synergies | 64.9% [63.6, 66.1] (n = 8008) |
| Duel win rate with 3 synergies | 68.9% [67.0, 70.7] (n = 4404) |
| Applied effects on a fighter | mean 3.00, sd 1.43 |
| Own sources with an applied effect | mean 2.26, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 27.4% [26.7, 28.1] (n = 24404) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 16; magic card: 24; own ability: 16; own magic: 24 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 246 (1.5%); no counter: 5644 (35.3%); one side's counter bonus applied: 10119 (63.2%) |
| The sole counter bonus wins the duel | 78.9% [77.8, 80.0] (n = 10119) |
| Counter cycle | normal: 16009 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 50.0% [49.5, 50.4] (n = 32018) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 22.3% [21.5, 23.0] (n = 15976) |
| Suppressed committed magic | armor-shatter: 24; flame-blade: 4; lightning-dash: 2; mirror-curse: 18; time-snare: 24; weakening-curse: 14 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1628 | 51.8% [48.6, 55.0] (n = 1628) |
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
| flame-blade | 3098 | 53.6% [51.5, 55.7] (n = 3098) |
| iron-fortress | 3072 | 48.8% [46.6, 51.0] (n = 3072) |
| knight-aegis | 6 | 100.0% [61.0, 100.0] (n = 6) |
| knight-hold-the-line | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | 8 | 100.0% [67.6, 100.0] (n = 8) |
| lightning-dash | 1604 | 57.9% [54.6, 61.1] (n = 1604) |
| mage-arcane-surge | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mage-counterspell | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mech-adaptive-shift | 10 | 30.0% [8.6, 66.2] (n = 10) |
| mech-countermeasure | 10 | 50.0% [19.1, 80.9] (n = 10) |
| mirror-curse | 1650 | 37.0% [34.0, 40.2] (n = 1650) |
| ninja-assassins-mark | 6 | 33.3% [6.1, 79.2] (n = 6) |
| ninja-shadow-feint | 10 | 40.0% [11.8, 76.9] (n = 10) |
| ninja-smoke-screen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-broadside | 2 | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-victory-rum | 2 | 0.0% [0.0, 65.8] (n = 2) |
| samurai-focused-strike | 2 | 100.0% [34.2, 100.0] (n = 2) |
| samurai-perfect-parry | 2 | 100.0% [34.2, 100.0] (n = 2) |
| spell-shield | 1626 | 41.7% [38.6, 44.8] (n = 1626) |
| spirit-mind-fog | 6 | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spirit-spirit-silence | 2 | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | 1568 | 52.8% [49.5, 56.1] (n = 1568) |
| undead-deathless | 6 | 66.7% [20.8, 93.9] (n = 6) |
| undead-grave-chill | 8 | 75.0% [30.1, 95.4] (n = 8) |
| undead-raise-the-fallen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | 1616 | 52.5% [49.3, 55.8] (n = 1616) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3069 (19.2%); chaotic-battlefield: 3226 (20.2%); heavy-fog: 3261 (20.4%); knights-kingdom: 3185 (19.9%); wind-festival: 3268 (20.4%) |
| Chosen by the previous loser | blood-moon: 2303; chaotic-battlefield: 2420; heavy-fog: 2415; knights-kingdom: 2417; wind-festival: 2454 |
| The chooser wins the duel | 46.0% [44.7, 47.3] (n = 12009) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.24, sd 4.57; max 60 |
| Loser's power | mean 31.52, sd 3.98 |
| Margin | mean 4.72, sd 3.64; max 25 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.3% [50.0, 50.6] (n = 26235) |
| strength MODERATE | 48.5% [47.1, 49.8] (n = 5475) |
| strength STRONG | 50.7% [43.2, 58.2] (n = 286) |
| strength EXCEPTIONAL | 59.1% [34.4, 79.9] (n = 22) |
| stat total 16 | 59.1% [34.4, 79.9] (n = 22) |
| stat total 17 | 21.1% [6.0, 52.5] (n = 19) |
| stat total 18 | 52.8% [45.0, 60.5] (n = 267) |
| stat total 19 | 46.4% [44.2, 48.7] (n = 2754) |
| stat total 20 | 50.5% [48.2, 52.9] (n = 2721) |
| stat total 21 | 50.7% [50.3, 51.2] (n = 23071) |
| stat total 22 | 47.3% [45.1, 49.5] (n = 3164) |
| submitted stance ATTACK | 49.3% [48.4, 50.2] (n = 13024) |
| submitted stance DEFENSE | 53.8% [52.5, 55.0] (n = 8966) |
| submitted stance SPEED | 47.5% [46.4, 48.7] (n = 10028) |
| Own ability decisive (all fighters) | 10.6% [10.1, 11.0] (n = 32002) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 8 | 4 | 100.0% [51.0, 100.0] (n = 4) | 75.0% [30.1, 95.4] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 8 | 2 | 100.0% [34.2, 100.0] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 6 | 3 | 100.0% [43.9, 100.0] (n = 3) | 100.0% [61.0, 100.0] (n = 6) | 100.0% [43.9, 100.0] (n = 3) | 0.0% [0.0, 56.1] (n = 3) |  |
| mage_alchemist | Mage | STRONG | 18 | 20 | 4 | 100.0% [51.0, 100.0] (n = 4) | 80.0% [49.0, 94.3] (n = 20) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 34 | 9 | 88.9% [54.6, 98.2] (n = 9) | 58.8% [36.0, 78.4] (n = 34) | 100.0% [70.1, 100.0] (n = 9) | 44.4% [13.5, 80.3] (n = 9) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 122 | 62 | 87.1% [72.6, 94.5] (n = 62) | 61.5% [49.0, 72.6] (n = 122) | 100.0% [94.2, 100.0] (n = 62) | 38.7% [24.2, 55.6] (n = 62) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 34 | 14 | 85.7% [48.7, 97.4] (n = 14) | 58.8% [36.0, 78.4] (n = 34) | 100.0% [78.5, 100.0] (n = 14) | 57.1% [25.0, 84.2] (n = 14) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 22 | 6 | 83.3% [47.6, 96.5] (n = 6) | 77.3% [49.7, 92.1] (n = 22) | 100.0% [61.0, 100.0] (n = 6) | 50.0% [16.1, 83.9] (n = 6) |  |
| celestial_choir_herald | Celestial | MODERATE | 19 | 116 | 45 | 80.0% [60.4, 91.3] (n = 45) | 53.4% [41.0, 65.5] (n = 116) | 88.9% [71.1, 96.3] (n = 45) | 26.7% [13.4, 46.2] (n = 45) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 28 | 10 | 80.0% [37.5, 96.4] (n = 10) | 42.9% [21.4, 67.4] (n = 28) | 100.0% [72.2, 100.0] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 118 | 65 | 75.4% [59.0, 86.7] (n = 65) | 50.8% [38.6, 63.0] (n = 118) | 100.0% [94.4, 100.0] (n = 65) | 29.2% [17.1, 45.3] (n = 65) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 22 | 8 | 75.0% [30.1, 95.4] (n = 8) | 27.3% [9.7, 56.6] (n = 22) | 25.0% [4.6, 69.9] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |  |
| undead_ghoul | Undead | MODERATE | 19 | 106 | 55 | 74.5% [56.8, 86.7] (n = 55) | 53.8% [40.7, 66.4] (n = 106) | 96.4% [82.0, 99.4] (n = 55) | 34.5% [19.8, 53.0] (n = 55) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 114 | 65 | 72.3% [55.9, 84.3] (n = 65) | 56.1% [43.5, 68.0] (n = 114) | 69.2% [52.1, 82.3] (n = 65) | 18.5% [9.0, 34.0] (n = 65) |  |
| mage_storm_caller | Mage | STRONG | 18 | 24 | 14 | 71.4% [35.9, 91.8] (n = 14) | 58.3% [31.9, 80.7] (n = 24) | 100.0% [78.5, 100.0] (n = 14) | 42.9% [15.8, 75.0] (n = 14) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 172 | 62 | 69.4% [52.4, 82.3] (n = 62) | 52.9% [42.8, 62.8] (n = 172) | 96.8% [83.8, 99.4] (n = 62) | 17.7% [8.3, 33.9] (n = 62) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 250 | 126 | 68.3% [56.4, 78.1] (n = 126) | 58.8% [50.5, 66.6] (n = 250) | 68.3% [55.8, 78.6] (n = 126) | 25.4% [16.4, 37.2] (n = 126) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 388 | 337 | 67.7% [60.4, 74.2] (n = 337) | 59.3% [52.6, 65.7] (n = 388) | 100.0% [98.9, 100.0] (n = 337) | 16.6% [11.9, 22.8] (n = 337) | high |
| beast_cave_bear | Beast | WEAK | 21 | 392 | 382 | 67.5% [60.8, 73.6] (n = 382) | 60.2% [53.4, 66.6] (n = 392) | 100.0% [99.0, 100.0] (n = 382) | 19.6% [14.7, 25.7] (n = 382) | high |
| mage_star_sage | Mage | MODERATE | 20 | 216 | 145 | 66.9% [55.9, 76.3] (n = 145) | 55.6% [46.6, 64.2] (n = 216) | 62.1% [50.9, 72.1] (n = 145) | 17.2% [10.5, 27.1] (n = 145) | high |
| samurai_stance_master | Samurai | MODERATE | 19 | 110 | 27 | 66.7% [40.9, 85.2] (n = 27) | 47.3% [34.9, 60.0] (n = 110) | 100.0% [87.5, 100.0] (n = 27) | 24.0% [8.5, 51.6] (n = 25) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 28 | 12 | 66.7% [30.0, 90.3] (n = 12) | 64.3% [38.8, 83.7] (n = 28) | 100.0% [75.8, 100.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 370 | 355 | 66.2% [59.0, 72.7] (n = 355) | 60.8% [53.6, 67.5] (n = 370) | 96.1% [92.1, 98.1] (n = 355) | 20.0% [14.9, 26.3] (n = 355) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 344 | 340 | 65.9% [58.5, 72.6] (n = 340) | 54.9% [47.6, 62.1] (n = 344) | 64.1% [56.8, 70.9] (n = 340) | 14.1% [9.7, 20.1] (n = 340) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 348 | 346 | 63.3% [56.0, 70.0] (n = 346) | 57.8% [50.6, 64.6] (n = 348) | 93.6% [89.0, 96.4] (n = 346) | 18.8% [13.8, 25.0] (n = 346) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 114 | 69 | 62.3% [45.7, 76.5] (n = 69) | 62.3% [49.4, 73.6] (n = 114) | 47.8% [32.3, 63.8] (n = 69) | 23.2% [12.3, 39.5] (n = 69) |  |
| beast_silverback | Beast | MODERATE | 20 | 218 | 142 | 62.0% [50.4, 72.3] (n = 142) | 56.4% [47.1, 65.3] (n = 218) | 38.0% [27.6, 49.6] (n = 142) | 16.9% [9.9, 27.3] (n = 142) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 392 | 390 | 61.5% [54.9, 67.8] (n = 390) | 54.6% [47.9, 61.1] (n = 392) | 36.4% [30.0, 43.4] (n = 390) | 6.9% [4.2, 11.3] (n = 390) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 104 | 51 | 60.8% [42.4, 76.5] (n = 51) | 61.5% [48.2, 73.3] (n = 104) | 96.1% [80.8, 99.3] (n = 51) | 13.7% [5.5, 30.3] (n = 51) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 398 | 362 | 60.2% [53.0, 67.0] (n = 362) | 54.0% [47.3, 60.6] (n = 398) | 30.9% [24.6, 38.1] (n = 362) | 6.1% [3.4, 10.6] (n = 362) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 22 | 10 | 60.0% [23.1, 88.2] (n = 10) | 45.5% [21.3, 72.0] (n = 22) | 100.0% [72.2, 100.0] (n = 10) | 30.0% [8.6, 66.2] (n = 10) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 30 | 10 | 60.0% [23.1, 88.2] (n = 10) | 53.3% [30.1, 75.2] (n = 30) | 100.0% [72.2, 100.0] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1056 | 955 | 59.8% [55.4, 64.0] (n = 955) | 47.5% [43.6, 51.5] (n = 1056) | 35.1% [30.9, 39.5] (n = 955) | 21.6% [18.1, 25.5] (n = 955) | high |
| mech_signal_jammer | Mech | MODERATE | 20 | 188 | 109 | 59.6% [46.5, 71.6] (n = 109) | 56.4% [46.5, 65.8] (n = 188) | 66.1% [52.9, 77.1] (n = 109) | 15.6% [8.3, 27.3] (n = 109) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 120 | 66 | 59.1% [43.4, 73.1] (n = 66) | 50.8% [39.0, 62.6] (n = 120) | 57.6% [41.1, 72.5] (n = 66) | 27.3% [15.8, 42.9] (n = 66) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 38 | 24 | 58.3% [31.9, 80.7] (n = 24) | 52.6% [31.7, 72.7] (n = 38) | 100.0% [86.2, 100.0] (n = 24) | 25.0% [8.9, 53.2] (n = 24) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 42 | 24 | 58.3% [31.9, 80.7] (n = 24) | 52.4% [32.4, 71.7] (n = 42) | 50.0% [25.4, 74.6] (n = 24) | 33.3% [13.8, 60.9] (n = 24) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 418 | 246 | 58.1% [49.3, 66.5] (n = 246) | 49.8% [43.3, 56.2] (n = 418) | 52.0% [43.6, 60.4] (n = 246) | 27.6% [20.7, 35.9] (n = 246) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 220 | 126 | 57.9% [46.1, 68.9] (n = 126) | 51.4% [42.3, 60.3] (n = 220) | 62.7% [50.0, 73.8] (n = 126) | 18.3% [10.8, 29.2] (n = 126) |  |
| undead_grave_digger | Undead | WEAK | 21 | 350 | 316 | 57.9% [50.1, 65.3] (n = 316) | 63.1% [56.0, 69.7] (n = 350) | 36.4% [29.3, 44.1] (n = 316) | 14.2% [9.6, 20.5] (n = 316) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 34 | 14 | 57.1% [25.0, 84.2] (n = 14) | 55.9% [34.0, 75.7] (n = 34) | 100.0% [78.5, 100.0] (n = 14) | 42.9% [15.8, 75.0] (n = 14) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 232 | 112 | 57.1% [44.3, 69.1] (n = 112) | 50.0% [41.1, 58.9] (n = 232) | 38.4% [26.8, 51.4] (n = 112) | 10.7% [5.0, 21.5] (n = 112) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 96 | 88 | 56.8% [42.5, 70.0] (n = 88) | 58.3% [44.6, 70.9] (n = 96) | 100.0% [95.8, 100.0] (n = 88) | 13.6% [6.4, 26.8] (n = 88) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 382 | 329 | 56.5% [49.0, 63.8] (n = 329) | 53.7% [46.6, 60.5] (n = 382) | 100.0% [98.8, 100.0] (n = 329) | 10.9% [7.2, 16.3] (n = 329) |  |
| knight_iron_charger | Knight | WEAK | 21 | 356 | 328 | 56.4% [49.0, 63.6] (n = 328) | 58.7% [51.6, 65.5] (n = 356) | 7.9% [4.7, 13.1] (n = 328) | 0.9% [0.2, 3.5] (n = 328) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 398 | 398 | 56.3% [49.5, 62.8] (n = 398) | 52.3% [45.7, 58.7] (n = 398) | 100.0% [99.0, 100.0] (n = 398) | 19.3% [14.4, 25.4] (n = 398) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 112 | 64 | 56.3% [39.7, 71.5] (n = 64) | 58.0% [45.1, 69.9] (n = 112) | 96.9% [84.3, 99.4] (n = 64) | 28.1% [16.0, 44.6] (n = 64) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 266 | 169 | 56.2% [45.7, 66.2] (n = 169) | 57.1% [48.8, 65.1] (n = 266) | 100.0% [97.8, 100.0] (n = 169) | 6.7% [3.1, 14.1] (n = 163) |  |
| beast_wild_boar | Beast | WEAK | 21 | 374 | 368 | 56.0% [48.7, 63.0] (n = 368) | 59.1% [52.1, 65.7] (n = 374) | 19.0% [14.0, 25.3] (n = 368) | 6.0% [3.4, 10.4] (n = 368) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 402 | 352 | 56.0% [48.7, 63.0] (n = 352) | 52.7% [46.1, 59.3] (n = 402) | 45.7% [38.7, 53.0] (n = 352) | 12.2% [8.3, 17.5] (n = 352) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1132 | 1045 | 55.8% [51.6, 59.9] (n = 1045) | 47.0% [43.3, 50.7] (n = 1132) | 34.9% [31.2, 38.9] (n = 1045) | 11.2% [8.9, 14.1] (n = 1045) |  |
| undead_bone_archer | Undead | WEAK | 21 | 306 | 264 | 55.7% [47.2, 63.8] (n = 264) | 54.2% [46.6, 61.7] (n = 306) | 52.7% [44.2, 60.9] (n = 264) | 12.5% [8.0, 19.0] (n = 264) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 82 | 44 | 54.5% [35.3, 72.5] (n = 44) | 48.8% [34.9, 62.8] (n = 82) | 43.2% [25.2, 63.1] (n = 44) | 13.6% [5.2, 31.3] (n = 44) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 410 | 321 | 54.2% [46.5, 61.8] (n = 321) | 54.4% [48.0, 60.7] (n = 410) | 52.6% [45.0, 60.2] (n = 321) | 8.7% [5.3, 14.0] (n = 321) |  |
| mech_steam_golem | Mech | WEAK | 21 | 370 | 368 | 53.3% [46.2, 60.2] (n = 368) | 57.0% [50.1, 63.7] (n = 370) | 8.7% [5.4, 13.7] (n = 368) | 0.5% [0.1, 3.0] (n = 368) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1078 | 1078 | 53.2% [49.1, 57.1] (n = 1078) | 48.8% [45.0, 52.6] (n = 1078) | 41.4% [37.1, 45.7] (n = 1078) | 8.6% [6.5, 11.3] (n = 1078) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 362 | 325 | 52.9% [45.4, 60.4] (n = 325) | 52.8% [45.7, 59.7] (n = 362) | 99.4% [96.6, 99.9] (n = 325) | 20.3% [14.9, 27.0] (n = 325) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 394 | 371 | 52.8% [45.9, 59.7] (n = 371) | 54.3% [47.7, 60.7] (n = 394) | 44.2% [37.0, 51.6] (n = 371) | 11.1% [7.4, 16.2] (n = 371) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 548 | 546 | 52.7% [47.0, 58.5] (n = 546) | 52.9% [47.2, 58.5] (n = 548) | 31.5% [26.3, 37.3] (n = 546) | 2.6% [1.3, 5.1] (n = 546) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 364 | 235 | 52.3% [43.6, 61.0] (n = 235) | 47.3% [40.3, 54.3] (n = 364) | 46.0% [37.1, 55.1] (n = 235) | 6.4% [3.2, 12.2] (n = 235) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 406 | 372 | 51.9% [45.0, 58.7] (n = 372) | 48.3% [41.8, 54.8] (n = 406) | 42.2% [35.2, 49.5] (n = 372) | 10.8% [7.2, 15.8] (n = 372) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 110 | 58 | 51.7% [34.4, 68.6] (n = 58) | 54.5% [41.5, 67.0] (n = 110) | 93.1% [78.0, 98.1] (n = 58) | 6.9% [1.9, 22.0] (n = 58) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 370 | 341 | 51.6% [44.1, 59.0] (n = 341) | 50.3% [43.3, 57.2] (n = 370) | 35.2% [28.4, 42.7] (n = 341) | 11.4% [7.6, 17.0] (n = 341) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 70 | 64 | 51.6% [35.3, 67.5] (n = 64) | 61.4% [45.2, 75.5] (n = 70) | 31.3% [17.9, 48.6] (n = 64) | 6.3% [1.7, 20.2] (n = 64) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 200 | 142 | 51.4% [40.2, 62.4] (n = 142) | 53.5% [43.9, 62.8] (n = 200) | 38.0% [27.5, 49.8] (n = 142) | 9.9% [4.9, 19.0] (n = 142) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 174 | 76 | 51.3% [36.2, 66.2] (n = 76) | 40.8% [31.2, 51.1] (n = 174) | 32.9% [20.4, 48.4] (n = 76) | 10.5% [4.2, 24.1] (n = 76) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 392 | 352 | 51.1% [44.0, 58.3] (n = 352) | 58.4% [51.7, 64.9] (n = 392) | 12.2% [8.2, 17.8] (n = 352) | 4.8% [2.5, 9.0] (n = 352) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 362 | 334 | 50.9% [43.4, 58.3] (n = 334) | 54.7% [47.8, 61.4] (n = 362) | 24.0% [18.1, 31.0] (n = 334) | 4.2% [2.1, 8.4] (n = 334) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 16 | 8 | 50.0% [15.0, 85.0] (n = 8) | 37.5% [13.7, 69.4] (n = 16) | 75.0% [30.1, 95.4] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 170 | 92 | 50.0% [36.2, 63.8] (n = 92) | 52.9% [42.7, 63.0] (n = 170) | 100.0% [96.0, 100.0] (n = 92) | 13.0% [6.1, 25.7] (n = 92) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 234 | 152 | 50.0% [39.0, 61.0] (n = 152) | 57.7% [48.9, 66.0] (n = 234) | 40.8% [30.3, 52.2] (n = 152) | 8.6% [4.2, 16.7] (n = 152) |  |
| mech_assimilator | Mech | STRONG | 18 | 16 | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [21.5, 78.5] (n = 16) | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| mech_siege_frame | Mech | STRONG | 18 | 28 | 8 | 50.0% [15.0, 85.0] (n = 8) | 42.9% [21.4, 67.4] (n = 28) | 50.0% [15.0, 85.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 114 | 58 | 50.0% [33.2, 66.8] (n = 58) | 48.2% [35.9, 60.8] (n = 114) | 96.6% [82.8, 99.4] (n = 58) | 50.0% [33.2, 66.8] (n = 58) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 102 | 34 | 50.0% [28.8, 71.2] (n = 34) | 56.9% [43.3, 69.5] (n = 102) | 41.2% [21.8, 63.8] (n = 34) | 5.9% [1.0, 27.0] (n = 34) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 16 | 8 | 50.0% [15.0, 85.0] (n = 8) | 62.5% [30.6, 86.3] (n = 16) | 100.0% [67.6, 100.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| undead_grave_warden | Undead | STRONG | 18 | 24 | 8 | 50.0% [15.0, 85.0] (n = 8) | 58.3% [31.9, 80.7] (n = 24) | 100.0% [67.6, 100.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| undead_restless_shade | Undead | WEAK | 21 | 360 | 323 | 49.8% [42.3, 57.4] (n = 323) | 52.2% [45.0, 59.3] (n = 360) | 83.9% [77.5, 88.8] (n = 323) | 18.6% [13.4, 25.1] (n = 323) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 326 | 285 | 49.8% [41.9, 57.8] (n = 285) | 49.1% [41.6, 56.6] (n = 326) | 28.4% [21.7, 36.3] (n = 285) | 4.2% [1.9, 8.9] (n = 285) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 238 | 133 | 49.6% [38.3, 61.0] (n = 133) | 50.8% [42.2, 59.5] (n = 238) | 51.9% [40.6, 63.0] (n = 133) | 16.5% [9.7, 26.7] (n = 133) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 508 | 506 | 49.6% [43.6, 55.6] (n = 506) | 53.3% [47.4, 59.2] (n = 508) | 25.7% [20.7, 31.5] (n = 506) | 1.2% [0.4, 3.4] (n = 506) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 352 | 261 | 49.4% [41.2, 57.7] (n = 261) | 53.7% [46.5, 60.7] (n = 352) | 47.9% [39.5, 56.4] (n = 261) | 7.3% [4.0, 12.9] (n = 261) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 410 | 387 | 48.6% [41.7, 55.5] (n = 387) | 56.1% [49.5, 62.5] (n = 410) | 13.4% [9.3, 18.9] (n = 387) | 5.2% [2.8, 9.3] (n = 387) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1028 | 935 | 48.6% [44.2, 53.0] (n = 935) | 46.2% [42.3, 50.2] (n = 1028) | 91.4% [88.6, 93.6] (n = 935) | 22.0% [18.6, 25.9] (n = 935) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 394 | 359 | 47.9% [40.8, 55.1] (n = 359) | 47.5% [40.8, 54.3] (n = 394) | 40.9% [34.0, 48.2] (n = 359) | 18.1% [13.2, 24.4] (n = 359) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1026 | 927 | 47.9% [43.5, 52.4] (n = 927) | 46.3% [42.3, 50.3] (n = 1026) | 73.0% [68.8, 76.9] (n = 927) | 18.1% [15.0, 21.8] (n = 927) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1064 | 953 | 47.4% [43.2, 51.7] (n = 953) | 49.2% [45.4, 53.1] (n = 1064) | 19.7% [16.4, 23.6] (n = 953) | 8.2% [6.0, 11.0] (n = 953) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 128 | 55 | 47.3% [30.7, 64.4] (n = 55) | 45.3% [33.9, 57.2] (n = 128) | 0.0% [0.0, 6.5] (n = 55) | 0.0% [0.0, 6.5] (n = 55) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 356 | 326 | 47.2% [39.8, 54.8] (n = 326) | 46.6% [39.6, 53.8] (n = 356) | 50.3% [42.7, 57.9] (n = 326) | 6.4% [3.7, 11.1] (n = 326) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 508 | 506 | 47.2% [41.3, 53.2] (n = 506) | 52.8% [46.9, 58.6] (n = 508) | 0.0% [0.0, 0.8] (n = 506) | 0.0% [0.0, 0.8] (n = 506) |  |
| mech_logic_core | Mech | MODERATE | 20 | 444 | 208 | 47.1% [38.1, 56.3] (n = 208) | 48.0% [41.8, 54.2] (n = 444) | 52.4% [43.1, 61.6] (n = 208) | 14.4% [9.0, 22.3] (n = 208) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 342 | 340 | 47.1% [40.0, 54.3] (n = 340) | 50.9% [43.8, 58.0] (n = 342) | 47.1% [39.7, 54.6] (n = 340) | 6.2% [3.5, 10.9] (n = 338) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 502 | 500 | 47.0% [41.0, 53.1] (n = 500) | 51.8% [45.7, 57.8] (n = 502) | 24.4% [19.5, 30.1] (n = 500) | 2.4% [1.1, 5.0] (n = 500) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 118 | 83 | 47.0% [33.1, 61.4] (n = 83) | 51.7% [39.5, 63.7] (n = 118) | 24.1% [13.6, 39.0] (n = 83) | 12.0% [5.2, 25.3] (n = 83) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 178 | 98 | 46.9% [33.8, 60.5] (n = 98) | 51.7% [41.6, 61.7] (n = 178) | 80.6% [67.7, 89.2] (n = 98) | 12.2% [5.7, 24.2] (n = 98) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 354 | 354 | 46.9% [39.9, 54.0] (n = 354) | 52.5% [45.5, 59.4] (n = 354) | 32.8% [26.3, 40.0] (n = 354) | 6.2% [3.5, 10.8] (n = 354) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 404 | 380 | 46.6% [39.7, 53.5] (n = 380) | 50.7% [44.1, 57.3] (n = 404) | 88.9% [83.7, 92.6] (n = 380) | 16.8% [12.3, 22.7] (n = 380) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 116 | 56 | 46.4% [29.7, 64.0] (n = 56) | 50.0% [37.5, 62.5] (n = 116) | 66.1% [47.8, 80.6] (n = 56) | 19.6% [9.2, 37.2] (n = 56) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 110 | 69 | 46.4% [31.8, 61.6] (n = 69) | 50.9% [38.5, 63.2] (n = 110) | 49.3% [34.2, 64.5] (n = 69) | 5.8% [1.6, 18.9] (n = 69) |  |
| undead_wraith | Undead | MODERATE | 19 | 124 | 52 | 46.2% [29.3, 63.9] (n = 52) | 41.1% [30.0, 53.2] (n = 124) | 59.6% [41.2, 75.7] (n = 52) | 28.8% [15.3, 47.7] (n = 52) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1082 | 1082 | 45.1% [41.1, 49.1] (n = 1082) | 46.4% [42.5, 50.4] (n = 1082) | 1.7% [0.9, 3.1] (n = 1082) | 0.0% [0.0, 0.4] (n = 1082) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 388 | 356 | 44.9% [38.0, 52.1] (n = 356) | 44.8% [38.3, 51.5] (n = 388) | 44.9% [37.7, 52.4] (n = 356) | 6.5% [3.7, 11.0] (n = 356) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 602 | 602 | 44.0% [38.7, 49.4] (n = 602) | 50.8% [45.4, 56.2] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | 0.0% [0.0, 0.6] (n = 602) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 96 | 50 | 44.0% [26.7, 62.9] (n = 50) | 54.2% [40.3, 67.4] (n = 96) | 36.0% [20.2, 55.5] (n = 50) | 12.0% [4.2, 30.0] (n = 50) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 116 | 57 | 43.9% [27.5, 61.6] (n = 57) | 51.7% [39.2, 64.1] (n = 116) | 96.5% [82.6, 99.4] (n = 57) | 21.1% [10.0, 38.9] (n = 57) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 428 | 395 | 43.5% [36.9, 50.4] (n = 395) | 54.2% [47.7, 60.5] (n = 428) | 30.6% [24.8, 37.2] (n = 395) | 9.4% [6.1, 14.1] (n = 395) |  |
| mage_ley_walker | Mage | WEAK | 21 | 360 | 324 | 43.5% [36.3, 51.0] (n = 324) | 46.1% [39.1, 53.3] (n = 360) | 35.2% [28.2, 42.9] (n = 324) | 8.0% [4.8, 13.2] (n = 324) |  |
| mech_signal_relay | Mech | WEAK | 21 | 396 | 253 | 43.5% [35.4, 52.0] (n = 253) | 52.0% [45.2, 58.7] (n = 396) | 34.0% [26.3, 42.6] (n = 253) | 9.1% [5.2, 15.3] (n = 253) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 504 | 504 | 43.5% [37.8, 49.3] (n = 504) | 49.2% [43.4, 55.0] (n = 504) | 0.4% [0.1, 2.2] (n = 504) | 0.0% [0.0, 0.8] (n = 504) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 226 | 152 | 43.4% [33.0, 54.5] (n = 152) | 51.8% [42.7, 60.7] (n = 226) | 5.3% [2.1, 12.8] (n = 152) | 0.7% [0.1, 3.6] (n = 152) |  |
| mage_battle_mage | Mage | WEAK | 21 | 348 | 325 | 43.1% [35.8, 50.6] (n = 325) | 48.6% [41.5, 55.7] (n = 348) | 23.4% [17.5, 30.5] (n = 325) | 3.4% [1.5, 7.3] (n = 325) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 384 | 349 | 43.0% [35.9, 50.3] (n = 349) | 52.6% [45.9, 59.2] (n = 384) | 39.0% [32.0, 46.4] (n = 349) | 4.6% [2.3, 8.8] (n = 349) |  |
| mech_power_converter | Mech | MODERATE | 19 | 66 | 28 | 42.9% [21.4, 67.4] (n = 28) | 42.4% [27.2, 59.2] (n = 66) | 100.0% [87.9, 100.0] (n = 28) | 14.3% [4.0, 39.9] (n = 28) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1084 | 941 | 42.7% [38.5, 47.1] (n = 941) | 43.0% [39.2, 46.8] (n = 1084) | 39.7% [35.4, 44.2] (n = 941) | 9.5% [7.2, 12.4] (n = 941) |  |
| beast_den_mother | Beast | MODERATE | 20 | 210 | 136 | 42.6% [31.6, 54.5] (n = 136) | 44.3% [35.3, 53.7] (n = 210) | 41.2% [30.3, 53.0] (n = 136) | 4.5% [1.5, 12.4] (n = 134) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 112 | 47 | 42.6% [25.7, 61.3] (n = 47) | 50.9% [38.5, 63.2] (n = 112) | 95.7% [79.3, 99.2] (n = 47) | 21.3% [9.8, 40.2] (n = 47) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 108 | 52 | 42.3% [25.5, 61.1] (n = 52) | 50.0% [37.1, 62.9] (n = 108) | 0.0% [0.0, 6.9] (n = 52) | 0.0% [0.0, 6.9] (n = 52) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 376 | 357 | 42.0% [35.2, 49.2] (n = 357) | 44.4% [37.7, 51.3] (n = 376) | 24.6% [19.0, 31.4] (n = 357) | 4.8% [2.6, 8.7] (n = 357) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1018 | 925 | 41.7% [37.3, 46.3] (n = 925) | 41.5% [37.6, 45.4] (n = 1018) | 99.8% [98.8, 100.0] (n = 925) | 17.3% [14.2, 20.9] (n = 925) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 102 | 60 | 41.7% [26.2, 59.0] (n = 60) | 50.0% [36.9, 63.1] (n = 102) | 100.0% [94.0, 100.0] (n = 60) | 26.7% [14.2, 44.5] (n = 60) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 96 | 34 | 41.2% [21.6, 64.0] (n = 34) | 66.7% [52.5, 78.3] (n = 96) | 100.0% [89.8, 100.0] (n = 34) | 23.5% [9.6, 47.3] (n = 34) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 476 | 283 | 41.0% [33.5, 48.9] (n = 283) | 43.9% [38.0, 49.9] (n = 476) | 36.7% [29.2, 45.0] (n = 283) | 13.4% [8.8, 19.9] (n = 283) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 104 | 47 | 40.4% [24.0, 59.3] (n = 47) | 46.2% [33.6, 59.3] (n = 104) | 51.1% [31.6, 70.3] (n = 47) | 12.8% [4.4, 31.7] (n = 47) |  |
| undead_banshee | Undead | STRONG | 18 | 32 | 10 | 40.0% [11.8, 76.9] (n = 10) | 43.8% [23.1, 66.8] (n = 32) | 100.0% [72.2, 100.0] (n = 10) | 10.0% [1.9, 38.4] (n = 10) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1032 | 611 | 38.3% [33.2, 43.7] (n = 611) | 42.9% [39.0, 46.9] (n = 1032) | 16.2% [12.5, 20.7] (n = 611) | 2.5% [1.2, 4.8] (n = 611) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 104 | 46 | 37.0% [20.6, 56.9] (n = 46) | 40.4% [28.2, 53.9] (n = 104) | 32.6% [17.3, 52.7] (n = 46) | 15.2% [5.9, 34.0] (n = 46) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 100 | 49 | 36.7% [21.1, 55.8] (n = 49) | 57.0% [43.4, 69.6] (n = 100) | 49.0% [30.8, 67.4] (n = 49) | 6.1% [1.6, 20.7] (n = 49) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 198 | 82 | 36.6% [24.1, 51.2] (n = 82) | 46.0% [36.6, 55.6] (n = 198) | 92.7% [80.6, 97.5] (n = 82) | 13.4% [6.5, 25.8] (n = 82) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 110 | 41 | 36.6% [19.6, 57.7] (n = 41) | 50.9% [38.3, 63.4] (n = 110) | 100.0% [91.4, 100.0] (n = 41) | 17.1% [6.6, 37.4] (n = 41) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 212 | 105 | 36.2% [24.8, 49.4] (n = 105) | 49.1% [39.9, 58.3] (n = 212) | 0.0% [0.0, 3.5] (n = 105) | 0.0% [0.0, 3.5] (n = 105) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 92 | 28 | 35.7% [16.3, 61.2] (n = 28) | 30.4% [19.3, 44.5] (n = 92) | 28.6% [11.7, 54.7] (n = 28) | 21.4% [7.6, 47.6] (n = 28) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 8 | 6 | 33.3% [6.1, 79.2] (n = 6) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 126 | 46 | 32.6% [17.5, 52.5] (n = 46) | 51.6% [39.6, 63.4] (n = 126) | 95.7% [79.0, 99.2] (n = 46) | 10.9% [3.6, 28.2] (n = 46) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 174 | 118 | 32.2% [21.9, 44.6] (n = 118) | 36.8% [27.7, 46.9] (n = 174) | 33.1% [22.4, 45.8] (n = 118) | 8.5% [3.7, 18.4] (n = 118) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 392 | 359 | 31.2% [25.0, 38.2] (n = 359) | 43.1% [36.6, 49.9] (n = 392) | 18.9% [13.9, 25.3] (n = 359) | 2.2% [0.9, 5.6] (n = 359) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 94 | 40 | 30.0% [14.5, 51.9] (n = 40) | 36.2% [24.2, 50.2] (n = 94) | 30.0% [14.5, 51.9] (n = 40) | 5.0% [0.9, 23.6] (n = 40) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 200 | 117 | 29.9% [20.0, 42.2] (n = 117) | 42.5% [33.4, 52.1] (n = 200) | 95.7% [87.7, 98.6] (n = 117) | 12.8% [6.7, 23.1] (n = 117) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 100 | 63 | 28.6% [16.1, 45.4] (n = 63) | 41.0% [28.8, 54.4] (n = 100) | 12.7% [5.1, 28.4] (n = 63) | 0.0% [0.0, 5.7] (n = 63) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 112 | 50 | 28.0% [14.3, 47.6] (n = 50) | 38.4% [26.9, 51.4] (n = 112) | 80.0% [60.9, 91.1] (n = 50) | 8.0% [2.2, 25.0] (n = 50) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 126 | 44 | 27.3% [13.1, 48.2] (n = 44) | 39.7% [28.7, 51.8] (n = 126) | 100.0% [92.0, 100.0] (n = 44) | 4.5% [0.8, 21.8] (n = 44) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 30 | 16 | 25.0% [7.1, 59.1] (n = 16) | 33.3% [15.2, 58.3] (n = 30) | 25.0% [7.1, 59.1] (n = 16) | 0.0% [0.0, 19.4] (n = 16) |  |
| undead_revenant | Undead | MODERATE | 19 | 108 | 41 | 24.4% [10.9, 45.9] (n = 41) | 38.0% [26.5, 50.9] (n = 108) | 19.5% [7.9, 40.8] (n = 41) | 14.6% [5.1, 35.3] (n = 41) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 86 | 33 | 24.2% [9.9, 48.3] (n = 33) | 41.9% [28.4, 56.7] (n = 86) | 18.2% [6.4, 42.0] (n = 33) | 6.1% [1.1, 27.6] (n = 33) |  |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 51 | 23.5% [11.3, 42.6] (n = 51) | 43.0% [31.8, 54.9] (n = 128) | 29.4% [15.6, 48.5] (n = 51) | 7.8% [2.2, 24.5] (n = 51) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 38 | 9 | 22.2% [4.1, 65.7] (n = 9) | 55.3% [34.5, 74.4] (n = 38) | 100.0% [70.1, 100.0] (n = 9) | 22.2% [4.1, 65.7] (n = 9) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 106 | 37 | 18.9% [7.4, 40.6] (n = 37) | 44.3% [32.4, 57.0] (n = 106) | 100.0% [90.6, 100.0] (n = 37) | 0.0% [0.0, 9.4] (n = 37) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 120 | 54 | 16.7% [7.4, 33.3] (n = 54) | 39.2% [28.1, 51.5] (n = 120) | 100.0% [93.4, 100.0] (n = 54) | 2.0% [0.4, 10.4] (n = 50) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 80 | 32 | 15.6% [5.2, 38.4] (n = 32) | 31.3% [19.2, 46.5] (n = 80) | 62.5% [38.8, 81.4] (n = 32) | 9.4% [2.4, 30.1] (n = 32) |  |
| demon_soul_taker | Demon | STRONG | 18 | 38 | 14 | 14.3% [2.6, 51.3] (n = 14) | 36.8% [19.1, 59.0] (n = 38) | 100.0% [78.5, 100.0] (n = 14) | 14.3% [2.6, 51.3] (n = 14) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 20 | 14 | 14.3% [2.6, 51.3] (n = 14) | 40.0% [16.8, 68.7] (n = 20) | 100.0% [78.5, 100.0] (n = 14) | 14.3% [2.6, 51.3] (n = 14) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 120 | 47 | 12.8% [4.4, 31.5] (n = 47) | 36.7% [25.9, 48.9] (n = 120) | 0.0% [0.0, 7.6] (n = 47) | 0.0% [0.0, 7.6] (n = 47) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 116 | 37 | 8.1% [2.1, 26.7] (n = 37) | 38.8% [27.4, 51.5] (n = 116) | 0.0% [0.0, 9.4] (n = 37) | 0.0% [0.0, 9.4] (n = 37) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 30 | 9 | 0.0% [0.0, 29.9] (n = 9) | 13.3% [3.7, 37.9] (n = 30) | 0.0% [0.0, 29.9] (n = 9) | 0.0% [0.0, 29.9] (n = 9) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 6 | 1 | 0.0% [0.0, 79.3] (n = 1) | 33.3% [6.1, 79.2] (n = 6) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 10 | 4 | 0.0% [0.0, 49.0] (n = 4) | 40.0% [11.8, 76.9] (n = 10) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 8 | 2 | 0.0% [0.0, 65.8] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 4 | 2 | 0.0% [0.0, 65.8] (n = 2) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 0.0% [0.0, 79.3] (n = 1) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 18 | 6 | 0.0% [0.0, 39.0] (n = 6) | 33.3% [13.8, 60.9] (n = 18) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1628 | 51.8% [48.6, 55.0] (n = 1628) | 23.7% [21.0, 26.6] (n = 1626) |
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
| flame-blade | universal | 3098 | 53.6% [51.5, 55.7] (n = 3098) | 25.4% [23.4, 27.5] (n = 3098) |
| iron-fortress | universal | 3072 | 48.8% [46.6, 51.0] (n = 3072) | 22.7% [20.8, 24.7] (n = 3072) |
| knight-aegis | Knight | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| knight-hold-the-line | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |
| lightning-dash | universal | 1604 | 57.9% [54.6, 61.1] (n = 1604) | 29.2% [26.2, 32.3] (n = 1604) |
| mage-arcane-surge | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| mage-counterspell | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| mech-adaptive-shift | Mech | 10 | 30.0% [8.6, 66.2] (n = 10) | 20.0% [6.6, 46.8] (n = 10) |
| mech-countermeasure | Mech | 10 | 50.0% [19.1, 80.9] (n = 10) | 30.0% [8.6, 66.2] (n = 10) |
| mirror-curse | universal | 1650 | 37.0% [34.0, 40.2] (n = 1650) | 14.7% [12.5, 17.2] (n = 1648) |
| ninja-assassins-mark | Ninja | 6 | 33.3% [6.1, 79.2] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| ninja-shadow-feint | Ninja | 10 | 40.0% [11.8, 76.9] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |
| ninja-smoke-screen | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-broadside | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | Pirate | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| pirate-victory-rum | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-focused-strike | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-perfect-parry | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| spell-shield | universal | 1626 | 41.7% [38.6, 44.8] (n = 1626) | 10.7% [8.8, 13.0] (n = 1610) |
| spirit-mind-fog | Spirit | 6 | 66.7% [20.8, 93.9] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | Spirit | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spirit-spirit-silence | Spirit | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| time-snare | universal | 1568 | 52.8% [49.5, 56.1] (n = 1568) | 24.1% [21.3, 27.2] (n = 1568) |
| undead-deathless | Undead | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| undead-grave-chill | Undead | 8 | 75.0% [30.1, 95.4] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |
| undead-raise-the-fallen | Undead | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | universal | 1616 | 52.5% [49.3, 55.8] (n = 1616) | 24.3% [21.6, 27.2] (n = 1612) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16095 |
| Duels per set | 3: 1213 (30.3%); 4: 1479 (37.0%); 5: 1308 (32.7%) |
| Seat 1 wins the set | 49.8% [49.5, 50.1] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.7, 50.0] (n = 16095) |
| Initial marker holder wins the set | 50.6% [50.3, 50.9] (n = 4000) |
| Marker holder wins a duel | 50.8% [50.6, 51.0] (n = 16095) |
| Tie-breaks | FINAL_SPEED: 825 (5.1%); NONE: 15026 (93.4%); PRIORITY_MARKER: 244 (1.5%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3136 | 2525 | 56.6% [53.7, 59.3] (n = 2525) |
| Celestial | 14602 | 4772 | 3953 | 48.1% [46.0, 50.1] (n = 3953) |
| Demon | 8428 | 2504 | 2008 | 46.0% [42.9, 49.0] (n = 2008) |
| Dragon | 14370 | 4590 | 3707 | 49.9% [47.7, 52.0] (n = 3707) |
| Knight | 8060 | 2520 | 1970 | 61.4% [58.4, 64.2] (n = 1970) |
| Mage | 7682 | 2302 | 1838 | 44.8% [41.7, 47.9] (n = 1838) |
| Mech | 13450 | 4488 | 3574 | 46.3% [44.1, 48.6] (n = 3574) |
| Ninja | 8206 | 2956 | 2389 | 47.9% [45.1, 50.7] (n = 2389) |
| Pirate | 7680 | 2570 | 2086 | 49.5% [46.5, 52.4] (n = 2086) |
| Samurai | 8100 | 2882 | 2315 | 45.5% [42.5, 48.5] (n = 2315) |
| Spirit | 13498 | 4770 | 3857 | 54.1% [52.0, 56.1] (n = 3857) |
| Undead | 7694 | 2510 | 1968 | 50.5% [47.4, 53.5] (n = 1968) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 94 | 18.1% [9.9, 30.8] (n = 94) |
| 2+1+1+1 | 674 | 17.2% [13.8, 21.3] (n = 674) |
| 2+2+1 | 798 | 33.3% [29.1, 37.9] (n = 798) |
| 3+1+1 | 716 | 36.0% [31.5, 40.9] (n = 716) |
| 3+2 | 2142 | 51.6% [49.1, 54.1] (n = 2142) |
| 4+1 | 1686 | 46.6% [43.6, 49.5] (n = 1686) |
| 5 | 1890 | 76.9% [74.5, 79.1] (n = 1890) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 5060 |
| partnership qualifies | 1518 |
| two factions with two fighters, not partners | 1422 |

| Deck archetype | Set win rate |
|---|---|
| duo | 69.3% [66.4, 72.0] (n = 1604) |
| pair-duo | 62.9% [60.0, 65.8] (n = 1638) |
| quad | 42.5% [39.5, 45.6] (n = 1610) |
| random | 26.9% [24.2, 29.7] (n = 1594) |
| ready | 47.9% [44.9, 51.0] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32190 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6491 | 20.2% | 6433 | 33 | 25 | 40.7% [39.2, 42.3] (n = 6491) |
| tier II | 14868 | 46.2% | 14798 | 70 | 0 | 51.0% [50.2, 51.8] (n = 14868) |
| tier III | 7484 | 23.2% | 7457 | 27 | 0 | 64.8% [63.4, 66.2] (n = 7484) |
| partnership | 6008 | 18.7% | 5971 | 33 | 4 | 55.0% [53.3, 56.6] (n = 6008) |
| pair same-faction | 8753 | 27.2% | 8715 | 26 | 12 | 50.5% [49.9, 51.1] (n = 8753) |
| pair cross-faction | 3182 | 9.9% | 3142 | 18 | 22 | 42.2% [40.1, 44.4] (n = 3182) |
| chain 1-faction | 9484 | 29.5% | 9432 | 52 | 0 | 59.2% [58.4, 60.0] (n = 9484) |
| chain 2-faction | 82 | 0.3% | 82 | 0 | 0 | 72.0% [57.0, 83.2] (n = 82) |
| chain 3-faction | 12 | 0.0% | 12 | 0 | 0 | 66.7% [30.0, 90.3] (n = 12) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11935 / 9578 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 92 (1.0%); pair same-faction: 9484 (99.0%) |
| Most selected synergies | celestial-host-ii (2219), spirit-veil-ii (1912), dragon-roost-ii (1800), mech-assembly-ii (1742), heavenly-chorus (1200), beast-wild-pack-ii (1187), dragonflight (1131), guardian-choir (1123) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1661 (5.2%); 1: 9184 (28.5%); 2: 16855 (52.4%); 3: 4490 (13.9%) |
| Duel win rate with 0 synergies | 24.8% [22.4, 27.4] (n = 1661) |
| Duel win rate with 1 synergies | 43.5% [42.7, 44.3] (n = 9184) |
| Duel win rate with 2 synergies | 54.8% [54.2, 55.4] (n = 16855) |
| Duel win rate with 3 synergies | 54.6% [52.7, 56.5] (n = 4490) |
| Applied effects on a fighter | mean 3.59, sd 1.60 |
| Own sources with an applied effect | mean 2.63, sd 1.12 |
| Own synergies decided the duel (winner flips without them) | 34.8% [34.2, 35.3] (n = 30529) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 42; magic card: 40; own ability: 42; own magic: 40 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 293 (1.8%); no counter: 5877 (36.5%); one side's counter bonus applied: 9925 (61.7%) |
| The sole counter bonus wins the duel | 80.5% [79.4, 81.6] (n = 9925) |
| Counter cycle | normal: 16095 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 35.8% [35.5, 36.2] (n = 32190) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11540) |
| Own magic decided the duel | 20.4% [19.5, 21.3] (n = 11500) |
| Suppressed committed magic | armor-shatter: 28; beast-feral-rage: 1; beast-savage-bite: 5; celestial-divine-blessing: 4; celestial-purify: 2; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-tyrants-roar: 2; flame-blade: 57; iron-fortress: 42; knight-aegis: 2; knight-hold-the-line: 2; lightning-dash: 27; mage-counterspell: 2; mage-transmutation: 2; mech-countermeasure: 2; mech-overclock: 2; mirror-curse: 19; ninja-assassins-mark: 2; pirate-victory-rum: 8; samurai-perfect-parry: 2; samurai-unwavering-blade: 8; spell-shield: 20; spirit-mind-fog: 2; time-snare: 23; undead-deathless: 1; undead-grave-chill: 2; undead-raise-the-fallen: 1; weakening-curse: 27 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 861 | 43.6% [39.1, 48.1] (n = 861) |
| beast-feral-rage | 85 | 80.0% [66.0, 89.2] (n = 85) |
| beast-pack-call | 68 | 83.8% [68.7, 92.5] (n = 68) |
| beast-savage-bite | 56 | 87.5% [71.5, 95.1] (n = 56) |
| celestial-divine-blessing | 80 | 67.5% [52.4, 79.7] (n = 80) |
| celestial-last-light | 54 | 77.8% [59.2, 89.4] (n = 54) |
| celestial-purify | 89 | 59.6% [45.3, 72.4] (n = 89) |
| demon-blood-pact | 68 | 69.1% [52.6, 81.9] (n = 68) |
| demon-damnation | 48 | 58.3% [38.8, 75.5] (n = 48) |
| demon-hex-of-ruin | 74 | 59.5% [43.5, 73.7] (n = 74) |
| dragon-dragonfire | 114 | 74.6% [62.1, 84.0] (n = 114) |
| dragon-dragonscale | 95 | 76.8% [63.8, 86.2] (n = 95) |
| dragon-tyrants-roar | 104 | 54.8% [41.8, 67.2] (n = 104) |
| flame-blade | 2354 | 48.5% [46.0, 50.9] (n = 2354) |
| iron-fortress | 1495 | 50.4% [47.2, 53.6] (n = 1495) |
| knight-aegis | 58 | 62.1% [44.0, 77.3] (n = 58) |
| knight-hold-the-line | 44 | 77.3% [56.6, 89.9] (n = 44) |
| knight-rally-banner | 80 | 95.0% [83.5, 98.6] (n = 80) |
| lightning-dash | 887 | 45.1% [40.7, 49.5] (n = 887) |
| mage-arcane-surge | 70 | 81.4% [66.1, 90.8] (n = 70) |
| mage-counterspell | 77 | 85.7% [71.9, 93.4] (n = 77) |
| mage-transmutation | 57 | 36.8% [22.0, 54.7] (n = 57) |
| mech-adaptive-shift | 74 | 51.4% [35.9, 66.6] (n = 74) |
| mech-countermeasure | 70 | 71.4% [55.0, 83.6] (n = 70) |
| mech-overclock | 83 | 65.1% [50.3, 77.4] (n = 83) |
| mirror-curse | 874 | 33.3% [29.3, 37.6] (n = 874) |
| ninja-assassins-mark | 68 | 58.8% [42.2, 73.6] (n = 68) |
| ninja-shadow-feint | 79 | 67.1% [51.5, 79.6] (n = 79) |
| ninja-smoke-screen | 78 | 66.7% [51.0, 79.4] (n = 78) |
| pirate-broadside | 70 | 65.7% [49.1, 79.2] (n = 70) |
| pirate-plunder | 48 | 79.2% [59.6, 90.7] (n = 48) |
| pirate-victory-rum | 60 | 68.3% [50.8, 81.9] (n = 60) |
| samurai-focused-strike | 64 | 59.4% [42.3, 74.5] (n = 64) |
| samurai-perfect-parry | 90 | 70.0% [55.7, 81.3] (n = 90) |
| samurai-unwavering-blade | 74 | 79.7% [64.6, 89.4] (n = 74) |
| spell-shield | 832 | 33.9% [29.7, 38.3] (n = 832) |
| spirit-mind-fog | 74 | 74.3% [58.7, 85.5] (n = 74) |
| spirit-phantom-ward | 55 | 81.8% [63.9, 92.0] (n = 55) |
| spirit-spirit-silence | 88 | 79.5% [65.5, 88.8] (n = 88) |
| time-snare | 813 | 45.4% [40.8, 50.0] (n = 813) |
| undead-deathless | 71 | 57.7% [42.3, 71.8] (n = 71) |
| undead-grave-chill | 80 | 65.0% [49.5, 77.9] (n = 80) |
| undead-raise-the-fallen | 70 | 65.7% [49.7, 78.8] (n = 70) |
| weakening-curse | 807 | 41.0% [36.5, 45.7] (n = 807) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3105 (19.3%); chaotic-battlefield: 3290 (20.4%); heavy-fog: 3263 (20.3%); knights-kingdom: 3178 (19.7%); wind-festival: 3259 (20.2%) |
| Chosen by the previous loser | blood-moon: 2339; chaotic-battlefield: 2484; heavy-fog: 2417; knights-kingdom: 2410; wind-festival: 2445 |
| The chooser wins the duel | 47.5% [46.2, 48.8] (n = 12095) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.71, sd 5.24; max 68 |
| Loser's power | mean 32.84, sd 4.54 |
| Margin | mean 4.87, sd 3.95; max 30 |
| Final power quantiles (10/25/50/75/90%) | 29 / 32 / 35 / 39 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.1% [48.6, 49.7] (n = 19196) |
| strength MODERATE | 49.6% [48.6, 50.6] (n = 9952) |
| strength STRONG | 57.3% [54.5, 60.1] (n = 2170) |
| strength EXCEPTIONAL | 55.5% [50.9, 60.0] (n = 872) |
| stat total 15 | 54.4% [47.1, 61.6] (n = 340) |
| stat total 16 | 56.2% [50.2, 62.0] (n = 532) |
| stat total 17 | 48.9% [41.4, 56.5] (n = 323) |
| stat total 18 | 58.8% [55.8, 61.8] (n = 1847) |
| stat total 19 | 48.8% [47.4, 50.3] (n = 6340) |
| stat total 20 | 50.9% [48.9, 53.0] (n = 3612) |
| stat total 21 | 49.2% [48.5, 49.9] (n = 17193) |
| stat total 22 | 48.7% [45.8, 51.6] (n = 2003) |
| submitted stance ATTACK | 50.0% [49.2, 50.9] (n = 14412) |
| submitted stance DEFENSE | 54.2% [52.9, 55.4] (n = 8671) |
| submitted stance SPEED | 46.0% [44.8, 47.2] (n = 9107) |
| Own ability decisive (all fighters) | 13.6% [13.1, 14.1] (n = 32148) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 102 | 67 | 92.5% [79.7, 97.5] (n = 67) | 71.6% [58.2, 82.0] (n = 102) | 100.0% [94.6, 100.0] (n = 67) | 50.7% [34.9, 66.4] (n = 67) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 48 | 26 | 92.3% [66.7, 98.6] (n = 26) | 79.2% [59.5, 90.8] (n = 48) | 100.0% [87.1, 100.0] (n = 26) | 61.5% [35.5, 82.3] (n = 26) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 44 | 29 | 86.2% [61.1, 96.1] (n = 29) | 70.5% [50.1, 85.0] (n = 44) | 100.0% [88.3, 100.0] (n = 29) | 74.1% [48.1, 89.8] (n = 27) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 70 | 51 | 82.4% [64.4, 92.3] (n = 51) | 68.6% [52.6, 81.1] (n = 70) | 100.0% [93.0, 100.0] (n = 51) | 51.0% [33.2, 68.6] (n = 51) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 126 | 90 | 82.2% [68.7, 90.7] (n = 90) | 69.8% [57.6, 79.8] (n = 126) | 54.4% [40.3, 67.9] (n = 90) | 22.2% [12.5, 36.3] (n = 90) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 30 | 80.0% [54.8, 93.0] (n = 30) | 60.9% [40.8, 77.8] (n = 46) | 100.0% [88.6, 100.0] (n = 30) | 73.3% [48.0, 89.1] (n = 30) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 52 | 26 | 76.9% [49.7, 91.8] (n = 26) | 65.4% [46.9, 80.1] (n = 52) | 100.0% [87.1, 100.0] (n = 26) | 76.9% [49.7, 91.8] (n = 26) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 106 | 96 | 75.0% [61.2, 85.1] (n = 96) | 64.2% [50.7, 75.7] (n = 106) | 77.1% [63.5, 86.7] (n = 96) | 17.7% [9.5, 30.5] (n = 96) |  |
| mage_storm_caller | Mage | STRONG | 18 | 86 | 64 | 75.0% [57.9, 86.7] (n = 64) | 44.2% [30.4, 58.9] (n = 86) | 100.0% [94.3, 100.0] (n = 64) | 53.1% [36.4, 69.1] (n = 64) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 276 | 233 | 74.7% [66.2, 81.6] (n = 233) | 51.4% [43.2, 59.6] (n = 276) | 98.7% [95.2, 99.7] (n = 233) | 25.8% [18.9, 34.1] (n = 233) | high |
| celestial_choir_herald | Celestial | MODERATE | 19 | 146 | 114 | 74.6% [62.0, 84.0] (n = 114) | 54.1% [43.0, 64.8] (n = 146) | 100.0% [96.7, 100.0] (n = 114) | 34.2% [23.4, 46.9] (n = 114) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 62 | 38 | 73.7% [51.2, 88.2] (n = 38) | 66.1% [48.8, 80.0] (n = 62) | 100.0% [90.8, 100.0] (n = 38) | 47.4% [27.3, 68.3] (n = 38) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 254 | 176 | 73.3% [63.3, 81.4] (n = 176) | 61.8% [53.2, 69.7] (n = 254) | 97.7% [92.1, 99.4] (n = 176) | 17.6% [11.1, 26.8] (n = 176) | high |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 134 | 108 | 73.1% [60.2, 83.0] (n = 108) | 55.2% [43.4, 66.5] (n = 134) | 100.0% [96.6, 100.0] (n = 108) | 38.9% [27.5, 51.7] (n = 108) | high |
| spirit_wind_kami | Spirit | STRONG | 18 | 106 | 81 | 71.6% [56.3, 83.2] (n = 81) | 64.2% [50.9, 75.5] (n = 106) | 100.0% [95.5, 100.0] (n = 81) | 34.6% [21.4, 50.6] (n = 81) |  |
| demon_soul_taker | Demon | STRONG | 18 | 94 | 68 | 70.6% [53.8, 83.2] (n = 68) | 51.1% [37.2, 64.7] (n = 94) | 97.1% [85.1, 99.5] (n = 68) | 35.3% [21.5, 52.1] (n = 68) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 228 | 194 | 70.1% [60.5, 78.2] (n = 194) | 55.7% [46.7, 64.4] (n = 228) | 99.0% [94.4, 99.8] (n = 194) | 35.1% [26.2, 45.0] (n = 194) | high |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 86 | 60 | 70.0% [52.2, 83.3] (n = 60) | 62.8% [48.6, 75.1] (n = 86) | 96.7% [83.3, 99.4] (n = 60) | 53.3% [36.3, 69.7] (n = 60) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 138 | 122 | 68.9% [56.4, 79.1] (n = 122) | 58.0% [46.7, 68.5] (n = 138) | 98.4% [91.3, 99.7] (n = 122) | 19.7% [11.7, 31.2] (n = 122) | high |
| beast_alpha_wolf | Beast | STRONG | 18 | 106 | 64 | 68.8% [51.4, 82.1] (n = 64) | 58.5% [45.1, 70.7] (n = 106) | 84.4% [68.2, 93.1] (n = 64) | 34.4% [20.4, 51.7] (n = 64) |  |
| undead_grave_warden | Undead | STRONG | 18 | 74 | 48 | 68.8% [49.2, 83.3] (n = 48) | 60.8% [45.0, 74.6] (n = 74) | 100.0% [92.6, 100.0] (n = 48) | 37.5% [21.7, 56.4] (n = 48) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 136 | 114 | 68.4% [55.8, 78.8] (n = 114) | 42.6% [31.7, 54.3] (n = 136) | 94.7% [85.6, 98.2] (n = 114) | 33.3% [22.4, 46.4] (n = 114) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 854 | 721 | 68.1% [63.2, 72.6] (n = 721) | 56.6% [52.1, 61.0] (n = 854) | 46.3% [41.1, 51.6] (n = 721) | 33.2% [28.5, 38.3] (n = 717) | high |
| mage_chronomancer | Mage | STRONG | 17 | 62 | 36 | 66.7% [43.7, 83.7] (n = 36) | 51.6% [34.8, 68.0] (n = 62) | 100.0% [90.4, 100.0] (n = 36) | 55.6% [33.7, 75.4] (n = 36) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 282 | 260 | 65.0% [56.5, 72.6] (n = 260) | 54.6% [46.6, 62.4] (n = 282) | 74.6% [66.5, 81.3] (n = 260) | 16.2% [10.9, 23.3] (n = 260) | high |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 108 | 74 | 64.9% [48.8, 78.2] (n = 74) | 60.2% [47.0, 72.0] (n = 108) | 100.0% [95.1, 100.0] (n = 74) | 47.1% [31.4, 63.3] (n = 68) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 316 | 266 | 64.7% [56.1, 72.3] (n = 266) | 56.3% [48.7, 63.7] (n = 316) | 23.3% [16.9, 31.2] (n = 266) | 6.0% [3.1, 11.4] (n = 266) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 92 | 62 | 64.5% [46.9, 78.9] (n = 62) | 59.8% [45.6, 72.5] (n = 92) | 100.0% [94.2, 100.0] (n = 62) | 17.7% [8.3, 33.9] (n = 62) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 254 | 179 | 64.2% [54.0, 73.3] (n = 179) | 49.6% [41.1, 58.1] (n = 254) | 100.0% [97.9, 100.0] (n = 179) | 33.0% [24.2, 43.0] (n = 179) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 33 | 63.6% [41.0, 81.5] (n = 33) | 60.6% [44.2, 74.9] (n = 66) | 100.0% [89.6, 100.0] (n = 33) | 48.5% [28.3, 69.2] (n = 33) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 292 | 250 | 63.6% [55.2, 71.2] (n = 250) | 53.8% [45.9, 61.4] (n = 292) | 100.0% [98.5, 100.0] (n = 250) | 19.2% [13.3, 26.8] (n = 250) | high |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 434 | 381 | 63.5% [56.6, 69.9] (n = 381) | 50.0% [43.7, 56.3] (n = 434) | 98.4% [95.5, 99.5] (n = 381) | 27.0% [21.4, 33.5] (n = 381) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 140 | 100 | 63.0% [49.5, 74.7] (n = 100) | 65.0% [53.4, 75.1] (n = 140) | 89.0% [77.7, 94.9] (n = 100) | 33.0% [21.9, 46.3] (n = 100) |  |
| beast_cave_bear | Beast | WEAK | 21 | 312 | 290 | 62.8% [54.7, 70.2] (n = 290) | 54.8% [47.2, 62.2] (n = 312) | 100.0% [98.7, 100.0] (n = 290) | 21.0% [15.2, 28.4] (n = 290) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 274 | 240 | 62.5% [53.5, 70.7] (n = 240) | 65.7% [57.7, 72.9] (n = 274) | 12.1% [7.5, 19.0] (n = 240) | 4.2% [1.8, 9.3] (n = 240) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 258 | 212 | 62.3% [52.9, 70.8] (n = 212) | 53.9% [45.4, 62.1] (n = 258) | 98.1% [93.4, 99.5] (n = 212) | 23.6% [16.7, 32.2] (n = 212) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 170 | 113 | 61.9% [49.0, 73.4] (n = 113) | 60.0% [49.5, 69.7] (n = 170) | 69.9% [57.0, 80.3] (n = 113) | 28.3% [18.3, 41.1] (n = 113) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 68 | 42 | 61.9% [40.9, 79.3] (n = 42) | 55.9% [39.5, 71.1] (n = 68) | 100.0% [91.6, 100.0] (n = 42) | 52.4% [32.4, 71.7] (n = 42) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 316 | 264 | 61.7% [53.3, 69.6] (n = 264) | 57.3% [49.6, 64.6] (n = 316) | 100.0% [98.6, 100.0] (n = 264) | 11.0% [6.7, 17.4] (n = 264) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 56 | 26 | 61.5% [35.5, 82.3] (n = 26) | 44.6% [28.3, 62.3] (n = 56) | 100.0% [87.1, 100.0] (n = 26) | 46.2% [23.2, 70.9] (n = 26) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 78 | 62 | 61.3% [43.0, 76.9] (n = 62) | 55.1% [40.3, 69.1] (n = 78) | 100.0% [94.2, 100.0] (n = 62) | 21.0% [10.4, 37.8] (n = 62) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 138 | 93 | 61.3% [47.2, 73.7] (n = 93) | 39.1% [28.5, 50.9] (n = 138) | 86.0% [73.6, 93.1] (n = 93) | 38.2% [25.6, 52.6] (n = 89) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 160 | 133 | 60.9% [49.2, 71.4] (n = 133) | 50.6% [40.4, 60.8] (n = 160) | 80.5% [69.4, 88.2] (n = 133) | 30.1% [20.6, 41.7] (n = 133) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 236 | 161 | 60.9% [50.2, 70.6] (n = 161) | 55.1% [46.6, 63.3] (n = 236) | 53.4% [42.4, 64.1] (n = 161) | 24.8% [16.8, 35.2] (n = 161) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 134 | 102 | 60.8% [47.3, 72.8] (n = 102) | 61.2% [49.6, 71.7] (n = 134) | 100.0% [96.4, 100.0] (n = 102) | 17.6% [9.5, 30.3] (n = 102) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 43 | 60.5% [40.3, 77.6] (n = 43) | 42.2% [27.5, 58.4] (n = 64) | 95.3% [77.8, 99.2] (n = 43) | 41.9% [24.3, 61.7] (n = 43) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 84 | 63 | 60.3% [43.1, 75.3] (n = 63) | 48.8% [34.6, 63.2] (n = 84) | 61.9% [44.6, 76.6] (n = 63) | 25.4% [13.5, 42.6] (n = 63) |  |
| undead_grave_digger | Undead | WEAK | 21 | 268 | 216 | 60.2% [50.7, 69.0] (n = 216) | 56.7% [48.6, 64.5] (n = 268) | 34.3% [26.0, 43.6] (n = 216) | 8.3% [4.5, 15.0] (n = 216) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 310 | 284 | 59.9% [52.0, 67.2] (n = 284) | 50.0% [42.6, 57.4] (n = 310) | 42.3% [34.4, 50.5] (n = 284) | 10.6% [6.5, 16.7] (n = 284) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 204 | 171 | 59.1% [48.6, 68.8] (n = 171) | 56.9% [47.3, 66.0] (n = 204) | 59.1% [48.5, 68.9] (n = 171) | 18.7% [11.9, 28.3] (n = 171) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 68 | 34 | 58.8% [36.0, 78.4] (n = 34) | 54.4% [38.3, 69.6] (n = 68) | 100.0% [89.8, 100.0] (n = 34) | 37.5% [18.5, 61.4] (n = 32) |  |
| mech_signal_relay | Mech | WEAK | 21 | 326 | 264 | 58.3% [49.9, 66.3] (n = 264) | 42.6% [35.5, 50.1] (n = 326) | 69.3% [61.0, 76.6] (n = 264) | 18.9% [13.3, 26.3] (n = 264) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 324 | 283 | 57.6% [49.5, 65.3] (n = 283) | 52.8% [45.3, 60.1] (n = 324) | 49.1% [41.1, 57.2] (n = 283) | 8.5% [5.0, 14.0] (n = 283) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 168 | 145 | 57.2% [46.2, 67.6] (n = 145) | 48.2% [38.1, 58.4] (n = 168) | 59.3% [47.9, 69.8] (n = 145) | 22.1% [14.3, 32.5] (n = 145) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 220 | 180 | 57.2% [47.1, 66.8] (n = 180) | 50.0% [40.9, 59.1] (n = 220) | 75.6% [66.0, 83.1] (n = 180) | 18.3% [11.8, 27.3] (n = 180) |  |
| beast_wild_boar | Beast | WEAK | 21 | 326 | 298 | 57.0% [49.0, 64.7] (n = 298) | 59.2% [51.6, 66.4] (n = 326) | 20.8% [15.1, 28.0] (n = 298) | 6.4% [3.5, 11.4] (n = 298) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 76 | 46 | 56.5% [36.8, 74.4] (n = 46) | 60.5% [44.7, 74.4] (n = 76) | 91.3% [73.2, 97.6] (n = 46) | 34.8% [18.8, 55.1] (n = 46) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 44 | 23 | 56.5% [30.2, 79.6] (n = 23) | 72.7% [51.8, 86.9] (n = 44) | 100.0% [85.7, 100.0] (n = 23) | 52.4% [26.1, 77.4] (n = 21) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 152 | 108 | 56.5% [43.4, 68.7] (n = 108) | 50.7% [39.7, 61.5] (n = 152) | 100.0% [96.6, 100.0] (n = 108) | 15.7% [8.5, 27.4] (n = 108) |  |
| knight_iron_charger | Knight | WEAK | 21 | 282 | 252 | 56.3% [47.8, 64.6] (n = 252) | 59.6% [51.5, 67.2] (n = 282) | 2.4% [0.8, 6.8] (n = 252) | 0.0% [0.0, 1.5] (n = 252) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 106 | 66 | 56.1% [39.6, 71.3] (n = 66) | 65.1% [51.8, 76.4] (n = 106) | 54.5% [38.0, 70.2] (n = 66) | 6.1% [1.7, 19.6] (n = 66) |  |
| undead_bone_archer | Undead | WEAK | 21 | 246 | 206 | 55.3% [45.6, 64.6] (n = 206) | 52.8% [44.2, 61.3] (n = 246) | 55.3% [45.6, 64.6] (n = 206) | 22.8% [15.9, 31.6] (n = 206) |  |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 163 | 55.2% [44.6, 65.4] (n = 163) | 48.4% [38.6, 58.3] (n = 186) | 51.5% [40.9, 62.0] (n = 163) | 12.9% [7.3, 21.7] (n = 163) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 54.8% [32.5, 75.4] (n = 31) | 67.9% [50.1, 81.6] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 48.4% [27.1, 70.2] (n = 31) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 506 | 417 | 54.4% [47.9, 60.8] (n = 417) | 54.5% [48.7, 60.3] (n = 506) | 40.8% [34.4, 47.4] (n = 417) | 22.3% [17.3, 28.3] (n = 417) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 90 | 70 | 54.3% [38.3, 69.5] (n = 70) | 60.0% [46.1, 72.5] (n = 90) | 100.0% [94.8, 100.0] (n = 70) | 27.1% [15.3, 43.4] (n = 70) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 368 | 297 | 53.9% [45.8, 61.7] (n = 297) | 53.5% [46.5, 60.4] (n = 368) | 67.7% [59.8, 74.7] (n = 297) | 11.8% [7.6, 17.9] (n = 297) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 134 | 82 | 53.7% [38.7, 67.9] (n = 82) | 46.3% [35.0, 57.9] (n = 134) | 46.3% [32.4, 60.9] (n = 82) | 18.3% [9.5, 32.3] (n = 82) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 54 | 30 | 53.3% [30.1, 75.2] (n = 30) | 55.6% [37.3, 72.4] (n = 54) | 100.0% [88.6, 100.0] (n = 30) | 46.7% [24.8, 69.9] (n = 30) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 832 | 668 | 53.1% [47.9, 58.3] (n = 668) | 46.6% [42.2, 51.2] (n = 832) | 38.0% [33.0, 43.3] (n = 668) | 8.7% [6.2, 12.1] (n = 668) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 140 | 96 | 53.1% [39.4, 66.4] (n = 96) | 50.0% [38.7, 61.3] (n = 140) | 79.2% [65.7, 88.3] (n = 96) | 15.6% [8.1, 28.0] (n = 96) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 94 | 64 | 53.1% [36.4, 69.1] (n = 64) | 52.1% [38.4, 65.6] (n = 94) | 68.8% [51.4, 82.1] (n = 64) | 43.8% [28.2, 60.7] (n = 64) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 406 | 353 | 53.0% [45.7, 60.1] (n = 353) | 50.7% [44.0, 57.4] (n = 406) | 35.1% [28.4, 42.5] (n = 353) | 1.4% [0.5, 4.2] (n = 353) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 444 | 381 | 52.8% [45.9, 59.5] (n = 381) | 59.9% [53.6, 65.9] (n = 444) | 0.0% [0.0, 1.0] (n = 381) | 0.0% [0.0, 1.0] (n = 381) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 348 | 256 | 52.7% [44.3, 61.0] (n = 256) | 55.2% [48.0, 62.2] (n = 348) | 96.9% [92.2, 98.8] (n = 256) | 26.0% [19.4, 33.9] (n = 254) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 38 | 52.6% [31.7, 72.7] (n = 38) | 53.3% [36.1, 69.8] (n = 60) | 100.0% [90.8, 100.0] (n = 38) | 38.9% [20.3, 61.4] (n = 36) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 306 | 268 | 52.6% [44.4, 60.7] (n = 268) | 47.4% [39.8, 55.1] (n = 306) | 100.0% [98.6, 100.0] (n = 268) | 14.2% [9.4, 20.9] (n = 268) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 68 | 42 | 52.4% [32.4, 71.7] (n = 42) | 52.9% [36.7, 68.6] (n = 68) | 95.2% [77.3, 99.2] (n = 42) | 47.6% [28.3, 67.6] (n = 42) |  |
| mech_logic_core | Mech | MODERATE | 20 | 442 | 342 | 52.3% [45.0, 59.6] (n = 342) | 48.9% [42.6, 55.1] (n = 442) | 58.8% [51.3, 65.9] (n = 342) | 15.8% [11.1, 22.0] (n = 342) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 88 | 62 | 51.6% [34.8, 68.0] (n = 62) | 43.2% [29.7, 57.8] (n = 88) | 87.1% [71.1, 94.9] (n = 62) | 20.0% [9.5, 37.3] (n = 60) |  |
| undead_banshee | Undead | STRONG | 18 | 102 | 62 | 51.6% [34.8, 68.0] (n = 62) | 44.1% [31.5, 57.6] (n = 102) | 100.0% [94.2, 100.0] (n = 62) | 41.9% [26.4, 59.2] (n = 62) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 180 | 144 | 51.4% [40.4, 62.2] (n = 144) | 44.4% [34.8, 54.5] (n = 180) | 90.3% [81.2, 95.2] (n = 144) | 19.4% [12.1, 29.7] (n = 144) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 258 | 228 | 51.3% [42.3, 60.2] (n = 228) | 60.1% [51.6, 68.0] (n = 258) | 22.8% [16.1, 31.2] (n = 228) | 3.5% [1.4, 8.7] (n = 228) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 62 | 39 | 51.3% [31.4, 70.8] (n = 39) | 48.4% [32.0, 65.2] (n = 62) | 100.0% [91.0, 100.0] (n = 39) | 10.3% [2.9, 30.7] (n = 39) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 332 | 281 | 51.2% [43.1, 59.4] (n = 281) | 47.3% [40.2, 54.5] (n = 332) | 92.2% [86.5, 95.6] (n = 281) | 17.4% [12.2, 24.3] (n = 281) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 132 | 99 | 50.5% [37.5, 63.5] (n = 99) | 48.5% [37.2, 59.9] (n = 132) | 37.4% [25.4, 51.1] (n = 99) | 10.1% [4.6, 20.8] (n = 99) |  |
| beast_silverback | Beast | MODERATE | 20 | 244 | 214 | 50.5% [41.1, 59.8] (n = 214) | 50.4% [41.7, 59.1] (n = 244) | 22.0% [15.2, 30.6] (n = 214) | 7.0% [3.6, 13.3] (n = 214) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 74 | 48 | 50.0% [31.4, 68.6] (n = 48) | 54.1% [38.4, 69.0] (n = 74) | 100.0% [92.6, 100.0] (n = 48) | 30.4% [15.6, 50.9] (n = 46) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 210 | 142 | 50.0% [38.9, 61.1] (n = 142) | 53.8% [44.6, 62.7] (n = 210) | 76.1% [65.0, 84.4] (n = 142) | 15.5% [8.9, 25.5] (n = 142) |  |
| mage_alchemist | Mage | STRONG | 18 | 72 | 48 | 50.0% [31.6, 68.4] (n = 48) | 47.2% [32.4, 62.6] (n = 72) | 100.0% [92.6, 100.0] (n = 48) | 18.8% [8.1, 37.7] (n = 48) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 70 | 44 | 50.0% [30.7, 69.3] (n = 44) | 41.4% [26.9, 57.6] (n = 70) | 100.0% [92.0, 100.0] (n = 44) | 36.4% [19.7, 57.1] (n = 44) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 138 | 96 | 50.0% [36.6, 63.4] (n = 96) | 44.2% [33.2, 55.8] (n = 138) | 95.8% [86.0, 98.8] (n = 96) | 21.9% [12.6, 35.2] (n = 96) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 404 | 329 | 49.5% [42.2, 56.9] (n = 329) | 46.8% [40.2, 53.5] (n = 404) | 40.4% [33.2, 48.1] (n = 329) | 9.4% [5.9, 14.6] (n = 329) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 856 | 725 | 49.4% [44.4, 54.4] (n = 725) | 48.0% [43.6, 52.4] (n = 856) | 21.9% [18.0, 26.4] (n = 725) | 7.0% [4.9, 10.0] (n = 725) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 818 | 712 | 49.3% [44.3, 54.3] (n = 712) | 50.2% [45.7, 54.8] (n = 818) | 0.8% [0.3, 2.4] (n = 712) | 0.3% [0.0, 1.6] (n = 712) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 94 | 69 | 49.3% [33.6, 65.1] (n = 69) | 51.1% [37.2, 64.7] (n = 94) | 40.6% [26.0, 57.1] (n = 69) | 18.8% [9.4, 34.3] (n = 69) |  |
| undead_ghoul | Undead | MODERATE | 19 | 148 | 124 | 49.2% [37.1, 61.4] (n = 124) | 44.6% [34.1, 55.6] (n = 148) | 98.4% [91.4, 99.7] (n = 124) | 16.9% [9.7, 28.0] (n = 124) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 146 | 98 | 49.0% [35.8, 62.3] (n = 98) | 54.8% [43.6, 65.5] (n = 146) | 98.0% [89.3, 99.6] (n = 98) | 21.7% [12.4, 35.2] (n = 92) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 382 | 315 | 48.9% [41.4, 56.4] (n = 315) | 45.3% [38.6, 52.1] (n = 382) | 89.8% [84.2, 93.6] (n = 315) | 16.5% [11.6, 22.9] (n = 315) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 366 | 315 | 48.9% [41.3, 56.5] (n = 315) | 48.4% [41.4, 55.3] (n = 366) | 28.6% [22.1, 36.1] (n = 315) | 4.1% [2.0, 8.1] (n = 315) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 370 | 322 | 48.8% [41.4, 56.2] (n = 322) | 43.8% [37.1, 50.8] (n = 370) | 0.0% [0.0, 1.2] (n = 322) | 0.0% [0.0, 1.2] (n = 322) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 70 | 39 | 48.7% [28.8, 69.1] (n = 39) | 51.4% [36.0, 66.6] (n = 70) | 94.9% [75.9, 99.1] (n = 39) | 35.9% [19.1, 57.0] (n = 39) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 316 | 275 | 48.4% [40.5, 56.3] (n = 275) | 46.5% [39.2, 54.0] (n = 316) | 45.5% [37.5, 53.7] (n = 275) | 6.9% [3.8, 12.1] (n = 275) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 362 | 314 | 48.1% [40.5, 55.7] (n = 314) | 53.3% [46.2, 60.3] (n = 362) | 28.3% [21.9, 35.8] (n = 314) | 11.1% [7.2, 16.9] (n = 314) |  |
| mech_gear_scout | Mech | WEAK | 21 | 772 | 621 | 47.8% [42.5, 53.2] (n = 621) | 46.4% [41.9, 50.9] (n = 772) | 98.1% [95.8, 99.1] (n = 621) | 18.7% [14.9, 23.1] (n = 621) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 298 | 254 | 47.6% [39.2, 56.2] (n = 254) | 48.3% [40.9, 55.8] (n = 298) | 7.5% [4.1, 13.3] (n = 254) | 2.4% [0.8, 6.7] (n = 254) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 848 | 688 | 47.4% [42.3, 52.5] (n = 688) | 52.6% [48.2, 57.0] (n = 848) | 21.9% [17.9, 26.6] (n = 688) | 4.5% [2.8, 7.2] (n = 688) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 260 | 47.3% [39.0, 55.8] (n = 260) | 48.0% [40.5, 55.7] (n = 306) | 25.4% [18.7, 33.5] (n = 260) | 3.5% [1.5, 8.0] (n = 260) |  |
| mech_steam_golem | Mech | WEAK | 21 | 296 | 273 | 47.3% [39.3, 55.4] (n = 273) | 52.7% [45.0, 60.3] (n = 296) | 6.6% [3.5, 12.1] (n = 273) | 2.2% [0.7, 6.3] (n = 273) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 284 | 242 | 47.1% [38.4, 56.0] (n = 242) | 50.0% [42.0, 58.0] (n = 284) | 99.2% [95.5, 99.9] (n = 242) | 21.1% [14.8, 29.1] (n = 242) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 312 | 261 | 46.7% [38.6, 55.1] (n = 261) | 55.8% [48.3, 63.0] (n = 312) | 38.7% [30.8, 47.2] (n = 261) | 8.0% [4.5, 13.9] (n = 261) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 144 | 105 | 46.7% [33.9, 59.9] (n = 105) | 46.5% [35.7, 57.7] (n = 144) | 29.5% [19.0, 42.8] (n = 105) | 5.7% [2.0, 15.5] (n = 105) |  |
| beast_den_mother | Beast | MODERATE | 20 | 224 | 170 | 46.5% [36.4, 56.8] (n = 170) | 52.2% [43.1, 61.2] (n = 224) | 67.1% [56.5, 76.1] (n = 170) | 5.4% [2.5, 11.0] (n = 168) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 134 | 95 | 46.3% [33.2, 59.9] (n = 95) | 56.7% [45.0, 67.7] (n = 134) | 78.9% [65.4, 88.1] (n = 95) | 8.4% [3.3, 19.7] (n = 95) |  |
| mage_ley_walker | Mage | WEAK | 21 | 304 | 240 | 45.8% [37.2, 54.7] (n = 240) | 51.6% [44.0, 59.2] (n = 304) | 38.3% [30.1, 47.3] (n = 240) | 14.2% [9.2, 21.3] (n = 240) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 272 | 236 | 45.3% [36.8, 54.1] (n = 236) | 45.2% [37.4, 53.3] (n = 272) | 20.3% [14.0, 28.6] (n = 236) | 2.5% [0.9, 7.2] (n = 236) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 456 | 380 | 45.3% [38.6, 52.1] (n = 380) | 42.8% [36.8, 48.9] (n = 456) | 25.5% [19.7, 32.3] (n = 380) | 7.9% [4.9, 12.6] (n = 380) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 304 | 237 | 45.1% [36.6, 54.0] (n = 237) | 44.4% [37.0, 52.1] (n = 304) | 51.9% [43.0, 60.7] (n = 237) | 15.2% [9.9, 22.6] (n = 237) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 156 | 120 | 45.0% [33.1, 57.5] (n = 120) | 46.2% [35.7, 57.0] (n = 156) | 82.5% [71.2, 90.0] (n = 120) | 11.9% [5.9, 22.5] (n = 118) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 300 | 260 | 44.6% [36.6, 52.9] (n = 260) | 49.3% [41.8, 56.9] (n = 300) | 39.2% [31.1, 48.0] (n = 260) | 6.9% [3.8, 12.2] (n = 260) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 362 | 337 | 44.2% [37.1, 51.6] (n = 337) | 45.0% [38.1, 52.1] (n = 362) | 23.4% [17.7, 30.4] (n = 337) | 0.0% [0.0, 1.1] (n = 337) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 334 | 299 | 44.1% [36.5, 52.1] (n = 299) | 44.6% [37.5, 51.9] (n = 334) | 30.4% [23.6, 38.3] (n = 299) | 10.4% [6.5, 16.1] (n = 299) |  |
| mech_siege_frame | Mech | STRONG | 18 | 244 | 177 | 44.1% [34.4, 54.2] (n = 177) | 38.9% [31.0, 47.5] (n = 244) | 72.9% [62.8, 81.1] (n = 177) | 18.6% [12.0, 27.8] (n = 177) |  |
| mech_power_converter | Mech | MODERATE | 19 | 130 | 84 | 44.0% [30.3, 58.8] (n = 84) | 54.6% [42.7, 66.0] (n = 130) | 100.0% [95.6, 100.0] (n = 84) | 20.2% [11.0, 34.3] (n = 84) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 146 | 128 | 43.8% [32.3, 55.9] (n = 128) | 55.5% [44.2, 66.3] (n = 146) | 95.3% [87.1, 98.4] (n = 128) | 20.3% [12.3, 31.7] (n = 128) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 58 | 46 | 43.5% [25.6, 63.2] (n = 46) | 43.1% [27.2, 60.6] (n = 58) | 95.7% [79.0, 99.2] (n = 46) | 34.8% [18.8, 55.1] (n = 46) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 324 | 283 | 43.1% [35.5, 51.0] (n = 283) | 46.6% [39.4, 53.9] (n = 324) | 22.3% [16.1, 30.0] (n = 283) | 2.8% [1.1, 7.0] (n = 283) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 336 | 295 | 43.1% [35.5, 50.9] (n = 295) | 44.6% [37.5, 52.0] (n = 336) | 8.1% [4.8, 13.5] (n = 295) | 1.0% [0.3, 3.8] (n = 295) |  |
| undead_wraith | Undead | MODERATE | 19 | 134 | 100 | 43.0% [30.4, 56.6] (n = 100) | 44.8% [33.6, 56.5] (n = 134) | 34.0% [22.4, 47.8] (n = 100) | 13.0% [6.4, 24.7] (n = 100) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 296 | 254 | 42.9% [34.6, 51.7] (n = 254) | 47.0% [39.3, 54.8] (n = 296) | 41.7% [33.7, 50.2] (n = 254) | 9.4% [5.5, 15.7] (n = 254) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 216 | 162 | 42.6% [32.5, 53.3] (n = 162) | 44.4% [35.5, 53.8] (n = 216) | 25.3% [17.1, 35.7] (n = 162) | 6.8% [3.1, 14.2] (n = 162) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 176 | 137 | 42.3% [31.5, 53.9] (n = 137) | 47.7% [37.9, 57.7] (n = 176) | 97.1% [90.0, 99.2] (n = 137) | 27.7% [18.8, 38.8] (n = 137) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 318 | 265 | 42.3% [34.2, 50.8] (n = 265) | 48.4% [41.1, 55.9] (n = 318) | 12.1% [7.6, 18.7] (n = 265) | 7.5% [4.1, 13.3] (n = 265) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 116 | 42.2% [30.4, 55.0] (n = 116) | 53.6% [43.0, 63.9] (n = 166) | 25.0% [15.7, 37.4] (n = 116) | 1.7% [0.3, 9.1] (n = 116) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 320 | 270 | 42.2% [34.4, 50.5] (n = 270) | 48.1% [40.7, 55.6] (n = 320) | 41.5% [33.6, 49.8] (n = 270) | 10.4% [6.4, 16.3] (n = 270) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 138 | 119 | 42.0% [30.5, 54.4] (n = 119) | 48.6% [37.4, 59.9] (n = 138) | 28.6% [18.3, 41.6] (n = 119) | 11.8% [5.9, 22.1] (n = 119) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 840 | 695 | 42.0% [37.1, 47.1] (n = 695) | 45.1% [40.8, 49.5] (n = 840) | 63.2% [58.0, 68.1] (n = 695) | 16.4% [13.0, 20.5] (n = 695) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 288 | 254 | 41.7% [33.7, 50.3] (n = 254) | 45.1% [37.5, 53.0] (n = 288) | 30.7% [23.3, 39.3] (n = 254) | 3.9% [1.7, 8.9] (n = 254) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 224 | 168 | 41.7% [31.8, 52.2] (n = 168) | 46.4% [37.7, 55.4] (n = 224) | 47.0% [36.8, 57.5] (n = 168) | 10.7% [5.7, 19.1] (n = 168) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 72 | 48 | 41.7% [24.5, 61.2] (n = 48) | 55.6% [39.6, 70.5] (n = 72) | 100.0% [92.6, 100.0] (n = 48) | 20.8% [9.2, 40.5] (n = 48) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 29 | 41.4% [20.7, 65.7] (n = 29) | 40.7% [24.5, 59.3] (n = 54) | 93.1% [69.4, 98.8] (n = 29) | 34.5% [15.8, 59.6] (n = 29) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 119 | 41.2% [29.6, 53.8] (n = 119) | 44.3% [33.9, 55.3] (n = 158) | 46.2% [34.2, 58.7] (n = 119) | 13.4% [7.1, 23.9] (n = 119) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 152 | 112 | 41.1% [29.8, 53.4] (n = 112) | 52.0% [41.6, 62.2] (n = 152) | 38.4% [27.5, 50.6] (n = 112) | 6.3% [2.4, 15.1] (n = 112) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 816 | 702 | 41.0% [36.2, 46.0] (n = 702) | 44.6% [40.3, 49.0] (n = 816) | 30.3% [25.7, 35.4] (n = 702) | 7.1% [4.9, 10.3] (n = 702) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 126 | 98 | 40.8% [28.2, 54.8] (n = 98) | 39.7% [28.5, 52.0] (n = 126) | 98.0% [89.3, 99.6] (n = 98) | 22.4% [13.0, 35.9] (n = 98) |  |
| undead_revenant | Undead | MODERATE | 19 | 138 | 96 | 40.6% [28.3, 54.3] (n = 96) | 44.9% [34.2, 56.1] (n = 138) | 27.1% [16.7, 40.7] (n = 96) | 12.5% [5.9, 24.4] (n = 96) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 200 | 174 | 40.2% [30.5, 50.7] (n = 174) | 49.0% [39.5, 58.6] (n = 200) | 2.3% [0.6, 8.0] (n = 174) | 1.1% [0.2, 6.2] (n = 174) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 128 | 103 | 39.8% [27.8, 53.1] (n = 103) | 45.3% [34.2, 56.9] (n = 128) | 51.5% [38.5, 64.3] (n = 103) | 7.8% [3.1, 18.4] (n = 103) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 144 | 116 | 39.7% [28.3, 52.3] (n = 116) | 50.0% [39.0, 61.0] (n = 144) | 96.6% [88.5, 99.0] (n = 116) | 11.2% [5.5, 21.6] (n = 116) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 28 | 39.3% [19.4, 63.5] (n = 28) | 47.8% [29.2, 67.0] (n = 46) | 100.0% [87.9, 100.0] (n = 28) | 25.0% [10.0, 49.9] (n = 28) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 316 | 274 | 39.1% [31.4, 47.3] (n = 274) | 49.4% [41.8, 56.9] (n = 316) | 31.8% [24.4, 40.1] (n = 274) | 17.2% [11.8, 24.2] (n = 274) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 42 | 31 | 38.7% [19.2, 62.7] (n = 31) | 40.5% [22.9, 60.8] (n = 42) | 80.6% [56.0, 93.2] (n = 31) | 25.8% [10.6, 50.6] (n = 31) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 74 | 52 | 38.5% [22.4, 57.5] (n = 52) | 48.6% [33.4, 64.1] (n = 74) | 96.2% [81.1, 99.3] (n = 52) | 26.9% [13.7, 46.1] (n = 52) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 264 | 226 | 38.1% [29.9, 46.9] (n = 226) | 47.7% [39.6, 55.9] (n = 264) | 27.0% [19.7, 35.7] (n = 226) | 4.9% [2.3, 9.9] (n = 226) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 82 | 58 | 37.9% [22.7, 56.0] (n = 58) | 58.5% [43.4, 72.2] (n = 82) | 100.0% [93.8, 100.0] (n = 58) | 20.7% [9.8, 38.4] (n = 58) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 810 | 658 | 36.8% [31.8, 42.1] (n = 658) | 47.3% [42.7, 51.9] (n = 810) | 19.8% [15.8, 24.4] (n = 658) | 2.0% [1.0, 4.0] (n = 658) | low |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 90 | 36.7% [24.5, 50.8] (n = 90) | 38.3% [27.8, 50.0] (n = 128) | 34.4% [22.0, 49.5] (n = 90) | 10.0% [4.4, 21.3] (n = 90) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 138 | 97 | 36.1% [23.7, 50.6] (n = 97) | 47.1% [36.0, 58.5] (n = 138) | 26.8% [16.3, 40.7] (n = 97) | 4.1% [1.1, 13.9] (n = 97) |  |
| mage_battle_mage | Mage | WEAK | 21 | 262 | 219 | 35.6% [27.4, 44.8] (n = 219) | 43.1% [35.2, 51.4] (n = 262) | 23.7% [16.7, 32.6] (n = 219) | 1.8% [0.5, 6.4] (n = 219) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 202 | 166 | 34.9% [25.6, 45.6] (n = 166) | 38.6% [29.9, 48.2] (n = 202) | 0.0% [0.0, 2.3] (n = 166) | 0.0% [0.0, 2.3] (n = 166) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 168 | 127 | 34.6% [24.3, 46.6] (n = 127) | 46.4% [36.3, 56.9] (n = 168) | 100.0% [97.1, 100.0] (n = 127) | 11.0% [5.6, 20.5] (n = 127) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 110 | 96 | 34.4% [22.7, 48.4] (n = 96) | 41.8% [29.9, 54.7] (n = 110) | 36.5% [24.4, 50.4] (n = 96) | 4.2% [1.4, 12.1] (n = 96) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 840 | 734 | 34.3% [29.7, 39.3] (n = 734) | 46.3% [41.9, 50.8] (n = 840) | 23.6% [19.6, 28.1] (n = 734) | 6.3% [4.3, 9.1] (n = 734) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 140 | 88 | 34.1% [21.9, 48.9] (n = 88) | 49.3% [38.2, 60.5] (n = 140) | 65.9% [51.1, 78.1] (n = 88) | 9.1% [3.6, 21.2] (n = 88) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 82 | 54 | 33.3% [18.6, 52.2] (n = 54) | 43.9% [29.9, 59.0] (n = 82) | 51.9% [34.0, 69.3] (n = 54) | 22.2% [10.6, 40.8] (n = 54) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 310 | 255 | 33.3% [25.9, 41.7] (n = 255) | 45.8% [38.4, 53.4] (n = 310) | 12.2% [7.6, 18.8] (n = 255) | 4.7% [2.2, 9.9] (n = 255) | low |
| undead_restless_shade | Undead | WEAK | 21 | 266 | 223 | 33.2% [25.3, 42.2] (n = 223) | 39.5% [31.7, 47.8] (n = 266) | 71.3% [62.3, 78.9] (n = 223) | 13.5% [8.6, 20.4] (n = 223) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 114 | 76 | 32.9% [20.2, 48.7] (n = 76) | 53.5% [41.1, 65.5] (n = 114) | 39.5% [25.4, 55.5] (n = 76) | 10.5% [4.2, 24.2] (n = 76) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 120 | 100 | 32.0% [20.7, 45.9] (n = 100) | 49.2% [37.2, 61.2] (n = 120) | 44.0% [31.4, 57.4] (n = 100) | 8.0% [3.1, 18.9] (n = 100) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 62 | 44 | 31.8% [16.4, 52.7] (n = 44) | 48.4% [32.0, 65.2] (n = 62) | 95.5% [78.2, 99.2] (n = 44) | 13.6% [5.3, 31.0] (n = 44) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 130 | 85 | 30.6% [18.8, 45.5] (n = 85) | 37.7% [27.1, 49.5] (n = 130) | 56.5% [41.7, 70.2] (n = 85) | 11.8% [5.1, 24.7] (n = 85) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 62 | 40 | 30.0% [14.5, 51.9] (n = 40) | 41.9% [26.4, 59.2] (n = 62) | 100.0% [91.2, 100.0] (n = 40) | 10.5% [2.9, 31.4] (n = 38) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 174 | 105 | 28.6% [18.2, 41.9] (n = 105) | 46.0% [36.1, 56.2] (n = 174) | 51.4% [38.3, 64.4] (n = 105) | 9.5% [4.1, 20.4] (n = 105) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 164 | 116 | 28.4% [18.6, 40.8] (n = 116) | 37.8% [28.3, 48.3] (n = 164) | 51.7% [39.0, 64.2] (n = 116) | 10.3% [5.2, 19.6] (n = 116) | low |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 130 | 88 | 28.4% [17.3, 43.0] (n = 88) | 46.9% [35.7, 58.4] (n = 130) | 77.3% [62.9, 87.2] (n = 88) | 17.0% [8.8, 30.4] (n = 88) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 146 | 115 | 27.8% [18.1, 40.3] (n = 115) | 42.5% [31.9, 53.7] (n = 146) | 98.3% [91.0, 99.7] (n = 115) | 6.1% [2.3, 15.0] (n = 115) | low |
| mech_assimilator | Mech | STRONG | 18 | 76 | 52 | 25.0% [12.6, 43.6] (n = 52) | 40.8% [26.9, 56.3] (n = 76) | 84.6% [66.5, 93.9] (n = 52) | 25.0% [12.6, 43.6] (n = 52) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 100 | 52 | 23.1% [11.0, 42.1] (n = 52) | 46.0% [33.0, 59.6] (n = 100) | 100.0% [93.1, 100.0] (n = 52) | 15.4% [6.1, 33.5] (n = 52) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 150 | 104 | 23.1% [13.9, 35.7] (n = 104) | 38.7% [28.6, 49.8] (n = 150) | 68.3% [55.2, 79.0] (n = 104) | 5.8% [2.2, 14.4] (n = 104) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 128 | 86 | 20.9% [11.4, 35.2] (n = 86) | 35.9% [25.4, 48.0] (n = 128) | 100.0% [95.7, 100.0] (n = 86) | 2.4% [0.4, 12.3] (n = 84) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 861 | 43.6% [39.1, 48.1] (n = 861) | 19.4% [16.1, 23.2] (n = 861) |
| beast-feral-rage | Beast | 85 | 80.0% [66.0, 89.2] (n = 85) | 16.5% [8.2, 30.3] (n = 85) |
| beast-pack-call | Beast | 68 | 83.8% [68.7, 92.5] (n = 68) | 33.8% [20.5, 50.4] (n = 68) |
| beast-savage-bite | Beast | 56 | 87.5% [71.5, 95.1] (n = 56) | 25.0% [12.7, 43.4] (n = 56) |
| celestial-divine-blessing | Celestial | 80 | 67.5% [52.4, 79.7] (n = 80) | 17.5% [8.9, 31.5] (n = 80) |
| celestial-last-light | Celestial | 54 | 77.8% [59.2, 89.4] (n = 54) | 18.5% [8.6, 35.4] (n = 54) |
| celestial-purify | Celestial | 89 | 59.6% [45.3, 72.4] (n = 89) | 11.2% [4.9, 23.8] (n = 89) |
| demon-blood-pact | Demon | 68 | 69.1% [52.6, 81.9] (n = 68) | 23.5% [12.4, 40.0] (n = 68) |
| demon-damnation | Demon | 48 | 58.3% [38.8, 75.5] (n = 48) | 26.1% [12.5, 46.5] (n = 46) |
| demon-hex-of-ruin | Demon | 74 | 59.5% [43.5, 73.7] (n = 74) | 16.2% [7.6, 31.1] (n = 74) |
| dragon-dragonfire | Dragon | 114 | 74.6% [62.1, 84.0] (n = 114) | 28.1% [18.3, 40.5] (n = 114) |
| dragon-dragonscale | Dragon | 95 | 76.8% [63.8, 86.2] (n = 95) | 25.3% [15.0, 39.3] (n = 95) |
| dragon-tyrants-roar | Dragon | 104 | 54.8% [41.8, 67.2] (n = 104) | 17.3% [9.4, 29.8] (n = 104) |
| flame-blade | universal | 2354 | 48.5% [46.0, 50.9] (n = 2354) | 19.8% [17.7, 22.0] (n = 2354) |
| iron-fortress | universal | 1495 | 50.4% [47.2, 53.6] (n = 1495) | 21.8% [19.2, 24.7] (n = 1495) |
| knight-aegis | Knight | 58 | 62.1% [44.0, 77.3] (n = 58) | 10.7% [3.7, 27.2] (n = 56) |
| knight-hold-the-line | Knight | 44 | 77.3% [56.6, 89.9] (n = 44) | 10.0% [2.8, 30.1] (n = 40) |
| knight-rally-banner | Knight | 80 | 95.0% [83.5, 98.6] (n = 80) | 42.5% [28.5, 57.8] (n = 80) |
| lightning-dash | universal | 887 | 45.1% [40.7, 49.5] (n = 887) | 21.8% [18.3, 25.7] (n = 887) |
| mage-arcane-surge | Mage | 70 | 81.4% [66.1, 90.8] (n = 70) | 47.1% [31.9, 62.9] (n = 70) |
| mage-counterspell | Mage | 77 | 85.7% [71.9, 93.4] (n = 77) | 55.8% [40.6, 70.1] (n = 77) |
| mage-transmutation | Mage | 57 | 36.8% [22.0, 54.7] (n = 57) | 15.8% [6.8, 32.4] (n = 57) |
| mech-adaptive-shift | Mech | 74 | 51.4% [35.9, 66.6] (n = 74) | 5.4% [1.5, 17.7] (n = 74) |
| mech-countermeasure | Mech | 70 | 71.4% [55.0, 83.6] (n = 70) | 37.1% [23.4, 53.3] (n = 70) |
| mech-overclock | Mech | 83 | 65.1% [50.3, 77.4] (n = 83) | 19.3% [10.3, 33.3] (n = 83) |
| mirror-curse | universal | 874 | 33.3% [29.3, 37.6] (n = 874) | 13.8% [11.0, 17.3] (n = 874) |
| ninja-assassins-mark | Ninja | 68 | 58.8% [42.2, 73.6] (n = 68) | 23.5% [12.4, 40.0] (n = 68) |
| ninja-shadow-feint | Ninja | 79 | 67.1% [51.5, 79.6] (n = 79) | 49.4% [34.7, 64.1] (n = 79) |
| ninja-smoke-screen | Ninja | 78 | 66.7% [51.0, 79.4] (n = 78) | 26.9% [15.7, 42.2] (n = 78) |
| pirate-broadside | Pirate | 70 | 65.7% [49.1, 79.2] (n = 70) | 25.7% [14.2, 42.1] (n = 70) |
| pirate-plunder | Pirate | 48 | 79.2% [59.6, 90.7] (n = 48) | 43.8% [26.3, 62.9] (n = 48) |
| pirate-victory-rum | Pirate | 60 | 68.3% [50.8, 81.9] (n = 60) | 20.0% [9.5, 37.3] (n = 60) |
| samurai-focused-strike | Samurai | 64 | 59.4% [42.3, 74.5] (n = 64) | 25.0% [13.3, 42.1] (n = 64) |
| samurai-perfect-parry | Samurai | 90 | 70.0% [55.7, 81.3] (n = 90) | 17.8% [9.3, 31.3] (n = 90) |
| samurai-unwavering-blade | Samurai | 74 | 79.7% [64.6, 89.4] (n = 74) | 27.0% [15.4, 43.0] (n = 74) |
| spell-shield | universal | 832 | 33.9% [29.7, 38.3] (n = 832) | 11.7% [8.9, 15.1] (n = 813) |
| spirit-mind-fog | Spirit | 74 | 74.3% [58.7, 85.5] (n = 74) | 59.7% [43.7, 73.9] (n = 72) |
| spirit-phantom-ward | Spirit | 55 | 81.8% [63.9, 92.0] (n = 55) | 25.5% [12.9, 44.0] (n = 55) |
| spirit-spirit-silence | Spirit | 88 | 79.5% [65.5, 88.8] (n = 88) | 23.5% [13.3, 38.1] (n = 85) |
| time-snare | universal | 813 | 45.4% [40.8, 50.0] (n = 813) | 18.2% [14.9, 22.1] (n = 813) |
| undead-deathless | Undead | 71 | 57.7% [42.3, 71.8] (n = 71) | 14.9% [6.7, 30.0] (n = 67) |
| undead-grave-chill | Undead | 80 | 65.0% [49.5, 77.9] (n = 80) | 25.0% [14.2, 40.2] (n = 80) |
| undead-raise-the-fallen | Undead | 70 | 65.7% [49.7, 78.8] (n = 70) | 18.6% [9.4, 33.3] (n = 70) |
| weakening-curse | universal | 807 | 41.0% [36.5, 45.7] (n = 807) | 19.6% [16.1, 23.6] (n = 803) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 30807 |
| Duels per set | 3: 3273 (40.9%); 4: 2647 (33.1%); 5: 2080 (26.0%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 30807) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 30807) |
| Tie-breaks | FINAL_SPEED: 1443 (4.7%); NONE: 29087 (94.4%); PRIORITY_MARKER: 277 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5802 | 4669 | 55.0% [53.0, 56.9] (n = 4669) |
| Celestial | 29204 | 9496 | 7061 | 47.3% [45.8, 48.8] (n = 7061) |
| Demon | 16856 | 5304 | 4084 | 48.0% [45.9, 50.1] (n = 4084) |
| Dragon | 28740 | 9338 | 7235 | 48.8% [47.3, 50.4] (n = 7235) |
| Knight | 16120 | 5198 | 3947 | 51.5% [49.3, 53.6] (n = 3947) |
| Mage | 15364 | 4900 | 3723 | 46.3% [44.1, 48.5] (n = 3723) |
| Mech | 26900 | 9108 | 6765 | 46.4% [44.9, 48.0] (n = 6765) |
| Ninja | 16412 | 5536 | 4241 | 52.6% [50.5, 54.7] (n = 4241) |
| Pirate | 15360 | 5122 | 4022 | 50.3% [48.2, 52.5] (n = 4022) |
| Samurai | 16200 | 5698 | 4389 | 49.8% [47.7, 51.9] (n = 4389) |
| Spirit | 26996 | 9410 | 7506 | 54.4% [52.9, 55.9] (n = 7506) |
| Undead | 15388 | 5088 | 3972 | 50.1% [48.0, 52.2] (n = 3972) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 1320 | 28.8% [25.7, 32.0] (n = 1320) |
| 2+1+1+1 | 3570 | 36.3% [34.3, 38.3] (n = 3570) |
| 2+2+1 | 2608 | 47.4% [45.0, 49.8] (n = 2608) |
| 3+1+1 | 1392 | 48.7% [45.2, 52.2] (n = 1392) |
| 3+2 | 5126 | 63.3% [61.7, 64.8] (n = 5126) |
| 4+1 | 1816 | 57.0% [54.0, 60.0] (n = 1816) |
| 5 | 168 | 77.4% [67.6, 84.9] (n = 168) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8266 |
| partnership qualifies | 3262 |
| two factions with two fighters, not partners | 4472 |

| Deck archetype | Set win rate |
|---|---|
| duo | 70.7% [68.8, 72.6] (n = 3208) |
| pair-duo | 54.9% [53.1, 56.7] (n = 3276) |
| quad | 45.1% [43.2, 47.1] (n = 3220) |
| random | 32.9% [31.1, 34.9] (n = 3188) |
| ready | 46.0% [44.1, 47.9] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 61614 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 21328 | 34.6% | 21146 | 59 | 123 | 50.5% [49.7, 51.3] (n = 21328) |
| tier II | 20540 | 33.3% | 20455 | 85 | 0 | 60.6% [59.8, 61.4] (n = 20540) |
| tier III | 640 | 1.0% | 636 | 4 | 0 | 67.5% [61.6, 72.9] (n = 640) |
| partnership | 11752 | 19.1% | 11692 | 46 | 14 | 64.0% [62.8, 65.1] (n = 11752) |
| pair same-faction | 10183 | 16.5% | 10159 | 20 | 4 | 60.9% [59.7, 62.0] (n = 10183) |
| pair cross-faction | 11528 | 18.7% | 11479 | 27 | 22 | 56.5% [55.4, 57.6] (n = 11528) |
| chain 1-faction | 2765 | 4.5% | 2755 | 10 | 0 | 72.5% [70.2, 74.7] (n = 2765) |
| chain 2-faction | 339 | 0.6% | 337 | 2 | 0 | 73.5% [66.1, 79.7] (n = 339) |
| chain 3-faction | 30 | 0.0% | 30 | 0 | 0 | 60.0% [35.7, 80.2] (n = 30) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21711 / 3134 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 361 (11.5%); pair same-faction: 2765 (88.2%) |
| Most selected synergies | spirit-veil-i (2924), celestial-host-i (2820), dragon-roost-i (2651), mech-assembly-i (2474), celestial-host-ii (2163), spirit-veil-ii (2113), dragon-roost-ii (2097), mech-assembly-ii (1939) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 14527 (23.6%); 1: 23295 (37.8%); 2: 15566 (25.3%); 3: 8226 (13.4%) |
| Duel win rate with 0 synergies | 34.9% [34.0, 35.9] (n = 14527) |
| Duel win rate with 1 synergies | 46.4% [45.7, 47.1] (n = 23295) |
| Duel win rate with 2 synergies | 60.6% [59.7, 61.5] (n = 15566) |
| Duel win rate with 3 synergies | 66.7% [65.3, 68.1] (n = 8226) |
| Applied effects on a fighter | mean 3.04, sd 1.49 |
| Own sources with an applied effect | mean 2.22, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 20.7% [20.2, 21.2] (n = 47087) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 71; magic card: 71; own ability: 71; own magic: 71 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 636 (2.1%); no counter: 10355 (33.6%); one side's counter bonus applied: 19816 (64.3%) |
| The sole counter bonus wins the duel | 71.2% [70.3, 72.1] (n = 19816) |
| Counter cycle | normal: 30807 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 42.0% [41.7, 42.3] (n = 61614) |
| Side with magic wins | 63.1% [62.5, 63.6] (n = 25876) |
| Own magic decided the duel | 18.4% [17.8, 19.0] (n = 25805) |
| Suppressed committed magic | armor-shatter: 68; dragon-tyrants-roar: 4; flame-blade: 66; iron-fortress: 100; lightning-dash: 33; mage-arcane-surge: 2; mirror-curse: 44; ninja-assassins-mark: 2; samurai-perfect-parry: 2; spell-shield: 46; time-snare: 66; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 65 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2619 | 63.7% [61.2, 66.1] (n = 2619) |
| beast-feral-rage | 82 | 70.7% [55.4, 82.5] (n = 82) |
| beast-pack-call | 102 | 60.8% [47.3, 72.8] (n = 102) |
| beast-savage-bite | 68 | 50.0% [34.1, 65.9] (n = 68) |
| celestial-divine-blessing | 86 | 65.1% [50.6, 77.3] (n = 86) |
| celestial-last-light | 72 | 63.9% [47.6, 77.5] (n = 72) |
| celestial-purify | 228 | 30.7% [23.1, 39.5] (n = 228) |
| demon-blood-pact | 82 | 56.1% [41.0, 70.1] (n = 82) |
| demon-damnation | 64 | 31.3% [17.9, 48.6] (n = 64) |
| demon-hex-of-ruin | 86 | 55.8% [41.1, 69.6] (n = 86) |
| dragon-dragonfire | 255 | 38.4% [30.4, 47.2] (n = 255) |
| dragon-dragonscale | 76 | 52.6% [36.8, 67.9] (n = 76) |
| dragon-tyrants-roar | 107 | 49.5% [36.6, 62.5] (n = 107) |
| flame-blade | 4055 | 71.4% [69.5, 73.2] (n = 4055) |
| iron-fortress | 4023 | 69.7% [67.7, 71.5] (n = 4023) |
| knight-aegis | 78 | 39.7% [26.1, 55.1] (n = 78) |
| knight-hold-the-line | 89 | 61.8% [47.2, 74.5] (n = 89) |
| knight-rally-banner | 87 | 63.2% [48.7, 75.7] (n = 87) |
| lightning-dash | 2289 | 72.7% [70.1, 75.1] (n = 2289) |
| mage-arcane-surge | 120 | 45.8% [34.1, 58.0] (n = 120) |
| mage-counterspell | 60 | 50.0% [33.2, 66.8] (n = 60) |
| mage-transmutation | 70 | 27.1% [15.4, 43.3] (n = 70) |
| mech-adaptive-shift | 218 | 27.1% [19.7, 35.9] (n = 218) |
| mech-countermeasure | 101 | 36.6% [24.9, 50.3] (n = 101) |
| mech-overclock | 77 | 53.2% [38.0, 67.9] (n = 77) |
| mirror-curse | 2330 | 51.5% [48.7, 54.2] (n = 2330) |
| ninja-assassins-mark | 73 | 54.8% [38.7, 69.9] (n = 73) |
| ninja-shadow-feint | 68 | 64.7% [47.9, 78.5] (n = 68) |
| ninja-smoke-screen | 74 | 45.9% [31.0, 61.6] (n = 74) |
| pirate-broadside | 74 | 54.1% [38.8, 68.6] (n = 74) |
| pirate-plunder | 64 | 64.1% [47.1, 78.1] (n = 64) |
| pirate-victory-rum | 72 | 37.5% [23.6, 53.8] (n = 72) |
| samurai-focused-strike | 65 | 58.5% [41.6, 73.5] (n = 65) |
| samurai-perfect-parry | 70 | 54.3% [38.2, 69.5] (n = 70) |
| samurai-unwavering-blade | 69 | 44.9% [29.7, 61.1] (n = 69) |
| spell-shield | 2611 | 52.9% [50.4, 55.5] (n = 2611) |
| spirit-mind-fog | 229 | 48.9% [39.9, 58.0] (n = 229) |
| spirit-phantom-ward | 58 | 63.8% [46.6, 78.0] (n = 58) |
| spirit-spirit-silence | 70 | 45.7% [30.1, 62.2] (n = 70) |
| time-snare | 2217 | 66.6% [63.8, 69.2] (n = 2217) |
| undead-deathless | 73 | 47.9% [33.0, 63.3] (n = 73) |
| undead-grave-chill | 84 | 50.0% [36.2, 63.8] (n = 84) |
| undead-raise-the-fallen | 81 | 55.6% [40.2, 69.9] (n = 81) |
| weakening-curse | 2300 | 68.8% [66.1, 71.3] (n = 2300) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5910 (19.2%); chaotic-battlefield: 6355 (20.6%); heavy-fog: 6109 (19.8%); knights-kingdom: 6084 (19.7%); wind-festival: 6349 (20.6%) |
| Chosen by the previous loser | blood-moon: 4378; chaotic-battlefield: 4743; heavy-fog: 4417; knights-kingdom: 4548; wind-festival: 4721 |
| The chooser wins the duel | 41.6% [40.7, 42.6] (n = 22807) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.27, sd 4.67; max 58 |
| Loser's power | mean 29.32, sd 4.40 |
| Margin | mean 5.95, sd 4.43; max 28 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 32 / 36 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 61.7% [61.2, 62.2] (n = 36148) |
| strength MODERATE | 36.2% [35.3, 37.1] (n = 16674) |
| strength STRONG | 28.1% [26.5, 29.8] (n = 5459) |
| strength EXCEPTIONAL | 28.5% [26.3, 30.7] (n = 3333) |
| stat total 15 | 25.8% [22.7, 29.1] (n = 1443) |
| stat total 16 | 30.5% [27.6, 33.6] (n = 1890) |
| stat total 17 | 27.2% [23.5, 31.3] (n = 948) |
| stat total 18 | 28.3% [26.5, 30.1] (n = 4511) |
| stat total 19 | 33.6% [32.4, 34.8] (n = 10950) |
| stat total 20 | 41.1% [39.4, 42.8] (n = 5724) |
| stat total 21 | 60.8% [60.3, 61.4] (n = 32202) |
| stat total 22 | 68.5% [66.6, 70.4] (n = 3946) |
| submitted stance ATTACK | 52.6% [51.9, 53.3] (n = 22746) |
| submitted stance DEFENSE | 50.8% [49.9, 51.6] (n = 18973) |
| submitted stance SPEED | 46.3% [45.4, 47.1] (n = 19895) |
| Own ability decisive (all fighters) | 9.7% [9.4, 10.0] (n = 61543) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| ninja_mist_runner | Ninja | WEAK | 21 | 592 | 549 | 75.0% [69.9, 79.6] (n = 549) | 62.8% [57.4, 68.0] (n = 592) | 37.3% [32.2, 42.7] (n = 549) | 11.3% [8.2, 15.4] (n = 549) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 518 | 488 | 73.4% [67.7, 78.3] (n = 488) | 64.5% [58.8, 69.8] (n = 518) | 77.5% [71.8, 82.3] (n = 488) | 10.5% [7.3, 14.8] (n = 488) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 490 | 460 | 72.6% [66.9, 77.7] (n = 460) | 62.0% [56.3, 67.5] (n = 490) | 91.3% [86.9, 94.3] (n = 460) | 13.3% [9.1, 19.0] (n = 460) | high |
| beast_cave_bear | Beast | WEAK | 21 | 614 | 567 | 72.5% [67.2, 77.2] (n = 567) | 61.9% [56.5, 67.0] (n = 614) | 74.1% [69.2, 78.4] (n = 567) | 8.3% [5.7, 12.0] (n = 567) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 790 | 724 | 69.6% [64.8, 74.0] (n = 724) | 62.7% [58.2, 66.9] (n = 790) | 4.1% [2.6, 6.6] (n = 724) | 0.3% [0.0, 1.5] (n = 724) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 714 | 680 | 69.6% [64.5, 74.2] (n = 680) | 64.8% [59.9, 69.5] (n = 714) | 31.5% [26.9, 36.4] (n = 680) | 2.4% [1.1, 4.9] (n = 680) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 562 | 468 | 69.0% [63.0, 74.4] (n = 468) | 66.2% [60.8, 71.2] (n = 562) | 80.8% [75.8, 84.9] (n = 468) | 11.1% [7.9, 15.5] (n = 468) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 680 | 644 | 68.6% [63.4, 73.5] (n = 644) | 62.4% [57.5, 66.9] (n = 680) | 3.7% [2.2, 6.3] (n = 644) | 0.3% [0.1, 1.7] (n = 644) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 666 | 619 | 68.5% [63.3, 73.2] (n = 619) | 59.0% [53.9, 63.9] (n = 666) | 3.1% [1.7, 5.5] (n = 619) | 0.5% [0.1, 1.8] (n = 619) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 706 | 657 | 68.3% [63.2, 73.0] (n = 657) | 56.7% [51.6, 61.5] (n = 706) | 32.3% [27.5, 37.4] (n = 657) | 2.0% [1.0, 4.0] (n = 657) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 596 | 515 | 67.8% [61.8, 73.2] (n = 515) | 59.4% [54.0, 64.6] (n = 596) | 70.5% [65.2, 75.3] (n = 515) | 13.4% [9.8, 18.0] (n = 515) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 496 | 462 | 67.7% [61.6, 73.3] (n = 462) | 60.1% [53.9, 65.9] (n = 496) | 32.5% [26.6, 38.9] (n = 462) | 3.9% [2.1, 7.3] (n = 456) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 520 | 483 | 67.5% [61.1, 73.3] (n = 483) | 63.1% [57.5, 68.3] (n = 520) | 44.1% [37.9, 50.5] (n = 483) | 4.6% [2.6, 8.0] (n = 483) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 560 | 465 | 67.1% [60.7, 72.9] (n = 465) | 66.8% [61.3, 71.9] (n = 560) | 33.8% [27.8, 40.3] (n = 465) | 6.9% [4.3, 10.8] (n = 465) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 566 | 490 | 66.9% [61.0, 72.4] (n = 490) | 64.8% [59.5, 69.9] (n = 566) | 40.2% [34.2, 46.5] (n = 490) | 6.1% [3.8, 9.7] (n = 490) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 552 | 456 | 66.9% [60.7, 72.5] (n = 456) | 60.7% [55.3, 65.9] (n = 552) | 72.4% [66.9, 77.2] (n = 456) | 12.3% [8.8, 16.9] (n = 456) | high |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 618 | 544 | 66.7% [61.2, 71.9] (n = 544) | 63.8% [58.4, 68.8] (n = 618) | 48.9% [43.3, 54.5] (n = 544) | 9.2% [6.4, 13.1] (n = 544) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 594 | 547 | 66.7% [61.2, 71.9] (n = 547) | 59.1% [53.4, 64.6] (n = 594) | 80.6% [76.1, 84.4] (n = 547) | 9.3% [6.4, 13.3] (n = 547) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 662 | 622 | 66.2% [61.1, 71.0] (n = 622) | 67.4% [62.5, 71.9] (n = 662) | 36.0% [30.9, 41.4] (n = 622) | 3.1% [1.7, 5.4] (n = 622) | high |
| mech_steam_golem | Mech | WEAK | 21 | 546 | 501 | 65.1% [59.4, 70.4] (n = 501) | 63.2% [57.3, 68.7] (n = 546) | 13.6% [10.0, 18.2] (n = 501) | 2.8% [1.4, 5.6] (n = 501) | high |
| beast_wild_boar | Beast | WEAK | 21 | 566 | 523 | 65.0% [58.9, 70.7] (n = 523) | 64.7% [58.9, 70.0] (n = 566) | 18.7% [14.4, 24.1] (n = 523) | 3.6% [2.0, 6.6] (n = 523) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 584 | 484 | 64.5% [58.6, 69.9] (n = 484) | 64.4% [58.8, 69.6] (n = 584) | 54.1% [47.8, 60.3] (n = 484) | 8.7% [5.7, 13.0] (n = 484) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1598 | 1340 | 64.4% [60.8, 67.8] (n = 1340) | 58.3% [55.2, 61.3] (n = 1598) | 31.6% [28.2, 35.1] (n = 1340) | 14.8% [12.3, 17.8] (n = 1334) | high |
| spirit_dream_walker | Spirit | WEAK | 21 | 1610 | 1480 | 64.3% [61.0, 67.5] (n = 1480) | 60.7% [57.6, 63.8] (n = 1610) | 5.5% [4.1, 7.3] (n = 1480) | 0.8% [0.4, 1.7] (n = 1480) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 576 | 495 | 64.2% [58.5, 69.6] (n = 495) | 64.4% [59.2, 69.3] (n = 576) | 15.2% [11.3, 20.0] (n = 495) | 5.1% [3.0, 8.5] (n = 495) | high |
| mage_arcane_scholar | Mage | WEAK | 21 | 498 | 444 | 64.0% [58.0, 69.5] (n = 444) | 59.4% [53.8, 64.8] (n = 498) | 46.8% [40.5, 53.3] (n = 444) | 7.7% [5.0, 11.6] (n = 444) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 1660 | 1523 | 63.7% [60.4, 66.8] (n = 1523) | 56.7% [53.7, 59.7] (n = 1660) | 28.6% [25.5, 32.0] (n = 1523) | 5.1% [3.8, 6.9] (n = 1523) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 466 | 62.4% [55.7, 68.7] (n = 466) | 64.3% [58.8, 69.5] (n = 538) | 31.1% [25.7, 37.1] (n = 466) | 9.2% [6.2, 13.5] (n = 466) | high |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1562 | 1312 | 62.3% [58.6, 65.9] (n = 1312) | 59.3% [56.0, 62.5] (n = 1562) | 71.6% [67.5, 75.3] (n = 1312) | 13.6% [11.2, 16.5] (n = 1312) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 558 | 464 | 62.1% [55.9, 67.9] (n = 464) | 64.2% [58.6, 69.4] (n = 558) | 77.8% [72.4, 82.4] (n = 464) | 8.6% [5.7, 12.9] (n = 464) | high |
| spirit_whispering_shade | Spirit | WEAK | 21 | 514 | 442 | 61.5% [55.2, 67.5] (n = 442) | 61.3% [55.5, 66.8] (n = 514) | 16.1% [12.1, 21.0] (n = 442) | 5.4% [3.2, 9.1] (n = 442) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 1558 | 1311 | 61.2% [57.5, 64.7] (n = 1311) | 55.0% [51.8, 58.2] (n = 1558) | 85.2% [82.4, 87.6] (n = 1311) | 15.9% [13.4, 18.9] (n = 1311) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 560 | 467 | 60.6% [54.3, 66.5] (n = 467) | 63.6% [57.8, 69.0] (n = 560) | 97.4% [94.5, 98.8] (n = 467) | 12.4% [8.9, 17.1] (n = 467) |  |
| knight_iron_charger | Knight | WEAK | 21 | 510 | 452 | 60.2% [54.0, 66.1] (n = 452) | 63.5% [57.8, 68.9] (n = 510) | 8.6% [5.5, 13.2] (n = 452) | 0.4% [0.1, 2.5] (n = 452) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1654 | 1375 | 60.0% [56.3, 63.6] (n = 1375) | 59.8% [56.7, 62.9] (n = 1654) | 23.2% [20.3, 26.4] (n = 1375) | 6.2% [4.6, 8.2] (n = 1375) | high |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 614 | 495 | 59.8% [53.6, 65.7] (n = 495) | 56.4% [50.8, 61.7] (n = 614) | 42.6% [36.4, 49.1] (n = 495) | 13.7% [10.0, 18.6] (n = 495) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1616 | 1382 | 59.5% [55.8, 63.1] (n = 1382) | 59.8% [56.7, 62.9] (n = 1616) | 23.2% [20.2, 26.6] (n = 1382) | 6.9% [5.3, 9.1] (n = 1382) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 196 | 152 | 59.2% [48.1, 69.5] (n = 152) | 38.8% [29.8, 48.6] (n = 196) | 100.0% [97.5, 100.0] (n = 152) | 36.8% [26.9, 48.0] (n = 152) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 210 | 145 | 58.6% [47.0, 69.3] (n = 145) | 40.0% [31.3, 49.3] (n = 210) | 87.6% [78.0, 93.3] (n = 145) | 32.4% [22.6, 44.1] (n = 145) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 618 | 447 | 58.4% [52.0, 64.5] (n = 447) | 61.2% [56.1, 66.0] (n = 618) | 48.8% [42.5, 55.1] (n = 447) | 7.6% [4.9, 11.6] (n = 447) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 550 | 461 | 58.1% [51.8, 64.3] (n = 461) | 61.5% [55.8, 66.9] (n = 550) | 26.0% [20.7, 32.2] (n = 461) | 5.9% [3.6, 9.5] (n = 461) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 544 | 483 | 57.8% [51.6, 63.7] (n = 483) | 59.4% [53.4, 65.1] (n = 544) | 35.2% [29.7, 41.2] (n = 483) | 5.0% [2.9, 8.3] (n = 483) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 594 | 498 | 57.4% [51.2, 63.5] (n = 498) | 60.4% [54.9, 65.7] (n = 594) | 38.2% [32.1, 44.5] (n = 498) | 5.6% [3.4, 9.2] (n = 498) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 608 | 535 | 57.4% [51.4, 63.2] (n = 535) | 56.1% [50.6, 61.4] (n = 608) | 30.8% [25.3, 36.9] (n = 535) | 6.0% [3.7, 9.6] (n = 535) |  |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 455 | 56.9% [50.4, 63.2] (n = 455) | 58.4% [53.2, 63.4] (n = 548) | 33.8% [28.0, 40.2] (n = 455) | 7.0% [4.3, 11.4] (n = 455) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 474 | 316 | 56.0% [48.3, 63.5] (n = 316) | 57.8% [51.8, 63.6] (n = 474) | 98.7% [95.5, 99.7] (n = 316) | 13.2% [8.7, 19.6] (n = 310) |  |
| undead_restless_shade | Undead | WEAK | 21 | 542 | 442 | 55.7% [49.2, 61.9] (n = 442) | 55.5% [49.9, 61.0] (n = 542) | 76.7% [70.7, 81.8] (n = 442) | 14.7% [10.7, 19.9] (n = 442) |  |
| mage_battle_mage | Mage | WEAK | 21 | 516 | 450 | 55.6% [48.9, 62.0] (n = 450) | 57.4% [51.6, 62.9] (n = 516) | 29.8% [24.2, 36.0] (n = 450) | 3.1% [1.5, 6.2] (n = 450) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 580 | 507 | 55.0% [48.6, 61.3] (n = 507) | 58.8% [53.0, 64.3] (n = 580) | 16.2% [12.2, 21.1] (n = 507) | 3.2% [1.6, 6.1] (n = 507) |  |
| undead_grave_digger | Undead | WEAK | 21 | 536 | 453 | 54.5% [48.4, 60.5] (n = 453) | 58.4% [53.1, 63.6] (n = 536) | 28.7% [23.0, 35.2] (n = 453) | 6.6% [4.1, 10.4] (n = 453) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 586 | 518 | 53.5% [47.6, 59.3] (n = 518) | 63.7% [58.2, 68.8] (n = 586) | 10.2% [7.1, 14.6] (n = 518) | 2.7% [1.2, 5.9] (n = 518) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 508 | 375 | 53.3% [46.4, 60.1] (n = 375) | 60.0% [54.0, 65.7] (n = 508) | 41.6% [34.9, 48.7] (n = 375) | 8.8% [5.7, 13.5] (n = 375) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 280 | 182 | 53.3% [43.5, 62.8] (n = 182) | 48.9% [41.0, 56.9] (n = 280) | 97.3% [91.9, 99.1] (n = 182) | 35.2% [26.3, 45.2] (n = 182) |  |
| undead_bone_archer | Undead | WEAK | 21 | 452 | 380 | 53.2% [46.3, 59.9] (n = 380) | 61.9% [55.8, 67.7] (n = 452) | 55.0% [47.9, 61.9] (n = 380) | 9.2% [6.0, 14.0] (n = 380) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1640 | 1341 | 52.9% [49.3, 56.5] (n = 1341) | 54.8% [51.6, 57.9] (n = 1640) | 40.6% [36.9, 44.4] (n = 1341) | 9.1% [7.2, 11.4] (n = 1341) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 400 | 264 | 52.3% [44.2, 60.3] (n = 264) | 62.7% [56.4, 68.7] (n = 400) | 59.5% [50.9, 67.5] (n = 264) | 22.0% [15.9, 29.5] (n = 264) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 506 | 440 | 51.6% [44.9, 58.2] (n = 440) | 55.3% [49.6, 61.0] (n = 506) | 28.4% [23.0, 34.5] (n = 440) | 2.0% [0.9, 4.8] (n = 440) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 512 | 326 | 51.5% [43.7, 59.3] (n = 326) | 59.8% [53.8, 65.5] (n = 512) | 38.0% [30.9, 45.7] (n = 326) | 4.9% [2.6, 9.1] (n = 326) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 430 | 244 | 50.0% [41.4, 58.6] (n = 244) | 55.6% [49.0, 61.9] (n = 430) | 62.7% [53.3, 71.2] (n = 244) | 18.0% [12.2, 25.9] (n = 244) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1600 | 1326 | 50.0% [46.2, 53.8] (n = 1326) | 52.8% [49.7, 55.9] (n = 1600) | 75.9% [72.8, 78.7] (n = 1326) | 7.9% [6.2, 10.1] (n = 1326) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 196 | 132 | 50.0% [38.4, 61.6] (n = 132) | 34.2% [25.7, 43.9] (n = 196) | 97.0% [89.6, 99.2] (n = 132) | 28.8% [19.7, 40.0] (n = 132) |  |
| mech_signal_relay | Mech | WEAK | 21 | 582 | 373 | 48.8% [41.8, 55.8] (n = 373) | 56.4% [50.7, 61.8] (n = 582) | 29.0% [23.1, 35.6] (n = 373) | 2.4% [1.0, 5.6] (n = 373) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 306 | 183 | 48.1% [38.0, 58.4] (n = 183) | 47.1% [39.5, 54.8] (n = 306) | 85.8% [77.5, 91.4] (n = 183) | 23.5% [16.3, 32.7] (n = 183) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 394 | 259 | 47.9% [39.5, 56.4] (n = 259) | 52.0% [45.6, 58.4] (n = 394) | 26.6% [19.8, 34.8] (n = 259) | 6.6% [3.5, 12.0] (n = 259) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 168 | 130 | 47.7% [36.2, 59.4] (n = 130) | 34.5% [25.2, 45.2] (n = 168) | 100.0% [97.1, 100.0] (n = 130) | 43.2% [31.8, 55.4] (n = 125) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1580 | 942 | 47.7% [43.3, 52.1] (n = 942) | 56.3% [53.2, 59.5] (n = 1580) | 19.1% [15.7, 23.1] (n = 942) | 5.0% [3.4, 7.3] (n = 942) |  |
| mage_star_sage | Mage | MODERATE | 20 | 402 | 265 | 46.4% [38.4, 54.6] (n = 265) | 49.5% [42.8, 56.2] (n = 402) | 40.4% [32.1, 49.3] (n = 265) | 10.9% [6.8, 17.2] (n = 265) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 230 | 172 | 45.9% [35.7, 56.5] (n = 172) | 43.9% [35.0, 53.2] (n = 230) | 39.0% [28.8, 50.2] (n = 172) | 5.8% [2.6, 12.4] (n = 172) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 406 | 249 | 45.8% [37.6, 54.2] (n = 249) | 55.9% [49.7, 61.9] (n = 406) | 34.1% [26.2, 43.1] (n = 249) | 10.0% [6.0, 16.2] (n = 249) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 250 | 153 | 45.8% [35.3, 56.6] (n = 153) | 54.0% [45.3, 62.5] (n = 250) | 100.0% [97.6, 100.0] (n = 153) | 17.6% [11.0, 27.0] (n = 153) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 262 | 153 | 45.8% [34.7, 57.2] (n = 153) | 42.7% [34.5, 51.5] (n = 262) | 34.0% [24.5, 45.0] (n = 153) | 15.0% [8.8, 24.5] (n = 153) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 442 | 272 | 45.6% [37.8, 53.6] (n = 272) | 50.2% [43.8, 56.6] (n = 442) | 35.7% [28.4, 43.7] (n = 272) | 11.4% [6.9, 18.1] (n = 272) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 292 | 181 | 45.3% [35.7, 55.3] (n = 181) | 44.9% [37.3, 52.7] (n = 292) | 51.9% [41.8, 61.9] (n = 181) | 11.0% [5.9, 19.8] (n = 181) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 270 | 165 | 43.6% [33.9, 53.8] (n = 165) | 53.3% [44.8, 61.6] (n = 270) | 47.3% [36.8, 58.0] (n = 165) | 12.1% [6.8, 20.7] (n = 165) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 188 | 134 | 42.5% [31.7, 54.2] (n = 134) | 28.2% [20.2, 37.9] (n = 188) | 100.0% [97.2, 100.0] (n = 134) | 32.8% [23.1, 44.3] (n = 134) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 292 | 175 | 42.3% [32.8, 52.4] (n = 175) | 44.9% [37.4, 52.6] (n = 292) | 46.9% [36.5, 57.5] (n = 175) | 7.4% [3.6, 14.8] (n = 175) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 286 | 201 | 41.8% [32.5, 51.7] (n = 201) | 50.7% [42.5, 58.9] (n = 286) | 43.3% [34.6, 52.4] (n = 201) | 12.9% [7.7, 21.0] (n = 201) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 264 | 214 | 41.1% [32.5, 50.4] (n = 214) | 43.9% [36.3, 51.9] (n = 264) | 99.1% [95.0, 99.8] (n = 214) | 3.7% [1.5, 9.2] (n = 214) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 288 | 161 | 40.4% [30.5, 51.1] (n = 161) | 51.7% [43.8, 59.5] (n = 288) | 60.2% [49.5, 70.1] (n = 161) | 21.1% [13.8, 30.9] (n = 161) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 398 | 251 | 40.2% [32.0, 49.1] (n = 251) | 58.8% [51.9, 65.3] (n = 398) | 27.5% [20.7, 35.6] (n = 251) | 6.0% [3.0, 11.5] (n = 251) |  |
| beast_silverback | Beast | MODERATE | 20 | 394 | 271 | 40.2% [32.2, 48.8] (n = 271) | 48.2% [41.1, 55.4] (n = 394) | 36.9% [29.6, 44.9] (n = 271) | 5.9% [3.1, 11.1] (n = 271) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 734 | 458 | 40.2% [34.0, 46.7] (n = 458) | 35.3% [30.8, 40.1] (n = 734) | 100.0% [99.2, 100.0] (n = 458) | 17.5% [13.0, 23.0] (n = 452) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 958 | 644 | 39.6% [34.6, 44.9] (n = 644) | 45.1% [41.0, 49.2] (n = 958) | 51.6% [46.2, 56.8] (n = 644) | 17.0% [13.2, 21.5] (n = 636) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 298 | 199 | 39.2% [30.2, 49.0] (n = 199) | 47.0% [39.3, 54.9] (n = 298) | 60.8% [50.6, 70.2] (n = 199) | 13.1% [7.8, 21.2] (n = 199) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 147 | 38.8% [28.5, 50.2] (n = 147) | 27.8% [19.8, 37.5] (n = 198) | 100.0% [97.5, 100.0] (n = 147) | 32.0% [22.5, 43.3] (n = 147) |  |
| beast_den_mother | Beast | MODERATE | 20 | 416 | 283 | 38.5% [31.0, 46.6] (n = 283) | 51.2% [44.8, 57.5] (n = 416) | 37.8% [29.9, 46.4] (n = 283) | 4.3% [2.1, 8.8] (n = 279) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 252 | 177 | 38.4% [29.3, 48.4] (n = 177) | 41.7% [33.2, 50.6] (n = 252) | 46.3% [36.2, 56.8] (n = 177) | 12.4% [7.1, 20.9] (n = 177) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 262 | 155 | 38.1% [28.0, 49.2] (n = 155) | 46.9% [39.1, 54.9] (n = 262) | 84.5% [75.1, 90.8] (n = 155) | 7.1% [3.2, 14.9] (n = 155) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 270 | 163 | 38.0% [28.5, 48.6] (n = 163) | 47.0% [38.8, 55.5] (n = 270) | 28.2% [19.7, 38.7] (n = 163) | 3.7% [1.3, 10.3] (n = 163) |  |
| celestial_choir_herald | Celestial | MODERATE | 19 | 294 | 186 | 37.6% [28.7, 47.5] (n = 186) | 45.6% [38.1, 53.3] (n = 294) | 81.2% [71.6, 88.1] (n = 186) | 17.7% [11.7, 26.0] (n = 186) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 192 | 152 | 37.5% [27.4, 48.8] (n = 152) | 25.0% [17.5, 34.3] (n = 192) | 100.0% [97.5, 100.0] (n = 152) | 23.3% [15.3, 33.9] (n = 150) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 206 | 145 | 37.2% [27.3, 48.4] (n = 145) | 32.5% [24.5, 41.8] (n = 206) | 48.3% [37.4, 59.3] (n = 145) | 17.2% [10.3, 27.5] (n = 145) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 154 | 119 | 37.0% [25.9, 49.6] (n = 119) | 31.2% [22.3, 41.7] (n = 154) | 99.2% [95.4, 99.9] (n = 119) | 23.5% [14.7, 35.5] (n = 119) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 180 | 134 | 36.6% [26.4, 48.1] (n = 134) | 26.1% [18.2, 36.0] (n = 180) | 100.0% [97.2, 100.0] (n = 134) | 32.1% [22.5, 43.5] (n = 134) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 362 | 220 | 36.4% [28.0, 45.6] (n = 220) | 47.8% [41.0, 54.7] (n = 362) | 67.3% [58.1, 75.3] (n = 220) | 9.5% [5.4, 16.2] (n = 220) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 352 | 251 | 36.3% [28.4, 45.0] (n = 251) | 51.4% [44.5, 58.3] (n = 352) | 41.4% [32.5, 50.9] (n = 251) | 6.4% [3.3, 12.0] (n = 251) | low |
| demon_soul_taker | Demon | STRONG | 18 | 254 | 177 | 36.2% [27.0, 46.5] (n = 177) | 34.6% [27.1, 43.1] (n = 254) | 100.0% [97.9, 100.0] (n = 177) | 23.2% [15.8, 32.6] (n = 177) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 360 | 227 | 36.1% [28.0, 45.2] (n = 227) | 52.2% [45.4, 59.0] (n = 360) | 90.3% [83.7, 94.4] (n = 227) | 10.1% [6.0, 16.7] (n = 227) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 208 | 144 | 36.1% [26.0, 47.6] (n = 144) | 36.5% [27.8, 46.3] (n = 208) | 95.8% [88.4, 98.6] (n = 144) | 21.5% [13.6, 32.3] (n = 144) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 214 | 158 | 36.1% [26.5, 46.8] (n = 158) | 36.0% [27.7, 45.3] (n = 214) | 100.0% [97.6, 100.0] (n = 158) | 13.9% [8.1, 23.0] (n = 158) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 306 | 220 | 35.9% [27.6, 45.2] (n = 220) | 45.1% [37.7, 52.7] (n = 306) | 92.7% [86.3, 96.3] (n = 220) | 30.7% [23.0, 39.7] (n = 218) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 250 | 170 | 35.9% [27.1, 45.7] (n = 170) | 41.6% [33.5, 50.2] (n = 250) | 95.9% [89.7, 98.4] (n = 170) | 18.8% [12.0, 28.2] (n = 170) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 1020 | 651 | 35.8% [30.8, 41.1] (n = 651) | 44.7% [40.6, 48.8] (n = 1020) | 31.2% [26.4, 36.5] (n = 651) | 8.9% [6.3, 12.4] (n = 651) | low |
| undead_ghoul | Undead | MODERATE | 19 | 286 | 200 | 35.5% [27.3, 44.7] (n = 200) | 41.3% [34.2, 48.7] (n = 286) | 100.0% [98.1, 100.0] (n = 200) | 12.5% [7.6, 19.9] (n = 200) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 280 | 192 | 35.4% [26.4, 45.6] (n = 192) | 39.6% [32.4, 47.4] (n = 280) | 84.4% [76.0, 90.2] (n = 192) | 13.0% [7.6, 21.5] (n = 192) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 388 | 210 | 35.2% [27.4, 44.0] (n = 210) | 47.7% [40.7, 54.7] (n = 388) | 20.0% [13.6, 28.5] (n = 210) | 2.9% [1.0, 8.1] (n = 210) | low |
| undead_wraith | Undead | MODERATE | 19 | 294 | 176 | 35.2% [26.4, 45.2] (n = 176) | 41.2% [33.8, 48.9] (n = 294) | 55.1% [45.4, 64.5] (n = 176) | 11.4% [6.4, 19.4] (n = 176) |  |
| mage_storm_caller | Mage | STRONG | 18 | 184 | 131 | 35.1% [24.6, 47.3] (n = 131) | 35.3% [26.7, 45.0] (n = 184) | 96.9% [89.7, 99.1] (n = 131) | 25.2% [16.4, 36.7] (n = 131) |  |
| mech_logic_core | Mech | MODERATE | 20 | 982 | 581 | 34.9% [29.6, 40.7] (n = 581) | 42.3% [38.2, 46.5] (n = 982) | 42.5% [37.0, 48.2] (n = 581) | 8.8% [6.1, 12.5] (n = 581) | low |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 322 | 232 | 34.5% [26.4, 43.5] (n = 232) | 38.2% [30.9, 46.0] (n = 322) | 34.5% [26.3, 43.7] (n = 232) | 6.0% [3.0, 11.9] (n = 232) | low |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 280 | 174 | 34.5% [25.2, 45.2] (n = 174) | 45.4% [37.5, 53.4] (n = 280) | 100.0% [97.8, 100.0] (n = 174) | 13.8% [8.1, 22.6] (n = 174) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 394 | 266 | 34.2% [26.9, 42.4] (n = 266) | 55.1% [48.5, 61.4] (n = 394) | 2.3% [0.8, 6.4] (n = 266) | 0.0% [0.0, 1.4] (n = 266) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 304 | 202 | 33.7% [25.6, 42.8] (n = 202) | 42.4% [35.1, 50.1] (n = 304) | 100.0% [98.1, 100.0] (n = 202) | 7.1% [3.5, 13.9] (n = 196) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 166 | 115 | 33.0% [22.6, 45.5] (n = 115) | 34.3% [24.8, 45.3] (n = 166) | 100.0% [96.8, 100.0] (n = 115) | 21.7% [13.5, 33.1] (n = 115) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 294 | 218 | 33.0% [25.0, 42.2] (n = 218) | 44.9% [37.0, 53.0] (n = 294) | 33.0% [24.9, 42.3] (n = 218) | 7.8% [4.2, 14.1] (n = 218) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 304 | 201 | 32.3% [24.2, 41.7] (n = 201) | 42.4% [34.9, 50.3] (n = 304) | 27.9% [20.2, 37.1] (n = 201) | 9.0% [4.9, 15.7] (n = 201) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 167 | 32.3% [23.4, 42.7] (n = 167) | 21.6% [14.8, 30.3] (n = 204) | 98.8% [93.5, 99.8] (n = 167) | 31.1% [22.4, 41.5] (n = 167) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 139 | 31.7% [21.9, 43.3] (n = 139) | 32.4% [23.9, 42.4] (n = 188) | 100.0% [97.3, 100.0] (n = 139) | 20.9% [13.0, 31.7] (n = 139) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 298 | 185 | 31.4% [22.7, 41.5] (n = 185) | 45.6% [37.9, 53.6] (n = 298) | 98.9% [94.1, 99.8] (n = 185) | 10.8% [6.0, 18.6] (n = 185) | low |
| undead_banshee | Undead | STRONG | 18 | 210 | 150 | 31.3% [22.0, 42.5] (n = 150) | 30.5% [22.7, 39.6] (n = 210) | 92.7% [84.9, 96.6] (n = 150) | 18.7% [11.6, 28.7] (n = 150) | low |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 712 | 515 | 31.1% [25.8, 36.8] (n = 515) | 36.0% [31.4, 40.8] (n = 712) | 99.2% [97.2, 99.8] (n = 515) | 12.8% [9.3, 17.3] (n = 515) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 188 | 145 | 31.0% [21.6, 42.4] (n = 145) | 31.4% [22.9, 41.3] (n = 188) | 100.0% [97.4, 100.0] (n = 145) | 22.8% [14.7, 33.6] (n = 145) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 336 | 225 | 30.7% [23.1, 39.5] (n = 225) | 41.4% [34.6, 48.5] (n = 336) | 99.1% [95.1, 99.8] (n = 225) | 13.8% [8.8, 21.0] (n = 225) | low |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 726 | 514 | 30.5% [25.2, 36.5] (n = 514) | 33.3% [28.9, 38.1] (n = 726) | 45.9% [39.9, 52.1] (n = 514) | 11.3% [8.0, 15.6] (n = 514) | low |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 696 | 474 | 30.4% [25.0, 36.3] (n = 474) | 35.3% [30.7, 40.3] (n = 696) | 67.1% [60.8, 72.8] (n = 474) | 10.1% [6.9, 14.6] (n = 474) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 192 | 136 | 30.1% [20.6, 41.8] (n = 136) | 38.5% [29.3, 48.7] (n = 192) | 41.2% [30.3, 53.0] (n = 136) | 14.7% [8.2, 25.0] (n = 136) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 146 | 30.1% [20.9, 41.3] (n = 146) | 20.9% [14.2, 29.8] (n = 196) | 100.0% [97.4, 100.0] (n = 146) | 24.7% [16.3, 35.5] (n = 146) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 280 | 186 | 30.1% [21.8, 40.0] (n = 186) | 41.8% [34.1, 49.8] (n = 280) | 23.7% [16.2, 33.2] (n = 186) | 8.1% [4.1, 15.3] (n = 186) | low |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 174 | 29.9% [21.4, 40.0] (n = 174) | 43.8% [36.2, 51.7] (n = 290) | 43.7% [33.4, 54.5] (n = 174) | 10.9% [6.1, 18.8] (n = 174) | low |
| mech_assimilator | Mech | STRONG | 18 | 202 | 141 | 29.8% [20.7, 40.8] (n = 141) | 26.2% [18.8, 35.3] (n = 202) | 92.2% [83.8, 96.4] (n = 141) | 19.9% [12.5, 30.1] (n = 141) | low |
| undead_revenant | Undead | MODERATE | 19 | 272 | 165 | 29.7% [20.9, 40.3] (n = 165) | 41.9% [34.2, 50.1] (n = 272) | 23.6% [15.8, 33.7] (n = 165) | 9.7% [5.0, 17.9] (n = 165) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 164 | 113 | 29.2% [19.2, 41.7] (n = 113) | 23.2% [15.5, 33.2] (n = 164) | 100.0% [96.7, 100.0] (n = 113) | 23.9% [14.9, 36.0] (n = 113) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 160 | 113 | 29.2% [19.1, 41.9] (n = 113) | 23.8% [16.0, 33.8] (n = 160) | 98.2% [90.6, 99.7] (n = 113) | 23.0% [14.2, 35.1] (n = 113) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 258 | 175 | 29.1% [20.8, 39.2] (n = 175) | 31.4% [24.3, 39.5] (n = 258) | 43.4% [33.6, 53.8] (n = 175) | 6.3% [3.0, 12.8] (n = 175) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 222 | 158 | 29.1% [20.1, 40.1] (n = 158) | 32.0% [24.0, 41.2] (n = 222) | 100.0% [97.6, 100.0] (n = 158) | 15.4% [9.0, 25.1] (n = 156) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 618 | 470 | 28.7% [23.3, 34.8] (n = 470) | 23.6% [19.2, 28.7] (n = 618) | 99.6% [97.6, 99.9] (n = 470) | 15.7% [11.7, 20.9] (n = 470) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 274 | 176 | 28.4% [20.2, 38.3] (n = 176) | 42.0% [34.1, 50.3] (n = 274) | 95.5% [89.0, 98.2] (n = 176) | 10.2% [5.7, 17.8] (n = 176) | low |
| spirit_wind_kami | Spirit | STRONG | 18 | 222 | 177 | 28.2% [19.8, 38.5] (n = 177) | 27.9% [20.6, 36.6] (n = 222) | 100.0% [97.9, 100.0] (n = 177) | 14.9% [9.0, 23.6] (n = 175) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 292 | 153 | 28.1% [19.4, 38.9] (n = 153) | 38.7% [31.3, 46.6] (n = 292) | 44.4% [33.5, 56.0] (n = 153) | 7.8% [3.8, 15.7] (n = 153) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 288 | 196 | 28.1% [19.6, 38.4] (n = 196) | 37.8% [30.6, 45.7] (n = 288) | 36.2% [27.0, 46.6] (n = 196) | 6.1% [2.8, 12.8] (n = 196) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 276 | 166 | 27.7% [19.2, 38.1] (n = 166) | 40.9% [33.5, 48.8] (n = 276) | 45.8% [35.6, 56.3] (n = 166) | 7.2% [3.3, 14.9] (n = 166) | low |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 808 | 531 | 27.7% [22.7, 33.3] (n = 531) | 32.2% [27.9, 36.7] (n = 808) | 91.0% [86.8, 93.9] (n = 531) | 10.2% [7.2, 14.2] (n = 531) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 220 | 159 | 27.7% [19.0, 38.5] (n = 159) | 30.5% [22.7, 39.5] (n = 220) | 45.9% [35.7, 56.5] (n = 159) | 7.5% [3.5, 15.5] (n = 159) | low |
| mech_power_converter | Mech | MODERATE | 19 | 254 | 164 | 27.4% [18.8, 38.1] (n = 164) | 32.3% [25.4, 40.0] (n = 254) | 44.5% [34.5, 55.0] (n = 164) | 8.5% [4.2, 16.5] (n = 164) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 218 | 157 | 27.4% [19.0, 37.8] (n = 157) | 34.4% [26.6, 43.1] (n = 218) | 36.3% [26.5, 47.4] (n = 157) | 14.0% [8.1, 23.3] (n = 157) | low |
| undead_grave_warden | Undead | STRONG | 18 | 166 | 118 | 27.1% [17.0, 40.3] (n = 118) | 29.5% [20.7, 40.2] (n = 166) | 98.3% [91.0, 99.7] (n = 118) | 20.3% [11.6, 33.2] (n = 118) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 198 | 145 | 26.9% [18.2, 37.8] (n = 145) | 16.2% [10.4, 24.3] (n = 198) | 100.0% [97.4, 100.0] (n = 145) | 22.1% [14.2, 32.7] (n = 145) | low |
| mech_field_engineer | Mech | MODERATE | 19 | 242 | 145 | 26.9% [18.1, 37.9] (n = 145) | 37.2% [29.4, 45.7] (n = 242) | 53.1% [42.1, 63.8] (n = 145) | 10.3% [5.3, 19.3] (n = 145) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 131 | 26.7% [17.7, 38.2] (n = 131) | 23.5% [15.9, 33.2] (n = 166) | 100.0% [97.2, 100.0] (n = 131) | 16.0% [9.2, 26.4] (n = 131) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 166 | 128 | 26.6% [17.3, 38.5] (n = 128) | 21.7% [14.2, 31.7] (n = 166) | 98.4% [91.7, 99.7] (n = 128) | 21.9% [13.5, 33.4] (n = 128) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 320 | 226 | 26.5% [19.3, 35.3] (n = 226) | 33.8% [27.0, 41.2] (n = 320) | 33.6% [25.6, 42.7] (n = 226) | 4.9% [2.2, 10.2] (n = 226) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 136 | 26.5% [17.6, 37.8] (n = 136) | 25.0% [17.0, 35.1] (n = 168) | 100.0% [97.3, 100.0] (n = 136) | 19.1% [11.6, 29.8] (n = 136) | low |
| dragon_blood_drake | Dragon | MODERATE | 19 | 286 | 174 | 26.4% [18.5, 36.3] (n = 174) | 47.6% [39.9, 55.3] (n = 286) | 40.2% [30.9, 50.3] (n = 174) | 8.0% [4.0, 15.6] (n = 174) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 212 | 165 | 26.1% [18.0, 36.2] (n = 165) | 35.4% [27.5, 44.2] (n = 212) | 35.8% [26.4, 46.3] (n = 165) | 9.7% [5.0, 18.0] (n = 165) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 314 | 197 | 25.9% [18.5, 35.0] (n = 197) | 38.2% [31.3, 45.6] (n = 314) | 36.5% [27.6, 46.5] (n = 197) | 10.2% [5.6, 17.6] (n = 197) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 292 | 182 | 25.8% [18.0, 35.6] (n = 182) | 43.2% [36.1, 50.5] (n = 292) | 41.8% [32.7, 51.4] (n = 182) | 4.5% [1.8, 11.1] (n = 176) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 210 | 138 | 25.4% [16.6, 36.7] (n = 138) | 34.3% [26.1, 43.5] (n = 210) | 18.1% [10.9, 28.6] (n = 138) | 2.9% [0.8, 10.0] (n = 138) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 150 | 25.3% [17.0, 35.9] (n = 150) | 24.0% [16.8, 33.0] (n = 192) | 98.7% [92.8, 99.8] (n = 150) | 22.7% [14.8, 33.0] (n = 150) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 184 | 135 | 25.2% [16.5, 36.4] (n = 135) | 27.7% [19.7, 37.4] (n = 184) | 88.1% [78.3, 93.9] (n = 135) | 20.0% [12.4, 30.6] (n = 135) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 304 | 162 | 24.7% [16.8, 34.7] (n = 162) | 39.8% [32.7, 47.4] (n = 304) | 100.0% [97.7, 100.0] (n = 162) | 4.9% [1.9, 12.0] (n = 162) | low |
| mage_alchemist | Mage | STRONG | 18 | 204 | 144 | 24.3% [16.0, 35.1] (n = 144) | 29.9% [22.3, 38.8] (n = 204) | 100.0% [97.4, 100.0] (n = 144) | 16.7% [10.0, 26.5] (n = 144) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 194 | 136 | 24.3% [15.7, 35.5] (n = 136) | 33.5% [25.0, 43.3] (n = 194) | 100.0% [97.3, 100.0] (n = 136) | 14.0% [7.7, 24.0] (n = 136) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 274 | 203 | 23.6% [16.7, 32.4] (n = 203) | 35.4% [28.2, 43.3] (n = 274) | 28.6% [20.9, 37.8] (n = 203) | 0.0% [0.0, 1.9] (n = 203) | low |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 204 | 150 | 23.3% [15.3, 34.0] (n = 150) | 29.4% [21.4, 38.9] (n = 204) | 100.0% [97.5, 100.0] (n = 150) | 18.7% [11.5, 28.9] (n = 150) | low |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 198 | 140 | 22.9% [14.7, 33.8] (n = 140) | 24.7% [17.5, 33.8] (n = 198) | 100.0% [97.3, 100.0] (n = 140) | 15.7% [9.1, 25.8] (n = 140) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 326 | 224 | 22.3% [15.9, 30.3] (n = 224) | 41.7% [34.1, 49.7] (n = 326) | 11.6% [6.9, 18.9] (n = 224) | 2.7% [0.9, 7.5] (n = 224) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 266 | 175 | 22.3% [15.1, 31.5] (n = 175) | 44.4% [36.9, 52.1] (n = 266) | 43.4% [33.6, 53.8] (n = 175) | 4.6% [1.8, 11.2] (n = 175) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 210 | 145 | 22.1% [14.3, 32.5] (n = 145) | 22.9% [16.2, 31.2] (n = 210) | 34.5% [24.6, 45.9] (n = 145) | 5.5% [2.2, 13.4] (n = 145) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 168 | 129 | 20.9% [12.9, 32.1] (n = 129) | 26.2% [18.1, 36.2] (n = 168) | 100.0% [97.1, 100.0] (n = 129) | 10.1% [5.1, 19.1] (n = 129) | low |
| mage_chronomancer | Mage | STRONG | 17 | 186 | 139 | 20.9% [13.3, 31.2] (n = 139) | 17.2% [10.8, 26.3] (n = 186) | 99.3% [96.1, 99.9] (n = 139) | 15.8% [9.3, 25.7] (n = 139) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 131 | 20.6% [12.7, 31.7] (n = 131) | 18.9% [12.2, 28.0] (n = 180) | 100.0% [97.2, 100.0] (n = 131) | 16.0% [9.1, 26.6] (n = 131) | low |
| mech_siege_frame | Mech | STRONG | 18 | 560 | 429 | 20.5% [15.7, 26.3] (n = 429) | 20.0% [15.6, 25.3] (n = 560) | 72.7% [66.3, 78.3] (n = 429) | 13.1% [9.2, 18.2] (n = 429) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 182 | 146 | 19.2% [11.9, 29.4] (n = 146) | 28.0% [20.1, 37.5] (n = 182) | 100.0% [97.4, 100.0] (n = 146) | 9.7% [4.9, 18.3] (n = 144) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 202 | 150 | 18.7% [11.5, 28.8] (n = 150) | 20.8% [14.1, 29.6] (n = 202) | 98.7% [92.8, 99.8] (n = 150) | 21.6% [13.8, 32.2] (n = 148) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 192 | 142 | 18.3% [11.0, 28.9] (n = 142) | 25.0% [17.2, 34.9] (n = 192) | 69.7% [58.3, 79.1] (n = 142) | 12.7% [6.8, 22.4] (n = 142) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 186 | 145 | 17.2% [10.3, 27.4] (n = 145) | 21.5% [14.5, 30.8] (n = 186) | 100.0% [97.4, 100.0] (n = 145) | 13.3% [7.3, 22.9] (n = 143) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 660 | 500 | 16.8% [12.6, 22.0] (n = 500) | 20.5% [16.5, 25.1] (n = 660) | 100.0% [99.2, 100.0] (n = 500) | 8.8% [5.9, 12.9] (n = 500) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 143 | 16.8% [9.9, 27.1] (n = 143) | 20.9% [14.1, 29.8] (n = 196) | 100.0% [97.4, 100.0] (n = 143) | 9.8% [4.8, 18.9] (n = 143) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 153 | 8.5% [4.1, 16.7] (n = 153) | 18.2% [11.8, 27.0] (n = 192) | 100.0% [97.6, 100.0] (n = 153) | 4.0% [1.4, 11.2] (n = 149) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 180 | 138 | 8.0% [3.6, 16.6] (n = 138) | 25.6% [17.5, 35.7] (n = 180) | 29.0% [19.6, 40.5] (n = 138) | 6.5% [2.8, 14.7] (n = 138) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2619 | 63.7% [61.2, 66.1] (n = 2619) | 19.8% [17.8, 22.1] (n = 2615) |
| beast-feral-rage | Beast | 82 | 70.7% [55.4, 82.5] (n = 82) | 30.5% [18.8, 45.4] (n = 82) |
| beast-pack-call | Beast | 102 | 60.8% [47.3, 72.8] (n = 102) | 25.5% [15.7, 38.6] (n = 102) |
| beast-savage-bite | Beast | 68 | 50.0% [34.1, 65.9] (n = 68) | 14.7% [6.4, 30.1] (n = 68) |
| celestial-divine-blessing | Celestial | 86 | 65.1% [50.6, 77.3] (n = 86) | 36.0% [23.8, 50.4] (n = 86) |
| celestial-last-light | Celestial | 72 | 63.9% [47.6, 77.5] (n = 72) | 19.4% [10.1, 34.2] (n = 72) |
| celestial-purify | Celestial | 228 | 30.7% [23.1, 39.5] (n = 228) | 9.6% [5.5, 16.3] (n = 228) |
| demon-blood-pact | Demon | 82 | 56.1% [41.0, 70.1] (n = 82) | 30.5% [18.7, 45.5] (n = 82) |
| demon-damnation | Demon | 64 | 31.3% [17.9, 48.6] (n = 64) | 0.0% [0.0, 6.2] (n = 58) |
| demon-hex-of-ruin | Demon | 86 | 55.8% [41.1, 69.6] (n = 86) | 25.6% [14.9, 40.2] (n = 86) |
| dragon-dragonfire | Dragon | 255 | 38.4% [30.4, 47.2] (n = 255) | 20.4% [14.2, 28.3] (n = 255) |
| dragon-dragonscale | Dragon | 76 | 52.6% [36.8, 67.9] (n = 76) | 13.2% [5.7, 27.4] (n = 76) |
| dragon-tyrants-roar | Dragon | 107 | 49.5% [36.6, 62.5] (n = 107) | 18.7% [10.4, 31.2] (n = 107) |
| flame-blade | universal | 4055 | 71.4% [69.5, 73.2] (n = 4055) | 21.5% [19.8, 23.3] (n = 4055) |
| iron-fortress | universal | 4023 | 69.7% [67.7, 71.5] (n = 4023) | 19.9% [18.3, 21.6] (n = 4023) |
| knight-aegis | Knight | 78 | 39.7% [26.1, 55.1] (n = 78) | 9.2% [3.6, 21.8] (n = 76) |
| knight-hold-the-line | Knight | 89 | 61.8% [47.2, 74.5] (n = 89) | 21.8% [12.2, 35.9] (n = 87) |
| knight-rally-banner | Knight | 87 | 63.2% [48.7, 75.7] (n = 87) | 25.3% [14.7, 39.9] (n = 87) |
| lightning-dash | universal | 2289 | 72.7% [70.1, 75.1] (n = 2289) | 21.6% [19.4, 24.0] (n = 2289) |
| mage-arcane-surge | Mage | 120 | 45.8% [34.1, 58.0] (n = 120) | 25.8% [16.5, 38.1] (n = 120) |
| mage-counterspell | Mage | 60 | 50.0% [33.2, 66.8] (n = 60) | 10.0% [3.5, 25.6] (n = 60) |
| mage-transmutation | Mage | 70 | 27.1% [15.4, 43.3] (n = 70) | 21.4% [11.2, 37.1] (n = 70) |
| mech-adaptive-shift | Mech | 218 | 27.1% [19.7, 35.9] (n = 218) | 11.5% [6.9, 18.5] (n = 218) |
| mech-countermeasure | Mech | 101 | 36.6% [24.9, 50.3] (n = 101) | 15.8% [8.4, 27.9] (n = 101) |
| mech-overclock | Mech | 77 | 53.2% [38.0, 67.9] (n = 77) | 18.2% [9.1, 33.0] (n = 77) |
| mirror-curse | universal | 2330 | 51.5% [48.7, 54.2] (n = 2330) | 12.4% [10.6, 14.4] (n = 2326) |
| ninja-assassins-mark | Ninja | 73 | 54.8% [38.7, 69.9] (n = 73) | 13.7% [6.0, 28.4] (n = 73) |
| ninja-shadow-feint | Ninja | 68 | 64.7% [47.9, 78.5] (n = 68) | 39.7% [25.3, 56.1] (n = 68) |
| ninja-smoke-screen | Ninja | 74 | 45.9% [31.0, 61.6] (n = 74) | 14.9% [6.9, 29.1] (n = 74) |
| pirate-broadside | Pirate | 74 | 54.1% [38.8, 68.6] (n = 74) | 20.3% [10.9, 34.6] (n = 74) |
| pirate-plunder | Pirate | 64 | 64.1% [47.1, 78.1] (n = 64) | 40.6% [25.9, 57.2] (n = 64) |
| pirate-victory-rum | Pirate | 72 | 37.5% [23.6, 53.8] (n = 72) | 25.0% [14.7, 39.2] (n = 72) |
| samurai-focused-strike | Samurai | 65 | 58.5% [41.6, 73.5] (n = 65) | 9.2% [3.2, 23.9] (n = 65) |
| samurai-perfect-parry | Samurai | 70 | 54.3% [38.2, 69.5] (n = 70) | 31.4% [18.5, 48.0] (n = 70) |
| samurai-unwavering-blade | Samurai | 69 | 44.9% [29.7, 61.1] (n = 69) | 32.8% [19.7, 49.3] (n = 67) |
| spell-shield | universal | 2611 | 52.9% [50.4, 55.5] (n = 2611) | 5.7% [4.6, 7.1] (n = 2566) |
| spirit-mind-fog | Spirit | 229 | 48.9% [39.9, 58.0] (n = 229) | 38.3% [29.9, 47.5] (n = 227) |
| spirit-phantom-ward | Spirit | 58 | 63.8% [46.6, 78.0] (n = 58) | 29.3% [16.0, 47.4] (n = 58) |
| spirit-spirit-silence | Spirit | 70 | 45.7% [30.1, 62.2] (n = 70) | 14.3% [6.2, 29.5] (n = 70) |
| time-snare | universal | 2217 | 66.6% [63.8, 69.2] (n = 2217) | 19.7% [17.5, 22.1] (n = 2215) |
| undead-deathless | Undead | 73 | 47.9% [33.0, 63.3] (n = 73) | 15.1% [7.0, 29.4] (n = 73) |
| undead-grave-chill | Undead | 84 | 50.0% [36.2, 63.8] (n = 84) | 7.1% [2.7, 17.6] (n = 84) |
| undead-raise-the-fallen | Undead | 81 | 55.6% [40.2, 69.9] (n = 81) | 32.1% [20.3, 46.8] (n = 81) |
| weakening-curse | universal | 2300 | 68.8% [66.1, 71.3] (n = 2300) | 20.1% [17.8, 22.5] (n = 2298) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29978 |
| Duels per set | 3: 3686 (46.1%); 4: 2650 (33.1%); 5: 1664 (20.8%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 29978) |
| Initial marker holder wins the set | 50.3% [50.1, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 29978) |
| Tie-breaks | FINAL_SPEED: 1180 (3.9%); NONE: 28567 (95.3%); PRIORITY_MARKER: 231 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5932 | 4542 | 53.9% [52.0, 55.7] (n = 4542) |
| Celestial | 29204 | 9646 | 7392 | 50.3% [48.8, 51.8] (n = 7392) |
| Demon | 16856 | 5326 | 4010 | 48.8% [46.6, 51.1] (n = 4010) |
| Dragon | 28740 | 9424 | 6992 | 47.3% [45.6, 48.9] (n = 6992) |
| Knight | 16120 | 5128 | 3835 | 55.9% [53.7, 58.1] (n = 3835) |
| Mage | 15364 | 4862 | 3622 | 46.1% [43.8, 48.3] (n = 3622) |
| Mech | 26900 | 8980 | 6596 | 47.1% [45.5, 48.7] (n = 6596) |
| Ninja | 16412 | 5602 | 4149 | 51.1% [49.0, 53.2] (n = 4149) |
| Pirate | 15360 | 5136 | 3869 | 49.1% [46.9, 51.3] (n = 3869) |
| Samurai | 16200 | 5634 | 4322 | 48.9% [46.8, 50.9] (n = 4322) |
| Spirit | 26996 | 9268 | 6886 | 53.8% [52.2, 55.3] (n = 6886) |
| Undead | 15388 | 5062 | 3741 | 48.1% [45.9, 50.3] (n = 3741) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 744 | 8.5% [6.1, 11.7] (n = 744) |
| 2+1+1+1 | 2432 | 21.5% [19.4, 23.7] (n = 2432) |
| 2+2+1 | 2050 | 35.2% [32.5, 37.9] (n = 2050) |
| 3+1+1 | 1468 | 45.6% [42.4, 49.0] (n = 1468) |
| 3+2 | 4646 | 53.6% [51.8, 55.4] (n = 4646) |
| 4+1 | 2672 | 62.1% [59.7, 64.5] (n = 2672) |
| 5 | 1988 | 94.3% [92.7, 95.5] (n = 1988) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9304 |
| partnership qualifies | 3092 |
| two factions with two fighters, not partners | 3604 |

| Deck archetype | Set win rate |
|---|---|
| duo | 62.5% [60.9, 64.0] (n = 3208) |
| pair-duo | 53.4% [52.1, 54.7] (n = 3276) |
| quad | 46.8% [45.3, 48.2] (n = 3220) |
| random | 39.0% [37.4, 40.6] (n = 3188) |
| ready | 48.2% [46.8, 49.6] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59956 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15892 | 26.5% | 15728 | 80 | 84 | 39.6% [38.5, 40.6] (n = 15892) |
| tier II | 25184 | 42.0% | 25086 | 98 | 0 | 58.9% [58.1, 59.7] (n = 25184) |
| tier III | 7066 | 11.8% | 7022 | 44 | 0 | 81.5% [80.1, 82.9] (n = 7066) |
| partnership | 11523 | 19.2% | 11453 | 56 | 14 | 56.9% [55.6, 58.1] (n = 11523) |
| pair same-faction | 13633 | 22.7% | 13578 | 47 | 8 | 57.8% [56.9, 58.7] (n = 13633) |
| pair cross-faction | 8369 | 14.0% | 8310 | 21 | 38 | 43.1% [41.8, 44.5] (n = 8369) |
| chain 1-faction | 9908 | 16.5% | 9875 | 33 | 0 | 78.5% [77.4, 79.5] (n = 9908) |
| chain 2-faction | 259 | 0.4% | 255 | 4 | 0 | 54.1% [45.7, 62.2] (n = 259) |
| chain 3-faction | 32 | 0.1% | 32 | 0 | 0 | 62.5% [38.6, 81.5] (n = 32) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 22002 / 10199 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 285 (2.8%); pair same-faction: 9908 (97.1%) |
| Most selected synergies | celestial-host-ii (3357), spirit-veil-ii (2925), dragon-roost-ii (2905), mech-assembly-ii (2699), celestial-host-i (2167), beast-wild-pack-ii (2006), spirit-veil-i (1988), dragon-roost-i (1900) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 8090 (13.5%); 1: 20212 (33.7%); 2: 23308 (38.9%); 3: 8346 (13.9%) |
| Duel win rate with 0 synergies | 19.8% [18.6, 21.1] (n = 8090) |
| Duel win rate with 1 synergies | 42.9% [42.2, 43.6] (n = 20212) |
| Duel win rate with 2 synergies | 64.0% [63.3, 64.7] (n = 23308) |
| Duel win rate with 3 synergies | 57.3% [55.9, 58.8] (n = 8346) |
| Applied effects on a fighter | mean 3.33, sd 1.56 |
| Own sources with an applied effect | mean 2.41, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 23.7% [23.3, 24.2] (n = 51866) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 112; magic card: 54; own ability: 112; own magic: 54 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 699 (2.3%); no counter: 9997 (33.3%); one side's counter bonus applied: 19282 (64.3%) |
| The sole counter bonus wins the duel | 70.3% [69.4, 71.2] (n = 19282) |
| Counter cycle | normal: 29978 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.1% [32.8, 33.4] (n = 59956) |
| Side with magic wins | 60.7% [59.9, 61.5] (n = 19841) |
| Own magic decided the duel | 16.7% [16.0, 17.5] (n = 19787) |
| Suppressed committed magic | armor-shatter: 35; beast-feral-rage: 2; beast-savage-bite: 2; celestial-last-light: 2; celestial-purify: 10; demon-blood-pact: 2; demon-damnation: 4; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-dragonscale: 5; dragon-tyrants-roar: 8; flame-blade: 59; iron-fortress: 38; knight-hold-the-line: 4; knight-rally-banner: 2; lightning-dash: 18; mage-arcane-surge: 1; mage-counterspell: 2; mech-adaptive-shift: 6; mech-countermeasure: 2; mech-overclock: 4; mirror-curse: 42; ninja-assassins-mark: 4; pirate-broadside: 4; pirate-plunder: 2; pirate-victory-rum: 4; samurai-perfect-parry: 2; samurai-unwavering-blade: 6; spell-shield: 26; spirit-mind-fog: 6; spirit-phantom-ward: 2; spirit-spirit-silence: 4; time-snare: 34; undead-deathless: 2; undead-grave-chill: 4; undead-raise-the-fallen: 2; weakening-curse: 37 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1779 | 60.0% [56.8, 63.0] (n = 1779) |
| beast-feral-rage | 154 | 73.4% [63.0, 81.7] (n = 154) |
| beast-pack-call | 163 | 70.6% [60.1, 79.2] (n = 163) |
| beast-savage-bite | 108 | 58.3% [45.3, 70.3] (n = 108) |
| celestial-divine-blessing | 136 | 71.3% [59.6, 80.7] (n = 136) |
| celestial-last-light | 119 | 69.7% [57.6, 79.6] (n = 119) |
| celestial-purify | 295 | 42.7% [35.3, 50.5] (n = 295) |
| demon-blood-pact | 145 | 67.6% [55.9, 77.4] (n = 145) |
| demon-damnation | 106 | 42.5% [30.3, 55.6] (n = 106) |
| demon-hex-of-ruin | 150 | 72.7% [62.2, 81.1] (n = 150) |
| dragon-dragonfire | 314 | 45.9% [38.1, 53.8] (n = 314) |
| dragon-dragonscale | 150 | 73.3% [62.2, 82.1] (n = 150) |
| dragon-tyrants-roar | 176 | 72.7% [63.0, 80.6] (n = 176) |
| flame-blade | 3254 | 72.0% [69.9, 74.0] (n = 3254) |
| iron-fortress | 2051 | 62.0% [59.0, 64.9] (n = 2051) |
| knight-aegis | 126 | 56.3% [44.4, 67.6] (n = 126) |
| knight-hold-the-line | 120 | 71.7% [59.7, 81.2] (n = 120) |
| knight-rally-banner | 152 | 75.0% [64.1, 83.4] (n = 152) |
| lightning-dash | 1475 | 65.2% [61.7, 68.5] (n = 1475) |
| mage-arcane-surge | 156 | 67.9% [57.0, 77.2] (n = 156) |
| mage-counterspell | 113 | 56.6% [44.1, 68.4] (n = 113) |
| mage-transmutation | 109 | 53.2% [40.7, 65.3] (n = 109) |
| mech-adaptive-shift | 265 | 32.1% [24.9, 40.1] (n = 265) |
| mech-countermeasure | 143 | 53.1% [41.9, 64.0] (n = 143) |
| mech-overclock | 123 | 65.0% [52.4, 75.9] (n = 123) |
| mirror-curse | 1431 | 47.9% [44.4, 51.5] (n = 1431) |
| ninja-assassins-mark | 122 | 69.7% [57.5, 79.6] (n = 122) |
| ninja-shadow-feint | 124 | 72.6% [60.2, 82.2] (n = 124) |
| ninja-smoke-screen | 121 | 60.3% [48.1, 71.4] (n = 121) |
| pirate-broadside | 120 | 58.3% [45.6, 70.0] (n = 120) |
| pirate-plunder | 98 | 71.4% [57.8, 82.0] (n = 98) |
| pirate-victory-rum | 118 | 58.5% [46.8, 69.3] (n = 118) |
| samurai-focused-strike | 124 | 61.3% [48.8, 72.4] (n = 124) |
| samurai-perfect-parry | 152 | 57.9% [46.5, 68.5] (n = 152) |
| samurai-unwavering-blade | 140 | 65.0% [53.4, 75.1] (n = 140) |
| spell-shield | 1705 | 43.7% [40.5, 46.9] (n = 1705) |
| spirit-mind-fog | 280 | 52.5% [44.6, 60.3] (n = 280) |
| spirit-phantom-ward | 92 | 81.5% [68.4, 90.0] (n = 92) |
| spirit-spirit-silence | 132 | 65.2% [53.1, 75.5] (n = 132) |
| time-snare | 1416 | 63.5% [60.0, 66.8] (n = 1416) |
| undead-deathless | 129 | 55.0% [43.4, 66.1] (n = 129) |
| undead-grave-chill | 132 | 68.2% [56.2, 78.1] (n = 132) |
| undead-raise-the-fallen | 123 | 59.3% [47.4, 70.3] (n = 123) |
| weakening-curse | 1400 | 60.4% [56.8, 63.8] (n = 1400) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5771 (19.3%); chaotic-battlefield: 6147 (20.5%); heavy-fog: 5989 (20.0%); knights-kingdom: 5982 (20.0%); wind-festival: 6089 (20.3%) |
| Chosen by the previous loser | blood-moon: 4239; chaotic-battlefield: 4535; heavy-fog: 4297; knights-kingdom: 4446; wind-festival: 4461 |
| The chooser wins the duel | 37.5% [36.5, 38.4] (n = 21978) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.35, sd 5.25; max 68 |
| Loser's power | mean 29.67, sd 4.71 |
| Margin | mean 6.68, sd 5.07; max 36 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 14 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.0% [58.4, 59.6] (n = 28578) |
| strength MODERATE | 45.6% [44.9, 46.4] (n = 20399) |
| strength STRONG | 36.4% [34.9, 37.9] (n = 6972) |
| strength EXCEPTIONAL | 32.0% [30.1, 34.0] (n = 4007) |
| stat total 15 | 30.4% [27.5, 33.4] (n = 1720) |
| stat total 16 | 33.2% [30.7, 35.9] (n = 2287) |
| stat total 17 | 32.9% [29.4, 36.5] (n = 1198) |
| stat total 18 | 37.1% [35.4, 38.8] (n = 5774) |
| stat total 19 | 43.2% [42.2, 44.1] (n = 13904) |
| stat total 20 | 50.9% [49.3, 52.4] (n = 6495) |
| stat total 21 | 58.7% [58.0, 59.3] (n = 25848) |
| stat total 22 | 62.0% [59.5, 64.5] (n = 2730) |
| submitted stance ATTACK | 54.8% [54.1, 55.5] (n = 23419) |
| submitted stance DEFENSE | 49.9% [49.0, 50.8] (n = 18185) |
| submitted stance SPEED | 44.0% [43.1, 44.9] (n = 18352) |
| Own ability decisive (all fighters) | 9.2% [8.9, 9.5] (n = 59844) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_shield_maiden | Knight | WEAK | 21 | 478 | 374 | 74.3% [67.7, 80.0] (n = 374) | 66.7% [60.9, 72.1] (n = 478) | 26.7% [21.0, 33.4] (n = 374) | 9.4% [5.9, 14.6] (n = 374) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 400 | 335 | 70.7% [63.7, 76.9] (n = 335) | 63.7% [57.7, 69.4] (n = 400) | 92.2% [87.3, 95.4] (n = 335) | 15.2% [10.6, 21.4] (n = 335) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 458 | 387 | 69.8% [62.9, 75.8] (n = 387) | 66.2% [60.7, 71.2] (n = 458) | 14.5% [10.3, 19.9] (n = 387) | 3.6% [1.8, 7.1] (n = 387) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 456 | 396 | 68.9% [62.4, 74.8] (n = 396) | 63.8% [58.5, 68.8] (n = 456) | 83.6% [77.9, 88.0] (n = 396) | 10.1% [6.8, 14.8] (n = 396) | high |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 210 | 153 | 68.6% [58.1, 77.6] (n = 153) | 29.0% [21.3, 38.3] (n = 210) | 98.7% [93.0, 99.8] (n = 153) | 52.4% [41.1, 63.4] (n = 147) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 482 | 380 | 67.4% [60.6, 73.5] (n = 380) | 63.3% [58.0, 68.2] (n = 482) | 42.1% [35.6, 48.9] (n = 380) | 8.4% [5.3, 13.2] (n = 380) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1396 | 1063 | 66.0% [62.2, 69.7] (n = 1063) | 61.1% [58.1, 64.0] (n = 1396) | 33.6% [29.6, 37.8] (n = 1063) | 19.4% [16.2, 23.1] (n = 1055) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 482 | 381 | 65.9% [59.0, 72.2] (n = 381) | 55.0% [49.7, 60.1] (n = 482) | 98.2% [94.7, 99.4] (n = 381) | 17.8% [13.3, 23.5] (n = 381) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 542 | 436 | 65.4% [58.7, 71.4] (n = 436) | 61.3% [56.0, 66.2] (n = 542) | 5.5% [3.2, 9.2] (n = 436) | 0.9% [0.3, 3.3] (n = 436) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 416 | 265 | 65.3% [56.9, 72.8] (n = 265) | 55.0% [48.8, 61.2] (n = 416) | 63.8% [55.5, 71.3] (n = 265) | 26.0% [19.1, 34.4] (n = 265) | high |
| beast_cave_bear | Beast | WEAK | 21 | 534 | 429 | 65.3% [59.3, 70.8] (n = 429) | 62.0% [57.4, 66.4] (n = 534) | 69.7% [64.1, 74.8] (n = 429) | 10.0% [6.8, 14.6] (n = 429) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 498 | 400 | 65.3% [58.7, 71.3] (n = 400) | 62.2% [56.5, 67.6] (n = 498) | 14.2% [10.0, 19.8] (n = 400) | 3.5% [1.7, 7.1] (n = 400) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 510 | 416 | 65.1% [58.7, 71.1] (n = 416) | 62.0% [56.8, 66.8] (n = 510) | 34.4% [28.4, 40.9] (n = 416) | 9.4% [6.2, 14.0] (n = 416) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 462 | 315 | 65.1% [57.3, 72.1] (n = 315) | 54.8% [48.9, 60.5] (n = 462) | 98.1% [94.5, 99.4] (n = 315) | 7.7% [4.6, 12.7] (n = 311) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 526 | 439 | 64.7% [58.0, 70.9] (n = 439) | 68.8% [63.7, 73.5] (n = 526) | 30.5% [24.6, 37.2] (n = 439) | 4.1% [2.2, 7.6] (n = 439) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 506 | 399 | 64.4% [57.6, 70.7] (n = 399) | 62.5% [57.1, 67.5] (n = 506) | 44.6% [37.8, 51.6] (n = 399) | 4.8% [2.6, 8.6] (n = 399) | high |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 384 | 290 | 63.4% [55.6, 70.6] (n = 290) | 51.6% [45.2, 57.8] (n = 384) | 60.3% [52.4, 67.8] (n = 290) | 13.8% [9.2, 20.1] (n = 290) | high |
| knight_iron_charger | Knight | WEAK | 21 | 436 | 372 | 63.2% [55.9, 69.9] (n = 372) | 65.4% [59.3, 71.0] (n = 436) | 4.8% [2.6, 8.9] (n = 372) | 0.0% [0.0, 1.0] (n = 372) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 480 | 376 | 63.0% [56.0, 69.5] (n = 376) | 59.0% [53.0, 64.7] (n = 480) | 27.7% [21.7, 34.5] (n = 376) | 5.6% [3.2, 9.7] (n = 376) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 426 | 336 | 62.5% [55.1, 69.4] (n = 336) | 64.1% [58.3, 69.5] (n = 426) | 32.1% [25.4, 39.7] (n = 336) | 4.3% [2.1, 8.6] (n = 326) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 490 | 398 | 62.3% [55.9, 68.3] (n = 398) | 59.6% [54.1, 64.9] (n = 490) | 78.1% [72.5, 82.9] (n = 398) | 8.3% [5.3, 12.7] (n = 398) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 572 | 464 | 62.3% [55.9, 68.3] (n = 464) | 64.7% [59.5, 69.6] (n = 572) | 31.0% [25.5, 37.1] (n = 464) | 3.0% [1.5, 6.1] (n = 464) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 458 | 354 | 62.1% [55.0, 68.8] (n = 354) | 57.2% [51.4, 62.9] (n = 458) | 68.9% [62.5, 74.7] (n = 354) | 9.3% [5.9, 14.4] (n = 354) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 482 | 379 | 62.0% [55.2, 68.4] (n = 379) | 59.1% [53.5, 64.5] (n = 482) | 76.3% [70.3, 81.3] (n = 379) | 10.0% [6.7, 14.8] (n = 379) | high |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1378 | 1093 | 61.8% [57.6, 65.8] (n = 1093) | 60.4% [57.3, 63.5] (n = 1378) | 24.1% [20.8, 27.6] (n = 1093) | 5.0% [3.5, 7.1] (n = 1093) | high |
| beast_wild_boar | Beast | WEAK | 21 | 518 | 451 | 61.0% [54.6, 67.0] (n = 451) | 62.7% [57.4, 67.8] (n = 518) | 15.3% [11.3, 20.3] (n = 451) | 4.2% [2.3, 7.6] (n = 451) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 502 | 419 | 60.9% [54.5, 66.8] (n = 419) | 61.8% [56.5, 66.8] (n = 502) | 35.1% [28.9, 41.8] (n = 419) | 7.9% [5.0, 12.3] (n = 419) |  |
| celestial_choir_herald | Celestial | MODERATE | 19 | 324 | 240 | 60.8% [51.8, 69.2] (n = 240) | 53.7% [46.8, 60.5] (n = 324) | 87.1% [79.6, 92.1] (n = 240) | 24.6% [17.7, 33.0] (n = 240) |  |
| undead_restless_shade | Undead | WEAK | 21 | 448 | 347 | 60.8% [53.6, 67.6] (n = 347) | 56.5% [50.7, 62.1] (n = 448) | 68.3% [61.0, 74.8] (n = 347) | 10.1% [6.5, 15.4] (n = 347) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 524 | 413 | 60.8% [54.5, 66.7] (n = 413) | 60.7% [55.4, 65.7] (n = 524) | 68.8% [62.5, 74.4] (n = 413) | 7.7% [4.9, 12.1] (n = 413) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 450 | 362 | 60.8% [53.6, 67.5] (n = 362) | 62.0% [56.1, 67.5] (n = 450) | 15.2% [10.5, 21.5] (n = 362) | 0.6% [0.1, 3.0] (n = 362) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 238 | 167 | 60.5% [50.2, 69.9] (n = 167) | 35.7% [28.0, 44.2] (n = 238) | 96.4% [89.9, 98.8] (n = 167) | 44.9% [35.3, 55.0] (n = 167) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 512 | 374 | 60.4% [53.5, 66.9] (n = 374) | 61.9% [56.5, 67.1] (n = 512) | 33.4% [27.0, 40.5] (n = 374) | 2.9% [1.4, 6.3] (n = 374) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1400 | 1062 | 59.8% [55.8, 63.7] (n = 1062) | 60.5% [57.4, 63.5] (n = 1400) | 23.3% [19.9, 27.0] (n = 1062) | 7.0% [5.1, 9.4] (n = 1062) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 632 | 515 | 59.4% [53.5, 65.1] (n = 515) | 66.6% [62.2, 70.8] (n = 632) | 6.6% [4.3, 10.1] (n = 515) | 0.4% [0.1, 2.2] (n = 515) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 488 | 401 | 59.1% [52.1, 65.8] (n = 401) | 60.0% [54.6, 65.2] (n = 488) | 73.3% [67.4, 78.5] (n = 401) | 12.0% [8.4, 16.8] (n = 401) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 452 | 324 | 59.0% [51.4, 66.1] (n = 324) | 61.7% [55.9, 67.3] (n = 452) | 35.2% [28.2, 42.8] (n = 324) | 5.2% [2.8, 9.6] (n = 324) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 414 | 306 | 58.2% [50.4, 65.5] (n = 306) | 50.2% [44.2, 56.3] (n = 414) | 47.7% [40.4, 55.1] (n = 306) | 5.9% [3.2, 10.5] (n = 306) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 480 | 399 | 58.1% [51.4, 64.6] (n = 399) | 62.1% [56.3, 67.6] (n = 480) | 32.3% [26.2, 39.1] (n = 399) | 6.5% [3.9, 10.7] (n = 399) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 524 | 434 | 58.1% [51.3, 64.5] (n = 434) | 59.9% [54.7, 64.9] (n = 524) | 51.4% [44.9, 57.8] (n = 434) | 6.9% [4.3, 10.8] (n = 434) |  |
| mech_steam_golem | Mech | WEAK | 21 | 472 | 394 | 57.6% [50.7, 64.3] (n = 394) | 58.3% [52.8, 63.5] (n = 472) | 10.2% [6.8, 14.9] (n = 394) | 1.0% [0.3, 3.6] (n = 394) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 452 | 378 | 56.9% [50.1, 63.4] (n = 378) | 61.3% [55.7, 66.6] (n = 452) | 38.1% [31.5, 45.1] (n = 378) | 5.6% [3.1, 9.7] (n = 378) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 522 | 408 | 56.9% [50.4, 63.1] (n = 408) | 57.1% [51.6, 62.4] (n = 522) | 35.3% [29.2, 41.9] (n = 408) | 3.9% [2.1, 7.2] (n = 408) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 438 | 363 | 56.7% [49.2, 64.0] (n = 363) | 54.1% [48.1, 60.0] (n = 438) | 28.9% [23.1, 35.6] (n = 363) | 4.1% [2.1, 7.9] (n = 363) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1358 | 1053 | 56.6% [52.5, 60.6] (n = 1053) | 56.2% [52.9, 59.4] (n = 1358) | 22.2% [18.6, 26.3] (n = 1053) | 3.2% [2.1, 5.0] (n = 1053) |  |
| mech_signal_relay | Mech | WEAK | 21 | 512 | 365 | 56.4% [49.4, 63.2] (n = 365) | 56.6% [51.3, 61.8] (n = 512) | 53.7% [46.6, 60.7] (n = 365) | 10.1% [6.5, 15.4] (n = 365) |  |
| mage_star_sage | Mage | MODERATE | 20 | 372 | 275 | 56.4% [47.7, 64.7] (n = 275) | 49.5% [43.5, 55.4] (n = 372) | 41.5% [33.5, 49.9] (n = 275) | 14.9% [10.1, 21.5] (n = 275) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 560 | 476 | 56.3% [50.1, 62.3] (n = 476) | 58.4% [53.4, 63.2] (n = 560) | 27.1% [21.5, 33.5] (n = 476) | 0.8% [0.2, 3.0] (n = 476) |  |
| beast_silverback | Beast | MODERATE | 20 | 420 | 329 | 56.2% [49.0, 63.2] (n = 329) | 56.0% [49.7, 62.0] (n = 420) | 24.6% [18.9, 31.4] (n = 329) | 5.2% [2.7, 9.5] (n = 329) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 454 | 358 | 56.1% [49.2, 62.9] (n = 358) | 57.7% [52.0, 63.2] (n = 454) | 38.0% [31.2, 45.3] (n = 358) | 5.3% [2.9, 9.5] (n = 358) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 374 | 253 | 56.1% [47.4, 64.5] (n = 253) | 58.3% [51.7, 64.6] (n = 374) | 49.8% [42.0, 57.6] (n = 253) | 5.1% [2.5, 10.4] (n = 253) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 272 | 195 | 55.9% [46.1, 65.2] (n = 195) | 51.5% [44.0, 58.9] (n = 272) | 100.0% [98.1, 100.0] (n = 195) | 14.9% [8.7, 24.3] (n = 195) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 390 | 280 | 55.7% [48.0, 63.2] (n = 280) | 49.7% [43.6, 55.9] (n = 390) | 31.8% [24.9, 39.6] (n = 280) | 5.7% [3.1, 10.4] (n = 280) |  |
| undead_bone_archer | Undead | WEAK | 21 | 392 | 303 | 55.4% [47.6, 63.1] (n = 303) | 59.4% [53.2, 65.3] (n = 392) | 53.5% [45.5, 61.3] (n = 303) | 4.6% [2.3, 9.0] (n = 303) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1346 | 1026 | 55.4% [51.2, 59.4] (n = 1026) | 59.9% [56.6, 63.0] (n = 1346) | 6.2% [4.5, 8.6] (n = 1026) | 1.2% [0.5, 2.5] (n = 1026) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 498 | 396 | 55.1% [48.2, 61.7] (n = 396) | 63.1% [57.6, 68.2] (n = 498) | 12.1% [8.0, 17.9] (n = 396) | 0.5% [0.1, 2.8] (n = 396) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 536 | 437 | 54.9% [48.5, 61.2] (n = 437) | 55.6% [50.5, 60.6] (n = 536) | 39.8% [33.5, 46.4] (n = 437) | 8.5% [5.5, 12.7] (n = 437) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 294 | 224 | 54.5% [45.5, 63.2] (n = 224) | 46.9% [40.1, 53.9] (n = 294) | 91.1% [84.7, 95.0] (n = 224) | 21.9% [15.1, 30.6] (n = 224) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 552 | 445 | 54.4% [48.2, 60.4] (n = 445) | 61.4% [56.3, 66.3] (n = 552) | 33.0% [27.2, 39.5] (n = 445) | 5.4% [3.1, 9.2] (n = 445) |  |
| undead_grave_digger | Undead | WEAK | 21 | 454 | 369 | 53.9% [46.8, 60.9] (n = 369) | 59.3% [53.7, 64.5] (n = 454) | 27.6% [21.7, 34.6] (n = 369) | 5.4% [3.0, 9.5] (n = 369) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1376 | 1090 | 53.6% [49.6, 57.6] (n = 1090) | 58.8% [55.6, 61.9] (n = 1376) | 40.8% [36.7, 45.1] (n = 1090) | 4.9% [3.4, 6.9] (n = 1090) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 406 | 320 | 53.4% [46.2, 60.5] (n = 320) | 57.9% [51.9, 63.6] (n = 406) | 28.1% [21.5, 35.8] (n = 320) | 3.8% [1.8, 7.7] (n = 320) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1388 | 1064 | 53.3% [49.2, 57.3] (n = 1064) | 56.1% [52.8, 59.2] (n = 1388) | 39.0% [34.9, 43.3] (n = 1064) | 4.3% [2.9, 6.3] (n = 1064) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 354 | 274 | 53.3% [45.2, 61.2] (n = 274) | 47.7% [41.5, 54.1] (n = 354) | 81.0% [73.1, 87.0] (n = 274) | 12.4% [7.9, 19.0] (n = 274) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1354 | 1011 | 53.1% [49.0, 57.2] (n = 1011) | 53.5% [50.2, 56.7] (n = 1354) | 73.7% [70.0, 77.1] (n = 1011) | 7.8% [5.8, 10.5] (n = 1011) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1370 | 1018 | 53.0% [48.8, 57.3] (n = 1018) | 57.3% [54.0, 60.6] (n = 1370) | 65.0% [60.9, 69.0] (n = 1018) | 8.8% [6.7, 11.6] (n = 1018) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 494 | 401 | 52.6% [46.1, 59.0] (n = 401) | 62.1% [56.9, 67.1] (n = 494) | 12.5% [8.4, 18.1] (n = 401) | 3.0% [1.4, 6.3] (n = 401) |  |
| mage_ley_walker | Mage | WEAK | 21 | 492 | 384 | 52.3% [45.3, 59.3] (n = 384) | 57.5% [51.9, 63.0] (n = 492) | 38.5% [32.1, 45.5] (n = 384) | 3.9% [2.0, 7.5] (n = 384) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 244 | 163 | 52.1% [42.1, 62.0] (n = 163) | 34.4% [27.2, 42.5] (n = 244) | 95.1% [88.0, 98.1] (n = 163) | 31.3% [22.7, 41.4] (n = 163) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 332 | 240 | 51.2% [43.0, 59.5] (n = 240) | 51.2% [44.7, 57.7] (n = 332) | 30.4% [22.9, 39.1] (n = 240) | 2.5% [0.9, 7.1] (n = 240) |  |
| mage_battle_mage | Mage | WEAK | 21 | 430 | 331 | 51.1% [43.6, 58.5] (n = 331) | 53.5% [47.5, 59.4] (n = 430) | 32.0% [25.1, 39.8] (n = 331) | 1.8% [0.6, 5.2] (n = 331) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 266 | 222 | 50.9% [41.7, 60.0] (n = 222) | 51.5% [43.6, 59.3] (n = 266) | 56.8% [47.2, 65.9] (n = 222) | 5.0% [2.3, 10.6] (n = 222) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1398 | 1080 | 50.3% [46.3, 54.2] (n = 1080) | 55.4% [52.2, 58.5] (n = 1398) | 28.2% [24.5, 32.3] (n = 1080) | 4.7% [3.2, 6.9] (n = 1080) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 336 | 247 | 50.2% [42.1, 58.3] (n = 247) | 46.4% [39.6, 53.4] (n = 336) | 94.3% [88.9, 97.2] (n = 247) | 13.4% [8.4, 20.7] (n = 247) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 976 | 783 | 50.1% [45.5, 54.6] (n = 783) | 47.2% [43.3, 51.2] (n = 976) | 98.0% [96.0, 99.0] (n = 783) | 11.4% [8.7, 14.8] (n = 783) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 302 | 196 | 50.0% [40.2, 59.8] (n = 196) | 50.3% [43.2, 57.5] (n = 302) | 92.9% [86.0, 96.5] (n = 196) | 12.2% [7.3, 19.8] (n = 196) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 326 | 212 | 50.0% [41.1, 58.9] (n = 212) | 43.9% [37.1, 50.8] (n = 326) | 60.8% [52.0, 69.1] (n = 212) | 8.5% [4.5, 15.3] (n = 212) |  |
| demon_soul_taker | Demon | STRONG | 18 | 310 | 204 | 49.5% [40.0, 59.1] (n = 204) | 37.1% [30.4, 44.3] (n = 310) | 98.0% [93.2, 99.5] (n = 204) | 28.9% [20.8, 38.7] (n = 204) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 1046 | 795 | 49.4% [44.7, 54.2] (n = 795) | 49.9% [46.2, 53.6] (n = 1046) | 41.8% [37.0, 46.6] (n = 795) | 12.8% [9.8, 16.5] (n = 782) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 346 | 247 | 49.4% [40.9, 58.0] (n = 247) | 48.8% [42.0, 55.8] (n = 346) | 99.2% [95.6, 99.9] (n = 247) | 8.1% [4.5, 14.2] (n = 247) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 328 | 226 | 49.1% [40.6, 57.7] (n = 226) | 52.4% [45.4, 59.4] (n = 328) | 35.0% [26.8, 44.1] (n = 226) | 12.8% [7.9, 20.2] (n = 226) |  |
| mage_storm_caller | Mage | STRONG | 18 | 246 | 190 | 48.9% [39.2, 58.8] (n = 190) | 41.5% [33.4, 50.0] (n = 246) | 98.9% [94.3, 99.8] (n = 190) | 23.7% [16.2, 33.3] (n = 190) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 378 | 275 | 47.6% [40.4, 55.0] (n = 275) | 52.1% [46.0, 58.2] (n = 378) | 14.5% [9.7, 21.2] (n = 275) | 2.2% [0.7, 6.2] (n = 275) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 282 | 194 | 47.4% [38.2, 56.8] (n = 194) | 50.7% [42.9, 58.5] (n = 282) | 39.7% [30.4, 49.8] (n = 194) | 7.2% [3.6, 14.1] (n = 194) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 350 | 244 | 47.1% [39.2, 55.3] (n = 244) | 43.7% [37.4, 50.3] (n = 350) | 69.3% [61.0, 76.4] (n = 244) | 9.4% [5.5, 15.6] (n = 244) |  |
| beast_den_mother | Beast | MODERATE | 20 | 430 | 313 | 47.0% [40.0, 54.1] (n = 313) | 53.7% [47.8, 59.5] (n = 430) | 55.6% [47.4, 63.5] (n = 313) | 5.5% [3.0, 9.8] (n = 309) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 274 | 208 | 46.6% [37.3, 56.2] (n = 208) | 46.4% [39.1, 53.8] (n = 274) | 95.7% [90.1, 98.2] (n = 208) | 16.3% [10.2, 25.2] (n = 208) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 318 | 221 | 46.2% [37.3, 55.3] (n = 221) | 46.2% [39.2, 53.4] (n = 318) | 99.1% [95.0, 99.8] (n = 221) | 13.6% [8.3, 21.3] (n = 221) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 910 | 617 | 46.0% [40.8, 51.4] (n = 617) | 41.4% [37.5, 45.5] (n = 910) | 98.4% [96.3, 99.3] (n = 617) | 11.9% [8.8, 16.0] (n = 611) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 228 | 176 | 46.0% [36.4, 56.0] (n = 176) | 38.2% [30.1, 46.9] (n = 228) | 98.9% [93.8, 99.8] (n = 176) | 23.6% [16.2, 33.0] (n = 174) |  |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 217 | 45.6% [37.1, 54.4] (n = 217) | 44.8% [37.3, 52.6] (n = 290) | 38.7% [30.2, 48.0] (n = 217) | 14.3% [8.8, 22.3] (n = 217) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 270 | 202 | 45.5% [36.0, 55.4] (n = 202) | 35.2% [28.0, 43.1] (n = 270) | 99.0% [94.6, 99.8] (n = 202) | 15.3% [9.6, 23.6] (n = 202) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 304 | 224 | 45.5% [37.1, 54.3] (n = 224) | 39.8% [33.3, 46.7] (n = 304) | 55.4% [46.7, 63.7] (n = 224) | 15.2% [9.6, 23.1] (n = 224) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 1000 | 724 | 45.3% [40.7, 50.0] (n = 724) | 41.6% [37.9, 45.3] (n = 1000) | 30.5% [25.9, 35.6] (n = 724) | 11.5% [8.7, 15.0] (n = 724) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 306 | 254 | 45.3% [37.1, 53.7] (n = 254) | 47.4% [40.3, 54.6] (n = 306) | 95.3% [90.1, 97.8] (n = 254) | 5.7% [2.8, 11.2] (n = 246) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 292 | 217 | 45.2% [36.8, 53.8] (n = 217) | 44.2% [37.0, 51.6] (n = 292) | 41.9% [33.1, 51.3] (n = 217) | 8.3% [4.5, 14.9] (n = 217) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 264 | 206 | 45.1% [36.4, 54.2] (n = 206) | 41.3% [33.8, 49.2] (n = 264) | 53.4% [44.4, 62.2] (n = 206) | 16.0% [10.4, 23.9] (n = 206) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 314 | 204 | 45.1% [36.4, 54.1] (n = 204) | 41.7% [34.9, 48.9] (n = 314) | 28.4% [20.5, 37.9] (n = 204) | 5.9% [2.7, 12.3] (n = 204) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 992 | 720 | 45.0% [40.2, 49.9] (n = 720) | 38.1% [34.4, 42.0] (n = 992) | 88.9% [85.3, 91.7] (n = 720) | 9.6% [7.0, 12.9] (n = 720) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 324 | 236 | 44.5% [35.9, 53.4] (n = 236) | 45.7% [38.7, 52.9] (n = 324) | 46.6% [38.1, 55.3] (n = 236) | 6.8% [3.6, 12.5] (n = 236) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 316 | 226 | 44.2% [35.4, 53.5] (n = 226) | 44.0% [36.9, 51.3] (n = 316) | 51.3% [42.7, 59.9] (n = 226) | 8.0% [4.4, 14.0] (n = 226) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 956 | 687 | 44.1% [39.2, 49.1] (n = 687) | 41.9% [38.0, 46.0] (n = 956) | 40.6% [35.4, 46.1] (n = 687) | 6.0% [3.9, 9.1] (n = 687) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 260 | 182 | 44.0% [34.3, 54.1] (n = 182) | 41.9% [34.0, 50.2] (n = 260) | 53.8% [43.8, 63.6] (n = 182) | 8.8% [4.7, 15.9] (n = 182) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 300 | 201 | 43.8% [35.1, 52.9] (n = 201) | 41.3% [34.5, 48.5] (n = 300) | 38.3% [28.9, 48.7] (n = 201) | 6.0% [2.8, 12.2] (n = 201) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 312 | 238 | 43.7% [35.4, 52.3] (n = 238) | 47.8% [40.5, 55.1] (n = 312) | 94.1% [88.5, 97.1] (n = 238) | 11.3% [7.0, 17.8] (n = 238) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 296 | 236 | 43.6% [35.1, 52.6] (n = 236) | 41.2% [34.0, 48.8] (n = 296) | 55.1% [46.2, 63.6] (n = 236) | 10.6% [6.3, 17.3] (n = 236) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 368 | 303 | 43.6% [36.2, 51.2] (n = 303) | 51.1% [44.8, 57.4] (n = 368) | 2.6% [1.0, 6.6] (n = 303) | 1.3% [0.4, 4.7] (n = 303) |  |
| undead_banshee | Undead | STRONG | 18 | 280 | 193 | 43.5% [34.0, 53.5] (n = 193) | 36.1% [29.5, 43.2] (n = 280) | 95.9% [89.8, 98.4] (n = 193) | 20.2% [13.5, 29.2] (n = 193) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 284 | 197 | 43.1% [34.1, 52.6] (n = 197) | 42.3% [34.8, 50.1] (n = 284) | 98.0% [92.9, 99.4] (n = 197) | 17.3% [11.1, 25.8] (n = 197) |  |
| undead_ghoul | Undead | MODERATE | 19 | 328 | 243 | 42.8% [35.1, 50.8] (n = 243) | 45.1% [38.6, 51.8] (n = 328) | 97.5% [93.0, 99.2] (n = 243) | 15.2% [10.1, 22.3] (n = 243) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 258 | 184 | 42.4% [33.1, 52.2] (n = 184) | 40.3% [32.7, 48.5] (n = 258) | 93.5% [86.6, 96.9] (n = 184) | 22.3% [14.9, 31.9] (n = 184) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 346 | 256 | 42.2% [34.2, 50.6] (n = 256) | 45.4% [38.8, 52.1] (n = 346) | 54.3% [45.4, 63.0] (n = 256) | 2.0% [0.6, 5.8] (n = 256) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 368 | 252 | 42.1% [34.3, 50.3] (n = 252) | 54.1% [47.6, 60.4] (n = 368) | 44.8% [36.5, 53.5] (n = 252) | 11.5% [7.1, 18.2] (n = 252) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 428 | 283 | 42.0% [33.9, 50.7] (n = 283) | 50.7% [44.2, 57.2] (n = 428) | 36.4% [29.0, 44.4] (n = 283) | 6.0% [3.2, 11.0] (n = 283) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 330 | 224 | 42.0% [33.3, 51.1] (n = 224) | 42.1% [35.1, 49.5] (n = 330) | 93.3% [86.3, 96.9] (n = 224) | 33.2% [25.3, 42.1] (n = 214) |  |
| mech_logic_core | Mech | MODERATE | 20 | 980 | 712 | 41.9% [37.1, 46.8] (n = 712) | 43.9% [39.9, 47.9] (n = 980) | 49.6% [44.4, 54.8] (n = 712) | 6.7% [4.5, 10.0] (n = 712) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 886 | 644 | 41.6% [36.6, 46.8] (n = 644) | 40.7% [36.7, 45.0] (n = 886) | 71.4% [66.2, 76.2] (n = 644) | 5.6% [3.6, 8.6] (n = 644) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 284 | 231 | 41.6% [33.2, 50.4] (n = 231) | 42.6% [35.5, 50.0] (n = 284) | 39.0% [30.7, 48.0] (n = 231) | 2.6% [0.9, 7.3] (n = 231) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 270 | 171 | 41.5% [31.9, 51.9] (n = 171) | 42.6% [35.2, 50.3] (n = 270) | 70.8% [60.7, 79.1] (n = 171) | 18.7% [11.9, 28.1] (n = 171) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 304 | 199 | 41.2% [32.1, 51.0] (n = 199) | 41.1% [34.0, 48.6] (n = 304) | 32.2% [23.7, 42.0] (n = 199) | 2.5% [0.6, 10.2] (n = 199) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 370 | 315 | 40.6% [33.4, 48.3] (n = 315) | 45.4% [38.7, 52.2] (n = 370) | 98.7% [95.5, 99.6] (n = 315) | 7.0% [4.0, 11.9] (n = 315) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 290 | 200 | 40.5% [31.8, 49.8] (n = 200) | 45.5% [38.6, 52.6] (n = 290) | 52.0% [42.4, 61.5] (n = 200) | 7.0% [3.5, 13.6] (n = 200) |  |
| undead_grave_warden | Undead | STRONG | 18 | 216 | 142 | 40.1% [29.5, 51.8] (n = 142) | 32.9% [25.1, 41.7] (n = 216) | 94.4% [86.4, 97.8] (n = 142) | 16.9% [9.9, 27.3] (n = 142) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 308 | 231 | 39.8% [31.5, 48.8] (n = 231) | 41.6% [34.7, 48.8] (n = 308) | 100.0% [98.4, 100.0] (n = 231) | 15.3% [9.9, 22.8] (n = 229) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 268 | 179 | 39.7% [30.2, 50.0] (n = 179) | 49.3% [41.2, 57.4] (n = 268) | 53.1% [43.0, 62.9] (n = 179) | 9.5% [5.1, 17.0] (n = 179) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 236 | 162 | 39.5% [29.3, 50.7] (n = 162) | 34.7% [27.2, 43.1] (n = 236) | 97.5% [91.4, 99.3] (n = 162) | 24.7% [15.8, 36.4] (n = 162) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 322 | 224 | 39.3% [30.9, 48.4] (n = 224) | 44.7% [37.8, 51.8] (n = 322) | 99.1% [95.1, 99.8] (n = 224) | 7.6% [4.0, 13.9] (n = 224) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 360 | 258 | 38.8% [31.1, 47.1] (n = 258) | 40.3% [34.1, 46.7] (n = 360) | 48.1% [39.9, 56.4] (n = 258) | 7.0% [3.7, 12.7] (n = 258) |  |
| mech_power_converter | Mech | MODERATE | 19 | 318 | 225 | 38.7% [30.7, 47.3] (n = 225) | 44.3% [37.8, 51.1] (n = 318) | 61.8% [53.3, 69.6] (n = 225) | 5.8% [2.8, 11.6] (n = 225) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 290 | 189 | 38.6% [29.2, 49.0] (n = 189) | 44.1% [36.8, 51.8] (n = 290) | 32.3% [24.0, 41.8] (n = 189) | 2.1% [0.6, 7.5] (n = 187) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 342 | 268 | 38.1% [30.3, 46.5] (n = 268) | 43.0% [36.4, 49.8] (n = 342) | 33.2% [25.7, 41.6] (n = 268) | 9.0% [5.3, 14.8] (n = 268) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 818 | 636 | 38.1% [33.1, 43.2] (n = 636) | 32.4% [28.4, 36.6] (n = 818) | 98.7% [96.8, 99.5] (n = 636) | 15.6% [12.1, 19.8] (n = 636) | low |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 308 | 205 | 37.6% [29.1, 46.8] (n = 205) | 45.5% [38.5, 52.6] (n = 308) | 58.5% [49.0, 67.5] (n = 205) | 11.2% [6.7, 18.2] (n = 205) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 258 | 163 | 37.4% [28.1, 47.7] (n = 163) | 45.0% [36.9, 53.3] (n = 258) | 100.0% [97.7, 100.0] (n = 163) | 16.6% [10.1, 26.0] (n = 163) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 318 | 212 | 37.3% [28.6, 46.8] (n = 212) | 47.5% [40.5, 54.6] (n = 318) | 65.6% [56.6, 73.5] (n = 212) | 9.4% [5.3, 16.1] (n = 212) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 350 | 248 | 37.1% [29.9, 45.0] (n = 248) | 49.7% [43.1, 56.4] (n = 350) | 40.7% [33.1, 48.8] (n = 248) | 4.0% [1.7, 9.1] (n = 248) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 254 | 169 | 36.1% [27.3, 46.0] (n = 169) | 29.9% [23.2, 37.6] (n = 254) | 98.8% [93.6, 99.8] (n = 169) | 21.9% [14.6, 31.6] (n = 169) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 328 | 231 | 35.9% [28.2, 44.5] (n = 231) | 45.7% [38.9, 52.8] (n = 328) | 55.4% [46.7, 63.8] (n = 231) | 10.8% [6.4, 17.5] (n = 223) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 238 | 171 | 35.7% [26.6, 45.9] (n = 171) | 39.9% [32.4, 47.9] (n = 238) | 97.7% [91.8, 99.4] (n = 171) | 13.8% [8.0, 22.6] (n = 167) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 262 | 187 | 35.3% [26.6, 45.1] (n = 187) | 38.2% [30.7, 46.2] (n = 262) | 34.2% [26.0, 43.6] (n = 187) | 5.3% [2.3, 11.8] (n = 187) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 272 | 182 | 35.2% [26.4, 45.0] (n = 182) | 32.4% [25.4, 40.2] (n = 272) | 98.9% [94.0, 99.8] (n = 182) | 18.1% [11.7, 27.0] (n = 182) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 244 | 168 | 35.1% [25.9, 45.6] (n = 168) | 30.7% [23.8, 38.7] (n = 244) | 100.0% [97.8, 100.0] (n = 168) | 29.2% [20.8, 39.2] (n = 168) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 262 | 192 | 34.9% [26.4, 44.5] (n = 192) | 34.7% [27.8, 42.4] (n = 262) | 99.0% [94.3, 99.8] (n = 192) | 12.6% [7.6, 20.3] (n = 190) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 326 | 221 | 33.9% [26.0, 42.9] (n = 221) | 41.7% [34.8, 49.0] (n = 326) | 48.9% [39.7, 58.1] (n = 221) | 12.7% [7.7, 20.1] (n = 221) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 312 | 230 | 33.9% [26.0, 42.9] (n = 230) | 44.6% [37.4, 52.0] (n = 312) | 100.0% [98.4, 100.0] (n = 230) | 9.4% [5.3, 16.1] (n = 224) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 358 | 245 | 33.9% [26.5, 42.1] (n = 245) | 43.0% [36.4, 49.9] (n = 358) | 35.1% [27.0, 44.1] (n = 245) | 4.5% [2.1, 9.5] (n = 245) | low |
| mech_assimilator | Mech | STRONG | 18 | 262 | 184 | 33.7% [25.2, 43.4] (n = 184) | 36.3% [29.7, 43.4] (n = 262) | 89.1% [81.2, 94.0] (n = 184) | 21.7% [14.6, 31.1] (n = 184) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 342 | 244 | 33.6% [26.0, 42.2] (n = 244) | 41.5% [34.8, 48.6] (n = 342) | 39.3% [31.3, 48.0] (n = 244) | 4.9% [2.3, 10.3] (n = 244) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 252 | 168 | 32.7% [24.0, 42.9] (n = 168) | 29.8% [22.9, 37.7] (n = 252) | 100.0% [97.8, 100.0] (n = 168) | 25.0% [17.0, 35.2] (n = 164) | low |
| undead_revenant | Undead | MODERATE | 19 | 302 | 205 | 32.7% [24.1, 42.6] (n = 205) | 46.7% [39.4, 54.1] (n = 302) | 14.6% [9.1, 22.7] (n = 205) | 6.8% [3.3, 13.4] (n = 205) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 330 | 239 | 32.6% [25.2, 41.1] (n = 239) | 43.0% [36.1, 50.3] (n = 330) | 19.7% [13.7, 27.5] (n = 239) | 2.5% [0.9, 6.5] (n = 239) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 240 | 174 | 32.2% [23.5, 42.3] (n = 174) | 35.8% [28.2, 44.3] (n = 240) | 98.9% [93.8, 99.8] (n = 174) | 19.5% [12.6, 29.0] (n = 174) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 210 | 144 | 31.9% [22.6, 43.1] (n = 144) | 25.7% [18.5, 34.6] (n = 210) | 100.0% [97.4, 100.0] (n = 144) | 15.3% [8.8, 25.3] (n = 144) | low |
| mech_siege_frame | Mech | STRONG | 18 | 776 | 533 | 31.7% [26.5, 37.4] (n = 533) | 31.2% [27.2, 35.5] (n = 776) | 69.4% [63.8, 74.5] (n = 533) | 10.1% [7.1, 14.3] (n = 533) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 320 | 235 | 31.5% [24.2, 39.9] (n = 235) | 51.9% [44.8, 58.8] (n = 320) | 29.4% [21.8, 38.3] (n = 235) | 3.9% [1.6, 8.9] (n = 233) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 254 | 178 | 30.3% [22.0, 40.1] (n = 178) | 28.3% [21.8, 35.9] (n = 254) | 92.1% [84.7, 96.1] (n = 178) | 14.6% [8.8, 23.3] (n = 178) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 246 | 182 | 30.2% [22.1, 39.7] (n = 182) | 32.1% [25.1, 40.1] (n = 246) | 98.9% [94.0, 99.8] (n = 182) | 19.2% [12.6, 28.2] (n = 182) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 270 | 186 | 30.1% [21.5, 40.4] (n = 186) | 38.5% [30.9, 46.7] (n = 270) | 97.8% [92.5, 99.4] (n = 186) | 15.1% [9.0, 24.1] (n = 186) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 282 | 204 | 29.9% [22.1, 39.1] (n = 204) | 44.7% [37.6, 52.0] (n = 282) | 97.1% [91.8, 99.0] (n = 204) | 31.2% [23.2, 40.5] (n = 202) | low |
| mage_alchemist | Mage | STRONG | 18 | 256 | 181 | 29.8% [21.7, 39.5] (n = 181) | 33.6% [26.6, 41.4] (n = 256) | 97.8% [92.4, 99.4] (n = 181) | 13.3% [7.7, 21.9] (n = 181) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 248 | 176 | 29.5% [20.7, 40.2] (n = 176) | 28.2% [21.5, 36.1] (n = 248) | 98.9% [93.8, 99.8] (n = 176) | 13.6% [8.0, 22.3] (n = 176) | low |
| undead_wraith | Undead | MODERATE | 19 | 304 | 212 | 29.2% [21.9, 37.9] (n = 212) | 44.7% [37.6, 52.1] (n = 304) | 46.2% [37.1, 55.6] (n = 212) | 9.0% [5.0, 15.5] (n = 212) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 252 | 176 | 29.0% [20.9, 38.7] (n = 176) | 31.7% [24.7, 39.7] (n = 252) | 100.0% [97.9, 100.0] (n = 176) | 22.0% [14.7, 31.5] (n = 173) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 264 | 175 | 28.6% [20.5, 38.3] (n = 175) | 28.4% [21.7, 36.2] (n = 264) | 100.0% [97.9, 100.0] (n = 175) | 24.0% [16.4, 33.6] (n = 175) | low |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 232 | 149 | 28.2% [19.6, 38.7] (n = 149) | 32.3% [24.7, 41.0] (n = 232) | 97.3% [90.8, 99.3] (n = 149) | 22.1% [14.5, 32.3] (n = 149) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 250 | 179 | 27.9% [19.8, 37.8] (n = 179) | 26.4% [19.7, 34.4] (n = 250) | 98.9% [93.9, 99.8] (n = 179) | 25.7% [17.9, 35.4] (n = 179) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 224 | 154 | 27.9% [19.4, 38.4] (n = 154) | 28.6% [20.8, 37.8] (n = 224) | 100.0% [97.6, 100.0] (n = 154) | 7.1% [2.9, 16.4] (n = 154) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 880 | 615 | 27.6% [23.1, 32.6] (n = 615) | 28.7% [25.1, 32.7] (n = 880) | 100.0% [99.4, 100.0] (n = 615) | 12.5% [9.2, 16.7] (n = 615) | low |
| mage_chronomancer | Mage | STRONG | 17 | 240 | 156 | 27.6% [19.2, 37.9] (n = 156) | 28.7% [21.7, 37.0] (n = 240) | 98.7% [93.1, 99.8] (n = 156) | 11.5% [6.5, 19.7] (n = 156) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 260 | 187 | 27.3% [19.5, 36.7] (n = 187) | 34.2% [27.2, 42.0] (n = 260) | 72.7% [63.0, 80.7] (n = 187) | 11.8% [6.8, 19.6] (n = 187) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 302 | 202 | 26.7% [19.2, 35.9] (n = 202) | 34.8% [28.4, 41.7] (n = 302) | 49.5% [40.4, 58.6] (n = 202) | 4.0% [1.5, 9.8] (n = 202) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 254 | 176 | 26.7% [18.8, 36.5] (n = 176) | 37.0% [29.4, 45.3] (n = 254) | 96.6% [90.4, 98.8] (n = 176) | 14.2% [8.5, 22.8] (n = 176) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 272 | 182 | 25.3% [17.9, 34.4] (n = 182) | 30.9% [24.1, 38.6] (n = 272) | 46.2% [36.4, 56.2] (n = 182) | 7.1% [3.5, 14.0] (n = 182) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 228 | 147 | 25.2% [17.0, 35.6] (n = 147) | 34.2% [26.4, 43.0] (n = 228) | 100.0% [97.5, 100.0] (n = 147) | 10.9% [5.8, 19.6] (n = 147) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 230 | 164 | 25.0% [17.1, 35.0] (n = 164) | 32.2% [25.0, 40.3] (n = 230) | 98.8% [93.5, 99.8] (n = 164) | 16.5% [9.9, 26.1] (n = 164) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 194 | 135 | 23.7% [15.4, 34.6] (n = 135) | 28.4% [21.3, 36.7] (n = 194) | 97.0% [89.8, 99.2] (n = 135) | 13.3% [7.2, 23.5] (n = 135) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 248 | 171 | 22.2% [14.9, 31.8] (n = 171) | 26.2% [19.5, 34.3] (n = 248) | 100.0% [97.8, 100.0] (n = 171) | 18.7% [11.9, 28.2] (n = 171) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 222 | 156 | 19.9% [12.8, 29.5] (n = 156) | 22.5% [16.0, 30.7] (n = 222) | 100.0% [97.6, 100.0] (n = 156) | 11.3% [6.1, 20.0] (n = 150) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 236 | 177 | 18.1% [11.7, 27.0] (n = 177) | 26.3% [19.6, 34.3] (n = 236) | 39.0% [29.9, 48.9] (n = 177) | 8.5% [4.3, 16.1] (n = 177) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 254 | 174 | 13.8% [8.2, 22.4] (n = 174) | 26.8% [20.0, 34.9] (n = 254) | 100.0% [97.8, 100.0] (n = 174) | 5.7% [2.5, 12.7] (n = 174) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1779 | 60.0% [56.8, 63.0] (n = 1779) | 19.7% [17.2, 22.4] (n = 1776) |
| beast-feral-rage | Beast | 154 | 73.4% [63.0, 81.7] (n = 154) | 19.5% [12.4, 29.3] (n = 154) |
| beast-pack-call | Beast | 163 | 70.6% [60.1, 79.2] (n = 163) | 17.2% [10.6, 26.6] (n = 163) |
| beast-savage-bite | Beast | 108 | 58.3% [45.3, 70.3] (n = 108) | 13.0% [6.5, 24.2] (n = 108) |
| celestial-divine-blessing | Celestial | 136 | 71.3% [59.6, 80.7] (n = 136) | 21.3% [13.4, 32.2] (n = 136) |
| celestial-last-light | Celestial | 119 | 69.7% [57.6, 79.6] (n = 119) | 15.1% [8.4, 25.8] (n = 119) |
| celestial-purify | Celestial | 295 | 42.7% [35.3, 50.5] (n = 295) | 10.5% [6.5, 16.5] (n = 295) |
| demon-blood-pact | Demon | 145 | 67.6% [55.9, 77.4] (n = 145) | 24.1% [15.7, 35.2] (n = 145) |
| demon-damnation | Demon | 106 | 42.5% [30.3, 55.6] (n = 106) | 8.5% [3.4, 19.7] (n = 94) |
| demon-hex-of-ruin | Demon | 150 | 72.7% [62.2, 81.1] (n = 150) | 20.0% [12.6, 30.2] (n = 150) |
| dragon-dragonfire | Dragon | 314 | 45.9% [38.1, 53.8] (n = 314) | 13.4% [8.8, 19.8] (n = 314) |
| dragon-dragonscale | Dragon | 150 | 73.3% [62.2, 82.1] (n = 150) | 16.7% [10.0, 26.4] (n = 150) |
| dragon-tyrants-roar | Dragon | 176 | 72.7% [63.0, 80.6] (n = 176) | 19.3% [12.5, 28.6] (n = 176) |
| flame-blade | universal | 3254 | 72.0% [69.9, 74.0] (n = 3254) | 17.2% [15.5, 19.1] (n = 3254) |
| iron-fortress | universal | 2051 | 62.0% [59.0, 64.9] (n = 2051) | 18.3% [16.1, 20.8] (n = 2051) |
| knight-aegis | Knight | 126 | 56.3% [44.4, 67.6] (n = 126) | 7.2% [3.0, 16.1] (n = 125) |
| knight-hold-the-line | Knight | 120 | 71.7% [59.7, 81.2] (n = 120) | 20.7% [12.3, 32.7] (n = 116) |
| knight-rally-banner | Knight | 152 | 75.0% [64.1, 83.4] (n = 152) | 23.7% [15.8, 33.8] (n = 152) |
| lightning-dash | universal | 1475 | 65.2% [61.7, 68.5] (n = 1475) | 23.7% [20.8, 26.8] (n = 1475) |
| mage-arcane-surge | Mage | 156 | 67.9% [57.0, 77.2] (n = 156) | 26.3% [18.0, 36.6] (n = 156) |
| mage-counterspell | Mage | 113 | 56.6% [44.1, 68.4] (n = 113) | 15.3% [8.3, 26.5] (n = 111) |
| mage-transmutation | Mage | 109 | 53.2% [40.7, 65.3] (n = 109) | 16.5% [8.9, 28.6] (n = 109) |
| mech-adaptive-shift | Mech | 265 | 32.1% [24.9, 40.1] (n = 265) | 4.5% [2.2, 9.2] (n = 265) |
| mech-countermeasure | Mech | 143 | 53.1% [41.9, 64.0] (n = 143) | 28.7% [19.6, 39.9] (n = 143) |
| mech-overclock | Mech | 123 | 65.0% [52.4, 75.9] (n = 123) | 9.8% [4.6, 19.6] (n = 123) |
| mirror-curse | universal | 1431 | 47.9% [44.4, 51.5] (n = 1431) | 12.5% [10.3, 15.0] (n = 1429) |
| ninja-assassins-mark | Ninja | 122 | 69.7% [57.5, 79.6] (n = 122) | 18.9% [11.2, 29.9] (n = 122) |
| ninja-shadow-feint | Ninja | 124 | 72.6% [60.2, 82.2] (n = 124) | 29.8% [19.7, 42.5] (n = 124) |
| ninja-smoke-screen | Ninja | 121 | 60.3% [48.1, 71.4] (n = 121) | 14.0% [7.2, 25.5] (n = 121) |
| pirate-broadside | Pirate | 120 | 58.3% [45.6, 70.0] (n = 120) | 12.5% [6.4, 23.0] (n = 120) |
| pirate-plunder | Pirate | 98 | 71.4% [57.8, 82.0] (n = 98) | 20.4% [11.5, 33.6] (n = 98) |
| pirate-victory-rum | Pirate | 118 | 58.5% [46.8, 69.3] (n = 118) | 16.9% [9.6, 28.3] (n = 118) |
| samurai-focused-strike | Samurai | 124 | 61.3% [48.8, 72.4] (n = 124) | 5.6% [2.1, 14.0] (n = 124) |
| samurai-perfect-parry | Samurai | 152 | 57.9% [46.5, 68.5] (n = 152) | 10.5% [5.5, 19.2] (n = 152) |
| samurai-unwavering-blade | Samurai | 140 | 65.0% [53.4, 75.1] (n = 140) | 9.3% [4.6, 17.9] (n = 140) |
| spell-shield | universal | 1705 | 43.7% [40.5, 46.9] (n = 1705) | 3.2% [2.2, 4.6] (n = 1681) |
| spirit-mind-fog | Spirit | 280 | 52.5% [44.6, 60.3] (n = 280) | 35.4% [28.0, 43.5] (n = 280) |
| spirit-phantom-ward | Spirit | 92 | 81.5% [68.4, 90.0] (n = 92) | 23.3% [13.7, 36.8] (n = 90) |
| spirit-spirit-silence | Spirit | 132 | 65.2% [53.1, 75.5] (n = 132) | 7.7% [3.3, 16.8] (n = 130) |
| time-snare | universal | 1416 | 63.5% [60.0, 66.8] (n = 1416) | 20.4% [17.6, 23.4] (n = 1414) |
| undead-deathless | Undead | 129 | 55.0% [43.4, 66.1] (n = 129) | 9.3% [4.5, 18.4] (n = 129) |
| undead-grave-chill | Undead | 132 | 68.2% [56.2, 78.1] (n = 132) | 10.6% [5.2, 20.3] (n = 132) |
| undead-raise-the-fallen | Undead | 123 | 59.3% [47.4, 70.3] (n = 123) | 4.1% [1.4, 11.3] (n = 123) |
| weakening-curse | universal | 1400 | 60.4% [56.8, 63.8] (n = 1400) | 21.2% [18.3, 24.4] (n = 1400) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33317 |
| Duels per set | 3: 1779 (22.2%); 4: 3125 (39.1%); 5: 3096 (38.7%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 33317) |
| Initial marker holder wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 33317) |
| Tie-breaks | FINAL_SPEED: 1628 (4.9%); NONE: 31354 (94.1%); PRIORITY_MARKER: 335 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 6142 | 5368 | 57.0% [55.2, 58.9] (n = 5368) |
| Celestial | 29204 | 9394 | 7603 | 46.5% [45.0, 47.9] (n = 7603) |
| Demon | 16856 | 4986 | 4166 | 49.7% [47.6, 51.8] (n = 4166) |
| Dragon | 28740 | 9094 | 7676 | 51.0% [49.5, 52.5] (n = 7676) |
| Knight | 16120 | 5110 | 4282 | 54.6% [52.4, 56.7] (n = 4282) |
| Mage | 15364 | 4642 | 3813 | 44.2% [42.1, 46.5] (n = 3813) |
| Mech | 26900 | 9104 | 7334 | 44.7% [43.1, 46.4] (n = 7334) |
| Ninja | 16412 | 5846 | 4870 | 49.8% [47.7, 51.9] (n = 4870) |
| Pirate | 15360 | 5126 | 4308 | 48.9% [46.7, 51.1] (n = 4308) |
| Samurai | 16200 | 5828 | 4788 | 50.1% [48.2, 52.0] (n = 4788) |
| Spirit | 26996 | 9682 | 8205 | 53.0% [51.6, 54.4] (n = 8205) |
| Undead | 15388 | 5046 | 4221 | 51.0% [48.9, 53.1] (n = 4221) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 764 | 12.7% [9.7, 16.4] (n = 764) |
| 2+1+1+1 | 2486 | 22.7% [20.6, 25.1] (n = 2486) |
| 2+2+1 | 2154 | 37.7% [35.0, 40.4] (n = 2154) |
| 3+1+1 | 1356 | 44.5% [40.9, 48.2] (n = 1356) |
| 3+2 | 4764 | 58.1% [56.4, 59.9] (n = 4764) |
| 4+1 | 2516 | 56.3% [53.8, 58.8] (n = 2516) |
| 5 | 1960 | 88.6% [86.5, 90.3] (n = 1960) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9082 |
| partnership qualifies | 3206 |
| two factions with two fighters, not partners | 3712 |

| Deck archetype | Set win rate |
|---|---|
| duo | 72.0% [69.9, 74.1] (n = 3208) |
| pair-duo | 55.5% [53.4, 57.6] (n = 3276) |
| quad | 45.2% [42.9, 47.5] (n = 3220) |
| random | 30.8% [28.7, 33.0] (n = 3188) |
| ready | 46.1% [43.9, 48.4] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 66634 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18600 | 27.9% | 18418 | 82 | 100 | 46.4% [45.6, 47.3] (n = 18600) |
| tier II | 25915 | 38.9% | 25843 | 72 | 0 | 54.8% [54.1, 55.5] (n = 25915) |
| tier III | 8007 | 12.0% | 7989 | 18 | 0 | 68.9% [67.7, 70.0] (n = 8007) |
| partnership | 12875 | 19.3% | 12801 | 60 | 14 | 59.6% [58.5, 60.7] (n = 12875) |
| pair same-faction | 14304 | 21.5% | 14276 | 22 | 6 | 49.1% [48.2, 50.1] (n = 14304) |
| pair cross-faction | 9994 | 15.0% | 9916 | 46 | 32 | 50.8% [49.5, 52.0] (n = 9994) |
| chain 1-faction | 11226 | 16.8% | 11216 | 10 | 0 | 80.4% [79.4, 81.4] (n = 11226) |
| chain 2-faction | 293 | 0.4% | 293 | 0 | 0 | 53.6% [45.6, 61.4] (n = 293) |
| chain 3-faction | 32 | 0.0% | 32 | 0 | 0 | 56.3% [33.2, 76.9] (n = 32) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 24298 / 11551 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 325 (2.8%); pair same-faction: 11226 (97.2%) |
| Most selected synergies | celestial-host-ii (3275), spirit-veil-ii (3054), dragon-roost-ii (2865), mech-assembly-ii (2778), spirit-veil-i (2749), beast-wild-pack-ii (2317), celestial-host-i (2254), mech-assembly-i (2170) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 9798 (14.7%); 1: 21897 (32.9%); 2: 25468 (38.2%); 3: 9471 (14.2%) |
| Duel win rate with 0 synergies | 31.4% [30.2, 32.7] (n = 9798) |
| Duel win rate with 1 synergies | 40.5% [39.7, 41.2] (n = 21897) |
| Duel win rate with 2 synergies | 61.5% [60.9, 62.1] (n = 25468) |
| Duel win rate with 3 synergies | 60.3% [59.0, 61.6] (n = 9471) |
| Applied effects on a fighter | mean 3.30, sd 1.50 |
| Own sources with an applied effect | mean 2.45, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 28.6% [28.2, 29.1] (n = 56836) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 59; magic card: 56; own ability: 59; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 545 (1.6%); no counter: 11948 (35.9%); one side's counter bonus applied: 20824 (62.5%) |
| The sole counter bonus wins the duel | 75.8% [75.0, 76.6] (n = 20824) |
| Counter cycle | normal: 33317 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.8% [41.6, 41.9] (n = 66634) |
| Side with magic wins | 68.1% [67.4, 68.9] (n = 27837) |
| Own magic decided the duel | 21.3% [20.7, 22.0] (n = 27781) |
| Suppressed committed magic | armor-shatter: 42; beast-pack-call: 2; beast-savage-bite: 2; celestial-last-light: 2; demon-hex-of-ruin: 2; dragon-tyrants-roar: 8; flame-blade: 18; iron-fortress: 36; knight-rally-banner: 2; lightning-dash: 16; mage-arcane-surge: 4; mirror-curse: 37; ninja-assassins-mark: 2; pirate-victory-rum: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 18; spirit-mind-fog: 4; spirit-spirit-silence: 2; time-snare: 33; undead-deathless: 2; undead-grave-chill: 2; weakening-curse: 39 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2548 | 67.9% [65.2, 70.4] (n = 2548) |
| beast-feral-rage | 88 | 100.0% [95.8, 100.0] (n = 88) |
| beast-pack-call | 76 | 100.0% [95.2, 100.0] (n = 76) |
| beast-savage-bite | 62 | 96.8% [83.8, 99.4] (n = 62) |
| celestial-divine-blessing | 76 | 100.0% [95.2, 100.0] (n = 76) |
| celestial-last-light | 49 | 91.8% [74.6, 97.7] (n = 49) |
| celestial-purify | 74 | 93.2% [81.4, 97.8] (n = 74) |
| demon-blood-pact | 73 | 86.3% [71.7, 94.0] (n = 73) |
| demon-damnation | 48 | 93.8% [79.0, 98.4] (n = 48) |
| demon-hex-of-ruin | 80 | 95.0% [83.5, 98.6] (n = 80) |
| dragon-dragonfire | 115 | 93.0% [83.4, 97.3] (n = 115) |
| dragon-dragonscale | 93 | 93.5% [83.0, 97.7] (n = 93) |
| dragon-tyrants-roar | 100 | 90.0% [76.2, 96.2] (n = 100) |
| flame-blade | 5473 | 72.5% [70.8, 74.1] (n = 5473) |
| iron-fortress | 4686 | 65.2% [63.2, 67.1] (n = 4686) |
| knight-aegis | 68 | 91.2% [77.5, 96.9] (n = 68) |
| knight-hold-the-line | 36 | 88.9% [67.2, 96.9] (n = 36) |
| knight-rally-banner | 88 | 100.0% [95.8, 100.0] (n = 88) |
| lightning-dash | 2515 | 73.3% [70.8, 75.6] (n = 2515) |
| mage-arcane-surge | 75 | 94.7% [83.0, 98.5] (n = 75) |
| mage-counterspell | 78 | 84.6% [70.5, 92.7] (n = 78) |
| mage-transmutation | 61 | 82.0% [66.5, 91.2] (n = 61) |
| mech-adaptive-shift | 86 | 70.9% [55.8, 82.5] (n = 86) |
| mech-countermeasure | 82 | 74.4% [60.1, 84.8] (n = 82) |
| mech-overclock | 84 | 95.2% [84.2, 98.7] (n = 84) |
| mirror-curse | 2537 | 53.5% [50.8, 56.3] (n = 2537) |
| ninja-assassins-mark | 72 | 84.7% [70.6, 92.8] (n = 72) |
| ninja-shadow-feint | 80 | 75.0% [59.8, 85.8] (n = 80) |
| ninja-smoke-screen | 76 | 90.8% [78.2, 96.4] (n = 76) |
| pirate-broadside | 72 | 83.3% [68.6, 92.0] (n = 72) |
| pirate-plunder | 50 | 96.0% [80.4, 99.3] (n = 50) |
| pirate-victory-rum | 58 | 86.2% [70.2, 94.3] (n = 58) |
| samurai-focused-strike | 76 | 89.5% [75.8, 95.8] (n = 76) |
| samurai-perfect-parry | 84 | 95.2% [84.2, 98.7] (n = 84) |
| samurai-unwavering-blade | 74 | 94.6% [82.3, 98.5] (n = 74) |
| spell-shield | 2481 | 49.4% [46.7, 52.2] (n = 2481) |
| spirit-mind-fog | 81 | 97.5% [87.3, 99.6] (n = 81) |
| spirit-phantom-ward | 68 | 91.2% [76.9, 97.0] (n = 68) |
| spirit-spirit-silence | 82 | 87.8% [74.8, 94.6] (n = 82) |
| time-snare | 2463 | 68.3% [65.6, 70.9] (n = 2463) |
| undead-deathless | 82 | 90.2% [77.8, 96.1] (n = 82) |
| undead-grave-chill | 78 | 89.7% [76.3, 96.0] (n = 78) |
| undead-raise-the-fallen | 67 | 97.0% [84.8, 99.5] (n = 67) |
| weakening-curse | 2442 | 68.1% [65.4, 70.6] (n = 2442) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6371 (19.1%); chaotic-battlefield: 6921 (20.8%); heavy-fog: 6707 (20.1%); knights-kingdom: 6641 (19.9%); wind-festival: 6677 (20.0%) |
| Chosen by the previous loser | blood-moon: 4839; chaotic-battlefield: 5309; heavy-fog: 5015; knights-kingdom: 5105; wind-festival: 5049 |
| The chooser wins the duel | 44.4% [43.6, 45.2] (n = 25317) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.37, sd 5.12; max 72 |
| Loser's power | mean 31.68, sd 4.37 |
| Margin | mean 5.68, sd 4.53; max 41 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 47.6% [47.2, 47.9] (n = 46484) |
| strength MODERATE | 52.0% [51.1, 52.9] (n = 16616) |
| strength STRONG | 71.3% [68.8, 73.7] (n = 2604) |
| strength EXCEPTIONAL | 76.8% [72.7, 80.4] (n = 930) |
| stat total 15 | 75.7% [69.0, 81.3] (n = 366) |
| stat total 16 | 77.5% [72.2, 82.0] (n = 564) |
| stat total 17 | 68.0% [61.2, 74.1] (n = 378) |
| stat total 18 | 71.8% [69.1, 74.4] (n = 2226) |
| stat total 19 | 54.1% [52.8, 55.4] (n = 9808) |
| stat total 20 | 48.9% [47.3, 50.5] (n = 6808) |
| stat total 21 | 46.6% [46.2, 47.1] (n = 41248) |
| stat total 22 | 54.9% [53.1, 56.7] (n = 5236) |
| submitted stance ATTACK | 50.8% [50.2, 51.5] (n = 28691) |
| submitted stance DEFENSE | 53.3% [52.4, 54.2] (n = 18189) |
| submitted stance SPEED | 45.7% [44.9, 46.6] (n = 19754) |
| Own ability decisive (all fighters) | 10.2% [9.9, 10.5] (n = 66575) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 54 | 35 | 100.0% [90.1, 100.0] (n = 35) | 83.3% [66.2, 92.7] (n = 54) | 100.0% [90.1, 100.0] (n = 35) | 54.3% [33.0, 74.1] (n = 35) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 46 | 24 | 100.0% [86.2, 100.0] (n = 24) | 91.3% [73.1, 97.6] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 75.0% [46.8, 91.1] (n = 24) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 118 | 95 | 97.9% [89.3, 99.6] (n = 95) | 78.0% [64.7, 87.2] (n = 118) | 100.0% [96.1, 100.0] (n = 95) | 22.1% [12.8, 35.4] (n = 95) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 48 | 93.8% [79.0, 98.4] (n = 48) | 81.8% [65.6, 91.4] (n = 66) | 95.8% [79.8, 99.3] (n = 48) | 43.8% [26.5, 62.7] (n = 48) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 26 | 92.3% [66.7, 98.6] (n = 26) | 55.6% [37.3, 72.4] (n = 54) | 100.0% [87.1, 100.0] (n = 26) | 61.5% [35.5, 82.3] (n = 26) |  |
| demon_soul_taker | Demon | STRONG | 18 | 132 | 88 | 92.0% [80.8, 96.9] (n = 88) | 66.7% [52.9, 78.1] (n = 132) | 100.0% [95.8, 100.0] (n = 88) | 30.7% [18.9, 45.7] (n = 88) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 70 | 45 | 91.1% [74.9, 97.2] (n = 45) | 84.3% [71.0, 92.2] (n = 70) | 100.0% [92.1, 100.0] (n = 45) | 31.1% [16.3, 51.2] (n = 45) |  |
| mage_chronomancer | Mage | STRONG | 17 | 70 | 48 | 89.6% [72.8, 96.5] (n = 48) | 60.0% [43.9, 74.2] (n = 70) | 100.0% [92.6, 100.0] (n = 48) | 41.7% [24.7, 60.9] (n = 48) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 32 | 87.5% [64.0, 96.5] (n = 32) | 78.6% [60.5, 89.8] (n = 56) | 100.0% [89.3, 100.0] (n = 32) | 43.8% [23.1, 66.8] (n = 32) |  |
| mage_storm_caller | Mage | STRONG | 18 | 110 | 77 | 87.0% [70.5, 94.9] (n = 77) | 70.9% [56.8, 81.9] (n = 110) | 100.0% [95.2, 100.0] (n = 77) | 44.2% [29.5, 59.9] (n = 77) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 100 | 69 | 87.0% [72.7, 94.4] (n = 69) | 87.0% [76.2, 93.3] (n = 100) | 100.0% [94.7, 100.0] (n = 69) | 23.2% [12.2, 39.6] (n = 69) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 128 | 90 | 86.7% [74.3, 93.6] (n = 90) | 68.8% [56.1, 79.1] (n = 128) | 82.2% [69.1, 90.5] (n = 90) | 31.1% [20.0, 45.0] (n = 90) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 44 | 86.4% [66.7, 95.3] (n = 44) | 66.7% [48.8, 80.8] (n = 60) | 100.0% [92.0, 100.0] (n = 44) | 27.3% [13.1, 48.2] (n = 44) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 90 | 54 | 85.2% [67.5, 94.1] (n = 54) | 68.9% [53.8, 80.8] (n = 90) | 100.0% [93.4, 100.0] (n = 54) | 59.3% [40.7, 75.5] (n = 54) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 30 | 80.0% [54.8, 93.0] (n = 30) | 82.6% [62.9, 93.0] (n = 46) | 100.0% [88.6, 100.0] (n = 30) | 60.0% [35.7, 80.2] (n = 30) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 76 | 50 | 80.0% [60.9, 91.1] (n = 50) | 72.4% [57.3, 83.6] (n = 76) | 100.0% [92.9, 100.0] (n = 50) | 43.2% [25.4, 62.9] (n = 44) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 44 | 28 | 78.6% [52.4, 92.4] (n = 28) | 81.8% [61.5, 92.7] (n = 44) | 100.0% [87.9, 100.0] (n = 28) | 50.0% [26.8, 73.2] (n = 28) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 18 | 256 | 204 | 78.4% [68.6, 85.8] (n = 204) | 65.6% [57.1, 73.2] (n = 256) | 100.0% [98.2, 100.0] (n = 204) | 23.5% [16.4, 32.5] (n = 204) | high |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 288 | 220 | 78.2% [69.7, 84.8] (n = 220) | 61.8% [53.7, 69.3] (n = 288) | 100.0% [98.3, 100.0] (n = 220) | 19.5% [13.3, 27.8] (n = 220) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 130 | 82 | 78.0% [62.2, 88.5] (n = 82) | 64.6% [51.4, 75.9] (n = 130) | 100.0% [95.5, 100.0] (n = 82) | 19.5% [11.0, 32.2] (n = 82) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 74 | 50 | 78.0% [59.3, 89.6] (n = 50) | 82.4% [67.6, 91.3] (n = 74) | 96.0% [80.5, 99.3] (n = 50) | 54.0% [35.6, 71.4] (n = 50) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 60 | 27 | 77.8% [51.2, 92.1] (n = 27) | 66.7% [49.1, 80.5] (n = 60) | 92.6% [67.7, 98.7] (n = 27) | 59.3% [34.3, 80.2] (n = 27) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 70 | 43 | 76.7% [55.8, 89.6] (n = 43) | 80.0% [64.1, 90.0] (n = 70) | 100.0% [91.8, 100.0] (n = 43) | 39.0% [21.4, 60.1] (n = 41) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 78 | 43 | 76.7% [55.8, 89.6] (n = 43) | 79.5% [64.5, 89.2] (n = 78) | 100.0% [91.8, 100.0] (n = 43) | 30.2% [15.2, 51.1] (n = 43) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 136 | 76 | 76.3% [61.2, 86.8] (n = 76) | 67.6% [55.5, 77.8] (n = 136) | 73.7% [56.8, 85.6] (n = 76) | 9.2% [3.5, 21.9] (n = 76) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 72 | 50 | 76.0% [54.9, 89.2] (n = 50) | 70.8% [55.8, 82.4] (n = 72) | 92.0% [74.9, 97.8] (n = 50) | 32.0% [16.8, 52.3] (n = 50) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 112 | 73 | 75.3% [59.7, 86.3] (n = 73) | 60.7% [48.7, 71.6] (n = 112) | 100.0% [95.0, 100.0] (n = 73) | 21.9% [11.7, 37.3] (n = 73) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 68 | 48 | 75.0% [55.1, 88.0] (n = 48) | 63.2% [46.4, 77.4] (n = 68) | 100.0% [92.6, 100.0] (n = 48) | 16.7% [6.7, 35.9] (n = 48) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 92 | 64 | 75.0% [59.7, 85.9] (n = 64) | 62.0% [48.1, 74.1] (n = 92) | 96.9% [84.8, 99.4] (n = 64) | 25.0% [13.4, 41.9] (n = 64) |  |
| celestial_choir_herald | Celestial | MODERATE | 19 | 262 | 170 | 74.1% [63.7, 82.4] (n = 170) | 53.1% [44.5, 61.4] (n = 262) | 95.3% [88.7, 98.1] (n = 170) | 26.5% [18.1, 36.9] (n = 170) | high |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 46 | 73.9% [53.6, 87.4] (n = 46) | 54.7% [38.1, 70.3] (n = 64) | 100.0% [92.3, 100.0] (n = 46) | 47.8% [29.4, 66.8] (n = 46) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 62 | 44 | 72.7% [53.1, 86.3] (n = 44) | 67.7% [50.3, 81.3] (n = 62) | 100.0% [92.0, 100.0] (n = 44) | 40.9% [23.9, 60.4] (n = 44) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 100 | 72 | 72.2% [57.0, 83.6] (n = 72) | 74.0% [59.6, 84.6] (n = 100) | 61.1% [45.0, 75.1] (n = 72) | 13.9% [6.2, 28.3] (n = 72) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 240 | 160 | 69.4% [57.5, 79.2] (n = 160) | 66.7% [56.9, 75.2] (n = 240) | 51.9% [41.5, 62.1] (n = 160) | 18.1% [11.8, 26.8] (n = 160) | high |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 60 | 41 | 68.3% [47.4, 83.8] (n = 41) | 68.3% [50.5, 82.0] (n = 60) | 90.2% [70.5, 97.3] (n = 41) | 41.5% [23.3, 62.3] (n = 41) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 136 | 82 | 68.3% [53.6, 80.1] (n = 82) | 73.5% [61.5, 82.8] (n = 136) | 100.0% [95.5, 100.0] (n = 82) | 48.8% [33.9, 63.8] (n = 82) |  |
| mech_power_converter | Mech | MODERATE | 19 | 196 | 115 | 67.8% [55.7, 77.9] (n = 115) | 51.5% [41.2, 61.7] (n = 196) | 100.0% [96.8, 100.0] (n = 115) | 25.2% [16.1, 37.3] (n = 115) | high |
| celestial_radiant_archon | Celestial | STRONG | 18 | 108 | 62 | 67.7% [49.6, 81.8] (n = 62) | 53.7% [41.3, 65.7] (n = 108) | 100.0% [94.2, 100.0] (n = 62) | 31.0% [16.8, 50.0] (n = 58) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 126 | 99 | 67.7% [52.7, 79.8] (n = 99) | 61.1% [48.2, 72.6] (n = 126) | 100.0% [96.3, 100.0] (n = 99) | 26.3% [16.6, 38.9] (n = 99) |  |
| mage_alchemist | Mage | STRONG | 18 | 92 | 67 | 67.2% [51.9, 79.5] (n = 67) | 54.3% [38.8, 69.1] (n = 92) | 100.0% [94.6, 100.0] (n = 67) | 14.9% [6.7, 30.2] (n = 67) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 100 | 76 | 67.1% [52.5, 79.0] (n = 76) | 68.0% [54.0, 79.3] (n = 100) | 100.0% [95.2, 100.0] (n = 76) | 18.4% [9.5, 32.7] (n = 76) |  |
| mech_siege_frame | Mech | STRONG | 18 | 272 | 180 | 66.7% [56.5, 75.5] (n = 180) | 55.5% [46.8, 63.9] (n = 272) | 78.3% [68.7, 85.6] (n = 180) | 15.6% [9.0, 25.6] (n = 180) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 258 | 200 | 66.5% [57.2, 74.7] (n = 200) | 48.1% [39.4, 56.8] (n = 258) | 98.0% [93.0, 99.4] (n = 200) | 36.5% [27.5, 46.5] (n = 200) | high |
| beast_cave_bear | Beast | WEAK | 21 | 704 | 686 | 66.2% [60.9, 71.1] (n = 686) | 54.4% [49.3, 59.4] (n = 704) | 99.7% [98.4, 99.9] (n = 686) | 18.1% [14.2, 22.7] (n = 686) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 486 | 317 | 65.3% [57.8, 72.1] (n = 317) | 53.1% [46.6, 59.5] (n = 486) | 56.8% [49.1, 64.2] (n = 317) | 15.8% [11.0, 22.0] (n = 317) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 520 | 410 | 65.1% [59.1, 70.7] (n = 410) | 60.4% [54.2, 66.3] (n = 520) | 99.0% [96.5, 99.7] (n = 410) | 16.5% [12.1, 22.1] (n = 406) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 126 | 63 | 65.1% [47.4, 79.4] (n = 63) | 60.3% [47.0, 72.2] (n = 126) | 88.9% [74.0, 95.7] (n = 63) | 23.8% [12.6, 40.4] (n = 63) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 546 | 415 | 64.6% [58.1, 70.6] (n = 415) | 57.3% [51.2, 63.2] (n = 546) | 66.7% [60.4, 72.5] (n = 415) | 7.5% [4.7, 11.7] (n = 415) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 520 | 335 | 64.5% [56.7, 71.6] (n = 335) | 58.3% [52.3, 64.0] (n = 520) | 98.2% [94.9, 99.4] (n = 335) | 16.6% [11.8, 22.8] (n = 326) | high |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 68 | 44 | 63.6% [42.9, 80.3] (n = 44) | 61.8% [45.0, 76.1] (n = 68) | 100.0% [92.0, 100.0] (n = 44) | 36.4% [19.7, 57.1] (n = 44) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 606 | 574 | 63.6% [57.6, 69.2] (n = 574) | 49.0% [43.0, 55.1] (n = 606) | 96.2% [93.0, 97.9] (n = 574) | 23.2% [19.0, 28.0] (n = 574) | high |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 76 | 38 | 63.2% [39.3, 82.0] (n = 38) | 55.3% [38.4, 71.0] (n = 76) | 100.0% [90.8, 100.0] (n = 38) | 23.7% [10.3, 45.6] (n = 38) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 600 | 62.8% [56.8, 68.5] (n = 600) | 54.3% [48.7, 59.9] (n = 626) | 70.3% [64.5, 75.6] (n = 600) | 13.2% [9.8, 17.5] (n = 600) | high |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 604 | 464 | 62.7% [56.1, 68.9] (n = 464) | 60.8% [55.2, 66.1] (n = 604) | 99.6% [97.6, 99.9] (n = 464) | 12.1% [8.6, 16.6] (n = 464) | high |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 580 | 431 | 62.6% [56.0, 68.9] (n = 431) | 56.4% [50.2, 62.3] (n = 580) | 91.4% [86.8, 94.5] (n = 431) | 13.0% [9.2, 18.1] (n = 431) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 234 | 215 | 62.3% [52.5, 71.3] (n = 215) | 56.8% [46.6, 66.6] (n = 234) | 100.0% [98.2, 100.0] (n = 215) | 10.7% [6.1, 18.2] (n = 215) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 578 | 412 | 62.1% [55.3, 68.5] (n = 412) | 52.2% [46.4, 58.0] (n = 578) | 41.7% [35.2, 48.6] (n = 412) | 9.0% [5.9, 13.5] (n = 412) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 702 | 678 | 61.9% [56.4, 67.2] (n = 678) | 50.1% [44.8, 55.5] (n = 702) | 38.5% [32.8, 44.5] (n = 678) | 8.4% [5.8, 12.0] (n = 678) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 214 | 126 | 61.9% [49.7, 72.8] (n = 126) | 56.5% [46.2, 66.3] (n = 214) | 47.6% [35.9, 59.6] (n = 126) | 12.7% [6.2, 24.1] (n = 126) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 924 | 694 | 61.5% [56.4, 66.4] (n = 694) | 54.8% [50.2, 59.2] (n = 924) | 52.3% [47.2, 57.3] (n = 694) | 20.0% [16.2, 24.5] (n = 694) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 236 | 178 | 61.2% [50.9, 70.7] (n = 178) | 58.1% [48.1, 67.4] (n = 236) | 65.2% [54.6, 74.4] (n = 178) | 11.8% [6.7, 19.9] (n = 178) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 62 | 36 | 61.1% [38.6, 79.7] (n = 36) | 58.1% [40.8, 73.6] (n = 62) | 100.0% [90.4, 100.0] (n = 36) | 16.7% [5.8, 39.2] (n = 36) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 246 | 146 | 61.0% [50.8, 70.3] (n = 146) | 59.8% [50.9, 68.0] (n = 246) | 100.0% [97.4, 100.0] (n = 146) | 24.7% [16.9, 34.5] (n = 146) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1910 | 1720 | 60.6% [57.4, 63.8] (n = 1720) | 48.6% [45.5, 51.8] (n = 1910) | 43.0% [39.4, 46.7] (n = 1720) | 24.8% [21.8, 28.0] (n = 1712) | high |
| samurai_stance_master | Samurai | MODERATE | 19 | 256 | 152 | 60.5% [49.1, 70.9] (n = 152) | 53.1% [44.4, 61.7] (n = 256) | 100.0% [97.5, 100.0] (n = 152) | 14.5% [8.0, 24.7] (n = 152) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 284 | 200 | 60.0% [49.7, 69.5] (n = 200) | 62.0% [52.6, 70.5] (n = 284) | 65.5% [55.1, 74.6] (n = 200) | 12.0% [6.8, 20.4] (n = 200) |  |
| mech_assimilator | Mech | STRONG | 18 | 92 | 60 | 60.0% [43.0, 74.9] (n = 60) | 46.7% [32.7, 61.3] (n = 92) | 90.0% [74.3, 96.6] (n = 60) | 26.7% [14.7, 43.4] (n = 60) |  |
| beast_wild_boar | Beast | WEAK | 21 | 700 | 675 | 59.7% [54.2, 65.0] (n = 675) | 57.4% [52.2, 62.5] (n = 700) | 19.4% [14.9, 24.9] (n = 675) | 6.2% [4.0, 9.6] (n = 675) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 48 | 37 | 59.5% [37.6, 78.1] (n = 37) | 66.7% [45.9, 82.5] (n = 48) | 100.0% [90.6, 100.0] (n = 37) | 13.5% [4.6, 33.8] (n = 37) |  |
| undead_grave_warden | Undead | STRONG | 18 | 98 | 64 | 59.4% [41.5, 75.1] (n = 64) | 58.2% [44.6, 70.6] (n = 98) | 93.8% [80.3, 98.2] (n = 64) | 12.5% [5.0, 27.8] (n = 64) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 242 | 142 | 59.2% [47.6, 69.8] (n = 142) | 55.4% [46.0, 64.4] (n = 242) | 59.2% [46.1, 71.1] (n = 142) | 9.9% [4.8, 19.0] (n = 142) |  |
| undead_ghoul | Undead | MODERATE | 19 | 254 | 188 | 59.0% [49.2, 68.2] (n = 188) | 49.2% [40.5, 58.0] (n = 254) | 100.0% [98.0, 100.0] (n = 188) | 23.4% [15.7, 33.4] (n = 188) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 24 | 58.3% [31.9, 80.7] (n = 24) | 69.6% [49.1, 84.4] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 25.0% [8.9, 53.2] (n = 24) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 714 | 641 | 58.2% [52.3, 63.8] (n = 641) | 53.5% [47.9, 59.0] (n = 714) | 29.2% [24.0, 34.9] (n = 641) | 7.3% [4.8, 11.1] (n = 641) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 262 | 191 | 58.1% [48.3, 67.3] (n = 191) | 59.5% [51.4, 67.2] (n = 262) | 48.2% [38.3, 58.2] (n = 191) | 9.4% [4.7, 17.8] (n = 191) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 690 | 653 | 58.0% [52.2, 63.6] (n = 653) | 49.1% [43.9, 54.4] (n = 690) | 99.4% [96.6, 99.9] (n = 653) | 15.2% [11.6, 19.6] (n = 653) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1046 | 1010 | 57.9% [53.4, 62.3] (n = 1010) | 52.5% [48.1, 56.9] (n = 1046) | 0.0% [0.0, 0.4] (n = 1010) | 0.0% [0.0, 0.4] (n = 1010) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 704 | 621 | 56.8% [51.1, 62.4] (n = 621) | 54.8% [49.4, 60.1] (n = 704) | 99.7% [98.2, 99.9] (n = 621) | 12.9% [9.6, 17.0] (n = 621) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 220 | 131 | 56.5% [45.2, 67.1] (n = 131) | 50.9% [41.3, 60.5] (n = 220) | 35.9% [25.1, 48.3] (n = 131) | 9.2% [4.4, 17.9] (n = 131) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 646 | 593 | 56.0% [49.8, 62.0] (n = 593) | 49.2% [43.3, 55.2] (n = 646) | 96.0% [93.1, 97.7] (n = 593) | 14.7% [11.2, 19.0] (n = 593) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 270 | 178 | 55.6% [45.0, 65.8] (n = 178) | 52.2% [43.6, 60.8] (n = 270) | 97.8% [92.2, 99.4] (n = 178) | 19.1% [12.3, 28.5] (n = 178) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 52 | 36 | 55.6% [33.7, 75.4] (n = 36) | 53.8% [36.1, 70.7] (n = 52) | 100.0% [90.4, 100.0] (n = 36) | 8.3% [2.2, 26.9] (n = 36) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 234 | 128 | 55.5% [43.4, 67.0] (n = 128) | 51.7% [42.8, 60.5] (n = 234) | 100.0% [97.1, 100.0] (n = 128) | 10.2% [5.1, 19.3] (n = 128) |  |
| mage_star_sage | Mage | MODERATE | 20 | 402 | 313 | 55.3% [47.4, 62.9] (n = 313) | 51.7% [44.5, 58.9] (n = 402) | 61.3% [54.0, 68.2] (n = 313) | 20.1% [14.6, 27.1] (n = 313) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 868 | 816 | 55.3% [50.5, 60.0] (n = 816) | 52.3% [47.5, 57.1] (n = 868) | 26.7% [22.3, 31.7] (n = 816) | 3.7% [2.3, 5.9] (n = 816) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 176 | 163 | 55.2% [44.7, 65.2] (n = 163) | 65.9% [55.2, 75.2] (n = 176) | 56.4% [45.1, 67.1] (n = 163) | 14.7% [8.7, 23.8] (n = 163) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 136 | 98 | 55.1% [41.2, 68.2] (n = 98) | 59.6% [47.8, 70.3] (n = 136) | 20.4% [11.4, 33.7] (n = 98) | 2.0% [0.4, 10.7] (n = 98) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 954 | 920 | 55.0% [50.3, 59.6] (n = 920) | 45.7% [41.3, 50.2] (n = 954) | 32.0% [27.3, 37.0] (n = 920) | 2.7% [1.6, 4.5] (n = 920) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 276 | 193 | 54.9% [45.3, 64.2] (n = 193) | 54.0% [45.6, 62.2] (n = 276) | 84.5% [76.2, 90.2] (n = 193) | 17.1% [11.4, 24.8] (n = 193) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 878 | 838 | 54.7% [49.7, 59.5] (n = 838) | 51.4% [46.6, 56.2] (n = 878) | 0.0% [0.0, 0.5] (n = 838) | 0.0% [0.0, 0.5] (n = 838) |  |
| mech_steam_golem | Mech | WEAK | 21 | 666 | 652 | 54.3% [49.1, 59.4] (n = 652) | 51.4% [45.8, 56.8] (n = 666) | 7.4% [4.9, 10.8] (n = 652) | 0.6% [0.2, 2.2] (n = 652) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 840 | 802 | 54.2% [49.4, 59.0] (n = 802) | 44.2% [39.4, 49.0] (n = 840) | 3.2% [1.9, 5.6] (n = 802) | 0.5% [0.1, 1.8] (n = 802) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 252 | 174 | 54.0% [43.1, 64.6] (n = 174) | 45.6% [37.4, 54.1] (n = 252) | 94.3% [87.6, 97.4] (n = 174) | 37.8% [28.2, 48.5] (n = 164) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 260 | 169 | 53.8% [42.9, 64.5] (n = 169) | 50.8% [41.5, 60.0] (n = 260) | 18.9% [12.0, 28.5] (n = 169) | 3.6% [1.2, 9.9] (n = 169) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 238 | 182 | 53.8% [44.7, 62.7] (n = 182) | 59.7% [50.8, 68.0] (n = 238) | 100.0% [97.9, 100.0] (n = 182) | 11.5% [6.5, 19.6] (n = 182) |  |
| undead_grave_digger | Undead | WEAK | 21 | 618 | 561 | 53.7% [47.2, 59.9] (n = 561) | 52.4% [46.9, 57.9] (n = 618) | 37.6% [31.6, 44.0] (n = 561) | 12.7% [9.4, 16.9] (n = 561) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 424 | 323 | 53.6% [46.0, 61.0] (n = 323) | 55.0% [47.9, 61.8] (n = 424) | 67.8% [60.3, 74.5] (n = 323) | 19.8% [14.3, 26.8] (n = 323) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1894 | 1788 | 53.5% [50.2, 56.8] (n = 1788) | 45.6% [42.5, 48.7] (n = 1894) | 33.9% [30.4, 37.6] (n = 1788) | 7.0% [5.6, 8.9] (n = 1788) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 112 | 58 | 53.4% [36.2, 69.9] (n = 58) | 48.2% [35.7, 60.9] (n = 112) | 48.3% [31.4, 65.5] (n = 58) | 13.8% [5.4, 30.8] (n = 58) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 236 | 146 | 53.4% [42.4, 64.1] (n = 146) | 50.0% [41.0, 59.0] (n = 236) | 34.2% [24.9, 45.1] (n = 146) | 9.6% [4.7, 18.5] (n = 146) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 666 | 617 | 53.3% [47.5, 59.1] (n = 617) | 56.3% [50.9, 61.6] (n = 666) | 12.2% [8.6, 16.9] (n = 617) | 3.7% [2.1, 6.6] (n = 617) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1900 | 1819 | 53.3% [49.9, 56.6] (n = 1819) | 47.4% [44.3, 50.6] (n = 1900) | 1.5% [0.9, 2.6] (n = 1819) | 0.3% [0.1, 1.0] (n = 1819) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 136 | 94 | 53.2% [38.7, 67.2] (n = 94) | 45.6% [34.3, 57.3] (n = 136) | 41.5% [27.9, 56.5] (n = 94) | 8.5% [3.4, 19.8] (n = 94) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 210 | 126 | 52.4% [40.9, 63.6] (n = 126) | 46.7% [37.6, 56.0] (n = 210) | 53.2% [41.3, 64.7] (n = 126) | 13.5% [7.5, 23.2] (n = 126) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 240 | 175 | 52.0% [41.3, 62.5] (n = 175) | 52.1% [43.5, 60.6] (n = 240) | 68.6% [56.5, 78.6] (n = 175) | 8.6% [4.4, 15.9] (n = 175) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 244 | 152 | 52.0% [42.3, 61.5] (n = 152) | 41.8% [33.6, 50.4] (n = 244) | 31.6% [22.9, 41.7] (n = 152) | 6.7% [2.9, 14.6] (n = 150) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 870 | 850 | 51.9% [47.1, 56.7] (n = 850) | 42.6% [38.2, 47.3] (n = 870) | 28.0% [23.5, 32.9] (n = 850) | 2.1% [1.1, 4.2] (n = 850) |  |
| undead_revenant | Undead | MODERATE | 19 | 246 | 157 | 51.6% [40.9, 62.2] (n = 157) | 50.0% [40.8, 59.2] (n = 246) | 29.9% [19.9, 42.4] (n = 157) | 14.6% [8.4, 24.4] (n = 157) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 278 | 174 | 51.1% [40.6, 61.6] (n = 174) | 53.2% [45.0, 61.3] (n = 278) | 54.0% [43.5, 64.2] (n = 174) | 14.4% [8.8, 22.6] (n = 174) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 368 | 267 | 50.6% [41.4, 59.7] (n = 267) | 45.1% [38.1, 52.3] (n = 368) | 64.4% [55.0, 72.8] (n = 267) | 5.2% [2.6, 10.2] (n = 267) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 88 | 46 | 50.0% [31.4, 68.6] (n = 46) | 61.4% [45.4, 75.2] (n = 88) | 100.0% [92.3, 100.0] (n = 46) | 30.4% [16.2, 49.8] (n = 46) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 342 | 278 | 49.3% [41.1, 57.5] (n = 278) | 45.0% [38.0, 52.3] (n = 342) | 47.5% [37.8, 57.3] (n = 278) | 9.7% [5.5, 16.6] (n = 278) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 232 | 147 | 49.0% [38.0, 60.1] (n = 147) | 40.9% [32.0, 50.5] (n = 232) | 38.1% [27.4, 50.1] (n = 147) | 11.6% [6.3, 20.4] (n = 147) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 726 | 655 | 48.9% [43.5, 54.2] (n = 655) | 53.6% [48.2, 58.8] (n = 726) | 49.8% [44.3, 55.2] (n = 655) | 10.4% [7.5, 14.3] (n = 655) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 172 | 48.8% [38.4, 59.3] (n = 172) | 47.4% [38.3, 56.6] (n = 228) | 98.8% [93.8, 99.8] (n = 172) | 22.7% [15.2, 32.4] (n = 172) |  |
| undead_banshee | Undead | STRONG | 18 | 134 | 82 | 48.8% [34.5, 63.2] (n = 82) | 53.0% [40.5, 65.1] (n = 134) | 97.6% [87.4, 99.6] (n = 82) | 23.2% [13.9, 36.1] (n = 82) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 448 | 300 | 48.7% [40.7, 56.7] (n = 300) | 50.2% [43.2, 57.2] (n = 448) | 30.7% [23.9, 38.4] (n = 300) | 5.3% [2.8, 9.9] (n = 300) |  |
| knight_iron_charger | Knight | WEAK | 21 | 638 | 590 | 48.6% [42.9, 54.4] (n = 590) | 54.9% [49.6, 60.0] (n = 638) | 5.1% [3.0, 8.4] (n = 590) | 1.4% [0.5, 3.4] (n = 590) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 240 | 149 | 48.3% [36.9, 60.0] (n = 149) | 47.5% [38.5, 56.6] (n = 240) | 84.6% [75.4, 90.7] (n = 149) | 19.5% [12.8, 28.5] (n = 149) |  |
| undead_wraith | Undead | MODERATE | 19 | 258 | 174 | 48.3% [38.7, 58.0] (n = 174) | 42.6% [34.2, 51.6] (n = 258) | 50.6% [40.3, 60.8] (n = 174) | 9.2% [4.9, 16.7] (n = 174) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 642 | 611 | 48.1% [42.0, 54.3] (n = 611) | 47.5% [41.9, 53.1] (n = 642) | 34.0% [28.3, 40.3] (n = 611) | 5.2% [3.2, 8.3] (n = 611) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 462 | 310 | 48.1% [40.5, 55.7] (n = 310) | 51.3% [45.0, 57.5] (n = 462) | 36.8% [29.5, 44.7] (n = 310) | 5.2% [2.7, 9.8] (n = 310) |  |
| demon_night_terror | Demon | MODERATE | 19 | 256 | 163 | 47.9% [37.7, 58.2] (n = 163) | 44.9% [36.3, 53.8] (n = 256) | 38.0% [28.6, 48.4] (n = 163) | 14.1% [8.3, 23.0] (n = 163) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 668 | 516 | 47.7% [42.1, 53.3] (n = 516) | 47.3% [41.6, 53.1] (n = 668) | 47.3% [40.7, 53.9] (n = 516) | 7.0% [4.6, 10.5] (n = 516) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 256 | 222 | 47.3% [38.4, 56.4] (n = 222) | 52.0% [43.3, 60.5] (n = 256) | 26.6% [19.2, 35.5] (n = 222) | 8.1% [4.4, 14.5] (n = 222) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 688 | 616 | 47.2% [41.7, 52.8] (n = 616) | 46.9% [41.2, 52.8] (n = 688) | 100.0% [99.4, 100.0] (n = 616) | 7.5% [5.1, 10.7] (n = 616) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 278 | 195 | 47.2% [37.7, 56.9] (n = 195) | 44.2% [36.6, 52.2] (n = 278) | 47.7% [38.5, 57.1] (n = 195) | 7.2% [3.5, 14.1] (n = 195) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 250 | 164 | 47.0% [36.4, 57.8] (n = 164) | 53.6% [44.6, 62.4] (n = 250) | 98.2% [93.2, 99.5] (n = 164) | 7.9% [3.8, 15.6] (n = 164) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 420 | 333 | 46.8% [39.1, 54.7] (n = 333) | 50.7% [43.9, 57.5] (n = 420) | 55.9% [47.6, 63.8] (n = 333) | 8.1% [4.9, 13.0] (n = 333) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 614 | 568 | 46.7% [40.7, 52.7] (n = 568) | 46.7% [41.1, 52.5] (n = 614) | 25.0% [20.2, 30.4] (n = 568) | 4.3% [2.5, 7.2] (n = 562) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 244 | 161 | 46.6% [36.8, 56.6] (n = 161) | 51.6% [42.5, 60.7] (n = 244) | 90.1% [82.2, 94.7] (n = 161) | 9.3% [4.6, 18.0] (n = 161) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 726 | 666 | 46.4% [41.2, 51.7] (n = 666) | 50.0% [44.7, 55.3] (n = 726) | 43.8% [38.2, 49.6] (n = 666) | 10.5% [7.6, 14.4] (n = 666) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 68 | 48 | 45.8% [27.4, 65.5] (n = 48) | 58.8% [41.7, 74.0] (n = 68) | 100.0% [92.6, 100.0] (n = 48) | 12.5% [4.3, 31.1] (n = 48) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 272 | 173 | 45.7% [35.3, 56.4] (n = 173) | 51.8% [43.2, 60.4] (n = 272) | 90.2% [82.4, 94.7] (n = 173) | 16.2% [9.7, 25.7] (n = 173) |  |
| undead_bone_archer | Undead | WEAK | 21 | 552 | 497 | 45.3% [39.5, 51.2] (n = 497) | 50.5% [44.8, 56.3] (n = 552) | 50.7% [44.1, 57.2] (n = 497) | 11.7% [8.4, 16.0] (n = 497) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1988 | 1819 | 45.2% [42.1, 48.3] (n = 1819) | 47.0% [44.1, 50.0] (n = 1988) | 27.4% [24.6, 30.4] (n = 1819) | 6.8% [5.4, 8.6] (n = 1819) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 646 | 566 | 45.1% [39.3, 51.0] (n = 566) | 47.7% [41.9, 53.5] (n = 646) | 98.9% [96.9, 99.6] (n = 566) | 15.0% [11.5, 19.4] (n = 566) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 444 | 351 | 45.0% [37.6, 52.6] (n = 351) | 56.5% [50.1, 62.8] (n = 444) | 56.4% [48.6, 63.9] (n = 351) | 10.3% [6.6, 15.6] (n = 351) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 258 | 199 | 44.7% [35.3, 54.5] (n = 199) | 58.5% [49.6, 66.9] (n = 258) | 100.0% [98.1, 100.0] (n = 199) | 15.6% [10.0, 23.4] (n = 199) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 736 | 660 | 44.7% [39.0, 50.5] (n = 660) | 50.7% [45.6, 55.8] (n = 736) | 89.4% [85.7, 92.2] (n = 660) | 16.1% [12.4, 20.5] (n = 660) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 376 | 276 | 44.6% [36.8, 52.6] (n = 276) | 43.4% [36.3, 50.6] (n = 376) | 88.4% [81.3, 93.0] (n = 276) | 11.6% [7.4, 17.8] (n = 276) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 712 | 653 | 44.4% [39.3, 49.6] (n = 653) | 44.2% [39.2, 49.4] (n = 712) | 45.8% [41.2, 50.4] (n = 653) | 6.9% [4.6, 10.2] (n = 653) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 648 | 536 | 44.4% [38.6, 50.3] (n = 536) | 50.2% [44.7, 55.6] (n = 648) | 45.3% [39.2, 51.6] (n = 536) | 9.1% [6.4, 13.0] (n = 536) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 684 | 622 | 44.4% [39.0, 49.9] (n = 622) | 47.5% [42.2, 52.8] (n = 684) | 39.5% [34.0, 45.4] (n = 622) | 5.8% [3.7, 8.8] (n = 622) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 1842 | 1366 | 44.4% [40.8, 48.0] (n = 1366) | 45.7% [42.4, 48.9] (n = 1842) | 26.0% [22.7, 29.6] (n = 1366) | 5.0% [3.6, 6.8] (n = 1366) |  |
| mech_signal_relay | Mech | WEAK | 21 | 722 | 540 | 43.9% [38.0, 50.0] (n = 540) | 46.3% [40.8, 51.8] (n = 722) | 50.2% [43.7, 56.6] (n = 540) | 12.6% [9.3, 16.8] (n = 540) |  |
| mech_logic_core | Mech | MODERATE | 20 | 886 | 595 | 43.7% [38.1, 49.5] (n = 595) | 43.0% [38.5, 47.6] (n = 886) | 49.9% [44.0, 55.8] (n = 595) | 6.4% [4.1, 9.9] (n = 595) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1868 | 1683 | 43.6% [40.3, 46.8] (n = 1683) | 47.2% [44.1, 50.2] (n = 1868) | 79.4% [76.4, 82.2] (n = 1683) | 18.1% [15.6, 20.9] (n = 1683) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1912 | 1683 | 43.4% [40.1, 46.7] (n = 1683) | 48.2% [45.2, 51.3] (n = 1912) | 27.0% [23.9, 30.3] (n = 1683) | 9.4% [7.7, 11.6] (n = 1683) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 682 | 612 | 43.3% [37.6, 49.2] (n = 612) | 47.2% [41.5, 53.0] (n = 682) | 21.6% [17.0, 26.9] (n = 612) | 3.9% [2.3, 6.7] (n = 612) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 108 | 74 | 43.2% [29.4, 58.3] (n = 74) | 56.5% [43.3, 68.8] (n = 108) | 100.0% [95.1, 100.0] (n = 74) | 8.1% [2.8, 21.4] (n = 74) |  |
| beast_silverback | Beast | MODERATE | 20 | 462 | 393 | 43.0% [36.5, 49.7] (n = 393) | 50.9% [44.3, 57.4] (n = 462) | 35.1% [28.4, 42.4] (n = 393) | 9.4% [6.2, 14.1] (n = 393) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 790 | 725 | 42.3% [37.3, 47.5] (n = 725) | 52.0% [46.9, 57.1] (n = 790) | 35.7% [31.0, 40.8] (n = 725) | 9.0% [6.5, 12.2] (n = 725) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 414 | 279 | 42.3% [34.3, 50.7] (n = 279) | 44.7% [37.2, 52.4] (n = 414) | 0.0% [0.0, 1.4] (n = 279) | 0.0% [0.0, 1.4] (n = 279) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 584 | 530 | 42.1% [36.4, 47.9] (n = 530) | 49.3% [43.4, 55.2] (n = 584) | 25.3% [20.2, 31.2] (n = 530) | 4.2% [2.3, 7.2] (n = 530) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 270 | 195 | 41.5% [32.7, 51.0] (n = 195) | 47.0% [38.8, 55.5] (n = 270) | 21.5% [14.3, 31.1] (n = 195) | 0.0% [0.0, 1.9] (n = 195) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 262 | 167 | 41.3% [31.9, 51.4] (n = 167) | 44.3% [36.1, 52.8] (n = 262) | 74.9% [63.7, 83.5] (n = 167) | 10.8% [5.9, 18.9] (n = 167) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 726 | 619 | 40.2% [35.1, 45.5] (n = 619) | 47.7% [42.7, 52.7] (n = 726) | 38.4% [33.2, 44.0] (n = 619) | 4.7% [2.9, 7.6] (n = 619) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1916 | 1667 | 40.2% [36.9, 43.5] (n = 1667) | 42.4% [39.5, 45.4] (n = 1916) | 40.0% [36.5, 43.5] (n = 1667) | 8.5% [6.9, 10.5] (n = 1667) | low |
| knight_grail_seeker | Knight | WEAK | 21 | 706 | 642 | 40.0% [35.0, 45.3] (n = 642) | 51.7% [46.6, 56.7] (n = 706) | 37.9% [32.3, 43.7] (n = 642) | 8.7% [6.1, 12.2] (n = 642) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 426 | 347 | 39.8% [32.8, 47.2] (n = 347) | 50.0% [43.0, 57.0] (n = 426) | 4.0% [1.8, 8.8] (n = 347) | 2.3% [0.9, 5.7] (n = 347) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 710 | 642 | 39.4% [34.2, 44.8] (n = 642) | 50.7% [45.3, 56.1] (n = 710) | 40.2% [34.6, 46.0] (n = 642) | 15.1% [11.6, 19.5] (n = 642) | low |
| mech_sentry_turret | Mech | MODERATE | 20 | 932 | 671 | 39.3% [34.3, 44.6] (n = 671) | 39.2% [35.0, 43.5] (n = 932) | 22.8% [18.5, 27.8] (n = 671) | 5.8% [3.8, 8.9] (n = 671) | low |
| spirit_whispering_shade | Spirit | WEAK | 21 | 660 | 603 | 39.1% [33.7, 44.8] (n = 603) | 49.1% [43.9, 54.3] (n = 660) | 15.4% [12.0, 19.6] (n = 603) | 4.6% [2.8, 7.5] (n = 603) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 272 | 188 | 38.8% [29.6, 49.0] (n = 188) | 47.4% [38.9, 56.1] (n = 272) | 97.9% [92.6, 99.4] (n = 188) | 7.4% [3.7, 14.5] (n = 188) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 704 | 660 | 38.6% [33.6, 43.9] (n = 660) | 48.0% [43.0, 53.1] (n = 704) | 29.4% [24.3, 35.0] (n = 660) | 5.5% [3.6, 8.2] (n = 660) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 294 | 215 | 38.6% [29.7, 48.3] (n = 215) | 47.6% [39.4, 56.0] (n = 294) | 99.1% [95.0, 99.8] (n = 215) | 11.2% [6.6, 18.2] (n = 215) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 620 | 573 | 38.6% [33.2, 44.2] (n = 573) | 39.2% [33.6, 45.1] (n = 620) | 39.1% [34.0, 44.4] (n = 573) | 7.9% [5.2, 11.7] (n = 573) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 202 | 146 | 38.4% [28.1, 49.8] (n = 146) | 45.5% [35.4, 56.0] (n = 202) | 39.0% [28.5, 50.7] (n = 146) | 2.1% [0.5, 7.6] (n = 146) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 210 | 165 | 38.2% [28.7, 48.7] (n = 165) | 39.0% [29.6, 49.4] (n = 210) | 37.0% [28.5, 46.3] (n = 165) | 4.2% [1.6, 10.7] (n = 165) |  |
| beast_den_mother | Beast | MODERATE | 20 | 434 | 351 | 37.3% [30.9, 44.3] (n = 351) | 45.4% [38.9, 52.0] (n = 434) | 54.7% [46.4, 62.8] (n = 351) | 4.3% [2.2, 8.1] (n = 351) | low |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 728 | 651 | 36.6% [31.6, 41.8] (n = 651) | 47.3% [42.2, 52.3] (n = 728) | 15.8% [11.7, 21.1] (n = 651) | 3.5% [1.7, 7.1] (n = 651) | low |
| mech_gear_scout | Mech | WEAK | 21 | 1790 | 1562 | 36.4% [33.1, 39.9] (n = 1562) | 41.6% [38.5, 44.7] (n = 1790) | 99.5% [98.7, 99.8] (n = 1562) | 14.8% [12.6, 17.3] (n = 1562) | low |
| mage_battle_mage | Mage | WEAK | 21 | 610 | 532 | 35.3% [29.9, 41.2] (n = 532) | 40.8% [35.5, 46.3] (n = 610) | 21.8% [17.0, 27.6] (n = 532) | 3.0% [1.5, 5.8] (n = 532) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 702 | 632 | 35.0% [30.1, 40.1] (n = 632) | 48.6% [43.1, 54.0] (n = 702) | 16.9% [12.9, 21.9] (n = 632) | 3.5% [2.0, 6.0] (n = 632) | low |
| undead_restless_shade | Undead | WEAK | 21 | 626 | 566 | 33.9% [28.6, 39.6] (n = 566) | 44.6% [38.8, 50.5] (n = 626) | 79.5% [73.5, 84.4] (n = 566) | 9.2% [6.4, 13.0] (n = 566) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1866 | 1693 | 33.2% [30.0, 36.6] (n = 1693) | 46.2% [43.1, 49.3] (n = 1866) | 51.6% [48.2, 55.0] (n = 1693) | 7.9% [6.2, 9.9] (n = 1693) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 284 | 177 | 32.2% [23.1, 42.9] (n = 177) | 39.1% [31.0, 47.8] (n = 284) | 30.5% [22.6, 39.8] (n = 177) | 3.4% [1.2, 9.5] (n = 175) | low |
| mage_ley_walker | Mage | WEAK | 21 | 664 | 614 | 31.9% [27.1, 37.2] (n = 614) | 45.6% [40.3, 51.1] (n = 664) | 36.3% [30.6, 42.4] (n = 614) | 5.0% [3.2, 7.9] (n = 614) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 248 | 148 | 25.0% [16.6, 35.8] (n = 148) | 36.7% [28.7, 45.5] (n = 248) | 100.0% [97.5, 100.0] (n = 148) | 2.8% [0.9, 8.4] (n = 142) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2548 | 67.9% [65.2, 70.4] (n = 2548) | 25.2% [23.0, 27.5] (n = 2548) |
| beast-feral-rage | Beast | 88 | 100.0% [95.8, 100.0] (n = 88) | 11.4% [4.9, 24.1] (n = 88) |
| beast-pack-call | Beast | 76 | 100.0% [95.2, 100.0] (n = 76) | 2.6% [0.5, 13.5] (n = 76) |
| beast-savage-bite | Beast | 62 | 96.8% [83.8, 99.4] (n = 62) | 6.5% [1.8, 20.8] (n = 62) |
| celestial-divine-blessing | Celestial | 76 | 100.0% [95.2, 100.0] (n = 76) | 9.2% [3.5, 21.9] (n = 76) |
| celestial-last-light | Celestial | 49 | 91.8% [74.6, 97.7] (n = 49) | 6.1% [1.6, 20.9] (n = 49) |
| celestial-purify | Celestial | 74 | 93.2% [81.4, 97.8] (n = 74) | 13.5% [5.9, 28.0] (n = 74) |
| demon-blood-pact | Demon | 73 | 86.3% [71.7, 94.0] (n = 73) | 16.4% [7.8, 31.5] (n = 73) |
| demon-damnation | Demon | 48 | 93.8% [79.0, 98.4] (n = 48) | 10.9% [3.6, 28.2] (n = 46) |
| demon-hex-of-ruin | Demon | 80 | 95.0% [83.5, 98.6] (n = 80) | 22.5% [12.5, 37.1] (n = 80) |
| dragon-dragonfire | Dragon | 115 | 93.0% [83.4, 97.3] (n = 115) | 7.0% [2.8, 16.4] (n = 115) |
| dragon-dragonscale | Dragon | 93 | 93.5% [83.0, 97.7] (n = 93) | 12.9% [6.2, 25.0] (n = 93) |
| dragon-tyrants-roar | Dragon | 100 | 90.0% [76.2, 96.2] (n = 100) | 7.0% [2.7, 17.1] (n = 100) |
| flame-blade | universal | 5473 | 72.5% [70.8, 74.1] (n = 5473) | 23.0% [21.5, 24.5] (n = 5473) |
| iron-fortress | universal | 4686 | 65.2% [63.2, 67.1] (n = 4686) | 25.7% [24.0, 27.5] (n = 4686) |
| knight-aegis | Knight | 68 | 91.2% [77.5, 96.9] (n = 68) | 2.9% [0.5, 15.0] (n = 68) |
| knight-hold-the-line | Knight | 36 | 88.9% [67.2, 96.9] (n = 36) | 5.6% [1.0, 25.8] (n = 36) |
| knight-rally-banner | Knight | 88 | 100.0% [95.8, 100.0] (n = 88) | 15.9% [8.0, 29.2] (n = 88) |
| lightning-dash | universal | 2515 | 73.3% [70.8, 75.6] (n = 2515) | 27.0% [24.7, 29.3] (n = 2515) |
| mage-arcane-surge | Mage | 75 | 94.7% [83.0, 98.5] (n = 75) | 16.0% [7.5, 30.9] (n = 75) |
| mage-counterspell | Mage | 78 | 84.6% [70.5, 92.7] (n = 78) | 15.4% [7.8, 28.1] (n = 78) |
| mage-transmutation | Mage | 61 | 82.0% [66.5, 91.2] (n = 61) | 19.7% [9.6, 36.0] (n = 61) |
| mech-adaptive-shift | Mech | 86 | 70.9% [55.8, 82.5] (n = 86) | 9.3% [3.7, 21.4] (n = 86) |
| mech-countermeasure | Mech | 82 | 74.4% [60.1, 84.8] (n = 82) | 20.7% [11.5, 34.5] (n = 82) |
| mech-overclock | Mech | 84 | 95.2% [84.2, 98.7] (n = 84) | 9.5% [3.8, 22.1] (n = 84) |
| mirror-curse | universal | 2537 | 53.5% [50.8, 56.3] (n = 2537) | 15.0% [13.1, 17.0] (n = 2537) |
| ninja-assassins-mark | Ninja | 72 | 84.7% [70.6, 92.8] (n = 72) | 9.7% [3.7, 23.0] (n = 72) |
| ninja-shadow-feint | Ninja | 80 | 75.0% [59.8, 85.8] (n = 80) | 32.5% [20.7, 47.0] (n = 80) |
| ninja-smoke-screen | Ninja | 76 | 90.8% [78.2, 96.4] (n = 76) | 23.7% [13.6, 37.9] (n = 76) |
| pirate-broadside | Pirate | 72 | 83.3% [68.6, 92.0] (n = 72) | 9.7% [3.7, 23.0] (n = 72) |
| pirate-plunder | Pirate | 50 | 96.0% [80.4, 99.3] (n = 50) | 16.0% [6.4, 34.8] (n = 50) |
| pirate-victory-rum | Pirate | 58 | 86.2% [70.2, 94.3] (n = 58) | 3.4% [0.6, 17.2] (n = 58) |
| samurai-focused-strike | Samurai | 76 | 89.5% [75.8, 95.8] (n = 76) | 5.3% [1.5, 17.3] (n = 76) |
| samurai-perfect-parry | Samurai | 84 | 95.2% [84.2, 98.7] (n = 84) | 13.1% [6.1, 26.0] (n = 84) |
| samurai-unwavering-blade | Samurai | 74 | 94.6% [82.3, 98.5] (n = 74) | 13.5% [5.9, 28.0] (n = 74) |
| spell-shield | universal | 2481 | 49.4% [46.7, 52.2] (n = 2481) | 4.3% [3.4, 5.6] (n = 2439) |
| spirit-mind-fog | Spirit | 81 | 97.5% [87.3, 99.6] (n = 81) | 22.2% [11.6, 38.4] (n = 81) |
| spirit-phantom-ward | Spirit | 68 | 91.2% [76.9, 97.0] (n = 68) | 10.3% [4.0, 24.2] (n = 68) |
| spirit-spirit-silence | Spirit | 82 | 87.8% [74.8, 94.6] (n = 82) | 15.8% [7.4, 30.5] (n = 76) |
| time-snare | universal | 2463 | 68.3% [65.6, 70.9] (n = 2463) | 26.7% [24.3, 29.3] (n = 2461) |
| undead-deathless | Undead | 82 | 90.2% [77.8, 96.1] (n = 82) | 16.3% [7.9, 30.4] (n = 80) |
| undead-grave-chill | Undead | 78 | 89.7% [76.3, 96.0] (n = 78) | 24.4% [13.5, 39.8] (n = 78) |
| undead-raise-the-fallen | Undead | 67 | 97.0% [84.8, 99.5] (n = 67) | 22.4% [11.8, 38.3] (n = 67) |
| weakening-curse | universal | 2442 | 68.1% [65.4, 70.6] (n = 2442) | 26.1% [23.8, 28.6] (n = 2440) |

