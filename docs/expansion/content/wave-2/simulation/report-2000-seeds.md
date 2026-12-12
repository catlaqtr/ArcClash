# Contract-v3 simulation report: E5 Wave 2 proposal (dev-e5-wave2, c47a7e5c4843)

> **Proposed Wave 2 content (provisional, not approved) beside the approved Wave 1 content. Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave2` (content hash `c47a7e5c4843…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 2 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 24.3% [23.1, 25.6] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.4% [11.5, 13.4] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.7% [33.4, 36.0] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16402 |
| Duels per set | 3: 1057 (26.4%); 4: 1484 (37.1%); 5: 1459 (36.5%) |
| Seat 1 wins the set | 50.1% [49.8, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16402) |
| Initial marker holder wins the set | 50.5% [50.1, 50.9] (n = 4000) |
| Marker holder wins a duel | 50.7% [50.5, 50.9] (n = 16402) |
| Tie-breaks | FINAL_SPEED: 738 (4.5%); NONE: 15466 (94.3%); PRIORITY_MARKER: 198 (1.2%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 5578 | 4627 | 46.2% [44.3, 48.2] (n = 4627) |
| Demon | 18322 | 6086 | 4968 | 49.8% [48.0, 51.5] (n = 4968) |
| Knight | 12002 | 4058 | 3305 | 51.1% [48.8, 53.4] (n = 3305) |
| Mage | 11846 | 3740 | 3056 | 44.0% [41.6, 46.4] (n = 3056) |
| Ninja | 12770 | 4292 | 3498 | 54.1% [51.9, 56.3] (n = 3498) |
| Pirate | 12482 | 4244 | 3489 | 53.1% [50.9, 55.2] (n = 3489) |
| Samurai | 18448 | 6056 | 4935 | 49.3% [47.5, 51.1] (n = 4935) |
| Undead | 17424 | 5946 | 4926 | 52.4% [50.7, 54.2] (n = 4926) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 360 | 25.8% [20.2, 32.4] (n = 360) |
| 2+1+1+1 | 1854 | 29.9% [27.4, 32.6] (n = 1854) |
| 2+2+1 | 1370 | 41.8% [38.5, 45.0] (n = 1370) |
| 3+1+1 | 810 | 49.1% [44.6, 53.7] (n = 810) |
| 3+2 | 2512 | 65.0% [62.8, 67.2] (n = 2512) |
| 4+1 | 996 | 66.7% [62.7, 70.4] (n = 996) |
| 5 | 98 | 85.7% [73.3, 92.9] (n = 98) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4118 |
| partnership qualifies | 1544 |
| two factions with two fighters, not partners | 2338 |

| Deck archetype | Set win rate |
|---|---|
| duo | 76.7% [74.0, 79.2] (n = 1604) |
| pair-duo | 56.8% [53.8, 59.7] (n = 1638) |
| quad | 41.7% [38.7, 44.7] (n = 1610) |
| random | 32.0% [29.2, 34.9] (n = 1594) |
| ready | 42.4% [39.4, 45.5] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32804 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11606 | 35.4% | 11520 | 0 | 86 | 48.2% [47.2, 49.2] (n = 11606) |
| tier II | 11526 | 35.1% | 11526 | 0 | 0 | 62.7% [61.7, 63.7] (n = 11526) |
| tier III | 374 | 1.1% | 374 | 0 | 0 | 73.8% [66.9, 79.7] (n = 374) |
| partnership | 5915 | 18.0% | 5896 | 0 | 19 | 63.7% [62.1, 65.2] (n = 5915) |
| pair same-faction | 5774 | 17.6% | 5766 | 0 | 8 | 62.3% [60.8, 63.8] (n = 5774) |
| pair cross-faction | 5520 | 16.8% | 5492 | 0 | 28 | 56.3% [54.7, 57.9] (n = 5520) |
| chain 1-faction | 1754 | 5.3% | 1754 | 0 | 0 | 71.3% [68.4, 74.0] (n = 1754) |
| chain 2-faction | 275 | 0.8% | 275 | 0 | 0 | 72.4% [64.4, 79.1] (n = 275) |
| chain 3-faction | 114 | 0.3% | 114 | 0 | 0 | 56.1% [43.5, 68.0] (n = 114) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11294 / 2143 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 314 (14.7%); pair same-faction: 1754 (81.8%) |
| Most selected synergies | samurai-dojo-i (1948), undead-horde-i (1853), demon-legion-i (1796), beast-wild-pack-i (1678), demon-legion-ii (1670), undead-horde-ii (1614), samurai-dojo-ii (1529), beast-wild-pack-ii (1470) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7163 (21.8%); 1: 12685 (38.7%); 2: 8695 (26.5%); 3: 4261 (13.0%) |
| Duel win rate with 0 synergies | 33.0% [31.7, 34.3] (n = 7163) |
| Duel win rate with 1 synergies | 46.0% [45.0, 46.9] (n = 12685) |
| Duel win rate with 2 synergies | 61.8% [60.6, 63.1] (n = 8695) |
| Duel win rate with 3 synergies | 66.5% [64.6, 68.3] (n = 4261) |
| Applied effects on a fighter | mean 3.14, sd 1.63 |
| Own sources with an applied effect | mean 2.15, sd 1.19 |
| Own synergies decided the duel (winner flips without them) | 20.7% [20.1, 21.3] (n = 25641) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 42; magic card: 16; own ability: 42; own magic: 16 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 538 (3.3%); no counter: 5599 (34.1%); one side's counter bonus applied: 10265 (62.6%) |
| The sole counter bonus wins the duel | 72.6% [71.4, 73.7] (n = 10265) |
| Counter cycle | normal: 16402 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 31.5% [31.0, 32.0] (n = 32804) |
| Side with magic wins | 62.6% [61.5, 63.6] (n = 10317) |
| Own magic decided the duel | 19.5% [18.5, 20.6] (n = 10301) |
| Suppressed committed magic | armor-shatter: 30; beast-feral-rage: 10; beast-pack-call: 4; beast-savage-bite: 4; demon-blood-pact: 4; demon-damnation: 2; demon-hex-of-ruin: 12; flame-blade: 25; iron-fortress: 24; knight-aegis: 2; knight-hold-the-line: 4; lightning-dash: 22; mage-arcane-surge: 2; mage-transmutation: 6; mirror-curse: 22; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 8; pirate-broadside: 8; pirate-plunder: 2; pirate-victory-rum: 4; samurai-focused-strike: 4; samurai-perfect-parry: 6; samurai-unwavering-blade: 2; spell-shield: 37; time-snare: 22; undead-deathless: 2; undead-grave-chill: 2; undead-raise-the-fallen: 10; weakening-curse: 29 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 984 | 60.4% [56.1, 64.5] (n = 984) |
| beast-feral-rage | 274 | 61.3% [52.9, 69.1] (n = 274) |
| beast-pack-call | 106 | 65.1% [51.8, 76.4] (n = 106) |
| beast-savage-bite | 122 | 70.5% [58.4, 80.3] (n = 122) |
| demon-blood-pact | 152 | 63.2% [52.2, 72.9] (n = 152) |
| demon-damnation | 149 | 69.1% [57.9, 78.5] (n = 149) |
| demon-hex-of-ruin | 246 | 71.1% [62.8, 78.3] (n = 246) |
| flame-blade | 994 | 63.0% [58.8, 67.0] (n = 994) |
| iron-fortress | 1019 | 69.0% [65.0, 72.7] (n = 1019) |
| knight-aegis | 123 | 62.6% [50.1, 73.6] (n = 123) |
| knight-hold-the-line | 128 | 70.3% [58.1, 80.2] (n = 128) |
| knight-rally-banner | 136 | 73.5% [62.2, 82.4] (n = 136) |
| lightning-dash | 716 | 67.9% [63.0, 72.4] (n = 716) |
| mage-arcane-surge | 101 | 66.3% [52.9, 77.6] (n = 101) |
| mage-counterspell | 108 | 41.7% [29.6, 54.8] (n = 108) |
| mage-transmutation | 109 | 64.2% [51.3, 75.4] (n = 109) |
| mirror-curse | 723 | 46.9% [41.8, 52.0] (n = 723) |
| ninja-assassins-mark | 121 | 66.9% [54.4, 77.5] (n = 121) |
| ninja-shadow-feint | 152 | 65.1% [54.0, 74.8] (n = 152) |
| ninja-smoke-screen | 118 | 73.7% [61.4, 83.2] (n = 118) |
| pirate-broadside | 150 | 66.0% [55.0, 75.5] (n = 150) |
| pirate-plunder | 105 | 81.0% [68.4, 89.3] (n = 105) |
| pirate-victory-rum | 136 | 67.6% [55.8, 77.6] (n = 136) |
| samurai-focused-strike | 118 | 55.1% [42.6, 67.0] (n = 118) |
| samurai-perfect-parry | 257 | 60.7% [52.2, 68.6] (n = 257) |
| samurai-unwavering-blade | 109 | 65.1% [51.9, 76.4] (n = 109) |
| spell-shield | 1023 | 49.1% [44.9, 53.3] (n = 1023) |
| time-snare | 651 | 67.7% [62.5, 72.5] (n = 651) |
| undead-deathless | 144 | 65.3% [54.0, 75.1] (n = 144) |
| undead-grave-chill | 134 | 67.9% [56.1, 77.8] (n = 134) |
| undead-raise-the-fallen | 258 | 63.2% [54.7, 70.9] (n = 258) |
| weakening-curse | 651 | 66.7% [61.6, 71.4] (n = 651) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3111 (19.0%); chaotic-battlefield: 3379 (20.6%); heavy-fog: 3312 (20.2%); knights-kingdom: 3269 (19.9%); wind-festival: 3331 (20.3%) |
| Chosen by the previous loser | blood-moon: 2345; chaotic-battlefield: 2573; heavy-fog: 2466; knights-kingdom: 2501; wind-festival: 2517 |
| The chooser wins the duel | 48.6% [47.4, 49.8] (n = 12402) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 32.54, sd 5.38; max 67 |
| Loser's power | mean 26.76, sd 4.68 |
| Margin | mean 5.79, sd 4.49; max 33 |
| Final power quantiles (10/25/50/75/90%) | 23 / 26 / 29 / 33 / 37 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 61.1% [60.0, 62.3] (n = 10092) |
| strength MODERATE | 47.2% [46.2, 48.1] (n = 13096) |
| strength STRONG | 44.4% [42.9, 46.0] (n = 6004) |
| strength EXCEPTIONAL | 38.5% [36.4, 40.6] (n = 3612) |
| stat total 15 | 37.3% [34.5, 40.1] (n = 2029) |
| stat total 16 | 40.0% [36.7, 43.4] (n = 1583) |
| stat total 17 | 43.3% [39.8, 46.9] (n = 1378) |
| stat total 18 | 44.8% [42.9, 46.6] (n = 4626) |
| stat total 19 | 46.3% [45.1, 47.4] (n = 10354) |
| stat total 20 | 50.6% [48.1, 53.1] (n = 2742) |
| stat total 21 | 60.7% [59.3, 62.0] (n = 8138) |
| stat total 22 | 63.1% [60.1, 65.9] (n = 1954) |
| submitted stance ATTACK | 56.7% [55.6, 57.8] (n = 10832) |
| submitted stance DEFENSE | 47.8% [46.8, 48.9] (n = 11128) |
| submitted stance SPEED | 45.5% [44.4, 46.6] (n = 10844) |
| Own ability decisive (all fighters) | 11.5% [11.1, 12.0] (n = 32762) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 310 | 269 | 73.6% [65.4, 80.4] (n = 269) | 61.0% [53.2, 68.2] (n = 310) | 92.6% [86.8, 95.9] (n = 269) | 13.8% [9.0, 20.5] (n = 269) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 318 | 257 | 70.4% [62.1, 77.6] (n = 257) | 58.8% [51.2, 66.0] (n = 318) | 30.4% [23.1, 38.7] (n = 257) | 7.4% [4.0, 13.2] (n = 257) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 258 | 192 | 70.3% [60.6, 78.5] (n = 192) | 64.0% [55.4, 71.7] (n = 258) | 32.8% [24.3, 42.7] (n = 192) | 2.1% [0.6, 7.3] (n = 192) | high |
| undead_restless_shade | Undead | WEAK | 21 | 268 | 230 | 70.0% [61.2, 77.5] (n = 230) | 51.5% [43.2, 59.7] (n = 268) | 72.2% [63.4, 79.5] (n = 230) | 16.1% [10.6, 23.7] (n = 230) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 288 | 222 | 69.8% [60.6, 77.7] (n = 222) | 55.2% [47.2, 63.0] (n = 288) | 31.1% [23.2, 40.2] (n = 222) | 3.6% [1.4, 8.9] (n = 222) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 326 | 270 | 68.9% [60.8, 75.9] (n = 270) | 53.7% [46.3, 60.9] (n = 326) | 23.3% [17.1, 31.0] (n = 270) | 1.5% [0.4, 5.2] (n = 270) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 284 | 218 | 67.4% [58.3, 75.4] (n = 218) | 57.7% [49.9, 65.2] (n = 284) | 28.0% [20.4, 37.1] (n = 218) | 6.4% [3.2, 12.4] (n = 218) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 261 | 67.0% [58.9, 74.3] (n = 261) | 59.5% [51.9, 66.6] (n = 306) | 28.4% [21.4, 36.6] (n = 261) | 4.2% [1.9, 9.0] (n = 261) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 314 | 247 | 66.8% [58.1, 74.5] (n = 247) | 61.5% [53.9, 68.5] (n = 314) | 29.1% [22.0, 37.5] (n = 247) | 7.3% [3.9, 13.3] (n = 247) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 262 | 216 | 65.7% [56.4, 74.0] (n = 216) | 51.9% [43.5, 60.2] (n = 262) | 35.6% [27.2, 45.1] (n = 216) | 8.3% [4.4, 15.1] (n = 216) | high |
| ninja_hollow_mask | Ninja | STRONG | 17 | 270 | 204 | 65.7% [56.2, 74.0] (n = 204) | 63.3% [55.2, 70.8] (n = 270) | 100.0% [98.2, 100.0] (n = 204) | 43.1% [34.2, 52.6] (n = 204) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 228 | 186 | 64.0% [54.0, 72.9] (n = 186) | 46.9% [38.2, 55.8] (n = 228) | 39.8% [30.4, 49.9] (n = 186) | 4.8% [2.0, 11.0] (n = 186) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 250 | 199 | 63.8% [54.0, 72.6] (n = 199) | 53.6% [45.0, 62.0] (n = 250) | 34.7% [26.1, 44.4] (n = 199) | 5.0% [2.2, 11.2] (n = 199) |  |
| demon_soul_taker | Demon | STRONG | 18 | 340 | 275 | 63.6% [55.7, 70.9] (n = 275) | 53.8% [46.7, 60.8] (n = 340) | 96.4% [91.8, 98.4] (n = 275) | 29.1% [22.4, 36.8] (n = 275) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 284 | 233 | 63.5% [54.9, 71.4] (n = 233) | 52.8% [44.9, 60.6] (n = 284) | 40.3% [31.9, 49.4] (n = 233) | 4.3% [1.9, 9.3] (n = 233) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 252 | 222 | 63.5% [54.2, 71.9] (n = 222) | 53.6% [45.1, 61.9] (n = 252) | 25.2% [18.0, 34.1] (n = 222) | 3.6% [1.4, 8.9] (n = 222) |  |
| mage_ley_walker | Mage | WEAK | 21 | 242 | 183 | 63.4% [53.2, 72.5] (n = 183) | 52.9% [44.4, 61.2] (n = 242) | 41.0% [31.7, 50.9] (n = 183) | 6.6% [3.0, 13.6] (n = 183) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 258 | 199 | 63.3% [53.7, 72.0] (n = 199) | 56.2% [47.8, 64.2] (n = 258) | 39.2% [30.2, 49.0] (n = 199) | 7.0% [3.5, 13.5] (n = 199) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 308 | 251 | 62.9% [54.4, 70.8] (n = 251) | 61.4% [53.8, 68.4] (n = 308) | 87.3% [80.3, 92.0] (n = 251) | 12.4% [7.8, 18.9] (n = 251) |  |
| undead_grave_digger | Undead | WEAK | 21 | 626 | 492 | 62.6% [56.5, 68.3] (n = 492) | 51.8% [46.4, 57.0] (n = 626) | 43.5% [37.5, 49.7] (n = 492) | 8.3% [5.5, 12.3] (n = 492) | high |
| demon_shade_cultist | Demon | WEAK | 21 | 232 | 189 | 62.4% [52.4, 71.5] (n = 189) | 61.2% [52.4, 69.4] (n = 232) | 11.6% [6.6, 19.7] (n = 189) | 2.1% [0.6, 7.4] (n = 189) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 306 | 239 | 62.3% [53.5, 70.4] (n = 239) | 55.9% [48.1, 63.3] (n = 306) | 27.2% [19.9, 36.0] (n = 239) | 2.9% [1.1, 7.5] (n = 239) |  |
| undead_bone_archer | Undead | WEAK | 21 | 252 | 206 | 62.1% [52.6, 70.8] (n = 206) | 56.7% [48.2, 64.9] (n = 252) | 52.9% [43.4, 62.2] (n = 206) | 9.7% [5.4, 16.7] (n = 206) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 262 | 212 | 61.3% [52.1, 69.8] (n = 212) | 55.0% [46.7, 63.0] (n = 262) | 20.3% [13.8, 28.9] (n = 212) | 7.1% [3.6, 13.5] (n = 212) |  |
| beast_wild_boar | Beast | WEAK | 21 | 246 | 206 | 61.2% [51.5, 70.0] (n = 206) | 55.7% [46.9, 64.1] (n = 246) | 16.0% [10.2, 24.2] (n = 206) | 6.8% [3.3, 13.4] (n = 206) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 260 | 216 | 61.1% [51.8, 69.7] (n = 216) | 58.5% [50.1, 66.3] (n = 260) | 29.6% [21.7, 39.1] (n = 216) | 3.7% [1.4, 9.1] (n = 216) |  |
| undead_banshee | Undead | STRONG | 18 | 706 | 587 | 61.0% [55.4, 66.3] (n = 587) | 50.4% [45.5, 55.3] (n = 706) | 94.4% [91.1, 96.5] (n = 587) | 31.9% [27.0, 37.2] (n = 587) | high |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 270 | 225 | 60.4% [51.3, 69.0] (n = 225) | 53.0% [44.7, 61.0] (n = 270) | 99.1% [95.1, 99.8] (n = 225) | 34.2% [26.1, 43.3] (n = 225) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 670 | 544 | 60.1% [54.3, 65.7] (n = 544) | 49.4% [44.4, 54.4] (n = 670) | 18.4% [14.2, 23.5] (n = 544) | 2.6% [1.3, 5.1] (n = 544) |  |
| mage_star_sage | Mage | MODERATE | 20 | 228 | 198 | 59.1% [49.6, 67.9] (n = 198) | 59.6% [50.9, 67.8] (n = 228) | 33.3% [24.9, 43.0] (n = 198) | 6.6% [3.3, 12.7] (n = 198) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 606 | 504 | 58.3% [52.2, 64.2] (n = 504) | 52.6% [47.3, 57.9] (n = 606) | 39.3% [33.5, 45.4] (n = 504) | 4.4% [2.5, 7.6] (n = 504) |  |
| mage_battle_mage | Mage | WEAK | 21 | 244 | 196 | 58.2% [48.4, 67.3] (n = 196) | 55.3% [46.8, 63.5] (n = 244) | 31.6% [23.3, 41.3] (n = 196) | 1.0% [0.2, 5.6] (n = 196) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 226 | 185 | 57.8% [47.9, 67.2] (n = 185) | 47.8% [39.0, 56.7] (n = 226) | 36.2% [27.1, 46.4] (n = 185) | 11.4% [6.5, 19.0] (n = 185) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 240 | 196 | 57.7% [47.8, 66.9] (n = 196) | 50.4% [41.7, 59.1] (n = 240) | 56.1% [46.3, 65.5] (n = 196) | 14.8% [9.1, 23.0] (n = 196) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 268 | 230 | 57.4% [48.6, 65.8] (n = 230) | 59.7% [51.6, 67.3] (n = 268) | 95.2% [89.8, 97.8] (n = 230) | 30.4% [23.0, 39.0] (n = 230) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 290 | 258 | 57.4% [48.8, 65.6] (n = 258) | 58.6% [50.7, 66.2] (n = 290) | 31.8% [24.3, 40.3] (n = 258) | 4.7% [2.1, 9.8] (n = 258) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 600 | 504 | 57.1% [51.2, 62.9] (n = 504) | 44.3% [39.0, 49.8] (n = 600) | 19.8% [15.5, 25.1] (n = 504) | 1.6% [0.7, 3.8] (n = 504) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 268 | 220 | 56.8% [47.4, 65.8] (n = 220) | 50.7% [42.6, 58.9] (n = 268) | 100.0% [98.3, 100.0] (n = 220) | 14.4% [9.1, 21.9] (n = 216) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 280 | 225 | 56.4% [47.0, 65.4] (n = 225) | 53.2% [45.3, 61.0] (n = 280) | 36.4% [28.3, 45.4] (n = 225) | 2.7% [0.9, 7.6] (n = 225) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 246 | 205 | 56.1% [46.6, 65.1] (n = 205) | 53.7% [45.1, 62.0] (n = 246) | 79.5% [70.3, 86.4] (n = 205) | 14.1% [8.8, 22.0] (n = 205) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 654 | 540 | 55.7% [49.8, 61.5] (n = 540) | 47.9% [42.7, 53.0] (n = 654) | 37.4% [32.0, 43.2] (n = 540) | 5.0% [3.0, 8.2] (n = 540) |  |
| beast_cave_bear | Beast | WEAK | 21 | 218 | 191 | 55.5% [45.6, 65.0] (n = 191) | 49.5% [40.4, 58.7] (n = 218) | 37.2% [28.2, 47.2] (n = 191) | 6.3% [2.9, 13.0] (n = 191) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 284 | 226 | 54.9% [45.6, 63.8] (n = 226) | 58.5% [50.3, 66.1] (n = 284) | 91.2% [84.5, 95.1] (n = 226) | 26.1% [18.9, 34.9] (n = 226) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 268 | 230 | 54.8% [45.7, 63.6] (n = 230) | 55.2% [47.1, 63.1] (n = 268) | 38.3% [30.0, 47.3] (n = 230) | 9.6% [5.4, 16.3] (n = 230) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 266 | 230 | 54.8% [45.8, 63.4] (n = 230) | 54.9% [46.7, 62.8] (n = 266) | 8.7% [4.8, 15.2] (n = 230) | 1.7% [0.5, 6.1] (n = 230) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 268 | 223 | 54.7% [45.6, 63.5] (n = 223) | 50.0% [41.9, 58.1] (n = 268) | 27.4% [20.0, 36.2] (n = 223) | 5.4% [2.5, 11.3] (n = 223) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 268 | 218 | 54.6% [45.3, 63.6] (n = 218) | 52.2% [44.0, 60.3] (n = 268) | 97.7% [93.2, 99.2] (n = 218) | 40.4% [31.7, 49.7] (n = 218) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 616 | 482 | 54.6% [48.4, 60.6] (n = 482) | 49.4% [44.1, 54.6] (n = 616) | 31.5% [26.0, 37.6] (n = 482) | 2.7% [1.3, 5.5] (n = 482) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 290 | 239 | 54.4% [45.6, 62.9] (n = 239) | 51.4% [43.5, 59.2] (n = 290) | 97.5% [92.9, 99.1] (n = 239) | 18.4% [12.7, 26.0] (n = 239) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 246 | 199 | 54.3% [44.7, 63.5] (n = 199) | 41.5% [33.5, 49.9] (n = 246) | 92.0% [85.3, 95.7] (n = 199) | 17.1% [11.1, 25.3] (n = 199) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 600 | 504 | 53.8% [47.6, 59.8] (n = 504) | 45.2% [39.9, 50.5] (n = 600) | 28.4% [23.2, 34.2] (n = 504) | 3.2% [1.6, 6.1] (n = 504) |  |
| knight_iron_charger | Knight | WEAK | 21 | 260 | 224 | 53.6% [44.4, 62.5] (n = 224) | 53.8% [45.5, 62.0] (n = 260) | 8.0% [4.3, 14.6] (n = 224) | 0.9% [0.2, 4.9] (n = 224) |  |
| beast_den_mother | Beast | MODERATE | 20 | 262 | 201 | 53.2% [43.7, 62.5] (n = 201) | 48.5% [40.3, 56.7] (n = 262) | 42.3% [33.2, 51.9] (n = 201) | 8.0% [4.2, 14.8] (n = 199) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 218 | 164 | 53.0% [42.6, 63.2] (n = 164) | 56.0% [46.9, 64.6] (n = 218) | 38.4% [28.8, 49.1] (n = 164) | 7.9% [4.0, 15.1] (n = 164) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 292 | 229 | 52.4% [43.4, 61.3] (n = 229) | 54.1% [46.2, 61.8] (n = 292) | 36.7% [28.4, 45.8] (n = 229) | 5.2% [2.4, 11.0] (n = 229) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 226 | 190 | 52.1% [42.4, 61.7] (n = 190) | 55.3% [46.2, 64.0] (n = 226) | 61.6% [51.6, 70.7] (n = 190) | 16.3% [10.4, 24.7] (n = 190) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 270 | 206 | 51.9% [42.5, 61.2] (n = 206) | 51.1% [43.0, 59.2] (n = 270) | 69.9% [60.4, 77.9] (n = 206) | 18.0% [11.8, 26.3] (n = 206) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 614 | 503 | 51.3% [45.3, 57.2] (n = 503) | 45.4% [40.2, 50.7] (n = 614) | 50.3% [44.3, 56.3] (n = 503) | 11.5% [8.2, 15.9] (n = 503) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 286 | 236 | 50.8% [42.0, 59.6] (n = 236) | 55.2% [47.2, 63.0] (n = 286) | 33.5% [25.7, 42.3] (n = 236) | 5.9% [2.9, 11.7] (n = 236) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 662 | 565 | 50.8% [45.1, 56.5] (n = 565) | 47.9% [42.8, 53.0] (n = 662) | 94.0% [90.6, 96.2] (n = 565) | 14.0% [10.5, 18.3] (n = 565) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 274 | 227 | 50.7% [41.7, 59.6] (n = 227) | 49.6% [41.6, 57.7] (n = 274) | 75.3% [66.6, 82.4] (n = 227) | 16.7% [11.1, 24.4] (n = 227) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 214 | 162 | 50.6% [39.9, 61.2] (n = 162) | 50.5% [41.3, 59.6] (n = 214) | 100.0% [97.7, 100.0] (n = 162) | 12.7% [7.1, 21.4] (n = 158) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 254 | 212 | 50.5% [41.1, 59.8] (n = 212) | 58.7% [50.2, 66.6] (n = 254) | 50.9% [41.8, 60.1] (n = 212) | 10.4% [5.9, 17.7] (n = 212) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 234 | 187 | 50.3% [40.1, 60.4] (n = 187) | 50.9% [42.2, 59.5] (n = 234) | 44.9% [35.3, 55.0] (n = 187) | 5.3% [2.3, 11.9] (n = 187) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 304 | 253 | 49.8% [41.3, 58.4] (n = 253) | 51.6% [44.0, 59.2] (n = 304) | 21.7% [15.4, 29.7] (n = 253) | 4.0% [1.7, 8.9] (n = 253) |  |
| demon_night_terror | Demon | MODERATE | 19 | 652 | 559 | 49.0% [43.2, 54.8] (n = 559) | 46.5% [41.5, 51.6] (n = 652) | 38.5% [33.0, 44.2] (n = 559) | 13.1% [9.7, 17.4] (n = 559) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 280 | 225 | 48.9% [40.0, 57.9] (n = 225) | 56.4% [48.3, 64.2] (n = 280) | 36.4% [28.1, 45.7] (n = 225) | 9.8% [5.6, 16.5] (n = 225) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 268 | 222 | 48.6% [39.6, 57.7] (n = 222) | 55.6% [47.3, 63.6] (n = 268) | 23.0% [16.2, 31.6] (n = 222) | 2.3% [0.7, 6.6] (n = 222) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 282 | 235 | 48.5% [39.8, 57.3] (n = 235) | 47.9% [40.0, 55.9] (n = 282) | 94.9% [89.3, 97.6] (n = 235) | 36.2% [28.2, 45.0] (n = 235) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 298 | 254 | 48.4% [39.9, 57.0] (n = 254) | 50.7% [42.9, 58.4] (n = 298) | 70.5% [62.1, 77.7] (n = 254) | 27.6% [20.6, 35.9] (n = 254) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 638 | 516 | 48.3% [42.3, 54.3] (n = 516) | 44.4% [39.2, 49.6] (n = 638) | 31.4% [26.2, 37.1] (n = 516) | 9.9% [6.9, 14.0] (n = 516) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 298 | 239 | 48.1% [39.6, 56.7] (n = 239) | 51.3% [43.6, 59.1] (n = 298) | 99.2% [95.4, 99.9] (n = 239) | 9.2% [5.4, 15.3] (n = 239) |  |
| undead_revenant | Undead | MODERATE | 19 | 270 | 236 | 47.0% [38.4, 55.9] (n = 236) | 56.3% [48.1, 64.2] (n = 270) | 8.5% [4.7, 14.9] (n = 236) | 2.5% [0.9, 7.2] (n = 236) |  |
| undead_ghoul | Undead | MODERATE | 19 | 656 | 557 | 46.7% [41.0, 52.4] (n = 557) | 43.4% [38.4, 48.6] (n = 656) | 98.9% [96.9, 99.6] (n = 557) | 16.2% [12.4, 20.7] (n = 557) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 266 | 224 | 46.4% [37.4, 55.7] (n = 224) | 62.0% [53.9, 69.6] (n = 266) | 100.0% [98.3, 100.0] (n = 224) | 25.0% [17.9, 33.7] (n = 224) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 292 | 231 | 45.9% [37.0, 55.1] (n = 231) | 54.8% [47.0, 62.3] (n = 292) | 98.3% [93.9, 99.5] (n = 231) | 8.3% [4.6, 14.4] (n = 229) |  |
| beast_silverback | Beast | MODERATE | 20 | 258 | 223 | 45.7% [37.0, 54.8] (n = 223) | 39.9% [32.1, 48.3] (n = 258) | 31.4% [23.6, 40.3] (n = 223) | 9.0% [5.1, 15.4] (n = 223) |  |
| undead_grave_warden | Undead | STRONG | 18 | 258 | 212 | 45.3% [36.4, 54.5] (n = 212) | 49.2% [40.8, 57.7] (n = 258) | 92.5% [85.8, 96.1] (n = 212) | 19.8% [13.5, 28.0] (n = 212) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 298 | 243 | 45.3% [36.9, 53.9] (n = 243) | 56.0% [48.2, 63.6] (n = 298) | 32.5% [24.8, 41.3] (n = 243) | 4.5% [2.1, 9.7] (n = 243) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 290 | 239 | 45.2% [36.7, 54.0] (n = 239) | 61.4% [53.4, 68.8] (n = 290) | 48.1% [39.3, 57.0] (n = 239) | 5.0% [2.3, 10.5] (n = 239) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 282 | 218 | 45.0% [36.0, 54.2] (n = 218) | 39.4% [31.9, 47.3] (n = 282) | 36.7% [28.4, 45.9] (n = 218) | 7.8% [4.1, 14.3] (n = 218) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 294 | 256 | 44.9% [36.7, 53.5] (n = 256) | 54.8% [46.9, 62.4] (n = 294) | 92.2% [86.2, 95.7] (n = 256) | 32.0% [24.5, 40.6] (n = 244) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 290 | 228 | 44.7% [36.1, 53.7] (n = 228) | 49.7% [41.9, 57.4] (n = 290) | 61.4% [52.2, 69.9] (n = 228) | 18.4% [12.4, 26.5] (n = 228) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 288 | 226 | 44.7% [36.1, 53.6] (n = 226) | 49.7% [41.8, 57.5] (n = 288) | 27.4% [20.2, 36.1] (n = 226) | 5.8% [2.8, 11.4] (n = 226) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 290 | 229 | 44.5% [36.0, 53.5] (n = 229) | 49.3% [41.5, 57.2] (n = 290) | 95.6% [90.2, 98.1] (n = 229) | 21.8% [15.4, 30.0] (n = 229) |  |
| mage_storm_caller | Mage | STRONG | 18 | 276 | 223 | 44.4% [35.6, 53.5] (n = 223) | 46.7% [38.9, 54.7] (n = 276) | 96.4% [91.1, 98.6] (n = 223) | 15.2% [9.9, 22.8] (n = 223) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 258 | 208 | 44.2% [35.2, 53.7] (n = 208) | 58.5% [50.1, 66.4] (n = 258) | 44.2% [35.2, 53.7] (n = 208) | 13.0% [7.9, 20.5] (n = 208) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 280 | 239 | 43.5% [34.9, 52.5] (n = 239) | 47.1% [39.4, 55.0] (n = 280) | 97.5% [92.9, 99.1] (n = 239) | 31.4% [23.8, 40.1] (n = 239) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 638 | 509 | 42.6% [37.0, 48.4] (n = 509) | 42.6% [37.7, 47.7] (n = 638) | 96.9% [93.9, 98.4] (n = 509) | 19.1% [14.8, 24.1] (n = 509) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 270 | 236 | 41.9% [33.6, 50.8] (n = 236) | 50.7% [42.6, 58.8] (n = 270) | 98.3% [94.0, 99.5] (n = 236) | 33.9% [26.0, 42.8] (n = 236) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 294 | 248 | 41.9% [33.9, 50.5] (n = 248) | 52.0% [44.3, 59.7] (n = 294) | 8.9% [5.0, 15.1] (n = 248) | 2.0% [0.7, 6.0] (n = 248) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 286 | 234 | 41.9% [33.6, 50.6] (n = 234) | 44.4% [36.9, 52.2] (n = 286) | 96.6% [91.5, 98.7] (n = 234) | 13.2% [8.3, 20.5] (n = 234) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 262 | 213 | 41.8% [32.8, 51.3] (n = 213) | 53.1% [44.7, 61.2] (n = 262) | 14.6% [9.1, 22.4] (n = 213) | 1.9% [0.6, 5.7] (n = 213) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 258 | 224 | 40.6% [32.2, 49.7] (n = 224) | 41.1% [33.2, 49.4] (n = 258) | 94.6% [88.8, 97.5] (n = 224) | 12.9% [8.0, 20.3] (n = 224) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 636 | 501 | 40.3% [34.6, 46.3] (n = 501) | 47.2% [42.1, 52.3] (n = 636) | 97.0% [94.1, 98.5] (n = 501) | 10.6% [7.5, 14.7] (n = 501) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 280 | 231 | 40.3% [31.9, 49.2] (n = 231) | 47.9% [40.0, 55.8] (n = 280) | 93.1% [86.9, 96.5] (n = 231) | 25.5% [18.6, 34.0] (n = 231) |  |
| undead_wraith | Undead | MODERATE | 19 | 582 | 469 | 40.1% [34.3, 46.2] (n = 469) | 47.1% [41.8, 52.4] (n = 582) | 39.2% [33.4, 45.4] (n = 469) | 8.3% [5.5, 12.3] (n = 469) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 294 | 235 | 39.6% [31.3, 48.4] (n = 235) | 51.0% [43.2, 58.8] (n = 294) | 33.2% [25.4, 42.0] (n = 235) | 6.4% [3.3, 12.2] (n = 235) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 576 | 462 | 39.4% [33.4, 45.7] (n = 462) | 46.5% [41.1, 52.1] (n = 576) | 29.4% [24.0, 35.5] (n = 462) | 4.5% [2.6, 7.9] (n = 462) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 612 | 486 | 39.3% [33.5, 45.4] (n = 486) | 42.5% [37.4, 47.7] (n = 612) | 35.4% [29.7, 41.5] (n = 486) | 7.3% [4.7, 11.2] (n = 482) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 296 | 236 | 39.0% [30.8, 47.8] (n = 236) | 43.6% [36.0, 51.4] (n = 296) | 100.0% [98.4, 100.0] (n = 236) | 25.9% [18.8, 34.5] (n = 232) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 324 | 273 | 38.5% [31.0, 46.5] (n = 273) | 46.0% [38.8, 53.3] (n = 324) | 97.8% [93.8, 99.2] (n = 273) | 15.4% [10.5, 21.9] (n = 273) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 256 | 204 | 38.2% [29.2, 48.1] (n = 204) | 48.0% [40.0, 56.2] (n = 256) | 97.1% [91.7, 99.0] (n = 204) | 16.7% [10.5, 25.5] (n = 204) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 248 | 208 | 38.0% [29.4, 47.4] (n = 208) | 39.5% [31.7, 47.9] (n = 248) | 98.1% [93.3, 99.5] (n = 208) | 16.5% [10.7, 24.6] (n = 206) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 272 | 223 | 37.2% [28.8, 46.5] (n = 223) | 43.4% [35.5, 51.6] (n = 272) | 22.0% [15.3, 30.5] (n = 223) | 6.3% [3.1, 12.4] (n = 223) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 596 | 502 | 37.1% [31.5, 43.0] (n = 502) | 40.3% [35.2, 45.6] (n = 596) | 22.9% [18.2, 28.4] (n = 502) | 3.4% [1.8, 6.3] (n = 502) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 660 | 550 | 36.0% [30.7, 41.7] (n = 550) | 41.2% [36.3, 46.3] (n = 660) | 32.2% [26.9, 38.0] (n = 550) | 10.7% [7.6, 14.9] (n = 550) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 240 | 194 | 35.6% [26.8, 45.4] (n = 194) | 37.5% [29.5, 46.3] (n = 240) | 33.0% [24.4, 42.8] (n = 194) | 2.1% [0.6, 7.2] (n = 194) |  |
| mage_chronomancer | Mage | STRONG | 17 | 252 | 224 | 35.3% [27.2, 44.2] (n = 224) | 41.3% [33.2, 49.8] (n = 252) | 96.4% [91.2, 98.6] (n = 224) | 14.3% [9.1, 21.6] (n = 224) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 274 | 223 | 34.1% [26.0, 43.2] (n = 223) | 41.6% [33.9, 49.7] (n = 274) | 99.1% [95.1, 99.8] (n = 223) | 24.2% [17.4, 32.6] (n = 223) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 266 | 207 | 33.3% [25.2, 42.6] (n = 207) | 42.5% [34.6, 50.8] (n = 266) | 98.1% [93.2, 99.5] (n = 207) | 8.2% [4.5, 14.4] (n = 207) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 632 | 526 | 32.1% [26.9, 37.8] (n = 526) | 42.9% [37.9, 48.0] (n = 632) | 25.3% [20.4, 30.9] (n = 526) | 8.0% [5.3, 11.8] (n = 526) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 250 | 200 | 30.0% [22.1, 39.4] (n = 200) | 40.8% [32.8, 49.3] (n = 250) | 27.0% [19.2, 36.5] (n = 200) | 1.5% [0.4, 5.6] (n = 200) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 278 | 236 | 29.2% [22.0, 37.8] (n = 236) | 46.0% [38.4, 53.8] (n = 278) | 98.3% [94.1, 99.5] (n = 236) | 20.8% [14.5, 28.8] (n = 236) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 264 | 231 | 28.1% [20.8, 36.9] (n = 231) | 45.5% [37.5, 53.6] (n = 264) | 97.0% [92.3, 98.8] (n = 231) | 20.3% [14.1, 28.5] (n = 231) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 258 | 212 | 27.8% [20.2, 36.9] (n = 212) | 54.3% [45.9, 62.4] (n = 258) | 97.2% [92.0, 99.0] (n = 212) | 10.4% [6.1, 17.2] (n = 212) | low |
| mage_alchemist | Mage | STRONG | 18 | 256 | 209 | 27.8% [20.2, 36.8] (n = 209) | 45.3% [37.1, 53.7] (n = 256) | 97.1% [91.9, 99.0] (n = 209) | 19.6% [13.3, 28.0] (n = 209) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 240 | 190 | 26.3% [18.7, 35.6] (n = 190) | 47.9% [39.4, 56.6] (n = 240) | 29.5% [21.1, 39.5] (n = 190) | 8.9% [4.8, 16.2] (n = 190) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 266 | 218 | 22.5% [15.7, 31.1] (n = 218) | 40.2% [32.5, 48.4] (n = 266) | 100.0% [98.3, 100.0] (n = 218) | 9.9% [5.6, 17.0] (n = 212) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 282 | 236 | 22.5% [15.9, 30.7] (n = 236) | 45.7% [37.9, 53.8] (n = 282) | 28.4% [21.0, 37.1] (n = 236) | 6.0% [2.9, 11.8] (n = 234) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 984 | 60.4% [56.1, 64.5] (n = 984) | 22.7% [19.3, 26.5] (n = 984) |
| beast-feral-rage | Beast | 274 | 61.3% [52.9, 69.1] (n = 274) | 26.6% [20.0, 34.6] (n = 274) |
| beast-pack-call | Beast | 106 | 65.1% [51.8, 76.4] (n = 106) | 19.8% [11.4, 32.2] (n = 106) |
| beast-savage-bite | Beast | 122 | 70.5% [58.4, 80.3] (n = 122) | 16.4% [9.3, 27.2] (n = 122) |
| demon-blood-pact | Demon | 152 | 63.2% [52.2, 72.9] (n = 152) | 21.7% [14.1, 31.9] (n = 152) |
| demon-damnation | Demon | 149 | 69.1% [57.9, 78.5] (n = 149) | 23.8% [15.7, 34.4] (n = 147) |
| demon-hex-of-ruin | Demon | 246 | 71.1% [62.8, 78.3] (n = 246) | 26.8% [20.0, 35.0] (n = 246) |
| flame-blade | universal | 994 | 63.0% [58.8, 67.0] (n = 994) | 18.5% [15.5, 22.0] (n = 994) |
| iron-fortress | universal | 1019 | 69.0% [65.0, 72.7] (n = 1019) | 28.2% [24.5, 32.1] (n = 1019) |
| knight-aegis | Knight | 123 | 62.6% [50.1, 73.6] (n = 123) | 16.5% [9.2, 27.8] (n = 121) |
| knight-hold-the-line | Knight | 128 | 70.3% [58.1, 80.2] (n = 128) | 14.1% [7.7, 24.4] (n = 128) |
| knight-rally-banner | Knight | 136 | 73.5% [62.2, 82.4] (n = 136) | 24.3% [15.7, 35.5] (n = 136) |
| lightning-dash | universal | 716 | 67.9% [63.0, 72.4] (n = 716) | 19.6% [15.9, 23.8] (n = 716) |
| mage-arcane-surge | Mage | 101 | 66.3% [52.9, 77.6] (n = 101) | 20.8% [12.1, 33.4] (n = 101) |
| mage-counterspell | Mage | 108 | 41.7% [29.6, 54.8] (n = 108) | 9.3% [4.2, 19.2] (n = 108) |
| mage-transmutation | Mage | 109 | 64.2% [51.3, 75.4] (n = 109) | 8.3% [3.5, 18.2] (n = 109) |
| mirror-curse | universal | 723 | 46.9% [41.8, 52.0] (n = 723) | 15.1% [11.8, 19.1] (n = 723) |
| ninja-assassins-mark | Ninja | 121 | 66.9% [54.4, 77.5] (n = 121) | 9.9% [4.6, 20.0] (n = 121) |
| ninja-shadow-feint | Ninja | 152 | 65.1% [54.0, 74.8] (n = 152) | 44.7% [34.1, 55.9] (n = 152) |
| ninja-smoke-screen | Ninja | 118 | 73.7% [61.4, 83.2] (n = 118) | 20.3% [12.0, 32.3] (n = 118) |
| pirate-broadside | Pirate | 150 | 66.0% [55.0, 75.5] (n = 150) | 20.0% [12.6, 30.2] (n = 150) |
| pirate-plunder | Pirate | 105 | 81.0% [68.4, 89.3] (n = 105) | 31.4% [20.6, 44.7] (n = 105) |
| pirate-victory-rum | Pirate | 136 | 67.6% [55.8, 77.6] (n = 136) | 7.4% [3.3, 15.5] (n = 136) |
| samurai-focused-strike | Samurai | 118 | 55.1% [42.6, 67.0] (n = 118) | 11.0% [5.4, 21.2] (n = 118) |
| samurai-perfect-parry | Samurai | 257 | 60.7% [52.2, 68.6] (n = 257) | 25.7% [19.1, 33.6] (n = 257) |
| samurai-unwavering-blade | Samurai | 109 | 65.1% [51.9, 76.4] (n = 109) | 18.3% [10.5, 30.1] (n = 109) |
| spell-shield | universal | 1023 | 49.1% [44.9, 53.3] (n = 1023) | 3.5% [2.3, 5.4] (n = 1015) |
| time-snare | universal | 651 | 67.7% [62.5, 72.5] (n = 651) | 24.4% [20.1, 29.3] (n = 651) |
| undead-deathless | Undead | 144 | 65.3% [54.0, 75.1] (n = 144) | 10.7% [5.5, 19.9] (n = 140) |
| undead-grave-chill | Undead | 134 | 67.9% [56.1, 77.8] (n = 134) | 20.1% [12.4, 31.1] (n = 134) |
| undead-raise-the-fallen | Undead | 258 | 63.2% [54.7, 70.9] (n = 258) | 20.2% [14.2, 27.8] (n = 258) |
| weakening-curse | universal | 651 | 66.7% [61.6, 71.4] (n = 651) | 21.8% [17.7, 26.5] (n = 651) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16136 |
| Duels per set | 3: 1210 (30.3%); 4: 1444 (36.1%); 5: 1346 (33.7%) |
| Seat 1 wins the set | 49.6% [49.1, 50.0] (n = 4000) |
| Seat 1 wins a duel | 49.8% [49.6, 50.0] (n = 16136) |
| Initial marker holder wins the set | 50.6% [50.2, 51.0] (n = 4000) |
| Marker holder wins a duel | 51.0% [50.8, 51.2] (n = 16136) |
| Tie-breaks | FINAL_SPEED: 896 (5.6%); NONE: 14903 (92.4%); PRIORITY_MARKER: 337 (2.1%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 6114 | 5230 | 46.3% [44.6, 48.1] (n = 5230) |
| Demon | 18322 | 5152 | 4049 | 44.2% [42.0, 46.3] (n = 4049) |
| Knight | 12002 | 3778 | 3139 | 59.4% [57.1, 61.6] (n = 3139) |
| Mage | 11846 | 3688 | 2879 | 46.6% [44.2, 49.1] (n = 2879) |
| Ninja | 12770 | 4424 | 3562 | 48.8% [46.5, 51.1] (n = 3562) |
| Pirate | 12482 | 4276 | 3456 | 51.9% [49.6, 54.2] (n = 3456) |
| Samurai | 18448 | 6540 | 4936 | 44.8% [43.0, 46.7] (n = 4936) |
| Undead | 17424 | 6028 | 5021 | 59.2% [57.4, 60.9] (n = 5021) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 360 | 24.7% [19.1, 31.3] (n = 360) |
| 2+1+1+1 | 1944 | 32.6% [30.1, 35.1] (n = 1944) |
| 2+2+1 | 1492 | 40.5% [37.5, 43.7] (n = 1492) |
| 3+1+1 | 688 | 47.5% [42.6, 52.5] (n = 688) |
| 3+2 | 2574 | 64.8% [62.6, 66.9] (n = 2574) |
| 4+1 | 868 | 71.1% [66.9, 74.9] (n = 868) |
| 5 | 74 | 83.8% [68.9, 92.4] (n = 74) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3934 |
| partnership qualifies | 1556 |
| two factions with two fighters, not partners | 2510 |

| Deck archetype | Set win rate |
|---|---|
| duo | 78.3% [75.7, 80.7] (n = 1604) |
| pair-duo | 56.2% [53.3, 59.1] (n = 1638) |
| quad | 39.1% [36.2, 42.2] (n = 1610) |
| random | 32.2% [29.4, 35.2] (n = 1594) |
| ready | 43.7% [40.7, 46.8] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32272 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12148 | 37.6% | 11996 | 0 | 152 | 49.6% [48.6, 50.7] (n = 12148) |
| tier II | 10506 | 32.6% | 10506 | 0 | 0 | 63.8% [62.7, 64.9] (n = 10506) |
| tier III | 271 | 0.8% | 271 | 0 | 0 | 73.8% [64.7, 81.2] (n = 271) |
| partnership | 5813 | 18.0% | 5787 | 0 | 26 | 66.9% [65.2, 68.5] (n = 5813) |
| pair same-faction | 5296 | 16.4% | 5296 | 0 | 0 | 64.6% [63.0, 66.1] (n = 5296) |
| pair cross-faction | 5595 | 17.3% | 5575 | 0 | 20 | 58.6% [57.0, 60.2] (n = 5595) |
| chain 1-faction | 1308 | 4.1% | 1308 | 0 | 0 | 80.3% [77.3, 82.9] (n = 1308) |
| chain 2-faction | 306 | 0.9% | 306 | 0 | 0 | 75.8% [68.7, 81.8] (n = 306) |
| chain 3-faction | 212 | 0.7% | 212 | 0 | 0 | 60.8% [51.6, 69.4] (n = 212) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 10891 / 1826 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 352 (19.3%); pair same-faction: 1308 (71.6%) |
| Most selected synergies | beast-wild-pack-i (2255), undead-horde-i (2037), samurai-dojo-i (1943), samurai-dojo-ii (1675), ninja-pack-ii (1458), beast-wild-pack-ii (1449), demon-legion-i (1433), undead-horde-ii (1401) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7176 (22.2%); 1: 12900 (40.0%); 2: 8033 (24.9%); 3: 4163 (12.9%) |
| Duel win rate with 0 synergies | 30.2% [28.9, 31.5] (n = 7176) |
| Duel win rate with 1 synergies | 45.2% [44.3, 46.2] (n = 12900) |
| Duel win rate with 2 synergies | 66.0% [64.7, 67.2] (n = 8033) |
| Duel win rate with 3 synergies | 68.0% [66.1, 69.9] (n = 4163) |
| Applied effects on a fighter | mean 3.05, sd 1.48 |
| Own sources with an applied effect | mean 2.20, sd 1.11 |
| Own synergies decided the duel (winner flips without them) | 27.7% [27.1, 28.4] (n = 25096) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 6; own ability: 6 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 205 (1.3%); no counter: 6847 (42.4%); one side's counter bonus applied: 9084 (56.3%) |
| The sole counter bonus wins the duel | 78.2% [77.0, 79.4] (n = 9084) |
| Counter cycle | normal: 16136 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.6% [49.2, 50.0] (n = 32272) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 27.5% [26.7, 28.2] (n = 16000) |
| Suppressed committed magic | spell-shield: 2 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1648 | 53.9% [50.7, 57.0] (n = 1648) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 8 | 100.0% [67.6, 100.0] (n = 8) |
| beast-savage-bite | 4 | 50.0% [9.4, 90.6] (n = 4) |
| demon-blood-pact | 4 | 50.0% [9.4, 90.6] (n = 4) |
| demon-damnation | 4 | 100.0% [51.0, 100.0] (n = 4) |
| demon-hex-of-ruin | 4 | 100.0% [51.0, 100.0] (n = 4) |
| flame-blade | 3108 | 54.2% [52.1, 56.3] (n = 3108) |
| iron-fortress | 3186 | 50.9% [48.8, 53.0] (n = 3186) |
| knight-aegis | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-hold-the-line | 6 | 66.7% [20.8, 93.9] (n = 6) |
| knight-rally-banner | 4 | 100.0% [51.0, 100.0] (n = 4) |
| lightning-dash | 1586 | 54.1% [50.9, 57.3] (n = 1586) |
| mage-arcane-surge | 4 | 100.0% [51.0, 100.0] (n = 4) |
| mage-counterspell | 2 | 100.0% [34.2, 100.0] (n = 2) |
| mage-transmutation | 2 | 0.0% [0.0, 65.8] (n = 2) |
| mirror-curse | 1586 | 40.4% [37.2, 43.7] (n = 1586) |
| ninja-assassins-mark | 4 | 100.0% [51.0, 100.0] (n = 4) |
| ninja-shadow-feint | 2 | 100.0% [34.2, 100.0] (n = 2) |
| ninja-smoke-screen | 2 | 100.0% [34.2, 100.0] (n = 2) |
| pirate-broadside | 16 | 62.5% [30.6, 86.3] (n = 16) |
| pirate-plunder | 18 | 72.2% [42.3, 90.2] (n = 18) |
| pirate-victory-rum | 14 | 57.1% [25.0, 84.2] (n = 14) |
| samurai-focused-strike | 8 | 50.0% [15.0, 85.0] (n = 8) |
| samurai-perfect-parry | 4 | 50.0% [9.4, 90.6] (n = 4) |
| samurai-unwavering-blade | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spell-shield | 1584 | 34.8% [31.7, 38.0] (n = 1584) |
| time-snare | 1526 | 48.6% [45.3, 51.9] (n = 1526) |
| undead-deathless | 4 | 100.0% [51.0, 100.0] (n = 4) |
| undead-grave-chill | 12 | 66.7% [30.0, 90.3] (n = 12) |
| undead-raise-the-fallen | 12 | 83.3% [43.6, 97.0] (n = 12) |
| weakening-curse | 1628 | 55.4% [52.2, 58.6] (n = 1628) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3110 (19.3%); chaotic-battlefield: 3297 (20.4%); heavy-fog: 3306 (20.5%); knights-kingdom: 3207 (19.9%); wind-festival: 3216 (19.9%) |
| Chosen by the previous loser | blood-moon: 2344; chaotic-battlefield: 2491; heavy-fog: 2460; knights-kingdom: 2439; wind-festival: 2402 |
| The chooser wins the duel | 46.3% [45.0, 47.5] (n = 12136) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.73, sd 4.65; max 56 |
| Loser's power | mean 31.15, sd 4.29 |
| Margin | mean 4.58, sd 3.59; max 25 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 51.0% [50.7, 51.3] (n = 25512) |
| strength MODERATE | 45.7% [44.5, 46.9] (n = 6379) |
| strength STRONG | 54.6% [47.5, 61.6] (n = 366) |
| strength EXCEPTIONAL | 46.7% [22.0, 73.1] (n = 15) |
| stat total 15 | 0.0% [0.0, 65.8] (n = 2) |
| stat total 16 | 53.8% [26.3, 79.2] (n = 13) |
| stat total 17 | 78.6% [52.5, 92.4] (n = 28) |
| stat total 18 | 52.7% [45.3, 59.9] (n = 338) |
| stat total 19 | 43.1% [41.3, 44.9] (n = 3871) |
| stat total 20 | 49.6% [47.0, 52.2] (n = 2508) |
| stat total 21 | 52.2% [51.6, 52.8] (n = 18670) |
| stat total 22 | 47.8% [46.5, 49.0] (n = 6842) |
| submitted stance ATTACK | 46.5% [45.8, 47.1] (n = 17787) |
| submitted stance DEFENSE | 61.4% [60.2, 62.6] (n = 9289) |
| submitted stance SPEED | 41.7% [40.0, 43.5] (n = 5196) |
| Own ability decisive (all fighters) | 9.8% [9.4, 10.3] (n = 32266) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 4 | 3 | 100.0% [43.9, 100.0] (n = 3) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [43.9, 100.0] (n = 3) | 100.0% [43.9, 100.0] (n = 3) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 10 | 5 | 100.0% [56.6, 100.0] (n = 5) | 90.0% [61.6, 98.1] (n = 10) | 100.0% [56.6, 100.0] (n = 5) | 60.0% [16.0, 92.2] (n = 5) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| mage_chronomancer | Mage | STRONG | 17 | 16 | 8 | 100.0% [67.6, 100.0] (n = 8) | 87.5% [52.9, 97.8] (n = 16) | 100.0% [67.6, 100.0] (n = 8) | 75.0% [30.1, 95.4] (n = 8) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 22 | 6 | 100.0% [61.0, 100.0] (n = 6) | 63.6% [35.4, 84.8] (n = 22) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 36 | 10 | 80.0% [37.5, 96.4] (n = 10) | 55.6% [33.7, 75.4] (n = 36) | 100.0% [72.2, 100.0] (n = 10) | 60.0% [23.1, 88.2] (n = 10) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 334 | 229 | 79.0% [71.0, 85.3] (n = 229) | 65.3% [58.1, 71.8] (n = 334) | 99.1% [95.2, 99.8] (n = 229) | 14.8% [9.6, 22.2] (n = 229) | high |
| samurai_sword_saint | Samurai | STRONG | 18 | 40 | 13 | 76.9% [41.5, 94.0] (n = 13) | 50.0% [29.9, 70.1] (n = 40) | 46.2% [17.5, 77.7] (n = 13) | 0.0% [0.0, 22.8] (n = 13) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 38 | 17 | 76.5% [43.3, 93.3] (n = 17) | 44.7% [25.6, 65.5] (n = 38) | 100.0% [81.6, 100.0] (n = 17) | 76.5% [43.3, 93.3] (n = 17) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 152 | 83 | 73.5% [58.5, 84.5] (n = 83) | 68.4% [57.5, 77.6] (n = 152) | 27.7% [16.5, 42.6] (n = 83) | 12.0% [5.3, 25.3] (n = 83) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 168 | 79 | 72.2% [57.7, 83.1] (n = 79) | 65.5% [55.3, 74.4] (n = 168) | 97.5% [87.0, 99.6] (n = 79) | 29.1% [18.0, 43.4] (n = 79) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 60 | 21 | 71.4% [41.7, 89.7] (n = 21) | 61.7% [44.2, 76.6] (n = 60) | 100.0% [84.5, 100.0] (n = 21) | 38.1% [16.1, 66.5] (n = 21) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 544 | 468 | 70.5% [64.6, 75.8] (n = 468) | 60.8% [55.2, 66.2] (n = 544) | 95.7% [92.3, 97.7] (n = 468) | 16.9% [12.7, 22.0] (n = 468) | high |
| undead_grave_digger | Undead | WEAK | 21 | 1240 | 1133 | 67.5% [63.7, 71.1] (n = 1133) | 52.8% [49.3, 56.3] (n = 1240) | 45.9% [41.9, 50.0] (n = 1133) | 16.9% [14.1, 20.1] (n = 1133) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 594 | 544 | 67.3% [61.5, 72.5] (n = 544) | 61.6% [56.4, 66.6] (n = 594) | 18.9% [14.8, 23.9] (n = 544) | 6.4% [4.0, 10.2] (n = 544) | high |
| beast_cave_bear | Beast | WEAK | 21 | 466 | 456 | 66.9% [60.7, 72.6] (n = 456) | 54.9% [48.9, 60.8] (n = 466) | 100.0% [99.2, 100.0] (n = 456) | 19.3% [14.8, 24.7] (n = 456) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 54 | 24 | 66.7% [39.1, 86.2] (n = 24) | 55.6% [37.3, 72.4] (n = 54) | 100.0% [86.2, 100.0] (n = 24) | 16.7% [4.7, 44.8] (n = 24) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 52 | 12 | 66.7% [30.0, 90.3] (n = 12) | 53.8% [35.5, 71.2] (n = 52) | 83.3% [43.6, 97.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 149 | 66.4% [55.3, 76.0] (n = 149) | 57.7% [47.5, 67.3] (n = 168) | 100.0% [97.5, 100.0] (n = 149) | 7.4% [3.4, 15.2] (n = 149) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 58 | 21 | 61.9% [33.5, 83.9] (n = 21) | 56.9% [39.4, 72.8] (n = 58) | 95.2% [76.7, 99.2] (n = 21) | 47.6% [22.6, 73.9] (n = 21) |  |
| undead_grave_warden | Undead | STRONG | 18 | 42 | 21 | 61.9% [33.5, 83.9] (n = 21) | 54.8% [34.9, 73.2] (n = 42) | 100.0% [84.5, 100.0] (n = 21) | 42.9% [19.3, 70.1] (n = 21) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 550 | 550 | 61.5% [55.7, 66.9] (n = 550) | 48.7% [43.2, 54.3] (n = 550) | 50.2% [44.4, 56.0] (n = 550) | 7.6% [5.1, 11.4] (n = 550) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 644 | 638 | 61.4% [56.1, 66.6] (n = 638) | 54.2% [49.0, 59.3] (n = 644) | 95.3% [92.4, 97.1] (n = 638) | 14.4% [11.1, 18.6] (n = 638) | high |
| knight_iron_charger | Knight | WEAK | 21 | 550 | 517 | 61.3% [55.4, 66.9] (n = 517) | 57.8% [52.2, 63.2] (n = 550) | 8.9% [6.0, 13.0] (n = 517) | 1.2% [0.4, 3.3] (n = 517) | high |
| undead_plague_bearer | Undead | MODERATE | 19 | 174 | 101 | 60.4% [47.2, 72.2] (n = 101) | 48.9% [39.0, 58.8] (n = 174) | 96.0% [86.6, 98.9] (n = 101) | 31.7% [20.4, 45.7] (n = 101) |  |
| undead_wraith | Undead | MODERATE | 19 | 342 | 146 | 59.6% [48.4, 69.8] (n = 146) | 54.1% [46.9, 61.1] (n = 342) | 58.9% [47.7, 69.3] (n = 146) | 17.1% [10.4, 27.0] (n = 146) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 548 | 505 | 59.2% [53.2, 64.9] (n = 505) | 54.7% [49.2, 60.1] (n = 548) | 17.4% [13.2, 22.7] (n = 505) | 4.6% [2.6, 7.8] (n = 505) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 596 | 528 | 59.1% [53.3, 64.7] (n = 528) | 55.2% [49.8, 60.4] (n = 596) | 100.0% [99.3, 100.0] (n = 528) | 14.2% [10.7, 18.6] (n = 528) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 194 | 123 | 58.5% [46.1, 69.9] (n = 123) | 51.0% [41.3, 60.7] (n = 194) | 95.1% [86.6, 98.3] (n = 123) | 48.0% [36.0, 60.1] (n = 123) |  |
| mage_storm_caller | Mage | STRONG | 18 | 66 | 31 | 58.1% [34.6, 78.3] (n = 31) | 37.9% [23.6, 54.6] (n = 66) | 100.0% [89.0, 100.0] (n = 31) | 41.9% [22.1, 64.8] (n = 31) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 1834 | 1832 | 57.9% [54.9, 60.8] (n = 1832) | 49.9% [47.1, 52.7] (n = 1834) | 0.0% [0.0, 0.2] (n = 1832) | 0.0% [0.0, 0.2] (n = 1832) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 786 | 786 | 57.3% [52.4, 61.9] (n = 786) | 48.9% [44.2, 53.5] (n = 786) | 12.7% [9.8, 16.4] (n = 786) | 1.4% [0.6, 3.1] (n = 786) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 506 | 500 | 57.0% [51.0, 62.8] (n = 500) | 50.2% [44.4, 56.0] (n = 506) | 64.0% [57.7, 69.9] (n = 500) | 21.4% [16.8, 26.9] (n = 500) |  |
| mage_star_sage | Mage | MODERATE | 20 | 332 | 214 | 56.5% [47.3, 65.4] (n = 214) | 51.8% [44.4, 59.1] (n = 332) | 57.5% [48.2, 66.2] (n = 214) | 24.8% [17.8, 33.3] (n = 214) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 552 | 372 | 55.4% [48.4, 62.1] (n = 372) | 59.1% [53.5, 64.4] (n = 552) | 58.3% [51.0, 65.3] (n = 372) | 8.6% [5.5, 13.3] (n = 372) |  |
| undead_bone_archer | Undead | WEAK | 21 | 514 | 433 | 55.2% [48.7, 61.5] (n = 433) | 54.3% [48.4, 60.0] (n = 514) | 60.0% [53.4, 66.4] (n = 433) | 21.0% [16.2, 26.8] (n = 433) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 558 | 513 | 55.0% [49.0, 60.8] (n = 513) | 55.0% [49.5, 60.4] (n = 558) | 52.8% [46.7, 58.9] (n = 513) | 15.8% [11.9, 20.7] (n = 513) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 91 | 54.9% [40.8, 68.3] (n = 91) | 53.2% [42.4, 63.6] (n = 158) | 48.4% [34.6, 62.3] (n = 91) | 14.3% [7.0, 26.9] (n = 91) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 144 | 133 | 54.9% [43.0, 66.2] (n = 133) | 47.2% [36.3, 58.4] (n = 144) | 36.1% [25.6, 48.1] (n = 133) | 6.0% [2.4, 14.5] (n = 133) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 564 | 558 | 53.9% [48.2, 59.6] (n = 558) | 54.4% [48.9, 59.9] (n = 564) | 55.9% [49.8, 61.8] (n = 558) | 11.5% [8.2, 15.8] (n = 558) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 162 | 82 | 53.7% [39.4, 67.3] (n = 82) | 55.6% [45.0, 65.6] (n = 162) | 0.0% [0.0, 4.5] (n = 82) | 0.0% [0.0, 4.5] (n = 82) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 58 | 28 | 53.6% [30.0, 75.6] (n = 28) | 50.0% [33.2, 66.8] (n = 58) | 100.0% [87.9, 100.0] (n = 28) | 28.6% [11.8, 54.5] (n = 28) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 598 | 503 | 53.5% [47.4, 59.4] (n = 503) | 56.5% [51.1, 61.7] (n = 598) | 33.0% [27.5, 39.1] (n = 503) | 7.6% [5.0, 11.3] (n = 503) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 314 | 176 | 53.4% [43.2, 63.4] (n = 176) | 45.2% [37.7, 53.0] (n = 314) | 97.7% [92.1, 99.4] (n = 176) | 29.0% [20.7, 38.9] (n = 176) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 508 | 462 | 53.0% [46.7, 59.3] (n = 462) | 50.0% [44.2, 55.8] (n = 508) | 40.9% [34.9, 47.2] (n = 462) | 7.1% [4.5, 11.1] (n = 462) |  |
| demon_soul_taker | Demon | STRONG | 18 | 66 | 17 | 52.9% [25.8, 78.4] (n = 17) | 43.9% [28.7, 60.4] (n = 66) | 100.0% [81.6, 100.0] (n = 17) | 17.6% [4.8, 47.5] (n = 17) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 190 | 90 | 52.2% [38.5, 65.6] (n = 90) | 47.9% [38.4, 57.6] (n = 190) | 13.3% [6.3, 26.2] (n = 90) | 5.6% [1.8, 15.6] (n = 90) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 178 | 110 | 51.8% [39.0, 64.4] (n = 110) | 50.0% [39.9, 60.1] (n = 178) | 96.4% [87.7, 99.0] (n = 110) | 12.7% [6.3, 24.0] (n = 110) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 798 | 444 | 51.8% [45.5, 58.0] (n = 444) | 48.5% [44.0, 53.0] (n = 798) | 39.4% [33.2, 45.9] (n = 444) | 15.8% [11.7, 20.8] (n = 444) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 1252 | 1252 | 51.8% [48.0, 55.5] (n = 1252) | 51.9% [48.4, 55.4] (n = 1252) | 100.0% [99.7, 100.0] (n = 1252) | 21.2% [18.3, 24.5] (n = 1252) |  |
| undead_ghoul | Undead | MODERATE | 19 | 372 | 232 | 51.7% [43.2, 60.2] (n = 232) | 47.0% [40.3, 53.9] (n = 372) | 100.0% [98.4, 100.0] (n = 232) | 29.7% [22.4, 38.2] (n = 232) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 612 | 565 | 51.3% [45.6, 57.0] (n = 565) | 53.3% [48.0, 58.5] (n = 612) | 17.3% [13.3, 22.3] (n = 565) | 3.0% [1.6, 5.7] (n = 565) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 558 | 557 | 51.0% [45.3, 56.7] (n = 557) | 56.8% [51.2, 62.3] (n = 558) | 39.0% [33.4, 44.8] (n = 557) | 7.2% [4.7, 10.8] (n = 557) |  |
| beast_den_mother | Beast | MODERATE | 20 | 312 | 204 | 51.0% [41.6, 60.3] (n = 204) | 47.1% [39.7, 54.6] (n = 312) | 52.5% [42.8, 62.0] (n = 204) | 5.9% [2.8, 12.0] (n = 202) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 12 | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [18.8, 81.2] (n = 12) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 4 | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| beast_wild_boar | Beast | WEAK | 21 | 514 | 512 | 49.2% [43.4, 55.1] (n = 512) | 45.1% [39.4, 51.0] (n = 514) | 21.7% [17.0, 27.2] (n = 512) | 12.9% [9.3, 17.6] (n = 512) |  |
| undead_restless_shade | Undead | WEAK | 21 | 510 | 460 | 48.9% [42.5, 55.4] (n = 460) | 53.7% [47.8, 59.6] (n = 510) | 84.3% [79.1, 88.5] (n = 460) | 15.4% [11.4, 20.6] (n = 460) |  |
| undead_revenant | Undead | MODERATE | 19 | 158 | 73 | 47.9% [32.8, 63.5] (n = 73) | 49.4% [38.9, 59.9] (n = 158) | 26.0% [14.7, 41.9] (n = 73) | 17.8% [8.8, 32.8] (n = 73) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 574 | 520 | 47.9% [42.1, 53.8] (n = 520) | 49.5% [44.0, 54.9] (n = 574) | 45.4% [39.5, 51.4] (n = 520) | 11.2% [8.0, 15.4] (n = 520) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 580 | 545 | 47.0% [41.3, 52.7] (n = 545) | 59.3% [53.9, 64.5] (n = 580) | 42.6% [36.9, 48.5] (n = 545) | 12.3% [8.9, 16.7] (n = 545) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 180 | 105 | 45.7% [33.2, 58.8] (n = 105) | 46.1% [36.7, 55.8] (n = 180) | 53.3% [40.2, 66.0] (n = 105) | 13.3% [6.8, 24.5] (n = 105) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 174 | 57 | 45.6% [29.2, 63.1] (n = 57) | 45.4% [35.4, 55.8] (n = 174) | 59.6% [41.8, 75.3] (n = 57) | 15.8% [6.8, 32.6] (n = 57) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 506 | 399 | 45.6% [38.9, 52.5] (n = 399) | 51.8% [45.9, 57.6] (n = 506) | 43.4% [36.6, 50.3] (n = 399) | 9.8% [6.5, 14.5] (n = 399) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 77 | 45.5% [31.2, 60.4] (n = 77) | 45.9% [36.0, 56.1] (n = 170) | 18.2% [9.1, 33.0] (n = 77) | 7.8% [2.7, 20.5] (n = 77) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 586 | 524 | 45.2% [39.4, 51.2] (n = 524) | 52.6% [47.2, 57.8] (n = 586) | 15.1% [11.3, 19.9] (n = 524) | 1.9% [0.8, 4.4] (n = 524) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 144 | 56 | 44.6% [28.5, 62.0] (n = 56) | 50.0% [39.0, 61.0] (n = 144) | 0.0% [0.0, 6.4] (n = 56) | 0.0% [0.0, 6.4] (n = 56) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 320 | 205 | 44.4% [35.3, 53.9] (n = 205) | 48.8% [41.4, 56.2] (n = 320) | 45.9% [36.6, 55.4] (n = 205) | 9.8% [5.5, 16.8] (n = 205) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1238 | 1109 | 43.9% [40.1, 47.8] (n = 1109) | 47.5% [44.0, 51.0] (n = 1238) | 49.6% [45.6, 53.6] (n = 1109) | 13.3% [10.8, 16.1] (n = 1109) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 168 | 73 | 43.8% [29.4, 59.4] (n = 73) | 45.2% [35.4, 55.5] (n = 168) | 72.6% [56.8, 84.2] (n = 73) | 11.0% [4.6, 23.7] (n = 73) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1726 | 1726 | 43.8% [41.0, 46.7] (n = 1726) | 43.2% [40.4, 46.0] (n = 1726) | 0.0% [0.0, 0.2] (n = 1726) | 0.0% [0.0, 0.2] (n = 1726) |  |
| beast_silverback | Beast | MODERATE | 20 | 322 | 227 | 43.2% [34.5, 52.2] (n = 227) | 47.2% [39.8, 54.7] (n = 322) | 38.8% [30.4, 47.8] (n = 227) | 7.9% [4.2, 14.4] (n = 227) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 298 | 209 | 43.1% [34.0, 52.6] (n = 209) | 47.3% [39.6, 55.2] (n = 298) | 37.3% [28.7, 46.9] (n = 209) | 4.8% [2.1, 10.7] (n = 209) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1140 | 838 | 43.0% [38.6, 47.4] (n = 838) | 48.1% [44.5, 51.7] (n = 1140) | 48.1% [43.6, 52.7] (n = 838) | 8.9% [6.7, 11.9] (n = 838) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 362 | 217 | 42.9% [34.4, 51.8] (n = 217) | 46.1% [39.2, 53.2] (n = 362) | 100.0% [98.3, 100.0] (n = 217) | 27.2% [19.9, 35.9] (n = 217) |  |
| undead_banshee | Undead | STRONG | 18 | 56 | 21 | 42.9% [19.6, 69.7] (n = 21) | 57.1% [39.7, 73.0] (n = 56) | 90.5% [61.1, 98.3] (n = 21) | 38.1% [16.3, 66.1] (n = 21) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 170 | 89 | 42.7% [29.4, 57.1] (n = 89) | 44.7% [35.1, 54.8] (n = 170) | 97.8% [88.3, 99.6] (n = 89) | 6.7% [2.3, 18.0] (n = 89) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 842 | 840 | 42.5% [38.0, 47.1] (n = 840) | 54.6% [50.2, 59.0] (n = 842) | 12.9% [10.0, 16.4] (n = 840) | 2.1% [1.2, 3.9] (n = 840) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 376 | 164 | 42.1% [32.3, 52.5] (n = 164) | 38.0% [31.6, 44.9] (n = 376) | 100.0% [97.7, 100.0] (n = 164) | 15.6% [9.5, 24.5] (n = 160) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 332 | 124 | 41.9% [30.7, 54.1] (n = 124) | 40.1% [33.2, 47.3] (n = 332) | 13.7% [7.3, 24.3] (n = 124) | 3.2% [0.9, 11.0] (n = 124) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 306 | 197 | 41.6% [32.4, 51.5] (n = 197) | 49.7% [42.1, 57.3] (n = 306) | 9.1% [4.9, 16.5] (n = 197) | 4.1% [1.6, 10.0] (n = 197) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 162 | 87 | 41.4% [28.7, 55.4] (n = 87) | 41.4% [31.9, 51.5] (n = 162) | 51.7% [37.5, 65.6] (n = 87) | 18.4% [9.8, 31.7] (n = 87) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 768 | 764 | 40.2% [35.6, 44.9] (n = 764) | 51.3% [46.6, 56.0] (n = 768) | 14.7% [11.5, 18.5] (n = 764) | 1.6% [0.7, 3.4] (n = 764) | low |
| mage_battle_mage | Mage | WEAK | 21 | 574 | 516 | 40.1% [34.4, 46.1] (n = 516) | 45.8% [40.5, 51.2] (n = 574) | 16.7% [12.6, 21.6] (n = 516) | 3.9% [2.1, 7.0] (n = 516) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 594 | 531 | 39.9% [34.3, 45.9] (n = 531) | 51.5% [46.3, 56.7] (n = 594) | 17.7% [13.6, 22.7] (n = 531) | 3.4% [1.8, 6.3] (n = 531) |  |
| demon_night_terror | Demon | MODERATE | 19 | 384 | 168 | 39.3% [30.0, 49.5] (n = 168) | 41.7% [35.3, 48.3] (n = 384) | 36.3% [26.9, 46.9] (n = 168) | 16.7% [10.6, 25.3] (n = 168) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1230 | 1144 | 39.2% [35.6, 43.1] (n = 1144) | 42.8% [39.3, 46.3] (n = 1230) | 94.1% [91.8, 95.7] (n = 1144) | 14.9% [12.4, 17.9] (n = 1144) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 332 | 154 | 38.3% [28.3, 49.4] (n = 154) | 41.3% [34.2, 48.7] (n = 332) | 0.0% [0.0, 2.4] (n = 154) | 0.0% [0.0, 2.4] (n = 154) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 344 | 249 | 38.2% [30.2, 46.8] (n = 249) | 48.3% [41.1, 55.5] (n = 344) | 22.9% [16.4, 31.0] (n = 249) | 1.6% [0.4, 5.7] (n = 249) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 894 | 894 | 37.8% [33.7, 42.1] (n = 894) | 50.1% [45.8, 54.5] (n = 894) | 1.1% [0.5, 2.6] (n = 894) | 0.1% [0.0, 0.6] (n = 894) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 74 | 41 | 36.6% [19.6, 57.7] (n = 41) | 52.7% [37.7, 67.2] (n = 74) | 43.9% [25.6, 64.0] (n = 41) | 14.6% [5.1, 35.3] (n = 41) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 166 | 102 | 34.3% [22.9, 47.9] (n = 102) | 42.2% [32.2, 52.8] (n = 166) | 15.7% [8.2, 28.0] (n = 102) | 2.0% [0.3, 10.3] (n = 102) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 60 | 31 | 32.3% [14.7, 56.8] (n = 31) | 35.0% [20.8, 52.5] (n = 60) | 45.2% [24.0, 68.2] (n = 31) | 19.4% [6.8, 44.0] (n = 31) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 212 | 95 | 31.6% [20.5, 45.2] (n = 95) | 48.6% [39.4, 57.9] (n = 212) | 100.0% [96.1, 100.0] (n = 95) | 15.8% [8.6, 27.2] (n = 95) |  |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 518 | 30.5% [25.2, 36.4] (n = 518) | 43.8% [38.4, 49.4] (n = 548) | 42.5% [36.5, 48.6] (n = 518) | 8.1% [5.4, 12.0] (n = 518) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 178 | 86 | 29.1% [18.1, 43.2] (n = 86) | 38.2% [29.1, 48.2] (n = 178) | 100.0% [95.7, 100.0] (n = 86) | 14.0% [6.8, 26.5] (n = 86) |  |
| mage_alchemist | Mage | STRONG | 18 | 52 | 21 | 28.6% [10.3, 58.3] (n = 21) | 46.2% [28.8, 64.5] (n = 52) | 100.0% [84.5, 100.0] (n = 21) | 19.0% [5.4, 49.2] (n = 21) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 300 | 142 | 26.1% [17.3, 37.3] (n = 142) | 38.3% [31.1, 46.1] (n = 300) | 15.5% [8.9, 25.7] (n = 142) | 4.2% [1.4, 11.7] (n = 142) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 172 | 88 | 25.0% [14.6, 39.4] (n = 88) | 47.7% [37.7, 57.9] (n = 172) | 42.0% [28.7, 56.6] (n = 88) | 6.8% [2.3, 18.2] (n = 88) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 374 | 158 | 24.7% [16.9, 34.6] (n = 158) | 42.2% [35.6, 49.1] (n = 374) | 93.0% [85.4, 96.8] (n = 158) | 15.2% [9.1, 24.2] (n = 158) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 130 | 49 | 24.5% [11.8, 43.9] (n = 49) | 36.9% [26.9, 48.3] (n = 130) | 57.1% [38.6, 73.9] (n = 49) | 12.2% [4.3, 30.4] (n = 49) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 186 | 89 | 21.3% [12.1, 34.8] (n = 89) | 48.9% [39.5, 58.4] (n = 186) | 73.0% [58.4, 83.9] (n = 89) | 3.4% [0.9, 12.1] (n = 89) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 352 | 192 | 20.3% [13.6, 29.2] (n = 192) | 35.8% [29.3, 42.9] (n = 352) | 16.7% [10.5, 25.4] (n = 192) | 2.1% [0.6, 7.3] (n = 192) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 14 | 5 | 20.0% [3.2, 65.6] (n = 5) | 50.0% [21.7, 78.3] (n = 14) | 100.0% [56.6, 100.0] (n = 5) | 40.0% [7.8, 84.0] (n = 5) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 214 | 96 | 19.8% [11.3, 32.4] (n = 96) | 43.0% [34.3, 52.2] (n = 214) | 95.8% [86.0, 98.8] (n = 96) | 5.2% [1.7, 14.7] (n = 96) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 150 | 65 | 12.3% [4.9, 27.7] (n = 65) | 32.7% [23.5, 43.3] (n = 150) | 0.0% [0.0, 5.6] (n = 65) | 0.0% [0.0, 5.6] (n = 65) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 46 | 9 | 0.0% [0.0, 29.9] (n = 9) | 32.6% [17.5, 52.5] (n = 46) | 22.2% [4.1, 65.7] (n = 9) | 0.0% [0.0, 29.9] (n = 9) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 4 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 49.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 14 | 2 | 0.0% [0.0, 65.8] (n = 2) | 42.9% [15.8, 75.0] (n = 14) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1648 | 53.9% [50.7, 57.0] (n = 1648) | 30.5% [27.6, 33.6] (n = 1648) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| beast-pack-call | Beast | 8 | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |
| beast-savage-bite | Beast | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| demon-blood-pact | Demon | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| demon-damnation | Demon | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| demon-hex-of-ruin | Demon | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| flame-blade | universal | 3108 | 54.2% [52.1, 56.3] (n = 3108) | 37.0% [34.9, 39.2] (n = 3108) |
| iron-fortress | universal | 3186 | 50.9% [48.8, 53.0] (n = 3186) | 30.0% [28.0, 32.2] (n = 3186) |
| knight-aegis | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| knight-hold-the-line | Knight | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| knight-rally-banner | Knight | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| lightning-dash | universal | 1586 | 54.1% [50.9, 57.3] (n = 1586) | 28.0% [25.2, 31.0] (n = 1586) |
| mage-arcane-surge | Mage | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| mage-counterspell | Mage | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| mage-transmutation | Mage | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| mirror-curse | universal | 1586 | 40.4% [37.2, 43.7] (n = 1586) | 20.9% [18.3, 23.9] (n = 1586) |
| ninja-assassins-mark | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| ninja-shadow-feint | Ninja | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| ninja-smoke-screen | Ninja | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [49.9, 50.1] (n = 2) |
| pirate-broadside | Pirate | 16 | 62.5% [30.6, 86.3] (n = 16) | 0.0% [0.0, 19.4] (n = 16) |
| pirate-plunder | Pirate | 18 | 72.2% [42.3, 90.2] (n = 18) | 22.2% [6.3, 54.7] (n = 18) |
| pirate-victory-rum | Pirate | 14 | 57.1% [25.0, 84.2] (n = 14) | 42.9% [15.8, 75.0] (n = 14) |
| samurai-focused-strike | Samurai | 8 | 50.0% [15.0, 85.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |
| samurai-perfect-parry | Samurai | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| samurai-unwavering-blade | Samurai | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spell-shield | universal | 1584 | 34.8% [31.7, 38.0] (n = 1584) | 10.2% [8.3, 12.4] (n = 1584) |
| time-snare | universal | 1526 | 48.6% [45.3, 51.9] (n = 1526) | 22.7% [19.9, 25.7] (n = 1526) |
| undead-deathless | Undead | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| undead-grave-chill | Undead | 12 | 66.7% [30.0, 90.3] (n = 12) | 16.7% [3.0, 56.4] (n = 12) |
| undead-raise-the-fallen | Undead | 12 | 83.3% [43.6, 97.0] (n = 12) | 0.0% [0.0, 24.2] (n = 12) |
| weakening-curse | universal | 1628 | 55.4% [52.2, 58.6] (n = 1628) | 28.6% [25.7, 31.7] (n = 1628) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 15956 |
| Duels per set | 3: 1268 (31.7%); 4: 1508 (37.7%); 5: 1224 (30.6%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.2] (n = 15956) |
| Initial marker holder wins the set | 50.3% [49.9, 50.6] (n = 4000) |
| Marker holder wins a duel | 50.9% [50.7, 51.0] (n = 15956) |
| Tie-breaks | FINAL_SPEED: 838 (5.3%); NONE: 14863 (93.1%); PRIORITY_MARKER: 255 (1.6%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 5918 | 4667 | 52.1% [50.1, 54.0] (n = 4667) |
| Demon | 18322 | 5092 | 4083 | 47.9% [45.8, 50.0] (n = 4083) |
| Knight | 12002 | 3856 | 2960 | 64.8% [62.3, 67.1] (n = 2960) |
| Mage | 11846 | 3814 | 3006 | 46.7% [44.2, 49.2] (n = 3006) |
| Ninja | 12770 | 4270 | 3465 | 45.3% [43.1, 47.6] (n = 3465) |
| Pirate | 12482 | 4256 | 3439 | 50.9% [48.6, 53.2] (n = 3439) |
| Samurai | 18448 | 6646 | 5305 | 42.7% [40.8, 44.6] (n = 5305) |
| Undead | 17424 | 6148 | 4987 | 53.4% [51.6, 55.1] (n = 4987) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 18 | 11.1% [2.0, 43.5] (n = 18) |
| 2+1+1+1 | 278 | 14.7% [9.9, 21.4] (n = 278) |
| 2+2+1 | 954 | 28.8% [25.2, 32.7] (n = 954) |
| 3+1+1 | 814 | 31.0% [26.9, 35.3] (n = 814) |
| 3+2 | 2212 | 49.1% [46.6, 51.6] (n = 2212) |
| 4+1 | 1848 | 46.7% [43.9, 49.5] (n = 1848) |
| 5 | 1876 | 78.9% [76.6, 81.1] (n = 1876) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4834 |
| partnership qualifies | 1354 |
| two factions with two fighters, not partners | 1812 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.8% [68.9, 74.4] (n = 1604) |
| pair-duo | 65.3% [62.4, 68.0] (n = 1638) |
| quad | 40.0% [37.0, 43.1] (n = 1610) |
| random | 32.2% [29.4, 35.2] (n = 1594) |
| ready | 40.0% [37.0, 43.1] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 31912 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6266 | 19.6% | 6200 | 0 | 66 | 38.7% [37.1, 40.3] (n = 6266) |
| tier II | 15923 | 49.9% | 15923 | 0 | 0 | 49.8% [49.0, 50.5] (n = 15923) |
| tier III | 7421 | 23.3% | 7421 | 0 | 0 | 65.8% [64.4, 67.2] (n = 7421) |
| partnership | 5367 | 16.8% | 5337 | 0 | 30 | 53.2% [51.3, 55.0] (n = 5367) |
| pair same-faction | 8893 | 27.9% | 8893 | 0 | 0 | 49.8% [49.2, 50.3] (n = 8893) |
| pair cross-faction | 2281 | 7.1% | 2268 | 0 | 13 | 42.1% [39.5, 44.8] (n = 2281) |
| chain 1-faction | 9844 | 30.8% | 9844 | 0 | 0 | 58.7% [58.0, 59.4] (n = 9844) |
| chain 2-faction | 106 | 0.3% | 106 | 0 | 0 | 53.8% [40.7, 66.4] (n = 106) |
| chain 3-faction | 37 | 0.1% | 37 | 0 | 0 | 40.5% [22.0, 62.2] (n = 37) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11174 / 9987 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 116 (1.2%); pair same-faction: 9844 (98.6%) |
| Most selected synergies | samurai-dojo-ii (3002), undead-horde-ii (2637), beast-wild-pack-ii (2542), demon-legion-ii (1964), thousand-cuts (1641), ninja-pack-ii (1635), pirate-crew-ii (1599), army-of-the-dead (1557) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1396 (4.4%); 1: 8907 (27.9%); 2: 17596 (55.1%); 3: 4013 (12.6%) |
| Duel win rate with 0 synergies | 28.6% [25.8, 31.6] (n = 1396) |
| Duel win rate with 1 synergies | 43.7% [42.9, 44.5] (n = 8907) |
| Duel win rate with 2 synergies | 54.3% [53.8, 54.9] (n = 17596) |
| Duel win rate with 3 synergies | 52.4% [50.3, 54.5] (n = 4013) |
| Applied effects on a fighter | mean 3.85, sd 1.76 |
| Own sources with an applied effect | mean 2.62, sd 1.09 |
| Own synergies decided the duel (winner flips without them) | 35.7% [35.2, 36.2] (n = 30516) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 30; magic card: 12; own ability: 30; own magic: 12 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 265 (1.7%); no counter: 6924 (43.4%); one side's counter bonus applied: 8767 (54.9%) |
| The sole counter bonus wins the duel | 79.8% [78.6, 80.9] (n = 8767) |
| Counter cycle | normal: 15956 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 35.7% [35.4, 36.1] (n = 31912) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11398) |
| Own magic decided the duel | 21.9% [21.0, 22.8] (n = 11386) |
| Suppressed committed magic | armor-shatter: 38; beast-pack-call: 2; beast-savage-bite: 4; demon-blood-pact: 4; demon-damnation: 8; demon-hex-of-ruin: 4; flame-blade: 90; iron-fortress: 30; knight-aegis: 6; knight-hold-the-line: 2; knight-rally-banner: 6; lightning-dash: 27; mage-transmutation: 4; mirror-curse: 31; ninja-assassins-mark: 6; ninja-smoke-screen: 4; pirate-broadside: 4; pirate-plunder: 4; pirate-victory-rum: 2; samurai-focused-strike: 2; samurai-perfect-parry: 4; samurai-unwavering-blade: 4; spell-shield: 31; time-snare: 19; undead-deathless: 8; undead-grave-chill: 3; weakening-curse: 22 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 896 | 44.8% [40.6, 49.0] (n = 896) |
| beast-feral-rage | 93 | 80.6% [67.5, 89.3] (n = 93) |
| beast-pack-call | 84 | 90.5% [78.3, 96.2] (n = 84) |
| beast-savage-bite | 110 | 73.6% [61.1, 83.2] (n = 110) |
| demon-blood-pact | 100 | 59.0% [45.3, 71.5] (n = 100) |
| demon-damnation | 93 | 58.1% [44.0, 70.9] (n = 93) |
| demon-hex-of-ruin | 128 | 75.8% [63.5, 84.9] (n = 128) |
| flame-blade | 2342 | 46.7% [44.2, 49.2] (n = 2342) |
| iron-fortress | 1496 | 42.2% [39.2, 45.4] (n = 1496) |
| knight-aegis | 94 | 68.1% [53.8, 79.6] (n = 94) |
| knight-hold-the-line | 91 | 87.9% [75.7, 94.4] (n = 91) |
| knight-rally-banner | 93 | 91.4% [79.9, 96.6] (n = 93) |
| lightning-dash | 828 | 46.9% [42.3, 51.4] (n = 828) |
| mage-arcane-surge | 111 | 82.0% [69.9, 89.9] (n = 111) |
| mage-counterspell | 126 | 84.1% [73.5, 91.0] (n = 126) |
| mage-transmutation | 100 | 59.0% [46.0, 70.9] (n = 100) |
| mirror-curse | 838 | 39.9% [35.5, 44.4] (n = 838) |
| ninja-assassins-mark | 104 | 59.6% [45.7, 72.1] (n = 104) |
| ninja-shadow-feint | 108 | 55.6% [42.2, 68.2] (n = 108) |
| ninja-smoke-screen | 96 | 62.5% [48.4, 74.8] (n = 96) |
| pirate-broadside | 126 | 61.9% [49.4, 73.0] (n = 126) |
| pirate-plunder | 101 | 81.2% [68.6, 89.5] (n = 101) |
| pirate-victory-rum | 108 | 71.3% [58.3, 81.5] (n = 108) |
| samurai-focused-strike | 112 | 56.3% [43.4, 68.4] (n = 112) |
| samurai-perfect-parry | 124 | 72.6% [60.6, 82.0] (n = 124) |
| samurai-unwavering-blade | 109 | 73.4% [60.7, 83.1] (n = 109) |
| spell-shield | 842 | 34.8% [30.6, 39.2] (n = 842) |
| time-snare | 783 | 46.4% [41.6, 51.2] (n = 783) |
| undead-deathless | 112 | 61.6% [49.0, 72.8] (n = 112) |
| undead-grave-chill | 123 | 72.4% [60.1, 81.9] (n = 123) |
| undead-raise-the-fallen | 113 | 60.2% [47.8, 71.4] (n = 113) |
| weakening-curse | 814 | 47.8% [43.2, 52.4] (n = 814) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3010 (18.9%); chaotic-battlefield: 3274 (20.5%); heavy-fog: 3202 (20.1%); knights-kingdom: 3214 (20.1%); wind-festival: 3256 (20.4%) |
| Chosen by the previous loser | blood-moon: 2244; chaotic-battlefield: 2468; heavy-fog: 2356; knights-kingdom: 2446; wind-festival: 2442 |
| The chooser wins the duel | 45.8% [44.6, 47.1] (n = 11956) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.55, sd 5.82; max 68 |
| Loser's power | mean 31.61, sd 5.02 |
| Margin | mean 4.93, sd 4.13; max 28 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 34 / 38 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 51.0% [50.4, 51.6] (n = 17770) |
| strength MODERATE | 46.7% [45.7, 47.7] (n = 10747) |
| strength STRONG | 55.4% [52.8, 57.9] (n = 2429) |
| strength EXCEPTIONAL | 55.0% [50.7, 59.1] (n = 966) |
| stat total 15 | 57.3% [51.5, 63.0] (n = 527) |
| stat total 16 | 52.2% [45.8, 58.5] (n = 439) |
| stat total 17 | 45.6% [39.0, 52.4] (n = 410) |
| stat total 18 | 57.4% [54.5, 60.2] (n = 2019) |
| stat total 19 | 46.3% [45.0, 47.5] (n = 7822) |
| stat total 20 | 47.9% [45.5, 50.3] (n = 2925) |
| stat total 21 | 52.6% [51.8, 53.5] (n = 13680) |
| stat total 22 | 45.5% [43.7, 47.3] (n = 4090) |
| submitted stance ATTACK | 48.2% [47.5, 48.8] (n = 18569) |
| submitted stance DEFENSE | 61.8% [60.5, 63.0] (n = 7921) |
| submitted stance SPEED | 39.0% [37.4, 40.6] (n = 5422) |
| Own ability decisive (all fighters) | 13.6% [13.1, 14.1] (n = 31882) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 128 | 97 | 94.8% [85.4, 98.3] (n = 97) | 66.4% [54.3, 76.7] (n = 128) | 100.0% [96.2, 100.0] (n = 97) | 68.0% [54.1, 79.4] (n = 97) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 98 | 60 | 86.7% [70.3, 94.7] (n = 60) | 77.6% [64.1, 87.0] (n = 98) | 96.7% [83.3, 99.4] (n = 60) | 45.0% [29.0, 62.1] (n = 60) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 318 | 237 | 85.2% [77.8, 90.5] (n = 237) | 76.1% [69.0, 82.0] (n = 318) | 97.5% [92.8, 99.1] (n = 237) | 16.2% [10.7, 23.8] (n = 235) | high |
| knight_bastion_warden | Knight | STRONG | 18 | 146 | 87 | 80.5% [66.7, 89.4] (n = 87) | 78.1% [67.6, 85.9] (n = 146) | 97.7% [88.1, 99.6] (n = 87) | 13.8% [6.5, 27.0] (n = 87) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 440 | 363 | 75.2% [68.5, 80.9] (n = 363) | 59.8% [53.5, 65.8] (n = 440) | 95.9% [92.0, 97.9] (n = 363) | 19.0% [14.2, 25.0] (n = 363) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 160 | 102 | 74.5% [61.1, 84.5] (n = 102) | 57.5% [46.7, 67.6] (n = 160) | 94.1% [84.1, 98.0] (n = 102) | 51.0% [37.7, 64.1] (n = 102) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 80 | 38 | 73.7% [51.2, 88.2] (n = 38) | 50.0% [35.2, 64.8] (n = 80) | 94.7% [75.4, 99.1] (n = 38) | 73.7% [51.2, 88.2] (n = 38) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 204 | 174 | 73.6% [63.4, 81.7] (n = 174) | 65.7% [56.1, 74.2] (n = 204) | 77.0% [67.1, 84.6] (n = 174) | 17.2% [10.7, 26.5] (n = 174) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 210 | 180 | 72.8% [63.1, 80.7] (n = 180) | 68.6% [59.9, 76.1] (n = 210) | 100.0% [97.9, 100.0] (n = 180) | 15.6% [9.5, 24.4] (n = 180) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 492 | 386 | 70.7% [64.1, 76.6] (n = 386) | 45.5% [39.7, 51.4] (n = 492) | 90.9% [86.1, 94.2] (n = 386) | 32.1% [26.2, 38.7] (n = 386) | high |
| undead_lich | Undead | EXCEPTIONAL | 15 | 90 | 68 | 70.6% [53.8, 83.2] (n = 68) | 61.1% [46.7, 73.8] (n = 90) | 100.0% [94.7, 100.0] (n = 68) | 51.5% [35.6, 67.0] (n = 68) |  |
| mage_storm_caller | Mage | STRONG | 18 | 146 | 105 | 70.5% [57.2, 81.0] (n = 105) | 50.0% [39.2, 60.8] (n = 146) | 98.1% [90.0, 99.7] (n = 105) | 36.2% [24.9, 49.2] (n = 105) | high |
| beast_cave_bear | Beast | WEAK | 21 | 360 | 303 | 69.3% [61.4, 76.2] (n = 303) | 61.9% [54.9, 68.5] (n = 360) | 98.7% [95.3, 99.6] (n = 303) | 14.5% [9.8, 20.9] (n = 303) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 498 | 454 | 67.8% [61.6, 73.5] (n = 454) | 60.0% [54.1, 65.7] (n = 498) | 97.1% [94.1, 98.6] (n = 454) | 22.7% [17.9, 28.4] (n = 454) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 466 | 403 | 67.5% [61.0, 73.4] (n = 403) | 60.3% [54.3, 66.0] (n = 466) | 15.4% [11.0, 21.0] (n = 403) | 6.5% [3.8, 10.7] (n = 403) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 216 | 146 | 66.4% [55.1, 76.1] (n = 146) | 69.0% [60.0, 76.8] (n = 216) | 43.8% [33.0, 55.2] (n = 146) | 8.2% [3.8, 16.8] (n = 146) | high |
| undead_grave_digger | Undead | WEAK | 21 | 956 | 778 | 66.3% [61.7, 70.6] (n = 778) | 49.5% [45.4, 53.6] (n = 956) | 32.6% [28.2, 37.4] (n = 778) | 10.8% [8.2, 14.1] (n = 778) | high |
| knight_iron_charger | Knight | WEAK | 21 | 448 | 368 | 66.3% [59.4, 72.6] (n = 368) | 65.8% [59.6, 71.6] (n = 448) | 6.0% [3.4, 10.4] (n = 368) | 0.0% [0.0, 1.0] (n = 368) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 220 | 169 | 66.3% [55.9, 75.3] (n = 169) | 51.4% [42.3, 60.3] (n = 220) | 94.1% [86.9, 97.4] (n = 169) | 25.4% [17.6, 35.3] (n = 169) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 430 | 366 | 65.8% [58.9, 72.2] (n = 366) | 54.0% [47.6, 60.2] (n = 430) | 58.2% [50.9, 65.1] (n = 366) | 25.7% [20.0, 32.3] (n = 366) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 440 | 384 | 65.6% [58.9, 71.8] (n = 384) | 66.4% [60.2, 72.0] (n = 440) | 13.8% [9.7, 19.3] (n = 384) | 3.1% [1.5, 6.5] (n = 384) | high |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 80 | 51 | 64.7% [45.4, 80.1] (n = 51) | 58.8% [43.6, 72.4] (n = 80) | 100.0% [93.0, 100.0] (n = 51) | 54.9% [36.3, 72.2] (n = 51) |  |
| undead_grave_warden | Undead | STRONG | 18 | 134 | 109 | 63.3% [50.2, 74.7] (n = 109) | 57.5% [45.6, 68.5] (n = 134) | 100.0% [96.6, 100.0] (n = 109) | 21.1% [12.5, 33.4] (n = 109) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 96 | 54 | 63.0% [44.2, 78.5] (n = 54) | 70.8% [56.8, 81.8] (n = 96) | 100.0% [93.4, 100.0] (n = 54) | 25.9% [13.2, 44.7] (n = 54) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 416 | 375 | 62.9% [55.9, 69.4] (n = 375) | 52.6% [46.2, 59.0] (n = 416) | 41.3% [34.4, 48.6] (n = 375) | 8.6% [5.4, 13.5] (n = 371) | high |
| mage_alchemist | Mage | STRONG | 18 | 120 | 78 | 61.5% [45.7, 75.3] (n = 78) | 60.0% [47.6, 71.3] (n = 120) | 97.4% [86.8, 99.5] (n = 78) | 28.2% [16.5, 43.9] (n = 78) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 304 | 200 | 61.5% [51.7, 70.4] (n = 200) | 40.8% [33.4, 48.6] (n = 304) | 99.0% [94.5, 99.8] (n = 200) | 34.5% [26.0, 44.1] (n = 200) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 380 | 327 | 61.5% [53.9, 68.5] (n = 327) | 52.4% [45.5, 59.1] (n = 380) | 75.5% [68.4, 81.5] (n = 327) | 18.7% [13.4, 25.4] (n = 327) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 126 | 85 | 61.2% [46.4, 74.2] (n = 85) | 69.0% [56.9, 79.0] (n = 126) | 100.0% [95.7, 100.0] (n = 85) | 50.6% [36.5, 64.6] (n = 85) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 326 | 208 | 61.1% [51.6, 69.7] (n = 208) | 49.1% [41.9, 56.3] (n = 326) | 89.9% [82.7, 94.3] (n = 208) | 30.8% [23.0, 39.8] (n = 208) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 100 | 61 | 60.7% [44.3, 74.9] (n = 61) | 67.0% [54.2, 77.7] (n = 100) | 93.4% [78.9, 98.2] (n = 61) | 42.6% [27.8, 58.8] (n = 61) |  |
| demon_soul_taker | Demon | STRONG | 18 | 166 | 114 | 60.5% [48.1, 71.7] (n = 114) | 54.8% [44.6, 64.7] (n = 166) | 95.6% [87.6, 98.5] (n = 114) | 22.8% [14.2, 34.6] (n = 114) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 204 | 149 | 60.4% [49.3, 70.5] (n = 149) | 50.5% [41.3, 59.7] (n = 204) | 71.1% [60.2, 80.1] (n = 149) | 30.2% [21.3, 40.9] (n = 149) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 234 | 180 | 60.0% [49.8, 69.4] (n = 180) | 49.1% [40.4, 57.9] (n = 234) | 93.3% [86.2, 96.9] (n = 180) | 40.7% [31.0, 51.1] (n = 172) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 314 | 255 | 59.2% [50.6, 67.3] (n = 255) | 53.5% [45.8, 61.0] (n = 314) | 76.1% [68.0, 82.6] (n = 255) | 20.8% [14.7, 28.5] (n = 255) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 468 | 406 | 58.4% [51.7, 64.7] (n = 406) | 56.2% [50.0, 62.2] (n = 468) | 99.0% [96.5, 99.7] (n = 406) | 14.0% [10.1, 19.2] (n = 406) |  |
| mage_chronomancer | Mage | STRONG | 17 | 104 | 68 | 57.4% [41.1, 72.2] (n = 68) | 48.1% [35.1, 61.3] (n = 104) | 97.1% [85.1, 99.5] (n = 68) | 19.1% [9.5, 34.7] (n = 68) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 186 | 119 | 57.1% [44.8, 68.7] (n = 119) | 57.0% [47.1, 66.4] (n = 186) | 61.3% [48.5, 72.8] (n = 119) | 7.6% [3.3, 16.6] (n = 119) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 96 | 51 | 56.9% [38.7, 73.3] (n = 51) | 62.5% [48.7, 74.5] (n = 96) | 100.0% [93.0, 100.0] (n = 51) | 37.3% [21.7, 55.9] (n = 51) |  |
| beast_silverback | Beast | MODERATE | 20 | 322 | 257 | 56.8% [48.3, 64.9] (n = 257) | 55.9% [48.4, 63.2] (n = 322) | 26.5% [19.8, 34.4] (n = 257) | 8.6% [4.9, 14.5] (n = 257) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 430 | 341 | 56.6% [49.2, 63.7] (n = 341) | 48.8% [42.4, 55.3] (n = 430) | 65.4% [58.0, 72.1] (n = 341) | 14.1% [9.8, 19.9] (n = 341) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 86 | 54 | 55.6% [37.3, 72.4] (n = 54) | 59.3% [45.0, 72.2] (n = 86) | 92.6% [76.6, 97.9] (n = 54) | 48.1% [30.7, 66.0] (n = 54) |  |
| beast_wild_boar | Beast | WEAK | 21 | 418 | 356 | 55.3% [48.2, 62.3] (n = 356) | 50.2% [43.7, 56.8] (n = 418) | 19.7% [14.5, 26.1] (n = 356) | 9.8% [6.3, 15.1] (n = 356) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 888 | 750 | 54.9% [50.0, 59.8] (n = 750) | 47.3% [43.0, 51.6] (n = 888) | 98.4% [96.6, 99.3] (n = 750) | 23.1% [19.2, 27.4] (n = 750) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 164 | 137 | 54.7% [43.2, 65.8] (n = 137) | 50.6% [40.2, 61.0] (n = 164) | 43.8% [32.9, 55.3] (n = 137) | 13.9% [7.7, 23.7] (n = 137) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 196 | 54.6% [44.8, 64.0] (n = 196) | 50.9% [42.2, 59.5] (n = 228) | 95.9% [90.0, 98.4] (n = 196) | 28.1% [20.2, 37.5] (n = 196) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 442 | 385 | 54.5% [47.6, 61.3] (n = 385) | 59.0% [52.7, 65.1] (n = 442) | 43.6% [36.7, 50.8] (n = 385) | 16.9% [12.3, 22.7] (n = 385) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 140 | 103 | 54.4% [41.1, 67.1] (n = 103) | 45.0% [34.0, 56.5] (n = 140) | 100.0% [96.4, 100.0] (n = 103) | 28.2% [17.8, 41.4] (n = 103) |  |
| undead_bone_archer | Undead | WEAK | 21 | 402 | 341 | 54.3% [46.8, 61.5] (n = 341) | 57.2% [50.6, 63.6] (n = 402) | 61.3% [53.8, 68.3] (n = 341) | 19.4% [14.2, 25.8] (n = 341) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 1302 | 1089 | 54.1% [50.1, 58.0] (n = 1089) | 47.8% [44.4, 51.3] (n = 1302) | 0.0% [0.0, 0.4] (n = 1089) | 0.0% [0.0, 0.4] (n = 1089) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 124 | 96 | 52.1% [38.6, 65.3] (n = 96) | 45.2% [33.6, 57.3] (n = 124) | 89.6% [77.8, 95.5] (n = 96) | 35.4% [23.6, 49.3] (n = 96) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 139 | 51.8% [40.3, 63.1] (n = 139) | 46.0% [37.0, 55.2] (n = 200) | 99.3% [96.0, 99.9] (n = 139) | 27.3% [18.2, 38.8] (n = 139) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 94 | 56 | 51.8% [34.4, 68.8] (n = 56) | 56.4% [42.7, 69.2] (n = 94) | 96.4% [82.3, 99.4] (n = 56) | 32.1% [18.3, 50.1] (n = 56) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 284 | 228 | 51.8% [42.8, 60.6] (n = 228) | 47.5% [39.7, 55.5] (n = 284) | 96.1% [90.9, 98.3] (n = 228) | 27.2% [20.0, 35.9] (n = 228) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 234 | 168 | 51.2% [40.7, 61.6] (n = 168) | 48.3% [39.5, 57.2] (n = 234) | 79.8% [70.0, 87.0] (n = 168) | 13.7% [8.0, 22.5] (n = 168) |  |
| beast_den_mother | Beast | MODERATE | 20 | 290 | 232 | 50.4% [41.8, 59.1] (n = 232) | 55.2% [47.3, 62.8] (n = 290) | 78.4% [69.9, 85.1] (n = 232) | 9.1% [5.2, 15.4] (n = 232) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 446 | 394 | 50.3% [43.5, 57.0] (n = 394) | 47.8% [41.6, 54.0] (n = 446) | 52.8% [45.6, 59.8] (n = 394) | 13.7% [9.6, 19.2] (n = 394) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 86 | 42 | 50.0% [30.7, 69.3] (n = 42) | 67.4% [52.5, 79.5] (n = 86) | 100.0% [91.6, 100.0] (n = 42) | 34.2% [17.6, 55.9] (n = 38) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 962 | 759 | 49.8% [45.0, 54.6] (n = 759) | 47.8% [43.7, 51.9] (n = 962) | 41.9% [37.2, 46.7] (n = 759) | 14.0% [11.0, 17.6] (n = 759) |  |
| mage_star_sage | Mage | MODERATE | 20 | 282 | 223 | 49.3% [40.4, 58.3] (n = 223) | 45.7% [37.9, 53.8] (n = 282) | 45.3% [36.5, 54.4] (n = 223) | 14.8% [9.5, 22.3] (n = 223) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 480 | 408 | 49.3% [42.6, 56.0] (n = 408) | 45.6% [39.7, 51.7] (n = 480) | 19.1% [14.3, 25.0] (n = 408) | 4.9% [2.7, 8.8] (n = 408) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 488 | 423 | 49.2% [42.7, 55.7] (n = 423) | 56.6% [50.5, 62.4] (n = 488) | 21.5% [16.5, 27.6] (n = 423) | 7.3% [4.6, 11.5] (n = 423) |  |
| undead_ghoul | Undead | MODERATE | 19 | 576 | 498 | 49.0% [42.9, 55.1] (n = 498) | 51.2% [45.7, 56.7] (n = 576) | 98.4% [95.9, 99.4] (n = 498) | 27.1% [22.1, 32.7] (n = 498) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 206 | 141 | 48.9% [37.8, 60.2] (n = 141) | 55.3% [45.9, 64.4] (n = 206) | 57.4% [46.0, 68.1] (n = 141) | 7.1% [3.1, 15.6] (n = 141) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 200 | 154 | 48.1% [37.4, 58.9] (n = 154) | 55.5% [46.1, 64.5] (n = 200) | 69.5% [58.5, 78.6] (n = 154) | 17.5% [10.8, 27.2] (n = 154) |  |
| demon_night_terror | Demon | MODERATE | 19 | 494 | 379 | 47.8% [40.8, 54.8] (n = 379) | 46.8% [40.9, 52.7] (n = 494) | 35.4% [28.9, 42.4] (n = 379) | 17.2% [12.6, 22.9] (n = 379) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 226 | 155 | 47.7% [37.1, 58.6] (n = 155) | 56.6% [47.6, 65.3] (n = 226) | 29.7% [20.8, 40.4] (n = 155) | 12.9% [7.3, 21.8] (n = 155) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 562 | 495 | 47.7% [41.6, 53.8] (n = 495) | 42.5% [37.0, 48.2] (n = 562) | 18.6% [14.2, 23.9] (n = 495) | 0.0% [0.0, 0.8] (n = 495) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 590 | 523 | 47.6% [41.8, 53.4] (n = 523) | 51.5% [46.1, 56.9] (n = 590) | 8.4% [5.6, 12.4] (n = 523) | 2.5% [1.2, 5.1] (n = 523) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 230 | 185 | 47.6% [37.8, 57.5] (n = 185) | 45.7% [36.9, 54.6] (n = 230) | 43.8% [34.1, 54.0] (n = 185) | 15.1% [9.3, 23.7] (n = 185) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 534 | 392 | 47.2% [40.4, 54.1] (n = 392) | 38.6% [33.1, 44.3] (n = 534) | 13.0% [9.0, 18.4] (n = 392) | 3.6% [1.7, 7.2] (n = 392) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 398 | 336 | 47.0% [39.7, 54.5] (n = 336) | 51.5% [44.8, 58.2] (n = 398) | 40.8% [33.5, 48.4] (n = 336) | 11.6% [7.5, 17.5] (n = 336) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 284 | 196 | 46.9% [37.4, 56.7] (n = 196) | 58.1% [50.0, 65.8] (n = 284) | 80.1% [71.2, 86.8] (n = 196) | 17.9% [11.6, 26.5] (n = 196) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 448 | 368 | 46.7% [39.9, 53.7] (n = 368) | 48.2% [42.0, 54.4] (n = 448) | 27.7% [21.7, 34.6] (n = 368) | 5.2% [2.9, 9.2] (n = 368) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 162 | 101 | 46.5% [33.6, 60.0] (n = 101) | 47.5% [37.1, 58.2] (n = 162) | 86.1% [74.1, 93.1] (n = 101) | 24.8% [15.0, 38.0] (n = 101) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 316 | 269 | 46.1% [37.9, 54.5] (n = 269) | 40.5% [33.3, 48.1] (n = 316) | 69.1% [60.9, 76.3] (n = 269) | 18.2% [12.6, 25.5] (n = 269) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1008 | 875 | 46.1% [41.6, 50.6] (n = 875) | 38.9% [35.0, 42.9] (n = 1008) | 93.8% [91.2, 95.7] (n = 875) | 16.7% [13.6, 20.3] (n = 875) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 134 | 92 | 45.7% [32.2, 59.7] (n = 92) | 53.7% [42.1, 65.0] (n = 134) | 97.8% [88.7, 99.6] (n = 92) | 15.2% [7.6, 28.2] (n = 92) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 452 | 389 | 45.5% [38.7, 52.5] (n = 389) | 50.0% [43.8, 56.2] (n = 452) | 11.8% [8.0, 17.1] (n = 389) | 3.9% [1.9, 7.5] (n = 389) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 576 | 431 | 44.8% [38.5, 51.2] (n = 431) | 39.6% [34.3, 45.1] (n = 576) | 99.5% [97.4, 99.9] (n = 431) | 19.9% [15.1, 25.7] (n = 423) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 432 | 365 | 44.7% [37.6, 51.9] (n = 365) | 49.8% [43.5, 56.1] (n = 432) | 99.5% [97.0, 99.9] (n = 365) | 29.9% [23.9, 36.6] (n = 365) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 106 | 56 | 44.6% [28.3, 62.3] (n = 56) | 65.1% [52.0, 76.2] (n = 106) | 100.0% [93.6, 100.0] (n = 56) | 37.5% [22.4, 55.6] (n = 56) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 394 | 340 | 44.4% [37.3, 51.8] (n = 340) | 49.5% [42.8, 56.2] (n = 394) | 47.9% [40.7, 55.3] (n = 340) | 8.2% [5.0, 13.2] (n = 340) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 456 | 419 | 44.4% [37.9, 51.0] (n = 419) | 54.6% [48.3, 60.7] (n = 456) | 37.7% [31.4, 44.5] (n = 419) | 6.7% [4.1, 10.7] (n = 419) |  |
| undead_wraith | Undead | MODERATE | 19 | 512 | 404 | 43.8% [37.2, 50.6] (n = 404) | 44.7% [39.1, 50.5] (n = 512) | 42.1% [35.4, 49.0] (n = 404) | 17.1% [12.6, 22.8] (n = 404) |  |
| undead_banshee | Undead | STRONG | 18 | 378 | 278 | 43.5% [35.7, 51.7] (n = 278) | 51.1% [44.2, 57.9] (n = 378) | 95.0% [90.0, 97.5] (n = 278) | 29.9% [23.0, 37.7] (n = 278) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 106 | 68 | 42.6% [27.8, 58.9] (n = 68) | 44.3% [31.9, 57.5] (n = 106) | 100.0% [94.7, 100.0] (n = 68) | 18.2% [8.8, 33.7] (n = 66) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 610 | 539 | 42.3% [36.7, 48.1] (n = 539) | 45.9% [40.7, 51.2] (n = 610) | 14.8% [11.1, 19.6] (n = 539) | 2.4% [1.2, 5.0] (n = 539) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 140 | 100 | 42.0% [30.4, 54.6] (n = 100) | 39.3% [29.5, 50.0] (n = 140) | 81.0% [68.9, 89.1] (n = 100) | 24.0% [14.6, 36.8] (n = 100) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 214 | 161 | 41.6% [31.5, 52.4] (n = 161) | 46.7% [37.7, 56.0] (n = 214) | 93.8% [86.3, 97.3] (n = 161) | 13.0% [7.4, 22.0] (n = 161) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 540 | 473 | 40.8% [34.9, 47.0] (n = 473) | 45.0% [39.4, 50.7] (n = 540) | 17.1% [12.9, 22.4] (n = 473) | 1.5% [0.6, 3.8] (n = 473) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 230 | 175 | 40.6% [31.1, 50.9] (n = 175) | 49.6% [40.7, 58.4] (n = 230) | 97.7% [92.0, 99.4] (n = 175) | 18.9% [12.2, 28.0] (n = 175) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 234 | 191 | 40.3% [31.1, 50.3] (n = 191) | 38.5% [30.2, 47.4] (n = 234) | 33.0% [24.4, 42.8] (n = 191) | 4.2% [1.6, 10.3] (n = 191) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 90 | 60 | 40.0% [24.6, 57.7] (n = 60) | 48.9% [35.0, 63.0] (n = 90) | 100.0% [94.0, 100.0] (n = 60) | 30.0% [16.7, 47.9] (n = 60) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 302 | 247 | 38.5% [30.5, 47.2] (n = 247) | 54.6% [46.9, 62.1] (n = 302) | 2.4% [0.8, 6.9] (n = 247) | 0.8% [0.1, 4.4] (n = 247) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 102 | 58 | 37.9% [22.7, 56.0] (n = 58) | 37.3% [25.5, 50.7] (n = 102) | 100.0% [93.8, 100.0] (n = 58) | 31.0% [17.7, 48.5] (n = 58) |  |
| undead_revenant | Undead | MODERATE | 19 | 198 | 153 | 37.9% [27.9, 49.0] (n = 153) | 51.5% [42.0, 60.9] (n = 198) | 11.1% [5.9, 20.0] (n = 153) | 4.6% [1.7, 11.5] (n = 153) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 226 | 190 | 37.9% [29.0, 47.7] (n = 190) | 31.9% [24.1, 40.8] (n = 226) | 82.1% [73.3, 88.5] (n = 190) | 14.7% [9.1, 23.0] (n = 190) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 498 | 389 | 37.8% [31.3, 44.8] (n = 389) | 39.4% [33.7, 45.3] (n = 498) | 19.5% [14.6, 25.7] (n = 389) | 3.6% [1.8, 7.2] (n = 389) | low |
| beast_grey_wolf | Beast | WEAK | 22 | 1160 | 971 | 37.7% [33.7, 41.8] (n = 971) | 46.6% [42.9, 50.2] (n = 1160) | 0.0% [0.0, 0.4] (n = 971) | 0.0% [0.0, 0.4] (n = 971) | low |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 952 | 772 | 36.5% [32.0, 41.3] (n = 772) | 40.7% [36.6, 44.8] (n = 952) | 37.0% [32.5, 41.8] (n = 772) | 9.2% [6.8, 12.4] (n = 772) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 228 | 150 | 36.0% [26.3, 47.0] (n = 150) | 48.2% [39.5, 57.1] (n = 228) | 9.3% [4.6, 18.0] (n = 150) | 4.0% [1.4, 11.1] (n = 150) |  |
| mage_battle_mage | Mage | WEAK | 21 | 468 | 388 | 35.8% [29.6, 42.6] (n = 388) | 46.2% [40.2, 52.2] (n = 468) | 15.5% [11.0, 21.2] (n = 388) | 2.1% [0.8, 5.2] (n = 388) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 462 | 351 | 35.6% [29.0, 42.9] (n = 351) | 45.9% [39.9, 52.0] (n = 462) | 99.4% [96.8, 99.9] (n = 351) | 18.2% [13.3, 24.4] (n = 351) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 90 | 62 | 35.5% [21.1, 53.1] (n = 62) | 44.4% [30.9, 58.8] (n = 90) | 90.3% [75.1, 96.7] (n = 62) | 25.8% [13.7, 43.3] (n = 62) |  |
| undead_restless_shade | Undead | WEAK | 21 | 430 | 356 | 35.4% [28.8, 42.6] (n = 356) | 51.2% [44.7, 57.6] (n = 430) | 77.2% [70.6, 82.8] (n = 356) | 10.4% [6.8, 15.5] (n = 356) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 216 | 125 | 35.2% [24.5, 47.6] (n = 125) | 59.7% [50.3, 68.4] (n = 216) | 92.0% [82.6, 96.5] (n = 125) | 9.6% [4.5, 19.4] (n = 125) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 712 | 567 | 34.0% [28.9, 39.6] (n = 567) | 36.5% [31.8, 41.5] (n = 712) | 27.0% [22.2, 32.4] (n = 567) | 12.0% [8.7, 16.2] (n = 567) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 112 | 71 | 33.8% [20.8, 49.9] (n = 71) | 51.8% [39.0, 64.3] (n = 112) | 97.2% [85.6, 99.5] (n = 71) | 12.7% [5.5, 26.8] (n = 71) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 236 | 169 | 32.5% [23.6, 42.9] (n = 169) | 44.5% [36.0, 53.3] (n = 236) | 71.0% [60.8, 79.4] (n = 169) | 8.9% [4.6, 16.3] (n = 169) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 450 | 366 | 32.2% [25.9, 39.3] (n = 366) | 51.6% [45.5, 57.5] (n = 450) | 11.7% [7.9, 17.0] (n = 366) | 2.7% [1.2, 6.2] (n = 366) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 234 | 196 | 31.6% [23.4, 41.1] (n = 196) | 47.9% [39.2, 56.6] (n = 234) | 98.0% [92.9, 99.4] (n = 196) | 8.7% [4.8, 15.2] (n = 196) | low |
| mage_ley_walker | Mage | WEAK | 21 | 452 | 387 | 30.2% [24.2, 37.0] (n = 387) | 49.6% [43.3, 55.8] (n = 452) | 43.2% [36.4, 50.2] (n = 387) | 8.0% [5.0, 12.7] (n = 387) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 246 | 185 | 27.6% [19.5, 37.4] (n = 185) | 43.9% [35.6, 52.6] (n = 246) | 43.8% [34.1, 53.9] (n = 185) | 2.7% [0.9, 7.9] (n = 185) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 158 | 108 | 25.0% [15.5, 37.8] (n = 108) | 38.6% [28.8, 49.4] (n = 158) | 44.4% [32.0, 57.6] (n = 108) | 16.7% [9.0, 28.7] (n = 108) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 290 | 214 | 24.3% [17.2, 33.1] (n = 214) | 39.0% [31.5, 46.9] (n = 290) | 0.0% [0.0, 1.8] (n = 214) | 0.0% [0.0, 1.8] (n = 214) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 202 | 137 | 23.4% [15.0, 34.5] (n = 137) | 51.5% [42.1, 60.7] (n = 202) | 45.3% [33.9, 57.1] (n = 137) | 6.6% [2.8, 14.8] (n = 137) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 120 | 78 | 23.1% [12.6, 38.3] (n = 78) | 40.8% [29.6, 53.1] (n = 120) | 100.0% [95.3, 100.0] (n = 78) | 11.5% [4.9, 24.6] (n = 78) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 234 | 161 | 22.4% [14.8, 32.4] (n = 161) | 41.5% [33.1, 50.3] (n = 234) | 100.0% [97.7, 100.0] (n = 161) | 7.5% [3.6, 15.0] (n = 159) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 192 | 118 | 16.1% [9.2, 26.8] (n = 118) | 51.6% [41.9, 61.1] (n = 192) | 60.2% [47.7, 71.4] (n = 118) | 7.6% [3.2, 16.9] (n = 118) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 896 | 44.8% [40.6, 49.0] (n = 896) | 19.4% [16.1, 23.1] (n = 894) |
| beast-feral-rage | Beast | 93 | 80.6% [67.5, 89.3] (n = 93) | 28.0% [17.6, 41.4] (n = 93) |
| beast-pack-call | Beast | 84 | 90.5% [78.3, 96.2] (n = 84) | 45.2% [31.6, 59.6] (n = 84) |
| beast-savage-bite | Beast | 110 | 73.6% [61.1, 83.2] (n = 110) | 10.9% [5.3, 21.2] (n = 110) |
| demon-blood-pact | Demon | 100 | 59.0% [45.3, 71.5] (n = 100) | 21.0% [12.1, 34.0] (n = 100) |
| demon-damnation | Demon | 93 | 58.1% [44.0, 70.9] (n = 93) | 23.7% [14.0, 37.1] (n = 93) |
| demon-hex-of-ruin | Demon | 128 | 75.8% [63.5, 84.9] (n = 128) | 35.9% [25.4, 48.1] (n = 128) |
| flame-blade | universal | 2342 | 46.7% [44.2, 49.2] (n = 2342) | 23.1% [20.9, 25.4] (n = 2342) |
| iron-fortress | universal | 1496 | 42.2% [39.2, 45.4] (n = 1496) | 20.1% [17.5, 22.9] (n = 1496) |
| knight-aegis | Knight | 94 | 68.1% [53.8, 79.6] (n = 94) | 19.1% [10.4, 32.5] (n = 94) |
| knight-hold-the-line | Knight | 91 | 87.9% [75.7, 94.4] (n = 91) | 24.2% [14.1, 38.3] (n = 91) |
| knight-rally-banner | Knight | 93 | 91.4% [79.9, 96.6] (n = 93) | 15.1% [7.5, 27.8] (n = 93) |
| lightning-dash | universal | 828 | 46.9% [42.3, 51.4] (n = 828) | 20.7% [17.1, 24.7] (n = 828) |
| mage-arcane-surge | Mage | 111 | 82.0% [69.9, 89.9] (n = 111) | 39.6% [28.2, 52.4] (n = 111) |
| mage-counterspell | Mage | 126 | 84.1% [73.5, 91.0] (n = 126) | 50.0% [38.2, 61.8] (n = 126) |
| mage-transmutation | Mage | 100 | 59.0% [46.0, 70.9] (n = 100) | 14.0% [7.4, 25.0] (n = 100) |
| mirror-curse | universal | 838 | 39.9% [35.5, 44.4] (n = 838) | 22.6% [18.9, 26.7] (n = 838) |
| ninja-assassins-mark | Ninja | 104 | 59.6% [45.7, 72.1] (n = 104) | 19.2% [10.8, 32.0] (n = 104) |
| ninja-shadow-feint | Ninja | 108 | 55.6% [42.2, 68.2] (n = 108) | 27.8% [17.8, 40.6] (n = 108) |
| ninja-smoke-screen | Ninja | 96 | 62.5% [48.4, 74.8] (n = 96) | 20.8% [11.7, 34.3] (n = 96) |
| pirate-broadside | Pirate | 126 | 61.9% [49.4, 73.0] (n = 126) | 15.9% [9.1, 26.3] (n = 126) |
| pirate-plunder | Pirate | 101 | 81.2% [68.6, 89.5] (n = 101) | 44.6% [32.2, 57.6] (n = 101) |
| pirate-victory-rum | Pirate | 108 | 71.3% [58.3, 81.5] (n = 108) | 35.2% [23.8, 48.5] (n = 108) |
| samurai-focused-strike | Samurai | 112 | 56.3% [43.4, 68.4] (n = 112) | 12.5% [6.4, 23.0] (n = 112) |
| samurai-perfect-parry | Samurai | 124 | 72.6% [60.6, 82.0] (n = 124) | 25.8% [16.7, 37.7] (n = 124) |
| samurai-unwavering-blade | Samurai | 109 | 73.4% [60.7, 83.1] (n = 109) | 21.1% [12.6, 33.2] (n = 109) |
| spell-shield | universal | 842 | 34.8% [30.6, 39.2] (n = 842) | 10.8% [8.2, 14.1] (n = 832) |
| time-snare | universal | 783 | 46.4% [41.6, 51.2] (n = 783) | 18.4% [14.9, 22.5] (n = 783) |
| undead-deathless | Undead | 112 | 61.6% [49.0, 72.8] (n = 112) | 13.4% [7.1, 23.9] (n = 112) |
| undead-grave-chill | Undead | 123 | 72.4% [60.1, 81.9] (n = 123) | 23.6% [14.9, 35.2] (n = 123) |
| undead-raise-the-fallen | Undead | 113 | 60.2% [47.8, 71.4] (n = 113) | 29.2% [19.2, 41.7] (n = 113) |
| weakening-curse | universal | 814 | 47.8% [43.2, 52.4] (n = 814) | 27.6% [23.6, 32.1] (n = 814) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 30972 |
| Duels per set | 3: 3265 (40.8%); 4: 2498 (31.2%); 5: 2237 (28.0%) |
| Seat 1 wins the set | 49.9% [49.7, 50.1] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.0] (n = 30972) |
| Initial marker holder wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 30972) |
| Tie-breaks | FINAL_SPEED: 1266 (4.1%); NONE: 29422 (95.0%); PRIORITY_MARKER: 284 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 11692 | 9422 | 50.7% [49.4, 51.9] (n = 9422) |
| Demon | 36644 | 11238 | 8524 | 48.6% [47.3, 50.0] (n = 8524) |
| Knight | 24004 | 7836 | 6157 | 51.4% [49.7, 53.1] (n = 6157) |
| Mage | 23692 | 7428 | 5702 | 45.1% [43.4, 46.9] (n = 5702) |
| Ninja | 25540 | 8716 | 6775 | 53.8% [52.1, 55.4] (n = 6775) |
| Pirate | 24964 | 8520 | 6648 | 52.3% [50.7, 53.9] (n = 6648) |
| Samurai | 36896 | 12596 | 9386 | 45.3% [44.0, 46.7] (n = 9386) |
| Undead | 34848 | 11974 | 9330 | 52.9% [51.7, 54.2] (n = 9330) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 720 | 29.0% [24.7, 33.8] (n = 720) |
| 2+1+1+1 | 3798 | 37.0% [35.1, 38.9] (n = 3798) |
| 2+2+1 | 2862 | 45.2% [43.0, 47.5] (n = 2862) |
| 3+1+1 | 1498 | 46.8% [43.4, 50.2] (n = 1498) |
| 3+2 | 5086 | 61.8% [60.3, 63.3] (n = 5086) |
| 4+1 | 1864 | 59.7% [56.7, 62.5] (n = 1864) |
| 5 | 172 | 78.5% [68.9, 85.8] (n = 172) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8052 |
| partnership qualifies | 3100 |
| two factions with two fighters, not partners | 4848 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.2% [69.3, 73.1] (n = 3208) |
| pair-duo | 53.6% [51.8, 55.5] (n = 3276) |
| quad | 44.0% [42.1, 45.9] (n = 3220) |
| random | 37.6% [35.7, 39.6] (n = 3188) |
| ready | 43.2% [41.3, 45.1] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 61944 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 22622 | 36.5% | 22399 | 0 | 223 | 49.2% [48.5, 49.9] (n = 22622) |
| tier II | 20960 | 33.8% | 20960 | 0 | 0 | 59.9% [59.1, 60.7] (n = 20960) |
| tier III | 671 | 1.1% | 671 | 0 | 0 | 66.9% [61.5, 71.9] (n = 671) |
| partnership | 11513 | 18.6% | 11497 | 0 | 16 | 62.5% [61.3, 63.6] (n = 11513) |
| pair same-faction | 10505 | 17.0% | 10503 | 0 | 2 | 58.4% [57.3, 59.6] (n = 10505) |
| pair cross-faction | 10609 | 17.1% | 10569 | 0 | 40 | 56.9% [55.7, 58.0] (n = 10609) |
| chain 1-faction | 2805 | 4.5% | 2805 | 0 | 0 | 73.2% [70.8, 75.4] (n = 2805) |
| chain 2-faction | 553 | 0.9% | 553 | 0 | 0 | 75.4% [70.3, 79.9] (n = 553) |
| chain 3-faction | 333 | 0.5% | 333 | 0 | 0 | 62.5% [55.2, 69.2] (n = 333) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21114 / 3691 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 639 (17.3%); pair same-faction: 2805 (76.0%) |
| Most selected synergies | beast-wild-pack-i (3765), undead-horde-i (3709), samurai-dojo-i (3621), demon-legion-i (3065), samurai-dojo-ii (3053), beast-wild-pack-ii (2787), undead-horde-ii (2782), ninja-pack-ii (2778) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 13628 (22.0%); 1: 24285 (39.2%); 2: 15807 (25.5%); 3: 8224 (13.3%) |
| Duel win rate with 0 synergies | 36.1% [35.1, 37.1] (n = 13628) |
| Duel win rate with 1 synergies | 46.4% [45.8, 47.1] (n = 24285) |
| Duel win rate with 2 synergies | 59.7% [58.8, 60.6] (n = 15807) |
| Duel win rate with 3 synergies | 64.9% [63.6, 66.3] (n = 8224) |
| Applied effects on a fighter | mean 3.12, sd 1.56 |
| Own sources with an applied effect | mean 2.20, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 19.7% [19.2, 20.1] (n = 48316) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 48; magic card: 14; own ability: 48; own magic: 14 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 901 (2.9%); no counter: 10347 (33.4%); one side's counter bonus applied: 19724 (63.7%) |
| The sole counter bonus wins the duel | 69.1% [68.2, 70.0] (n = 19724) |
| Counter cycle | normal: 30972 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.9% [41.6, 42.2] (n = 61944) |
| Side with magic wins | 64.3% [63.7, 64.8] (n = 25941) |
| Own magic decided the duel | 18.5% [17.9, 19.1] (n = 25927) |
| Suppressed committed magic | armor-shatter: 46; beast-feral-rage: 2; demon-hex-of-ruin: 2; flame-blade: 84; iron-fortress: 108; knight-hold-the-line: 2; knight-rally-banner: 2; lightning-dash: 62; mage-transmutation: 4; mirror-curse: 40; ninja-smoke-screen: 2; pirate-broadside: 2; pirate-victory-rum: 2; samurai-unwavering-blade: 4; spell-shield: 54; time-snare: 36; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 52 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2614 | 65.6% [63.1, 68.1] (n = 2614) |
| beast-feral-rage | 269 | 43.9% [35.9, 52.2] (n = 269) |
| beast-pack-call | 117 | 44.4% [32.5, 57.1] (n = 117) |
| beast-savage-bite | 121 | 38.0% [26.9, 50.6] (n = 121) |
| demon-blood-pact | 152 | 57.2% [46.2, 67.6] (n = 152) |
| demon-damnation | 131 | 59.5% [47.6, 70.5] (n = 131) |
| demon-hex-of-ruin | 272 | 57.7% [49.4, 65.7] (n = 272) |
| flame-blade | 4075 | 72.0% [70.1, 73.8] (n = 4075) |
| iron-fortress | 4171 | 70.8% [68.8, 72.6] (n = 4171) |
| knight-aegis | 108 | 59.3% [46.1, 71.3] (n = 108) |
| knight-hold-the-line | 139 | 50.4% [39.1, 61.6] (n = 139) |
| knight-rally-banner | 128 | 51.6% [39.8, 63.2] (n = 128) |
| lightning-dash | 2293 | 71.0% [68.4, 73.4] (n = 2293) |
| mage-arcane-surge | 110 | 53.6% [41.0, 65.8] (n = 110) |
| mage-counterspell | 106 | 43.4% [31.0, 56.7] (n = 106) |
| mage-transmutation | 108 | 35.2% [23.8, 48.5] (n = 108) |
| mirror-curse | 2280 | 53.7% [51.0, 56.4] (n = 2280) |
| ninja-assassins-mark | 102 | 52.9% [39.5, 65.9] (n = 102) |
| ninja-shadow-feint | 119 | 54.6% [42.4, 66.3] (n = 119) |
| ninja-smoke-screen | 119 | 43.7% [32.2, 56.0] (n = 119) |
| pirate-broadside | 152 | 54.6% [43.2, 65.5] (n = 152) |
| pirate-plunder | 126 | 69.0% [56.8, 79.1] (n = 126) |
| pirate-victory-rum | 146 | 52.1% [40.5, 63.4] (n = 146) |
| samurai-focused-strike | 122 | 30.3% [20.3, 42.7] (n = 122) |
| samurai-perfect-parry | 230 | 38.3% [30.0, 47.2] (n = 230) |
| samurai-unwavering-blade | 104 | 44.2% [31.6, 57.7] (n = 104) |
| spell-shield | 2599 | 55.3% [52.7, 57.9] (n = 2599) |
| time-snare | 2157 | 69.4% [66.7, 72.0] (n = 2157) |
| undead-deathless | 122 | 47.5% [35.3, 60.1] (n = 122) |
| undead-grave-chill | 135 | 39.3% [28.8, 50.8] (n = 135) |
| undead-raise-the-fallen | 265 | 48.7% [40.5, 56.9] (n = 265) |
| weakening-curse | 2249 | 70.1% [67.5, 72.6] (n = 2249) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5950 (19.2%); chaotic-battlefield: 6370 (20.6%); heavy-fog: 6238 (20.1%); knights-kingdom: 6166 (19.9%); wind-festival: 6248 (20.2%) |
| Chosen by the previous loser | blood-moon: 4418; chaotic-battlefield: 4758; heavy-fog: 4546; knights-kingdom: 4630; wind-festival: 4620 |
| The chooser wins the duel | 40.8% [39.9, 41.7] (n = 22972) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.81, sd 5.01; max 59 |
| Loser's power | mean 28.54, sd 4.66 |
| Margin | mean 6.27, sd 4.65; max 30 |
| Final power quantiles (10/25/50/75/90%) | 24 / 28 / 32 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 63.2% [62.7, 63.7] (n = 34518) |
| strength MODERATE | 35.9% [35.0, 36.8] (n = 18075) |
| strength STRONG | 30.1% [28.5, 31.7] (n = 5931) |
| strength EXCEPTIONAL | 25.5% [23.5, 27.6] (n = 3420) |
| stat total 15 | 24.3% [21.8, 27.1] (n = 1873) |
| stat total 16 | 27.0% [23.9, 30.2] (n = 1547) |
| stat total 17 | 27.5% [24.3, 31.0] (n = 1323) |
| stat total 18 | 30.9% [29.0, 32.7] (n = 4608) |
| stat total 19 | 33.0% [31.9, 34.0] (n = 13161) |
| stat total 20 | 43.7% [41.9, 45.6] (n = 4914) |
| stat total 21 | 61.0% [60.4, 61.7] (n = 25873) |
| stat total 22 | 69.7% [68.4, 71.0] (n = 8645) |
| submitted stance ATTACK | 54.6% [54.0, 55.3] (n = 27336) |
| submitted stance DEFENSE | 54.5% [53.7, 55.3] (n = 19453) |
| submitted stance SPEED | 35.9% [35.0, 36.9] (n = 15155) |
| Own ability decisive (all fighters) | 9.0% [8.7, 9.3] (n = 61896) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 954 | 898 | 77.2% [73.2, 80.7] (n = 898) | 68.4% [64.4, 72.2] (n = 954) | 94.9% [92.5, 96.5] (n = 898) | 16.1% [13.1, 19.8] (n = 898) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 878 | 824 | 72.8% [68.7, 76.5] (n = 824) | 65.0% [60.7, 69.1] (n = 878) | 30.2% [26.0, 34.8] (n = 824) | 4.9% [3.1, 7.5] (n = 824) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 1038 | 997 | 70.5% [66.5, 74.2] (n = 997) | 65.1% [61.2, 68.9] (n = 1038) | 33.0% [29.1, 37.1] (n = 997) | 4.8% [3.3, 7.0] (n = 997) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 752 | 698 | 70.5% [65.6, 74.9] (n = 698) | 58.1% [53.3, 62.8] (n = 752) | 77.7% [72.9, 81.8] (n = 698) | 8.6% [5.9, 12.3] (n = 698) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 1220 | 1146 | 70.4% [66.5, 74.0] (n = 1146) | 66.1% [62.4, 69.5] (n = 1220) | 4.6% [3.2, 6.6] (n = 1146) | 0.8% [0.3, 1.9] (n = 1146) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 2326 | 2163 | 70.1% [67.4, 72.7] (n = 2163) | 59.4% [56.9, 61.9] (n = 2326) | 3.7% [2.8, 5.0] (n = 2163) | 0.1% [0.0, 0.5] (n = 2163) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 2504 | 2338 | 69.5% [67.0, 72.0] (n = 2338) | 60.6% [58.1, 63.0] (n = 2504) | 3.8% [2.9, 5.1] (n = 2338) | 0.9% [0.5, 1.6] (n = 2338) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 1130 | 1059 | 69.4% [65.5, 73.1] (n = 1059) | 65.3% [61.7, 68.8] (n = 1130) | 29.7% [26.0, 33.7] (n = 1059) | 0.7% [0.3, 1.7] (n = 1059) | high |
| beast_cave_bear | Beast | WEAK | 21 | 684 | 626 | 69.3% [64.1, 74.1] (n = 626) | 61.4% [56.5, 66.1] (n = 684) | 81.9% [77.6, 85.6] (n = 626) | 11.0% [8.0, 15.1] (n = 626) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 806 | 661 | 68.7% [63.8, 73.2] (n = 661) | 66.0% [61.6, 70.2] (n = 806) | 74.9% [70.4, 78.9] (n = 661) | 13.2% [10.0, 17.1] (n = 661) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 1026 | 942 | 68.0% [63.9, 71.9] (n = 942) | 64.4% [60.2, 68.4] (n = 1026) | 31.8% [27.9, 36.0] (n = 942) | 0.1% [0.0, 0.6] (n = 942) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 758 | 641 | 67.2% [61.7, 72.3] (n = 641) | 66.0% [61.3, 70.4] (n = 758) | 42.7% [37.4, 48.2] (n = 641) | 9.0% [6.4, 12.6] (n = 641) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 1868 | 1688 | 66.8% [63.6, 69.7] (n = 1688) | 58.2% [55.4, 61.1] (n = 1868) | 82.1% [79.6, 84.4] (n = 1688) | 9.7% [8.0, 11.8] (n = 1688) | high |
| beast_wild_boar | Beast | WEAK | 21 | 760 | 700 | 65.9% [60.7, 70.7] (n = 700) | 58.7% [54.0, 63.3] (n = 760) | 16.9% [13.2, 21.3] (n = 700) | 2.1% [1.1, 4.2] (n = 700) | high |
| undead_restless_shade | Undead | WEAK | 21 | 778 | 666 | 65.6% [60.7, 70.2] (n = 666) | 56.7% [52.1, 61.1] (n = 778) | 80.5% [76.0, 84.3] (n = 666) | 9.3% [6.7, 12.8] (n = 666) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 864 | 781 | 64.5% [59.8, 69.0] (n = 781) | 61.3% [56.9, 65.6] (n = 864) | 32.1% [27.5, 37.2] (n = 781) | 4.0% [2.5, 6.3] (n = 781) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 784 | 730 | 62.5% [57.6, 67.1] (n = 730) | 58.4% [53.4, 63.2] (n = 784) | 41.0% [35.9, 46.2] (n = 730) | 5.2% [3.3, 8.2] (n = 726) | high |
| mage_arcane_scholar | Mage | WEAK | 21 | 834 | 693 | 62.2% [56.8, 67.3] (n = 693) | 63.7% [59.1, 68.0] (n = 834) | 43.9% [38.8, 49.0] (n = 693) | 5.8% [3.8, 8.7] (n = 693) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 856 | 748 | 61.2% [56.2, 66.0] (n = 748) | 64.3% [60.0, 68.3] (n = 856) | 15.0% [11.7, 19.0] (n = 748) | 4.5% [2.9, 7.1] (n = 748) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 808 | 726 | 61.2% [56.5, 65.7] (n = 726) | 62.5% [58.2, 66.6] (n = 808) | 38.8% [33.9, 44.0] (n = 726) | 5.9% [4.0, 8.8] (n = 726) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 930 | 790 | 61.1% [56.2, 65.9] (n = 790) | 61.8% [57.7, 65.8] (n = 930) | 33.4% [28.9, 38.2] (n = 790) | 9.1% [6.7, 12.2] (n = 790) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 816 | 692 | 61.0% [55.8, 65.9] (n = 692) | 62.5% [57.9, 66.9] (n = 816) | 40.9% [35.9, 46.1] (n = 692) | 7.4% [5.2, 10.4] (n = 692) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 602 | 411 | 60.6% [53.9, 66.9] (n = 411) | 59.6% [54.4, 64.7] (n = 602) | 98.1% [95.1, 99.2] (n = 411) | 17.4% [12.8, 23.3] (n = 407) |  |
| knight_iron_charger | Knight | WEAK | 21 | 810 | 704 | 59.9% [54.8, 64.9] (n = 704) | 65.3% [60.6, 69.7] (n = 810) | 7.7% [5.2, 11.1] (n = 704) | 1.0% [0.4, 2.6] (n = 704) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 832 | 697 | 59.5% [54.4, 64.5] (n = 697) | 57.0% [52.5, 61.3] (n = 832) | 31.4% [26.8, 36.4] (n = 697) | 6.9% [4.7, 10.0] (n = 697) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 904 | 745 | 59.2% [54.3, 63.9] (n = 745) | 62.1% [57.6, 66.3] (n = 904) | 31.4% [27.1, 36.0] (n = 745) | 6.8% [4.7, 9.9] (n = 745) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 870 | 709 | 59.1% [54.0, 64.0] (n = 709) | 61.0% [56.8, 65.1] (n = 870) | 33.7% [29.0, 38.7] (n = 709) | 4.4% [2.7, 6.9] (n = 709) |  |
| undead_bone_archer | Undead | WEAK | 21 | 766 | 631 | 58.6% [53.6, 63.5] (n = 631) | 62.5% [57.9, 67.0] (n = 766) | 55.0% [49.5, 60.4] (n = 631) | 10.1% [7.3, 14.0] (n = 631) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1830 | 1557 | 58.1% [54.7, 61.5] (n = 1557) | 56.3% [53.3, 59.2] (n = 1830) | 72.4% [69.5, 75.1] (n = 1557) | 11.5% [9.5, 13.8] (n = 1557) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 876 | 734 | 57.4% [52.3, 62.3] (n = 734) | 61.9% [57.6, 66.0] (n = 876) | 79.6% [75.7, 83.0] (n = 734) | 7.6% [5.3, 10.9] (n = 734) |  |
| undead_grave_digger | Undead | WEAK | 21 | 1866 | 1527 | 57.0% [53.5, 60.4] (n = 1527) | 56.9% [53.9, 59.8] (n = 1866) | 33.6% [30.4, 37.0] (n = 1527) | 9.2% [7.3, 11.4] (n = 1527) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 842 | 555 | 56.9% [51.1, 62.6] (n = 555) | 65.0% [60.6, 69.1] (n = 842) | 40.4% [34.6, 46.4] (n = 555) | 7.6% [5.1, 11.1] (n = 555) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 826 | 679 | 56.4% [50.9, 61.8] (n = 679) | 66.6% [62.2, 70.7] (n = 826) | 17.4% [13.7, 21.7] (n = 679) | 3.1% [1.8, 5.4] (n = 679) |  |
| mage_battle_mage | Mage | WEAK | 21 | 818 | 699 | 55.8% [50.9, 60.6] (n = 699) | 59.2% [54.6, 63.6] (n = 818) | 31.3% [26.8, 36.3] (n = 699) | 2.9% [1.6, 5.1] (n = 699) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 724 | 526 | 55.3% [49.4, 61.1] (n = 526) | 64.8% [60.0, 69.3] (n = 724) | 38.8% [32.9, 45.0] (n = 526) | 8.7% [5.9, 12.8] (n = 526) |  |
| mage_ley_walker | Mage | WEAK | 21 | 790 | 686 | 54.5% [49.4, 59.6] (n = 686) | 59.5% [54.6, 64.2] (n = 790) | 46.2% [41.0, 51.5] (n = 686) | 11.5% [8.7, 15.1] (n = 686) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1892 | 1595 | 52.6% [49.3, 55.9] (n = 1595) | 54.5% [51.6, 57.4] (n = 1892) | 52.0% [48.7, 55.4] (n = 1595) | 9.5% [7.7, 11.6] (n = 1595) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 414 | 272 | 51.5% [43.5, 59.4] (n = 272) | 51.2% [44.8, 57.6] (n = 414) | 94.1% [88.1, 97.2] (n = 272) | 27.9% [21.5, 35.5] (n = 272) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 566 | 403 | 51.4% [44.3, 58.4] (n = 403) | 56.2% [50.5, 61.7] (n = 566) | 30.5% [24.4, 37.4] (n = 403) | 5.5% [3.2, 9.3] (n = 403) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 326 | 229 | 50.7% [41.4, 59.8] (n = 229) | 41.1% [34.0, 48.6] (n = 326) | 95.6% [90.2, 98.1] (n = 229) | 28.4% [20.6, 37.8] (n = 229) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 274 | 226 | 50.0% [41.0, 59.0] (n = 226) | 29.6% [22.6, 37.6] (n = 274) | 100.0% [98.3, 100.0] (n = 226) | 40.3% [31.8, 49.3] (n = 226) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 478 | 315 | 48.6% [40.7, 56.5] (n = 315) | 47.9% [41.6, 54.3] (n = 478) | 92.7% [87.8, 95.7] (n = 315) | 17.5% [12.3, 24.2] (n = 315) |  |
| mage_star_sage | Mage | MODERATE | 20 | 560 | 397 | 48.4% [41.7, 55.1] (n = 397) | 56.8% [51.2, 62.2] (n = 560) | 43.8% [37.1, 50.8] (n = 397) | 12.8% [8.9, 18.2] (n = 397) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1746 | 1267 | 48.3% [44.7, 52.0] (n = 1267) | 54.5% [51.4, 57.5] (n = 1746) | 42.4% [38.7, 46.2] (n = 1267) | 7.0% [5.3, 9.2] (n = 1267) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 420 | 278 | 48.2% [39.9, 56.6] (n = 278) | 51.2% [44.6, 57.7] (n = 420) | 54.0% [45.7, 62.0] (n = 278) | 15.8% [10.8, 22.6] (n = 278) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 610 | 434 | 46.5% [40.3, 52.9] (n = 434) | 57.2% [51.8, 62.5] (n = 610) | 50.7% [43.7, 57.6] (n = 434) | 8.1% [5.2, 12.3] (n = 434) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 430 | 286 | 46.5% [38.6, 54.5] (n = 286) | 43.5% [37.0, 50.2] (n = 430) | 44.1% [36.2, 52.3] (n = 286) | 8.4% [4.8, 14.1] (n = 286) |  |
| demon_soul_taker | Demon | STRONG | 18 | 406 | 293 | 45.1% [37.4, 53.0] (n = 293) | 39.2% [32.8, 45.9] (n = 406) | 98.0% [94.1, 99.3] (n = 293) | 28.0% [21.4, 35.7] (n = 293) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 488 | 329 | 45.0% [37.7, 52.5] (n = 329) | 48.8% [42.7, 54.9] (n = 488) | 88.4% [82.9, 92.4] (n = 329) | 33.3% [26.3, 41.2] (n = 315) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 460 | 386 | 44.6% [38.1, 51.2] (n = 386) | 48.7% [42.7, 54.7] (n = 460) | 99.0% [96.3, 99.7] (n = 386) | 7.0% [4.2, 11.4] (n = 384) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 648 | 485 | 43.9% [38.2, 49.9] (n = 485) | 53.4% [48.2, 58.5] (n = 648) | 23.9% [18.9, 29.7] (n = 485) | 5.8% [3.5, 9.3] (n = 485) |  |
| beast_den_mother | Beast | MODERATE | 20 | 574 | 408 | 41.9% [35.7, 48.4] (n = 408) | 50.2% [44.7, 55.6] (n = 574) | 43.4% [36.6, 50.5] (n = 408) | 5.7% [3.3, 9.6] (n = 404) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 408 | 243 | 41.2% [32.9, 49.9] (n = 243) | 47.5% [40.8, 54.4] (n = 408) | 84.0% [76.6, 89.3] (n = 243) | 14.4% [9.3, 21.7] (n = 243) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 572 | 411 | 40.9% [34.5, 47.6] (n = 411) | 55.8% [50.2, 61.2] (n = 572) | 6.8% [4.1, 11.1] (n = 411) | 2.9% [1.3, 6.2] (n = 411) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 502 | 326 | 40.8% [33.6, 48.5] (n = 326) | 45.4% [39.5, 51.5] (n = 502) | 100.0% [98.8, 100.0] (n = 326) | 18.1% [13.0, 24.7] (n = 326) |  |
| beast_silverback | Beast | MODERATE | 20 | 580 | 401 | 40.4% [34.1, 47.1] (n = 401) | 48.4% [43.1, 53.9] (n = 580) | 35.2% [29.1, 41.8] (n = 401) | 6.2% [3.7, 10.3] (n = 401) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 284 | 211 | 40.3% [31.5, 49.7] (n = 211) | 36.6% [29.1, 44.8] (n = 284) | 100.0% [98.2, 100.0] (n = 211) | 32.2% [24.1, 41.5] (n = 211) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 426 | 355 | 40.3% [33.1, 47.9] (n = 355) | 39.9% [33.8, 46.3] (n = 426) | 37.5% [30.2, 45.3] (n = 355) | 2.8% [1.2, 6.4] (n = 355) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 344 | 224 | 40.2% [31.4, 49.6] (n = 224) | 41.3% [34.2, 48.7] (n = 344) | 96.4% [91.2, 98.6] (n = 224) | 23.2% [16.3, 31.9] (n = 224) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 464 | 286 | 39.9% [32.5, 47.8] (n = 286) | 42.7% [36.7, 48.8] (n = 464) | 96.5% [92.1, 98.5] (n = 286) | 23.1% [17.0, 30.5] (n = 286) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 268 | 211 | 39.3% [30.6, 48.8] (n = 211) | 34.7% [27.3, 43.0] (n = 268) | 100.0% [98.2, 100.0] (n = 211) | 35.5% [27.1, 45.0] (n = 211) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 478 | 276 | 39.1% [31.6, 47.3] (n = 276) | 48.1% [42.0, 54.3] (n = 478) | 43.1% [35.1, 51.5] (n = 276) | 9.4% [5.6, 15.4] (n = 276) |  |
| mage_storm_caller | Mage | STRONG | 18 | 342 | 236 | 39.0% [30.6, 48.0] (n = 236) | 34.8% [28.3, 42.0] (n = 342) | 98.3% [94.0, 99.5] (n = 236) | 20.8% [14.6, 28.7] (n = 236) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 350 | 235 | 38.7% [30.4, 47.8] (n = 235) | 36.0% [29.5, 43.1] (n = 350) | 89.8% [83.2, 94.0] (n = 235) | 24.7% [17.7, 33.3] (n = 235) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1412 | 826 | 37.7% [33.2, 42.3] (n = 826) | 48.3% [45.0, 51.6] (n = 1412) | 38.4% [33.8, 43.2] (n = 826) | 8.7% [6.4, 11.8] (n = 826) | low |
| mage_mirror_mage | Mage | MODERATE | 20 | 572 | 380 | 37.1% [30.6, 44.1] (n = 380) | 50.2% [44.4, 55.9] (n = 572) | 94.7% [90.7, 97.1] (n = 380) | 13.2% [9.1, 18.6] (n = 380) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 624 | 358 | 36.9% [30.3, 44.0] (n = 358) | 47.9% [42.3, 53.6] (n = 624) | 19.3% [14.2, 25.6] (n = 358) | 3.9% [1.9, 7.8] (n = 358) | low |
| undead_ghoul | Undead | MODERATE | 19 | 1028 | 693 | 36.7% [31.9, 41.7] (n = 693) | 39.7% [35.8, 43.8] (n = 1028) | 99.1% [97.5, 99.7] (n = 693) | 16.6% [13.2, 20.7] (n = 693) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 444 | 323 | 36.5% [29.4, 44.3] (n = 323) | 46.8% [40.6, 53.2] (n = 444) | 26.9% [20.9, 34.0] (n = 323) | 3.7% [1.7, 7.8] (n = 323) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 356 | 221 | 36.2% [28.0, 45.3] (n = 221) | 37.6% [30.9, 44.9] (n = 356) | 69.2% [59.9, 77.2] (n = 221) | 15.8% [10.3, 23.5] (n = 221) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 424 | 292 | 36.0% [28.8, 43.8] (n = 292) | 42.5% [36.0, 49.2] (n = 424) | 34.2% [27.5, 41.7] (n = 292) | 7.5% [4.3, 12.8] (n = 292) | low |
| undead_banshee | Undead | STRONG | 18 | 762 | 532 | 35.5% [30.1, 41.3] (n = 532) | 28.1% [23.9, 32.7] (n = 762) | 91.9% [87.8, 94.7] (n = 532) | 24.4% [19.8, 29.8] (n = 532) | low |
| undead_grave_warden | Undead | STRONG | 18 | 300 | 202 | 35.1% [26.7, 44.6] (n = 202) | 26.3% [20.0, 33.8] (n = 300) | 95.5% [89.8, 98.1] (n = 202) | 19.8% [13.4, 28.3] (n = 202) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 270 | 203 | 35.0% [26.4, 44.7] (n = 203) | 20.0% [14.2, 27.5] (n = 270) | 100.0% [98.1, 100.0] (n = 203) | 31.0% [22.9, 40.6] (n = 203) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 1036 | 646 | 33.0% [28.2, 38.2] (n = 646) | 39.8% [35.8, 43.9] (n = 1036) | 96.3% [93.6, 97.9] (n = 646) | 15.3% [12.0, 19.4] (n = 646) | low |
| demon_night_terror | Demon | MODERATE | 19 | 1036 | 623 | 32.9% [28.1, 38.1] (n = 623) | 39.2% [35.3, 43.2] (n = 1036) | 41.3% [35.8, 46.9] (n = 623) | 10.8% [7.9, 14.5] (n = 623) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 326 | 225 | 32.4% [24.6, 41.4] (n = 225) | 27.3% [21.3, 34.3] (n = 326) | 36.9% [28.8, 45.8] (n = 225) | 8.9% [4.9, 15.6] (n = 225) | low |
| undead_wraith | Undead | MODERATE | 19 | 924 | 568 | 32.2% [27.1, 37.8] (n = 568) | 40.7% [36.6, 45.0] (n = 924) | 56.0% [50.4, 61.5] (n = 568) | 13.9% [10.5, 18.2] (n = 568) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 512 | 312 | 32.1% [25.6, 39.3] (n = 312) | 44.1% [38.4, 50.0] (n = 512) | 99.4% [96.5, 99.9] (n = 312) | 8.7% [5.3, 13.8] (n = 312) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 430 | 277 | 31.0% [24.0, 39.1] (n = 277) | 43.3% [37.2, 49.5] (n = 430) | 47.7% [39.7, 55.7] (n = 277) | 4.7% [2.3, 9.2] (n = 277) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 382 | 291 | 30.9% [24.1, 38.8] (n = 291) | 30.1% [24.2, 36.8] (n = 382) | 99.3% [96.2, 99.9] (n = 291) | 16.8% [11.7, 23.6] (n = 291) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 296 | 212 | 30.7% [22.8, 39.9] (n = 212) | 23.3% [17.2, 30.8] (n = 296) | 100.0% [98.2, 100.0] (n = 212) | 16.5% [10.7, 24.6] (n = 212) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 392 | 242 | 30.6% [23.3, 39.0] (n = 242) | 41.6% [35.6, 47.8] (n = 392) | 100.0% [98.4, 100.0] (n = 242) | 8.9% [5.0, 15.3] (n = 236) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 460 | 305 | 30.5% [23.6, 38.4] (n = 305) | 40.7% [34.6, 47.1] (n = 460) | 85.2% [79.0, 89.9] (n = 305) | 13.1% [8.6, 19.5] (n = 305) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 284 | 220 | 30.0% [22.4, 38.8] (n = 220) | 29.6% [22.8, 37.4] (n = 284) | 93.6% [87.4, 96.9] (n = 220) | 21.4% [15.0, 29.5] (n = 220) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 650 | 473 | 29.4% [24.0, 35.4] (n = 473) | 20.3% [16.4, 24.8] (n = 650) | 96.6% [93.5, 98.3] (n = 473) | 20.1% [15.5, 25.6] (n = 473) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 314 | 244 | 29.1% [21.6, 37.9] (n = 244) | 34.1% [27.2, 41.7] (n = 314) | 28.3% [20.9, 37.1] (n = 244) | 4.9% [2.3, 10.0] (n = 244) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 478 | 305 | 28.9% [22.5, 36.2] (n = 305) | 42.3% [36.4, 48.4] (n = 478) | 36.7% [29.5, 44.6] (n = 305) | 7.2% [4.0, 12.8] (n = 305) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 442 | 285 | 28.8% [22.0, 36.7] (n = 285) | 41.2% [35.3, 47.3] (n = 442) | 50.9% [42.9, 58.8] (n = 285) | 8.1% [4.7, 13.5] (n = 285) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 998 | 663 | 28.5% [24.0, 33.5] (n = 663) | 36.5% [32.6, 40.5] (n = 998) | 99.1% [97.4, 99.7] (n = 663) | 10.9% [8.0, 14.5] (n = 663) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 332 | 220 | 28.2% [20.9, 36.9] (n = 220) | 44.0% [37.1, 51.1] (n = 332) | 30.9% [23.2, 39.9] (n = 220) | 10.0% [5.7, 17.0] (n = 220) | low |
| undead_revenant | Undead | MODERATE | 19 | 428 | 271 | 28.0% [21.3, 35.9] (n = 271) | 44.4% [38.2, 50.8] (n = 428) | 18.8% [13.1, 26.3] (n = 271) | 5.9% [2.8, 11.9] (n = 271) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 258 | 197 | 27.4% [19.7, 36.7] (n = 197) | 22.9% [16.6, 30.7] (n = 258) | 100.0% [98.1, 100.0] (n = 197) | 15.4% [9.6, 23.6] (n = 195) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 278 | 214 | 27.1% [19.7, 36.1] (n = 214) | 28.4% [21.7, 36.2] (n = 278) | 100.0% [98.2, 100.0] (n = 214) | 20.6% [13.9, 29.2] (n = 214) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 472 | 303 | 26.7% [20.4, 34.2] (n = 303) | 40.0% [34.2, 46.2] (n = 472) | 47.2% [39.5, 55.0] (n = 303) | 3.0% [1.3, 6.8] (n = 303) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 282 | 230 | 26.1% [19.0, 34.7] (n = 230) | 21.3% [15.4, 28.7] (n = 282) | 99.1% [95.2, 99.8] (n = 230) | 19.1% [13.0, 27.3] (n = 230) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 988 | 617 | 25.6% [21.2, 30.6] (n = 617) | 39.8% [35.7, 44.0] (n = 988) | 49.8% [44.4, 55.1] (n = 617) | 9.9% [7.1, 13.6] (n = 607) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 330 | 216 | 25.5% [18.4, 34.2] (n = 216) | 30.6% [24.2, 37.8] (n = 330) | 74.1% [64.8, 81.6] (n = 216) | 12.5% [7.7, 19.8] (n = 216) | low |
| mage_alchemist | Mage | STRONG | 18 | 308 | 226 | 25.2% [18.2, 33.8] (n = 226) | 34.7% [27.7, 42.5] (n = 308) | 100.0% [98.3, 100.0] (n = 226) | 13.3% [8.3, 20.7] (n = 226) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 300 | 230 | 25.2% [18.3, 33.7] (n = 230) | 27.7% [21.1, 35.4] (n = 300) | 100.0% [98.4, 100.0] (n = 230) | 17.4% [11.6, 25.2] (n = 230) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 416 | 291 | 25.1% [18.8, 32.7] (n = 291) | 43.8% [37.2, 50.5] (n = 416) | 29.9% [23.3, 37.5] (n = 291) | 3.4% [1.5, 7.8] (n = 291) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 400 | 259 | 24.7% [18.1, 32.7] (n = 259) | 43.8% [37.4, 50.3] (n = 400) | 42.5% [34.0, 51.4] (n = 259) | 5.4% [2.7, 10.5] (n = 259) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 282 | 206 | 24.3% [17.0, 33.4] (n = 206) | 22.7% [16.6, 30.2] (n = 282) | 100.0% [98.2, 100.0] (n = 206) | 20.4% [13.7, 29.2] (n = 206) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 896 | 614 | 24.3% [19.7, 29.4] (n = 614) | 29.6% [25.7, 33.8] (n = 896) | 22.3% [18.1, 27.2] (n = 614) | 5.5% [3.5, 8.6] (n = 614) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 970 | 620 | 24.0% [19.6, 29.2] (n = 620) | 37.9% [33.9, 42.2] (n = 970) | 30.2% [25.4, 35.4] (n = 620) | 6.3% [4.1, 9.5] (n = 620) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 464 | 289 | 23.9% [17.7, 31.4] (n = 289) | 40.3% [34.3, 46.6] (n = 464) | 26.3% [19.8, 34.0] (n = 289) | 5.5% [2.8, 10.5] (n = 289) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 266 | 222 | 23.9% [17.0, 32.5] (n = 222) | 25.2% [18.6, 33.1] (n = 266) | 100.0% [98.3, 100.0] (n = 222) | 16.2% [10.6, 24.1] (n = 222) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 278 | 210 | 23.8% [16.7, 32.7] (n = 210) | 31.3% [24.5, 39.1] (n = 278) | 33.3% [25.0, 42.9] (n = 210) | 12.4% [7.3, 20.1] (n = 210) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 928 | 572 | 22.6% [18.1, 27.7] (n = 572) | 34.8% [30.9, 39.0] (n = 928) | 17.3% [13.4, 22.1] (n = 572) | 3.7% [2.1, 6.5] (n = 572) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 278 | 219 | 21.9% [15.2, 30.5] (n = 219) | 22.7% [16.6, 30.1] (n = 278) | 100.0% [98.3, 100.0] (n = 219) | 21.0% [14.5, 29.5] (n = 219) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 384 | 218 | 20.6% [14.0, 29.3] (n = 218) | 45.8% [39.1, 52.8] (n = 384) | 43.1% [34.2, 52.6] (n = 218) | 2.3% [0.8, 6.7] (n = 218) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 696 | 539 | 19.9% [15.6, 24.9] (n = 539) | 20.4% [16.5, 25.0] (n = 696) | 34.5% [29.1, 40.4] (n = 539) | 8.7% [5.9, 12.7] (n = 539) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 258 | 190 | 18.9% [12.3, 28.0] (n = 190) | 29.1% [21.9, 37.4] (n = 258) | 98.9% [94.3, 99.8] (n = 190) | 12.1% [7.0, 20.1] (n = 190) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 268 | 212 | 18.9% [12.5, 27.4] (n = 212) | 25.0% [18.5, 32.8] (n = 268) | 100.0% [98.2, 100.0] (n = 212) | 14.2% [8.8, 22.1] (n = 212) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 250 | 208 | 17.8% [11.6, 26.2] (n = 208) | 20.4% [14.3, 28.2] (n = 250) | 100.0% [98.2, 100.0] (n = 208) | 11.7% [6.9, 19.1] (n = 206) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 288 | 214 | 17.8% [11.7, 26.0] (n = 214) | 27.1% [20.5, 34.9] (n = 288) | 100.0% [98.2, 100.0] (n = 214) | 7.5% [3.9, 14.0] (n = 214) | low |
| mage_chronomancer | Mage | STRONG | 17 | 268 | 213 | 17.4% [11.4, 25.6] (n = 213) | 26.5% [19.7, 34.7] (n = 268) | 100.0% [98.2, 100.0] (n = 213) | 10.8% [6.2, 18.0] (n = 213) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 678 | 486 | 15.6% [11.8, 20.5] (n = 486) | 16.2% [12.7, 20.6] (n = 678) | 25.7% [20.6, 31.5] (n = 486) | 4.9% [2.9, 8.2] (n = 486) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 296 | 227 | 14.1% [8.7, 22.0] (n = 227) | 19.6% [13.6, 27.3] (n = 296) | 31.3% [23.4, 40.4] (n = 227) | 7.0% [3.7, 13.0] (n = 227) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 268 | 205 | 6.8% [3.3, 13.4] (n = 205) | 14.9% [9.9, 21.8] (n = 268) | 100.0% [98.2, 100.0] (n = 205) | 2.9% [1.0, 8.3] (n = 205) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2614 | 65.6% [63.1, 68.1] (n = 2614) | 19.2% [17.2, 21.4] (n = 2614) |
| beast-feral-rage | Beast | 269 | 43.9% [35.9, 52.2] (n = 269) | 25.3% [18.7, 33.2] (n = 269) |
| beast-pack-call | Beast | 117 | 44.4% [32.5, 57.1] (n = 117) | 18.8% [10.8, 30.6] (n = 117) |
| beast-savage-bite | Beast | 121 | 38.0% [26.9, 50.6] (n = 121) | 16.5% [9.2, 27.8] (n = 121) |
| demon-blood-pact | Demon | 152 | 57.2% [46.2, 67.6] (n = 152) | 30.3% [21.2, 41.2] (n = 152) |
| demon-damnation | Demon | 131 | 59.5% [47.6, 70.5] (n = 131) | 26.0% [17.0, 37.4] (n = 131) |
| demon-hex-of-ruin | Demon | 272 | 57.7% [49.4, 65.7] (n = 272) | 34.9% [27.6, 43.1] (n = 272) |
| flame-blade | universal | 4075 | 72.0% [70.1, 73.8] (n = 4075) | 22.7% [20.9, 24.5] (n = 4075) |
| iron-fortress | universal | 4171 | 70.8% [68.8, 72.6] (n = 4171) | 21.2% [19.5, 22.9] (n = 4171) |
| knight-aegis | Knight | 108 | 59.3% [46.1, 71.3] (n = 108) | 24.5% [14.9, 37.5] (n = 106) |
| knight-hold-the-line | Knight | 139 | 50.4% [39.1, 61.6] (n = 139) | 14.4% [8.1, 24.2] (n = 139) |
| knight-rally-banner | Knight | 128 | 51.6% [39.8, 63.2] (n = 128) | 15.6% [8.7, 26.5] (n = 128) |
| lightning-dash | universal | 2293 | 71.0% [68.4, 73.4] (n = 2293) | 19.5% [17.3, 21.7] (n = 2293) |
| mage-arcane-surge | Mage | 110 | 53.6% [41.0, 65.8] (n = 110) | 20.9% [12.5, 32.9] (n = 110) |
| mage-counterspell | Mage | 106 | 43.4% [31.0, 56.7] (n = 106) | 26.4% [16.4, 39.6] (n = 106) |
| mage-transmutation | Mage | 108 | 35.2% [23.8, 48.5] (n = 108) | 14.8% [7.7, 26.6] (n = 108) |
| mirror-curse | universal | 2280 | 53.7% [51.0, 56.4] (n = 2280) | 13.2% [11.4, 15.3] (n = 2280) |
| ninja-assassins-mark | Ninja | 102 | 52.9% [39.5, 65.9] (n = 102) | 11.8% [5.5, 23.4] (n = 102) |
| ninja-shadow-feint | Ninja | 119 | 54.6% [42.4, 66.3] (n = 119) | 25.2% [16.0, 37.3] (n = 119) |
| ninja-smoke-screen | Ninja | 119 | 43.7% [32.2, 56.0] (n = 119) | 16.0% [8.8, 27.1] (n = 119) |
| pirate-broadside | Pirate | 152 | 54.6% [43.2, 65.5] (n = 152) | 24.3% [16.1, 35.1] (n = 152) |
| pirate-plunder | Pirate | 126 | 69.0% [56.8, 79.1] (n = 126) | 32.5% [22.4, 44.6] (n = 126) |
| pirate-victory-rum | Pirate | 146 | 52.1% [40.5, 63.4] (n = 146) | 24.7% [16.0, 36.0] (n = 146) |
| samurai-focused-strike | Samurai | 122 | 30.3% [20.3, 42.7] (n = 122) | 9.8% [4.6, 19.8] (n = 122) |
| samurai-perfect-parry | Samurai | 230 | 38.3% [30.0, 47.2] (n = 230) | 20.9% [14.5, 29.1] (n = 230) |
| samurai-unwavering-blade | Samurai | 104 | 44.2% [31.6, 57.7] (n = 104) | 22.1% [13.1, 34.9] (n = 104) |
| spell-shield | universal | 2599 | 55.3% [52.7, 57.9] (n = 2599) | 6.4% [5.2, 7.8] (n = 2587) |
| time-snare | universal | 2157 | 69.4% [66.7, 72.0] (n = 2157) | 18.8% [16.6, 21.2] (n = 2157) |
| undead-deathless | Undead | 122 | 47.5% [35.3, 60.1] (n = 122) | 14.8% [7.9, 25.8] (n = 122) |
| undead-grave-chill | Undead | 135 | 39.3% [28.8, 50.8] (n = 135) | 12.6% [6.7, 22.4] (n = 135) |
| undead-raise-the-fallen | Undead | 265 | 48.7% [40.5, 56.9] (n = 265) | 19.2% [13.6, 26.5] (n = 265) |
| weakening-curse | universal | 2249 | 70.1% [67.5, 72.6] (n = 2249) | 18.2% [16.1, 20.6] (n = 2249) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29860 |
| Duels per set | 3: 3721 (46.5%); 4: 2698 (33.7%); 5: 1581 (19.8%) |
| Seat 1 wins the set | 49.9% [49.8, 50.1] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 29860) |
| Initial marker holder wins the set | 50.1% [49.9, 50.2] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 29860) |
| Tie-breaks | FINAL_SPEED: 1130 (3.8%); NONE: 28471 (95.3%); PRIORITY_MARKER: 259 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 11496 | 8533 | 48.6% [47.2, 50.0] (n = 8533) |
| Demon | 36644 | 11178 | 8268 | 48.5% [47.1, 50.0] (n = 8268) |
| Knight | 24004 | 7914 | 5867 | 54.2% [52.5, 55.9] (n = 5867) |
| Mage | 23692 | 7554 | 5599 | 47.1% [45.3, 48.8] (n = 5599) |
| Ninja | 25540 | 8562 | 6448 | 51.4% [49.7, 53.0] (n = 6448) |
| Pirate | 24964 | 8500 | 6430 | 51.7% [50.1, 53.3] (n = 6430) |
| Samurai | 36896 | 12702 | 9564 | 49.1% [47.8, 50.5] (n = 9564) |
| Undead | 34848 | 12094 | 9011 | 50.4% [49.1, 51.8] (n = 9011) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 378 | 4.5% [2.4, 8.3] (n = 378) |
| 2+1+1+1 | 2132 | 11.1% [9.4, 13.0] (n = 2132) |
| 2+2+1 | 2324 | 36.1% [33.6, 38.7] (n = 2324) |
| 3+1+1 | 1624 | 44.3% [41.1, 47.6] (n = 1624) |
| 3+2 | 4724 | 53.0% [51.3, 54.8] (n = 4724) |
| 4+1 | 2844 | 63.8% [61.5, 66.1] (n = 2844) |
| 5 | 1974 | 94.5% [93.0, 95.8] (n = 1974) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8952 |
| partnership qualifies | 2898 |
| two factions with two fighters, not partners | 4150 |

