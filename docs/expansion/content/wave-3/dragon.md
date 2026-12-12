# Dragon — Wave 3 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

**Identity.** Battlefield dominance and conditional power. Dragons have the highest average printed ATK of all twelve factions (7.6) and low SPD; their abilities answer the active event (or cancel it), reward printed ATK above the opponent's, reach power thresholds, and pay for their largest gains with SPD or DEF.

**Partners** (`PartnershipMap.EXPANSION_1`): Beast (wave 2), Demon (wave 2), Knight (wave 1), Samurai (wave 2).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Ember Hatchling, Drake Rider, Scale Guard, Sky Wyrmling, Hoard Keeper |
| MODERATE | Flame Wyvern, Arena Drake, Bronze Dragon, Jade Serpent, Ash Wyrm, Blood Drake |
| STRONG | Sky Tyrant, Elder Wyrm |
| EXCEPTIONAL | Ancient Dragon, Dragon Emperor |

| Category | Characters |
|---|---|
| battlefield-event-based | Ember Hatchling, Sky Wyrmling, Arena Drake, Sky Tyrant, Ancient Dragon |
| passive | Flame Wyvern, Ancient Dragon |
| previous-victory | Jade Serpent |
| score-based | Hoard Keeper |
| stance-based | Drake Rider, Blood Drake |
| stat-based | Scale Guard, Bronze Dragon, Ash Wyrm, Elder Wyrm, Dragon Emperor |

## Ember Hatchling `dragon_ember_hatchling` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Kindling |
| Category | battlefield-event-based |
| Activation | The event is a universal-stat event |
| Rules text | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| Role | Attacker (open battlefields) |
| Stat budget | Total 21 (weak): +2 ATK under a universal stat event (Blood Moon, Heavy Fog: two of the five retained events). |
| Synergy combinations | Dragon Roost tiers; Dragonfire. |
| Intended counter-play | Choose a faction or special event after winning; Defense beats its Attack. |

## Drake Rider `dragon_drake_rider` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Aerial Charge |
| Category | stance-based |
| Activation | You chose Attack stance |
| Rules text | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| Role | Attacker (fast charge) |
| Stat budget | Total 21 (weak): +2 SPD in Attack stance, enough to win ties there. |
| Synergy combinations | Dragon Roost tiers; Wyvern Riders with Knight. |
| Intended counter-play | Defense counters its Attack; Time Snare. |

## Scale Guard `dragon_scale_guard` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 7 / 9 / 5 (total 21) |
| Strength | WEAK |
| Ability | Hardened Scales |
| Category | stat-based |
| Activation | The opposing fighter's printed ATK is more than your fighter's |
| Rules text | Hardened Scales: If the opposing fighter's printed ATK is more than your fighter's: your fighter gets DEF +2. |
| Role | Defender (against strong attackers) |
| Stat budget | Total 21 (weak): +2 DEF against opponents printed with more ATK than its 7. |
| Synergy combinations | Wyvern Riders with Knight; Dragonscale. |
| Intended counter-play | Answer it with a fighter of ATK 7 or less, or with Speed stance. |

## Sky Wyrmling `dragon_sky_wyrmling` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Tailwind |
| Category | battlefield-event-based |
| Activation | The event has the tag weather |
| Rules text | Tailwind: If the event is tagged weather: your fighter gets SPD +3. |
| Role | Speedster (weather) |
| Stat budget | Total 21 (weak): +3 SPD under a weather event (Heavy Fog, Wind Festival), which also makes up for the fog. |
| Synergy combinations | Dragon Roost tiers; Dragon Blade with Samurai. |
| Intended counter-play | Choose another event; Attack counters its Speed. |

