# Knight — Wave 1 design sheet

> **Approved development content (2026-12-10), not published.** The owner approved Wave 1 as development content; every value remains subject to comprehensive balancing after the remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do not edit by hand.

**Identity.** Defense, protection, resistance and formations. Knights have the highest DEF, shields and stance locks against tricks, and grow with the number of Knights in the roster (formations).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10.

| Strength | Characters |
|---|---|
| WEAK | Shield Maiden, Oathkeeper, Grail Seeker, Iron Charger |
| MODERATE | Iron Guard, Sun Lancer, Stone Wall, Dawn Sentinel, Ash Paladin, Gate Breaker, Silver Templar |
| STRONG | Bastion Warden, Banner Bearer |
| EXCEPTIONAL | Lionheart, Vow Keeper |

| Category | Characters |
|---|---|
| anti-counter | Shield Maiden |
| battle-order | Sun Lancer, Iron Charger |
| battlefield-event-based | Grail Seeker |
| magic-negation | Silver Templar |
| passive | Dawn Sentinel, Vow Keeper |
| previous-defeat | Ash Paladin |
| roster-based | Iron Guard, Banner Bearer |
| score-based | Oathkeeper |
| stance-based | Bastion Warden, Gate Breaker |
| stance-manipulation | Stone Wall |
| stat-manipulation | Lionheart |

## Iron Guard `knight_iron_guard` — retained

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 5 / 10 / 4 (total 19) |
| Prototype-2 stats | 5 / 10 / 3 (total 18, no ability) |
| Strength | MODERATE |
| Ability | Iron Formation |
| Category | roster-based |
| Activation | Your roster has 3+ Knights |
| Rules text | Iron Formation: If you drafted at least 3 Knight fighters: your fighter gets DEF +2. |
| Role | Wall (formation) |
| Stat budget | Total 19 (moderate): +2 DEF with three or more Knights in the roster. |
| Synergy combinations | Knight tier II; Defense stance. |
| Intended counter-play | Needs three drafted Knights; its SPD 4 loses to Speed stance (Speed beats Defense). |

## Sun Lancer `knight_sun_lancer` — retained

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 8 / 7 / 5 (total 20) |
| Prototype-2 stats | 8 / 7 / 5 (total 20, no ability) |
| Strength | MODERATE |
| Ability | Lance Charge |
| Category | battle-order |
| Activation | Your previous fighter this set was a Knight |
| Rules text | Lance Charge: If your previous fighter this set was a Knight: your fighter gets ATK +2. |
| Role | Attacking knight |
| Stat budget | Total 20 (moderate): +2 ATK after a Knight. |
| Synergy combinations | Knight → Knight pair (Shield Wall) and Knight chains. |
| Intended counter-play | Only after a Knight: the battle order warns you; Defense stance beats its Attack. |

## Stone Wall `knight_stone_wall` — retained

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 4 / 10 / 5 (total 19) |
| Prototype-2 stats | 4 / 10 / 4 (total 18, no ability) |
| Strength | MODERATE |
| Ability | Unmoving |
| Category | stance-manipulation |
| Activation | Every duel |
| Rules text | Unmoving: Opposing effects cannot change your fighter's stance; your fighter gets DEF +1. |
| Role | Immovable wall |
| Stat budget | Total 19 (moderate): its stance cannot be changed by the opponent, and +1 DEF. Balance iteration 1 (approved 2026-12-10): 5/10/6 weak → 4/10/5 moderate; the stance lock is judged a moderate ability, and the first proposal won 72% of its duels (64% even under random play). |
| Synergy combinations | The answer to Ninja and Mage stance tricks; Defense stance. |
| Intended counter-play | Its lock stops only stance changes: Speed stance beats its Defense, and stat curses or steals still work. |

## Dawn Sentinel `knight_dawn_sentinel` — retained

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 7 / 8 / 5 (total 20) |
| Prototype-2 stats | 7 / 8 / 5 (total 20, no ability) |
| Strength | MODERATE |
| Ability | Dawn Ward |
| Category | passive |
| Activation | Every duel |
| Rules text | Dawn Ward: Your fighter is protected from the next harmful opposing effect; your fighter gets DEF +1. |
| Role | Protector |
| Stat budget | Total 20 (moderate): a one-charge shield against the first harmful opposing effect, and +1 DEF. |
| Synergy combinations | Against Pirate thieves and curses; Knight–Mage partnership. |
| Intended counter-play | Its one protection charge absorbs only the first harmful opposing effect: lead with a cheap one, or win on stats; Speed stance beats its Defense line. |

