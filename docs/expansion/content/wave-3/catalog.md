# E5 Wave 3 catalog

> **Approved development content (2026-12-12), not published.** The owner approved Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

The cumulative development pack `dev-e5-wave3`: the approved Wave 1 and Wave 2 content unchanged (120 characters of Ninja, Pirate, Knight, Mage, Samurai, Demon, Undead and Beast, their 24 faction magic, the 8 retained universal magic, the 5 retained events and 84 synergy entries; listed in the [Wave 1](../wave-1/catalog.md) and [Wave 2](../wave-2/catalog.md) catalogs) plus the new Celestial, Mech, Dragon and Spirit: 60 characters, 12 faction magic and 82 synergy entries. Stats are ATK / DEF / SPD. Design reasoning per card: the faction sheets ([Celestial](celestial.md), [Mech](mech.md), [Dragon](dragon.md), [Spirit](spirit.md)), [magic and synergies](magic-and-synergies.md) and the [category coverage](category-coverage.md).

| Pack total | Characters | Abilities | Faction magic | Universal magic | Events | Tier effects | Partnerships | Battle-order pairs | Chains |
|---|---|---|---|---|---|---|---|---|---|
| `dev-e5-wave3` | 180 | 180 | 36 | 8 | 5 | 36 | 24 | 60 | 22 |

| Faction | Wave | Characters | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total | Average ATK | Average DEF | Average SPD |
|---|---|---|---|---|---|---|---|---|---|---|
| Ninja | 1 | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.5 | 5.1 | 7.5 |
| Pirate | 1 | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.9 | 5.8 | 6.3 |
| Knight | 1 | 15 | 4 | 7 | 2 | 2 | 19.0 | 6.4 | 7.9 | 4.7 |
| Mage | 1 | 15 | 4 | 6 | 3 | 2 | 18.9 | 7.1 | 6.1 | 5.8 |
| Samurai | 2 | 15 | 5 | 6 | 2 | 2 | 19.3 | 6.8 | 5.9 | 6.6 |
| Demon | 2 | 15 | 4 | 6 | 3 | 2 | 18.9 | 7.1 | 4.9 | 6.8 |
| Undead | 2 | 15 | 5 | 5 | 3 | 2 | 19.0 | 6.4 | 6.5 | 6.1 |
| Beast | 2 | 15 | 5 | 6 | 2 | 2 | 19.2 | 7.5 | 6.3 | 5.4 |
| Celestial | 3 (new) | 15 | 4 | 5 | 4 | 2 | 18.9 | 6.2 | 6.7 | 5.9 |
| Mech | 3 (new) | 15 | 5 | 6 | 2 | 2 | 19.3 | 6.6 | 6.6 | 6.1 |
| Dragon | 3 (new) | 15 | 5 | 6 | 2 | 2 | 19.1 | 7.6 | 6.2 | 5.3 |
| Spirit | 3 (new) | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.3 | 5.3 | 7.5 |

