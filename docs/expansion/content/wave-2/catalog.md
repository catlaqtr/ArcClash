# E5 Wave 2 catalog

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

The cumulative development pack `dev-e5-wave2`: the approved Wave 1 content unchanged (60 characters of Ninja, Pirate, Knight and Mage, their 12 faction magic, the 8 retained universal magic, the 5 retained events and 32 synergies; listed in the [Wave 1 catalog](../wave-1/catalog.md)) plus the new Samurai, Demon, Undead and Beast: 60 characters, 12 faction magic and 52 synergies. Stats are ATK / DEF / SPD. Design reasoning per card: the faction sheets ([Samurai](samurai.md), [Demon](demon.md), [Undead](undead.md), [Beast](beast.md)), [magic and synergies](magic-and-synergies.md) and the [category coverage](category-coverage.md).

| Pack total | Characters | Abilities | Faction magic | Universal magic | Events | Tier effects | Partnerships | Battle-order pairs | Chains |
|---|---|---|---|---|---|---|---|---|---|
| `dev-e5-wave2` | 120 | 120 | 24 | 8 | 5 | 24 | 9 | 26 | 16 |

| Faction | Wave | Characters | WEAK | MODERATE | STRONG | EXCEPTIONAL | Average total | Average ATK | Average DEF | Average SPD |
|---|---|---|---|---|---|---|---|---|---|---|
| Ninja | 1 | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.5 | 5.1 | 7.5 |
| Pirate | 1 | 15 | 5 | 5 | 3 | 2 | 19.1 | 6.9 | 5.8 | 6.3 |
| Knight | 1 | 15 | 4 | 7 | 2 | 2 | 19.0 | 6.4 | 7.9 | 4.7 |
| Mage | 1 | 15 | 4 | 6 | 3 | 2 | 18.9 | 7.1 | 6.1 | 5.8 |
| Samurai | 2 (new) | 15 | 5 | 6 | 2 | 2 | 19.3 | 6.8 | 5.9 | 6.6 |
| Demon | 2 (new) | 15 | 4 | 6 | 3 | 2 | 18.9 | 7.1 | 4.9 | 6.8 |
| Undead | 2 (new) | 15 | 5 | 5 | 3 | 2 | 19.0 | 6.4 | 6.5 | 6.1 |
| Beast | 2 (new) | 15 | 5 | 6 | 2 | 2 | 19.2 | 7.5 | 6.3 | 5.4 |

## Samurai

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Ronin Drifter** `samurai_ronin_drifter` | 7 / 6 / 8 | 21 | WEAK | Wandering Edge | stance-based | Wandering Edge: If you chose Speed stance: the opposing fighter gets ATK -2. |
| **Bamboo Sentinel** `samurai_bamboo_sentinel` | 6 / 8 / 8 | 22 | WEAK | Bending Reed | anti-counter | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| **Dojo Disciple** `samurai_dojo_disciple` | 7 / 7 / 7 | 21 | WEAK | Discipline | previous-victory | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| **Blossom Duelist** `samurai_blossom_duelist` | 8 / 7 / 7 | 22 | WEAK | Petal Cut | counter-based | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| **Lantern Watch** `samurai_lantern_watch` | 7 / 7 / 7 | 21 | WEAK | Storm Vigil | battlefield-event-based | Storm Vigil: If the event is tagged weather: your fighter gets ATK +1, DEF +2. |
| **Stance Master** `samurai_stance_master` | 7 / 6 / 6 | 19 | MODERATE | Unbroken Form | stance-based, stance-manipulation | Unbroken Form: Opposing effects cannot change your fighter's stance. If you chose Attack stance: your fighter gets ATK +2. |
| **Echo Blade** `samurai_echo_blade` | 8 / 5 / 6 | 19 | MODERATE | Echoing Steel | battle-order | Echoing Steel: If your previous fighter this set was a Samurai or your previous fighter this set was a Knight: your fighter gets ATK +2. |
| **Parry Master** `samurai_parry_master` | 6 / 7 / 6 | 19 | MODERATE | Turn the Blade | anti-counter | Turn the Blade: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus; your fighter gets Duel Power +2. |
| **Yumi Archer** `samurai_yumi_archer` | 7 / 4 / 8 | 19 | MODERATE | Gap in the Armor | stat-based | Gap in the Armor: If the opposing fighter's printed DEF is at most 6: your fighter gets ATK +3. |
| **Clan Bannerman** `samurai_clan_bannerman` | 6 / 7 / 6 | 19 | MODERATE | Clan Colors | roster-based | Clan Colors: If you drafted at least 3 Samurai fighters: your fighter gets ATK +1, DEF +1, SPD +1. |
| **Oath Duelist** `samurai_oath_duelist` | 7 / 6 / 7 | 20 | MODERATE | Duel of Honor | score-based | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| **Twin Sword Ronin** `samurai_twin_sword_ronin` | 7 / 4 / 7 | 18 | STRONG | Two Heavens | stance-based | Two Heavens: If you chose Attack stance: your fighter gets ATK +2, SPD +2. |
| **Sword Saint** `samurai_sword_saint` | 6 / 6 / 6 | 18 | STRONG | No-Mind | counter-based, stance-manipulation | No-Mind: If the opponent chose Defense stance: your fighter changes to Speed stance. If the opponent chose Attack stance: your fighter changes to Defense stance. |
| **Kensei** `samurai_kensei` | 7 / 4 / 5 | 16 | EXCEPTIONAL | Way of the Sword | anti-counter | Way of the Sword: The opposing fighter gets no counter bonus; your fighter gets ATK +3. |
| **Shogun** `samurai_shogun` | 6 / 5 / 5 | 16 | EXCEPTIONAL | Iron Decree | roster-based, stance-manipulation | Iron Decree: Opposing effects cannot change your fighter's stance; your fighter gets ATK +1 and +1 per Samurai fighter you drafted. |

