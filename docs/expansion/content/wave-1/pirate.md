# Pirate — Wave 1 design sheet

> **Approved development content (2026-12-10), not published.** The owner approved Wave 1 as development content; every value remains subject to comprehensive balancing after the remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do not edit by hand.

**Identity.** Aggression, high attack, stealing and disruption. Pirates take ATK and SPD from the opponent, punish defenders, snowball after a won duel and suppress magic; their tiers and pairs add ATK.

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10.

| Strength | Characters |
|---|---|
| WEAK | Reef Warden, Salt Scout, Cutlass Brawler, Corsair Duelist, Iron Hook |
| MODERATE | Storm Captain, Tide Raider, Mutineer, Harpoon Hunter, Sea Witch |
| STRONG | Blackwake, Powder Monkey, Gold Tooth |
| EXCEPTIONAL | Kraken Caller, Dread Admiral |

| Category | Characters |
|---|---|
| battle-order | Tide Raider |
| counter-based | Corsair Duelist |
| magic-negation | Sea Witch |
| opponent-based | Salt Scout, Iron Hook |
| passive | Powder Monkey |
| previous-victory | Blackwake |
| roster-based | Storm Captain, Dread Admiral |
| score-based | Mutineer |
| stance-based | Cutlass Brawler |
| stat-based | Harpoon Hunter |
| stat-manipulation | Reef Warden, Gold Tooth, Kraken Caller, Dread Admiral |

## Storm Captain `pirate_storm_captain` — retained

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 8 / 6 / 6 (total 20) |
| Prototype-2 stats | 8 / 6 / 6 (total 20, no ability) |
| Strength | MODERATE |
| Ability | Captain's Command |
| Category | roster-based |
| Activation | Your roster has 3+ Pirates |
| Rules text | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| Role | Crew leader |
| Stat budget | Total 20 (moderate): +2 ATK when the roster holds three or more Pirates. |
| Synergy combinations | Pirate tier II; Pirate → Pirate pair. |
| Intended counter-play | Needs three drafted Pirates; Defense stance beats its Attack line, or ability suppression (Hex Binder, Void Oracle). |

## Reef Warden `pirate_reef_warden` — retained

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 5 / 9 / 7 (total 21) |
| Prototype-2 stats | 5 / 9 / 5 (total 19, no ability) |
| Strength | WEAK |
| Ability | Undertow |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Undertow: Your fighter steals up to 1 SPD from the opposing fighter. |
| Role | Defensive pirate |
| Stat budget | Total 21 (weak): steals 1 SPD, a 2-point swing and a tie-break edge. |
| Synergy combinations | Defense stance; Ninja–Pirate partnership (Pirate side +1 SPD). |
| Intended counter-play | Steals only 1 SPD (stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield)); its DEF 9 invites Speed stance (Speed beats Defense). |

## Tide Raider `pirate_tide_raider` — retained

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 8 / 5 / 7 (total 20) |
| Prototype-2 stats | 8 / 5 / 8 (total 21, no ability) |
| Strength | MODERATE |
| Ability | Tide Raid |
| Category | battle-order |
| Activation | Your previous fighter this set was a Ninja |
| Rules text | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| Role | Raider (follows a Ninja) |
| Stat budget | Total 20 (moderate): steals 2 ATK after a Ninja; stacks with Surprise Raid. |
| Synergy combinations | Ninja → Pirate pair (Surprise Raid) and the Mage → Ninja → Pirate chain. |
| Intended counter-play | Only after a Ninja: the battle order warns you; protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield) stops the steal. |

## Blackwake `pirate_blackwake` — retained

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 9 / 5 / 4 (total 18) |
| Prototype-2 stats | 9 / 5 / 5 (total 19, no ability) |
| Strength | STRONG |
| Ability | Bloodied Wake |
| Category | previous-victory |
| Activation | You won the previous duel |
| Rules text | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| Role | Brute (momentum) |
| Stat budget | Total 18 (strong): +4 ATK after a won duel, +8 in Attack stance; slow and plain otherwise. |
| Synergy combinations | After a winning opener; Victory Rum. |
| Intended counter-play | Needs a won previous duel and has SPD 4: after it wins, play Defense stance (Defense beats Attack) or a high-SPD fighter for the tie-break. |

