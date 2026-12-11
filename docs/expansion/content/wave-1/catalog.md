# E5 Wave 1 catalog

> **Approved development content (2026-12-10), not published.** The owner approved Wave 1 as development content; every value remains subject to comprehensive balancing after the remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do not edit by hand.

Sixty characters of Ninja, Pirate, Knight and Mage (the 21 prototype characters keep their ids, names and factions; 39 are new), 12 faction magic cards beside the 8 retained universal cards, the 5 retained events, and the Wave 1 synergies. Stats are ATK / DEF / SPD. Design reasoning per card: the faction sheets ([Ninja](ninja.md), [Pirate](pirate.md), [Knight](knight.md), [Mage](mage.md)) and [magic and synergies](magic-and-synergies.md).

| Faction | Characters | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total | Average SPD |
|---|---|---|---|---|---|---|---|
| Ninja | 15 | 5 | 5 | 3 | 2 | 19.1 | 7.5 |
| Pirate | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.3 |
| Knight | 15 | 4 | 7 | 2 | 2 | 19.0 | 4.7 |
| Mage | 15 | 4 | 6 | 3 | 2 | 18.9 | 5.8 |

## Ninja

| Character | Stats | Total | Strength | Ability | Rules text |
|---|---|---|---|---|---|
| **Shadow Blade** `ninja_shadow_blade` (retained) | 8 / 4 / 8 | 20 | MODERATE | Ambush Strike | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| **Mist Runner** `ninja_mist_runner` (retained) | 5 / 7 / 9 | 21 | WEAK | Fade | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| **Silent Fang** `ninja_silent_fang` (retained) | 9 / 2 / 7 | 18 | STRONG | Silent Kill | Silent Kill: If your fighter's printed SPD is more than the opposing fighter's: your fighter gets Duel Power +4. |
| **Ember Step** `ninja_ember_step` (retained) | 7 / 6 / 7 | 20 | MODERATE | Flicker | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| **Moon Veil** `ninja_moon_veil` (retained) | 5 / 8 / 8 | 21 | WEAK | Moonlit Escape | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Steel Leaf** `ninja_steel_leaf` (retained) | 7 / 7 / 7 | 21 | WEAK | Leaf Guard | Leaf Guard: If the opponent chose Attack stance: your fighter gets DEF +2. |
| **Twin Kunai** `ninja_twin_kunai` (new) | 8 / 4 / 7 | 19 | MODERATE | Second Strike | Second Strike: If you won the previous duel this set: your fighter gets ATK +3. |
| **Paper Crane** `ninja_paper_crane` (new) | 5 / 4 / 7 | 16 | EXCEPTIONAL | Crane Feint | Crane Feint: If you chose Speed stance: the opposing fighter changes to Defense stance. |
| **Smoke Dancer** `ninja_smoke_dancer` (new) | 6 / 5 / 8 | 19 | MODERATE | Smoke Dance | Smoke Dance: The opposing fighter changes to one of the two other stances at random. |
| **Night Hawk** `ninja_night_hawk` (new) | 8 / 6 / 8 | 22 | WEAK | Hawk Dive | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| **Venom Needle** `ninja_venom_needle` (new) | 6 / 5 / 8 | 19 | MODERATE | Paralytic Dart | Paralytic Dart: The opposing fighter gets SPD -2. |
| **Storm Shuriken** `ninja_storm_shuriken` (new) | 7 / 6 / 8 | 21 | WEAK | Wind Rider | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| **Jade Viper** `ninja_jade_viper` (new) | 7 / 4 / 7 | 18 | STRONG | Venom Bite | Venom Bite: Your fighter steals up to 2 SPD from the opposing fighter. |
| **Hollow Mask** `ninja_hollow_mask` (new) | 4 / 6 / 7 | 17 | STRONG | Borrowed Face | Borrowed Face: Your fighter's ATK becomes the opposing fighter's. |
| **Kage Master** `ninja_kage_master` (new) | 6 / 3 / 6 | 15 | EXCEPTIONAL | Shadow Army | Shadow Army: Your fighter gets SPD +1 per Ninja fighter you drafted. If your previous fighter this set was a Ninja: your fighter gets ATK +2. |

## Pirate

