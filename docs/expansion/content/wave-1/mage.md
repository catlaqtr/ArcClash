# Mage — Wave 1 design sheet

> **Approved development content (2026-12-10), not published.** The owner approved Wave 1 as development content; every value remains subject to comprehensive balancing after the remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do not edit by hand.

**Identity.** Magic amplification, transformations, stat manipulation and negation. Mages amplify their own magic, multiply, convert, swap and equalise stats, and suppress opposing magic and abilities (P1: Mage was the weakest prototype faction; its Wave 1 abilities and synergies are meant to lift it).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10.

| Strength | Characters |
|---|---|
| WEAK | Rune Keeper, Arcane Scholar, Battle Mage, Ley Walker |
| MODERATE | Flame Weaver, Frost Seer, Star Sage, Null Weaver, Hex Binder, Mirror Mage |
| STRONG | Storm Caller, Alchemist, Chronomancer |
| EXCEPTIONAL | Archmage, Void Oracle |

| Category | Characters |
|---|---|
| battlefield-event-based | Ley Walker |
| counter-based | Battle Mage |
| magic-amplification | Flame Weaver, Arcane Scholar, Archmage |
| magic-negation | Null Weaver, Hex Binder, Void Oracle |
| passive | Rune Keeper, Archmage |
| previous-defeat | Star Sage |
| score-based | Chronomancer |
| stat-manipulation | Frost Seer, Storm Caller, Mirror Mage, Alchemist |

## Flame Weaver `mage_flame_weaver` — retained

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 9 / 4 / 6 (total 19) |
| Prototype-2 stats | 9 / 3 / 6 (total 18, no ability) |
| Strength | MODERATE |
| Ability | Kindled Spell |
| Category | magic-amplification |
| Activation | Every duel |
| Rules text | Kindled Spell: The beneficial amounts of your magic card get +2. |
| Role | Spell amplifier |
| Stat budget | Total 19 (moderate): own magic gains +2 on every helpful amount; nothing without magic. |
| Synergy combinations | Flame Blade, Arcane Surge, Plunder-style cards; save magic for it. |
| Intended counter-play | Only amplifies its magic: magic suppression (Sea Witch, Silver Templar, Null Weaver, Counterspell, Void Oracle) leaves it a plain 9/4/6. |

## Frost Seer `mage_frost_seer` — retained

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 8 / 4 (total 19) |
| Prototype-2 stats | 6 / 7 / 6 (total 19, no ability) |
| Strength | MODERATE |
| Ability | Glacial Gaze |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Glacial Gaze: Both fighters' SPD become the lower of the two. |
| Role | Slower (anti-speed) |
| Stat budget | Total 19 (moderate): both fighters' SPD becomes the lower of the two; with printed SPD 4 that almost always slows the opponent. |
| Synergy combinations | Against Ninjas and Speed stance. |
| Intended counter-play | Lowers your SPD only if yours is higher: stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); a slow fighter loses nothing. |

## Rune Keeper `mage_rune_keeper` — retained

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 9 / 5 (total 21) |
| Prototype-2 stats | 7 / 8 / 4 (total 19, no ability) |
| Strength | WEAK |
| Ability | Runic Ward |
| Category | passive |
| Activation | Every duel |
| Rules text | Runic Ward: Your fighter is protected from the next harmful opposing effect. |
| Role | Warded defender |
| Stat budget | Total 21 (weak): a one-charge shield. |
| Synergy combinations | Knight–Mage partnership; against curses. |
| Intended counter-play | Its one protection charge absorbs only the first harmful opposing effect: win on stats; Speed stance beats its high DEF. |

## Star Sage `mage_star_sage` — retained

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 8 / 5 / 7 (total 20) |
| Prototype-2 stats | 8 / 5 / 6 (total 19, no ability) |
| Strength | MODERATE |
| Ability | Starfall |
| Category | previous-defeat |
| Activation | You lost the previous duel |
| Rules text | Starfall: If you lost the previous duel this set: your fighter gets ATK +3. |
| Role | Comeback caster |
| Stat budget | Total 20 (moderate): +3 ATK after a lost duel. |
| Synergy combinations | After a lost duel; Mage tiers. |
| Intended counter-play | Needs a lost previous duel: after it loses, expect ATK +3 and play Defense stance or ability suppression (Hex Binder, Void Oracle). |

## Storm Caller `mage_storm_caller` — retained

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 8 / 4 / 6 (total 18) |
| Prototype-2 stats | 9 / 4 / 7 (total 20, no ability) |
| Strength | STRONG |
| Ability | Storm Surge |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Storm Surge: Your fighter gets ATK ×1.5 (rounded down). |
| Role | Burst attacker |
| Stat budget | Total 18 (strong): ATK ×1.5 after additive changes (8 becomes 12, more with boosts). |
| Synergy combinations | Flame Blade and Blood Moon before the multiplication; Mage tiers. |
| Intended counter-play | Multiplies ATK, so it wants Attack stance: Defense stance beats it; ability suppression (Hex Binder, Void Oracle). |

