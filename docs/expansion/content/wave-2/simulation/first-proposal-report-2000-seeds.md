# Contract-v3 simulation report: E5 Wave 2 proposal (dev-e5-wave2, 90bf6b3f2925)

> **Proposed Wave 2 content (provisional, not approved) beside the approved Wave 1 content. Bot strategies play complete Quick Duels; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave2` (content hash `90bf6b3f2925…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 2 archetypes (ready, duo, pair-duo, quad, random) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 24.1% [22.9, 25.4] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 12.5% [11.5, 13.5] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 33.3% [32.0, 34.6] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16435 |
| Duels per set | 3: 1049 (26.2%); 4: 1467 (36.7%); 5: 1484 (37.1%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.2] (n = 16435) |
| Initial marker holder wins the set | 50.5% [50.2, 50.9] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.5, 50.8] (n = 16435) |
| Tie-breaks | FINAL_SPEED: 730 (4.4%); NONE: 15520 (94.4%); PRIORITY_MARKER: 185 (1.1%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 5578 | 4634 | 46.2% [44.3, 48.1] (n = 4634) |
| Demon | 18322 | 6086 | 4996 | 50.3% [48.5, 52.0] (n = 4996) |
| Knight | 12002 | 4058 | 3313 | 51.6% [49.4, 53.9] (n = 3313) |
| Mage | 11846 | 3740 | 3061 | 44.2% [41.8, 46.6] (n = 3061) |
| Ninja | 12770 | 4292 | 3513 | 54.5% [52.3, 56.7] (n = 3513) |
| Pirate | 12482 | 4244 | 3497 | 53.7% [51.5, 55.9] (n = 3497) |
| Samurai | 18448 | 6056 | 4935 | 48.1% [46.3, 49.9] (n = 4935) |
| Undead | 17424 | 5946 | 4921 | 51.9% [50.1, 53.7] (n = 4921) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 360 | 23.9% [18.5, 30.3] (n = 360) |
| 2+1+1+1 | 1854 | 30.0% [27.5, 32.6] (n = 1854) |
| 2+2+1 | 1370 | 41.0% [37.8, 44.3] (n = 1370) |
| 3+1+1 | 810 | 49.9% [45.3, 54.5] (n = 810) |
| 3+2 | 2512 | 64.8% [62.6, 67.0] (n = 2512) |
| 4+1 | 996 | 68.1% [64.2, 71.7] (n = 996) |
| 5 | 98 | 87.8% [75.8, 94.3] (n = 98) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4118 |
| partnership qualifies | 1544 |
| two factions with two fighters, not partners | 2338 |

| Deck archetype | Set win rate |
|---|---|
| duo | 77.4% [74.7, 79.8] (n = 1604) |
| pair-duo | 56.8% [53.9, 59.8] (n = 1638) |
| quad | 41.2% [38.3, 44.3] (n = 1610) |
| random | 31.9% [29.1, 34.8] (n = 1594) |
| ready | 42.2% [39.2, 45.3] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32870 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11661 | 35.5% | 11574 | 0 | 87 | 48.3% [47.3, 49.3] (n = 11661) |
| tier II | 11514 | 35.0% | 11514 | 0 | 0 | 62.6% [61.6, 63.5] (n = 11514) |
| tier III | 374 | 1.1% | 374 | 0 | 0 | 74.9% [68.1, 80.6] (n = 374) |
| partnership | 5929 | 18.0% | 5910 | 0 | 19 | 63.6% [62.1, 65.1] (n = 5929) |
| pair same-faction | 5781 | 17.6% | 5773 | 0 | 8 | 61.7% [60.2, 63.2] (n = 5781) |
| pair cross-faction | 5532 | 16.8% | 5504 | 0 | 28 | 56.6% [55.0, 58.2] (n = 5532) |
| chain 1-faction | 1753 | 5.3% | 1753 | 0 | 0 | 71.9% [69.0, 74.6] (n = 1753) |
| chain 2-faction | 282 | 0.9% | 282 | 0 | 0 | 72.0% [64.2, 78.7] (n = 282) |
| chain 3-faction | 118 | 0.4% | 118 | 0 | 0 | 54.2% [41.8, 66.2] (n = 118) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11313 / 2153 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 325 (15.1%); pair same-faction: 1753 (81.4%) |
| Most selected synergies | samurai-dojo-i (1958), undead-horde-i (1851), demon-legion-i (1809), beast-wild-pack-i (1687), demon-legion-ii (1665), undead-horde-ii (1602), samurai-dojo-ii (1519), beast-wild-pack-ii (1473) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7174 (21.8%); 1: 12726 (38.7%); 2: 8692 (26.4%); 3: 4278 (13.0%) |
| Duel win rate with 0 synergies | 33.2% [31.9, 34.6] (n = 7174) |
| Duel win rate with 1 synergies | 45.9% [44.9, 46.8] (n = 12726) |
| Duel win rate with 2 synergies | 61.8% [60.5, 63.0] (n = 8692) |
| Duel win rate with 3 synergies | 66.5% [64.6, 68.3] (n = 4278) |
| Applied effects on a fighter | mean 3.12, sd 1.63 |
| Own sources with an applied effect | mean 2.13, sd 1.19 |
| Own synergies decided the duel (winner flips without them) | 20.7% [20.1, 21.4] (n = 25696) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 42; magic card: 16; own ability: 42; own magic: 16 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 544 (3.3%); no counter: 5599 (34.1%); one side's counter bonus applied: 10292 (62.6%) |
| The sole counter bonus wins the duel | 72.8% [71.6, 74.0] (n = 10292) |
| Counter cycle | normal: 16435 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 31.3% [30.9, 31.8] (n = 32870) |
| Side with magic wins | 62.2% [61.2, 63.3] (n = 10304) |
| Own magic decided the duel | 19.2% [18.2, 20.3] (n = 10288) |
| Suppressed committed magic | armor-shatter: 28; beast-feral-rage: 10; beast-pack-call: 2; beast-savage-bite: 4; demon-blood-pact: 4; demon-damnation: 2; demon-hex-of-ruin: 10; flame-blade: 22; iron-fortress: 24; knight-aegis: 2; knight-hold-the-line: 4; lightning-dash: 22; mage-arcane-surge: 2; mage-transmutation: 6; mirror-curse: 24; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 8; pirate-broadside: 6; pirate-plunder: 2; pirate-victory-rum: 4; samurai-focused-strike: 4; samurai-perfect-parry: 4; samurai-unwavering-blade: 2; spell-shield: 38; time-snare: 22; undead-deathless: 2; undead-grave-chill: 2; undead-raise-the-fallen: 10; weakening-curse: 29 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 985 | 60.6% [56.3, 64.8] (n = 985) |
| beast-feral-rage | 274 | 60.6% [52.1, 68.5] (n = 274) |
| beast-pack-call | 106 | 67.0% [53.7, 78.0] (n = 106) |
| beast-savage-bite | 122 | 71.3% [59.1, 81.0] (n = 122) |
| demon-blood-pact | 153 | 62.7% [51.9, 72.5] (n = 153) |
| demon-damnation | 151 | 71.5% [60.5, 80.4] (n = 151) |
| demon-hex-of-ruin | 250 | 72.0% [63.7, 79.0] (n = 250) |
| flame-blade | 989 | 63.3% [59.1, 67.3] (n = 989) |
| iron-fortress | 1013 | 68.4% [64.4, 72.1] (n = 1013) |
| knight-aegis | 123 | 62.6% [50.1, 73.6] (n = 123) |
| knight-hold-the-line | 126 | 73.0% [60.9, 82.5] (n = 126) |
| knight-rally-banner | 136 | 73.5% [62.2, 82.4] (n = 136) |
| lightning-dash | 716 | 68.4% [63.6, 72.9] (n = 716) |
| mage-arcane-surge | 98 | 65.3% [51.6, 76.9] (n = 98) |
| mage-counterspell | 106 | 42.5% [30.2, 55.7] (n = 106) |
| mage-transmutation | 109 | 66.1% [53.1, 77.0] (n = 109) |
| mirror-curse | 728 | 48.2% [43.2, 53.3] (n = 728) |
| ninja-assassins-mark | 121 | 66.9% [54.4, 77.5] (n = 121) |
| ninja-shadow-feint | 152 | 65.1% [54.0, 74.8] (n = 152) |
| ninja-smoke-screen | 115 | 73.9% [61.3, 83.5] (n = 115) |
| pirate-broadside | 148 | 65.5% [54.4, 75.2] (n = 148) |
| pirate-plunder | 102 | 81.4% [68.8, 89.6] (n = 102) |
| pirate-victory-rum | 136 | 67.6% [55.8, 77.6] (n = 136) |
| samurai-focused-strike | 120 | 57.5% [45.0, 69.1] (n = 120) |
| samurai-perfect-parry | 255 | 45.1% [36.8, 53.7] (n = 255) |
| samurai-unwavering-blade | 111 | 64.9% [51.9, 76.0] (n = 111) |
| spell-shield | 1027 | 49.0% [44.8, 53.2] (n = 1027) |
| time-snare | 648 | 66.8% [61.6, 71.7] (n = 648) |
| undead-deathless | 144 | 63.9% [52.4, 74.0] (n = 144) |
| undead-grave-chill | 134 | 64.9% [53.1, 75.2] (n = 134) |
| undead-raise-the-fallen | 261 | 62.8% [54.4, 70.6] (n = 261) |
| weakening-curse | 645 | 65.7% [60.6, 70.6] (n = 645) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3117 (19.0%); chaotic-battlefield: 3412 (20.8%); heavy-fog: 3319 (20.2%); knights-kingdom: 3255 (19.8%); wind-festival: 3332 (20.3%) |
| Chosen by the previous loser | blood-moon: 2351; chaotic-battlefield: 2606; heavy-fog: 2473; knights-kingdom: 2487; wind-festival: 2518 |
| The chooser wins the duel | 48.5% [47.3, 49.8] (n = 12435) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 32.47, sd 5.36; max 67 |
| Loser's power | mean 26.67, sd 4.67 |
| Margin | mean 5.80, sd 4.49; max 33 |
| Final power quantiles (10/25/50/75/90%) | 22 / 26 / 29 / 33 / 37 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 61.6% [60.4, 62.7] (n = 10124) |
| strength MODERATE | 47.0% [46.1, 47.9] (n = 13129) |
| strength STRONG | 44.3% [42.7, 45.8] (n = 6011) |
| strength EXCEPTIONAL | 37.9% [35.9, 40.1] (n = 3606) |
| stat total 15 | 37.4% [34.8, 40.1] (n = 2242) |
| stat total 16 | 38.8% [35.3, 42.4] (n = 1364) |
| stat total 17 | 44.2% [40.6, 47.7] (n = 1377) |
| stat total 18 | 44.3% [42.4, 46.1] (n = 4634) |
| stat total 19 | 45.9% [44.8, 47.0] (n = 10389) |
| stat total 20 | 51.1% [48.5, 53.6] (n = 2740) |
| stat total 21 | 60.8% [59.5, 62.1] (n = 8162) |
| stat total 22 | 64.8% [61.9, 67.5] (n = 1962) |
| submitted stance ATTACK | 56.4% [55.4, 57.5] (n = 10831) |
| submitted stance DEFENSE | 48.1% [47.1, 49.2] (n = 11159) |
| submitted stance SPEED | 45.5% [44.4, 46.6] (n = 10880) |
| Own ability decisive (all fighters) | 11.0% [10.6, 11.4] (n = 32828) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 310 | 269 | 74.3% [66.2, 81.1] (n = 269) | 59.0% [51.3, 66.3] (n = 310) | 91.8% [85.9, 95.4] (n = 269) | 14.5% [9.6, 21.4] (n = 269) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 258 | 193 | 72.0% [62.4, 80.0] (n = 193) | 66.3% [57.8, 73.8] (n = 258) | 32.6% [24.1, 42.5] (n = 193) | 3.1% [1.1, 8.7] (n = 193) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 288 | 222 | 71.6% [62.5, 79.3] (n = 222) | 56.3% [48.2, 64.0] (n = 288) | 31.1% [23.2, 40.2] (n = 222) | 5.4% [2.5, 11.3] (n = 222) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 326 | 272 | 69.9% [61.9, 76.8] (n = 272) | 55.5% [48.2, 62.6] (n = 326) | 22.4% [16.3, 30.0] (n = 272) | 1.5% [0.4, 5.2] (n = 272) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 318 | 258 | 69.4% [61.0, 76.6] (n = 258) | 55.0% [47.4, 62.4] (n = 318) | 30.2% [23.0, 38.5] (n = 258) | 9.3% [5.5, 15.4] (n = 258) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 264 | 69.3% [61.4, 76.3] (n = 264) | 60.8% [53.3, 67.8] (n = 306) | 28.8% [21.8, 37.0] (n = 264) | 5.7% [2.9, 10.9] (n = 264) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 314 | 247 | 69.2% [60.7, 76.7] (n = 247) | 64.0% [56.5, 70.9] (n = 314) | 28.3% [21.2, 36.7] (n = 247) | 8.1% [4.5, 14.3] (n = 247) | high |
| undead_restless_shade | Undead | WEAK | 21 | 268 | 229 | 69.0% [60.1, 76.6] (n = 229) | 51.5% [43.2, 59.7] (n = 268) | 72.1% [63.2, 79.4] (n = 229) | 17.0% [11.4, 24.7] (n = 229) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 284 | 222 | 67.6% [58.4, 75.5] (n = 222) | 57.7% [49.9, 65.2] (n = 284) | 28.4% [20.8, 37.4] (n = 222) | 7.2% [3.8, 13.3] (n = 222) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 250 | 201 | 66.2% [56.5, 74.7] (n = 201) | 55.2% [46.6, 63.5] (n = 250) | 34.3% [25.8, 44.0] (n = 201) | 5.0% [2.1, 11.1] (n = 201) | high |
| ninja_venom_needle | Ninja | MODERATE | 19 | 308 | 251 | 66.1% [57.7, 73.7] (n = 251) | 63.3% [55.8, 70.2] (n = 308) | 87.3% [80.3, 92.0] (n = 251) | 13.1% [8.5, 19.8] (n = 251) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 262 | 218 | 65.6% [56.1, 74.0] (n = 218) | 50.4% [42.1, 58.7] (n = 262) | 35.8% [27.3, 45.2] (n = 218) | 8.3% [4.4, 15.0] (n = 218) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 228 | 184 | 64.1% [54.1, 73.1] (n = 184) | 46.9% [38.1, 55.9] (n = 228) | 39.1% [29.8, 49.3] (n = 184) | 4.9% [2.1, 11.1] (n = 184) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 270 | 204 | 63.7% [54.2, 72.3] (n = 204) | 62.2% [54.0, 69.8] (n = 270) | 99.0% [94.7, 99.8] (n = 204) | 41.2% [32.3, 50.6] (n = 204) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 258 | 198 | 63.6% [54.0, 72.3] (n = 198) | 55.0% [46.6, 63.2] (n = 258) | 41.4% [32.2, 51.2] (n = 198) | 6.1% [2.9, 12.2] (n = 198) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 252 | 220 | 63.6% [54.4, 72.0] (n = 220) | 54.4% [45.8, 62.6] (n = 252) | 25.5% [18.2, 34.4] (n = 220) | 3.6% [1.4, 9.0] (n = 220) |  |
| demon_soul_taker | Demon | STRONG | 18 | 340 | 277 | 63.5% [55.6, 70.8] (n = 277) | 54.7% [47.6, 61.7] (n = 340) | 96.4% [91.9, 98.4] (n = 277) | 28.2% [21.6, 35.8] (n = 277) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 284 | 236 | 63.1% [54.6, 70.9] (n = 236) | 54.9% [47.1, 62.5] (n = 284) | 40.3% [31.9, 49.2] (n = 236) | 4.2% [1.9, 9.2] (n = 236) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 306 | 241 | 63.1% [54.3, 71.1] (n = 241) | 54.9% [47.1, 62.4] (n = 306) | 27.8% [20.5, 36.6] (n = 241) | 2.9% [1.1, 7.4] (n = 241) |  |
| mage_ley_walker | Mage | WEAK | 21 | 242 | 181 | 63.0% [52.8, 72.2] (n = 181) | 52.9% [44.4, 61.2] (n = 242) | 42.5% [33.1, 52.5] (n = 181) | 5.5% [2.4, 12.3] (n = 181) |  |
| undead_grave_digger | Undead | WEAK | 21 | 626 | 498 | 62.9% [56.8, 68.6] (n = 498) | 51.9% [46.6, 57.2] (n = 626) | 42.4% [36.5, 48.5] (n = 498) | 8.8% [5.9, 12.9] (n = 498) | high |
| beast_wild_boar | Beast | WEAK | 21 | 246 | 201 | 62.2% [52.4, 71.0] (n = 201) | 54.5% [45.7, 62.9] (n = 246) | 16.4% [10.5, 24.8] (n = 201) | 7.0% [3.4, 13.7] (n = 201) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 260 | 216 | 62.0% [52.7, 70.5] (n = 216) | 58.5% [50.1, 66.3] (n = 260) | 29.6% [21.7, 39.1] (n = 216) | 2.8% [0.9, 7.9] (n = 216) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 232 | 191 | 61.8% [51.8, 70.8] (n = 191) | 60.3% [51.5, 68.6] (n = 232) | 11.5% [6.6, 19.5] (n = 191) | 2.1% [0.6, 7.3] (n = 191) |  |
| undead_bone_archer | Undead | WEAK | 21 | 252 | 208 | 61.5% [52.1, 70.2] (n = 208) | 59.1% [50.6, 67.2] (n = 252) | 53.4% [43.9, 62.6] (n = 208) | 9.6% [5.4, 16.6] (n = 208) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 600 | 510 | 61.2% [55.2, 66.8] (n = 510) | 44.5% [39.2, 49.9] (n = 600) | 20.0% [15.6, 25.3] (n = 510) | 1.2% [0.4, 3.4] (n = 510) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 670 | 545 | 60.7% [54.9, 66.3] (n = 545) | 49.9% [44.8, 54.9] (n = 670) | 16.9% [12.9, 21.8] (n = 545) | 2.4% [1.2, 4.8] (n = 545) |  |
| undead_banshee | Undead | STRONG | 18 | 706 | 587 | 60.5% [54.9, 65.8] (n = 587) | 50.0% [45.1, 54.9] (n = 706) | 93.9% [90.5, 96.1] (n = 587) | 32.0% [27.1, 37.3] (n = 587) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 262 | 212 | 60.4% [51.1, 68.9] (n = 212) | 55.7% [47.4, 63.8] (n = 262) | 19.3% [13.0, 27.8] (n = 212) | 7.1% [3.6, 13.5] (n = 212) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 270 | 228 | 60.1% [51.0, 68.6] (n = 228) | 51.9% [43.6, 60.0] (n = 270) | 99.1% [95.2, 99.8] (n = 228) | 32.9% [25.0, 41.9] (n = 228) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 240 | 199 | 59.8% [50.0, 68.9] (n = 199) | 54.2% [45.3, 62.7] (n = 240) | 56.8% [47.0, 66.0] (n = 199) | 15.6% [9.8, 23.9] (n = 199) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 226 | 186 | 59.7% [49.7, 69.0] (n = 186) | 49.1% [40.3, 58.0] (n = 226) | 34.9% [26.0, 45.1] (n = 186) | 13.4% [8.0, 21.7] (n = 186) |  |
| mage_star_sage | Mage | MODERATE | 20 | 228 | 200 | 59.5% [50.1, 68.3] (n = 200) | 60.5% [51.8, 68.7] (n = 228) | 34.0% [25.5, 43.7] (n = 200) | 6.0% [2.9, 12.1] (n = 200) |  |
| mage_battle_mage | Mage | WEAK | 21 | 244 | 198 | 59.1% [49.3, 68.2] (n = 198) | 54.5% [46.0, 62.8] (n = 244) | 31.3% [23.1, 40.9] (n = 198) | 2.0% [0.6, 7.1] (n = 198) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 268 | 227 | 58.1% [49.3, 66.5] (n = 227) | 61.6% [53.5, 69.1] (n = 268) | 95.2% [89.7, 97.8] (n = 227) | 30.0% [22.6, 38.6] (n = 227) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 280 | 227 | 57.7% [48.3, 66.6] (n = 227) | 53.6% [45.7, 61.3] (n = 280) | 36.1% [28.1, 45.0] (n = 227) | 2.6% [0.9, 7.5] (n = 227) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 654 | 540 | 57.2% [51.3, 62.9] (n = 540) | 47.9% [42.7, 53.1] (n = 654) | 35.6% [30.2, 41.3] (n = 540) | 5.4% [3.3, 8.6] (n = 540) |  |
| knight_iron_charger | Knight | WEAK | 21 | 260 | 224 | 57.1% [48.0, 65.8] (n = 224) | 55.0% [46.6, 63.1] (n = 260) | 8.0% [4.3, 14.6] (n = 224) | 0.9% [0.2, 4.9] (n = 224) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 268 | 220 | 56.8% [47.4, 65.8] (n = 220) | 49.3% [41.1, 57.4] (n = 268) | 100.0% [98.3, 100.0] (n = 220) | 14.4% [9.1, 21.9] (n = 216) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 606 | 504 | 56.7% [50.5, 62.8] (n = 504) | 52.5% [47.2, 57.7] (n = 606) | 39.7% [33.8, 45.8] (n = 504) | 4.0% [2.2, 7.0] (n = 504) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 290 | 239 | 56.1% [47.3, 64.5] (n = 239) | 52.4% [44.5, 60.2] (n = 290) | 97.5% [92.9, 99.1] (n = 239) | 16.3% [11.0, 23.6] (n = 239) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 246 | 207 | 56.0% [46.7, 65.0] (n = 207) | 53.3% [44.6, 61.7] (n = 246) | 78.7% [69.5, 85.7] (n = 207) | 13.0% [7.9, 20.7] (n = 207) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 268 | 218 | 56.0% [46.7, 64.9] (n = 218) | 55.6% [47.3, 63.6] (n = 268) | 97.7% [93.2, 99.2] (n = 218) | 37.2% [28.8, 46.4] (n = 218) |  |
| beast_cave_bear | Beast | WEAK | 21 | 218 | 191 | 55.5% [45.6, 65.0] (n = 191) | 49.1% [40.0, 58.2] (n = 218) | 37.7% [28.7, 47.6] (n = 191) | 7.3% [3.6, 14.4] (n = 191) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 616 | 481 | 55.1% [48.9, 61.1] (n = 481) | 49.2% [43.9, 54.5] (n = 616) | 31.2% [25.7, 37.3] (n = 481) | 2.7% [1.3, 5.5] (n = 481) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 290 | 258 | 55.0% [46.4, 63.3] (n = 258) | 57.2% [49.3, 64.9] (n = 290) | 31.0% [23.6, 39.5] (n = 258) | 4.7% [2.1, 9.8] (n = 258) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 266 | 229 | 55.0% [46.1, 63.7] (n = 229) | 57.5% [49.4, 65.3] (n = 266) | 8.7% [4.8, 15.3] (n = 229) | 1.7% [0.5, 6.2] (n = 229) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 268 | 231 | 55.0% [45.9, 63.7] (n = 231) | 57.5% [49.3, 65.2] (n = 268) | 37.7% [29.5, 46.6] (n = 231) | 9.5% [5.4, 16.2] (n = 231) |  |
| beast_den_mother | Beast | MODERATE | 20 | 262 | 203 | 54.7% [45.2, 63.9] (n = 203) | 48.9% [40.6, 57.1] (n = 262) | 42.9% [33.8, 52.4] (n = 203) | 7.0% [3.5, 13.4] (n = 201) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 268 | 224 | 54.5% [45.5, 63.2] (n = 224) | 48.5% [40.4, 56.6] (n = 268) | 26.3% [19.1, 35.1] (n = 224) | 5.4% [2.5, 11.2] (n = 224) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 292 | 229 | 54.1% [45.1, 62.9] (n = 229) | 52.1% [44.2, 59.8] (n = 292) | 36.7% [28.4, 45.8] (n = 229) | 6.1% [3.0, 12.1] (n = 229) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 284 | 226 | 54.0% [44.7, 63.0] (n = 226) | 58.5% [50.3, 66.1] (n = 284) | 91.2% [84.5, 95.1] (n = 226) | 24.8% [17.8, 33.4] (n = 226) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 218 | 171 | 53.8% [43.7, 63.6] (n = 171) | 57.3% [48.3, 65.9] (n = 218) | 37.4% [28.0, 47.9] (n = 171) | 10.5% [5.8, 18.4] (n = 171) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 246 | 203 | 52.2% [42.8, 61.5] (n = 203) | 41.5% [33.5, 49.9] (n = 246) | 92.6% [86.1, 96.2] (n = 203) | 16.7% [10.9, 24.9] (n = 203) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 298 | 254 | 52.0% [43.4, 60.4] (n = 254) | 50.7% [42.9, 58.4] (n = 298) | 71.3% [62.9, 78.4] (n = 254) | 29.1% [22.0, 37.5] (n = 254) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 234 | 189 | 51.9% [41.7, 61.9] (n = 189) | 50.9% [42.2, 59.5] (n = 234) | 45.5% [35.9, 55.5] (n = 189) | 6.3% [2.9, 13.2] (n = 189) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 304 | 251 | 51.8% [43.2, 60.3] (n = 251) | 53.0% [45.3, 60.4] (n = 304) | 21.1% [14.9, 29.0] (n = 251) | 4.0% [1.7, 9.0] (n = 251) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 662 | 567 | 51.5% [45.8, 57.2] (n = 567) | 47.9% [42.8, 53.0] (n = 662) | 93.7% [90.2, 95.9] (n = 567) | 14.3% [10.8, 18.7] (n = 567) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 214 | 164 | 50.6% [40.1, 61.1] (n = 164) | 51.4% [42.2, 60.5] (n = 214) | 100.0% [97.7, 100.0] (n = 164) | 12.5% [7.1, 21.2] (n = 160) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 600 | 498 | 50.6% [44.5, 56.7] (n = 498) | 44.5% [39.2, 49.9] (n = 600) | 27.5% [22.4, 33.3] (n = 498) | 3.0% [1.5, 5.9] (n = 498) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 614 | 502 | 50.4% [44.4, 56.4] (n = 502) | 45.3% [40.1, 50.6] (n = 614) | 49.0% [43.0, 55.0] (n = 502) | 10.6% [7.4, 14.9] (n = 502) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 268 | 224 | 50.0% [41.0, 59.0] (n = 224) | 54.9% [46.6, 62.9] (n = 268) | 22.8% [16.0, 31.3] (n = 224) | 2.2% [0.7, 6.6] (n = 224) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 254 | 218 | 50.0% [40.8, 59.2] (n = 218) | 59.1% [50.6, 67.0] (n = 254) | 50.5% [41.4, 59.5] (n = 218) | 8.3% [4.4, 15.0] (n = 218) |  |
| undead_revenant | Undead | MODERATE | 19 | 270 | 234 | 50.0% [41.2, 58.8] (n = 234) | 56.7% [48.4, 64.6] (n = 270) | 8.5% [4.7, 15.0] (n = 234) | 2.6% [0.9, 7.3] (n = 234) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 280 | 225 | 49.8% [40.8, 58.7] (n = 225) | 55.7% [47.6, 63.5] (n = 280) | 35.6% [27.3, 44.8] (n = 225) | 9.3% [5.3, 15.8] (n = 225) |  |
| demon_night_terror | Demon | MODERATE | 19 | 652 | 564 | 49.3% [43.5, 55.1] (n = 564) | 47.5% [42.5, 52.7] (n = 652) | 39.4% [33.9, 45.1] (n = 564) | 12.4% [9.1, 16.7] (n = 564) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 286 | 240 | 48.8% [40.0, 57.6] (n = 240) | 54.2% [46.1, 62.1] (n = 286) | 33.3% [25.6, 42.1] (n = 240) | 4.2% [1.8, 9.4] (n = 240) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 282 | 232 | 48.3% [39.5, 57.1] (n = 232) | 47.5% [39.6, 55.5] (n = 282) | 94.8% [89.2, 97.6] (n = 232) | 34.1% [26.2, 42.9] (n = 232) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 290 | 228 | 47.4% [38.6, 56.3] (n = 228) | 50.3% [42.6, 58.1] (n = 290) | 62.3% [53.1, 70.7] (n = 228) | 18.4% [12.4, 26.5] (n = 228) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 226 | 189 | 47.1% [37.4, 57.0] (n = 189) | 52.2% [43.2, 61.0] (n = 226) | 28.0% [20.0, 37.8] (n = 189) | 8.5% [4.5, 15.5] (n = 189) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 292 | 230 | 47.0% [38.1, 56.0] (n = 230) | 55.8% [48.0, 63.3] (n = 292) | 98.3% [93.9, 99.5] (n = 230) | 8.3% [4.6, 14.5] (n = 228) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 298 | 235 | 46.8% [38.2, 55.6] (n = 235) | 56.0% [48.2, 63.6] (n = 298) | 33.6% [25.7, 42.6] (n = 235) | 4.7% [2.1, 10.0] (n = 235) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 638 | 517 | 46.6% [40.7, 52.6] (n = 517) | 44.0% [39.0, 49.3] (n = 638) | 31.9% [26.7, 37.6] (n = 517) | 9.3% [6.4, 13.3] (n = 517) |  |
| undead_ghoul | Undead | MODERATE | 19 | 656 | 551 | 46.5% [40.8, 52.2] (n = 551) | 43.9% [38.9, 49.1] (n = 656) | 98.9% [96.8, 99.6] (n = 551) | 15.4% [11.7, 20.0] (n = 551) |  |
| beast_silverback | Beast | MODERATE | 20 | 258 | 221 | 46.2% [37.4, 55.1] (n = 221) | 39.5% [31.8, 47.9] (n = 258) | 33.0% [25.1, 42.0] (n = 221) | 8.6% [4.8, 14.9] (n = 221) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 294 | 254 | 46.1% [37.7, 54.6] (n = 254) | 54.8% [46.9, 62.4] (n = 294) | 92.1% [86.1, 95.7] (n = 254) | 34.7% [26.9, 43.4] (n = 242) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 288 | 228 | 46.1% [37.4, 54.9] (n = 228) | 50.7% [42.8, 58.5] (n = 288) | 26.3% [19.2, 34.9] (n = 228) | 6.6% [3.4, 12.5] (n = 228) |  |
| mage_storm_caller | Mage | STRONG | 18 | 276 | 219 | 45.2% [36.3, 54.4] (n = 219) | 47.5% [39.6, 55.4] (n = 276) | 96.3% [91.0, 98.6] (n = 219) | 14.6% [9.4, 22.1] (n = 219) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 282 | 218 | 45.0% [36.0, 54.2] (n = 218) | 40.1% [32.6, 48.0] (n = 282) | 36.7% [28.4, 45.9] (n = 218) | 6.9% [3.5, 13.1] (n = 218) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 290 | 237 | 44.7% [36.2, 53.6] (n = 237) | 63.1% [55.2, 70.4] (n = 290) | 47.7% [38.9, 56.6] (n = 237) | 5.1% [2.3, 10.6] (n = 237) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 280 | 236 | 44.1% [35.4, 53.1] (n = 236) | 47.5% [39.8, 55.3] (n = 280) | 98.3% [94.0, 99.5] (n = 236) | 29.2% [21.9, 37.9] (n = 236) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 638 | 513 | 44.1% [38.4, 49.9] (n = 513) | 42.8% [37.8, 47.9] (n = 638) | 97.3% [94.5, 98.7] (n = 513) | 19.1% [14.8, 24.2] (n = 513) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 286 | 233 | 43.8% [35.4, 52.5] (n = 233) | 46.2% [38.6, 53.9] (n = 286) | 96.6% [91.5, 98.7] (n = 233) | 15.0% [9.7, 22.6] (n = 233) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 290 | 227 | 43.2% [34.6, 52.2] (n = 227) | 49.7% [41.8, 57.5] (n = 290) | 95.6% [90.1, 98.1] (n = 227) | 20.3% [14.0, 28.5] (n = 227) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 298 | 242 | 42.6% [34.3, 51.3] (n = 242) | 48.3% [40.6, 56.1] (n = 298) | 30.6% [23.1, 39.3] (n = 242) | 2.5% [0.8, 7.0] (n = 242) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 270 | 205 | 42.4% [33.4, 52.0] (n = 205) | 45.2% [37.2, 53.4] (n = 270) | 37.1% [28.2, 46.9] (n = 205) | 8.8% [4.7, 15.8] (n = 205) |  |
| undead_wraith | Undead | MODERATE | 19 | 582 | 468 | 42.3% [36.4, 48.5] (n = 468) | 47.9% [42.6, 53.3] (n = 582) | 38.7% [32.8, 44.9] (n = 468) | 8.1% [5.4, 12.1] (n = 468) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 258 | 213 | 42.3% [33.5, 51.6] (n = 213) | 57.8% [49.4, 65.7] (n = 258) | 44.1% [35.2, 53.5] (n = 213) | 12.7% [7.8, 20.0] (n = 213) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 294 | 247 | 41.7% [33.7, 50.2] (n = 247) | 52.7% [44.9, 60.4] (n = 294) | 8.9% [5.1, 15.2] (n = 247) | 2.0% [0.7, 6.0] (n = 247) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 576 | 466 | 41.6% [35.5, 48.0] (n = 466) | 45.8% [40.3, 51.4] (n = 576) | 30.0% [24.6, 36.2] (n = 466) | 5.8% [3.5, 9.4] (n = 466) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 270 | 236 | 41.5% [33.2, 50.4] (n = 236) | 50.4% [42.3, 58.4] (n = 270) | 98.3% [94.0, 99.5] (n = 236) | 32.6% [24.9, 41.4] (n = 236) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 262 | 213 | 41.3% [32.4, 50.9] (n = 213) | 53.4% [45.0, 61.6] (n = 262) | 7.0% [3.6, 13.4] (n = 213) | 0.5% [0.1, 2.6] (n = 213) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 280 | 233 | 41.2% [32.8, 50.1] (n = 233) | 48.2% [40.4, 56.2] (n = 280) | 93.1% [87.0, 96.5] (n = 233) | 26.6% [19.6, 35.1] (n = 233) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 636 | 512 | 41.0% [35.3, 47.0] (n = 512) | 45.8% [40.7, 50.9] (n = 636) | 96.7% [93.8, 98.3] (n = 512) | 10.0% [6.9, 14.1] (n = 512) |  |
| undead_grave_warden | Undead | STRONG | 18 | 258 | 210 | 41.0% [32.2, 50.4] (n = 210) | 49.2% [40.8, 57.7] (n = 258) | 92.4% [85.7, 96.1] (n = 210) | 17.1% [11.3, 25.2] (n = 210) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 258 | 224 | 40.6% [32.2, 49.7] (n = 224) | 40.7% [32.8, 49.1] (n = 258) | 94.6% [88.8, 97.5] (n = 224) | 12.9% [8.0, 20.3] (n = 224) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 612 | 486 | 40.5% [34.8, 46.6] (n = 486) | 43.3% [38.2, 48.5] (n = 612) | 34.8% [29.1, 40.9] (n = 486) | 7.3% [4.7, 11.2] (n = 482) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 324 | 275 | 40.4% [32.9, 48.3] (n = 275) | 46.3% [39.1, 53.6] (n = 324) | 97.8% [93.8, 99.3] (n = 275) | 16.0% [10.9, 22.8] (n = 275) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 294 | 236 | 39.4% [31.2, 48.2] (n = 236) | 52.0% [44.2, 59.8] (n = 294) | 33.5% [25.7, 42.3] (n = 236) | 6.4% [3.2, 12.1] (n = 236) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 296 | 234 | 39.3% [31.1, 48.2] (n = 234) | 43.6% [36.0, 51.4] (n = 296) | 100.0% [98.4, 100.0] (n = 234) | 26.1% [18.9, 34.8] (n = 230) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 256 | 204 | 38.2% [29.2, 48.1] (n = 204) | 49.6% [41.5, 57.7] (n = 256) | 97.1% [91.7, 99.0] (n = 204) | 17.6% [11.3, 26.6] (n = 204) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 272 | 223 | 38.1% [29.7, 47.4] (n = 223) | 44.1% [36.2, 52.3] (n = 272) | 21.1% [14.6, 29.5] (n = 223) | 5.4% [2.5, 11.2] (n = 223) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 15 | 266 | 223 | 36.8% [28.2, 46.2] (n = 223) | 58.3% [50.0, 66.1] (n = 266) | 100.0% [98.3, 100.0] (n = 223) | 25.1% [18.1, 33.7] (n = 223) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 660 | 557 | 36.3% [31.0, 41.9] (n = 557) | 40.5% [35.6, 45.6] (n = 660) | 32.9% [27.5, 38.7] (n = 557) | 11.1% [8.0, 15.3] (n = 557) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 596 | 511 | 36.0% [30.5, 41.9] (n = 511) | 40.4% [35.3, 45.7] (n = 596) | 22.7% [18.0, 28.3] (n = 511) | 2.7% [1.4, 5.4] (n = 511) | low |
| mage_chronomancer | Mage | STRONG | 17 | 252 | 224 | 35.7% [27.6, 44.7] (n = 224) | 40.9% [32.9, 49.4] (n = 252) | 96.4% [91.2, 98.6] (n = 224) | 13.8% [8.8, 21.2] (n = 224) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 274 | 227 | 35.7% [27.6, 44.7] (n = 227) | 44.2% [36.3, 52.3] (n = 274) | 7.5% [4.0, 13.6] (n = 227) | 0.9% [0.2, 4.8] (n = 227) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 248 | 210 | 35.2% [27.0, 44.5] (n = 210) | 37.9% [30.2, 46.3] (n = 248) | 98.1% [93.3, 99.5] (n = 210) | 9.6% [5.4, 16.5] (n = 208) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 266 | 203 | 34.5% [26.1, 43.9] (n = 203) | 41.0% [33.1, 49.3] (n = 266) | 98.0% [93.1, 99.5] (n = 203) | 5.9% [2.9, 11.6] (n = 203) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 274 | 222 | 34.2% [26.1, 43.4] (n = 222) | 41.6% [33.9, 49.8] (n = 274) | 99.1% [95.1, 99.8] (n = 222) | 25.2% [18.3, 33.7] (n = 222) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 240 | 198 | 33.8% [25.3, 43.6] (n = 198) | 36.3% [28.3, 45.0] (n = 240) | 33.3% [24.8, 43.1] (n = 198) | 1.0% [0.2, 5.5] (n = 198) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 250 | 202 | 30.7% [22.7, 40.0] (n = 202) | 39.2% [31.3, 47.7] (n = 250) | 27.7% [19.9, 37.2] (n = 202) | 1.5% [0.4, 5.6] (n = 202) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 278 | 232 | 30.6% [23.1, 39.3] (n = 232) | 48.2% [40.5, 56.0] (n = 278) | 98.3% [94.0, 99.5] (n = 232) | 22.8% [16.3, 31.1] (n = 232) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 258 | 217 | 28.1% [20.5, 37.2] (n = 217) | 51.2% [42.9, 59.4] (n = 258) | 97.2% [92.2, 99.1] (n = 217) | 10.1% [5.9, 16.8] (n = 217) | low |
| mage_alchemist | Mage | STRONG | 18 | 256 | 206 | 27.7% [20.1, 36.7] (n = 206) | 45.7% [37.5, 54.1] (n = 256) | 97.1% [91.8, 99.0] (n = 206) | 21.4% [14.7, 30.0] (n = 206) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 240 | 190 | 26.8% [18.9, 36.7] (n = 190) | 47.1% [38.6, 55.8] (n = 240) | 28.9% [20.6, 39.0] (n = 190) | 9.5% [4.8, 17.9] (n = 190) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 264 | 229 | 26.6% [19.4, 35.3] (n = 229) | 45.5% [37.5, 53.6] (n = 264) | 96.9% [92.2, 98.8] (n = 229) | 18.8% [12.7, 26.8] (n = 229) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 632 | 524 | 26.1% [21.3, 31.7] (n = 524) | 41.6% [36.7, 46.7] (n = 632) | 5.5% [3.4, 8.9] (n = 524) | 1.5% [0.6, 3.8] (n = 524) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 266 | 215 | 23.3% [16.3, 32.1] (n = 215) | 41.7% [34.0, 49.9] (n = 266) | 100.0% [98.2, 100.0] (n = 215) | 8.6% [4.6, 15.6] (n = 209) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 282 | 237 | 22.8% [16.2, 31.0] (n = 237) | 46.8% [38.9, 54.8] (n = 282) | 27.8% [20.5, 36.6] (n = 237) | 6.8% [3.5, 12.9] (n = 235) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 985 | 60.6% [56.3, 64.8] (n = 985) | 23.6% [20.0, 27.5] (n = 985) |
| beast-feral-rage | Beast | 274 | 60.6% [52.1, 68.5] (n = 274) | 25.9% [19.3, 33.8] (n = 274) |
| beast-pack-call | Beast | 106 | 67.0% [53.7, 78.0] (n = 106) | 25.5% [15.8, 38.4] (n = 106) |
| beast-savage-bite | Beast | 122 | 71.3% [59.1, 81.0] (n = 122) | 19.7% [11.8, 31.0] (n = 122) |
| demon-blood-pact | Demon | 153 | 62.7% [51.9, 72.5] (n = 153) | 20.3% [12.9, 30.3] (n = 153) |
| demon-damnation | Demon | 151 | 71.5% [60.5, 80.4] (n = 151) | 26.2% [18.0, 36.5] (n = 149) |
| demon-hex-of-ruin | Demon | 250 | 72.0% [63.7, 79.0] (n = 250) | 28.8% [21.7, 37.1] (n = 250) |
| flame-blade | universal | 989 | 63.3% [59.1, 67.3] (n = 989) | 19.8% [16.7, 23.4] (n = 989) |
| iron-fortress | universal | 1013 | 68.4% [64.4, 72.1] (n = 1013) | 27.5% [23.9, 31.5] (n = 1013) |
| knight-aegis | Knight | 123 | 62.6% [50.1, 73.6] (n = 123) | 16.5% [9.2, 27.8] (n = 121) |
| knight-hold-the-line | Knight | 126 | 73.0% [60.9, 82.5] (n = 126) | 14.3% [7.8, 24.8] (n = 126) |
| knight-rally-banner | Knight | 136 | 73.5% [62.2, 82.4] (n = 136) | 24.3% [15.7, 35.5] (n = 136) |
| lightning-dash | universal | 716 | 68.4% [63.6, 72.9] (n = 716) | 18.4% [14.9, 22.6] (n = 716) |
| mage-arcane-surge | Mage | 98 | 65.3% [51.6, 76.9] (n = 98) | 22.4% [13.2, 35.6] (n = 98) |
| mage-counterspell | Mage | 106 | 42.5% [30.2, 55.7] (n = 106) | 11.3% [5.5, 21.9] (n = 106) |
| mage-transmutation | Mage | 109 | 66.1% [53.1, 77.0] (n = 109) | 6.4% [2.5, 15.7] (n = 109) |
| mirror-curse | universal | 728 | 48.2% [43.2, 53.3] (n = 728) | 14.6% [11.3, 18.5] (n = 728) |
| ninja-assassins-mark | Ninja | 121 | 66.9% [54.4, 77.5] (n = 121) | 9.9% [4.6, 20.0] (n = 121) |
| ninja-shadow-feint | Ninja | 152 | 65.1% [54.0, 74.8] (n = 152) | 44.7% [34.1, 55.9] (n = 152) |
| ninja-smoke-screen | Ninja | 115 | 73.9% [61.3, 83.5] (n = 115) | 20.9% [12.4, 33.0] (n = 115) |
| pirate-broadside | Pirate | 148 | 65.5% [54.4, 75.2] (n = 148) | 20.3% [12.8, 30.5] (n = 148) |
| pirate-plunder | Pirate | 102 | 81.4% [68.8, 89.6] (n = 102) | 33.3% [22.0, 47.0] (n = 102) |
| pirate-victory-rum | Pirate | 136 | 67.6% [55.8, 77.6] (n = 136) | 7.4% [3.3, 15.5] (n = 136) |
| samurai-focused-strike | Samurai | 120 | 57.5% [45.0, 69.1] (n = 120) | 14.2% [7.6, 24.9] (n = 120) |
| samurai-perfect-parry | Samurai | 255 | 45.1% [36.8, 53.7] (n = 255) | 9.8% [5.8, 16.1] (n = 255) |
| samurai-unwavering-blade | Samurai | 111 | 64.9% [51.9, 76.0] (n = 111) | 18.9% [10.9, 30.9] (n = 111) |
| spell-shield | universal | 1027 | 49.0% [44.8, 53.2] (n = 1027) | 3.9% [2.6, 5.9] (n = 1019) |
| time-snare | universal | 648 | 66.8% [61.6, 71.7] (n = 648) | 22.8% [18.7, 27.6] (n = 648) |
| undead-deathless | Undead | 144 | 63.9% [52.4, 74.0] (n = 144) | 11.4% [5.9, 21.0] (n = 140) |
| undead-grave-chill | Undead | 134 | 64.9% [53.1, 75.2] (n = 134) | 20.1% [12.4, 31.1] (n = 134) |
| undead-raise-the-fallen | Undead | 261 | 62.8% [54.4, 70.6] (n = 261) | 19.9% [14.0, 27.5] (n = 261) |
| weakening-curse | universal | 645 | 65.7% [60.6, 70.6] (n = 645) | 20.9% [16.9, 25.6] (n = 645) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16170 |
| Duels per set | 3: 1189 (29.7%); 4: 1452 (36.3%); 5: 1359 (34.0%) |
| Seat 1 wins the set | 49.9% [49.5, 50.2] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.7, 50.1] (n = 16170) |
| Initial marker holder wins the set | 50.6% [50.2, 50.9] (n = 4000) |
| Marker holder wins a duel | 50.8% [50.7, 51.0] (n = 16170) |
| Tie-breaks | FINAL_SPEED: 888 (5.5%); NONE: 14971 (92.6%); PRIORITY_MARKER: 311 (1.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 6114 | 5217 | 44.3% [42.5, 46.2] (n = 5217) |
| Demon | 18322 | 5152 | 4037 | 44.3% [42.2, 46.4] (n = 4037) |
| Knight | 12002 | 3778 | 3134 | 60.5% [58.2, 62.7] (n = 3134) |
| Mage | 11846 | 3688 | 2869 | 46.4% [44.0, 48.9] (n = 2869) |
| Ninja | 12770 | 4424 | 3569 | 49.8% [47.5, 52.0] (n = 3569) |
| Pirate | 12482 | 4276 | 3429 | 52.1% [49.8, 54.4] (n = 3429) |
| Samurai | 18448 | 6540 | 4995 | 45.7% [43.9, 47.6] (n = 4995) |
| Undead | 17424 | 6028 | 5090 | 58.8% [57.1, 60.5] (n = 5090) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 360 | 24.2% [18.6, 30.7] (n = 360) |
| 2+1+1+1 | 1944 | 31.2% [28.7, 33.7] (n = 1944) |
| 2+2+1 | 1492 | 41.0% [37.9, 44.2] (n = 1492) |
| 3+1+1 | 688 | 47.5% [42.6, 52.5] (n = 688) |
| 3+2 | 2574 | 65.5% [63.3, 67.6] (n = 2574) |
| 4+1 | 868 | 71.0% [66.8, 74.8] (n = 868) |
| 5 | 74 | 89.2% [75.3, 95.7] (n = 74) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3934 |
| partnership qualifies | 1556 |
| two factions with two fighters, not partners | 2510 |

| Deck archetype | Set win rate |
|---|---|
| duo | 78.6% [75.9, 81.0] (n = 1604) |
| pair-duo | 57.5% [54.6, 60.4] (n = 1638) |
| quad | 41.1% [38.1, 44.1] (n = 1610) |
| random | 32.1% [29.3, 35.1] (n = 1594) |
| ready | 40.2% [37.2, 43.3] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32340 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 12143 | 37.5% | 11987 | 0 | 156 | 49.8% [48.7, 50.8] (n = 12143) |
| tier II | 10522 | 32.5% | 10522 | 0 | 0 | 64.7% [63.6, 65.8] (n = 10522) |
| tier III | 271 | 0.8% | 271 | 0 | 0 | 77.5% [69.1, 84.1] (n = 271) |
| partnership | 5802 | 17.9% | 5778 | 0 | 24 | 66.6% [64.9, 68.2] (n = 5802) |
| pair same-faction | 5363 | 16.6% | 5363 | 0 | 0 | 65.6% [64.1, 67.2] (n = 5363) |
| pair cross-faction | 5500 | 17.0% | 5474 | 0 | 26 | 58.8% [57.1, 60.4] (n = 5500) |
| chain 1-faction | 1309 | 4.0% | 1309 | 0 | 0 | 80.1% [77.1, 82.8] (n = 1309) |
| chain 2-faction | 278 | 0.9% | 278 | 0 | 0 | 76.6% [69.0, 82.8] (n = 278) |
| chain 3-faction | 333 | 1.0% | 333 | 0 | 0 | 57.1% [49.6, 64.2] (n = 333) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 10863 / 1920 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 318 (16.6%); pair same-faction: 1309 (68.2%) |
| Most selected synergies | beast-wild-pack-i (2247), undead-horde-i (2050), samurai-dojo-i (1967), samurai-dojo-ii (1689), ninja-pack-ii (1461), beast-wild-pack-ii (1442), undead-horde-ii (1422), demon-legion-i (1416) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7241 (22.4%); 1: 12806 (39.6%); 2: 8164 (25.2%); 3: 4129 (12.8%) |
| Duel win rate with 0 synergies | 28.6% [27.3, 29.9] (n = 7241) |
| Duel win rate with 1 synergies | 46.1% [45.1, 47.0] (n = 12806) |
| Duel win rate with 2 synergies | 65.7% [64.4, 66.9] (n = 8164) |
| Duel win rate with 3 synergies | 68.7% [66.8, 70.6] (n = 4129) |
| Applied effects on a fighter | mean 3.04, sd 1.48 |
| Own sources with an applied effect | mean 2.20, sd 1.12 |
| Own synergies decided the duel (winner flips without them) | 27.7% [27.0, 28.3] (n = 25099) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 6; own ability: 6 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 210 (1.3%); no counter: 6889 (42.6%); one side's counter bonus applied: 9071 (56.1%) |
| The sole counter bonus wins the duel | 78.8% [77.6, 79.9] (n = 9071) |
| Counter cycle | normal: 16170 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.5% [49.1, 49.9] (n = 32340) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 16000) |
| Own magic decided the duel | 25.2% [24.4, 25.9] (n = 16000) |
| Suppressed committed magic | spell-shield: 2 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1648 | 55.2% [52.1, 58.3] (n = 1648) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 8 | 100.0% [67.6, 100.0] (n = 8) |
| beast-savage-bite | 4 | 50.0% [9.4, 90.6] (n = 4) |
| demon-blood-pact | 4 | 50.0% [9.4, 90.6] (n = 4) |
| demon-damnation | 4 | 100.0% [51.0, 100.0] (n = 4) |
| demon-hex-of-ruin | 4 | 100.0% [51.0, 100.0] (n = 4) |
| flame-blade | 3108 | 55.2% [53.1, 57.3] (n = 3108) |
| iron-fortress | 3186 | 46.9% [44.8, 49.1] (n = 3186) |
| knight-aegis | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-hold-the-line | 6 | 33.3% [6.1, 79.2] (n = 6) |
| knight-rally-banner | 4 | 100.0% [51.0, 100.0] (n = 4) |
| lightning-dash | 1586 | 54.8% [51.6, 58.0] (n = 1586) |
| mage-arcane-surge | 4 | 100.0% [51.0, 100.0] (n = 4) |
| mage-counterspell | 2 | 100.0% [34.2, 100.0] (n = 2) |
| mage-transmutation | 2 | 0.0% [0.0, 65.8] (n = 2) |
| mirror-curse | 1586 | 37.2% [34.1, 40.4] (n = 1586) |
| ninja-assassins-mark | 4 | 100.0% [51.0, 100.0] (n = 4) |
| ninja-shadow-feint | 2 | 100.0% [34.2, 100.0] (n = 2) |
| ninja-smoke-screen | 2 | 100.0% [34.2, 100.0] (n = 2) |
| pirate-broadside | 16 | 75.0% [40.9, 92.9] (n = 16) |
| pirate-plunder | 18 | 72.2% [42.3, 90.2] (n = 18) |
| pirate-victory-rum | 14 | 57.1% [25.0, 84.2] (n = 14) |
| samurai-focused-strike | 8 | 0.0% [0.0, 32.4] (n = 8) |
| samurai-perfect-parry | 4 | 50.0% [9.4, 90.6] (n = 4) |
| samurai-unwavering-blade | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spell-shield | 1584 | 37.5% [34.4, 40.7] (n = 1584) |
| time-snare | 1526 | 51.8% [48.5, 55.2] (n = 1526) |
| undead-deathless | 4 | 100.0% [51.0, 100.0] (n = 4) |
| undead-grave-chill | 12 | 83.3% [43.6, 97.0] (n = 12) |
| undead-raise-the-fallen | 12 | 100.0% [75.8, 100.0] (n = 12) |
| weakening-curse | 1628 | 56.8% [53.5, 59.9] (n = 1628) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3125 (19.3%); chaotic-battlefield: 3267 (20.2%); heavy-fog: 3296 (20.4%); knights-kingdom: 3235 (20.0%); wind-festival: 3247 (20.1%) |
| Chosen by the previous loser | blood-moon: 2359; chaotic-battlefield: 2461; heavy-fog: 2450; knights-kingdom: 2467; wind-festival: 2433 |
| The chooser wins the duel | 46.4% [45.1, 47.6] (n = 12170) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.71, sd 4.60; max 56 |
| Loser's power | mean 31.04, sd 4.21 |
| Margin | mean 4.67, sd 3.59; max 25 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.9% [50.6, 51.2] (n = 25483) |
| strength MODERATE | 46.0% [44.8, 47.2] (n = 6474) |
| strength STRONG | 57.8% [50.8, 64.4] (n = 367) |
| strength EXCEPTIONAL | 56.3% [30.0, 79.4] (n = 16) |
| stat total 15 | 0.0% [0.0, 65.8] (n = 2) |
| stat total 16 | 64.3% [36.0, 85.2] (n = 14) |
| stat total 17 | 81.8% [52.4, 94.8] (n = 22) |
| stat total 18 | 56.2% [49.0, 63.2] (n = 345) |
| stat total 19 | 43.5% [41.8, 45.2] (n = 3913) |
| stat total 20 | 49.9% [47.4, 52.5] (n = 2561) |
| stat total 21 | 53.0% [52.4, 53.6] (n = 18648) |
| stat total 22 | 45.1% [43.9, 46.4] (n = 6835) |
| submitted stance ATTACK | 46.2% [45.6, 46.9] (n = 17783) |
| submitted stance DEFENSE | 62.4% [61.2, 63.5] (n = 9377) |
| submitted stance SPEED | 40.4% [38.8, 42.2] (n = 5180) |
| Own ability decisive (all fighters) | 9.6% [9.1, 10.0] (n = 32334) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 4 | 3 | 100.0% [43.9, 100.0] (n = 3) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [43.9, 100.0] (n = 3) | 100.0% [43.9, 100.0] (n = 3) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 10 | 5 | 100.0% [56.6, 100.0] (n = 5) | 90.0% [61.6, 98.1] (n = 10) | 100.0% [56.6, 100.0] (n = 5) | 60.0% [16.0, 92.2] (n = 5) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [51.0, 100.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| mage_chronomancer | Mage | STRONG | 17 | 16 | 8 | 100.0% [67.6, 100.0] (n = 8) | 87.5% [52.9, 97.8] (n = 16) | 100.0% [67.6, 100.0] (n = 8) | 75.0% [30.1, 95.4] (n = 8) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 22 | 4 | 100.0% [51.0, 100.0] (n = 4) | 54.5% [28.0, 78.7] (n = 22) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 40 | 13 | 92.3% [65.5, 98.7] (n = 13) | 55.0% [34.2, 74.2] (n = 40) | 46.2% [17.5, 77.7] (n = 13) | 15.4% [2.8, 53.6] (n = 13) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 52 | 20 | 90.0% [59.6, 98.2] (n = 20) | 65.4% [46.2, 80.6] (n = 52) | 100.0% [83.9, 100.0] (n = 20) | 70.0% [39.7, 89.2] (n = 20) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 36 | 11 | 81.8% [40.9, 96.7] (n = 11) | 47.2% [27.2, 68.1] (n = 36) | 100.0% [74.1, 100.0] (n = 11) | 45.5% [15.8, 78.7] (n = 11) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 334 | 230 | 80.0% [71.9, 86.2] (n = 230) | 68.9% [61.8, 75.2] (n = 334) | 99.1% [95.2, 99.8] (n = 230) | 11.7% [7.2, 18.6] (n = 230) | high |
| beast_woolly_mammoth | Beast | STRONG | 18 | 38 | 19 | 78.9% [47.3, 94.0] (n = 19) | 44.7% [25.6, 65.5] (n = 38) | 100.0% [83.2, 100.0] (n = 19) | 78.9% [47.3, 94.0] (n = 19) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 54 | 28 | 78.6% [52.4, 92.4] (n = 28) | 55.6% [37.3, 72.4] (n = 54) | 100.0% [87.9, 100.0] (n = 28) | 21.4% [7.6, 47.6] (n = 28) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 152 | 84 | 76.2% [61.5, 86.5] (n = 84) | 69.7% [58.8, 78.8] (n = 152) | 23.8% [13.5, 38.5] (n = 84) | 11.9% [5.2, 25.0] (n = 84) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 168 | 78 | 74.4% [59.5, 85.1] (n = 78) | 61.3% [51.0, 70.7] (n = 168) | 97.4% [86.8, 99.5] (n = 78) | 30.8% [19.0, 45.6] (n = 78) |  |
| beast_cave_bear | Beast | WEAK | 21 | 466 | 465 | 70.1% [64.0, 75.5] (n = 465) | 58.2% [52.1, 64.0] (n = 466) | 100.0% [99.2, 100.0] (n = 465) | 17.8% [13.6, 23.0] (n = 465) | high |
| ninja_jade_viper | Ninja | STRONG | 18 | 60 | 20 | 70.0% [39.7, 89.2] (n = 20) | 63.3% [45.5, 78.1] (n = 60) | 100.0% [83.9, 100.0] (n = 20) | 50.0% [23.7, 76.3] (n = 20) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 544 | 540 | 70.0% [64.4, 75.0] (n = 540) | 61.6% [55.9, 67.0] (n = 544) | 91.9% [88.0, 94.6] (n = 540) | 15.9% [12.0, 20.8] (n = 540) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 58 | 19 | 68.4% [37.8, 88.6] (n = 19) | 63.8% [46.0, 78.5] (n = 58) | 94.7% [74.7, 99.1] (n = 19) | 42.1% [17.9, 70.8] (n = 19) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 594 | 546 | 68.3% [62.6, 73.5] (n = 546) | 62.0% [56.7, 66.9] (n = 594) | 20.9% [16.6, 26.0] (n = 546) | 6.8% [4.3, 10.6] (n = 546) | high |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 4 | 3 | 66.7% [17.3, 95.0] (n = 3) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [43.9, 100.0] (n = 3) | 0.0% [0.0, 56.1] (n = 3) |  |
| undead_grave_warden | Undead | STRONG | 18 | 42 | 24 | 66.7% [39.1, 86.2] (n = 24) | 61.9% [40.9, 79.3] (n = 42) | 100.0% [86.2, 100.0] (n = 24) | 33.3% [13.8, 60.9] (n = 24) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 158 | 66.5% [55.6, 75.8] (n = 158) | 60.1% [49.9, 69.5] (n = 168) | 100.0% [97.6, 100.0] (n = 158) | 7.0% [3.2, 14.4] (n = 158) | high |
| undead_grave_digger | Undead | WEAK | 21 | 1240 | 1104 | 65.9% [62.0, 69.5] (n = 1104) | 49.0% [45.4, 52.5] (n = 1240) | 50.5% [46.4, 54.6] (n = 1104) | 16.3% [13.6, 19.4] (n = 1104) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 644 | 638 | 63.6% [58.3, 68.7] (n = 638) | 58.1% [52.9, 63.1] (n = 644) | 94.4% [91.3, 96.4] (n = 638) | 16.3% [12.7, 20.7] (n = 638) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 550 | 546 | 62.6% [56.9, 68.1] (n = 546) | 52.2% [46.6, 57.7] (n = 550) | 53.1% [47.3, 58.9] (n = 546) | 8.8% [6.0, 12.7] (n = 546) | high |
| knight_iron_charger | Knight | WEAK | 21 | 550 | 502 | 61.2% [55.1, 66.9] (n = 502) | 60.5% [55.0, 65.9] (n = 550) | 9.2% [6.2, 13.4] (n = 502) | 0.8% [0.2, 2.8] (n = 502) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 194 | 113 | 61.1% [48.0, 72.7] (n = 113) | 52.6% [42.8, 62.1] (n = 194) | 94.7% [85.5, 98.2] (n = 113) | 47.8% [35.3, 60.5] (n = 113) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 548 | 506 | 60.3% [54.4, 65.9] (n = 506) | 56.9% [51.4, 62.3] (n = 548) | 17.4% [13.1, 22.7] (n = 506) | 4.0% [2.2, 7.1] (n = 506) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 596 | 508 | 60.2% [54.2, 66.0] (n = 508) | 58.1% [52.7, 63.2] (n = 596) | 100.0% [99.2, 100.0] (n = 508) | 14.6% [10.9, 19.1] (n = 508) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 1834 | 1834 | 59.8% [57.0, 62.6] (n = 1834) | 49.0% [46.2, 51.8] (n = 1834) | 0.0% [0.0, 0.2] (n = 1834) | 0.0% [0.0, 0.2] (n = 1834) | high |
| ninja_steel_leaf | Ninja | WEAK | 21 | 552 | 373 | 59.5% [52.6, 66.1] (n = 373) | 61.2% [55.7, 66.5] (n = 552) | 61.7% [54.4, 68.5] (n = 373) | 10.2% [6.8, 15.1] (n = 373) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 174 | 103 | 59.2% [46.2, 71.1] (n = 103) | 44.8% [35.3, 54.8] (n = 174) | 96.1% [86.9, 98.9] (n = 103) | 29.1% [18.4, 42.8] (n = 103) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 58 | 26 | 57.7% [32.7, 79.3] (n = 26) | 46.6% [30.1, 63.7] (n = 58) | 100.0% [87.1, 100.0] (n = 26) | 30.8% [12.8, 57.4] (n = 26) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 558 | 507 | 57.6% [51.6, 63.4] (n = 507) | 56.8% [51.3, 62.2] (n = 558) | 56.2% [50.0, 62.2] (n = 507) | 17.6% [13.4, 22.7] (n = 507) |  |
| mage_star_sage | Mage | MODERATE | 20 | 332 | 215 | 57.2% [47.9, 66.0] (n = 215) | 50.3% [42.9, 57.7] (n = 332) | 60.9% [51.5, 69.6] (n = 215) | 24.7% [17.7, 33.3] (n = 215) |  |
| demon_soul_taker | Demon | STRONG | 18 | 66 | 14 | 57.1% [27.8, 82.2] (n = 14) | 45.5% [30.3, 61.5] (n = 66) | 100.0% [78.5, 100.0] (n = 14) | 7.1% [1.4, 30.1] (n = 14) |  |
| mage_storm_caller | Mage | STRONG | 18 | 66 | 28 | 57.1% [33.1, 78.2] (n = 28) | 37.9% [23.6, 54.6] (n = 66) | 100.0% [87.9, 100.0] (n = 28) | 46.4% [25.0, 69.3] (n = 28) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 786 | 786 | 57.0% [52.2, 61.7] (n = 786) | 51.9% [47.2, 56.6] (n = 786) | 12.7% [9.8, 16.4] (n = 786) | 1.7% [0.8, 3.4] (n = 786) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 144 | 132 | 56.1% [44.1, 67.4] (n = 132) | 51.4% [40.1, 62.6] (n = 144) | 37.9% [27.1, 49.9] (n = 132) | 6.1% [2.4, 14.6] (n = 132) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 190 | 90 | 55.6% [41.6, 68.6] (n = 90) | 52.6% [42.9, 62.2] (n = 190) | 20.0% [10.9, 33.8] (n = 90) | 8.9% [3.5, 20.7] (n = 90) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 83 | 55.4% [40.6, 69.3] (n = 83) | 53.8% [42.9, 64.3] (n = 158) | 50.6% [36.1, 65.0] (n = 83) | 18.1% [9.4, 31.9] (n = 83) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 564 | 562 | 55.2% [49.5, 60.7] (n = 562) | 53.5% [48.0, 59.0] (n = 564) | 52.3% [46.3, 58.2] (n = 562) | 11.7% [8.5, 16.1] (n = 562) |  |
| undead_bone_archer | Undead | WEAK | 21 | 514 | 428 | 55.1% [48.6, 61.5] (n = 428) | 54.5% [48.6, 60.2] (n = 514) | 63.3% [56.6, 69.6] (n = 428) | 19.9% [15.0, 25.7] (n = 428) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 612 | 559 | 54.2% [48.4, 59.9] (n = 559) | 54.4% [49.1, 59.6] (n = 612) | 17.2% [13.1, 22.2] (n = 559) | 3.4% [1.8, 6.2] (n = 559) |  |
| beast_den_mother | Beast | MODERATE | 20 | 312 | 205 | 53.7% [44.2, 62.9] (n = 205) | 48.7% [41.2, 56.3] (n = 312) | 49.8% [40.1, 59.4] (n = 205) | 6.9% [3.5, 13.2] (n = 203) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 162 | 82 | 53.7% [39.4, 67.3] (n = 82) | 54.3% [43.8, 64.5] (n = 162) | 0.0% [0.0, 4.5] (n = 82) | 0.0% [0.0, 4.5] (n = 82) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 178 | 110 | 53.6% [40.7, 66.1] (n = 110) | 52.2% [42.0, 62.3] (n = 178) | 96.4% [87.7, 99.0] (n = 110) | 18.2% [10.2, 30.3] (n = 110) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 506 | 498 | 53.6% [47.5, 59.6] (n = 498) | 49.8% [44.0, 55.7] (n = 506) | 60.6% [54.2, 66.7] (n = 498) | 19.5% [15.0, 24.9] (n = 498) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 1252 | 1248 | 53.3% [49.6, 57.0] (n = 1248) | 47.6% [44.1, 51.2] (n = 1252) | 100.0% [99.7, 100.0] (n = 1248) | 17.5% [14.8, 20.5] (n = 1248) |  |
| undead_wraith | Undead | MODERATE | 19 | 342 | 162 | 53.1% [42.3, 63.6] (n = 162) | 51.5% [44.3, 58.5] (n = 342) | 63.0% [52.4, 72.4] (n = 162) | 18.5% [11.6, 28.2] (n = 162) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 314 | 181 | 52.5% [42.4, 62.4] (n = 181) | 46.5% [38.9, 54.2] (n = 314) | 97.8% [92.3, 99.4] (n = 181) | 28.2% [20.2, 37.8] (n = 181) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 162 | 93 | 51.6% [38.4, 64.6] (n = 93) | 48.8% [38.9, 58.7] (n = 162) | 50.5% [36.8, 64.2] (n = 93) | 21.5% [12.4, 34.7] (n = 93) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 598 | 510 | 50.8% [44.8, 56.7] (n = 510) | 57.9% [52.5, 63.1] (n = 598) | 29.8% [24.5, 35.7] (n = 510) | 7.3% [4.8, 10.9] (n = 510) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 558 | 556 | 50.7% [45.0, 56.4] (n = 556) | 59.3% [53.7, 64.7] (n = 558) | 37.8% [32.3, 43.6] (n = 556) | 8.1% [5.4, 11.9] (n = 556) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 14 | 4 | 50.0% [9.4, 90.6] (n = 4) | 42.9% [15.8, 75.0] (n = 14) | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 78 | 50.0% [35.4, 64.6] (n = 78) | 51.8% [41.5, 61.8] (n = 170) | 23.1% [12.7, 38.3] (n = 78) | 12.8% [5.6, 26.7] (n = 78) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 798 | 470 | 49.8% [43.6, 55.9] (n = 470) | 46.4% [41.9, 50.9] (n = 798) | 35.1% [29.3, 41.4] (n = 470) | 13.0% [9.4, 17.6] (n = 470) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1238 | 1111 | 49.8% [45.8, 53.8] (n = 1111) | 46.8% [43.3, 50.4] (n = 1238) | 46.0% [42.0, 50.0] (n = 1111) | 10.7% [8.5, 13.4] (n = 1111) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 508 | 463 | 49.7% [43.3, 56.0] (n = 463) | 50.8% [44.9, 56.6] (n = 508) | 40.6% [34.7, 46.8] (n = 463) | 7.8% [5.0, 11.9] (n = 463) |  |
| beast_wild_boar | Beast | WEAK | 21 | 514 | 514 | 49.6% [43.7, 55.5] (n = 514) | 45.3% [39.6, 51.1] (n = 514) | 19.1% [14.7, 24.4] (n = 514) | 12.1% [8.6, 16.6] (n = 514) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 574 | 525 | 49.0% [43.2, 54.8] (n = 525) | 50.9% [45.4, 56.3] (n = 574) | 44.6% [38.7, 50.6] (n = 525) | 11.2% [8.1, 15.5] (n = 525) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 580 | 539 | 48.4% [42.7, 54.2] (n = 539) | 60.9% [55.5, 66.0] (n = 580) | 44.9% [39.1, 50.9] (n = 539) | 12.8% [9.4, 17.2] (n = 539) |  |
| undead_ghoul | Undead | MODERATE | 19 | 372 | 239 | 47.7% [39.2, 56.4] (n = 239) | 46.2% [39.5, 53.1] (n = 372) | 100.0% [98.4, 100.0] (n = 239) | 27.6% [20.5, 36.0] (n = 239) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1140 | 865 | 47.5% [43.1, 51.9] (n = 865) | 45.1% [41.5, 48.7] (n = 1140) | 49.1% [44.7, 53.6] (n = 865) | 9.9% [7.5, 13.0] (n = 865) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 168 | 70 | 47.1% [31.8, 63.0] (n = 70) | 45.8% [35.9, 56.1] (n = 168) | 78.6% [62.8, 88.9] (n = 70) | 14.3% [6.3, 29.4] (n = 70) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 180 | 98 | 46.9% [33.9, 60.4] (n = 98) | 48.3% [38.8, 58.0] (n = 180) | 53.1% [39.5, 66.2] (n = 98) | 14.3% [7.3, 26.0] (n = 98) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 506 | 382 | 46.9% [40.0, 53.8] (n = 382) | 55.7% [49.8, 61.5] (n = 506) | 44.8% [37.8, 51.9] (n = 382) | 9.9% [6.5, 14.8] (n = 382) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 144 | 60 | 46.7% [30.7, 63.3] (n = 60) | 47.2% [36.4, 58.3] (n = 144) | 0.0% [0.0, 6.0] (n = 60) | 0.0% [0.0, 6.0] (n = 60) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 170 | 99 | 46.5% [33.4, 60.1] (n = 99) | 49.4% [39.4, 59.5] (n = 170) | 98.0% [89.4, 99.6] (n = 99) | 12.1% [5.7, 24.0] (n = 99) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 74 | 41 | 46.3% [27.2, 66.6] (n = 41) | 60.8% [45.5, 74.3] (n = 74) | 51.2% [31.3, 70.8] (n = 41) | 14.6% [5.1, 35.3] (n = 41) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 174 | 67 | 46.3% [31.0, 62.2] (n = 67) | 47.7% [37.6, 58.0] (n = 174) | 53.7% [37.5, 69.2] (n = 67) | 11.9% [5.0, 25.8] (n = 67) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 586 | 512 | 45.5% [39.5, 51.6] (n = 512) | 53.4% [48.0, 58.7] (n = 586) | 14.8% [11.0, 19.7] (n = 512) | 1.8% [0.7, 4.1] (n = 512) |  |
| undead_revenant | Undead | MODERATE | 19 | 158 | 73 | 45.2% [30.3, 61.0] (n = 73) | 50.0% [39.4, 60.6] (n = 158) | 26.0% [14.7, 41.9] (n = 73) | 13.7% [6.0, 28.3] (n = 73) |  |
| undead_restless_shade | Undead | WEAK | 21 | 510 | 458 | 44.8% [38.4, 51.3] (n = 458) | 51.2% [45.2, 57.1] (n = 510) | 86.5% [81.4, 90.3] (n = 458) | 12.2% [8.7, 17.0] (n = 458) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 298 | 208 | 44.7% [35.6, 54.2] (n = 208) | 48.0% [40.2, 55.9] (n = 298) | 41.3% [32.4, 50.9] (n = 208) | 3.8% [1.5, 9.5] (n = 208) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 362 | 224 | 44.6% [36.2, 53.4] (n = 224) | 46.4% [39.5, 53.4] (n = 362) | 99.1% [95.1, 99.8] (n = 224) | 25.9% [19.2, 34.0] (n = 224) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 320 | 202 | 44.1% [34.9, 53.7] (n = 202) | 48.4% [41.1, 55.8] (n = 320) | 45.5% [36.1, 55.3] (n = 202) | 7.9% [4.2, 14.6] (n = 202) |  |
| beast_silverback | Beast | MODERATE | 20 | 322 | 226 | 43.8% [35.2, 52.8] (n = 226) | 47.5% [40.1, 55.0] (n = 322) | 36.7% [28.5, 45.8] (n = 226) | 10.6% [6.2, 17.6] (n = 226) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 332 | 151 | 43.0% [32.7, 54.1] (n = 151) | 39.8% [32.9, 47.0] (n = 332) | 14.6% [8.3, 24.3] (n = 151) | 4.0% [1.4, 11.1] (n = 151) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 376 | 170 | 42.4% [32.6, 52.7] (n = 170) | 38.8% [32.4, 45.7] (n = 376) | 100.0% [97.8, 100.0] (n = 170) | 11.4% [6.3, 19.9] (n = 166) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 842 | 841 | 42.3% [37.8, 47.0] (n = 841) | 54.4% [49.9, 58.8] (n = 842) | 14.0% [11.0, 17.7] (n = 841) | 2.7% [1.6, 4.7] (n = 841) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 344 | 250 | 41.2% [33.0, 49.9] (n = 250) | 48.0% [40.8, 55.2] (n = 344) | 23.6% [17.0, 31.7] (n = 250) | 4.0% [1.7, 9.0] (n = 250) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 332 | 171 | 40.9% [31.2, 51.5] (n = 171) | 43.7% [36.5, 51.1] (n = 332) | 0.0% [0.0, 2.2] (n = 171) | 0.0% [0.0, 2.2] (n = 171) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1230 | 1132 | 40.5% [36.8, 44.4] (n = 1132) | 42.9% [39.4, 46.5] (n = 1230) | 94.3% [92.1, 96.0] (n = 1132) | 16.2% [13.5, 19.2] (n = 1132) | low |
| mage_battle_mage | Mage | WEAK | 21 | 574 | 513 | 40.4% [34.7, 46.3] (n = 513) | 46.0% [40.7, 51.4] (n = 574) | 15.4% [11.5, 20.3] (n = 513) | 2.7% [1.3, 5.5] (n = 513) |  |
| demon_night_terror | Demon | MODERATE | 19 | 384 | 164 | 39.0% [29.5, 49.4] (n = 164) | 40.9% [34.6, 47.5] (n = 384) | 34.1% [24.9, 44.8] (n = 164) | 13.4% [7.9, 22.0] (n = 164) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 768 | 764 | 39.0% [34.4, 43.8] (n = 764) | 49.7% [45.1, 54.4] (n = 768) | 13.6% [10.6, 17.4] (n = 764) | 1.8% [0.9, 3.7] (n = 764) | low |
| pirate_tide_raider | Pirate | MODERATE | 20 | 306 | 203 | 38.9% [30.1, 48.5] (n = 203) | 48.0% [40.5, 55.7] (n = 306) | 9.9% [5.4, 17.2] (n = 203) | 3.9% [1.5, 9.7] (n = 203) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 894 | 894 | 37.8% [33.6, 42.2] (n = 894) | 51.0% [46.6, 55.4] (n = 894) | 3.7% [2.3, 5.8] (n = 894) | 0.9% [0.3, 2.3] (n = 894) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 594 | 529 | 35.5% [30.1, 41.4] (n = 529) | 48.8% [43.6, 54.0] (n = 594) | 17.8% [13.6, 22.8] (n = 529) | 2.5% [1.2, 5.0] (n = 529) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 14 | 3 | 33.3% [5.0, 82.7] (n = 3) | 64.3% [32.4, 87.1] (n = 14) | 100.0% [43.9, 100.0] (n = 3) | 66.7% [17.3, 95.0] (n = 3) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1726 | 1716 | 31.9% [29.0, 34.9] (n = 1716) | 40.7% [37.9, 43.5] (n = 1726) | 9.3% [7.6, 11.4] (n = 1716) | 0.4% [0.2, 1.1] (n = 1716) | low |
| mage_alchemist | Mage | STRONG | 18 | 52 | 19 | 31.6% [11.4, 62.2] (n = 19) | 50.0% [32.1, 67.9] (n = 52) | 100.0% [83.2, 100.0] (n = 19) | 21.1% [6.0, 52.7] (n = 19) |  |
| undead_banshee | Undead | STRONG | 18 | 56 | 23 | 30.4% [12.2, 58.0] (n = 23) | 46.4% [30.1, 63.6] (n = 56) | 91.3% [63.6, 98.4] (n = 23) | 21.7% [7.6, 48.4] (n = 23) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 166 | 101 | 29.7% [19.0, 43.2] (n = 101) | 38.6% [28.9, 49.2] (n = 166) | 15.8% [8.3, 28.2] (n = 101) | 2.0% [0.4, 10.4] (n = 101) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 212 | 95 | 29.5% [18.8, 43.0] (n = 95) | 45.8% [36.7, 55.1] (n = 212) | 100.0% [96.1, 100.0] (n = 95) | 11.6% [5.8, 21.8] (n = 95) |  |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 509 | 27.7% [22.5, 33.5] (n = 509) | 42.5% [37.1, 48.1] (n = 548) | 40.5% [34.6, 46.7] (n = 509) | 6.7% [4.2, 10.4] (n = 509) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 352 | 143 | 27.3% [18.5, 38.3] (n = 143) | 32.4% [26.1, 39.4] (n = 352) | 18.2% [11.0, 28.7] (n = 143) | 2.1% [0.5, 7.7] (n = 143) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 300 | 159 | 26.4% [18.0, 37.0] (n = 159) | 36.0% [28.9, 43.7] (n = 300) | 17.6% [10.9, 27.3] (n = 159) | 3.8% [1.3, 10.5] (n = 159) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 172 | 86 | 24.4% [14.2, 38.7] (n = 86) | 51.2% [41.0, 61.2] (n = 172) | 20.9% [11.4, 35.2] (n = 86) | 4.7% [1.3, 15.5] (n = 86) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 178 | 84 | 22.6% [13.0, 36.4] (n = 84) | 35.4% [26.6, 45.3] (n = 178) | 100.0% [95.6, 100.0] (n = 84) | 6.0% [2.0, 16.6] (n = 84) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 374 | 164 | 22.6% [15.2, 32.1] (n = 164) | 41.2% [34.6, 48.1] (n = 374) | 96.3% [89.8, 98.7] (n = 164) | 13.4% [7.9, 21.9] (n = 164) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 130 | 56 | 21.4% [10.2, 39.4] (n = 56) | 33.8% [24.0, 45.4] (n = 130) | 35.7% [21.0, 53.8] (n = 56) | 7.1% [2.0, 22.6] (n = 56) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 186 | 82 | 18.3% [9.6, 32.0] (n = 82) | 50.5% [41.0, 60.1] (n = 186) | 0.0% [0.0, 4.5] (n = 82) | 0.0% [0.0, 4.5] (n = 82) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 214 | 97 | 17.5% [9.5, 30.2] (n = 97) | 42.5% [33.7, 51.9] (n = 214) | 0.0% [0.0, 3.8] (n = 97) | 0.0% [0.0, 3.8] (n = 97) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 60 | 28 | 14.3% [4.0, 39.9] (n = 28) | 36.7% [21.9, 54.5] (n = 60) | 28.6% [11.7, 54.7] (n = 28) | 7.1% [1.3, 31.5] (n = 28) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 150 | 65 | 9.2% [3.2, 23.9] (n = 65) | 34.7% [25.4, 45.3] (n = 150) | 0.0% [0.0, 5.6] (n = 65) | 0.0% [0.0, 5.6] (n = 65) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 46 | 12 | 0.0% [0.0, 24.2] (n = 12) | 21.7% [10.2, 40.5] (n = 46) | 33.3% [9.9, 69.4] (n = 12) | 0.0% [0.0, 24.2] (n = 12) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 12 | 2 | 0.0% [0.0, 65.8] (n = 2) | 33.3% [9.7, 70.0] (n = 12) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 4 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 49.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 2 | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1648 | 55.2% [52.1, 58.3] (n = 1648) | 29.4% [26.5, 32.5] (n = 1648) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| beast-pack-call | Beast | 8 | 100.0% [67.6, 100.0] (n = 8) | 50.0% [15.0, 85.0] (n = 8) |
| beast-savage-bite | Beast | 4 | 50.0% [9.4, 90.6] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| demon-blood-pact | Demon | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| demon-damnation | Demon | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| demon-hex-of-ruin | Demon | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| flame-blade | universal | 3108 | 55.2% [53.1, 57.3] (n = 3108) | 33.6% [31.5, 35.7] (n = 3108) |
| iron-fortress | universal | 3186 | 46.9% [44.8, 49.1] (n = 3186) | 24.7% [22.7, 26.7] (n = 3186) |
| knight-aegis | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| knight-hold-the-line | Knight | 6 | 33.3% [6.1, 79.2] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| knight-rally-banner | Knight | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| lightning-dash | universal | 1586 | 54.8% [51.6, 58.0] (n = 1586) | 27.6% [24.8, 30.6] (n = 1586) |
| mage-arcane-surge | Mage | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| mage-counterspell | Mage | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| mage-transmutation | Mage | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| mirror-curse | universal | 1586 | 37.2% [34.1, 40.4] (n = 1586) | 16.1% [13.7, 18.7] (n = 1586) |
| ninja-assassins-mark | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| ninja-shadow-feint | Ninja | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| ninja-smoke-screen | Ninja | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| pirate-broadside | Pirate | 16 | 75.0% [40.9, 92.9] (n = 16) | 0.0% [0.0, 19.4] (n = 16) |
| pirate-plunder | Pirate | 18 | 72.2% [42.3, 90.2] (n = 18) | 22.2% [6.3, 54.7] (n = 18) |
| pirate-victory-rum | Pirate | 14 | 57.1% [25.0, 84.2] (n = 14) | 28.6% [8.2, 64.1] (n = 14) |
| samurai-focused-strike | Samurai | 8 | 0.0% [0.0, 32.4] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |
| samurai-perfect-parry | Samurai | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| samurai-unwavering-blade | Samurai | 4 | 100.0% [51.0, 100.0] (n = 4) | 100.0% [51.0, 100.0] (n = 4) |
| spell-shield | universal | 1584 | 37.5% [34.4, 40.7] (n = 1584) | 10.3% [8.4, 12.6] (n = 1584) |
| time-snare | universal | 1526 | 51.8% [48.5, 55.2] (n = 1526) | 25.2% [22.3, 28.3] (n = 1526) |
| undead-deathless | Undead | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| undead-grave-chill | Undead | 12 | 83.3% [43.6, 97.0] (n = 12) | 0.0% [0.0, 24.2] (n = 12) |
| undead-raise-the-fallen | Undead | 12 | 100.0% [75.8, 100.0] (n = 12) | 0.0% [0.0, 24.2] (n = 12) |
| weakening-curse | universal | 1628 | 56.8% [53.5, 59.9] (n = 1628) | 27.3% [24.5, 30.3] (n = 1628) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 15887 |
| Duels per set | 3: 1302 (32.6%); 4: 1509 (37.7%); 5: 1189 (29.7%) |
| Seat 1 wins the set | 49.9% [49.6, 50.2] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.2] (n = 15887) |
| Initial marker holder wins the set | 50.3% [50.0, 50.6] (n = 4000) |
| Marker holder wins a duel | 50.9% [50.7, 51.1] (n = 15887) |
| Tie-breaks | FINAL_SPEED: 862 (5.4%); NONE: 14759 (92.9%); PRIORITY_MARKER: 266 (1.7%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16706 | 5918 | 4645 | 49.3% [47.3, 51.3] (n = 4645) |
| Demon | 18322 | 5092 | 4021 | 48.8% [46.6, 51.0] (n = 4021) |
| Knight | 12002 | 3856 | 2952 | 64.6% [62.2, 67.0] (n = 2952) |
| Mage | 11846 | 3814 | 2983 | 47.0% [44.5, 49.6] (n = 2983) |
| Ninja | 12770 | 4270 | 3459 | 46.1% [43.7, 48.4] (n = 3459) |
| Pirate | 12482 | 4256 | 3447 | 51.1% [48.8, 53.4] (n = 3447) |
| Samurai | 18448 | 6646 | 5291 | 42.0% [40.2, 43.9] (n = 5291) |
| Undead | 17424 | 6148 | 4976 | 55.2% [53.4, 56.9] (n = 4976) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 18 | 11.1% [2.0, 43.5] (n = 18) |
| 2+1+1+1 | 278 | 14.4% [9.6, 21.0] (n = 278) |
| 2+2+1 | 954 | 28.9% [25.4, 32.8] (n = 954) |
| 3+1+1 | 814 | 30.3% [26.4, 34.6] (n = 814) |
| 3+2 | 2212 | 47.8% [45.4, 50.3] (n = 2212) |
| 4+1 | 1848 | 47.1% [44.3, 49.8] (n = 1848) |
| 5 | 1876 | 80.3% [78.0, 82.5] (n = 1876) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 4834 |
| partnership qualifies | 1354 |
| two factions with two fighters, not partners | 1812 |

| Deck archetype | Set win rate |
|---|---|
| duo | 72.4% [69.6, 75.1] (n = 1604) |
| pair-duo | 65.3% [62.4, 68.1] (n = 1638) |
| quad | 39.9% [37.0, 43.0] (n = 1610) |
| random | 32.2% [29.4, 35.2] (n = 1594) |
| ready | 39.3% [36.4, 42.4] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 31774 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6212 | 19.6% | 6148 | 0 | 64 | 38.5% [36.9, 40.1] (n = 6212) |
| tier II | 15931 | 50.1% | 15931 | 0 | 0 | 49.2% [48.4, 50.0] (n = 15931) |
| tier III | 7353 | 23.1% | 7353 | 0 | 0 | 67.0% [65.6, 68.4] (n = 7353) |
| partnership | 5363 | 16.9% | 5336 | 0 | 27 | 52.6% [50.8, 54.4] (n = 5363) |
| pair same-faction | 8846 | 27.8% | 8846 | 0 | 0 | 49.7% [49.2, 50.3] (n = 8846) |
| pair cross-faction | 2289 | 7.2% | 2275 | 0 | 14 | 42.4% [39.8, 45.0] (n = 2289) |
| chain 1-faction | 9784 | 30.8% | 9784 | 0 | 0 | 58.6% [57.9, 59.4] (n = 9784) |
| chain 2-faction | 101 | 0.3% | 101 | 0 | 0 | 55.4% [42.1, 68.0] (n = 101) |
| chain 3-faction | 43 | 0.1% | 43 | 0 | 0 | 44.2% [26.0, 64.1] (n = 43) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 11135 / 9928 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 111 (1.1%); pair same-faction: 9784 (98.5%) |
| Most selected synergies | samurai-dojo-ii (3006), undead-horde-ii (2633), beast-wild-pack-ii (2552), demon-legion-ii (1961), thousand-cuts (1641), ninja-pack-ii (1633), pirate-crew-ii (1600), army-of-the-dead (1524) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1371 (4.3%); 1: 8893 (28.0%); 2: 17501 (55.1%); 3: 4009 (12.6%) |
| Duel win rate with 0 synergies | 28.8% [26.0, 31.9] (n = 1371) |
| Duel win rate with 1 synergies | 43.8% [43.0, 44.6] (n = 8893) |
| Duel win rate with 2 synergies | 54.4% [53.8, 55.0] (n = 17501) |
| Duel win rate with 3 synergies | 51.7% [49.7, 53.8] (n = 4009) |
| Applied effects on a fighter | mean 3.84, sd 1.76 |
| Own sources with an applied effect | mean 2.61, sd 1.08 |
| Own synergies decided the duel (winner flips without them) | 35.8% [35.2, 36.3] (n = 30403) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 32; magic card: 14; own ability: 32; own magic: 14 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 258 (1.6%); no counter: 6931 (43.6%); one side's counter bonus applied: 8698 (54.7%) |
| The sole counter bonus wins the duel | 79.4% [78.1, 80.6] (n = 8698) |
| Counter cycle | normal: 15887 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 35.6% [35.3, 36.0] (n = 31774) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11318) |
| Own magic decided the duel | 21.2% [20.3, 22.1] (n = 11304) |
| Suppressed committed magic | armor-shatter: 40; beast-pack-call: 2; beast-savage-bite: 2; demon-blood-pact: 4; demon-damnation: 8; demon-hex-of-ruin: 4; flame-blade: 86; iron-fortress: 32; knight-aegis: 6; knight-hold-the-line: 2; knight-rally-banner: 6; lightning-dash: 27; mage-transmutation: 4; mirror-curse: 31; ninja-assassins-mark: 6; ninja-smoke-screen: 4; pirate-broadside: 4; pirate-plunder: 4; pirate-victory-rum: 2; samurai-focused-strike: 2; samurai-perfect-parry: 4; samurai-unwavering-blade: 4; spell-shield: 29; time-snare: 20; undead-deathless: 4; undead-grave-chill: 10; weakening-curse: 23 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 897 | 45.0% [40.8, 49.3] (n = 897) |
| beast-feral-rage | 93 | 78.5% [65.1, 87.7] (n = 93) |
| beast-pack-call | 88 | 90.9% [79.2, 96.3] (n = 88) |
| beast-savage-bite | 110 | 70.9% [58.4, 80.9] (n = 110) |
| demon-blood-pact | 96 | 66.7% [52.5, 78.3] (n = 96) |
| demon-damnation | 93 | 72.0% [57.9, 82.9] (n = 93) |
| demon-hex-of-ruin | 122 | 83.6% [71.3, 91.3] (n = 122) |
| flame-blade | 2351 | 45.9% [43.5, 48.4] (n = 2351) |
| iron-fortress | 1436 | 42.1% [38.9, 45.3] (n = 1436) |
| knight-aegis | 98 | 67.3% [53.4, 78.8] (n = 98) |
| knight-hold-the-line | 91 | 90.1% [78.5, 95.8] (n = 91) |
| knight-rally-banner | 93 | 93.5% [82.7, 97.8] (n = 93) |
| lightning-dash | 819 | 47.4% [42.8, 52.0] (n = 819) |
| mage-arcane-surge | 106 | 81.1% [68.7, 89.4] (n = 106) |
| mage-counterspell | 123 | 83.7% [72.6, 90.9] (n = 123) |
| mage-transmutation | 97 | 57.7% [44.2, 70.2] (n = 97) |
| mirror-curse | 837 | 38.2% [33.9, 42.7] (n = 837) |
| ninja-assassins-mark | 100 | 64.0% [49.7, 76.2] (n = 100) |
| ninja-shadow-feint | 108 | 53.7% [40.4, 66.5] (n = 108) |
| ninja-smoke-screen | 98 | 65.3% [51.3, 77.1] (n = 98) |
| pirate-broadside | 128 | 67.2% [54.8, 77.6] (n = 128) |
| pirate-plunder | 102 | 80.4% [67.5, 89.0] (n = 102) |
| pirate-victory-rum | 106 | 67.9% [54.5, 78.9] (n = 106) |
| samurai-focused-strike | 112 | 58.0% [45.1, 70.0] (n = 112) |
| samurai-perfect-parry | 124 | 60.5% [48.4, 71.4] (n = 124) |
| samurai-unwavering-blade | 103 | 71.8% [58.6, 82.1] (n = 103) |
| spell-shield | 825 | 35.5% [31.3, 40.0] (n = 825) |
| time-snare | 789 | 48.2% [43.4, 52.9] (n = 789) |
| undead-deathless | 115 | 57.4% [44.8, 69.1] (n = 115) |
| undead-grave-chill | 116 | 75.0% [62.9, 84.1] (n = 116) |
| undead-raise-the-fallen | 116 | 66.4% [53.9, 76.9] (n = 116) |
| weakening-curse | 826 | 45.5% [41.0, 50.2] (n = 826) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 3010 (18.9%); chaotic-battlefield: 3260 (20.5%); heavy-fog: 3181 (20.0%); knights-kingdom: 3168 (19.9%); wind-festival: 3268 (20.6%) |
| Chosen by the previous loser | blood-moon: 2244; chaotic-battlefield: 2454; heavy-fog: 2335; knights-kingdom: 2400; wind-festival: 2454 |
| The chooser wins the duel | 45.6% [44.4, 46.9] (n = 11887) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.61, sd 5.71; max 68 |
| Loser's power | mean 31.62, sd 4.94 |
| Margin | mean 5.00, sd 4.15; max 28 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 34 / 38 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 10 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 51.1% [50.5, 51.6] (n = 17696) |
| strength MODERATE | 47.2% [46.3, 48.2] (n = 10708) |
| strength STRONG | 53.7% [51.0, 56.3] (n = 2430) |
| strength EXCEPTIONAL | 52.2% [48.0, 56.5] (n = 940) |
| stat total 15 | 53.2% [47.6, 58.7] (n = 564) |
| stat total 16 | 50.8% [43.8, 57.8] (n = 376) |
| stat total 17 | 44.9% [38.4, 51.5] (n = 408) |
| stat total 18 | 55.4% [52.6, 58.3] (n = 2022) |
| stat total 19 | 46.6% [45.4, 47.9] (n = 7796) |
| stat total 20 | 48.9% [46.5, 51.3] (n = 2912) |
| stat total 21 | 52.3% [51.5, 53.2] (n = 13617) |
| stat total 22 | 46.8% [45.0, 48.6] (n = 4079) |
| submitted stance ATTACK | 48.1% [47.4, 48.7] (n = 18398) |
| submitted stance DEFENSE | 61.9% [60.7, 63.2] (n = 7983) |
| submitted stance SPEED | 38.9% [37.3, 40.6] (n = 5393) |
| Own ability decisive (all fighters) | 13.2% [12.7, 13.7] (n = 31742) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 128 | 99 | 94.9% [85.7, 98.3] (n = 99) | 62.5% [50.2, 73.3] (n = 128) | 100.0% [96.3, 100.0] (n = 99) | 66.7% [52.8, 78.1] (n = 99) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 98 | 62 | 90.3% [75.1, 96.7] (n = 62) | 77.6% [64.1, 87.0] (n = 98) | 96.8% [83.8, 99.4] (n = 62) | 46.8% [30.8, 63.5] (n = 62) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 146 | 87 | 85.1% [72.0, 92.6] (n = 87) | 76.7% [66.1, 84.8] (n = 146) | 97.7% [88.1, 99.6] (n = 87) | 13.8% [6.5, 27.0] (n = 87) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 318 | 238 | 84.9% [77.4, 90.2] (n = 238) | 75.5% [68.3, 81.5] (n = 318) | 97.5% [92.8, 99.1] (n = 238) | 17.4% [11.7, 25.1] (n = 236) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 204 | 170 | 77.6% [67.7, 85.2] (n = 170) | 65.7% [56.1, 74.2] (n = 204) | 78.8% [69.0, 86.2] (n = 170) | 18.2% [11.5, 27.7] (n = 170) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 440 | 383 | 75.2% [68.8, 80.6] (n = 383) | 60.9% [54.6, 66.8] (n = 440) | 96.1% [92.4, 98.0] (n = 383) | 20.6% [15.7, 26.6] (n = 383) | high |
| pirate_gold_tooth | Pirate | STRONG | 18 | 160 | 100 | 74.0% [60.4, 84.1] (n = 100) | 57.5% [46.7, 67.6] (n = 160) | 92.0% [81.2, 96.8] (n = 100) | 48.0% [34.8, 61.5] (n = 100) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 80 | 44 | 72.7% [51.8, 86.9] (n = 44) | 55.0% [39.8, 69.3] (n = 80) | 100.0% [92.0, 100.0] (n = 44) | 72.7% [51.8, 86.9] (n = 44) |  |
| mage_storm_caller | Mage | STRONG | 18 | 146 | 102 | 71.6% [58.1, 82.0] (n = 102) | 51.4% [40.5, 62.1] (n = 146) | 98.0% [89.7, 99.7] (n = 102) | 34.3% [23.1, 47.6] (n = 102) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 210 | 180 | 70.6% [60.8, 78.7] (n = 180) | 66.2% [57.4, 74.0] (n = 210) | 98.9% [94.0, 99.8] (n = 180) | 11.1% [6.2, 19.2] (n = 180) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 430 | 362 | 69.6% [62.8, 75.7] (n = 362) | 58.1% [51.7, 64.3] (n = 430) | 59.4% [52.1, 66.3] (n = 362) | 23.8% [18.3, 30.3] (n = 362) | high |
| undead_lich | Undead | EXCEPTIONAL | 15 | 90 | 62 | 67.7% [50.1, 81.4] (n = 62) | 65.6% [51.1, 77.6] (n = 90) | 100.0% [94.2, 100.0] (n = 62) | 48.4% [32.0, 65.2] (n = 62) |  |
| undead_grave_digger | Undead | WEAK | 21 | 956 | 773 | 67.7% [63.0, 72.0] (n = 773) | 50.0% [45.9, 54.1] (n = 956) | 33.4% [28.9, 38.2] (n = 773) | 11.4% [8.7, 14.8] (n = 773) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 216 | 149 | 67.1% [55.9, 76.6] (n = 149) | 68.1% [59.0, 75.9] (n = 216) | 44.3% [33.6, 55.6] (n = 149) | 10.7% [5.5, 19.8] (n = 149) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 466 | 391 | 67.0% [60.5, 72.9] (n = 391) | 60.9% [55.0, 66.6] (n = 466) | 15.3% [10.9, 21.1] (n = 391) | 6.6% [3.9, 11.1] (n = 391) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 498 | 454 | 66.3% [60.0, 72.0] (n = 454) | 59.6% [53.7, 65.3] (n = 498) | 96.9% [93.8, 98.5] (n = 454) | 24.0% [19.1, 29.7] (n = 454) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 220 | 171 | 66.1% [55.6, 75.2] (n = 171) | 49.5% [40.6, 58.5] (n = 220) | 94.2% [87.0, 97.5] (n = 171) | 26.3% [18.3, 36.3] (n = 171) | high |
| beast_cave_bear | Beast | WEAK | 21 | 360 | 296 | 65.2% [57.1, 72.6] (n = 296) | 60.0% [53.0, 66.6] (n = 360) | 98.6% [95.2, 99.6] (n = 296) | 16.6% [11.4, 23.4] (n = 296) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 440 | 379 | 64.1% [57.3, 70.4] (n = 379) | 65.0% [58.8, 70.7] (n = 440) | 13.5% [9.4, 18.9] (n = 379) | 2.9% [1.4, 6.1] (n = 379) | high |
| knight_iron_charger | Knight | WEAK | 21 | 448 | 373 | 63.5% [56.6, 70.0] (n = 373) | 65.8% [59.6, 71.6] (n = 448) | 5.9% [3.3, 10.2] (n = 373) | 0.0% [0.0, 1.0] (n = 373) | high |
| demon_soul_taker | Demon | STRONG | 18 | 166 | 113 | 61.9% [49.4, 73.0] (n = 113) | 63.9% [53.5, 73.0] (n = 166) | 95.6% [87.5, 98.5] (n = 113) | 25.7% [16.3, 37.9] (n = 113) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 80 | 42 | 61.9% [40.9, 79.3] (n = 42) | 62.5% [47.0, 75.8] (n = 80) | 100.0% [91.6, 100.0] (n = 42) | 52.4% [32.4, 71.7] (n = 42) |  |
| undead_grave_warden | Undead | STRONG | 18 | 134 | 107 | 61.7% [48.3, 73.5] (n = 107) | 60.4% [48.6, 71.2] (n = 134) | 100.0% [96.5, 100.0] (n = 107) | 20.6% [11.9, 33.2] (n = 107) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 304 | 198 | 61.6% [51.8, 70.6] (n = 198) | 41.1% [33.7, 48.9] (n = 304) | 98.0% [92.9, 99.4] (n = 198) | 33.8% [25.4, 43.5] (n = 198) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 416 | 374 | 61.2% [54.2, 67.8] (n = 374) | 51.4% [45.0, 57.8] (n = 416) | 40.9% [34.0, 48.2] (n = 374) | 11.6% [7.8, 16.9] (n = 370) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 86 | 56 | 60.7% [42.4, 76.4] (n = 56) | 54.7% [40.5, 68.1] (n = 86) | 96.4% [82.3, 99.4] (n = 56) | 57.1% [39.1, 73.5] (n = 56) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 1302 | 1096 | 60.7% [56.8, 64.5] (n = 1096) | 48.5% [45.0, 51.9] (n = 1302) | 0.0% [0.0, 0.3] (n = 1096) | 0.0% [0.0, 0.3] (n = 1096) | high |
| mage_chronomancer | Mage | STRONG | 17 | 104 | 68 | 60.3% [43.9, 74.7] (n = 68) | 48.1% [35.1, 61.3] (n = 104) | 97.1% [85.1, 99.5] (n = 68) | 22.1% [11.5, 38.0] (n = 68) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 96 | 50 | 60.0% [40.7, 76.6] (n = 50) | 71.9% [58.1, 82.5] (n = 96) | 100.0% [92.9, 100.0] (n = 50) | 28.0% [14.3, 47.6] (n = 50) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 86 | 45 | 60.0% [40.4, 76.9] (n = 45) | 68.6% [53.9, 80.3] (n = 86) | 100.0% [92.1, 100.0] (n = 45) | 41.5% [23.6, 61.9] (n = 41) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 186 | 122 | 59.8% [47.6, 71.0] (n = 122) | 58.1% [48.1, 67.4] (n = 186) | 65.6% [53.0, 76.3] (n = 122) | 10.7% [5.3, 20.4] (n = 122) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 492 | 393 | 59.8% [52.9, 66.3] (n = 393) | 42.3% [36.6, 48.2] (n = 492) | 93.1% [88.7, 95.9] (n = 393) | 24.4% [19.2, 30.6] (n = 393) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 100 | 59 | 59.3% [42.8, 74.0] (n = 59) | 65.0% [52.2, 76.0] (n = 100) | 93.2% [78.3, 98.1] (n = 59) | 40.7% [26.0, 57.2] (n = 59) |  |
| mage_alchemist | Mage | STRONG | 18 | 120 | 78 | 59.0% [43.2, 73.1] (n = 78) | 60.0% [47.6, 71.3] (n = 120) | 97.4% [86.8, 99.5] (n = 78) | 23.1% [12.6, 38.5] (n = 78) |  |
| beast_silverback | Beast | MODERATE | 20 | 322 | 258 | 58.5% [50.2, 66.4] (n = 258) | 57.8% [50.2, 64.9] (n = 322) | 27.9% [21.2, 35.8] (n = 258) | 9.7% [5.8, 15.7] (n = 258) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 314 | 253 | 58.5% [49.8, 66.7] (n = 253) | 51.6% [43.9, 59.2] (n = 314) | 76.7% [68.6, 83.2] (n = 253) | 18.2% [12.5, 25.7] (n = 253) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 468 | 409 | 58.2% [51.6, 64.5] (n = 409) | 55.8% [49.6, 61.8] (n = 468) | 98.8% [96.3, 99.6] (n = 409) | 14.2% [10.2, 19.4] (n = 409) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 204 | 149 | 57.7% [46.6, 68.1] (n = 149) | 50.0% [40.7, 59.3] (n = 204) | 67.1% [56.0, 76.6] (n = 149) | 28.2% [19.5, 38.9] (n = 149) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 140 | 104 | 56.7% [43.4, 69.2] (n = 104) | 47.1% [36.1, 58.5] (n = 140) | 100.0% [96.4, 100.0] (n = 104) | 27.9% [17.9, 40.8] (n = 104) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 188 | 56.4% [46.6, 65.7] (n = 188) | 50.9% [42.2, 59.5] (n = 228) | 96.8% [91.0, 98.9] (n = 188) | 22.9% [15.6, 32.2] (n = 188) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 200 | 155 | 56.1% [45.4, 66.4] (n = 155) | 59.0% [49.5, 67.9] (n = 200) | 69.7% [58.8, 78.8] (n = 155) | 21.9% [14.3, 32.1] (n = 155) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 430 | 344 | 56.1% [48.7, 63.2] (n = 344) | 48.4% [41.9, 54.9] (n = 430) | 65.7% [58.3, 72.4] (n = 344) | 13.4% [9.2, 19.1] (n = 344) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 234 | 182 | 56.0% [45.9, 65.7] (n = 182) | 48.7% [40.0, 57.5] (n = 234) | 91.2% [83.6, 95.5] (n = 182) | 37.9% [28.5, 48.3] (n = 174) |  |
| undead_bone_archer | Undead | WEAK | 21 | 402 | 341 | 56.0% [48.5, 63.3] (n = 341) | 56.0% [49.3, 62.4] (n = 402) | 59.5% [52.0, 66.6] (n = 341) | 17.9% [12.9, 24.3] (n = 341) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 888 | 729 | 55.6% [50.4, 60.6] (n = 729) | 47.4% [43.1, 51.7] (n = 888) | 98.4% [96.5, 99.2] (n = 729) | 18.9% [15.4, 23.0] (n = 729) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 380 | 328 | 55.5% [47.9, 62.8] (n = 328) | 51.6% [44.8, 58.3] (n = 380) | 67.7% [60.0, 74.5] (n = 328) | 16.5% [11.5, 22.9] (n = 328) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 164 | 139 | 55.4% [43.9, 66.3] (n = 139) | 48.8% [38.4, 59.3] (n = 164) | 46.8% [35.8, 58.0] (n = 139) | 16.5% [9.7, 26.8] (n = 139) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 126 | 78 | 55.1% [40.0, 69.4] (n = 78) | 70.6% [58.6, 80.4] (n = 126) | 100.0% [95.3, 100.0] (n = 78) | 43.6% [29.6, 58.6] (n = 78) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 446 | 392 | 55.1% [48.3, 61.7] (n = 392) | 48.7% [42.4, 54.9] (n = 446) | 50.5% [43.4, 57.6] (n = 392) | 17.3% [12.7, 23.3] (n = 392) |  |
| mage_star_sage | Mage | MODERATE | 20 | 282 | 217 | 53.5% [44.2, 62.5] (n = 217) | 47.2% [39.2, 55.3] (n = 282) | 47.0% [38.0, 56.2] (n = 217) | 17.5% [11.7, 25.4] (n = 217) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 442 | 385 | 53.0% [46.1, 59.8] (n = 385) | 58.6% [52.2, 64.7] (n = 442) | 42.9% [36.0, 50.0] (n = 385) | 15.1% [10.8, 20.7] (n = 385) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 284 | 222 | 52.7% [43.6, 61.6] (n = 222) | 49.3% [41.4, 57.2] (n = 284) | 95.9% [90.7, 98.3] (n = 222) | 28.4% [20.9, 37.3] (n = 222) |  |
| beast_wild_boar | Beast | WEAK | 21 | 418 | 356 | 52.2% [45.1, 59.3] (n = 356) | 51.2% [44.7, 57.7] (n = 418) | 20.8% [15.5, 27.3] (n = 356) | 10.4% [6.7, 15.7] (n = 356) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 94 | 54 | 51.9% [34.3, 69.0] (n = 54) | 54.3% [40.7, 67.2] (n = 94) | 96.3% [81.7, 99.3] (n = 54) | 33.3% [19.1, 51.5] (n = 54) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 139 | 51.8% [40.7, 62.7] (n = 139) | 51.0% [41.8, 60.1] (n = 200) | 99.3% [96.0, 99.9] (n = 139) | 22.3% [14.3, 33.1] (n = 139) |  |
| beast_den_mother | Beast | MODERATE | 20 | 290 | 232 | 51.3% [42.6, 59.9] (n = 232) | 54.1% [46.3, 61.8] (n = 290) | 78.4% [70.0, 85.1] (n = 232) | 9.5% [5.5, 16.0] (n = 232) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 206 | 141 | 51.1% [39.8, 62.2] (n = 141) | 56.8% [47.4, 65.7] (n = 206) | 58.2% [46.7, 68.8] (n = 141) | 5.7% [2.4, 13.1] (n = 141) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 480 | 409 | 50.6% [44.0, 57.2] (n = 409) | 43.5% [37.7, 49.6] (n = 480) | 19.1% [14.3, 25.0] (n = 409) | 4.9% [2.7, 8.8] (n = 409) |  |
| undead_ghoul | Undead | MODERATE | 19 | 576 | 496 | 50.6% [44.6, 56.6] (n = 496) | 51.9% [46.4, 57.4] (n = 576) | 98.4% [95.9, 99.4] (n = 496) | 27.0% [22.0, 32.7] (n = 496) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 124 | 92 | 50.0% [36.4, 63.6] (n = 92) | 46.8% [35.1, 58.8] (n = 124) | 91.3% [79.6, 96.6] (n = 92) | 34.8% [22.9, 48.9] (n = 92) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 230 | 187 | 49.2% [39.4, 59.0] (n = 187) | 45.2% [36.6, 54.2] (n = 230) | 43.3% [33.7, 53.5] (n = 187) | 16.0% [10.0, 24.7] (n = 187) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 590 | 525 | 49.1% [43.4, 54.9] (n = 525) | 53.7% [48.3, 59.1] (n = 590) | 9.3% [6.4, 13.4] (n = 525) | 2.7% [1.3, 5.3] (n = 525) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 488 | 428 | 48.8% [42.4, 55.3] (n = 428) | 56.6% [50.5, 62.4] (n = 488) | 22.9% [17.8, 29.0] (n = 428) | 6.3% [3.8, 10.4] (n = 428) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 234 | 170 | 48.8% [38.6, 59.2] (n = 170) | 47.0% [38.3, 55.9] (n = 234) | 81.2% [71.6, 88.1] (n = 170) | 13.5% [7.9, 22.3] (n = 170) |  |
| undead_wraith | Undead | MODERATE | 19 | 512 | 402 | 48.5% [41.7, 55.4] (n = 402) | 45.5% [39.9, 51.2] (n = 512) | 45.5% [38.7, 52.6] (n = 402) | 17.2% [12.8, 22.7] (n = 402) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 316 | 264 | 48.5% [40.2, 56.9] (n = 264) | 42.4% [35.1, 50.1] (n = 316) | 69.7% [61.5, 76.8] (n = 264) | 19.3% [13.5, 26.8] (n = 264) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 962 | 749 | 48.5% [43.6, 53.3] (n = 749) | 46.5% [42.4, 50.6] (n = 962) | 38.6% [34.0, 43.4] (n = 749) | 13.8% [10.8, 17.4] (n = 749) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 226 | 154 | 48.1% [37.4, 58.9] (n = 154) | 55.8% [46.7, 64.4] (n = 226) | 32.5% [23.2, 43.4] (n = 154) | 15.6% [9.3, 25.0] (n = 154) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 534 | 398 | 48.0% [41.3, 54.8] (n = 398) | 39.7% [34.2, 45.4] (n = 534) | 12.1% [8.2, 17.3] (n = 398) | 3.5% [1.7, 7.1] (n = 398) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 96 | 46 | 47.8% [29.4, 66.9] (n = 46) | 63.5% [49.6, 75.6] (n = 96) | 100.0% [92.3, 100.0] (n = 46) | 34.8% [18.9, 55.0] (n = 46) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 134 | 92 | 47.8% [34.2, 61.8] (n = 92) | 55.2% [43.5, 66.4] (n = 134) | 95.7% [85.5, 98.8] (n = 92) | 17.4% [9.1, 30.7] (n = 92) |  |
| demon_night_terror | Demon | MODERATE | 19 | 494 | 381 | 47.5% [40.6, 54.5] (n = 381) | 48.6% [42.7, 54.5] (n = 494) | 36.0% [29.5, 43.0] (n = 381) | 15.5% [11.2, 21.0] (n = 381) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 398 | 337 | 47.2% [39.8, 54.7] (n = 337) | 51.5% [44.8, 58.2] (n = 398) | 40.4% [33.2, 48.0] (n = 337) | 10.4% [6.7, 15.8] (n = 337) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1008 | 868 | 47.0% [42.5, 51.6] (n = 868) | 38.1% [34.2, 42.1] (n = 1008) | 93.4% [90.7, 95.4] (n = 868) | 18.4% [15.2, 22.2] (n = 868) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 162 | 99 | 46.5% [33.7, 59.7] (n = 99) | 49.4% [38.9, 59.9] (n = 162) | 87.9% [76.0, 94.3] (n = 99) | 27.3% [17.1, 40.6] (n = 99) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 214 | 160 | 46.3% [35.9, 57.0] (n = 160) | 46.7% [37.7, 56.0] (n = 214) | 93.8% [86.2, 97.3] (n = 160) | 15.0% [8.9, 24.1] (n = 160) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 432 | 359 | 46.2% [39.1, 53.5] (n = 359) | 51.6% [45.3, 57.9] (n = 432) | 99.4% [96.9, 99.9] (n = 359) | 27.9% [22.1, 34.4] (n = 359) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 448 | 368 | 45.9% [39.1, 52.9] (n = 368) | 49.1% [42.9, 55.4] (n = 448) | 28.0% [22.0, 34.9] (n = 368) | 5.2% [2.9, 9.2] (n = 368) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 452 | 388 | 45.4% [38.5, 52.4] (n = 388) | 48.0% [41.8, 54.3] (n = 452) | 12.4% [8.4, 17.8] (n = 388) | 2.8% [1.3, 6.1] (n = 388) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 284 | 198 | 44.9% [35.6, 54.6] (n = 198) | 57.4% [49.3, 65.1] (n = 284) | 77.8% [68.6, 84.8] (n = 198) | 18.2% [11.9, 26.7] (n = 198) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 106 | 56 | 44.6% [28.3, 62.3] (n = 56) | 65.1% [52.0, 76.2] (n = 106) | 100.0% [93.6, 100.0] (n = 56) | 41.1% [25.3, 59.0] (n = 56) |  |
| undead_banshee | Undead | STRONG | 18 | 378 | 280 | 44.6% [36.7, 52.8] (n = 280) | 50.3% [43.4, 57.1] (n = 378) | 94.6% [89.7, 97.3] (n = 280) | 30.7% [23.8, 38.6] (n = 280) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 576 | 429 | 44.5% [38.2, 51.0] (n = 429) | 39.8% [34.5, 45.3] (n = 576) | 99.5% [97.4, 99.9] (n = 429) | 20.4% [15.6, 26.3] (n = 421) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 456 | 417 | 44.4% [37.9, 51.0] (n = 417) | 54.6% [48.3, 60.8] (n = 456) | 38.1% [31.8, 44.9] (n = 417) | 7.9% [5.0, 12.3] (n = 417) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 562 | 492 | 44.1% [38.1, 50.3] (n = 492) | 40.9% [35.5, 46.6] (n = 562) | 17.9% [13.6, 23.2] (n = 492) | 0.0% [0.0, 0.8] (n = 492) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 394 | 340 | 42.4% [35.3, 49.7] (n = 340) | 50.0% [43.4, 56.6] (n = 394) | 46.8% [39.5, 54.1] (n = 340) | 7.6% [4.6, 12.5] (n = 340) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 302 | 248 | 42.3% [34.1, 51.0] (n = 248) | 53.6% [45.9, 61.2] (n = 302) | 3.2% [1.3, 8.0] (n = 248) | 0.8% [0.1, 4.4] (n = 248) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 216 | 123 | 42.3% [30.8, 54.7] (n = 123) | 58.8% [49.4, 67.6] (n = 216) | 93.5% [84.4, 97.4] (n = 123) | 9.8% [4.5, 19.7] (n = 123) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 610 | 537 | 42.1% [36.5, 47.9] (n = 537) | 44.3% [39.1, 49.6] (n = 610) | 14.9% [11.1, 19.6] (n = 537) | 2.4% [1.2, 5.0] (n = 537) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 140 | 98 | 40.8% [28.9, 53.9] (n = 98) | 42.1% [32.1, 52.9] (n = 140) | 81.6% [69.2, 89.8] (n = 98) | 20.4% [11.8, 32.9] (n = 98) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 234 | 189 | 40.7% [31.4, 50.8] (n = 189) | 39.7% [31.4, 48.8] (n = 234) | 33.3% [24.7, 43.3] (n = 189) | 2.6% [0.9, 7.8] (n = 189) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 326 | 218 | 40.4% [31.8, 49.6] (n = 218) | 45.1% [37.9, 52.4] (n = 326) | 38.1% [29.6, 47.3] (n = 218) | 5.5% [2.6, 11.2] (n = 218) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 540 | 473 | 40.2% [34.3, 46.3] (n = 473) | 43.1% [37.7, 48.8] (n = 540) | 16.9% [12.7, 22.2] (n = 473) | 1.3% [0.5, 3.4] (n = 473) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 498 | 371 | 39.9% [33.2, 46.9] (n = 371) | 37.6% [32.0, 43.5] (n = 498) | 17.8% [13.0, 23.9] (n = 371) | 3.5% [1.7, 7.1] (n = 371) |  |
| undead_revenant | Undead | MODERATE | 19 | 198 | 149 | 39.6% [29.3, 50.9] (n = 149) | 52.0% [42.4, 61.5] (n = 198) | 12.1% [6.6, 21.1] (n = 149) | 6.7% [3.0, 14.2] (n = 149) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 230 | 173 | 38.7% [29.2, 49.2] (n = 173) | 48.7% [39.9, 57.6] (n = 230) | 97.7% [92.0, 99.4] (n = 173) | 15.0% [9.1, 23.8] (n = 173) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 228 | 146 | 37.7% [27.6, 48.9] (n = 146) | 47.4% [38.7, 56.2] (n = 228) | 11.0% [5.7, 20.2] (n = 146) | 4.1% [1.4, 11.4] (n = 146) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 226 | 189 | 37.0% [28.2, 46.9] (n = 189) | 28.8% [21.4, 37.5] (n = 226) | 81.5% [72.6, 87.9] (n = 189) | 18.0% [11.6, 26.8] (n = 189) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1160 | 956 | 37.0% [33.0, 41.2] (n = 956) | 44.4% [40.8, 48.1] (n = 1160) | 15.3% [12.4, 18.7] (n = 956) | 1.5% [0.7, 2.8] (n = 956) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 90 | 60 | 36.7% [21.9, 54.5] (n = 60) | 51.1% [37.0, 65.0] (n = 90) | 100.0% [94.0, 100.0] (n = 60) | 26.7% [14.2, 44.5] (n = 60) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 462 | 347 | 36.6% [29.9, 43.8] (n = 347) | 47.6% [41.6, 53.7] (n = 462) | 99.4% [96.8, 99.9] (n = 347) | 17.3% [12.5, 23.4] (n = 347) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 106 | 66 | 36.4% [22.3, 53.2] (n = 66) | 41.5% [29.3, 54.9] (n = 106) | 100.0% [94.5, 100.0] (n = 66) | 14.1% [6.0, 29.5] (n = 64) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 952 | 767 | 36.2% [31.7, 41.0] (n = 767) | 40.3% [36.3, 44.5] (n = 952) | 37.5% [33.0, 42.4] (n = 767) | 9.9% [7.4, 13.2] (n = 767) | low |
| mage_battle_mage | Mage | WEAK | 21 | 468 | 384 | 36.2% [29.9, 43.0] (n = 384) | 46.8% [40.8, 52.9] (n = 468) | 16.1% [11.6, 22.0] (n = 384) | 2.1% [0.8, 5.2] (n = 384) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 112 | 75 | 34.7% [21.7, 50.3] (n = 75) | 57.1% [44.1, 69.2] (n = 112) | 97.3% [86.3, 99.5] (n = 75) | 12.0% [5.2, 25.5] (n = 75) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 712 | 566 | 33.2% [28.1, 38.8] (n = 566) | 36.9% [32.2, 41.9] (n = 712) | 26.9% [22.0, 32.3] (n = 566) | 11.5% [8.3, 15.7] (n = 566) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 450 | 361 | 32.7% [26.3, 39.8] (n = 361) | 55.1% [49.0, 61.0] (n = 450) | 11.6% [7.8, 16.9] (n = 361) | 2.2% [0.9, 5.6] (n = 361) | low |
| undead_restless_shade | Undead | WEAK | 21 | 430 | 349 | 30.9% [24.6, 38.1] (n = 349) | 51.6% [45.1, 58.1] (n = 430) | 80.8% [74.4, 85.9] (n = 349) | 11.5% [7.6, 16.9] (n = 349) | low |
| mage_ley_walker | Mage | WEAK | 21 | 452 | 383 | 30.8% [24.8, 37.6] (n = 383) | 49.3% [43.1, 55.6] (n = 452) | 43.6% [36.8, 50.7] (n = 383) | 7.6% [4.6, 12.2] (n = 383) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 15 | 86 | 52 | 28.8% [15.3, 47.6] (n = 52) | 41.9% [28.4, 56.7] (n = 86) | 92.3% [75.9, 97.9] (n = 52) | 21.2% [10.0, 39.4] (n = 52) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 290 | 216 | 28.7% [21.1, 37.7] (n = 216) | 40.7% [33.1, 48.7] (n = 290) | 0.0% [0.0, 1.7] (n = 216) | 0.0% [0.0, 1.7] (n = 216) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 234 | 185 | 28.6% [20.6, 38.3] (n = 185) | 53.4% [44.6, 62.0] (n = 234) | 50.8% [40.9, 60.7] (n = 185) | 7.6% [3.8, 14.5] (n = 185) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 246 | 187 | 27.8% [19.7, 37.6] (n = 187) | 41.9% [33.6, 50.6] (n = 246) | 26.2% [18.4, 35.9] (n = 187) | 0.0% [0.0, 2.0] (n = 187) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 202 | 136 | 27.2% [18.1, 38.7] (n = 136) | 52.0% [42.6, 61.2] (n = 202) | 43.4% [32.1, 55.3] (n = 136) | 8.8% [4.1, 18.0] (n = 136) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 236 | 174 | 25.3% [17.4, 35.2] (n = 174) | 41.9% [33.7, 50.7] (n = 236) | 19.0% [12.2, 28.3] (n = 174) | 1.1% [0.2, 6.2] (n = 174) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 234 | 166 | 24.7% [16.9, 34.7] (n = 166) | 41.9% [33.5, 50.8] (n = 234) | 100.0% [97.7, 100.0] (n = 166) | 6.8% [3.2, 13.7] (n = 162) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 158 | 108 | 21.3% [12.6, 33.7] (n = 108) | 39.9% [30.0, 50.7] (n = 158) | 42.6% [30.3, 55.8] (n = 108) | 7.4% [2.9, 17.6] (n = 108) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 106 | 66 | 21.2% [10.9, 37.2] (n = 66) | 35.8% [24.5, 49.1] (n = 106) | 97.0% [84.7, 99.5] (n = 66) | 12.1% [4.8, 27.4] (n = 66) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 120 | 76 | 18.4% [9.2, 33.4] (n = 76) | 40.8% [29.6, 53.1] (n = 120) | 100.0% [95.2, 100.0] (n = 76) | 11.8% [5.1, 25.2] (n = 76) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 192 | 125 | 16.0% [9.2, 26.5] (n = 125) | 50.0% [40.5, 59.5] (n = 192) | 33.6% [23.3, 45.7] (n = 125) | 4.8% [1.6, 13.2] (n = 125) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 897 | 45.0% [40.8, 49.3] (n = 897) | 20.0% [16.7, 23.8] (n = 895) |
| beast-feral-rage | Beast | 93 | 78.5% [65.1, 87.7] (n = 93) | 23.7% [14.1, 36.9] (n = 93) |
| beast-pack-call | Beast | 88 | 90.9% [79.2, 96.3] (n = 88) | 31.8% [20.2, 46.2] (n = 88) |
| beast-savage-bite | Beast | 110 | 70.9% [58.4, 80.9] (n = 110) | 12.7% [6.7, 22.9] (n = 110) |
| demon-blood-pact | Demon | 96 | 66.7% [52.5, 78.3] (n = 96) | 20.8% [11.7, 34.3] (n = 96) |
| demon-damnation | Demon | 93 | 72.0% [57.9, 82.9] (n = 93) | 23.7% [13.8, 37.6] (n = 93) |
| demon-hex-of-ruin | Demon | 122 | 83.6% [71.3, 91.3] (n = 122) | 32.0% [21.6, 44.4] (n = 122) |
| flame-blade | universal | 2351 | 45.9% [43.5, 48.4] (n = 2351) | 23.1% [21.0, 25.4] (n = 2351) |
| iron-fortress | universal | 1436 | 42.1% [38.9, 45.3] (n = 1436) | 19.8% [17.3, 22.7] (n = 1436) |
| knight-aegis | Knight | 98 | 67.3% [53.4, 78.8] (n = 98) | 16.3% [8.7, 28.5] (n = 98) |
| knight-hold-the-line | Knight | 91 | 90.1% [78.5, 95.8] (n = 91) | 24.2% [14.1, 38.3] (n = 91) |
| knight-rally-banner | Knight | 93 | 93.5% [82.7, 97.8] (n = 93) | 14.0% [6.9, 26.2] (n = 93) |
| lightning-dash | universal | 819 | 47.4% [42.8, 52.0] (n = 819) | 21.7% [18.1, 25.8] (n = 819) |
| mage-arcane-surge | Mage | 106 | 81.1% [68.7, 89.4] (n = 106) | 32.1% [21.5, 44.9] (n = 106) |
| mage-counterspell | Mage | 123 | 83.7% [72.6, 90.9] (n = 123) | 49.6% [37.5, 61.7] (n = 123) |
| mage-transmutation | Mage | 97 | 57.7% [44.2, 70.2] (n = 97) | 11.3% [5.5, 22.1] (n = 97) |
| mirror-curse | universal | 837 | 38.2% [33.9, 42.7] (n = 837) | 20.8% [17.3, 24.8] (n = 837) |
| ninja-assassins-mark | Ninja | 100 | 64.0% [49.7, 76.2] (n = 100) | 22.0% [12.7, 35.3] (n = 100) |
| ninja-shadow-feint | Ninja | 108 | 53.7% [40.4, 66.5] (n = 108) | 29.6% [19.3, 42.6] (n = 108) |
| ninja-smoke-screen | Ninja | 98 | 65.3% [51.3, 77.1] (n = 98) | 25.5% [15.5, 39.0] (n = 98) |
| pirate-broadside | Pirate | 128 | 67.2% [54.8, 77.6] (n = 128) | 14.1% [7.8, 24.0] (n = 128) |
| pirate-plunder | Pirate | 102 | 80.4% [67.5, 89.0] (n = 102) | 46.1% [33.5, 59.2] (n = 102) |
| pirate-victory-rum | Pirate | 106 | 67.9% [54.5, 78.9] (n = 106) | 35.8% [24.3, 49.3] (n = 106) |
| samurai-focused-strike | Samurai | 112 | 58.0% [45.1, 70.0] (n = 112) | 15.2% [8.2, 26.4] (n = 112) |
| samurai-perfect-parry | Samurai | 124 | 60.5% [48.4, 71.4] (n = 124) | 12.1% [6.2, 22.3] (n = 124) |
| samurai-unwavering-blade | Samurai | 103 | 71.8% [58.6, 82.1] (n = 103) | 17.5% [9.6, 29.7] (n = 103) |
| spell-shield | universal | 825 | 35.5% [31.3, 40.0] (n = 825) | 10.8% [8.1, 14.2] (n = 815) |
| time-snare | universal | 789 | 48.2% [43.4, 52.9] (n = 789) | 19.4% [15.9, 23.5] (n = 789) |
| undead-deathless | Undead | 115 | 57.4% [44.8, 69.1] (n = 115) | 9.7% [4.7, 19.2] (n = 113) |
| undead-grave-chill | Undead | 116 | 75.0% [62.9, 84.1] (n = 116) | 19.8% [11.6, 31.7] (n = 116) |
| undead-raise-the-fallen | Undead | 116 | 66.4% [53.9, 76.9] (n = 116) | 21.6% [13.1, 33.3] (n = 116) |
| weakening-curse | universal | 826 | 45.5% [41.0, 50.2] (n = 826) | 24.3% [20.6, 28.6] (n = 826) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 30985 |
| Duels per set | 3: 3272 (40.9%); 4: 2471 (30.9%); 5: 2257 (28.2%) |
| Seat 1 wins the set | 50.0% [49.8, 50.2] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.9, 50.0] (n = 30985) |
| Initial marker holder wins the set | 50.1% [49.9, 50.3] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 30985) |
| Tie-breaks | FINAL_SPEED: 1221 (3.9%); NONE: 29471 (95.1%); PRIORITY_MARKER: 293 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 11692 | 9361 | 49.0% [47.7, 50.3] (n = 9361) |
| Demon | 36644 | 11238 | 8521 | 48.7% [47.4, 50.1] (n = 8521) |
| Knight | 24004 | 7836 | 6145 | 51.7% [50.0, 53.4] (n = 6145) |
| Mage | 23692 | 7428 | 5682 | 45.4% [43.6, 47.2] (n = 5682) |
| Ninja | 25540 | 8716 | 6814 | 53.8% [52.2, 55.4] (n = 6814) |
| Pirate | 24964 | 8520 | 6599 | 52.6% [50.9, 54.2] (n = 6599) |
| Samurai | 36896 | 12596 | 9448 | 44.9% [43.6, 46.2] (n = 9448) |
| Undead | 34848 | 11974 | 9400 | 54.4% [53.1, 55.6] (n = 9400) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 720 | 29.0% [24.6, 33.9] (n = 720) |
| 2+1+1+1 | 3798 | 37.3% [35.4, 39.2] (n = 3798) |
| 2+2+1 | 2862 | 44.9% [42.6, 47.2] (n = 2862) |
| 3+1+1 | 1498 | 46.7% [43.3, 50.2] (n = 1498) |
| 3+2 | 5086 | 61.7% [60.2, 63.3] (n = 5086) |
| 4+1 | 1864 | 60.0% [57.1, 62.9] (n = 1864) |
| 5 | 172 | 76.7% [67.1, 84.3] (n = 172) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8052 |
| partnership qualifies | 3100 |
| two factions with two fighters, not partners | 4848 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.4% [69.5, 73.3] (n = 3208) |
| pair-duo | 53.6% [51.7, 55.4] (n = 3276) |
| quad | 43.9% [42.0, 45.8] (n = 3220) |
| random | 37.5% [35.6, 39.5] (n = 3188) |
| ready | 43.3% [41.4, 45.2] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 61970 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 22647 | 36.5% | 22436 | 0 | 211 | 49.3% [48.6, 50.1] (n = 22647) |
| tier II | 20935 | 33.8% | 20935 | 0 | 0 | 59.6% [58.8, 60.4] (n = 20935) |
| tier III | 668 | 1.1% | 668 | 0 | 0 | 67.1% [61.7, 72.0] (n = 668) |
| partnership | 11468 | 18.5% | 11450 | 0 | 18 | 62.3% [61.1, 63.4] (n = 11468) |
| pair same-faction | 10567 | 17.1% | 10567 | 0 | 0 | 58.7% [57.6, 59.9] (n = 10567) |
| pair cross-faction | 10487 | 16.9% | 10437 | 0 | 50 | 57.3% [56.1, 58.4] (n = 10487) |
| chain 1-faction | 2799 | 4.5% | 2799 | 0 | 0 | 72.2% [69.8, 74.4] (n = 2799) |
| chain 2-faction | 520 | 0.8% | 520 | 0 | 0 | 74.2% [69.0, 78.9] (n = 520) |
| chain 3-faction | 451 | 0.7% | 451 | 0 | 0 | 65.0% [58.6, 70.8] (n = 451) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 21054 / 3770 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 610 (16.2%); pair same-faction: 2799 (74.2%) |
| Most selected synergies | beast-wild-pack-i (3759), undead-horde-i (3734), samurai-dojo-i (3648), samurai-dojo-ii (3053), demon-legion-i (3049), ninja-pack-ii (2793), undead-horde-ii (2792), beast-wild-pack-ii (2755) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 13635 (22.0%); 1: 24287 (39.2%); 2: 15889 (25.6%); 3: 8159 (13.2%) |
| Duel win rate with 0 synergies | 36.0% [35.0, 37.0] (n = 13635) |
| Duel win rate with 1 synergies | 46.6% [45.9, 47.3] (n = 24287) |
| Duel win rate with 2 synergies | 59.6% [58.7, 60.5] (n = 15889) |
| Duel win rate with 3 synergies | 64.9% [63.5, 66.3] (n = 8159) |
| Applied effects on a fighter | mean 3.11, sd 1.56 |
| Own sources with an applied effect | mean 2.20, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 19.4% [19.0, 19.9] (n = 48335) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 54; magic card: 14; own ability: 54; own magic: 14 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 903 (2.9%); no counter: 10459 (33.8%); one side's counter bonus applied: 19623 (63.3%) |
| The sole counter bonus wins the duel | 69.4% [68.5, 70.3] (n = 19623) |
| Counter cycle | normal: 30985 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.9% [41.5, 42.2] (n = 61970) |
| Side with magic wins | 64.3% [63.8, 64.9] (n = 25936) |
| Own magic decided the duel | 17.7% [17.2, 18.4] (n = 25922) |
| Suppressed committed magic | armor-shatter: 46; beast-feral-rage: 2; demon-hex-of-ruin: 2; flame-blade: 83; iron-fortress: 111; knight-hold-the-line: 2; knight-rally-banner: 2; lightning-dash: 62; mage-transmutation: 4; mirror-curse: 42; ninja-smoke-screen: 2; pirate-broadside: 2; pirate-victory-rum: 2; samurai-unwavering-blade: 4; spell-shield: 54; time-snare: 36; undead-grave-chill: 2; undead-raise-the-fallen: 2; weakening-curse: 54 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2612 | 66.0% [63.5, 68.5] (n = 2612) |
| beast-feral-rage | 263 | 43.3% [35.3, 51.8] (n = 263) |
| beast-pack-call | 115 | 45.2% [33.1, 58.0] (n = 115) |
| beast-savage-bite | 119 | 36.1% [25.2, 48.7] (n = 119) |
| demon-blood-pact | 154 | 53.9% [43.1, 64.4] (n = 154) |
| demon-damnation | 131 | 58.8% [46.9, 69.7] (n = 131) |
| demon-hex-of-ruin | 260 | 57.3% [48.9, 65.3] (n = 260) |
| flame-blade | 4075 | 72.5% [70.6, 74.3] (n = 4075) |
| iron-fortress | 4180 | 69.7% [67.8, 71.6] (n = 4180) |
| knight-aegis | 107 | 57.9% [44.7, 70.2] (n = 107) |
| knight-hold-the-line | 134 | 46.3% [35.3, 57.6] (n = 134) |
| knight-rally-banner | 122 | 52.5% [40.3, 64.3] (n = 122) |
| lightning-dash | 2300 | 72.1% [69.6, 74.5] (n = 2300) |
| mage-arcane-surge | 110 | 56.4% [43.5, 68.4] (n = 110) |
| mage-counterspell | 106 | 49.1% [36.2, 62.1] (n = 106) |
| mage-transmutation | 110 | 36.4% [24.9, 49.6] (n = 110) |
| mirror-curse | 2288 | 53.8% [51.1, 56.5] (n = 2288) |
| ninja-assassins-mark | 105 | 53.3% [40.1, 66.1] (n = 105) |
| ninja-shadow-feint | 130 | 48.5% [36.8, 60.3] (n = 130) |
| ninja-smoke-screen | 122 | 50.0% [38.4, 61.6] (n = 122) |
| pirate-broadside | 149 | 55.0% [43.6, 66.0] (n = 149) |
| pirate-plunder | 130 | 70.0% [58.0, 79.7] (n = 130) |
| pirate-victory-rum | 142 | 52.8% [41.4, 63.9] (n = 142) |
| samurai-focused-strike | 115 | 34.8% [23.9, 47.5] (n = 115) |
| samurai-perfect-parry | 221 | 26.7% [19.4, 35.5] (n = 221) |
| samurai-unwavering-blade | 104 | 44.2% [31.6, 57.7] (n = 104) |
| spell-shield | 2586 | 55.3% [52.7, 57.9] (n = 2586) |
| time-snare | 2166 | 70.0% [67.3, 72.6] (n = 2166) |
| undead-deathless | 130 | 52.3% [40.2, 64.1] (n = 130) |
| undead-grave-chill | 138 | 37.0% [26.9, 48.3] (n = 138) |
| undead-raise-the-fallen | 270 | 47.8% [39.7, 56.0] (n = 270) |
| weakening-curse | 2242 | 70.2% [67.6, 72.6] (n = 2242) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5939 (19.2%); chaotic-battlefield: 6361 (20.5%); heavy-fog: 6233 (20.1%); knights-kingdom: 6164 (19.9%); wind-festival: 6288 (20.3%) |
| Chosen by the previous loser | blood-moon: 4407; chaotic-battlefield: 4749; heavy-fog: 4541; knights-kingdom: 4628; wind-festival: 4660 |
| The chooser wins the duel | 41.0% [40.0, 41.9] (n = 22985) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.73, sd 4.97; max 59 |
| Loser's power | mean 28.45, sd 4.65 |
| Margin | mean 6.28, sd 4.64; max 29 |
| Final power quantiles (10/25/50/75/90%) | 24 / 28 / 31 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 63.3% [62.8, 63.9] (n = 34568) |
| strength MODERATE | 35.7% [34.8, 36.5] (n = 18085) |
| strength STRONG | 30.3% [28.7, 31.9] (n = 5927) |
| strength EXCEPTIONAL | 24.8% [22.9, 26.9] (n = 3390) |
| stat total 15 | 23.8% [21.4, 26.4] (n = 2069) |
| stat total 16 | 26.4% [23.2, 29.9] (n = 1321) |
| stat total 17 | 27.3% [24.1, 30.7] (n = 1331) |
| stat total 18 | 31.1% [29.3, 33.0] (n = 4596) |
| stat total 19 | 32.6% [31.5, 33.6] (n = 13146) |
| stat total 20 | 44.0% [42.1, 45.9] (n = 4939) |
| stat total 21 | 61.4% [60.7, 62.1] (n = 25923) |
| stat total 22 | 69.1% [67.8, 70.4] (n = 8645) |
| submitted stance ATTACK | 54.1% [53.4, 54.7] (n = 27291) |
| submitted stance DEFENSE | 55.4% [54.5, 56.2] (n = 19485) |
| submitted stance SPEED | 35.8% [34.9, 36.8] (n = 15194) |
| Own ability decisive (all fighters) | 8.8% [8.5, 9.1] (n = 61916) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| pirate_reef_warden | Pirate | WEAK | 21 | 954 | 896 | 75.9% [71.7, 79.6] (n = 896) | 66.7% [62.6, 70.5] (n = 954) | 94.9% [92.4, 96.5] (n = 896) | 15.2% [12.2, 18.7] (n = 896) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 806 | 744 | 75.4% [71.1, 79.3] (n = 744) | 65.6% [61.2, 69.8] (n = 806) | 79.0% [75.1, 82.5] (n = 744) | 11.3% [8.5, 14.9] (n = 744) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 2504 | 2332 | 74.1% [71.7, 76.4] (n = 2332) | 60.7% [58.3, 63.2] (n = 2504) | 3.9% [2.9, 5.1] (n = 2332) | 0.6% [0.3, 1.2] (n = 2332) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 878 | 826 | 72.4% [68.3, 76.2] (n = 826) | 66.7% [62.4, 70.8] (n = 878) | 29.1% [24.9, 33.7] (n = 826) | 4.4% [2.7, 6.9] (n = 826) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 1130 | 1063 | 70.7% [66.9, 74.3] (n = 1063) | 65.5% [61.9, 68.9] (n = 1130) | 30.6% [26.8, 34.6] (n = 1063) | 0.7% [0.3, 1.7] (n = 1063) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 1220 | 1148 | 70.1% [66.3, 73.7] (n = 1148) | 65.8% [62.2, 69.3] (n = 1220) | 6.0% [4.3, 8.3] (n = 1148) | 0.7% [0.3, 1.8] (n = 1148) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 752 | 700 | 69.6% [64.6, 74.1] (n = 700) | 57.6% [52.7, 62.3] (n = 752) | 77.7% [73.2, 81.7] (n = 700) | 9.0% [6.4, 12.5] (n = 700) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 1038 | 1002 | 68.9% [64.7, 72.7] (n = 1002) | 65.0% [61.0, 68.8] (n = 1038) | 32.5% [28.7, 36.6] (n = 1002) | 4.0% [2.6, 6.0] (n = 1002) | high |
| beast_cave_bear | Beast | WEAK | 21 | 684 | 627 | 68.6% [63.6, 73.1] (n = 627) | 61.0% [56.0, 65.7] (n = 684) | 82.3% [78.0, 85.9] (n = 627) | 10.8% [7.9, 14.8] (n = 627) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 758 | 643 | 67.8% [62.3, 72.8] (n = 643) | 66.1% [61.5, 70.4] (n = 758) | 43.1% [37.8, 48.6] (n = 643) | 8.4% [5.9, 11.8] (n = 643) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 1026 | 953 | 67.7% [63.7, 71.4] (n = 953) | 64.4% [60.2, 68.4] (n = 1026) | 31.3% [27.4, 35.4] (n = 953) | 0.4% [0.1, 1.3] (n = 953) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 1868 | 1687 | 67.3% [64.1, 70.3] (n = 1687) | 57.5% [54.7, 60.3] (n = 1868) | 81.6% [79.0, 83.9] (n = 1687) | 8.2% [6.6, 10.2] (n = 1687) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 864 | 781 | 67.1% [62.3, 71.5] (n = 781) | 62.0% [57.7, 66.2] (n = 864) | 33.8% [29.2, 38.8] (n = 781) | 4.2% [2.7, 6.6] (n = 781) | high |
| undead_restless_shade | Undead | WEAK | 21 | 778 | 655 | 66.6% [61.5, 71.3] (n = 655) | 58.1% [53.5, 62.6] (n = 778) | 82.3% [77.8, 86.0] (n = 655) | 11.1% [8.1, 15.2] (n = 655) | high |
| beast_wild_boar | Beast | WEAK | 21 | 760 | 702 | 65.5% [60.4, 70.3] (n = 702) | 58.6% [53.8, 63.1] (n = 760) | 16.5% [12.9, 21.0] (n = 702) | 2.4% [1.3, 4.6] (n = 702) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 2326 | 2147 | 63.2% [60.4, 65.9] (n = 2147) | 58.3% [55.7, 60.8] (n = 2326) | 11.2% [9.4, 13.2] (n = 2147) | 0.6% [0.3, 1.2] (n = 2147) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 784 | 731 | 63.1% [58.2, 67.7] (n = 731) | 58.8% [53.9, 63.5] (n = 784) | 43.2% [38.2, 48.4] (n = 731) | 6.1% [4.0, 9.1] (n = 727) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 816 | 684 | 61.5% [56.3, 66.5] (n = 684) | 63.0% [58.3, 67.4] (n = 816) | 40.8% [35.8, 46.0] (n = 684) | 8.6% [6.3, 11.8] (n = 684) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 808 | 726 | 61.3% [56.5, 65.9] (n = 726) | 62.9% [58.5, 67.0] (n = 808) | 40.4% [35.4, 45.5] (n = 726) | 6.5% [4.4, 9.4] (n = 726) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 856 | 744 | 61.3% [56.3, 66.1] (n = 744) | 64.6% [60.3, 68.7] (n = 856) | 14.8% [11.5, 18.9] (n = 744) | 5.1% [3.3, 7.8] (n = 744) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 602 | 404 | 61.1% [54.5, 67.4] (n = 404) | 61.8% [56.5, 66.8] (n = 602) | 98.8% [96.3, 99.6] (n = 404) | 17.3% [12.6, 23.2] (n = 400) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 904 | 732 | 60.9% [55.8, 65.8] (n = 732) | 61.8% [57.5, 66.0] (n = 904) | 31.8% [27.5, 36.5] (n = 732) | 6.3% [4.3, 9.1] (n = 732) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 930 | 787 | 60.5% [55.5, 65.2] (n = 787) | 61.7% [57.6, 65.7] (n = 930) | 33.3% [28.8, 38.1] (n = 787) | 8.6% [6.3, 11.7] (n = 787) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 832 | 693 | 60.0% [54.8, 65.0] (n = 693) | 58.9% [54.3, 63.3] (n = 832) | 31.6% [26.9, 36.7] (n = 693) | 6.6% [4.5, 9.7] (n = 693) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 834 | 702 | 59.8% [54.6, 64.9] (n = 702) | 63.8% [59.2, 68.1] (n = 834) | 42.7% [37.8, 47.8] (n = 702) | 6.4% [4.3, 9.5] (n = 702) |  |
| knight_iron_charger | Knight | WEAK | 21 | 810 | 714 | 59.1% [54.0, 64.0] (n = 714) | 65.1% [60.4, 69.5] (n = 810) | 7.6% [5.2, 11.0] (n = 714) | 1.3% [0.5, 3.0] (n = 714) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1830 | 1566 | 58.8% [55.4, 62.1] (n = 1566) | 57.4% [54.4, 60.4] (n = 1830) | 73.0% [70.1, 75.7] (n = 1566) | 11.9% [9.9, 14.3] (n = 1566) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 870 | 700 | 58.1% [53.2, 63.0] (n = 700) | 60.9% [56.6, 65.1] (n = 870) | 35.0% [30.3, 40.0] (n = 700) | 4.4% [2.8, 7.0] (n = 700) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 876 | 724 | 57.0% [52.0, 61.9] (n = 724) | 62.2% [58.0, 66.3] (n = 876) | 78.5% [74.6, 81.9] (n = 724) | 7.9% [5.5, 11.2] (n = 724) |  |
| undead_grave_digger | Undead | WEAK | 21 | 1866 | 1522 | 57.0% [53.5, 60.4] (n = 1522) | 55.9% [52.9, 58.8] (n = 1866) | 38.2% [34.8, 41.7] (n = 1522) | 11.7% [9.6, 14.2] (n = 1522) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 842 | 561 | 56.5% [50.5, 62.3] (n = 561) | 65.0% [60.6, 69.1] (n = 842) | 38.9% [33.1, 44.9] (n = 561) | 7.7% [5.2, 11.2] (n = 561) |  |
| undead_bone_archer | Undead | WEAK | 21 | 766 | 624 | 56.4% [51.2, 61.5] (n = 624) | 63.1% [58.4, 67.5] (n = 766) | 52.4% [46.9, 57.8] (n = 624) | 10.9% [7.9, 14.8] (n = 624) |  |
| mage_battle_mage | Mage | WEAK | 21 | 818 | 694 | 56.1% [51.0, 61.0] (n = 694) | 59.7% [55.0, 64.1] (n = 818) | 32.0% [27.4, 36.9] (n = 694) | 2.6% [1.4, 4.8] (n = 694) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 826 | 685 | 55.8% [50.3, 61.1] (n = 685) | 66.0% [61.6, 70.1] (n = 826) | 17.2% [13.6, 21.5] (n = 685) | 2.9% [1.6, 5.2] (n = 685) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1892 | 1580 | 54.9% [51.5, 58.2] (n = 1580) | 54.5% [51.6, 57.4] (n = 1892) | 51.8% [48.5, 55.2] (n = 1580) | 8.7% [7.0, 10.7] (n = 1580) |  |
| mage_ley_walker | Mage | WEAK | 21 | 790 | 673 | 54.5% [49.4, 59.5] (n = 673) | 60.3% [55.5, 64.9] (n = 790) | 46.8% [41.5, 52.2] (n = 673) | 11.6% [8.7, 15.2] (n = 673) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 724 | 534 | 54.5% [48.5, 60.3] (n = 534) | 63.7% [58.8, 68.3] (n = 724) | 39.7% [33.9, 45.8] (n = 534) | 7.7% [5.0, 11.6] (n = 534) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 566 | 405 | 53.8% [46.7, 60.8] (n = 405) | 56.7% [51.0, 62.2] (n = 566) | 31.6% [25.5, 38.4] (n = 405) | 5.4% [3.1, 9.2] (n = 405) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 414 | 278 | 52.9% [44.7, 60.9] (n = 278) | 50.7% [44.4, 57.0] (n = 414) | 94.2% [88.4, 97.2] (n = 278) | 26.6% [19.9, 34.6] (n = 278) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 478 | 307 | 49.8% [42.0, 57.7] (n = 307) | 48.3% [42.0, 54.7] (n = 478) | 92.8% [87.8, 95.9] (n = 307) | 16.0% [11.0, 22.7] (n = 307) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1746 | 1286 | 49.4% [45.7, 53.1] (n = 1286) | 55.8% [52.8, 58.8] (n = 1746) | 42.2% [38.6, 45.9] (n = 1286) | 6.1% [4.6, 8.1] (n = 1286) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 326 | 225 | 49.3% [40.0, 58.7] (n = 225) | 41.7% [34.7, 49.1] (n = 326) | 94.7% [88.8, 97.5] (n = 225) | 27.1% [19.4, 36.5] (n = 225) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 420 | 276 | 49.3% [40.8, 57.8] (n = 276) | 51.2% [44.7, 57.7] (n = 420) | 54.3% [46.1, 62.4] (n = 276) | 17.4% [12.1, 24.4] (n = 276) |  |
| mage_star_sage | Mage | MODERATE | 20 | 560 | 390 | 49.2% [42.5, 56.0] (n = 390) | 57.1% [51.5, 62.6] (n = 560) | 41.8% [35.1, 48.8] (n = 390) | 12.6% [8.6, 18.0] (n = 390) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 274 | 223 | 47.5% [38.6, 56.6] (n = 223) | 28.8% [22.0, 36.8] (n = 274) | 100.0% [98.3, 100.0] (n = 223) | 35.4% [27.3, 44.5] (n = 223) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 430 | 284 | 46.5% [38.6, 54.5] (n = 284) | 43.5% [37.0, 50.2] (n = 430) | 44.4% [36.3, 52.7] (n = 284) | 7.0% [3.9, 12.4] (n = 284) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 610 | 427 | 46.4% [39.9, 53.0] (n = 427) | 58.4% [52.8, 63.7] (n = 610) | 49.9% [42.9, 56.9] (n = 427) | 8.4% [5.5, 12.7] (n = 427) |  |
| demon_soul_taker | Demon | STRONG | 18 | 406 | 293 | 46.1% [38.2, 54.2] (n = 293) | 40.6% [34.3, 47.3] (n = 406) | 98.0% [94.1, 99.3] (n = 293) | 27.6% [21.0, 35.4] (n = 293) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 488 | 339 | 44.8% [37.7, 52.2] (n = 339) | 48.0% [42.0, 54.0] (n = 488) | 88.2% [82.7, 92.1] (n = 339) | 31.9% [25.1, 39.5] (n = 323) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 408 | 233 | 44.6% [36.0, 53.6] (n = 233) | 49.5% [42.7, 56.4] (n = 408) | 85.8% [78.6, 90.9] (n = 233) | 16.3% [10.8, 24.0] (n = 233) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 426 | 346 | 44.5% [37.3, 52.0] (n = 346) | 40.1% [34.1, 46.5] (n = 426) | 38.7% [31.4, 46.6] (n = 346) | 4.0% [2.0, 8.0] (n = 346) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 648 | 491 | 44.2% [38.4, 50.1] (n = 491) | 52.3% [47.0, 57.5] (n = 648) | 24.4% [19.4, 30.3] (n = 491) | 4.9% [2.9, 8.2] (n = 491) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 460 | 383 | 43.9% [37.3, 50.7] (n = 383) | 47.2% [41.2, 53.2] (n = 460) | 99.0% [96.3, 99.7] (n = 383) | 8.1% [5.1, 12.8] (n = 381) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 284 | 217 | 43.8% [34.9, 53.1] (n = 217) | 38.0% [30.4, 46.3] (n = 284) | 100.0% [98.3, 100.0] (n = 217) | 35.0% [26.7, 44.4] (n = 217) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 572 | 415 | 43.1% [36.9, 49.6] (n = 415) | 58.4% [52.9, 63.7] (n = 572) | 6.7% [3.9, 11.3] (n = 415) | 3.1% [1.5, 6.4] (n = 415) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 464 | 292 | 41.4% [34.2, 49.1] (n = 292) | 42.5% [36.6, 48.5] (n = 464) | 96.6% [92.3, 98.5] (n = 292) | 24.3% [18.2, 31.7] (n = 292) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 344 | 231 | 41.1% [32.3, 50.5] (n = 231) | 42.2% [35.0, 49.6] (n = 344) | 95.7% [90.3, 98.1] (n = 231) | 22.5% [15.9, 30.9] (n = 231) |  |
| beast_den_mother | Beast | MODERATE | 20 | 574 | 411 | 40.9% [34.7, 47.4] (n = 411) | 50.2% [44.7, 55.7] (n = 574) | 42.8% [36.1, 49.8] (n = 411) | 5.2% [2.9, 9.0] (n = 407) |  |
| beast_silverback | Beast | MODERATE | 20 | 580 | 407 | 40.8% [34.5, 47.3] (n = 407) | 47.9% [42.7, 53.2] (n = 580) | 36.6% [30.5, 43.2] (n = 407) | 6.6% [4.0, 10.7] (n = 407) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 268 | 205 | 40.5% [31.5, 50.1] (n = 205) | 33.6% [26.3, 41.8] (n = 268) | 100.0% [98.2, 100.0] (n = 205) | 40.5% [31.5, 50.1] (n = 205) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 350 | 234 | 40.2% [31.7, 49.2] (n = 234) | 34.6% [28.2, 41.5] (n = 350) | 93.6% [87.7, 96.7] (n = 234) | 25.2% [18.2, 33.8] (n = 234) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 478 | 274 | 39.4% [31.8, 47.6] (n = 274) | 48.7% [42.6, 54.9] (n = 478) | 44.2% [35.9, 52.7] (n = 274) | 10.6% [6.5, 16.8] (n = 274) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 572 | 376 | 39.4% [32.7, 46.4] (n = 376) | 51.6% [45.9, 57.2] (n = 572) | 94.7% [90.6, 97.1] (n = 376) | 11.7% [7.9, 17.1] (n = 376) |  |
| mage_storm_caller | Mage | STRONG | 18 | 342 | 230 | 37.8% [29.4, 47.0] (n = 230) | 35.1% [28.6, 42.2] (n = 342) | 98.3% [93.9, 99.5] (n = 230) | 22.2% [15.7, 30.3] (n = 230) |  |
| undead_banshee | Undead | STRONG | 18 | 762 | 532 | 37.6% [32.0, 43.5] (n = 532) | 29.7% [25.3, 34.4] (n = 762) | 91.9% [87.8, 94.7] (n = 532) | 25.4% [20.6, 30.9] (n = 532) | low |
| beast_sabertooth | Beast | MODERATE | 19 | 424 | 292 | 36.6% [29.5, 44.4] (n = 292) | 41.0% [34.8, 47.6] (n = 424) | 26.0% [20.0, 33.1] (n = 292) | 8.6% [5.1, 14.0] (n = 292) | low |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1412 | 844 | 36.5% [32.1, 41.2] (n = 844) | 47.9% [44.6, 51.3] (n = 1412) | 38.6% [34.0, 43.5] (n = 844) | 8.4% [6.2, 11.4] (n = 844) | low |
| undead_grave_warden | Undead | STRONG | 18 | 300 | 201 | 36.3% [27.7, 45.9] (n = 201) | 23.7% [17.7, 31.0] (n = 300) | 96.0% [90.2, 98.4] (n = 201) | 16.9% [11.0, 25.2] (n = 201) |  |
| undead_ghoul | Undead | MODERATE | 19 | 1028 | 708 | 35.9% [31.2, 40.9] (n = 708) | 40.1% [36.2, 44.1] (n = 1028) | 99.2% [97.5, 99.7] (n = 708) | 17.1% [13.7, 21.2] (n = 708) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 624 | 369 | 35.8% [29.3, 42.8] (n = 369) | 47.8% [42.1, 53.5] (n = 624) | 19.2% [14.3, 25.4] (n = 369) | 4.3% [2.2, 8.3] (n = 369) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 444 | 320 | 35.0% [28.0, 42.7] (n = 320) | 46.8% [40.5, 53.3] (n = 444) | 27.2% [21.1, 34.2] (n = 320) | 5.0% [2.6, 9.5] (n = 320) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 502 | 320 | 34.7% [27.7, 42.4] (n = 320) | 45.6% [39.7, 51.7] (n = 502) | 100.0% [98.8, 100.0] (n = 320) | 15.0% [10.3, 21.4] (n = 320) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 270 | 199 | 34.7% [26.1, 44.4] (n = 199) | 20.0% [14.2, 27.4] (n = 270) | 100.0% [98.1, 100.0] (n = 199) | 31.2% [22.9, 40.8] (n = 199) | low |
| demon_night_terror | Demon | MODERATE | 19 | 1036 | 632 | 34.2% [29.3, 39.4] (n = 632) | 38.4% [34.5, 42.5] (n = 1036) | 41.5% [36.0, 47.1] (n = 632) | 12.5% [9.4, 16.4] (n = 632) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 382 | 292 | 33.9% [26.7, 41.9] (n = 292) | 29.8% [24.2, 36.2] (n = 382) | 99.3% [96.2, 99.9] (n = 292) | 18.5% [13.1, 25.4] (n = 292) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 1036 | 656 | 33.4% [28.7, 38.4] (n = 656) | 40.8% [37.0, 44.8] (n = 1036) | 96.8% [94.3, 98.2] (n = 656) | 14.5% [11.2, 18.5] (n = 656) | low |
| undead_wraith | Undead | MODERATE | 19 | 924 | 573 | 33.2% [28.0, 38.7] (n = 573) | 41.9% [37.8, 46.1] (n = 924) | 57.2% [51.8, 62.5] (n = 573) | 14.0% [10.5, 18.3] (n = 573) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 326 | 224 | 32.6% [24.8, 41.5] (n = 224) | 26.7% [20.7, 33.6] (n = 326) | 35.3% [27.2, 44.3] (n = 224) | 10.7% [6.2, 17.8] (n = 224) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 296 | 216 | 30.1% [22.3, 39.2] (n = 216) | 24.0% [17.8, 31.5] (n = 296) | 100.0% [98.3, 100.0] (n = 216) | 16.2% [10.5, 24.1] (n = 216) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 998 | 671 | 29.7% [25.1, 34.6] (n = 671) | 37.0% [33.0, 41.1] (n = 998) | 99.1% [97.4, 99.7] (n = 671) | 10.9% [8.0, 14.5] (n = 671) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 430 | 273 | 29.3% [22.3, 37.5] (n = 273) | 41.9% [35.8, 48.2] (n = 430) | 48.0% [40.0, 56.1] (n = 273) | 4.4% [2.1, 8.9] (n = 273) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 464 | 287 | 28.9% [21.9, 37.1] (n = 287) | 40.9% [35.0, 47.2] (n = 464) | 32.1% [25.0, 40.1] (n = 287) | 7.7% [4.4, 13.1] (n = 287) | low |
| undead_revenant | Undead | MODERATE | 19 | 428 | 270 | 28.9% [22.0, 36.9] (n = 270) | 43.0% [36.7, 49.5] (n = 428) | 19.3% [13.4, 26.8] (n = 270) | 6.7% [3.4, 12.8] (n = 270) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 478 | 299 | 28.8% [22.3, 36.2] (n = 299) | 42.9% [37.0, 49.0] (n = 478) | 38.5% [31.0, 46.5] (n = 299) | 8.4% [4.8, 14.1] (n = 299) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 284 | 223 | 28.3% [21.0, 36.9] (n = 223) | 28.2% [21.6, 35.9] (n = 284) | 93.7% [87.6, 96.9] (n = 223) | 20.6% [14.4, 28.6] (n = 223) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 650 | 472 | 28.2% [22.9, 34.1] (n = 472) | 20.0% [16.1, 24.5] (n = 650) | 96.6% [93.4, 98.3] (n = 472) | 18.4% [14.1, 23.7] (n = 472) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 258 | 192 | 28.1% [20.3, 37.6] (n = 192) | 22.9% [16.6, 30.7] (n = 258) | 100.0% [98.0, 100.0] (n = 192) | 14.7% [9.1, 23.0] (n = 190) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 472 | 315 | 27.6% [21.3, 35.0] (n = 315) | 41.1% [35.3, 47.2] (n = 472) | 50.5% [42.8, 58.2] (n = 315) | 3.5% [1.6, 7.4] (n = 315) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 392 | 236 | 27.5% [20.3, 36.1] (n = 236) | 43.6% [37.6, 49.9] (n = 392) | 100.0% [98.4, 100.0] (n = 236) | 6.5% [3.3, 12.6] (n = 230) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 282 | 211 | 27.5% [19.9, 36.7] (n = 211) | 22.0% [15.9, 29.5] (n = 282) | 100.0% [98.2, 100.0] (n = 211) | 23.7% [16.6, 32.7] (n = 211) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 512 | 308 | 27.3% [21.1, 34.4] (n = 308) | 43.0% [37.3, 48.8] (n = 512) | 27.6% [21.2, 35.1] (n = 308) | 1.9% [0.7, 5.1] (n = 308) | low |
| mage_alchemist | Mage | STRONG | 18 | 308 | 228 | 27.2% [20.0, 35.9] (n = 228) | 36.4% [29.2, 44.2] (n = 308) | 100.0% [98.3, 100.0] (n = 228) | 16.2% [10.6, 24.1] (n = 228) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 314 | 243 | 27.2% [19.9, 35.9] (n = 243) | 31.5% [24.8, 39.1] (n = 314) | 28.8% [21.3, 37.7] (n = 243) | 4.9% [2.4, 10.1] (n = 243) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 330 | 221 | 27.1% [20.0, 35.7] (n = 221) | 32.4% [25.9, 39.7] (n = 330) | 72.9% [63.6, 80.5] (n = 221) | 13.1% [8.2, 20.3] (n = 221) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 356 | 225 | 27.1% [20.0, 35.7] (n = 225) | 35.4% [28.7, 42.7] (n = 356) | 36.4% [28.1, 45.7] (n = 225) | 11.6% [7.0, 18.5] (n = 225) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 332 | 219 | 26.9% [19.8, 35.6] (n = 219) | 41.9% [35.1, 49.0] (n = 332) | 29.7% [22.1, 38.6] (n = 219) | 8.7% [4.8, 15.3] (n = 219) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 278 | 216 | 26.9% [19.5, 35.8] (n = 216) | 28.4% [21.7, 36.2] (n = 278) | 100.0% [98.3, 100.0] (n = 216) | 20.4% [13.8, 29.0] (n = 216) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 300 | 226 | 26.1% [19.1, 34.6] (n = 226) | 30.3% [23.6, 38.0] (n = 300) | 100.0% [98.3, 100.0] (n = 226) | 17.7% [11.9, 25.5] (n = 226) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 384 | 224 | 25.9% [18.9, 34.4] (n = 224) | 45.8% [39.0, 52.8] (n = 384) | 45.1% [36.3, 54.2] (n = 224) | 7.6% [4.0, 13.9] (n = 224) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 988 | 613 | 24.6% [20.2, 29.7] (n = 613) | 39.5% [35.4, 43.7] (n = 988) | 49.8% [44.4, 55.1] (n = 613) | 8.8% [6.2, 12.4] (n = 601) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 416 | 291 | 24.1% [18.0, 31.3] (n = 291) | 41.8% [35.5, 48.5] (n = 416) | 29.2% [22.7, 36.7] (n = 291) | 4.1% [1.9, 8.7] (n = 291) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 442 | 287 | 24.0% [17.7, 31.8] (n = 287) | 41.0% [34.9, 47.3] (n = 442) | 25.1% [18.9, 32.6] (n = 287) | 3.5% [1.5, 7.9] (n = 287) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 400 | 251 | 23.9% [17.3, 32.1] (n = 251) | 41.8% [35.4, 48.4] (n = 400) | 43.8% [35.2, 52.8] (n = 251) | 5.6% [2.9, 10.5] (n = 251) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 970 | 629 | 23.8% [19.4, 28.9] (n = 629) | 37.4% [33.4, 41.6] (n = 970) | 31.5% [26.7, 36.7] (n = 629) | 6.2% [4.1, 9.4] (n = 629) | low |
| beast_hunting_panther | Beast | MODERATE | 19 | 928 | 517 | 23.6% [19.0, 28.9] (n = 517) | 36.1% [32.1, 40.3] (n = 928) | 18.0% [13.8, 23.1] (n = 517) | 4.6% [2.7, 7.9] (n = 517) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 278 | 214 | 23.4% [16.4, 32.2] (n = 214) | 23.7% [17.5, 31.4] (n = 278) | 100.0% [98.2, 100.0] (n = 214) | 23.4% [16.4, 32.2] (n = 214) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 278 | 202 | 23.3% [16.2, 32.2] (n = 202) | 28.1% [21.5, 35.7] (n = 278) | 34.2% [25.6, 43.9] (n = 202) | 13.4% [8.0, 21.5] (n = 202) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 282 | 216 | 23.1% [16.2, 31.9] (n = 216) | 20.2% [14.5, 27.5] (n = 282) | 99.1% [94.9, 99.8] (n = 216) | 17.6% [11.5, 25.9] (n = 216) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 896 | 635 | 22.8% [18.5, 27.8] (n = 635) | 29.7% [25.9, 33.8] (n = 896) | 22.4% [18.2, 27.2] (n = 635) | 2.8% [1.5, 5.2] (n = 635) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 696 | 532 | 19.7% [15.4, 24.9] (n = 532) | 20.7% [16.8, 25.3] (n = 696) | 34.2% [28.7, 40.1] (n = 532) | 7.9% [5.2, 11.8] (n = 532) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 268 | 212 | 17.9% [11.8, 26.3] (n = 212) | 22.4% [16.3, 30.0] (n = 268) | 100.0% [98.2, 100.0] (n = 212) | 13.2% [8.0, 21.0] (n = 212) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 15 | 266 | 221 | 17.6% [11.7, 25.8] (n = 221) | 21.4% [15.4, 29.1] (n = 266) | 100.0% [98.3, 100.0] (n = 221) | 11.8% [7.0, 19.1] (n = 221) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 258 | 194 | 17.5% [11.2, 26.3] (n = 194) | 29.1% [21.9, 37.4] (n = 258) | 99.0% [94.4, 99.8] (n = 194) | 11.9% [6.9, 19.7] (n = 194) | low |
| mage_chronomancer | Mage | STRONG | 17 | 268 | 208 | 17.3% [11.2, 25.7] (n = 208) | 26.1% [19.3, 34.3] (n = 268) | 100.0% [98.2, 100.0] (n = 208) | 12.5% [7.4, 20.2] (n = 208) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 460 | 302 | 15.9% [11.0, 22.4] (n = 302) | 35.7% [29.9, 41.9] (n = 460) | 9.3% [5.6, 15.0] (n = 302) | 0.7% [0.1, 3.7] (n = 302) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 288 | 218 | 15.6% [10.0, 23.5] (n = 218) | 24.3% [18.0, 32.0] (n = 288) | 100.0% [98.3, 100.0] (n = 218) | 6.4% [3.2, 12.6] (n = 218) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 250 | 210 | 15.2% [9.6, 23.4] (n = 210) | 18.4% [12.6, 26.1] (n = 250) | 100.0% [98.2, 100.0] (n = 210) | 11.5% [6.7, 19.1] (n = 208) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 296 | 223 | 13.9% [8.7, 21.5] (n = 223) | 23.0% [16.6, 30.8] (n = 296) | 31.8% [24.0, 40.9] (n = 223) | 7.7% [4.1, 14.1] (n = 221) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 678 | 489 | 13.3% [9.7, 18.0] (n = 489) | 15.6% [12.2, 19.8] (n = 678) | 5.9% [3.6, 9.5] (n = 489) | 2.2% [1.0, 4.9] (n = 489) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 268 | 205 | 8.8% [4.7, 15.9] (n = 205) | 14.6% [9.6, 21.5] (n = 268) | 100.0% [98.2, 100.0] (n = 205) | 3.9% [1.5, 9.6] (n = 205) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2612 | 66.0% [63.5, 68.5] (n = 2612) | 19.3% [17.3, 21.5] (n = 2612) |
| beast-feral-rage | Beast | 263 | 43.3% [35.3, 51.8] (n = 263) | 27.4% [20.5, 35.5] (n = 263) |
| beast-pack-call | Beast | 115 | 45.2% [33.1, 58.0] (n = 115) | 19.1% [11.0, 31.1] (n = 115) |
| beast-savage-bite | Beast | 119 | 36.1% [25.2, 48.7] (n = 119) | 17.6% [10.1, 29.0] (n = 119) |
| demon-blood-pact | Demon | 154 | 53.9% [43.1, 64.4] (n = 154) | 30.5% [21.4, 41.5] (n = 154) |
| demon-damnation | Demon | 131 | 58.8% [46.9, 69.7] (n = 131) | 23.7% [15.2, 34.8] (n = 131) |
| demon-hex-of-ruin | Demon | 260 | 57.3% [48.9, 65.3] (n = 260) | 33.5% [26.2, 41.6] (n = 260) |
| flame-blade | universal | 4075 | 72.5% [70.6, 74.3] (n = 4075) | 21.2% [19.5, 23.0] (n = 4075) |
| iron-fortress | universal | 4180 | 69.7% [67.8, 71.6] (n = 4180) | 18.9% [17.4, 20.6] (n = 4180) |
| knight-aegis | Knight | 107 | 57.9% [44.7, 70.2] (n = 107) | 21.0% [12.1, 33.7] (n = 105) |
| knight-hold-the-line | Knight | 134 | 46.3% [35.3, 57.6] (n = 134) | 11.9% [6.2, 21.7] (n = 134) |
| knight-rally-banner | Knight | 122 | 52.5% [40.3, 64.3] (n = 122) | 14.8% [7.9, 25.8] (n = 122) |
| lightning-dash | universal | 2300 | 72.1% [69.6, 74.5] (n = 2300) | 19.7% [17.6, 22.1] (n = 2300) |
| mage-arcane-surge | Mage | 110 | 56.4% [43.5, 68.4] (n = 110) | 27.3% [17.4, 40.0] (n = 110) |
| mage-counterspell | Mage | 106 | 49.1% [36.2, 62.1] (n = 106) | 26.4% [16.4, 39.6] (n = 106) |
| mage-transmutation | Mage | 110 | 36.4% [24.9, 49.6] (n = 110) | 14.5% [7.6, 26.2] (n = 110) |
| mirror-curse | universal | 2288 | 53.8% [51.1, 56.5] (n = 2288) | 12.3% [10.6, 14.3] (n = 2288) |
| ninja-assassins-mark | Ninja | 105 | 53.3% [40.1, 66.1] (n = 105) | 15.2% [7.9, 27.3] (n = 105) |
| ninja-shadow-feint | Ninja | 130 | 48.5% [36.8, 60.3] (n = 130) | 24.6% [15.9, 36.0] (n = 130) |
| ninja-smoke-screen | Ninja | 122 | 50.0% [38.4, 61.6] (n = 122) | 21.3% [13.1, 32.7] (n = 122) |
| pirate-broadside | Pirate | 149 | 55.0% [43.6, 66.0] (n = 149) | 22.8% [14.8, 33.5] (n = 149) |
| pirate-plunder | Pirate | 130 | 70.0% [58.0, 79.7] (n = 130) | 31.5% [21.7, 43.3] (n = 130) |
| pirate-victory-rum | Pirate | 142 | 52.8% [41.4, 63.9] (n = 142) | 23.2% [15.2, 33.9] (n = 142) |
| samurai-focused-strike | Samurai | 115 | 34.8% [23.9, 47.5] (n = 115) | 13.9% [7.4, 24.6] (n = 115) |
| samurai-perfect-parry | Samurai | 221 | 26.7% [19.4, 35.5] (n = 221) | 7.2% [3.8, 13.4] (n = 221) |
| samurai-unwavering-blade | Samurai | 104 | 44.2% [31.6, 57.7] (n = 104) | 17.3% [9.6, 29.3] (n = 104) |
| spell-shield | universal | 2586 | 55.3% [52.7, 57.9] (n = 2586) | 6.3% [5.1, 7.7] (n = 2574) |
| time-snare | universal | 2166 | 70.0% [67.3, 72.6] (n = 2166) | 19.5% [17.4, 21.9] (n = 2166) |
| undead-deathless | Undead | 130 | 52.3% [40.2, 64.1] (n = 130) | 16.9% [9.7, 27.9] (n = 130) |
| undead-grave-chill | Undead | 138 | 37.0% [26.9, 48.3] (n = 138) | 12.3% [6.7, 21.6] (n = 138) |
| undead-raise-the-fallen | Undead | 270 | 47.8% [39.7, 56.0] (n = 270) | 16.7% [11.4, 23.6] (n = 270) |
| weakening-curse | universal | 2242 | 70.2% [67.6, 72.6] (n = 2242) | 17.6% [15.5, 19.9] (n = 2242) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29694 |
| Duels per set | 3: 3832 (47.9%); 4: 2642 (33.0%); 5: 1526 (19.1%) |
| Seat 1 wins the set | 50.0% [49.8, 50.1] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.1] (n = 29694) |
| Initial marker holder wins the set | 50.0% [49.9, 50.2] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.6] (n = 29694) |
| Tie-breaks | FINAL_SPEED: 1088 (3.7%); NONE: 28355 (95.5%); PRIORITY_MARKER: 251 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 11496 | 8466 | 47.8% [46.4, 49.2] (n = 8466) |
| Demon | 36644 | 11178 | 8219 | 48.8% [47.4, 50.3] (n = 8219) |
| Knight | 24004 | 7914 | 5843 | 54.3% [52.6, 56.0] (n = 5843) |
| Mage | 23692 | 7554 | 5582 | 47.2% [45.4, 49.0] (n = 5582) |
| Ninja | 25540 | 8562 | 6429 | 52.0% [50.4, 53.7] (n = 6429) |
| Pirate | 24964 | 8500 | 6365 | 52.0% [50.4, 53.6] (n = 6365) |
| Samurai | 36896 | 12702 | 9541 | 48.8% [47.5, 50.1] (n = 9541) |
| Undead | 34848 | 12094 | 8943 | 50.5% [49.2, 51.9] (n = 8943) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 378 | 5.3% [2.9, 9.4] (n = 378) |
| 2+1+1+1 | 2132 | 10.8% [9.2, 12.8] (n = 2132) |
| 2+2+1 | 2324 | 36.8% [34.3, 39.4] (n = 2324) |
| 3+1+1 | 1624 | 43.8% [40.6, 47.1] (n = 1624) |
| 3+2 | 4724 | 52.9% [51.1, 54.6] (n = 4724) |
| 4+1 | 2844 | 63.9% [61.6, 66.2] (n = 2844) |
| 5 | 1974 | 94.6% [93.1, 95.9] (n = 1974) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8952 |
| partnership qualifies | 2898 |
| two factions with two fighters, not partners | 4150 |