| Character | Stats | Total | Strength | Ability | Rules text |
|---|---|---|---|---|---|
| **Storm Captain** `pirate_storm_captain` (retained) | 8 / 6 / 6 | 20 | MODERATE | Captain's Command | Captain's Command: If you drafted at least 3 Pirate fighters: your fighter gets ATK +2. |
| **Reef Warden** `pirate_reef_warden` (retained) | 5 / 9 / 7 | 21 | WEAK | Undertow | Undertow: Your fighter steals up to 1 SPD from the opposing fighter. |
| **Tide Raider** `pirate_tide_raider` (retained) | 8 / 5 / 7 | 20 | MODERATE | Tide Raid | Tide Raid: If your previous fighter this set was a Ninja: your fighter steals up to 2 ATK from the opposing fighter. |
| **Blackwake** `pirate_blackwake` (retained) | 9 / 5 / 4 | 18 | STRONG | Bloodied Wake | Bloodied Wake: If you won the previous duel this set: your fighter gets ATK +4. |
| **Salt Scout** `pirate_salt_scout` (retained) | 6 / 6 / 9 | 21 | WEAK | Spyglass | Spyglass: If the opponent chose Defense stance: your fighter gets SPD +2. |
| **Cutlass Brawler** `pirate_cutlass_brawler` (new) | 8 / 7 / 6 | 21 | WEAK | Brawl | Brawl: If you chose Attack stance: your fighter gets ATK +1. |
| **Powder Monkey** `pirate_powder_monkey` (new) | 6 / 5 / 6 | 17 | STRONG | Powder Keg | Powder Keg: The opposing fighter gets DEF -3; your fighter gets DEF -1. |
| **Gold Tooth** `pirate_gold_tooth` (new) | 7 / 5 / 6 | 18 | STRONG | Gilded Grab | Gilded Grab: Your fighter steals up to 2 ATK from the opposing fighter. |
| **Kraken Caller** `pirate_kraken_caller` (new) | 6 / 4 / 6 | 16 | EXCEPTIONAL | Call of the Deep | Call of the Deep: One at random of: the opposing fighter gets ATK -4 / the opposing fighter gets DEF -4 / the opposing fighter gets SPD -4. |
| **Mutineer** `pirate_mutineer` (new) | 7 / 5 / 7 | 19 | MODERATE | Mutiny | Mutiny: If you are behind in the set: your fighter gets ATK +3. |
| **Corsair Duelist** `pirate_corsair_duelist` (new) | 8 / 6 / 7 | 21 | WEAK | Riposte | Riposte: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +3 (never below 0). |
| **Harpoon Hunter** `pirate_harpoon_hunter` (new) | 7 / 6 / 6 | 19 | MODERATE | Harpoon | Harpoon: If the opposing fighter's printed SPD is at least 8: your fighter steals up to 2 SPD from the opposing fighter. |
| **Sea Witch** `pirate_sea_witch` (new) | 6 / 6 / 7 | 19 | MODERATE | Hex of the Tides | Hex of the Tides: The opposing magic card is suppressed. |
| **Iron Hook** `pirate_iron_hook` (new) | 8 / 7 / 6 | 21 | WEAK | Hooked | Hooked: If the opponent chose Defense stance: the opposing fighter gets DEF -2. |
| **Dread Admiral** `pirate_dread_admiral` (new) | 5 / 5 / 5 | 15 | EXCEPTIONAL | Dread Command | Dread Command: Your fighter steals up to 2 ATK from the opposing fighter; your fighter gets ATK +1 per Pirate fighter you drafted. |

## Knight

