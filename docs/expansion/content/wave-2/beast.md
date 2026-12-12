# Beast — Wave 2 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

**Identity.** Pack synergy, aggression and raw strength. Beasts have the highest stat totals of the wave (more weak abilities) and high ATK; their abilities reward Beast rosters and follow-ups, consecutive attacks, won duels and raw ATK multiplication.

**Partners** (`PartnershipMap.EXPANSION_1`): Celestial (later wave), Dragon (later wave), Mech (later wave), Pirate (available).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Grey Wolf, Iron Rhino, Dire Jackal, Cave Bear, Wild Boar |
| MODERATE | Sabertooth, Hunting Panther, Den Mother, Venom Serpent, Howling Warg, Silverback |
| STRONG | Alpha Wolf, Woolly Mammoth |
| EXCEPTIONAL | Primal Behemoth, Beast King |

| Category | Characters |
|---|---|
| battle-order | Grey Wolf, Sabertooth, Howling Warg |
| battlefield-event-based | Wild Boar |
| opponent-based | Hunting Panther |
| passive | Primal Behemoth |
| previous-victory | Dire Jackal |
| roster-based | Den Mother, Alpha Wolf, Beast King |
| score-based | Silverback |
| stance-based | Cave Bear, Sabertooth, Woolly Mammoth |
| stat-based | Iron Rhino, Venom Serpent |
| stat-manipulation | Woolly Mammoth |

## Grey Wolf `beast_grey_wolf` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 9 / 6 / 7 (total 22) |
| Strength | WEAK |
| Ability | Pack Hunter |
| Category | battle-order |
| Activation | Your previous fighter this set was a Beast |
| Rules text | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| Role | Attacker (pack) |
| Stat budget | Total 22 (weak): +1 ATK after another Beast, from duel 2. |
| Synergy combinations | Pack Hunt and Stampede; Beast tiers. |
| Intended counter-play | A plain 9/6/7 line: Defense counters its Attack. |

## Iron Rhino `beast_iron_rhino` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 9 / 8 / 4 (total 21) |
| Strength | WEAK |
| Ability | Trample |
| Category | stat-based |
| Activation | Your fighter's printed DEF is more than the opposing fighter's |
| Rules text | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| Role | Bruiser |
| Stat budget | Total 21 (weak): +2 ATK against opponents printed with less DEF than its 8 (most of them). |
| Synergy combinations | Beast tiers; Wild Raiders with Pirate. |
| Intended counter-play | High-DEF opponents (Knights, Undead) switch it off; Speed beats its SPD 4. |

## Dire Jackal `beast_dire_jackal` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Taste of Blood |
| Category | previous-victory |
| Activation | You won the previous duel this set |
| Rules text | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| Role | Attacker (momentum) |
| Stat budget | Total 21 (weak): +2 ATK after a won duel, from duel 2 (Twin Kunai gets +3 at 19). |
| Synergy combinations | Savage Bite; Beast tiers; Feral Raid. |
| Intended counter-play | Win the duel before it; Defense counters its Attack. |

## Cave Bear `beast_cave_bear` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 9 / 4 (total 21) |
| Strength | WEAK |
| Ability | Mauling Guard |
| Category | stance-based |
| Activation | You chose Defense stance |
| Rules text | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| Role | Defender (counter-attacker) |
| Stat budget | Total 21 (weak): +2 ATK in Defense stance, where ATK counts once. |
| Synergy combinations | Beast tiers; Wild Pack II. |
| Intended counter-play | Speed counters its Defense and its SPD is 4. |

## Wild Boar `beast_wild_boar` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 9 / 7 / 5 (total 21) |
| Strength | WEAK |
| Ability | Moonlit Rampage |
| Category | battlefield-event-based |
| Activation | The event has the tag night |
| Rules text | Moonlit Rampage: If the event is tagged night: your fighter gets ATK +3, DEF +2. |
| Role | Bruiser (night) |
| Stat budget | Total 21 (weak): +3 ATK and +2 DEF only under Blood Moon (one of five events). |
| Synergy combinations | Beast tiers; Pack Hunt. |
| Intended counter-play | Choose another event after winning; Defense counters its Attack. |

