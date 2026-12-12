# E5 Wave 2 decks

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

Legal decks of the pack: 21 characters and 8 magic each, no duplicates (`ContentValidator.validateDeck`, checked by `Wave2CatalogExportTest`). Development matches and the CPU use the pack's ready deck (Four New Banners) until E7; a player can build any of the others in the deck builder (each list below can be pasted into its import field as `characterIds` and `magicIds`). Stats are ATK / DEF / SPD.

| Deck | Ninja | Pirate | Knight | Mage | Samurai | Demon | Undead | Beast | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Four New Banners (the pack's ready deck) | 0 | 0 | 0 | 0 | 6 | 5 | 5 | 5 | 7 | 10 | 4 | 0 | 19.6 |
| Code of Honor | 0 | 0 | 10 | 0 | 11 | 0 | 0 | 0 | 8 | 11 | 2 | 0 | 19.9 |
| Silent Steel | 10 | 0 | 0 | 0 | 11 | 0 | 0 | 0 | 9 | 10 | 1 | 1 | 20.0 |
| Shadow Pact | 10 | 0 | 0 | 0 | 0 | 11 | 0 | 0 | 8 | 10 | 2 | 1 | 19.7 |
| Forbidden Arts | 0 | 0 | 0 | 10 | 0 | 11 | 0 | 0 | 6 | 12 | 3 | 0 | 19.5 |
| Unholy Covenant | 0 | 0 | 0 | 0 | 0 | 10 | 11 | 0 | 9 | 11 | 1 | 0 | 19.9 |
| Ghost Ship | 0 | 10 | 0 | 0 | 0 | 0 | 11 | 0 | 8 | 8 | 4 | 1 | 19.5 |
| Wild Raiders | 0 | 10 | 0 | 0 | 0 | 0 | 0 | 11 | 8 | 9 | 3 | 1 | 19.7 |
| Eight Banners | 3 | 2 | 2 | 2 | 3 | 3 | 3 | 3 | 14 | 6 | 1 | 0 | 20.5 |

## Four New Banners (the pack's ready deck)

The four new factions (Samurai 6 / Demon 5 / Undead 5 / Beast 5) with one faction card each: the deck development matches use for both players.

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Ronin Drifter | `samurai_ronin_drifter` | Samurai | 7 / 6 / 8 | WEAK | Wandering Edge |
| 2 | Dojo Disciple | `samurai_dojo_disciple` | Samurai | 7 / 7 / 7 | WEAK | Discipline |
| 3 | Stance Master | `samurai_stance_master` | Samurai | 7 / 6 / 6 | MODERATE | Unbroken Form |
| 4 | Parry Master | `samurai_parry_master` | Samurai | 6 / 7 / 6 | MODERATE | Turn the Blade |
| 5 | Oath Duelist | `samurai_oath_duelist` | Samurai | 7 / 6 / 7 | MODERATE | Duel of Honor |
| 6 | Twin Sword Ronin | `samurai_twin_sword_ronin` | Samurai | 7 / 4 / 7 | STRONG | Two Heavens |
| 7 | Imp Trickster | `demon_imp_trickster` | Demon | 9 / 4 / 8 | WEAK | Reckless Glee |
| 8 | Malice Seer | `demon_malice_seer` | Demon | 6 / 6 / 7 | MODERATE | Malediction |
| 9 | Blood Reaver | `demon_blood_reaver` | Demon | 8 / 4 / 7 | MODERATE | Blood Price |
| 10 | Night Terror | `demon_night_terror` | Demon | 7 / 5 / 7 | MODERATE | Feast of Shadows |
| 11 | Hellfire Warlock | `demon_hellfire_warlock` | Demon | 7 / 4 / 6 | STRONG | Hellfire Curse |
| 12 | Grave Digger | `undead_grave_digger` | Undead | 7 / 8 / 6 | WEAK | Dig Deep |
| 13 | Crypt Guard | `undead_crypt_guard` | Undead | 7 / 8 / 7 | WEAK | Endless Watch |
| 14 | Ghoul | `undead_ghoul` | Undead | 8 / 5 / 6 | MODERATE | Feast on the Fallen |
| 15 | Wraith | `undead_wraith` | Undead | 7 / 5 / 7 | MODERATE | Soul Chill |
| 16 | Banshee | `undead_banshee` | Undead | 6 / 5 / 7 | STRONG | Wail |
| 17 | Grey Wolf | `beast_grey_wolf` | Beast | 9 / 6 / 7 | WEAK | Pack Hunter |
| 18 | Dire Jackal | `beast_dire_jackal` | Beast | 8 / 6 / 7 | WEAK | Taste of Blood |
| 19 | Hunting Panther | `beast_hunting_panther` | Beast | 8 / 5 / 6 | MODERATE | Stalk the Swift |
| 20 | Howling Warg | `beast_howling_warg` | Beast | 8 / 5 / 6 | MODERATE | Raider's Howl |
| 21 | Alpha Wolf | `beast_alpha_wolf` | Beast | 7 / 5 / 6 | STRONG | Pack Tactics |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Perfect Parry | `samurai-perfect-parry` | Samurai fighters |
| 2 | Hex of Ruin | `demon-hex-of-ruin` | Demon fighters |
| 3 | Raise the Fallen | `undead-raise-the-fallen` | Undead fighters |
| 4 | Feral Rage | `beast-feral-rage` | Beast fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Iron Fortress | `iron-fortress` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Code of Honor

Knight–Samurai partnership (11 + 10): Guarded Strike and Honor Guard pairs; counters and protection.

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Ronin Drifter | `samurai_ronin_drifter` | Samurai | 7 / 6 / 8 | WEAK | Wandering Edge |
| 2 | Bamboo Sentinel | `samurai_bamboo_sentinel` | Samurai | 6 / 8 / 8 | WEAK | Bending Reed |
| 3 | Dojo Disciple | `samurai_dojo_disciple` | Samurai | 7 / 7 / 7 | WEAK | Discipline |
| 4 | Blossom Duelist | `samurai_blossom_duelist` | Samurai | 8 / 7 / 7 | WEAK | Petal Cut |
| 5 | Lantern Watch | `samurai_lantern_watch` | Samurai | 7 / 7 / 7 | WEAK | Storm Vigil |
| 6 | Stance Master | `samurai_stance_master` | Samurai | 7 / 6 / 6 | MODERATE | Unbroken Form |
| 7 | Echo Blade | `samurai_echo_blade` | Samurai | 8 / 5 / 6 | MODERATE | Echoing Steel |
| 8 | Parry Master | `samurai_parry_master` | Samurai | 6 / 7 / 6 | MODERATE | Turn the Blade |
| 9 | Yumi Archer | `samurai_yumi_archer` | Samurai | 7 / 4 / 8 | MODERATE | Gap in the Armor |
| 10 | Clan Bannerman | `samurai_clan_bannerman` | Samurai | 6 / 7 / 6 | MODERATE | Clan Colors |
| 11 | Oath Duelist | `samurai_oath_duelist` | Samurai | 7 / 6 / 7 | MODERATE | Duel of Honor |
| 12 | Iron Guard | `knight_iron_guard` | Knight | 5 / 10 / 4 | MODERATE | Iron Formation |
| 13 | Sun Lancer | `knight_sun_lancer` | Knight | 8 / 7 / 5 | MODERATE | Lance Charge |
| 14 | Stone Wall | `knight_stone_wall` | Knight | 4 / 10 / 5 | MODERATE | Unmoving |
| 15 | Dawn Sentinel | `knight_dawn_sentinel` | Knight | 7 / 8 / 5 | MODERATE | Dawn Ward |
| 16 | Ash Paladin | `knight_ash_paladin` | Knight | 7 / 8 / 4 | MODERATE | Ashen Resolve |
| 17 | Bastion Warden | `knight_bastion_warden` | Knight | 5 / 9 / 4 | STRONG | Bastion |
| 18 | Shield Maiden | `knight_shield_maiden` | Knight | 6 / 8 / 7 | WEAK | Steadfast |
| 19 | Banner Bearer | `knight_banner_bearer` | Knight | 6 / 7 / 4 | STRONG | Rally |
| 20 | Oathkeeper | `knight_oathkeeper` | Knight | 7 / 8 / 6 | WEAK | Last Stand |
| 21 | Grail Seeker | `knight_grail_seeker` | Knight | 8 / 7 / 6 | WEAK | Kingdom's Champion |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Perfect Parry | `samurai-perfect-parry` | Samurai fighters |
| 2 | Focused Strike | `samurai-focused-strike` | Samurai fighters |
| 3 | Aegis | `knight-aegis` | Knight fighters |
| 4 | Hold the Line | `knight-hold-the-line` | Knight fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Iron Fortress | `iron-fortress` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Silent Steel

Ninja–Samurai partnership (10 + 11): Ninja stance tricks set up Samurai counters (Opening Feint, Blade Cover).

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Shadow Blade | `ninja_shadow_blade` | Ninja | 8 / 4 / 8 | MODERATE | Ambush Strike |
| 2 | Mist Runner | `ninja_mist_runner` | Ninja | 5 / 7 / 9 | WEAK | Fade |
| 3 | Silent Fang | `ninja_silent_fang` | Ninja | 9 / 2 / 7 | STRONG | Silent Kill |
| 4 | Ember Step | `ninja_ember_step` | Ninja | 7 / 6 / 7 | MODERATE | Flicker |
| 5 | Moon Veil | `ninja_moon_veil` | Ninja | 5 / 8 / 8 | WEAK | Moonlit Escape |
| 6 | Steel Leaf | `ninja_steel_leaf` | Ninja | 7 / 7 / 7 | WEAK | Leaf Guard |
| 7 | Twin Kunai | `ninja_twin_kunai` | Ninja | 8 / 4 / 7 | MODERATE | Second Strike |
| 8 | Paper Crane | `ninja_paper_crane` | Ninja | 5 / 4 / 7 | EXCEPTIONAL | Crane Feint |
| 9 | Smoke Dancer | `ninja_smoke_dancer` | Ninja | 6 / 5 / 8 | MODERATE | Smoke Dance |
| 10 | Night Hawk | `ninja_night_hawk` | Ninja | 8 / 6 / 8 | WEAK | Hawk Dive |
| 11 | Ronin Drifter | `samurai_ronin_drifter` | Samurai | 7 / 6 / 8 | WEAK | Wandering Edge |
| 12 | Bamboo Sentinel | `samurai_bamboo_sentinel` | Samurai | 6 / 8 / 8 | WEAK | Bending Reed |
| 13 | Dojo Disciple | `samurai_dojo_disciple` | Samurai | 7 / 7 / 7 | WEAK | Discipline |
| 14 | Blossom Duelist | `samurai_blossom_duelist` | Samurai | 8 / 7 / 7 | WEAK | Petal Cut |
| 15 | Lantern Watch | `samurai_lantern_watch` | Samurai | 7 / 7 / 7 | WEAK | Storm Vigil |
| 16 | Stance Master | `samurai_stance_master` | Samurai | 7 / 6 / 6 | MODERATE | Unbroken Form |
| 17 | Echo Blade | `samurai_echo_blade` | Samurai | 8 / 5 / 6 | MODERATE | Echoing Steel |
| 18 | Parry Master | `samurai_parry_master` | Samurai | 6 / 7 / 6 | MODERATE | Turn the Blade |
| 19 | Yumi Archer | `samurai_yumi_archer` | Samurai | 7 / 4 / 8 | MODERATE | Gap in the Armor |
| 20 | Clan Bannerman | `samurai_clan_bannerman` | Samurai | 6 / 7 / 6 | MODERATE | Clan Colors |
| 21 | Oath Duelist | `samurai_oath_duelist` | Samurai | 7 / 6 / 7 | MODERATE | Duel of Honor |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Smoke Screen | `ninja-smoke-screen` | Ninja fighters |
| 2 | Shadow Feint | `ninja-shadow-feint` | Ninja fighters |
| 3 | Focused Strike | `samurai-focused-strike` | Samurai fighters |
| 4 | Unwavering Blade | `samurai-unwavering-blade` | Samurai fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Lightning Dash | `lightning-dash` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Shadow Pact

Ninja–Demon partnership (10 + 11): ambushes deliver curses (Poisoned Ambush, Hellish Haste) and the Crimson Ambush chain.

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Imp Trickster | `demon_imp_trickster` | Demon | 9 / 4 / 8 | WEAK | Reckless Glee |
| 2 | Cinder Fiend | `demon_cinder_fiend` | Demon | 8 / 6 / 7 | WEAK | Scorched Skin |
| 3 | Shade Cultist | `demon_shade_cultist` | Demon | 7 / 6 / 8 | WEAK | Dark Offering |
| 4 | Brimstone Brute | `demon_brimstone_brute` | Demon | 9 / 6 / 7 | WEAK | Gloat |
| 5 | Malice Seer | `demon_malice_seer` | Demon | 6 / 6 / 7 | MODERATE | Malediction |
| 6 | Blood Reaver | `demon_blood_reaver` | Demon | 8 / 4 / 7 | MODERATE | Blood Price |
| 7 | Pact Broker | `demon_pact_broker` | Demon | 6 / 6 / 7 | MODERATE | Infernal Bargain |
| 8 | Chaos Imp | `demon_chaos_imp` | Demon | 6 / 6 / 7 | MODERATE | Pandemonium |
| 9 | Night Terror | `demon_night_terror` | Demon | 7 / 5 / 7 | MODERATE | Feast of Shadows |
| 10 | Doom Herald | `demon_doom_herald` | Demon | 7 / 5 / 7 | MODERATE | Crack the Ward |
| 11 | Hellfire Warlock | `demon_hellfire_warlock` | Demon | 7 / 4 / 6 | STRONG | Hellfire Curse |
| 12 | Shadow Blade | `ninja_shadow_blade` | Ninja | 8 / 4 / 8 | MODERATE | Ambush Strike |
| 13 | Mist Runner | `ninja_mist_runner` | Ninja | 5 / 7 / 9 | WEAK | Fade |
| 14 | Silent Fang | `ninja_silent_fang` | Ninja | 9 / 2 / 7 | STRONG | Silent Kill |
| 15 | Ember Step | `ninja_ember_step` | Ninja | 7 / 6 / 7 | MODERATE | Flicker |
| 16 | Moon Veil | `ninja_moon_veil` | Ninja | 5 / 8 / 8 | WEAK | Moonlit Escape |
| 17 | Steel Leaf | `ninja_steel_leaf` | Ninja | 7 / 7 / 7 | WEAK | Leaf Guard |
| 18 | Twin Kunai | `ninja_twin_kunai` | Ninja | 8 / 4 / 7 | MODERATE | Second Strike |
| 19 | Paper Crane | `ninja_paper_crane` | Ninja | 5 / 4 / 7 | EXCEPTIONAL | Crane Feint |
| 20 | Smoke Dancer | `ninja_smoke_dancer` | Ninja | 6 / 5 / 8 | MODERATE | Smoke Dance |
| 21 | Night Hawk | `ninja_night_hawk` | Ninja | 8 / 6 / 8 | WEAK | Hawk Dive |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Hex of Ruin | `demon-hex-of-ruin` | Demon fighters |
| 2 | Blood Pact | `demon-blood-pact` | Demon fighters |
| 3 | Assassin's Mark | `ninja-assassins-mark` | Ninja fighters |
| 4 | Shadow Feint | `ninja-shadow-feint` | Ninja fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Weakening Curse | `weakening-curse` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Forbidden Arts

Mage–Demon partnership (11 + 10): amplified magic fuelled by sacrifice (Dark Ritual, Blood Magic, Pact Broker).

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Imp Trickster | `demon_imp_trickster` | Demon | 9 / 4 / 8 | WEAK | Reckless Glee |
| 2 | Cinder Fiend | `demon_cinder_fiend` | Demon | 8 / 6 / 7 | WEAK | Scorched Skin |
| 3 | Shade Cultist | `demon_shade_cultist` | Demon | 7 / 6 / 8 | WEAK | Dark Offering |
| 4 | Brimstone Brute | `demon_brimstone_brute` | Demon | 9 / 6 / 7 | WEAK | Gloat |
| 5 | Malice Seer | `demon_malice_seer` | Demon | 6 / 6 / 7 | MODERATE | Malediction |
| 6 | Blood Reaver | `demon_blood_reaver` | Demon | 8 / 4 / 7 | MODERATE | Blood Price |
| 7 | Pact Broker | `demon_pact_broker` | Demon | 6 / 6 / 7 | MODERATE | Infernal Bargain |
| 8 | Chaos Imp | `demon_chaos_imp` | Demon | 6 / 6 / 7 | MODERATE | Pandemonium |
| 9 | Night Terror | `demon_night_terror` | Demon | 7 / 5 / 7 | MODERATE | Feast of Shadows |
| 10 | Doom Herald | `demon_doom_herald` | Demon | 7 / 5 / 7 | MODERATE | Crack the Ward |
| 11 | Hellfire Warlock | `demon_hellfire_warlock` | Demon | 7 / 4 / 6 | STRONG | Hellfire Curse |
| 12 | Flame Weaver | `mage_flame_weaver` | Mage | 9 / 4 / 6 | MODERATE | Kindled Spell |
| 13 | Frost Seer | `mage_frost_seer` | Mage | 7 / 8 / 4 | MODERATE | Glacial Gaze |
| 14 | Rune Keeper | `mage_rune_keeper` | Mage | 7 / 9 / 5 | WEAK | Runic Ward |
| 15 | Star Sage | `mage_star_sage` | Mage | 8 / 5 / 7 | MODERATE | Starfall |
| 16 | Storm Caller | `mage_storm_caller` | Mage | 8 / 4 / 6 | STRONG | Storm Surge |
| 17 | Arcane Scholar | `mage_arcane_scholar` | Mage | 8 / 6 / 7 | WEAK | Studied Casting |
| 18 | Null Weaver | `mage_null_weaver` | Mage | 7 / 6 / 6 | MODERATE | Nullify |
| 19 | Hex Binder | `mage_hex_binder` | Mage | 6 / 6 / 7 | MODERATE | Binding Hex |
| 20 | Mirror Mage | `mage_mirror_mage` | Mage | 7 / 7 / 6 | MODERATE | Mirror Image |
| 21 | Alchemist | `mage_alchemist` | Mage | 7 / 6 / 5 | STRONG | Transmute |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Blood Pact | `demon-blood-pact` | Demon fighters |
| 2 | Damnation | `demon-damnation` | Demon fighters |
| 3 | Arcane Surge | `mage-arcane-surge` | Mage fighters |
| 4 | Counterspell | `mage-counterspell` | Mage fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Iron Fortress | `iron-fortress` | Any fighter |
| 7 | Weakening Curse | `weakening-curse` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Unholy Covenant

Demon–Undead partnership (11 + 10): curses and attrition (Raised by Fire, Grave Offering, Cycle of Damnation).

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Skeleton Sentry | `undead_skeleton_sentry` | Undead | 6 / 8 / 7 | WEAK | Rattling Guard |
| 2 | Grave Digger | `undead_grave_digger` | Undead | 7 / 8 / 6 | WEAK | Dig Deep |
| 3 | Restless Shade | `undead_restless_shade` | Undead | 6 / 7 / 8 | WEAK | Lingering Chill |
| 4 | Crypt Guard | `undead_crypt_guard` | Undead | 7 / 8 / 7 | WEAK | Endless Watch |
| 5 | Bone Archer | `undead_bone_archer` | Undead | 8 / 6 / 7 | WEAK | Grave Volley |
| 6 | Ghoul | `undead_ghoul` | Undead | 8 / 5 / 6 | MODERATE | Feast on the Fallen |
| 7 | Plague Bearer | `undead_plague_bearer` | Undead | 5 / 8 / 6 | MODERATE | Rot |
| 8 | Wraith | `undead_wraith` | Undead | 7 / 5 / 7 | MODERATE | Soul Chill |
| 9 | Revenant | `undead_revenant` | Undead | 7 / 7 / 5 | MODERATE | Return from the Grave |
| 10 | Necro Acolyte | `undead_necro_acolyte` | Undead | 6 / 6 / 7 | MODERATE | Grave Magic |
| 11 | Grave Warden | `undead_grave_warden` | Undead | 6 / 8 / 4 | STRONG | Toll of the Grave |
| 12 | Imp Trickster | `demon_imp_trickster` | Demon | 9 / 4 / 8 | WEAK | Reckless Glee |
| 13 | Cinder Fiend | `demon_cinder_fiend` | Demon | 8 / 6 / 7 | WEAK | Scorched Skin |
| 14 | Shade Cultist | `demon_shade_cultist` | Demon | 7 / 6 / 8 | WEAK | Dark Offering |
| 15 | Brimstone Brute | `demon_brimstone_brute` | Demon | 9 / 6 / 7 | WEAK | Gloat |
| 16 | Malice Seer | `demon_malice_seer` | Demon | 6 / 6 / 7 | MODERATE | Malediction |
| 17 | Blood Reaver | `demon_blood_reaver` | Demon | 8 / 4 / 7 | MODERATE | Blood Price |
| 18 | Pact Broker | `demon_pact_broker` | Demon | 6 / 6 / 7 | MODERATE | Infernal Bargain |
| 19 | Chaos Imp | `demon_chaos_imp` | Demon | 6 / 6 / 7 | MODERATE | Pandemonium |
| 20 | Night Terror | `demon_night_terror` | Demon | 7 / 5 / 7 | MODERATE | Feast of Shadows |
| 21 | Doom Herald | `demon_doom_herald` | Demon | 7 / 5 / 7 | MODERATE | Crack the Ward |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Grave Chill | `undead-grave-chill` | Undead fighters |
| 2 | Raise the Fallen | `undead-raise-the-fallen` | Undead fighters |
| 3 | Hex of Ruin | `demon-hex-of-ruin` | Demon fighters |
| 4 | Blood Pact | `demon-blood-pact` | Demon fighters |
| 5 | Iron Fortress | `iron-fortress` | Any fighter |
| 6 | Weakening Curse | `weakening-curse` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Ghost Ship

Pirate–Undead partnership (10 + 11): theft and attrition (Drowned Crew, Ghostly Boarding).

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Skeleton Sentry | `undead_skeleton_sentry` | Undead | 6 / 8 / 7 | WEAK | Rattling Guard |
| 2 | Grave Digger | `undead_grave_digger` | Undead | 7 / 8 / 6 | WEAK | Dig Deep |
| 3 | Restless Shade | `undead_restless_shade` | Undead | 6 / 7 / 8 | WEAK | Lingering Chill |
| 4 | Crypt Guard | `undead_crypt_guard` | Undead | 7 / 8 / 7 | WEAK | Endless Watch |
| 5 | Bone Archer | `undead_bone_archer` | Undead | 8 / 6 / 7 | WEAK | Grave Volley |
| 6 | Ghoul | `undead_ghoul` | Undead | 8 / 5 / 6 | MODERATE | Feast on the Fallen |
| 7 | Plague Bearer | `undead_plague_bearer` | Undead | 5 / 8 / 6 | MODERATE | Rot |
| 8 | Wraith | `undead_wraith` | Undead | 7 / 5 / 7 | MODERATE | Soul Chill |
| 9 | Revenant | `undead_revenant` | Undead | 7 / 7 / 5 | MODERATE | Return from the Grave |
| 10 | Necro Acolyte | `undead_necro_acolyte` | Undead | 6 / 6 / 7 | MODERATE | Grave Magic |
| 11 | Grave Warden | `undead_grave_warden` | Undead | 6 / 8 / 4 | STRONG | Toll of the Grave |
| 12 | Storm Captain | `pirate_storm_captain` | Pirate | 8 / 6 / 6 | MODERATE | Captain's Command |
| 13 | Reef Warden | `pirate_reef_warden` | Pirate | 5 / 9 / 7 | WEAK | Undertow |
| 14 | Tide Raider | `pirate_tide_raider` | Pirate | 8 / 5 / 7 | MODERATE | Tide Raid |
| 15 | Blackwake | `pirate_blackwake` | Pirate | 9 / 5 / 4 | STRONG | Bloodied Wake |
| 16 | Salt Scout | `pirate_salt_scout` | Pirate | 6 / 6 / 9 | WEAK | Spyglass |
| 17 | Cutlass Brawler | `pirate_cutlass_brawler` | Pirate | 8 / 7 / 6 | WEAK | Brawl |
| 18 | Powder Monkey | `pirate_powder_monkey` | Pirate | 6 / 5 / 6 | STRONG | Powder Keg |
| 19 | Gold Tooth | `pirate_gold_tooth` | Pirate | 7 / 5 / 6 | STRONG | Gilded Grab |
| 20 | Kraken Caller | `pirate_kraken_caller` | Pirate | 6 / 4 / 6 | EXCEPTIONAL | Call of the Deep |
| 21 | Mutineer | `pirate_mutineer` | Pirate | 7 / 5 / 7 | MODERATE | Mutiny |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Deathless | `undead-deathless` | Undead fighters |
| 2 | Grave Chill | `undead-grave-chill` | Undead fighters |
| 3 | Plunder | `pirate-plunder` | Pirate fighters |
| 4 | Broadside | `pirate-broadside` | Pirate fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Iron Fortress | `iron-fortress` | Any fighter |
| 7 | Weakening Curse | `weakening-curse` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Wild Raiders

Pirate–Beast partnership (10 + 11): aggression and raw strength (Unleashed, Feral Raid, Feeding Frenzy).

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Grey Wolf | `beast_grey_wolf` | Beast | 9 / 6 / 7 | WEAK | Pack Hunter |
| 2 | Iron Rhino | `beast_iron_rhino` | Beast | 9 / 8 / 4 | WEAK | Trample |
| 3 | Dire Jackal | `beast_dire_jackal` | Beast | 8 / 6 / 7 | WEAK | Taste of Blood |
| 4 | Cave Bear | `beast_cave_bear` | Beast | 8 / 9 / 4 | WEAK | Mauling Guard |
| 5 | Wild Boar | `beast_wild_boar` | Beast | 9 / 7 / 5 | WEAK | Moonlit Rampage |
| 6 | Sabertooth | `beast_sabertooth` | Beast | 8 / 5 / 6 | MODERATE | Frenzy |
| 7 | Hunting Panther | `beast_hunting_panther` | Beast | 8 / 5 / 6 | MODERATE | Stalk the Swift |
| 8 | Den Mother | `beast_den_mother` | Beast | 6 / 8 / 6 | MODERATE | Guard the Den |
| 9 | Venom Serpent | `beast_venom_serpent` | Beast | 6 / 6 / 7 | MODERATE | Coil |
| 10 | Howling Warg | `beast_howling_warg` | Beast | 8 / 5 / 6 | MODERATE | Raider's Howl |
| 11 | Silverback | `beast_silverback` | Beast | 8 / 7 / 5 | MODERATE | Chest Beat |
| 12 | Storm Captain | `pirate_storm_captain` | Pirate | 8 / 6 / 6 | MODERATE | Captain's Command |
| 13 | Reef Warden | `pirate_reef_warden` | Pirate | 5 / 9 / 7 | WEAK | Undertow |
| 14 | Tide Raider | `pirate_tide_raider` | Pirate | 8 / 5 / 7 | MODERATE | Tide Raid |
| 15 | Blackwake | `pirate_blackwake` | Pirate | 9 / 5 / 4 | STRONG | Bloodied Wake |
| 16 | Salt Scout | `pirate_salt_scout` | Pirate | 6 / 6 / 9 | WEAK | Spyglass |
| 17 | Cutlass Brawler | `pirate_cutlass_brawler` | Pirate | 8 / 7 / 6 | WEAK | Brawl |
| 18 | Powder Monkey | `pirate_powder_monkey` | Pirate | 6 / 5 / 6 | STRONG | Powder Keg |
| 19 | Gold Tooth | `pirate_gold_tooth` | Pirate | 7 / 5 / 6 | STRONG | Gilded Grab |
| 20 | Kraken Caller | `pirate_kraken_caller` | Pirate | 6 / 4 / 6 | EXCEPTIONAL | Call of the Deep |
| 21 | Mutineer | `pirate_mutineer` | Pirate | 7 / 5 / 7 | MODERATE | Mutiny |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Feral Rage | `beast-feral-rage` | Beast fighters |
| 2 | Pack Call | `beast-pack-call` | Beast fighters |
| 3 | Victory Rum | `pirate-victory-rum` | Pirate fighters |
| 4 | Plunder | `pirate-plunder` | Pirate fighters |
| 5 | Flame Blade | `flame-blade` | Any fighter |
| 6 | Iron Fortress | `iron-fortress` | Any fighter |
| 7 | Armor Shatter | `armor-shatter` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |

## Eight Banners

Every available faction (3 of each new faction, Ninja 3, Pirate, Knight and Mage 2): many partnership options, few tiers; universal magic only.

| # | Character | Id | Faction | Stats | Strength | Ability |
|---|---|---|---|---|---|---|
| 1 | Ronin Drifter | `samurai_ronin_drifter` | Samurai | 7 / 6 / 8 | WEAK | Wandering Edge |
| 2 | Bamboo Sentinel | `samurai_bamboo_sentinel` | Samurai | 6 / 8 / 8 | WEAK | Bending Reed |
| 3 | Dojo Disciple | `samurai_dojo_disciple` | Samurai | 7 / 7 / 7 | WEAK | Discipline |
| 4 | Imp Trickster | `demon_imp_trickster` | Demon | 9 / 4 / 8 | WEAK | Reckless Glee |
| 5 | Cinder Fiend | `demon_cinder_fiend` | Demon | 8 / 6 / 7 | WEAK | Scorched Skin |
| 6 | Shade Cultist | `demon_shade_cultist` | Demon | 7 / 6 / 8 | WEAK | Dark Offering |
| 7 | Skeleton Sentry | `undead_skeleton_sentry` | Undead | 6 / 8 / 7 | WEAK | Rattling Guard |
| 8 | Grave Digger | `undead_grave_digger` | Undead | 7 / 8 / 6 | WEAK | Dig Deep |
| 9 | Restless Shade | `undead_restless_shade` | Undead | 6 / 7 / 8 | WEAK | Lingering Chill |
| 10 | Grey Wolf | `beast_grey_wolf` | Beast | 9 / 6 / 7 | WEAK | Pack Hunter |
| 11 | Iron Rhino | `beast_iron_rhino` | Beast | 9 / 8 / 4 | WEAK | Trample |
| 12 | Dire Jackal | `beast_dire_jackal` | Beast | 8 / 6 / 7 | WEAK | Taste of Blood |
| 13 | Shadow Blade | `ninja_shadow_blade` | Ninja | 8 / 4 / 8 | MODERATE | Ambush Strike |
| 14 | Mist Runner | `ninja_mist_runner` | Ninja | 5 / 7 / 9 | WEAK | Fade |
| 15 | Silent Fang | `ninja_silent_fang` | Ninja | 9 / 2 / 7 | STRONG | Silent Kill |
| 16 | Storm Captain | `pirate_storm_captain` | Pirate | 8 / 6 / 6 | MODERATE | Captain's Command |
| 17 | Reef Warden | `pirate_reef_warden` | Pirate | 5 / 9 / 7 | WEAK | Undertow |
| 18 | Iron Guard | `knight_iron_guard` | Knight | 5 / 10 / 4 | MODERATE | Iron Formation |
| 19 | Sun Lancer | `knight_sun_lancer` | Knight | 8 / 7 / 5 | MODERATE | Lance Charge |
| 20 | Flame Weaver | `mage_flame_weaver` | Mage | 9 / 4 / 6 | MODERATE | Kindled Spell |
| 21 | Frost Seer | `mage_frost_seer` | Mage | 7 / 8 / 4 | MODERATE | Glacial Gaze |

| # | Magic | Id | Eligibility |
|---|---|---|---|
| 1 | Flame Blade | `flame-blade` | Any fighter |
| 2 | Iron Fortress | `iron-fortress` | Any fighter |
| 3 | Lightning Dash | `lightning-dash` | Any fighter |
| 4 | Mirror Curse | `mirror-curse` | Any fighter |
| 5 | Weakening Curse | `weakening-curse` | Any fighter |
| 6 | Armor Shatter | `armor-shatter` | Any fighter |
| 7 | Time Snare | `time-snare` | Any fighter |
| 8 | Spell Shield | `spell-shield` | Any fighter |