| Character | Stats | Total | Strength | Ability | Rules text |
|---|---|---|---|---|---|
| **Iron Guard** `knight_iron_guard` (retained) | 5 / 10 / 4 | 19 | MODERATE | Iron Formation | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| **Sun Lancer** `knight_sun_lancer` (retained) | 8 / 7 / 5 | 20 | MODERATE | Lance Charge | Lance Charge: If your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Stone Wall** `knight_stone_wall` (retained) | 4 / 10 / 5 | 19 | MODERATE | Unmoving | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |
| **Dawn Sentinel** `knight_dawn_sentinel` (retained) | 7 / 8 / 5 | 20 | MODERATE | Dawn Ward | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| **Ash Paladin** `knight_ash_paladin` (retained) | 7 / 8 / 4 | 19 | MODERATE | Ashen Resolve | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| **Bastion Warden** `knight_bastion_warden` (new) | 5 / 9 / 4 | 18 | STRONG | Bastion | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| **Shield Maiden** `knight_shield_maiden` (new) | 6 / 8 / 7 | 21 | WEAK | Steadfast | Steadfast: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| **Banner Bearer** `knight_banner_bearer` (new) | 6 / 7 / 4 | 17 | STRONG | Rally | Rally: Your fighter gets DEF +1 per Knight fighter you drafted. |
| **Oathkeeper** `knight_oathkeeper` (new) | 7 / 8 / 6 | 21 | WEAK | Last Stand | Last Stand: If the opponent has exactly 2 duel wins this set: your fighter gets ATK +2, DEF +2. |
| **Grail Seeker** `knight_grail_seeker` (new) | 8 / 7 / 6 | 21 | WEAK | Kingdom's Champion | Kingdom's Champion: If the event is knights-kingdom or the event is blood-moon: your fighter gets ATK +2. |
| **Gate Breaker** `knight_gate_breaker` (new) | 8 / 7 / 4 | 19 | MODERATE | Breach | Breach: If you chose Attack stance: the opposing fighter gets DEF -2. |
| **Silver Templar** `knight_silver_templar` (new) | 7 / 8 / 4 | 19 | MODERATE | Silver Ward | Silver Ward: The opposing magic card is suppressed. |
| **Iron Charger** `knight_iron_charger` (new) | 7 / 8 / 6 | 21 | WEAK | Arcane Gallop | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| **Lionheart** `knight_lionheart` (new) | 6 / 7 / 3 | 16 | EXCEPTIONAL | Lion's Oath | Lion's Oath: Your fighter gets DEF ×1.5 (rounded down); your fighter gets ATK +2. |
| **Vow Keeper** `knight_vow_keeper` (new) | 5 / 7 / 3 | 15 | EXCEPTIONAL | Holy Bulwark | Holy Bulwark: Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +3. |

## Mage

| Character | Stats | Total | Strength | Ability | Rules text |
|---|---|---|---|---|---|
| **Flame Weaver** `mage_flame_weaver` (retained) | 9 / 4 / 6 | 19 | MODERATE | Kindled Spell | Kindled Spell: The beneficial amounts of your magic card get +2. |
| **Frost Seer** `mage_frost_seer` (retained) | 7 / 8 / 4 | 19 | MODERATE | Glacial Gaze | Glacial Gaze: Both fighters' SPD become the lower of the two. |
| **Rune Keeper** `mage_rune_keeper` (retained) | 7 / 9 / 5 | 21 | WEAK | Runic Ward | Runic Ward: Your fighter is protected from the next harmful opposing effect. |
| **Star Sage** `mage_star_sage` (retained) | 8 / 5 / 7 | 20 | MODERATE | Starfall | Starfall: If you lost the previous duel this set: your fighter gets ATK +3. |
| **Storm Caller** `mage_storm_caller` (retained) | 8 / 4 / 6 | 18 | STRONG | Storm Surge | Storm Surge: Your fighter gets ATK ×1.5 (rounded down). |
| **Arcane Scholar** `mage_arcane_scholar` (new) | 8 / 6 / 7 | 21 | WEAK | Studied Casting | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| **Null Weaver** `mage_null_weaver` (new) | 7 / 6 / 6 | 19 | MODERATE | Nullify | Nullify: The opposing magic card is suppressed. |
| **Hex Binder** `mage_hex_binder` (new) | 6 / 6 / 7 | 19 | MODERATE | Binding Hex | Binding Hex: The opposing fighter's ability is suppressed. |
| **Mirror Mage** `mage_mirror_mage` (new) | 7 / 7 / 6 | 20 | MODERATE | Mirror Image | Mirror Image: The opposing fighter swaps ATK and DEF. |
| **Alchemist** `mage_alchemist` (new) | 7 / 6 / 5 | 18 | STRONG | Transmute | Transmute: Your fighter converts all SPD into ATK. |
| **Battle Mage** `mage_battle_mage` (new) | 8 / 7 / 6 | 21 | WEAK | Spellblade | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| **Ley Walker** `mage_ley_walker` (new) | 6 / 7 / 8 | 21 | WEAK | Ley Surge | Ley Surge: If the event is chaotic-battlefield or the event is heavy-fog: your fighter gets ATK +3. |
| **Archmage** `mage_archmage` (new) | 7 / 5 / 4 | 16 | EXCEPTIONAL | Archmage's Focus | Archmage's Focus: Your fighter gets ATK +2, DEF +2; the beneficial amounts of your magic card get +2. |
| **Chronomancer** `mage_chronomancer` (new) | 6 / 5 / 6 | 17 | STRONG | Time Twist | Time Twist: Your fighter gets ATK +1 and +1 per duel already played this set. |
| **Void Oracle** `mage_void_oracle` (new) | 5 / 6 / 4 | 15 | EXCEPTIONAL | Void Sight | Void Sight: The opposing fighter's ability is suppressed; the opposing magic card is suppressed. |