## Sabertooth `beast_sabertooth` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Frenzy |
| Category | battle-order, stance-based |
| Activation | Your previous final stance this set was Attack |
| Rules text | Frenzy: If your previous final stance this set was Attack: your fighter gets ATK +3. |
| Role | Attacker (consecutive attacks) |
| Stat budget | Total 19 (moderate): +3 ATK right after an Attack-stance duel of its side (+6 Duel Power if it attacks again). |
| Synergy combinations | Twin Sword Ronin, Blood Reaver and other Attack fighters before it; Beast tiers. |
| Intended counter-play | Its bonus is public after the previous duel: Defense counters its Attack. |

## Hunting Panther `beast_hunting_panther` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Stalk the Swift |
| Category | opponent-based |
| Activation | The opponent chose Speed stance |
| Rules text | Stalk the Swift: If the opponent chose Speed stance: your fighter gets ATK +2, SPD +1. |
| Role | Hunter (against Speed) |
| Stat budget | Total 19 (moderate): +2 ATK and +1 SPD against an opponent in Speed stance, which its Attack counters. |
| Synergy combinations | Beast tiers; Wild Raiders. |
| Intended counter-play | Play Attack or Defense against it. |

## Den Mother `beast_den_mother` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 6 / 8 / 6 (total 20) |
| Strength | MODERATE |
| Ability | Guard the Den |
| Category | roster-based |
| Activation | You drafted at least 3 Beast fighters |
| Rules text | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| Role | Defender (formation) |
| Stat budget | Total 20 (moderate): with three or more Beasts drafted, protection from the next harmful opposing effect and +1 ATK. |
| Synergy combinations | Beast tiers; Beast King and Alpha Wolf rosters. |
| Intended counter-play | A plain 6/8/6 fighter in a mixed roster; send two effects at it. |

## Venom Serpent `beast_venom_serpent` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Coil |
| Category | stat-based |
| Activation | The opposing fighter's printed ATK is at least 7 |
| Rules text | Coil: If the opposing fighter's printed ATK is at least 7: the opposing fighter gets ATK -3. |
| Role | Hunter (against strong attackers) |
| Stat budget | Total 19 (moderate): -3 ATK on opponents printed with ATK 7 or more (about half of all fighters). |
| Synergy combinations | Beast tiers; Wild Raiders with Pirate. |
| Intended counter-play | Low-ATK opponents ignore it; protection blocks it. |

## Howling Warg `beast_howling_warg` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Raider's Howl |
| Category | battle-order |
| Activation | Your previous fighter this set was a Pirate or a Beast |
| Rules text | Raider's Howl: If your previous fighter this set was a Pirate or your previous fighter this set was a Beast: your fighter gets ATK +3. |
| Role | Attacker (follow-up) |
| Stat budget | Total 19 (moderate): +3 ATK after a Pirate or a Beast, from duel 2 (Echo Blade gets +2 after its own faction or its partner). |
| Synergy combinations | Unleashed (Pirate → Beast), Pack Hunt, Feeding Frenzy. |
| Intended counter-play | Its order is predictable; Defense counters its Attack. |

## Silverback `beast_silverback` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 7 / 5 (total 20) |
| Strength | MODERATE |
| Ability | Chest Beat |
| Category | score-based |
| Activation | You are behind in the set |
| Rules text | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| Role | Bruiser (comeback) |
| Stat budget | Total 20 (moderate): +2 ATK and +1 DEF while its side is behind. |
| Synergy combinations | Beast tiers; Wild Raiders. |
| Intended counter-play | Keep the score level; Defense counters its Attack. |

## Alpha Wolf `beast_alpha_wolf` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 7 / 5 / 6 (total 18) |
| Strength | STRONG |
| Ability | Pack Tactics |
| Category | roster-based |
| Activation | You drafted at least 3 Beast fighters |
| Rules text | Pack Tactics: If you drafted at least 3 Beast fighters: your fighter gets Duel Power +5. |
| Role | Leader (pack) |
| Stat budget | Total 18 (strong): +5 Duel Power with three or more Beasts drafted; nothing otherwise. |
| Synergy combinations | Beast-heavy decks; Beast tiers II and III; Den Mother. |
| Intended counter-play | Draft-dependent: in a mixed roster it is a 7/5/6; power reductions (Broadside). |