## Ash Paladin `knight_ash_paladin` — retained

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 7 / 8 / 4 (total 19) |
| Prototype-2 stats | 7 / 9 / 4 (total 20, no ability) |
| Strength | MODERATE |
| Ability | Ashen Resolve |
| Category | previous-defeat |
| Activation | You lost the previous duel |
| Rules text | Ashen Resolve: If you lost the previous duel this set: your fighter gets ATK +2, DEF +2. |
| Role | Comeback defender |
| Stat budget | Total 19 (moderate): +2 ATK and +2 DEF after a lost duel. |
| Synergy combinations | Late in a set; Knight tiers. |
| Intended counter-play | Needs a lost previous duel: after it loses, expect ATK +2 DEF +2; ability suppression (Hex Binder, Void Oracle); its SPD 4 loses tie-breaks. |

## Bastion Warden `knight_bastion_warden` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 5 / 9 / 4 (total 18) |
| Strength | STRONG |
| Ability | Bastion |
| Category | stance-based |
| Activation | You submit Defense stance |
| Rules text | Bastion: If you chose Defense stance: your fighter gets DEF +3. |
| Role | Defense specialist |
| Stat budget | Total 18 (strong): +3 DEF in Defense stance (+6 Duel Power); predictable, so Speed answers it. |
| Synergy combinations | Knight tiers; Iron Fortress. |
| Intended counter-play | Only gains in Defense stance: Speed stance beats it. |

## Shield Maiden `knight_shield_maiden` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 6 / 8 / 7 (total 21) |
| Strength | WEAK |
| Ability | Steadfast |
| Category | anti-counter |
| Activation | The opponent's final stance counters yours |
| Rules text | Steadfast: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| Role | Anti-counter defender |
| Stat budget | Total 21 (weak): cancels the opponent's counter bonus when countered. Balance iteration 1 (approved 2026-12-10): 6/9/6 → 6/8/7, so Speed punishes it a little more. |
| Synergy combinations | Knight tiers; a safe pick into uncertainty. |
| Intended counter-play | Cancels only your counter bonus: win on stats with a high-total fighter, or stop the cancellation with protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield). |

## Banner Bearer `knight_banner_bearer` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 6 / 7 / 4 (total 17) |
| Strength | STRONG |
| Ability | Rally |
| Category | roster-based |
| Activation | Every duel |
| Rules text | Rally: Your fighter gets DEF +1 per Knight fighter you drafted. |
| Role | Formation anchor |
| Stat budget | Total 17 (strong): +1 DEF per Knight in the roster (1–5). |
| Synergy combinations | Knight tier II/III; Rally Banner. |
| Intended counter-play | Scales with drafted Knights; its SPD 4 loses to Speed stance; ability suppression (Hex Binder, Void Oracle). |

## Oathkeeper `knight_oathkeeper` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 7 / 8 / 6 (total 21) |
| Strength | WEAK |
| Ability | Last Stand |
| Category | score-based |
| Activation | The opponent has exactly 2 duel wins |
| Rules text | Last Stand: If the opponent has exactly 2 duel wins this set: your fighter gets ATK +2, DEF +2. |
| Role | Last line |
| Stat budget | Total 21 (weak): +2 ATK and +2 DEF when the opponent is one win from the set. |
| Synergy combinations | Kept for the decisive duels. |
| Intended counter-play | Only when its opponent has exactly 2 duel wins: expect it at 2–x and plan Speed stance or ability suppression (Hex Binder, Void Oracle). |

## Grail Seeker `knight_grail_seeker` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Kingdom's Champion |
| Category | battlefield-event-based |
| Activation | The event is Knight's Kingdom or the event is Blood Moon |
| Rules text | Kingdom's Champion: If the event is knights-kingdom or the event is blood-moon: your fighter gets ATK +2. |
| Role | Event specialist |
| Stat budget | Total 21 (weak): +2 ATK under Knight's Kingdom or Blood Moon. |
| Synergy combinations | The loser's event choice. |
| Intended counter-play | Only active under Knight's Kingdom or Blood Moon: the loser choosing the event can avoid offering them. |

## Gate Breaker `knight_gate_breaker` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 8 / 7 / 4 (total 19) |
| Strength | MODERATE |
| Ability | Breach |
| Category | stance-based |
| Activation | You submit Attack stance |
| Rules text | Breach: If you chose Attack stance: the opposing fighter gets DEF -2. |
| Role | Siege knight |
| Stat budget | Total 19 (moderate): in Attack stance the opponent loses 2 DEF. |
| Synergy combinations | Knight → Knight pair; against defenders. |
| Intended counter-play | Only in Attack stance: Defense stance beats it, and protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield) stops the DEF -2. |

## Silver Templar `knight_silver_templar` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 7 / 8 / 4 (total 19) |
| Strength | MODERATE |
| Ability | Silver Ward |
| Category | magic-negation |
| Activation | Every duel |
| Rules text | Silver Ward: The opposing magic card is suppressed. |
| Role | Spell breaker |
| Stat budget | Total 19 (moderate): suppresses the opponent's committed magic. |
| Synergy combinations | Against Mages and magic-heavy finishes; Knight–Mage partnership. |
| Intended counter-play | Suppresses only magic: commit no magic against it, or win on stats; ability suppression (Hex Binder, Void Oracle) removes its ability. |