## Celestial

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Dawn Acolyte** `celestial_dawn_acolyte` | 6 / 8 / 7 | 21 | WEAK | Morning Prayer | score-based | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| **Halo Guard** `celestial_halo_guard` | 6 / 8 / 7 | 21 | WEAK | Purifying Halo | passive | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| **Sunlit Lancer** `celestial_sunlit_lancer` | 8 / 7 / 6 | 21 | WEAK | Smite the Wicked | opponent-based | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| **Star Pilgrim** `celestial_star_pilgrim` | 6 / 7 / 8 | 21 | WEAK | Many Paths | roster-based | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| **Choir Herald** `celestial_choir_herald` | 6 / 6 / 6 | 18 | STRONG | Chorus of Light | roster-based | Chorus of Light: The beneficial amounts of your synergies get +1. |
| **Mercy Cleric** `celestial_mercy_cleric` | 6 / 8 / 5 | 19 | MODERATE | Purification | passive | Purification: Your fighter is protected from the next 2 harmful opposing effects of kind stat or power; your fighter gets DEF +1. |
| **Lumen Priestess** `celestial_lumen_priestess` | 6 / 7 / 6 | 19 | MODERATE | Blessed Rite | magic-amplification | Blessed Rite: If you played a protection magic card or you played a enhancement magic card: your fighter gets ATK +2, DEF +1. |
| **Temple Keeper** `celestial_temple_keeper` | 6 / 7 / 7 | 20 | MODERATE | Sanctuary | battlefield-event-based | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| **Hope Bearer** `celestial_hope_bearer` | 6 / 7 / 6 | 19 | MODERATE | Unbroken Hope | previous-defeat | Unbroken Hope: If you lost the previous duel this set: your fighter gets Duel Power +4. |
| **Seraph Blade** `celestial_seraph_blade` | 7 / 6 / 6 | 19 | MODERATE | Ward of Silence | opponent-based | Ward of Silence: The opposing battle-order synergy is suppressed; your fighter gets ATK +1. |
| **Sanctum Guardian** `celestial_sanctum_guardian` | 5 / 8 / 4 | 17 | STRONG | Wall of Faith | anti-counter, passive | Wall of Faith: The opposing fighter gets no counter bonus; your fighter gets DEF +2. |
| **Dawn Valkyrie** `celestial_dawn_valkyrie` | 7 / 5 / 6 | 18 | STRONG | Turn the Tide | score-based | Turn the Tide: If you are behind in the set: your fighter gets Duel Power +5. |
| **Radiant Archon** `celestial_radiant_archon` | 7 / 6 / 5 | 18 | STRONG | Judgment | magic-negation, previous-defeat | Judgment: Your fighter gets ATK +2. If you lost the previous duel this set: the opposing fighter's ability is suppressed. |
| **Seraphim** `celestial_seraphim` | 5 / 6 / 5 | 16 | EXCEPTIONAL | Sixfold Wings | passive | Sixfold Wings: Your fighter is protected from the next 2 harmful opposing effects; your fighter gets ATK +2, DEF +1, SPD +1. |
| **Aurora Empress** `celestial_aurora_empress` | 6 / 5 / 5 | 16 | EXCEPTIONAL | Miracle | score-based | Miracle: Your fighter gets ATK +2. If you are behind in the set: your fighter gets ATK +2, DEF +2, SPD +2. |