## Salt Scout `pirate_salt_scout` — retained

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 6 / 6 / 9 (total 21) |
| Prototype-2 stats | 6 / 5 / 9 (total 20, no ability) |
| Strength | WEAK |
| Ability | Spyglass |
| Category | opponent-based |
| Activation | The opponent submits Defense stance |
| Rules text | Spyglass: If the opponent chose Defense stance: your fighter gets SPD +2. |
| Role | Scout |
| Stat budget | Total 21 (weak): +2 SPD against a defending opponent. |
| Synergy combinations | Pirate → Ninja pair; Speed stance against Knights. |
| Intended counter-play | Only reacts to Defense stance: choose Attack (Attack beats Speed) or Speed. |

## Cutlass Brawler `pirate_cutlass_brawler` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Brawl |
| Category | stance-based |
| Activation | You submit Attack stance |
| Rules text | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| Role | Brawler |
| Stat budget | Total 21 (weak): high stats; +1 ATK in Attack stance (+2 Duel Power). Balance iteration 1 (approved 2026-12-10): 9/7/6 → 8/7/6 (weak cards at 21). |
| Synergy combinations | Blood Moon; Pirate tiers. |
| Intended counter-play | Only gains in Attack stance: Defense stance beats it. |

## Powder Monkey `pirate_powder_monkey` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 6 / 5 / 6 (total 17) |
| Strength | STRONG |
| Ability | Powder Keg |
| Category | passive |
| Activation | Every duel |
| Rules text | Powder Keg: The opposing fighter gets DEF -3; your fighter gets DEF -1. |
| Role | Saboteur |
| Stat budget | Total 17 (strong): opponent −3 DEF every duel at the cost of −1 own DEF. |
| Synergy combinations | Strong against Knights; Armor Shatter for a second blow. |
| Intended counter-play | DEF -3 is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); fighters that do not rely on DEF lose little, and Powder Keg also costs it DEF 1. |

## Gold Tooth `pirate_gold_tooth` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 7 / 5 / 6 (total 18) |
| Strength | STRONG |
| Ability | Gilded Grab |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Gilded Grab: Your fighter steals up to 2 ATK from the opposing fighter. |
| Role | Plunderer |
| Stat budget | Total 18 (strong): steals 2 ATK every duel, a 4-point swing. Its ability was renamed from Plunder to Gilded Grab on 2026-12-10 so that it no longer shares a name with the Pirate magic card Plunder; effect and values unchanged. |
| Synergy combinations | Pirate tiers; Attack stance. |
| Intended counter-play | The ATK steal is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); low-ATK, high-DEF fighters lose little. |

## Kraken Caller `pirate_kraken_caller` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 6 / 4 / 6 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Call of the Deep |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Call of the Deep: One at random of: the opposing fighter gets ATK -4 / the opposing fighter gets DEF -4 / the opposing fighter gets SPD -4. |
| Role | Gambler |
| Stat budget | Total 16 (exceptional): the opponent loses 4 of one stat drawn at random during resolution, −8 if it is the stat of its stance. |
| Synergy combinations | Any roster; a Spell Shield answers it. |
| Intended counter-play | The random curse is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield) or ability suppression (Hex Binder, Void Oracle); balanced fighters lose least to a random stat. |

## Mutineer `pirate_mutineer` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 7 / 5 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Mutiny |
| Category | score-based |
| Activation | You are behind in the set |
| Rules text | Mutiny: If you are behind in the set: your fighter gets ATK +3. |
| Role | Comeback attacker |
| Stat budget | Total 19 (moderate): +3 ATK while behind in the set. |
| Synergy combinations | Late in a set after losses; previous-defeat cards of other factions. |
| Intended counter-play | Only active while its player is behind in the set: keep the score level, or expect it after you lead and play Defense stance. |

## Corsair Duelist `pirate_corsair_duelist` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Riposte |
| Category | counter-based |
| Activation | Your final stance counters the opponent's |
| Rules text | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| Role | Counter duelist |
| Stat budget | Total 21 (weak): its counter bonus is 7 instead of 4 when it counters. |
| Synergy combinations | Prediction play; Pirate tiers. |
| Intended counter-play | Its bonus needs a successful counter: avoid the stance it is likely to counter. Cancelling the counter bonus (Moon Veil, Shield Maiden, Smoke Screen) removes Riposte too, because cancellation wins over a bonus change (specification 7.7). |

## Harpoon Hunter `pirate_harpoon_hunter` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 7 / 6 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Harpoon |
| Category | stat-based |
| Activation | The opponent's printed SPD is at least 8 |
| Rules text | Harpoon: If the opposing fighter's printed SPD is at least 8: your fighter steals up to 2 SPD from the opposing fighter. |
| Role | Anti-speed hunter |
| Stat budget | Total 19 (moderate): steals 2 SPD from fighters with printed SPD 8 or more (most Ninjas). |
| Synergy combinations | Against Ninja-heavy decks; Pirate tiers. |
| Intended counter-play | Only works against printed SPD 8 or more: send a slower fighter; protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield) stops the steal. |

