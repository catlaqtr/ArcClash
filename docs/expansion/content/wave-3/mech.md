# Mech — Wave 3 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

**Identity.** Adaptation, upgrades, stat conversion and tactical adjustment. Mechs have the most even stat lines of the wave; their abilities grow with the duels played, convert one stat into another for the chosen stance, copy or answer the revealed opponent, and disable the opponent's synergies.

**Partners** (`PartnershipMap.EXPANSION_1`): Beast (wave 2), Mage (wave 1), Pirate (wave 1), Undead (wave 2).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Scrap Drone, Rivet Trooper, Gear Scout, Steam Golem, Signal Relay |
| MODERATE | Logic Core, Power Converter, Sentry Turret, Field Engineer, Signal Jammer, Tactical Analyzer |
| STRONG | Assimilator, Siege Frame |
| EXCEPTIONAL | Omega Prototype, Colossus Zero |

| Category | Characters |
|---|---|
| battle-order | Steam Golem, Signal Relay |
| magic-amplification | Field Engineer |
| opponent-based | Rivet Trooper, Sentry Turret, Signal Jammer, Assimilator, Siege Frame |
| previous-defeat | Field Engineer |
| score-based | Scrap Drone, Tactical Analyzer, Omega Prototype |
| stance-based | Gear Scout, Power Converter, Colossus Zero |
| stat-based | Logic Core |
| stat-manipulation | Gear Scout, Power Converter, Assimilator, Colossus Zero |

## Scrap Drone `mech_scrap_drone` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Incremental Patch |
| Category | score-based |
| Activation | Always (grows from duel 2) |
| Rules text | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| Role | Speedster (upgrades over the set) |
| Stat budget | Total 21 (weak): +1 SPD per duel already played (0 in duel 1, up to +4 in duel 5). |
| Synergy combinations | Mech Assembly tiers; Iron Pack with Beast; Overclock. |
| Intended counter-play | Meet it early; Time Snare and SPD reductions; Defense stance against its Speed. |

## Rivet Trooper `mech_rivet_trooper` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Battle Data |
| Category | opponent-based |
| Activation | The opponent played a magic card |
| Rules text | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| Role | Defender (reacts to magic) |
| Stat budget | Total 21 (weak): +2 DEF when the opponent commits a magic card. |
| Synergy combinations | Mech Assembly tiers; Salvage Crew with Pirate. |
| Intended counter-play | Hold your magic for another duel; Speed beats its Defense. |

## Gear Scout `mech_gear_scout` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 7 / 8 (total 21) |
| Strength | WEAK |
| Ability | Recalibrate |
| Category | stance-based, stat-manipulation |
| Activation | You chose Speed stance |
| Rules text | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| Role | Speedster (conversion) |
| Stat budget | Total 21 (weak): in Speed stance it moves up to 2 DEF into SPD, a net +2 Duel Power there and nothing in the other stances. |
| Synergy combinations | Mech Assembly tiers; Lightning Dash. |
| Intended counter-play | Attack counters its Speed; DEF reductions shrink what it can convert. |

## Steam Golem `mech_steam_golem` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 9 / 5 (total 21) |
| Strength | WEAK |
| Ability | Coolant Loop |
| Category | battle-order |
| Activation | Your previous final stance this set was Defense |
| Rules text | Coolant Loop: If your previous final stance this set was Defense: your fighter gets ATK +2. |
| Role | Defender (follow-up) |
| Stat budget | Total 21 (weak): +2 ATK when its side's previous fighter this set ended in Defense stance. |
| Synergy combinations | After a Celestial or Knight defender; Assembly Line. |
| Intended counter-play | Its order is visible from the duel history; Speed beats its Defense. |