| Deck archetype | Set win rate |
|---|---|
| duo | 63.3% [61.6, 65.0] (n = 3208) |
| pair-duo | 52.6% [51.2, 53.9] (n = 3276) |
| quad | 46.2% [44.7, 47.8] (n = 3220) |
| random | 41.3% [39.8, 42.9] (n = 3188) |
| ready | 46.3% [45.1, 47.6] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59388 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 16044 | 27.0% | 15887 | 0 | 157 | 38.5% [37.4, 39.5] (n = 16044) |
| tier II | 26339 | 44.4% | 26339 | 0 | 0 | 59.4% [58.6, 60.2] (n = 26339) |
| tier III | 6943 | 11.7% | 6943 | 0 | 0 | 82.6% [81.2, 84.0] (n = 6943) |
| partnership | 10780 | 18.2% | 10747 | 0 | 33 | 56.0% [54.6, 57.3] (n = 10780) |
| pair same-faction | 13891 | 23.4% | 13879 | 0 | 12 | 57.7% [56.8, 58.6] (n = 13891) |
| pair cross-faction | 6989 | 11.8% | 6971 | 0 | 18 | 40.6% [39.1, 42.1] (n = 6989) |
| chain 1-faction | 10261 | 17.3% | 10261 | 0 | 0 | 78.5% [77.4, 79.5] (n = 10261) |
| chain 2-faction | 374 | 0.6% | 374 | 0 | 0 | 56.4% [49.3, 63.3] (n = 374) |
| chain 3-faction | 124 | 0.2% | 124 | 0 | 0 | 45.2% [33.6, 57.3] (n = 124) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 20880 / 10759 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 412 (3.8%); pair same-faction: 10261 (95.4%) |
| Most selected synergies | samurai-dojo-ii (4418), undead-horde-ii (3990), beast-wild-pack-ii (3826), demon-legion-ii (3459), pirate-crew-ii (2930), ninja-pack-ii (2928), samurai-dojo-i (2597), undead-horde-i (2568) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7411 (12.5%); 1: 19999 (33.7%); 2: 24188 (40.7%); 3: 7790 (13.1%) |
| Duel win rate with 0 synergies | 16.5% [15.3, 17.8] (n = 7411) |
| Duel win rate with 1 synergies | 42.9% [42.2, 43.6] (n = 19999) |
| Duel win rate with 2 synergies | 64.0% [63.4, 64.7] (n = 24188) |
| Duel win rate with 3 synergies | 56.5% [55.0, 58.0] (n = 7790) |
| Applied effects on a fighter | mean 3.51, sd 1.68 |
| Own sources with an applied effect | mean 2.39, sd 1.15 |
| Own synergies decided the duel (winner flips without them) | 24.0% [23.6, 24.5] (n = 51977) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 63; magic card: 18; own ability: 63; own magic: 18 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 967 (3.3%); no counter: 9601 (32.3%); one side's counter bonus applied: 19126 (64.4%) |
| The sole counter bonus wins the duel | 67.8% [66.9, 68.7] (n = 19126) |
| Counter cycle | normal: 29694 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.2% [32.9, 33.5] (n = 59388) |
| Side with magic wins | 59.5% [58.8, 60.3] (n = 19725) |
| Own magic decided the duel | 16.7% [16.0, 17.4] (n = 19707) |
| Suppressed committed magic | armor-shatter: 48; beast-feral-rage: 4; beast-pack-call: 2; beast-savage-bite: 5; demon-blood-pact: 2; demon-damnation: 6; demon-hex-of-ruin: 5; flame-blade: 80; iron-fortress: 31; knight-aegis: 4; knight-hold-the-line: 4; knight-rally-banner: 2; lightning-dash: 30; mage-arcane-surge: 2; mage-counterspell: 2; mage-transmutation: 4; mirror-curse: 28; ninja-assassins-mark: 1; ninja-shadow-feint: 4; pirate-victory-rum: 6; samurai-focused-strike: 6; samurai-perfect-parry: 8; samurai-unwavering-blade: 4; spell-shield: 37; time-snare: 26; undead-deathless: 4; undead-grave-chill: 4; undead-raise-the-fallen: 10; weakening-curse: 30 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 1751 | 56.4% [53.2, 59.5] (n = 1751) |
| beast-feral-rage | 343 | 46.4% [38.9, 53.9] (n = 343) |
| beast-pack-call | 182 | 58.2% [48.0, 67.8] (n = 182) |
| beast-savage-bite | 224 | 61.2% [52.3, 69.3] (n = 224) |
| demon-blood-pact | 226 | 66.4% [57.4, 74.3] (n = 226) |
| demon-damnation | 198 | 60.1% [50.2, 69.2] (n = 198) |
| demon-hex-of-ruin | 344 | 59.6% [52.3, 66.5] (n = 344) |
| flame-blade | 3209 | 70.7% [68.5, 72.8] (n = 3209) |
| iron-fortress | 2129 | 59.4% [56.4, 62.3] (n = 2129) |
| knight-aegis | 178 | 74.2% [64.2, 82.1] (n = 178) |
| knight-hold-the-line | 196 | 64.3% [54.6, 72.9] (n = 196) |
| knight-rally-banner | 197 | 66.5% [56.7, 75.1] (n = 197) |
| lightning-dash | 1431 | 64.8% [61.3, 68.1] (n = 1431) |
| mage-arcane-surge | 182 | 66.5% [56.4, 75.3] (n = 182) |
| mage-counterspell | 219 | 60.7% [51.6, 69.2] (n = 219) |
| mage-transmutation | 184 | 48.9% [38.9, 59.0] (n = 184) |
| mirror-curse | 1430 | 47.1% [43.5, 50.7] (n = 1430) |
| ninja-assassins-mark | 177 | 64.4% [54.1, 73.5] (n = 177) |
| ninja-shadow-feint | 208 | 62.5% [53.2, 71.0] (n = 208) |
| ninja-smoke-screen | 183 | 67.2% [57.2, 75.9] (n = 183) |
| pirate-broadside | 235 | 68.1% [59.7, 75.5] (n = 235) |
| pirate-plunder | 182 | 70.9% [60.7, 79.3] (n = 182) |
| pirate-victory-rum | 215 | 62.3% [52.7, 71.0] (n = 215) |
| samurai-focused-strike | 200 | 58.5% [49.1, 67.4] (n = 200) |
| samurai-perfect-parry | 342 | 45.6% [38.2, 53.2] (n = 342) |
| samurai-unwavering-blade | 163 | 71.2% [60.9, 79.7] (n = 163) |
| spell-shield | 1719 | 41.4% [38.3, 44.5] (n = 1719) |
| time-snare | 1356 | 61.7% [58.0, 65.1] (n = 1356) |
| undead-deathless | 208 | 57.7% [48.0, 66.8] (n = 208) |
| undead-grave-chill | 216 | 60.2% [51.0, 68.7] (n = 216) |
| undead-raise-the-fallen | 355 | 50.7% [43.7, 57.7] (n = 355) |
| weakening-curse | 1343 | 63.9% [60.3, 67.3] (n = 1343) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 5679 (19.1%); chaotic-battlefield: 6225 (21.0%); heavy-fog: 5942 (20.0%); knights-kingdom: 5833 (19.6%); wind-festival: 6015 (20.3%) |
| Chosen by the previous loser | blood-moon: 4147; chaotic-battlefield: 4613; heavy-fog: 4250; knights-kingdom: 4297; wind-festival: 4387 |
| The chooser wins the duel | 36.9% [35.9, 37.8] (n = 21694) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 35.59, sd 5.72; max 67 |
| Loser's power | mean 28.55, sd 5.02 |
| Margin | mean 7.04, sd 5.40; max 38 |
| Final power quantiles (10/25/50/75/90%) | 24 / 28 / 32 / 36 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 15 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.1% [59.5, 60.7] (n = 26133) |
| strength MODERATE | 45.5% [44.7, 46.2] (n = 21787) |
| strength STRONG | 38.9% [37.5, 40.4] (n = 7503) |
| strength EXCEPTIONAL | 29.3% [27.4, 31.2] (n = 3965) |
| stat total 15 | 27.5% [25.1, 30.0] (n = 2399) |
| stat total 16 | 32.0% [28.9, 35.3] (n = 1566) |
| stat total 17 | 34.5% [31.3, 37.8] (n = 1609) |
| stat total 18 | 40.1% [38.5, 41.8] (n = 5894) |
| stat total 19 | 43.7% [42.8, 44.6] (n = 16554) |
| stat total 20 | 51.0% [49.2, 52.8] (n = 5233) |
| stat total 21 | 60.3% [59.5, 61.1] (n = 20492) |
| stat total 22 | 59.5% [57.9, 61.2] (n = 5641) |
| submitted stance ATTACK | 58.2% [57.5, 58.8] (n = 26861) |
| submitted stance DEFENSE | 50.6% [49.6, 51.5] (n = 17561) |
| submitted stance SPEED | 34.7% [33.8, 35.6] (n = 14966) |
| Own ability decisive (all fighters) | 8.7% [8.4, 9.0] (n = 59325) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| undead_skeleton_sentry | Undead | WEAK | 21 | 702 | 553 | 72.7% [67.4, 77.4] (n = 553) | 59.5% [54.7, 64.2] (n = 702) | 74.3% [69.2, 78.9] (n = 553) | 13.9% [10.4, 18.5] (n = 553) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 688 | 551 | 68.8% [63.0, 74.1] (n = 551) | 65.8% [61.2, 70.2] (n = 688) | 43.0% [37.2, 49.1] (n = 551) | 8.0% [5.4, 11.6] (n = 551) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 808 | 662 | 66.8% [61.9, 71.3] (n = 662) | 63.2% [59.1, 67.2] (n = 808) | 91.5% [88.2, 94.0] (n = 662) | 18.7% [15.0, 23.1] (n = 662) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 702 | 583 | 65.7% [60.6, 70.5] (n = 583) | 65.7% [61.2, 69.9] (n = 702) | 16.0% [12.2, 20.6] (n = 583) | 3.6% [2.0, 6.4] (n = 583) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 750 | 582 | 65.1% [59.5, 70.3] (n = 582) | 61.3% [57.0, 65.5] (n = 750) | 28.5% [23.7, 33.9] (n = 582) | 6.5% [4.3, 9.9] (n = 582) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 916 | 751 | 64.3% [59.7, 68.7] (n = 751) | 64.1% [60.1, 67.8] (n = 916) | 11.6% [8.8, 15.2] (n = 751) | 1.1% [0.4, 2.7] (n = 751) | high |
| beast_cave_bear | Beast | WEAK | 21 | 578 | 452 | 63.9% [57.9, 69.6] (n = 452) | 60.0% [55.1, 64.8] (n = 578) | 77.4% [71.9, 82.2] (n = 452) | 13.5% [9.6, 18.6] (n = 452) | high |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 644 | 528 | 63.6% [57.9, 69.0] (n = 528) | 61.5% [56.8, 66.0] (n = 644) | 40.9% [35.3, 46.8] (n = 528) | 5.7% [3.5, 9.1] (n = 528) | high |
| samurai_lantern_watch | Samurai | WEAK | 21 | 616 | 464 | 63.4% [56.9, 69.4] (n = 464) | 60.1% [55.0, 64.9] (n = 616) | 35.3% [29.4, 41.8] (n = 464) | 6.0% [3.7, 9.8] (n = 464) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 504 | 62.9% [57.1, 68.3] (n = 504) | 58.8% [54.0, 63.4] (n = 626) | 82.5% [77.1, 86.9] (n = 504) | 12.1% [8.7, 16.5] (n = 504) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 586 | 429 | 62.7% [56.6, 68.4] (n = 429) | 57.8% [53.1, 62.5] (n = 586) | 98.6% [96.0, 99.5] (n = 429) | 8.2% [5.3, 12.6] (n = 425) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 814 | 685 | 62.5% [57.6, 67.1] (n = 685) | 64.5% [60.2, 68.6] (n = 814) | 33.0% [28.2, 38.1] (n = 685) | 4.7% [2.9, 7.3] (n = 685) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 760 | 641 | 62.2% [57.0, 67.2] (n = 641) | 60.1% [55.8, 64.3] (n = 760) | 36.7% [31.7, 41.9] (n = 641) | 8.7% [6.1, 12.3] (n = 641) | high |
| mage_battle_mage | Mage | WEAK | 21 | 712 | 541 | 61.7% [55.9, 67.3] (n = 541) | 61.1% [56.5, 65.5] (n = 712) | 37.2% [31.8, 42.9] (n = 541) | 6.1% [3.9, 9.5] (n = 541) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 794 | 634 | 61.4% [56.1, 66.3] (n = 634) | 62.6% [58.4, 66.6] (n = 794) | 28.2% [23.7, 33.3] (n = 634) | 7.1% [4.8, 10.3] (n = 634) | high |
| ninja_moon_veil | Ninja | WEAK | 21 | 798 | 644 | 60.6% [55.3, 65.6] (n = 644) | 61.2% [56.9, 65.3] (n = 798) | 34.8% [29.9, 40.0] (n = 644) | 11.2% [8.3, 14.9] (n = 644) | high |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 736 | 586 | 60.4% [55.3, 65.3] (n = 586) | 62.9% [58.6, 67.1] (n = 736) | 34.3% [29.3, 39.7] (n = 586) | 4.1% [2.4, 6.8] (n = 586) | high |
| knight_iron_charger | Knight | WEAK | 21 | 708 | 578 | 60.4% [54.9, 65.6] (n = 578) | 59.5% [54.7, 64.1] (n = 708) | 5.2% [3.2, 8.3] (n = 578) | 1.0% [0.4, 3.0] (n = 578) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 682 | 540 | 60.4% [54.7, 65.8] (n = 540) | 64.8% [60.1, 69.3] (n = 682) | 12.4% [9.1, 16.7] (n = 540) | 3.0% [1.5, 5.8] (n = 540) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 898 | 709 | 60.2% [55.2, 65.0] (n = 709) | 65.6% [61.8, 69.2] (n = 898) | 27.5% [23.0, 32.5] (n = 709) | 1.4% [0.6, 3.1] (n = 709) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 798 | 645 | 59.8% [54.6, 64.9] (n = 645) | 61.0% [56.7, 65.2] (n = 798) | 30.1% [25.5, 35.1] (n = 645) | 1.4% [0.6, 3.3] (n = 645) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 720 | 555 | 59.8% [54.1, 65.3] (n = 555) | 58.2% [53.8, 62.4] (n = 720) | 44.0% [38.5, 49.6] (n = 555) | 6.5% [4.1, 10.1] (n = 555) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 748 | 609 | 59.6% [54.4, 64.6] (n = 609) | 62.8% [58.8, 66.7] (n = 748) | 73.2% [68.7, 77.3] (n = 609) | 6.6% [4.5, 9.6] (n = 609) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 1504 | 1109 | 59.6% [55.6, 63.5] (n = 1109) | 56.6% [53.5, 59.6] (n = 1504) | 75.3% [71.8, 78.5] (n = 1109) | 7.3% [5.5, 9.7] (n = 1109) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 1972 | 1513 | 59.5% [56.0, 62.8] (n = 1513) | 61.2% [58.6, 63.7] (n = 1972) | 5.7% [4.3, 7.5] (n = 1513) | 0.9% [0.4, 1.7] (n = 1513) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 1608 | 1268 | 59.2% [55.5, 62.8] (n = 1268) | 56.6% [53.7, 59.4] (n = 1608) | 69.3% [65.8, 72.6] (n = 1268) | 9.7% [7.7, 12.2] (n = 1268) | high |
| knight_grail_seeker | Knight | WEAK | 21 | 670 | 538 | 59.1% [53.0, 65.0] (n = 538) | 61.9% [57.1, 66.5] (n = 670) | 41.1% [35.4, 47.0] (n = 538) | 5.4% [3.3, 8.6] (n = 538) |  |
| undead_restless_shade | Undead | WEAK | 21 | 698 | 544 | 58.8% [53.1, 64.3] (n = 544) | 56.4% [52.0, 60.8] (n = 698) | 77.2% [71.9, 81.8] (n = 544) | 7.7% [5.2, 11.4] (n = 544) |  |
| undead_grave_digger | Undead | WEAK | 21 | 1582 | 1207 | 58.6% [54.9, 62.2] (n = 1207) | 57.8% [55.0, 60.6] (n = 1582) | 35.0% [31.4, 38.8] (n = 1207) | 7.7% [5.9, 10.0] (n = 1207) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 762 | 628 | 57.6% [52.3, 62.9] (n = 628) | 59.8% [55.4, 64.1] (n = 762) | 30.9% [25.9, 36.4] (n = 628) | 3.7% [2.1, 6.2] (n = 628) |  |
| beast_wild_boar | Beast | WEAK | 21 | 664 | 526 | 57.6% [51.9, 63.1] (n = 526) | 59.5% [54.8, 64.0] (n = 664) | 17.5% [13.4, 22.6] (n = 526) | 4.0% [2.3, 6.9] (n = 526) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 466 | 327 | 57.5% [50.4, 64.3] (n = 327) | 52.8% [47.1, 58.4] (n = 466) | 94.5% [89.9, 97.1] (n = 327) | 20.2% [14.9, 26.8] (n = 327) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 1616 | 1164 | 56.6% [52.9, 60.3] (n = 1164) | 56.8% [53.9, 59.7] (n = 1616) | 45.9% [41.9, 49.9] (n = 1164) | 5.3% [3.8, 7.5] (n = 1164) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 552 | 381 | 56.4% [49.5, 63.1] (n = 381) | 53.8% [48.6, 58.9] (n = 552) | 52.0% [45.1, 58.8] (n = 381) | 7.9% [4.9, 12.5] (n = 381) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 708 | 548 | 56.0% [50.3, 61.6] (n = 548) | 59.5% [54.6, 64.2] (n = 708) | 24.6% [19.8, 30.2] (n = 548) | 5.1% [3.1, 8.3] (n = 548) |  |
| demon_soul_taker | Demon | STRONG | 18 | 506 | 342 | 55.8% [48.5, 62.9] (n = 342) | 42.9% [37.2, 48.7] (n = 506) | 99.1% [96.7, 99.8] (n = 342) | 25.4% [19.6, 32.3] (n = 342) |  |
| undead_bone_archer | Undead | WEAK | 21 | 654 | 517 | 55.5% [49.6, 61.3] (n = 517) | 55.2% [50.4, 59.9] (n = 654) | 55.7% [49.7, 61.5] (n = 517) | 10.8% [7.7, 15.1] (n = 517) |  |
| mage_ley_walker | Mage | WEAK | 21 | 694 | 577 | 55.5% [50.0, 60.8] (n = 577) | 58.1% [53.4, 62.6] (n = 694) | 42.5% [36.6, 48.5] (n = 577) | 9.2% [6.4, 12.9] (n = 577) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 650 | 513 | 55.0% [49.0, 60.8] (n = 513) | 60.3% [55.4, 65.0] (n = 650) | 44.8% [38.7, 51.2] (n = 513) | 5.8% [3.6, 9.3] (n = 513) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1760 | 1338 | 54.9% [51.3, 58.5] (n = 1338) | 59.9% [57.1, 62.6] (n = 1760) | 16.4% [13.7, 19.5] (n = 1338) | 1.0% [0.5, 2.1] (n = 1338) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 440 | 319 | 54.9% [47.2, 62.3] (n = 319) | 49.1% [43.2, 55.0] (n = 440) | 67.7% [60.2, 74.4] (n = 319) | 15.0% [10.6, 21.0] (n = 319) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 486 | 365 | 54.0% [46.9, 60.9] (n = 365) | 43.2% [37.6, 48.9] (n = 486) | 58.4% [51.0, 65.3] (n = 365) | 10.4% [6.6, 16.0] (n = 365) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 1558 | 1146 | 53.8% [50.0, 57.6] (n = 1146) | 57.4% [54.4, 60.5] (n = 1558) | 45.1% [41.2, 49.1] (n = 1146) | 6.5% [4.8, 8.8] (n = 1146) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 568 | 437 | 53.1% [46.8, 59.3] (n = 437) | 57.2% [52.0, 62.3] (n = 568) | 5.5% [3.2, 9.2] (n = 437) | 0.5% [0.1, 2.5] (n = 437) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 484 | 326 | 52.8% [45.4, 60.0] (n = 326) | 51.9% [46.1, 57.5] (n = 484) | 39.0% [32.0, 46.4] (n = 326) | 12.0% [7.8, 18.0] (n = 326) |  |
| mage_star_sage | Mage | MODERATE | 20 | 510 | 375 | 52.5% [45.8, 59.2] (n = 375) | 56.3% [50.5, 61.9] (n = 510) | 37.3% [30.7, 44.5] (n = 375) | 7.2% [4.2, 12.2] (n = 375) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 582 | 415 | 52.3% [45.8, 58.7] (n = 415) | 49.7% [44.3, 55.0] (n = 582) | 18.1% [13.6, 23.6] (n = 415) | 4.6% [2.5, 8.2] (n = 415) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 428 | 267 | 52.1% [44.0, 60.0] (n = 267) | 45.3% [39.1, 51.7] (n = 428) | 97.0% [92.5, 98.8] (n = 267) | 23.6% [17.2, 31.4] (n = 267) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 460 | 343 | 51.3% [43.9, 58.7] (n = 343) | 49.8% [44.1, 55.5] (n = 460) | 60.3% [52.4, 67.8] (n = 343) | 14.6% [10.0, 20.8] (n = 343) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 368 | 256 | 50.8% [42.3, 59.2] (n = 256) | 41.0% [34.4, 48.0] (n = 368) | 98.4% [94.5, 99.6] (n = 256) | 28.5% [21.5, 36.8] (n = 256) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 522 | 355 | 49.9% [42.9, 56.8] (n = 355) | 43.7% [38.3, 49.2] (n = 522) | 92.7% [87.8, 95.7] (n = 355) | 12.5% [8.4, 18.1] (n = 353) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 604 | 466 | 49.8% [43.8, 55.8] (n = 466) | 54.0% [48.9, 58.9] (n = 604) | 62.7% [56.1, 68.8] (n = 466) | 6.4% [3.9, 10.3] (n = 466) |  |
| beast_den_mother | Beast | MODERATE | 20 | 552 | 412 | 49.0% [42.5, 55.6] (n = 412) | 50.9% [45.6, 56.2] (n = 552) | 58.5% [51.8, 64.9] (n = 412) | 6.7% [4.0, 10.7] (n = 406) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1326 | 982 | 49.0% [44.7, 53.3] (n = 982) | 50.6% [47.4, 53.8] (n = 1326) | 33.4% [29.3, 37.8] (n = 982) | 6.8% [4.9, 9.4] (n = 982) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 502 | 400 | 48.8% [41.9, 55.6] (n = 400) | 45.6% [40.0, 51.3] (n = 502) | 99.5% [97.2, 99.9] (n = 400) | 6.8% [3.9, 11.4] (n = 398) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 528 | 393 | 48.6% [42.2, 55.0] (n = 393) | 48.7% [43.2, 54.2] (n = 528) | 92.4% [87.9, 95.3] (n = 393) | 29.7% [24.1, 36.1] (n = 380) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 1188 | 893 | 48.0% [43.8, 52.3] (n = 893) | 45.0% [41.4, 48.7] (n = 1188) | 63.7% [59.5, 67.8] (n = 893) | 8.6% [6.4, 11.5] (n = 885) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 518 | 378 | 47.9% [41.1, 54.8] (n = 378) | 48.1% [42.7, 53.5] (n = 518) | 94.7% [90.5, 97.1] (n = 378) | 21.2% [15.9, 27.6] (n = 378) |  |
| demon_night_terror | Demon | MODERATE | 19 | 1146 | 776 | 47.7% [43.0, 52.4] (n = 776) | 44.1% [40.5, 47.7] (n = 1146) | 40.9% [36.1, 45.8] (n = 776) | 11.5% [8.8, 14.9] (n = 776) |  |
| beast_silverback | Beast | MODERATE | 20 | 580 | 442 | 47.3% [41.2, 53.4] (n = 442) | 49.1% [44.3, 54.0] (n = 580) | 29.4% [23.7, 35.8] (n = 442) | 3.4% [1.7, 6.6] (n = 442) |  |
| mage_storm_caller | Mage | STRONG | 18 | 422 | 290 | 47.2% [39.5, 55.1] (n = 290) | 39.6% [33.6, 45.9] (n = 422) | 99.3% [96.2, 99.9] (n = 290) | 17.9% [12.6, 24.9] (n = 290) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 542 | 409 | 46.9% [40.3, 53.7] (n = 409) | 52.4% [46.9, 57.8] (n = 542) | 91.2% [86.2, 94.5] (n = 409) | 18.6% [13.9, 24.5] (n = 409) |  |
| undead_ghoul | Undead | MODERATE | 19 | 1232 | 977 | 46.4% [42.2, 50.6] (n = 977) | 45.1% [41.6, 48.7] (n = 1232) | 98.5% [97.0, 99.2] (n = 977) | 11.8% [9.3, 14.8] (n = 977) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 620 | 485 | 45.8% [39.8, 51.9] (n = 485) | 51.1% [46.3, 56.0] (n = 620) | 41.4% [35.3, 47.9] (n = 485) | 6.4% [4.0, 10.1] (n = 485) |  |
| undead_wraith | Undead | MODERATE | 19 | 1094 | 785 | 45.5% [40.9, 50.2] (n = 785) | 45.5% [41.8, 49.3] (n = 1094) | 46.0% [41.2, 50.8] (n = 785) | 9.2% [6.7, 12.4] (n = 785) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 390 | 258 | 45.0% [36.7, 53.5] (n = 258) | 40.3% [34.5, 46.3] (n = 390) | 99.2% [95.7, 99.9] (n = 258) | 25.6% [18.8, 33.8] (n = 258) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 484 | 378 | 44.7% [38.2, 51.4] (n = 378) | 46.5% [40.9, 52.1] (n = 484) | 36.5% [29.9, 43.7] (n = 378) | 3.7% [1.8, 7.3] (n = 378) |  |
| undead_grave_warden | Undead | STRONG | 18 | 392 | 279 | 44.1% [36.4, 52.1] (n = 279) | 41.8% [35.6, 48.4] (n = 392) | 92.8% [87.3, 96.1] (n = 279) | 14.3% [9.6, 20.9] (n = 279) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 418 | 281 | 43.8% [35.8, 52.0] (n = 281) | 42.3% [36.2, 48.8] (n = 418) | 48.0% [40.0, 56.1] (n = 281) | 11.0% [6.9, 17.2] (n = 281) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 438 | 304 | 43.8% [36.6, 51.2] (n = 304) | 34.2% [28.8, 40.2] (n = 438) | 77.0% [70.1, 82.7] (n = 304) | 23.0% [17.1, 30.3] (n = 304) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 446 | 300 | 43.7% [36.5, 51.1] (n = 300) | 49.3% [43.3, 55.3] (n = 446) | 25.3% [19.2, 32.7] (n = 300) | 2.7% [1.1, 6.6] (n = 300) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 520 | 386 | 43.5% [37.0, 50.3] (n = 386) | 47.1% [41.9, 52.4] (n = 520) | 97.9% [94.8, 99.2] (n = 386) | 14.5% [10.4, 20.0] (n = 386) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 1124 | 790 | 43.4% [38.9, 48.0] (n = 790) | 41.9% [38.2, 45.7] (n = 1124) | 98.5% [96.7, 99.3] (n = 790) | 11.9% [9.2, 15.3] (n = 790) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 418 | 277 | 43.3% [35.5, 51.4] (n = 277) | 40.4% [34.2, 46.9] (n = 418) | 90.3% [84.4, 94.1] (n = 277) | 19.3% [13.7, 26.4] (n = 275) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 466 | 346 | 42.8% [35.7, 50.2] (n = 346) | 44.0% [38.1, 50.0] (n = 466) | 34.4% [28.0, 41.4] (n = 346) | 6.1% [3.4, 10.6] (n = 346) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 516 | 361 | 42.4% [36.0, 49.1] (n = 361) | 47.1% [41.7, 52.5] (n = 516) | 33.5% [26.9, 40.8] (n = 361) | 6.1% [3.5, 10.4] (n = 361) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 510 | 329 | 42.2% [35.0, 49.8] (n = 329) | 44.7% [39.1, 50.4] (n = 510) | 52.0% [44.6, 59.2] (n = 329) | 8.2% [5.0, 13.3] (n = 329) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 454 | 315 | 42.2% [34.9, 49.9] (n = 315) | 45.8% [40.0, 51.7] (n = 454) | 28.6% [22.2, 36.0] (n = 315) | 2.5% [1.0, 6.3] (n = 315) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 516 | 361 | 41.8% [35.1, 48.9] (n = 361) | 47.3% [41.7, 52.9] (n = 516) | 38.0% [31.3, 45.1] (n = 361) | 4.2% [2.1, 8.1] (n = 361) |  |
| undead_banshee | Undead | STRONG | 18 | 1084 | 722 | 41.8% [36.9, 46.9] (n = 722) | 39.3% [35.7, 43.1] (n = 1084) | 95.4% [92.8, 97.1] (n = 722) | 19.7% [15.9, 24.0] (n = 722) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 368 | 264 | 41.7% [34.2, 49.6] (n = 264) | 35.9% [29.8, 42.4] (n = 368) | 48.9% [41.1, 56.7] (n = 264) | 14.4% [9.5, 21.1] (n = 264) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 1088 | 823 | 41.6% [37.1, 46.1] (n = 823) | 42.0% [38.4, 45.7] (n = 1088) | 54.2% [49.5, 58.8] (n = 823) | 6.3% [4.4, 9.0] (n = 823) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 514 | 328 | 41.5% [34.2, 49.1] (n = 328) | 45.9% [40.6, 51.4] (n = 514) | 33.2% [26.6, 40.6] (n = 328) | 3.7% [1.8, 7.5] (n = 328) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 348 | 231 | 41.1% [32.5, 50.3] (n = 231) | 33.6% [27.3, 40.6] (n = 348) | 100.0% [98.4, 100.0] (n = 231) | 35.5% [27.3, 44.7] (n = 231) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 422 | 318 | 40.9% [33.7, 48.5] (n = 318) | 44.8% [38.7, 51.0] (n = 422) | 36.8% [29.6, 44.6] (n = 318) | 8.2% [4.9, 13.4] (n = 318) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 482 | 353 | 40.5% [33.6, 47.8] (n = 353) | 44.0% [38.5, 49.6] (n = 482) | 30.0% [23.6, 37.3] (n = 353) | 4.0% [2.0, 7.8] (n = 349) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 1074 | 749 | 39.8% [35.3, 44.4] (n = 749) | 42.0% [38.3, 45.8] (n = 1074) | 27.0% [22.8, 31.5] (n = 749) | 2.7% [1.5, 4.8] (n = 749) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 412 | 299 | 39.1% [31.8, 46.9] (n = 299) | 43.0% [37.0, 49.1] (n = 412) | 42.8% [35.2, 50.7] (n = 299) | 7.0% [3.9, 12.2] (n = 299) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 452 | 298 | 38.9% [31.7, 46.7] (n = 298) | 40.7% [35.0, 46.6] (n = 452) | 70.8% [63.3, 77.3] (n = 298) | 12.9% [8.5, 19.2] (n = 294) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 1172 | 852 | 38.8% [34.6, 43.3] (n = 852) | 42.1% [38.5, 45.7] (n = 1172) | 32.7% [28.5, 37.3] (n = 852) | 7.3% [5.2, 10.0] (n = 852) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 522 | 336 | 38.7% [32.2, 45.6] (n = 336) | 45.4% [39.9, 51.0] (n = 522) | 17.0% [12.2, 23.1] (n = 336) | 3.9% [1.9, 7.9] (n = 336) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 524 | 420 | 38.3% [32.4, 44.6] (n = 420) | 41.2% [36.1, 46.5] (n = 524) | 57.1% [50.5, 63.6] (n = 420) | 6.9% [4.3, 10.9] (n = 420) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 1068 | 814 | 37.1% [32.6, 41.8] (n = 814) | 40.6% [36.9, 44.5] (n = 1068) | 98.5% [96.8, 99.3] (n = 814) | 10.2% [7.7, 13.4] (n = 814) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 448 | 309 | 36.9% [29.8, 44.6] (n = 309) | 48.0% [42.1, 53.9] (n = 448) | 100.0% [98.8, 100.0] (n = 309) | 6.9% [4.0, 11.8] (n = 303) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 532 | 396 | 36.6% [30.5, 43.2] (n = 396) | 41.4% [36.1, 46.8] (n = 532) | 40.4% [33.7, 47.5] (n = 396) | 3.3% [1.6, 6.5] (n = 396) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 382 | 265 | 36.6% [29.0, 45.0] (n = 265) | 31.4% [25.3, 38.3] (n = 382) | 98.5% [94.7, 99.6] (n = 265) | 10.2% [6.1, 16.4] (n = 265) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 838 | 576 | 35.8% [30.5, 41.3] (n = 576) | 27.6% [23.8, 31.7] (n = 838) | 96.9% [94.2, 98.3] (n = 576) | 14.4% [10.9, 18.8] (n = 576) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 418 | 285 | 35.4% [28.6, 43.0] (n = 285) | 46.2% [40.1, 52.4] (n = 418) | 30.2% [23.0, 38.5] (n = 285) | 7.7% [4.4, 13.3] (n = 285) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 464 | 343 | 34.7% [28.4, 41.5] (n = 343) | 34.1% [28.5, 40.1] (n = 464) | 99.4% [96.8, 99.9] (n = 343) | 9.0% [5.6, 14.2] (n = 343) | low |
| undead_revenant | Undead | MODERATE | 19 | 468 | 334 | 34.4% [27.7, 41.8] (n = 334) | 44.0% [38.1, 50.1] (n = 468) | 12.0% [8.0, 17.6] (n = 334) | 2.4% [0.9, 6.0] (n = 334) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 342 | 215 | 34.4% [26.3, 43.6] (n = 215) | 32.5% [26.5, 39.1] (n = 342) | 97.2% [92.2, 99.0] (n = 215) | 17.5% [11.7, 25.5] (n = 211) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 510 | 352 | 34.4% [28.1, 41.2] (n = 352) | 41.6% [36.3, 47.0] (n = 510) | 14.8% [10.4, 20.6] (n = 352) | 1.1% [0.3, 4.0] (n = 352) | low |
| mage_alchemist | Mage | STRONG | 18 | 376 | 254 | 33.9% [26.4, 42.2] (n = 254) | 34.8% [28.5, 41.8] (n = 376) | 99.2% [95.7, 99.9] (n = 254) | 11.0% [6.8, 17.4] (n = 254) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 348 | 222 | 32.4% [24.6, 41.3] (n = 222) | 33.9% [27.4, 41.1] (n = 348) | 100.0% [98.3, 100.0] (n = 222) | 15.8% [10.3, 23.3] (n = 222) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 386 | 259 | 32.0% [24.5, 40.7] (n = 259) | 36.3% [30.0, 43.0] (n = 386) | 96.1% [91.3, 98.3] (n = 259) | 16.6% [11.4, 23.5] (n = 259) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 964 | 682 | 32.0% [27.3, 37.0] (n = 682) | 32.6% [28.8, 36.6] (n = 964) | 48.2% [43.2, 53.3] (n = 682) | 9.5% [6.9, 13.0] (n = 682) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 378 | 251 | 30.7% [23.9, 38.4] (n = 251) | 38.4% [32.0, 45.1] (n = 378) | 96.8% [92.1, 98.8] (n = 251) | 10.4% [6.3, 16.5] (n = 251) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 396 | 232 | 30.6% [23.0, 39.5] (n = 232) | 36.4% [30.6, 42.6] (n = 396) | 98.3% [93.9, 99.5] (n = 232) | 21.1% [14.5, 29.6] (n = 232) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 368 | 239 | 30.1% [22.7, 38.7] (n = 239) | 30.7% [24.7, 37.4] (n = 368) | 99.2% [95.4, 99.9] (n = 239) | 17.6% [11.6, 25.7] (n = 239) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 958 | 674 | 30.0% [25.5, 34.8] (n = 674) | 33.5% [29.8, 37.4] (n = 958) | 14.8% [11.4, 19.1] (n = 674) | 2.2% [1.1, 4.3] (n = 674) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 368 | 247 | 30.0% [22.7, 38.4] (n = 247) | 29.9% [24.2, 36.3] (n = 368) | 99.2% [95.6, 99.9] (n = 247) | 17.0% [11.5, 24.4] (n = 247) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 392 | 264 | 29.2% [22.2, 37.3] (n = 264) | 34.2% [27.9, 41.0] (n = 392) | 100.0% [98.6, 100.0] (n = 264) | 21.2% [15.2, 28.8] (n = 264) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 406 | 287 | 27.2% [20.6, 34.9] (n = 287) | 34.5% [28.4, 41.1] (n = 406) | 44.3% [36.6, 52.2] (n = 287) | 15.4% [10.5, 22.1] (n = 285) | low |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 358 | 262 | 26.3% [19.6, 34.4] (n = 262) | 29.9% [23.8, 36.8] (n = 358) | 98.5% [94.6, 99.6] (n = 262) | 19.5% [13.6, 27.0] (n = 262) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 380 | 248 | 24.2% [17.3, 32.7] (n = 248) | 30.8% [24.9, 37.4] (n = 380) | 95.6% [90.6, 98.0] (n = 248) | 14.1% [9.0, 21.5] (n = 248) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 354 | 253 | 23.3% [16.6, 31.7] (n = 253) | 32.8% [26.4, 39.9] (n = 354) | 96.8% [92.1, 98.8] (n = 253) | 14.3% [9.3, 21.5] (n = 251) | low |
| mage_chronomancer | Mage | STRONG | 17 | 356 | 259 | 22.8% [16.4, 30.8] (n = 259) | 34.8% [28.5, 41.8] (n = 356) | 98.5% [94.6, 99.6] (n = 259) | 9.7% [5.8, 15.7] (n = 259) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 15 | 352 | 249 | 22.5% [16.2, 30.3] (n = 249) | 31.8% [25.6, 38.7] (n = 352) | 100.0% [98.5, 100.0] (n = 249) | 11.2% [7.0, 17.6] (n = 249) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 354 | 246 | 18.3% [12.6, 25.7] (n = 246) | 24.9% [19.5, 31.1] (n = 354) | 98.4% [94.3, 99.5] (n = 246) | 10.2% [6.0, 16.6] (n = 246) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 372 | 255 | 17.6% [12.0, 25.1] (n = 255) | 28.0% [22.1, 34.7] (n = 372) | 100.0% [98.5, 100.0] (n = 255) | 9.6% [5.6, 15.9] (n = 251) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 1751 | 56.4% [53.2, 59.5] (n = 1751) | 17.8% [15.4, 20.3] (n = 1751) |
| beast-feral-rage | Beast | 343 | 46.4% [38.9, 53.9] (n = 343) | 19.5% [14.4, 26.0] (n = 343) |
| beast-pack-call | Beast | 182 | 58.2% [48.0, 67.8] (n = 182) | 14.8% [9.1, 23.3] (n = 182) |
| beast-savage-bite | Beast | 224 | 61.2% [52.3, 69.3] (n = 224) | 15.2% [9.6, 23.3] (n = 224) |
| demon-blood-pact | Demon | 226 | 66.4% [57.4, 74.3] (n = 226) | 19.5% [13.3, 27.5] (n = 226) |
| demon-damnation | Demon | 198 | 60.1% [50.2, 69.2] (n = 198) | 21.1% [14.2, 30.2] (n = 194) |
| demon-hex-of-ruin | Demon | 344 | 59.6% [52.3, 66.5] (n = 344) | 22.1% [16.5, 28.9] (n = 344) |
| flame-blade | universal | 3209 | 70.7% [68.5, 72.8] (n = 3209) | 20.1% [18.3, 22.1] (n = 3209) |
| iron-fortress | universal | 2129 | 59.4% [56.4, 62.3] (n = 2129) | 18.5% [16.3, 21.0] (n = 2129) |
| knight-aegis | Knight | 178 | 74.2% [64.2, 82.1] (n = 178) | 9.1% [4.7, 16.8] (n = 176) |
| knight-hold-the-line | Knight | 196 | 64.3% [54.6, 72.9] (n = 196) | 17.3% [11.2, 26.0] (n = 196) |
| knight-rally-banner | Knight | 197 | 66.5% [56.7, 75.1] (n = 197) | 16.2% [10.4, 24.5] (n = 197) |
| lightning-dash | universal | 1431 | 64.8% [61.3, 68.1] (n = 1431) | 19.9% [17.2, 22.9] (n = 1431) |
| mage-arcane-surge | Mage | 182 | 66.5% [56.4, 75.3] (n = 182) | 22.0% [15.0, 31.1] (n = 182) |
| mage-counterspell | Mage | 219 | 60.7% [51.6, 69.2] (n = 219) | 16.4% [10.8, 24.2] (n = 219) |
| mage-transmutation | Mage | 184 | 48.9% [38.9, 59.0] (n = 184) | 15.8% [9.9, 24.1] (n = 184) |
| mirror-curse | universal | 1430 | 47.1% [43.5, 50.7] (n = 1430) | 15.4% [12.9, 18.2] (n = 1430) |
| ninja-assassins-mark | Ninja | 177 | 64.4% [54.1, 73.5] (n = 177) | 15.3% [9.5, 23.5] (n = 177) |
| ninja-shadow-feint | Ninja | 208 | 62.5% [53.2, 71.0] (n = 208) | 28.8% [21.1, 38.0] (n = 208) |
| ninja-smoke-screen | Ninja | 183 | 67.2% [57.2, 75.9] (n = 183) | 18.0% [11.9, 26.4] (n = 183) |
| pirate-broadside | Pirate | 235 | 68.1% [59.7, 75.5] (n = 235) | 18.7% [12.9, 26.4] (n = 235) |
| pirate-plunder | Pirate | 182 | 70.9% [60.7, 79.3] (n = 182) | 18.7% [12.3, 27.4] (n = 182) |
| pirate-victory-rum | Pirate | 215 | 62.3% [52.7, 71.0] (n = 215) | 8.8% [4.8, 15.6] (n = 215) |
| samurai-focused-strike | Samurai | 200 | 58.5% [49.1, 67.4] (n = 200) | 12.5% [7.4, 20.3] (n = 200) |
| samurai-perfect-parry | Samurai | 342 | 45.6% [38.2, 53.2] (n = 342) | 7.6% [4.5, 12.6] (n = 342) |
| samurai-unwavering-blade | Samurai | 163 | 71.2% [60.9, 79.7] (n = 163) | 22.1% [14.4, 32.4] (n = 163) |
| spell-shield | universal | 1719 | 41.4% [38.3, 44.5] (n = 1719) | 4.6% [3.5, 6.1] (n = 1709) |
| time-snare | universal | 1356 | 61.7% [58.0, 65.1] (n = 1356) | 17.4% [14.7, 20.4] (n = 1354) |
| undead-deathless | Undead | 208 | 57.7% [48.0, 66.8] (n = 208) | 10.6% [6.0, 17.9] (n = 208) |
| undead-grave-chill | Undead | 216 | 60.2% [51.0, 68.7] (n = 216) | 12.5% [7.6, 19.9] (n = 216) |
| undead-raise-the-fallen | Undead | 355 | 50.7% [43.7, 57.7] (n = 355) | 12.1% [8.2, 17.5] (n = 355) |
| weakening-curse | universal | 1343 | 63.9% [60.3, 67.3] (n = 1343) | 18.0% [15.4, 20.9] (n = 1343) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33666 |
| Duels per set | 3: 1697 (21.2%); 4: 2940 (36.8%); 5: 3363 (42.0%) |
| Seat 1 wins the set | 49.9% [49.6, 50.1] (n = 8000) |
| Seat 1 wins a duel | 50.0% [49.9, 50.0] (n = 33666) |
| Initial marker holder wins the set | 50.4% [50.2, 50.7] (n = 8000) |
| Marker holder wins a duel | 50.6% [50.5, 50.7] (n = 33666) |
| Tie-breaks | FINAL_SPEED: 1500 (4.5%); NONE: 31726 (94.2%); PRIORITY_MARKER: 440 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 33412 | 12032 | 10363 | 48.3% [47.0, 49.7] (n = 10363) |
| Demon | 36644 | 10244 | 8525 | 49.2% [47.8, 50.7] (n = 8525) |
| Knight | 24004 | 7634 | 6331 | 57.3% [55.6, 59.0] (n = 6331) |
| Mage | 23692 | 7502 | 6192 | 46.0% [44.4, 47.7] (n = 6192) |
| Ninja | 25540 | 8694 | 7401 | 49.0% [47.5, 50.5] (n = 7401) |
| Pirate | 24964 | 8532 | 7203 | 49.4% [47.8, 51.0] (n = 7203) |
| Samurai | 36896 | 13186 | 10867 | 43.4% [42.2, 44.6] (n = 10867) |
| Undead | 34848 | 12176 | 10450 | 58.2% [57.0, 59.4] (n = 10450) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 378 | 13.2% [9.2, 18.7] (n = 378) |
| 2+1+1+1 | 2222 | 20.3% [18.0, 22.7] (n = 2222) |
| 2+2+1 | 2446 | 34.5% [32.0, 37.0] (n = 2446) |
| 3+1+1 | 1502 | 41.4% [38.1, 44.8] (n = 1502) |
| 3+2 | 4786 | 56.5% [54.7, 58.2] (n = 4786) |
| 4+1 | 2716 | 58.6% [56.2, 61.0] (n = 2716) |
| 5 | 1950 | 89.3% [87.2, 91.1] (n = 1950) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8768 |
| partnership qualifies | 2910 |
| two factions with two fighters, not partners | 4322 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.3% [69.2, 73.3] (n = 3208) |
| pair-duo | 58.9% [56.9, 60.9] (n = 3276) |
| quad | 42.2% [40.0, 44.4] (n = 3220) |
| random | 34.6% [32.5, 36.8] (n = 3188) |
| ready | 42.5% [40.4, 44.7] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 67332 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 19524 | 29.0% | 19360 | 0 | 164 | 46.0% [45.2, 46.8] (n = 19524) |
| tier II | 27175 | 40.4% | 27175 | 0 | 0 | 53.1% [52.5, 53.7] (n = 27175) |
| tier III | 7867 | 11.7% | 7867 | 0 | 0 | 69.9% [68.7, 71.1] (n = 7867) |
| partnership | 11847 | 17.6% | 11821 | 0 | 26 | 57.7% [56.6, 58.8] (n = 11847) |
| pair same-faction | 14804 | 22.0% | 14804 | 0 | 0 | 46.1% [45.1, 47.0] (n = 14804) |
| pair cross-faction | 8496 | 12.6% | 8486 | 0 | 10 | 51.0% [49.6, 52.3] (n = 8496) |
| chain 1-faction | 11578 | 17.2% | 11578 | 0 | 0 | 81.3% [80.3, 82.2] (n = 11578) |
| chain 2-faction | 437 | 0.6% | 437 | 0 | 0 | 54.2% [47.9, 60.4] (n = 437) |
| chain 3-faction | 422 | 0.6% | 422 | 0 | 0 | 30.1% [24.6, 36.2] (n = 422) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 23300 / 12437 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 499 (4.0%); pair same-faction: 11578 (93.1%) |
| Most selected synergies | samurai-dojo-ii (4834), undead-horde-ii (4152), beast-wild-pack-ii (4120), beast-wild-pack-i (3296), ninja-pack-ii (3211), undead-horde-i (3182), demon-legion-ii (3174), samurai-dojo-i (3097) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 9354 (13.9%); 1: 22584 (33.5%); 2: 26616 (39.5%); 3: 8778 (13.0%) |
| Duel win rate with 0 synergies | 34.7% [33.5, 36.0] (n = 9354) |
| Duel win rate with 1 synergies | 41.2% [40.6, 41.9] (n = 22584) |
| Duel win rate with 2 synergies | 60.0% [59.4, 60.6] (n = 26616) |
| Duel win rate with 3 synergies | 58.5% [57.2, 59.8] (n = 8778) |
| Applied effects on a fighter | mean 3.43, sd 1.59 |
| Own sources with an applied effect | mean 2.41, sd 1.14 |
| Own synergies decided the duel (winner flips without them) | 27.7% [27.2, 28.1] (n = 57978) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 28; magic card: 10; own ability: 28; own magic: 10 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 475 (1.4%); no counter: 14431 (42.9%); one side's counter bonus applied: 18760 (55.7%) |
| The sole counter bonus wins the duel | 75.5% [74.7, 76.4] (n = 18760) |
| Counter cycle | normal: 33666 (100.0%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.5% [41.4, 41.6] (n = 67332) |
| Side with magic wins | 71.1% [70.3, 71.8] (n = 27945) |
| Own magic decided the duel | 23.3% [22.6, 24.0] (n = 27935) |
| Suppressed committed magic | armor-shatter: 28; beast-savage-bite: 4; demon-damnation: 3; demon-hex-of-ruin: 2; flame-blade: 30; iron-fortress: 62; knight-hold-the-line: 2; lightning-dash: 31; mage-transmutation: 2; mirror-curse: 24; ninja-assassins-mark: 6; ninja-shadow-feint: 6; pirate-broadside: 4; samurai-perfect-parry: 2; samurai-unwavering-blade: 4; spell-shield: 12; time-snare: 11; undead-deathless: 2; weakening-curse: 21 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 2612 | 71.9% [69.4, 74.2] (n = 2612) |
| beast-feral-rage | 94 | 97.9% [88.9, 99.6] (n = 94) |
| beast-pack-call | 104 | 99.0% [94.8, 99.8] (n = 104) |
| beast-savage-bite | 114 | 95.6% [87.7, 98.5] (n = 114) |
| demon-blood-pact | 98 | 85.7% [73.3, 92.9] (n = 98) |
| demon-damnation | 90 | 87.8% [75.5, 94.4] (n = 90) |
| demon-hex-of-ruin | 133 | 91.0% [82.4, 95.6] (n = 133) |
| flame-blade | 5496 | 76.2% [74.5, 77.7] (n = 5496) |
| iron-fortress | 4934 | 65.6% [63.7, 67.5] (n = 4934) |
| knight-aegis | 92 | 89.1% [77.0, 95.3] (n = 92) |
| knight-hold-the-line | 88 | 90.9% [78.7, 96.4] (n = 88) |
| knight-rally-banner | 93 | 100.0% [96.0, 100.0] (n = 93) |
| lightning-dash | 2453 | 72.0% [69.5, 74.4] (n = 2453) |
| mage-arcane-surge | 130 | 86.9% [77.0, 92.9] (n = 130) |
| mage-counterspell | 127 | 90.6% [81.4, 95.4] (n = 127) |
| mage-transmutation | 103 | 69.9% [56.2, 80.8] (n = 103) |
| mirror-curse | 2466 | 61.4% [58.7, 64.0] (n = 2466) |
| ninja-assassins-mark | 106 | 94.3% [84.6, 98.1] (n = 106) |
| ninja-shadow-feint | 104 | 88.5% [77.3, 94.5] (n = 104) |
| ninja-smoke-screen | 92 | 93.5% [82.5, 97.8] (n = 92) |
| pirate-broadside | 140 | 92.9% [84.6, 96.9] (n = 140) |
| pirate-plunder | 134 | 90.3% [81.4, 95.2] (n = 134) |
| pirate-victory-rum | 124 | 88.7% [78.6, 94.4] (n = 124) |
| samurai-focused-strike | 124 | 88.7% [79.3, 94.2] (n = 124) |
| samurai-perfect-parry | 136 | 91.9% [83.4, 96.3] (n = 136) |
| samurai-unwavering-blade | 102 | 98.0% [89.7, 99.7] (n = 102) |
| spell-shield | 2446 | 50.6% [47.9, 53.3] (n = 2446) |
| time-snare | 2380 | 71.5% [68.9, 73.9] (n = 2380) |
| undead-deathless | 96 | 90.6% [80.4, 95.8] (n = 96) |
| undead-grave-chill | 121 | 94.2% [85.9, 97.8] (n = 121) |
| undead-raise-the-fallen | 118 | 92.4% [83.3, 96.7] (n = 118) |
| weakening-curse | 2495 | 76.8% [74.3, 79.0] (n = 2495) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 6411 (19.0%); chaotic-battlefield: 6912 (20.5%); heavy-fog: 6815 (20.2%); knights-kingdom: 6768 (20.1%); wind-festival: 6760 (20.1%) |
| Chosen by the previous loser | blood-moon: 4879; chaotic-battlefield: 5300; heavy-fog: 5123; knights-kingdom: 5232; wind-festival: 5132 |
| The chooser wins the duel | 42.8% [42.0, 43.5] (n = 25666) |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.58, sd 5.37; max 68 |
| Loser's power | mean 30.78, sd 4.75 |
| Margin | mean 5.80, sd 4.66; max 36 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 33 / 37 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 48.3% [48.0, 48.7] (n = 44622) |
| strength MODERATE | 48.8% [47.9, 49.6] (n = 18568) |
| strength STRONG | 71.9% [69.6, 74.0] (n = 3080) |
| strength EXCEPTIONAL | 77.9% [74.2, 81.2] (n = 1062) |
| stat total 15 | 75.2% [70.2, 79.6] (n = 629) |
| stat total 16 | 81.8% [75.9, 86.4] (n = 433) |
| stat total 17 | 66.8% [60.7, 72.4] (n = 470) |
| stat total 18 | 72.8% [70.3, 75.0] (n = 2610) |
| stat total 19 | 49.9% [48.8, 51.0] (n = 12726) |
| stat total 20 | 46.2% [44.6, 47.9] (n = 5842) |
| stat total 21 | 47.0% [46.5, 47.6] (n = 33446) |
| stat total 22 | 52.3% [51.1, 53.4] (n = 11176) |
| submitted stance ATTACK | 47.7% [47.2, 48.2] (n = 38244) |
| submitted stance DEFENSE | 60.7% [59.8, 61.6] (n = 18062) |
| submitted stance SPEED | 40.4% [39.2, 41.6] (n = 11026) |
| Own ability decisive (all fighters) | 9.3% [9.1, 9.6] (n = 67304) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 102 | 56 | 92.9% [77.3, 98.0] (n = 56) | 81.4% [68.4, 89.8] (n = 102) | 100.0% [93.6, 100.0] (n = 56) | 30.4% [16.8, 48.5] (n = 56) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 80 | 55 | 90.9% [75.8, 97.0] (n = 55) | 82.5% [68.0, 91.3] (n = 80) | 100.0% [93.5, 100.0] (n = 55) | 50.9% [34.2, 67.4] (n = 55) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 88 | 65 | 90.8% [76.7, 96.7] (n = 65) | 77.3% [61.8, 87.7] (n = 88) | 100.0% [94.4, 100.0] (n = 65) | 23.8% [12.7, 40.2] (n = 63) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 110 | 67 | 89.6% [75.6, 96.0] (n = 67) | 77.3% [65.0, 86.2] (n = 110) | 100.0% [94.6, 100.0] (n = 67) | 43.3% [28.3, 59.6] (n = 67) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 218 | 139 | 84.9% [75.0, 91.3] (n = 139) | 61.0% [52.2, 69.2] (n = 218) | 96.4% [89.8, 98.8] (n = 139) | 33.8% [24.1, 45.2] (n = 139) | high |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 102 | 66 | 84.8% [69.1, 93.4] (n = 66) | 82.4% [69.8, 90.4] (n = 102) | 100.0% [94.5, 100.0] (n = 66) | 42.4% [27.2, 59.2] (n = 66) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 166 | 123 | 84.6% [74.8, 91.0] (n = 123) | 65.7% [54.8, 75.1] (n = 166) | 100.0% [97.0, 100.0] (n = 123) | 22.0% [13.8, 33.1] (n = 123) | high |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 340 | 230 | 83.5% [75.6, 89.2] (n = 230) | 57.6% [49.8, 65.1] (n = 340) | 100.0% [98.4, 100.0] (n = 230) | 23.9% [17.1, 32.3] (n = 230) | high |
| undead_lich | Undead | EXCEPTIONAL | 15 | 94 | 67 | 82.1% [66.1, 91.5] (n = 67) | 77.7% [64.8, 86.8] (n = 94) | 100.0% [94.6, 100.0] (n = 67) | 43.3% [28.1, 59.8] (n = 67) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 100 | 66 | 81.8% [65.6, 91.4] (n = 66) | 73.0% [59.6, 83.2] (n = 100) | 100.0% [94.5, 100.0] (n = 66) | 43.8% [28.2, 60.7] (n = 64) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 98 | 74 | 81.1% [63.9, 91.2] (n = 74) | 75.5% [60.9, 85.9] (n = 98) | 100.0% [95.1, 100.0] (n = 74) | 33.8% [20.7, 50.0] (n = 74) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 106 | 62 | 80.6% [63.7, 90.8] (n = 62) | 67.9% [54.1, 79.2] (n = 106) | 100.0% [94.2, 100.0] (n = 62) | 17.7% [8.3, 33.9] (n = 62) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 200 | 124 | 80.6% [68.6, 88.8] (n = 124) | 68.5% [57.8, 77.6] (n = 200) | 100.0% [97.0, 100.0] (n = 124) | 11.3% [5.7, 21.0] (n = 124) | high |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 138 | 92 | 80.4% [67.4, 89.1] (n = 92) | 69.6% [57.6, 79.4] (n = 138) | 95.7% [85.4, 98.8] (n = 92) | 41.3% [28.6, 55.3] (n = 92) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 126 | 61 | 80.3% [63.2, 90.7] (n = 61) | 82.5% [71.4, 90.0] (n = 126) | 100.0% [94.1, 100.0] (n = 61) | 36.1% [21.5, 53.7] (n = 61) |  |
| mage_storm_caller | Mage | STRONG | 18 | 212 | 145 | 80.0% [69.6, 87.5] (n = 145) | 57.5% [48.5, 66.1] (n = 212) | 98.6% [92.6, 99.8] (n = 145) | 26.2% [18.2, 36.2] (n = 145) | high |
| undead_banshee | Undead | STRONG | 18 | 434 | 289 | 78.2% [71.0, 84.0] (n = 289) | 65.9% [59.5, 71.8] (n = 434) | 100.0% [98.7, 100.0] (n = 289) | 40.1% [32.8, 48.0] (n = 289) | high |
| demon_soul_taker | Demon | STRONG | 18 | 232 | 146 | 78.1% [67.9, 85.7] (n = 146) | 59.9% [51.0, 68.2] (n = 232) | 97.9% [92.4, 99.5] (n = 146) | 17.1% [10.4, 27.0] (n = 146) | high |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 86 | 57 | 75.4% [57.3, 87.5] (n = 57) | 68.6% [54.3, 80.1] (n = 86) | 100.0% [93.7, 100.0] (n = 57) | 45.6% [29.0, 63.3] (n = 57) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 90 | 68 | 75.0% [58.8, 86.3] (n = 68) | 66.7% [52.1, 78.6] (n = 90) | 100.0% [94.7, 100.0] (n = 68) | 39.7% [25.3, 56.1] (n = 68) |  |
| undead_grave_warden | Undead | STRONG | 18 | 176 | 122 | 74.6% [62.3, 83.9] (n = 122) | 72.7% [62.5, 81.0] (n = 176) | 96.7% [89.1, 99.1] (n = 122) | 23.0% [14.2, 34.9] (n = 122) | high |
| demon_dread_marquis | Demon | STRONG | 18 | 198 | 144 | 73.6% [62.6, 82.3] (n = 144) | 58.1% [48.3, 67.3] (n = 198) | 97.2% [90.7, 99.2] (n = 144) | 22.9% [14.8, 33.7] (n = 144) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 984 | 936 | 73.2% [69.1, 76.9] (n = 936) | 58.3% [54.2, 62.4] (n = 984) | 98.1% [96.4, 99.0] (n = 936) | 17.3% [14.3, 20.8] (n = 936) | high |
| pirate_powder_monkey | Pirate | STRONG | 17 | 134 | 89 | 73.0% [58.5, 83.9] (n = 89) | 63.4% [52.3, 73.3] (n = 134) | 100.0% [95.9, 100.0] (n = 89) | 11.2% [5.1, 22.9] (n = 89) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 372 | 262 | 71.8% [63.9, 78.5] (n = 262) | 51.3% [44.4, 58.3] (n = 372) | 42.0% [33.9, 50.5] (n = 262) | 8.8% [5.1, 14.8] (n = 262) | high |
| demon_hellfire_warlock | Demon | STRONG | 17 | 212 | 155 | 71.6% [61.2, 80.2] (n = 155) | 54.7% [45.8, 63.4] (n = 212) | 100.0% [97.6, 100.0] (n = 155) | 16.1% [9.8, 25.4] (n = 155) | high |
| knight_ash_paladin | Knight | MODERATE | 19 | 368 | 232 | 71.1% [62.9, 78.2] (n = 232) | 70.7% [63.4, 77.0] (n = 368) | 43.5% [34.7, 52.8] (n = 232) | 9.1% [5.1, 15.5] (n = 232) | high |
| mage_chronomancer | Mage | STRONG | 17 | 120 | 77 | 70.1% [55.6, 81.5] (n = 77) | 50.8% [38.4, 63.1] (n = 120) | 100.0% [95.2, 100.0] (n = 77) | 29.9% [18.7, 44.0] (n = 77) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 194 | 135 | 69.6% [58.3, 79.0] (n = 135) | 56.2% [46.5, 65.4] (n = 194) | 97.0% [89.9, 99.2] (n = 135) | 24.4% [16.3, 35.0] (n = 135) | high |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 108 | 78 | 69.2% [53.6, 81.4] (n = 78) | 60.2% [46.5, 72.5] (n = 108) | 100.0% [95.3, 100.0] (n = 78) | 15.4% [7.2, 29.7] (n = 78) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 202 | 147 | 68.0% [56.1, 78.0] (n = 147) | 63.9% [54.0, 72.7] (n = 202) | 83.7% [73.7, 90.4] (n = 147) | 23.1% [15.0, 33.8] (n = 147) | high |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 652 | 483 | 67.3% [60.9, 73.1] (n = 483) | 65.3% [59.9, 70.4] (n = 652) | 100.0% [99.2, 100.0] (n = 483) | 16.1% [12.1, 21.2] (n = 483) | high |
| undead_gravebound_champion | Undead | STRONG | 18 | 192 | 130 | 66.9% [53.4, 78.1] (n = 130) | 62.5% [52.5, 71.5] (n = 192) | 82.3% [71.5, 89.6] (n = 130) | 25.4% [16.2, 37.4] (n = 130) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 3136 | 3012 | 66.6% [64.3, 68.8] (n = 3012) | 46.5% [44.3, 48.7] (n = 3136) | 0.0% [0.0, 0.1] (n = 3012) | 0.0% [0.0, 0.1] (n = 3012) | high |
| mage_alchemist | Mage | STRONG | 18 | 172 | 113 | 66.4% [54.0, 76.8] (n = 113) | 64.0% [53.7, 73.1] (n = 172) | 96.5% [88.1, 99.0] (n = 113) | 17.7% [10.2, 28.9] (n = 113) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 1142 | 1115 | 65.7% [61.6, 69.7] (n = 1115) | 55.9% [51.9, 59.7] (n = 1142) | 94.1% [91.6, 95.9] (n = 1115) | 17.5% [14.7, 20.7] (n = 1115) | high |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 80 | 55 | 65.5% [47.2, 80.1] (n = 55) | 65.0% [49.5, 77.9] (n = 80) | 100.0% [93.5, 100.0] (n = 55) | 50.9% [33.9, 67.7] (n = 55) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 388 | 279 | 65.2% [57.3, 72.4] (n = 279) | 58.8% [51.8, 65.4] (n = 388) | 95.0% [90.2, 97.5] (n = 279) | 21.9% [15.9, 29.3] (n = 279) | high |
| undead_revenant | Undead | MODERATE | 19 | 356 | 235 | 65.1% [56.2, 73.1] (n = 235) | 58.4% [50.9, 65.6] (n = 356) | 34.5% [27.0, 42.8] (n = 235) | 15.3% [10.1, 22.6] (n = 235) | high |
| samurai_stance_master | Samurai | MODERATE | 19 | 952 | 641 | 65.1% [59.8, 70.0] (n = 641) | 46.1% [41.6, 50.7] (n = 952) | 98.8% [96.8, 99.5] (n = 641) | 17.5% [13.9, 21.7] (n = 635) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 348 | 229 | 64.2% [55.3, 72.2] (n = 229) | 62.1% [54.0, 69.6] (n = 348) | 43.2% [35.0, 51.8] (n = 229) | 7.5% [4.0, 13.7] (n = 227) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 348 | 321 | 64.2% [56.8, 71.0] (n = 321) | 62.4% [54.5, 69.6] (n = 348) | 59.8% [51.5, 67.6] (n = 321) | 10.9% [7.1, 16.3] (n = 321) | high |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 408 | 278 | 64.0% [55.7, 71.6] (n = 278) | 51.2% [44.5, 57.9] (n = 408) | 73.0% [63.8, 80.6] (n = 278) | 12.6% [7.9, 19.4] (n = 278) | high |
| beast_cave_bear | Beast | WEAK | 21 | 826 | 774 | 63.8% [58.8, 68.6] (n = 774) | 55.1% [50.5, 59.5] (n = 826) | 99.2% [97.7, 99.7] (n = 774) | 14.2% [11.3, 17.8] (n = 774) | high |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 428 | 315 | 61.9% [54.2, 69.0] (n = 315) | 58.9% [52.0, 65.5] (n = 428) | 91.1% [85.3, 94.8] (n = 315) | 36.7% [29.5, 44.4] (n = 311) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 966 | 930 | 61.4% [56.9, 65.7] (n = 930) | 49.3% [44.9, 53.6] (n = 966) | 42.2% [37.7, 46.8] (n = 930) | 7.9% [5.7, 10.8] (n = 928) | high |
| samurai_kensei | Samurai | EXCEPTIONAL | 15 | 86 | 52 | 59.6% [41.1, 75.8] (n = 52) | 60.5% [45.6, 73.6] (n = 86) | 92.3% [75.9, 97.9] (n = 52) | 32.7% [18.2, 51.5] (n = 52) |  |
| knight_iron_charger | Knight | WEAK | 21 | 998 | 894 | 58.4% [53.6, 63.0] (n = 894) | 61.3% [56.9, 65.5] (n = 998) | 7.2% [4.9, 10.4] (n = 894) | 0.6% [0.2, 1.7] (n = 894) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 886 | 846 | 58.2% [53.2, 62.9] (n = 846) | 49.1% [44.6, 53.6] (n = 886) | 67.6% [62.2, 72.6] (n = 846) | 17.6% [14.3, 21.5] (n = 846) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 866 | 610 | 57.5% [52.0, 62.9] (n = 610) | 47.1% [42.6, 51.6] (n = 866) | 16.2% [12.4, 20.9] (n = 610) | 6.6% [4.3, 9.9] (n = 610) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 416 | 267 | 57.3% [49.3, 64.9] (n = 267) | 51.4% [45.0, 57.9] (n = 416) | 36.3% [29.0, 44.3] (n = 267) | 6.7% [3.7, 11.9] (n = 267) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 2140 | 2042 | 57.1% [54.1, 60.1] (n = 2042) | 44.3% [41.4, 47.2] (n = 2140) | 99.5% [98.9, 99.8] (n = 2042) | 17.3% [15.3, 19.6] (n = 2042) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 366 | 273 | 57.1% [49.1, 64.8] (n = 273) | 51.6% [44.5, 58.7] (n = 366) | 61.2% [51.7, 69.8] (n = 273) | 16.1% [11.2, 22.7] (n = 273) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 238 | 184 | 57.1% [47.8, 65.9] (n = 184) | 61.8% [53.6, 69.4] (n = 238) | 43.5% [34.7, 52.7] (n = 184) | 11.4% [6.5, 19.2] (n = 184) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 1010 | 961 | 56.7% [52.5, 60.8] (n = 961) | 50.7% [46.4, 54.9] (n = 1010) | 54.4% [49.5, 59.3] (n = 961) | 13.6% [10.8, 17.0] (n = 961) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1014 | 932 | 56.7% [52.2, 61.0] (n = 932) | 57.7% [53.3, 62.0] (n = 1014) | 13.6% [10.6, 17.4] (n = 932) | 3.0% [1.8, 5.0] (n = 932) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 368 | 247 | 56.3% [47.4, 64.8] (n = 247) | 52.7% [45.2, 60.1] (n = 368) | 82.2% [74.8, 87.7] (n = 247) | 13.8% [8.8, 20.9] (n = 247) |  |
| undead_grave_digger | Undead | WEAK | 21 | 2196 | 1992 | 56.1% [53.1, 59.0] (n = 1992) | 49.0% [46.4, 51.7] (n = 2196) | 45.1% [41.8, 48.4] (n = 1992) | 12.9% [11.0, 15.0] (n = 1992) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 398 | 254 | 55.5% [46.9, 63.8] (n = 254) | 55.8% [48.9, 62.4] (n = 398) | 18.9% [12.8, 27.1] (n = 254) | 6.3% [3.3, 11.9] (n = 254) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1034 | 944 | 53.9% [49.5, 58.3] (n = 944) | 58.8% [54.5, 63.0] (n = 1034) | 15.7% [12.6, 19.4] (n = 944) | 4.3% [2.8, 6.6] (n = 944) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 1348 | 1304 | 53.8% [49.8, 57.7] (n = 1304) | 46.7% [43.0, 50.4] (n = 1348) | 13.7% [10.9, 16.9] (n = 1304) | 1.2% [0.6, 2.2] (n = 1304) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 378 | 342 | 53.2% [45.7, 60.6] (n = 342) | 59.3% [52.1, 66.0] (n = 378) | 98.8% [95.8, 99.7] (n = 342) | 7.6% [4.5, 12.4] (n = 342) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 1484 | 1447 | 53.2% [49.5, 56.9] (n = 1447) | 47.4% [43.9, 51.0] (n = 1484) | 5.7% [4.2, 7.6] (n = 1447) | 1.0% [0.5, 2.0] (n = 1447) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 402 | 300 | 52.7% [45.2, 60.0] (n = 300) | 54.0% [47.1, 60.7] (n = 402) | 97.3% [93.3, 99.0] (n = 300) | 18.0% [12.9, 24.6] (n = 300) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 384 | 290 | 52.4% [44.4, 60.3] (n = 290) | 47.9% [40.4, 55.6] (n = 384) | 94.8% [90.1, 97.4] (n = 290) | 12.1% [7.8, 18.1] (n = 290) |  |
| undead_wraith | Undead | MODERATE | 19 | 854 | 611 | 52.2% [47.0, 57.4] (n = 611) | 50.2% [45.7, 54.7] (n = 854) | 54.0% [48.6, 59.3] (n = 611) | 12.4% [9.3, 16.5] (n = 611) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 350 | 220 | 51.8% [42.8, 60.7] (n = 220) | 58.0% [51.2, 64.6] (n = 350) | 34.5% [26.2, 44.0] (n = 220) | 5.5% [2.3, 12.6] (n = 220) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 108 | 83 | 51.8% [37.1, 66.2] (n = 83) | 41.7% [29.5, 55.0] (n = 108) | 100.0% [95.6, 100.0] (n = 83) | 10.8% [4.6, 23.3] (n = 83) |  |
| demon_night_terror | Demon | MODERATE | 19 | 878 | 624 | 51.3% [46.0, 56.6] (n = 624) | 45.8% [41.2, 50.5] (n = 878) | 36.1% [30.8, 41.6] (n = 624) | 10.9% [7.9, 14.8] (n = 624) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 792 | 607 | 51.1% [45.7, 56.4] (n = 607) | 44.7% [39.9, 49.6] (n = 792) | 71.0% [66.1, 75.5] (n = 607) | 11.9% [8.8, 15.8] (n = 607) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 1452 | 1402 | 50.1% [46.4, 53.8] (n = 1402) | 47.7% [44.2, 51.2] (n = 1452) | 16.5% [13.7, 19.8] (n = 1402) | 1.6% [0.9, 2.7] (n = 1402) |  |
| beast_den_mother | Beast | MODERATE | 20 | 602 | 481 | 49.7% [43.5, 55.9] (n = 481) | 51.2% [45.4, 56.9] (n = 602) | 63.8% [56.6, 70.5] (n = 481) | 9.8% [6.7, 14.1] (n = 479) |  |
| beast_wild_boar | Beast | WEAK | 21 | 932 | 878 | 49.1% [44.3, 53.9] (n = 878) | 51.3% [46.6, 55.9] (n = 932) | 19.2% [15.2, 24.0] (n = 878) | 9.3% [6.8, 12.7] (n = 878) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 850 | 562 | 48.9% [43.2, 54.7] (n = 562) | 41.4% [37.1, 45.9] (n = 850) | 17.8% [13.8, 22.7] (n = 562) | 2.1% [1.0, 4.6] (n = 562) |  |
| mage_star_sage | Mage | MODERATE | 20 | 614 | 485 | 48.7% [42.3, 55.0] (n = 485) | 51.3% [45.4, 57.1] (n = 614) | 59.0% [53.0, 64.7] (n = 485) | 16.1% [12.1, 21.1] (n = 485) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1022 | 946 | 48.4% [44.0, 52.9] (n = 946) | 55.2% [50.9, 59.4] (n = 1022) | 40.6% [36.1, 45.3] (n = 946) | 13.1% [10.4, 16.4] (n = 946) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 388 | 282 | 48.2% [40.3, 56.2] (n = 282) | 46.6% [40.1, 53.4] (n = 388) | 41.5% [34.1, 49.2] (n = 282) | 11.3% [7.3, 17.3] (n = 282) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 988 | 886 | 47.6% [42.9, 52.4] (n = 886) | 49.6% [45.3, 53.9] (n = 988) | 58.7% [53.9, 63.3] (n = 886) | 12.0% [9.4, 15.1] (n = 886) |  |
| undead_ghoul | Undead | MODERATE | 19 | 948 | 765 | 47.6% [42.8, 52.4] (n = 765) | 55.1% [50.8, 59.2] (n = 948) | 99.7% [98.5, 100.0] (n = 765) | 17.3% [13.9, 21.3] (n = 765) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 1064 | 972 | 47.5% [43.2, 51.9] (n = 972) | 52.8% [48.6, 57.0] (n = 1064) | 99.4% [98.2, 99.8] (n = 972) | 11.1% [8.8, 13.9] (n = 972) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 634 | 468 | 47.4% [40.9, 54.1] (n = 468) | 54.3% [48.5, 59.9] (n = 634) | 61.1% [54.0, 67.7] (n = 468) | 7.3% [4.6, 11.4] (n = 468) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 218 | 177 | 46.9% [36.9, 57.1] (n = 177) | 46.8% [37.8, 55.9] (n = 218) | 36.7% [27.6, 46.9] (n = 177) | 4.0% [1.5, 9.8] (n = 177) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 982 | 769 | 46.8% [41.8, 51.9] (n = 769) | 51.2% [46.7, 55.7] (n = 982) | 57.3% [52.3, 62.2] (n = 769) | 8.3% [6.0, 11.5] (n = 769) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 598 | 413 | 46.5% [39.5, 53.6] (n = 413) | 45.0% [39.3, 50.8] (n = 598) | 94.2% [90.1, 96.6] (n = 413) | 16.9% [12.4, 22.8] (n = 413) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 394 | 262 | 46.2% [38.1, 54.5] (n = 262) | 54.8% [47.5, 61.9] (n = 394) | 92.4% [86.7, 95.7] (n = 262) | 12.6% [7.9, 19.5] (n = 262) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 1014 | 986 | 46.1% [41.5, 50.8] (n = 986) | 53.4% [49.0, 57.6] (n = 1014) | 33.5% [28.8, 38.5] (n = 986) | 9.6% [7.3, 12.7] (n = 986) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 582 | 439 | 46.0% [39.7, 52.5] (n = 439) | 51.0% [45.0, 57.1] (n = 582) | 57.9% [50.8, 64.6] (n = 439) | 13.0% [9.0, 18.3] (n = 439) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 406 | 300 | 46.0% [38.4, 53.8] (n = 300) | 44.8% [38.2, 51.6] (n = 406) | 73.3% [65.7, 79.8] (n = 300) | 12.7% [8.1, 19.3] (n = 300) |  |
| beast_silverback | Beast | MODERATE | 20 | 644 | 518 | 45.4% [39.7, 51.2] (n = 518) | 48.3% [42.9, 53.7] (n = 644) | 35.3% [29.8, 41.3] (n = 518) | 8.5% [5.8, 12.3] (n = 518) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 1092 | 1017 | 45.2% [40.9, 49.7] (n = 1017) | 50.8% [46.9, 54.8] (n = 1092) | 15.1% [12.3, 18.4] (n = 1017) | 3.9% [2.6, 5.9] (n = 1017) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 608 | 480 | 43.3% [37.5, 49.4] (n = 480) | 51.6% [46.2, 57.1] (n = 608) | 5.8% [3.6, 9.4] (n = 480) | 2.3% [1.0, 4.9] (n = 480) |  |
| undead_bone_archer | Undead | WEAK | 21 | 916 | 818 | 42.7% [37.9, 47.5] (n = 818) | 49.9% [45.4, 54.4] (n = 916) | 59.2% [54.0, 64.2] (n = 818) | 13.8% [10.9, 17.4] (n = 818) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 660 | 540 | 42.4% [37.0, 48.1] (n = 540) | 48.2% [42.9, 53.5] (n = 660) | 48.0% [41.6, 54.4] (n = 540) | 8.1% [5.5, 11.9] (n = 540) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 1086 | 969 | 42.3% [38.1, 46.6] (n = 969) | 52.6% [48.5, 56.7] (n = 1086) | 24.6% [20.6, 29.0] (n = 969) | 3.0% [1.9, 4.8] (n = 969) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 1022 | 926 | 42.1% [38.1, 46.2] (n = 926) | 47.2% [42.8, 51.6] (n = 1022) | 37.1% [33.3, 41.1] (n = 926) | 7.7% [5.6, 10.4] (n = 926) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 622 | 427 | 41.7% [35.4, 48.2] (n = 427) | 44.1% [38.9, 49.4] (n = 622) | 0.0% [0.0, 0.9] (n = 427) | 0.0% [0.0, 0.9] (n = 427) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 1308 | 1259 | 41.6% [37.8, 45.6] (n = 1259) | 45.7% [42.0, 49.5] (n = 1308) | 17.3% [14.3, 20.8] (n = 1259) | 1.0% [0.5, 2.1] (n = 1259) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 2886 | 2752 | 41.4% [38.9, 43.9] (n = 2752) | 40.5% [38.2, 42.9] (n = 2886) | 11.3% [9.3, 13.6] (n = 2752) | 1.5% [0.9, 2.3] (n = 2752) | low |
| undead_restless_shade | Undead | WEAK | 21 | 940 | 846 | 40.8% [36.2, 45.6] (n = 846) | 51.7% [47.1, 56.3] (n = 940) | 83.9% [79.7, 87.4] (n = 846) | 10.2% [7.6, 13.4] (n = 846) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 902 | 839 | 39.9% [35.4, 44.6] (n = 839) | 45.2% [40.8, 49.8] (n = 902) | 40.8% [36.4, 45.3] (n = 839) | 6.7% [4.6, 9.5] (n = 839) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 322 | 198 | 39.9% [31.0, 49.6] (n = 198) | 47.5% [40.0, 55.2] (n = 322) | 39.9% [30.6, 49.9] (n = 198) | 11.1% [6.3, 18.9] (n = 198) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 1510 | 1108 | 39.3% [35.3, 43.4] (n = 1108) | 45.8% [42.5, 49.2] (n = 1510) | 31.7% [27.9, 35.7] (n = 1108) | 9.8% [7.7, 12.5] (n = 1108) | low |
| beast_dire_jackal | Beast | WEAK | 21 | 2200 | 1966 | 39.1% [36.1, 42.2] (n = 1966) | 44.0% [41.3, 46.8] (n = 2200) | 42.7% [39.6, 45.9] (n = 1966) | 7.2% [5.8, 8.9] (n = 1966) | low |
| ninja_hollow_mask | Ninja | STRONG | 17 | 134 | 87 | 39.1% [26.2, 53.7] (n = 87) | 53.7% [42.0, 65.1] (n = 134) | 100.0% [95.8, 100.0] (n = 87) | 14.9% [7.4, 28.0] (n = 87) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 904 | 756 | 38.9% [34.3, 43.7] (n = 756) | 45.0% [40.3, 49.8] (n = 904) | 40.6% [35.6, 45.8] (n = 756) | 6.3% [4.2, 9.5] (n = 756) | low |
| demon_blood_reaver | Demon | MODERATE | 19 | 794 | 625 | 38.7% [33.5, 44.2] (n = 625) | 45.5% [40.9, 50.1] (n = 794) | 99.8% [99.1, 100.0] (n = 625) | 18.4% [14.5, 23.1] (n = 625) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 418 | 307 | 38.1% [30.6, 46.2] (n = 307) | 42.8% [36.1, 49.8] (n = 418) | 19.2% [13.8, 26.1] (n = 307) | 0.7% [0.1, 3.6] (n = 307) |  |
| mage_battle_mage | Mage | WEAK | 21 | 1042 | 937 | 37.9% [33.7, 42.3] (n = 937) | 46.1% [41.8, 50.4] (n = 1042) | 16.5% [13.4, 20.3] (n = 937) | 1.9% [1.0, 3.6] (n = 937) | low |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 1038 | 929 | 35.3% [31.2, 39.6] (n = 929) | 50.5% [46.0, 54.9] (n = 1038) | 13.6% [10.7, 17.0] (n = 929) | 1.4% [0.7, 2.8] (n = 929) | low |
| demon_malice_seer | Demon | MODERATE | 19 | 836 | 562 | 35.2% [30.1, 40.8] (n = 562) | 41.9% [37.3, 46.6] (n = 836) | 97.9% [94.9, 99.1] (n = 562) | 13.3% [10.0, 17.7] (n = 562) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 400 | 328 | 35.1% [28.2, 42.6] (n = 328) | 43.3% [36.7, 50.1] (n = 400) | 24.4% [18.1, 32.0] (n = 328) | 1.2% [0.3, 4.3] (n = 328) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 442 | 289 | 34.9% [27.7, 43.0] (n = 289) | 50.9% [44.3, 57.4] (n = 442) | 99.3% [96.2, 99.9] (n = 289) | 13.5% [8.8, 20.1] (n = 289) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 448 | 308 | 34.7% [27.8, 42.5] (n = 308) | 44.0% [37.5, 50.6] (n = 448) | 31.8% [25.1, 39.4] (n = 308) | 4.5% [2.3, 8.9] (n = 308) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 412 | 268 | 34.3% [27.0, 42.4] (n = 268) | 40.3% [34.0, 46.9] (n = 412) | 100.0% [98.6, 100.0] (n = 268) | 12.5% [7.9, 19.2] (n = 264) | low |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 2238 | 2051 | 34.3% [31.5, 37.2] (n = 2051) | 42.3% [39.6, 45.0] (n = 2238) | 91.5% [89.6, 93.1] (n = 2051) | 12.5% [10.7, 14.5] (n = 2051) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 1044 | 929 | 33.3% [29.1, 37.7] (n = 929) | 48.6% [44.5, 52.6] (n = 1044) | 15.1% [12.1, 18.5] (n = 929) | 3.7% [2.3, 5.8] (n = 929) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 422 | 266 | 29.7% [22.7, 37.8] (n = 266) | 44.5% [38.0, 51.3] (n = 422) | 13.9% [9.1, 20.7] (n = 266) | 3.8% [1.6, 8.4] (n = 266) | low |
| mage_ley_walker | Mage | WEAK | 21 | 1000 | 914 | 28.0% [24.0, 32.4] (n = 914) | 43.9% [39.8, 48.1] (n = 1000) | 43.0% [38.1, 48.0] (n = 914) | 5.3% [3.6, 7.6] (n = 914) | low |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 2092 | 1746 | 27.4% [24.6, 30.3] (n = 1746) | 43.0% [40.2, 45.8] (n = 2092) | 36.8% [33.7, 40.0] (n = 1746) | 4.4% [3.2, 5.8] (n = 1746) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 352 | 229 | 21.4% [14.8, 29.9] (n = 229) | 45.2% [37.6, 52.9] (n = 352) | 32.8% [24.8, 41.9] (n = 229) | 0.9% [0.2, 3.1] (n = 225) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 2612 | 71.9% [69.4, 74.2] (n = 2612) | 27.6% [25.3, 30.1] (n = 2612) |
| beast-feral-rage | Beast | 94 | 97.9% [88.9, 99.6] (n = 94) | 10.6% [5.0, 21.1] (n = 94) |
| beast-pack-call | Beast | 104 | 99.0% [94.8, 99.8] (n = 104) | 6.7% [2.6, 16.3] (n = 104) |
| beast-savage-bite | Beast | 114 | 95.6% [87.7, 98.5] (n = 114) | 6.1% [2.4, 15.1] (n = 114) |
| demon-blood-pact | Demon | 98 | 85.7% [73.3, 92.9] (n = 98) | 2.0% [0.4, 10.7] (n = 98) |
| demon-damnation | Demon | 90 | 87.8% [75.5, 94.4] (n = 90) | 6.7% [2.5, 16.5] (n = 90) |
| demon-hex-of-ruin | Demon | 133 | 91.0% [82.4, 95.6] (n = 133) | 27.1% [18.1, 38.4] (n = 133) |
| flame-blade | universal | 5496 | 76.2% [74.5, 77.7] (n = 5496) | 29.0% [27.4, 30.7] (n = 5496) |
| iron-fortress | universal | 4934 | 65.6% [63.7, 67.5] (n = 4934) | 25.8% [24.2, 27.5] (n = 4934) |
| knight-aegis | Knight | 92 | 89.1% [77.0, 95.3] (n = 92) | 2.2% [0.4, 11.3] (n = 92) |
| knight-hold-the-line | Knight | 88 | 90.9% [78.7, 96.4] (n = 88) | 8.1% [3.3, 18.8] (n = 86) |
| knight-rally-banner | Knight | 93 | 100.0% [96.0, 100.0] (n = 93) | 9.7% [4.3, 20.5] (n = 93) |
| lightning-dash | universal | 2453 | 72.0% [69.5, 74.4] (n = 2453) | 24.9% [22.7, 27.4] (n = 2453) |
| mage-arcane-surge | Mage | 130 | 86.9% [77.0, 92.9] (n = 130) | 16.2% [9.2, 26.8] (n = 130) |
| mage-counterspell | Mage | 127 | 90.6% [81.4, 95.4] (n = 127) | 15.7% [8.9, 26.3] (n = 127) |
| mage-transmutation | Mage | 103 | 69.9% [56.2, 80.8] (n = 103) | 13.6% [7.1, 24.3] (n = 103) |
| mirror-curse | universal | 2466 | 61.4% [58.7, 64.0] (n = 2466) | 22.5% [20.3, 24.8] (n = 2466) |
| ninja-assassins-mark | Ninja | 106 | 94.3% [84.6, 98.1] (n = 106) | 13.2% [6.5, 24.9] (n = 106) |
| ninja-shadow-feint | Ninja | 104 | 88.5% [77.3, 94.5] (n = 104) | 25.0% [15.6, 37.6] (n = 104) |
| ninja-smoke-screen | Ninja | 92 | 93.5% [82.5, 97.8] (n = 92) | 13.0% [6.1, 25.7] (n = 92) |
| pirate-broadside | Pirate | 140 | 92.9% [84.6, 96.9] (n = 140) | 10.0% [4.9, 19.2] (n = 140) |
| pirate-plunder | Pirate | 134 | 90.3% [81.4, 95.2] (n = 134) | 11.9% [5.7, 23.2] (n = 134) |
| pirate-victory-rum | Pirate | 124 | 88.7% [78.6, 94.4] (n = 124) | 21.8% [13.2, 33.8] (n = 124) |
| samurai-focused-strike | Samurai | 124 | 88.7% [79.3, 94.2] (n = 124) | 6.5% [2.6, 15.3] (n = 124) |
| samurai-perfect-parry | Samurai | 136 | 91.9% [83.4, 96.3] (n = 136) | 6.6% [2.8, 14.8] (n = 136) |
| samurai-unwavering-blade | Samurai | 102 | 98.0% [89.7, 99.7] (n = 102) | 13.7% [6.9, 25.5] (n = 102) |
| spell-shield | universal | 2446 | 50.6% [47.9, 53.3] (n = 2446) | 5.0% [3.9, 6.4] (n = 2438) |
| time-snare | universal | 2380 | 71.5% [68.9, 73.9] (n = 2380) | 26.1% [23.7, 28.7] (n = 2380) |
| undead-deathless | Undead | 96 | 90.6% [80.4, 95.8] (n = 96) | 2.1% [0.6, 7.2] (n = 96) |
| undead-grave-chill | Undead | 121 | 94.2% [85.9, 97.8] (n = 121) | 4.1% [1.4, 11.9] (n = 121) |
| undead-raise-the-fallen | Undead | 118 | 92.4% [83.3, 96.7] (n = 118) | 16.1% [8.9, 27.3] (n = 118) |
| weakening-curse | universal | 2495 | 76.8% [74.3, 79.0] (n = 2495) | 27.9% [25.5, 30.3] (n = 2495) |

