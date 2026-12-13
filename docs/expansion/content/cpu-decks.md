# E7 CPU decks

> **Approved by the owner on 2026-12-13 as development content (specification 0.1 E7-A4), unchanged, subject to future comprehensive balancing.** Generated from `backend/src/main/resources/content/development/dev-e5-wave4/cpu-decks.json` by `CpuDecksTest`; do not edit by hand. The decks are not part of the ruleset (its content hash is unchanged); a match pins the chosen deck's card list, so editing a deck never changes an existing match.

One legal deck (21 unique characters, 8 unique magic cards) per approved partnership: the partnership's two factions are the primary factions (at least 16 of the 21 characters), and some decks add a few cards of a third faction. Every faction is a primary faction in exactly four decks, and its four decks have four different archetypes. The CPU never knows the player's deck; a player who chooses a CPU deck knows it (decision E7-D9).

These composition conventions (at least 16 primary-faction characters, at most three factions, faction magic backed by at least four of its fighters, each archetype in three decks) belong to these prebuilt CPU decks only. They are not deck rules: player-created decks keep the unrestricted rules (21 + 8 unique cards, no composition restriction; specification 12.5). The findings recorded for E10 are in `docs/expansion/cpu/balance-backlog.md`.

## Overview

| Deck | Primary factions | Splash | Archetype | Suggested personality | Intended chain |
|---|---|---|---|---|---|
| [Wild Radiant Vanguard](#cpu-beast-celestial) `cpu-beast-celestial` | Beast + Celestial | Pirate | vanguard | Aggressive | — |
| [Wild Draconic Bulwark](#cpu-beast-dragon) `cpu-beast-dragon` | Beast + Dragon | Knight | bulwark | Defensive | — |
| [Wild Ironclad Tempest](#cpu-beast-mech) `cpu-beast-mech` | Beast + Mech | Pirate | tempo | Tactical | — |
| [Wild Corsair Concord](#cpu-beast-pirate) `cpu-beast-pirate` | Beast + Pirate | — | concord | Adaptive | — |
| [Radiant Oathbound Bulwark](#cpu-celestial-knight) `cpu-celestial-knight` | Celestial + Knight | Beast | bulwark | Defensive | — |
| [Radiant Ronin Tempest](#cpu-celestial-samurai) `cpu-celestial-samurai` | Celestial + Samurai | Ninja | tempo | Tactical | — |
| [Radiant Spectral Concord](#cpu-celestial-spirit) `cpu-celestial-spirit` | Celestial + Spirit | — | concord | Adaptive | — |
| [Infernal Draconic Vanguard](#cpu-demon-dragon) `cpu-demon-dragon` | Demon + Dragon | Beast | vanguard | Aggressive | — |
| [Infernal Arcane Bulwark](#cpu-demon-mage) `cpu-demon-mage` | Demon + Mage | Knight | bulwark | Defensive | — |
| [Infernal Shadow Tempest](#cpu-demon-ninja) `cpu-demon-ninja` | Demon + Ninja | Spirit | tempo | Tactical | — |
| [Infernal Gravebound Concord](#cpu-demon-undead) `cpu-demon-undead` | Demon + Undead | — | concord | Adaptive | — |
| [Draconic Oathbound Cascade](#cpu-dragon-knight) `cpu-dragon-knight` | Dragon + Knight | Celestial | cascade | Combo Specialist | Holy Crusade |
| [Draconic Ronin Relay](#cpu-dragon-samurai) `cpu-dragon-samurai` | Dragon + Samurai | — | relay | Combo Specialist | — |
| [Oathbound Arcane Vanguard](#cpu-knight-mage) `cpu-knight-mage` | Knight + Mage | Demon | vanguard | Aggressive | — |
| [Oathbound Ronin Countermeasure](#cpu-knight-samurai) `cpu-knight-samurai` | Knight + Samurai | Ninja | countermeasure | Tactical | — |
| [Arcane Ironclad Relay](#cpu-mage-mech) `cpu-mage-mech` | Mage + Mech | — | relay | Combo Specialist | — |
| [Arcane Spectral Countermeasure](#cpu-mage-spirit) `cpu-mage-spirit` | Mage + Spirit | Undead | countermeasure | Tactical | — |
| [Ironclad Corsair Gambit](#cpu-mech-pirate) `cpu-mech-pirate` | Mech + Pirate | Beast | gambit | Gambler | — |
| [Ironclad Gravebound Cascade](#cpu-mech-undead) `cpu-mech-undead` | Mech + Undead | Spirit | cascade | Combo Specialist | Ghost in the Machine |
| [Shadow Corsair Cascade](#cpu-ninja-pirate) `cpu-ninja-pirate` | Ninja + Pirate | Mage | cascade | Combo Specialist | Arcane Ambush |
| [Shadow Ronin Gambit](#cpu-ninja-samurai) `cpu-ninja-samurai` | Ninja + Samurai | Knight | gambit | Gambler | — |
| [Shadow Spectral Relay](#cpu-ninja-spirit) `cpu-ninja-spirit` | Ninja + Spirit | — | relay | Combo Specialist | — |
| [Corsair Gravebound Countermeasure](#cpu-pirate-undead) `cpu-pirate-undead` | Pirate + Undead | Spirit | countermeasure | Tactical | — |
| [Spectral Gravebound Gambit](#cpu-spirit-undead) `cpu-spirit-undead` | Spirit + Undead | Demon | gambit | Gambler | — |

## Primary factions

| Faction | Decks | Archetypes |
|---|---|---|
| Beast | 4 | vanguard, bulwark, tempo, concord |
| Celestial | 4 | vanguard, bulwark, tempo, concord |
| Demon | 4 | vanguard, bulwark, tempo, concord |
| Dragon | 4 | bulwark, vanguard, cascade, relay |
| Knight | 4 | bulwark, cascade, vanguard, countermeasure |
| Mage | 4 | bulwark, vanguard, relay, countermeasure |
| Mech | 4 | tempo, relay, gambit, cascade |
| Ninja | 4 | tempo, cascade, gambit, relay |
| Pirate | 4 | concord, gambit, cascade, countermeasure |
| Samurai | 4 | tempo, relay, countermeasure, gambit |
| Spirit | 4 | concord, countermeasure, relay, gambit |
| Undead | 4 | concord, cascade, countermeasure, gambit |

## <a id="cpu-beast-celestial"></a>Wild Radiant Vanguard

- **Id:** `cpu-beast-celestial`
- **Primary factions:** Beast, Celestial; splash: Pirate
- **Archetype:** vanguard
- **Suggested personality:** Aggressive
- **Theme:** An all-out offence: high-Attack fighters of Beast and Celestial, backed by attack-raising and finishing magic.
- **Strengths:** Strong Attack-stance duels and fast set wins; punishes Speed-stance play.
- **Weaknesses:** Predictable Attack habits invite Defense counters; few answers to enemy magic.
- **Intended combinations:** Lead with the strongest attacker, spend Attack enhancements on even duels, keep a strike card for the set point.

Characters by faction: Beast 9, Celestial 8, Pirate 4.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Iron Rhino** `beast_iron_rhino` | Beast | 9 | 8 | 4 | 21 | WEAK | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Wild Boar** `beast_wild_boar` | Beast | 9 | 7 | 5 | 21 | WEAK | Moonlit Rampage: If the event is tagged night: your fighter gets ATK +3, DEF +2. |
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| **Dire Jackal** `beast_dire_jackal` | Beast | 8 | 6 | 7 | 21 | WEAK | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| **Silverback** `beast_silverback` | Beast | 8 | 7 | 5 | 20 | MODERATE | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| **Howling Warg** `beast_howling_warg` | Beast | 8 | 5 | 6 | 19 | MODERATE | Raider's Howl: If your previous fighter this set was a Pirate or your previous fighter this set was a Beast: your fighter gets ATK +3. |
| **Hunting Panther** `beast_hunting_panther` | Beast | 8 | 5 | 6 | 19 | MODERATE | Stalk the Swift: If the opponent chose Speed stance: your fighter gets ATK +2, SPD +1. |
| **Sabertooth** `beast_sabertooth` | Beast | 8 | 5 | 6 | 19 | MODERATE | Frenzy: If your previous final stance this set was Attack: your fighter gets ATK +3. |
| **Sunlit Lancer** `celestial_sunlit_lancer` | Celestial | 8 | 7 | 6 | 21 | WEAK | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| **Dawn Valkyrie** `celestial_dawn_valkyrie` | Celestial | 7 | 5 | 6 | 18 | STRONG | Turn the Tide: If you are behind in the set: your fighter gets Duel Power +5. |
| **Radiant Archon** `celestial_radiant_archon` | Celestial | 7 | 6 | 5 | 18 | STRONG | Judgment: Your fighter gets ATK +2. If you lost the previous duel this set: the opposing fighter's ability is suppressed. |
| **Seraph Blade** `celestial_seraph_blade` | Celestial | 7 | 6 | 6 | 19 | MODERATE | Ward of Silence: The opposing battle-order synergy is suppressed; your fighter gets ATK +1. |
| **Dawn Acolyte** `celestial_dawn_acolyte` | Celestial | 6 | 8 | 7 | 21 | WEAK | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | Celestial | 6 | 8 | 7 | 21 | WEAK | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Star Pilgrim** `celestial_star_pilgrim` | Celestial | 6 | 7 | 8 | 21 | WEAK | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| **Temple Keeper** `celestial_temple_keeper` | Celestial | 6 | 7 | 7 | 20 | MODERATE | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| **Blackwake** `pirate_blackwake` | Pirate | 9 | 5 | 4 | 18 | STRONG | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Cutlass Brawler** `pirate_cutlass_brawler` | Pirate | 8 | 7 | 6 | 21 | WEAK | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Iron Hook** `pirate_iron_hook` | Pirate | 8 | 7 | 6 | 21 | WEAK | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Victory Rum** `pirate-victory-rum` | enhancement | Pirate | 4 of 21 | Your fighter gets ATK +2. If you won the previous duel this set: your fighter gets ATK +2. Only Pirate fighters can use this card. |
| **Pack Call** `beast-pack-call` | enhancement | Beast | 9 of 21 | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. |
| **Last Light** `celestial-last-light` | strike | Celestial | 8 of 21 | Your fighter gets Duel Power +2. If you lost the previous duel this set: your fighter gets Duel Power +3. Only Celestial fighters can use this card. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Flame Blade** `flame-blade` | enhancement | universal | 21 of 21 | Your fighter gets ATK +3. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II, Wild Pack III
- **Celestial tiers:** Heavenly Host I, Heavenly Host II, Heavenly Host III
- **Pirate tiers:** Pirate Crew I, Pirate Crew II
- **Pairs:** Blessed Hunt (Celestial → Beast); Boarding Wave (Pirate → Pirate); Feral Raid (Beast → Pirate); Grove Blessing (Beast → Celestial); Guardian Choir (Celestial → Celestial); Pack Hunt (Beast → Beast); Unleashed (Pirate → Beast)
- **Chains:** Feeding Frenzy (Beast → Pirate → Beast); Full Broadside (Pirate → Pirate → Pirate); Heavenly Chorus (Celestial → Celestial → Celestial); Stampede (Beast → Beast → Beast)
- **Partnerships:** Sacred Grove (Beast); Sacred Grove (Celestial); Wild Raiders (Beast); Wild Raiders (Pirate)

## <a id="cpu-beast-dragon"></a>Wild Draconic Bulwark

- **Id:** `cpu-beast-dragon`
- **Primary factions:** Beast, Dragon; splash: Knight
- **Archetype:** bulwark
- **Suggested personality:** Defensive
- **Theme:** A wall of high-Defense Beast and Dragon fighters with protection and curse magic to blunt the opponent.
- **Strengths:** Wins Defense-stance duels against Attack players; protection cards blank enemy magic.
- **Weaknesses:** Slow against Speed-stance play; low ceiling when the opponent avoids attacking.
- **Intended combinations:** Hold protection for the opponent's magic-heavy duels, curse its strongest revealed stat, save the best defender for duel 5.

Characters by faction: Beast 9, Dragon 8, Knight 4.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| **Den Mother** `beast_den_mother` | Beast | 6 | 8 | 6 | 20 | MODERATE | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| **Iron Rhino** `beast_iron_rhino` | Beast | 9 | 8 | 4 | 21 | WEAK | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Silverback** `beast_silverback` | Beast | 8 | 7 | 5 | 20 | MODERATE | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| **Wild Boar** `beast_wild_boar` | Beast | 9 | 7 | 5 | 21 | WEAK | Moonlit Rampage: If the event is tagged night: your fighter gets ATK +3, DEF +2. |
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Woolly Mammoth** `beast_woolly_mammoth` | Beast | 8 | 7 | 3 | 18 | STRONG | Thundering Charge: If you chose Attack stance: your fighter gets ATK ×1.5 (rounded down). |
| **Dire Jackal** `beast_dire_jackal` | Beast | 8 | 6 | 7 | 21 | WEAK | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| **Venom Serpent** `beast_venom_serpent` | Beast | 6 | 6 | 7 | 19 | MODERATE | Coil: If the opposing fighter's printed ATK is at least 7: the opposing fighter gets ATK -3. |
| **Scale Guard** `dragon_scale_guard` | Dragon | 7 | 9 | 5 | 21 | WEAK | Hardened Scales: If the opposing fighter's printed ATK is more than your fighter's: your fighter gets DEF +2. |
| **Hoard Keeper** `dragon_hoard_keeper` | Dragon | 7 | 8 | 6 | 21 | WEAK | Treasure Hoard: If you are ahead in the set: your fighter gets ATK +1, DEF +2. |
| **Ember Hatchling** `dragon_ember_hatchling` | Dragon | 8 | 7 | 6 | 21 | WEAK | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| **Jade Serpent** `dragon_jade_serpent` | Dragon | 6 | 7 | 7 | 20 | MODERATE | Victor's Coil: If you won the previous duel this set: the opposing fighter gets ATK -2, DEF -1. |
| **Bronze Dragon** `dragon_bronze_dragon` | Dragon | 8 | 7 | 4 | 19 | MODERATE | Dominance: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Arena Drake** `dragon_arena_drake` | Dragon | 7 | 6 | 7 | 20 | MODERATE | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| **Drake Rider** `dragon_drake_rider` | Dragon | 8 | 6 | 7 | 21 | WEAK | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| **Sky Wyrmling** `dragon_sky_wyrmling` | Dragon | 7 | 6 | 8 | 21 | WEAK | Tailwind: If the event is tagged weather: your fighter gets SPD +3. |
| **Iron Guard** `knight_iron_guard` | Knight | 5 | 10 | 4 | 19 | MODERATE | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| **Stone Wall** `knight_stone_wall` | Knight | 4 | 10 | 5 | 19 | MODERATE | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |
| **Bastion Warden** `knight_bastion_warden` | Knight | 5 | 9 | 4 | 18 | STRONG | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Aegis** `knight-aegis` | protection | Knight | 4 of 21 | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. |
| **Hold the Line** `knight-hold-the-line` | protection | Knight | 4 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. |
| **Savage Bite** `beast-savage-bite` | curse | Beast | 9 of 21 | The opposing fighter gets DEF -2. If you won the previous duel this set: the opposing fighter gets DEF -2. Only Beast fighters can use this card. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II, Wild Pack III
- **Dragon tiers:** Dragon Roost I, Dragon Roost II, Dragon Roost III
- **Knight tiers:** Knight Guard I, Knight Guard II
- **Pairs:** Dragon Guard (Dragon → Knight); Dragon's Pack (Dragon → Beast); Lance of the Wyrm (Knight → Dragon); Pack Hunt (Beast → Beast); Primal Roar (Beast → Dragon); Shield Wall (Knight → Knight); Wing and Claw (Dragon → Dragon)
- **Chains:** Dragonflight (Dragon → Dragon → Dragon); Stampede (Beast → Beast → Beast); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Primal Dominion (Beast); Primal Dominion (Dragon); Wyvern Riders (Dragon); Wyvern Riders (Knight)

## <a id="cpu-beast-mech"></a>Wild Ironclad Tempest

- **Id:** `cpu-beast-mech`
- **Primary factions:** Beast, Mech; splash: Pirate
- **Archetype:** tempo
- **Suggested personality:** Tactical
- **Theme:** Fast Beast and Mech fighters that win ties on Speed and use stance magic to break predictions.
- **Strengths:** Wins Speed-stance duels and ties; stance tricks spoil the opponent's counter reads.
- **Weaknesses:** Attack-stance players counter it; lower total stats than power decks.
- **Intended combinations:** Play Speed into suspected Defense, then switch stance with magic when the opponent adapts.

Characters by faction: Beast 9, Mech 8, Pirate 4.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Dire Jackal** `beast_dire_jackal` | Beast | 8 | 6 | 7 | 21 | WEAK | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| **Venom Serpent** `beast_venom_serpent` | Beast | 6 | 6 | 7 | 19 | MODERATE | Coil: If the opposing fighter's printed ATK is at least 7: the opposing fighter gets ATK -3. |
| **Den Mother** `beast_den_mother` | Beast | 6 | 8 | 6 | 20 | MODERATE | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| **Alpha Wolf** `beast_alpha_wolf` | Beast | 7 | 5 | 6 | 18 | STRONG | Pack Tactics: If you drafted at least 3 Beast fighters: your fighter gets Duel Power +5. |
| **Howling Warg** `beast_howling_warg` | Beast | 8 | 5 | 6 | 19 | MODERATE | Raider's Howl: If your previous fighter this set was a Pirate or your previous fighter this set was a Beast: your fighter gets ATK +3. |
| **Hunting Panther** `beast_hunting_panther` | Beast | 8 | 5 | 6 | 19 | MODERATE | Stalk the Swift: If the opponent chose Speed stance: your fighter gets ATK +2, SPD +1. |
| **Sabertooth** `beast_sabertooth` | Beast | 8 | 5 | 6 | 19 | MODERATE | Frenzy: If your previous final stance this set was Attack: your fighter gets ATK +3. |
| **Silverback** `beast_silverback` | Beast | 8 | 7 | 5 | 20 | MODERATE | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| **Gear Scout** `mech_gear_scout` | Mech | 6 | 7 | 8 | 21 | WEAK | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| **Scrap Drone** `mech_scrap_drone` | Mech | 7 | 6 | 8 | 21 | WEAK | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| **Logic Core** `mech_logic_core` | Mech | 6 | 7 | 7 | 20 | MODERATE | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Signal Jammer** `mech_signal_jammer` | Mech | 6 | 7 | 7 | 20 | MODERATE | Jamming Field: The opposing roster synergies are suppressed. |
| **Signal Relay** `mech_signal_relay` | Mech | 7 | 7 | 7 | 21 | WEAK | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Field Engineer** `mech_field_engineer` | Mech | 6 | 6 | 7 | 19 | MODERATE | Rebuild: If you lost the previous duel this set: your fighter gets ATK +1, DEF +1, SPD +1; the beneficial amounts of your magic card get +1. |
| **Tactical Analyzer** `mech_tactical_analyzer` | Mech | 6 | 6 | 7 | 19 | MODERATE | Late Calibration: If the duel number is at least 3: your fighter gets ATK +2, DEF +2. |
| **Rivet Trooper** `mech_rivet_trooper` | Mech | 8 | 7 | 6 | 21 | WEAK | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| **Salt Scout** `pirate_salt_scout` | Pirate | 6 | 6 | 9 | 21 | WEAK | Spyglass: If the opponent chose Defense stance: your fighter gets SPD +2. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Reef Warden** `pirate_reef_warden` | Pirate | 5 | 9 | 7 | 21 | WEAK | Undertow: Your fighter steals up to 1 SPD from the opposing fighter. |
| **Tide Raider** `pirate_tide_raider` | Pirate | 8 | 5 | 7 | 20 | MODERATE | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Feral Rage** `beast-feral-rage` | enhancement | Beast | 9 of 21 | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. |
| **Pack Call** `beast-pack-call` | enhancement | Beast | 9 of 21 | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. |
| **Adaptive Shift** `mech-adaptive-shift` | enhancement | Mech | 8 of 21 | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. |
| **Lightning Dash** `lightning-dash` | enhancement | universal | 21 of 21 | Your fighter gets SPD +3. |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Second Wind** `second-wind` | enhancement | universal | 21 of 21 | Your fighter gets SPD +1. If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II, Wild Pack III
- **Mech tiers:** Mech Assembly I, Mech Assembly II, Mech Assembly III
- **Pirate tiers:** Pirate Crew I, Pirate Crew II
- **Pairs:** Assembly Line (Mech → Mech); Boarding Wave (Pirate → Pirate); Cybernetic Claws (Mech → Beast); Feral Raid (Beast → Pirate); Iron Instinct (Beast → Mech); Pack Hunt (Beast → Beast); Scrap Haul (Pirate → Mech); Targeting Data (Mech → Pirate); Unleashed (Pirate → Beast)
- **Chains:** Feeding Frenzy (Beast → Pirate → Beast); Full Assembly (Mech → Mech → Mech); Full Broadside (Pirate → Pirate → Pirate); Stampede (Beast → Beast → Beast)
- **Partnerships:** Iron Pack (Beast); Iron Pack (Mech); Salvage Crew (Mech); Salvage Crew (Pirate); Wild Raiders (Beast); Wild Raiders (Pirate)

## <a id="cpu-beast-pirate"></a>Wild Corsair Concord

- **Id:** `cpu-beast-pirate`
- **Primary factions:** Beast, Pirate
- **Archetype:** concord
- **Suggested personality:** Adaptive
- **Theme:** A pure Beast-Pirate partnership: the strongest cards of both factions and all their faction magic.
- **Strengths:** Reliable faction tiers and both partnership bonuses; faction magic always has users.
- **Weaknesses:** Shows its factions early; faction-targeting events and curses hit most of the roster.
- **Intended combinations:** Draft three or more of one faction for its tier, alternate factions to keep both partnership bonuses.

Characters by faction: Beast 11, Pirate 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Alpha Wolf** `beast_alpha_wolf` | Beast | 7 | 5 | 6 | 18 | STRONG | Pack Tactics: If you drafted at least 3 Beast fighters: your fighter gets Duel Power +5. |
| **Den Mother** `beast_den_mother` | Beast | 6 | 8 | 6 | 20 | MODERATE | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Silverback** `beast_silverback` | Beast | 8 | 7 | 5 | 20 | MODERATE | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| **Woolly Mammoth** `beast_woolly_mammoth` | Beast | 8 | 7 | 3 | 18 | STRONG | Thundering Charge: If you chose Attack stance: your fighter gets ATK ×1.5 (rounded down). |
| **Beast King** `beast_beast_king` | Beast | 5 | 5 | 5 | 15 | EXCEPTIONAL | King of the Wild: Your fighter gets ATK +1 per Beast fighter you drafted; your fighter gets DEF +1 per Beast fighter you drafted. |
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| **Dire Jackal** `beast_dire_jackal` | Beast | 8 | 6 | 7 | 21 | WEAK | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| **Howling Warg** `beast_howling_warg` | Beast | 8 | 5 | 6 | 19 | MODERATE | Raider's Howl: If your previous fighter this set was a Pirate or your previous fighter this set was a Beast: your fighter gets ATK +3. |
| **Hunting Panther** `beast_hunting_panther` | Beast | 8 | 5 | 6 | 19 | MODERATE | Stalk the Swift: If the opponent chose Speed stance: your fighter gets ATK +2, SPD +1. |
| **Iron Rhino** `beast_iron_rhino` | Beast | 9 | 8 | 4 | 21 | WEAK | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Blackwake** `pirate_blackwake` | Pirate | 9 | 5 | 4 | 18 | STRONG | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Gold Tooth** `pirate_gold_tooth` | Pirate | 7 | 5 | 6 | 18 | STRONG | Gilded Grab: Your fighter steals up to 2 ATK from the opposing fighter. |
| **Kraken Caller** `pirate_kraken_caller` | Pirate | 6 | 4 | 6 | 16 | EXCEPTIONAL | Call of the Deep: One at random of: the opposing fighter gets ATK -4 / the opposing fighter gets DEF -4 / the opposing fighter gets SPD -4. |
| **Storm Captain** `pirate_storm_captain` | Pirate | 8 | 6 | 6 | 20 | MODERATE | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| **Tide Raider** `pirate_tide_raider` | Pirate | 8 | 5 | 7 | 20 | MODERATE | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Cutlass Brawler** `pirate_cutlass_brawler` | Pirate | 8 | 7 | 6 | 21 | WEAK | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Dread Admiral** `pirate_dread_admiral` | Pirate | 5 | 5 | 5 | 15 | EXCEPTIONAL | Dread Command: Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets ATK +1 per Pirate fighter you drafted. |
| **Harpoon Hunter** `pirate_harpoon_hunter` | Pirate | 7 | 6 | 6 | 19 | MODERATE | Harpoon: If the opposing fighter's printed SPD is at least 8: your fighter steals up to 2 SPD from the opposing fighter. |
| **Iron Hook** `pirate_iron_hook` | Pirate | 8 | 7 | 6 | 21 | WEAK | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Feral Rage** `beast-feral-rage` | enhancement | Beast | 11 of 21 | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. |
| **Pack Call** `beast-pack-call` | enhancement | Beast | 11 of 21 | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. |
| **Victory Rum** `pirate-victory-rum` | enhancement | Pirate | 10 of 21 | Your fighter gets ATK +2. If you won the previous duel this set: your fighter gets ATK +2. Only Pirate fighters can use this card. |
| **Savage Bite** `beast-savage-bite` | curse | Beast | 11 of 21 | The opposing fighter gets DEF -2. If you won the previous duel this set: the opposing fighter gets DEF -2. Only Beast fighters can use this card. |
| **Broadside** `pirate-broadside` | curse | Pirate | 10 of 21 | The opposing fighter gets Duel Power -4. Only Pirate fighters can use this card. |
| **Plunder** `pirate-plunder` | theft | Pirate | 10 of 21 | Your fighter steals up to 2 ATK from the opposing fighter. Only Pirate fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II, Wild Pack III
- **Pirate tiers:** Pirate Crew I, Pirate Crew II, Pirate Crew III
- **Pairs:** Boarding Wave (Pirate → Pirate); Feral Raid (Beast → Pirate); Pack Hunt (Beast → Beast); Unleashed (Pirate → Beast)
- **Chains:** Feeding Frenzy (Beast → Pirate → Beast); Full Broadside (Pirate → Pirate → Pirate); Stampede (Beast → Beast → Beast)
- **Partnerships:** Wild Raiders (Beast); Wild Raiders (Pirate)

## <a id="cpu-celestial-knight"></a>Radiant Oathbound Bulwark

- **Id:** `cpu-celestial-knight`
- **Primary factions:** Celestial, Knight; splash: Beast
- **Archetype:** bulwark
- **Suggested personality:** Defensive
- **Theme:** A wall of high-Defense Celestial and Knight fighters with protection and curse magic to blunt the opponent.
- **Strengths:** Wins Defense-stance duels against Attack players; protection cards blank enemy magic.
- **Weaknesses:** Slow against Speed-stance play; low ceiling when the opponent avoids attacking.
- **Intended combinations:** Hold protection for the opponent's magic-heavy duels, curse its strongest revealed stat, save the best defender for duel 5.

Characters by faction: Beast 4, Celestial 9, Knight 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Dawn Acolyte** `celestial_dawn_acolyte` | Celestial | 6 | 8 | 7 | 21 | WEAK | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | Celestial | 6 | 8 | 7 | 21 | WEAK | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Mercy Cleric** `celestial_mercy_cleric` | Celestial | 6 | 8 | 5 | 19 | MODERATE | Purification: Your fighter is protected from the next 2 harmful opposing effects of kind stat or power; your fighter gets DEF +1. |
| **Sanctum Guardian** `celestial_sanctum_guardian` | Celestial | 5 | 8 | 4 | 17 | STRONG | Wall of Faith: The opposing fighter gets no counter bonus; your fighter gets DEF +2. |
| **Star Pilgrim** `celestial_star_pilgrim` | Celestial | 6 | 7 | 8 | 21 | WEAK | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| **Sunlit Lancer** `celestial_sunlit_lancer` | Celestial | 8 | 7 | 6 | 21 | WEAK | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| **Temple Keeper** `celestial_temple_keeper` | Celestial | 6 | 7 | 7 | 20 | MODERATE | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| **Hope Bearer** `celestial_hope_bearer` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Unbroken Hope: If you lost the previous duel this set: your fighter gets Duel Power +4. |
| **Lumen Priestess** `celestial_lumen_priestess` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Blessed Rite: If you played a protection magic card or you played a enhancement magic card: your fighter gets ATK +2, DEF +1. |
| **Iron Guard** `knight_iron_guard` | Knight | 5 | 10 | 4 | 19 | MODERATE | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| **Stone Wall** `knight_stone_wall` | Knight | 4 | 10 | 5 | 19 | MODERATE | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |
| **Bastion Warden** `knight_bastion_warden` | Knight | 5 | 9 | 4 | 18 | STRONG | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| **Iron Charger** `knight_iron_charger` | Knight | 7 | 8 | 6 | 21 | WEAK | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| **Oathkeeper** `knight_oathkeeper` | Knight | 7 | 8 | 6 | 21 | WEAK | Last Stand: If the opponent has exactly 2 duel wins this set: your fighter gets ATK +2, DEF +2. |
| **Shield Maiden** `knight_shield_maiden` | Knight | 6 | 8 | 7 | 21 | WEAK | Steadfast: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Ash Paladin** `knight_ash_paladin` | Knight | 7 | 8 | 4 | 19 | MODERATE | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| **Den Mother** `beast_den_mother` | Beast | 6 | 8 | 6 | 20 | MODERATE | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| **Iron Rhino** `beast_iron_rhino` | Beast | 9 | 8 | 4 | 21 | WEAK | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Silverback** `beast_silverback` | Beast | 8 | 7 | 5 | 20 | MODERATE | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Purify** `celestial-purify` | protection | Celestial | 9 of 21 | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. |
| **Aegis** `knight-aegis` | protection | Knight | 8 of 21 | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. |
| **Hold the Line** `knight-hold-the-line` | protection | Knight | 8 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II
- **Celestial tiers:** Heavenly Host I, Heavenly Host II, Heavenly Host III
- **Knight tiers:** Knight Guard I, Knight Guard II, Knight Guard III
- **Pairs:** Blessed Hunt (Celestial → Beast); Blessed Shield (Celestial → Knight); Grove Blessing (Beast → Celestial); Guardian Choir (Celestial → Celestial); Holy Vanguard (Knight → Celestial); Pack Hunt (Beast → Beast); Shield Wall (Knight → Knight)
- **Chains:** Heavenly Chorus (Celestial → Celestial → Celestial); Stampede (Beast → Beast → Beast); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Sacred Grove (Beast); Sacred Grove (Celestial); Sacred Oath (Celestial); Sacred Oath (Knight)

## <a id="cpu-celestial-samurai"></a>Radiant Ronin Tempest

- **Id:** `cpu-celestial-samurai`
- **Primary factions:** Celestial, Samurai; splash: Ninja
- **Archetype:** tempo
- **Suggested personality:** Tactical
- **Theme:** Fast Celestial and Samurai fighters that win ties on Speed and use stance magic to break predictions.
- **Strengths:** Wins Speed-stance duels and ties; stance tricks spoil the opponent's counter reads.
- **Weaknesses:** Attack-stance players counter it; lower total stats than power decks.
- **Intended combinations:** Play Speed into suspected Defense, then switch stance with magic when the opponent adapts.

Characters by faction: Celestial 9, Ninja 4, Samurai 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Star Pilgrim** `celestial_star_pilgrim` | Celestial | 6 | 7 | 8 | 21 | WEAK | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| **Dawn Acolyte** `celestial_dawn_acolyte` | Celestial | 6 | 8 | 7 | 21 | WEAK | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | Celestial | 6 | 8 | 7 | 21 | WEAK | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Temple Keeper** `celestial_temple_keeper` | Celestial | 6 | 7 | 7 | 20 | MODERATE | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| **Sunlit Lancer** `celestial_sunlit_lancer` | Celestial | 8 | 7 | 6 | 21 | WEAK | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| **Choir Herald** `celestial_choir_herald` | Celestial | 6 | 6 | 6 | 18 | STRONG | Chorus of Light: The beneficial amounts of your synergies get +1. |
| **Dawn Valkyrie** `celestial_dawn_valkyrie` | Celestial | 7 | 5 | 6 | 18 | STRONG | Turn the Tide: If you are behind in the set: your fighter gets Duel Power +5. |
| **Hope Bearer** `celestial_hope_bearer` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Unbroken Hope: If you lost the previous duel this set: your fighter gets Duel Power +4. |
| **Lumen Priestess** `celestial_lumen_priestess` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Blessed Rite: If you played a protection magic card or you played a enhancement magic card: your fighter gets ATK +2, DEF +1. |
| **Bamboo Sentinel** `samurai_bamboo_sentinel` | Samurai | 6 | 8 | 8 | 22 | WEAK | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| **Ronin Drifter** `samurai_ronin_drifter` | Samurai | 7 | 6 | 8 | 21 | WEAK | Wandering Edge: If you chose Speed stance: the opposing fighter gets ATK -2. |
| **Blossom Duelist** `samurai_blossom_duelist` | Samurai | 8 | 7 | 7 | 22 | WEAK | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Yumi Archer** `samurai_yumi_archer` | Samurai | 7 | 4 | 8 | 19 | MODERATE | Gap in the Armor: If the opposing fighter's printed DEF is at most 6: your fighter gets ATK +3. |
| **Dojo Disciple** `samurai_dojo_disciple` | Samurai | 7 | 7 | 7 | 21 | WEAK | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| **Lantern Watch** `samurai_lantern_watch` | Samurai | 7 | 7 | 7 | 21 | WEAK | Storm Vigil: If the event is tagged weather: your fighter gets ATK +1, DEF +2. |
| **Oath Duelist** `samurai_oath_duelist` | Samurai | 7 | 6 | 7 | 20 | MODERATE | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| **Twin Sword Ronin** `samurai_twin_sword_ronin` | Samurai | 7 | 4 | 7 | 18 | STRONG | Two Heavens: If you chose Attack stance: your fighter gets ATK +2, SPD +2. |
| **Mist Runner** `ninja_mist_runner` | Ninja | 5 | 7 | 9 | 21 | WEAK | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Moon Veil** `ninja_moon_veil` | Ninja | 5 | 8 | 8 | 21 | WEAK | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Shadow Blade** `ninja_shadow_blade` | Ninja | 8 | 4 | 8 | 20 | MODERATE | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Shadow Feint** `ninja-shadow-feint` | stance | Ninja | 4 of 21 | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. |
| **Divine Blessing** `celestial-divine-blessing` | enhancement | Celestial | 9 of 21 | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. |
| **Unwavering Blade** `samurai-unwavering-blade` | enhancement | Samurai | 8 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets ATK +3. Only Samurai fighters can use this card. |
| **Lightning Dash** `lightning-dash` | enhancement | universal | 21 of 21 | Your fighter gets SPD +3. |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Second Wind** `second-wind` | enhancement | universal | 21 of 21 | Your fighter gets SPD +1. If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Celestial tiers:** Heavenly Host I, Heavenly Host II, Heavenly Host III
- **Ninja tiers:** Ninja Pack I, Ninja Pack II
- **Samurai tiers:** Samurai Dojo I, Samurai Dojo II, Samurai Dojo III
- **Pairs:** Blade Cover (Samurai → Ninja); Blessed Stance (Celestial → Samurai); Flowing Blades (Samurai → Samurai); Guarded Prayer (Samurai → Celestial); Guardian Choir (Celestial → Celestial); Opening Feint (Ninja → Samurai); Shadow Relay (Ninja → Ninja)
- **Chains:** Heavenly Chorus (Celestial → Celestial → Celestial); Hundred Shadows (Ninja → Ninja → Ninja); Thousand Cuts (Samurai → Samurai → Samurai)
- **Partnerships:** Blessed Blade (Celestial); Blessed Blade (Samurai); Silent Steel (Ninja); Silent Steel (Samurai)

## <a id="cpu-celestial-spirit"></a>Radiant Spectral Concord

- **Id:** `cpu-celestial-spirit`
- **Primary factions:** Celestial, Spirit
- **Archetype:** concord
- **Suggested personality:** Adaptive
- **Theme:** A pure Celestial-Spirit partnership: the strongest cards of both factions and all their faction magic.
- **Strengths:** Reliable faction tiers and both partnership bonuses; faction magic always has users.
- **Weaknesses:** Shows its factions early; faction-targeting events and curses hit most of the roster.
- **Intended combinations:** Draft three or more of one faction for its tier, alternate factions to keep both partnership bonuses.

Characters by faction: Celestial 11, Spirit 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Aurora Empress** `celestial_aurora_empress` | Celestial | 6 | 5 | 5 | 16 | EXCEPTIONAL | Miracle: Your fighter gets ATK +2. If you are behind in the set: your fighter gets ATK +2, DEF +2, SPD +2. |
| **Choir Herald** `celestial_choir_herald` | Celestial | 6 | 6 | 6 | 18 | STRONG | Chorus of Light: The beneficial amounts of your synergies get +1. |
| **Dawn Valkyrie** `celestial_dawn_valkyrie` | Celestial | 7 | 5 | 6 | 18 | STRONG | Turn the Tide: If you are behind in the set: your fighter gets Duel Power +5. |
| **Radiant Archon** `celestial_radiant_archon` | Celestial | 7 | 6 | 5 | 18 | STRONG | Judgment: Your fighter gets ATK +2. If you lost the previous duel this set: the opposing fighter's ability is suppressed. |
| **Seraphim** `celestial_seraphim` | Celestial | 5 | 6 | 5 | 16 | EXCEPTIONAL | Sixfold Wings: Your fighter is protected from the next 2 harmful opposing effects; your fighter gets ATK +2, DEF +1, SPD +1. |
| **Temple Keeper** `celestial_temple_keeper` | Celestial | 6 | 7 | 7 | 20 | MODERATE | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| **Dawn Acolyte** `celestial_dawn_acolyte` | Celestial | 6 | 8 | 7 | 21 | WEAK | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | Celestial | 6 | 8 | 7 | 21 | WEAK | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Hope Bearer** `celestial_hope_bearer` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Unbroken Hope: If you lost the previous duel this set: your fighter gets Duel Power +4. |
| **Lumen Priestess** `celestial_lumen_priestess` | Celestial | 6 | 7 | 6 | 19 | MODERATE | Blessed Rite: If you played a protection magic card or you played a enhancement magic card: your fighter gets ATK +2, DEF +1. |
| **Mercy Cleric** `celestial_mercy_cleric` | Celestial | 6 | 8 | 5 | 19 | MODERATE | Purification: Your fighter is protected from the next 2 harmful opposing effects of kind stat or power; your fighter gets DEF +1. |
| **Grand Illusionist** `spirit_grand_illusionist` | Spirit | 6 | 5 | 7 | 18 | STRONG | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Nine-Tailed Fox** `spirit_nine_tailed_fox` | Spirit | 5 | 4 | 7 | 16 | EXCEPTIONAL | Foxfire Illusion: The opposing fighter changes to one of the two other stances at random; your fighter gets ATK +1, DEF +1, SPD +1. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Spirit Sovereign** `spirit_spirit_sovereign` | Spirit | 5 | 5 | 6 | 16 | EXCEPTIONAL | Rebounding Soul: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; the opposing fighter's ability is suppressed. |
| **Wind Kami** `spirit_wind_kami` | Spirit | 6 | 4 | 8 | 18 | STRONG | Turning Gale: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; your fighter gets SPD +1. |
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mirror Spirit** `spirit_mirror_spirit` | Spirit | 6 | 6 | 7 | 19 | MODERATE | Reflection: The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +1. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Moon Hare** `spirit_moon_hare` | Spirit | 6 | 5 | 8 | 19 | MODERATE | Lunar Hop: If you chose Speed stance: your fighter gets DEF +2, SPD +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Divine Blessing** `celestial-divine-blessing` | enhancement | Celestial | 11 of 21 | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. |
| **Purify** `celestial-purify` | protection | Celestial | 11 of 21 | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. |
| **Phantom Ward** `spirit-phantom-ward` | protection | Spirit | 10 of 21 | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. |
| **Last Light** `celestial-last-light` | strike | Celestial | 11 of 21 | Your fighter gets Duel Power +2. If you lost the previous duel this set: your fighter gets Duel Power +3. Only Celestial fighters can use this card. |
| **Mind Fog** `spirit-mind-fog` | stance | Spirit | 10 of 21 | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. |
| **Spirit Silence** `spirit-spirit-silence` | negation | Spirit | 10 of 21 | The opposing fighter's ability is suppressed; your fighter gets SPD +1. Only Spirit fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Celestial tiers:** Heavenly Host I, Heavenly Host II, Heavenly Host III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II, Spirit Veil III
- **Pairs:** Guardian Choir (Celestial → Celestial); Haunting Procession (Spirit → Spirit); Purified Spirit (Celestial → Spirit); Spirit Light (Spirit → Celestial)
- **Chains:** Heavenly Chorus (Celestial → Celestial → Celestial); Sacred Mist (Celestial → Spirit → Celestial); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Halo and Veil (Celestial); Halo and Veil (Spirit)

## <a id="cpu-demon-dragon"></a>Infernal Draconic Vanguard

- **Id:** `cpu-demon-dragon`
- **Primary factions:** Demon, Dragon; splash: Beast
- **Archetype:** vanguard
- **Suggested personality:** Aggressive
- **Theme:** An all-out offence: high-Attack fighters of Demon and Dragon, backed by attack-raising and finishing magic.
- **Strengths:** Strong Attack-stance duels and fast set wins; punishes Speed-stance play.
- **Weaknesses:** Predictable Attack habits invite Defense counters; few answers to enemy magic.
- **Intended combinations:** Lead with the strongest attacker, spend Attack enhancements on even duels, keep a strike card for the set point.

Characters by faction: Beast 4, Demon 9, Dragon 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Imp Trickster** `demon_imp_trickster` | Demon | 9 | 4 | 8 | 21 | WEAK | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| **Cinder Fiend** `demon_cinder_fiend` | Demon | 8 | 6 | 7 | 21 | WEAK | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Blood Reaver** `demon_blood_reaver` | Demon | 8 | 4 | 7 | 19 | MODERATE | Blood Price: Your fighter gets ATK +3, DEF -2. |
| **Dread Marquis** `demon_dread_marquis` | Demon | 8 | 4 | 6 | 18 | STRONG | Price of Power: Your fighter gets Duel Power +6; your fighter gets SPD -2. |
| **Shade Cultist** `demon_shade_cultist` | Demon | 7 | 6 | 8 | 21 | WEAK | Dark Offering: If you played a curse magic card: your fighter gets ATK +3. |
| **Doom Herald** `demon_doom_herald` | Demon | 7 | 5 | 7 | 19 | MODERATE | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| **Night Terror** `demon_night_terror` | Demon | 7 | 5 | 7 | 19 | MODERATE | Feast of Shadows: If the event is tagged night or the event is tagged chaos: your fighter gets ATK +2, DEF +2. |
| **Soul Taker** `demon_soul_taker` | Demon | 7 | 4 | 7 | 18 | STRONG | Soul Siphon: Your fighter steals up to 2 DEF from the opposing fighter. |
| **Ash Wyrm** `dragon_ash_wyrm` | Dragon | 9 | 5 | 5 | 19 | MODERATE | Burning Pride: If the opposing fighter's printed ATK is at least 8: your fighter gets ATK +3. |
| **Drake Rider** `dragon_drake_rider` | Dragon | 8 | 6 | 7 | 21 | WEAK | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| **Ember Hatchling** `dragon_ember_hatchling` | Dragon | 8 | 7 | 6 | 21 | WEAK | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| **Blood Drake** `dragon_blood_drake` | Dragon | 8 | 6 | 5 | 19 | MODERATE | Reckless Fury: If you chose Attack stance: your fighter gets ATK +3, DEF -2. |
| **Bronze Dragon** `dragon_bronze_dragon` | Dragon | 8 | 7 | 4 | 19 | MODERATE | Dominance: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Flame Wyvern** `dragon_flame_wyvern` | Dragon | 8 | 5 | 6 | 19 | MODERATE | Searing Breath: The opposing fighter gets DEF -2. |
| **Sky Tyrant** `dragon_sky_tyrant` | Dragon | 8 | 6 | 4 | 18 | STRONG | Rule the Skies: The event has no effect in this duel; your fighter gets ATK +2. |
| **Arena Drake** `dragon_arena_drake` | Dragon | 7 | 6 | 7 | 20 | MODERATE | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Iron Rhino** `beast_iron_rhino` | Beast | 9 | 8 | 4 | 21 | WEAK | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Wild Boar** `beast_wild_boar` | Beast | 9 | 7 | 5 | 21 | WEAK | Moonlit Rampage: If the event is tagged night: your fighter gets ATK +3, DEF +2. |
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Pack Call** `beast-pack-call` | enhancement | Beast | 4 of 21 | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. |
| **Dragonfire** `dragon-dragonfire` | strike | Dragon | 8 of 21 | Your fighter gets Duel Power +3. If the event is a universal-stat event: your fighter gets Duel Power +2. Only Dragon fighters can use this card. |
| **Feral Rage** `beast-feral-rage` | enhancement | Beast | 4 of 21 | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Flame Blade** `flame-blade` | enhancement | universal | 21 of 21 | Your fighter gets ATK +3. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I, Wild Pack II
- **Demon tiers:** Demon Legion I, Demon Legion II, Demon Legion III
- **Dragon tiers:** Dragon Roost I, Dragon Roost II, Dragon Roost III
- **Pairs:** Dragon's Pack (Dragon → Beast); Hellfire Breath (Demon → Dragon); Hellfire Procession (Demon → Demon); Pack Hunt (Beast → Beast); Primal Roar (Beast → Dragon); Scorched Pact (Dragon → Demon); Wing and Claw (Dragon → Dragon)
- **Chains:** Dragonflight (Dragon → Dragon → Dragon); Infernal Rite (Demon → Demon → Demon); Stampede (Beast → Beast → Beast)
- **Partnerships:** Infernal Wyrm (Demon); Infernal Wyrm (Dragon); Primal Dominion (Beast); Primal Dominion (Dragon)

## <a id="cpu-demon-mage"></a>Infernal Arcane Bulwark

- **Id:** `cpu-demon-mage`
- **Primary factions:** Demon, Mage; splash: Knight
- **Archetype:** bulwark
- **Suggested personality:** Defensive
- **Theme:** A wall of high-Defense Demon and Mage fighters with protection and curse magic to blunt the opponent.
- **Strengths:** Wins Defense-stance duels against Attack players; protection cards blank enemy magic.
- **Weaknesses:** Slow against Speed-stance play; low ceiling when the opponent avoids attacking.
- **Intended combinations:** Hold protection for the opponent's magic-heavy duels, curse its strongest revealed stat, save the best defender for duel 5.

Characters by faction: Demon 9, Knight 4, Mage 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Cinder Fiend** `demon_cinder_fiend` | Demon | 8 | 6 | 7 | 21 | WEAK | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Shade Cultist** `demon_shade_cultist` | Demon | 7 | 6 | 8 | 21 | WEAK | Dark Offering: If you played a curse magic card: your fighter gets ATK +3. |
| **Chaos Imp** `demon_chaos_imp` | Demon | 6 | 6 | 7 | 19 | MODERATE | Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1. |
| **Malice Seer** `demon_malice_seer` | Demon | 6 | 6 | 7 | 19 | MODERATE | Malediction: The opposing fighter gets ATK -1, DEF -1. |
| **Pact Broker** `demon_pact_broker` | Demon | 6 | 6 | 7 | 19 | MODERATE | Infernal Bargain: Your fighter gets ATK +2, DEF -1. If you played a magic card: the beneficial amounts of your magic card get +2. |
| **Doom Herald** `demon_doom_herald` | Demon | 7 | 5 | 7 | 19 | MODERATE | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| **Night Terror** `demon_night_terror` | Demon | 7 | 5 | 7 | 19 | MODERATE | Feast of Shadows: If the event is tagged night or the event is tagged chaos: your fighter gets ATK +2, DEF +2. |
| **Abyss Lord** `demon_abyss_lord` | Demon | 6 | 5 | 5 | 16 | EXCEPTIONAL | Cursed Crown: The opposing fighter's ability is suppressed; the opposing fighter gets ATK -3. |
| **Rune Keeper** `mage_rune_keeper` | Mage | 7 | 9 | 5 | 21 | WEAK | Runic Ward: Your fighter is protected from the next harmful opposing effect. |
| **Frost Seer** `mage_frost_seer` | Mage | 7 | 8 | 4 | 19 | MODERATE | Glacial Gaze: Both fighters' SPD become the lower of the two. |
| **Battle Mage** `mage_battle_mage` | Mage | 8 | 7 | 6 | 21 | WEAK | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Ley Walker** `mage_ley_walker` | Mage | 6 | 7 | 8 | 21 | WEAK | Ley Surge: If the event is chaotic-battlefield or the event is heavy-fog: your fighter gets ATK +3. |
| **Mirror Mage** `mage_mirror_mage` | Mage | 7 | 7 | 6 | 20 | MODERATE | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Arcane Scholar** `mage_arcane_scholar` | Mage | 8 | 6 | 7 | 21 | WEAK | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Alchemist** `mage_alchemist` | Mage | 7 | 6 | 5 | 18 | STRONG | Transmute: Your fighter converts all SPD into ATK. |
| **Hex Binder** `mage_hex_binder` | Mage | 6 | 6 | 7 | 19 | MODERATE | Binding Hex: The opposing fighter's ability is suppressed. |
| **Iron Guard** `knight_iron_guard` | Knight | 5 | 10 | 4 | 19 | MODERATE | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| **Stone Wall** `knight_stone_wall` | Knight | 4 | 10 | 5 | 19 | MODERATE | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |
| **Bastion Warden** `knight_bastion_warden` | Knight | 5 | 9 | 4 | 18 | STRONG | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Aegis** `knight-aegis` | protection | Knight | 4 of 21 | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. |
| **Hold the Line** `knight-hold-the-line` | protection | Knight | 4 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. |
| **Hex of Ruin** `demon-hex-of-ruin` | curse | Demon | 9 of 21 | The opposing fighter gets ATK -2, DEF -2. Only Demon fighters can use this card. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |

Synergies the deck can reach (it still has to draft and order them):

- **Demon tiers:** Demon Legion I, Demon Legion II, Demon Legion III
- **Knight tiers:** Knight Guard I, Knight Guard II
- **Mage tiers:** Mage Circle I, Mage Circle II, Mage Circle III
- **Pairs:** Arcane Resonance (Mage → Mage); Blood Magic (Demon → Mage); Dark Ritual (Mage → Demon); Hellfire Procession (Demon → Demon); Shield Wall (Knight → Knight); Shielded Casting (Knight → Mage); Warded Charge (Mage → Knight)
- **Chains:** Grand Ritual (Mage → Mage → Mage); Infernal Rite (Demon → Demon → Demon); Spellguard Formation (Knight → Mage → Knight); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Forbidden Arts (Demon); Forbidden Arts (Mage); Warded Arcanum (Knight); Warded Arcanum (Mage)

## <a id="cpu-demon-ninja"></a>Infernal Shadow Tempest

- **Id:** `cpu-demon-ninja`
- **Primary factions:** Demon, Ninja; splash: Spirit
- **Archetype:** tempo
- **Suggested personality:** Tactical
- **Theme:** Fast Demon and Ninja fighters that win ties on Speed and use stance magic to break predictions.
- **Strengths:** Wins Speed-stance duels and ties; stance tricks spoil the opponent's counter reads.
- **Weaknesses:** Attack-stance players counter it; lower total stats than power decks.
- **Intended combinations:** Play Speed into suspected Defense, then switch stance with magic when the opponent adapts.

Characters by faction: Demon 9, Ninja 8, Spirit 4.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Imp Trickster** `demon_imp_trickster` | Demon | 9 | 4 | 8 | 21 | WEAK | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| **Shade Cultist** `demon_shade_cultist` | Demon | 7 | 6 | 8 | 21 | WEAK | Dark Offering: If you played a curse magic card: your fighter gets ATK +3. |
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Cinder Fiend** `demon_cinder_fiend` | Demon | 8 | 6 | 7 | 21 | WEAK | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Blood Reaver** `demon_blood_reaver` | Demon | 8 | 4 | 7 | 19 | MODERATE | Blood Price: Your fighter gets ATK +3, DEF -2. |
| **Chaos Imp** `demon_chaos_imp` | Demon | 6 | 6 | 7 | 19 | MODERATE | Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1. |
| **Doom Herald** `demon_doom_herald` | Demon | 7 | 5 | 7 | 19 | MODERATE | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| **Malice Seer** `demon_malice_seer` | Demon | 6 | 6 | 7 | 19 | MODERATE | Malediction: The opposing fighter gets ATK -1, DEF -1. |
| **Night Terror** `demon_night_terror` | Demon | 7 | 5 | 7 | 19 | MODERATE | Feast of Shadows: If the event is tagged night or the event is tagged chaos: your fighter gets ATK +2, DEF +2. |
| **Mist Runner** `ninja_mist_runner` | Ninja | 5 | 7 | 9 | 21 | WEAK | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Moon Veil** `ninja_moon_veil` | Ninja | 5 | 8 | 8 | 21 | WEAK | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Shadow Blade** `ninja_shadow_blade` | Ninja | 8 | 4 | 8 | 20 | MODERATE | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Storm Shuriken** `ninja_storm_shuriken` | Ninja | 7 | 6 | 8 | 21 | WEAK | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| **Smoke Dancer** `ninja_smoke_dancer` | Ninja | 6 | 5 | 8 | 19 | MODERATE | Smoke Dance: The opposing fighter changes to one of the two other stances at random. |
| **Venom Needle** `ninja_venom_needle` | Ninja | 6 | 5 | 8 | 19 | MODERATE | Paralytic Dart: The opposing fighter gets SPD -2. |
| **Ember Step** `ninja_ember_step` | Ninja | 7 | 6 | 7 | 20 | MODERATE | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Shadow Feint** `ninja-shadow-feint` | stance | Ninja | 8 of 21 | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. |
| **Mind Fog** `spirit-mind-fog` | stance | Spirit | 4 of 21 | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. |
| **Blood Pact** `demon-blood-pact` | enhancement | Demon | 9 of 21 | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. |
| **Lightning Dash** `lightning-dash` | enhancement | universal | 21 of 21 | Your fighter gets SPD +3. |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Second Wind** `second-wind` | enhancement | universal | 21 of 21 | Your fighter gets SPD +1. If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Demon tiers:** Demon Legion I, Demon Legion II, Demon Legion III
- **Ninja tiers:** Ninja Pack I, Ninja Pack II, Ninja Pack III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II
- **Pairs:** Haunting Procession (Spirit → Spirit); Hellfire Procession (Demon → Demon); Hellish Haste (Demon → Ninja); Phantom Strike (Spirit → Ninja); Poisoned Ambush (Ninja → Demon); Shadow Relay (Ninja → Ninja); Vanishing Act (Ninja → Spirit)
- **Chains:** Hundred Shadows (Ninja → Ninja → Ninja); Infernal Rite (Demon → Demon → Demon); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Shadow Pact (Demon); Shadow Pact (Ninja); Veiled Path (Ninja); Veiled Path (Spirit)

## <a id="cpu-demon-undead"></a>Infernal Gravebound Concord

- **Id:** `cpu-demon-undead`
- **Primary factions:** Demon, Undead
- **Archetype:** concord
- **Suggested personality:** Adaptive
- **Theme:** A pure Demon-Undead partnership: the strongest cards of both factions and all their faction magic.
- **Strengths:** Reliable faction tiers and both partnership bonuses; faction magic always has users.
- **Weaknesses:** Shows its factions early; faction-targeting events and curses hit most of the roster.
- **Intended combinations:** Draft three or more of one faction for its tier, alternate factions to keep both partnership bonuses.

Characters by faction: Demon 11, Undead 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Abyss Lord** `demon_abyss_lord` | Demon | 6 | 5 | 5 | 16 | EXCEPTIONAL | Cursed Crown: The opposing fighter's ability is suppressed; the opposing fighter gets ATK -3. |
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Dread Marquis** `demon_dread_marquis` | Demon | 8 | 4 | 6 | 18 | STRONG | Price of Power: Your fighter gets Duel Power +6; your fighter gets SPD -2. |
| **Soul Taker** `demon_soul_taker` | Demon | 7 | 4 | 7 | 18 | STRONG | Soul Siphon: Your fighter steals up to 2 DEF from the opposing fighter. |
| **Archfiend** `demon_archfiend` | Demon | 6 | 3 | 6 | 15 | EXCEPTIONAL | Infernal Sacrifice: Your fighter gets ATK ×2 (rounded down); your fighter gets DEF -3. |
| **Blood Reaver** `demon_blood_reaver` | Demon | 8 | 4 | 7 | 19 | MODERATE | Blood Price: Your fighter gets ATK +3, DEF -2. |
| **Chaos Imp** `demon_chaos_imp` | Demon | 6 | 6 | 7 | 19 | MODERATE | Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1. |
| **Cinder Fiend** `demon_cinder_fiend` | Demon | 8 | 6 | 7 | 21 | WEAK | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Doom Herald** `demon_doom_herald` | Demon | 7 | 5 | 7 | 19 | MODERATE | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| **Hellfire Warlock** `demon_hellfire_warlock` | Demon | 7 | 4 | 6 | 17 | STRONG | Hellfire Curse: The opposing fighter gets DEF ×0.5 (rounded down). |
| **Imp Trickster** `demon_imp_trickster` | Demon | 9 | 4 | 8 | 21 | WEAK | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| **Banshee** `undead_banshee` | Undead | 6 | 5 | 7 | 18 | STRONG | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Crypt Guard** `undead_crypt_guard` | Undead | 7 | 8 | 7 | 22 | WEAK | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Grave Warden** `undead_grave_warden` | Undead | 6 | 8 | 4 | 18 | STRONG | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| **Gravebound Champion** `undead_gravebound_champion` | Undead | 7 | 6 | 5 | 18 | STRONG | Undying Will: Unless you are ahead in the set: your fighter gets ATK +2, DEF +2; the opposing fighter gets no counter bonus. |
| **Bone Archer** `undead_bone_archer` | Undead | 8 | 6 | 7 | 21 | WEAK | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| **Death Shepherd** `undead_death_shepherd` | Undead | 5 | 5 | 5 | 15 | EXCEPTIONAL | Harvest of Years: The opposing fighter gets ATK -1 and -1 per duel already played this set; the opposing fighter gets DEF -1 and -1 per duel already played this set. |
| **Ghoul** `undead_ghoul` | Undead | 8 | 5 | 6 | 19 | MODERATE | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| **Grave Digger** `undead_grave_digger` | Undead | 7 | 8 | 6 | 21 | WEAK | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| **Lich** `undead_lich` | Undead | 5 | 6 | 4 | 15 | EXCEPTIONAL | Phylactery: Your fighter gets ATK +1 and +1 per duel you lost this set; your fighter gets DEF +1 and +1 per duel you lost this set. |
| **Necro Acolyte** `undead_necro_acolyte` | Undead | 6 | 6 | 7 | 19 | MODERATE | Grave Magic: Unless you are ahead in the set: your fighter gets ATK +2; the beneficial amounts of your magic card get +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Blood Pact** `demon-blood-pact` | enhancement | Demon | 11 of 21 | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. |
| **Raise the Fallen** `undead-raise-the-fallen` | enhancement | Undead | 10 of 21 | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. |
| **Hex of Ruin** `demon-hex-of-ruin` | curse | Demon | 11 of 21 | The opposing fighter gets ATK -2, DEF -2. Only Demon fighters can use this card. |
| **Deathless** `undead-deathless` | protection | Undead | 10 of 21 | Your fighter is protected from the next harmful opposing effect. If you are behind in the set: your fighter gets DEF +3. Only Undead fighters can use this card. |
| **Grave Chill** `undead-grave-chill` | curse | Undead | 10 of 21 | The opposing fighter gets ATK -1 and -1 per duel already played this set. Only Undead fighters can use this card. |
| **Damnation** `demon-damnation` | negation | Demon | 11 of 21 | The opposing fighter's ability is suppressed; your fighter gets ATK +2, DEF -1. Only Demon fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |

Synergies the deck can reach (it still has to draft and order them):

- **Demon tiers:** Demon Legion I, Demon Legion II, Demon Legion III
- **Undead tiers:** Undead Horde I, Undead Horde II, Undead Horde III
- **Pairs:** Endless March (Undead → Undead); Grave Offering (Undead → Demon); Hellfire Procession (Demon → Demon); Raised by Fire (Demon → Undead)
- **Chains:** Army of the Dead (Undead → Undead → Undead); Cycle of Damnation (Demon → Undead → Demon); Infernal Rite (Demon → Demon → Demon)
- **Partnerships:** Unholy Covenant (Demon); Unholy Covenant (Undead)

## <a id="cpu-dragon-knight"></a>Draconic Oathbound Cascade

- **Id:** `cpu-dragon-knight`
- **Primary factions:** Dragon, Knight; splash: Celestial
- **Archetype:** cascade
- **Suggested personality:** Combo Specialist
- **Theme:** A chain engine built around Holy Crusade: Dragon and Knight fighters played in order, with amplifying magic.
- **Strengths:** Completing the chain gives large late bonuses; battle-order abilities reward planned sequences.
- **Weaknesses:** Needs the right draft and order; a broken sequence leaves average fighters.
- **Intended combinations:** Draft the chain factions, play them in chain order, keep amplification for the chain's last duel.

Characters by faction: Celestial 5, Dragon 8, Knight 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Arena Drake** `dragon_arena_drake` | Dragon | 7 | 6 | 7 | 20 | MODERATE | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| **Drake Rider** `dragon_drake_rider` | Dragon | 8 | 6 | 7 | 21 | WEAK | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| **Ember Hatchling** `dragon_ember_hatchling` | Dragon | 8 | 7 | 6 | 21 | WEAK | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| **Hoard Keeper** `dragon_hoard_keeper` | Dragon | 7 | 8 | 6 | 21 | WEAK | Treasure Hoard: If you are ahead in the set: your fighter gets ATK +1, DEF +2. |
| **Jade Serpent** `dragon_jade_serpent` | Dragon | 6 | 7 | 7 | 20 | MODERATE | Victor's Coil: If you won the previous duel this set: the opposing fighter gets ATK -2, DEF -1. |
| **Scale Guard** `dragon_scale_guard` | Dragon | 7 | 9 | 5 | 21 | WEAK | Hardened Scales: If the opposing fighter's printed ATK is more than your fighter's: your fighter gets DEF +2. |
| **Sky Wyrmling** `dragon_sky_wyrmling` | Dragon | 7 | 6 | 8 | 21 | WEAK | Tailwind: If the event is tagged weather: your fighter gets SPD +3. |
| **Ash Wyrm** `dragon_ash_wyrm` | Dragon | 9 | 5 | 5 | 19 | MODERATE | Burning Pride: If the opposing fighter's printed ATK is at least 8: your fighter gets ATK +3. |
| **Iron Charger** `knight_iron_charger` | Knight | 7 | 8 | 6 | 21 | WEAK | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| **Sun Lancer** `knight_sun_lancer` | Knight | 8 | 7 | 5 | 20 | MODERATE | Lance Charge: If your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| **Grail Seeker** `knight_grail_seeker` | Knight | 8 | 7 | 6 | 21 | WEAK | Kingdom's Champion: If the event is knights-kingdom or the event is blood-moon: your fighter gets ATK +2. |
| **Oathkeeper** `knight_oathkeeper` | Knight | 7 | 8 | 6 | 21 | WEAK | Last Stand: If the opponent has exactly 2 duel wins this set: your fighter gets ATK +2, DEF +2. |
| **Shield Maiden** `knight_shield_maiden` | Knight | 6 | 8 | 7 | 21 | WEAK | Steadfast: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Ash Paladin** `knight_ash_paladin` | Knight | 7 | 8 | 4 | 19 | MODERATE | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Bastion Warden** `knight_bastion_warden` | Knight | 5 | 9 | 4 | 18 | STRONG | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Dawn Acolyte** `celestial_dawn_acolyte` | Celestial | 6 | 8 | 7 | 21 | WEAK | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | Celestial | 6 | 8 | 7 | 21 | WEAK | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Star Pilgrim** `celestial_star_pilgrim` | Celestial | 6 | 7 | 8 | 21 | WEAK | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| **Sunlit Lancer** `celestial_sunlit_lancer` | Celestial | 8 | 7 | 6 | 21 | WEAK | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| **Temple Keeper** `celestial_temple_keeper` | Celestial | 6 | 7 | 7 | 20 | MODERATE | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Divine Blessing** `celestial-divine-blessing` | enhancement | Celestial | 5 of 21 | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. |
| **Dragonscale** `dragon-dragonscale` | enhancement | Dragon | 8 of 21 | Your fighter gets DEF +4, SPD -1. Only Dragon fighters can use this card. |
| **Rally Banner** `knight-rally-banner` | enhancement | Knight | 8 of 21 | Your fighter gets DEF +1 and +1 per Knight fighter you drafted. Only Knight fighters can use this card. |
| **Purify** `celestial-purify` | protection | Celestial | 5 of 21 | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Celestial tiers:** Heavenly Host I, Heavenly Host II, Heavenly Host III
- **Dragon tiers:** Dragon Roost I, Dragon Roost II, Dragon Roost III
- **Knight tiers:** Knight Guard I, Knight Guard II, Knight Guard III
- **Pairs:** Blessed Shield (Celestial → Knight); Dragon Guard (Dragon → Knight); Guardian Choir (Celestial → Celestial); Holy Vanguard (Knight → Celestial); Lance of the Wyrm (Knight → Dragon); Shield Wall (Knight → Knight); Wing and Claw (Dragon → Dragon)
- **Chains:** Dragonflight (Dragon → Dragon → Dragon); Heavenly Chorus (Celestial → Celestial → Celestial); **Holy Crusade** (intended) (Celestial → Knight → Dragon); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Sacred Oath (Celestial); Sacred Oath (Knight); Wyvern Riders (Dragon); Wyvern Riders (Knight)

## <a id="cpu-dragon-samurai"></a>Draconic Ronin Relay

- **Id:** `cpu-dragon-samurai`
- **Primary factions:** Dragon, Samurai
- **Archetype:** relay
- **Suggested personality:** Combo Specialist
- **Theme:** Alternating Dragon and Samurai fighters to trigger the pair synergies in both directions every duel.
- **Strengths:** A pair bonus is available almost every duel after the first; flexible order.
- **Weaknesses:** Weak first duel; synergy suppression events hurt it.
- **Intended combinations:** Alternate Dragon and Samurai: each fighter turns on the pair bonus of the next.

Characters by faction: Dragon 11, Samurai 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Arena Drake** `dragon_arena_drake` | Dragon | 7 | 6 | 7 | 20 | MODERATE | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| **Drake Rider** `dragon_drake_rider` | Dragon | 8 | 6 | 7 | 21 | WEAK | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| **Ember Hatchling** `dragon_ember_hatchling` | Dragon | 8 | 7 | 6 | 21 | WEAK | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| **Hoard Keeper** `dragon_hoard_keeper` | Dragon | 7 | 8 | 6 | 21 | WEAK | Treasure Hoard: If you are ahead in the set: your fighter gets ATK +1, DEF +2. |
| **Jade Serpent** `dragon_jade_serpent` | Dragon | 6 | 7 | 7 | 20 | MODERATE | Victor's Coil: If you won the previous duel this set: the opposing fighter gets ATK -2, DEF -1. |
| **Scale Guard** `dragon_scale_guard` | Dragon | 7 | 9 | 5 | 21 | WEAK | Hardened Scales: If the opposing fighter's printed ATK is more than your fighter's: your fighter gets DEF +2. |
| **Sky Wyrmling** `dragon_sky_wyrmling` | Dragon | 7 | 6 | 8 | 21 | WEAK | Tailwind: If the event is tagged weather: your fighter gets SPD +3. |
| **Ash Wyrm** `dragon_ash_wyrm` | Dragon | 9 | 5 | 5 | 19 | MODERATE | Burning Pride: If the opposing fighter's printed ATK is at least 8: your fighter gets ATK +3. |
| **Blood Drake** `dragon_blood_drake` | Dragon | 8 | 6 | 5 | 19 | MODERATE | Reckless Fury: If you chose Attack stance: your fighter gets ATK +3, DEF -2. |
| **Bronze Dragon** `dragon_bronze_dragon` | Dragon | 8 | 7 | 4 | 19 | MODERATE | Dominance: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Flame Wyvern** `dragon_flame_wyvern` | Dragon | 8 | 5 | 6 | 19 | MODERATE | Searing Breath: The opposing fighter gets DEF -2. |
| **Echo Blade** `samurai_echo_blade` | Samurai | 8 | 5 | 6 | 19 | MODERATE | Echoing Steel: If your previous fighter this set was a Samurai or your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Bamboo Sentinel** `samurai_bamboo_sentinel` | Samurai | 6 | 8 | 8 | 22 | WEAK | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| **Blossom Duelist** `samurai_blossom_duelist` | Samurai | 8 | 7 | 7 | 22 | WEAK | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Dojo Disciple** `samurai_dojo_disciple` | Samurai | 7 | 7 | 7 | 21 | WEAK | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| **Lantern Watch** `samurai_lantern_watch` | Samurai | 7 | 7 | 7 | 21 | WEAK | Storm Vigil: If the event is tagged weather: your fighter gets ATK +1, DEF +2. |
| **Oath Duelist** `samurai_oath_duelist` | Samurai | 7 | 6 | 7 | 20 | MODERATE | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| **Ronin Drifter** `samurai_ronin_drifter` | Samurai | 7 | 6 | 8 | 21 | WEAK | Wandering Edge: If you chose Speed stance: the opposing fighter gets ATK -2. |
| **Clan Bannerman** `samurai_clan_bannerman` | Samurai | 6 | 7 | 6 | 19 | MODERATE | Clan Colors: If you drafted at least 3 Samurai fighters: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Parry Master** `samurai_parry_master` | Samurai | 6 | 7 | 6 | 19 | MODERATE | Turn the Blade: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus; your fighter gets Duel Power +2. |
| **Stance Master** `samurai_stance_master` | Samurai | 7 | 6 | 6 | 19 | MODERATE | Unbroken Form: Opposing effects cannot change your fighter's stance. If you chose Attack stance: your fighter gets ATK +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Dragonscale** `dragon-dragonscale` | enhancement | Dragon | 11 of 21 | Your fighter gets DEF +4, SPD -1. Only Dragon fighters can use this card. |
| **Unwavering Blade** `samurai-unwavering-blade` | enhancement | Samurai | 10 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets ATK +3. Only Samurai fighters can use this card. |
| **Perfect Parry** `samurai-perfect-parry` | protection | Samurai | 10 of 21 | The opposing fighter gets no counter bonus; your fighter gets ATK +2. Only Samurai fighters can use this card. |
| **Dragonfire** `dragon-dragonfire` | strike | Dragon | 11 of 21 | Your fighter gets Duel Power +3. If the event is a universal-stat event: your fighter gets Duel Power +2. Only Dragon fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Dragon tiers:** Dragon Roost I, Dragon Roost II, Dragon Roost III
- **Samurai tiers:** Samurai Dojo I, Samurai Dojo II, Samurai Dojo III
- **Pairs:** Dragon's Edge (Dragon → Samurai); Flowing Blades (Samurai → Samurai); Tempered Fang (Samurai → Dragon); Wing and Claw (Dragon → Dragon)
- **Chains:** Dragonflight (Dragon → Dragon → Dragon); Thousand Cuts (Samurai → Samurai → Samurai)
- **Partnerships:** Dragon Blade (Dragon); Dragon Blade (Samurai)

## <a id="cpu-knight-mage"></a>Oathbound Arcane Vanguard

- **Id:** `cpu-knight-mage`
- **Primary factions:** Knight, Mage; splash: Demon
- **Archetype:** vanguard
- **Suggested personality:** Aggressive
- **Theme:** An all-out offence: high-Attack fighters of Knight and Mage, backed by attack-raising and finishing magic.
- **Strengths:** Strong Attack-stance duels and fast set wins; punishes Speed-stance play.
- **Weaknesses:** Predictable Attack habits invite Defense counters; few answers to enemy magic.
- **Intended combinations:** Lead with the strongest attacker, spend Attack enhancements on even duels, keep a strike card for the set point.

Characters by faction: Demon 4, Knight 9, Mage 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Grail Seeker** `knight_grail_seeker` | Knight | 8 | 7 | 6 | 21 | WEAK | Kingdom's Champion: If the event is knights-kingdom or the event is blood-moon: your fighter gets ATK +2. |
| **Sun Lancer** `knight_sun_lancer` | Knight | 8 | 7 | 5 | 20 | MODERATE | Lance Charge: If your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Gate Breaker** `knight_gate_breaker` | Knight | 8 | 7 | 4 | 19 | MODERATE | Breach: If you chose Attack stance: the opposing fighter gets DEF -2. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| **Iron Charger** `knight_iron_charger` | Knight | 7 | 8 | 6 | 21 | WEAK | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| **Oathkeeper** `knight_oathkeeper` | Knight | 7 | 8 | 6 | 21 | WEAK | Last Stand: If the opponent has exactly 2 duel wins this set: your fighter gets ATK +2, DEF +2. |
| **Ash Paladin** `knight_ash_paladin` | Knight | 7 | 8 | 4 | 19 | MODERATE | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Silver Templar** `knight_silver_templar` | Knight | 7 | 8 | 4 | 19 | MODERATE | Silver Ward: The opposing magic card is suppressed. |
| **Shield Maiden** `knight_shield_maiden` | Knight | 6 | 8 | 7 | 21 | WEAK | Steadfast: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Flame Weaver** `mage_flame_weaver` | Mage | 9 | 4 | 6 | 19 | MODERATE | Kindled Spell: The beneficial amounts of your magic card get +2. |
| **Arcane Scholar** `mage_arcane_scholar` | Mage | 8 | 6 | 7 | 21 | WEAK | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Battle Mage** `mage_battle_mage` | Mage | 8 | 7 | 6 | 21 | WEAK | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Star Sage** `mage_star_sage` | Mage | 8 | 5 | 7 | 20 | MODERATE | Starfall: If you lost the previous duel this set: your fighter gets ATK +3. |
| **Storm Caller** `mage_storm_caller` | Mage | 8 | 4 | 6 | 18 | STRONG | Storm Surge: Your fighter gets ATK ×1.5 (rounded down). |
| **Mirror Mage** `mage_mirror_mage` | Mage | 7 | 7 | 6 | 20 | MODERATE | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Rune Keeper** `mage_rune_keeper` | Mage | 7 | 9 | 5 | 21 | WEAK | Runic Ward: Your fighter is protected from the next harmful opposing effect. |
| **Alchemist** `mage_alchemist` | Mage | 7 | 6 | 5 | 18 | STRONG | Transmute: Your fighter converts all SPD into ATK. |
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Imp Trickster** `demon_imp_trickster` | Demon | 9 | 4 | 8 | 21 | WEAK | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| **Cinder Fiend** `demon_cinder_fiend` | Demon | 8 | 6 | 7 | 21 | WEAK | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Blood Reaver** `demon_blood_reaver` | Demon | 8 | 4 | 7 | 19 | MODERATE | Blood Price: Your fighter gets ATK +3, DEF -2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Arcane Surge** `mage-arcane-surge` | enhancement | Mage | 8 of 21 | Your fighter gets ATK ×1.5 (rounded down). Only Mage fighters can use this card. |
| **Blood Pact** `demon-blood-pact` | enhancement | Demon | 4 of 21 | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. |
| **Rally Banner** `knight-rally-banner` | enhancement | Knight | 9 of 21 | Your fighter gets DEF +1 and +1 per Knight fighter you drafted. Only Knight fighters can use this card. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Flame Blade** `flame-blade` | enhancement | universal | 21 of 21 | Your fighter gets ATK +3. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Demon tiers:** Demon Legion I, Demon Legion II
- **Knight tiers:** Knight Guard I, Knight Guard II, Knight Guard III
- **Mage tiers:** Mage Circle I, Mage Circle II, Mage Circle III
- **Pairs:** Arcane Resonance (Mage → Mage); Blood Magic (Demon → Mage); Dark Ritual (Mage → Demon); Hellfire Procession (Demon → Demon); Shield Wall (Knight → Knight); Shielded Casting (Knight → Mage); Warded Charge (Mage → Knight)
- **Chains:** Grand Ritual (Mage → Mage → Mage); Infernal Rite (Demon → Demon → Demon); Spellguard Formation (Knight → Mage → Knight); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Forbidden Arts (Demon); Forbidden Arts (Mage); Warded Arcanum (Knight); Warded Arcanum (Mage)

## <a id="cpu-knight-samurai"></a>Oathbound Ronin Countermeasure

- **Id:** `cpu-knight-samurai`
- **Primary factions:** Knight, Samurai; splash: Ninja
- **Archetype:** countermeasure
- **Suggested personality:** Tactical
- **Theme:** Knight and Samurai fighters with an answer-heavy magic suite: negation, protection and theft.
- **Strengths:** Answers the opponent's best magic and synergy turns; strong in long sets.
- **Weaknesses:** Few direct power gains; answer cards are wasted against magic-light opponents.
- **Intended combinations:** Save negation for revealed threats, steal from high-stat fighters, protect the set-point fighter.

Characters by faction: Knight 9, Ninja 3, Samurai 9.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Bastion Warden** `knight_bastion_warden` | Knight | 5 | 9 | 4 | 18 | STRONG | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Dawn Sentinel** `knight_dawn_sentinel` | Knight | 7 | 8 | 5 | 20 | MODERATE | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| **Lionheart** `knight_lionheart` | Knight | 6 | 7 | 3 | 16 | EXCEPTIONAL | Lion's Oath: Your fighter gets DEF ×1.5 (rounded down); your fighter gets ATK +2. |
| **Sun Lancer** `knight_sun_lancer` | Knight | 8 | 7 | 5 | 20 | MODERATE | Lance Charge: If your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Ash Paladin** `knight_ash_paladin` | Knight | 7 | 8 | 4 | 19 | MODERATE | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Banner Bearer** `knight_banner_bearer` | Knight | 6 | 7 | 4 | 17 | STRONG | Rally: Your fighter gets DEF +1 per Knight fighter you drafted. |
| **Gate Breaker** `knight_gate_breaker` | Knight | 8 | 7 | 4 | 19 | MODERATE | Breach: If you chose Attack stance: the opposing fighter gets DEF -2. |
| **Grail Seeker** `knight_grail_seeker` | Knight | 8 | 7 | 6 | 21 | WEAK | Kingdom's Champion: If the event is knights-kingdom or the event is blood-moon: your fighter gets ATK +2. |
| **Iron Charger** `knight_iron_charger` | Knight | 7 | 8 | 6 | 21 | WEAK | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| **Bamboo Sentinel** `samurai_bamboo_sentinel` | Samurai | 6 | 8 | 8 | 22 | WEAK | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| **Blossom Duelist** `samurai_blossom_duelist` | Samurai | 8 | 7 | 7 | 22 | WEAK | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Kensei** `samurai_kensei` | Samurai | 7 | 4 | 5 | 16 | EXCEPTIONAL | Way of the Sword: The opposing fighter gets no counter bonus; your fighter gets ATK +3. |
| **Oath Duelist** `samurai_oath_duelist` | Samurai | 7 | 6 | 7 | 20 | MODERATE | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| **Shogun** `samurai_shogun` | Samurai | 6 | 5 | 5 | 16 | EXCEPTIONAL | Iron Decree: Opposing effects cannot change your fighter's stance; your fighter gets ATK +1 and +1 per Samurai fighter you drafted. |
| **Sword Saint** `samurai_sword_saint` | Samurai | 6 | 6 | 6 | 18 | STRONG | No-Mind: If the opponent chose Defense stance: your fighter changes to Speed stance. If the opponent chose Attack stance: your fighter changes to Defense stance. |
| **Twin Sword Ronin** `samurai_twin_sword_ronin` | Samurai | 7 | 4 | 7 | 18 | STRONG | Two Heavens: If you chose Attack stance: your fighter gets ATK +2, SPD +2. |
| **Clan Bannerman** `samurai_clan_bannerman` | Samurai | 6 | 7 | 6 | 19 | MODERATE | Clan Colors: If you drafted at least 3 Samurai fighters: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Dojo Disciple** `samurai_dojo_disciple` | Samurai | 7 | 7 | 7 | 21 | WEAK | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| **Ember Step** `ninja_ember_step` | Ninja | 7 | 6 | 7 | 20 | MODERATE | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Jade Viper** `ninja_jade_viper` | Ninja | 7 | 4 | 7 | 18 | STRONG | Venom Bite: Your fighter steals up to 2 SPD from the opposing fighter. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Aegis** `knight-aegis` | protection | Knight | 9 of 21 | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. |
| **Hold the Line** `knight-hold-the-line` | protection | Knight | 9 of 21 | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. |
| **Perfect Parry** `samurai-perfect-parry` | protection | Samurai | 9 of 21 | The opposing fighter gets no counter bonus; your fighter gets ATK +2. Only Samurai fighters can use this card. |
| **Silencing Seal** `silencing-seal` | negation | universal | 21 of 21 | The opposing fighter's ability is suppressed. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Siphon** `siphon` | theft | universal | 21 of 21 | Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets DEF -1. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |

Synergies the deck can reach (it still has to draft and order them):

- **Knight tiers:** Knight Guard I, Knight Guard II, Knight Guard III
- **Ninja tiers:** Ninja Pack I, Ninja Pack II
- **Samurai tiers:** Samurai Dojo I, Samurai Dojo II, Samurai Dojo III
- **Pairs:** Blade Cover (Samurai → Ninja); Flowing Blades (Samurai → Samurai); Guarded Strike (Knight → Samurai); Honor Guard (Samurai → Knight); Opening Feint (Ninja → Samurai); Shadow Relay (Ninja → Ninja); Shield Wall (Knight → Knight)
- **Chains:** Hundred Shadows (Ninja → Ninja → Ninja); Thousand Cuts (Samurai → Samurai → Samurai); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Code of Honor (Knight); Code of Honor (Samurai); Silent Steel (Ninja); Silent Steel (Samurai)

## <a id="cpu-mage-mech"></a>Arcane Ironclad Relay

- **Id:** `cpu-mage-mech`
- **Primary factions:** Mage, Mech
- **Archetype:** relay
- **Suggested personality:** Combo Specialist
- **Theme:** Alternating Mage and Mech fighters to trigger the pair synergies in both directions every duel.
- **Strengths:** A pair bonus is available almost every duel after the first; flexible order.
- **Weaknesses:** Weak first duel; synergy suppression events hurt it.
- **Intended combinations:** Alternate Mage and Mech: each fighter turns on the pair bonus of the next.

Characters by faction: Mage 11, Mech 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Arcane Scholar** `mage_arcane_scholar` | Mage | 8 | 6 | 7 | 21 | WEAK | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Battle Mage** `mage_battle_mage` | Mage | 8 | 7 | 6 | 21 | WEAK | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Ley Walker** `mage_ley_walker` | Mage | 6 | 7 | 8 | 21 | WEAK | Ley Surge: If the event is chaotic-battlefield or the event is heavy-fog: your fighter gets ATK +3. |
| **Mirror Mage** `mage_mirror_mage` | Mage | 7 | 7 | 6 | 20 | MODERATE | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Rune Keeper** `mage_rune_keeper` | Mage | 7 | 9 | 5 | 21 | WEAK | Runic Ward: Your fighter is protected from the next harmful opposing effect. |
| **Star Sage** `mage_star_sage` | Mage | 8 | 5 | 7 | 20 | MODERATE | Starfall: If you lost the previous duel this set: your fighter gets ATK +3. |
| **Alchemist** `mage_alchemist` | Mage | 7 | 6 | 5 | 18 | STRONG | Transmute: Your fighter converts all SPD into ATK. |
| **Flame Weaver** `mage_flame_weaver` | Mage | 9 | 4 | 6 | 19 | MODERATE | Kindled Spell: The beneficial amounts of your magic card get +2. |
| **Frost Seer** `mage_frost_seer` | Mage | 7 | 8 | 4 | 19 | MODERATE | Glacial Gaze: Both fighters' SPD become the lower of the two. |
| **Hex Binder** `mage_hex_binder` | Mage | 6 | 6 | 7 | 19 | MODERATE | Binding Hex: The opposing fighter's ability is suppressed. |
| **Null Weaver** `mage_null_weaver` | Mage | 7 | 6 | 6 | 19 | MODERATE | Nullify: The opposing magic card is suppressed. |
| **Signal Relay** `mech_signal_relay` | Mech | 7 | 7 | 7 | 21 | WEAK | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Steam Golem** `mech_steam_golem` | Mech | 7 | 9 | 5 | 21 | WEAK | Coolant Loop: If your previous final stance this set was Defense: your fighter gets ATK +2. |
| **Gear Scout** `mech_gear_scout` | Mech | 6 | 7 | 8 | 21 | WEAK | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| **Logic Core** `mech_logic_core` | Mech | 6 | 7 | 7 | 20 | MODERATE | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Rivet Trooper** `mech_rivet_trooper` | Mech | 8 | 7 | 6 | 21 | WEAK | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| **Scrap Drone** `mech_scrap_drone` | Mech | 7 | 6 | 8 | 21 | WEAK | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| **Sentry Turret** `mech_sentry_turret` | Mech | 7 | 8 | 5 | 20 | MODERATE | Lock-On: If the opponent chose Speed stance: the opposing fighter gets SPD -3. |
| **Signal Jammer** `mech_signal_jammer` | Mech | 6 | 7 | 7 | 20 | MODERATE | Jamming Field: The opposing roster synergies are suppressed. |
| **Assimilator** `mech_assimilator` | Mech | 6 | 6 | 6 | 18 | STRONG | Mirror Protocol: If the opposing fighter's printed ATK is more than your fighter's: your fighter's ATK becomes the opposing fighter's. If the opposing fighter's printed DEF is more than your fighter's: your fighter's DEF becomes the opposing fighter's. |
| **Field Engineer** `mech_field_engineer` | Mech | 6 | 6 | 7 | 19 | MODERATE | Rebuild: If you lost the previous duel this set: your fighter gets ATK +1, DEF +1, SPD +1; the beneficial amounts of your magic card get +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Arcane Surge** `mage-arcane-surge` | enhancement | Mage | 11 of 21 | Your fighter gets ATK ×1.5 (rounded down). Only Mage fighters can use this card. |
| **Adaptive Shift** `mech-adaptive-shift` | enhancement | Mech | 10 of 21 | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. |
| **Overclock** `mech-overclock` | enhancement | Mech | 10 of 21 | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. |
| **Counterspell** `mage-counterspell` | negation | Mage | 11 of 21 | The opposing magic card is suppressed; your fighter gets ATK +1. Only Mage fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Mage tiers:** Mage Circle I, Mage Circle II, Mage Circle III
- **Mech tiers:** Mech Assembly I, Mech Assembly II, Mech Assembly III
- **Pairs:** Arcane Resonance (Mage → Mage); Assembly Line (Mech → Mech); Calibrated Spell (Mech → Mage); Runic Circuit (Mage → Mech)
- **Chains:** Full Assembly (Mech → Mech → Mech); Grand Ritual (Mage → Mage → Mage)
- **Partnerships:** Arcane Engine (Mage); Arcane Engine (Mech)

## <a id="cpu-mage-spirit"></a>Arcane Spectral Countermeasure

- **Id:** `cpu-mage-spirit`
- **Primary factions:** Mage, Spirit; splash: Undead
- **Archetype:** countermeasure
- **Suggested personality:** Tactical
- **Theme:** Mage and Spirit fighters with an answer-heavy magic suite: negation, protection and theft.
- **Strengths:** Answers the opponent's best magic and synergy turns; strong in long sets.
- **Weaknesses:** Few direct power gains; answer cards are wasted against magic-light opponents.
- **Intended combinations:** Save negation for revealed threats, steal from high-stat fighters, protect the set-point fighter.

Characters by faction: Mage 9, Spirit 9, Undead 3.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Alchemist** `mage_alchemist` | Mage | 7 | 6 | 5 | 18 | STRONG | Transmute: Your fighter converts all SPD into ATK. |
| **Archmage** `mage_archmage` | Mage | 7 | 5 | 4 | 16 | EXCEPTIONAL | Archmage's Focus: Your fighter gets ATK +2, DEF +2; the beneficial amounts of your magic card get +2. |
| **Mirror Mage** `mage_mirror_mage` | Mage | 7 | 7 | 6 | 20 | MODERATE | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Star Sage** `mage_star_sage` | Mage | 8 | 5 | 7 | 20 | MODERATE | Starfall: If you lost the previous duel this set: your fighter gets ATK +3. |
| **Storm Caller** `mage_storm_caller` | Mage | 8 | 4 | 6 | 18 | STRONG | Storm Surge: Your fighter gets ATK ×1.5 (rounded down). |
| **Arcane Scholar** `mage_arcane_scholar` | Mage | 8 | 6 | 7 | 21 | WEAK | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Battle Mage** `mage_battle_mage` | Mage | 8 | 7 | 6 | 21 | WEAK | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Chronomancer** `mage_chronomancer` | Mage | 6 | 5 | 6 | 17 | STRONG | Time Twist: Your fighter gets ATK +1 and +1 per duel already played this set. |
| **Flame Weaver** `mage_flame_weaver` | Mage | 9 | 4 | 6 | 19 | MODERATE | Kindled Spell: The beneficial amounts of your magic card get +2. |
| **Grand Illusionist** `spirit_grand_illusionist` | Spirit | 6 | 5 | 7 | 18 | STRONG | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Nine-Tailed Fox** `spirit_nine_tailed_fox` | Spirit | 5 | 4 | 7 | 16 | EXCEPTIONAL | Foxfire Illusion: The opposing fighter changes to one of the two other stances at random; your fighter gets ATK +1, DEF +1, SPD +1. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Spirit Sovereign** `spirit_spirit_sovereign` | Spirit | 5 | 5 | 6 | 16 | EXCEPTIONAL | Rebounding Soul: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; the opposing fighter's ability is suppressed. |
| **Wind Kami** `spirit_wind_kami` | Spirit | 6 | 4 | 8 | 18 | STRONG | Turning Gale: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; your fighter gets SPD +1. |
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mirror Spirit** `spirit_mirror_spirit` | Spirit | 6 | 6 | 7 | 19 | MODERATE | Reflection: The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +1. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Banshee** `undead_banshee` | Undead | 6 | 5 | 7 | 18 | STRONG | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Crypt Guard** `undead_crypt_guard` | Undead | 7 | 8 | 7 | 22 | WEAK | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Grave Warden** `undead_grave_warden` | Undead | 6 | 8 | 4 | 18 | STRONG | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Counterspell** `mage-counterspell` | negation | Mage | 9 of 21 | The opposing magic card is suppressed; your fighter gets ATK +1. Only Mage fighters can use this card. |
| **Spirit Silence** `spirit-spirit-silence` | negation | Spirit | 9 of 21 | The opposing fighter's ability is suppressed; your fighter gets SPD +1. Only Spirit fighters can use this card. |
| **Phantom Ward** `spirit-phantom-ward` | protection | Spirit | 9 of 21 | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. |
| **Silencing Seal** `silencing-seal` | negation | universal | 21 of 21 | The opposing fighter's ability is suppressed. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Siphon** `siphon` | theft | universal | 21 of 21 | Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets DEF -1. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |

Synergies the deck can reach (it still has to draft and order them):

- **Mage tiers:** Mage Circle I, Mage Circle II, Mage Circle III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II, Spirit Veil III
- **Undead tiers:** Undead Horde I, Undead Horde II
- **Pairs:** Arcane Resonance (Mage → Mage); Endless March (Undead → Undead); Ethereal Focus (Spirit → Mage); Haunted Grave (Spirit → Undead); Haunting Procession (Spirit → Spirit); Restless Dead (Undead → Spirit); Spirit Binding (Mage → Spirit)
- **Chains:** Army of the Dead (Undead → Undead → Undead); Grand Ritual (Mage → Mage → Mage); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Astral Weave (Mage); Astral Weave (Spirit); Restless Souls (Spirit); Restless Souls (Undead)

## <a id="cpu-mech-pirate"></a>Ironclad Corsair Gambit

- **Id:** `cpu-mech-pirate`
- **Primary factions:** Mech, Pirate; splash: Beast
- **Archetype:** gambit
- **Suggested personality:** Gambler
- **Theme:** High-peak Mech and Pirate fighters and random-outcome magic that can swing any duel.
- **Strengths:** High ceilings and swingy effects can steal duels from stronger rosters.
- **Weaknesses:** Inconsistent; random outcomes can backfire at the set point.
- **Intended combinations:** Use random-outcome magic when behind, play peak stances, take high-risk events.

Characters by faction: Beast 2, Mech 10, Pirate 9.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Steam Golem** `mech_steam_golem` | Mech | 7 | 9 | 5 | 21 | WEAK | Coolant Loop: If your previous final stance this set was Defense: your fighter gets ATK +2. |
| **Gear Scout** `mech_gear_scout` | Mech | 6 | 7 | 8 | 21 | WEAK | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| **Rivet Trooper** `mech_rivet_trooper` | Mech | 8 | 7 | 6 | 21 | WEAK | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| **Scrap Drone** `mech_scrap_drone` | Mech | 7 | 6 | 8 | 21 | WEAK | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| **Sentry Turret** `mech_sentry_turret` | Mech | 7 | 8 | 5 | 20 | MODERATE | Lock-On: If the opponent chose Speed stance: the opposing fighter gets SPD -3. |
| **Logic Core** `mech_logic_core` | Mech | 6 | 7 | 7 | 20 | MODERATE | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Signal Jammer** `mech_signal_jammer` | Mech | 6 | 7 | 7 | 20 | MODERATE | Jamming Field: The opposing roster synergies are suppressed. |
| **Signal Relay** `mech_signal_relay` | Mech | 7 | 7 | 7 | 21 | WEAK | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Field Engineer** `mech_field_engineer` | Mech | 6 | 6 | 7 | 19 | MODERATE | Rebuild: If you lost the previous duel this set: your fighter gets ATK +1, DEF +1, SPD +1; the beneficial amounts of your magic card get +1. |
| **Power Converter** `mech_power_converter` | Mech | 7 | 7 | 5 | 19 | MODERATE | Energy Transfer: If you chose Attack stance: your fighter converts up to 3 DEF into ATK. |
| **Reef Warden** `pirate_reef_warden` | Pirate | 5 | 9 | 7 | 21 | WEAK | Undertow: Your fighter steals up to 1 SPD from the opposing fighter. |
| **Salt Scout** `pirate_salt_scout` | Pirate | 6 | 6 | 9 | 21 | WEAK | Spyglass: If the opponent chose Defense stance: your fighter gets SPD +2. |
| **Blackwake** `pirate_blackwake` | Pirate | 9 | 5 | 4 | 18 | STRONG | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Cutlass Brawler** `pirate_cutlass_brawler` | Pirate | 8 | 7 | 6 | 21 | WEAK | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Iron Hook** `pirate_iron_hook` | Pirate | 8 | 7 | 6 | 21 | WEAK | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |
| **Storm Captain** `pirate_storm_captain` | Pirate | 8 | 6 | 6 | 20 | MODERATE | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| **Tide Raider** `pirate_tide_raider` | Pirate | 8 | 5 | 7 | 20 | MODERATE | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| **Gold Tooth** `pirate_gold_tooth` | Pirate | 7 | 5 | 6 | 18 | STRONG | Gilded Grab: Your fighter steals up to 2 ATK from the opposing fighter. |
| **Grey Wolf** `beast_grey_wolf` | Beast | 9 | 6 | 7 | 22 | WEAK | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Cave Bear** `beast_cave_bear` | Beast | 8 | 9 | 4 | 21 | WEAK | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Adaptive Shift** `mech-adaptive-shift` | enhancement | Mech | 10 of 21 | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. |
| **Countermeasure** `mech-countermeasure` | curse | Mech | 10 of 21 | Both fighters' ATK become the lower of the two; your fighter gets DEF +2. Only Mech fighters can use this card. |
| **Overclock** `mech-overclock` | enhancement | Mech | 10 of 21 | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Beast tiers:** Wild Pack I
- **Mech tiers:** Mech Assembly I, Mech Assembly II, Mech Assembly III
- **Pirate tiers:** Pirate Crew I, Pirate Crew II, Pirate Crew III
- **Pairs:** Assembly Line (Mech → Mech); Boarding Wave (Pirate → Pirate); Cybernetic Claws (Mech → Beast); Feral Raid (Beast → Pirate); Iron Instinct (Beast → Mech); Pack Hunt (Beast → Beast); Scrap Haul (Pirate → Mech); Targeting Data (Mech → Pirate); Unleashed (Pirate → Beast)
- **Chains:** Feeding Frenzy (Beast → Pirate → Beast); Full Assembly (Mech → Mech → Mech); Full Broadside (Pirate → Pirate → Pirate); Stampede (Beast → Beast → Beast)
- **Partnerships:** Iron Pack (Beast); Iron Pack (Mech); Salvage Crew (Mech); Salvage Crew (Pirate); Wild Raiders (Beast); Wild Raiders (Pirate)

## <a id="cpu-mech-undead"></a>Ironclad Gravebound Cascade

- **Id:** `cpu-mech-undead`
- **Primary factions:** Mech, Undead; splash: Spirit
- **Archetype:** cascade
- **Suggested personality:** Combo Specialist
- **Theme:** A chain engine built around Ghost in the Machine: Mech and Undead fighters played in order, with amplifying magic.
- **Strengths:** Completing the chain gives large late bonuses; battle-order abilities reward planned sequences.
- **Weaknesses:** Needs the right draft and order; a broken sequence leaves average fighters.
- **Intended combinations:** Draft the chain factions, play them in chain order, keep amplification for the chain's last duel.

Characters by faction: Mech 8, Spirit 5, Undead 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Signal Relay** `mech_signal_relay` | Mech | 7 | 7 | 7 | 21 | WEAK | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Steam Golem** `mech_steam_golem` | Mech | 7 | 9 | 5 | 21 | WEAK | Coolant Loop: If your previous final stance this set was Defense: your fighter gets ATK +2. |
| **Gear Scout** `mech_gear_scout` | Mech | 6 | 7 | 8 | 21 | WEAK | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| **Logic Core** `mech_logic_core` | Mech | 6 | 7 | 7 | 20 | MODERATE | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Rivet Trooper** `mech_rivet_trooper` | Mech | 8 | 7 | 6 | 21 | WEAK | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| **Scrap Drone** `mech_scrap_drone` | Mech | 7 | 6 | 8 | 21 | WEAK | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| **Sentry Turret** `mech_sentry_turret` | Mech | 7 | 8 | 5 | 20 | MODERATE | Lock-On: If the opponent chose Speed stance: the opposing fighter gets SPD -3. |
| **Signal Jammer** `mech_signal_jammer` | Mech | 6 | 7 | 7 | 20 | MODERATE | Jamming Field: The opposing roster synergies are suppressed. |
| **Crypt Guard** `undead_crypt_guard` | Undead | 7 | 8 | 7 | 22 | WEAK | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Bone Archer** `undead_bone_archer` | Undead | 8 | 6 | 7 | 21 | WEAK | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| **Grave Digger** `undead_grave_digger` | Undead | 7 | 8 | 6 | 21 | WEAK | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| **Restless Shade** `undead_restless_shade` | Undead | 6 | 7 | 8 | 21 | WEAK | Lingering Chill: The opposing fighter gets SPD -1 per duel already played this set. |
| **Skeleton Sentry** `undead_skeleton_sentry` | Undead | 6 | 8 | 7 | 21 | WEAK | Rattling Guard: If you chose Defense stance: the opposing fighter gets SPD -2. |
| **Banshee** `undead_banshee` | Undead | 6 | 5 | 7 | 18 | STRONG | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Ghoul** `undead_ghoul` | Undead | 8 | 5 | 6 | 19 | MODERATE | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| **Grave Warden** `undead_grave_warden` | Undead | 6 | 8 | 4 | 18 | STRONG | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Whispering Shade** `spirit_whispering_shade` | Spirit | 7 | 6 | 8 | 21 | WEAK | Muffled Curse: If the opponent played a curse magic card: the opposing magic card is suppressed. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Adaptive Shift** `mech-adaptive-shift` | enhancement | Mech | 8 of 21 | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. |
| **Overclock** `mech-overclock` | enhancement | Mech | 8 of 21 | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. |
| **Raise the Fallen** `undead-raise-the-fallen` | enhancement | Undead | 8 of 21 | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. |
| **Phantom Ward** `spirit-phantom-ward` | protection | Spirit | 5 of 21 | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Mech tiers:** Mech Assembly I, Mech Assembly II, Mech Assembly III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II, Spirit Veil III
- **Undead tiers:** Undead Horde I, Undead Horde II, Undead Horde III
- **Pairs:** Assembly Line (Mech → Mech); Endless March (Undead → Undead); Galvanized Dead (Mech → Undead); Haunted Grave (Spirit → Undead); Haunting Procession (Spirit → Spirit); Reanimated Parts (Undead → Mech); Restless Dead (Undead → Spirit)
- **Chains:** Army of the Dead (Undead → Undead → Undead); Full Assembly (Mech → Mech → Mech); **Ghost in the Machine** (intended) (Spirit → Undead → Mech); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Necro-Engine (Mech); Necro-Engine (Undead); Restless Souls (Spirit); Restless Souls (Undead)

## <a id="cpu-ninja-pirate"></a>Shadow Corsair Cascade

- **Id:** `cpu-ninja-pirate`
- **Primary factions:** Ninja, Pirate; splash: Mage
- **Archetype:** cascade
- **Suggested personality:** Combo Specialist
- **Theme:** A chain engine built around Arcane Ambush: Ninja and Pirate fighters played in order, with amplifying magic.
- **Strengths:** Completing the chain gives large late bonuses; battle-order abilities reward planned sequences.
- **Weaknesses:** Needs the right draft and order; a broken sequence leaves average fighters.
- **Intended combinations:** Draft the chain factions, play them in chain order, keep amplification for the chain's last duel.

Characters by faction: Mage 5, Ninja 8, Pirate 8.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Shadow Blade** `ninja_shadow_blade` | Ninja | 8 | 4 | 8 | 20 | MODERATE | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Ember Step** `ninja_ember_step` | Ninja | 7 | 6 | 7 | 20 | MODERATE | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Kage Master** `ninja_kage_master` | Ninja | 6 | 3 | 6 | 15 | EXCEPTIONAL | Shadow Army: Your fighter gets SPD +1 per Ninja fighter you drafted. If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Mist Runner** `ninja_mist_runner` | Ninja | 5 | 7 | 9 | 21 | WEAK | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Moon Veil** `ninja_moon_veil` | Ninja | 5 | 8 | 8 | 21 | WEAK | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Steel Leaf** `ninja_steel_leaf` | Ninja | 7 | 7 | 7 | 21 | WEAK | Leaf Guard: If the opponent chose Attack stance: your fighter gets DEF +2. |
| **Storm Shuriken** `ninja_storm_shuriken` | Ninja | 7 | 6 | 8 | 21 | WEAK | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| **Tide Raider** `pirate_tide_raider` | Pirate | 8 | 5 | 7 | 20 | MODERATE | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Cutlass Brawler** `pirate_cutlass_brawler` | Pirate | 8 | 7 | 6 | 21 | WEAK | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Iron Hook** `pirate_iron_hook` | Pirate | 8 | 7 | 6 | 21 | WEAK | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |
| **Reef Warden** `pirate_reef_warden` | Pirate | 5 | 9 | 7 | 21 | WEAK | Undertow: Your fighter steals up to 1 SPD from the opposing fighter. |
| **Salt Scout** `pirate_salt_scout` | Pirate | 6 | 6 | 9 | 21 | WEAK | Spyglass: If the opponent chose Defense stance: your fighter gets SPD +2. |
| **Storm Captain** `pirate_storm_captain` | Pirate | 8 | 6 | 6 | 20 | MODERATE | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| **Blackwake** `pirate_blackwake` | Pirate | 9 | 5 | 4 | 18 | STRONG | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Arcane Scholar** `mage_arcane_scholar` | Mage | 8 | 6 | 7 | 21 | WEAK | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Battle Mage** `mage_battle_mage` | Mage | 8 | 7 | 6 | 21 | WEAK | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Ley Walker** `mage_ley_walker` | Mage | 6 | 7 | 8 | 21 | WEAK | Ley Surge: If the event is chaotic-battlefield or the event is heavy-fog: your fighter gets ATK +3. |
| **Mirror Mage** `mage_mirror_mage` | Mage | 7 | 7 | 6 | 20 | MODERATE | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Rune Keeper** `mage_rune_keeper` | Mage | 7 | 9 | 5 | 21 | WEAK | Runic Ward: Your fighter is protected from the next harmful opposing effect. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Arcane Surge** `mage-arcane-surge` | enhancement | Mage | 5 of 21 | Your fighter gets ATK ×1.5 (rounded down). Only Mage fighters can use this card. |
| **Victory Rum** `pirate-victory-rum` | enhancement | Pirate | 8 of 21 | Your fighter gets ATK +2. If you won the previous duel this set: your fighter gets ATK +2. Only Pirate fighters can use this card. |
| **Smoke Screen** `ninja-smoke-screen` | protection | Ninja | 8 of 21 | The opposing fighter gets no counter bonus; your fighter gets DEF +2. Only Ninja fighters can use this card. |
| **Counterspell** `mage-counterspell` | negation | Mage | 5 of 21 | The opposing magic card is suppressed; your fighter gets ATK +1. Only Mage fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Mage tiers:** Mage Circle I, Mage Circle II, Mage Circle III
- **Ninja tiers:** Ninja Pack I, Ninja Pack II, Ninja Pack III
- **Pirate tiers:** Pirate Crew I, Pirate Crew II, Pirate Crew III
- **Pairs:** Arcane Resonance (Mage → Mage); Boarding Wave (Pirate → Pirate); Shadow Relay (Ninja → Ninja); Surprise Raid (Ninja → Pirate); Tide Ambush (Pirate → Ninja)
- **Chains:** **Arcane Ambush** (intended) (Mage → Ninja → Pirate); Full Broadside (Pirate → Pirate → Pirate); Grand Ritual (Mage → Mage → Mage); Hit and Run (Ninja → Pirate → Ninja); Hundred Shadows (Ninja → Ninja → Ninja)
- **Partnerships:** Raiders' Accord (Ninja); Raiders' Accord (Pirate)

## <a id="cpu-ninja-samurai"></a>Shadow Ronin Gambit

- **Id:** `cpu-ninja-samurai`
- **Primary factions:** Ninja, Samurai; splash: Knight
- **Archetype:** gambit
- **Suggested personality:** Gambler
- **Theme:** High-peak Ninja and Samurai fighters and random-outcome magic that can swing any duel.
- **Strengths:** High ceilings and swingy effects can steal duels from stronger rosters.
- **Weaknesses:** Inconsistent; random outcomes can backfire at the set point.
- **Intended combinations:** Use random-outcome magic when behind, play peak stances, take high-risk events.

Characters by faction: Knight 2, Ninja 10, Samurai 9.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Mist Runner** `ninja_mist_runner` | Ninja | 5 | 7 | 9 | 21 | WEAK | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Silent Fang** `ninja_silent_fang` | Ninja | 9 | 2 | 7 | 18 | STRONG | Silent Kill: If your fighter's printed SPD is more than the opposing fighter's: your fighter gets Duel Power +4. |
| **Moon Veil** `ninja_moon_veil` | Ninja | 5 | 8 | 8 | 21 | WEAK | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Shadow Blade** `ninja_shadow_blade` | Ninja | 8 | 4 | 8 | 20 | MODERATE | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Storm Shuriken** `ninja_storm_shuriken` | Ninja | 7 | 6 | 8 | 21 | WEAK | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| **Smoke Dancer** `ninja_smoke_dancer` | Ninja | 6 | 5 | 8 | 19 | MODERATE | Smoke Dance: The opposing fighter changes to one of the two other stances at random. |
| **Twin Kunai** `ninja_twin_kunai` | Ninja | 8 | 4 | 7 | 19 | MODERATE | Second Strike: If you won the previous duel this set: your fighter gets ATK +3. |
| **Venom Needle** `ninja_venom_needle` | Ninja | 6 | 5 | 8 | 19 | MODERATE | Paralytic Dart: The opposing fighter gets SPD -2. |
| **Ember Step** `ninja_ember_step` | Ninja | 7 | 6 | 7 | 20 | MODERATE | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Bamboo Sentinel** `samurai_bamboo_sentinel` | Samurai | 6 | 8 | 8 | 22 | WEAK | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| **Blossom Duelist** `samurai_blossom_duelist` | Samurai | 8 | 7 | 7 | 22 | WEAK | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Ronin Drifter** `samurai_ronin_drifter` | Samurai | 7 | 6 | 8 | 21 | WEAK | Wandering Edge: If you chose Speed stance: the opposing fighter gets ATK -2. |
| **Echo Blade** `samurai_echo_blade` | Samurai | 8 | 5 | 6 | 19 | MODERATE | Echoing Steel: If your previous fighter this set was a Samurai or your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Yumi Archer** `samurai_yumi_archer` | Samurai | 7 | 4 | 8 | 19 | MODERATE | Gap in the Armor: If the opposing fighter's printed DEF is at most 6: your fighter gets ATK +3. |
| **Dojo Disciple** `samurai_dojo_disciple` | Samurai | 7 | 7 | 7 | 21 | WEAK | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| **Lantern Watch** `samurai_lantern_watch` | Samurai | 7 | 7 | 7 | 21 | WEAK | Storm Vigil: If the event is tagged weather: your fighter gets ATK +1, DEF +2. |
| **Oath Duelist** `samurai_oath_duelist` | Samurai | 7 | 6 | 7 | 20 | MODERATE | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| **Clan Bannerman** `samurai_clan_bannerman` | Samurai | 6 | 7 | 6 | 19 | MODERATE | Clan Colors: If you drafted at least 3 Samurai fighters: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Iron Guard** `knight_iron_guard` | Knight | 5 | 10 | 4 | 19 | MODERATE | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| **Stone Wall** `knight_stone_wall` | Knight | 4 | 10 | 5 | 19 | MODERATE | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Shadow Feint** `ninja-shadow-feint` | stance | Ninja | 10 of 21 | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. |
| **Assassin's Mark** `ninja-assassins-mark` | strike | Ninja | 10 of 21 | After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +5. Only Ninja fighters can use this card. |
| **Focused Strike** `samurai-focused-strike` | strike | Samurai | 9 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +4. Only Samurai fighters can use this card. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Knight tiers:** Knight Guard I
- **Ninja tiers:** Ninja Pack I, Ninja Pack II, Ninja Pack III
- **Samurai tiers:** Samurai Dojo I, Samurai Dojo II, Samurai Dojo III
- **Pairs:** Blade Cover (Samurai → Ninja); Flowing Blades (Samurai → Samurai); Guarded Strike (Knight → Samurai); Honor Guard (Samurai → Knight); Opening Feint (Ninja → Samurai); Shadow Relay (Ninja → Ninja); Shield Wall (Knight → Knight)
- **Chains:** Hundred Shadows (Ninja → Ninja → Ninja); Thousand Cuts (Samurai → Samurai → Samurai); Unbroken Line (Knight → Knight → Knight)
- **Partnerships:** Code of Honor (Knight); Code of Honor (Samurai); Silent Steel (Ninja); Silent Steel (Samurai)

## <a id="cpu-ninja-spirit"></a>Shadow Spectral Relay

- **Id:** `cpu-ninja-spirit`
- **Primary factions:** Ninja, Spirit
- **Archetype:** relay
- **Suggested personality:** Combo Specialist
- **Theme:** Alternating Ninja and Spirit fighters to trigger the pair synergies in both directions every duel.
- **Strengths:** A pair bonus is available almost every duel after the first; flexible order.
- **Weaknesses:** Weak first duel; synergy suppression events hurt it.
- **Intended combinations:** Alternate Ninja and Spirit: each fighter turns on the pair bonus of the next.

Characters by faction: Ninja 11, Spirit 10.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Shadow Blade** `ninja_shadow_blade` | Ninja | 8 | 4 | 8 | 20 | MODERATE | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Night Hawk** `ninja_night_hawk` | Ninja | 8 | 6 | 8 | 22 | WEAK | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Ember Step** `ninja_ember_step` | Ninja | 7 | 6 | 7 | 20 | MODERATE | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Kage Master** `ninja_kage_master` | Ninja | 6 | 3 | 6 | 15 | EXCEPTIONAL | Shadow Army: Your fighter gets SPD +1 per Ninja fighter you drafted. If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Mist Runner** `ninja_mist_runner` | Ninja | 5 | 7 | 9 | 21 | WEAK | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Moon Veil** `ninja_moon_veil` | Ninja | 5 | 8 | 8 | 21 | WEAK | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Steel Leaf** `ninja_steel_leaf` | Ninja | 7 | 7 | 7 | 21 | WEAK | Leaf Guard: If the opponent chose Attack stance: your fighter gets DEF +2. |
| **Storm Shuriken** `ninja_storm_shuriken` | Ninja | 7 | 6 | 8 | 21 | WEAK | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| **Jade Viper** `ninja_jade_viper` | Ninja | 7 | 4 | 7 | 18 | STRONG | Venom Bite: Your fighter steals up to 2 SPD from the opposing fighter. |
| **Silent Fang** `ninja_silent_fang` | Ninja | 9 | 2 | 7 | 18 | STRONG | Silent Kill: If your fighter's printed SPD is more than the opposing fighter's: your fighter gets Duel Power +4. |
| **Smoke Dancer** `ninja_smoke_dancer` | Ninja | 6 | 5 | 8 | 19 | MODERATE | Smoke Dance: The opposing fighter changes to one of the two other stances at random. |
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Whispering Shade** `spirit_whispering_shade` | Spirit | 7 | 6 | 8 | 21 | WEAK | Muffled Curse: If the opponent played a curse magic card: the opposing magic card is suppressed. |
| **Will-o'-Wisp** `spirit_will_o_wisp` | Spirit | 6 | 7 | 8 | 21 | WEAK | Flicker: If the opponent chose Attack stance: the opposing fighter changes to one of the two other stances at random. |
| **Grand Illusionist** `spirit_grand_illusionist` | Spirit | 6 | 5 | 7 | 18 | STRONG | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Mirror Spirit** `spirit_mirror_spirit` | Spirit | 6 | 6 | 7 | 19 | MODERATE | Reflection: The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +1. |
| **Moon Hare** `spirit_moon_hare` | Spirit | 6 | 5 | 8 | 19 | MODERATE | Lunar Hop: If you chose Speed stance: your fighter gets DEF +2, SPD +1. |
| **Spirit Medium** `spirit_spirit_medium` | Spirit | 6 | 6 | 7 | 19 | MODERATE | Dissonance: The opposing fighter gets counter bonus -2 (never below 0); your fighter gets SPD +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Smoke Screen** `ninja-smoke-screen` | protection | Ninja | 11 of 21 | The opposing fighter gets no counter bonus; your fighter gets DEF +2. Only Ninja fighters can use this card. |
| **Phantom Ward** `spirit-phantom-ward` | protection | Spirit | 10 of 21 | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. |
| **Assassin's Mark** `ninja-assassins-mark` | strike | Ninja | 11 of 21 | After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +5. Only Ninja fighters can use this card. |
| **Shadow Feint** `ninja-shadow-feint` | stance | Ninja | 11 of 21 | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |
| **Battle Hymn** `battle-hymn` | enhancement | universal | 21 of 21 | The beneficial amounts of your synergies get +1. |
| **Berserker Draught** `berserker-draught` | enhancement | universal | 21 of 21 | Your fighter gets ATK ×1.5 (rounded down); your fighter gets DEF -2. |
| **Dual Momentum** `dual-momentum` | enhancement | universal | 21 of 21 | Your fighter gets ATK +2, DEF -1, SPD +2. |

Synergies the deck can reach (it still has to draft and order them):

- **Ninja tiers:** Ninja Pack I, Ninja Pack II, Ninja Pack III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II, Spirit Veil III
- **Pairs:** Haunting Procession (Spirit → Spirit); Phantom Strike (Spirit → Ninja); Shadow Relay (Ninja → Ninja); Vanishing Act (Ninja → Spirit)
- **Chains:** Hundred Shadows (Ninja → Ninja → Ninja); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Veiled Path (Ninja); Veiled Path (Spirit)

## <a id="cpu-pirate-undead"></a>Corsair Gravebound Countermeasure

- **Id:** `cpu-pirate-undead`
- **Primary factions:** Pirate, Undead; splash: Spirit
- **Archetype:** countermeasure
- **Suggested personality:** Tactical
- **Theme:** Pirate and Undead fighters with an answer-heavy magic suite: negation, protection and theft.
- **Strengths:** Answers the opponent's best magic and synergy turns; strong in long sets.
- **Weaknesses:** Few direct power gains; answer cards are wasted against magic-light opponents.
- **Intended combinations:** Save negation for revealed threats, steal from high-stat fighters, protect the set-point fighter.

Characters by faction: Pirate 9, Spirit 3, Undead 9.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Blackwake** `pirate_blackwake` | Pirate | 9 | 5 | 4 | 18 | STRONG | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Gold Tooth** `pirate_gold_tooth` | Pirate | 7 | 5 | 6 | 18 | STRONG | Gilded Grab: Your fighter steals up to 2 ATK from the opposing fighter. |
| **Kraken Caller** `pirate_kraken_caller` | Pirate | 6 | 4 | 6 | 16 | EXCEPTIONAL | Call of the Deep: One at random of: the opposing fighter gets ATK -4 / the opposing fighter gets DEF -4 / the opposing fighter gets SPD -4. |
| **Storm Captain** `pirate_storm_captain` | Pirate | 8 | 6 | 6 | 20 | MODERATE | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| **Tide Raider** `pirate_tide_raider` | Pirate | 8 | 5 | 7 | 20 | MODERATE | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| **Corsair Duelist** `pirate_corsair_duelist` | Pirate | 8 | 6 | 7 | 21 | WEAK | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Cutlass Brawler** `pirate_cutlass_brawler` | Pirate | 8 | 7 | 6 | 21 | WEAK | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Dread Admiral** `pirate_dread_admiral` | Pirate | 5 | 5 | 5 | 15 | EXCEPTIONAL | Dread Command: Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets ATK +1 per Pirate fighter you drafted. |
| **Harpoon Hunter** `pirate_harpoon_hunter` | Pirate | 7 | 6 | 6 | 19 | MODERATE | Harpoon: If the opposing fighter's printed SPD is at least 8: your fighter steals up to 2 SPD from the opposing fighter. |
| **Banshee** `undead_banshee` | Undead | 6 | 5 | 7 | 18 | STRONG | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Crypt Guard** `undead_crypt_guard` | Undead | 7 | 8 | 7 | 22 | WEAK | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Grave Warden** `undead_grave_warden` | Undead | 6 | 8 | 4 | 18 | STRONG | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| **Gravebound Champion** `undead_gravebound_champion` | Undead | 7 | 6 | 5 | 18 | STRONG | Undying Will: Unless you are ahead in the set: your fighter gets ATK +2, DEF +2; the opposing fighter gets no counter bonus. |
| **Bone Archer** `undead_bone_archer` | Undead | 8 | 6 | 7 | 21 | WEAK | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| **Death Shepherd** `undead_death_shepherd` | Undead | 5 | 5 | 5 | 15 | EXCEPTIONAL | Harvest of Years: The opposing fighter gets ATK -1 and -1 per duel already played this set; the opposing fighter gets DEF -1 and -1 per duel already played this set. |
| **Ghoul** `undead_ghoul` | Undead | 8 | 5 | 6 | 19 | MODERATE | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| **Grave Digger** `undead_grave_digger` | Undead | 7 | 8 | 6 | 21 | WEAK | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| **Lich** `undead_lich` | Undead | 5 | 6 | 4 | 15 | EXCEPTIONAL | Phylactery: Your fighter gets ATK +1 and +1 per duel you lost this set; your fighter gets DEF +1 and +1 per duel you lost this set. |
| **Grand Illusionist** `spirit_grand_illusionist` | Spirit | 6 | 5 | 7 | 18 | STRONG | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Nine-Tailed Fox** `spirit_nine_tailed_fox` | Spirit | 5 | 4 | 7 | 16 | EXCEPTIONAL | Foxfire Illusion: The opposing fighter changes to one of the two other stances at random; your fighter gets ATK +1, DEF +1, SPD +1. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Plunder** `pirate-plunder` | theft | Pirate | 9 of 21 | Your fighter steals up to 2 ATK from the opposing fighter. Only Pirate fighters can use this card. |
| **Deathless** `undead-deathless` | protection | Undead | 9 of 21 | Your fighter is protected from the next harmful opposing effect. If you are behind in the set: your fighter gets DEF +3. Only Undead fighters can use this card. |
| **Broadside** `pirate-broadside` | curse | Pirate | 9 of 21 | The opposing fighter gets Duel Power -4. Only Pirate fighters can use this card. |
| **Silencing Seal** `silencing-seal` | negation | universal | 21 of 21 | The opposing fighter's ability is suppressed. |
| **Eye of Calm** `eye-of-calm` | protection | universal | 21 of 21 | The event's effects on your fighter are removed; your fighter gets DEF +1. |
| **Rebound** `rebound` | protection | universal | 21 of 21 | The next harmful opposing effect of kind stat or power on your fighter is turned on the opposing fighter. |
| **Siphon** `siphon` | theft | universal | 21 of 21 | Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets DEF -1. |
| **Spell Shield** `spell-shield` | protection | universal | 21 of 21 | Your fighter is protected from the next harmful opposing effect. |

Synergies the deck can reach (it still has to draft and order them):

- **Pirate tiers:** Pirate Crew I, Pirate Crew II, Pirate Crew III
- **Spirit tiers:** Spirit Veil I, Spirit Veil II
- **Undead tiers:** Undead Horde I, Undead Horde II, Undead Horde III
- **Pairs:** Boarding Wave (Pirate → Pirate); Drowned Crew (Pirate → Undead); Endless March (Undead → Undead); Ghostly Boarding (Undead → Pirate); Haunted Grave (Spirit → Undead); Haunting Procession (Spirit → Spirit); Restless Dead (Undead → Spirit)
- **Chains:** Army of the Dead (Undead → Undead → Undead); Full Broadside (Pirate → Pirate → Pirate); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Ghost Ship (Pirate); Ghost Ship (Undead); Restless Souls (Spirit); Restless Souls (Undead)

## <a id="cpu-spirit-undead"></a>Spectral Gravebound Gambit

- **Id:** `cpu-spirit-undead`
- **Primary factions:** Spirit, Undead; splash: Demon
- **Archetype:** gambit
- **Suggested personality:** Gambler
- **Theme:** High-peak Spirit and Undead fighters and random-outcome magic that can swing any duel.
- **Strengths:** High ceilings and swingy effects can steal duels from stronger rosters.
- **Weaknesses:** Inconsistent; random outcomes can backfire at the set point.
- **Intended combinations:** Use random-outcome magic when behind, play peak stances, take high-risk events.

Characters by faction: Demon 2, Spirit 10, Undead 9.

| Character | Faction | ATK | DEF | SPD | Total | Ability strength | Ability |
|---|---|---|---|---|---|---|---|
| **Dream Walker** `spirit_dream_walker` | Spirit | 6 | 6 | 9 | 21 | WEAK | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Fox Spirit** `spirit_fox_spirit` | Spirit | 8 | 5 | 8 | 21 | WEAK | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Mist Maiden** `spirit_mist_maiden` | Spirit | 7 | 6 | 8 | 21 | WEAK | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Phantom Dancer** `spirit_phantom_dancer` | Spirit | 7 | 5 | 8 | 20 | MODERATE | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Whispering Shade** `spirit_whispering_shade` | Spirit | 7 | 6 | 8 | 21 | WEAK | Muffled Curse: If the opponent played a curse magic card: the opposing magic card is suppressed. |
| **Will-o'-Wisp** `spirit_will_o_wisp` | Spirit | 6 | 7 | 8 | 21 | WEAK | Flicker: If the opponent chose Attack stance: the opposing fighter changes to one of the two other stances at random. |
| **Moon Hare** `spirit_moon_hare` | Spirit | 6 | 5 | 8 | 19 | MODERATE | Lunar Hop: If you chose Speed stance: your fighter gets DEF +2, SPD +1. |
| **Wind Kami** `spirit_wind_kami` | Spirit | 6 | 4 | 8 | 18 | STRONG | Turning Gale: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; your fighter gets SPD +1. |
| **Yurei** `spirit_yurei` | Spirit | 7 | 4 | 8 | 19 | MODERATE | Vengeful Echo: If you lost the previous duel this set: your fighter steals up to 2 ATK from the opposing fighter. |
| **Grand Illusionist** `spirit_grand_illusionist` | Spirit | 6 | 5 | 7 | 18 | STRONG | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Crypt Guard** `undead_crypt_guard` | Undead | 7 | 8 | 7 | 22 | WEAK | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Bone Archer** `undead_bone_archer` | Undead | 8 | 6 | 7 | 21 | WEAK | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| **Grave Digger** `undead_grave_digger` | Undead | 7 | 8 | 6 | 21 | WEAK | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| **Restless Shade** `undead_restless_shade` | Undead | 6 | 7 | 8 | 21 | WEAK | Lingering Chill: The opposing fighter gets SPD -1 per duel already played this set. |
| **Skeleton Sentry** `undead_skeleton_sentry` | Undead | 6 | 8 | 7 | 21 | WEAK | Rattling Guard: If you chose Defense stance: the opposing fighter gets SPD -2. |
| **Ghoul** `undead_ghoul` | Undead | 8 | 5 | 6 | 19 | MODERATE | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| **Grave Warden** `undead_grave_warden` | Undead | 6 | 8 | 4 | 18 | STRONG | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| **Plague Bearer** `undead_plague_bearer` | Undead | 5 | 8 | 6 | 19 | MODERATE | Rot: Both fighters' ATK become their average (rounded down). |
| **Banshee** `undead_banshee` | Undead | 6 | 5 | 7 | 18 | STRONG | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Brimstone Brute** `demon_brimstone_brute` | Demon | 9 | 6 | 7 | 22 | WEAK | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Imp Trickster** `demon_imp_trickster` | Demon | 9 | 4 | 8 | 21 | WEAK | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |

| Magic | Category | Faction | Fighters in the deck that can use it | Rules text |
|---|---|---|---|---|
| **Mind Fog** `spirit-mind-fog` | stance | Spirit | 10 of 21 | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. |
| **Grave Chill** `undead-grave-chill` | curse | Undead | 9 of 21 | The opposing fighter gets ATK -1 and -1 per duel already played this set. Only Undead fighters can use this card. |
| **Raise the Fallen** `undead-raise-the-fallen` | enhancement | Undead | 9 of 21 | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. |
| **Focus** `focus` | strike | universal | 21 of 21 | Your fighter gets Duel Power +3. |
| **War Horn** `war-horn` | strike | universal | 21 of 21 | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Provoke** `provoke` | stance | universal | 21 of 21 | The opposing fighter changes to Attack stance. |
| **Armor Shatter** `armor-shatter` | curse | universal | 21 of 21 | The opposing fighter gets DEF -3. |
| **Awakening** `awakening` | enhancement | universal | 21 of 21 | The beneficial amounts of your fighter's ability get +3. |

Synergies the deck can reach (it still has to draft and order them):

- **Demon tiers:** Demon Legion I
- **Spirit tiers:** Spirit Veil I, Spirit Veil II, Spirit Veil III
- **Undead tiers:** Undead Horde I, Undead Horde II, Undead Horde III
- **Pairs:** Endless March (Undead → Undead); Grave Offering (Undead → Demon); Haunted Grave (Spirit → Undead); Haunting Procession (Spirit → Spirit); Hellfire Procession (Demon → Demon); Raised by Fire (Demon → Undead); Restless Dead (Undead → Spirit)
- **Chains:** Army of the Dead (Undead → Undead → Undead); Cycle of Damnation (Demon → Undead → Demon); Infernal Rite (Demon → Demon → Demon); Spirit Parade (Spirit → Spirit → Spirit)
- **Partnerships:** Restless Souls (Spirit); Restless Souls (Undead); Unholy Covenant (Demon); Unholy Covenant (Undead)