## Demon

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Imp Trickster** `demon_imp_trickster` | 9 / 4 / 8 | 21 | WEAK | Reckless Glee | stance-based | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| **Cinder Fiend** `demon_cinder_fiend` | 8 / 6 / 7 | 21 | WEAK | Scorched Skin | opponent-based | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| **Shade Cultist** `demon_shade_cultist` | 7 / 6 / 8 | 21 | WEAK | Dark Offering | magic-amplification | Dark Offering: If you played a curse magic card: your fighter gets ATK +3. |
| **Brimstone Brute** `demon_brimstone_brute` | 9 / 6 / 7 | 22 | WEAK | Gloat | score-based | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| **Malice Seer** `demon_malice_seer` | 6 / 6 / 7 | 19 | MODERATE | Malediction | passive | Malediction: The opposing fighter gets ATK -1, DEF -1. |
| **Blood Reaver** `demon_blood_reaver` | 8 / 4 / 7 | 19 | MODERATE | Blood Price | passive | Blood Price: Your fighter gets ATK +3, DEF -2. |
| **Pact Broker** `demon_pact_broker` | 6 / 6 / 7 | 19 | MODERATE | Infernal Bargain | magic-amplification | Infernal Bargain: Your fighter gets ATK +2, DEF -1. If you played a magic card: the beneficial amounts of your magic card get +2. |
| **Chaos Imp** `demon_chaos_imp` | 6 / 6 / 7 | 19 | MODERATE | Pandemonium | stat-manipulation | Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1. |
| **Night Terror** `demon_night_terror` | 7 / 5 / 7 | 19 | MODERATE | Feast of Shadows | battlefield-event-based | Feast of Shadows: If the event is tagged night or the event is tagged chaos: your fighter gets ATK +2, DEF +2. |
| **Doom Herald** `demon_doom_herald` | 7 / 5 / 7 | 19 | MODERATE | Crack the Ward | stat-based | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| **Hellfire Warlock** `demon_hellfire_warlock` | 7 / 4 / 6 | 17 | STRONG | Hellfire Curse | stat-manipulation | Hellfire Curse: The opposing fighter gets DEF ×0.5 (rounded down). |
| **Soul Taker** `demon_soul_taker` | 7 / 4 / 7 | 18 | STRONG | Soul Siphon | stat-manipulation | Soul Siphon: Your fighter steals up to 2 DEF from the opposing fighter. |
| **Dread Marquis** `demon_dread_marquis` | 8 / 4 / 6 | 18 | STRONG | Price of Power | passive | Price of Power: Your fighter gets Duel Power +6; your fighter gets SPD -2. |
| **Archfiend** `demon_archfiend` | 6 / 3 / 6 | 15 | EXCEPTIONAL | Infernal Sacrifice | stat-manipulation | Infernal Sacrifice: Your fighter gets ATK ×2 (rounded down); your fighter gets DEF -3. |
| **Abyss Lord** `demon_abyss_lord` | 6 / 5 / 5 | 16 | EXCEPTIONAL | Cursed Crown | magic-negation, opponent-based | Cursed Crown: The opposing fighter's ability is suppressed; the opposing fighter gets ATK -3. |

