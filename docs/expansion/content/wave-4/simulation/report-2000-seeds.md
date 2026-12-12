# Contract-v3 simulation report: E5 Wave 4 (dev-e5-wave4, fd2e747e0752)

> **Provisional Wave 4 proposal (universal magic, events, the last two chains) on the approved Wave 1 to 3 development content, all subject to comprehensive balancing. Bot strategies play complete Quick Duels with a limited CPU; the numbers point at candidates for human playtesting and are not balance decisions.**

| Setting | Value |
|---|---|
| Ruleset | `dev-e5-wave4` (content hash `fd2e747e0752…`) |
| Master seed | 20261211 |
| Seeds per pairing | 2000 |
| Decks | wave 4 archetypes (ready, duo, pair-duo, quad, random; 24 universal cards) |
| Rotation | self-play 2 games per seed (worlds swapped), cross-play 4 (each strategy in each seat with each world); a seed is one cluster of the 95% intervals |

**Reading the numbers.** A set is one Quick Duel. Synergy measures count side-duels (one side's fighter in one duel). *Decisive* means the winner changes when that side's own synergies (all of them together) or its committed magic are removed, everything else equal: the same commitments (nobody re-decides) and the duel's own random outcomes. A counterfactual that would need a random outcome the duel never drew is not replayable; it is counted separately and left out of the decisive rate, which therefore describes the replayable duels only. Win rates *when committed* or *with a synergy* are associations shaped by when the strategies choose to play them, not causal effects.

## Strategy head-to-head

| Pairing | Games | First strategy wins the set |
|---|---|---|
| v3-random vs v3-greedy | 8000 | 25.6% [24.4, 26.8] (n = 8000) |
| v3-random vs v3-synergy | 8000 | 14.1% [13.2, 15.1] (n = 8000) |
| v3-greedy vs v3-synergy | 8000 | 34.4% [33.2, 35.6] (n = 8000) |

## Self-play: v3-random

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16408 |
| Duels per set | 3: 1085 (27.1%); 4: 1422 (35.6%); 5: 1493 (37.3%) |
| Seat 1 wins the set | 50.1% [49.6, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.2] (n = 16408) |
| Initial marker holder wins the set | 49.9% [49.4, 50.3] (n = 4000) |
| Marker holder wins a duel | 50.6% [50.4, 50.8] (n = 16408) |
| Tie-breaks | FINAL_SPEED: 809 (4.9%); NONE: 15442 (94.1%); PRIORITY_MARKER: 157 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 2796 | 2308 | 51.0% [48.3, 53.7] (n = 2308) |
| Celestial | 15756 | 5276 | 4355 | 49.2% [47.3, 51.1] (n = 4355) |
| Demon | 8428 | 2822 | 2295 | 51.3% [48.6, 54.0] (n = 2295) |
| Dragon | 16482 | 5518 | 4565 | 52.7% [50.8, 54.6] (n = 4565) |
| Knight | 15800 | 5176 | 4248 | 51.6% [49.6, 53.6] (n = 4248) |
| Mage | 7682 | 2560 | 2102 | 44.9% [42.1, 47.7] (n = 2102) |
| Mech | 7944 | 2682 | 2143 | 52.4% [49.5, 55.2] (n = 2143) |
| Ninja | 8206 | 2646 | 2176 | 47.6% [44.7, 50.4] (n = 2176) |
| Pirate | 7680 | 2566 | 2131 | 48.2% [45.3, 51.1] (n = 2131) |
| Samurai | 8100 | 2752 | 2241 | 50.2% [47.3, 53.1] (n = 2241) |
| Spirit | 7998 | 2654 | 2171 | 48.7% [45.9, 51.5] (n = 2171) |
| Undead | 7694 | 2552 | 2081 | 48.1% [45.2, 51.1] (n = 2081) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 650 | 22.0% [18.1, 26.5] (n = 650) |
| 2+1+1+1 | 1240 | 27.3% [24.2, 30.5] (n = 1240) |
| 2+2+1 | 1378 | 50.5% [47.2, 53.8] (n = 1378) |
| 3+1+1 | 878 | 50.8% [46.4, 55.1] (n = 878) |
| 3+2 | 2718 | 61.4% [59.3, 63.5] (n = 2718) |
| 4+1 | 1036 | 59.6% [55.6, 63.3] (n = 1036) |
| 5 | 100 | 90.0% [78.6, 95.7] (n = 100) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3904 |
| partnership qualifies | 2104 |
| two factions with two fighters, not partners | 1992 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.0% [68.2, 73.7] (n = 1604) |
| pair-duo | 53.2% [50.3, 56.2] (n = 1638) |
| quad | 40.0% [37.0, 43.0] (n = 1610) |
| random | 27.0% [24.4, 29.8] (n = 1594) |
| ready | 58.8% [55.8, 61.8] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32816 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 10967 | 33.4% | 10578 | 337 | 52 | 50.2% [49.1, 51.3] (n = 10967) |
| tier II | 12443 | 37.9% | 12088 | 355 | 0 | 59.4% [58.4, 60.3] (n = 12443) |
| tier III | 393 | 1.2% | 379 | 14 | 0 | 72.8% [66.7, 78.1] (n = 393) |
| partnership | 8038 | 24.5% | 7771 | 255 | 12 | 62.0% [60.7, 63.3] (n = 8038) |
| pair same-faction | 5957 | 18.2% | 5754 | 194 | 9 | 60.4% [58.9, 61.9] (n = 5957) |
| pair cross-faction | 7688 | 23.4% | 7358 | 305 | 25 | 54.0% [52.7, 55.3] (n = 7688) |
| chain 1-faction | 1848 | 5.6% | 1790 | 58 | 0 | 69.5% [66.7, 72.1] (n = 1848) |
| chain 2-faction | 144 | 0.4% | 140 | 4 | 0 | 68.8% [58.5, 77.5] (n = 144) |
| chain 3-faction | 179 | 0.5% | 173 | 6 | 0 | 53.6% [43.4, 63.6] (n = 179) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 13645 / 2171 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 311 (14.3%); pair same-faction: 1848 (85.1%) |
| Most selected synergies | dragon-roost-ii (1725), dragon-roost-i (1709), celestial-host-ii (1649), celestial-host-i (1609), knight-guard-i (1562), knight-guard-ii (1540), beast-wild-pack-ii (911), samurai-dojo-ii (892) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6079 (18.5%); 1: 11595 (35.3%); 2: 9364 (28.5%); 3: 5778 (17.6%) |
| Duel win rate with 0 synergies | 32.0% [30.6, 33.4] (n = 6079) |
| Duel win rate with 1 synergies | 44.8% [43.8, 45.8] (n = 11595) |
| Duel win rate with 2 synergies | 60.0% [58.8, 61.1] (n = 9364) |
| Duel win rate with 3 synergies | 63.3% [61.7, 64.8] (n = 5778) |
| Applied effects on a fighter | mean 2.98, sd 1.57 |
| Own sources with an applied effect | mean 2.18, sd 1.21 |
| Own synergies decided the duel (winner flips without them) | 21.9% [21.3, 22.5] (n = 26737) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 167; magic card: 87; own ability: 167; own magic: 87 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 609 (3.7%); no counter: 5461 (33.3%); one side's counter bonus applied: 10338 (63.0%) |
| The sole counter bonus wins the duel | 72.7% [71.5, 73.9] (n = 10338) |
| Counter cycle | normal: 15965 (97.3%); reversed: 443 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 32.6% [32.1, 33.1] (n = 32816) |
| Side with magic wins | 59.1% [58.1, 60.2] (n = 10700) |
| Own magic decided the duel | 17.0% [16.1, 18.0] (n = 10613) |
| Suppressed committed magic | armor-shatter: 4; awakening: 10; battle-hymn: 20; beast-feral-rage: 2; beast-pack-call: 8; beast-savage-bite: 2; berserker-draught: 18; celestial-divine-blessing: 6; celestial-last-light: 2; celestial-purify: 6; dragon-dragonfire: 2; dragon-dragonscale: 4; dragon-tyrants-roar: 2; dual-momentum: 18; eye-of-calm: 16; flame-blade: 8; focus: 2; hex-of-weakness: 5; iron-fortress: 12; knight-hold-the-line: 4; knight-rally-banner: 4; lightning-dash: 10; mage-arcane-surge: 2; mage-counterspell: 2; mech-countermeasure: 4; mech-overclock: 4; mirror-curse: 10; ninja-assassins-mark: 4; ninja-shadow-feint: 2; ninja-smoke-screen: 4; pirate-broadside: 4; pirate-plunder: 4; pirate-victory-rum: 2; provoke: 26; rebound: 12; reckless-charge: 8; samurai-unwavering-blade: 2; second-wind: 11; silencing-seal: 10; siphon: 18; spell-shield: 4; spirit-mind-fog: 4; spirit-spirit-silence: 2; time-snare: 2; undead-grave-chill: 4; undead-raise-the-fallen: 4; war-horn: 8; weakening-curse: 14; winters-grasp: 20 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 207 | 66.2% [56.8, 74.5] (n = 207) |
| awakening | 273 | 63.4% [55.4, 70.7] (n = 273) |
| battle-hymn | 553 | 57.9% [52.2, 63.3] (n = 553) |
| beast-feral-rage | 75 | 69.3% [53.6, 81.5] (n = 75) |
| beast-pack-call | 97 | 71.1% [57.7, 81.6] (n = 97) |
| beast-savage-bite | 74 | 64.9% [49.2, 77.8] (n = 74) |
| berserker-draught | 210 | 55.7% [46.3, 64.7] (n = 210) |
| celestial-divine-blessing | 79 | 59.5% [44.0, 73.3] (n = 79) |
| celestial-last-light | 65 | 61.5% [45.0, 75.8] (n = 65) |
| celestial-purify | 90 | 54.4% [40.4, 67.8] (n = 90) |
| demon-blood-pact | 90 | 74.4% [60.3, 84.8] (n = 90) |
| demon-damnation | 81 | 54.3% [39.4, 68.5] (n = 81) |
| demon-hex-of-ruin | 86 | 83.7% [70.0, 91.9] (n = 86) |
| dragon-dragonfire | 71 | 66.2% [50.3, 79.1] (n = 71) |
| dragon-dragonscale | 70 | 61.4% [45.7, 75.1] (n = 70) |
| dragon-tyrants-roar | 100 | 63.0% [49.9, 74.4] (n = 100) |
| dual-momentum | 571 | 70.1% [64.7, 74.9] (n = 571) |
| equal-footing | 257 | 37.4% [30.0, 45.4] (n = 257) |
| eye-of-calm | 515 | 49.9% [44.0, 55.8] (n = 515) |
| flame-blade | 222 | 68.0% [59.2, 75.7] (n = 222) |
| focus | 209 | 62.2% [52.9, 70.7] (n = 209) |
| hex-of-weakness | 214 | 62.1% [53.3, 70.3] (n = 214) |
| iron-fortress | 211 | 62.1% [52.6, 70.8] (n = 211) |
| knight-aegis | 73 | 56.2% [41.2, 70.1] (n = 73) |
| knight-hold-the-line | 89 | 71.9% [58.0, 82.6] (n = 89) |
| knight-rally-banner | 78 | 70.5% [55.2, 82.3] (n = 78) |
| lightning-dash | 269 | 63.6% [55.4, 71.0] (n = 269) |
| mage-arcane-surge | 106 | 75.5% [63.2, 84.7] (n = 106) |
| mage-counterspell | 62 | 56.5% [39.5, 72.0] (n = 62) |
| mage-transmutation | 71 | 42.3% [27.6, 58.4] (n = 71) |
| mech-adaptive-shift | 79 | 45.6% [30.8, 61.2] (n = 79) |
| mech-countermeasure | 100 | 47.0% [34.1, 60.4] (n = 100) |
| mech-overclock | 84 | 63.1% [48.2, 75.9] (n = 84) |
| mirror-curse | 190 | 45.3% [35.8, 55.1] (n = 190) |
| ninja-assassins-mark | 74 | 52.7% [37.7, 67.2] (n = 74) |
| ninja-shadow-feint | 75 | 45.3% [30.6, 60.9] (n = 75) |
| ninja-smoke-screen | 72 | 77.8% [61.9, 88.3] (n = 72) |
| pirate-broadside | 79 | 74.7% [59.9, 85.3] (n = 79) |
| pirate-plunder | 67 | 56.7% [40.4, 71.7] (n = 67) |
| pirate-victory-rum | 55 | 67.3% [48.6, 81.7] (n = 55) |
| provoke | 554 | 43.5% [38.0, 49.2] (n = 554) |
| rebound | 541 | 57.7% [52.0, 63.2] (n = 541) |
| reckless-charge | 238 | 44.5% [36.0, 53.4] (n = 238) |
| samurai-focused-strike | 67 | 68.7% [52.5, 81.3] (n = 67) |
| samurai-perfect-parry | 72 | 66.7% [50.9, 79.4] (n = 72) |
| samurai-unwavering-blade | 75 | 57.3% [41.6, 71.7] (n = 75) |
| second-wind | 541 | 64.0% [58.3, 69.2] (n = 541) |
| silencing-seal | 262 | 51.9% [43.7, 60.0] (n = 262) |
| siphon | 535 | 62.4% [56.7, 67.9] (n = 535) |
| spell-shield | 214 | 38.3% [29.7, 47.7] (n = 214) |
| spirit-mind-fog | 62 | 53.2% [36.7, 69.1] (n = 62) |
| spirit-phantom-ward | 47 | 70.2% [50.9, 84.3] (n = 47) |
| spirit-spirit-silence | 76 | 52.6% [37.6, 67.2] (n = 76) |
| time-snare | 185 | 62.7% [52.9, 71.6] (n = 185) |
| undead-deathless | 74 | 64.9% [48.8, 78.2] (n = 74) |
| undead-grave-chill | 82 | 63.4% [48.2, 76.4] (n = 82) |
| undead-raise-the-fallen | 79 | 69.6% [54.6, 81.3] (n = 79) |
| war-horn | 222 | 58.1% [49.1, 66.6] (n = 222) |
| weakening-curse | 186 | 62.9% [52.9, 71.9] (n = 186) |
| winters-grasp | 545 | 67.0% [61.4, 72.1] (n = 545) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 449 (2.7%); chaotic-battlefield: 487 (3.0%); cherry-blossom-court: 479 (2.9%); dimensional-rift: 426 (2.6%); dragons-peak: 463 (2.8%); even-ground: 433 (2.6%); fateful-clash: 484 (2.9%); fortress-ruins: 507 (3.1%); gamblers-moon: 480 (2.9%); hailstorm: 455 (2.8%); heavens-gate: 470 (2.9%); heavy-fog: 422 (2.6%); infernal-eclipse: 473 (2.9%); inverted-realm: 462 (2.8%); knights-kingdom: 476 (2.9%); lantern-festival: 488 (3.0%); ley-line-convergence: 433 (2.6%); meteor-shower: 424 (2.6%); mountain-pass: 433 (2.6%); null-field: 470 (2.9%); quicksand: 498 (3.0%); restless-graveyard: 454 (2.8%); sacred-ground: 431 (2.6%); scorching-sun: 420 (2.6%); scrap-foundry: 479 (2.9%); severed-bonds: 420 (2.6%); silent-sanctum: 373 (2.3%); smugglers-cove: 449 (2.7%); starlit-night: 438 (2.7%); tailwind: 495 (3.0%); titans-forge: 458 (2.8%); underdogs-arena: 423 (2.6%); untamed-wilds: 419 (2.6%); war-drums: 422 (2.6%); wild-surge: 513 (3.1%); wind-festival: 502 (3.1%) |
| Chosen by the previous loser | blood-moon: 345; chaotic-battlefield: 353; cherry-blossom-court: 359; dimensional-rift: 330; dragons-peak: 329; even-ground: 327; fateful-clash: 366; fortress-ruins: 389; gamblers-moon: 348; hailstorm: 333; heavens-gate: 342; heavy-fog: 316; infernal-eclipse: 367; inverted-realm: 374; knights-kingdom: 368; lantern-festival: 368; ley-line-convergence: 339; meteor-shower: 306; mountain-pass: 315; null-field: 356; quicksand: 392; restless-graveyard: 344; sacred-ground: 323; scorching-sun: 326; scrap-foundry: 365; severed-bonds: 310; silent-sanctum: 281; smugglers-cove: 321; starlit-night: 338; tailwind: 373; titans-forge: 366; underdogs-arena: 331; untamed-wilds: 293; war-drums: 332; wild-surge: 411; wind-festival: 372 |
| The chooser wins the duel | 49.4% [48.1, 50.6] (n = 12408) |
| The winner of duel 1 wins the set | 68.8% [66.8, 70.8] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.18, sd 0.82; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 48.2% [46.1, 50.3] (n = 4167) | 60.7% [58.8, 62.7] (n = 4471) | mean 5.65, sd 4.46 | 23.8% [20.5, 27.6] (n = 1070) |
| high-risk | 48.3% [45.5, 51.2] (n = 2127) | 58.1% [55.3, 60.7] (n = 2229) | mean 6.78, sd 5.38 | 20.2% [16.0, 25.1] (n = 605) |
| special-mechanic | 50.7% [48.3, 53.1] (n = 3362) | 63.8% [61.5, 66.0] (n = 3432) | mean 5.44, sd 4.30 | 23.6% [20.0, 27.6] (n = 903) |
| universal-stat | 50.3% [47.6, 53.0] (n = 2752) | 60.4% [57.8, 62.9] (n = 2875) | mean 5.63, sd 4.37 | 42.2% [37.4, 47.3] (n = 715) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 449 | 345 | 50.1% [42.8, 57.4] (n = 345) | 58.0% [50.5, 65.0] (n = 352) | – | 59 |
| heavy-fog | universal-stat | 422 | 316 | 46.8% [39.3, 54.5] (n = 316) | 61.3% [54.1, 68.0] (n = 346) | – | 45 |
| knights-kingdom | faction | 476 | 368 | 51.4% [44.3, 58.4] (n = 368) | 59.7% [52.7, 66.3] (n = 392) | 70.6% [55.8, 82.0] (n = 85) | 53 |
| wind-festival | faction | 502 | 372 | 55.4% [48.3, 62.2] (n = 372) | 59.1% [52.3, 65.5] (n = 401) | 69.4% [53.6, 81.7] (n = 72) | 51 |
| chaotic-battlefield | special-mechanic | 487 | 353 | 43.9% [36.9, 51.1] (n = 353) | 59.7% [52.6, 66.4] (n = 367) | – | 49 |
| hailstorm | universal-stat | 455 | 333 | 51.1% [43.7, 58.4] (n = 333) | 59.4% [52.3, 66.1] (n = 367) | – | 54 |
| tailwind | universal-stat | 495 | 373 | 53.9% [46.8, 60.8] (n = 373) | 64.9% [58.1, 71.1] (n = 393) | – | 54 |
| fortress-ruins | universal-stat | 507 | 389 | 46.0% [39.3, 52.9] (n = 389) | 62.4% [55.6, 68.7] (n = 388) | – | 50 |
| scorching-sun | universal-stat | 420 | 326 | 54.9% [47.5, 62.1] (n = 326) | 58.1% [50.8, 65.1] (n = 351) | – | 51 |
| starlit-night | universal-stat | 438 | 338 | 45.6% [38.2, 53.1] (n = 338) | 57.3% [49.9, 64.3] (n = 344) | – | 51 |
| war-drums | universal-stat | 422 | 332 | 54.2% [46.6, 61.6] (n = 332) | 61.1% [53.5, 68.1] (n = 334) | – | 60 |
| smugglers-cove | faction | 449 | 321 | 46.4% [38.9, 54.1] (n = 321) | 66.3% [59.1, 72.8] (n = 350) | 71.7% [54.0, 84.5] (n = 60) | 55 |
| ley-line-convergence | faction | 433 | 339 | 47.5% [40.1, 55.0] (n = 339) | 66.4% [59.2, 72.9] (n = 354) | 50.0% [32.6, 67.4] (n = 56) | 50 |
| cherry-blossom-court | faction | 479 | 359 | 46.8% [39.7, 54.0] (n = 359) | 57.7% [50.7, 64.3] (n = 385) | 71.9% [54.8, 84.4] (n = 64) | 54 |
| infernal-eclipse | faction | 473 | 367 | 45.0% [38.1, 52.0] (n = 367) | 56.0% [48.9, 62.9] (n = 368) | 85.0% [68.8, 93.6] (n = 60) | 54 |
| restless-graveyard | faction | 454 | 344 | 49.1% [41.9, 56.4] (n = 344) | 59.9% [53.0, 66.5] (n = 372) | 77.0% [60.2, 88.2] (n = 61) | 51 |
| untamed-wilds | faction | 419 | 293 | 51.2% [43.4, 58.9] (n = 293) | 61.3% [53.9, 68.3] (n = 331) | 66.2% [50.7, 78.9] (n = 74) | 54 |
| heavens-gate | faction | 470 | 342 | 47.1% [39.8, 54.5] (n = 342) | 59.7% [52.7, 66.4] (n = 375) | 68.9% [55.6, 79.7] (n = 103) | 49 |
| scrap-foundry | faction | 479 | 365 | 48.2% [41.2, 55.3] (n = 365) | 65.0% [57.9, 71.4] (n = 374) | 63.1% [45.7, 77.6] (n = 65) | 47 |
| dragons-peak | faction | 463 | 329 | 38.9% [32.0, 46.3] (n = 329) | 60.4% [53.4, 67.1] (n = 374) | 65.0% [52.7, 75.6] (n = 120) | 52 |
| lantern-festival | faction | 488 | 368 | 50.8% [43.6, 58.0] (n = 368) | 58.5% [51.5, 65.1] (n = 395) | 74.3% [58.6, 85.5] (n = 74) | 54 |
| inverted-realm | special-mechanic | 462 | 374 | 52.1% [45.0, 59.2] (n = 374) | 64.4% [57.4, 70.9] (n = 374) | – | 46 |
| silent-sanctum | special-mechanic | 373 | 281 | 45.6% [37.8, 53.5] (n = 281) | 63.9% [55.9, 71.2] (n = 288) | – | 47 |
| null-field | special-mechanic | 470 | 356 | 48.6% [41.5, 55.7] (n = 356) | 74.3% [67.6, 80.0] (n = 362) | – | 44 |
| severed-bonds | special-mechanic | 420 | 310 | 59.4% [51.6, 66.7] (n = 310) | 61.7% [54.1, 68.7] (n = 326) | – | 46 |
| even-ground | special-mechanic | 433 | 327 | 52.0% [44.5, 59.4] (n = 327) | 63.0% [55.8, 69.7] (n = 349) | – | 57 |
| quicksand | special-mechanic | 498 | 392 | 45.7% [38.9, 52.6] (n = 392) | 59.9% [53.0, 66.5] (n = 367) | – | 48 |
| sacred-ground | special-mechanic | 431 | 323 | 53.9% [46.3, 61.3] (n = 323) | 60.9% [53.5, 67.8] (n = 345) | – | 48 |
| underdogs-arena | special-mechanic | 423 | 331 | 59.5% [51.9, 66.7] (n = 331) | 61.6% [54.0, 68.7] (n = 310) | – | 49 |
| mountain-pass | special-mechanic | 433 | 315 | 47.3% [39.8, 54.9] (n = 315) | 68.3% [61.2, 74.6] (n = 344) | – | 52 |
| wild-surge | high-risk | 513 | 411 | 48.7% [42.3, 55.0] (n = 411) | 54.6% [48.2, 60.8] (n = 414) | – | 56 |
| titans-forge | high-risk | 458 | 366 | 48.1% [41.0, 55.2] (n = 366) | 58.0% [50.8, 64.8] (n = 371) | – | 82 |
| fateful-clash | high-risk | 484 | 366 | 49.2% [42.1, 56.3] (n = 366) | 56.4% [49.3, 63.2] (n = 374) | – | 49 |
| dimensional-rift | high-risk | 426 | 330 | 46.1% [39.0, 53.3] (n = 330) | 63.9% [57.0, 70.3] (n = 346) | – | 48 |
| meteor-shower | high-risk | 424 | 306 | 54.2% [47.1, 61.2] (n = 306) | 62.6% [55.7, 69.1] (n = 337) | – | 49 |
| gamblers-moon | high-risk | 480 | 348 | 44.3% [38.1, 50.6] (n = 348) | 54.3% [48.3, 60.1] (n = 387) | – | 50 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 34.59, sd 5.51; max 82 |
| Loser's power | mean 28.81, sd 4.66 |
| Margin | mean 5.78, sd 4.59; max 40 |
| Final power quantiles (10/25/50/75/90%) | 25 / 28 / 31 / 35 / 39 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 59.5% [58.4, 60.5] (n = 11249) |
| strength MODERATE | 48.3% [47.4, 49.3] (n = 12353) |
| strength STRONG | 42.1% [40.5, 43.7] (n = 5673) |
| strength EXCEPTIONAL | 38.5% [36.5, 40.6] (n = 3541) |
| stat total 15 | 36.4% [33.2, 39.7] (n = 1566) |
| stat total 16 | 40.2% [37.4, 43.1] (n = 1975) |
| stat total 17 | 44.0% [40.2, 47.8] (n = 1169) |
| stat total 18 | 41.6% [39.8, 43.4] (n = 4504) |
| stat total 19 | 45.2% [43.9, 46.5] (n = 8213) |
| stat total 20 | 54.5% [52.5, 56.4] (n = 4140) |
| stat total 21 | 59.0% [57.9, 60.1] (n = 10402) |
| stat total 22 | 64.9% [60.4, 69.2] (n = 847) |
| submitted stance ATTACK | 55.9% [54.8, 56.9] (n = 10930) |
| submitted stance DEFENSE | 49.3% [48.2, 50.3] (n = 11143) |
| submitted stance SPEED | 44.8% [43.7, 45.9] (n = 10743) |
| Own ability decisive (all fighters) | 10.7% [10.2, 11.1] (n = 32649) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| spirit_fox_spirit | Spirit | WEAK | 21 | 198 | 165 | 73.9% [63.8, 82.0] (n = 165) | 48.0% [38.8, 57.3] (n = 198) | 96.4% [89.8, 98.8] (n = 165) | 13.9% [8.4, 22.4] (n = 165) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 172 | 142 | 72.5% [61.7, 81.2] (n = 142) | 61.6% [51.2, 71.1] (n = 172) | 80.3% [69.6, 87.9] (n = 142) | 15.5% [9.0, 25.3] (n = 142) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 162 | 129 | 71.3% [59.6, 80.7] (n = 129) | 56.8% [46.1, 66.9] (n = 162) | 20.2% [12.2, 31.5] (n = 129) | 3.9% [1.3, 11.1] (n = 129) | high |
| beast_wild_boar | Beast | WEAK | 21 | 192 | 162 | 71.0% [60.5, 79.6] (n = 162) | 51.0% [41.5, 60.5] (n = 192) | 13.6% [7.8, 22.7] (n = 162) | 6.2% [2.7, 13.6] (n = 162) | high |
| undead_bone_archer | Undead | WEAK | 21 | 146 | 108 | 70.4% [57.5, 80.7] (n = 108) | 47.9% [37.2, 58.9] (n = 146) | 48.1% [35.6, 61.0] (n = 108) | 6.5% [2.5, 15.9] (n = 108) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 198 | 167 | 70.1% [60.1, 78.4] (n = 167) | 57.1% [47.8, 65.9] (n = 198) | 29.3% [20.8, 39.6] (n = 167) | 2.4% [0.7, 8.3] (n = 167) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 512 | 428 | 68.2% [61.9, 74.0] (n = 428) | 60.4% [54.6, 65.8] (n = 512) | 22.2% [17.2, 28.1] (n = 428) | 7.9% [5.1, 12.2] (n = 428) | high |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 536 | 440 | 67.5% [61.2, 73.2] (n = 440) | 60.6% [55.0, 66.0] (n = 536) | 62.3% [55.8, 68.3] (n = 440) | 10.5% [7.3, 14.8] (n = 440) | high |
| mech_steam_golem | Mech | WEAK | 21 | 176 | 125 | 66.4% [54.0, 76.9] (n = 125) | 53.4% [43.2, 63.4] (n = 176) | 17.6% [10.2, 28.6] (n = 125) | 1.6% [0.3, 8.5] (n = 125) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 160 | 127 | 66.1% [54.0, 76.5] (n = 127) | 61.3% [50.6, 70.9] (n = 160) | 27.6% [18.2, 39.5] (n = 127) | 3.9% [1.3, 11.3] (n = 127) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 166 | 134 | 65.7% [54.0, 75.7] (n = 134) | 47.0% [36.9, 57.4] (n = 166) | 29.1% [19.6, 40.8] (n = 134) | 6.0% [2.3, 14.4] (n = 134) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 192 | 156 | 65.4% [54.6, 74.8] (n = 156) | 54.2% [44.5, 63.5] (n = 192) | 21.2% [13.7, 31.2] (n = 156) | 4.5% [1.7, 11.3] (n = 156) |  |
| mage_star_sage | Mage | MODERATE | 20 | 186 | 140 | 65.0% [53.5, 74.9] (n = 140) | 46.2% [36.7, 56.1] (n = 186) | 35.0% [24.9, 46.6] (n = 140) | 11.4% [5.9, 21.0] (n = 140) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 550 | 467 | 64.2% [58.0, 70.0] (n = 467) | 64.5% [59.0, 69.7] (n = 550) | 20.3% [15.8, 25.8] (n = 467) | 5.8% [3.5, 9.3] (n = 467) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 174 | 148 | 64.2% [52.9, 74.1] (n = 148) | 61.5% [51.1, 71.0] (n = 174) | 70.9% [59.8, 80.0] (n = 148) | 8.8% [4.3, 17.2] (n = 148) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 508 | 421 | 63.4% [56.9, 69.5] (n = 421) | 51.4% [45.6, 57.2] (n = 508) | 49.9% [43.2, 56.6] (n = 421) | 20.2% [15.4, 26.0] (n = 421) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 142 | 114 | 62.3% [49.4, 73.6] (n = 114) | 52.1% [40.8, 63.2] (n = 142) | 84.2% [72.6, 91.5] (n = 114) | 7.0% [2.8, 16.7] (n = 114) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 196 | 148 | 62.2% [51.1, 72.1] (n = 148) | 58.2% [48.6, 67.2] (n = 196) | 27.7% [18.9, 38.7] (n = 148) | 3.4% [1.1, 9.8] (n = 148) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 168 | 134 | 61.9% [50.4, 72.2] (n = 134) | 55.4% [45.0, 65.2] (n = 168) | 18.7% [11.2, 29.5] (n = 134) | 4.5% [1.5, 12.4] (n = 134) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 148 | 125 | 61.6% [49.4, 72.5] (n = 125) | 45.3% [34.6, 56.3] (n = 148) | 20.8% [12.6, 32.4] (n = 125) | 0.0% [0.0, 3.0] (n = 125) |  |
| mage_ley_walker | Mage | WEAK | 21 | 188 | 150 | 61.3% [50.0, 71.5] (n = 150) | 44.7% [35.2, 54.5] (n = 188) | 4.0% [1.4, 11.1] (n = 150) | 0.0% [0.0, 2.5] (n = 150) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 612 | 512 | 61.3% [55.4, 66.9] (n = 512) | 54.2% [49.0, 59.4] (n = 612) | 18.6% [14.4, 23.6] (n = 512) | 3.1% [1.6, 5.9] (n = 512) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 560 | 467 | 61.2% [55.1, 67.0] (n = 467) | 57.3% [51.9, 62.6] (n = 560) | 24.0% [18.9, 30.0] (n = 467) | 4.1% [2.2, 7.4] (n = 467) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 172 | 136 | 61.0% [49.2, 71.7] (n = 136) | 55.2% [44.9, 65.1] (n = 172) | 13.2% [7.1, 23.3] (n = 136) | 1.5% [0.3, 7.9] (n = 136) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 188 | 146 | 61.0% [49.9, 71.0] (n = 146) | 52.7% [43.0, 62.1] (n = 188) | 18.5% [11.3, 28.8] (n = 146) | 1.4% [0.2, 7.4] (n = 146) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 152 | 130 | 60.8% [48.8, 71.6] (n = 130) | 54.6% [43.8, 65.0] (n = 152) | 1.5% [0.3, 8.2] (n = 130) | 0.0% [0.0, 2.9] (n = 130) |  |
| mech_logic_core | Mech | MODERATE | 20 | 180 | 133 | 60.2% [48.6, 70.7] (n = 133) | 55.0% [45.2, 64.4] (n = 180) | 60.2% [48.4, 70.8] (n = 133) | 10.5% [5.3, 19.8] (n = 133) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 166 | 142 | 59.9% [48.4, 70.4] (n = 142) | 56.0% [45.6, 65.9] (n = 166) | 32.4% [22.8, 43.8] (n = 142) | 1.4% [0.2, 7.6] (n = 142) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 182 | 147 | 59.2% [47.9, 69.5] (n = 147) | 60.4% [50.3, 69.8] (n = 182) | 4.1% [1.4, 11.3] (n = 147) | 1.4% [0.2, 7.3] (n = 147) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 524 | 430 | 59.1% [52.5, 65.3] (n = 430) | 57.6% [52.0, 63.1] (n = 524) | 20.5% [15.6, 26.4] (n = 430) | 3.5% [1.8, 6.6] (n = 430) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 518 | 436 | 58.9% [52.5, 65.1] (n = 436) | 57.5% [51.7, 63.1] (n = 518) | 26.6% [21.2, 32.8] (n = 436) | 4.8% [2.7, 8.3] (n = 436) |  |
| mage_storm_caller | Mage | STRONG | 18 | 160 | 124 | 58.9% [46.6, 70.1] (n = 124) | 50.6% [40.2, 61.0] (n = 160) | 91.9% [82.7, 96.5] (n = 124) | 28.2% [18.7, 40.1] (n = 124) |  |
| demon_soul_taker | Demon | STRONG | 18 | 216 | 175 | 58.9% [48.6, 68.4] (n = 175) | 50.0% [41.1, 58.9] (n = 216) | 91.4% [83.9, 95.6] (n = 175) | 31.4% [22.9, 41.5] (n = 175) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 156 | 128 | 58.6% [46.4, 69.8] (n = 128) | 49.4% [39.0, 59.7] (n = 156) | 20.3% [12.1, 32.0] (n = 128) | 2.3% [0.6, 8.6] (n = 128) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 174 | 140 | 58.6% [47.1, 69.2] (n = 140) | 61.5% [51.2, 70.9] (n = 174) | 42.1% [31.4, 53.7] (n = 140) | 9.3% [4.5, 18.1] (n = 140) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 560 | 458 | 58.5% [52.2, 64.6] (n = 458) | 53.2% [47.7, 58.7] (n = 560) | 25.3% [20.2, 31.3] (n = 458) | 5.0% [2.9, 8.6] (n = 458) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 196 | 163 | 58.3% [47.4, 68.4] (n = 163) | 41.8% [32.7, 51.5] (n = 196) | 92.6% [85.0, 96.6] (n = 163) | 37.4% [27.8, 48.2] (n = 163) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 202 | 165 | 58.2% [47.7, 68.0] (n = 165) | 50.0% [40.7, 59.3] (n = 202) | 24.2% [16.4, 34.3] (n = 165) | 5.5% [2.3, 12.2] (n = 165) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 200 | 155 | 58.1% [47.2, 68.2] (n = 155) | 44.5% [35.5, 53.9] (n = 200) | 31.6% [22.4, 42.5] (n = 155) | 7.1% [3.3, 14.7] (n = 155) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 142 | 118 | 57.6% [45.1, 69.2] (n = 118) | 45.8% [34.8, 57.2] (n = 142) | 30.5% [20.3, 43.1] (n = 118) | 10.2% [4.9, 19.9] (n = 118) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 174 | 148 | 57.4% [46.0, 68.1] (n = 148) | 44.8% [35.0, 55.0] (n = 174) | 27.0% [18.3, 37.9] (n = 148) | 2.0% [0.5, 7.5] (n = 148) |  |
| mech_signal_relay | Mech | WEAK | 21 | 186 | 147 | 57.1% [45.7, 67.9] (n = 147) | 51.1% [41.3, 60.7] (n = 186) | 23.1% [15.2, 33.6] (n = 147) | 3.4% [1.1, 9.9] (n = 147) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 154 | 125 | 56.8% [44.6, 68.2] (n = 125) | 51.9% [41.1, 62.6] (n = 154) | 29.6% [19.9, 41.6] (n = 125) | 8.1% [3.5, 17.7] (n = 123) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 182 | 155 | 56.8% [45.9, 67.0] (n = 155) | 52.7% [42.7, 62.6] (n = 182) | 26.5% [17.9, 37.2] (n = 155) | 1.9% [0.5, 7.2] (n = 155) |  |
| beast_silverback | Beast | MODERATE | 20 | 176 | 148 | 56.8% [45.9, 67.0] (n = 148) | 48.9% [38.9, 58.9] (n = 176) | 22.3% [14.4, 32.9] (n = 148) | 6.1% [2.6, 13.7] (n = 148) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 174 | 131 | 56.5% [44.5, 67.7] (n = 131) | 46.0% [36.1, 56.2] (n = 174) | 88.5% [78.8, 94.1] (n = 131) | 24.4% [15.6, 36.0] (n = 131) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 180 | 153 | 56.2% [45.6, 66.3] (n = 153) | 57.2% [47.2, 66.7] (n = 180) | 33.3% [23.8, 44.4] (n = 153) | 3.9% [1.3, 10.9] (n = 153) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 162 | 130 | 56.2% [44.1, 67.5] (n = 130) | 43.8% [33.8, 54.3] (n = 162) | 40.0% [29.0, 52.1] (n = 130) | 12.3% [6.4, 22.4] (n = 130) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 208 | 173 | 56.1% [45.9, 65.8] (n = 173) | 53.4% [44.1, 62.4] (n = 208) | 34.1% [24.9, 44.7] (n = 173) | 4.6% [1.9, 10.7] (n = 173) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 172 | 150 | 56.0% [44.8, 66.6] (n = 150) | 52.9% [42.9, 62.7] (n = 172) | 98.7% [92.8, 99.8] (n = 150) | 20.7% [13.2, 30.8] (n = 150) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 156 | 136 | 55.9% [44.3, 66.9] (n = 136) | 55.1% [44.4, 65.4] (n = 156) | 32.4% [22.4, 44.2] (n = 136) | 5.9% [2.3, 14.2] (n = 136) |  |
| undead_restless_shade | Undead | WEAK | 21 | 182 | 156 | 55.8% [44.8, 66.2] (n = 156) | 48.4% [38.5, 58.4] (n = 182) | 67.9% [57.0, 77.3] (n = 156) | 7.7% [3.7, 15.3] (n = 156) |  |
| mage_battle_mage | Mage | WEAK | 21 | 168 | 140 | 55.7% [44.2, 66.6] (n = 140) | 55.4% [44.8, 65.5] (n = 168) | 29.3% [20.0, 40.7] (n = 140) | 2.9% [0.8, 9.8] (n = 140) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 584 | 499 | 55.7% [49.6, 61.6] (n = 499) | 52.9% [47.5, 58.3] (n = 584) | 28.9% [23.6, 34.8] (n = 499) | 5.0% [3.0, 8.3] (n = 499) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 182 | 146 | 55.5% [44.1, 66.3] (n = 146) | 45.6% [36.0, 55.5] (n = 182) | 28.8% [19.7, 40.0] (n = 146) | 5.5% [2.2, 13.3] (n = 146) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 176 | 146 | 55.5% [44.5, 65.9] (n = 146) | 50.0% [40.0, 60.0] (n = 176) | 39.0% [28.7, 50.5] (n = 146) | 0.7% [0.1, 3.8] (n = 146) |  |
| beast_cave_bear | Beast | WEAK | 21 | 222 | 173 | 54.9% [44.7, 64.7] (n = 173) | 47.3% [38.5, 56.2] (n = 222) | 24.9% [17.0, 34.8] (n = 173) | 2.9% [1.0, 8.4] (n = 173) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 520 | 428 | 54.9% [48.5, 61.2] (n = 428) | 60.8% [55.1, 66.2] (n = 520) | 97.2% [94.0, 98.7] (n = 428) | 18.2% [13.8, 23.6] (n = 428) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 586 | 450 | 54.9% [48.5, 61.1] (n = 450) | 52.9% [47.4, 58.3] (n = 586) | 94.9% [91.2, 97.1] (n = 450) | 16.8% [12.6, 22.1] (n = 440) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 180 | 149 | 54.4% [43.1, 65.2] (n = 149) | 48.9% [38.9, 58.9] (n = 180) | 21.5% [13.7, 32.1] (n = 149) | 4.0% [1.4, 11.2] (n = 149) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 548 | 449 | 54.1% [48.0, 60.1] (n = 449) | 53.8% [48.4, 59.2] (n = 548) | 35.4% [29.5, 41.8] (n = 449) | 5.5% [3.2, 9.5] (n = 398) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 176 | 148 | 54.1% [43.0, 64.7] (n = 148) | 47.7% [37.8, 57.8] (n = 176) | 29.7% [20.5, 40.9] (n = 148) | 5.4% [2.3, 12.4] (n = 148) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 146 | 115 | 53.9% [41.3, 66.0] (n = 115) | 41.8% [31.2, 53.1] (n = 146) | 86.1% [74.9, 92.8] (n = 115) | 12.2% [6.2, 22.5] (n = 115) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 188 | 158 | 53.8% [43.5, 63.8] (n = 158) | 44.7% [35.3, 54.4] (n = 188) | 5.1% [2.0, 12.2] (n = 158) | 1.3% [0.2, 6.8] (n = 158) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 182 | 147 | 53.7% [42.7, 64.4] (n = 147) | 45.1% [35.3, 55.2] (n = 182) | 33.3% [23.7, 44.6] (n = 147) | 11.7% [6.2, 20.9] (n = 145) |  |
| knight_iron_charger | Knight | WEAK | 21 | 154 | 110 | 53.6% [40.7, 66.1] (n = 110) | 42.2% [31.9, 53.3] (n = 154) | 9.1% [3.9, 19.6] (n = 110) | 1.8% [0.3, 9.6] (n = 110) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 534 | 447 | 53.5% [47.1, 59.7] (n = 447) | 54.9% [49.2, 60.4] (n = 534) | 12.1% [8.4, 17.0] (n = 447) | 2.5% [1.2, 5.2] (n = 447) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 190 | 163 | 53.4% [42.8, 63.7] (n = 163) | 47.4% [37.8, 57.1] (n = 190) | 20.2% [13.0, 30.2] (n = 163) | 3.7% [1.3, 10.3] (n = 163) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 168 | 135 | 53.3% [41.7, 64.6] (n = 135) | 44.0% [34.3, 54.3] (n = 168) | 95.6% [87.7, 98.5] (n = 135) | 8.9% [4.1, 18.1] (n = 135) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 178 | 141 | 53.2% [42.0, 64.1] (n = 141) | 48.3% [38.8, 58.0] (n = 178) | 90.8% [82.0, 95.5] (n = 141) | 12.1% [6.4, 21.5] (n = 141) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 174 | 130 | 53.1% [41.3, 64.5] (n = 130) | 49.4% [39.3, 59.6] (n = 174) | 69.2% [57.2, 79.1] (n = 130) | 5.4% [2.1, 13.3] (n = 130) |  |
| beast_den_mother | Beast | MODERATE | 20 | 206 | 170 | 52.9% [42.5, 63.2] (n = 170) | 50.5% [41.1, 59.9] (n = 206) | 37.1% [27.5, 47.7] (n = 170) | 6.5% [3.0, 13.7] (n = 168) |  |
| undead_banshee | Undead | STRONG | 18 | 178 | 147 | 52.4% [41.4, 63.1] (n = 147) | 51.1% [41.1, 61.1] (n = 178) | 91.8% [83.3, 96.2] (n = 147) | 22.4% [14.8, 32.6] (n = 147) |  |
| mech_assimilator | Mech | STRONG | 18 | 186 | 151 | 52.3% [41.8, 62.6] (n = 151) | 53.8% [44.3, 62.9] (n = 186) | 78.1% [67.7, 85.9] (n = 151) | 26.5% [18.2, 36.9] (n = 151) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 170 | 140 | 52.1% [40.7, 63.3] (n = 140) | 48.2% [38.4, 58.2] (n = 170) | 42.9% [32.0, 54.5] (n = 140) | 16.4% [9.6, 26.6] (n = 140) |  |
| demon_night_terror | Demon | MODERATE | 19 | 162 | 133 | 51.9% [40.4, 63.2] (n = 133) | 48.1% [37.8, 58.6] (n = 162) | 28.6% [19.1, 40.4] (n = 133) | 10.5% [5.3, 19.7] (n = 133) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 158 | 139 | 51.8% [40.7, 62.7] (n = 139) | 55.1% [44.3, 65.4] (n = 158) | 92.8% [84.8, 96.7] (n = 139) | 33.1% [23.7, 44.0] (n = 139) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 132 | 51.5% [40.4, 62.5] (n = 132) | 51.2% [40.9, 61.4] (n = 166) | 36.4% [26.0, 48.2] (n = 132) | 3.8% [1.3, 10.9] (n = 132) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 184 | 150 | 51.3% [40.9, 61.7] (n = 150) | 51.1% [41.4, 60.7] (n = 184) | 89.3% [80.3, 94.5] (n = 150) | 12.0% [6.6, 20.8] (n = 150) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 168 | 152 | 51.3% [40.6, 61.9] (n = 152) | 41.7% [31.9, 52.1] (n = 168) | 1.3% [0.2, 7.1] (n = 152) | 0.0% [0.0, 2.5] (n = 152) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 190 | 168 | 51.2% [40.9, 61.4] (n = 168) | 45.8% [36.4, 55.5] (n = 190) | 72.0% [61.7, 80.4] (n = 168) | 15.5% [9.5, 24.3] (n = 168) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 178 | 139 | 51.1% [40.0, 62.1] (n = 139) | 55.6% [45.7, 65.1] (n = 178) | 52.5% [40.9, 63.9] (n = 139) | 12.2% [6.6, 21.4] (n = 139) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 190 | 145 | 51.0% [39.9, 62.1] (n = 145) | 46.3% [36.8, 56.1] (n = 190) | 93.1% [84.9, 97.0] (n = 145) | 42.1% [31.5, 53.4] (n = 145) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 156 | 136 | 50.7% [39.3, 62.1] (n = 136) | 47.4% [36.9, 58.2] (n = 156) | 27.9% [18.8, 39.4] (n = 136) | 11.0% [5.6, 20.5] (n = 136) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 194 | 166 | 50.6% [40.4, 60.8] (n = 166) | 52.6% [43.1, 61.8] (n = 194) | 46.4% [35.8, 57.3] (n = 166) | 16.3% [10.0, 25.4] (n = 166) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 578 | 485 | 50.3% [44.1, 56.5] (n = 485) | 56.7% [51.2, 62.1] (n = 578) | 6.6% [4.1, 10.5] (n = 485) | 0.0% [0.0, 0.8] (n = 485) |  |
| mech_gear_scout | Mech | WEAK | 21 | 190 | 160 | 50.0% [39.5, 60.5] (n = 160) | 57.4% [47.6, 66.6] (n = 190) | 36.3% [26.6, 47.2] (n = 160) | 6.3% [2.7, 13.8] (n = 160) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 176 | 154 | 50.0% [39.7, 60.3] (n = 154) | 51.7% [42.2, 61.1] (n = 176) | 50.6% [39.4, 61.8] (n = 154) | 4.5% [1.7, 11.4] (n = 154) |  |
| undead_grave_digger | Undead | WEAK | 21 | 186 | 152 | 50.0% [39.5, 60.5] (n = 152) | 45.2% [35.7, 54.9] (n = 186) | 40.8% [30.7, 51.7] (n = 152) | 12.5% [7.0, 21.3] (n = 152) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 574 | 475 | 49.9% [43.7, 56.1] (n = 475) | 54.7% [49.1, 60.2] (n = 574) | 32.2% [26.7, 38.3] (n = 475) | 5.5% [3.4, 8.7] (n = 475) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 200 | 151 | 49.7% [38.9, 60.5] (n = 151) | 55.0% [45.6, 64.0] (n = 200) | 85.4% [75.8, 91.7] (n = 151) | 7.9% [3.8, 15.8] (n = 151) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 168 | 127 | 49.6% [37.9, 61.3] (n = 127) | 51.2% [41.1, 61.2] (n = 168) | 89.0% [79.0, 94.6] (n = 127) | 15.0% [8.5, 25.1] (n = 127) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 170 | 148 | 49.3% [38.5, 60.2] (n = 148) | 47.1% [37.0, 57.3] (n = 170) | 85.1% [75.5, 91.4] (n = 148) | 20.3% [12.9, 30.4] (n = 148) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 176 | 136 | 48.5% [37.2, 60.0] (n = 136) | 50.6% [40.6, 60.5] (n = 176) | 33.1% [23.1, 44.8] (n = 136) | 9.6% [4.7, 18.6] (n = 136) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 200 | 158 | 48.1% [37.6, 58.8] (n = 158) | 49.0% [39.9, 58.2] (n = 200) | 24.1% [16.1, 34.3] (n = 158) | 5.1% [2.0, 12.3] (n = 158) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 178 | 152 | 48.0% [37.4, 58.9] (n = 152) | 42.7% [33.1, 52.8] (n = 178) | 40.8% [30.4, 52.0] (n = 152) | 4.6% [1.8, 11.5] (n = 152) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 176 | 138 | 47.8% [36.9, 59.0] (n = 138) | 55.1% [45.4, 64.5] (n = 176) | 95.7% [88.0, 98.5] (n = 138) | 31.2% [22.0, 42.1] (n = 138) |  |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 184 | 47.8% [38.1, 57.7] (n = 184) | 43.6% [34.6, 53.1] (n = 204) | 94.6% [87.9, 97.7] (n = 184) | 38.0% [29.0, 48.0] (n = 184) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 178 | 153 | 47.7% [37.3, 58.3] (n = 153) | 51.1% [41.4, 60.7] (n = 178) | 69.9% [58.9, 79.1] (n = 153) | 21.6% [14.0, 31.7] (n = 153) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 154 | 47.4% [37.0, 58.0] (n = 154) | 45.3% [36.0, 55.0] (n = 192) | 94.8% [87.4, 98.0] (n = 154) | 32.5% [23.3, 43.2] (n = 154) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 528 | 445 | 47.2% [40.9, 53.5] (n = 445) | 50.0% [44.4, 55.6] (n = 528) | 93.0% [88.9, 95.7] (n = 445) | 10.1% [7.0, 14.4] (n = 445) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 160 | 136 | 47.1% [36.2, 58.3] (n = 136) | 36.3% [26.7, 47.0] (n = 160) | 86.8% [76.7, 92.9] (n = 136) | 8.1% [3.9, 16.2] (n = 136) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 176 | 134 | 47.0% [36.0, 58.3] (n = 134) | 55.7% [45.4, 65.5] (n = 176) | 61.9% [50.4, 72.3] (n = 134) | 24.6% [16.1, 35.8] (n = 134) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 192 | 147 | 46.9% [36.2, 58.0] (n = 147) | 50.0% [40.6, 59.4] (n = 192) | 90.5% [81.8, 95.3] (n = 147) | 23.1% [15.4, 33.3] (n = 147) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 170 | 133 | 46.6% [35.4, 58.2] (n = 133) | 41.8% [32.1, 52.1] (n = 170) | 96.2% [89.2, 98.8] (n = 133) | 22.6% [14.5, 33.4] (n = 133) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 184 | 150 | 46.0% [35.3, 57.1] (n = 150) | 47.3% [37.8, 57.0] (n = 184) | 100.0% [97.5, 100.0] (n = 150) | 8.3% [4.0, 16.3] (n = 145) |  |
| mech_power_converter | Mech | MODERATE | 19 | 188 | 150 | 46.0% [35.6, 56.7] (n = 150) | 47.9% [38.8, 57.1] (n = 188) | 32.7% [23.2, 43.8] (n = 150) | 6.7% [3.0, 14.1] (n = 150) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 168 | 137 | 46.0% [35.0, 57.4] (n = 137) | 50.0% [39.7, 60.3] (n = 168) | 76.6% [65.4, 85.1] (n = 137) | 9.5% [4.9, 17.5] (n = 137) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 160 | 127 | 45.7% [34.4, 57.4] (n = 127) | 45.6% [35.5, 56.2] (n = 160) | 18.9% [11.2, 30.2] (n = 127) | 2.4% [0.6, 8.8] (n = 125) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 206 | 176 | 45.5% [35.6, 55.6] (n = 176) | 51.5% [42.1, 60.7] (n = 206) | 92.6% [85.4, 96.4] (n = 176) | 21.6% [14.3, 31.2] (n = 176) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 182 | 154 | 45.5% [34.9, 56.4] (n = 154) | 53.8% [44.2, 63.2] (n = 182) | 31.2% [22.0, 42.1] (n = 154) | 4.0% [1.4, 11.1] (n = 151) |  |
| undead_ghoul | Undead | MODERATE | 19 | 180 | 155 | 45.2% [34.7, 56.1] (n = 155) | 48.9% [38.9, 58.9] (n = 180) | 93.5% [85.8, 97.2] (n = 155) | 9.0% [4.6, 17.1] (n = 155) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 170 | 142 | 45.1% [34.5, 56.2] (n = 142) | 48.2% [38.4, 58.2] (n = 170) | 17.6% [10.5, 27.9] (n = 142) | 0.0% [0.0, 2.6] (n = 142) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 156 | 120 | 45.0% [33.1, 57.5] (n = 120) | 34.6% [25.1, 45.5] (n = 156) | 90.0% [79.8, 95.3] (n = 120) | 29.2% [19.3, 41.5] (n = 120) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 182 | 158 | 44.9% [34.7, 55.6] (n = 158) | 50.0% [40.3, 59.7] (n = 182) | 30.4% [21.4, 41.1] (n = 158) | 3.8% [1.4, 9.8] (n = 158) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 194 | 158 | 44.9% [34.7, 55.7] (n = 158) | 50.0% [40.7, 59.3] (n = 194) | 25.9% [17.6, 36.5] (n = 158) | 7.6% [3.5, 15.6] (n = 158) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 194 | 145 | 44.8% [34.1, 56.1] (n = 145) | 45.4% [35.9, 55.2] (n = 194) | 95.2% [88.0, 98.2] (n = 145) | 16.6% [9.9, 26.4] (n = 145) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 182 | 145 | 44.8% [34.0, 56.2] (n = 145) | 57.7% [47.6, 67.2] (n = 182) | 34.5% [24.6, 45.9] (n = 145) | 13.8% [7.7, 23.6] (n = 145) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 184 | 152 | 44.7% [34.1, 55.9] (n = 152) | 47.3% [37.8, 57.0] (n = 184) | 19.7% [12.3, 30.1] (n = 152) | 5.3% [2.1, 12.8] (n = 152) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 224 | 191 | 44.5% [35.1, 54.4] (n = 191) | 46.0% [37.2, 55.0] (n = 224) | 94.2% [87.8, 97.4] (n = 191) | 5.8% [2.9, 11.3] (n = 191) |  |
| undead_wraith | Undead | MODERATE | 19 | 170 | 148 | 43.9% [33.6, 54.8] (n = 148) | 47.1% [37.0, 57.3] (n = 170) | 37.8% [27.8, 49.0] (n = 148) | 3.4% [1.3, 8.7] (n = 148) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 176 | 139 | 43.9% [33.1, 55.3] (n = 139) | 42.0% [32.5, 52.2] (n = 176) | 66.2% [54.6, 76.1] (n = 139) | 18.0% [10.8, 28.5] (n = 139) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 148 | 114 | 43.9% [32.3, 56.1] (n = 114) | 47.3% [36.8, 58.1] (n = 148) | 88.6% [78.1, 94.4] (n = 114) | 24.6% [15.6, 36.5] (n = 114) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 142 | 43.7% [32.7, 55.2] (n = 142) | 50.0% [39.9, 60.1] (n = 180) | 95.1% [87.7, 98.1] (n = 142) | 26.8% [18.0, 37.8] (n = 142) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 174 | 133 | 43.6% [32.5, 55.4] (n = 133) | 47.1% [37.6, 56.9] (n = 174) | 31.6% [21.9, 43.1] (n = 133) | 4.5% [1.5, 12.5] (n = 133) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 568 | 489 | 43.6% [37.7, 49.6] (n = 489) | 55.3% [49.8, 60.7] (n = 568) | 30.3% [25.0, 36.1] (n = 489) | 7.0% [4.5, 10.7] (n = 487) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 220 | 171 | 43.3% [33.5, 53.6] (n = 171) | 40.0% [31.6, 49.1] (n = 220) | 32.7% [23.9, 43.1] (n = 171) | 12.3% [7.0, 20.8] (n = 171) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 174 | 149 | 43.0% [33.0, 53.5] (n = 149) | 42.0% [32.6, 51.9] (n = 174) | 34.9% [25.0, 46.3] (n = 149) | 8.1% [4.0, 15.5] (n = 149) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 194 | 162 | 42.6% [32.7, 53.1] (n = 162) | 53.6% [44.0, 62.9] (n = 194) | 14.2% [8.3, 23.3] (n = 162) | 4.3% [1.6, 10.9] (n = 162) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 202 | 181 | 42.5% [33.1, 52.6] (n = 181) | 42.6% [33.7, 51.9] (n = 202) | 91.7% [84.5, 95.7] (n = 181) | 11.4% [6.4, 19.5] (n = 175) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 158 | 135 | 42.2% [31.5, 53.7] (n = 135) | 43.7% [33.5, 54.4] (n = 158) | 87.4% [77.6, 93.3] (n = 135) | 21.5% [13.6, 32.2] (n = 135) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 188 | 145 | 42.1% [31.8, 53.1] (n = 145) | 42.0% [32.8, 51.8] (n = 188) | 51.0% [39.8, 62.2] (n = 145) | 11.7% [6.4, 20.5] (n = 145) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 158 | 126 | 42.1% [31.1, 53.9] (n = 126) | 47.5% [37.3, 57.9] (n = 158) | 93.7% [84.8, 97.5] (n = 126) | 30.2% [20.5, 41.9] (n = 126) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 168 | 131 | 42.0% [31.3, 53.5] (n = 131) | 42.3% [32.7, 52.5] (n = 168) | 97.7% [91.5, 99.4] (n = 131) | 8.5% [3.9, 17.6] (n = 129) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 156 | 129 | 41.9% [31.0, 53.6] (n = 129) | 29.5% [20.7, 40.1] (n = 156) | 25.6% [16.6, 37.3] (n = 129) | 7.0% [3.0, 15.6] (n = 129) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 186 | 153 | 41.8% [31.6, 52.9] (n = 153) | 43.5% [34.0, 53.6] (n = 186) | 34.0% [24.4, 45.1] (n = 153) | 6.5% [2.8, 14.4] (n = 153) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 184 | 144 | 41.7% [31.2, 52.9] (n = 144) | 48.9% [39.3, 58.6] (n = 184) | 100.0% [97.4, 100.0] (n = 144) | 25.0% [16.4, 36.1] (n = 140) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 204 | 164 | 41.5% [31.9, 51.8] (n = 164) | 49.5% [40.3, 58.7] (n = 204) | 21.3% [13.9, 31.4] (n = 164) | 5.5% [2.4, 11.9] (n = 164) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 166 | 132 | 40.9% [30.1, 52.7] (n = 132) | 46.4% [36.2, 56.8] (n = 166) | 93.9% [85.4, 97.6] (n = 132) | 38.6% [28.1, 50.3] (n = 132) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 184 | 160 | 40.6% [30.6, 51.5] (n = 160) | 41.3% [32.0, 51.3] (n = 184) | 93.8% [86.2, 97.3] (n = 160) | 30.6% [21.6, 41.4] (n = 160) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 526 | 424 | 40.1% [33.8, 46.8] (n = 424) | 50.0% [44.4, 55.6] (n = 526) | 31.4% [25.5, 37.9] (n = 424) | 8.3% [5.3, 12.6] (n = 424) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 184 | 155 | 40.0% [29.9, 51.0] (n = 155) | 44.6% [35.0, 54.5] (n = 184) | 11.6% [6.2, 20.6] (n = 155) | 2.6% [0.7, 8.9] (n = 155) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 161 | 39.8% [30.1, 50.3] (n = 161) | 48.4% [38.8, 58.1] (n = 188) | 92.5% [84.7, 96.5] (n = 161) | 26.1% [18.0, 36.1] (n = 161) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 162 | 39.5% [29.8, 50.1] (n = 162) | 51.0% [41.5, 60.5] (n = 196) | 95.1% [88.0, 98.1] (n = 162) | 24.1% [16.4, 33.9] (n = 162) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 186 | 147 | 39.5% [29.2, 50.8] (n = 147) | 45.2% [35.5, 55.2] (n = 186) | 98.6% [92.7, 99.8] (n = 147) | 18.4% [11.2, 28.6] (n = 147) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 168 | 39.3% [29.6, 49.9] (n = 168) | 48.0% [38.7, 57.4] (n = 198) | 94.0% [86.8, 97.4] (n = 168) | 22.0% [14.5, 31.9] (n = 168) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 162 | 135 | 39.3% [29.1, 50.5] (n = 135) | 42.6% [32.9, 52.8] (n = 162) | 97.0% [89.8, 99.2] (n = 135) | 23.0% [15.0, 33.5] (n = 135) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 174 | 146 | 39.0% [29.0, 50.1] (n = 146) | 40.8% [31.3, 51.0] (n = 174) | 88.4% [79.1, 93.8] (n = 146) | 42.5% [32.1, 53.6] (n = 146) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 160 | 130 | 38.5% [27.6, 50.6] (n = 130) | 49.4% [38.8, 60.0] (n = 160) | 41.5% [30.4, 53.7] (n = 130) | 6.2% [2.4, 14.8] (n = 130) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 184 | 154 | 37.7% [28.0, 48.4] (n = 154) | 41.3% [32.3, 50.9] (n = 184) | 94.8% [87.4, 98.0] (n = 154) | 27.0% [18.5, 37.6] (n = 152) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 610 | 509 | 37.5% [31.9, 43.5] (n = 509) | 56.4% [51.1, 61.5] (n = 610) | 100.0% [99.3, 100.0] (n = 509) | 14.0% [10.1, 18.9] (n = 451) | low |
| mage_chronomancer | Mage | STRONG | 17 | 178 | 147 | 37.4% [27.4, 48.6] (n = 147) | 42.1% [32.6, 52.3] (n = 178) | 95.9% [88.7, 98.6] (n = 147) | 18.4% [11.4, 28.3] (n = 147) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 168 | 142 | 37.3% [27.3, 48.5] (n = 142) | 45.2% [35.1, 55.7] (n = 168) | 29.6% [20.3, 40.9] (n = 142) | 8.5% [3.9, 17.2] (n = 142) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 166 | 134 | 37.3% [27.0, 48.9] (n = 134) | 38.6% [28.9, 49.2] (n = 166) | 33.6% [23.5, 45.4] (n = 134) | 3.7% [1.2, 10.8] (n = 134) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 182 | 140 | 37.1% [27.0, 48.5] (n = 140) | 41.2% [32.1, 51.0] (n = 182) | 72.9% [61.1, 82.1] (n = 140) | 10.7% [5.6, 19.5] (n = 140) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 170 | 127 | 37.0% [26.5, 48.9] (n = 127) | 45.3% [35.5, 55.4] (n = 170) | 10.2% [5.0, 19.9] (n = 127) | 1.6% [0.3, 8.4] (n = 127) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 182 | 146 | 37.0% [27.0, 48.2] (n = 146) | 48.9% [39.4, 58.5] (n = 182) | 87.0% [77.6, 92.8] (n = 146) | 13.7% [7.9, 22.8] (n = 146) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 202 | 176 | 36.9% [28.0, 46.9] (n = 176) | 49.5% [40.4, 58.6] (n = 202) | 30.7% [22.1, 40.9] (n = 176) | 11.9% [6.9, 20.0] (n = 176) |  |
| mech_siege_frame | Mech | STRONG | 18 | 180 | 144 | 36.8% [26.9, 47.9] (n = 144) | 43.3% [33.8, 53.4] (n = 180) | 59.7% [48.3, 70.1] (n = 144) | 11.8% [6.3, 21.1] (n = 144) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 192 | 164 | 36.6% [27.5, 46.7] (n = 164) | 42.2% [33.3, 51.6] (n = 192) | 80.5% [70.6, 87.6] (n = 164) | 30.2% [21.7, 40.5] (n = 162) |  |
| undead_grave_warden | Undead | STRONG | 18 | 142 | 107 | 36.4% [25.1, 49.6] (n = 107) | 38.7% [28.5, 50.1] (n = 142) | 94.4% [84.8, 98.1] (n = 107) | 18.7% [10.8, 30.3] (n = 107) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 176 | 151 | 35.8% [26.1, 46.7] (n = 151) | 38.1% [28.8, 48.3] (n = 176) | 28.5% [19.6, 39.4] (n = 151) | 6.6% [3.0, 14.0] (n = 151) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 600 | 480 | 35.4% [29.7, 41.5] (n = 480) | 45.8% [40.6, 51.2] (n = 600) | 23.5% [18.7, 29.2] (n = 480) | 6.0% [3.7, 9.8] (n = 480) | low |
| undead_revenant | Undead | MODERATE | 19 | 164 | 142 | 35.2% [25.5, 46.3] (n = 142) | 47.6% [37.5, 57.9] (n = 164) | 15.5% [8.9, 25.7] (n = 142) | 7.7% [3.5, 16.1] (n = 142) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 192 | 157 | 35.0% [25.5, 45.9] (n = 157) | 46.4% [36.9, 56.1] (n = 192) | 98.7% [93.1, 99.8] (n = 157) | 8.9% [4.6, 16.5] (n = 157) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 141 | 34.8% [24.7, 46.4] (n = 141) | 45.8% [35.9, 56.1] (n = 168) | 97.2% [90.2, 99.2] (n = 141) | 20.6% [12.8, 31.3] (n = 141) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 156 | 133 | 34.6% [24.7, 46.0] (n = 133) | 45.5% [35.1, 56.3] (n = 156) | 37.6% [26.9, 49.7] (n = 133) | 6.0% [2.4, 14.5] (n = 133) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 152 | 110 | 34.5% [23.7, 47.3] (n = 110) | 47.4% [37.0, 58.0] (n = 152) | 90.0% [79.6, 95.4] (n = 110) | 24.5% [15.4, 36.8] (n = 110) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 164 | 138 | 34.1% [24.2, 45.6] (n = 138) | 42.7% [32.8, 53.2] (n = 164) | 92.8% [84.1, 96.9] (n = 138) | 18.8% [11.6, 29.1] (n = 138) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 220 | 170 | 33.5% [24.4, 44.1] (n = 170) | 43.2% [34.7, 52.0] (n = 220) | 33.5% [24.5, 43.9] (n = 170) | 3.5% [1.2, 9.9] (n = 170) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 198 | 167 | 32.9% [23.9, 43.5] (n = 167) | 48.5% [39.3, 57.8] (n = 198) | 12.0% [6.6, 20.7] (n = 167) | 3.6% [1.2, 10.0] (n = 167) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 188 | 157 | 31.8% [23.0, 42.3] (n = 157) | 46.3% [36.7, 56.1] (n = 188) | 96.8% [90.7, 99.0] (n = 157) | 10.8% [6.0, 18.7] (n = 157) | low |
| mage_alchemist | Mage | STRONG | 18 | 184 | 155 | 31.6% [22.6, 42.3] (n = 155) | 40.8% [31.7, 50.5] (n = 184) | 94.2% [87.0, 97.5] (n = 155) | 8.4% [4.2, 16.1] (n = 155) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 162 | 134 | 31.3% [21.6, 43.0] (n = 134) | 46.9% [36.7, 57.4] (n = 162) | 41.8% [30.6, 53.9] (n = 134) | 9.7% [4.7, 18.9] (n = 134) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 136 | 30.9% [21.7, 41.9] (n = 136) | 42.8% [33.0, 53.2] (n = 166) | 95.6% [87.8, 98.5] (n = 136) | 19.1% [11.8, 29.4] (n = 136) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 174 | 152 | 30.3% [21.2, 41.2] (n = 152) | 39.1% [29.6, 49.5] (n = 174) | 32.2% [22.9, 43.3] (n = 152) | 1.3% [0.2, 7.1] (n = 152) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 178 | 158 | 29.7% [21.3, 39.8] (n = 158) | 39.3% [30.1, 49.3] (n = 178) | 100.0% [97.6, 100.0] (n = 158) | 12.3% [6.9, 21.0] (n = 154) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 159 | 24.5% [16.4, 35.0] (n = 159) | 40.3% [31.4, 49.9] (n = 196) | 95.6% [88.9, 98.3] (n = 159) | 16.4% [9.9, 25.8] (n = 159) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 178 | 141 | 20.6% [13.3, 30.4] (n = 141) | 36.5% [27.8, 46.2] (n = 178) | 26.2% [17.6, 37.2] (n = 141) | 4.3% [1.6, 10.9] (n = 141) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 159 | 14.5% [8.4, 23.7] (n = 159) | 30.7% [22.4, 40.5] (n = 192) | 100.0% [97.6, 100.0] (n = 159) | 7.4% [3.4, 15.4] (n = 149) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 207 | 66.2% [56.8, 74.5] (n = 207) | 19.8% [13.5, 28.2] (n = 207) |
| awakening | universal | 273 | 63.4% [55.4, 70.7] (n = 273) | 9.9% [6.1, 15.7] (n = 273) |
| battle-hymn | universal | 553 | 57.9% [52.2, 63.3] (n = 553) | 10.5% [7.6, 14.3] (n = 553) |
| beast-feral-rage | Beast | 75 | 69.3% [53.6, 81.5] (n = 75) | 22.7% [12.3, 37.9] (n = 75) |
| beast-pack-call | Beast | 97 | 71.1% [57.7, 81.6] (n = 97) | 16.5% [8.8, 28.8] (n = 97) |
| beast-savage-bite | Beast | 74 | 64.9% [49.2, 77.8] (n = 74) | 12.2% [5.2, 25.8] (n = 74) |
| berserker-draught | universal | 210 | 55.7% [46.3, 64.7] (n = 210) | 9.5% [5.5, 15.9] (n = 210) |
| celestial-divine-blessing | Celestial | 79 | 59.5% [44.0, 73.3] (n = 79) | 22.8% [13.0, 36.8] (n = 79) |
| celestial-last-light | Celestial | 65 | 61.5% [45.0, 75.8] (n = 65) | 23.1% [12.8, 37.9] (n = 65) |
| celestial-purify | Celestial | 90 | 54.4% [40.4, 67.8] (n = 90) | 11.1% [4.8, 23.5] (n = 90) |
| demon-blood-pact | Demon | 90 | 74.4% [60.3, 84.8] (n = 90) | 20.0% [10.9, 33.8] (n = 90) |
| demon-damnation | Demon | 81 | 54.3% [39.4, 68.5] (n = 81) | 19.5% [10.1, 34.2] (n = 77) |
| demon-hex-of-ruin | Demon | 86 | 83.7% [70.0, 91.9] (n = 86) | 31.4% [19.7, 46.1] (n = 86) |
| dragon-dragonfire | Dragon | 71 | 66.2% [50.3, 79.1] (n = 71) | 14.1% [6.2, 29.0] (n = 71) |
| dragon-dragonscale | Dragon | 70 | 61.4% [45.7, 75.1] (n = 70) | 14.3% [6.5, 28.5] (n = 70) |
| dragon-tyrants-roar | Dragon | 100 | 63.0% [49.9, 74.4] (n = 100) | 18.0% [9.9, 30.4] (n = 100) |
| dual-momentum | universal | 571 | 70.1% [64.7, 74.9] (n = 571) | 26.1% [21.3, 31.5] (n = 571) |
| equal-footing | universal | 257 | 37.4% [30.0, 45.4] (n = 257) | 15.3% [10.3, 22.1] (n = 255) |
| eye-of-calm | universal | 515 | 49.9% [44.0, 55.8] (n = 515) | 12.3% [8.9, 16.9] (n = 462) |
| flame-blade | universal | 222 | 68.0% [59.2, 75.7] (n = 222) | 18.9% [12.9, 26.9] (n = 222) |
| focus | universal | 209 | 62.2% [52.9, 70.7] (n = 209) | 14.8% [9.5, 22.5] (n = 209) |
| hex-of-weakness | universal | 214 | 62.1% [53.3, 70.3] (n = 214) | 18.2% [12.3, 26.2] (n = 214) |
| iron-fortress | universal | 211 | 62.1% [52.6, 70.8] (n = 211) | 19.9% [13.6, 28.3] (n = 211) |
| knight-aegis | Knight | 73 | 56.2% [41.2, 70.1] (n = 73) | 12.3% [5.6, 25.0] (n = 73) |
| knight-hold-the-line | Knight | 89 | 71.9% [58.0, 82.6] (n = 89) | 13.8% [6.7, 26.3] (n = 87) |
| knight-rally-banner | Knight | 78 | 70.5% [55.2, 82.3] (n = 78) | 28.2% [16.9, 43.2] (n = 78) |
| lightning-dash | universal | 269 | 63.6% [55.4, 71.0] (n = 269) | 22.7% [16.6, 30.1] (n = 269) |
| mage-arcane-surge | Mage | 106 | 75.5% [63.2, 84.7] (n = 106) | 41.5% [30.0, 54.0] (n = 106) |
| mage-counterspell | Mage | 62 | 56.5% [39.5, 72.0] (n = 62) | 11.3% [4.4, 26.1] (n = 62) |
| mage-transmutation | Mage | 71 | 42.3% [27.6, 58.4] (n = 71) | 11.3% [4.5, 25.6] (n = 71) |
| mech-adaptive-shift | Mech | 79 | 45.6% [30.8, 61.2] (n = 79) | 11.4% [5.0, 23.9] (n = 79) |
| mech-countermeasure | Mech | 100 | 47.0% [34.1, 60.4] (n = 100) | 11.0% [5.1, 22.1] (n = 100) |
| mech-overclock | Mech | 84 | 63.1% [48.2, 75.9] (n = 84) | 16.7% [8.3, 30.6] (n = 84) |
| mirror-curse | universal | 190 | 45.3% [35.8, 55.1] (n = 190) | 15.8% [9.9, 24.2] (n = 190) |
| ninja-assassins-mark | Ninja | 74 | 52.7% [37.7, 67.2] (n = 74) | 16.2% [7.6, 31.1] (n = 74) |
| ninja-shadow-feint | Ninja | 75 | 45.3% [30.6, 60.9] (n = 75) | 26.7% [15.2, 42.5] (n = 75) |
| ninja-smoke-screen | Ninja | 72 | 77.8% [61.9, 88.3] (n = 72) | 23.6% [13.2, 38.6] (n = 72) |
| pirate-broadside | Pirate | 79 | 74.7% [59.9, 85.3] (n = 79) | 16.5% [8.4, 29.8] (n = 79) |
| pirate-plunder | Pirate | 67 | 56.7% [40.4, 71.7] (n = 67) | 23.9% [12.9, 39.9] (n = 67) |
| pirate-victory-rum | Pirate | 55 | 67.3% [48.6, 81.7] (n = 55) | 14.5% [6.2, 30.7] (n = 55) |
| provoke | universal | 554 | 43.5% [38.0, 49.2] (n = 554) | 18.4% [14.5, 23.1] (n = 554) |
| rebound | universal | 541 | 57.7% [52.0, 63.2] (n = 541) | 5.5% [3.4, 8.9] (n = 541) |
| reckless-charge | universal | 238 | 44.5% [36.0, 53.4] (n = 238) | 30.3% [22.9, 38.7] (n = 238) |
| samurai-focused-strike | Samurai | 67 | 68.7% [52.5, 81.3] (n = 67) | 22.4% [11.7, 38.5] (n = 67) |
| samurai-perfect-parry | Samurai | 72 | 66.7% [50.9, 79.4] (n = 72) | 25.0% [14.1, 40.4] (n = 72) |
| samurai-unwavering-blade | Samurai | 75 | 57.3% [41.6, 71.7] (n = 75) | 11.3% [4.8, 24.4] (n = 71) |
| second-wind | universal | 541 | 64.0% [58.3, 69.2] (n = 541) | 16.6% [12.9, 21.3] (n = 541) |
| silencing-seal | universal | 262 | 51.9% [43.7, 60.0] (n = 262) | 11.4% [7.0, 18.0] (n = 254) |
| siphon | universal | 535 | 62.4% [56.7, 67.9] (n = 535) | 20.2% [16.0, 25.1] (n = 535) |
| spell-shield | universal | 214 | 38.3% [29.7, 47.7] (n = 214) | 1.4% [0.4, 5.4] (n = 208) |
| spirit-mind-fog | Spirit | 62 | 53.2% [36.7, 69.1] (n = 62) | 30.6% [17.4, 48.0] (n = 62) |
| spirit-phantom-ward | Spirit | 47 | 70.2% [50.9, 84.3] (n = 47) | 20.0% [8.8, 39.4] (n = 45) |
| spirit-spirit-silence | Spirit | 76 | 52.6% [37.6, 67.2] (n = 76) | 27.8% [16.2, 43.4] (n = 72) |
| time-snare | universal | 185 | 62.7% [52.9, 71.6] (n = 185) | 17.5% [11.2, 26.2] (n = 183) |
| undead-deathless | Undead | 74 | 64.9% [48.8, 78.2] (n = 74) | 13.5% [5.9, 28.0] (n = 74) |
| undead-grave-chill | Undead | 82 | 63.4% [48.2, 76.4] (n = 82) | 24.4% [13.8, 39.3] (n = 82) |
| undead-raise-the-fallen | Undead | 79 | 69.6% [54.6, 81.3] (n = 79) | 12.7% [5.8, 25.4] (n = 79) |
| war-horn | universal | 222 | 58.1% [49.1, 66.6] (n = 222) | 15.8% [10.3, 23.3] (n = 222) |
| weakening-curse | universal | 186 | 62.9% [52.9, 71.9] (n = 186) | 19.4% [12.8, 28.2] (n = 186) |
| winters-grasp | universal | 545 | 67.0% [61.4, 72.1] (n = 545) | 18.0% [14.0, 22.8] (n = 545) |

## Self-play: v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16245 |
| Duels per set | 3: 1081 (27.0%); 4: 1593 (39.8%); 5: 1326 (33.2%) |
| Seat 1 wins the set | 50.0% [49.6, 50.5] (n = 4000) |
| Seat 1 wins a duel | 50.0% [49.8, 50.3] (n = 16245) |
| Initial marker holder wins the set | 50.4% [49.9, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.7% [50.4, 50.9] (n = 16245) |
| Tie-breaks | FINAL_SPEED: 745 (4.6%); NONE: 15284 (94.1%); PRIORITY_MARKER: 216 (1.3%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3010 | 2573 | 53.7% [51.0, 56.3] (n = 2573) |
| Celestial | 15756 | 4606 | 3716 | 49.5% [47.3, 51.6] (n = 3716) |
| Demon | 8428 | 2488 | 1971 | 46.9% [43.9, 49.9] (n = 1971) |
| Dragon | 16482 | 6068 | 4950 | 55.1% [53.2, 56.9] (n = 4950) |
| Knight | 15800 | 5046 | 4134 | 52.6% [50.7, 54.6] (n = 4134) |
| Mage | 7682 | 2348 | 1835 | 44.9% [41.8, 48.0] (n = 1835) |
| Mech | 7944 | 2850 | 2223 | 48.9% [46.0, 51.7] (n = 2223) |
| Ninja | 8206 | 2902 | 2398 | 45.5% [42.7, 48.4] (n = 2398) |
| Pirate | 7680 | 2564 | 2131 | 48.2% [45.3, 51.1] (n = 2131) |
| Samurai | 8100 | 2952 | 2286 | 46.4% [43.6, 49.1] (n = 2286) |
| Spirit | 7998 | 2626 | 2187 | 48.1% [45.1, 51.0] (n = 2187) |
| Undead | 7694 | 2540 | 2086 | 50.9% [48.0, 53.8] (n = 2086) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 674 | 17.5% [14.0, 21.7] (n = 674) |
| 2+1+1+1 | 1206 | 28.3% [25.1, 31.6] (n = 1206) |
| 2+2+1 | 1566 | 50.8% [47.7, 53.9] (n = 1566) |
| 3+1+1 | 770 | 49.1% [44.5, 53.7] (n = 770) |
| 3+2 | 2792 | 61.6% [59.6, 63.6] (n = 2792) |
| 4+1 | 916 | 63.2% [59.0, 67.2] (n = 916) |
| 5 | 76 | 90.8% [78.2, 96.4] (n = 76) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 3642 |
| partnership qualifies | 2186 |
| two factions with two fighters, not partners | 2172 |

| Deck archetype | Set win rate |
|---|---|
| duo | 73.2% [70.4, 75.8] (n = 1604) |
| pair-duo | 52.0% [49.0, 54.8] (n = 1638) |
| quad | 38.3% [35.4, 41.3] (n = 1610) |
| random | 24.7% [22.2, 27.4] (n = 1594) |
| ready | 62.0% [59.0, 65.0] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32490 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 11661 | 35.9% | 11267 | 321 | 73 | 50.9% [49.8, 51.9] (n = 11661) |
| tier II | 11564 | 35.6% | 11168 | 396 | 0 | 61.1% [60.1, 62.1] (n = 11564) |
| tier III | 287 | 0.9% | 283 | 4 | 0 | 76.7% [69.8, 82.3] (n = 287) |
| partnership | 8209 | 25.3% | 7926 | 280 | 3 | 63.8% [62.5, 65.1] (n = 8209) |
| pair same-faction | 5585 | 17.2% | 5398 | 187 | 0 | 63.3% [61.8, 64.8] (n = 5585) |
| pair cross-faction | 7860 | 24.2% | 7603 | 239 | 18 | 56.2% [55.0, 57.5] (n = 7860) |
| chain 1-faction | 1470 | 4.5% | 1420 | 50 | 0 | 75.2% [72.2, 77.9] (n = 1470) |
| chain 2-faction | 138 | 0.4% | 136 | 2 | 0 | 73.2% [62.2, 81.9] (n = 138) |
| chain 3-faction | 164 | 0.5% | 157 | 7 | 0 | 61.6% [51.7, 70.6] (n = 164) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 13445 / 1772 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 300 (16.9%); pair same-faction: 1470 (83.0%) |
| Most selected synergies | dragon-roost-ii (2018), dragon-roost-i (1957), knight-guard-i (1724), celestial-host-i (1609), knight-guard-ii (1211), beast-wild-pack-ii (1034), celestial-host-ii (1022), ninja-pack-ii (953) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6162 (19.0%); 1: 11655 (35.9%); 2: 8736 (26.9%); 3: 5937 (18.3%) |
| Duel win rate with 0 synergies | 29.2% [27.9, 30.7] (n = 6162) |
| Duel win rate with 1 synergies | 43.5% [42.5, 44.5] (n = 11655) |
| Duel win rate with 2 synergies | 62.6% [61.4, 63.9] (n = 8736) |
| Duel win rate with 3 synergies | 65.7% [64.1, 67.2] (n = 5937) |
| Applied effects on a fighter | mean 2.91, sd 1.49 |
| Own sources with an applied effect | mean 2.23, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 26.8% [26.2, 27.4] (n = 26328) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 31; magic card: 50; own ability: 31; own magic: 50 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 550 (3.4%); no counter: 5931 (36.5%); one side's counter bonus applied: 9764 (60.1%) |
| The sole counter bonus wins the duel | 77.9% [76.7, 79.0] (n = 9764) |
| Counter cycle | normal: 15789 (97.2%); reversed: 456 (2.8%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 49.2% [48.8, 49.6] (n = 32490) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 15992) |
| Own magic decided the duel | 21.0% [20.3, 21.8] (n = 15942) |
| Suppressed committed magic | armor-shatter: 6; dual-momentum: 4; equal-footing: 10; hex-of-weakness: 2; mirror-curse: 4; time-snare: 4; weakening-curse: 4; winters-grasp: 33 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 536 | 53.2% [47.3, 58.9] (n = 536) |
| awakening | 560 | 41.8% [36.4, 47.4] (n = 560) |
| battle-hymn | 546 | 45.6% [39.9, 51.4] (n = 546) |
| beast-feral-rage | 4 | 100.0% [51.0, 100.0] (n = 4) |
| beast-pack-call | 2 | 100.0% [34.2, 100.0] (n = 2) |
| beast-savage-bite | 2 | 100.0% [34.2, 100.0] (n = 2) |
| berserker-draught | 506 | 54.0% [48.1, 59.7] (n = 506) |
| celestial-divine-blessing | 2 | 100.0% [34.2, 100.0] (n = 2) |
| celestial-purify | 2 | 0.0% [0.0, 65.8] (n = 2) |
| demon-blood-pact | 2 | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dragon-dragonfire | 6 | 66.7% [20.8, 93.9] (n = 6) |
| dragon-dragonscale | 4 | 50.0% [9.4, 90.6] (n = 4) |
| dragon-tyrants-roar | 2 | 100.0% [34.2, 100.0] (n = 2) |
| dual-momentum | 2102 | 59.0% [56.3, 61.6] (n = 2102) |
| equal-footing | 540 | 42.4% [36.9, 48.1] (n = 540) |
| eye-of-calm | 524 | 33.8% [28.4, 39.6] (n = 524) |
| flame-blade | 508 | 54.9% [49.1, 60.6] (n = 508) |
| focus | 560 | 48.2% [42.7, 53.8] (n = 560) |
| hex-of-weakness | 530 | 51.9% [46.0, 57.8] (n = 530) |
| iron-fortress | 544 | 56.3% [50.5, 61.8] (n = 544) |
| knight-aegis | 6 | 33.3% [6.1, 79.2] (n = 6) |
| knight-hold-the-line | 2 | 100.0% [34.2, 100.0] (n = 2) |
| knight-rally-banner | 8 | 100.0% [67.6, 100.0] (n = 8) |
| lightning-dash | 558 | 55.9% [50.3, 61.4] (n = 558) |
| mage-arcane-surge | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mage-counterspell | 6 | 100.0% [61.0, 100.0] (n = 6) |
| mech-adaptive-shift | 10 | 60.0% [23.1, 88.2] (n = 10) |
| mech-countermeasure | 10 | 100.0% [72.2, 100.0] (n = 10) |
| mirror-curse | 510 | 39.6% [34.1, 45.4] (n = 510) |
| ninja-assassins-mark | 6 | 66.7% [20.8, 93.9] (n = 6) |
| ninja-shadow-feint | 10 | 60.0% [23.1, 88.2] (n = 10) |
| ninja-smoke-screen | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-broadside | 2 | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | 4 | 100.0% [51.0, 100.0] (n = 4) |
| pirate-victory-rum | 2 | 0.0% [0.0, 65.8] (n = 2) |
| provoke | 532 | 36.1% [30.7, 41.8] (n = 532) |
| rebound | 522 | 42.0% [36.4, 47.7] (n = 522) |
| reckless-charge | 552 | 39.9% [34.4, 45.5] (n = 552) |
| samurai-focused-strike | 2 | 100.0% [34.2, 100.0] (n = 2) |
| samurai-perfect-parry | 4 | 100.0% [51.0, 100.0] (n = 4) |
| samurai-unwavering-blade | 2 | 100.0% [34.2, 100.0] (n = 2) |
| second-wind | 576 | 56.4% [50.8, 61.8] (n = 576) |
| silencing-seal | 582 | 39.2% [33.8, 44.8] (n = 582) |
| siphon | 488 | 54.9% [48.9, 60.8] (n = 488) |
| spell-shield | 544 | 40.6% [35.1, 46.3] (n = 544) |
| spirit-mind-fog | 6 | 50.0% [16.1, 83.9] (n = 6) |
| spirit-phantom-ward | 4 | 100.0% [51.0, 100.0] (n = 4) |
| spirit-spirit-silence | 2 | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | 482 | 54.1% [48.0, 60.2] (n = 482) |
| undead-deathless | 6 | 100.0% [61.0, 100.0] (n = 6) |
| undead-grave-chill | 8 | 62.5% [25.8, 88.9] (n = 8) |
| undead-raise-the-fallen | 4 | 75.0% [36.5, 94.0] (n = 4) |
| war-horn | 528 | 46.2% [40.5, 52.1] (n = 528) |
| weakening-curse | 446 | 55.2% [48.8, 61.4] (n = 446) |
| winters-grasp | 2074 | 54.5% [51.8, 57.1] (n = 2074) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 424 (2.6%); chaotic-battlefield: 478 (2.9%); cherry-blossom-court: 458 (2.8%); dimensional-rift: 410 (2.5%); dragons-peak: 472 (2.9%); even-ground: 439 (2.7%); fateful-clash: 467 (2.9%); fortress-ruins: 463 (2.9%); gamblers-moon: 476 (2.9%); hailstorm: 450 (2.8%); heavens-gate: 480 (3.0%); heavy-fog: 392 (2.4%); infernal-eclipse: 477 (2.9%); inverted-realm: 458 (2.8%); knights-kingdom: 468 (2.9%); lantern-festival: 505 (3.1%); ley-line-convergence: 473 (2.9%); meteor-shower: 468 (2.9%); mountain-pass: 432 (2.7%); null-field: 442 (2.7%); quicksand: 461 (2.8%); restless-graveyard: 443 (2.7%); sacred-ground: 480 (3.0%); scorching-sun: 403 (2.5%); scrap-foundry: 463 (2.9%); severed-bonds: 429 (2.6%); silent-sanctum: 421 (2.6%); smugglers-cove: 444 (2.7%); starlit-night: 448 (2.8%); tailwind: 457 (2.8%); titans-forge: 448 (2.8%); underdogs-arena: 402 (2.5%); untamed-wilds: 418 (2.6%); war-drums: 421 (2.6%); wild-surge: 482 (3.0%); wind-festival: 493 (3.0%) |
| Chosen by the previous loser | blood-moon: 320; chaotic-battlefield: 344; cherry-blossom-court: 338; dimensional-rift: 314; dragons-peak: 338; even-ground: 333; fateful-clash: 349; fortress-ruins: 345; gamblers-moon: 344; hailstorm: 328; heavens-gate: 352; heavy-fog: 286; infernal-eclipse: 371; inverted-realm: 370; knights-kingdom: 360; lantern-festival: 385; ley-line-convergence: 379; meteor-shower: 350; mountain-pass: 314; null-field: 328; quicksand: 355; restless-graveyard: 333; sacred-ground: 372; scorching-sun: 309; scrap-foundry: 349; severed-bonds: 319; silent-sanctum: 329; smugglers-cove: 316; starlit-night: 348; tailwind: 335; titans-forge: 356; underdogs-arena: 310; untamed-wilds: 292; war-drums: 331; wild-surge: 380; wind-festival: 363 |
| The chooser wins the duel | 47.9% [46.7, 49.1] (n = 12245) |
| The winner of duel 1 wins the set | 68.0% [66.0, 69.9] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.19, sd 0.86; max 10 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 47.1% [45.0, 49.1] (n = 4176) | 51.1% [48.0, 54.1] (n = 2170) | mean 4.98, sd 3.88 | 12.5% [10.4, 15.0] (n = 1674) |
| high-risk | 49.2% [46.4, 52.0] (n = 2093) | 53.1% [49.3, 56.9] (n = 1101) | mean 6.12, sd 5.15 | 9.2% [6.7, 12.4] (n = 806) |
| special-mechanic | 48.5% [46.2, 50.7] (n = 3374) | 54.4% [51.1, 57.6] (n = 1775) | mean 4.80, sd 3.67 | 9.2% [7.2, 11.7] (n = 1370) |
| universal-stat | 47.5% [44.9, 50.1] (n = 2602) | 50.9% [47.1, 54.6] (n = 1297) | mean 4.99, sd 3.84 | 41.7% [37.4, 46.3] (n = 980) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 424 | 320 | 49.4% [41.8, 57.0] (n = 320) | 53.8% [43.5, 63.7] (n = 173) | – | 58 |
| heavy-fog | universal-stat | 392 | 286 | 46.9% [39.2, 54.7] (n = 286) | 43.9% [32.0, 56.5] (n = 114) | – | 45 |
| knights-kingdom | faction | 468 | 360 | 49.2% [42.1, 56.2] (n = 360) | 53.4% [43.2, 63.4] (n = 176) | 83.5% [71.3, 91.1] (n = 103) | 54 |
| wind-festival | faction | 493 | 363 | 42.4% [35.6, 49.6] (n = 363) | 51.6% [42.0, 61.1] (n = 188) | 75.9% [57.7, 87.9] (n = 58) | 47 |
| chaotic-battlefield | special-mechanic | 478 | 344 | 46.5% [39.4, 53.8] (n = 344) | 54.0% [44.5, 63.2] (n = 202) | – | 45 |
| hailstorm | universal-stat | 450 | 328 | 48.2% [40.8, 55.6] (n = 328) | 50.9% [40.3, 61.4] (n = 163) | – | 46 |
| tailwind | universal-stat | 457 | 335 | 41.8% [34.7, 49.2] (n = 335) | 51.6% [40.9, 62.2] (n = 157) | – | 49 |
| fortress-ruins | universal-stat | 463 | 345 | 53.0% [45.6, 60.3] (n = 345) | 47.7% [38.4, 57.1] (n = 193) | – | 52 |
| scorching-sun | universal-stat | 403 | 309 | 43.0% [35.8, 50.6] (n = 309) | 54.8% [44.0, 65.1] (n = 157) | – | 53 |
| starlit-night | universal-stat | 448 | 348 | 46.0% [38.8, 53.3] (n = 348) | 52.2% [41.6, 62.6] (n = 159) | – | 52 |
| war-drums | universal-stat | 421 | 331 | 51.1% [43.6, 58.4] (n = 331) | 50.8% [40.9, 60.7] (n = 181) | – | 53 |
| smugglers-cove | faction | 444 | 316 | 45.6% [38.3, 53.1] (n = 316) | 55.3% [45.4, 64.9] (n = 188) | 79.6% [60.0, 91.0] (n = 49) | 51 |
| ley-line-convergence | faction | 473 | 379 | 52.8% [45.7, 59.7] (n = 379) | 40.5% [31.3, 50.4] (n = 200) | 76.3% [58.5, 88.0] (n = 59) | 51 |
| cherry-blossom-court | faction | 458 | 338 | 50.0% [42.8, 57.2] (n = 338) | 54.7% [44.6, 64.5] (n = 179) | 80.0% [60.3, 91.3] (n = 45) | 47 |
| infernal-eclipse | faction | 477 | 371 | 47.4% [40.6, 54.4] (n = 371) | 49.5% [39.6, 59.4] (n = 190) | 74.5% [56.1, 87.0] (n = 55) | 50 |
| restless-graveyard | faction | 443 | 333 | 45.9% [38.8, 53.2] (n = 333) | 57.5% [47.5, 66.9] (n = 174) | 58.7% [39.0, 76.0] (n = 46) | 48 |
| untamed-wilds | faction | 418 | 292 | 46.2% [38.5, 54.1] (n = 292) | 53.4% [42.6, 63.9] (n = 148) | 70.0% [54.6, 81.9] (n = 80) | 50 |
| heavens-gate | faction | 480 | 352 | 41.2% [34.5, 48.2] (n = 352) | 43.2% [34.3, 52.6] (n = 213) | 71.6% [57.7, 82.3] (n = 95) | 51 |
| scrap-foundry | faction | 463 | 349 | 49.9% [42.6, 57.1] (n = 349) | 56.5% [45.8, 66.7] (n = 161) | 73.8% [57.1, 85.7] (n = 65) | 47 |
| dragons-peak | faction | 472 | 338 | 46.7% [39.4, 54.2] (n = 338) | 51.2% [40.7, 61.6] (n = 168) | 80.3% [69.2, 88.1] (n = 132) | 51 |
| lantern-festival | faction | 505 | 385 | 46.8% [40.1, 53.5] (n = 385) | 49.7% [39.8, 59.6] (n = 185) | 81.3% [64.6, 91.2] (n = 64) | 50 |
| inverted-realm | special-mechanic | 458 | 370 | 47.0% [40.2, 54.0] (n = 370) | 54.2% [44.8, 63.4] (n = 212) | – | 48 |
| silent-sanctum | special-mechanic | 421 | 329 | 47.4% [40.2, 54.8] (n = 329) | 54.0% [43.4, 64.3] (n = 161) | – | 47 |
| null-field | special-mechanic | 442 | 328 | 44.2% [37.1, 51.6] (n = 328) | 53.8% [44.2, 63.1] (n = 199) | – | 47 |
| severed-bonds | special-mechanic | 429 | 319 | 50.2% [42.8, 57.5] (n = 319) | 58.3% [47.6, 68.2] (n = 163) | – | 44 |
| even-ground | special-mechanic | 439 | 333 | 49.5% [42.3, 56.8] (n = 333) | 54.3% [44.5, 63.6] (n = 188) | – | 44 |
| quicksand | special-mechanic | 461 | 355 | 43.9% [37.1, 51.0] (n = 355) | 58.4% [47.9, 68.2] (n = 166) | – | 56 |
| sacred-ground | special-mechanic | 480 | 372 | 48.7% [41.8, 55.6] (n = 372) | 58.5% [48.3, 68.0] (n = 176) | – | 48 |
| underdogs-arena | special-mechanic | 402 | 310 | 56.1% [48.4, 63.6] (n = 310) | 46.9% [36.4, 57.8] (n = 147) | – | 54 |
| mountain-pass | special-mechanic | 432 | 314 | 52.2% [44.5, 59.8] (n = 314) | 50.3% [39.7, 60.9] (n = 161) | – | 50 |
| wild-surge | high-risk | 482 | 380 | 56.1% [49.5, 62.4] (n = 380) | 56.3% [47.4, 64.9] (n = 197) | – | 56 |
| titans-forge | high-risk | 448 | 356 | 47.5% [40.5, 54.5] (n = 356) | 50.0% [40.1, 59.9] (n = 176) | – | 76 |
| fateful-clash | high-risk | 467 | 349 | 51.3% [44.2, 58.3] (n = 349) | 50.6% [40.4, 60.7] (n = 174) | – | 51 |
| dimensional-rift | high-risk | 410 | 314 | 44.9% [38.0, 52.1] (n = 314) | 56.3% [46.4, 65.7] (n = 167) | – | 46 |
| meteor-shower | high-risk | 468 | 350 | 45.7% [39.0, 52.6] (n = 350) | 47.1% [38.4, 56.0] (n = 191) | – | 43 |
| gamblers-moon | high-risk | 476 | 344 | 48.5% [42.3, 54.9] (n = 344) | 58.2% [50.3, 65.6] (n = 196) | – | 54 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.29, sd 5.11; max 76 |
| Loser's power | mean 32.16, sd 4.29 |
| Margin | mean 5.12, sd 4.09; max 41 |
| Final power quantiles (10/25/50/75/90%) | 29 / 31 / 34 / 38 / 41 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 50.7% [50.4, 51.0] (n = 26535) |
| strength MODERATE | 46.9% [45.5, 48.3] (n = 5628) |
| strength STRONG | 43.8% [36.9, 50.9] (n = 313) |
| strength EXCEPTIONAL | 57.1% [28.6, 81.6] (n = 14) |
| stat total 16 | 57.1% [28.6, 81.6] (n = 14) |
| stat total 17 | 24.1% [9.5, 49.0] (n = 29) |
| stat total 18 | 45.8% [38.4, 53.3] (n = 284) |
| stat total 19 | 44.7% [42.5, 46.9] (n = 2750) |
| stat total 20 | 49.0% [46.8, 51.3] (n = 2878) |
| stat total 21 | 51.2% [50.8, 51.7] (n = 23367) |
| stat total 22 | 46.9% [44.8, 49.1] (n = 3168) |
| submitted stance ATTACK | 49.5% [48.7, 50.3] (n = 14522) |
| submitted stance DEFENSE | 55.2% [54.1, 56.3] (n = 10486) |
| submitted stance SPEED | 43.7% [42.3, 45.1] (n = 7482) |
| Own ability decisive (all fighters) | 8.8% [8.4, 9.2] (n = 32459) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| dragon_elder_wyrm | Dragon | STRONG | 17 | 10 | 2 | 100.0% [34.2, 100.0] (n = 2) | 80.0% [37.5, 96.4] (n = 10) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| mage_storm_caller | Mage | STRONG | 18 | 26 | 12 | 100.0% [75.8, 100.0] (n = 12) | 57.7% [33.1, 79.0] (n = 26) | 100.0% [75.8, 100.0] (n = 12) | 66.7% [30.0, 90.3] (n = 12) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 4 | 2 | 100.0% [34.2, 100.0] (n = 2) | 50.0% [50.0, 50.0] (n = 4) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 2 | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 100.0% [20.7, 100.0] (n = 1) | 50.0% [49.9, 50.1] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 100.0% [20.7, 100.0] (n = 1) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 38 | 23 | 78.3% [50.7, 92.6] (n = 23) | 57.9% [37.3, 76.0] (n = 38) | 100.0% [85.7, 100.0] (n = 23) | 47.8% [24.8, 71.8] (n = 23) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 6 | 4 | 75.0% [36.5, 94.0] (n = 4) | 83.3% [47.6, 96.5] (n = 6) | 100.0% [51.0, 100.0] (n = 4) | 25.0% [6.0, 63.5] (n = 4) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 112 | 32 | 75.0% [50.5, 89.8] (n = 32) | 48.2% [36.1, 60.6] (n = 112) | 90.6% [70.4, 97.5] (n = 32) | 25.0% [10.2, 49.5] (n = 32) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 122 | 67 | 70.1% [54.4, 82.2] (n = 67) | 56.6% [44.4, 68.0] (n = 122) | 94.0% [80.7, 98.3] (n = 67) | 37.3% [24.0, 52.9] (n = 67) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 1104 | 959 | 67.7% [63.5, 71.6] (n = 959) | 61.5% [57.8, 65.1] (n = 1104) | 94.4% [91.8, 96.1] (n = 959) | 13.5% [10.8, 16.7] (n = 959) | high |
| beast_woolly_mammoth | Beast | STRONG | 18 | 16 | 6 | 66.7% [20.8, 93.9] (n = 6) | 50.0% [21.5, 78.5] (n = 16) | 66.7% [20.8, 93.9] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 370 | 354 | 66.1% [59.0, 72.6] (n = 354) | 46.8% [39.8, 53.8] (n = 370) | 87.6% [81.9, 91.6] (n = 354) | 18.9% [14.0, 25.1] (n = 354) | high |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 122 | 88 | 65.9% [52.3, 77.3] (n = 88) | 53.3% [41.4, 64.8] (n = 122) | 37.5% [24.7, 52.4] (n = 88) | 18.2% [9.7, 31.5] (n = 88) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 444 | 260 | 65.8% [57.6, 73.1] (n = 260) | 56.3% [50.0, 62.4] (n = 444) | 98.1% [94.3, 99.4] (n = 260) | 17.6% [12.1, 24.9] (n = 250) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 398 | 398 | 63.8% [57.2, 69.9] (n = 398) | 50.8% [44.4, 57.1] (n = 398) | 93.5% [89.1, 96.1] (n = 398) | 18.3% [13.8, 23.9] (n = 398) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 102 | 38 | 63.2% [41.2, 80.8] (n = 38) | 53.9% [41.1, 66.2] (n = 102) | 97.4% [86.3, 99.5] (n = 38) | 23.7% [10.5, 45.1] (n = 38) |  |
| beast_cave_bear | Beast | WEAK | 21 | 392 | 390 | 60.8% [54.0, 67.2] (n = 390) | 56.1% [49.5, 62.6] (n = 392) | 95.6% [91.9, 97.7] (n = 390) | 16.2% [11.7, 21.9] (n = 390) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 414 | 191 | 60.7% [51.1, 69.6] (n = 191) | 63.3% [56.8, 69.3] (n = 414) | 53.9% [44.2, 63.3] (n = 191) | 20.9% [14.3, 29.6] (n = 191) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1092 | 1092 | 60.2% [56.3, 64.0] (n = 1092) | 60.6% [56.8, 64.3] (n = 1092) | 40.5% [36.3, 44.8] (n = 1092) | 9.9% [7.7, 12.6] (n = 1092) | high |
| dragon_blood_drake | Dragon | MODERATE | 19 | 106 | 60 | 60.0% [42.9, 75.0] (n = 60) | 58.5% [45.3, 70.5] (n = 106) | 100.0% [94.0, 100.0] (n = 60) | 8.3% [2.8, 22.4] (n = 60) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 42 | 25 | 60.0% [35.9, 80.1] (n = 25) | 59.5% [39.2, 77.1] (n = 42) | 96.0% [80.9, 99.3] (n = 25) | 28.0% [12.3, 52.0] (n = 25) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 22 | 10 | 60.0% [23.1, 88.2] (n = 10) | 63.6% [35.4, 84.8] (n = 22) | 100.0% [72.2, 100.0] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |  |
| undead_ghoul | Undead | MODERATE | 19 | 106 | 70 | 60.0% [44.3, 73.9] (n = 70) | 44.3% [32.4, 57.0] (n = 106) | 100.0% [94.8, 100.0] (n = 70) | 35.7% [22.5, 51.5] (n = 70) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 344 | 341 | 59.8% [52.4, 66.8] (n = 341) | 51.2% [44.0, 58.3] (n = 344) | 52.5% [45.0, 59.9] (n = 341) | 15.2% [10.7, 21.3] (n = 341) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 444 | 197 | 59.4% [49.9, 68.2] (n = 197) | 57.4% [51.2, 63.4] (n = 444) | 51.3% [41.6, 60.9] (n = 197) | 18.3% [12.2, 26.4] (n = 197) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1048 | 935 | 59.3% [54.9, 63.4] (n = 935) | 62.5% [58.7, 66.2] (n = 1048) | 18.3% [15.2, 21.9] (n = 935) | 6.5% [4.7, 9.0] (n = 935) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 348 | 346 | 59.2% [52.0, 66.2] (n = 346) | 49.7% [42.7, 56.7] (n = 348) | 87.3% [81.5, 91.5] (n = 346) | 19.1% [13.9, 25.5] (n = 346) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 402 | 365 | 58.9% [51.8, 65.6] (n = 365) | 49.3% [42.8, 55.8] (n = 402) | 43.3% [36.5, 50.3] (n = 365) | 9.6% [6.3, 14.2] (n = 365) |  |
| mage_star_sage | Mage | MODERATE | 20 | 216 | 148 | 58.8% [48.2, 68.6] (n = 148) | 52.3% [43.5, 60.9] (n = 216) | 48.0% [37.1, 59.0] (n = 148) | 11.5% [6.1, 20.6] (n = 148) |  |
| undead_bone_archer | Undead | WEAK | 21 | 306 | 271 | 57.9% [49.7, 65.7] (n = 271) | 48.7% [41.3, 56.2] (n = 306) | 37.6% [29.9, 46.0] (n = 271) | 14.4% [9.5, 21.2] (n = 271) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1092 | 974 | 57.9% [53.7, 62.0] (n = 974) | 56.0% [52.3, 59.8] (n = 1092) | 32.4% [28.7, 36.5] (n = 974) | 10.8% [8.4, 13.7] (n = 974) |  |
| mech_steam_golem | Mech | WEAK | 21 | 370 | 370 | 57.8% [50.8, 64.5] (n = 370) | 55.4% [48.5, 62.1] (n = 370) | 7.6% [4.6, 12.3] (n = 370) | 1.6% [0.6, 4.7] (n = 370) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1094 | 983 | 57.8% [53.6, 61.9] (n = 983) | 59.0% [55.2, 62.8] (n = 1094) | 18.7% [15.5, 22.4] (n = 983) | 5.2% [3.6, 7.5] (n = 983) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 114 | 47 | 57.4% [38.7, 74.3] (n = 47) | 52.6% [40.1, 64.8] (n = 114) | 74.5% [54.4, 87.7] (n = 47) | 12.8% [4.9, 29.3] (n = 47) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 114 | 49 | 57.1% [38.5, 74.0] (n = 49) | 55.3% [42.5, 67.3] (n = 114) | 42.9% [25.9, 61.7] (n = 49) | 8.2% [2.3, 25.4] (n = 49) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 146 | 79 | 57.0% [42.1, 70.7] (n = 79) | 58.2% [47.0, 68.6] (n = 146) | 0.0% [0.0, 4.6] (n = 79) | 0.0% [0.0, 4.6] (n = 79) |  |
| beast_wild_boar | Beast | WEAK | 21 | 374 | 370 | 56.8% [49.6, 63.6] (n = 370) | 51.1% [44.2, 57.9] (n = 374) | 13.2% [9.0, 19.1] (n = 370) | 7.8% [4.6, 12.9] (n = 370) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 188 | 111 | 56.8% [43.8, 68.8] (n = 111) | 49.5% [39.6, 59.3] (n = 188) | 78.4% [65.9, 87.2] (n = 111) | 15.3% [8.2, 26.8] (n = 111) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 160 | 104 | 56.7% [43.5, 69.0] (n = 104) | 50.6% [40.0, 61.2] (n = 160) | 98.1% [89.9, 99.7] (n = 104) | 17.3% [9.4, 29.7] (n = 104) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 406 | 373 | 56.3% [49.3, 63.0] (n = 373) | 51.2% [44.7, 57.8] (n = 406) | 43.4% [36.4, 50.7] (n = 373) | 13.4% [9.4, 18.7] (n = 373) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 124 | 64 | 56.3% [39.9, 71.3] (n = 64) | 62.9% [50.9, 73.5] (n = 124) | 100.0% [94.3, 100.0] (n = 64) | 23.4% [12.6, 39.4] (n = 64) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 108 | 47 | 55.3% [36.6, 72.6] (n = 47) | 36.1% [24.9, 49.1] (n = 108) | 46.8% [29.2, 65.3] (n = 47) | 21.3% [9.5, 41.1] (n = 47) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 34 | 11 | 54.5% [21.3, 84.2] (n = 11) | 41.2% [22.6, 62.7] (n = 34) | 100.0% [74.1, 100.0] (n = 11) | 36.4% [10.8, 73.0] (n = 11) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 120 | 72 | 54.2% [39.3, 68.3] (n = 72) | 44.2% [32.8, 56.2] (n = 120) | 58.3% [42.4, 72.7] (n = 72) | 18.1% [8.9, 33.1] (n = 72) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 404 | 377 | 54.1% [47.2, 60.8] (n = 377) | 40.8% [34.7, 47.3] (n = 404) | 37.4% [30.8, 44.5] (n = 377) | 17.8% [13.0, 23.8] (n = 377) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 400 | 364 | 53.8% [46.6, 60.9] (n = 364) | 49.5% [42.8, 56.2] (n = 400) | 87.9% [82.4, 91.9] (n = 364) | 21.4% [16.2, 27.8] (n = 364) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1026 | 902 | 53.7% [49.3, 58.0] (n = 902) | 57.6% [53.6, 61.5] (n = 1026) | 20.2% [16.7, 24.2] (n = 902) | 4.3% [2.8, 6.5] (n = 902) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 102 | 60 | 53.3% [36.8, 69.2] (n = 60) | 48.0% [35.6, 60.8] (n = 102) | 100.0% [94.0, 100.0] (n = 60) | 21.7% [10.8, 38.6] (n = 60) |  |
| knight_iron_charger | Knight | WEAK | 21 | 356 | 347 | 53.0% [45.9, 60.0] (n = 347) | 49.4% [42.5, 56.4] (n = 356) | 7.5% [4.4, 12.4] (n = 347) | 0.3% [0.1, 1.6] (n = 347) |  |
| beast_silverback | Beast | MODERATE | 20 | 218 | 153 | 52.9% [42.0, 63.6] (n = 153) | 49.1% [40.0, 58.2] (n = 218) | 32.7% [23.5, 43.4] (n = 153) | 9.8% [5.0, 18.3] (n = 153) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 34 | 17 | 52.9% [25.1, 79.0] (n = 17) | 41.2% [22.6, 62.7] (n = 34) | 11.8% [2.1, 45.0] (n = 17) | 11.8% [2.1, 45.0] (n = 17) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 392 | 390 | 52.8% [46.1, 59.5] (n = 390) | 45.9% [39.5, 52.5] (n = 392) | 35.9% [29.5, 42.9] (n = 390) | 5.1% [2.9, 9.0] (n = 390) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 158 | 67 | 52.2% [36.6, 67.4] (n = 67) | 50.6% [40.4, 60.8] (n = 158) | 97.0% [84.9, 99.5] (n = 67) | 29.9% [17.2, 46.5] (n = 67) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 44 | 23 | 52.2% [27.7, 75.6] (n = 23) | 50.0% [31.5, 68.5] (n = 44) | 43.5% [21.3, 68.7] (n = 23) | 21.7% [7.5, 48.6] (n = 23) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 208 | 150 | 52.0% [40.9, 62.9] (n = 150) | 43.8% [34.9, 53.0] (n = 208) | 44.7% [34.5, 55.3] (n = 150) | 24.0% [16.1, 34.3] (n = 150) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 326 | 297 | 51.9% [44.0, 59.6] (n = 297) | 47.9% [40.5, 55.3] (n = 326) | 20.5% [14.8, 27.7] (n = 297) | 2.7% [1.1, 6.4] (n = 297) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 70 | 62 | 51.6% [34.8, 68.0] (n = 62) | 47.1% [31.9, 62.9] (n = 70) | 29.0% [16.1, 46.6] (n = 62) | 0.0% [0.0, 5.8] (n = 62) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 342 | 342 | 51.2% [43.9, 58.4] (n = 342) | 48.5% [41.5, 55.7] (n = 342) | 41.5% [34.4, 49.1] (n = 342) | 11.5% [7.5, 17.1] (n = 340) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 382 | 344 | 51.2% [43.9, 58.4] (n = 344) | 47.4% [40.5, 54.3] (n = 382) | 96.5% [92.6, 98.4] (n = 344) | 8.4% [5.3, 13.1] (n = 344) |  |
| mech_gear_scout | Mech | WEAK | 21 | 340 | 303 | 51.2% [43.3, 59.0] (n = 303) | 50.0% [43.0, 57.0] (n = 340) | 94.7% [89.9, 97.3] (n = 303) | 12.2% [8.1, 18.1] (n = 303) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 366 | 349 | 51.0% [43.8, 58.1] (n = 349) | 47.8% [40.9, 54.8] (n = 366) | 26.6% [20.7, 33.6] (n = 349) | 5.7% [3.2, 10.1] (n = 349) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 374 | 197 | 50.8% [41.3, 60.1] (n = 197) | 50.0% [43.2, 56.8] (n = 374) | 31.5% [23.1, 41.3] (n = 197) | 4.4% [1.7, 10.9] (n = 180) |  |
| undead_grave_digger | Undead | WEAK | 21 | 350 | 326 | 50.6% [43.2, 58.0] (n = 326) | 50.6% [43.6, 57.5] (n = 350) | 41.4% [34.2, 49.0] (n = 326) | 14.7% [10.2, 20.7] (n = 326) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 362 | 320 | 50.3% [42.9, 57.7] (n = 320) | 50.6% [43.6, 57.5] (n = 362) | 96.3% [92.1, 98.3] (n = 320) | 15.6% [11.0, 21.6] (n = 320) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 356 | 334 | 50.3% [43.1, 57.5] (n = 334) | 44.4% [37.6, 51.4] (n = 356) | 45.5% [38.1, 53.1] (n = 334) | 8.1% [5.0, 12.8] (n = 334) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 40 | 12 | 50.0% [18.8, 81.2] (n = 12) | 55.0% [35.2, 73.4] (n = 40) | 100.0% [75.8, 100.0] (n = 12) | 50.0% [18.8, 81.2] (n = 12) |  |
| knight_banner_bearer | Knight | STRONG | 17 | 8 | 4 | 50.0% [9.4, 90.6] (n = 4) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 84 | 36 | 50.0% [29.0, 71.0] (n = 36) | 44.0% [30.6, 58.4] (n = 84) | 33.3% [16.3, 56.3] (n = 36) | 5.6% [1.0, 25.8] (n = 36) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 364 | 254 | 49.6% [41.5, 57.7] (n = 254) | 47.5% [40.7, 54.5] (n = 364) | 48.8% [40.2, 57.5] (n = 254) | 8.3% [4.8, 13.9] (n = 254) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 508 | 508 | 49.0% [43.1, 54.9] (n = 508) | 44.9% [39.2, 50.7] (n = 508) | 15.4% [11.4, 20.3] (n = 508) | 2.4% [1.1, 5.1] (n = 508) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 404 | 378 | 48.9% [42.2, 55.8] (n = 378) | 44.8% [38.4, 51.4] (n = 404) | 87.0% [81.3, 91.2] (n = 378) | 16.4% [12.0, 22.0] (n = 378) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 502 | 502 | 48.8% [42.9, 54.8] (n = 502) | 48.8% [42.9, 54.8] (n = 502) | 19.1% [14.7, 24.5] (n = 502) | 1.0% [0.3, 3.0] (n = 502) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 118 | 76 | 48.7% [34.6, 63.0] (n = 76) | 44.1% [32.5, 56.3] (n = 118) | 94.7% [82.7, 98.5] (n = 76) | 22.4% [13.1, 35.6] (n = 76) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 428 | 396 | 48.5% [41.8, 55.2] (n = 396) | 52.1% [45.7, 58.4] (n = 428) | 34.8% [28.7, 41.5] (n = 396) | 10.1% [6.7, 14.9] (n = 396) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 382 | 355 | 48.5% [41.3, 55.6] (n = 355) | 51.0% [44.3, 57.7] (n = 382) | 22.3% [16.8, 28.8] (n = 355) | 7.9% [4.8, 12.7] (n = 355) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 112 | 60 | 48.3% [32.2, 64.8] (n = 60) | 50.9% [38.7, 63.0] (n = 112) | 100.0% [94.0, 100.0] (n = 60) | 18.3% [9.0, 33.7] (n = 60) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 116 | 58 | 48.3% [32.4, 64.5] (n = 58) | 46.6% [34.7, 58.8] (n = 116) | 65.5% [47.5, 80.0] (n = 58) | 13.8% [5.9, 29.0] (n = 58) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 548 | 546 | 48.2% [42.4, 53.9] (n = 546) | 44.9% [39.3, 50.6] (n = 548) | 24.2% [19.5, 29.6] (n = 546) | 1.1% [0.4, 3.2] (n = 546) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 370 | 340 | 47.9% [40.7, 55.2] (n = 340) | 41.6% [34.9, 48.7] (n = 370) | 24.7% [18.8, 31.7] (n = 340) | 9.4% [5.9, 14.6] (n = 340) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 104 | 40 | 47.5% [29.6, 66.1] (n = 40) | 55.8% [43.1, 67.7] (n = 104) | 40.0% [21.8, 61.5] (n = 40) | 20.0% [8.0, 41.8] (n = 40) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 226 | 177 | 47.5% [37.6, 57.6] (n = 177) | 52.7% [43.7, 61.4] (n = 226) | 4.5% [1.8, 11.1] (n = 177) | 0.0% [0.0, 2.1] (n = 177) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 376 | 347 | 47.3% [40.1, 54.5] (n = 347) | 44.4% [37.8, 51.2] (n = 376) | 24.2% [18.6, 30.9] (n = 347) | 6.1% [3.5, 10.3] (n = 347) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 410 | 318 | 47.2% [40.0, 54.5] (n = 318) | 47.3% [41.1, 53.6] (n = 410) | 51.9% [44.4, 59.3] (n = 318) | 10.7% [7.0, 16.0] (n = 318) |  |
| mech_logic_core | Mech | MODERATE | 20 | 208 | 102 | 46.1% [33.5, 59.2] (n = 102) | 45.7% [36.6, 55.0] (n = 208) | 55.9% [42.2, 68.7] (n = 102) | 13.7% [6.9, 25.4] (n = 102) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 102 | 61 | 45.9% [29.9, 62.8] (n = 61) | 44.1% [31.5, 57.6] (n = 102) | 16.4% [7.2, 33.1] (n = 61) | 1.6% [0.3, 8.6] (n = 61) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 362 | 340 | 45.9% [38.7, 53.3] (n = 340) | 45.6% [38.9, 52.5] (n = 362) | 17.9% [13.0, 24.3] (n = 340) | 4.4% [2.2, 8.5] (n = 340) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 354 | 354 | 45.8% [38.8, 52.9] (n = 354) | 50.0% [43.1, 56.9] (n = 354) | 34.5% [27.9, 41.7] (n = 354) | 7.6% [4.6, 12.5] (n = 354) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 246 | 186 | 45.7% [36.3, 55.4] (n = 186) | 46.7% [38.5, 55.2] (n = 246) | 29.0% [20.7, 39.0] (n = 186) | 8.6% [4.4, 16.1] (n = 186) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 602 | 602 | 45.7% [40.4, 51.0] (n = 602) | 48.7% [43.4, 54.0] (n = 602) | 0.0% [0.0, 0.6] (n = 602) | 0.0% [0.0, 0.6] (n = 602) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 118 | 75 | 45.3% [30.6, 60.9] (n = 75) | 40.7% [29.3, 53.2] (n = 118) | 94.7% [82.5, 98.5] (n = 75) | 14.7% [6.8, 28.8] (n = 75) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 508 | 506 | 45.3% [39.4, 51.2] (n = 506) | 47.4% [41.7, 53.3] (n = 508) | 0.0% [0.0, 0.8] (n = 506) | 0.0% [0.0, 0.8] (n = 506) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1050 | 946 | 45.1% [40.8, 49.5] (n = 946) | 52.6% [48.7, 56.4] (n = 1050) | 66.2% [61.8, 70.3] (n = 946) | 13.3% [10.7, 16.5] (n = 946) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 504 | 504 | 44.6% [38.9, 50.5] (n = 504) | 47.6% [42.0, 53.3] (n = 504) | 0.0% [0.0, 0.8] (n = 504) | 0.0% [0.0, 0.8] (n = 504) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 94 | 36 | 44.4% [26.2, 64.3] (n = 36) | 37.2% [25.5, 50.7] (n = 94) | 36.1% [18.1, 59.2] (n = 36) | 2.8% [0.5, 14.0] (n = 36) |  |
| undead_grave_warden | Undead | STRONG | 18 | 24 | 9 | 44.4% [13.5, 80.3] (n = 9) | 58.3% [31.9, 80.7] (n = 24) | 88.9% [54.6, 98.2] (n = 9) | 22.2% [4.1, 65.7] (n = 9) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1030 | 928 | 44.2% [39.9, 48.5] (n = 928) | 52.5% [48.6, 56.4] (n = 1030) | 11.5% [8.9, 14.8] (n = 928) | 4.6% [3.1, 6.9] (n = 928) |  |
| beast_den_mother | Beast | MODERATE | 20 | 210 | 151 | 43.7% [33.5, 54.5] (n = 151) | 42.9% [34.1, 52.1] (n = 210) | 35.1% [25.3, 46.4] (n = 151) | 10.1% [5.1, 18.8] (n = 149) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 388 | 366 | 43.2% [36.6, 50.0] (n = 366) | 46.1% [39.7, 52.7] (n = 388) | 41.0% [34.0, 48.4] (n = 366) | 5.7% [3.3, 9.9] (n = 366) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 110 | 61 | 42.6% [27.4, 59.4] (n = 61) | 56.4% [43.7, 68.2] (n = 110) | 34.4% [20.4, 51.8] (n = 61) | 9.8% [3.8, 23.4] (n = 61) |  |
| undead_restless_shade | Undead | WEAK | 21 | 360 | 331 | 42.6% [35.4, 50.1] (n = 331) | 46.1% [39.1, 53.3] (n = 360) | 83.7% [77.3, 88.5] (n = 331) | 13.0% [8.8, 18.8] (n = 331) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1120 | 997 | 41.9% [37.9, 46.0] (n = 997) | 55.3% [51.6, 58.9] (n = 1120) | 4.2% [2.8, 6.3] (n = 997) | 1.0% [0.4, 2.2] (n = 997) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 406 | 406 | 41.9% [35.4, 48.6] (n = 406) | 43.3% [37.0, 49.9] (n = 406) | 3.9% [2.0, 7.6] (n = 406) | 0.7% [0.2, 2.8] (n = 406) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 96 | 43 | 41.9% [23.9, 62.3] (n = 43) | 46.9% [33.6, 60.6] (n = 96) | 37.2% [20.3, 58.0] (n = 43) | 14.0% [4.9, 34.0] (n = 43) |  |
| mech_signal_relay | Mech | WEAK | 21 | 396 | 273 | 41.8% [34.1, 49.8] (n = 273) | 44.9% [38.4, 51.7] (n = 396) | 32.2% [25.1, 40.4] (n = 273) | 9.9% [6.0, 15.8] (n = 273) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 42 | 12 | 41.7% [15.2, 74.1] (n = 12) | 50.0% [31.6, 68.4] (n = 42) | 75.0% [39.3, 93.3] (n = 12) | 33.3% [10.2, 68.8] (n = 12) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 390 | 234 | 41.5% [33.3, 50.1] (n = 234) | 46.9% [40.5, 53.5] (n = 390) | 35.5% [27.5, 44.4] (n = 234) | 8.1% [4.5, 14.2] (n = 234) |  |
| mage_ley_walker | Mage | WEAK | 21 | 360 | 328 | 40.9% [33.6, 48.5] (n = 328) | 46.7% [39.8, 53.7] (n = 360) | 8.5% [5.2, 13.8] (n = 328) | 2.4% [1.0, 6.1] (n = 328) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 106 | 37 | 40.5% [22.9, 61.0] (n = 37) | 53.8% [41.7, 65.4] (n = 106) | 91.9% [73.8, 97.9] (n = 37) | 0.0% [0.0, 9.4] (n = 37) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 100 | 42 | 40.5% [23.1, 60.6] (n = 42) | 51.0% [38.2, 63.7] (n = 100) | 97.6% [87.5, 99.6] (n = 42) | 26.2% [12.8, 46.3] (n = 42) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 30 | 5 | 40.0% [7.8, 84.0] (n = 5) | 33.3% [15.2, 58.3] (n = 30) | 100.0% [56.6, 100.0] (n = 5) | 40.0% [7.8, 84.0] (n = 5) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 106 | 53 | 39.6% [24.1, 57.5] (n = 53) | 42.5% [30.4, 55.4] (n = 106) | 41.5% [25.1, 60.1] (n = 53) | 0.0% [0.0, 6.8] (n = 53) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 96 | 91 | 39.6% [27.1, 53.5] (n = 91) | 46.9% [34.2, 60.0] (n = 96) | 93.4% [82.3, 97.7] (n = 91) | 7.7% [3.0, 18.5] (n = 91) |  |
| mech_power_converter | Mech | MODERATE | 19 | 66 | 38 | 39.5% [21.3, 61.1] (n = 38) | 43.9% [28.7, 60.4] (n = 66) | 100.0% [90.8, 100.0] (n = 38) | 15.8% [6.0, 35.4] (n = 38) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 200 | 142 | 39.4% [29.0, 51.0] (n = 142) | 40.0% [31.3, 49.4] (n = 200) | 34.5% [24.6, 46.0] (n = 142) | 5.6% [2.2, 13.6] (n = 142) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 94 | 33 | 39.4% [21.3, 60.9] (n = 33) | 42.6% [30.0, 56.1] (n = 94) | 12.1% [3.4, 35.3] (n = 33) | 6.1% [1.1, 27.7] (n = 33) |  |
| demon_night_terror | Demon | MODERATE | 19 | 130 | 61 | 39.3% [25.4, 55.3] (n = 61) | 40.8% [30.4, 52.0] (n = 130) | 32.8% [19.3, 49.8] (n = 61) | 8.2% [2.7, 22.1] (n = 61) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 232 | 122 | 38.5% [27.5, 50.9] (n = 122) | 41.4% [33.2, 50.1] (n = 232) | 34.4% [24.1, 46.5] (n = 122) | 9.8% [4.7, 19.3] (n = 122) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 352 | 248 | 38.3% [30.5, 46.8] (n = 248) | 41.2% [34.4, 48.3] (n = 352) | 19.0% [12.9, 26.9] (n = 248) | 4.8% [2.3, 9.8] (n = 248) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 140 | 56 | 37.5% [22.3, 55.6] (n = 56) | 38.6% [28.5, 49.8] (n = 140) | 0.0% [0.0, 6.4] (n = 56) | 0.0% [0.0, 6.4] (n = 56) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 116 | 72 | 37.5% [23.8, 53.5] (n = 72) | 37.9% [26.7, 50.6] (n = 116) | 86.1% [71.4, 93.9] (n = 72) | 37.5% [24.1, 53.2] (n = 72) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1042 | 906 | 37.3% [33.1, 41.7] (n = 906) | 55.8% [51.8, 59.7] (n = 1042) | 18.8% [15.4, 22.6] (n = 906) | 6.2% [4.3, 8.7] (n = 906) | low |
| pirate_storm_captain | Pirate | MODERATE | 20 | 174 | 116 | 37.1% [26.4, 49.2] (n = 116) | 39.7% [30.5, 49.6] (n = 174) | 29.3% [19.2, 41.9] (n = 116) | 3.4% [1.1, 10.2] (n = 116) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 112 | 46 | 37.0% [21.3, 56.0] (n = 46) | 34.8% [24.0, 47.5] (n = 112) | 82.6% [64.7, 92.5] (n = 46) | 4.3% [1.2, 14.5] (n = 46) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 110 | 49 | 36.7% [21.3, 55.5] (n = 49) | 58.2% [45.3, 70.1] (n = 110) | 95.9% [80.1, 99.3] (n = 49) | 14.3% [6.1, 30.0] (n = 49) |  |
| mage_battle_mage | Mage | WEAK | 21 | 348 | 323 | 36.2% [29.6, 43.5] (n = 323) | 42.8% [36.1, 49.8] (n = 348) | 16.1% [11.2, 22.6] (n = 323) | 2.5% [1.0, 6.2] (n = 323) | low |
| undead_wraith | Undead | MODERATE | 19 | 124 | 47 | 36.2% [20.6, 55.4] (n = 47) | 31.5% [21.5, 43.4] (n = 124) | 55.3% [36.7, 72.6] (n = 47) | 17.0% [6.9, 36.3] (n = 47) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 112 | 64 | 35.9% [22.0, 52.8] (n = 64) | 46.4% [34.2, 59.1] (n = 112) | 95.3% [83.5, 98.8] (n = 64) | 17.2% [8.1, 33.0] (n = 64) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 82 | 39 | 35.9% [18.7, 57.7] (n = 39) | 42.7% [29.0, 57.6] (n = 82) | 59.0% [38.6, 76.6] (n = 39) | 15.4% [5.4, 36.8] (n = 39) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 212 | 118 | 35.6% [24.7, 48.2] (n = 118) | 35.4% [27.1, 44.6] (n = 212) | 0.0% [0.0, 3.2] (n = 118) | 0.0% [0.0, 3.2] (n = 118) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 384 | 353 | 34.8% [28.4, 41.9] (n = 353) | 42.7% [36.4, 49.3] (n = 384) | 4.5% [2.3, 8.7] (n = 353) | 0.6% [0.1, 3.1] (n = 353) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 116 | 41 | 34.1% [17.8, 55.5] (n = 41) | 43.1% [31.2, 55.9] (n = 116) | 0.0% [0.0, 8.6] (n = 41) | 0.0% [0.0, 8.6] (n = 41) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 32 | 12 | 33.3% [9.7, 70.0] (n = 12) | 43.8% [23.1, 66.8] (n = 32) | 33.3% [9.7, 70.0] (n = 12) | 16.7% [3.0, 56.4] (n = 12) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 8 | 6 | 33.3% [6.1, 79.2] (n = 6) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 22 | 15 | 33.3% [11.4, 66.1] (n = 15) | 45.5% [21.3, 72.0] (n = 22) | 53.3% [23.5, 80.9] (n = 15) | 13.3% [2.4, 49.0] (n = 15) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 18 | 3 | 33.3% [5.0, 82.7] (n = 3) | 22.2% [6.3, 54.7] (n = 18) | 100.0% [43.9, 100.0] (n = 3) | 33.3% [5.0, 82.7] (n = 3) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 392 | 364 | 33.2% [27.0, 40.1] (n = 364) | 41.3% [34.9, 48.0] (n = 392) | 9.9% [6.4, 15.1] (n = 364) | 3.3% [1.5, 7.0] (n = 364) | low |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 116 | 70 | 32.9% [19.9, 49.0] (n = 70) | 49.1% [37.0, 61.3] (n = 116) | 58.6% [42.4, 73.1] (n = 70) | 8.6% [3.0, 22.4] (n = 70) |  |
| undead_revenant | Undead | MODERATE | 19 | 108 | 44 | 31.8% [16.9, 51.7] (n = 44) | 38.9% [27.4, 51.7] (n = 108) | 25.0% [12.0, 45.0] (n = 44) | 11.4% [3.8, 29.2] (n = 44) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 104 | 41 | 29.3% [14.7, 49.8] (n = 41) | 30.8% [20.1, 44.0] (n = 104) | 34.1% [17.8, 55.5] (n = 41) | 7.3% [1.9, 24.0] (n = 41) |  |
| mage_alchemist | Mage | STRONG | 18 | 24 | 7 | 28.6% [5.3, 73.9] (n = 7) | 54.2% [29.5, 77.0] (n = 24) | 100.0% [64.6, 100.0] (n = 7) | 28.6% [5.3, 73.9] (n = 7) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 16 | 7 | 28.6% [5.3, 73.9] (n = 7) | 56.3% [27.4, 81.4] (n = 16) | 57.1% [18.5, 88.7] (n = 7) | 0.0% [0.0, 35.4] (n = 7) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 100 | 51 | 27.5% [14.4, 46.0] (n = 51) | 36.0% [24.4, 49.6] (n = 100) | 49.0% [31.3, 67.0] (n = 51) | 5.9% [2.0, 15.8] (n = 51) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 28 | 11 | 27.3% [7.1, 64.7] (n = 11) | 32.1% [14.5, 57.0] (n = 28) | 63.6% [27.0, 89.2] (n = 11) | 9.1% [1.5, 39.2] (n = 11) |  |
| undead_banshee | Undead | STRONG | 18 | 36 | 11 | 27.3% [7.3, 64.1] (n = 11) | 36.1% [18.7, 58.2] (n = 36) | 100.0% [74.1, 100.0] (n = 11) | 18.2% [3.4, 58.7] (n = 11) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 200 | 123 | 25.2% [16.0, 37.3] (n = 123) | 40.0% [31.2, 49.5] (n = 200) | 89.4% [79.7, 94.8] (n = 123) | 13.0% [6.7, 23.7] (n = 123) | low |
| mech_assimilator | Mech | STRONG | 18 | 16 | 4 | 25.0% [6.0, 63.5] (n = 4) | 43.8% [18.6, 72.6] (n = 16) | 50.0% [9.4, 90.6] (n = 4) | 25.0% [6.0, 63.5] (n = 4) |  |
| mech_siege_frame | Mech | STRONG | 18 | 32 | 16 | 25.0% [7.1, 59.1] (n = 16) | 37.5% [18.5, 61.4] (n = 32) | 37.5% [13.7, 69.4] (n = 16) | 0.0% [0.0, 19.4] (n = 16) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 20 | 8 | 25.0% [4.6, 69.9] (n = 8) | 30.0% [10.8, 60.3] (n = 20) | 100.0% [67.6, 100.0] (n = 8) | 0.0% [0.0, 32.4] (n = 8) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 40 | 17 | 23.5% [6.8, 56.4] (n = 17) | 42.5% [24.2, 63.1] (n = 40) | 82.4% [51.4, 95.4] (n = 17) | 0.0% [0.0, 18.4] (n = 17) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 126 | 52 | 21.2% [10.3, 38.5] (n = 52) | 38.9% [28.1, 50.9] (n = 126) | 100.0% [93.1, 100.0] (n = 52) | 9.6% [3.2, 25.3] (n = 52) |  |
| demon_soul_taker | Demon | STRONG | 18 | 38 | 5 | 20.0% [3.4, 64.1] (n = 5) | 36.8% [19.9, 57.8] (n = 38) | 80.0% [35.9, 96.6] (n = 5) | 0.0% [0.0, 43.4] (n = 5) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 120 | 44 | 18.2% [8.0, 36.2] (n = 44) | 39.2% [28.5, 51.0] (n = 120) | 100.0% [92.0, 100.0] (n = 44) | 6.8% [1.8, 23.0] (n = 44) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 88 | 36 | 16.7% [5.9, 39.1] (n = 36) | 34.1% [22.1, 48.5] (n = 88) | 16.7% [6.4, 36.9] (n = 36) | 8.3% [2.2, 26.8] (n = 36) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 128 | 47 | 8.5% [2.4, 26.3] (n = 47) | 28.9% [19.3, 40.8] (n = 128) | 95.7% [79.4, 99.2] (n = 47) | 0.0% [0.0, 7.6] (n = 47) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 122 | 44 | 4.5% [0.8, 21.8] (n = 44) | 29.5% [20.0, 41.2] (n = 122) | 0.0% [0.0, 8.0] (n = 44) | 0.0% [0.0, 8.0] (n = 44) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 8 | 2 | 0.0% [0.0, 65.8] (n = 2) | 50.0% [15.0, 85.0] (n = 8) | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 22 | 6 | 0.0% [0.0, 39.0] (n = 6) | 45.5% [21.3, 72.0] (n = 22) | 100.0% [61.0, 100.0] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 8 | 2 | 0.0% [0.0, 65.8] (n = 2) | 25.0% [4.6, 69.9] (n = 8) | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |  |
| mage_chronomancer | Mage | STRONG | 17 | 8 | 3 | 0.0% [0.0, 56.1] (n = 3) | 25.0% [4.6, 69.9] (n = 8) | 100.0% [43.9, 100.0] (n = 3) | 0.0% [0.0, 56.1] (n = 3) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 12 | 7 | 0.0% [0.0, 35.4] (n = 7) | 25.0% [7.0, 59.6] (n = 12) | 85.7% [46.2, 97.7] (n = 7) | 0.0% [0.0, 35.4] (n = 7) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 6 | 4 | 0.0% [0.0, 49.0] (n = 4) | 0.0% [0.0, 39.0] (n = 6) | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 2 | 1 | 0.0% [0.0, 79.3] (n = 1) | 0.0% [0.0, 65.8] (n = 2) | 100.0% [20.7, 100.0] (n = 1) | 0.0% [0.0, 79.3] (n = 1) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 536 | 53.2% [47.3, 58.9] (n = 536) | 23.7% [19.2, 28.9] (n = 536) |
| awakening | universal | 560 | 41.8% [36.4, 47.4] (n = 560) | 12.1% [8.9, 16.4] (n = 560) |
| battle-hymn | universal | 546 | 45.6% [39.9, 51.4] (n = 546) | 11.0% [7.9, 15.0] (n = 546) |
| beast-feral-rage | Beast | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| beast-pack-call | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| beast-savage-bite | Beast | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| berserker-draught | universal | 506 | 54.0% [48.1, 59.7] (n = 506) | 16.8% [12.8, 21.7] (n = 506) |
| celestial-divine-blessing | Celestial | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| celestial-purify | Celestial | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| demon-blood-pact | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| demon-hex-of-ruin | Demon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| dragon-dragonfire | Dragon | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| dragon-dragonscale | Dragon | 4 | 50.0% [9.4, 90.6] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| dragon-tyrants-roar | Dragon | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| dual-momentum | universal | 2102 | 59.0% [56.3, 61.6] (n = 2102) | 26.5% [24.1, 29.1] (n = 2102) |
| equal-footing | universal | 540 | 42.4% [36.9, 48.1] (n = 540) | 18.3% [14.3, 23.1] (n = 540) |
| eye-of-calm | universal | 524 | 33.8% [28.4, 39.6] (n = 524) | 15.0% [11.2, 19.8] (n = 488) |
| flame-blade | universal | 508 | 54.9% [49.1, 60.6] (n = 508) | 29.7% [24.6, 35.5] (n = 508) |
| focus | universal | 560 | 48.2% [42.7, 53.8] (n = 560) | 18.4% [14.5, 23.1] (n = 560) |
| hex-of-weakness | universal | 530 | 51.9% [46.0, 57.8] (n = 530) | 18.5% [14.5, 23.3] (n = 530) |
| iron-fortress | universal | 544 | 56.3% [50.5, 61.8] (n = 544) | 28.9% [23.9, 34.3] (n = 544) |
| knight-aegis | Knight | 6 | 33.3% [6.1, 79.2] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| knight-hold-the-line | Knight | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| knight-rally-banner | Knight | 8 | 100.0% [67.6, 100.0] (n = 8) | 12.5% [2.5, 44.4] (n = 8) |
| lightning-dash | universal | 558 | 55.9% [50.3, 61.4] (n = 558) | 26.9% [22.2, 32.2] (n = 558) |
| mage-arcane-surge | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| mage-counterspell | Mage | 6 | 100.0% [61.0, 100.0] (n = 6) | 66.7% [20.8, 93.9] (n = 6) |
| mech-adaptive-shift | Mech | 10 | 60.0% [23.1, 88.2] (n = 10) | 50.0% [19.1, 80.9] (n = 10) |
| mech-countermeasure | Mech | 10 | 100.0% [72.2, 100.0] (n = 10) | 0.0% [0.0, 27.8] (n = 10) |
| mirror-curse | universal | 510 | 39.6% [34.1, 45.4] (n = 510) | 15.7% [11.9, 20.3] (n = 510) |
| ninja-assassins-mark | Ninja | 6 | 66.7% [20.8, 93.9] (n = 6) | 0.0% [0.0, 39.0] (n = 6) |
| ninja-shadow-feint | Ninja | 10 | 60.0% [23.1, 88.2] (n = 10) | 40.0% [11.8, 76.9] (n = 10) |
| ninja-smoke-screen | Ninja | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| pirate-broadside | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| pirate-plunder | Pirate | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| pirate-victory-rum | Pirate | 2 | 0.0% [0.0, 65.8] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| provoke | universal | 532 | 36.1% [30.7, 41.8] (n = 532) | 24.1% [19.4, 29.4] (n = 532) |
| rebound | universal | 522 | 42.0% [36.4, 47.7] (n = 522) | 16.1% [12.2, 20.9] (n = 522) |
| reckless-charge | universal | 552 | 39.9% [34.4, 45.5] (n = 552) | 24.8% [20.2, 30.1] (n = 552) |
| samurai-focused-strike | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| samurai-perfect-parry | Samurai | 4 | 100.0% [51.0, 100.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| samurai-unwavering-blade | Samurai | 2 | 100.0% [34.2, 100.0] (n = 2) | 0.0% [0.0, 65.8] (n = 2) |
| second-wind | universal | 576 | 56.4% [50.8, 61.8] (n = 576) | 27.3% [22.6, 32.5] (n = 576) |
| silencing-seal | universal | 582 | 39.2% [33.8, 44.8] (n = 582) | 6.5% [4.3, 9.7] (n = 570) |
| siphon | universal | 488 | 54.9% [48.9, 60.8] (n = 488) | 22.1% [17.4, 27.7] (n = 488) |
| spell-shield | universal | 544 | 40.6% [35.1, 46.3] (n = 544) | 10.5% [7.4, 14.6] (n = 544) |
| spirit-mind-fog | Spirit | 6 | 50.0% [16.1, 83.9] (n = 6) | 50.0% [16.1, 83.9] (n = 6) |
| spirit-phantom-ward | Spirit | 4 | 100.0% [51.0, 100.0] (n = 4) | 50.0% [9.4, 90.6] (n = 4) |
| spirit-spirit-silence | Spirit | 2 | 100.0% [34.2, 100.0] (n = 2) | 100.0% [34.2, 100.0] (n = 2) |
| time-snare | universal | 482 | 54.1% [48.0, 60.2] (n = 482) | 23.9% [19.1, 29.4] (n = 482) |
| undead-deathless | Undead | 6 | 100.0% [61.0, 100.0] (n = 6) | 33.3% [6.1, 79.2] (n = 6) |
| undead-grave-chill | Undead | 8 | 62.5% [25.8, 88.9] (n = 8) | 25.0% [8.9, 53.2] (n = 8) |
| undead-raise-the-fallen | Undead | 4 | 75.0% [36.5, 94.0] (n = 4) | 0.0% [0.0, 49.0] (n = 4) |
| war-horn | universal | 528 | 46.2% [40.5, 52.1] (n = 528) | 11.6% [8.3, 15.8] (n = 528) |
| weakening-curse | universal | 446 | 55.2% [48.8, 61.4] (n = 446) | 27.3% [22.0, 33.2] (n = 444) |
| winters-grasp | universal | 2074 | 54.5% [51.8, 57.1] (n = 2074) | 24.5% [22.1, 27.1] (n = 2074) |

## Self-play: v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 4000 / 16075 |
| Duels per set | 3: 1185 (29.6%); 4: 1555 (38.9%); 5: 1260 (31.5%) |
| Seat 1 wins the set | 49.8% [49.3, 50.3] (n = 4000) |
| Seat 1 wins a duel | 49.9% [49.7, 50.1] (n = 16075) |
| Initial marker holder wins the set | 50.3% [49.8, 50.8] (n = 4000) |
| Marker holder wins a duel | 50.7% [50.5, 51.0] (n = 16075) |
| Tie-breaks | FINAL_SPEED: 838 (5.2%); NONE: 15001 (93.3%); PRIORITY_MARKER: 236 (1.5%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 8230 | 3136 | 2532 | 56.2% [53.5, 58.9] (n = 2532) |
| Celestial | 15756 | 4840 | 3865 | 45.7% [43.7, 47.8] (n = 3865) |
| Demon | 8428 | 2500 | 2015 | 46.8% [43.8, 49.9] (n = 2015) |
| Dragon | 16482 | 5862 | 4705 | 52.7% [50.9, 54.5] (n = 4705) |
| Knight | 15800 | 4924 | 3986 | 57.5% [55.4, 59.6] (n = 3986) |
| Mage | 7682 | 2316 | 1825 | 42.7% [39.6, 45.9] (n = 1825) |
| Mech | 7944 | 2836 | 2317 | 45.3% [42.6, 48.1] (n = 2317) |
| Ninja | 8206 | 2962 | 2364 | 46.3% [43.5, 49.1] (n = 2364) |
| Pirate | 7680 | 2574 | 2074 | 51.0% [48.2, 53.7] (n = 2074) |
| Samurai | 8100 | 2882 | 2317 | 46.6% [43.7, 49.4] (n = 2317) |
| Spirit | 7998 | 2650 | 2140 | 52.1% [49.3, 54.8] (n = 2140) |
| Undead | 7694 | 2518 | 2010 | 49.5% [46.3, 52.6] (n = 2010) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 94 | 8.5% [3.4, 19.6] (n = 94) |
| 2+1+1+1 | 674 | 18.7% [15.1, 22.9] (n = 674) |
| 2+2+1 | 666 | 26.9% [22.6, 31.6] (n = 666) |
| 3+1+1 | 520 | 31.3% [26.4, 36.8] (n = 520) |
| 3+2 | 2216 | 53.3% [50.9, 55.7] (n = 2216) |
| 4+1 | 1750 | 44.3% [41.5, 47.2] (n = 1750) |
| 5 | 2080 | 75.3% [73.1, 77.5] (n = 2080) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 5118 |
| partnership qualifies | 1880 |
| two factions with two fighters, not partners | 1002 |

| Deck archetype | Set win rate |
|---|---|
| duo | 67.5% [64.6, 70.2] (n = 1604) |
| pair-duo | 60.6% [57.7, 63.4] (n = 1638) |
| quad | 40.4% [37.5, 43.4] (n = 1610) |
| random | 25.2% [22.6, 27.9] (n = 1594) |
| ready | 56.2% [53.1, 59.2] (n = 1554) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 32150 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 6142 | 19.1% | 6038 | 60 | 44 | 39.6% [38.1, 41.1] (n = 6142) |
| tier II | 14721 | 45.8% | 14541 | 180 | 0 | 51.7% [50.9, 52.5] (n = 14721) |
| tier III | 8334 | 25.9% | 8231 | 103 | 0 | 62.7% [61.4, 63.9] (n = 8334) |
| partnership | 7521 | 23.4% | 7430 | 89 | 2 | 54.3% [52.9, 55.7] (n = 7521) |
| pair same-faction | 8745 | 27.2% | 8688 | 44 | 13 | 50.1% [49.6, 50.7] (n = 8745) |
| pair cross-faction | 3388 | 10.5% | 3335 | 46 | 7 | 40.5% [38.5, 42.6] (n = 3388) |
| chain 1-faction | 9923 | 30.9% | 9775 | 148 | 0 | 58.8% [58.1, 59.6] (n = 9923) |
| chain 2-faction | 44 | 0.1% | 44 | 0 | 0 | 61.4% [41.4, 78.1] (n = 44) |
| chain 3-faction | 27 | 0.1% | 27 | 0 | 0 | 44.4% [23.4, 67.7] (n = 27) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 12133 / 9994 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 69 (0.7%); pair same-faction: 9923 (99.3%) |
| Most selected synergies | dragon-roost-ii (2446), celestial-host-ii (2090), knight-guard-ii (2013), dragonflight (1573), heavenly-chorus (1267), wing-and-claw (1267), dragon-roost-iii (1215), beast-wild-pack-ii (1190) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 1331 (4.1%); 1: 8434 (26.2%); 2: 16744 (52.1%); 3: 5641 (17.5%) |
| Duel win rate with 0 synergies | 20.4% [17.9, 23.2] (n = 1331) |
| Duel win rate with 1 synergies | 43.6% [42.7, 44.5] (n = 8434) |
| Duel win rate with 2 synergies | 54.2% [53.5, 54.8] (n = 16744) |
| Duel win rate with 3 synergies | 54.2% [52.5, 55.8] (n = 5641) |
| Applied effects on a fighter | mean 3.48, sd 1.63 |
| Own sources with an applied effect | mean 2.59, sd 1.13 |
| Own synergies decided the duel (winner flips without them) | 34.5% [34.0, 35.0] (n = 30819) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 95; magic card: 56; own ability: 95; own magic: 56 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 536 (3.3%); no counter: 6062 (37.7%); one side's counter bonus applied: 9477 (59.0%) |
| The sole counter bonus wins the duel | 78.8% [77.6, 79.8] (n = 9477) |
| Counter cycle | normal: 15638 (97.3%); reversed: 437 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 34.7% [34.3, 35.0] (n = 32150) |
| Side with magic wins | 50.0% [50.0, 50.0] (n = 11140) |
| Own magic decided the duel | 20.2% [19.4, 21.2] (n = 11084) |
| Suppressed committed magic | armor-shatter: 12; awakening: 14; battle-hymn: 8; beast-pack-call: 2; beast-savage-bite: 4; berserker-draught: 10; celestial-divine-blessing: 4; celestial-purify: 2; demon-hex-of-ruin: 2; dragon-dragonfire: 3; dragon-tyrants-roar: 5; dual-momentum: 64; equal-footing: 12; eye-of-calm: 10; flame-blade: 18; focus: 8; hex-of-weakness: 20; iron-fortress: 2; knight-aegis: 2; knight-hold-the-line: 2; knight-rally-banner: 1; lightning-dash: 12; mage-counterspell: 2; mage-transmutation: 2; mech-adaptive-shift: 2; mech-countermeasure: 2; mech-overclock: 4; mirror-curse: 5; pirate-broadside: 1; pirate-victory-rum: 6; provoke: 13; rebound: 4; reckless-charge: 5; samurai-perfect-parry: 2; samurai-unwavering-blade: 8; second-wind: 10; silencing-seal: 4; siphon: 2; spell-shield: 7; spirit-mind-fog: 2; spirit-spirit-silence: 2; time-snare: 12; undead-deathless: 1; undead-grave-chill: 2; undead-raise-the-fallen: 1; war-horn: 9; weakening-curse: 6; winters-grasp: 45 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 310 | 41.3% [34.1, 48.9] (n = 310) |
| awakening | 282 | 36.5% [29.4, 44.3] (n = 282) |
| battle-hymn | 253 | 43.1% [35.0, 51.5] (n = 253) |
| beast-feral-rage | 80 | 81.3% [66.9, 90.3] (n = 80) |
| beast-pack-call | 78 | 89.7% [76.4, 95.9] (n = 78) |
| beast-savage-bite | 59 | 74.6% [57.9, 86.2] (n = 59) |
| berserker-draught | 256 | 41.8% [34.0, 50.0] (n = 256) |
| celestial-divine-blessing | 79 | 67.1% [52.4, 79.1] (n = 79) |
| celestial-last-light | 54 | 68.5% [50.1, 82.5] (n = 54) |
| celestial-purify | 59 | 61.0% [44.0, 75.7] (n = 59) |
| demon-blood-pact | 62 | 75.8% [58.9, 87.3] (n = 62) |
| demon-damnation | 51 | 68.6% [50.2, 82.6] (n = 51) |
| demon-hex-of-ruin | 70 | 70.0% [54.8, 81.8] (n = 70) |
| dragon-dragonfire | 97 | 62.9% [49.3, 74.7] (n = 97) |
| dragon-dragonscale | 110 | 72.7% [60.1, 82.5] (n = 110) |
| dragon-tyrants-roar | 92 | 42.4% [29.8, 56.1] (n = 92) |
| dual-momentum | 1800 | 57.8% [55.0, 60.6] (n = 1800) |
| equal-footing | 291 | 31.3% [24.7, 38.7] (n = 291) |
| eye-of-calm | 273 | 24.2% [18.0, 31.6] (n = 273) |
| flame-blade | 283 | 51.2% [43.4, 59.0] (n = 283) |
| focus | 283 | 43.5% [35.9, 51.4] (n = 283) |
| hex-of-weakness | 265 | 37.4% [29.7, 45.8] (n = 265) |
| iron-fortress | 295 | 48.1% [40.4, 56.0] (n = 295) |
| knight-aegis | 58 | 70.7% [52.9, 83.8] (n = 58) |
| knight-hold-the-line | 41 | 90.2% [70.5, 97.3] (n = 41) |
| knight-rally-banner | 79 | 87.3% [74.6, 94.2] (n = 79) |
| lightning-dash | 276 | 46.0% [38.2, 54.1] (n = 276) |
| mage-arcane-surge | 63 | 92.1% [78.4, 97.4] (n = 63) |
| mage-counterspell | 71 | 78.9% [63.9, 88.7] (n = 71) |
| mage-transmutation | 53 | 49.1% [32.9, 65.5] (n = 53) |
| mech-adaptive-shift | 72 | 38.9% [24.9, 55.0] (n = 72) |
| mech-countermeasure | 86 | 76.7% [63.1, 86.4] (n = 86) |
| mech-overclock | 81 | 64.2% [49.4, 76.7] (n = 81) |
| mirror-curse | 228 | 35.5% [27.5, 44.4] (n = 228) |
| ninja-assassins-mark | 66 | 65.2% [48.5, 78.8] (n = 66) |
| ninja-shadow-feint | 76 | 56.6% [41.9, 70.2] (n = 76) |
| ninja-smoke-screen | 72 | 66.7% [50.4, 79.8] (n = 72) |
| pirate-broadside | 64 | 62.5% [45.9, 76.6] (n = 64) |
| pirate-plunder | 53 | 83.0% [67.1, 92.1] (n = 53) |
| pirate-victory-rum | 58 | 53.4% [36.7, 69.5] (n = 58) |
| provoke | 245 | 32.2% [24.8, 40.7] (n = 245) |
| rebound | 267 | 34.5% [27.4, 42.2] (n = 267) |
| reckless-charge | 259 | 39.8% [32.2, 47.8] (n = 259) |
| samurai-focused-strike | 73 | 54.8% [39.6, 69.1] (n = 73) |
| samurai-perfect-parry | 81 | 75.3% [60.7, 85.8] (n = 81) |
| samurai-unwavering-blade | 77 | 71.4% [56.7, 82.7] (n = 77) |
| second-wind | 290 | 50.3% [42.6, 58.1] (n = 290) |
| silencing-seal | 294 | 37.4% [30.2, 45.3] (n = 294) |
| siphon | 232 | 49.6% [41.0, 58.2] (n = 232) |
| spell-shield | 275 | 30.9% [24.1, 38.7] (n = 275) |
| spirit-mind-fog | 66 | 72.7% [55.8, 84.9] (n = 66) |
| spirit-phantom-ward | 58 | 79.3% [62.7, 89.8] (n = 58) |
| spirit-spirit-silence | 82 | 81.7% [67.7, 90.5] (n = 82) |
| time-snare | 231 | 39.0% [30.6, 48.0] (n = 231) |
| undead-deathless | 72 | 70.8% [56.1, 82.2] (n = 72) |
| undead-grave-chill | 72 | 70.8% [54.9, 82.9] (n = 72) |
| undead-raise-the-fallen | 62 | 64.5% [48.2, 78.1] (n = 62) |
| war-horn | 283 | 34.6% [27.4, 42.6] (n = 283) |
| weakening-curse | 220 | 45.5% [36.8, 54.3] (n = 220) |
| winters-grasp | 922 | 47.0% [43.0, 50.9] (n = 922) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 408 (2.5%); chaotic-battlefield: 500 (3.1%); cherry-blossom-court: 476 (3.0%); dimensional-rift: 424 (2.6%); dragons-peak: 490 (3.0%); even-ground: 450 (2.8%); fateful-clash: 458 (2.8%); fortress-ruins: 481 (3.0%); gamblers-moon: 463 (2.9%); hailstorm: 462 (2.9%); heavens-gate: 472 (2.9%); heavy-fog: 405 (2.5%); infernal-eclipse: 461 (2.9%); inverted-realm: 449 (2.8%); knights-kingdom: 475 (3.0%); lantern-festival: 462 (2.9%); ley-line-convergence: 451 (2.8%); meteor-shower: 477 (3.0%); mountain-pass: 442 (2.7%); null-field: 456 (2.8%); quicksand: 471 (2.9%); restless-graveyard: 437 (2.7%); sacred-ground: 494 (3.1%); scorching-sun: 417 (2.6%); scrap-foundry: 467 (2.9%); severed-bonds: 110 (0.7%); silent-sanctum: 416 (2.6%); smugglers-cove: 449 (2.8%); starlit-night: 394 (2.5%); tailwind: 505 (3.1%); titans-forge: 477 (3.0%); underdogs-arena: 413 (2.6%); untamed-wilds: 421 (2.6%); war-drums: 413 (2.6%); wild-surge: 527 (3.3%); wind-festival: 502 (3.1%) |
| Chosen by the previous loser | blood-moon: 304; chaotic-battlefield: 366; cherry-blossom-court: 356; dimensional-rift: 328; dragons-peak: 356; even-ground: 344; fateful-clash: 340; fortress-ruins: 363; gamblers-moon: 331; hailstorm: 340; heavens-gate: 344; heavy-fog: 299; infernal-eclipse: 355; inverted-realm: 361; knights-kingdom: 367; lantern-festival: 342; ley-line-convergence: 357; meteor-shower: 359; mountain-pass: 324; null-field: 342; quicksand: 365; restless-graveyard: 327; sacred-ground: 386; scorching-sun: 323; scrap-foundry: 353; silent-sanctum: 324; smugglers-cove: 321; starlit-night: 294; tailwind: 383; titans-forge: 385; underdogs-arena: 321; untamed-wilds: 295; war-drums: 323; wild-surge: 425; wind-festival: 372 |
| The chooser wins the duel | 47.4% [46.2, 48.6] (n = 12075) |
| The winner of duel 1 wins the set | 70.5% [68.5, 72.3] (n = 4000) |
| Counter bonus of a countering fighter | mean 4.26, sd 0.99; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 48.3% [46.2, 50.3] (n = 4145) | 48.6% [46.2, 51.0] (n = 3334) | mean 4.95, sd 4.02 | 18.8% [16.2, 21.7] (n = 1471) |
| high-risk | 47.3% [44.6, 50.0] (n = 2168) | 47.2% [44.1, 50.4] (n = 1723) | mean 6.39, sd 5.72 | 14.4% [11.2, 18.5] (n = 686) |
| special-mechanic | 47.8% [45.4, 50.2] (n = 3133) | 49.0% [46.3, 51.7] (n = 2601) | mean 4.93, sd 4.02 | 15.9% [13.2, 19.1] (n = 1162) |
| universal-stat | 45.6% [43.0, 48.2] (n = 2629) | 45.2% [42.4, 48.2] (n = 2146) | mean 5.13, sd 4.23 | 39.4% [35.0, 43.9] (n = 950) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 408 | 304 | 48.0% [40.4, 55.8] (n = 304) | 50.7% [42.8, 58.7] (n = 274) | – | 61 |
| heavy-fog | universal-stat | 405 | 299 | 37.5% [30.4, 45.1] (n = 299) | 52.1% [43.3, 60.8] (n = 236) | – | 56 |
| knights-kingdom | faction | 475 | 367 | 48.0% [41.0, 55.0] (n = 367) | 49.0% [41.0, 56.9] (n = 286) | 85.9% [73.6, 93.0] (n = 99) | 61 |
| wind-festival | faction | 502 | 372 | 50.3% [43.5, 57.0] (n = 372) | 50.0% [42.4, 57.6] (n = 306) | 76.0% [61.4, 86.3] (n = 75) | 55 |
| chaotic-battlefield | special-mechanic | 500 | 366 | 48.6% [41.7, 55.6] (n = 366) | 51.8% [44.2, 59.3] (n = 313) | – | 48 |
| hailstorm | universal-stat | 462 | 340 | 45.3% [38.2, 52.5] (n = 340) | 38.0% [30.4, 46.2] (n = 274) | – | 56 |
| tailwind | universal-stat | 505 | 383 | 48.3% [41.6, 55.1] (n = 383) | 46.9% [39.2, 54.7] (n = 303) | – | 62 |
| fortress-ruins | universal-stat | 481 | 363 | 44.4% [37.5, 51.4] (n = 363) | 45.3% [37.7, 53.2] (n = 298) | – | 70 |
| scorching-sun | universal-stat | 417 | 323 | 48.9% [41.6, 56.2] (n = 323) | 47.0% [38.7, 55.5] (n = 249) | – | 51 |
| starlit-night | universal-stat | 394 | 294 | 46.6% [38.8, 54.5] (n = 294) | 42.2% [34.0, 50.9] (n = 244) | – | 57 |
| war-drums | universal-stat | 413 | 323 | 45.2% [38.0, 52.6] (n = 323) | 40.3% [32.5, 48.6] (n = 268) | – | 58 |
| smugglers-cove | faction | 449 | 321 | 50.5% [43.0, 57.9] (n = 321) | 49.3% [41.4, 57.2] (n = 276) | 71.9% [54.6, 84.5] (n = 64) | 60 |
| ley-line-convergence | faction | 451 | 357 | 42.6% [35.7, 49.7] (n = 357) | 48.7% [40.6, 56.9] (n = 273) | 63.6% [43.8, 79.7] (n = 44) | 56 |
| cherry-blossom-court | faction | 476 | 356 | 45.2% [38.2, 52.4] (n = 356) | 41.3% [33.6, 49.4] (n = 286) | 68.3% [50.8, 81.9] (n = 60) | 58 |
| infernal-eclipse | faction | 461 | 355 | 52.4% [45.4, 59.3] (n = 355) | 44.4% [36.2, 53.0] (n = 259) | 92.6% [67.7, 98.7] (n = 27) | 56 |
| restless-graveyard | faction | 437 | 327 | 46.5% [39.3, 53.8] (n = 327) | 47.5% [39.3, 55.9] (n = 261) | 61.1% [39.5, 79.1] (n = 36) | 53 |
| untamed-wilds | faction | 421 | 295 | 44.7% [37.2, 52.5] (n = 295) | 47.0% [38.8, 55.3] (n = 264) | 81.7% [65.1, 91.4] (n = 60) | 52 |
| heavens-gate | faction | 472 | 344 | 52.3% [45.1, 59.5] (n = 344) | 44.9% [37.2, 52.8] (n = 292) | 71.8% [58.5, 82.2] (n = 103) | 59 |
| scrap-foundry | faction | 467 | 353 | 46.2% [39.3, 53.2] (n = 353) | 48.8% [40.6, 57.1] (n = 258) | 69.0% [53.0, 81.5] (n = 71) | 61 |
| dragons-peak | faction | 490 | 356 | 47.2% [40.4, 54.1] (n = 356) | 57.9% [50.0, 65.3] (n = 299) | 77.2% [63.3, 86.9] (n = 114) | 52 |
| lantern-festival | faction | 462 | 342 | 52.9% [45.8, 59.9] (n = 342) | 53.3% [45.1, 61.3] (n = 274) | 68.2% [47.3, 83.6] (n = 44) | 56 |
| inverted-realm | special-mechanic | 449 | 361 | 48.5% [41.6, 55.4] (n = 361) | 53.1% [45.2, 60.9] (n = 290) | – | 57 |
| silent-sanctum | special-mechanic | 416 | 324 | 48.8% [41.5, 56.1] (n = 324) | 48.5% [40.4, 56.7] (n = 268) | – | 51 |
| null-field | special-mechanic | 456 | 342 | 45.0% [37.9, 52.3] (n = 342) | 52.4% [44.6, 60.2] (n = 288) | – | 54 |
| severed-bonds | special-mechanic | 110 | 0 | – | 51.9% [34.0, 69.3] (n = 54) | – | 38 |
| even-ground | special-mechanic | 450 | 344 | 49.7% [42.4, 57.0] (n = 344) | 38.8% [31.4, 46.9] (n = 278) | – | 57 |
| quicksand | special-mechanic | 471 | 365 | 44.1% [37.3, 51.1] (n = 365) | 44.5% [36.8, 52.4] (n = 281) | – | 59 |
| sacred-ground | special-mechanic | 494 | 386 | 39.6% [33.1, 46.5] (n = 386) | 53.0% [45.4, 60.5] (n = 317) | – | 58 |
| underdogs-arena | special-mechanic | 413 | 321 | 61.4% [54.0, 68.3] (n = 321) | 46.2% [38.1, 54.5] (n = 247) | – | 56 |
| mountain-pass | special-mechanic | 442 | 324 | 46.3% [38.9, 53.8] (n = 324) | 50.6% [42.4, 58.7] (n = 265) | – | 58 |
| wild-surge | high-risk | 527 | 425 | 49.6% [43.4, 55.9] (n = 425) | 42.7% [35.9, 49.8] (n = 335) | – | 59 |
| titans-forge | high-risk | 477 | 385 | 46.8% [40.0, 53.6] (n = 385) | 54.4% [46.3, 62.3] (n = 272) | – | 90 |
| fateful-clash | high-risk | 458 | 340 | 45.6% [38.4, 52.9] (n = 340) | 44.7% [36.6, 53.0] (n = 273) | – | 55 |
| dimensional-rift | high-risk | 424 | 328 | 50.6% [43.9, 57.3] (n = 328) | 53.9% [46.1, 61.4] (n = 245) | – | 57 |
| meteor-shower | high-risk | 477 | 359 | 46.0% [39.5, 52.5] (n = 359) | 47.8% [40.3, 55.3] (n = 291) | – | 63 |
| gamblers-moon | high-risk | 463 | 331 | 44.7% [38.4, 51.2] (n = 331) | 42.3% [36.0, 49.0] (n = 307) | – | 59 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 39.08, sd 6.09; max 90 |
| Loser's power | mean 33.84, sd 5.09 |
| Margin | mean 5.24, sd 4.44; max 41 |
| Final power quantiles (10/25/50/75/90%) | 30 / 33 / 36 / 40 / 44 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 4 / 7 / 11 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 49.0% [48.5, 49.6] (n = 19343) |
| strength MODERATE | 50.2% [49.1, 51.2] (n = 9688) |
| strength STRONG | 56.0% [53.3, 58.7] (n = 2247) |
| strength EXCEPTIONAL | 54.7% [50.3, 59.0] (n = 872) |
| stat total 15 | 55.3% [48.0, 62.4] (n = 318) |
| stat total 16 | 54.3% [48.7, 59.8] (n = 554) |
| stat total 17 | 49.5% [42.6, 56.3] (n = 382) |
| stat total 18 | 57.4% [54.4, 60.3] (n = 1865) |
| stat total 19 | 48.0% [46.4, 49.6] (n = 5701) |
| stat total 20 | 53.2% [51.3, 55.2] (n = 3987) |
| stat total 21 | 49.3% [48.6, 49.9] (n = 17328) |
| stat total 22 | 46.9% [44.1, 49.7] (n = 2015) |
| submitted stance ATTACK | 50.6% [49.8, 51.4] (n = 15340) |
| submitted stance DEFENSE | 55.2% [54.1, 56.3] (n = 9725) |
| submitted stance SPEED | 41.5% [40.1, 43.0] (n = 7085) |
| Own ability decisive (all fighters) | 12.1% [11.6, 12.5] (n = 32055) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 48 | 30 | 93.3% [70.2, 98.8] (n = 30) | 87.5% [69.0, 95.7] (n = 48) | 93.3% [70.2, 98.8] (n = 30) | 63.3% [39.5, 82.0] (n = 30) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 102 | 76 | 90.8% [78.2, 96.4] (n = 76) | 62.7% [49.3, 74.5] (n = 102) | 97.4% [86.5, 99.5] (n = 76) | 52.6% [38.1, 66.7] (n = 76) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 70 | 42 | 85.7% [65.4, 95.0] (n = 42) | 62.9% [47.4, 76.1] (n = 70) | 100.0% [91.6, 100.0] (n = 42) | 31.0% [16.3, 50.7] (n = 42) |  |
| mage_storm_caller | Mage | STRONG | 18 | 88 | 68 | 85.3% [71.0, 93.2] (n = 68) | 56.8% [42.9, 69.7] (n = 88) | 97.1% [85.1, 99.5] (n = 68) | 58.8% [43.6, 72.5] (n = 68) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 80.6% [56.1, 93.2] (n = 31) | 82.1% [65.7, 91.7] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 51.6% [29.5, 73.2] (n = 31) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 26 | 76.9% [49.7, 91.8] (n = 26) | 66.0% [47.7, 80.5] (n = 50) | 100.0% [87.1, 100.0] (n = 26) | 61.5% [35.5, 82.3] (n = 26) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 510 | 388 | 76.8% [70.7, 82.0] (n = 388) | 62.0% [56.1, 67.5] (n = 510) | 91.5% [86.8, 94.6] (n = 388) | 19.4% [14.6, 25.4] (n = 386) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 30 | 76.7% [52.6, 90.7] (n = 30) | 65.2% [44.9, 81.2] (n = 46) | 93.3% [70.2, 98.8] (n = 30) | 60.0% [37.3, 79.1] (n = 30) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 242 | 187 | 76.5% [67.2, 83.8] (n = 187) | 67.4% [58.8, 74.9] (n = 242) | 93.6% [87.1, 96.9] (n = 187) | 32.1% [23.7, 41.8] (n = 187) | high |
| knight_iron_guard | Knight | MODERATE | 19 | 106 | 98 | 75.5% [61.9, 85.4] (n = 98) | 69.8% [56.8, 80.3] (n = 106) | 71.4% [57.6, 82.2] (n = 98) | 12.2% [5.7, 24.2] (n = 98) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 336 | 293 | 73.4% [65.9, 79.7] (n = 293) | 55.1% [47.7, 62.2] (n = 336) | 46.4% [38.5, 54.5] (n = 293) | 33.3% [26.2, 41.3] (n = 291) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 62 | 37 | 73.0% [50.2, 87.8] (n = 37) | 71.0% [53.4, 83.9] (n = 62) | 94.6% [74.8, 99.0] (n = 37) | 37.8% [20.6, 58.8] (n = 37) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 140 | 105 | 72.4% [59.6, 82.3] (n = 105) | 57.9% [46.3, 68.6] (n = 140) | 87.6% [76.3, 94.0] (n = 105) | 31.4% [21.0, 44.1] (n = 105) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 276 | 232 | 72.0% [63.4, 79.2] (n = 232) | 49.6% [41.6, 57.7] (n = 276) | 92.2% [85.9, 95.9] (n = 232) | 19.8% [13.8, 27.6] (n = 232) | high |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 76 | 50 | 70.0% [51.4, 83.7] (n = 50) | 65.8% [50.8, 78.1] (n = 76) | 90.0% [73.5, 96.7] (n = 50) | 24.0% [12.0, 42.1] (n = 50) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 56 | 40 | 70.0% [48.2, 85.4] (n = 40) | 50.0% [32.6, 67.4] (n = 56) | 90.0% [69.9, 97.2] (n = 40) | 52.5% [32.3, 71.9] (n = 40) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 138 | 119 | 69.7% [57.5, 79.7] (n = 119) | 55.8% [44.7, 66.4] (n = 138) | 91.6% [82.0, 96.3] (n = 119) | 20.5% [12.0, 32.9] (n = 117) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 514 | 362 | 69.1% [62.5, 74.9] (n = 362) | 54.7% [49.1, 60.1] (n = 514) | 62.2% [55.2, 68.6] (n = 362) | 26.5% [20.9, 33.1] (n = 362) | high |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 44 | 32 | 68.8% [46.2, 84.9] (n = 32) | 79.5% [61.5, 90.5] (n = 44) | 84.4% [62.0, 94.7] (n = 32) | 53.1% [32.5, 72.8] (n = 32) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 324 | 277 | 68.2% [60.2, 75.3] (n = 277) | 56.2% [48.7, 63.4] (n = 324) | 49.5% [41.4, 57.5] (n = 277) | 13.0% [8.5, 19.3] (n = 277) | high |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 21 | 66.7% [39.0, 86.2] (n = 21) | 50.0% [31.4, 68.6] (n = 46) | 100.0% [84.5, 100.0] (n = 21) | 47.6% [23.6, 72.8] (n = 21) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 282 | 180 | 66.7% [56.7, 75.3] (n = 180) | 61.0% [53.1, 68.3] (n = 282) | 63.3% [53.3, 72.4] (n = 180) | 16.7% [10.8, 24.8] (n = 180) | high |
| beast_iron_rhino | Beast | WEAK | 21 | 282 | 255 | 65.9% [57.4, 73.4] (n = 255) | 56.0% [48.0, 63.7] (n = 282) | 67.5% [59.0, 74.9] (n = 255) | 22.0% [15.5, 30.1] (n = 255) | high |
| beast_sabertooth | Beast | MODERATE | 19 | 170 | 108 | 65.7% [52.5, 76.9] (n = 108) | 57.1% [46.6, 66.9] (n = 170) | 67.6% [54.4, 78.5] (n = 108) | 17.6% [9.8, 29.6] (n = 108) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 374 | 265 | 65.3% [57.3, 72.5] (n = 265) | 52.9% [46.0, 59.7] (n = 374) | 99.2% [95.8, 99.9] (n = 265) | 33.6% [26.6, 41.3] (n = 265) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 292 | 259 | 65.3% [57.1, 72.6] (n = 259) | 51.0% [43.5, 58.5] (n = 292) | 95.8% [90.9, 98.1] (n = 259) | 15.8% [10.6, 22.9] (n = 259) | high |
| demon_soul_taker | Demon | STRONG | 18 | 94 | 66 | 65.2% [48.5, 78.8] (n = 66) | 66.0% [52.4, 77.3] (n = 94) | 93.9% [80.4, 98.3] (n = 66) | 24.2% [12.8, 41.0] (n = 66) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 868 | 735 | 64.8% [59.9, 69.3] (n = 735) | 53.8% [49.5, 58.1] (n = 868) | 95.5% [92.7, 97.3] (n = 735) | 15.1% [11.9, 18.9] (n = 735) | high |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 42 | 64.3% [44.5, 80.2] (n = 42) | 48.5% [32.9, 64.3] (n = 66) | 95.2% [77.3, 99.2] (n = 42) | 42.9% [25.4, 62.4] (n = 42) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 126 | 100 | 64.0% [50.4, 75.6] (n = 100) | 44.4% [32.8, 56.7] (n = 126) | 94.0% [83.8, 97.9] (n = 100) | 29.0% [18.6, 42.2] (n = 100) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 94 | 72 | 63.9% [47.9, 77.3] (n = 72) | 55.3% [41.5, 68.3] (n = 94) | 37.5% [24.1, 53.2] (n = 72) | 25.0% [13.8, 41.0] (n = 72) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 846 | 722 | 63.2% [58.3, 67.8] (n = 722) | 58.9% [54.5, 63.1] (n = 846) | 15.7% [12.3, 19.8] (n = 722) | 4.6% [2.9, 7.2] (n = 722) | high |
| mage_frost_seer | Mage | MODERATE | 19 | 136 | 118 | 62.7% [50.7, 73.3] (n = 118) | 42.6% [32.6, 53.4] (n = 136) | 93.2% [83.8, 97.3] (n = 118) | 28.0% [18.4, 40.0] (n = 118) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 258 | 226 | 61.5% [52.6, 69.7] (n = 226) | 51.2% [42.8, 59.4] (n = 258) | 87.6% [80.5, 92.4] (n = 226) | 19.5% [13.4, 27.5] (n = 226) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 108 | 85 | 61.2% [46.6, 74.0] (n = 85) | 58.3% [45.7, 70.0] (n = 108) | 97.6% [87.8, 99.6] (n = 85) | 21.2% [11.9, 34.9] (n = 85) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 146 | 95 | 60.0% [46.2, 72.4] (n = 95) | 50.7% [39.8, 61.5] (n = 146) | 93.7% [83.0, 97.8] (n = 95) | 23.7% [14.1, 36.9] (n = 93) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 108 | 80 | 60.0% [44.6, 73.7] (n = 80) | 55.6% [42.4, 68.0] (n = 108) | 100.0% [95.4, 100.0] (n = 80) | 45.0% [30.7, 60.2] (n = 80) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 198 | 160 | 60.0% [49.5, 69.7] (n = 160) | 48.0% [38.6, 57.5] (n = 198) | 45.0% [35.0, 55.5] (n = 160) | 31.0% [22.0, 41.7] (n = 158) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 258 | 154 | 59.7% [48.8, 69.8] (n = 154) | 50.0% [41.9, 58.1] (n = 258) | 100.0% [97.6, 100.0] (n = 154) | 28.7% [19.5, 40.0] (n = 136) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 774 | 671 | 59.2% [54.0, 64.1] (n = 671) | 61.6% [57.2, 65.9] (n = 774) | 11.2% [8.2, 15.1] (n = 671) | 3.6% [2.1, 6.1] (n = 671) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 176 | 137 | 59.1% [48.0, 69.4] (n = 137) | 55.1% [45.5, 64.3] (n = 176) | 94.2% [86.6, 97.6] (n = 137) | 30.7% [21.5, 41.7] (n = 137) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 152 | 117 | 59.0% [46.3, 70.5] (n = 117) | 59.2% [48.1, 69.4] (n = 152) | 95.7% [87.7, 98.6] (n = 117) | 17.1% [9.7, 28.3] (n = 117) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 144 | 129 | 58.9% [47.2, 69.7] (n = 129) | 51.4% [40.2, 62.4] (n = 144) | 96.9% [89.4, 99.1] (n = 129) | 30.2% [20.8, 41.7] (n = 129) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 34 | 58.8% [37.3, 77.4] (n = 34) | 40.6% [26.4, 56.6] (n = 64) | 94.1% [73.0, 99.0] (n = 34) | 35.3% [18.2, 57.2] (n = 34) |  |
| beast_cave_bear | Beast | WEAK | 21 | 312 | 278 | 58.3% [50.1, 66.0] (n = 278) | 53.5% [46.0, 60.9] (n = 312) | 99.6% [98.0, 99.9] (n = 278) | 21.6% [15.7, 29.0] (n = 278) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 220 | 170 | 58.2% [47.9, 67.9] (n = 170) | 52.7% [43.7, 61.6] (n = 220) | 74.7% [64.7, 82.6] (n = 170) | 20.6% [13.5, 30.1] (n = 170) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 80 | 57 | 57.9% [40.8, 73.3] (n = 57) | 53.8% [39.2, 67.7] (n = 80) | 100.0% [93.7, 100.0] (n = 57) | 36.4% [21.7, 54.1] (n = 55) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 64 | 45 | 57.8% [38.2, 75.2] (n = 45) | 53.1% [36.9, 68.7] (n = 64) | 91.1% [72.7, 97.5] (n = 45) | 15.6% [6.1, 34.3] (n = 45) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 136 | 111 | 57.7% [45.3, 69.1] (n = 111) | 52.9% [41.7, 63.8] (n = 136) | 95.5% [87.2, 98.5] (n = 111) | 24.3% [15.4, 36.2] (n = 111) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 106 | 66 | 57.6% [41.2, 72.5] (n = 66) | 66.0% [52.9, 77.1] (n = 106) | 80.3% [64.2, 90.3] (n = 66) | 21.2% [11.0, 37.1] (n = 66) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 70 | 40 | 57.5% [37.7, 75.2] (n = 40) | 54.3% [39.1, 68.7] (n = 70) | 97.5% [87.3, 99.5] (n = 40) | 42.5% [24.8, 62.3] (n = 40) |  |
| beast_wild_boar | Beast | WEAK | 21 | 326 | 298 | 57.4% [49.5, 64.9] (n = 298) | 55.5% [48.0, 62.8] (n = 326) | 12.1% [7.9, 18.1] (n = 298) | 3.0% [1.3, 7.0] (n = 298) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 306 | 250 | 57.2% [48.7, 65.3] (n = 250) | 45.4% [38.0, 53.1] (n = 306) | 97.6% [93.2, 99.2] (n = 250) | 14.4% [9.4, 21.4] (n = 250) |  |
| knight_iron_charger | Knight | WEAK | 21 | 282 | 248 | 56.5% [48.0, 64.5] (n = 248) | 61.3% [53.5, 68.6] (n = 282) | 2.4% [0.8, 6.9] (n = 248) | 0.0% [0.0, 1.5] (n = 248) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 64 | 39 | 56.4% [35.8, 75.0] (n = 39) | 57.8% [41.0, 73.0] (n = 64) | 89.7% [69.3, 97.1] (n = 39) | 35.9% [19.1, 57.0] (n = 39) |  |
| undead_grave_digger | Undead | WEAK | 21 | 270 | 236 | 56.4% [47.7, 64.7] (n = 236) | 56.3% [48.3, 64.0] (n = 270) | 28.0% [20.9, 36.3] (n = 236) | 11.0% [6.8, 17.3] (n = 236) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 78 | 64 | 56.3% [39.2, 71.9] (n = 64) | 52.6% [37.9, 66.8] (n = 78) | 87.5% [71.8, 95.1] (n = 64) | 23.4% [12.6, 39.4] (n = 64) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 86 | 48 | 56.3% [37.9, 73.0] (n = 48) | 51.2% [37.4, 64.8] (n = 86) | 95.8% [79.8, 99.3] (n = 48) | 35.4% [19.9, 54.8] (n = 48) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 820 | 657 | 56.2% [50.9, 61.3] (n = 657) | 47.6% [43.2, 52.0] (n = 820) | 26.6% [22.2, 31.6] (n = 657) | 8.7% [6.2, 12.1] (n = 657) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 64 | 50 | 56.0% [37.2, 73.2] (n = 50) | 57.8% [41.6, 72.5] (n = 64) | 92.0% [75.0, 97.8] (n = 50) | 16.0% [6.8, 33.2] (n = 50) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 842 | 702 | 56.0% [51.1, 60.8] (n = 702) | 57.6% [53.2, 61.9] (n = 842) | 23.8% [19.6, 28.6] (n = 702) | 7.7% [5.4, 10.9] (n = 702) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 180 | 143 | 55.9% [44.8, 66.5] (n = 143) | 43.9% [34.5, 53.8] (n = 180) | 88.8% [79.4, 94.2] (n = 143) | 25.9% [17.3, 36.8] (n = 143) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 90 | 59 | 55.9% [39.5, 71.2] (n = 59) | 55.6% [42.8, 67.6] (n = 90) | 96.6% [88.7, 99.0] (n = 59) | 37.3% [22.8, 54.5] (n = 59) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 170 | 136 | 55.9% [45.0, 66.2] (n = 136) | 47.1% [37.3, 57.1] (n = 170) | 62.5% [50.8, 72.9] (n = 136) | 15.4% [8.9, 25.5] (n = 136) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 140 | 104 | 55.8% [42.6, 68.2] (n = 104) | 54.3% [43.2, 65.0] (n = 140) | 78.8% [65.9, 87.8] (n = 104) | 18.3% [10.5, 29.9] (n = 104) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 140 | 97 | 55.7% [42.0, 68.6] (n = 97) | 38.6% [28.3, 49.9] (n = 140) | 77.3% [63.8, 86.8] (n = 97) | 33.0% [21.3, 47.2] (n = 91) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 332 | 275 | 55.6% [47.3, 63.6] (n = 275) | 47.6% [40.5, 54.7] (n = 332) | 88.4% [82.0, 92.7] (n = 275) | 21.5% [15.6, 28.7] (n = 275) |  |
| mech_signal_relay | Mech | WEAK | 21 | 326 | 270 | 55.2% [47.0, 63.1] (n = 270) | 42.9% [35.8, 50.4] (n = 326) | 64.8% [56.4, 72.4] (n = 270) | 18.5% [13.0, 25.6] (n = 270) |  |
| mech_steam_golem | Mech | WEAK | 21 | 296 | 278 | 54.7% [46.6, 62.5] (n = 278) | 45.3% [37.8, 52.9] (n = 296) | 6.8% [3.7, 12.2] (n = 278) | 0.0% [0.0, 1.4] (n = 278) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 354 | 307 | 54.4% [46.7, 61.9] (n = 307) | 49.4% [42.5, 56.4] (n = 354) | 93.2% [88.1, 96.2] (n = 307) | 22.1% [16.5, 29.0] (n = 307) |  |
| undead_grave_warden | Undead | STRONG | 18 | 74 | 46 | 54.3% [35.4, 72.1] (n = 46) | 58.1% [42.4, 72.3] (n = 74) | 71.7% [51.6, 85.8] (n = 46) | 28.3% [15.0, 46.9] (n = 46) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 298 | 240 | 54.2% [45.5, 62.6] (n = 240) | 54.4% [46.5, 62.0] (n = 298) | 21.7% [15.3, 29.8] (n = 240) | 5.0% [2.4, 10.2] (n = 240) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 160 | 124 | 54.0% [41.9, 65.7] (n = 124) | 53.8% [43.3, 63.9] (n = 160) | 65.3% [53.0, 75.9] (n = 124) | 17.7% [10.4, 28.7] (n = 124) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 90 | 65 | 53.8% [37.5, 69.4] (n = 65) | 48.9% [35.2, 62.7] (n = 90) | 90.8% [76.1, 96.8] (n = 65) | 29.2% [16.7, 46.0] (n = 65) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 306 | 253 | 53.8% [45.4, 61.9] (n = 253) | 49.3% [42.0, 56.7] (n = 306) | 24.9% [18.2, 33.1] (n = 253) | 9.1% [5.3, 15.1] (n = 253) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 82 | 67 | 53.7% [38.1, 68.7] (n = 67) | 56.1% [41.4, 69.8] (n = 82) | 95.5% [84.3, 98.8] (n = 67) | 32.8% [19.8, 49.2] (n = 67) |  |
| undead_banshee | Undead | STRONG | 18 | 102 | 69 | 53.6% [37.7, 68.8] (n = 69) | 44.1% [31.5, 57.6] (n = 102) | 94.2% [81.2, 98.4] (n = 69) | 33.3% [20.2, 49.7] (n = 69) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 196 | 164 | 53.0% [42.8, 63.1] (n = 164) | 43.9% [34.6, 53.5] (n = 196) | 20.7% [13.4, 30.7] (n = 164) | 9.8% [5.0, 18.1] (n = 164) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 272 | 236 | 53.0% [44.6, 61.2] (n = 236) | 45.6% [38.1, 53.3] (n = 272) | 17.4% [11.6, 25.2] (n = 236) | 2.5% [0.9, 6.6] (n = 236) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 308 | 282 | 52.8% [44.9, 60.7] (n = 282) | 47.4% [40.1, 54.8] (n = 308) | 45.4% [37.4, 53.6] (n = 282) | 10.6% [6.6, 16.7] (n = 282) |  |
| undead_ghoul | Undead | MODERATE | 19 | 150 | 135 | 52.6% [41.3, 63.6] (n = 135) | 42.7% [32.4, 53.6] (n = 150) | 99.3% [95.9, 99.9] (n = 135) | 25.9% [17.0, 37.4] (n = 135) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 872 | 778 | 51.9% [47.2, 56.6] (n = 778) | 51.5% [47.2, 55.8] (n = 872) | 36.0% [31.3, 40.9] (n = 778) | 6.2% [4.2, 9.0] (n = 778) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 140 | 91 | 51.6% [38.0, 65.1] (n = 91) | 49.3% [38.0, 60.7] (n = 140) | 95.6% [85.3, 98.8] (n = 91) | 15.4% [7.9, 27.9] (n = 91) |  |
| mage_chronomancer | Mage | STRONG | 17 | 62 | 41 | 51.2% [32.4, 69.7] (n = 41) | 46.8% [31.8, 62.4] (n = 62) | 90.2% [70.5, 97.3] (n = 41) | 39.0% [22.4, 58.7] (n = 41) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 126 | 88 | 51.1% [37.3, 64.8] (n = 88) | 54.8% [42.6, 66.3] (n = 126) | 46.6% [33.2, 60.5] (n = 88) | 15.9% [7.9, 29.4] (n = 88) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 406 | 362 | 51.1% [44.1, 58.1] (n = 362) | 47.5% [41.0, 54.1] (n = 406) | 25.7% [19.9, 32.5] (n = 362) | 1.7% [0.6, 4.8] (n = 362) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 100 | 63 | 50.8% [34.0, 67.4] (n = 63) | 41.0% [29.3, 53.8] (n = 100) | 96.8% [84.0, 99.4] (n = 63) | 30.2% [17.3, 47.1] (n = 63) |  |
| mage_star_sage | Mage | MODERATE | 20 | 190 | 152 | 50.7% [40.0, 61.2] (n = 152) | 47.4% [38.0, 56.9] (n = 190) | 48.7% [38.2, 59.3] (n = 152) | 16.4% [9.8, 26.2] (n = 152) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 370 | 319 | 50.5% [43.1, 57.9] (n = 319) | 47.3% [40.5, 54.2] (n = 370) | 0.0% [0.0, 1.2] (n = 319) | 0.0% [0.0, 1.2] (n = 319) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 502 | 407 | 50.4% [43.8, 56.9] (n = 407) | 49.2% [43.4, 55.0] (n = 502) | 34.9% [28.6, 41.7] (n = 407) | 4.2% [2.1, 8.1] (n = 359) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 200 | 179 | 49.7% [40.0, 59.5] (n = 179) | 56.5% [47.1, 65.5] (n = 200) | 1.7% [0.4, 6.3] (n = 179) | 0.6% [0.1, 3.1] (n = 179) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 142 | 121 | 49.6% [37.7, 61.5] (n = 121) | 47.9% [37.0, 59.0] (n = 142) | 26.4% [16.6, 39.3] (n = 121) | 12.4% [6.4, 22.5] (n = 121) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 158 | 117 | 49.6% [37.5, 61.7] (n = 117) | 45.6% [35.3, 56.2] (n = 158) | 53.0% [40.7, 64.9] (n = 117) | 14.5% [8.0, 25.0] (n = 117) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 482 | 375 | 48.8% [42.1, 55.5] (n = 375) | 56.0% [50.1, 61.8] (n = 482) | 86.1% [80.6, 90.3] (n = 375) | 21.1% [16.1, 27.1] (n = 375) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 318 | 273 | 48.4% [40.2, 56.6] (n = 273) | 44.3% [37.1, 51.8] (n = 318) | 41.4% [33.5, 49.8] (n = 273) | 10.6% [6.6, 16.7] (n = 273) |  |
| samurai_sword_saint | Samurai | STRONG | 18 | 84 | 60 | 48.3% [32.4, 64.6] (n = 60) | 44.0% [30.3, 58.8] (n = 84) | 76.7% [59.1, 88.2] (n = 60) | 23.3% [11.8, 40.9] (n = 60) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 444 | 388 | 47.7% [41.0, 54.4] (n = 388) | 55.0% [48.7, 61.0] (n = 444) | 0.0% [0.0, 1.0] (n = 388) | 0.0% [0.0, 1.0] (n = 388) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 274 | 233 | 47.6% [39.1, 56.4] (n = 233) | 44.9% [37.1, 52.9] (n = 274) | 12.0% [7.3, 19.2] (n = 233) | 3.0% [1.2, 7.1] (n = 233) |  |
| beast_silverback | Beast | MODERATE | 20 | 244 | 210 | 47.6% [38.7, 56.7] (n = 210) | 50.0% [41.4, 58.6] (n = 244) | 32.4% [24.3, 41.7] (n = 210) | 12.9% [7.9, 20.3] (n = 210) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 160 | 120 | 47.5% [35.6, 59.7] (n = 120) | 47.5% [37.4, 57.8] (n = 160) | 77.5% [65.6, 86.2] (n = 120) | 23.3% [14.6, 35.1] (n = 120) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 146 | 116 | 47.4% [35.8, 59.3] (n = 116) | 45.2% [35.2, 55.6] (n = 146) | 82.8% [71.1, 90.4] (n = 116) | 12.1% [6.1, 22.3] (n = 116) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 366 | 320 | 47.2% [40.0, 54.5] (n = 320) | 47.8% [41.0, 54.7] (n = 366) | 21.3% [15.6, 28.3] (n = 320) | 1.6% [0.6, 4.1] (n = 320) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 146 | 102 | 47.1% [34.4, 60.1] (n = 102) | 46.6% [35.9, 57.6] (n = 146) | 25.5% [15.6, 38.8] (n = 102) | 6.9% [2.6, 16.7] (n = 102) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 136 | 98 | 46.9% [34.0, 60.3] (n = 98) | 49.3% [38.3, 60.3] (n = 136) | 46.9% [33.9, 60.4] (n = 98) | 10.2% [4.6, 21.0] (n = 98) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 360 | 320 | 46.9% [39.6, 54.2] (n = 320) | 50.0% [43.1, 56.9] (n = 360) | 28.1% [22.0, 35.2] (n = 320) | 8.4% [5.1, 13.7] (n = 320) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 152 | 118 | 46.6% [34.8, 58.8] (n = 118) | 55.9% [45.3, 66.1] (n = 152) | 35.6% [24.9, 47.9] (n = 118) | 11.0% [5.5, 21.0] (n = 118) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 134 | 88 | 46.6% [33.2, 60.5] (n = 88) | 50.0% [38.6, 61.4] (n = 134) | 33.0% [21.1, 47.5] (n = 88) | 18.2% [9.8, 31.3] (n = 88) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 72 | 54 | 46.3% [29.9, 63.6] (n = 54) | 66.7% [50.3, 79.8] (n = 72) | 90.7% [75.4, 96.9] (n = 54) | 14.8% [6.3, 31.1] (n = 54) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 216 | 163 | 46.0% [36.1, 56.3] (n = 163) | 43.5% [35.0, 52.5] (n = 216) | 27.0% [18.7, 37.2] (n = 163) | 8.6% [4.5, 15.9] (n = 163) |  |
| undead_bone_archer | Undead | WEAK | 21 | 246 | 207 | 45.9% [36.9, 55.2] (n = 207) | 55.7% [47.1, 64.0] (n = 246) | 43.5% [34.4, 53.0] (n = 207) | 13.0% [8.1, 20.4] (n = 207) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 58 | 44 | 45.5% [26.9, 65.3] (n = 44) | 46.6% [30.1, 63.7] (n = 58) | 86.4% [66.7, 95.3] (n = 44) | 42.9% [24.5, 63.5] (n = 42) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 258 | 225 | 45.3% [36.5, 54.4] (n = 225) | 51.9% [43.7, 60.1] (n = 258) | 16.0% [10.4, 23.9] (n = 225) | 0.9% [0.2, 4.9] (n = 225) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 304 | 236 | 44.9% [36.4, 53.7] (n = 236) | 41.8% [34.6, 49.4] (n = 304) | 54.7% [45.8, 63.3] (n = 236) | 9.7% [5.7, 16.1] (n = 236) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 136 | 98 | 44.9% [32.5, 57.9] (n = 98) | 55.9% [44.6, 66.6] (n = 136) | 85.7% [73.3, 92.9] (n = 98) | 12.2% [5.9, 23.5] (n = 98) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 316 | 272 | 44.9% [37.0, 52.9] (n = 272) | 43.4% [36.3, 50.7] (n = 316) | 39.7% [32.2, 47.7] (n = 272) | 9.6% [5.7, 15.5] (n = 272) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 29 | 44.8% [24.5, 67.0] (n = 29) | 48.6% [33.8, 63.6] (n = 70) | 93.1% [69.4, 98.8] (n = 29) | 37.9% [19.4, 60.8] (n = 29) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 38 | 44.7% [25.6, 65.5] (n = 38) | 45.0% [29.0, 62.1] (n = 60) | 100.0% [90.8, 100.0] (n = 38) | 28.9% [13.9, 50.7] (n = 38) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 54 | 38 | 44.7% [26.5, 64.5] (n = 38) | 40.7% [25.6, 57.9] (n = 54) | 86.8% [66.9, 95.6] (n = 38) | 13.2% [4.4, 33.1] (n = 38) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 70 | 47 | 44.7% [26.9, 64.0] (n = 47) | 44.3% [29.4, 60.3] (n = 70) | 87.2% [68.5, 95.6] (n = 47) | 21.3% [9.5, 41.1] (n = 47) |  |
| mech_gear_scout | Mech | WEAK | 21 | 270 | 238 | 44.5% [36.2, 53.2] (n = 238) | 41.5% [34.0, 49.3] (n = 270) | 91.6% [85.3, 95.3] (n = 238) | 13.9% [9.0, 20.7] (n = 238) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 284 | 229 | 44.1% [35.3, 53.3] (n = 229) | 49.3% [41.4, 57.2] (n = 284) | 96.9% [92.2, 98.8] (n = 229) | 17.5% [11.7, 25.2] (n = 229) |  |
| mech_assimilator | Mech | STRONG | 18 | 76 | 49 | 42.9% [26.9, 60.4] (n = 49) | 42.1% [28.2, 57.4] (n = 76) | 83.7% [64.8, 93.5] (n = 49) | 18.4% [8.4, 35.5] (n = 49) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 140 | 91 | 42.9% [29.8, 56.9] (n = 91) | 47.1% [36.4, 58.2] (n = 140) | 64.8% [50.5, 76.9] (n = 91) | 15.4% [7.9, 27.8] (n = 91) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 74 | 49 | 42.9% [25.8, 61.8] (n = 49) | 50.0% [35.2, 64.8] (n = 74) | 87.8% [71.2, 95.4] (n = 49) | 29.8% [15.3, 49.9] (n = 47) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 120 | 98 | 42.9% [31.0, 55.6] (n = 98) | 41.7% [30.8, 53.4] (n = 120) | 43.9% [31.2, 57.4] (n = 98) | 6.1% [2.3, 15.3] (n = 98) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 296 | 270 | 42.6% [34.6, 51.0] (n = 270) | 47.6% [39.8, 55.6] (n = 296) | 3.7% [1.6, 8.4] (n = 270) | 1.5% [0.4, 5.2] (n = 270) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 336 | 294 | 42.5% [35.2, 50.2] (n = 294) | 42.9% [35.9, 50.1] (n = 336) | 9.5% [5.9, 15.1] (n = 294) | 1.4% [0.4, 4.1] (n = 294) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 288 | 250 | 42.0% [33.9, 50.6] (n = 250) | 48.3% [40.7, 55.9] (n = 288) | 35.2% [27.3, 44.0] (n = 250) | 10.8% [6.6, 17.2] (n = 250) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 362 | 332 | 41.6% [34.7, 48.8] (n = 332) | 42.3% [35.6, 49.2] (n = 362) | 20.2% [14.8, 26.9] (n = 332) | 0.3% [0.1, 1.7] (n = 332) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 114 | 77 | 41.6% [27.5, 57.2] (n = 77) | 54.4% [42.0, 66.2] (n = 114) | 45.5% [30.6, 61.1] (n = 77) | 19.5% [10.1, 34.2] (n = 77) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 166 | 118 | 41.5% [30.0, 54.1] (n = 118) | 50.6% [40.3, 60.8] (n = 166) | 18.6% [10.7, 30.4] (n = 118) | 3.4% [0.9, 11.5] (n = 118) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 296 | 253 | 41.5% [33.4, 50.1] (n = 253) | 44.6% [37.1, 52.3] (n = 296) | 13.4% [8.7, 20.3] (n = 253) | 5.9% [3.0, 11.3] (n = 253) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 158 | 109 | 41.3% [29.3, 54.4] (n = 109) | 48.1% [37.7, 58.7] (n = 158) | 81.7% [69.4, 89.7] (n = 109) | 13.8% [7.1, 25.1] (n = 109) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 334 | 296 | 40.9% [33.5, 48.7] (n = 296) | 45.5% [38.5, 52.7] (n = 334) | 22.0% [16.1, 29.3] (n = 296) | 7.4% [4.3, 12.7] (n = 296) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 42 | 32 | 40.6% [22.0, 62.3] (n = 32) | 45.2% [27.6, 64.2] (n = 42) | 87.5% [64.0, 96.5] (n = 32) | 37.5% [20.3, 58.6] (n = 32) |  |
| beast_den_mother | Beast | MODERATE | 20 | 224 | 172 | 40.1% [30.7, 50.3] (n = 172) | 50.0% [41.1, 58.9] (n = 224) | 65.1% [54.6, 74.3] (n = 172) | 7.0% [3.5, 13.5] (n = 172) |  |
| mech_siege_frame | Mech | STRONG | 18 | 94 | 70 | 40.0% [25.7, 56.3] (n = 70) | 31.9% [20.6, 45.8] (n = 94) | 71.4% [55.0, 83.6] (n = 70) | 32.9% [19.8, 49.3] (n = 70) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 132 | 105 | 40.0% [28.1, 53.2] (n = 105) | 48.5% [37.7, 59.4] (n = 132) | 78.1% [65.3, 87.1] (n = 105) | 13.3% [6.8, 24.5] (n = 105) |  |
| demon_night_terror | Demon | MODERATE | 19 | 128 | 93 | 39.8% [27.4, 53.6] (n = 93) | 48.4% [37.2, 59.9] (n = 128) | 28.0% [16.7, 42.9] (n = 93) | 9.7% [4.2, 20.7] (n = 93) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 494 | 358 | 39.7% [33.0, 46.7] (n = 358) | 48.6% [42.7, 54.5] (n = 494) | 41.9% [35.1, 49.0] (n = 358) | 10.3% [6.9, 15.3] (n = 358) |  |
| undead_wraith | Undead | MODERATE | 19 | 134 | 102 | 39.2% [27.2, 52.6] (n = 102) | 47.0% [35.8, 58.5] (n = 134) | 36.3% [24.8, 49.6] (n = 102) | 9.8% [4.3, 21.0] (n = 102) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 300 | 266 | 39.1% [31.3, 47.5] (n = 266) | 46.3% [39.1, 53.7] (n = 300) | 7.5% [4.1, 13.3] (n = 266) | 1.1% [0.3, 4.3] (n = 266) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 356 | 319 | 38.9% [31.8, 46.4] (n = 319) | 43.0% [36.3, 49.9] (n = 356) | 61.4% [53.7, 68.6] (n = 319) | 14.4% [10.0, 20.3] (n = 319) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 96 | 67 | 38.8% [24.7, 55.1] (n = 67) | 44.8% [32.0, 58.3] (n = 96) | 68.7% [51.9, 81.6] (n = 67) | 19.4% [9.7, 35.1] (n = 67) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 62 | 49 | 38.8% [22.4, 58.2] (n = 49) | 45.2% [29.2, 62.2] (n = 62) | 91.8% [74.6, 97.7] (n = 49) | 8.2% [2.7, 22.5] (n = 49) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 200 | 161 | 38.5% [28.9, 49.1] (n = 161) | 40.5% [31.9, 49.7] (n = 200) | 0.0% [0.0, 2.3] (n = 161) | 0.0% [0.0, 2.3] (n = 161) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 300 | 265 | 38.5% [30.8, 46.8] (n = 265) | 42.3% [35.2, 49.7] (n = 300) | 6.8% [3.6, 12.4] (n = 265) | 0.0% [0.0, 1.4] (n = 265) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 800 | 664 | 37.8% [32.9, 42.9] (n = 664) | 45.6% [41.2, 50.1] (n = 800) | 11.9% [8.8, 15.8] (n = 664) | 4.8% [3.0, 7.6] (n = 664) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 110 | 86 | 37.2% [24.6, 51.9] (n = 86) | 30.9% [21.1, 42.8] (n = 110) | 25.6% [15.6, 39.0] (n = 86) | 0.0% [0.0, 4.3] (n = 86) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 252 | 174 | 36.2% [27.1, 46.4] (n = 174) | 40.5% [32.6, 48.9] (n = 252) | 32.8% [24.2, 42.7] (n = 174) | 8.6% [4.4, 16.2] (n = 174) |  |
| mech_power_converter | Mech | MODERATE | 19 | 130 | 83 | 36.1% [23.6, 50.9] (n = 83) | 50.8% [39.3, 62.2] (n = 130) | 97.6% [87.5, 99.6] (n = 83) | 14.5% [7.1, 27.3] (n = 83) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 322 | 272 | 36.0% [28.6, 44.2] (n = 272) | 39.1% [32.3, 46.4] (n = 322) | 21.7% [15.7, 29.2] (n = 272) | 2.6% [1.0, 6.6] (n = 272) | low |
| mech_logic_core | Mech | MODERATE | 20 | 184 | 150 | 36.0% [26.2, 47.1] (n = 150) | 44.6% [35.1, 54.4] (n = 184) | 58.7% [47.5, 69.0] (n = 150) | 9.3% [4.6, 18.0] (n = 150) |  |
| mage_battle_mage | Mage | WEAK | 21 | 262 | 212 | 35.8% [27.5, 45.1] (n = 212) | 42.7% [35.2, 50.6] (n = 262) | 18.4% [12.2, 26.8] (n = 212) | 1.9% [0.5, 6.6] (n = 212) |  |
| undead_restless_shade | Undead | WEAK | 21 | 266 | 226 | 35.8% [27.8, 44.7] (n = 226) | 42.9% [35.0, 51.1] (n = 266) | 69.5% [60.5, 77.2] (n = 226) | 8.8% [5.0, 15.1] (n = 226) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 310 | 252 | 35.7% [28.2, 44.0] (n = 252) | 40.6% [33.6, 48.1] (n = 310) | 7.1% [3.9, 12.8] (n = 252) | 2.0% [0.7, 5.9] (n = 252) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 142 | 101 | 35.6% [24.6, 48.5] (n = 101) | 40.1% [30.0, 51.2] (n = 142) | 27.7% [17.2, 41.4] (n = 101) | 5.0% [1.6, 14.0] (n = 101) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 144 | 110 | 35.5% [24.9, 47.6] (n = 110) | 47.2% [36.6, 58.1] (n = 144) | 90.9% [80.7, 96.0] (n = 110) | 8.2% [3.7, 17.2] (n = 110) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 858 | 694 | 35.3% [30.7, 40.2] (n = 694) | 52.2% [47.9, 56.5] (n = 858) | 18.4% [14.7, 22.9] (n = 694) | 7.2% [5.0, 10.3] (n = 694) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 68 | 34 | 35.3% [17.7, 58.1] (n = 34) | 51.5% [35.6, 67.0] (n = 68) | 100.0% [89.8, 100.0] (n = 34) | 18.8% [6.6, 42.9] (n = 32) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 118 | 88 | 35.2% [23.2, 49.5] (n = 88) | 39.8% [28.6, 52.2] (n = 118) | 86.4% [74.1, 93.4] (n = 88) | 14.9% [7.6, 27.2] (n = 87) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 146 | 118 | 34.7% [24.3, 46.9] (n = 118) | 41.8% [31.6, 52.7] (n = 146) | 95.8% [87.9, 98.6] (n = 118) | 12.7% [6.9, 22.2] (n = 118) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 266 | 220 | 34.1% [26.3, 42.8] (n = 220) | 44.7% [37.0, 52.7] (n = 266) | 25.5% [18.4, 34.1] (n = 220) | 5.5% [2.6, 11.0] (n = 220) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 128 | 100 | 34.0% [22.9, 47.3] (n = 100) | 35.9% [25.8, 47.6] (n = 128) | 44.0% [31.8, 57.0] (n = 100) | 11.0% [5.1, 22.2] (n = 100) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 830 | 707 | 33.5% [29.0, 38.4] (n = 707) | 54.2% [49.8, 58.6] (n = 830) | 5.0% [3.1, 7.8] (n = 707) | 2.4% [1.3, 4.4] (n = 707) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 46 | 24 | 33.3% [13.8, 60.9] (n = 24) | 69.6% [49.1, 84.4] (n = 46) | 100.0% [86.2, 100.0] (n = 24) | 16.7% [4.7, 44.8] (n = 24) |  |
| undead_revenant | Undead | MODERATE | 19 | 138 | 94 | 33.0% [22.1, 46.0] (n = 94) | 40.6% [30.4, 51.7] (n = 138) | 18.1% [10.1, 30.2] (n = 94) | 7.4% [3.1, 16.7] (n = 94) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 168 | 132 | 31.1% [21.2, 43.0] (n = 132) | 47.6% [37.6, 57.8] (n = 168) | 97.7% [91.6, 99.4] (n = 132) | 3.8% [1.2, 10.9] (n = 132) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 138 | 98 | 30.6% [19.6, 44.5] (n = 98) | 42.0% [31.7, 53.1] (n = 138) | 21.4% [12.3, 34.6] (n = 98) | 2.0% [0.4, 10.7] (n = 98) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 836 | 718 | 30.4% [25.9, 35.2] (n = 718) | 48.7% [44.2, 53.2] (n = 836) | 12.7% [9.6, 16.5] (n = 718) | 1.4% [0.6, 3.1] (n = 718) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 33 | 30.3% [14.3, 53.1] (n = 33) | 38.9% [23.3, 57.2] (n = 54) | 87.9% [64.9, 96.6] (n = 33) | 24.2% [9.9, 48.3] (n = 33) |  |
| mage_ley_walker | Mage | WEAK | 21 | 304 | 260 | 30.0% [23.1, 37.9] (n = 260) | 42.1% [35.0, 49.5] (n = 304) | 4.6% [2.1, 9.7] (n = 260) | 0.8% [0.1, 4.2] (n = 260) | low |
| undead_necro_acolyte | Undead | MODERATE | 19 | 152 | 110 | 30.0% [19.8, 42.6] (n = 110) | 37.5% [27.8, 48.3] (n = 152) | 67.3% [54.7, 77.8] (n = 110) | 3.6% [1.2, 10.7] (n = 110) | low |
| mage_alchemist | Mage | STRONG | 18 | 76 | 41 | 29.3% [15.4, 48.4] (n = 41) | 36.8% [24.0, 51.8] (n = 76) | 100.0% [91.4, 100.0] (n = 41) | 12.2% [4.8, 27.9] (n = 41) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 132 | 88 | 27.3% [16.6, 41.4] (n = 88) | 37.9% [27.5, 49.5] (n = 132) | 38.6% [25.7, 53.4] (n = 88) | 4.5% [1.5, 13.1] (n = 88) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 102 | 54 | 25.9% [13.4, 44.2] (n = 54) | 48.0% [35.3, 61.0] (n = 102) | 100.0% [93.4, 100.0] (n = 54) | 16.7% [7.2, 33.9] (n = 54) |  |
| pirate_sea_witch | Pirate | MODERATE | 19 | 164 | 118 | 24.6% [15.5, 36.6] (n = 118) | 36.6% [27.3, 47.0] (n = 164) | 52.5% [39.9, 64.9] (n = 118) | 6.8% [2.8, 15.3] (n = 118) | low |
| beast_venom_serpent | Beast | MODERATE | 19 | 174 | 108 | 22.2% [13.5, 34.3] (n = 108) | 43.1% [33.8, 52.9] (n = 174) | 52.8% [40.2, 65.0] (n = 108) | 8.3% [3.5, 18.4] (n = 108) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 34 | 20.6% [8.0, 43.4] (n = 34) | 42.2% [27.5, 58.4] (n = 64) | 100.0% [89.8, 100.0] (n = 34) | 10.0% [2.6, 31.7] (n = 30) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 128 | 82 | 15.9% [8.0, 29.0] (n = 82) | 31.3% [21.7, 42.7] (n = 128) | 100.0% [95.5, 100.0] (n = 82) | 7.3% [2.7, 18.1] (n = 82) |  |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 310 | 41.3% [34.1, 48.9] (n = 310) | 21.0% [15.6, 27.6] (n = 310) |
| awakening | universal | 282 | 36.5% [29.4, 44.3] (n = 282) | 11.0% [7.0, 17.0] (n = 282) |
| battle-hymn | universal | 253 | 43.1% [35.0, 51.5] (n = 253) | 22.5% [16.4, 30.1] (n = 253) |
| beast-feral-rage | Beast | 80 | 81.3% [66.9, 90.3] (n = 80) | 23.8% [13.6, 38.1] (n = 80) |
| beast-pack-call | Beast | 78 | 89.7% [76.4, 95.9] (n = 78) | 34.6% [21.8, 50.1] (n = 78) |
| beast-savage-bite | Beast | 59 | 74.6% [57.9, 86.2] (n = 59) | 13.6% [5.4, 30.1] (n = 59) |
| berserker-draught | universal | 256 | 41.8% [34.0, 50.0] (n = 256) | 20.3% [14.5, 27.6] (n = 256) |
| celestial-divine-blessing | Celestial | 79 | 67.1% [52.4, 79.1] (n = 79) | 19.0% [9.8, 33.5] (n = 79) |
| celestial-last-light | Celestial | 54 | 68.5% [50.1, 82.5] (n = 54) | 24.1% [12.9, 40.5] (n = 54) |
| celestial-purify | Celestial | 59 | 61.0% [44.0, 75.7] (n = 59) | 10.2% [3.8, 24.3] (n = 59) |
| demon-blood-pact | Demon | 62 | 75.8% [58.9, 87.3] (n = 62) | 30.6% [17.9, 47.2] (n = 62) |
| demon-damnation | Demon | 51 | 68.6% [50.2, 82.6] (n = 51) | 38.8% [22.6, 57.8] (n = 49) |
| demon-hex-of-ruin | Demon | 70 | 70.0% [54.8, 81.8] (n = 70) | 27.1% [15.8, 42.6] (n = 70) |
| dragon-dragonfire | Dragon | 97 | 62.9% [49.3, 74.7] (n = 97) | 17.5% [9.9, 29.2] (n = 97) |
| dragon-dragonscale | Dragon | 110 | 72.7% [60.1, 82.5] (n = 110) | 26.4% [16.6, 39.2] (n = 110) |
| dragon-tyrants-roar | Dragon | 92 | 42.4% [29.8, 56.1] (n = 92) | 17.4% [9.1, 30.8] (n = 92) |
| dual-momentum | universal | 1800 | 57.8% [55.0, 60.6] (n = 1800) | 21.8% [19.5, 24.4] (n = 1800) |
| equal-footing | universal | 291 | 31.3% [24.7, 38.7] (n = 291) | 17.2% [12.0, 24.1] (n = 291) |
| eye-of-calm | universal | 273 | 24.2% [18.0, 31.6] (n = 273) | 6.6% [3.5, 12.1] (n = 244) |
| flame-blade | universal | 283 | 51.2% [43.4, 59.0] (n = 283) | 24.4% [18.2, 31.8] (n = 283) |
| focus | universal | 283 | 43.5% [35.9, 51.4] (n = 283) | 17.0% [11.9, 23.5] (n = 283) |
| hex-of-weakness | universal | 265 | 37.4% [29.7, 45.8] (n = 265) | 12.5% [8.0, 18.9] (n = 265) |
| iron-fortress | universal | 295 | 48.1% [40.4, 56.0] (n = 295) | 21.0% [15.4, 28.1] (n = 295) |
| knight-aegis | Knight | 58 | 70.7% [52.9, 83.8] (n = 58) | 22.4% [11.2, 39.8] (n = 58) |
| knight-hold-the-line | Knight | 41 | 90.2% [70.5, 97.3] (n = 41) | 33.3% [16.9, 55.1] (n = 39) |
| knight-rally-banner | Knight | 79 | 87.3% [74.6, 94.2] (n = 79) | 36.7% [24.0, 51.6] (n = 79) |
| lightning-dash | universal | 276 | 46.0% [38.2, 54.1] (n = 276) | 20.3% [14.5, 27.7] (n = 276) |
| mage-arcane-surge | Mage | 63 | 92.1% [78.4, 97.4] (n = 63) | 38.1% [24.5, 53.9] (n = 63) |
| mage-counterspell | Mage | 71 | 78.9% [63.9, 88.7] (n = 71) | 43.7% [29.4, 59.1] (n = 71) |
| mage-transmutation | Mage | 53 | 49.1% [32.9, 65.5] (n = 53) | 30.2% [17.1, 47.6] (n = 53) |
| mech-adaptive-shift | Mech | 72 | 38.9% [24.9, 55.0] (n = 72) | 15.3% [7.3, 29.1] (n = 72) |
| mech-countermeasure | Mech | 86 | 76.7% [63.1, 86.4] (n = 86) | 36.0% [24.3, 49.8] (n = 86) |
| mech-overclock | Mech | 81 | 64.2% [49.4, 76.7] (n = 81) | 29.6% [18.4, 44.0] (n = 81) |
| mirror-curse | universal | 228 | 35.5% [27.5, 44.4] (n = 228) | 18.4% [12.5, 26.3] (n = 228) |
| ninja-assassins-mark | Ninja | 66 | 65.2% [48.5, 78.8] (n = 66) | 30.3% [17.4, 47.3] (n = 66) |
| ninja-shadow-feint | Ninja | 76 | 56.6% [41.9, 70.2] (n = 76) | 39.5% [26.2, 54.5] (n = 76) |
| ninja-smoke-screen | Ninja | 72 | 66.7% [50.4, 79.8] (n = 72) | 18.1% [9.0, 33.0] (n = 72) |
| pirate-broadside | Pirate | 64 | 62.5% [45.9, 76.6] (n = 64) | 17.2% [8.0, 33.0] (n = 64) |
| pirate-plunder | Pirate | 53 | 83.0% [67.1, 92.1] (n = 53) | 50.9% [34.5, 67.2] (n = 53) |
| pirate-victory-rum | Pirate | 58 | 53.4% [36.7, 69.5] (n = 58) | 25.9% [14.1, 42.5] (n = 58) |
| provoke | universal | 245 | 32.2% [24.8, 40.7] (n = 245) | 18.8% [13.0, 26.3] (n = 245) |
| rebound | universal | 267 | 34.5% [27.4, 42.2] (n = 267) | 9.0% [5.3, 14.9] (n = 267) |
| reckless-charge | universal | 259 | 39.8% [32.2, 47.8] (n = 259) | 29.0% [22.2, 36.8] (n = 259) |
| samurai-focused-strike | Samurai | 73 | 54.8% [39.6, 69.1] (n = 73) | 12.3% [5.3, 26.3] (n = 73) |
| samurai-perfect-parry | Samurai | 81 | 75.3% [60.7, 85.8] (n = 81) | 32.1% [20.4, 46.6] (n = 81) |
| samurai-unwavering-blade | Samurai | 77 | 71.4% [56.7, 82.7] (n = 77) | 22.1% [12.0, 37.0] (n = 77) |
| second-wind | universal | 290 | 50.3% [42.6, 58.1] (n = 290) | 23.4% [17.6, 30.5] (n = 290) |
| silencing-seal | universal | 294 | 37.4% [30.2, 45.3] (n = 294) | 10.5% [6.6, 16.3] (n = 286) |
| siphon | universal | 232 | 49.6% [41.0, 58.2] (n = 232) | 27.2% [20.4, 35.2] (n = 232) |
| spell-shield | universal | 275 | 30.9% [24.1, 38.7] (n = 275) | 8.1% [4.7, 13.8] (n = 270) |
| spirit-mind-fog | Spirit | 66 | 72.7% [55.8, 84.9] (n = 66) | 63.6% [46.6, 77.8] (n = 66) |
| spirit-phantom-ward | Spirit | 58 | 79.3% [62.7, 89.8] (n = 58) | 27.6% [15.1, 44.9] (n = 58) |
| spirit-spirit-silence | Spirit | 82 | 81.7% [67.7, 90.5] (n = 82) | 19.7% [10.3, 34.5] (n = 76) |
| time-snare | universal | 231 | 39.0% [30.6, 48.0] (n = 231) | 19.7% [13.5, 27.7] (n = 229) |
| undead-deathless | Undead | 72 | 70.8% [56.1, 82.2] (n = 72) | 15.7% [7.3, 30.6] (n = 70) |
| undead-grave-chill | Undead | 72 | 70.8% [54.9, 82.9] (n = 72) | 30.6% [18.4, 46.3] (n = 72) |
| undead-raise-the-fallen | Undead | 62 | 64.5% [48.2, 78.1] (n = 62) | 24.2% [13.4, 39.6] (n = 62) |
| war-horn | universal | 283 | 34.6% [27.4, 42.6] (n = 283) | 11.0% [6.9, 17.0] (n = 283) |
| weakening-curse | universal | 220 | 45.5% [36.8, 54.3] (n = 220) | 19.5% [13.5, 27.5] (n = 220) |
| winters-grasp | universal | 922 | 47.0% [43.0, 50.9] (n = 922) | 14.6% [12.0, 17.7] (n = 922) |

## v3-random vs v3-greedy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 31215 |
| Duels per set | 3: 3092 (38.7%); 4: 2601 (32.5%); 5: 2307 (28.8%) |
| Seat 1 wins the set | 50.0% [49.7, 50.3] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 31215) |
| Initial marker holder wins the set | 49.8% [49.5, 50.1] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.3, 50.7] (n = 31215) |
| Tie-breaks | FINAL_SPEED: 1353 (4.3%); NONE: 29586 (94.8%); PRIORITY_MARKER: 276 (0.9%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5806 | 4672 | 55.9% [54.0, 57.8] (n = 4672) |
| Celestial | 31512 | 9882 | 7651 | 46.2% [44.7, 47.6] (n = 7651) |
| Demon | 16856 | 5310 | 4132 | 51.1% [49.1, 53.2] (n = 4132) |
| Dragon | 32964 | 11586 | 9140 | 53.8% [52.4, 55.1] (n = 9140) |
| Knight | 31600 | 10222 | 7975 | 51.1% [49.7, 52.6] (n = 7975) |
| Mage | 15364 | 4908 | 3831 | 44.7% [42.6, 46.9] (n = 3831) |
| Mech | 15888 | 5532 | 4128 | 48.7% [46.7, 50.7] (n = 4128) |
| Ninja | 16412 | 5548 | 4335 | 49.2% [47.2, 51.3] (n = 4335) |
| Pirate | 15360 | 5130 | 4035 | 48.3% [46.1, 50.4] (n = 4035) |
| Samurai | 16200 | 5704 | 4359 | 48.9% [46.9, 51.0] (n = 4359) |
| Spirit | 15996 | 5280 | 4194 | 49.4% [47.3, 51.5] (n = 4194) |
| Undead | 15388 | 5092 | 3978 | 49.1% [47.1, 51.2] (n = 3978) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 1324 | 29.4% [26.3, 32.7] (n = 1324) |
| 2+1+1+1 | 2446 | 32.0% [29.7, 34.4] (n = 2446) |
| 2+2+1 | 2944 | 50.0% [47.8, 52.2] (n = 2944) |
| 3+1+1 | 1648 | 49.7% [46.6, 52.8] (n = 1648) |
| 3+2 | 5510 | 59.1% [57.6, 60.6] (n = 5510) |
| 4+1 | 1952 | 58.2% [55.4, 60.9] (n = 1952) |
| 5 | 176 | 81.3% [72.4, 87.8] (n = 176) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 7546 |
| partnership qualifies | 4290 |
| two factions with two fighters, not partners | 4164 |

| Deck archetype | Set win rate |
|---|---|
| duo | 67.7% [65.8, 69.6] (n = 3208) |
| pair-duo | 51.6% [49.7, 53.4] (n = 3276) |
| quad | 42.0% [40.1, 43.9] (n = 3220) |
| random | 32.6% [30.6, 34.6] (n = 3188) |
| ready | 56.3% [54.3, 58.2] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 62430 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 21696 | 34.8% | 20899 | 687 | 110 | 50.1% [49.3, 50.9] (n = 21696) |
| tier II | 22721 | 36.4% | 22021 | 700 | 0 | 59.1% [58.3, 59.8] (n = 22721) |
| tier III | 691 | 1.1% | 673 | 18 | 0 | 68.2% [63.2, 72.7] (n = 691) |
| partnership | 15528 | 24.9% | 15021 | 501 | 6 | 60.7% [59.7, 61.7] (n = 15528) |
| pair same-faction | 10833 | 17.4% | 10409 | 414 | 10 | 59.6% [58.6, 60.7] (n = 10833) |
| pair cross-faction | 14738 | 23.6% | 14209 | 485 | 44 | 53.7% [52.8, 54.6] (n = 14738) |
| chain 1-faction | 2985 | 4.8% | 2888 | 97 | 0 | 69.8% [67.5, 72.0] (n = 2985) |
| chain 2-faction | 245 | 0.4% | 241 | 4 | 0 | 73.1% [64.8, 80.0] (n = 245) |
| chain 3-faction | 296 | 0.5% | 285 | 11 | 0 | 57.1% [49.1, 64.7] (n = 296) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 25571 / 3526 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 537 (15.2%); pair same-faction: 2985 (84.7%) |
| Most selected synergies | dragon-roost-ii (3586), dragon-roost-i (3498), knight-guard-i (3123), celestial-host-i (3080), knight-guard-ii (2605), celestial-host-ii (2536), beast-wild-pack-ii (1860), samurai-dojo-ii (1686) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 11922 (19.1%); 1: 22364 (35.8%); 2: 17063 (27.3%); 3: 11081 (17.7%) |
| Duel win rate with 0 synergies | 34.6% [33.5, 35.7] (n = 11922) |
| Duel win rate with 1 synergies | 45.0% [44.3, 45.8] (n = 22364) |
| Duel win rate with 2 synergies | 59.4% [58.5, 60.2] (n = 17063) |
| Duel win rate with 3 synergies | 62.2% [61.0, 63.3] (n = 11081) |
| Applied effects on a fighter | mean 2.95, sd 1.53 |
| Own sources with an applied effect | mean 2.21, sd 1.20 |
| Own synergies decided the duel (winner flips without them) | 21.3% [20.9, 21.8] (n = 50508) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 173; magic card: 146; own ability: 173; own magic: 146 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1266 (4.1%); no counter: 10493 (33.6%); one side's counter bonus applied: 19456 (62.3%) |
| The sole counter bonus wins the duel | 71.0% [70.1, 71.8] (n = 19456) |
| Counter cycle | normal: 30357 (97.3%); reversed: 858 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 42.1% [41.7, 42.4] (n = 62430) |
| Side with magic wins | 61.6% [61.0, 62.1] (n = 26258) |
| Own magic decided the duel | 16.9% [16.4, 17.5] (n = 26112) |
| Suppressed committed magic | armor-shatter: 22; awakening: 20; battle-hymn: 24; beast-pack-call: 2; berserker-draught: 18; demon-blood-pact: 1; dragon-tyrants-roar: 4; dual-momentum: 54; equal-footing: 26; eye-of-calm: 22; flame-blade: 30; focus: 19; hex-of-weakness: 21; iron-fortress: 18; knight-hold-the-line: 2; knight-rally-banner: 2; lightning-dash: 10; mage-counterspell: 1; mirror-curse: 14; ninja-assassins-mark: 2; provoke: 34; rebound: 18; reckless-charge: 18; samurai-perfect-parry: 2; second-wind: 18; silencing-seal: 21; siphon: 12; spell-shield: 34; time-snare: 22; undead-grave-chill: 2; war-horn: 14; weakening-curse: 19; winters-grasp: 119 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 728 | 66.3% [61.5, 70.9] (n = 728) |
| awakening | 835 | 57.7% [53.0, 62.3] (n = 835) |
| battle-hymn | 1040 | 56.4% [52.4, 60.4] (n = 1040) |
| beast-feral-rage | 87 | 73.6% [59.4, 84.1] (n = 87) |
| beast-pack-call | 89 | 58.4% [44.6, 71.1] (n = 89) |
| beast-savage-bite | 69 | 53.6% [37.8, 68.7] (n = 69) |
| berserker-draught | 703 | 59.5% [54.6, 64.1] (n = 703) |
| celestial-divine-blessing | 92 | 64.1% [49.8, 76.3] (n = 92) |
| celestial-last-light | 68 | 54.4% [38.8, 69.2] (n = 68) |
| celestial-purify | 100 | 29.0% [18.5, 42.4] (n = 100) |
| demon-blood-pact | 70 | 60.0% [44.4, 73.8] (n = 70) |
| demon-damnation | 69 | 33.3% [20.3, 49.5] (n = 69) |
| demon-hex-of-ruin | 92 | 68.5% [54.3, 79.9] (n = 92) |
| dragon-dragonfire | 95 | 58.9% [44.7, 71.8] (n = 95) |
| dragon-dragonscale | 86 | 55.8% [40.7, 69.9] (n = 86) |
| dragon-tyrants-roar | 94 | 45.7% [32.8, 59.2] (n = 94) |
| dual-momentum | 2652 | 78.1% [75.8, 80.1] (n = 2652) |
| equal-footing | 780 | 52.4% [47.7, 57.2] (n = 780) |
| eye-of-calm | 1032 | 49.6% [45.5, 53.8] (n = 1032) |
| flame-blade | 717 | 73.2% [68.5, 77.5] (n = 717) |
| focus | 770 | 64.9% [60.1, 69.5] (n = 770) |
| hex-of-weakness | 750 | 67.6% [63.1, 71.8] (n = 750) |
| iron-fortress | 750 | 70.3% [65.6, 74.5] (n = 750) |
| knight-aegis | 74 | 33.8% [20.8, 49.8] (n = 74) |
| knight-hold-the-line | 85 | 56.5% [41.8, 70.1] (n = 85) |
| knight-rally-banner | 76 | 55.3% [39.6, 70.0] (n = 76) |
| lightning-dash | 826 | 71.5% [67.2, 75.6] (n = 826) |
| mage-arcane-surge | 107 | 57.0% [43.7, 69.3] (n = 107) |
| mage-counterspell | 63 | 52.4% [35.8, 68.4] (n = 63) |
| mage-transmutation | 62 | 38.7% [23.7, 56.2] (n = 62) |
| mech-adaptive-shift | 104 | 30.8% [20.1, 44.0] (n = 104) |
| mech-countermeasure | 90 | 38.9% [26.2, 53.3] (n = 90) |
| mech-overclock | 72 | 59.7% [43.7, 73.9] (n = 72) |
| mirror-curse | 694 | 54.3% [49.0, 59.5] (n = 694) |
| ninja-assassins-mark | 63 | 60.3% [44.5, 74.2] (n = 63) |
| ninja-shadow-feint | 72 | 47.2% [32.0, 63.0] (n = 72) |
| ninja-smoke-screen | 76 | 53.9% [38.7, 68.4] (n = 76) |
| pirate-broadside | 71 | 56.3% [40.6, 70.9] (n = 71) |
| pirate-plunder | 57 | 63.2% [45.3, 78.0] (n = 57) |
| pirate-victory-rum | 68 | 51.5% [35.1, 67.5] (n = 68) |
| provoke | 1092 | 45.4% [41.4, 49.5] (n = 1092) |
| rebound | 1025 | 53.7% [49.5, 57.7] (n = 1025) |
| reckless-charge | 773 | 45.7% [41.2, 50.2] (n = 773) |
| samurai-focused-strike | 70 | 47.1% [32.5, 62.3] (n = 70) |
| samurai-perfect-parry | 64 | 45.3% [29.9, 61.7] (n = 64) |
| samurai-unwavering-blade | 71 | 53.5% [38.4, 68.0] (n = 71) |
| second-wind | 1091 | 60.9% [56.9, 64.7] (n = 1091) |
| silencing-seal | 832 | 57.8% [53.1, 62.4] (n = 832) |
| siphon | 1022 | 64.6% [60.6, 68.4] (n = 1022) |
| spell-shield | 748 | 55.3% [50.5, 60.1] (n = 748) |
| spirit-mind-fog | 78 | 43.6% [29.4, 58.9] (n = 78) |
| spirit-phantom-ward | 54 | 53.7% [36.4, 70.1] (n = 54) |
| spirit-spirit-silence | 62 | 30.6% [17.4, 48.2] (n = 62) |
| time-snare | 667 | 70.0% [65.0, 74.6] (n = 667) |
| undead-deathless | 74 | 45.9% [31.0, 61.6] (n = 74) |
| undead-grave-chill | 74 | 45.9% [31.4, 61.2] (n = 74) |
| undead-raise-the-fallen | 91 | 57.1% [43.1, 70.1] (n = 91) |
| war-horn | 751 | 58.9% [54.1, 63.5] (n = 751) |
| weakening-curse | 625 | 69.6% [64.5, 74.2] (n = 625) |
| winters-grasp | 2566 | 70.1% [67.7, 72.5] (n = 2566) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 820 (2.6%); chaotic-battlefield: 947 (3.0%); cherry-blossom-court: 960 (3.1%); dimensional-rift: 808 (2.6%); dragons-peak: 938 (3.0%); even-ground: 792 (2.5%); fateful-clash: 886 (2.8%); fortress-ruins: 943 (3.0%); gamblers-moon: 924 (3.0%); hailstorm: 880 (2.8%); heavens-gate: 887 (2.8%); heavy-fog: 791 (2.5%); infernal-eclipse: 863 (2.8%); inverted-realm: 872 (2.8%); knights-kingdom: 894 (2.9%); lantern-festival: 914 (2.9%); ley-line-convergence: 855 (2.7%); meteor-shower: 887 (2.8%); mountain-pass: 831 (2.7%); null-field: 828 (2.7%); quicksand: 913 (2.9%); restless-graveyard: 881 (2.8%); sacred-ground: 838 (2.7%); scorching-sun: 769 (2.5%); scrap-foundry: 942 (3.0%); severed-bonds: 868 (2.8%); silent-sanctum: 771 (2.5%); smugglers-cove: 841 (2.7%); starlit-night: 808 (2.6%); tailwind: 932 (3.0%); titans-forge: 855 (2.7%); underdogs-arena: 773 (2.5%); untamed-wilds: 826 (2.6%); war-drums: 782 (2.5%); wild-surge: 922 (3.0%); wind-festival: 974 (3.1%) |
| Chosen by the previous loser | blood-moon: 612; chaotic-battlefield: 679; cherry-blossom-court: 720; dimensional-rift: 616; dragons-peak: 670; even-ground: 580; fateful-clash: 650; fortress-ruins: 707; gamblers-moon: 660; hailstorm: 636; heavens-gate: 631; heavy-fog: 579; infernal-eclipse: 651; inverted-realm: 696; knights-kingdom: 678; lantern-festival: 674; ley-line-convergence: 667; meteor-shower: 651; mountain-pass: 595; null-field: 600; quicksand: 701; restless-graveyard: 661; sacred-ground: 622; scorching-sun: 581; scrap-foundry: 714; severed-bonds: 648; silent-sanctum: 587; smugglers-cove: 585; starlit-night: 608; tailwind: 688; titans-forge: 671; underdogs-arena: 589; untamed-wilds: 574; war-drums: 602; wild-surge: 718; wind-festival: 714 |
| The chooser wins the duel | 43.2% [42.3, 44.2] (n = 23215) |
| The winner of duel 1 wins the set | 76.0% [74.8, 77.3] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.20, sd 0.87; max 11 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 43.0% [41.5, 44.5] (n = 7939) | 69.2% [67.7, 70.6] (n = 7841) | mean 6.06, sd 4.55 | 15.9% [14.0, 18.1] (n = 2642) |
| high-risk | 42.5% [40.4, 44.6] (n = 3966) | 64.8% [62.8, 66.7] (n = 3920) | mean 7.00, sd 5.62 | 14.0% [11.6, 16.8] (n = 1362) |
| special-mechanic | 44.4% [42.7, 46.0] (n = 6297) | 68.8% [67.2, 70.4] (n = 6270) | mean 5.65, sd 4.29 | 14.9% [12.8, 17.2] (n = 2087) |
| universal-stat | 42.8% [40.9, 44.7] (n = 5013) | 69.7% [67.9, 71.4] (n = 4883) | mean 6.05, sd 4.51 | 43.6% [40.2, 47.1] (n = 1734) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 820 | 612 | 44.3% [39.1, 49.6] (n = 612) | 66.8% [61.5, 71.6] (n = 581) | – | 57 |
| heavy-fog | universal-stat | 791 | 579 | 41.6% [36.0, 47.4] (n = 579) | 68.5% [62.9, 73.6] (n = 568) | – | 51 |
| knights-kingdom | faction | 894 | 678 | 41.6% [36.5, 46.9] (n = 678) | 71.0% [65.7, 75.8] (n = 614) | 77.4% [68.0, 84.7] (n = 186) | 57 |
| wind-festival | faction | 974 | 714 | 41.2% [36.3, 46.3] (n = 714) | 69.8% [65.0, 74.2] (n = 715) | 64.2% [52.2, 74.6] (n = 134) | 50 |
| chaotic-battlefield | special-mechanic | 947 | 679 | 45.8% [40.8, 50.9] (n = 679) | 63.0% [57.9, 67.8] (n = 713) | – | 51 |
| hailstorm | universal-stat | 880 | 636 | 45.8% [40.6, 51.0] (n = 636) | 72.2% [67.0, 76.9] (n = 630) | – | 54 |
| tailwind | universal-stat | 932 | 688 | 36.8% [31.9, 41.9] (n = 688) | 75.0% [70.1, 79.3] (n = 660) | – | 51 |
| fortress-ruins | universal-stat | 943 | 707 | 45.7% [40.7, 50.7] (n = 707) | 68.6% [63.8, 73.0] (n = 722) | – | 53 |
| scorching-sun | universal-stat | 769 | 581 | 45.8% [40.4, 51.3] (n = 581) | 63.8% [58.4, 68.8] (n = 563) | – | 57 |
| starlit-night | universal-stat | 808 | 608 | 42.6% [37.4, 47.9] (n = 608) | 70.3% [65.0, 75.1] (n = 582) | – | 55 |
| war-drums | universal-stat | 782 | 602 | 40.0% [34.6, 45.7] (n = 602) | 71.8% [66.2, 76.7] (n = 577) | – | 54 |
| smugglers-cove | faction | 841 | 585 | 42.4% [37.3, 47.7] (n = 585) | 70.9% [66.0, 75.3] (n = 642) | 67.3% [55.1, 77.5] (n = 110) | 51 |
| ley-line-convergence | faction | 855 | 667 | 39.9% [34.8, 45.2] (n = 667) | 69.2% [63.9, 74.1] (n = 617) | 51.0% [38.2, 63.6] (n = 100) | 53 |
| cherry-blossom-court | faction | 960 | 720 | 47.4% [42.4, 52.4] (n = 720) | 65.3% [60.3, 70.0] (n = 669) | 74.8% [62.0, 84.3] (n = 115) | 52 |
| infernal-eclipse | faction | 863 | 651 | 39.6% [34.8, 44.7] (n = 651) | 69.4% [64.1, 74.2] (n = 630) | 65.6% [51.4, 77.4] (n = 90) | 57 |
| restless-graveyard | faction | 881 | 661 | 43.0% [37.8, 48.3] (n = 661) | 65.6% [60.1, 70.7] (n = 654) | 72.6% [59.2, 82.8] (n = 113) | 52 |
| untamed-wilds | faction | 826 | 574 | 46.3% [40.8, 52.0] (n = 574) | 67.8% [62.2, 72.9] (n = 596) | 81.2% [70.8, 88.5] (n = 133) | 59 |
| heavens-gate | faction | 887 | 631 | 45.2% [39.8, 50.6] (n = 631) | 67.4% [62.2, 72.2] (n = 641) | 65.1% [55.3, 73.8] (n = 192) | 53 |
| scrap-foundry | faction | 942 | 714 | 45.0% [40.1, 49.9] (n = 714) | 70.9% [66.1, 75.3] (n = 709) | 64.3% [52.0, 75.0] (n = 112) | 51 |
| dragons-peak | faction | 938 | 670 | 43.1% [38.1, 48.3] (n = 670) | 71.4% [66.5, 75.8] (n = 675) | 64.9% [56.7, 72.3] (n = 245) | 53 |
| lantern-festival | faction | 914 | 674 | 41.1% [35.9, 46.5] (n = 674) | 71.4% [66.3, 76.0] (n = 679) | 76.2% [62.6, 86.0] (n = 101) | 58 |
| inverted-realm | special-mechanic | 872 | 696 | 45.1% [40.3, 50.1] (n = 696) | 65.5% [60.3, 70.3] (n = 672) | – | 60 |
| silent-sanctum | special-mechanic | 771 | 587 | 42.6% [37.2, 48.1] (n = 587) | 70.2% [64.8, 75.1] (n = 564) | – | 47 |
| null-field | special-mechanic | 828 | 600 | 41.8% [36.9, 47.0] (n = 600) | 77.2% [72.3, 81.4] (n = 635) | – | 46 |
| severed-bonds | special-mechanic | 868 | 648 | 41.5% [36.6, 46.6] (n = 648) | 71.4% [66.3, 76.1] (n = 623) | – | 45 |
| even-ground | special-mechanic | 792 | 580 | 46.2% [40.8, 51.7] (n = 580) | 68.8% [63.7, 73.6] (n = 619) | – | 48 |
| quicksand | special-mechanic | 913 | 701 | 39.4% [34.5, 44.5] (n = 701) | 68.2% [63.3, 72.7] (n = 657) | – | 53 |
| sacred-ground | special-mechanic | 838 | 622 | 46.5% [41.2, 51.8] (n = 622) | 68.2% [63.1, 73.0] (n = 614) | – | 49 |
| underdogs-arena | special-mechanic | 773 | 589 | 49.4% [44.0, 54.9] (n = 589) | 68.7% [63.1, 73.8] (n = 571) | – | 54 |
| mountain-pass | special-mechanic | 831 | 595 | 46.2% [40.9, 51.7] (n = 595) | 67.9% [62.9, 72.6] (n = 602) | – | 50 |
| wild-surge | high-risk | 922 | 718 | 42.2% [37.3, 47.3] (n = 718) | 67.0% [62.2, 71.5] (n = 673) | – | 55 |
| titans-forge | high-risk | 855 | 671 | 40.7% [35.6, 46.0] (n = 671) | 64.4% [59.2, 69.3] (n = 638) | – | 79 |
| fateful-clash | high-risk | 886 | 650 | 43.7% [38.7, 48.9] (n = 650) | 64.2% [59.1, 69.0] (n = 637) | – | 52 |
| dimensional-rift | high-risk | 808 | 616 | 46.9% [41.6, 52.3] (n = 616) | 60.7% [55.4, 65.9] (n = 591) | – | 50 |
| meteor-shower | high-risk | 887 | 651 | 40.2% [35.3, 45.4] (n = 651) | 67.2% [62.4, 71.6] (n = 683) | – | 47 |
| gamblers-moon | high-risk | 924 | 660 | 41.5% [37.4, 45.8] (n = 660) | 64.6% [60.5, 68.5] (n = 698) | – | 55 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 36.27, sd 5.27; max 79 |
| Loser's power | mean 30.16, sd 4.70 |
| Margin | mean 6.11, sd 4.69; max 40 |
| Final power quantiles (10/25/50/75/90%) | 26 / 29 / 33 / 37 / 40 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 9 / 13 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 60.8% [60.3, 61.3] (n = 36461) |
| strength MODERATE | 37.9% [37.0, 38.8] (n = 16886) |
| strength STRONG | 30.2% [28.6, 31.8] (n = 5725) |
| strength EXCEPTIONAL | 27.5% [25.4, 29.6] (n = 3358) |
| stat total 15 | 26.6% [23.6, 29.9] (n = 1458) |
| stat total 16 | 28.1% [25.4, 31.0] (n = 1900) |
| stat total 17 | 30.2% [26.6, 34.1] (n = 1131) |
| stat total 18 | 30.2% [28.4, 32.0] (n = 4594) |
| stat total 19 | 34.6% [33.4, 35.8] (n = 10365) |
| stat total 20 | 43.1% [41.5, 44.7] (n = 6521) |
| stat total 21 | 59.9% [59.4, 60.5] (n = 32500) |
| stat total 22 | 68.0% [66.0, 69.9] (n = 3961) |
| submitted stance ATTACK | 54.5% [53.8, 55.2] (n = 24273) |
| submitted stance DEFENSE | 52.4% [51.6, 53.2] (n = 20628) |
| submitted stance SPEED | 41.0% [40.1, 41.9] (n = 17529) |
| Own ability decisive (all fighters) | 8.7% [8.4, 9.0] (n = 62257) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_iron_rhino | Beast | WEAK | 21 | 518 | 483 | 76.4% [71.0, 81.0] (n = 483) | 65.1% [59.4, 70.3] (n = 518) | 72.9% [67.0, 78.1] (n = 483) | 9.5% [6.5, 13.7] (n = 483) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 666 | 625 | 75.0% [70.2, 79.3] (n = 625) | 61.9% [56.5, 66.9] (n = 666) | 2.7% [1.4, 5.1] (n = 625) | 0.6% [0.2, 2.3] (n = 625) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 594 | 535 | 74.0% [68.8, 78.7] (n = 535) | 58.4% [53.0, 63.7] (n = 594) | 78.5% [73.5, 82.8] (n = 535) | 12.1% [8.8, 16.6] (n = 535) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 790 | 747 | 71.0% [66.4, 75.1] (n = 747) | 62.9% [58.2, 67.4] (n = 790) | 5.5% [3.7, 8.1] (n = 747) | 0.7% [0.2, 2.0] (n = 747) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 490 | 450 | 70.2% [64.5, 75.3] (n = 450) | 60.4% [54.4, 66.2] (n = 490) | 87.6% [82.6, 91.2] (n = 450) | 12.9% [9.3, 17.5] (n = 450) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 584 | 483 | 70.2% [64.2, 75.5] (n = 483) | 64.6% [59.1, 69.6] (n = 584) | 48.0% [41.9, 54.2] (n = 483) | 9.7% [6.8, 13.8] (n = 483) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 572 | 474 | 69.4% [63.5, 74.7] (n = 474) | 60.5% [54.8, 65.9] (n = 572) | 82.9% [77.8, 87.0] (n = 474) | 12.9% [9.3, 17.5] (n = 474) | high |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 706 | 653 | 68.0% [63.0, 72.6] (n = 653) | 58.5% [53.4, 63.5] (n = 706) | 29.2% [24.8, 34.1] (n = 653) | 0.8% [0.3, 2.3] (n = 653) | high |
| beast_wild_boar | Beast | WEAK | 21 | 566 | 522 | 67.6% [61.9, 72.9] (n = 522) | 60.8% [55.4, 65.9] (n = 566) | 21.3% [16.6, 26.8] (n = 522) | 5.9% [3.7, 9.3] (n = 522) | high |
| ninja_mist_runner | Ninja | WEAK | 21 | 592 | 545 | 67.3% [61.8, 72.4] (n = 545) | 58.6% [53.4, 63.7] (n = 592) | 37.6% [32.1, 43.4] (n = 545) | 10.1% [7.1, 14.1] (n = 545) | high |
| dragon_scale_guard | Dragon | WEAK | 21 | 1652 | 1552 | 66.7% [63.4, 69.8] (n = 1552) | 61.3% [58.2, 64.3] (n = 1652) | 31.6% [28.3, 35.0] (n = 1552) | 4.3% [3.1, 5.9] (n = 1552) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 496 | 466 | 66.5% [60.2, 72.3] (n = 466) | 60.1% [54.5, 65.4] (n = 496) | 33.3% [27.4, 39.7] (n = 466) | 7.7% [5.0, 11.8] (n = 452) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1606 | 1320 | 65.7% [62.1, 69.1] (n = 1320) | 64.9% [61.9, 67.9] (n = 1606) | 30.9% [27.5, 34.5] (n = 1320) | 7.7% [5.9, 9.9] (n = 1320) | high |
| beast_cave_bear | Beast | WEAK | 21 | 614 | 561 | 65.6% [60.1, 70.7] (n = 561) | 59.1% [53.7, 64.3] (n = 614) | 72.7% [67.8, 77.1] (n = 561) | 8.9% [6.2, 12.6] (n = 561) | high |
| ninja_night_hawk | Ninja | WEAK | 22 | 714 | 680 | 65.1% [59.8, 70.2] (n = 680) | 62.3% [57.3, 67.1] (n = 714) | 28.7% [24.4, 33.3] (n = 680) | 1.3% [0.6, 3.0] (n = 680) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 1688 | 1393 | 65.1% [61.8, 68.3] (n = 1393) | 63.3% [60.4, 66.1] (n = 1688) | 72.5% [69.3, 75.5] (n = 1393) | 8.4% [6.6, 10.6] (n = 1393) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 662 | 620 | 64.8% [59.5, 69.9] (n = 620) | 64.8% [59.9, 69.4] (n = 662) | 29.4% [24.7, 34.5] (n = 620) | 5.8% [3.7, 8.9] (n = 620) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1598 | 1340 | 64.8% [61.3, 68.1] (n = 1340) | 65.1% [62.1, 68.0] (n = 1598) | 12.6% [10.4, 15.2] (n = 1340) | 4.4% [3.1, 6.2] (n = 1340) | high |
| undead_crypt_guard | Undead | WEAK | 22 | 680 | 636 | 63.5% [58.1, 68.6] (n = 636) | 60.3% [55.2, 65.2] (n = 680) | 3.5% [2.0, 6.0] (n = 636) | 0.5% [0.1, 1.8] (n = 636) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 596 | 504 | 62.5% [56.4, 68.2] (n = 504) | 59.7% [54.5, 64.7] (n = 596) | 66.5% [60.7, 71.8] (n = 504) | 14.3% [10.6, 18.9] (n = 504) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 560 | 459 | 62.1% [55.7, 68.1] (n = 459) | 54.6% [49.0, 60.1] (n = 560) | 93.9% [90.1, 96.3] (n = 459) | 13.3% [9.4, 18.4] (n = 459) | high |
| demon_cinder_fiend | Demon | WEAK | 21 | 608 | 507 | 61.5% [55.3, 67.4] (n = 507) | 60.0% [54.7, 65.1] (n = 608) | 31.8% [26.2, 37.9] (n = 507) | 6.9% [4.5, 10.5] (n = 507) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 586 | 495 | 61.4% [55.2, 67.3] (n = 495) | 53.6% [48.1, 59.0] (n = 586) | 30.7% [25.2, 36.8] (n = 495) | 15.8% [11.7, 20.9] (n = 495) | high |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 618 | 529 | 61.1% [55.1, 66.7] (n = 529) | 62.0% [57.0, 66.7] (n = 618) | 48.4% [43.0, 53.8] (n = 529) | 13.4% [10.0, 17.9] (n = 529) | high |
| pirate_salt_scout | Pirate | WEAK | 21 | 520 | 483 | 60.7% [54.6, 66.4] (n = 483) | 58.8% [53.1, 64.4] (n = 520) | 42.9% [36.7, 49.3] (n = 483) | 5.0% [3.0, 8.2] (n = 483) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 606 | 558 | 60.2% [54.6, 65.6] (n = 558) | 55.6% [50.4, 60.7] (n = 606) | 10.2% [7.2, 14.2] (n = 558) | 1.6% [0.7, 3.8] (n = 558) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 552 | 472 | 60.2% [54.1, 65.9] (n = 472) | 58.3% [52.8, 63.7] (n = 552) | 65.0% [59.5, 70.2] (n = 472) | 10.6% [7.4, 14.9] (n = 472) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 538 | 461 | 59.9% [53.6, 65.9] (n = 461) | 59.1% [53.5, 64.4] (n = 538) | 26.9% [21.4, 33.2] (n = 461) | 8.7% [5.7, 13.0] (n = 461) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 536 | 483 | 59.8% [53.7, 65.7] (n = 483) | 55.4% [49.6, 61.1] (n = 536) | 17.6% [13.3, 22.9] (n = 483) | 3.3% [1.8, 6.2] (n = 483) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 514 | 443 | 59.8% [53.4, 65.9] (n = 443) | 57.6% [52.1, 62.9] (n = 514) | 12.0% [8.2, 17.1] (n = 443) | 4.1% [2.2, 7.5] (n = 443) |  |
| undead_bone_archer | Undead | WEAK | 21 | 452 | 378 | 59.8% [52.4, 66.7] (n = 378) | 61.9% [55.9, 67.6] (n = 452) | 42.3% [35.0, 50.0] (n = 378) | 8.5% [5.3, 13.3] (n = 378) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1550 | 1303 | 58.9% [55.2, 62.4] (n = 1303) | 61.8% [58.7, 64.8] (n = 1550) | 19.9% [16.9, 23.2] (n = 1303) | 1.9% [1.1, 3.2] (n = 1303) | high |
| mech_gear_scout | Mech | WEAK | 21 | 530 | 447 | 58.8% [52.8, 64.7] (n = 447) | 57.9% [52.1, 63.6] (n = 530) | 73.8% [68.4, 78.6] (n = 447) | 5.4% [3.2, 9.0] (n = 447) |  |
| undead_restless_shade | Undead | WEAK | 21 | 542 | 439 | 58.3% [51.8, 64.5] (n = 439) | 51.7% [45.9, 57.4] (n = 542) | 75.6% [69.1, 81.1] (n = 439) | 9.8% [6.6, 14.2] (n = 439) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 550 | 459 | 58.2% [51.8, 64.3] (n = 459) | 62.4% [56.6, 67.8] (n = 550) | 26.1% [20.9, 32.2] (n = 459) | 6.5% [4.0, 10.5] (n = 459) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1586 | 1320 | 58.1% [54.4, 61.7] (n = 1320) | 61.3% [58.2, 64.4] (n = 1586) | 64.2% [60.1, 68.2] (n = 1320) | 8.9% [7.0, 11.3] (n = 1320) |  |
| mech_steam_golem | Mech | WEAK | 21 | 546 | 509 | 57.6% [51.2, 63.7] (n = 509) | 59.7% [53.9, 65.2] (n = 546) | 11.6% [8.4, 15.9] (n = 509) | 1.6% [0.7, 3.7] (n = 509) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 498 | 442 | 57.5% [51.2, 63.5] (n = 442) | 58.8% [53.4, 64.1] (n = 498) | 44.1% [37.9, 50.5] (n = 442) | 4.8% [2.7, 8.1] (n = 442) |  |
| undead_grave_digger | Undead | WEAK | 21 | 536 | 456 | 57.5% [51.2, 63.5] (n = 456) | 59.5% [54.0, 64.8] (n = 536) | 29.6% [24.0, 35.9] (n = 456) | 6.8% [4.2, 10.9] (n = 456) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 618 | 466 | 57.3% [51.0, 63.4] (n = 466) | 57.9% [52.8, 62.9] (n = 618) | 47.0% [40.9, 53.2] (n = 466) | 6.7% [4.1, 10.6] (n = 466) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 506 | 439 | 57.2% [50.7, 63.4] (n = 439) | 61.5% [55.9, 66.8] (n = 506) | 31.0% [25.2, 37.4] (n = 439) | 3.9% [2.1, 6.9] (n = 439) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1652 | 1382 | 56.6% [52.9, 60.2] (n = 1382) | 58.4% [55.3, 61.4] (n = 1652) | 23.7% [20.8, 26.9] (n = 1382) | 5.2% [3.8, 7.0] (n = 1382) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 566 | 502 | 56.0% [50.2, 61.6] (n = 502) | 57.6% [52.2, 62.8] (n = 566) | 5.0% [2.9, 8.3] (n = 502) | 1.8% [0.8, 4.2] (n = 502) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 544 | 469 | 55.9% [49.5, 62.0] (n = 469) | 57.0% [51.1, 62.7] (n = 544) | 33.9% [28.1, 40.3] (n = 469) | 3.0% [1.5, 5.8] (n = 469) |  |
| knight_iron_charger | Knight | WEAK | 21 | 510 | 440 | 55.7% [49.8, 61.4] (n = 440) | 58.0% [52.4, 63.5] (n = 510) | 7.7% [4.8, 12.2] (n = 440) | 0.9% [0.3, 2.8] (n = 440) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 558 | 471 | 55.6% [49.2, 61.8] (n = 471) | 59.1% [53.5, 64.5] (n = 558) | 77.3% [71.9, 81.9] (n = 471) | 8.9% [6.0, 13.0] (n = 471) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 952 | 561 | 55.3% [49.6, 60.7] (n = 561) | 54.5% [50.3, 58.7] (n = 952) | 52.8% [46.9, 58.5] (n = 561) | 20.9% [16.5, 26.0] (n = 561) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1564 | 1304 | 53.4% [49.7, 57.0] (n = 1304) | 58.8% [55.6, 61.9] (n = 1564) | 9.7% [7.6, 12.3] (n = 1304) | 2.4% [1.5, 3.8] (n = 1304) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1654 | 1367 | 53.3% [49.8, 56.9] (n = 1367) | 62.9% [59.8, 66.0] (n = 1654) | 21.1% [18.0, 24.5] (n = 1367) | 6.1% [4.6, 8.0] (n = 1367) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 542 | 480 | 53.1% [46.8, 59.4] (n = 480) | 57.0% [51.2, 62.6] (n = 542) | 20.8% [16.0, 26.6] (n = 480) | 4.6% [2.6, 8.0] (n = 480) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 508 | 360 | 52.5% [45.6, 59.3] (n = 360) | 59.4% [53.8, 64.8] (n = 508) | 15.6% [11.1, 21.4] (n = 360) | 3.9% [2.0, 7.5] (n = 360) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1698 | 1415 | 52.4% [49.0, 55.9] (n = 1415) | 62.9% [60.0, 65.7] (n = 1698) | 4.8% [3.5, 6.7] (n = 1415) | 0.4% [0.1, 1.1] (n = 1415) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1030 | 683 | 52.0% [46.9, 57.0] (n = 683) | 52.9% [48.9, 56.9] (n = 1030) | 96.9% [94.5, 98.3] (n = 683) | 15.9% [12.5, 20.0] (n = 673) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 512 | 342 | 51.5% [44.1, 58.8] (n = 342) | 57.2% [51.1, 63.1] (n = 512) | 31.9% [25.7, 38.8] (n = 342) | 8.5% [5.3, 13.4] (n = 342) |  |
| mage_battle_mage | Mage | WEAK | 21 | 516 | 452 | 51.1% [44.9, 57.2] (n = 452) | 55.2% [49.5, 60.9] (n = 516) | 29.0% [23.9, 34.6] (n = 452) | 4.6% [2.6, 8.0] (n = 452) |  |
| mage_ley_walker | Mage | WEAK | 21 | 548 | 471 | 51.0% [44.8, 57.1] (n = 471) | 53.1% [47.4, 58.7] (n = 548) | 6.4% [4.0, 10.1] (n = 471) | 0.2% [0.0, 1.2] (n = 471) |  |
| mage_star_sage | Mage | MODERATE | 20 | 402 | 284 | 50.4% [42.4, 58.3] (n = 284) | 50.5% [43.7, 57.3] (n = 402) | 43.3% [35.5, 51.5] (n = 284) | 11.6% [7.4, 17.8] (n = 284) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 580 | 501 | 49.7% [43.6, 55.8] (n = 501) | 54.7% [49.2, 60.0] (n = 580) | 9.6% [6.6, 13.7] (n = 501) | 1.2% [0.4, 3.5] (n = 501) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 306 | 185 | 49.2% [39.4, 59.0] (n = 185) | 43.1% [36.0, 50.6] (n = 306) | 81.1% [72.1, 87.6] (n = 185) | 18.4% [12.0, 27.1] (n = 185) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 362 | 222 | 49.1% [40.0, 58.3] (n = 222) | 48.9% [42.1, 55.7] (n = 362) | 74.3% [65.4, 81.6] (n = 222) | 10.8% [6.4, 17.7] (n = 222) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 280 | 188 | 48.9% [40.1, 57.9] (n = 188) | 46.8% [39.2, 54.6] (n = 280) | 92.6% [85.4, 96.3] (n = 188) | 27.1% [20.0, 35.7] (n = 188) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 440 | 303 | 46.5% [38.6, 54.7] (n = 303) | 50.2% [44.0, 56.4] (n = 440) | 27.4% [21.1, 34.7] (n = 303) | 9.2% [5.7, 14.6] (n = 303) |  |
| undead_gravebound_champion | Undead | STRONG | 18 | 210 | 143 | 46.2% [35.2, 57.5] (n = 143) | 35.2% [26.9, 44.6] (n = 210) | 86.0% [76.1, 92.2] (n = 143) | 33.6% [23.8, 44.9] (n = 143) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 378 | 268 | 45.1% [37.4, 53.1] (n = 268) | 52.4% [45.7, 59.0] (n = 378) | 51.5% [42.9, 60.0] (n = 268) | 17.9% [12.6, 24.8] (n = 268) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 180 | 141 | 44.0% [33.6, 54.9] (n = 141) | 26.1% [18.5, 35.5] (n = 180) | 94.3% [86.3, 97.8] (n = 141) | 39.0% [29.0, 50.1] (n = 141) |  |
| mech_signal_relay | Mech | WEAK | 21 | 582 | 368 | 43.8% [36.8, 50.9] (n = 368) | 55.7% [50.2, 61.0] (n = 582) | 28.5% [22.6, 35.3] (n = 368) | 5.2% [2.8, 9.2] (n = 368) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 264 | 164 | 42.7% [32.7, 53.3] (n = 164) | 40.9% [33.7, 48.5] (n = 264) | 87.8% [78.4, 93.4] (n = 164) | 17.7% [11.2, 26.9] (n = 164) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 908 | 629 | 42.4% [37.3, 47.8] (n = 629) | 48.2% [43.8, 52.7] (n = 908) | 26.9% [22.3, 32.0] (n = 629) | 6.2% [4.1, 9.3] (n = 629) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 394 | 268 | 42.2% [34.8, 49.9] (n = 268) | 49.0% [42.7, 55.3] (n = 394) | 26.5% [19.7, 34.6] (n = 268) | 4.9% [2.3, 9.9] (n = 268) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 298 | 197 | 42.1% [33.0, 51.9] (n = 197) | 42.3% [35.2, 49.7] (n = 298) | 58.4% [48.4, 67.7] (n = 197) | 12.7% [7.5, 20.6] (n = 197) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 292 | 197 | 42.1% [33.1, 51.8] (n = 197) | 36.6% [29.6, 44.3] (n = 292) | 52.8% [43.4, 62.0] (n = 197) | 9.1% [5.1, 15.9] (n = 197) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 298 | 189 | 41.8% [32.3, 51.9] (n = 189) | 46.6% [39.0, 54.5] (n = 298) | 98.9% [94.2, 99.8] (n = 189) | 14.8% [9.3, 22.7] (n = 189) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 286 | 189 | 41.8% [32.9, 51.3] (n = 189) | 47.2% [39.7, 54.9] (n = 286) | 43.9% [34.4, 53.9] (n = 189) | 20.1% [13.4, 29.1] (n = 189) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 406 | 261 | 41.8% [34.1, 49.9] (n = 261) | 50.0% [43.8, 56.2] (n = 406) | 29.1% [22.0, 37.5] (n = 261) | 6.1% [3.2, 11.5] (n = 261) |  |
| beast_silverback | Beast | MODERATE | 20 | 394 | 266 | 41.7% [33.9, 50.0] (n = 266) | 48.2% [41.4, 55.1] (n = 394) | 38.0% [30.3, 46.2] (n = 266) | 8.6% [5.1, 14.3] (n = 266) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 298 | 197 | 41.6% [32.5, 51.3] (n = 197) | 50.7% [43.0, 58.3] (n = 298) | 62.9% [53.6, 71.4] (n = 197) | 15.2% [9.8, 22.8] (n = 197) |  |
| mech_logic_core | Mech | MODERATE | 20 | 388 | 252 | 41.3% [32.9, 50.2] (n = 252) | 49.5% [42.4, 56.6] (n = 388) | 48.0% [39.3, 56.9] (n = 252) | 7.9% [4.6, 13.4] (n = 252) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 196 | 148 | 41.2% [30.8, 52.4] (n = 148) | 28.6% [20.8, 37.9] (n = 196) | 97.3% [90.7, 99.3] (n = 148) | 33.1% [23.6, 44.3] (n = 148) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 188 | 141 | 41.1% [30.6, 52.5] (n = 141) | 28.2% [20.1, 38.0] (n = 188) | 98.6% [92.4, 99.7] (n = 141) | 27.7% [18.9, 38.5] (n = 141) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 326 | 248 | 41.1% [33.3, 49.5] (n = 248) | 43.3% [36.3, 50.5] (n = 326) | 33.5% [25.9, 42.0] (n = 248) | 6.0% [3.1, 11.4] (n = 248) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 352 | 254 | 40.9% [33.2, 49.2] (n = 254) | 46.6% [39.9, 53.4] (n = 352) | 35.0% [26.4, 44.8] (n = 254) | 5.9% [2.8, 12.0] (n = 254) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 270 | 171 | 40.9% [31.8, 50.8] (n = 171) | 41.1% [33.7, 48.9] (n = 270) | 95.3% [88.5, 98.2] (n = 171) | 12.4% [7.3, 20.5] (n = 169) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 196 | 132 | 40.9% [30.0, 52.9] (n = 132) | 33.2% [24.4, 43.3] (n = 196) | 84.8% [74.8, 91.3] (n = 132) | 22.0% [14.0, 32.7] (n = 132) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 170 | 125 | 40.8% [29.8, 52.8] (n = 125) | 32.9% [24.0, 43.3] (n = 170) | 100.0% [97.0, 100.0] (n = 125) | 23.2% [14.7, 34.6] (n = 125) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 288 | 162 | 40.7% [30.9, 51.4] (n = 162) | 42.4% [34.7, 50.4] (n = 288) | 59.3% [48.7, 69.0] (n = 162) | 24.1% [16.3, 34.0] (n = 162) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 212 | 148 | 40.5% [30.1, 51.9] (n = 148) | 32.1% [23.6, 42.0] (n = 212) | 84.5% [74.6, 90.9] (n = 148) | 22.3% [14.4, 32.9] (n = 148) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 280 | 169 | 39.6% [29.9, 50.2] (n = 169) | 43.9% [36.5, 51.6] (n = 280) | 82.8% [73.0, 89.6] (n = 169) | 13.0% [7.5, 21.6] (n = 169) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 254 | 158 | 39.2% [29.4, 50.0] (n = 158) | 36.2% [28.3, 45.0] (n = 254) | 48.7% [38.4, 59.2] (n = 158) | 10.8% [5.8, 19.2] (n = 158) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 270 | 179 | 39.1% [29.7, 49.4] (n = 179) | 51.5% [43.6, 59.3] (n = 270) | 43.6% [34.0, 53.7] (n = 179) | 8.4% [4.2, 15.9] (n = 179) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 324 | 205 | 39.0% [29.8, 49.1] (n = 205) | 48.8% [41.4, 56.2] (n = 324) | 91.7% [84.9, 95.6] (n = 205) | 9.8% [5.6, 16.4] (n = 205) |  |
| demon_soul_taker | Demon | STRONG | 18 | 254 | 190 | 38.9% [29.8, 49.0] (n = 190) | 35.0% [27.3, 43.6] (n = 254) | 91.6% [84.3, 95.6] (n = 190) | 23.2% [15.9, 32.4] (n = 190) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 394 | 272 | 38.6% [30.9, 46.9] (n = 272) | 52.0% [45.4, 58.6] (n = 394) | 2.9% [1.1, 7.3] (n = 272) | 2.2% [0.8, 6.3] (n = 272) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 230 | 195 | 38.5% [29.6, 48.2] (n = 195) | 35.2% [27.2, 44.2] (n = 230) | 35.4% [26.3, 45.6] (n = 195) | 6.7% [3.3, 13.1] (n = 195) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 274 | 171 | 38.0% [28.9, 48.0] (n = 171) | 42.0% [34.3, 50.0] (n = 274) | 93.0% [85.5, 96.8] (n = 171) | 16.4% [10.4, 24.9] (n = 171) |  |
| beast_den_mother | Beast | MODERATE | 20 | 416 | 281 | 37.7% [30.5, 45.5] (n = 281) | 47.6% [41.0, 54.3] (n = 416) | 34.9% [27.1, 43.5] (n = 281) | 2.9% [1.2, 6.7] (n = 279) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 196 | 136 | 37.5% [27.2, 49.0] (n = 136) | 20.9% [14.3, 29.5] (n = 196) | 95.6% [87.8, 98.5] (n = 136) | 33.1% [23.3, 44.5] (n = 136) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 360 | 242 | 37.2% [29.4, 45.7] (n = 242) | 49.7% [42.8, 56.7] (n = 360) | 91.7% [85.6, 95.4] (n = 242) | 11.6% [7.3, 17.9] (n = 242) |  |
| mage_storm_caller | Mage | STRONG | 18 | 186 | 127 | 37.0% [26.3, 49.2] (n = 127) | 28.0% [20.2, 37.3] (n = 186) | 89.8% [80.1, 95.0] (n = 127) | 24.4% [15.8, 35.7] (n = 127) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 264 | 220 | 36.8% [28.7, 45.8] (n = 220) | 39.4% [32.0, 47.3] (n = 264) | 99.1% [95.0, 99.8] (n = 220) | 9.2% [5.2, 15.8] (n = 218) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 388 | 238 | 36.1% [28.3, 44.8] (n = 238) | 42.5% [35.6, 49.7] (n = 388) | 19.3% [13.4, 27.1] (n = 238) | 0.8% [0.2, 3.0] (n = 238) | low |
| demon_dread_marquis | Demon | STRONG | 18 | 214 | 164 | 36.0% [26.7, 46.5] (n = 164) | 31.8% [23.9, 40.9] (n = 214) | 96.3% [89.8, 98.7] (n = 164) | 15.2% [9.5, 23.6] (n = 164) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 922 | 595 | 35.8% [30.7, 41.2] (n = 595) | 47.0% [42.7, 51.3] (n = 922) | 32.4% [27.4, 37.9] (n = 595) | 4.1% [2.4, 6.9] (n = 535) | low |
| knight_silver_templar | Knight | MODERATE | 19 | 714 | 531 | 35.8% [30.4, 41.5] (n = 531) | 37.8% [33.2, 42.7] (n = 714) | 47.1% [41.2, 53.0] (n = 531) | 8.7% [5.9, 12.5] (n = 531) | low |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 202 | 142 | 35.2% [25.3, 46.6] (n = 142) | 28.7% [20.9, 38.0] (n = 202) | 95.8% [88.4, 98.5] (n = 142) | 29.8% [20.6, 41.0] (n = 141) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 678 | 462 | 35.1% [29.3, 41.3] (n = 462) | 41.2% [36.3, 46.2] (n = 678) | 99.4% [97.5, 99.8] (n = 462) | 20.6% [16.0, 26.0] (n = 462) | low |
| beast_woolly_mammoth | Beast | STRONG | 18 | 218 | 158 | 34.8% [25.2, 45.8] (n = 158) | 33.9% [25.8, 43.1] (n = 218) | 34.2% [24.3, 45.7] (n = 158) | 13.9% [8.1, 23.0] (n = 158) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 198 | 144 | 34.7% [24.7, 46.2] (n = 144) | 25.8% [18.1, 35.3] (n = 198) | 87.5% [77.9, 93.3] (n = 144) | 29.2% [20.0, 40.4] (n = 144) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 288 | 202 | 34.7% [26.6, 43.7] (n = 202) | 46.5% [39.0, 54.3] (n = 288) | 43.6% [34.5, 53.1] (n = 202) | 18.8% [12.6, 27.1] (n = 202) | low |
| mage_chronomancer | Mage | STRONG | 17 | 186 | 145 | 34.5% [24.8, 45.6] (n = 145) | 23.1% [16.1, 32.1] (n = 186) | 94.5% [86.7, 97.8] (n = 145) | 24.1% [16.1, 34.5] (n = 145) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 988 | 642 | 34.4% [29.7, 39.5] (n = 642) | 46.3% [42.2, 50.3] (n = 988) | 23.7% [19.4, 28.5] (n = 642) | 5.8% [3.8, 8.7] (n = 642) | low |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 264 | 157 | 34.4% [25.1, 45.1] (n = 157) | 43.9% [36.0, 52.2] (n = 264) | 21.0% [13.6, 31.0] (n = 157) | 2.5% [0.7, 8.7] (n = 157) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 175 | 34.3% [25.5, 44.3] (n = 175) | 46.7% [38.9, 54.7] (n = 272) | 22.9% [15.5, 32.4] (n = 175) | 2.9% [0.9, 8.4] (n = 175) | low |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 688 | 502 | 34.3% [28.9, 40.1] (n = 502) | 35.9% [31.4, 40.7] (n = 688) | 96.4% [93.4, 98.1] (n = 502) | 12.5% [9.2, 17.0] (n = 502) | low |
| undead_plague_bearer | Undead | MODERATE | 19 | 250 | 155 | 34.2% [24.7, 45.2] (n = 155) | 43.2% [34.9, 51.9] (n = 250) | 91.0% [82.5, 95.6] (n = 155) | 15.5% [9.6, 24.1] (n = 155) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 336 | 254 | 33.9% [26.4, 42.2] (n = 254) | 43.2% [36.1, 50.5] (n = 336) | 93.7% [88.0, 96.8] (n = 254) | 10.6% [6.5, 16.9] (n = 254) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 188 | 136 | 33.8% [24.0, 45.2] (n = 136) | 30.3% [22.2, 39.9] (n = 188) | 97.1% [89.9, 99.2] (n = 136) | 22.8% [14.7, 33.7] (n = 136) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 164 | 125 | 33.6% [23.3, 45.8] (n = 125) | 23.8% [16.0, 33.8] (n = 164) | 90.4% [80.6, 95.5] (n = 125) | 31.2% [21.3, 43.2] (n = 125) |  |
| mage_hex_binder | Mage | MODERATE | 19 | 304 | 186 | 33.3% [25.2, 42.6] (n = 186) | 36.5% [29.5, 44.1] (n = 304) | 100.0% [98.0, 100.0] (n = 186) | 7.1% [3.7, 13.2] (n = 184) | low |
| undead_grave_warden | Undead | STRONG | 18 | 166 | 118 | 33.1% [22.5, 45.6] (n = 118) | 32.5% [23.4, 43.2] (n = 166) | 91.5% [81.8, 96.3] (n = 118) | 14.4% [7.8, 25.2] (n = 118) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 154 | 112 | 33.0% [22.3, 45.9] (n = 112) | 22.7% [15.0, 32.8] (n = 154) | 92.0% [82.3, 96.6] (n = 112) | 21.4% [12.9, 33.4] (n = 112) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 308 | 224 | 33.0% [25.7, 41.3] (n = 224) | 41.2% [33.9, 48.9] (n = 308) | 83.0% [74.1, 89.3] (n = 224) | 31.1% [23.0, 40.6] (n = 222) | low |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 282 | 188 | 33.0% [24.3, 43.0] (n = 188) | 38.3% [31.1, 46.1] (n = 282) | 41.0% [31.5, 51.2] (n = 188) | 10.6% [6.0, 18.1] (n = 188) | low |
| demon_pact_broker | Demon | MODERATE | 19 | 306 | 177 | 32.8% [24.0, 42.9] (n = 177) | 36.6% [29.8, 44.0] (n = 306) | 96.6% [90.5, 98.8] (n = 177) | 11.9% [7.1, 19.2] (n = 177) | low |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 166 | 129 | 32.6% [22.9, 44.0] (n = 129) | 33.7% [24.9, 43.9] (n = 166) | 93.0% [84.4, 97.0] (n = 129) | 18.6% [11.3, 29.1] (n = 129) | low |
| mech_field_engineer | Mech | MODERATE | 19 | 244 | 154 | 32.5% [23.2, 43.4] (n = 154) | 36.1% [28.1, 44.9] (n = 244) | 47.4% [36.6, 58.4] (n = 154) | 7.8% [3.7, 15.5] (n = 154) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 198 | 148 | 32.4% [23.0, 43.6] (n = 148) | 22.2% [15.0, 31.6] (n = 198) | 95.3% [88.2, 98.2] (n = 148) | 29.1% [20.1, 40.0] (n = 148) | low |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 284 | 190 | 32.1% [24.0, 41.5] (n = 190) | 45.1% [37.4, 53.0] (n = 284) | 97.9% [92.6, 99.4] (n = 190) | 10.0% [5.5, 17.6] (n = 190) | low |
| beast_howling_warg | Beast | MODERATE | 19 | 280 | 187 | 32.1% [23.7, 41.8] (n = 187) | 37.1% [29.9, 45.0] (n = 280) | 20.9% [13.9, 30.1] (n = 187) | 2.1% [0.6, 7.5] (n = 187) | low |
| beast_sabertooth | Beast | MODERATE | 19 | 294 | 205 | 31.7% [23.9, 40.7] (n = 205) | 45.2% [37.4, 53.3] (n = 294) | 35.1% [26.8, 44.4] (n = 205) | 6.8% [3.5, 13.0] (n = 205) | low |
| undead_banshee | Undead | STRONG | 18 | 214 | 161 | 31.7% [22.8, 42.2] (n = 161) | 29.0% [21.5, 37.7] (n = 214) | 94.4% [87.5, 97.6] (n = 161) | 16.1% [9.8, 25.5] (n = 161) | low |
| knight_bastion_warden | Knight | STRONG | 18 | 568 | 417 | 31.4% [25.4, 38.1] (n = 417) | 29.6% [24.7, 35.0] (n = 568) | 36.9% [30.7, 43.7] (n = 417) | 15.1% [10.9, 20.6] (n = 417) | low |
| samurai_echo_blade | Samurai | MODERATE | 19 | 320 | 211 | 31.3% [23.5, 40.3] (n = 211) | 33.4% [26.9, 40.6] (n = 320) | 32.7% [24.2, 42.5] (n = 211) | 7.1% [3.7, 13.1] (n = 211) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 166 | 128 | 31.3% [21.3, 43.3] (n = 128) | 25.3% [17.3, 35.5] (n = 166) | 95.3% [87.1, 98.4] (n = 128) | 22.7% [14.5, 33.7] (n = 128) | low |
| undead_ghoul | Undead | MODERATE | 19 | 286 | 217 | 30.9% [22.9, 40.2] (n = 217) | 39.5% [32.3, 47.2] (n = 286) | 96.3% [90.9, 98.6] (n = 217) | 12.4% [7.6, 19.8] (n = 217) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 210 | 156 | 30.8% [21.8, 41.5] (n = 156) | 22.9% [16.1, 31.4] (n = 210) | 100.0% [97.6, 100.0] (n = 156) | 21.8% [14.2, 31.9] (n = 156) | low |
| mage_null_weaver | Mage | MODERATE | 19 | 292 | 164 | 30.5% [21.9, 40.6] (n = 164) | 35.6% [28.5, 43.4] (n = 292) | 45.7% [35.2, 56.6] (n = 164) | 4.9% [2.0, 11.3] (n = 164) | low |
| demon_night_terror | Demon | MODERATE | 19 | 292 | 203 | 30.0% [22.4, 39.0] (n = 203) | 45.9% [38.3, 53.6] (n = 292) | 25.1% [17.5, 34.7] (n = 203) | 6.9% [3.6, 12.9] (n = 203) | low |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 204 | 144 | 29.9% [20.8, 40.8] (n = 144) | 28.9% [21.5, 37.7] (n = 204) | 93.8% [86.0, 97.3] (n = 144) | 18.8% [11.7, 28.6] (n = 144) | low |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 192 | 149 | 29.5% [20.7, 40.3] (n = 149) | 17.7% [11.4, 26.5] (n = 192) | 94.6% [87.0, 97.9] (n = 149) | 21.5% [14.0, 31.6] (n = 149) | low |
| undead_revenant | Undead | MODERATE | 19 | 272 | 167 | 29.3% [20.5, 40.1] (n = 167) | 42.6% [34.8, 50.9] (n = 272) | 21.6% [14.2, 31.4] (n = 167) | 6.6% [3.0, 13.9] (n = 167) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 204 | 176 | 29.0% [20.7, 39.0] (n = 176) | 20.6% [14.0, 29.2] (n = 204) | 92.0% [84.5, 96.1] (n = 176) | 26.1% [18.3, 35.9] (n = 176) | low |
| mech_siege_frame | Mech | STRONG | 18 | 212 | 159 | 28.9% [20.3, 39.5] (n = 159) | 29.2% [21.5, 38.4] (n = 212) | 61.6% [50.6, 71.5] (n = 159) | 12.6% [7.0, 21.6] (n = 159) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 648 | 505 | 28.9% [23.7, 34.7] (n = 505) | 29.8% [25.2, 34.8] (n = 648) | 100.0% [99.2, 100.0] (n = 505) | 15.5% [11.3, 20.7] (n = 440) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 168 | 143 | 28.7% [19.7, 39.8] (n = 143) | 23.8% [16.0, 33.8] (n = 168) | 92.3% [84.0, 96.5] (n = 143) | 18.2% [11.2, 28.1] (n = 143) | low |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 260 | 176 | 28.4% [20.5, 38.0] (n = 176) | 37.3% [30.1, 45.1] (n = 260) | 48.9% [38.8, 59.0] (n = 176) | 6.3% [3.0, 12.6] (n = 176) | low |
| undead_wraith | Undead | MODERATE | 19 | 294 | 187 | 28.3% [20.6, 37.6] (n = 187) | 36.4% [29.5, 43.9] (n = 294) | 47.6% [38.1, 57.3] (n = 187) | 8.6% [4.5, 15.7] (n = 187) | low |
| spirit_wind_kami | Spirit | STRONG | 18 | 222 | 188 | 28.2% [19.9, 38.3] (n = 188) | 24.8% [18.3, 32.7] (n = 222) | 92.6% [85.4, 96.4] (n = 188) | 16.0% [9.7, 25.2] (n = 188) | low |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 290 | 192 | 28.1% [20.4, 37.3] (n = 192) | 39.0% [31.4, 47.1] (n = 290) | 34.9% [25.9, 45.2] (n = 192) | 11.5% [6.6, 19.1] (n = 192) | low |
| knight_gate_breaker | Knight | MODERATE | 19 | 268 | 178 | 28.1% [20.5, 37.1] (n = 178) | 38.4% [31.0, 46.5] (n = 268) | 39.3% [30.4, 49.0] (n = 178) | 6.2% [2.9, 12.8] (n = 178) | low |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 168 | 125 | 28.0% [18.6, 39.8] (n = 125) | 19.6% [13.0, 28.7] (n = 168) | 96.8% [89.1, 99.1] (n = 125) | 33.3% [23.0, 45.5] (n = 120) | low |
| beast_alpha_wolf | Beast | STRONG | 18 | 194 | 143 | 28.0% [19.0, 39.1] (n = 143) | 35.1% [26.1, 45.2] (n = 194) | 42.0% [31.1, 53.6] (n = 143) | 7.0% [3.2, 14.8] (n = 143) | low |
| celestial_choir_herald | Celestial | STRONG | 18 | 218 | 155 | 27.7% [19.3, 38.2] (n = 155) | 31.2% [23.4, 40.3] (n = 218) | 72.3% [61.6, 80.9] (n = 155) | 11.0% [5.9, 19.5] (n = 155) | low |
| celestial_radiant_archon | Celestial | STRONG | 18 | 228 | 166 | 27.7% [19.5, 37.8] (n = 166) | 32.9% [25.1, 41.8] (n = 228) | 95.8% [89.4, 98.4] (n = 166) | 10.4% [5.6, 18.3] (n = 164) | low |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 304 | 213 | 27.2% [19.8, 36.2] (n = 213) | 33.9% [26.9, 41.7] (n = 304) | 21.6% [14.5, 30.8] (n = 213) | 2.8% [1.0, 7.8] (n = 213) | low |
| mech_assimilator | Mech | STRONG | 18 | 202 | 160 | 26.9% [18.7, 37.0] (n = 160) | 25.2% [18.1, 34.1] (n = 202) | 91.3% [83.0, 95.7] (n = 160) | 17.5% [11.1, 26.5] (n = 160) | low |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 188 | 153 | 26.8% [18.2, 37.6] (n = 153) | 27.7% [19.7, 37.3] (n = 188) | 96.1% [89.1, 98.7] (n = 153) | 22.9% [14.9, 33.4] (n = 153) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 314 | 202 | 26.7% [18.9, 36.3] (n = 202) | 34.4% [27.6, 41.9] (n = 314) | 39.1% [30.4, 48.5] (n = 202) | 8.4% [4.6, 14.9] (n = 202) | low |
| mage_flame_weaver | Mage | MODERATE | 19 | 276 | 221 | 26.7% [19.4, 35.6] (n = 221) | 36.6% [29.1, 44.8] (n = 276) | 27.6% [20.3, 36.3] (n = 221) | 1.4% [0.4, 5.0] (n = 221) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 278 | 157 | 26.1% [17.9, 36.4] (n = 157) | 41.4% [34.1, 49.1] (n = 278) | 40.8% [30.6, 51.8] (n = 157) | 6.4% [2.7, 14.1] (n = 157) | low |
| mech_power_converter | Mech | MODERATE | 19 | 254 | 155 | 25.8% [17.5, 36.3] (n = 155) | 34.3% [27.0, 42.4] (n = 254) | 45.8% [35.6, 56.4] (n = 155) | 9.7% [4.6, 19.1] (n = 155) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 634 | 465 | 25.6% [20.6, 31.3] (n = 465) | 23.2% [19.0, 27.9] (n = 634) | 40.9% [34.8, 47.2] (n = 465) | 9.2% [6.2, 13.6] (n = 465) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 194 | 137 | 25.5% [16.9, 36.7] (n = 137) | 24.2% [16.9, 33.5] (n = 194) | 96.4% [89.4, 98.8] (n = 137) | 13.1% [7.2, 22.7] (n = 137) | low |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 212 | 153 | 25.5% [17.5, 35.6] (n = 153) | 34.9% [26.8, 44.0] (n = 212) | 36.6% [26.8, 47.7] (n = 153) | 5.9% [2.6, 12.7] (n = 153) | low |
| samurai_stance_master | Samurai | MODERATE | 19 | 294 | 177 | 25.4% [17.8, 35.0] (n = 177) | 41.2% [34.1, 48.6] (n = 294) | 38.4% [29.7, 47.9] (n = 177) | 6.4% [2.9, 13.3] (n = 173) | low |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 184 | 143 | 25.2% [16.8, 36.0] (n = 143) | 26.6% [19.0, 36.0] (n = 184) | 88.8% [79.4, 94.2] (n = 143) | 15.4% [9.1, 24.8] (n = 143) | low |
| demon_hellfire_warlock | Demon | STRONG | 17 | 200 | 152 | 25.0% [17.0, 35.1] (n = 152) | 24.5% [17.5, 33.1] (n = 200) | 94.7% [87.2, 97.9] (n = 152) | 19.1% [12.2, 28.7] (n = 152) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 160 | 112 | 25.0% [15.9, 37.0] (n = 112) | 20.6% [13.4, 30.5] (n = 160) | 94.6% [85.4, 98.2] (n = 112) | 11.6% [5.9, 21.7] (n = 112) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 192 | 152 | 25.0% [16.8, 35.5] (n = 152) | 21.9% [14.9, 30.9] (n = 192) | 96.1% [89.0, 98.6] (n = 152) | 23.0% [15.3, 33.2] (n = 152) | low |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 338 | 212 | 24.5% [17.6, 33.2] (n = 212) | 40.8% [33.9, 48.2] (n = 338) | 15.6% [9.9, 23.6] (n = 212) | 4.7% [2.1, 10.2] (n = 212) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 210 | 149 | 22.8% [14.9, 33.3] (n = 149) | 24.3% [17.4, 32.9] (n = 210) | 36.9% [27.2, 47.9] (n = 149) | 6.7% [2.9, 14.8] (n = 149) | low |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 180 | 128 | 22.7% [14.3, 33.9] (n = 128) | 25.0% [17.5, 34.4] (n = 180) | 93.8% [85.0, 97.5] (n = 128) | 19.5% [11.9, 30.4] (n = 128) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 196 | 148 | 20.9% [13.3, 31.5] (n = 148) | 17.3% [11.0, 26.3] (n = 196) | 95.9% [88.7, 98.6] (n = 148) | 18.2% [11.1, 28.5] (n = 148) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 212 | 153 | 20.9% [13.5, 30.9] (n = 153) | 30.7% [22.9, 39.7] (n = 212) | 17.6% [10.4, 28.4] (n = 153) | 5.2% [2.0, 12.7] (n = 153) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 192 | 143 | 20.3% [12.9, 30.4] (n = 143) | 24.5% [17.2, 33.5] (n = 192) | 72.0% [60.9, 81.0] (n = 143) | 8.4% [4.0, 16.7] (n = 143) | low |
| mage_alchemist | Mage | STRONG | 18 | 208 | 155 | 20.0% [12.9, 29.7] (n = 155) | 24.0% [17.1, 32.6] (n = 208) | 98.7% [93.0, 99.8] (n = 155) | 14.2% [8.4, 22.9] (n = 155) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 186 | 143 | 17.5% [10.5, 27.8] (n = 143) | 22.6% [15.4, 31.8] (n = 186) | 100.0% [97.4, 100.0] (n = 143) | 11.9% [6.3, 21.2] (n = 143) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 168 | 131 | 14.5% [8.0, 24.8] (n = 131) | 24.4% [16.7, 34.2] (n = 168) | 96.9% [89.5, 99.2] (n = 131) | 6.1% [2.4, 14.7] (n = 131) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 182 | 148 | 11.5% [6.1, 20.6] (n = 148) | 16.5% [10.4, 25.2] (n = 182) | 100.0% [97.5, 100.0] (n = 148) | 6.2% [2.6, 13.9] (n = 146) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 180 | 128 | 10.9% [5.5, 20.5] (n = 128) | 18.3% [11.6, 27.8] (n = 180) | 26.6% [17.3, 38.4] (n = 128) | 4.7% [1.8, 11.9] (n = 128) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 192 | 163 | 8.0% [3.9, 15.7] (n = 163) | 21.4% [14.5, 30.3] (n = 192) | 100.0% [97.7, 100.0] (n = 163) | 2.5% [0.7, 8.5] (n = 163) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 728 | 66.3% [61.5, 70.9] (n = 728) | 14.8% [11.7, 18.7] (n = 728) |
| awakening | universal | 835 | 57.7% [53.0, 62.3] (n = 835) | 8.6% [6.4, 11.5] (n = 835) |
| battle-hymn | universal | 1040 | 56.4% [52.4, 60.4] (n = 1040) | 11.3% [8.9, 14.2] (n = 1040) |
| beast-feral-rage | Beast | 87 | 73.6% [59.4, 84.1] (n = 87) | 37.9% [25.9, 51.7] (n = 87) |
| beast-pack-call | Beast | 89 | 58.4% [44.6, 71.1] (n = 89) | 28.1% [17.4, 42.0] (n = 89) |
| beast-savage-bite | Beast | 69 | 53.6% [37.8, 68.7] (n = 69) | 17.4% [8.5, 32.3] (n = 69) |
| berserker-draught | universal | 703 | 59.5% [54.6, 64.1] (n = 703) | 14.5% [11.3, 18.4] (n = 703) |
| celestial-divine-blessing | Celestial | 92 | 64.1% [49.8, 76.3] (n = 92) | 29.3% [18.3, 43.6] (n = 92) |
| celestial-last-light | Celestial | 68 | 54.4% [38.8, 69.2] (n = 68) | 23.5% [12.8, 39.3] (n = 68) |
| celestial-purify | Celestial | 100 | 29.0% [18.5, 42.4] (n = 100) | 15.0% [7.9, 26.6] (n = 100) |
| demon-blood-pact | Demon | 70 | 60.0% [44.4, 73.8] (n = 70) | 45.7% [31.1, 61.1] (n = 70) |
| demon-damnation | Demon | 69 | 33.3% [20.3, 49.5] (n = 69) | 9.5% [3.6, 22.8] (n = 63) |
| demon-hex-of-ruin | Demon | 92 | 68.5% [54.3, 79.9] (n = 92) | 30.4% [19.3, 44.5] (n = 92) |
| dragon-dragonfire | Dragon | 95 | 58.9% [44.7, 71.8] (n = 95) | 17.9% [9.6, 30.9] (n = 95) |
| dragon-dragonscale | Dragon | 86 | 55.8% [40.7, 69.9] (n = 86) | 22.1% [12.4, 36.3] (n = 86) |
| dragon-tyrants-roar | Dragon | 94 | 45.7% [32.8, 59.2] (n = 94) | 18.1% [9.7, 31.2] (n = 94) |
| dual-momentum | universal | 2652 | 78.1% [75.8, 80.1] (n = 2652) | 23.3% [21.2, 25.4] (n = 2652) |
| equal-footing | universal | 780 | 52.4% [47.7, 57.2] (n = 780) | 19.4% [15.9, 23.5] (n = 778) |
| eye-of-calm | universal | 1032 | 49.6% [45.5, 53.8] (n = 1032) | 12.6% [10.0, 15.7] (n = 922) |
| flame-blade | universal | 717 | 73.2% [68.5, 77.5] (n = 717) | 19.1% [15.4, 23.5] (n = 717) |
| focus | universal | 770 | 64.9% [60.1, 69.5] (n = 770) | 16.8% [13.5, 20.6] (n = 770) |
| hex-of-weakness | universal | 750 | 67.6% [63.1, 71.8] (n = 750) | 13.9% [10.9, 17.5] (n = 750) |
| iron-fortress | universal | 750 | 70.3% [65.6, 74.5] (n = 750) | 21.2% [17.4, 25.6] (n = 750) |
| knight-aegis | Knight | 74 | 33.8% [20.8, 49.8] (n = 74) | 10.8% [4.3, 24.7] (n = 74) |
| knight-hold-the-line | Knight | 85 | 56.5% [41.8, 70.1] (n = 85) | 24.7% [14.4, 39.1] (n = 85) |
| knight-rally-banner | Knight | 76 | 55.3% [39.6, 70.0] (n = 76) | 22.4% [12.2, 37.5] (n = 76) |
| lightning-dash | universal | 826 | 71.5% [67.2, 75.6] (n = 826) | 23.8% [20.1, 28.0] (n = 826) |
| mage-arcane-surge | Mage | 107 | 57.0% [43.7, 69.3] (n = 107) | 33.6% [22.3, 47.3] (n = 107) |
| mage-counterspell | Mage | 63 | 52.4% [35.8, 68.4] (n = 63) | 15.9% [7.0, 32.2] (n = 63) |
| mage-transmutation | Mage | 62 | 38.7% [23.7, 56.2] (n = 62) | 12.9% [5.1, 28.9] (n = 62) |
| mech-adaptive-shift | Mech | 104 | 30.8% [20.1, 44.0] (n = 104) | 18.3% [10.2, 30.7] (n = 104) |
| mech-countermeasure | Mech | 90 | 38.9% [26.2, 53.3] (n = 90) | 24.4% [13.7, 39.8] (n = 90) |
| mech-overclock | Mech | 72 | 59.7% [43.7, 73.9] (n = 72) | 22.2% [11.7, 38.1] (n = 72) |
| mirror-curse | universal | 694 | 54.3% [49.0, 59.5] (n = 694) | 11.5% [8.7, 15.2] (n = 694) |
| ninja-assassins-mark | Ninja | 63 | 60.3% [44.5, 74.2] (n = 63) | 20.6% [10.5, 36.7] (n = 63) |
| ninja-shadow-feint | Ninja | 72 | 47.2% [32.0, 63.0] (n = 72) | 33.3% [20.2, 49.7] (n = 72) |
| ninja-smoke-screen | Ninja | 76 | 53.9% [38.7, 68.4] (n = 76) | 18.4% [9.5, 32.6] (n = 76) |
| pirate-broadside | Pirate | 71 | 56.3% [40.6, 70.9] (n = 71) | 15.5% [7.4, 29.5] (n = 71) |
| pirate-plunder | Pirate | 57 | 63.2% [45.3, 78.0] (n = 57) | 36.8% [22.0, 54.7] (n = 57) |
| pirate-victory-rum | Pirate | 68 | 51.5% [35.1, 67.5] (n = 68) | 33.8% [21.0, 49.6] (n = 68) |
| provoke | universal | 1092 | 45.4% [41.4, 49.5] (n = 1092) | 16.7% [13.8, 19.9] (n = 1092) |
| rebound | universal | 1025 | 53.7% [49.5, 57.7] (n = 1025) | 6.0% [4.3, 8.3] (n = 1025) |
| reckless-charge | universal | 773 | 45.7% [41.2, 50.2] (n = 773) | 27.6% [23.5, 32.0] (n = 773) |
| samurai-focused-strike | Samurai | 70 | 47.1% [32.5, 62.3] (n = 70) | 14.3% [6.6, 28.4] (n = 70) |
| samurai-perfect-parry | Samurai | 64 | 45.3% [29.9, 61.7] (n = 64) | 15.6% [7.2, 30.8] (n = 64) |
| samurai-unwavering-blade | Samurai | 71 | 53.5% [38.4, 68.0] (n = 71) | 25.4% [14.5, 40.5] (n = 71) |
| second-wind | universal | 1091 | 60.9% [56.9, 64.7] (n = 1091) | 15.2% [12.6, 18.3] (n = 1091) |
| silencing-seal | universal | 832 | 57.8% [53.1, 62.4] (n = 832) | 7.3% [5.1, 10.2] (n = 811) |
| siphon | universal | 1022 | 64.6% [60.6, 68.4] (n = 1022) | 22.3% [19.1, 25.9] (n = 1022) |
| spell-shield | universal | 748 | 55.3% [50.5, 60.1] (n = 748) | 5.4% [3.5, 8.1] (n = 742) |
| spirit-mind-fog | Spirit | 78 | 43.6% [29.4, 58.9] (n = 78) | 30.8% [18.7, 46.1] (n = 78) |
| spirit-phantom-ward | Spirit | 54 | 53.7% [36.4, 70.1] (n = 54) | 20.8% [9.6, 39.2] (n = 53) |
| spirit-spirit-silence | Spirit | 62 | 30.6% [17.4, 48.2] (n = 62) | 6.5% [1.8, 20.8] (n = 62) |
| time-snare | universal | 667 | 70.0% [65.0, 74.6] (n = 667) | 18.7% [15.0, 23.2] (n = 667) |
| undead-deathless | Undead | 74 | 45.9% [31.0, 61.6] (n = 74) | 9.5% [3.7, 22.3] (n = 74) |
| undead-grave-chill | Undead | 74 | 45.9% [31.4, 61.2] (n = 74) | 16.2% [7.6, 31.2] (n = 74) |
| undead-raise-the-fallen | Undead | 91 | 57.1% [43.1, 70.1] (n = 91) | 20.9% [11.9, 33.9] (n = 91) |
| war-horn | universal | 751 | 58.9% [54.1, 63.5] (n = 751) | 9.2% [6.7, 12.4] (n = 751) |
| weakening-curse | universal | 625 | 69.6% [64.5, 74.2] (n = 625) | 20.2% [16.2, 24.8] (n = 625) |
| winters-grasp | universal | 2566 | 70.1% [67.7, 72.5] (n = 2566) | 17.1% [15.3, 19.2] (n = 2566) |

## v3-random vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 29964 |
| Duels per set | 3: 3676 (46.0%); 4: 2684 (33.6%); 5: 1640 (20.5%) |
| Seat 1 wins the set | 49.9% [49.6, 50.1] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.7, 50.0] (n = 29964) |
| Initial marker holder wins the set | 50.3% [50.0, 50.5] (n = 8000) |
| Marker holder wins a duel | 50.5% [50.3, 50.6] (n = 29964) |
| Tie-breaks | FINAL_SPEED: 1213 (4.0%); NONE: 28521 (95.2%); PRIORITY_MARKER: 230 (0.8%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 5932 | 4457 | 54.4% [52.5, 56.3] (n = 4457) |
| Celestial | 31512 | 10116 | 7581 | 46.8% [45.3, 48.2] (n = 7581) |
| Demon | 16856 | 5322 | 3950 | 49.0% [46.9, 51.2] (n = 3950) |
| Dragon | 32964 | 11380 | 8541 | 52.8% [51.4, 54.2] (n = 8541) |
| Knight | 31600 | 10100 | 7626 | 52.1% [50.7, 53.6] (n = 7626) |
| Mage | 15364 | 4876 | 3616 | 44.1% [41.9, 46.3] (n = 3616) |
| Mech | 15888 | 5518 | 4173 | 49.6% [47.6, 51.5] (n = 4173) |
| Ninja | 16412 | 5608 | 4171 | 48.9% [46.8, 50.9] (n = 4171) |
| Pirate | 15360 | 5140 | 3838 | 49.6% [47.4, 51.8] (n = 3838) |
| Samurai | 16200 | 5634 | 4261 | 49.9% [47.9, 52.0] (n = 4261) |
| Spirit | 15996 | 5304 | 3936 | 50.8% [48.7, 52.9] (n = 3936) |
| Undead | 15388 | 5070 | 3778 | 48.7% [46.5, 50.9] (n = 3778) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 744 | 7.9% [5.7, 10.9] (n = 744) |
| 2+1+1+1 | 1914 | 25.8% [23.3, 28.3] (n = 1914) |
| 2+2+1 | 2044 | 30.9% [28.3, 33.5] (n = 2044) |
| 3+1+1 | 1398 | 35.9% [32.7, 39.2] (n = 1398) |
| 3+2 | 4934 | 52.0% [50.3, 53.7] (n = 4934) |
| 4+1 | 2786 | 60.3% [57.9, 62.6] (n = 2786) |
| 5 | 2180 | 95.0% [93.7, 96.1] (n = 2180) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 9022 |
| partnership qualifies | 3984 |
| two factions with two fighters, not partners | 2994 |

| Deck archetype | Set win rate |
|---|---|
| duo | 60.8% [59.2, 62.5] (n = 3208) |
| pair-duo | 53.1% [51.7, 54.4] (n = 3276) |
| quad | 45.3% [43.8, 46.8] (n = 3220) |
| random | 36.9% [35.3, 38.5] (n = 3188) |
| ready | 53.8% [52.3, 55.3] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 59928 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 15310 | 25.5% | 14835 | 390 | 85 | 39.2% [38.1, 40.3] (n = 15310) |
| tier II | 25932 | 43.3% | 25307 | 625 | 0 | 57.7% [57.0, 58.5] (n = 25932) |
| tier III | 7827 | 13.1% | 7593 | 234 | 0 | 81.1% [79.8, 82.3] (n = 7827) |
| partnership | 14524 | 24.2% | 14185 | 328 | 11 | 54.9% [53.8, 56.0] (n = 14524) |
| pair same-faction | 13738 | 22.9% | 13311 | 417 | 10 | 56.9% [56.1, 57.7] (n = 13738) |
| pair cross-faction | 9841 | 16.4% | 9543 | 266 | 32 | 39.7% [38.4, 40.9] (n = 9841) |
| chain 1-faction | 10446 | 17.4% | 10118 | 328 | 0 | 78.1% [77.1, 79.1] (n = 10446) |
| chain 2-faction | 167 | 0.3% | 163 | 4 | 0 | 44.3% [34.5, 54.6] (n = 167) |
| chain 3-faction | 174 | 0.3% | 172 | 2 | 0 | 33.9% [25.3, 43.7] (n = 174) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 23579 / 10787 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 337 (3.1%); pair same-faction: 10446 (96.8%) |
| Most selected synergies | dragon-roost-ii (3998), celestial-host-ii (3626), knight-guard-ii (3439), knight-guard-i (2148), dragon-roost-i (2120), celestial-host-i (2033), beast-wild-pack-ii (2003), wing-and-claw (1992) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 6768 (11.3%); 1: 18816 (31.4%); 2: 23889 (39.9%); 3: 10455 (17.4%) |
| Duel win rate with 0 synergies | 18.0% [16.7, 19.3] (n = 6768) |
| Duel win rate with 1 synergies | 42.4% [41.7, 43.2] (n = 18816) |
| Duel win rate with 2 synergies | 62.7% [62.0, 63.3] (n = 23889) |
| Duel win rate with 3 synergies | 55.4% [54.2, 56.7] (n = 10455) |
| Applied effects on a fighter | mean 3.21, sd 1.60 |
| Own sources with an applied effect | mean 2.37, sd 1.18 |
| Own synergies decided the duel (winner flips without them) | 24.5% [24.1, 25.0] (n = 53160) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 249; magic card: 115; own ability: 249; own magic: 115 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1193 (4.0%); no counter: 10171 (33.9%); one side's counter bonus applied: 18600 (62.1%) |
| The sole counter bonus wins the duel | 69.2% [68.3, 70.2] (n = 18600) |
| Counter cycle | normal: 29183 (97.4%); reversed: 781 (2.6%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 33.5% [33.2, 33.8] (n = 59928) |
| Side with magic wins | 58.5% [57.7, 59.2] (n = 20082) |
| Own magic decided the duel | 16.0% [15.3, 16.7] (n = 19967) |
| Suppressed committed magic | armor-shatter: 12; awakening: 10; battle-hymn: 12; beast-feral-rage: 2; berserker-draught: 10; celestial-last-light: 2; celestial-purify: 4; demon-blood-pact: 4; demon-damnation: 2; demon-hex-of-ruin: 6; dragon-dragonfire: 5; dragon-dragonscale: 7; dragon-tyrants-roar: 8; dual-momentum: 45; equal-footing: 12; eye-of-calm: 7; flame-blade: 5; focus: 11; hex-of-weakness: 21; iron-fortress: 6; knight-aegis: 2; knight-hold-the-line: 4; knight-rally-banner: 4; lightning-dash: 20; mage-arcane-surge: 2; mage-counterspell: 2; mech-adaptive-shift: 8; mech-countermeasure: 2; mech-overclock: 1; mirror-curse: 14; ninja-assassins-mark: 4; ninja-smoke-screen: 2; pirate-broadside: 6; pirate-plunder: 2; pirate-victory-rum: 4; provoke: 21; rebound: 14; reckless-charge: 13; samurai-focused-strike: 2; samurai-perfect-parry: 2; samurai-unwavering-blade: 2; second-wind: 26; silencing-seal: 10; siphon: 12; spell-shield: 8; spirit-mind-fog: 5; spirit-phantom-ward: 2; spirit-spirit-silence: 4; time-snare: 19; undead-grave-chill: 6; undead-raise-the-fallen: 4; war-horn: 4; weakening-curse: 12; winters-grasp: 30 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 493 | 61.1% [55.2, 66.6] (n = 493) |
| awakening | 546 | 53.8% [48.1, 59.5] (n = 546) |
| battle-hymn | 755 | 48.9% [44.0, 53.7] (n = 755) |
| beast-feral-rage | 147 | 75.5% [64.7, 83.9] (n = 147) |
| beast-pack-call | 161 | 72.7% [62.3, 81.1] (n = 161) |
| beast-savage-bite | 108 | 63.0% [50.0, 74.3] (n = 108) |
| berserker-draught | 432 | 58.3% [51.9, 64.5] (n = 432) |
| celestial-divine-blessing | 152 | 69.7% [59.0, 78.7] (n = 152) |
| celestial-last-light | 113 | 61.1% [48.4, 72.4] (n = 113) |
| celestial-purify | 142 | 42.3% [32.1, 53.1] (n = 142) |
| demon-blood-pact | 134 | 77.6% [66.8, 85.6] (n = 134) |
| demon-damnation | 102 | 46.1% [33.5, 59.2] (n = 102) |
| demon-hex-of-ruin | 159 | 70.4% [60.2, 79.0] (n = 159) |
| dragon-dragonfire | 149 | 61.7% [51.0, 71.5] (n = 149) |
| dragon-dragonscale | 150 | 68.7% [57.9, 77.8] (n = 150) |
| dragon-tyrants-roar | 185 | 59.5% [49.8, 68.4] (n = 185) |
| dual-momentum | 2305 | 78.0% [75.7, 80.1] (n = 2305) |
| equal-footing | 516 | 48.3% [42.4, 54.2] (n = 516) |
| eye-of-calm | 748 | 38.1% [33.5, 42.9] (n = 748) |
| flame-blade | 460 | 61.3% [55.1, 67.1] (n = 460) |
| focus | 465 | 60.4% [54.4, 66.2] (n = 465) |
| hex-of-weakness | 448 | 55.8% [49.5, 62.0] (n = 448) |
| iron-fortress | 487 | 63.7% [57.8, 69.1] (n = 487) |
| knight-aegis | 124 | 54.8% [42.7, 66.5] (n = 124) |
| knight-hold-the-line | 116 | 67.2% [55.0, 77.5] (n = 116) |
| knight-rally-banner | 138 | 71.7% [61.1, 80.4] (n = 138) |
| lightning-dash | 531 | 61.8% [55.8, 67.4] (n = 531) |
| mage-arcane-surge | 148 | 64.2% [53.2, 73.9] (n = 148) |
| mage-counterspell | 104 | 63.5% [50.5, 74.7] (n = 104) |
| mage-transmutation | 112 | 49.1% [36.7, 61.6] (n = 112) |
| mech-adaptive-shift | 148 | 53.4% [42.5, 64.0] (n = 148) |
| mech-countermeasure | 145 | 60.7% [49.7, 70.7] (n = 145) |
| mech-overclock | 136 | 66.9% [56.0, 76.3] (n = 136) |
| mirror-curse | 413 | 43.8% [37.5, 50.4] (n = 413) |
| ninja-assassins-mark | 122 | 71.3% [60.3, 80.3] (n = 122) |
| ninja-shadow-feint | 127 | 70.1% [58.6, 79.5] (n = 127) |
| ninja-smoke-screen | 116 | 63.8% [51.1, 74.8] (n = 116) |
| pirate-broadside | 124 | 58.1% [46.2, 69.0] (n = 124) |
| pirate-plunder | 101 | 75.2% [61.9, 85.1] (n = 101) |
| pirate-victory-rum | 115 | 59.1% [46.8, 70.4] (n = 115) |
| provoke | 797 | 34.6% [30.2, 39.3] (n = 797) |
| rebound | 758 | 41.0% [36.3, 45.9] (n = 758) |
| reckless-charge | 475 | 45.9% [39.6, 52.4] (n = 475) |
| samurai-focused-strike | 127 | 65.4% [54.4, 74.9] (n = 127) |
| samurai-perfect-parry | 150 | 73.3% [62.6, 81.9] (n = 150) |
| samurai-unwavering-blade | 133 | 69.2% [57.7, 78.7] (n = 133) |
| second-wind | 768 | 56.9% [52.1, 61.6] (n = 768) |
| silencing-seal | 496 | 45.4% [39.4, 51.5] (n = 496) |
| siphon | 723 | 56.7% [51.7, 61.5] (n = 723) |
| spell-shield | 466 | 50.2% [44.0, 56.4] (n = 466) |
| spirit-mind-fog | 125 | 64.0% [51.5, 74.9] (n = 125) |
| spirit-phantom-ward | 95 | 80.0% [65.7, 89.3] (n = 95) |
| spirit-spirit-silence | 124 | 64.5% [52.4, 75.0] (n = 124) |
| time-snare | 394 | 63.5% [56.9, 69.6] (n = 394) |
| undead-deathless | 123 | 52.8% [41.2, 64.2] (n = 123) |
| undead-grave-chill | 130 | 75.4% [63.7, 84.2] (n = 130) |
| undead-raise-the-fallen | 120 | 64.2% [51.8, 74.9] (n = 120) |
| war-horn | 471 | 55.2% [49.3, 61.0] (n = 471) |
| weakening-curse | 370 | 60.8% [53.7, 67.5] (n = 370) |
| winters-grasp | 1060 | 63.7% [59.7, 67.5] (n = 1060) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 771 (2.6%); chaotic-battlefield: 880 (2.9%); cherry-blossom-court: 870 (2.9%); dimensional-rift: 772 (2.6%); dragons-peak: 886 (3.0%); even-ground: 755 (2.5%); fateful-clash: 876 (2.9%); fortress-ruins: 885 (3.0%); gamblers-moon: 904 (3.0%); hailstorm: 856 (2.9%); heavens-gate: 861 (2.9%); heavy-fog: 758 (2.5%); infernal-eclipse: 878 (2.9%); inverted-realm: 796 (2.7%); knights-kingdom: 900 (3.0%); lantern-festival: 882 (2.9%); ley-line-convergence: 838 (2.8%); meteor-shower: 849 (2.8%); mountain-pass: 818 (2.7%); null-field: 810 (2.7%); quicksand: 894 (3.0%); restless-graveyard: 825 (2.8%); sacred-ground: 846 (2.8%); scorching-sun: 772 (2.6%); scrap-foundry: 933 (3.1%); severed-bonds: 628 (2.1%); silent-sanctum: 782 (2.6%); smugglers-cove: 792 (2.6%); starlit-night: 777 (2.6%); tailwind: 908 (3.0%); titans-forge: 835 (2.8%); underdogs-arena: 751 (2.5%); untamed-wilds: 816 (2.7%); war-drums: 743 (2.5%); wild-surge: 890 (3.0%); wind-festival: 927 (3.1%) |
| Chosen by the previous loser | blood-moon: 563; chaotic-battlefield: 612; cherry-blossom-court: 630; dimensional-rift: 580; dragons-peak: 618; even-ground: 543; fateful-clash: 640; fortress-ruins: 649; gamblers-moon: 640; hailstorm: 612; heavens-gate: 605; heavy-fog: 546; infernal-eclipse: 666; inverted-realm: 620; knights-kingdom: 684; lantern-festival: 642; ley-line-convergence: 650; meteor-shower: 613; mountain-pass: 582; null-field: 582; quicksand: 682; restless-graveyard: 605; sacred-ground: 630; scorching-sun: 584; scrap-foundry: 705; severed-bonds: 408; silent-sanctum: 598; smugglers-cove: 536; starlit-night: 577; tailwind: 664; titans-forge: 651; underdogs-arena: 567; untamed-wilds: 564; war-drums: 563; wild-surge: 686; wind-festival: 667 |
| The chooser wins the duel | 38.3% [37.3, 39.3] (n = 21964) |
| The winner of duel 1 wins the set | 75.8% [74.5, 77.1] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.23, sd 0.93; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 38.1% [36.6, 39.7] (n = 7572) | 63.3% [61.9, 64.8] (n = 7871) | mean 6.68, sd 5.17 | 20.1% [17.9, 22.5] (n = 2338) |
| high-risk | 38.5% [36.4, 40.6] (n = 3810) | 61.7% [59.7, 63.6] (n = 3886) | mean 7.65, sd 6.52 | 16.7% [13.9, 19.9] (n = 1173) |
| special-mechanic | 37.8% [36.1, 39.5] (n = 5824) | 63.6% [62.0, 65.2] (n = 6119) | mean 6.37, sd 4.82 | 19.1% [16.7, 21.7] (n = 1944) |
| universal-stat | 39.1% [37.1, 41.1] (n = 4758) | 63.4% [61.5, 65.2] (n = 4938) | mean 6.91, sd 5.20 | 39.7% [36.3, 43.3] (n = 1586) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 771 | 563 | 40.5% [35.3, 45.9] (n = 563) | 61.2% [55.7, 66.4] (n = 611) | – | 66 |
| heavy-fog | universal-stat | 758 | 546 | 35.0% [29.3, 41.1] (n = 546) | 63.6% [58.0, 68.8] (n = 582) | – | 53 |
| knights-kingdom | faction | 900 | 684 | 38.9% [34.1, 43.9] (n = 684) | 68.6% [63.7, 73.1] (n = 694) | 76.8% [67.5, 84.1] (n = 177) | 66 |
| wind-festival | faction | 927 | 667 | 41.2% [36.6, 46.0] (n = 667) | 66.3% [61.3, 70.9] (n = 726) | 56.0% [44.6, 66.8] (n = 141) | 57 |
| chaotic-battlefield | special-mechanic | 880 | 612 | 40.0% [34.7, 45.6] (n = 612) | 61.7% [56.8, 66.5] (n = 698) | – | 49 |
| hailstorm | universal-stat | 856 | 612 | 40.7% [35.4, 46.2] (n = 612) | 63.8% [58.4, 68.8] (n = 643) | – | 54 |
| tailwind | universal-stat | 908 | 664 | 35.2% [30.3, 40.5] (n = 664) | 64.0% [58.9, 68.7] (n = 705) | – | 66 |
| fortress-ruins | universal-stat | 885 | 649 | 38.1% [32.9, 43.5] (n = 649) | 65.4% [60.5, 70.1] (n = 674) | – | 62 |
| scorching-sun | universal-stat | 772 | 584 | 40.1% [34.6, 45.8] (n = 584) | 58.5% [52.6, 64.1] (n = 595) | – | 59 |
| starlit-night | universal-stat | 777 | 577 | 41.1% [35.6, 46.7] (n = 577) | 64.5% [59.0, 69.6] (n = 577) | – | 60 |
| war-drums | universal-stat | 743 | 563 | 42.5% [37.4, 47.7] (n = 563) | 66.2% [60.6, 71.5] (n = 551) | – | 58 |
| smugglers-cove | faction | 792 | 536 | 39.0% [33.4, 44.9] (n = 536) | 58.7% [53.4, 63.8] (n = 598) | 73.3% [59.6, 83.6] (n = 101) | 56 |
| ley-line-convergence | faction | 838 | 650 | 37.2% [32.3, 42.4] (n = 650) | 69.0% [63.8, 73.8] (n = 623) | 65.6% [52.2, 76.9] (n = 96) | 59 |
| cherry-blossom-court | faction | 870 | 630 | 39.4% [34.2, 44.8] (n = 630) | 59.1% [54.0, 64.0] (n = 667) | 61.6% [48.2, 73.5] (n = 99) | 56 |
| infernal-eclipse | faction | 878 | 666 | 32.0% [27.3, 37.1] (n = 666) | 64.9% [59.8, 69.8] (n = 636) | 60.7% [48.0, 72.1] (n = 112) | 66 |
| restless-graveyard | faction | 825 | 605 | 35.0% [29.9, 40.5] (n = 605) | 62.8% [57.3, 67.9] (n = 642) | 64.4% [50.1, 76.4] (n = 87) | 57 |
| untamed-wilds | faction | 816 | 564 | 42.2% [36.7, 48.0] (n = 564) | 62.0% [56.7, 67.0] (n = 618) | 77.4% [64.7, 86.5] (n = 115) | 59 |
| heavens-gate | faction | 861 | 605 | 44.8% [39.4, 50.4] (n = 605) | 58.8% [53.4, 64.0] (n = 653) | 67.5% [58.3, 75.5] (n = 200) | 55 |
| scrap-foundry | faction | 933 | 705 | 34.2% [29.5, 39.2] (n = 705) | 63.8% [58.7, 68.6] (n = 699) | 59.5% [48.2, 69.9] (n = 126) | 54 |
| dragons-peak | faction | 886 | 618 | 37.1% [31.8, 42.6] (n = 618) | 62.4% [57.3, 67.3] (n = 665) | 66.0% [56.8, 74.2] (n = 215) | 55 |
| lantern-festival | faction | 882 | 642 | 37.9% [32.8, 43.2] (n = 642) | 63.1% [57.7, 68.1] (n = 650) | 69.0% [56.1, 79.5] (n = 116) | 57 |
| inverted-realm | special-mechanic | 796 | 620 | 35.6% [30.7, 40.9] (n = 620) | 65.0% [59.4, 70.2] (n = 625) | – | 60 |
| silent-sanctum | special-mechanic | 782 | 598 | 37.6% [32.4, 43.1] (n = 598) | 61.3% [55.4, 66.8] (n = 571) | – | 51 |
| null-field | special-mechanic | 810 | 582 | 37.5% [32.4, 42.8] (n = 582) | 69.2% [64.4, 73.7] (n = 627) | – | 56 |
| severed-bonds | special-mechanic | 628 | 408 | 27.0% [21.5, 33.2] (n = 408) | 62.3% [56.2, 68.0] (n = 499) | – | 45 |
| even-ground | special-mechanic | 755 | 543 | 40.5% [34.9, 46.4] (n = 543) | 61.0% [55.6, 66.2] (n = 595) | – | 58 |
| quicksand | special-mechanic | 894 | 682 | 37.0% [32.0, 42.1] (n = 682) | 61.2% [56.3, 65.9] (n = 685) | – | 60 |
| sacred-ground | special-mechanic | 846 | 630 | 40.3% [35.2, 45.7] (n = 630) | 66.2% [61.1, 70.9] (n = 648) | – | 54 |
| underdogs-arena | special-mechanic | 751 | 567 | 41.1% [35.7, 46.7] (n = 567) | 69.0% [63.6, 73.9] (n = 571) | – | 60 |
| mountain-pass | special-mechanic | 818 | 582 | 38.3% [33.1, 43.8] (n = 582) | 59.2% [53.9, 64.2] (n = 600) | – | 58 |
| wild-surge | high-risk | 890 | 686 | 40.2% [35.6, 45.1] (n = 686) | 61.0% [56.0, 65.8] (n = 659) | – | 61 |
| titans-forge | high-risk | 835 | 651 | 39.0% [33.8, 44.5] (n = 651) | 61.9% [56.5, 67.1] (n = 628) | – | 80 |
| fateful-clash | high-risk | 876 | 640 | 38.3% [33.2, 43.6] (n = 640) | 59.0% [53.9, 64.0] (n = 647) | – | 59 |
| dimensional-rift | high-risk | 772 | 580 | 38.8% [33.7, 44.2] (n = 580) | 62.1% [57.1, 66.8] (n = 583) | – | 50 |
| meteor-shower | high-risk | 849 | 613 | 37.7% [32.6, 43.0] (n = 613) | 65.5% [60.5, 70.2] (n = 643) | – | 48 |
| gamblers-moon | high-risk | 904 | 640 | 36.9% [32.5, 41.4] (n = 640) | 60.6% [56.2, 64.8] (n = 726) | – | 56 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 37.49, sd 5.94; max 80 |
| Loser's power | mean 30.68, sd 5.03 |
| Margin | mean 6.81, sd 5.36; max 47 |
| Final power quantiles (10/25/50/75/90%) | 27 / 30 / 34 / 38 / 42 |
| Margin quantiles (10/25/50/75/90%) | 1 / 3 / 6 / 10 / 14 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 58.3% [57.8, 58.9] (n = 28803) |
| strength MODERATE | 46.2% [45.4, 46.9] (n = 20038) |
| strength STRONG | 37.2% [35.7, 38.7] (n = 7107) |
| strength EXCEPTIONAL | 31.9% [30.0, 33.9] (n = 3980) |
| stat total 15 | 27.9% [25.1, 30.9] (n = 1679) |
| stat total 16 | 34.8% [32.2, 37.4] (n = 2301) |
| stat total 17 | 33.9% [30.6, 37.3] (n = 1347) |
| stat total 18 | 38.0% [36.3, 39.7] (n = 5760) |
| stat total 19 | 42.7% [41.7, 43.8] (n = 12584) |
| stat total 20 | 51.9% [50.5, 53.4] (n = 7454) |
| stat total 21 | 58.0% [57.4, 58.7] (n = 26113) |
| stat total 22 | 61.3% [58.7, 63.7] (n = 2690) |
| submitted stance ATTACK | 56.1% [55.4, 56.8] (n = 24362) |
| submitted stance DEFENSE | 51.2% [50.3, 52.0] (n = 19158) |
| submitted stance SPEED | 39.5% [38.6, 40.5] (n = 16408) |
| Own ability decisive (all fighters) | 8.6% [8.4, 8.9] (n = 59679) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_iron_rhino | Beast | WEAK | 21 | 456 | 396 | 72.5% [66.3, 77.9] (n = 396) | 65.6% [60.2, 70.5] (n = 456) | 75.0% [68.5, 80.5] (n = 396) | 12.4% [8.5, 17.6] (n = 396) | high |
| pirate_reef_warden | Pirate | WEAK | 21 | 400 | 307 | 68.4% [60.9, 75.1] (n = 307) | 61.0% [54.8, 66.9] (n = 400) | 83.1% [76.2, 88.3] (n = 307) | 12.4% [8.1, 18.4] (n = 307) | high |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 518 | 403 | 67.2% [60.9, 73.1] (n = 403) | 61.6% [56.5, 66.5] (n = 518) | 34.7% [28.5, 41.6] (n = 403) | 15.6% [11.3, 21.2] (n = 403) | high |
| demon_imp_trickster | Demon | WEAK | 21 | 488 | 397 | 65.0% [58.3, 71.1] (n = 397) | 58.4% [53.0, 63.6] (n = 488) | 71.5% [65.2, 77.1] (n = 397) | 11.6% [7.7, 17.0] (n = 397) | high |
| dragon_drake_rider | Dragon | WEAK | 21 | 1452 | 1145 | 64.8% [61.2, 68.2] (n = 1145) | 61.2% [58.1, 64.1] (n = 1452) | 70.0% [66.4, 73.3] (n = 1145) | 7.9% [6.1, 10.3] (n = 1145) | high |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 482 | 390 | 64.6% [58.3, 70.5] (n = 390) | 59.1% [53.7, 64.3] (n = 482) | 75.1% [69.3, 80.2] (n = 390) | 7.9% [5.0, 12.3] (n = 390) | high |
| demon_brimstone_brute | Demon | WEAK | 22 | 498 | 391 | 64.5% [57.6, 70.7] (n = 391) | 63.5% [58.1, 68.5] (n = 498) | 13.8% [9.4, 19.9] (n = 391) | 1.8% [0.7, 4.6] (n = 391) | high |
| knight_shield_maiden | Knight | WEAK | 21 | 1358 | 1069 | 64.4% [60.4, 68.2] (n = 1069) | 61.9% [58.6, 65.0] (n = 1358) | 29.6% [25.8, 33.6] (n = 1069) | 8.0% [6.0, 10.5] (n = 1069) | high |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 526 | 424 | 64.2% [57.7, 70.1] (n = 424) | 64.1% [58.8, 69.0] (n = 526) | 25.5% [20.2, 31.5] (n = 424) | 3.5% [1.8, 6.8] (n = 424) | high |
| beast_grey_wolf | Beast | WEAK | 22 | 632 | 515 | 63.9% [58.0, 69.3] (n = 515) | 64.7% [60.1, 69.1] (n = 632) | 5.0% [3.0, 8.3] (n = 515) | 1.4% [0.5, 3.5] (n = 515) | high |
| spirit_fox_spirit | Spirit | WEAK | 21 | 482 | 382 | 63.6% [56.6, 70.1] (n = 382) | 53.3% [47.9, 58.7] (n = 482) | 92.1% [87.3, 95.2] (n = 382) | 14.1% [9.9, 19.7] (n = 382) | high |
| knight_oathkeeper | Knight | WEAK | 21 | 1324 | 1062 | 63.6% [59.5, 67.4] (n = 1062) | 61.6% [58.3, 64.7] (n = 1324) | 14.1% [11.5, 17.2] (n = 1062) | 2.7% [1.7, 4.4] (n = 1062) | high |
| spirit_mist_maiden | Spirit | WEAK | 21 | 458 | 376 | 63.3% [56.5, 69.6] (n = 376) | 61.6% [56.0, 66.9] (n = 458) | 21.0% [15.8, 27.3] (n = 376) | 8.2% [5.2, 12.9] (n = 376) | high |
| beast_cave_bear | Beast | WEAK | 21 | 534 | 427 | 63.2% [56.9, 69.1] (n = 427) | 58.8% [53.9, 63.5] (n = 534) | 69.1% [63.3, 74.4] (n = 427) | 8.9% [5.8, 13.4] (n = 427) | high |
| beast_wild_boar | Beast | WEAK | 21 | 518 | 436 | 63.1% [56.4, 69.2] (n = 436) | 63.9% [58.8, 68.7] (n = 518) | 18.1% [13.7, 23.6] (n = 436) | 3.9% [2.0, 7.3] (n = 436) | high |
| undead_skeleton_sentry | Undead | WEAK | 21 | 458 | 355 | 62.8% [55.6, 69.5] (n = 355) | 59.4% [53.4, 65.1] (n = 458) | 69.0% [62.9, 74.5] (n = 355) | 12.4% [8.5, 17.7] (n = 355) | high |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 524 | 428 | 62.6% [56.5, 68.3] (n = 428) | 60.3% [55.1, 65.3] (n = 524) | 64.7% [58.6, 70.4] (n = 428) | 8.6% [5.7, 12.8] (n = 428) | high |
| mage_rune_keeper | Mage | WEAK | 21 | 426 | 342 | 62.3% [55.6, 68.5] (n = 342) | 58.2% [52.2, 64.0] (n = 426) | 26.6% [20.7, 33.4] (n = 342) | 5.1% [2.6, 9.6] (n = 334) | high |
| beast_dire_jackal | Beast | WEAK | 21 | 506 | 404 | 61.9% [55.3, 68.0] (n = 404) | 59.1% [53.9, 64.1] (n = 506) | 43.8% [37.3, 50.5] (n = 404) | 6.2% [3.7, 10.1] (n = 404) | high |
| pirate_iron_hook | Pirate | WEAK | 21 | 480 | 376 | 61.7% [54.8, 68.2] (n = 376) | 59.4% [53.5, 65.0] (n = 480) | 29.0% [23.2, 35.6] (n = 376) | 5.6% [3.1, 9.8] (n = 376) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 508 | 399 | 61.4% [55.3, 67.1] (n = 399) | 58.9% [53.4, 64.1] (n = 508) | 34.6% [28.5, 41.3] (n = 399) | 7.8% [4.9, 12.1] (n = 399) | high |
| mech_scrap_drone | Mech | WEAK | 21 | 528 | 419 | 61.1% [54.8, 67.0] (n = 419) | 62.1% [56.8, 67.1] (n = 528) | 66.1% [59.8, 71.9] (n = 419) | 9.5% [6.4, 13.9] (n = 419) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 542 | 431 | 60.8% [54.3, 66.9] (n = 431) | 63.8% [58.6, 68.8] (n = 542) | 5.6% [3.3, 9.4] (n = 431) | 1.2% [0.4, 3.4] (n = 431) |  |
| undead_restless_shade | Undead | WEAK | 21 | 448 | 353 | 60.3% [53.4, 66.8] (n = 353) | 55.6% [49.6, 61.4] (n = 448) | 61.8% [54.2, 68.8] (n = 353) | 7.4% [4.6, 11.7] (n = 353) |  |
| dragon_arena_drake | Dragon | MODERATE | 20 | 1022 | 695 | 60.1% [55.1, 65.0] (n = 695) | 53.8% [50.0, 57.6] (n = 1022) | 55.4% [50.2, 60.5] (n = 695) | 18.8% [15.1, 23.3] (n = 695) | high |
| mech_signal_jammer | Mech | MODERATE | 20 | 354 | 276 | 59.8% [51.6, 67.5] (n = 276) | 49.7% [43.0, 56.4] (n = 354) | 81.5% [73.9, 87.3] (n = 276) | 18.1% [12.6, 25.3] (n = 276) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 560 | 467 | 59.1% [53.1, 64.8] (n = 467) | 60.0% [54.8, 65.0] (n = 560) | 29.3% [23.7, 35.7] (n = 467) | 1.1% [0.4, 3.2] (n = 467) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 452 | 375 | 58.7% [51.6, 65.4] (n = 375) | 58.2% [52.3, 63.8] (n = 452) | 9.9% [6.5, 14.6] (n = 375) | 1.1% [0.3, 3.8] (n = 375) |  |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 482 | 386 | 58.5% [52.0, 64.8] (n = 386) | 58.1% [52.9, 63.1] (n = 482) | 6.2% [3.7, 10.3] (n = 386) | 0.5% [0.1, 2.9] (n = 386) |  |
| knight_iron_charger | Knight | WEAK | 21 | 436 | 363 | 58.1% [51.2, 64.8] (n = 363) | 60.3% [54.8, 65.6] (n = 436) | 4.4% [2.1, 9.0] (n = 363) | 0.0% [0.0, 1.0] (n = 363) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 444 | 353 | 58.1% [51.1, 64.8] (n = 353) | 55.9% [50.2, 61.4] (n = 444) | 15.6% [10.4, 22.7] (n = 353) | 2.3% [0.9, 5.7] (n = 353) |  |
| mech_signal_relay | Mech | WEAK | 21 | 512 | 380 | 57.6% [51.1, 63.9] (n = 380) | 55.7% [50.1, 61.1] (n = 512) | 52.1% [45.1, 59.0] (n = 380) | 8.4% [5.2, 13.4] (n = 380) |  |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 524 | 421 | 57.5% [51.2, 63.5] (n = 421) | 59.0% [53.6, 64.1] (n = 524) | 44.9% [38.5, 51.4] (n = 421) | 4.3% [2.4, 7.6] (n = 421) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 452 | 368 | 57.3% [50.6, 63.8] (n = 368) | 59.1% [53.2, 64.7] (n = 452) | 14.1% [9.8, 20.0] (n = 368) | 2.7% [1.2, 6.2] (n = 368) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 496 | 384 | 57.3% [50.9, 63.5] (n = 384) | 56.0% [50.5, 61.4] (n = 496) | 9.6% [6.3, 14.4] (n = 384) | 2.6% [1.1, 5.9] (n = 384) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1432 | 1215 | 57.3% [53.6, 60.9] (n = 1215) | 59.6% [56.4, 62.6] (n = 1432) | 31.4% [27.7, 35.2] (n = 1215) | 6.3% [4.7, 8.5] (n = 1215) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 520 | 397 | 57.2% [50.8, 63.3] (n = 397) | 59.2% [53.8, 64.4] (n = 520) | 35.8% [29.8, 42.2] (n = 397) | 4.8% [2.7, 8.3] (n = 397) |  |
| undead_bone_archer | Undead | WEAK | 21 | 392 | 319 | 57.1% [49.3, 64.5] (n = 319) | 59.4% [52.8, 65.7] (n = 392) | 43.3% [35.3, 51.6] (n = 319) | 6.9% [4.0, 11.8] (n = 319) |  |
| beast_silverback | Beast | MODERATE | 20 | 420 | 306 | 56.9% [49.2, 64.2] (n = 306) | 53.3% [46.9, 59.6] (n = 420) | 23.9% [18.2, 30.6] (n = 306) | 4.9% [2.6, 9.0] (n = 306) |  |
| ninja_moon_veil | Ninja | WEAK | 21 | 502 | 412 | 56.8% [50.1, 63.3] (n = 412) | 59.0% [53.3, 64.4] (n = 502) | 34.2% [27.8, 41.2] (n = 412) | 10.2% [6.8, 15.0] (n = 412) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 390 | 280 | 56.4% [48.2, 64.3] (n = 280) | 50.8% [44.5, 57.0] (n = 390) | 26.4% [20.1, 33.9] (n = 280) | 3.2% [1.4, 7.0] (n = 280) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1366 | 1083 | 56.2% [52.2, 60.2] (n = 1083) | 60.0% [56.8, 63.2] (n = 1366) | 20.3% [17.2, 23.8] (n = 1083) | 2.6% [1.6, 4.2] (n = 1083) |  |
| mech_logic_core | Mech | MODERATE | 20 | 364 | 267 | 56.2% [48.0, 64.1] (n = 267) | 52.2% [45.3, 59.0] (n = 364) | 54.7% [46.2, 62.9] (n = 267) | 12.4% [8.1, 18.4] (n = 267) |  |
| mech_gear_scout | Mech | WEAK | 21 | 460 | 378 | 56.1% [49.7, 62.3] (n = 378) | 58.5% [52.9, 63.8] (n = 460) | 72.8% [65.7, 78.8] (n = 378) | 6.1% [3.5, 10.3] (n = 378) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 1096 | 791 | 56.0% [51.3, 60.6] (n = 791) | 48.5% [44.8, 52.3] (n = 1096) | 95.3% [92.8, 97.0] (n = 791) | 10.4% [7.9, 13.6] (n = 779) |  |
| undead_grave_digger | Undead | WEAK | 21 | 456 | 375 | 56.0% [49.4, 62.4] (n = 375) | 59.2% [53.7, 64.5] (n = 456) | 26.4% [20.8, 32.9] (n = 375) | 5.1% [2.9, 8.8] (n = 375) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 550 | 436 | 56.0% [49.4, 62.3] (n = 436) | 61.8% [56.6, 66.8] (n = 550) | 33.9% [27.9, 40.5] (n = 436) | 7.3% [4.7, 11.3] (n = 436) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 572 | 462 | 55.6% [49.1, 62.0] (n = 462) | 63.6% [58.3, 68.7] (n = 572) | 27.5% [22.3, 33.4] (n = 462) | 2.6% [1.2, 5.4] (n = 462) |  |
| mage_star_sage | Mage | MODERATE | 20 | 376 | 279 | 55.2% [46.8, 63.3] (n = 279) | 51.3% [45.3, 57.4] (n = 376) | 39.8% [32.1, 48.0] (n = 279) | 11.1% [7.0, 17.2] (n = 279) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 454 | 360 | 55.0% [48.0, 61.8] (n = 360) | 60.6% [54.9, 66.0] (n = 454) | 35.8% [29.2, 43.0] (n = 360) | 3.3% [1.6, 6.8] (n = 360) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 452 | 331 | 54.7% [47.0, 62.1] (n = 331) | 60.2% [53.8, 66.2] (n = 452) | 36.9% [30.1, 44.2] (n = 331) | 5.7% [3.2, 10.1] (n = 331) |  |
| demon_shade_cultist | Demon | WEAK | 21 | 498 | 392 | 54.6% [48.1, 60.9] (n = 392) | 59.2% [54.0, 64.2] (n = 498) | 6.6% [4.0, 10.8] (n = 392) | 1.0% [0.3, 3.6] (n = 392) |  |
| mech_steam_golem | Mech | WEAK | 21 | 472 | 408 | 54.4% [47.5, 61.1] (n = 408) | 58.5% [53.0, 63.7] (n = 472) | 10.3% [6.9, 15.1] (n = 408) | 0.5% [0.1, 2.7] (n = 408) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1380 | 1048 | 53.8% [49.8, 57.8] (n = 1048) | 58.6% [55.5, 61.7] (n = 1380) | 24.0% [20.7, 27.5] (n = 1048) | 4.6% [3.2, 6.6] (n = 1048) |  |
| mage_arcane_scholar | Mage | WEAK | 21 | 408 | 324 | 53.4% [46.3, 60.3] (n = 324) | 56.1% [50.1, 61.9] (n = 408) | 22.2% [16.4, 29.4] (n = 324) | 1.5% [0.5, 4.6] (n = 324) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 478 | 392 | 53.1% [46.3, 59.7] (n = 392) | 62.8% [57.0, 68.2] (n = 478) | 28.6% [22.8, 35.2] (n = 392) | 2.8% [1.3, 6.1] (n = 392) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 438 | 362 | 53.0% [45.9, 60.0] (n = 362) | 56.2% [50.4, 61.8] (n = 438) | 28.5% [22.6, 35.2] (n = 362) | 1.7% [0.6, 4.7] (n = 362) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 414 | 306 | 52.9% [45.8, 60.0] (n = 306) | 49.3% [43.4, 55.2] (n = 414) | 48.4% [41.0, 55.8] (n = 306) | 7.2% [4.1, 12.2] (n = 306) |  |
| mage_storm_caller | Mage | STRONG | 18 | 248 | 172 | 52.9% [43.3, 62.3] (n = 172) | 37.5% [30.5, 45.0] (n = 248) | 88.4% [78.9, 93.9] (n = 172) | 25.6% [17.8, 35.3] (n = 172) |  |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1470 | 1121 | 52.9% [48.8, 57.0] (n = 1121) | 58.2% [55.2, 61.2] (n = 1470) | 19.3% [16.2, 22.8] (n = 1121) | 3.5% [2.3, 5.3] (n = 1121) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 274 | 199 | 52.8% [43.2, 62.1] (n = 199) | 42.7% [35.5, 50.3] (n = 274) | 88.4% [81.0, 93.2] (n = 199) | 19.1% [12.8, 27.5] (n = 199) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 1000 | 742 | 52.7% [47.7, 57.6] (n = 742) | 51.4% [47.5, 55.2] (n = 1000) | 54.7% [50.0, 59.4] (n = 742) | 8.9% [6.5, 12.0] (n = 742) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 266 | 210 | 51.9% [43.0, 60.7] (n = 210) | 45.9% [38.5, 53.4] (n = 266) | 57.6% [47.9, 66.8] (n = 210) | 10.5% [6.0, 17.7] (n = 210) |  |
| mage_battle_mage | Mage | WEAK | 21 | 430 | 325 | 51.4% [44.0, 58.8] (n = 325) | 49.3% [43.7, 54.9] (n = 430) | 28.0% [21.4, 35.7] (n = 325) | 3.4% [1.6, 7.0] (n = 325) |  |
| knight_grail_seeker | Knight | WEAK | 21 | 1408 | 1099 | 51.2% [47.1, 55.3] (n = 1099) | 58.3% [55.2, 61.3] (n = 1408) | 5.6% [3.9, 8.1] (n = 1099) | 0.9% [0.4, 2.1] (n = 1099) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 342 | 208 | 51.0% [42.1, 59.8] (n = 208) | 50.3% [43.6, 56.9] (n = 342) | 69.2% [59.8, 77.3] (n = 208) | 10.6% [6.1, 17.6] (n = 208) |  |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1372 | 1062 | 50.4% [46.2, 54.5] (n = 1062) | 59.7% [56.4, 62.9] (n = 1372) | 31.3% [27.5, 35.3] (n = 1062) | 5.8% [4.2, 8.0] (n = 1062) |  |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1334 | 1010 | 50.2% [46.1, 54.3] (n = 1010) | 56.9% [53.5, 60.2] (n = 1334) | 10.2% [7.8, 13.3] (n = 1010) | 2.4% [1.4, 4.0] (n = 1010) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 326 | 200 | 50.0% [41.4, 58.6] (n = 200) | 46.6% [39.6, 53.8] (n = 326) | 58.5% [49.1, 67.3] (n = 200) | 11.5% [6.7, 19.0] (n = 200) |  |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 1050 | 795 | 49.9% [45.3, 54.6] (n = 795) | 48.0% [44.2, 51.8] (n = 1050) | 33.6% [29.1, 38.4] (n = 795) | 6.3% [4.3, 9.1] (n = 716) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 368 | 284 | 49.6% [41.3, 58.0] (n = 284) | 48.6% [42.3, 55.0] (n = 368) | 44.4% [36.1, 52.9] (n = 284) | 15.1% [10.3, 21.7] (n = 284) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 894 | 673 | 49.6% [44.5, 54.7] (n = 673) | 44.3% [40.1, 48.6] (n = 894) | 99.4% [97.9, 99.8] (n = 673) | 16.0% [12.7, 20.1] (n = 673) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 294 | 220 | 49.5% [40.6, 58.6] (n = 220) | 41.2% [34.0, 48.7] (n = 294) | 86.4% [78.8, 91.5] (n = 220) | 22.7% [15.9, 31.5] (n = 220) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 316 | 212 | 49.5% [40.9, 58.2] (n = 212) | 42.4% [35.9, 49.2] (n = 316) | 22.6% [15.7, 31.5] (n = 212) | 5.7% [2.6, 11.8] (n = 212) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 350 | 254 | 48.8% [41.1, 56.6] (n = 254) | 46.0% [39.6, 52.5] (n = 350) | 64.6% [56.5, 71.9] (n = 254) | 9.1% [5.4, 14.9] (n = 254) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 348 | 253 | 48.6% [40.6, 56.7] (n = 253) | 46.0% [39.4, 52.7] (n = 348) | 51.0% [42.4, 59.5] (n = 253) | 6.7% [3.6, 12.3] (n = 253) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 304 | 208 | 48.6% [39.4, 57.8] (n = 208) | 46.7% [39.6, 53.9] (n = 304) | 85.1% [77.3, 90.6] (n = 208) | 8.7% [4.5, 15.9] (n = 208) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 376 | 270 | 48.5% [41.0, 56.1] (n = 270) | 54.3% [47.6, 60.7] (n = 376) | 18.9% [13.4, 25.9] (n = 270) | 3.0% [1.2, 6.9] (n = 270) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 336 | 262 | 48.5% [41.0, 56.0] (n = 262) | 46.7% [40.0, 53.5] (n = 336) | 88.9% [82.7, 93.1] (n = 262) | 15.3% [10.5, 21.8] (n = 262) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 346 | 269 | 48.3% [40.4, 56.4] (n = 269) | 43.6% [37.4, 50.1] (n = 346) | 29.4% [22.3, 37.5] (n = 269) | 8.9% [5.3, 14.6] (n = 269) |  |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 882 | 656 | 48.3% [43.2, 53.4] (n = 656) | 43.9% [39.8, 48.0] (n = 882) | 92.8% [89.5, 95.2] (n = 656) | 9.6% [6.9, 13.2] (n = 656) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 296 | 235 | 47.7% [39.7, 55.7] (n = 235) | 38.9% [31.7, 46.5] (n = 296) | 56.2% [47.4, 64.5] (n = 235) | 8.9% [5.1, 15.2] (n = 235) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 312 | 221 | 47.5% [39.1, 56.1] (n = 221) | 48.7% [42.2, 55.3] (n = 312) | 92.3% [86.0, 95.9] (n = 221) | 11.3% [6.6, 18.7] (n = 221) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 244 | 158 | 47.5% [37.5, 57.6] (n = 158) | 34.8% [27.5, 43.0] (n = 244) | 86.7% [77.9, 92.4] (n = 158) | 26.6% [18.5, 36.7] (n = 158) |  |
| undead_banshee | Undead | STRONG | 18 | 280 | 205 | 47.3% [38.4, 56.4] (n = 205) | 42.9% [35.7, 50.3] (n = 280) | 93.2% [86.5, 96.7] (n = 205) | 16.1% [10.4, 24.0] (n = 205) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 1068 | 754 | 46.8% [42.0, 51.7] (n = 754) | 49.3% [45.5, 53.2] (n = 1068) | 36.5% [31.9, 41.3] (n = 754) | 5.8% [4.0, 8.5] (n = 754) |  |
| beast_woolly_mammoth | Beast | STRONG | 18 | 304 | 203 | 46.8% [38.0, 55.8] (n = 203) | 37.2% [30.6, 44.2] (n = 304) | 49.8% [40.3, 59.2] (n = 203) | 22.7% [15.6, 31.7] (n = 203) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 324 | 239 | 46.4% [38.3, 54.8] (n = 239) | 40.7% [34.0, 47.8] (n = 324) | 49.0% [40.2, 57.8] (n = 239) | 7.1% [3.9, 12.6] (n = 239) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 282 | 212 | 46.2% [37.5, 55.2] (n = 212) | 47.5% [39.8, 55.4] (n = 282) | 42.5% [33.9, 51.4] (n = 212) | 7.1% [3.4, 14.1] (n = 212) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 210 | 143 | 46.2% [35.6, 57.0] (n = 143) | 35.2% [27.2, 44.2] (n = 210) | 97.2% [90.3, 99.2] (n = 143) | 30.9% [21.7, 42.0] (n = 139) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 332 | 222 | 45.9% [37.5, 54.7] (n = 222) | 48.5% [41.9, 55.1] (n = 332) | 27.9% [20.4, 36.9] (n = 222) | 1.4% [0.3, 5.1] (n = 222) |  |
| pirate_mutineer | Pirate | MODERATE | 19 | 300 | 203 | 45.8% [36.9, 55.0] (n = 203) | 41.0% [34.0, 48.4] (n = 300) | 38.9% [29.9, 48.8] (n = 203) | 5.9% [2.7, 12.3] (n = 203) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 342 | 251 | 45.4% [37.2, 53.9] (n = 251) | 45.9% [39.3, 52.7] (n = 342) | 36.3% [28.7, 44.6] (n = 251) | 9.6% [5.6, 15.8] (n = 251) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 238 | 163 | 45.4% [35.5, 55.7] (n = 163) | 27.7% [20.8, 35.9] (n = 238) | 90.8% [82.8, 95.3] (n = 163) | 35.6% [26.4, 46.0] (n = 163) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 306 | 258 | 45.3% [37.5, 53.5] (n = 258) | 44.4% [37.3, 51.8] (n = 306) | 94.6% [89.2, 97.4] (n = 258) | 9.6% [5.4, 16.4] (n = 250) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 350 | 240 | 45.0% [37.1, 53.2] (n = 240) | 50.6% [44.1, 57.0] (n = 350) | 37.5% [29.9, 45.7] (n = 240) | 5.8% [2.9, 11.5] (n = 240) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 270 | 209 | 44.5% [35.7, 53.7] (n = 209) | 38.1% [30.6, 46.3] (n = 270) | 96.2% [90.5, 98.5] (n = 209) | 16.3% [10.5, 24.4] (n = 209) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 328 | 234 | 44.4% [35.7, 53.6] (n = 234) | 49.1% [41.9, 56.3] (n = 328) | 34.6% [26.6, 43.7] (n = 234) | 7.7% [4.1, 13.9] (n = 234) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 318 | 248 | 44.4% [36.7, 52.3] (n = 248) | 46.5% [39.7, 53.5] (n = 318) | 52.4% [44.3, 60.4] (n = 248) | 8.1% [4.6, 13.9] (n = 248) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 368 | 305 | 44.3% [36.8, 52.0] (n = 305) | 50.0% [43.4, 56.6] (n = 368) | 2.6% [1.0, 6.5] (n = 305) | 0.7% [0.1, 3.6] (n = 305) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 346 | 242 | 43.8% [35.8, 52.1] (n = 242) | 48.6% [41.6, 55.5] (n = 346) | 88.0% [81.2, 92.6] (n = 242) | 10.3% [6.3, 16.5] (n = 242) |  |
| mage_ley_walker | Mage | WEAK | 21 | 492 | 368 | 43.8% [37.1, 50.6] (n = 368) | 53.5% [48.2, 58.6] (n = 492) | 4.9% [2.6, 9.0] (n = 368) | 0.0% [0.0, 1.0] (n = 368) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 346 | 243 | 43.6% [35.6, 52.0] (n = 243) | 44.8% [38.2, 51.6] (n = 346) | 97.1% [92.7, 98.9] (n = 243) | 9.9% [5.9, 16.0] (n = 243) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 284 | 193 | 43.5% [34.1, 53.4] (n = 193) | 43.7% [36.0, 51.6] (n = 284) | 97.4% [92.4, 99.1] (n = 193) | 21.2% [14.0, 31.0] (n = 193) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 260 | 194 | 43.3% [34.4, 52.7] (n = 194) | 38.1% [30.3, 46.6] (n = 260) | 92.3% [85.4, 96.1] (n = 194) | 21.6% [14.5, 31.0] (n = 194) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 368 | 253 | 43.1% [35.3, 51.2] (n = 253) | 52.7% [46.6, 58.8] (n = 368) | 48.6% [39.7, 57.6] (n = 253) | 12.6% [7.8, 19.9] (n = 253) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 294 | 216 | 43.1% [34.4, 52.1] (n = 216) | 44.6% [37.7, 51.7] (n = 294) | 39.4% [30.7, 48.7] (n = 216) | 5.6% [2.6, 11.6] (n = 216) |  |
| beast_den_mother | Beast | MODERATE | 20 | 430 | 309 | 43.0% [35.7, 50.7] (n = 309) | 50.9% [44.9, 56.9] (n = 430) | 54.4% [46.2, 62.3] (n = 309) | 7.6% [4.6, 12.4] (n = 303) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 264 | 187 | 42.8% [33.6, 52.5] (n = 187) | 36.0% [29.2, 43.4] (n = 264) | 58.8% [49.1, 67.9] (n = 187) | 15.5% [9.8, 23.6] (n = 187) |  |
| demon_chaos_imp | Demon | MODERATE | 19 | 318 | 221 | 42.5% [33.7, 51.8] (n = 221) | 46.2% [39.3, 53.3] (n = 318) | 95.5% [89.9, 98.0] (n = 221) | 9.5% [5.1, 17.1] (n = 221) |  |
| undead_grave_warden | Undead | STRONG | 18 | 216 | 135 | 42.2% [31.5, 53.7] (n = 135) | 39.4% [31.1, 48.2] (n = 216) | 86.7% [76.5, 92.8] (n = 135) | 12.6% [6.7, 22.5] (n = 135) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 310 | 189 | 41.8% [32.3, 52.0] (n = 189) | 44.5% [37.8, 51.5] (n = 310) | 54.5% [44.7, 63.9] (n = 189) | 11.6% [6.6, 19.7] (n = 189) |  |
| demon_soul_taker | Demon | STRONG | 18 | 310 | 211 | 41.7% [33.1, 50.8] (n = 211) | 38.4% [31.3, 46.0] (n = 310) | 92.4% [85.9, 96.1] (n = 211) | 18.5% [12.2, 26.9] (n = 211) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 368 | 306 | 41.5% [34.2, 49.3] (n = 306) | 43.5% [36.8, 50.4] (n = 368) | 95.4% [90.9, 97.7] (n = 306) | 7.5% [4.3, 12.7] (n = 306) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 272 | 188 | 41.5% [32.2, 51.5] (n = 188) | 38.6% [30.9, 46.9] (n = 272) | 93.1% [86.3, 96.6] (n = 188) | 23.4% [15.9, 33.0] (n = 188) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 390 | 280 | 41.4% [34.1, 49.2] (n = 280) | 47.7% [41.7, 53.8] (n = 390) | 22.1% [16.3, 29.4] (n = 280) | 11.1% [7.2, 16.7] (n = 280) |  |
| samurai_stance_master | Samurai | MODERATE | 19 | 328 | 230 | 41.3% [33.4, 49.7] (n = 230) | 44.8% [37.9, 51.9] (n = 328) | 56.5% [47.3, 65.3] (n = 230) | 12.5% [7.9, 19.2] (n = 224) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 324 | 216 | 41.2% [33.0, 49.9] (n = 216) | 43.5% [36.8, 50.5] (n = 324) | 95.4% [89.6, 98.0] (n = 216) | 10.2% [5.9, 17.1] (n = 216) |  |
| undead_ghoul | Undead | MODERATE | 19 | 330 | 249 | 41.0% [33.3, 49.1] (n = 249) | 45.8% [39.3, 52.3] (n = 330) | 95.2% [89.9, 97.8] (n = 249) | 8.8% [5.1, 15.0] (n = 249) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 768 | 544 | 40.6% [35.2, 46.3] (n = 544) | 39.7% [35.4, 44.2] (n = 768) | 47.2% [41.5, 53.0] (n = 544) | 11.2% [8.1, 15.3] (n = 544) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 310 | 217 | 40.6% [32.5, 49.1] (n = 217) | 43.5% [36.7, 50.6] (n = 310) | 38.2% [29.7, 47.6] (n = 217) | 6.5% [3.2, 12.4] (n = 217) |  |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 286 | 195 | 40.5% [31.6, 50.1] (n = 195) | 40.9% [33.9, 48.3] (n = 286) | 97.9% [92.8, 99.4] (n = 195) | 13.8% [8.4, 21.8] (n = 189) |  |
| demon_night_terror | Demon | MODERATE | 19 | 290 | 207 | 40.1% [31.6, 49.2] (n = 207) | 41.0% [33.9, 48.6] (n = 290) | 23.2% [15.5, 33.2] (n = 207) | 8.2% [4.1, 15.7] (n = 207) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 268 | 182 | 39.6% [29.9, 50.1] (n = 182) | 45.5% [37.6, 53.7] (n = 268) | 47.3% [37.1, 57.6] (n = 182) | 12.1% [7.1, 19.8] (n = 182) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 238 | 173 | 39.3% [29.7, 49.8] (n = 173) | 40.8% [33.3, 48.7] (n = 238) | 93.1% [85.6, 96.8] (n = 173) | 20.7% [13.4, 30.6] (n = 169) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 260 | 167 | 38.9% [29.6, 49.1] (n = 167) | 46.2% [38.1, 54.4] (n = 260) | 95.2% [88.5, 98.1] (n = 167) | 22.2% [14.8, 31.9] (n = 167) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 268 | 203 | 38.9% [30.4, 48.1] (n = 203) | 38.1% [30.8, 45.9] (n = 268) | 94.6% [88.5, 97.5] (n = 203) | 17.1% [11.2, 25.3] (n = 199) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 320 | 227 | 38.8% [30.4, 47.8] (n = 227) | 49.7% [42.8, 56.6] (n = 320) | 66.1% [57.5, 73.7] (n = 227) | 7.5% [4.0, 13.6] (n = 227) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 304 | 202 | 38.6% [29.9, 48.1] (n = 202) | 38.5% [31.9, 45.5] (n = 304) | 26.7% [19.0, 36.3] (n = 202) | 4.0% [1.6, 9.8] (n = 200) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 332 | 239 | 38.5% [30.9, 46.7] (n = 239) | 38.0% [31.7, 44.7] (n = 332) | 81.6% [73.4, 87.7] (n = 239) | 28.3% [21.1, 36.8] (n = 233) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 232 | 145 | 37.9% [28.1, 48.8] (n = 145) | 28.9% [21.8, 37.2] (n = 232) | 95.9% [88.6, 98.6] (n = 145) | 28.3% [19.7, 38.8] (n = 145) |  |
| knight_silver_templar | Knight | MODERATE | 19 | 850 | 582 | 37.5% [32.2, 43.0] (n = 582) | 38.6% [34.3, 43.0] (n = 850) | 29.2% [24.4, 34.5] (n = 582) | 2.9% [1.6, 5.4] (n = 582) | low |
| undead_gravebound_champion | Undead | STRONG | 18 | 272 | 179 | 37.4% [28.3, 47.6] (n = 179) | 41.2% [34.0, 48.7] (n = 272) | 73.2% [63.0, 81.4] (n = 179) | 19.0% [12.4, 28.0] (n = 179) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 340 | 257 | 37.4% [29.9, 45.4] (n = 257) | 44.1% [37.4, 51.1] (n = 340) | 26.1% [19.5, 33.9] (n = 257) | 6.6% [3.5, 12.2] (n = 257) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 254 | 164 | 37.2% [28.1, 47.3] (n = 164) | 35.4% [27.9, 43.8] (n = 254) | 85.4% [76.3, 91.3] (n = 164) | 21.3% [14.2, 30.9] (n = 164) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 282 | 194 | 36.6% [27.8, 46.5] (n = 194) | 37.9% [31.1, 45.3] (n = 282) | 91.2% [84.2, 95.3] (n = 194) | 24.2% [17.2, 33.0] (n = 190) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 246 | 154 | 36.4% [27.0, 46.9] (n = 154) | 29.3% [22.3, 37.3] (n = 246) | 96.1% [89.1, 98.7] (n = 154) | 26.6% [18.4, 36.9] (n = 154) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 292 | 198 | 36.4% [28.2, 45.4] (n = 198) | 41.1% [34.2, 48.3] (n = 292) | 55.1% [45.4, 64.3] (n = 198) | 11.1% [6.6, 18.2] (n = 198) |  |
| mech_power_converter | Mech | MODERATE | 19 | 318 | 216 | 36.1% [28.1, 45.0] (n = 216) | 43.1% [36.5, 49.9] (n = 318) | 58.3% [49.6, 66.6] (n = 216) | 9.3% [5.1, 16.2] (n = 216) | low |
| mech_siege_frame | Mech | STRONG | 18 | 274 | 205 | 36.1% [27.7, 45.4] (n = 205) | 34.7% [28.1, 41.9] (n = 274) | 64.4% [54.9, 72.8] (n = 205) | 11.2% [6.3, 19.3] (n = 205) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 256 | 167 | 35.9% [27.2, 45.7] (n = 167) | 32.4% [25.4, 40.3] (n = 256) | 95.2% [88.3, 98.1] (n = 167) | 15.0% [9.0, 23.9] (n = 167) |  |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 270 | 198 | 35.9% [27.2, 45.6] (n = 198) | 41.1% [33.7, 49.0] (n = 270) | 96.0% [90.1, 98.4] (n = 198) | 20.7% [14.0, 29.6] (n = 198) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 248 | 174 | 35.6% [26.9, 45.4] (n = 174) | 29.0% [22.0, 37.2] (n = 248) | 96.6% [90.3, 98.8] (n = 174) | 29.3% [21.1, 39.1] (n = 174) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 310 | 229 | 35.4% [27.5, 44.1] (n = 229) | 38.4% [31.8, 45.5] (n = 310) | 93.9% [88.1, 97.0] (n = 229) | 11.9% [7.4, 18.6] (n = 226) | low |
| celestial_choir_herald | Celestial | STRONG | 18 | 278 | 198 | 35.4% [26.9, 44.8] (n = 198) | 39.2% [32.3, 46.6] (n = 278) | 80.3% [71.1, 87.1] (n = 198) | 14.6% [9.3, 22.2] (n = 198) | low |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 228 | 146 | 34.9% [25.2, 46.1] (n = 146) | 35.1% [27.4, 43.7] (n = 228) | 98.6% [92.6, 99.8] (n = 146) | 19.9% [12.2, 30.7] (n = 146) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 236 | 155 | 34.8% [25.3, 45.8] (n = 155) | 36.0% [28.5, 44.2] (n = 236) | 94.8% [87.4, 98.0] (n = 155) | 20.0% [12.4, 30.7] (n = 155) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 360 | 262 | 34.7% [27.8, 42.4] (n = 262) | 38.3% [32.3, 44.8] (n = 360) | 49.2% [41.3, 57.2] (n = 262) | 8.0% [4.6, 13.6] (n = 262) | low |
| undead_revenant | Undead | MODERATE | 19 | 302 | 205 | 34.6% [26.5, 43.8] (n = 205) | 46.4% [39.1, 53.8] (n = 302) | 15.1% [9.4, 23.3] (n = 205) | 4.4% [1.8, 10.1] (n = 205) | low |
| pirate_blackwake | Pirate | STRONG | 18 | 262 | 191 | 34.6% [26.5, 43.6] (n = 191) | 37.4% [30.5, 44.9] (n = 262) | 29.3% [21.1, 39.2] (n = 191) | 6.3% [2.9, 12.9] (n = 191) | low |
| mech_assimilator | Mech | STRONG | 18 | 262 | 204 | 34.3% [26.2, 43.4] (n = 204) | 38.5% [31.7, 45.9] (n = 262) | 85.8% [78.2, 91.0] (n = 204) | 20.6% [14.1, 29.0] (n = 204) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 312 | 222 | 34.2% [26.8, 42.5] (n = 222) | 41.7% [34.6, 49.1] (n = 312) | 100.0% [98.3, 100.0] (n = 222) | 5.0% [2.3, 10.7] (n = 218) | low |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 210 | 149 | 34.2% [24.8, 45.1] (n = 149) | 22.9% [16.4, 31.0] (n = 210) | 94.0% [86.7, 97.4] (n = 149) | 23.5% [15.8, 33.5] (n = 149) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 284 | 221 | 33.9% [25.8, 43.2] (n = 221) | 34.9% [28.1, 42.2] (n = 284) | 32.1% [24.2, 41.2] (n = 221) | 0.9% [0.2, 5.0] (n = 221) | low |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 194 | 136 | 33.8% [23.8, 45.6] (n = 136) | 29.9% [22.1, 39.0] (n = 194) | 86.0% [75.9, 92.4] (n = 136) | 18.4% [11.3, 28.5] (n = 136) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 326 | 219 | 33.3% [25.2, 42.6] (n = 219) | 41.7% [35.0, 48.7] (n = 326) | 43.4% [34.3, 52.9] (n = 219) | 11.4% [6.8, 18.6] (n = 219) | low |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 868 | 580 | 33.1% [28.2, 38.4] (n = 580) | 37.7% [33.6, 41.9] (n = 868) | 100.0% [99.3, 100.0] (n = 580) | 12.5% [9.0, 17.0] (n = 497) | low |
| samurai_sword_saint | Samurai | STRONG | 18 | 260 | 191 | 33.0% [24.8, 42.3] (n = 191) | 38.1% [30.8, 45.9] (n = 260) | 70.7% [61.2, 78.6] (n = 191) | 9.4% [5.2, 16.5] (n = 191) | low |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 254 | 170 | 32.9% [24.5, 42.7] (n = 170) | 30.7% [24.2, 38.1] (n = 254) | 95.9% [89.6, 98.4] (n = 170) | 18.2% [11.7, 27.2] (n = 170) | low |
| knight_banner_bearer | Knight | STRONG | 17 | 248 | 165 | 32.7% [23.7, 43.3] (n = 165) | 30.6% [23.6, 38.8] (n = 248) | 99.4% [96.6, 99.9] (n = 165) | 20.0% [13.0, 29.5] (n = 165) | low |
| ninja_silent_fang | Ninja | STRONG | 18 | 302 | 200 | 32.5% [24.6, 41.6] (n = 200) | 38.1% [31.5, 45.2] (n = 302) | 52.5% [43.1, 61.8] (n = 200) | 9.0% [5.0, 15.8] (n = 200) | low |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 270 | 198 | 32.3% [24.3, 41.5] (n = 198) | 31.5% [24.6, 39.3] (n = 270) | 98.0% [92.9, 99.4] (n = 198) | 16.7% [10.8, 24.8] (n = 198) | low |
| undead_wraith | Undead | MODERATE | 19 | 304 | 223 | 31.8% [24.3, 40.4] (n = 223) | 42.1% [35.1, 49.5] (n = 304) | 44.4% [35.6, 53.5] (n = 223) | 7.6% [4.2, 13.5] (n = 223) | low |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 246 | 173 | 30.6% [22.6, 40.1] (n = 173) | 26.8% [20.2, 34.7] (n = 246) | 96.0% [89.8, 98.5] (n = 173) | 26.0% [18.5, 35.3] (n = 173) | low |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 852 | 601 | 30.3% [25.5, 35.5] (n = 601) | 32.3% [28.2, 36.6] (n = 852) | 37.1% [31.9, 42.6] (n = 601) | 7.2% [4.8, 10.6] (n = 601) | low |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 244 | 164 | 29.9% [21.2, 40.3] (n = 164) | 27.9% [21.0, 35.9] (n = 244) | 96.3% [89.8, 98.7] (n = 164) | 19.5% [12.5, 29.2] (n = 164) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 320 | 225 | 29.8% [22.0, 38.9] (n = 225) | 49.7% [42.9, 56.5] (n = 320) | 29.3% [22.2, 37.7] (n = 225) | 6.7% [3.4, 12.6] (n = 225) | low |
| samurai_parry_master | Samurai | MODERATE | 19 | 358 | 230 | 29.6% [22.0, 38.4] (n = 230) | 37.7% [31.6, 44.3] (n = 358) | 28.7% [21.0, 37.8] (n = 230) | 3.0% [1.2, 7.8] (n = 230) | low |
| mage_alchemist | Mage | STRONG | 18 | 260 | 185 | 29.2% [21.3, 38.6] (n = 185) | 31.9% [25.1, 39.7] (n = 260) | 95.7% [89.5, 98.3] (n = 185) | 11.9% [6.9, 19.6] (n = 185) | low |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 250 | 185 | 29.2% [21.1, 38.9] (n = 185) | 23.6% [16.9, 31.9] (n = 250) | 92.4% [85.3, 96.3] (n = 185) | 24.3% [16.9, 33.7] (n = 185) | low |
| mage_chronomancer | Mage | STRONG | 17 | 240 | 156 | 28.8% [20.3, 39.2] (n = 156) | 23.8% [17.5, 31.4] (n = 240) | 96.2% [89.3, 98.7] (n = 156) | 10.3% [5.6, 18.0] (n = 156) | low |
| spirit_shapeshifter | Spirit | STRONG | 17 | 240 | 154 | 28.6% [19.5, 39.8] (n = 154) | 35.8% [27.9, 44.7] (n = 240) | 100.0% [97.6, 100.0] (n = 154) | 19.5% [12.4, 29.2] (n = 154) | low |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 252 | 180 | 27.8% [20.1, 37.0] (n = 180) | 31.0% [23.9, 39.0] (n = 252) | 100.0% [97.9, 100.0] (n = 180) | 18.8% [12.4, 27.4] (n = 176) | low |
| pirate_powder_monkey | Pirate | STRONG | 17 | 224 | 147 | 27.2% [19.0, 37.3] (n = 147) | 31.7% [24.3, 40.2] (n = 224) | 97.3% [90.7, 99.2] (n = 147) | 8.2% [4.0, 16.1] (n = 147) | low |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 266 | 171 | 26.9% [18.8, 36.8] (n = 171) | 27.1% [20.7, 34.6] (n = 266) | 98.2% [93.4, 99.5] (n = 171) | 15.2% [9.3, 24.0] (n = 171) | low |
| undead_lich | Undead | EXCEPTIONAL | 15 | 230 | 150 | 26.7% [18.6, 36.7] (n = 150) | 34.3% [26.6, 43.0] (n = 230) | 97.3% [90.8, 99.3] (n = 150) | 18.7% [11.9, 28.1] (n = 150) | low |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 228 | 168 | 24.4% [16.6, 34.3] (n = 168) | 28.1% [21.1, 36.3] (n = 228) | 92.3% [85.1, 96.1] (n = 168) | 8.3% [3.8, 17.1] (n = 168) | low |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 236 | 175 | 20.0% [13.2, 29.1] (n = 175) | 29.7% [22.5, 38.0] (n = 236) | 38.3% [29.2, 48.3] (n = 175) | 5.7% [2.5, 12.7] (n = 175) | low |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 224 | 167 | 19.2% [12.1, 29.0] (n = 167) | 28.6% [21.2, 37.3] (n = 224) | 100.0% [97.8, 100.0] (n = 167) | 9.9% [5.1, 18.4] (n = 161) | low |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 256 | 189 | 10.6% [6.2, 17.5] (n = 189) | 23.4% [17.2, 31.1] (n = 256) | 100.0% [98.0, 100.0] (n = 189) | 7.4% [3.7, 14.1] (n = 189) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 493 | 61.1% [55.2, 66.6] (n = 493) | 19.7% [15.3, 24.9] (n = 493) |
| awakening | universal | 546 | 53.8% [48.1, 59.5] (n = 546) | 11.2% [8.1, 15.2] (n = 546) |
| battle-hymn | universal | 755 | 48.9% [44.0, 53.7] (n = 755) | 13.1% [10.3, 16.6] (n = 755) |
| beast-feral-rage | Beast | 147 | 75.5% [64.7, 83.9] (n = 147) | 22.4% [14.7, 32.7] (n = 147) |
| beast-pack-call | Beast | 161 | 72.7% [62.3, 81.1] (n = 161) | 20.5% [13.2, 30.4] (n = 161) |
| beast-savage-bite | Beast | 108 | 63.0% [50.0, 74.3] (n = 108) | 19.4% [11.5, 31.0] (n = 108) |
| berserker-draught | universal | 432 | 58.3% [51.9, 64.5] (n = 432) | 14.4% [10.2, 19.8] (n = 432) |
| celestial-divine-blessing | Celestial | 152 | 69.7% [59.0, 78.7] (n = 152) | 23.7% [15.7, 34.1] (n = 152) |
| celestial-last-light | Celestial | 113 | 61.1% [48.4, 72.4] (n = 113) | 15.9% [8.7, 27.4] (n = 113) |
| celestial-purify | Celestial | 142 | 42.3% [32.1, 53.1] (n = 142) | 9.9% [5.2, 17.9] (n = 142) |
| demon-blood-pact | Demon | 134 | 77.6% [66.8, 85.6] (n = 134) | 27.6% [18.8, 38.6] (n = 134) |
| demon-damnation | Demon | 102 | 46.1% [33.5, 59.2] (n = 102) | 15.6% [7.9, 28.3] (n = 90) |
| demon-hex-of-ruin | Demon | 159 | 70.4% [60.2, 79.0] (n = 159) | 22.6% [15.1, 32.5] (n = 159) |
| dragon-dragonfire | Dragon | 149 | 61.7% [51.0, 71.5] (n = 149) | 14.8% [8.7, 24.0] (n = 149) |
| dragon-dragonscale | Dragon | 150 | 68.7% [57.9, 77.8] (n = 150) | 16.7% [10.2, 25.9] (n = 150) |
| dragon-tyrants-roar | Dragon | 185 | 59.5% [49.8, 68.4] (n = 185) | 13.5% [8.0, 21.9] (n = 185) |
| dual-momentum | universal | 2305 | 78.0% [75.7, 80.1] (n = 2305) | 18.4% [16.3, 20.7] (n = 2305) |
| equal-footing | universal | 516 | 48.3% [42.4, 54.2] (n = 516) | 16.0% [12.3, 20.5] (n = 512) |
| eye-of-calm | universal | 748 | 38.1% [33.5, 42.9] (n = 748) | 9.3% [6.8, 12.8] (n = 675) |
| flame-blade | universal | 460 | 61.3% [55.1, 67.1] (n = 460) | 20.7% [16.1, 26.1] (n = 460) |
| focus | universal | 465 | 60.4% [54.4, 66.2] (n = 465) | 16.8% [12.7, 21.9] (n = 465) |
| hex-of-weakness | universal | 448 | 55.8% [49.5, 62.0] (n = 448) | 11.2% [7.9, 15.6] (n = 448) |
| iron-fortress | universal | 487 | 63.7% [57.8, 69.1] (n = 487) | 22.2% [17.8, 27.3] (n = 487) |
| knight-aegis | Knight | 124 | 54.8% [42.7, 66.5] (n = 124) | 8.1% [4.1, 15.3] (n = 124) |
| knight-hold-the-line | Knight | 116 | 67.2% [55.0, 77.5] (n = 116) | 24.1% [15.3, 36.0] (n = 116) |
| knight-rally-banner | Knight | 138 | 71.7% [61.1, 80.4] (n = 138) | 13.0% [7.1, 22.7] (n = 138) |
| lightning-dash | universal | 531 | 61.8% [55.8, 67.4] (n = 531) | 20.3% [16.0, 25.5] (n = 531) |
| mage-arcane-surge | Mage | 148 | 64.2% [53.2, 73.9] (n = 148) | 29.7% [20.8, 40.5] (n = 148) |
| mage-counterspell | Mage | 104 | 63.5% [50.5, 74.7] (n = 104) | 12.5% [6.1, 23.8] (n = 104) |
| mage-transmutation | Mage | 112 | 49.1% [36.7, 61.6] (n = 112) | 13.4% [7.0, 24.0] (n = 112) |
| mech-adaptive-shift | Mech | 148 | 53.4% [42.5, 64.0] (n = 148) | 12.8% [7.1, 22.2] (n = 148) |
| mech-countermeasure | Mech | 145 | 60.7% [49.7, 70.7] (n = 145) | 20.0% [12.8, 29.8] (n = 145) |
| mech-overclock | Mech | 136 | 66.9% [56.0, 76.3] (n = 136) | 18.4% [11.4, 28.4] (n = 136) |
| mirror-curse | universal | 413 | 43.8% [37.5, 50.4] (n = 413) | 14.5% [10.4, 20.0] (n = 413) |
| ninja-assassins-mark | Ninja | 122 | 71.3% [60.3, 80.3] (n = 122) | 15.6% [8.8, 26.1] (n = 122) |
| ninja-shadow-feint | Ninja | 127 | 70.1% [58.6, 79.5] (n = 127) | 24.4% [16.0, 35.5] (n = 127) |
| ninja-smoke-screen | Ninja | 116 | 63.8% [51.1, 74.8] (n = 116) | 14.7% [7.6, 26.4] (n = 116) |
| pirate-broadside | Pirate | 124 | 58.1% [46.2, 69.0] (n = 124) | 8.1% [3.6, 16.9] (n = 124) |
| pirate-plunder | Pirate | 101 | 75.2% [61.9, 85.1] (n = 101) | 20.8% [12.2, 33.2] (n = 101) |
| pirate-victory-rum | Pirate | 115 | 59.1% [46.8, 70.4] (n = 115) | 13.0% [6.8, 23.4] (n = 115) |
| provoke | universal | 797 | 34.6% [30.2, 39.3] (n = 797) | 15.9% [12.8, 19.7] (n = 797) |
| rebound | universal | 758 | 41.0% [36.3, 45.9] (n = 758) | 3.2% [1.9, 5.3] (n = 758) |
| reckless-charge | universal | 475 | 45.9% [39.6, 52.4] (n = 475) | 18.3% [14.1, 23.5] (n = 475) |
| samurai-focused-strike | Samurai | 127 | 65.4% [54.4, 74.9] (n = 127) | 10.2% [5.3, 19.0] (n = 127) |
| samurai-perfect-parry | Samurai | 150 | 73.3% [62.6, 81.9] (n = 150) | 13.3% [7.5, 22.6] (n = 150) |
| samurai-unwavering-blade | Samurai | 133 | 69.2% [57.7, 78.7] (n = 133) | 17.3% [10.4, 27.3] (n = 133) |
| second-wind | universal | 768 | 56.9% [52.1, 61.6] (n = 768) | 17.1% [13.8, 20.8] (n = 768) |
| silencing-seal | universal | 496 | 45.4% [39.4, 51.5] (n = 496) | 7.0% [4.5, 10.9] (n = 483) |
| siphon | universal | 723 | 56.7% [51.7, 61.5] (n = 723) | 23.9% [20.1, 28.2] (n = 723) |
| spell-shield | universal | 466 | 50.2% [44.0, 56.4] (n = 466) | 3.0% [1.5, 6.0] (n = 460) |
| spirit-mind-fog | Spirit | 125 | 64.0% [51.5, 74.9] (n = 125) | 31.2% [21.4, 43.1] (n = 125) |
| spirit-phantom-ward | Spirit | 95 | 80.0% [65.7, 89.3] (n = 95) | 14.0% [7.1, 25.8] (n = 93) |
| spirit-spirit-silence | Spirit | 124 | 64.5% [52.4, 75.0] (n = 124) | 10.8% [5.3, 21.0] (n = 120) |
| time-snare | universal | 394 | 63.5% [56.9, 69.6] (n = 394) | 17.5% [12.9, 23.4] (n = 394) |
| undead-deathless | Undead | 123 | 52.8% [41.2, 64.2] (n = 123) | 6.5% [2.5, 15.6] (n = 123) |
| undead-grave-chill | Undead | 130 | 75.4% [63.7, 84.2] (n = 130) | 20.8% [12.7, 32.0] (n = 130) |
| undead-raise-the-fallen | Undead | 120 | 64.2% [51.8, 74.9] (n = 120) | 12.5% [6.6, 22.3] (n = 120) |
| war-horn | universal | 471 | 55.2% [49.3, 61.0] (n = 471) | 9.3% [6.4, 13.4] (n = 471) |
| weakening-curse | universal | 370 | 60.8% [53.7, 67.5] (n = 370) | 18.4% [13.6, 24.5] (n = 369) |
| winters-grasp | universal | 1060 | 63.7% [59.7, 67.5] (n = 1060) | 22.3% [19.0, 25.9] (n = 1060) |

## v3-greedy vs v3-synergy

### Sets, seats and the priority marker

| Measure | Value |
|---|---|
| Sets / duels | 8000 / 33145 |
| Duels per set | 3: 1832 (22.9%); 4: 3191 (39.9%); 5: 2977 (37.2%) |
| Seat 1 wins the set | 50.0% [49.7, 50.4] (n = 8000) |
| Seat 1 wins a duel | 49.9% [49.8, 50.1] (n = 33145) |
| Initial marker holder wins the set | 49.8% [49.4, 50.1] (n = 8000) |
| Marker holder wins a duel | 50.4% [50.3, 50.6] (n = 33145) |
| Tie-breaks | FINAL_SPEED: 1653 (5.0%); NONE: 31163 (94.0%); PRIORITY_MARKER: 329 (1.0%) |

### Factions

| Faction | Offered | Drafted | Played | Duel win rate when played |
|---|---|---|---|---|
| Beast | 16460 | 6146 | 5269 | 57.0% [55.0, 58.9] (n = 5269) |
| Celestial | 31512 | 9446 | 7782 | 45.7% [44.3, 47.2] (n = 7782) |
| Demon | 16856 | 4988 | 4104 | 49.2% [47.0, 51.5] (n = 4104) |
| Dragon | 32964 | 11930 | 9990 | 53.8% [52.5, 55.1] (n = 9990) |
| Knight | 31600 | 9970 | 8307 | 53.0% [51.6, 54.4] (n = 8307) |
| Mage | 15364 | 4664 | 3857 | 45.2% [43.1, 47.4] (n = 3857) |
| Mech | 15888 | 5686 | 4569 | 45.8% [43.8, 47.9] (n = 4569) |
| Ninja | 16412 | 5864 | 4886 | 47.1% [45.1, 49.2] (n = 4886) |
| Pirate | 15360 | 5138 | 4286 | 49.1% [47.0, 51.2] (n = 4286) |
| Samurai | 16200 | 5834 | 4695 | 48.2% [46.2, 50.2] (n = 4695) |
| Spirit | 15996 | 5276 | 4410 | 49.2% [47.2, 51.2] (n = 4410) |
| Undead | 15388 | 5058 | 4135 | 51.0% [49.0, 53.1] (n = 4135) |

### Rosters and decks

| Roster profile (faction counts) | Rosters | Set win rate |
|---|---|---|
| 1+1+1+1+1 | 768 | 10.8% [8.0, 14.4] (n = 768) |
| 2+1+1+1 | 1880 | 20.6% [18.3, 23.2] (n = 1880) |
| 2+2+1 | 2232 | 35.3% [32.8, 37.9] (n = 2232) |
| 3+1+1 | 1290 | 38.9% [35.4, 42.6] (n = 1290) |
| 3+2 | 5008 | 57.4% [55.8, 59.0] (n = 5008) |
| 4+1 | 2666 | 55.4% [53.0, 57.8] (n = 2666) |
| 5 | 2156 | 87.5% [85.5, 89.3] (n = 2156) |

| Partnership eligibility of rosters | Rosters |
|---|---|
| fewer than two factions with two fighters | 8760 |
| partnership qualifies | 4066 |
| two factions with two fighters, not partners | 3174 |

| Deck archetype | Set win rate |
|---|---|
| duo | 71.1% [69.0, 73.1] (n = 3208) |
| pair-duo | 54.1% [51.9, 56.2] (n = 3276) |
| quad | 40.9% [38.7, 43.2] (n = 3220) |
| random | 26.7% [24.7, 28.8] (n = 3188) |
| ready | 57.3% [55.0, 59.6] (n = 3108) |

### Synergy activation

Per side-duel (one side's fighter in one duel; 66290 side-duels). *Selected*: chosen by the synergy rules. *Applied*: at least one of its effects applied. *Suppressed*: suppressed in the duel. *Not applied*: neither (a condition that did not hold, or every effect negated or without effect). Win rate: of the side that had it.

| Type | Selected | Rate | Applied | Suppressed | Not applied | Win rate |
|---|---|---|---|---|---|---|
| tier I | 18216 | 27.5% | 17718 | 381 | 117 | 45.8% [44.9, 46.7] (n = 18216) |
| tier II | 26782 | 40.4% | 26279 | 503 | 0 | 55.0% [54.3, 55.6] (n = 26782) |
| tier III | 8754 | 13.2% | 8550 | 204 | 0 | 69.0% [67.9, 70.1] (n = 8754) |
| partnership | 16243 | 24.5% | 15891 | 344 | 8 | 57.9% [57.0, 58.8] (n = 16243) |
| pair same-faction | 14600 | 22.0% | 14359 | 235 | 6 | 49.7% [48.7, 50.6] (n = 14600) |
| pair cross-faction | 11843 | 17.9% | 11513 | 291 | 39 | 47.3% [46.2, 48.4] (n = 11843) |
| chain 1-faction | 11644 | 17.6% | 11432 | 212 | 0 | 78.2% [77.3, 79.2] (n = 11644) |
| chain 2-faction | 200 | 0.3% | 196 | 4 | 0 | 54.0% [45.3, 62.5] (n = 200) |
| chain 3-faction | 204 | 0.3% | 197 | 7 | 0 | 38.2% [29.5, 47.8] (n = 204) |

| Two-fighter pairs versus three-fighter chains | Value |
|---|---|
| Pairs / chains selected | 26443 / 12048 |
| Chains that replaced an authored pair (share of chains) | pair cross-faction: 404 (3.4%); pair same-faction: 11644 (96.6%) |
| Most selected synergies | dragon-roost-ii (4573), knight-guard-ii (3264), celestial-host-ii (3171), dragon-roost-i (2804), knight-guard-i (2654), celestial-host-i (2347), beast-wild-pack-ii (2267), wing-and-claw (2257) |

### Stacking

| Measure | Value |
|---|---|
| Synergies per fighter | 0: 7815 (11.8%); 1: 20530 (31.0%); 2: 25879 (39.0%); 3: 12066 (18.2%) |
| Duel win rate with 0 synergies | 28.4% [27.0, 29.8] (n = 7815) |
| Duel win rate with 1 synergies | 40.0% [39.3, 40.7] (n = 20530) |
| Duel win rate with 2 synergies | 60.7% [60.0, 61.3] (n = 25879) |
| Duel win rate with 3 synergies | 58.1% [57.0, 59.2] (n = 12066) |
| Applied effects on a fighter | mean 3.19, sd 1.53 |
| Own sources with an applied effect | mean 2.41, sd 1.17 |
| Own synergies decided the duel (winner flips without them) | 28.8% [28.4, 29.3] (n = 58475) |
| Counterfactuals not replayable (excluded from the decisive rates) | ability: 118; magic card: 115; own ability: 118; own magic: 115 |

### Counters

| Measure | Value |
|---|---|
| Counter outcomes | counter bonus withheld (cancelled): 1129 (3.4%); no counter: 12333 (37.2%); one side's counter bonus applied: 19683 (59.4%) |
| The sole counter bonus wins the duel | 75.3% [74.4, 76.1] (n = 19683) |
| Counter cycle | normal: 32244 (97.3%); reversed: 901 (2.7%) |

### Magic

| Measure | Value |
|---|---|
| Side-duels with committed magic | 41.3% [41.2, 41.5] (n = 66290) |
| Side with magic wins | 65.1% [64.3, 65.8] (n = 27396) |
| Own magic decided the duel | 19.5% [18.9, 20.1] (n = 27281) |
| Suppressed committed magic | armor-shatter: 10; awakening: 10; battle-hymn: 8; beast-pack-call: 2; berserker-draught: 10; demon-damnation: 2; dragon-tyrants-roar: 9; dual-momentum: 18; equal-footing: 11; eye-of-calm: 4; flame-blade: 8; focus: 14; hex-of-weakness: 16; iron-fortress: 5; knight-rally-banner: 2; lightning-dash: 6; mage-counterspell: 1; mirror-curse: 11; ninja-smoke-screen: 2; pirate-victory-rum: 2; provoke: 6; rebound: 8; reckless-charge: 12; samurai-focused-strike: 2; samurai-unwavering-blade: 2; silencing-seal: 6; siphon: 4; spell-shield: 4; spirit-mind-fog: 6; time-snare: 15; undead-deathless: 2; undead-raise-the-fallen: 2; war-horn: 6; weakening-curse: 10; winters-grasp: 65 |

| Magic | Committed | Win rate when committed |
|---|---|---|
| armor-shatter | 850 | 64.8% [60.2, 69.1] (n = 850) |
| awakening | 857 | 55.0% [50.2, 59.6] (n = 857) |
| battle-hymn | 818 | 56.2% [51.7, 60.7] (n = 818) |
| beast-feral-rage | 85 | 95.3% [84.3, 98.7] (n = 85) |
| beast-pack-call | 74 | 100.0% [95.1, 100.0] (n = 74) |
| beast-savage-bite | 65 | 98.5% [91.9, 99.7] (n = 65) |
| berserker-draught | 763 | 60.7% [56.0, 65.2] (n = 763) |
| celestial-divine-blessing | 70 | 98.6% [92.3, 99.8] (n = 70) |
| celestial-last-light | 53 | 96.2% [81.4, 99.3] (n = 53) |
| celestial-purify | 56 | 83.9% [67.1, 93.0] (n = 56) |
| demon-blood-pact | 73 | 91.8% [78.4, 97.2] (n = 73) |
| demon-damnation | 46 | 89.1% [71.8, 96.4] (n = 46) |
| demon-hex-of-ruin | 72 | 90.3% [77.6, 96.1] (n = 72) |
| dragon-dragonfire | 93 | 94.6% [84.9, 98.2] (n = 93) |
| dragon-dragonscale | 100 | 89.0% [79.1, 94.5] (n = 100) |
| dragon-tyrants-roar | 96 | 81.3% [69.3, 89.3] (n = 96) |
| dual-momentum | 3914 | 77.6% [75.8, 79.4] (n = 3914) |
| equal-footing | 837 | 51.5% [46.7, 56.3] (n = 837) |
| eye-of-calm | 800 | 52.6% [47.8, 57.4] (n = 800) |
| flame-blade | 807 | 70.9% [66.6, 74.9] (n = 807) |
| focus | 868 | 63.6% [59.2, 67.7] (n = 868) |
| hex-of-weakness | 786 | 66.2% [61.3, 70.7] (n = 786) |
| iron-fortress | 854 | 68.7% [64.0, 73.1] (n = 854) |
| knight-aegis | 61 | 86.9% [71.3, 94.6] (n = 61) |
| knight-hold-the-line | 38 | 84.2% [62.5, 94.5] (n = 38) |
| knight-rally-banner | 88 | 100.0% [95.8, 100.0] (n = 88) |
| lightning-dash | 864 | 68.1% [63.7, 72.1] (n = 864) |
| mage-arcane-surge | 77 | 97.4% [91.1, 99.3] (n = 77) |
| mage-counterspell | 76 | 82.9% [69.0, 91.4] (n = 76) |
| mage-transmutation | 66 | 84.8% [70.2, 93.0] (n = 66) |
| mech-adaptive-shift | 90 | 55.6% [42.5, 67.9] (n = 90) |
| mech-countermeasure | 90 | 70.0% [55.8, 81.2] (n = 90) |
| mech-overclock | 82 | 90.2% [79.5, 95.7] (n = 82) |
| mirror-curse | 762 | 56.7% [51.9, 61.4] (n = 762) |
| ninja-assassins-mark | 71 | 85.9% [71.4, 93.7] (n = 71) |
| ninja-shadow-feint | 77 | 90.9% [79.7, 96.2] (n = 77) |
| ninja-smoke-screen | 66 | 87.9% [72.7, 95.2] (n = 66) |
| pirate-broadside | 67 | 86.6% [72.4, 94.1] (n = 67) |
| pirate-plunder | 53 | 86.8% [72.9, 94.1] (n = 53) |
| pirate-victory-rum | 47 | 95.7% [80.4, 99.2] (n = 47) |
| provoke | 803 | 48.9% [44.0, 54.0] (n = 803) |
| rebound | 794 | 42.7% [38.1, 47.4] (n = 794) |
| reckless-charge | 835 | 45.6% [41.0, 50.3] (n = 835) |
| samurai-focused-strike | 67 | 97.0% [84.9, 99.5] (n = 67) |
| samurai-perfect-parry | 89 | 95.5% [85.0, 98.8] (n = 89) |
| samurai-unwavering-blade | 56 | 91.1% [76.2, 97.0] (n = 56) |
| second-wind | 902 | 66.7% [62.3, 70.9] (n = 902) |
| silencing-seal | 884 | 52.7% [48.0, 57.4] (n = 884) |
| siphon | 734 | 70.8% [66.2, 75.1] (n = 734) |
| spell-shield | 842 | 47.6% [43.1, 52.2] (n = 842) |
| spirit-mind-fog | 74 | 97.3% [86.6, 99.5] (n = 74) |
| spirit-phantom-ward | 59 | 93.2% [81.0, 97.8] (n = 59) |
| spirit-spirit-silence | 71 | 80.3% [65.1, 89.9] (n = 71) |
| time-snare | 717 | 65.3% [60.1, 70.1] (n = 717) |
| undead-deathless | 76 | 82.9% [68.9, 91.4] (n = 76) |
| undead-grave-chill | 82 | 91.5% [79.5, 96.7] (n = 82) |
| undead-raise-the-fallen | 66 | 92.4% [79.3, 97.5] (n = 66) |
| war-horn | 812 | 54.4% [49.7, 59.1] (n = 812) |
| weakening-curse | 690 | 66.4% [61.4, 71.1] (n = 690) |
| winters-grasp | 3031 | 65.3% [62.9, 67.6] (n = 3031) |

### Events

| Measure | Value |
|---|---|
| Active | blood-moon: 889 (2.7%); chaotic-battlefield: 995 (3.0%); cherry-blossom-court: 973 (2.9%); dimensional-rift: 859 (2.6%); dragons-peak: 986 (3.0%); even-ground: 916 (2.8%); fateful-clash: 928 (2.8%); fortress-ruins: 978 (3.0%); gamblers-moon: 961 (2.9%); hailstorm: 963 (2.9%); heavens-gate: 947 (2.9%); heavy-fog: 811 (2.4%); infernal-eclipse: 1000 (3.0%); inverted-realm: 909 (2.7%); knights-kingdom: 961 (2.9%); lantern-festival: 975 (2.9%); ley-line-convergence: 910 (2.7%); meteor-shower: 948 (2.9%); mountain-pass: 907 (2.7%); null-field: 922 (2.8%); quicksand: 960 (2.9%); restless-graveyard: 923 (2.8%); sacred-ground: 956 (2.9%); scorching-sun: 862 (2.6%); scrap-foundry: 968 (2.9%); severed-bonds: 592 (1.8%); silent-sanctum: 884 (2.7%); smugglers-cove: 886 (2.7%); starlit-night: 870 (2.6%); tailwind: 971 (2.9%); titans-forge: 943 (2.8%); underdogs-arena: 834 (2.5%); untamed-wilds: 901 (2.7%); war-drums: 837 (2.5%); wild-surge: 1033 (3.1%); wind-festival: 987 (3.0%) |
| Chosen by the previous loser | blood-moon: 681; chaotic-battlefield: 727; cherry-blossom-court: 733; dimensional-rift: 667; dragons-peak: 718; even-ground: 704; fateful-clash: 692; fortress-ruins: 742; gamblers-moon: 697; hailstorm: 719; heavens-gate: 691; heavy-fog: 599; infernal-eclipse: 788; inverted-realm: 733; knights-kingdom: 745; lantern-festival: 735; ley-line-convergence: 722; meteor-shower: 712; mountain-pass: 671; null-field: 694; quicksand: 748; restless-graveyard: 703; sacred-ground: 740; scorching-sun: 674; scrap-foundry: 740; severed-bonds: 372; silent-sanctum: 700; smugglers-cove: 630; starlit-night: 670; tailwind: 727; titans-forge: 759; underdogs-arena: 650; untamed-wilds: 649; war-drums: 657; wild-surge: 829; wind-festival: 727 |
| The chooser wins the duel | 46.3% [45.5, 47.1] (n = 25145) |
| The winner of duel 1 wins the set | 63.9% [62.4, 65.3] (n = 8000) |
| Counter bonus of a countering fighter | mean 4.22, sd 0.90; max 12 |

#### Events by category

| Category | Chooser wins | Higher stat total wins | Margin | Event-conditioned abilities acted |
|---|---|---|---|---|
| faction | 47.4% [46.0, 48.8] (n = 8581) | 41.3% [39.6, 43.1] (n = 6514) | mean 5.79, sd 4.58 | 15.8% [14.0, 17.8] (n = 3226) |
| high-risk | 45.4% [43.5, 47.3] (n = 4356) | 44.7% [42.4, 47.1] (n = 3224) | mean 6.90, sd 6.07 | 11.5% [9.4, 14.1] (n = 1535) |
| special-mechanic | 45.7% [44.0, 47.3] (n = 6739) | 43.6% [41.7, 45.6] (n = 4992) | mean 5.44, sd 4.32 | 12.7% [10.8, 14.7] (n = 2577) |
| universal-stat | 45.8% [44.0, 47.7] (n = 5469) | 39.6% [37.5, 41.8] (n = 3991) | mean 5.74, sd 4.62 | 41.3% [38.0, 44.7] (n = 2081) |

#### Each event

| Event | Category | Active | Chosen | Chooser wins | Higher stat total wins | Favoured faction wins | Highest winner's power |
|---|---|---|---|---|---|---|---|
| blood-moon | universal-stat | 889 | 681 | 39.8% [34.8, 45.0] (n = 681) | 37.6% [32.0, 43.6] (n = 540) | – | 62 |
| heavy-fog | universal-stat | 811 | 599 | 52.8% [47.3, 58.1] (n = 599) | 39.0% [33.0, 45.4] (n = 420) | – | 56 |
| knights-kingdom | faction | 961 | 745 | 46.8% [42.0, 51.8] (n = 745) | 35.9% [30.3, 41.9] (n = 524) | 88.1% [81.0, 92.7] (n = 201) | 61 |
| wind-festival | faction | 987 | 727 | 42.4% [37.3, 47.6] (n = 727) | 45.1% [39.5, 51.0] (n = 567) | 72.7% [61.5, 81.7] (n = 143) | 60 |
| chaotic-battlefield | special-mechanic | 995 | 727 | 45.3% [40.2, 50.4] (n = 727) | 45.6% [39.7, 51.6] (n = 529) | – | 51 |
| hailstorm | universal-stat | 963 | 719 | 47.6% [42.4, 52.7] (n = 719) | 39.6% [33.8, 45.8] (n = 507) | – | 56 |
| tailwind | universal-stat | 971 | 727 | 44.3% [39.4, 49.3] (n = 727) | 41.7% [36.1, 47.4] (n = 504) | – | 57 |
| fortress-ruins | universal-stat | 978 | 742 | 44.3% [39.4, 49.4] (n = 742) | 40.8% [35.2, 46.7] (n = 581) | – | 70 |
| scorching-sun | universal-stat | 862 | 674 | 45.4% [40.5, 50.3] (n = 674) | 38.6% [32.7, 44.9] (n = 466) | – | 59 |
| starlit-night | universal-stat | 870 | 670 | 46.4% [41.2, 51.7] (n = 670) | 41.1% [35.0, 47.4] (n = 494) | – | 61 |
| war-drums | universal-stat | 837 | 657 | 47.2% [41.9, 52.5] (n = 657) | 38.2% [32.3, 44.4] (n = 479) | – | 72 |
| smugglers-cove | faction | 886 | 630 | 47.1% [41.9, 52.4] (n = 630) | 42.9% [36.8, 49.2] (n = 508) | 68.1% [53.8, 79.7] (n = 91) | 60 |
| ley-line-convergence | faction | 910 | 722 | 48.8% [43.7, 53.8] (n = 722) | 39.3% [33.2, 45.7] (n = 527) | 61.7% [48.7, 73.3] (n = 115) | 65 |
| cherry-blossom-court | faction | 973 | 733 | 47.2% [42.5, 52.0] (n = 733) | 38.0% [32.4, 43.9] (n = 550) | 66.7% [51.8, 78.8] (n = 108) | 57 |
| infernal-eclipse | faction | 1000 | 788 | 48.6% [43.9, 53.4] (n = 788) | 42.8% [37.2, 48.6] (n = 570) | 82.0% [70.3, 89.8] (n = 111) | 60 |
| restless-graveyard | faction | 923 | 703 | 43.8% [38.9, 48.9] (n = 703) | 42.9% [37.3, 48.8] (n = 517) | 53.2% [39.9, 66.1] (n = 94) | 56 |
| untamed-wilds | faction | 901 | 649 | 44.8% [39.8, 50.0] (n = 649) | 43.1% [37.2, 49.1] (n = 518) | 76.3% [64.9, 84.9] (n = 131) | 53 |
| heavens-gate | faction | 947 | 691 | 47.9% [42.6, 53.3] (n = 691) | 37.4% [31.7, 43.5] (n = 540) | 68.4% [59.0, 76.5] (n = 215) | 59 |
| scrap-foundry | faction | 968 | 740 | 50.3% [45.2, 55.3] (n = 740) | 43.6% [38.0, 49.4] (n = 564) | 66.7% [55.0, 76.6] (n = 114) | 56 |
| dragons-peak | faction | 986 | 718 | 48.6% [43.8, 53.5] (n = 718) | 43.4% [37.5, 49.4] (n = 549) | 76.6% [67.6, 83.6] (n = 239) | 54 |
| lantern-festival | faction | 975 | 735 | 52.1% [47.1, 57.1] (n = 735) | 41.4% [36.1, 46.9] (n = 580) | 77.9% [64.4, 87.2] (n = 113) | 67 |
| inverted-realm | special-mechanic | 909 | 733 | 43.5% [38.5, 48.7] (n = 733) | 41.9% [36.4, 47.7] (n = 515) | – | 58 |
| silent-sanctum | special-mechanic | 884 | 700 | 49.6% [44.4, 54.8] (n = 700) | 38.5% [32.8, 44.5] (n = 517) | – | 51 |
| null-field | special-mechanic | 922 | 694 | 40.2% [35.4, 45.2] (n = 694) | 45.9% [40.5, 51.4] (n = 547) | – | 56 |
| severed-bonds | special-mechanic | 592 | 372 | 44.6% [37.6, 51.9] (n = 372) | 53.3% [45.9, 60.6] (n = 345) | – | 45 |
| even-ground | special-mechanic | 916 | 704 | 46.6% [41.5, 51.7] (n = 704) | 47.0% [40.9, 53.1] (n = 547) | – | 57 |
| quicksand | special-mechanic | 960 | 748 | 45.6% [40.5, 50.7] (n = 748) | 40.2% [34.2, 46.4] (n = 528) | – | 56 |
| sacred-ground | special-mechanic | 956 | 740 | 42.4% [37.7, 47.4] (n = 740) | 38.5% [32.6, 44.7] (n = 507) | – | 58 |
| underdogs-arena | special-mechanic | 834 | 650 | 53.1% [47.8, 58.3] (n = 650) | 41.5% [35.3, 48.0] (n = 472) | – | 54 |
| mountain-pass | special-mechanic | 907 | 671 | 46.2% [41.1, 51.4] (n = 671) | 46.6% [40.6, 52.7] (n = 485) | – | 58 |
| wild-surge | high-risk | 1033 | 829 | 44.3% [39.8, 48.8] (n = 829) | 44.6% [39.3, 50.1] (n = 610) | – | 63 |
| titans-forge | high-risk | 943 | 759 | 47.0% [42.2, 52.0] (n = 759) | 45.9% [39.8, 52.1] (n = 508) | – | 94 |
| fateful-clash | high-risk | 928 | 692 | 44.7% [39.5, 49.9] (n = 692) | 45.6% [39.6, 51.7] (n = 511) | – | 56 |
| dimensional-rift | high-risk | 859 | 667 | 46.9% [42.1, 51.8] (n = 667) | 45.9% [40.2, 51.6] (n = 460) | – | 61 |
| meteor-shower | high-risk | 948 | 712 | 43.1% [38.5, 47.9] (n = 712) | 43.2% [37.6, 49.0] (n = 535) | – | 51 |
| gamblers-moon | high-risk | 961 | 697 | 46.5% [42.3, 50.7] (n = 697) | 43.7% [38.9, 48.6] (n = 600) | – | 56 |

### Duel Power

| Measure | Value |
|---|---|
| Winner's power | mean 38.50, sd 5.81; max 94 |
| Loser's power | mean 32.63, sd 4.66 |
| Margin | mean 5.88, sd 4.84; max 52 |
| Final power quantiles (10/25/50/75/90%) | 29 / 32 / 35 / 39 / 43 |
| Margin quantiles (10/25/50/75/90%) | 1 / 2 / 5 / 8 / 12 |

### Strength classes, stat totals and stances

| Group | Duel win rate when played |
|---|---|
| strength WEAK | 47.3% [47.0, 47.6] (n = 46584) |
| strength MODERATE | 53.3% [52.3, 54.2] (n = 16122) |
| strength STRONG | 68.7% [66.3, 71.1] (n = 2654) |
| strength EXCEPTIONAL | 74.6% [70.6, 78.3] (n = 930) |
| stat total 15 | 75.8% [69.3, 81.3] (n = 360) |
| stat total 16 | 73.9% [68.6, 78.5] (n = 570) |
| stat total 17 | 64.8% [58.4, 70.8] (n = 421) |
| stat total 18 | 69.5% [66.8, 72.0] (n = 2233) |
| stat total 19 | 53.1% [51.7, 54.4] (n = 8918) |
| stat total 20 | 53.5% [52.0, 55.0] (n = 7204) |
| stat total 21 | 46.7% [46.3, 47.1] (n = 41359) |
| stat total 22 | 52.1% [50.2, 53.9] (n = 5225) |
| submitted stance ATTACK | 50.8% [50.1, 51.4] (n = 30611) |
| submitted stance DEFENSE | 54.2% [53.4, 55.1] (n = 20745) |
| submitted stance SPEED | 42.6% [41.6, 43.6] (n = 14934) |
| Own ability decisive (all fighters) | 9.0% [8.7, 9.3] (n = 66172) |

### Characters

Sorted by duel win rate when played.

| Character | Faction | Strength | Total | Drafted | Played | Duel win rate | Set win when drafted | Ability acted | Ability decisive | Flag |
|---|---|---|---|---|---|---|---|---|---|---|
| beast_woolly_mammoth | Beast | STRONG | 18 | 118 | 92 | 97.8% [88.7, 99.6] (n = 92) | 72.0% [58.4, 82.5] (n = 118) | 95.7% [85.5, 98.8] (n = 92) | 22.8% [13.6, 35.8] (n = 92) |  |
| beast_beast_king | Beast | EXCEPTIONAL | 15 | 56 | 31 | 93.5% [71.0, 98.9] (n = 31) | 83.9% [68.5, 92.6] (n = 56) | 100.0% [89.0, 100.0] (n = 31) | 67.7% [43.2, 85.3] (n = 31) |  |
| beast_primal_behemoth | Beast | EXCEPTIONAL | 15 | 66 | 46 | 89.1% [71.8, 96.4] (n = 46) | 66.7% [49.6, 80.3] (n = 66) | 95.7% [79.0, 99.2] (n = 46) | 43.5% [25.6, 63.2] (n = 46) |  |
| mage_storm_caller | Mage | STRONG | 18 | 114 | 91 | 85.7% [73.7, 92.8] (n = 91) | 71.1% [58.0, 81.3] (n = 114) | 91.2% [79.7, 96.5] (n = 91) | 39.6% [28.1, 52.3] (n = 91) |  |
| knight_bastion_warden | Knight | STRONG | 18 | 284 | 200 | 85.5% [77.1, 91.2] (n = 200) | 68.3% [60.1, 75.5] (n = 284) | 92.5% [85.8, 96.2] (n = 200) | 23.0% [15.7, 32.5] (n = 200) | high |
| pirate_dread_admiral | Pirate | EXCEPTIONAL | 15 | 46 | 27 | 85.2% [59.0, 95.8] (n = 27) | 69.6% [49.1, 84.4] (n = 46) | 92.6% [67.7, 98.7] (n = 27) | 63.0% [38.5, 82.2] (n = 27) |  |
| dragon_dragon_emperor | Dragon | EXCEPTIONAL | 16 | 78 | 47 | 85.1% [68.7, 93.7] (n = 47) | 74.4% [60.7, 84.5] (n = 78) | 100.0% [92.4, 100.0] (n = 47) | 31.9% [17.4, 51.0] (n = 47) |  |
| pirate_gold_tooth | Pirate | STRONG | 18 | 92 | 61 | 83.6% [68.6, 92.3] (n = 61) | 73.9% [59.4, 84.6] (n = 92) | 95.1% [82.9, 98.7] (n = 61) | 21.3% [10.5, 38.4] (n = 61) |  |
| demon_archfiend | Demon | EXCEPTIONAL | 15 | 50 | 36 | 83.3% [60.8, 94.2] (n = 36) | 84.0% [65.2, 93.6] (n = 50) | 94.4% [74.2, 99.0] (n = 36) | 44.4% [24.6, 66.3] (n = 36) |  |
| dragon_elder_wyrm | Dragon | STRONG | 17 | 100 | 60 | 83.3% [68.2, 92.1] (n = 60) | 68.0% [53.9, 79.4] (n = 100) | 96.7% [83.3, 99.4] (n = 60) | 16.7% [7.5, 33.0] (n = 60) |  |
| demon_soul_taker | Demon | STRONG | 18 | 132 | 90 | 82.2% [68.8, 90.7] (n = 90) | 62.1% [49.6, 73.2] (n = 132) | 93.3% [82.4, 97.7] (n = 90) | 16.7% [8.1, 31.1] (n = 90) |  |
| samurai_kensei | Samurai | EXCEPTIONAL | 16 | 72 | 43 | 81.4% [62.1, 92.1] (n = 43) | 79.2% [61.9, 89.9] (n = 72) | 95.3% [77.7, 99.2] (n = 43) | 46.5% [29.1, 64.9] (n = 43) |  |
| spirit_nine_tailed_fox | Spirit | EXCEPTIONAL | 16 | 46 | 26 | 80.8% [55.5, 93.4] (n = 26) | 82.6% [58.7, 94.1] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 73.1% [50.2, 88.0] (n = 26) |  |
| celestial_sanctum_guardian | Celestial | STRONG | 17 | 68 | 45 | 80.0% [60.2, 91.4] (n = 45) | 58.8% [42.4, 73.5] (n = 68) | 91.1% [72.7, 97.5] (n = 45) | 22.2% [9.9, 42.6] (n = 45) |  |
| mech_colossus_zero | Mech | EXCEPTIONAL | 16 | 60 | 30 | 80.0% [54.8, 93.0] (n = 30) | 61.7% [43.3, 77.2] (n = 60) | 93.3% [70.2, 98.8] (n = 30) | 53.3% [31.5, 74.0] (n = 30) |  |
| knight_lionheart | Knight | EXCEPTIONAL | 16 | 54 | 34 | 79.4% [57.0, 91.8] (n = 34) | 74.1% [55.8, 86.6] (n = 54) | 100.0% [89.8, 100.0] (n = 34) | 26.5% [11.7, 49.3] (n = 34) |  |
| dragon_sky_tyrant | Dragon | STRONG | 18 | 296 | 186 | 79.0% [70.3, 85.7] (n = 186) | 71.6% [63.7, 78.4] (n = 296) | 100.0% [98.0, 100.0] (n = 186) | 17.5% [11.3, 26.2] (n = 177) | high |
| mech_omega_prototype | Mech | EXCEPTIONAL | 16 | 90 | 57 | 78.9% [61.1, 89.9] (n = 57) | 71.1% [57.4, 81.8] (n = 90) | 93.0% [77.7, 98.1] (n = 57) | 52.6% [35.6, 69.1] (n = 57) |  |
| mage_chronomancer | Mage | STRONG | 17 | 70 | 51 | 78.4% [60.8, 89.5] (n = 51) | 54.3% [38.1, 69.6] (n = 70) | 96.1% [80.8, 99.3] (n = 51) | 45.1% [28.7, 62.6] (n = 51) |  |
| ninja_paper_crane | Ninja | EXCEPTIONAL | 16 | 60 | 44 | 77.3% [56.6, 89.9] (n = 44) | 65.0% [47.1, 79.5] (n = 60) | 86.4% [66.7, 95.3] (n = 44) | 47.6% [28.3, 67.6] (n = 42) |  |
| dragon_ancient_dragon | Dragon | EXCEPTIONAL | 15 | 46 | 26 | 76.9% [49.7, 91.8] (n = 26) | 67.4% [47.5, 82.5] (n = 46) | 100.0% [87.1, 100.0] (n = 26) | 26.9% [10.9, 52.7] (n = 26) |  |
| knight_vow_keeper | Knight | EXCEPTIONAL | 15 | 60 | 43 | 76.7% [56.9, 89.2] (n = 43) | 65.0% [47.5, 79.2] (n = 60) | 100.0% [91.8, 100.0] (n = 43) | 30.2% [15.4, 50.7] (n = 43) |  |
| beast_alpha_wolf | Beast | STRONG | 18 | 138 | 77 | 76.6% [60.2, 87.7] (n = 77) | 65.9% [53.8, 76.3] (n = 138) | 77.9% [61.2, 88.7] (n = 77) | 18.2% [9.3, 32.5] (n = 77) |  |
| celestial_aurora_empress | Celestial | EXCEPTIONAL | 16 | 44 | 37 | 75.7% [53.5, 89.4] (n = 37) | 59.1% [39.6, 76.1] (n = 44) | 100.0% [90.6, 100.0] (n = 37) | 43.2% [25.0, 63.6] (n = 37) |  |
| pirate_kraken_caller | Pirate | EXCEPTIONAL | 16 | 74 | 53 | 75.5% [56.6, 87.9] (n = 53) | 81.1% [66.4, 90.3] (n = 74) | 92.5% [76.2, 97.9] (n = 53) | 35.8% [21.2, 53.6] (n = 53) |  |
| samurai_shogun | Samurai | EXCEPTIONAL | 16 | 76 | 47 | 74.5% [54.4, 87.7] (n = 47) | 72.4% [57.1, 83.8] (n = 76) | 100.0% [92.4, 100.0] (n = 47) | 44.2% [26.4, 63.6] (n = 43) |  |
| ninja_kage_master | Ninja | EXCEPTIONAL | 15 | 70 | 37 | 73.0% [50.2, 87.8] (n = 37) | 75.7% [59.8, 86.7] (n = 70) | 94.6% [74.8, 99.0] (n = 37) | 32.4% [16.4, 54.1] (n = 37) |  |
| knight_dawn_sentinel | Knight | MODERATE | 20 | 954 | 691 | 72.5% [67.7, 76.8] (n = 691) | 59.7% [55.3, 64.0] (n = 954) | 94.2% [91.3, 96.2] (n = 691) | 13.6% [10.6, 17.3] (n = 689) | high |
| dragon_arena_drake | Dragon | MODERATE | 20 | 958 | 600 | 72.3% [67.0, 77.1] (n = 600) | 59.4% [55.1, 63.5] (n = 958) | 58.3% [52.5, 63.9] (n = 600) | 16.2% [12.5, 20.7] (n = 600) | high |
| knight_banner_bearer | Knight | STRONG | 17 | 70 | 46 | 71.7% [52.2, 85.5] (n = 46) | 65.7% [48.9, 79.3] (n = 70) | 100.0% [92.3, 100.0] (n = 46) | 26.1% [13.1, 45.2] (n = 46) |  |
| samurai_twin_sword_ronin | Samurai | STRONG | 18 | 112 | 66 | 71.2% [54.2, 83.8] (n = 66) | 47.3% [35.4, 59.6] (n = 112) | 100.0% [94.5, 100.0] (n = 66) | 28.8% [16.9, 44.6] (n = 66) |  |
| demon_hellfire_warlock | Demon | STRONG | 17 | 72 | 45 | 71.1% [51.1, 85.3] (n = 45) | 65.3% [48.6, 78.9] (n = 72) | 100.0% [92.1, 100.0] (n = 45) | 8.9% [2.5, 27.3] (n = 45) |  |
| celestial_seraphim | Celestial | EXCEPTIONAL | 16 | 72 | 38 | 71.1% [50.2, 85.7] (n = 38) | 59.7% [42.9, 74.5] (n = 72) | 89.5% [68.5, 97.1] (n = 38) | 36.8% [18.9, 59.4] (n = 38) |  |
| undead_lich | Undead | EXCEPTIONAL | 15 | 64 | 48 | 70.8% [50.8, 85.1] (n = 48) | 57.8% [41.6, 72.5] (n = 64) | 95.8% [79.8, 99.3] (n = 48) | 43.8% [26.5, 62.7] (n = 48) |  |
| celestial_choir_herald | Celestial | STRONG | 18 | 140 | 82 | 70.7% [55.8, 82.2] (n = 82) | 54.3% [43.4, 64.8] (n = 140) | 81.7% [65.6, 91.3] (n = 82) | 32.9% [20.9, 47.8] (n = 82) |  |
| demon_abyss_lord | Demon | EXCEPTIONAL | 16 | 70 | 41 | 70.7% [49.1, 85.8] (n = 41) | 68.6% [53.2, 80.7] (n = 70) | 100.0% [91.4, 100.0] (n = 41) | 32.4% [15.8, 55.0] (n = 37) |  |
| spirit_grand_illusionist | Spirit | STRONG | 18 | 136 | 78 | 70.5% [54.9, 82.5] (n = 78) | 70.6% [58.9, 80.1] (n = 136) | 97.4% [86.8, 99.5] (n = 78) | 52.6% [37.5, 67.2] (n = 78) |  |
| mage_alchemist | Mage | STRONG | 18 | 100 | 76 | 68.4% [56.0, 78.7] (n = 76) | 53.0% [40.3, 65.3] (n = 100) | 96.1% [85.8, 99.0] (n = 76) | 35.5% [24.3, 48.6] (n = 76) |  |
| undead_death_shepherd | Undead | EXCEPTIONAL | 15 | 54 | 28 | 67.9% [42.6, 85.7] (n = 28) | 64.8% [46.4, 79.7] (n = 54) | 92.9% [68.6, 98.7] (n = 28) | 60.7% [36.1, 80.9] (n = 28) |  |
| spirit_wind_kami | Spirit | STRONG | 18 | 128 | 98 | 67.3% [52.3, 79.5] (n = 98) | 58.6% [45.7, 70.4] (n = 128) | 100.0% [96.2, 100.0] (n = 98) | 22.4% [13.5, 35.0] (n = 98) |  |
| celestial_seraph_blade | Celestial | MODERATE | 19 | 532 | 355 | 67.0% [60.3, 73.2] (n = 355) | 57.9% [51.9, 63.7] (n = 532) | 98.3% [95.2, 99.4] (n = 355) | 21.4% [16.3, 27.6] (n = 355) | high |
| undead_gravebound_champion | Undead | STRONG | 18 | 130 | 75 | 66.7% [51.8, 78.8] (n = 75) | 57.7% [46.3, 68.4] (n = 130) | 77.3% [60.4, 88.4] (n = 75) | 40.0% [26.1, 55.8] (n = 75) |  |
| dragon_blood_drake | Dragon | MODERATE | 19 | 242 | 164 | 66.5% [55.1, 76.2] (n = 164) | 60.3% [51.7, 68.4] (n = 242) | 94.5% [87.7, 97.7] (n = 164) | 15.2% [9.0, 24.7] (n = 164) | high |
| samurai_stance_master | Samurai | MODERATE | 19 | 258 | 140 | 65.7% [54.6, 75.3] (n = 140) | 53.5% [44.6, 62.1] (n = 258) | 97.1% [90.4, 99.2] (n = 140) | 19.3% [11.9, 29.7] (n = 140) |  |
| demon_imp_trickster | Demon | WEAK | 21 | 690 | 660 | 65.3% [59.6, 70.6] (n = 660) | 49.0% [43.8, 54.2] (n = 690) | 94.8% [91.0, 97.1] (n = 660) | 16.1% [12.7, 20.1] (n = 660) | high |
| samurai_sword_saint | Samurai | STRONG | 18 | 100 | 66 | 65.2% [48.4, 78.8] (n = 66) | 66.0% [51.9, 77.8] (n = 100) | 68.2% [50.7, 81.7] (n = 66) | 25.8% [14.8, 40.9] (n = 66) |  |
| ninja_jade_viper | Ninja | STRONG | 18 | 132 | 82 | 64.6% [49.4, 77.4] (n = 82) | 52.3% [40.5, 63.8] (n = 132) | 91.5% [80.4, 96.6] (n = 82) | 28.0% [16.3, 43.9] (n = 82) |  |
| knight_stone_wall | Knight | MODERATE | 19 | 234 | 203 | 64.0% [55.4, 71.8] (n = 203) | 57.7% [48.2, 66.6] (n = 234) | 94.1% [87.7, 97.3] (n = 203) | 13.3% [8.3, 20.6] (n = 203) | high |
| knight_silver_templar | Knight | MODERATE | 19 | 428 | 293 | 63.8% [56.0, 71.0] (n = 293) | 62.9% [56.1, 69.2] (n = 428) | 27.3% [20.9, 34.8] (n = 293) | 6.5% [3.6, 11.7] (n = 291) | high |
| spirit_mirror_spirit | Spirit | MODERATE | 19 | 220 | 152 | 63.8% [53.7, 72.8] (n = 152) | 52.3% [43.7, 60.7] (n = 220) | 93.4% [84.4, 97.4] (n = 152) | 24.7% [16.7, 34.8] (n = 150) |  |
| beast_sabertooth | Beast | MODERATE | 19 | 284 | 176 | 63.6% [53.8, 72.5] (n = 176) | 62.3% [53.4, 70.5] (n = 284) | 61.9% [52.1, 70.9] (n = 176) | 11.9% [6.8, 20.2] (n = 176) |  |
| undead_plague_bearer | Undead | MODERATE | 19 | 228 | 170 | 62.9% [52.9, 71.9] (n = 170) | 49.1% [40.0, 58.3] (n = 228) | 91.2% [82.5, 95.8] (n = 170) | 24.1% [16.4, 34.0] (n = 170) |  |
| undead_grave_warden | Undead | STRONG | 18 | 98 | 64 | 62.5% [43.8, 78.1] (n = 64) | 51.0% [36.9, 65.0] (n = 98) | 81.3% [64.3, 91.3] (n = 64) | 10.9% [4.3, 24.9] (n = 64) |  |
| dragon_flame_wyvern | Dragon | MODERATE | 19 | 270 | 181 | 62.4% [52.4, 71.5] (n = 181) | 51.5% [43.3, 59.6] (n = 270) | 85.1% [75.7, 91.2] (n = 181) | 12.7% [7.3, 21.2] (n = 181) |  |
| pirate_reef_warden | Pirate | WEAK | 21 | 606 | 572 | 62.1% [56.3, 67.5] (n = 572) | 48.0% [42.1, 54.0] (n = 606) | 89.2% [84.5, 92.6] (n = 572) | 18.4% [14.6, 22.8] (n = 572) | high |
| celestial_mercy_cleric | Celestial | MODERATE | 19 | 514 | 401 | 61.6% [54.7, 68.1] (n = 401) | 60.5% [54.3, 66.3] (n = 514) | 96.0% [92.3, 98.0] (n = 401) | 15.0% [10.8, 20.3] (n = 401) |  |
| knight_ash_paladin | Knight | MODERATE | 19 | 240 | 153 | 61.4% [51.2, 70.8] (n = 153) | 53.8% [44.8, 62.4] (n = 240) | 51.0% [39.8, 62.1] (n = 153) | 12.4% [7.1, 20.9] (n = 153) |  |
| beast_iron_rhino | Beast | WEAK | 21 | 626 | 600 | 61.3% [55.3, 67.0] (n = 600) | 48.6% [42.6, 54.6] (n = 626) | 63.3% [57.3, 69.0] (n = 600) | 15.0% [11.4, 19.6] (n = 600) | high |
| pirate_mutineer | Pirate | MODERATE | 19 | 222 | 138 | 60.9% [49.7, 71.0] (n = 138) | 50.9% [41.1, 60.6] (n = 222) | 30.4% [21.7, 40.9] (n = 138) | 8.0% [3.9, 15.6] (n = 138) |  |
| mage_frost_seer | Mage | MODERATE | 19 | 258 | 209 | 60.3% [51.2, 68.8] (n = 209) | 48.8% [40.1, 57.7] (n = 258) | 94.3% [88.2, 97.3] (n = 209) | 27.8% [20.4, 36.5] (n = 209) |  |
| dragon_drake_rider | Dragon | WEAK | 21 | 1972 | 1749 | 60.2% [57.0, 63.3] (n = 1749) | 56.1% [53.0, 59.1] (n = 1972) | 95.1% [93.3, 96.5] (n = 1749) | 12.6% [10.6, 14.8] (n = 1749) | high |
| celestial_temple_keeper | Celestial | MODERATE | 20 | 876 | 647 | 60.1% [54.6, 65.4] (n = 647) | 52.9% [48.1, 57.6] (n = 876) | 32.9% [28.2, 38.0] (n = 647) | 5.7% [3.6, 8.8] (n = 579) |  |
| demon_dread_marquis | Demon | STRONG | 18 | 100 | 70 | 60.0% [43.5, 74.5] (n = 70) | 65.0% [50.7, 77.0] (n = 100) | 91.4% [77.4, 97.1] (n = 70) | 10.0% [4.0, 22.8] (n = 70) |  |
| undead_banshee | Undead | STRONG | 18 | 138 | 80 | 60.0% [45.3, 73.1] (n = 80) | 53.6% [42.1, 64.8] (n = 138) | 98.8% [93.2, 99.8] (n = 80) | 23.8% [14.1, 37.2] (n = 80) |  |
| beast_howling_warg | Beast | MODERATE | 19 | 236 | 176 | 59.7% [49.4, 69.1] (n = 176) | 55.1% [45.7, 64.1] (n = 236) | 64.8% [53.9, 74.3] (n = 176) | 13.6% [7.9, 22.5] (n = 176) |  |
| celestial_dawn_valkyrie | Celestial | STRONG | 18 | 286 | 192 | 59.4% [49.7, 68.4] (n = 192) | 57.0% [49.4, 64.3] (n = 286) | 41.7% [32.5, 51.5] (n = 192) | 5.2% [2.4, 10.7] (n = 192) |  |
| beast_cave_bear | Beast | WEAK | 21 | 704 | 691 | 58.6% [53.4, 63.6] (n = 691) | 52.7% [47.3, 58.0] (n = 704) | 96.2% [93.8, 97.8] (n = 691) | 17.5% [14.1, 21.6] (n = 691) |  |
| samurai_echo_blade | Samurai | MODERATE | 19 | 240 | 163 | 58.3% [47.2, 68.6] (n = 163) | 48.3% [39.5, 57.2] (n = 240) | 66.9% [54.8, 77.1] (n = 163) | 14.7% [8.6, 24.2] (n = 163) |  |
| undead_skeleton_sentry | Undead | WEAK | 21 | 646 | 594 | 57.7% [51.9, 63.4] (n = 594) | 50.8% [45.1, 56.5] (n = 646) | 88.6% [84.4, 91.7] (n = 594) | 15.0% [11.3, 19.6] (n = 594) |  |
| beast_grey_wolf | Beast | WEAK | 22 | 1046 | 1019 | 57.7% [53.4, 61.9] (n = 1019) | 49.3% [44.8, 53.8] (n = 1046) | 0.0% [0.0, 0.4] (n = 1019) | 0.0% [0.0, 0.4] (n = 1019) |  |
| mech_assimilator | Mech | STRONG | 18 | 92 | 59 | 57.6% [40.0, 73.5] (n = 59) | 57.6% [43.1, 70.9] (n = 92) | 89.8% [74.0, 96.5] (n = 59) | 20.3% [9.7, 37.8] (n = 59) |  |
| celestial_radiant_archon | Celestial | STRONG | 18 | 120 | 73 | 57.5% [42.4, 71.4] (n = 73) | 60.0% [47.9, 71.0] (n = 120) | 100.0% [95.0, 100.0] (n = 73) | 24.3% [14.2, 38.3] (n = 70) |  |
| spirit_will_o_wisp | Spirit | WEAK | 21 | 740 | 651 | 57.0% [51.4, 62.4] (n = 651) | 45.1% [40.2, 50.2] (n = 740) | 42.4% [36.7, 48.3] (n = 651) | 21.6% [17.3, 26.6] (n = 649) |  |
| dragon_scale_guard | Dragon | WEAK | 21 | 1964 | 1906 | 56.9% [53.8, 60.0] (n = 1906) | 54.1% [51.1, 57.1] (n = 1964) | 34.7% [31.3, 38.3] (n = 1906) | 5.6% [4.3, 7.2] (n = 1906) |  |
| mage_rune_keeper | Mage | WEAK | 21 | 614 | 580 | 56.7% [50.7, 62.6] (n = 580) | 47.2% [41.9, 52.7] (n = 614) | 17.9% [13.7, 23.0] (n = 580) | 4.9% [3.0, 7.8] (n = 576) |  |
| ninja_twin_kunai | Ninja | MODERATE | 19 | 278 | 196 | 56.6% [47.7, 65.2] (n = 196) | 45.3% [38.0, 52.9] (n = 278) | 48.0% [39.1, 56.9] (n = 196) | 13.8% [8.4, 21.7] (n = 196) |  |
| mech_power_converter | Mech | MODERATE | 19 | 196 | 115 | 56.5% [44.0, 68.3] (n = 115) | 45.9% [36.1, 56.0] (n = 196) | 96.5% [88.1, 99.0] (n = 115) | 16.5% [9.5, 27.3] (n = 115) |  |
| dragon_ash_wyrm | Dragon | MODERATE | 19 | 264 | 222 | 56.3% [47.6, 64.6] (n = 222) | 53.4% [46.0, 60.7] (n = 264) | 35.1% [26.7, 44.6] (n = 222) | 3.6% [1.6, 7.9] (n = 222) |  |
| mage_archmage | Mage | EXCEPTIONAL | 16 | 62 | 41 | 56.1% [35.5, 74.8] (n = 41) | 43.5% [29.1, 59.2] (n = 62) | 95.1% [76.9, 99.1] (n = 41) | 24.4% [11.4, 44.8] (n = 41) |  |
| dragon_bronze_dragon | Dragon | MODERATE | 19 | 276 | 203 | 55.7% [46.6, 64.4] (n = 203) | 56.2% [47.8, 64.2] (n = 276) | 62.1% [52.5, 70.8] (n = 203) | 4.9% [2.2, 10.5] (n = 203) |  |
| beast_wild_boar | Beast | WEAK | 21 | 700 | 663 | 55.5% [49.9, 60.9] (n = 663) | 54.0% [48.5, 59.4] (n = 700) | 13.0% [9.5, 17.5] (n = 663) | 4.5% [2.8, 7.2] (n = 663) |  |
| undead_ghoul | Undead | MODERATE | 19 | 256 | 190 | 55.3% [45.4, 64.8] (n = 190) | 58.6% [50.1, 66.6] (n = 256) | 97.9% [92.8, 99.4] (n = 190) | 24.2% [16.8, 33.5] (n = 190) |  |
| spirit_phantom_dancer | Spirit | MODERATE | 20 | 406 | 333 | 55.3% [47.9, 62.4] (n = 333) | 46.6% [39.7, 53.5] (n = 406) | 53.5% [46.1, 60.7] (n = 333) | 24.2% [18.6, 30.8] (n = 331) |  |
| knight_oathkeeper | Knight | WEAK | 21 | 1822 | 1651 | 55.2% [51.8, 58.6] (n = 1651) | 56.6% [53.5, 59.7] (n = 1822) | 15.3% [13.0, 17.9] (n = 1651) | 4.3% [3.1, 5.9] (n = 1651) |  |
| pirate_harpoon_hunter | Pirate | MODERATE | 19 | 240 | 149 | 55.0% [43.3, 66.2] (n = 149) | 52.1% [43.1, 61.0] (n = 240) | 22.8% [14.6, 33.8] (n = 149) | 5.4% [1.7, 15.4] (n = 149) |  |
| mage_star_sage | Mage | MODERATE | 20 | 406 | 317 | 54.9% [47.3, 62.3] (n = 317) | 50.5% [43.8, 57.2] (n = 406) | 62.1% [54.6, 69.2] (n = 317) | 18.6% [13.7, 24.7] (n = 317) |  |
| beast_hunting_panther | Beast | MODERATE | 19 | 272 | 175 | 54.9% [44.9, 64.5] (n = 175) | 47.4% [38.8, 56.2] (n = 272) | 18.3% [11.2, 28.4] (n = 175) | 1.1% [0.2, 6.2] (n = 175) |  |
| dragon_jade_serpent | Dragon | MODERATE | 20 | 908 | 597 | 54.8% [48.9, 60.5] (n = 597) | 53.5% [48.8, 58.2] (n = 908) | 43.6% [38.2, 49.1] (n = 597) | 7.2% [4.9, 10.5] (n = 597) |  |
| spirit_spirit_medium | Spirit | MODERATE | 19 | 240 | 137 | 54.7% [42.9, 66.1] (n = 137) | 49.6% [40.3, 58.8] (n = 240) | 98.5% [92.2, 99.7] (n = 137) | 9.5% [4.7, 18.2] (n = 137) |  |
| mech_steam_golem | Mech | WEAK | 21 | 666 | 650 | 54.6% [49.2, 59.9] (n = 650) | 48.5% [43.2, 53.9] (n = 666) | 7.1% [4.8, 10.4] (n = 650) | 1.2% [0.5, 3.1] (n = 650) |  |
| ninja_mist_runner | Ninja | WEAK | 21 | 700 | 673 | 54.2% [48.9, 59.4] (n = 673) | 46.0% [40.9, 51.2] (n = 700) | 41.5% [35.7, 47.5] (n = 673) | 7.0% [4.8, 10.0] (n = 673) |  |
| knight_shield_maiden | Knight | WEAK | 21 | 1940 | 1709 | 54.2% [50.8, 57.5] (n = 1709) | 56.1% [53.1, 59.1] (n = 1940) | 18.5% [16.0, 21.4] (n = 1709) | 4.6% [3.4, 6.3] (n = 1709) |  |
| beast_dire_jackal | Beast | WEAK | 21 | 726 | 656 | 53.4% [47.9, 58.7] (n = 656) | 49.7% [44.5, 55.0] (n = 726) | 47.1% [41.8, 52.4] (n = 656) | 10.5% [7.7, 14.2] (n = 656) |  |
| pirate_blackwake | Pirate | STRONG | 18 | 138 | 107 | 53.3% [42.4, 63.8] (n = 107) | 50.0% [38.9, 61.1] (n = 138) | 39.3% [27.8, 52.1] (n = 107) | 8.4% [3.7, 18.0] (n = 107) |  |
| undead_crypt_guard | Undead | WEAK | 22 | 878 | 826 | 53.1% [48.2, 58.1] (n = 826) | 48.5% [43.9, 53.1] (n = 878) | 0.0% [0.0, 0.5] (n = 826) | 0.0% [0.0, 0.5] (n = 826) |  |
| ninja_silent_fang | Ninja | STRONG | 18 | 136 | 87 | 52.9% [39.1, 66.3] (n = 87) | 64.7% [52.4, 75.4] (n = 136) | 18.4% [8.9, 34.1] (n = 87) | 0.0% [0.0, 4.2] (n = 87) |  |
| samurai_bamboo_sentinel | Samurai | WEAK | 22 | 868 | 827 | 52.5% [47.7, 57.2] (n = 827) | 45.9% [41.1, 50.7] (n = 868) | 19.8% [16.1, 24.2] (n = 827) | 2.2% [1.2, 3.9] (n = 827) |  |
| undead_grave_digger | Undead | WEAK | 21 | 620 | 570 | 52.5% [46.6, 58.3] (n = 570) | 52.6% [46.8, 58.2] (n = 620) | 35.1% [29.5, 41.1] (n = 570) | 13.0% [9.8, 17.0] (n = 570) |  |
| beast_venom_serpent | Beast | MODERATE | 19 | 278 | 159 | 52.2% [41.2, 63.0] (n = 159) | 49.6% [41.2, 58.1] (n = 278) | 55.3% [44.0, 66.1] (n = 159) | 20.1% [13.2, 29.5] (n = 159) |  |
| ninja_hollow_mask | Ninja | STRONG | 17 | 114 | 71 | 52.1% [36.5, 67.3] (n = 71) | 59.6% [46.9, 71.2] (n = 114) | 97.2% [85.6, 99.5] (n = 71) | 5.6% [1.8, 16.1] (n = 71) |  |
| demon_doom_herald | Demon | MODERATE | 19 | 276 | 170 | 51.8% [41.6, 61.8] (n = 170) | 50.0% [41.9, 58.1] (n = 276) | 80.6% [70.2, 88.0] (n = 170) | 10.0% [5.6, 17.2] (n = 170) |  |
| samurai_parry_master | Samurai | MODERATE | 19 | 232 | 149 | 51.7% [41.1, 62.1] (n = 149) | 52.6% [43.3, 61.7] (n = 232) | 30.2% [21.2, 41.1] (n = 149) | 8.7% [4.4, 16.5] (n = 149) |  |
| celestial_hope_bearer | Celestial | MODERATE | 19 | 244 | 151 | 51.7% [41.1, 62.0] (n = 151) | 45.1% [36.5, 53.9] (n = 244) | 43.0% [33.5, 53.1] (n = 151) | 6.6% [2.9, 14.6] (n = 151) |  |
| knight_iron_guard | Knight | MODERATE | 19 | 176 | 163 | 51.5% [40.2, 62.7] (n = 163) | 58.0% [47.2, 68.0] (n = 176) | 55.2% [43.1, 66.8] (n = 163) | 8.6% [4.3, 16.6] (n = 163) |  |
| knight_sun_lancer | Knight | MODERATE | 20 | 872 | 649 | 51.5% [46.1, 56.8] (n = 649) | 57.5% [52.9, 61.8] (n = 872) | 63.5% [57.8, 68.8] (n = 649) | 19.0% [15.0, 23.6] (n = 649) |  |
| undead_wraith | Undead | MODERATE | 19 | 258 | 158 | 51.3% [40.0, 62.4] (n = 158) | 45.0% [35.4, 54.9] (n = 258) | 46.8% [36.9, 57.1] (n = 158) | 12.7% [7.3, 21.0] (n = 158) |  |
| demon_blood_reaver | Demon | MODERATE | 19 | 256 | 186 | 51.1% [41.0, 61.1] (n = 186) | 50.8% [42.8, 58.7] (n = 256) | 95.2% [89.0, 98.0] (n = 186) | 20.4% [13.2, 30.3] (n = 186) |  |
| ninja_night_hawk | Ninja | WEAK | 22 | 954 | 918 | 50.9% [46.1, 55.6] (n = 918) | 44.9% [40.4, 49.4] (n = 954) | 24.8% [20.6, 29.6] (n = 918) | 2.3% [1.2, 4.2] (n = 918) |  |
| spirit_moon_hare | Spirit | MODERATE | 19 | 270 | 177 | 50.8% [40.6, 61.0] (n = 177) | 47.0% [39.3, 55.0] (n = 270) | 96.6% [90.5, 98.8] (n = 177) | 18.1% [11.3, 27.6] (n = 177) |  |
| mech_signal_jammer | Mech | MODERATE | 20 | 368 | 250 | 50.8% [42.3, 59.2] (n = 250) | 43.8% [36.9, 50.8] (n = 368) | 69.6% [59.9, 77.8] (n = 250) | 11.2% [6.6, 18.3] (n = 250) |  |
| mage_mirror_mage | Mage | MODERATE | 20 | 376 | 279 | 50.2% [42.1, 58.3] (n = 279) | 45.5% [38.6, 52.5] (n = 376) | 86.0% [79.2, 90.9] (n = 279) | 11.5% [7.3, 17.7] (n = 279) |  |
| dragon_ember_hatchling | Dragon | WEAK | 21 | 1868 | 1679 | 50.1% [46.7, 53.5] (n = 1679) | 55.0% [51.8, 58.1] (n = 1868) | 21.7% [18.8, 25.0] (n = 1679) | 4.5% [3.2, 6.1] (n = 1679) |  |
| demon_brimstone_brute | Demon | WEAK | 22 | 840 | 790 | 50.0% [45.0, 55.0] (n = 790) | 43.1% [38.3, 48.0] (n = 840) | 4.3% [2.8, 6.6] (n = 790) | 1.1% [0.5, 2.5] (n = 790) |  |
| ninja_shadow_blade | Ninja | MODERATE | 20 | 420 | 329 | 49.8% [42.5, 57.2] (n = 329) | 44.0% [37.3, 51.0] (n = 420) | 57.1% [48.9, 65.0] (n = 329) | 10.0% [6.4, 15.4] (n = 329) |  |
| ninja_venom_needle | Ninja | MODERATE | 19 | 276 | 195 | 49.7% [40.7, 58.8] (n = 195) | 47.8% [39.4, 56.4] (n = 276) | 90.8% [83.6, 95.0] (n = 195) | 12.8% [7.8, 20.5] (n = 195) |  |
| pirate_salt_scout | Pirate | WEAK | 21 | 642 | 599 | 48.6% [42.8, 54.4] (n = 599) | 44.7% [39.3, 50.2] (n = 642) | 34.7% [28.9, 41.1] (n = 599) | 6.3% [4.0, 9.8] (n = 599) |  |
| mech_field_engineer | Mech | MODERATE | 19 | 214 | 136 | 48.5% [38.1, 59.1] (n = 136) | 45.8% [36.4, 55.5] (n = 214) | 51.5% [39.7, 63.0] (n = 136) | 15.4% [8.9, 25.5] (n = 136) |  |
| demon_cinder_fiend | Demon | WEAK | 21 | 724 | 648 | 48.3% [42.7, 53.9] (n = 648) | 47.1% [41.9, 52.3] (n = 724) | 41.0% [35.5, 46.9] (n = 648) | 12.7% [9.4, 16.8] (n = 648) |  |
| knight_gate_breaker | Knight | MODERATE | 19 | 248 | 162 | 48.1% [37.3, 59.1] (n = 162) | 49.2% [40.0, 58.4] (n = 248) | 84.0% [73.2, 90.9] (n = 162) | 14.2% [8.6, 22.4] (n = 162) |  |
| ninja_smoke_dancer | Ninja | MODERATE | 19 | 256 | 175 | 48.0% [37.6, 58.6] (n = 175) | 39.8% [31.9, 48.3] (n = 256) | 81.1% [71.0, 88.3] (n = 175) | 27.8% [18.9, 38.9] (n = 169) |  |
| celestial_dawn_acolyte | Celestial | WEAK | 21 | 1912 | 1696 | 47.7% [44.4, 51.0] (n = 1696) | 46.8% [43.9, 49.8] (n = 1912) | 26.7% [23.9, 29.7] (n = 1696) | 7.3% [5.7, 9.1] (n = 1696) |  |
| samurai_clan_bannerman | Samurai | MODERATE | 19 | 244 | 136 | 47.1% [36.3, 58.1] (n = 136) | 46.7% [37.9, 55.7] (n = 244) | 58.8% [45.8, 70.7] (n = 136) | 10.3% [5.3, 19.0] (n = 136) |  |
| spirit_shapeshifter | Spirit | STRONG | 17 | 88 | 51 | 47.1% [29.1, 65.8] (n = 51) | 58.0% [41.9, 72.5] (n = 88) | 92.2% [75.4, 97.8] (n = 51) | 39.2% [22.5, 58.9] (n = 51) |  |
| samurai_blossom_duelist | Samurai | WEAK | 22 | 870 | 845 | 47.0% [42.2, 51.9] (n = 845) | 42.3% [37.9, 46.8] (n = 870) | 20.5% [16.6, 25.0] (n = 845) | 1.5% [0.7, 3.2] (n = 845) |  |
| pirate_cutlass_brawler | Pirate | WEAK | 21 | 688 | 611 | 47.0% [41.4, 52.6] (n = 611) | 46.4% [41.1, 51.7] (n = 688) | 96.7% [93.5, 98.4] (n = 611) | 10.3% [7.4, 14.2] (n = 611) |  |
| spirit_dream_walker | Spirit | WEAK | 21 | 702 | 679 | 46.7% [41.2, 52.2] (n = 679) | 43.9% [38.8, 49.1] (n = 702) | 3.8% [2.2, 6.7] (n = 679) | 1.5% [0.6, 3.4] (n = 679) |  |
| pirate_tide_raider | Pirate | MODERATE | 20 | 426 | 355 | 46.5% [40.0, 53.1] (n = 355) | 50.5% [43.6, 57.3] (n = 426) | 2.5% [0.9, 6.9] (n = 355) | 0.3% [0.0, 1.6] (n = 355) |  |
| knight_iron_charger | Knight | WEAK | 21 | 638 | 589 | 46.3% [40.7, 52.1] (n = 589) | 50.0% [44.5, 55.5] (n = 638) | 5.4% [3.3, 8.8] (n = 589) | 0.3% [0.1, 1.9] (n = 589) |  |
| undead_revenant | Undead | MODERATE | 19 | 246 | 136 | 46.3% [34.6, 58.5] (n = 136) | 50.0% [41.2, 58.8] (n = 246) | 27.9% [19.1, 38.9] (n = 136) | 13.2% [7.5, 22.3] (n = 136) |  |
| spirit_yurei | Spirit | MODERATE | 19 | 262 | 193 | 46.1% [36.5, 56.0] (n = 193) | 56.1% [47.9, 64.0] (n = 262) | 42.5% [33.0, 52.6] (n = 193) | 9.3% [5.2, 16.2] (n = 193) |  |
| dragon_hoard_keeper | Dragon | WEAK | 21 | 788 | 712 | 46.1% [41.1, 51.1] (n = 712) | 52.2% [47.3, 57.0] (n = 788) | 32.7% [27.9, 38.0] (n = 712) | 11.1% [8.3, 14.7] (n = 712) |  |
| mage_null_weaver | Mage | MODERATE | 19 | 244 | 161 | 46.0% [36.4, 55.8] (n = 161) | 34.8% [26.9, 43.7] (n = 244) | 34.2% [25.0, 44.7] (n = 161) | 4.4% [1.7, 11.0] (n = 159) |  |
| samurai_oath_duelist | Samurai | MODERATE | 20 | 448 | 281 | 45.9% [38.2, 53.8] (n = 281) | 44.6% [38.2, 51.2] (n = 448) | 29.2% [22.8, 36.5] (n = 281) | 10.7% [6.9, 16.3] (n = 281) |  |
| celestial_halo_guard | Celestial | WEAK | 21 | 640 | 594 | 45.6% [39.9, 51.4] (n = 594) | 45.6% [40.1, 51.3] (n = 640) | 19.7% [15.4, 24.9] (n = 594) | 3.7% [2.1, 6.4] (n = 594) |  |
| samurai_ronin_drifter | Samurai | WEAK | 21 | 736 | 660 | 45.6% [40.5, 50.8] (n = 660) | 47.3% [42.0, 52.6] (n = 736) | 85.2% [80.4, 88.9] (n = 660) | 13.6% [10.5, 17.5] (n = 660) |  |
| spirit_mist_maiden | Spirit | WEAK | 21 | 680 | 623 | 45.6% [40.3, 51.0] (n = 623) | 47.4% [42.0, 52.7] (n = 680) | 23.4% [18.9, 28.7] (n = 623) | 7.2% [4.9, 10.6] (n = 623) |  |
| samurai_yumi_archer | Samurai | MODERATE | 19 | 204 | 147 | 45.6% [33.4, 58.3] (n = 147) | 48.5% [38.6, 58.6] (n = 204) | 30.6% [21.4, 41.6] (n = 147) | 4.8% [1.9, 11.7] (n = 147) |  |
| undead_bone_archer | Undead | WEAK | 21 | 552 | 481 | 45.5% [39.4, 51.8] (n = 481) | 47.3% [41.6, 53.0] (n = 552) | 43.2% [36.4, 50.4] (n = 481) | 11.0% [7.9, 15.2] (n = 481) |  |
| mech_gear_scout | Mech | WEAK | 21 | 610 | 550 | 45.5% [39.5, 51.6] (n = 550) | 45.9% [40.1, 51.8] (n = 610) | 96.7% [93.5, 98.4] (n = 550) | 15.8% [12.3, 20.1] (n = 550) |  |
| mech_signal_relay | Mech | WEAK | 21 | 722 | 511 | 45.4% [39.3, 51.6] (n = 511) | 44.3% [39.2, 49.6] (n = 722) | 48.9% [42.3, 55.6] (n = 511) | 11.5% [8.2, 16.0] (n = 511) |  |
| beast_den_mother | Beast | MODERATE | 20 | 434 | 343 | 44.9% [37.7, 52.4] (n = 343) | 42.9% [36.4, 49.5] (n = 434) | 56.3% [47.8, 64.4] (n = 343) | 8.5% [5.0, 14.1] (n = 341) |  |
| mage_void_oracle | Mage | EXCEPTIONAL | 15 | 64 | 38 | 44.7% [25.6, 65.6] (n = 38) | 53.1% [37.4, 68.2] (n = 64) | 100.0% [90.8, 100.0] (n = 38) | 15.8% [5.5, 37.4] (n = 38) |  |
| demon_malice_seer | Demon | MODERATE | 19 | 250 | 170 | 44.7% [35.1, 54.7] (n = 170) | 50.4% [41.8, 59.0] (n = 250) | 94.1% [87.0, 97.5] (n = 170) | 13.5% [7.9, 22.2] (n = 170) |  |
| undead_necro_acolyte | Undead | MODERATE | 19 | 264 | 158 | 44.3% [34.1, 55.0] (n = 158) | 49.2% [40.9, 57.7] (n = 264) | 76.6% [66.7, 84.2] (n = 158) | 12.0% [7.0, 20.0] (n = 158) |  |
| pirate_corsair_duelist | Pirate | WEAK | 21 | 584 | 530 | 44.0% [38.3, 49.8] (n = 530) | 45.4% [39.7, 51.2] (n = 584) | 18.7% [14.2, 24.2] (n = 530) | 3.2% [1.7, 6.0] (n = 530) |  |
| mech_tactical_analyzer | Mech | MODERATE | 19 | 242 | 148 | 43.9% [33.8, 54.6] (n = 148) | 49.6% [40.2, 59.0] (n = 242) | 81.8% [72.4, 88.5] (n = 148) | 16.2% [10.0, 25.1] (n = 148) |  |
| mech_logic_core | Mech | MODERATE | 20 | 392 | 291 | 43.6% [36.0, 51.7] (n = 291) | 41.8% [35.0, 49.0] (n = 392) | 46.0% [38.2, 54.1] (n = 291) | 11.3% [7.3, 17.2] (n = 291) |  |
| pirate_storm_captain | Pirate | MODERATE | 20 | 344 | 260 | 43.1% [35.1, 51.4] (n = 260) | 42.2% [34.4, 50.3] (n = 344) | 45.0% [35.4, 54.9] (n = 260) | 4.6% [1.9, 10.8] (n = 260) |  |
| beast_silverback | Beast | MODERATE | 20 | 462 | 365 | 42.5% [35.7, 49.6] (n = 365) | 50.2% [43.3, 57.1] (n = 462) | 28.8% [22.5, 36.0] (n = 365) | 6.0% [3.4, 10.3] (n = 365) |  |
| mech_scrap_drone | Mech | WEAK | 21 | 756 | 682 | 42.4% [37.3, 47.6] (n = 682) | 48.0% [42.9, 53.2] (n = 756) | 74.8% [69.7, 79.3] (n = 682) | 15.8% [12.4, 20.0] (n = 682) |  |
| ninja_steel_leaf | Ninja | WEAK | 21 | 668 | 523 | 42.3% [36.4, 48.3] (n = 523) | 45.2% [39.8, 50.8] (n = 668) | 47.0% [40.7, 53.4] (n = 523) | 5.9% [3.7, 9.4] (n = 523) |  |
| spirit_fox_spirit | Spirit | WEAK | 21 | 646 | 569 | 42.2% [36.5, 48.0] (n = 569) | 44.6% [39.3, 50.0] (n = 646) | 95.4% [92.1, 97.4] (n = 569) | 18.6% [14.5, 23.6] (n = 569) |  |
| ninja_ember_step | Ninja | MODERATE | 20 | 412 | 269 | 42.0% [33.8, 50.7] (n = 269) | 42.0% [35.0, 49.3] (n = 412) | 0.0% [0.0, 1.4] (n = 269) | 0.0% [0.0, 1.4] (n = 269) |  |
| mech_siege_frame | Mech | STRONG | 18 | 126 | 81 | 42.0% [28.7, 56.6] (n = 81) | 35.7% [25.1, 48.0] (n = 126) | 70.4% [55.9, 81.6] (n = 81) | 16.0% [7.8, 30.1] (n = 81) |  |
| pirate_iron_hook | Pirate | WEAK | 21 | 682 | 598 | 42.0% [36.5, 47.6] (n = 598) | 45.7% [40.4, 51.2] (n = 682) | 23.1% [18.5, 28.3] (n = 598) | 4.7% [2.9, 7.4] (n = 598) |  |
| demon_night_terror | Demon | MODERATE | 19 | 258 | 177 | 41.8% [32.5, 51.7] (n = 177) | 39.9% [32.1, 48.2] (n = 258) | 25.4% [17.1, 36.1] (n = 177) | 5.6% [2.7, 11.6] (n = 177) |  |
| celestial_lumen_priestess | Celestial | MODERATE | 19 | 282 | 170 | 41.8% [32.6, 51.6] (n = 170) | 40.1% [32.9, 47.7] (n = 282) | 25.3% [17.7, 34.8] (n = 170) | 5.9% [2.6, 12.9] (n = 170) |  |
| samurai_lantern_watch | Samurai | WEAK | 21 | 648 | 531 | 41.4% [35.8, 47.3] (n = 531) | 45.1% [39.5, 50.7] (n = 648) | 17.1% [13.0, 22.2] (n = 531) | 4.0% [2.2, 6.9] (n = 531) |  |
| spirit_spirit_sovereign | Spirit | EXCEPTIONAL | 16 | 50 | 32 | 40.6% [21.2, 63.5] (n = 32) | 68.0% [46.5, 83.9] (n = 50) | 100.0% [89.3, 100.0] (n = 32) | 6.3% [1.1, 28.3] (n = 32) |  |
| mage_flame_weaver | Mage | MODERATE | 19 | 212 | 165 | 40.6% [30.6, 51.5] (n = 165) | 40.1% [30.6, 50.4] (n = 212) | 27.9% [20.0, 37.4] (n = 165) | 4.8% [1.7, 13.4] (n = 165) |  |
| pirate_powder_monkey | Pirate | STRONG | 17 | 68 | 52 | 40.4% [23.9, 59.4] (n = 52) | 54.4% [38.1, 69.8] (n = 68) | 92.3% [67.3, 98.6] (n = 52) | 9.6% [3.2, 25.5] (n = 52) |  |
| spirit_whispering_shade | Spirit | WEAK | 21 | 662 | 611 | 39.9% [34.7, 45.4] (n = 611) | 44.4% [39.1, 49.8] (n = 662) | 13.1% [9.6, 17.6] (n = 611) | 2.3% [1.1, 4.7] (n = 611) |  |
| demon_pact_broker | Demon | MODERATE | 19 | 296 | 201 | 39.8% [30.6, 49.8] (n = 201) | 40.9% [32.8, 49.5] (n = 296) | 97.0% [91.7, 99.0] (n = 201) | 11.4% [6.7, 18.9] (n = 201) |  |
| mech_rivet_trooper | Mech | WEAK | 21 | 710 | 661 | 38.7% [33.5, 44.2] (n = 661) | 42.5% [37.3, 48.0] (n = 710) | 44.2% [39.6, 48.8] (n = 661) | 3.5% [2.0, 6.0] (n = 661) | low |
| ninja_moon_veil | Ninja | WEAK | 21 | 704 | 657 | 38.7% [33.7, 43.9] (n = 657) | 43.0% [38.0, 48.3] (n = 704) | 21.8% [17.6, 26.7] (n = 657) | 6.1% [4.1, 9.0] (n = 657) | low |
| samurai_dojo_disciple | Samurai | WEAK | 21 | 726 | 594 | 38.0% [32.9, 43.5] (n = 594) | 43.4% [38.5, 48.4] (n = 726) | 39.1% [33.7, 44.7] (n = 594) | 6.7% [4.5, 10.0] (n = 594) | low |
| ninja_storm_shuriken | Ninja | WEAK | 21 | 684 | 630 | 36.3% [31.1, 41.9] (n = 630) | 44.7% [39.5, 50.1] (n = 684) | 5.7% [3.5, 9.1] (n = 630) | 1.0% [0.3, 2.7] (n = 630) | low |
| mage_arcane_scholar | Mage | WEAK | 21 | 622 | 559 | 36.3% [31.1, 41.9] (n = 559) | 41.6% [36.3, 47.2] (n = 622) | 35.6% [30.6, 40.9] (n = 559) | 8.9% [6.3, 12.5] (n = 559) | low |
| knight_grail_seeker | Knight | WEAK | 21 | 1950 | 1721 | 36.0% [33.0, 39.1] (n = 1721) | 50.1% [47.1, 53.1] (n = 1950) | 5.5% [4.0, 7.5] (n = 1721) | 1.2% [0.7, 2.2] (n = 1721) | low |
| demon_chaos_imp | Demon | MODERATE | 19 | 272 | 192 | 35.9% [27.6, 45.2] (n = 192) | 38.2% [30.5, 46.6] (n = 272) | 98.4% [94.2, 99.6] (n = 192) | 12.0% [7.1, 19.5] (n = 192) |  |
| mech_sentry_turret | Mech | MODERATE | 20 | 442 | 348 | 35.9% [29.7, 42.7] (n = 348) | 40.7% [34.5, 47.3] (n = 442) | 14.4% [9.9, 20.4] (n = 348) | 4.3% [2.3, 8.1] (n = 348) | low |
| celestial_sunlit_lancer | Celestial | WEAK | 21 | 1830 | 1598 | 35.5% [32.3, 38.9] (n = 1598) | 46.6% [43.5, 49.8] (n = 1830) | 12.8% [10.3, 15.7] (n = 1598) | 4.6% [3.3, 6.4] (n = 1598) | low |
| dragon_sky_wyrmling | Dragon | WEAK | 21 | 1900 | 1658 | 35.5% [32.4, 38.8] (n = 1658) | 51.4% [48.2, 54.5] (n = 1900) | 19.1% [16.3, 22.2] (n = 1658) | 5.2% [3.9, 7.0] (n = 1658) | low |
| undead_restless_shade | Undead | WEAK | 21 | 626 | 557 | 34.6% [29.3, 40.4] (n = 557) | 44.2% [38.6, 50.1] (n = 626) | 74.3% [68.2, 79.6] (n = 557) | 8.8% [6.0, 12.6] (n = 557) | low |
| celestial_star_pilgrim | Celestial | WEAK | 21 | 1886 | 1703 | 34.2% [31.2, 37.4] (n = 1703) | 49.2% [46.1, 52.4] (n = 1886) | 43.5% [40.3, 46.7] (n = 1703) | 5.6% [4.3, 7.3] (n = 1703) | low |
| mage_battle_mage | Mage | WEAK | 21 | 610 | 536 | 33.4% [28.0, 39.3] (n = 536) | 40.8% [35.7, 46.1] (n = 610) | 16.0% [11.5, 22.0] (n = 536) | 3.2% [1.7, 5.9] (n = 536) | low |
| mage_ley_walker | Mage | WEAK | 21 | 664 | 606 | 33.2% [28.0, 38.8] (n = 606) | 44.6% [39.7, 49.6] (n = 664) | 6.9% [4.3, 11.0] (n = 606) | 0.8% [0.3, 2.5] (n = 606) | low |
| demon_shade_cultist | Demon | WEAK | 21 | 702 | 628 | 30.7% [25.7, 36.3] (n = 628) | 40.5% [35.2, 45.9] (n = 702) | 9.7% [6.8, 13.7] (n = 628) | 2.7% [1.4, 5.1] (n = 628) | low |
| pirate_sea_witch | Pirate | MODERATE | 19 | 286 | 174 | 29.3% [21.1, 39.1] (n = 174) | 38.8% [31.3, 46.9] (n = 286) | 35.1% [27.5, 43.4] (n = 174) | 2.3% [0.6, 8.0] (n = 172) | low |
| mage_hex_binder | Mage | MODERATE | 19 | 248 | 148 | 28.4% [19.7, 39.0] (n = 148) | 37.9% [30.0, 46.5] (n = 248) | 100.0% [97.5, 100.0] (n = 148) | 4.8% [2.0, 11.1] (n = 146) | low |

### Magic cards

| Card | Faction | Committed | Win rate of the side | Decisive |
|---|---|---|---|---|
| armor-shatter | universal | 850 | 64.8% [60.2, 69.1] (n = 850) | 23.8% [19.8, 28.2] (n = 850) |
| awakening | universal | 857 | 55.0% [50.2, 59.6] (n = 857) | 8.8% [6.5, 11.7] (n = 857) |
| battle-hymn | universal | 818 | 56.2% [51.7, 60.7] (n = 818) | 15.0% [12.0, 18.7] (n = 818) |
| beast-feral-rage | Beast | 85 | 95.3% [84.3, 98.7] (n = 85) | 18.8% [10.0, 32.5] (n = 85) |
| beast-pack-call | Beast | 74 | 100.0% [95.1, 100.0] (n = 74) | 18.9% [9.5, 34.2] (n = 74) |
| beast-savage-bite | Beast | 65 | 98.5% [91.9, 99.7] (n = 65) | 10.8% [4.2, 25.1] (n = 65) |
| berserker-draught | universal | 763 | 60.7% [56.0, 65.2] (n = 763) | 20.4% [16.8, 24.6] (n = 763) |
| celestial-divine-blessing | Celestial | 70 | 98.6% [92.3, 99.8] (n = 70) | 14.3% [6.2, 29.5] (n = 70) |
| celestial-last-light | Celestial | 53 | 96.2% [81.4, 99.3] (n = 53) | 11.3% [4.3, 26.4] (n = 53) |
| celestial-purify | Celestial | 56 | 83.9% [67.1, 93.0] (n = 56) | 5.4% [1.4, 18.4] (n = 56) |
| demon-blood-pact | Demon | 73 | 91.8% [78.4, 97.2] (n = 73) | 8.2% [3.1, 19.9] (n = 73) |
| demon-damnation | Demon | 46 | 89.1% [71.8, 96.4] (n = 46) | 13.0% [4.5, 32.1] (n = 46) |
| demon-hex-of-ruin | Demon | 72 | 90.3% [77.6, 96.1] (n = 72) | 13.9% [6.1, 28.7] (n = 72) |
| dragon-dragonfire | Dragon | 93 | 94.6% [84.9, 98.2] (n = 93) | 9.7% [4.1, 21.1] (n = 93) |
| dragon-dragonscale | Dragon | 100 | 89.0% [79.1, 94.5] (n = 100) | 11.0% [5.0, 22.3] (n = 100) |
| dragon-tyrants-roar | Dragon | 96 | 81.3% [69.3, 89.3] (n = 96) | 8.3% [3.6, 18.3] (n = 96) |
| dual-momentum | universal | 3914 | 77.6% [75.8, 79.4] (n = 3914) | 23.6% [21.9, 25.5] (n = 3914) |
| equal-footing | universal | 837 | 51.5% [46.7, 56.3] (n = 837) | 20.5% [17.1, 24.5] (n = 837) |
| eye-of-calm | universal | 800 | 52.6% [47.8, 57.4] (n = 800) | 13.8% [10.8, 17.5] (n = 732) |
| flame-blade | universal | 807 | 70.9% [66.6, 74.9] (n = 807) | 28.9% [25.0, 33.1] (n = 807) |
| focus | universal | 868 | 63.6% [59.2, 67.7] (n = 868) | 21.9% [18.5, 25.8] (n = 868) |
| hex-of-weakness | universal | 786 | 66.2% [61.3, 70.7] (n = 786) | 20.1% [16.6, 24.1] (n = 786) |
| iron-fortress | universal | 854 | 68.7% [64.0, 73.1] (n = 854) | 24.9% [21.0, 29.3] (n = 854) |
| knight-aegis | Knight | 61 | 86.9% [71.3, 94.6] (n = 61) | 3.3% [0.6, 16.5] (n = 61) |
| knight-hold-the-line | Knight | 38 | 84.2% [62.5, 94.5] (n = 38) | 0.0% [0.0, 9.2] (n = 38) |
| knight-rally-banner | Knight | 88 | 100.0% [95.8, 100.0] (n = 88) | 23.9% [14.2, 37.3] (n = 88) |
| lightning-dash | universal | 864 | 68.1% [63.7, 72.1] (n = 864) | 24.2% [20.8, 28.0] (n = 864) |
| mage-arcane-surge | Mage | 77 | 97.4% [91.1, 99.3] (n = 77) | 32.5% [20.9, 46.7] (n = 77) |
| mage-counterspell | Mage | 76 | 82.9% [69.0, 91.4] (n = 76) | 18.4% [8.7, 34.8] (n = 76) |
| mage-transmutation | Mage | 66 | 84.8% [70.2, 93.0] (n = 66) | 16.7% [8.1, 31.1] (n = 66) |
| mech-adaptive-shift | Mech | 90 | 55.6% [42.5, 67.9] (n = 90) | 15.6% [8.1, 27.8] (n = 90) |
| mech-countermeasure | Mech | 90 | 70.0% [55.8, 81.2] (n = 90) | 5.6% [2.1, 14.0] (n = 90) |
| mech-overclock | Mech | 82 | 90.2% [79.5, 95.7] (n = 82) | 9.8% [4.1, 21.4] (n = 82) |
| mirror-curse | universal | 762 | 56.7% [51.9, 61.4] (n = 762) | 18.0% [14.8, 21.7] (n = 760) |
| ninja-assassins-mark | Ninja | 71 | 85.9% [71.4, 93.7] (n = 71) | 18.3% [8.9, 33.8] (n = 71) |
| ninja-shadow-feint | Ninja | 77 | 90.9% [79.7, 96.2] (n = 77) | 27.3% [15.8, 42.8] (n = 77) |
| ninja-smoke-screen | Ninja | 66 | 87.9% [72.7, 95.2] (n = 66) | 15.2% [6.7, 30.9] (n = 66) |
| pirate-broadside | Pirate | 67 | 86.6% [72.4, 94.1] (n = 67) | 10.4% [4.0, 24.4] (n = 67) |
| pirate-plunder | Pirate | 53 | 86.8% [72.9, 94.1] (n = 53) | 24.5% [12.7, 42.0] (n = 53) |
| pirate-victory-rum | Pirate | 47 | 95.7% [80.4, 99.2] (n = 47) | 6.4% [1.7, 21.5] (n = 47) |
| provoke | universal | 803 | 48.9% [44.0, 54.0] (n = 803) | 23.0% [19.1, 27.5] (n = 803) |
| rebound | universal | 794 | 42.7% [38.1, 47.4] (n = 794) | 3.7% [2.3, 5.8] (n = 794) |
| reckless-charge | universal | 835 | 45.6% [41.0, 50.3] (n = 835) | 29.7% [25.7, 34.0] (n = 835) |
| samurai-focused-strike | Samurai | 67 | 97.0% [84.9, 99.5] (n = 67) | 9.0% [3.1, 23.3] (n = 67) |
| samurai-perfect-parry | Samurai | 89 | 95.5% [85.0, 98.8] (n = 89) | 16.9% [9.2, 28.9] (n = 89) |
| samurai-unwavering-blade | Samurai | 56 | 91.1% [76.2, 97.0] (n = 56) | 14.3% [5.7, 31.4] (n = 56) |
| second-wind | universal | 902 | 66.7% [62.3, 70.9] (n = 902) | 20.6% [17.4, 24.2] (n = 902) |
| silencing-seal | universal | 884 | 52.7% [48.0, 57.4] (n = 884) | 8.0% [5.8, 10.9] (n = 853) |
| siphon | universal | 734 | 70.8% [66.2, 75.1] (n = 734) | 27.7% [23.6, 32.2] (n = 734) |
| spell-shield | universal | 842 | 47.6% [43.1, 52.2] (n = 842) | 3.5% [2.1, 5.6] (n = 832) |
| spirit-mind-fog | Spirit | 74 | 97.3% [86.6, 99.5] (n = 74) | 18.9% [9.6, 33.9] (n = 74) |
| spirit-phantom-ward | Spirit | 59 | 93.2% [81.0, 97.8] (n = 59) | 22.0% [10.9, 39.6] (n = 59) |
| spirit-spirit-silence | Spirit | 71 | 80.3% [65.1, 89.9] (n = 71) | 12.7% [5.4, 26.8] (n = 71) |
| time-snare | universal | 717 | 65.3% [60.1, 70.1] (n = 717) | 24.1% [20.0, 28.7] (n = 715) |
| undead-deathless | Undead | 76 | 82.9% [68.9, 91.4] (n = 76) | 13.2% [5.7, 27.4] (n = 76) |
| undead-grave-chill | Undead | 82 | 91.5% [79.5, 96.7] (n = 82) | 19.5% [10.6, 33.2] (n = 82) |
| undead-raise-the-fallen | Undead | 66 | 92.4% [79.3, 97.5] (n = 66) | 10.6% [4.3, 23.9] (n = 66) |
| war-horn | universal | 812 | 54.4% [49.7, 59.1] (n = 812) | 13.5% [10.7, 16.9] (n = 812) |
| weakening-curse | universal | 690 | 66.4% [61.4, 71.1] (n = 690) | 25.2% [21.2, 29.8] (n = 690) |
| winters-grasp | universal | 3031 | 65.3% [62.9, 67.6] (n = 3031) | 21.6% [19.6, 23.6] (n = 3029) |