## Mech

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Scrap Drone** `mech_scrap_drone` | 7 / 6 / 8 | 21 | WEAK | Incremental Patch | score-based | Incremental Patch: Your fighter gets SPD +1 per duel already played this set. |
| **Rivet Trooper** `mech_rivet_trooper` | 8 / 7 / 6 | 21 | WEAK | Battle Data | opponent-based | Battle Data: If the opponent played a magic card: your fighter gets DEF +2. |
| **Gear Scout** `mech_gear_scout` | 6 / 7 / 8 | 21 | WEAK | Recalibrate | stance-based, stat-manipulation | Recalibrate: If you chose Speed stance: your fighter converts up to 2 DEF into SPD. |
| **Steam Golem** `mech_steam_golem` | 7 / 9 / 5 | 21 | WEAK | Coolant Loop | battle-order | Coolant Loop: If your previous final stance this set was Defense: your fighter gets ATK +2. |
| **Signal Relay** `mech_signal_relay` | 7 / 7 / 7 | 21 | WEAK | Linked Systems | battle-order | Linked Systems: If your previous fighter this set was a Mech: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Logic Core** `mech_logic_core` | 6 / 7 / 7 | 20 | MODERATE | Optimal Output | stat-based | Optimal Output: After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Power Converter** `mech_power_converter` | 7 / 7 / 5 | 19 | MODERATE | Energy Transfer | stance-based, stat-manipulation | Energy Transfer: If you chose Attack stance: your fighter converts up to 3 DEF into ATK. |
| **Sentry Turret** `mech_sentry_turret` | 7 / 8 / 5 | 20 | MODERATE | Lock-On | opponent-based | Lock-On: If the opponent chose Speed stance: the opposing fighter gets SPD -3. |
| **Field Engineer** `mech_field_engineer` | 6 / 6 / 7 | 19 | MODERATE | Rebuild | magic-amplification, previous-defeat | Rebuild: If you lost the previous duel this set: your fighter gets ATK +1, DEF +1, SPD +1; the beneficial amounts of your magic card get +1. |
| **Signal Jammer** `mech_signal_jammer` | 6 / 7 / 7 | 20 | MODERATE | Jamming Field | opponent-based | Jamming Field: The opposing roster synergies are suppressed. |
| **Tactical Analyzer** `mech_tactical_analyzer` | 6 / 6 / 7 | 19 | MODERATE | Late Calibration | score-based | Late Calibration: If the duel number is at least 3: your fighter gets ATK +2, DEF +2. |
| **Assimilator** `mech_assimilator` | 6 / 6 / 6 | 18 | STRONG | Mirror Protocol | opponent-based, stat-manipulation | Mirror Protocol: If the opposing fighter's printed ATK is more than your fighter's: your fighter's ATK becomes the opposing fighter's. If the opposing fighter's printed DEF is more than your fighter's: your fighter's DEF becomes the opposing fighter's. |
| **Siege Frame** `mech_siege_frame` | 7 / 7 / 4 | 18 | STRONG | Adaptive Arsenal | opponent-based | Adaptive Arsenal: If the opponent chose Attack stance: your fighter gets DEF +4. If the opponent chose Speed stance: your fighter gets ATK +4. |
| **Omega Prototype** `mech_omega_prototype` | 6 / 5 / 5 | 16 | EXCEPTIONAL | Final Upgrade | score-based | Final Upgrade: Your fighter gets ATK +1 and +1 per duel already played this set; your fighter gets DEF +1 and +1 per duel already played this set. |
| **Colossus Zero** `mech_colossus_zero` | 7 / 4 / 5 | 16 | EXCEPTIONAL | Total Conversion | stance-based, stat-manipulation | Total Conversion: If you chose Attack stance: your fighter converts all SPD into ATK. Your fighter gets ATK +2, DEF +2. |