## Hoard Keeper `dragon_hoard_keeper` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 7 / 8 / 6 (total 21) |
| Strength | WEAK |
| Ability | Treasure Hoard |
| Category | score-based |
| Activation | You are ahead in the set |
| Rules text | Treasure Hoard: If you are ahead in the set: your fighter gets ATK +1, DEF +2. |
| Role | Defender (protects a lead) |
| Stat budget | Total 21 (weak): +1 ATK and +2 DEF while ahead in the set. |
| Synergy combinations | Dragon Roost tiers; Primal Dominion with Beast. |
| Intended counter-play | Level the score first; Speed beats its Defense. |

## Flame Wyvern `dragon_flame_wyvern` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Searing Breath |
| Category | passive |
| Activation | Always |
| Rules text | Searing Breath: The opposing fighter gets DEF -2. |
| Role | Attacker (armour breaker) |
| Stat budget | Total 19 (moderate): -2 DEF on the opponent every duel; Malice Seer gives -1/-1 at 19. |
| Synergy combinations | Infernal Wyrm with Demon; Tyrant's Roar. |
| Intended counter-play | Spell Shield, purification; its DEF 5 loses to Speed and Attack. |

## Arena Drake `dragon_arena_drake` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 7 / 6 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Arena Dominance |
| Category | battlefield-event-based |
| Activation | The event is a special-mechanic event or a faction event |
| Rules text | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| Role | All-rounder (special battlefields) |
| Stat budget | Total 20 (moderate): +2 ATK and +2 DEF under a faction or special-mechanic event (three of the five retained events). |
| Synergy combinations | Dragon Roost tiers; strongest under Chaotic Battlefield (the swap moves its bonus with the stats). |
| Intended counter-play | Choose Blood Moon or Heavy Fog after winning; multi-stat curses. |

## Bronze Dragon `dragon_bronze_dragon` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 7 / 4 (total 19) |
| Strength | MODERATE |
| Ability | Dominance |
| Category | stat-based |
| Activation | Your fighter's printed ATK is more than the opposing fighter's |
| Rules text | Dominance: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +3. |
| Role | Attacker (dominance) |
| Stat budget | Total 19 (moderate): +3 Duel Power against opponents printed with less ATK than its 8 (most of the collection). |
| Synergy combinations | Dragon Roost tiers; Dragon Blade with Samurai. |
| Intended counter-play | Answer it with ATK 8 or more (Pirates, Beasts, Dragons); its SPD 4 loses ties. |

## Jade Serpent `dragon_jade_serpent` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 6 / 7 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Victor's Coil |
| Category | previous-victory |
| Activation | You won the previous duel this set |
| Rules text | Victor's Coil: If you won the previous duel this set: the opposing fighter gets ATK -2, DEF -1. |
| Role | Disruptor (momentum) |
| Stat budget | Total 20 (moderate): -2 ATK and -1 DEF on the opponent after a won duel. |
| Synergy combinations | After Bronze Dragon or Dragon Emperor; Dragon Roost tiers. |
| Intended counter-play | Win the duel before it; Spell Shield and purification block it. |

## Ash Wyrm `dragon_ash_wyrm` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 9 / 5 / 5 (total 19) |
| Strength | MODERATE |
| Ability | Burning Pride |
| Category | stat-based |
| Activation | The opposing fighter's printed ATK is at least 8 |
| Rules text | Burning Pride: If the opposing fighter's printed ATK is at least 8: your fighter gets ATK +3. |
| Role | Attacker (answers strength) |
| Stat budget | Total 19 (moderate): +3 ATK against opponents printed with ATK 8 or more. |
| Synergy combinations | Dragon Roost tiers; Primal Dominion with Beast. |
| Intended counter-play | Send a fighter with ATK 7 or less; Defense beats its Attack; its DEF 5 is thin. |

## Blood Drake `dragon_blood_drake` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 6 / 5 (total 19) |
| Strength | MODERATE |
| Ability | Reckless Fury |
| Category | stance-based |
| Activation | You chose Attack stance |
| Rules text | Reckless Fury: If you chose Attack stance: your fighter gets ATK +3, DEF -2. |
| Role | Attacker (reckless) |
| Stat budget | Total 19 (moderate): in Attack stance +3 ATK for -2 DEF, a net +4 Duel Power with a weaker guard. |
| Synergy combinations | Infernal Wyrm with Demon; Dragonfire. |
| Intended counter-play | Defense counters its Attack; DEF reductions on top of its own drawback. |