## Undead

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Skeleton Sentry** `undead_skeleton_sentry` | 6 / 8 / 7 | 21 | WEAK | Rattling Guard | stance-based | Rattling Guard: If you chose Defense stance: the opposing fighter gets SPD -2. |
| **Grave Digger** `undead_grave_digger` | 7 / 8 / 6 | 21 | WEAK | Dig Deep | previous-defeat | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| **Restless Shade** `undead_restless_shade` | 6 / 7 / 8 | 21 | WEAK | Lingering Chill | score-based | Lingering Chill: The opposing fighter gets SPD -1 per duel already played this set. |
| **Crypt Guard** `undead_crypt_guard` | 7 / 8 / 7 | 22 | WEAK | Endless Watch | battle-order | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| **Bone Archer** `undead_bone_archer` | 8 / 6 / 7 | 21 | WEAK | Grave Volley | battlefield-event-based | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| **Ghoul** `undead_ghoul` | 8 / 5 / 6 | 19 | MODERATE | Feast on the Fallen | previous-defeat, score-based | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| **Plague Bearer** `undead_plague_bearer` | 5 / 8 / 6 | 19 | MODERATE | Rot | stat-manipulation | Rot: Both fighters' ATK become their average (rounded down). |
| **Wraith** `undead_wraith` | 7 / 5 / 7 | 19 | MODERATE | Soul Chill | previous-defeat | Soul Chill: If you lost the previous duel this set: the opposing fighter gets ATK -3. |
| **Revenant** `undead_revenant` | 7 / 7 / 5 | 19 | MODERATE | Return from the Grave | previous-defeat | Return from the Grave: If you lost at least 2 duels in a row just before this one: your fighter gets ATK +3, DEF +3. |
| **Necro Acolyte** `undead_necro_acolyte` | 6 / 6 / 7 | 19 | MODERATE | Grave Magic | magic-amplification, score-based | Grave Magic: Unless you are ahead in the set: your fighter gets ATK +2; the beneficial amounts of your magic card get +2. |
| **Grave Warden** `undead_grave_warden` | 6 / 8 / 4 | 18 | STRONG | Toll of the Grave | score-based | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| **Banshee** `undead_banshee` | 6 / 5 / 7 | 18 | STRONG | Wail | passive | Wail: The opposing fighter gets ATK -2, DEF -2. |
| **Gravebound Champion** `undead_gravebound_champion` | 7 / 6 / 5 | 18 | STRONG | Undying Will | anti-counter, score-based | Undying Will: Unless you are ahead in the set: your fighter gets ATK +2, DEF +2; the opposing fighter gets no counter bonus. |
| **Lich** `undead_lich` | 5 / 6 / 4 | 15 | EXCEPTIONAL | Phylactery | previous-defeat | Phylactery: Your fighter gets ATK +1 and +1 per duel you lost this set; your fighter gets DEF +1 and +1 per duel you lost this set. |
| **Death Shepherd** `undead_death_shepherd` | 5 / 5 / 5 | 15 | EXCEPTIONAL | Harvest of Years | score-based | Harvest of Years: The opposing fighter gets ATK -1 and -1 per duel already played this set; the opposing fighter gets DEF -1 and -1 per duel already played this set. |

## Beast