| Deck archetype | Set win rate |
|---|---|
| duo | 63.4% [61.7, 65.1] (n = 3208) |
| pair-duo | 52.2% [50.9, 53.5] (n = 3276) |
| quad | 46.7% [45.2, 48.2] (n = 3220) |
| random | 41.1% [39.6, 42.7] (n = 3188) |
| ready | 46.3% [45.1, 47.6] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59720 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 16183 | 27.1% | 16025 | 0 | 158 | 38.8% [37.7, 39.8] (n = 16183) |
| tier II | 26410 | 44.2% | 26410 | 0 | 0 | 59.4% [58.6, 60.2] (n = 26410) |
| tier III | 7022 | 11.8% | 7022 | 0 | 0 | 81.6% [80.2, 83.0] (n = 7022) |
| partnership | 10869 | 18.2% | 10837 | 0 | 32 | 55.9% [54.6, 57.2] (n = 10869) |
| pair same-faction | 13980 | 23.4% | 13968 | 0 | 12 | 57.7% [56.8, 58.5] (n = 13980) |
| pair cross-faction | 7046 | 11.8% | 7024 | 0 | 22 | 40.3% [38.8, 41.8] (n = 7046) |
| chain 1-faction | 10343 | 17.3% | 10343 | 0 | 0 | 78.7% [77.6, 79.7] (n = 10343) |
| chain 2-faction | 382 | 0.6% | 382 | 0 | 0 | 57.3% [50.3, 64.1] (n = 382) |
| chain 3-faction | 119 | 0.2% | 119 | 0 | 0 | 42.0% [30.4, 54.6] (n = 119) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21026 / 10844 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 420 (3.9%); pair same-faction: 10343 (95.4%) |
| Most selected synergies | samurai-dojo-ii (4433), undead-horde-ii (4008), beast-wild-pack-ii (3841), demon-legion-ii (3466), pirate-crew-ii (2947), ninja-pack-ii (2924), samurai-dojo-i (2624), undead-horde-i (2580) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7444 (12.5%); 1: 20079 (33.6%); 2: 24316 (40.7%); 3: 7881 (13.2%) |
| Duel win rate with 0 synergies | 16.9% [15.7, 18.2] (n = 7444) |
| Duel win rate with 1 synergies | 42.6% [42.0, 43.3] (n = 20079) |
| Duel win rate with 2 synergies | 64.2% [63.5, 64.8] (n = 24316) |
| Duel win rate with 3 synergies | 56.3% [54.8, 57.8] (n = 7881) |
| Applied effects on a fighter | mean 3.52, sd 1.68 |
| Own sources with an applied effect | mean 2.41, sd 1.16 |
| Own synergies decided the duel (winner flips without them) | 24.0% [23.5, 24.4] (n = 52276) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 59; magic card: 16; own ability: 59; own magic: 16 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 974 (3.3%); no counter: 9600 (32.2%); one side's counter bonus applied: 19286 (64.6%) |
| The sole counter bonus wins the duel | 68.1% [67.2, 69.0] (n = 19286) |
| Counter cycle | normal: 29860 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.2% [32.9, 33.5] (n = 59720) |
| Side with magic wins | 60.1% [59.3, 60.8] (n = 19835) |
| Own magic decided the duel | 16.8% [16.1, 17.5] (n = 19819) |
| Suppressed committed magic | armor-shatter: 50; beast-feral-rage: 4; beast-pack-call: 2; beast-savage-bite: 6; demon-blood-pact: 2; demon-damnation: 10; demon-hex-of-ruin: 5; flame-blade: 80; iron-fortress: 33; knight-aegis: 4; knight-hold-the-line: 4; knight-rally-banner: 2; lightning-dash: 32; mage-arcane-surge: 2; mage-counterspell: 2; mage-transmutation: 4; mirror-curse: 30; ninja-assassins-mark: 1; ninja-shadow-feint: 4; pirate-victory-rum: 6; samurai-focused-strike: 6; samurai-perfect-parry: 8; samurai-unwavering-blade: 4; spell-shield: 39; time-snare: 26; undead-deathless: 4; undead-grave-chill: 4; undead-raise-the-fallen: 10; weakening-curse: 30 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1748 | 57.8% [54.6, 60.9] (n = 1748) |
| beast-feral-rage | 342 | 46.8% [39.3, 54.4] (n = 342) |
| beast-pack-call | 182 | 59.3% [49.1, 68.8] (n = 182) |
| beast-savage-bite | 224 | 58.9% [50.0, 67.3] (n = 224) |
| demon-blood-pact | 224 | 66.1% [57.1, 74.0] (n = 224) |
| demon-damnation | 203 | 61.6% [51.8, 70.5] (n = 203) |
| demon-hex-of-ruin | 348 | 60.6% [53.3, 67.5] (n = 348) |
| flame-blade | 3211 | 71.1% [68.9, 73.2] (n = 3211) |
| iron-fortress | 2134 | 60.2% [57.3, 63.1] (n = 2134) |
| knight-aegis | 182 | 73.6% [63.8, 81.6] (n = 182) |
| knight-hold-the-line | 194 | 66.0% [56.5, 74.3] (n = 194) |
| knight-rally-banner | 203 | 65.5% [55.8, 74.1] (n = 203) |
| lightning-dash | 1440 | 64.9% [61.5, 68.2] (n = 1440) |
| mage-arcane-surge | 185 | 64.3% [54.2, 73.3] (n = 185) |
| mage-counterspell | 227 | 59.5% [50.6, 67.8] (n = 227) |
| mage-transmutation | 189 | 48.1% [38.3, 58.1] (n = 189) |
| mirror-curse | 1432 | 48.0% [44.4, 51.6] (n = 1432) |
| ninja-assassins-mark | 177 | 66.7% [56.5, 75.5] (n = 177) |
| ninja-shadow-feint | 200 | 62.0% [52.7, 70.5] (n = 200) |
| ninja-smoke-screen | 187 | 64.2% [54.0, 73.2] (n = 187) |
| pirate-broadside | 242 | 69.0% [60.7, 76.2] (n = 242) |
| pirate-plunder | 186 | 70.4% [60.4, 78.8] (n = 186) |
| pirate-victory-rum | 214 | 61.7% [52.3, 70.3] (n = 214) |
| samurai-focused-strike | 198 | 59.6% [49.9, 68.6] (n = 198) |
| samurai-perfect-parry | 345 | 52.5% [44.9, 59.9] (n = 345) |
| samurai-unwavering-blade | 166 | 70.5% [60.1, 79.1] (n = 166) |
| spell-shield | 1738 | 41.8% [38.7, 44.9] (n = 1738) |
| time-snare | 1359 | 61.6% [58.0, 65.1] (n = 1359) |
| undead-deathless | 216 | 59.3% [49.9, 68.0] (n = 216) |
| undead-grave-chill | 224 | 60.7% [51.9, 68.9] (n = 224) |
| undead-raise-the-fallen | 363 | 52.6% [45.8, 59.4] (n = 363) |
| weakening-curse | 1352 | 64.2% [60.6, 67.6] (n = 1352) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5740 (19.2%); chaotic-battlefield: 6222 (20.8%); heavy-fog: 5974 (20.0%); knights-kingdom: 5889 (19.7%); wind-festival: 6035 (20.2%) |
| Chosen by the previous loser | blood-moon: 4208; chaotic-battlefield: 4610; heavy-fog: 4282; knights-kingdom: 4353; wind-festival: 4407 |
| The chooser wins the duel | 37.4% [36.5, 38.4] (n = 21860) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.60, sd 5.80; max 67 |
| Loser's power | mean 28.62, sd 5.04 |
| Margin | mean 6.99, sd 5.40; max 38 |
| Final power quantiles (10/25/50/75/90%) | 24 / 28 / 32 / 36 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 15 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.4% [58.8, 60.1] (n = 26247) |
| strength MODERATE | 46.0% [45.3, 46.8] (n = 21974) |
| strength STRONG | 39.1% [37.7, 40.6] (n = 7506) |
| strength EXCEPTIONAL | 30.2% [28.3, 32.2] (n = 3993) |
| stat total 15 | 28.0% [25.4, 30.6] (n = 2171) |
| stat total 16 | 32.9% [30.0, 35.9] (n = 1822) |
| stat total 17 | 34.3% [31.1, 37.6] (n = 1610) |
| stat total 18 | 40.4% [38.8, 42.1] (n = 5896) |
| stat total 19 | 44.5% [43.7, 45.4] (n = 16720) |
| stat total 20 | 50.8% [49.0, 52.6] (n = 5254) |
| stat total 21 | 59.7% [59.0, 60.5] (n = 20589) |
| stat total 22 | 58.4% [56.7, 60.0] (n = 5658) |
| submitted stance ATTACK | 58.2% [57.6, 58.8] (n = 27096) |
| submitted stance DEFENSE | 50.2% [49.3, 51.2] (n = 17579) |
| submitted stance SPEED | 35.0% [34.0, 35.9] (n = 15045) |
| Own ability decisive (all fighters) | 9.0% [8.7, 9.3] (n = 59661) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| undead_skeleton_sentry | Undead | WEAK | 21 | 702 | 534 | 69.3% [63.7, 74.4] (n = 534) | 59.4% [54.8, 63.9] (n = 702) | 75.7% [70.6, 80.1] (n = 534) | 12.0% [8.6, 16.5] (n = 534) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 688 | 554 | 67.0% [61.1, 72.3] (n = 554) | 64.4% [59.8, 68.7] (n = 688) | 43.3% [37.4, 49.4] (n = 554) | 8.7% [6.0, 12.4] (n = 554) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 808 | 666 | 67.0% [62.1, 71.5] (n = 666) | 62.6% [58.4, 66.6] (n = 808) | 91.9% [88.6, 94.3] (n = 666) | 18.5% [14.8, 22.8] (n = 666) | high |
| beast_cave_bear | Beast | WEAK | 21 | 578 | 452 | 66.2% [60.0, 71.8] (n = 452) | 60.9% [56.0, 65.6] (n = 578) | 77.0% [71.4, 81.8] (n = 452) | 13.1% [9.2, 18.1] (n = 452) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 750 | 583 | 65.2% [59.6, 70.4] (n = 583) | 60.9% [56.7, 65.1] (n = 750) | 28.6% [23.8, 34.1] (n = 583) | 6.3% [4.1, 9.6] (n = 583) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 702 | 581 | 65.1% [60.0, 69.8] (n = 581) | 65.7% [61.2, 69.9] (n = 702) | 15.1% [11.5, 19.7] (n = 581) | 3.6% [2.0, 6.4] (n = 581) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 586 | 434 | 64.5% [58.4, 70.2] (n = 434) | 58.4% [53.6, 63.0] (n = 586) | 98.6% [96.0, 99.5] (n = 434) | 8.6% [5.6, 13.0] (n = 430) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 814 | 685 | 63.4% [58.4, 68.0] (n = 685) | 65.1% [61.0, 69.0] (n = 814) | 32.7% [27.9, 37.9] (n = 685) | 5.1% [3.3, 7.9] (n = 685) | high |
| samurai_lantern_watch | Samurai | WEAK | 21 | 616 | 472 | 63.3% [56.9, 69.4] (n = 472) | 60.2% [55.2, 65.0] (n = 616) | 35.6% [29.6, 42.0] (n = 472) | 6.1% [3.7, 9.9] (n = 472) | high |
| mage_battle_mage | Mage | WEAK | 21 | 712 | 546 | 62.3% [56.5, 67.7] (n = 546) | 61.1% [56.5, 65.5] (n = 712) | 37.4% [32.0, 43.1] (n = 546) | 6.8% [4.4, 10.3] (n = 546) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 644 | 534 | 62.2% [56.6, 67.5] (n = 534) | 60.9% [56.2, 65.4] (n = 644) | 40.1% [34.5, 45.9] (n = 534) | 5.2% [3.2, 8.6] (n = 534) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 916 | 754 | 61.8% [57.1, 66.3] (n = 754) | 63.9% [59.9, 67.7] (n = 916) | 12.1% [9.2, 15.7] (n = 754) | 1.1% [0.4, 2.7] (n = 754) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 760 | 639 | 61.5% [56.2, 66.6] (n = 639) | 59.3% [55.0, 63.6] (n = 760) | 37.1% [32.1, 42.3] (n = 639) | 9.1% [6.4, 12.7] (n = 639) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 500 | 61.4% [55.7, 66.8] (n = 500) | 57.8% [53.0, 62.5] (n = 626) | 82.4% [76.9, 86.8] (n = 500) | 10.2% [7.1, 14.4] (n = 500) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 794 | 639 | 60.7% [55.6, 65.6] (n = 639) | 62.1% [57.9, 66.1] (n = 794) | 28.8% [24.2, 33.9] (n = 639) | 7.5% [5.2, 10.7] (n = 639) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 898 | 708 | 60.5% [55.6, 65.1] (n = 708) | 65.6% [61.9, 69.1] (n = 898) | 27.8% [23.3, 32.8] (n = 708) | 1.0% [0.4, 2.6] (n = 708) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 720 | 557 | 60.3% [54.5, 65.8] (n = 557) | 58.5% [54.0, 62.8] (n = 720) | 43.1% [37.6, 48.7] (n = 557) | 6.1% [3.8, 9.6] (n = 557) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 798 | 645 | 59.5% [54.3, 64.6] (n = 645) | 61.3% [56.9, 65.5] (n = 798) | 31.3% [26.6, 36.5] (n = 645) | 1.4% [0.6, 3.3] (n = 645) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 1504 | 1112 | 59.5% [55.5, 63.4] (n = 1112) | 57.3% [54.2, 60.3] (n = 1504) | 74.8% [71.4, 78.0] (n = 1112) | 7.9% [6.0, 10.4] (n = 1112) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 748 | 617 | 59.5% [54.3, 64.5] (n = 617) | 62.6% [58.6, 66.4] (n = 748) | 72.9% [68.4, 77.0] (n = 617) | 6.2% [4.2, 9.0] (n = 617) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 736 | 593 | 59.4% [54.2, 64.3] (n = 593) | 62.0% [57.6, 66.1] (n = 736) | 33.7% [28.7, 39.1] (n = 593) | 4.2% [2.5, 7.0] (n = 593) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 798 | 648 | 59.3% [54.0, 64.3] (n = 648) | 59.6% [55.4, 63.7] (n = 798) | 34.6% [29.7, 39.7] (n = 648) | 11.4% [8.5, 15.2] (n = 648) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1608 | 1276 | 59.2% [55.5, 62.9] (n = 1276) | 56.9% [54.0, 59.8] (n = 1608) | 69.4% [65.9, 72.6] (n = 1276) | 9.4% [7.4, 11.9] (n = 1276) | high |
| knight_iron_charger | Knight | WEAK | 21 | 708 | 576 | 59.2% [53.6, 64.6] (n = 576) | 59.3% [54.5, 64.0] (n = 708) | 5.2% [3.2, 8.4] (n = 576) | 1.4% [0.5, 3.5] (n = 576) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 670 | 538 | 58.9% [52.8, 64.7] (n = 538) | 61.9% [57.1, 66.5] (n = 670) | 40.3% [34.7, 46.3] (n = 538) | 6.1% [3.9, 9.5] (n = 538) |  |
| undead_restless_shade | Undead | WEAK | 21 | 698 | 553 | 58.6% [52.9, 64.1] (n = 553) | 56.4% [52.0, 60.8] (n = 698) | 74.3% [68.9, 79.1] (n = 553) | 7.8% [5.2, 11.4] (n = 553) |  |
| beast_wild_boar | Beast | WEAK | 21 | 664 | 531 | 58.6% [52.8, 64.1] (n = 531) | 59.5% [54.8, 64.0] (n = 664) | 18.8% [14.6, 23.9] (n = 531) | 4.5% [2.6, 7.6] (n = 531) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 762 | 635 | 58.1% [52.7, 63.3] (n = 635) | 60.4% [55.9, 64.7] (n = 762) | 31.5% [26.5, 36.9] (n = 635) | 3.6% [2.1, 6.1] (n = 635) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 682 | 540 | 58.0% [52.2, 63.5] (n = 540) | 64.2% [59.5, 68.7] (n = 682) | 12.4% [9.1, 16.8] (n = 540) | 2.2% [1.0, 4.8] (n = 540) |  |
| undead_grave_digger | Undead | WEAK | 21 | 1582 | 1215 | 57.4% [53.7, 61.0] (n = 1215) | 57.8% [54.9, 60.6] (n = 1582) | 36.5% [32.9, 40.2] (n = 1215) | 8.2% [6.4, 10.6] (n = 1215) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 1972 | 1505 | 56.5% [53.1, 59.9] (n = 1505) | 60.6% [58.1, 63.2] (n = 1972) | 5.7% [4.3, 7.6] (n = 1505) | 1.0% [0.5, 2.0] (n = 1505) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1616 | 1187 | 56.5% [52.9, 60.1] (n = 1187) | 57.0% [54.1, 59.9] (n = 1616) | 46.9% [43.0, 50.9] (n = 1187) | 5.3% [3.8, 7.4] (n = 1187) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 708 | 549 | 55.9% [50.1, 61.6] (n = 549) | 59.9% [55.1, 64.5] (n = 708) | 24.6% [19.7, 30.2] (n = 549) | 5.3% [3.2, 8.5] (n = 549) |  |
| mage_ley_walker | Mage | WEAK | 21 | 694 | 576 | 55.9% [50.3, 61.4] (n = 576) | 59.1% [54.4, 63.6] (n = 694) | 43.2% [37.3, 49.4] (n = 576) | 9.2% [6.5, 12.9] (n = 576) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 440 | 326 | 55.5% [48.1, 62.7] (n = 326) | 48.9% [43.0, 54.8] (n = 440) | 67.8% [60.3, 74.5] (n = 326) | 16.9% [12.2, 22.9] (n = 326) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 466 | 330 | 55.5% [48.4, 62.3] (n = 330) | 51.3% [45.6, 56.9] (n = 466) | 94.5% [90.0, 97.1] (n = 330) | 20.6% [15.2, 27.2] (n = 330) |  |
| demon_soul_taker | Demon | STRONG | 18 | 506 | 337 | 55.2% [47.9, 62.3] (n = 337) | 42.5% [36.9, 48.3] (n = 506) | 98.5% [95.6, 99.5] (n = 337) | 26.4% [20.3, 33.6] (n = 337) |  |
| undead_bone_archer | Undead | WEAK | 21 | 654 | 526 | 54.9% [49.1, 60.6] (n = 526) | 56.6% [51.8, 61.3] (n = 654) | 56.1% [50.2, 61.8] (n = 526) | 11.2% [8.1, 15.4] (n = 526) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1760 | 1361 | 54.4% [50.8, 57.9] (n = 1361) | 60.5% [57.8, 63.2] (n = 1760) | 5.7% [4.2, 7.6] (n = 1361) | 0.0% [0.0, 0.3] (n = 1361) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 650 | 515 | 54.4% [48.4, 60.2] (n = 515) | 60.8% [55.9, 65.4] (n = 650) | 45.8% [39.7, 52.1] (n = 515) | 5.0% [3.0, 8.3] (n = 515) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 552 | 387 | 54.3% [47.5, 60.9] (n = 387) | 53.3% [48.1, 58.3] (n = 552) | 51.2% [44.4, 57.9] (n = 387) | 8.5% [5.4, 13.2] (n = 387) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 486 | 362 | 54.1% [47.1, 61.1] (n = 362) | 42.6% [37.1, 48.3] (n = 486) | 58.3% [50.9, 65.3] (n = 362) | 9.9% [6.2, 15.5] (n = 362) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 428 | 267 | 53.6% [45.3, 61.6] (n = 267) | 45.1% [39.0, 51.3] (n = 428) | 96.3% [91.6, 98.4] (n = 267) | 25.1% [18.5, 33.1] (n = 267) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 484 | 327 | 52.6% [45.2, 59.9] (n = 327) | 52.1% [46.3, 57.8] (n = 484) | 40.7% [33.7, 48.1] (n = 327) | 11.6% [7.5, 17.6] (n = 327) |  |
| mage_star_sage | Mage | MODERATE | 20 | 510 | 376 | 52.4% [45.6, 59.1] (n = 376) | 55.1% [49.3, 60.8] (n = 510) | 38.3% [31.6, 45.5] (n = 376) | 6.6% [3.8, 11.5] (n = 376) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1558 | 1145 | 52.2% [48.5, 56.0] (n = 1145) | 57.3% [54.2, 60.2] (n = 1558) | 46.3% [42.4, 50.2] (n = 1145) | 6.4% [4.7, 8.6] (n = 1145) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 460 | 348 | 51.7% [44.5, 58.9] (n = 348) | 51.5% [45.6, 57.4] (n = 460) | 59.8% [51.9, 67.2] (n = 348) | 16.1% [11.3, 22.3] (n = 348) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 568 | 439 | 51.7% [45.5, 57.8] (n = 439) | 55.6% [50.4, 60.8] (n = 568) | 5.5% [3.2, 9.2] (n = 439) | 0.9% [0.3, 3.3] (n = 439) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 368 | 259 | 51.4% [42.9, 59.7] (n = 259) | 41.8% [35.2, 48.8] (n = 368) | 97.7% [93.4, 99.2] (n = 259) | 30.1% [22.9, 38.5] (n = 259) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 582 | 415 | 50.8% [44.4, 57.3] (n = 415) | 49.1% [43.9, 54.4] (n = 582) | 18.1% [13.6, 23.6] (n = 415) | 2.9% [1.3, 6.1] (n = 415) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 522 | 357 | 50.7% [43.7, 57.7] (n = 357) | 44.4% [39.1, 50.0] (n = 522) | 92.7% [87.9, 95.7] (n = 357) | 14.6% [10.2, 20.5] (n = 355) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 518 | 383 | 49.9% [43.2, 56.5] (n = 383) | 49.6% [44.2, 55.0] (n = 518) | 94.8% [90.6, 97.1] (n = 383) | 20.1% [15.1, 26.3] (n = 383) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1326 | 986 | 49.6% [45.3, 53.8] (n = 986) | 49.4% [46.2, 52.6] (n = 1326) | 33.1% [29.0, 37.4] (n = 986) | 6.4% [4.6, 8.9] (n = 986) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 604 | 466 | 49.6% [43.5, 55.6] (n = 466) | 54.5% [49.4, 59.4] (n = 604) | 63.1% [56.6, 69.2] (n = 466) | 6.2% [3.8, 10.0] (n = 466) |  |
| beast_den_mother | Beast | MODERATE | 20 | 552 | 409 | 49.1% [42.6, 55.7] (n = 409) | 50.7% [45.5, 56.0] (n = 552) | 58.4% [51.7, 64.9] (n = 409) | 5.7% [3.3, 9.6] (n = 403) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 502 | 402 | 48.8% [42.0, 55.6] (n = 402) | 47.2% [41.6, 52.9] (n = 502) | 99.5% [97.3, 99.9] (n = 402) | 6.8% [3.9, 11.4] (n = 400) |  |
| demon_night_terror | Demon | MODERATE | 19 | 1146 | 778 | 48.2% [43.4, 53.0] (n = 778) | 44.2% [40.7, 47.8] (n = 1146) | 40.2% [35.5, 45.2] (n = 778) | 12.0% [9.2, 15.4] (n = 778) |  |
| beast_silverback | Beast | MODERATE | 20 | 580 | 440 | 48.2% [42.2, 54.2] (n = 440) | 50.5% [45.7, 55.3] (n = 580) | 29.1% [23.4, 35.5] (n = 440) | 3.9% [2.0, 7.2] (n = 440) |  |
| undead_ghoul | Undead | MODERATE | 19 | 1232 | 984 | 47.8% [43.5, 52.1] (n = 984) | 45.5% [42.0, 49.0] (n = 1232) | 98.5% [97.0, 99.2] (n = 984) | 11.6% [9.1, 14.6] (n = 984) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 1188 | 894 | 47.8% [43.5, 52.1] (n = 894) | 45.3% [41.7, 48.9] (n = 1188) | 63.2% [59.0, 67.2] (n = 894) | 8.0% [5.9, 10.8] (n = 888) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 510 | 357 | 47.6% [40.9, 54.4] (n = 357) | 44.9% [39.6, 50.3] (n = 510) | 75.9% [69.3, 81.5] (n = 357) | 13.2% [9.1, 18.6] (n = 357) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 528 | 394 | 46.4% [40.2, 52.8] (n = 394) | 47.3% [42.0, 52.8] (n = 528) | 93.4% [89.1, 96.1] (n = 394) | 28.5% [22.9, 34.8] (n = 383) |  |
| mage_storm_caller | Mage | STRONG | 18 | 422 | 287 | 46.3% [38.6, 54.3] (n = 287) | 39.6% [33.6, 45.9] (n = 422) | 99.3% [96.2, 99.9] (n = 287) | 18.1% [12.6, 25.3] (n = 287) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 542 | 411 | 46.0% [39.3, 52.8] (n = 411) | 52.4% [46.8, 57.9] (n = 542) | 90.8% [85.8, 94.1] (n = 411) | 17.5% [12.9, 23.4] (n = 411) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 466 | 348 | 46.0% [39.1, 53.0] (n = 348) | 44.4% [38.6, 50.4] (n = 466) | 44.0% [37.1, 51.1] (n = 348) | 7.8% [4.7, 12.5] (n = 348) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 1088 | 816 | 45.8% [41.3, 50.4] (n = 816) | 42.3% [38.7, 46.0] (n = 1088) | 53.8% [49.1, 58.4] (n = 816) | 10.0% [7.6, 13.2] (n = 816) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 516 | 363 | 45.7% [39.3, 52.3] (n = 363) | 48.6% [43.3, 54.0] (n = 516) | 59.2% [52.2, 65.9] (n = 363) | 10.7% [7.1, 15.9] (n = 363) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 620 | 491 | 45.4% [39.5, 51.5] (n = 491) | 50.5% [45.6, 55.3] (n = 620) | 41.5% [35.4, 48.0] (n = 491) | 6.3% [3.9, 10.0] (n = 491) |  |
| undead_wraith | Undead | MODERATE | 19 | 1094 | 786 | 44.9% [40.4, 49.5] (n = 786) | 45.2% [41.6, 49.0] (n = 1094) | 44.9% [40.2, 49.7] (n = 786) | 8.8% [6.4, 12.0] (n = 786) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 390 | 254 | 44.9% [36.6, 53.5] (n = 254) | 38.7% [33.0, 44.8] (n = 390) | 99.2% [95.7, 99.9] (n = 254) | 25.2% [18.4, 33.4] (n = 254) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 418 | 283 | 44.9% [37.0, 53.0] (n = 283) | 41.9% [35.7, 48.3] (n = 418) | 48.4% [40.5, 56.4] (n = 283) | 11.0% [6.8, 17.1] (n = 283) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 520 | 390 | 44.6% [38.1, 51.3] (n = 390) | 47.9% [42.6, 53.2] (n = 520) | 97.9% [94.9, 99.2] (n = 390) | 14.4% [10.2, 19.8] (n = 390) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 484 | 382 | 43.7% [37.2, 50.4] (n = 382) | 46.1% [40.5, 51.7] (n = 484) | 36.6% [30.0, 43.8] (n = 382) | 3.7% [1.8, 7.2] (n = 382) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 438 | 313 | 43.5% [36.1, 51.0] (n = 313) | 34.5% [28.9, 40.5] (n = 438) | 75.1% [68.3, 80.9] (n = 313) | 23.3% [17.4, 30.5] (n = 313) |  |
| undead_banshee | Undead | STRONG | 18 | 1084 | 742 | 43.1% [38.3, 48.1] (n = 742) | 38.8% [35.2, 42.6] (n = 1084) | 95.6% [93.0, 97.2] (n = 742) | 19.8% [16.1, 24.1] (n = 742) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 1124 | 797 | 43.0% [38.5, 47.7] (n = 797) | 41.5% [37.9, 45.3] (n = 1124) | 98.5% [96.8, 99.3] (n = 797) | 12.7% [9.8, 16.3] (n = 797) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 446 | 306 | 42.8% [35.8, 50.1] (n = 306) | 48.0% [42.1, 54.0] (n = 446) | 26.1% [20.0, 33.5] (n = 306) | 3.3% [1.4, 7.4] (n = 306) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 510 | 332 | 42.5% [35.2, 50.1] (n = 332) | 45.7% [40.1, 51.4] (n = 510) | 52.4% [45.1, 59.6] (n = 332) | 8.1% [4.9, 13.2] (n = 332) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 454 | 322 | 41.9% [34.7, 49.5] (n = 322) | 46.7% [40.8, 52.7] (n = 454) | 29.5% [23.1, 36.9] (n = 322) | 3.1% [1.4, 7.0] (n = 322) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 514 | 330 | 41.8% [34.5, 49.5] (n = 330) | 45.7% [40.4, 51.1] (n = 514) | 33.6% [27.0, 41.0] (n = 330) | 3.3% [1.6, 6.9] (n = 330) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 418 | 279 | 41.6% [33.8, 49.8] (n = 279) | 40.0% [33.8, 46.5] (n = 418) | 90.3% [84.5, 94.1] (n = 279) | 17.7% [12.4, 24.7] (n = 277) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 418 | 277 | 41.5% [34.1, 49.4] (n = 277) | 47.6% [41.6, 53.7] (n = 418) | 62.1% [53.8, 69.7] (n = 277) | 15.9% [10.7, 23.0] (n = 277) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 532 | 401 | 41.4% [35.1, 48.0] (n = 401) | 41.4% [36.1, 46.8] (n = 532) | 97.0% [93.7, 98.6] (n = 401) | 7.7% [4.9, 12.1] (n = 401) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 368 | 257 | 41.2% [33.5, 49.4] (n = 257) | 35.6% [29.6, 42.1] (n = 368) | 49.0% [41.0, 57.1] (n = 257) | 13.6% [8.8, 20.4] (n = 257) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 516 | 365 | 41.1% [34.4, 48.1] (n = 365) | 47.5% [41.9, 53.1] (n = 516) | 38.4% [31.7, 45.5] (n = 365) | 4.1% [2.1, 8.0] (n = 365) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 422 | 317 | 41.0% [33.8, 48.6] (n = 317) | 44.3% [38.2, 50.6] (n = 422) | 36.6% [29.5, 44.3] (n = 317) | 7.6% [4.4, 12.7] (n = 317) |  |
| undead_grave_warden | Undead | STRONG | 18 | 392 | 277 | 40.4% [32.7, 48.7] (n = 277) | 39.3% [33.1, 45.8] (n = 392) | 93.5% [88.1, 96.6] (n = 277) | 13.4% [8.8, 19.8] (n = 277) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 412 | 297 | 40.4% [33.0, 48.3] (n = 297) | 43.4% [37.5, 49.6] (n = 412) | 43.8% [36.1, 51.7] (n = 297) | 7.4% [4.2, 12.8] (n = 297) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 348 | 233 | 39.9% [31.5, 49.0] (n = 233) | 32.2% [26.0, 39.1] (n = 348) | 100.0% [98.4, 100.0] (n = 233) | 33.9% [25.8, 43.0] (n = 233) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 482 | 361 | 39.9% [33.2, 47.0] (n = 361) | 43.8% [38.2, 49.5] (n = 482) | 30.2% [23.9, 37.3] (n = 361) | 4.5% [2.3, 8.4] (n = 357) |  |
| undead_revenant | Undead | MODERATE | 19 | 468 | 351 | 39.3% [32.4, 46.7] (n = 351) | 44.7% [38.7, 50.8] (n = 468) | 12.0% [8.0, 17.5] (n = 351) | 4.0% [1.9, 8.0] (n = 351) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 522 | 350 | 38.9% [32.5, 45.7] (n = 350) | 45.4% [39.9, 51.1] (n = 522) | 13.4% [9.3, 19.0] (n = 350) | 3.1% [1.4, 6.8] (n = 350) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 524 | 423 | 38.3% [32.4, 44.6] (n = 423) | 41.0% [36.0, 46.3] (n = 524) | 56.5% [49.9, 62.9] (n = 423) | 6.9% [4.3, 10.8] (n = 423) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 448 | 311 | 38.3% [31.1, 46.0] (n = 311) | 49.1% [43.3, 55.0] (n = 448) | 100.0% [98.8, 100.0] (n = 311) | 8.5% [5.2, 13.7] (n = 305) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 452 | 293 | 38.2% [30.9, 46.1] (n = 293) | 39.4% [33.8, 45.2] (n = 452) | 71.0% [63.4, 77.5] (n = 293) | 12.1% [7.8, 18.3] (n = 289) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 1172 | 856 | 38.1% [33.9, 42.5] (n = 856) | 41.4% [37.8, 45.0] (n = 1172) | 32.9% [28.7, 37.5] (n = 856) | 7.4% [5.3, 10.1] (n = 856) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 1068 | 820 | 37.4% [33.0, 42.1] (n = 820) | 40.6% [36.9, 44.5] (n = 1068) | 98.5% [96.8, 99.3] (n = 820) | 10.9% [8.3, 14.1] (n = 820) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 1074 | 791 | 37.4% [33.1, 42.0] (n = 791) | 43.1% [39.4, 46.8] (n = 1074) | 24.1% [20.2, 28.6] (n = 791) | 2.4% [1.3, 4.4] (n = 791) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 382 | 265 | 35.8% [28.3, 44.2] (n = 265) | 31.4% [25.4, 38.2] (n = 382) | 98.5% [94.7, 99.6] (n = 265) | 9.1% [5.3, 15.0] (n = 265) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 464 | 345 | 35.7% [29.4, 42.4] (n = 345) | 34.1% [28.6, 40.0] (n = 464) | 99.4% [96.8, 99.9] (n = 345) | 9.6% [6.1, 14.7] (n = 345) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 342 | 216 | 35.6% [27.3, 44.9] (n = 216) | 32.2% [26.1, 38.8] (n = 342) | 98.1% [93.5, 99.5] (n = 216) | 18.9% [12.6, 27.3] (n = 212) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 838 | 576 | 35.4% [30.3, 40.9] (n = 576) | 27.3% [23.6, 31.5] (n = 838) | 96.9% [94.2, 98.3] (n = 576) | 14.2% [10.8, 18.6] (n = 576) | low |
| mage_alchemist | Mage | STRONG | 18 | 376 | 254 | 33.5% [26.0, 41.8] (n = 254) | 35.1% [28.8, 41.9] (n = 376) | 99.2% [95.7, 99.9] (n = 254) | 10.6% [6.4, 17.0] (n = 254) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 958 | 673 | 33.3% [28.7, 38.2] (n = 673) | 34.6% [30.8, 38.5] (n = 958) | 45.9% [40.9, 51.0] (n = 673) | 6.4% [4.3, 9.4] (n = 673) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 386 | 259 | 32.4% [24.9, 41.0] (n = 259) | 36.3% [30.0, 43.0] (n = 386) | 96.1% [91.3, 98.3] (n = 259) | 16.6% [11.4, 23.5] (n = 259) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 396 | 236 | 32.2% [24.5, 41.0] (n = 236) | 36.1% [30.3, 42.4] (n = 396) | 98.3% [94.0, 99.5] (n = 236) | 23.7% [16.9, 32.3] (n = 236) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 350 | 244 | 32.0% [24.5, 40.6] (n = 244) | 36.0% [29.4, 43.1] (n = 350) | 97.5% [93.0, 99.2] (n = 244) | 24.0% [17.4, 32.1] (n = 242) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 964 | 675 | 31.3% [26.6, 36.3] (n = 675) | 31.8% [28.1, 35.8] (n = 964) | 47.6% [42.4, 52.7] (n = 675) | 8.0% [5.6, 11.3] (n = 675) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 368 | 246 | 30.5% [23.1, 39.1] (n = 246) | 29.9% [24.1, 36.3] (n = 368) | 99.2% [95.6, 99.9] (n = 246) | 17.5% [11.9, 25.0] (n = 246) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 378 | 258 | 30.2% [23.5, 37.9] (n = 258) | 38.9% [32.5, 45.7] (n = 378) | 96.9% [92.3, 98.8] (n = 258) | 10.9% [6.8, 17.0] (n = 258) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 356 | 259 | 29.7% [22.7, 37.8] (n = 259) | 32.6% [26.5, 39.3] (n = 356) | 99.2% [95.8, 99.9] (n = 259) | 13.9% [9.1, 20.7] (n = 259) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 348 | 224 | 29.5% [22.0, 38.2] (n = 224) | 31.6% [25.5, 38.5] (n = 348) | 99.1% [95.1, 99.8] (n = 224) | 12.9% [8.1, 20.1] (n = 224) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 392 | 269 | 28.6% [21.8, 36.6] (n = 269) | 34.7% [28.4, 41.6] (n = 392) | 100.0% [98.6, 100.0] (n = 269) | 20.8% [14.9, 28.2] (n = 269) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 368 | 240 | 27.9% [20.9, 36.2] (n = 240) | 30.2% [24.1, 37.1] (n = 368) | 99.2% [95.4, 99.9] (n = 240) | 17.1% [11.5, 24.7] (n = 240) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 380 | 251 | 26.7% [19.7, 35.1] (n = 251) | 31.3% [25.4, 37.9] (n = 380) | 96.0% [91.0, 98.3] (n = 251) | 17.1% [11.5, 24.7] (n = 251) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 406 | 286 | 26.2% [19.8, 33.9] (n = 286) | 34.0% [27.9, 40.6] (n = 406) | 43.4% [35.7, 51.3] (n = 286) | 14.4% [9.7, 21.0] (n = 284) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 358 | 269 | 24.5% [18.3, 32.1] (n = 269) | 29.3% [23.3, 36.2] (n = 358) | 98.5% [94.8, 99.6] (n = 269) | 16.7% [11.5, 23.6] (n = 269) | low |
| mage_chronomancer | Mage | STRONG | 17 | 356 | 257 | 23.7% [17.2, 31.8] (n = 257) | 34.8% [28.5, 41.8] (n = 356) | 98.4% [94.5, 99.6] (n = 257) | 10.5% [6.4, 16.8] (n = 257) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 354 | 249 | 19.3% [13.4, 27.0] (n = 249) | 24.9% [19.7, 30.9] (n = 354) | 98.4% [94.4, 99.6] (n = 249) | 9.6% [5.6, 16.1] (n = 249) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 372 | 253 | 18.6% [12.8, 26.2] (n = 253) | 29.0% [23.1, 35.8] (n = 372) | 100.0% [98.5, 100.0] (n = 253) | 10.8% [6.5, 17.4] (n = 249) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1748 | 57.8% [54.6, 60.9] (n = 1748) | 18.2% [15.9, 20.8] (n = 1748) |
| beast-feral-rage | Beast | 342 | 46.8% [39.3, 54.4] (n = 342) | 17.3% [12.4, 23.5] (n = 342) |
| beast-pack-call | Beast | 182 | 59.3% [49.1, 68.8] (n = 182) | 15.4% [9.4, 24.1] (n = 182) |
| beast-savage-bite | Beast | 224 | 58.9% [50.0, 67.3] (n = 224) | 11.6% [6.8, 19.1] (n = 224) |
| demon-blood-pact | Demon | 224 | 66.1% [57.1, 74.0] (n = 224) | 17.9% [12.0, 25.7] (n = 224) |
| demon-damnation | Demon | 203 | 61.6% [51.8, 70.5] (n = 203) | 20.4% [13.8, 29.1] (n = 201) |
| demon-hex-of-ruin | Demon | 348 | 60.6% [53.3, 67.5] (n = 348) | 24.4% [18.6, 31.4] (n = 348) |
| flame-blade | universal | 3211 | 71.1% [68.9, 73.2] (n = 3211) | 19.4% [17.6, 21.4] (n = 3211) |
| iron-fortress | universal | 2134 | 60.2% [57.3, 63.1] (n = 2134) | 19.4% [17.2, 21.9] (n = 2134) |
| knight-aegis | Knight | 182 | 73.6% [63.8, 81.6] (n = 182) | 11.1% [6.2, 19.2] (n = 180) |
| knight-hold-the-line | Knight | 194 | 66.0% [56.5, 74.3] (n = 194) | 18.6% [12.1, 27.4] (n = 194) |
| knight-rally-banner | Knight | 203 | 65.5% [55.8, 74.1] (n = 203) | 14.8% [9.2, 22.8] (n = 203) |
| lightning-dash | universal | 1440 | 64.9% [61.5, 68.2] (n = 1440) | 20.4% [17.7, 23.4] (n = 1440) |
| mage-arcane-surge | Mage | 185 | 64.3% [54.2, 73.3] (n = 185) | 18.4% [12.0, 27.0] (n = 185) |
| mage-counterspell | Mage | 227 | 59.5% [50.6, 67.8] (n = 227) | 16.7% [11.2, 24.3] (n = 227) |
| mage-transmutation | Mage | 189 | 48.1% [38.3, 58.1] (n = 189) | 16.9% [10.9, 25.3] (n = 189) |
| mirror-curse | universal | 1432 | 48.0% [44.4, 51.6] (n = 1432) | 15.1% [12.7, 17.9] (n = 1432) |
| ninja-assassins-mark | Ninja | 177 | 66.7% [56.5, 75.5] (n = 177) | 16.4% [10.4, 24.9] (n = 177) |
| ninja-shadow-feint | Ninja | 200 | 62.0% [52.7, 70.5] (n = 200) | 28.0% [20.5, 37.0] (n = 200) |
| ninja-smoke-screen | Ninja | 187 | 64.2% [54.0, 73.2] (n = 187) | 15.0% [9.4, 23.0] (n = 187) |
| pirate-broadside | Pirate | 242 | 69.0% [60.7, 76.2] (n = 242) | 21.1% [14.9, 28.9] (n = 242) |
| pirate-plunder | Pirate | 186 | 70.4% [60.4, 78.8] (n = 186) | 18.8% [12.5, 27.4] (n = 186) |
| pirate-victory-rum | Pirate | 214 | 61.7% [52.3, 70.3] (n = 214) | 9.3% [5.1, 16.4] (n = 214) |
| samurai-focused-strike | Samurai | 198 | 59.6% [49.9, 68.6] (n = 198) | 14.6% [9.1, 22.6] (n = 198) |
| samurai-perfect-parry | Samurai | 345 | 52.5% [44.9, 59.9] (n = 345) | 15.4% [10.9, 21.3] (n = 345) |
| samurai-unwavering-blade | Samurai | 166 | 70.5% [60.1, 79.1] (n = 166) | 20.5% [13.0, 30.7] (n = 166) |
| spell-shield | universal | 1738 | 41.8% [38.7, 44.9] (n = 1738) | 4.5% [3.4, 6.0] (n = 1728) |
| time-snare | universal | 1359 | 61.6% [58.0, 65.1] (n = 1359) | 16.9% [14.3, 19.9] (n = 1357) |
| undead-deathless | Undead | 216 | 59.3% [49.9, 68.0] (n = 216) | 11.1% [6.5, 18.4] (n = 216) |
| undead-grave-chill | Undead | 224 | 60.7% [51.9, 68.9] (n = 224) | 13.4% [8.3, 21.0] (n = 224) |
| undead-raise-the-fallen | Undead | 363 | 52.6% [45.8, 59.4] (n = 363) | 12.9% [9.1, 18.1] (n = 363) |
| weakening-curse | universal | 1352 | 64.2% [60.6, 67.6] (n = 1352) | 18.2% [15.6, 21.1] (n = 1352) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33836 |
| Duels per set | 3: 1615 (20.2%); 4: 2934 (36.7%); 5: 3451 (43.1%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 33836) |
| Initial marker holder wins the set | 50.3% [50.1, 50.5] (n = 8000) |
| Marker holder wins a duel | 50.6% [50.5, 50.7] (n = 33836) |
| Tie-breaks | FINAL_SPEED: 1489 (4.4%); NONE: 31918 (94.3%); PRIORITY_MARKER: 429 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 12032 | 10502 | 52.7% [51.4, 53.9] (n = 10502) |
| Demon | 36644 | 10244 | 8579 | 48.0% [46.6, 49.4] (n = 8579) |
| Knight | 24004 | 7634 | 6374 | 56.8% [55.1, 58.5] (n = 6374) |
| Mage | 23692 | 7502 | 6164 | 45.5% [43.8, 47.2] (n = 6164) |
| Ninja | 25540 | 8694 | 7384 | 48.7% [47.3, 50.2] (n = 7384) |
| Pirate | 24964 | 8532 | 7207 | 49.6% [48.1, 51.2] (n = 7207) |
| Samurai | 36896 | 13186 | 10934 | 43.3% [42.1, 44.5] (n = 10934) |
| Undead | 34848 | 12176 | 10528 | 55.5% [54.4, 56.7] (n = 10528) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 378 | 16.4% [11.8, 22.3] (n = 378) |
| 2+1+1+1 | 2222 | 20.8% [18.6, 23.2] (n = 2222) |
| 2+2+1 | 2446 | 34.9% [32.4, 37.5] (n = 2446) |
| 3+1+1 | 1502 | 42.3% [38.9, 45.7] (n = 1502) |
| 3+2 | 4786 | 56.5% [54.8, 58.2] (n = 4786) |
| 4+1 | 2716 | 57.2% [54.8, 59.6] (n = 2716) |
| 5 | 1950 | 88.7% [86.6, 90.5] (n = 1950) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8768 |
| partnership qualifies | 2910 |
| two factions with two fighters, not partners | 4322 |

