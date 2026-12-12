# Contract-v3 simulation report: E5 Wave 3 (dev-e5-wave3, 1dd892778fb6)

> **Provisional Wave 3 content beside the approved Wave 1 and Wave 2 development content, all subject to comprehensive balancing. Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave3` (content hash `1dd892778fb6…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 3 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 22.8% [21.6, 24.0] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.4% [11.4, 13.3] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.8% [33.5, 36.1] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16276 |
| Duels per set | 3: 1119 (28.0%); 4: 1486 (37.2%); 5: 1395 (34.9%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16276) |
| Initial marker holder wins the set | 50.1% [49.8, 50.5] (n = 4000) |
| Marker holder wins a duel | 50.5% [50.3, 50.6] (n = 16276) |
| Tie-breaks | FINAL_SPEED: 815 (5.0%); NONE: 15308 (94.1%); PRIORITY_MARKER: 153 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2796 | 2270 | 51.3% [48.3, 54.2] (n = 2270) |
| Celestial | 14602 | 4874 | 4003 | 50.9% [48.8, 53.0] (n = 4003) |
| Demon | 8428 | 2822 | 2285 | 52.4% [49.6, 55.2] (n = 2285) |
| Dragon | 14370 | 4834 | 3983 | 48.0% [45.9, 50.1] (n = 3983) |
| Knight | 8060 | 2608 | 2125 | 50.1% [47.1, 53.0] (n = 2125) |
| Mage | 7682 | 2560 | 2090 | 44.4% [41.5, 47.3] (n = 2090) |
| Mech | 13450 | 4492 | 3622 | 47.9% [45.7, 50.2] (n = 3622) |
| Ninja | 8206 | 2646 | 2116 | 51.9% [48.9, 55.0] (n = 2116) |
| Pirate | 7680 | 2566 | 2114 | 48.3% [45.3, 51.3] (n = 2114) |
| Samurai | 8100 | 2752 | 2220 | 51.1% [48.3, 54.0] (n = 2220) |
| Spirit | 13498 | 4498 | 3669 | 51.8% [49.7, 54.0] (n = 3669) |
| Undead | 7694 | 2552 | 2055 | 52.5% [49.5, 55.5] (n = 2055) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 650 | 26.2% [21.9, 30.9] (n = 650) |
| 2+1+1+1 | 1758 | 30.1% [27.5, 32.9] (n = 1758) |
| 2+2+1 | 1252 | 44.5% [41.1, 48.0] (n = 1252) |
| 3+1+1 | 752 | 52.5% [47.7, 57.3] (n = 752) |
| 3+2 | 2504 | 65.9% [63.7, 68.1] (n = 2504) |
| 4+1 | 986 | 61.6% [57.5, 65.5] (n = 986) |
| 5 | 98 | 91.8% [80.8, 96.8] (n = 98) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4244 |
| partnership qualifies | 1574 |
| two factions with two fighters, not partners | 2182 |

| Deck archetype | Set win rate |
|---|---|
| duo | 75.4% [72.7, 78.0] (n = 1604) |
| pair-duo | 57.5% [54.5, 60.4] (n = 1638) |
| quad | 42.8% [39.8, 45.9] (n = 1610) |
| random | 28.9% [26.2, 31.8] (n = 1594) |
| ready | 44.9% [41.8, 48.0] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32552 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 10993 | 33.8% | 10904 | 37 | 52 | 49.5% [48.4, 50.6] (n = 10993) |
| tier II | 11213 | 34.4% | 11159 | 54 | 0 | 61.4% [60.4, 62.5] (n = 11213) |
| tier III | 364 | 1.1% | 358 | 6 | 0 | 76.4% [69.5, 82.1] (n = 364) |
| partnership | 5999 | 18.4% | 5958 | 29 | 12 | 64.8% [63.2, 66.3] (n = 5999) |
| pair same-faction | 5577 | 17.1% | 5550 | 15 | 12 | 61.3% [59.7, 62.9] (n = 5577) |
| pair cross-faction | 6066 | 18.6% | 6020 | 19 | 27 | 56.4% [54.9, 57.8] (n = 6066) |
| chain 1-faction | 1645 | 5.1% | 1639 | 6 | 0 | 72.5% [69.6, 75.3] (n = 1645) |
| chain 2-faction | 201 | 0.6% | 199 | 2 | 0 | 72.1% [63.2, 79.6] (n = 201) |
| chain 3-faction | 24 | 0.1% | 24 | 0 | 0 | 75.0% [46.8, 91.1] (n = 24) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11643 / 1870 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 217 (11.6%); pair same-faction: 1645 (88.0%) |
| Most selected synergies | celestial-host-i (1552), dragon-roost-i (1430), mech-assembly-i (1377), spirit-veil-i (1364), dragon-roost-ii (1315), celestial-host-ii (1279), spirit-veil-ii (1069), mech-assembly-ii (1025) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7470 (22.9%); 1: 12375 (38.0%); 2: 8414 (25.8%); 3: 4293 (13.2%) |
| Duel win rate with 0 synergies | 33.7% [32.3, 35.0] (n = 7470) |
| Duel win rate with 1 synergies | 46.2% [45.3, 47.2] (n = 12375) |
| Duel win rate with 2 synergies | 61.2% [59.9, 62.5] (n = 8414) |
| Duel win rate with 3 synergies | 67.3% [65.4, 69.1] (n = 4293) |
| Applied effects on a fighter | mean 3.05, sd 1.53 |
| Own sources with an applied effect | mean 2.16, sd 1.19 |
| Own synergies decided the duel (winner flips without them) | 21.6% [20.9, 22.2] (n = 25082) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 95; magic card: 56; own ability: 95; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 417 (2.6%); no counter: 5439 (33.4%); one side's counter bonus applied: 10420 (64.0%) |
| The sole counter bonus wins the duel | 72.0% [70.8, 73.2] (n = 10420) |
| Counter cycle | normal: 16276 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 31.3% [30.8, 31.8] (n = 32552) |
| Side with magic wins | 60.5% [59.4, 61.6] (n = 10174) |
| Own magic decided the duel | 18.9% [17.9, 19.9] (n = 10118) |
| Suppressed committed magic | armor-shatter: 24; beast-feral-rage: 2; beast-pack-call: 6; beast-savage-bite: 2; celestial-divine-blessing: 6; celestial-last-light: 2; celestial-purify: 8; dragon-dragonscale: 2; flame-blade: 22; iron-fortress: 24; knight-hold-the-line: 2; knight-rally-banner: 6; lightning-dash: 18; mage-arcane-surge: 2; mech-countermeasure: 2; mirror-curse: 18; ninja-assassins-mark: 2; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 25; spirit-mind-fog: 6; time-snare: 18; undead-deathless: 2; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 18 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1012 | 58.2% [54.0, 62.3] (n = 1012) |
| beast-feral-rage | 80 | 72.5% [57.2, 83.9] (n = 80) |
| beast-pack-call | 94 | 63.8% [49.8, 75.8] (n = 94) |
| beast-savage-bite | 82 | 63.4% [48.1, 76.4] (n = 82) |
| celestial-divine-blessing | 87 | 73.6% [59.1, 84.3] (n = 87) |
| celestial-last-light | 58 | 63.8% [46.0, 78.5] (n = 58) |
| celestial-purify | 249 | 56.6% [47.9, 64.9] (n = 249) |
| demon-blood-pact | 85 | 71.8% [56.9, 83.0] (n = 85) |
| demon-damnation | 90 | 58.9% [44.5, 71.9] (n = 90) |
| demon-hex-of-ruin | 89 | 83.1% [70.0, 91.3] (n = 89) |
| dragon-dragonfire | 254 | 57.5% [48.8, 65.8] (n = 254) |
| dragon-dragonscale | 80 | 72.5% [57.6, 83.7] (n = 80) |
| dragon-tyrants-roar | 101 | 67.3% [53.9, 78.4] (n = 101) |
| flame-blade | 999 | 65.0% [60.6, 69.0] (n = 999) |
| iron-fortress | 979 | 68.6% [64.5, 72.5] (n = 979) |
| knight-aegis | 75 | 62.7% [46.7, 76.3] (n = 75) |
| knight-hold-the-line | 88 | 71.6% [57.2, 82.6] (n = 88) |
| knight-rally-banner | 81 | 70.4% [55.1, 82.2] (n = 81) |
| lightning-dash | 678 | 68.0% [62.9, 72.7] (n = 678) |
| mage-arcane-surge | 108 | 65.7% [52.5, 76.9] (n = 108) |
| mage-counterspell | 55 | 49.1% [32.3, 66.1] (n = 55) |
| mage-transmutation | 58 | 34.5% [20.4, 52.0] (n = 58) |
| mech-adaptive-shift | 223 | 43.0% [34.1, 52.5] (n = 223) |
| mech-countermeasure | 97 | 50.5% [37.2, 63.7] (n = 97) |
| mech-overclock | 78 | 53.8% [38.6, 68.4] (n = 78) |
| mirror-curse | 706 | 43.2% [38.3, 48.2] (n = 706) |
| ninja-assassins-mark | 66 | 63.6% [47.2, 77.4] (n = 66) |
| ninja-shadow-feint | 73 | 50.7% [35.4, 65.8] (n = 73) |
| ninja-smoke-screen | 66 | 72.7% [55.8, 84.9] (n = 66) |
| pirate-broadside | 77 | 67.5% [51.9, 80.1] (n = 77) |
| pirate-plunder | 72 | 63.9% [47.6, 77.5] (n = 72) |
| pirate-victory-rum | 54 | 70.4% [52.4, 83.7] (n = 54) |
| samurai-focused-strike | 68 | 70.6% [53.8, 83.2] (n = 68) |
| samurai-perfect-parry | 76 | 71.1% [55.2, 83.0] (n = 76) |
| samurai-unwavering-blade | 74 | 62.2% [46.1, 75.9] (n = 74) |
| spell-shield | 1027 | 46.6% [42.6, 50.8] (n = 1027) |
| spirit-mind-fog | 195 | 66.7% [57.0, 75.1] (n = 195) |
| spirit-phantom-ward | 56 | 53.6% [35.8, 70.5] (n = 56) |
| spirit-spirit-silence | 67 | 53.7% [37.9, 68.9] (n = 67) |
| time-snare | 677 | 64.8% [59.7, 69.7] (n = 677) |
| undead-deathless | 92 | 68.5% [54.3, 79.9] (n = 92) |
| undead-grave-chill | 71 | 67.6% [51.5, 80.4] (n = 71) |
| undead-raise-the-fallen | 89 | 68.5% [54.3, 80.0] (n = 89) |
| weakening-curse | 688 | 64.1% [59.0, 68.9] (n = 688) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3109 (19.1%); chaotic-battlefield: 3339 (20.5%); heavy-fog: 3303 (20.3%); knights-kingdom: 3188 (19.6%); wind-festival: 3337 (20.5%) |
| Chosen by the previous loser | blood-moon: 2343; chaotic-battlefield: 2533; heavy-fog: 2457; knights-kingdom: 2420; wind-festival: 2523 |
| The chooser wins the duel | 47.8% [46.5, 49.0] (n = 12276) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 33.35, sd 4.95; max 58 |
| Loser's power | mean 27.75, sd 4.47 |
| Margin | mean 5.60, sd 4.33; max 28 |
| Final power quantiles (10/25/50/75/90%) | 24 / 27 / 30 / 34 / 38 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.4% [59.3, 61.4] (n = 11189) |
| strength MODERATE | 47.4% [46.5, 48.4] (n = 12362) |
| strength STRONG | 40.6% [38.9, 42.2] (n = 5477) |
| strength EXCEPTIONAL | 40.8% [38.7, 42.9] (n = 3524) |
| stat total 15 | 38.7% [35.7, 41.9] (n = 1668) |
| stat total 16 | 42.6% [39.6, 45.7] (n = 1856) |
| stat total 17 | 37.1% [34.5, 39.9] (n = 2220) |
| stat total 18 | 42.9% [40.6, 45.2] (n = 3257) |
| stat total 19 | 45.5% [44.3, 46.8] (n = 9117) |
| stat total 20 | 52.8% [50.4, 55.1] (n = 3245) |
| stat total 21 | 59.7% [58.5, 60.8] (n = 9877) |
| stat total 22 | 65.6% [62.0, 69.0] (n = 1312) |
| submitted stance ATTACK | 55.6% [54.5, 56.6] (n = 10811) |
| submitted stance DEFENSE | 48.9% [47.8, 50.0] (n = 10913) |
| submitted stance SPEED | 45.6% [44.5, 46.7] (n = 10828) |
| Own ability decisive (all fighters) | 11.7% [11.2, 12.2] (n = 32457) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| undead_bone_archer | Undead | WEAK | 21 | 146 | 110 | 87.3% [76.0, 93.7] (n = 110) | 57.5% [46.1, 68.2] (n = 146) | 60.0% [46.8, 71.9] (n = 110) | 9.1% [3.9, 19.6] (n = 110) | high |
| celestial_choir_herald | Celestial | WEAK | 21 | 178 | 152 | 77.6% [67.4, 85.3] (n = 152) | 57.3% [47.2, 66.9] (n = 178) | 78.9% [68.5, 86.6] (n = 152) | 13.8% [7.8, 23.2] (n = 152) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 198 | 168 | 75.0% [65.0, 82.9] (n = 168) | 47.0% [37.6, 56.6] (n = 198) | 98.8% [93.6, 99.8] (n = 168) | 14.3% [8.5, 23.1] (n = 168) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 182 | 142 | 73.9% [62.8, 82.7] (n = 142) | 65.4% [55.3, 74.2] (n = 182) | 34.5% [24.6, 46.0] (n = 142) | 8.5% [3.9, 17.2] (n = 142) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 142 | 120 | 72.5% [60.2, 82.1] (n = 120) | 54.9% [43.6, 65.8] (n = 142) | 93.3% [84.1, 97.4] (n = 120) | 17.5% [10.0, 28.8] (n = 120) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 162 | 137 | 71.5% [60.0, 80.8] (n = 137) | 56.2% [45.4, 66.4] (n = 162) | 19.0% [11.4, 29.8] (n = 137) | 2.9% [0.8, 10.0] (n = 137) | high |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 208 | 174 | 71.3% [61.3, 79.5] (n = 174) | 59.1% [49.8, 67.9] (n = 208) | 43.7% [33.8, 54.1] (n = 174) | 7.5% [3.6, 14.8] (n = 174) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 198 | 166 | 70.5% [60.2, 79.1] (n = 166) | 60.1% [50.5, 69.0] (n = 198) | 33.1% [24.1, 43.6] (n = 166) | 0.0% [0.0, 2.3] (n = 166) | high |
| beast_silverback | Beast | MODERATE | 20 | 176 | 152 | 69.1% [58.1, 78.3] (n = 152) | 58.5% [48.1, 68.2] (n = 176) | 30.9% [21.7, 41.9] (n = 152) | 6.6% [2.8, 14.5] (n = 152) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 168 | 128 | 68.0% [55.8, 78.1] (n = 128) | 54.8% [44.4, 64.7] (n = 168) | 18.8% [11.0, 30.0] (n = 128) | 7.0% [3.0, 15.7] (n = 128) | high |
| undead_restless_shade | Undead | WEAK | 21 | 182 | 149 | 67.8% [56.5, 77.3] (n = 149) | 47.8% [37.9, 57.9] (n = 182) | 67.8% [56.5, 77.3] (n = 149) | 8.1% [3.7, 16.5] (n = 149) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 172 | 142 | 66.9% [55.4, 76.7] (n = 142) | 55.2% [45.0, 65.0] (n = 172) | 21.8% [13.9, 32.6] (n = 142) | 2.1% [0.5, 7.8] (n = 142) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 174 | 140 | 65.7% [54.0, 75.8] (n = 140) | 69.0% [58.6, 77.7] (n = 174) | 84.3% [74.0, 91.0] (n = 140) | 12.1% [6.5, 21.6] (n = 140) |  |
| celestial_halo_guard | Celestial | WEAK | 22 | 548 | 431 | 65.7% [59.2, 71.6] (n = 431) | 51.3% [45.7, 56.8] (n = 548) | 17.2% [12.7, 22.8] (n = 431) | 3.5% [1.8, 6.8] (n = 429) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 200 | 154 | 65.6% [54.5, 75.2] (n = 154) | 62.5% [53.0, 71.2] (n = 200) | 35.1% [25.3, 46.2] (n = 154) | 10.4% [5.4, 19.2] (n = 154) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 220 | 183 | 65.6% [55.5, 74.4] (n = 183) | 48.6% [39.7, 57.7] (n = 220) | 32.8% [24.0, 43.0] (n = 183) | 7.7% [3.7, 15.0] (n = 183) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 166 | 148 | 65.5% [54.3, 75.3] (n = 148) | 59.6% [48.9, 69.5] (n = 166) | 38.5% [28.3, 49.8] (n = 148) | 0.0% [0.0, 2.5] (n = 148) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 156 | 132 | 65.2% [53.1, 75.5] (n = 132) | 60.3% [49.2, 70.4] (n = 156) | 28.8% [19.3, 40.6] (n = 132) | 5.3% [2.0, 13.1] (n = 132) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 536 | 437 | 64.3% [57.9, 70.2] (n = 437) | 51.7% [46.0, 57.3] (n = 536) | 70.7% [64.2, 76.5] (n = 437) | 9.4% [6.3, 13.8] (n = 437) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 184 | 154 | 63.6% [52.4, 73.6] (n = 154) | 64.7% [54.7, 73.5] (n = 184) | 20.1% [12.8, 30.1] (n = 154) | 5.2% [2.0, 12.6] (n = 154) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 192 | 154 | 63.6% [52.5, 73.5] (n = 154) | 58.9% [49.0, 68.0] (n = 192) | 22.1% [14.3, 32.5] (n = 154) | 5.2% [2.0, 12.6] (n = 154) |  |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 147 | 63.3% [52.0, 73.3] (n = 147) | 56.5% [46.5, 65.9] (n = 186) | 34.0% [24.3, 45.3] (n = 147) | 9.5% [4.7, 18.4] (n = 147) |  |
| mech_steam_golem | Mech | WEAK | 21 | 176 | 125 | 63.2% [50.8, 74.0] (n = 125) | 59.7% [49.4, 69.1] (n = 176) | 19.2% [11.3, 30.6] (n = 125) | 1.6% [0.3, 8.5] (n = 125) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 552 | 448 | 63.2% [56.8, 69.1] (n = 448) | 55.6% [49.9, 61.2] (n = 552) | 0.0% [0.0, 0.9] (n = 448) | 6.3% [3.8, 10.2] (n = 446) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 174 | 119 | 63.0% [50.3, 74.1] (n = 119) | 50.0% [39.9, 60.1] (n = 174) | 84.9% [73.7, 91.8] (n = 119) | 26.1% [16.6, 38.3] (n = 119) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 162 | 129 | 62.8% [50.8, 73.4] (n = 129) | 51.9% [41.4, 62.2] (n = 162) | 31.8% [21.8, 43.8] (n = 129) | 6.2% [2.4, 14.9] (n = 129) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 180 | 134 | 62.7% [50.9, 73.1] (n = 134) | 50.6% [40.8, 60.3] (n = 180) | 60.4% [48.8, 71.0] (n = 134) | 14.9% [8.3, 25.4] (n = 134) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 152 | 133 | 62.4% [50.4, 73.1] (n = 133) | 56.6% [45.7, 66.9] (n = 152) | 9.8% [4.7, 19.1] (n = 133) | 0.8% [0.1, 4.1] (n = 133) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 154 | 119 | 62.2% [49.5, 73.4] (n = 119) | 55.8% [44.9, 66.3] (n = 154) | 30.3% [20.1, 42.8] (n = 119) | 5.1% [1.8, 14.0] (n = 117) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 208 | 161 | 62.1% [51.4, 71.8] (n = 161) | 48.6% [39.4, 57.8] (n = 208) | 98.8% [93.3, 99.8] (n = 161) | 10.3% [5.4, 18.7] (n = 155) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 188 | 150 | 61.3% [50.2, 71.4] (n = 150) | 53.7% [43.9, 63.3] (n = 188) | 6.7% [2.9, 14.7] (n = 150) | 1.3% [0.2, 7.2] (n = 150) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 160 | 133 | 60.9% [49.0, 71.6] (n = 133) | 62.5% [51.8, 72.1] (n = 160) | 36.8% [26.3, 48.8] (n = 133) | 3.0% [1.0, 8.9] (n = 133) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 530 | 414 | 60.6% [54.0, 66.9] (n = 414) | 49.1% [43.2, 54.9] (n = 530) | 75.8% [69.5, 81.2] (n = 414) | 14.5% [10.4, 19.8] (n = 414) |  |
| mage_ley_walker | Mage | WEAK | 21 | 188 | 162 | 60.5% [49.6, 70.4] (n = 162) | 50.5% [40.8, 60.3] (n = 188) | 43.2% [33.1, 53.9] (n = 162) | 1.2% [0.2, 6.7] (n = 162) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 156 | 120 | 60.0% [47.4, 71.4] (n = 120) | 53.8% [43.1, 64.2] (n = 156) | 43.3% [31.6, 55.9] (n = 120) | 3.3% [0.9, 11.4] (n = 120) |  |
| beast_wild_boar | Beast | WEAK | 21 | 192 | 144 | 59.7% [48.3, 70.1] (n = 144) | 57.3% [47.4, 66.6] (n = 192) | 15.3% [8.7, 25.3] (n = 144) | 2.8% [0.8, 9.6] (n = 144) |  |
| knight_iron_charger | Knight | WEAK | 21 | 154 | 116 | 59.5% [46.9, 70.9] (n = 116) | 53.2% [42.4, 63.8] (n = 154) | 10.3% [4.8, 20.8] (n = 116) | 3.4% [1.0, 11.7] (n = 116) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 522 | 421 | 59.1% [52.4, 65.5] (n = 421) | 53.6% [47.9, 59.3] (n = 522) | 27.1% [21.6, 33.4] (n = 421) | 5.9% [3.5, 9.8] (n = 421) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 158 | 122 | 59.0% [46.5, 70.5] (n = 122) | 58.9% [47.9, 69.0] (n = 158) | 96.7% [88.8, 99.1] (n = 122) | 35.2% [24.5, 47.7] (n = 122) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 582 | 475 | 58.9% [52.6, 65.0] (n = 475) | 50.2% [44.8, 55.6] (n = 582) | 27.2% [21.9, 33.2] (n = 475) | 4.4% [2.5, 7.8] (n = 475) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 542 | 436 | 58.5% [51.9, 64.8] (n = 436) | 50.9% [45.2, 56.6] (n = 542) | 26.8% [21.3, 33.1] (n = 436) | 13.9% [9.9, 19.1] (n = 432) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 182 | 142 | 58.5% [46.9, 69.1] (n = 142) | 52.7% [42.7, 62.6] (n = 182) | 35.2% [25.1, 46.8] (n = 142) | 4.2% [1.4, 11.7] (n = 142) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 188 | 155 | 58.1% [47.1, 68.3] (n = 155) | 50.0% [40.2, 59.8] (n = 188) | 16.8% [10.1, 26.6] (n = 155) | 1.3% [0.2, 7.0] (n = 155) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 196 | 149 | 57.7% [46.4, 68.3] (n = 149) | 61.7% [52.0, 70.6] (n = 196) | 28.2% [19.2, 39.3] (n = 149) | 1.3% [0.2, 7.2] (n = 149) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 190 | 156 | 57.7% [46.5, 68.1] (n = 156) | 51.6% [41.8, 61.3] (n = 190) | 26.9% [18.3, 37.7] (n = 156) | 4.5% [1.7, 11.2] (n = 156) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 182 | 158 | 57.6% [46.6, 67.9] (n = 158) | 58.8% [48.7, 68.2] (n = 182) | 24.1% [15.9, 34.6] (n = 158) | 5.1% [2.0, 12.3] (n = 158) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 176 | 138 | 57.2% [45.9, 67.9] (n = 138) | 59.7% [49.5, 69.0] (n = 176) | 60.9% [49.3, 71.3] (n = 138) | 29.0% [19.8, 40.3] (n = 138) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 202 | 173 | 57.2% [46.9, 66.9] (n = 173) | 56.9% [47.4, 65.9] (n = 202) | 31.8% [23.0, 42.0] (n = 173) | 6.9% [3.2, 14.2] (n = 173) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 184 | 149 | 57.0% [45.9, 67.5] (n = 149) | 57.1% [47.0, 66.5] (n = 184) | 26.2% [17.6, 37.0] (n = 149) | 7.4% [3.4, 15.4] (n = 149) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 176 | 137 | 56.9% [45.5, 67.7] (n = 137) | 48.9% [39.0, 58.8] (n = 176) | 42.3% [31.3, 54.2] (n = 137) | 7.3% [3.3, 15.4] (n = 137) |  |
| mech_signal_relay | Mech | WEAK | 21 | 186 | 139 | 56.8% [44.9, 68.0] (n = 139) | 48.9% [39.3, 58.7] (n = 186) | 20.9% [13.0, 31.7] (n = 139) | 2.9% [0.8, 9.9] (n = 139) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 196 | 167 | 56.3% [45.6, 66.4] (n = 167) | 42.9% [33.8, 52.4] (n = 196) | 95.2% [88.3, 98.1] (n = 167) | 35.9% [26.5, 46.6] (n = 167) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 142 | 123 | 56.1% [43.7, 67.8] (n = 123) | 51.4% [40.1, 62.6] (n = 142) | 34.1% [23.6, 46.6] (n = 123) | 0.8% [0.1, 4.4] (n = 123) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 168 | 134 | 56.0% [44.2, 67.1] (n = 134) | 61.3% [50.8, 70.9] (n = 168) | 95.5% [87.6, 98.5] (n = 134) | 22.4% [14.2, 33.4] (n = 134) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 176 | 140 | 55.7% [44.2, 66.6] (n = 140) | 55.1% [44.8, 65.0] (n = 176) | 31.4% [21.8, 43.0] (n = 140) | 10.0% [4.9, 19.2] (n = 140) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 174 | 135 | 55.6% [43.7, 66.8] (n = 135) | 47.7% [37.6, 58.0] (n = 174) | 71.9% [60.2, 81.2] (n = 135) | 13.3% [7.2, 23.4] (n = 135) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 172 | 139 | 55.4% [43.9, 66.3] (n = 139) | 52.9% [42.8, 62.8] (n = 172) | 100.0% [97.3, 100.0] (n = 139) | 15.8% [9.4, 25.5] (n = 139) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 146 | 112 | 55.4% [42.6, 67.5] (n = 112) | 47.3% [36.4, 58.3] (n = 146) | 91.1% [80.7, 96.1] (n = 112) | 8.0% [3.4, 17.7] (n = 112) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 136 | 55.1% [43.5, 66.3] (n = 136) | 57.8% [47.2, 67.8] (n = 166) | 39.0% [28.3, 50.8] (n = 136) | 8.1% [3.7, 16.7] (n = 136) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 178 | 147 | 55.1% [43.8, 65.9] (n = 147) | 46.1% [36.4, 56.0] (n = 178) | 98.0% [92.4, 99.5] (n = 147) | 12.2% [6.6, 21.7] (n = 147) |  |
| demon_night_terror | Demon | MODERATE | 19 | 162 | 131 | 55.0% [43.2, 66.2] (n = 131) | 47.5% [37.2, 58.1] (n = 162) | 46.6% [35.1, 58.4] (n = 131) | 13.7% [7.6, 23.7] (n = 131) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 528 | 408 | 54.9% [48.0, 61.6] (n = 408) | 49.4% [43.7, 55.1] (n = 528) | 15.4% [11.2, 20.9] (n = 408) | 1.5% [0.5, 4.2] (n = 408) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 184 | 152 | 54.6% [43.5, 65.2] (n = 152) | 50.0% [40.0, 60.0] (n = 184) | 97.4% [90.9, 99.3] (n = 152) | 42.8% [32.3, 53.9] (n = 152) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 190 | 163 | 54.6% [44.0, 64.8] (n = 163) | 55.3% [45.3, 64.8] (n = 190) | 97.5% [91.5, 99.3] (n = 163) | 41.1% [31.2, 51.8] (n = 163) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 174 | 143 | 54.5% [43.2, 65.5] (n = 143) | 51.1% [41.0, 61.2] (n = 174) | 42.0% [31.3, 53.4] (n = 143) | 11.9% [6.3, 21.2] (n = 143) |  |
| beast_den_mother | Beast | MODERATE | 20 | 206 | 167 | 54.5% [43.8, 64.8] (n = 167) | 59.7% [50.2, 68.5] (n = 206) | 38.3% [28.6, 49.1] (n = 167) | 1.2% [0.2, 6.6] (n = 163) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 194 | 158 | 54.4% [43.6, 64.9] (n = 158) | 45.4% [36.2, 54.8] (n = 194) | 55.1% [43.9, 65.8] (n = 158) | 8.9% [4.4, 17.2] (n = 158) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 176 | 136 | 54.4% [42.8, 65.5] (n = 136) | 55.7% [45.4, 65.5] (n = 176) | 13.2% [7.1, 23.3] (n = 136) | 3.7% [1.2, 10.6] (n = 136) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 160 | 54.4% [43.5, 64.9] (n = 160) | 48.5% [39.1, 58.0] (n = 198) | 97.5% [91.3, 99.3] (n = 160) | 38.1% [28.4, 48.9] (n = 160) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 170 | 138 | 54.3% [42.8, 65.5] (n = 138) | 45.3% [35.3, 55.7] (n = 170) | 97.1% [90.0, 99.2] (n = 138) | 35.5% [25.3, 47.2] (n = 138) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 190 | 151 | 54.3% [43.3, 64.9] (n = 151) | 48.9% [39.3, 58.7] (n = 190) | 74.8% [64.2, 83.2] (n = 151) | 19.9% [12.5, 30.0] (n = 151) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 166 | 124 | 54.0% [41.8, 65.8] (n = 124) | 55.4% [44.9, 65.5] (n = 166) | 25.0% [15.9, 36.9] (n = 124) | 1.6% [0.3, 8.6] (n = 124) |  |
| mage_battle_mage | Mage | WEAK | 21 | 168 | 140 | 53.6% [42.1, 64.7] (n = 140) | 51.8% [41.4, 62.0] (n = 168) | 34.3% [24.4, 45.8] (n = 140) | 2.9% [0.8, 9.8] (n = 140) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 178 | 144 | 53.5% [42.3, 64.3] (n = 144) | 49.4% [39.5, 59.4] (n = 178) | 41.7% [30.9, 53.3] (n = 144) | 5.6% [2.2, 13.4] (n = 144) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 562 | 468 | 53.2% [47.0, 59.4] (n = 468) | 50.2% [44.6, 55.8] (n = 562) | 98.3% [95.7, 99.3] (n = 468) | 19.7% [15.1, 25.4] (n = 466) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 138 | 111 | 53.2% [40.7, 65.2] (n = 111) | 55.1% [43.7, 65.9] (n = 138) | 94.6% [85.2, 98.1] (n = 111) | 11.7% [5.9, 22.0] (n = 111) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 176 | 138 | 52.9% [41.5, 64.0] (n = 138) | 58.5% [48.5, 67.9] (n = 176) | 56.5% [44.7, 67.7] (n = 138) | 12.3% [6.6, 21.7] (n = 138) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 174 | 140 | 52.9% [41.5, 63.9] (n = 140) | 49.4% [39.3, 59.6] (n = 174) | 24.3% [15.9, 35.3] (n = 140) | 1.4% [0.3, 7.7] (n = 140) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 152 | 114 | 52.6% [40.1, 64.9] (n = 114) | 51.3% [40.6, 61.9] (n = 152) | 98.2% [90.7, 99.7] (n = 114) | 33.3% [22.6, 46.1] (n = 114) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 170 | 140 | 52.1% [40.9, 63.2] (n = 140) | 58.2% [47.8, 68.0] (n = 170) | 90.7% [81.9, 95.5] (n = 140) | 20.7% [13.0, 31.3] (n = 140) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 224 | 190 | 52.1% [42.2, 61.8] (n = 190) | 51.3% [42.4, 60.2] (n = 224) | 95.8% [89.7, 98.4] (n = 190) | 6.3% [3.1, 12.3] (n = 190) |  |
| beast_cave_bear | Beast | WEAK | 21 | 222 | 179 | 52.0% [42.0, 61.7] (n = 179) | 56.8% [47.7, 65.4] (n = 222) | 29.6% [21.1, 39.8] (n = 179) | 4.5% [1.7, 10.9] (n = 179) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 184 | 149 | 51.7% [40.8, 62.4] (n = 149) | 46.7% [37.1, 56.6] (n = 184) | 94.6% [87.0, 97.9] (n = 149) | 14.8% [8.4, 24.6] (n = 149) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 184 | 151 | 51.7% [40.4, 62.7] (n = 151) | 51.6% [41.9, 61.2] (n = 184) | 98.7% [92.9, 99.8] (n = 151) | 42.8% [32.2, 54.0] (n = 145) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 204 | 155 | 51.6% [40.6, 62.5] (n = 155) | 57.4% [47.8, 66.4] (n = 204) | 37.4% [27.7, 48.3] (n = 155) | 9.0% [4.6, 17.1] (n = 155) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 200 | 165 | 51.5% [41.2, 61.7] (n = 165) | 43.5% [34.4, 53.0] (n = 200) | 37.0% [27.3, 47.8] (n = 165) | 3.0% [1.0, 8.8] (n = 165) |  |
| undead_banshee | Undead | STRONG | 18 | 178 | 142 | 51.4% [40.2, 62.4] (n = 142) | 48.3% [38.4, 58.3] (n = 178) | 95.8% [88.3, 98.6] (n = 142) | 25.4% [16.8, 36.3] (n = 142) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 180 | 148 | 51.4% [40.2, 62.4] (n = 148) | 50.6% [40.5, 60.6] (n = 180) | 29.1% [20.0, 40.1] (n = 148) | 10.8% [5.7, 19.5] (n = 148) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 180 | 148 | 51.4% [40.3, 62.2] (n = 148) | 49.4% [39.5, 59.4] (n = 180) | 58.1% [46.5, 68.9] (n = 148) | 10.1% [5.2, 18.9] (n = 148) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 542 | 477 | 51.2% [44.9, 57.4] (n = 477) | 47.0% [41.5, 52.6] (n = 542) | 96.4% [93.3, 98.1] (n = 477) | 17.5% [13.3, 22.6] (n = 475) |  |
| mech_logic_core | Mech | MODERATE | 20 | 538 | 451 | 50.8% [44.4, 57.1] (n = 451) | 44.2% [38.6, 50.0] (n = 538) | 52.8% [46.1, 59.3] (n = 451) | 12.2% [8.6, 17.0] (n = 451) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 164 | 138 | 50.7% [39.2, 62.2] (n = 138) | 48.2% [37.7, 58.8] (n = 164) | 17.4% [10.2, 28.0] (n = 138) | 1.4% [0.3, 7.8] (n = 138) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 192 | 146 | 50.7% [39.7, 61.6] (n = 146) | 53.1% [43.4, 62.6] (n = 192) | 91.8% [83.2, 96.2] (n = 146) | 24.0% [15.8, 34.6] (n = 146) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 174 | 149 | 50.3% [39.5, 61.2] (n = 149) | 51.1% [41.1, 61.1] (n = 174) | 36.2% [26.4, 47.4] (n = 149) | 4.0% [1.4, 11.2] (n = 149) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 160 | 122 | 50.0% [37.9, 62.1] (n = 122) | 51.9% [41.2, 62.4] (n = 160) | 44.3% [32.6, 56.6] (n = 122) | 6.6% [2.6, 15.7] (n = 122) |  |
| mech_assimilator | Mech | STRONG | 18 | 186 | 138 | 50.0% [38.9, 61.1] (n = 138) | 54.8% [45.2, 64.2] (n = 186) | 71.0% [59.0, 80.7] (n = 138) | 23.2% [15.0, 34.1] (n = 138) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 148 | 128 | 50.0% [38.3, 61.7] (n = 128) | 55.4% [44.1, 66.2] (n = 148) | 28.1% [18.6, 40.1] (n = 128) | 3.1% [0.9, 10.7] (n = 128) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 180 | 160 | 50.0% [39.4, 60.6] (n = 160) | 50.0% [40.1, 59.9] (n = 180) | 28.7% [20.0, 39.5] (n = 160) | 10.6% [5.6, 19.1] (n = 160) |  |
| undead_grave_digger | Undead | WEAK | 21 | 186 | 151 | 49.7% [39.0, 60.4] (n = 151) | 50.0% [40.3, 59.7] (n = 186) | 35.1% [25.3, 46.3] (n = 151) | 6.6% [2.9, 14.6] (n = 151) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 556 | 456 | 49.6% [43.2, 55.9] (n = 456) | 46.8% [41.2, 52.4] (n = 556) | 37.3% [31.3, 43.7] (n = 456) | 3.3% [1.7, 6.4] (n = 456) |  |
| spirit_moon_hare | Spirit | MODERATE | 20 | 174 | 140 | 49.3% [38.0, 60.6] (n = 140) | 44.8% [35.1, 54.9] (n = 174) | 40.0% [29.4, 51.7] (n = 140) | 7.1% [3.1, 15.7] (n = 140) |  |
| mech_gear_scout | Mech | WEAK | 21 | 582 | 475 | 49.3% [43.1, 55.5] (n = 475) | 45.5% [40.2, 51.0] (n = 582) | 34.1% [28.4, 40.4] (n = 475) | 6.3% [3.9, 10.1] (n = 475) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 148 | 121 | 48.8% [36.7, 60.9] (n = 121) | 48.6% [37.8, 59.7] (n = 148) | 88.4% [78.0, 94.3] (n = 121) | 24.8% [15.8, 36.7] (n = 121) |  |
| mage_storm_caller | Mage | STRONG | 18 | 160 | 122 | 48.4% [36.4, 60.5] (n = 122) | 51.2% [40.9, 61.5] (n = 160) | 96.7% [89.0, 99.1] (n = 122) | 20.5% [12.6, 31.5] (n = 122) |  |
| demon_soul_taker | Demon | STRONG | 18 | 216 | 182 | 48.4% [38.5, 58.3] (n = 182) | 45.8% [37.0, 54.9] (n = 216) | 93.4% [86.4, 96.9] (n = 182) | 17.0% [10.8, 25.8] (n = 182) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 194 | 158 | 48.1% [37.4, 59.0] (n = 158) | 52.1% [42.3, 61.7] (n = 194) | 100.0% [97.6, 100.0] (n = 158) | 26.6% [18.1, 37.2] (n = 158) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 168 | 150 | 48.0% [37.3, 58.8] (n = 150) | 38.7% [29.1, 49.2] (n = 168) | 1.3% [0.2, 7.2] (n = 150) | 1.3% [0.2, 7.2] (n = 150) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 162 | 134 | 47.8% [36.2, 59.5] (n = 134) | 40.7% [30.7, 51.6] (n = 162) | 41.8% [30.7, 53.7] (n = 134) | 10.4% [5.2, 20.0] (n = 134) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 184 | 144 | 47.2% [36.0, 58.8] (n = 144) | 46.7% [37.1, 56.6] (n = 184) | 100.0% [97.4, 100.0] (n = 144) | 9.9% [4.9, 19.0] (n = 142) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 156 | 136 | 47.1% [35.8, 58.6] (n = 136) | 37.2% [27.4, 48.1] (n = 156) | 22.1% [13.8, 33.3] (n = 136) | 4.4% [1.5, 12.2] (n = 136) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 158 | 130 | 46.9% [35.7, 58.4] (n = 130) | 41.1% [31.3, 51.8] (n = 158) | 90.8% [81.3, 95.7] (n = 130) | 13.8% [7.8, 23.5] (n = 130) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 540 | 452 | 46.9% [40.7, 53.2] (n = 452) | 45.7% [40.1, 51.5] (n = 540) | 36.3% [30.4, 42.6] (n = 452) | 12.3% [8.7, 17.1] (n = 448) |  |
| undead_grave_warden | Undead | STRONG | 18 | 142 | 101 | 46.5% [33.7, 59.9] (n = 101) | 43.7% [33.0, 54.9] (n = 142) | 94.1% [83.9, 98.0] (n = 101) | 15.8% [8.7, 27.2] (n = 101) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 142 | 46.5% [35.5, 57.8] (n = 142) | 54.8% [44.4, 64.7] (n = 168) | 100.0% [97.4, 100.0] (n = 142) | 25.4% [16.8, 36.4] (n = 142) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 188 | 155 | 46.5% [35.9, 57.3] (n = 155) | 48.4% [38.6, 58.3] (n = 188) | 51.0% [40.1, 61.8] (n = 155) | 13.5% [7.7, 22.8] (n = 155) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 156 | 125 | 46.4% [34.8, 58.4] (n = 125) | 56.4% [45.4, 66.9] (n = 156) | 33.6% [23.3, 45.8] (n = 125) | 12.0% [6.2, 22.1] (n = 125) |  |
| undead_revenant | Undead | MODERATE | 19 | 164 | 134 | 46.3% [35.0, 57.9] (n = 134) | 48.2% [38.1, 58.4] (n = 164) | 17.2% [10.0, 27.8] (n = 134) | 5.2% [2.0, 13.0] (n = 134) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 220 | 156 | 46.2% [35.7, 57.0] (n = 156) | 46.8% [37.9, 56.0] (n = 220) | 32.1% [22.7, 43.0] (n = 156) | 11.5% [6.2, 20.5] (n = 156) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 137 | 46.0% [34.7, 57.7] (n = 137) | 54.3% [44.2, 64.0] (n = 188) | 98.5% [92.2, 99.7] (n = 137) | 35.0% [24.9, 46.7] (n = 137) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 184 | 146 | 45.9% [35.1, 57.1] (n = 146) | 44.0% [34.5, 54.0] (n = 184) | 100.0% [97.4, 100.0] (n = 146) | 27.5% [18.6, 38.5] (n = 142) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 178 | 132 | 45.5% [34.1, 57.3] (n = 132) | 51.1% [41.1, 61.1] (n = 178) | 53.8% [41.9, 65.3] (n = 132) | 8.3% [3.8, 17.2] (n = 132) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 185 | 45.4% [35.8, 55.4] (n = 185) | 47.1% [37.8, 56.5] (n = 204) | 96.8% [90.9, 98.9] (n = 185) | 30.8% [22.3, 40.8] (n = 185) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 168 | 137 | 45.3% [34.2, 56.8] (n = 137) | 53.0% [42.6, 63.1] (n = 168) | 76.6% [65.6, 84.9] (n = 137) | 18.2% [11.1, 28.5] (n = 137) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 186 | 157 | 45.2% [34.8, 56.1] (n = 157) | 46.2% [36.6, 56.2] (n = 186) | 35.7% [26.0, 46.7] (n = 157) | 6.4% [2.8, 14.1] (n = 157) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 160 | 138 | 44.9% [33.9, 56.5] (n = 138) | 42.5% [32.4, 53.3] (n = 160) | 91.3% [82.3, 96.0] (n = 138) | 8.7% [4.2, 17.2] (n = 138) |  |
| undead_ghoul | Undead | MODERATE | 19 | 180 | 150 | 44.7% [34.0, 55.8] (n = 150) | 50.0% [39.9, 60.1] (n = 180) | 98.7% [92.8, 99.8] (n = 150) | 10.7% [5.6, 19.3] (n = 150) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 190 | 139 | 44.6% [33.8, 56.0] (n = 139) | 44.2% [34.9, 53.9] (n = 190) | 31.7% [22.1, 43.1] (n = 139) | 12.9% [7.0, 22.8] (n = 139) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 552 | 467 | 43.7% [37.6, 50.0] (n = 467) | 48.7% [43.1, 54.4] (n = 552) | 39.2% [33.2, 45.6] (n = 467) | 9.6% [6.5, 14.0] (n = 467) |  |
| mech_power_converter | Mech | MODERATE | 19 | 188 | 158 | 43.7% [33.8, 54.1] (n = 158) | 49.5% [40.2, 58.8] (n = 188) | 33.5% [24.2, 44.3] (n = 158) | 3.8% [1.3, 10.6] (n = 158) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 182 | 142 | 43.7% [33.0, 54.9] (n = 142) | 55.5% [45.5, 65.0] (n = 182) | 33.1% [23.3, 44.7] (n = 142) | 15.5% [8.9, 25.7] (n = 142) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 192 | 152 | 42.8% [32.4, 53.8] (n = 152) | 59.9% [50.1, 69.0] (n = 192) | 98.7% [92.9, 99.8] (n = 152) | 13.8% [8.0, 22.9] (n = 152) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 141 | 42.6% [31.7, 54.2] (n = 141) | 46.4% [36.2, 56.8] (n = 166) | 97.2% [90.2, 99.2] (n = 141) | 29.1% [19.9, 40.4] (n = 141) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 168 | 146 | 42.5% [31.8, 53.9] (n = 146) | 45.8% [35.6, 56.4] (n = 168) | 30.1% [20.8, 41.4] (n = 146) | 9.6% [4.7, 18.5] (n = 146) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 176 | 144 | 42.4% [31.7, 53.7] (n = 144) | 40.9% [31.4, 51.1] (n = 176) | 27.8% [18.8, 39.0] (n = 144) | 8.3% [3.9, 17.0] (n = 144) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 610 | 518 | 42.1% [36.3, 48.1] (n = 518) | 44.1% [38.9, 49.4] (n = 610) | 88.2% [83.6, 91.7] (n = 518) | 14.5% [10.8, 19.2] (n = 518) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 186 | 164 | 42.1% [32.0, 52.8] (n = 164) | 51.1% [41.1, 60.9] (n = 186) | 98.8% [93.4, 99.8] (n = 164) | 15.2% [9.1, 24.4] (n = 164) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 141 | 41.8% [31.1, 53.5] (n = 141) | 50.6% [40.5, 60.6] (n = 180) | 98.6% [92.4, 99.7] (n = 141) | 29.1% [19.8, 40.5] (n = 141) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 156 | 123 | 41.5% [30.2, 53.7] (n = 123) | 40.4% [30.3, 51.4] (n = 156) | 96.7% [88.9, 99.1] (n = 123) | 37.4% [26.6, 49.6] (n = 123) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 176 | 152 | 41.4% [31.1, 52.6] (n = 152) | 51.1% [41.0, 61.2] (n = 176) | 75.0% [64.2, 83.4] (n = 152) | 13.8% [7.9, 23.2] (n = 152) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 182 | 158 | 41.1% [31.1, 51.9] (n = 158) | 48.9% [39.0, 58.8] (n = 182) | 88.6% [79.7, 93.9] (n = 158) | 22.2% [14.5, 32.2] (n = 158) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 204 | 166 | 41.0% [31.4, 51.3] (n = 166) | 51.0% [41.8, 60.1] (n = 204) | 21.7% [14.1, 31.8] (n = 166) | 3.0% [1.0, 8.8] (n = 166) |  |
| mech_sentry_turret | Mech | MODERATE | 19 | 544 | 463 | 40.8% [34.7, 47.2] (n = 463) | 45.4% [39.9, 51.1] (n = 544) | 30.9% [25.2, 37.2] (n = 463) | 11.9% [8.4, 16.6] (n = 463) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 182 | 145 | 40.7% [30.5, 51.8] (n = 145) | 51.1% [41.3, 60.9] (n = 182) | 35.2% [25.5, 46.3] (n = 145) | 1.4% [0.2, 7.4] (n = 145) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 194 | 150 | 40.7% [30.3, 51.9] (n = 150) | 50.5% [40.8, 60.2] (n = 194) | 11.3% [6.0, 20.3] (n = 150) | 2.7% [0.7, 9.2] (n = 150) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 192 | 155 | 40.6% [30.5, 51.6] (n = 155) | 47.4% [38.0, 56.9] (n = 192) | 88.4% [79.4, 93.8] (n = 155) | 26.1% [17.6, 37.0] (n = 153) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 146 | 40.4% [30.1, 51.6] (n = 146) | 50.5% [40.9, 60.1] (n = 192) | 100.0% [97.4, 100.0] (n = 146) | 29.5% [20.4, 40.5] (n = 146) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 518 | 426 | 40.4% [34.1, 46.9] (n = 426) | 42.5% [36.9, 48.3] (n = 518) | 70.2% [63.5, 76.1] (n = 426) | 12.9% [9.1, 17.9] (n = 426) |  |
| mage_chronomancer | Mage | STRONG | 17 | 178 | 149 | 40.3% [30.0, 51.4] (n = 149) | 44.9% [35.2, 55.0] (n = 178) | 96.0% [88.8, 98.6] (n = 149) | 17.4% [10.6, 27.3] (n = 149) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 202 | 174 | 40.2% [30.6, 50.7] (n = 174) | 57.9% [48.4, 66.9] (n = 202) | 32.2% [23.4, 42.5] (n = 174) | 13.8% [8.1, 22.6] (n = 174) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 198 | 170 | 40.0% [30.3, 50.5] (n = 170) | 53.5% [44.0, 62.9] (n = 198) | 9.4% [4.8, 17.5] (n = 170) | 1.8% [0.5, 6.6] (n = 170) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 168 | 130 | 40.0% [29.0, 52.1] (n = 130) | 42.9% [32.9, 53.4] (n = 168) | 33.8% [23.5, 46.0] (n = 130) | 6.2% [2.4, 14.8] (n = 130) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 202 | 168 | 39.3% [29.5, 50.0] (n = 168) | 48.0% [38.7, 57.5] (n = 202) | 95.2% [88.5, 98.1] (n = 168) | 12.5% [6.9, 21.5] (n = 160) |  |
| undead_wraith | Undead | MODERATE | 19 | 170 | 135 | 39.3% [28.5, 51.2] (n = 135) | 45.3% [35.2, 55.8] (n = 170) | 43.0% [31.9, 54.8] (n = 135) | 7.4% [3.2, 16.2] (n = 135) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 220 | 177 | 39.0% [29.6, 49.2] (n = 177) | 52.3% [43.3, 61.1] (n = 220) | 37.3% [28.0, 47.6] (n = 177) | 4.0% [1.5, 10.0] (n = 177) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 182 | 154 | 39.0% [28.8, 50.2] (n = 154) | 51.6% [42.0, 61.2] (n = 182) | 28.6% [19.8, 39.3] (n = 154) | 7.1% [3.3, 14.9] (n = 154) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 129 | 38.8% [28.0, 50.7] (n = 129) | 52.9% [42.4, 63.2] (n = 170) | 17.1% [9.8, 28.0] (n = 129) | 4.7% [1.6, 12.8] (n = 129) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 178 | 151 | 38.4% [28.5, 49.4] (n = 151) | 42.7% [33.0, 53.0] (n = 178) | 100.0% [97.5, 100.0] (n = 151) | 12.2% [6.7, 21.3] (n = 147) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 164 | 136 | 38.2% [27.7, 49.9] (n = 136) | 47.0% [36.7, 57.5] (n = 164) | 98.5% [92.1, 99.7] (n = 136) | 13.2% [7.3, 22.9] (n = 136) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 176 | 137 | 38.0% [27.4, 49.8] (n = 137) | 54.5% [44.2, 64.5] (n = 176) | 26.3% [17.3, 37.8] (n = 137) | 8.8% [4.1, 17.8] (n = 137) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 156 | 132 | 37.9% [27.3, 49.8] (n = 132) | 57.7% [46.9, 67.8] (n = 156) | 27.3% [18.0, 39.1] (n = 132) | 3.1% [0.8, 10.6] (n = 130) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 166 | 144 | 37.5% [27.2, 49.1] (n = 144) | 46.4% [36.2, 56.8] (n = 166) | 38.9% [28.5, 50.4] (n = 144) | 4.2% [1.4, 11.6] (n = 144) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 150 | 37.3% [27.3, 48.6] (n = 150) | 44.9% [35.6, 54.6] (n = 196) | 100.0% [97.5, 100.0] (n = 150) | 18.0% [11.0, 28.1] (n = 150) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 184 | 146 | 37.0% [26.9, 48.4] (n = 146) | 46.7% [37.0, 56.8] (n = 184) | 22.6% [14.6, 33.4] (n = 146) | 2.8% [0.8, 9.6] (n = 144) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 162 | 126 | 36.5% [25.6, 49.0] (n = 126) | 39.5% [29.8, 50.1] (n = 162) | 98.4% [91.5, 99.7] (n = 126) | 15.9% [8.9, 26.7] (n = 126) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 158 | 118 | 36.4% [25.8, 48.6] (n = 118) | 45.6% [35.3, 56.2] (n = 158) | 100.0% [96.8, 100.0] (n = 118) | 28.0% [18.5, 39.8] (n = 118) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 134 | 35.8% [25.3, 47.9] (n = 134) | 53.6% [43.2, 63.6] (n = 168) | 100.0% [97.2, 100.0] (n = 134) | 4.7% [1.6, 12.9] (n = 128) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 184 | 160 | 34.4% [24.9, 45.2] (n = 160) | 42.9% [33.4, 53.1] (n = 184) | 17.5% [10.7, 27.3] (n = 160) | 3.8% [1.3, 10.5] (n = 160) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 626 | 535 | 34.2% [28.9, 39.9] (n = 535) | 41.2% [36.1, 46.5] (n = 626) | 100.0% [99.3, 100.0] (n = 535) | 13.6% [10.1, 18.1] (n = 535) | low |
| celestial_radiant_archon | Celestial | STRONG | 17 | 188 | 154 | 33.1% [23.7, 44.1] (n = 154) | 45.7% [36.2, 55.6] (n = 188) | 100.0% [97.6, 100.0] (n = 154) | 16.9% [10.3, 26.5] (n = 154) | low |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 174 | 139 | 32.4% [22.7, 43.8] (n = 139) | 43.7% [34.0, 53.9] (n = 174) | 95.7% [88.1, 98.5] (n = 139) | 30.7% [21.1, 42.2] (n = 137) | low |
| mech_colossus_zero | Mech | EXCEPTIONAL | 15 | 176 | 145 | 30.3% [21.3, 41.2] (n = 145) | 50.0% [40.2, 59.8] (n = 176) | 97.9% [92.4, 99.5] (n = 145) | 21.4% [13.7, 31.7] (n = 145) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 162 | 137 | 29.2% [19.9, 40.7] (n = 137) | 57.4% [46.7, 67.4] (n = 162) | 36.5% [26.0, 48.4] (n = 137) | 12.4% [6.6, 22.1] (n = 137) | low |
| mech_siege_frame | Mech | STRONG | 17 | 532 | 429 | 29.1% [23.6, 35.3] (n = 429) | 40.8% [35.2, 46.6] (n = 532) | 68.8% [62.4, 74.5] (n = 429) | 13.1% [9.2, 18.2] (n = 429) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 158 | 27.2% [18.7, 37.9] (n = 158) | 45.4% [36.0, 55.1] (n = 196) | 100.0% [97.6, 100.0] (n = 158) | 24.1% [16.1, 34.4] (n = 158) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 590 | 495 | 26.5% [21.4, 32.2] (n = 495) | 42.7% [37.4, 48.2] (n = 590) | 91.9% [87.9, 94.7] (n = 495) | 7.1% [4.5, 10.9] (n = 480) | low |
| mage_alchemist | Mage | STRONG | 18 | 184 | 145 | 25.5% [17.0, 36.4] (n = 145) | 48.4% [38.8, 58.1] (n = 184) | 92.4% [84.3, 96.5] (n = 145) | 13.1% [7.2, 22.6] (n = 145) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 174 | 141 | 24.8% [16.4, 35.8] (n = 141) | 44.8% [34.9, 55.2] (n = 174) | 38.3% [28.0, 49.8] (n = 141) | 2.8% [0.8, 9.8] (n = 141) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 166 | 134 | 20.9% [13.0, 31.8] (n = 134) | 37.3% [27.8, 48.0] (n = 166) | 98.5% [92.0, 99.7] (n = 134) | 20.9% [13.0, 31.8] (n = 134) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 178 | 143 | 16.1% [9.4, 26.1] (n = 143) | 35.4% [26.6, 45.3] (n = 178) | 22.4% [14.3, 33.3] (n = 143) | 8.4% [3.9, 17.1] (n = 143) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 163 | 15.3% [9.2, 24.6] (n = 163) | 37.5% [28.6, 47.4] (n = 192) | 100.0% [97.7, 100.0] (n = 163) | 7.4% [3.4, 15.4] (n = 149) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1012 | 58.2% [54.0, 62.3] (n = 1012) | 18.3% [15.2, 21.9] (n = 1010) |
| beast-feral-rage | Beast | 80 | 72.5% [57.2, 83.9] (n = 80) | 22.5% [12.3, 37.5] (n = 80) |
| beast-pack-call | Beast | 94 | 63.8% [49.8, 75.8] (n = 94) | 19.1% [10.4, 32.6] (n = 94) |
| beast-savage-bite | Beast | 82 | 63.4% [48.1, 76.4] (n = 82) | 20.7% [11.2, 35.1] (n = 82) |
| celestial-divine-blessing | Celestial | 87 | 73.6% [59.1, 84.3] (n = 87) | 23.0% [13.3, 36.8] (n = 87) |
| celestial-last-light | Celestial | 58 | 63.8% [46.0, 78.5] (n = 58) | 19.0% [8.9, 35.9] (n = 58) |
| celestial-purify | Celestial | 249 | 56.6% [47.9, 64.9] (n = 249) | 14.1% [9.1, 21.0] (n = 249) |
| demon-blood-pact | Demon | 85 | 71.8% [56.9, 83.0] (n = 85) | 23.5% [13.3, 38.1] (n = 85) |
| demon-damnation | Demon | 90 | 58.9% [44.5, 71.9] (n = 90) | 16.3% [8.4, 29.3] (n = 86) |
| demon-hex-of-ruin | Demon | 89 | 83.1% [70.0, 91.3] (n = 89) | 28.1% [17.2, 42.4] (n = 89) |
| dragon-dragonfire | Dragon | 254 | 57.5% [48.8, 65.8] (n = 254) | 22.4% [16.2, 30.3] (n = 254) |
| dragon-dragonscale | Dragon | 80 | 72.5% [57.6, 83.7] (n = 80) | 32.5% [20.0, 48.2] (n = 80) |
| dragon-tyrants-roar | Dragon | 101 | 67.3% [53.9, 78.4] (n = 101) | 15.8% [8.2, 28.3] (n = 101) |
| flame-blade | universal | 999 | 65.0% [60.6, 69.0] (n = 999) | 24.0% [20.5, 27.9] (n = 999) |
| iron-fortress | universal | 979 | 68.6% [64.5, 72.5] (n = 979) | 23.6% [20.2, 27.4] (n = 979) |
| knight-aegis | Knight | 75 | 62.7% [46.7, 76.3] (n = 75) | 16.9% [8.0, 32.3] (n = 71) |
| knight-hold-the-line | Knight | 88 | 71.6% [57.2, 82.6] (n = 88) | 8.1% [3.1, 19.5] (n = 86) |
| knight-rally-banner | Knight | 81 | 70.4% [55.1, 82.2] (n = 81) | 27.2% [16.1, 42.0] (n = 81) |
| lightning-dash | universal | 678 | 68.0% [62.9, 72.7] (n = 678) | 21.4% [17.5, 25.9] (n = 678) |
| mage-arcane-surge | Mage | 108 | 65.7% [52.5, 76.9] (n = 108) | 28.7% [18.4, 41.8] (n = 108) |
| mage-counterspell | Mage | 55 | 49.1% [32.3, 66.1] (n = 55) | 14.5% [6.2, 30.4] (n = 55) |
| mage-transmutation | Mage | 58 | 34.5% [20.4, 52.0] (n = 58) | 15.5% [6.7, 31.9] (n = 58) |
| mech-adaptive-shift | Mech | 223 | 43.0% [34.1, 52.5] (n = 223) | 18.8% [12.6, 27.2] (n = 223) |
| mech-countermeasure | Mech | 97 | 50.5% [37.2, 63.7] (n = 97) | 25.8% [16.0, 38.8] (n = 97) |
| mech-overclock | Mech | 78 | 53.8% [38.6, 68.4] (n = 78) | 9.0% [3.5, 21.3] (n = 78) |
| mirror-curse | universal | 706 | 43.2% [38.3, 48.2] (n = 706) | 9.1% [6.6, 12.4] (n = 704) |
| ninja-assassins-mark | Ninja | 66 | 63.6% [47.2, 77.4] (n = 66) | 22.7% [11.9, 39.0] (n = 66) |
| ninja-shadow-feint | Ninja | 73 | 50.7% [35.4, 65.8] (n = 73) | 35.6% [22.2, 51.8] (n = 73) |
| ninja-smoke-screen | Ninja | 66 | 72.7% [55.8, 84.9] (n = 66) | 31.8% [19.2, 47.9] (n = 66) |
| pirate-broadside | Pirate | 77 | 67.5% [51.9, 80.1] (n = 77) | 18.2% [9.1, 33.0] (n = 77) |
| pirate-plunder | Pirate | 72 | 63.9% [47.6, 77.5] (n = 72) | 37.5% [23.8, 53.6] (n = 72) |
| pirate-victory-rum | Pirate | 54 | 70.4% [52.4, 83.7] (n = 54) | 14.8% [6.3, 30.9] (n = 54) |
| samurai-focused-strike | Samurai | 68 | 70.6% [53.8, 83.2] (n = 68) | 19.1% [9.5, 34.7] (n = 68) |
| samurai-perfect-parry | Samurai | 76 | 71.1% [55.2, 83.0] (n = 76) | 23.7% [13.0, 39.2] (n = 76) |
| samurai-unwavering-blade | Samurai | 74 | 62.2% [46.1, 75.9] (n = 74) | 20.6% [10.3, 36.8] (n = 68) |
| spell-shield | universal | 1027 | 46.6% [42.6, 50.8] (n = 1027) | 4.1% [2.7, 6.1] (n = 1007) |
| spirit-mind-fog | Spirit | 195 | 66.7% [57.0, 75.1] (n = 195) | 29.2% [21.1, 38.9] (n = 195) |
| spirit-phantom-ward | Spirit | 56 | 53.6% [35.8, 70.5] (n = 56) | 5.8% [1.5, 19.6] (n = 52) |
| spirit-spirit-silence | Spirit | 67 | 53.7% [37.9, 68.9] (n = 67) | 30.5% [17.0, 48.5] (n = 59) |
| time-snare | universal | 677 | 64.8% [59.7, 69.7] (n = 677) | 20.5% [16.7, 25.0] (n = 677) |
| undead-deathless | Undead | 92 | 68.5% [54.3, 79.9] (n = 92) | 17.8% [9.5, 30.7] (n = 90) |
| undead-grave-chill | Undead | 71 | 67.6% [51.5, 80.4] (n = 71) | 16.9% [8.3, 31.4] (n = 71) |
| undead-raise-the-fallen | Undead | 89 | 68.5% [54.3, 80.0] (n = 89) | 21.3% [12.2, 34.6] (n = 89) |
| weakening-curse | universal | 688 | 64.1% [59.0, 68.9] (n = 688) | 21.0% [17.1, 25.5] (n = 686) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16020 |
| Duels per set | 3: 1276 (31.9%); 4: 1428 (35.7%); 5: 1296 (32.4%) |
| Seat 1 wins the set | 50.1% [49.8, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16020) |
| Initial marker holder wins the set | 50.5% [50.2, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.5, 50.8] (n = 16020) |
| Tie-breaks | FINAL_SPEED: 893 (5.6%); NONE: 14915 (93.1%); PRIORITY_MARKER: 212 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2970 | 2514 | 51.4% [48.6, 54.2] (n = 2514) |
| Celestial | 14602 | 5298 | 4353 | 57.0% [55.1, 58.9] (n = 4353) |
| Demon | 8428 | 2462 | 1937 | 41.9% [39.0, 44.9] (n = 1937) |
| Dragon | 14370 | 4400 | 3537 | 47.8% [45.5, 50.1] (n = 3537) |
| Knight | 8060 | 2554 | 2052 | 54.2% [51.3, 57.0] (n = 2052) |
| Mage | 7682 | 2328 | 1835 | 43.7% [40.4, 46.9] (n = 1835) |
| Mech | 13450 | 4270 | 3180 | 45.5% [43.2, 47.8] (n = 3180) |
| Ninja | 8206 | 2884 | 2323 | 49.5% [46.6, 52.4] (n = 2323) |
| Pirate | 7680 | 2540 | 2033 | 47.1% [44.1, 50.1] (n = 2033) |
| Samurai | 8100 | 2916 | 2275 | 47.8% [44.9, 50.8] (n = 2275) |
| Spirit | 13498 | 4844 | 4018 | 54.0% [51.9, 56.0] (n = 4018) |
| Undead | 7694 | 2534 | 1983 | 51.5% [48.4, 54.6] (n = 1983) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 660 | 20.2% [16.4, 24.6] (n = 660) |
| 2+1+1+1 | 1784 | 32.5% [29.8, 35.2] (n = 1784) |
| 2+2+1 | 1392 | 49.1% [45.8, 52.5] (n = 1392) |
| 3+1+1 | 650 | 51.5% [46.5, 56.6] (n = 650) |
| 3+2 | 2594 | 63.3% [61.1, 65.4] (n = 2594) |
| 4+1 | 848 | 65.7% [61.3, 69.8] (n = 848) |
| 5 | 72 | 97.2% [90.6, 99.2] (n = 72) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4014 |
| partnership qualifies | 1770 |
| two factions with two fighters, not partners | 2216 |

| Deck archetype | Set win rate |
|---|---|
| duo | 75.9% [73.2, 78.5] (n = 1604) |
| pair-duo | 52.7% [49.7, 55.6] (n = 1638) |
| quad | 44.3% [41.3, 47.4] (n = 1610) |
| random | 27.3% [24.6, 30.1] (n = 1594) |
| ready | 49.5% [46.4, 52.7] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32040 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11466 | 35.8% | 11317 | 39 | 110 | 51.2% [50.2, 52.3] (n = 11466) |
| tier II | 10414 | 32.5% | 10373 | 41 | 0 | 62.7% [61.6, 63.7] (n = 10414) |
| tier III | 266 | 0.8% | 264 | 2 | 0 | 79.3% [73.6, 84.1] (n = 266) |
| partnership | 6536 | 20.4% | 6506 | 26 | 4 | 66.7% [65.1, 68.3] (n = 6536) |
| pair same-faction | 5080 | 15.9% | 5064 | 12 | 4 | 64.4% [62.7, 66.0] (n = 5080) |
| pair cross-faction | 6417 | 20.0% | 6391 | 12 | 14 | 60.2% [58.7, 61.6] (n = 6417) |
| chain 1-faction | 1254 | 3.9% | 1252 | 2 | 0 | 78.0% [74.7, 81.0] (n = 1254) |
| chain 2-faction | 250 | 0.8% | 250 | 0 | 0 | 75.6% [67.6, 82.2] (n = 250) |
| chain 3-faction | 16 | 0.0% | 16 | 0 | 0 | 75.0% [40.9, 92.9] (n = 16) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11497 / 1520 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 264 (17.4%); pair same-faction: 1254 (82.5%) |
| Most selected synergies | celestial-host-i (1835), spirit-veil-i (1702), celestial-host-ii (1385), dragon-roost-i (1263), mech-assembly-i (1140), spirit-veil-ii (1026), beast-wild-pack-ii (1004), dragon-roost-ii (981) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7478 (23.3%); 1: 11999 (37.5%); 2: 7989 (24.9%); 3: 4574 (14.3%) |
| Duel win rate with 0 synergies | 29.9% [28.6, 31.2] (n = 7478) |
| Duel win rate with 1 synergies | 45.7% [44.7, 46.7] (n = 11999) |
| Duel win rate with 2 synergies | 64.0% [62.7, 65.3] (n = 7989) |
| Duel win rate with 3 synergies | 69.8% [67.9, 71.6] (n = 4574) |
| Applied effects on a fighter | mean 3.00, sd 1.44 |
| Own sources with an applied effect | mean 2.27, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 27.4% [26.7, 28.1] (n = 24562) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 18; magic card: 18; own ability: 18; own magic: 18 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 228 (1.4%); no counter: 5602 (35.0%); one side's counter bonus applied: 10190 (63.6%) |
| The sole counter bonus wins the duel | 78.2% [77.1, 79.3] (n = 10190) |
| Counter cycle | normal: 16020 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.9% [49.5, 50.4] (n = 32040) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 22.7% [21.9, 23.5] (n = 15982) |
| Suppressed committed magic | armor-shatter: 18; flame-blade: 4; lightning-dash: 2; mirror-curse: 16; time-snare: 16; weakening-curse: 12 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1628 | 48.6% [45.4, 51.8] (n = 1628) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 2 | 100.0% [34.2, 100.0] (n = 2) |
| beast-savage-bite | 2 | 0.0% [0.0, 65.8] (n = 2) |
| celestial-divine-blessing | 2 | 100.0% [34.2, 100.0] (n = 2) |
| celestial-last-light | 2 | 0.0% [0.0, 65.8] (n = 2) |
| celestial-purify | 4 | 50.0% [9.4, 90.6] (n = 4) |
| demon-blood-pact | 2 | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | 6 | 100.0% [61.0, 100.0] (n = 6) |
| dragon-dragonscale | 4 | 0.0% [0.0, 49.0] (n = 4) |
| dragon-tyrants-roar | 2 | 100.0% [34.2, 100.0] (n = 2) |
| flame-blade | 3096 | 57.7% [55.6, 59.7] (n = 3096) |
| iron-fortress | 3072 | 52.5% [50.4, 54.7] (n = 3072) |
| knight-aegis | 8 | 100.0% [67.6, 100.0] (n = 8) |
| knight-rally-banner | 8 | 100.0% [67.6, 100.0] (n = 8) |
| lightning-dash | 1604 | 56.1% [52.8, 59.4] (n = 1604) |
| mage-arcane-surge | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mage-counterspell | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mech-adaptive-shift | 10 | 30.0% [8.6, 66.2] (n = 10) |
| mech-countermeasure | 10 | 50.0% [19.1, 80.9] (n = 10) |
| mirror-curse | 1646 | 35.8% [32.8, 38.9] (n = 1646) |
| ninja-assassins-mark | 6 | 66.7% [20.8, 93.9] (n = 6) |
| ninja-shadow-feint | 10 | 60.0% [23.1, 88.2] (n = 10) |
| ninja-smoke-screen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-broadside | 4 | 0.0% [0.0, 49.0] (n = 4) |
| pirate-plunder | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-victory-rum | 4 | 50.0% [9.4, 90.6] (n = 4) |
| samurai-focused-strike | 2 | 100.0% [34.2, 100.0] (n = 2) |
| samurai-perfect-parry | 2 | 100.0% [34.2, 100.0] (n = 2) |
| spell-shield | 1626 | 39.6% [36.6, 42.7] (n = 1626) |
| spirit-mind-fog | 6 | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spirit-spirit-silence | 2 | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | 1568 | 49.6% [46.4, 52.9] (n = 1568) |
| undead-deathless | 4 | 50.0% [9.4, 90.6] (n = 4) |
| undead-grave-chill | 6 | 100.0% [61.0, 100.0] (n = 6) |
| undead-raise-the-fallen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | 1618 | 49.1% [45.8, 52.3] (n = 1618) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3059 (19.1%); chaotic-battlefield: 3222 (20.1%); heavy-fog: 3242 (20.2%); knights-kingdom: 3217 (20.1%); wind-festival: 3280 (20.5%) |
| Chosen by the previous loser | blood-moon: 2293; chaotic-battlefield: 2416; heavy-fog: 2396; knights-kingdom: 2449; wind-festival: 2466 |
| The chooser wins the duel | 45.8% [44.5, 47.1] (n = 12020) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.47, sd 4.53; max 60 |
| Loser's power | mean 31.73, sd 4.04 |
| Margin | mean 4.74, sd 3.64; max 25 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.6% [50.3, 50.9] (n = 26421) |
| strength MODERATE | 46.9% [45.5, 48.4] (n = 5319) |
| strength STRONG | 48.1% [40.6, 55.7] (n = 285) |
| strength EXCEPTIONAL | 53.3% [23.5, 80.9] (n = 15) |
| stat total 16 | 53.3% [23.5, 80.9] (n = 15) |
| stat total 17 | 34.2% [17.5, 56.0] (n = 38) |
| stat total 18 | 50.2% [42.1, 58.3] (n = 247) |
| stat total 19 | 43.9% [41.7, 46.2] (n = 2694) |
| stat total 20 | 50.0% [47.6, 52.5] (n = 2625) |
| stat total 21 | 50.8% [50.3, 51.3] (n = 21635) |
| stat total 22 | 49.8% [48.2, 51.4] (n = 4786) |
| submitted stance ATTACK | 47.7% [46.7, 48.6] (n = 12432) |
| submitted stance DEFENSE | 53.6% [52.5, 54.7] (n = 10085) |
| submitted stance SPEED | 49.2% [48.0, 50.4] (n = 9523) |
| Own ability decisive (all fighters) | 10.4% [10.0, 10.9] (n = 32022) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_banner_bearer | Knight | STRONG | 17 | 12 | 2 | 100.0% [34.2, 100.0] (n = 2) | 33.3% [9.7, 70.0] (n = 12) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 8 | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [67.6, 100.0] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 30 | 12 | 91.7% [66.1, 98.4] (n = 12) | 76.7% [52.6, 90.7] (n = 30) | 100.0% [75.8, 100.0] (n = 12) | 58.3% [26.3, 84.6] (n = 12) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 30 | 14 | 85.7% [48.7, 97.4] (n = 14) | 53.3% [30.1, 75.2] (n = 30) | 100.0% [78.5, 100.0] (n = 14) | 71.4% [35.9, 91.8] (n = 14) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 34 | 14 | 85.7% [48.7, 97.4] (n = 14) | 58.8% [36.0, 78.4] (n = 34) | 100.0% [78.5, 100.0] (n = 14) | 71.4% [35.9, 91.8] (n = 14) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 120 | 64 | 81.3% [65.7, 90.8] (n = 64) | 59.2% [46.6, 70.6] (n = 120) | 100.0% [94.3, 100.0] (n = 64) | 46.9% [31.3, 63.1] (n = 64) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 36 | 10 | 80.0% [37.5, 96.4] (n = 10) | 55.6% [33.7, 75.4] (n = 36) | 100.0% [72.2, 100.0] (n = 10) | 60.0% [23.1, 88.2] (n = 10) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 112 | 61 | 75.4% [58.3, 87.0] (n = 61) | 59.8% [46.9, 71.5] (n = 112) | 73.8% [56.2, 86.1] (n = 61) | 24.6% [12.9, 41.9] (n = 61) |  |
| mage_storm_caller | Mage | STRONG | 18 | 24 | 14 | 71.4% [35.9, 91.8] (n = 14) | 66.7% [39.1, 86.2] (n = 24) | 100.0% [78.5, 100.0] (n = 14) | 28.6% [8.2, 64.1] (n = 14) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 110 | 29 | 69.0% [43.9, 86.3] (n = 29) | 43.6% [31.6, 56.5] (n = 110) | 100.0% [88.3, 100.0] (n = 29) | 22.2% [7.9, 48.8] (n = 27) |  |
| undead_ghoul | Undead | MODERATE | 19 | 104 | 51 | 68.6% [49.3, 83.1] (n = 51) | 51.0% [37.9, 63.9] (n = 104) | 100.0% [93.0, 100.0] (n = 51) | 23.5% [11.3, 42.7] (n = 51) |  |
| spirit_moon_hare | Spirit | MODERATE | 20 | 212 | 192 | 67.2% [57.2, 75.8] (n = 192) | 54.2% [45.1, 63.1] (n = 212) | 100.0% [98.0, 100.0] (n = 192) | 30.2% [22.1, 39.7] (n = 192) | high |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 8 | 3 | 66.7% [17.3, 95.0] (n = 3) | 62.5% [25.8, 88.9] (n = 8) | 100.0% [43.9, 100.0] (n = 3) | 0.0% [0.0, 56.1] (n = 3) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 248 | 126 | 66.7% [54.8, 76.8] (n = 126) | 55.2% [46.9, 63.3] (n = 248) | 63.5% [51.0, 74.4] (n = 126) | 25.4% [16.2, 37.5] (n = 126) |  |
| mage_alchemist | Mage | STRONG | 18 | 24 | 6 | 66.7% [20.8, 93.9] (n = 6) | 58.3% [31.9, 80.7] (n = 24) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| mech_assimilator | Mech | STRONG | 18 | 20 | 6 | 66.7% [20.8, 93.9] (n = 6) | 60.0% [31.3, 83.2] (n = 20) | 33.3% [6.1, 79.2] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 370 | 351 | 65.0% [57.7, 71.5] (n = 351) | 58.1% [51.0, 64.9] (n = 370) | 93.2% [88.4, 96.0] (n = 351) | 18.8% [13.9, 25.0] (n = 351) | high |
| beast_cave_bear | Beast | WEAK | 21 | 392 | 384 | 64.3% [57.5, 70.6] (n = 384) | 59.4% [52.6, 65.9] (n = 392) | 100.0% [99.0, 100.0] (n = 384) | 19.3% [14.4, 25.3] (n = 384) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 384 | 337 | 64.1% [56.8, 70.8] (n = 337) | 57.6% [50.8, 64.1] (n = 384) | 100.0% [98.9, 100.0] (n = 337) | 16.6% [11.9, 22.8] (n = 337) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1010 | 866 | 63.4% [59.0, 67.6] (n = 866) | 53.5% [49.4, 57.4] (n = 1010) | 34.8% [30.4, 39.4] (n = 866) | 22.6% [19.0, 26.8] (n = 866) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 390 | 388 | 63.1% [56.4, 69.4] (n = 388) | 53.3% [46.7, 59.9] (n = 390) | 38.1% [31.6, 45.2] (n = 388) | 7.5% [4.6, 12.0] (n = 388) | high |
| celestial_halo_guard | Celestial | WEAK | 22 | 1630 | 1628 | 63.0% [59.9, 65.9] (n = 1628) | 54.4% [51.4, 57.4] (n = 1630) | 35.4% [32.1, 38.8] (n = 1628) | 8.7% [7.0, 10.7] (n = 1628) | high |
| celestial_choir_herald | Celestial | WEAK | 21 | 372 | 271 | 61.3% [53.1, 68.8] (n = 271) | 47.6% [40.7, 54.5] (n = 372) | 86.0% [79.1, 90.9] (n = 271) | 16.6% [11.5, 23.5] (n = 271) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 392 | 358 | 60.9% [53.6, 67.7] (n = 358) | 52.0% [45.3, 58.8] (n = 392) | 27.9% [21.8, 35.0] (n = 358) | 3.9% [1.9, 7.9] (n = 358) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 120 | 65 | 60.0% [43.9, 74.2] (n = 65) | 50.8% [38.8, 62.8] (n = 120) | 60.0% [43.0, 74.9] (n = 65) | 29.2% [17.0, 45.5] (n = 65) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 22 | 5 | 60.0% [16.0, 92.2] (n = 5) | 54.5% [28.0, 78.7] (n = 22) | 100.0% [56.6, 100.0] (n = 5) | 60.0% [16.0, 92.2] (n = 5) |  |
| mage_star_sage | Mage | MODERATE | 20 | 212 | 148 | 59.5% [48.4, 69.6] (n = 148) | 53.3% [44.3, 62.1] (n = 212) | 58.1% [47.0, 68.4] (n = 148) | 15.5% [9.2, 25.0] (n = 148) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 110 | 58 | 58.6% [41.2, 74.1] (n = 58) | 55.5% [42.5, 67.7] (n = 110) | 96.6% [82.8, 99.4] (n = 58) | 27.6% [15.2, 44.8] (n = 58) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 340 | 338 | 58.0% [50.6, 65.0] (n = 338) | 57.6% [50.4, 64.6] (n = 340) | 93.5% [88.7, 96.3] (n = 338) | 18.6% [13.6, 25.0] (n = 338) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1080 | 918 | 58.0% [53.5, 62.2] (n = 918) | 51.3% [47.4, 55.2] (n = 1080) | 30.9% [27.0, 35.2] (n = 918) | 8.5% [6.3, 11.4] (n = 918) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 94 | 88 | 56.8% [42.5, 70.0] (n = 88) | 61.7% [47.7, 74.0] (n = 94) | 100.0% [95.8, 100.0] (n = 88) | 15.9% [7.9, 29.4] (n = 88) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 202 | 111 | 56.8% [44.2, 68.5] (n = 111) | 53.5% [44.1, 62.6] (n = 202) | 57.7% [44.6, 69.7] (n = 111) | 19.8% [11.5, 31.9] (n = 111) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 338 | 328 | 56.7% [49.1, 64.0] (n = 328) | 49.4% [42.1, 56.7] (n = 338) | 56.1% [48.5, 63.4] (n = 328) | 14.0% [9.6, 20.1] (n = 328) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 394 | 341 | 56.6% [49.2, 63.7] (n = 341) | 49.5% [42.8, 56.2] (n = 394) | 41.6% [34.7, 48.9] (n = 341) | 11.1% [7.4, 16.4] (n = 341) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 102 | 55 | 56.4% [38.9, 72.4] (n = 55) | 58.8% [45.4, 71.0] (n = 102) | 96.4% [82.0, 99.4] (n = 55) | 23.6% [12.1, 41.1] (n = 55) |  |
| undead_grave_digger | Undead | WEAK | 21 | 348 | 302 | 56.3% [48.3, 63.9] (n = 302) | 54.6% [47.4, 61.6] (n = 348) | 41.7% [34.2, 49.7] (n = 302) | 15.6% [10.6, 22.2] (n = 302) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 110 | 64 | 56.3% [39.4, 71.8] (n = 64) | 58.2% [45.3, 70.1] (n = 110) | 48.4% [32.4, 64.9] (n = 64) | 25.0% [13.3, 42.1] (n = 64) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 220 | 115 | 55.7% [42.8, 67.8] (n = 115) | 50.0% [40.9, 59.1] (n = 220) | 39.1% [27.8, 51.8] (n = 115) | 12.2% [6.2, 22.5] (n = 115) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 108 | 54 | 55.6% [37.3, 72.4] (n = 54) | 55.6% [42.4, 68.0] (n = 108) | 0.0% [0.0, 6.6] (n = 54) | 0.0% [0.0, 6.6] (n = 54) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 106 | 58 | 55.2% [37.5, 71.6] (n = 58) | 50.9% [37.9, 63.9] (n = 106) | 96.6% [82.8, 99.4] (n = 58) | 6.9% [1.9, 22.0] (n = 58) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 432 | 254 | 54.7% [46.0, 63.1] (n = 254) | 49.8% [43.5, 56.1] (n = 432) | 54.7% [46.1, 63.0] (n = 254) | 27.6% [20.6, 35.8] (n = 254) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 362 | 236 | 54.7% [45.8, 63.3] (n = 236) | 47.2% [40.3, 54.3] (n = 362) | 49.2% [40.2, 58.1] (n = 236) | 6.4% [3.2, 12.1] (n = 236) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 38 | 22 | 54.5% [28.0, 78.7] (n = 22) | 47.4% [27.3, 68.3] (n = 38) | 100.0% [85.1, 100.0] (n = 22) | 18.2% [5.1, 47.7] (n = 22) |  |
| beast_wild_boar | Beast | WEAK | 21 | 370 | 362 | 54.1% [46.9, 61.3] (n = 362) | 53.5% [46.6, 60.3] (n = 370) | 19.9% [14.7, 26.3] (n = 362) | 6.6% [3.8, 11.2] (n = 362) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 388 | 360 | 53.9% [46.7, 60.9] (n = 360) | 51.5% [45.0, 58.1] (n = 388) | 43.9% [36.7, 51.3] (n = 360) | 10.3% [6.7, 15.5] (n = 360) |  |
| beast_silverback | Beast | MODERATE | 20 | 212 | 143 | 53.8% [42.4, 64.9] (n = 143) | 51.4% [42.1, 60.7] (n = 212) | 40.6% [30.0, 52.1] (n = 143) | 18.2% [10.9, 28.7] (n = 143) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 358 | 318 | 53.8% [46.1, 61.3] (n = 318) | 55.9% [48.9, 62.6] (n = 358) | 19.5% [14.0, 26.4] (n = 318) | 3.1% [1.4, 7.1] (n = 318) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 118 | 82 | 53.7% [39.1, 67.6] (n = 82) | 50.8% [38.6, 63.0] (n = 118) | 24.4% [13.8, 39.5] (n = 82) | 9.8% [3.8, 22.6] (n = 82) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 968 | 771 | 53.2% [48.3, 58.0] (n = 771) | 49.7% [45.6, 53.8] (n = 968) | 69.8% [65.0, 74.2] (n = 771) | 16.3% [13.0, 20.3] (n = 771) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 982 | 844 | 53.1% [48.5, 57.6] (n = 844) | 51.4% [47.3, 55.5] (n = 982) | 96.0% [93.6, 97.5] (n = 844) | 27.7% [23.8, 32.0] (n = 844) |  |
| knight_iron_charger | Knight | WEAK | 21 | 352 | 330 | 53.0% [45.7, 60.2] (n = 330) | 54.5% [47.5, 61.4] (n = 352) | 7.9% [4.7, 13.0] (n = 330) | 0.9% [0.2, 3.4] (n = 330) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 348 | 253 | 53.0% [44.5, 61.3] (n = 253) | 53.7% [46.5, 60.8] (n = 348) | 47.0% [38.5, 55.7] (n = 253) | 7.5% [4.1, 13.3] (n = 253) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 182 | 55 | 52.7% [35.7, 69.1] (n = 55) | 53.8% [44.0, 63.4] (n = 182) | 96.4% [82.0, 99.4] (n = 55) | 3.6% [0.6, 18.0] (n = 55) |  |
| undead_bone_archer | Undead | WEAK | 21 | 304 | 260 | 52.3% [43.8, 60.6] (n = 260) | 49.0% [41.4, 56.7] (n = 304) | 52.3% [43.8, 60.7] (n = 260) | 10.8% [6.7, 16.9] (n = 260) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 230 | 144 | 52.1% [40.5, 63.5] (n = 144) | 57.8% [48.9, 66.3] (n = 230) | 41.7% [31.0, 53.1] (n = 144) | 9.0% [4.4, 17.7] (n = 144) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 380 | 323 | 52.0% [44.4, 59.5] (n = 323) | 50.5% [43.5, 57.5] (n = 380) | 100.0% [98.8, 100.0] (n = 323) | 11.5% [7.5, 17.0] (n = 323) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 358 | 310 | 51.9% [44.3, 59.5] (n = 310) | 55.3% [48.2, 62.2] (n = 358) | 100.0% [98.8, 100.0] (n = 310) | 19.0% [13.7, 25.9] (n = 310) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 394 | 392 | 51.3% [44.5, 58.0] (n = 392) | 48.5% [41.9, 55.1] (n = 394) | 100.0% [99.0, 100.0] (n = 392) | 18.6% [13.7, 24.7] (n = 392) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1038 | 1038 | 51.3% [47.1, 55.4] (n = 1038) | 53.1% [49.0, 57.1] (n = 1038) | 1.7% [0.9, 3.3] (n = 1038) | 0.0% [0.0, 0.4] (n = 1038) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 398 | 365 | 51.2% [44.3, 58.1] (n = 365) | 47.0% [40.5, 53.6] (n = 398) | 42.5% [35.4, 49.9] (n = 365) | 11.0% [7.3, 16.1] (n = 365) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 260 | 168 | 51.2% [40.8, 61.5] (n = 168) | 53.1% [44.7, 61.3] (n = 260) | 100.0% [97.8, 100.0] (n = 168) | 3.1% [1.0, 9.1] (n = 160) |  |
| mech_steam_golem | Mech | WEAK | 21 | 370 | 368 | 51.1% [44.1, 58.1] (n = 368) | 56.2% [49.2, 62.9] (n = 370) | 9.8% [6.3, 14.9] (n = 368) | 1.1% [0.3, 3.9] (n = 368) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 194 | 104 | 51.0% [37.8, 64.0] (n = 104) | 53.6% [43.8, 63.1] (n = 194) | 78.8% [66.0, 87.7] (n = 104) | 19.2% [10.8, 31.9] (n = 104) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 410 | 318 | 50.6% [43.0, 58.2] (n = 318) | 55.6% [49.2, 61.9] (n = 410) | 56.0% [48.3, 63.4] (n = 318) | 7.2% [4.2, 12.3] (n = 318) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 16 | 8 | 50.0% [15.0, 85.0] (n = 8) | 37.5% [13.7, 69.4] (n = 16) | 75.0% [30.1, 95.4] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 42 | 24 | 50.0% [25.4, 74.6] (n = 24) | 52.4% [32.4, 71.7] (n = 42) | 41.7% [19.3, 68.1] (n = 24) | 33.3% [13.8, 60.9] (n = 24) |  |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 12 | 4 | 50.0% [9.4, 90.6] (n = 4) | 33.3% [9.7, 70.0] (n = 12) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1018 | 1016 | 49.7% [45.5, 54.0] (n = 1016) | 49.2% [45.2, 53.2] (n = 1018) | 38.2% [34.0, 42.6] (n = 1016) | 8.5% [6.4, 11.2] (n = 1016) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 386 | 336 | 49.7% [42.4, 57.0] (n = 336) | 56.2% [49.4, 62.8] (n = 386) | 14.3% [9.8, 20.3] (n = 336) | 8.0% [4.8, 13.1] (n = 336) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 190 | 73 | 49.3% [34.2, 64.6] (n = 73) | 46.8% [37.3, 56.7] (n = 190) | 43.8% [29.3, 59.5] (n = 73) | 6.8% [2.3, 18.8] (n = 73) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 350 | 350 | 49.1% [42.0, 56.3] (n = 350) | 50.3% [43.2, 57.4] (n = 350) | 39.4% [32.5, 46.8] (n = 350) | 8.6% [5.3, 13.7] (n = 350) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 70 | 64 | 48.4% [32.5, 64.7] (n = 64) | 52.9% [37.1, 68.1] (n = 70) | 31.3% [17.9, 48.6] (n = 64) | 9.4% [3.2, 24.2] (n = 64) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 112 | 60 | 48.3% [32.3, 64.7] (n = 60) | 45.5% [33.3, 58.3] (n = 112) | 93.3% [78.7, 98.2] (n = 60) | 40.0% [25.1, 57.0] (n = 60) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 342 | 340 | 47.9% [40.8, 55.2] (n = 340) | 46.8% [39.7, 54.0] (n = 342) | 47.1% [39.7, 54.6] (n = 340) | 5.6% [3.1, 10.1] (n = 338) |  |
| undead_wraith | Undead | MODERATE | 19 | 134 | 48 | 47.9% [29.8, 66.6] (n = 48) | 43.3% [32.3, 55.0] (n = 134) | 60.4% [41.0, 77.1] (n = 48) | 18.8% [8.1, 37.7] (n = 48) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 992 | 855 | 47.8% [43.3, 52.4] (n = 855) | 52.0% [48.1, 56.0] (n = 992) | 0.0% [0.0, 0.4] (n = 855) | 6.0% [4.1, 8.6] (n = 855) |  |
| undead_restless_shade | Undead | WEAK | 21 | 350 | 305 | 47.5% [39.8, 55.4] (n = 305) | 47.4% [40.2, 54.7] (n = 350) | 84.3% [77.7, 89.2] (n = 305) | 18.7% [13.4, 25.5] (n = 305) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 364 | 337 | 47.5% [40.0, 55.0] (n = 337) | 47.0% [40.0, 54.0] (n = 364) | 34.1% [27.4, 41.6] (n = 337) | 8.6% [5.3, 13.6] (n = 337) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 116 | 53 | 47.2% [29.8, 65.2] (n = 53) | 48.3% [35.9, 60.8] (n = 116) | 64.2% [45.4, 79.4] (n = 53) | 18.9% [8.3, 37.3] (n = 53) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 400 | 372 | 47.0% [40.1, 54.1] (n = 372) | 51.7% [45.1, 58.4] (n = 400) | 87.6% [82.1, 91.6] (n = 372) | 12.9% [8.9, 18.4] (n = 372) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 548 | 546 | 46.9% [41.2, 52.7] (n = 546) | 50.2% [44.5, 55.9] (n = 548) | 27.5% [22.5, 33.1] (n = 546) | 2.2% [1.0, 4.6] (n = 546) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 240 | 138 | 46.4% [35.6, 57.5] (n = 138) | 50.0% [41.5, 58.5] (n = 240) | 50.0% [39.1, 60.9] (n = 138) | 15.9% [9.4, 25.8] (n = 138) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 376 | 358 | 46.4% [39.4, 53.5] (n = 358) | 57.4% [50.5, 64.1] (n = 376) | 12.8% [8.7, 18.6] (n = 358) | 5.0% [2.7, 9.3] (n = 358) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 324 | 277 | 46.2% [38.3, 54.4] (n = 277) | 44.4% [37.1, 52.1] (n = 324) | 27.4% [20.7, 35.4] (n = 277) | 5.1% [2.5, 10.1] (n = 277) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 102 | 39 | 46.2% [26.9, 66.7] (n = 39) | 54.9% [41.4, 67.7] (n = 102) | 35.9% [18.8, 57.6] (n = 39) | 10.3% [2.9, 30.7] (n = 39) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 78 | 39 | 46.2% [27.3, 66.2] (n = 39) | 47.4% [33.6, 61.7] (n = 78) | 51.3% [31.1, 71.0] (n = 39) | 15.4% [5.9, 34.6] (n = 39) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 500 | 498 | 45.8% [39.8, 51.9] (n = 498) | 49.8% [43.8, 55.8] (n = 500) | 19.7% [15.2, 25.1] (n = 498) | 1.8% [0.8, 4.0] (n = 498) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 424 | 395 | 45.1% [38.5, 51.9] (n = 395) | 52.6% [46.1, 59.0] (n = 424) | 29.6% [23.8, 36.2] (n = 395) | 8.9% [5.7, 13.5] (n = 395) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 394 | 360 | 44.7% [37.7, 51.9] (n = 360) | 43.7% [37.1, 50.5] (n = 394) | 42.2% [35.3, 49.5] (n = 360) | 17.2% [12.4, 23.3] (n = 360) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 506 | 504 | 44.6% [38.7, 50.8] (n = 504) | 52.4% [46.4, 58.3] (n = 506) | 23.0% [18.2, 28.6] (n = 504) | 0.8% [0.2, 2.8] (n = 504) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 22 | 9 | 44.4% [13.5, 80.3] (n = 9) | 36.4% [15.2, 64.6] (n = 22) | 11.1% [1.8, 45.4] (n = 9) | 0.0% [0.0, 29.9] (n = 9) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 508 | 506 | 44.3% [38.5, 50.2] (n = 506) | 49.2% [43.3, 55.1] (n = 508) | 0.0% [0.0, 0.8] (n = 506) | 0.0% [0.0, 0.8] (n = 506) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 104 | 43 | 44.2% [26.5, 63.4] (n = 43) | 46.2% [33.6, 59.3] (n = 104) | 51.2% [30.8, 71.1] (n = 43) | 14.0% [4.8, 34.1] (n = 43) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 356 | 324 | 44.1% [36.8, 51.7] (n = 324) | 44.9% [38.0, 52.1] (n = 356) | 46.3% [38.8, 54.0] (n = 324) | 7.4% [4.3, 12.4] (n = 324) |  |
| mech_power_converter | Mech | MODERATE | 19 | 70 | 32 | 43.8% [23.1, 66.8] (n = 32) | 40.0% [25.5, 56.4] (n = 70) | 100.0% [89.3, 100.0] (n = 32) | 25.0% [10.2, 49.5] (n = 32) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 112 | 39 | 43.6% [24.6, 64.6] (n = 39) | 46.4% [34.2, 59.1] (n = 112) | 100.0% [91.0, 100.0] (n = 39) | 23.1% [10.0, 44.7] (n = 39) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 384 | 354 | 43.5% [36.4, 50.9] (n = 354) | 52.6% [45.9, 59.2] (n = 384) | 39.0% [32.1, 46.4] (n = 354) | 6.2% [3.5, 10.8] (n = 354) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 196 | 142 | 43.0% [32.3, 54.3] (n = 142) | 49.5% [39.9, 59.1] (n = 196) | 36.6% [26.3, 48.3] (n = 142) | 8.5% [3.9, 17.3] (n = 142) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 26 | 14 | 42.9% [15.8, 75.0] (n = 14) | 38.5% [17.7, 64.5] (n = 26) | 100.0% [78.5, 100.0] (n = 14) | 21.4% [5.9, 54.2] (n = 14) |  |
| mage_ley_walker | Mage | WEAK | 21 | 356 | 329 | 42.6% [35.4, 50.1] (n = 329) | 44.7% [37.6, 51.9] (n = 356) | 32.5% [25.8, 40.1] (n = 329) | 8.5% [5.2, 13.7] (n = 329) |  |
| mech_logic_core | Mech | MODERATE | 20 | 488 | 226 | 42.5% [34.0, 51.4] (n = 226) | 49.0% [43.1, 54.9] (n = 488) | 42.9% [34.2, 52.1] (n = 226) | 11.9% [7.2, 19.2] (n = 226) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 94 | 52 | 42.3% [25.5, 61.1] (n = 52) | 45.7% [32.5, 59.6] (n = 94) | 34.6% [19.4, 53.8] (n = 52) | 7.7% [2.1, 24.1] (n = 52) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 206 | 98 | 41.8% [29.2, 55.6] (n = 98) | 44.2% [35.1, 53.7] (n = 206) | 0.0% [0.0, 3.8] (n = 98) | 0.0% [0.0, 3.8] (n = 98) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 224 | 153 | 41.8% [31.5, 52.9] (n = 153) | 48.7% [39.6, 57.8] (n = 224) | 3.9% [1.3, 10.9] (n = 153) | 1.3% [0.2, 7.0] (n = 153) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 102 | 48 | 41.7% [25.1, 60.4] (n = 48) | 52.9% [39.8, 65.7] (n = 102) | 95.8% [79.7, 99.3] (n = 48) | 18.8% [8.5, 36.5] (n = 48) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 92 | 24 | 41.7% [19.3, 68.1] (n = 24) | 32.6% [21.1, 46.7] (n = 92) | 33.3% [13.8, 60.9] (n = 24) | 25.0% [8.9, 53.2] (n = 24) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 382 | 354 | 41.5% [34.6, 48.8] (n = 354) | 40.3% [33.9, 47.1] (n = 382) | 44.1% [36.9, 51.5] (n = 354) | 5.4% [2.9, 9.7] (n = 354) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 102 | 51 | 41.2% [24.6, 60.1] (n = 51) | 43.1% [30.5, 56.7] (n = 102) | 41.2% [24.6, 60.1] (n = 51) | 21.6% [10.1, 40.3] (n = 51) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 372 | 341 | 41.1% [34.1, 48.4] (n = 341) | 46.0% [39.2, 52.9] (n = 372) | 24.3% [18.6, 31.2] (n = 341) | 3.5% [1.7, 7.2] (n = 341) |  |
| mage_battle_mage | Mage | WEAK | 21 | 344 | 330 | 40.6% [33.6, 48.0] (n = 330) | 43.6% [36.6, 50.9] (n = 344) | 24.2% [18.3, 31.4] (n = 330) | 5.8% [3.1, 10.3] (n = 330) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 106 | 69 | 40.6% [26.6, 56.3] (n = 69) | 52.8% [40.1, 65.2] (n = 106) | 50.7% [35.3, 66.0] (n = 69) | 7.2% [2.4, 20.0] (n = 69) |  |
| mech_signal_relay | Mech | WEAK | 21 | 394 | 262 | 40.5% [32.5, 48.9] (n = 262) | 48.2% [41.5, 55.0] (n = 394) | 29.8% [22.6, 38.0] (n = 262) | 7.6% [4.3, 13.3] (n = 262) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 192 | 99 | 40.4% [28.0, 54.2] (n = 99) | 52.6% [43.0, 62.1] (n = 192) | 74.7% [61.3, 84.7] (n = 99) | 8.1% [3.2, 19.0] (n = 99) |  |
| mech_gear_scout | Mech | WEAK | 21 | 962 | 817 | 40.3% [35.6, 45.1] (n = 817) | 46.9% [42.7, 51.1] (n = 962) | 99.8% [98.6, 100.0] (n = 817) | 15.3% [12.2, 19.1] (n = 817) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1018 | 839 | 39.9% [35.5, 44.6] (n = 839) | 46.1% [42.1, 50.1] (n = 1018) | 37.3% [32.9, 42.0] (n = 839) | 10.3% [7.7, 13.5] (n = 839) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 124 | 53 | 39.6% [23.8, 58.0] (n = 53) | 50.8% [38.8, 62.7] (n = 124) | 96.2% [81.4, 99.3] (n = 53) | 13.2% [5.2, 29.9] (n = 53) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 98 | 48 | 39.6% [23.1, 58.8] (n = 48) | 48.0% [34.8, 61.5] (n = 98) | 100.0% [92.6, 100.0] (n = 48) | 29.2% [14.9, 49.2] (n = 48) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 502 | 502 | 39.2% [33.7, 45.1] (n = 502) | 47.4% [41.6, 53.3] (n = 502) | 0.0% [0.0, 0.8] (n = 502) | 0.0% [0.0, 0.8] (n = 502) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 178 | 98 | 38.8% [26.6, 52.5] (n = 98) | 51.1% [41.2, 61.0] (n = 178) | 100.0% [96.2, 100.0] (n = 98) | 13.3% [6.5, 25.2] (n = 98) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 602 | 602 | 38.0% [33.0, 43.4] (n = 602) | 47.0% [41.7, 52.4] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | low |
| beast_den_mother | Beast | MODERATE | 20 | 200 | 129 | 38.0% [27.2, 50.2] (n = 129) | 40.0% [31.0, 49.7] (n = 200) | 39.5% [28.5, 51.7] (n = 129) | 3.1% [0.9, 10.8] (n = 127) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 118 | 64 | 37.5% [22.9, 54.7] (n = 64) | 49.2% [36.8, 61.6] (n = 118) | 100.0% [94.3, 100.0] (n = 64) | 15.6% [6.9, 31.8] (n = 64) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 100 | 56 | 37.5% [22.4, 55.6] (n = 56) | 53.0% [39.6, 66.0] (n = 100) | 39.3% [23.6, 57.6] (n = 56) | 8.9% [3.0, 23.8] (n = 56) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 128 | 44 | 36.4% [19.7, 57.1] (n = 44) | 39.1% [28.2, 51.1] (n = 128) | 100.0% [92.0, 100.0] (n = 44) | 9.1% [2.5, 27.8] (n = 44) |  |
| mech_sentry_turret | Mech | MODERATE | 19 | 200 | 93 | 35.5% [23.5, 49.6] (n = 93) | 39.0% [30.3, 48.5] (n = 200) | 31.2% [19.8, 45.4] (n = 93) | 9.7% [4.1, 21.0] (n = 93) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 34 | 17 | 35.3% [14.4, 63.9] (n = 17) | 29.4% [14.1, 51.4] (n = 34) | 0.0% [0.0, 18.4] (n = 17) | 0.0% [0.0, 18.4] (n = 17) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 122 | 51 | 35.3% [20.4, 53.7] (n = 51) | 45.9% [34.2, 58.1] (n = 122) | 0.0% [0.0, 7.0] (n = 51) | 0.0% [0.0, 7.0] (n = 51) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 168 | 110 | 34.5% [23.5, 47.5] (n = 110) | 37.5% [28.2, 47.9] (n = 168) | 32.7% [21.7, 46.0] (n = 110) | 5.5% [1.9, 14.9] (n = 110) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 204 | 124 | 33.9% [23.5, 46.0] (n = 124) | 42.2% [33.2, 51.7] (n = 204) | 97.6% [91.1, 99.4] (n = 124) | 12.9% [6.8, 23.0] (n = 124) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 12 | 6 | 33.3% [6.1, 79.2] (n = 6) | 50.0% [18.8, 81.2] (n = 12) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 80 | 33 | 33.3% [15.9, 56.9] (n = 33) | 33.8% [21.2, 49.0] (n = 80) | 69.7% [45.7, 86.3] (n = 33) | 18.2% [7.0, 39.7] (n = 33) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 16 | 6 | 33.3% [6.1, 79.2] (n = 6) | 62.5% [30.6, 86.3] (n = 16) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| undead_grave_warden | Undead | STRONG | 18 | 26 | 6 | 33.3% [6.1, 79.2] (n = 6) | 61.5% [35.5, 82.3] (n = 26) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 92 | 31 | 32.3% [14.7, 56.8] (n = 31) | 28.3% [17.5, 42.2] (n = 92) | 32.3% [14.7, 56.8] (n = 31) | 19.4% [6.8, 44.0] (n = 31) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 112 | 47 | 31.9% [16.9, 51.9] (n = 47) | 37.5% [26.0, 50.6] (n = 112) | 83.0% [63.5, 93.2] (n = 47) | 10.6% [3.5, 28.0] (n = 47) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 212 | 74 | 31.1% [18.8, 46.8] (n = 74) | 43.9% [35.0, 53.1] (n = 212) | 100.0% [95.1, 100.0] (n = 74) | 12.2% [5.2, 25.8] (n = 74) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 34 | 10 | 30.0% [8.6, 66.2] (n = 10) | 44.1% [24.3, 66.0] (n = 34) | 20.0% [3.6, 62.5] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 96 | 34 | 29.4% [13.3, 53.1] (n = 34) | 60.4% [46.3, 73.0] (n = 96) | 100.0% [89.8, 100.0] (n = 34) | 17.6% [6.2, 41.0] (n = 34) |  |
| demon_night_terror | Demon | MODERATE | 19 | 126 | 48 | 29.2% [15.0, 49.1] (n = 48) | 42.1% [30.9, 54.1] (n = 126) | 29.2% [15.0, 49.1] (n = 48) | 8.3% [2.3, 25.8] (n = 48) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 14 | 7 | 28.6% [5.3, 73.9] (n = 7) | 28.6% [8.2, 64.1] (n = 14) | 100.0% [64.6, 100.0] (n = 7) | 28.6% [5.3, 73.9] (n = 7) |  |
| undead_revenant | Undead | MODERATE | 19 | 110 | 35 | 28.6% [12.9, 51.9] (n = 35) | 36.4% [25.1, 49.3] (n = 110) | 17.1% [6.0, 40.1] (n = 35) | 17.1% [6.0, 40.1] (n = 35) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 386 | 354 | 28.5% [22.5, 35.5] (n = 354) | 39.9% [33.5, 46.7] (n = 386) | 19.8% [14.6, 26.2] (n = 354) | 2.3% [0.9, 5.7] (n = 354) | low |
| pirate_mutineer | Pirate | MODERATE | 19 | 88 | 36 | 27.8% [12.5, 50.9] (n = 36) | 43.2% [30.0, 57.5] (n = 88) | 16.7% [5.8, 39.2] (n = 36) | 5.6% [1.0, 25.8] (n = 36) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 46 | 15 | 26.7% [7.7, 61.3] (n = 15) | 50.0% [31.4, 68.6] (n = 46) | 100.0% [79.6, 100.0] (n = 15) | 26.7% [7.7, 61.3] (n = 15) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 20 | 16 | 25.0% [7.1, 59.1] (n = 16) | 40.0% [16.8, 68.7] (n = 20) | 100.0% [80.6, 100.0] (n = 16) | 25.0% [7.1, 59.1] (n = 16) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 98 | 56 | 23.2% [11.6, 41.2] (n = 56) | 40.8% [28.5, 54.5] (n = 98) | 14.3% [5.7, 31.5] (n = 56) | 0.0% [0.0, 6.4] (n = 56) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 104 | 37 | 21.6% [9.3, 42.7] (n = 37) | 46.2% [34.0, 58.7] (n = 104) | 100.0% [90.6, 100.0] (n = 37) | 2.7% [0.5, 13.6] (n = 37) |  |
| undead_banshee | Undead | STRONG | 18 | 36 | 10 | 20.0% [3.6, 62.5] (n = 10) | 38.9% [20.3, 61.4] (n = 36) | 100.0% [72.2, 100.0] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 122 | 45 | 17.8% [7.2, 37.7] (n = 45) | 34.4% [24.2, 46.3] (n = 122) | 0.0% [0.0, 7.9] (n = 45) | 0.0% [0.0, 7.9] (n = 45) |  |
| demon_soul_taker | Demon | STRONG | 18 | 38 | 14 | 14.3% [2.6, 51.3] (n = 14) | 36.8% [19.1, 59.0] (n = 38) | 100.0% [78.5, 100.0] (n = 14) | 14.3% [2.6, 51.3] (n = 14) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 118 | 53 | 13.2% [5.3, 29.3] (n = 53) | 36.4% [25.6, 48.9] (n = 118) | 100.0% [93.2, 100.0] (n = 53) | 2.0% [0.4, 10.6] (n = 49) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 114 | 41 | 12.2% [4.0, 31.4] (n = 41) | 36.0% [24.9, 48.8] (n = 114) | 0.0% [0.0, 8.6] (n = 41) | 0.0% [0.0, 8.6] (n = 41) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| celestial_radiant_archon | Celestial | STRONG | 17 | 26 | 4 | 0.0% [0.0, 49.0] (n = 4) | 50.0% [26.8, 73.2] (n = 26) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 8 | 1 | 0.0% [0.0, 79.3] (n = 1) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 8 | 2 | 0.0% [0.0, 65.8] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| mage_chronomancer | Mage | STRONG | 17 | 8 | 4 | 0.0% [0.0, 49.0] (n = 4) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| mech_siege_frame | Mech | STRONG | 17 | 10 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 27.8] (n = 10) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 0.0% [0.0, 79.3] (n = 1) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1628 | 48.6% [45.4, 51.8] (n = 1628) | 21.3% [18.8, 24.1] (n = 1626) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| beast-pack-call | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| beast-savage-bite | Beast | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-divine-blessing | Celestial | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-last-light | Celestial | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-purify | Celestial | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| demon-blood-pact | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| demon-hex-of-ruin | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | Dragon | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| dragon-dragonscale | Dragon | 4 | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| dragon-tyrants-roar | Dragon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| flame-blade | universal | 3096 | 57.7% [55.6, 59.7] (n = 3096) | 29.2% [27.2, 31.4] (n = 3096) |
| iron-fortress | universal | 3072 | 52.5% [50.4, 54.7] (n = 3072) | 25.2% [23.2, 27.3] (n = 3072) |
| knight-aegis | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |
| knight-rally-banner | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |
| lightning-dash | universal | 1604 | 56.1% [52.8, 59.4] (n = 1604) | 27.6% [24.7, 30.6] (n = 1604) |
| mage-arcane-surge | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| mage-counterspell | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| mech-adaptive-shift | Mech | 10 | 30.0% [8.6, 66.2] (n = 10) | 20.0% [6.6, 46.8] (n = 10) |
| mech-countermeasure | Mech | 10 | 50.0% [19.1, 80.9] (n = 10) | 30.0% [8.6, 66.2] (n = 10) |
| mirror-curse | universal | 1646 | 35.8% [32.8, 38.9] (n = 1646) | 14.6% [12.4, 17.1] (n = 1644) |
| ninja-assassins-mark | Ninja | 6 | 66.7% [20.8, 93.9] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| ninja-shadow-feint | Ninja | 10 | 60.0% [23.1, 88.2] (n = 10) | 20.0% [3.6, 62.5] (n = 10) |
| ninja-smoke-screen | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-broadside | Pirate | 4 | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-plunder | Pirate | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| pirate-victory-rum | Pirate | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| samurai-focused-strike | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-perfect-parry | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| spell-shield | universal | 1626 | 39.6% [36.6, 42.7] (n = 1626) | 9.8% [8.0, 12.0] (n = 1614) |
| spirit-mind-fog | Spirit | 6 | 66.7% [20.8, 93.9] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| spirit-phantom-ward | Spirit | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spirit-spirit-silence | Spirit | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| time-snare | universal | 1568 | 49.6% [46.4, 52.9] (n = 1568) | 22.4% [19.7, 25.4] (n = 1568) |
| undead-deathless | Undead | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| undead-grave-chill | Undead | 6 | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| undead-raise-the-fallen | Undead | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |
| weakening-curse | universal | 1618 | 49.1% [45.8, 52.3] (n = 1618) | 23.0% [20.3, 25.8] (n = 1616) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16150 |
| Duels per set | 3: 1135 (28.4%); 4: 1580 (39.5%); 5: 1285 (32.1%) |
| Seat 1 wins the set | 49.9% [49.6, 50.2] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 16150) |
| Initial marker holder wins the set | 50.4% [50.1, 50.7] (n = 4000) |
| Marker holder wins a duel | 50.7% [50.5, 50.9] (n = 16150) |
| Tie-breaks | FINAL_SPEED: 898 (5.6%); NONE: 15024 (93.0%); PRIORITY_MARKER: 228 (1.4%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3112 | 2516 | 53.6% [50.7, 56.5] (n = 2516) |
| Celestial | 14602 | 5312 | 4508 | 50.2% [48.3, 52.0] (n = 4508) |
| Demon | 8428 | 2474 | 1959 | 45.0% [42.0, 48.0] (n = 1959) |
| Dragon | 14370 | 4462 | 3575 | 50.3% [48.2, 52.4] (n = 3575) |
| Knight | 8060 | 2508 | 1956 | 61.2% [58.3, 64.1] (n = 1956) |
| Mage | 7682 | 2280 | 1814 | 45.4% [42.3, 48.6] (n = 1814) |
| Mech | 13450 | 4194 | 3332 | 45.7% [43.4, 48.0] (n = 3332) |
| Ninja | 8206 | 2962 | 2403 | 47.9% [45.1, 50.7] (n = 2403) |
| Pirate | 7680 | 2520 | 2047 | 48.0% [45.1, 50.9] (n = 2047) |
| Samurai | 8100 | 2868 | 2317 | 45.4% [42.4, 48.4] (n = 2317) |
| Spirit | 13498 | 4806 | 3896 | 55.3% [53.2, 57.3] (n = 3896) |
| Undead | 7694 | 2502 | 1977 | 49.5% [46.5, 52.6] (n = 1977) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 92 | 14.1% [7.1, 26.3] (n = 92) |
| 2+1+1+1 | 668 | 15.6% [12.2, 19.6] (n = 668) |
| 2+2+1 | 800 | 35.3% [30.9, 39.8] (n = 800) |
| 3+1+1 | 704 | 35.4% [30.8, 40.2] (n = 704) |
| 3+2 | 2164 | 52.0% [49.5, 54.6] (n = 2164) |
| 4+1 | 1678 | 46.5% [43.6, 49.5] (n = 1678) |
| 5 | 1894 | 76.3% [73.9, 78.6] (n = 1894) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 5036 |
| partnership qualifies | 1582 |
| two factions with two fighters, not partners | 1382 |

| Deck archetype | Set win rate |
|---|---|
| duo | 68.6% [65.7, 71.4] (n = 1604) |
| pair-duo | 61.9% [59.0, 64.8] (n = 1638) |
| quad | 42.7% [39.7, 45.7] (n = 1610) |
| random | 25.6% [23.0, 28.4] (n = 1594) |
| ready | 50.8% [47.7, 53.9] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32300 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6585 | 20.4% | 6532 | 33 | 20 | 41.7% [40.2, 43.3] (n = 6585) |
| tier II | 14874 | 46.0% | 14802 | 72 | 0 | 50.8% [50.0, 51.6] (n = 14874) |
| tier III | 7566 | 23.4% | 7543 | 23 | 0 | 64.1% [62.7, 65.5] (n = 7566) |
| partnership | 6291 | 19.5% | 6244 | 41 | 6 | 54.7% [53.1, 56.3] (n = 6291) |
| pair same-faction | 8691 | 26.9% | 8665 | 20 | 6 | 50.5% [49.9, 51.1] (n = 8691) |
| pair cross-faction | 3305 | 10.2% | 3273 | 16 | 16 | 43.3% [41.2, 45.4] (n = 3305) |
| chain 1-faction | 9560 | 29.6% | 9520 | 40 | 0 | 58.4% [57.7, 59.2] (n = 9560) |
| chain 2-faction | 130 | 0.4% | 128 | 2 | 0 | 63.1% [51.3, 73.5] (n = 130) |
| chain 3-faction | 6 | 0.0% | 6 | 0 | 0 | 66.7% [20.8, 93.9] (n = 6) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11996 / 9696 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 134 (1.4%); pair same-faction: 9560 (98.6%) |
| Most selected synergies | celestial-host-ii (2510), spirit-veil-ii (1895), dragon-roost-ii (1712), mech-assembly-ii (1600), heavenly-chorus (1370), guardian-choir (1223), beast-wild-pack-ii (1191), dragonflight (1092) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1596 (4.9%); 1: 9109 (28.2%); 2: 16886 (52.3%); 3: 4709 (14.6%) |
| Duel win rate with 0 synergies | 24.7% [22.2, 27.4] (n = 1596) |
| Duel win rate with 1 synergies | 43.9% [43.0, 44.8] (n = 9109) |
| Duel win rate with 2 synergies | 54.4% [53.8, 55.0] (n = 16886) |
| Duel win rate with 3 synergies | 54.6% [52.7, 56.4] (n = 4709) |
| Applied effects on a fighter | mean 3.60, sd 1.59 |
| Own sources with an applied effect | mean 2.64, sd 1.10 |
| Own synergies decided the duel (winner flips without them) | 34.8% [34.2, 35.3] (n = 30704) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 41; magic card: 41; own ability: 41; own magic: 41 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 291 (1.8%); no counter: 5754 (35.6%); one side's counter bonus applied: 10105 (62.6%) |
| The sole counter bonus wins the duel | 80.6% [79.5, 81.6] (n = 10105) |
| Counter cycle | normal: 16150 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 35.7% [35.4, 36.1] (n = 32300) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11540) |
| Own magic decided the duel | 20.3% [19.4, 21.2] (n = 11499) |
| Suppressed committed magic | armor-shatter: 32; beast-feral-rage: 1; beast-savage-bite: 5; celestial-divine-blessing: 2; celestial-purify: 2; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-tyrants-roar: 2; flame-blade: 56; iron-fortress: 42; knight-aegis: 2; lightning-dash: 23; mage-counterspell: 2; mage-transmutation: 2; mech-countermeasure: 2; mech-overclock: 2; mirror-curse: 19; ninja-assassins-mark: 2; pirate-victory-rum: 8; samurai-perfect-parry: 2; samurai-unwavering-blade: 8; spell-shield: 24; spirit-mind-fog: 4; time-snare: 23; undead-grave-chill: 2; weakening-curse: 30 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 874 | 44.7% [40.3, 49.2] (n = 874) |
| beast-feral-rage | 84 | 77.4% [63.1, 87.3] (n = 84) |
| beast-pack-call | 68 | 85.3% [71.0, 93.2] (n = 68) |
| beast-savage-bite | 54 | 90.7% [75.4, 96.9] (n = 54) |
| celestial-divine-blessing | 84 | 77.4% [63.4, 87.1] (n = 84) |
| celestial-last-light | 67 | 83.6% [68.3, 92.3] (n = 67) |
| celestial-purify | 95 | 67.4% [53.6, 78.7] (n = 95) |
| demon-blood-pact | 72 | 65.3% [49.2, 78.5] (n = 72) |
| demon-damnation | 46 | 60.9% [40.8, 77.8] (n = 46) |
| demon-hex-of-ruin | 74 | 56.8% [40.9, 71.3] (n = 74) |
| dragon-dragonfire | 114 | 73.7% [61.0, 83.4] (n = 114) |
| dragon-dragonscale | 95 | 74.7% [61.5, 84.6] (n = 95) |
| dragon-tyrants-roar | 104 | 52.9% [40.0, 65.4] (n = 104) |
| flame-blade | 2349 | 49.2% [46.7, 51.6] (n = 2349) |
| iron-fortress | 1502 | 49.0% [45.8, 52.2] (n = 1502) |
| knight-aegis | 58 | 65.5% [47.3, 80.1] (n = 58) |
| knight-hold-the-line | 40 | 85.0% [64.0, 94.8] (n = 40) |
| knight-rally-banner | 80 | 95.0% [83.5, 98.6] (n = 80) |
| lightning-dash | 869 | 46.4% [41.9, 50.9] (n = 869) |
| mage-arcane-surge | 67 | 80.6% [64.8, 90.3] (n = 67) |
| mage-counterspell | 74 | 82.4% [68.6, 91.0] (n = 74) |
| mage-transmutation | 55 | 41.8% [25.8, 59.7] (n = 55) |
| mech-adaptive-shift | 72 | 50.0% [34.5, 65.5] (n = 72) |
| mech-countermeasure | 73 | 69.9% [53.7, 82.2] (n = 73) |
| mech-overclock | 82 | 75.6% [61.0, 86.0] (n = 82) |
| mirror-curse | 870 | 32.3% [28.3, 36.6] (n = 870) |
| ninja-assassins-mark | 72 | 61.1% [44.9, 75.2] (n = 72) |
| ninja-shadow-feint | 81 | 67.9% [52.5, 80.2] (n = 81) |
| ninja-smoke-screen | 78 | 66.7% [51.0, 79.4] (n = 78) |
| pirate-broadside | 68 | 57.4% [41.1, 72.2] (n = 68) |
| pirate-plunder | 51 | 68.6% [49.3, 83.1] (n = 51) |
| pirate-victory-rum | 64 | 64.1% [47.1, 78.1] (n = 64) |
| samurai-focused-strike | 64 | 53.1% [36.4, 69.1] (n = 64) |
| samurai-perfect-parry | 92 | 68.5% [54.3, 79.9] (n = 92) |
| samurai-unwavering-blade | 78 | 80.8% [66.2, 90.0] (n = 78) |
| spell-shield | 821 | 34.7% [30.5, 39.2] (n = 821) |
| spirit-mind-fog | 68 | 75.0% [58.8, 86.3] (n = 68) |
| spirit-phantom-ward | 61 | 54.1% [37.0, 70.3] (n = 61) |
| spirit-spirit-silence | 92 | 78.3% [64.4, 87.7] (n = 92) |
| time-snare | 811 | 44.0% [39.4, 48.7] (n = 811) |
| undead-deathless | 73 | 54.8% [39.9, 68.9] (n = 73) |
| undead-grave-chill | 84 | 58.3% [43.5, 71.8] (n = 84) |
| undead-raise-the-fallen | 74 | 68.9% [53.6, 81.0] (n = 74) |
| weakening-curse | 786 | 40.8% [36.2, 45.6] (n = 786) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3104 (19.2%); chaotic-battlefield: 3318 (20.5%); heavy-fog: 3246 (20.1%); knights-kingdom: 3180 (19.7%); wind-festival: 3302 (20.4%) |
| Chosen by the previous loser | blood-moon: 2338; chaotic-battlefield: 2512; heavy-fog: 2400; knights-kingdom: 2412; wind-festival: 2488 |
| The chooser wins the duel | 48.2% [46.9, 49.5] (n = 12150) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.79, sd 5.19; max 68 |
| Loser's power | mean 32.97, sd 4.51 |
| Margin | mean 4.82, sd 3.91; max 30 |
| Final power quantiles (10/25/50/75/90%) | 29 / 32 / 35 / 39 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.9% [49.3, 50.4] (n = 19513) |
| strength MODERATE | 49.0% [47.9, 50.1] (n = 9771) |
| strength STRONG | 54.6% [51.8, 57.4] (n = 2148) |
| strength EXCEPTIONAL | 53.3% [48.8, 57.8] (n = 868) |
| stat total 15 | 54.5% [47.3, 61.5] (n = 347) |
| stat total 16 | 52.6% [46.6, 58.5] (n = 521) |
| stat total 17 | 45.6% [40.9, 50.4] (n = 794) |
| stat total 18 | 59.9% [56.2, 63.4] (n = 1354) |
| stat total 19 | 47.6% [46.2, 49.0] (n = 6414) |
| stat total 20 | 51.7% [49.5, 53.9] (n = 3357) |
| stat total 21 | 50.2% [49.4, 50.9] (n = 16513) |
| stat total 22 | 48.1% [45.9, 50.3] (n = 3000) |
| submitted stance ATTACK | 50.3% [49.5, 51.2] (n = 13874) |
| submitted stance DEFENSE | 52.4% [51.2, 53.6] (n = 9426) |
| submitted stance SPEED | 47.0% [45.7, 48.3] (n = 9000) |
| Own ability decisive (all fighters) | 13.5% [13.0, 13.9] (n = 32259) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 50 | 28 | 100.0% [87.9, 100.0] (n = 28) | 84.0% [65.3, 93.6] (n = 50) | 100.0% [87.9, 100.0] (n = 28) | 78.6% [52.4, 92.4] (n = 28) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 102 | 67 | 94.0% [80.7, 98.3] (n = 67) | 73.5% [60.3, 83.6] (n = 102) | 100.0% [94.6, 100.0] (n = 67) | 52.2% [36.0, 68.0] (n = 67) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 26 | 92.3% [66.7, 98.6] (n = 26) | 65.2% [44.9, 81.2] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 92.3% [66.7, 98.6] (n = 26) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 66 | 49 | 81.6% [63.2, 92.0] (n = 49) | 71.2% [54.5, 83.6] (n = 66) | 100.0% [92.7, 100.0] (n = 49) | 57.1% [38.4, 74.1] (n = 49) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 62 | 38 | 78.9% [56.7, 91.5] (n = 38) | 71.0% [54.1, 83.5] (n = 62) | 100.0% [90.8, 100.0] (n = 38) | 47.4% [27.3, 68.3] (n = 38) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 126 | 87 | 78.2% [64.0, 87.8] (n = 87) | 69.0% [56.9, 79.0] (n = 126) | 49.4% [35.4, 63.5] (n = 87) | 23.0% [13.0, 37.4] (n = 87) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 104 | 94 | 74.5% [60.5, 84.7] (n = 94) | 63.5% [49.9, 75.2] (n = 104) | 78.7% [65.1, 88.0] (n = 94) | 20.2% [11.3, 33.5] (n = 94) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 126 | 92 | 73.9% [60.2, 84.2] (n = 92) | 64.3% [52.1, 74.9] (n = 126) | 100.0% [96.0, 100.0] (n = 92) | 29.3% [18.6, 43.1] (n = 92) |  |
| mage_storm_caller | Mage | STRONG | 18 | 84 | 64 | 73.4% [56.6, 85.4] (n = 64) | 48.8% [34.6, 63.2] (n = 84) | 100.0% [94.3, 100.0] (n = 64) | 51.6% [35.3, 67.5] (n = 64) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 106 | 82 | 73.2% [57.9, 84.4] (n = 82) | 59.4% [46.4, 71.3] (n = 106) | 100.0% [95.5, 100.0] (n = 82) | 46.3% [31.7, 61.6] (n = 82) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 248 | 174 | 71.8% [61.7, 80.2] (n = 174) | 60.5% [51.8, 68.5] (n = 248) | 97.7% [92.0, 99.4] (n = 174) | 20.1% [13.1, 29.6] (n = 174) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 852 | 708 | 71.2% [66.5, 75.5] (n = 708) | 57.3% [52.8, 61.7] (n = 852) | 43.2% [38.0, 48.6] (n = 708) | 31.4% [26.7, 36.5] (n = 704) | high |
| spirit_moon_hare | Spirit | MODERATE | 20 | 202 | 162 | 71.0% [60.4, 79.7] (n = 162) | 51.0% [41.5, 60.4] (n = 202) | 100.0% [97.7, 100.0] (n = 162) | 27.8% [19.3, 38.3] (n = 162) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 276 | 235 | 70.2% [61.5, 77.7] (n = 235) | 47.5% [39.3, 55.7] (n = 276) | 97.0% [92.4, 98.9] (n = 235) | 24.7% [17.8, 33.1] (n = 235) | high |
| beast_alpha_wolf | Beast | STRONG | 18 | 104 | 66 | 69.7% [52.7, 82.6] (n = 66) | 58.7% [45.3, 70.9] (n = 104) | 87.9% [72.7, 95.2] (n = 66) | 36.4% [22.2, 53.4] (n = 66) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 244 | 170 | 69.4% [59.1, 78.1] (n = 170) | 52.5% [43.8, 61.0] (n = 244) | 100.0% [97.8, 100.0] (n = 170) | 37.6% [28.3, 48.0] (n = 170) | high |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 26 | 69.2% [42.4, 87.3] (n = 26) | 68.0% [49.2, 82.3] (n = 50) | 100.0% [87.1, 100.0] (n = 26) | 69.2% [42.4, 87.3] (n = 26) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 84 | 59 | 67.8% [50.8, 81.1] (n = 59) | 66.7% [52.3, 78.5] (n = 84) | 96.6% [83.1, 99.4] (n = 59) | 47.5% [30.7, 64.8] (n = 59) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 92 | 62 | 67.7% [50.1, 81.4] (n = 62) | 55.4% [41.4, 68.7] (n = 92) | 96.8% [83.8, 99.4] (n = 62) | 24.2% [12.7, 41.1] (n = 62) |  |
| demon_soul_taker | Demon | STRONG | 18 | 94 | 68 | 67.6% [50.8, 80.9] (n = 68) | 48.9% [35.3, 62.8] (n = 94) | 97.1% [85.1, 99.5] (n = 68) | 29.4% [16.8, 46.2] (n = 68) |  |
| mage_chronomancer | Mage | STRONG | 17 | 62 | 36 | 66.7% [43.7, 83.7] (n = 36) | 51.6% [34.8, 68.0] (n = 62) | 100.0% [90.4, 100.0] (n = 36) | 55.6% [33.7, 75.4] (n = 36) |  |
| celestial_choir_herald | Celestial | WEAK | 21 | 300 | 260 | 66.5% [58.1, 74.0] (n = 260) | 50.3% [42.6, 58.0] (n = 300) | 92.3% [86.6, 95.7] (n = 260) | 28.5% [21.6, 36.5] (n = 260) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 136 | 120 | 65.0% [52.3, 75.8] (n = 120) | 55.9% [44.6, 66.6] (n = 136) | 98.3% [91.1, 99.7] (n = 120) | 16.7% [9.4, 27.9] (n = 120) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 58 | 37 | 64.9% [43.1, 81.8] (n = 37) | 41.4% [26.0, 58.7] (n = 58) | 100.0% [90.6, 100.0] (n = 37) | 43.2% [24.4, 64.3] (n = 37) |  |
| undead_grave_warden | Undead | STRONG | 18 | 72 | 48 | 64.6% [45.1, 80.2] (n = 48) | 59.7% [43.7, 73.9] (n = 72) | 95.8% [79.8, 99.3] (n = 48) | 33.3% [18.5, 52.4] (n = 48) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 134 | 110 | 63.6% [50.9, 74.7] (n = 110) | 41.0% [30.3, 52.7] (n = 134) | 96.4% [87.7, 99.0] (n = 110) | 32.7% [21.9, 45.7] (n = 110) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 80 | 60 | 63.3% [44.5, 78.8] (n = 60) | 53.8% [39.2, 67.7] (n = 80) | 100.0% [94.0, 100.0] (n = 60) | 21.7% [10.8, 38.8] (n = 60) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 318 | 270 | 63.3% [54.9, 71.0] (n = 270) | 56.0% [48.4, 63.3] (n = 318) | 25.9% [19.3, 33.9] (n = 270) | 5.2% [2.5, 10.3] (n = 270) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 464 | 422 | 63.0% [56.6, 69.1] (n = 422) | 56.9% [50.7, 62.9] (n = 464) | 99.1% [96.6, 99.7] (n = 422) | 27.0% [21.7, 33.1] (n = 422) | high |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 54 | 32 | 62.5% [38.6, 81.5] (n = 32) | 48.1% [30.7, 66.0] (n = 54) | 100.0% [89.3, 100.0] (n = 32) | 50.0% [28.0, 72.0] (n = 32) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 140 | 98 | 62.2% [48.3, 74.4] (n = 98) | 51.4% [40.1, 62.6] (n = 140) | 79.6% [66.3, 88.6] (n = 98) | 19.4% [10.9, 32.1] (n = 98) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 64 | 34 | 61.8% [39.3, 80.1] (n = 34) | 54.7% [38.1, 70.3] (n = 64) | 100.0% [89.8, 100.0] (n = 34) | 55.9% [34.0, 75.7] (n = 34) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 282 | 261 | 61.7% [53.2, 69.6] (n = 261) | 54.6% [46.6, 62.4] (n = 282) | 67.0% [58.6, 74.5] (n = 261) | 16.1% [10.8, 23.2] (n = 261) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 84 | 59 | 61.0% [43.3, 76.3] (n = 59) | 53.6% [39.0, 67.6] (n = 84) | 62.7% [44.8, 77.7] (n = 59) | 20.3% [9.7, 37.8] (n = 59) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 246 | 204 | 59.8% [50.1, 68.8] (n = 204) | 48.8% [40.1, 57.5] (n = 246) | 98.0% [93.1, 99.5] (n = 204) | 24.0% [17.0, 32.8] (n = 204) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 138 | 92 | 59.8% [45.6, 72.5] (n = 92) | 44.9% [33.8, 56.6] (n = 138) | 85.9% [73.4, 93.1] (n = 92) | 37.8% [25.1, 52.4] (n = 90) |  |
| mech_signal_relay | Mech | WEAK | 21 | 316 | 261 | 59.8% [51.4, 67.6] (n = 261) | 44.6% [37.2, 52.2] (n = 316) | 62.8% [54.3, 70.7] (n = 261) | 16.5% [11.2, 23.7] (n = 261) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 314 | 289 | 59.5% [51.7, 66.9] (n = 289) | 50.6% [43.2, 58.0] (n = 314) | 43.6% [35.7, 51.8] (n = 289) | 10.4% [6.4, 16.4] (n = 289) |  |
| beast_cave_bear | Beast | WEAK | 21 | 310 | 286 | 59.4% [51.3, 67.1] (n = 286) | 54.5% [46.8, 62.0] (n = 310) | 100.0% [98.7, 100.0] (n = 286) | 21.0% [15.1, 28.4] (n = 286) |  |
| undead_bone_archer | Undead | WEAK | 21 | 242 | 206 | 59.2% [49.5, 68.3] (n = 206) | 49.6% [41.0, 58.2] (n = 242) | 54.4% [44.7, 63.7] (n = 206) | 22.8% [15.9, 31.6] (n = 206) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 310 | 262 | 59.2% [50.6, 67.2] (n = 262) | 53.9% [46.1, 61.5] (n = 310) | 100.0% [98.6, 100.0] (n = 262) | 13.7% [8.9, 20.5] (n = 262) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 234 | 164 | 59.1% [48.6, 68.9] (n = 164) | 51.3% [42.8, 59.7] (n = 234) | 56.1% [45.2, 66.5] (n = 164) | 28.0% [19.5, 38.5] (n = 164) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 218 | 181 | 59.1% [49.0, 68.5] (n = 181) | 50.9% [41.8, 60.0] (n = 218) | 75.1% [65.5, 82.8] (n = 181) | 18.2% [11.7, 27.2] (n = 181) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 290 | 242 | 59.1% [50.4, 67.2] (n = 242) | 51.7% [43.8, 59.5] (n = 290) | 100.0% [98.4, 100.0] (n = 242) | 18.2% [12.4, 25.8] (n = 242) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 106 | 66 | 59.1% [42.5, 73.9] (n = 66) | 67.9% [54.8, 78.7] (n = 106) | 57.6% [40.8, 72.8] (n = 66) | 9.1% [3.1, 23.6] (n = 66) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 170 | 109 | 58.7% [45.6, 70.7] (n = 109) | 54.1% [43.7, 64.2] (n = 170) | 70.6% [57.6, 81.0] (n = 109) | 33.0% [22.1, 46.2] (n = 109) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 270 | 236 | 58.5% [49.4, 67.0] (n = 236) | 65.9% [57.8, 73.2] (n = 270) | 11.9% [7.2, 18.9] (n = 236) | 3.4% [1.3, 8.3] (n = 236) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 138 | 101 | 58.4% [45.0, 70.7] (n = 101) | 60.1% [48.4, 70.8] (n = 138) | 88.1% [76.4, 94.4] (n = 101) | 32.7% [21.7, 45.9] (n = 101) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 68 | 36 | 58.3% [36.7, 77.2] (n = 36) | 54.4% [38.3, 69.6] (n = 68) | 100.0% [90.4, 100.0] (n = 36) | 38.2% [19.9, 60.7] (n = 34) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 76 | 48 | 58.3% [38.8, 75.5] (n = 48) | 55.3% [39.7, 69.9] (n = 76) | 95.8% [79.8, 99.3] (n = 48) | 37.5% [21.2, 57.3] (n = 48) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 856 | 746 | 58.2% [53.3, 62.9] (n = 746) | 50.7% [46.2, 55.2] (n = 856) | 32.4% [28.0, 37.2] (n = 746) | 12.6% [9.7, 16.3] (n = 746) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 94 | 62 | 58.1% [40.8, 73.6] (n = 62) | 42.6% [29.5, 56.7] (n = 94) | 87.1% [71.1, 94.9] (n = 62) | 29.0% [16.1, 46.6] (n = 62) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 160 | 128 | 57.8% [45.8, 69.0] (n = 128) | 47.5% [37.3, 57.9] (n = 160) | 81.3% [70.0, 88.9] (n = 128) | 26.6% [17.3, 38.5] (n = 128) |  |
| undead_grave_digger | Undead | WEAK | 21 | 268 | 220 | 57.3% [47.8, 66.2] (n = 220) | 54.5% [46.4, 62.3] (n = 268) | 35.5% [27.2, 44.7] (n = 220) | 9.1% [5.0, 15.9] (n = 220) |  |
| knight_iron_charger | Knight | WEAK | 21 | 280 | 248 | 57.3% [48.6, 65.5] (n = 248) | 61.8% [53.7, 69.2] (n = 280) | 2.4% [0.8, 6.9] (n = 248) | 0.8% [0.1, 4.4] (n = 248) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 90 | 70 | 57.1% [40.9, 71.9] (n = 70) | 60.0% [46.1, 72.5] (n = 90) | 100.0% [94.8, 100.0] (n = 70) | 27.1% [15.3, 43.4] (n = 70) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 68 | 42 | 57.1% [36.5, 75.5] (n = 42) | 57.4% [41.1, 72.2] (n = 68) | 95.2% [77.3, 99.2] (n = 42) | 52.4% [32.4, 71.7] (n = 42) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 318 | 279 | 56.3% [48.1, 64.1] (n = 279) | 49.7% [42.3, 57.1] (n = 318) | 47.7% [39.7, 55.8] (n = 279) | 9.0% [5.4, 14.6] (n = 279) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 350 | 258 | 55.8% [47.5, 63.9] (n = 258) | 55.7% [48.5, 62.7] (n = 350) | 97.7% [93.4, 99.2] (n = 258) | 28.2% [21.4, 36.2] (n = 255) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 36 | 55.6% [33.7, 75.4] (n = 36) | 56.7% [39.2, 72.6] (n = 60) | 100.0% [90.4, 100.0] (n = 36) | 33.3% [16.3, 56.3] (n = 36) |  |
| undead_ghoul | Undead | MODERATE | 19 | 148 | 125 | 55.2% [43.1, 66.7] (n = 125) | 47.3% [36.6, 58.2] (n = 148) | 98.4% [91.5, 99.7] (n = 125) | 20.8% [12.7, 32.1] (n = 125) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 792 | 629 | 55.2% [49.7, 60.5] (n = 629) | 49.0% [44.4, 53.6] (n = 792) | 38.2% [33.0, 43.6] (n = 629) | 10.3% [7.5, 14.1] (n = 629) |  |
| celestial_halo_guard | Celestial | WEAK | 22 | 1124 | 992 | 55.1% [50.9, 59.3] (n = 992) | 54.6% [50.8, 58.4] (n = 1124) | 15.9% [13.0, 19.4] (n = 992) | 5.9% [4.2, 8.3] (n = 992) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 166 | 140 | 55.0% [43.8, 65.7] (n = 140) | 48.2% [38.1, 58.4] (n = 166) | 58.6% [47.0, 69.3] (n = 140) | 22.1% [14.2, 32.9] (n = 140) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 54 | 31 | 54.8% [32.5, 75.4] (n = 31) | 63.0% [45.0, 78.0] (n = 54) | 100.0% [89.0, 100.0] (n = 31) | 54.8% [32.5, 75.4] (n = 31) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 142 | 98 | 54.1% [40.7, 66.9] (n = 98) | 54.9% [43.6, 65.8] (n = 142) | 98.0% [89.3, 99.6] (n = 98) | 25.0% [15.0, 38.5] (n = 92) |  |
| beast_wild_boar | Beast | WEAK | 21 | 324 | 295 | 53.9% [45.9, 61.7] (n = 295) | 53.4% [45.8, 60.8] (n = 324) | 19.0% [13.5, 26.1] (n = 295) | 6.1% [3.2, 11.2] (n = 295) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 134 | 86 | 53.5% [38.9, 67.5] (n = 86) | 47.8% [36.4, 59.3] (n = 134) | 44.2% [30.4, 58.9] (n = 86) | 16.3% [8.1, 30.0] (n = 86) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 182 | 144 | 53.5% [42.5, 64.1] (n = 144) | 46.7% [36.9, 56.7] (n = 182) | 88.9% [79.6, 94.3] (n = 144) | 20.8% [13.2, 31.2] (n = 144) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 360 | 289 | 53.3% [45.3, 61.1] (n = 289) | 44.2% [37.4, 51.2] (n = 360) | 88.9% [82.9, 93.0] (n = 289) | 18.0% [12.7, 24.9] (n = 289) |  |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 100 | 64 | 53.1% [36.4, 69.1] (n = 64) | 62.0% [48.1, 74.1] (n = 100) | 100.0% [94.3, 100.0] (n = 64) | 37.9% [22.7, 56.0] (n = 58) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 134 | 102 | 52.9% [39.8, 65.7] (n = 102) | 55.2% [43.7, 66.2] (n = 134) | 100.0% [96.4, 100.0] (n = 102) | 21.6% [12.5, 34.7] (n = 102) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 798 | 707 | 52.5% [47.4, 57.5] (n = 707) | 53.9% [49.2, 58.5] (n = 798) | 0.8% [0.3, 2.5] (n = 707) | 0.6% [0.2, 2.0] (n = 707) |  |
| mage_alchemist | Mage | STRONG | 18 | 76 | 50 | 52.0% [33.6, 69.8] (n = 50) | 46.1% [31.8, 60.9] (n = 76) | 100.0% [92.9, 100.0] (n = 50) | 18.0% [7.8, 36.4] (n = 50) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 72 | 50 | 52.0% [33.5, 70.0] (n = 50) | 47.2% [32.0, 63.0] (n = 72) | 100.0% [92.9, 100.0] (n = 50) | 32.0% [17.2, 51.6] (n = 50) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 208 | 141 | 51.8% [40.5, 62.9] (n = 141) | 54.8% [45.5, 63.8] (n = 208) | 75.2% [64.0, 83.8] (n = 141) | 15.6% [9.0, 25.7] (n = 141) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 50 | 29 | 51.7% [28.6, 74.1] (n = 29) | 68.0% [48.4, 82.8] (n = 50) | 100.0% [88.3, 100.0] (n = 29) | 48.1% [25.2, 71.9] (n = 27) |  |
| undead_banshee | Undead | STRONG | 18 | 100 | 58 | 51.7% [34.4, 68.6] (n = 58) | 41.0% [28.6, 54.7] (n = 100) | 100.0% [93.8, 100.0] (n = 58) | 37.9% [22.7, 56.0] (n = 58) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 362 | 296 | 51.4% [43.4, 59.2] (n = 296) | 52.5% [45.5, 59.4] (n = 362) | 70.3% [62.1, 77.3] (n = 296) | 12.5% [8.1, 18.8] (n = 296) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 330 | 277 | 51.3% [43.1, 59.4] (n = 277) | 46.7% [39.5, 53.9] (n = 330) | 89.2% [82.9, 93.3] (n = 277) | 15.2% [10.3, 21.8] (n = 277) |  |
| beast_silverback | Beast | MODERATE | 20 | 244 | 211 | 51.2% [41.9, 60.4] (n = 211) | 50.4% [41.7, 59.1] (n = 244) | 26.1% [18.7, 35.0] (n = 211) | 6.2% [3.0, 12.3] (n = 211) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 518 | 415 | 50.8% [44.3, 57.3] (n = 415) | 54.2% [48.5, 59.9] (n = 518) | 44.6% [38.1, 51.2] (n = 415) | 22.9% [17.8, 29.0] (n = 415) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 94 | 67 | 50.7% [34.7, 66.7] (n = 67) | 48.9% [35.3, 62.8] (n = 94) | 29.9% [17.1, 46.7] (n = 67) | 16.4% [7.7, 31.7] (n = 67) |  |
| mage_star_sage | Mage | MODERATE | 20 | 182 | 158 | 50.6% [40.0, 61.2] (n = 158) | 49.5% [39.5, 59.4] (n = 182) | 49.4% [38.6, 60.2] (n = 158) | 14.6% [8.5, 23.8] (n = 158) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 306 | 265 | 50.6% [42.3, 58.8] (n = 265) | 47.7% [40.0, 55.5] (n = 306) | 100.0% [98.6, 100.0] (n = 265) | 9.4% [5.6, 15.4] (n = 265) |  |
| mage_ley_walker | Mage | WEAK | 21 | 302 | 244 | 50.4% [41.7, 59.1] (n = 244) | 50.3% [42.7, 57.9] (n = 302) | 39.8% [31.5, 48.7] (n = 244) | 13.5% [8.7, 20.5] (n = 244) |  |
| mech_logic_core | Mech | MODERATE | 20 | 440 | 344 | 50.0% [42.6, 57.4] (n = 344) | 46.6% [40.3, 53.0] (n = 440) | 56.1% [48.7, 63.2] (n = 344) | 16.9% [12.0, 23.2] (n = 344) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 152 | 108 | 50.0% [37.8, 62.2] (n = 108) | 46.1% [36.0, 56.4] (n = 152) | 38.0% [26.9, 50.4] (n = 108) | 10.2% [4.8, 20.5] (n = 108) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 96 | 66 | 50.0% [34.1, 65.9] (n = 66) | 49.0% [35.6, 62.5] (n = 96) | 66.7% [49.6, 80.3] (n = 66) | 40.9% [26.1, 57.5] (n = 66) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 318 | 257 | 49.4% [41.1, 57.8] (n = 257) | 52.2% [44.9, 59.4] (n = 318) | 40.9% [32.8, 49.5] (n = 257) | 8.6% [4.9, 14.6] (n = 257) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 836 | 681 | 48.9% [43.8, 54.1] (n = 681) | 51.4% [47.0, 55.9] (n = 836) | 0.0% [0.0, 0.6] (n = 681) | 5.1% [3.3, 8.0] (n = 681) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 408 | 354 | 48.9% [41.7, 56.1] (n = 354) | 49.3% [42.6, 56.0] (n = 408) | 33.1% [26.5, 40.3] (n = 354) | 1.4% [0.5, 4.2] (n = 354) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 70 | 43 | 48.8% [29.6, 68.4] (n = 43) | 54.3% [38.6, 69.1] (n = 70) | 95.3% [77.8, 99.2] (n = 43) | 37.2% [20.7, 57.4] (n = 43) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 316 | 274 | 48.5% [40.7, 56.5] (n = 274) | 44.9% [37.7, 52.4] (n = 316) | 44.5% [36.6, 52.8] (n = 274) | 6.6% [3.6, 11.8] (n = 274) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 194 | 165 | 48.5% [38.0, 59.1] (n = 165) | 50.0% [40.4, 59.6] (n = 194) | 61.2% [50.3, 71.1] (n = 165) | 15.8% [9.6, 24.8] (n = 165) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 420 | 363 | 48.2% [41.2, 55.3] (n = 363) | 51.9% [45.3, 58.4] (n = 420) | 44.4% [37.5, 51.4] (n = 363) | 10.5% [6.9, 15.7] (n = 363) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 174 | 135 | 48.1% [36.7, 59.7] (n = 135) | 48.9% [39.0, 58.8] (n = 174) | 94.1% [85.7, 97.7] (n = 135) | 25.9% [17.2, 37.1] (n = 135) |  |
| mech_gear_scout | Mech | WEAK | 21 | 732 | 570 | 48.1% [42.5, 53.7] (n = 570) | 46.4% [41.8, 51.2] (n = 732) | 97.9% [95.5, 99.0] (n = 570) | 16.5% [12.8, 21.0] (n = 570) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 356 | 308 | 48.1% [40.4, 55.8] (n = 308) | 51.7% [44.5, 58.8] (n = 356) | 26.3% [20.0, 33.7] (n = 308) | 10.1% [6.3, 15.7] (n = 308) |  |
| celestial_radiant_archon | Celestial | STRONG | 17 | 70 | 46 | 47.8% [29.2, 67.0] (n = 46) | 51.4% [35.6, 67.0] (n = 70) | 95.7% [79.0, 99.2] (n = 46) | 17.4% [7.0, 37.1] (n = 46) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 272 | 233 | 47.6% [39.0, 56.4] (n = 233) | 47.1% [39.2, 55.1] (n = 272) | 18.9% [12.8, 27.0] (n = 233) | 2.6% [0.9, 7.4] (n = 231) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 144 | 105 | 47.6% [35.0, 60.6] (n = 105) | 50.0% [38.9, 61.1] (n = 144) | 6.7% [2.6, 16.3] (n = 105) | 4.8% [1.6, 13.5] (n = 105) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 130 | 99 | 47.5% [34.4, 60.9] (n = 99) | 58.5% [46.5, 69.5] (n = 130) | 77.8% [64.4, 87.1] (n = 99) | 9.1% [3.9, 19.9] (n = 99) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 300 | 253 | 47.0% [38.6, 55.6] (n = 253) | 48.3% [40.7, 56.0] (n = 300) | 25.3% [18.5, 33.6] (n = 253) | 5.1% [2.5, 10.3] (n = 253) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 302 | 258 | 46.9% [38.7, 55.3] (n = 258) | 48.3% [40.9, 55.8] (n = 302) | 9.7% [5.7, 16.0] (n = 258) | 2.3% [0.8, 6.6] (n = 258) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 158 | 124 | 46.8% [34.9, 59.0] (n = 124) | 50.6% [40.0, 61.2] (n = 158) | 83.1% [72.1, 90.3] (n = 124) | 13.1% [6.8, 23.8] (n = 122) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 44 | 28 | 46.4% [24.7, 69.6] (n = 28) | 65.9% [45.6, 81.7] (n = 44) | 100.0% [87.9, 100.0] (n = 28) | 39.3% [19.4, 63.5] (n = 28) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 372 | 321 | 46.4% [39.1, 53.9] (n = 321) | 42.7% [36.0, 49.7] (n = 372) | 0.0% [0.0, 1.2] (n = 321) | 0.0% [0.0, 1.2] (n = 321) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 136 | 95 | 46.3% [33.2, 59.9] (n = 95) | 44.1% [33.1, 55.7] (n = 136) | 95.8% [85.9, 98.8] (n = 95) | 16.8% [9.0, 29.3] (n = 95) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 70 | 50 | 46.0% [28.6, 64.4] (n = 50) | 51.4% [35.6, 67.0] (n = 70) | 100.0% [92.9, 100.0] (n = 50) | 26.0% [13.1, 45.0] (n = 50) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 252 | 220 | 45.9% [36.9, 55.2] (n = 220) | 56.7% [48.1, 65.0] (n = 252) | 22.3% [15.5, 30.9] (n = 220) | 2.7% [0.9, 7.7] (n = 220) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 790 | 643 | 45.6% [40.4, 50.9] (n = 643) | 45.6% [41.1, 50.2] (n = 790) | 63.9% [58.5, 69.0] (n = 643) | 16.0% [12.6, 20.2] (n = 643) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 296 | 252 | 45.2% [37.1, 53.6] (n = 252) | 51.7% [44.0, 59.3] (n = 296) | 38.1% [30.0, 47.0] (n = 252) | 6.3% [3.3, 11.8] (n = 252) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 368 | 320 | 45.0% [37.6, 52.6] (n = 320) | 45.1% [38.3, 52.1] (n = 368) | 23.8% [17.8, 31.0] (n = 320) | 1.9% [0.7, 4.9] (n = 320) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 210 | 158 | 44.9% [34.6, 55.7] (n = 158) | 44.8% [35.7, 54.2] (n = 210) | 23.4% [15.5, 33.8] (n = 158) | 5.7% [2.4, 12.9] (n = 158) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 446 | 385 | 44.9% [38.3, 51.7] (n = 385) | 57.4% [51.0, 63.5] (n = 446) | 0.0% [0.0, 1.0] (n = 385) | 0.0% [0.0, 1.0] (n = 385) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 146 | 130 | 44.6% [33.2, 56.7] (n = 130) | 54.1% [42.8, 65.0] (n = 146) | 96.9% [89.5, 99.2] (n = 130) | 15.4% [8.6, 26.1] (n = 130) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 224 | 162 | 44.4% [34.2, 55.1] (n = 162) | 46.9% [38.1, 55.9] (n = 224) | 46.3% [35.9, 57.0] (n = 162) | 14.8% [8.7, 24.1] (n = 162) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 306 | 243 | 44.4% [36.0, 53.3] (n = 243) | 45.4% [37.9, 53.2] (n = 306) | 53.1% [44.3, 61.7] (n = 243) | 14.0% [9.0, 21.1] (n = 243) |  |
| mech_steam_golem | Mech | WEAK | 21 | 292 | 271 | 44.3% [36.4, 52.5] (n = 271) | 49.7% [41.9, 57.4] (n = 292) | 7.4% [4.1, 13.1] (n = 271) | 0.7% [0.1, 4.1] (n = 271) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 294 | 252 | 44.0% [35.7, 52.8] (n = 252) | 47.6% [39.9, 55.5] (n = 294) | 40.5% [32.4, 49.1] (n = 252) | 8.7% [5.0, 14.9] (n = 252) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 164 | 116 | 44.0% [32.0, 56.7] (n = 116) | 52.4% [41.8, 62.9] (n = 164) | 21.6% [13.0, 33.6] (n = 116) | 3.4% [1.0, 11.7] (n = 116) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 62 | 41 | 43.9% [25.6, 64.0] (n = 41) | 41.9% [26.4, 59.2] (n = 62) | 100.0% [91.4, 100.0] (n = 41) | 9.8% [2.7, 29.5] (n = 41) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 142 | 105 | 43.8% [31.4, 57.0] (n = 105) | 45.8% [34.9, 57.0] (n = 142) | 31.4% [20.6, 44.8] (n = 105) | 7.6% [3.0, 18.0] (n = 105) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 312 | 279 | 43.4% [35.6, 51.5] (n = 279) | 48.1% [40.6, 55.6] (n = 312) | 24.7% [18.2, 32.6] (n = 279) | 3.6% [1.5, 8.1] (n = 279) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 308 | 260 | 43.1% [35.0, 51.6] (n = 260) | 51.9% [44.4, 59.4] (n = 308) | 10.8% [6.5, 17.3] (n = 260) | 6.2% [3.1, 11.7] (n = 260) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 288 | 251 | 43.0% [34.6, 51.8] (n = 251) | 47.9% [40.1, 55.9] (n = 288) | 98.4% [94.4, 99.6] (n = 251) | 19.9% [14.0, 27.6] (n = 251) |  |
| mech_power_converter | Mech | MODERATE | 19 | 128 | 86 | 43.0% [29.5, 57.6] (n = 86) | 53.9% [41.9, 65.5] (n = 128) | 100.0% [95.7, 100.0] (n = 86) | 19.8% [10.7, 33.6] (n = 86) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 328 | 298 | 43.0% [35.3, 51.0] (n = 298) | 43.3% [36.1, 50.8] (n = 328) | 27.2% [20.7, 34.9] (n = 298) | 8.4% [5.0, 13.8] (n = 298) |  |
| undead_revenant | Undead | MODERATE | 19 | 138 | 96 | 42.7% [30.1, 56.4] (n = 96) | 45.7% [34.8, 56.9] (n = 138) | 25.0% [15.1, 38.5] (n = 96) | 12.5% [6.0, 24.4] (n = 96) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 72 | 40 | 42.5% [24.2, 63.1] (n = 40) | 48.6% [33.4, 64.1] (n = 72) | 100.0% [91.2, 100.0] (n = 40) | 37.5% [20.3, 58.5] (n = 40) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 360 | 339 | 42.2% [35.2, 49.5] (n = 339) | 45.0% [38.1, 52.1] (n = 360) | 21.5% [16.0, 28.3] (n = 339) | 0.0% [0.0, 1.1] (n = 339) |  |
| beast_den_mother | Beast | MODERATE | 20 | 220 | 171 | 42.1% [32.3, 52.6] (n = 171) | 50.0% [40.8, 59.2] (n = 220) | 67.3% [56.8, 76.3] (n = 171) | 5.9% [2.8, 12.1] (n = 169) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 314 | 253 | 41.9% [33.8, 50.5] (n = 253) | 45.2% [37.8, 52.9] (n = 314) | 40.3% [32.2, 49.0] (n = 253) | 8.7% [5.0, 14.7] (n = 253) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 138 | 125 | 41.6% [30.4, 53.7] (n = 125) | 47.8% [36.6, 59.3] (n = 138) | 25.6% [16.1, 38.2] (n = 125) | 8.0% [3.5, 17.2] (n = 125) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 29 | 41.4% [20.7, 65.7] (n = 29) | 40.7% [24.5, 59.3] (n = 54) | 93.1% [69.4, 98.8] (n = 29) | 41.4% [20.7, 65.7] (n = 29) |  |
| mech_siege_frame | Mech | STRONG | 17 | 216 | 160 | 41.3% [31.2, 52.1] (n = 160) | 38.9% [30.3, 48.2] (n = 216) | 66.3% [55.4, 75.7] (n = 160) | 16.3% [10.0, 25.3] (n = 160) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 316 | 267 | 40.8% [33.0, 49.1] (n = 267) | 50.0% [42.4, 57.6] (n = 316) | 33.3% [25.8, 41.8] (n = 267) | 14.6% [9.7, 21.5] (n = 267) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 198 | 160 | 40.6% [30.5, 51.6] (n = 160) | 38.9% [30.0, 48.6] (n = 198) | 0.0% [0.0, 2.3] (n = 160) | 0.0% [0.0, 2.3] (n = 160) |  |
| undead_wraith | Undead | MODERATE | 19 | 140 | 109 | 40.4% [28.7, 53.2] (n = 109) | 44.3% [33.4, 55.8] (n = 140) | 35.8% [24.5, 48.9] (n = 109) | 12.8% [6.6, 23.7] (n = 109) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 282 | 246 | 40.2% [32.1, 48.9] (n = 246) | 42.9% [35.3, 50.9] (n = 282) | 32.5% [24.8, 41.3] (n = 246) | 4.9% [2.3, 10.2] (n = 246) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 127 | 40.2% [29.0, 52.4] (n = 127) | 46.2% [35.7, 57.1] (n = 158) | 46.5% [34.8, 58.5] (n = 127) | 14.2% [7.8, 24.4] (n = 127) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 780 | 659 | 40.1% [35.1, 45.2] (n = 659) | 46.3% [41.8, 50.8] (n = 780) | 28.1% [23.5, 33.1] (n = 659) | 7.0% [4.7, 10.2] (n = 659) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 124 | 98 | 39.8% [27.7, 53.3] (n = 98) | 46.0% [34.8, 57.6] (n = 124) | 55.1% [41.6, 67.9] (n = 98) | 10.4% [4.5, 22.2] (n = 96) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 196 | 172 | 39.5% [29.9, 50.1] (n = 172) | 45.9% [36.5, 55.7] (n = 196) | 1.2% [0.2, 6.3] (n = 172) | 1.2% [0.2, 6.3] (n = 172) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 334 | 289 | 39.4% [32.0, 47.4] (n = 289) | 42.8% [35.8, 50.1] (n = 334) | 8.3% [4.9, 13.8] (n = 289) | 2.8% [1.1, 6.5] (n = 289) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 126 | 84 | 39.3% [26.2, 54.2] (n = 84) | 38.9% [28.1, 50.9] (n = 126) | 56.0% [41.2, 69.7] (n = 84) | 22.6% [13.0, 36.4] (n = 84) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 60 | 46 | 39.1% [22.2, 59.2] (n = 46) | 48.3% [31.9, 65.1] (n = 60) | 95.7% [79.0, 99.2] (n = 46) | 34.8% [18.8, 55.1] (n = 46) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 58 | 46 | 39.1% [22.2, 59.2] (n = 46) | 37.9% [22.7, 56.0] (n = 58) | 95.7% [79.0, 99.2] (n = 46) | 13.0% [5.0, 29.9] (n = 46) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 138 | 114 | 38.6% [27.2, 51.3] (n = 114) | 49.3% [38.1, 60.5] (n = 138) | 96.5% [88.3, 99.0] (n = 114) | 13.2% [6.8, 24.1] (n = 114) |  |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 91 | 38.5% [26.1, 52.5] (n = 91) | 41.4% [30.6, 53.1] (n = 128) | 34.1% [21.7, 49.0] (n = 91) | 9.9% [4.3, 21.1] (n = 91) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 74 | 52 | 38.5% [22.4, 57.5] (n = 52) | 48.6% [33.4, 64.1] (n = 74) | 96.2% [81.1, 99.3] (n = 52) | 23.1% [11.0, 42.1] (n = 52) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 82 | 58 | 37.9% [22.7, 56.0] (n = 58) | 53.7% [38.7, 67.9] (n = 82) | 100.0% [93.8, 100.0] (n = 58) | 20.7% [9.8, 38.4] (n = 58) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 24 | 37.5% [17.1, 63.5] (n = 24) | 47.8% [29.2, 67.0] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 20.8% [7.2, 47.2] (n = 24) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 124 | 96 | 37.5% [25.2, 51.6] (n = 96) | 41.9% [30.5, 54.3] (n = 124) | 95.8% [86.0, 98.9] (n = 96) | 18.8% [10.2, 31.9] (n = 96) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 134 | 92 | 37.0% [24.7, 51.2] (n = 92) | 44.8% [33.8, 56.3] (n = 134) | 78.3% [64.3, 87.8] (n = 92) | 25.0% [14.9, 38.8] (n = 92) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 250 | 185 | 36.8% [27.6, 47.0] (n = 185) | 47.6% [39.2, 56.1] (n = 250) | 95.7% [89.4, 98.3] (n = 185) | 8.8% [4.5, 16.5] (n = 181) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 306 | 253 | 36.4% [28.5, 45.0] (n = 253) | 44.8% [37.3, 52.4] (n = 306) | 12.3% [7.7, 19.0] (n = 253) | 4.7% [2.2, 9.9] (n = 253) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 164 | 123 | 35.8% [25.2, 48.0] (n = 123) | 47.6% [37.2, 58.1] (n = 164) | 100.0% [97.0, 100.0] (n = 123) | 10.6% [5.4, 19.8] (n = 123) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 138 | 93 | 35.5% [23.0, 50.3] (n = 93) | 48.6% [37.4, 59.9] (n = 138) | 25.8% [15.4, 40.0] (n = 93) | 2.2% [0.4, 11.2] (n = 93) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 262 | 227 | 35.2% [27.3, 44.1] (n = 227) | 51.9% [43.7, 60.0] (n = 262) | 27.8% [20.5, 36.4] (n = 227) | 6.6% [3.5, 12.3] (n = 227) | low |
| mage_battle_mage | Mage | WEAK | 21 | 256 | 219 | 34.7% [26.5, 43.9] (n = 219) | 43.0% [35.0, 51.3] (n = 256) | 26.0% [18.7, 35.0] (n = 219) | 2.3% [0.7, 6.8] (n = 219) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 46 | 30 | 33.3% [15.2, 58.3] (n = 30) | 47.8% [29.2, 67.0] (n = 46) | 86.7% [62.1, 96.3] (n = 30) | 20.0% [7.0, 45.2] (n = 30) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 36 | 33.3% [16.3, 56.3] (n = 36) | 40.6% [25.5, 57.7] (n = 64) | 100.0% [90.4, 100.0] (n = 36) | 11.8% [3.3, 34.3] (n = 34) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 116 | 75 | 33.3% [20.5, 49.3] (n = 75) | 53.4% [41.0, 65.5] (n = 116) | 26.7% [15.1, 42.6] (n = 75) | 10.7% [4.2, 24.5] (n = 75) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 120 | 102 | 33.3% [21.9, 47.2] (n = 102) | 49.2% [37.2, 61.2] (n = 120) | 43.1% [30.7, 56.5] (n = 102) | 7.8% [3.1, 18.5] (n = 102) |  |
| undead_restless_shade | Undead | WEAK | 21 | 264 | 223 | 31.8% [24.1, 40.7] (n = 223) | 37.5% [29.8, 45.8] (n = 264) | 71.7% [62.8, 79.3] (n = 223) | 10.8% [6.5, 17.4] (n = 223) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 110 | 92 | 31.5% [20.1, 45.7] (n = 92) | 41.8% [29.9, 54.7] (n = 110) | 37.0% [24.5, 51.4] (n = 92) | 3.3% [0.8, 11.7] (n = 92) |  |
| mech_assimilator | Mech | STRONG | 18 | 78 | 54 | 31.5% [17.5, 49.9] (n = 54) | 46.2% [31.6, 61.4] (n = 78) | 85.2% [67.5, 94.1] (n = 54) | 24.1% [12.1, 42.2] (n = 54) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 15 | 52 | 26 | 30.8% [12.7, 57.6] (n = 26) | 46.2% [28.8, 64.5] (n = 52) | 100.0% [87.1, 100.0] (n = 26) | 19.2% [6.6, 44.5] (n = 26) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 98 | 69 | 30.4% [17.8, 47.0] (n = 69) | 42.9% [30.0, 56.7] (n = 98) | 44.9% [29.9, 60.9] (n = 69) | 14.5% [6.4, 29.7] (n = 69) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 840 | 733 | 29.9% [25.5, 34.7] (n = 733) | 47.4% [42.9, 51.9] (n = 840) | 24.8% [20.8, 29.4] (n = 733) | 4.5% [2.8, 7.1] (n = 733) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 140 | 94 | 29.8% [18.6, 44.0] (n = 94) | 47.9% [36.8, 59.1] (n = 140) | 66.0% [51.7, 77.8] (n = 94) | 10.6% [4.6, 22.6] (n = 94) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 140 | 105 | 28.6% [18.3, 41.6] (n = 105) | 41.4% [30.8, 53.0] (n = 140) | 98.1% [90.2, 99.7] (n = 105) | 5.7% [2.1, 14.3] (n = 105) | low |
| mech_sentry_turret | Mech | MODERATE | 19 | 312 | 259 | 28.6% [21.6, 36.7] (n = 259) | 36.9% [29.8, 44.5] (n = 312) | 17.8% [12.1, 25.3] (n = 259) | 2.3% [0.8, 6.6] (n = 259) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 102 | 58 | 27.6% [14.7, 45.7] (n = 58) | 43.1% [30.5, 56.7] (n = 102) | 100.0% [93.8, 100.0] (n = 58) | 13.8% [5.5, 30.6] (n = 58) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 124 | 80 | 27.5% [16.1, 42.8] (n = 80) | 40.3% [29.2, 52.6] (n = 124) | 100.0% [95.4, 100.0] (n = 80) | 2.6% [0.5, 13.2] (n = 78) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 162 | 118 | 26.3% [16.8, 38.6] (n = 118) | 35.8% [26.4, 46.4] (n = 162) | 52.5% [40.3, 64.5] (n = 118) | 6.8% [2.8, 15.3] (n = 118) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 172 | 104 | 26.0% [16.1, 39.1] (n = 104) | 45.3% [35.4, 55.7] (n = 172) | 49.0% [36.0, 62.2] (n = 104) | 9.6% [4.2, 20.6] (n = 104) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 150 | 108 | 24.1% [14.8, 36.6] (n = 108) | 38.0% [27.9, 49.2] (n = 150) | 71.3% [58.3, 81.5] (n = 108) | 7.4% [3.1, 16.7] (n = 108) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 874 | 44.7% [40.3, 49.2] (n = 874) | 18.0% [14.8, 21.7] (n = 874) |
| beast-feral-rage | Beast | 84 | 77.4% [63.1, 87.3] (n = 84) | 16.7% [8.3, 30.6] (n = 84) |
| beast-pack-call | Beast | 68 | 85.3% [71.0, 93.2] (n = 68) | 32.4% [19.5, 48.6] (n = 68) |
| beast-savage-bite | Beast | 54 | 90.7% [75.4, 96.9] (n = 54) | 22.2% [10.6, 40.8] (n = 54) |
| celestial-divine-blessing | Celestial | 84 | 77.4% [63.4, 87.1] (n = 84) | 26.2% [15.6, 40.5] (n = 84) |
| celestial-last-light | Celestial | 67 | 83.6% [68.3, 92.3] (n = 67) | 19.4% [9.9, 34.4] (n = 67) |
| celestial-purify | Celestial | 95 | 67.4% [53.6, 78.7] (n = 95) | 11.6% [5.3, 23.3] (n = 95) |
| demon-blood-pact | Demon | 72 | 65.3% [49.2, 78.5] (n = 72) | 19.4% [9.8, 35.0] (n = 72) |
| demon-damnation | Demon | 46 | 60.9% [40.8, 77.8] (n = 46) | 13.6% [4.7, 33.3] (n = 44) |
| demon-hex-of-ruin | Demon | 74 | 56.8% [40.9, 71.3] (n = 74) | 10.8% [4.3, 24.7] (n = 74) |
| dragon-dragonfire | Dragon | 114 | 73.7% [61.0, 83.4] (n = 114) | 27.2% [17.4, 39.8] (n = 114) |
| dragon-dragonscale | Dragon | 95 | 74.7% [61.5, 84.6] (n = 95) | 14.7% [7.3, 27.5] (n = 95) |
| dragon-tyrants-roar | Dragon | 104 | 52.9% [40.0, 65.4] (n = 104) | 13.5% [6.7, 25.3] (n = 104) |
| flame-blade | universal | 2349 | 49.2% [46.7, 51.6] (n = 2349) | 20.7% [18.6, 23.0] (n = 2349) |
| iron-fortress | universal | 1502 | 49.0% [45.8, 52.2] (n = 1502) | 21.6% [19.0, 24.5] (n = 1502) |
| knight-aegis | Knight | 58 | 65.5% [47.3, 80.1] (n = 58) | 14.3% [5.7, 31.5] (n = 56) |
| knight-hold-the-line | Knight | 40 | 85.0% [64.0, 94.8] (n = 40) | 11.8% [3.3, 34.3] (n = 34) |
| knight-rally-banner | Knight | 80 | 95.0% [83.5, 98.6] (n = 80) | 40.0% [26.3, 55.4] (n = 80) |
| lightning-dash | universal | 869 | 46.4% [41.9, 50.9] (n = 869) | 20.3% [16.8, 24.1] (n = 869) |
| mage-arcane-surge | Mage | 67 | 80.6% [64.8, 90.3] (n = 67) | 53.7% [37.6, 69.1] (n = 67) |
| mage-counterspell | Mage | 74 | 82.4% [68.6, 91.0] (n = 74) | 55.4% [40.3, 69.6] (n = 74) |
| mage-transmutation | Mage | 55 | 41.8% [25.8, 59.7] (n = 55) | 12.7% [5.0, 29.0] (n = 55) |
| mech-adaptive-shift | Mech | 72 | 50.0% [34.5, 65.5] (n = 72) | 8.3% [2.9, 21.8] (n = 72) |
| mech-countermeasure | Mech | 73 | 69.9% [53.7, 82.2] (n = 73) | 32.9% [19.9, 49.1] (n = 73) |
| mech-overclock | Mech | 82 | 75.6% [61.0, 86.0] (n = 82) | 39.0% [25.9, 53.9] (n = 82) |
| mirror-curse | universal | 870 | 32.3% [28.3, 36.6] (n = 870) | 15.6% [12.6, 19.2] (n = 870) |
| ninja-assassins-mark | Ninja | 72 | 61.1% [44.9, 75.2] (n = 72) | 25.0% [13.7, 41.1] (n = 72) |
| ninja-shadow-feint | Ninja | 81 | 67.9% [52.5, 80.2] (n = 81) | 40.7% [27.2, 55.8] (n = 81) |
| ninja-smoke-screen | Ninja | 78 | 66.7% [51.0, 79.4] (n = 78) | 28.2% [16.5, 43.8] (n = 78) |
| pirate-broadside | Pirate | 68 | 57.4% [41.1, 72.2] (n = 68) | 25.0% [13.7, 41.2] (n = 68) |
| pirate-plunder | Pirate | 51 | 68.6% [49.3, 83.1] (n = 51) | 35.3% [19.9, 54.6] (n = 51) |
| pirate-victory-rum | Pirate | 64 | 64.1% [47.1, 78.1] (n = 64) | 18.8% [8.9, 35.3] (n = 64) |
| samurai-focused-strike | Samurai | 64 | 53.1% [36.4, 69.1] (n = 64) | 18.8% [8.9, 35.3] (n = 64) |
| samurai-perfect-parry | Samurai | 92 | 68.5% [54.3, 79.9] (n = 92) | 17.4% [9.1, 30.7] (n = 92) |
| samurai-unwavering-blade | Samurai | 78 | 80.8% [66.2, 90.0] (n = 78) | 25.6% [14.6, 41.1] (n = 78) |
| spell-shield | universal | 821 | 34.7% [30.5, 39.2] (n = 821) | 12.2% [9.3, 15.7] (n = 805) |
| spirit-mind-fog | Spirit | 68 | 75.0% [58.8, 86.3] (n = 68) | 62.1% [45.4, 76.4] (n = 66) |
| spirit-phantom-ward | Spirit | 61 | 54.1% [37.0, 70.3] (n = 61) | 3.3% [0.6, 16.4] (n = 61) |
| spirit-spirit-silence | Spirit | 92 | 78.3% [64.4, 87.7] (n = 92) | 27.6% [16.6, 42.3] (n = 87) |
| time-snare | universal | 811 | 44.0% [39.4, 48.7] (n = 811) | 20.0% [16.5, 24.0] (n = 811) |
| undead-deathless | Undead | 73 | 54.8% [39.9, 68.9] (n = 73) | 14.5% [6.5, 29.2] (n = 69) |
| undead-grave-chill | Undead | 84 | 58.3% [43.5, 71.8] (n = 84) | 23.8% [13.5, 38.5] (n = 84) |
| undead-raise-the-fallen | Undead | 74 | 68.9% [53.6, 81.0] (n = 74) | 20.3% [10.8, 34.8] (n = 74) |
| weakening-curse | universal | 786 | 40.8% [36.2, 45.6] (n = 786) | 17.9% [14.6, 21.8] (n = 782) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 30569 |
| Duels per set | 3: 3422 (42.8%); 4: 2587 (32.3%); 5: 1991 (24.9%) |
| Seat 1 wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 30569) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 30569) |
| Tie-breaks | FINAL_SPEED: 1323 (4.3%); NONE: 29015 (94.9%); PRIORITY_MARKER: 231 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5766 | 4604 | 54.5% [52.5, 56.4] (n = 4604) |
| Celestial | 29204 | 10172 | 7907 | 53.7% [52.3, 55.1] (n = 7907) |
| Demon | 16856 | 5284 | 4061 | 48.2% [46.2, 50.3] (n = 4061) |
| Dragon | 28740 | 9234 | 6993 | 46.9% [45.3, 48.5] (n = 6993) |
| Knight | 16120 | 5162 | 3901 | 50.4% [48.2, 52.6] (n = 3901) |
| Mage | 15364 | 4888 | 3712 | 45.5% [43.2, 47.8] (n = 3712) |
| Mech | 26900 | 8762 | 6282 | 44.4% [42.7, 46.0] (n = 6282) |
| Ninja | 16412 | 5530 | 4221 | 52.8% [50.6, 54.9] (n = 4221) |
| Pirate | 15360 | 5106 | 3958 | 48.9% [46.7, 51.0] (n = 3958) |
| Samurai | 16200 | 5668 | 4330 | 49.2% [47.1, 51.3] (n = 4330) |
| Spirit | 26996 | 9342 | 7235 | 53.9% [52.4, 55.4] (n = 7235) |
| Undead | 15388 | 5086 | 3934 | 49.4% [47.3, 51.5] (n = 3934) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 1310 | 28.9% [25.9, 32.2] (n = 1310) |
| 2+1+1+1 | 3542 | 36.7% [34.7, 38.7] (n = 3542) |
| 2+2+1 | 2644 | 48.6% [46.3, 51.0] (n = 2644) |
| 3+1+1 | 1402 | 48.9% [45.4, 52.4] (n = 1402) |
| 3+2 | 5098 | 62.2% [60.6, 63.8] (n = 5098) |
| 4+1 | 1834 | 56.8% [53.9, 59.7] (n = 1834) |
| 5 | 170 | 80.0% [70.5, 87.0] (n = 170) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8258 |
| partnership qualifies | 3344 |
| two factions with two fighters, not partners | 4398 |

| Deck archetype | Set win rate |
|---|---|
| duo | 69.7% [67.9, 71.5] (n = 3208) |
| pair-duo | 54.0% [52.2, 55.7] (n = 3276) |
| quad | 45.6% [43.6, 47.5] (n = 3220) |
| random | 33.4% [31.6, 35.2] (n = 3188) |
| ready | 47.1% [45.3, 49.0] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 61138 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 21266 | 34.8% | 21064 | 65 | 137 | 50.6% [49.8, 51.3] (n = 21266) |
| tier II | 20306 | 33.2% | 20229 | 77 | 0 | 60.1% [59.3, 61.0] (n = 20306) |
| tier III | 649 | 1.1% | 643 | 6 | 0 | 68.1% [62.3, 73.4] (n = 649) |
| partnership | 11945 | 19.5% | 11878 | 47 | 20 | 63.8% [62.6, 65.0] (n = 11945) |
| pair same-faction | 9958 | 16.3% | 9938 | 16 | 4 | 59.6% [58.5, 60.8] (n = 9958) |
| pair cross-faction | 11706 | 19.1% | 11649 | 31 | 26 | 56.9% [55.8, 58.0] (n = 11706) |
| chain 1-faction | 2645 | 4.3% | 2637 | 8 | 0 | 71.8% [69.4, 74.0] (n = 2645) |
| chain 2-faction | 427 | 0.7% | 425 | 2 | 0 | 76.8% [70.6, 82.1] (n = 427) |
| chain 3-faction | 32 | 0.1% | 32 | 0 | 0 | 50.0% [28.0, 72.0] (n = 32) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21664 / 3104 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 451 (14.5%); pair same-faction: 2645 (85.2%) |
| Most selected synergies | celestial-host-i (3209), spirit-veil-i (2846), dragon-roost-i (2516), celestial-host-ii (2510), mech-assembly-i (2275), dragon-roost-ii (2048), spirit-veil-ii (1985), beast-wild-pack-ii (1803) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 14254 (23.3%); 1: 23175 (37.9%); 2: 15368 (25.1%); 3: 8341 (13.6%) |
| Duel win rate with 0 synergies | 35.0% [34.0, 36.0] (n = 14254) |
| Duel win rate with 1 synergies | 46.7% [46.0, 47.4] (n = 23175) |
| Duel win rate with 2 synergies | 60.1% [59.2, 61.0] (n = 15368) |
| Duel win rate with 3 synergies | 66.2% [64.8, 67.6] (n = 8341) |
| Applied effects on a fighter | mean 3.04, sd 1.49 |
| Own sources with an applied effect | mean 2.23, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 20.3% [19.8, 20.7] (n = 46884) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 71; magic card: 58; own ability: 71; own magic: 58 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 652 (2.1%); no counter: 10263 (33.6%); one side's counter bonus applied: 19654 (64.3%) |
| The sole counter bonus wins the duel | 70.7% [69.8, 71.6] (n = 19654) |
| Counter cycle | normal: 30569 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 42.3% [42.0, 42.6] (n = 61138) |
| Side with magic wins | 63.5% [62.9, 64.0] (n = 25842) |
| Own magic decided the duel | 17.6% [17.0, 18.3] (n = 25784) |
| Suppressed committed magic | armor-shatter: 66; dragon-tyrants-roar: 4; flame-blade: 66; iron-fortress: 96; knight-hold-the-line: 2; lightning-dash: 32; mage-arcane-surge: 2; mech-countermeasure: 2; mirror-curse: 48; ninja-assassins-mark: 2; samurai-perfect-parry: 2; spell-shield: 46; time-snare: 68; undead-raise-the-fallen: 2; weakening-curse: 67 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2620 | 62.9% [60.4, 65.4] (n = 2620) |
| beast-feral-rage | 82 | 78.0% [63.2, 88.0] (n = 82) |
| beast-pack-call | 99 | 54.5% [41.3, 67.2] (n = 99) |
| beast-savage-bite | 71 | 43.7% [28.8, 59.7] (n = 71) |
| celestial-divine-blessing | 84 | 71.4% [56.4, 82.8] (n = 84) |
| celestial-last-light | 72 | 61.1% [44.9, 75.2] (n = 72) |
| celestial-purify | 229 | 32.8% [24.9, 41.7] (n = 229) |
| demon-blood-pact | 76 | 52.6% [37.3, 67.5] (n = 76) |
| demon-damnation | 68 | 32.4% [19.1, 49.2] (n = 68) |
| demon-hex-of-ruin | 82 | 59.8% [44.7, 73.2] (n = 82) |
| dragon-dragonfire | 247 | 36.8% [28.8, 45.7] (n = 247) |
| dragon-dragonscale | 82 | 46.3% [31.8, 61.5] (n = 82) |
| dragon-tyrants-roar | 101 | 44.6% [32.2, 57.6] (n = 101) |
| flame-blade | 4051 | 73.0% [71.2, 74.9] (n = 4051) |
| iron-fortress | 4016 | 71.4% [69.4, 73.2] (n = 4016) |
| knight-aegis | 82 | 40.2% [26.8, 55.3] (n = 82) |
| knight-hold-the-line | 91 | 62.6% [48.1, 75.2] (n = 91) |
| knight-rally-banner | 87 | 63.2% [48.7, 75.7] (n = 87) |
| lightning-dash | 2285 | 72.4% [69.9, 74.8] (n = 2285) |
| mage-arcane-surge | 124 | 49.2% [37.4, 61.0] (n = 124) |
| mage-counterspell | 64 | 46.9% [30.9, 63.6] (n = 64) |
| mage-transmutation | 74 | 35.1% [22.2, 50.8] (n = 74) |
| mech-adaptive-shift | 214 | 27.1% [19.7, 36.1] (n = 214) |
| mech-countermeasure | 103 | 33.0% [22.0, 46.3] (n = 103) |
| mech-overclock | 77 | 50.6% [35.6, 65.6] (n = 77) |
| mirror-curse | 2330 | 52.1% [49.4, 54.9] (n = 2330) |
| ninja-assassins-mark | 77 | 51.9% [36.6, 67.0] (n = 77) |
| ninja-shadow-feint | 68 | 61.8% [45.0, 76.1] (n = 68) |
| ninja-smoke-screen | 70 | 47.1% [31.9, 62.9] (n = 70) |
| pirate-broadside | 76 | 46.1% [31.5, 61.3] (n = 76) |
| pirate-plunder | 60 | 63.3% [45.5, 78.1] (n = 60) |
| pirate-victory-rum | 74 | 40.5% [26.3, 56.6] (n = 74) |
| samurai-focused-strike | 62 | 61.3% [43.8, 76.3] (n = 62) |
| samurai-perfect-parry | 74 | 54.1% [38.4, 69.0] (n = 74) |
| samurai-unwavering-blade | 71 | 49.3% [33.8, 64.9] (n = 71) |
| spell-shield | 2603 | 52.1% [49.6, 54.7] (n = 2603) |
| spirit-mind-fog | 227 | 47.1% [38.2, 56.2] (n = 227) |
| spirit-phantom-ward | 50 | 56.0% [37.8, 72.7] (n = 50) |
| spirit-spirit-silence | 66 | 45.5% [29.5, 62.4] (n = 66) |
| time-snare | 2228 | 67.6% [64.9, 70.2] (n = 2228) |
| undead-deathless | 70 | 50.0% [34.5, 65.5] (n = 70) |
| undead-grave-chill | 72 | 43.1% [28.9, 58.5] (n = 72) |
| undead-raise-the-fallen | 80 | 57.5% [41.9, 71.7] (n = 80) |
| weakening-curse | 2303 | 68.9% [66.2, 71.4] (n = 2303) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5890 (19.3%); chaotic-battlefield: 6284 (20.6%); heavy-fog: 6066 (19.8%); knights-kingdom: 6030 (19.7%); wind-festival: 6299 (20.6%) |
| Chosen by the previous loser | blood-moon: 4358; chaotic-battlefield: 4672; heavy-fog: 4374; knights-kingdom: 4494; wind-festival: 4671 |
| The chooser wins the duel | 40.6% [39.7, 41.6] (n = 22569) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.35, sd 4.67; max 58 |
| Loser's power | mean 29.29, sd 4.46 |
| Margin | mean 6.07, sd 4.46; max 29 |
| Final power quantiles (10/25/50/75/90%) | 25 / 29 / 32 / 36 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 5 / 9 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 62.5% [62.0, 63.0] (n = 36253) |
| strength MODERATE | 35.3% [34.3, 36.2] (n = 16136) |
| strength STRONG | 25.9% [24.3, 27.6] (n = 5446) |
| strength EXCEPTIONAL | 24.4% [22.4, 26.5] (n = 3303) |
| stat total 15 | 23.1% [20.3, 26.1] (n = 1577) |
| stat total 16 | 25.6% [22.8, 28.6] (n = 1726) |
| stat total 17 | 21.4% [19.1, 24.0] (n = 2112) |
| stat total 18 | 28.8% [26.7, 31.0] (n = 3334) |
| stat total 19 | 32.1% [30.9, 33.3] (n = 10912) |
| stat total 20 | 41.9% [40.1, 43.7] (n = 5224) |
| stat total 21 | 60.8% [60.2, 61.4] (n = 30257) |
| stat total 22 | 71.1% [69.5, 72.6] (n = 5996) |
| submitted stance ATTACK | 51.4% [50.7, 52.2] (n = 21912) |
| submitted stance DEFENSE | 52.2% [51.3, 53.0] (n = 20034) |
| submitted stance SPEED | 46.1% [45.3, 47.0] (n = 19192) |
| Own ability decisive (all fighters) | 9.1% [8.8, 9.4] (n = 61067) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| celestial_halo_guard | Celestial | WEAK | 22 | 2178 | 2040 | 76.0% [73.4, 78.5] (n = 2040) | 65.4% [62.8, 67.9] (n = 2178) | 20.5% [18.1, 23.1] (n = 2040) | 3.3% [2.4, 4.6] (n = 2040) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 590 | 544 | 75.2% [70.0, 79.8] (n = 544) | 62.2% [56.8, 67.3] (n = 590) | 37.5% [32.3, 43.0] (n = 544) | 12.1% [8.9, 16.3] (n = 544) | high |
| beast_cave_bear | Beast | WEAK | 21 | 614 | 567 | 72.5% [67.3, 77.2] (n = 567) | 61.9% [56.6, 66.9] (n = 614) | 73.4% [68.5, 77.7] (n = 567) | 7.9% [5.4, 11.5] (n = 567) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 512 | 475 | 72.2% [66.5, 77.3] (n = 475) | 64.5% [58.6, 69.9] (n = 512) | 72.6% [66.5, 78.0] (n = 475) | 11.2% [7.7, 15.8] (n = 475) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 482 | 448 | 70.5% [64.8, 75.7] (n = 448) | 62.0% [56.3, 67.4] (n = 482) | 89.3% [84.5, 92.7] (n = 448) | 10.0% [6.5, 15.2] (n = 448) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 790 | 728 | 69.9% [65.2, 74.2] (n = 728) | 62.8% [58.3, 67.1] (n = 790) | 4.4% [2.8, 6.9] (n = 728) | 0.5% [0.2, 2.0] (n = 728) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 704 | 665 | 69.5% [64.3, 74.2] (n = 665) | 59.7% [54.6, 64.5] (n = 704) | 32.5% [27.8, 37.6] (n = 665) | 1.8% [0.8, 3.9] (n = 665) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 664 | 624 | 68.8% [63.5, 73.5] (n = 624) | 60.7% [55.5, 65.6] (n = 664) | 2.6% [1.3, 4.9] (n = 624) | 0.3% [0.1, 1.8] (n = 624) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 592 | 505 | 68.7% [62.8, 74.1] (n = 505) | 60.1% [54.8, 65.2] (n = 592) | 70.3% [64.8, 75.3] (n = 505) | 11.9% [8.5, 16.4] (n = 505) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 680 | 639 | 68.5% [63.2, 73.4] (n = 639) | 62.9% [58.1, 67.5] (n = 680) | 3.4% [2.0, 6.0] (n = 639) | 0.3% [0.1, 1.8] (n = 639) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 714 | 678 | 68.4% [63.2, 73.3] (n = 678) | 65.0% [60.1, 69.6] (n = 714) | 31.6% [26.9, 36.6] (n = 678) | 2.4% [1.1, 4.9] (n = 678) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 554 | 458 | 67.9% [61.8, 73.5] (n = 458) | 66.6% [61.4, 71.5] (n = 554) | 31.4% [25.7, 37.8] (n = 458) | 6.1% [3.6, 10.2] (n = 458) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 516 | 468 | 67.5% [61.1, 73.4] (n = 468) | 62.8% [57.2, 68.0] (n = 516) | 45.3% [38.9, 51.8] (n = 468) | 4.7% [2.6, 8.2] (n = 468) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 590 | 538 | 67.5% [61.7, 72.8] (n = 538) | 59.7% [54.1, 65.0] (n = 590) | 81.6% [77.1, 85.4] (n = 538) | 9.5% [6.5, 13.6] (n = 538) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 558 | 461 | 67.0% [61.0, 72.6] (n = 461) | 66.1% [60.9, 71.0] (n = 558) | 80.0% [75.0, 84.3] (n = 461) | 10.4% [7.3, 14.7] (n = 461) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 566 | 492 | 66.7% [60.6, 72.2] (n = 492) | 66.1% [60.7, 71.0] (n = 566) | 38.8% [32.9, 45.1] (n = 492) | 5.9% [3.6, 9.4] (n = 492) | high |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 614 | 543 | 66.1% [60.4, 71.4] (n = 543) | 62.5% [57.2, 67.6] (n = 614) | 49.4% [43.7, 55.0] (n = 543) | 10.3% [7.2, 14.6] (n = 543) | high |
| mech_steam_golem | Mech | WEAK | 21 | 546 | 498 | 66.1% [60.3, 71.4] (n = 498) | 62.3% [56.5, 67.8] (n = 546) | 14.5% [10.7, 19.2] (n = 498) | 2.4% [1.1, 5.1] (n = 498) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1552 | 1225 | 65.9% [62.2, 69.3] (n = 1225) | 59.1% [55.9, 62.2] (n = 1552) | 31.0% [27.5, 34.8] (n = 1225) | 14.1% [11.6, 17.2] (n = 1217) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 576 | 463 | 65.7% [59.8, 71.1] (n = 463) | 62.7% [57.2, 67.9] (n = 576) | 53.1% [46.7, 59.4] (n = 463) | 9.1% [5.9, 13.6] (n = 463) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 496 | 460 | 65.7% [59.4, 71.4] (n = 460) | 60.1% [54.2, 65.7] (n = 496) | 32.2% [26.3, 38.7] (n = 460) | 4.0% [2.1, 7.3] (n = 454) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 660 | 622 | 65.6% [60.4, 70.5] (n = 622) | 69.5% [64.7, 74.0] (n = 660) | 35.7% [30.6, 41.1] (n = 622) | 2.7% [1.5, 4.9] (n = 622) | high |
| spirit_dream_walker | Spirit | WEAK | 21 | 1566 | 1433 | 65.2% [61.7, 68.6] (n = 1433) | 60.8% [57.6, 63.9] (n = 1566) | 5.8% [4.3, 7.7] (n = 1433) | 0.7% [0.3, 1.6] (n = 1433) | high |
| celestial_choir_herald | Celestial | WEAK | 21 | 550 | 384 | 65.1% [58.1, 71.5] (n = 384) | 62.5% [56.9, 67.9] (n = 550) | 81.8% [75.0, 87.0] (n = 384) | 15.4% [10.9, 21.2] (n = 384) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 570 | 485 | 64.9% [59.0, 70.5] (n = 485) | 65.3% [60.0, 70.2] (n = 570) | 15.7% [11.8, 20.5] (n = 485) | 4.7% [2.7, 8.1] (n = 485) | high |
| beast_wild_boar | Beast | WEAK | 21 | 562 | 512 | 63.9% [57.8, 69.5] (n = 512) | 64.2% [58.5, 69.6] (n = 562) | 18.9% [14.4, 24.5] (n = 512) | 3.7% [2.0, 6.7] (n = 512) | high |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1504 | 1155 | 63.1% [59.2, 66.9] (n = 1155) | 59.9% [56.6, 63.1] (n = 1504) | 69.0% [64.6, 73.1] (n = 1155) | 14.1% [11.5, 17.2] (n = 1155) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 532 | 455 | 63.1% [56.3, 69.4] (n = 455) | 64.1% [58.5, 69.3] (n = 532) | 29.2% [23.8, 35.3] (n = 455) | 7.7% [4.9, 11.8] (n = 455) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 552 | 458 | 62.9% [56.6, 68.7] (n = 458) | 61.1% [55.7, 66.1] (n = 552) | 72.5% [67.0, 77.4] (n = 458) | 11.6% [8.1, 16.2] (n = 458) | high |
| mage_arcane_scholar | Mage | WEAK | 21 | 498 | 440 | 62.0% [56.0, 67.7] (n = 440) | 61.2% [55.6, 66.6] (n = 498) | 43.6% [37.3, 50.2] (n = 440) | 5.5% [3.3, 9.0] (n = 440) | high |
| spirit_whispering_shade | Spirit | WEAK | 21 | 510 | 435 | 61.6% [55.3, 67.6] (n = 435) | 63.1% [57.4, 68.5] (n = 510) | 17.2% [12.7, 23.0] (n = 435) | 4.6% [2.5, 8.2] (n = 435) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 1600 | 1445 | 61.1% [57.7, 64.4] (n = 1445) | 55.9% [52.8, 58.9] (n = 1600) | 29.1% [25.8, 32.6] (n = 1445) | 4.6% [3.3, 6.3] (n = 1445) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 1512 | 1204 | 60.4% [56.4, 64.3] (n = 1204) | 56.8% [53.6, 59.9] (n = 1512) | 87.5% [84.7, 89.9] (n = 1204) | 18.9% [15.9, 22.2] (n = 1204) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 556 | 454 | 60.1% [53.7, 66.2] (n = 454) | 61.9% [56.1, 67.3] (n = 556) | 98.2% [95.6, 99.3] (n = 454) | 11.7% [8.2, 16.4] (n = 454) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 556 | 459 | 59.7% [53.5, 65.6] (n = 459) | 62.9% [57.4, 68.1] (n = 556) | 77.1% [71.6, 81.8] (n = 459) | 8.3% [5.4, 12.5] (n = 459) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1602 | 1230 | 59.4% [55.6, 63.2] (n = 1230) | 60.5% [57.4, 63.5] (n = 1602) | 24.6% [21.4, 28.1] (n = 1230) | 8.6% [6.6, 11.2] (n = 1230) | high |
| spirit_moon_hare | Spirit | MODERATE | 20 | 386 | 312 | 59.0% [51.7, 65.9] (n = 312) | 54.9% [48.7, 61.0] (n = 386) | 71.5% [64.8, 77.3] (n = 312) | 10.9% [7.0, 16.6] (n = 312) |  |
| knight_iron_charger | Knight | WEAK | 21 | 506 | 440 | 58.9% [52.5, 64.9] (n = 440) | 61.3% [55.4, 66.8] (n = 506) | 8.2% [5.1, 12.8] (n = 440) | 0.5% [0.1, 2.5] (n = 440) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 538 | 474 | 58.6% [52.6, 64.5] (n = 474) | 58.0% [51.9, 63.8] (n = 538) | 34.6% [29.0, 40.6] (n = 474) | 5.3% [3.1, 8.8] (n = 474) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 546 | 457 | 57.8% [51.2, 64.0] (n = 457) | 59.9% [54.2, 65.4] (n = 546) | 25.4% [20.1, 31.6] (n = 457) | 5.5% [3.3, 9.0] (n = 457) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 614 | 492 | 57.5% [51.3, 63.5] (n = 492) | 55.9% [50.4, 61.2] (n = 614) | 40.7% [34.6, 47.0] (n = 492) | 11.4% [8.0, 16.0] (n = 492) |  |
| undead_bone_archer | Undead | WEAK | 21 | 450 | 369 | 57.5% [50.4, 64.2] (n = 369) | 61.1% [55.2, 66.7] (n = 450) | 55.6% [48.2, 62.7] (n = 369) | 9.5% [6.1, 14.4] (n = 369) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1544 | 1225 | 57.2% [53.3, 61.1] (n = 1225) | 59.7% [56.5, 62.8] (n = 1544) | 0.0% [0.0, 0.3] (n = 1225) | 5.8% [4.2, 7.9] (n = 1225) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 198 | 144 | 56.9% [45.5, 67.7] (n = 144) | 36.4% [27.6, 46.2] (n = 198) | 100.0% [97.4, 100.0] (n = 144) | 37.5% [27.3, 49.0] (n = 144) |  |
| mage_ley_walker | Mage | WEAK | 21 | 544 | 452 | 56.9% [50.0, 63.5] (n = 452) | 58.3% [52.9, 63.4] (n = 544) | 31.4% [25.8, 37.6] (n = 452) | 6.2% [3.6, 10.4] (n = 452) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 618 | 435 | 56.6% [49.9, 62.9] (n = 435) | 61.5% [56.5, 66.2] (n = 618) | 48.7% [42.4, 55.1] (n = 435) | 7.1% [4.5, 11.2] (n = 435) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 210 | 147 | 56.5% [45.1, 67.2] (n = 147) | 41.0% [32.0, 50.5] (n = 210) | 89.1% [79.9, 94.4] (n = 147) | 30.6% [21.1, 42.1] (n = 147) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 600 | 523 | 56.4% [50.3, 62.3] (n = 523) | 57.0% [51.5, 62.3] (n = 600) | 30.2% [24.7, 36.3] (n = 523) | 5.7% [3.4, 9.4] (n = 523) |  |
| undead_grave_digger | Undead | WEAK | 21 | 534 | 451 | 56.1% [49.8, 62.2] (n = 451) | 60.1% [54.7, 65.3] (n = 534) | 28.8% [23.2, 35.2] (n = 451) | 8.4% [5.5, 12.6] (n = 451) |  |
| mage_battle_mage | Mage | WEAK | 21 | 512 | 446 | 55.2% [48.5, 61.7] (n = 446) | 58.2% [52.4, 63.8] (n = 512) | 30.9% [25.3, 37.2] (n = 446) | 3.1% [1.5, 6.3] (n = 446) |  |
| undead_restless_shade | Undead | WEAK | 21 | 532 | 437 | 55.1% [48.6, 61.5] (n = 437) | 54.7% [49.1, 60.2] (n = 532) | 75.7% [69.4, 81.1] (n = 437) | 14.6% [10.6, 19.9] (n = 437) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 588 | 493 | 54.8% [48.5, 60.9] (n = 493) | 60.7% [55.2, 65.9] (n = 588) | 36.5% [30.7, 42.8] (n = 493) | 4.5% [2.5, 7.7] (n = 493) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 468 | 316 | 54.1% [46.4, 61.6] (n = 316) | 56.0% [50.1, 61.7] (n = 468) | 98.7% [95.5, 99.7] (n = 316) | 13.2% [8.9, 19.2] (n = 310) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 574 | 496 | 54.0% [47.6, 60.4] (n = 496) | 57.5% [51.8, 63.0] (n = 574) | 16.9% [12.8, 22.0] (n = 496) | 2.4% [1.1, 5.2] (n = 496) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 552 | 478 | 53.3% [47.2, 59.4] (n = 478) | 64.7% [59.0, 70.0] (n = 552) | 8.4% [5.5, 12.5] (n = 478) | 2.1% [0.9, 4.7] (n = 478) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 510 | 322 | 52.5% [44.5, 60.4] (n = 322) | 60.4% [54.4, 66.1] (n = 510) | 38.2% [31.2, 45.7] (n = 322) | 5.6% [3.0, 10.0] (n = 322) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 278 | 183 | 52.5% [42.5, 62.2] (n = 183) | 46.4% [38.4, 54.6] (n = 278) | 96.2% [90.4, 98.5] (n = 183) | 29.0% [20.9, 38.6] (n = 183) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 428 | 237 | 52.3% [43.6, 60.9] (n = 237) | 55.1% [48.9, 61.3] (n = 428) | 63.7% [54.1, 72.4] (n = 237) | 17.7% [11.8, 25.7] (n = 237) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 504 | 360 | 52.2% [45.2, 59.2] (n = 360) | 61.7% [55.8, 67.2] (n = 504) | 42.5% [35.4, 49.9] (n = 360) | 7.5% [4.6, 12.0] (n = 360) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 504 | 430 | 51.6% [45.0, 58.2] (n = 430) | 56.7% [51.0, 62.3] (n = 504) | 30.5% [24.6, 37.0] (n = 430) | 2.1% [0.9, 4.9] (n = 430) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1574 | 1217 | 50.9% [47.0, 54.8] (n = 1217) | 56.0% [52.7, 59.2] (n = 1574) | 40.8% [36.9, 44.9] (n = 1217) | 8.7% [6.8, 11.2] (n = 1217) |  |
| mech_signal_relay | Mech | WEAK | 21 | 580 | 361 | 50.4% [43.2, 57.6] (n = 361) | 57.6% [52.0, 63.0] (n = 580) | 26.0% [20.3, 32.8] (n = 361) | 4.4% [2.3, 8.4] (n = 361) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 382 | 226 | 48.2% [39.6, 57.0] (n = 226) | 60.2% [53.7, 66.4] (n = 382) | 57.5% [48.1, 66.4] (n = 226) | 21.7% [15.2, 30.0] (n = 226) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1544 | 1205 | 47.9% [44.0, 51.8] (n = 1205) | 53.4% [50.3, 56.4] (n = 1544) | 75.1% [71.8, 78.1] (n = 1205) | 7.9% [6.0, 10.2] (n = 1205) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 262 | 150 | 47.3% [36.4, 58.5] (n = 150) | 42.0% [34.2, 50.2] (n = 262) | 30.7% [21.6, 41.6] (n = 150) | 16.7% [10.1, 26.3] (n = 150) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 204 | 136 | 44.9% [33.7, 56.6] (n = 136) | 33.3% [24.8, 43.1] (n = 204) | 97.1% [89.9, 99.2] (n = 136) | 24.3% [15.9, 35.2] (n = 136) |  |
| mage_star_sage | Mage | MODERATE | 20 | 398 | 255 | 44.7% [36.5, 53.2] (n = 255) | 50.5% [43.5, 57.5] (n = 398) | 43.9% [35.4, 52.8] (n = 255) | 8.6% [5.0, 14.5] (n = 255) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 390 | 268 | 44.4% [36.2, 53.0] (n = 268) | 52.3% [46.0, 58.5] (n = 390) | 26.5% [19.6, 34.7] (n = 268) | 5.2% [2.6, 10.3] (n = 268) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 444 | 271 | 43.9% [36.3, 51.9] (n = 271) | 50.9% [44.6, 57.2] (n = 444) | 33.6% [26.4, 41.6] (n = 271) | 10.7% [6.4, 17.4] (n = 271) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 394 | 229 | 43.2% [34.8, 52.0] (n = 229) | 56.3% [49.8, 62.7] (n = 394) | 33.6% [25.5, 42.8] (n = 229) | 7.9% [4.3, 13.8] (n = 229) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 268 | 164 | 42.7% [32.8, 53.2] (n = 164) | 46.6% [38.5, 55.0] (n = 268) | 30.5% [21.6, 41.1] (n = 164) | 3.7% [1.3, 10.2] (n = 164) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 306 | 179 | 42.5% [32.8, 52.7] (n = 179) | 43.5% [35.9, 51.3] (n = 306) | 81.6% [72.5, 88.1] (n = 179) | 20.7% [13.9, 29.6] (n = 179) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 192 | 136 | 41.9% [31.1, 53.5] (n = 136) | 26.6% [18.9, 35.9] (n = 192) | 100.0% [97.3, 100.0] (n = 136) | 33.1% [23.3, 44.6] (n = 136) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 218 | 161 | 41.6% [31.7, 52.3] (n = 161) | 39.0% [30.6, 48.1] (n = 218) | 100.0% [97.7, 100.0] (n = 161) | 16.1% [9.8, 25.5] (n = 161) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 240 | 149 | 41.6% [31.3, 52.7] (n = 149) | 53.3% [44.6, 61.9] (n = 240) | 100.0% [97.5, 100.0] (n = 149) | 19.5% [12.4, 29.2] (n = 149) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 292 | 175 | 41.1% [31.6, 51.4] (n = 175) | 44.9% [37.4, 52.6] (n = 292) | 45.7% [35.4, 56.4] (n = 175) | 6.3% [2.9, 13.3] (n = 175) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 282 | 183 | 41.0% [31.2, 51.5] (n = 183) | 48.2% [40.1, 56.4] (n = 282) | 47.0% [37.6, 56.6] (n = 183) | 17.5% [11.0, 26.6] (n = 183) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 290 | 145 | 40.7% [30.3, 52.0] (n = 145) | 51.4% [43.7, 59.0] (n = 290) | 55.9% [44.6, 66.6] (n = 145) | 23.4% [15.4, 34.0] (n = 145) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 262 | 212 | 40.6% [31.7, 50.1] (n = 212) | 43.5% [35.7, 51.7] (n = 262) | 97.2% [92.1, 99.0] (n = 212) | 1.9% [0.5, 6.6] (n = 212) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 394 | 242 | 40.5% [32.0, 49.6] (n = 242) | 58.1% [51.1, 64.8] (n = 394) | 27.3% [20.4, 35.4] (n = 242) | 4.5% [2.1, 9.7] (n = 242) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 230 | 166 | 40.4% [30.5, 51.1] (n = 166) | 43.0% [34.1, 52.5] (n = 230) | 35.5% [25.7, 46.8] (n = 166) | 3.6% [1.4, 9.2] (n = 166) |  |
| beast_den_mother | Beast | MODERATE | 20 | 406 | 277 | 40.1% [32.2, 48.5] (n = 277) | 50.7% [44.4, 57.1] (n = 406) | 37.9% [30.0, 46.5] (n = 277) | 6.2% [3.4, 11.2] (n = 273) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 744 | 455 | 40.0% [33.8, 46.5] (n = 455) | 36.8% [32.3, 41.6] (n = 744) | 100.0% [99.2, 100.0] (n = 455) | 17.9% [13.5, 23.4] (n = 447) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 216 | 150 | 39.3% [28.8, 50.9] (n = 150) | 37.5% [28.9, 47.0] (n = 216) | 96.0% [88.9, 98.6] (n = 150) | 21.3% [13.6, 31.8] (n = 150) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 266 | 169 | 39.1% [29.7, 49.3] (n = 169) | 50.4% [42.0, 58.7] (n = 266) | 48.5% [38.1, 59.1] (n = 169) | 10.7% [5.8, 18.9] (n = 169) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 972 | 605 | 38.7% [33.4, 44.2] (n = 605) | 45.6% [41.6, 49.6] (n = 972) | 50.7% [45.2, 56.3] (n = 605) | 19.3% [15.3, 24.1] (n = 601) | low |
| demon_soul_taker | Demon | STRONG | 18 | 254 | 189 | 38.1% [29.0, 48.1] (n = 189) | 36.6% [28.6, 45.4] (n = 254) | 98.9% [94.2, 99.8] (n = 189) | 24.9% [17.4, 34.2] (n = 189) |  |
| beast_silverback | Beast | MODERATE | 20 | 388 | 261 | 37.9% [29.9, 46.7] (n = 261) | 48.5% [41.2, 55.8] (n = 388) | 34.5% [27.3, 42.5] (n = 261) | 6.1% [3.2, 11.5] (n = 261) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 304 | 214 | 37.4% [28.9, 46.7] (n = 214) | 44.4% [36.9, 52.2] (n = 304) | 92.5% [86.0, 96.2] (n = 214) | 33.5% [25.3, 42.8] (n = 212) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 264 | 159 | 37.1% [27.2, 48.2] (n = 159) | 47.3% [39.5, 55.4] (n = 264) | 87.4% [78.4, 93.0] (n = 159) | 6.9% [3.1, 14.5] (n = 159) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 254 | 168 | 36.3% [27.1, 46.7] (n = 168) | 37.4% [29.5, 46.0] (n = 254) | 51.2% [40.7, 61.6] (n = 168) | 8.3% [4.1, 16.2] (n = 168) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 382 | 196 | 36.2% [27.9, 45.4] (n = 196) | 49.7% [42.8, 56.7] (n = 382) | 19.4% [12.8, 28.2] (n = 196) | 2.0% [0.6, 7.1] (n = 196) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 296 | 184 | 35.9% [26.8, 46.1] (n = 184) | 47.0% [39.1, 54.9] (n = 296) | 98.9% [94.1, 99.8] (n = 184) | 15.8% [9.8, 24.3] (n = 184) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 346 | 241 | 35.7% [27.5, 44.8] (n = 241) | 50.0% [43.0, 57.0] (n = 346) | 41.9% [32.8, 51.6] (n = 241) | 6.6% [3.4, 12.5] (n = 241) | low |
| mech_signal_jammer | Mech | MODERATE | 20 | 368 | 211 | 35.5% [27.3, 44.8] (n = 211) | 50.8% [44.1, 57.5] (n = 368) | 70.1% [60.8, 78.1] (n = 211) | 10.4% [6.1, 17.3] (n = 211) | low |
| mage_storm_caller | Mage | STRONG | 18 | 184 | 128 | 35.2% [24.5, 47.6] (n = 128) | 34.8% [26.2, 44.5] (n = 184) | 98.4% [91.8, 99.7] (n = 128) | 27.3% [18.0, 39.1] (n = 128) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 304 | 202 | 35.1% [26.8, 44.5] (n = 202) | 42.4% [35.1, 50.1] (n = 304) | 30.2% [22.4, 39.3] (n = 202) | 6.9% [3.6, 13.0] (n = 202) | low |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 280 | 168 | 35.1% [25.9, 45.6] (n = 168) | 47.5% [39.7, 55.4] (n = 280) | 100.0% [97.8, 100.0] (n = 168) | 15.5% [9.3, 24.6] (n = 168) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 364 | 237 | 35.0% [27.2, 43.8] (n = 237) | 51.4% [44.6, 58.1] (n = 364) | 89.9% [83.3, 94.0] (n = 237) | 7.2% [3.9, 12.8] (n = 237) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 302 | 206 | 35.0% [26.8, 44.1] (n = 206) | 44.0% [36.7, 51.7] (n = 302) | 100.0% [98.2, 100.0] (n = 206) | 10.0% [5.6, 17.3] (n = 200) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 392 | 268 | 34.7% [27.4, 42.8] (n = 268) | 56.9% [50.5, 63.1] (n = 392) | 2.2% [0.8, 6.4] (n = 268) | 0.0% [0.0, 1.4] (n = 268) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 206 | 147 | 34.7% [25.0, 45.8] (n = 147) | 31.6% [23.6, 40.8] (n = 206) | 46.9% [36.1, 58.1] (n = 147) | 17.0% [10.1, 27.2] (n = 147) |  |
| mech_logic_core | Mech | MODERATE | 20 | 1026 | 572 | 34.6% [29.2, 40.5] (n = 572) | 44.5% [40.6, 48.5] (n = 1026) | 40.4% [34.8, 46.3] (n = 572) | 9.1% [6.3, 12.9] (n = 572) | low |
| undead_wraith | Undead | MODERATE | 19 | 304 | 183 | 34.4% [25.8, 44.2] (n = 183) | 43.1% [35.7, 50.8] (n = 304) | 51.4% [41.7, 60.9] (n = 183) | 13.7% [8.3, 21.7] (n = 183) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 172 | 117 | 34.2% [23.7, 46.5] (n = 117) | 33.1% [24.1, 43.7] (n = 172) | 100.0% [96.8, 100.0] (n = 117) | 21.4% [13.3, 32.5] (n = 117) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 298 | 196 | 34.2% [25.7, 43.8] (n = 196) | 44.0% [36.4, 51.8] (n = 298) | 59.2% [49.1, 68.5] (n = 196) | 11.7% [6.7, 19.9] (n = 196) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 144 | 34.0% [24.2, 45.5] (n = 144) | 23.7% [16.3, 33.3] (n = 198) | 100.0% [97.4, 100.0] (n = 144) | 31.3% [21.8, 42.6] (n = 144) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 192 | 148 | 33.8% [24.2, 44.9] (n = 148) | 20.3% [13.6, 29.2] (n = 192) | 100.0% [97.5, 100.0] (n = 148) | 18.9% [11.7, 29.1] (n = 148) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 254 | 173 | 33.5% [24.5, 44.0] (n = 173) | 37.0% [29.6, 45.1] (n = 254) | 42.8% [33.3, 52.8] (n = 173) | 4.0% [1.6, 10.1] (n = 173) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 280 | 186 | 33.3% [24.3, 43.8] (n = 186) | 38.9% [31.7, 46.7] (n = 280) | 84.9% [76.5, 90.7] (n = 186) | 14.5% [8.6, 23.4] (n = 186) | low |
| undead_ghoul | Undead | MODERATE | 19 | 284 | 195 | 32.8% [24.8, 42.0] (n = 195) | 38.0% [31.1, 45.4] (n = 284) | 100.0% [98.1, 100.0] (n = 195) | 11.3% [6.7, 18.3] (n = 195) | low |
| undead_plague_bearer | Undead | MODERATE | 19 | 246 | 157 | 32.5% [23.7, 42.7] (n = 157) | 39.4% [31.5, 48.0] (n = 246) | 96.2% [89.4, 98.7] (n = 157) | 16.6% [10.1, 26.1] (n = 157) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 143 | 31.5% [22.0, 42.7] (n = 143) | 16.5% [10.6, 24.7] (n = 200) | 98.6% [92.5, 99.8] (n = 143) | 24.5% [16.2, 35.3] (n = 143) | low |
| beast_sabertooth | Beast | MODERATE | 19 | 292 | 210 | 31.4% [23.4, 40.7] (n = 210) | 44.9% [36.9, 53.1] (n = 292) | 32.4% [24.2, 41.8] (n = 210) | 9.0% [5.0, 15.8] (n = 210) | low |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 322 | 230 | 31.3% [23.5, 40.4] (n = 230) | 40.1% [32.9, 47.6] (n = 322) | 30.4% [22.9, 39.3] (n = 230) | 4.3% [1.9, 9.8] (n = 230) | low |
| undead_banshee | Undead | STRONG | 18 | 214 | 144 | 31.3% [21.7, 42.7] (n = 144) | 28.0% [20.5, 37.0] (n = 214) | 90.3% [81.4, 95.2] (n = 144) | 22.2% [14.3, 32.9] (n = 144) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 272 | 180 | 30.6% [22.0, 40.6] (n = 180) | 44.1% [36.0, 52.5] (n = 272) | 94.4% [87.7, 97.6] (n = 180) | 12.8% [7.6, 20.7] (n = 180) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 154 | 113 | 30.1% [19.8, 42.9] (n = 113) | 26.0% [17.7, 36.5] (n = 154) | 99.1% [95.1, 99.8] (n = 113) | 19.5% [11.4, 31.3] (n = 113) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 190 | 143 | 30.1% [20.8, 41.3] (n = 143) | 28.4% [20.5, 37.9] (n = 190) | 100.0% [97.4, 100.0] (n = 143) | 23.1% [15.0, 33.8] (n = 143) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 196 | 141 | 29.8% [20.5, 41.1] (n = 141) | 32.7% [24.1, 42.5] (n = 196) | 41.8% [31.2, 53.3] (n = 141) | 13.5% [7.5, 23.0] (n = 141) | low |
| demon_night_terror | Demon | MODERATE | 19 | 288 | 178 | 29.8% [21.4, 39.8] (n = 178) | 46.9% [38.9, 55.0] (n = 288) | 40.4% [30.3, 51.5] (n = 178) | 10.1% [5.6, 17.7] (n = 178) | low |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 742 | 502 | 29.7% [24.3, 35.7] (n = 502) | 33.3% [28.9, 38.0] (n = 742) | 45.6% [39.5, 51.9] (n = 502) | 11.2% [7.9, 15.6] (n = 502) | low |
| spirit_wind_kami | Spirit | STRONG | 18 | 222 | 182 | 29.7% [21.1, 39.9] (n = 182) | 26.6% [19.4, 35.2] (n = 222) | 100.0% [97.9, 100.0] (n = 182) | 15.4% [9.4, 24.2] (n = 182) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 290 | 161 | 29.2% [20.4, 39.9] (n = 161) | 40.3% [32.6, 48.6] (n = 290) | 44.7% [34.0, 56.0] (n = 161) | 8.7% [4.3, 16.9] (n = 161) | low |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 720 | 500 | 29.0% [23.9, 34.7] (n = 500) | 36.9% [32.3, 41.8] (n = 720) | 99.2% [97.1, 99.8] (n = 500) | 11.8% [8.4, 16.3] (n = 500) | low |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 822 | 542 | 28.2% [23.3, 33.7] (n = 542) | 30.7% [26.5, 35.2] (n = 822) | 85.6% [80.9, 89.3] (n = 542) | 10.3% [7.4, 14.3] (n = 542) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 312 | 196 | 28.1% [20.3, 37.4] (n = 196) | 39.7% [32.8, 47.1] (n = 312) | 41.8% [32.6, 51.6] (n = 196) | 10.2% [5.7, 17.7] (n = 196) | low |
| mech_assimilator | Mech | STRONG | 18 | 206 | 143 | 28.0% [19.3, 38.7] (n = 143) | 24.3% [17.3, 33.0] (n = 206) | 92.3% [84.0, 96.5] (n = 143) | 16.1% [9.7, 25.6] (n = 143) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 278 | 180 | 27.8% [19.7, 37.6] (n = 180) | 39.2% [31.7, 47.3] (n = 278) | 25.6% [17.7, 35.4] (n = 180) | 6.1% [2.8, 12.9] (n = 180) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 138 | 27.5% [18.6, 38.7] (n = 138) | 28.0% [19.6, 38.2] (n = 168) | 100.0% [97.3, 100.0] (n = 138) | 20.6% [12.9, 31.3] (n = 136) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 224 | 153 | 27.5% [18.7, 38.3] (n = 153) | 32.1% [24.4, 41.1] (n = 224) | 46.4% [35.8, 57.3] (n = 153) | 7.8% [3.6, 16.1] (n = 153) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 135 | 27.4% [18.2, 39.0] (n = 135) | 30.3% [22.0, 40.2] (n = 188) | 100.0% [97.2, 100.0] (n = 135) | 17.0% [10.0, 27.6] (n = 135) | low |
| dragon_blood_drake | Dragon | MODERATE | 19 | 284 | 168 | 27.4% [19.2, 37.4] (n = 168) | 45.1% [37.5, 52.8] (n = 284) | 40.5% [31.1, 50.6] (n = 168) | 7.1% [3.3, 14.6] (n = 168) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 334 | 216 | 27.3% [19.9, 36.2] (n = 216) | 40.7% [33.9, 48.0] (n = 334) | 99.1% [94.9, 99.8] (n = 216) | 10.6% [6.3, 17.6] (n = 216) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 272 | 200 | 27.0% [19.2, 36.5] (n = 200) | 33.1% [26.2, 40.8] (n = 272) | 30.0% [22.0, 39.5] (n = 200) | 0.0% [0.0, 1.9] (n = 200) | low |
| undead_revenant | Undead | MODERATE | 19 | 274 | 163 | 27.0% [18.7, 37.4] (n = 163) | 39.4% [31.9, 47.5] (n = 274) | 26.4% [17.8, 37.3] (n = 163) | 9.8% [5.1, 18.1] (n = 163) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 210 | 142 | 26.8% [18.1, 37.7] (n = 142) | 19.5% [13.4, 27.6] (n = 210) | 36.6% [26.4, 48.2] (n = 142) | 5.6% [2.2, 13.6] (n = 142) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 262 | 176 | 26.7% [18.9, 36.3] (n = 176) | 43.5% [36.0, 51.3] (n = 262) | 41.5% [31.9, 51.8] (n = 176) | 3.4% [1.2, 9.6] (n = 176) | low |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 710 | 455 | 26.6% [21.3, 32.6] (n = 455) | 36.6% [31.9, 41.6] (n = 710) | 67.0% [60.7, 72.8] (n = 455) | 7.9% [5.0, 12.4] (n = 455) | low |
| mech_power_converter | Mech | MODERATE | 19 | 258 | 162 | 26.5% [17.9, 37.4] (n = 162) | 33.3% [26.5, 40.9] (n = 258) | 42.6% [32.4, 53.4] (n = 162) | 8.6% [4.3, 16.7] (n = 162) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 147 | 26.5% [17.9, 37.4] (n = 147) | 21.9% [15.0, 30.8] (n = 192) | 98.6% [92.7, 99.8] (n = 147) | 22.4% [14.5, 33.0] (n = 147) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 145 | 26.2% [17.6, 37.2] (n = 145) | 22.4% [15.5, 31.4] (n = 196) | 100.0% [97.4, 100.0] (n = 145) | 22.1% [14.2, 32.7] (n = 145) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 288 | 191 | 26.2% [17.9, 36.6] (n = 191) | 36.8% [29.7, 44.5] (n = 288) | 36.1% [26.8, 46.6] (n = 191) | 6.3% [2.9, 13.0] (n = 191) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 320 | 222 | 26.1% [18.9, 35.0] (n = 222) | 35.0% [28.1, 42.6] (n = 320) | 35.1% [26.9, 44.3] (n = 222) | 5.0% [2.3, 10.4] (n = 222) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 218 | 162 | 25.9% [17.5, 36.7] (n = 162) | 31.7% [24.0, 40.4] (n = 218) | 38.3% [28.1, 49.6] (n = 162) | 13.6% [7.8, 22.6] (n = 162) | low |
| mech_field_engineer | Mech | MODERATE | 19 | 242 | 143 | 25.9% [17.2, 37.0] (n = 143) | 36.4% [28.6, 44.9] (n = 242) | 51.0% [40.2, 61.8] (n = 143) | 10.5% [5.3, 19.6] (n = 143) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 171 | 25.7% [17.8, 35.6] (n = 171) | 18.6% [12.4, 27.0] (n = 204) | 100.0% [97.8, 100.0] (n = 171) | 24.6% [16.8, 34.4] (n = 171) | low |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 198 | 140 | 25.7% [17.0, 36.9] (n = 140) | 25.8% [18.3, 34.9] (n = 198) | 100.0% [97.3, 100.0] (n = 140) | 18.6% [11.3, 29.1] (n = 140) | low |
| celestial_radiant_archon | Celestial | STRONG | 17 | 214 | 156 | 25.6% [17.3, 36.2] (n = 156) | 29.9% [22.0, 39.3] (n = 214) | 100.0% [97.6, 100.0] (n = 156) | 13.0% [7.3, 22.2] (n = 154) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 138 | 25.4% [16.6, 36.7] (n = 138) | 19.3% [12.3, 28.9] (n = 166) | 100.0% [97.3, 100.0] (n = 138) | 15.2% [8.6, 25.4] (n = 138) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 306 | 160 | 25.0% [17.0, 35.1] (n = 160) | 40.8% [33.6, 48.5] (n = 306) | 100.0% [97.7, 100.0] (n = 160) | 2.5% [0.7, 8.7] (n = 160) | low |
| mech_sentry_turret | Mech | MODERATE | 19 | 744 | 489 | 24.9% [20.0, 30.6] (n = 489) | 28.6% [24.5, 33.2] (n = 744) | 29.9% [24.4, 36.0] (n = 489) | 7.8% [5.1, 11.8] (n = 489) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 278 | 163 | 24.5% [16.5, 34.9] (n = 163) | 39.9% [32.5, 47.8] (n = 278) | 44.2% [34.0, 54.8] (n = 163) | 7.4% [3.4, 15.2] (n = 163) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 160 | 111 | 24.3% [15.1, 36.8] (n = 111) | 18.8% [11.9, 28.2] (n = 160) | 100.0% [96.7, 100.0] (n = 111) | 18.0% [10.3, 29.6] (n = 111) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 292 | 185 | 24.3% [16.4, 34.5] (n = 185) | 41.1% [34.1, 48.5] (n = 292) | 38.9% [30.0, 48.6] (n = 185) | 4.4% [1.8, 10.7] (n = 181) | low |
| mage_chronomancer | Mage | STRONG | 17 | 186 | 140 | 24.3% [16.0, 35.1] (n = 140) | 19.9% [12.7, 29.8] (n = 186) | 99.3% [96.1, 99.9] (n = 140) | 13.6% [7.6, 23.2] (n = 140) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 212 | 165 | 24.2% [16.5, 34.1] (n = 165) | 35.8% [27.6, 45.0] (n = 212) | 32.1% [23.2, 42.6] (n = 165) | 8.5% [4.2, 16.5] (n = 165) | low |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 206 | 148 | 23.6% [15.5, 34.4] (n = 148) | 29.1% [21.2, 38.5] (n = 206) | 100.0% [97.5, 100.0] (n = 148) | 17.6% [10.6, 27.8] (n = 148) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 198 | 140 | 23.6% [15.2, 34.6] (n = 140) | 25.8% [18.2, 35.0] (n = 198) | 100.0% [97.3, 100.0] (n = 140) | 13.6% [7.5, 23.3] (n = 140) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 164 | 107 | 23.4% [14.1, 36.1] (n = 107) | 18.9% [12.0, 28.6] (n = 164) | 100.0% [96.5, 100.0] (n = 107) | 21.5% [12.7, 34.1] (n = 107) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 210 | 134 | 23.1% [14.6, 34.7] (n = 134) | 32.4% [24.4, 41.6] (n = 210) | 15.7% [9.0, 26.0] (n = 134) | 1.5% [0.3, 8.0] (n = 134) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 186 | 145 | 22.8% [14.7, 33.6] (n = 145) | 22.0% [14.8, 31.4] (n = 186) | 100.0% [97.4, 100.0] (n = 145) | 18.9% [11.5, 29.3] (n = 143) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 133 | 21.8% [13.6, 33.0] (n = 133) | 18.9% [12.2, 28.0] (n = 180) | 100.0% [97.2, 100.0] (n = 133) | 17.3% [10.1, 27.9] (n = 133) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 168 | 130 | 21.5% [13.4, 32.8] (n = 130) | 24.4% [16.6, 34.4] (n = 168) | 100.0% [97.1, 100.0] (n = 130) | 7.7% [3.5, 16.2] (n = 130) | low |
| mage_alchemist | Mage | STRONG | 18 | 208 | 146 | 21.2% [13.5, 31.7] (n = 146) | 30.3% [22.7, 39.1] (n = 208) | 100.0% [97.4, 100.0] (n = 146) | 13.7% [7.7, 23.1] (n = 146) | low |
| undead_grave_warden | Undead | STRONG | 18 | 168 | 120 | 20.8% [12.7, 32.2] (n = 120) | 25.0% [16.9, 35.3] (n = 168) | 93.3% [84.3, 97.3] (n = 120) | 11.7% [5.8, 22.0] (n = 120) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 166 | 127 | 20.5% [12.4, 31.9] (n = 127) | 22.9% [15.1, 33.0] (n = 166) | 98.4% [91.6, 99.7] (n = 127) | 15.7% [8.8, 26.6] (n = 127) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 184 | 135 | 20.0% [12.3, 30.9] (n = 135) | 21.7% [14.6, 31.1] (n = 184) | 79.3% [68.1, 87.2] (n = 135) | 17.8% [10.6, 28.2] (n = 135) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 168 | 130 | 18.5% [10.9, 29.6] (n = 130) | 26.2% [18.0, 36.5] (n = 168) | 100.0% [97.1, 100.0] (n = 130) | 17.3% [10.0, 28.4] (n = 127) | low |
| mech_colossus_zero | Mech | EXCEPTIONAL | 15 | 176 | 130 | 17.7% [10.5, 28.3] (n = 130) | 18.8% [12.1, 28.0] (n = 176) | 100.0% [97.1, 100.0] (n = 130) | 14.6% [8.2, 24.8] (n = 130) | low |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 186 | 146 | 17.1% [10.2, 27.3] (n = 146) | 10.2% [5.6, 17.9] (n = 186) | 98.6% [92.6, 99.8] (n = 146) | 13.2% [7.3, 22.8] (n = 144) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 320 | 219 | 16.9% [11.2, 24.6] (n = 219) | 38.1% [30.6, 46.2] (n = 320) | 6.4% [3.1, 12.6] (n = 219) | 1.8% [0.5, 6.4] (n = 219) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 182 | 146 | 16.4% [9.8, 26.3] (n = 146) | 21.4% [14.4, 30.6] (n = 182) | 100.0% [97.4, 100.0] (n = 146) | 11.3% [6.0, 20.3] (n = 142) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 192 | 144 | 15.3% [8.7, 25.3] (n = 144) | 22.9% [15.7, 32.2] (n = 192) | 69.4% [58.0, 78.9] (n = 144) | 11.1% [5.7, 20.4] (n = 144) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 145 | 15.2% [8.7, 25.2] (n = 145) | 19.9% [13.3, 28.7] (n = 196) | 100.0% [97.4, 100.0] (n = 145) | 8.3% [3.8, 16.9] (n = 145) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 662 | 500 | 14.0% [10.2, 18.9] (n = 500) | 17.2% [13.5, 21.6] (n = 662) | 100.0% [99.2, 100.0] (n = 500) | 7.2% [4.6, 11.0] (n = 500) | low |
| mech_siege_frame | Mech | STRONG | 17 | 542 | 402 | 13.7% [9.6, 19.1] (n = 402) | 13.8% [10.2, 18.4] (n = 542) | 68.9% [62.1, 74.9] (n = 402) | 10.4% [6.9, 15.4] (n = 402) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 598 | 454 | 13.2% [9.5, 18.2] (n = 454) | 16.2% [12.5, 20.8] (n = 598) | 96.9% [93.8, 98.5] (n = 454) | 5.4% [3.1, 9.1] (n = 446) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 180 | 137 | 8.0% [3.7, 16.7] (n = 137) | 26.7% [18.5, 36.9] (n = 180) | 25.5% [16.7, 37.0] (n = 137) | 5.1% [1.9, 12.7] (n = 137) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 151 | 6.6% [2.9, 14.6] (n = 151) | 18.2% [11.8, 27.0] (n = 192) | 100.0% [97.5, 100.0] (n = 151) | 1.3% [0.2, 7.1] (n = 151) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2620 | 62.9% [60.4, 65.4] (n = 2620) | 17.6% [15.6, 19.7] (n = 2614) |
| beast-feral-rage | Beast | 82 | 78.0% [63.2, 88.0] (n = 82) | 42.7% [29.0, 57.6] (n = 82) |
| beast-pack-call | Beast | 99 | 54.5% [41.3, 67.2] (n = 99) | 25.3% [15.5, 38.3] (n = 99) |
| beast-savage-bite | Beast | 71 | 43.7% [28.8, 59.7] (n = 71) | 19.7% [9.9, 35.4] (n = 71) |
| celestial-divine-blessing | Celestial | 84 | 71.4% [56.4, 82.8] (n = 84) | 47.6% [33.4, 62.3] (n = 84) |
| celestial-last-light | Celestial | 72 | 61.1% [44.9, 75.2] (n = 72) | 19.4% [10.1, 34.2] (n = 72) |
| celestial-purify | Celestial | 229 | 32.8% [24.9, 41.7] (n = 229) | 11.4% [6.8, 18.3] (n = 229) |
| demon-blood-pact | Demon | 76 | 52.6% [37.3, 67.5] (n = 76) | 23.7% [13.3, 38.6] (n = 76) |
| demon-damnation | Demon | 68 | 32.4% [19.1, 49.2] (n = 68) | 3.0% [0.5, 15.3] (n = 66) |
| demon-hex-of-ruin | Demon | 82 | 59.8% [44.7, 73.2] (n = 82) | 28.0% [16.8, 43.0] (n = 82) |
| dragon-dragonfire | Dragon | 247 | 36.8% [28.8, 45.7] (n = 247) | 17.0% [11.5, 24.4] (n = 247) |
| dragon-dragonscale | Dragon | 82 | 46.3% [31.8, 61.5] (n = 82) | 14.6% [6.9, 28.5] (n = 82) |
| dragon-tyrants-roar | Dragon | 101 | 44.6% [32.2, 57.6] (n = 101) | 17.8% [9.6, 30.6] (n = 101) |
| flame-blade | universal | 4051 | 73.0% [71.2, 74.9] (n = 4051) | 21.2% [19.5, 22.9] (n = 4051) |
| iron-fortress | universal | 4016 | 71.4% [69.4, 73.2] (n = 4016) | 19.5% [17.9, 21.3] (n = 4016) |
| knight-aegis | Knight | 82 | 40.2% [26.8, 55.3] (n = 82) | 8.5% [3.3, 20.4] (n = 82) |
| knight-hold-the-line | Knight | 91 | 62.6% [48.1, 75.2] (n = 91) | 23.6% [13.6, 37.7] (n = 89) |
| knight-rally-banner | Knight | 87 | 63.2% [48.7, 75.7] (n = 87) | 25.3% [14.7, 39.9] (n = 87) |
| lightning-dash | universal | 2285 | 72.4% [69.9, 74.8] (n = 2285) | 19.9% [17.8, 22.2] (n = 2285) |
| mage-arcane-surge | Mage | 124 | 49.2% [37.4, 61.0] (n = 124) | 23.4% [14.6, 35.2] (n = 124) |
| mage-counterspell | Mage | 64 | 46.9% [30.9, 63.6] (n = 64) | 15.6% [6.9, 31.8] (n = 64) |
| mage-transmutation | Mage | 74 | 35.1% [22.2, 50.8] (n = 74) | 25.7% [14.5, 41.3] (n = 74) |
| mech-adaptive-shift | Mech | 214 | 27.1% [19.7, 36.1] (n = 214) | 13.6% [8.5, 21.0] (n = 214) |
| mech-countermeasure | Mech | 103 | 33.0% [22.0, 46.3] (n = 103) | 10.7% [4.9, 21.8] (n = 103) |
| mech-overclock | Mech | 77 | 50.6% [35.6, 65.6] (n = 77) | 10.4% [4.1, 23.8] (n = 77) |
| mirror-curse | universal | 2330 | 52.1% [49.4, 54.9] (n = 2330) | 11.9% [10.1, 13.9] (n = 2326) |
| ninja-assassins-mark | Ninja | 77 | 51.9% [36.6, 67.0] (n = 77) | 13.0% [5.7, 27.1] (n = 77) |
| ninja-shadow-feint | Ninja | 68 | 61.8% [45.0, 76.1] (n = 68) | 36.8% [22.9, 53.3] (n = 68) |
| ninja-smoke-screen | Ninja | 70 | 47.1% [31.9, 62.9] (n = 70) | 12.9% [5.5, 27.1] (n = 70) |
| pirate-broadside | Pirate | 76 | 46.1% [31.5, 61.3] (n = 76) | 17.1% [8.7, 30.8] (n = 76) |
| pirate-plunder | Pirate | 60 | 63.3% [45.5, 78.1] (n = 60) | 38.3% [23.4, 55.8] (n = 60) |
| pirate-victory-rum | Pirate | 74 | 40.5% [26.3, 56.6] (n = 74) | 23.0% [13.1, 37.1] (n = 74) |
| samurai-focused-strike | Samurai | 62 | 61.3% [43.8, 76.3] (n = 62) | 12.9% [5.1, 28.9] (n = 62) |
| samurai-perfect-parry | Samurai | 74 | 54.1% [38.4, 69.0] (n = 74) | 29.7% [17.5, 45.8] (n = 74) |
| samurai-unwavering-blade | Samurai | 71 | 49.3% [33.8, 64.9] (n = 71) | 29.0% [16.8, 45.1] (n = 69) |
| spell-shield | universal | 2603 | 52.1% [49.6, 54.7] (n = 2603) | 5.3% [4.2, 6.6] (n = 2569) |
| spirit-mind-fog | Spirit | 227 | 47.1% [38.2, 56.2] (n = 227) | 35.1% [27.0, 44.1] (n = 225) |
| spirit-phantom-ward | Spirit | 50 | 56.0% [37.8, 72.7] (n = 50) | 24.0% [11.4, 43.7] (n = 50) |
| spirit-spirit-silence | Spirit | 66 | 45.5% [29.5, 62.4] (n = 66) | 15.2% [6.6, 31.0] (n = 66) |
| time-snare | universal | 2228 | 67.6% [64.9, 70.2] (n = 2228) | 19.1% [16.9, 21.4] (n = 2224) |
| undead-deathless | Undead | 70 | 50.0% [34.5, 65.5] (n = 70) | 18.6% [9.2, 33.9] (n = 70) |
| undead-grave-chill | Undead | 72 | 43.1% [28.9, 58.5] (n = 72) | 9.7% [3.7, 23.0] (n = 72) |
| undead-raise-the-fallen | Undead | 80 | 57.5% [41.9, 71.7] (n = 80) | 36.3% [23.6, 51.1] (n = 80) |
| weakening-curse | universal | 2303 | 68.9% [66.2, 71.4] (n = 2303) | 18.9% [16.7, 21.2] (n = 2301) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29692 |
| Duels per set | 3: 3861 (48.3%); 4: 2586 (32.3%); 5: 1553 (19.4%) |
| Seat 1 wins the set | 50.0% [49.8, 50.1] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.0] (n = 29692) |
| Initial marker holder wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 29692) |
| Tie-breaks | FINAL_SPEED: 1136 (3.8%); NONE: 28334 (95.4%); PRIORITY_MARKER: 222 (0.7%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5908 | 4487 | 53.9% [52.0, 55.8] (n = 4487) |
| Celestial | 29204 | 10186 | 7813 | 52.7% [51.3, 54.2] (n = 7813) |
| Demon | 16856 | 5296 | 3953 | 48.5% [46.3, 50.7] (n = 3953) |
| Dragon | 28740 | 9296 | 6785 | 46.3% [44.7, 48.0] (n = 6785) |
| Knight | 16120 | 5116 | 3770 | 55.2% [53.0, 57.4] (n = 3770) |
| Mage | 15364 | 4840 | 3603 | 45.9% [43.7, 48.2] (n = 3603) |
| Mech | 26900 | 8686 | 6266 | 45.6% [43.9, 47.3] (n = 6266) |
| Ninja | 16412 | 5608 | 4127 | 51.2% [49.1, 53.2] (n = 4127) |
| Pirate | 15360 | 5086 | 3795 | 48.9% [46.6, 51.1] (n = 3795) |
| Samurai | 16200 | 5620 | 4280 | 49.2% [47.2, 51.3] (n = 4280) |
| Spirit | 26996 | 9304 | 6779 | 53.1% [51.6, 54.7] (n = 6779) |
| Undead | 15388 | 5054 | 3726 | 49.0% [46.7, 51.2] (n = 3726) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 742 | 8.0% [5.6, 11.1] (n = 742) |
| 2+1+1+1 | 2426 | 22.3% [20.2, 24.5] (n = 2426) |
| 2+2+1 | 2052 | 34.6% [31.9, 37.3] (n = 2052) |
| 3+1+1 | 1456 | 45.3% [42.0, 48.6] (n = 1456) |
| 3+2 | 4668 | 53.8% [52.1, 55.6] (n = 4668) |
| 4+1 | 2664 | 61.6% [59.2, 63.9] (n = 2664) |
| 5 | 1992 | 94.4% [92.9, 95.6] (n = 1992) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9280 |
| partnership qualifies | 3156 |
| two factions with two fighters, not partners | 3564 |

| Deck archetype | Set win rate |
|---|---|
| duo | 62.5% [60.9, 64.1] (n = 3208) |
| pair-duo | 53.2% [51.9, 54.5] (n = 3276) |
| quad | 46.7% [45.3, 48.2] (n = 3220) |
| random | 38.8% [37.2, 40.4] (n = 3188) |
| ready | 48.6% [47.3, 49.9] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59384 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15676 | 26.4% | 15514 | 76 | 86 | 39.1% [38.0, 40.1] (n = 15676) |
| tier II | 25075 | 42.2% | 24983 | 92 | 0 | 59.3% [58.5, 60.1] (n = 25075) |
| tier III | 7019 | 11.8% | 6977 | 42 | 0 | 82.3% [80.9, 83.6] (n = 7019) |
| partnership | 11620 | 19.6% | 11548 | 56 | 16 | 57.7% [56.4, 59.0] (n = 11620) |
| pair same-faction | 13473 | 22.7% | 13419 | 46 | 8 | 58.0% [57.1, 58.9] (n = 13473) |
| pair cross-faction | 8269 | 13.9% | 8216 | 21 | 32 | 43.1% [41.7, 44.5] (n = 8269) |
| chain 1-faction | 9787 | 16.5% | 9755 | 32 | 0 | 78.6% [77.5, 79.6] (n = 9787) |
| chain 2-faction | 314 | 0.5% | 308 | 6 | 0 | 56.4% [48.8, 63.6] (n = 314) |
| chain 3-faction | 22 | 0.0% | 22 | 0 | 0 | 54.5% [28.0, 78.7] (n = 22) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21742 / 10123 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 330 (3.3%); pair same-faction: 9787 (96.7%) |
| Most selected synergies | celestial-host-ii (3624), spirit-veil-ii (2898), dragon-roost-ii (2817), mech-assembly-ii (2538), celestial-host-i (2250), beast-wild-pack-ii (2000), spirit-veil-i (1937), samurai-dojo-ii (1844) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7979 (13.4%); 1: 19946 (33.6%); 2: 23068 (38.8%); 3: 8391 (14.1%) |
| Duel win rate with 0 synergies | 18.5% [17.4, 19.8] (n = 7979) |
| Duel win rate with 1 synergies | 42.9% [42.2, 43.6] (n = 19946) |
| Duel win rate with 2 synergies | 64.2% [63.5, 64.9] (n = 23068) |
| Duel win rate with 3 synergies | 57.8% [56.4, 59.3] (n = 8391) |
| Applied effects on a fighter | mean 3.33, sd 1.55 |
| Own sources with an applied effect | mean 2.41, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 23.9% [23.5, 24.4] (n = 51405) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 126; magic card: 49; own ability: 126; own magic: 49 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 729 (2.5%); no counter: 9962 (33.6%); one side's counter bonus applied: 19001 (64.0%) |
| The sole counter bonus wins the duel | 69.2% [68.2, 70.1] (n = 19001) |
| Counter cycle | normal: 29692 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.2% [32.9, 33.5] (n = 59384) |
| Side with magic wins | 59.9% [59.1, 60.6] (n = 19706) |
| Own magic decided the duel | 16.2% [15.5, 16.9] (n = 19657) |
| Suppressed committed magic | armor-shatter: 35; beast-feral-rage: 2; beast-savage-bite: 2; celestial-last-light: 4; celestial-purify: 8; demon-blood-pact: 2; demon-damnation: 4; demon-hex-of-ruin: 4; dragon-dragonfire: 6; dragon-dragonscale: 5; dragon-tyrants-roar: 8; flame-blade: 55; iron-fortress: 32; knight-hold-the-line: 4; knight-rally-banner: 2; lightning-dash: 16; mage-arcane-surge: 1; mage-counterspell: 2; mech-adaptive-shift: 6; mech-countermeasure: 2; mech-overclock: 4; mirror-curse: 42; ninja-assassins-mark: 4; pirate-broadside: 6; pirate-victory-rum: 4; samurai-perfect-parry: 2; samurai-unwavering-blade: 6; spell-shield: 26; spirit-mind-fog: 8; spirit-spirit-silence: 2; time-snare: 32; undead-deathless: 2; undead-grave-chill: 4; undead-raise-the-fallen: 2; weakening-curse: 41 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1778 | 57.9% [54.7, 61.0] (n = 1778) |
| beast-feral-rage | 148 | 76.4% [66.1, 84.3] (n = 148) |
| beast-pack-call | 163 | 69.3% [58.9, 78.1] (n = 163) |
| beast-savage-bite | 105 | 58.1% [45.0, 70.1] (n = 105) |
| celestial-divine-blessing | 144 | 72.9% [61.9, 81.7] (n = 144) |
| celestial-last-light | 119 | 67.2% [55.2, 77.4] (n = 119) |
| celestial-purify | 296 | 39.5% [32.3, 47.2] (n = 296) |
| demon-blood-pact | 144 | 68.1% [56.6, 77.7] (n = 144) |
| demon-damnation | 106 | 42.5% [29.8, 56.2] (n = 106) |
| demon-hex-of-ruin | 150 | 71.3% [60.8, 80.0] (n = 150) |
| dragon-dragonfire | 304 | 45.1% [37.4, 53.0] (n = 304) |
| dragon-dragonscale | 148 | 74.3% [63.1, 83.0] (n = 148) |
| dragon-tyrants-roar | 176 | 68.2% [58.4, 76.6] (n = 176) |
| flame-blade | 3240 | 71.2% [69.0, 73.2] (n = 3240) |
| iron-fortress | 2015 | 62.5% [59.5, 65.4] (n = 2015) |
| knight-aegis | 128 | 55.5% [43.6, 66.7] (n = 128) |
| knight-hold-the-line | 121 | 66.9% [54.8, 77.2] (n = 121) |
| knight-rally-banner | 146 | 74.0% [63.0, 82.6] (n = 146) |
| lightning-dash | 1462 | 65.5% [62.0, 68.8] (n = 1462) |
| mage-arcane-surge | 151 | 67.5% [56.5, 76.9] (n = 151) |
| mage-counterspell | 107 | 56.1% [43.0, 68.4] (n = 107) |
| mage-transmutation | 109 | 53.2% [40.7, 65.3] (n = 109) |
| mech-adaptive-shift | 262 | 31.3% [24.1, 39.6] (n = 262) |
| mech-countermeasure | 147 | 53.7% [42.7, 64.4] (n = 147) |
| mech-overclock | 127 | 66.1% [53.3, 76.9] (n = 127) |
| mirror-curse | 1441 | 45.9% [42.3, 49.5] (n = 1441) |
| ninja-assassins-mark | 124 | 68.5% [56.2, 78.7] (n = 124) |
| ninja-shadow-feint | 124 | 72.6% [60.2, 82.2] (n = 124) |
| ninja-smoke-screen | 121 | 60.3% [47.8, 71.7] (n = 121) |
| pirate-broadside | 122 | 57.4% [44.8, 69.1] (n = 122) |
| pirate-plunder | 94 | 76.6% [62.7, 86.4] (n = 94) |
| pirate-victory-rum | 116 | 59.5% [47.3, 70.6] (n = 116) |
| samurai-focused-strike | 122 | 61.5% [49.0, 72.6] (n = 122) |
| samurai-perfect-parry | 150 | 57.3% [46.1, 67.9] (n = 150) |
| samurai-unwavering-blade | 140 | 66.4% [54.9, 76.3] (n = 140) |
| spell-shield | 1686 | 42.8% [39.6, 46.0] (n = 1686) |
| spirit-mind-fog | 285 | 47.7% [40.0, 55.5] (n = 285) |
| spirit-phantom-ward | 92 | 56.5% [42.6, 69.5] (n = 92) |
| spirit-spirit-silence | 130 | 64.6% [52.5, 75.1] (n = 130) |
| time-snare | 1404 | 63.7% [60.2, 67.0] (n = 1404) |
| undead-deathless | 130 | 57.7% [46.1, 68.5] (n = 130) |
| undead-grave-chill | 132 | 68.2% [56.2, 78.1] (n = 132) |
| undead-raise-the-fallen | 123 | 62.6% [50.3, 73.4] (n = 123) |
| weakening-curse | 1374 | 59.0% [55.5, 62.5] (n = 1374) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5703 (19.2%); chaotic-battlefield: 6122 (20.6%); heavy-fog: 5886 (19.8%); knights-kingdom: 5926 (20.0%); wind-festival: 6055 (20.4%) |
| Chosen by the previous loser | blood-moon: 4171; chaotic-battlefield: 4510; heavy-fog: 4194; knights-kingdom: 4390; wind-festival: 4427 |
| The chooser wins the duel | 36.5% [35.5, 37.4] (n = 21692) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.34, sd 5.21; max 68 |
| Loser's power | mean 29.62, sd 4.74 |
| Margin | mean 6.72, sd 5.08; max 36 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 14 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.0% [59.5, 60.6] (n = 28744) |
| strength MODERATE | 45.2% [44.4, 45.9] (n = 19848) |
| strength STRONG | 33.9% [32.4, 35.4] (n = 6851) |
| strength EXCEPTIONAL | 29.2% [27.3, 31.1] (n = 3941) |
| stat total 15 | 28.5% [25.8, 31.3] (n = 1825) |
| stat total 16 | 29.7% [27.2, 32.4] (n = 2116) |
| stat total 17 | 28.3% [26.1, 30.7] (n = 2687) |
| stat total 18 | 37.4% [35.5, 39.5] (n = 4164) |
| stat total 19 | 42.3% [41.4, 43.3] (n = 13934) |
| stat total 20 | 51.9% [50.2, 53.5] (n = 5914) |
| stat total 21 | 59.4% [58.7, 60.0] (n = 24679) |
| stat total 22 | 63.9% [61.9, 65.9] (n = 4065) |
| submitted stance ATTACK | 54.0% [53.3, 54.7] (n = 22643) |
| submitted stance DEFENSE | 50.4% [49.5, 51.3] (n = 18763) |
| submitted stance SPEED | 44.5% [43.6, 45.5] (n = 17978) |
| Own ability decisive (all fighters) | 8.6% [8.3, 8.9] (n = 59258) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_shield_maiden | Knight | WEAK | 21 | 480 | 368 | 75.0% [68.3, 80.7] (n = 368) | 66.5% [60.5, 71.9] (n = 480) | 25.0% [19.4, 31.6] (n = 368) | 9.5% [6.0, 14.9] (n = 368) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 388 | 319 | 72.1% [64.8, 78.4] (n = 319) | 63.4% [57.3, 69.1] (n = 388) | 91.2% [85.9, 94.7] (n = 319) | 16.3% [11.5, 22.7] (n = 319) | high |
| celestial_choir_herald | Celestial | WEAK | 21 | 478 | 369 | 69.6% [63.1, 75.5] (n = 369) | 61.9% [56.4, 67.1] (n = 478) | 89.2% [84.0, 92.8] (n = 369) | 16.5% [12.1, 22.2] (n = 369) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 456 | 396 | 67.9% [61.4, 73.8] (n = 396) | 64.7% [59.3, 69.7] (n = 456) | 81.1% [75.2, 85.8] (n = 396) | 9.3% [6.1, 14.0] (n = 396) | high |
| celestial_halo_guard | Celestial | WEAK | 22 | 1672 | 1339 | 67.9% [64.4, 71.2] (n = 1339) | 63.6% [60.9, 66.2] (n = 1672) | 19.5% [16.5, 22.8] (n = 1339) | 4.1% [2.9, 5.8] (n = 1339) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 454 | 375 | 67.2% [60.0, 73.6] (n = 375) | 64.3% [58.8, 69.5] (n = 454) | 15.5% [11.1, 21.1] (n = 375) | 3.7% [1.9, 7.3] (n = 375) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 486 | 375 | 66.9% [59.7, 73.4] (n = 375) | 54.9% [49.7, 60.1] (n = 486) | 98.1% [94.6, 99.4] (n = 375) | 16.5% [12.1, 22.1] (n = 375) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1394 | 1029 | 66.7% [62.8, 70.3] (n = 1029) | 60.5% [57.5, 63.5] (n = 1394) | 32.1% [28.3, 36.1] (n = 1029) | 18.3% [15.2, 21.9] (n = 1021) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 478 | 378 | 65.9% [59.1, 72.1] (n = 378) | 63.4% [58.0, 68.4] (n = 478) | 42.9% [36.3, 49.7] (n = 378) | 7.9% [4.9, 12.6] (n = 378) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 514 | 410 | 65.9% [59.1, 72.0] (n = 410) | 61.9% [56.9, 66.6] (n = 514) | 32.0% [26.2, 38.3] (n = 410) | 8.5% [5.5, 13.1] (n = 410) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 414 | 257 | 65.8% [57.2, 73.4] (n = 257) | 55.3% [49.0, 61.5] (n = 414) | 61.1% [52.5, 69.0] (n = 257) | 24.9% [17.9, 33.5] (n = 257) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 528 | 438 | 65.8% [59.0, 71.9] (n = 438) | 69.5% [64.4, 74.2] (n = 528) | 29.7% [23.8, 36.3] (n = 438) | 3.7% [1.9, 7.1] (n = 438) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 500 | 391 | 65.7% [59.0, 71.9] (n = 391) | 62.6% [57.2, 67.7] (n = 500) | 45.0% [38.1, 52.1] (n = 391) | 5.1% [2.8, 9.2] (n = 391) | high |
| beast_cave_bear | Beast | WEAK | 21 | 532 | 426 | 65.5% [59.5, 71.0] (n = 426) | 60.5% [56.0, 64.9] (n = 532) | 69.5% [63.7, 74.7] (n = 426) | 10.6% [7.2, 15.2] (n = 426) | high |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1378 | 1092 | 65.5% [61.5, 69.3] (n = 1092) | 60.9% [57.8, 63.9] (n = 1378) | 24.5% [21.1, 28.1] (n = 1092) | 5.6% [4.0, 7.8] (n = 1092) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 496 | 397 | 64.7% [58.1, 70.8] (n = 397) | 63.1% [57.4, 68.5] (n = 496) | 13.9% [9.7, 19.4] (n = 397) | 3.5% [1.7, 7.1] (n = 397) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 522 | 411 | 64.7% [58.4, 70.5] (n = 411) | 61.3% [56.0, 66.3] (n = 522) | 68.6% [62.5, 74.1] (n = 411) | 7.8% [4.9, 12.2] (n = 411) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 544 | 438 | 64.4% [57.6, 70.6] (n = 438) | 63.4% [58.1, 68.4] (n = 544) | 5.5% [3.2, 9.2] (n = 438) | 0.5% [0.1, 2.5] (n = 438) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 456 | 313 | 64.2% [56.6, 71.2] (n = 313) | 55.3% [49.3, 61.1] (n = 456) | 98.1% [94.5, 99.3] (n = 313) | 6.8% [3.9, 11.8] (n = 307) | high |
| knight_iron_charger | Knight | WEAK | 21 | 434 | 356 | 63.8% [56.3, 70.6] (n = 356) | 65.9% [59.8, 71.5] (n = 434) | 4.5% [2.3, 8.6] (n = 356) | 0.0% [0.0, 1.1] (n = 356) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 458 | 360 | 63.6% [56.5, 70.2] (n = 360) | 57.6% [51.8, 63.2] (n = 458) | 68.9% [62.5, 74.6] (n = 360) | 6.9% [4.1, 11.5] (n = 360) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 474 | 372 | 63.2% [56.2, 69.7] (n = 372) | 59.7% [53.8, 65.3] (n = 474) | 26.9% [21.0, 33.6] (n = 372) | 5.6% [3.2, 9.8] (n = 372) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 496 | 411 | 63.0% [56.4, 69.2] (n = 411) | 60.5% [55.1, 65.7] (n = 496) | 34.8% [28.6, 41.5] (n = 411) | 8.5% [5.4, 13.1] (n = 411) | high |
| spirit_whispering_shade | Spirit | WEAK | 21 | 454 | 361 | 62.9% [55.6, 69.7] (n = 361) | 62.8% [57.0, 68.2] (n = 454) | 15.8% [11.0, 22.2] (n = 361) | 0.0% [0.0, 1.1] (n = 361) | high |
| spirit_moon_hare | Spirit | MODERATE | 20 | 376 | 272 | 62.9% [54.9, 70.2] (n = 272) | 53.2% [46.8, 59.4] (n = 376) | 65.8% [58.0, 72.8] (n = 272) | 12.1% [7.6, 18.8] (n = 272) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 426 | 337 | 62.0% [54.5, 69.0] (n = 337) | 64.6% [58.7, 70.0] (n = 426) | 30.6% [24.0, 38.0] (n = 337) | 3.6% [1.7, 7.7] (n = 329) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 482 | 377 | 61.8% [54.8, 68.3] (n = 377) | 58.9% [53.2, 64.4] (n = 482) | 76.1% [70.2, 81.2] (n = 377) | 9.5% [6.2, 14.4] (n = 377) |  |
| undead_restless_shade | Undead | WEAK | 21 | 446 | 348 | 61.2% [53.8, 68.1] (n = 348) | 56.1% [50.2, 61.7] (n = 446) | 69.0% [61.7, 75.4] (n = 348) | 8.3% [5.1, 13.3] (n = 348) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 574 | 463 | 61.1% [54.8, 67.1] (n = 463) | 65.3% [60.3, 70.0] (n = 574) | 29.6% [24.2, 35.6] (n = 463) | 1.3% [0.5, 3.4] (n = 463) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 518 | 383 | 60.8% [54.0, 67.3] (n = 383) | 63.1% [57.8, 68.2] (n = 518) | 33.9% [27.4, 41.1] (n = 383) | 2.3% [1.0, 5.4] (n = 383) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 484 | 392 | 60.7% [54.2, 66.9] (n = 392) | 58.7% [53.2, 63.9] (n = 484) | 78.3% [72.5, 83.2] (n = 392) | 8.4% [5.4, 12.9] (n = 392) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 454 | 331 | 60.1% [52.7, 67.1] (n = 331) | 60.8% [54.8, 66.5] (n = 454) | 36.0% [29.1, 43.5] (n = 331) | 5.4% [2.9, 9.9] (n = 331) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 634 | 525 | 60.0% [54.1, 65.6] (n = 525) | 66.7% [62.3, 70.8] (n = 634) | 7.2% [4.8, 10.8] (n = 525) | 0.4% [0.1, 2.1] (n = 525) |  |
| beast_wild_boar | Beast | WEAK | 21 | 516 | 440 | 60.0% [53.5, 66.2] (n = 440) | 61.0% [55.8, 66.1] (n = 516) | 14.8% [10.9, 19.8] (n = 440) | 3.6% [1.9, 6.8] (n = 440) |  |
| mech_steam_golem | Mech | WEAK | 21 | 468 | 391 | 59.6% [52.7, 66.1] (n = 391) | 59.0% [53.5, 64.2] (n = 468) | 10.7% [7.2, 15.6] (n = 391) | 1.0% [0.3, 3.7] (n = 391) |  |
| undead_bone_archer | Undead | WEAK | 21 | 388 | 306 | 59.2% [51.2, 66.7] (n = 306) | 60.1% [53.7, 66.1] (n = 388) | 53.9% [46.0, 61.7] (n = 306) | 4.6% [2.3, 8.9] (n = 306) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 374 | 270 | 58.9% [50.7, 66.6] (n = 270) | 51.1% [44.5, 57.6] (n = 374) | 60.7% [52.2, 68.7] (n = 270) | 13.0% [8.4, 19.6] (n = 270) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1388 | 1038 | 58.8% [54.7, 62.7] (n = 1038) | 60.9% [57.7, 64.0] (n = 1388) | 0.0% [0.0, 0.4] (n = 1038) | 6.4% [4.6, 8.8] (n = 1038) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 240 | 166 | 58.4% [48.2, 68.0] (n = 166) | 35.8% [28.1, 44.3] (n = 240) | 96.4% [89.9, 98.8] (n = 166) | 42.8% [32.9, 53.2] (n = 166) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 486 | 396 | 58.3% [51.4, 64.9] (n = 396) | 60.3% [54.9, 65.4] (n = 486) | 73.2% [67.2, 78.5] (n = 396) | 10.6% [7.2, 15.3] (n = 396) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 524 | 430 | 58.1% [51.6, 64.4] (n = 430) | 61.1% [56.0, 65.9] (n = 524) | 50.9% [44.4, 57.4] (n = 430) | 7.4% [4.8, 11.4] (n = 430) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 412 | 308 | 57.8% [50.0, 65.2] (n = 308) | 50.0% [44.1, 55.9] (n = 412) | 49.4% [41.9, 56.8] (n = 308) | 5.8% [3.2, 10.4] (n = 308) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 264 | 189 | 57.7% [47.8, 67.0] (n = 189) | 50.8% [42.6, 58.8] (n = 264) | 100.0% [98.0, 100.0] (n = 189) | 16.9% [10.6, 25.9] (n = 189) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 468 | 387 | 57.6% [50.6, 64.3] (n = 387) | 62.0% [56.1, 67.5] (n = 468) | 32.3% [26.1, 39.1] (n = 387) | 6.7% [4.0, 11.1] (n = 387) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 536 | 426 | 57.5% [51.0, 63.7] (n = 426) | 56.5% [51.5, 61.4] (n = 536) | 39.9% [33.7, 46.5] (n = 426) | 9.2% [6.0, 13.6] (n = 426) |  |
| beast_silverback | Beast | MODERATE | 20 | 420 | 325 | 57.2% [49.9, 64.2] (n = 325) | 56.7% [50.4, 62.7] (n = 420) | 26.2% [20.2, 33.1] (n = 325) | 5.8% [3.2, 10.4] (n = 325) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 448 | 352 | 57.1% [50.0, 63.9] (n = 352) | 57.8% [52.1, 63.3] (n = 448) | 35.8% [29.0, 43.2] (n = 352) | 3.7% [1.8, 7.5] (n = 352) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 558 | 465 | 57.0% [50.9, 62.9] (n = 465) | 57.9% [53.1, 62.6] (n = 558) | 27.7% [22.2, 34.1] (n = 465) | 0.9% [0.2, 3.1] (n = 465) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 432 | 353 | 56.9% [49.2, 64.4] (n = 353) | 54.4% [48.4, 60.2] (n = 432) | 28.9% [22.9, 35.7] (n = 353) | 4.2% [2.2, 8.1] (n = 353) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 516 | 400 | 56.8% [50.1, 63.2] (n = 400) | 56.4% [50.9, 61.7] (n = 516) | 33.5% [27.5, 40.1] (n = 400) | 4.5% [2.5, 8.0] (n = 400) |  |
| mage_star_sage | Mage | MODERATE | 20 | 368 | 277 | 56.7% [48.3, 64.7] (n = 277) | 49.5% [43.5, 55.4] (n = 368) | 41.9% [33.9, 50.3] (n = 277) | 15.5% [10.6, 22.1] (n = 277) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 484 | 401 | 56.6% [49.9, 63.1] (n = 401) | 59.9% [54.4, 65.2] (n = 484) | 11.5% [7.6, 17.0] (n = 401) | 2.0% [0.8, 5.0] (n = 401) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 546 | 424 | 55.9% [49.6, 62.0] (n = 424) | 62.5% [57.3, 67.3] (n = 546) | 31.1% [25.3, 37.6] (n = 424) | 6.1% [3.6, 10.2] (n = 424) |  |
| mage_ley_walker | Mage | WEAK | 21 | 490 | 380 | 55.3% [48.1, 62.2] (n = 380) | 56.7% [51.1, 62.2] (n = 490) | 39.2% [32.7, 46.2] (n = 380) | 3.4% [1.7, 7.0] (n = 380) |  |
| undead_grave_digger | Undead | WEAK | 21 | 454 | 371 | 55.3% [48.2, 62.1] (n = 371) | 61.0% [55.5, 66.3] (n = 454) | 27.8% [21.9, 34.5] (n = 371) | 3.8% [1.9, 7.3] (n = 371) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1376 | 1095 | 55.2% [51.1, 59.2] (n = 1095) | 57.8% [54.6, 61.0] (n = 1376) | 40.7% [36.6, 45.0] (n = 1095) | 4.7% [3.2, 6.9] (n = 1095) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 372 | 247 | 55.1% [46.2, 63.7] (n = 247) | 56.7% [50.1, 63.1] (n = 372) | 48.6% [40.7, 56.6] (n = 247) | 5.3% [2.5, 10.6] (n = 247) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 450 | 380 | 55.0% [48.3, 61.6] (n = 380) | 62.4% [56.7, 67.8] (n = 450) | 36.3% [30.0, 43.1] (n = 380) | 4.7% [2.5, 8.7] (n = 380) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1326 | 999 | 55.0% [50.8, 59.1] (n = 999) | 58.6% [55.3, 61.8] (n = 1326) | 6.6% [4.8, 9.1] (n = 999) | 1.2% [0.6, 2.6] (n = 999) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 292 | 220 | 54.5% [45.5, 63.3] (n = 220) | 45.5% [38.6, 52.7] (n = 292) | 90.9% [84.4, 94.9] (n = 220) | 20.5% [13.9, 29.1] (n = 220) |  |
| mech_signal_relay | Mech | WEAK | 21 | 502 | 364 | 54.4% [47.3, 61.4] (n = 364) | 55.0% [49.4, 60.5] (n = 502) | 50.0% [42.8, 57.2] (n = 364) | 9.9% [6.3, 15.2] (n = 364) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1320 | 937 | 54.2% [49.8, 58.6] (n = 937) | 57.4% [54.0, 60.8] (n = 1320) | 64.8% [60.4, 68.9] (n = 937) | 9.3% [7.0, 12.2] (n = 937) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 384 | 270 | 54.1% [45.9, 62.0] (n = 270) | 49.5% [43.3, 55.6] (n = 384) | 30.0% [23.1, 37.9] (n = 270) | 6.3% [3.4, 11.3] (n = 270) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 356 | 262 | 53.4% [45.4, 61.3] (n = 262) | 47.2% [41.0, 53.5] (n = 356) | 80.2% [72.2, 86.3] (n = 262) | 10.7% [6.5, 17.1] (n = 262) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 494 | 390 | 53.3% [46.6, 60.0] (n = 390) | 63.6% [57.9, 68.9] (n = 494) | 12.3% [8.2, 18.1] (n = 390) | 0.5% [0.1, 2.9] (n = 390) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1348 | 1010 | 52.6% [48.4, 56.7] (n = 1010) | 54.7% [51.5, 58.0] (n = 1348) | 36.3% [32.2, 40.7] (n = 1010) | 4.5% [3.0, 6.5] (n = 1010) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1314 | 958 | 52.5% [48.3, 56.7] (n = 958) | 53.0% [49.6, 56.3] (n = 1314) | 71.9% [68.0, 75.5] (n = 958) | 7.9% [5.9, 10.6] (n = 958) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 1006 | 806 | 52.2% [47.7, 56.8] (n = 806) | 47.9% [44.1, 51.8] (n = 1006) | 97.8% [95.8, 98.8] (n = 806) | 10.8% [8.2, 14.0] (n = 806) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 264 | 219 | 52.1% [42.7, 61.3] (n = 219) | 51.5% [43.5, 59.4] (n = 264) | 58.0% [48.3, 67.1] (n = 219) | 6.4% [3.2, 12.4] (n = 219) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 404 | 318 | 51.3% [44.0, 58.5] (n = 318) | 57.2% [51.3, 62.9] (n = 404) | 27.0% [20.6, 34.7] (n = 318) | 3.1% [1.4, 6.8] (n = 318) |  |
| mage_battle_mage | Mage | WEAK | 21 | 424 | 334 | 50.9% [43.6, 58.2] (n = 334) | 53.5% [47.5, 59.5] (n = 424) | 30.2% [23.7, 37.7] (n = 334) | 1.8% [0.6, 5.1] (n = 334) |  |
| mage_storm_caller | Mage | STRONG | 18 | 244 | 188 | 50.5% [40.6, 60.4] (n = 188) | 40.2% [32.3, 48.6] (n = 244) | 97.9% [92.5, 99.4] (n = 188) | 23.9% [16.4, 33.6] (n = 188) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 1058 | 766 | 50.3% [45.5, 55.0] (n = 766) | 50.4% [46.7, 54.1] (n = 1058) | 39.4% [34.7, 44.3] (n = 766) | 11.9% [8.9, 15.5] (n = 751) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 342 | 243 | 50.2% [41.6, 58.8] (n = 243) | 49.4% [42.5, 56.4] (n = 342) | 99.2% [95.5, 99.9] (n = 243) | 8.6% [4.9, 14.8] (n = 243) |  |
| demon_soul_taker | Demon | STRONG | 18 | 310 | 206 | 49.5% [40.0, 59.0] (n = 206) | 36.5% [29.8, 43.7] (n = 310) | 98.1% [93.3, 99.5] (n = 206) | 28.6% [20.6, 38.3] (n = 206) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1362 | 1032 | 49.3% [45.2, 53.4] (n = 1032) | 55.4% [52.2, 58.4] (n = 1362) | 27.7% [23.9, 31.9] (n = 1032) | 4.7% [3.2, 7.0] (n = 1032) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 328 | 226 | 49.1% [40.6, 57.7] (n = 226) | 50.6% [43.8, 57.4] (n = 328) | 40.3% [31.6, 49.6] (n = 226) | 13.7% [8.6, 21.2] (n = 226) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 304 | 200 | 49.0% [39.3, 58.7] (n = 200) | 52.6% [45.5, 59.7] (n = 304) | 92.0% [85.0, 95.9] (n = 200) | 12.0% [7.2, 19.3] (n = 200) |  |
| beast_den_mother | Beast | MODERATE | 20 | 426 | 312 | 48.7% [41.5, 56.0] (n = 312) | 54.0% [47.7, 60.1] (n = 426) | 54.8% [46.6, 62.8] (n = 312) | 4.9% [2.6, 8.9] (n = 308) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 350 | 247 | 48.2% [40.2, 56.3] (n = 247) | 43.7% [37.4, 50.3] (n = 350) | 68.8% [60.7, 76.0] (n = 247) | 9.3% [5.5, 15.4] (n = 247) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 312 | 206 | 48.1% [38.6, 57.6] (n = 206) | 47.1% [40.0, 54.3] (n = 312) | 99.0% [94.7, 99.8] (n = 206) | 15.0% [9.3, 23.5] (n = 206) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 330 | 234 | 47.9% [39.9, 56.0] (n = 234) | 47.9% [41.4, 54.4] (n = 330) | 31.6% [24.0, 40.4] (n = 234) | 1.3% [0.3, 4.8] (n = 234) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 334 | 244 | 47.5% [39.5, 55.7] (n = 244) | 45.2% [38.3, 52.4] (n = 334) | 94.3% [88.8, 97.1] (n = 244) | 11.9% [7.1, 19.1] (n = 244) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 304 | 249 | 47.4% [39.3, 55.6] (n = 249) | 47.0% [39.8, 54.5] (n = 304) | 95.2% [89.9, 97.8] (n = 249) | 6.6% [3.4, 12.3] (n = 243) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 288 | 217 | 47.0% [38.7, 55.4] (n = 217) | 45.1% [37.7, 52.8] (n = 288) | 40.1% [31.4, 49.4] (n = 217) | 8.3% [4.4, 15.0] (n = 217) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 912 | 597 | 46.9% [41.4, 52.5] (n = 597) | 42.7% [38.7, 46.7] (n = 912) | 98.3% [96.1, 99.3] (n = 597) | 12.0% [8.8, 16.1] (n = 591) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 374 | 267 | 46.4% [38.9, 54.1] (n = 267) | 51.3% [45.2, 57.5] (n = 374) | 15.0% [10.0, 21.8] (n = 267) | 2.2% [0.8, 6.4] (n = 267) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 264 | 202 | 46.0% [37.1, 55.2] (n = 202) | 40.9% [33.4, 48.9] (n = 264) | 53.5% [44.3, 62.4] (n = 202) | 16.8% [10.9, 25.0] (n = 202) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 240 | 155 | 45.8% [35.7, 56.3] (n = 155) | 32.9% [25.5, 41.3] (n = 240) | 96.1% [89.2, 98.7] (n = 155) | 24.5% [16.6, 34.6] (n = 155) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 296 | 230 | 45.7% [36.7, 54.9] (n = 230) | 43.2% [36.2, 50.6] (n = 296) | 56.5% [47.7, 64.9] (n = 230) | 11.7% [7.1, 18.7] (n = 230) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 282 | 193 | 45.6% [36.3, 55.2] (n = 193) | 49.6% [41.9, 57.5] (n = 282) | 39.4% [29.9, 49.7] (n = 193) | 6.2% [2.9, 12.9] (n = 193) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 322 | 233 | 45.5% [36.9, 54.4] (n = 233) | 44.7% [37.8, 51.8] (n = 322) | 47.2% [38.7, 55.9] (n = 233) | 8.6% [4.8, 14.8] (n = 233) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 304 | 214 | 45.3% [36.7, 54.3] (n = 214) | 39.5% [33.0, 46.4] (n = 304) | 56.1% [47.2, 64.5] (n = 214) | 15.9% [10.1, 24.2] (n = 214) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 272 | 204 | 45.1% [35.7, 54.9] (n = 204) | 45.6% [38.2, 53.2] (n = 272) | 95.6% [89.9, 98.1] (n = 204) | 15.7% [9.6, 24.7] (n = 204) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 364 | 294 | 44.9% [37.3, 52.8] (n = 294) | 53.3% [46.8, 59.7] (n = 364) | 2.0% [0.7, 5.8] (n = 294) | 1.4% [0.4, 4.8] (n = 294) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 316 | 224 | 44.6% [35.9, 53.7] (n = 224) | 45.3% [38.3, 52.4] (n = 316) | 51.8% [43.1, 60.3] (n = 224) | 7.6% [4.1, 13.8] (n = 224) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 312 | 212 | 44.3% [35.9, 53.1] (n = 212) | 42.9% [36.2, 49.9] (n = 312) | 24.5% [17.3, 33.6] (n = 212) | 3.8% [1.5, 9.3] (n = 212) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 366 | 250 | 44.0% [36.0, 52.4] (n = 250) | 52.5% [46.0, 58.8] (n = 366) | 48.4% [40.1, 56.8] (n = 250) | 11.6% [7.2, 18.1] (n = 250) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 272 | 197 | 43.7% [34.0, 53.8] (n = 197) | 36.0% [28.8, 44.0] (n = 272) | 98.0% [93.0, 99.4] (n = 197) | 13.2% [7.9, 21.3] (n = 197) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 300 | 201 | 43.3% [34.7, 52.3] (n = 201) | 40.3% [33.6, 47.5] (n = 300) | 40.3% [31.0, 50.4] (n = 201) | 7.5% [3.9, 13.9] (n = 201) |  |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 215 | 43.3% [34.9, 52.1] (n = 215) | 44.1% [36.6, 52.0] (n = 290) | 37.2% [28.7, 46.6] (n = 215) | 12.6% [7.7, 19.9] (n = 215) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 300 | 195 | 43.1% [33.9, 52.8] (n = 195) | 40.3% [33.2, 48.0] (n = 300) | 30.8% [22.4, 40.6] (n = 195) | 2.6% [0.6, 10.5] (n = 193) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 972 | 688 | 43.0% [38.2, 48.0] (n = 688) | 42.0% [38.1, 46.0] (n = 972) | 39.0% [33.8, 44.3] (n = 688) | 6.0% [3.9, 9.1] (n = 688) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 260 | 178 | 42.7% [33.2, 52.8] (n = 178) | 42.7% [34.8, 50.9] (n = 260) | 55.1% [44.8, 64.9] (n = 178) | 10.1% [5.6, 17.6] (n = 178) |  |
| mech_logic_core | Mech | MODERATE | 20 | 978 | 697 | 42.6% [37.8, 47.6] (n = 697) | 44.4% [40.4, 48.4] (n = 978) | 48.6% [43.4, 53.9] (n = 697) | 7.7% [5.4, 11.0] (n = 697) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 272 | 167 | 42.5% [32.6, 53.1] (n = 167) | 41.5% [34.2, 49.3] (n = 272) | 68.9% [58.6, 77.5] (n = 167) | 20.4% [13.1, 30.2] (n = 167) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 228 | 172 | 42.4% [33.1, 52.4] (n = 172) | 35.5% [27.7, 44.2] (n = 228) | 98.8% [93.7, 99.8] (n = 172) | 20.6% [13.5, 30.1] (n = 170) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 306 | 231 | 42.4% [34.2, 51.1] (n = 231) | 47.1% [39.8, 54.5] (n = 306) | 93.9% [88.2, 97.0] (n = 231) | 10.8% [6.6, 17.3] (n = 231) |  |
| undead_banshee | Undead | STRONG | 18 | 278 | 187 | 42.2% [32.7, 52.4] (n = 187) | 38.1% [31.1, 45.7] (n = 278) | 95.7% [89.6, 98.3] (n = 187) | 19.8% [13.3, 28.3] (n = 187) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 970 | 682 | 42.2% [37.2, 47.4] (n = 682) | 38.9% [35.1, 42.7] (n = 970) | 87.4% [83.4, 90.5] (n = 682) | 9.2% [6.7, 12.6] (n = 682) |  |
| undead_ghoul | Undead | MODERATE | 19 | 328 | 244 | 41.8% [34.2, 49.8] (n = 244) | 45.4% [38.9, 52.1] (n = 328) | 97.5% [93.0, 99.2] (n = 244) | 11.5% [7.1, 18.1] (n = 244) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 428 | 283 | 41.7% [33.8, 50.1] (n = 283) | 50.7% [44.4, 57.0] (n = 428) | 33.6% [26.4, 41.5] (n = 283) | 6.0% [3.2, 10.9] (n = 283) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 284 | 231 | 41.6% [33.4, 50.2] (n = 231) | 40.8% [33.8, 48.3] (n = 284) | 39.0% [30.7, 48.0] (n = 231) | 1.7% [0.5, 6.0] (n = 231) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 284 | 195 | 41.5% [32.6, 51.1] (n = 195) | 39.8% [32.4, 47.7] (n = 284) | 97.9% [92.8, 99.4] (n = 195) | 17.4% [11.2, 26.1] (n = 195) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 330 | 224 | 41.5% [32.8, 50.8] (n = 224) | 40.0% [33.0, 47.4] (n = 330) | 92.9% [85.7, 96.6] (n = 224) | 32.7% [24.8, 41.7] (n = 214) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 344 | 250 | 40.4% [32.5, 48.8] (n = 250) | 44.5% [37.9, 51.2] (n = 344) | 53.2% [44.2, 62.0] (n = 250) | 1.6% [0.4, 5.7] (n = 250) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 264 | 184 | 40.2% [31.2, 50.0] (n = 184) | 39.4% [32.1, 47.2] (n = 264) | 94.6% [88.1, 97.6] (n = 184) | 17.9% [11.5, 26.9] (n = 184) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 320 | 219 | 40.2% [31.7, 49.3] (n = 219) | 44.4% [37.5, 51.5] (n = 320) | 99.1% [95.0, 99.8] (n = 219) | 5.9% [2.9, 11.8] (n = 219) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 262 | 185 | 40.0% [31.3, 49.4] (n = 185) | 40.5% [32.9, 48.6] (n = 262) | 37.8% [29.3, 47.2] (n = 185) | 7.6% [3.8, 14.6] (n = 185) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 286 | 188 | 39.9% [30.8, 49.7] (n = 188) | 45.1% [38.1, 52.3] (n = 286) | 51.1% [41.0, 61.0] (n = 188) | 8.5% [4.4, 15.9] (n = 188) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 260 | 161 | 39.8% [30.2, 50.2] (n = 161) | 45.4% [37.3, 53.7] (n = 260) | 100.0% [97.7, 100.0] (n = 161) | 15.5% [9.3, 24.8] (n = 161) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 308 | 227 | 39.6% [31.3, 48.7] (n = 227) | 37.7% [31.1, 44.8] (n = 308) | 99.1% [95.2, 99.8] (n = 227) | 14.7% [9.4, 22.2] (n = 225) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 880 | 640 | 39.4% [34.5, 44.5] (n = 640) | 39.8% [35.7, 44.0] (n = 880) | 70.3% [64.9, 75.2] (n = 640) | 4.7% [2.9, 7.5] (n = 640) | low |
| undead_grave_warden | Undead | STRONG | 18 | 214 | 138 | 39.1% [28.4, 51.0] (n = 138) | 30.4% [22.8, 39.3] (n = 214) | 91.3% [82.3, 96.0] (n = 138) | 14.5% [8.0, 24.7] (n = 138) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 370 | 309 | 38.8% [31.8, 46.4] (n = 309) | 45.4% [38.8, 52.2] (n = 370) | 98.7% [95.4, 99.6] (n = 309) | 5.8% [3.2, 10.5] (n = 309) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 234 | 160 | 38.8% [28.5, 50.1] (n = 160) | 34.2% [26.4, 42.9] (n = 234) | 97.5% [91.3, 99.3] (n = 160) | 23.8% [15.0, 35.5] (n = 160) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 238 | 167 | 38.3% [29.0, 48.6] (n = 167) | 40.8% [33.2, 48.8] (n = 238) | 97.6% [91.7, 99.3] (n = 167) | 14.7% [8.8, 23.7] (n = 163) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 318 | 213 | 38.0% [29.5, 47.4] (n = 213) | 47.8% [40.8, 54.9] (n = 318) | 66.2% [57.2, 74.1] (n = 213) | 8.5% [4.6, 14.9] (n = 213) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 312 | 200 | 38.0% [29.1, 47.7] (n = 200) | 46.8% [39.8, 53.9] (n = 312) | 58.5% [48.9, 67.5] (n = 200) | 13.5% [8.5, 20.8] (n = 200) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 342 | 267 | 37.8% [30.2, 46.1] (n = 267) | 44.7% [38.2, 51.4] (n = 342) | 33.3% [25.7, 41.9] (n = 267) | 9.0% [5.3, 14.8] (n = 267) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 350 | 245 | 37.6% [30.2, 45.5] (n = 245) | 50.0% [43.4, 56.6] (n = 350) | 40.8% [33.1, 49.0] (n = 245) | 3.3% [1.3, 8.1] (n = 245) |  |
| undead_revenant | Undead | MODERATE | 19 | 302 | 208 | 37.5% [28.7, 47.2] (n = 208) | 47.4% [40.1, 54.7] (n = 302) | 15.4% [9.7, 23.5] (n = 208) | 6.3% [3.0, 12.5] (n = 208) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 290 | 185 | 37.3% [27.9, 47.8] (n = 185) | 43.1% [35.9, 50.6] (n = 290) | 31.9% [23.6, 41.5] (n = 185) | 2.2% [0.6, 7.6] (n = 185) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 266 | 175 | 37.1% [28.0, 47.3] (n = 175) | 49.6% [41.6, 57.6] (n = 266) | 54.3% [44.0, 64.2] (n = 175) | 8.6% [4.4, 16.1] (n = 175) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 360 | 268 | 36.6% [29.2, 44.6] (n = 268) | 41.1% [34.9, 47.7] (n = 360) | 48.5% [40.6, 56.5] (n = 268) | 6.0% [3.0, 11.4] (n = 268) | low |
| mech_sentry_turret | Mech | MODERATE | 19 | 856 | 611 | 36.5% [31.7, 41.6] (n = 611) | 33.1% [29.3, 37.1] (n = 856) | 27.5% [22.6, 32.9] (n = 611) | 9.2% [6.4, 13.0] (n = 611) | low |
| mech_power_converter | Mech | MODERATE | 19 | 316 | 221 | 36.2% [28.5, 44.7] (n = 221) | 41.1% [34.5, 48.1] (n = 316) | 61.1% [52.4, 69.1] (n = 221) | 6.3% [3.2, 12.1] (n = 221) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 324 | 227 | 35.7% [27.9, 44.3] (n = 227) | 45.1% [38.2, 52.1] (n = 324) | 55.5% [46.7, 63.9] (n = 227) | 10.0% [5.9, 16.7] (n = 219) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 308 | 228 | 35.1% [27.5, 43.5] (n = 228) | 43.2% [36.1, 50.5] (n = 308) | 100.0% [98.3, 100.0] (n = 228) | 9.0% [5.0, 15.6] (n = 222) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 326 | 221 | 34.8% [26.8, 43.8] (n = 221) | 42.9% [35.9, 50.3] (n = 326) | 49.8% [40.6, 58.9] (n = 221) | 11.8% [7.0, 19.2] (n = 221) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 244 | 164 | 34.8% [25.4, 45.4] (n = 164) | 30.3% [23.3, 38.4] (n = 244) | 100.0% [97.7, 100.0] (n = 164) | 28.7% [20.2, 38.9] (n = 164) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 342 | 240 | 34.2% [26.3, 43.0] (n = 240) | 43.3% [36.6, 50.2] (n = 342) | 38.3% [30.7, 46.6] (n = 240) | 5.0% [2.3, 10.4] (n = 240) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 254 | 177 | 33.9% [25.3, 43.7] (n = 177) | 29.1% [22.5, 36.8] (n = 254) | 93.2% [86.1, 96.8] (n = 177) | 16.9% [10.7, 25.8] (n = 177) | low |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 272 | 181 | 33.1% [24.6, 43.0] (n = 181) | 31.6% [24.9, 39.2] (n = 272) | 98.9% [94.0, 99.8] (n = 181) | 16.6% [10.4, 25.4] (n = 181) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 252 | 161 | 32.9% [24.2, 42.9] (n = 161) | 30.2% [23.6, 37.6] (n = 252) | 98.8% [93.3, 99.8] (n = 161) | 20.5% [13.3, 30.3] (n = 161) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 252 | 168 | 32.7% [23.8, 43.1] (n = 168) | 30.6% [23.6, 38.5] (n = 252) | 100.0% [97.8, 100.0] (n = 168) | 27.4% [18.8, 38.2] (n = 164) | low |
| celestial_radiant_archon | Celestial | STRONG | 17 | 258 | 188 | 32.4% [24.2, 42.0] (n = 188) | 35.7% [28.7, 43.3] (n = 258) | 98.9% [94.2, 99.8] (n = 188) | 17.9% [11.5, 26.9] (n = 184) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 198 | 136 | 32.4% [22.9, 43.5] (n = 136) | 31.3% [23.9, 39.9] (n = 198) | 97.1% [89.9, 99.2] (n = 136) | 23.5% [15.2, 34.6] (n = 136) | low |
| mech_assimilator | Mech | STRONG | 18 | 264 | 192 | 31.8% [23.4, 41.5] (n = 192) | 35.6% [28.7, 43.2] (n = 264) | 87.5% [79.6, 92.6] (n = 192) | 18.2% [11.9, 27.0] (n = 192) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 268 | 183 | 31.7% [23.0, 41.9] (n = 183) | 42.5% [34.6, 50.9] (n = 268) | 97.8% [92.4, 99.4] (n = 183) | 16.4% [10.1, 25.5] (n = 183) | low |
| undead_wraith | Undead | MODERATE | 19 | 310 | 215 | 31.6% [24.1, 40.3] (n = 215) | 45.8% [38.6, 53.2] (n = 310) | 41.4% [32.3, 51.1] (n = 215) | 8.8% [4.9, 15.5] (n = 215) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 318 | 229 | 31.0% [23.8, 39.3] (n = 229) | 50.0% [43.0, 57.0] (n = 318) | 29.3% [21.8, 38.0] (n = 229) | 2.6% [0.9, 7.5] (n = 227) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 358 | 239 | 31.0% [24.0, 39.0] (n = 239) | 40.5% [33.9, 47.4] (n = 358) | 36.4% [28.2, 45.5] (n = 239) | 3.3% [1.3, 8.2] (n = 239) | low |
| mage_alchemist | Mage | STRONG | 18 | 260 | 181 | 30.9% [22.8, 40.4] (n = 181) | 34.6% [27.7, 42.3] (n = 260) | 97.8% [92.4, 99.4] (n = 181) | 9.9% [5.3, 17.8] (n = 181) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 342 | 251 | 30.7% [23.3, 39.2] (n = 251) | 43.9% [36.9, 51.1] (n = 342) | 8.4% [4.7, 14.5] (n = 251) | 1.2% [0.3, 4.5] (n = 251) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 246 | 178 | 30.3% [22.4, 39.7] (n = 178) | 31.7% [24.7, 39.6] (n = 246) | 97.8% [92.2, 99.4] (n = 178) | 18.0% [11.7, 26.6] (n = 178) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 210 | 140 | 30.0% [20.8, 41.2] (n = 140) | 24.8% [17.7, 33.4] (n = 210) | 100.0% [97.3, 100.0] (n = 140) | 12.9% [6.9, 22.6] (n = 140) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 264 | 173 | 28.9% [20.7, 38.7] (n = 173) | 29.5% [22.6, 37.6] (n = 264) | 100.0% [97.8, 100.0] (n = 173) | 24.3% [16.7, 34.0] (n = 173) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 304 | 202 | 28.7% [20.9, 38.0] (n = 202) | 38.5% [31.9, 45.5] (n = 304) | 50.5% [41.0, 60.0] (n = 202) | 5.0% [2.1, 11.1] (n = 202) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 242 | 172 | 28.5% [20.1, 38.7] (n = 172) | 33.9% [26.3, 42.4] (n = 242) | 98.8% [93.7, 99.8] (n = 172) | 15.7% [9.4, 25.1] (n = 172) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 260 | 185 | 28.1% [20.2, 37.7] (n = 185) | 35.4% [28.3, 43.2] (n = 260) | 69.2% [59.2, 77.7] (n = 185) | 11.9% [6.9, 19.8] (n = 185) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 220 | 154 | 27.9% [19.9, 37.6] (n = 154) | 30.0% [22.5, 38.7] (n = 220) | 100.0% [97.6, 100.0] (n = 154) | 5.8% [2.5, 12.9] (n = 154) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 228 | 147 | 26.5% [18.0, 37.3] (n = 147) | 35.1% [27.2, 43.9] (n = 228) | 100.0% [97.5, 100.0] (n = 147) | 12.2% [6.7, 21.4] (n = 147) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 248 | 178 | 26.4% [18.1, 36.8] (n = 178) | 28.6% [21.8, 36.6] (n = 248) | 100.0% [97.9, 100.0] (n = 178) | 10.7% [5.9, 18.6] (n = 178) | low |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 274 | 190 | 26.3% [18.7, 35.6] (n = 190) | 40.9% [34.0, 48.1] (n = 274) | 95.8% [89.7, 98.3] (n = 190) | 27.7% [19.6, 37.5] (n = 188) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 870 | 608 | 25.8% [21.4, 30.8] (n = 608) | 27.7% [24.0, 31.7] (n = 870) | 100.0% [99.4, 100.0] (n = 608) | 12.0% [8.8, 16.2] (n = 608) | low |
| mech_colossus_zero | Mech | EXCEPTIONAL | 15 | 228 | 151 | 25.2% [16.6, 36.2] (n = 151) | 28.9% [21.6, 37.7] (n = 228) | 97.4% [91.0, 99.3] (n = 151) | 17.9% [11.0, 27.6] (n = 151) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 288 | 193 | 24.9% [17.6, 33.9] (n = 193) | 31.6% [24.7, 39.4] (n = 288) | 45.1% [35.6, 54.9] (n = 193) | 7.8% [4.0, 14.7] (n = 193) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 256 | 177 | 24.9% [17.4, 34.2] (n = 177) | 30.1% [23.2, 38.0] (n = 256) | 100.0% [97.9, 100.0] (n = 177) | 17.8% [11.3, 27.0] (n = 174) | low |
| mage_chronomancer | Mage | STRONG | 17 | 240 | 158 | 24.7% [16.8, 34.8] (n = 158) | 27.5% [20.6, 35.7] (n = 240) | 98.7% [93.3, 99.8] (n = 158) | 8.2% [4.1, 15.8] (n = 158) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 252 | 168 | 24.4% [16.7, 34.2] (n = 168) | 34.9% [27.5, 43.1] (n = 252) | 92.9% [85.3, 96.7] (n = 168) | 14.9% [8.9, 23.8] (n = 168) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 840 | 619 | 24.1% [19.9, 28.8] (n = 619) | 30.5% [26.7, 34.6] (n = 840) | 96.0% [93.2, 97.6] (n = 619) | 5.9% [3.8, 9.0] (n = 609) | low |
| mech_siege_frame | Mech | STRONG | 17 | 748 | 495 | 23.8% [19.1, 29.4] (n = 495) | 28.3% [24.4, 32.7] (n = 748) | 65.7% [59.8, 71.1] (n = 495) | 8.3% [5.5, 12.3] (n = 495) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 224 | 149 | 23.5% [15.3, 34.2] (n = 149) | 30.4% [23.0, 38.9] (n = 224) | 98.7% [92.8, 99.8] (n = 149) | 14.1% [7.7, 24.4] (n = 149) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 246 | 171 | 23.4% [16.0, 32.9] (n = 171) | 26.4% [19.7, 34.5] (n = 246) | 100.0% [97.8, 100.0] (n = 171) | 19.9% [12.9, 29.4] (n = 171) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 250 | 174 | 23.0% [15.4, 32.8] (n = 174) | 23.2% [16.8, 31.1] (n = 250) | 98.9% [93.8, 99.8] (n = 174) | 20.7% [13.6, 30.3] (n = 174) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 210 | 154 | 18.2% [11.0, 28.5] (n = 154) | 22.4% [15.8, 30.8] (n = 210) | 98.7% [93.0, 99.8] (n = 154) | 10.1% [5.0, 19.4] (n = 148) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 228 | 154 | 17.5% [10.9, 26.9] (n = 154) | 24.6% [17.8, 32.8] (n = 228) | 100.0% [97.6, 100.0] (n = 154) | 8.8% [4.4, 16.8] (n = 148) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 238 | 175 | 17.1% [10.9, 26.0] (n = 175) | 25.2% [18.7, 33.1] (n = 238) | 36.0% [27.1, 45.9] (n = 175) | 8.7% [4.4, 16.4] (n = 173) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 256 | 172 | 10.5% [5.7, 18.5] (n = 172) | 26.6% [19.8, 34.6] (n = 256) | 100.0% [97.8, 100.0] (n = 172) | 3.5% [1.2, 9.7] (n = 172) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1778 | 57.9% [54.7, 61.0] (n = 1778) | 19.4% [16.9, 22.1] (n = 1774) |
| beast-feral-rage | Beast | 148 | 76.4% [66.1, 84.3] (n = 148) | 20.9% [13.6, 30.8] (n = 148) |
| beast-pack-call | Beast | 163 | 69.3% [58.9, 78.1] (n = 163) | 14.7% [8.7, 23.8] (n = 163) |
| beast-savage-bite | Beast | 105 | 58.1% [45.0, 70.1] (n = 105) | 15.2% [8.2, 26.6] (n = 105) |
| celestial-divine-blessing | Celestial | 144 | 72.9% [61.9, 81.7] (n = 144) | 18.1% [11.0, 28.2] (n = 144) |
| celestial-last-light | Celestial | 119 | 67.2% [55.2, 77.4] (n = 119) | 17.6% [10.3, 28.7] (n = 119) |
| celestial-purify | Celestial | 296 | 39.5% [32.3, 47.2] (n = 296) | 5.4% [2.8, 10.1] (n = 296) |
| demon-blood-pact | Demon | 144 | 68.1% [56.6, 77.7] (n = 144) | 25.7% [17.0, 36.8] (n = 144) |
| demon-damnation | Demon | 106 | 42.5% [29.8, 56.2] (n = 106) | 6.4% [2.2, 17.2] (n = 94) |
| demon-hex-of-ruin | Demon | 150 | 71.3% [60.8, 80.0] (n = 150) | 18.7% [11.6, 28.7] (n = 150) |
| dragon-dragonfire | Dragon | 304 | 45.1% [37.4, 53.0] (n = 304) | 12.5% [8.0, 18.9] (n = 304) |
| dragon-dragonscale | Dragon | 148 | 74.3% [63.1, 83.0] (n = 148) | 18.2% [11.2, 28.3] (n = 148) |
| dragon-tyrants-roar | Dragon | 176 | 68.2% [58.4, 76.6] (n = 176) | 18.2% [11.5, 27.5] (n = 176) |
| flame-blade | universal | 3240 | 71.2% [69.0, 73.2] (n = 3240) | 16.8% [15.1, 18.6] (n = 3240) |
| iron-fortress | universal | 2015 | 62.5% [59.5, 65.4] (n = 2015) | 20.0% [17.6, 22.5] (n = 2015) |
| knight-aegis | Knight | 128 | 55.5% [43.6, 66.7] (n = 128) | 7.1% [3.0, 15.9] (n = 127) |
| knight-hold-the-line | Knight | 121 | 66.9% [54.8, 77.2] (n = 121) | 20.2% [12.0, 32.0] (n = 119) |
| knight-rally-banner | Knight | 146 | 74.0% [63.0, 82.6] (n = 146) | 20.5% [13.1, 30.8] (n = 146) |
| lightning-dash | universal | 1462 | 65.5% [62.0, 68.8] (n = 1462) | 22.6% [19.8, 25.8] (n = 1462) |
| mage-arcane-surge | Mage | 151 | 67.5% [56.5, 76.9] (n = 151) | 25.8% [17.5, 36.3] (n = 151) |
| mage-counterspell | Mage | 107 | 56.1% [43.0, 68.4] (n = 107) | 11.4% [5.6, 22.0] (n = 105) |
| mage-transmutation | Mage | 109 | 53.2% [40.7, 65.3] (n = 109) | 17.4% [9.7, 29.4] (n = 109) |
| mech-adaptive-shift | Mech | 262 | 31.3% [24.1, 39.6] (n = 262) | 6.1% [3.2, 11.4] (n = 262) |
| mech-countermeasure | Mech | 147 | 53.7% [42.7, 64.4] (n = 147) | 29.3% [20.2, 40.3] (n = 147) |
| mech-overclock | Mech | 127 | 66.1% [53.3, 76.9] (n = 127) | 9.4% [4.4, 19.2] (n = 127) |
| mirror-curse | universal | 1441 | 45.9% [42.3, 49.5] (n = 1441) | 11.3% [9.2, 13.7] (n = 1439) |
| ninja-assassins-mark | Ninja | 124 | 68.5% [56.2, 78.7] (n = 124) | 15.3% [8.6, 25.7] (n = 124) |
| ninja-shadow-feint | Ninja | 124 | 72.6% [60.2, 82.2] (n = 124) | 29.8% [19.7, 42.5] (n = 124) |
| ninja-smoke-screen | Ninja | 121 | 60.3% [47.8, 71.7] (n = 121) | 12.4% [6.1, 23.6] (n = 121) |
| pirate-broadside | Pirate | 122 | 57.4% [44.8, 69.1] (n = 122) | 13.9% [7.5, 24.4] (n = 122) |
| pirate-plunder | Pirate | 94 | 76.6% [62.7, 86.4] (n = 94) | 23.4% [13.8, 36.9] (n = 94) |
| pirate-victory-rum | Pirate | 116 | 59.5% [47.3, 70.6] (n = 116) | 19.0% [11.1, 30.4] (n = 116) |
| samurai-focused-strike | Samurai | 122 | 61.5% [49.0, 72.6] (n = 122) | 4.1% [1.3, 11.8] (n = 122) |
| samurai-perfect-parry | Samurai | 150 | 57.3% [46.1, 67.9] (n = 150) | 8.0% [3.7, 16.5] (n = 150) |
| samurai-unwavering-blade | Samurai | 140 | 66.4% [54.9, 76.3] (n = 140) | 12.1% [6.6, 21.4] (n = 140) |
| spell-shield | universal | 1686 | 42.8% [39.6, 46.0] (n = 1686) | 2.8% [1.9, 4.2] (n = 1666) |
| spirit-mind-fog | Spirit | 285 | 47.7% [40.0, 55.5] (n = 285) | 31.9% [24.9, 39.9] (n = 285) |
| spirit-phantom-ward | Spirit | 92 | 56.5% [42.6, 69.5] (n = 92) | 2.2% [0.4, 11.3] (n = 90) |
| spirit-spirit-silence | Spirit | 130 | 64.6% [52.5, 75.1] (n = 130) | 9.4% [4.4, 19.0] (n = 128) |
| time-snare | universal | 1404 | 63.7% [60.2, 67.0] (n = 1404) | 19.6% [16.8, 22.8] (n = 1402) |
| undead-deathless | Undead | 130 | 57.7% [46.1, 68.5] (n = 130) | 9.2% [4.4, 18.2] (n = 130) |
| undead-grave-chill | Undead | 132 | 68.2% [56.2, 78.1] (n = 132) | 10.6% [5.2, 20.3] (n = 132) |
| undead-raise-the-fallen | Undead | 123 | 62.6% [50.3, 73.4] (n = 123) | 5.7% [2.2, 13.7] (n = 123) |
| weakening-curse | universal | 1374 | 59.0% [55.5, 62.5] (n = 1374) | 19.3% [16.5, 22.4] (n = 1374) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33444 |
| Duels per set | 3: 1735 (21.7%); 4: 3086 (38.6%); 5: 3179 (39.7%) |
| Seat 1 wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Seat 1 wins a duel | 50.0% [50.0, 50.1] (n = 33444) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 33444) |
| Tie-breaks | FINAL_SPEED: 1629 (4.9%); NONE: 31481 (94.1%); PRIORITY_MARKER: 334 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 6082 | 5338 | 54.3% [52.4, 56.2] (n = 5338) |
| Celestial | 29204 | 10610 | 9130 | 52.6% [51.2, 53.9] (n = 9130) |
| Demon | 16856 | 4936 | 4064 | 48.3% [46.2, 50.5] (n = 4064) |
| Dragon | 28740 | 8862 | 7420 | 49.2% [47.7, 50.7] (n = 7420) |
| Knight | 16120 | 5062 | 4218 | 53.2% [51.0, 55.4] (n = 4218) |
| Mage | 15364 | 4608 | 3788 | 44.2% [42.0, 46.4] (n = 3788) |
| Mech | 26900 | 8464 | 6744 | 44.2% [42.5, 45.9] (n = 6744) |
| Ninja | 16412 | 5846 | 4851 | 49.4% [47.4, 51.4] (n = 4851) |
| Pirate | 15360 | 5060 | 4232 | 47.5% [45.3, 49.7] (n = 4232) |
| Samurai | 16200 | 5784 | 4754 | 48.8% [46.9, 50.7] (n = 4754) |
| Spirit | 26996 | 9650 | 8128 | 54.0% [52.5, 55.5] (n = 8128) |
| Undead | 15388 | 5036 | 4221 | 50.2% [48.2, 52.3] (n = 4221) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 752 | 13.6% [10.5, 17.4] (n = 752) |
| 2+1+1+1 | 2452 | 23.6% [21.4, 26.0] (n = 2452) |
| 2+2+1 | 2192 | 38.6% [35.9, 41.3] (n = 2192) |
| 3+1+1 | 1354 | 43.1% [39.5, 46.8] (n = 1354) |
| 3+2 | 4758 | 57.1% [55.4, 58.8] (n = 4758) |
| 4+1 | 2526 | 57.0% [54.5, 59.5] (n = 2526) |
| 5 | 1966 | 88.0% [86.0, 89.8] (n = 1966) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9050 |
| partnership qualifies | 3352 |
| two factions with two fighters, not partners | 3598 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.4% [69.3, 73.5] (n = 3208) |
| pair-duo | 55.0% [52.9, 57.1] (n = 3276) |
| quad | 43.8% [41.6, 46.1] (n = 3220) |
| random | 30.0% [27.8, 32.2] (n = 3188) |
| ready | 49.5% [47.2, 51.8] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 66888 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18834 | 28.2% | 18625 | 92 | 117 | 46.9% [46.0, 47.8] (n = 18834) |
| tier II | 25935 | 38.8% | 25865 | 70 | 0 | 54.5% [53.8, 55.1] (n = 25935) |
| tier III | 8103 | 12.1% | 8079 | 24 | 0 | 68.0% [66.9, 69.2] (n = 8103) |
| partnership | 13471 | 20.1% | 13387 | 72 | 12 | 59.2% [58.2, 60.3] (n = 13471) |
| pair same-faction | 14175 | 21.2% | 14141 | 30 | 4 | 47.8% [46.8, 48.7] (n = 14175) |
| pair cross-faction | 10401 | 15.5% | 10329 | 42 | 30 | 52.3% [51.1, 53.5] (n = 10401) |
| chain 1-faction | 11230 | 16.8% | 11216 | 14 | 0 | 79.4% [78.4, 80.4] (n = 11230) |
| chain 2-faction | 424 | 0.6% | 422 | 2 | 0 | 54.2% [47.5, 60.8] (n = 424) |
| chain 3-faction | 28 | 0.0% | 28 | 0 | 0 | 57.1% [34.1, 77.4] (n = 28) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 24576 / 11682 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 452 (3.9%); pair same-faction: 11230 (96.1%) |
| Most selected synergies | celestial-host-ii (3985), spirit-veil-ii (2939), celestial-host-i (2856), spirit-veil-i (2790), dragon-roost-ii (2757), mech-assembly-ii (2502), beast-wild-pack-ii (2284), dragon-roost-i (2043) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 9598 (14.3%); 1: 21876 (32.7%); 2: 25517 (38.1%); 3: 9897 (14.8%) |
| Duel win rate with 0 synergies | 30.7% [29.4, 31.9] (n = 9598) |
| Duel win rate with 1 synergies | 41.5% [40.8, 42.2] (n = 21876) |
| Duel win rate with 2 synergies | 60.8% [60.2, 61.5] (n = 25517) |
| Duel win rate with 3 synergies | 59.6% [58.3, 60.8] (n = 9897) |
| Applied effects on a fighter | mean 3.32, sd 1.49 |
| Own sources with an applied effect | mean 2.47, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 29.1% [28.6, 29.5] (n = 57290) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 54; magic card: 64; own ability: 54; own magic: 64 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 539 (1.6%); no counter: 11820 (35.3%); one side's counter bonus applied: 21085 (63.0%) |
| The sole counter bonus wins the duel | 75.8% [75.0, 76.7] (n = 21085) |
| Counter cycle | normal: 33444 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.7% [41.6, 41.9] (n = 66888) |
| Side with magic wins | 68.2% [67.5, 69.0] (n = 27905) |
| Own magic decided the duel | 21.7% [21.1, 22.4] (n = 27841) |
| Suppressed committed magic | armor-shatter: 50; beast-pack-call: 2; celestial-last-light: 2; celestial-purify: 2; dragon-tyrants-roar: 8; flame-blade: 20; iron-fortress: 36; knight-rally-banner: 2; lightning-dash: 14; mage-arcane-surge: 4; mirror-curse: 35; ninja-assassins-mark: 2; pirate-victory-rum: 2; samurai-focused-strike: 2; samurai-unwavering-blade: 2; spell-shield: 14; spirit-mind-fog: 6; time-snare: 39; undead-deathless: 2; undead-grave-chill: 2; weakening-curse: 37 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2541 | 67.1% [64.5, 69.6] (n = 2541) |
| beast-feral-rage | 90 | 100.0% [95.9, 100.0] (n = 90) |
| beast-pack-call | 76 | 100.0% [95.2, 100.0] (n = 76) |
| beast-savage-bite | 70 | 97.1% [85.4, 99.5] (n = 70) |
| celestial-divine-blessing | 75 | 97.3% [86.8, 99.5] (n = 75) |
| celestial-last-light | 57 | 86.0% [68.9, 94.4] (n = 57) |
| celestial-purify | 86 | 97.7% [87.9, 99.6] (n = 86) |
| demon-blood-pact | 71 | 83.1% [68.6, 91.7] (n = 71) |
| demon-damnation | 53 | 94.3% [80.7, 98.5] (n = 53) |
| demon-hex-of-ruin | 83 | 95.2% [84.0, 98.7] (n = 83) |
| dragon-dragonfire | 117 | 91.5% [81.5, 96.3] (n = 117) |
| dragon-dragonscale | 90 | 93.3% [82.5, 97.7] (n = 90) |
| dragon-tyrants-roar | 101 | 91.1% [77.7, 96.8] (n = 101) |
| flame-blade | 5481 | 72.9% [71.3, 74.5] (n = 5481) |
| iron-fortress | 4667 | 68.3% [66.4, 70.2] (n = 4667) |
| knight-aegis | 72 | 91.7% [78.1, 97.1] (n = 72) |
| knight-hold-the-line | 32 | 100.0% [89.3, 100.0] (n = 32) |
| knight-rally-banner | 90 | 100.0% [95.9, 100.0] (n = 90) |
| lightning-dash | 2513 | 73.0% [70.6, 75.3] (n = 2513) |
| mage-arcane-surge | 74 | 91.9% [79.2, 97.1] (n = 74) |
| mage-counterspell | 76 | 86.8% [73.0, 94.2] (n = 76) |
| mage-transmutation | 67 | 80.6% [65.6, 90.1] (n = 67) |
| mech-adaptive-shift | 82 | 76.8% [61.2, 87.5] (n = 82) |
| mech-countermeasure | 83 | 75.9% [61.7, 86.0] (n = 83) |
| mech-overclock | 82 | 92.7% [80.5, 97.5] (n = 82) |
| mirror-curse | 2541 | 52.6% [49.9, 55.3] (n = 2541) |
| ninja-assassins-mark | 77 | 84.4% [67.6, 93.4] (n = 77) |
| ninja-shadow-feint | 78 | 69.2% [53.6, 81.4] (n = 78) |
| ninja-smoke-screen | 76 | 94.7% [85.0, 98.3] (n = 76) |
| pirate-broadside | 70 | 82.9% [68.4, 91.5] (n = 70) |
| pirate-plunder | 48 | 95.8% [79.7, 99.3] (n = 48) |
| pirate-victory-rum | 57 | 86.0% [69.6, 94.3] (n = 57) |
| samurai-focused-strike | 78 | 89.7% [76.4, 96.0] (n = 78) |
| samurai-perfect-parry | 86 | 95.3% [84.5, 98.7] (n = 86) |
| samurai-unwavering-blade | 74 | 94.6% [82.3, 98.5] (n = 74) |
| spell-shield | 2485 | 48.8% [46.1, 51.6] (n = 2485) |
| spirit-mind-fog | 85 | 95.3% [84.4, 98.7] (n = 85) |
| spirit-phantom-ward | 68 | 77.9% [61.7, 88.6] (n = 68) |
| spirit-spirit-silence | 85 | 92.9% [81.6, 97.5] (n = 85) |
| time-snare | 2467 | 67.1% [64.5, 69.6] (n = 2467) |
| undead-deathless | 84 | 90.5% [78.7, 96.1] (n = 84) |
| undead-grave-chill | 78 | 89.7% [76.3, 96.0] (n = 78) |
| undead-raise-the-fallen | 67 | 91.0% [76.6, 96.9] (n = 67) |
| weakening-curse | 2472 | 65.8% [63.1, 68.4] (n = 2472) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6381 (19.1%); chaotic-battlefield: 6989 (20.9%); heavy-fog: 6691 (20.0%); knights-kingdom: 6680 (20.0%); wind-festival: 6703 (20.0%) |
| Chosen by the previous loser | blood-moon: 4849; chaotic-battlefield: 5377; heavy-fog: 4999; knights-kingdom: 5144; wind-festival: 5075 |
| The chooser wins the duel | 45.1% [44.3, 45.9] (n = 25444) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.42, sd 5.07; max 72 |
| Loser's power | mean 31.83, sd 4.42 |
| Margin | mean 5.59, sd 4.51; max 41 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 47.9% [47.5, 48.2] (n = 47033) |
| strength MODERATE | 51.9% [50.9, 52.8] (n = 16313) |
| strength STRONG | 68.0% [65.4, 70.4] (n = 2569) |
| strength EXCEPTIONAL | 75.1% [71.1, 78.7] (n = 973) |
| stat total 15 | 75.9% [69.5, 81.2] (n = 410) |
| stat total 16 | 74.6% [69.3, 79.3] (n = 563) |
| stat total 17 | 60.9% [56.3, 65.2] (n = 859) |
| stat total 18 | 71.5% [68.3, 74.5] (n = 1710) |
| stat total 19 | 53.4% [52.1, 54.7] (n = 9858) |
| stat total 20 | 49.5% [47.8, 51.1] (n = 6455) |
| stat total 21 | 46.3% [45.9, 46.8] (n = 39106) |
| stat total 22 | 55.4% [54.0, 56.8] (n = 7927) |
| submitted stance ATTACK | 49.4% [48.8, 50.1] (n = 27499) |
| submitted stance DEFENSE | 53.5% [52.7, 54.4] (n = 20180) |
| submitted stance SPEED | 47.1% [46.2, 48.0] (n = 19209) |
| Own ability decisive (all fighters) | 10.3% [10.0, 10.6] (n = 66834) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 118 | 95 | 100.0% [96.1, 100.0] (n = 95) | 73.7% [60.3, 83.8] (n = 118) | 100.0% [96.1, 100.0] (n = 95) | 27.4% [17.3, 40.4] (n = 95) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 58 | 35 | 100.0% [90.1, 100.0] (n = 35) | 77.6% [60.1, 88.8] (n = 58) | 100.0% [90.1, 100.0] (n = 35) | 60.0% [38.0, 78.6] (n = 35) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 64 | 52 | 90.4% [74.6, 96.8] (n = 52) | 78.1% [61.2, 89.0] (n = 64) | 96.2% [81.1, 99.3] (n = 52) | 44.2% [27.4, 62.5] (n = 52) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 54 | 34 | 88.2% [65.7, 96.7] (n = 34) | 77.8% [59.2, 89.4] (n = 54) | 100.0% [89.8, 100.0] (n = 34) | 58.8% [36.0, 78.4] (n = 34) |  |
| demon_soul_taker | Demon | STRONG | 18 | 132 | 84 | 88.1% [76.1, 94.5] (n = 84) | 58.3% [45.4, 70.2] (n = 132) | 98.8% [93.7, 99.8] (n = 84) | 27.4% [16.5, 41.8] (n = 84) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 74 | 45 | 86.7% [69.4, 94.9] (n = 45) | 75.7% [61.0, 86.1] (n = 74) | 100.0% [92.1, 100.0] (n = 45) | 26.7% [13.1, 46.7] (n = 45) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 30 | 86.7% [62.1, 96.3] (n = 30) | 61.1% [42.8, 76.7] (n = 54) | 100.0% [88.6, 100.0] (n = 30) | 60.0% [35.7, 80.2] (n = 30) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 90 | 56 | 85.7% [68.5, 94.3] (n = 56) | 77.8% [64.3, 87.2] (n = 90) | 96.4% [82.3, 99.4] (n = 56) | 67.9% [49.3, 82.1] (n = 56) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 26 | 84.6% [57.8, 95.7] (n = 26) | 78.3% [58.1, 90.3] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 69.2% [42.4, 87.3] (n = 26) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 130 | 90 | 84.4% [71.8, 92.1] (n = 90) | 69.2% [57.0, 79.3] (n = 130) | 80.0% [66.7, 88.9] (n = 90) | 28.9% [18.0, 43.0] (n = 90) |  |
| mage_storm_caller | Mage | STRONG | 18 | 108 | 83 | 83.1% [67.5, 92.1] (n = 83) | 70.4% [57.8, 80.5] (n = 108) | 100.0% [95.6, 100.0] (n = 83) | 36.1% [23.2, 51.4] (n = 83) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 70 | 45 | 82.2% [62.2, 92.9] (n = 45) | 77.1% [61.0, 87.9] (n = 70) | 100.0% [92.1, 100.0] (n = 45) | 41.9% [23.9, 62.3] (n = 43) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 280 | 217 | 80.2% [71.6, 86.6] (n = 217) | 63.2% [55.1, 70.6] (n = 280) | 100.0% [98.3, 100.0] (n = 217) | 19.8% [13.5, 28.1] (n = 217) | high |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 76 | 50 | 80.0% [60.9, 91.1] (n = 50) | 73.7% [59.0, 84.5] (n = 76) | 100.0% [92.9, 100.0] (n = 50) | 41.3% [24.2, 60.8] (n = 46) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 46 | 25 | 80.0% [54.2, 93.1] (n = 25) | 87.0% [67.7, 95.5] (n = 46) | 100.0% [86.7, 100.0] (n = 25) | 60.0% [35.1, 80.6] (n = 25) |  |
| mage_chronomancer | Mage | STRONG | 17 | 70 | 54 | 79.6% [61.9, 90.4] (n = 54) | 47.1% [33.2, 61.6] (n = 70) | 100.0% [93.4, 100.0] (n = 54) | 37.0% [21.7, 55.5] (n = 54) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 96 | 63 | 79.4% [64.3, 89.1] (n = 63) | 62.5% [48.2, 74.9] (n = 96) | 96.8% [84.6, 99.4] (n = 63) | 28.6% [15.5, 46.6] (n = 63) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 15 | 52 | 29 | 79.3% [53.7, 92.7] (n = 29) | 65.4% [47.0, 80.1] (n = 52) | 100.0% [88.3, 100.0] (n = 29) | 62.1% [37.5, 81.7] (n = 29) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 48 | 79.2% [59.5, 90.8] (n = 48) | 66.7% [48.8, 80.8] (n = 60) | 100.0% [92.6, 100.0] (n = 48) | 33.3% [18.0, 53.3] (n = 48) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 102 | 71 | 78.9% [64.0, 88.7] (n = 71) | 76.5% [64.0, 85.6] (n = 102) | 100.0% [94.9, 100.0] (n = 71) | 19.7% [9.8, 35.6] (n = 71) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 112 | 73 | 78.1% [62.7, 88.3] (n = 73) | 63.4% [51.2, 74.1] (n = 112) | 100.0% [95.0, 100.0] (n = 73) | 19.2% [9.7, 34.3] (n = 73) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 62 | 44 | 77.3% [58.0, 89.3] (n = 44) | 67.7% [50.3, 81.3] (n = 62) | 100.0% [92.0, 100.0] (n = 44) | 45.5% [27.6, 64.5] (n = 44) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 100 | 70 | 77.1% [62.0, 87.5] (n = 70) | 74.0% [59.2, 84.8] (n = 100) | 57.1% [41.0, 71.9] (n = 70) | 17.1% [8.2, 32.3] (n = 70) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 130 | 82 | 75.6% [60.2, 86.4] (n = 82) | 63.1% [50.2, 74.4] (n = 130) | 100.0% [95.5, 100.0] (n = 82) | 24.4% [14.5, 38.1] (n = 82) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 62 | 45 | 75.6% [55.7, 88.4] (n = 45) | 67.7% [50.5, 81.2] (n = 62) | 86.7% [67.3, 95.4] (n = 45) | 46.5% [28.1, 65.9] (n = 43) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 78 | 44 | 75.0% [54.6, 88.2] (n = 44) | 79.5% [64.5, 89.2] (n = 78) | 100.0% [92.0, 100.0] (n = 44) | 29.5% [14.9, 50.1] (n = 44) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 58 | 40 | 75.0% [53.2, 88.8] (n = 40) | 53.4% [36.3, 69.9] (n = 58) | 100.0% [91.2, 100.0] (n = 40) | 45.0% [26.1, 65.5] (n = 40) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 72 | 54 | 74.1% [56.8, 86.1] (n = 54) | 68.1% [51.5, 81.1] (n = 72) | 92.6% [76.5, 98.0] (n = 54) | 37.0% [21.7, 55.5] (n = 54) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 138 | 82 | 73.2% [57.0, 84.9] (n = 82) | 60.9% [48.2, 72.2] (n = 138) | 78.0% [61.9, 88.6] (n = 82) | 8.5% [3.3, 20.4] (n = 82) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 254 | 188 | 69.7% [60.4, 77.6] (n = 188) | 47.2% [38.5, 56.2] (n = 254) | 97.9% [92.6, 99.4] (n = 188) | 41.0% [31.3, 51.3] (n = 188) | high |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 26 | 69.2% [42.4, 87.3] (n = 26) | 71.7% [51.9, 85.7] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 46.2% [23.2, 70.9] (n = 26) |  |
| celestial_radiant_archon | Celestial | STRONG | 17 | 96 | 55 | 69.1% [51.0, 82.8] (n = 55) | 61.5% [49.1, 72.5] (n = 96) | 100.0% [93.5, 100.0] (n = 55) | 43.6% [26.9, 61.9] (n = 55) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 106 | 77 | 68.8% [54.6, 80.2] (n = 77) | 64.2% [51.1, 75.4] (n = 106) | 100.0% [95.2, 100.0] (n = 77) | 15.6% [7.4, 29.9] (n = 77) |  |
| mage_alchemist | Mage | STRONG | 18 | 100 | 69 | 68.1% [52.5, 80.5] (n = 69) | 50.0% [35.9, 64.1] (n = 100) | 100.0% [94.7, 100.0] (n = 69) | 11.6% [4.6, 26.4] (n = 69) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 70 | 49 | 67.3% [46.1, 83.3] (n = 49) | 57.1% [40.6, 72.3] (n = 70) | 100.0% [92.7, 100.0] (n = 49) | 12.2% [4.2, 30.6] (n = 49) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 140 | 67 | 67.2% [50.0, 80.7] (n = 67) | 55.7% [43.1, 67.6] (n = 140) | 89.6% [75.4, 96.0] (n = 67) | 23.9% [12.9, 39.9] (n = 67) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 228 | 153 | 66.7% [56.0, 75.9] (n = 153) | 58.3% [49.1, 67.1] (n = 228) | 100.0% [97.6, 100.0] (n = 153) | 20.9% [13.8, 30.4] (n = 153) | high |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 68 | 42 | 66.7% [45.4, 82.8] (n = 42) | 61.8% [45.0, 76.1] (n = 68) | 100.0% [91.6, 100.0] (n = 42) | 47.6% [28.3, 67.6] (n = 42) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 236 | 166 | 66.3% [54.9, 76.0] (n = 166) | 60.6% [51.1, 69.3] (n = 236) | 51.2% [40.4, 61.9] (n = 166) | 13.9% [8.2, 22.5] (n = 166) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 214 | 132 | 65.2% [53.2, 75.5] (n = 132) | 60.7% [50.4, 70.2] (n = 214) | 47.0% [35.4, 58.9] (n = 132) | 15.4% [8.3, 26.8] (n = 130) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 532 | 351 | 65.0% [57.6, 71.7] (n = 351) | 61.8% [55.9, 67.4] (n = 532) | 98.3% [95.1, 99.4] (n = 351) | 16.9% [12.1, 23.2] (n = 343) | high |
| mech_power_converter | Mech | MODERATE | 19 | 198 | 113 | 64.6% [52.2, 75.3] (n = 113) | 49.5% [39.3, 59.7] (n = 198) | 100.0% [96.7, 100.0] (n = 113) | 23.9% [15.0, 35.8] (n = 113) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 72 | 48 | 64.6% [45.1, 80.2] (n = 48) | 70.8% [54.7, 83.0] (n = 72) | 95.8% [79.8, 99.3] (n = 48) | 39.6% [23.1, 58.8] (n = 48) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 252 | 146 | 64.4% [52.3, 74.9] (n = 146) | 54.8% [45.4, 63.8] (n = 252) | 100.0% [97.4, 100.0] (n = 146) | 14.6% [7.8, 25.7] (n = 144) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 508 | 392 | 64.0% [57.8, 69.8] (n = 392) | 56.1% [49.9, 62.1] (n = 508) | 99.0% [96.4, 99.7] (n = 392) | 17.0% [12.6, 22.6] (n = 388) | high |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 642 | 518 | 63.7% [57.6, 69.4] (n = 518) | 62.3% [57.1, 67.2] (n = 642) | 100.0% [99.3, 100.0] (n = 518) | 11.6% [8.3, 15.9] (n = 518) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 482 | 325 | 63.4% [55.9, 70.3] (n = 325) | 50.8% [44.3, 57.3] (n = 482) | 56.6% [49.2, 63.8] (n = 325) | 17.5% [12.6, 23.9] (n = 325) | high |
| beast_sabertooth | Beast | MODERATE | 19 | 282 | 199 | 63.3% [53.2, 72.4] (n = 199) | 61.0% [52.0, 69.3] (n = 282) | 67.8% [57.6, 76.6] (n = 199) | 16.1% [9.7, 25.4] (n = 199) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 586 | 550 | 63.3% [57.4, 68.8] (n = 550) | 47.3% [41.3, 53.3] (n = 586) | 96.4% [93.1, 98.1] (n = 550) | 23.3% [19.1, 28.1] (n = 550) | high |
| celestial_halo_guard | Celestial | WEAK | 22 | 2754 | 2670 | 63.0% [60.3, 65.5] (n = 2670) | 49.0% [46.5, 51.5] (n = 2754) | 18.1% [16.0, 20.5] (n = 2670) | 4.4% [3.5, 5.6] (n = 2670) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 232 | 170 | 62.9% [52.3, 72.5] (n = 170) | 58.2% [48.9, 67.0] (n = 232) | 67.1% [56.4, 76.2] (n = 170) | 14.7% [8.5, 24.4] (n = 170) |  |
| undead_ghoul | Undead | MODERATE | 19 | 252 | 186 | 62.9% [52.9, 71.9] (n = 186) | 56.0% [47.2, 64.3] (n = 252) | 100.0% [98.0, 100.0] (n = 186) | 24.2% [16.5, 34.0] (n = 186) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 950 | 689 | 62.4% [57.3, 67.3] (n = 689) | 54.5% [50.1, 58.9] (n = 950) | 53.1% [47.9, 58.3] (n = 689) | 19.2% [15.3, 23.7] (n = 689) | high |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 258 | 177 | 62.1% [52.0, 71.3] (n = 177) | 68.2% [59.9, 75.5] (n = 258) | 95.5% [88.9, 98.2] (n = 177) | 9.8% [5.3, 17.6] (n = 173) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 48 | 29 | 62.1% [38.1, 81.3] (n = 29) | 83.3% [64.1, 93.3] (n = 48) | 100.0% [88.3, 100.0] (n = 29) | 27.6% [12.0, 51.6] (n = 29) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 230 | 209 | 61.7% [52.3, 70.3] (n = 209) | 60.0% [50.1, 69.1] (n = 230) | 100.0% [98.2, 100.0] (n = 209) | 10.5% [5.9, 18.1] (n = 209) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 126 | 94 | 61.7% [46.9, 74.6] (n = 94) | 52.4% [40.0, 64.4] (n = 126) | 97.9% [88.9, 99.6] (n = 94) | 19.1% [10.6, 32.1] (n = 94) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 572 | 420 | 61.4% [54.7, 67.7] (n = 420) | 53.3% [47.4, 59.2] (n = 572) | 92.1% [87.5, 95.1] (n = 420) | 12.6% [8.7, 17.9] (n = 420) |  |
| beast_cave_bear | Beast | WEAK | 21 | 702 | 684 | 61.4% [56.1, 66.5] (n = 684) | 52.7% [47.5, 57.9] (n = 702) | 99.7% [98.4, 99.9] (n = 684) | 17.4% [13.6, 22.0] (n = 684) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 704 | 685 | 61.3% [55.9, 66.5] (n = 685) | 49.3% [44.1, 54.5] (n = 704) | 37.8% [32.2, 43.8] (n = 685) | 8.2% [5.6, 11.7] (n = 685) | high |
| spirit_moon_hare | Spirit | MODERATE | 20 | 414 | 363 | 61.2% [53.5, 68.3] (n = 363) | 55.6% [48.1, 62.8] (n = 414) | 99.4% [96.9, 99.9] (n = 363) | 28.1% [22.0, 35.2] (n = 363) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 80 | 46 | 60.9% [39.6, 78.7] (n = 46) | 53.8% [37.7, 69.1] (n = 80) | 100.0% [92.3, 100.0] (n = 46) | 30.4% [15.4, 51.3] (n = 46) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 1862 | 1637 | 60.4% [57.1, 63.6] (n = 1637) | 52.0% [48.9, 55.2] (n = 1862) | 40.4% [36.9, 44.1] (n = 1637) | 23.4% [20.5, 26.5] (n = 1631) | high |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 44 | 59.1% [38.7, 76.7] (n = 44) | 56.3% [39.3, 71.8] (n = 64) | 100.0% [92.0, 100.0] (n = 44) | 13.6% [4.7, 33.3] (n = 44) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 39 | 59.0% [37.2, 77.7] (n = 39) | 56.0% [36.5, 73.8] (n = 50) | 100.0% [91.0, 100.0] (n = 39) | 7.7% [2.0, 25.2] (n = 39) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 610 | 441 | 59.0% [52.4, 65.2] (n = 441) | 53.4% [47.6, 59.1] (n = 610) | 52.6% [45.8, 59.3] (n = 441) | 10.9% [7.4, 15.7] (n = 441) |  |
| undead_banshee | Undead | STRONG | 18 | 136 | 79 | 58.2% [42.4, 72.6] (n = 79) | 55.9% [43.8, 67.3] (n = 136) | 94.9% [83.2, 98.6] (n = 79) | 29.1% [18.0, 43.4] (n = 79) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 554 | 421 | 57.7% [50.8, 64.4] (n = 421) | 54.9% [48.8, 60.8] (n = 554) | 66.7% [60.3, 72.6] (n = 421) | 6.7% [4.1, 10.7] (n = 421) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 138 | 96 | 57.3% [43.2, 70.3] (n = 96) | 60.1% [47.8, 71.3] (n = 138) | 18.8% [10.1, 32.2] (n = 96) | 2.1% [0.4, 10.9] (n = 96) |  |
| beast_wild_boar | Beast | WEAK | 21 | 694 | 674 | 56.7% [51.2, 62.0] (n = 674) | 53.5% [48.1, 58.8] (n = 694) | 19.7% [15.2, 25.2] (n = 674) | 6.1% [3.9, 9.4] (n = 674) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 620 | 591 | 56.3% [50.4, 62.1] (n = 591) | 50.6% [45.1, 56.2] (n = 620) | 63.5% [57.4, 69.1] (n = 591) | 13.2% [9.8, 17.6] (n = 591) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 232 | 142 | 56.3% [44.3, 67.7] (n = 142) | 50.4% [41.5, 59.3] (n = 232) | 100.0% [97.4, 100.0] (n = 142) | 12.0% [6.5, 21.1] (n = 142) |  |
| mech_siege_frame | Mech | STRONG | 17 | 226 | 164 | 56.1% [45.3, 66.3] (n = 164) | 50.0% [40.9, 59.1] (n = 226) | 69.5% [58.9, 78.4] (n = 164) | 17.7% [11.0, 27.2] (n = 164) |  |
| spirit_grand_illusionist | Spirit | STRONG | 17 | 112 | 68 | 55.9% [39.5, 71.0] (n = 68) | 71.4% [58.1, 81.8] (n = 112) | 100.0% [94.7, 100.0] (n = 68) | 60.6% [43.9, 75.2] (n = 66) |  |
| undead_grave_warden | Undead | STRONG | 18 | 98 | 68 | 55.9% [39.3, 71.2] (n = 68) | 58.2% [43.1, 71.8] (n = 98) | 94.1% [81.3, 98.3] (n = 68) | 11.8% [3.9, 30.6] (n = 68) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 258 | 181 | 55.8% [46.0, 65.2] (n = 181) | 57.4% [49.4, 65.0] (n = 258) | 40.3% [31.2, 50.2] (n = 181) | 7.7% [3.8, 15.0] (n = 181) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 868 | 830 | 55.2% [50.4, 59.9] (n = 830) | 51.6% [46.9, 56.3] (n = 868) | 22.2% [18.1, 26.8] (n = 830) | 3.5% [2.2, 5.6] (n = 830) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 710 | 635 | 55.1% [49.1, 61.0] (n = 635) | 51.3% [45.8, 56.7] (n = 710) | 27.9% [23.0, 33.3] (n = 635) | 6.3% [3.9, 10.0] (n = 635) |  |
| mech_assimilator | Mech | STRONG | 18 | 98 | 60 | 55.0% [38.4, 70.5] (n = 60) | 51.0% [37.2, 64.7] (n = 98) | 86.7% [70.8, 94.6] (n = 60) | 25.0% [13.9, 40.7] (n = 60) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 1836 | 1763 | 54.8% [51.3, 58.2] (n = 1763) | 50.4% [47.2, 53.7] (n = 1836) | 1.5% [0.8, 2.6] (n = 1763) | 0.3% [0.1, 1.0] (n = 1763) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 694 | 621 | 54.8% [49.1, 60.3] (n = 621) | 52.7% [47.1, 58.3] (n = 694) | 99.4% [97.7, 99.8] (n = 621) | 12.6% [9.3, 16.7] (n = 621) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 64 | 44 | 54.5% [34.7, 73.1] (n = 44) | 59.4% [41.7, 74.9] (n = 64) | 100.0% [92.0, 100.0] (n = 44) | 9.1% [2.5, 27.8] (n = 44) |  |
| undead_revenant | Undead | MODERATE | 19 | 248 | 157 | 54.1% [43.4, 64.5] (n = 157) | 51.2% [41.8, 60.5] (n = 248) | 33.8% [22.8, 46.8] (n = 157) | 15.9% [9.4, 25.7] (n = 157) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 276 | 191 | 53.9% [44.1, 63.5] (n = 191) | 52.9% [44.9, 60.7] (n = 276) | 88.0% [80.1, 93.0] (n = 191) | 15.2% [9.6, 23.1] (n = 191) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 276 | 191 | 53.9% [44.0, 63.5] (n = 191) | 54.3% [46.1, 62.4] (n = 276) | 91.6% [84.4, 95.7] (n = 191) | 18.8% [12.2, 28.0] (n = 191) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 684 | 645 | 53.6% [48.1, 59.1] (n = 645) | 48.2% [42.8, 53.7] (n = 684) | 99.4% [96.6, 99.9] (n = 645) | 15.3% [11.7, 19.9] (n = 645) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 646 | 595 | 53.6% [47.5, 59.6] (n = 595) | 48.6% [42.8, 54.4] (n = 646) | 93.9% [90.7, 96.1] (n = 595) | 13.4% [10.1, 17.7] (n = 595) |  |
| mage_star_sage | Mage | MODERATE | 20 | 394 | 306 | 53.3% [45.3, 61.0] (n = 306) | 51.8% [44.2, 59.3] (n = 394) | 59.2% [51.6, 66.3] (n = 306) | 19.0% [13.6, 25.7] (n = 306) |  |
| mech_steam_golem | Mech | WEAK | 21 | 662 | 650 | 53.1% [47.8, 58.3] (n = 650) | 50.9% [45.4, 56.4] (n = 662) | 8.3% [5.7, 11.9] (n = 650) | 0.6% [0.2, 2.2] (n = 650) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 956 | 922 | 52.5% [47.9, 57.0] (n = 922) | 44.8% [40.4, 49.2] (n = 956) | 30.4% [25.8, 35.3] (n = 922) | 3.6% [2.2, 5.8] (n = 922) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 174 | 162 | 52.5% [41.9, 62.8] (n = 162) | 63.8% [52.7, 73.6] (n = 174) | 58.0% [46.3, 68.9] (n = 162) | 13.0% [7.4, 21.7] (n = 162) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 54 | 42 | 52.4% [32.4, 71.7] (n = 42) | 51.9% [33.9, 69.3] (n = 54) | 100.0% [91.6, 100.0] (n = 42) | 14.3% [5.0, 34.6] (n = 42) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 242 | 134 | 52.2% [41.5, 62.7] (n = 134) | 46.3% [37.2, 55.6] (n = 242) | 61.2% [48.0, 73.0] (n = 134) | 7.5% [3.2, 16.3] (n = 134) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1048 | 1019 | 52.1% [47.6, 56.6] (n = 1019) | 48.4% [44.0, 52.8] (n = 1048) | 0.0% [0.0, 0.4] (n = 1019) | 0.0% [0.0, 0.4] (n = 1019) |  |
| celestial_choir_herald | Celestial | WEAK | 21 | 672 | 552 | 52.0% [46.0, 57.9] (n = 552) | 47.3% [42.0, 52.7] (n = 672) | 84.2% [78.8, 88.5] (n = 552) | 19.0% [14.9, 24.0] (n = 552) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 236 | 190 | 51.6% [42.6, 60.5] (n = 190) | 60.2% [51.3, 68.4] (n = 236) | 100.0% [98.0, 100.0] (n = 190) | 13.2% [7.8, 21.3] (n = 190) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 880 | 844 | 51.5% [46.6, 56.4] (n = 844) | 50.9% [46.1, 55.7] (n = 880) | 0.0% [0.0, 0.5] (n = 844) | 0.0% [0.0, 0.5] (n = 844) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 230 | 132 | 51.5% [39.9, 63.0] (n = 132) | 41.7% [32.7, 51.4] (n = 230) | 40.9% [29.4, 53.5] (n = 132) | 14.4% [8.2, 24.0] (n = 132) |  |
| mech_sentry_turret | Mech | MODERATE | 19 | 512 | 363 | 51.2% [44.0, 58.4] (n = 363) | 42.6% [36.8, 48.5] (n = 512) | 28.1% [22.4, 34.6] (n = 363) | 12.1% [8.2, 17.6] (n = 363) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 240 | 178 | 51.1% [40.6, 61.5] (n = 178) | 48.3% [40.0, 56.8] (n = 240) | 66.9% [55.4, 76.6] (n = 178) | 7.3% [3.6, 14.4] (n = 178) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1798 | 1676 | 51.0% [47.6, 54.4] (n = 1676) | 48.1% [44.9, 51.2] (n = 1798) | 32.7% [29.3, 36.3] (n = 1676) | 7.0% [5.5, 8.9] (n = 1676) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 656 | 594 | 51.0% [45.0, 57.0] (n = 594) | 57.3% [51.6, 62.8] (n = 656) | 13.1% [9.5, 17.8] (n = 594) | 3.4% [1.8, 6.3] (n = 594) |  |
| undead_grave_digger | Undead | WEAK | 21 | 616 | 570 | 50.9% [44.5, 57.2] (n = 570) | 51.3% [45.7, 56.9] (n = 616) | 39.3% [33.4, 45.5] (n = 570) | 11.9% [8.9, 15.9] (n = 570) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 334 | 266 | 50.8% [42.4, 59.1] (n = 266) | 45.5% [38.5, 52.8] (n = 334) | 48.9% [38.8, 59.0] (n = 266) | 11.3% [6.7, 18.5] (n = 266) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 396 | 294 | 50.7% [43.1, 58.2] (n = 294) | 55.3% [48.2, 62.2] (n = 396) | 65.0% [56.6, 72.5] (n = 294) | 21.1% [14.9, 29.0] (n = 294) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 222 | 129 | 50.4% [39.5, 61.2] (n = 129) | 51.4% [42.2, 60.4] (n = 222) | 34.9% [23.9, 47.8] (n = 129) | 7.8% [3.4, 16.6] (n = 129) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 836 | 798 | 49.9% [45.1, 54.7] (n = 798) | 41.7% [37.0, 46.6] (n = 836) | 2.5% [1.4, 4.5] (n = 798) | 0.3% [0.0, 1.4] (n = 798) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 278 | 193 | 49.7% [40.3, 59.2] (n = 193) | 47.1% [39.4, 55.0] (n = 278) | 47.2% [37.8, 56.7] (n = 193) | 8.3% [4.3, 15.5] (n = 193) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 266 | 181 | 49.7% [39.6, 59.9] (n = 181) | 50.8% [41.8, 59.6] (n = 266) | 2.2% [0.6, 7.7] (n = 181) | 0.0% [0.0, 2.1] (n = 181) |  |
| undead_wraith | Undead | MODERATE | 19 | 274 | 177 | 49.7% [39.7, 59.7] (n = 177) | 46.0% [37.3, 54.9] (n = 274) | 50.8% [41.1, 60.6] (n = 177) | 10.7% [5.7, 19.4] (n = 177) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 236 | 163 | 49.7% [39.4, 60.0] (n = 163) | 53.4% [43.8, 62.7] (n = 236) | 93.9% [86.8, 97.3] (n = 163) | 10.4% [5.4, 19.1] (n = 163) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 246 | 153 | 49.7% [38.7, 60.6] (n = 153) | 45.5% [36.5, 54.9] (n = 246) | 85.0% [75.8, 91.1] (n = 153) | 17.6% [11.4, 26.3] (n = 153) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 632 | 601 | 49.6% [43.3, 55.8] (n = 601) | 46.0% [40.7, 51.5] (n = 632) | 36.3% [30.4, 42.6] (n = 601) | 5.2% [3.2, 8.3] (n = 601) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 430 | 295 | 49.5% [41.4, 57.6] (n = 295) | 49.8% [42.9, 56.7] (n = 430) | 29.5% [22.8, 37.2] (n = 295) | 7.5% [4.3, 12.6] (n = 295) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 250 | 159 | 49.1% [38.0, 60.2] (n = 159) | 42.4% [34.5, 50.7] (n = 250) | 92.5% [84.9, 96.4] (n = 159) | 31.1% [22.1, 41.8] (n = 151) |  |
| demon_night_terror | Demon | MODERATE | 19 | 254 | 155 | 49.0% [38.3, 59.9] (n = 155) | 46.5% [37.5, 55.6] (n = 254) | 36.8% [27.2, 47.5] (n = 155) | 13.5% [7.7, 22.7] (n = 155) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 136 | 95 | 48.4% [35.0, 62.0] (n = 95) | 38.2% [27.7, 50.0] (n = 136) | 33.7% [21.9, 48.0] (n = 95) | 2.1% [0.4, 11.0] (n = 95) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 234 | 149 | 48.3% [37.3, 59.6] (n = 149) | 47.9% [39.2, 56.6] (n = 234) | 30.9% [21.5, 42.1] (n = 149) | 10.7% [5.6, 19.7] (n = 149) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 206 | 118 | 48.3% [36.5, 60.3] (n = 118) | 44.2% [35.1, 53.6] (n = 206) | 55.1% [43.1, 66.5] (n = 118) | 12.7% [6.5, 23.5] (n = 118) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1936 | 1748 | 48.0% [44.8, 51.2] (n = 1748) | 49.6% [46.7, 52.6] (n = 1936) | 28.7% [25.7, 31.9] (n = 1748) | 8.4% [6.8, 10.3] (n = 1748) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 276 | 169 | 47.9% [37.3, 58.7] (n = 169) | 52.5% [44.2, 60.8] (n = 276) | 56.2% [45.0, 66.8] (n = 169) | 14.8% [9.0, 23.3] (n = 169) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 256 | 215 | 47.9% [39.4, 56.6] (n = 215) | 53.5% [45.7, 61.1] (n = 256) | 26.5% [18.6, 36.4] (n = 215) | 8.8% [4.9, 15.4] (n = 215) |  |
| knight_iron_charger | Knight | WEAK | 21 | 632 | 581 | 47.8% [41.9, 53.8] (n = 581) | 55.1% [49.8, 60.2] (n = 632) | 5.5% [3.4, 8.9] (n = 581) | 1.4% [0.5, 3.5] (n = 581) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 866 | 844 | 47.7% [43.0, 52.5] (n = 844) | 44.8% [40.1, 49.6] (n = 866) | 26.3% [21.9, 31.3] (n = 844) | 2.7% [1.5, 4.9] (n = 844) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 614 | 574 | 47.6% [41.6, 53.6] (n = 574) | 46.1% [40.3, 52.0] (n = 614) | 24.0% [19.3, 29.5] (n = 574) | 3.9% [2.2, 6.7] (n = 570) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 222 | 164 | 47.6% [36.9, 58.5] (n = 164) | 49.5% [40.3, 58.9] (n = 222) | 98.8% [93.4, 99.8] (n = 164) | 18.3% [11.6, 27.7] (n = 164) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 238 | 138 | 47.1% [36.9, 57.5] (n = 138) | 43.3% [34.9, 52.0] (n = 238) | 33.3% [23.9, 44.4] (n = 138) | 5.9% [2.3, 14.3] (n = 136) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 132 | 66 | 47.0% [31.3, 63.3] (n = 66) | 53.8% [42.6, 64.6] (n = 132) | 48.5% [32.8, 64.5] (n = 66) | 6.1% [1.7, 19.6] (n = 66) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 242 | 162 | 46.9% [36.7, 57.4] (n = 162) | 52.1% [43.1, 60.9] (n = 242) | 98.1% [93.1, 99.5] (n = 162) | 8.6% [4.4, 16.4] (n = 162) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 712 | 643 | 46.8% [41.2, 52.5] (n = 643) | 50.8% [45.4, 56.2] (n = 712) | 47.4% [42.0, 52.9] (n = 643) | 9.8% [6.9, 13.8] (n = 643) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 414 | 332 | 46.4% [38.5, 54.5] (n = 332) | 52.4% [45.2, 59.5] (n = 414) | 57.2% [48.9, 65.2] (n = 332) | 8.7% [5.4, 13.8] (n = 332) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 646 | 563 | 45.8% [39.9, 51.9] (n = 563) | 48.6% [42.9, 54.3] (n = 646) | 99.6% [98.0, 99.9] (n = 563) | 15.6% [11.9, 20.3] (n = 563) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 256 | 195 | 45.6% [36.1, 55.5] (n = 195) | 57.4% [48.4, 66.0] (n = 256) | 100.0% [98.1, 100.0] (n = 195) | 16.9% [10.8, 25.6] (n = 195) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 376 | 272 | 45.6% [37.1, 54.4] (n = 272) | 44.9% [37.7, 52.4] (n = 376) | 68.4% [59.6, 76.1] (n = 272) | 9.6% [5.8, 15.3] (n = 272) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 1772 | 1527 | 45.6% [42.2, 49.0] (n = 1527) | 48.1% [44.9, 51.4] (n = 1772) | 81.9% [79.0, 84.5] (n = 1527) | 17.9% [15.4, 20.8] (n = 1527) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 1828 | 1572 | 45.5% [42.1, 48.9] (n = 1572) | 50.7% [47.5, 53.8] (n = 1828) | 0.0% [0.0, 0.2] (n = 1572) | 9.2% [7.4, 11.4] (n = 1572) |  |
| undead_bone_archer | Undead | WEAK | 21 | 546 | 495 | 45.5% [39.6, 51.5] (n = 495) | 51.5% [45.6, 57.2] (n = 546) | 50.9% [44.5, 57.3] (n = 495) | 11.1% [7.9, 15.4] (n = 495) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 712 | 632 | 45.3% [39.9, 50.7] (n = 632) | 48.9% [43.3, 54.5] (n = 712) | 42.7% [37.0, 48.6] (n = 632) | 10.4% [7.5, 14.4] (n = 632) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 464 | 320 | 45.0% [37.7, 52.5] (n = 320) | 51.5% [45.3, 57.6] (n = 464) | 40.9% [33.8, 48.5] (n = 320) | 5.9% [3.3, 10.5] (n = 320) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 668 | 505 | 45.0% [39.2, 50.8] (n = 505) | 44.3% [38.8, 50.0] (n = 668) | 46.5% [39.9, 53.3] (n = 505) | 5.5% [3.4, 8.9] (n = 505) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 266 | 194 | 44.8% [35.8, 54.3] (n = 194) | 47.4% [39.0, 55.8] (n = 266) | 26.8% [19.0, 36.4] (n = 194) | 2.1% [0.6, 7.2] (n = 194) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 262 | 174 | 44.8% [35.3, 54.7] (n = 174) | 46.2% [38.3, 54.3] (n = 262) | 77.0% [66.6, 84.9] (n = 174) | 11.5% [6.3, 19.9] (n = 174) |  |
| beast_silverback | Beast | MODERATE | 20 | 456 | 392 | 44.6% [38.1, 51.3] (n = 392) | 50.2% [43.7, 56.7] (n = 456) | 37.8% [31.0, 45.0] (n = 392) | 9.9% [6.6, 14.7] (n = 392) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 404 | 266 | 44.4% [36.1, 53.0] (n = 266) | 46.5% [39.1, 54.1] (n = 404) | 0.0% [0.0, 1.4] (n = 266) | 0.0% [0.0, 1.4] (n = 266) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 686 | 614 | 44.1% [38.4, 50.0] (n = 614) | 42.9% [37.1, 48.8] (n = 686) | 100.0% [99.4, 100.0] (n = 614) | 8.6% [6.1, 12.1] (n = 614) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 730 | 664 | 43.5% [37.9, 49.3] (n = 664) | 48.8% [43.6, 54.0] (n = 730) | 86.7% [82.8, 89.9] (n = 664) | 13.9% [10.3, 18.3] (n = 664) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 378 | 277 | 43.3% [35.8, 51.2] (n = 277) | 42.1% [35.3, 49.1] (n = 378) | 89.2% [82.1, 93.6] (n = 277) | 11.6% [7.1, 18.2] (n = 277) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 680 | 624 | 43.3% [38.1, 48.6] (n = 624) | 45.9% [40.7, 51.2] (n = 680) | 38.1% [32.6, 44.0] (n = 624) | 6.1% [3.8, 9.6] (n = 624) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 438 | 346 | 43.1% [35.9, 50.6] (n = 346) | 54.6% [47.8, 61.2] (n = 438) | 55.5% [47.7, 63.1] (n = 346) | 12.1% [8.1, 17.7] (n = 346) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 198 | 151 | 42.4% [31.7, 53.9] (n = 151) | 51.5% [41.1, 61.8] (n = 198) | 38.4% [27.9, 50.2] (n = 151) | 4.0% [1.4, 11.0] (n = 151) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 642 | 531 | 42.4% [36.8, 48.2] (n = 531) | 51.1% [45.3, 56.8] (n = 642) | 42.6% [36.4, 48.9] (n = 531) | 8.5% [5.8, 12.2] (n = 531) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 710 | 632 | 42.1% [36.6, 47.7] (n = 632) | 49.7% [44.5, 55.0] (n = 710) | 41.3% [35.5, 47.3] (n = 632) | 16.1% [12.4, 20.7] (n = 632) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 116 | 81 | 42.0% [28.8, 56.4] (n = 81) | 56.0% [43.6, 67.8] (n = 116) | 100.0% [95.5, 100.0] (n = 81) | 14.8% [6.9, 28.9] (n = 81) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 660 | 587 | 41.4% [35.8, 47.2] (n = 587) | 51.5% [46.2, 56.8] (n = 660) | 16.5% [12.8, 21.1] (n = 587) | 4.8% [2.9, 7.7] (n = 587) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 780 | 711 | 41.1% [36.0, 46.3] (n = 711) | 50.8% [45.7, 55.8] (n = 780) | 34.6% [29.9, 39.7] (n = 711) | 7.9% [5.5, 11.2] (n = 711) |  |
| mech_signal_relay | Mech | WEAK | 21 | 710 | 547 | 41.0% [35.1, 47.0] (n = 547) | 46.6% [41.2, 52.1] (n = 710) | 44.6% [38.3, 51.1] (n = 547) | 13.3% [9.9, 17.8] (n = 547) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 694 | 638 | 40.9% [35.7, 46.3] (n = 638) | 42.4% [37.4, 47.5] (n = 694) | 44.5% [39.8, 49.3] (n = 638) | 6.3% [4.1, 9.5] (n = 638) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 576 | 520 | 40.4% [34.8, 46.3] (n = 520) | 44.6% [38.9, 50.5] (n = 576) | 23.1% [18.1, 28.9] (n = 520) | 3.8% [2.1, 6.9] (n = 520) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 672 | 600 | 40.3% [34.9, 46.0] (n = 600) | 45.1% [39.6, 50.7] (n = 672) | 21.7% [17.0, 27.2] (n = 600) | 3.5% [1.9, 6.2] (n = 600) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 420 | 348 | 39.9% [32.8, 47.5] (n = 348) | 46.0% [39.2, 52.9] (n = 420) | 2.9% [1.2, 6.5] (n = 348) | 1.7% [0.6, 4.9] (n = 348) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 706 | 628 | 39.5% [34.4, 44.8] (n = 628) | 50.3% [45.2, 55.4] (n = 706) | 39.3% [33.7, 45.3] (n = 628) | 9.7% [7.0, 13.4] (n = 628) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 264 | 178 | 39.3% [29.6, 50.0] (n = 178) | 45.8% [37.1, 54.9] (n = 264) | 98.9% [94.0, 99.8] (n = 178) | 10.7% [6.0, 18.3] (n = 178) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 692 | 643 | 39.0% [33.8, 44.6] (n = 643) | 46.7% [41.5, 51.9] (n = 692) | 29.9% [24.8, 35.5] (n = 643) | 7.0% [4.8, 10.1] (n = 643) | low |
| mech_logic_core | Mech | MODERATE | 20 | 928 | 632 | 38.4% [33.3, 43.9] (n = 632) | 45.5% [41.0, 50.0] (n = 928) | 50.0% [44.2, 55.8] (n = 632) | 7.0% [4.7, 10.2] (n = 632) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1808 | 1582 | 38.1% [34.7, 41.5] (n = 1582) | 49.7% [46.5, 52.9] (n = 1808) | 47.9% [44.3, 51.4] (n = 1582) | 8.7% [6.9, 11.0] (n = 1582) | low |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 684 | 618 | 38.0% [32.7, 43.7] (n = 618) | 49.7% [44.5, 54.9] (n = 684) | 16.5% [12.2, 22.0] (n = 618) | 5.3% [2.9, 9.6] (n = 618) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 692 | 600 | 36.8% [31.7, 42.2] (n = 600) | 44.9% [39.4, 50.6] (n = 692) | 18.0% [13.7, 23.3] (n = 600) | 3.7% [2.1, 6.3] (n = 600) | low |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1810 | 1531 | 36.8% [33.5, 40.2] (n = 1531) | 43.5% [40.4, 46.6] (n = 1810) | 39.3% [35.8, 42.9] (n = 1531) | 8.4% [6.7, 10.6] (n = 1531) | low |
| beast_den_mother | Beast | MODERATE | 20 | 420 | 340 | 36.8% [30.0, 44.1] (n = 340) | 42.6% [36.0, 49.5] (n = 420) | 54.7% [46.4, 62.8] (n = 340) | 4.4% [2.2, 8.5] (n = 340) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 292 | 214 | 36.4% [27.6, 46.3] (n = 214) | 45.9% [37.4, 54.6] (n = 292) | 99.1% [94.9, 99.8] (n = 214) | 11.7% [7.0, 18.8] (n = 214) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 726 | 602 | 36.4% [31.3, 41.7] (n = 602) | 46.4% [41.4, 51.5] (n = 726) | 37.0% [31.8, 42.6] (n = 602) | 5.0% [3.1, 8.0] (n = 602) | low |
| mage_arcane_scholar | Mage | WEAK | 21 | 618 | 563 | 36.2% [30.9, 41.9] (n = 563) | 39.5% [33.8, 45.5] (n = 618) | 36.9% [31.8, 42.4] (n = 563) | 7.1% [4.6, 10.9] (n = 563) | low |
| mage_battle_mage | Mage | WEAK | 21 | 600 | 533 | 36.0% [30.6, 41.9] (n = 533) | 39.8% [34.4, 45.5] (n = 600) | 21.8% [16.8, 27.7] (n = 533) | 2.6% [1.3, 5.3] (n = 533) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 208 | 162 | 35.8% [25.9, 47.1] (n = 162) | 32.7% [23.6, 43.3] (n = 208) | 32.1% [24.2, 41.1] (n = 162) | 1.2% [0.2, 6.7] (n = 162) |  |
| mech_gear_scout | Mech | WEAK | 21 | 1694 | 1422 | 35.2% [31.8, 38.8] (n = 1422) | 43.7% [40.5, 46.9] (n = 1694) | 99.6% [98.8, 99.9] (n = 1422) | 14.6% [12.3, 17.1] (n = 1422) | low |
| mage_ley_walker | Mage | WEAK | 21 | 658 | 601 | 34.8% [29.5, 40.4] (n = 601) | 48.2% [42.8, 53.6] (n = 658) | 35.4% [29.8, 41.5] (n = 601) | 7.2% [4.9, 10.4] (n = 601) | low |
| undead_restless_shade | Undead | WEAK | 21 | 614 | 552 | 34.2% [28.8, 40.1] (n = 552) | 44.3% [38.5, 50.3] (n = 614) | 81.2% [75.5, 85.8] (n = 552) | 10.3% [7.4, 14.3] (n = 552) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 284 | 179 | 31.8% [22.8, 42.5] (n = 179) | 34.2% [26.5, 42.8] (n = 284) | 32.4% [24.3, 41.8] (n = 179) | 3.4% [1.2, 9.4] (n = 177) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 94 | 51 | 31.4% [17.0, 50.5] (n = 51) | 54.3% [39.4, 68.4] (n = 94) | 100.0% [93.0, 100.0] (n = 51) | 17.6% [7.6, 35.8] (n = 51) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 242 | 152 | 27.0% [18.4, 37.8] (n = 152) | 35.1% [26.6, 44.7] (n = 242) | 100.0% [97.5, 100.0] (n = 152) | 1.3% [0.4, 4.7] (n = 150) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2541 | 67.1% [64.5, 69.6] (n = 2541) | 24.3% [22.1, 26.7] (n = 2541) |
| beast-feral-rage | Beast | 90 | 100.0% [95.9, 100.0] (n = 90) | 15.6% [7.7, 28.9] (n = 90) |
| beast-pack-call | Beast | 76 | 100.0% [95.2, 100.0] (n = 76) | 2.6% [0.5, 13.5] (n = 76) |
| beast-savage-bite | Beast | 70 | 97.1% [85.4, 99.5] (n = 70) | 2.9% [0.5, 14.6] (n = 70) |
| celestial-divine-blessing | Celestial | 75 | 97.3% [86.8, 99.5] (n = 75) | 13.3% [5.8, 27.8] (n = 75) |
| celestial-last-light | Celestial | 57 | 86.0% [68.9, 94.4] (n = 57) | 10.5% [3.8, 26.1] (n = 57) |
| celestial-purify | Celestial | 86 | 97.7% [87.9, 99.6] (n = 86) | 8.1% [3.1, 19.5] (n = 86) |
| demon-blood-pact | Demon | 71 | 83.1% [68.6, 91.7] (n = 71) | 14.1% [6.2, 29.0] (n = 71) |
| demon-damnation | Demon | 53 | 94.3% [80.7, 98.5] (n = 53) | 20.4% [9.8, 37.7] (n = 49) |
| demon-hex-of-ruin | Demon | 83 | 95.2% [84.0, 98.7] (n = 83) | 19.3% [10.3, 33.3] (n = 83) |
| dragon-dragonfire | Dragon | 117 | 91.5% [81.5, 96.3] (n = 117) | 12.0% [6.0, 22.5] (n = 117) |
| dragon-dragonscale | Dragon | 90 | 93.3% [82.5, 97.7] (n = 90) | 13.3% [6.4, 25.7] (n = 90) |
| dragon-tyrants-roar | Dragon | 101 | 91.1% [77.7, 96.8] (n = 101) | 6.9% [2.7, 16.9] (n = 101) |
| flame-blade | universal | 5481 | 72.9% [71.3, 74.5] (n = 5481) | 24.1% [22.6, 25.6] (n = 5481) |
| iron-fortress | universal | 4667 | 68.3% [66.4, 70.2] (n = 4667) | 27.7% [25.9, 29.5] (n = 4667) |
| knight-aegis | Knight | 72 | 91.7% [78.1, 97.1] (n = 72) | 2.8% [0.5, 14.2] (n = 72) |
| knight-hold-the-line | Knight | 32 | 100.0% [89.3, 100.0] (n = 32) | 18.8% [6.6, 43.0] (n = 32) |
| knight-rally-banner | Knight | 90 | 100.0% [95.9, 100.0] (n = 90) | 17.8% [9.5, 30.7] (n = 90) |
| lightning-dash | universal | 2513 | 73.0% [70.6, 75.3] (n = 2513) | 26.6% [24.4, 29.0] (n = 2513) |
| mage-arcane-surge | Mage | 74 | 91.9% [79.2, 97.1] (n = 74) | 17.6% [8.6, 32.5] (n = 74) |
| mage-counterspell | Mage | 76 | 86.8% [73.0, 94.2] (n = 76) | 19.7% [10.9, 33.1] (n = 76) |
| mage-transmutation | Mage | 67 | 80.6% [65.6, 90.1] (n = 67) | 20.9% [10.8, 36.6] (n = 67) |
| mech-adaptive-shift | Mech | 82 | 76.8% [61.2, 87.5] (n = 82) | 9.8% [3.9, 22.3] (n = 82) |
| mech-countermeasure | Mech | 83 | 75.9% [61.7, 86.0] (n = 83) | 19.3% [10.4, 33.0] (n = 83) |
| mech-overclock | Mech | 82 | 92.7% [80.5, 97.5] (n = 82) | 9.8% [3.8, 22.6] (n = 82) |
| mirror-curse | universal | 2541 | 52.6% [49.9, 55.3] (n = 2541) | 14.9% [13.0, 17.0] (n = 2541) |
| ninja-assassins-mark | Ninja | 77 | 84.4% [67.6, 93.4] (n = 77) | 7.8% [2.7, 20.6] (n = 77) |
| ninja-shadow-feint | Ninja | 78 | 69.2% [53.6, 81.4] (n = 78) | 37.2% [24.4, 52.1] (n = 78) |
| ninja-smoke-screen | Ninja | 76 | 94.7% [85.0, 98.3] (n = 76) | 26.3% [15.6, 40.8] (n = 76) |
| pirate-broadside | Pirate | 70 | 82.9% [68.4, 91.5] (n = 70) | 7.1% [2.4, 19.6] (n = 70) |
| pirate-plunder | Pirate | 48 | 95.8% [79.7, 99.3] (n = 48) | 20.8% [9.2, 40.7] (n = 48) |
| pirate-victory-rum | Pirate | 57 | 86.0% [69.6, 94.3] (n = 57) | 0.0% [0.0, 6.3] (n = 57) |
| samurai-focused-strike | Samurai | 78 | 89.7% [76.4, 96.0] (n = 78) | 7.7% [2.6, 20.4] (n = 78) |
| samurai-perfect-parry | Samurai | 86 | 95.3% [84.5, 98.7] (n = 86) | 15.1% [7.4, 28.3] (n = 86) |
| samurai-unwavering-blade | Samurai | 74 | 94.6% [82.3, 98.5] (n = 74) | 10.8% [4.3, 24.7] (n = 74) |
| spell-shield | universal | 2485 | 48.8% [46.1, 51.6] (n = 2485) | 4.4% [3.4, 5.6] (n = 2435) |
| spirit-mind-fog | Spirit | 85 | 95.3% [84.4, 98.7] (n = 85) | 34.1% [21.4, 49.6] (n = 85) |
| spirit-phantom-ward | Spirit | 68 | 77.9% [61.7, 88.6] (n = 68) | 3.0% [0.5, 15.4] (n = 66) |
| spirit-spirit-silence | Spirit | 85 | 92.9% [81.6, 97.5] (n = 85) | 12.3% [5.5, 25.4] (n = 81) |
| time-snare | universal | 2467 | 67.1% [64.5, 69.6] (n = 2467) | 26.2% [23.9, 28.8] (n = 2465) |
| undead-deathless | Undead | 84 | 90.5% [78.7, 96.1] (n = 84) | 13.4% [6.2, 26.7] (n = 82) |
| undead-grave-chill | Undead | 78 | 89.7% [76.3, 96.0] (n = 78) | 21.8% [11.7, 36.9] (n = 78) |
| undead-raise-the-fallen | Undead | 67 | 91.0% [76.6, 96.9] (n = 67) | 22.4% [11.8, 38.3] (n = 67) |
| weakening-curse | universal | 2472 | 65.8% [63.1, 68.4] (n = 2472) | 25.4% [23.0, 27.9] (n = 2472) |