## Woolly Mammoth `beast_woolly_mammoth` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 8 / 7 / 3 (total 18) |
| Strength | STRONG |
| Ability | Thundering Charge |
| Category | stance-based, stat-manipulation |
| Activation | You chose Attack stance |
| Rules text | Thundering Charge: If you chose Attack stance: your fighter gets ATK ×1.5 (rounded down). |
| Role | Bruiser (charge) |
| Stat budget | Total 18 (strong): ATK ×1.5 in Attack stance (8 → 12, +8 Duel Power there). |
| Synergy combinations | ATK gains before the multiplication (Feral Rage, Wild Pack); Beast tiers. |
| Intended counter-play | Defense counters its Attack; its SPD is 3; ability suppression. |

## Primal Behemoth `beast_primal_behemoth` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 6 / 5 / 4 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Primal Roar |
| Category | passive |
| Activation | Always |
| Rules text | Primal Roar: Your fighter gets ATK +3; the opposing fighter gets DEF -2. |
| Role | Bruiser |
| Stat budget | Total 15 (exceptional): +3 ATK and -2 DEF on the opponent every duel. |
| Synergy combinations | Beast tiers; Pack Hunt. |
| Intended counter-play | Its SPD 4 loses ties and Speed duels; protection blocks the reduction. |

## Beast King `beast_beast_king` — new

| | |
|---|---|
| Faction | Beast |
| ATK / DEF / SPD | 5 / 5 / 5 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | King of the Wild |
| Category | roster-based |
| Activation | Always (grows with the Beasts drafted) |
| Rules text | King of the Wild: Your fighter gets ATK +1 per Beast fighter you drafted; your fighter gets DEF +1 per Beast fighter you drafted. |
| Role | Leader (pack) |
| Stat budget | Total 15 (exceptional): +1 ATK and +1 DEF per Beast drafted (+1/+1 to +5/+5). |
| Synergy combinations | Beast tier III; Alpha Wolf and Den Mother. |
| Intended counter-play | In a mixed roster it is small; reductions and Speed stance. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Feral Rage** `beast-feral-rage` | enhancement | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. | +2 ATK and +2 SPD. | Four stat points; SPD +2 is the largest SPD gain of the wave, measured for P3. |
| **Pack Call** `beast-pack-call` | enhancement | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. | Formation: +1 ATK plus 1 per Beast drafted (2–6). | Rally Banner for ATK: below the anchor in a mixed roster, above it in a Beast pack. |
| **Savage Bite** `beast-savage-bite` | curse | The opposing fighter gets DEF -2. If you won the previous duel this set: the opposing fighter gets DEF -2. Only Beast fighters can use this card. | Momentum curse: -2 DEF on the opponent, -4 after a won duel. | Mirrors Victory Rum as a curse. |

## Synergies involving Beast

| Synergy | Structure | Rules text |
|---|---|---|
| **Wild Pack I** `beast-wild-pack-i` | Beast tier I | Beast tier I: with exactly 2 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1. |
| **Wild Pack II** `beast-wild-pack-ii` | Beast tier II | Beast tier II: with 3 or 4 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1, DEF +1. |
| **Wild Pack III** `beast-wild-pack-iii` | Beast tier III | Beast tier III: with 5 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +2, DEF +1. |
| **Wild Raiders (Pirate)** `wild-raiders-pirate` | partnership Beast–Pirate, Pirate side | Beast and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +1. |
| **Wild Raiders (Beast)** `wild-raiders-beast` | partnership Beast–Pirate, Beast side | Beast and Pirate partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets SPD +1. |
| **Pack Hunt** `pack-hunt` | pair Beast → Beast | Battle order Beast → Beast: when your fighter of the previous duel of this set was a Beast and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Unleashed** `unleashed` | pair Pirate → Beast | Battle order Pirate → Beast: when your fighter of the previous duel of this set was a Pirate and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Feral Raid** `feral-raid` | pair Beast → Pirate | Battle order Beast → Pirate: when your fighter of the previous duel of this set was a Beast and this one is a Pirate, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Stampede** `stampede` | chain Beast → Beast → Beast | Chain Beast → Beast → Beast: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Beast pair. Your fighter gets ATK +3, DEF +1. |
| **Feeding Frenzy** `feeding-frenzy` | chain Beast → Pirate → Beast | Chain Beast → Pirate → Beast: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Beast pair. Your fighter gets ATK +3, DEF +1. |
| **Final Hunt** `final-hunt` | chain Undead → Beast → Samurai | Chain Undead → Beast → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Your fighter gets ATK +2, DEF +1. |