## Sky Tyrant `dragon_sky_tyrant` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 6 / 4 (total 18) |
| Strength | STRONG |
| Ability | Rule the Skies |
| Category | battlefield-event-based |
| Activation | Always |
| Rules text | Rule the Skies: The event has no effect in this duel; your fighter gets ATK +2. |
| Role | Commander (battlefield dominance) |
| Stat budget | Total 18 (strong): the event has no effect in this duel, for both fighters (it is still the active event), and +2 ATK. |
| Synergy combinations | Takes Knight's Kingdom away from Knights and Wind Festival from Ninjas; Dragon Roost tiers. |
| Intended counter-play | Ability suppression keeps the event; its SPD 4 loses ties; Defense beats its Attack. |

## Elder Wyrm `dragon_elder_wyrm` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 6 / 3 (total 17) |
| Strength | STRONG |
| Ability | Ancient Might |
| Category | stat-based |
| Activation | Always (ATK); after stats are set, your fighter's current ATK is at least 10 |
| Rules text | Ancient Might: Your fighter gets ATK +1. After stats are set, if your fighter's current ATK is at least 10: your fighter gets Duel Power +4. |
| Role | Attacker (threshold) |
| Stat budget | Total 17 (strong): +1 ATK (9), and +4 Duel Power once its ATK after every stat change reaches 10 (a tier, a pair, Blood Moon or a magic card). |
| Synergy combinations | Dragon Roost I or more, Wing and Claw, Flame Blade, Blood Moon. |
| Intended counter-play | ATK reductions keep it under 10 (Weakening Curse); its SPD 3 loses ties. |

## Ancient Dragon `dragon_ancient_dragon` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 7 / 5 / 3 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Draconic Dominion |
| Category | battlefield-event-based, passive |
| Activation | Always; the event is a universal-stat event (power) |
| Rules text | Draconic Dominion: Your fighter gets ATK +4, DEF +3, SPD -3. If the event is a universal-stat event: your fighter gets Duel Power +3. |
| Role | Attacker (overwhelming) |
| Stat budget | Total 15 (exceptional): +4 ATK and +3 DEF for -3 SPD every duel (11/8/0), and +3 Duel Power under a universal stat event. |
| Synergy combinations | Dragon Roost tiers; Primal Dominion with Beast. |
| Intended counter-play | With SPD 0 it loses every tie and Speed stance gains nothing; Defense beats its Attack; ability suppression. |

## Dragon Emperor `dragon_dragon_emperor` — new

| | |
|---|---|
| Faction | Dragon |
| ATK / DEF / SPD | 8 / 4 / 4 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Overlord |
| Category | stat-based |
| Activation | Always (DEF); your fighter's printed ATK is more than the opposing fighter's (power) |
| Rules text | Overlord: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +5. Your fighter gets DEF +2. |
| Role | Commander (dominance) |
| Stat budget | Total 16 (exceptional): +2 DEF (8/6/4), and +5 Duel Power against opponents printed with less ATK than its 8. |
| Synergy combinations | Jade Serpent after it; Dragon Roost tiers. |
| Intended counter-play | Answer it with ATK 8 or more; its SPD 4 loses ties; ability suppression. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Dragonfire** `dragon-dragonfire` | strike | Your fighter gets Duel Power +3. If the event is a universal-stat event: your fighter gets Duel Power +2. Only Dragon fighters can use this card. | Strike: +3 Duel Power, +5 under a universal stat event. | At the anchor normally, above it under Blood Moon or Heavy Fog (two of the five retained events). |
| **Dragonscale** `dragon-dragonscale` | enhancement | Your fighter gets DEF +4, SPD -1. Only Dragon fighters can use this card. | Armour: +4 DEF for -1 SPD. | One point above Iron Fortress with a small speed drawback. |
| **Tyrant's Roar** `dragon-tyrants-roar` | curse | If your fighter's printed ATK is more than the opposing fighter's: the opposing fighter gets ATK -2, DEF -2. Only Dragon fighters can use this card. | Dominance curse: -2 ATK and -2 DEF on an opponent printed with less ATK. | Hex of Ruin's four points, but only when the Dragon already has the higher printed ATK. |