| Deck archetype | Set win rate |
|---|---|
| duo | 72.0% [69.9, 74.0] (n = 3208) |
| pair-duo | 58.1% [56.0, 60.1] (n = 3276) |
| quad | 41.3% [39.2, 43.5] (n = 3220) |
| random | 34.4% [32.3, 36.6] (n = 3188) |
| ready | 43.7% [41.5, 45.9] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 67672 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 19569 | 28.9% | 19428 | 0 | 141 | 46.5% [45.6, 47.3] (n = 19569) |
| tier II | 27239 | 40.3% | 27239 | 0 | 0 | 53.2% [52.6, 53.8] (n = 27239) |
| tier III | 8039 | 11.9% | 8039 | 0 | 0 | 68.2% [67.0, 69.4] (n = 8039) |
| partnership | 11790 | 17.4% | 11759 | 0 | 31 | 57.6% [56.5, 58.7] (n = 11790) |
| pair same-faction | 14738 | 21.8% | 14738 | 0 | 0 | 45.0% [44.1, 45.9] (n = 14738) |
| pair cross-faction | 8570 | 12.7% | 8552 | 0 | 18 | 49.6% [48.3, 51.0] (n = 8570) |
| chain 1-faction | 11808 | 17.4% | 11808 | 0 | 0 | 81.6% [80.7, 82.5] (n = 11808) |
| chain 2-faction | 456 | 0.7% | 456 | 0 | 0 | 56.1% [49.9, 62.2] (n = 456) |
| chain 3-faction | 321 | 0.5% | 321 | 0 | 0 | 33.3% [26.8, 40.5] (n = 321) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 23308 / 12585 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 522 (4.1%); pair same-faction: 11808 (93.8%) |
| Most selected synergies | samurai-dojo-ii (4851), undead-horde-ii (4150), beast-wild-pack-ii (4141), beast-wild-pack-i (3359), ninja-pack-ii (3223), demon-legion-ii (3188), undead-horde-i (3182), samurai-dojo-i (3133) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 9388 (13.9%); 1: 22781 (33.7%); 2: 26760 (39.5%); 3: 8743 (12.9%) |
| Duel win rate with 0 synergies | 35.8% [34.5, 37.1] (n = 9388) |
| Duel win rate with 1 synergies | 40.8% [40.2, 41.5] (n = 22781) |
| Duel win rate with 2 synergies | 60.1% [59.5, 60.7] (n = 26760) |
| Duel win rate with 3 synergies | 58.1% [56.8, 59.5] (n = 8743) |
| Applied effects on a fighter | mean 3.44, sd 1.59 |
| Own sources with an applied effect | mean 2.41, sd 1.14 |
| Own synergies decided the duel (winner flips without them) | 27.1% [26.7, 27.5] (n = 58284) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 30; magic card: 10; own ability: 30; own magic: 10 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 471 (1.4%); no counter: 14256 (42.1%); one side's counter bonus applied: 19109 (56.5%) |
| The sole counter bonus wins the duel | 74.6% [73.7, 75.4] (n = 19109) |
| Counter cycle | normal: 33836 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.5% [41.3, 41.6] (n = 67672) |
| Side with magic wins | 72.3% [71.6, 73.1] (n = 28066) |
| Own magic decided the duel | 24.7% [24.0, 25.4] (n = 28056) |
| Suppressed committed magic | armor-shatter: 23; beast-savage-bite: 4; demon-damnation: 4; flame-blade: 29; iron-fortress: 62; knight-hold-the-line: 2; lightning-dash: 31; mage-transmutation: 2; mirror-curse: 22; ninja-assassins-mark: 4; ninja-shadow-feint: 6; pirate-broadside: 4; samurai-perfect-parry: 2; samurai-unwavering-blade: 4; spell-shield: 12; time-snare: 14; undead-deathless: 2; weakening-curse: 19 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2620 | 72.7% [70.2, 75.0] (n = 2620) |
| beast-feral-rage | 99 | 98.0% [89.4, 99.6] (n = 99) |
| beast-pack-call | 106 | 100.0% [96.5, 100.0] (n = 106) |
| beast-savage-bite | 114 | 93.9% [85.1, 97.6] (n = 114) |
| demon-blood-pact | 107 | 87.9% [76.8, 94.0] (n = 107) |
| demon-damnation | 105 | 84.8% [72.6, 92.1] (n = 105) |
| demon-hex-of-ruin | 134 | 88.1% [78.9, 93.6] (n = 134) |
| flame-blade | 5496 | 78.1% [76.5, 79.7] (n = 5496) |
| iron-fortress | 4953 | 68.7% [66.9, 70.5] (n = 4953) |
| knight-aegis | 92 | 89.1% [77.0, 95.3] (n = 92) |
| knight-hold-the-line | 86 | 90.7% [78.3, 96.3] (n = 86) |
| knight-rally-banner | 90 | 100.0% [95.9, 100.0] (n = 90) |
| lightning-dash | 2437 | 73.6% [71.1, 76.0] (n = 2437) |
| mage-arcane-surge | 117 | 90.6% [81.0, 95.6] (n = 117) |
| mage-counterspell | 125 | 89.6% [79.9, 94.9] (n = 125) |
| mage-transmutation | 105 | 70.5% [56.9, 81.2] (n = 105) |
| mirror-curse | 2449 | 61.2% [58.6, 63.9] (n = 2449) |
| ninja-assassins-mark | 106 | 94.3% [84.6, 98.1] (n = 106) |
| ninja-shadow-feint | 112 | 87.5% [76.6, 93.7] (n = 112) |
| ninja-smoke-screen | 92 | 93.5% [82.5, 97.8] (n = 92) |
| pirate-broadside | 144 | 91.7% [83.2, 96.1] (n = 144) |
| pirate-plunder | 134 | 90.3% [81.4, 95.2] (n = 134) |
| pirate-victory-rum | 132 | 93.9% [85.5, 97.6] (n = 132) |
| samurai-focused-strike | 126 | 88.9% [77.9, 94.8] (n = 126) |
| samurai-perfect-parry | 132 | 98.5% [91.9, 99.7] (n = 132) |
| samurai-unwavering-blade | 99 | 100.0% [96.3, 100.0] (n = 99) |
| spell-shield | 2459 | 50.8% [48.1, 53.4] (n = 2459) |
| time-snare | 2394 | 71.6% [69.1, 74.1] (n = 2394) |
| undead-deathless | 113 | 81.4% [70.0, 89.1] (n = 113) |
| undead-grave-chill | 136 | 93.4% [85.5, 97.1] (n = 136) |
| undead-raise-the-fallen | 136 | 96.3% [89.5, 98.8] (n = 136) |
| weakening-curse | 2516 | 77.1% [74.7, 79.3] (n = 2516) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6454 (19.1%); chaotic-battlefield: 6977 (20.6%); heavy-fog: 6855 (20.3%); knights-kingdom: 6778 (20.0%); wind-festival: 6772 (20.0%) |
| Chosen by the previous loser | blood-moon: 4922; chaotic-battlefield: 5365; heavy-fog: 5163; knights-kingdom: 5242; wind-festival: 5144 |
| The chooser wins the duel | 42.9% [42.1, 43.6] (n = 25836) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.62, sd 5.46; max 68 |
| Loser's power | mean 30.79, sd 4.82 |
| Margin | mean 5.83, sd 4.70; max 36 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 33 / 37 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 48.3% [47.9, 48.6] (n = 44653) |
| strength MODERATE | 48.6% [47.8, 49.4] (n = 18826) |
| strength STRONG | 72.8% [70.6, 74.9] (n = 3126) |
| strength EXCEPTIONAL | 79.4% [75.8, 82.6] (n = 1067) |
| stat total 15 | 78.0% [72.9, 82.3] (n = 581) |
| stat total 16 | 81.1% [75.6, 85.6] (n = 486) |
| stat total 17 | 66.6% [60.5, 72.2] (n = 476) |
| stat total 18 | 73.9% [71.5, 76.2] (n = 2650) |
| stat total 19 | 50.1% [49.0, 51.1] (n = 12964) |
| stat total 20 | 45.3% [43.7, 47.0] (n = 5862) |
| stat total 21 | 46.1% [45.5, 46.7] (n = 33471) |
| stat total 22 | 54.8% [53.7, 55.9] (n = 11182) |
| submitted stance ATTACK | 48.3% [47.8, 48.8] (n = 38614) |
| submitted stance DEFENSE | 59.3% [58.5, 60.2] (n = 17965) |
| submitted stance SPEED | 40.8% [39.6, 42.0] (n = 11093) |
| Own ability decisive (all fighters) | 9.4% [9.1, 9.7] (n = 67642) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 102 | 54 | 92.6% [76.6, 97.9] (n = 54) | 83.3% [70.6, 91.3] (n = 102) | 100.0% [93.4, 100.0] (n = 54) | 27.8% [14.7, 46.1] (n = 54) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 94 | 70 | 91.4% [77.6, 97.0] (n = 70) | 73.4% [60.2, 83.4] (n = 94) | 100.0% [94.8, 100.0] (n = 70) | 45.7% [30.5, 61.8] (n = 70) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 102 | 66 | 90.9% [76.4, 96.9] (n = 66) | 80.4% [68.0, 88.8] (n = 102) | 100.0% [94.5, 100.0] (n = 66) | 48.5% [32.5, 64.8] (n = 66) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 80 | 53 | 90.6% [75.0, 96.8] (n = 53) | 81.3% [67.0, 90.3] (n = 80) | 100.0% [93.2, 100.0] (n = 53) | 58.5% [40.6, 74.4] (n = 53) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 98 | 66 | 87.9% [72.7, 95.2] (n = 66) | 78.6% [65.7, 87.5] (n = 98) | 100.0% [94.5, 100.0] (n = 66) | 37.9% [23.5, 54.7] (n = 66) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 110 | 74 | 87.8% [74.2, 94.8] (n = 74) | 75.5% [63.0, 84.7] (n = 110) | 100.0% [95.1, 100.0] (n = 74) | 39.2% [25.4, 55.0] (n = 74) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 88 | 58 | 86.2% [70.1, 94.3] (n = 58) | 77.3% [61.8, 87.7] (n = 88) | 100.0% [93.8, 100.0] (n = 58) | 25.0% [13.0, 42.7] (n = 56) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 218 | 140 | 84.3% [74.3, 90.9] (n = 140) | 63.3% [54.8, 71.0] (n = 218) | 96.4% [90.0, 98.8] (n = 140) | 30.0% [21.0, 40.9] (n = 140) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 106 | 58 | 82.8% [65.4, 92.4] (n = 58) | 67.9% [54.1, 79.2] (n = 106) | 100.0% [93.8, 100.0] (n = 58) | 25.9% [13.6, 43.5] (n = 58) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 166 | 119 | 82.4% [70.6, 90.1] (n = 119) | 62.7% [51.4, 72.7] (n = 166) | 98.3% [91.1, 99.7] (n = 119) | 17.6% [10.0, 29.2] (n = 119) | high |
| mage_storm_caller | Mage | STRONG | 18 | 212 | 145 | 81.4% [71.3, 88.5] (n = 145) | 57.1% [48.1, 65.6] (n = 212) | 98.6% [92.6, 99.8] (n = 145) | 29.0% [20.5, 39.2] (n = 145) | high |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 126 | 75 | 81.3% [66.2, 90.6] (n = 75) | 78.6% [67.1, 86.8] (n = 126) | 100.0% [95.1, 100.0] (n = 75) | 41.3% [27.2, 57.1] (n = 75) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 372 | 273 | 81.3% [73.6, 87.2] (n = 273) | 54.8% [47.6, 61.9] (n = 372) | 86.4% [79.5, 91.3] (n = 273) | 18.7% [13.2, 25.8] (n = 273) | high |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 340 | 233 | 81.1% [73.0, 87.2] (n = 233) | 54.4% [46.5, 62.1] (n = 340) | 100.0% [98.4, 100.0] (n = 233) | 24.9% [18.0, 33.3] (n = 233) | high |
| demon_soul_taker | Demon | STRONG | 18 | 232 | 149 | 80.5% [70.9, 87.6] (n = 149) | 57.8% [48.8, 66.2] (n = 232) | 100.0% [97.5, 100.0] (n = 149) | 24.8% [17.1, 34.7] (n = 149) | high |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 100 | 60 | 80.0% [62.7, 90.5] (n = 60) | 74.0% [60.4, 84.1] (n = 100) | 100.0% [94.0, 100.0] (n = 60) | 48.3% [31.4, 65.6] (n = 58) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 200 | 126 | 79.4% [67.3, 87.8] (n = 126) | 68.0% [57.3, 77.1] (n = 200) | 98.4% [91.5, 99.7] (n = 126) | 14.3% [7.9, 24.5] (n = 126) | high |
| undead_banshee | Undead | STRONG | 18 | 434 | 309 | 79.3% [72.5, 84.8] (n = 309) | 66.8% [60.4, 72.7] (n = 434) | 100.0% [98.8, 100.0] (n = 309) | 40.5% [33.2, 48.1] (n = 309) | high |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 104 | 76 | 76.3% [60.8, 87.0] (n = 76) | 58.7% [44.7, 71.3] (n = 104) | 100.0% [95.2, 100.0] (n = 76) | 25.0% [14.1, 40.3] (n = 76) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 90 | 70 | 75.7% [59.8, 86.7] (n = 70) | 62.2% [47.6, 74.9] (n = 90) | 100.0% [94.8, 100.0] (n = 70) | 38.6% [24.5, 54.8] (n = 70) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 194 | 135 | 75.6% [64.7, 83.9] (n = 135) | 56.2% [46.1, 65.8] (n = 194) | 98.5% [92.1, 99.7] (n = 135) | 25.9% [17.1, 37.3] (n = 135) | high |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 138 | 100 | 75.0% [62.2, 84.5] (n = 100) | 63.8% [51.8, 74.2] (n = 138) | 96.0% [86.5, 98.9] (n = 100) | 32.7% [21.5, 46.2] (n = 98) | high |
| pirate_powder_monkey | Pirate | STRONG | 17 | 134 | 87 | 74.7% [60.1, 85.3] (n = 87) | 61.9% [50.8, 72.0] (n = 134) | 100.0% [95.8, 100.0] (n = 87) | 9.2% [3.9, 20.3] (n = 87) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 86 | 54 | 74.1% [55.4, 86.8] (n = 54) | 66.3% [51.9, 78.2] (n = 86) | 100.0% [93.4, 100.0] (n = 54) | 42.6% [26.2, 60.8] (n = 54) |  |
| undead_grave_warden | Undead | STRONG | 18 | 176 | 127 | 74.0% [61.5, 83.5] (n = 127) | 69.9% [59.4, 78.6] (n = 176) | 96.9% [89.5, 99.1] (n = 127) | 21.3% [13.4, 32.0] (n = 127) | high |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 90 | 56 | 71.4% [52.9, 84.7] (n = 56) | 64.4% [49.8, 76.8] (n = 90) | 92.9% [77.3, 98.0] (n = 56) | 42.9% [26.5, 60.9] (n = 56) |  |
| mage_chronomancer | Mage | STRONG | 17 | 120 | 79 | 70.9% [56.1, 82.3] (n = 79) | 53.3% [40.9, 65.4] (n = 120) | 100.0% [95.4, 100.0] (n = 79) | 31.6% [20.0, 46.2] (n = 79) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 198 | 144 | 70.8% [60.2, 79.6] (n = 144) | 54.5% [44.7, 64.0] (n = 198) | 97.2% [90.7, 99.2] (n = 144) | 18.1% [10.7, 28.7] (n = 144) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 368 | 242 | 69.8% [61.6, 77.0] (n = 242) | 71.5% [64.1, 77.8] (n = 368) | 45.5% [36.9, 54.2] (n = 242) | 9.1% [4.9, 16.2] (n = 242) | high |
| demon_hellfire_warlock | Demon | STRONG | 17 | 212 | 162 | 69.8% [59.6, 78.3] (n = 162) | 51.4% [42.6, 60.2] (n = 212) | 100.0% [97.7, 100.0] (n = 162) | 19.1% [12.5, 28.1] (n = 162) | high |
| samurai_sword_saint | Samurai | STRONG | 18 | 202 | 142 | 69.7% [58.0, 79.4] (n = 142) | 64.9% [55.2, 73.4] (n = 202) | 83.1% [72.9, 90.0] (n = 142) | 23.2% [15.1, 34.0] (n = 142) | high |
| beast_cave_bear | Beast | WEAK | 21 | 826 | 770 | 68.1% [63.2, 72.5] (n = 770) | 53.6% [49.0, 58.2] (n = 826) | 99.2% [97.7, 99.7] (n = 770) | 13.8% [10.8, 17.3] (n = 770) | high |
| undead_gravebound_champion | Undead | STRONG | 18 | 192 | 136 | 67.6% [55.0, 78.2] (n = 136) | 58.3% [47.9, 68.1] (n = 192) | 89.7% [80.2, 94.9] (n = 136) | 22.1% [13.8, 33.3] (n = 136) |  |
| mage_alchemist | Mage | STRONG | 18 | 172 | 111 | 67.6% [55.4, 77.7] (n = 111) | 65.1% [55.1, 73.9] (n = 172) | 98.2% [90.4, 99.7] (n = 111) | 17.1% [9.6, 28.7] (n = 111) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 1142 | 1110 | 67.3% [63.2, 71.1] (n = 1110) | 55.4% [51.4, 59.4] (n = 1142) | 95.0% [92.7, 96.5] (n = 1110) | 18.8% [16.0, 22.1] (n = 1110) | high |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 80 | 58 | 67.2% [49.5, 81.1] (n = 58) | 62.5% [47.0, 75.8] (n = 80) | 100.0% [93.8, 100.0] (n = 58) | 39.7% [24.4, 57.2] (n = 58) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 652 | 492 | 66.3% [59.9, 72.1] (n = 492) | 64.1% [58.6, 69.3] (n = 652) | 100.0% [99.2, 100.0] (n = 492) | 16.3% [12.2, 21.3] (n = 492) | high |
| undead_revenant | Undead | MODERATE | 19 | 356 | 245 | 65.7% [56.8, 73.6] (n = 245) | 59.0% [51.4, 66.1] (n = 356) | 30.2% [22.9, 38.7] (n = 245) | 14.7% [9.6, 21.8] (n = 245) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 348 | 317 | 65.0% [57.3, 71.9] (n = 317) | 60.9% [53.0, 68.3] (n = 348) | 60.6% [52.1, 68.4] (n = 317) | 13.6% [9.3, 19.3] (n = 317) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 428 | 323 | 64.4% [56.8, 71.4] (n = 323) | 58.4% [51.3, 65.2] (n = 428) | 91.3% [85.6, 94.9] (n = 323) | 36.3% [29.2, 44.0] (n = 317) | high |
| samurai_stance_master | Samurai | MODERATE | 19 | 952 | 665 | 63.5% [58.0, 68.6] (n = 665) | 45.8% [41.3, 50.4] (n = 952) | 99.2% [97.7, 99.8] (n = 665) | 16.0% [12.7, 20.1] (n = 661) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 348 | 232 | 63.4% [54.3, 71.6] (n = 232) | 60.9% [52.8, 68.4] (n = 348) | 41.8% [33.8, 50.2] (n = 232) | 8.3% [4.5, 14.6] (n = 230) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 388 | 285 | 63.2% [55.4, 70.3] (n = 285) | 57.5% [50.4, 64.3] (n = 388) | 95.1% [90.4, 97.5] (n = 285) | 21.1% [15.3, 28.3] (n = 285) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 966 | 931 | 62.5% [57.9, 66.9] (n = 931) | 49.3% [44.8, 53.8] (n = 966) | 40.7% [36.3, 45.3] (n = 931) | 7.3% [5.3, 10.1] (n = 929) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 984 | 876 | 61.6% [57.1, 66.0] (n = 876) | 58.5% [54.1, 62.8] (n = 984) | 96.6% [94.3, 98.0] (n = 876) | 16.4% [13.5, 19.9] (n = 876) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 886 | 849 | 61.2% [56.4, 65.9] (n = 849) | 48.8% [44.1, 53.4] (n = 886) | 70.3% [65.3, 74.9] (n = 849) | 18.6% [15.2, 22.6] (n = 849) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 3136 | 3003 | 60.7% [58.3, 63.1] (n = 3003) | 47.3% [45.1, 49.5] (n = 3136) | 0.0% [0.0, 0.1] (n = 3003) | 0.0% [0.0, 0.1] (n = 3003) | high |
| beast_sabertooth | Beast | MODERATE | 19 | 366 | 262 | 59.2% [51.0, 66.8] (n = 262) | 54.1% [46.8, 61.2] (n = 366) | 63.7% [54.1, 72.4] (n = 262) | 17.9% [12.6, 25.0] (n = 262) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 416 | 277 | 58.8% [50.9, 66.4] (n = 277) | 54.3% [47.5, 61.0] (n = 416) | 37.5% [30.4, 45.3] (n = 277) | 6.9% [3.8, 12.1] (n = 277) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 866 | 609 | 58.8% [53.4, 64.0] (n = 609) | 45.0% [40.6, 49.6] (n = 866) | 14.9% [11.3, 19.5] (n = 609) | 5.6% [3.5, 8.7] (n = 609) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 408 | 282 | 58.5% [50.6, 66.0] (n = 282) | 48.8% [42.0, 55.6] (n = 408) | 72.7% [63.6, 80.2] (n = 282) | 11.0% [6.9, 17.0] (n = 282) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 384 | 281 | 58.4% [50.3, 66.0] (n = 281) | 48.4% [41.0, 56.0] (n = 384) | 94.7% [89.9, 97.3] (n = 281) | 12.5% [8.1, 18.6] (n = 281) |  |
| knight_iron_charger | Knight | WEAK | 21 | 998 | 902 | 58.3% [53.6, 62.8] (n = 902) | 59.9% [55.6, 64.1] (n = 998) | 7.1% [4.8, 10.3] (n = 902) | 0.7% [0.2, 1.8] (n = 902) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 1348 | 1308 | 57.8% [53.9, 61.6] (n = 1308) | 48.2% [44.5, 52.0] (n = 1348) | 13.1% [10.5, 16.4] (n = 1308) | 1.3% [0.7, 2.4] (n = 1308) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1014 | 935 | 56.7% [52.1, 61.2] (n = 935) | 56.9% [52.5, 61.2] (n = 1014) | 13.3% [10.2, 17.0] (n = 935) | 3.0% [1.8, 5.0] (n = 935) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 792 | 619 | 56.2% [50.8, 61.5] (n = 619) | 45.2% [40.4, 50.1] (n = 792) | 69.6% [64.6, 74.2] (n = 619) | 16.0% [12.5, 20.3] (n = 619) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 2886 | 2776 | 56.1% [53.7, 58.4] (n = 2776) | 42.8% [40.5, 45.2] (n = 2886) | 0.0% [0.0, 0.1] (n = 2776) | 0.0% [0.0, 0.1] (n = 2776) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 368 | 259 | 54.8% [46.1, 63.3] (n = 259) | 48.9% [41.4, 56.5] (n = 368) | 81.1% [73.9, 86.6] (n = 259) | 14.7% [9.8, 21.4] (n = 259) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 2140 | 2045 | 54.6% [51.6, 57.6] (n = 2045) | 45.2% [42.4, 48.1] (n = 2140) | 99.6% [99.0, 99.8] (n = 2045) | 17.4% [15.3, 19.7] (n = 2045) |  |
| undead_grave_digger | Undead | WEAK | 21 | 2196 | 2018 | 54.6% [51.6, 57.5] (n = 2018) | 50.2% [47.5, 52.9] (n = 2196) | 40.0% [36.8, 43.3] (n = 2018) | 12.7% [10.8, 14.9] (n = 2018) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 238 | 187 | 54.5% [44.9, 63.8] (n = 187) | 59.2% [50.7, 67.2] (n = 238) | 41.2% [32.5, 50.4] (n = 187) | 11.2% [6.4, 19.1] (n = 187) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1034 | 958 | 54.3% [49.9, 58.6] (n = 958) | 59.0% [54.8, 63.1] (n = 1034) | 14.9% [11.9, 18.5] (n = 958) | 3.9% [2.5, 6.0] (n = 958) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 378 | 344 | 54.1% [46.8, 61.2] (n = 344) | 58.2% [51.1, 65.0] (n = 378) | 98.8% [95.9, 99.7] (n = 344) | 7.0% [4.1, 11.6] (n = 344) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 1010 | 964 | 53.8% [49.7, 57.9] (n = 964) | 50.4% [46.1, 54.6] (n = 1010) | 58.1% [53.2, 62.8] (n = 964) | 12.8% [10.0, 16.2] (n = 964) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 398 | 260 | 53.5% [45.2, 61.5] (n = 260) | 54.0% [47.0, 60.9] (n = 398) | 13.8% [8.8, 21.2] (n = 260) | 2.3% [0.8, 6.5] (n = 260) |  |
| beast_wild_boar | Beast | WEAK | 21 | 932 | 878 | 53.1% [48.4, 57.7] (n = 878) | 49.8% [45.1, 54.4] (n = 932) | 20.7% [16.6, 25.6] (n = 878) | 9.1% [6.6, 12.4] (n = 878) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 402 | 297 | 52.5% [45.1, 59.8] (n = 297) | 53.2% [46.5, 59.9] (n = 402) | 97.3% [93.3, 98.9] (n = 297) | 17.5% [12.8, 23.5] (n = 297) |  |
| undead_wraith | Undead | MODERATE | 19 | 854 | 623 | 52.2% [46.9, 57.4] (n = 623) | 52.2% [47.7, 56.8] (n = 854) | 53.3% [48.1, 58.4] (n = 623) | 12.2% [9.2, 15.9] (n = 623) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 1484 | 1445 | 51.7% [48.3, 55.1] (n = 1445) | 46.8% [43.2, 50.4] (n = 1484) | 4.4% [3.1, 6.1] (n = 1445) | 0.6% [0.2, 1.4] (n = 1445) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 350 | 216 | 50.9% [42.1, 59.7] (n = 216) | 57.4% [50.6, 64.0] (n = 350) | 32.9% [24.6, 42.4] (n = 216) | 3.7% [1.5, 9.1] (n = 216) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 1452 | 1395 | 50.7% [47.0, 54.3] (n = 1395) | 47.0% [43.6, 50.5] (n = 1452) | 16.6% [13.8, 19.7] (n = 1395) | 1.5% [0.9, 2.6] (n = 1395) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 108 | 77 | 49.4% [34.2, 64.6] (n = 77) | 42.6% [30.4, 55.8] (n = 108) | 100.0% [95.2, 100.0] (n = 77) | 10.4% [4.1, 23.9] (n = 77) |  |
| demon_night_terror | Demon | MODERATE | 19 | 878 | 629 | 49.0% [43.7, 54.3] (n = 629) | 44.6% [40.0, 49.4] (n = 878) | 37.0% [31.9, 42.5] (n = 629) | 12.1% [9.0, 16.0] (n = 629) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1022 | 956 | 49.0% [44.4, 53.5] (n = 956) | 55.1% [50.9, 59.2] (n = 1022) | 41.3% [36.8, 46.0] (n = 956) | 13.4% [10.8, 16.5] (n = 956) |  |
| undead_ghoul | Undead | MODERATE | 19 | 948 | 778 | 48.5% [43.9, 53.1] (n = 778) | 55.0% [50.6, 59.2] (n = 948) | 99.7% [98.6, 100.0] (n = 778) | 17.0% [13.7, 20.8] (n = 778) |  |
| beast_den_mother | Beast | MODERATE | 20 | 602 | 476 | 48.1% [42.0, 54.2] (n = 476) | 50.3% [44.7, 56.0] (n = 602) | 65.1% [57.9, 71.7] (n = 476) | 9.3% [6.3, 13.4] (n = 474) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 388 | 285 | 48.1% [40.4, 55.8] (n = 285) | 48.5% [41.7, 55.3] (n = 388) | 37.2% [29.9, 45.1] (n = 285) | 9.8% [6.1, 15.5] (n = 285) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 1064 | 949 | 47.9% [43.5, 52.4] (n = 949) | 54.2% [50.0, 58.4] (n = 1064) | 99.6% [98.5, 99.9] (n = 949) | 10.7% [8.4, 13.7] (n = 949) |  |
| mage_star_sage | Mage | MODERATE | 20 | 614 | 489 | 47.9% [41.6, 54.2] (n = 489) | 51.3% [45.6, 57.0] (n = 614) | 60.5% [54.9, 65.9] (n = 489) | 16.8% [12.7, 21.8] (n = 489) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 218 | 174 | 47.7% [37.5, 58.1] (n = 174) | 48.2% [39.2, 57.2] (n = 218) | 36.2% [26.8, 46.8] (n = 174) | 6.3% [3.0, 13.0] (n = 174) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 322 | 191 | 47.1% [37.8, 56.7] (n = 191) | 48.8% [41.6, 56.0] (n = 322) | 69.1% [59.3, 77.5] (n = 191) | 16.2% [10.2, 24.9] (n = 191) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 988 | 884 | 46.3% [41.6, 51.0] (n = 884) | 48.8% [44.3, 53.3] (n = 988) | 57.9% [53.2, 62.5] (n = 884) | 12.1% [9.5, 15.3] (n = 884) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1014 | 983 | 45.9% [41.3, 50.5] (n = 983) | 53.2% [48.9, 57.4] (n = 1014) | 32.6% [28.1, 37.4] (n = 983) | 8.9% [6.6, 11.8] (n = 983) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 634 | 480 | 45.8% [39.3, 52.5] (n = 480) | 52.7% [46.8, 58.4] (n = 634) | 60.4% [53.5, 67.0] (n = 480) | 7.5% [4.9, 11.3] (n = 480) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 598 | 414 | 45.7% [39.0, 52.5] (n = 414) | 45.3% [39.7, 51.1] (n = 598) | 94.2% [90.1, 96.7] (n = 414) | 18.6% [13.9, 24.4] (n = 414) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 982 | 775 | 45.3% [40.3, 50.4] (n = 775) | 52.0% [47.4, 56.6] (n = 982) | 56.0% [51.0, 60.9] (n = 775) | 8.3% [5.9, 11.4] (n = 775) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 422 | 284 | 44.4% [36.3, 52.8] (n = 284) | 49.3% [42.6, 56.0] (n = 422) | 75.7% [68.7, 81.6] (n = 284) | 14.8% [9.6, 22.0] (n = 284) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 1092 | 1008 | 44.1% [39.9, 48.5] (n = 1008) | 49.9% [45.9, 53.9] (n = 1092) | 15.0% [12.2, 18.3] (n = 1008) | 3.5% [2.2, 5.4] (n = 1008) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 608 | 478 | 43.7% [37.8, 49.8] (n = 478) | 51.8% [46.3, 57.2] (n = 608) | 6.3% [3.9, 10.0] (n = 478) | 2.5% [1.2, 5.3] (n = 478) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 418 | 318 | 43.4% [35.8, 51.3] (n = 318) | 47.1% [40.1, 54.2] (n = 418) | 46.2% [38.5, 54.1] (n = 318) | 6.6% [3.7, 11.4] (n = 318) |  |
| beast_silverback | Beast | MODERATE | 20 | 644 | 521 | 43.4% [37.9, 49.1] (n = 521) | 46.6% [41.3, 51.9] (n = 644) | 36.5% [30.9, 42.4] (n = 521) | 7.1% [4.6, 10.7] (n = 521) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 1308 | 1255 | 43.2% [39.3, 47.2] (n = 1255) | 45.1% [41.4, 48.8] (n = 1308) | 16.4% [13.4, 20.0] (n = 1255) | 1.2% [0.6, 2.4] (n = 1255) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 1086 | 964 | 43.2% [38.9, 47.5] (n = 964) | 53.1% [49.0, 57.3] (n = 1086) | 23.2% [19.4, 27.6] (n = 964) | 2.8% [1.7, 4.5] (n = 964) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 394 | 262 | 42.4% [34.2, 50.9] (n = 262) | 54.8% [47.8, 61.7] (n = 394) | 93.1% [87.6, 96.3] (n = 262) | 11.8% [7.4, 18.3] (n = 262) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 582 | 438 | 42.2% [35.9, 48.8] (n = 438) | 49.3% [43.2, 55.4] (n = 582) | 56.6% [49.5, 63.5] (n = 438) | 11.6% [8.0, 16.7] (n = 438) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 406 | 304 | 41.4% [34.0, 49.3] (n = 304) | 43.3% [36.9, 50.1] (n = 406) | 73.0% [65.3, 79.5] (n = 304) | 10.2% [6.1, 16.7] (n = 304) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 660 | 543 | 41.4% [36.2, 46.9] (n = 543) | 47.1% [41.7, 52.6] (n = 660) | 47.9% [41.6, 54.3] (n = 543) | 8.1% [5.5, 11.8] (n = 543) |  |
| undead_bone_archer | Undead | WEAK | 21 | 916 | 827 | 40.9% [36.5, 45.4] (n = 827) | 50.7% [46.0, 55.3] (n = 916) | 60.1% [54.9, 65.1] (n = 827) | 14.8% [11.7, 18.4] (n = 827) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 1022 | 921 | 40.7% [36.7, 44.9] (n = 921) | 45.8% [41.4, 50.3] (n = 1022) | 37.4% [33.4, 41.4] (n = 921) | 8.4% [6.1, 11.3] (n = 921) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 850 | 646 | 40.4% [35.3, 45.8] (n = 646) | 40.4% [36.0, 44.9] (n = 850) | 18.9% [15.1, 23.4] (n = 646) | 3.1% [1.6, 5.9] (n = 646) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1510 | 1122 | 40.1% [36.1, 44.3] (n = 1122) | 46.3% [42.9, 49.7] (n = 1510) | 31.6% [27.9, 35.7] (n = 1122) | 9.4% [7.4, 12.0] (n = 1122) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 622 | 409 | 40.1% [33.4, 47.2] (n = 409) | 42.6% [37.4, 47.9] (n = 622) | 0.0% [0.0, 0.9] (n = 409) | 0.0% [0.0, 0.9] (n = 409) |  |
| undead_restless_shade | Undead | WEAK | 21 | 940 | 860 | 39.9% [35.2, 44.7] (n = 860) | 51.6% [47.0, 56.1] (n = 940) | 81.2% [76.5, 85.1] (n = 860) | 8.7% [6.2, 12.0] (n = 860) | low |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 902 | 832 | 39.8% [35.3, 44.5] (n = 832) | 45.6% [41.0, 50.2] (n = 902) | 41.3% [36.8, 46.0] (n = 832) | 5.5% [3.7, 8.1] (n = 832) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 134 | 90 | 38.9% [26.2, 53.3] (n = 90) | 50.7% [38.7, 62.7] (n = 134) | 100.0% [95.9, 100.0] (n = 90) | 14.4% [7.1, 27.1] (n = 90) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 904 | 764 | 37.4% [32.8, 42.3] (n = 764) | 48.7% [44.0, 53.3] (n = 904) | 40.4% [35.5, 45.5] (n = 764) | 5.6% [3.7, 8.5] (n = 764) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 442 | 292 | 37.0% [29.5, 45.1] (n = 292) | 47.5% [40.7, 54.4] (n = 442) | 99.3% [96.2, 99.9] (n = 292) | 13.0% [8.7, 19.1] (n = 292) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 794 | 628 | 36.8% [31.8, 42.1] (n = 628) | 45.1% [40.4, 49.9] (n = 794) | 99.8% [99.1, 100.0] (n = 628) | 17.0% [13.3, 21.5] (n = 628) | low |
| beast_dire_jackal | Beast | WEAK | 21 | 2200 | 2002 | 36.7% [33.8, 39.7] (n = 2002) | 44.4% [41.7, 47.2] (n = 2200) | 44.8% [41.8, 47.7] (n = 2002) | 8.2% [6.7, 10.0] (n = 2002) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 448 | 313 | 36.1% [29.0, 43.8] (n = 313) | 44.4% [37.6, 51.4] (n = 448) | 99.4% [96.5, 99.9] (n = 313) | 7.3% [4.4, 12.1] (n = 313) | low |
| mage_battle_mage | Mage | WEAK | 21 | 1042 | 935 | 35.8% [31.7, 40.2] (n = 935) | 44.3% [40.0, 48.7] (n = 1042) | 15.9% [12.8, 19.6] (n = 935) | 1.9% [1.0, 3.6] (n = 935) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 836 | 576 | 35.6% [30.4, 41.1] (n = 576) | 40.6% [36.0, 45.3] (n = 836) | 97.9% [95.6, 99.0] (n = 576) | 14.2% [10.8, 18.5] (n = 576) | low |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1038 | 935 | 35.0% [30.9, 39.2] (n = 935) | 50.9% [46.5, 55.2] (n = 1038) | 13.0% [10.3, 16.4] (n = 935) | 1.1% [0.5, 2.4] (n = 935) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 400 | 331 | 34.7% [28.0, 42.2] (n = 331) | 42.0% [35.4, 48.9] (n = 400) | 26.9% [20.4, 34.6] (n = 331) | 1.2% [0.3, 4.3] (n = 331) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 412 | 259 | 34.4% [27.0, 42.5] (n = 259) | 41.0% [35.0, 47.3] (n = 412) | 100.0% [98.5, 100.0] (n = 259) | 12.5% [8.0, 19.2] (n = 255) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 1044 | 935 | 34.1% [30.1, 38.4] (n = 935) | 47.6% [43.5, 51.7] (n = 1044) | 14.3% [11.5, 17.7] (n = 935) | 3.4% [2.1, 5.5] (n = 935) | low |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 2238 | 2048 | 32.2% [29.4, 35.1] (n = 2048) | 43.2% [40.5, 45.9] (n = 2238) | 91.8% [89.9, 93.4] (n = 2048) | 11.9% [10.1, 13.9] (n = 2048) | low |
| mage_ley_walker | Mage | WEAK | 21 | 1000 | 905 | 27.8% [24.0, 32.1] (n = 905) | 43.5% [39.4, 47.7] (n = 1000) | 43.4% [38.5, 48.5] (n = 905) | 5.2% [3.5, 7.6] (n = 905) | low |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 2092 | 1752 | 25.6% [22.8, 28.5] (n = 1752) | 44.3% [41.4, 47.2] (n = 2092) | 36.0% [32.9, 39.2] (n = 1752) | 3.4% [2.4, 4.8] (n = 1752) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 352 | 230 | 22.6% [16.2, 30.7] (n = 230) | 44.3% [37.0, 51.9] (n = 352) | 31.3% [23.4, 40.4] (n = 230) | 2.2% [0.8, 5.7] (n = 226) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2620 | 72.7% [70.2, 75.0] (n = 2620) | 28.0% [25.7, 30.4] (n = 2620) |
| beast-feral-rage | Beast | 99 | 98.0% [89.4, 99.6] (n = 99) | 17.2% [9.5, 29.1] (n = 99) |
| beast-pack-call | Beast | 106 | 100.0% [96.5, 100.0] (n = 106) | 5.7% [2.1, 14.1] (n = 106) |
| beast-savage-bite | Beast | 114 | 93.9% [85.1, 97.6] (n = 114) | 5.3% [1.8, 14.4] (n = 114) |
| demon-blood-pact | Demon | 107 | 87.9% [76.8, 94.0] (n = 107) | 10.3% [4.7, 21.0] (n = 107) |
| demon-damnation | Demon | 105 | 84.8% [72.6, 92.1] (n = 105) | 7.6% [3.0, 18.1] (n = 105) |
| demon-hex-of-ruin | Demon | 134 | 88.1% [78.9, 93.6] (n = 134) | 21.6% [13.6, 32.6] (n = 134) |
| flame-blade | universal | 5496 | 78.1% [76.5, 79.7] (n = 5496) | 32.7% [31.1, 34.3] (n = 5496) |
| iron-fortress | universal | 4953 | 68.7% [66.9, 70.5] (n = 4953) | 27.6% [25.9, 29.3] (n = 4953) |
| knight-aegis | Knight | 92 | 89.1% [77.0, 95.3] (n = 92) | 6.5% [2.2, 17.5] (n = 92) |
| knight-hold-the-line | Knight | 86 | 90.7% [78.3, 96.3] (n = 86) | 6.0% [2.0, 16.2] (n = 84) |
| knight-rally-banner | Knight | 90 | 100.0% [95.9, 100.0] (n = 90) | 13.3% [5.7, 28.0] (n = 90) |
| lightning-dash | universal | 2437 | 73.6% [71.1, 76.0] (n = 2437) | 27.3% [24.9, 29.8] (n = 2437) |
| mage-arcane-surge | Mage | 117 | 90.6% [81.0, 95.6] (n = 117) | 17.9% [10.3, 29.5] (n = 117) |
| mage-counterspell | Mage | 125 | 89.6% [79.9, 94.9] (n = 125) | 15.2% [8.4, 25.9] (n = 125) |
| mage-transmutation | Mage | 105 | 70.5% [56.9, 81.2] (n = 105) | 12.4% [6.3, 23.0] (n = 105) |
| mirror-curse | universal | 2449 | 61.2% [58.6, 63.9] (n = 2449) | 22.0% [19.8, 24.3] (n = 2449) |
| ninja-assassins-mark | Ninja | 106 | 94.3% [84.6, 98.1] (n = 106) | 11.3% [5.3, 22.6] (n = 106) |
| ninja-shadow-feint | Ninja | 112 | 87.5% [76.6, 93.7] (n = 112) | 26.8% [17.3, 39.0] (n = 112) |
| ninja-smoke-screen | Ninja | 92 | 93.5% [82.5, 97.8] (n = 92) | 13.0% [6.1, 25.7] (n = 92) |
| pirate-broadside | Pirate | 144 | 91.7% [83.2, 96.1] (n = 144) | 11.1% [5.8, 20.2] (n = 144) |
| pirate-plunder | Pirate | 134 | 90.3% [81.4, 95.2] (n = 134) | 11.2% [5.8, 20.4] (n = 134) |
| pirate-victory-rum | Pirate | 132 | 93.9% [85.5, 97.6] (n = 132) | 20.5% [12.4, 31.8] (n = 132) |
| samurai-focused-strike | Samurai | 126 | 88.9% [77.9, 94.8] (n = 126) | 6.3% [2.5, 15.1] (n = 126) |
| samurai-perfect-parry | Samurai | 132 | 98.5% [91.9, 99.7] (n = 132) | 15.9% [9.0, 26.5] (n = 132) |
| samurai-unwavering-blade | Samurai | 99 | 100.0% [96.3, 100.0] (n = 99) | 16.2% [8.5, 28.6] (n = 99) |
| spell-shield | universal | 2459 | 50.8% [48.1, 53.4] (n = 2459) | 5.1% [4.0, 6.5] (n = 2451) |
| time-snare | universal | 2394 | 71.6% [69.1, 74.1] (n = 2394) | 26.9% [24.4, 29.4] (n = 2394) |
| undead-deathless | Undead | 113 | 81.4% [70.0, 89.1] (n = 113) | 4.4% [1.5, 12.5] (n = 113) |
| undead-grave-chill | Undead | 136 | 93.4% [85.5, 97.1] (n = 136) | 11.0% [5.6, 20.6] (n = 136) |
| undead-raise-the-fallen | Undead | 136 | 96.3% [89.5, 98.8] (n = 136) | 16.2% [9.7, 25.8] (n = 136) |
| weakening-curse | universal | 2516 | 77.1% [74.7, 79.3] (n = 2516) | 28.4% [26.0, 30.9] (n = 2516) |