## Magic

| Card | Eligibility | Category | Rules text |
|---|---|---|---|
| **Shadow Feint** `ninja-shadow-feint` | Ninja fighters | stance | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. |
| **Smoke Screen** `ninja-smoke-screen` | Ninja fighters | protection | The opposing fighter gets no counter bonus; your fighter gets DEF +2. Only Ninja fighters can use this card. |
| **Assassin's Mark** `ninja-assassins-mark` | Ninja fighters | strike | After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +5. Only Ninja fighters can use this card. |
| **Plunder** `pirate-plunder` | Pirate fighters | theft | Your fighter steals up to 2 ATK from the opposing fighter. Only Pirate fighters can use this card. |
| **Broadside** `pirate-broadside` | Pirate fighters | curse | The opposing fighter gets Duel Power -4. Only Pirate fighters can use this card. |
| **Victory Rum** `pirate-victory-rum` | Pirate fighters | enhancement | Your fighter gets ATK +2. If you won the previous duel this set: your fighter gets ATK +2. Only Pirate fighters can use this card. |
| **Aegis** `knight-aegis` | Knight fighters | protection | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. |
| **Hold the Line** `knight-hold-the-line` | Knight fighters | protection | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. |
| **Rally Banner** `knight-rally-banner` | Knight fighters | enhancement | Your fighter gets DEF +1 and +1 per Knight fighter you drafted. Only Knight fighters can use this card. |
| **Arcane Surge** `mage-arcane-surge` | Mage fighters | enhancement | Your fighter gets ATK ×1.5 (rounded down). Only Mage fighters can use this card. |
| **Counterspell** `mage-counterspell` | Mage fighters | negation | The opposing magic card is suppressed; your fighter gets ATK +1. Only Mage fighters can use this card. |
| **Transmutation** `mage-transmutation` | Mage fighters | curse | The opposing fighter converts up to 3 ATK into DEF. Only Mage fighters can use this card. |
| **Flame Blade** `flame-blade` | Any fighter | enhancement | Your fighter gets ATK +3. |
| **Iron Fortress** `iron-fortress` | Any fighter | enhancement | Your fighter gets DEF +3. |
| **Lightning Dash** `lightning-dash` | Any fighter | enhancement | Your fighter gets SPD +3. |
| **Mirror Curse** `mirror-curse` | Any fighter | curse | The opposing fighter swaps ATK and DEF. |
| **Weakening Curse** `weakening-curse` | Any fighter | curse | The opposing fighter gets ATK -3. |
| **Armor Shatter** `armor-shatter` | Any fighter | curse | The opposing fighter gets DEF -3. |
| **Time Snare** `time-snare` | Any fighter | curse | The opposing fighter gets SPD -3. |
| **Spell Shield** `spell-shield` | Any fighter | protection | Your fighter is protected from the next harmful opposing effect. |

## Events (retained at prototype-2 values)

| Event | Category | Tags | Rules text |
|---|---|---|---|
| **Blood Moon** `blood-moon` | universal-stat | night | Each fighter gets ATK +2. |
| **Heavy Fog** `heavy-fog` | universal-stat | weather | Each fighter gets SPD -2. |
| **Knight's Kingdom** `knights-kingdom` | faction | knight | Each Knight fighter gets DEF +3; each Pirate fighter gets ATK -1. |
| **Wind Festival** `wind-festival` | faction | ninja, weather | Each Ninja fighter gets SPD +1. |
| **Chaotic Battlefield** `chaotic-battlefield` | special-mechanic | chaos | Each fighter swaps ATK and DEF. |

## Synergies