| Character | Stats | Total | Strength | Ability | Category | Rules text |
|---|---|---|---|---|---|---|
| **Grey Wolf** `beast_grey_wolf` | 9 / 6 / 7 | 22 | WEAK | Pack Hunter | battle-order | Pack Hunter: If your previous fighter this set was a Beast: your fighter gets ATK +1. |
| **Iron Rhino** `beast_iron_rhino` | 9 / 8 / 4 | 21 | WEAK | Trample | stat-based | Trample: If your fighter's printed DEF is more than the opposing fighter's: your fighter gets ATK +2. |
| **Dire Jackal** `beast_dire_jackal` | 8 / 6 / 7 | 21 | WEAK | Taste of Blood | previous-victory | Taste of Blood: If you won the previous duel this set: your fighter gets ATK +2. |
| **Cave Bear** `beast_cave_bear` | 8 / 9 / 4 | 21 | WEAK | Mauling Guard | stance-based | Mauling Guard: If you chose Defense stance: your fighter gets ATK +2. |
| **Wild Boar** `beast_wild_boar` | 9 / 7 / 5 | 21 | WEAK | Moonlit Rampage | battlefield-event-based | Moonlit Rampage: If the event is tagged night: your fighter gets ATK +3, DEF +2. |
| **Sabertooth** `beast_sabertooth` | 8 / 5 / 6 | 19 | MODERATE | Frenzy | battle-order, stance-based | Frenzy: If your previous final stance this set was Attack: your fighter gets ATK +3. |
| **Hunting Panther** `beast_hunting_panther` | 8 / 5 / 6 | 19 | MODERATE | Stalk the Swift | opponent-based | Stalk the Swift: If the opponent chose Speed stance: your fighter gets ATK +2, SPD +1. |
| **Den Mother** `beast_den_mother` | 6 / 8 / 6 | 20 | MODERATE | Guard the Den | roster-based | Guard the Den: If you drafted at least 3 Beast fighters: your fighter is protected from the next harmful opposing effect; your fighter gets ATK +1. |
| **Venom Serpent** `beast_venom_serpent` | 6 / 6 / 7 | 19 | MODERATE | Coil | stat-based | Coil: If the opposing fighter's printed ATK is at least 7: the opposing fighter gets ATK -3. |
| **Howling Warg** `beast_howling_warg` | 8 / 5 / 6 | 19 | MODERATE | Raider's Howl | battle-order | Raider's Howl: If your previous fighter this set was a Pirate or your previous fighter this set was a Beast: your fighter gets ATK +3. |
| **Silverback** `beast_silverback` | 8 / 7 / 5 | 20 | MODERATE | Chest Beat | score-based | Chest Beat: If you are behind in the set: your fighter gets ATK +2, DEF +1. |
| **Alpha Wolf** `beast_alpha_wolf` | 7 / 5 / 6 | 18 | STRONG | Pack Tactics | roster-based | Pack Tactics: If you drafted at least 3 Beast fighters: your fighter gets Duel Power +5. |
| **Woolly Mammoth** `beast_woolly_mammoth` | 8 / 7 / 3 | 18 | STRONG | Thundering Charge | stance-based, stat-manipulation | Thundering Charge: If you chose Attack stance: your fighter gets ATK ×1.5 (rounded down). |
| **Primal Behemoth** `beast_primal_behemoth` | 6 / 5 / 4 | 15 | EXCEPTIONAL | Primal Roar | passive | Primal Roar: Your fighter gets ATK +3; the opposing fighter gets DEF -2. |
| **Beast King** `beast_beast_king` | 5 / 5 / 5 | 15 | EXCEPTIONAL | King of the Wild | roster-based | King of the Wild: Your fighter gets ATK +1 per Beast fighter you drafted; your fighter gets DEF +1 per Beast fighter you drafted. |

## New faction magic

| Card | Eligibility | Category | Rules text |
|---|---|---|---|
| **Perfect Parry** `samurai-perfect-parry` | Samurai fighters | protection | The opposing fighter gets no counter bonus; your fighter gets ATK +2. Only Samurai fighters can use this card. |
| **Focused Strike** `samurai-focused-strike` | Samurai fighters | strike | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +4. Only Samurai fighters can use this card. |
| **Unwavering Blade** `samurai-unwavering-blade` | Samurai fighters | enhancement | Opposing effects cannot change your fighter's stance; your fighter gets ATK +3. Only Samurai fighters can use this card. |
| **Blood Pact** `demon-blood-pact` | Demon fighters | enhancement | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. |
| **Hex of Ruin** `demon-hex-of-ruin` | Demon fighters | curse | The opposing fighter gets ATK -2, DEF -2. Only Demon fighters can use this card. |
| **Damnation** `demon-damnation` | Demon fighters | negation | The opposing fighter's ability is suppressed; your fighter gets ATK +2, DEF -1. Only Demon fighters can use this card. |
| **Grave Chill** `undead-grave-chill` | Undead fighters | curse | The opposing fighter gets ATK -1 and -1 per duel already played this set. Only Undead fighters can use this card. |
| **Raise the Fallen** `undead-raise-the-fallen` | Undead fighters | enhancement | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. |
| **Deathless** `undead-deathless` | Undead fighters | protection | Your fighter is protected from the next harmful opposing effect. If you are behind in the set: your fighter gets DEF +3. Only Undead fighters can use this card. |
| **Feral Rage** `beast-feral-rage` | Beast fighters | enhancement | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. |
| **Pack Call** `beast-pack-call` | Beast fighters | enhancement | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. |
| **Savage Bite** `beast-savage-bite` | Beast fighters | curse | The opposing fighter gets DEF -2. If you won the previous duel this set: the opposing fighter gets DEF -2. Only Beast fighters can use this card. |