## Arcane Scholar `mage_arcane_scholar` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Studied Casting |
| Category | magic-amplification |
| Activation | You commit magic this duel |
| Rules text | Studied Casting: If you played a magic card: your fighter gets ATK +1, DEF +1. |
| Role | Magic user |
| Stat budget | Total 21 (weak): +1 ATK and +1 DEF when it commits magic. Balance iteration 1 (approved 2026-12-10): 8/7/7 → 8/6/7 (weak cards at 21). |
| Synergy combinations | Any magic; Mage → Mage pair. |
| Intended counter-play | Only with committed magic: magic suppression switches the magic and its bonus off. |

## Null Weaver `mage_null_weaver` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 6 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Nullify |
| Category | magic-negation |
| Activation | Every duel |
| Rules text | Nullify: The opposing magic card is suppressed. |
| Role | Counter-caster |
| Stat budget | Total 19 (moderate): suppresses the opponent's committed magic. |
| Synergy combinations | Decisive duels; Counterspell for a second answer. |
| Intended counter-play | Suppresses only magic: commit no magic against it, or win on stats; ability suppression (Hex Binder, Void Oracle). |

## Hex Binder `mage_hex_binder` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Binding Hex |
| Category | magic-negation |
| Activation | Every duel |
| Rules text | Binding Hex: The opposing fighter's ability is suppressed. |
| Role | Ability breaker |
| Stat budget | Total 19 (moderate): suppresses the opposing fighter's ability. |
| Synergy combinations | Against exceptional abilities (Paper Crane, Dread Admiral, Lionheart). |
| Intended counter-play | Suppresses only abilities: rely on stats, stance and magic with it on the other side. |

## Mirror Mage `mage_mirror_mage` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 7 / 6 (total 20) |
| Strength | MODERATE |
| Ability | Mirror Image |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Mirror Image: The opposing fighter swaps ATK and DEF. |
| Role | Transformer |
| Stat budget | Total 20 (moderate): swaps the opponent's ATK and DEF; strong against lopsided fighters, risky against balanced ones. |
| Synergy combinations | Against Pirate brutes and Knight walls. |
| Intended counter-play | The swap is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); fighters with equal ATK and DEF lose nothing. |

## Alchemist `mage_alchemist` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 6 / 5 (total 18) |
| Strength | STRONG |
| Ability | Transmute |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Transmute: Your fighter converts all SPD into ATK. |
| Role | Converter |
| Stat budget | Total 18 (strong): converts all its SPD into ATK (7 becomes 12 ATK, SPD 0): +5 in Attack stance, but tie-breaks are lost. |
| Synergy combinations | Attack stance; Arcane Surge after the conversion is not possible (one multiplication, transformations in order). |
| Intended counter-play | Converts SPD into ATK and plays Attack: Defense stance beats it; ability suppression (Hex Binder, Void Oracle). |

## Battle Mage `mage_battle_mage` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Spellblade |
| Category | counter-based |
| Activation | Your final stance counters the opponent's |
| Rules text | Spellblade: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +3. |
| Role | Spellblade |
| Stat budget | Total 21 (weak): +3 Duel Power when it counters. |
| Synergy combinations | Prediction play; Mage tiers. |
| Intended counter-play | Its bonus needs a successful counter: avoid the stance it is likely to counter. Moon Veil, Shield Maiden or Smoke Screen cancel its counter bonus but not its own Duel Power +3; ability suppression (Hex Binder, Void Oracle) does. |

## Ley Walker `mage_ley_walker` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 6 / 7 / 8 (total 21) |
| Strength | WEAK |
| Ability | Ley Surge |
| Category | battlefield-event-based |
| Activation | The event is Chaotic Battlefield or the event is Heavy Fog |
| Rules text | Ley Surge: If the event is chaotic-battlefield or the event is heavy-fog: your fighter gets ATK +3. |
| Role | Event specialist (fast mage) |
| Stat budget | Total 21 (weak): +3 ATK under Chaotic Battlefield or Heavy Fog. |
| Synergy combinations | The loser's event choice. |
| Intended counter-play | Only active under Chaotic Battlefield or Heavy Fog: the loser choosing the event can avoid offering them. |