## Signal Relay `mech_signal_relay` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 7 / 7 (total 21) |
| Strength | WEAK |
| Ability | Linked Systems |
| Category | battle-order |
| Activation | Your previous fighter this set was a Mech |
| Rules text | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| Role | All-rounder (follow-up) |
| Stat budget | Total 21 (weak): +1 to every stat after another Mech, from duel 2. |
| Synergy combinations | Assembly Line and Full Assembly; Mech Assembly tiers. |
| Intended counter-play | Its order is predictable; multi-stat curses undo it. |

## Logic Core `mech_logic_core` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 7 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Optimal Output |
| Category | stat-based |
| Activation | After stats are set, your fighter's current SPD is more than the opposing fighter's |
| Rules text | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| Role | Speedster (tactical) |
| Stat budget | Total 20 (moderate): +3 Duel Power when its SPD after every stat change is higher than the opponent's. |
| Synergy combinations | Lightning Dash, Overclock with Scrap Drone; Arcane Engine with Mage. |
| Intended counter-play | Time Snare or Heavy Fog; fast Ninjas and Spirits outpace it. |

## Power Converter `mech_power_converter` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 7 / 5 (total 19) |
| Strength | MODERATE |
| Ability | Energy Transfer |
| Category | stance-based, stat-manipulation |
| Activation | You chose Attack stance |
| Rules text | Energy Transfer: If you chose Attack stance: your fighter converts up to 3 DEF into ATK. |
| Role | Attacker (conversion) |
| Stat budget | Total 19 (moderate): in Attack stance it moves up to 3 DEF into ATK, a net +3 Duel Power there (10/4/5). |
| Synergy combinations | Adaptive Shift; Mech Assembly tiers; Salvage Crew. |
| Intended counter-play | Defense counters its Attack; DEF reductions leave less to convert. |

## Sentry Turret `mech_sentry_turret` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 8 / 5 (total 20) |
| Strength | MODERATE |
| Ability | Lock-On |
| Category | opponent-based |
| Activation | The opponent chose Speed stance |
| Rules text | Lock-On: If the opponent chose Speed stance: the opposing fighter gets SPD -3. |
| Role | Defender (anti-speed) |
| Stat budget | Total 20 (moderate; 19 in the first proposal, 29–41% of its duels): -3 SPD on an opponent in Speed stance, the stance that beats its Defense. |
| Synergy combinations | Mech Assembly tiers; Countermeasure. |
| Intended counter-play | Attack or Defense stance ignore it; Spell Shield blocks the reduction. |

## Field Engineer `mech_field_engineer` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Rebuild |
| Category | magic-amplification, previous-defeat |
| Activation | You lost the previous duel this set |
| Rules text | Rebuild: If you lost the previous duel this set: your fighter gets ATK +1, DEF +1, SPD +1; the beneficial amounts of your magic card get +1. |
| Role | Support (comeback upgrades) |
| Stat budget | Total 19 (moderate): after a lost duel +1 to every stat and +1 to the beneficial amounts of its magic card. |
| Synergy combinations | Overclock and Adaptive Shift; Arcane Engine with Mage. |
| Intended counter-play | Win before it is played; magic suppression removes half of it. |

## Signal Jammer `mech_signal_jammer` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 7 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Jamming Field |
| Category | opponent-based |
| Activation | Always (acts when the opponent has a roster synergy) |
| Rules text | Jamming Field: The opposing roster synergies are suppressed. |
| Role | Disruptor (roster synergies) |
| Stat budget | Total 20 (moderate): the opponent's faction tier and partnership are suppressed in this duel; nothing against a roster without synergies. |
| Synergy combinations | Answers same-faction formations; Necro-Engine with Undead. |
| Intended counter-play | Mixed rosters lose little; ability suppression; it is a plain 6/7/7. |

## Tactical Analyzer `mech_tactical_analyzer` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Late Calibration |
| Category | score-based |
| Activation | The duel number is at least 3 |
| Rules text | Late Calibration: If the duel number is at least 3: your fighter gets ATK +2, DEF +2. |
| Role | All-rounder (late set) |
| Stat budget | Total 19 (moderate): +2 ATK and +2 DEF from duel 3 of a set. |
| Synergy combinations | Mech Assembly tiers; Full Assembly chain in duel 3. |
| Intended counter-play | Its value comes late: force it out early or answer it with curses. |