The 12 Wave 1 faction cards and the 8 universal cards are unchanged (see the Wave 1 catalog).

## New synergies

| Synergy | Structure | Rules text |
|---|---|---|
| **Samurai Dojo I** `samurai-dojo-i` | Samurai tier I | Samurai tier I: with exactly 2 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Samurai Dojo II** `samurai-dojo-ii` | Samurai tier II | Samurai tier II: with 3 or 4 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1, SPD +1. |
| **Samurai Dojo III** `samurai-dojo-iii` | Samurai tier III | Samurai tier III: with 5 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Demon Legion I** `demon-legion-i` | Demon tier I | Demon tier I: with exactly 2 Demon fighters drafted this set (played ones included), for your Demon fighter. The opposing fighter gets DEF -1. |
| **Demon Legion II** `demon-legion-ii` | Demon tier II | Demon tier II: with 3 or 4 Demon fighters drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1; the opposing fighter gets DEF -1. |
| **Demon Legion III** `demon-legion-iii` | Demon tier III | Demon tier III: with 5 Demon fighters drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1; the opposing fighter gets DEF -2. |
| **Undead Horde I** `undead-horde-i` | Undead tier I | Undead tier I: with exactly 2 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1. |
| **Undead Horde II** `undead-horde-ii` | Undead tier II | Undead tier II: with 3 or 4 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Undead Horde III** `undead-horde-iii` | Undead tier III | Undead tier III: with 5 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1; the opposing fighter gets ATK -2. |
| **Wild Pack I** `beast-wild-pack-i` | Beast tier I | Beast tier I: with exactly 2 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1. |
| **Wild Pack II** `beast-wild-pack-ii` | Beast tier II | Beast tier II: with 3 or 4 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1, DEF +1. |
| **Wild Pack III** `beast-wild-pack-iii` | Beast tier III | Beast tier III: with 5 Beast fighters drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +2, DEF +1. |
| **Silent Steel (Ninja)** `silent-steel-ninja` | partnership Ninja–Samurai, Ninja side | Ninja and Samurai partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets DEF +1. |
| **Silent Steel (Samurai)** `silent-steel-samurai` | partnership Ninja–Samurai, Samurai side | Ninja and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Shadow Pact (Ninja)** `shadow-pact-ninja` | partnership Demon–Ninja, Ninja side | Demon and Ninja partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Shadow Pact (Demon)** `shadow-pact-demon` | partnership Demon–Ninja, Demon side | Demon and Ninja partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets SPD +1. |
| **Ghost Ship (Pirate)** `ghost-ship-pirate` | partnership Pirate–Undead, Pirate side | Pirate and Undead partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets DEF +1. |
| **Ghost Ship (Undead)** `ghost-ship-undead` | partnership Pirate–Undead, Undead side | Pirate and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets ATK +1. |
| **Wild Raiders (Pirate)** `wild-raiders-pirate` | partnership Beast–Pirate, Pirate side | Beast and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets ATK +1. |
| **Wild Raiders (Beast)** `wild-raiders-beast` | partnership Beast–Pirate, Beast side | Beast and Pirate partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets SPD +1. |
| **Code of Honor (Knight)** `code-of-honor-knight` | partnership Knight–Samurai, Knight side | Knight and Samurai partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Code of Honor (Samurai)** `code-of-honor-samurai` | partnership Knight–Samurai, Samurai side | Knight and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets DEF +1. |
| **Forbidden Arts (Mage)** `forbidden-arts-mage` | partnership Demon–Mage, Mage side | Demon and Mage partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1. |
| **Forbidden Arts (Demon)** `forbidden-arts-demon` | partnership Demon–Mage, Demon side | Demon and Mage partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets DEF +1. |
| **Unholy Covenant (Demon)** `unholy-covenant-demon` | partnership Demon–Undead, Demon side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. The opposing fighter gets DEF -1. |
| **Unholy Covenant (Undead)** `unholy-covenant-undead` | partnership Demon–Undead, Undead side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. The opposing fighter gets ATK -1. |
| **Flowing Blades** `flowing-blades` | pair Samurai → Samurai | Battle order Samurai → Samurai: when your fighter of the previous duel of this set was a Samurai and this one is a Samurai, whatever the result. Your fighter gets ATK +1; your fighter gets counter bonus +2 (never below 0). |
| **Hellfire Procession** `hellfire-procession` | pair Demon → Demon | Battle order Demon → Demon: when your fighter of the previous duel of this set was a Demon and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Endless March** `endless-march` | pair Undead → Undead | Battle order Undead → Undead: when your fighter of the previous duel of this set was an Undead and this one is an Undead, whatever the result. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Pack Hunt** `pack-hunt` | pair Beast → Beast | Battle order Beast → Beast: when your fighter of the previous duel of this set was a Beast and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Opening Feint** `opening-feint` | pair Ninja → Samurai | Battle order Ninja → Samurai: when your fighter of the previous duel of this set was a Ninja and this one is a Samurai, whatever the result. Your fighter gets ATK +1; your fighter gets counter bonus +2 (never below 0). |
| **Blade Cover** `blade-cover` | pair Samurai → Ninja | Battle order Samurai → Ninja: when your fighter of the previous duel of this set was a Samurai and this one is a Ninja, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Poisoned Ambush** `poisoned-ambush` | pair Ninja → Demon | Battle order Ninja → Demon: when your fighter of the previous duel of this set was a Ninja and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Hellish Haste** `hellish-haste` | pair Demon → Ninja | Battle order Demon → Ninja: when your fighter of the previous duel of this set was a Demon and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Drowned Crew** `drowned-crew` | pair Pirate → Undead | Battle order Pirate → Undead: when your fighter of the previous duel of this set was a Pirate and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Ghostly Boarding** `ghostly-boarding` | pair Undead → Pirate | Battle order Undead → Pirate: when your fighter of the previous duel of this set was an Undead and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Unleashed** `unleashed` | pair Pirate → Beast | Battle order Pirate → Beast: when your fighter of the previous duel of this set was a Pirate and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Feral Raid** `feral-raid` | pair Beast → Pirate | Battle order Beast → Pirate: when your fighter of the previous duel of this set was a Beast and this one is a Pirate, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Guarded Strike** `guarded-strike` | pair Knight → Samurai | Battle order Knight → Samurai: when your fighter of the previous duel of this set was a Knight and this one is a Samurai, whatever the result. Your fighter gets ATK +2. |
| **Honor Guard** `honor-guard` | pair Samurai → Knight | Battle order Samurai → Knight: when your fighter of the previous duel of this set was a Samurai and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Dark Ritual** `dark-ritual` | pair Mage → Demon | Battle order Mage → Demon: when your fighter of the previous duel of this set was a Mage and this one is a Demon, whatever the result. Your fighter gets ATK +1; the beneficial amounts of your magic card get +1. |
| **Blood Magic** `blood-magic` | pair Demon → Mage | Battle order Demon → Mage: when your fighter of the previous duel of this set was a Demon and this one is a Mage, whatever the result. Your fighter gets ATK +2. |
| **Raised by Fire** `raised-by-fire` | pair Demon → Undead | Battle order Demon → Undead: when your fighter of the previous duel of this set was a Demon and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Grave Offering** `grave-offering` | pair Undead → Demon | Battle order Undead → Demon: when your fighter of the previous duel of this set was an Undead and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Thousand Cuts** `thousand-cuts` | chain Samurai → Samurai → Samurai | Chain Samurai → Samurai → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Samurai → Samurai pair. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Infernal Rite** `infernal-rite` | chain Demon → Demon → Demon | Chain Demon → Demon → Demon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Demon → Demon pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Army of the Dead** `army-of-the-dead` | chain Undead → Undead → Undead | Chain Undead → Undead → Undead: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Undead → Undead pair. Your fighter gets DEF +2; the opposing fighter gets ATK -2. |
| **Stampede** `stampede` | chain Beast → Beast → Beast | Chain Beast → Beast → Beast: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Beast pair. Your fighter gets ATK +3, DEF +1. |
| **Cycle of Damnation** `cycle-of-damnation` | chain Demon → Undead → Demon | Chain Demon → Undead → Demon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Undead → Demon pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Feeding Frenzy** `feeding-frenzy` | chain Beast → Pirate → Beast | Chain Beast → Pirate → Beast: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Beast pair. Your fighter gets ATK +3, DEF +1. |
| **Crimson Ambush** `crimson-ambush` | chain Demon → Ninja → Samurai | Chain Demon → Ninja → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Samurai pair. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Final Hunt** `final-hunt` | chain Undead → Beast → Samurai | Chain Undead → Beast → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Your fighter gets ATK +2, DEF +1. |

## Ready-made deck and deck concepts

See [decks](decks.md): the pack's ready deck (Four New Banners) and one concept per newly available partnership, all legal decks of the pack.