## Archmage `mage_archmage` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 7 / 5 / 4 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Archmage's Focus |
| Category | magic-amplification, passive |
| Activation | Every duel |
| Rules text | Archmage's Focus: Your fighter gets ATK +2, DEF +2; the beneficial amounts of your magic card get +2. |
| Role | Master caster |
| Stat budget | Total 16 (exceptional): +2 ATK and +2 DEF always, and own magic +2. |
| Synergy combinations | Every magic card; Mage tier II/III. |
| Intended counter-play | Its magic amplification is switched off by magic suppression; its SPD 4 loses tie-breaks and Speed stance pressures its DEF line. |

## Chronomancer `mage_chronomancer` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 6 / 5 / 6 (total 17) |
| Strength | STRONG |
| Ability | Time Twist |
| Category | score-based |
| Activation | Every duel |
| Rules text | Time Twist: Your fighter gets ATK +1 and +1 per duel already played this set. |
| Role | Late-set caster |
| Stat budget | Total 17 (strong): +1 ATK plus 1 per duel already played this set (+1 in duel 1, +5 in duel 5). |
| Synergy combinations | Kept for late duels. |
| Intended counter-play | Grows with the duels played: meet it early in a set, or play Defense stance against its Attack line. |

## Void Oracle `mage_void_oracle` — new

| | |
|---|---|
| Faction | Mage |
| ATK / DEF / SPD | 5 / 6 / 4 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Void Sight |
| Category | magic-negation |
| Activation | Every duel |
| Rules text | Void Sight: The opposing fighter's ability is suppressed; the opposing magic card is suppressed. |
| Role | Null zone |
| Stat budget | Total 15 (exceptional): suppresses both the opposing ability and the opposing magic. |
| Synergy combinations | Against exceptional abilities and decisive magic. |
| Intended counter-play | Its own stats are low (5/6/4): send a high-total fighter whose ability does not matter, and commit no magic into it. |

## Faction magic

| Card | Rules text | Role | Balance note |
|---|---|---|---|
| **Arcane Surge** `mage-arcane-surge` | Your fighter gets ATK ×1.5 (rounded down). Only Mage fighters can use this card. | Stat multiplication: ATK ×1.5. | +3 to +5 for typical Mage ATK; conflicts with Storm Caller (one multiplication per stat). |
| **Counterspell** `mage-counterspell` | The opposing magic card is suppressed; your fighter gets ATK +1. Only Mage fighters can use this card. | Magic negation: suppresses the opposing magic; +1 ATK. | Value depends on the opponent committing magic; +1 ATK otherwise. |
| **Transmutation** `mage-transmutation` | The opposing fighter converts up to 3 ATK into DEF. Only Mage fighters can use this card. | Stat conversion on the opponent: up to 3 ATK become DEF. | A prediction card: −3 against an attacking opponent, a gift to a defending one. |

## Synergies involving Mage

| Synergy | Structure | Rules text |
|---|---|---|
| **Mage Circle I** `mage-circle-i` | Mage tier I | Mage tier I: with exactly 2 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1. |
| **Mage Circle II** `mage-circle-ii` | Mage tier II | Mage tier II: with 3 or 4 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1, DEF +1. |
| **Mage Circle III** `mage-circle-iii` | Mage tier III | Mage tier III: with 5 Mage fighters drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +2, DEF +1; the beneficial amounts of your magic card get +1. |
| **Warded Arcanum (Knight)** `warded-arcanum-knight` | partnership Knight–Mage, Knight side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Warded Arcanum (Mage)** `warded-arcanum-mage` | partnership Knight–Mage, Mage side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Arcane Resonance** `arcane-resonance` | pair Mage → Mage | Battle order Mage → Mage: when your fighter of the previous duel of this set was a Mage and this one is a Mage, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Warded Charge** `warded-charge` | pair Mage → Knight | Battle order Mage → Knight: when your fighter of the previous duel of this set was a Mage and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Shielded Casting** `shielded-casting` | pair Knight → Mage | Battle order Knight → Mage: when your fighter of the previous duel of this set was a Knight and this one is a Mage, whatever the result. Your fighter gets ATK +2. |
| **Grand Ritual** `grand-ritual` | chain Mage → Mage → Mage | Chain Mage → Mage → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mage → Mage pair. Your fighter gets ATK +2, DEF +1; the beneficial amounts of your magic card get +1. |
| **Spellguard Formation** `spellguard-formation` | chain Knight → Mage → Knight | Chain Knight → Mage → Knight: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mage → Knight pair. Your fighter gets ATK +1, DEF +3. |
| **Arcane Ambush** `arcane-ambush` | chain Mage → Ninja → Pirate | Chain Mage → Ninja → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Pirate pair. Your fighter gets ATK +3. |
| **Silent Vanguard** `silent-vanguard` | chain Ninja → Knight → Mage | Chain Ninja → Knight → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Mage pair. Your fighter gets ATK +2, DEF +1. |
