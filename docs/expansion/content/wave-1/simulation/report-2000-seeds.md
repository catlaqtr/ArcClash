# Contract-v3 simulation report: E5 Wave 1 proposal (dev-e5-wave1)

> **Proposed Wave 1 content (provisional, not approved). Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave1` (content hash `4ea886fb9fbf…`) |
| Master seed | 20261209 |
| Seeds per pairing | 2000 |
| Decks | wave 1 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 26.1% [24.8, 27.4] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.5% [11.5, 13.5] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 33.2% [32.0, 34.5] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16261 |
| Duels per set | 3: 1133 (28.3%); 4: 1473 (36.8%); 5: 1394 (34.9%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16261) |
| Initial marker holder wins the set | 50.1% [49.8, 50.5] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.4, 50.7] (n = 16261) |
| Tie-breaks | FINAL_SPEED: 706 (4.3%); NONE: 15402 (94.7%); PRIORITY_MARKER: 153 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 9872 | 8052 | 52.8% [51.5, 54.2] (n = 8052) |
| Mage | 29634 | 9970 | 8102 | 46.4% [45.1, 47.8] (n = 8102) |
| Ninja | 30898 | 10334 | 8337 | 51.4% [50.0, 52.7] (n = 8337) |
| Pirate | 29750 | 9824 | 8031 | 49.4% [48.0, 50.8] (n = 8031) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1388 | 31.7% [28.7, 34.8] (n = 1388) |
| 2+2+1 | 1796 | 42.0% [39.2, 44.9] (n = 1796) |
| 3+1+1 | 1044 | 44.6% [40.7, 48.6] (n = 1044) |
| 3+2 | 2662 | 60.6% [58.5, 62.7] (n = 2662) |
| 4+1 | 982 | 61.7% [57.7, 65.6] (n = 982) |
| 5 | 128 | 93.0% [84.5, 97.0] (n = 128) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3542 |
| partnership qualifies | 1836 |
| two factions with two fighters, not partners | 2622 |

| Deck archetype | Set win rate |
|---|---|
| duo | 70.6% [67.7, 73.3] (n = 1546) |
| pair-duo | 54.4% [51.4, 57.5] (n = 1646) |
| quad | 42.8% [39.9, 45.8] (n = 1670) |
| random | 44.2% [41.1, 47.4] (n = 1512) |
| ready | 38.7% [35.8, 41.7] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32522 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12433 | 38.2% | 12433 | 0 | 0 | 48.3% [47.3, 49.3] (n = 12433) |
| tier II | 12300 | 37.8% | 12300 | 0 | 0 | 59.3% [58.3, 60.3] (n = 12300) |
| tier III | 455 | 1.4% | 455 | 0 | 0 | 80.7% [75.0, 85.3] (n = 455) |
| partnership | 6992 | 21.5% | 6992 | 0 | 0 | 61.2% [59.8, 62.6] (n = 6992) |
| pair same-faction | 6047 | 18.6% | 6047 | 0 | 0 | 58.6% [57.1, 60.1] (n = 6047) |
| pair cross-faction | 5241 | 16.1% | 5241 | 0 | 0 | 55.7% [54.0, 57.3] (n = 5241) |
| chain 1-faction | 1798 | 5.5% | 1798 | 0 | 0 | 71.2% [68.3, 73.9] (n = 1798) |
| chain 2-faction | 796 | 2.4% | 796 | 0 | 0 | 69.6% [65.1, 73.7] (n = 796) |
| chain 3-faction | 336 | 1.0% | 336 | 0 | 0 | 50.6% [43.1, 58.1] (n = 336) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11288 / 2930 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1132 (38.6%); pair same-faction: 1798 (61.4%) |
| Most selected synergies | ninja-pack-i (3375), ninja-pack-ii (3167), mage-circle-ii (3078), knight-guard-ii (3071), pirate-crew-i (3059), mage-circle-i (3012), knight-guard-i (2987), pirate-crew-ii (2984) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5399 (16.6%); 1: 12726 (39.1%); 2: 9519 (29.3%); 3: 4878 (15.0%) |
| Duel win rate with 0 synergies | 31.4% [29.8, 33.0] (n = 5399) |
| Duel win rate with 1 synergies | 45.8% [44.9, 46.8] (n = 12726) |
| Duel win rate with 2 synergies | 59.0% [57.8, 60.2] (n = 9519) |
| Duel win rate with 3 synergies | 63.8% [62.1, 65.5] (n = 4878) |
| Applied effects on a fighter | mean 3.11, sd 1.40 |
| Own sources with an applied effect | mean 2.20, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 21.0% [20.4, 21.6] (n = 27119) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 108; magic card: 36; own ability: 108; own magic: 36; own synergies: 4 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 269 (1.7%); no counter: 5398 (33.2%); one side's counter bonus applied: 10594 (65.1%) |
| The sole counter bonus wins the duel | 72.2% [71.0, 73.4] (n = 10594) |
| Counter cycle | normal: 16261 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 32.1% [31.6, 32.6] (n = 32522) |
| Side with magic wins | 60.4% [59.4, 61.5] (n = 10451) |
| Own magic decided the duel | 18.9% [17.9, 19.9] (n = 10415) |
| Suppressed committed magic | armor-shatter: 85; flame-blade: 104; iron-fortress: 54; knight-aegis: 22; knight-hold-the-line: 18; knight-rally-banner: 12; lightning-dash: 38; mage-arcane-surge: 32; mage-counterspell: 22; mage-transmutation: 20; mirror-curse: 52; ninja-assassins-mark: 26; ninja-shadow-feint: 22; ninja-smoke-screen: 17; pirate-broadside: 9; pirate-plunder: 28; pirate-victory-rum: 16; spell-shield: 66; time-snare: 52; weakening-curse: 44 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 995 | 58.6% [54.3, 62.7] (n = 995) |
| flame-blade | 1033 | 60.5% [56.4, 64.5] (n = 1033) |
| iron-fortress | 1094 | 67.6% [63.7, 71.4] (n = 1094) |
| knight-aegis | 395 | 57.2% [50.3, 63.8] (n = 395) |
| knight-hold-the-line | 226 | 64.2% [55.2, 72.2] (n = 226) |
| knight-rally-banner | 244 | 64.8% [56.0, 72.6] (n = 244) |
| lightning-dash | 666 | 68.8% [63.7, 73.4] (n = 666) |
| mage-arcane-surge | 396 | 63.9% [57.0, 70.2] (n = 396) |
| mage-counterspell | 219 | 61.2% [52.1, 69.6] (n = 219) |
| mage-transmutation | 282 | 45.0% [37.3, 53.1] (n = 282) |
| mirror-curse | 716 | 47.2% [42.2, 52.3] (n = 716) |
| ninja-assassins-mark | 423 | 58.6% [52.0, 64.9] (n = 423) |
| ninja-shadow-feint | 247 | 53.8% [45.1, 62.4] (n = 247) |
| ninja-smoke-screen | 229 | 63.8% [54.8, 71.8] (n = 229) |
| pirate-broadside | 268 | 62.7% [54.3, 70.4] (n = 268) |
| pirate-plunder | 364 | 74.5% [68.0, 80.0] (n = 364) |
| pirate-victory-rum | 256 | 63.3% [54.7, 71.1] (n = 256) |
| spell-shield | 1050 | 48.8% [44.6, 52.9] (n = 1050) |
| time-snare | 667 | 65.2% [60.1, 70.0] (n = 667) |
| weakening-curse | 681 | 66.5% [61.5, 71.2] (n = 681) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3307 (20.3%); chaotic-battlefield: 3247 (20.0%); heavy-fog: 3242 (19.9%); knights-kingdom: 3179 (19.5%); wind-festival: 3286 (20.2%) |
| Chosen by the previous loser | blood-moon: 2431; chaotic-battlefield: 2463; heavy-fog: 2464; knights-kingdom: 2433; wind-festival: 2470 |
| The chooser wins the duel | 47.3% [46.1, 48.6] (n = 12261) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.34, sd 5.26; max 61 |
| Loser's power | mean 28.29, sd 4.57 |
| Margin | mean 6.04, sd 4.70; max 33 |
| Final power quantiles (10/25/50/75/90%) | 24 / 27 / 31 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 63.2% [61.9, 64.5] (n = 8213) |
| strength MODERATE | 46.6% [45.8, 47.5] (n = 14273) |
| strength STRONG | 45.0% [43.4, 46.5] (n = 6565) |
| strength EXCEPTIONAL | 42.0% [39.9, 44.2] (n = 3471) |
| stat total 15 | 36.7% [33.6, 39.9] (n = 1691) |
| stat total 16 | 47.1% [43.9, 50.3] (n = 1780) |
| stat total 17 | 41.6% [38.5, 44.7] (n = 1754) |
| stat total 18 | 46.2% [44.4, 48.0] (n = 4811) |
| stat total 19 | 44.1% [42.8, 45.3] (n = 8227) |
| stat total 20 | 50.2% [48.6, 51.8] (n = 6046) |
| stat total 21 | 62.6% [61.1, 64.0] (n = 6410) |
| stat total 22 | 65.6% [62.5, 68.5] (n = 1803) |
| submitted stance ATTACK | 56.1% [55.1, 57.2] (n = 11065) |
| submitted stance DEFENSE | 50.4% [49.3, 51.5] (n = 10622) |
| submitted stance SPEED | 43.3% [42.3, 44.4] (n = 10835) |
| Own ability decisive (all fighters) | 10.9% [10.5, 11.4] (n = 32414) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 466 | 390 | 70.8% [64.1, 76.6] (n = 390) | 59.4% [53.2, 65.4] (n = 466) | 91.8% [87.1, 94.9] (n = 390) | 16.7% [12.2, 22.4] (n = 390) | high |
| mage_ley_walker | Mage | WEAK | 21 | 518 | 393 | 69.0% [62.2, 75.0] (n = 393) | 61.6% [55.8, 67.1] (n = 518) | 37.4% [30.9, 44.4] (n = 393) | 10.2% [6.7, 15.2] (n = 393) | high |
| knight_iron_charger | Knight | WEAK | 22 | 544 | 448 | 68.8% [62.5, 74.4] (n = 448) | 57.0% [51.4, 62.4] (n = 544) | 20.1% [15.4, 25.8] (n = 448) | 3.1% [1.5, 6.3] (n = 448) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 514 | 418 | 66.7% [60.3, 72.6] (n = 418) | 59.5% [53.8, 65.1] (n = 514) | 25.6% [20.2, 31.9] (n = 418) | 6.9% [4.2, 11.2] (n = 418) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 576 | 477 | 66.2% [60.0, 72.0] (n = 477) | 56.6% [51.0, 62.0] (n = 576) | 33.3% [27.7, 39.5] (n = 477) | 2.1% [0.9, 4.6] (n = 477) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 522 | 423 | 65.5% [58.9, 71.5] (n = 423) | 58.8% [53.0, 64.4] (n = 522) | 33.3% [27.4, 39.9] (n = 423) | 6.6% [4.0, 10.7] (n = 423) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 422 | 65.4% [58.8, 71.4] (n = 422) | 57.8% [52.0, 63.4] (n = 538) | 24.2% [19.0, 30.3] (n = 422) | 5.5% [3.2, 9.2] (n = 422) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 564 | 448 | 64.5% [58.1, 70.4] (n = 448) | 59.8% [54.2, 65.1] (n = 564) | 32.8% [27.1, 39.1] (n = 448) | 6.3% [3.8, 10.2] (n = 448) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 542 | 466 | 64.4% [58.1, 70.2] (n = 466) | 61.1% [55.3, 66.5] (n = 542) | 97.0% [93.9, 98.5] (n = 466) | 41.6% [35.5, 48.0] (n = 466) | high |
| knight_stone_wall | Knight | WEAK | 21 | 558 | 442 | 64.0% [57.6, 70.0] (n = 442) | 60.6% [55.0, 65.9] (n = 558) | 97.3% [94.2, 98.7] (n = 442) | 3.9% [2.2, 6.9] (n = 432) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 528 | 433 | 63.7% [57.2, 69.8] (n = 433) | 54.4% [48.5, 60.1] (n = 528) | 18.2% [13.7, 23.9] (n = 433) | 5.5% [3.3, 9.2] (n = 433) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 592 | 479 | 63.7% [57.5, 69.4] (n = 479) | 54.4% [49.0, 59.7] (n = 592) | 33.0% [27.3, 39.2] (n = 479) | 1.3% [0.4, 3.6] (n = 479) | high |
| mage_arcane_scholar | Mage | WEAK | 22 | 494 | 399 | 63.4% [56.7, 69.6] (n = 399) | 51.2% [45.2, 57.1] (n = 494) | 30.6% [24.7, 37.2] (n = 399) | 2.5% [1.1, 5.7] (n = 399) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 584 | 467 | 63.4% [57.2, 69.2] (n = 467) | 58.7% [53.3, 64.0] (n = 584) | 31.5% [25.9, 37.7] (n = 467) | 3.9% [2.1, 7.0] (n = 467) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 582 | 465 | 63.0% [56.7, 68.9] (n = 465) | 56.4% [50.8, 61.8] (n = 582) | 34.2% [28.4, 40.5] (n = 465) | 2.6% [1.2, 5.3] (n = 465) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 948 | 783 | 59.3% [54.4, 63.9] (n = 783) | 48.2% [44.0, 52.4] (n = 948) | 97.4% [95.4, 98.6] (n = 783) | 12.3% [9.4, 15.9] (n = 773) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 894 | 700 | 58.9% [53.7, 63.8] (n = 700) | 51.5% [47.0, 55.9] (n = 894) | 85.9% [81.8, 89.1] (n = 700) | 26.6% [22.3, 31.3] (n = 700) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 540 | 446 | 58.3% [51.9, 64.4] (n = 446) | 52.4% [46.8, 58.0] (n = 540) | 33.2% [27.5, 39.5] (n = 446) | 7.9% [5.0, 12.1] (n = 432) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 532 | 411 | 57.9% [51.1, 64.4] (n = 411) | 53.8% [48.0, 59.4] (n = 532) | 24.8% [19.5, 31.1] (n = 411) | 3.4% [1.7, 6.9] (n = 411) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 530 | 435 | 56.8% [50.3, 63.0] (n = 435) | 56.2% [50.5, 61.8] (n = 530) | 31.5% [25.7, 37.9] (n = 435) | 4.4% [2.4, 7.8] (n = 435) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 530 | 431 | 56.1% [49.6, 62.5] (n = 431) | 50.6% [44.8, 56.3] (n = 530) | 31.6% [25.8, 37.9] (n = 431) | 4.4% [2.4, 7.8] (n = 431) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 850 | 692 | 54.6% [49.5, 59.7] (n = 692) | 50.6% [46.2, 54.9] (n = 850) | 32.7% [27.9, 37.7] (n = 692) | 4.8% [3.0, 7.5] (n = 692) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 526 | 420 | 54.5% [48.3, 60.6] (n = 420) | 49.4% [43.9, 55.0] (n = 526) | 89.0% [84.1, 92.6] (n = 420) | 20.0% [15.4, 25.5] (n = 420) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 932 | 733 | 54.4% [49.5, 59.3] (n = 733) | 48.2% [44.0, 52.4] (n = 932) | 86.1% [82.2, 89.2] (n = 733) | 25.6% [21.5, 30.2] (n = 733) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 530 | 434 | 54.1% [47.6, 60.6] (n = 434) | 53.8% [48.0, 59.5] (n = 530) | 87.8% [82.8, 91.5] (n = 434) | 12.8% [9.0, 17.8] (n = 430) |  |
| mage_battle_mage | Mage | WEAK | 21 | 498 | 386 | 53.6% [46.8, 60.3] (n = 386) | 47.8% [41.9, 53.8] (n = 498) | 35.2% [29.1, 41.9] (n = 386) | 4.1% [2.1, 7.9] (n = 386) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 886 | 719 | 53.3% [48.2, 58.2] (n = 719) | 53.8% [49.4, 58.2] (n = 886) | 23.9% [19.9, 28.5] (n = 719) | 2.4% [1.2, 4.5] (n = 719) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 506 | 421 | 51.5% [45.0, 58.0] (n = 421) | 52.2% [46.3, 58.0] (n = 506) | 96.4% [93.1, 98.2] (n = 421) | 39.9% [33.7, 46.5] (n = 421) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 574 | 445 | 51.2% [44.9, 57.6] (n = 445) | 55.7% [50.2, 61.2] (n = 574) | 31.5% [25.7, 37.8] (n = 445) | 7.2% [4.5, 11.3] (n = 445) |  |
| mage_star_sage | Mage | MODERATE | 20 | 978 | 817 | 50.1% [45.3, 54.8] (n = 817) | 46.6% [42.5, 50.8] (n = 978) | 37.9% [33.4, 42.8] (n = 817) | 6.1% [4.2, 8.8] (n = 817) |  |
| mage_storm_caller | Mage | STRONG | 18 | 946 | 775 | 49.9% [45.2, 54.7] (n = 775) | 43.3% [39.4, 47.4] (n = 946) | 97.4% [95.3, 98.6] (n = 775) | 27.4% [23.3, 31.8] (n = 775) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 504 | 398 | 49.7% [42.9, 56.6] (n = 398) | 53.4% [47.5, 59.2] (n = 504) | 97.2% [94.0, 98.7] (n = 398) | 24.1% [18.7, 30.5] (n = 398) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 536 | 440 | 49.3% [43.0, 55.7] (n = 440) | 54.3% [48.6, 59.9] (n = 536) | 34.3% [28.4, 40.7] (n = 440) | 6.7% [4.1, 10.7] (n = 436) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 924 | 772 | 48.8% [43.9, 53.8] (n = 772) | 48.9% [44.7, 53.2] (n = 924) | 16.1% [12.8, 20.0] (n = 772) | 4.4% [2.8, 6.9] (n = 772) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 910 | 757 | 48.2% [43.3, 53.1] (n = 757) | 46.5% [42.3, 50.7] (n = 910) | 20.5% [16.8, 24.8] (n = 757) | 3.3% [1.9, 5.6] (n = 757) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 496 | 410 | 47.1% [40.5, 53.8] (n = 410) | 51.0% [45.1, 56.9] (n = 496) | 100.0% [99.1, 100.0] (n = 410) | 10.7% [7.1, 15.8] (n = 392) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 834 | 696 | 46.8% [41.7, 52.0] (n = 696) | 46.4% [42.0, 50.9] (n = 834) | 31.3% [26.6, 36.4] (n = 696) | 4.7% [3.0, 7.4] (n = 696) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 538 | 448 | 46.7% [40.4, 53.0] (n = 448) | 51.3% [45.6, 56.9] (n = 538) | 98.7% [96.2, 99.5] (n = 448) | 22.8% [17.9, 28.5] (n = 448) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 548 | 433 | 46.7% [40.2, 53.2] (n = 433) | 47.3% [41.7, 52.9] (n = 548) | 97.2% [94.1, 98.7] (n = 433) | 14.3% [10.4, 19.3] (n = 433) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 556 | 468 | 46.6% [40.3, 53.0] (n = 468) | 48.9% [43.3, 54.6] (n = 556) | 36.8% [30.8, 43.2] (n = 468) | 6.5% [4.0, 10.5] (n = 460) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 820 | 684 | 46.5% [41.4, 51.6] (n = 684) | 42.9% [38.5, 47.5] (n = 820) | 29.7% [25.1, 34.7] (n = 684) | 4.7% [2.9, 7.4] (n = 684) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 928 | 766 | 44.1% [39.3, 49.0] (n = 766) | 45.6% [41.4, 49.9] (n = 928) | 55.4% [50.3, 60.3] (n = 766) | 11.9% [9.1, 15.4] (n = 766) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 934 | 749 | 43.5% [38.6, 48.6] (n = 749) | 43.4% [39.3, 47.5] (n = 934) | 27.4% [23.2, 31.9] (n = 749) | 6.3% [4.3, 9.2] (n = 749) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 900 | 741 | 42.6% [37.9, 47.6] (n = 741) | 46.6% [42.3, 50.9] (n = 900) | 31.7% [27.1, 36.7] (n = 741) | 4.7% [3.0, 7.3] (n = 741) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 542 | 435 | 42.5% [36.2, 49.1] (n = 435) | 51.7% [46.0, 57.3] (n = 542) | 88.0% [83.0, 91.7] (n = 435) | 26.7% [21.4, 32.7] (n = 435) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 916 | 745 | 42.0% [37.2, 47.0] (n = 745) | 44.2% [40.0, 48.5] (n = 916) | 34.8% [30.2, 39.7] (n = 745) | 6.3% [4.3, 9.1] (n = 745) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 922 | 736 | 41.8% [37.0, 46.9] (n = 736) | 44.9% [40.7, 49.2] (n = 922) | 31.8% [27.3, 36.6] (n = 736) | 9.2% [6.8, 12.5] (n = 736) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 926 | 724 | 41.7% [36.8, 46.8] (n = 724) | 47.4% [43.2, 51.7] (n = 926) | 33.0% [28.4, 38.0] (n = 724) | 7.8% [5.5, 10.9] (n = 718) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 994 | 810 | 40.9% [36.3, 45.6] (n = 810) | 47.7% [43.7, 51.7] (n = 994) | 86.7% [82.9, 89.7] (n = 810) | 14.3% [11.3, 18.0] (n = 810) |  |
| mage_chronomancer | Mage | STRONG | 17 | 538 | 457 | 38.5% [32.5, 44.9] (n = 457) | 45.7% [40.1, 51.4] (n = 538) | 96.9% [93.8, 98.5] (n = 457) | 16.6% [12.5, 21.8] (n = 457) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 918 | 737 | 37.7% [32.9, 42.8] (n = 737) | 43.2% [39.1, 47.5] (n = 918) | 28.9% [24.5, 33.7] (n = 737) | 2.7% [1.5, 4.9] (n = 737) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 556 | 457 | 37.6% [31.6, 44.0] (n = 457) | 50.4% [44.8, 55.9] (n = 556) | 13.3% [9.5, 18.4] (n = 457) | 4.8% [2.7, 8.4] (n = 457) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 498 | 395 | 37.0% [30.5, 43.9] (n = 395) | 46.8% [40.9, 52.8] (n = 498) | 98.5% [95.6, 99.5] (n = 395) | 18.2% [13.4, 24.2] (n = 385) | low |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 970 | 773 | 36.2% [31.7, 41.0] (n = 773) | 42.5% [38.4, 46.6] (n = 970) | 86.8% [83.0, 89.8] (n = 773) | 29.4% [25.1, 34.0] (n = 769) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 516 | 440 | 36.1% [30.2, 42.6] (n = 440) | 42.2% [36.6, 48.1] (n = 516) | 97.7% [94.8, 99.0] (n = 440) | 18.4% [13.9, 24.0] (n = 440) | low |
| mage_alchemist | Mage | STRONG | 18 | 548 | 445 | 35.1% [29.2, 41.4] (n = 445) | 49.5% [43.9, 55.1] (n = 548) | 96.4% [93.1, 98.2] (n = 445) | 12.8% [9.0, 17.8] (n = 445) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 808 | 656 | 34.0% [29.1, 39.2] (n = 656) | 45.0% [40.6, 49.5] (n = 808) | 33.8% [29.1, 38.9] (n = 656) | 6.7% [4.5, 9.9] (n = 656) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 540 | 431 | 33.4% [27.6, 39.8] (n = 431) | 48.1% [42.5, 53.8] (n = 540) | 22.5% [17.5, 28.5] (n = 431) | 7.2% [4.5, 11.4] (n = 431) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 546 | 466 | 32.8% [27.2, 39.0] (n = 466) | 50.9% [45.3, 56.6] (n = 546) | 96.4% [93.2, 98.1] (n = 466) | 13.3% [9.6, 18.2] (n = 466) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 512 | 435 | 22.8% [17.8, 28.6] (n = 435) | 41.4% [35.7, 47.3] (n = 512) | 100.0% [99.1, 100.0] (n = 435) | 10.8% [7.3, 15.8] (n = 415) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 995 | 58.6% [54.3, 62.7] (n = 995) | 20.2% [17.0, 23.9] (n = 993) |
| flame-blade | universal | 1033 | 60.5% [56.4, 64.5] (n = 1033) | 19.5% [16.4, 23.0] (n = 1033) |
| iron-fortress | universal | 1094 | 67.6% [63.7, 71.4] (n = 1094) | 24.3% [20.9, 28.0] (n = 1094) |
| knight-aegis | Knight | 395 | 57.2% [50.3, 63.8] (n = 395) | 11.8% [8.1, 17.0] (n = 389) |
| knight-hold-the-line | Knight | 226 | 64.2% [55.2, 72.2] (n = 226) | 20.5% [14.3, 28.6] (n = 224) |
| knight-rally-banner | Knight | 244 | 64.8% [56.0, 72.6] (n = 244) | 19.7% [13.8, 27.2] (n = 244) |
| lightning-dash | universal | 666 | 68.8% [63.7, 73.4] (n = 666) | 23.3% [19.2, 27.9] (n = 666) |
| mage-arcane-surge | Mage | 396 | 63.9% [57.0, 70.2] (n = 396) | 22.7% [17.6, 28.9] (n = 396) |
| mage-counterspell | Mage | 219 | 61.2% [52.1, 69.6] (n = 219) | 15.1% [9.7, 22.7] (n = 219) |
| mage-transmutation | Mage | 282 | 45.0% [37.3, 53.1] (n = 282) | 11.0% [6.9, 17.0] (n = 282) |
| mirror-curse | universal | 716 | 47.2% [42.2, 52.3] (n = 716) | 9.7% [7.1, 13.1] (n = 714) |
| ninja-assassins-mark | Ninja | 423 | 58.6% [52.0, 64.9] (n = 423) | 17.5% [13.0, 23.1] (n = 423) |
| ninja-shadow-feint | Ninja | 247 | 53.8% [45.1, 62.4] (n = 247) | 32.0% [24.2, 41.0] (n = 247) |
| ninja-smoke-screen | Ninja | 229 | 63.8% [54.8, 71.8] (n = 229) | 23.6% [16.9, 31.9] (n = 229) |
| pirate-broadside | Pirate | 268 | 62.7% [54.3, 70.4] (n = 268) | 22.0% [15.9, 29.6] (n = 268) |
| pirate-plunder | Pirate | 364 | 74.5% [68.0, 80.0] (n = 364) | 32.1% [26.0, 39.0] (n = 364) |
| pirate-victory-rum | Pirate | 256 | 63.3% [54.7, 71.1] (n = 256) | 18.0% [12.3, 25.5] (n = 256) |
| spell-shield | universal | 1050 | 48.8% [44.6, 52.9] (n = 1050) | 6.9% [5.0, 9.4] (n = 1028) |
| time-snare | universal | 667 | 65.2% [60.1, 70.0] (n = 667) | 20.0% [16.1, 24.6] (n = 665) |
| weakening-curse | universal | 681 | 66.5% [61.5, 71.2] (n = 681) | 21.3% [17.3, 25.9] (n = 681) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 15886 |
| Duels per set | 3: 1309 (32.7%); 4: 1496 (37.4%); 5: 1195 (29.9%) |
| Seat 1 wins the set | 50.0% [49.7, 50.3] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.1] (n = 15886) |
| Initial marker holder wins the set | 50.0% [49.7, 50.3] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.5, 50.8] (n = 15886) |
| Tie-breaks | FINAL_SPEED: 804 (5.1%); NONE: 14873 (93.6%); PRIORITY_MARKER: 209 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 10162 | 8556 | 61.1% [59.8, 62.3] (n = 8556) |
| Mage | 29634 | 9438 | 7079 | 48.2% [46.7, 49.6] (n = 7079) |
| Ninja | 30898 | 10406 | 7907 | 45.3% [43.9, 46.6] (n = 7907) |
| Pirate | 29750 | 9994 | 8230 | 44.6% [43.2, 46.0] (n = 8230) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1678 | 25.7% [23.2, 28.4] (n = 1678) |
| 2+2+1 | 1848 | 39.9% [37.1, 42.7] (n = 1848) |
| 3+1+1 | 890 | 49.1% [44.9, 53.4] (n = 890) |
| 3+2 | 2618 | 67.2% [65.1, 69.2] (n = 2618) |
| 4+1 | 892 | 63.3% [59.0, 67.4] (n = 892) |
| 5 | 74 | 94.6% [82.3, 98.5] (n = 74) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3534 |
| partnership qualifies | 1866 |
| two factions with two fighters, not partners | 2600 |

| Deck archetype | Set win rate |
|---|---|
| duo | 81.0% [78.4, 83.3] (n = 1546) |
| pair-duo | 54.6% [51.5, 57.6] (n = 1646) |
| quad | 42.6% [39.7, 45.5] (n = 1670) |
| random | 45.2% [42.0, 48.4] (n = 1512) |
| ready | 28.0% [25.4, 30.9] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 31772 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12622 | 39.7% | 12622 | 0 | 0 | 49.0% [47.9, 50.0] (n = 12622) |
| tier II | 11087 | 34.9% | 11087 | 0 | 0 | 63.7% [62.6, 64.7] (n = 11087) |
| tier III | 258 | 0.8% | 258 | 0 | 0 | 83.7% [75.9, 89.4] (n = 258) |
| partnership | 6771 | 21.3% | 6771 | 0 | 0 | 66.8% [65.3, 68.3] (n = 6771) |
| pair same-faction | 5299 | 16.7% | 5299 | 0 | 0 | 64.3% [62.7, 65.9] (n = 5299) |
| pair cross-faction | 5169 | 16.3% | 5169 | 0 | 0 | 59.8% [58.1, 61.5] (n = 5169) |
| chain 1-faction | 1278 | 4.0% | 1278 | 0 | 0 | 76.1% [72.8, 79.0] (n = 1278) |
| chain 2-faction | 780 | 2.5% | 780 | 0 | 0 | 80.6% [76.5, 84.2] (n = 780) |
| chain 3-faction | 284 | 0.9% | 284 | 0 | 0 | 58.8% [50.7, 66.4] (n = 284) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 10468 / 2342 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1064 (45.4%); pair same-faction: 1278 (54.6%) |
| Most selected synergies | knight-guard-i (3359), pirate-crew-i (3178), ninja-pack-i (3117), knight-guard-ii (3019), ninja-pack-ii (2978), mage-circle-i (2968), pirate-crew-ii (2903), mage-circle-ii (2187) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5919 (18.6%); 1: 12752 (40.1%); 2: 8507 (26.8%); 3: 4594 (14.5%) |
| Duel win rate with 0 synergies | 25.6% [24.2, 27.1] (n = 5919) |
| Duel win rate with 1 synergies | 44.7% [43.8, 45.7] (n = 12752) |
| Duel win rate with 2 synergies | 64.2% [62.9, 65.4] (n = 8507) |
| Duel win rate with 3 synergies | 69.8% [68.0, 71.5] (n = 4594) |
| Applied effects on a fighter | mean 3.12, sd 1.36 |
| Own sources with an applied effect | mean 2.28, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 27.3% [26.6, 27.9] (n = 25845) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 15; magic card: 2; own ability: 15; own magic: 2; own synergies: 8 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 304 (1.9%); no counter: 7010 (44.1%); one side's counter bonus applied: 8572 (54.0%) |
| The sole counter bonus wins the duel | 78.9% [77.6, 80.1] (n = 8572) |
| Counter cycle | normal: 15886 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 50.4% [49.9, 50.8] (n = 31772) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 23.8% [23.0, 24.6] (n = 15998) |
| Suppressed committed magic | iron-fortress: 2; lightning-dash: 2; time-snare: 4; weakening-curse: 2 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1622 | 54.7% [51.5, 57.9] (n = 1622) |
| flame-blade | 3162 | 44.8% [42.7, 46.9] (n = 3162) |
| iron-fortress | 3242 | 50.9% [48.8, 53.0] (n = 3242) |
| knight-aegis | 12 | 66.7% [30.0, 90.3] (n = 12) |
| knight-hold-the-line | 16 | 75.0% [40.9, 92.9] (n = 16) |
| knight-rally-banner | 16 | 87.5% [52.9, 97.8] (n = 16) |
| lightning-dash | 1562 | 56.5% [53.1, 59.9] (n = 1562) |
| mage-arcane-surge | 4 | 100.0% [51.0, 100.0] (n = 4) |
| mage-counterspell | 10 | 100.0% [72.2, 100.0] (n = 10) |
| mage-transmutation | 10 | 80.0% [37.5, 96.4] (n = 10) |
| mirror-curse | 1620 | 41.1% [38.0, 44.3] (n = 1620) |
| ninja-assassins-mark | 10 | 80.0% [37.5, 96.4] (n = 10) |
| ninja-shadow-feint | 10 | 80.0% [37.5, 96.4] (n = 10) |
| ninja-smoke-screen | 12 | 83.3% [43.6, 97.0] (n = 12) |
| pirate-broadside | 18 | 72.2% [42.3, 90.2] (n = 18) |
| pirate-plunder | 18 | 88.9% [56.5, 98.0] (n = 18) |
| pirate-victory-rum | 12 | 100.0% [75.8, 100.0] (n = 12) |
| spell-shield | 1584 | 44.4% [41.3, 47.7] (n = 1584) |
| time-snare | 1470 | 51.2% [47.8, 54.5] (n = 1470) |
| weakening-curse | 1590 | 57.7% [54.4, 61.0] (n = 1590) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3213 (20.2%); chaotic-battlefield: 3163 (19.9%); heavy-fog: 3198 (20.1%); knights-kingdom: 3127 (19.7%); wind-festival: 3185 (20.0%) |
| Chosen by the previous loser | blood-moon: 2337; chaotic-battlefield: 2379; heavy-fog: 2420; knights-kingdom: 2381; wind-festival: 2369 |
| The chooser wins the duel | 47.1% [45.8, 48.5] (n = 11886) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.22, sd 4.80; max 57 |
| Loser's power | mean 32.14, sd 4.18 |
| Margin | mean 5.08, sd 3.93; max 25 |
| Final power quantiles (10/25/50/75/90%) | 28 / 31 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 53.9% [53.3, 54.5] (n = 20377) |
| strength MODERATE | 42.4% [41.3, 43.4] (n = 11001) |
| strength STRONG | 60.2% [53.3, 66.6] (n = 379) |
| strength EXCEPTIONAL | 100.0% [79.6, 100.0] (n = 15) |
| stat total 15 | 100.0% [34.2, 100.0] (n = 2) |
| stat total 16 | 100.0% [77.2, 100.0] (n = 13) |
| stat total 17 | 56.1% [35.5, 74.8] (n = 41) |
| stat total 18 | 60.7% [53.5, 67.4] (n = 338) |
| stat total 19 | 45.4% [43.1, 47.7] (n = 2811) |
| stat total 20 | 41.4% [40.0, 42.7] (n = 8190) |
| stat total 21 | 53.8% [53.0, 54.6] (n = 14269) |
| stat total 22 | 54.1% [52.6, 55.5] (n = 6108) |
| submitted stance ATTACK | 44.4% [43.7, 45.1] (n = 17706) |
| submitted stance DEFENSE | 63.6% [62.4, 64.7] (n = 9468) |
| submitted stance SPEED | 43.7% [41.9, 45.6] (n = 4598) |
| Own ability decisive (all fighters) | 8.4% [8.0, 8.8] (n = 31757) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 12 | 7 | 100.0% [64.6, 100.0] (n = 7) | 58.3% [26.3, 84.6] (n = 12) | 100.0% [64.6, 100.0] (n = 7) | 42.9% [11.3, 81.5] (n = 7) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 8 | 4 | 100.0% [51.0, 100.0] (n = 4) | 87.5% [55.6, 97.5] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [21.5, 78.5] (n = 4) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 294 | 127 | 78.0% [66.3, 86.4] (n = 127) | 60.9% [53.0, 68.2] (n = 294) | 55.1% [43.1, 66.6] (n = 127) | 19.7% [11.8, 31.0] (n = 127) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 116 | 59 | 76.3% [58.5, 88.0] (n = 59) | 62.9% [50.2, 74.1] (n = 116) | 100.0% [93.9, 100.0] (n = 59) | 25.4% [13.4, 42.9] (n = 59) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1038 | 873 | 74.5% [70.3, 78.2] (n = 873) | 64.1% [60.1, 67.9] (n = 1038) | 23.0% [19.4, 27.1] (n = 873) | 6.6% [4.7, 9.2] (n = 873) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 118 | 35 | 74.3% [51.5, 88.7] (n = 35) | 47.5% [35.3, 60.0] (n = 118) | 94.3% [73.7, 99.0] (n = 35) | 37.1% [19.1, 59.7] (n = 35) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 34 | 15 | 73.3% [38.7, 92.3] (n = 15) | 41.2% [21.6, 64.0] (n = 34) | 100.0% [79.6, 100.0] (n = 15) | 13.3% [2.4, 49.0] (n = 15) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 262 | 115 | 73.0% [61.0, 82.4] (n = 115) | 60.3% [52.0, 68.0] (n = 262) | 91.3% [81.2, 96.2] (n = 115) | 15.7% [8.6, 26.8] (n = 115) | high |
| mage_storm_caller | Mage | STRONG | 18 | 132 | 36 | 72.2% [49.1, 87.5] (n = 36) | 60.6% [49.1, 71.0] (n = 132) | 100.0% [90.4, 100.0] (n = 36) | 63.9% [41.8, 81.3] (n = 36) |  |
| knight_stone_wall | Knight | WEAK | 21 | 1050 | 1050 | 70.1% [66.3, 73.7] (n = 1050) | 62.6% [58.6, 66.4] (n = 1050) | 100.0% [99.6, 100.0] (n = 1050) | 13.4% [10.8, 16.4] (n = 1048) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1052 | 1044 | 65.8% [61.7, 69.7] (n = 1044) | 61.8% [57.9, 65.6] (n = 1052) | 15.7% [12.9, 19.0] (n = 1044) | 1.8% [1.0, 3.3] (n = 1044) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1324 | 1048 | 65.3% [61.1, 69.2] (n = 1048) | 45.0% [41.6, 48.5] (n = 1324) | 100.0% [99.6, 100.0] (n = 1048) | 16.1% [13.2, 19.4] (n = 1037) | high |
| knight_iron_charger | Knight | WEAK | 22 | 1538 | 1520 | 64.9% [61.6, 68.1] (n = 1520) | 62.4% [59.3, 65.3] (n = 1538) | 13.1% [10.9, 15.7] (n = 1520) | 2.0% [1.3, 3.3] (n = 1520) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1012 | 1002 | 62.6% [58.3, 66.7] (n = 1002) | 60.3% [56.2, 64.2] (n = 1012) | 87.4% [84.2, 90.1] (n = 1002) | 15.4% [12.6, 18.7] (n = 1002) | high |
| mage_alchemist | Mage | STRONG | 18 | 86 | 29 | 62.1% [37.7, 81.5] (n = 29) | 50.0% [36.1, 63.9] (n = 86) | 100.0% [88.3, 100.0] (n = 29) | 34.5% [15.9, 59.4] (n = 29) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1082 | 690 | 61.3% [56.2, 66.1] (n = 690) | 52.5% [48.6, 56.4] (n = 1082) | 67.4% [62.2, 72.2] (n = 690) | 15.7% [12.3, 19.8] (n = 690) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 518 | 252 | 60.7% [52.0, 68.8] (n = 252) | 47.9% [42.1, 53.7] (n = 518) | 90.1% [83.7, 94.1] (n = 252) | 49.6% [41.1, 58.1] (n = 252) |  |
| mage_arcane_scholar | Mage | WEAK | 22 | 1456 | 1448 | 58.6% [55.1, 62.0] (n = 1448) | 56.3% [53.0, 59.5] (n = 1456) | 79.1% [76.0, 81.9] (n = 1448) | 17.7% [15.2, 20.5] (n = 1448) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 124 | 35 | 57.1% [35.0, 76.7] (n = 35) | 42.7% [31.3, 55.0] (n = 124) | 94.3% [73.6, 99.0] (n = 35) | 34.3% [16.8, 57.4] (n = 35) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 1074 | 1058 | 55.0% [50.8, 59.1] (n = 1058) | 54.5% [50.6, 58.3] (n = 1074) | 35.9% [31.9, 40.2] (n = 1058) | 7.2% [5.3, 9.7] (n = 1058) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1036 | 834 | 54.6% [49.9, 59.1] (n = 834) | 55.5% [51.6, 59.3] (n = 1036) | 37.2% [32.6, 42.0] (n = 834) | 8.4% [6.2, 11.3] (n = 834) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 308 | 140 | 54.3% [42.8, 65.4] (n = 140) | 55.2% [47.5, 62.7] (n = 308) | 0.0% [0.0, 2.7] (n = 140) | 0.0% [0.0, 2.7] (n = 140) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 1106 | 959 | 53.6% [49.3, 57.9] (n = 959) | 57.1% [53.3, 60.9] (n = 1106) | 14.2% [11.3, 17.6] (n = 959) | 2.3% [1.3, 4.1] (n = 959) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 1586 | 1586 | 53.0% [49.8, 56.1] (n = 1586) | 57.8% [54.7, 60.8] (n = 1586) | 100.0% [99.8, 100.0] (n = 1586) | 14.8% [12.6, 17.2] (n = 1586) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 1054 | 1048 | 52.8% [48.7, 56.8] (n = 1048) | 54.5% [50.5, 58.4] (n = 1054) | 46.2% [41.9, 50.5] (n = 1048) | 8.0% [6.0, 10.7] (n = 1048) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 128 | 76 | 52.6% [37.3, 67.4] (n = 76) | 57.8% [45.6, 69.1] (n = 128) | 53.9% [38.7, 68.4] (n = 76) | 26.3% [15.1, 41.7] (n = 76) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 498 | 262 | 51.1% [42.9, 59.3] (n = 262) | 43.0% [37.2, 49.0] (n = 498) | 96.9% [92.8, 98.7] (n = 262) | 18.3% [12.7, 25.7] (n = 262) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 494 | 451 | 51.0% [44.6, 57.3] (n = 451) | 45.7% [39.9, 51.7] (n = 494) | 28.8% [23.3, 35.0] (n = 451) | 4.0% [2.1, 7.4] (n = 451) |  |
| mage_chronomancer | Mage | STRONG | 17 | 30 | 12 | 50.0% [18.8, 81.2] (n = 12) | 53.3% [30.1, 75.2] (n = 30) | 100.0% [75.8, 100.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 28 | 8 | 50.0% [15.0, 85.0] (n = 8) | 50.0% [26.8, 73.2] (n = 28) | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |  |
| mage_star_sage | Mage | MODERATE | 20 | 1504 | 1162 | 49.7% [45.7, 53.7] (n = 1162) | 40.3% [37.2, 43.5] (n = 1504) | 49.5% [45.5, 53.5] (n = 1162) | 16.4% [13.7, 19.6] (n = 1162) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 1018 | 849 | 48.8% [44.3, 53.3] (n = 849) | 54.1% [50.1, 58.1] (n = 1018) | 19.2% [15.7, 23.3] (n = 849) | 4.2% [2.7, 6.6] (n = 849) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 324 | 146 | 48.6% [37.8, 59.6] (n = 146) | 56.2% [48.6, 63.5] (n = 324) | 89.0% [79.8, 94.3] (n = 146) | 16.4% [9.9, 26.1] (n = 146) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1102 | 950 | 44.8% [40.6, 49.2] (n = 950) | 52.1% [48.2, 55.9] (n = 1102) | 16.1% [13.1, 19.6] (n = 950) | 2.2% [1.2, 3.9] (n = 950) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1098 | 954 | 44.3% [40.1, 48.7] (n = 954) | 49.8% [46.0, 53.6] (n = 1098) | 40.9% [36.5, 45.4] (n = 954) | 6.8% [4.9, 9.4] (n = 954) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 1410 | 719 | 44.2% [39.3, 49.3] (n = 719) | 39.2% [36.0, 42.5] (n = 1410) | 92.8% [89.6, 95.0] (n = 719) | 17.5% [14.0, 21.6] (n = 719) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 128 | 68 | 44.1% [29.0, 60.4] (n = 68) | 46.9% [35.2, 58.9] (n = 128) | 48.5% [32.9, 64.5] (n = 68) | 2.9% [0.5, 14.9] (n = 68) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 544 | 277 | 43.3% [35.5, 51.4] (n = 277) | 40.8% [35.3, 46.6] (n = 544) | 44.0% [36.2, 52.2] (n = 277) | 13.4% [8.8, 19.8] (n = 277) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1084 | 956 | 42.9% [38.6, 47.3] (n = 956) | 55.3% [51.3, 59.1] (n = 1084) | 13.1% [10.3, 16.5] (n = 956) | 1.4% [0.7, 2.8] (n = 956) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1154 | 1139 | 40.8% [37.0, 44.8] (n = 1139) | 54.2% [50.5, 57.9] (n = 1154) | 32.7% [28.9, 36.6] (n = 1139) | 6.5% [4.8, 8.8] (n = 1139) | low |
| ninja_night_hawk | Ninja | WEAK | 22 | 1572 | 1554 | 40.4% [37.2, 43.7] (n = 1554) | 52.8% [49.7, 55.8] (n = 1572) | 12.1% [10.0, 14.6] (n = 1554) | 1.4% [0.8, 2.4] (n = 1554) | low |
| knight_sun_lancer | Knight | MODERATE | 20 | 1366 | 1126 | 37.8% [34.1, 41.8] (n = 1126) | 40.5% [37.2, 43.9] (n = 1366) | 23.0% [19.8, 26.6] (n = 1126) | 3.2% [2.0, 5.0] (n = 1126) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 1346 | 706 | 37.5% [32.8, 42.6] (n = 706) | 36.3% [33.1, 39.7] (n = 1346) | 0.0% [0.0, 0.5] (n = 706) | 0.0% [0.0, 0.5] (n = 706) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 1384 | 1126 | 36.7% [32.9, 40.6] (n = 1126) | 38.5% [35.3, 41.9] (n = 1384) | 17.8% [14.9, 21.1] (n = 1126) | 6.8% [5.0, 9.2] (n = 1126) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 508 | 390 | 36.7% [30.2, 43.6] (n = 390) | 35.0% [29.6, 40.9] (n = 508) | 40.0% [33.3, 47.1] (n = 390) | 11.0% [7.4, 16.1] (n = 390) | low |
| mage_ley_walker | Mage | WEAK | 21 | 1020 | 863 | 36.0% [31.8, 40.6] (n = 863) | 50.6% [46.6, 54.6] (n = 1020) | 40.1% [35.6, 44.8] (n = 863) | 8.6% [6.3, 11.5] (n = 863) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 274 | 96 | 35.4% [23.8, 49.1] (n = 96) | 52.2% [44.0, 60.2] (n = 274) | 15.6% [8.0, 28.2] (n = 96) | 4.2% [1.1, 14.0] (n = 96) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 18 | 6 | 33.3% [6.1, 79.2] (n = 6) | 44.4% [18.9, 73.3] (n = 18) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 1488 | 1210 | 30.9% [27.4, 34.7] (n = 1210) | 39.2% [36.1, 42.3] (n = 1488) | 12.4% [10.0, 15.2] (n = 1210) | 1.4% [0.7, 2.7] (n = 1210) | low |
| pirate_storm_captain | Pirate | MODERATE | 20 | 1356 | 1093 | 30.1% [26.5, 34.0] (n = 1093) | 38.2% [35.0, 41.6] (n = 1356) | 18.6% [15.5, 22.1] (n = 1093) | 2.9% [1.8, 4.7] (n = 1093) | low |
| pirate_mutineer | Pirate | MODERATE | 19 | 528 | 165 | 27.9% [19.7, 37.8] (n = 165) | 37.1% [31.8, 42.8] (n = 528) | 7.9% [3.8, 15.6] (n = 165) | 1.8% [0.5, 6.8] (n = 165) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 568 | 202 | 27.7% [20.3, 36.6] (n = 202) | 35.2% [30.1, 40.7] (n = 568) | 0.0% [0.0, 1.9] (n = 202) | 0.0% [0.0, 1.9] (n = 202) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 312 | 93 | 17.2% [9.2, 29.8] (n = 93) | 48.7% [41.2, 56.3] (n = 312) | 0.0% [0.0, 4.0] (n = 93) | 0.0% [0.0, 4.0] (n = 93) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 280 | 95 | 14.7% [7.5, 26.8] (n = 95) | 46.8% [39.1, 54.6] (n = 280) | 100.0% [96.1, 100.0] (n = 95) | 2.2% [0.4, 11.2] (n = 93) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1622 | 54.7% [51.5, 57.9] (n = 1622) | 23.6% [20.8, 26.5] (n = 1622) |
| flame-blade | universal | 3162 | 44.8% [42.7, 46.9] (n = 3162) | 25.6% [23.7, 27.7] (n = 3162) |
| iron-fortress | universal | 3242 | 50.9% [48.8, 53.0] (n = 3242) | 25.2% [23.2, 27.3] (n = 3242) |
| knight-aegis | Knight | 12 | 66.7% [30.0, 90.3] (n = 12) | 25.0% [7.0, 59.6] (n = 12) |
| knight-hold-the-line | Knight | 16 | 75.0% [40.9, 92.9] (n = 16) | 25.0% [7.1, 59.1] (n = 16) |
| knight-rally-banner | Knight | 16 | 87.5% [52.9, 97.8] (n = 16) | 25.0% [7.1, 59.1] (n = 16) |
| lightning-dash | universal | 1562 | 56.5% [53.1, 59.9] (n = 1562) | 29.8% [26.8, 33.0] (n = 1562) |
| mage-arcane-surge | Mage | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| mage-counterspell | Mage | 10 | 100.0% [72.2, 100.0] (n = 10) | 60.0% [23.1, 88.2] (n = 10) |
| mage-transmutation | Mage | 10 | 80.0% [37.5, 96.4] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |
| mirror-curse | universal | 1620 | 41.1% [38.0, 44.3] (n = 1620) | 19.9% [17.4, 22.7] (n = 1620) |
| ninja-assassins-mark | Ninja | 10 | 80.0% [37.5, 96.4] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |
| ninja-shadow-feint | Ninja | 10 | 80.0% [37.5, 96.4] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |
| ninja-smoke-screen | Ninja | 12 | 83.3% [43.6, 97.0] (n = 12) | 33.3% [9.7, 70.0] (n = 12) |
| pirate-broadside | Pirate | 18 | 72.2% [42.3, 90.2] (n = 18) | 11.1% [2.0, 43.5] (n = 18) |
| pirate-plunder | Pirate | 18 | 88.9% [56.5, 98.0] (n = 18) | 55.6% [26.7, 81.1] (n = 18) |
| pirate-victory-rum | Pirate | 12 | 100.0% [75.8, 100.0] (n = 12) | 33.3% [9.7, 70.0] (n = 12) |
| spell-shield | universal | 1584 | 44.4% [41.3, 47.7] (n = 1584) | 13.8% [11.6, 16.3] (n = 1582) |
| time-snare | universal | 1470 | 51.2% [47.8, 54.5] (n = 1470) | 20.8% [18.1, 23.8] (n = 1470) |
| weakening-curse | universal | 1590 | 57.7% [54.4, 61.0] (n = 1590) | 27.2% [24.3, 30.3] (n = 1590) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16047 |
| Duels per set | 3: 1284 (32.1%); 4: 1385 (34.6%); 5: 1331 (33.3%) |
| Seat 1 wins the set | 50.2% [49.8, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.1% [49.9, 50.3] (n = 16047) |
| Initial marker holder wins the set | 50.7% [50.4, 51.1] (n = 4000) |
| Marker holder wins a duel | 51.2% [51.0, 51.4] (n = 16047) |
| Tie-breaks | FINAL_SPEED: 847 (5.3%); NONE: 14849 (92.5%); PRIORITY_MARKER: 351 (2.2%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 29718 | 9950 | 7971 | 64.6% [63.3, 66.0] (n = 7971) |
| Mage | 29634 | 9608 | 7666 | 45.2% [43.8, 46.6] (n = 7666) |
| Ninja | 30898 | 10274 | 8296 | 41.8% [40.5, 43.2] (n = 8296) |
| Pirate | 29750 | 10168 | 8161 | 48.5% [47.1, 49.9] (n = 8161) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 6 | 0.0% [0.0, 39.0] (n = 6) |
| 2+2+1 | 676 | 26.3% [22.2, 30.9] (n = 676) |
| 3+1+1 | 600 | 26.2% [21.8, 31.1] (n = 600) |
| 3+2 | 2646 | 49.3% [47.1, 51.5] (n = 2646) |
| 4+1 | 2084 | 42.5% [39.9, 45.1] (n = 2084) |
| 5 | 1988 | 74.2% [71.8, 76.5] (n = 1988) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4678 |
| partnership qualifies | 1830 |
| two factions with two fighters, not partners | 1492 |

| Deck archetype | Set win rate |
|---|---|
| duo | 69.1% [66.2, 71.9] (n = 1546) |
| pair-duo | 58.8% [55.8, 61.8] (n = 1646) |
| quad | 44.0% [41.1, 47.0] (n = 1670) |
| random | 44.7% [41.6, 47.9] (n = 1512) |
| ready | 33.9% [31.1, 36.9] (n = 1626) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32094 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 5088 | 15.9% | 5088 | 0 | 0 | 40.6% [39.0, 42.3] (n = 5088) |
| tier II | 17436 | 54.3% | 17436 | 0 | 0 | 48.8% [48.1, 49.5] (n = 17436) |
| tier III | 7881 | 24.6% | 7881 | 0 | 0 | 62.7% [61.3, 64.0] (n = 7881) |
| partnership | 7219 | 22.5% | 7219 | 0 | 0 | 51.7% [50.2, 53.3] (n = 7219) |
| pair same-faction | 8857 | 27.6% | 8857 | 0 | 0 | 50.5% [50.0, 51.0] (n = 8857) |
| pair cross-faction | 2204 | 6.9% | 2204 | 0 | 0 | 45.6% [43.0, 48.2] (n = 2204) |
| chain 1-faction | 10681 | 33.3% | 10681 | 0 | 0 | 55.9% [55.3, 56.5] (n = 10681) |
| chain 2-faction | 192 | 0.6% | 192 | 0 | 0 | 47.9% [38.3, 57.7] (n = 192) |
| chain 3-faction | 38 | 0.1% | 38 | 0 | 0 | 44.7% [25.6, 65.5] (n = 38) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11061 / 10911 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 230 (2.1%); pair same-faction: 10681 (97.9%) |
| Most selected synergies | ninja-pack-ii (4713), knight-guard-ii (4367), pirate-crew-ii (4282), mage-circle-ii (4074), hundred-shadows (2803), full-broadside (2758), grand-ritual (2615), unbroken-line (2505) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1078 (3.4%); 1: 7825 (24.4%); 2: 17802 (55.5%); 3: 5389 (16.8%) |
| Duel win rate with 0 synergies | 24.8% [21.9, 27.9] (n = 1078) |
| Duel win rate with 1 synergies | 45.0% [44.1, 45.9] (n = 7825) |
| Duel win rate with 2 synergies | 53.3% [52.7, 53.9] (n = 17802) |
| Duel win rate with 3 synergies | 51.5% [49.8, 53.2] (n = 5389) |
| Applied effects on a fighter | mean 3.64, sd 1.42 |
| Own sources with an applied effect | mean 2.65, sd 1.06 |
| Own synergies decided the duel (winner flips without them) | 35.7% [35.2, 36.2] (n = 30964) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 65; magic card: 33; own ability: 65; own magic: 33; own synergies: 52 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 233 (1.5%); no counter: 7261 (45.2%); one side's counter bonus applied: 8553 (53.3%) |
| The sole counter bonus wins the duel | 80.8% [79.6, 81.9] (n = 8553) |
| Counter cycle | normal: 16047 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 36.4% [36.0, 36.7] (n = 32094) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11670) |
| Own magic decided the duel | 20.4% [19.6, 21.4] (n = 11637) |
| Suppressed committed magic | armor-shatter: 79; flame-blade: 197; iron-fortress: 137; knight-aegis: 26; knight-hold-the-line: 20; knight-rally-banner: 11; lightning-dash: 83; mage-arcane-surge: 26; mage-counterspell: 20; mage-transmutation: 15; mirror-curse: 72; ninja-assassins-mark: 24; ninja-shadow-feint: 16; ninja-smoke-screen: 4; pirate-broadside: 20; pirate-plunder: 14; pirate-victory-rum: 25; spell-shield: 70; time-snare: 69; weakening-curse: 63 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 843 | 39.3% [35.0, 43.7] (n = 843) |
| flame-blade | 2385 | 50.7% [48.3, 53.2] (n = 2385) |
| iron-fortress | 1623 | 46.1% [43.1, 49.1] (n = 1623) |
| knight-aegis | 200 | 76.0% [67.0, 83.2] (n = 200) |
| knight-hold-the-line | 201 | 72.6% [63.2, 80.4] (n = 201) |
| knight-rally-banner | 215 | 91.6% [84.9, 95.5] (n = 215) |
| lightning-dash | 810 | 44.9% [40.4, 49.6] (n = 810) |
| mage-arcane-surge | 233 | 70.8% [62.3, 78.1] (n = 233) |
| mage-counterspell | 200 | 76.5% [67.5, 83.6] (n = 200) |
| mage-transmutation | 251 | 59.0% [50.5, 66.9] (n = 251) |
| mirror-curse | 898 | 40.2% [36.0, 44.5] (n = 898) |
| ninja-assassins-mark | 252 | 42.9% [34.6, 51.5] (n = 252) |
| ninja-shadow-feint | 214 | 53.7% [44.5, 62.8] (n = 214) |
| ninja-smoke-screen | 194 | 58.2% [48.6, 67.3] (n = 194) |
| pirate-broadside | 247 | 49.0% [40.5, 57.5] (n = 247) |
| pirate-plunder | 244 | 76.6% [68.6, 83.1] (n = 244) |
| pirate-victory-rum | 268 | 61.9% [53.8, 69.4] (n = 268) |
| spell-shield | 781 | 38.3% [33.8, 43.0] (n = 781) |
| time-snare | 768 | 42.4% [37.8, 47.2] (n = 768) |
| weakening-curse | 843 | 50.4% [45.9, 54.9] (n = 843) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3322 (20.7%); chaotic-battlefield: 3160 (19.7%); heavy-fog: 3133 (19.5%); knights-kingdom: 3174 (19.8%); wind-festival: 3258 (20.3%) |
| Chosen by the previous loser | blood-moon: 2446; chaotic-battlefield: 2376; heavy-fog: 2355; knights-kingdom: 2428; wind-festival: 2442 |
| The chooser wins the duel | 47.9% [46.6, 49.2] (n = 12047) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 39.11, sd 5.55; max 68 |
| Loser's power | mean 33.86, sd 4.59 |
| Margin | mean 5.25, sd 4.32; max 32 |
| Final power quantiles (10/25/50/75/90%) | 30 / 33 / 36 / 40 / 44 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 52.3% [51.5, 53.1] (n = 14569) |
| strength MODERATE | 45.3% [44.4, 46.2] (n = 13653) |
| strength STRONG | 57.9% [55.5, 60.2] (n = 2939) |
| strength EXCEPTIONAL | 56.8% [52.5, 61.0] (n = 933) |
| stat total 15 | 57.4% [51.2, 63.4] (n = 481) |
| stat total 16 | 56.2% [49.9, 62.3] (n = 452) |
| stat total 17 | 47.5% [42.3, 52.8] (n = 629) |
| stat total 18 | 60.7% [58.1, 63.3] (n = 2310) |
| stat total 19 | 46.7% [45.2, 48.2] (n = 6065) |
| stat total 20 | 44.2% [42.8, 45.6] (n = 7588) |
| stat total 21 | 50.9% [49.8, 51.9] (n = 10855) |
| stat total 22 | 56.7% [54.6, 58.6] (n = 3714) |
| submitted stance ATTACK | 44.9% [44.2, 45.6] (n = 18890) |
| submitted stance DEFENSE | 67.5% [66.3, 68.8] (n = 8484) |
| submitted stance SPEED | 38.9% [37.2, 40.8] (n = 4720) |
| Own ability decisive (all fighters) | 12.3% [11.9, 12.8] (n = 32029) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 180 | 90 | 90.0% [78.7, 95.6] (n = 90) | 73.9% [64.3, 81.6] (n = 180) | 100.0% [95.9, 100.0] (n = 90) | 53.3% [39.6, 66.6] (n = 90) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 484 | 347 | 85.3% [79.4, 89.7] (n = 347) | 65.5% [59.5, 71.0] (n = 484) | 96.5% [92.7, 98.4] (n = 347) | 21.9% [16.5, 28.4] (n = 347) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 270 | 154 | 79.9% [69.9, 87.2] (n = 154) | 69.3% [61.4, 76.1] (n = 270) | 100.0% [97.6, 100.0] (n = 154) | 29.2% [20.6, 39.6] (n = 154) | high |
| mage_storm_caller | Mage | STRONG | 18 | 476 | 363 | 78.8% [72.4, 84.0] (n = 363) | 49.6% [43.5, 55.7] (n = 476) | 97.8% [94.5, 99.1] (n = 363) | 49.9% [42.7, 57.0] (n = 363) | high |
| knight_stone_wall | Knight | WEAK | 21 | 828 | 755 | 75.1% [70.6, 79.1] (n = 755) | 70.5% [66.2, 74.5] (n = 828) | 99.7% [98.5, 100.0] (n = 755) | 11.6% [8.9, 15.0] (n = 751) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 488 | 319 | 73.7% [66.5, 79.7] (n = 319) | 53.5% [47.5, 59.4] (n = 488) | 95.0% [90.4, 97.4] (n = 319) | 45.5% [38.1, 53.0] (n = 319) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 224 | 121 | 72.7% [60.7, 82.1] (n = 121) | 54.5% [45.5, 63.2] (n = 224) | 100.0% [96.9, 100.0] (n = 121) | 59.5% [47.2, 70.7] (n = 121) | high |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 196 | 106 | 72.6% [59.8, 82.6] (n = 106) | 75.0% [65.9, 82.3] (n = 196) | 96.2% [87.2, 99.0] (n = 106) | 32.1% [21.0, 45.6] (n = 106) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 384 | 234 | 71.4% [62.9, 78.6] (n = 234) | 67.7% [61.1, 73.7] (n = 384) | 43.6% [35.2, 52.4] (n = 234) | 13.7% [8.7, 20.8] (n = 234) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 406 | 283 | 71.0% [63.2, 77.7] (n = 283) | 69.0% [62.4, 74.8] (n = 406) | 65.7% [57.7, 72.9] (n = 283) | 9.4% [5.7, 15.1] (n = 277) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 822 | 748 | 71.0% [66.3, 75.3] (n = 748) | 65.3% [60.9, 69.5] (n = 822) | 15.2% [11.9, 19.3] (n = 748) | 2.7% [1.5, 4.9] (n = 748) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1144 | 898 | 69.3% [64.9, 73.3] (n = 898) | 55.2% [51.5, 59.0] (n = 1144) | 97.3% [95.4, 98.5] (n = 898) | 14.4% [11.5, 17.9] (n = 888) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 838 | 688 | 69.0% [64.1, 73.6] (n = 688) | 68.7% [64.4, 72.7] (n = 838) | 13.7% [10.5, 17.6] (n = 688) | 2.9% [1.6, 5.2] (n = 688) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 672 | 594 | 69.0% [63.8, 73.8] (n = 594) | 58.8% [53.8, 63.6] (n = 672) | 75.8% [70.5, 80.3] (n = 594) | 17.7% [13.9, 22.3] (n = 594) | high |
| knight_iron_charger | Knight | WEAK | 22 | 1102 | 973 | 68.6% [64.4, 72.4] (n = 973) | 67.1% [63.4, 70.5] (n = 1102) | 9.1% [6.9, 12.0] (n = 973) | 0.7% [0.3, 1.9] (n = 973) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 376 | 292 | 66.4% [58.7, 73.4] (n = 292) | 52.4% [45.5, 59.2] (n = 376) | 81.2% [74.1, 86.7] (n = 292) | 25.3% [19.1, 32.8] (n = 292) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 1116 | 990 | 63.9% [59.8, 67.9] (n = 990) | 53.8% [49.9, 57.6] (n = 1116) | 99.2% [97.9, 99.7] (n = 990) | 14.5% [11.9, 17.7] (n = 990) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 818 | 745 | 62.7% [57.8, 67.4] (n = 745) | 58.4% [53.9, 62.8] (n = 818) | 87.1% [83.3, 90.2] (n = 745) | 12.9% [10.0, 16.5] (n = 745) | high |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 208 | 120 | 60.8% [48.2, 72.1] (n = 120) | 56.3% [46.9, 65.2] (n = 208) | 100.0% [96.9, 100.0] (n = 120) | 40.8% [29.4, 53.4] (n = 120) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 838 | 700 | 59.4% [54.3, 64.4] (n = 700) | 53.8% [49.3, 58.3] (n = 838) | 15.6% [12.1, 19.8] (n = 700) | 4.5% [2.8, 7.2] (n = 692) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 726 | 574 | 59.4% [53.8, 64.8] (n = 574) | 41.0% [36.4, 45.8] (n = 726) | 85.0% [80.4, 88.7] (n = 574) | 50.0% [44.3, 55.7] (n = 558) |  |
| mage_chronomancer | Mage | STRONG | 17 | 224 | 155 | 56.8% [45.8, 67.1] (n = 155) | 51.8% [42.8, 60.7] (n = 224) | 98.7% [93.0, 99.8] (n = 155) | 29.0% [20.4, 39.6] (n = 155) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 822 | 727 | 54.9% [49.9, 59.7] (n = 727) | 49.8% [45.3, 54.2] (n = 822) | 51.2% [45.9, 56.4] (n = 727) | 11.6% [8.7, 15.2] (n = 727) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 532 | 427 | 51.8% [45.1, 58.4] (n = 427) | 44.9% [39.3, 50.7] (n = 532) | 48.7% [42.3, 55.2] (n = 427) | 18.5% [13.9, 24.2] (n = 427) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 1164 | 892 | 51.3% [46.9, 55.8] (n = 892) | 44.5% [40.9, 48.2] (n = 1164) | 84.9% [81.2, 87.9] (n = 892) | 29.1% [25.1, 33.5] (n = 892) |  |
| mage_alchemist | Mage | STRONG | 18 | 290 | 184 | 51.1% [41.3, 60.8] (n = 184) | 45.9% [38.4, 53.5] (n = 290) | 100.0% [98.0, 100.0] (n = 184) | 28.8% [20.7, 38.5] (n = 184) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 818 | 687 | 50.8% [45.8, 55.8] (n = 687) | 52.3% [47.8, 56.8] (n = 818) | 17.8% [14.1, 22.2] (n = 687) | 5.1% [3.3, 7.8] (n = 687) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 180 | 117 | 50.4% [38.5, 62.3] (n = 117) | 55.6% [45.7, 65.0] (n = 180) | 100.0% [96.8, 100.0] (n = 117) | 23.1% [14.3, 35.1] (n = 117) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 886 | 760 | 49.6% [44.8, 54.4] (n = 760) | 46.5% [42.2, 50.9] (n = 886) | 12.0% [9.1, 15.6] (n = 760) | 2.9% [1.6, 5.0] (n = 760) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 1198 | 950 | 49.4% [45.1, 53.7] (n = 950) | 43.7% [40.1, 47.3] (n = 1198) | 72.2% [68.0, 76.1] (n = 950) | 17.7% [14.6, 21.3] (n = 950) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 434 | 275 | 49.1% [40.9, 57.3] (n = 275) | 35.0% [29.1, 41.4] (n = 434) | 83.3% [76.2, 88.5] (n = 275) | 25.1% [18.8, 32.7] (n = 275) |  |
| mage_arcane_scholar | Mage | WEAK | 22 | 970 | 821 | 48.0% [43.4, 52.6] (n = 821) | 53.2% [49.1, 57.2] (n = 970) | 16.9% [13.6, 20.9] (n = 821) | 3.9% [2.4, 6.2] (n = 821) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 778 | 574 | 47.0% [41.5, 52.7] (n = 574) | 39.8% [35.4, 44.5] (n = 778) | 61.5% [55.8, 66.9] (n = 574) | 14.4% [10.9, 18.8] (n = 570) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 1150 | 940 | 46.3% [41.9, 50.7] (n = 940) | 49.7% [46.0, 53.5] (n = 1150) | 70.4% [66.2, 74.4] (n = 940) | 15.0% [12.1, 18.4] (n = 940) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 404 | 319 | 45.5% [38.0, 53.1] (n = 319) | 53.0% [46.4, 59.5] (n = 404) | 19.4% [13.9, 26.5] (n = 319) | 4.4% [2.1, 8.8] (n = 319) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 756 | 565 | 44.2% [38.7, 50.0] (n = 565) | 45.4% [40.7, 50.1] (n = 756) | 36.5% [31.1, 42.2] (n = 565) | 11.5% [8.4, 15.6] (n = 565) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 1086 | 930 | 44.1% [39.8, 48.4] (n = 930) | 43.4% [39.7, 47.1] (n = 1086) | 12.3% [9.5, 15.7] (n = 930) | 0.4% [0.1, 1.6] (n = 930) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 166 | 89 | 43.8% [30.4, 58.2] (n = 89) | 49.4% [39.2, 59.7] (n = 166) | 75.3% [61.0, 85.6] (n = 89) | 35.6% [23.3, 50.3] (n = 87) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 840 | 698 | 43.7% [38.7, 48.9] (n = 698) | 53.2% [48.7, 57.7] (n = 840) | 13.2% [10.0, 17.1] (n = 698) | 2.6% [1.4, 4.8] (n = 698) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 792 | 666 | 43.4% [38.3, 48.6] (n = 666) | 59.3% [54.7, 63.8] (n = 792) | 38.9% [33.8, 44.2] (n = 666) | 10.8% [7.9, 14.5] (n = 666) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 682 | 495 | 42.8% [36.9, 49.0] (n = 495) | 52.2% [47.2, 57.1] (n = 682) | 75.6% [69.7, 80.6] (n = 495) | 8.3% [5.5, 12.3] (n = 495) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 814 | 666 | 41.4% [36.5, 46.6] (n = 666) | 46.7% [42.2, 51.2] (n = 814) | 55.0% [49.6, 60.2] (n = 666) | 13.1% [10.0, 16.9] (n = 666) |  |
| mage_star_sage | Mage | MODERATE | 20 | 1238 | 1066 | 41.2% [37.2, 45.2] (n = 1066) | 41.2% [37.7, 44.7] (n = 1238) | 41.2% [37.1, 45.4] (n = 1066) | 15.5% [12.7, 18.7] (n = 1066) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 884 | 768 | 40.9% [36.2, 45.7] (n = 768) | 44.0% [39.7, 48.4] (n = 884) | 37.5% [32.8, 42.5] (n = 768) | 8.2% [5.9, 11.2] (n = 768) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 430 | 319 | 40.8% [33.4, 48.5] (n = 319) | 41.9% [35.7, 48.3] (n = 430) | 76.8% [69.7, 82.7] (n = 319) | 10.4% [6.6, 15.9] (n = 317) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 256 | 153 | 39.9% [29.7, 50.9] (n = 153) | 49.2% [41.2, 57.3] (n = 256) | 85.6% [76.3, 91.7] (n = 153) | 22.2% [14.7, 32.2] (n = 153) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 754 | 593 | 39.5% [34.3, 44.9] (n = 593) | 39.1% [34.6, 43.8] (n = 754) | 38.1% [32.9, 43.6] (n = 593) | 14.7% [11.3, 18.9] (n = 593) | low |
| mage_battle_mage | Mage | WEAK | 21 | 892 | 750 | 39.3% [34.7, 44.1] (n = 750) | 50.9% [46.6, 55.2] (n = 892) | 12.8% [9.8, 16.5] (n = 750) | 1.9% [0.9, 3.8] (n = 750) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 192 | 137 | 38.0% [27.5, 49.6] (n = 137) | 45.8% [36.7, 55.2] (n = 192) | 100.0% [97.3, 100.0] (n = 137) | 28.5% [19.4, 39.7] (n = 137) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 1158 | 933 | 37.0% [32.8, 41.3] (n = 933) | 42.2% [38.7, 45.9] (n = 1158) | 8.1% [6.0, 10.9] (n = 933) | 3.8% [2.4, 5.9] (n = 933) | low |
| pirate_salt_scout | Pirate | WEAK | 21 | 884 | 795 | 35.5% [31.0, 40.2] (n = 795) | 47.5% [43.2, 51.9] (n = 884) | 31.1% [26.7, 35.8] (n = 795) | 8.6% [6.2, 11.7] (n = 795) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 502 | 395 | 34.4% [28.2, 41.3] (n = 395) | 33.5% [28.1, 39.3] (n = 502) | 61.3% [54.4, 67.8] (n = 395) | 12.7% [8.7, 18.0] (n = 395) | low |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 1204 | 1039 | 32.5% [28.7, 36.6] (n = 1039) | 37.7% [34.2, 41.3] (n = 1204) | 35.5% [31.5, 39.7] (n = 1039) | 8.3% [6.2, 10.9] (n = 1039) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 258 | 166 | 29.5% [21.1, 39.6] (n = 166) | 46.1% [38.0, 54.4] (n = 258) | 98.8% [93.5, 99.8] (n = 166) | 7.2% [3.4, 14.8] (n = 166) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 1146 | 870 | 28.9% [24.9, 33.2] (n = 870) | 36.0% [32.5, 39.7] (n = 1146) | 0.0% [0.0, 0.4] (n = 870) | 0.0% [0.0, 0.4] (n = 870) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 742 | 631 | 26.0% [21.7, 30.8] (n = 631) | 40.0% [35.5, 44.8] (n = 742) | 24.6% [20.1, 29.6] (n = 631) | 2.7% [1.4, 5.0] (n = 631) | low |
| mage_ley_walker | Mage | WEAK | 21 | 846 | 702 | 25.5% [21.3, 30.2] (n = 702) | 48.0% [43.6, 52.4] (n = 846) | 43.0% [37.9, 48.3] (n = 702) | 8.1% [5.7, 11.4] (n = 702) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 228 | 154 | 25.3% [17.0, 35.9] (n = 154) | 40.8% [32.3, 49.8] (n = 228) | 97.4% [91.0, 99.3] (n = 154) | 8.4% [4.1, 16.6] (n = 154) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 418 | 293 | 20.1% [14.5, 27.2] (n = 293) | 45.5% [39.1, 52.0] (n = 418) | 64.8% [56.9, 72.0] (n = 293) | 8.6% [5.1, 14.1] (n = 291) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 386 | 299 | 18.7% [13.4, 25.6] (n = 299) | 44.3% [37.7, 51.1] (n = 386) | 100.0% [98.7, 100.0] (n = 299) | 7.6% [4.4, 13.0] (n = 288) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 843 | 39.3% [35.0, 43.7] (n = 843) | 13.1% [10.2, 16.5] (n = 842) |
| flame-blade | universal | 2385 | 50.7% [48.3, 53.2] (n = 2385) | 23.9% [21.7, 26.3] (n = 2385) |
| iron-fortress | universal | 1623 | 46.1% [43.1, 49.1] (n = 1623) | 19.8% [17.3, 22.6] (n = 1623) |
| knight-aegis | Knight | 200 | 76.0% [67.0, 83.2] (n = 200) | 9.6% [5.3, 16.8] (n = 198) |
| knight-hold-the-line | Knight | 201 | 72.6% [63.2, 80.4] (n = 201) | 18.4% [12.2, 26.8] (n = 201) |
| knight-rally-banner | Knight | 215 | 91.6% [84.9, 95.5] (n = 215) | 21.4% [14.6, 30.3] (n = 215) |
| lightning-dash | universal | 810 | 44.9% [40.4, 49.6] (n = 810) | 18.9% [15.4, 22.9] (n = 810) |
| mage-arcane-surge | Mage | 233 | 70.8% [62.3, 78.1] (n = 233) | 34.3% [26.5, 43.2] (n = 233) |
| mage-counterspell | Mage | 200 | 76.5% [67.5, 83.6] (n = 200) | 43.0% [34.0, 52.5] (n = 200) |
| mage-transmutation | Mage | 251 | 59.0% [50.5, 66.9] (n = 251) | 17.5% [12.0, 24.9] (n = 251) |
| mirror-curse | universal | 898 | 40.2% [36.0, 44.5] (n = 898) | 21.0% [17.5, 24.8] (n = 892) |
| ninja-assassins-mark | Ninja | 252 | 42.9% [34.6, 51.5] (n = 252) | 15.9% [10.5, 23.3] (n = 252) |
| ninja-shadow-feint | Ninja | 214 | 53.7% [44.5, 62.8] (n = 214) | 39.3% [30.7, 48.5] (n = 214) |
| ninja-smoke-screen | Ninja | 194 | 58.2% [48.6, 67.3] (n = 194) | 18.6% [12.3, 27.0] (n = 194) |
| pirate-broadside | Pirate | 247 | 49.0% [40.5, 57.5] (n = 247) | 15.8% [10.6, 22.9] (n = 247) |
| pirate-plunder | Pirate | 244 | 76.6% [68.6, 83.1] (n = 244) | 40.6% [32.5, 49.2] (n = 244) |
| pirate-victory-rum | Pirate | 268 | 61.9% [53.8, 69.4] (n = 268) | 20.9% [15.1, 28.2] (n = 268) |
| spell-shield | universal | 781 | 38.3% [33.8, 43.0] (n = 781) | 10.0% [7.4, 13.5] (n = 757) |
| time-snare | universal | 768 | 42.4% [37.8, 47.2] (n = 768) | 16.1% [13.0, 19.9] (n = 768) |
| weakening-curse | universal | 843 | 50.4% [45.9, 54.9] (n = 843) | 20.2% [16.7, 24.1] (n = 843) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 31170 |
| Duels per set | 3: 3146 (39.3%); 4: 2538 (31.7%); 5: 2316 (29.0%) |
| Seat 1 wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Seat 1 wins a duel | 50.1% [50.0, 50.2] (n = 31170) |
| Initial marker holder wins the set | 49.9% [49.7, 50.1] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 31170) |
| Tie-breaks | FINAL_SPEED: 1150 (3.7%); NONE: 29768 (95.5%); PRIORITY_MARKER: 252 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 20034 | 16205 | 54.7% [53.8, 55.6] (n = 16205) |
| Mage | 59268 | 19408 | 14735 | 46.3% [45.3, 47.3] (n = 14735) |
| Ninja | 61796 | 20740 | 15621 | 48.4% [47.5, 49.4] (n = 15621) |
| Pirate | 59500 | 19818 | 15779 | 50.2% [49.2, 51.1] (n = 15779) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 3066 | 36.7% [34.6, 38.9] (n = 3066) |
| 2+2+1 | 3644 | 43.7% [41.8, 45.7] (n = 3644) |
| 3+1+1 | 1934 | 46.0% [43.1, 48.9] (n = 1934) |
| 3+2 | 5280 | 59.2% [57.7, 60.8] (n = 5280) |
| 4+1 | 1874 | 59.4% [56.4, 62.3] (n = 1874) |
| 5 | 202 | 74.3% [64.8, 81.9] (n = 202) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 7076 |
| partnership qualifies | 3702 |
| two factions with two fighters, not partners | 5222 |

| Deck archetype | Set win rate |
|---|---|
| duo | 69.7% [67.8, 71.6] (n = 3092) |
| pair-duo | 53.0% [51.1, 54.9] (n = 3292) |
| quad | 44.3% [42.5, 46.2] (n = 3340) |
| random | 45.2% [43.2, 47.2] (n = 3024) |
| ready | 38.4% [36.5, 40.5] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 62340 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 24301 | 39.0% | 24301 | 0 | 0 | 49.5% [48.8, 50.2] (n = 24301) |
| tier II | 22470 | 36.0% | 22470 | 0 | 0 | 58.0% [57.3, 58.7] (n = 22470) |
| tier III | 787 | 1.3% | 787 | 0 | 0 | 65.2% [60.0, 70.0] (n = 787) |
| partnership | 13203 | 21.2% | 13203 | 0 | 0 | 60.9% [59.8, 62.0] (n = 13203) |
| pair same-faction | 10952 | 17.6% | 10952 | 0 | 0 | 58.9% [57.8, 60.0] (n = 10952) |
| pair cross-faction | 10124 | 16.2% | 10124 | 0 | 0 | 55.9% [54.7, 57.1] (n = 10124) |
| chain 1-faction | 2968 | 4.8% | 2968 | 0 | 0 | 68.1% [65.8, 70.3] (n = 2968) |
| chain 2-faction | 1390 | 2.2% | 1390 | 0 | 0 | 73.7% [70.5, 76.7] (n = 1390) |
| chain 3-faction | 591 | 0.9% | 591 | 0 | 0 | 59.4% [53.7, 64.8] (n = 591) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21076 / 4949 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1981 (40.0%); pair same-faction: 2968 (60.0%) |
| Most selected synergies | ninja-pack-i (6229), knight-guard-i (6223), pirate-crew-i (6029), ninja-pack-ii (5897), knight-guard-ii (5824), mage-circle-i (5820), pirate-crew-ii (5704), mage-circle-ii (5045) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 11030 (17.7%); 1: 24812 (39.8%); 2: 17520 (28.1%); 3: 8978 (14.4%) |
| Duel win rate with 0 synergies | 34.4% [33.3, 35.6] (n = 11030) |
| Duel win rate with 1 synergies | 45.8% [45.1, 46.5] (n = 24812) |
| Duel win rate with 2 synergies | 58.6% [57.7, 59.5] (n = 17520) |
| Duel win rate with 3 synergies | 64.0% [62.6, 65.3] (n = 8978) |
| Applied effects on a fighter | mean 3.12, sd 1.38 |
| Own sources with an applied effect | mean 2.25, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 19.6% [19.2, 20.1] (n = 51290) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 106; magic card: 80; own ability: 106; own magic: 80; own synergies: 20 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 903 (2.9%); no counter: 10193 (32.7%); one side's counter bonus applied: 20074 (64.4%) |
| The sole counter bonus wins the duel | 71.6% [70.7, 72.4] (n = 20074) |
| Counter cycle | normal: 31170 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.9% [41.6, 42.2] (n = 62340) |
| Side with magic wins | 63.3% [62.7, 63.9] (n = 26098) |
| Own magic decided the duel | 17.3% [16.7, 17.9] (n = 26018) |
| Suppressed committed magic | armor-shatter: 96; flame-blade: 200; iron-fortress: 228; knight-aegis: 6; knight-hold-the-line: 6; knight-rally-banner: 2; lightning-dash: 104; mage-arcane-surge: 8; mage-counterspell: 6; mage-transmutation: 9; mirror-curse: 134; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 6; pirate-plunder: 4; pirate-victory-rum: 2; spell-shield: 117; time-snare: 112; weakening-curse: 110 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2579 | 67.7% [65.2, 70.0] (n = 2579) |
| flame-blade | 4165 | 67.7% [65.8, 69.5] (n = 4165) |
| iron-fortress | 4301 | 67.6% [65.7, 69.4] (n = 4301) |
| knight-aegis | 359 | 31.8% [25.3, 39.0] (n = 359) |
| knight-hold-the-line | 258 | 48.8% [40.7, 57.0] (n = 258) |
| knight-rally-banner | 246 | 59.3% [50.6, 67.5] (n = 246) |
| lightning-dash | 2207 | 73.2% [70.7, 75.5] (n = 2207) |
| mage-arcane-surge | 407 | 50.1% [43.4, 56.8] (n = 407) |
| mage-counterspell | 223 | 43.5% [34.6, 52.8] (n = 223) |
| mage-transmutation | 293 | 27.3% [20.8, 35.0] (n = 293) |
| mirror-curse | 2348 | 56.0% [53.3, 58.6] (n = 2348) |
| ninja-assassins-mark | 434 | 41.2% [35.0, 47.8] (n = 434) |
| ninja-shadow-feint | 248 | 48.8% [40.5, 57.2] (n = 248) |
| ninja-smoke-screen | 232 | 52.6% [43.4, 61.6] (n = 232) |
| pirate-broadside | 251 | 47.8% [39.4, 56.4] (n = 251) |
| pirate-plunder | 344 | 69.2% [62.0, 75.5] (n = 344) |
| pirate-victory-rum | 248 | 48.8% [40.2, 57.5] (n = 248) |
| spell-shield | 2621 | 54.1% [51.5, 56.8] (n = 2621) |
| time-snare | 2102 | 69.4% [66.6, 72.0] (n = 2102) |
| weakening-curse | 2232 | 70.4% [67.8, 72.9] (n = 2232) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6369 (20.4%); chaotic-battlefield: 6202 (19.9%); heavy-fog: 6289 (20.2%); knights-kingdom: 6066 (19.5%); wind-festival: 6244 (20.0%) |
| Chosen by the previous loser | blood-moon: 4617; chaotic-battlefield: 4634; heavy-fog: 4733; knights-kingdom: 4574; wind-festival: 4612 |
| The chooser wins the duel | 42.7% [41.8, 43.6] (n = 23170) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.35, sd 4.91; max 63 |
| Loser's power | mean 29.76, sd 4.51 |
| Margin | mean 6.59, sd 4.90; max 32 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 64.5% [63.8, 65.1] (n = 28004) |
| strength MODERATE | 41.8% [41.1, 42.5] (n = 24400) |
| strength STRONG | 30.3% [28.8, 31.9] (n = 6584) |
| strength EXCEPTIONAL | 27.4% [25.3, 29.6] (n = 3352) |
| stat total 15 | 23.2% [20.5, 26.3] (n = 1627) |
| stat total 16 | 31.3% [28.3, 34.4] (n = 1725) |
| stat total 17 | 27.6% [24.8, 30.7] (n = 1747) |
| stat total 18 | 31.3% [29.5, 33.2] (n = 4837) |
| stat total 19 | 35.0% [33.8, 36.2] (n = 10526) |
| stat total 20 | 47.0% [46.0, 48.0] (n = 13874) |
| stat total 21 | 61.5% [60.7, 62.3] (n = 20173) |
| stat total 22 | 72.1% [70.8, 73.4] (n = 7831) |
| submitted stance ATTACK | 52.4% [51.8, 53.1] (n = 27917) |
| submitted stance DEFENSE | 58.5% [57.7, 59.3] (n = 19564) |
| submitted stance SPEED | 34.3% [33.3, 35.3] (n = 14859) |
| Own ability decisive (all fighters) | 8.1% [7.8, 8.4] (n = 62234) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_stone_wall | Knight | WEAK | 21 | 1608 | 1497 | 74.5% [71.5, 77.4] (n = 1497) | 64.6% [61.6, 67.4] (n = 1608) | 98.3% [97.1, 99.0] (n = 1497) | 5.0% [3.7, 6.7] (n = 1461) | high |
| mage_arcane_scholar | Mage | WEAK | 22 | 1950 | 1823 | 74.2% [71.2, 76.9] (n = 1823) | 66.3% [63.5, 69.0] (n = 1950) | 68.1% [65.1, 71.0] (n = 1823) | 7.7% [6.2, 9.5] (n = 1823) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 2162 | 2055 | 73.5% [70.8, 76.0] (n = 2055) | 64.8% [62.1, 67.3] (n = 2162) | 83.3% [81.2, 85.2] (n = 2055) | 6.1% [4.8, 7.8] (n = 2055) | high |
| knight_iron_charger | Knight | WEAK | 22 | 2082 | 1956 | 73.5% [70.7, 76.1] (n = 1956) | 70.2% [67.6, 72.6] (n = 2082) | 13.6% [11.5, 16.0] (n = 1956) | 1.5% [0.9, 2.5] (n = 1956) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 1618 | 1462 | 70.9% [67.5, 74.0] (n = 1462) | 63.1% [60.1, 66.0] (n = 1618) | 33.0% [29.6, 36.5] (n = 1462) | 5.8% [4.3, 7.8] (n = 1462) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1566 | 1443 | 70.5% [67.1, 73.6] (n = 1443) | 65.1% [62.0, 68.1] (n = 1566) | 31.0% [27.8, 34.4] (n = 1443) | 6.2% [4.7, 8.2] (n = 1443) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1478 | 1371 | 70.0% [66.5, 73.3] (n = 1371) | 63.7% [60.4, 66.8] (n = 1478) | 89.9% [87.5, 91.9] (n = 1371) | 13.6% [11.3, 16.3] (n = 1371) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 2164 | 1997 | 67.6% [64.7, 70.3] (n = 1997) | 64.2% [61.6, 66.7] (n = 2164) | 33.8% [31.0, 36.7] (n = 1997) | 2.1% [1.3, 3.2] (n = 1997) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 1614 | 1469 | 64.7% [61.3, 67.9] (n = 1469) | 60.4% [57.3, 63.4] (n = 1614) | 34.6% [31.4, 38.1] (n = 1469) | 5.9% [4.4, 7.9] (n = 1447) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2272 | 1812 | 61.0% [58.0, 64.0] (n = 1812) | 52.2% [49.5, 54.9] (n = 2272) | 97.8% [96.7, 98.6] (n = 1812) | 12.0% [10.1, 14.3] (n = 1786) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1620 | 1336 | 60.4% [56.7, 64.0] (n = 1336) | 62.7% [59.5, 65.7] (n = 1620) | 36.8% [33.2, 40.6] (n = 1336) | 6.7% [5.0, 8.8] (n = 1336) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1566 | 1264 | 60.2% [56.4, 63.9] (n = 1264) | 62.8% [59.6, 65.9] (n = 1566) | 17.1% [14.4, 20.1] (n = 1264) | 4.2% [2.9, 6.1] (n = 1264) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 1644 | 1336 | 59.8% [56.1, 63.4] (n = 1336) | 64.0% [60.9, 67.0] (n = 1644) | 30.2% [26.9, 33.8] (n = 1336) | 8.1% [6.3, 10.4] (n = 1336) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 1686 | 1559 | 59.6% [56.3, 62.8] (n = 1559) | 62.4% [59.3, 65.4] (n = 1686) | 31.2% [28.0, 34.6] (n = 1559) | 3.1% [2.1, 4.7] (n = 1559) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 1548 | 1259 | 58.7% [54.9, 62.4] (n = 1259) | 59.8% [56.4, 63.0] (n = 1548) | 30.1% [26.6, 33.9] (n = 1259) | 6.6% [5.0, 8.7] (n = 1259) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1566 | 1232 | 57.0% [53.1, 60.8] (n = 1232) | 59.6% [56.3, 62.8] (n = 1566) | 37.2% [33.3, 41.2] (n = 1232) | 6.8% [5.1, 9.0] (n = 1232) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1666 | 1044 | 54.4% [50.2, 58.5] (n = 1044) | 60.1% [57.1, 63.1] (n = 1666) | 46.8% [42.4, 51.3] (n = 1044) | 7.5% [5.6, 10.0] (n = 1044) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1666 | 1327 | 53.1% [49.3, 56.8] (n = 1327) | 61.0% [58.0, 64.0] (n = 1666) | 31.5% [28.0, 35.2] (n = 1327) | 2.9% [1.9, 4.4] (n = 1327) |  |
| mage_star_sage | Mage | MODERATE | 20 | 2482 | 1949 | 51.4% [48.3, 54.4] (n = 1949) | 50.1% [47.6, 52.7] (n = 2482) | 39.4% [36.3, 42.5] (n = 1949) | 8.9% [7.3, 10.9] (n = 1949) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1600 | 1287 | 51.3% [47.4, 55.1] (n = 1287) | 60.1% [56.9, 63.1] (n = 1600) | 31.0% [27.6, 34.7] (n = 1287) | 3.3% [2.2, 5.1] (n = 1287) |  |
| mage_ley_walker | Mage | WEAK | 21 | 1538 | 1287 | 51.0% [47.3, 54.8] (n = 1287) | 60.5% [57.3, 63.6] (n = 1538) | 39.5% [35.6, 43.4] (n = 1287) | 6.8% [5.1, 9.1] (n = 1287) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 554 | 434 | 49.3% [42.8, 55.8] (n = 434) | 35.9% [30.6, 41.6] (n = 554) | 99.5% [97.4, 99.9] (n = 434) | 32.3% [26.4, 38.7] (n = 434) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 2276 | 1799 | 49.0% [45.9, 52.2] (n = 1799) | 50.6% [48.0, 53.3] (n = 2276) | 20.5% [17.9, 23.2] (n = 1799) | 3.5% [2.5, 4.9] (n = 1799) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2308 | 1795 | 48.0% [44.7, 51.2] (n = 1795) | 50.0% [47.4, 52.6] (n = 2308) | 15.8% [13.5, 18.3] (n = 1795) | 4.5% [3.4, 6.0] (n = 1795) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2190 | 1733 | 47.3% [44.2, 50.5] (n = 1733) | 49.7% [46.9, 52.4] (n = 2190) | 23.0% [20.2, 26.1] (n = 1733) | 3.2% [2.3, 4.6] (n = 1733) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2374 | 1870 | 42.6% [39.6, 45.7] (n = 1870) | 50.1% [47.5, 52.7] (n = 2374) | 16.8% [14.6, 19.4] (n = 1870) | 2.4% [1.6, 3.6] (n = 1870) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 1394 | 1138 | 42.4% [38.4, 46.4] (n = 1138) | 39.6% [36.2, 43.1] (n = 1394) | 30.5% [26.8, 34.5] (n = 1138) | 3.7% [2.4, 5.5] (n = 1138) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 788 | 499 | 40.9% [35.2, 46.8] (n = 499) | 43.8% [39.2, 48.4] (n = 788) | 91.6% [87.5, 94.4] (n = 499) | 21.4% [17.0, 26.7] (n = 499) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 854 | 518 | 40.5% [34.6, 46.7] (n = 518) | 45.9% [41.4, 50.4] (n = 854) | 90.9% [86.9, 93.8] (n = 518) | 9.5% [6.4, 13.7] (n = 518) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 1018 | 690 | 39.4% [34.4, 44.7] (n = 690) | 30.8% [27.1, 34.9] (n = 1018) | 85.1% [80.9, 88.5] (n = 690) | 23.5% [19.2, 28.3] (n = 686) | low |
| mage_storm_caller | Mage | STRONG | 18 | 1078 | 757 | 38.8% [34.1, 43.8] (n = 757) | 32.1% [28.2, 36.3] (n = 1078) | 99.7% [98.5, 100.0] (n = 757) | 24.0% [20.1, 28.5] (n = 757) | low |
| knight_silver_templar | Knight | MODERATE | 19 | 844 | 535 | 38.1% [32.6, 44.0] (n = 535) | 44.9% [40.5, 49.4] (n = 844) | 41.3% [35.7, 47.1] (n = 535) | 4.9% [2.9, 8.0] (n = 533) | low |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1488 | 984 | 36.9% [32.7, 41.2] (n = 984) | 41.3% [38.2, 44.6] (n = 1488) | 85.4% [82.0, 88.2] (n = 984) | 30.7% [26.8, 34.9] (n = 984) | low |
| knight_ash_paladin | Knight | MODERATE | 19 | 868 | 549 | 36.2% [30.8, 42.0] (n = 549) | 45.2% [40.8, 49.6] (n = 868) | 45.7% [40.0, 51.5] (n = 549) | 9.7% [6.7, 13.6] (n = 549) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 2196 | 1401 | 36.2% [32.6, 39.9] (n = 1401) | 50.6% [48.0, 53.3] (n = 2196) | 15.3% [12.9, 18.1] (n = 1401) | 1.4% [0.8, 2.6] (n = 1401) | low |
| mage_mirror_mage | Mage | MODERATE | 20 | 2404 | 1515 | 36.0% [32.7, 39.4] (n = 1515) | 49.7% [47.2, 52.2] (n = 2404) | 87.3% [84.7, 89.5] (n = 1515) | 11.5% [9.5, 13.9] (n = 1515) | low |
| pirate_gold_tooth | Pirate | STRONG | 18 | 1050 | 716 | 35.9% [31.1, 41.0] (n = 716) | 30.8% [27.1, 34.7] (n = 1050) | 88.8% [85.2, 91.7] (n = 716) | 20.1% [16.2, 24.7] (n = 716) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 522 | 385 | 35.8% [29.6, 42.6] (n = 385) | 29.3% [24.2, 35.0] (n = 522) | 100.0% [99.0, 100.0] (n = 385) | 23.6% [18.3, 29.9] (n = 385) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 830 | 547 | 35.5% [30.0, 41.3] (n = 547) | 41.2% [36.7, 45.9] (n = 830) | 20.8% [16.5, 26.0] (n = 547) | 7.1% [4.6, 10.9] (n = 547) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 510 | 406 | 34.0% [27.8, 40.8] (n = 406) | 30.2% [25.0, 36.0] (n = 510) | 99.5% [97.3, 99.9] (n = 406) | 32.3% [26.2, 39.0] (n = 406) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1426 | 1071 | 33.1% [29.3, 37.1] (n = 1071) | 36.6% [33.2, 40.2] (n = 1426) | 33.7% [29.8, 37.8] (n = 1071) | 3.7% [2.4, 5.7] (n = 1071) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 1318 | 916 | 32.9% [28.8, 37.2] (n = 916) | 37.6% [34.2, 41.2] (n = 1318) | 44.2% [39.9, 48.6] (n = 916) | 7.6% [5.6, 10.4] (n = 916) | low |
| pirate_mutineer | Pirate | MODERATE | 19 | 1462 | 886 | 32.4% [28.2, 36.8] (n = 886) | 38.3% [35.0, 41.7] (n = 1462) | 40.6% [36.2, 45.2] (n = 886) | 10.8% [8.3, 14.0] (n = 886) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 544 | 431 | 32.0% [26.2, 38.4] (n = 431) | 30.0% [24.9, 35.5] (n = 544) | 100.0% [99.1, 100.0] (n = 431) | 24.4% [19.1, 30.5] (n = 431) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1460 | 989 | 31.5% [27.7, 35.7] (n = 989) | 38.8% [35.5, 42.1] (n = 1460) | 28.5% [24.7, 32.6] (n = 989) | 7.1% [5.2, 9.6] (n = 989) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 1494 | 908 | 30.8% [26.8, 35.2] (n = 908) | 38.0% [34.7, 41.3] (n = 1494) | 43.2% [38.8, 47.6] (n = 908) | 8.0% [5.9, 10.8] (n = 908) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 776 | 439 | 30.3% [24.5, 36.8] (n = 439) | 46.0% [41.1, 51.0] (n = 776) | 100.0% [99.1, 100.0] (n = 439) | 6.9% [4.3, 11.0] (n = 433) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 582 | 449 | 29.6% [24.1, 35.8] (n = 449) | 30.2% [25.3, 35.6] (n = 582) | 100.0% [99.2, 100.0] (n = 449) | 13.1% [9.4, 18.1] (n = 449) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 868 | 547 | 29.1% [24.0, 34.8] (n = 547) | 41.6% [37.2, 46.1] (n = 868) | 44.1% [38.4, 49.9] (n = 547) | 5.9% [3.6, 9.3] (n = 547) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 1038 | 758 | 28.8% [24.5, 33.5] (n = 758) | 30.4% [26.6, 34.6] (n = 1038) | 34.8% [30.3, 39.7] (n = 758) | 10.3% [7.6, 13.8] (n = 758) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 1056 | 774 | 28.0% [23.8, 32.7] (n = 774) | 27.4% [23.9, 31.2] (n = 1056) | 50.9% [45.9, 55.9] (n = 774) | 8.4% [6.0, 11.6] (n = 774) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 516 | 406 | 26.6% [20.9, 33.2] (n = 406) | 25.8% [20.9, 31.4] (n = 516) | 100.0% [99.1, 100.0] (n = 406) | 19.2% [14.4, 25.1] (n = 406) | low |
| mage_chronomancer | Mage | STRONG | 17 | 568 | 454 | 25.8% [20.7, 31.6] (n = 454) | 28.7% [23.8, 34.2] (n = 568) | 100.0% [99.2, 100.0] (n = 454) | 17.0% [12.9, 22.0] (n = 454) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 550 | 431 | 24.6% [19.4, 30.6] (n = 431) | 27.1% [22.2, 32.6] (n = 550) | 88.4% [83.5, 92.0] (n = 431) | 16.9% [12.6, 22.4] (n = 431) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 936 | 688 | 23.3% [19.1, 27.9] (n = 688) | 26.6% [22.9, 30.7] (n = 936) | 27.0% [22.6, 31.9] (n = 688) | 5.5% [3.6, 8.5] (n = 688) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 500 | 423 | 22.5% [17.4, 28.5] (n = 423) | 24.6% [19.7, 30.3] (n = 500) | 99.5% [97.4, 99.9] (n = 423) | 13.4% [9.4, 18.6] (n = 419) | low |
| mage_alchemist | Mage | STRONG | 18 | 634 | 454 | 21.4% [16.5, 27.1] (n = 454) | 30.3% [25.4, 35.7] (n = 634) | 99.6% [97.5, 99.9] (n = 454) | 9.7% [6.5, 14.3] (n = 454) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 574 | 459 | 20.7% [16.0, 26.4] (n = 459) | 26.5% [21.7, 31.9] (n = 574) | 99.6% [97.6, 99.9] (n = 459) | 9.2% [6.1, 13.5] (n = 459) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 544 | 429 | 19.1% [14.4, 24.9] (n = 429) | 24.6% [20.0, 30.0] (n = 544) | 28.9% [23.3, 35.2] (n = 429) | 11.1% [7.5, 16.0] (n = 425) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 512 | 392 | 9.4% [6.1, 14.3] (n = 392) | 18.6% [14.3, 23.7] (n = 512) | 100.0% [99.0, 100.0] (n = 392) | 3.1% [1.5, 6.4] (n = 390) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2579 | 67.7% [65.2, 70.0] (n = 2579) | 19.0% [17.0, 21.2] (n = 2569) |
| flame-blade | universal | 4165 | 67.7% [65.8, 69.5] (n = 4165) | 20.7% [19.2, 22.4] (n = 4165) |
| iron-fortress | universal | 4301 | 67.6% [65.7, 69.4] (n = 4301) | 19.0% [17.5, 20.7] (n = 4301) |
| knight-aegis | Knight | 359 | 31.8% [25.3, 39.0] (n = 359) | 8.4% [5.2, 13.4] (n = 357) |
| knight-hold-the-line | Knight | 258 | 48.8% [40.7, 57.0] (n = 258) | 19.1% [13.4, 26.6] (n = 256) |
| knight-rally-banner | Knight | 246 | 59.3% [50.6, 67.5] (n = 246) | 29.3% [22.1, 37.6] (n = 246) |
| lightning-dash | universal | 2207 | 73.2% [70.7, 75.5] (n = 2207) | 19.2% [17.0, 21.6] (n = 2207) |
| mage-arcane-surge | Mage | 407 | 50.1% [43.4, 56.8] (n = 407) | 24.6% [19.2, 30.8] (n = 407) |
| mage-counterspell | Mage | 223 | 43.5% [34.6, 52.8] (n = 223) | 13.5% [8.4, 20.8] (n = 223) |
| mage-transmutation | Mage | 293 | 27.3% [20.8, 35.0] (n = 293) | 11.3% [7.2, 17.2] (n = 293) |
| mirror-curse | universal | 2348 | 56.0% [53.3, 58.6] (n = 2348) | 13.4% [11.6, 15.5] (n = 2344) |
| ninja-assassins-mark | Ninja | 434 | 41.2% [35.0, 47.8] (n = 434) | 19.4% [14.6, 25.2] (n = 434) |
| ninja-shadow-feint | Ninja | 248 | 48.8% [40.5, 57.2] (n = 248) | 22.2% [15.9, 30.1] (n = 248) |
| ninja-smoke-screen | Ninja | 232 | 52.6% [43.4, 61.6] (n = 232) | 23.3% [16.4, 32.0] (n = 232) |
| pirate-broadside | Pirate | 251 | 47.8% [39.4, 56.4] (n = 251) | 19.1% [13.3, 26.6] (n = 251) |
| pirate-plunder | Pirate | 344 | 69.2% [62.0, 75.5] (n = 344) | 38.7% [31.8, 46.0] (n = 344) |
| pirate-victory-rum | Pirate | 248 | 48.8% [40.2, 57.5] (n = 248) | 15.3% [10.1, 22.6] (n = 248) |
| spell-shield | universal | 2621 | 54.1% [51.5, 56.8] (n = 2621) | 7.1% [5.8, 8.6] (n = 2565) |
| time-snare | universal | 2102 | 69.4% [66.6, 72.0] (n = 2102) | 16.7% [14.5, 19.1] (n = 2100) |
| weakening-curse | universal | 2232 | 70.4% [67.8, 72.9] (n = 2232) | 15.1% [13.1, 17.3] (n = 2228) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29666 |
| Duels per set | 3: 3880 (48.5%); 4: 2574 (32.2%); 5: 1546 (19.3%) |
| Seat 1 wins the set | 50.1% [49.9, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 29666) |
| Initial marker holder wins the set | 50.1% [50.0, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.5] (n = 29666) |
| Tie-breaks | FINAL_SPEED: 1016 (3.4%); NONE: 28421 (95.8%); PRIORITY_MARKER: 229 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 19822 | 14772 | 54.8% [53.7, 55.8] (n = 14772) |
| Mage | 59268 | 19578 | 14422 | 46.8% [45.7, 47.8] (n = 14422) |
| Ninja | 61796 | 20608 | 15230 | 49.2% [48.2, 50.2] (n = 15230) |
| Pirate | 59500 | 19992 | 14908 | 49.2% [48.2, 50.2] (n = 14908) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1394 | 4.6% [3.3, 6.3] (n = 1394) |
| 2+2+1 | 2472 | 25.2% [23.0, 27.5] (n = 2472) |
| 3+1+1 | 1644 | 34.0% [31.2, 37.0] (n = 1644) |
| 3+2 | 5308 | 52.8% [51.1, 54.4] (n = 5308) |
| 4+1 | 3066 | 64.8% [62.6, 67.0] (n = 3066) |
| 5 | 2116 | 93.0% [91.3, 94.3] (n = 2116) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8220 |
| partnership qualifies | 3666 |
| two factions with two fighters, not partners | 4114 |

| Deck archetype | Set win rate |
|---|---|
| duo | 61.1% [59.4, 62.8] (n = 3092) |
| pair-duo | 52.6% [51.2, 54.0] (n = 3292) |
| quad | 46.7% [45.4, 48.1] (n = 3340) |
| random | 47.3% [45.8, 48.8] (n = 3024) |
| ready | 42.7% [41.2, 44.1] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59332 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15390 | 25.9% | 15390 | 0 | 0 | 35.5% [34.4, 36.6] (n = 15390) |
| tier II | 28492 | 48.0% | 28492 | 0 | 0 | 58.2% [57.5, 58.9] (n = 28492) |
| tier III | 7610 | 12.8% | 7610 | 0 | 0 | 79.9% [78.6, 81.3] (n = 7610) |
| partnership | 13315 | 22.4% | 13315 | 0 | 0 | 55.9% [54.7, 57.1] (n = 13315) |
| pair same-faction | 14009 | 23.6% | 14009 | 0 | 0 | 56.5% [55.6, 57.3] (n = 14009) |
| pair cross-faction | 6537 | 11.0% | 6537 | 0 | 0 | 40.0% [38.5, 41.7] (n = 6537) |
| chain 1-faction | 11187 | 18.9% | 11187 | 0 | 0 | 77.2% [76.2, 78.2] (n = 11187) |
| chain 2-faction | 877 | 1.5% | 877 | 0 | 0 | 51.0% [46.4, 55.6] (n = 877) |
| chain 3-faction | 316 | 0.5% | 316 | 0 | 0 | 27.5% [21.3, 34.8] (n = 316) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 20546 / 12380 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1193 (9.6%); pair same-faction: 11187 (90.4%) |
| Most selected synergies | ninja-pack-ii (7594), knight-guard-ii (7096), pirate-crew-ii (6950), mage-circle-ii (6852), ninja-pack-i (4049), pirate-crew-i (3865), knight-guard-i (3811), mage-circle-i (3665) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 5657 (9.5%); 1: 19042 (32.1%); 2: 25208 (42.5%); 3: 9425 (15.9%) |
| Duel win rate with 0 synergies | 15.5% [14.3, 16.9] (n = 5657) |
| Duel win rate with 1 synergies | 40.3% [39.6, 41.0] (n = 19042) |
| Duel win rate with 2 synergies | 62.4% [61.8, 63.1] (n = 25208) |
| Duel win rate with 3 synergies | 57.0% [55.7, 58.4] (n = 9425) |
| Applied effects on a fighter | mean 3.40, sd 1.40 |
| Own sources with an applied effect | mean 2.45, sd 1.13 |
| Own synergies decided the duel (winner flips without them) | 23.5% [23.1, 24.0] (n = 53627) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 163; magic card: 40; own ability: 163; own magic: 40; own synergies: 48 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 709 (2.4%); no counter: 9805 (33.1%); one side's counter bonus applied: 19152 (64.6%) |
| The sole counter bonus wins the duel | 69.3% [68.4, 70.2] (n = 19152) |
| Counter cycle | normal: 29666 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.6% [33.3, 33.9] (n = 59332) |
| Side with magic wins | 59.4% [58.7, 60.2] (n = 19925) |
| Own magic decided the duel | 16.1% [15.4, 16.8] (n = 19885) |
| Suppressed committed magic | armor-shatter: 77; flame-blade: 190; iron-fortress: 111; knight-aegis: 22; knight-hold-the-line: 24; knight-rally-banner: 24; lightning-dash: 89; mage-arcane-surge: 16; mage-counterspell: 16; mage-transmutation: 23; mirror-curse: 68; ninja-assassins-mark: 28; ninja-shadow-feint: 16; ninja-smoke-screen: 18; pirate-broadside: 18; pirate-plunder: 26; pirate-victory-rum: 16; spell-shield: 63; time-snare: 57; weakening-curse: 54 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1632 | 54.5% [51.2, 57.8] (n = 1632) |
| flame-blade | 3230 | 70.8% [68.7, 72.9] (n = 3230) |
| iron-fortress | 2335 | 60.4% [57.6, 63.1] (n = 2335) |
| knight-aegis | 513 | 48.5% [42.6, 54.6] (n = 513) |
| knight-hold-the-line | 411 | 65.2% [58.9, 71.1] (n = 411) |
| knight-rally-banner | 437 | 66.8% [60.5, 72.6] (n = 437) |
| lightning-dash | 1365 | 62.8% [59.2, 66.2] (n = 1365) |
| mage-arcane-surge | 569 | 58.9% [53.2, 64.4] (n = 569) |
| mage-counterspell | 385 | 53.0% [46.0, 59.9] (n = 385) |
| mage-transmutation | 460 | 46.5% [40.2, 52.9] (n = 460) |
| mirror-curse | 1483 | 50.0% [46.7, 53.4] (n = 1483) |
| ninja-assassins-mark | 624 | 53.7% [48.3, 59.0] (n = 624) |
| ninja-shadow-feint | 413 | 57.1% [50.0, 64.0] (n = 413) |
| ninja-smoke-screen | 356 | 59.0% [51.7, 65.9] (n = 356) |
| pirate-broadside | 455 | 62.9% [56.6, 68.7] (n = 455) |
| pirate-plunder | 527 | 70.6% [65.1, 75.5] (n = 527) |
| pirate-victory-rum | 442 | 66.7% [60.4, 72.5] (n = 442) |
| spell-shield | 1686 | 42.4% [39.2, 45.7] (n = 1686) |
| time-snare | 1261 | 62.1% [58.3, 65.8] (n = 1261) |
| weakening-curse | 1341 | 64.4% [60.8, 67.9] (n = 1341) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6010 (20.3%); chaotic-battlefield: 5907 (19.9%); heavy-fog: 5993 (20.2%); knights-kingdom: 5855 (19.7%); wind-festival: 5901 (19.9%) |
| Chosen by the previous loser | blood-moon: 4258; chaotic-battlefield: 4339; heavy-fog: 4437; knights-kingdom: 4363; wind-festival: 4269 |
| The chooser wins the duel | 36.7% [35.7, 37.7] (n = 21666) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.75, sd 5.51; max 70 |
| Loser's power | mean 30.27, sd 4.84 |
| Margin | mean 7.49, sd 5.63; max 41 |
| Final power quantiles (10/25/50/75/90%) | 26 / 30 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 11 / 15 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 61.6% [60.8, 62.3] (n = 21323) |
| strength MODERATE | 46.5% [45.9, 47.2] (n = 25448) |
| strength STRONG | 40.0% [38.7, 41.3] (n = 8610) |
| strength EXCEPTIONAL | 31.6% [29.7, 33.7] (n = 3951) |
| stat total 15 | 26.6% [23.9, 29.5] (n = 1917) |
| stat total 16 | 36.4% [33.6, 39.3] (n = 2034) |
| stat total 17 | 32.9% [30.2, 35.8] (n = 2128) |
| stat total 18 | 42.3% [40.8, 43.8] (n = 6482) |
| stat total 19 | 43.1% [42.1, 44.2] (n = 12912) |
| stat total 20 | 50.0% [49.0, 51.1] (n = 12536) |
| stat total 21 | 60.9% [60.0, 61.8] (n = 16216) |
| stat total 22 | 63.8% [62.1, 65.5] (n = 5107) |
| submitted stance ATTACK | 56.3% [55.6, 56.9] (n = 27418) |
| submitted stance DEFENSE | 55.2% [54.3, 56.1] (n = 17611) |
| submitted stance SPEED | 31.6% [30.6, 32.6] (n = 14303) |
| Own ability decisive (all fighters) | 8.0% [7.7, 8.3] (n = 59169) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_iron_charger | Knight | WEAK | 22 | 1646 | 1298 | 68.2% [64.6, 71.5] (n = 1298) | 67.3% [64.6, 69.8] (n = 1646) | 8.2% [6.3, 10.7] (n = 1298) | 1.0% [0.5, 2.1] (n = 1298) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1336 | 1105 | 67.9% [64.1, 71.4] (n = 1105) | 62.9% [59.7, 65.9] (n = 1336) | 27.8% [24.3, 31.5] (n = 1105) | 5.7% [4.1, 7.9] (n = 1105) | high |
| knight_stone_wall | Knight | WEAK | 21 | 1386 | 1132 | 66.9% [63.0, 70.5] (n = 1132) | 62.3% [59.2, 65.2] (n = 1386) | 98.2% [96.8, 99.0] (n = 1132) | 5.9% [4.3, 8.1] (n = 1104) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1284 | 1049 | 65.4% [61.3, 69.2] (n = 1049) | 63.9% [60.5, 67.3] (n = 1284) | 88.2% [85.1, 90.7] (n = 1049) | 13.7% [11.0, 17.0] (n = 1049) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 1386 | 1080 | 65.0% [61.2, 68.7] (n = 1080) | 61.3% [58.1, 64.3] (n = 1386) | 33.2% [29.4, 37.3] (n = 1080) | 6.5% [4.7, 8.9] (n = 1080) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 1692 | 1371 | 63.2% [59.6, 66.6] (n = 1371) | 63.4% [60.6, 66.0] (n = 1692) | 77.2% [74.4, 79.9] (n = 1371) | 5.7% [4.3, 7.5] (n = 1371) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1366 | 1036 | 63.0% [58.9, 67.0] (n = 1036) | 61.3% [58.1, 64.4] (n = 1366) | 13.8% [11.2, 16.9] (n = 1036) | 3.1% [1.9, 5.0] (n = 1036) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 1348 | 1065 | 62.6% [58.6, 66.5] (n = 1065) | 61.6% [58.5, 64.7] (n = 1348) | 25.5% [22.1, 29.4] (n = 1065) | 5.2% [3.6, 7.4] (n = 1065) | high |
| mage_arcane_scholar | Mage | WEAK | 22 | 1464 | 1121 | 62.6% [58.7, 66.4] (n = 1121) | 63.7% [60.7, 66.5] (n = 1464) | 18.8% [15.9, 22.2] (n = 1121) | 2.4% [1.5, 4.0] (n = 1121) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 1322 | 998 | 61.6% [57.4, 65.6] (n = 998) | 59.1% [55.8, 62.3] (n = 1322) | 37.8% [33.6, 42.1] (n = 998) | 5.2% [3.6, 7.5] (n = 998) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 1424 | 1120 | 61.4% [57.5, 65.2] (n = 1120) | 61.5% [58.4, 64.6] (n = 1424) | 29.9% [26.3, 33.8] (n = 1120) | 5.9% [4.3, 8.1] (n = 1120) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1398 | 1035 | 61.3% [57.2, 65.1] (n = 1035) | 59.6% [56.3, 62.7] (n = 1398) | 43.7% [39.6, 47.8] (n = 1035) | 6.4% [4.6, 8.8] (n = 1035) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 1678 | 1317 | 61.2% [57.6, 64.7] (n = 1317) | 63.2% [60.5, 65.8] (n = 1678) | 34.5% [31.1, 38.1] (n = 1317) | 1.7% [1.0, 3.0] (n = 1317) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2092 | 1594 | 59.5% [56.2, 62.6] (n = 1594) | 53.2% [50.6, 55.8] (n = 2092) | 99.1% [98.1, 99.5] (n = 1594) | 10.0% [8.2, 12.3] (n = 1574) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1406 | 1114 | 59.3% [55.4, 63.1] (n = 1114) | 61.0% [57.7, 64.1] (n = 1406) | 37.2% [33.2, 41.3] (n = 1114) | 6.1% [4.3, 8.6] (n = 1114) | high |
| mage_battle_mage | Mage | WEAK | 21 | 1390 | 1076 | 57.4% [53.5, 61.3] (n = 1076) | 60.3% [57.2, 63.3] (n = 1390) | 31.0% [27.3, 35.1] (n = 1076) | 3.3% [2.0, 5.2] (n = 1076) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 722 | 488 | 56.4% [50.2, 62.3] (n = 488) | 45.2% [40.4, 50.0] (n = 722) | 99.8% [98.8, 100.0] (n = 488) | 37.7% [31.9, 43.8] (n = 488) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1422 | 1091 | 56.0% [51.9, 60.1] (n = 1091) | 56.7% [53.5, 59.8] (n = 1422) | 29.0% [25.2, 33.0] (n = 1091) | 2.5% [1.5, 4.1] (n = 1091) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 1378 | 1072 | 55.8% [51.7, 59.8] (n = 1072) | 60.6% [57.4, 63.7] (n = 1378) | 34.6% [30.6, 38.8] (n = 1072) | 5.6% [4.0, 7.9] (n = 1032) |  |
| mage_ley_walker | Mage | WEAK | 21 | 1364 | 1088 | 55.1% [51.0, 59.1] (n = 1088) | 61.3% [58.1, 64.4] (n = 1364) | 41.6% [37.5, 45.9] (n = 1088) | 8.7% [6.7, 11.4] (n = 1088) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 902 | 647 | 55.0% [49.7, 60.2] (n = 647) | 43.8% [39.6, 48.0] (n = 902) | 86.1% [82.0, 89.4] (n = 647) | 19.2% [15.2, 23.8] (n = 647) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1416 | 1155 | 54.8% [50.9, 58.6] (n = 1155) | 61.4% [58.3, 64.3] (n = 1416) | 30.7% [27.0, 34.8] (n = 1155) | 3.2% [2.1, 5.0] (n = 1155) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2032 | 1525 | 54.4% [51.1, 57.6] (n = 1525) | 54.1% [51.5, 56.7] (n = 2032) | 56.5% [52.9, 60.1] (n = 1525) | 8.3% [6.5, 10.4] (n = 1525) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 2060 | 1558 | 50.8% [47.5, 54.2] (n = 1558) | 53.2% [50.6, 55.8] (n = 2060) | 47.7% [44.3, 51.1] (n = 1558) | 4.6% [3.4, 6.3] (n = 1558) |  |
| mage_star_sage | Mage | MODERATE | 20 | 2216 | 1735 | 50.7% [47.5, 53.9] (n = 1735) | 51.2% [48.7, 53.7] (n = 2216) | 34.5% [31.5, 37.7] (n = 1735) | 6.6% [5.1, 8.5] (n = 1735) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 960 | 659 | 49.0% [43.6, 54.4] (n = 659) | 47.0% [43.0, 51.0] (n = 960) | 85.3% [81.1, 88.6] (n = 659) | 8.9% [6.4, 12.3] (n = 653) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 1572 | 1265 | 48.5% [44.8, 52.3] (n = 1265) | 45.9% [42.8, 49.0] (n = 1572) | 52.0% [48.0, 56.0] (n = 1265) | 6.1% [4.5, 8.2] (n = 1265) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2090 | 1551 | 47.6% [44.1, 51.1] (n = 1551) | 51.9% [49.3, 54.5] (n = 2090) | 31.6% [28.4, 35.0] (n = 1551) | 4.4% [3.2, 6.0] (n = 1551) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 942 | 623 | 47.4% [42.0, 52.7] (n = 623) | 49.7% [45.6, 53.7] (n = 942) | 31.3% [26.3, 36.8] (n = 623) | 3.9% [2.2, 6.6] (n = 621) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 2158 | 1561 | 46.4% [43.1, 49.7] (n = 1561) | 49.6% [47.0, 52.2] (n = 2158) | 86.2% [83.6, 88.4] (n = 1561) | 14.0% [11.8, 16.6] (n = 1561) |  |
| mage_storm_caller | Mage | STRONG | 18 | 1422 | 1010 | 46.3% [42.1, 50.6] (n = 1010) | 36.4% [33.3, 39.7] (n = 1422) | 99.0% [97.7, 99.6] (n = 1010) | 20.1% [16.9, 23.7] (n = 1010) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 1996 | 1442 | 46.3% [42.9, 49.8] (n = 1442) | 52.7% [49.9, 55.4] (n = 1996) | 14.4% [12.1, 17.1] (n = 1442) | 1.5% [0.8, 2.5] (n = 1442) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 1406 | 997 | 45.8% [41.8, 49.9] (n = 997) | 37.6% [34.5, 40.8] (n = 1406) | 53.4% [49.1, 57.5] (n = 997) | 12.6% [10.1, 15.8] (n = 997) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 1690 | 1181 | 45.1% [41.4, 48.9] (n = 1181) | 43.1% [40.2, 46.1] (n = 1690) | 33.5% [29.9, 37.4] (n = 1181) | 4.4% [3.0, 6.3] (n = 1181) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 1420 | 929 | 44.3% [40.1, 48.7] (n = 929) | 37.3% [34.1, 40.5] (n = 1420) | 90.1% [87.1, 92.5] (n = 929) | 20.2% [16.9, 24.0] (n = 929) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2082 | 1570 | 44.2% [40.9, 47.5] (n = 1570) | 50.9% [48.2, 53.6] (n = 2082) | 10.1% [8.2, 12.4] (n = 1570) | 3.0% [2.0, 4.4] (n = 1570) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1696 | 1253 | 43.4% [39.8, 47.1] (n = 1253) | 41.5% [38.5, 44.4] (n = 1696) | 86.0% [83.0, 88.4] (n = 1253) | 26.1% [22.8, 29.7] (n = 1241) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 1328 | 916 | 43.3% [39.1, 47.7] (n = 916) | 36.8% [33.5, 40.3] (n = 1328) | 85.2% [81.5, 88.2] (n = 916) | 18.5% [15.2, 22.3] (n = 914) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 1704 | 1190 | 42.9% [39.3, 46.7] (n = 1190) | 43.0% [40.1, 46.0] (n = 1704) | 25.5% [22.2, 29.0] (n = 1190) | 3.5% [2.3, 5.2] (n = 1184) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 1502 | 1074 | 42.7% [38.8, 46.7] (n = 1074) | 43.3% [40.2, 46.5] (n = 1502) | 53.0% [48.9, 57.1] (n = 1074) | 5.0% [3.5, 7.2] (n = 1074) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1670 | 1213 | 42.2% [38.6, 45.9] (n = 1213) | 41.3% [38.5, 44.2] (n = 1670) | 36.8% [33.1, 40.6] (n = 1213) | 4.9% [3.4, 6.9] (n = 1213) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 958 | 625 | 41.9% [36.9, 47.1] (n = 625) | 44.8% [40.9, 48.8] (n = 958) | 38.4% [33.2, 43.9] (n = 625) | 7.4% [5.0, 10.7] (n = 625) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 1340 | 1018 | 41.8% [38.0, 45.8] (n = 1018) | 39.0% [35.7, 42.4] (n = 1340) | 39.1% [35.1, 43.3] (n = 1018) | 6.5% [4.7, 8.9] (n = 1018) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 818 | 529 | 39.5% [33.9, 45.4] (n = 529) | 42.3% [37.9, 46.9] (n = 818) | 98.9% [96.7, 99.6] (n = 529) | 16.3% [12.2, 21.3] (n = 529) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 882 | 584 | 38.7% [33.3, 44.3] (n = 584) | 43.3% [39.2, 47.6] (n = 882) | 100.0% [99.3, 100.0] (n = 584) | 6.4% [4.2, 9.6] (n = 563) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 960 | 673 | 38.0% [33.1, 43.3] (n = 673) | 46.9% [42.8, 51.0] (n = 960) | 19.0% [15.3, 23.4] (n = 673) | 5.8% [3.8, 8.8] (n = 673) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1660 | 1245 | 37.9% [34.2, 41.7] (n = 1245) | 41.3% [38.3, 44.3] (n = 1660) | 26.7% [23.3, 30.3] (n = 1245) | 1.4% [0.7, 2.6] (n = 1245) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 1430 | 1052 | 37.8% [33.9, 42.0] (n = 1052) | 36.8% [33.7, 40.0] (n = 1430) | 53.6% [49.2, 57.9] (n = 1052) | 7.1% [5.3, 9.6] (n = 1052) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 730 | 485 | 36.9% [31.2, 43.0] (n = 485) | 35.9% [31.3, 40.8] (n = 730) | 96.9% [94.0, 98.4] (n = 485) | 24.9% [20.1, 30.5] (n = 485) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 732 | 486 | 35.0% [29.3, 41.1] (n = 486) | 37.6% [33.0, 42.4] (n = 732) | 98.4% [95.8, 99.4] (n = 486) | 18.7% [14.3, 24.1] (n = 486) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 798 | 545 | 33.6% [28.5, 39.1] (n = 545) | 39.6% [35.4, 44.0] (n = 798) | 87.7% [83.3, 91.1] (n = 545) | 15.0% [11.4, 19.6] (n = 545) | low |
| mage_alchemist | Mage | STRONG | 18 | 838 | 560 | 32.7% [27.6, 38.3] (n = 560) | 38.5% [34.4, 42.9] (n = 838) | 98.6% [95.7, 99.5] (n = 560) | 11.8% [8.6, 16.0] (n = 560) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 746 | 506 | 32.0% [26.7, 37.9] (n = 506) | 34.7% [30.4, 39.3] (n = 746) | 98.0% [95.5, 99.2] (n = 506) | 18.4% [14.1, 23.6] (n = 506) | low |
| mage_chronomancer | Mage | STRONG | 17 | 762 | 542 | 31.0% [25.9, 36.7] (n = 542) | 34.6% [30.4, 39.1] (n = 762) | 99.1% [97.2, 99.7] (n = 542) | 14.8% [11.0, 19.4] (n = 542) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 974 | 680 | 30.4% [25.8, 35.6] (n = 680) | 41.9% [38.0, 45.9] (n = 974) | 29.6% [25.0, 34.6] (n = 680) | 2.9% [1.6, 5.2] (n = 680) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 804 | 571 | 27.0% [22.3, 32.2] (n = 571) | 34.8% [30.6, 39.3] (n = 804) | 99.3% [97.5, 99.8] (n = 571) | 5.8% [3.7, 9.0] (n = 571) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 708 | 497 | 26.8% [21.7, 32.5] (n = 497) | 33.1% [28.5, 37.9] (n = 708) | 98.0% [95.4, 99.1] (n = 497) | 14.9% [11.0, 19.9] (n = 497) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 694 | 450 | 26.2% [21.0, 32.3] (n = 450) | 35.3% [30.8, 40.1] (n = 694) | 98.7% [96.1, 99.5] (n = 450) | 12.9% [9.2, 17.8] (n = 442) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 706 | 495 | 24.2% [19.3, 30.0] (n = 495) | 30.9% [26.5, 35.6] (n = 706) | 39.4% [33.4, 45.7] (n = 495) | 13.7% [9.9, 18.7] (n = 489) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 692 | 485 | 16.5% [12.4, 21.5] (n = 485) | 27.9% [23.6, 32.6] (n = 692) | 100.0% [99.2, 100.0] (n = 485) | 4.4% [2.5, 7.8] (n = 473) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1632 | 54.5% [51.2, 57.8] (n = 1632) | 15.1% [12.8, 17.6] (n = 1632) |
| flame-blade | universal | 3230 | 70.8% [68.7, 72.9] (n = 3230) | 17.0% [15.2, 18.9] (n = 3230) |
| iron-fortress | universal | 2335 | 60.4% [57.6, 63.1] (n = 2335) | 19.1% [17.0, 21.3] (n = 2335) |
| knight-aegis | Knight | 513 | 48.5% [42.6, 54.6] (n = 513) | 8.7% [5.9, 12.8] (n = 503) |
| knight-hold-the-line | Knight | 411 | 65.2% [58.9, 71.1] (n = 411) | 9.6% [6.4, 14.1] (n = 407) |
| knight-rally-banner | Knight | 437 | 66.8% [60.5, 72.6] (n = 437) | 13.0% [9.3, 17.9] (n = 437) |
| lightning-dash | universal | 1365 | 62.8% [59.2, 66.2] (n = 1365) | 19.7% [17.0, 22.7] (n = 1365) |
| mage-arcane-surge | Mage | 569 | 58.9% [53.2, 64.4] (n = 569) | 24.8% [20.1, 30.1] (n = 569) |
| mage-counterspell | Mage | 385 | 53.0% [46.0, 59.9] (n = 385) | 9.7% [6.3, 14.6] (n = 383) |
| mage-transmutation | Mage | 460 | 46.5% [40.2, 52.9] (n = 460) | 9.3% [6.3, 13.6] (n = 460) |
| mirror-curse | universal | 1483 | 50.0% [46.7, 53.4] (n = 1483) | 16.8% [14.3, 19.7] (n = 1483) |
| ninja-assassins-mark | Ninja | 624 | 53.7% [48.3, 59.0] (n = 624) | 18.1% [14.2, 22.9] (n = 624) |
| ninja-shadow-feint | Ninja | 413 | 57.1% [50.0, 64.0] (n = 413) | 30.5% [24.7, 37.0] (n = 413) |
| ninja-smoke-screen | Ninja | 356 | 59.0% [51.7, 65.9] (n = 356) | 13.8% [9.5, 19.5] (n = 356) |
| pirate-broadside | Pirate | 455 | 62.9% [56.6, 68.7] (n = 455) | 15.4% [11.5, 20.3] (n = 455) |
| pirate-plunder | Pirate | 527 | 70.6% [65.1, 75.5] (n = 527) | 28.7% [23.6, 34.3] (n = 527) |
| pirate-victory-rum | Pirate | 442 | 66.7% [60.4, 72.5] (n = 442) | 13.8% [9.7, 19.2] (n = 442) |
| spell-shield | universal | 1686 | 42.4% [39.2, 45.7] (n = 1686) | 4.2% [3.1, 5.8] (n = 1664) |
| time-snare | universal | 1261 | 62.1% [58.3, 65.8] (n = 1261) | 16.9% [14.3, 19.9] (n = 1261) |
| weakening-curse | universal | 1341 | 64.4% [60.8, 67.9] (n = 1341) | 16.7% [14.0, 19.7] (n = 1339) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33728 |
| Duels per set | 3: 1599 (20.0%); 4: 3074 (38.4%); 5: 3327 (41.6%) |
| Seat 1 wins the set | 49.9% [49.7, 50.1] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 33728) |
| Initial marker holder wins the set | 50.2% [50.0, 50.4] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 33728) |
| Tie-breaks | FINAL_SPEED: 1490 (4.4%); NONE: 31912 (94.6%); PRIORITY_MARKER: 326 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Knight | 59436 | 20112 | 17399 | 61.0% [60.1, 61.8] (n = 17399) |
| Mage | 59268 | 19046 | 15684 | 45.9% [45.0, 46.9] (n = 15684) |
| Ninja | 61796 | 20680 | 17176 | 43.6% [42.6, 44.5] (n = 17176) |
| Pirate | 59500 | 20162 | 17197 | 49.0% [48.1, 50.0] (n = 17197) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 2+1+1+1 | 1684 | 13.2% [11.1, 15.6] (n = 1684) |
| 2+2+1 | 2524 | 32.0% [29.6, 34.5] (n = 2524) |
| 3+1+1 | 1490 | 35.3% [32.0, 38.7] (n = 1490) |
| 3+2 | 5264 | 58.3% [56.7, 59.8] (n = 5264) |
| 4+1 | 2976 | 54.0% [51.7, 56.2] (n = 2976) |
| 5 | 2062 | 85.8% [83.7, 87.8] (n = 2062) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8212 |
| partnership qualifies | 3696 |
| two factions with two fighters, not partners | 4092 |

| Deck archetype | Set win rate |
|---|---|
| duo | 72.7% [70.5, 74.8] (n = 3092) |
| pair-duo | 55.0% [52.8, 57.2] (n = 3292) |
| quad | 42.6% [40.4, 44.8] (n = 3340) |
| random | 46.1% [43.8, 48.5] (n = 3024) |
| ready | 34.5% [32.6, 36.5] (n = 3252) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 67456 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 19145 | 28.4% | 19145 | 0 | 0 | 47.4% [46.6, 48.3] (n = 19145) |
| tier II | 29604 | 43.9% | 29604 | 0 | 0 | 53.1% [52.5, 53.7] (n = 29604) |
| tier III | 8472 | 12.6% | 8472 | 0 | 0 | 67.2% [66.0, 68.3] (n = 8472) |
| partnership | 14960 | 22.2% | 14960 | 0 | 0 | 57.9% [56.9, 58.8] (n = 14960) |
| pair same-faction | 14789 | 21.9% | 14789 | 0 | 0 | 47.3% [46.4, 48.3] (n = 14789) |
| pair cross-faction | 8124 | 12.0% | 8124 | 0 | 0 | 51.9% [50.5, 53.3] (n = 8124) |
| chain 1-faction | 12731 | 18.9% | 12731 | 0 | 0 | 79.6% [78.7, 80.5] (n = 12731) |
| chain 2-faction | 1078 | 1.6% | 1078 | 0 | 0 | 54.5% [50.5, 58.4] (n = 1078) |
| chain 3-faction | 356 | 0.5% | 356 | 0 | 0 | 32.9% [26.6, 39.8] (n = 356) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 22913 / 14165 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 1434 (10.1%); pair same-faction: 12731 (89.9%) |
| Most selected synergies | ninja-pack-ii (7965), knight-guard-ii (7625), pirate-crew-ii (7445), mage-circle-ii (6569), knight-guard-i (5020), ninja-pack-i (4788), pirate-crew-i (4777), mage-circle-i (4560) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7528 (11.2%); 1: 21497 (31.9%); 2: 27531 (40.8%); 3: 10900 (16.2%) |
| Duel win rate with 0 synergies | 29.1% [27.8, 30.5] (n = 7528) |
| Duel win rate with 1 synergies | 39.1% [38.4, 39.8] (n = 21497) |
| Duel win rate with 2 synergies | 60.3% [59.6, 60.9] (n = 27531) |
| Duel win rate with 3 synergies | 60.0% [58.8, 61.2] (n = 10900) |
| Applied effects on a fighter | mean 3.41, sd 1.34 |
| Own sources with an applied effect | mean 2.48, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 27.5% [27.1, 27.9] (n = 59894) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 78; magic card: 24; own ability: 78; own magic: 24; own synergies: 34 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 514 (1.5%); no counter: 14999 (44.5%); one side's counter bonus applied: 18215 (54.0%) |
| The sole counter bonus wins the duel | 75.4% [74.5, 76.2] (n = 18215) |
| Counter cycle | normal: 33728 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.5% [41.4, 41.7] (n = 67456) |
| Side with magic wins | 71.3% [70.6, 72.0] (n = 28027) |
| Own magic decided the duel | 23.1% [22.4, 23.8] (n = 28003) |
| Suppressed committed magic | armor-shatter: 37; flame-blade: 43; iron-fortress: 130; knight-aegis: 1; knight-rally-banner: 10; lightning-dash: 24; mage-arcane-surge: 6; mage-counterspell: 5; mage-transmutation: 7; mirror-curse: 42; ninja-assassins-mark: 9; ninja-shadow-feint: 4; ninja-smoke-screen: 3; pirate-broadside: 2; pirate-plunder: 2; pirate-victory-rum: 6; spell-shield: 34; time-snare: 31; weakening-curse: 36 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2501 | 75.7% [73.3, 78.0] (n = 2501) |
| flame-blade | 5589 | 71.7% [70.1, 73.3] (n = 5589) |
| iron-fortress | 5089 | 63.4% [61.5, 65.2] (n = 5089) |
| knight-aegis | 215 | 89.3% [82.3, 93.8] (n = 215) |
| knight-hold-the-line | 209 | 97.1% [92.5, 98.9] (n = 209) |
| knight-rally-banner | 242 | 95.5% [90.3, 97.9] (n = 242) |
| lightning-dash | 2399 | 77.4% [74.9, 79.7] (n = 2399) |
| mage-arcane-surge | 229 | 93.4% [87.8, 96.6] (n = 229) |
| mage-counterspell | 227 | 89.0% [82.2, 93.4] (n = 227) |
| mage-transmutation | 241 | 79.3% [71.2, 85.5] (n = 241) |
| mirror-curse | 2508 | 63.7% [60.9, 66.4] (n = 2508) |
| ninja-assassins-mark | 243 | 92.6% [86.8, 96.0] (n = 243) |
| ninja-shadow-feint | 222 | 81.5% [73.5, 87.5] (n = 222) |
| ninja-smoke-screen | 195 | 90.8% [83.6, 95.0] (n = 195) |
| pirate-broadside | 271 | 92.6% [87.0, 95.9] (n = 271) |
| pirate-plunder | 262 | 98.1% [94.3, 99.4] (n = 262) |
| pirate-victory-rum | 256 | 91.0% [84.8, 94.8] (n = 256) |
| spell-shield | 2399 | 56.4% [53.5, 59.2] (n = 2399) |
| time-snare | 2285 | 72.6% [70.0, 75.1] (n = 2285) |
| weakening-curse | 2445 | 75.1% [72.6, 77.5] (n = 2445) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6891 (20.4%); chaotic-battlefield: 6714 (19.9%); heavy-fog: 6662 (19.8%); knights-kingdom: 6609 (19.6%); wind-festival: 6852 (20.3%) |
| Chosen by the previous loser | blood-moon: 5139; chaotic-battlefield: 5146; heavy-fog: 5106; knights-kingdom: 5117; wind-festival: 5220 |
| The chooser wins the duel | 43.8% [43.1, 44.6] (n = 25728) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 38.63, sd 5.37; max 68 |
| Loser's power | mean 32.34, sd 4.58 |
| Margin | mean 6.28, sd 5.06; max 37 |
| Final power quantiles (10/25/50/75/90%) | 28 / 32 / 35 / 39 / 43 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.6% [49.1, 50.1] (n = 36040) |
| strength MODERATE | 46.1% [45.4, 46.8] (n = 26661) |
| strength STRONG | 74.0% [72.0, 75.9] (n = 3689) |
| strength EXCEPTIONAL | 78.9% [75.3, 82.1] (n = 1066) |
| stat total 15 | 77.6% [72.3, 82.2] (n = 514) |
| stat total 16 | 80.1% [75.1, 84.3] (n = 552) |
| stat total 17 | 74.3% [69.6, 78.5] (n = 716) |
| stat total 18 | 73.9% [71.7, 76.1] (n = 2973) |
| stat total 19 | 54.5% [53.2, 55.8] (n = 9804) |
| stat total 20 | 41.2% [40.3, 42.1] (n = 16857) |
| stat total 21 | 47.0% [46.3, 47.7] (n = 26122) |
| stat total 22 | 56.4% [55.2, 57.7] (n = 9918) |
| submitted stance ATTACK | 45.8% [45.3, 46.3] (n = 38836) |
| submitted stance DEFENSE | 62.5% [61.6, 63.4] (n = 18754) |
| submitted stance SPEED | 42.8% [41.4, 44.1] (n = 9866) |
| Own ability decisive (all fighters) | 8.5% [8.3, 8.8] (n = 67378) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 228 | 140 | 97.9% [92.1, 99.4] (n = 140) | 78.9% [70.6, 85.4] (n = 228) | 100.0% [97.3, 100.0] (n = 140) | 62.1% [50.5, 72.6] (n = 140) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 192 | 115 | 96.5% [88.2, 99.0] (n = 115) | 74.5% [64.7, 82.3] (n = 192) | 100.0% [96.8, 100.0] (n = 115) | 24.3% [15.4, 36.3] (n = 115) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 304 | 191 | 91.6% [84.4, 95.7] (n = 191) | 73.4% [65.6, 79.9] (n = 304) | 100.0% [98.0, 100.0] (n = 191) | 22.0% [15.0, 31.1] (n = 191) | high |
| mage_chronomancer | Mage | STRONG | 17 | 254 | 174 | 91.4% [83.8, 95.6] (n = 174) | 72.0% [63.9, 79.0] (n = 254) | 98.9% [93.8, 99.8] (n = 174) | 43.1% [33.3, 53.4] (n = 174) | high |
| mage_storm_caller | Mage | STRONG | 18 | 608 | 455 | 89.0% [84.1, 92.6] (n = 455) | 60.9% [55.3, 66.2] (n = 608) | 100.0% [99.2, 100.0] (n = 455) | 30.1% [24.7, 36.1] (n = 455) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 600 | 431 | 86.1% [80.8, 90.1] (n = 431) | 71.7% [66.3, 76.5] (n = 600) | 98.6% [96.0, 99.5] (n = 431) | 12.8% [9.0, 17.8] (n = 431) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 606 | 412 | 84.0% [78.2, 88.4] (n = 412) | 58.3% [52.6, 63.7] (n = 606) | 95.6% [91.4, 97.8] (n = 412) | 24.8% [19.5, 30.9] (n = 412) | high |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 214 | 149 | 82.6% [72.4, 89.5] (n = 149) | 72.4% [63.4, 80.0] (n = 214) | 100.0% [97.5, 100.0] (n = 149) | 32.9% [23.3, 44.1] (n = 149) | high |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 198 | 108 | 77.8% [65.0, 86.8] (n = 108) | 75.3% [66.2, 82.6] (n = 198) | 98.1% [90.2, 99.7] (n = 108) | 21.3% [12.7, 33.5] (n = 108) | high |
| knight_stone_wall | Knight | WEAK | 21 | 1878 | 1820 | 76.4% [73.5, 79.0] (n = 1820) | 62.8% [59.7, 65.8] (n = 1878) | 99.8% [99.2, 99.9] (n = 1820) | 10.7% [8.9, 12.8] (n = 1816) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 558 | 372 | 75.8% [68.9, 81.6] (n = 372) | 56.8% [50.8, 62.6] (n = 558) | 95.7% [91.7, 97.8] (n = 372) | 19.5% [14.5, 25.6] (n = 370) | high |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 170 | 124 | 75.8% [63.8, 84.8] (n = 124) | 65.9% [55.6, 74.9] (n = 170) | 88.7% [78.5, 94.4] (n = 124) | 45.2% [33.4, 57.5] (n = 124) | high |
| mage_alchemist | Mage | STRONG | 18 | 376 | 250 | 75.2% [67.3, 81.7] (n = 250) | 60.9% [53.8, 67.6] (n = 376) | 97.6% [93.2, 99.2] (n = 250) | 20.0% [14.0, 27.7] (n = 250) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 678 | 428 | 73.4% [67.1, 78.8] (n = 428) | 66.1% [60.5, 71.3] (n = 678) | 49.1% [42.8, 55.3] (n = 428) | 10.7% [7.2, 15.8] (n = 428) | high |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 192 | 142 | 70.4% [59.3, 79.5] (n = 142) | 54.7% [45.1, 63.9] (n = 192) | 98.6% [92.4, 99.8] (n = 142) | 43.0% [32.1, 54.6] (n = 142) | high |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 264 | 164 | 69.5% [59.4, 78.1] (n = 164) | 62.9% [54.7, 70.4] (n = 264) | 98.2% [93.2, 99.5] (n = 164) | 20.1% [13.1, 29.6] (n = 164) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 714 | 492 | 68.5% [62.6, 73.8] (n = 492) | 61.9% [56.7, 66.9] (n = 714) | 32.7% [27.6, 38.3] (n = 492) | 6.7% [4.3, 10.3] (n = 492) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 638 | 485 | 68.2% [62.6, 73.4] (n = 485) | 57.2% [51.9, 62.3] (n = 638) | 83.3% [77.9, 87.6] (n = 485) | 20.4% [16.0, 25.7] (n = 485) | high |
| pirate_powder_monkey | Pirate | STRONG | 17 | 286 | 187 | 66.3% [56.0, 75.3] (n = 187) | 61.2% [53.0, 68.8] (n = 286) | 100.0% [98.0, 100.0] (n = 187) | 17.1% [11.1, 25.5] (n = 187) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 2468 | 2126 | 64.9% [62.0, 67.7] (n = 2126) | 47.8% [45.3, 50.4] (n = 2468) | 99.3% [98.6, 99.6] (n = 2126) | 15.1% [13.1, 17.4] (n = 2098) | high |
| knight_iron_charger | Knight | WEAK | 22 | 2640 | 2523 | 64.6% [61.9, 67.3] (n = 2523) | 58.1% [55.6, 60.6] (n = 2640) | 11.6% [9.8, 13.6] (n = 2523) | 1.2% [0.8, 2.0] (n = 2523) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 22 | 2702 | 2595 | 64.5% [61.9, 67.0] (n = 2595) | 52.9% [50.4, 55.5] (n = 2702) | 99.9% [99.6, 100.0] (n = 2595) | 13.6% [11.9, 15.4] (n = 2595) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 1244 | 901 | 64.5% [60.0, 68.7] (n = 901) | 48.9% [45.0, 52.8] (n = 1244) | 87.8% [84.3, 90.6] (n = 901) | 36.9% [32.5, 41.5] (n = 881) | high |
| pirate_mutineer | Pirate | MODERATE | 19 | 1284 | 820 | 63.3% [58.7, 67.7] (n = 820) | 46.2% [42.5, 49.9] (n = 1284) | 41.7% [37.0, 46.5] (n = 820) | 5.7% [3.8, 8.5] (n = 820) | high |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 678 | 443 | 63.0% [57.0, 68.6] (n = 443) | 55.3% [50.1, 60.4] (n = 678) | 22.8% [17.7, 28.8] (n = 443) | 2.7% [1.3, 5.6] (n = 443) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1874 | 1814 | 63.0% [59.8, 66.0] (n = 1814) | 58.0% [54.8, 61.1] (n = 1874) | 14.4% [12.1, 17.2] (n = 1814) | 2.7% [1.8, 3.9] (n = 1814) | high |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 180 | 124 | 62.9% [50.7, 73.6] (n = 124) | 58.9% [49.0, 68.1] (n = 180) | 100.0% [97.0, 100.0] (n = 124) | 13.1% [6.8, 23.8] (n = 122) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1876 | 1651 | 60.4% [57.0, 63.8] (n = 1651) | 61.9% [58.7, 64.9] (n = 1876) | 18.0% [15.6, 20.8] (n = 1651) | 3.8% [2.7, 5.3] (n = 1651) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1830 | 1746 | 60.2% [56.9, 63.4] (n = 1746) | 54.3% [51.1, 57.4] (n = 1830) | 87.4% [85.1, 89.4] (n = 1746) | 15.0% [12.9, 17.4] (n = 1746) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 1166 | 1090 | 59.8% [55.6, 63.9] (n = 1090) | 53.6% [49.9, 57.3] (n = 1166) | 55.0% [50.5, 59.5] (n = 1090) | 10.7% [8.4, 13.6] (n = 1090) | high |
| ninja_silent_fang | Ninja | STRONG | 18 | 630 | 492 | 57.9% [51.7, 63.9] (n = 492) | 48.6% [43.1, 54.0] (n = 630) | 48.8% [42.5, 55.1] (n = 492) | 5.5% [3.3, 9.1] (n = 492) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 660 | 561 | 57.2% [51.5, 62.7] (n = 561) | 59.5% [54.3, 64.6] (n = 660) | 38.5% [33.0, 44.4] (n = 561) | 9.1% [6.3, 13.0] (n = 561) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 1180 | 821 | 56.9% [52.2, 61.5] (n = 821) | 53.7% [49.9, 57.5] (n = 1180) | 90.5% [87.1, 93.1] (n = 821) | 11.4% [8.8, 14.8] (n = 821) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 754 | 546 | 55.7% [49.6, 61.6] (n = 546) | 50.7% [45.5, 55.8] (n = 754) | 87.5% [82.6, 91.3] (n = 546) | 13.8% [10.4, 18.1] (n = 544) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 1912 | 1802 | 54.2% [50.8, 57.5] (n = 1802) | 53.8% [50.8, 56.7] (n = 1912) | 27.0% [24.2, 30.1] (n = 1802) | 6.3% [4.9, 8.1] (n = 1784) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 1346 | 851 | 54.2% [49.7, 58.6] (n = 851) | 41.9% [38.3, 45.6] (n = 1346) | 19.3% [15.8, 23.3] (n = 851) | 3.4% [2.1, 5.5] (n = 851) |  |
| mage_arcane_scholar | Mage | WEAK | 22 | 2426 | 2274 | 54.0% [51.3, 56.6] (n = 2274) | 51.2% [48.4, 53.9] (n = 2426) | 56.6% [54.2, 58.8] (n = 2274) | 12.0% [10.4, 14.0] (n = 2274) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 1876 | 1798 | 53.0% [49.9, 56.1] (n = 1798) | 52.9% [49.8, 56.1] (n = 1876) | 51.5% [47.8, 55.2] (n = 1798) | 9.0% [7.2, 11.0] (n = 1798) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 1298 | 938 | 46.8% [42.2, 51.4] (n = 938) | 41.8% [38.1, 45.5] (n = 1298) | 33.2% [29.0, 37.6] (n = 938) | 7.5% [5.4, 10.2] (n = 938) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 246 | 164 | 45.1% [35.0, 55.7] (n = 164) | 47.6% [39.0, 56.3] (n = 246) | 100.0% [97.7, 100.0] (n = 164) | 17.7% [11.2, 26.8] (n = 164) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 2574 | 1765 | 44.1% [41.0, 47.2] (n = 1765) | 42.2% [39.7, 44.8] (n = 2574) | 86.1% [83.5, 88.2] (n = 1765) | 14.1% [11.9, 16.5] (n = 1765) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 2658 | 2526 | 42.2% [39.5, 44.9] (n = 2526) | 46.6% [44.1, 49.2] (n = 2658) | 12.5% [10.7, 14.6] (n = 2526) | 1.1% [0.7, 1.8] (n = 2526) | low |
| ninja_steel_leaf | Ninja | WEAK | 21 | 1896 | 1499 | 42.1% [38.6, 45.6] (n = 1499) | 46.9% [43.8, 50.0] (n = 1896) | 58.0% [54.2, 61.7] (n = 1499) | 7.7% [6.0, 9.7] (n = 1499) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 2038 | 1951 | 41.8% [38.6, 45.0] (n = 1951) | 50.1% [47.2, 53.1] (n = 2038) | 31.5% [28.3, 34.8] (n = 1951) | 8.4% [6.8, 10.3] (n = 1951) | low |
| knight_grail_seeker | Knight | WEAK | 21 | 1828 | 1634 | 41.1% [38.0, 44.4] (n = 1634) | 54.5% [51.4, 57.5] (n = 1828) | 39.9% [36.6, 43.3] (n = 1634) | 7.2% [5.7, 9.1] (n = 1634) | low |
| knight_sun_lancer | Knight | MODERATE | 20 | 2516 | 2155 | 41.0% [38.2, 43.8] (n = 2155) | 44.2% [41.6, 46.7] (n = 2516) | 43.7% [40.5, 46.9] (n = 2155) | 8.7% [7.1, 10.5] (n = 2155) | low |
| mage_star_sage | Mage | MODERATE | 20 | 2742 | 2375 | 39.8% [37.1, 42.6] (n = 2375) | 41.0% [38.5, 43.6] (n = 2742) | 46.0% [43.1, 49.0] (n = 2375) | 12.5% [10.7, 14.6] (n = 2375) | low |
| ninja_moon_veil | Ninja | WEAK | 21 | 1992 | 1808 | 38.7% [35.6, 41.9] (n = 1808) | 50.3% [47.2, 53.4] (n = 1992) | 11.5% [9.5, 13.9] (n = 1808) | 1.8% [1.1, 2.9] (n = 1808) | low |
| pirate_iron_hook | Pirate | WEAK | 21 | 1836 | 1618 | 38.4% [35.3, 41.6] (n = 1618) | 48.3% [45.2, 51.4] (n = 1836) | 16.8% [14.4, 19.6] (n = 1618) | 2.4% [1.6, 3.7] (n = 1618) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 2542 | 2168 | 37.9% [35.1, 40.7] (n = 2168) | 41.7% [39.2, 44.3] (n = 2542) | 13.1% [11.1, 15.3] (n = 2168) | 5.4% [4.2, 6.9] (n = 2168) | low |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1924 | 1740 | 37.3% [34.2, 40.5] (n = 1740) | 52.9% [49.8, 56.0] (n = 1924) | 11.4% [9.5, 13.7] (n = 1740) | 2.0% [1.3, 3.1] (n = 1740) | low |
| pirate_storm_captain | Pirate | MODERATE | 20 | 2554 | 2190 | 36.9% [34.1, 39.8] (n = 2190) | 41.9% [39.4, 44.4] (n = 2554) | 43.1% [40.0, 46.2] (n = 2190) | 5.7% [4.6, 7.1] (n = 2190) | low |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 1982 | 1788 | 36.3% [33.2, 39.5] (n = 1788) | 45.2% [42.2, 48.2] (n = 1982) | 39.9% [36.7, 43.3] (n = 1788) | 7.2% [5.6, 9.1] (n = 1788) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 2492 | 1713 | 34.6% [31.6, 37.7] (n = 1713) | 37.2% [34.7, 39.7] (n = 2492) | 0.0% [0.0, 0.2] (n = 1713) | 0.0% [0.0, 0.2] (n = 1713) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 666 | 447 | 34.5% [28.5, 41.0] (n = 447) | 46.5% [41.1, 52.0] (n = 666) | 100.0% [99.1, 100.0] (n = 447) | 4.7% [2.7, 8.2] (n = 447) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 730 | 462 | 32.9% [27.4, 39.0] (n = 462) | 46.2% [41.3, 51.1] (n = 730) | 23.2% [18.0, 29.3] (n = 462) | 1.5% [0.6, 3.9] (n = 460) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 1250 | 1080 | 32.9% [29.2, 36.7] (n = 1080) | 42.9% [39.1, 46.8] (n = 1250) | 32.3% [28.6, 36.2] (n = 1080) | 5.1% [3.6, 7.2] (n = 1080) | low |
| mage_battle_mage | Mage | WEAK | 21 | 1994 | 1768 | 32.7% [29.9, 35.8] (n = 1768) | 50.1% [47.0, 53.1] (n = 1994) | 12.7% [10.6, 15.1] (n = 1768) | 2.2% [1.4, 3.4] (n = 1768) | low |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 2692 | 2365 | 31.0% [28.5, 33.6] (n = 2365) | 38.1% [35.8, 40.4] (n = 2692) | 23.7% [21.0, 26.6] (n = 2365) | 4.7% [3.7, 6.1] (n = 2365) | low |
| mage_ley_walker | Mage | WEAK | 21 | 1866 | 1685 | 26.4% [23.5, 29.6] (n = 1685) | 45.6% [42.5, 48.7] (n = 1866) | 40.4% [37.0, 43.9] (n = 1685) | 5.9% [4.5, 7.6] (n = 1685) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2501 | 75.7% [73.3, 78.0] (n = 2501) | 25.3% [23.0, 27.7] (n = 2501) |
| flame-blade | universal | 5589 | 71.7% [70.1, 73.3] (n = 5589) | 28.8% [27.2, 30.5] (n = 5589) |
| iron-fortress | universal | 5089 | 63.4% [61.5, 65.2] (n = 5089) | 23.7% [22.1, 25.3] (n = 5089) |
| knight-aegis | Knight | 215 | 89.3% [82.3, 93.8] (n = 215) | 2.3% [0.8, 6.8] (n = 215) |
| knight-hold-the-line | Knight | 209 | 97.1% [92.5, 98.9] (n = 209) | 14.4% [8.7, 22.8] (n = 209) |
| knight-rally-banner | Knight | 242 | 95.5% [90.3, 97.9] (n = 242) | 13.2% [8.4, 20.3] (n = 242) |
| lightning-dash | universal | 2399 | 77.4% [74.9, 79.7] (n = 2399) | 28.4% [25.9, 31.0] (n = 2399) |
| mage-arcane-surge | Mage | 229 | 93.4% [87.8, 96.6] (n = 229) | 20.5% [14.4, 28.3] (n = 229) |
| mage-counterspell | Mage | 227 | 89.0% [82.2, 93.4] (n = 227) | 18.9% [13.2, 26.5] (n = 227) |
| mage-transmutation | Mage | 241 | 79.3% [71.2, 85.5] (n = 241) | 17.8% [12.3, 25.1] (n = 241) |
| mirror-curse | universal | 2508 | 63.7% [60.9, 66.4] (n = 2508) | 22.3% [20.1, 24.8] (n = 2506) |
| ninja-assassins-mark | Ninja | 243 | 92.6% [86.8, 96.0] (n = 243) | 9.1% [4.9, 16.1] (n = 243) |
| ninja-shadow-feint | Ninja | 222 | 81.5% [73.5, 87.5] (n = 222) | 27.5% [20.3, 36.1] (n = 222) |
| ninja-smoke-screen | Ninja | 195 | 90.8% [83.6, 95.0] (n = 195) | 14.4% [8.9, 22.4] (n = 195) |
| pirate-broadside | Pirate | 271 | 92.6% [87.0, 95.9] (n = 271) | 18.1% [12.4, 25.6] (n = 271) |
| pirate-plunder | Pirate | 262 | 98.1% [94.3, 99.4] (n = 262) | 19.8% [14.1, 27.2] (n = 262) |
| pirate-victory-rum | Pirate | 256 | 91.0% [84.8, 94.8] (n = 256) | 14.8% [9.8, 21.8] (n = 256) |
| spell-shield | universal | 2399 | 56.4% [53.5, 59.2] (n = 2399) | 5.4% [4.3, 6.9] (n = 2377) |
| time-snare | universal | 2285 | 72.6% [70.0, 75.1] (n = 2285) | 23.5% [21.2, 26.1] (n = 2285) |
| weakening-curse | universal | 2445 | 75.1% [72.6, 77.5] (n = 2445) | 26.7% [24.3, 29.1] (n = 2445) |