## Dragon

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Ember Hatchling** `dragon_ember_hatchling` | 8 / 7 / 6 | 21 | WEAK | Kindling | battlefield-event-based | Kindling: If the event is a universal-stat event: your fighter gets ATK +2. |
| **Drake Rider** `dragon_drake_rider` | 8 / 6 / 7 | 21 | WEAK | Aerial Charge | stance-based | Aerial Charge: If you chose Attack stance: your fighter gets SPD +2. |
| **Scale Guard** `dragon_scale_guard` | 7 / 9 / 5 | 21 | WEAK | Hardened Scales | stat-based | Hardened Scales: If the opposing fighter's printed ATK is more than your fighter's: your fighter gets DEF +2. |
| **Sky Wyrmling** `dragon_sky_wyrmling` | 7 / 6 / 8 | 21 | WEAK | Tailwind | battlefield-event-based | Tailwind: If the event is tagged weather: your fighter gets SPD +3. |
| **Hoard Keeper** `dragon_hoard_keeper` | 7 / 8 / 6 | 21 | WEAK | Treasure Hoard | score-based | Treasure Hoard: If you are ahead in the set: your fighter gets ATK +1, DEF +2. |
| **Flame Wyvern** `dragon_flame_wyvern` | 8 / 5 / 6 | 19 | MODERATE | Searing Breath | passive | Searing Breath: The opposing fighter gets DEF -2. |
| **Arena Drake** `dragon_arena_drake` | 7 / 6 / 7 | 20 | MODERATE | Arena Dominance | battlefield-event-based | Arena Dominance: If the event is a special-mechanic event or the event is a faction event: your fighter gets ATK +2, DEF +2. |
| **Bronze Dragon** `dragon_bronze_dragon` | 8 / 7 / 4 | 19 | MODERATE | Dominance | stat-based | Dominance: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +3. |
| **Jade Serpent** `dragon_jade_serpent` | 6 / 7 / 7 | 20 | MODERATE | Victor's Coil | previous-victory | Victor's Coil: If you won the previous duel this set: the opposing fighter gets ATK -2, DEF -1. |
| **Ash Wyrm** `dragon_ash_wyrm` | 9 / 5 / 5 | 19 | MODERATE | Burning Pride | stat-based | Burning Pride: If the opposing fighter's printed ATK is at least 8: your fighter gets ATK +3. |
| **Blood Drake** `dragon_blood_drake` | 8 / 6 / 5 | 19 | MODERATE | Reckless Fury | stance-based | Reckless Fury: If you chose Attack stance: your fighter gets ATK +3, DEF -2. |
| **Sky Tyrant** `dragon_sky_tyrant` | 8 / 6 / 4 | 18 | STRONG | Rule the Skies | battlefield-event-based | Rule the Skies: The event has no effect in this duel; your fighter gets ATK +2. |
| **Elder Wyrm** `dragon_elder_wyrm` | 8 / 6 / 3 | 17 | STRONG | Ancient Might | stat-based | Ancient Might: Your fighter gets ATK +1. After stats are set, if your fighter's current ATK is at least 10: your fighter gets Duel Power +4. |
| **Ancient Dragon** `dragon_ancient_dragon` | 7 / 5 / 3 | 15 | EXCEPTIONAL | Draconic Dominion | battlefield-event-based, passive | Draconic Dominion: Your fighter gets ATK +4, DEF +3, SPD -3. If the event is a universal-stat event: your fighter gets Duel Power +3. |
| **Dragon Emperor** `dragon_dragon_emperor` | 8 / 4 / 4 | 16 | EXCEPTIONAL | Overlord | stat-based | Overlord: If your fighter's printed ATK is more than the opposing fighter's: your fighter gets Duel Power +5. Your fighter gets DEF +2. |

## Spirit

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Will-o'-Wisp** `spirit_will_o_wisp` | 6 / 7 / 8 | 21 | WEAK | Flicker | opponent-based, stance-manipulation | Flicker: If the opponent chose Attack stance: the opposing fighter changes to one of the two other stances at random. |
| **Mist Maiden** `spirit_mist_maiden` | 7 / 6 / 8 | 21 | WEAK | Mirror Mist | passive | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| **Fox Spirit** `spirit_fox_spirit` | 8 / 5 / 8 | 21 | WEAK | Trickster's Gambit | stat-manipulation | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| **Whispering Shade** `spirit_whispering_shade` | 7 / 6 / 8 | 21 | WEAK | Muffled Curse | magic-negation | Muffled Curse: If the opponent played a curse magic card: the opposing magic card is suppressed. |
| **Dream Walker** `spirit_dream_walker` | 6 / 6 / 9 | 21 | WEAK | Lucid Step | battle-order | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| **Phantom Dancer** `spirit_phantom_dancer` | 7 / 5 / 8 | 20 | MODERATE | Haunting Waltz | previous-defeat, stance-manipulation | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| **Mirror Spirit** `spirit_mirror_spirit` | 6 / 6 / 7 | 19 | MODERATE | Reflection | passive | Reflection: The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +1. |
| **Spirit Medium** `spirit_spirit_medium` | 6 / 6 / 7 | 19 | MODERATE | Dissonance | anti-counter | Dissonance: The opposing fighter gets counter bonus -2 (never below 0); your fighter gets SPD +1. |
| **Yurei** `spirit_yurei` | 7 / 4 / 8 | 19 | MODERATE | Vengeful Echo | previous-defeat, stat-manipulation | Vengeful Echo: If you lost the previous duel this set: your fighter steals up to 2 ATK from the opposing fighter. |
| **Moon Hare** `spirit_moon_hare` | 6 / 5 / 8 | 19 | MODERATE | Lunar Hop | stance-based | Lunar Hop: If you chose Speed stance: your fighter gets DEF +2, SPD +1. |
| **Grand Illusionist** `spirit_grand_illusionist` | 6 / 5 / 7 | 18 | STRONG | Hall of Mirrors | magic-negation, stance-manipulation | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| **Wind Kami** `spirit_wind_kami` | 6 / 4 / 8 | 18 | STRONG | Turning Gale | passive | Turning Gale: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; your fighter gets SPD +1. |
| **Shapeshifter** `spirit_shapeshifter` | 6 / 5 / 6 | 17 | STRONG | Thousand Faces | stat-manipulation | Thousand Faces: One at random of: your fighter gets ATK +4 / your fighter gets DEF +4 / your fighter gets SPD +4. |
| **Nine-Tailed Fox** `spirit_nine_tailed_fox` | 5 / 4 / 7 | 16 | EXCEPTIONAL | Foxfire Illusion | passive, stance-manipulation | Foxfire Illusion: The opposing fighter changes to one of the two other stances at random; your fighter gets ATK +1, DEF +1, SPD +1. |
| **Spirit Sovereign** `spirit_spirit_sovereign` | 5 / 5 / 6 | 16 | EXCEPTIONAL | Rebounding Soul | magic-negation, passive | Rebounding Soul: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; the opposing fighter's ability is suppressed. |