| Synergy | Structure | Rules text |
|---|---|---|
| **Ninja Pack I** `ninja-pack-i` | Ninja tier I | Ninja tier I: with exactly 2 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets SPD +1. |
| **Ninja Pack II** `ninja-pack-ii` | Ninja tier II | Ninja tier II: with 3 or 4 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1, SPD +1. |
| **Ninja Pack III** `ninja-pack-iii` | Ninja tier III | Ninja tier III: with 5 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +2, SPD +1. |
| **Pirate Crew I** `pirate-crew-i` | Pirate tier I | Pirate tier I: with exactly 2 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +1. |
| **Pirate Crew II** `pirate-crew-ii` | Pirate tier II | Pirate tier II: with 3 or 4 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +2. |
| **Pirate Crew III** `pirate-crew-iii` | Pirate tier III | Pirate tier III: with 5 Pirate fighters drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +3. |
| **Knight Guard I** `knight-guard-i` | Knight tier I | Knight tier I: with exactly 2 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets DEF +1. |
| **Knight Guard II** `knight-guard-ii` | Knight tier II | Knight tier II: with 3 or 4 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets DEF +2. |
| **Knight Guard III** `knight-guard-iii` | Knight tier III | Knight tier III: with 5 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1, DEF +2. |
| **Mage Circle I** `mage-circle-i` | Mage tier I | Mage tier I: with exactly 2 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1. |
| **Mage Circle II** `mage-circle-ii` | Mage tier II | Mage tier II: with 3 or 4 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1, DEF +1. |
| **Mage Circle III** `mage-circle-iii` | Mage tier III | Mage tier III: with 5 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +2, DEF +1; the beneficial amounts of your magic card get +1. |
| **Raiders' Accord (Ninja)** `raiders-accord-ninja` | partnership Ninja–Pirate, Ninja side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Raiders' Accord (Pirate)** `raiders-accord-pirate` | partnership Ninja–Pirate, Pirate side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets SPD +1. |
| **Warded Arcanum (Knight)** `warded-arcanum-knight` | partnership Knight–Mage, Knight side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Warded Arcanum (Mage)** `warded-arcanum-mage` | partnership Knight–Mage, Mage side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Shadow Relay** `shadow-relay` | pair Ninja → Ninja | Battle order Ninja → Ninja: when your fighter of the previous duel of this set was a Ninja and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Boarding Wave** `boarding-wave` | pair Pirate → Pirate | Battle order Pirate → Pirate: when your fighter of the previous duel of this set was a Pirate and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Shield Wall** `shield-wall` | pair Knight → Knight | Battle order Knight → Knight: when your fighter of the previous duel of this set was a Knight and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Arcane Resonance** `arcane-resonance` | pair Mage → Mage | Battle order Mage → Mage: when your fighter of the previous duel of this set was a Mage and this one is a Mage, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Surprise Raid** `surprise-raid` | pair Ninja → Pirate | Battle order Ninja → Pirate: when your fighter of the previous duel of this set was a Ninja and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Tide Ambush** `tide-ambush` | pair Pirate → Ninja | Battle order Pirate → Ninja: when your fighter of the previous duel of this set was a Pirate and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Warded Charge** `warded-charge` | pair Mage → Knight | Battle order Mage → Knight: when your fighter of the previous duel of this set was a Mage and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Shielded Casting** `shielded-casting` | pair Knight → Mage | Battle order Knight → Mage: when your fighter of the previous duel of this set was a Knight and this one is a Mage, whatever the result. Your fighter gets ATK +2. |
| **Hundred Shadows** `hundred-shadows` | chain Ninja → Ninja → Ninja | Chain Ninja → Ninja → Ninja: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Ninja pair. Your fighter gets ATK +2, SPD +1. |
| **Full Broadside** `full-broadside` | chain Pirate → Pirate → Pirate | Chain Pirate → Pirate → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Pirate pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Unbroken Line** `unbroken-line` | chain Knight → Knight → Knight | Chain Knight → Knight → Knight: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Knight pair. Your fighter gets DEF +3. |
| **Grand Ritual** `grand-ritual` | chain Mage → Mage → Mage | Chain Mage → Mage → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mage → Mage pair. Your fighter gets ATK +2, DEF +1; the beneficial amounts of your magic card get +1. |
| **Hit and Run** `hit-and-run` | chain Ninja → Pirate → Ninja | Chain Ninja → Pirate → Ninja: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Ninja pair. Your fighter gets ATK +2, SPD +1. |
| **Spellguard Formation** `spellguard-formation` | chain Knight → Mage → Knight | Chain Knight → Mage → Knight: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mage → Knight pair. Your fighter gets ATK +1, DEF +3. |
| **Arcane Ambush** `arcane-ambush` | chain Mage → Ninja → Pirate | Chain Mage → Ninja → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Pirate pair. Your fighter gets ATK +3. |
| **Silent Vanguard** `silent-vanguard` | chain Ninja → Knight → Mage | Chain Ninja → Knight → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Mage pair. Your fighter gets ATK +2, DEF +1. |