## Assimilator `mech_assimilator` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 6 / 6 (total 18) |
| Strength | STRONG |
| Ability | Mirror Protocol |
| Category | opponent-based, stat-manipulation |
| Activation | The opposing fighter's printed ATK (DEF) is more than your fighter's |
| Rules text | Mirror Protocol: If the opposing fighter's printed ATK is more than your fighter's: your fighter's ATK becomes the opposing fighter's. If the opposing fighter's printed DEF is more than your fighter's: your fighter's DEF becomes the opposing fighter's. |
| Role | Adapter (copies the opponent) |
| Stat budget | Total 18 (strong): copies the opposing ATK and DEF when they are printed higher than its own 6, after every additive change (so it also copies the opponent's buffs). |
| Synergy combinations | Mech Assembly tiers; strongest against Dragons and Knights. |
| Intended counter-play | Send a fighter with ATK and DEF of 6 or less, or win on SPD; ability suppression. |

## Siege Frame `mech_siege_frame` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 7 / 4 (total 18) |
| Strength | STRONG |
| Ability | Adaptive Arsenal |
| Category | opponent-based |
| Activation | The opponent chose Attack stance (DEF) or Speed stance (ATK) |
| Rules text | Adaptive Arsenal: If the opponent chose Attack stance: your fighter gets DEF +4. If the opponent chose Speed stance: your fighter gets ATK +4. |
| Role | Adapter (reads the opponent's stance) |
| Stat budget | Total 18 (strong): +4 DEF against an Attack stance and +4 ATK against a Speed stance, the stats of the stances that counter them, and nothing against Defense. The first proposal (7/6/4 with +3) and the first refinement (7/7/4 with +3) won 29% and 33% of their duels under random play. |
| Synergy combinations | Mech Assembly tiers; Iron Pack with Beast. |
| Intended counter-play | Defense stance gives it nothing; its SPD 4 loses ties. |

## Omega Prototype `mech_omega_prototype` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 6 / 5 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Final Upgrade |
| Category | score-based |
| Activation | Always (grows over the set) |
| Rules text | Final Upgrade: Your fighter gets ATK +1 and +1 per duel already played this set; your fighter gets DEF +1 and +1 per duel already played this set. |
| Role | Commander (late set) |
| Stat budget | Total 16 (exceptional): +1 ATK and +1 DEF, and +1 more of each per duel already played (7/6/5 in duel 1, 11/10/5 in duel 5). |
| Synergy combinations | Overclock; Necro-Engine with Undead; the Full Assembly chain. |
| Intended counter-play | Force it out early; Defense and Speed stance against its Attack; ability suppression. |

## Colossus Zero `mech_colossus_zero` — new

| | |
|---|---|
| Faction | Mech |
| ATK / DEF / SPD | 7 / 4 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Total Conversion |
| Category | stance-based, stat-manipulation |
| Activation | Always (DEF); you chose Attack stance (conversion) |
| Rules text | Total Conversion: If you chose Attack stance: your fighter converts all SPD into ATK. Your fighter gets ATK +2, DEF +2. |
| Role | Attacker (all-in) |
| Stat budget | Total 16 (exceptional): +2 ATK and +2 DEF every duel, and in Attack stance all its SPD becomes ATK (14/6/0). The first proposal (7/4/4, +3 DEF only) won 30% of its duels: outside Attack stance it had almost nothing. |
| Synergy combinations | Adaptive Shift; Salvage Crew with Pirate; Mech Assembly tiers. |
| Intended counter-play | Defense counters its Attack; with SPD 0 it loses every tie; Time Snare leaves less to convert. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Overclock** `mech-overclock` | enhancement | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. | Upgrade: +1 ATK and +1 more per duel already played (1–5). | Below the anchor in duels 1–2, at it in duel 3, above it late; Chronomancer's ability as a card. |
| **Adaptive Shift** `mech-adaptive-shift` | enhancement | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. | Conversion: moves up to 3 SPD into ATK, then +1 ATK. | +5 Duel Power in Attack stance, +1 in Defense, -2 in Speed: an Attack-stance card the player must commit to. |
| **Countermeasure** `mech-countermeasure` | curse | Both fighters' ATK become the lower of the two; your fighter gets DEF +2. Only Mech fighters can use this card. | Tactical adjustment: both fighters' ATK become the lower of the two; +2 DEF. | Worth the ATK gap against strong attackers, nothing against weak ones; +2 DEF keeps it useful in Defense stance. |

## Synergies involving Mech

| Synergy | Structure | Rules text |
|---|---|---|
| **Mech Assembly I** `mech-assembly-i` | Mech tier I | Mech tier I: with exactly 2 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Mech Assembly II** `mech-assembly-ii` | Mech tier II | Mech tier II: with 3 or 4 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1. |
| **Mech Assembly III** `mech-assembly-iii` | Mech tier III | Mech tier III: with 5 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Salvage Crew (Pirate)** `salvage-crew-pirate` | partnership Mech–Pirate, Pirate side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets DEF +1. |
| **Salvage Crew (Mech)** `salvage-crew-mech` | partnership Mech–Pirate, Mech side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1. |
| **Arcane Engine (Mage)** `arcane-engine-mage` | partnership Mage–Mech, Mage side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Arcane Engine (Mech)** `arcane-engine-mech` | partnership Mage–Mech, Mech side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Necro-Engine (Undead)** `necro-engine-undead` | partnership Mech–Undead, Undead side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets ATK +1. |
| **Necro-Engine (Mech)** `necro-engine-mech` | partnership Mech–Undead, Mech side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Iron Pack (Beast)** `iron-pack-beast` | partnership Beast–Mech, Beast side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1. |
| **Iron Pack (Mech)** `iron-pack-mech` | partnership Beast–Mech, Mech side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Assembly Line** `assembly-line` | pair Mech → Mech | Battle order Mech → Mech: when your fighter of the previous duel of this set was a Mech and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Scrap Haul** `scrap-haul` | pair Pirate → Mech | Battle order Pirate → Mech: when your fighter of the previous duel of this set was a Pirate and this one is a Mech, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Targeting Data** `targeting-data` | pair Mech → Pirate | Battle order Mech → Pirate: when your fighter of the previous duel of this set was a Mech and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Runic Circuit** `runic-circuit` | pair Mage → Mech | Battle order Mage → Mech: when your fighter of the previous duel of this set was a Mage and this one is a Mech, whatever the result. Your fighter gets ATK +2. |
| **Calibrated Spell** `calibrated-spell` | pair Mech → Mage | Battle order Mech → Mage: when your fighter of the previous duel of this set was a Mech and this one is a Mage, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Reanimated Parts** `reanimated-parts` | pair Undead → Mech | Battle order Undead → Mech: when your fighter of the previous duel of this set was an Undead and this one is a Mech, whatever the result. Your fighter gets DEF +2. |
| **Galvanized Dead** `galvanized-dead` | pair Mech → Undead | Battle order Mech → Undead: when your fighter of the previous duel of this set was a Mech and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Iron Instinct** `iron-instinct` | pair Beast → Mech | Battle order Beast → Mech: when your fighter of the previous duel of this set was a Beast and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Cybernetic Claws** `cybernetic-claws` | pair Mech → Beast | Battle order Mech → Beast: when your fighter of the previous duel of this set was a Mech and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Full Assembly** `full-assembly` | chain Mech → Mech → Mech | Chain Mech → Mech → Mech: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mech → Mech pair. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Iron Dominion** `iron-dominion` | chain Mech → Beast → Dragon | Chain Mech → Beast → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Dragon pair. Your fighter gets ATK +2, DEF +1. |
