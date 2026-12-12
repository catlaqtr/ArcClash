# Contract-v3 simulation report: E5 Wave 1 proposal (dev-e5-wave1)

> **Proposed Wave 1 content (provisional, not approved). Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave1` (content hash `0605e7ba1dd1…`) |
| Master seed | 20261209 |
| Seeds per pairing | 2000 |
| Decks | wave 1 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 26.3% [25.0, 27.5] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.7% [11.7, 13.7] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 32.2% [30.9, 33.5] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16276 |
| Duels per set | 3: 1123 (28.1%); 4: 1478 (37.0%); 5: 1399 (35.0%) |
| Seat 1 wins the set | 49.9% [49.6, 50.2] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.1] (n = 16276) |
| Initial marker holder wins the set | 50.0% [49.7, 50.3] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.4, 50.7] (n = 16276) |
| Tie-breaks | FINAL_SPEED: 721 (4.4%); NONE: 15404 (94.6%); PRIORITY_MARKER: 151 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 9872 | 8055 | 52.1% [50.8, 53.5] (n = 8055) |
| Mage | 29634 | 9970 | 8114 | 46.7% [45.3, 48.0] (n = 8114) |
| Ninja | 30898 | 10334 | 8343 | 51.9% [50.6, 53.3] (n = 8343) |
| Pirate | 29750 | 9824 | 8040 | 49.2% [47.8, 50.6] (n = 8040) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1388 | 31.3% [28.3, 34.4] (n = 1388) |
| 2+2+1 | 1796 | 41.6% [38.8, 44.5] (n = 1796) |
| 3+1+1 | 1044 | 45.2% [41.3, 49.2] (n = 1044) |
| 3+2 | 2662 | 61.1% [59.0, 63.1] (n = 2662) |
| 4+1 | 982 | 61.2% [57.2, 65.1] (n = 982) |
| 5 | 128 | 93.8% [85.2, 97.5] (n = 128) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3542 |
| partnership qualifies | 1836 |
| two factions with two fighters, not partners | 2622 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.2% [68.3, 73.9] (n = 1546) |
| pair-duo | 54.1% [51.1, 57.1] (n = 1646) |
| quad | 42.4% [39.5, 45.4] (n = 1670) |
| random | 44.4% [41.2, 47.6] (n = 1512) |
| ready | 38.7% [35.8, 41.7] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32552 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12427 | 38.2% | 12427 | 0 | 0 | 48.3% [47.3, 49.4] (n = 12427) |
| tier II | 12306 | 37.8% | 12306 | 0 | 0 | 59.2% [58.2, 60.2] (n = 12306) |
| tier III | 456 | 1.4% | 456 | 0 | 0 | 80.7% [75.2, 85.3] (n = 456) |
| partnership | 6987 | 21.5% | 6987 | 0 | 0 | 61.4% [60.0, 62.8] (n = 6987) |
| pair same-faction | 6044 | 18.6% | 6044 | 0 | 0 | 59.0% [57.5, 60.5] (n = 6044) |
| pair cross-faction | 5248 | 16.1% | 5248 | 0 | 0 | 55.7% [54.0, 57.3] (n = 5248) |
| chain 1-faction | 1797 | 5.5% | 1797 | 0 | 0 | 70.6% [67.7, 73.3] (n = 1797) |
| chain 2-faction | 794 | 2.4% | 794 | 0 | 0 | 69.9% [65.5, 74.0] (n = 794) |
| chain 3-faction | 340 | 1.0% | 340 | 0 | 0 | 50.9% [43.4, 58.3] (n = 340) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11292 / 2931 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1134 (38.7%); pair same-faction: 1797 (61.3%) |
| Most selected synergies | ninja-pack-i (3379), ninja-pack-ii (3168), mage-circle-ii (3083), knight-guard-ii (3072), pirate-crew-i (3057), mage-circle-i (3011), pirate-crew-ii (2983), knight-guard-i (2980) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5417 (16.6%); 1: 12743 (39.1%); 2: 9520 (29.2%); 3: 4872 (15.0%) |
| Duel win rate with 0 synergies | 31.5% [30.0, 33.1] (n = 5417) |
| Duel win rate with 1 synergies | 45.7% [44.7, 46.6] (n = 12743) |
| Duel win rate with 2 synergies | 59.1% [57.9, 60.2] (n = 9520) |
| Duel win rate with 3 synergies | 64.1% [62.4, 65.8] (n = 4872) |
| Applied effects on a fighter | mean 3.09, sd 1.39 |
| Own sources with an applied effect | mean 2.21, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 21.2% [20.5, 21.8] (n = 27135) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 108; magic card: 40; own ability: 108; own magic: 40 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 266 (1.6%); no counter: 5415 (33.3%); one side's counter bonus applied: 10595 (65.1%) |
| The sole counter bonus wins the duel | 72.3% [71.2, 73.5] (n = 10595) |
| Counter cycle | normal: 16276 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 32.1% [31.6, 32.6] (n = 32552) |
| Side with magic wins | 60.2% [59.2, 61.3] (n = 10460) |
| Own magic decided the duel | 18.9% [17.9, 19.9] (n = 10420) |
| Suppressed committed magic | armor-shatter: 85; flame-blade: 104; iron-fortress: 54; knight-aegis: 20; knight-hold-the-line: 18; knight-rally-banner: 12; lightning-dash: 37; mage-arcane-surge: 32; mage-counterspell: 22; mage-transmutation: 21; mirror-curse: 51; ninja-assassins-mark: 28; ninja-shadow-feint: 22; ninja-smoke-screen: 20; pirate-broadside: 7; pirate-plunder: 28; pirate-victory-rum: 18; spell-shield: 66; time-snare: 50; weakening-curse: 44 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 997 | 60.2% [55.9, 64.3] (n = 997) |
| flame-blade | 1036 | 60.4% [56.3, 64.4] (n = 1036) |
| iron-fortress | 1093 | 67.5% [63.5, 71.3] (n = 1093) |
| knight-aegis | 395 | 56.2% [49.3, 62.9] (n = 395) |
| knight-hold-the-line | 226 | 63.3% [54.3, 71.4] (n = 226) |
| knight-rally-banner | 250 | 64.0% [55.3, 71.8] (n = 250) |
| lightning-dash | 666 | 68.6% [63.5, 73.3] (n = 666) |
| mage-arcane-surge | 397 | 63.5% [56.6, 69.8] (n = 397) |
| mage-counterspell | 218 | 62.8% [53.8, 71.1] (n = 218) |
| mage-transmutation | 281 | 46.3% [38.5, 54.2] (n = 281) |
| mirror-curse | 720 | 47.5% [42.5, 52.6] (n = 720) |
| ninja-assassins-mark | 427 | 58.3% [51.8, 64.6] (n = 427) |
| ninja-shadow-feint | 247 | 56.3% [47.4, 64.8] (n = 247) |
| ninja-smoke-screen | 227 | 63.4% [54.6, 71.5] (n = 227) |
| pirate-broadside | 265 | 63.0% [54.6, 70.8] (n = 265) |
| pirate-plunder | 363 | 66.4% [59.6, 72.6] (n = 363) |
| pirate-victory-rum | 256 | 62.1% [53.5, 70.0] (n = 256) |
| spell-shield | 1046 | 48.2% [44.1, 52.3] (n = 1046) |
| time-snare | 669 | 65.8% [60.6, 70.6] (n = 669) |
| weakening-curse | 681 | 66.2% [61.2, 70.9] (n = 681) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3291 (20.2%); chaotic-battlefield: 3252 (20.0%); heavy-fog: 3250 (20.0%); knights-kingdom: 3176 (19.5%); wind-festival: 3307 (20.3%) |
| Chosen by the previous loser | blood-moon: 2415; chaotic-battlefield: 2468; heavy-fog: 2472; knights-kingdom: 2430; wind-festival: 2491 |
| The chooser wins the duel | 47.5% [46.3, 48.8] (n = 12276) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.18, sd 5.20; max 58 |
| Loser's power | mean 28.22, sd 4.53 |
| Margin | mean 5.96, sd 4.62; max 32 |
| Final power quantiles (10/25/50/75/90%) | 24 / 27 / 31 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 62.5% [61.1, 63.8] (n = 7772) |
| strength MODERATE | 47.3% [46.5, 48.1] (n = 14743) |
| strength STRONG | 45.3% [43.8, 46.8] (n = 6559) |
| strength EXCEPTIONAL | 42.5% [40.3, 44.7] (n = 3478) |
| stat total 15 | 37.1% [34.0, 40.4] (n = 1694) |
| stat total 16 | 47.6% [44.4, 50.8] (n = 1784) |
| stat total 17 | 41.9% [38.8, 45.1] (n = 1751) |
| stat total 18 | 46.5% [44.7, 48.4] (n = 4808) |
| stat total 19 | 44.9% [43.7, 46.1] (n = 8689) |
| stat total 20 | 50.7% [49.1, 52.3] (n = 6054) |
| stat total 21 | 62.3% [60.9, 63.6] (n = 7295) |
| stat total 22 | 65.4% [59.3, 71.1] (n = 477) |
| submitted stance ATTACK | 56.1% [55.0, 57.1] (n = 11061) |
| submitted stance DEFENSE | 50.4% [49.3, 51.5] (n = 10628) |
| submitted stance SPEED | 43.4% [42.3, 44.5] (n = 10863) |
| Own ability decisive (all fighters) | 11.0% [10.6, 11.5] (n = 32444) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 466 | 395 | 71.6% [65.1, 77.4] (n = 395) | 59.7% [53.5, 65.5] (n = 466) | 92.4% [87.8, 95.3] (n = 395) | 17.0% [12.5, 22.6] (n = 395) | high |
| mage_ley_walker | Mage | WEAK | 21 | 518 | 393 | 69.5% [62.7, 75.5] (n = 393) | 61.2% [55.4, 66.7] (n = 518) | 38.9% [32.4, 45.9] (n = 393) | 9.7% [6.3, 14.6] (n = 393) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 428 | 68.2% [61.8, 74.1] (n = 428) | 58.0% [52.2, 63.6] (n = 538) | 23.1% [18.1, 29.1] (n = 428) | 5.4% [3.1, 9.1] (n = 428) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 514 | 414 | 67.4% [60.9, 73.3] (n = 414) | 59.1% [53.4, 64.7] (n = 514) | 26.3% [20.8, 32.7] (n = 414) | 5.8% [3.3, 9.9] (n = 414) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 522 | 424 | 65.6% [59.0, 71.6] (n = 424) | 58.8% [53.0, 64.4] (n = 522) | 33.3% [27.3, 39.8] (n = 424) | 7.1% [4.4, 11.2] (n = 424) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 592 | 477 | 65.4% [59.3, 71.1] (n = 477) | 54.7% [49.4, 60.0] (n = 592) | 32.7% [27.1, 38.9] (n = 477) | 1.3% [0.4, 3.6] (n = 477) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 564 | 450 | 65.1% [58.7, 71.0] (n = 450) | 58.7% [53.1, 64.0] (n = 564) | 33.3% [27.6, 39.7] (n = 450) | 5.8% [3.4, 9.6] (n = 450) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 528 | 435 | 64.4% [57.9, 70.4] (n = 435) | 53.0% [47.2, 58.8] (n = 528) | 19.1% [14.4, 24.8] (n = 435) | 6.2% [3.8, 10.1] (n = 435) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 542 | 469 | 63.5% [57.2, 69.4] (n = 469) | 59.8% [54.0, 65.3] (n = 542) | 97.0% [94.0, 98.5] (n = 469) | 40.5% [34.4, 46.9] (n = 469) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 584 | 463 | 62.9% [56.6, 68.7] (n = 463) | 58.7% [53.3, 64.0] (n = 584) | 30.7% [25.1, 36.9] (n = 463) | 3.9% [2.1, 7.1] (n = 463) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 582 | 465 | 62.6% [56.3, 68.4] (n = 465) | 57.6% [52.0, 63.0] (n = 582) | 35.3% [29.5, 41.6] (n = 465) | 2.2% [0.9, 4.9] (n = 465) | high |
| knight_iron_charger | Knight | WEAK | 21 | 544 | 448 | 61.8% [55.4, 67.9] (n = 448) | 54.6% [49.0, 60.1] (n = 544) | 20.1% [15.4, 25.8] (n = 448) | 3.8% [2.0, 7.1] (n = 448) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 576 | 479 | 60.3% [54.0, 66.3] (n = 479) | 52.3% [46.7, 57.8] (n = 576) | 34.2% [28.6, 40.4] (n = 479) | 3.8% [2.0, 7.0] (n = 479) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 894 | 696 | 59.6% [54.5, 64.6] (n = 696) | 52.0% [47.5, 56.5] (n = 894) | 87.5% [83.6, 90.6] (n = 696) | 26.4% [22.2, 31.2] (n = 696) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 948 | 779 | 59.4% [54.6, 64.1] (n = 779) | 48.2% [44.0, 52.4] (n = 948) | 97.4% [95.3, 98.6] (n = 779) | 12.1% [9.3, 15.7] (n = 767) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 540 | 447 | 58.6% [52.3, 64.7] (n = 447) | 52.8% [47.1, 58.4] (n = 540) | 33.1% [27.4, 39.4] (n = 447) | 7.4% [4.7, 11.4] (n = 435) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 494 | 400 | 58.3% [51.6, 64.6] (n = 400) | 49.6% [43.7, 55.5] (n = 494) | 30.5% [24.6, 37.1] (n = 400) | 3.5% [1.8, 6.8] (n = 400) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 532 | 408 | 57.1% [50.3, 63.7] (n = 408) | 53.9% [48.2, 59.6] (n = 532) | 25.5% [20.0, 31.8] (n = 408) | 2.5% [1.1, 5.6] (n = 408) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 530 | 436 | 56.7% [50.2, 62.9] (n = 436) | 55.7% [49.9, 61.3] (n = 530) | 31.2% [25.5, 37.6] (n = 436) | 4.1% [2.2, 7.5] (n = 436) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 530 | 424 | 56.6% [50.0, 63.0] (n = 424) | 51.7% [46.0, 57.4] (n = 530) | 31.8% [26.0, 38.3] (n = 424) | 4.0% [2.2, 7.4] (n = 424) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 526 | 424 | 55.2% [48.9, 61.3] (n = 424) | 49.6% [44.0, 55.2] (n = 526) | 90.1% [85.3, 93.4] (n = 424) | 19.6% [15.1, 25.0] (n = 424) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 850 | 691 | 55.1% [50.0, 60.2] (n = 691) | 51.1% [46.7, 55.4] (n = 850) | 32.9% [28.1, 38.0] (n = 691) | 4.1% [2.5, 6.6] (n = 691) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 932 | 734 | 54.8% [49.8, 59.6] (n = 734) | 47.5% [43.3, 51.8] (n = 932) | 86.8% [83.0, 89.9] (n = 734) | 26.0% [21.9, 30.6] (n = 734) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 530 | 436 | 54.6% [48.0, 61.0] (n = 436) | 53.2% [47.4, 58.9] (n = 530) | 89.0% [84.1, 92.5] (n = 436) | 12.7% [8.9, 17.6] (n = 434) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 886 | 724 | 54.1% [49.1, 59.1] (n = 724) | 53.3% [48.8, 57.7] (n = 886) | 23.5% [19.5, 28.1] (n = 724) | 2.6% [1.4, 4.8] (n = 724) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 558 | 441 | 53.1% [46.6, 59.5] (n = 441) | 57.2% [51.5, 62.6] (n = 558) | 97.3% [94.2, 98.7] (n = 441) | 5.6% [3.3, 9.3] (n = 431) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 506 | 418 | 52.6% [46.0, 59.1] (n = 418) | 52.6% [46.6, 58.4] (n = 506) | 96.2% [92.6, 98.0] (n = 418) | 41.1% [34.9, 47.7] (n = 418) |  |
| mage_battle_mage | Mage | WEAK | 21 | 498 | 386 | 52.3% [45.4, 59.1] (n = 386) | 47.0% [41.1, 53.0] (n = 498) | 33.7% [27.5, 40.5] (n = 386) | 3.6% [1.8, 7.3] (n = 386) |  |
| mage_storm_caller | Mage | STRONG | 18 | 946 | 772 | 51.3% [46.5, 56.0] (n = 772) | 44.4% [40.4, 48.5] (n = 946) | 97.4% [95.3, 98.6] (n = 772) | 28.4% [24.3, 32.8] (n = 772) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 574 | 452 | 50.7% [44.3, 57.0] (n = 452) | 55.9% [50.4, 61.3] (n = 574) | 31.4% [25.7, 37.7] (n = 452) | 7.1% [4.4, 11.1] (n = 452) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 910 | 761 | 50.5% [45.6, 55.4] (n = 761) | 48.2% [44.0, 52.5] (n = 910) | 21.3% [17.5, 25.6] (n = 761) | 4.3% [2.7, 6.8] (n = 761) |  |
| mage_star_sage | Mage | MODERATE | 20 | 978 | 819 | 50.3% [45.6, 55.0] (n = 819) | 46.4% [42.3, 50.6] (n = 978) | 38.0% [33.4, 42.8] (n = 819) | 5.7% [3.9, 8.4] (n = 819) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 536 | 442 | 49.5% [43.2, 55.9] (n = 442) | 55.2% [49.5, 60.8] (n = 536) | 33.3% [27.4, 39.6] (n = 442) | 5.7% [3.3, 9.6] (n = 438) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 504 | 401 | 49.4% [42.6, 56.2] (n = 401) | 53.6% [47.6, 59.4] (n = 504) | 97.3% [94.1, 98.8] (n = 401) | 24.2% [18.8, 30.5] (n = 401) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 496 | 410 | 48.5% [41.9, 55.2] (n = 410) | 51.4% [45.5, 57.3] (n = 496) | 100.0% [99.1, 100.0] (n = 410) | 12.0% [8.2, 17.2] (n = 392) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 924 | 779 | 48.3% [43.4, 53.2] (n = 779) | 49.5% [45.3, 53.7] (n = 924) | 15.9% [12.6, 19.8] (n = 779) | 4.0% [2.5, 6.4] (n = 779) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 538 | 452 | 48.0% [41.8, 54.3] (n = 452) | 53.3% [47.6, 59.0] (n = 538) | 98.7% [96.2, 99.5] (n = 452) | 23.7% [18.7, 29.5] (n = 452) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 834 | 696 | 47.3% [42.2, 52.4] (n = 696) | 46.8% [42.3, 51.3] (n = 834) | 31.9% [27.2, 37.0] (n = 696) | 4.6% [2.9, 7.3] (n = 696) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 548 | 431 | 46.9% [40.4, 53.4] (n = 431) | 47.4% [41.9, 53.0] (n = 548) | 97.7% [94.7, 99.0] (n = 431) | 14.2% [10.3, 19.2] (n = 431) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 556 | 476 | 46.4% [40.2, 52.8] (n = 476) | 49.3% [43.6, 55.0] (n = 556) | 36.1% [30.3, 42.5] (n = 476) | 6.8% [4.3, 10.7] (n = 468) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 820 | 680 | 45.9% [40.8, 51.0] (n = 680) | 42.9% [38.5, 47.5] (n = 820) | 29.7% [25.1, 34.8] (n = 680) | 5.4% [3.5, 8.3] (n = 680) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 928 | 769 | 44.6% [39.8, 49.5] (n = 769) | 44.8% [40.6, 49.1] (n = 928) | 55.1% [50.1, 60.1] (n = 769) | 11.8% [9.0, 15.4] (n = 769) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 542 | 434 | 44.5% [38.1, 51.0] (n = 434) | 51.1% [45.5, 56.7] (n = 542) | 89.9% [85.1, 93.2] (n = 434) | 27.2% [21.9, 33.2] (n = 434) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 934 | 752 | 43.8% [38.8, 48.8] (n = 752) | 44.2% [40.1, 48.4] (n = 934) | 27.5% [23.4, 32.1] (n = 752) | 6.3% [4.2, 9.1] (n = 752) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 900 | 742 | 43.7% [38.9, 48.6] (n = 742) | 46.4% [42.2, 50.7] (n = 900) | 31.9% [27.3, 36.9] (n = 742) | 5.3% [3.4, 7.9] (n = 742) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 916 | 742 | 42.3% [37.5, 47.3] (n = 742) | 44.7% [40.4, 49.0] (n = 916) | 34.0% [29.4, 38.8] (n = 742) | 6.1% [4.1, 8.9] (n = 742) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 926 | 726 | 42.3% [37.4, 47.4] (n = 726) | 47.5% [43.3, 51.8] (n = 926) | 33.3% [28.7, 38.3] (n = 726) | 8.6% [6.2, 11.9] (n = 720) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 922 | 738 | 41.9% [37.0, 46.9] (n = 738) | 46.1% [41.9, 50.3] (n = 922) | 31.8% [27.4, 36.7] (n = 738) | 9.5% [7.0, 12.8] (n = 738) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 994 | 805 | 41.5% [36.9, 46.2] (n = 805) | 48.6% [44.6, 52.6] (n = 994) | 87.6% [83.9, 90.5] (n = 805) | 14.4% [11.4, 18.1] (n = 805) |  |
| mage_chronomancer | Mage | STRONG | 17 | 538 | 455 | 39.3% [33.3, 45.7] (n = 455) | 45.2% [39.6, 50.9] (n = 538) | 97.1% [94.2, 98.6] (n = 455) | 15.8% [11.8, 20.9] (n = 455) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 556 | 451 | 38.6% [32.5, 45.0] (n = 451) | 49.6% [44.0, 55.3] (n = 556) | 13.5% [9.7, 18.6] (n = 451) | 4.9% [2.7, 8.5] (n = 451) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 918 | 741 | 37.7% [32.8, 42.7] (n = 741) | 43.5% [39.3, 47.7] (n = 918) | 28.5% [24.2, 33.2] (n = 741) | 2.7% [1.5, 4.8] (n = 741) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 498 | 399 | 37.6% [31.1, 44.5] (n = 399) | 46.8% [40.9, 52.8] (n = 498) | 98.5% [95.7, 99.5] (n = 399) | 19.1% [14.2, 25.2] (n = 387) | low |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 970 | 774 | 37.1% [32.6, 41.8] (n = 774) | 42.9% [38.8, 47.0] (n = 970) | 87.1% [83.3, 90.1] (n = 774) | 29.9% [25.6, 34.5] (n = 770) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 516 | 439 | 36.2% [30.2, 42.7] (n = 439) | 42.2% [36.6, 48.1] (n = 516) | 97.5% [94.6, 98.9] (n = 439) | 18.0% [13.5, 23.6] (n = 439) | low |
| mage_alchemist | Mage | STRONG | 18 | 548 | 446 | 35.9% [30.0, 42.2] (n = 446) | 48.4% [42.8, 54.0] (n = 548) | 96.4% [93.1, 98.2] (n = 446) | 12.6% [8.8, 17.5] (n = 446) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 546 | 464 | 33.4% [27.7, 39.6] (n = 464) | 51.3% [45.6, 57.0] (n = 546) | 96.3% [93.1, 98.1] (n = 464) | 14.0% [10.2, 19.0] (n = 464) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 540 | 429 | 32.9% [27.1, 39.2] (n = 429) | 49.8% [44.2, 55.5] (n = 540) | 23.3% [18.2, 29.4] (n = 429) | 7.2% [4.5, 11.4] (n = 429) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 808 | 653 | 32.6% [27.8, 37.8] (n = 653) | 44.3% [39.9, 48.8] (n = 808) | 33.2% [28.5, 38.3] (n = 653) | 6.1% [4.0, 9.2] (n = 653) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 512 | 438 | 22.8% [17.9, 28.7] (n = 438) | 42.0% [36.3, 47.9] (n = 512) | 100.0% [99.1, 100.0] (n = 438) | 11.2% [7.7, 16.2] (n = 418) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 997 | 60.2% [55.9, 64.3] (n = 997) | 20.4% [17.1, 24.1] (n = 995) |
| flame-blade | universal | 1036 | 60.4% [56.3, 64.4] (n = 1036) | 20.3% [17.1, 23.8] (n = 1036) |
| iron-fortress | universal | 1093 | 67.5% [63.5, 71.3] (n = 1093) | 24.1% [20.7, 27.8] (n = 1093) |
| knight-aegis | Knight | 395 | 56.2% [49.3, 62.9] (n = 395) | 13.1% [9.1, 18.5] (n = 389) |
| knight-hold-the-line | Knight | 226 | 63.3% [54.3, 71.4] (n = 226) | 20.3% [14.0, 28.4] (n = 222) |
| knight-rally-banner | Knight | 250 | 64.0% [55.3, 71.8] (n = 250) | 20.8% [14.8, 28.4] (n = 250) |
| lightning-dash | universal | 666 | 68.6% [63.5, 73.3] (n = 666) | 22.1% [18.1, 26.7] (n = 666) |
| mage-arcane-surge | Mage | 397 | 63.5% [56.6, 69.8] (n = 397) | 22.2% [17.1, 28.3] (n = 397) |
| mage-counterspell | Mage | 218 | 62.8% [53.8, 71.1] (n = 218) | 16.1% [10.4, 24.0] (n = 218) |
| mage-transmutation | Mage | 281 | 46.3% [38.5, 54.2] (n = 281) | 11.0% [7.0, 16.9] (n = 281) |
| mirror-curse | universal | 720 | 47.5% [42.5, 52.6] (n = 720) | 11.4% [8.6, 15.0] (n = 718) |
| ninja-assassins-mark | Ninja | 427 | 58.3% [51.8, 64.6] (n = 427) | 16.9% [12.5, 22.4] (n = 427) |
| ninja-shadow-feint | Ninja | 247 | 56.3% [47.4, 64.8] (n = 247) | 33.6% [25.7, 42.5] (n = 247) |
| ninja-smoke-screen | Ninja | 227 | 63.4% [54.6, 71.5] (n = 227) | 22.9% [16.3, 31.2] (n = 227) |
| pirate-broadside | Pirate | 265 | 63.0% [54.6, 70.8] (n = 265) | 19.6% [13.9, 26.9] (n = 265) |
| pirate-plunder | Pirate | 363 | 66.4% [59.6, 72.6] (n = 363) | 25.6% [20.0, 32.1] (n = 363) |
| pirate-victory-rum | Pirate | 256 | 62.1% [53.5, 70.0] (n = 256) | 19.9% [14.0, 27.6] (n = 256) |
| spell-shield | universal | 1046 | 48.2% [44.1, 52.3] (n = 1046) | 6.7% [4.8, 9.1] (n = 1022) |
| time-snare | universal | 669 | 65.8% [60.6, 70.6] (n = 669) | 22.5% [18.4, 27.2] (n = 667) |
| weakening-curse | universal | 681 | 66.2% [61.2, 70.9] (n = 681) | 20.7% [16.8, 25.2] (n = 681) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16063 |
| Duels per set | 3: 1213 (30.3%); 4: 1511 (37.8%); 5: 1276 (31.9%) |
| Seat 1 wins the set | 50.1% [49.8, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16063) |
| Initial marker holder wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Marker holder wins a duel | 50.8% [50.6, 50.9] (n = 16063) |
| Tie-breaks | FINAL_SPEED: 894 (5.6%); NONE: 14929 (92.9%); PRIORITY_MARKER: 240 (1.5%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 9588 | 7992 | 59.8% [58.5, 61.1] (n = 7992) |
| Mage | 29634 | 9572 | 7377 | 47.2% [45.8, 48.6] (n = 7377) |
| Ninja | 30898 | 10864 | 8522 | 46.6% [45.3, 48.0] (n = 8522) |
| Pirate | 29750 | 9976 | 8235 | 46.5% [45.1, 47.8] (n = 8235) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1660 | 26.7% [24.1, 29.4] (n = 1660) |
| 2+2+1 | 1826 | 41.8% [39.0, 44.6] (n = 1826) |
| 3+1+1 | 916 | 44.9% [40.7, 49.1] (n = 916) |
| 3+2 | 2664 | 66.2% [64.1, 68.2] (n = 2664) |
| 4+1 | 846 | 64.2% [59.8, 68.4] (n = 846) |
| 5 | 88 | 86.4% [73.3, 93.6] (n = 88) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3510 |
| partnership qualifies | 1862 |
| two factions with two fighters, not partners | 2628 |

| Deck archetype | Set win rate |
|---|---|
| duo | 79.6% [77.0, 82.0] (n = 1546) |
| pair-duo | 55.2% [52.1, 58.2] (n = 1646) |
| quad | 42.7% [39.8, 45.6] (n = 1670) |
| random | 43.7% [40.6, 46.9] (n = 1512) |
| ready | 30.0% [27.2, 32.8] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32126 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12736 | 39.6% | 12736 | 0 | 0 | 49.5% [48.5, 50.4] (n = 12736) |
| tier II | 11303 | 35.2% | 11303 | 0 | 0 | 62.8% [61.8, 63.8] (n = 11303) |
| tier III | 314 | 1.0% | 314 | 0 | 0 | 78.3% [69.9, 84.9] (n = 314) |
| partnership | 6850 | 21.3% | 6850 | 0 | 0 | 65.7% [64.2, 67.2] (n = 6850) |
| pair same-faction | 5647 | 17.6% | 5647 | 0 | 0 | 64.1% [62.5, 65.6] (n = 5647) |
| pair cross-faction | 5390 | 16.8% | 5390 | 0 | 0 | 58.6% [57.0, 60.3] (n = 5390) |
| chain 1-faction | 1405 | 4.4% | 1405 | 0 | 0 | 77.2% [74.1, 80.1] (n = 1405) |
| chain 2-faction | 756 | 2.4% | 756 | 0 | 0 | 76.7% [72.4, 80.5] (n = 756) |
| chain 3-faction | 314 | 1.0% | 314 | 0 | 0 | 51.9% [44.4, 59.3] (n = 314) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11037 / 2475 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1070 (43.2%); pair same-faction: 1405 (56.8%) |
| Most selected synergies | ninja-pack-ii (3381), ninja-pack-i (3287), pirate-crew-i (3243), knight-guard-i (3165), mage-circle-i (3041), pirate-crew-ii (2866), knight-guard-ii (2639), mage-circle-ii (2417) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5777 (18.0%); 1: 12669 (39.4%); 2: 8994 (28.0%); 3: 4686 (14.6%) |
| Duel win rate with 0 synergies | 25.9% [24.5, 27.4] (n = 5777) |
| Duel win rate with 1 synergies | 44.5% [43.6, 45.5] (n = 12669) |
| Duel win rate with 2 synergies | 63.0% [61.7, 64.2] (n = 8994) |
| Duel win rate with 3 synergies | 69.6% [67.8, 71.3] (n = 4686) |
| Applied effects on a fighter | mean 3.07, sd 1.33 |
| Own sources with an applied effect | mean 2.26, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 27.6% [26.9, 28.2] (n = 26349) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 14; magic card: 4; own ability: 14; own magic: 4 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 312 (1.9%); no counter: 7099 (44.2%); one side's counter bonus applied: 8652 (53.9%) |
| The sole counter bonus wins the duel | 79.2% [78.0, 80.4] (n = 8652) |
| Counter cycle | normal: 16063 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.8% [49.4, 50.2] (n = 32126) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 23.8% [23.0, 24.6] (n = 15996) |
| Suppressed committed magic | armor-shatter: 2; iron-fortress: 2; lightning-dash: 2; time-snare: 4; weakening-curse: 2 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1618 | 53.6% [50.4, 56.8] (n = 1618) |
| flame-blade | 3158 | 49.0% [46.9, 51.1] (n = 3158) |
| iron-fortress | 3236 | 48.9% [46.8, 50.9] (n = 3236) |
| knight-aegis | 10 | 60.0% [23.1, 88.2] (n = 10) |
| knight-hold-the-line | 16 | 87.5% [52.9, 97.8] (n = 16) |
| knight-rally-banner | 14 | 100.0% [78.5, 100.0] (n = 14) |
| lightning-dash | 1556 | 58.8% [55.5, 62.0] (n = 1556) |
| mage-arcane-surge | 8 | 100.0% [67.6, 100.0] (n = 8) |
| mage-counterspell | 12 | 83.3% [43.6, 97.0] (n = 12) |
| mage-transmutation | 12 | 66.7% [30.0, 90.3] (n = 12) |
| mirror-curse | 1620 | 40.1% [37.0, 43.4] (n = 1620) |
| ninja-assassins-mark | 20 | 60.0% [31.3, 83.2] (n = 20) |
| ninja-shadow-feint | 22 | 90.9% [62.3, 98.4] (n = 22) |
| ninja-smoke-screen | 18 | 66.7% [35.4, 87.9] (n = 18) |
| pirate-broadside | 16 | 50.0% [21.5, 78.5] (n = 16) |
| pirate-plunder | 16 | 100.0% [80.6, 100.0] (n = 16) |
| pirate-victory-rum | 12 | 100.0% [75.8, 100.0] (n = 12) |
| spell-shield | 1584 | 41.3% [38.1, 44.6] (n = 1584) |
| time-snare | 1468 | 53.7% [50.4, 57.1] (n = 1468) |
| weakening-curse | 1584 | 54.0% [50.7, 57.2] (n = 1584) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3261 (20.3%); chaotic-battlefield: 3214 (20.0%); heavy-fog: 3245 (20.2%); knights-kingdom: 3151 (19.6%); wind-festival: 3192 (19.9%) |
| Chosen by the previous loser | blood-moon: 2385; chaotic-battlefield: 2430; heavy-fog: 2467; knights-kingdom: 2405; wind-festival: 2376 |
| The chooser wins the duel | 46.7% [45.4, 48.0] (n = 12063) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.80, sd 4.69; max 54 |
| Loser's power | mean 31.88, sd 4.13 |
| Margin | mean 4.91, sd 3.79; max 27 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 38 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 53.1% [52.5, 53.7] (n = 19796) |
| strength MODERATE | 44.6% [43.7, 45.6] (n = 11950) |
| strength STRONG | 55.5% [48.5, 62.2] (n = 366) |
| strength EXCEPTIONAL | 100.0% [78.5, 100.0] (n = 14) |
| stat total 16 | 100.0% [78.5, 100.0] (n = 14) |
| stat total 17 | 51.0% [32.6, 69.2] (n = 49) |
| stat total 18 | 56.2% [48.8, 63.3] (n = 317) |
| stat total 19 | 49.1% [46.9, 51.2] (n = 3333) |
| stat total 20 | 42.9% [41.7, 44.2] (n = 8617) |
| stat total 21 | 53.6% [52.9, 54.2] (n = 18156) |
| stat total 22 | 48.0% [44.8, 51.1] (n = 1640) |
| submitted stance ATTACK | 44.7% [44.1, 45.4] (n = 18022) |
| submitted stance DEFENSE | 63.2% [62.0, 64.4] (n = 8995) |
| submitted stance SPEED | 45.4% [43.7, 47.2] (n = 5109) |
| Own ability decisive (all fighters) | 8.3% [7.9, 8.7] (n = 32112) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 12 | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [30.0, 90.3] (n = 12) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 6 | 2 | 100.0% [34.2, 100.0] (n = 2) | 66.7% [20.8, 93.9] (n = 6) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 4 | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 8 | 2 | 100.0% [34.2, 100.0] (n = 2) | 87.5% [55.6, 97.5] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 50.0% [9.4, 90.6] (n = 2) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 34 | 12 | 83.3% [43.6, 97.0] (n = 12) | 52.9% [31.0, 73.8] (n = 34) | 100.0% [75.8, 100.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 116 | 53 | 81.1% [62.7, 91.7] (n = 53) | 64.7% [51.9, 75.6] (n = 116) | 96.2% [81.4, 99.3] (n = 53) | 30.2% [16.2, 49.2] (n = 53) |  |
| mage_storm_caller | Mage | STRONG | 18 | 132 | 36 | 80.6% [58.8, 92.3] (n = 36) | 64.4% [53.0, 74.4] (n = 132) | 100.0% [90.4, 100.0] (n = 36) | 66.7% [45.2, 82.9] (n = 36) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 320 | 156 | 79.5% [69.3, 87.0] (n = 156) | 67.8% [60.4, 74.4] (n = 320) | 57.7% [46.7, 68.0] (n = 156) | 15.4% [9.0, 25.0] (n = 156) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 282 | 131 | 79.4% [68.8, 87.1] (n = 131) | 62.4% [54.5, 69.7] (n = 282) | 93.9% [85.3, 97.6] (n = 131) | 19.1% [11.7, 29.5] (n = 131) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1378 | 1145 | 69.2% [65.3, 72.8] (n = 1145) | 47.7% [44.3, 51.0] (n = 1378) | 100.0% [99.7, 100.0] (n = 1145) | 15.9% [13.1, 19.0] (n = 1135) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1144 | 1031 | 67.8% [63.8, 71.6] (n = 1031) | 59.8% [56.0, 63.5] (n = 1144) | 13.9% [11.2, 17.1] (n = 1031) | 4.2% [2.8, 6.2] (n = 1031) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 534 | 269 | 67.3% [59.0, 74.6] (n = 269) | 51.5% [45.7, 57.2] (n = 534) | 94.1% [88.7, 97.0] (n = 269) | 52.8% [44.4, 61.0] (n = 269) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1166 | 1091 | 66.7% [62.8, 70.4] (n = 1091) | 62.8% [59.1, 66.3] (n = 1166) | 16.5% [13.6, 19.9] (n = 1091) | 4.4% [3.0, 6.5] (n = 1091) | high |
| knight_iron_charger | Knight | WEAK | 21 | 1174 | 1093 | 65.9% [62.0, 69.6] (n = 1093) | 60.1% [56.5, 63.5] (n = 1174) | 19.4% [16.2, 23.0] (n = 1093) | 2.8% [1.8, 4.5] (n = 1093) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1102 | 1102 | 63.4% [59.5, 67.2] (n = 1102) | 58.3% [54.4, 62.0] (n = 1102) | 89.8% [86.9, 92.1] (n = 1102) | 15.2% [12.5, 18.3] (n = 1102) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 318 | 289 | 60.6% [52.4, 68.2] (n = 289) | 62.9% [55.5, 69.7] (n = 318) | 98.6% [95.1, 99.6] (n = 289) | 10.5% [6.5, 16.4] (n = 287) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 1126 | 1126 | 58.1% [54.2, 61.8] (n = 1126) | 56.8% [53.1, 60.5] (n = 1126) | 43.3% [39.2, 47.6] (n = 1126) | 8.9% [6.8, 11.5] (n = 1126) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 1178 | 1176 | 56.6% [52.9, 60.3] (n = 1176) | 54.1% [50.4, 57.7] (n = 1178) | 44.7% [40.8, 48.7] (n = 1176) | 9.4% [7.4, 12.0] (n = 1176) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 504 | 475 | 55.4% [49.2, 61.4] (n = 475) | 45.2% [39.5, 51.1] (n = 504) | 26.9% [21.7, 32.9] (n = 475) | 5.7% [3.4, 9.4] (n = 475) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 118 | 29 | 55.2% [31.8, 76.5] (n = 29) | 51.7% [39.3, 63.9] (n = 118) | 89.7% [67.5, 97.3] (n = 29) | 37.9% [18.5, 62.3] (n = 29) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 1124 | 1057 | 54.5% [50.5, 58.5] (n = 1057) | 53.9% [50.2, 57.6] (n = 1124) | 47.7% [43.4, 52.0] (n = 1057) | 13.7% [11.1, 16.9] (n = 1057) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1176 | 777 | 54.4% [49.7, 59.1] (n = 777) | 52.8% [49.2, 56.4] (n = 1176) | 71.6% [66.8, 75.9] (n = 777) | 13.9% [10.9, 17.5] (n = 777) |  |
| mage_chronomancer | Mage | STRONG | 17 | 30 | 13 | 53.8% [22.3, 82.5] (n = 13) | 50.0% [28.0, 72.0] (n = 30) | 100.0% [77.2, 100.0] (n = 13) | 38.5% [13.2, 71.9] (n = 13) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 1178 | 1056 | 53.4% [49.4, 57.4] (n = 1056) | 52.5% [48.8, 56.1] (n = 1178) | 100.0% [99.6, 100.0] (n = 1056) | 9.8% [7.7, 12.5] (n = 1056) |  |
| mage_alchemist | Mage | STRONG | 18 | 86 | 30 | 53.3% [30.4, 74.9] (n = 30) | 51.2% [37.1, 65.1] (n = 86) | 100.0% [88.6, 100.0] (n = 30) | 33.3% [15.3, 58.1] (n = 30) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 1186 | 1087 | 53.1% [49.0, 57.1] (n = 1087) | 55.7% [52.1, 59.3] (n = 1186) | 11.8% [9.4, 14.7] (n = 1087) | 2.0% [1.1, 3.5] (n = 1087) |  |
| mage_star_sage | Mage | MODERATE | 20 | 1538 | 1255 | 52.2% [48.4, 56.0] (n = 1255) | 42.9% [39.8, 46.1] (n = 1538) | 48.5% [44.7, 52.4] (n = 1255) | 18.0% [15.3, 21.1] (n = 1255) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 1090 | 987 | 51.9% [47.7, 56.0] (n = 987) | 52.3% [48.4, 56.1] (n = 1090) | 21.9% [18.4, 25.8] (n = 987) | 6.1% [4.3, 8.5] (n = 987) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 332 | 148 | 51.4% [40.2, 62.4] (n = 148) | 60.8% [53.4, 67.8] (n = 332) | 0.0% [0.0, 2.5] (n = 148) | 0.0% [0.0, 2.5] (n = 148) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1152 | 1044 | 50.9% [46.8, 54.9] (n = 1044) | 57.7% [54.1, 61.2] (n = 1152) | 39.1% [35.0, 43.3] (n = 1044) | 8.3% [6.3, 10.9] (n = 1044) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 524 | 254 | 48.8% [40.5, 57.3] (n = 254) | 44.7% [38.9, 50.5] (n = 524) | 98.4% [94.4, 99.6] (n = 254) | 12.2% [7.6, 19.0] (n = 254) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 1644 | 1640 | 48.0% [44.8, 51.1] (n = 1640) | 55.5% [52.5, 58.4] (n = 1644) | 20.5% [17.8, 23.4] (n = 1640) | 2.3% [1.5, 3.5] (n = 1640) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1162 | 1082 | 47.3% [43.2, 51.4] (n = 1082) | 54.2% [50.4, 58.0] (n = 1162) | 16.1% [13.2, 19.5] (n = 1082) | 2.9% [1.8, 4.6] (n = 1082) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1228 | 1226 | 46.6% [42.9, 50.3] (n = 1226) | 56.0% [52.4, 59.6] (n = 1228) | 33.6% [29.9, 37.5] (n = 1226) | 6.4% [4.7, 8.5] (n = 1226) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 124 | 37 | 45.9% [26.3, 67.0] (n = 37) | 43.5% [32.1, 55.7] (n = 124) | 94.6% [74.8, 99.0] (n = 37) | 16.2% [5.7, 38.3] (n = 37) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 128 | 70 | 45.7% [30.5, 61.8] (n = 70) | 53.9% [41.9, 65.5] (n = 128) | 35.7% [22.2, 52.0] (n = 70) | 25.7% [14.2, 42.1] (n = 70) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1160 | 1046 | 45.3% [41.2, 49.5] (n = 1046) | 51.7% [48.0, 55.4] (n = 1160) | 37.8% [33.6, 42.1] (n = 1046) | 8.1% [6.1, 10.8] (n = 1046) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 1452 | 763 | 44.8% [40.1, 49.6] (n = 763) | 41.9% [38.7, 45.1] (n = 1452) | 96.1% [93.7, 97.6] (n = 763) | 20.3% [16.7, 24.5] (n = 763) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 334 | 164 | 44.5% [34.4, 55.1] (n = 164) | 57.5% [50.1, 64.6] (n = 334) | 87.8% [79.0, 93.2] (n = 164) | 9.1% [4.8, 16.7] (n = 164) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 554 | 290 | 43.8% [36.2, 51.7] (n = 290) | 41.3% [35.9, 47.0] (n = 554) | 50.0% [42.2, 57.8] (n = 290) | 16.9% [11.8, 23.7] (n = 290) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1220 | 1139 | 43.6% [39.7, 47.7] (n = 1139) | 52.4% [48.7, 56.0] (n = 1220) | 14.8% [12.1, 18.0] (n = 1139) | 2.6% [1.6, 4.3] (n = 1139) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 522 | 410 | 42.0% [35.4, 48.8] (n = 410) | 38.1% [32.6, 43.9] (n = 522) | 38.5% [32.1, 45.4] (n = 410) | 10.7% [7.2, 15.6] (n = 410) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 1412 | 1195 | 40.9% [37.2, 44.8] (n = 1195) | 41.9% [38.7, 45.3] (n = 1412) | 28.0% [24.5, 31.8] (n = 1195) | 5.4% [3.9, 7.6] (n = 1195) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 128 | 62 | 40.3% [25.3, 57.4] (n = 62) | 39.8% [28.8, 52.0] (n = 128) | 61.3% [43.8, 76.3] (n = 62) | 6.5% [1.8, 20.7] (n = 62) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 280 | 118 | 37.3% [26.6, 49.4] (n = 118) | 47.9% [40.0, 55.8] (n = 280) | 10.2% [4.9, 20.0] (n = 118) | 4.2% [1.6, 10.9] (n = 118) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 1412 | 1146 | 36.0% [32.4, 39.9] (n = 1146) | 38.8% [35.6, 42.1] (n = 1412) | 15.2% [12.5, 18.3] (n = 1146) | 6.2% [4.5, 8.5] (n = 1146) | low |
| pirate_storm_captain | Pirate | MODERATE | 20 | 1384 | 1105 | 34.2% [30.4, 38.2] (n = 1105) | 38.6% [35.4, 41.9] (n = 1384) | 17.4% [14.4, 20.8] (n = 1105) | 3.0% [1.9, 4.7] (n = 1105) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 1368 | 746 | 34.2% [29.8, 38.9] (n = 746) | 36.3% [33.1, 39.7] (n = 1368) | 0.0% [0.0, 0.5] (n = 746) | 0.0% [0.0, 0.5] (n = 746) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 580 | 214 | 34.1% [26.3, 42.9] (n = 214) | 38.4% [33.3, 43.9] (n = 580) | 0.0% [0.0, 1.8] (n = 214) | 0.0% [0.0, 1.8] (n = 214) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 18 | 12 | 33.3% [9.7, 70.0] (n = 12) | 33.3% [12.1, 64.6] (n = 18) | 100.0% [75.8, 100.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 28 | 12 | 33.3% [9.7, 70.0] (n = 12) | 35.7% [16.3, 61.2] (n = 28) | 83.3% [43.6, 97.0] (n = 12) | 33.3% [9.7, 70.0] (n = 12) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 534 | 189 | 32.3% [24.3, 41.4] (n = 189) | 40.1% [34.7, 45.7] (n = 534) | 8.5% [4.4, 15.6] (n = 189) | 2.6% [0.9, 7.8] (n = 189) | low |
| mage_ley_walker | Mage | WEAK | 21 | 1134 | 1036 | 31.2% [27.4, 35.2] (n = 1036) | 50.2% [46.4, 53.9] (n = 1134) | 41.6% [37.4, 45.9] (n = 1036) | 8.7% [6.6, 11.4] (n = 1036) | low |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 1508 | 1262 | 29.6% [26.2, 33.3] (n = 1262) | 39.1% [36.1, 42.2] (n = 1508) | 10.1% [8.0, 12.8] (n = 1262) | 1.7% [0.9, 2.9] (n = 1262) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 288 | 115 | 17.4% [10.1, 28.2] (n = 115) | 43.8% [36.2, 51.6] (n = 288) | 100.0% [96.8, 100.0] (n = 115) | 7.1% [2.8, 16.9] (n = 113) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 320 | 111 | 16.2% [9.0, 27.4] (n = 111) | 40.9% [33.9, 48.4] (n = 320) | 0.0% [0.0, 3.3] (n = 111) | 0.0% [0.0, 3.3] (n = 111) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1618 | 53.6% [50.4, 56.8] (n = 1618) | 22.8% [20.1, 25.7] (n = 1618) |
| flame-blade | universal | 3158 | 49.0% [46.9, 51.1] (n = 3158) | 29.0% [27.0, 31.1] (n = 3158) |
| iron-fortress | universal | 3236 | 48.9% [46.8, 50.9] (n = 3236) | 24.7% [22.8, 26.8] (n = 3236) |
| knight-aegis | Knight | 10 | 60.0% [23.1, 88.2] (n = 10) | 20.0% [3.6, 62.5] (n = 10) |
| knight-hold-the-line | Knight | 16 | 87.5% [52.9, 97.8] (n = 16) | 37.5% [13.7, 69.4] (n = 16) |
| knight-rally-banner | Knight | 14 | 100.0% [78.5, 100.0] (n = 14) | 57.1% [25.0, 84.2] (n = 14) |
| lightning-dash | universal | 1556 | 58.8% [55.5, 62.0] (n = 1556) | 28.7% [25.7, 31.9] (n = 1556) |
| mage-arcane-surge | Mage | 8 | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |
| mage-counterspell | Mage | 12 | 83.3% [43.6, 97.0] (n = 12) | 33.3% [9.7, 70.0] (n = 12) |
| mage-transmutation | Mage | 12 | 66.7% [30.0, 90.3] (n = 12) | 33.3% [9.7, 70.0] (n = 12) |
| mirror-curse | universal | 1620 | 40.1% [37.0, 43.4] (n = 1620) | 17.2% [14.7, 19.9] (n = 1620) |
| ninja-assassins-mark | Ninja | 20 | 60.0% [31.3, 83.2] (n = 20) | 10.0% [1.8, 40.4] (n = 20) |
| ninja-shadow-feint | Ninja | 22 | 90.9% [62.3, 98.4] (n = 22) | 45.5% [21.3, 72.0] (n = 22) |
| ninja-smoke-screen | Ninja | 18 | 66.7% [35.4, 87.9] (n = 18) | 22.2% [6.3, 54.7] (n = 18) |
| pirate-broadside | Pirate | 16 | 50.0% [21.5, 78.5] (n = 16) | 12.5% [2.2, 47.1] (n = 16) |
| pirate-plunder | Pirate | 16 | 100.0% [80.6, 100.0] (n = 16) | 25.0% [7.1, 59.1] (n = 16) |
| pirate-victory-rum | Pirate | 12 | 100.0% [75.8, 100.0] (n = 12) | 66.7% [30.0, 90.3] (n = 12) |
| spell-shield | universal | 1584 | 41.3% [38.1, 44.6] (n = 1584) | 12.2% [10.1, 14.6] (n = 1580) |
| time-snare | universal | 1468 | 53.7% [50.4, 57.1] (n = 1468) | 22.5% [19.7, 25.6] (n = 1468) |
| weakening-curse | universal | 1584 | 54.0% [50.7, 57.2] (n = 1584) | 26.5% [23.6, 29.5] (n = 1584) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16209 |
| Duels per set | 3: 1152 (28.8%); 4: 1487 (37.2%); 5: 1361 (34.0%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.1% [49.9, 50.3] (n = 16209) |
| Initial marker holder wins the set | 50.5% [50.1, 50.9] (n = 4000) |
| Marker holder wins a duel | 51.2% [51.0, 51.5] (n = 16209) |
| Tie-breaks | FINAL_SPEED: 874 (5.4%); NONE: 14957 (92.3%); PRIORITY_MARKER: 378 (2.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 9508 | 7744 | 62.1% [60.8, 63.4] (n = 7744) |
| Mage | 29634 | 9716 | 7828 | 45.6% [44.3, 46.9] (n = 7828) |
| Ninja | 30898 | 10646 | 8684 | 44.3% [43.0, 45.6] (n = 8684) |
| Pirate | 29750 | 10130 | 8162 | 48.8% [47.5, 50.1] (n = 8162) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 8 | 25.0% [4.6, 69.9] (n = 8) |
| 2+2+1 | 666 | 25.5% [21.4, 30.2] (n = 666) |
| 3+1+1 | 594 | 28.5% [23.9, 33.5] (n = 594) |
| 3+2 | 2674 | 47.5% [45.4, 49.7] (n = 2674) |
| 4+1 | 2086 | 43.4% [40.8, 46.0] (n = 2086) |
| 5 | 1972 | 75.2% [72.8, 77.5] (n = 1972) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4660 |
| partnership qualifies | 1856 |
| two factions with two fighters, not partners | 1484 |

| Deck archetype | Set win rate |
|---|---|
| duo | 68.3% [65.4, 71.1] (n = 1546) |
| pair-duo | 59.6% [56.6, 62.5] (n = 1646) |
| quad | 42.5% [39.6, 45.4] (n = 1670) |
| random | 44.8% [41.7, 48.0] (n = 1512) |
| ready | 35.4% [32.6, 38.4] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32418 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 5207 | 16.1% | 5207 | 0 | 0 | 39.6% [38.0, 41.3] (n = 5207) |
| tier II | 17576 | 54.2% | 17576 | 0 | 0 | 49.3% [48.6, 50.0] (n = 17576) |
| tier III | 7938 | 24.5% | 7938 | 0 | 0 | 62.6% [61.2, 63.9] (n = 7938) |
| partnership | 7382 | 22.8% | 7382 | 0 | 0 | 51.5% [50.0, 52.9] (n = 7382) |
| pair same-faction | 8859 | 27.3% | 8859 | 0 | 0 | 50.4% [49.9, 50.9] (n = 8859) |
| pair cross-faction | 2252 | 6.9% | 2252 | 0 | 0 | 44.5% [42.0, 47.0] (n = 2252) |
| chain 1-faction | 10862 | 33.5% | 10862 | 0 | 0 | 56.5% [55.8, 57.1] (n = 10862) |
| chain 2-faction | 220 | 0.7% | 220 | 0 | 0 | 46.4% [37.5, 55.5] (n = 220) |
| chain 3-faction | 41 | 0.1% | 41 | 0 | 0 | 46.3% [28.9, 64.7] (n = 41) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11111 / 11123 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 261 (2.3%); pair same-faction: 10862 (97.7%) |
| Most selected synergies | ninja-pack-ii (4906), pirate-crew-ii (4243), knight-guard-ii (4231), mage-circle-ii (4196), hundred-shadows (2898), full-broadside (2772), grand-ritual (2683), unbroken-line (2509) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1078 (3.3%); 1: 7869 (24.3%); 2: 17945 (55.4%); 3: 5526 (17.0%) |
| Duel win rate with 0 synergies | 24.0% [21.2, 27.1] (n = 1078) |
| Duel win rate with 1 synergies | 44.5% [43.6, 45.4] (n = 7869) |
| Duel win rate with 2 synergies | 53.7% [53.1, 54.2] (n = 17945) |
| Duel win rate with 3 synergies | 51.0% [49.4, 52.6] (n = 5526) |
| Applied effects on a fighter | mean 3.58, sd 1.39 |
| Own sources with an applied effect | mean 2.66, sd 1.09 |
| Own synergies decided the duel (winner flips without them) | 36.2% [35.7, 36.7] (n = 31340) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 77; magic card: 38; own ability: 77; own magic: 38 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 245 (1.5%); no counter: 7476 (46.1%); one side's counter bonus applied: 8488 (52.4%) |
| The sole counter bonus wins the duel | 80.0% [78.8, 81.1] (n = 8488) |
| Counter cycle | normal: 16209 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 36.4% [36.1, 36.7] (n = 32418) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11802) |
| Own magic decided the duel | 21.9% [21.0, 22.8] (n = 11764) |
| Suppressed committed magic | armor-shatter: 92; flame-blade: 200; iron-fortress: 150; knight-aegis: 24; knight-hold-the-line: 15; knight-rally-banner: 20; lightning-dash: 89; mage-arcane-surge: 25; mage-counterspell: 19; mage-transmutation: 13; mirror-curse: 68; ninja-assassins-mark: 30; ninja-shadow-feint: 18; ninja-smoke-screen: 2; pirate-broadside: 21; pirate-plunder: 19; pirate-victory-rum: 23; spell-shield: 66; time-snare: 71; weakening-curse: 75 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 885 | 40.9% [36.7, 45.2] (n = 885) |
| flame-blade | 2388 | 49.2% [46.7, 51.6] (n = 2388) |
| iron-fortress | 1652 | 45.5% [42.5, 48.5] (n = 1652) |
| knight-aegis | 190 | 64.7% [55.1, 73.3] (n = 190) |
| knight-hold-the-line | 194 | 64.9% [55.6, 73.3] (n = 194) |
| knight-rally-banner | 238 | 90.3% [84.2, 94.3] (n = 238) |
| lightning-dash | 841 | 46.5% [42.0, 51.0] (n = 841) |
| mage-arcane-surge | 229 | 75.5% [67.2, 82.3] (n = 229) |
| mage-counterspell | 218 | 82.6% [74.6, 88.4] (n = 218) |
| mage-transmutation | 235 | 58.3% [49.6, 66.5] (n = 235) |
| mirror-curse | 890 | 39.1% [35.0, 43.4] (n = 890) |
| ninja-assassins-mark | 256 | 44.5% [36.3, 53.1] (n = 256) |
| ninja-shadow-feint | 216 | 60.6% [51.4, 69.2] (n = 216) |
| ninja-smoke-screen | 194 | 59.8% [50.2, 68.7] (n = 194) |
| pirate-broadside | 258 | 50.8% [42.4, 59.1] (n = 258) |
| pirate-plunder | 256 | 74.2% [66.3, 80.8] (n = 256) |
| pirate-victory-rum | 264 | 65.9% [57.7, 73.2] (n = 264) |
| spell-shield | 790 | 36.6% [32.2, 41.2] (n = 790) |
| time-snare | 760 | 43.4% [38.8, 48.2] (n = 760) |
| weakening-curse | 848 | 52.5% [47.9, 57.0] (n = 848) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3309 (20.4%); chaotic-battlefield: 3239 (20.0%); heavy-fog: 3176 (19.6%); knights-kingdom: 3211 (19.8%); wind-festival: 3274 (20.2%) |
| Chosen by the previous loser | blood-moon: 2433; chaotic-battlefield: 2455; heavy-fog: 2398; knights-kingdom: 2465; wind-festival: 2458 |
| The chooser wins the duel | 48.2% [47.0, 49.4] (n = 12209) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 38.65, sd 5.47; max 67 |
| Loser's power | mean 33.67, sd 4.56 |
| Margin | mean 4.99, sd 4.20; max 29 |
| Final power quantiles (10/25/50/75/90%) | 30 / 32 / 36 / 39 / 43 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.9% [50.1, 51.7] (n = 14035) |
| strength MODERATE | 46.9% [46.1, 47.8] (n = 14410) |
| strength STRONG | 58.2% [55.9, 60.5] (n = 3009) |
| strength EXCEPTIONAL | 57.5% [53.2, 61.6] (n = 964) |
| stat total 15 | 60.4% [54.3, 66.2] (n = 500) |
| stat total 16 | 54.3% [48.1, 60.4] (n = 464) |
| stat total 17 | 46.4% [41.2, 51.7] (n = 642) |
| stat total 18 | 61.4% [58.8, 64.0] (n = 2367) |
| stat total 19 | 49.2% [47.8, 50.6] (n = 6629) |
| stat total 20 | 45.0% [43.6, 46.4] (n = 7781) |
| stat total 21 | 51.0% [50.1, 51.9] (n = 13027) |
| stat total 22 | 48.9% [44.8, 53.0] (n = 1008) |
| submitted stance ATTACK | 45.1% [44.5, 45.8] (n = 19139) |
| submitted stance DEFENSE | 66.1% [64.8, 67.3] (n = 8318) |
| submitted stance SPEED | 41.9% [40.1, 43.7] (n = 4961) |
| Own ability decisive (all fighters) | 13.5% [13.1, 14.0] (n = 32341) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 160 | 92 | 82.6% [69.9, 90.7] (n = 92) | 73.1% [62.9, 81.3] (n = 160) | 100.0% [96.0, 100.0] (n = 92) | 47.8% [34.5, 61.5] (n = 92) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 466 | 362 | 82.6% [76.6, 87.3] (n = 362) | 63.7% [57.5, 69.5] (n = 466) | 97.0% [93.4, 98.6] (n = 362) | 20.7% [15.6, 27.0] (n = 362) | high |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 188 | 99 | 77.8% [64.5, 87.1] (n = 99) | 77.1% [68.0, 84.2] (n = 188) | 93.9% [83.6, 97.9] (n = 99) | 49.5% [36.1, 63.0] (n = 97) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 490 | 312 | 76.9% [69.9, 82.7] (n = 312) | 52.7% [46.7, 58.6] (n = 490) | 96.8% [92.7, 98.6] (n = 312) | 49.7% [42.1, 57.3] (n = 312) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 414 | 285 | 76.1% [68.6, 82.3] (n = 285) | 68.1% [61.7, 73.9] (n = 414) | 62.8% [54.6, 70.3] (n = 285) | 15.2% [10.3, 21.8] (n = 277) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 224 | 132 | 75.8% [64.4, 84.3] (n = 132) | 62.1% [53.1, 70.2] (n = 224) | 100.0% [97.2, 100.0] (n = 132) | 60.6% [48.7, 71.3] (n = 132) | high |
| mage_storm_caller | Mage | STRONG | 18 | 472 | 377 | 75.3% [68.7, 80.9] (n = 377) | 49.2% [43.1, 55.3] (n = 472) | 97.9% [94.7, 99.2] (n = 377) | 46.2% [39.3, 53.2] (n = 377) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 656 | 594 | 73.9% [68.7, 78.5] (n = 594) | 56.7% [51.6, 61.7] (n = 656) | 75.1% [69.8, 79.7] (n = 594) | 23.2% [18.8, 28.3] (n = 594) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 258 | 155 | 72.9% [62.1, 81.5] (n = 155) | 70.5% [62.6, 77.4] (n = 258) | 97.4% [91.1, 99.3] (n = 155) | 38.7% [29.1, 49.3] (n = 155) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1164 | 965 | 72.6% [68.6, 76.3] (n = 965) | 54.3% [50.5, 58.0] (n = 1164) | 96.7% [94.7, 98.0] (n = 965) | 19.1% [15.9, 22.7] (n = 949) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 418 | 374 | 71.1% [64.5, 76.9] (n = 374) | 68.7% [62.4, 74.3] (n = 418) | 99.5% [97.0, 99.9] (n = 374) | 18.4% [13.7, 24.3] (n = 364) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 876 | 771 | 69.6% [65.0, 73.9] (n = 771) | 61.6% [57.3, 65.8] (n = 876) | 13.5% [10.4, 17.3] (n = 771) | 3.9% [2.4, 6.3] (n = 771) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 386 | 319 | 68.7% [61.4, 75.1] (n = 319) | 54.7% [47.9, 61.3] (n = 386) | 89.3% [83.6, 93.2] (n = 319) | 26.6% [20.6, 33.7] (n = 319) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 394 | 267 | 64.8% [56.6, 72.2] (n = 267) | 66.8% [60.2, 72.7] (n = 394) | 40.8% [33.0, 49.1] (n = 267) | 13.9% [9.2, 20.4] (n = 267) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 882 | 750 | 64.7% [59.9, 69.1] (n = 750) | 64.5% [60.3, 68.5] (n = 882) | 13.5% [10.4, 17.2] (n = 750) | 3.1% [1.8, 5.2] (n = 750) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 746 | 570 | 63.2% [57.6, 68.4] (n = 570) | 44.1% [39.5, 48.8] (n = 746) | 90.5% [86.6, 93.4] (n = 570) | 51.8% [46.1, 57.5] (n = 556) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 872 | 778 | 61.6% [56.9, 66.1] (n = 778) | 51.8% [47.5, 56.2] (n = 872) | 49.0% [43.9, 54.0] (n = 778) | 13.5% [10.5, 17.2] (n = 778) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 862 | 796 | 61.6% [56.9, 66.0] (n = 796) | 58.1% [53.7, 62.4] (n = 862) | 89.7% [86.3, 92.3] (n = 796) | 13.9% [11.0, 17.5] (n = 796) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 894 | 748 | 59.9% [55.0, 64.6] (n = 748) | 54.5% [50.1, 58.7] (n = 894) | 16.2% [12.8, 20.3] (n = 748) | 4.7% [3.0, 7.3] (n = 746) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 896 | 774 | 58.8% [53.9, 63.5] (n = 774) | 54.8% [50.4, 59.1] (n = 896) | 98.2% [96.3, 99.1] (n = 774) | 15.1% [12.1, 18.8] (n = 774) |  |
| knight_iron_charger | Knight | WEAK | 21 | 906 | 790 | 58.5% [53.7, 63.1] (n = 790) | 62.3% [58.1, 66.3] (n = 906) | 8.0% [5.7, 11.0] (n = 790) | 0.3% [0.0, 1.4] (n = 790) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 208 | 131 | 58.0% [46.0, 69.1] (n = 131) | 52.9% [43.5, 62.0] (n = 208) | 100.0% [97.2, 100.0] (n = 131) | 33.6% [23.4, 45.5] (n = 131) |  |
| mage_chronomancer | Mage | STRONG | 17 | 234 | 162 | 56.8% [46.1, 66.9] (n = 162) | 47.9% [39.2, 56.6] (n = 234) | 98.8% [93.3, 99.8] (n = 162) | 27.8% [19.4, 38.1] (n = 162) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 190 | 134 | 56.0% [44.5, 66.8] (n = 134) | 55.3% [45.6, 64.5] (n = 190) | 100.0% [97.2, 100.0] (n = 134) | 21.6% [13.6, 32.7] (n = 134) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 446 | 287 | 55.4% [47.3, 63.2] (n = 287) | 39.7% [33.6, 46.1] (n = 446) | 93.7% [88.7, 96.6] (n = 287) | 33.3% [26.3, 41.2] (n = 285) |  |
| mage_alchemist | Mage | STRONG | 18 | 294 | 192 | 54.7% [44.9, 64.1] (n = 192) | 49.0% [41.5, 56.5] (n = 294) | 100.0% [98.0, 100.0] (n = 192) | 26.0% [18.5, 35.4] (n = 192) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 528 | 428 | 53.7% [47.1, 60.2] (n = 428) | 48.3% [42.6, 54.1] (n = 528) | 54.4% [47.8, 60.9] (n = 428) | 20.8% [16.0, 26.6] (n = 428) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 1178 | 908 | 52.2% [47.9, 56.5] (n = 908) | 42.8% [39.2, 46.4] (n = 1178) | 92.1% [89.2, 94.2] (n = 908) | 35.1% [30.9, 39.6] (n = 908) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 1202 | 969 | 51.6% [47.3, 55.8] (n = 969) | 44.2% [40.6, 47.8] (n = 1202) | 69.6% [65.3, 73.5] (n = 969) | 20.1% [16.8, 23.9] (n = 969) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 930 | 817 | 51.2% [46.5, 55.8] (n = 817) | 48.2% [44.0, 52.4] (n = 930) | 13.1% [10.1, 16.8] (n = 817) | 3.3% [2.0, 5.5] (n = 817) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 850 | 715 | 50.9% [45.8, 56.0] (n = 715) | 54.4% [49.9, 58.7] (n = 850) | 19.0% [15.3, 23.4] (n = 715) | 8.0% [5.6, 11.2] (n = 715) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 1134 | 1008 | 48.9% [44.8, 53.0] (n = 1008) | 44.9% [41.3, 48.6] (n = 1134) | 14.3% [11.4, 17.7] (n = 1008) | 1.2% [0.5, 2.6] (n = 1008) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 786 | 578 | 48.8% [43.3, 54.3] (n = 578) | 38.5% [34.2, 43.1] (n = 786) | 63.8% [58.1, 69.2] (n = 578) | 17.8% [13.9, 22.4] (n = 574) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 182 | 101 | 47.5% [34.5, 60.9] (n = 101) | 50.5% [40.7, 60.4] (n = 182) | 80.2% [67.3, 88.9] (n = 101) | 40.4% [28.0, 54.2] (n = 99) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 848 | 753 | 47.0% [42.2, 51.9] (n = 753) | 59.7% [55.3, 63.9] (n = 848) | 39.3% [34.4, 44.4] (n = 753) | 12.0% [9.2, 15.4] (n = 753) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 756 | 577 | 46.3% [40.7, 51.9] (n = 577) | 47.8% [43.1, 52.5] (n = 756) | 37.1% [31.8, 42.7] (n = 577) | 13.7% [10.3, 18.0] (n = 577) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 412 | 326 | 46.0% [38.6, 53.6] (n = 326) | 54.9% [48.3, 61.2] (n = 412) | 20.2% [14.6, 27.4] (n = 326) | 4.9% [2.5, 9.4] (n = 326) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 892 | 749 | 45.7% [40.8, 50.6] (n = 749) | 53.9% [49.5, 58.3] (n = 892) | 14.2% [11.0, 18.1] (n = 749) | 3.5% [2.0, 5.9] (n = 749) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 864 | 692 | 44.2% [39.3, 49.3] (n = 692) | 47.9% [43.6, 52.2] (n = 864) | 60.1% [54.8, 65.2] (n = 692) | 13.0% [9.9, 16.8] (n = 692) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 826 | 692 | 43.1% [38.2, 48.1] (n = 692) | 51.0% [46.6, 55.4] (n = 826) | 21.5% [17.6, 26.1] (n = 692) | 2.5% [1.3, 4.6] (n = 692) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 1184 | 958 | 42.2% [38.0, 46.5] (n = 958) | 48.5% [44.8, 52.2] (n = 1184) | 70.0% [65.8, 74.0] (n = 958) | 15.9% [12.9, 19.3] (n = 958) |  |
| mage_battle_mage | Mage | WEAK | 21 | 958 | 813 | 42.1% [37.5, 46.8] (n = 813) | 48.6% [44.5, 52.8] (n = 958) | 13.3% [10.4, 16.9] (n = 813) | 1.5% [0.7, 3.2] (n = 813) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 918 | 821 | 41.7% [37.1, 46.3] (n = 821) | 48.3% [44.0, 52.5] (n = 918) | 35.8% [31.3, 40.6] (n = 821) | 9.6% [7.2, 12.7] (n = 821) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 450 | 352 | 41.2% [34.1, 48.7] (n = 352) | 46.2% [40.1, 52.4] (n = 450) | 89.5% [84.1, 93.2] (n = 352) | 13.5% [9.3, 19.2] (n = 349) |  |
| mage_star_sage | Mage | MODERATE | 20 | 1250 | 1081 | 41.1% [37.1, 45.1] (n = 1081) | 42.1% [38.6, 45.6] (n = 1250) | 38.4% [34.5, 42.4] (n = 1081) | 14.5% [11.9, 17.6] (n = 1081) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 918 | 812 | 39.8% [35.3, 44.4] (n = 812) | 49.8% [45.5, 54.1] (n = 918) | 31.2% [26.8, 35.9] (n = 812) | 6.4% [4.5, 9.1] (n = 812) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 694 | 529 | 39.3% [33.6, 45.3] (n = 529) | 51.2% [46.2, 56.1] (n = 694) | 88.5% [84.1, 91.8] (n = 529) | 11.3% [8.1, 15.6] (n = 529) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 768 | 606 | 38.4% [33.4, 43.8] (n = 606) | 40.9% [36.4, 45.5] (n = 768) | 39.6% [34.4, 45.0] (n = 606) | 13.2% [10.0, 17.2] (n = 606) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 250 | 140 | 37.1% [27.2, 48.4] (n = 140) | 48.4% [40.2, 56.7] (n = 250) | 92.1% [83.7, 96.4] (n = 140) | 23.6% [15.5, 34.1] (n = 140) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 202 | 135 | 37.0% [26.5, 49.0] (n = 135) | 42.6% [33.8, 51.8] (n = 202) | 100.0% [97.2, 100.0] (n = 135) | 28.9% [19.5, 40.4] (n = 135) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 1168 | 950 | 36.0% [31.9, 40.3] (n = 950) | 42.7% [39.2, 46.4] (n = 1168) | 7.6% [5.6, 10.2] (n = 950) | 3.2% [1.9, 5.1] (n = 950) | low |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 1224 | 1053 | 35.3% [31.5, 39.4] (n = 1053) | 40.4% [36.9, 44.0] (n = 1224) | 35.6% [31.6, 39.8] (n = 1053) | 9.0% [6.9, 11.7] (n = 1053) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 512 | 409 | 33.5% [27.4, 40.2] (n = 409) | 35.5% [30.2, 41.3] (n = 512) | 58.2% [51.4, 64.7] (n = 409) | 10.5% [7.0, 15.4] (n = 409) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 258 | 167 | 31.1% [22.5, 41.3] (n = 167) | 48.1% [39.9, 56.4] (n = 258) | 98.8% [93.5, 99.8] (n = 167) | 8.4% [4.2, 16.2] (n = 167) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 1164 | 897 | 29.4% [25.5, 33.7] (n = 897) | 39.3% [35.7, 42.9] (n = 1164) | 0.0% [0.0, 0.4] (n = 897) | 0.0% [0.0, 0.4] (n = 897) | low |
| mage_ley_walker | Mage | WEAK | 21 | 894 | 756 | 26.9% [22.7, 31.5] (n = 756) | 45.6% [41.4, 49.9] (n = 894) | 42.6% [37.6, 47.7] (n = 756) | 10.3% [7.7, 13.7] (n = 756) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 234 | 158 | 25.9% [17.6, 36.5] (n = 158) | 44.9% [36.3, 53.7] (n = 234) | 96.2% [89.4, 98.7] (n = 158) | 8.2% [4.0, 16.2] (n = 158) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 746 | 639 | 25.8% [21.5, 30.6] (n = 639) | 38.7% [34.2, 43.5] (n = 746) | 22.7% [18.4, 27.6] (n = 639) | 2.5% [1.3, 4.8] (n = 639) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 424 | 315 | 24.1% [18.2, 31.3] (n = 315) | 46.5% [40.1, 52.9] (n = 424) | 62.9% [55.2, 69.9] (n = 315) | 7.3% [4.3, 12.3] (n = 313) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 400 | 298 | 20.5% [14.8, 27.5] (n = 298) | 45.8% [39.2, 52.4] (n = 400) | 100.0% [98.7, 100.0] (n = 298) | 10.5% [6.5, 16.5] (n = 286) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 885 | 40.9% [36.7, 45.2] (n = 885) | 17.4% [14.3, 21.1] (n = 885) |
| flame-blade | universal | 2388 | 49.2% [46.7, 51.6] (n = 2388) | 23.6% [21.4, 25.9] (n = 2388) |
| iron-fortress | universal | 1652 | 45.5% [42.5, 48.5] (n = 1652) | 20.6% [18.1, 23.3] (n = 1652) |
| knight-aegis | Knight | 190 | 64.7% [55.1, 73.3] (n = 190) | 12.5% [7.4, 20.4] (n = 184) |
| knight-hold-the-line | Knight | 194 | 64.9% [55.6, 73.3] (n = 194) | 20.2% [13.6, 29.0] (n = 188) |
| knight-rally-banner | Knight | 238 | 90.3% [84.2, 94.3] (n = 238) | 31.9% [24.4, 40.6] (n = 238) |
| lightning-dash | universal | 841 | 46.5% [42.0, 51.0] (n = 841) | 22.2% [18.5, 26.4] (n = 841) |
| mage-arcane-surge | Mage | 229 | 75.5% [67.2, 82.3] (n = 229) | 33.6% [25.8, 42.4] (n = 229) |
| mage-counterspell | Mage | 218 | 82.6% [74.6, 88.4] (n = 218) | 44.0% [35.3, 53.2] (n = 218) |
| mage-transmutation | Mage | 235 | 58.3% [49.6, 66.5] (n = 235) | 24.3% [17.4, 32.7] (n = 235) |
| mirror-curse | universal | 890 | 39.1% [35.0, 43.4] (n = 890) | 19.4% [16.1, 23.2] (n = 890) |
| ninja-assassins-mark | Ninja | 256 | 44.5% [36.3, 53.1] (n = 256) | 14.1% [9.1, 21.2] (n = 256) |
| ninja-shadow-feint | Ninja | 216 | 60.6% [51.4, 69.2] (n = 216) | 48.1% [39.2, 57.2] (n = 216) |
| ninja-smoke-screen | Ninja | 194 | 59.8% [50.2, 68.7] (n = 194) | 21.6% [14.9, 30.4] (n = 194) |
| pirate-broadside | Pirate | 258 | 50.8% [42.4, 59.1] (n = 258) | 14.7% [9.7, 21.7] (n = 258) |
| pirate-plunder | Pirate | 256 | 74.2% [66.3, 80.8] (n = 256) | 34.0% [26.4, 42.5] (n = 256) |
| pirate-victory-rum | Pirate | 264 | 65.9% [57.7, 73.2] (n = 264) | 28.4% [21.5, 36.5] (n = 264) |
| spell-shield | universal | 790 | 36.6% [32.2, 41.2] (n = 790) | 9.4% [6.9, 12.7] (n = 764) |
| time-snare | universal | 760 | 43.4% [38.8, 48.2] (n = 760) | 17.9% [14.5, 21.8] (n = 760) |
| weakening-curse | universal | 848 | 52.5% [47.9, 57.0] (n = 848) | 23.6% [20.0, 27.7] (n = 848) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 31281 |
| Duels per set | 3: 3075 (38.4%); 4: 2569 (32.1%); 5: 2356 (29.5%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 31281) |
| Initial marker holder wins the set | 50.1% [49.9, 50.2] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 31281) |
| Tie-breaks | FINAL_SPEED: 1332 (4.3%); NONE: 29670 (94.8%); PRIORITY_MARKER: 279 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 19460 | 15583 | 51.7% [50.7, 52.7] (n = 15583) |
| Mage | 59268 | 19542 | 14938 | 46.6% [45.6, 47.6] (n = 14938) |
| Ninja | 61796 | 21198 | 16277 | 51.5% [50.5, 52.4] (n = 16277) |
| Pirate | 59500 | 19800 | 15764 | 50.0% [49.1, 51.0] (n = 15764) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 3048 | 36.7% [34.6, 39.0] (n = 3048) |
| 2+2+1 | 3622 | 43.5% [41.6, 45.5] (n = 3622) |
| 3+1+1 | 1960 | 43.9% [41.0, 46.8] (n = 1960) |
| 3+2 | 5326 | 60.4% [58.9, 61.9] (n = 5326) |
| 4+1 | 1828 | 58.6% [55.6, 61.5] (n = 1828) |
| 5 | 216 | 71.3% [62.2, 79.0] (n = 216) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 7052 |
| partnership qualifies | 3698 |
| two factions with two fighters, not partners | 5250 |

| Deck archetype | Set win rate |
|---|---|
| duo | 70.9% [68.9, 72.8] (n = 3092) |
| pair-duo | 52.9% [50.9, 54.8] (n = 3292) |
| quad | 43.4% [41.4, 45.3] (n = 3340) |
| random | 45.2% [43.2, 47.3] (n = 3024) |
| ready | 38.5% [36.6, 40.5] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 62562 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 24340 | 38.9% | 24340 | 0 | 0 | 49.6% [48.9, 50.4] (n = 24340) |
| tier II | 22629 | 36.2% | 22629 | 0 | 0 | 58.3% [57.5, 59.0] (n = 22629) |
| tier III | 827 | 1.3% | 827 | 0 | 0 | 64.0% [58.7, 68.9] (n = 827) |
| partnership | 13344 | 21.3% | 13344 | 0 | 0 | 61.6% [60.5, 62.7] (n = 13344) |
| pair same-faction | 11300 | 18.1% | 11300 | 0 | 0 | 59.4% [58.3, 60.4] (n = 11300) |
| pair cross-faction | 10258 | 16.4% | 10258 | 0 | 0 | 56.7% [55.5, 57.9] (n = 10258) |
| chain 1-faction | 3019 | 4.8% | 3019 | 0 | 0 | 68.0% [65.8, 70.2] (n = 3019) |
| chain 2-faction | 1336 | 2.1% | 1336 | 0 | 0 | 73.7% [70.3, 76.8] (n = 1336) |
| chain 3-faction | 651 | 1.0% | 651 | 0 | 0 | 57.5% [52.2, 62.5] (n = 651) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21558 / 5006 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1987 (39.7%); pair same-faction: 3019 (60.3%) |
| Most selected synergies | ninja-pack-i (6420), ninja-pack-ii (6321), pirate-crew-i (6091), knight-guard-i (6005), mage-circle-i (5824), pirate-crew-ii (5636), knight-guard-ii (5438), mage-circle-ii (5234) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 10963 (17.5%); 1: 24618 (39.3%); 2: 17857 (28.5%); 3: 9124 (14.6%) |
| Duel win rate with 0 synergies | 33.1% [31.9, 34.2] (n = 10963) |
| Duel win rate with 1 synergies | 45.8% [45.1, 46.5] (n = 24618) |
| Duel win rate with 2 synergies | 58.7% [57.9, 59.5] (n = 17857) |
| Duel win rate with 3 synergies | 64.7% [63.5, 66.0] (n = 9124) |
| Applied effects on a fighter | mean 3.09, sd 1.36 |
| Own sources with an applied effect | mean 2.24, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 20.7% [20.2, 21.1] (n = 51599) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 113; magic card: 84; own ability: 113; own magic: 84 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 946 (3.0%); no counter: 10320 (33.0%); one side's counter bonus applied: 20015 (64.0%) |
| The sole counter bonus wins the duel | 71.8% [70.9, 72.6] (n = 20015) |
| Counter cycle | normal: 31281 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.8% [41.5, 42.1] (n = 62562) |
| Side with magic wins | 62.5% [61.9, 63.0] (n = 26162) |
| Own magic decided the duel | 18.2% [17.6, 18.8] (n = 26078) |
| Suppressed committed magic | armor-shatter: 93; flame-blade: 198; iron-fortress: 226; knight-aegis: 5; knight-hold-the-line: 6; lightning-dash: 101; mage-arcane-surge: 6; mage-counterspell: 6; mage-transmutation: 6; mirror-curse: 129; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 8; pirate-broadside: 6; pirate-plunder: 8; pirate-victory-rum: 4; spell-shield: 116; time-snare: 115; weakening-curse: 110 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2580 | 66.7% [64.2, 69.1] (n = 2580) |
| flame-blade | 4156 | 67.4% [65.5, 69.3] (n = 4156) |
| iron-fortress | 4308 | 67.2% [65.3, 69.0] (n = 4308) |
| knight-aegis | 369 | 33.9% [27.5, 40.9] (n = 369) |
| knight-hold-the-line | 245 | 44.1% [35.8, 52.7] (n = 245) |
| knight-rally-banner | 250 | 52.8% [44.2, 61.2] (n = 250) |
| lightning-dash | 2205 | 73.6% [71.0, 75.9] (n = 2205) |
| mage-arcane-surge | 404 | 50.5% [43.8, 57.2] (n = 404) |
| mage-counterspell | 227 | 44.9% [36.2, 54.0] (n = 227) |
| mage-transmutation | 302 | 33.1% [26.1, 41.0] (n = 302) |
| mirror-curse | 2363 | 53.2% [50.5, 55.9] (n = 2363) |
| ninja-assassins-mark | 430 | 45.8% [39.5, 52.3] (n = 430) |
| ninja-shadow-feint | 264 | 50.4% [42.2, 58.5] (n = 264) |
| ninja-smoke-screen | 236 | 50.4% [41.6, 59.2] (n = 236) |
| pirate-broadside | 264 | 45.8% [37.5, 54.4] (n = 264) |
| pirate-plunder | 349 | 57.9% [50.5, 64.9] (n = 349) |
| pirate-victory-rum | 251 | 49.0% [40.5, 57.6] (n = 251) |
| spell-shield | 2616 | 52.5% [49.8, 55.2] (n = 2616) |
| time-snare | 2103 | 68.8% [66.0, 71.5] (n = 2103) |
| weakening-curse | 2240 | 69.9% [67.3, 72.3] (n = 2240) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6358 (20.3%); chaotic-battlefield: 6219 (19.9%); heavy-fog: 6309 (20.2%); knights-kingdom: 6129 (19.6%); wind-festival: 6266 (20.0%) |
| Chosen by the previous loser | blood-moon: 4606; chaotic-battlefield: 4651; heavy-fog: 4753; knights-kingdom: 4637; wind-festival: 4634 |
| The chooser wins the duel | 43.4% [42.4, 44.3] (n = 23281) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.99, sd 4.83; max 63 |
| Loser's power | mean 29.66, sd 4.51 |
| Margin | mean 6.33, sd 4.73; max 32 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 36 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 63.8% [63.1, 64.4] (n = 27017) |
| strength MODERATE | 42.7% [42.1, 43.4] (n = 25566) |
| strength STRONG | 32.4% [30.8, 34.1] (n = 6630) |
| strength EXCEPTIONAL | 29.2% [27.1, 31.4] (n = 3349) |
| stat total 15 | 24.4% [21.6, 27.5] (n = 1611) |
| stat total 16 | 33.7% [30.6, 36.8] (n = 1738) |
| stat total 17 | 27.5% [24.7, 30.6] (n = 1739) |
| stat total 18 | 34.2% [32.3, 36.1] (n = 4891) |
| stat total 19 | 36.7% [35.5, 37.9] (n = 11430) |
| stat total 20 | 47.6% [46.6, 48.7] (n = 14136) |
| stat total 21 | 63.2% [62.5, 63.9] (n = 24911) |
| stat total 22 | 70.5% [67.7, 73.2] (n = 2106) |
| submitted stance ATTACK | 51.8% [51.2, 52.5] (n = 28175) |
| submitted stance DEFENSE | 57.8% [56.9, 58.6] (n = 19043) |
| submitted stance SPEED | 37.0% [36.0, 38.0] (n = 15344) |
| Own ability decisive (all fighters) | 8.3% [8.0, 8.6] (n = 62449) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| ninja_mist_runner | Ninja | WEAK | 21 | 1690 | 1561 | 76.9% [74.1, 79.6] (n = 1561) | 65.4% [62.4, 68.3] (n = 1690) | 33.8% [30.6, 37.2] (n = 1561) | 6.3% [4.7, 8.3] (n = 1561) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1568 | 1479 | 74.9% [71.8, 77.8] (n = 1479) | 65.9% [62.7, 68.9] (n = 1568) | 88.6% [86.1, 90.7] (n = 1479) | 13.8% [11.5, 16.5] (n = 1479) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 2236 | 2106 | 70.5% [67.7, 73.2] (n = 2106) | 65.9% [63.3, 68.4] (n = 2236) | 34.1% [31.3, 37.1] (n = 2106) | 1.9% [1.2, 2.8] (n = 2106) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1680 | 1452 | 68.0% [64.7, 71.2] (n = 1452) | 66.7% [63.6, 69.6] (n = 1680) | 29.5% [26.3, 32.8] (n = 1452) | 7.5% [5.8, 9.6] (n = 1452) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 1718 | 1593 | 65.6% [62.4, 68.7] (n = 1593) | 62.0% [59.0, 64.9] (n = 1718) | 32.9% [29.7, 36.3] (n = 1593) | 4.1% [2.9, 5.7] (n = 1557) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 1760 | 1648 | 65.1% [61.9, 68.2] (n = 1648) | 64.4% [61.4, 67.2] (n = 1760) | 29.6% [26.5, 32.8] (n = 1648) | 3.3% [2.2, 4.8] (n = 1648) | high |
| knight_iron_charger | Knight | WEAK | 21 | 1718 | 1495 | 64.5% [61.0, 67.8] (n = 1495) | 64.0% [61.0, 66.9] (n = 1718) | 18.5% [15.7, 21.6] (n = 1495) | 2.1% [1.3, 3.4] (n = 1495) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 1724 | 1494 | 63.6% [60.2, 66.9] (n = 1494) | 65.0% [62.0, 68.0] (n = 1724) | 30.9% [27.8, 34.2] (n = 1494) | 7.5% [5.9, 9.5] (n = 1494) | high |
| mage_arcane_scholar | Mage | WEAK | 21 | 1618 | 1397 | 63.5% [59.9, 66.9] (n = 1397) | 61.2% [58.1, 64.3] (n = 1618) | 45.4% [41.7, 49.2] (n = 1397) | 7.3% [5.6, 9.4] (n = 1397) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1682 | 1445 | 62.4% [58.8, 65.8] (n = 1445) | 63.3% [60.2, 66.3] (n = 1682) | 35.6% [32.1, 39.2] (n = 1445) | 5.7% [4.3, 7.6] (n = 1445) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1672 | 1452 | 62.1% [58.5, 65.4] (n = 1452) | 63.1% [60.0, 66.1] (n = 1672) | 12.7% [10.5, 15.2] (n = 1452) | 3.8% [2.7, 5.4] (n = 1452) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2326 | 1870 | 60.6% [57.6, 63.6] (n = 1870) | 50.7% [48.1, 53.4] (n = 2326) | 97.9% [96.8, 98.7] (n = 1870) | 11.3% [9.4, 13.5] (n = 1842) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 1754 | 1524 | 60.4% [56.8, 63.8] (n = 1524) | 58.1% [55.0, 61.1] (n = 1754) | 79.0% [76.3, 81.4] (n = 1524) | 5.8% [4.4, 7.6] (n = 1524) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 1682 | 1443 | 60.2% [56.8, 63.5] (n = 1443) | 62.5% [59.3, 65.6] (n = 1682) | 32.6% [29.3, 36.0] (n = 1443) | 5.6% [4.2, 7.5] (n = 1443) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 1620 | 1382 | 60.1% [56.5, 63.5] (n = 1382) | 61.6% [58.5, 64.6] (n = 1620) | 29.8% [26.5, 33.4] (n = 1382) | 4.8% [3.5, 6.6] (n = 1382) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1744 | 1469 | 57.4% [53.8, 60.9] (n = 1469) | 61.5% [58.5, 64.4] (n = 1744) | 30.0% [26.9, 33.4] (n = 1469) | 2.5% [1.6, 3.9] (n = 1469) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1718 | 1490 | 55.8% [52.3, 59.2] (n = 1490) | 62.7% [59.8, 65.6] (n = 1718) | 31.0% [27.8, 34.4] (n = 1490) | 2.9% [1.9, 4.3] (n = 1490) |  |
| mage_ley_walker | Mage | WEAK | 21 | 1652 | 1455 | 55.4% [51.9, 58.9] (n = 1455) | 62.3% [59.2, 65.4] (n = 1652) | 36.3% [32.8, 40.0] (n = 1455) | 5.2% [3.8, 7.1] (n = 1455) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1760 | 1132 | 55.0% [51.0, 59.0] (n = 1132) | 62.3% [59.4, 65.2] (n = 1760) | 43.7% [39.6, 47.9] (n = 1132) | 8.0% [6.0, 10.4] (n = 1132) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 554 | 440 | 52.7% [46.2, 59.1] (n = 440) | 34.3% [29.0, 40.0] (n = 554) | 99.5% [97.5, 99.9] (n = 440) | 37.3% [31.1, 43.8] (n = 440) |  |
| mage_star_sage | Mage | MODERATE | 20 | 2516 | 2011 | 51.9% [48.8, 54.9] (n = 2011) | 50.8% [48.3, 53.3] (n = 2516) | 39.0% [36.0, 42.0] (n = 2011) | 8.8% [7.2, 10.7] (n = 2011) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 2322 | 1868 | 49.6% [46.4, 52.7] (n = 1868) | 51.2% [48.6, 53.8] (n = 2322) | 23.4% [20.8, 26.3] (n = 1868) | 3.4% [2.5, 4.8] (n = 1868) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 876 | 701 | 48.8% [43.7, 53.9] (n = 701) | 46.8% [42.5, 51.2] (n = 876) | 99.1% [97.5, 99.7] (n = 701) | 6.0% [4.0, 8.9] (n = 683) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2336 | 1838 | 47.8% [44.7, 50.9] (n = 1838) | 50.6% [48.0, 53.2] (n = 2336) | 15.2% [12.9, 17.7] (n = 1838) | 4.7% [3.6, 6.3] (n = 1838) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2218 | 1735 | 46.9% [43.6, 50.2] (n = 1735) | 49.0% [46.3, 51.7] (n = 2218) | 22.1% [19.3, 25.1] (n = 1735) | 3.6% [2.5, 5.0] (n = 1735) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 864 | 525 | 44.4% [38.4, 50.5] (n = 525) | 47.8% [43.3, 52.4] (n = 864) | 92.8% [89.0, 95.3] (n = 525) | 13.0% [9.4, 17.6] (n = 525) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 1404 | 1167 | 44.0% [40.0, 48.0] (n = 1167) | 39.6% [36.3, 43.0] (n = 1404) | 29.5% [25.9, 33.3] (n = 1167) | 3.1% [2.0, 4.8] (n = 1167) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 1018 | 704 | 43.9% [38.7, 49.2] (n = 704) | 31.9% [28.1, 36.0] (n = 1018) | 87.8% [83.9, 90.8] (n = 704) | 27.9% [23.4, 32.8] (n = 700) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2394 | 1911 | 43.7% [40.7, 46.7] (n = 1911) | 51.9% [49.3, 54.5] (n = 2394) | 14.9% [12.8, 17.3] (n = 1911) | 2.5% [1.7, 3.6] (n = 1911) |  |
| mage_storm_caller | Mage | STRONG | 18 | 1078 | 770 | 43.4% [38.6, 48.3] (n = 770) | 33.2% [29.3, 37.4] (n = 1078) | 100.0% [99.5, 100.0] (n = 770) | 28.4% [24.3, 33.0] (n = 770) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 510 | 399 | 40.4% [33.8, 47.3] (n = 399) | 33.3% [27.9, 39.3] (n = 510) | 100.0% [99.0, 100.0] (n = 399) | 38.6% [32.1, 45.5] (n = 399) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 808 | 511 | 40.3% [34.7, 46.2] (n = 511) | 43.6% [38.8, 48.4] (n = 808) | 90.6% [86.4, 93.6] (n = 511) | 21.7% [17.4, 26.8] (n = 511) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 1050 | 714 | 39.6% [34.8, 44.7] (n = 714) | 32.4% [28.7, 36.3] (n = 1050) | 91.6% [88.3, 94.0] (n = 714) | 23.1% [19.1, 27.7] (n = 714) | low |
| knight_silver_templar | Knight | MODERATE | 19 | 868 | 551 | 39.6% [34.1, 45.3] (n = 551) | 47.8% [43.3, 52.4] (n = 868) | 39.7% [34.2, 45.6] (n = 551) | 4.9% [3.0, 8.1] (n = 549) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 2446 | 1525 | 39.0% [35.5, 42.6] (n = 1525) | 49.5% [46.9, 52.0] (n = 2446) | 89.1% [86.7, 91.2] (n = 1525) | 13.1% [11.0, 15.6] (n = 1525) | low |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1504 | 1021 | 38.9% [34.8, 43.2] (n = 1021) | 41.2% [38.0, 44.4] (n = 1504) | 86.9% [83.7, 89.5] (n = 1021) | 29.5% [25.6, 33.6] (n = 1021) | low |
| knight_ash_paladin | Knight | MODERATE | 19 | 894 | 561 | 38.5% [33.0, 44.4] (n = 561) | 48.4% [44.0, 52.9] (n = 894) | 44.9% [39.1, 50.8] (n = 561) | 8.9% [6.2, 12.7] (n = 561) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 522 | 382 | 38.2% [31.8, 45.0] (n = 382) | 29.5% [24.4, 35.1] (n = 522) | 100.0% [99.0, 100.0] (n = 382) | 25.9% [20.4, 32.3] (n = 382) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 2218 | 1378 | 37.1% [33.5, 40.9] (n = 1378) | 50.7% [48.0, 53.4] (n = 2218) | 15.2% [12.8, 17.9] (n = 1378) | 1.2% [0.7, 2.3] (n = 1378) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 836 | 549 | 35.5% [30.1, 41.4] (n = 549) | 40.4% [35.9, 45.1] (n = 836) | 23.7% [19.2, 28.9] (n = 549) | 7.7% [5.1, 11.4] (n = 549) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 544 | 432 | 33.8% [27.9, 40.2] (n = 432) | 27.0% [22.1, 32.6] (n = 544) | 100.0% [99.1, 100.0] (n = 432) | 23.6% [18.4, 29.7] (n = 432) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 1344 | 927 | 33.8% [29.7, 38.1] (n = 927) | 38.5% [35.1, 41.9] (n = 1344) | 46.9% [42.6, 51.3] (n = 927) | 8.0% [5.9, 10.7] (n = 927) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 784 | 448 | 33.7% [27.8, 40.1] (n = 448) | 46.3% [41.4, 51.2] (n = 784) | 100.0% [99.1, 100.0] (n = 448) | 7.6% [4.8, 11.6] (n = 437) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1440 | 1079 | 33.5% [29.8, 37.6] (n = 1079) | 36.0% [32.7, 39.5] (n = 1440) | 33.5% [29.7, 37.6] (n = 1079) | 3.9% [2.6, 5.8] (n = 1079) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 1056 | 765 | 33.5% [29.0, 38.3] (n = 765) | 29.7% [26.0, 33.7] (n = 1056) | 48.4% [43.3, 53.4] (n = 765) | 9.9% [7.3, 13.4] (n = 765) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 1506 | 932 | 32.2% [28.1, 36.6] (n = 932) | 38.1% [34.9, 41.5] (n = 1506) | 41.7% [37.4, 46.2] (n = 932) | 8.8% [6.6, 11.6] (n = 932) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1470 | 1021 | 32.1% [28.3, 36.2] (n = 1021) | 39.5% [36.2, 42.9] (n = 1470) | 31.9% [28.1, 36.0] (n = 1021) | 7.8% [5.9, 10.4] (n = 1021) | low |
| pirate_mutineer | Pirate | MODERATE | 19 | 1468 | 882 | 30.0% [26.0, 34.4] (n = 882) | 38.1% [34.8, 41.4] (n = 1468) | 39.5% [35.0, 44.1] (n = 882) | 8.0% [5.9, 10.9] (n = 882) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 1038 | 781 | 29.1% [24.8, 33.7] (n = 781) | 29.0% [25.3, 33.0] (n = 1038) | 35.0% [30.5, 39.7] (n = 781) | 9.5% [7.0, 12.7] (n = 781) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 876 | 555 | 27.7% [22.7, 33.4] (n = 555) | 42.7% [38.3, 47.2] (n = 876) | 42.9% [37.4, 48.6] (n = 555) | 8.1% [5.4, 12.1] (n = 555) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 516 | 406 | 27.1% [21.4, 33.7] (n = 406) | 29.3% [24.2, 35.0] (n = 516) | 100.0% [99.1, 100.0] (n = 406) | 18.7% [14.0, 24.6] (n = 406) | low |
| mage_chronomancer | Mage | STRONG | 17 | 568 | 449 | 26.3% [21.1, 32.2] (n = 449) | 26.8% [22.0, 32.1] (n = 568) | 100.0% [99.2, 100.0] (n = 449) | 17.1% [13.0, 22.3] (n = 449) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 550 | 440 | 26.1% [20.8, 32.2] (n = 440) | 29.5% [24.5, 35.0] (n = 550) | 88.4% [83.6, 92.0] (n = 440) | 18.0% [13.5, 23.4] (n = 440) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 582 | 457 | 25.2% [20.1, 31.0] (n = 457) | 27.0% [22.3, 32.2] (n = 582) | 100.0% [99.2, 100.0] (n = 457) | 10.5% [7.2, 15.0] (n = 457) | low |
| mage_alchemist | Mage | STRONG | 18 | 634 | 458 | 25.1% [19.8, 31.3] (n = 458) | 30.6% [25.8, 35.9] (n = 634) | 100.0% [99.2, 100.0] (n = 458) | 13.5% [9.7, 18.6] (n = 458) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 500 | 418 | 22.5% [17.4, 28.6] (n = 418) | 23.0% [18.2, 28.6] (n = 500) | 99.5% [97.3, 99.9] (n = 418) | 15.0% [10.8, 20.5] (n = 412) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 574 | 451 | 22.2% [17.3, 28.0] (n = 451) | 27.2% [22.4, 32.6] (n = 574) | 100.0% [99.2, 100.0] (n = 451) | 10.9% [7.5, 15.5] (n = 451) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 544 | 426 | 21.6% [16.7, 27.5] (n = 426) | 28.3% [23.4, 33.8] (n = 544) | 30.8% [25.0, 37.2] (n = 426) | 11.4% [7.8, 16.4] (n = 420) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 936 | 699 | 21.0% [17.1, 25.6] (n = 699) | 26.0% [22.3, 30.0] (n = 936) | 27.2% [22.8, 32.0] (n = 699) | 6.2% [4.1, 9.2] (n = 699) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 512 | 388 | 7.2% [4.3, 11.8] (n = 388) | 18.2% [14.0, 23.3] (n = 512) | 100.0% [99.0, 100.0] (n = 388) | 2.8% [1.3, 6.2] (n = 386) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2580 | 66.7% [64.2, 69.1] (n = 2580) | 18.7% [16.7, 20.9] (n = 2568) |
| flame-blade | universal | 4156 | 67.4% [65.5, 69.3] (n = 4156) | 22.4% [20.8, 24.1] (n = 4156) |
| iron-fortress | universal | 4308 | 67.2% [65.3, 69.0] (n = 4308) | 20.0% [18.4, 21.7] (n = 4308) |
| knight-aegis | Knight | 369 | 33.9% [27.5, 40.9] (n = 369) | 11.8% [7.9, 17.3] (n = 363) |
| knight-hold-the-line | Knight | 245 | 44.1% [35.8, 52.7] (n = 245) | 17.1% [11.6, 24.6] (n = 245) |
| knight-rally-banner | Knight | 250 | 52.8% [44.2, 61.2] (n = 250) | 22.0% [15.8, 29.8] (n = 250) |
| lightning-dash | universal | 2205 | 73.6% [71.0, 75.9] (n = 2205) | 20.9% [18.6, 23.3] (n = 2205) |
| mage-arcane-surge | Mage | 404 | 50.5% [43.8, 57.2] (n = 404) | 24.0% [18.7, 30.2] (n = 404) |
| mage-counterspell | Mage | 227 | 44.9% [36.2, 54.0] (n = 227) | 15.9% [10.4, 23.4] (n = 227) |
| mage-transmutation | Mage | 302 | 33.1% [26.1, 41.0] (n = 302) | 9.3% [5.6, 14.9] (n = 302) |
| mirror-curse | universal | 2363 | 53.2% [50.5, 55.9] (n = 2363) | 14.9% [12.9, 17.0] (n = 2359) |
| ninja-assassins-mark | Ninja | 430 | 45.8% [39.5, 52.3] (n = 430) | 20.0% [15.2, 25.9] (n = 430) |
| ninja-shadow-feint | Ninja | 264 | 50.4% [42.2, 58.5] (n = 264) | 25.8% [19.3, 33.5] (n = 264) |
| ninja-smoke-screen | Ninja | 236 | 50.4% [41.6, 59.2] (n = 236) | 22.5% [16.1, 30.4] (n = 236) |
| pirate-broadside | Pirate | 264 | 45.8% [37.5, 54.4] (n = 264) | 15.2% [10.2, 22.0] (n = 264) |
| pirate-plunder | Pirate | 349 | 57.9% [50.5, 64.9] (n = 349) | 29.2% [23.1, 36.3] (n = 349) |
| pirate-victory-rum | Pirate | 251 | 49.0% [40.5, 57.6] (n = 251) | 18.7% [13.0, 26.2] (n = 251) |
| spell-shield | universal | 2616 | 52.5% [49.8, 55.2] (n = 2616) | 7.5% [6.2, 9.0] (n = 2558) |
| time-snare | universal | 2103 | 68.8% [66.0, 71.5] (n = 2103) | 17.4% [15.3, 19.8] (n = 2103) |
| weakening-curse | universal | 2240 | 69.9% [67.3, 72.3] (n = 2240) | 17.8% [15.7, 20.2] (n = 2236) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29843 |
| Duels per set | 3: 3772 (47.2%); 4: 2613 (32.7%); 5: 1615 (20.2%) |
| Seat 1 wins the set | 50.1% [50.0, 50.3] (n = 8000) |
| Seat 1 wins a duel | 50.1% [50.0, 50.1] (n = 29843) |
| Initial marker holder wins the set | 50.1% [50.0, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.3% [50.2, 50.4] (n = 29843) |
| Tie-breaks | FINAL_SPEED: 1062 (3.6%); NONE: 28589 (95.8%); PRIORITY_MARKER: 192 (0.6%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 19380 | 14578 | 52.8% [51.8, 53.8] (n = 14578) |
| Mage | 59268 | 19686 | 14630 | 47.2% [46.2, 48.2] (n = 14630) |
| Ninja | 61796 | 20980 | 15583 | 50.6% [49.6, 51.6] (n = 15583) |
| Pirate | 59500 | 19954 | 14895 | 49.4% [48.4, 50.4] (n = 14895) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1396 | 4.8% [3.4, 6.6] (n = 1396) |
| 2+2+1 | 2462 | 25.0% [22.8, 27.3] (n = 2462) |
| 3+1+1 | 1638 | 34.4% [31.5, 37.4] (n = 1638) |
| 3+2 | 5336 | 53.2% [51.5, 54.8] (n = 5336) |
| 4+1 | 3068 | 64.4% [62.1, 66.6] (n = 3068) |
| 5 | 2100 | 92.5% [90.9, 93.9] (n = 2100) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8202 |
| partnership qualifies | 3692 |
| two factions with two fighters, not partners | 4106 |

| Deck archetype | Set win rate |
|---|---|
| duo | 61.1% [59.4, 62.8] (n = 3092) |
| pair-duo | 52.2% [50.9, 53.6] (n = 3292) |
| quad | 46.6% [45.3, 48.0] (n = 3340) |
| random | 46.9% [45.3, 48.4] (n = 3024) |
| ready | 43.5% [42.0, 45.0] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59686 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15522 | 26.0% | 15522 | 0 | 0 | 36.0% [34.9, 37.0] (n = 15522) |
| tier II | 28631 | 48.0% | 28631 | 0 | 0 | 58.1% [57.4, 58.9] (n = 28631) |
| tier III | 7599 | 12.7% | 7599 | 0 | 0 | 79.2% [77.9, 80.6] (n = 7599) |
| partnership | 13527 | 22.7% | 13527 | 0 | 0 | 56.0% [54.9, 57.2] (n = 13527) |
| pair same-faction | 14047 | 23.5% | 14047 | 0 | 0 | 56.3% [55.4, 57.1] (n = 14047) |
| pair cross-faction | 6655 | 11.2% | 6655 | 0 | 0 | 40.9% [39.4, 42.5] (n = 6655) |
| chain 1-faction | 11251 | 18.9% | 11251 | 0 | 0 | 77.4% [76.4, 78.4] (n = 11251) |
| chain 2-faction | 916 | 1.5% | 916 | 0 | 0 | 49.9% [45.4, 54.4] (n = 916) |
| chain 3-faction | 334 | 0.6% | 334 | 0 | 0 | 27.8% [21.8, 34.9] (n = 334) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 20702 / 12501 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1250 (10.0%); pair same-faction: 11251 (90.0%) |
| Most selected synergies | ninja-pack-ii (7779), mage-circle-ii (6978), knight-guard-ii (6945), pirate-crew-ii (6929), ninja-pack-i (4144), pirate-crew-i (3849), knight-guard-i (3791), shadow-relay (3746) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5692 (9.5%); 1: 19113 (32.0%); 2: 25274 (42.3%); 3: 9607 (16.1%) |
| Duel win rate with 0 synergies | 15.7% [14.4, 17.1] (n = 5692) |
| Duel win rate with 1 synergies | 40.1% [39.4, 40.8] (n = 19113) |
| Duel win rate with 2 synergies | 62.6% [61.9, 63.2] (n = 25274) |
| Duel win rate with 3 synergies | 57.0% [55.7, 58.3] (n = 9607) |
| Applied effects on a fighter | mean 3.36, sd 1.37 |
| Own sources with an applied effect | mean 2.46, sd 1.14 |
| Own synergies decided the duel (winner flips without them) | 23.9% [23.5, 24.4] (n = 53994) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 166; magic card: 53; own ability: 166; own magic: 53 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 774 (2.6%); no counter: 9820 (32.9%); one side's counter bonus applied: 19249 (64.5%) |
| The sole counter bonus wins the duel | 69.6% [68.7, 70.5] (n = 19249) |
| Counter cycle | normal: 29843 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.6% [33.3, 33.8] (n = 59686) |
| Side with magic wins | 59.9% [59.1, 60.7] (n = 20034) |
| Own magic decided the duel | 16.4% [15.7, 17.1] (n = 19981) |
| Suppressed committed magic | armor-shatter: 77; flame-blade: 191; iron-fortress: 120; knight-aegis: 25; knight-hold-the-line: 21; knight-rally-banner: 24; lightning-dash: 89; mage-arcane-surge: 18; mage-counterspell: 20; mage-transmutation: 25; mirror-curse: 73; ninja-assassins-mark: 30; ninja-shadow-feint: 18; ninja-smoke-screen: 18; pirate-broadside: 20; pirate-plunder: 28; pirate-victory-rum: 16; spell-shield: 67; time-snare: 50; weakening-curse: 46 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1649 | 57.2% [53.9, 60.4] (n = 1649) |
| flame-blade | 3252 | 71.7% [69.6, 73.8] (n = 3252) |
| iron-fortress | 2311 | 61.4% [58.6, 64.2] (n = 2311) |
| knight-aegis | 519 | 46.8% [41.0, 52.8] (n = 519) |
| knight-hold-the-line | 404 | 64.4% [57.9, 70.3] (n = 404) |
| knight-rally-banner | 429 | 68.3% [62.0, 74.0] (n = 429) |
| lightning-dash | 1362 | 62.6% [59.0, 66.0] (n = 1362) |
| mage-arcane-surge | 568 | 59.5% [53.7, 65.0] (n = 568) |
| mage-counterspell | 400 | 56.8% [49.9, 63.3] (n = 400) |
| mage-transmutation | 453 | 45.9% [39.6, 52.4] (n = 453) |
| mirror-curse | 1502 | 49.4% [46.0, 52.8] (n = 1502) |
| ninja-assassins-mark | 628 | 54.6% [49.3, 59.8] (n = 628) |
| ninja-shadow-feint | 421 | 55.6% [48.7, 62.2] (n = 421) |
| ninja-smoke-screen | 372 | 61.0% [53.9, 67.7] (n = 372) |
| pirate-broadside | 458 | 61.8% [55.4, 67.8] (n = 458) |
| pirate-plunder | 524 | 63.0% [57.2, 68.4] (n = 524) |
| pirate-victory-rum | 448 | 69.4% [63.2, 75.0] (n = 448) |
| spell-shield | 1712 | 44.2% [41.0, 47.5] (n = 1712) |
| time-snare | 1262 | 62.0% [58.2, 65.6] (n = 1262) |
| weakening-curse | 1360 | 64.6% [61.0, 68.1] (n = 1360) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6015 (20.2%); chaotic-battlefield: 5949 (19.9%); heavy-fog: 6048 (20.3%); knights-kingdom: 5918 (19.8%); wind-festival: 5913 (19.8%) |
| Chosen by the previous loser | blood-moon: 4263; chaotic-battlefield: 4381; heavy-fog: 4492; knights-kingdom: 4426; wind-festival: 4281 |
| The chooser wins the duel | 37.2% [36.2, 38.2] (n = 21843) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.50, sd 5.47; max 70 |
| Loser's power | mean 30.16, sd 4.77 |
| Margin | mean 7.34, sd 5.54; max 41 |
| Final power quantiles (10/25/50/75/90%) | 26 / 30 / 33 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 11 / 15 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.5% [59.7, 61.3] (n = 20461) |
| strength MODERATE | 47.5% [46.9, 48.1] (n = 26593) |
| strength STRONG | 40.7% [39.4, 42.0] (n = 8671) |
| strength EXCEPTIONAL | 32.7% [30.7, 34.7] (n = 3961) |
| stat total 15 | 27.3% [24.7, 30.2] (n = 1940) |
| stat total 16 | 37.8% [35.0, 40.7] (n = 2021) |
| stat total 17 | 33.5% [30.8, 36.3] (n = 2149) |
| stat total 18 | 43.1% [41.6, 44.6] (n = 6522) |
| stat total 19 | 44.4% [43.4, 45.5] (n = 13855) |
| stat total 20 | 50.9% [49.9, 51.9] (n = 12738) |
| stat total 21 | 60.4% [59.6, 61.2] (n = 19086) |
| stat total 22 | 62.1% [58.7, 65.4] (n = 1375) |
| submitted stance ATTACK | 56.3% [55.7, 57.0] (n = 27729) |
| submitted stance DEFENSE | 54.3% [53.4, 55.2] (n = 17489) |
| submitted stance SPEED | 32.7% [31.7, 33.7] (n = 14468) |
| Own ability decisive (all fighters) | 8.4% [8.1, 8.7] (n = 59520) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| ninja_mist_runner | Ninja | WEAK | 21 | 1436 | 1132 | 67.8% [64.1, 71.4] (n = 1132) | 62.6% [59.6, 65.5] (n = 1436) | 32.9% [29.1, 36.8] (n = 1132) | 7.1% [5.3, 9.4] (n = 1132) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1390 | 1138 | 67.5% [63.9, 70.9] (n = 1138) | 61.7% [58.5, 64.7] (n = 1390) | 29.6% [26.0, 33.5] (n = 1138) | 6.2% [4.5, 8.4] (n = 1138) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1328 | 1077 | 66.4% [62.3, 70.2] (n = 1077) | 67.2% [63.9, 70.3] (n = 1328) | 87.6% [84.5, 90.1] (n = 1077) | 14.2% [11.5, 17.4] (n = 1077) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 1468 | 1162 | 62.7% [58.7, 66.4] (n = 1162) | 61.8% [58.7, 64.8] (n = 1468) | 30.6% [27.0, 34.5] (n = 1162) | 6.7% [5.0, 9.0] (n = 1162) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 1380 | 1106 | 62.1% [58.2, 65.9] (n = 1106) | 62.2% [59.1, 65.3] (n = 1380) | 26.0% [22.6, 29.8] (n = 1106) | 4.3% [3.0, 6.3] (n = 1106) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 1726 | 1375 | 62.1% [58.7, 65.4] (n = 1375) | 64.0% [61.3, 66.5] (n = 1726) | 34.7% [31.3, 38.2] (n = 1375) | 2.2% [1.3, 3.5] (n = 1375) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1448 | 1095 | 61.4% [57.4, 65.1] (n = 1095) | 60.2% [57.1, 63.3] (n = 1448) | 45.3% [41.4, 49.3] (n = 1095) | 7.4% [5.5, 9.9] (n = 1095) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2112 | 1642 | 60.3% [57.0, 63.5] (n = 1642) | 53.8% [51.3, 56.4] (n = 2112) | 98.8% [97.9, 99.4] (n = 1642) | 10.0% [8.2, 12.3] (n = 1622) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1440 | 1150 | 60.2% [56.3, 63.9] (n = 1150) | 62.3% [59.1, 65.4] (n = 1440) | 37.0% [33.1, 41.2] (n = 1150) | 6.0% [4.2, 8.4] (n = 1150) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1410 | 1101 | 59.9% [55.9, 63.9] (n = 1101) | 62.6% [59.5, 65.6] (n = 1410) | 13.5% [11.0, 16.5] (n = 1101) | 2.8% [1.7, 4.6] (n = 1101) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 1472 | 1175 | 59.6% [55.8, 63.2] (n = 1175) | 60.5% [57.4, 63.4] (n = 1472) | 74.0% [70.7, 77.0] (n = 1175) | 6.4% [4.7, 8.6] (n = 1175) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 1378 | 1084 | 59.5% [55.5, 63.4] (n = 1084) | 59.6% [56.4, 62.7] (n = 1378) | 34.8% [30.9, 38.9] (n = 1084) | 5.5% [4.0, 7.7] (n = 1084) | high |
| knight_iron_charger | Knight | WEAK | 21 | 1450 | 1127 | 59.4% [55.5, 63.1] (n = 1127) | 62.6% [59.7, 65.5] (n = 1450) | 9.4% [7.3, 12.1] (n = 1127) | 1.5% [0.8, 2.9] (n = 1127) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1474 | 1146 | 58.8% [54.8, 62.7] (n = 1146) | 59.1% [55.9, 62.2] (n = 1474) | 30.4% [26.7, 34.3] (n = 1146) | 2.9% [1.8, 4.7] (n = 1146) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 702 | 485 | 57.9% [51.8, 63.8] (n = 485) | 43.4% [38.6, 48.4] (n = 702) | 99.4% [97.6, 99.8] (n = 485) | 38.8% [33.0, 44.8] (n = 485) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 1434 | 1134 | 57.6% [53.6, 61.4] (n = 1134) | 60.6% [57.4, 63.7] (n = 1434) | 33.8% [29.9, 37.8] (n = 1134) | 5.6% [4.0, 7.8] (n = 1090) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1456 | 1127 | 56.6% [52.7, 60.4] (n = 1127) | 61.3% [58.2, 64.3] (n = 1456) | 31.4% [27.8, 35.2] (n = 1127) | 3.3% [2.1, 5.2] (n = 1127) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1450 | 1172 | 56.6% [52.7, 60.3] (n = 1172) | 63.4% [60.4, 66.3] (n = 1450) | 30.1% [26.5, 34.0] (n = 1172) | 2.9% [1.8, 4.6] (n = 1172) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 912 | 661 | 56.3% [51.2, 61.3] (n = 661) | 44.4% [40.3, 48.5] (n = 912) | 90.3% [86.7, 93.0] (n = 661) | 20.7% [16.8, 25.3] (n = 661) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 1320 | 1014 | 56.0% [51.8, 60.2] (n = 1014) | 57.8% [54.6, 60.9] (n = 1320) | 23.2% [19.7, 27.1] (n = 1014) | 3.8% [2.5, 5.9] (n = 1014) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2036 | 1499 | 55.2% [51.8, 58.5] (n = 1499) | 54.9% [52.3, 57.4] (n = 2036) | 56.2% [52.6, 59.7] (n = 1499) | 7.9% [6.2, 10.1] (n = 1499) |  |
| mage_ley_walker | Mage | WEAK | 21 | 1412 | 1146 | 54.6% [50.7, 58.5] (n = 1146) | 61.5% [58.4, 64.6] (n = 1412) | 41.3% [37.3, 45.3] (n = 1146) | 8.7% [6.7, 11.4] (n = 1146) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 976 | 778 | 51.5% [46.6, 56.4] (n = 778) | 47.7% [43.9, 51.6] (n = 976) | 98.5% [96.8, 99.3] (n = 778) | 5.4% [3.6, 8.0] (n = 758) |  |
| mage_star_sage | Mage | MODERATE | 20 | 2228 | 1767 | 51.1% [47.9, 54.3] (n = 1767) | 51.5% [49.0, 54.0] (n = 2228) | 34.1% [31.0, 37.3] (n = 1767) | 6.5% [5.1, 8.3] (n = 1767) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 2094 | 1600 | 50.9% [47.5, 54.2] (n = 1600) | 53.6% [51.0, 56.2] (n = 2094) | 47.8% [44.4, 51.2] (n = 1600) | 5.1% [3.8, 6.8] (n = 1600) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 980 | 680 | 49.1% [43.8, 54.5] (n = 680) | 47.6% [43.5, 51.7] (n = 980) | 90.1% [86.5, 92.9] (n = 680) | 9.3% [6.7, 12.9] (n = 674) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 950 | 649 | 48.8% [43.6, 54.1] (n = 649) | 49.3% [45.2, 53.3] (n = 950) | 29.6% [24.9, 34.8] (n = 649) | 3.6% [2.0, 6.1] (n = 645) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 2014 | 1455 | 48.2% [44.8, 51.7] (n = 1455) | 53.8% [51.0, 56.5] (n = 2014) | 14.1% [11.8, 16.7] (n = 1455) | 2.3% [1.5, 3.7] (n = 1455) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 2172 | 1579 | 47.9% [44.6, 51.2] (n = 1579) | 49.4% [46.8, 52.0] (n = 2172) | 89.6% [87.2, 91.5] (n = 1579) | 15.2% [12.9, 17.8] (n = 1579) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2110 | 1590 | 47.9% [44.5, 51.3] (n = 1590) | 53.3% [50.8, 55.9] (n = 2110) | 32.1% [28.9, 35.5] (n = 1590) | 4.3% [3.1, 5.9] (n = 1590) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 1556 | 1251 | 47.4% [43.6, 51.2] (n = 1251) | 45.7% [42.6, 48.9] (n = 1556) | 51.5% [47.5, 55.5] (n = 1251) | 5.7% [4.1, 7.7] (n = 1251) |  |
| mage_storm_caller | Mage | STRONG | 18 | 1418 | 1028 | 47.3% [43.1, 51.5] (n = 1028) | 36.0% [32.9, 39.3] (n = 1418) | 99.4% [98.3, 99.8] (n = 1028) | 21.4% [18.2, 25.0] (n = 1028) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 1388 | 983 | 46.5% [42.4, 50.6] (n = 983) | 36.7% [33.6, 40.0] (n = 1388) | 54.5% [50.2, 58.8] (n = 983) | 12.3% [9.7, 15.4] (n = 983) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1716 | 1250 | 46.1% [42.3, 49.9] (n = 1250) | 42.9% [40.0, 45.9] (n = 1716) | 89.4% [86.7, 91.5] (n = 1250) | 27.3% [23.9, 30.9] (n = 1236) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2092 | 1606 | 45.5% [42.3, 48.7] (n = 1606) | 51.6% [48.9, 54.2] (n = 2092) | 11.0% [9.0, 13.4] (n = 1606) | 3.0% [2.0, 4.4] (n = 1606) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 968 | 636 | 45.4% [40.4, 50.6] (n = 636) | 46.0% [42.0, 50.0] (n = 968) | 36.5% [31.4, 41.8] (n = 636) | 7.9% [5.4, 11.2] (n = 636) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 1422 | 943 | 45.3% [41.0, 49.6] (n = 943) | 38.3% [35.1, 41.5] (n = 1422) | 91.6% [88.8, 93.8] (n = 943) | 20.8% [17.4, 24.6] (n = 943) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 1690 | 1183 | 45.2% [41.5, 49.1] (n = 1183) | 43.3% [40.4, 46.3] (n = 1690) | 33.6% [30.0, 37.5] (n = 1183) | 5.0% [3.5, 7.0] (n = 1183) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 1340 | 925 | 44.5% [40.3, 48.9] (n = 925) | 37.6% [34.2, 41.2] (n = 1340) | 91.0% [88.0, 93.3] (n = 925) | 19.4% [16.0, 23.2] (n = 925) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 1712 | 1201 | 44.2% [40.5, 48.0] (n = 1201) | 43.1% [40.2, 46.1] (n = 1712) | 26.4% [23.1, 30.0] (n = 1201) | 4.4% [3.0, 6.2] (n = 1195) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 1514 | 1108 | 43.4% [39.6, 47.3] (n = 1108) | 43.5% [40.4, 46.7] (n = 1514) | 56.2% [52.3, 60.1] (n = 1108) | 5.6% [4.0, 7.8] (n = 1108) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1684 | 1227 | 42.4% [38.8, 46.1] (n = 1227) | 42.0% [39.2, 44.9] (n = 1684) | 38.1% [34.4, 41.9] (n = 1227) | 4.8% [3.4, 6.7] (n = 1227) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 896 | 594 | 40.7% [35.4, 46.3] (n = 594) | 44.3% [40.2, 48.5] (n = 896) | 100.0% [99.4, 100.0] (n = 594) | 7.5% [5.1, 11.0] (n = 570) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 1336 | 1025 | 40.4% [36.5, 44.4] (n = 1025) | 39.6% [36.3, 43.0] (n = 1336) | 40.9% [36.7, 45.2] (n = 1025) | 6.1% [4.4, 8.5] (n = 1025) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 1440 | 1062 | 39.9% [35.9, 44.1] (n = 1062) | 37.2% [34.1, 40.4] (n = 1440) | 51.8% [47.4, 56.2] (n = 1062) | 7.8% [5.9, 10.3] (n = 1062) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1664 | 1265 | 39.3% [35.6, 43.1] (n = 1265) | 41.4% [38.4, 44.4] (n = 1664) | 27.3% [23.9, 30.9] (n = 1265) | 1.3% [0.7, 2.5] (n = 1265) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 806 | 540 | 38.5% [33.1, 44.3] (n = 540) | 39.8% [35.4, 44.4] (n = 806) | 98.9% [96.8, 99.6] (n = 540) | 15.4% [11.5, 20.3] (n = 540) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 730 | 483 | 37.9% [32.2, 43.9] (n = 483) | 35.9% [31.4, 40.7] (n = 730) | 96.9% [93.9, 98.4] (n = 483) | 28.0% [22.8, 33.7] (n = 483) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 968 | 679 | 37.7% [32.7, 43.0] (n = 679) | 47.2% [43.1, 51.3] (n = 968) | 20.3% [16.4, 24.9] (n = 679) | 5.7% [3.7, 8.9] (n = 679) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 738 | 492 | 36.4% [30.7, 42.5] (n = 492) | 37.4% [32.9, 42.1] (n = 738) | 98.4% [95.9, 99.4] (n = 492) | 19.9% [15.5, 25.3] (n = 492) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 746 | 515 | 34.6% [29.2, 40.4] (n = 515) | 36.3% [32.0, 40.9] (n = 746) | 98.1% [95.5, 99.2] (n = 515) | 22.1% [17.5, 27.5] (n = 515) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 792 | 536 | 34.3% [29.2, 39.9] (n = 536) | 40.5% [36.2, 45.0] (n = 792) | 92.0% [88.1, 94.7] (n = 536) | 14.9% [11.2, 19.6] (n = 536) | low |
| mage_alchemist | Mage | STRONG | 18 | 842 | 556 | 34.2% [29.0, 39.8] (n = 556) | 38.6% [34.5, 42.9] (n = 842) | 97.8% [94.9, 99.1] (n = 556) | 12.2% [9.0, 16.5] (n = 556) | low |
| mage_chronomancer | Mage | STRONG | 17 | 772 | 545 | 33.0% [27.9, 38.6] (n = 545) | 33.4% [29.3, 37.9] (n = 772) | 98.9% [96.8, 99.6] (n = 545) | 15.2% [11.5, 20.0] (n = 545) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 980 | 693 | 30.6% [25.9, 35.7] (n = 693) | 42.2% [38.3, 46.3] (n = 980) | 28.9% [24.3, 33.8] (n = 693) | 2.3% [1.2, 4.4] (n = 693) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 718 | 503 | 28.0% [23.0, 33.6] (n = 503) | 32.5% [28.0, 37.3] (n = 718) | 98.0% [95.5, 99.1] (n = 503) | 15.1% [11.3, 20.0] (n = 503) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 686 | 456 | 26.8% [21.5, 32.7] (n = 456) | 33.8% [29.4, 38.6] (n = 686) | 98.7% [96.2, 99.6] (n = 456) | 14.2% [10.3, 19.3] (n = 444) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 804 | 572 | 26.7% [22.0, 32.1] (n = 572) | 35.6% [31.3, 40.1] (n = 804) | 98.6% [96.5, 99.5] (n = 572) | 5.4% [3.4, 8.5] (n = 572) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 722 | 485 | 24.9% [19.8, 30.9] (n = 485) | 32.1% [27.8, 36.8] (n = 722) | 41.6% [35.5, 48.0] (n = 485) | 15.0% [10.9, 20.1] (n = 481) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 702 | 498 | 16.9% [12.8, 21.9] (n = 498) | 28.1% [23.8, 32.7] (n = 702) | 100.0% [99.2, 100.0] (n = 498) | 4.1% [2.3, 7.3] (n = 486) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1649 | 57.2% [53.9, 60.4] (n = 1649) | 15.9% [13.6, 18.6] (n = 1645) |
| flame-blade | universal | 3252 | 71.7% [69.6, 73.8] (n = 3252) | 17.8% [16.0, 19.7] (n = 3252) |
| iron-fortress | universal | 2311 | 61.4% [58.6, 64.2] (n = 2311) | 18.9% [16.8, 21.2] (n = 2311) |
| knight-aegis | Knight | 519 | 46.8% [41.0, 52.8] (n = 519) | 8.9% [6.0, 13.0] (n = 507) |
| knight-hold-the-line | Knight | 404 | 64.4% [57.9, 70.3] (n = 404) | 11.6% [7.9, 16.8] (n = 396) |
| knight-rally-banner | Knight | 429 | 68.3% [62.0, 74.0] (n = 429) | 16.1% [11.9, 21.3] (n = 429) |
| lightning-dash | universal | 1362 | 62.6% [59.0, 66.0] (n = 1362) | 21.1% [18.3, 24.3] (n = 1362) |
| mage-arcane-surge | Mage | 568 | 59.5% [53.7, 65.0] (n = 568) | 26.1% [21.3, 31.4] (n = 568) |
| mage-counterspell | Mage | 400 | 56.8% [49.9, 63.3] (n = 400) | 10.9% [7.4, 15.7] (n = 396) |
| mage-transmutation | Mage | 453 | 45.9% [39.6, 52.4] (n = 453) | 11.3% [7.9, 15.8] (n = 453) |
| mirror-curse | universal | 1502 | 49.4% [46.0, 52.8] (n = 1502) | 17.4% [14.8, 20.3] (n = 1502) |
| ninja-assassins-mark | Ninja | 628 | 54.6% [49.3, 59.8] (n = 628) | 17.5% [13.7, 22.2] (n = 628) |
| ninja-shadow-feint | Ninja | 421 | 55.6% [48.7, 62.2] (n = 421) | 29.0% [23.3, 35.4] (n = 421) |
| ninja-smoke-screen | Ninja | 372 | 61.0% [53.9, 67.7] (n = 372) | 14.0% [9.7, 19.7] (n = 372) |
| pirate-broadside | Pirate | 458 | 61.8% [55.4, 67.8] (n = 458) | 15.7% [11.7, 20.8] (n = 458) |
| pirate-plunder | Pirate | 524 | 63.0% [57.2, 68.4] (n = 524) | 17.4% [13.4, 22.3] (n = 524) |
| pirate-victory-rum | Pirate | 448 | 69.4% [63.2, 75.0] (n = 448) | 15.2% [10.9, 20.7] (n = 448) |
| spell-shield | universal | 1712 | 44.2% [41.0, 47.5] (n = 1712) | 4.9% [3.6, 6.6] (n = 1689) |
| time-snare | universal | 1262 | 62.0% [58.2, 65.6] (n = 1262) | 16.6% [13.9, 19.6] (n = 1262) |
| weakening-curse | universal | 1360 | 64.6% [61.0, 68.1] (n = 1360) | 17.7% [15.1, 20.7] (n = 1358) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33683 |
| Duels per set | 3: 1603 (20.0%); 4: 3111 (38.9%); 5: 3286 (41.1%) |
| Seat 1 wins the set | 50.0% [49.8, 50.3] (n = 8000) |
| Seat 1 wins a duel | 50.0% [50.0, 50.1] (n = 33683) |
| Initial marker holder wins the set | 50.3% [50.1, 50.5] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 33683) |
| Tie-breaks | FINAL_SPEED: 1518 (4.5%); NONE: 31826 (94.5%); PRIORITY_MARKER: 339 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 19096 | 16397 | 57.4% [56.5, 58.3] (n = 16397) |
| Mage | 59268 | 19288 | 15882 | 45.5% [44.6, 46.4] (n = 15882) |
| Ninja | 61796 | 21510 | 17935 | 48.2% [47.2, 49.1] (n = 17935) |
| Pirate | 59500 | 20106 | 17152 | 49.0% [48.1, 50.0] (n = 17152) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1668 | 13.4% [11.3, 15.8] (n = 1668) |
| 2+2+1 | 2492 | 31.1% [28.8, 33.6] (n = 2492) |
| 3+1+1 | 1510 | 34.0% [30.9, 37.3] (n = 1510) |
| 3+2 | 5338 | 58.6% [57.1, 60.2] (n = 5338) |
| 4+1 | 2932 | 54.0% [51.7, 56.3] (n = 2932) |
| 5 | 2060 | 86.1% [83.9, 88.0] (n = 2060) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8170 |
| partnership qualifies | 3718 |
| two factions with two fighters, not partners | 4112 |

| Deck archetype | Set win rate |
|---|---|
| duo | 70.5% [68.3, 72.6] (n = 3092) |
| pair-duo | 55.2% [53.0, 57.4] (n = 3292) |
| quad | 42.6% [40.5, 44.7] (n = 3340) |
| random | 46.7% [44.4, 48.9] (n = 3024) |
| ready | 35.9% [33.9, 37.9] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 67366 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18905 | 28.1% | 18905 | 0 | 0 | 46.9% [46.1, 47.8] (n = 18905) |
| tier II | 29749 | 44.2% | 29749 | 0 | 0 | 53.8% [53.2, 54.4] (n = 29749) |
| tier III | 8569 | 12.7% | 8569 | 0 | 0 | 66.8% [65.7, 68.0] (n = 8569) |
| partnership | 15040 | 22.3% | 15040 | 0 | 0 | 58.0% [57.1, 58.9] (n = 15040) |
| pair same-faction | 14994 | 22.3% | 14994 | 0 | 0 | 48.5% [47.6, 49.5] (n = 14994) |
| pair cross-faction | 8213 | 12.2% | 8213 | 0 | 0 | 51.5% [50.1, 52.9] (n = 8213) |
| chain 1-faction | 12897 | 19.1% | 12897 | 0 | 0 | 79.2% [78.3, 80.1] (n = 12897) |
| chain 2-faction | 1132 | 1.7% | 1132 | 0 | 0 | 51.9% [47.9, 55.9] (n = 1132) |
| chain 3-faction | 374 | 0.6% | 374 | 0 | 0 | 31.3% [25.0, 38.3] (n = 374) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 23207 / 14403 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1506 (10.5%); pair same-faction: 12897 (89.5%) |
| Most selected synergies | ninja-pack-ii (8566), pirate-crew-ii (7352), knight-guard-ii (7065), mage-circle-ii (6766), ninja-pack-i (4887), pirate-crew-i (4786), knight-guard-i (4701), mage-circle-i (4531) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7371 (10.9%); 1: 21101 (31.3%); 2: 27910 (41.4%); 3: 10984 (16.3%) |
| Duel win rate with 0 synergies | 27.1% [25.8, 28.5] (n = 7371) |
| Duel win rate with 1 synergies | 38.9% [38.3, 39.6] (n = 21101) |
| Duel win rate with 2 synergies | 60.4% [59.8, 61.0] (n = 27910) |
| Duel win rate with 3 synergies | 60.1% [59.0, 61.3] (n = 10984) |
| Applied effects on a fighter | mean 3.34, sd 1.30 |
| Own sources with an applied effect | mean 2.47, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 28.4% [28.0, 28.8] (n = 59995) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 84; magic card: 32; own ability: 84; own magic: 32 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 521 (1.5%); no counter: 15126 (44.9%); one side's counter bonus applied: 18036 (53.5%) |
| The sole counter bonus wins the duel | 74.9% [74.0, 75.8] (n = 18036) |
| Counter cycle | normal: 33683 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.5% [41.4, 41.6] (n = 67366) |
| Side with magic wins | 69.7% [69.0, 70.4] (n = 27961) |
| Own magic decided the duel | 23.4% [22.7, 24.1] (n = 27929) |
| Suppressed committed magic | armor-shatter: 37; flame-blade: 54; iron-fortress: 134; knight-aegis: 5; knight-hold-the-line: 2; knight-rally-banner: 9; lightning-dash: 25; mage-arcane-surge: 7; mage-counterspell: 7; mage-transmutation: 6; mirror-curse: 39; ninja-assassins-mark: 6; ninja-shadow-feint: 8; ninja-smoke-screen: 6; pirate-plunder: 4; pirate-victory-rum: 6; spell-shield: 50; time-snare: 33; weakening-curse: 36 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2459 | 71.1% [68.5, 73.6] (n = 2459) |
| flame-blade | 5608 | 73.0% [71.4, 74.5] (n = 5608) |
| iron-fortress | 5032 | 61.6% [59.7, 63.5] (n = 5032) |
| knight-aegis | 188 | 89.4% [81.6, 94.1] (n = 188) |
| knight-hold-the-line | 204 | 97.1% [91.8, 99.0] (n = 204) |
| knight-rally-banner | 225 | 99.1% [95.1, 99.8] (n = 225) |
| lightning-dash | 2402 | 74.9% [72.3, 77.3] (n = 2402) |
| mage-arcane-surge | 236 | 91.9% [85.9, 95.5] (n = 236) |
| mage-counterspell | 234 | 90.2% [84.0, 94.1] (n = 234) |
| mage-transmutation | 230 | 75.2% [66.4, 82.4] (n = 230) |
| mirror-curse | 2497 | 60.9% [58.2, 63.5] (n = 2497) |
| ninja-assassins-mark | 266 | 89.5% [83.3, 93.5] (n = 266) |
| ninja-shadow-feint | 246 | 82.5% [75.2, 88.0] (n = 246) |
| ninja-smoke-screen | 215 | 94.9% [89.1, 97.7] (n = 215) |
| pirate-broadside | 275 | 85.8% [79.2, 90.6] (n = 275) |
| pirate-plunder | 282 | 94.0% [88.9, 96.8] (n = 282) |
| pirate-victory-rum | 251 | 95.2% [89.9, 97.8] (n = 251) |
| spell-shield | 2397 | 50.2% [47.6, 52.9] (n = 2397) |
| time-snare | 2266 | 71.2% [68.6, 73.7] (n = 2266) |
| weakening-curse | 2448 | 75.1% [72.6, 77.4] (n = 2448) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6857 (20.4%); chaotic-battlefield: 6740 (20.0%); heavy-fog: 6713 (19.9%); knights-kingdom: 6586 (19.6%); wind-festival: 6787 (20.1%) |
| Chosen by the previous loser | blood-moon: 5105; chaotic-battlefield: 5172; heavy-fog: 5157; knights-kingdom: 5094; wind-festival: 5155 |
| The chooser wins the duel | 44.3% [43.6, 45.1] (n = 25683) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 38.23, sd 5.30; max 68 |
| Loser's power | mean 32.13, sd 4.53 |
| Margin | mean 6.10, sd 4.91; max 35 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 35 / 39 / 43 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 48.6% [48.1, 49.1] (n = 34644) |
| strength MODERATE | 47.4% [46.8, 48.1] (n = 27993) |
| strength STRONG | 74.5% [72.5, 76.4] (n = 3646) |
| strength EXCEPTIONAL | 77.9% [74.3, 81.2] (n = 1083) |
| stat total 15 | 77.4% [72.1, 82.0] (n = 540) |
| stat total 16 | 78.5% [73.2, 82.9] (n = 543) |
| stat total 17 | 72.2% [67.2, 76.7] (n = 687) |
| stat total 18 | 75.0% [72.8, 77.1] (n = 2959) |
| stat total 19 | 55.5% [54.2, 56.7] (n = 10753) |
| stat total 20 | 42.4% [41.5, 43.3] (n = 17240) |
| stat total 21 | 48.2% [47.7, 48.8] (n = 31996) |
| stat total 22 | 53.5% [50.9, 56.2] (n = 2648) |
| submitted stance ATTACK | 45.6% [45.1, 46.1] (n = 39009) |
| submitted stance DEFENSE | 61.3% [60.4, 62.3] (n = 17905) |
| submitted stance SPEED | 46.9% [45.6, 48.2] (n = 10452) |
| Own ability decisive (all fighters) | 8.5% [8.2, 8.8] (n = 67282) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 228 | 154 | 95.5% [89.4, 98.1] (n = 154) | 78.1% [69.7, 84.6] (n = 228) | 100.0% [97.6, 100.0] (n = 154) | 66.9% [55.6, 76.5] (n = 154) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 172 | 101 | 94.1% [83.9, 98.0] (n = 101) | 75.0% [64.5, 83.2] (n = 172) | 100.0% [96.3, 100.0] (n = 101) | 33.7% [21.8, 48.0] (n = 101) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 292 | 175 | 91.4% [83.9, 95.6] (n = 175) | 76.4% [68.8, 82.6] (n = 292) | 100.0% [97.9, 100.0] (n = 175) | 17.7% [11.2, 27.0] (n = 175) | high |
| mage_chronomancer | Mage | STRONG | 17 | 264 | 177 | 88.7% [80.7, 93.7] (n = 177) | 70.5% [62.5, 77.3] (n = 264) | 98.9% [93.9, 99.8] (n = 177) | 36.2% [27.4, 45.9] (n = 177) | high |
| mage_storm_caller | Mage | STRONG | 18 | 604 | 441 | 88.2% [83.4, 91.7] (n = 441) | 58.4% [52.8, 63.9] (n = 604) | 100.0% [99.1, 100.0] (n = 441) | 30.2% [24.7, 36.2] (n = 441) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 582 | 427 | 86.9% [81.9, 90.6] (n = 427) | 72.0% [66.6, 76.8] (n = 582) | 98.1% [95.3, 99.3] (n = 427) | 15.2% [11.0, 20.7] (n = 427) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 608 | 407 | 85.0% [79.4, 89.3] (n = 407) | 64.8% [59.2, 70.0] (n = 608) | 96.6% [92.5, 98.5] (n = 407) | 28.0% [22.2, 34.6] (n = 407) | high |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 190 | 103 | 84.5% [72.1, 91.9] (n = 103) | 84.2% [75.7, 90.2] (n = 190) | 98.1% [89.8, 99.7] (n = 103) | 27.3% [17.3, 40.3] (n = 99) | high |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 214 | 144 | 83.3% [73.1, 90.2] (n = 144) | 60.7% [51.3, 69.4] (n = 214) | 100.0% [97.4, 100.0] (n = 144) | 36.1% [26.2, 47.3] (n = 144) | high |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 186 | 123 | 75.6% [63.6, 84.6] (n = 123) | 62.4% [52.4, 71.4] (n = 186) | 96.7% [88.9, 99.1] (n = 123) | 45.5% [33.7, 57.9] (n = 123) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 570 | 405 | 75.3% [69.0, 80.7] (n = 405) | 57.2% [51.3, 62.9] (n = 570) | 96.0% [92.5, 98.0] (n = 405) | 19.0% [14.4, 24.7] (n = 405) | high |
| mage_alchemist | Mage | STRONG | 18 | 380 | 246 | 75.2% [67.0, 81.9] (n = 246) | 63.9% [56.7, 70.6] (n = 380) | 98.4% [94.3, 99.6] (n = 246) | 19.5% [13.4, 27.5] (n = 246) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 714 | 461 | 74.2% [68.0, 79.5] (n = 461) | 64.7% [59.5, 69.5] (n = 714) | 49.9% [43.9, 55.9] (n = 461) | 10.6% [7.1, 15.6] (n = 461) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 668 | 514 | 71.6% [65.9, 76.7] (n = 514) | 58.7% [53.4, 63.7] (n = 668) | 91.8% [88.0, 94.5] (n = 514) | 20.8% [16.3, 26.1] (n = 514) | high |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 202 | 154 | 70.1% [58.8, 79.4] (n = 154) | 60.4% [50.8, 69.3] (n = 202) | 100.0% [97.6, 100.0] (n = 154) | 42.2% [31.8, 53.4] (n = 154) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 746 | 543 | 68.7% [63.0, 73.8] (n = 543) | 62.6% [57.6, 67.4] (n = 746) | 33.5% [28.6, 38.9] (n = 543) | 6.4% [4.1, 9.7] (n = 535) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2542 | 2220 | 67.7% [64.9, 70.4] (n = 2220) | 49.6% [47.1, 52.1] (n = 2542) | 99.3% [98.7, 99.7] (n = 2220) | 16.3% [14.4, 18.5] (n = 2192) | high |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 258 | 175 | 67.4% [57.3, 76.2] (n = 175) | 68.2% [60.1, 75.3] (n = 258) | 98.9% [93.8, 99.8] (n = 175) | 25.7% [17.9, 35.4] (n = 175) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1280 | 920 | 66.2% [61.9, 70.3] (n = 920) | 49.8% [46.1, 53.6] (n = 1280) | 91.1% [88.2, 93.3] (n = 920) | 42.4% [38.1, 46.9] (n = 900) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1964 | 1879 | 65.4% [62.3, 68.3] (n = 1879) | 54.3% [51.3, 57.2] (n = 1964) | 89.1% [86.9, 91.0] (n = 1879) | 14.5% [12.5, 16.8] (n = 1879) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 1998 | 1909 | 64.1% [61.1, 67.0] (n = 1909) | 53.4% [50.4, 56.4] (n = 1998) | 46.5% [42.8, 50.2] (n = 1909) | 9.3% [7.6, 11.4] (n = 1909) | high |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 692 | 464 | 63.8% [57.2, 69.9] (n = 464) | 56.4% [51.0, 61.5] (n = 692) | 17.2% [12.8, 22.8] (n = 464) | 3.2% [1.6, 6.3] (n = 464) | high |
| pirate_mutineer | Pirate | MODERATE | 19 | 1290 | 823 | 63.2% [58.4, 67.7] (n = 823) | 47.3% [43.5, 51.1] (n = 1290) | 39.0% [34.4, 43.8] (n = 823) | 5.1% [3.4, 7.7] (n = 823) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 1160 | 1100 | 63.0% [58.7, 67.1] (n = 1100) | 52.2% [48.4, 56.0] (n = 1160) | 52.9% [48.5, 57.3] (n = 1100) | 12.1% [9.7, 15.0] (n = 1100) | high |
| pirate_powder_monkey | Pirate | STRONG | 17 | 286 | 178 | 62.9% [53.0, 71.9] (n = 178) | 66.1% [58.0, 73.3] (n = 286) | 100.0% [97.9, 100.0] (n = 178) | 20.8% [13.9, 29.9] (n = 178) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 656 | 541 | 61.4% [55.7, 66.8] (n = 541) | 62.3% [57.2, 67.3] (n = 656) | 45.3% [39.6, 51.1] (n = 541) | 11.1% [7.9, 15.3] (n = 541) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 2072 | 1976 | 60.4% [57.2, 63.4] (n = 1976) | 50.2% [47.4, 53.1] (n = 2072) | 21.0% [18.5, 23.7] (n = 1976) | 4.8% [3.7, 6.3] (n = 1966) | high |
| ninja_silent_fang | Ninja | STRONG | 18 | 640 | 492 | 59.1% [53.1, 64.9] (n = 492) | 51.2% [45.8, 56.7] (n = 640) | 50.4% [44.0, 56.8] (n = 492) | 6.5% [4.1, 10.2] (n = 492) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 190 | 129 | 58.9% [47.0, 69.8] (n = 129) | 58.9% [49.4, 67.8] (n = 190) | 100.0% [97.1, 100.0] (n = 129) | 13.4% [7.1, 23.7] (n = 127) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 784 | 549 | 57.9% [51.8, 63.8] (n = 549) | 54.7% [49.9, 59.4] (n = 784) | 92.2% [88.0, 95.0] (n = 549) | 11.1% [8.1, 15.1] (n = 549) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 736 | 689 | 57.9% [52.6, 63.0] (n = 689) | 65.1% [60.0, 69.8] (n = 736) | 98.8% [97.1, 99.5] (n = 689) | 9.9% [7.4, 13.1] (n = 679) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 2026 | 1827 | 57.7% [54.4, 60.9] (n = 1827) | 58.7% [55.8, 61.6] (n = 2026) | 13.2% [11.2, 15.5] (n = 1827) | 2.8% [1.9, 4.0] (n = 1827) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 2042 | 1914 | 56.9% [53.7, 60.0] (n = 1914) | 57.8% [54.9, 60.7] (n = 2042) | 13.3% [11.2, 15.8] (n = 1914) | 2.4% [1.6, 3.5] (n = 1914) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 1218 | 851 | 56.6% [52.2, 61.0] (n = 851) | 52.8% [49.0, 56.5] (n = 1218) | 94.8% [92.3, 96.6] (n = 851) | 10.0% [7.6, 13.0] (n = 851) |  |
| knight_iron_charger | Knight | WEAK | 21 | 2080 | 1901 | 55.9% [52.7, 59.1] (n = 1901) | 56.0% [53.1, 58.8] (n = 2080) | 14.7% [12.3, 17.5] (n = 1901) | 2.1% [1.4, 3.2] (n = 1901) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 2778 | 2648 | 53.5% [50.9, 56.2] (n = 2648) | 47.3% [44.9, 49.8] (n = 2778) | 17.3% [15.1, 19.7] (n = 2648) | 2.0% [1.3, 2.9] (n = 2648) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 1366 | 861 | 51.9% [47.4, 56.4] (n = 861) | 40.3% [36.8, 43.8] (n = 1366) | 19.9% [16.3, 24.0] (n = 861) | 2.7% [1.5, 4.6] (n = 861) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1322 | 940 | 48.8% [44.4, 53.3] (n = 940) | 44.6% [40.9, 48.2] (n = 1322) | 37.1% [32.8, 41.6] (n = 940) | 9.3% [7.0, 12.1] (n = 940) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 2074 | 1903 | 47.9% [44.9, 51.0] (n = 1903) | 52.2% [49.3, 55.1] (n = 2074) | 99.3% [98.5, 99.6] (n = 1903) | 8.3% [6.7, 10.1] (n = 1903) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 2146 | 2064 | 47.6% [44.5, 50.7] (n = 2064) | 51.5% [48.7, 54.4] (n = 2146) | 31.5% [28.4, 34.7] (n = 2064) | 6.7% [5.3, 8.5] (n = 2064) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 2116 | 1946 | 45.7% [42.7, 48.7] (n = 1946) | 50.7% [47.7, 53.6] (n = 2116) | 10.5% [8.6, 12.7] (n = 1946) | 2.1% [1.4, 3.1] (n = 1946) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 2630 | 1804 | 45.5% [42.4, 48.5] (n = 1804) | 42.2% [39.7, 44.7] (n = 2630) | 90.0% [87.8, 91.8] (n = 1804) | 14.1% [12.0, 16.5] (n = 1804) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 2054 | 1901 | 43.9% [40.8, 47.0] (n = 1901) | 53.4% [50.4, 56.4] (n = 2054) | 15.5% [13.1, 18.2] (n = 1901) | 3.1% [2.1, 4.4] (n = 1901) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 2040 | 1608 | 43.8% [40.6, 47.1] (n = 1608) | 47.3% [44.5, 50.2] (n = 2040) | 59.8% [56.1, 63.3] (n = 1608) | 8.8% [7.1, 10.8] (n = 1608) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 252 | 157 | 42.7% [32.3, 53.7] (n = 157) | 51.2% [42.9, 59.5] (n = 252) | 100.0% [97.6, 100.0] (n = 157) | 13.4% [7.6, 22.5] (n = 157) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 2000 | 1863 | 42.5% [39.4, 45.6] (n = 1863) | 55.4% [52.5, 58.2] (n = 2000) | 37.0% [33.8, 40.3] (n = 1863) | 8.5% [6.9, 10.5] (n = 1863) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 2596 | 2222 | 40.9% [38.1, 43.7] (n = 2222) | 44.5% [42.1, 46.9] (n = 2596) | 45.7% [42.5, 48.9] (n = 2222) | 9.5% [7.9, 11.4] (n = 2222) | low |
| mage_star_sage | Mage | MODERATE | 20 | 2788 | 2425 | 40.8% [38.1, 43.6] (n = 2425) | 41.4% [39.0, 43.9] (n = 2788) | 45.7% [42.7, 48.7] (n = 2425) | 12.6% [10.8, 14.6] (n = 2425) | low |
| pirate_iron_hook | Pirate | WEAK | 21 | 1940 | 1765 | 40.8% [37.6, 44.1] (n = 1765) | 49.9% [46.9, 53.0] (n = 1940) | 18.4% [15.7, 21.3] (n = 1765) | 2.8% [1.9, 4.1] (n = 1765) | low |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 2078 | 1926 | 40.2% [37.1, 43.3] (n = 1926) | 47.0% [44.2, 49.8] (n = 2078) | 37.7% [34.5, 41.1] (n = 1926) | 7.9% [6.3, 9.9] (n = 1926) | low |
| mage_arcane_scholar | Mage | WEAK | 21 | 1950 | 1763 | 39.8% [36.7, 43.0] (n = 1763) | 48.7% [45.7, 51.7] (n = 1950) | 36.8% [34.0, 39.8] (n = 1763) | 7.7% [6.2, 9.5] (n = 1763) | low |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2586 | 2214 | 39.0% [36.2, 41.9] (n = 2214) | 42.3% [39.8, 44.8] (n = 2586) | 41.7% [38.7, 44.9] (n = 2214) | 7.2% [5.9, 8.8] (n = 2214) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2580 | 2197 | 38.5% [35.8, 41.3] (n = 2197) | 43.0% [40.5, 45.5] (n = 2580) | 12.5% [10.6, 14.7] (n = 2197) | 5.3% [4.1, 6.7] (n = 2197) | low |
| mage_battle_mage | Mage | WEAK | 21 | 2178 | 1987 | 36.8% [33.9, 39.8] (n = 1987) | 47.3% [44.4, 50.3] (n = 2178) | 14.1% [11.9, 16.6] (n = 1987) | 2.1% [1.4, 3.2] (n = 1987) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 2532 | 1759 | 34.8% [31.8, 37.9] (n = 1759) | 38.2% [35.8, 40.8] (n = 2532) | 0.0% [0.0, 0.2] (n = 1759) | 0.0% [0.0, 0.2] (n = 1759) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1268 | 1098 | 33.4% [29.8, 37.2] (n = 1098) | 42.9% [39.2, 46.7] (n = 1268) | 31.3% [27.8, 35.1] (n = 1098) | 2.7% [1.7, 4.3] (n = 1098) | low |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2732 | 2399 | 31.8% [29.3, 34.5] (n = 2399) | 39.9% [37.7, 42.2] (n = 2732) | 22.1% [19.6, 24.9] (n = 2399) | 4.1% [3.2, 5.4] (n = 2399) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 744 | 487 | 31.4% [25.8, 37.7] (n = 487) | 46.8% [41.9, 51.7] (n = 744) | 24.8% [19.7, 30.8] (n = 487) | 1.8% [0.8, 4.3] (n = 487) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 688 | 453 | 31.3% [25.7, 37.6] (n = 453) | 45.2% [39.9, 50.6] (n = 688) | 100.0% [99.2, 100.0] (n = 453) | 5.1% [3.0, 8.6] (n = 451) | low |
| mage_ley_walker | Mage | WEAK | 21 | 2028 | 1864 | 28.9% [25.9, 32.0] (n = 1864) | 44.3% [41.5, 47.2] (n = 2028) | 40.2% [36.8, 43.7] (n = 1864) | 9.2% [7.5, 11.2] (n = 1864) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2459 | 71.1% [68.5, 73.6] (n = 2459) | 24.1% [21.8, 26.5] (n = 2457) |
| flame-blade | universal | 5608 | 73.0% [71.4, 74.5] (n = 5608) | 29.6% [27.9, 31.3] (n = 5608) |
| iron-fortress | universal | 5032 | 61.6% [59.7, 63.5] (n = 5032) | 24.2% [22.6, 25.8] (n = 5032) |
| knight-aegis | Knight | 188 | 89.4% [81.6, 94.1] (n = 188) | 2.7% [0.9, 7.8] (n = 186) |
| knight-hold-the-line | Knight | 204 | 97.1% [91.8, 99.0] (n = 204) | 8.0% [4.3, 14.4] (n = 200) |
| knight-rally-banner | Knight | 225 | 99.1% [95.1, 99.8] (n = 225) | 10.7% [6.4, 17.4] (n = 225) |
| lightning-dash | universal | 2402 | 74.9% [72.3, 77.3] (n = 2402) | 27.2% [24.8, 29.8] (n = 2402) |
| mage-arcane-surge | Mage | 236 | 91.9% [85.9, 95.5] (n = 236) | 18.2% [12.4, 25.9] (n = 236) |
| mage-counterspell | Mage | 234 | 90.2% [84.0, 94.1] (n = 234) | 22.2% [15.6, 30.6] (n = 234) |
| mage-transmutation | Mage | 230 | 75.2% [66.4, 82.4] (n = 230) | 17.8% [12.2, 25.2] (n = 230) |
| mirror-curse | universal | 2497 | 60.9% [58.2, 63.5] (n = 2497) | 22.8% [20.6, 25.1] (n = 2495) |
| ninja-assassins-mark | Ninja | 266 | 89.5% [83.3, 93.5] (n = 266) | 12.8% [8.1, 19.5] (n = 266) |
| ninja-shadow-feint | Ninja | 246 | 82.5% [75.2, 88.0] (n = 246) | 32.1% [24.7, 40.6] (n = 246) |
| ninja-smoke-screen | Ninja | 215 | 94.9% [89.1, 97.7] (n = 215) | 17.7% [11.7, 25.8] (n = 215) |
| pirate-broadside | Pirate | 275 | 85.8% [79.2, 90.6] (n = 275) | 14.9% [10.0, 21.7] (n = 275) |
| pirate-plunder | Pirate | 282 | 94.0% [88.9, 96.8] (n = 282) | 16.3% [11.3, 22.9] (n = 282) |
| pirate-victory-rum | Pirate | 251 | 95.2% [89.9, 97.8] (n = 251) | 15.5% [10.3, 22.7] (n = 251) |
| spell-shield | universal | 2397 | 50.2% [47.6, 52.9] (n = 2397) | 4.4% [3.3, 5.7] (n = 2375) |
| time-snare | universal | 2266 | 71.2% [68.6, 73.7] (n = 2266) | 24.6% [22.2, 27.2] (n = 2266) |
| weakening-curse | universal | 2448 | 75.1% [72.6, 77.4] (n = 2448) | 29.8% [27.4, 32.4] (n = 2448) |