## Ready-made decks

All five are legal decks of the pack (21 characters, 8 magic, no duplicates; checked by `Wave1CatalogExportTest`). Development matches use the pack's ready deck for both players (one deck per pack; choosing a deck belongs to the E6 deck builder); the other four give Duel Lab rosters and playtest plans.

### Four Banners (the pack's ready deck)

All four factions (6 / 5 / 5 / 5): the deck development matches use for both players.

- Characters: Shadow Blade, Silent Fang, Ember Step, Twin Kunai, Smoke Dancer, Jade Viper, Storm Captain, Tide Raider, Blackwake, Gold Tooth, Mutineer, Iron Guard, Sun Lancer, Dawn Sentinel, Bastion Warden, Gate Breaker, Flame Weaver, Star Sage, Storm Caller, Null Weaver, Mirror Mage
- Magic: Assassin's Mark, Plunder, Aegis, Arcane Surge, Flame Blade, Iron Fortress, Armor Shatter, Spell Shield

### Raiders

Ninja 11 + Pirate 10, the Raiders' Accord partnership: tiers, pairs and the Hit and Run chain.

- Characters: Shadow Blade, Mist Runner, Silent Fang, Ember Step, Moon Veil, Twin Kunai, Smoke Dancer, Night Hawk, Venom Needle, Jade Viper, Kage Master, Storm Captain, Reef Warden, Tide Raider, Blackwake, Salt Scout, Cutlass Brawler, Gold Tooth, Mutineer, Corsair Duelist, Dread Admiral
- Magic: Shadow Feint, Assassin's Mark, Plunder, Victory Rum, Flame Blade, Lightning Dash, Weakening Curse, Spell Shield

### Arcane Bastion

Knight 11 + Mage 10, the Warded Arcanum partnership: formations, shields and amplified magic.

- Characters: Iron Guard, Sun Lancer, Stone Wall, Dawn Sentinel, Ash Paladin, Bastion Warden, Shield Maiden, Banner Bearer, Gate Breaker, Iron Charger, Lionheart, Flame Weaver, Frost Seer, Rune Keeper, Star Sage, Storm Caller, Arcane Scholar, Null Weaver, Mirror Mage, Alchemist, Archmage
- Magic: Aegis, Rally Banner, Arcane Surge, Counterspell, Flame Blade, Iron Fortress, Armor Shatter, Spell Shield

### Iron Tide

Pirate 11 + Knight 10, two factions that are not partners: theft and sabotage against walls.

- Characters: Powder Monkey, Kraken Caller, Harpoon Hunter, Sea Witch, Iron Hook, Gold Tooth, Blackwake, Mutineer, Cutlass Brawler, Corsair Duelist, Storm Captain, Oathkeeper, Grail Seeker, Silver Templar, Vow Keeper, Iron Guard, Stone Wall, Shield Maiden, Sun Lancer, Gate Breaker, Bastion Warden
- Magic: Broadside, Plunder, Hold the Line, Aegis, Iron Fortress, Weakening Curse, Time Snare, Mirror Curse

### Tricksters

Ninja 11 + Mage 10, not partners: stance tricks, transformations and negation.

- Characters: Paper Crane, Smoke Dancer, Hollow Mask, Storm Shuriken, Steel Leaf, Venom Needle, Jade Viper, Kage Master, Moon Veil, Mist Runner, Night Hawk, Hex Binder, Void Oracle, Mirror Mage, Ley Walker, Chronomancer, Battle Mage, Arcane Scholar, Archmage, Null Weaver, Frost Seer
- Magic: Smoke Screen, Shadow Feint, Transmutation, Counterspell, Lightning Dash, Time Snare, Mirror Curse, Spell Shield