## Iron Charger `knight_iron_charger` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 7 / 8 / 6 (total 21) |
| Strength | WEAK |
| Ability | Arcane Gallop |
| Category | battle-order |
| Activation | Your previous fighter this set was a Mage |
| Rules text | Arcane Gallop: If your previous fighter this set was a Mage: your fighter gets ATK +1, SPD +1. |
| Role | Fast knight |
| Stat budget | Total 21 (weak): +1 ATK and +1 SPD after a Mage. Balance iteration 1 (approved 2026-12-10): 7/8/7 → 7/8/6; DEF stays its highest stat. |
| Synergy combinations | Mage → Knight pair (Warded Charge) and the Knight → Mage → Knight chain. |
| Intended counter-play | Only after a Mage: the battle order warns you; Speed stance beats its Defense line. |

## Lionheart `knight_lionheart` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 6 / 7 / 3 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Lion's Oath |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Lion's Oath: Your fighter gets DEF ×1.5 (rounded down); your fighter gets ATK +2. |
| Role | Champion |
| Stat budget | Total 16 (exceptional): DEF ×1.5 (after additive changes) and +2 ATK. |
| Synergy combinations | Knight tiers and Iron Fortress (multiplied). |
| Intended counter-play | Multiplies DEF, so it wants Defense stance: Speed stance beats it; ability suppression (Hex Binder, Void Oracle) removes the multiplication (Duel Lab N1, N3). |

## Vow Keeper `knight_vow_keeper` — new

| | |
|---|---|
| Faction | Knight |
| ATK / DEF / SPD | 5 / 7 / 3 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Holy Bulwark |
| Category | passive |
| Activation | Every duel |
| Rules text | Holy Bulwark: Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +3. |
| Role | Guardian |
| Stat budget | Total 15 (exceptional): a two-charge shield and +3 DEF. |
| Synergy combinations | Against effect-heavy Pirate and Mage decks. |
| Intended counter-play | Its two protection charges absorb harmful effects but not stats: win on stats, and Speed stance beats its Defense line (SPD 3). |

## Faction magic

| Card | Rules text | Role | Balance note |
|---|---|---|---|
| **Aegis** `knight-aegis` | Your fighter is protected from the next 2 harmful opposing effects; your fighter gets DEF +1. Only Knight fighters can use this card. | Magic protection with two charges. | Two harmful effects blocked; +1 DEF keeps it useful against plain stat decks. |
| **Hold the Line** `knight-hold-the-line` | Opposing effects cannot change your fighter's stance; your fighter gets DEF +3. Only Knight fighters can use this card. | Stance lock and +3 DEF. | The universal +3 anchor plus immunity to stance tricks. |
| **Rally Banner** `knight-rally-banner` | Your fighter gets DEF +1 and +1 per Knight fighter you drafted. Only Knight fighters can use this card. | Formation: +1 DEF plus 1 per Knight in the roster (2–6). | Below the anchor in a mixed roster, above it in a Knight formation. |

## Synergies involving Knight

| Synergy | Structure | Rules text |
|---|---|---|
| **Knight Guard I** `knight-guard-i` | Knight tier I | Knight tier I: with exactly 2 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets DEF +1. |
| **Knight Guard II** `knight-guard-ii` | Knight tier II | Knight tier II: with 3 or 4 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets DEF +2. |
| **Knight Guard III** `knight-guard-iii` | Knight tier III | Knight tier III: with 5 Knight fighters drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1, DEF +2. |
| **Warded Arcanum (Knight)** `warded-arcanum-knight` | partnership Knight–Mage, Knight side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Warded Arcanum (Mage)** `warded-arcanum-mage` | partnership Knight–Mage, Mage side | Knight and Mage partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Shield Wall** `shield-wall` | pair Knight → Knight | Battle order Knight → Knight: when your fighter of the previous duel of this set was a Knight and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Warded Charge** `warded-charge` | pair Mage → Knight | Battle order Mage → Knight: when your fighter of the previous duel of this set was a Mage and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Shielded Casting** `shielded-casting` | pair Knight → Mage | Battle order Knight → Mage: when your fighter of the previous duel of this set was a Knight and this one is a Mage, whatever the result. Your fighter gets ATK +2. |
| **Unbroken Line** `unbroken-line` | chain Knight → Knight → Knight | Chain Knight → Knight → Knight: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Knight pair. Your fighter gets DEF +3. |
| **Spellguard Formation** `spellguard-formation` | chain Knight → Mage → Knight | Chain Knight → Mage → Knight: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mage → Knight pair. Your fighter gets ATK +1, DEF +3. |
| **Silent Vanguard** `silent-vanguard` | chain Ninja → Knight → Mage | Chain Ninja → Knight → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Mage pair. Your fighter gets ATK +2, DEF +1. |