## Sea Witch `pirate_sea_witch` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Hex of the Tides |
| Category | magic-negation |
| Activation | Every duel |
| Rules text | Hex of the Tides: The opposing magic card is suppressed. |
| Role | Magic disruptor |
| Stat budget | Total 19 (moderate): suppresses the opponent's committed magic (which is still consumed). |
| Synergy combinations | Against Mages; decisive duels where magic is likely. |
| Intended counter-play | Suppresses only magic: commit no magic against it (keep the card for a later duel), or win on stats; ability suppression (Hex Binder, Void Oracle) removes its ability. |

## Iron Hook `pirate_iron_hook` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Hooked |
| Category | opponent-based |
| Activation | The opponent submits Defense stance |
| Rules text | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |
| Role | Siege fighter |
| Stat budget | Total 21 (weak): opponent −2 DEF (−4 Duel Power) when the opponent defends. |
| Synergy combinations | Against Knights; Pirate tiers. |
| Intended counter-play | Only reacts to Defense stance: choose Attack or Speed, or stop the DEF -2 with protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield). |

## Dread Admiral `pirate_dread_admiral` — new

| | |
|---|---|
| Faction | Pirate |
| ATK / DEF / SPD | 5 / 5 / 5 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Dread Command |
| Category | roster-based, stat-manipulation |
| Activation | Every duel |
| Rules text | Dread Command: Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets ATK +1 per Pirate fighter you drafted. |
| Role | Pirate flagship |
| Stat budget | Total 15 (exceptional): steals 2 ATK and gains +1 ATK per Pirate in the roster (1–5). |
| Synergy combinations | Pirate tier II/III and the Pirate chain. |
| Intended counter-play | The steal is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); with few drafted Pirates its 5/5/5 is low; ability suppression (Hex Binder, Void Oracle). |

## Faction magic

| Card | Rules text | Role | Balance note |
|---|---|---|---|
| **Plunder** `pirate-plunder` | Your fighter steals up to 2 ATK from the opposing fighter. Only Pirate fighters can use this card. | Stat stealing: 2 ATK from the opponent. | A 4-point swing, more in Attack stance; the strongest faction card at 3 (decisive in 32% of its duels), reduced to 2 in balance iteration 1 (approved 2026-12-10). |
| **Broadside** `pirate-broadside` | The opposing fighter gets Duel Power -4. Only Pirate fighters can use this card. | Direct power reduction. | Flat −4, independent of stances; shieldable. |
| **Victory Rum** `pirate-victory-rum` | Your fighter gets ATK +2. If you won the previous duel this set: your fighter gets ATK +2. Only Pirate fighters can use this card. | Momentum: +2 ATK, +4 ATK after a won duel. | Rewards the Pirate momentum plan. |

## Synergies involving Pirate

| Synergy | Structure | Rules text |
|---|---|---|
| **Pirate Crew I** `pirate-crew-i` | Pirate tier I | Pirate tier I: with exactly 2 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +1. |
| **Pirate Crew II** `pirate-crew-ii` | Pirate tier II | Pirate tier II: with 3 or 4 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +2. |
| **Pirate Crew III** `pirate-crew-iii` | Pirate tier III | Pirate tier III: with 5 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +3. |
| **Raiders' Accord (Ninja)** `raiders-accord-ninja` | partnership Ninja–Pirate, Ninja side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Raiders' Accord (Pirate)** `raiders-accord-pirate` | partnership Ninja–Pirate, Pirate side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets SPD +1. |
| **Boarding Wave** `boarding-wave` | pair Pirate → Pirate | Battle order Pirate → Pirate: when your fighter of the previous duel of this set was a Pirate and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Surprise Raid** `surprise-raid` | pair Ninja → Pirate | Battle order Ninja → Pirate: when your fighter of the previous duel of this set was a Ninja and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Tide Ambush** `tide-ambush` | pair Pirate → Ninja | Battle order Pirate → Ninja: when your fighter of the previous duel of this set was a Pirate and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Full Broadside** `full-broadside` | chain Pirate → Pirate → Pirate | Chain Pirate → Pirate → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Pirate pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Hit and Run** `hit-and-run` | chain Ninja → Pirate → Ninja | Chain Ninja → Pirate → Ninja: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Ninja pair. Your fighter gets ATK +2, SPD +1. |
| **Arcane Ambush** `arcane-ambush` | chain Mage → Ninja → Pirate | Chain Mage → Ninja → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Pirate pair. Your fighter gets ATK +3. |