## Synergies involving Dragon

| Synergy | Structure | Rules text |
|---|---|---|
| **Dragon Roost I** `dragon-roost-i` | Dragon tier I | Dragon tier I: with exactly 2 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Dragon Roost II** `dragon-roost-ii` | Dragon tier II | Dragon tier II: with 3 or 4 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2. |
| **Dragon Roost III** `dragon-roost-iii` | Dragon tier III | Dragon tier III: with 5 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2, DEF +1. |
| **Wyvern Riders (Knight)** `wyvern-riders-knight` | partnership Dragon–Knight, Knight side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets SPD +1. |
| **Wyvern Riders (Dragon)** `wyvern-riders-dragon` | partnership Dragon–Knight, Dragon side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets DEF +1. |
| **Dragon Blade (Samurai)** `dragon-blade-samurai` | partnership Dragon–Samurai, Samurai side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Dragon Blade (Dragon)** `dragon-blade-dragon` | partnership Dragon–Samurai, Dragon side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets SPD +1. |
| **Infernal Wyrm (Demon)** `infernal-wyrm-demon` | partnership Demon–Dragon, Demon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1. |
| **Infernal Wyrm (Dragon)** `infernal-wyrm-dragon` | partnership Demon–Dragon, Dragon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Primal Dominion (Beast)** `primal-dominion-beast` | partnership Beast–Dragon, Beast side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets SPD +1. |
| **Primal Dominion (Dragon)** `primal-dominion-dragon` | partnership Beast–Dragon, Dragon side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Wing and Claw** `wing-and-claw` | pair Dragon → Dragon | Battle order Dragon → Dragon: when your fighter of the previous duel of this set was a Dragon and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Lance of the Wyrm** `lance-of-the-wyrm` | pair Knight → Dragon | Battle order Knight → Dragon: when your fighter of the previous duel of this set was a Knight and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon Guard** `dragon-guard` | pair Dragon → Knight | Battle order Dragon → Knight: when your fighter of the previous duel of this set was a Dragon and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Tempered Fang** `tempered-fang` | pair Samurai → Dragon | Battle order Samurai → Dragon: when your fighter of the previous duel of this set was a Samurai and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Edge** `dragons-edge` | pair Dragon → Samurai | Battle order Dragon → Samurai: when your fighter of the previous duel of this set was a Dragon and this one is a Samurai, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Hellfire Breath** `hellfire-breath` | pair Demon → Dragon | Battle order Demon → Dragon: when your fighter of the previous duel of this set was a Demon and this one is a Dragon, whatever the result. The opposing fighter gets DEF -2. |
| **Scorched Pact** `scorched-pact` | pair Dragon → Demon | Battle order Dragon → Demon: when your fighter of the previous duel of this set was a Dragon and this one is a Demon, whatever the result. Your fighter gets ATK +2. |
| **Primal Roar** `primal-roar` | pair Beast → Dragon | Battle order Beast → Dragon: when your fighter of the previous duel of this set was a Beast and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Pack** `dragons-pack` | pair Dragon → Beast | Battle order Dragon → Beast: when your fighter of the previous duel of this set was a Dragon and this one is a Beast, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Dragonflight** `dragonflight` | chain Dragon → Dragon → Dragon | Chain Dragon → Dragon → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Dragon → Dragon pair. Your fighter gets ATK +2, DEF +1. |
| **Iron Dominion** `iron-dominion` | chain Mech → Beast → Dragon | Chain Mech → Beast → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Dragon pair. Your fighter gets ATK +2, DEF +1. |