## New faction magic

| Card | Eligibility | Category | Rules text |
|---|---|---|---|
| **Divine Blessing** `celestial-divine-blessing` | Celestial fighters | enhancement | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. |
| **Purify** `celestial-purify` | Celestial fighters | protection | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. |
| **Last Light** `celestial-last-light` | Celestial fighters | strike | Your fighter gets Duel Power +2. If you lost the previous duel this set: your fighter gets Duel Power +3. Only Celestial fighters can use this card. |
| **Overclock** `mech-overclock` | Mech fighters | enhancement | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. |
| **Adaptive Shift** `mech-adaptive-shift` | Mech fighters | enhancement | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. |
| **Countermeasure** `mech-countermeasure` | Mech fighters | curse | Both fighters' ATK become the lower of the two; your fighter gets DEF +2. Only Mech fighters can use this card. |
| **Dragonfire** `dragon-dragonfire` | Dragon fighters | strike | Your fighter gets Duel Power +3. If the event is a universal-stat event: your fighter gets Duel Power +2. Only Dragon fighters can use this card. |
| **Dragonscale** `dragon-dragonscale` | Dragon fighters | enhancement | Your fighter gets DEF +4, SPD -1. Only Dragon fighters can use this card. |
| **Tyrant's Roar** `dragon-tyrants-roar` | Dragon fighters | curse | If your fighter's printed ATK is more than the opposing fighter's: the opposing fighter gets ATK -2, DEF -2. Only Dragon fighters can use this card. |
| **Phantom Ward** `spirit-phantom-ward` | Spirit fighters | protection | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. |
| **Spirit Silence** `spirit-spirit-silence` | Spirit fighters | negation | The opposing fighter's ability is suppressed; your fighter gets SPD +1. Only Spirit fighters can use this card. |
| **Mind Fog** `spirit-mind-fog` | Spirit fighters | stance | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. |

The 24 Wave 1 and Wave 2 faction cards and the 8 universal cards are unchanged (see the earlier catalogs).

## New synergies

