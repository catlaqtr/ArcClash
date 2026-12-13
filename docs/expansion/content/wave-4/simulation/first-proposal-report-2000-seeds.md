# Contract-v3 simulation report: E5 Wave 4 (dev-e5-wave4, b3edb760cca6)

> **Provisional Wave 4 proposal (universal magic, events, the last two chains) on the approved Wave 1 to 3 development content, all subject to comprehensive balancing. Bot strategies play complete Quick Duels with a limited CPU; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave4` (content hash `b3edb760cca6…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 4 archetypes (ready, duo, pair-duo, quad, random; 24 universal cards) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 25.5% [24.3, 26.7] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 14.1% [13.1, 15.1] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.3% [33.1, 35.5] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16401 |
| Duels per set | 3: 1092 (27.3%); 4: 1415 (35.4%); 5: 1493 (37.3%) |
| Seat 1 wins the set | 50.0% [49.6, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.2] (n = 16401) |
| Initial marker holder wins the set | 49.9% [49.5, 50.4] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.4, 50.8] (n = 16401) |
| Tie-breaks | FINAL_SPEED: 813 (5.0%); NONE: 15430 (94.1%); PRIORITY_MARKER: 158 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2796 | 2313 | 50.8% [48.1, 53.5] (n = 2313) |
| Celestial | 15756 | 5276 | 4353 | 49.4% [47.5, 51.3] (n = 4353) |
| Demon | 8428 | 2822 | 2294 | 51.0% [48.3, 53.8] (n = 2294) |
| Dragon | 16482 | 5518 | 4565 | 52.7% [50.7, 54.7] (n = 4565) |
| Knight | 15800 | 5176 | 4239 | 51.9% [49.9, 53.9] (n = 4239) |
| Mage | 7682 | 2560 | 2102 | 44.7% [41.9, 47.5] (n = 2102) |
| Mech | 7944 | 2682 | 2139 | 52.5% [49.5, 55.3] (n = 2139) |
| Ninja | 8206 | 2646 | 2176 | 47.3% [44.4, 50.2] (n = 2176) |
| Pirate | 7680 | 2566 | 2130 | 48.4% [45.4, 51.3] (n = 2130) |
| Samurai | 8100 | 2752 | 2244 | 50.0% [47.1, 53.0] (n = 2244) |
| Spirit | 7998 | 2654 | 2164 | 48.7% [45.9, 51.4] (n = 2164) |
| Undead | 7694 | 2552 | 2083 | 48.2% [45.2, 51.1] (n = 2083) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 650 | 21.7% [17.8, 26.1] (n = 650) |
| 2+1+1+1 | 1240 | 27.3% [24.3, 30.6] (n = 1240) |
| 2+2+1 | 1378 | 50.3% [47.0, 53.6] (n = 1378) |
| 3+1+1 | 878 | 50.8% [46.4, 55.1] (n = 878) |
| 3+2 | 2718 | 61.4% [59.3, 63.5] (n = 2718) |
| 4+1 | 1036 | 60.0% [56.1, 63.8] (n = 1036) |
| 5 | 100 | 90.0% [78.6, 95.7] (n = 100) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3904 |
| partnership qualifies | 2104 |
| two factions with two fighters, not partners | 1992 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.0% [68.2, 73.7] (n = 1604) |
| pair-duo | 53.3% [50.4, 56.2] (n = 1638) |
| quad | 39.6% [36.6, 42.6] (n = 1610) |
| random | 27.0% [24.4, 29.8] (n = 1594) |
| ready | 59.3% [56.2, 62.2] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32802 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 10964 | 33.4% | 10577 | 339 | 48 | 50.2% [49.1, 51.2] (n = 10964) |
| tier II | 12445 | 37.9% | 12090 | 355 | 0 | 59.5% [58.5, 60.4] (n = 12445) |
| tier III | 393 | 1.2% | 379 | 14 | 0 | 72.8% [66.7, 78.1] (n = 393) |
| partnership | 8034 | 24.5% | 7769 | 255 | 10 | 61.9% [60.6, 63.2] (n = 8034) |
| pair same-faction | 5959 | 18.2% | 5754 | 196 | 9 | 60.3% [58.8, 61.8] (n = 5959) |
| pair cross-faction | 7673 | 23.4% | 7343 | 305 | 25 | 54.1% [52.8, 55.4] (n = 7673) |
| chain 1-faction | 1850 | 5.6% | 1792 | 58 | 0 | 69.8% [67.0, 72.4] (n = 1850) |
| chain 2-faction | 144 | 0.4% | 140 | 4 | 0 | 69.4% [59.3, 78.0] (n = 144) |
| chain 3-faction | 182 | 0.6% | 176 | 6 | 0 | 55.5% [45.3, 65.2] (n = 182) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 13632 / 2176 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 314 (14.4%); pair same-faction: 1850 (85.0%) |
| Most selected synergies | dragon-roost-ii (1724), dragon-roost-i (1709), celestial-host-ii (1650), celestial-host-i (1612), knight-guard-i (1560), knight-guard-ii (1537), beast-wild-pack-ii (915), samurai-dojo-ii (893) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6079 (18.5%); 1: 11583 (35.3%); 2: 9359 (28.5%); 3: 5781 (17.6%) |
| Duel win rate with 0 synergies | 31.8% [30.4, 33.2] (n = 6079) |
| Duel win rate with 1 synergies | 44.9% [43.9, 45.8] (n = 11583) |
| Duel win rate with 2 synergies | 60.0% [58.8, 61.2] (n = 9359) |
| Duel win rate with 3 synergies | 63.2% [61.7, 64.7] (n = 5781) |
| Applied effects on a fighter | mean 2.96, sd 1.57 |
| Own sources with an applied effect | mean 2.17, sd 1.21 |
| Own synergies decided the duel (winner flips without them) | 22.0% [21.3, 22.6] (n = 26723) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 153; magic card: 89; own ability: 153; own magic: 89 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 606 (3.7%); no counter: 5481 (33.4%); one side's counter bonus applied: 10314 (62.9%) |
| The sole counter bonus wins the duel | 72.7% [71.5, 73.9] (n = 10314) |
| Counter cycle | normal: 15958 (97.3%); reversed: 443 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 32.6% [32.1, 33.1] (n = 32802) |
| Side with magic wins | 59.3% [58.3, 60.3] (n = 10692) |
| Own magic decided the duel | 17.4% [16.4, 18.3] (n = 10603) |
| Suppressed committed magic | armor-shatter: 4; awakening: 10; battle-hymn: 20; beast-feral-rage: 2; beast-pack-call: 8; beast-savage-bite: 2; berserker-draught: 18; celestial-divine-blessing: 6; celestial-last-light: 2; celestial-purify: 6; dragon-dragonfire: 2; dragon-dragonscale: 4; dragon-tyrants-roar: 2; dual-momentum: 20; eye-of-calm: 18; flame-blade: 8; focus: 2; hex-of-weakness: 5; iron-fortress: 12; knight-hold-the-line: 4; knight-rally-banner: 4; lightning-dash: 10; mage-arcane-surge: 2; mage-counterspell: 2; mech-countermeasure: 4; mech-overclock: 6; mirror-curse: 10; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 4; pirate-plunder: 4; pirate-victory-rum: 2; provoke: 26; rebound: 12; reckless-charge: 8; samurai-unwavering-blade: 2; second-wind: 11; silencing-seal: 10; siphon: 18; spell-shield: 4; spirit-mind-fog: 4; spirit-spirit-silence: 2; time-snare: 2; undead-grave-chill: 4; undead-raise-the-fallen: 4; war-horn: 8; weakening-curse: 14; winters-grasp: 20 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 207 | 65.2% [55.9, 73.5] (n = 207) |
| awakening | 272 | 61.0% [53.0, 68.5] (n = 272) |
| battle-hymn | 553 | 58.0% [52.4, 63.5] (n = 553) |
| beast-feral-rage | 75 | 69.3% [53.6, 81.5] (n = 75) |
| beast-pack-call | 97 | 69.1% [55.6, 80.0] (n = 97) |
| beast-savage-bite | 74 | 64.9% [49.2, 77.8] (n = 74) |
| berserker-draught | 210 | 54.8% [45.4, 63.8] (n = 210) |
| celestial-divine-blessing | 79 | 59.5% [44.0, 73.3] (n = 79) |
| celestial-last-light | 65 | 61.5% [45.0, 75.8] (n = 65) |
| celestial-purify | 90 | 54.4% [40.4, 67.8] (n = 90) |
| demon-blood-pact | 90 | 74.4% [60.3, 84.8] (n = 90) |
| demon-damnation | 81 | 54.3% [39.4, 68.5] (n = 81) |
| demon-hex-of-ruin | 86 | 83.7% [70.0, 91.9] (n = 86) |
| dragon-dragonfire | 71 | 66.2% [50.3, 79.1] (n = 71) |
| dragon-dragonscale | 70 | 61.4% [45.7, 75.1] (n = 70) |
| dragon-tyrants-roar | 100 | 63.0% [49.9, 74.4] (n = 100) |
| dual-momentum | 572 | 70.3% [64.9, 75.2] (n = 572) |
| equal-footing | 257 | 37.4% [30.0, 45.4] (n = 257) |
| eye-of-calm | 517 | 48.9% [43.0, 54.9] (n = 517) |
| flame-blade | 220 | 67.7% [58.8, 75.5] (n = 220) |
| focus | 209 | 62.2% [52.9, 70.7] (n = 209) |
| hex-of-weakness | 212 | 61.8% [52.9, 70.0] (n = 212) |
| iron-fortress | 211 | 62.1% [52.6, 70.8] (n = 211) |
| knight-aegis | 73 | 56.2% [41.2, 70.1] (n = 73) |
| knight-hold-the-line | 89 | 71.9% [58.0, 82.6] (n = 89) |
| knight-rally-banner | 78 | 70.5% [55.2, 82.3] (n = 78) |
| lightning-dash | 269 | 63.6% [55.4, 71.0] (n = 269) |
| mage-arcane-surge | 102 | 73.5% [60.7, 83.3] (n = 102) |
| mage-counterspell | 62 | 56.5% [39.5, 72.0] (n = 62) |
| mage-transmutation | 71 | 42.3% [27.6, 58.4] (n = 71) |
| mech-adaptive-shift | 79 | 45.6% [30.8, 61.2] (n = 79) |
| mech-countermeasure | 100 | 47.0% [34.1, 60.4] (n = 100) |
| mech-overclock | 84 | 63.1% [48.2, 75.9] (n = 84) |
| mirror-curse | 190 | 44.2% [34.8, 54.0] (n = 190) |
| ninja-assassins-mark | 74 | 52.7% [37.7, 67.2] (n = 74) |
| ninja-shadow-feint | 75 | 45.3% [30.6, 60.9] (n = 75) |
| ninja-smoke-screen | 72 | 77.8% [61.9, 88.3] (n = 72) |
| pirate-broadside | 79 | 74.7% [59.9, 85.3] (n = 79) |
| pirate-plunder | 67 | 55.2% [39.2, 70.2] (n = 67) |
| pirate-victory-rum | 55 | 70.9% [52.3, 84.4] (n = 55) |
| provoke | 553 | 42.9% [37.4, 48.5] (n = 553) |
| rebound | 541 | 57.7% [52.0, 63.2] (n = 541) |
| reckless-charge | 238 | 44.5% [36.0, 53.4] (n = 238) |
| samurai-focused-strike | 67 | 68.7% [52.5, 81.3] (n = 67) |
| samurai-perfect-parry | 72 | 66.7% [50.9, 79.4] (n = 72) |
| samurai-unwavering-blade | 75 | 56.0% [40.5, 70.4] (n = 75) |
| second-wind | 541 | 63.2% [57.6, 68.5] (n = 541) |
| silencing-seal | 262 | 52.3% [44.0, 60.4] (n = 262) |
| siphon | 535 | 70.3% [64.8, 75.3] (n = 535) |
| spell-shield | 214 | 38.3% [29.7, 47.7] (n = 214) |
| spirit-mind-fog | 62 | 53.2% [36.7, 69.1] (n = 62) |
| spirit-phantom-ward | 45 | 68.9% [49.1, 83.5] (n = 45) |
| spirit-spirit-silence | 76 | 52.6% [37.6, 67.2] (n = 76) |
| time-snare | 185 | 62.7% [52.9, 71.6] (n = 185) |
| undead-deathless | 74 | 64.9% [48.8, 78.2] (n = 74) |
| undead-grave-chill | 82 | 63.4% [48.2, 76.4] (n = 82) |
| undead-raise-the-fallen | 79 | 69.6% [54.6, 81.3] (n = 79) |
| war-horn | 222 | 58.6% [49.5, 67.1] (n = 222) |
| weakening-curse | 188 | 63.3% [53.4, 72.2] (n = 188) |
| winters-grasp | 544 | 67.3% [61.7, 72.4] (n = 544) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 452 (2.8%); chaotic-battlefield: 486 (3.0%); cherry-blossom-court: 479 (2.9%); dimensional-rift: 426 (2.6%); dragons-peak: 464 (2.8%); even-ground: 430 (2.6%); fateful-clash: 481 (2.9%); fortress-ruins: 502 (3.1%); gamblers-moon: 472 (2.9%); hailstorm: 454 (2.8%); heavens-gate: 470 (2.9%); heavy-fog: 418 (2.5%); infernal-eclipse: 471 (2.9%); inverted-realm: 462 (2.8%); knights-kingdom: 478 (2.9%); lantern-festival: 488 (3.0%); ley-line-convergence: 435 (2.7%); meteor-shower: 425 (2.6%); mountain-pass: 436 (2.7%); null-field: 473 (2.9%); quicksand: 501 (3.1%); restless-graveyard: 454 (2.8%); sacred-ground: 439 (2.7%); scorching-sun: 421 (2.6%); scrap-foundry: 474 (2.9%); severed-bonds: 422 (2.6%); silent-sanctum: 371 (2.3%); smugglers-cove: 448 (2.7%); starlit-night: 441 (2.7%); tailwind: 499 (3.0%); titans-forge: 458 (2.8%); underdogs-arena: 427 (2.6%); untamed-wilds: 418 (2.5%); war-drums: 420 (2.6%); wild-surge: 508 (3.1%); wind-festival: 498 (3.0%) |
| Chosen by the previous loser | blood-moon: 348; chaotic-battlefield: 352; cherry-blossom-court: 359; dimensional-rift: 330; dragons-peak: 330; even-ground: 324; fateful-clash: 363; fortress-ruins: 384; gamblers-moon: 340; hailstorm: 332; heavens-gate: 342; heavy-fog: 312; infernal-eclipse: 365; inverted-realm: 374; knights-kingdom: 370; lantern-festival: 368; ley-line-convergence: 341; meteor-shower: 307; mountain-pass: 318; null-field: 359; quicksand: 395; restless-graveyard: 344; sacred-ground: 331; scorching-sun: 327; scrap-foundry: 360; severed-bonds: 312; silent-sanctum: 279; smugglers-cove: 320; starlit-night: 341; tailwind: 377; titans-forge: 366; underdogs-arena: 335; untamed-wilds: 292; war-drums: 330; wild-surge: 406; wind-festival: 368 |
| The chooser wins the duel | 49.4% [48.2, 50.7] (n = 12401) |
| The winner of duel 1 wins the set | 68.9% [66.8, 70.8] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.18, sd 0.82; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 48.2% [46.1, 50.3] (n = 4159) | 60.8% [58.8, 62.7] (n = 4460) | mean 5.63, sd 4.44 | 24.1% [20.7, 27.8] (n = 1067) |
| high-risk | 48.3% [45.5, 51.2] (n = 2112) | 58.3% [55.6, 61.0] (n = 2215) | mean 6.79, sd 5.38 | 15.1% [11.4, 19.7] (n = 603) |
| special-mechanic | 50.7% [48.3, 53.1] (n = 3379) | 63.7% [61.4, 65.9] (n = 3449) | mean 5.45, sd 4.31 | 20.3% [16.9, 24.2] (n = 911) |
| universal-stat | 50.5% [47.8, 53.2] (n = 2751) | 60.3% [57.8, 62.8] (n = 2865) | mean 5.63, sd 4.34 | 42.4% [37.6, 47.4] (n = 719) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 452 | 348 | 50.6% [43.3, 57.8] (n = 348) | 58.6% [51.2, 65.6] (n = 355) | – |
| heavy-fog | universal-stat | 418 | 312 | 46.8% [39.3, 54.5] (n = 312) | 61.3% [54.1, 68.1] (n = 344) | – |
| knights-kingdom | faction | 478 | 370 | 51.1% [44.1, 58.0] (n = 370) | 59.9% [52.9, 66.5] (n = 394) | 71.3% [56.7, 82.5] (n = 87) |
| wind-festival | faction | 498 | 368 | 55.4% [48.3, 62.3] (n = 368) | 58.2% [51.4, 64.8] (n = 395) | 69.4% [53.6, 81.7] (n = 72) |
| chaotic-battlefield | special-mechanic | 486 | 352 | 44.0% [37.0, 51.3] (n = 352) | 59.5% [52.4, 66.2] (n = 368) | – |
| hailstorm | universal-stat | 454 | 332 | 50.9% [43.5, 58.2] (n = 332) | 58.8% [51.7, 65.6] (n = 364) | – |
| tailwind | universal-stat | 499 | 377 | 53.8% [46.8, 60.7] (n = 377) | 65.4% [58.6, 71.6] (n = 393) | – |
| fortress-ruins | universal-stat | 502 | 384 | 46.6% [39.8, 53.6] (n = 384) | 61.6% [54.7, 68.0] (n = 385) | – |
| scorching-sun | universal-stat | 421 | 327 | 55.0% [47.6, 62.3] (n = 327) | 58.0% [50.6, 65.0] (n = 350) | – |
| starlit-night | universal-stat | 441 | 341 | 45.5% [38.1, 53.0] (n = 341) | 56.4% [49.0, 63.5] (n = 344) | – |
| war-drums | universal-stat | 420 | 330 | 55.2% [47.5, 62.6] (n = 330) | 61.8% [54.2, 68.9] (n = 330) | – |
| smugglers-cove | faction | 448 | 320 | 45.6% [38.2, 53.3] (n = 320) | 67.6% [60.4, 74.1] (n = 349) | 71.7% [54.0, 84.5] (n = 60) |
| ley-line-convergence | faction | 435 | 341 | 47.2% [39.9, 54.7] (n = 341) | 66.0% [58.8, 72.5] (n = 356) | 50.0% [32.6, 67.4] (n = 56) |
| cherry-blossom-court | faction | 479 | 359 | 47.1% [40.0, 54.3] (n = 359) | 57.7% [50.7, 64.4] (n = 383) | 71.9% [54.8, 84.4] (n = 64) |
| infernal-eclipse | faction | 471 | 365 | 45.8% [38.8, 52.8] (n = 365) | 56.3% [49.2, 63.2] (n = 366) | 81.7% [64.9, 91.5] (n = 60) |
| restless-graveyard | faction | 454 | 344 | 48.8% [41.6, 56.1] (n = 344) | 59.0% [52.0, 65.7] (n = 371) | 77.0% [60.2, 88.2] (n = 61) |
| untamed-wilds | faction | 418 | 292 | 52.7% [45.0, 60.4] (n = 292) | 60.9% [53.4, 67.9] (n = 330) | 66.2% [50.7, 78.9] (n = 74) |
| heavens-gate | faction | 470 | 342 | 45.9% [38.7, 53.3] (n = 342) | 59.9% [53.0, 66.5] (n = 377) | 62.5% [49.1, 74.2] (n = 104) |
| scrap-foundry | faction | 474 | 360 | 48.3% [41.3, 55.4] (n = 360) | 64.5% [57.4, 71.0] (n = 369) | 63.1% [45.7, 77.6] (n = 65) |
| dragons-peak | faction | 464 | 330 | 38.8% [31.8, 46.2] (n = 330) | 61.0% [53.9, 67.6] (n = 374) | 65.0% [52.7, 75.6] (n = 120) |
| lantern-festival | faction | 488 | 368 | 51.1% [43.9, 58.2] (n = 368) | 59.1% [52.1, 65.7] (n = 396) | 74.3% [58.6, 85.5] (n = 74) |
| inverted-realm | special-mechanic | 462 | 374 | 52.1% [45.0, 59.2] (n = 374) | 64.4% [57.4, 70.9] (n = 374) | – |
| silent-sanctum | special-mechanic | 371 | 279 | 45.2% [37.4, 53.1] (n = 279) | 63.6% [55.6, 70.9] (n = 286) | – |
| null-field | special-mechanic | 473 | 359 | 49.0% [42.0, 56.1] (n = 359) | 74.2% [67.6, 79.9] (n = 365) | – |
| severed-bonds | special-mechanic | 422 | 312 | 60.9% [53.2, 68.1] (n = 312) | 60.1% [52.5, 67.1] (n = 328) | – |
| even-ground | special-mechanic | 430 | 324 | 51.9% [44.4, 59.3] (n = 324) | 63.6% [56.3, 70.3] (n = 346) | – |
| quicksand | special-mechanic | 501 | 395 | 45.3% [38.6, 52.2] (n = 395) | 60.3% [53.3, 66.8] (n = 370) | – |
| sacred-ground | special-mechanic | 439 | 331 | 53.8% [46.3, 61.1] (n = 331) | 61.6% [54.4, 68.4] (n = 352) | – |
| underdogs-arena | special-mechanic | 427 | 335 | 59.7% [52.1, 66.8] (n = 335) | 61.8% [54.2, 68.8] (n = 314) | – |
| mountain-pass | special-mechanic | 436 | 318 | 46.2% [38.9, 53.8] (n = 318) | 67.1% [60.0, 73.4] (n = 346) | – |
| wild-surge | high-risk | 508 | 406 | 49.0% [42.6, 55.4] (n = 406) | 54.3% [47.8, 60.6] (n = 409) | – |
| titans-forge | high-risk | 458 | 366 | 48.9% [41.9, 56.0] (n = 366) | 58.0% [50.8, 64.8] (n = 371) | – |
| fateful-clash | high-risk | 481 | 363 | 49.6% [42.5, 56.7] (n = 363) | 57.0% [49.9, 63.8] (n = 372) | – |
| dimensional-rift | high-risk | 426 | 330 | 45.2% [38.1, 52.4] (n = 330) | 64.1% [57.2, 70.4] (n = 345) | – |
| meteor-shower | high-risk | 425 | 307 | 52.4% [45.3, 59.5] (n = 307) | 63.0% [56.1, 69.5] (n = 338) | – |
| gamblers-moon | high-risk | 472 | 340 | 45.0% [38.8, 51.3] (n = 340) | 55.0% [49.0, 60.8] (n = 380) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.59, sd 5.50; max 82 |
| Loser's power | mean 28.81, sd 4.67 |
| Margin | mean 5.78, sd 4.58; max 40 |
| Final power quantiles (10/25/50/75/90%) | 25 / 28 / 31 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.4% [58.4, 60.4] (n = 11242) |
| strength MODERATE | 48.3% [47.4, 49.3] (n = 12355) |
| strength STRONG | 42.1% [40.5, 43.7] (n = 5667) |
| strength EXCEPTIONAL | 38.6% [36.5, 40.7] (n = 3538) |
| stat total 15 | 36.1% [33.0, 39.4] (n = 1564) |
| stat total 16 | 40.6% [37.7, 43.5] (n = 1974) |
| stat total 17 | 43.8% [40.0, 47.7] (n = 1168) |
| stat total 18 | 41.6% [39.8, 43.4] (n = 4499) |
| stat total 19 | 45.2% [43.9, 46.5] (n = 8205) |
| stat total 20 | 54.5% [52.6, 56.5] (n = 4150) |
| stat total 21 | 59.0% [57.9, 60.1] (n = 10392) |
| stat total 22 | 64.8% [60.3, 69.1] (n = 850) |
| submitted stance ATTACK | 55.9% [54.9, 57.0] (n = 10910) |
| submitted stance DEFENSE | 49.2% [48.2, 50.3] (n = 11139) |
| submitted stance SPEED | 44.8% [43.7, 45.9] (n = 10753) |
| Own ability decisive (all fighters) | 10.6% [10.2, 11.1] (n = 32649) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| spirit_fox_spirit | Spirit | WEAK | 21 | 198 | 165 | 72.7% [62.5, 81.0] (n = 165) | 47.0% [37.9, 56.3] (n = 198) | 96.4% [89.8, 98.8] (n = 165) | 12.7% [7.5, 20.9] (n = 165) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 172 | 140 | 70.7% [59.7, 79.7] (n = 140) | 60.5% [50.0, 70.0] (n = 172) | 80.0% [69.2, 87.7] (n = 140) | 15.7% [9.1, 25.7] (n = 140) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 162 | 129 | 70.5% [58.7, 80.1] (n = 129) | 57.4% [46.6, 67.5] (n = 162) | 20.2% [12.2, 31.5] (n = 129) | 3.9% [1.3, 11.1] (n = 129) | high |
| undead_bone_archer | Undead | WEAK | 21 | 146 | 108 | 70.4% [57.5, 80.7] (n = 108) | 47.9% [37.2, 58.9] (n = 146) | 36.1% [24.9, 49.1] (n = 108) | 6.5% [2.5, 15.9] (n = 108) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 198 | 167 | 70.1% [60.1, 78.4] (n = 167) | 56.6% [47.4, 65.3] (n = 198) | 29.3% [20.8, 39.6] (n = 167) | 4.2% [1.6, 10.5] (n = 167) | high |
| beast_wild_boar | Beast | WEAK | 21 | 192 | 162 | 69.8% [59.2, 78.6] (n = 162) | 51.6% [41.9, 61.1] (n = 192) | 13.6% [7.8, 22.7] (n = 162) | 6.2% [2.7, 13.6] (n = 162) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 512 | 428 | 68.5% [62.1, 74.2] (n = 428) | 60.5% [54.8, 66.0] (n = 512) | 21.7% [16.8, 27.6] (n = 428) | 7.5% [4.7, 11.6] (n = 428) | high |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 536 | 440 | 67.5% [61.2, 73.2] (n = 440) | 60.4% [54.8, 65.8] (n = 536) | 62.3% [55.8, 68.3] (n = 440) | 9.8% [6.7, 14.1] (n = 440) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 166 | 134 | 66.4% [54.9, 76.3] (n = 134) | 47.0% [36.9, 57.4] (n = 166) | 29.1% [19.6, 40.8] (n = 134) | 6.0% [2.3, 14.4] (n = 134) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 142 | 113 | 66.4% [53.6, 77.2] (n = 113) | 52.1% [40.8, 63.2] (n = 142) | 83.2% [71.5, 90.7] (n = 113) | 7.1% [2.8, 16.8] (n = 113) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 160 | 127 | 66.1% [54.0, 76.5] (n = 127) | 61.3% [50.6, 70.9] (n = 160) | 27.6% [18.2, 39.5] (n = 127) | 3.1% [0.9, 10.8] (n = 127) |  |
| mech_steam_golem | Mech | WEAK | 21 | 176 | 125 | 65.6% [53.3, 76.1] (n = 125) | 52.8% [42.7, 62.8] (n = 176) | 17.6% [10.2, 28.6] (n = 125) | 1.6% [0.3, 8.5] (n = 125) |  |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 142 | 65.5% [54.1, 75.3] (n = 142) | 47.3% [37.7, 57.2] (n = 186) | 35.9% [25.8, 47.5] (n = 142) | 12.7% [6.8, 22.4] (n = 142) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 192 | 157 | 65.0% [54.1, 74.4] (n = 157) | 54.2% [44.5, 63.5] (n = 192) | 21.0% [13.6, 31.0] (n = 157) | 4.5% [1.7, 11.2] (n = 157) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 174 | 148 | 64.2% [52.9, 74.1] (n = 148) | 61.5% [51.1, 71.0] (n = 174) | 70.9% [59.8, 80.0] (n = 148) | 8.8% [4.3, 17.2] (n = 148) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 550 | 463 | 64.1% [57.9, 70.0] (n = 463) | 64.5% [59.0, 69.7] (n = 550) | 19.7% [15.1, 25.1] (n = 463) | 5.6% [3.4, 9.1] (n = 463) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 508 | 424 | 63.4% [56.9, 69.5] (n = 424) | 51.8% [46.0, 57.5] (n = 508) | 50.9% [44.2, 57.6] (n = 424) | 20.0% [15.3, 25.8] (n = 424) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 196 | 148 | 62.2% [51.1, 72.1] (n = 148) | 58.2% [48.6, 67.2] (n = 196) | 27.7% [18.9, 38.7] (n = 148) | 3.4% [1.1, 9.8] (n = 148) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 168 | 134 | 61.9% [50.4, 72.2] (n = 134) | 54.2% [43.9, 64.1] (n = 168) | 18.7% [11.2, 29.5] (n = 134) | 4.5% [1.5, 12.4] (n = 134) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 188 | 149 | 61.1% [50.0, 71.1] (n = 149) | 51.6% [42.0, 61.1] (n = 188) | 19.5% [12.1, 29.8] (n = 149) | 1.3% [0.2, 7.2] (n = 149) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 172 | 136 | 61.0% [49.2, 71.7] (n = 136) | 54.1% [43.8, 64.0] (n = 172) | 13.2% [7.1, 23.3] (n = 136) | 1.5% [0.3, 7.9] (n = 136) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 560 | 462 | 60.8% [54.6, 66.7] (n = 462) | 57.5% [52.1, 62.8] (n = 560) | 24.7% [19.5, 30.7] (n = 462) | 4.1% [2.2, 7.4] (n = 462) |  |
| mage_ley_walker | Mage | WEAK | 21 | 188 | 148 | 60.8% [49.4, 71.1] (n = 148) | 43.6% [34.2, 53.5] (n = 188) | 4.1% [1.4, 11.3] (n = 148) | 0.0% [0.0, 2.5] (n = 148) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 612 | 510 | 60.8% [54.9, 66.4] (n = 510) | 54.9% [49.7, 60.0] (n = 612) | 14.9% [11.2, 19.6] (n = 510) | 2.5% [1.2, 5.2] (n = 510) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 152 | 130 | 60.8% [48.8, 71.6] (n = 130) | 54.6% [43.8, 65.0] (n = 152) | 1.5% [0.3, 8.2] (n = 130) | 0.0% [0.0, 2.9] (n = 130) |  |
| mech_logic_core | Mech | MODERATE | 20 | 180 | 133 | 60.2% [48.6, 70.7] (n = 133) | 55.0% [45.2, 64.4] (n = 180) | 60.2% [48.4, 70.8] (n = 133) | 10.5% [5.3, 19.8] (n = 133) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 148 | 125 | 60.0% [47.8, 71.0] (n = 125) | 45.3% [34.6, 56.3] (n = 148) | 20.8% [12.6, 32.4] (n = 125) | 0.0% [0.0, 3.0] (n = 125) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 166 | 142 | 59.9% [48.4, 70.4] (n = 142) | 56.0% [45.6, 65.9] (n = 166) | 32.4% [22.8, 43.8] (n = 142) | 1.4% [0.2, 7.6] (n = 142) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 518 | 431 | 59.4% [52.9, 65.6] (n = 431) | 58.5% [52.7, 64.0] (n = 518) | 26.2% [20.8, 32.4] (n = 431) | 4.9% [2.8, 8.4] (n = 431) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 524 | 433 | 59.1% [52.6, 65.3] (n = 433) | 56.9% [51.3, 62.3] (n = 524) | 21.0% [16.1, 27.0] (n = 433) | 3.5% [1.8, 6.6] (n = 433) |  |
| demon_soul_taker | Demon | STRONG | 18 | 216 | 175 | 58.9% [48.6, 68.4] (n = 175) | 50.9% [42.0, 59.8] (n = 216) | 91.4% [83.9, 95.6] (n = 175) | 31.4% [22.9, 41.5] (n = 175) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 560 | 464 | 58.8% [52.6, 64.8] (n = 464) | 53.6% [48.0, 59.1] (n = 560) | 25.0% [19.9, 30.9] (n = 464) | 5.2% [3.0, 8.7] (n = 464) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 182 | 148 | 58.8% [47.6, 69.1] (n = 148) | 61.0% [50.9, 70.2] (n = 182) | 4.1% [1.4, 11.3] (n = 148) | 1.4% [0.2, 7.3] (n = 148) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 156 | 128 | 58.6% [46.4, 69.8] (n = 128) | 49.4% [39.0, 59.7] (n = 156) | 14.1% [7.9, 23.8] (n = 128) | 2.3% [0.6, 8.6] (n = 128) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 174 | 140 | 58.6% [47.1, 69.2] (n = 140) | 60.9% [50.7, 70.3] (n = 174) | 42.1% [31.4, 53.7] (n = 140) | 9.3% [4.5, 18.1] (n = 140) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 202 | 165 | 58.2% [47.7, 68.0] (n = 165) | 50.0% [40.7, 59.3] (n = 202) | 24.2% [16.4, 34.3] (n = 165) | 5.5% [2.3, 12.2] (n = 165) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 200 | 155 | 58.1% [47.2, 68.2] (n = 155) | 44.5% [35.5, 53.9] (n = 200) | 31.6% [22.4, 42.5] (n = 155) | 7.1% [3.3, 14.7] (n = 155) |  |
| mech_signal_relay | Mech | WEAK | 21 | 186 | 145 | 57.9% [46.4, 68.7] (n = 145) | 52.2% [42.4, 61.8] (n = 186) | 23.4% [15.4, 34.0] (n = 145) | 2.1% [0.5, 7.6] (n = 145) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 196 | 161 | 57.8% [46.8, 68.0] (n = 161) | 41.8% [32.7, 51.5] (n = 196) | 92.5% [84.8, 96.5] (n = 161) | 36.6% [27.0, 47.5] (n = 161) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 174 | 148 | 57.4% [46.0, 68.1] (n = 148) | 44.8% [35.0, 55.0] (n = 174) | 27.0% [18.3, 37.9] (n = 148) | 2.0% [0.5, 7.5] (n = 148) |  |
| mage_storm_caller | Mage | STRONG | 18 | 160 | 124 | 57.3% [45.0, 68.7] (n = 124) | 49.4% [39.0, 59.8] (n = 160) | 91.9% [82.7, 96.5] (n = 124) | 26.6% [17.4, 38.4] (n = 124) |  |
| undead_restless_shade | Undead | WEAK | 21 | 182 | 156 | 57.1% [46.1, 67.4] (n = 156) | 48.9% [38.9, 59.0] (n = 182) | 67.9% [57.0, 77.3] (n = 156) | 9.0% [4.5, 17.0] (n = 156) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 154 | 125 | 56.8% [44.6, 68.2] (n = 125) | 51.9% [41.1, 62.6] (n = 154) | 29.6% [19.9, 41.6] (n = 125) | 8.1% [3.5, 17.7] (n = 123) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 142 | 118 | 56.8% [44.2, 68.6] (n = 118) | 45.8% [34.8, 57.2] (n = 142) | 28.8% [18.8, 41.4] (n = 118) | 9.3% [4.3, 19.1] (n = 118) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 182 | 155 | 56.8% [45.9, 67.0] (n = 155) | 52.7% [42.7, 62.6] (n = 182) | 26.5% [17.9, 37.2] (n = 155) | 1.9% [0.5, 7.2] (n = 155) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 584 | 499 | 56.7% [50.7, 62.6] (n = 499) | 53.9% [48.5, 59.3] (n = 584) | 28.5% [23.2, 34.4] (n = 499) | 4.6% [2.7, 7.8] (n = 499) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 180 | 154 | 56.5% [45.9, 66.5] (n = 154) | 56.7% [46.7, 66.1] (n = 180) | 33.1% [23.7, 44.1] (n = 154) | 3.9% [1.3, 10.8] (n = 154) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 174 | 131 | 56.5% [44.5, 67.7] (n = 131) | 46.0% [36.1, 56.2] (n = 174) | 88.5% [78.8, 94.1] (n = 131) | 24.4% [15.6, 36.0] (n = 131) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 156 | 136 | 55.9% [44.3, 66.9] (n = 136) | 55.1% [44.4, 65.4] (n = 156) | 32.4% [22.4, 44.2] (n = 136) | 5.9% [2.3, 14.2] (n = 136) |  |
| mage_battle_mage | Mage | WEAK | 21 | 168 | 140 | 55.7% [44.2, 66.6] (n = 140) | 55.4% [44.8, 65.5] (n = 168) | 29.3% [20.0, 40.7] (n = 140) | 2.9% [0.8, 9.8] (n = 140) |  |
| beast_silverback | Beast | MODERATE | 20 | 176 | 151 | 55.6% [44.9, 65.8] (n = 151) | 47.7% [37.8, 57.8] (n = 176) | 24.5% [16.3, 35.2] (n = 151) | 6.0% [2.5, 13.4] (n = 151) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 586 | 454 | 55.3% [49.0, 61.4] (n = 454) | 53.4% [47.9, 58.8] (n = 586) | 94.9% [91.3, 97.1] (n = 454) | 16.8% [12.6, 22.0] (n = 446) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 520 | 426 | 55.2% [48.7, 61.5] (n = 426) | 60.6% [54.9, 66.0] (n = 520) | 97.2% [94.0, 98.7] (n = 426) | 19.0% [14.5, 24.5] (n = 426) |  |
| beast_cave_bear | Beast | WEAK | 21 | 222 | 173 | 54.9% [44.7, 64.7] (n = 173) | 46.8% [38.1, 55.8] (n = 222) | 24.9% [17.0, 34.8] (n = 173) | 2.9% [1.0, 8.4] (n = 173) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 208 | 173 | 54.9% [44.8, 64.7] (n = 173) | 53.4% [44.1, 62.4] (n = 208) | 34.1% [24.9, 44.7] (n = 173) | 4.6% [1.9, 10.7] (n = 173) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 168 | 135 | 54.8% [43.1, 66.0] (n = 135) | 45.8% [35.9, 56.1] (n = 168) | 95.6% [87.7, 98.5] (n = 135) | 8.9% [4.1, 18.1] (n = 135) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 176 | 146 | 54.8% [43.9, 65.2] (n = 146) | 50.0% [40.0, 60.0] (n = 176) | 39.0% [28.7, 50.5] (n = 146) | 0.0% [0.0, 2.6] (n = 146) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 176 | 148 | 54.7% [43.7, 65.3] (n = 148) | 48.3% [38.4, 58.3] (n = 176) | 29.7% [20.5, 40.9] (n = 148) | 5.4% [2.3, 12.4] (n = 148) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 172 | 150 | 54.7% [43.5, 65.4] (n = 150) | 52.3% [42.3, 62.2] (n = 172) | 98.7% [92.8, 99.8] (n = 150) | 21.3% [13.8, 31.4] (n = 150) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 162 | 130 | 54.6% [42.6, 66.1] (n = 130) | 43.8% [33.8, 54.3] (n = 162) | 40.0% [29.0, 52.1] (n = 130) | 12.3% [6.4, 22.4] (n = 130) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 180 | 149 | 54.4% [43.1, 65.2] (n = 149) | 50.0% [40.0, 60.0] (n = 180) | 21.5% [13.7, 32.1] (n = 149) | 4.0% [1.4, 11.2] (n = 149) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 182 | 146 | 54.1% [42.8, 65.0] (n = 146) | 45.6% [36.0, 55.5] (n = 182) | 28.8% [19.7, 40.0] (n = 146) | 4.1% [1.4, 11.4] (n = 146) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 146 | 115 | 53.9% [41.3, 66.0] (n = 115) | 42.5% [31.9, 53.7] (n = 146) | 86.1% [74.9, 92.8] (n = 115) | 12.2% [6.2, 22.5] (n = 115) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 548 | 451 | 53.9% [47.8, 59.8] (n = 451) | 54.0% [48.5, 59.4] (n = 548) | 30.2% [24.6, 36.4] (n = 451) | 5.4% [3.1, 9.2] (n = 410) |  |
| knight_iron_charger | Knight | WEAK | 21 | 154 | 110 | 53.6% [40.7, 66.1] (n = 110) | 42.2% [31.9, 53.3] (n = 154) | 9.1% [3.9, 19.6] (n = 110) | 1.8% [0.3, 9.6] (n = 110) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 534 | 447 | 53.2% [46.9, 59.5] (n = 447) | 55.2% [49.6, 60.7] (n = 534) | 12.5% [8.8, 17.5] (n = 447) | 2.5% [1.2, 5.2] (n = 447) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 178 | 141 | 53.2% [42.0, 64.1] (n = 141) | 48.3% [38.8, 58.0] (n = 178) | 90.8% [82.0, 95.5] (n = 141) | 12.1% [6.4, 21.5] (n = 141) |  |
| undead_banshee | Undead | STRONG | 18 | 178 | 145 | 53.1% [42.1, 63.8] (n = 145) | 51.1% [41.1, 61.1] (n = 178) | 91.7% [83.1, 96.2] (n = 145) | 22.8% [15.0, 33.0] (n = 145) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 174 | 130 | 53.1% [41.3, 64.5] (n = 130) | 49.4% [39.3, 59.6] (n = 174) | 69.2% [57.2, 79.1] (n = 130) | 5.4% [2.1, 13.3] (n = 130) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 182 | 147 | 53.1% [42.0, 63.9] (n = 147) | 45.6% [35.8, 55.8] (n = 182) | 34.7% [24.9, 46.0] (n = 147) | 13.1% [7.2, 22.6] (n = 145) |  |
| beast_den_mother | Beast | MODERATE | 20 | 206 | 170 | 52.9% [42.5, 63.2] (n = 170) | 50.5% [41.1, 59.9] (n = 206) | 37.1% [27.5, 47.7] (n = 170) | 6.5% [3.0, 13.7] (n = 168) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 190 | 163 | 52.8% [42.1, 63.2] (n = 163) | 47.4% [37.8, 57.1] (n = 190) | 19.6% [12.5, 29.4] (n = 163) | 3.1% [1.0, 8.9] (n = 163) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 188 | 154 | 52.6% [42.2, 62.8] (n = 154) | 42.0% [32.8, 51.8] (n = 188) | 5.2% [2.1, 12.5] (n = 154) | 1.3% [0.2, 7.0] (n = 154) |  |
| mech_assimilator | Mech | STRONG | 18 | 186 | 151 | 52.3% [41.8, 62.6] (n = 151) | 54.8% [45.4, 63.9] (n = 186) | 78.1% [67.7, 85.9] (n = 151) | 26.5% [18.2, 36.9] (n = 151) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 578 | 487 | 52.2% [46.0, 58.3] (n = 487) | 57.4% [51.9, 62.8] (n = 578) | 6.6% [4.1, 10.4] (n = 487) | 0.0% [0.0, 0.8] (n = 487) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 170 | 140 | 52.1% [40.7, 63.3] (n = 140) | 48.2% [38.4, 58.2] (n = 170) | 42.9% [32.0, 54.5] (n = 140) | 16.4% [9.6, 26.6] (n = 140) |  |
| demon_night_terror | Demon | MODERATE | 19 | 162 | 133 | 51.9% [40.4, 63.2] (n = 133) | 48.1% [37.8, 58.6] (n = 162) | 28.6% [19.1, 40.4] (n = 133) | 10.5% [5.3, 19.7] (n = 133) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 158 | 139 | 51.8% [40.7, 62.7] (n = 139) | 53.8% [43.1, 64.2] (n = 158) | 92.8% [84.8, 96.7] (n = 139) | 34.5% [25.0, 45.5] (n = 139) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 190 | 168 | 51.8% [41.6, 61.9] (n = 168) | 45.8% [36.4, 55.5] (n = 190) | 72.0% [61.7, 80.4] (n = 168) | 15.5% [9.5, 24.3] (n = 168) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 132 | 51.5% [40.4, 62.5] (n = 132) | 51.2% [40.9, 61.4] (n = 166) | 36.4% [26.0, 48.2] (n = 132) | 3.8% [1.3, 10.9] (n = 132) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 184 | 150 | 51.3% [40.9, 61.7] (n = 150) | 51.1% [41.4, 60.7] (n = 184) | 89.3% [80.3, 94.5] (n = 150) | 12.0% [6.6, 20.8] (n = 150) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 168 | 152 | 51.3% [40.6, 61.9] (n = 152) | 41.7% [31.9, 52.1] (n = 168) | 1.3% [0.2, 7.1] (n = 152) | 0.0% [0.0, 2.5] (n = 152) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 194 | 167 | 50.9% [40.7, 61.0] (n = 167) | 52.6% [43.1, 61.8] (n = 194) | 45.5% [35.0, 56.4] (n = 167) | 15.6% [9.4, 24.7] (n = 167) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 574 | 476 | 50.6% [44.4, 56.8] (n = 476) | 55.1% [49.5, 60.5] (n = 574) | 32.1% [26.6, 38.2] (n = 476) | 5.5% [3.4, 8.7] (n = 476) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 190 | 145 | 50.3% [39.3, 61.3] (n = 145) | 45.8% [36.4, 55.5] (n = 190) | 93.1% [84.9, 97.0] (n = 145) | 40.7% [30.4, 51.9] (n = 145) |  |
| mech_gear_scout | Mech | WEAK | 21 | 190 | 160 | 50.0% [39.5, 60.5] (n = 160) | 57.4% [47.6, 66.6] (n = 190) | 36.3% [26.6, 47.2] (n = 160) | 6.3% [2.7, 13.8] (n = 160) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 176 | 154 | 50.0% [39.7, 60.3] (n = 154) | 51.7% [42.2, 61.1] (n = 176) | 50.6% [39.4, 61.8] (n = 154) | 4.5% [1.7, 11.4] (n = 154) |  |
| undead_grave_digger | Undead | WEAK | 21 | 186 | 152 | 50.0% [39.5, 60.5] (n = 152) | 45.2% [35.7, 54.9] (n = 186) | 40.8% [30.7, 51.7] (n = 152) | 12.5% [7.0, 21.3] (n = 152) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 178 | 139 | 49.6% [38.6, 60.7] (n = 139) | 54.5% [44.6, 64.1] (n = 178) | 52.5% [40.9, 63.9] (n = 139) | 12.2% [6.6, 21.4] (n = 139) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 168 | 127 | 49.6% [37.9, 61.3] (n = 127) | 51.2% [41.1, 61.2] (n = 168) | 89.0% [79.0, 94.6] (n = 127) | 15.0% [8.5, 25.1] (n = 127) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 176 | 138 | 49.3% [38.2, 60.4] (n = 138) | 55.1% [45.4, 64.5] (n = 176) | 95.7% [88.0, 98.5] (n = 138) | 32.6% [23.2, 43.6] (n = 138) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 156 | 136 | 49.3% [37.9, 60.7] (n = 136) | 47.4% [36.9, 58.2] (n = 156) | 27.9% [18.8, 39.4] (n = 136) | 9.6% [4.6, 18.7] (n = 136) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 200 | 153 | 49.0% [38.4, 59.8] (n = 153) | 55.5% [46.1, 64.5] (n = 200) | 85.6% [76.1, 91.8] (n = 153) | 9.2% [4.6, 17.3] (n = 153) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 170 | 146 | 48.6% [37.8, 59.6] (n = 146) | 47.1% [37.0, 57.3] (n = 170) | 84.9% [75.2, 91.3] (n = 146) | 19.2% [12.0, 29.3] (n = 146) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 200 | 158 | 48.1% [37.6, 58.8] (n = 158) | 49.0% [39.9, 58.2] (n = 200) | 24.1% [16.1, 34.3] (n = 158) | 5.1% [2.0, 12.3] (n = 158) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 528 | 439 | 48.1% [41.7, 54.5] (n = 439) | 51.1% [45.5, 56.7] (n = 528) | 92.9% [88.8, 95.6] (n = 439) | 10.3% [7.0, 14.7] (n = 439) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 184 | 47.8% [38.1, 57.7] (n = 184) | 43.6% [34.6, 53.1] (n = 204) | 94.6% [87.9, 97.7] (n = 184) | 38.0% [29.0, 48.0] (n = 184) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 178 | 153 | 47.7% [37.3, 58.3] (n = 153) | 51.1% [41.4, 60.7] (n = 178) | 69.9% [58.9, 79.1] (n = 153) | 21.6% [14.0, 31.7] (n = 153) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 154 | 47.4% [37.0, 58.0] (n = 154) | 45.3% [36.0, 55.0] (n = 192) | 94.8% [87.4, 98.0] (n = 154) | 32.5% [23.3, 43.2] (n = 154) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 160 | 136 | 47.1% [36.2, 58.3] (n = 136) | 36.3% [26.7, 47.0] (n = 160) | 86.8% [76.7, 92.9] (n = 136) | 9.6% [4.8, 18.1] (n = 136) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 176 | 136 | 47.1% [35.8, 58.6] (n = 136) | 49.4% [39.5, 59.4] (n = 176) | 33.1% [23.1, 44.8] (n = 136) | 8.1% [3.7, 16.7] (n = 136) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 170 | 132 | 47.0% [35.7, 58.6] (n = 132) | 41.8% [32.1, 52.1] (n = 170) | 96.2% [89.1, 98.7] (n = 132) | 22.7% [14.6, 33.6] (n = 132) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 192 | 147 | 46.9% [36.2, 58.0] (n = 147) | 50.0% [40.6, 59.4] (n = 192) | 90.5% [81.8, 95.3] (n = 147) | 23.1% [15.4, 33.3] (n = 147) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 176 | 136 | 46.3% [35.4, 57.6] (n = 136) | 54.5% [44.3, 64.4] (n = 176) | 62.5% [51.0, 72.7] (n = 136) | 24.3% [15.8, 35.3] (n = 136) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 178 | 152 | 46.1% [35.6, 56.9] (n = 152) | 42.1% [32.7, 52.2] (n = 178) | 40.8% [30.4, 52.0] (n = 152) | 4.6% [1.8, 11.5] (n = 152) |  |
| mech_power_converter | Mech | MODERATE | 19 | 188 | 150 | 46.0% [35.6, 56.7] (n = 150) | 47.9% [38.8, 57.1] (n = 188) | 32.7% [23.2, 43.8] (n = 150) | 6.7% [3.0, 14.1] (n = 150) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 168 | 137 | 46.0% [35.0, 57.4] (n = 137) | 50.0% [39.7, 60.3] (n = 168) | 76.6% [65.4, 85.1] (n = 137) | 9.5% [4.9, 17.5] (n = 137) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 182 | 158 | 45.6% [35.2, 56.3] (n = 158) | 50.5% [40.8, 60.3] (n = 182) | 31.0% [21.9, 41.9] (n = 158) | 4.4% [1.7, 11.1] (n = 158) |  |
| undead_wraith | Undead | MODERATE | 19 | 170 | 148 | 45.3% [34.8, 56.2] (n = 148) | 47.1% [37.0, 57.3] (n = 170) | 37.8% [27.8, 49.0] (n = 148) | 3.4% [1.3, 8.7] (n = 148) |  |
| undead_ghoul | Undead | MODERATE | 19 | 180 | 155 | 45.2% [34.7, 56.1] (n = 155) | 49.4% [39.4, 59.5] (n = 180) | 93.5% [85.8, 97.2] (n = 155) | 9.0% [4.6, 17.1] (n = 155) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 170 | 142 | 45.1% [34.5, 56.2] (n = 142) | 48.2% [38.4, 58.2] (n = 170) | 17.6% [10.5, 27.9] (n = 142) | 0.0% [0.0, 2.6] (n = 142) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 156 | 120 | 45.0% [33.1, 57.5] (n = 120) | 35.3% [25.6, 46.2] (n = 156) | 90.0% [79.8, 95.3] (n = 120) | 29.2% [19.3, 41.5] (n = 120) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 184 | 149 | 45.0% [34.3, 56.1] (n = 149) | 46.7% [37.2, 56.5] (n = 184) | 100.0% [97.5, 100.0] (n = 149) | 8.3% [4.0, 16.4] (n = 144) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 194 | 158 | 44.9% [34.7, 55.7] (n = 158) | 50.0% [40.7, 59.3] (n = 194) | 25.9% [17.6, 36.5] (n = 158) | 7.6% [3.5, 15.6] (n = 158) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 194 | 145 | 44.8% [34.1, 56.1] (n = 145) | 45.4% [35.9, 55.2] (n = 194) | 95.2% [88.0, 98.2] (n = 145) | 16.6% [9.9, 26.4] (n = 145) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 182 | 145 | 44.8% [34.0, 56.2] (n = 145) | 57.7% [47.6, 67.2] (n = 182) | 33.8% [23.9, 45.3] (n = 145) | 13.8% [7.7, 23.6] (n = 145) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 182 | 154 | 44.8% [34.4, 55.7] (n = 154) | 53.3% [43.7, 62.6] (n = 182) | 31.2% [22.0, 42.1] (n = 154) | 4.0% [1.4, 11.1] (n = 151) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 160 | 125 | 44.8% [33.6, 56.6] (n = 125) | 46.9% [36.7, 57.4] (n = 160) | 19.2% [11.3, 30.6] (n = 125) | 2.4% [0.6, 8.9] (n = 123) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 184 | 152 | 44.7% [34.1, 55.9] (n = 152) | 47.3% [37.8, 57.0] (n = 184) | 19.7% [12.3, 30.1] (n = 152) | 5.3% [2.1, 12.8] (n = 152) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 184 | 160 | 44.4% [34.1, 55.2] (n = 160) | 41.3% [32.0, 51.3] (n = 184) | 93.8% [86.2, 97.3] (n = 160) | 34.4% [24.9, 45.2] (n = 160) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 206 | 176 | 44.3% [34.6, 54.5] (n = 176) | 51.5% [42.1, 60.7] (n = 206) | 92.6% [85.4, 96.4] (n = 176) | 20.5% [13.4, 29.9] (n = 176) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 568 | 485 | 44.1% [38.2, 50.2] (n = 485) | 55.8% [50.3, 61.2] (n = 568) | 31.8% [26.3, 37.7] (n = 485) | 7.7% [5.0, 11.5] (n = 483) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 148 | 116 | 44.0% [32.6, 56.0] (n = 116) | 45.9% [35.5, 56.8] (n = 148) | 88.8% [78.4, 94.5] (n = 116) | 25.0% [16.1, 36.7] (n = 116) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 176 | 139 | 43.9% [33.1, 55.3] (n = 139) | 42.0% [32.5, 52.2] (n = 176) | 66.2% [54.6, 76.1] (n = 139) | 18.0% [10.8, 28.5] (n = 139) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 220 | 171 | 43.9% [34.0, 54.3] (n = 171) | 40.5% [31.9, 49.6] (n = 220) | 33.9% [24.9, 44.3] (n = 171) | 12.3% [7.0, 20.8] (n = 171) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 224 | 192 | 43.8% [34.4, 53.5] (n = 192) | 45.1% [36.4, 54.1] (n = 224) | 94.3% [87.9, 97.4] (n = 192) | 5.7% [2.8, 11.2] (n = 192) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 202 | 179 | 43.0% [33.5, 53.1] (n = 179) | 42.6% [33.7, 51.9] (n = 202) | 91.6% [84.3, 95.7] (n = 179) | 11.6% [6.5, 19.7] (n = 173) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 174 | 149 | 43.0% [33.0, 53.5] (n = 149) | 42.0% [32.6, 51.9] (n = 174) | 34.9% [25.0, 46.3] (n = 149) | 8.1% [4.0, 15.5] (n = 149) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 174 | 133 | 42.9% [31.9, 54.6] (n = 133) | 47.1% [37.6, 56.9] (n = 174) | 31.6% [21.9, 43.1] (n = 133) | 4.5% [1.5, 12.5] (n = 133) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 188 | 143 | 42.7% [32.2, 53.8] (n = 143) | 42.0% [32.8, 51.8] (n = 188) | 51.7% [40.4, 62.9] (n = 143) | 11.9% [6.5, 20.8] (n = 143) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 158 | 127 | 42.5% [31.5, 54.3] (n = 127) | 47.5% [37.3, 57.9] (n = 158) | 93.7% [84.9, 97.5] (n = 127) | 29.9% [20.4, 41.6] (n = 127) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 142 | 42.3% [31.5, 53.9] (n = 142) | 50.0% [39.9, 60.1] (n = 180) | 95.1% [87.7, 98.1] (n = 142) | 25.4% [16.8, 36.3] (n = 142) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 158 | 135 | 42.2% [31.5, 53.7] (n = 135) | 43.7% [33.5, 54.4] (n = 158) | 87.4% [77.6, 93.3] (n = 135) | 21.5% [13.6, 32.2] (n = 135) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 131 | 42.0% [31.3, 53.5] (n = 131) | 42.3% [32.7, 52.5] (n = 168) | 97.7% [91.5, 99.4] (n = 131) | 8.5% [3.9, 17.6] (n = 129) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 194 | 162 | 42.0% [32.2, 52.5] (n = 162) | 53.1% [43.6, 62.4] (n = 194) | 13.6% [7.9, 22.5] (n = 162) | 3.1% [1.0, 9.0] (n = 162) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 156 | 129 | 41.9% [31.0, 53.6] (n = 129) | 29.5% [20.7, 40.1] (n = 156) | 25.6% [16.6, 37.3] (n = 129) | 7.0% [3.0, 15.6] (n = 129) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 174 | 146 | 41.8% [31.5, 52.9] (n = 146) | 42.0% [32.4, 52.1] (n = 174) | 88.4% [79.1, 93.8] (n = 146) | 39.7% [29.6, 50.8] (n = 146) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 204 | 163 | 41.7% [32.1, 52.1] (n = 163) | 49.5% [40.3, 58.7] (n = 204) | 21.5% [13.9, 31.6] (n = 163) | 5.5% [2.5, 11.9] (n = 163) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 184 | 144 | 41.7% [31.2, 52.9] (n = 144) | 47.8% [38.2, 57.6] (n = 184) | 100.0% [97.4, 100.0] (n = 144) | 25.0% [16.4, 36.1] (n = 140) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 159 | 40.9% [31.0, 51.6] (n = 159) | 47.9% [38.3, 57.6] (n = 188) | 92.5% [84.5, 96.5] (n = 159) | 26.4% [18.3, 36.5] (n = 159) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 186 | 153 | 40.5% [30.4, 51.6] (n = 153) | 43.5% [34.0, 53.6] (n = 186) | 34.0% [24.4, 45.1] (n = 153) | 6.5% [2.8, 14.4] (n = 153) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 526 | 422 | 40.0% [33.7, 46.7] (n = 422) | 49.6% [44.0, 55.2] (n = 526) | 31.0% [25.2, 37.5] (n = 422) | 8.1% [5.2, 12.4] (n = 422) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 184 | 155 | 40.0% [29.9, 51.0] (n = 155) | 44.6% [35.0, 54.5] (n = 184) | 11.6% [6.2, 20.6] (n = 155) | 2.6% [0.7, 8.9] (n = 155) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 166 | 130 | 40.0% [29.2, 51.9] (n = 130) | 44.0% [34.0, 54.5] (n = 166) | 93.8% [85.2, 97.6] (n = 130) | 37.7% [27.2, 49.5] (n = 130) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 162 | 39.5% [29.8, 50.1] (n = 162) | 51.0% [41.5, 60.5] (n = 196) | 95.1% [88.0, 98.1] (n = 162) | 24.1% [16.4, 33.9] (n = 162) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 184 | 152 | 39.5% [29.6, 50.3] (n = 152) | 41.3% [32.3, 50.9] (n = 184) | 94.7% [87.2, 97.9] (n = 152) | 28.7% [19.9, 39.5] (n = 150) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 186 | 147 | 39.5% [29.2, 50.8] (n = 147) | 45.2% [35.5, 55.2] (n = 186) | 98.6% [92.7, 99.8] (n = 147) | 19.7% [12.3, 30.1] (n = 147) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 168 | 39.3% [29.6, 49.9] (n = 168) | 47.5% [38.3, 56.8] (n = 198) | 94.0% [86.8, 97.4] (n = 168) | 22.0% [14.5, 31.9] (n = 168) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 162 | 135 | 39.3% [29.1, 50.5] (n = 135) | 42.6% [32.9, 52.8] (n = 162) | 97.0% [89.8, 99.2] (n = 135) | 23.0% [15.0, 33.5] (n = 135) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 160 | 130 | 38.5% [27.6, 50.6] (n = 130) | 49.4% [38.8, 60.0] (n = 160) | 41.5% [30.4, 53.7] (n = 130) | 6.2% [2.4, 14.8] (n = 130) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 166 | 132 | 37.9% [27.5, 49.5] (n = 132) | 39.2% [29.5, 49.7] (n = 166) | 32.6% [22.6, 44.4] (n = 132) | 3.8% [1.3, 10.9] (n = 132) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 127 | 37.8% [27.3, 49.5] (n = 127) | 45.3% [35.5, 55.4] (n = 170) | 10.2% [5.0, 19.9] (n = 127) | 1.6% [0.3, 8.4] (n = 127) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 182 | 141 | 37.6% [27.5, 48.9] (n = 141) | 40.7% [31.7, 50.3] (n = 182) | 73.0% [61.4, 82.2] (n = 141) | 10.6% [5.6, 19.3] (n = 141) |  |
| mech_siege_frame | Mech | STRONG | 18 | 180 | 144 | 37.5% [27.6, 48.5] (n = 144) | 42.8% [33.3, 52.8] (n = 180) | 60.4% [49.1, 70.7] (n = 144) | 12.5% [6.8, 21.7] (n = 144) |  |
| mage_chronomancer | Mage | STRONG | 17 | 178 | 147 | 37.4% [27.4, 48.6] (n = 147) | 42.1% [32.6, 52.3] (n = 178) | 95.9% [88.7, 98.6] (n = 147) | 18.4% [11.4, 28.3] (n = 147) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 168 | 142 | 37.3% [27.3, 48.5] (n = 142) | 45.2% [35.1, 55.7] (n = 168) | 29.6% [20.3, 40.9] (n = 142) | 8.5% [3.9, 17.2] (n = 142) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 610 | 509 | 36.9% [31.3, 42.9] (n = 509) | 56.1% [50.8, 61.2] (n = 610) | 100.0% [99.3, 100.0] (n = 509) | 13.5% [9.7, 18.4] (n = 453) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 202 | 176 | 36.9% [28.0, 46.9] (n = 176) | 49.5% [40.4, 58.6] (n = 202) | 30.7% [22.1, 40.9] (n = 176) | 11.9% [6.9, 20.0] (n = 176) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 182 | 147 | 36.7% [26.8, 47.9] (n = 147) | 47.8% [38.3, 57.4] (n = 182) | 85.7% [76.1, 91.9] (n = 147) | 13.6% [7.8, 22.6] (n = 147) |  |
| undead_grave_warden | Undead | STRONG | 18 | 142 | 107 | 36.4% [25.1, 49.6] (n = 107) | 38.7% [28.5, 50.1] (n = 142) | 94.4% [84.8, 98.1] (n = 107) | 18.7% [10.8, 30.3] (n = 107) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 192 | 165 | 36.4% [27.4, 46.4] (n = 165) | 42.2% [33.3, 51.6] (n = 192) | 80.6% [70.8, 87.7] (n = 165) | 30.1% [21.5, 40.2] (n = 163) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 176 | 149 | 36.2% [26.5, 47.2] (n = 149) | 38.1% [28.8, 48.3] (n = 176) | 27.5% [18.7, 38.5] (n = 149) | 6.7% [3.0, 14.2] (n = 149) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 600 | 480 | 35.6% [29.9, 41.7] (n = 480) | 46.0% [40.7, 51.4] (n = 600) | 22.7% [17.9, 28.3] (n = 480) | 6.0% [3.7, 9.8] (n = 480) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 141 | 34.8% [24.7, 46.4] (n = 141) | 47.0% [37.0, 57.3] (n = 168) | 95.7% [88.2, 98.5] (n = 141) | 20.6% [12.8, 31.3] (n = 141) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 192 | 159 | 34.6% [25.2, 45.4] (n = 159) | 44.8% [35.3, 54.6] (n = 192) | 98.7% [93.2, 99.8] (n = 159) | 8.8% [4.6, 16.3] (n = 159) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 156 | 133 | 34.6% [24.7, 46.0] (n = 133) | 45.5% [35.1, 56.3] (n = 156) | 37.6% [26.9, 49.7] (n = 133) | 6.0% [2.4, 14.5] (n = 133) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 152 | 110 | 34.5% [23.7, 47.3] (n = 110) | 47.4% [37.0, 58.0] (n = 152) | 90.0% [79.6, 95.4] (n = 110) | 24.5% [15.4, 36.8] (n = 110) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 164 | 139 | 34.5% [24.6, 46.0] (n = 139) | 42.7% [32.8, 53.2] (n = 164) | 92.8% [84.2, 96.9] (n = 139) | 19.4% [12.1, 29.6] (n = 139) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 220 | 170 | 33.5% [24.4, 44.1] (n = 170) | 43.2% [34.7, 52.0] (n = 220) | 33.5% [24.5, 43.9] (n = 170) | 3.5% [1.2, 9.9] (n = 170) | low |
| undead_revenant | Undead | MODERATE | 19 | 164 | 144 | 33.3% [23.9, 44.3] (n = 144) | 45.1% [35.2, 55.5] (n = 164) | 15.3% [8.7, 25.4] (n = 144) | 6.3% [2.6, 14.1] (n = 144) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 198 | 167 | 32.9% [23.9, 43.5] (n = 167) | 49.0% [39.7, 58.4] (n = 198) | 12.0% [6.6, 20.7] (n = 167) | 3.6% [1.2, 10.0] (n = 167) | low |
| mage_alchemist | Mage | STRONG | 18 | 184 | 156 | 32.1% [22.9, 42.8] (n = 156) | 40.2% [31.2, 50.0] (n = 184) | 94.2% [87.1, 97.5] (n = 156) | 9.0% [4.5, 17.0] (n = 156) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 188 | 157 | 31.8% [23.0, 42.3] (n = 157) | 46.3% [36.7, 56.1] (n = 188) | 96.8% [90.7, 99.0] (n = 157) | 10.8% [6.0, 18.7] (n = 157) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 162 | 134 | 31.3% [21.6, 43.0] (n = 134) | 47.5% [37.2, 58.1] (n = 162) | 41.8% [30.6, 53.9] (n = 134) | 9.7% [4.7, 18.9] (n = 134) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 174 | 152 | 30.3% [21.2, 41.2] (n = 152) | 39.1% [29.6, 49.5] (n = 174) | 32.2% [22.9, 43.3] (n = 152) | 1.3% [0.2, 7.1] (n = 152) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 134 | 29.9% [20.7, 40.9] (n = 134) | 41.0% [31.2, 51.5] (n = 166) | 95.5% [87.6, 98.5] (n = 134) | 18.7% [11.4, 29.1] (n = 134) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 178 | 158 | 29.7% [21.3, 39.8] (n = 158) | 39.3% [30.1, 49.3] (n = 178) | 100.0% [97.6, 100.0] (n = 158) | 12.3% [6.9, 21.0] (n = 154) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 159 | 23.3% [15.4, 33.6] (n = 159) | 40.3% [31.4, 49.9] (n = 196) | 95.6% [88.9, 98.3] (n = 159) | 15.1% [9.0, 24.3] (n = 159) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 178 | 143 | 20.3% [13.1, 30.0] (n = 143) | 35.4% [26.8, 45.0] (n = 178) | 25.9% [17.4, 36.7] (n = 143) | 4.2% [1.6, 10.8] (n = 143) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 161 | 14.3% [8.3, 23.4] (n = 161) | 31.8% [23.4, 41.6] (n = 192) | 100.0% [97.7, 100.0] (n = 161) | 7.3% [3.3, 15.2] (n = 151) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 207 | 65.2% [55.9, 73.5] (n = 207) | 17.9% [12.0, 25.9] (n = 207) |
| awakening | universal | 272 | 61.0% [53.0, 68.5] (n = 272) | 7.4% [4.2, 12.6] (n = 272) |
| battle-hymn | universal | 553 | 58.0% [52.4, 63.5] (n = 553) | 11.0% [8.1, 14.9] (n = 553) |
| beast-feral-rage | Beast | 75 | 69.3% [53.6, 81.5] (n = 75) | 22.7% [12.3, 37.9] (n = 75) |
| beast-pack-call | Beast | 97 | 69.1% [55.6, 80.0] (n = 97) | 14.4% [7.4, 26.3] (n = 97) |
| beast-savage-bite | Beast | 74 | 64.9% [49.2, 77.8] (n = 74) | 12.2% [5.2, 25.8] (n = 74) |
| berserker-draught | universal | 210 | 54.8% [45.4, 63.8] (n = 210) | 9.5% [5.5, 15.9] (n = 210) |
| celestial-divine-blessing | Celestial | 79 | 59.5% [44.0, 73.3] (n = 79) | 22.8% [13.0, 36.8] (n = 79) |
| celestial-last-light | Celestial | 65 | 61.5% [45.0, 75.8] (n = 65) | 23.1% [12.8, 37.9] (n = 65) |
| celestial-purify | Celestial | 90 | 54.4% [40.4, 67.8] (n = 90) | 11.1% [4.8, 23.5] (n = 90) |
| demon-blood-pact | Demon | 90 | 74.4% [60.3, 84.8] (n = 90) | 21.1% [11.8, 34.8] (n = 90) |
| demon-damnation | Demon | 81 | 54.3% [39.4, 68.5] (n = 81) | 19.5% [10.1, 34.2] (n = 77) |
| demon-hex-of-ruin | Demon | 86 | 83.7% [70.0, 91.9] (n = 86) | 31.4% [19.7, 46.1] (n = 86) |
| dragon-dragonfire | Dragon | 71 | 66.2% [50.3, 79.1] (n = 71) | 14.1% [6.2, 29.0] (n = 71) |
| dragon-dragonscale | Dragon | 70 | 61.4% [45.7, 75.1] (n = 70) | 14.3% [6.5, 28.5] (n = 70) |
| dragon-tyrants-roar | Dragon | 100 | 63.0% [49.9, 74.4] (n = 100) | 18.0% [9.9, 30.4] (n = 100) |
| dual-momentum | universal | 572 | 70.3% [64.9, 75.2] (n = 572) | 26.4% [21.6, 31.8] (n = 572) |
| equal-footing | universal | 257 | 37.4% [30.0, 45.4] (n = 257) | 14.5% [9.7, 21.2] (n = 255) |
| eye-of-calm | universal | 517 | 48.9% [43.0, 54.9] (n = 517) | 12.3% [8.9, 16.9] (n = 462) |
| flame-blade | universal | 220 | 67.7% [58.8, 75.5] (n = 220) | 19.1% [13.0, 27.1] (n = 220) |
| focus | universal | 209 | 62.2% [52.9, 70.7] (n = 209) | 14.8% [9.5, 22.5] (n = 209) |
| hex-of-weakness | universal | 212 | 61.8% [52.9, 70.0] (n = 212) | 18.4% [12.4, 26.4] (n = 212) |
| iron-fortress | universal | 211 | 62.1% [52.6, 70.8] (n = 211) | 20.4% [14.0, 28.7] (n = 211) |
| knight-aegis | Knight | 73 | 56.2% [41.2, 70.1] (n = 73) | 12.3% [5.6, 25.0] (n = 73) |
| knight-hold-the-line | Knight | 89 | 71.9% [58.0, 82.6] (n = 89) | 13.8% [6.7, 26.3] (n = 87) |
| knight-rally-banner | Knight | 78 | 70.5% [55.2, 82.3] (n = 78) | 28.2% [16.9, 43.2] (n = 78) |
| lightning-dash | universal | 269 | 63.6% [55.4, 71.0] (n = 269) | 21.9% [16.0, 29.3] (n = 269) |
| mage-arcane-surge | Mage | 102 | 73.5% [60.7, 83.3] (n = 102) | 40.2% [28.5, 53.1] (n = 102) |
| mage-counterspell | Mage | 62 | 56.5% [39.5, 72.0] (n = 62) | 11.3% [4.4, 26.1] (n = 62) |
| mage-transmutation | Mage | 71 | 42.3% [27.6, 58.4] (n = 71) | 11.3% [4.5, 25.6] (n = 71) |
| mech-adaptive-shift | Mech | 79 | 45.6% [30.8, 61.2] (n = 79) | 11.4% [5.0, 23.9] (n = 79) |
| mech-countermeasure | Mech | 100 | 47.0% [34.1, 60.4] (n = 100) | 11.0% [5.1, 22.1] (n = 100) |
| mech-overclock | Mech | 84 | 63.1% [48.2, 75.9] (n = 84) | 16.7% [8.3, 30.6] (n = 84) |
| mirror-curse | universal | 190 | 44.2% [34.8, 54.0] (n = 190) | 14.7% [9.1, 23.0] (n = 190) |
| ninja-assassins-mark | Ninja | 74 | 52.7% [37.7, 67.2] (n = 74) | 16.2% [7.6, 31.1] (n = 74) |
| ninja-shadow-feint | Ninja | 75 | 45.3% [30.6, 60.9] (n = 75) | 29.3% [17.3, 45.2] (n = 75) |
| ninja-smoke-screen | Ninja | 72 | 77.8% [61.9, 88.3] (n = 72) | 23.6% [13.2, 38.6] (n = 72) |
| pirate-broadside | Pirate | 79 | 74.7% [59.9, 85.3] (n = 79) | 16.5% [8.4, 29.8] (n = 79) |
| pirate-plunder | Pirate | 67 | 55.2% [39.2, 70.2] (n = 67) | 22.4% [12.0, 37.9] (n = 67) |
| pirate-victory-rum | Pirate | 55 | 70.9% [52.3, 84.4] (n = 55) | 14.5% [6.2, 30.7] (n = 55) |
| provoke | universal | 553 | 42.9% [37.4, 48.5] (n = 553) | 19.0% [15.0, 23.7] (n = 553) |
| rebound | universal | 541 | 57.7% [52.0, 63.2] (n = 541) | 5.5% [3.4, 8.9] (n = 541) |
| reckless-charge | universal | 238 | 44.5% [36.0, 53.4] (n = 238) | 30.3% [22.9, 38.7] (n = 238) |
| samurai-focused-strike | Samurai | 67 | 68.7% [52.5, 81.3] (n = 67) | 20.9% [10.9, 36.4] (n = 67) |
| samurai-perfect-parry | Samurai | 72 | 66.7% [50.9, 79.4] (n = 72) | 25.0% [14.1, 40.4] (n = 72) |
| samurai-unwavering-blade | Samurai | 75 | 56.0% [40.5, 70.4] (n = 75) | 9.9% [3.8, 23.2] (n = 71) |
| second-wind | universal | 541 | 63.2% [57.6, 68.5] (n = 541) | 16.6% [12.9, 21.2] (n = 541) |
| silencing-seal | universal | 262 | 52.3% [44.0, 60.4] (n = 262) | 12.2% [7.6, 19.0] (n = 254) |
| siphon | universal | 535 | 70.3% [64.8, 75.3] (n = 535) | 28.4% [23.5, 33.9] (n = 535) |
| spell-shield | universal | 214 | 38.3% [29.7, 47.7] (n = 214) | 1.4% [0.4, 5.4] (n = 208) |
| spirit-mind-fog | Spirit | 62 | 53.2% [36.7, 69.1] (n = 62) | 30.6% [17.4, 48.0] (n = 62) |
| spirit-phantom-ward | Spirit | 45 | 68.9% [49.1, 83.5] (n = 45) | 16.3% [6.4, 35.6] (n = 43) |
| spirit-spirit-silence | Spirit | 76 | 52.6% [37.6, 67.2] (n = 76) | 27.8% [16.2, 43.4] (n = 72) |
| time-snare | universal | 185 | 62.7% [52.9, 71.6] (n = 185) | 17.5% [11.2, 26.2] (n = 183) |
| undead-deathless | Undead | 74 | 64.9% [48.8, 78.2] (n = 74) | 13.5% [5.9, 28.0] (n = 74) |
| undead-grave-chill | Undead | 82 | 63.4% [48.2, 76.4] (n = 82) | 24.4% [13.8, 39.3] (n = 82) |
| undead-raise-the-fallen | Undead | 79 | 69.6% [54.6, 81.3] (n = 79) | 12.7% [5.8, 25.4] (n = 79) |
| war-horn | universal | 222 | 58.6% [49.5, 67.1] (n = 222) | 16.7% [11.1, 24.3] (n = 222) |
| weakening-curse | universal | 188 | 63.3% [53.4, 72.2] (n = 188) | 19.1% [12.6, 27.9] (n = 188) |
| winters-grasp | universal | 544 | 67.3% [61.7, 72.4] (n = 544) | 18.4% [14.4, 23.2] (n = 544) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16258 |
| Duels per set | 3: 1075 (26.9%); 4: 1592 (39.8%); 5: 1333 (33.3%) |
| Seat 1 wins the set | 50.1% [49.6, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.1% [49.8, 50.3] (n = 16258) |
| Initial marker holder wins the set | 50.3% [49.8, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.4, 50.8] (n = 16258) |
| Tie-breaks | FINAL_SPEED: 767 (4.7%); NONE: 15286 (94.0%); PRIORITY_MARKER: 205 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3010 | 2570 | 53.4% [50.8, 56.0] (n = 2570) |
| Celestial | 15756 | 4606 | 3709 | 49.4% [47.2, 51.5] (n = 3709) |
| Demon | 8428 | 2488 | 1975 | 47.1% [44.2, 50.1] (n = 1975) |
| Dragon | 16482 | 6068 | 4954 | 54.6% [52.8, 56.5] (n = 4954) |
| Knight | 15800 | 5046 | 4141 | 53.2% [51.3, 55.1] (n = 4141) |
| Mage | 7682 | 2348 | 1840 | 45.4% [42.4, 48.5] (n = 1840) |
| Mech | 7944 | 2850 | 2232 | 48.7% [45.9, 51.6] (n = 2232) |
| Ninja | 8206 | 2902 | 2398 | 45.6% [42.8, 48.5] (n = 2398) |
| Pirate | 7680 | 2564 | 2133 | 47.6% [44.7, 50.6] (n = 2133) |
| Samurai | 8100 | 2952 | 2290 | 46.7% [44.0, 49.5] (n = 2290) |
| Spirit | 7998 | 2626 | 2185 | 48.0% [45.1, 51.0] (n = 2185) |
| Undead | 7694 | 2540 | 2089 | 50.7% [47.8, 53.6] (n = 2089) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 674 | 17.1% [13.6, 21.2] (n = 674) |
| 2+1+1+1 | 1206 | 28.3% [25.2, 31.6] (n = 1206) |
| 2+2+1 | 1566 | 51.1% [48.0, 54.2] (n = 1566) |
| 3+1+1 | 770 | 48.2% [43.6, 52.8] (n = 770) |
| 3+2 | 2792 | 61.5% [59.5, 63.5] (n = 2792) |
| 4+1 | 916 | 63.9% [59.7, 67.9] (n = 916) |
| 5 | 76 | 92.1% [79.2, 97.3] (n = 76) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3642 |
| partnership qualifies | 2186 |
| two factions with two fighters, not partners | 2172 |

| Deck archetype | Set win rate |
|---|---|
| duo | 73.3% [70.5, 75.9] (n = 1604) |
| pair-duo | 52.2% [49.3, 55.1] (n = 1638) |
| quad | 38.5% [35.6, 41.5] (n = 1610) |
| random | 24.5% [22.0, 27.2] (n = 1594) |
| ready | 61.8% [58.8, 64.7] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32516 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11670 | 35.9% | 11278 | 319 | 73 | 50.9% [49.8, 52.0] (n = 11670) |
| tier II | 11568 | 35.6% | 11173 | 395 | 0 | 61.0% [60.0, 62.1] (n = 11568) |
| tier III | 288 | 0.9% | 284 | 4 | 0 | 77.1% [70.5, 82.6] (n = 288) |
| partnership | 8222 | 25.3% | 7941 | 278 | 3 | 63.7% [62.4, 65.0] (n = 8222) |
| pair same-faction | 5590 | 17.2% | 5404 | 186 | 0 | 63.1% [61.5, 64.6] (n = 5590) |
| pair cross-faction | 7868 | 24.2% | 7615 | 235 | 18 | 56.2% [55.0, 57.4] (n = 7868) |
| chain 1-faction | 1478 | 4.5% | 1428 | 50 | 0 | 75.2% [72.3, 78.0] (n = 1478) |
| chain 2-faction | 139 | 0.4% | 137 | 2 | 0 | 74.8% [64.0, 83.3] (n = 139) |
| chain 3-faction | 164 | 0.5% | 157 | 7 | 0 | 60.4% [50.4, 69.5] (n = 164) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 13458 / 1781 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 301 (16.9%); pair same-faction: 1478 (83.0%) |
| Most selected synergies | dragon-roost-ii (2016), dragon-roost-i (1958), knight-guard-i (1729), celestial-host-i (1608), knight-guard-ii (1218), beast-wild-pack-ii (1032), celestial-host-ii (1016), ninja-pack-ii (954) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6174 (19.0%); 1: 11645 (35.8%); 2: 8749 (26.9%); 3: 5948 (18.3%) |
| Duel win rate with 0 synergies | 29.2% [27.8, 30.7] (n = 6174) |
| Duel win rate with 1 synergies | 43.6% [42.6, 44.6] (n = 11645) |
| Duel win rate with 2 synergies | 62.5% [61.3, 63.8] (n = 8749) |
| Duel win rate with 3 synergies | 65.6% [64.0, 67.1] (n = 5948) |
| Applied effects on a fighter | mean 2.89, sd 1.49 |
| Own sources with an applied effect | mean 2.23, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 26.8% [26.2, 27.4] (n = 26342) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 26; magic card: 50; own ability: 26; own magic: 50 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 549 (3.4%); no counter: 5934 (36.5%); one side's counter bonus applied: 9775 (60.1%) |
| The sole counter bonus wins the duel | 78.0% [76.9, 79.2] (n = 9775) |
| Counter cycle | normal: 15800 (97.2%); reversed: 458 (2.8%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.2% [48.8, 49.6] (n = 32516) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 15992) |
| Own magic decided the duel | 21.1% [20.3, 21.9] (n = 15942) |
| Suppressed committed magic | armor-shatter: 6; dual-momentum: 4; equal-footing: 10; hex-of-weakness: 2; mirror-curse: 4; time-snare: 4; weakening-curse: 4; winters-grasp: 33 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 536 | 54.1% [48.2, 59.9] (n = 536) |
| awakening | 560 | 37.1% [31.9, 42.7] (n = 560) |
| battle-hymn | 546 | 45.2% [39.6, 51.0] (n = 546) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 2 | 100.0% [34.2, 100.0] (n = 2) |
| beast-savage-bite | 2 | 100.0% [34.2, 100.0] (n = 2) |
| berserker-draught | 506 | 54.2% [48.3, 59.8] (n = 506) |
| celestial-divine-blessing | 2 | 100.0% [34.2, 100.0] (n = 2) |
| celestial-purify | 2 | 0.0% [0.0, 65.8] (n = 2) |
| demon-blood-pact | 2 | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | 6 | 66.7% [20.8, 93.9] (n = 6) |
| dragon-dragonscale | 4 | 50.0% [9.4, 90.6] (n = 4) |
| dragon-tyrants-roar | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dual-momentum | 2102 | 58.8% [56.2, 61.5] (n = 2102) |
| equal-footing | 540 | 42.0% [36.5, 47.8] (n = 540) |
| eye-of-calm | 524 | 32.4% [27.3, 38.1] (n = 524) |
| flame-blade | 508 | 53.9% [48.1, 59.7] (n = 508) |
| focus | 560 | 48.4% [42.9, 54.0] (n = 560) |
| hex-of-weakness | 530 | 51.7% [45.8, 57.6] (n = 530) |
| iron-fortress | 544 | 56.3% [50.5, 61.8] (n = 544) |
| knight-aegis | 6 | 33.3% [6.1, 79.2] (n = 6) |
| knight-hold-the-line | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | 8 | 100.0% [67.6, 100.0] (n = 8) |
| lightning-dash | 558 | 55.9% [50.3, 61.4] (n = 558) |
| mage-arcane-surge | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mage-counterspell | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mech-adaptive-shift | 10 | 60.0% [23.1, 88.2] (n = 10) |
| mech-countermeasure | 10 | 100.0% [72.2, 100.0] (n = 10) |
| mirror-curse | 510 | 39.2% [33.7, 45.0] (n = 510) |
| ninja-assassins-mark | 6 | 66.7% [20.8, 93.9] (n = 6) |
| ninja-shadow-feint | 10 | 60.0% [23.1, 88.2] (n = 10) |
| ninja-smoke-screen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-broadside | 2 | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-victory-rum | 2 | 0.0% [0.0, 65.8] (n = 2) |
| provoke | 532 | 36.1% [30.7, 41.8] (n = 532) |
| rebound | 522 | 42.0% [36.4, 47.7] (n = 522) |
| reckless-charge | 552 | 40.0% [34.6, 45.7] (n = 552) |
| samurai-focused-strike | 2 | 100.0% [34.2, 100.0] (n = 2) |
| samurai-perfect-parry | 4 | 100.0% [51.0, 100.0] (n = 4) |
| samurai-unwavering-blade | 2 | 100.0% [34.2, 100.0] (n = 2) |
| second-wind | 576 | 56.6% [51.0, 62.0] (n = 576) |
| silencing-seal | 582 | 38.8% [33.5, 44.5] (n = 582) |
| siphon | 488 | 64.8% [58.8, 70.3] (n = 488) |
| spell-shield | 544 | 41.0% [35.5, 46.7] (n = 544) |
| spirit-mind-fog | 6 | 50.0% [16.1, 83.9] (n = 6) |
| spirit-phantom-ward | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spirit-spirit-silence | 2 | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | 482 | 54.6% [48.4, 60.6] (n = 482) |
| undead-deathless | 6 | 100.0% [61.0, 100.0] (n = 6) |
| undead-grave-chill | 8 | 75.0% [30.1, 95.4] (n = 8) |
| undead-raise-the-fallen | 4 | 75.0% [36.5, 94.0] (n = 4) |
| war-horn | 528 | 45.6% [39.9, 51.5] (n = 528) |
| weakening-curse | 446 | 55.2% [48.8, 61.4] (n = 446) |
| winters-grasp | 2074 | 54.1% [51.4, 56.7] (n = 2074) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 425 (2.6%); chaotic-battlefield: 474 (2.9%); cherry-blossom-court: 458 (2.8%); dimensional-rift: 415 (2.6%); dragons-peak: 472 (2.9%); even-ground: 435 (2.7%); fateful-clash: 466 (2.9%); fortress-ruins: 464 (2.9%); gamblers-moon: 477 (2.9%); hailstorm: 450 (2.8%); heavens-gate: 486 (3.0%); heavy-fog: 394 (2.4%); infernal-eclipse: 477 (2.9%); inverted-realm: 460 (2.8%); knights-kingdom: 474 (2.9%); lantern-festival: 509 (3.1%); ley-line-convergence: 469 (2.9%); meteor-shower: 466 (2.9%); mountain-pass: 431 (2.7%); null-field: 445 (2.7%); quicksand: 458 (2.8%); restless-graveyard: 438 (2.7%); sacred-ground: 473 (2.9%); scorching-sun: 409 (2.5%); scrap-foundry: 468 (2.9%); severed-bonds: 426 (2.6%); silent-sanctum: 419 (2.6%); smugglers-cove: 445 (2.7%); starlit-night: 446 (2.7%); tailwind: 460 (2.8%); titans-forge: 446 (2.7%); underdogs-arena: 407 (2.5%); untamed-wilds: 417 (2.6%); war-drums: 420 (2.6%); wild-surge: 485 (3.0%); wind-festival: 494 (3.0%) |
| Chosen by the previous loser | blood-moon: 321; chaotic-battlefield: 340; cherry-blossom-court: 338; dimensional-rift: 319; dragons-peak: 338; even-ground: 329; fateful-clash: 348; fortress-ruins: 346; gamblers-moon: 345; hailstorm: 328; heavens-gate: 358; heavy-fog: 288; infernal-eclipse: 371; inverted-realm: 372; knights-kingdom: 366; lantern-festival: 389; ley-line-convergence: 375; meteor-shower: 348; mountain-pass: 313; null-field: 331; quicksand: 352; restless-graveyard: 328; sacred-ground: 365; scorching-sun: 315; scrap-foundry: 354; severed-bonds: 316; silent-sanctum: 327; smugglers-cove: 317; starlit-night: 346; tailwind: 338; titans-forge: 354; underdogs-arena: 315; untamed-wilds: 291; war-drums: 330; wild-surge: 383; wind-festival: 364 |
| The chooser wins the duel | 48.0% [46.8, 49.1] (n = 12258) |
| The winner of duel 1 wins the set | 67.9% [65.9, 69.9] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.19, sd 0.85; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 47.0% [44.9, 49.1] (n = 4189) | 51.5% [48.5, 54.5] (n = 2182) | mean 4.96, sd 3.86 | 12.7% [10.5, 15.2] (n = 1671) |
| high-risk | 48.9% [46.1, 51.7] (n = 2097) | 53.2% [49.4, 57.0] (n = 1096) | mean 6.10, sd 5.13 | 4.0% [2.4, 6.4] (n = 806) |
| special-mechanic | 48.7% [46.4, 51.0] (n = 3360) | 54.6% [51.3, 57.8] (n = 1769) | mean 4.83, sd 3.68 | 5.1% [3.7, 7.1] (n = 1365) |
| universal-stat | 47.8% [45.2, 50.4] (n = 2612) | 50.7% [46.9, 54.4] (n = 1301) | mean 4.99, sd 3.83 | 41.9% [37.5, 46.4] (n = 986) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 425 | 321 | 50.5% [42.9, 58.0] (n = 321) | 52.9% [42.6, 63.0] (n = 172) | – |
| heavy-fog | universal-stat | 394 | 288 | 45.8% [38.2, 53.7] (n = 288) | 43.1% [31.4, 55.7] (n = 116) | – |
| knights-kingdom | faction | 474 | 366 | 49.5% [42.5, 56.5] (n = 366) | 54.5% [44.3, 64.4] (n = 176) | 82.6% [70.7, 90.3] (n = 109) |
| wind-festival | faction | 494 | 364 | 42.6% [35.7, 49.7] (n = 364) | 51.6% [42.0, 61.1] (n = 188) | 79.3% [61.4, 90.2] (n = 58) |
| chaotic-battlefield | special-mechanic | 474 | 340 | 46.8% [39.6, 54.1] (n = 340) | 54.8% [45.2, 64.0] (n = 199) | – |
| hailstorm | universal-stat | 450 | 328 | 49.1% [41.6, 56.6] (n = 328) | 50.6% [40.0, 61.2] (n = 162) | – |
| tailwind | universal-stat | 460 | 338 | 42.6% [35.5, 50.0] (n = 338) | 50.6% [40.1, 61.1] (n = 160) | – |
| fortress-ruins | universal-stat | 464 | 346 | 53.8% [46.3, 61.0] (n = 346) | 47.7% [38.4, 57.1] (n = 193) | – |
| scorching-sun | universal-stat | 409 | 315 | 43.5% [36.2, 51.0] (n = 315) | 55.9% [45.3, 66.0] (n = 161) | – |
| starlit-night | universal-stat | 446 | 346 | 46.2% [39.0, 53.6] (n = 346) | 52.9% [42.1, 63.3] (n = 157) | – |
| war-drums | universal-stat | 420 | 330 | 50.6% [43.2, 58.0] (n = 330) | 50.0% [40.1, 59.9] (n = 180) | – |
| smugglers-cove | faction | 445 | 317 | 44.8% [37.5, 52.3] (n = 317) | 57.2% [47.2, 66.7] (n = 187) | 79.6% [60.0, 91.0] (n = 49) |
| ley-line-convergence | faction | 469 | 375 | 52.3% [45.2, 59.2] (n = 375) | 41.5% [32.2, 51.4] (n = 200) | 76.3% [58.5, 88.0] (n = 59) |
| cherry-blossom-court | faction | 458 | 338 | 50.0% [42.9, 57.1] (n = 338) | 54.2% [44.2, 63.9] (n = 179) | 75.6% [55.4, 88.5] (n = 45) |
| infernal-eclipse | faction | 477 | 371 | 47.2% [40.3, 54.1] (n = 371) | 49.5% [39.6, 59.4] (n = 190) | 76.4% [58.3, 88.2] (n = 55) |
| restless-graveyard | faction | 438 | 328 | 45.7% [38.6, 53.1] (n = 328) | 57.0% [47.0, 66.4] (n = 172) | 61.4% [41.1, 78.4] (n = 44) |
| untamed-wilds | faction | 417 | 291 | 46.0% [38.3, 54.0] (n = 291) | 53.4% [42.6, 63.9] (n = 148) | 69.2% [53.6, 81.4] (n = 78) |
| heavens-gate | faction | 486 | 358 | 43.6% [36.7, 50.7] (n = 358) | 43.3% [34.5, 52.6] (n = 217) | 57.9% [43.8, 70.8] (n = 95) |
| scrap-foundry | faction | 468 | 354 | 48.6% [41.4, 55.8] (n = 354) | 57.5% [46.9, 67.5] (n = 167) | 73.8% [57.1, 85.7] (n = 65) |
| dragons-peak | faction | 472 | 338 | 46.2% [38.9, 53.6] (n = 338) | 51.2% [40.7, 61.6] (n = 168) | 81.5% [70.5, 89.1] (n = 130) |
| lantern-festival | faction | 509 | 389 | 47.0% [40.4, 53.8] (n = 389) | 51.1% [41.3, 60.8] (n = 190) | 81.3% [64.6, 91.2] (n = 64) |
| inverted-realm | special-mechanic | 460 | 372 | 47.3% [40.4, 54.3] (n = 372) | 54.7% [45.3, 63.7] (n = 214) | – |
| silent-sanctum | special-mechanic | 419 | 327 | 47.4% [40.2, 54.8] (n = 327) | 54.7% [44.0, 65.0] (n = 159) | – |
| null-field | special-mechanic | 445 | 331 | 45.3% [38.1, 52.7] (n = 331) | 53.8% [44.1, 63.2] (n = 199) | – |
| severed-bonds | special-mechanic | 426 | 316 | 49.4% [42.0, 56.8] (n = 316) | 58.6% [47.9, 68.6] (n = 162) | – |
| even-ground | special-mechanic | 435 | 329 | 49.5% [42.2, 56.9] (n = 329) | 53.5% [43.7, 63.1] (n = 185) | – |
| quicksand | special-mechanic | 458 | 352 | 44.6% [37.7, 51.7] (n = 352) | 60.0% [49.4, 69.7] (n = 165) | – |
| sacred-ground | special-mechanic | 473 | 365 | 49.6% [42.6, 56.6] (n = 365) | 59.0% [48.6, 68.6] (n = 173) | – |
| underdogs-arena | special-mechanic | 407 | 315 | 56.5% [48.9, 63.8] (n = 315) | 47.0% [36.6, 57.7] (n = 149) | – |
| mountain-pass | special-mechanic | 431 | 313 | 51.1% [43.4, 58.8] (n = 313) | 48.8% [38.4, 59.3] (n = 164) | – |
| wild-surge | high-risk | 485 | 383 | 55.4% [48.8, 61.7] (n = 383) | 55.3% [46.4, 63.9] (n = 197) | – |
| titans-forge | high-risk | 446 | 354 | 48.0% [41.0, 55.1] (n = 354) | 50.0% [40.1, 59.9] (n = 176) | – |
| fateful-clash | high-risk | 466 | 348 | 50.9% [43.7, 58.0] (n = 348) | 50.6% [40.3, 60.8] (n = 168) | – |
| dimensional-rift | high-risk | 415 | 319 | 44.5% [37.6, 51.6] (n = 319) | 56.2% [46.4, 65.5] (n = 169) | – |
| meteor-shower | high-risk | 466 | 348 | 45.4% [38.7, 52.2] (n = 348) | 47.1% [38.3, 56.1] (n = 189) | – |
| gamblers-moon | high-risk | 477 | 345 | 48.4% [42.2, 54.7] (n = 345) | 59.4% [51.6, 66.8] (n = 197) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.28, sd 5.08; max 76 |
| Loser's power | mean 32.15, sd 4.28 |
| Margin | mean 5.12, sd 4.07; max 41 |
| Final power quantiles (10/25/50/75/90%) | 29 / 31 / 34 / 38 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.7% [50.4, 51.0] (n = 26556) |
| strength MODERATE | 46.9% [45.5, 48.3] (n = 5631) |
| strength STRONG | 43.2% [36.4, 50.3] (n = 317) |
| strength EXCEPTIONAL | 83.3% [56.2, 95.1] (n = 12) |
| stat total 16 | 83.3% [56.2, 95.1] (n = 12) |
| stat total 17 | 22.6% [8.9, 46.6] (n = 31) |
| stat total 18 | 45.5% [38.2, 52.9] (n = 286) |
| stat total 19 | 44.8% [42.6, 47.0] (n = 2757) |
| stat total 20 | 48.9% [46.6, 51.2] (n = 2874) |
| stat total 21 | 51.2% [50.8, 51.6] (n = 23388) |
| stat total 22 | 47.3% [45.1, 49.4] (n = 3168) |
| submitted stance ATTACK | 49.5% [48.7, 50.4] (n = 14532) |
| submitted stance DEFENSE | 55.5% [54.4, 56.5] (n = 10492) |
| submitted stance SPEED | 43.3% [41.9, 44.7] (n = 7492) |
| Own ability decisive (all fighters) | 8.6% [8.2, 9.0] (n = 32490) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| dragon_elder_wyrm | Dragon | STRONG | 17 | 10 | 2 | 100.0% [34.2, 100.0] (n = 2) | 80.0% [37.5, 96.4] (n = 10) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| mage_storm_caller | Mage | STRONG | 18 | 26 | 12 | 100.0% [75.8, 100.0] (n = 12) | 57.7% [33.1, 79.0] (n = 26) | 100.0% [75.8, 100.0] (n = 12) | 66.7% [30.0, 90.3] (n = 12) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [9.4, 90.6] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [50.0, 50.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 100.0% [20.7, 100.0] (n = 1) | 50.0% [49.9, 50.1] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 100.0% [20.7, 100.0] (n = 1) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 38 | 23 | 78.3% [50.7, 92.6] (n = 23) | 57.9% [37.3, 76.0] (n = 38) | 100.0% [85.7, 100.0] (n = 23) | 47.8% [24.8, 71.8] (n = 23) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 112 | 34 | 76.5% [52.7, 90.4] (n = 34) | 50.0% [37.8, 62.2] (n = 112) | 91.2% [71.8, 97.7] (n = 34) | 29.4% [13.3, 53.1] (n = 34) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 6 | 4 | 75.0% [36.5, 94.0] (n = 4) | 83.3% [47.6, 96.5] (n = 6) | 100.0% [51.0, 100.0] (n = 4) | 25.0% [6.0, 63.5] (n = 4) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 122 | 65 | 72.3% [56.5, 84.0] (n = 65) | 56.6% [44.4, 68.0] (n = 122) | 93.8% [80.1, 98.3] (n = 65) | 38.5% [24.8, 54.2] (n = 65) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 1104 | 958 | 68.2% [63.9, 72.1] (n = 958) | 61.1% [57.5, 64.7] (n = 1104) | 94.2% [91.6, 96.0] (n = 958) | 14.2% [11.5, 17.4] (n = 958) | high |
| beast_woolly_mammoth | Beast | STRONG | 18 | 16 | 6 | 66.7% [20.8, 93.9] (n = 6) | 50.0% [21.5, 78.5] (n = 16) | 66.7% [20.8, 93.9] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 122 | 88 | 65.9% [52.3, 77.3] (n = 88) | 53.3% [41.4, 64.8] (n = 122) | 37.5% [24.7, 52.4] (n = 88) | 18.2% [9.7, 31.5] (n = 88) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 444 | 261 | 65.9% [57.8, 73.2] (n = 261) | 55.4% [49.1, 61.5] (n = 444) | 97.3% [93.1, 99.0] (n = 261) | 17.9% [12.4, 25.3] (n = 251) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 370 | 356 | 65.7% [58.6, 72.2] (n = 356) | 47.6% [40.6, 54.6] (n = 370) | 87.6% [82.0, 91.7] (n = 356) | 17.4% [12.7, 23.4] (n = 356) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 398 | 398 | 64.1% [57.5, 70.2] (n = 398) | 51.5% [45.2, 57.8] (n = 398) | 93.5% [89.1, 96.1] (n = 398) | 18.6% [14.0, 24.2] (n = 398) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 102 | 38 | 63.2% [41.2, 80.8] (n = 38) | 53.9% [41.1, 66.2] (n = 102) | 97.4% [86.3, 99.5] (n = 38) | 23.7% [10.5, 45.1] (n = 38) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1092 | 1092 | 60.2% [56.3, 64.0] (n = 1092) | 59.9% [56.1, 63.5] (n = 1092) | 40.5% [36.3, 44.8] (n = 1092) | 10.1% [7.9, 12.8] (n = 1092) | high |
| beast_cave_bear | Beast | WEAK | 21 | 392 | 388 | 60.1% [53.2, 66.5] (n = 388) | 54.8% [48.2, 61.3] (n = 392) | 95.6% [91.8, 97.7] (n = 388) | 13.9% [9.8, 19.4] (n = 388) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 42 | 25 | 60.0% [35.9, 80.1] (n = 25) | 59.5% [39.2, 77.1] (n = 42) | 96.0% [80.9, 99.3] (n = 25) | 28.0% [12.3, 52.0] (n = 25) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 22 | 10 | 60.0% [23.1, 88.2] (n = 10) | 63.6% [35.4, 84.8] (n = 22) | 100.0% [72.2, 100.0] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 414 | 198 | 59.6% [50.2, 68.4] (n = 198) | 62.6% [56.1, 68.6] (n = 414) | 54.5% [45.0, 63.8] (n = 198) | 21.2% [14.6, 29.7] (n = 198) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1048 | 937 | 59.4% [55.1, 63.6] (n = 937) | 62.5% [58.7, 66.2] (n = 1048) | 18.0% [14.9, 21.6] (n = 937) | 7.0% [5.1, 9.6] (n = 937) | high |
| undead_ghoul | Undead | MODERATE | 19 | 106 | 69 | 59.4% [43.6, 73.5] (n = 69) | 45.3% [33.1, 58.1] (n = 106) | 100.0% [94.7, 100.0] (n = 69) | 34.8% [21.6, 50.8] (n = 69) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 444 | 197 | 59.4% [49.9, 68.2] (n = 197) | 57.7% [51.5, 63.6] (n = 444) | 51.3% [41.6, 60.9] (n = 197) | 18.8% [12.6, 27.1] (n = 197) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 124 | 64 | 59.4% [42.9, 74.0] (n = 64) | 62.9% [50.9, 73.5] (n = 124) | 100.0% [94.3, 100.0] (n = 64) | 26.6% [14.9, 42.8] (n = 64) |  |
| mage_star_sage | Mage | MODERATE | 20 | 216 | 150 | 59.3% [48.8, 69.1] (n = 150) | 54.2% [45.4, 62.7] (n = 216) | 46.0% [35.3, 57.0] (n = 150) | 11.3% [6.0, 20.3] (n = 150) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 344 | 341 | 58.9% [51.5, 66.0] (n = 341) | 50.9% [43.7, 58.0] (n = 344) | 52.5% [45.0, 59.9] (n = 341) | 15.0% [10.4, 21.0] (n = 341) |  |
| mech_steam_golem | Mech | WEAK | 21 | 370 | 370 | 58.9% [51.9, 65.6] (n = 370) | 55.1% [48.3, 61.8] (n = 370) | 7.6% [4.6, 12.3] (n = 370) | 1.6% [0.6, 4.7] (n = 370) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 106 | 58 | 58.6% [41.3, 74.0] (n = 58) | 58.5% [45.3, 70.5] (n = 106) | 100.0% [93.8, 100.0] (n = 58) | 8.6% [2.9, 23.1] (n = 58) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1092 | 972 | 58.5% [54.3, 62.6] (n = 972) | 56.0% [52.3, 59.7] (n = 1092) | 32.9% [29.1, 37.0] (n = 972) | 11.4% [9.0, 14.4] (n = 972) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 402 | 364 | 58.2% [51.2, 65.0] (n = 364) | 48.8% [42.3, 55.2] (n = 402) | 42.9% [36.1, 49.8] (n = 364) | 9.3% [6.2, 13.9] (n = 364) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1094 | 986 | 58.2% [54.0, 62.3] (n = 986) | 59.4% [55.6, 63.1] (n = 1094) | 18.7% [15.5, 22.4] (n = 986) | 5.2% [3.6, 7.4] (n = 986) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 114 | 55 | 58.2% [40.4, 74.1] (n = 55) | 57.0% [44.2, 68.9] (n = 114) | 45.5% [28.8, 63.2] (n = 55) | 10.9% [3.8, 27.6] (n = 55) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 114 | 47 | 57.4% [38.7, 74.3] (n = 47) | 52.6% [40.1, 64.8] (n = 114) | 74.5% [54.4, 87.7] (n = 47) | 12.8% [4.9, 29.3] (n = 47) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 160 | 101 | 57.4% [44.0, 69.8] (n = 101) | 50.0% [39.4, 60.6] (n = 160) | 98.0% [89.6, 99.6] (n = 101) | 17.8% [9.7, 30.5] (n = 101) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 348 | 346 | 57.2% [50.0, 64.2] (n = 346) | 49.1% [42.2, 56.1] (n = 348) | 87.3% [81.5, 91.5] (n = 346) | 15.9% [11.4, 21.7] (n = 346) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 146 | 79 | 57.0% [42.1, 70.7] (n = 79) | 56.8% [45.7, 67.4] (n = 146) | 0.0% [0.0, 4.6] (n = 79) | 0.0% [0.0, 4.6] (n = 79) |  |
| beast_wild_boar | Beast | WEAK | 21 | 374 | 370 | 56.8% [49.6, 63.6] (n = 370) | 50.5% [43.7, 57.3] (n = 374) | 13.2% [9.0, 19.1] (n = 370) | 7.8% [4.6, 12.9] (n = 370) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 188 | 111 | 56.8% [43.8, 68.8] (n = 111) | 49.5% [39.6, 59.3] (n = 188) | 78.4% [65.9, 87.2] (n = 111) | 15.3% [8.2, 26.8] (n = 111) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 406 | 373 | 56.6% [49.6, 63.3] (n = 373) | 51.0% [44.4, 57.5] (n = 406) | 43.4% [36.4, 50.7] (n = 373) | 14.2% [10.1, 19.7] (n = 373) |  |
| undead_bone_archer | Undead | WEAK | 21 | 306 | 271 | 56.1% [47.9, 64.0] (n = 271) | 48.4% [40.9, 55.9] (n = 306) | 34.3% [26.9, 42.6] (n = 271) | 11.8% [7.5, 18.2] (n = 271) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 34 | 11 | 54.5% [21.3, 84.2] (n = 11) | 41.2% [22.6, 62.7] (n = 34) | 100.0% [74.1, 100.0] (n = 11) | 36.4% [10.8, 73.0] (n = 11) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 108 | 48 | 54.2% [35.8, 71.4] (n = 48) | 34.3% [23.5, 46.9] (n = 108) | 43.8% [26.8, 62.3] (n = 48) | 20.8% [9.3, 40.4] (n = 48) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 404 | 377 | 54.1% [47.2, 60.8] (n = 377) | 41.3% [35.1, 47.8] (n = 404) | 37.4% [30.8, 44.5] (n = 377) | 17.2% [12.6, 23.2] (n = 377) |  |
| knight_iron_charger | Knight | WEAK | 21 | 356 | 345 | 53.9% [46.8, 60.9] (n = 345) | 50.0% [43.1, 56.9] (n = 356) | 7.5% [4.5, 12.4] (n = 345) | 0.3% [0.1, 1.6] (n = 345) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1026 | 902 | 53.9% [49.5, 58.2] (n = 902) | 57.5% [53.6, 61.4] (n = 1026) | 20.6% [17.1, 24.6] (n = 902) | 4.4% [2.9, 6.7] (n = 902) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 102 | 60 | 53.3% [36.8, 69.2] (n = 60) | 49.0% [36.3, 61.8] (n = 102) | 100.0% [94.0, 100.0] (n = 60) | 21.7% [10.8, 38.6] (n = 60) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 400 | 364 | 53.3% [46.1, 60.4] (n = 364) | 50.0% [43.3, 56.7] (n = 400) | 87.9% [82.4, 91.9] (n = 364) | 20.9% [15.7, 27.2] (n = 364) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 392 | 390 | 53.1% [46.3, 59.7] (n = 390) | 46.9% [40.5, 53.5] (n = 392) | 35.9% [29.5, 42.9] (n = 390) | 5.1% [2.9, 9.0] (n = 390) |  |
| beast_silverback | Beast | MODERATE | 20 | 218 | 153 | 52.9% [42.0, 63.6] (n = 153) | 49.1% [40.0, 58.2] (n = 218) | 31.4% [22.3, 42.1] (n = 153) | 9.8% [5.0, 18.3] (n = 153) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 34 | 17 | 52.9% [25.1, 79.0] (n = 17) | 41.2% [22.6, 62.7] (n = 34) | 11.8% [2.1, 45.0] (n = 17) | 11.8% [2.1, 45.0] (n = 17) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 326 | 299 | 52.8% [45.0, 60.5] (n = 299) | 46.9% [39.6, 54.4] (n = 326) | 20.4% [14.7, 27.5] (n = 299) | 2.7% [1.1, 6.3] (n = 299) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 120 | 74 | 52.7% [38.1, 66.8] (n = 74) | 43.3% [32.1, 55.3] (n = 120) | 54.1% [38.5, 68.9] (n = 74) | 14.9% [6.9, 29.2] (n = 74) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 44 | 23 | 52.2% [27.7, 75.6] (n = 23) | 50.0% [31.5, 68.5] (n = 44) | 43.5% [21.3, 68.7] (n = 23) | 21.7% [7.5, 48.6] (n = 23) |  |
| undead_grave_digger | Undead | WEAK | 21 | 350 | 326 | 52.1% [44.7, 59.5] (n = 326) | 51.1% [44.2, 58.1] (n = 350) | 42.0% [34.8, 49.6] (n = 326) | 15.3% [10.7, 21.4] (n = 326) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 342 | 342 | 51.8% [44.5, 58.9] (n = 342) | 49.7% [42.6, 56.8] (n = 342) | 41.5% [34.4, 49.1] (n = 342) | 12.4% [8.3, 18.1] (n = 340) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 70 | 64 | 51.6% [35.3, 67.5] (n = 64) | 42.9% [28.4, 58.7] (n = 70) | 28.1% [15.6, 45.4] (n = 64) | 1.6% [0.3, 8.3] (n = 64) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 366 | 349 | 51.3% [44.1, 58.4] (n = 349) | 47.3% [40.5, 54.1] (n = 366) | 26.6% [20.7, 33.6] (n = 349) | 6.3% [3.6, 10.8] (n = 349) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 84 | 39 | 51.3% [30.9, 71.2] (n = 39) | 46.4% [32.7, 60.7] (n = 84) | 38.5% [20.7, 60.0] (n = 39) | 5.1% [0.9, 24.1] (n = 39) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 104 | 41 | 51.2% [32.8, 69.3] (n = 41) | 56.7% [43.9, 68.7] (n = 104) | 43.9% [24.9, 64.9] (n = 41) | 19.5% [7.8, 41.0] (n = 41) |  |
| mech_gear_scout | Mech | WEAK | 21 | 340 | 303 | 51.2% [43.3, 59.0] (n = 303) | 50.0% [43.0, 57.0] (n = 340) | 94.7% [89.9, 97.3] (n = 303) | 11.9% [7.8, 17.7] (n = 303) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 382 | 343 | 51.0% [43.7, 58.3] (n = 343) | 46.6% [39.8, 53.5] (n = 382) | 96.5% [92.6, 98.4] (n = 343) | 7.6% [4.6, 12.2] (n = 343) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 208 | 150 | 50.7% [39.6, 61.7] (n = 150) | 43.8% [34.9, 53.0] (n = 208) | 44.7% [34.5, 55.3] (n = 150) | 22.7% [15.0, 32.8] (n = 150) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 374 | 191 | 50.3% [40.7, 59.8] (n = 191) | 49.5% [42.7, 56.3] (n = 374) | 26.7% [18.8, 36.5] (n = 191) | 3.4% [1.1, 9.4] (n = 179) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 502 | 502 | 50.2% [44.3, 56.1] (n = 502) | 49.4% [43.5, 55.4] (n = 502) | 19.1% [14.7, 24.5] (n = 502) | 1.4% [0.5, 3.6] (n = 502) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 364 | 253 | 50.2% [42.1, 58.3] (n = 253) | 47.5% [40.7, 54.4] (n = 364) | 48.6% [40.0, 57.3] (n = 253) | 7.9% [4.5, 13.5] (n = 253) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 362 | 319 | 50.2% [42.7, 57.6] (n = 319) | 50.3% [43.3, 57.2] (n = 362) | 96.2% [92.0, 98.3] (n = 319) | 15.0% [10.6, 21.0] (n = 319) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 116 | 60 | 50.0% [34.2, 65.8] (n = 60) | 46.6% [34.7, 58.8] (n = 116) | 66.7% [48.9, 80.7] (n = 60) | 13.3% [5.7, 28.2] (n = 60) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 8 | 4 | 50.0% [9.4, 90.6] (n = 4) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 118 | 75 | 49.3% [35.1, 63.7] (n = 75) | 44.1% [32.5, 56.3] (n = 118) | 94.7% [82.5, 98.5] (n = 75) | 22.7% [13.3, 36.0] (n = 75) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 404 | 378 | 49.2% [42.4, 56.0] (n = 378) | 45.8% [39.3, 52.4] (n = 404) | 87.0% [81.3, 91.2] (n = 378) | 16.1% [11.8, 21.8] (n = 378) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 112 | 61 | 49.2% [33.1, 65.4] (n = 61) | 50.9% [38.7, 63.0] (n = 112) | 100.0% [94.1, 100.0] (n = 61) | 18.0% [8.9, 33.2] (n = 61) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 428 | 398 | 49.0% [42.3, 55.7] (n = 398) | 52.8% [46.4, 59.1] (n = 428) | 35.7% [29.5, 42.4] (n = 398) | 10.3% [6.9, 15.1] (n = 398) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 382 | 353 | 48.7% [41.6, 55.9] (n = 353) | 51.0% [44.3, 57.7] (n = 382) | 22.9% [17.4, 29.6] (n = 353) | 7.9% [4.8, 12.7] (n = 353) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 548 | 546 | 48.7% [43.0, 54.5] (n = 546) | 44.7% [39.2, 50.4] (n = 548) | 24.2% [19.5, 29.6] (n = 546) | 1.3% [0.5, 3.3] (n = 546) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 508 | 508 | 48.6% [42.7, 54.6] (n = 508) | 45.9% [40.2, 51.7] (n = 508) | 15.4% [11.4, 20.3] (n = 508) | 2.4% [1.1, 5.1] (n = 508) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 356 | 336 | 48.5% [41.4, 55.7] (n = 336) | 44.1% [37.3, 51.1] (n = 356) | 45.2% [37.9, 52.8] (n = 336) | 6.3% [3.6, 10.5] (n = 336) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 158 | 66 | 48.5% [33.0, 64.2] (n = 66) | 48.7% [38.6, 58.9] (n = 158) | 97.0% [84.7, 99.5] (n = 66) | 27.3% [15.1, 44.1] (n = 66) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 410 | 315 | 48.3% [41.0, 55.6] (n = 315) | 46.8% [40.7, 53.1] (n = 410) | 53.0% [45.5, 60.4] (n = 315) | 10.8% [7.0, 16.2] (n = 315) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 370 | 340 | 47.6% [40.4, 55.0] (n = 340) | 41.9% [35.2, 48.9] (n = 370) | 24.7% [18.8, 31.7] (n = 340) | 9.4% [5.9, 14.6] (n = 340) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 376 | 349 | 46.4% [39.4, 53.6] (n = 349) | 43.9% [37.3, 50.7] (n = 376) | 24.1% [18.5, 30.7] (n = 349) | 5.7% [3.2, 9.9] (n = 349) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 226 | 175 | 46.3% [36.4, 56.4] (n = 175) | 52.7% [43.7, 61.4] (n = 226) | 4.6% [1.8, 11.2] (n = 175) | 0.0% [0.0, 2.1] (n = 175) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 102 | 61 | 45.9% [29.9, 62.8] (n = 61) | 44.1% [31.5, 57.6] (n = 102) | 16.4% [7.2, 33.1] (n = 61) | 1.6% [0.3, 8.6] (n = 61) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 362 | 340 | 45.9% [38.7, 53.3] (n = 340) | 45.3% [38.6, 52.2] (n = 362) | 17.9% [13.0, 24.3] (n = 340) | 3.8% [1.8, 7.8] (n = 340) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 602 | 602 | 45.7% [40.4, 51.0] (n = 602) | 48.5% [43.2, 53.8] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | 0.0% [0.0, 0.6] (n = 602) |  |
| mech_logic_core | Mech | MODERATE | 20 | 208 | 103 | 45.6% [33.1, 58.7] (n = 103) | 45.7% [36.6, 55.0] (n = 208) | 55.3% [41.7, 68.2] (n = 103) | 13.6% [6.8, 25.2] (n = 103) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 354 | 354 | 45.5% [38.5, 52.6] (n = 354) | 49.7% [42.8, 56.6] (n = 354) | 34.5% [27.9, 41.7] (n = 354) | 7.3% [4.4, 12.1] (n = 354) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 508 | 506 | 45.5% [39.6, 51.4] (n = 506) | 47.0% [41.3, 52.9] (n = 508) | 0.0% [0.0, 0.8] (n = 506) | 0.0% [0.0, 0.8] (n = 506) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 118 | 75 | 45.3% [30.6, 60.9] (n = 75) | 41.5% [30.1, 53.9] (n = 118) | 94.7% [82.5, 98.5] (n = 75) | 13.3% [5.8, 27.6] (n = 75) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 504 | 504 | 45.0% [39.3, 50.9] (n = 504) | 48.2% [42.6, 53.9] (n = 504) | 0.0% [0.0, 0.8] (n = 504) | 0.0% [0.0, 0.8] (n = 504) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 246 | 185 | 44.9% [35.5, 54.6] (n = 185) | 46.3% [38.0, 54.8] (n = 246) | 28.1% [19.9, 38.1] (n = 185) | 7.6% [3.7, 14.8] (n = 185) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1050 | 951 | 44.7% [40.4, 49.1] (n = 951) | 52.2% [48.3, 56.0] (n = 1050) | 65.9% [61.5, 70.1] (n = 951) | 13.4% [10.7, 16.5] (n = 951) |  |
| beast_den_mother | Beast | MODERATE | 20 | 210 | 153 | 44.4% [34.2, 55.1] (n = 153) | 42.9% [34.1, 52.1] (n = 210) | 34.6% [24.9, 45.8] (n = 153) | 9.9% [5.1, 18.5] (n = 151) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 94 | 36 | 44.4% [26.2, 64.3] (n = 36) | 37.2% [25.5, 50.7] (n = 94) | 36.1% [18.1, 59.2] (n = 36) | 2.8% [0.5, 14.0] (n = 36) |  |
| undead_grave_warden | Undead | STRONG | 18 | 24 | 9 | 44.4% [13.5, 80.3] (n = 9) | 58.3% [31.9, 80.7] (n = 24) | 88.9% [54.6, 98.2] (n = 9) | 22.2% [4.1, 65.7] (n = 9) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1030 | 930 | 44.0% [39.7, 48.3] (n = 930) | 52.0% [48.1, 56.0] (n = 1030) | 11.5% [8.9, 14.7] (n = 930) | 4.6% [3.1, 6.9] (n = 930) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 110 | 60 | 43.3% [27.8, 60.2] (n = 60) | 56.4% [43.7, 68.2] (n = 110) | 35.0% [20.8, 52.5] (n = 60) | 10.0% [3.8, 23.7] (n = 60) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 388 | 366 | 42.9% [36.3, 49.8] (n = 366) | 45.4% [38.9, 51.9] (n = 388) | 41.0% [34.0, 48.4] (n = 366) | 5.5% [3.1, 9.6] (n = 366) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 96 | 42 | 42.9% [24.5, 63.5] (n = 42) | 47.9% [34.5, 61.7] (n = 96) | 38.1% [20.7, 59.1] (n = 42) | 14.3% [5.0, 34.6] (n = 42) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 40 | 14 | 42.9% [15.8, 75.0] (n = 14) | 55.0% [35.2, 73.4] (n = 40) | 100.0% [78.5, 100.0] (n = 14) | 42.9% [15.8, 75.0] (n = 14) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 106 | 35 | 42.9% [24.4, 63.6] (n = 35) | 55.7% [43.5, 67.2] (n = 106) | 97.1% [85.7, 99.5] (n = 35) | 0.0% [0.0, 9.9] (n = 35) |  |
| undead_restless_shade | Undead | WEAK | 21 | 360 | 332 | 42.8% [35.5, 50.3] (n = 332) | 47.5% [40.4, 54.7] (n = 360) | 83.7% [77.4, 88.6] (n = 332) | 13.3% [9.0, 19.1] (n = 332) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1120 | 1001 | 42.8% [38.7, 46.9] (n = 1001) | 56.1% [52.4, 59.6] (n = 1120) | 4.6% [3.1, 6.8] (n = 1001) | 1.0% [0.4, 2.2] (n = 1001) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 390 | 225 | 42.2% [33.9, 51.0] (n = 225) | 48.2% [41.8, 54.7] (n = 390) | 36.0% [27.8, 45.1] (n = 225) | 7.6% [4.1, 13.6] (n = 225) |  |
| mage_ley_walker | Mage | WEAK | 21 | 360 | 328 | 41.8% [34.5, 49.4] (n = 328) | 47.8% [40.9, 54.8] (n = 360) | 8.5% [5.2, 13.8] (n = 328) | 2.4% [1.0, 6.1] (n = 328) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 96 | 91 | 41.8% [29.1, 55.6] (n = 91) | 46.9% [34.2, 60.0] (n = 96) | 93.4% [82.3, 97.7] (n = 91) | 8.8% [3.7, 19.5] (n = 91) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 42 | 12 | 41.7% [15.2, 74.1] (n = 12) | 50.0% [31.6, 68.4] (n = 42) | 75.0% [39.3, 93.3] (n = 12) | 33.3% [10.2, 68.8] (n = 12) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 406 | 406 | 41.6% [35.2, 48.4] (n = 406) | 43.6% [37.2, 50.2] (n = 406) | 3.9% [2.0, 7.6] (n = 406) | 0.7% [0.2, 2.8] (n = 406) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 100 | 41 | 41.5% [23.7, 61.8] (n = 41) | 51.0% [38.2, 63.7] (n = 100) | 97.6% [87.2, 99.6] (n = 41) | 26.8% [13.1, 47.2] (n = 41) |  |
| mech_signal_relay | Mech | WEAK | 21 | 396 | 278 | 41.4% [33.8, 49.4] (n = 278) | 44.2% [37.7, 50.9] (n = 396) | 31.7% [24.6, 39.7] (n = 278) | 10.1% [6.2, 16.0] (n = 278) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 30 | 5 | 40.0% [7.8, 84.0] (n = 5) | 33.3% [15.2, 58.3] (n = 30) | 100.0% [56.6, 100.0] (n = 5) | 40.0% [7.8, 84.0] (n = 5) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 20 | 10 | 40.0% [11.8, 76.9] (n = 10) | 30.0% [10.8, 60.3] (n = 20) | 80.0% [37.5, 96.4] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |  |
| mech_power_converter | Mech | MODERATE | 19 | 66 | 38 | 39.5% [21.3, 61.1] (n = 38) | 43.9% [28.7, 60.4] (n = 66) | 100.0% [90.8, 100.0] (n = 38) | 15.8% [6.0, 35.4] (n = 38) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 94 | 33 | 39.4% [21.3, 60.9] (n = 33) | 42.6% [30.0, 56.1] (n = 94) | 12.1% [3.4, 35.3] (n = 33) | 6.1% [1.1, 27.7] (n = 33) |  |
| demon_night_terror | Demon | MODERATE | 19 | 130 | 61 | 39.3% [25.4, 55.3] (n = 61) | 40.8% [30.4, 52.0] (n = 130) | 32.8% [19.3, 49.8] (n = 61) | 8.2% [2.7, 22.1] (n = 61) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 200 | 142 | 38.7% [28.4, 50.2] (n = 142) | 39.5% [30.9, 48.8] (n = 200) | 34.5% [24.6, 46.0] (n = 142) | 6.3% [2.7, 14.2] (n = 142) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 232 | 122 | 38.5% [27.5, 50.9] (n = 122) | 41.4% [33.2, 50.1] (n = 232) | 34.4% [24.1, 46.5] (n = 122) | 9.8% [4.7, 19.3] (n = 122) |  |
| mage_battle_mage | Mage | WEAK | 21 | 348 | 325 | 38.5% [31.7, 45.7] (n = 325) | 44.5% [37.7, 51.5] (n = 348) | 16.0% [11.1, 22.4] (n = 325) | 3.1% [1.3, 7.0] (n = 325) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 106 | 55 | 38.2% [23.2, 55.9] (n = 55) | 42.5% [30.4, 55.4] (n = 106) | 40.0% [24.1, 58.4] (n = 55) | 0.0% [0.0, 6.5] (n = 55) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 116 | 72 | 37.5% [23.8, 53.5] (n = 72) | 37.9% [26.7, 50.6] (n = 116) | 86.1% [71.4, 93.9] (n = 72) | 37.5% [24.1, 53.2] (n = 72) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 352 | 250 | 37.2% [29.5, 45.6] (n = 250) | 40.9% [34.2, 47.9] (n = 352) | 14.4% [9.2, 21.9] (n = 250) | 3.6% [1.5, 8.2] (n = 250) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 112 | 46 | 37.0% [21.3, 56.0] (n = 46) | 33.0% [22.4, 45.7] (n = 112) | 82.6% [64.7, 92.5] (n = 46) | 4.3% [1.2, 14.5] (n = 46) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 110 | 49 | 36.7% [21.3, 55.5] (n = 49) | 58.2% [45.3, 70.1] (n = 110) | 95.9% [80.1, 99.3] (n = 49) | 14.3% [6.1, 30.0] (n = 49) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 174 | 115 | 36.5% [25.8, 48.8] (n = 115) | 39.1% [29.9, 49.1] (n = 174) | 29.6% [19.4, 42.3] (n = 115) | 3.5% [1.1, 10.3] (n = 115) |  |
| undead_wraith | Undead | MODERATE | 19 | 124 | 47 | 36.2% [20.6, 55.4] (n = 47) | 31.5% [21.5, 43.4] (n = 124) | 55.3% [36.7, 72.6] (n = 47) | 17.0% [6.9, 36.3] (n = 47) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 112 | 64 | 35.9% [22.0, 52.8] (n = 64) | 46.4% [34.2, 59.1] (n = 112) | 95.3% [83.5, 98.8] (n = 64) | 17.2% [8.1, 33.0] (n = 64) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 212 | 117 | 35.9% [25.0, 48.5] (n = 117) | 36.3% [28.0, 45.6] (n = 212) | 0.0% [0.0, 3.2] (n = 117) | 0.0% [0.0, 3.2] (n = 117) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 384 | 353 | 34.8% [28.3, 42.0] (n = 353) | 43.2% [36.9, 49.8] (n = 384) | 4.5% [2.3, 8.7] (n = 353) | 1.1% [0.3, 4.0] (n = 353) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 116 | 41 | 34.1% [17.8, 55.5] (n = 41) | 43.1% [31.2, 55.9] (n = 116) | 0.0% [0.0, 8.6] (n = 41) | 0.0% [0.0, 8.6] (n = 41) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 82 | 41 | 34.1% [17.7, 55.6] (n = 41) | 40.2% [26.8, 55.3] (n = 82) | 61.0% [40.9, 77.9] (n = 41) | 14.6% [5.1, 35.3] (n = 41) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1042 | 904 | 34.1% [30.0, 38.4] (n = 904) | 54.6% [50.6, 58.5] (n = 1042) | 11.2% [8.6, 14.4] (n = 904) | 2.9% [1.7, 4.8] (n = 904) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 140 | 53 | 34.0% [19.3, 52.5] (n = 53) | 39.3% [29.2, 50.4] (n = 140) | 0.0% [0.0, 6.8] (n = 53) | 0.0% [0.0, 6.8] (n = 53) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 8 | 6 | 33.3% [6.1, 79.2] (n = 6) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 22 | 15 | 33.3% [11.4, 66.1] (n = 15) | 40.9% [18.9, 67.3] (n = 22) | 53.3% [23.5, 80.9] (n = 15) | 13.3% [2.4, 49.0] (n = 15) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 392 | 367 | 33.0% [26.8, 39.8] (n = 367) | 42.9% [36.5, 49.5] (n = 392) | 9.8% [6.3, 14.9] (n = 367) | 3.3% [1.5, 7.0] (n = 367) | low |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 116 | 70 | 32.9% [19.9, 49.0] (n = 70) | 48.3% [36.3, 60.4] (n = 116) | 58.6% [42.4, 73.1] (n = 70) | 8.6% [3.0, 22.4] (n = 70) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 104 | 41 | 29.3% [14.7, 49.8] (n = 41) | 30.8% [20.1, 44.0] (n = 104) | 34.1% [17.8, 55.5] (n = 41) | 7.3% [1.9, 24.0] (n = 41) |  |
| mage_alchemist | Mage | STRONG | 18 | 24 | 7 | 28.6% [5.3, 73.9] (n = 7) | 54.2% [29.5, 77.0] (n = 24) | 100.0% [64.6, 100.0] (n = 7) | 28.6% [5.3, 73.9] (n = 7) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 16 | 7 | 28.6% [5.3, 73.9] (n = 7) | 56.3% [27.4, 81.4] (n = 16) | 57.1% [18.5, 88.7] (n = 7) | 0.0% [0.0, 35.4] (n = 7) |  |
| undead_revenant | Undead | MODERATE | 19 | 108 | 43 | 27.9% [14.0, 47.9] (n = 43) | 38.9% [27.4, 51.7] (n = 108) | 25.6% [12.3, 45.8] (n = 43) | 11.6% [3.9, 29.8] (n = 43) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 100 | 51 | 27.5% [14.4, 46.0] (n = 51) | 36.0% [24.4, 49.6] (n = 100) | 49.0% [31.3, 67.0] (n = 51) | 5.9% [2.0, 15.8] (n = 51) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 28 | 11 | 27.3% [7.1, 64.7] (n = 11) | 32.1% [14.5, 57.0] (n = 28) | 63.6% [27.0, 89.2] (n = 11) | 9.1% [1.5, 39.2] (n = 11) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 200 | 126 | 27.0% [17.6, 39.0] (n = 126) | 41.0% [32.1, 50.5] (n = 200) | 89.7% [80.2, 94.9] (n = 126) | 12.7% [6.6, 23.1] (n = 126) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 32 | 8 | 25.0% [4.6, 69.9] (n = 8) | 43.8% [23.1, 66.8] (n = 32) | 25.0% [4.6, 69.9] (n = 8) | 25.0% [4.6, 69.9] (n = 8) |  |
| mech_assimilator | Mech | STRONG | 18 | 16 | 4 | 25.0% [6.0, 63.5] (n = 4) | 43.8% [18.6, 72.6] (n = 16) | 50.0% [9.4, 90.6] (n = 4) | 25.0% [6.0, 63.5] (n = 4) |  |
| mech_siege_frame | Mech | STRONG | 18 | 32 | 16 | 25.0% [7.1, 59.1] (n = 16) | 37.5% [18.5, 61.4] (n = 32) | 37.5% [13.7, 69.4] (n = 16) | 0.0% [0.0, 19.4] (n = 16) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 40 | 17 | 23.5% [6.8, 56.4] (n = 17) | 42.5% [24.2, 63.1] (n = 40) | 82.4% [51.4, 95.4] (n = 17) | 0.0% [0.0, 18.4] (n = 17) |  |
| undead_banshee | Undead | STRONG | 18 | 36 | 13 | 23.1% [6.1, 58.0] (n = 13) | 25.0% [11.1, 47.2] (n = 36) | 100.0% [77.2, 100.0] (n = 13) | 15.4% [2.8, 53.3] (n = 13) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 126 | 52 | 21.2% [10.3, 38.5] (n = 52) | 38.9% [28.1, 50.9] (n = 126) | 100.0% [93.1, 100.0] (n = 52) | 9.6% [3.2, 25.3] (n = 52) |  |
| demon_soul_taker | Demon | STRONG | 18 | 38 | 5 | 20.0% [3.4, 64.1] (n = 5) | 36.8% [19.9, 57.8] (n = 38) | 80.0% [35.9, 96.6] (n = 5) | 0.0% [0.0, 43.4] (n = 5) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 18 | 5 | 20.0% [3.2, 65.6] (n = 5) | 22.2% [6.3, 54.7] (n = 18) | 100.0% [56.6, 100.0] (n = 5) | 20.0% [3.2, 65.6] (n = 5) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 120 | 44 | 18.2% [8.0, 36.2] (n = 44) | 39.2% [28.5, 51.0] (n = 120) | 100.0% [92.0, 100.0] (n = 44) | 6.8% [1.8, 23.0] (n = 44) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 88 | 38 | 15.8% [5.5, 37.4] (n = 38) | 34.1% [22.1, 48.5] (n = 88) | 15.8% [6.1, 35.3] (n = 38) | 7.9% [2.1, 25.6] (n = 38) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 128 | 47 | 8.5% [2.4, 26.3] (n = 47) | 28.9% [19.3, 40.8] (n = 128) | 95.7% [79.4, 99.2] (n = 47) | 0.0% [0.0, 7.6] (n = 47) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 122 | 44 | 4.5% [0.8, 21.8] (n = 44) | 29.5% [20.0, 41.2] (n = 122) | 0.0% [0.0, 8.0] (n = 44) | 0.0% [0.0, 8.0] (n = 44) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 22 | 6 | 0.0% [0.0, 39.0] (n = 6) | 45.5% [21.3, 72.0] (n = 22) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |
| mage_chronomancer | Mage | STRONG | 17 | 8 | 3 | 0.0% [0.0, 56.1] (n = 3) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [43.9, 100.0] (n = 3) | 0.0% [0.0, 56.1] (n = 3) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 12 | 7 | 0.0% [0.0, 35.4] (n = 7) | 25.0% [7.0, 59.6] (n = 12) | 85.7% [46.2, 97.7] (n = 7) | 0.0% [0.0, 35.4] (n = 7) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 6 | 4 | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 39.0] (n = 6) | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 0.0% [0.0, 79.3] (n = 1) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 536 | 54.1% [48.2, 59.9] (n = 536) | 25.0% [20.4, 30.3] (n = 536) |
| awakening | universal | 560 | 37.1% [31.9, 42.7] (n = 560) | 7.5% [5.0, 11.1] (n = 560) |
| battle-hymn | universal | 546 | 45.2% [39.6, 51.0] (n = 546) | 11.2% [8.1, 15.2] (n = 546) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| beast-pack-call | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| beast-savage-bite | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| berserker-draught | universal | 506 | 54.2% [48.3, 59.8] (n = 506) | 16.8% [12.8, 21.7] (n = 506) |
| celestial-divine-blessing | Celestial | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-purify | Celestial | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| demon-blood-pact | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| dragon-dragonfire | Dragon | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| dragon-dragonscale | Dragon | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| dragon-tyrants-roar | Dragon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| dual-momentum | universal | 2102 | 58.8% [56.2, 61.5] (n = 2102) | 26.6% [24.2, 29.2] (n = 2102) |
| equal-footing | universal | 540 | 42.0% [36.5, 47.8] (n = 540) | 18.5% [14.5, 23.4] (n = 540) |
| eye-of-calm | universal | 524 | 32.4% [27.3, 38.1] (n = 524) | 14.1% [10.4, 18.9] (n = 488) |
| flame-blade | universal | 508 | 53.9% [48.1, 59.7] (n = 508) | 28.7% [23.6, 34.4] (n = 508) |
| focus | universal | 560 | 48.4% [42.9, 54.0] (n = 560) | 17.9% [14.0, 22.5] (n = 560) |
| hex-of-weakness | universal | 530 | 51.7% [45.8, 57.6] (n = 530) | 18.3% [14.3, 23.2] (n = 530) |
| iron-fortress | universal | 544 | 56.3% [50.5, 61.8] (n = 544) | 28.9% [23.9, 34.3] (n = 544) |
| knight-aegis | Knight | 6 | 33.3% [6.1, 79.2] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| knight-hold-the-line | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| knight-rally-banner | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 12.5% [2.5, 44.4] (n = 8) |
| lightning-dash | universal | 558 | 55.9% [50.3, 61.4] (n = 558) | 26.2% [21.5, 31.4] (n = 558) |
| mage-arcane-surge | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| mage-counterspell | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| mech-adaptive-shift | Mech | 10 | 60.0% [23.1, 88.2] (n = 10) | 50.0% [19.1, 80.9] (n = 10) |
| mech-countermeasure | Mech | 10 | 100.0% [72.2, 100.0] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |
| mirror-curse | universal | 510 | 39.2% [33.7, 45.0] (n = 510) | 15.5% [11.8, 20.1] (n = 510) |
| ninja-assassins-mark | Ninja | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| ninja-shadow-feint | Ninja | 10 | 60.0% [23.1, 88.2] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |
| ninja-smoke-screen | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-broadside | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | Pirate | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| pirate-victory-rum | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| provoke | universal | 532 | 36.1% [30.7, 41.8] (n = 532) | 23.3% [18.7, 28.6] (n = 532) |
| rebound | universal | 522 | 42.0% [36.4, 47.7] (n = 522) | 16.3% [12.4, 21.1] (n = 522) |
| reckless-charge | universal | 552 | 40.0% [34.6, 45.7] (n = 552) | 24.6% [20.1, 29.9] (n = 552) |
| samurai-focused-strike | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-perfect-parry | Samurai | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| samurai-unwavering-blade | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| second-wind | universal | 576 | 56.6% [51.0, 62.0] (n = 576) | 27.6% [22.9, 32.8] (n = 576) |
| silencing-seal | universal | 582 | 38.8% [33.5, 44.5] (n = 582) | 6.5% [4.3, 9.7] (n = 570) |
| siphon | universal | 488 | 64.8% [58.8, 70.3] (n = 488) | 32.0% [26.5, 38.0] (n = 488) |
| spell-shield | universal | 544 | 41.0% [35.5, 46.7] (n = 544) | 10.8% [7.7, 15.0] (n = 544) |
| spirit-mind-fog | Spirit | 6 | 50.0% [16.1, 83.9] (n = 6) | 50.0% [16.1, 83.9] (n = 6) |
| spirit-phantom-ward | Spirit | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spirit-spirit-silence | Spirit | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | universal | 482 | 54.6% [48.4, 60.6] (n = 482) | 24.5% [19.6, 30.1] (n = 482) |
| undead-deathless | Undead | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| undead-grave-chill | Undead | 8 | 75.0% [30.1, 95.4] (n = 8) | 12.5% [2.5, 44.4] (n = 8) |
| undead-raise-the-fallen | Undead | 4 | 75.0% [36.5, 94.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| war-horn | universal | 528 | 45.6% [39.9, 51.5] (n = 528) | 11.6% [8.3, 15.8] (n = 528) |
| weakening-curse | universal | 446 | 55.2% [48.8, 61.4] (n = 446) | 27.3% [22.0, 33.2] (n = 444) |
| winters-grasp | universal | 2074 | 54.1% [51.4, 56.7] (n = 2074) | 24.0% [21.6, 26.5] (n = 2074) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16060 |
| Duels per set | 3: 1197 (29.9%); 4: 1546 (38.7%); 5: 1257 (31.4%) |
| Seat 1 wins the set | 49.8% [49.3, 50.3] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.6, 50.1] (n = 16060) |
| Initial marker holder wins the set | 50.3% [49.8, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.8% [50.5, 51.0] (n = 16060) |
| Tie-breaks | FINAL_SPEED: 830 (5.2%); NONE: 14992 (93.3%); PRIORITY_MARKER: 238 (1.5%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3136 | 2533 | 56.3% [53.6, 59.0] (n = 2533) |
| Celestial | 15756 | 4840 | 3863 | 45.6% [43.5, 47.6] (n = 3863) |
| Demon | 8428 | 2500 | 2017 | 46.9% [43.9, 50.0] (n = 2017) |
| Dragon | 16482 | 5862 | 4695 | 52.4% [50.6, 54.2] (n = 4695) |
| Knight | 15800 | 4924 | 3975 | 57.7% [55.6, 59.8] (n = 3975) |
| Mage | 7682 | 2316 | 1819 | 42.8% [39.7, 46.1] (n = 1819) |
| Mech | 7944 | 2836 | 2319 | 45.5% [42.7, 48.3] (n = 2319) |
| Ninja | 8206 | 2962 | 2365 | 46.5% [43.7, 49.3] (n = 2365) |
| Pirate | 7680 | 2574 | 2071 | 50.8% [48.1, 53.6] (n = 2071) |
| Samurai | 8100 | 2882 | 2319 | 46.7% [43.9, 49.6] (n = 2319) |
| Spirit | 7998 | 2650 | 2138 | 52.1% [49.3, 54.8] (n = 2138) |
| Undead | 7694 | 2518 | 2006 | 49.5% [46.3, 52.6] (n = 2006) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 94 | 8.5% [3.4, 19.6] (n = 94) |
| 2+1+1+1 | 674 | 18.7% [15.1, 22.9] (n = 674) |
| 2+2+1 | 666 | 27.3% [23.1, 32.0] (n = 666) |
| 3+1+1 | 520 | 31.3% [26.4, 36.8] (n = 520) |
| 3+2 | 2216 | 53.1% [50.6, 55.5] (n = 2216) |
| 4+1 | 1750 | 44.5% [41.6, 47.3] (n = 1750) |
| 5 | 2080 | 75.3% [73.1, 77.5] (n = 2080) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 5118 |
| partnership qualifies | 1880 |
| two factions with two fighters, not partners | 1002 |

| Deck archetype | Set win rate |
|---|---|
| duo | 67.5% [64.6, 70.2] (n = 1604) |
| pair-duo | 60.7% [57.9, 63.6] (n = 1638) |
| quad | 40.5% [37.6, 43.5] (n = 1610) |
| random | 25.3% [22.7, 28.0] (n = 1594) |
| ready | 55.9% [52.8, 58.9] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32120 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6126 | 19.1% | 6022 | 60 | 44 | 39.5% [38.0, 41.1] (n = 6126) |
| tier II | 14715 | 45.8% | 14535 | 180 | 0 | 51.6% [50.8, 52.4] (n = 14715) |
| tier III | 8329 | 25.9% | 8226 | 103 | 0 | 62.8% [61.5, 64.0] (n = 8329) |
| partnership | 7514 | 23.4% | 7423 | 89 | 2 | 54.3% [52.9, 55.7] (n = 7514) |
| pair same-faction | 8742 | 27.2% | 8685 | 44 | 13 | 50.1% [49.6, 50.7] (n = 8742) |
| pair cross-faction | 3377 | 10.5% | 3326 | 44 | 7 | 40.5% [38.4, 42.5] (n = 3377) |
| chain 1-faction | 9912 | 30.9% | 9764 | 148 | 0 | 58.8% [58.1, 59.5] (n = 9912) |
| chain 2-faction | 44 | 0.1% | 44 | 0 | 0 | 61.4% [41.4, 78.1] (n = 44) |
| chain 3-faction | 27 | 0.1% | 27 | 0 | 0 | 44.4% [23.4, 67.7] (n = 27) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 12119 / 9983 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 69 (0.7%); pair same-faction: 9912 (99.3%) |
| Most selected synergies | dragon-roost-ii (2446), celestial-host-ii (2089), knight-guard-ii (2012), dragonflight (1572), heavenly-chorus (1266), wing-and-claw (1264), dragon-roost-iii (1214), beast-wild-pack-ii (1190) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1332 (4.1%); 1: 8424 (26.2%); 2: 16730 (52.1%); 3: 5634 (17.5%) |
| Duel win rate with 0 synergies | 21.0% [18.5, 23.8] (n = 1332) |
| Duel win rate with 1 synergies | 43.6% [42.7, 44.5] (n = 8424) |
| Duel win rate with 2 synergies | 54.1% [53.5, 54.8] (n = 16730) |
| Duel win rate with 3 synergies | 54.1% [52.5, 55.8] (n = 5634) |
| Applied effects on a fighter | mean 3.47, sd 1.63 |
| Own sources with an applied effect | mean 2.58, sd 1.13 |
| Own synergies decided the duel (winner flips without them) | 34.4% [33.9, 34.9] (n = 30788) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 85; magic card: 56; own ability: 85; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 535 (3.3%); no counter: 6051 (37.7%); one side's counter bonus applied: 9474 (59.0%) |
| The sole counter bonus wins the duel | 78.9% [77.8, 80.0] (n = 9474) |
| Counter cycle | normal: 15621 (97.3%); reversed: 439 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 34.7% [34.3, 35.1] (n = 32120) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11136) |
| Own magic decided the duel | 20.2% [19.3, 21.1] (n = 11080) |
| Suppressed committed magic | armor-shatter: 12; awakening: 14; battle-hymn: 8; beast-pack-call: 2; beast-savage-bite: 4; berserker-draught: 8; celestial-divine-blessing: 4; celestial-purify: 2; demon-hex-of-ruin: 4; dragon-dragonfire: 3; dragon-tyrants-roar: 5; dual-momentum: 66; equal-footing: 12; eye-of-calm: 10; flame-blade: 18; focus: 8; hex-of-weakness: 20; iron-fortress: 2; knight-aegis: 2; knight-hold-the-line: 2; knight-rally-banner: 1; lightning-dash: 12; mage-counterspell: 2; mage-transmutation: 2; mech-adaptive-shift: 2; mech-countermeasure: 2; mech-overclock: 4; mirror-curse: 5; pirate-broadside: 1; pirate-victory-rum: 6; provoke: 13; rebound: 4; reckless-charge: 5; samurai-perfect-parry: 2; samurai-unwavering-blade: 8; second-wind: 10; silencing-seal: 4; siphon: 2; spell-shield: 7; spirit-mind-fog: 2; spirit-spirit-silence: 2; time-snare: 12; undead-deathless: 1; undead-grave-chill: 2; undead-raise-the-fallen: 1; war-horn: 8; weakening-curse: 6; winters-grasp: 46 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 312 | 40.1% [33.0, 47.6] (n = 312) |
| awakening | 284 | 33.8% [26.8, 41.6] (n = 284) |
| battle-hymn | 253 | 43.1% [35.0, 51.5] (n = 253) |
| beast-feral-rage | 78 | 80.8% [66.1, 90.0] (n = 78) |
| beast-pack-call | 78 | 89.7% [76.4, 95.9] (n = 78) |
| beast-savage-bite | 59 | 74.6% [57.9, 86.2] (n = 59) |
| berserker-draught | 254 | 41.3% [33.6, 49.6] (n = 254) |
| celestial-divine-blessing | 79 | 67.1% [52.4, 79.1] (n = 79) |
| celestial-last-light | 54 | 68.5% [50.1, 82.5] (n = 54) |
| celestial-purify | 59 | 61.0% [44.0, 75.7] (n = 59) |
| demon-blood-pact | 62 | 75.8% [58.9, 87.3] (n = 62) |
| demon-damnation | 51 | 68.6% [50.2, 82.6] (n = 51) |
| demon-hex-of-ruin | 72 | 70.8% [55.9, 82.3] (n = 72) |
| dragon-dragonfire | 97 | 62.9% [49.3, 74.7] (n = 97) |
| dragon-dragonscale | 110 | 72.7% [60.1, 82.5] (n = 110) |
| dragon-tyrants-roar | 92 | 42.4% [29.8, 56.1] (n = 92) |
| dual-momentum | 1808 | 57.4% [54.6, 60.1] (n = 1808) |
| equal-footing | 292 | 31.8% [25.2, 39.3] (n = 292) |
| eye-of-calm | 274 | 23.0% [16.9, 30.5] (n = 274) |
| flame-blade | 284 | 51.1% [43.3, 58.8] (n = 284) |
| focus | 283 | 43.8% [36.2, 51.7] (n = 283) |
| hex-of-weakness | 261 | 38.3% [30.5, 46.8] (n = 261) |
| iron-fortress | 295 | 48.5% [40.7, 56.3] (n = 295) |
| knight-aegis | 58 | 74.1% [56.5, 86.4] (n = 58) |
| knight-hold-the-line | 39 | 89.7% [69.3, 97.1] (n = 39) |
| knight-rally-banner | 79 | 87.3% [74.6, 94.2] (n = 79) |
| lightning-dash | 276 | 47.1% [39.2, 55.2] (n = 276) |
| mage-arcane-surge | 63 | 92.1% [78.4, 97.4] (n = 63) |
| mage-counterspell | 70 | 78.6% [63.5, 88.6] (n = 70) |
| mage-transmutation | 53 | 47.2% [31.5, 63.4] (n = 53) |
| mech-adaptive-shift | 72 | 38.9% [24.9, 55.0] (n = 72) |
| mech-countermeasure | 86 | 76.7% [63.1, 86.4] (n = 86) |
| mech-overclock | 81 | 64.2% [49.4, 76.7] (n = 81) |
| mirror-curse | 228 | 35.5% [27.5, 44.4] (n = 228) |
| ninja-assassins-mark | 66 | 65.2% [48.5, 78.8] (n = 66) |
| ninja-shadow-feint | 76 | 57.9% [42.9, 71.5] (n = 76) |
| ninja-smoke-screen | 73 | 67.1% [50.9, 80.1] (n = 73) |
| pirate-broadside | 64 | 62.5% [45.9, 76.6] (n = 64) |
| pirate-plunder | 51 | 82.4% [66.0, 91.8] (n = 51) |
| pirate-victory-rum | 58 | 56.9% [39.9, 72.4] (n = 58) |
| provoke | 244 | 32.4% [24.9, 40.9] (n = 244) |
| rebound | 265 | 34.7% [27.7, 42.5] (n = 265) |
| reckless-charge | 257 | 39.3% [31.8, 47.4] (n = 257) |
| samurai-focused-strike | 73 | 54.8% [39.6, 69.1] (n = 73) |
| samurai-perfect-parry | 81 | 75.3% [60.7, 85.8] (n = 81) |
| samurai-unwavering-blade | 77 | 71.4% [56.7, 82.7] (n = 77) |
| second-wind | 290 | 50.3% [42.6, 58.1] (n = 290) |
| silencing-seal | 294 | 37.4% [30.2, 45.3] (n = 294) |
| siphon | 232 | 54.7% [46.1, 63.1] (n = 232) |
| spell-shield | 275 | 30.9% [24.1, 38.7] (n = 275) |
| spirit-mind-fog | 68 | 70.6% [53.8, 83.2] (n = 68) |
| spirit-phantom-ward | 58 | 79.3% [62.7, 89.8] (n = 58) |
| spirit-spirit-silence | 82 | 81.7% [67.7, 90.5] (n = 82) |
| time-snare | 231 | 39.0% [30.6, 48.0] (n = 231) |
| undead-deathless | 72 | 70.8% [56.1, 82.2] (n = 72) |
| undead-grave-chill | 73 | 71.2% [55.4, 83.1] (n = 73) |
| undead-raise-the-fallen | 62 | 64.5% [48.2, 78.1] (n = 62) |
| war-horn | 282 | 34.0% [26.9, 42.0] (n = 282) |
| weakening-curse | 220 | 45.5% [36.8, 54.3] (n = 220) |
| winters-grasp | 916 | 47.2% [43.2, 51.1] (n = 916) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 405 (2.5%); chaotic-battlefield: 500 (3.1%); cherry-blossom-court: 476 (3.0%); dimensional-rift: 422 (2.6%); dragons-peak: 488 (3.0%); even-ground: 447 (2.8%); fateful-clash: 456 (2.8%); fortress-ruins: 483 (3.0%); gamblers-moon: 461 (2.9%); hailstorm: 465 (2.9%); heavens-gate: 472 (2.9%); heavy-fog: 405 (2.5%); infernal-eclipse: 462 (2.9%); inverted-realm: 451 (2.8%); knights-kingdom: 476 (3.0%); lantern-festival: 460 (2.9%); ley-line-convergence: 447 (2.8%); meteor-shower: 479 (3.0%); mountain-pass: 445 (2.8%); null-field: 456 (2.8%); quicksand: 473 (2.9%); restless-graveyard: 437 (2.7%); sacred-ground: 494 (3.1%); scorching-sun: 416 (2.6%); scrap-foundry: 467 (2.9%); severed-bonds: 110 (0.7%); silent-sanctum: 411 (2.6%); smugglers-cove: 448 (2.8%); starlit-night: 396 (2.5%); tailwind: 510 (3.2%); titans-forge: 477 (3.0%); underdogs-arena: 413 (2.6%); untamed-wilds: 418 (2.6%); war-drums: 415 (2.6%); wild-surge: 527 (3.3%); wind-festival: 492 (3.1%) |
| Chosen by the previous loser | blood-moon: 301; chaotic-battlefield: 366; cherry-blossom-court: 356; dimensional-rift: 326; dragons-peak: 354; even-ground: 341; fateful-clash: 338; fortress-ruins: 365; gamblers-moon: 329; hailstorm: 343; heavens-gate: 344; heavy-fog: 299; infernal-eclipse: 356; inverted-realm: 363; knights-kingdom: 368; lantern-festival: 340; ley-line-convergence: 353; meteor-shower: 361; mountain-pass: 327; null-field: 342; quicksand: 367; restless-graveyard: 327; sacred-ground: 386; scorching-sun: 322; scrap-foundry: 353; silent-sanctum: 319; smugglers-cove: 320; starlit-night: 296; tailwind: 388; titans-forge: 385; underdogs-arena: 321; untamed-wilds: 292; war-drums: 325; wild-surge: 425; wind-festival: 362 |
| The chooser wins the duel | 47.3% [46.1, 48.5] (n = 12060) |
| The winner of duel 1 wins the set | 70.6% [68.7, 72.5] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.26, sd 0.98; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 48.1% [46.1, 50.2] (n = 4125) | 48.7% [46.3, 51.1] (n = 3317) | mean 4.94, sd 4.02 | 18.8% [16.2, 21.7] (n = 1467) |
| high-risk | 47.4% [44.7, 50.1] (n = 2164) | 47.1% [44.0, 50.3] (n = 1719) | mean 6.40, sd 5.77 | 8.1% [5.7, 11.4] (n = 682) |
| special-mechanic | 47.8% [45.4, 50.3] (n = 3132) | 49.2% [46.5, 51.8] (n = 2602) | mean 4.94, sd 4.04 | 13.3% [10.8, 16.2] (n = 1160) |
| universal-stat | 45.4% [42.8, 48.0] (n = 2639) | 45.0% [42.2, 48.0] (n = 2151) | mean 5.12, sd 4.21 | 39.3% [35.0, 43.8] (n = 956) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 405 | 301 | 47.8% [40.1, 55.7] (n = 301) | 50.2% [42.2, 58.2] (n = 271) | – |
| heavy-fog | universal-stat | 405 | 299 | 37.5% [30.4, 45.1] (n = 299) | 52.1% [43.3, 60.8] (n = 236) | – |
| knights-kingdom | faction | 476 | 368 | 47.8% [40.9, 54.8] (n = 368) | 49.3% [41.4, 57.3] (n = 288) | 86.1% [74.1, 93.1] (n = 101) |
| wind-festival | faction | 492 | 362 | 50.8% [44.0, 57.6] (n = 362) | 49.8% [42.1, 57.6] (n = 297) | 76.0% [61.4, 86.3] (n = 75) |
| chaotic-battlefield | special-mechanic | 500 | 366 | 48.9% [42.0, 55.9] (n = 366) | 52.1% [44.5, 59.6] (n = 313) | – |
| hailstorm | universal-stat | 465 | 343 | 45.2% [38.2, 52.4] (n = 343) | 37.9% [30.4, 46.1] (n = 277) | – |
| tailwind | universal-stat | 510 | 388 | 48.2% [41.5, 54.9] (n = 388) | 46.6% [38.9, 54.3] (n = 305) | – |
| fortress-ruins | universal-stat | 483 | 365 | 43.6% [36.8, 50.6] (n = 365) | 44.3% [36.8, 52.2] (n = 300) | – |
| scorching-sun | universal-stat | 416 | 322 | 48.4% [41.2, 55.8] (n = 322) | 47.2% [38.8, 55.7] (n = 248) | – |
| starlit-night | universal-stat | 396 | 296 | 46.3% [38.6, 54.2] (n = 296) | 42.7% [34.5, 51.3] (n = 246) | – |
| war-drums | universal-stat | 415 | 325 | 45.5% [38.4, 52.9] (n = 325) | 40.3% [32.5, 48.6] (n = 268) | – |
| smugglers-cove | faction | 448 | 320 | 50.6% [43.1, 58.1] (n = 320) | 49.1% [41.2, 57.1] (n = 275) | 71.9% [54.6, 84.5] (n = 64) |
| ley-line-convergence | faction | 447 | 353 | 43.1% [36.1, 50.3] (n = 353) | 48.3% [40.2, 56.6] (n = 271) | 66.7% [46.4, 82.2] (n = 42) |
| cherry-blossom-court | faction | 476 | 356 | 44.7% [37.7, 51.8] (n = 356) | 42.0% [34.2, 50.1] (n = 286) | 71.7% [54.2, 84.4] (n = 60) |
| infernal-eclipse | faction | 462 | 356 | 53.1% [46.1, 60.0] (n = 356) | 44.2% [36.0, 52.8] (n = 260) | 85.2% [59.1, 95.8] (n = 27) |
| restless-graveyard | faction | 437 | 327 | 46.5% [39.3, 53.8] (n = 327) | 47.5% [39.3, 55.9] (n = 261) | 61.1% [39.5, 79.1] (n = 36) |
| untamed-wilds | faction | 418 | 292 | 44.2% [36.7, 52.0] (n = 292) | 47.5% [39.3, 55.9] (n = 261) | 81.7% [65.1, 91.4] (n = 60) |
| heavens-gate | faction | 472 | 344 | 50.3% [43.1, 57.5] (n = 344) | 45.5% [37.8, 53.5] (n = 292) | 65.0% [51.6, 76.5] (n = 103) |
| scrap-foundry | faction | 467 | 353 | 45.9% [39.0, 52.9] (n = 353) | 48.6% [40.4, 56.9] (n = 257) | 69.0% [53.0, 81.5] (n = 71) |
| dragons-peak | faction | 488 | 354 | 47.5% [40.6, 54.4] (n = 354) | 57.6% [49.7, 65.1] (n = 297) | 77.2% [63.3, 86.9] (n = 114) |
| lantern-festival | faction | 460 | 340 | 52.9% [45.8, 59.9] (n = 340) | 54.4% [46.2, 62.4] (n = 272) | 68.2% [47.3, 83.6] (n = 44) |
| inverted-realm | special-mechanic | 451 | 363 | 47.4% [40.5, 54.3] (n = 363) | 53.1% [45.2, 60.9] (n = 292) | – |
| silent-sanctum | special-mechanic | 411 | 319 | 49.2% [41.9, 56.5] (n = 319) | 47.5% [39.4, 55.8] (n = 265) | – |
| null-field | special-mechanic | 456 | 342 | 45.9% [38.8, 53.2] (n = 342) | 53.1% [45.3, 60.8] (n = 288) | – |
| severed-bonds | special-mechanic | 110 | 0 | – | 51.9% [34.0, 69.3] (n = 54) | – |
| even-ground | special-mechanic | 447 | 341 | 49.6% [42.3, 56.9] (n = 341) | 38.9% [31.3, 47.0] (n = 275) | – |
| quicksand | special-mechanic | 473 | 367 | 43.1% [36.3, 50.1] (n = 367) | 45.6% [37.9, 53.5] (n = 283) | – |
| sacred-ground | special-mechanic | 494 | 386 | 39.6% [33.1, 46.5] (n = 386) | 53.0% [45.4, 60.5] (n = 317) | – |
| underdogs-arena | special-mechanic | 413 | 321 | 61.4% [54.0, 68.3] (n = 321) | 46.2% [38.1, 54.5] (n = 247) | – |
| mountain-pass | special-mechanic | 445 | 327 | 47.7% [40.3, 55.2] (n = 327) | 50.7% [42.6, 58.8] (n = 268) | – |
| wild-surge | high-risk | 527 | 425 | 49.6% [43.4, 55.9] (n = 425) | 42.7% [35.9, 49.8] (n = 335) | – |
| titans-forge | high-risk | 477 | 385 | 46.8% [40.0, 53.6] (n = 385) | 54.0% [45.9, 62.0] (n = 272) | – |
| fateful-clash | high-risk | 456 | 338 | 45.9% [38.7, 53.2] (n = 338) | 45.0% [36.9, 53.4] (n = 271) | – |
| dimensional-rift | high-risk | 422 | 326 | 51.5% [44.8, 58.2] (n = 326) | 54.3% [46.6, 61.9] (n = 243) | – |
| meteor-shower | high-risk | 479 | 361 | 45.4% [39.1, 51.9] (n = 361) | 47.4% [40.0, 55.0] (n = 293) | – |
| gamblers-moon | high-risk | 461 | 329 | 44.7% [38.4, 51.2] (n = 329) | 41.6% [35.2, 48.3] (n = 305) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 39.07, sd 6.10; max 99 |
| Loser's power | mean 33.83, sd 5.09 |
| Margin | mean 5.24, sd 4.45; max 49 |
| Final power quantiles (10/25/50/75/90%) | 30 / 33 / 36 / 40 / 44 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.0% [48.5, 49.6] (n = 19324) |
| strength MODERATE | 50.2% [49.1, 51.3] (n = 9679) |
| strength STRONG | 55.8% [53.1, 58.5] (n = 2249) |
| strength EXCEPTIONAL | 54.8% [50.4, 59.2] (n = 868) |
| stat total 15 | 55.5% [48.2, 62.6] (n = 317) |
| stat total 16 | 54.4% [48.8, 60.0] (n = 551) |
| stat total 17 | 49.1% [42.2, 56.0] (n = 377) |
| stat total 18 | 57.2% [54.2, 60.1] (n = 1872) |
| stat total 19 | 48.1% [46.5, 49.7] (n = 5690) |
| stat total 20 | 53.1% [51.2, 55.0] (n = 3989) |
| stat total 21 | 49.2% [48.6, 49.9] (n = 17307) |
| stat total 22 | 47.1% [44.4, 50.0] (n = 2017) |
| submitted stance ATTACK | 50.6% [49.8, 51.4] (n = 15330) |
| submitted stance DEFENSE | 55.3% [54.1, 56.4] (n = 9714) |
| submitted stance SPEED | 41.6% [40.1, 43.0] (n = 7076) |
| Own ability decisive (all fighters) | 12.0% [11.6, 12.5] (n = 32035) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 48 | 30 | 93.3% [70.2, 98.8] (n = 30) | 87.5% [69.0, 95.7] (n = 48) | 93.3% [70.2, 98.8] (n = 30) | 63.3% [39.5, 82.0] (n = 30) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 102 | 77 | 90.9% [78.4, 96.5] (n = 77) | 62.7% [49.3, 74.5] (n = 102) | 97.4% [86.7, 99.5] (n = 77) | 53.2% [38.7, 67.2] (n = 77) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 70 | 42 | 85.7% [65.4, 95.0] (n = 42) | 62.9% [47.4, 76.1] (n = 70) | 100.0% [91.6, 100.0] (n = 42) | 31.0% [16.3, 50.7] (n = 42) |  |
| mage_storm_caller | Mage | STRONG | 18 | 88 | 68 | 85.3% [71.0, 93.2] (n = 68) | 56.8% [42.9, 69.7] (n = 88) | 97.1% [85.1, 99.5] (n = 68) | 58.8% [43.6, 72.5] (n = 68) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 80.6% [56.1, 93.2] (n = 31) | 82.1% [65.7, 91.7] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 51.6% [29.5, 73.2] (n = 31) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 26 | 76.9% [49.7, 91.8] (n = 26) | 66.0% [47.7, 80.5] (n = 50) | 100.0% [87.1, 100.0] (n = 26) | 61.5% [35.5, 82.3] (n = 26) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 510 | 388 | 76.8% [70.7, 82.0] (n = 388) | 62.0% [56.1, 67.5] (n = 510) | 91.5% [86.8, 94.6] (n = 388) | 18.9% [14.1, 24.8] (n = 386) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 30 | 76.7% [52.6, 90.7] (n = 30) | 65.2% [44.9, 81.2] (n = 46) | 93.3% [70.2, 98.8] (n = 30) | 60.0% [37.3, 79.1] (n = 30) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 242 | 187 | 76.5% [67.2, 83.8] (n = 187) | 67.4% [58.8, 74.9] (n = 242) | 93.6% [87.1, 96.9] (n = 187) | 31.0% [22.8, 40.7] (n = 187) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 106 | 98 | 75.5% [61.9, 85.4] (n = 98) | 69.8% [56.8, 80.3] (n = 106) | 71.4% [57.6, 82.2] (n = 98) | 12.2% [5.7, 24.2] (n = 98) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 336 | 293 | 73.4% [65.9, 79.7] (n = 293) | 55.1% [47.7, 62.2] (n = 336) | 46.4% [38.5, 54.5] (n = 293) | 33.3% [26.2, 41.3] (n = 291) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 140 | 105 | 72.4% [59.6, 82.3] (n = 105) | 57.9% [46.3, 68.6] (n = 140) | 87.6% [76.3, 94.0] (n = 105) | 31.4% [21.0, 44.1] (n = 105) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 276 | 230 | 71.7% [63.1, 79.0] (n = 230) | 49.6% [41.6, 57.7] (n = 276) | 92.2% [85.8, 95.8] (n = 230) | 19.1% [13.2, 26.9] (n = 230) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 62 | 35 | 71.4% [48.1, 87.1] (n = 35) | 71.0% [53.4, 83.9] (n = 62) | 100.0% [90.1, 100.0] (n = 35) | 40.0% [21.9, 61.3] (n = 35) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 76 | 50 | 70.0% [51.4, 83.7] (n = 50) | 65.8% [50.8, 78.1] (n = 76) | 90.0% [73.5, 96.7] (n = 50) | 24.0% [12.0, 42.1] (n = 50) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 56 | 40 | 70.0% [48.2, 85.4] (n = 40) | 50.0% [32.6, 67.4] (n = 56) | 90.0% [69.9, 97.2] (n = 40) | 52.5% [32.3, 71.9] (n = 40) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 138 | 119 | 69.7% [57.5, 79.7] (n = 119) | 55.8% [44.7, 66.4] (n = 138) | 91.6% [82.0, 96.3] (n = 119) | 20.5% [12.0, 32.9] (n = 117) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 514 | 362 | 69.1% [62.5, 74.9] (n = 362) | 54.9% [49.3, 60.3] (n = 514) | 62.2% [55.2, 68.6] (n = 362) | 27.1% [21.4, 33.6] (n = 362) | high |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 44 | 32 | 68.8% [46.2, 84.9] (n = 32) | 79.5% [61.5, 90.5] (n = 44) | 84.4% [62.0, 94.7] (n = 32) | 53.1% [32.5, 72.8] (n = 32) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 324 | 277 | 68.2% [60.2, 75.3] (n = 277) | 56.2% [48.7, 63.4] (n = 324) | 49.5% [41.4, 57.5] (n = 277) | 13.0% [8.5, 19.3] (n = 277) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 282 | 177 | 67.2% [57.2, 75.9] (n = 177) | 59.9% [52.0, 67.4] (n = 282) | 65.5% [55.4, 74.4] (n = 177) | 16.9% [11.0, 25.2] (n = 177) | high |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 21 | 66.7% [39.0, 86.2] (n = 21) | 50.0% [31.4, 68.6] (n = 46) | 100.0% [84.5, 100.0] (n = 21) | 47.6% [23.6, 72.8] (n = 21) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 170 | 106 | 66.0% [52.8, 77.2] (n = 106) | 57.6% [47.3, 67.4] (n = 170) | 67.0% [53.6, 78.1] (n = 106) | 18.9% [10.7, 31.0] (n = 106) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 282 | 255 | 65.9% [57.4, 73.4] (n = 255) | 56.0% [48.0, 63.7] (n = 282) | 67.5% [59.0, 74.9] (n = 255) | 22.0% [15.5, 30.1] (n = 255) | high |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 374 | 263 | 65.4% [57.4, 72.6] (n = 263) | 52.7% [45.8, 59.5] (n = 374) | 99.2% [95.8, 99.9] (n = 263) | 33.5% [26.5, 41.2] (n = 263) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 292 | 259 | 65.3% [57.1, 72.6] (n = 259) | 51.0% [43.5, 58.5] (n = 292) | 95.8% [90.9, 98.1] (n = 259) | 15.8% [10.6, 22.9] (n = 259) | high |
| demon_soul_taker | Demon | STRONG | 18 | 94 | 66 | 65.2% [48.5, 78.8] (n = 66) | 66.0% [52.4, 77.3] (n = 94) | 93.9% [80.4, 98.3] (n = 66) | 24.2% [12.8, 41.0] (n = 66) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 868 | 733 | 64.7% [59.8, 69.2] (n = 733) | 53.8% [49.5, 58.1] (n = 868) | 95.5% [92.7, 97.3] (n = 733) | 15.0% [11.9, 18.8] (n = 733) | high |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 42 | 64.3% [44.5, 80.2] (n = 42) | 48.5% [32.9, 64.3] (n = 66) | 95.2% [77.3, 99.2] (n = 42) | 42.9% [25.4, 62.4] (n = 42) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 126 | 100 | 64.0% [50.4, 75.6] (n = 100) | 44.4% [32.8, 56.7] (n = 126) | 94.0% [83.8, 97.9] (n = 100) | 29.0% [18.6, 42.2] (n = 100) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 94 | 72 | 63.9% [47.9, 77.3] (n = 72) | 55.3% [41.5, 68.3] (n = 94) | 37.5% [24.1, 53.2] (n = 72) | 25.0% [13.8, 41.0] (n = 72) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 108 | 85 | 63.5% [48.9, 76.0] (n = 85) | 58.3% [45.7, 70.0] (n = 108) | 100.0% [95.7, 100.0] (n = 85) | 23.5% [13.6, 37.5] (n = 85) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 846 | 723 | 63.3% [58.5, 68.0] (n = 723) | 59.0% [54.6, 63.2] (n = 846) | 15.8% [12.4, 19.9] (n = 723) | 4.7% [3.0, 7.3] (n = 723) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 136 | 118 | 62.7% [50.7, 73.3] (n = 118) | 42.6% [32.6, 53.4] (n = 136) | 93.2% [83.8, 97.3] (n = 118) | 29.7% [19.8, 41.8] (n = 118) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 258 | 226 | 61.9% [53.0, 70.1] (n = 226) | 50.8% [42.5, 59.0] (n = 258) | 87.6% [80.5, 92.4] (n = 226) | 19.5% [13.4, 27.5] (n = 226) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 64 | 45 | 60.0% [39.8, 77.3] (n = 45) | 53.1% [36.9, 68.7] (n = 64) | 91.1% [72.7, 97.5] (n = 45) | 17.8% [7.7, 36.0] (n = 45) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 146 | 95 | 60.0% [46.2, 72.4] (n = 95) | 50.7% [39.8, 61.5] (n = 146) | 93.7% [83.0, 97.8] (n = 95) | 24.7% [14.8, 38.3] (n = 93) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 198 | 160 | 60.0% [49.5, 69.7] (n = 160) | 47.0% [37.7, 56.5] (n = 198) | 45.0% [35.0, 55.5] (n = 160) | 31.0% [22.0, 41.7] (n = 158) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 258 | 154 | 59.7% [48.8, 69.8] (n = 154) | 50.8% [42.6, 58.9] (n = 258) | 100.0% [97.6, 100.0] (n = 154) | 30.1% [20.8, 41.6] (n = 136) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 144 | 131 | 59.5% [47.9, 70.2] (n = 131) | 51.4% [40.2, 62.4] (n = 144) | 95.4% [87.4, 98.4] (n = 131) | 29.8% [20.5, 41.1] (n = 131) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 774 | 668 | 59.0% [53.8, 63.9] (n = 668) | 61.2% [56.8, 65.5] (n = 774) | 10.8% [7.8, 14.7] (n = 668) | 2.8% [1.5, 5.2] (n = 668) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 152 | 117 | 59.0% [46.3, 70.5] (n = 117) | 59.2% [48.1, 69.4] (n = 152) | 95.7% [87.7, 98.6] (n = 117) | 17.1% [9.7, 28.3] (n = 117) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 34 | 58.8% [37.3, 77.4] (n = 34) | 43.8% [29.0, 59.6] (n = 64) | 94.1% [73.0, 99.0] (n = 34) | 35.3% [18.2, 57.2] (n = 34) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 108 | 82 | 58.5% [43.4, 72.2] (n = 82) | 55.6% [42.4, 68.0] (n = 108) | 100.0% [95.5, 100.0] (n = 82) | 45.0% [30.7, 60.2] (n = 80) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 176 | 135 | 58.5% [47.3, 68.9] (n = 135) | 55.1% [45.5, 64.3] (n = 176) | 94.1% [86.4, 97.5] (n = 135) | 31.1% [21.8, 42.2] (n = 135) |  |
| beast_cave_bear | Beast | WEAK | 21 | 312 | 278 | 58.3% [50.1, 66.0] (n = 278) | 53.5% [46.0, 60.9] (n = 312) | 99.6% [98.0, 99.9] (n = 278) | 21.6% [15.7, 29.0] (n = 278) |  |
| knight_iron_charger | Knight | WEAK | 21 | 282 | 248 | 58.1% [49.6, 66.1] (n = 248) | 61.3% [53.5, 68.6] (n = 282) | 2.4% [0.8, 6.9] (n = 248) | 0.0% [0.0, 1.5] (n = 248) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 78 | 64 | 57.8% [40.4, 73.5] (n = 64) | 53.8% [39.3, 67.7] (n = 78) | 87.5% [71.8, 95.1] (n = 64) | 25.0% [13.5, 41.5] (n = 64) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 136 | 111 | 57.7% [45.3, 69.1] (n = 111) | 52.9% [41.7, 63.8] (n = 136) | 95.5% [87.2, 98.5] (n = 111) | 24.3% [15.4, 36.2] (n = 111) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 86 | 47 | 57.4% [38.5, 74.4] (n = 47) | 52.3% [38.3, 66.0] (n = 86) | 95.7% [79.4, 99.2] (n = 47) | 36.2% [20.2, 55.9] (n = 47) |  |
| beast_wild_boar | Beast | WEAK | 21 | 326 | 298 | 57.4% [49.5, 64.9] (n = 298) | 55.5% [48.0, 62.8] (n = 326) | 12.1% [7.9, 18.1] (n = 298) | 3.0% [1.3, 7.0] (n = 298) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 220 | 173 | 57.2% [47.0, 66.9] (n = 173) | 52.7% [43.7, 61.6] (n = 220) | 73.4% [63.4, 81.5] (n = 173) | 20.2% [13.3, 29.6] (n = 173) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 306 | 250 | 57.2% [48.7, 65.3] (n = 250) | 44.8% [37.3, 52.4] (n = 306) | 97.6% [93.2, 99.2] (n = 250) | 14.0% [9.1, 21.0] (n = 250) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 64 | 39 | 56.4% [35.8, 75.0] (n = 39) | 54.7% [38.1, 70.3] (n = 64) | 89.7% [69.3, 97.1] (n = 39) | 35.9% [19.1, 57.0] (n = 39) |  |
| undead_grave_digger | Undead | WEAK | 21 | 270 | 235 | 56.2% [47.4, 64.5] (n = 235) | 56.3% [48.3, 64.0] (n = 270) | 28.1% [21.1, 36.4] (n = 235) | 10.6% [6.5, 16.9] (n = 235) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 820 | 657 | 56.2% [50.9, 61.3] (n = 657) | 47.0% [42.6, 51.4] (n = 820) | 26.8% [22.4, 31.7] (n = 657) | 9.4% [6.8, 12.9] (n = 657) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 64 | 50 | 56.0% [37.2, 73.2] (n = 50) | 57.8% [41.6, 72.5] (n = 64) | 92.0% [75.0, 97.8] (n = 50) | 16.0% [6.8, 33.2] (n = 50) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 332 | 275 | 56.0% [47.7, 64.0] (n = 275) | 48.2% [41.1, 55.3] (n = 332) | 88.4% [82.0, 92.7] (n = 275) | 21.5% [15.6, 28.7] (n = 275) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 180 | 143 | 55.9% [44.8, 66.5] (n = 143) | 45.0% [35.5, 54.9] (n = 180) | 88.8% [79.4, 94.2] (n = 143) | 25.9% [17.3, 36.8] (n = 143) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 170 | 136 | 55.9% [45.0, 66.2] (n = 136) | 47.1% [37.3, 57.1] (n = 170) | 62.5% [50.8, 72.9] (n = 136) | 15.4% [8.9, 25.5] (n = 136) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 140 | 104 | 55.8% [42.6, 68.2] (n = 104) | 53.6% [42.6, 64.2] (n = 140) | 78.8% [65.9, 87.8] (n = 104) | 18.3% [10.5, 29.9] (n = 104) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 842 | 702 | 55.7% [50.8, 60.5] (n = 702) | 57.1% [52.7, 61.4] (n = 842) | 24.1% [19.9, 28.9] (n = 702) | 7.7% [5.4, 10.9] (n = 702) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 140 | 97 | 55.7% [42.0, 68.6] (n = 97) | 38.6% [28.3, 49.9] (n = 140) | 77.3% [63.8, 86.8] (n = 97) | 33.0% [21.3, 47.2] (n = 91) |  |
| mech_signal_relay | Mech | WEAK | 21 | 326 | 272 | 55.5% [47.4, 63.4] (n = 272) | 43.3% [36.0, 50.8] (n = 326) | 65.1% [56.6, 72.7] (n = 272) | 18.0% [12.6, 25.1] (n = 272) |  |
| mech_steam_golem | Mech | WEAK | 21 | 296 | 278 | 55.4% [47.3, 63.2] (n = 278) | 45.3% [37.8, 52.9] (n = 296) | 6.8% [3.7, 12.2] (n = 278) | 0.0% [0.0, 1.4] (n = 278) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 70 | 40 | 55.0% [34.9, 73.6] (n = 40) | 54.3% [39.1, 68.7] (n = 70) | 97.5% [87.3, 99.5] (n = 40) | 40.0% [22.4, 60.6] (n = 40) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 106 | 66 | 54.5% [38.3, 69.8] (n = 66) | 66.0% [52.9, 77.1] (n = 106) | 80.3% [64.2, 90.3] (n = 66) | 21.2% [11.0, 37.1] (n = 66) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 354 | 308 | 54.5% [46.9, 62.0] (n = 308) | 49.7% [42.8, 56.7] (n = 354) | 93.2% [88.1, 96.2] (n = 308) | 22.1% [16.5, 28.9] (n = 308) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 298 | 239 | 54.4% [45.6, 62.9] (n = 239) | 54.7% [46.8, 62.3] (n = 298) | 21.8% [15.3, 29.9] (n = 239) | 5.0% [2.4, 10.2] (n = 239) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 80 | 57 | 54.4% [37.5, 70.3] (n = 57) | 53.8% [39.2, 67.7] (n = 80) | 100.0% [93.7, 100.0] (n = 57) | 32.7% [18.8, 50.5] (n = 55) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 90 | 57 | 54.4% [37.8, 70.1] (n = 57) | 55.6% [42.8, 67.6] (n = 90) | 96.5% [88.3, 99.0] (n = 57) | 35.1% [20.9, 52.6] (n = 57) |  |
| undead_grave_warden | Undead | STRONG | 18 | 74 | 46 | 54.3% [35.4, 72.1] (n = 46) | 58.1% [42.4, 72.3] (n = 74) | 71.7% [51.6, 85.8] (n = 46) | 28.3% [15.0, 46.9] (n = 46) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 160 | 124 | 54.0% [41.9, 65.7] (n = 124) | 53.8% [43.3, 63.9] (n = 160) | 65.3% [53.0, 75.9] (n = 124) | 17.7% [10.4, 28.7] (n = 124) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 90 | 65 | 53.8% [37.5, 69.4] (n = 65) | 48.9% [35.2, 62.7] (n = 90) | 90.8% [76.1, 96.8] (n = 65) | 29.2% [16.7, 46.0] (n = 65) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 272 | 236 | 53.8% [45.4, 62.0] (n = 236) | 46.3% [38.8, 54.0] (n = 272) | 17.4% [11.6, 25.2] (n = 236) | 2.5% [0.9, 6.6] (n = 236) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 253 | 53.8% [45.4, 61.9] (n = 253) | 49.0% [41.7, 56.4] (n = 306) | 24.9% [18.2, 33.1] (n = 253) | 9.1% [5.3, 15.1] (n = 253) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 82 | 67 | 53.7% [38.1, 68.7] (n = 67) | 56.1% [41.4, 69.8] (n = 82) | 95.5% [84.3, 98.8] (n = 67) | 32.8% [19.8, 49.2] (n = 67) |  |
| undead_banshee | Undead | STRONG | 18 | 102 | 69 | 53.6% [37.7, 68.8] (n = 69) | 44.1% [31.5, 57.6] (n = 102) | 94.2% [81.2, 98.4] (n = 69) | 33.3% [20.2, 49.7] (n = 69) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 196 | 164 | 53.0% [42.8, 63.1] (n = 164) | 43.9% [34.6, 53.5] (n = 196) | 20.7% [13.4, 30.7] (n = 164) | 9.8% [5.0, 18.1] (n = 164) |  |
| undead_ghoul | Undead | MODERATE | 19 | 150 | 134 | 53.0% [41.7, 64.0] (n = 134) | 43.3% [33.0, 54.2] (n = 150) | 99.3% [95.9, 99.9] (n = 134) | 27.6% [18.4, 39.2] (n = 134) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 308 | 282 | 52.8% [44.9, 60.7] (n = 282) | 47.4% [40.1, 54.8] (n = 308) | 45.4% [37.4, 53.6] (n = 282) | 10.6% [6.6, 16.7] (n = 282) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 872 | 774 | 51.9% [47.2, 56.6] (n = 774) | 50.9% [46.6, 55.2] (n = 872) | 36.2% [31.5, 41.1] (n = 774) | 6.2% [4.2, 9.0] (n = 774) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 406 | 361 | 51.2% [44.2, 58.2] (n = 361) | 48.0% [41.5, 54.6] (n = 406) | 25.8% [19.9, 32.6] (n = 361) | 1.7% [0.6, 4.8] (n = 361) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 126 | 88 | 51.1% [37.3, 64.8] (n = 88) | 54.8% [42.6, 66.3] (n = 126) | 46.6% [33.2, 60.5] (n = 88) | 15.9% [7.9, 29.4] (n = 88) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 100 | 63 | 50.8% [34.0, 67.4] (n = 63) | 42.0% [30.3, 54.6] (n = 100) | 96.8% [84.0, 99.4] (n = 63) | 30.2% [17.3, 47.1] (n = 63) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 140 | 93 | 50.5% [37.1, 63.9] (n = 93) | 47.9% [36.6, 59.3] (n = 140) | 93.5% [82.7, 97.8] (n = 93) | 15.1% [7.7, 27.4] (n = 93) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 370 | 319 | 50.5% [43.1, 57.9] (n = 319) | 46.8% [40.0, 53.7] (n = 370) | 0.0% [0.0, 1.2] (n = 319) | 0.0% [0.0, 1.2] (n = 319) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 142 | 119 | 50.4% [38.4, 62.4] (n = 119) | 47.9% [37.0, 59.0] (n = 142) | 26.9% [16.9, 39.9] (n = 119) | 12.6% [6.5, 22.9] (n = 119) |  |
| mage_star_sage | Mage | MODERATE | 20 | 190 | 151 | 50.3% [39.7, 60.9] (n = 151) | 46.8% [37.6, 56.3] (n = 190) | 49.0% [38.4, 59.7] (n = 151) | 15.2% [8.9, 24.9] (n = 151) |  |
| mage_chronomancer | Mage | STRONG | 17 | 62 | 40 | 50.0% [31.3, 68.7] (n = 40) | 45.2% [30.6, 60.6] (n = 62) | 90.0% [70.0, 97.2] (n = 40) | 37.5% [21.2, 57.2] (n = 40) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 200 | 180 | 50.0% [40.3, 59.7] (n = 180) | 55.5% [46.1, 64.5] (n = 200) | 1.7% [0.4, 6.2] (n = 180) | 0.6% [0.1, 3.1] (n = 180) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 117 | 49.6% [37.5, 61.7] (n = 117) | 46.2% [36.0, 56.8] (n = 158) | 53.0% [40.7, 64.9] (n = 117) | 14.5% [8.0, 25.0] (n = 117) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 502 | 407 | 49.4% [42.8, 55.9] (n = 407) | 48.8% [43.0, 54.6] (n = 502) | 29.2% [23.4, 35.9] (n = 407) | 4.0% [2.0, 7.8] (n = 371) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 84 | 61 | 49.2% [33.1, 65.4] (n = 61) | 46.4% [32.4, 61.0] (n = 84) | 77.0% [59.7, 88.4] (n = 61) | 24.6% [13.0, 41.7] (n = 61) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 482 | 373 | 49.1% [42.4, 55.8] (n = 373) | 55.8% [49.9, 61.6] (n = 482) | 86.1% [80.5, 90.2] (n = 373) | 20.6% [15.7, 26.7] (n = 373) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 136 | 98 | 49.0% [35.9, 62.2] (n = 98) | 49.3% [38.3, 60.3] (n = 136) | 46.9% [33.9, 60.4] (n = 98) | 12.2% [5.9, 23.6] (n = 98) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 444 | 390 | 48.5% [41.8, 55.2] (n = 390) | 55.0% [48.7, 61.0] (n = 444) | 0.0% [0.0, 1.0] (n = 390) | 0.0% [0.0, 1.0] (n = 390) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 160 | 122 | 48.4% [36.5, 60.4] (n = 122) | 47.5% [37.4, 57.8] (n = 160) | 76.2% [64.3, 85.1] (n = 122) | 22.1% [13.8, 33.5] (n = 122) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 318 | 273 | 48.4% [40.2, 56.6] (n = 273) | 44.3% [37.1, 51.8] (n = 318) | 41.4% [33.5, 49.8] (n = 273) | 10.6% [6.6, 16.7] (n = 273) |  |
| beast_silverback | Beast | MODERATE | 20 | 244 | 210 | 48.1% [39.1, 57.2] (n = 210) | 50.0% [41.4, 58.6] (n = 244) | 32.4% [24.3, 41.7] (n = 210) | 12.9% [7.9, 20.3] (n = 210) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 146 | 116 | 47.4% [35.8, 59.3] (n = 116) | 45.2% [35.2, 55.6] (n = 146) | 82.8% [71.1, 90.4] (n = 116) | 12.1% [6.1, 22.3] (n = 116) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 366 | 321 | 47.0% [39.9, 54.4] (n = 321) | 48.1% [41.3, 55.0] (n = 366) | 21.2% [15.6, 28.2] (n = 321) | 1.6% [0.6, 4.1] (n = 321) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 74 | 49 | 46.9% [29.2, 65.5] (n = 49) | 52.7% [37.7, 67.2] (n = 74) | 87.8% [71.2, 95.4] (n = 49) | 34.0% [18.5, 54.0] (n = 47) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 360 | 320 | 46.9% [39.6, 54.2] (n = 320) | 49.7% [42.8, 56.6] (n = 360) | 28.1% [22.0, 35.2] (n = 320) | 8.4% [5.1, 13.7] (n = 320) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 274 | 233 | 46.8% [38.2, 55.5] (n = 233) | 45.6% [37.9, 53.6] (n = 274) | 12.0% [7.3, 19.2] (n = 233) | 3.9% [1.7, 8.5] (n = 233) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 152 | 118 | 46.6% [34.8, 58.8] (n = 118) | 55.9% [45.3, 66.1] (n = 152) | 35.6% [24.9, 47.9] (n = 118) | 11.0% [5.5, 21.0] (n = 118) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 134 | 88 | 46.6% [33.2, 60.5] (n = 88) | 50.0% [38.6, 61.4] (n = 134) | 33.0% [21.1, 47.5] (n = 88) | 15.9% [8.2, 28.7] (n = 88) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 304 | 235 | 46.4% [37.8, 55.2] (n = 235) | 43.1% [35.8, 50.7] (n = 304) | 54.5% [45.6, 63.1] (n = 235) | 10.6% [6.4, 17.2] (n = 235) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 216 | 163 | 46.0% [36.1, 56.3] (n = 163) | 43.5% [35.0, 52.5] (n = 216) | 27.0% [18.7, 37.2] (n = 163) | 8.6% [4.5, 15.9] (n = 163) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 136 | 96 | 45.8% [33.3, 58.9] (n = 96) | 55.9% [44.6, 66.6] (n = 136) | 85.4% [72.8, 92.7] (n = 96) | 12.5% [6.1, 24.0] (n = 96) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 58 | 44 | 45.5% [26.9, 65.3] (n = 44) | 46.6% [30.1, 63.7] (n = 58) | 86.4% [66.7, 95.3] (n = 44) | 42.9% [24.5, 63.5] (n = 42) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 258 | 225 | 45.3% [36.5, 54.4] (n = 225) | 51.2% [43.0, 59.3] (n = 258) | 16.0% [10.4, 23.9] (n = 225) | 0.9% [0.2, 4.9] (n = 225) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 120 | 98 | 44.9% [32.8, 57.6] (n = 98) | 43.3% [32.3, 55.0] (n = 120) | 43.9% [31.2, 57.4] (n = 98) | 8.2% [3.4, 18.2] (n = 98) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 316 | 272 | 44.9% [37.0, 52.9] (n = 272) | 43.4% [36.3, 50.7] (n = 316) | 39.7% [32.2, 47.7] (n = 272) | 9.6% [5.7, 15.5] (n = 272) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 29 | 44.8% [24.5, 67.0] (n = 29) | 51.4% [36.4, 66.2] (n = 70) | 93.1% [69.4, 98.8] (n = 29) | 37.9% [19.4, 60.8] (n = 29) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 38 | 44.7% [25.6, 65.5] (n = 38) | 45.0% [29.0, 62.1] (n = 60) | 100.0% [90.8, 100.0] (n = 38) | 28.9% [13.9, 50.7] (n = 38) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 54 | 38 | 44.7% [26.5, 64.5] (n = 38) | 40.7% [25.6, 57.9] (n = 54) | 86.8% [66.9, 95.6] (n = 38) | 13.2% [4.4, 33.1] (n = 38) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 70 | 47 | 44.7% [26.9, 64.0] (n = 47) | 44.3% [29.4, 60.3] (n = 70) | 87.2% [68.5, 95.6] (n = 47) | 21.3% [9.5, 41.1] (n = 47) |  |
| mech_gear_scout | Mech | WEAK | 21 | 270 | 238 | 44.5% [36.2, 53.2] (n = 238) | 42.2% [34.7, 50.1] (n = 270) | 91.6% [85.3, 95.3] (n = 238) | 13.9% [9.0, 20.7] (n = 238) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 72 | 52 | 44.2% [27.9, 62.0] (n = 52) | 66.7% [50.3, 79.8] (n = 72) | 90.4% [74.6, 96.8] (n = 52) | 15.4% [6.5, 32.1] (n = 52) |  |
| undead_bone_archer | Undead | WEAK | 21 | 246 | 207 | 44.0% [35.1, 53.3] (n = 207) | 54.9% [46.2, 63.2] (n = 246) | 34.8% [26.4, 44.3] (n = 207) | 11.1% [6.5, 18.3] (n = 207) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 336 | 294 | 43.2% [35.8, 50.9] (n = 294) | 43.2% [36.2, 50.4] (n = 336) | 9.5% [5.9, 15.1] (n = 294) | 1.7% [0.6, 5.1] (n = 294) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 146 | 102 | 43.1% [30.8, 56.3] (n = 102) | 45.2% [34.6, 56.3] (n = 146) | 25.5% [15.6, 38.8] (n = 102) | 6.9% [2.6, 16.7] (n = 102) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 158 | 109 | 43.1% [30.9, 56.2] (n = 109) | 49.4% [38.9, 59.9] (n = 158) | 81.7% [69.4, 89.7] (n = 109) | 15.6% [8.4, 27.2] (n = 109) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 296 | 268 | 42.9% [34.8, 51.4] (n = 268) | 47.6% [39.8, 55.6] (n = 296) | 3.7% [1.6, 8.4] (n = 268) | 1.5% [0.4, 5.3] (n = 268) |  |
| mech_assimilator | Mech | STRONG | 18 | 76 | 49 | 42.9% [26.9, 60.4] (n = 49) | 42.1% [28.2, 57.4] (n = 76) | 83.7% [64.8, 93.5] (n = 49) | 18.4% [8.4, 35.5] (n = 49) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 140 | 91 | 42.9% [29.8, 56.9] (n = 91) | 47.1% [36.4, 58.2] (n = 140) | 64.8% [50.5, 76.9] (n = 91) | 15.4% [7.9, 27.8] (n = 91) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 284 | 225 | 42.7% [33.9, 52.0] (n = 225) | 48.6% [40.7, 56.5] (n = 284) | 96.9% [92.1, 98.8] (n = 225) | 16.4% [10.8, 24.2] (n = 225) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 288 | 250 | 42.0% [33.9, 50.6] (n = 250) | 47.9% [40.4, 55.6] (n = 288) | 35.2% [27.3, 44.0] (n = 250) | 10.8% [6.6, 17.2] (n = 250) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 362 | 332 | 41.6% [34.7, 48.8] (n = 332) | 43.6% [37.0, 50.6] (n = 362) | 20.2% [14.8, 26.9] (n = 332) | 0.3% [0.1, 1.7] (n = 332) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 114 | 77 | 41.6% [27.5, 57.2] (n = 77) | 54.4% [42.0, 66.2] (n = 114) | 45.5% [30.6, 61.1] (n = 77) | 19.5% [10.1, 34.2] (n = 77) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 118 | 41.5% [30.0, 54.1] (n = 118) | 50.6% [40.3, 60.8] (n = 166) | 18.6% [10.7, 30.4] (n = 118) | 3.4% [0.9, 11.5] (n = 118) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 334 | 296 | 41.2% [33.8, 49.1] (n = 296) | 46.4% [39.4, 53.6] (n = 334) | 22.0% [16.1, 29.3] (n = 296) | 7.8% [4.5, 13.0] (n = 296) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 296 | 255 | 41.2% [33.1, 49.8] (n = 255) | 45.3% [37.8, 53.0] (n = 296) | 10.2% [6.1, 16.5] (n = 255) | 5.9% [3.0, 11.2] (n = 255) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 42 | 32 | 40.6% [22.0, 62.3] (n = 32) | 45.2% [27.6, 64.2] (n = 42) | 87.5% [64.0, 96.5] (n = 32) | 37.5% [20.3, 58.6] (n = 32) |  |
| beast_den_mother | Beast | MODERATE | 20 | 224 | 172 | 40.1% [30.7, 50.3] (n = 172) | 50.0% [41.1, 58.9] (n = 224) | 65.1% [54.6, 74.3] (n = 172) | 7.0% [3.5, 13.5] (n = 172) |  |
| mech_siege_frame | Mech | STRONG | 18 | 94 | 70 | 40.0% [25.7, 56.3] (n = 70) | 34.0% [22.4, 48.0] (n = 94) | 71.4% [55.0, 83.6] (n = 70) | 32.9% [19.8, 49.3] (n = 70) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 132 | 105 | 40.0% [28.1, 53.2] (n = 105) | 48.5% [37.7, 59.4] (n = 132) | 78.1% [65.3, 87.1] (n = 105) | 13.3% [6.8, 24.5] (n = 105) |  |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 93 | 39.8% [27.4, 53.6] (n = 93) | 48.4% [37.2, 59.9] (n = 128) | 28.0% [16.7, 42.9] (n = 93) | 9.7% [4.2, 20.7] (n = 93) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 494 | 360 | 39.7% [33.1, 46.7] (n = 360) | 49.2% [43.4, 55.0] (n = 494) | 42.2% [35.4, 49.3] (n = 360) | 10.0% [6.6, 14.8] (n = 360) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 96 | 68 | 39.7% [25.6, 55.8] (n = 68) | 44.8% [32.0, 58.3] (n = 96) | 69.1% [52.6, 81.9] (n = 68) | 19.1% [9.5, 34.7] (n = 68) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 300 | 267 | 39.7% [31.9, 48.0] (n = 267) | 45.7% [38.4, 53.1] (n = 300) | 7.9% [4.4, 13.6] (n = 267) | 1.1% [0.3, 4.2] (n = 267) |  |
| undead_wraith | Undead | MODERATE | 19 | 134 | 102 | 39.2% [27.2, 52.6] (n = 102) | 47.0% [35.8, 58.5] (n = 134) | 36.3% [24.8, 49.6] (n = 102) | 9.8% [4.3, 21.0] (n = 102) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 356 | 319 | 38.9% [31.8, 46.4] (n = 319) | 43.8% [37.1, 50.7] (n = 356) | 61.4% [53.7, 68.6] (n = 319) | 14.4% [10.0, 20.3] (n = 319) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 62 | 49 | 38.8% [22.4, 58.2] (n = 49) | 45.2% [29.2, 62.2] (n = 62) | 91.8% [74.6, 97.7] (n = 49) | 8.2% [2.7, 22.5] (n = 49) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 300 | 265 | 38.5% [30.8, 46.8] (n = 265) | 42.3% [35.2, 49.7] (n = 300) | 6.8% [3.6, 12.4] (n = 265) | 0.0% [0.0, 1.4] (n = 265) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 800 | 662 | 37.6% [32.7, 42.7] (n = 662) | 45.3% [40.8, 49.7] (n = 800) | 11.9% [8.9, 15.9] (n = 662) | 4.8% [3.0, 7.6] (n = 662) | low |
| ninja_ember_step | Ninja | MODERATE | 20 | 200 | 161 | 37.3% [27.8, 47.8] (n = 161) | 40.5% [31.9, 49.7] (n = 200) | 0.0% [0.0, 2.3] (n = 161) | 0.0% [0.0, 2.3] (n = 161) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 110 | 86 | 37.2% [24.6, 51.9] (n = 86) | 30.9% [21.1, 42.8] (n = 110) | 25.6% [15.6, 39.0] (n = 86) | 0.0% [0.0, 4.3] (n = 86) |  |
| undead_restless_shade | Undead | WEAK | 21 | 266 | 226 | 36.7% [28.6, 45.6] (n = 226) | 42.9% [35.0, 51.1] (n = 266) | 69.5% [60.5, 77.2] (n = 226) | 9.7% [5.7, 16.2] (n = 226) |  |
| mech_power_converter | Mech | MODERATE | 19 | 130 | 83 | 36.1% [23.6, 50.9] (n = 83) | 50.8% [39.3, 62.2] (n = 130) | 97.6% [87.5, 99.6] (n = 83) | 14.5% [7.1, 27.3] (n = 83) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 322 | 272 | 36.0% [28.6, 44.2] (n = 272) | 39.1% [32.3, 46.4] (n = 322) | 21.7% [15.7, 29.2] (n = 272) | 1.8% [0.6, 5.4] (n = 272) | low |
| mage_battle_mage | Mage | WEAK | 21 | 262 | 212 | 35.8% [27.5, 45.1] (n = 212) | 42.4% [34.9, 50.2] (n = 262) | 18.4% [12.2, 26.8] (n = 212) | 1.9% [0.5, 6.6] (n = 212) |  |
| mech_logic_core | Mech | MODERATE | 20 | 184 | 151 | 35.8% [26.0, 46.8] (n = 151) | 44.6% [35.1, 54.4] (n = 184) | 58.9% [47.8, 69.2] (n = 151) | 9.3% [4.6, 17.9] (n = 151) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 142 | 101 | 35.6% [24.6, 48.5] (n = 101) | 40.1% [30.0, 51.2] (n = 142) | 27.7% [17.2, 41.4] (n = 101) | 5.0% [1.6, 14.0] (n = 101) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 68 | 34 | 35.3% [17.7, 58.1] (n = 34) | 51.5% [35.6, 67.0] (n = 68) | 100.0% [89.8, 100.0] (n = 34) | 18.8% [6.6, 42.9] (n = 32) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 118 | 88 | 35.2% [23.2, 49.5] (n = 88) | 39.8% [28.6, 52.2] (n = 118) | 86.4% [74.1, 93.4] (n = 88) | 14.9% [7.6, 27.2] (n = 87) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 310 | 252 | 34.9% [27.4, 43.2] (n = 252) | 41.0% [33.9, 48.4] (n = 310) | 7.1% [3.9, 12.8] (n = 252) | 2.0% [0.7, 5.9] (n = 252) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 146 | 118 | 34.7% [24.3, 46.9] (n = 118) | 41.8% [31.6, 52.7] (n = 146) | 95.8% [87.9, 98.6] (n = 118) | 12.7% [6.9, 22.2] (n = 118) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 252 | 176 | 34.7% [25.8, 44.8] (n = 176) | 39.7% [31.8, 48.1] (n = 252) | 34.7% [25.9, 44.6] (n = 176) | 7.4% [3.6, 14.6] (n = 176) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 128 | 100 | 34.0% [22.9, 47.3] (n = 100) | 35.9% [25.8, 47.6] (n = 128) | 44.0% [31.8, 57.0] (n = 100) | 11.0% [5.1, 22.2] (n = 100) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 830 | 707 | 33.7% [29.1, 38.5] (n = 707) | 54.2% [49.8, 58.6] (n = 830) | 5.0% [3.1, 7.8] (n = 707) | 2.4% [1.3, 4.4] (n = 707) | low |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 858 | 692 | 33.5% [29.0, 38.4] (n = 692) | 51.4% [47.0, 55.7] (n = 858) | 14.7% [11.4, 18.8] (n = 692) | 5.6% [3.7, 8.6] (n = 692) | low |
| mage_arcane_scholar | Mage | WEAK | 21 | 266 | 222 | 33.3% [25.6, 42.1] (n = 222) | 43.6% [36.0, 51.6] (n = 266) | 26.1% [19.0, 34.8] (n = 222) | 5.0% [2.3, 10.5] (n = 222) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 46 | 24 | 33.3% [13.8, 60.9] (n = 24) | 69.6% [49.1, 84.4] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 16.7% [4.7, 44.8] (n = 24) |  |
| undead_revenant | Undead | MODERATE | 19 | 138 | 94 | 33.0% [22.1, 46.0] (n = 94) | 42.0% [31.7, 53.1] (n = 138) | 18.1% [10.1, 30.2] (n = 94) | 7.4% [3.1, 16.7] (n = 94) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 144 | 108 | 32.4% [22.2, 44.5] (n = 108) | 45.8% [35.3, 56.8] (n = 144) | 90.7% [80.3, 95.9] (n = 108) | 6.5% [2.7, 14.8] (n = 108) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 152 | 110 | 31.8% [21.4, 44.5] (n = 110) | 37.5% [27.8, 48.3] (n = 152) | 67.3% [54.7, 77.8] (n = 110) | 3.6% [1.2, 10.7] (n = 110) | low |
| mage_ley_walker | Mage | WEAK | 21 | 304 | 256 | 31.3% [24.2, 39.3] (n = 256) | 42.4% [35.4, 49.8] (n = 304) | 4.7% [2.2, 9.9] (n = 256) | 0.8% [0.1, 4.3] (n = 256) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 138 | 96 | 31.3% [20.0, 45.3] (n = 96) | 43.5% [33.0, 54.5] (n = 138) | 21.9% [12.6, 35.2] (n = 96) | 2.1% [0.4, 10.9] (n = 96) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 32 | 31.3% [14.8, 54.2] (n = 32) | 40.7% [25.0, 58.6] (n = 54) | 87.5% [64.0, 96.5] (n = 32) | 25.0% [10.2, 49.4] (n = 32) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 168 | 132 | 31.1% [21.2, 43.0] (n = 132) | 47.6% [37.6, 57.8] (n = 168) | 97.7% [91.6, 99.4] (n = 132) | 3.8% [1.2, 10.9] (n = 132) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 836 | 717 | 30.8% [26.3, 35.7] (n = 717) | 48.7% [44.2, 53.2] (n = 836) | 12.7% [9.6, 16.5] (n = 717) | 1.4% [0.6, 3.1] (n = 717) | low |
| mage_alchemist | Mage | STRONG | 18 | 76 | 41 | 29.3% [15.4, 48.4] (n = 41) | 36.8% [24.0, 51.8] (n = 76) | 100.0% [91.4, 100.0] (n = 41) | 12.2% [4.8, 27.9] (n = 41) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 132 | 88 | 28.4% [17.6, 42.4] (n = 88) | 40.2% [29.4, 51.9] (n = 132) | 38.6% [25.7, 53.4] (n = 88) | 4.5% [1.5, 13.1] (n = 88) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 102 | 54 | 25.9% [13.4, 44.2] (n = 54) | 48.0% [35.3, 61.0] (n = 102) | 100.0% [93.4, 100.0] (n = 54) | 16.7% [7.2, 33.9] (n = 54) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 164 | 116 | 25.0% [15.8, 37.2] (n = 116) | 36.6% [27.3, 47.0] (n = 164) | 51.7% [39.0, 64.2] (n = 116) | 6.9% [2.9, 15.6] (n = 116) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 174 | 108 | 22.2% [13.5, 34.3] (n = 108) | 43.1% [33.8, 52.9] (n = 174) | 52.8% [40.2, 65.0] (n = 108) | 8.3% [3.5, 18.4] (n = 108) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 34 | 20.6% [8.0, 43.4] (n = 34) | 42.2% [27.5, 58.4] (n = 64) | 100.0% [89.8, 100.0] (n = 34) | 10.0% [2.6, 31.7] (n = 30) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 128 | 82 | 15.9% [8.0, 29.0] (n = 82) | 31.3% [21.7, 42.7] (n = 128) | 100.0% [95.5, 100.0] (n = 82) | 7.3% [2.7, 18.1] (n = 82) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 312 | 40.1% [33.0, 47.6] (n = 312) | 19.9% [14.7, 26.4] (n = 312) |
| awakening | universal | 284 | 33.8% [26.8, 41.6] (n = 284) | 8.5% [5.0, 13.9] (n = 284) |
| battle-hymn | universal | 253 | 43.1% [35.0, 51.5] (n = 253) | 23.3% [17.1, 31.0] (n = 253) |
| beast-feral-rage | Beast | 78 | 80.8% [66.1, 90.0] (n = 78) | 24.4% [14.0, 38.9] (n = 78) |
| beast-pack-call | Beast | 78 | 89.7% [76.4, 95.9] (n = 78) | 34.6% [21.8, 50.1] (n = 78) |
| beast-savage-bite | Beast | 59 | 74.6% [57.9, 86.2] (n = 59) | 13.6% [5.4, 30.1] (n = 59) |
| berserker-draught | universal | 254 | 41.3% [33.6, 49.6] (n = 254) | 20.1% [14.4, 27.3] (n = 254) |
| celestial-divine-blessing | Celestial | 79 | 67.1% [52.4, 79.1] (n = 79) | 19.0% [9.8, 33.5] (n = 79) |
| celestial-last-light | Celestial | 54 | 68.5% [50.1, 82.5] (n = 54) | 24.1% [12.9, 40.5] (n = 54) |
| celestial-purify | Celestial | 59 | 61.0% [44.0, 75.7] (n = 59) | 10.2% [3.8, 24.3] (n = 59) |
| demon-blood-pact | Demon | 62 | 75.8% [58.9, 87.3] (n = 62) | 27.4% [15.5, 43.8] (n = 62) |
| demon-damnation | Demon | 51 | 68.6% [50.2, 82.6] (n = 51) | 38.8% [22.6, 57.8] (n = 49) |
| demon-hex-of-ruin | Demon | 72 | 70.8% [55.9, 82.3] (n = 72) | 27.8% [16.5, 42.7] (n = 72) |
| dragon-dragonfire | Dragon | 97 | 62.9% [49.3, 74.7] (n = 97) | 17.5% [9.9, 29.2] (n = 97) |
| dragon-dragonscale | Dragon | 110 | 72.7% [60.1, 82.5] (n = 110) | 26.4% [16.6, 39.2] (n = 110) |
| dragon-tyrants-roar | Dragon | 92 | 42.4% [29.8, 56.1] (n = 92) | 17.4% [9.1, 30.8] (n = 92) |
| dual-momentum | universal | 1808 | 57.4% [54.6, 60.1] (n = 1808) | 21.6% [19.2, 24.1] (n = 1808) |
| equal-footing | universal | 292 | 31.8% [25.2, 39.3] (n = 292) | 17.5% [12.2, 24.3] (n = 292) |
| eye-of-calm | universal | 274 | 23.0% [16.9, 30.5] (n = 274) | 6.1% [3.1, 11.7] (n = 245) |
| flame-blade | universal | 284 | 51.1% [43.3, 58.8] (n = 284) | 24.3% [18.2, 31.7] (n = 284) |
| focus | universal | 283 | 43.8% [36.2, 51.7] (n = 283) | 17.3% [12.3, 23.9] (n = 283) |
| hex-of-weakness | universal | 261 | 38.3% [30.5, 46.8] (n = 261) | 13.0% [8.4, 19.6] (n = 261) |
| iron-fortress | universal | 295 | 48.5% [40.7, 56.3] (n = 295) | 21.0% [15.4, 28.1] (n = 295) |
| knight-aegis | Knight | 58 | 74.1% [56.5, 86.4] (n = 58) | 22.4% [11.2, 39.8] (n = 58) |
| knight-hold-the-line | Knight | 39 | 89.7% [69.3, 97.1] (n = 39) | 29.7% [14.1, 52.1] (n = 37) |
| knight-rally-banner | Knight | 79 | 87.3% [74.6, 94.2] (n = 79) | 36.7% [24.0, 51.6] (n = 79) |
| lightning-dash | universal | 276 | 47.1% [39.2, 55.2] (n = 276) | 20.7% [14.8, 28.0] (n = 276) |
| mage-arcane-surge | Mage | 63 | 92.1% [78.4, 97.4] (n = 63) | 36.5% [22.9, 52.6] (n = 63) |
| mage-counterspell | Mage | 70 | 78.6% [63.5, 88.6] (n = 70) | 42.9% [28.4, 58.6] (n = 70) |
| mage-transmutation | Mage | 53 | 47.2% [31.5, 63.4] (n = 53) | 28.3% [15.4, 46.1] (n = 53) |
| mech-adaptive-shift | Mech | 72 | 38.9% [24.9, 55.0] (n = 72) | 12.5% [5.6, 25.5] (n = 72) |
| mech-countermeasure | Mech | 86 | 76.7% [63.1, 86.4] (n = 86) | 36.0% [24.3, 49.8] (n = 86) |
| mech-overclock | Mech | 81 | 64.2% [49.4, 76.7] (n = 81) | 29.6% [18.4, 44.0] (n = 81) |
| mirror-curse | universal | 228 | 35.5% [27.5, 44.4] (n = 228) | 18.4% [12.5, 26.3] (n = 228) |
| ninja-assassins-mark | Ninja | 66 | 65.2% [48.5, 78.8] (n = 66) | 30.3% [17.4, 47.3] (n = 66) |
| ninja-shadow-feint | Ninja | 76 | 57.9% [42.9, 71.5] (n = 76) | 39.5% [26.4, 54.2] (n = 76) |
| ninja-smoke-screen | Ninja | 73 | 67.1% [50.9, 80.1] (n = 73) | 20.5% [10.7, 35.8] (n = 73) |
| pirate-broadside | Pirate | 64 | 62.5% [45.9, 76.6] (n = 64) | 17.2% [8.0, 33.0] (n = 64) |
| pirate-plunder | Pirate | 51 | 82.4% [66.0, 91.8] (n = 51) | 51.0% [34.0, 67.8] (n = 51) |
| pirate-victory-rum | Pirate | 58 | 56.9% [39.9, 72.4] (n = 58) | 29.3% [16.7, 46.2] (n = 58) |
| provoke | universal | 244 | 32.4% [24.9, 40.9] (n = 244) | 18.9% [13.1, 26.4] (n = 244) |
| rebound | universal | 265 | 34.7% [27.7, 42.5] (n = 265) | 9.1% [5.3, 15.0] (n = 265) |
| reckless-charge | universal | 257 | 39.3% [31.8, 47.4] (n = 257) | 28.0% [21.3, 35.9] (n = 257) |
| samurai-focused-strike | Samurai | 73 | 54.8% [39.6, 69.1] (n = 73) | 13.7% [6.3, 27.4] (n = 73) |
| samurai-perfect-parry | Samurai | 81 | 75.3% [60.7, 85.8] (n = 81) | 32.1% [20.4, 46.6] (n = 81) |
| samurai-unwavering-blade | Samurai | 77 | 71.4% [56.7, 82.7] (n = 77) | 24.7% [14.0, 39.8] (n = 77) |
| second-wind | universal | 290 | 50.3% [42.6, 58.1] (n = 290) | 23.4% [17.6, 30.5] (n = 290) |
| silencing-seal | universal | 294 | 37.4% [30.2, 45.3] (n = 294) | 10.5% [6.6, 16.3] (n = 286) |
| siphon | universal | 232 | 54.7% [46.1, 63.1] (n = 232) | 32.3% [25.0, 40.6] (n = 232) |
| spell-shield | universal | 275 | 30.9% [24.1, 38.7] (n = 275) | 8.1% [4.7, 13.8] (n = 270) |
| spirit-mind-fog | Spirit | 68 | 70.6% [53.8, 83.2] (n = 68) | 64.7% [47.9, 78.5] (n = 68) |
| spirit-phantom-ward | Spirit | 58 | 79.3% [62.7, 89.8] (n = 58) | 27.6% [15.1, 44.9] (n = 58) |
| spirit-spirit-silence | Spirit | 82 | 81.7% [67.7, 90.5] (n = 82) | 19.7% [10.3, 34.5] (n = 76) |
| time-snare | universal | 231 | 39.0% [30.6, 48.0] (n = 231) | 18.3% [12.5, 26.2] (n = 229) |
| undead-deathless | Undead | 72 | 70.8% [56.1, 82.2] (n = 72) | 15.7% [7.3, 30.6] (n = 70) |
| undead-grave-chill | Undead | 73 | 71.2% [55.4, 83.1] (n = 73) | 30.1% [18.1, 45.7] (n = 73) |
| undead-raise-the-fallen | Undead | 62 | 64.5% [48.2, 78.1] (n = 62) | 24.2% [13.4, 39.6] (n = 62) |
| war-horn | universal | 282 | 34.0% [26.9, 42.0] (n = 282) | 10.6% [6.7, 16.5] (n = 282) |
| weakening-curse | universal | 220 | 45.5% [36.8, 54.3] (n = 220) | 19.5% [13.5, 27.5] (n = 220) |
| winters-grasp | universal | 916 | 47.2% [43.2, 51.1] (n = 916) | 14.5% [11.9, 17.6] (n = 916) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 31209 |
| Duels per set | 3: 3103 (38.8%); 4: 2585 (32.3%); 5: 2312 (28.9%) |
| Seat 1 wins the set | 49.9% [49.6, 50.2] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 31209) |
| Initial marker holder wins the set | 49.9% [49.5, 50.2] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.3, 50.7] (n = 31209) |
| Tie-breaks | FINAL_SPEED: 1378 (4.4%); NONE: 29553 (94.7%); PRIORITY_MARKER: 278 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5806 | 4663 | 56.0% [54.1, 57.8] (n = 4663) |
| Celestial | 31512 | 9882 | 7662 | 45.8% [44.3, 47.3] (n = 7662) |
| Demon | 16856 | 5310 | 4141 | 51.0% [49.0, 53.0] (n = 4141) |
| Dragon | 32964 | 11586 | 9135 | 53.5% [52.2, 54.8] (n = 9135) |
| Knight | 31600 | 10222 | 7958 | 51.4% [50.0, 52.8] (n = 7958) |
| Mage | 15364 | 4908 | 3825 | 45.1% [42.9, 47.2] (n = 3825) |
| Mech | 15888 | 5532 | 4124 | 48.8% [46.8, 50.8] (n = 4124) |
| Ninja | 16412 | 5548 | 4341 | 49.2% [47.1, 51.2] (n = 4341) |
| Pirate | 15360 | 5130 | 4040 | 48.5% [46.4, 50.6] (n = 4040) |
| Samurai | 16200 | 5704 | 4358 | 49.0% [46.9, 51.1] (n = 4358) |
| Spirit | 15996 | 5280 | 4192 | 49.6% [47.6, 51.7] (n = 4192) |
| Undead | 15388 | 5092 | 3979 | 49.1% [47.0, 51.2] (n = 3979) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 1324 | 29.3% [26.2, 32.6] (n = 1324) |
| 2+1+1+1 | 2446 | 31.8% [29.5, 34.2] (n = 2446) |
| 2+2+1 | 2944 | 49.9% [47.7, 52.1] (n = 2944) |
| 3+1+1 | 1648 | 49.4% [46.3, 52.5] (n = 1648) |
| 3+2 | 5510 | 59.4% [57.9, 60.9] (n = 5510) |
| 4+1 | 1952 | 58.2% [55.4, 60.9] (n = 1952) |
| 5 | 176 | 80.7% [71.8, 87.2] (n = 176) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 7546 |
| partnership qualifies | 4290 |
| two factions with two fighters, not partners | 4164 |

| Deck archetype | Set win rate |
|---|---|
| duo | 67.7% [65.7, 69.6] (n = 3208) |
| pair-duo | 52.0% [50.1, 53.8] (n = 3276) |
| quad | 42.1% [40.3, 44.0] (n = 3220) |
| random | 32.3% [30.4, 34.3] (n = 3188) |
| ready | 56.0% [54.0, 58.0] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 62418 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 21681 | 34.7% | 20879 | 692 | 110 | 50.1% [49.4, 50.9] (n = 21681) |
| tier II | 22728 | 36.4% | 22024 | 704 | 0 | 59.2% [58.4, 59.9] (n = 22728) |
| tier III | 693 | 1.1% | 675 | 18 | 0 | 67.8% [62.9, 72.4] (n = 693) |
| partnership | 15527 | 24.9% | 15022 | 498 | 7 | 60.7% [59.7, 61.8] (n = 15527) |
| pair same-faction | 10844 | 17.4% | 10414 | 420 | 10 | 59.7% [58.6, 60.8] (n = 10844) |
| pair cross-faction | 14727 | 23.6% | 14199 | 483 | 45 | 53.6% [52.7, 54.5] (n = 14727) |
| chain 1-faction | 2997 | 4.8% | 2901 | 96 | 0 | 69.6% [67.3, 71.8] (n = 2997) |
| chain 2-faction | 248 | 0.4% | 244 | 4 | 0 | 73.4% [65.2, 80.2] (n = 248) |
| chain 3-faction | 292 | 0.5% | 281 | 11 | 0 | 57.5% [49.5, 65.2] (n = 292) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 25571 / 3537 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 536 (15.2%); pair same-faction: 2997 (84.7%) |
| Most selected synergies | dragon-roost-ii (3584), dragon-roost-i (3495), knight-guard-i (3113), celestial-host-i (3085), knight-guard-ii (2609), celestial-host-ii (2533), beast-wild-pack-ii (1861), samurai-dojo-ii (1682) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 11912 (19.1%); 1: 22352 (35.8%); 2: 17077 (27.4%); 3: 11077 (17.7%) |
| Duel win rate with 0 synergies | 34.5% [33.4, 35.5] (n = 11912) |
| Duel win rate with 1 synergies | 45.1% [44.4, 45.9] (n = 22352) |
| Duel win rate with 2 synergies | 59.2% [58.4, 60.1] (n = 17077) |
| Duel win rate with 3 synergies | 62.3% [61.1, 63.5] (n = 11077) |
| Applied effects on a fighter | mean 2.93, sd 1.53 |
| Own sources with an applied effect | mean 2.21, sd 1.20 |
| Own synergies decided the duel (winner flips without them) | 21.4% [20.9, 21.8] (n = 50506) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 150; magic card: 144; own ability: 150; own magic: 144 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1259 (4.0%); no counter: 10494 (33.6%); one side's counter bonus applied: 19456 (62.3%) |
| The sole counter bonus wins the duel | 70.8% [69.9, 71.6] (n = 19456) |
| Counter cycle | normal: 30345 (97.2%); reversed: 864 (2.8%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 42.1% [41.8, 42.4] (n = 62418) |
| Side with magic wins | 61.7% [61.1, 62.2] (n = 26267) |
| Own magic decided the duel | 17.1% [16.5, 17.7] (n = 26123) |
| Suppressed committed magic | armor-shatter: 22; awakening: 20; battle-hymn: 24; beast-pack-call: 2; berserker-draught: 18; demon-blood-pact: 1; dragon-tyrants-roar: 4; dual-momentum: 54; equal-footing: 26; eye-of-calm: 22; flame-blade: 30; focus: 21; hex-of-weakness: 21; iron-fortress: 18; knight-hold-the-line: 2; lightning-dash: 10; mage-counterspell: 1; mirror-curse: 14; ninja-assassins-mark: 2; provoke: 34; rebound: 18; reckless-charge: 18; samurai-perfect-parry: 2; second-wind: 18; silencing-seal: 23; siphon: 12; spell-shield: 34; time-snare: 20; undead-grave-chill: 2; war-horn: 14; weakening-curse: 19; winters-grasp: 119 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 732 | 66.1% [61.3, 70.6] (n = 732) |
| awakening | 834 | 56.0% [51.3, 60.6] (n = 834) |
| battle-hymn | 1041 | 56.8% [52.8, 60.7] (n = 1041) |
| beast-feral-rage | 87 | 75.9% [61.9, 85.9] (n = 87) |
| beast-pack-call | 89 | 58.4% [44.6, 71.1] (n = 89) |
| beast-savage-bite | 68 | 51.5% [35.9, 66.7] (n = 68) |
| berserker-draught | 703 | 59.6% [54.7, 64.3] (n = 703) |
| celestial-divine-blessing | 92 | 66.3% [52.0, 78.2] (n = 92) |
| celestial-last-light | 68 | 54.4% [38.8, 69.2] (n = 68) |
| celestial-purify | 102 | 30.4% [19.7, 43.7] (n = 102) |
| demon-blood-pact | 70 | 60.0% [44.4, 73.8] (n = 70) |
| demon-damnation | 70 | 34.3% [21.1, 50.5] (n = 70) |
| demon-hex-of-ruin | 92 | 68.5% [54.3, 79.9] (n = 92) |
| dragon-dragonfire | 95 | 58.9% [44.7, 71.8] (n = 95) |
| dragon-dragonscale | 86 | 55.8% [40.7, 69.9] (n = 86) |
| dragon-tyrants-roar | 94 | 45.7% [32.8, 59.2] (n = 94) |
| dual-momentum | 2654 | 77.5% [75.3, 79.6] (n = 2654) |
| equal-footing | 781 | 52.5% [47.7, 57.2] (n = 781) |
| eye-of-calm | 1034 | 49.5% [45.4, 53.7] (n = 1034) |
| flame-blade | 717 | 73.2% [68.5, 77.5] (n = 717) |
| focus | 770 | 64.4% [59.6, 68.9] (n = 770) |
| hex-of-weakness | 750 | 67.3% [62.8, 71.5] (n = 750) |
| iron-fortress | 750 | 70.5% [65.9, 74.8] (n = 750) |
| knight-aegis | 75 | 36.0% [22.7, 51.9] (n = 75) |
| knight-hold-the-line | 88 | 55.7% [41.2, 69.2] (n = 88) |
| knight-rally-banner | 76 | 57.9% [42.1, 72.3] (n = 76) |
| lightning-dash | 826 | 71.4% [67.0, 75.5] (n = 826) |
| mage-arcane-surge | 107 | 57.0% [43.7, 69.3] (n = 107) |
| mage-counterspell | 63 | 52.4% [35.8, 68.4] (n = 63) |
| mage-transmutation | 62 | 38.7% [23.7, 56.2] (n = 62) |
| mech-adaptive-shift | 104 | 30.8% [20.1, 44.0] (n = 104) |
| mech-countermeasure | 90 | 38.9% [26.2, 53.3] (n = 90) |
| mech-overclock | 72 | 59.7% [43.7, 73.9] (n = 72) |
| mirror-curse | 696 | 54.6% [49.3, 59.8] (n = 696) |
| ninja-assassins-mark | 63 | 60.3% [44.5, 74.2] (n = 63) |
| ninja-shadow-feint | 72 | 47.2% [32.0, 63.0] (n = 72) |
| ninja-smoke-screen | 76 | 53.9% [38.7, 68.4] (n = 76) |
| pirate-broadside | 71 | 56.3% [40.6, 70.9] (n = 71) |
| pirate-plunder | 57 | 63.2% [45.3, 78.0] (n = 57) |
| pirate-victory-rum | 68 | 51.5% [35.1, 67.5] (n = 68) |
| provoke | 1092 | 44.9% [40.8, 49.0] (n = 1092) |
| rebound | 1024 | 53.3% [49.2, 57.4] (n = 1024) |
| reckless-charge | 773 | 45.7% [41.2, 50.2] (n = 773) |
| samurai-focused-strike | 70 | 47.1% [32.5, 62.3] (n = 70) |
| samurai-perfect-parry | 64 | 45.3% [29.9, 61.7] (n = 64) |
| samurai-unwavering-blade | 71 | 53.5% [38.4, 68.0] (n = 71) |
| second-wind | 1093 | 61.1% [57.2, 64.9] (n = 1093) |
| silencing-seal | 832 | 58.2% [53.5, 62.7] (n = 832) |
| siphon | 1017 | 70.4% [66.4, 74.1] (n = 1017) |
| spell-shield | 748 | 55.7% [50.9, 60.5] (n = 748) |
| spirit-mind-fog | 78 | 43.6% [29.4, 58.9] (n = 78) |
| spirit-phantom-ward | 54 | 53.7% [36.4, 70.1] (n = 54) |
| spirit-spirit-silence | 62 | 30.6% [17.4, 48.2] (n = 62) |
| time-snare | 668 | 69.8% [64.8, 74.3] (n = 668) |
| undead-deathless | 74 | 45.9% [31.0, 61.6] (n = 74) |
| undead-grave-chill | 74 | 45.9% [31.4, 61.2] (n = 74) |
| undead-raise-the-fallen | 91 | 57.1% [43.1, 70.1] (n = 91) |
| war-horn | 748 | 59.0% [54.1, 63.6] (n = 748) |
| weakening-curse | 625 | 69.0% [63.9, 73.6] (n = 625) |
| winters-grasp | 2564 | 69.7% [67.3, 72.1] (n = 2564) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 823 (2.6%); chaotic-battlefield: 941 (3.0%); cherry-blossom-court: 946 (3.0%); dimensional-rift: 807 (2.6%); dragons-peak: 942 (3.0%); even-ground: 791 (2.5%); fateful-clash: 883 (2.8%); fortress-ruins: 944 (3.0%); gamblers-moon: 922 (3.0%); hailstorm: 880 (2.8%); heavens-gate: 891 (2.9%); heavy-fog: 784 (2.5%); infernal-eclipse: 859 (2.8%); inverted-realm: 879 (2.8%); knights-kingdom: 894 (2.9%); lantern-festival: 908 (2.9%); ley-line-convergence: 860 (2.8%); meteor-shower: 886 (2.8%); mountain-pass: 829 (2.7%); null-field: 838 (2.7%); quicksand: 917 (2.9%); restless-graveyard: 883 (2.8%); sacred-ground: 837 (2.7%); scorching-sun: 772 (2.5%); scrap-foundry: 948 (3.0%); severed-bonds: 870 (2.8%); silent-sanctum: 769 (2.5%); smugglers-cove: 842 (2.7%); starlit-night: 804 (2.6%); tailwind: 936 (3.0%); titans-forge: 852 (2.7%); underdogs-arena: 770 (2.5%); untamed-wilds: 823 (2.6%); war-drums: 781 (2.5%); wild-surge: 926 (3.0%); wind-festival: 972 (3.1%) |
| Chosen by the previous loser | blood-moon: 615; chaotic-battlefield: 673; cherry-blossom-court: 706; dimensional-rift: 615; dragons-peak: 674; even-ground: 579; fateful-clash: 647; fortress-ruins: 708; gamblers-moon: 658; hailstorm: 636; heavens-gate: 635; heavy-fog: 572; infernal-eclipse: 647; inverted-realm: 703; knights-kingdom: 678; lantern-festival: 668; ley-line-convergence: 672; meteor-shower: 650; mountain-pass: 593; null-field: 610; quicksand: 705; restless-graveyard: 663; sacred-ground: 621; scorching-sun: 584; scrap-foundry: 720; severed-bonds: 650; silent-sanctum: 585; smugglers-cove: 586; starlit-night: 604; tailwind: 692; titans-forge: 668; underdogs-arena: 586; untamed-wilds: 571; war-drums: 601; wild-surge: 722; wind-festival: 712 |
| The chooser wins the duel | 43.2% [42.3, 44.1] (n = 23209) |
| The winner of duel 1 wins the set | 76.0% [74.7, 77.2] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.19, sd 0.87; max 11 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 42.9% [41.3, 44.4] (n = 7932) | 69.4% [67.9, 70.8] (n = 7842) | mean 6.05, sd 4.55 | 16.0% [14.1, 18.1] (n = 2643) |
| high-risk | 42.8% [40.7, 44.9] (n = 3960) | 64.9% [62.9, 66.9] (n = 3916) | mean 6.98, sd 5.60 | 8.3% [6.5, 10.6] (n = 1356) |
| special-mechanic | 44.3% [42.6, 46.0] (n = 6305) | 68.8% [67.2, 70.4] (n = 6281) | mean 5.65, sd 4.29 | 11.7% [9.8, 13.8] (n = 2085) |
| universal-stat | 42.7% [40.7, 44.6] (n = 5012) | 69.7% [67.9, 71.4] (n = 4875) | mean 6.04, sd 4.50 | 43.5% [40.1, 47.0] (n = 1735) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 823 | 615 | 44.1% [38.9, 49.4] (n = 615) | 66.4% [61.2, 71.3] (n = 578) | – |
| heavy-fog | universal-stat | 784 | 572 | 41.4% [35.8, 47.3] (n = 572) | 68.3% [62.6, 73.5] (n = 561) | – |
| knights-kingdom | faction | 894 | 678 | 42.0% [36.9, 47.3] (n = 678) | 71.0% [65.8, 75.8] (n = 618) | 77.7% [68.2, 85.0] (n = 184) |
| wind-festival | faction | 972 | 712 | 40.6% [35.7, 45.6] (n = 712) | 70.2% [65.4, 74.5] (n = 714) | 64.2% [52.2, 74.6] (n = 134) |
| chaotic-battlefield | special-mechanic | 941 | 673 | 45.9% [40.9, 51.0] (n = 673) | 63.0% [57.9, 67.9] (n = 709) | – |
| hailstorm | universal-stat | 880 | 636 | 45.4% [40.3, 50.7] (n = 636) | 72.9% [67.7, 77.5] (n = 627) | – |
| tailwind | universal-stat | 936 | 692 | 36.4% [31.6, 41.6] (n = 692) | 74.5% [69.6, 78.9] (n = 664) | – |
| fortress-ruins | universal-stat | 944 | 708 | 45.3% [40.4, 50.3] (n = 708) | 68.1% [63.3, 72.6] (n = 722) | – |
| scorching-sun | universal-stat | 772 | 584 | 46.4% [41.0, 51.9] (n = 584) | 64.0% [58.6, 69.1] (n = 567) | – |
| starlit-night | universal-stat | 804 | 604 | 42.7% [37.5, 48.1] (n = 604) | 71.0% [65.8, 75.8] (n = 580) | – |
| war-drums | universal-stat | 781 | 601 | 39.8% [34.3, 45.5] (n = 601) | 71.4% [65.8, 76.3] (n = 576) | – |
| smugglers-cove | faction | 842 | 586 | 42.5% [37.4, 47.8] (n = 586) | 70.5% [65.7, 74.9] (n = 644) | 68.5% [56.1, 78.8] (n = 108) |
| ley-line-convergence | faction | 860 | 672 | 39.6% [34.5, 44.9] (n = 672) | 68.6% [63.3, 73.5] (n = 622) | 52.0% [39.1, 64.7] (n = 98) |
| cherry-blossom-court | faction | 946 | 706 | 47.0% [42.0, 52.1] (n = 706) | 66.0% [61.0, 70.7] (n = 659) | 74.8% [62.0, 84.3] (n = 115) |
| infernal-eclipse | faction | 859 | 647 | 38.9% [34.1, 44.0] (n = 647) | 70.5% [65.2, 75.3] (n = 627) | 59.8% [45.4, 72.7] (n = 92) |
| restless-graveyard | faction | 883 | 663 | 42.8% [37.6, 48.2] (n = 663) | 65.7% [60.3, 70.7] (n = 656) | 72.6% [59.2, 82.8] (n = 113) |
| untamed-wilds | faction | 823 | 571 | 45.9% [40.3, 51.6] (n = 571) | 68.4% [62.8, 73.4] (n = 591) | 80.8% [70.5, 88.1] (n = 130) |
| heavens-gate | faction | 891 | 635 | 45.7% [40.3, 51.2] (n = 635) | 68.3% [63.1, 73.1] (n = 643) | 58.3% [48.4, 67.7] (n = 192) |
| scrap-foundry | faction | 948 | 720 | 45.6% [40.7, 50.5] (n = 720) | 70.7% [65.8, 75.1] (n = 713) | 64.3% [52.0, 75.0] (n = 112) |
| dragons-peak | faction | 942 | 674 | 42.7% [37.8, 47.8] (n = 674) | 70.9% [66.0, 75.3] (n = 680) | 64.9% [56.7, 72.3] (n = 245) |
| lantern-festival | faction | 908 | 668 | 41.2% [36.0, 46.6] (n = 668) | 71.4% [66.3, 76.0] (n = 675) | 75.8% [61.9, 85.7] (n = 99) |
| inverted-realm | special-mechanic | 879 | 703 | 45.4% [40.5, 50.3] (n = 703) | 65.6% [60.5, 70.4] (n = 681) | – |
| silent-sanctum | special-mechanic | 769 | 585 | 42.2% [36.9, 47.8] (n = 585) | 70.2% [64.8, 75.1] (n = 564) | – |
| null-field | special-mechanic | 838 | 610 | 42.0% [37.1, 47.0] (n = 610) | 77.0% [72.0, 81.3] (n = 643) | – |
| severed-bonds | special-mechanic | 870 | 650 | 41.1% [36.2, 46.2] (n = 650) | 71.6% [66.5, 76.2] (n = 624) | – |
| even-ground | special-mechanic | 791 | 579 | 45.4% [40.0, 51.0] (n = 579) | 68.6% [63.5, 73.3] (n = 618) | – |
| quicksand | special-mechanic | 917 | 705 | 39.1% [34.3, 44.3] (n = 705) | 68.3% [63.4, 72.8] (n = 659) | – |
| sacred-ground | special-mechanic | 837 | 621 | 46.7% [41.4, 52.1] (n = 621) | 68.3% [63.2, 73.0] (n = 615) | – |
| underdogs-arena | special-mechanic | 770 | 586 | 49.3% [43.9, 54.8] (n = 586) | 68.4% [62.8, 73.5] (n = 570) | – |
| mountain-pass | special-mechanic | 829 | 593 | 46.7% [41.3, 52.2] (n = 593) | 67.6% [62.4, 72.3] (n = 598) | – |
| wild-surge | high-risk | 926 | 722 | 42.0% [37.1, 47.0] (n = 722) | 67.2% [62.3, 71.7] (n = 673) | – |
| titans-forge | high-risk | 852 | 668 | 41.6% [36.5, 46.9] (n = 668) | 64.3% [59.1, 69.2] (n = 639) | – |
| fateful-clash | high-risk | 883 | 647 | 44.5% [39.3, 49.8] (n = 647) | 64.2% [59.1, 69.0] (n = 634) | – |
| dimensional-rift | high-risk | 807 | 615 | 46.8% [41.5, 52.2] (n = 615) | 60.4% [55.0, 65.6] (n = 589) | – |
| meteor-shower | high-risk | 886 | 650 | 40.0% [35.1, 45.1] (n = 650) | 67.8% [63.0, 72.2] (n = 686) | – |
| gamblers-moon | high-risk | 922 | 658 | 42.2% [38.1, 46.5] (n = 658) | 64.9% [60.7, 68.8] (n = 695) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.26, sd 5.24; max 79 |
| Loser's power | mean 30.16, sd 4.69 |
| Margin | mean 6.10, sd 4.69; max 40 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.8% [60.3, 61.3] (n = 36449) |
| strength MODERATE | 37.8% [37.0, 38.7] (n = 16896) |
| strength STRONG | 30.1% [28.5, 31.8] (n = 5713) |
| strength EXCEPTIONAL | 27.4% [25.3, 29.5] (n = 3360) |
| stat total 15 | 26.5% [23.5, 29.8] (n = 1455) |
| stat total 16 | 28.0% [25.3, 30.9] (n = 1905) |
| stat total 17 | 29.9% [26.3, 33.8] (n = 1126) |
| stat total 18 | 30.2% [28.4, 32.0] (n = 4587) |
| stat total 19 | 34.6% [33.4, 35.8] (n = 10370) |
| stat total 20 | 43.0% [41.4, 44.6] (n = 6526) |
| stat total 21 | 59.9% [59.4, 60.5] (n = 32489) |
| stat total 22 | 68.2% [66.3, 70.1] (n = 3960) |
| submitted stance ATTACK | 54.5% [53.8, 55.2] (n = 24258) |
| submitted stance DEFENSE | 52.4% [51.6, 53.2] (n = 20626) |
| submitted stance SPEED | 40.9% [40.0, 41.8] (n = 17534) |
| Own ability decisive (all fighters) | 8.6% [8.3, 8.9] (n = 62268) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_iron_rhino | Beast | WEAK | 21 | 518 | 483 | 76.4% [71.0, 81.0] (n = 483) | 65.3% [59.6, 70.5] (n = 518) | 73.3% [67.4, 78.5] (n = 483) | 9.9% [6.9, 14.2] (n = 483) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 666 | 625 | 75.0% [70.2, 79.3] (n = 625) | 61.7% [56.4, 66.8] (n = 666) | 2.7% [1.4, 5.1] (n = 625) | 0.6% [0.2, 2.3] (n = 625) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 594 | 536 | 74.3% [69.0, 78.9] (n = 536) | 58.9% [53.4, 64.2] (n = 594) | 78.5% [73.6, 82.8] (n = 536) | 12.9% [9.4, 17.4] (n = 536) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 790 | 744 | 71.4% [66.9, 75.5] (n = 744) | 62.9% [58.2, 67.4] (n = 790) | 5.4% [3.6, 7.9] (n = 744) | 0.5% [0.1, 1.9] (n = 744) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 490 | 450 | 70.7% [65.0, 75.8] (n = 450) | 60.2% [54.2, 65.9] (n = 490) | 87.6% [82.6, 91.2] (n = 450) | 13.3% [9.7, 18.1] (n = 450) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 584 | 485 | 70.5% [64.6, 75.8] (n = 485) | 64.9% [59.5, 70.0] (n = 584) | 48.5% [42.3, 54.6] (n = 485) | 10.1% [7.1, 14.2] (n = 485) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 572 | 474 | 69.4% [63.6, 74.6] (n = 474) | 60.8% [55.2, 66.2] (n = 572) | 82.9% [77.8, 87.0] (n = 474) | 14.1% [10.3, 19.1] (n = 474) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 706 | 653 | 68.1% [63.2, 72.8] (n = 653) | 58.8% [53.6, 63.7] (n = 706) | 29.2% [24.8, 34.1] (n = 653) | 0.5% [0.1, 1.8] (n = 653) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 592 | 545 | 67.7% [62.2, 72.8] (n = 545) | 59.3% [54.0, 64.3] (n = 592) | 37.6% [32.1, 43.4] (n = 545) | 9.4% [6.5, 13.2] (n = 545) | high |
| beast_wild_boar | Beast | WEAK | 21 | 566 | 520 | 67.5% [61.7, 72.8] (n = 520) | 60.6% [55.2, 65.7] (n = 566) | 21.3% [16.6, 26.9] (n = 520) | 6.0% [3.8, 9.3] (n = 520) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 496 | 466 | 67.4% [61.0, 73.1] (n = 466) | 60.1% [54.5, 65.4] (n = 496) | 33.3% [27.4, 39.7] (n = 466) | 8.2% [5.3, 12.4] (n = 452) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 1652 | 1550 | 67.0% [63.7, 70.1] (n = 1550) | 60.9% [57.8, 63.9] (n = 1652) | 31.6% [28.3, 35.1] (n = 1550) | 4.6% [3.3, 6.2] (n = 1550) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 662 | 620 | 65.6% [60.4, 70.6] (n = 620) | 65.1% [60.2, 69.7] (n = 662) | 29.4% [24.7, 34.5] (n = 620) | 6.1% [4.0, 9.3] (n = 620) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1606 | 1316 | 65.5% [61.9, 68.9] (n = 1316) | 64.8% [61.8, 67.8] (n = 1606) | 30.9% [27.4, 34.5] (n = 1316) | 7.7% [5.9, 9.9] (n = 1316) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 1688 | 1390 | 65.0% [61.7, 68.3] (n = 1390) | 62.9% [60.0, 65.6] (n = 1688) | 72.7% [69.5, 75.6] (n = 1390) | 8.1% [6.3, 10.2] (n = 1390) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1598 | 1338 | 65.0% [61.6, 68.3] (n = 1338) | 65.1% [62.1, 68.0] (n = 1598) | 12.4% [10.2, 15.0] (n = 1338) | 4.4% [3.1, 6.2] (n = 1338) | high |
| beast_cave_bear | Beast | WEAK | 21 | 614 | 560 | 65.0% [59.5, 70.1] (n = 560) | 59.6% [54.2, 64.8] (n = 614) | 72.9% [67.9, 77.3] (n = 560) | 8.2% [5.6, 11.8] (n = 560) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 714 | 680 | 64.6% [59.2, 69.6] (n = 680) | 62.7% [57.7, 67.5] (n = 714) | 28.7% [24.4, 33.3] (n = 680) | 1.3% [0.6, 3.0] (n = 680) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 680 | 638 | 64.3% [58.8, 69.3] (n = 638) | 60.7% [55.6, 65.6] (n = 680) | 3.8% [2.2, 6.4] (n = 638) | 0.5% [0.1, 1.8] (n = 638) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 596 | 504 | 62.7% [56.6, 68.4] (n = 504) | 60.2% [55.0, 65.2] (n = 596) | 66.1% [60.3, 71.4] (n = 504) | 14.1% [10.4, 18.7] (n = 504) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 560 | 459 | 62.3% [56.0, 68.2] (n = 459) | 55.0% [49.4, 60.4] (n = 560) | 93.9% [90.1, 96.3] (n = 459) | 12.9% [9.1, 17.9] (n = 459) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 608 | 506 | 61.5% [55.2, 67.4] (n = 506) | 60.0% [54.7, 65.1] (n = 608) | 32.0% [26.4, 38.2] (n = 506) | 6.9% [4.5, 10.5] (n = 506) | high |
| spirit_whispering_shade | Spirit | WEAK | 21 | 514 | 443 | 61.2% [54.9, 67.1] (n = 443) | 58.6% [53.1, 63.8] (n = 514) | 12.0% [8.2, 17.1] (n = 443) | 4.1% [2.2, 7.5] (n = 443) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 520 | 483 | 61.1% [55.0, 66.8] (n = 483) | 58.5% [52.6, 64.1] (n = 520) | 42.4% [36.2, 48.9] (n = 483) | 5.0% [3.0, 8.2] (n = 483) | high |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 618 | 531 | 61.0% [55.1, 66.7] (n = 531) | 61.7% [56.7, 66.4] (n = 618) | 48.2% [42.9, 53.6] (n = 531) | 12.6% [9.2, 17.0] (n = 531) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 586 | 496 | 60.7% [54.5, 66.5] (n = 496) | 53.8% [48.2, 59.2] (n = 586) | 30.4% [24.9, 36.6] (n = 496) | 14.9% [11.0, 20.0] (n = 496) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 552 | 470 | 60.4% [54.4, 66.2] (n = 470) | 58.7% [53.1, 64.1] (n = 552) | 64.5% [58.9, 69.7] (n = 470) | 10.6% [7.4, 15.0] (n = 470) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 606 | 558 | 60.2% [54.6, 65.6] (n = 558) | 56.3% [51.2, 61.3] (n = 606) | 10.2% [7.2, 14.2] (n = 558) | 1.6% [0.7, 3.8] (n = 558) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 536 | 483 | 59.8% [53.7, 65.7] (n = 483) | 55.0% [49.3, 60.6] (n = 536) | 17.8% [13.5, 23.1] (n = 483) | 3.3% [1.8, 6.2] (n = 483) |  |
| mech_gear_scout | Mech | WEAK | 21 | 530 | 448 | 59.6% [53.5, 65.4] (n = 448) | 58.1% [52.2, 63.8] (n = 530) | 74.1% [68.7, 78.8] (n = 448) | 5.4% [3.2, 9.0] (n = 448) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 463 | 59.4% [53.1, 65.4] (n = 463) | 58.9% [53.3, 64.3] (n = 538) | 26.6% [21.1, 32.9] (n = 463) | 8.4% [5.5, 12.7] (n = 463) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1550 | 1295 | 59.2% [55.6, 62.8] (n = 1295) | 61.8% [58.7, 64.8] (n = 1550) | 19.8% [16.9, 23.2] (n = 1295) | 1.9% [1.1, 3.3] (n = 1295) | high |
| undead_restless_shade | Undead | WEAK | 21 | 542 | 442 | 58.8% [52.3, 65.0] (n = 442) | 51.8% [46.1, 57.5] (n = 542) | 75.8% [69.3, 81.3] (n = 442) | 9.5% [6.4, 13.9] (n = 442) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 550 | 461 | 58.8% [52.5, 64.8] (n = 461) | 62.5% [56.8, 68.0] (n = 550) | 26.0% [20.8, 32.1] (n = 461) | 6.7% [4.2, 10.7] (n = 461) |  |
| undead_bone_archer | Undead | WEAK | 21 | 452 | 376 | 58.5% [51.2, 65.5] (n = 376) | 61.7% [55.7, 67.4] (n = 452) | 38.3% [31.2, 46.0] (n = 376) | 6.9% [4.1, 11.5] (n = 376) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1586 | 1320 | 58.2% [54.5, 61.8] (n = 1320) | 61.3% [58.1, 64.5] (n = 1586) | 64.2% [60.1, 68.2] (n = 1320) | 8.8% [6.9, 11.1] (n = 1320) |  |
| mech_steam_golem | Mech | WEAK | 21 | 546 | 509 | 58.0% [51.7, 64.0] (n = 509) | 60.3% [54.5, 65.7] (n = 546) | 11.6% [8.4, 15.9] (n = 509) | 1.2% [0.4, 3.1] (n = 509) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 498 | 444 | 57.4% [51.2, 63.4] (n = 444) | 59.0% [53.6, 64.3] (n = 498) | 43.9% [37.7, 50.3] (n = 444) | 5.0% [2.9, 8.3] (n = 444) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 618 | 465 | 57.0% [50.7, 63.1] (n = 465) | 58.7% [53.6, 63.7] (n = 618) | 46.0% [39.9, 52.3] (n = 465) | 6.7% [4.1, 10.6] (n = 465) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 506 | 440 | 56.6% [50.1, 62.8] (n = 440) | 61.3% [55.7, 66.6] (n = 506) | 31.4% [25.5, 37.9] (n = 440) | 3.9% [2.1, 6.9] (n = 440) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1652 | 1382 | 56.6% [52.9, 60.2] (n = 1382) | 58.2% [55.2, 61.2] (n = 1652) | 23.4% [20.6, 26.6] (n = 1382) | 5.3% [3.9, 7.1] (n = 1382) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 566 | 504 | 56.5% [50.8, 62.2] (n = 504) | 58.0% [52.6, 63.1] (n = 566) | 5.0% [2.9, 8.3] (n = 504) | 1.8% [0.8, 4.2] (n = 504) |  |
| undead_grave_digger | Undead | WEAK | 21 | 536 | 455 | 56.5% [50.3, 62.5] (n = 455) | 59.5% [54.0, 64.8] (n = 536) | 29.0% [23.4, 35.3] (n = 455) | 6.6% [4.0, 10.6] (n = 455) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 544 | 469 | 56.3% [49.9, 62.4] (n = 469) | 57.2% [51.3, 62.9] (n = 544) | 33.9% [28.1, 40.3] (n = 469) | 3.0% [1.5, 5.8] (n = 469) |  |
| knight_iron_charger | Knight | WEAK | 21 | 510 | 441 | 55.8% [49.8, 61.6] (n = 441) | 58.0% [52.4, 63.5] (n = 510) | 7.7% [4.8, 12.2] (n = 441) | 0.9% [0.3, 2.8] (n = 441) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 558 | 472 | 55.5% [49.2, 61.7] (n = 472) | 58.8% [53.2, 64.1] (n = 558) | 77.1% [71.7, 81.7] (n = 472) | 8.7% [5.9, 12.7] (n = 472) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 952 | 565 | 54.9% [49.3, 60.3] (n = 565) | 54.0% [49.7, 58.2] (n = 952) | 52.7% [46.9, 58.5] (n = 565) | 20.7% [16.4, 25.9] (n = 565) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1698 | 1419 | 53.1% [49.6, 56.5] (n = 1419) | 62.7% [59.8, 65.5] (n = 1698) | 4.8% [3.4, 6.6] (n = 1419) | 0.4% [0.1, 1.1] (n = 1419) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 542 | 479 | 53.0% [46.7, 59.3] (n = 479) | 57.4% [51.6, 63.0] (n = 542) | 20.7% [15.9, 26.4] (n = 479) | 4.6% [2.6, 8.0] (n = 479) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1564 | 1304 | 52.8% [49.1, 56.4] (n = 1304) | 58.5% [55.3, 61.6] (n = 1564) | 9.7% [7.6, 12.3] (n = 1304) | 2.2% [1.4, 3.6] (n = 1304) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 508 | 360 | 52.5% [45.6, 59.3] (n = 360) | 59.4% [53.8, 64.8] (n = 508) | 12.2% [8.2, 17.8] (n = 360) | 3.9% [2.0, 7.5] (n = 360) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1030 | 679 | 52.1% [47.0, 57.2] (n = 679) | 53.0% [49.0, 57.0] (n = 1030) | 96.9% [94.5, 98.3] (n = 679) | 16.0% [12.6, 20.1] (n = 669) |  |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 471 | 51.8% [45.6, 58.0] (n = 471) | 53.1% [47.4, 58.7] (n = 548) | 6.4% [4.0, 10.1] (n = 471) | 0.2% [0.0, 1.2] (n = 471) |  |
| mage_battle_mage | Mage | WEAK | 21 | 516 | 448 | 51.6% [45.3, 57.8] (n = 448) | 55.2% [49.6, 60.8] (n = 516) | 29.2% [24.1, 35.0] (n = 448) | 4.2% [2.3, 7.6] (n = 448) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1654 | 1362 | 51.3% [47.8, 54.9] (n = 1362) | 62.2% [59.0, 65.2] (n = 1654) | 15.4% [12.8, 18.5] (n = 1362) | 4.3% [3.1, 6.1] (n = 1362) |  |
| mage_star_sage | Mage | MODERATE | 20 | 402 | 284 | 50.7% [42.6, 58.7] (n = 284) | 50.7% [44.0, 57.5] (n = 402) | 42.6% [34.8, 50.8] (n = 284) | 11.3% [7.0, 17.7] (n = 284) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 580 | 502 | 50.0% [43.9, 56.1] (n = 502) | 54.7% [49.2, 60.0] (n = 580) | 9.6% [6.6, 13.7] (n = 502) | 1.2% [0.4, 3.4] (n = 502) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 512 | 344 | 50.0% [42.7, 57.3] (n = 344) | 56.8% [50.8, 62.7] (n = 512) | 31.1% [25.0, 38.0] (n = 344) | 7.8% [4.8, 12.6] (n = 344) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 362 | 220 | 49.5% [40.4, 58.8] (n = 220) | 48.3% [41.5, 55.3] (n = 362) | 75.0% [66.1, 82.2] (n = 220) | 10.9% [6.5, 17.8] (n = 220) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 306 | 186 | 49.5% [39.8, 59.2] (n = 186) | 42.8% [35.7, 50.2] (n = 306) | 82.8% [73.9, 89.1] (n = 186) | 19.4% [12.9, 28.1] (n = 186) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 280 | 188 | 48.4% [39.5, 57.4] (n = 188) | 46.8% [39.2, 54.6] (n = 280) | 92.6% [85.4, 96.3] (n = 188) | 26.6% [19.4, 35.2] (n = 188) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 378 | 268 | 47.4% [39.7, 55.2] (n = 268) | 53.4% [46.7, 60.0] (n = 378) | 52.2% [43.6, 60.7] (n = 268) | 17.9% [12.4, 25.1] (n = 268) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 440 | 303 | 47.2% [39.2, 55.3] (n = 303) | 50.2% [44.0, 56.4] (n = 440) | 27.4% [21.1, 34.7] (n = 303) | 9.9% [6.2, 15.4] (n = 303) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 210 | 143 | 46.2% [35.2, 57.5] (n = 143) | 35.2% [26.9, 44.6] (n = 210) | 86.0% [76.1, 92.2] (n = 143) | 33.6% [23.8, 44.9] (n = 143) |  |
| mech_signal_relay | Mech | WEAK | 21 | 582 | 368 | 43.8% [36.8, 50.9] (n = 368) | 55.2% [49.6, 60.5] (n = 582) | 28.5% [22.6, 35.3] (n = 368) | 5.2% [2.8, 9.2] (n = 368) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 264 | 165 | 43.6% [33.6, 54.2] (n = 165) | 40.9% [33.7, 48.5] (n = 264) | 87.9% [78.6, 93.5] (n = 165) | 17.0% [10.6, 26.1] (n = 165) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 394 | 270 | 43.3% [35.9, 51.0] (n = 270) | 49.0% [42.7, 55.3] (n = 394) | 27.0% [20.2, 35.1] (n = 270) | 4.8% [2.3, 9.9] (n = 270) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 908 | 629 | 43.1% [37.9, 48.4] (n = 629) | 48.8% [44.4, 53.2] (n = 908) | 26.9% [22.3, 32.0] (n = 629) | 6.2% [4.1, 9.3] (n = 629) |  |
| beast_silverback | Beast | MODERATE | 20 | 394 | 266 | 42.9% [35.0, 51.1] (n = 266) | 49.2% [42.4, 56.1] (n = 394) | 38.0% [30.3, 46.2] (n = 266) | 8.3% [4.9, 13.7] (n = 266) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 180 | 141 | 42.6% [32.3, 53.5] (n = 141) | 26.1% [18.5, 35.5] (n = 180) | 94.3% [86.3, 97.8] (n = 141) | 37.6% [27.7, 48.6] (n = 141) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 298 | 198 | 41.9% [32.8, 51.6] (n = 198) | 41.6% [34.6, 49.0] (n = 298) | 58.6% [48.7, 67.8] (n = 198) | 13.6% [8.3, 21.7] (n = 198) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 292 | 196 | 41.8% [32.8, 51.4] (n = 196) | 36.6% [29.6, 44.3] (n = 292) | 52.6% [43.1, 61.8] (n = 196) | 8.7% [4.8, 15.3] (n = 196) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 286 | 189 | 41.8% [32.9, 51.3] (n = 189) | 47.2% [39.7, 54.9] (n = 286) | 43.9% [34.4, 53.9] (n = 189) | 20.1% [13.4, 29.1] (n = 189) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 196 | 134 | 41.8% [30.8, 53.6] (n = 134) | 32.1% [23.5, 42.2] (n = 196) | 85.1% [75.2, 91.5] (n = 134) | 21.6% [13.8, 32.3] (n = 134) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 406 | 261 | 41.8% [34.1, 49.9] (n = 261) | 50.2% [44.1, 56.4] (n = 406) | 29.1% [22.0, 37.5] (n = 261) | 6.9% [3.7, 12.4] (n = 261) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 254 | 158 | 41.1% [31.2, 51.9] (n = 158) | 36.6% [28.6, 45.5] (n = 254) | 48.1% [37.8, 58.6] (n = 158) | 10.8% [5.8, 19.2] (n = 158) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 188 | 141 | 41.1% [30.6, 52.5] (n = 141) | 28.2% [20.1, 38.0] (n = 188) | 98.6% [92.4, 99.7] (n = 141) | 27.7% [18.9, 38.5] (n = 141) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 326 | 248 | 41.1% [33.3, 49.5] (n = 248) | 42.6% [35.7, 49.9] (n = 326) | 33.5% [25.9, 42.0] (n = 248) | 6.0% [3.1, 11.4] (n = 248) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 298 | 197 | 41.1% [32.0, 50.8] (n = 197) | 50.0% [42.4, 57.6] (n = 298) | 64.0% [54.7, 72.3] (n = 197) | 15.2% [9.8, 22.9] (n = 197) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 352 | 254 | 40.9% [33.2, 49.2] (n = 254) | 46.6% [39.9, 53.4] (n = 352) | 35.0% [26.4, 44.8] (n = 254) | 5.9% [2.8, 12.0] (n = 254) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 270 | 169 | 40.8% [31.6, 50.8] (n = 169) | 40.7% [33.3, 48.6] (n = 270) | 95.3% [88.4, 98.2] (n = 169) | 11.4% [6.5, 19.2] (n = 167) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 288 | 162 | 40.7% [30.9, 51.4] (n = 162) | 42.4% [34.7, 50.4] (n = 288) | 59.3% [48.7, 69.0] (n = 162) | 24.1% [16.3, 34.0] (n = 162) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 196 | 150 | 40.7% [30.4, 51.8] (n = 150) | 28.6% [20.8, 37.9] (n = 196) | 97.3% [90.8, 99.3] (n = 150) | 32.7% [23.2, 43.8] (n = 150) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 212 | 148 | 40.5% [30.1, 51.9] (n = 148) | 32.1% [23.6, 42.0] (n = 212) | 84.5% [74.6, 90.9] (n = 148) | 23.6% [15.5, 34.4] (n = 148) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 298 | 193 | 40.4% [31.2, 50.4] (n = 193) | 47.0% [39.3, 54.8] (n = 298) | 99.0% [94.4, 99.8] (n = 193) | 15.0% [9.5, 23.0] (n = 193) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 280 | 169 | 40.2% [30.4, 50.9] (n = 169) | 42.5% [35.1, 50.2] (n = 280) | 82.8% [73.0, 89.6] (n = 169) | 13.6% [8.0, 22.1] (n = 169) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 324 | 209 | 40.2% [31.0, 50.2] (n = 209) | 48.8% [41.4, 56.2] (n = 324) | 91.9% [85.2, 95.7] (n = 209) | 10.5% [6.2, 17.2] (n = 209) |  |
| mech_logic_core | Mech | MODERATE | 20 | 388 | 253 | 39.5% [31.3, 48.3] (n = 253) | 49.5% [42.4, 56.6] (n = 388) | 47.8% [39.1, 56.7] (n = 253) | 7.5% [4.2, 12.9] (n = 253) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 394 | 274 | 39.1% [31.4, 47.2] (n = 274) | 52.0% [45.4, 58.6] (n = 394) | 3.6% [1.6, 8.2] (n = 274) | 2.2% [0.7, 6.3] (n = 274) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 170 | 123 | 39.0% [28.0, 51.3] (n = 123) | 31.2% [22.4, 41.6] (n = 170) | 100.0% [97.0, 100.0] (n = 123) | 22.8% [14.2, 34.4] (n = 123) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 230 | 193 | 38.9% [29.9, 48.6] (n = 193) | 35.2% [27.2, 44.2] (n = 230) | 35.8% [26.6, 46.0] (n = 193) | 5.7% [2.6, 11.9] (n = 193) |  |
| beast_den_mother | Beast | MODERATE | 20 | 416 | 281 | 38.1% [30.8, 45.9] (n = 281) | 47.6% [41.0, 54.3] (n = 416) | 34.9% [27.1, 43.5] (n = 281) | 2.5% [1.0, 6.4] (n = 279) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 270 | 176 | 38.1% [28.6, 48.5] (n = 176) | 51.5% [43.6, 59.3] (n = 270) | 44.3% [34.6, 54.4] (n = 176) | 8.5% [4.3, 16.1] (n = 176) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 360 | 242 | 38.0% [30.1, 46.6] (n = 242) | 50.0% [43.0, 57.0] (n = 360) | 91.7% [85.6, 95.4] (n = 242) | 11.2% [6.9, 17.5] (n = 242) |  |
| demon_soul_taker | Demon | STRONG | 18 | 254 | 190 | 37.9% [28.8, 47.9] (n = 190) | 35.0% [27.3, 43.6] (n = 254) | 91.6% [84.3, 95.6] (n = 190) | 22.1% [15.0, 31.3] (n = 190) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 136 | 37.5% [27.2, 49.0] (n = 136) | 21.9% [15.2, 30.6] (n = 196) | 95.6% [87.8, 98.5] (n = 136) | 34.6% [24.6, 46.1] (n = 136) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 274 | 169 | 37.3% [28.2, 47.3] (n = 169) | 42.0% [34.3, 50.0] (n = 274) | 92.9% [85.3, 96.7] (n = 169) | 16.6% [10.5, 25.1] (n = 169) |  |
| mage_storm_caller | Mage | STRONG | 18 | 186 | 127 | 37.0% [26.3, 49.2] (n = 127) | 28.0% [20.2, 37.3] (n = 186) | 89.8% [80.1, 95.0] (n = 127) | 24.4% [15.8, 35.7] (n = 127) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 714 | 526 | 36.1% [30.7, 41.9] (n = 526) | 37.7% [33.0, 42.6] (n = 714) | 47.0% [41.1, 52.9] (n = 526) | 8.7% [6.0, 12.7] (n = 526) | low |
| knight_stone_wall | Knight | MODERATE | 19 | 264 | 219 | 36.1% [28.0, 45.0] (n = 219) | 39.4% [32.0, 47.3] (n = 264) | 99.1% [95.0, 99.8] (n = 219) | 9.7% [5.6, 16.2] (n = 217) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 154 | 112 | 35.7% [24.7, 48.5] (n = 112) | 24.7% [16.6, 35.1] (n = 154) | 92.9% [83.0, 97.2] (n = 112) | 25.0% [15.7, 37.3] (n = 112) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 388 | 238 | 35.7% [27.9, 44.4] (n = 238) | 42.8% [35.8, 50.0] (n = 388) | 19.3% [13.4, 27.1] (n = 238) | 0.8% [0.2, 3.0] (n = 238) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 214 | 166 | 35.5% [26.3, 46.0] (n = 166) | 31.3% [23.5, 40.4] (n = 214) | 96.4% [89.9, 98.8] (n = 166) | 14.5% [8.7, 23.0] (n = 166) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 202 | 141 | 35.5% [25.5, 46.9] (n = 141) | 28.7% [20.9, 38.0] (n = 202) | 95.7% [88.4, 98.5] (n = 141) | 29.3% [20.1, 40.6] (n = 140) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 218 | 158 | 35.4% [25.8, 46.4] (n = 158) | 34.4% [26.3, 43.5] (n = 218) | 34.8% [24.9, 46.2] (n = 158) | 13.9% [8.1, 23.0] (n = 158) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 288 | 204 | 35.3% [27.2, 44.3] (n = 204) | 47.2% [39.6, 54.9] (n = 288) | 43.1% [34.1, 52.6] (n = 204) | 18.6% [12.5, 26.8] (n = 204) | low |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 678 | 465 | 35.3% [29.4, 41.6] (n = 465) | 41.3% [36.4, 46.3] (n = 678) | 99.4% [97.5, 99.8] (n = 465) | 20.0% [15.5, 25.4] (n = 465) | low |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 688 | 504 | 34.9% [29.6, 40.7] (n = 504) | 35.5% [31.0, 40.2] (n = 688) | 96.4% [93.4, 98.1] (n = 504) | 11.3% [8.1, 15.5] (n = 504) | low |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 198 | 144 | 34.7% [24.7, 46.2] (n = 144) | 25.8% [18.1, 35.3] (n = 198) | 87.5% [77.9, 93.3] (n = 144) | 29.2% [20.0, 40.4] (n = 144) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 173 | 34.7% [25.8, 44.8] (n = 173) | 47.4% [39.6, 55.4] (n = 272) | 23.1% [15.7, 32.7] (n = 173) | 2.9% [1.0, 8.4] (n = 173) | low |
| undead_plague_bearer | Undead | MODERATE | 19 | 250 | 155 | 34.2% [24.7, 45.2] (n = 155) | 43.2% [34.9, 51.9] (n = 250) | 91.0% [82.5, 95.6] (n = 155) | 15.5% [9.6, 24.1] (n = 155) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 336 | 253 | 34.0% [26.5, 42.4] (n = 253) | 43.5% [36.4, 50.7] (n = 336) | 93.7% [88.0, 96.8] (n = 253) | 11.5% [7.1, 17.9] (n = 253) | low |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 988 | 643 | 33.9% [29.1, 39.0] (n = 643) | 45.6% [41.6, 49.7] (n = 988) | 23.6% [19.4, 28.5] (n = 643) | 5.8% [3.8, 8.7] (n = 643) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 136 | 33.8% [24.0, 45.2] (n = 136) | 30.3% [22.2, 39.9] (n = 188) | 97.1% [89.9, 99.2] (n = 136) | 22.8% [14.7, 33.7] (n = 136) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 264 | 157 | 33.8% [24.9, 43.9] (n = 157) | 45.1% [37.0, 53.4] (n = 264) | 21.0% [13.6, 31.0] (n = 157) | 1.3% [0.2, 6.9] (n = 157) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 164 | 125 | 33.6% [23.3, 45.8] (n = 125) | 23.8% [16.0, 33.8] (n = 164) | 90.4% [80.6, 95.5] (n = 125) | 29.6% [19.9, 41.5] (n = 125) |  |
| mage_chronomancer | Mage | STRONG | 17 | 186 | 143 | 33.6% [24.0, 44.7] (n = 143) | 23.1% [16.1, 32.1] (n = 186) | 94.4% [86.5, 97.8] (n = 143) | 24.5% [16.4, 34.9] (n = 143) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 304 | 185 | 33.5% [25.3, 42.9] (n = 185) | 36.8% [29.9, 44.4] (n = 304) | 100.0% [98.0, 100.0] (n = 185) | 7.1% [3.7, 13.2] (n = 183) | low |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 308 | 224 | 33.5% [26.1, 41.8] (n = 224) | 42.2% [34.8, 50.0] (n = 308) | 83.0% [74.1, 89.3] (n = 224) | 30.2% [22.3, 39.4] (n = 222) | low |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 922 | 596 | 33.1% [28.1, 38.4] (n = 596) | 46.7% [42.5, 51.0] (n = 922) | 26.0% [21.4, 31.2] (n = 596) | 3.6% [2.1, 6.2] (n = 559) | low |
| undead_grave_warden | Undead | STRONG | 18 | 166 | 118 | 33.1% [22.5, 45.6] (n = 118) | 32.5% [23.4, 43.2] (n = 166) | 91.5% [81.8, 96.3] (n = 118) | 14.4% [7.8, 25.2] (n = 118) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 282 | 190 | 32.6% [24.1, 42.5] (n = 190) | 38.7% [31.4, 46.4] (n = 282) | 41.6% [32.1, 51.7] (n = 190) | 11.1% [6.4, 18.4] (n = 190) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 166 | 129 | 32.6% [22.9, 44.0] (n = 129) | 34.3% [25.5, 44.4] (n = 166) | 93.0% [84.4, 97.0] (n = 129) | 18.6% [11.3, 29.1] (n = 129) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 568 | 412 | 32.5% [26.4, 39.3] (n = 412) | 29.6% [24.7, 35.0] (n = 568) | 37.6% [31.3, 44.4] (n = 412) | 15.5% [11.2, 21.1] (n = 412) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 148 | 32.4% [23.0, 43.6] (n = 148) | 22.2% [15.0, 31.6] (n = 198) | 95.3% [88.2, 98.2] (n = 148) | 29.1% [20.1, 40.0] (n = 148) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 306 | 179 | 32.4% [23.7, 42.5] (n = 179) | 36.6% [29.8, 44.0] (n = 306) | 96.6% [90.6, 98.9] (n = 179) | 11.7% [7.0, 19.0] (n = 179) | low |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 284 | 190 | 32.1% [24.0, 41.5] (n = 190) | 45.1% [37.4, 53.0] (n = 284) | 97.9% [92.6, 99.4] (n = 190) | 8.9% [4.7, 16.3] (n = 190) | low |
| undead_banshee | Undead | STRONG | 18 | 214 | 159 | 32.1% [23.1, 42.7] (n = 159) | 29.9% [22.4, 38.7] (n = 214) | 94.3% [87.3, 97.6] (n = 159) | 15.7% [9.4, 25.2] (n = 159) | low |
| mech_field_engineer | Mech | MODERATE | 19 | 244 | 152 | 31.6% [22.3, 42.5] (n = 152) | 36.9% [28.8, 45.7] (n = 244) | 48.0% [37.1, 59.1] (n = 152) | 6.6% [3.0, 13.9] (n = 152) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 292 | 163 | 31.3% [22.7, 41.5] (n = 163) | 35.6% [28.5, 43.4] (n = 292) | 44.8% [34.2, 55.8] (n = 163) | 4.9% [2.0, 11.4] (n = 163) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 320 | 211 | 31.3% [23.5, 40.3] (n = 211) | 33.4% [26.9, 40.6] (n = 320) | 32.7% [24.2, 42.5] (n = 211) | 7.1% [3.7, 13.1] (n = 211) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 280 | 187 | 31.0% [22.8, 40.6] (n = 187) | 37.1% [29.9, 45.0] (n = 280) | 20.9% [13.9, 30.1] (n = 187) | 2.1% [0.6, 7.5] (n = 187) | low |
| undead_ghoul | Undead | MODERATE | 19 | 286 | 217 | 30.9% [22.9, 40.2] (n = 217) | 39.5% [32.3, 47.2] (n = 286) | 96.3% [90.9, 98.6] (n = 217) | 12.4% [7.6, 19.8] (n = 217) | low |
| beast_sabertooth | Beast | MODERATE | 19 | 294 | 205 | 30.7% [23.1, 39.6] (n = 205) | 45.2% [37.4, 53.3] (n = 294) | 35.1% [26.8, 44.4] (n = 205) | 5.9% [2.8, 11.7] (n = 205) | low |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 204 | 144 | 30.6% [21.4, 41.6] (n = 144) | 28.4% [21.0, 37.3] (n = 204) | 93.8% [86.0, 97.3] (n = 144) | 18.1% [11.1, 28.0] (n = 144) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 143 | 30.1% [21.0, 41.0] (n = 143) | 23.8% [16.0, 33.8] (n = 168) | 92.3% [84.0, 96.5] (n = 143) | 19.6% [12.4, 29.5] (n = 143) | low |
| demon_night_terror | Demon | MODERATE | 19 | 292 | 203 | 30.0% [22.3, 39.1] (n = 203) | 45.9% [38.3, 53.6] (n = 292) | 25.1% [17.5, 34.7] (n = 203) | 6.9% [3.6, 12.9] (n = 203) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 210 | 155 | 29.7% [20.8, 40.4] (n = 155) | 22.4% [15.6, 31.0] (n = 210) | 100.0% [97.6, 100.0] (n = 155) | 20.6% [13.3, 30.7] (n = 155) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 192 | 149 | 29.5% [20.7, 40.3] (n = 149) | 17.7% [11.4, 26.5] (n = 192) | 94.6% [87.0, 97.9] (n = 149) | 21.5% [14.0, 31.6] (n = 149) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 129 | 29.5% [19.8, 41.4] (n = 129) | 25.3% [17.3, 35.5] (n = 166) | 95.3% [87.2, 98.4] (n = 129) | 20.9% [13.1, 31.8] (n = 129) | low |
| undead_wraith | Undead | MODERATE | 19 | 294 | 189 | 29.1% [21.3, 38.4] (n = 189) | 36.4% [29.5, 43.9] (n = 294) | 47.1% [37.7, 56.7] (n = 189) | 8.5% [4.5, 15.5] (n = 189) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 648 | 504 | 29.0% [23.8, 34.7] (n = 504) | 29.5% [25.0, 34.4] (n = 648) | 100.0% [99.2, 100.0] (n = 504) | 13.9% [10.0, 18.9] (n = 439) | low |
| spirit_wind_kami | Spirit | STRONG | 18 | 222 | 190 | 28.9% [20.6, 39.0] (n = 190) | 25.2% [18.8, 33.0] (n = 222) | 92.6% [85.5, 96.4] (n = 190) | 15.8% [9.5, 25.0] (n = 190) | low |
| mech_siege_frame | Mech | STRONG | 18 | 212 | 157 | 28.7% [19.9, 39.3] (n = 157) | 29.7% [21.9, 38.9] (n = 212) | 61.1% [50.1, 71.2] (n = 157) | 12.7% [7.1, 21.9] (n = 157) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 268 | 179 | 28.5% [20.9, 37.5] (n = 179) | 38.4% [31.0, 46.5] (n = 268) | 39.1% [30.3, 48.7] (n = 179) | 7.3% [3.6, 14.2] (n = 179) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 172 | 28.5% [20.2, 38.6] (n = 172) | 20.6% [14.0, 29.2] (n = 204) | 90.7% [82.7, 95.2] (n = 172) | 25.6% [17.7, 35.4] (n = 172) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 260 | 176 | 28.4% [20.5, 38.0] (n = 176) | 37.3% [30.1, 45.1] (n = 260) | 48.9% [38.8, 59.0] (n = 176) | 6.3% [3.0, 12.6] (n = 176) | low |
| undead_revenant | Undead | MODERATE | 19 | 272 | 167 | 28.1% [19.5, 38.8] (n = 167) | 42.3% [34.5, 50.5] (n = 272) | 21.6% [14.1, 31.4] (n = 167) | 6.6% [3.0, 13.9] (n = 167) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 290 | 192 | 28.1% [20.4, 37.3] (n = 192) | 39.3% [31.8, 47.4] (n = 290) | 34.9% [25.9, 45.2] (n = 192) | 11.5% [6.6, 19.1] (n = 192) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 168 | 125 | 28.0% [18.6, 39.8] (n = 125) | 20.2% [13.4, 29.4] (n = 168) | 96.8% [89.1, 99.1] (n = 125) | 33.3% [23.0, 45.5] (n = 120) | low |
| celestial_choir_herald | Celestial | STRONG | 18 | 218 | 155 | 27.7% [19.3, 38.2] (n = 155) | 31.2% [23.4, 40.3] (n = 218) | 72.3% [61.6, 80.9] (n = 155) | 11.0% [5.9, 19.5] (n = 155) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 304 | 213 | 27.2% [19.8, 36.2] (n = 213) | 33.9% [26.9, 41.7] (n = 304) | 21.6% [14.5, 30.8] (n = 213) | 2.8% [1.0, 7.8] (n = 213) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 194 | 140 | 27.1% [18.3, 38.2] (n = 140) | 35.6% [26.6, 45.6] (n = 194) | 42.9% [31.9, 54.6] (n = 140) | 7.9% [3.7, 15.7] (n = 140) | low |
| mech_assimilator | Mech | STRONG | 18 | 202 | 160 | 26.9% [18.7, 37.0] (n = 160) | 25.2% [18.1, 34.1] (n = 202) | 91.3% [83.0, 95.7] (n = 160) | 18.8% [12.1, 27.9] (n = 160) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 188 | 153 | 26.8% [18.2, 37.6] (n = 153) | 27.7% [19.7, 37.3] (n = 188) | 96.1% [89.1, 98.7] (n = 153) | 22.9% [14.9, 33.4] (n = 153) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 314 | 202 | 26.7% [18.9, 36.3] (n = 202) | 34.4% [27.6, 41.9] (n = 314) | 38.6% [29.9, 48.1] (n = 202) | 7.9% [4.2, 14.4] (n = 202) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 276 | 221 | 26.7% [19.4, 35.6] (n = 221) | 36.2% [28.7, 44.5] (n = 276) | 27.6% [20.3, 36.3] (n = 221) | 1.4% [0.4, 5.0] (n = 221) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 278 | 159 | 26.4% [17.9, 37.2] (n = 159) | 41.0% [33.6, 48.8] (n = 278) | 42.8% [32.6, 53.6] (n = 159) | 6.3% [2.7, 13.9] (n = 159) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 294 | 179 | 26.3% [18.5, 35.8] (n = 179) | 41.2% [34.1, 48.6] (n = 294) | 39.1% [30.4, 48.6] (n = 179) | 7.4% [3.6, 14.6] (n = 175) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 228 | 168 | 26.2% [18.2, 36.1] (n = 168) | 31.6% [23.9, 40.5] (n = 228) | 95.8% [89.5, 98.4] (n = 168) | 10.2% [5.6, 18.1] (n = 166) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 194 | 138 | 26.1% [17.3, 37.3] (n = 138) | 24.2% [16.9, 33.5] (n = 194) | 95.7% [88.0, 98.5] (n = 138) | 13.0% [7.2, 22.6] (n = 138) | low |
| mech_power_converter | Mech | MODERATE | 19 | 254 | 155 | 25.8% [17.5, 36.3] (n = 155) | 34.3% [27.0, 42.4] (n = 254) | 45.8% [35.6, 56.4] (n = 155) | 9.7% [4.6, 19.1] (n = 155) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 634 | 468 | 25.6% [20.7, 31.4] (n = 468) | 23.0% [18.9, 27.7] (n = 634) | 40.8% [34.8, 47.2] (n = 468) | 9.2% [6.2, 13.5] (n = 468) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 212 | 153 | 25.5% [17.5, 35.6] (n = 153) | 34.9% [26.8, 44.0] (n = 212) | 36.6% [26.8, 47.7] (n = 153) | 5.9% [2.6, 12.7] (n = 153) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 184 | 143 | 25.2% [16.8, 36.0] (n = 143) | 26.6% [19.0, 36.0] (n = 184) | 88.8% [79.4, 94.2] (n = 143) | 16.8% [10.2, 26.5] (n = 143) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 152 | 25.0% [17.0, 35.1] (n = 152) | 24.5% [17.5, 33.1] (n = 200) | 94.7% [87.2, 97.9] (n = 152) | 19.1% [12.2, 28.7] (n = 152) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 160 | 112 | 25.0% [15.9, 37.0] (n = 112) | 20.6% [13.4, 30.5] (n = 160) | 94.6% [85.4, 98.2] (n = 112) | 9.8% [4.7, 19.4] (n = 112) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 152 | 25.0% [16.8, 35.5] (n = 152) | 21.9% [14.9, 30.9] (n = 192) | 96.1% [89.0, 98.6] (n = 152) | 23.0% [15.3, 33.2] (n = 152) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 210 | 147 | 23.1% [15.1, 33.7] (n = 147) | 24.3% [17.4, 32.9] (n = 210) | 37.4% [27.6, 48.4] (n = 147) | 6.8% [2.9, 15.0] (n = 147) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 338 | 211 | 22.7% [15.9, 31.4] (n = 211) | 40.2% [33.3, 47.6] (n = 338) | 15.2% [9.6, 23.2] (n = 211) | 3.3% [1.3, 8.4] (n = 211) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 128 | 22.7% [14.3, 33.9] (n = 128) | 25.0% [17.5, 34.4] (n = 180) | 93.8% [85.0, 97.5] (n = 128) | 19.5% [11.9, 30.4] (n = 128) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 148 | 20.9% [13.3, 31.5] (n = 148) | 17.3% [11.0, 26.3] (n = 196) | 95.9% [88.7, 98.6] (n = 148) | 18.2% [11.1, 28.5] (n = 148) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 212 | 153 | 20.9% [13.5, 30.9] (n = 153) | 29.7% [22.1, 38.7] (n = 212) | 17.6% [10.4, 28.4] (n = 153) | 5.2% [2.0, 12.7] (n = 153) | low |
| mage_alchemist | Mage | STRONG | 18 | 208 | 155 | 20.0% [12.9, 29.7] (n = 155) | 24.0% [17.1, 32.6] (n = 208) | 98.7% [93.0, 99.8] (n = 155) | 14.2% [8.4, 22.9] (n = 155) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 192 | 141 | 17.7% [10.9, 27.5] (n = 141) | 24.5% [17.2, 33.5] (n = 192) | 71.6% [60.4, 80.7] (n = 141) | 5.7% [2.4, 13.0] (n = 141) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 186 | 145 | 16.6% [9.7, 26.8] (n = 145) | 22.0% [15.0, 31.1] (n = 186) | 100.0% [97.4, 100.0] (n = 145) | 13.1% [7.2, 22.6] (n = 145) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 168 | 130 | 14.6% [8.1, 25.0] (n = 130) | 25.0% [17.1, 35.0] (n = 168) | 96.9% [89.5, 99.2] (n = 130) | 4.6% [1.6, 12.7] (n = 130) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 182 | 148 | 11.5% [6.1, 20.6] (n = 148) | 16.5% [10.4, 25.2] (n = 182) | 100.0% [97.5, 100.0] (n = 148) | 6.2% [2.6, 13.9] (n = 146) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 180 | 129 | 10.9% [5.5, 20.3] (n = 129) | 18.3% [11.6, 27.8] (n = 180) | 26.4% [17.2, 38.1] (n = 129) | 4.7% [1.7, 11.9] (n = 129) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 163 | 8.0% [3.9, 15.7] (n = 163) | 21.9% [14.9, 31.0] (n = 192) | 100.0% [97.7, 100.0] (n = 163) | 2.5% [0.7, 8.5] (n = 163) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 732 | 66.1% [61.3, 70.6] (n = 732) | 15.4% [12.2, 19.3] (n = 732) |
| awakening | universal | 834 | 56.0% [51.3, 60.6] (n = 834) | 7.3% [5.3, 10.0] (n = 834) |
| battle-hymn | universal | 1041 | 56.8% [52.8, 60.7] (n = 1041) | 11.5% [9.1, 14.5] (n = 1041) |
| beast-feral-rage | Beast | 87 | 75.9% [61.9, 85.9] (n = 87) | 40.2% [27.9, 54.0] (n = 87) |
| beast-pack-call | Beast | 89 | 58.4% [44.6, 71.1] (n = 89) | 28.1% [17.4, 42.0] (n = 89) |
| beast-savage-bite | Beast | 68 | 51.5% [35.9, 66.7] (n = 68) | 16.2% [7.8, 30.5] (n = 68) |
| berserker-draught | universal | 703 | 59.6% [54.7, 64.3] (n = 703) | 15.6% [12.3, 19.7] (n = 703) |
| celestial-divine-blessing | Celestial | 92 | 66.3% [52.0, 78.2] (n = 92) | 31.5% [20.0, 45.8] (n = 92) |
| celestial-last-light | Celestial | 68 | 54.4% [38.8, 69.2] (n = 68) | 23.5% [12.8, 39.3] (n = 68) |
| celestial-purify | Celestial | 102 | 30.4% [19.7, 43.7] (n = 102) | 15.7% [8.6, 27.0] (n = 102) |
| demon-blood-pact | Demon | 70 | 60.0% [44.4, 73.8] (n = 70) | 45.7% [31.1, 61.1] (n = 70) |
| demon-damnation | Demon | 70 | 34.3% [21.1, 50.5] (n = 70) | 9.4% [3.6, 22.5] (n = 64) |
| demon-hex-of-ruin | Demon | 92 | 68.5% [54.3, 79.9] (n = 92) | 30.4% [19.3, 44.5] (n = 92) |
| dragon-dragonfire | Dragon | 95 | 58.9% [44.7, 71.8] (n = 95) | 17.9% [9.6, 30.9] (n = 95) |
| dragon-dragonscale | Dragon | 86 | 55.8% [40.7, 69.9] (n = 86) | 22.1% [12.4, 36.3] (n = 86) |
| dragon-tyrants-roar | Dragon | 94 | 45.7% [32.8, 59.2] (n = 94) | 18.1% [9.7, 31.2] (n = 94) |
| dual-momentum | universal | 2654 | 77.5% [75.3, 79.6] (n = 2654) | 23.0% [20.9, 25.2] (n = 2654) |
| equal-footing | universal | 781 | 52.5% [47.7, 57.2] (n = 781) | 19.3% [15.7, 23.4] (n = 779) |
| eye-of-calm | universal | 1034 | 49.5% [45.4, 53.7] (n = 1034) | 12.3% [9.8, 15.4] (n = 926) |
| flame-blade | universal | 717 | 73.2% [68.5, 77.5] (n = 717) | 19.1% [15.4, 23.5] (n = 717) |
| focus | universal | 770 | 64.4% [59.6, 68.9] (n = 770) | 17.0% [13.7, 20.9] (n = 770) |
| hex-of-weakness | universal | 750 | 67.3% [62.8, 71.5] (n = 750) | 13.9% [10.9, 17.5] (n = 750) |
| iron-fortress | universal | 750 | 70.5% [65.9, 74.8] (n = 750) | 21.2% [17.4, 25.6] (n = 750) |
| knight-aegis | Knight | 75 | 36.0% [22.7, 51.9] (n = 75) | 13.3% [5.8, 27.6] (n = 75) |
| knight-hold-the-line | Knight | 88 | 55.7% [41.2, 69.2] (n = 88) | 23.9% [13.8, 38.0] (n = 88) |
| knight-rally-banner | Knight | 76 | 57.9% [42.1, 72.3] (n = 76) | 25.0% [14.1, 40.4] (n = 76) |
| lightning-dash | universal | 826 | 71.4% [67.0, 75.5] (n = 826) | 23.6% [19.9, 27.8] (n = 826) |
| mage-arcane-surge | Mage | 107 | 57.0% [43.7, 69.3] (n = 107) | 33.6% [22.3, 47.3] (n = 107) |
| mage-counterspell | Mage | 63 | 52.4% [35.8, 68.4] (n = 63) | 15.9% [7.0, 32.2] (n = 63) |
| mage-transmutation | Mage | 62 | 38.7% [23.7, 56.2] (n = 62) | 12.9% [5.1, 28.9] (n = 62) |
| mech-adaptive-shift | Mech | 104 | 30.8% [20.1, 44.0] (n = 104) | 18.3% [10.2, 30.7] (n = 104) |
| mech-countermeasure | Mech | 90 | 38.9% [26.2, 53.3] (n = 90) | 24.4% [13.7, 39.8] (n = 90) |
| mech-overclock | Mech | 72 | 59.7% [43.7, 73.9] (n = 72) | 22.2% [11.7, 38.1] (n = 72) |
| mirror-curse | universal | 696 | 54.6% [49.3, 59.8] (n = 696) | 11.5% [8.7, 15.1] (n = 696) |
| ninja-assassins-mark | Ninja | 63 | 60.3% [44.5, 74.2] (n = 63) | 20.6% [10.5, 36.7] (n = 63) |
| ninja-shadow-feint | Ninja | 72 | 47.2% [32.0, 63.0] (n = 72) | 33.3% [20.6, 49.1] (n = 72) |
| ninja-smoke-screen | Ninja | 76 | 53.9% [38.7, 68.4] (n = 76) | 18.4% [9.5, 32.6] (n = 76) |
| pirate-broadside | Pirate | 71 | 56.3% [40.6, 70.9] (n = 71) | 15.5% [7.4, 29.5] (n = 71) |
| pirate-plunder | Pirate | 57 | 63.2% [45.3, 78.0] (n = 57) | 36.8% [22.0, 54.7] (n = 57) |
| pirate-victory-rum | Pirate | 68 | 51.5% [35.1, 67.5] (n = 68) | 35.3% [22.0, 51.4] (n = 68) |
| provoke | universal | 1092 | 44.9% [40.8, 49.0] (n = 1092) | 16.8% [14.0, 20.1] (n = 1092) |
| rebound | universal | 1024 | 53.3% [49.2, 57.4] (n = 1024) | 6.0% [4.3, 8.3] (n = 1024) |
| reckless-charge | universal | 773 | 45.7% [41.2, 50.2] (n = 773) | 27.6% [23.5, 32.0] (n = 773) |
| samurai-focused-strike | Samurai | 70 | 47.1% [32.5, 62.3] (n = 70) | 17.1% [8.4, 31.8] (n = 70) |
| samurai-perfect-parry | Samurai | 64 | 45.3% [29.9, 61.7] (n = 64) | 15.6% [7.2, 30.8] (n = 64) |
| samurai-unwavering-blade | Samurai | 71 | 53.5% [38.4, 68.0] (n = 71) | 25.4% [14.5, 40.5] (n = 71) |
| second-wind | universal | 1093 | 61.1% [57.2, 64.9] (n = 1093) | 15.5% [12.8, 18.6] (n = 1093) |
| silencing-seal | universal | 832 | 58.2% [53.5, 62.7] (n = 832) | 7.0% [4.9, 9.9] (n = 811) |
| siphon | universal | 1017 | 70.4% [66.4, 74.1] (n = 1017) | 27.6% [24.1, 31.5] (n = 1017) |
| spell-shield | universal | 748 | 55.7% [50.9, 60.5] (n = 748) | 5.7% [3.8, 8.4] (n = 742) |
| spirit-mind-fog | Spirit | 78 | 43.6% [29.4, 58.9] (n = 78) | 30.8% [18.7, 46.1] (n = 78) |
| spirit-phantom-ward | Spirit | 54 | 53.7% [36.4, 70.1] (n = 54) | 20.8% [9.6, 39.2] (n = 53) |
| spirit-spirit-silence | Spirit | 62 | 30.6% [17.4, 48.2] (n = 62) | 6.5% [1.8, 20.8] (n = 62) |
| time-snare | universal | 668 | 69.8% [64.8, 74.3] (n = 668) | 19.0% [15.2, 23.5] (n = 668) |
| undead-deathless | Undead | 74 | 45.9% [31.0, 61.6] (n = 74) | 9.5% [3.7, 22.3] (n = 74) |
| undead-grave-chill | Undead | 74 | 45.9% [31.4, 61.2] (n = 74) | 16.2% [7.6, 31.2] (n = 74) |
| undead-raise-the-fallen | Undead | 91 | 57.1% [43.1, 70.1] (n = 91) | 20.9% [11.9, 33.9] (n = 91) |
| war-horn | universal | 748 | 59.0% [54.1, 63.6] (n = 748) | 8.7% [6.4, 11.8] (n = 748) |
| weakening-curse | universal | 625 | 69.0% [63.9, 73.6] (n = 625) | 19.5% [15.6, 24.1] (n = 625) |
| winters-grasp | universal | 2564 | 69.7% [67.3, 72.1] (n = 2564) | 16.9% [15.0, 19.0] (n = 2564) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29984 |
| Duels per set | 3: 3669 (45.9%); 4: 2678 (33.5%); 5: 1653 (20.7%) |
| Seat 1 wins the set | 49.8% [49.5, 50.1] (n = 8000) |
| Seat 1 wins a duel | 49.8% [49.7, 50.0] (n = 29984) |
| Initial marker holder wins the set | 50.3% [50.0, 50.6] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.4, 50.7] (n = 29984) |
| Tie-breaks | FINAL_SPEED: 1216 (4.1%); NONE: 28526 (95.1%); PRIORITY_MARKER: 242 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5932 | 4458 | 54.3% [52.4, 56.2] (n = 4458) |
| Celestial | 31512 | 10116 | 7590 | 46.4% [45.0, 47.9] (n = 7590) |
| Demon | 16856 | 5322 | 3947 | 49.0% [46.8, 51.2] (n = 3947) |
| Dragon | 32964 | 11380 | 8565 | 52.8% [51.4, 54.2] (n = 8565) |
| Knight | 31600 | 10100 | 7634 | 52.3% [50.9, 53.8] (n = 7634) |
| Mage | 15364 | 4876 | 3617 | 44.3% [42.1, 46.6] (n = 3617) |
| Mech | 15888 | 5518 | 4174 | 49.6% [47.7, 51.6] (n = 4174) |
| Ninja | 16412 | 5608 | 4174 | 48.9% [46.8, 50.9] (n = 4174) |
| Pirate | 15360 | 5140 | 3832 | 49.7% [47.6, 51.9] (n = 3832) |
| Samurai | 16200 | 5634 | 4261 | 49.9% [47.9, 52.0] (n = 4261) |
| Spirit | 15996 | 5304 | 3942 | 50.9% [48.8, 52.9] (n = 3942) |
| Undead | 15388 | 5070 | 3774 | 48.7% [46.5, 50.9] (n = 3774) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 744 | 8.2% [5.9, 11.2] (n = 744) |
| 2+1+1+1 | 1914 | 25.9% [23.5, 28.4] (n = 1914) |
| 2+2+1 | 2044 | 31.2% [28.6, 33.8] (n = 2044) |
| 3+1+1 | 1398 | 35.8% [32.6, 39.2] (n = 1398) |
| 3+2 | 4934 | 51.8% [50.1, 53.5] (n = 4934) |
| 4+1 | 2786 | 60.3% [57.9, 62.6] (n = 2786) |
| 5 | 2180 | 95.0% [93.6, 96.0] (n = 2180) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9022 |
| partnership qualifies | 3984 |
| two factions with two fighters, not partners | 2994 |

| Deck archetype | Set win rate |
|---|---|
| duo | 60.8% [59.1, 62.4] (n = 3208) |
| pair-duo | 53.0% [51.6, 54.3] (n = 3276) |
| quad | 45.5% [44.0, 47.0] (n = 3220) |
| random | 37.0% [35.3, 38.6] (n = 3188) |
| ready | 53.8% [52.3, 55.3] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59968 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15329 | 25.6% | 14856 | 390 | 83 | 39.2% [38.2, 40.3] (n = 15329) |
| tier II | 25946 | 43.3% | 25319 | 627 | 0 | 57.7% [56.9, 58.4] (n = 25946) |
| tier III | 7823 | 13.0% | 7587 | 236 | 0 | 81.1% [79.9, 82.3] (n = 7823) |
| partnership | 14541 | 24.2% | 14197 | 333 | 11 | 54.9% [53.8, 56.0] (n = 14541) |
| pair same-faction | 13750 | 22.9% | 13323 | 417 | 10 | 56.9% [56.1, 57.7] (n = 13750) |
| pair cross-faction | 9872 | 16.5% | 9566 | 273 | 33 | 39.6% [38.4, 40.8] (n = 9872) |
| chain 1-faction | 10444 | 17.4% | 10110 | 334 | 0 | 78.1% [77.1, 79.1] (n = 10444) |
| chain 2-faction | 167 | 0.3% | 163 | 4 | 0 | 44.3% [34.5, 54.6] (n = 167) |
| chain 3-faction | 176 | 0.3% | 174 | 2 | 0 | 34.1% [25.4, 43.9] (n = 176) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 23622 / 10787 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 339 (3.1%); pair same-faction: 10444 (96.8%) |
| Most selected synergies | dragon-roost-ii (4005), celestial-host-ii (3626), knight-guard-ii (3443), knight-guard-i (2152), dragon-roost-i (2132), celestial-host-i (2038), wing-and-claw (2005), beast-wild-pack-ii (2002) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6773 (11.3%); 1: 18816 (31.4%); 2: 23905 (39.9%); 3: 10474 (17.5%) |
| Duel win rate with 0 synergies | 18.1% [16.9, 19.5] (n = 6773) |
| Duel win rate with 1 synergies | 42.4% [41.7, 43.2] (n = 18816) |
| Duel win rate with 2 synergies | 62.6% [62.0, 63.3] (n = 23905) |
| Duel win rate with 3 synergies | 55.4% [54.1, 56.6] (n = 10474) |
| Applied effects on a fighter | mean 3.20, sd 1.60 |
| Own sources with an applied effect | mean 2.37, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 24.6% [24.1, 25.0] (n = 53195) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 224; magic card: 115; own ability: 224; own magic: 115 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1194 (4.0%); no counter: 10199 (34.0%); one side's counter bonus applied: 18591 (62.0%) |
| The sole counter bonus wins the duel | 69.3% [68.3, 70.2] (n = 18591) |
| Counter cycle | normal: 29204 (97.4%); reversed: 780 (2.6%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.5% [33.2, 33.8] (n = 59968) |
| Side with magic wins | 58.6% [57.8, 59.3] (n = 20093) |
| Own magic decided the duel | 16.1% [15.4, 16.8] (n = 19978) |
| Suppressed committed magic | armor-shatter: 14; awakening: 10; battle-hymn: 12; beast-feral-rage: 2; berserker-draught: 10; celestial-last-light: 2; celestial-purify: 4; demon-blood-pact: 4; demon-damnation: 2; demon-hex-of-ruin: 6; dragon-dragonfire: 5; dragon-dragonscale: 7; dragon-tyrants-roar: 8; dual-momentum: 45; equal-footing: 12; eye-of-calm: 7; flame-blade: 5; focus: 9; hex-of-weakness: 21; iron-fortress: 6; knight-aegis: 2; knight-hold-the-line: 4; knight-rally-banner: 4; lightning-dash: 20; mage-arcane-surge: 2; mage-counterspell: 2; mech-adaptive-shift: 8; mech-countermeasure: 2; mech-overclock: 1; mirror-curse: 14; ninja-assassins-mark: 4; ninja-smoke-screen: 2; pirate-broadside: 6; pirate-plunder: 2; pirate-victory-rum: 4; provoke: 21; rebound: 14; reckless-charge: 13; samurai-focused-strike: 2; samurai-perfect-parry: 2; samurai-unwavering-blade: 2; second-wind: 26; silencing-seal: 10; siphon: 12; spell-shield: 8; spirit-mind-fog: 5; spirit-phantom-ward: 2; spirit-spirit-silence: 4; time-snare: 19; undead-grave-chill: 6; undead-raise-the-fallen: 4; war-horn: 4; weakening-curse: 14; winters-grasp: 30 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 493 | 60.2% [54.4, 65.8] (n = 493) |
| awakening | 546 | 50.7% [45.1, 56.4] (n = 546) |
| battle-hymn | 759 | 48.2% [43.4, 53.1] (n = 759) |
| beast-feral-rage | 149 | 74.5% [63.8, 82.9] (n = 149) |
| beast-pack-call | 161 | 72.7% [62.3, 81.1] (n = 161) |
| beast-savage-bite | 110 | 63.6% [50.8, 74.8] (n = 110) |
| berserker-draught | 432 | 58.3% [51.9, 64.5] (n = 432) |
| celestial-divine-blessing | 152 | 69.7% [59.0, 78.7] (n = 152) |
| celestial-last-light | 114 | 58.8% [46.2, 70.3] (n = 114) |
| celestial-purify | 142 | 43.7% [33.4, 54.5] (n = 142) |
| demon-blood-pact | 132 | 77.3% [66.2, 85.5] (n = 132) |
| demon-damnation | 102 | 46.1% [33.5, 59.2] (n = 102) |
| demon-hex-of-ruin | 157 | 71.3% [61.1, 79.8] (n = 157) |
| dragon-dragonfire | 149 | 61.7% [51.0, 71.5] (n = 149) |
| dragon-dragonscale | 151 | 68.9% [58.1, 77.9] (n = 151) |
| dragon-tyrants-roar | 185 | 60.5% [50.9, 69.4] (n = 185) |
| dual-momentum | 2304 | 77.9% [75.6, 80.0] (n = 2304) |
| equal-footing | 513 | 48.1% [42.3, 54.1] (n = 513) |
| eye-of-calm | 751 | 37.8% [33.3, 42.6] (n = 751) |
| flame-blade | 457 | 61.3% [55.1, 67.1] (n = 457) |
| focus | 467 | 60.6% [54.6, 66.3] (n = 467) |
| hex-of-weakness | 447 | 56.2% [49.8, 62.3] (n = 447) |
| iron-fortress | 487 | 63.7% [57.8, 69.1] (n = 487) |
| knight-aegis | 124 | 54.8% [42.7, 66.5] (n = 124) |
| knight-hold-the-line | 116 | 67.2% [55.0, 77.5] (n = 116) |
| knight-rally-banner | 138 | 71.7% [61.1, 80.4] (n = 138) |
| lightning-dash | 532 | 62.0% [56.1, 67.6] (n = 532) |
| mage-arcane-surge | 148 | 64.2% [53.2, 73.9] (n = 148) |
| mage-counterspell | 104 | 63.5% [50.5, 74.7] (n = 104) |
| mage-transmutation | 112 | 49.1% [36.7, 61.6] (n = 112) |
| mech-adaptive-shift | 146 | 52.7% [41.8, 63.5] (n = 146) |
| mech-countermeasure | 146 | 62.3% [51.4, 72.2] (n = 146) |
| mech-overclock | 136 | 66.2% [55.3, 75.5] (n = 136) |
| mirror-curse | 413 | 43.8% [37.5, 50.4] (n = 413) |
| ninja-assassins-mark | 122 | 71.3% [60.3, 80.3] (n = 122) |
| ninja-shadow-feint | 127 | 68.5% [57.0, 78.1] (n = 127) |
| ninja-smoke-screen | 116 | 63.8% [51.1, 74.8] (n = 116) |
| pirate-broadside | 124 | 58.9% [47.2, 69.7] (n = 124) |
| pirate-plunder | 101 | 75.2% [61.9, 85.1] (n = 101) |
| pirate-victory-rum | 113 | 60.2% [47.8, 71.4] (n = 113) |
| provoke | 797 | 34.3% [29.9, 38.9] (n = 797) |
| rebound | 757 | 40.7% [36.0, 45.5] (n = 757) |
| reckless-charge | 477 | 45.3% [39.1, 51.7] (n = 477) |
| samurai-focused-strike | 127 | 65.4% [54.4, 74.9] (n = 127) |
| samurai-perfect-parry | 150 | 72.7% [61.8, 81.4] (n = 150) |
| samurai-unwavering-blade | 131 | 70.2% [58.8, 79.6] (n = 131) |
| second-wind | 769 | 56.6% [51.7, 61.3] (n = 769) |
| silencing-seal | 500 | 45.8% [39.8, 51.9] (n = 500) |
| siphon | 725 | 63.6% [58.7, 68.2] (n = 725) |
| spell-shield | 465 | 50.3% [44.1, 56.5] (n = 465) |
| spirit-mind-fog | 123 | 65.0% [52.2, 76.0] (n = 123) |
| spirit-phantom-ward | 95 | 80.0% [65.7, 89.3] (n = 95) |
| spirit-spirit-silence | 124 | 64.5% [52.4, 75.0] (n = 124) |
| time-snare | 392 | 62.8% [56.1, 68.9] (n = 392) |
| undead-deathless | 123 | 54.5% [42.8, 65.7] (n = 123) |
| undead-grave-chill | 130 | 73.8% [62.1, 83.0] (n = 130) |
| undead-raise-the-fallen | 120 | 65.0% [52.8, 75.5] (n = 120) |
| war-horn | 472 | 55.1% [49.2, 60.9] (n = 472) |
| weakening-curse | 371 | 60.9% [53.8, 67.6] (n = 371) |
| winters-grasp | 1067 | 64.1% [60.1, 67.9] (n = 1067) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 770 (2.6%); chaotic-battlefield: 882 (2.9%); cherry-blossom-court: 872 (2.9%); dimensional-rift: 778 (2.6%); dragons-peak: 887 (3.0%); even-ground: 759 (2.5%); fateful-clash: 884 (2.9%); fortress-ruins: 889 (3.0%); gamblers-moon: 900 (3.0%); hailstorm: 851 (2.8%); heavens-gate: 869 (2.9%); heavy-fog: 755 (2.5%); infernal-eclipse: 878 (2.9%); inverted-realm: 795 (2.7%); knights-kingdom: 905 (3.0%); lantern-festival: 886 (3.0%); ley-line-convergence: 834 (2.8%); meteor-shower: 849 (2.8%); mountain-pass: 819 (2.7%); null-field: 813 (2.7%); quicksand: 891 (3.0%); restless-graveyard: 831 (2.8%); sacred-ground: 842 (2.8%); scorching-sun: 779 (2.6%); scrap-foundry: 934 (3.1%); severed-bonds: 631 (2.1%); silent-sanctum: 780 (2.6%); smugglers-cove: 789 (2.6%); starlit-night: 779 (2.6%); tailwind: 909 (3.0%); titans-forge: 831 (2.8%); underdogs-arena: 751 (2.5%); untamed-wilds: 807 (2.7%); war-drums: 745 (2.5%); wild-surge: 887 (3.0%); wind-festival: 923 (3.1%) |
| Chosen by the previous loser | blood-moon: 562; chaotic-battlefield: 614; cherry-blossom-court: 632; dimensional-rift: 586; dragons-peak: 619; even-ground: 547; fateful-clash: 648; fortress-ruins: 653; gamblers-moon: 636; hailstorm: 607; heavens-gate: 613; heavy-fog: 543; infernal-eclipse: 666; inverted-realm: 619; knights-kingdom: 689; lantern-festival: 646; ley-line-convergence: 646; meteor-shower: 613; mountain-pass: 583; null-field: 585; quicksand: 679; restless-graveyard: 611; sacred-ground: 626; scorching-sun: 591; scrap-foundry: 706; severed-bonds: 411; silent-sanctum: 596; smugglers-cove: 533; starlit-night: 579; tailwind: 665; titans-forge: 647; underdogs-arena: 567; untamed-wilds: 555; war-drums: 565; wild-surge: 683; wind-festival: 663 |
| The chooser wins the duel | 38.4% [37.4, 39.4] (n = 21984) |
| The winner of duel 1 wins the set | 75.6% [74.3, 76.9] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.23, sd 0.93; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 38.3% [36.8, 39.9] (n = 7579) | 63.3% [61.8, 64.8] (n = 7879) | mean 6.66, sd 5.16 | 20.0% [17.8, 22.4] (n = 2352) |
| high-risk | 38.8% [36.7, 40.9] (n = 3813) | 61.6% [59.6, 63.5] (n = 3876) | mean 7.62, sd 6.49 | 10.7% [8.4, 13.5] (n = 1169) |
| special-mechanic | 37.6% [35.9, 39.4] (n = 5827) | 63.5% [61.9, 65.2] (n = 6131) | mean 6.37, sd 4.81 | 14.8% [12.7, 17.2] (n = 1938) |
| universal-stat | 39.1% [37.1, 41.1] (n = 4765) | 63.4% [61.6, 65.3] (n = 4930) | mean 6.90, sd 5.20 | 39.8% [36.4, 43.3] (n = 1596) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 770 | 562 | 40.0% [34.9, 45.4] (n = 562) | 60.8% [55.3, 66.1] (n = 610) | – |
| heavy-fog | universal-stat | 755 | 543 | 34.8% [29.1, 40.9] (n = 543) | 64.1% [58.5, 69.3] (n = 579) | – |
| knights-kingdom | faction | 905 | 689 | 39.6% [34.9, 44.6] (n = 689) | 68.6% [63.7, 73.1] (n = 697) | 78.3% [69.2, 85.3] (n = 180) |
| wind-festival | faction | 923 | 663 | 41.0% [36.4, 45.9] (n = 663) | 66.6% [61.7, 71.2] (n = 719) | 56.0% [44.6, 66.8] (n = 141) |
| chaotic-battlefield | special-mechanic | 882 | 614 | 39.9% [34.6, 45.4] (n = 614) | 61.2% [56.3, 65.9] (n = 699) | – |
| hailstorm | universal-stat | 851 | 607 | 40.9% [35.5, 46.4] (n = 607) | 64.3% [58.9, 69.3] (n = 635) | – |
| tailwind | universal-stat | 909 | 665 | 35.3% [30.4, 40.6] (n = 665) | 64.2% [59.1, 68.9] (n = 703) | – |
| fortress-ruins | universal-stat | 889 | 653 | 38.4% [33.3, 43.8] (n = 653) | 65.1% [60.2, 69.8] (n = 674) | – |
| scorching-sun | universal-stat | 779 | 591 | 40.1% [34.7, 45.7] (n = 591) | 58.5% [52.7, 64.1] (n = 600) | – |
| starlit-night | universal-stat | 779 | 579 | 41.1% [35.7, 46.7] (n = 579) | 64.4% [58.9, 69.5] (n = 578) | – |
| war-drums | universal-stat | 745 | 565 | 42.1% [37.0, 47.4] (n = 565) | 66.1% [60.4, 71.3] (n = 551) | – |
| smugglers-cove | faction | 789 | 533 | 38.6% [33.0, 44.6] (n = 533) | 58.8% [53.5, 63.9] (n = 597) | 73.3% [59.6, 83.6] (n = 101) |
| ley-line-convergence | faction | 834 | 646 | 36.8% [32.0, 42.0] (n = 646) | 68.5% [63.2, 73.3] (n = 625) | 68.5% [55.0, 79.5] (n = 92) |
| cherry-blossom-court | faction | 872 | 632 | 39.7% [34.5, 45.1] (n = 632) | 59.0% [53.9, 63.9] (n = 668) | 62.6% [49.4, 74.2] (n = 99) |
| infernal-eclipse | faction | 878 | 666 | 32.4% [27.8, 37.5] (n = 666) | 65.0% [59.8, 69.9] (n = 638) | 54.5% [42.7, 65.7] (n = 112) |
| restless-graveyard | faction | 831 | 611 | 35.7% [30.5, 41.2] (n = 611) | 62.6% [57.2, 67.7] (n = 647) | 63.5% [49.1, 75.8] (n = 85) |
| untamed-wilds | faction | 807 | 555 | 42.0% [36.4, 47.8] (n = 555) | 62.2% [56.9, 67.2] (n = 611) | 77.2% [64.4, 86.3] (n = 114) |
| heavens-gate | faction | 869 | 613 | 44.9% [39.4, 50.4] (n = 613) | 59.0% [53.6, 64.2] (n = 661) | 59.0% [49.9, 67.5] (n = 200) |
| scrap-foundry | faction | 934 | 706 | 35.1% [30.3, 40.2] (n = 706) | 63.2% [58.0, 68.0] (n = 698) | 59.5% [48.2, 69.9] (n = 126) |
| dragons-peak | faction | 887 | 619 | 37.0% [31.8, 42.5] (n = 619) | 62.7% [57.6, 67.5] (n = 664) | 64.8% [55.7, 73.0] (n = 219) |
| lantern-festival | faction | 886 | 646 | 37.9% [32.9, 43.3] (n = 646) | 62.8% [57.5, 67.9] (n = 654) | 69.0% [56.1, 79.5] (n = 116) |
| inverted-realm | special-mechanic | 795 | 619 | 35.4% [30.4, 40.7] (n = 619) | 65.0% [59.4, 70.2] (n = 626) | – |
| silent-sanctum | special-mechanic | 780 | 596 | 38.1% [32.9, 43.6] (n = 596) | 61.0% [55.1, 66.6] (n = 572) | – |
| null-field | special-mechanic | 813 | 585 | 37.3% [32.3, 42.5] (n = 585) | 69.4% [64.6, 73.8] (n = 630) | – |
| severed-bonds | special-mechanic | 631 | 411 | 26.3% [20.9, 32.4] (n = 411) | 62.4% [56.2, 68.1] (n = 502) | – |
| even-ground | special-mechanic | 759 | 547 | 39.9% [34.2, 45.8] (n = 547) | 60.9% [55.5, 66.0] (n = 598) | – |
| quicksand | special-mechanic | 891 | 679 | 36.8% [31.9, 42.0] (n = 679) | 61.3% [56.4, 65.9] (n = 684) | – |
| sacred-ground | special-mechanic | 842 | 626 | 39.8% [34.6, 45.2] (n = 626) | 66.8% [61.7, 71.6] (n = 648) | – |
| underdogs-arena | special-mechanic | 751 | 567 | 41.4% [36.0, 47.1] (n = 567) | 68.8% [63.4, 73.8] (n = 571) | – |
| mountain-pass | special-mechanic | 819 | 583 | 38.4% [33.2, 44.0] (n = 583) | 58.6% [53.3, 63.6] (n = 601) | – |
| wild-surge | high-risk | 887 | 683 | 40.7% [36.0, 45.5] (n = 683) | 61.1% [56.1, 65.9] (n = 656) | – |
| titans-forge | high-risk | 831 | 647 | 38.6% [33.5, 44.1] (n = 647) | 62.3% [56.9, 67.5] (n = 624) | – |
| fateful-clash | high-risk | 884 | 648 | 39.0% [34.0, 44.3] (n = 648) | 58.2% [53.0, 63.1] (n = 650) | – |
| dimensional-rift | high-risk | 778 | 586 | 38.2% [33.2, 43.5] (n = 586) | 61.9% [56.9, 66.7] (n = 583) | – |
| meteor-shower | high-risk | 849 | 613 | 39.2% [34.1, 44.4] (n = 613) | 65.2% [60.4, 69.7] (n = 641) | – |
| gamblers-moon | high-risk | 900 | 636 | 36.9% [32.6, 41.5] (n = 636) | 60.8% [56.4, 65.0] (n = 722) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.48, sd 5.93; max 80 |
| Loser's power | mean 30.68, sd 5.03 |
| Margin | mean 6.80, sd 5.35; max 47 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 14 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 58.3% [57.7, 58.9] (n = 28827) |
| strength MODERATE | 46.2% [45.4, 47.0] (n = 20060) |
| strength STRONG | 37.4% [35.9, 38.9] (n = 7107) |
| strength EXCEPTIONAL | 31.8% [29.9, 33.8] (n = 3974) |
| stat total 15 | 27.9% [25.1, 30.9] (n = 1672) |
| stat total 16 | 34.6% [32.0, 37.3] (n = 2302) |
| stat total 17 | 34.4% [31.1, 37.9] (n = 1343) |
| stat total 18 | 38.1% [36.4, 39.8] (n = 5764) |
| stat total 19 | 42.8% [41.8, 43.9] (n = 12601) |
| stat total 20 | 51.8% [50.4, 53.2] (n = 7459) |
| stat total 21 | 58.0% [57.3, 58.6] (n = 26139) |
| stat total 22 | 61.3% [58.8, 63.8] (n = 2688) |
| submitted stance ATTACK | 56.2% [55.5, 56.9] (n = 24364) |
| submitted stance DEFENSE | 51.1% [50.3, 52.0] (n = 19150) |
| submitted stance SPEED | 39.5% [38.5, 40.4] (n = 16454) |
| Own ability decisive (all fighters) | 8.6% [8.3, 8.9] (n = 59744) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_iron_rhino | Beast | WEAK | 21 | 456 | 396 | 72.0% [65.8, 77.4] (n = 396) | 64.7% [59.4, 69.7] (n = 456) | 75.0% [68.5, 80.5] (n = 396) | 11.9% [8.1, 17.0] (n = 396) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 400 | 307 | 68.7% [61.2, 75.4] (n = 307) | 61.0% [54.9, 66.8] (n = 400) | 83.1% [76.2, 88.3] (n = 307) | 13.4% [8.9, 19.7] (n = 307) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 518 | 403 | 67.2% [60.9, 73.1] (n = 403) | 62.0% [56.8, 66.9] (n = 518) | 34.7% [28.5, 41.6] (n = 403) | 15.6% [11.3, 21.2] (n = 403) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 1452 | 1142 | 65.6% [62.0, 69.0] (n = 1142) | 61.6% [58.6, 64.6] (n = 1452) | 69.6% [66.0, 73.0] (n = 1142) | 7.8% [6.0, 10.1] (n = 1142) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 488 | 397 | 64.7% [58.1, 70.9] (n = 397) | 58.6% [53.2, 63.8] (n = 488) | 71.5% [65.2, 77.1] (n = 397) | 12.1% [8.2, 17.6] (n = 397) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 482 | 389 | 64.5% [58.2, 70.4] (n = 389) | 59.5% [54.1, 64.7] (n = 482) | 75.1% [69.2, 80.1] (n = 389) | 7.7% [4.8, 12.1] (n = 389) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 498 | 391 | 64.5% [57.6, 70.7] (n = 391) | 63.7% [58.3, 68.7] (n = 498) | 13.8% [9.4, 19.9] (n = 391) | 1.8% [0.7, 4.6] (n = 391) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1358 | 1076 | 64.4% [60.4, 68.2] (n = 1076) | 61.9% [58.7, 65.1] (n = 1358) | 29.4% [25.6, 33.4] (n = 1076) | 8.3% [6.3, 10.8] (n = 1076) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 526 | 424 | 64.2% [57.7, 70.1] (n = 424) | 64.1% [58.8, 69.0] (n = 526) | 25.9% [20.7, 32.0] (n = 424) | 3.5% [1.8, 6.8] (n = 424) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 482 | 381 | 64.0% [57.1, 70.4] (n = 381) | 53.3% [47.9, 58.6] (n = 482) | 92.1% [87.3, 95.2] (n = 381) | 14.2% [10.0, 19.7] (n = 381) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1324 | 1059 | 63.9% [59.9, 67.7] (n = 1059) | 61.4% [58.2, 64.5] (n = 1324) | 14.1% [11.5, 17.2] (n = 1059) | 2.5% [1.6, 4.2] (n = 1059) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 632 | 515 | 63.9% [58.0, 69.3] (n = 515) | 65.0% [60.5, 69.3] (n = 632) | 5.0% [3.0, 8.3] (n = 515) | 1.4% [0.5, 3.5] (n = 515) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 458 | 357 | 63.9% [56.6, 70.5] (n = 357) | 59.2% [53.2, 64.9] (n = 458) | 68.9% [62.9, 74.4] (n = 357) | 12.9% [8.9, 18.3] (n = 357) | high |
| spirit_mist_maiden | Spirit | WEAK | 21 | 458 | 376 | 63.8% [57.1, 70.1] (n = 376) | 62.0% [56.4, 67.3] (n = 458) | 21.0% [15.8, 27.3] (n = 376) | 8.8% [5.6, 13.5] (n = 376) | high |
| beast_wild_boar | Beast | WEAK | 21 | 518 | 437 | 63.2% [56.6, 69.3] (n = 437) | 63.7% [58.6, 68.5] (n = 518) | 17.8% [13.4, 23.3] (n = 437) | 4.3% [2.4, 7.9] (n = 437) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 524 | 430 | 62.8% [56.7, 68.5] (n = 430) | 60.5% [55.2, 65.6] (n = 524) | 64.9% [58.8, 70.5] (n = 430) | 8.1% [5.3, 12.2] (n = 430) | high |
| beast_cave_bear | Beast | WEAK | 21 | 534 | 427 | 62.5% [56.2, 68.4] (n = 427) | 58.8% [53.9, 63.5] (n = 534) | 69.1% [63.3, 74.4] (n = 427) | 8.4% [5.5, 12.8] (n = 427) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 480 | 378 | 62.4% [55.6, 68.8] (n = 378) | 59.4% [53.5, 65.0] (n = 480) | 29.4% [23.4, 36.1] (n = 378) | 5.6% [3.1, 9.7] (n = 378) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 426 | 342 | 62.3% [55.6, 68.5] (n = 342) | 59.4% [53.4, 65.1] (n = 426) | 26.6% [20.7, 33.4] (n = 342) | 5.4% [2.8, 10.1] (n = 334) | high |
| undead_restless_shade | Undead | WEAK | 21 | 448 | 353 | 61.5% [54.6, 67.9] (n = 353) | 55.6% [49.7, 61.3] (n = 448) | 61.8% [54.2, 68.8] (n = 353) | 6.8% [4.1, 11.0] (n = 353) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 508 | 399 | 61.4% [55.3, 67.1] (n = 399) | 58.9% [53.4, 64.1] (n = 508) | 34.3% [28.2, 41.0] (n = 399) | 7.8% [4.9, 12.1] (n = 399) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 1022 | 698 | 61.2% [56.2, 66.0] (n = 698) | 53.7% [49.9, 57.5] (n = 1022) | 55.2% [49.9, 60.3] (n = 698) | 18.8% [15.0, 23.2] (n = 698) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 528 | 419 | 61.1% [54.8, 67.0] (n = 419) | 62.5% [57.2, 67.5] (n = 528) | 66.1% [59.8, 71.9] (n = 419) | 9.5% [6.4, 13.9] (n = 419) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 542 | 429 | 61.1% [54.6, 67.2] (n = 429) | 64.2% [59.0, 69.1] (n = 542) | 5.6% [3.3, 9.4] (n = 429) | 1.2% [0.4, 3.5] (n = 429) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 506 | 404 | 60.9% [54.3, 67.1] (n = 404) | 58.9% [53.7, 63.9] (n = 506) | 43.6% [37.1, 50.3] (n = 404) | 5.7% [3.4, 9.5] (n = 404) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 354 | 276 | 59.4% [51.1, 67.2] (n = 276) | 50.0% [43.4, 56.6] (n = 354) | 81.5% [73.9, 87.3] (n = 276) | 19.2% [13.5, 26.5] (n = 276) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 560 | 467 | 59.3% [53.4, 65.0] (n = 467) | 60.0% [54.8, 65.0] (n = 560) | 29.3% [23.7, 35.7] (n = 467) | 1.1% [0.4, 3.2] (n = 467) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 452 | 376 | 59.0% [51.9, 65.8] (n = 376) | 58.2% [52.3, 63.8] (n = 452) | 9.8% [6.5, 14.6] (n = 376) | 1.1% [0.3, 3.8] (n = 376) |  |
| knight_iron_charger | Knight | WEAK | 21 | 436 | 363 | 58.7% [51.8, 65.2] (n = 363) | 60.3% [54.9, 65.5] (n = 436) | 4.4% [2.1, 9.0] (n = 363) | 0.0% [0.0, 1.0] (n = 363) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 482 | 386 | 58.5% [52.0, 64.8] (n = 386) | 58.1% [52.9, 63.1] (n = 482) | 6.2% [3.7, 10.3] (n = 386) | 0.5% [0.1, 2.9] (n = 386) |  |
| mech_signal_relay | Mech | WEAK | 21 | 512 | 378 | 58.2% [51.7, 64.5] (n = 378) | 55.7% [50.1, 61.1] (n = 512) | 51.9% [44.8, 58.8] (n = 378) | 8.5% [5.2, 13.4] (n = 378) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 524 | 420 | 57.6% [51.4, 63.6] (n = 420) | 58.8% [53.4, 63.9] (n = 524) | 45.7% [39.2, 52.4] (n = 420) | 4.3% [2.4, 7.6] (n = 420) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 496 | 386 | 57.3% [50.9, 63.4] (n = 386) | 56.3% [50.8, 61.6] (n = 496) | 9.6% [6.3, 14.3] (n = 386) | 2.6% [1.1, 5.9] (n = 386) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1432 | 1224 | 57.2% [53.5, 60.8] (n = 1224) | 59.6% [56.4, 62.6] (n = 1432) | 31.1% [27.5, 35.0] (n = 1224) | 5.7% [4.2, 7.8] (n = 1224) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 444 | 353 | 56.9% [49.9, 63.7] (n = 353) | 55.6% [50.0, 61.2] (n = 444) | 15.6% [10.4, 22.7] (n = 353) | 2.3% [0.9, 5.7] (n = 353) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 520 | 397 | 56.9% [50.5, 63.1] (n = 397) | 59.6% [54.2, 64.8] (n = 520) | 35.8% [29.8, 42.2] (n = 397) | 4.5% [2.5, 8.1] (n = 397) |  |
| beast_silverback | Beast | MODERATE | 20 | 420 | 306 | 56.9% [49.2, 64.2] (n = 306) | 53.6% [47.2, 59.9] (n = 420) | 23.9% [18.2, 30.6] (n = 306) | 4.9% [2.6, 9.0] (n = 306) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 502 | 412 | 56.8% [50.1, 63.3] (n = 412) | 59.0% [53.3, 64.4] (n = 502) | 34.2% [27.8, 41.2] (n = 412) | 10.2% [6.8, 15.0] (n = 412) |  |
| undead_bone_archer | Undead | WEAK | 21 | 392 | 319 | 56.4% [48.7, 63.8] (n = 319) | 58.9% [52.4, 65.2] (n = 392) | 37.6% [30.1, 45.8] (n = 319) | 6.3% [3.5, 11.0] (n = 319) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1096 | 787 | 56.3% [51.6, 60.9] (n = 787) | 48.9% [45.2, 52.7] (n = 1096) | 95.2% [92.7, 96.8] (n = 787) | 10.6% [8.0, 13.8] (n = 775) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 452 | 368 | 56.3% [49.4, 62.9] (n = 368) | 59.1% [53.2, 64.7] (n = 452) | 10.9% [7.1, 16.2] (n = 368) | 1.6% [0.6, 4.7] (n = 368) |  |
| mech_gear_scout | Mech | WEAK | 21 | 460 | 377 | 56.0% [49.5, 62.2] (n = 377) | 59.1% [53.6, 64.5] (n = 460) | 73.2% [66.2, 79.2] (n = 377) | 5.6% [3.1, 9.7] (n = 377) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 550 | 436 | 56.0% [49.4, 62.3] (n = 436) | 61.5% [56.2, 66.5] (n = 550) | 33.9% [27.9, 40.5] (n = 436) | 7.3% [4.7, 11.3] (n = 436) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1366 | 1081 | 55.9% [51.9, 59.8] (n = 1081) | 60.1% [56.9, 63.3] (n = 1366) | 20.5% [17.4, 24.0] (n = 1081) | 2.6% [1.6, 4.2] (n = 1081) |  |
| undead_grave_digger | Undead | WEAK | 21 | 456 | 376 | 55.9% [49.2, 62.3] (n = 376) | 59.6% [54.2, 64.9] (n = 456) | 26.3% [20.7, 32.9] (n = 376) | 5.1% [2.9, 8.8] (n = 376) |  |
| mech_logic_core | Mech | MODERATE | 20 | 364 | 269 | 55.8% [47.6, 63.7] (n = 269) | 52.2% [45.3, 59.0] (n = 364) | 55.8% [47.3, 63.9] (n = 269) | 13.0% [8.6, 19.2] (n = 269) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 390 | 280 | 55.7% [47.5, 63.6] (n = 280) | 50.0% [43.8, 56.2] (n = 390) | 25.7% [19.5, 33.1] (n = 280) | 3.2% [1.4, 7.0] (n = 280) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 572 | 462 | 55.4% [48.9, 61.7] (n = 462) | 63.6% [58.3, 68.7] (n = 572) | 27.3% [22.1, 33.2] (n = 462) | 2.6% [1.2, 5.4] (n = 462) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 454 | 360 | 55.3% [48.2, 62.1] (n = 360) | 60.1% [54.4, 65.6] (n = 454) | 35.8% [29.2, 43.0] (n = 360) | 3.3% [1.6, 6.8] (n = 360) |  |
| mage_star_sage | Mage | MODERATE | 20 | 376 | 280 | 55.0% [46.7, 63.1] (n = 280) | 51.3% [45.3, 57.4] (n = 376) | 40.0% [32.3, 48.2] (n = 280) | 11.1% [7.0, 17.2] (n = 280) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 452 | 331 | 54.7% [47.0, 62.1] (n = 331) | 60.4% [54.1, 66.4] (n = 452) | 36.9% [30.1, 44.2] (n = 331) | 5.7% [3.2, 10.1] (n = 331) |  |
| mech_steam_golem | Mech | WEAK | 21 | 472 | 408 | 54.2% [47.3, 60.9] (n = 408) | 57.8% [52.4, 63.1] (n = 472) | 10.3% [6.9, 15.1] (n = 408) | 0.5% [0.1, 2.7] (n = 408) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 498 | 392 | 54.1% [47.7, 60.3] (n = 392) | 59.8% [54.6, 64.8] (n = 498) | 6.6% [4.0, 10.8] (n = 392) | 1.0% [0.3, 3.6] (n = 392) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 408 | 323 | 53.9% [46.8, 60.8] (n = 323) | 56.6% [50.6, 62.4] (n = 408) | 22.9% [17.0, 30.1] (n = 323) | 1.5% [0.5, 4.6] (n = 323) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 478 | 392 | 53.6% [46.9, 60.2] (n = 392) | 63.6% [58.0, 68.8] (n = 478) | 28.1% [22.3, 34.7] (n = 392) | 2.6% [1.1, 5.8] (n = 392) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1380 | 1045 | 53.2% [49.1, 57.2] (n = 1045) | 58.5% [55.3, 61.6] (n = 1380) | 23.8% [20.6, 27.4] (n = 1045) | 4.5% [3.1, 6.5] (n = 1045) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 1000 | 740 | 52.8% [47.8, 57.8] (n = 740) | 51.5% [47.6, 55.3] (n = 1000) | 54.3% [49.6, 59.0] (n = 740) | 8.8% [6.4, 11.9] (n = 740) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 274 | 199 | 52.8% [43.2, 62.1] (n = 199) | 42.7% [35.5, 50.3] (n = 274) | 88.4% [81.0, 93.2] (n = 199) | 19.1% [12.8, 27.5] (n = 199) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 438 | 365 | 52.6% [45.6, 59.5] (n = 365) | 56.2% [50.4, 61.8] (n = 438) | 28.2% [22.4, 34.9] (n = 365) | 1.6% [0.6, 4.7] (n = 365) |  |
| mage_storm_caller | Mage | STRONG | 18 | 248 | 173 | 52.6% [43.0, 62.0] (n = 173) | 37.5% [30.5, 45.0] (n = 248) | 88.4% [79.0, 94.0] (n = 173) | 25.4% [17.7, 35.1] (n = 173) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 414 | 309 | 52.4% [45.3, 59.5] (n = 309) | 49.8% [43.8, 55.7] (n = 414) | 47.9% [40.6, 55.3] (n = 309) | 7.1% [4.1, 12.1] (n = 309) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 266 | 210 | 52.4% [43.4, 61.2] (n = 210) | 45.5% [38.3, 52.8] (n = 266) | 57.6% [47.9, 66.8] (n = 210) | 10.5% [6.0, 17.7] (n = 210) |  |
| mage_battle_mage | Mage | WEAK | 21 | 430 | 323 | 51.7% [44.2, 59.1] (n = 323) | 49.3% [43.7, 54.9] (n = 430) | 27.6% [21.0, 35.3] (n = 323) | 3.4% [1.6, 7.0] (n = 323) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1470 | 1127 | 51.5% [47.4, 55.5] (n = 1127) | 57.6% [54.6, 60.5] (n = 1470) | 14.6% [11.8, 17.8] (n = 1127) | 2.2% [1.3, 3.8] (n = 1127) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1408 | 1104 | 51.4% [47.3, 55.4] (n = 1104) | 58.6% [55.5, 61.6] (n = 1408) | 5.4% [3.7, 7.9] (n = 1104) | 0.9% [0.4, 2.1] (n = 1104) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 342 | 212 | 50.9% [42.1, 59.7] (n = 212) | 50.9% [44.2, 57.5] (n = 342) | 68.9% [59.5, 76.9] (n = 212) | 11.3% [6.7, 18.4] (n = 212) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1372 | 1062 | 50.4% [46.2, 54.5] (n = 1062) | 60.1% [56.9, 63.3] (n = 1372) | 31.3% [27.5, 35.3] (n = 1062) | 5.6% [4.1, 7.8] (n = 1062) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 316 | 211 | 49.8% [41.1, 58.4] (n = 211) | 42.7% [36.2, 49.5] (n = 316) | 22.7% [15.8, 31.6] (n = 211) | 5.7% [2.6, 11.9] (n = 211) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1334 | 1013 | 49.7% [45.6, 53.8] (n = 1013) | 56.7% [53.4, 60.0] (n = 1334) | 10.2% [7.8, 13.2] (n = 1013) | 2.4% [1.4, 4.0] (n = 1013) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 368 | 284 | 49.6% [41.3, 58.0] (n = 284) | 48.4% [42.1, 54.7] (n = 368) | 44.0% [35.8, 52.5] (n = 284) | 15.1% [10.3, 21.7] (n = 284) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 350 | 254 | 49.6% [41.8, 57.4] (n = 254) | 45.4% [38.9, 52.1] (n = 350) | 64.6% [56.5, 71.9] (n = 254) | 8.3% [4.8, 13.9] (n = 254) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 294 | 220 | 49.5% [40.6, 58.6] (n = 220) | 41.2% [34.0, 48.7] (n = 294) | 86.4% [78.8, 91.5] (n = 220) | 22.7% [15.9, 31.5] (n = 220) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 894 | 676 | 49.4% [44.3, 54.5] (n = 676) | 44.0% [39.8, 48.2] (n = 894) | 99.4% [97.9, 99.8] (n = 676) | 15.4% [12.1, 19.4] (n = 676) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 326 | 203 | 49.3% [40.7, 57.9] (n = 203) | 46.6% [39.6, 53.8] (n = 326) | 57.6% [48.4, 66.4] (n = 203) | 11.3% [6.6, 18.7] (n = 203) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 336 | 262 | 49.2% [41.8, 56.7] (n = 262) | 46.7% [40.0, 53.5] (n = 336) | 88.9% [82.7, 93.1] (n = 262) | 15.6% [10.8, 22.2] (n = 262) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 882 | 661 | 49.2% [44.2, 54.2] (n = 661) | 43.9% [39.8, 48.0] (n = 882) | 92.9% [89.6, 95.2] (n = 661) | 9.5% [6.9, 13.1] (n = 661) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 348 | 253 | 48.6% [40.6, 56.7] (n = 253) | 46.6% [40.0, 53.3] (n = 348) | 51.0% [42.4, 59.5] (n = 253) | 6.7% [3.6, 12.3] (n = 253) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 304 | 208 | 48.6% [39.4, 57.8] (n = 208) | 46.7% [39.6, 53.9] (n = 304) | 85.1% [77.3, 90.6] (n = 208) | 8.7% [4.5, 15.9] (n = 208) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 376 | 270 | 48.5% [41.0, 56.1] (n = 270) | 53.7% [47.0, 60.3] (n = 376) | 18.9% [13.4, 25.9] (n = 270) | 3.0% [1.2, 6.9] (n = 270) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 1050 | 795 | 47.9% [43.3, 52.6] (n = 795) | 47.4% [43.7, 51.2] (n = 1050) | 25.2% [21.1, 29.7] (n = 795) | 5.7% [3.8, 8.3] (n = 743) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 296 | 233 | 47.6% [39.7, 55.7] (n = 233) | 38.9% [31.7, 46.5] (n = 296) | 56.7% [47.9, 65.0] (n = 233) | 9.0% [5.1, 15.3] (n = 233) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 346 | 269 | 47.6% [39.6, 55.7] (n = 269) | 43.1% [36.9, 49.5] (n = 346) | 29.4% [22.3, 37.5] (n = 269) | 5.9% [3.2, 10.9] (n = 269) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 312 | 223 | 47.1% [38.5, 55.8] (n = 223) | 47.4% [40.8, 54.2] (n = 312) | 92.4% [86.2, 95.9] (n = 223) | 12.1% [7.2, 19.5] (n = 223) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 1068 | 756 | 46.8% [42.0, 51.7] (n = 756) | 49.0% [45.2, 52.8] (n = 1068) | 36.5% [32.0, 41.3] (n = 756) | 6.0% [4.1, 8.6] (n = 756) |  |
| undead_banshee | Undead | STRONG | 18 | 280 | 203 | 46.8% [37.9, 55.9] (n = 203) | 42.9% [35.7, 50.3] (n = 280) | 93.1% [86.4, 96.6] (n = 203) | 16.3% [10.5, 24.3] (n = 203) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 238 | 163 | 46.6% [36.4, 57.2] (n = 163) | 26.1% [19.3, 34.2] (n = 238) | 90.8% [82.8, 95.3] (n = 163) | 35.6% [26.6, 45.8] (n = 163) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 332 | 219 | 46.6% [38.1, 55.3] (n = 219) | 48.5% [41.8, 55.2] (n = 332) | 27.4% [19.9, 36.4] (n = 219) | 1.8% [0.6, 5.5] (n = 219) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 324 | 239 | 46.4% [38.3, 54.8] (n = 239) | 41.0% [34.4, 48.1] (n = 324) | 49.0% [40.2, 57.8] (n = 239) | 6.7% [3.6, 12.2] (n = 239) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 244 | 158 | 46.2% [36.3, 56.4] (n = 158) | 34.8% [27.5, 43.0] (n = 244) | 86.7% [77.9, 92.4] (n = 158) | 25.3% [17.4, 35.3] (n = 158) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 342 | 252 | 46.0% [37.9, 54.4] (n = 252) | 47.1% [40.5, 53.7] (n = 342) | 36.5% [28.9, 44.9] (n = 252) | 9.5% [5.6, 15.8] (n = 252) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 304 | 203 | 45.8% [36.9, 55.0] (n = 203) | 37.2% [30.6, 44.2] (n = 304) | 48.8% [39.6, 58.1] (n = 203) | 21.7% [14.7, 30.8] (n = 203) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 300 | 203 | 45.8% [36.9, 55.0] (n = 203) | 41.7% [34.7, 49.0] (n = 300) | 38.4% [29.4, 48.3] (n = 203) | 5.9% [2.7, 12.3] (n = 203) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 282 | 210 | 45.7% [37.0, 54.7] (n = 210) | 46.8% [39.2, 54.5] (n = 282) | 42.9% [34.3, 51.9] (n = 210) | 7.1% [3.5, 14.2] (n = 210) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 270 | 209 | 45.5% [36.6, 54.6] (n = 209) | 37.4% [29.9, 45.5] (n = 270) | 96.2% [90.5, 98.5] (n = 209) | 17.2% [11.4, 25.3] (n = 209) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 210 | 143 | 45.5% [35.1, 56.3] (n = 143) | 35.2% [27.2, 44.2] (n = 210) | 97.2% [90.3, 99.2] (n = 143) | 30.2% [21.1, 41.2] (n = 139) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 318 | 248 | 45.2% [37.3, 53.3] (n = 248) | 45.9% [39.2, 52.7] (n = 318) | 52.4% [44.3, 60.4] (n = 248) | 8.1% [4.6, 13.9] (n = 248) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 350 | 242 | 45.0% [37.2, 53.2] (n = 242) | 50.9% [44.4, 57.3] (n = 350) | 37.2% [29.7, 45.4] (n = 242) | 6.2% [3.2, 11.8] (n = 242) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 284 | 197 | 44.7% [35.3, 54.5] (n = 197) | 43.7% [36.0, 51.6] (n = 284) | 96.4% [91.0, 98.6] (n = 197) | 21.8% [14.5, 31.5] (n = 197) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 306 | 258 | 44.6% [36.9, 52.6] (n = 258) | 43.8% [36.8, 51.0] (n = 306) | 94.6% [89.2, 97.4] (n = 258) | 8.8% [5.1, 14.8] (n = 250) |  |
| mage_ley_walker | Mage | WEAK | 21 | 492 | 370 | 44.3% [37.7, 51.1] (n = 370) | 53.5% [48.2, 58.6] (n = 492) | 4.9% [2.6, 8.9] (n = 370) | 0.0% [0.0, 1.0] (n = 370) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 368 | 305 | 44.3% [36.8, 52.0] (n = 305) | 50.0% [43.4, 56.6] (n = 368) | 2.6% [1.0, 6.5] (n = 305) | 0.7% [0.1, 3.6] (n = 305) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 346 | 243 | 44.0% [36.1, 52.3] (n = 243) | 48.8% [41.9, 55.8] (n = 346) | 87.7% [80.9, 92.3] (n = 243) | 9.5% [5.7, 15.4] (n = 243) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 328 | 234 | 44.0% [35.4, 53.0] (n = 234) | 49.1% [41.9, 56.3] (n = 328) | 34.6% [26.6, 43.7] (n = 234) | 7.3% [3.9, 13.2] (n = 234) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 368 | 254 | 43.7% [35.9, 51.8] (n = 254) | 53.3% [47.2, 59.2] (n = 368) | 48.4% [39.6, 57.4] (n = 254) | 13.0% [8.1, 20.2] (n = 254) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 346 | 245 | 43.7% [35.6, 52.1] (n = 245) | 43.9% [37.2, 50.9] (n = 346) | 97.1% [92.8, 98.9] (n = 245) | 9.4% [5.5, 15.5] (n = 245) |  |
| beast_den_mother | Beast | MODERATE | 20 | 430 | 310 | 43.5% [36.3, 51.1] (n = 310) | 50.9% [44.9, 56.9] (n = 430) | 54.8% [46.7, 62.8] (n = 310) | 6.9% [4.1, 11.4] (n = 304) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 264 | 187 | 43.3% [34.2, 52.9] (n = 187) | 36.0% [29.2, 43.4] (n = 264) | 58.8% [49.1, 67.9] (n = 187) | 16.0% [10.3, 24.1] (n = 187) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 260 | 192 | 43.2% [34.3, 52.6] (n = 192) | 37.7% [29.9, 46.1] (n = 260) | 92.2% [85.2, 96.0] (n = 192) | 21.4% [14.4, 30.5] (n = 192) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 294 | 216 | 43.1% [34.4, 52.1] (n = 216) | 44.2% [37.3, 51.4] (n = 294) | 39.4% [30.7, 48.7] (n = 216) | 5.6% [2.6, 11.6] (n = 216) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 272 | 189 | 41.8% [32.4, 51.8] (n = 189) | 37.9% [30.2, 46.2] (n = 272) | 93.1% [86.4, 96.7] (n = 189) | 23.3% [15.9, 32.8] (n = 189) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 310 | 189 | 41.8% [32.3, 52.0] (n = 189) | 44.5% [37.8, 51.5] (n = 310) | 54.5% [44.7, 63.9] (n = 189) | 11.6% [6.6, 19.7] (n = 189) |  |
| undead_grave_warden | Undead | STRONG | 18 | 216 | 134 | 41.8% [31.1, 53.3] (n = 134) | 38.9% [30.7, 47.8] (n = 216) | 86.6% [76.3, 92.8] (n = 134) | 11.9% [6.2, 21.9] (n = 134) |  |
| demon_soul_taker | Demon | STRONG | 18 | 310 | 211 | 41.7% [33.1, 50.8] (n = 211) | 38.1% [31.0, 45.7] (n = 310) | 92.4% [85.9, 96.1] (n = 211) | 19.0% [12.7, 27.3] (n = 211) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 318 | 221 | 41.6% [32.9, 51.0] (n = 221) | 46.2% [39.3, 53.3] (n = 318) | 96.4% [91.1, 98.6] (n = 221) | 8.6% [4.4, 16.0] (n = 221) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 368 | 306 | 41.5% [34.2, 49.3] (n = 306) | 43.5% [36.8, 50.4] (n = 368) | 95.4% [90.9, 97.7] (n = 306) | 7.5% [4.3, 12.7] (n = 306) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 324 | 217 | 41.5% [33.3, 50.2] (n = 217) | 44.1% [37.4, 51.1] (n = 324) | 96.3% [91.3, 98.5] (n = 217) | 11.1% [6.5, 18.2] (n = 217) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 328 | 230 | 41.3% [33.4, 49.7] (n = 230) | 45.4% [38.4, 52.6] (n = 328) | 56.5% [47.3, 65.3] (n = 230) | 12.5% [7.9, 19.2] (n = 224) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 390 | 279 | 41.2% [33.9, 49.0] (n = 279) | 47.4% [41.5, 53.5] (n = 390) | 21.9% [16.0, 29.1] (n = 279) | 10.8% [6.9, 16.4] (n = 279) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 768 | 548 | 40.9% [35.5, 46.5] (n = 548) | 39.7% [35.4, 44.2] (n = 768) | 47.8% [42.1, 53.5] (n = 548) | 12.4% [9.2, 16.6] (n = 548) |  |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 206 | 40.8% [32.2, 49.9] (n = 206) | 41.0% [33.9, 48.6] (n = 290) | 23.8% [16.0, 33.9] (n = 206) | 8.7% [4.5, 16.2] (n = 206) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 310 | 217 | 40.6% [32.5, 49.1] (n = 217) | 43.2% [36.4, 50.3] (n = 310) | 37.8% [29.3, 47.1] (n = 217) | 5.5% [2.6, 11.2] (n = 217) |  |
| undead_ghoul | Undead | MODERATE | 19 | 330 | 246 | 40.2% [32.6, 48.4] (n = 246) | 45.2% [38.7, 51.7] (n = 330) | 95.1% [89.8, 97.7] (n = 246) | 8.5% [4.9, 14.6] (n = 246) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 286 | 195 | 39.5% [30.7, 49.0] (n = 195) | 41.3% [34.4, 48.5] (n = 286) | 97.9% [92.8, 99.4] (n = 195) | 13.8% [8.3, 21.9] (n = 189) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 232 | 147 | 39.5% [29.6, 50.2] (n = 147) | 29.7% [22.6, 38.1] (n = 232) | 95.9% [88.8, 98.6] (n = 147) | 29.9% [21.2, 40.4] (n = 147) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 268 | 203 | 38.9% [30.4, 48.1] (n = 203) | 37.7% [30.5, 45.5] (n = 268) | 94.6% [88.5, 97.5] (n = 203) | 17.1% [11.2, 25.3] (n = 199) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 332 | 239 | 38.9% [31.4, 47.0] (n = 239) | 38.0% [31.7, 44.7] (n = 332) | 81.6% [73.4, 87.7] (n = 239) | 28.8% [21.5, 37.2] (n = 233) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 268 | 186 | 38.7% [29.2, 49.2] (n = 186) | 44.8% [36.8, 53.0] (n = 268) | 47.3% [37.3, 57.5] (n = 186) | 11.8% [6.9, 19.4] (n = 186) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 304 | 202 | 38.6% [29.9, 48.1] (n = 202) | 38.5% [31.9, 45.5] (n = 304) | 26.7% [19.0, 36.3] (n = 202) | 4.0% [1.6, 9.8] (n = 200) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 238 | 172 | 38.4% [28.8, 48.9] (n = 172) | 39.9% [32.5, 47.8] (n = 238) | 93.0% [85.6, 96.8] (n = 172) | 19.6% [12.5, 29.4] (n = 168) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 320 | 227 | 38.3% [30.1, 47.3] (n = 227) | 49.4% [42.5, 56.3] (n = 320) | 66.1% [57.5, 73.7] (n = 227) | 7.0% [3.6, 13.2] (n = 227) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 260 | 167 | 38.3% [29.2, 48.4] (n = 167) | 45.8% [37.8, 54.0] (n = 260) | 95.2% [88.5, 98.1] (n = 167) | 21.6% [14.3, 31.1] (n = 167) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 850 | 584 | 37.8% [32.6, 43.4] (n = 584) | 38.8% [34.6, 43.2] (n = 850) | 29.5% [24.7, 34.7] (n = 584) | 3.3% [1.8, 5.8] (n = 584) | low |
| undead_gravebound_champion | Undead | STRONG | 18 | 272 | 180 | 37.8% [28.6, 47.9] (n = 180) | 41.2% [34.0, 48.7] (n = 272) | 73.3% [63.2, 81.5] (n = 180) | 19.4% [12.8, 28.4] (n = 180) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 282 | 192 | 37.0% [28.0, 47.0] (n = 192) | 37.6% [30.9, 44.8] (n = 282) | 91.1% [84.1, 95.3] (n = 192) | 24.5% [17.3, 33.4] (n = 188) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 340 | 257 | 37.0% [29.6, 45.0] (n = 257) | 42.4% [35.6, 49.4] (n = 340) | 26.1% [19.5, 33.9] (n = 257) | 6.6% [3.5, 12.2] (n = 257) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 254 | 162 | 36.4% [27.3, 46.6] (n = 162) | 35.4% [27.9, 43.8] (n = 254) | 85.2% [76.0, 91.2] (n = 162) | 20.4% [13.3, 29.8] (n = 162) |  |
| mech_power_converter | Mech | MODERATE | 19 | 318 | 217 | 36.4% [28.4, 45.2] (n = 217) | 43.1% [36.5, 49.9] (n = 318) | 58.5% [49.8, 66.7] (n = 217) | 9.2% [5.1, 16.1] (n = 217) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 278 | 198 | 36.4% [28.0, 45.7] (n = 198) | 39.2% [32.3, 46.6] (n = 278) | 80.3% [71.1, 87.1] (n = 198) | 15.7% [10.2, 23.3] (n = 198) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 246 | 154 | 36.4% [27.0, 46.9] (n = 154) | 29.3% [22.3, 37.3] (n = 246) | 96.1% [89.1, 98.7] (n = 154) | 26.6% [18.4, 36.9] (n = 154) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 292 | 198 | 36.4% [28.2, 45.4] (n = 198) | 41.1% [34.2, 48.3] (n = 292) | 55.1% [45.4, 64.3] (n = 198) | 11.1% [6.6, 18.2] (n = 198) |  |
| mech_siege_frame | Mech | STRONG | 18 | 274 | 205 | 36.1% [27.7, 45.4] (n = 205) | 35.4% [28.7, 42.7] (n = 274) | 64.4% [54.9, 72.8] (n = 205) | 10.2% [5.5, 18.2] (n = 205) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 360 | 264 | 36.0% [28.9, 43.7] (n = 264) | 39.2% [33.0, 45.7] (n = 360) | 48.9% [41.0, 56.8] (n = 264) | 8.3% [4.9, 13.9] (n = 264) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 270 | 198 | 35.9% [27.2, 45.6] (n = 198) | 41.1% [33.7, 49.0] (n = 270) | 96.0% [90.1, 98.4] (n = 198) | 20.7% [14.0, 29.6] (n = 198) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 236 | 154 | 35.7% [26.1, 46.7] (n = 154) | 35.2% [27.8, 43.4] (n = 236) | 94.2% [86.8, 97.5] (n = 154) | 20.1% [12.4, 30.9] (n = 154) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 310 | 229 | 35.4% [27.5, 44.1] (n = 229) | 38.4% [31.8, 45.5] (n = 310) | 93.9% [88.1, 97.0] (n = 229) | 12.8% [8.1, 19.7] (n = 226) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 256 | 163 | 35.0% [26.3, 44.7] (n = 163) | 32.4% [25.4, 40.3] (n = 256) | 95.1% [88.0, 98.1] (n = 163) | 15.3% [9.2, 24.5] (n = 163) | low |
| undead_revenant | Undead | MODERATE | 19 | 302 | 205 | 34.6% [26.5, 43.8] (n = 205) | 46.4% [39.1, 53.8] (n = 302) | 15.1% [9.4, 23.3] (n = 205) | 4.4% [1.8, 10.1] (n = 205) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 262 | 191 | 34.6% [26.5, 43.6] (n = 191) | 37.4% [30.5, 44.9] (n = 262) | 29.3% [21.1, 39.2] (n = 191) | 6.3% [2.9, 12.9] (n = 191) | low |
| mech_assimilator | Mech | STRONG | 18 | 262 | 204 | 34.3% [26.2, 43.4] (n = 204) | 38.2% [31.3, 45.5] (n = 262) | 85.8% [78.2, 91.0] (n = 204) | 20.6% [14.1, 29.0] (n = 204) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 248 | 175 | 34.3% [25.7, 44.0] (n = 175) | 29.8% [22.7, 38.1] (n = 248) | 96.6% [90.4, 98.8] (n = 175) | 28.0% [20.0, 37.7] (n = 175) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 284 | 219 | 34.2% [26.0, 43.6] (n = 219) | 35.6% [28.8, 43.0] (n = 284) | 31.5% [23.6, 40.6] (n = 219) | 0.9% [0.2, 5.0] (n = 219) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 326 | 219 | 34.2% [26.0, 43.6] (n = 219) | 41.1% [34.4, 48.1] (n = 326) | 43.4% [34.3, 52.9] (n = 219) | 12.3% [7.4, 19.7] (n = 219) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 210 | 149 | 34.2% [24.8, 45.1] (n = 149) | 22.9% [16.4, 31.0] (n = 210) | 94.0% [86.7, 97.4] (n = 149) | 23.5% [15.8, 33.5] (n = 149) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 248 | 165 | 33.9% [24.4, 44.9] (n = 165) | 30.6% [23.6, 38.8] (n = 248) | 99.4% [96.6, 99.9] (n = 165) | 21.2% [14.1, 30.7] (n = 165) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 312 | 224 | 33.9% [26.6, 42.1] (n = 224) | 41.7% [34.6, 49.1] (n = 312) | 100.0% [98.3, 100.0] (n = 224) | 5.0% [2.3, 10.7] (n = 218) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 194 | 136 | 33.8% [23.8, 45.6] (n = 136) | 29.9% [22.1, 39.0] (n = 194) | 86.0% [75.9, 92.4] (n = 136) | 18.4% [11.3, 28.5] (n = 136) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 228 | 146 | 33.6% [24.0, 44.7] (n = 146) | 35.1% [27.4, 43.7] (n = 228) | 98.6% [92.6, 99.8] (n = 146) | 18.5% [11.1, 29.2] (n = 146) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 868 | 579 | 33.0% [28.0, 38.3] (n = 579) | 37.3% [33.4, 41.5] (n = 868) | 100.0% [99.3, 100.0] (n = 579) | 12.7% [9.2, 17.3] (n = 496) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 260 | 191 | 33.0% [24.8, 42.3] (n = 191) | 37.7% [30.4, 45.5] (n = 260) | 70.7% [61.2, 78.6] (n = 191) | 9.4% [5.2, 16.5] (n = 191) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 254 | 166 | 32.5% [24.0, 42.4] (n = 166) | 32.3% [25.7, 39.7] (n = 254) | 95.8% [89.4, 98.4] (n = 166) | 18.7% [12.0, 27.8] (n = 166) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 302 | 200 | 32.5% [24.6, 41.6] (n = 200) | 38.1% [31.5, 45.2] (n = 302) | 52.5% [43.1, 61.8] (n = 200) | 9.0% [5.0, 15.8] (n = 200) | low |
| undead_wraith | Undead | MODERATE | 19 | 304 | 223 | 31.8% [24.3, 40.4] (n = 223) | 42.1% [35.1, 49.5] (n = 304) | 44.4% [35.6, 53.5] (n = 223) | 7.6% [4.2, 13.5] (n = 223) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 270 | 196 | 31.6% [23.7, 40.8] (n = 196) | 31.9% [25.0, 39.7] (n = 270) | 98.0% [92.9, 99.4] (n = 196) | 15.8% [10.1, 23.9] (n = 196) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 244 | 164 | 31.1% [22.0, 42.0] (n = 164) | 27.9% [21.0, 35.9] (n = 244) | 96.3% [89.8, 98.7] (n = 164) | 20.7% [13.6, 30.4] (n = 164) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 852 | 603 | 31.0% [26.2, 36.3] (n = 603) | 32.4% [28.4, 36.7] (n = 852) | 38.0% [32.7, 43.5] (n = 603) | 7.1% [4.8, 10.6] (n = 603) | low |
| mage_alchemist | Mage | STRONG | 18 | 260 | 185 | 30.3% [22.2, 39.7] (n = 185) | 33.1% [26.2, 40.8] (n = 260) | 95.7% [89.5, 98.3] (n = 185) | 13.0% [7.7, 21.0] (n = 185) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 240 | 156 | 30.1% [20.9, 41.3] (n = 156) | 36.3% [28.3, 45.0] (n = 240) | 98.7% [93.1, 99.8] (n = 156) | 19.9% [12.9, 29.4] (n = 156) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 358 | 230 | 30.0% [22.4, 38.9] (n = 230) | 37.4% [31.3, 44.0] (n = 358) | 28.7% [21.0, 37.8] (n = 230) | 3.0% [1.2, 7.8] (n = 230) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 320 | 224 | 29.9% [22.1, 39.1] (n = 224) | 50.3% [43.5, 57.1] (n = 320) | 29.0% [21.8, 37.4] (n = 224) | 6.7% [3.4, 12.6] (n = 224) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 250 | 183 | 29.5% [21.3, 39.2] (n = 183) | 23.6% [16.9, 31.9] (n = 250) | 92.3% [85.1, 96.2] (n = 183) | 24.6% [17.1, 34.1] (n = 183) | low |
| mage_chronomancer | Mage | STRONG | 17 | 240 | 156 | 29.5% [21.0, 39.6] (n = 156) | 23.8% [17.5, 31.4] (n = 240) | 96.2% [89.3, 98.7] (n = 156) | 10.9% [6.2, 18.5] (n = 156) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 246 | 173 | 29.5% [21.6, 38.8] (n = 173) | 26.8% [20.2, 34.7] (n = 246) | 96.0% [89.8, 98.5] (n = 173) | 24.9% [17.5, 34.0] (n = 173) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 224 | 143 | 29.4% [20.7, 39.9] (n = 143) | 32.6% [25.2, 41.0] (n = 224) | 97.2% [90.5, 99.2] (n = 143) | 7.0% [3.2, 14.6] (n = 143) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 252 | 178 | 28.1% [20.3, 37.4] (n = 178) | 31.0% [23.9, 39.0] (n = 252) | 100.0% [97.9, 100.0] (n = 178) | 17.8% [11.6, 26.4] (n = 174) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 266 | 170 | 27.6% [19.5, 37.6] (n = 170) | 26.7% [20.4, 34.1] (n = 266) | 98.2% [93.4, 99.5] (n = 170) | 15.9% [9.8, 24.6] (n = 170) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 230 | 150 | 25.3% [17.5, 35.2] (n = 150) | 33.9% [26.3, 42.5] (n = 230) | 97.3% [90.8, 99.3] (n = 150) | 17.3% [10.9, 26.5] (n = 150) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 228 | 169 | 24.3% [16.5, 34.2] (n = 169) | 28.1% [21.1, 36.3] (n = 228) | 92.3% [85.1, 96.2] (n = 169) | 8.3% [3.8, 17.0] (n = 169) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 236 | 177 | 19.8% [13.1, 28.8] (n = 177) | 29.7% [22.5, 38.0] (n = 236) | 39.0% [29.9, 48.9] (n = 177) | 5.6% [2.4, 12.6] (n = 177) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 224 | 167 | 19.2% [12.1, 29.0] (n = 167) | 28.6% [21.2, 37.3] (n = 224) | 100.0% [97.8, 100.0] (n = 167) | 9.9% [5.1, 18.4] (n = 161) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 256 | 189 | 10.6% [6.2, 17.5] (n = 189) | 23.4% [17.2, 31.1] (n = 256) | 100.0% [98.0, 100.0] (n = 189) | 7.4% [3.7, 14.1] (n = 189) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 493 | 60.2% [54.4, 65.8] (n = 493) | 19.7% [15.3, 24.9] (n = 493) |
| awakening | universal | 546 | 50.7% [45.1, 56.4] (n = 546) | 8.4% [5.8, 12.2] (n = 546) |
| battle-hymn | universal | 759 | 48.2% [43.4, 53.1] (n = 759) | 12.8% [10.0, 16.2] (n = 759) |
| beast-feral-rage | Beast | 149 | 74.5% [63.8, 82.9] (n = 149) | 21.5% [14.0, 31.5] (n = 149) |
| beast-pack-call | Beast | 161 | 72.7% [62.3, 81.1] (n = 161) | 19.9% [12.7, 29.6] (n = 161) |
| beast-savage-bite | Beast | 110 | 63.6% [50.8, 74.8] (n = 110) | 19.1% [11.2, 30.5] (n = 110) |
| berserker-draught | universal | 432 | 58.3% [51.9, 64.5] (n = 432) | 14.4% [10.2, 19.8] (n = 432) |
| celestial-divine-blessing | Celestial | 152 | 69.7% [59.0, 78.7] (n = 152) | 23.7% [15.7, 34.1] (n = 152) |
| celestial-last-light | Celestial | 114 | 58.8% [46.2, 70.3] (n = 114) | 14.0% [7.3, 25.2] (n = 114) |
| celestial-purify | Celestial | 142 | 43.7% [33.4, 54.5] (n = 142) | 11.3% [6.2, 19.7] (n = 142) |
| demon-blood-pact | Demon | 132 | 77.3% [66.2, 85.5] (n = 132) | 29.5% [20.3, 40.9] (n = 132) |
| demon-damnation | Demon | 102 | 46.1% [33.5, 59.2] (n = 102) | 15.6% [7.9, 28.3] (n = 90) |
| demon-hex-of-ruin | Demon | 157 | 71.3% [61.1, 79.8] (n = 157) | 22.9% [15.3, 32.9] (n = 157) |
| dragon-dragonfire | Dragon | 149 | 61.7% [51.0, 71.5] (n = 149) | 14.8% [8.7, 24.0] (n = 149) |
| dragon-dragonscale | Dragon | 151 | 68.9% [58.1, 77.9] (n = 151) | 15.2% [9.2, 24.2] (n = 151) |
| dragon-tyrants-roar | Dragon | 185 | 60.5% [50.9, 69.4] (n = 185) | 14.1% [8.5, 22.4] (n = 185) |
| dual-momentum | universal | 2304 | 77.9% [75.6, 80.0] (n = 2304) | 18.0% [16.0, 20.2] (n = 2304) |
| equal-footing | universal | 513 | 48.1% [42.3, 54.1] (n = 513) | 16.5% [12.8, 21.1] (n = 509) |
| eye-of-calm | universal | 751 | 37.8% [33.3, 42.6] (n = 751) | 9.5% [6.9, 12.9] (n = 676) |
| flame-blade | universal | 457 | 61.3% [55.1, 67.1] (n = 457) | 20.1% [15.6, 25.5] (n = 457) |
| focus | universal | 467 | 60.6% [54.6, 66.3] (n = 467) | 16.7% [12.6, 21.8] (n = 467) |
| hex-of-weakness | universal | 447 | 56.2% [49.8, 62.3] (n = 447) | 11.4% [8.1, 15.9] (n = 447) |
| iron-fortress | universal | 487 | 63.7% [57.8, 69.1] (n = 487) | 22.2% [17.8, 27.3] (n = 487) |
| knight-aegis | Knight | 124 | 54.8% [42.7, 66.5] (n = 124) | 7.3% [3.5, 14.4] (n = 124) |
| knight-hold-the-line | Knight | 116 | 67.2% [55.0, 77.5] (n = 116) | 24.1% [15.2, 36.1] (n = 116) |
| knight-rally-banner | Knight | 138 | 71.7% [61.1, 80.4] (n = 138) | 13.0% [7.1, 22.7] (n = 138) |
| lightning-dash | universal | 532 | 62.0% [56.1, 67.6] (n = 532) | 20.1% [15.8, 25.2] (n = 532) |
| mage-arcane-surge | Mage | 148 | 64.2% [53.2, 73.9] (n = 148) | 29.7% [20.8, 40.5] (n = 148) |
| mage-counterspell | Mage | 104 | 63.5% [50.5, 74.7] (n = 104) | 12.5% [6.1, 23.8] (n = 104) |
| mage-transmutation | Mage | 112 | 49.1% [36.7, 61.6] (n = 112) | 13.4% [7.0, 24.0] (n = 112) |
| mech-adaptive-shift | Mech | 146 | 52.7% [41.8, 63.5] (n = 146) | 13.0% [7.2, 22.5] (n = 146) |
| mech-countermeasure | Mech | 146 | 62.3% [51.4, 72.2] (n = 146) | 21.2% [13.8, 31.2] (n = 146) |
| mech-overclock | Mech | 136 | 66.2% [55.3, 75.5] (n = 136) | 17.6% [10.7, 27.7] (n = 136) |
| mirror-curse | universal | 413 | 43.8% [37.5, 50.4] (n = 413) | 14.0% [10.1, 19.3] (n = 413) |
| ninja-assassins-mark | Ninja | 122 | 71.3% [60.3, 80.3] (n = 122) | 15.6% [8.8, 26.1] (n = 122) |
| ninja-shadow-feint | Ninja | 127 | 68.5% [57.0, 78.1] (n = 127) | 22.8% [14.7, 33.7] (n = 127) |
| ninja-smoke-screen | Ninja | 116 | 63.8% [51.1, 74.8] (n = 116) | 12.9% [6.2, 25.0] (n = 116) |
| pirate-broadside | Pirate | 124 | 58.9% [47.2, 69.7] (n = 124) | 8.9% [4.2, 17.7] (n = 124) |
| pirate-plunder | Pirate | 101 | 75.2% [61.9, 85.1] (n = 101) | 20.8% [12.2, 33.2] (n = 101) |
| pirate-victory-rum | Pirate | 113 | 60.2% [47.8, 71.4] (n = 113) | 13.3% [7.0, 23.8] (n = 113) |
| provoke | universal | 797 | 34.3% [29.9, 38.9] (n = 797) | 15.7% [12.6, 19.4] (n = 797) |
| rebound | universal | 757 | 40.7% [36.0, 45.5] (n = 757) | 3.3% [2.0, 5.4] (n = 757) |
| reckless-charge | universal | 477 | 45.3% [39.1, 51.7] (n = 477) | 18.7% [14.4, 23.8] (n = 477) |
| samurai-focused-strike | Samurai | 127 | 65.4% [54.4, 74.9] (n = 127) | 10.2% [5.3, 19.0] (n = 127) |
| samurai-perfect-parry | Samurai | 150 | 72.7% [61.8, 81.4] (n = 150) | 12.7% [7.0, 21.9] (n = 150) |
| samurai-unwavering-blade | Samurai | 131 | 70.2% [58.8, 79.6] (n = 131) | 17.6% [10.6, 27.7] (n = 131) |
| second-wind | universal | 769 | 56.6% [51.7, 61.3] (n = 769) | 17.8% [14.5, 21.7] (n = 769) |
| silencing-seal | universal | 500 | 45.8% [39.8, 51.9] (n = 500) | 7.4% [4.8, 11.3] (n = 487) |
| siphon | universal | 725 | 63.6% [58.7, 68.2] (n = 725) | 29.2% [25.0, 33.9] (n = 725) |
| spell-shield | universal | 465 | 50.3% [44.1, 56.5] (n = 465) | 2.4% [1.1, 5.2] (n = 459) |
| spirit-mind-fog | Spirit | 123 | 65.0% [52.2, 76.0] (n = 123) | 33.3% [23.2, 45.3] (n = 123) |
| spirit-phantom-ward | Spirit | 95 | 80.0% [65.7, 89.3] (n = 95) | 14.0% [7.1, 25.8] (n = 93) |
| spirit-spirit-silence | Spirit | 124 | 64.5% [52.4, 75.0] (n = 124) | 12.3% [6.3, 22.6] (n = 122) |
| time-snare | universal | 392 | 62.8% [56.1, 68.9] (n = 392) | 17.6% [13.0, 23.5] (n = 392) |
| undead-deathless | Undead | 123 | 54.5% [42.8, 65.7] (n = 123) | 6.5% [2.5, 15.6] (n = 123) |
| undead-grave-chill | Undead | 130 | 73.8% [62.1, 83.0] (n = 130) | 19.2% [11.5, 30.3] (n = 130) |
| undead-raise-the-fallen | Undead | 120 | 65.0% [52.8, 75.5] (n = 120) | 13.3% [7.3, 23.1] (n = 120) |
| war-horn | universal | 472 | 55.1% [49.2, 60.9] (n = 472) | 9.3% [6.4, 13.4] (n = 472) |
| weakening-curse | universal | 371 | 60.9% [53.8, 67.6] (n = 371) | 18.9% [14.0, 25.0] (n = 370) |
| winters-grasp | universal | 1067 | 64.1% [60.1, 67.9] (n = 1067) | 22.1% [18.9, 25.7] (n = 1067) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33164 |
| Duels per set | 3: 1812 (22.7%); 4: 3212 (40.2%); 5: 2976 (37.2%) |
| Seat 1 wins the set | 50.1% [49.7, 50.4] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 33164) |
| Initial marker holder wins the set | 49.8% [49.4, 50.1] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.3, 50.6] (n = 33164) |
| Tie-breaks | FINAL_SPEED: 1625 (4.9%); NONE: 31207 (94.1%); PRIORITY_MARKER: 332 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 6146 | 5271 | 57.2% [55.3, 59.1] (n = 5271) |
| Celestial | 31512 | 9446 | 7786 | 45.4% [44.0, 46.9] (n = 7786) |
| Demon | 16856 | 4988 | 4117 | 49.4% [47.2, 51.6] (n = 4117) |
| Dragon | 32964 | 11930 | 10000 | 53.6% [52.3, 54.8] (n = 10000) |
| Knight | 31600 | 9970 | 8315 | 53.1% [51.6, 54.5] (n = 8315) |
| Mage | 15364 | 4664 | 3860 | 45.3% [43.2, 47.4] (n = 3860) |
| Mech | 15888 | 5686 | 4563 | 45.8% [43.8, 47.9] (n = 4563) |
| Ninja | 16412 | 5864 | 4879 | 47.3% [45.3, 49.4] (n = 4879) |
| Pirate | 15360 | 5138 | 4289 | 49.0% [46.9, 51.1] (n = 4289) |
| Samurai | 16200 | 5834 | 4699 | 47.9% [46.0, 49.9] (n = 4699) |
| Spirit | 15996 | 5276 | 4408 | 49.6% [47.6, 51.6] (n = 4408) |
| Undead | 15388 | 5058 | 4141 | 51.2% [49.1, 53.3] (n = 4141) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 768 | 10.5% [7.8, 14.1] (n = 768) |
| 2+1+1+1 | 1880 | 20.8% [18.4, 23.4] (n = 1880) |
| 2+2+1 | 2232 | 35.1% [32.6, 37.7] (n = 2232) |
| 3+1+1 | 1290 | 38.9% [35.4, 42.6] (n = 1290) |
| 3+2 | 5008 | 57.4% [55.7, 59.0] (n = 5008) |
| 4+1 | 2666 | 55.6% [53.1, 57.9] (n = 2666) |
| 5 | 2156 | 87.5% [85.5, 89.3] (n = 2156) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8760 |
| partnership qualifies | 4066 |
| two factions with two fighters, not partners | 3174 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.0% [68.9, 73.0] (n = 3208) |
| pair-duo | 54.4% [52.3, 56.6] (n = 3276) |
| quad | 41.1% [38.9, 43.3] (n = 3220) |
| random | 26.7% [24.7, 28.8] (n = 3188) |
| ready | 56.8% [54.4, 59.0] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 66328 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18227 | 27.5% | 17722 | 388 | 117 | 45.7% [44.9, 46.6] (n = 18227) |
| tier II | 26791 | 40.4% | 26287 | 504 | 0 | 55.0% [54.3, 55.6] (n = 26791) |
| tier III | 8758 | 13.2% | 8554 | 204 | 0 | 69.0% [67.9, 70.1] (n = 8758) |
| partnership | 16249 | 24.5% | 15890 | 351 | 8 | 57.8% [56.9, 58.7] (n = 16249) |
| pair same-faction | 14601 | 22.0% | 14359 | 236 | 6 | 49.6% [48.7, 50.6] (n = 14601) |
| pair cross-faction | 11863 | 17.9% | 11525 | 297 | 41 | 47.2% [46.2, 48.3] (n = 11863) |
| chain 1-faction | 11647 | 17.6% | 11434 | 213 | 0 | 78.3% [77.3, 79.3] (n = 11647) |
| chain 2-faction | 201 | 0.3% | 197 | 4 | 0 | 55.2% [46.7, 63.5] (n = 201) |
| chain 3-faction | 204 | 0.3% | 197 | 7 | 0 | 37.3% [28.6, 46.8] (n = 204) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 26464 / 12052 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 405 (3.4%); pair same-faction: 11647 (96.6%) |
| Most selected synergies | dragon-roost-ii (4574), knight-guard-ii (3270), celestial-host-ii (3171), dragon-roost-i (2814), knight-guard-i (2649), celestial-host-i (2348), beast-wild-pack-ii (2269), wing-and-claw (2262) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7820 (11.8%); 1: 20547 (31.0%); 2: 25889 (39.0%); 3: 12072 (18.2%) |
| Duel win rate with 0 synergies | 28.6% [27.2, 30.0] (n = 7820) |
| Duel win rate with 1 synergies | 40.0% [39.2, 40.7] (n = 20547) |
| Duel win rate with 2 synergies | 60.7% [60.0, 61.3] (n = 25889) |
| Duel win rate with 3 synergies | 58.1% [57.0, 59.2] (n = 12072) |
| Applied effects on a fighter | mean 3.18, sd 1.53 |
| Own sources with an applied effect | mean 2.41, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 28.8% [28.4, 29.2] (n = 58508) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 105; magic card: 115; own ability: 105; own magic: 115 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1133 (3.4%); no counter: 12339 (37.2%); one side's counter bonus applied: 19692 (59.4%) |
| The sole counter bonus wins the duel | 75.2% [74.4, 76.1] (n = 19692) |
| Counter cycle | normal: 32261 (97.3%); reversed: 903 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.3% [41.2, 41.5] (n = 66328) |
| Side with magic wins | 65.2% [64.4, 65.9] (n = 27406) |
| Own magic decided the duel | 19.6% [18.9, 20.2] (n = 27291) |
| Suppressed committed magic | armor-shatter: 10; awakening: 12; battle-hymn: 8; beast-pack-call: 2; berserker-draught: 10; demon-damnation: 2; dragon-tyrants-roar: 9; dual-momentum: 17; equal-footing: 11; eye-of-calm: 4; flame-blade: 8; focus: 14; hex-of-weakness: 16; iron-fortress: 5; knight-rally-banner: 2; lightning-dash: 6; mage-counterspell: 1; mirror-curse: 11; ninja-smoke-screen: 2; pirate-victory-rum: 2; provoke: 6; rebound: 8; reckless-charge: 12; samurai-focused-strike: 2; samurai-unwavering-blade: 2; silencing-seal: 6; siphon: 4; spell-shield: 4; spirit-mind-fog: 6; time-snare: 15; undead-deathless: 2; undead-raise-the-fallen: 2; war-horn: 6; weakening-curse: 10; winters-grasp: 65 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 850 | 64.8% [60.3, 69.1] (n = 850) |
| awakening | 861 | 53.0% [48.3, 57.6] (n = 861) |
| battle-hymn | 819 | 55.9% [51.3, 60.4] (n = 819) |
| beast-feral-rage | 83 | 95.2% [84.0, 98.7] (n = 83) |
| beast-pack-call | 74 | 100.0% [95.1, 100.0] (n = 74) |
| beast-savage-bite | 65 | 100.0% [94.4, 100.0] (n = 65) |
| berserker-draught | 761 | 61.6% [57.0, 66.1] (n = 761) |
| celestial-divine-blessing | 70 | 98.6% [92.3, 99.8] (n = 70) |
| celestial-last-light | 53 | 96.2% [81.4, 99.3] (n = 53) |
| celestial-purify | 56 | 83.9% [67.1, 93.0] (n = 56) |
| demon-blood-pact | 72 | 91.7% [78.2, 97.1] (n = 72) |
| demon-damnation | 46 | 89.1% [71.8, 96.4] (n = 46) |
| demon-hex-of-ruin | 72 | 90.3% [77.6, 96.1] (n = 72) |
| dragon-dragonfire | 94 | 94.7% [85.0, 98.2] (n = 94) |
| dragon-dragonscale | 101 | 89.1% [79.3, 94.6] (n = 101) |
| dragon-tyrants-roar | 96 | 82.3% [70.2, 90.2] (n = 96) |
| dual-momentum | 3912 | 77.6% [75.7, 79.4] (n = 3912) |
| equal-footing | 839 | 51.5% [46.6, 56.3] (n = 839) |
| eye-of-calm | 800 | 52.9% [48.0, 57.7] (n = 800) |
| flame-blade | 807 | 70.9% [66.6, 74.9] (n = 807) |
| focus | 868 | 63.6% [59.2, 67.7] (n = 868) |
| hex-of-weakness | 785 | 66.4% [61.6, 70.8] (n = 785) |
| iron-fortress | 854 | 69.0% [64.3, 73.3] (n = 854) |
| knight-aegis | 61 | 86.9% [71.3, 94.6] (n = 61) |
| knight-hold-the-line | 38 | 84.2% [62.5, 94.5] (n = 38) |
| knight-rally-banner | 88 | 100.0% [95.8, 100.0] (n = 88) |
| lightning-dash | 865 | 67.9% [63.5, 72.0] (n = 865) |
| mage-arcane-surge | 77 | 97.4% [91.1, 99.3] (n = 77) |
| mage-counterspell | 76 | 82.9% [69.0, 91.4] (n = 76) |
| mage-transmutation | 66 | 84.8% [70.2, 93.0] (n = 66) |
| mech-adaptive-shift | 88 | 56.8% [43.6, 69.1] (n = 88) |
| mech-countermeasure | 90 | 70.0% [55.8, 81.2] (n = 90) |
| mech-overclock | 82 | 90.2% [79.5, 95.7] (n = 82) |
| mirror-curse | 762 | 56.6% [51.7, 61.3] (n = 762) |
| ninja-assassins-mark | 71 | 85.9% [71.4, 93.7] (n = 71) |
| ninja-shadow-feint | 77 | 90.9% [79.7, 96.2] (n = 77) |
| ninja-smoke-screen | 66 | 87.9% [72.7, 95.2] (n = 66) |
| pirate-broadside | 67 | 86.6% [72.4, 94.1] (n = 67) |
| pirate-plunder | 53 | 88.7% [74.4, 95.5] (n = 53) |
| pirate-victory-rum | 49 | 91.8% [75.5, 97.6] (n = 49) |
| provoke | 804 | 49.3% [44.3, 54.2] (n = 804) |
| rebound | 794 | 42.9% [38.3, 47.7] (n = 794) |
| reckless-charge | 835 | 45.6% [41.0, 50.3] (n = 835) |
| samurai-focused-strike | 68 | 97.1% [85.1, 99.5] (n = 68) |
| samurai-perfect-parry | 89 | 95.5% [85.0, 98.8] (n = 89) |
| samurai-unwavering-blade | 56 | 91.1% [76.2, 97.0] (n = 56) |
| second-wind | 902 | 66.7% [62.3, 70.9] (n = 902) |
| silencing-seal | 885 | 52.3% [47.6, 57.0] (n = 885) |
| siphon | 736 | 76.0% [71.5, 79.9] (n = 736) |
| spell-shield | 844 | 47.4% [42.9, 51.9] (n = 844) |
| spirit-mind-fog | 74 | 97.3% [86.6, 99.5] (n = 74) |
| spirit-phantom-ward | 57 | 93.0% [80.4, 97.7] (n = 57) |
| spirit-spirit-silence | 71 | 78.9% [63.9, 88.7] (n = 71) |
| time-snare | 717 | 65.8% [60.6, 70.7] (n = 717) |
| undead-deathless | 76 | 82.9% [68.9, 91.4] (n = 76) |
| undead-grave-chill | 84 | 91.7% [80.0, 96.8] (n = 84) |
| undead-raise-the-fallen | 66 | 92.4% [79.3, 97.5] (n = 66) |
| war-horn | 816 | 54.9% [50.2, 59.5] (n = 816) |
| weakening-curse | 690 | 66.4% [61.4, 71.1] (n = 690) |
| winters-grasp | 3028 | 65.3% [62.9, 67.6] (n = 3028) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 888 (2.7%); chaotic-battlefield: 999 (3.0%); cherry-blossom-court: 973 (2.9%); dimensional-rift: 857 (2.6%); dragons-peak: 991 (3.0%); even-ground: 919 (2.8%); fateful-clash: 931 (2.8%); fortress-ruins: 985 (3.0%); gamblers-moon: 964 (2.9%); hailstorm: 970 (2.9%); heavens-gate: 949 (2.9%); heavy-fog: 816 (2.5%); infernal-eclipse: 1003 (3.0%); inverted-realm: 911 (2.7%); knights-kingdom: 963 (2.9%); lantern-festival: 978 (2.9%); ley-line-convergence: 910 (2.7%); meteor-shower: 953 (2.9%); mountain-pass: 904 (2.7%); null-field: 922 (2.8%); quicksand: 964 (2.9%); restless-graveyard: 922 (2.8%); sacred-ground: 952 (2.9%); scorching-sun: 856 (2.6%); scrap-foundry: 968 (2.9%); severed-bonds: 594 (1.8%); silent-sanctum: 881 (2.7%); smugglers-cove: 882 (2.7%); starlit-night: 867 (2.6%); tailwind: 967 (2.9%); titans-forge: 941 (2.8%); underdogs-arena: 835 (2.5%); untamed-wilds: 897 (2.7%); war-drums: 837 (2.5%); wild-surge: 1033 (3.1%); wind-festival: 982 (3.0%) |
| Chosen by the previous loser | blood-moon: 680; chaotic-battlefield: 731; cherry-blossom-court: 733; dimensional-rift: 665; dragons-peak: 723; even-ground: 707; fateful-clash: 695; fortress-ruins: 749; gamblers-moon: 700; hailstorm: 726; heavens-gate: 693; heavy-fog: 604; infernal-eclipse: 791; inverted-realm: 735; knights-kingdom: 747; lantern-festival: 738; ley-line-convergence: 722; meteor-shower: 717; mountain-pass: 668; null-field: 694; quicksand: 752; restless-graveyard: 702; sacred-ground: 736; scorching-sun: 668; scrap-foundry: 740; severed-bonds: 374; silent-sanctum: 697; smugglers-cove: 626; starlit-night: 667; tailwind: 723; titans-forge: 757; underdogs-arena: 651; untamed-wilds: 645; war-drums: 657; wild-surge: 829; wind-festival: 722 |
| The chooser wins the duel | 46.3% [45.5, 47.1] (n = 25164) |
| The winner of duel 1 wins the set | 63.7% [62.3, 65.2] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.22, sd 0.90; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 47.5% [46.1, 48.9] (n = 8582) | 41.3% [39.6, 43.1] (n = 6525) | mean 5.79, sd 4.58 | 16.0% [14.2, 18.0] (n = 3222) |
| high-risk | 45.3% [43.4, 47.2] (n = 4363) | 44.7% [42.4, 47.1] (n = 3229) | mean 6.91, sd 6.07 | 6.5% [4.9, 8.5] (n = 1534) |
| special-mechanic | 45.9% [44.2, 47.5] (n = 6745) | 43.4% [41.5, 45.4] (n = 4993) | mean 5.46, sd 4.34 | 9.0% [7.4, 10.8] (n = 2583) |
| universal-stat | 45.6% [43.8, 47.5] (n = 5474) | 39.9% [37.7, 42.0] (n = 3991) | mean 5.73, sd 4.62 | 41.6% [38.3, 45.0] (n = 2087) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins |
|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 888 | 680 | 39.4% [34.4, 44.7] (n = 680) | 37.8% [32.2, 43.8] (n = 537) | – |
| heavy-fog | universal-stat | 816 | 604 | 52.5% [47.1, 57.8] (n = 604) | 38.8% [32.8, 45.1] (n = 423) | – |
| knights-kingdom | faction | 963 | 747 | 47.1% [42.3, 52.0] (n = 747) | 36.1% [30.5, 42.2] (n = 526) | 88.1% [81.1, 92.8] (n = 202) |
| wind-festival | faction | 982 | 722 | 42.8% [37.7, 48.0] (n = 722) | 44.9% [39.1, 50.8] (n = 566) | 72.7% [61.5, 81.7] (n = 143) |
| chaotic-battlefield | special-mechanic | 999 | 731 | 45.6% [40.5, 50.7] (n = 731) | 45.6% [39.7, 51.6] (n = 531) | – |
| hailstorm | universal-stat | 970 | 726 | 47.5% [42.4, 52.7] (n = 726) | 39.8% [34.0, 46.0] (n = 512) | – |
| tailwind | universal-stat | 967 | 723 | 44.1% [39.3, 49.1] (n = 723) | 41.4% [35.7, 47.3] (n = 505) | – |
| fortress-ruins | universal-stat | 985 | 749 | 43.8% [38.9, 48.8] (n = 749) | 41.3% [35.7, 47.1] (n = 586) | – |
| scorching-sun | universal-stat | 856 | 668 | 45.4% [40.5, 50.3] (n = 668) | 39.1% [33.2, 45.5] (n = 460) | – |
| starlit-night | universal-stat | 867 | 667 | 46.3% [41.1, 51.6] (n = 667) | 41.5% [35.4, 47.9] (n = 489) | – |
| war-drums | universal-stat | 837 | 657 | 47.0% [41.7, 52.4] (n = 657) | 38.8% [33.0, 45.1] (n = 479) | – |
| smugglers-cove | faction | 882 | 626 | 47.8% [42.6, 53.0] (n = 626) | 43.3% [37.2, 49.5] (n = 506) | 67.4% [52.9, 79.2] (n = 89) |
| ley-line-convergence | faction | 910 | 722 | 48.5% [43.5, 53.5] (n = 722) | 39.9% [33.8, 46.3] (n = 529) | 62.8% [50.0, 74.0] (n = 113) |
| cherry-blossom-court | faction | 973 | 733 | 46.7% [41.8, 51.5] (n = 733) | 37.6% [32.0, 43.5] (n = 551) | 66.7% [51.8, 78.8] (n = 108) |
| infernal-eclipse | faction | 1003 | 791 | 48.9% [44.2, 53.7] (n = 791) | 42.7% [37.1, 48.6] (n = 571) | 81.1% [68.7, 89.3] (n = 111) |
| restless-graveyard | faction | 922 | 702 | 43.4% [38.5, 48.5] (n = 702) | 43.2% [37.5, 49.1] (n = 521) | 53.7% [40.4, 66.4] (n = 95) |
| untamed-wilds | faction | 897 | 645 | 44.8% [39.7, 50.0] (n = 645) | 42.7% [37.0, 48.7] (n = 517) | 76.3% [64.9, 84.9] (n = 131) |
| heavens-gate | faction | 949 | 693 | 47.8% [42.5, 53.1] (n = 693) | 37.1% [31.4, 43.2] (n = 542) | 60.5% [50.8, 69.3] (n = 215) |
| scrap-foundry | faction | 968 | 740 | 50.5% [45.5, 55.5] (n = 740) | 43.9% [38.2, 49.7] (n = 563) | 66.7% [55.0, 76.6] (n = 114) |
| dragons-peak | faction | 991 | 723 | 49.0% [44.1, 53.8] (n = 723) | 43.5% [37.7, 49.5] (n = 552) | 76.4% [67.4, 83.5] (n = 237) |
| lantern-festival | faction | 978 | 738 | 52.0% [47.0, 57.0] (n = 738) | 41.1% [35.8, 46.6] (n = 581) | 79.6% [66.3, 88.6] (n = 113) |
| inverted-realm | special-mechanic | 911 | 735 | 43.7% [38.7, 48.8] (n = 735) | 42.2% [36.6, 48.0] (n = 517) | – |
| silent-sanctum | special-mechanic | 881 | 697 | 49.4% [44.2, 54.5] (n = 697) | 38.0% [32.3, 44.1] (n = 513) | – |
| null-field | special-mechanic | 922 | 694 | 40.2% [35.4, 45.2] (n = 694) | 46.3% [40.8, 51.8] (n = 547) | – |
| severed-bonds | special-mechanic | 594 | 374 | 44.4% [37.3, 51.7] (n = 374) | 53.3% [45.9, 60.6] (n = 345) | – |
| even-ground | special-mechanic | 919 | 707 | 47.1% [42.1, 52.2] (n = 707) | 46.7% [40.7, 52.8] (n = 548) | – |
| quicksand | special-mechanic | 964 | 752 | 45.9% [40.8, 51.0] (n = 752) | 40.4% [34.5, 46.6] (n = 532) | – |
| sacred-ground | special-mechanic | 952 | 736 | 42.3% [37.5, 47.2] (n = 736) | 39.0% [33.1, 45.3] (n = 505) | – |
| underdogs-arena | special-mechanic | 835 | 651 | 52.8% [47.6, 58.1] (n = 651) | 41.6% [35.4, 48.1] (n = 471) | – |
| mountain-pass | special-mechanic | 904 | 668 | 47.5% [42.3, 52.6] (n = 668) | 43.8% [37.9, 49.9] (n = 484) | – |
| wild-surge | high-risk | 1033 | 829 | 44.3% [39.8, 48.8] (n = 829) | 44.6% [39.3, 50.1] (n = 610) | – |
| titans-forge | high-risk | 941 | 757 | 47.3% [42.5, 52.2] (n = 757) | 45.5% [39.4, 51.8] (n = 512) | – |
| fateful-clash | high-risk | 931 | 695 | 44.9% [39.8, 50.1] (n = 695) | 45.4% [39.4, 51.6] (n = 513) | – |
| dimensional-rift | high-risk | 857 | 665 | 46.6% [41.8, 51.5] (n = 665) | 45.8% [40.1, 51.7] (n = 456) | – |
| meteor-shower | high-risk | 953 | 717 | 42.1% [37.6, 46.8] (n = 717) | 43.6% [38.0, 49.3] (n = 535) | – |
| gamblers-moon | high-risk | 964 | 700 | 46.7% [42.5, 50.9] (n = 700) | 43.8% [39.0, 48.7] (n = 603) | – |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 38.49, sd 5.80; max 99 |
| Loser's power | mean 32.61, sd 4.66 |
| Margin | mean 5.88, sd 4.84; max 52 |
| Final power quantiles (10/25/50/75/90%) | 29 / 32 / 35 / 39 / 43 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 47.3% [47.0, 47.6] (n = 46589) |
| strength MODERATE | 53.3% [52.4, 54.2] (n = 16156) |
| strength STRONG | 68.8% [66.4, 71.2] (n = 2653) |
| strength EXCEPTIONAL | 74.6% [70.6, 78.3] (n = 930) |
| stat total 15 | 76.1% [69.6, 81.6] (n = 360) |
| stat total 16 | 73.7% [68.4, 78.3] (n = 570) |
| stat total 17 | 64.4% [57.9, 70.5] (n = 419) |
| stat total 18 | 69.7% [67.0, 72.2] (n = 2234) |
| stat total 19 | 53.1% [51.7, 54.4] (n = 8937) |
| stat total 20 | 53.6% [52.0, 55.1] (n = 7219) |
| stat total 21 | 46.7% [46.3, 47.1] (n = 41364) |
| stat total 22 | 52.2% [50.4, 54.1] (n = 5225) |
| submitted stance ATTACK | 50.8% [50.2, 51.4] (n = 30631) |
| submitted stance DEFENSE | 54.3% [53.5, 55.1] (n = 20770) |
| submitted stance SPEED | 42.5% [41.4, 43.5] (n = 14927) |
| Own ability decisive (all fighters) | 8.9% [8.7, 9.2] (n = 66223) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 118 | 92 | 97.8% [88.7, 99.6] (n = 92) | 73.7% [60.8, 83.5] (n = 118) | 95.7% [85.5, 98.8] (n = 92) | 22.8% [13.6, 35.8] (n = 92) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 93.5% [71.0, 98.9] (n = 31) | 83.9% [68.5, 92.6] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 67.7% [43.2, 85.3] (n = 31) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 46 | 89.1% [71.8, 96.4] (n = 46) | 66.7% [49.6, 80.3] (n = 66) | 95.7% [79.0, 99.2] (n = 46) | 39.1% [22.2, 59.2] (n = 46) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 36 | 88.9% [67.2, 96.9] (n = 36) | 88.0% [69.9, 95.9] (n = 50) | 94.4% [74.2, 99.0] (n = 36) | 50.0% [29.0, 71.0] (n = 36) |  |
| mage_storm_caller | Mage | STRONG | 18 | 114 | 91 | 85.7% [73.7, 92.8] (n = 91) | 71.1% [58.0, 81.3] (n = 114) | 91.2% [79.7, 96.5] (n = 91) | 39.6% [28.1, 52.3] (n = 91) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 78 | 48 | 85.4% [69.3, 93.8] (n = 48) | 75.6% [61.8, 85.6] (n = 78) | 100.0% [92.6, 100.0] (n = 48) | 33.3% [18.7, 52.0] (n = 48) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 284 | 198 | 85.4% [76.9, 91.1] (n = 198) | 68.3% [60.1, 75.5] (n = 284) | 92.4% [85.7, 96.1] (n = 198) | 22.2% [14.9, 31.8] (n = 198) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 27 | 85.2% [59.0, 95.8] (n = 27) | 69.6% [49.1, 84.4] (n = 46) | 92.6% [67.7, 98.7] (n = 27) | 63.0% [38.5, 82.2] (n = 27) |  |
| demon_soul_taker | Demon | STRONG | 18 | 132 | 90 | 84.4% [71.3, 92.2] (n = 90) | 63.6% [51.0, 74.6] (n = 132) | 93.3% [82.4, 97.7] (n = 90) | 18.9% [9.7, 33.5] (n = 90) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 92 | 61 | 83.6% [68.6, 92.3] (n = 61) | 72.8% [58.1, 83.8] (n = 92) | 95.1% [82.9, 98.7] (n = 61) | 21.3% [10.5, 38.4] (n = 61) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 100 | 60 | 83.3% [68.2, 92.1] (n = 60) | 68.0% [53.9, 79.4] (n = 100) | 96.7% [83.3, 99.4] (n = 60) | 16.7% [7.5, 33.0] (n = 60) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 46 | 26 | 80.8% [55.5, 93.4] (n = 26) | 82.6% [58.7, 94.1] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 73.1% [50.2, 88.0] (n = 26) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 60 | 30 | 80.0% [54.8, 93.0] (n = 30) | 61.7% [43.3, 77.2] (n = 60) | 93.3% [70.2, 98.8] (n = 30) | 53.3% [31.5, 74.0] (n = 30) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 72 | 44 | 79.5% [60.6, 90.8] (n = 44) | 77.8% [60.8, 88.8] (n = 72) | 95.5% [78.2, 99.2] (n = 44) | 45.5% [28.4, 63.7] (n = 44) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 54 | 34 | 79.4% [57.0, 91.8] (n = 34) | 74.1% [55.8, 86.6] (n = 54) | 100.0% [89.8, 100.0] (n = 34) | 26.5% [11.7, 49.3] (n = 34) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 68 | 43 | 79.1% [58.7, 90.9] (n = 43) | 55.9% [40.4, 70.3] (n = 68) | 90.7% [71.7, 97.4] (n = 43) | 18.6% [7.5, 39.2] (n = 43) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 296 | 186 | 79.0% [70.3, 85.7] (n = 186) | 71.6% [63.7, 78.4] (n = 296) | 100.0% [98.0, 100.0] (n = 186) | 16.4% [10.4, 24.9] (n = 177) | high |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 90 | 57 | 78.9% [61.1, 89.9] (n = 57) | 71.1% [57.4, 81.8] (n = 90) | 93.0% [77.7, 98.1] (n = 57) | 52.6% [35.6, 69.1] (n = 57) |  |
| mage_chronomancer | Mage | STRONG | 17 | 70 | 51 | 78.4% [60.8, 89.5] (n = 51) | 54.3% [38.1, 69.6] (n = 70) | 96.1% [80.8, 99.3] (n = 51) | 45.1% [28.7, 62.6] (n = 51) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 60 | 44 | 77.3% [56.6, 89.9] (n = 44) | 65.0% [47.1, 79.5] (n = 60) | 86.4% [66.7, 95.3] (n = 44) | 47.6% [28.3, 67.6] (n = 42) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 26 | 76.9% [49.7, 91.8] (n = 26) | 67.4% [47.5, 82.5] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 26.9% [10.9, 52.7] (n = 26) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 43 | 76.7% [56.9, 89.2] (n = 43) | 65.0% [47.5, 79.2] (n = 60) | 100.0% [91.8, 100.0] (n = 43) | 30.2% [15.4, 50.7] (n = 43) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 138 | 77 | 76.6% [60.2, 87.7] (n = 77) | 65.9% [53.8, 76.3] (n = 138) | 77.9% [61.2, 88.7] (n = 77) | 18.2% [9.3, 32.5] (n = 77) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 44 | 37 | 75.7% [53.5, 89.4] (n = 37) | 59.1% [39.6, 76.1] (n = 44) | 100.0% [90.6, 100.0] (n = 37) | 43.2% [25.0, 63.6] (n = 37) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 74 | 53 | 75.5% [56.6, 87.9] (n = 53) | 81.1% [66.4, 90.3] (n = 74) | 92.5% [76.2, 97.9] (n = 53) | 35.8% [21.2, 53.6] (n = 53) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 76 | 46 | 73.9% [53.6, 87.4] (n = 46) | 71.1% [55.5, 82.9] (n = 76) | 100.0% [92.3, 100.0] (n = 46) | 45.2% [27.0, 64.9] (n = 42) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 954 | 695 | 73.1% [68.4, 77.3] (n = 695) | 60.2% [55.7, 64.4] (n = 954) | 94.2% [91.3, 96.2] (n = 695) | 13.7% [10.7, 17.4] (n = 693) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 958 | 601 | 71.9% [66.6, 76.6] (n = 601) | 58.9% [54.6, 63.0] (n = 958) | 58.2% [52.4, 63.8] (n = 601) | 15.8% [12.1, 20.4] (n = 601) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 70 | 46 | 71.7% [52.2, 85.5] (n = 46) | 62.9% [45.0, 77.8] (n = 70) | 100.0% [92.3, 100.0] (n = 46) | 26.1% [13.1, 45.2] (n = 46) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 70 | 42 | 71.4% [50.1, 86.1] (n = 42) | 68.6% [53.2, 80.7] (n = 70) | 100.0% [91.6, 100.0] (n = 42) | 31.6% [15.4, 53.9] (n = 38) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 136 | 77 | 71.4% [55.6, 83.3] (n = 77) | 70.6% [58.9, 80.1] (n = 136) | 97.4% [86.6, 99.5] (n = 77) | 53.2% [38.0, 67.9] (n = 77) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 112 | 66 | 71.2% [54.2, 83.8] (n = 66) | 47.3% [35.4, 59.6] (n = 112) | 100.0% [94.5, 100.0] (n = 66) | 28.8% [16.9, 44.6] (n = 66) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 72 | 45 | 71.1% [51.1, 85.3] (n = 45) | 63.9% [47.5, 77.6] (n = 72) | 100.0% [92.1, 100.0] (n = 45) | 8.9% [2.5, 27.3] (n = 45) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 72 | 38 | 71.1% [50.2, 85.7] (n = 38) | 62.5% [45.4, 76.9] (n = 72) | 89.5% [68.5, 97.1] (n = 38) | 31.6% [15.2, 54.4] (n = 38) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 38 | 71.1% [49.0, 86.2] (n = 38) | 74.3% [58.6, 85.5] (n = 70) | 94.7% [75.4, 99.1] (n = 38) | 31.6% [15.9, 52.9] (n = 38) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 48 | 70.8% [50.8, 85.1] (n = 48) | 57.8% [41.6, 72.5] (n = 64) | 95.8% [79.8, 99.3] (n = 48) | 43.8% [26.5, 62.7] (n = 48) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 140 | 82 | 70.7% [55.8, 82.2] (n = 82) | 54.3% [43.4, 64.8] (n = 140) | 81.7% [65.6, 91.3] (n = 82) | 34.1% [21.7, 49.2] (n = 82) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 128 | 98 | 69.4% [54.3, 81.2] (n = 98) | 57.8% [44.9, 69.8] (n = 128) | 100.0% [96.2, 100.0] (n = 98) | 22.4% [13.5, 35.0] (n = 98) |  |
| mage_alchemist | Mage | STRONG | 18 | 100 | 78 | 69.2% [56.9, 79.3] (n = 78) | 53.0% [40.3, 65.3] (n = 100) | 96.2% [86.1, 99.0] (n = 78) | 37.2% [25.8, 50.2] (n = 78) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 130 | 77 | 67.5% [52.8, 79.5] (n = 77) | 57.7% [46.3, 68.4] (n = 130) | 77.9% [61.3, 88.7] (n = 77) | 39.0% [25.4, 54.5] (n = 77) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 27 | 66.7% [41.1, 85.1] (n = 27) | 64.8% [46.4, 79.7] (n = 54) | 92.6% [67.7, 98.7] (n = 27) | 59.3% [34.6, 80.0] (n = 27) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 532 | 357 | 66.4% [59.7, 72.5] (n = 357) | 57.1% [51.2, 62.9] (n = 532) | 98.3% [95.2, 99.4] (n = 357) | 21.6% [16.5, 27.7] (n = 357) | high |
| dragon_blood_drake | Dragon | MODERATE | 19 | 242 | 162 | 66.0% [54.6, 75.9] (n = 162) | 60.3% [51.7, 68.4] (n = 242) | 94.4% [87.5, 97.6] (n = 162) | 15.4% [9.1, 25.0] (n = 162) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 258 | 140 | 65.7% [54.6, 75.3] (n = 140) | 53.5% [44.6, 62.1] (n = 258) | 97.1% [90.4, 99.2] (n = 140) | 19.3% [11.9, 29.7] (n = 140) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 100 | 66 | 65.2% [48.4, 78.8] (n = 66) | 66.0% [51.9, 77.8] (n = 100) | 68.2% [50.7, 81.7] (n = 66) | 22.7% [12.5, 37.7] (n = 66) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 220 | 152 | 65.1% [54.8, 74.2] (n = 152) | 53.6% [45.0, 62.1] (n = 220) | 93.4% [84.4, 97.4] (n = 152) | 23.3% [15.6, 33.3] (n = 150) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 690 | 660 | 64.8% [59.2, 70.1] (n = 660) | 49.4% [44.2, 54.7] (n = 690) | 94.8% [91.0, 97.1] (n = 660) | 15.6% [12.3, 19.6] (n = 660) | high |
| knight_stone_wall | Knight | MODERATE | 19 | 234 | 203 | 64.0% [55.4, 71.8] (n = 203) | 56.8% [47.4, 65.8] (n = 234) | 94.1% [87.7, 97.3] (n = 203) | 12.3% [7.5, 19.5] (n = 203) | high |
| beast_sabertooth | Beast | MODERATE | 19 | 284 | 174 | 63.8% [53.8, 72.7] (n = 174) | 62.3% [53.4, 70.5] (n = 284) | 61.5% [51.6, 70.5] (n = 174) | 12.1% [6.8, 20.4] (n = 174) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 428 | 294 | 63.3% [55.5, 70.4] (n = 294) | 62.1% [55.4, 68.5] (n = 428) | 27.6% [21.1, 35.1] (n = 294) | 6.5% [3.5, 11.6] (n = 292) | high |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 270 | 181 | 63.0% [53.0, 71.9] (n = 181) | 52.2% [44.1, 60.2] (n = 270) | 85.6% [76.4, 91.7] (n = 181) | 12.7% [7.3, 21.2] (n = 181) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 514 | 400 | 62.5% [55.6, 68.9] (n = 400) | 59.9% [53.8, 65.7] (n = 514) | 96.0% [92.3, 98.0] (n = 400) | 15.3% [11.1, 20.6] (n = 400) | high |
| undead_grave_warden | Undead | STRONG | 18 | 98 | 64 | 62.5% [43.8, 78.1] (n = 64) | 51.0% [36.9, 65.0] (n = 98) | 81.3% [64.3, 91.3] (n = 64) | 10.9% [4.3, 24.9] (n = 64) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 222 | 138 | 62.3% [51.2, 72.3] (n = 138) | 51.8% [42.1, 61.3] (n = 222) | 30.4% [21.7, 40.9] (n = 138) | 8.0% [3.9, 15.6] (n = 138) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 132 | 82 | 62.2% [47.0, 75.3] (n = 82) | 52.3% [40.5, 63.8] (n = 132) | 91.5% [80.4, 96.6] (n = 82) | 28.0% [16.3, 43.9] (n = 82) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 171 | 62.0% [52.2, 70.9] (n = 171) | 49.6% [40.7, 58.4] (n = 228) | 91.2% [82.6, 95.8] (n = 171) | 23.4% [15.8, 33.2] (n = 171) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 606 | 574 | 61.7% [55.9, 67.1] (n = 574) | 47.7% [41.7, 53.7] (n = 606) | 89.2% [84.5, 92.6] (n = 574) | 17.4% [13.7, 21.9] (n = 574) | high |
| undead_banshee | Undead | STRONG | 18 | 138 | 78 | 61.5% [46.4, 74.7] (n = 78) | 53.6% [42.1, 64.8] (n = 138) | 98.7% [93.0, 99.8] (n = 78) | 24.4% [14.3, 38.3] (n = 78) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 600 | 61.3% [55.3, 67.0] (n = 600) | 48.6% [42.6, 54.6] (n = 626) | 63.3% [57.3, 69.0] (n = 600) | 15.0% [11.4, 19.6] (n = 600) | high |
| beast_howling_warg | Beast | MODERATE | 19 | 236 | 180 | 61.1% [51.1, 70.3] (n = 180) | 55.5% [46.2, 64.5] (n = 236) | 65.6% [54.8, 74.9] (n = 180) | 15.0% [9.0, 23.9] (n = 180) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 240 | 159 | 60.4% [50.4, 69.6] (n = 159) | 53.8% [44.8, 62.4] (n = 240) | 52.8% [41.9, 63.5] (n = 159) | 13.2% [7.7, 21.7] (n = 159) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 258 | 209 | 60.3% [51.2, 68.8] (n = 209) | 49.2% [40.4, 58.1] (n = 258) | 94.3% [88.2, 97.3] (n = 209) | 28.7% [21.3, 37.4] (n = 209) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 1972 | 1748 | 60.2% [57.0, 63.3] (n = 1748) | 55.9% [52.9, 58.9] (n = 1972) | 95.1% [93.3, 96.5] (n = 1748) | 12.6% [10.6, 14.8] (n = 1748) | high |
| demon_dread_marquis | Demon | STRONG | 18 | 100 | 72 | 59.7% [43.7, 73.9] (n = 72) | 67.0% [52.8, 78.7] (n = 100) | 91.7% [78.0, 97.2] (n = 72) | 12.5% [5.5, 25.9] (n = 72) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 286 | 192 | 59.4% [49.7, 68.4] (n = 192) | 57.0% [49.4, 64.3] (n = 286) | 42.7% [33.5, 52.5] (n = 192) | 5.2% [2.4, 10.7] (n = 192) |  |
| beast_cave_bear | Beast | WEAK | 21 | 704 | 691 | 58.9% [53.7, 63.9] (n = 691) | 53.1% [47.7, 58.4] (n = 704) | 96.2% [93.8, 97.8] (n = 691) | 17.4% [14.0, 21.4] (n = 691) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 876 | 650 | 58.8% [53.2, 64.1] (n = 650) | 52.1% [47.2, 56.8] (n = 876) | 27.5% [23.1, 32.4] (n = 650) | 5.4% [3.4, 8.5] (n = 595) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 646 | 596 | 58.6% [52.7, 64.2] (n = 596) | 51.1% [45.3, 56.8] (n = 646) | 88.6% [84.5, 91.7] (n = 596) | 14.8% [11.2, 19.2] (n = 596) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1046 | 1019 | 57.9% [53.6, 62.1] (n = 1019) | 49.7% [45.2, 54.2] (n = 1046) | 0.0% [0.0, 0.4] (n = 1019) | 0.0% [0.0, 0.4] (n = 1019) |  |
| mech_assimilator | Mech | STRONG | 18 | 92 | 59 | 57.6% [40.0, 73.5] (n = 59) | 59.8% [45.2, 72.8] (n = 92) | 89.8% [74.0, 96.5] (n = 59) | 20.3% [9.7, 37.8] (n = 59) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 240 | 165 | 57.6% [46.6, 67.8] (n = 165) | 48.8% [39.8, 57.7] (n = 240) | 67.3% [55.2, 77.4] (n = 165) | 14.5% [8.5, 23.8] (n = 165) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 120 | 73 | 57.5% [42.4, 71.4] (n = 73) | 60.0% [47.9, 71.0] (n = 120) | 100.0% [95.0, 100.0] (n = 73) | 27.1% [16.3, 41.5] (n = 70) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 740 | 653 | 57.3% [51.8, 62.6] (n = 653) | 45.1% [40.2, 50.1] (n = 740) | 42.6% [36.9, 48.4] (n = 653) | 21.5% [17.2, 26.5] (n = 651) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 278 | 194 | 57.2% [48.2, 65.8] (n = 194) | 46.0% [38.7, 53.6] (n = 278) | 48.5% [39.6, 57.4] (n = 194) | 13.9% [8.5, 21.9] (n = 194) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 614 | 580 | 57.1% [51.0, 63.0] (n = 580) | 47.9% [42.5, 53.3] (n = 614) | 17.9% [13.7, 23.0] (n = 580) | 4.9% [3.0, 7.8] (n = 576) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 406 | 333 | 57.1% [49.5, 64.3] (n = 333) | 46.8% [39.9, 53.8] (n = 406) | 54.1% [46.6, 61.3] (n = 333) | 26.0% [20.3, 32.6] (n = 331) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1964 | 1905 | 57.0% [53.9, 60.1] (n = 1905) | 54.2% [51.1, 57.2] (n = 1964) | 34.8% [31.3, 38.4] (n = 1905) | 5.7% [4.4, 7.4] (n = 1905) |  |
| mech_power_converter | Mech | MODERATE | 19 | 196 | 115 | 56.5% [44.0, 68.3] (n = 115) | 45.9% [36.1, 56.0] (n = 196) | 96.5% [88.1, 99.0] (n = 115) | 16.5% [9.5, 27.3] (n = 115) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 264 | 222 | 56.3% [47.6, 64.6] (n = 222) | 53.4% [46.0, 60.7] (n = 264) | 35.1% [26.7, 44.6] (n = 222) | 4.5% [2.2, 9.2] (n = 222) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 62 | 41 | 56.1% [35.5, 74.8] (n = 41) | 43.5% [29.1, 59.2] (n = 62) | 95.1% [76.9, 99.1] (n = 41) | 24.4% [11.4, 44.8] (n = 41) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 240 | 149 | 55.7% [43.9, 66.9] (n = 149) | 51.7% [42.6, 60.6] (n = 240) | 22.8% [14.6, 33.8] (n = 149) | 5.4% [1.7, 15.4] (n = 149) |  |
| beast_wild_boar | Beast | WEAK | 21 | 700 | 663 | 55.5% [49.9, 60.9] (n = 663) | 54.0% [48.5, 59.4] (n = 700) | 13.3% [9.7, 17.8] (n = 663) | 4.5% [2.8, 7.2] (n = 663) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1822 | 1651 | 55.4% [52.0, 58.7] (n = 1651) | 56.1% [53.0, 59.2] (n = 1822) | 15.3% [13.1, 17.9] (n = 1651) | 4.2% [3.0, 5.7] (n = 1651) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 908 | 602 | 55.0% [49.1, 60.7] (n = 602) | 53.7% [49.0, 58.4] (n = 908) | 43.5% [38.2, 49.0] (n = 602) | 7.1% [4.8, 10.4] (n = 602) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 175 | 54.9% [44.9, 64.5] (n = 175) | 48.2% [39.5, 56.9] (n = 272) | 18.3% [11.2, 28.4] (n = 175) | 1.1% [0.2, 6.2] (n = 175) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 276 | 206 | 54.9% [46.0, 63.4] (n = 206) | 56.2% [47.8, 64.2] (n = 276) | 61.2% [51.8, 69.8] (n = 206) | 4.4% [2.0, 9.5] (n = 206) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 240 | 137 | 54.7% [42.9, 66.1] (n = 137) | 50.4% [41.3, 59.5] (n = 240) | 98.5% [92.2, 99.7] (n = 137) | 9.5% [4.7, 18.2] (n = 137) |  |
| mech_steam_golem | Mech | WEAK | 21 | 666 | 650 | 54.6% [49.3, 59.9] (n = 650) | 48.3% [43.0, 53.7] (n = 666) | 7.1% [4.8, 10.4] (n = 650) | 1.2% [0.5, 3.1] (n = 650) |  |
| mage_star_sage | Mage | MODERATE | 20 | 406 | 319 | 54.5% [46.9, 62.0] (n = 319) | 50.7% [44.0, 57.4] (n = 406) | 61.8% [54.2, 68.7] (n = 319) | 18.5% [13.6, 24.6] (n = 319) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 700 | 673 | 54.5% [49.2, 59.8] (n = 673) | 46.3% [41.2, 51.5] (n = 700) | 41.5% [35.7, 47.5] (n = 673) | 7.3% [5.1, 10.3] (n = 673) |  |
| undead_ghoul | Undead | MODERATE | 19 | 256 | 190 | 54.2% [44.3, 63.8] (n = 190) | 59.8% [51.4, 67.6] (n = 256) | 97.9% [92.8, 99.4] (n = 190) | 24.2% [16.8, 33.5] (n = 190) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1940 | 1710 | 54.1% [50.8, 57.4] (n = 1710) | 55.6% [52.5, 58.5] (n = 1940) | 18.5% [16.0, 21.4] (n = 1710) | 4.6% [3.3, 6.2] (n = 1710) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 278 | 159 | 54.1% [43.2, 64.6] (n = 159) | 50.7% [42.3, 59.1] (n = 278) | 55.3% [44.0, 66.1] (n = 159) | 19.5% [12.8, 28.6] (n = 159) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 726 | 656 | 53.7% [48.3, 59.0] (n = 656) | 50.1% [44.9, 55.4] (n = 726) | 47.1% [41.8, 52.4] (n = 656) | 10.5% [7.7, 14.2] (n = 656) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 878 | 826 | 53.6% [48.6, 58.6] (n = 826) | 48.7% [44.2, 53.3] (n = 878) | 0.0% [0.0, 0.5] (n = 826) | 0.0% [0.0, 0.5] (n = 826) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 176 | 163 | 53.4% [42.0, 64.4] (n = 163) | 58.5% [47.8, 68.5] (n = 176) | 55.2% [43.1, 66.8] (n = 163) | 9.2% [4.7, 17.1] (n = 163) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 138 | 107 | 53.3% [42.4, 63.8] (n = 107) | 49.3% [38.2, 60.5] (n = 138) | 37.4% [26.1, 50.2] (n = 107) | 8.4% [3.7, 18.0] (n = 107) |  |
| undead_grave_digger | Undead | WEAK | 21 | 620 | 570 | 53.2% [47.2, 59.0] (n = 570) | 52.9% [47.2, 58.5] (n = 620) | 35.4% [29.8, 41.5] (n = 570) | 13.7% [10.4, 17.9] (n = 570) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 868 | 827 | 53.0% [48.1, 57.7] (n = 827) | 46.3% [41.6, 51.1] (n = 868) | 19.8% [16.1, 24.2] (n = 827) | 2.2% [1.2, 3.9] (n = 827) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 136 | 87 | 52.9% [39.1, 66.3] (n = 87) | 64.0% [51.5, 74.8] (n = 136) | 18.4% [8.9, 34.1] (n = 87) | 0.0% [0.0, 4.2] (n = 87) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 114 | 71 | 52.1% [36.5, 67.3] (n = 71) | 59.6% [46.9, 71.2] (n = 114) | 97.2% [85.6, 99.5] (n = 71) | 5.6% [1.8, 16.1] (n = 71) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 276 | 170 | 51.8% [41.6, 61.8] (n = 170) | 51.1% [43.0, 59.2] (n = 276) | 80.6% [70.2, 88.0] (n = 170) | 9.4% [5.3, 16.3] (n = 170) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 232 | 149 | 51.7% [41.1, 62.1] (n = 149) | 53.4% [44.1, 62.5] (n = 232) | 30.2% [21.2, 41.1] (n = 149) | 8.7% [4.4, 16.5] (n = 149) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 244 | 151 | 51.7% [41.4, 61.7] (n = 151) | 44.3% [35.9, 53.0] (n = 244) | 43.7% [34.2, 53.7] (n = 151) | 6.6% [2.9, 14.6] (n = 151) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 256 | 188 | 51.6% [41.6, 61.5] (n = 188) | 51.6% [43.6, 59.4] (n = 256) | 95.2% [89.1, 98.0] (n = 188) | 20.2% [13.0, 30.0] (n = 188) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 872 | 647 | 51.3% [45.9, 56.6] (n = 647) | 56.8% [52.3, 61.2] (n = 872) | 63.7% [58.0, 69.0] (n = 647) | 19.0% [15.1, 23.7] (n = 647) |  |
| undead_wraith | Undead | MODERATE | 19 | 258 | 158 | 51.3% [40.0, 62.4] (n = 158) | 45.0% [35.4, 54.9] (n = 258) | 46.8% [36.9, 57.1] (n = 158) | 12.7% [7.3, 21.0] (n = 158) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 954 | 918 | 51.0% [46.2, 55.7] (n = 918) | 45.1% [40.6, 49.6] (n = 954) | 24.8% [20.6, 29.6] (n = 918) | 2.3% [1.2, 4.2] (n = 918) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 270 | 177 | 50.8% [40.6, 61.0] (n = 177) | 47.0% [39.3, 55.0] (n = 270) | 96.6% [90.5, 98.8] (n = 177) | 18.1% [11.3, 27.6] (n = 177) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 368 | 250 | 50.8% [42.3, 59.2] (n = 250) | 43.5% [36.7, 50.5] (n = 368) | 69.6% [59.9, 77.8] (n = 250) | 11.2% [6.6, 18.3] (n = 250) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1868 | 1682 | 50.7% [47.2, 54.1] (n = 1682) | 54.9% [51.7, 58.1] (n = 1868) | 22.1% [19.1, 25.3] (n = 1682) | 4.8% [3.5, 6.5] (n = 1682) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 376 | 280 | 50.4% [42.4, 58.3] (n = 280) | 46.3% [39.5, 53.2] (n = 376) | 86.1% [79.3, 90.9] (n = 280) | 11.8% [7.6, 17.9] (n = 280) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 276 | 193 | 50.3% [41.1, 59.4] (n = 193) | 48.6% [40.2, 57.0] (n = 276) | 90.7% [83.4, 95.0] (n = 193) | 13.0% [7.8, 20.8] (n = 193) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 420 | 327 | 50.2% [42.8, 57.5] (n = 327) | 44.3% [37.5, 51.3] (n = 420) | 57.5% [49.2, 65.4] (n = 327) | 10.1% [6.4, 15.5] (n = 327) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 840 | 790 | 50.1% [45.1, 55.2] (n = 790) | 43.7% [38.8, 48.7] (n = 840) | 4.3% [2.8, 6.6] (n = 790) | 1.1% [0.5, 2.5] (n = 790) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 214 | 136 | 49.3% [38.8, 59.7] (n = 136) | 45.8% [36.4, 55.5] (n = 214) | 51.5% [39.7, 63.0] (n = 136) | 15.4% [8.9, 25.5] (n = 136) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 724 | 650 | 48.8% [43.2, 54.4] (n = 650) | 46.8% [41.7, 52.0] (n = 724) | 40.9% [35.4, 46.7] (n = 650) | 12.6% [9.4, 16.8] (n = 650) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 642 | 597 | 48.6% [42.8, 54.4] (n = 597) | 44.9% [39.5, 50.4] (n = 642) | 34.8% [29.0, 41.2] (n = 597) | 6.7% [4.3, 10.2] (n = 597) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 248 | 162 | 48.1% [37.3, 59.1] (n = 162) | 49.2% [40.0, 58.4] (n = 248) | 84.0% [73.2, 90.9] (n = 162) | 14.2% [8.6, 22.4] (n = 162) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 256 | 175 | 48.0% [37.6, 58.6] (n = 175) | 39.8% [31.9, 48.3] (n = 256) | 81.1% [71.0, 88.3] (n = 175) | 29.0% [19.9, 40.1] (n = 169) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1912 | 1697 | 47.3% [44.0, 50.5] (n = 1697) | 46.6% [43.7, 49.5] (n = 1912) | 26.9% [24.1, 30.0] (n = 1697) | 7.4% [5.8, 9.3] (n = 1697) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 244 | 138 | 47.1% [36.4, 58.0] (n = 138) | 45.9% [37.1, 55.0] (n = 244) | 58.7% [45.7, 70.6] (n = 138) | 10.9% [5.8, 19.4] (n = 138) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 688 | 610 | 46.9% [41.4, 52.5] (n = 610) | 46.5% [41.2, 51.9] (n = 688) | 96.7% [93.5, 98.4] (n = 610) | 10.3% [7.4, 14.2] (n = 610) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 870 | 845 | 46.7% [41.9, 51.7] (n = 845) | 42.3% [37.9, 46.8] (n = 870) | 20.5% [16.6, 25.0] (n = 845) | 1.3% [0.6, 2.8] (n = 845) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 702 | 679 | 46.7% [41.2, 52.2] (n = 679) | 43.3% [38.3, 48.5] (n = 702) | 3.8% [2.2, 6.7] (n = 679) | 1.5% [0.6, 3.4] (n = 679) |  |
| knight_iron_charger | Knight | WEAK | 21 | 638 | 588 | 46.6% [40.9, 52.3] (n = 588) | 49.5% [44.0, 55.0] (n = 638) | 5.4% [3.3, 8.8] (n = 588) | 0.3% [0.1, 1.9] (n = 588) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 426 | 355 | 46.5% [39.9, 53.1] (n = 355) | 50.5% [43.6, 57.3] (n = 426) | 2.5% [0.9, 6.9] (n = 355) | 0.3% [0.0, 1.6] (n = 355) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 262 | 193 | 46.1% [36.5, 56.0] (n = 193) | 56.1% [47.9, 64.0] (n = 262) | 41.5% [31.9, 51.7] (n = 193) | 9.3% [5.2, 16.2] (n = 193) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 448 | 282 | 46.1% [38.4, 54.0] (n = 282) | 44.4% [38.0, 51.0] (n = 448) | 29.4% [23.0, 36.8] (n = 282) | 10.6% [6.8, 16.3] (n = 282) |  |
| undead_revenant | Undead | MODERATE | 19 | 246 | 137 | 46.0% [34.4, 58.0] (n = 137) | 50.0% [41.2, 58.8] (n = 246) | 27.7% [19.0, 38.5] (n = 137) | 13.1% [7.5, 22.1] (n = 137) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 244 | 161 | 46.0% [36.4, 55.8] (n = 161) | 34.8% [26.9, 43.7] (n = 244) | 34.2% [25.0, 44.7] (n = 161) | 4.4% [1.7, 11.0] (n = 159) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 640 | 594 | 45.8% [40.1, 51.6] (n = 594) | 45.0% [39.5, 50.6] (n = 640) | 19.7% [15.4, 24.9] (n = 594) | 3.4% [1.9, 5.9] (n = 594) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 788 | 713 | 45.7% [40.7, 50.8] (n = 713) | 52.3% [47.4, 57.1] (n = 788) | 32.8% [28.0, 38.1] (n = 713) | 10.8% [8.1, 14.3] (n = 713) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 736 | 660 | 45.6% [40.5, 50.8] (n = 660) | 47.0% [41.8, 52.3] (n = 736) | 85.2% [80.4, 88.9] (n = 660) | 13.0% [10.0, 16.9] (n = 660) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 680 | 623 | 45.6% [40.3, 51.0] (n = 623) | 48.1% [42.7, 53.5] (n = 680) | 23.6% [19.0, 28.9] (n = 623) | 7.4% [5.0, 10.8] (n = 623) |  |
| mech_gear_scout | Mech | WEAK | 21 | 610 | 548 | 45.3% [39.3, 51.3] (n = 548) | 46.2% [40.5, 52.1] (n = 610) | 96.7% [93.5, 98.4] (n = 548) | 16.2% [12.7, 20.6] (n = 548) |  |
| beast_den_mother | Beast | MODERATE | 20 | 434 | 343 | 45.2% [38.0, 52.6] (n = 343) | 42.6% [36.3, 49.2] (n = 434) | 56.3% [47.8, 64.4] (n = 343) | 8.5% [5.0, 14.1] (n = 341) |  |
| mech_signal_relay | Mech | WEAK | 21 | 722 | 509 | 45.2% [39.1, 51.4] (n = 509) | 44.5% [39.4, 49.6] (n = 722) | 48.7% [42.1, 55.4] (n = 509) | 11.8% [8.4, 16.3] (n = 509) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 88 | 51 | 45.1% [27.1, 64.4] (n = 51) | 56.8% [40.7, 71.6] (n = 88) | 92.2% [75.4, 97.8] (n = 51) | 37.3% [20.7, 57.5] (n = 51) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 38 | 44.7% [25.6, 65.6] (n = 38) | 53.1% [37.4, 68.2] (n = 64) | 100.0% [90.8, 100.0] (n = 38) | 15.8% [5.5, 37.4] (n = 38) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 264 | 159 | 44.7% [34.5, 55.3] (n = 159) | 49.2% [40.9, 57.7] (n = 264) | 76.7% [66.9, 84.3] (n = 159) | 11.9% [6.9, 19.8] (n = 159) |  |
| undead_bone_archer | Undead | WEAK | 21 | 552 | 483 | 44.5% [38.3, 50.9] (n = 483) | 47.1% [41.4, 52.8] (n = 552) | 39.3% [32.8, 46.3] (n = 483) | 10.1% [7.1, 14.2] (n = 483) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 204 | 147 | 44.2% [32.2, 57.0] (n = 147) | 50.5% [40.5, 60.5] (n = 204) | 30.6% [21.4, 41.6] (n = 147) | 4.8% [1.9, 11.7] (n = 147) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 250 | 172 | 44.2% [34.7, 54.2] (n = 172) | 50.4% [41.8, 59.0] (n = 250) | 94.2% [87.1, 97.5] (n = 172) | 14.5% [8.8, 23.2] (n = 172) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 584 | 532 | 44.2% [38.6, 49.9] (n = 532) | 45.0% [39.4, 50.8] (n = 584) | 18.6% [14.1, 24.1] (n = 532) | 3.2% [1.7, 6.0] (n = 532) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 412 | 269 | 43.5% [35.0, 52.4] (n = 269) | 42.2% [35.2, 49.6] (n = 412) | 0.0% [0.0, 1.4] (n = 269) | 0.0% [0.0, 1.4] (n = 269) |  |
| mech_logic_core | Mech | MODERATE | 20 | 392 | 293 | 43.3% [35.7, 51.4] (n = 293) | 41.8% [35.0, 49.0] (n = 392) | 46.4% [38.7, 54.3] (n = 293) | 10.6% [6.7, 16.3] (n = 293) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 242 | 146 | 43.2% [33.0, 53.9] (n = 146) | 50.4% [41.0, 59.8] (n = 242) | 81.5% [72.0, 88.3] (n = 146) | 15.1% [9.1, 23.8] (n = 146) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 344 | 260 | 43.1% [35.1, 51.4] (n = 260) | 42.2% [34.4, 50.3] (n = 344) | 45.0% [35.4, 54.9] (n = 260) | 4.6% [1.9, 10.8] (n = 260) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 646 | 569 | 42.9% [37.2, 48.7] (n = 569) | 44.6% [39.3, 50.0] (n = 646) | 95.4% [92.1, 97.4] (n = 569) | 19.3% [15.1, 24.4] (n = 569) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 668 | 523 | 42.6% [36.8, 48.7] (n = 523) | 45.5% [40.0, 51.1] (n = 668) | 47.0% [40.7, 53.4] (n = 523) | 6.3% [4.0, 9.9] (n = 523) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 756 | 682 | 42.5% [37.4, 47.8] (n = 682) | 47.9% [42.8, 53.0] (n = 756) | 74.8% [69.7, 79.3] (n = 682) | 16.3% [12.8, 20.4] (n = 682) |  |
| beast_silverback | Beast | MODERATE | 20 | 462 | 365 | 42.5% [35.7, 49.6] (n = 365) | 50.2% [43.4, 57.1] (n = 462) | 28.8% [22.5, 36.0] (n = 365) | 6.0% [3.4, 10.3] (n = 365) |  |
| demon_night_terror | Demon | MODERATE | 19 | 258 | 177 | 42.4% [32.9, 52.5] (n = 177) | 40.3% [32.4, 48.8] (n = 258) | 25.4% [17.1, 36.1] (n = 177) | 6.2% [3.0, 12.6] (n = 177) |  |
| mech_siege_frame | Mech | STRONG | 18 | 126 | 81 | 42.0% [28.7, 56.6] (n = 81) | 35.7% [25.1, 48.0] (n = 126) | 70.4% [55.9, 81.6] (n = 81) | 16.0% [7.8, 30.1] (n = 81) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 682 | 600 | 41.8% [36.4, 47.5] (n = 600) | 45.6% [40.2, 51.1] (n = 682) | 23.0% [18.5, 28.2] (n = 600) | 4.3% [2.7, 7.0] (n = 600) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 282 | 171 | 41.5% [32.3, 51.3] (n = 171) | 39.7% [32.5, 47.4] (n = 282) | 25.1% [17.6, 34.5] (n = 171) | 5.8% [2.6, 12.8] (n = 171) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 212 | 165 | 40.6% [30.6, 51.5] (n = 165) | 40.1% [30.6, 50.4] (n = 212) | 27.9% [20.0, 37.4] (n = 165) | 3.6% [1.4, 9.2] (n = 165) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 68 | 52 | 40.4% [23.9, 59.4] (n = 52) | 54.4% [38.1, 69.8] (n = 68) | 92.3% [67.3, 98.6] (n = 52) | 9.6% [3.2, 25.5] (n = 52) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 662 | 610 | 40.2% [34.9, 45.6] (n = 610) | 44.6% [39.3, 50.0] (n = 662) | 13.1% [9.6, 17.7] (n = 610) | 2.3% [1.1, 4.7] (n = 610) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 648 | 530 | 40.0% [34.5, 45.8] (n = 530) | 45.4% [39.8, 51.0] (n = 648) | 13.4% [9.7, 18.2] (n = 530) | 3.0% [1.6, 5.8] (n = 530) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 710 | 659 | 38.8% [33.6, 44.3] (n = 659) | 43.1% [37.9, 48.5] (n = 710) | 44.0% [39.4, 48.7] (n = 659) | 3.8% [2.2, 6.4] (n = 659) | low |
| ninja_moon_veil | Ninja | WEAK | 21 | 704 | 657 | 38.7% [33.7, 43.9] (n = 657) | 43.3% [38.2, 48.6] (n = 704) | 21.8% [17.6, 26.7] (n = 657) | 6.1% [4.1, 9.0] (n = 657) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 296 | 203 | 38.4% [29.3, 48.5] (n = 203) | 40.2% [32.2, 48.8] (n = 296) | 97.0% [91.8, 99.0] (n = 203) | 10.8% [6.2, 18.4] (n = 203) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 726 | 594 | 37.7% [32.5, 43.2] (n = 594) | 43.4% [38.5, 48.4] (n = 726) | 39.1% [33.7, 44.7] (n = 594) | 6.6% [4.4, 9.8] (n = 594) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 50 | 30 | 36.7% [18.0, 60.5] (n = 30) | 68.0% [46.5, 83.9] (n = 50) | 100.0% [88.6, 100.0] (n = 30) | 6.7% [1.2, 29.8] (n = 30) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 442 | 348 | 36.5% [30.3, 43.2] (n = 348) | 41.2% [35.0, 47.7] (n = 442) | 14.4% [9.9, 20.4] (n = 348) | 4.3% [2.3, 8.1] (n = 348) | low |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 684 | 628 | 36.5% [31.2, 42.0] (n = 628) | 45.5% [40.2, 50.9] (n = 684) | 5.7% [3.5, 9.2] (n = 628) | 1.0% [0.3, 2.7] (n = 628) | low |
| knight_grail_seeker | Knight | WEAK | 21 | 1950 | 1722 | 36.1% [33.1, 39.2] (n = 1722) | 50.0% [47.0, 53.0] (n = 1950) | 5.5% [4.0, 7.5] (n = 1722) | 1.2% [0.7, 2.2] (n = 1722) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 272 | 192 | 35.9% [27.6, 45.2] (n = 192) | 38.2% [30.5, 46.6] (n = 272) | 98.4% [94.2, 99.6] (n = 192) | 12.0% [7.1, 19.5] (n = 192) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 622 | 559 | 35.4% [30.2, 41.0] (n = 559) | 41.8% [36.4, 47.4] (n = 622) | 35.6% [30.6, 40.9] (n = 559) | 8.1% [5.6, 11.5] (n = 559) | low |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1830 | 1598 | 35.4% [32.2, 38.7] (n = 1598) | 46.1% [43.0, 49.3] (n = 1830) | 12.8% [10.3, 15.7] (n = 1598) | 4.6% [3.3, 6.4] (n = 1598) | low |
| undead_restless_shade | Undead | WEAK | 21 | 626 | 557 | 34.6% [29.3, 40.4] (n = 557) | 44.4% [38.8, 50.2] (n = 626) | 74.3% [68.2, 79.6] (n = 557) | 8.4% [5.7, 12.2] (n = 557) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1886 | 1703 | 33.9% [30.8, 37.1] (n = 1703) | 48.5% [45.4, 51.6] (n = 1886) | 43.3% [40.2, 46.5] (n = 1703) | 5.5% [4.2, 7.2] (n = 1703) | low |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1900 | 1658 | 33.7% [30.6, 37.0] (n = 1658) | 51.0% [47.9, 54.1] (n = 1900) | 13.2% [10.9, 16.0] (n = 1658) | 3.7% [2.6, 5.3] (n = 1658) | low |
| mage_ley_walker | Mage | WEAK | 21 | 664 | 606 | 33.7% [28.5, 39.3] (n = 606) | 44.9% [40.0, 49.9] (n = 664) | 7.3% [4.5, 11.4] (n = 606) | 1.2% [0.4, 3.0] (n = 606) | low |
| mage_battle_mage | Mage | WEAK | 21 | 610 | 534 | 33.5% [28.0, 39.5] (n = 534) | 41.0% [35.9, 46.3] (n = 610) | 16.1% [11.5, 22.1] (n = 534) | 3.2% [1.7, 5.9] (n = 534) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 702 | 630 | 31.0% [25.9, 36.5] (n = 630) | 40.5% [35.3, 45.9] (n = 702) | 9.7% [6.7, 13.7] (n = 630) | 2.7% [1.4, 5.1] (n = 630) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 248 | 148 | 28.4% [19.7, 39.0] (n = 148) | 37.9% [30.0, 46.5] (n = 248) | 100.0% [97.5, 100.0] (n = 148) | 4.8% [2.0, 11.1] (n = 146) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 286 | 174 | 28.2% [20.1, 37.9] (n = 174) | 38.1% [30.6, 46.2] (n = 286) | 35.1% [27.5, 43.4] (n = 174) | 2.3% [0.6, 8.0] (n = 172) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 850 | 64.8% [60.3, 69.1] (n = 850) | 24.2% [20.3, 28.7] (n = 850) |
| awakening | universal | 861 | 53.0% [48.3, 57.6] (n = 861) | 6.7% [4.8, 9.3] (n = 861) |
| battle-hymn | universal | 819 | 55.9% [51.3, 60.4] (n = 819) | 14.9% [11.9, 18.5] (n = 819) |
| beast-feral-rage | Beast | 83 | 95.2% [84.0, 98.7] (n = 83) | 19.3% [10.3, 33.2] (n = 83) |
| beast-pack-call | Beast | 74 | 100.0% [95.1, 100.0] (n = 74) | 18.9% [9.5, 34.2] (n = 74) |
| beast-savage-bite | Beast | 65 | 100.0% [94.4, 100.0] (n = 65) | 12.3% [4.9, 27.7] (n = 65) |
| berserker-draught | universal | 761 | 61.6% [57.0, 66.1] (n = 761) | 20.6% [16.9, 24.9] (n = 761) |
| celestial-divine-blessing | Celestial | 70 | 98.6% [92.3, 99.8] (n = 70) | 14.3% [6.2, 29.5] (n = 70) |
| celestial-last-light | Celestial | 53 | 96.2% [81.4, 99.3] (n = 53) | 11.3% [4.3, 26.4] (n = 53) |
| celestial-purify | Celestial | 56 | 83.9% [67.1, 93.0] (n = 56) | 5.4% [1.4, 18.4] (n = 56) |
| demon-blood-pact | Demon | 72 | 91.7% [78.2, 97.1] (n = 72) | 8.3% [3.2, 20.2] (n = 72) |
| demon-damnation | Demon | 46 | 89.1% [71.8, 96.4] (n = 46) | 13.0% [4.5, 32.1] (n = 46) |
| demon-hex-of-ruin | Demon | 72 | 90.3% [77.6, 96.1] (n = 72) | 16.7% [7.8, 32.0] (n = 72) |
| dragon-dragonfire | Dragon | 94 | 94.7% [85.0, 98.2] (n = 94) | 9.6% [4.1, 20.9] (n = 94) |
| dragon-dragonscale | Dragon | 101 | 89.1% [79.3, 94.6] (n = 101) | 10.9% [5.0, 22.1] (n = 101) |
| dragon-tyrants-roar | Dragon | 96 | 82.3% [70.2, 90.2] (n = 96) | 8.3% [3.6, 18.3] (n = 96) |
| dual-momentum | universal | 3912 | 77.6% [75.7, 79.4] (n = 3912) | 23.5% [21.7, 25.3] (n = 3912) |
| equal-footing | universal | 839 | 51.5% [46.6, 56.3] (n = 839) | 20.1% [16.7, 24.1] (n = 839) |
| eye-of-calm | universal | 800 | 52.9% [48.0, 57.7] (n = 800) | 13.8% [10.7, 17.6] (n = 732) |
| flame-blade | universal | 807 | 70.9% [66.6, 74.9] (n = 807) | 28.9% [25.0, 33.1] (n = 807) |
| focus | universal | 868 | 63.6% [59.2, 67.7] (n = 868) | 21.8% [18.4, 25.6] (n = 868) |
| hex-of-weakness | universal | 785 | 66.4% [61.6, 70.8] (n = 785) | 19.9% [16.4, 23.9] (n = 785) |
| iron-fortress | universal | 854 | 69.0% [64.3, 73.3] (n = 854) | 25.4% [21.4, 29.9] (n = 854) |
| knight-aegis | Knight | 61 | 86.9% [71.3, 94.6] (n = 61) | 3.3% [0.6, 16.5] (n = 61) |
| knight-hold-the-line | Knight | 38 | 84.2% [62.5, 94.5] (n = 38) | 0.0% [0.0, 9.2] (n = 38) |
| knight-rally-banner | Knight | 88 | 100.0% [95.8, 100.0] (n = 88) | 23.9% [14.2, 37.3] (n = 88) |
| lightning-dash | universal | 865 | 67.9% [63.5, 72.0] (n = 865) | 24.5% [21.1, 28.3] (n = 865) |
| mage-arcane-surge | Mage | 77 | 97.4% [91.1, 99.3] (n = 77) | 32.5% [20.9, 46.7] (n = 77) |
| mage-counterspell | Mage | 76 | 82.9% [69.0, 91.4] (n = 76) | 18.4% [8.7, 34.8] (n = 76) |
| mage-transmutation | Mage | 66 | 84.8% [70.2, 93.0] (n = 66) | 16.7% [8.1, 31.1] (n = 66) |
| mech-adaptive-shift | Mech | 88 | 56.8% [43.6, 69.1] (n = 88) | 13.6% [6.7, 25.6] (n = 88) |
| mech-countermeasure | Mech | 90 | 70.0% [55.8, 81.2] (n = 90) | 5.6% [2.1, 14.0] (n = 90) |
| mech-overclock | Mech | 82 | 90.2% [79.5, 95.7] (n = 82) | 9.8% [4.1, 21.4] (n = 82) |
| mirror-curse | universal | 762 | 56.6% [51.7, 61.3] (n = 762) | 18.0% [14.8, 21.8] (n = 760) |
| ninja-assassins-mark | Ninja | 71 | 85.9% [71.4, 93.7] (n = 71) | 18.3% [8.9, 33.8] (n = 71) |
| ninja-shadow-feint | Ninja | 77 | 90.9% [79.7, 96.2] (n = 77) | 27.3% [15.8, 42.8] (n = 77) |
| ninja-smoke-screen | Ninja | 66 | 87.9% [72.7, 95.2] (n = 66) | 15.2% [6.7, 30.9] (n = 66) |
| pirate-broadside | Pirate | 67 | 86.6% [72.4, 94.1] (n = 67) | 10.4% [4.0, 24.4] (n = 67) |
| pirate-plunder | Pirate | 53 | 88.7% [74.4, 95.5] (n = 53) | 24.5% [12.7, 42.0] (n = 53) |
| pirate-victory-rum | Pirate | 49 | 91.8% [75.5, 97.6] (n = 49) | 6.1% [1.6, 20.7] (n = 49) |
| provoke | universal | 804 | 49.3% [44.3, 54.2] (n = 804) | 22.9% [18.9, 27.4] (n = 804) |
| rebound | universal | 794 | 42.9% [38.3, 47.7] (n = 794) | 3.7% [2.3, 5.8] (n = 794) |
| reckless-charge | universal | 835 | 45.6% [41.0, 50.3] (n = 835) | 29.5% [25.5, 33.8] (n = 835) |
| samurai-focused-strike | Samurai | 68 | 97.1% [85.1, 99.5] (n = 68) | 7.4% [2.4, 20.3] (n = 68) |
| samurai-perfect-parry | Samurai | 89 | 95.5% [85.0, 98.8] (n = 89) | 16.9% [9.2, 28.9] (n = 89) |
| samurai-unwavering-blade | Samurai | 56 | 91.1% [76.2, 97.0] (n = 56) | 14.3% [5.7, 31.4] (n = 56) |
| second-wind | universal | 902 | 66.7% [62.3, 70.9] (n = 902) | 20.4% [17.2, 24.0] (n = 902) |
| silencing-seal | universal | 885 | 52.3% [47.6, 57.0] (n = 885) | 7.8% [5.7, 10.7] (n = 854) |
| siphon | universal | 736 | 76.0% [71.5, 79.9] (n = 736) | 32.1% [27.6, 36.9] (n = 736) |
| spell-shield | universal | 844 | 47.4% [42.9, 51.9] (n = 844) | 3.5% [2.1, 5.6] (n = 834) |
| spirit-mind-fog | Spirit | 74 | 97.3% [86.6, 99.5] (n = 74) | 18.9% [9.6, 33.9] (n = 74) |
| spirit-phantom-ward | Spirit | 57 | 93.0% [80.4, 97.7] (n = 57) | 22.8% [11.3, 40.8] (n = 57) |
| spirit-spirit-silence | Spirit | 71 | 78.9% [63.9, 88.7] (n = 71) | 11.3% [4.5, 25.7] (n = 71) |
| time-snare | universal | 717 | 65.8% [60.6, 70.7] (n = 717) | 24.5% [20.3, 29.2] (n = 715) |
| undead-deathless | Undead | 76 | 82.9% [68.9, 91.4] (n = 76) | 13.2% [5.7, 27.4] (n = 76) |
| undead-grave-chill | Undead | 84 | 91.7% [80.0, 96.8] (n = 84) | 19.0% [10.3, 32.5] (n = 84) |
| undead-raise-the-fallen | Undead | 66 | 92.4% [79.3, 97.5] (n = 66) | 10.6% [4.3, 23.9] (n = 66) |
| war-horn | universal | 816 | 54.9% [50.2, 59.5] (n = 816) | 14.3% [11.4, 17.8] (n = 816) |
| weakening-curse | universal | 690 | 66.4% [61.4, 71.1] (n = 690) | 24.9% [20.9, 29.4] (n = 690) |
| winters-grasp | universal | 3028 | 65.3% [62.9, 67.6] (n = 3028) | 21.7% [19.8, 23.8] (n = 3026) |