| Synergy | Structure | Rules text |
|---|---|---|
| **Heavenly Host I** `celestial-host-i` | Celestial tier I | Celestial tier I: with exactly 2 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Heavenly Host II** `celestial-host-ii` | Celestial tier II | Celestial tier II: with 3 or 4 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +1. |
| **Heavenly Host III** `celestial-host-iii` | Celestial tier III | Celestial tier III: with 5 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +2; your fighter is protected from the next harmful opposing effect of kind stat. |
| **Mech Assembly I** `mech-assembly-i` | Mech tier I | Mech tier I: with exactly 2 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Mech Assembly II** `mech-assembly-ii` | Mech tier II | Mech tier II: with 3 or 4 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1. |
| **Mech Assembly III** `mech-assembly-iii` | Mech tier III | Mech tier III: with 5 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Dragon Roost I** `dragon-roost-i` | Dragon tier I | Dragon tier I: with exactly 2 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Dragon Roost II** `dragon-roost-ii` | Dragon tier II | Dragon tier II: with 3 or 4 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2. |
| **Dragon Roost III** `dragon-roost-iii` | Dragon tier III | Dragon tier III: with 5 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2, DEF +1. |
| **Spirit Veil I** `spirit-veil-i` | Spirit tier I | Spirit tier I: with exactly 2 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Spirit Veil II** `spirit-veil-ii` | Spirit tier II | Spirit tier II: with 3 or 4 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +1. |
| **Spirit Veil III** `spirit-veil-iii` | Spirit tier III | Spirit tier III: with 5 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +2. |
| **Veiled Path (Ninja)** `veiled-path-ninja` | partnership Ninja–Spirit, Ninja side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Veiled Path (Spirit)** `veiled-path-spirit` | partnership Ninja–Spirit, Spirit side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Salvage Crew (Pirate)** `salvage-crew-pirate` | partnership Mech–Pirate, Pirate side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets DEF +1. |
| **Salvage Crew (Mech)** `salvage-crew-mech` | partnership Mech–Pirate, Mech side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1. |
| **Sacred Oath (Knight)** `sacred-oath-knight` | partnership Celestial–Knight, Knight side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Sacred Oath (Celestial)** `sacred-oath-celestial` | partnership Celestial–Knight, Celestial side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Wyvern Riders (Knight)** `wyvern-riders-knight` | partnership Dragon–Knight, Knight side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets SPD +1. |
| **Wyvern Riders (Dragon)** `wyvern-riders-dragon` | partnership Dragon–Knight, Dragon side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets DEF +1. |
| **Astral Weave (Mage)** `astral-weave-mage` | partnership Mage–Spirit, Mage side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets SPD +1. |
| **Astral Weave (Spirit)** `astral-weave-spirit` | partnership Mage–Spirit, Spirit side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets ATK +1. |
| **Arcane Engine (Mage)** `arcane-engine-mage` | partnership Mage–Mech, Mage side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Arcane Engine (Mech)** `arcane-engine-mech` | partnership Mage–Mech, Mech side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Dragon Blade (Samurai)** `dragon-blade-samurai` | partnership Dragon–Samurai, Samurai side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Dragon Blade (Dragon)** `dragon-blade-dragon` | partnership Dragon–Samurai, Dragon side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets SPD +1. |
| **Blessed Blade (Samurai)** `blessed-blade-samurai` | partnership Celestial–Samurai, Samurai side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets SPD +1. |
| **Blessed Blade (Celestial)** `blessed-blade-celestial` | partnership Celestial–Samurai, Celestial side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1. |
| **Infernal Wyrm (Demon)** `infernal-wyrm-demon` | partnership Demon–Dragon, Demon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1. |
| **Infernal Wyrm (Dragon)** `infernal-wyrm-dragon` | partnership Demon–Dragon, Dragon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Restless Souls (Undead)** `restless-souls-undead` | partnership Spirit–Undead, Undead side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets SPD +1. |
| **Restless Souls (Spirit)** `restless-souls-spirit` | partnership Spirit–Undead, Spirit side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Necro-Engine (Undead)** `necro-engine-undead` | partnership Mech–Undead, Undead side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets ATK +1. |
| **Necro-Engine (Mech)** `necro-engine-mech` | partnership Mech–Undead, Mech side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Primal Dominion (Beast)** `primal-dominion-beast` | partnership Beast–Dragon, Beast side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets SPD +1. |
| **Primal Dominion (Dragon)** `primal-dominion-dragon` | partnership Beast–Dragon, Dragon side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Sacred Grove (Beast)** `sacred-grove-beast` | partnership Beast–Celestial, Beast side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets DEF +1. |
| **Sacred Grove (Celestial)** `sacred-grove-celestial` | partnership Beast–Celestial, Celestial side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Iron Pack (Beast)** `iron-pack-beast` | partnership Beast–Mech, Beast side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1. |
| **Iron Pack (Mech)** `iron-pack-mech` | partnership Beast–Mech, Mech side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Celestial)** `halo-and-veil-celestial` | partnership Celestial–Spirit, Celestial side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Spirit)** `halo-and-veil-spirit` | partnership Celestial–Spirit, Spirit side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Guardian Choir** `guardian-choir` | pair Celestial → Celestial | Battle order Celestial → Celestial: when your fighter of the previous duel of this set was a Celestial and this one is a Celestial, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Assembly Line** `assembly-line` | pair Mech → Mech | Battle order Mech → Mech: when your fighter of the previous duel of this set was a Mech and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Wing and Claw** `wing-and-claw` | pair Dragon → Dragon | Battle order Dragon → Dragon: when your fighter of the previous duel of this set was a Dragon and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Haunting Procession** `haunting-procession` | pair Spirit → Spirit | Battle order Spirit → Spirit: when your fighter of the previous duel of this set was a Spirit and this one is a Spirit, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Vanishing Act** `vanishing-act` | pair Ninja → Spirit | Battle order Ninja → Spirit: when your fighter of the previous duel of this set was a Ninja and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Phantom Strike** `phantom-strike` | pair Spirit → Ninja | Battle order Spirit → Ninja: when your fighter of the previous duel of this set was a Spirit and this one is a Ninja, whatever the result. Your fighter gets ATK +2. |
| **Scrap Haul** `scrap-haul` | pair Pirate → Mech | Battle order Pirate → Mech: when your fighter of the previous duel of this set was a Pirate and this one is a Mech, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Targeting Data** `targeting-data` | pair Mech → Pirate | Battle order Mech → Pirate: when your fighter of the previous duel of this set was a Mech and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Holy Vanguard** `holy-vanguard` | pair Knight → Celestial | Battle order Knight → Celestial: when your fighter of the previous duel of this set was a Knight and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Shield** `blessed-shield` | pair Celestial → Knight | Battle order Celestial → Knight: when your fighter of the previous duel of this set was a Celestial and this one is a Knight, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Lance of the Wyrm** `lance-of-the-wyrm` | pair Knight → Dragon | Battle order Knight → Dragon: when your fighter of the previous duel of this set was a Knight and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon Guard** `dragon-guard` | pair Dragon → Knight | Battle order Dragon → Knight: when your fighter of the previous duel of this set was a Dragon and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Spirit Binding** `spirit-binding` | pair Mage → Spirit | Battle order Mage → Spirit: when your fighter of the previous duel of this set was a Mage and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Ethereal Focus** `ethereal-focus` | pair Spirit → Mage | Battle order Spirit → Mage: when your fighter of the previous duel of this set was a Spirit and this one is a Mage, whatever the result. Your fighter gets ATK +1; the beneficial amounts of your magic card get +1. |
| **Runic Circuit** `runic-circuit` | pair Mage → Mech | Battle order Mage → Mech: when your fighter of the previous duel of this set was a Mage and this one is a Mech, whatever the result. Your fighter gets ATK +2. |
| **Calibrated Spell** `calibrated-spell` | pair Mech → Mage | Battle order Mech → Mage: when your fighter of the previous duel of this set was a Mech and this one is a Mage, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Tempered Fang** `tempered-fang` | pair Samurai → Dragon | Battle order Samurai → Dragon: when your fighter of the previous duel of this set was a Samurai and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Edge** `dragons-edge` | pair Dragon → Samurai | Battle order Dragon → Samurai: when your fighter of the previous duel of this set was a Dragon and this one is a Samurai, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Guarded Prayer** `guarded-prayer` | pair Samurai → Celestial | Battle order Samurai → Celestial: when your fighter of the previous duel of this set was a Samurai and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Stance** `blessed-stance` | pair Celestial → Samurai | Battle order Celestial → Samurai: when your fighter of the previous duel of this set was a Celestial and this one is a Samurai, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Hellfire Breath** `hellfire-breath` | pair Demon → Dragon | Battle order Demon → Dragon: when your fighter of the previous duel of this set was a Demon and this one is a Dragon, whatever the result. The opposing fighter gets DEF -2. |
| **Scorched Pact** `scorched-pact` | pair Dragon → Demon | Battle order Dragon → Demon: when your fighter of the previous duel of this set was a Dragon and this one is a Demon, whatever the result. Your fighter gets ATK +2. |
| **Restless Dead** `restless-dead` | pair Undead → Spirit | Battle order Undead → Spirit: when your fighter of the previous duel of this set was an Undead and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Haunted Grave** `haunted-grave` | pair Spirit → Undead | Battle order Spirit → Undead: when your fighter of the previous duel of this set was a Spirit and this one is an Undead, whatever the result. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Reanimated Parts** `reanimated-parts` | pair Undead → Mech | Battle order Undead → Mech: when your fighter of the previous duel of this set was an Undead and this one is a Mech, whatever the result. Your fighter gets DEF +2. |
| **Galvanized Dead** `galvanized-dead` | pair Mech → Undead | Battle order Mech → Undead: when your fighter of the previous duel of this set was a Mech and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Primal Roar** `primal-roar` | pair Beast → Dragon | Battle order Beast → Dragon: when your fighter of the previous duel of this set was a Beast and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Pack** `dragons-pack` | pair Dragon → Beast | Battle order Dragon → Beast: when your fighter of the previous duel of this set was a Dragon and this one is a Beast, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Grove Blessing** `grove-blessing` | pair Beast → Celestial | Battle order Beast → Celestial: when your fighter of the previous duel of this set was a Beast and this one is a Celestial, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Blessed Hunt** `blessed-hunt` | pair Celestial → Beast | Battle order Celestial → Beast: when your fighter of the previous duel of this set was a Celestial and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Iron Instinct** `iron-instinct` | pair Beast → Mech | Battle order Beast → Mech: when your fighter of the previous duel of this set was a Beast and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Cybernetic Claws** `cybernetic-claws` | pair Mech → Beast | Battle order Mech → Beast: when your fighter of the previous duel of this set was a Mech and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Purified Spirit** `purified-spirit` | pair Celestial → Spirit | Battle order Celestial → Spirit: when your fighter of the previous duel of this set was a Celestial and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Spirit Light** `spirit-light` | pair Spirit → Celestial | Battle order Spirit → Celestial: when your fighter of the previous duel of this set was a Spirit and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Heavenly Chorus** `heavenly-chorus` | chain Celestial → Celestial → Celestial | Chain Celestial → Celestial → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Celestial → Celestial pair. Your fighter gets ATK +1, DEF +2. |
| **Full Assembly** `full-assembly` | chain Mech → Mech → Mech | Chain Mech → Mech → Mech: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mech → Mech pair. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Dragonflight** `dragonflight` | chain Dragon → Dragon → Dragon | Chain Dragon → Dragon → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Dragon → Dragon pair. Your fighter gets ATK +2, DEF +1. |
| **Spirit Parade** `spirit-parade` | chain Spirit → Spirit → Spirit | Chain Spirit → Spirit → Spirit: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Spirit pair. Your fighter gets ATK +1, SPD +2. |
| **Sacred Mist** `sacred-mist` | chain Celestial → Spirit → Celestial | Chain Celestial → Spirit → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Celestial pair. Your fighter gets DEF +2, SPD +1. |
| **Iron Dominion** `iron-dominion` | chain Mech → Beast → Dragon | Chain Mech → Beast → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Dragon pair. Your fighter gets ATK +2, DEF +1. |

## Ready-made deck and deck concepts

See [decks](decks.md): the pack's ready deck (Final Banners), deck concepts for seven of the new partnerships and a twelve-faction deck, all legal decks of the pack.
