# Celestial — Wave 3 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

**Identity.** Blessings, protection, purification and comebacks. Celestials are sturdy and even (average DEF about 6.8); their abilities protect them from harmful effects (purification prevents eligible effects before they apply, it never removes a resolved one), cancel counter bonuses, and grow when their side is behind or has just lost a duel.

**Partners** (`PartnershipMap.EXPANSION_1`): Beast (wave 2), Knight (wave 1), Samurai (wave 2), Spirit (wave 3).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Dawn Acolyte, Halo Guard, Sunlit Lancer, Star Pilgrim |
| MODERATE | Mercy Cleric, Lumen Priestess, Temple Keeper, Hope Bearer, Seraph Blade |
| STRONG | Choir Herald, Sanctum Guardian, Dawn Valkyrie, Radiant Archon |
| EXCEPTIONAL | Seraphim, Aurora Empress |

| Category | Characters |
|---|---|
| anti-counter | Sanctum Guardian |
| battlefield-event-based | Temple Keeper |
| magic-amplification | Lumen Priestess |
| magic-negation | Radiant Archon |
| opponent-based | Sunlit Lancer, Seraph Blade |
| passive | Halo Guard, Mercy Cleric, Sanctum Guardian, Seraphim |
| previous-defeat | Hope Bearer, Radiant Archon |
| roster-based | Star Pilgrim, Choir Herald |
| score-based | Dawn Acolyte, Dawn Valkyrie, Aurora Empress |

## Dawn Acolyte `celestial_dawn_acolyte` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 8 / 7 (total 21) |
| Strength | WEAK |
| Ability | Morning Prayer |
| Category | score-based |
| Activation | You are behind in the set |
| Rules text | Morning Prayer: If you are behind in the set: your fighter gets DEF +2, SPD +1. |
| Role | Defender (comeback) |
| Stat budget | Total 21 (weak): +2 DEF and +1 SPD only while behind in the set, so it never helps a side that is winning. |
| Synergy combinations | Heavenly Host tiers; Sacred Oath with Knight; Divine Blessing doubles its comeback. |
| Intended counter-play | Keep the score level or ahead; Speed beats its Defense, and Armor Shatter undoes its gain. |

## Halo Guard `celestial_halo_guard` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 8 / 7 (total 21) |
| Strength | WEAK |
| Ability | Purifying Halo |
| Category | passive |
| Activation | Always (one charge, stat effects only) |
| Rules text | Purifying Halo: Your fighter is protected from the next harmful opposing effect of kind stat. |
| Role | Defender (purification) |
| Stat budget | Total 21 (weak; 7/8/7 = 22 in the first proposal, the strongest weak line of the run, and 7/7/7 in the first refinement, which the stance-rule bots then played in Attack stance): prevents one harmful opposing stat effect (a curse, a tier or pair reduction); it does nothing against power, stance or counter effects, and nothing when the opponent has no curse. |
| Synergy combinations | Heavenly Host III (a second stat purification); Halo and Veil with Spirit. |
| Intended counter-play | Use power reductions (Broadside), stance tricks or two curses: only the first stat effect is prevented; its ATK is 6. |

## Sunlit Lancer `celestial_sunlit_lancer` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 8 / 7 / 6 (total 21) |
| Strength | WEAK |
| Ability | Smite the Wicked |
| Category | opponent-based |
| Activation | The opposing fighter is a Demon or an Undead |
| Rules text | Smite the Wicked: If the opposing fighter is a Demon or the opposing fighter is an Undead: your fighter gets ATK +3. |
| Role | Attacker (against Demons and Undead) |
| Stat budget | Total 21 (weak): +3 ATK only against two of the twelve factions, the identities Celestials oppose (the approved map makes them non-partners). |
| Synergy combinations | Heavenly Host tiers; Blessed Blade with Samurai. |
| Intended counter-play | Do not send a Demon or an Undead into it; against them, Defense stance answers its Attack. |

## Star Pilgrim `celestial_star_pilgrim` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 7 / 8 (total 21) |
| Strength | WEAK |
| Ability | Many Paths |
| Category | roster-based |
| Activation | You drafted fighters of at least 3 factions |
| Rules text | Many Paths: If you drafted fighters of at least 3 factions: your fighter gets DEF +1, SPD +1. |
| Role | All-rounder (mixed rosters) |
| Stat budget | Total 21 (weak): +1 DEF and +1 SPD when the drafted roster spans at least three factions, a reward for the mixed rosters that rarely get synergies. |
| Synergy combinations | Mixed and partnership decks; Twelve Banners. |
| Intended counter-play | A plain 6/8/9 line at most; Time Snare and Armor Shatter undo it. |

## Choir Herald `celestial_choir_herald` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 6 / 6 (total 18) |
| Strength | STRONG |
| Ability | Chorus of Light |
| Category | roster-based |
| Activation | Always (needs an active synergy of your own) |
| Rules text | Chorus of Light: The beneficial amounts of your synergies get +1. |
| Role | Support (synergy amplifier) |
| Stat budget | Total 18 (strong; a weak 7/7/7 in the first proposal, where it won 67–78% of its duels, and a moderate 6/7/6 in the first refinement, still 75% with the synergy bot): every beneficial amount of the own active synergies gets +1 (tier, partnership, pair or chain), so a tier II alone is worth two more stat points; nothing without a synergy. |
| Synergy combinations | Heavenly Host II and III, Guardian Choir, Heavenly Chorus, Sacred Oath. |
| Intended counter-play | Suppress its synergies (Seraph Blade, Signal Jammer) or its ability; in a mixed roster it is a plain 6/6/6. |

## Mercy Cleric `celestial_mercy_cleric` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 8 / 5 (total 19) |
| Strength | MODERATE |
| Ability | Purification |
| Category | passive |
| Activation | Always (two charges, stat and power effects) |
| Rules text | Purification: Your fighter is protected from the next 2 harmful opposing effects of kind stat or power; your fighter gets DEF +1. |
| Role | Defender (purification) |
| Stat budget | Total 19 (moderate): prevents the next two harmful opposing stat or power effects and +1 DEF; Dawn Sentinel blocks one effect of any kind at 20. |
| Synergy combinations | Heavenly Host tiers; Purify for four charges against curse-heavy decks. |
| Intended counter-play | Stance changes, swaps, conversions and counter effects pass; or suppress its ability. |

## Lumen Priestess `celestial_lumen_priestess` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 7 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Blessed Rite |
| Category | magic-amplification |
| Activation | You played a protection or enhancement magic card |
| Rules text | Blessed Rite: If you played a protection magic card or you played a enhancement magic card: your fighter gets ATK +2, DEF +1. |
| Role | All-rounder (protection magic) |
| Stat budget | Total 19 (moderate): +2 ATK and +1 DEF when it plays a protection or enhancement card (Spell Shield, Purify, Divine Blessing, Flame Blade, Iron Fortress, Lightning Dash), so the card also becomes a stat card. The first proposal accepted protection cards only and acted in 7–9% of its duels; Arcane Scholar (Mage, weak) gives +1/+1 for any magic card. |
| Synergy combinations | Purify, Divine Blessing, Spell Shield, Iron Fortress; Heavenly Host tiers. |
| Intended counter-play | Suppress its magic (the ability still counts the card, but the shield is gone) or its ability; it needs a magic card every time. |

## Temple Keeper `celestial_temple_keeper` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 7 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Sanctuary |
| Category | battlefield-event-based |
| Activation | The event has the tag weather or chaos |
| Rules text | Sanctuary: If the event is tagged weather or the event is tagged chaos: the event's effects on your fighter are removed; your fighter gets DEF +2. |
| Role | Defender (battlefield shelter) |
| Stat budget | Total 20 (moderate): under weather or chaos (Heavy Fog, Wind Festival, Chaotic Battlefield) the event no longer affects it and it gets +2 DEF; the event still applies to the opponent. |
| Synergy combinations | Heavenly Host tiers; strongest under Heavy Fog and Chaotic Battlefield. |
| Intended counter-play | Choose Blood Moon or Knight's Kingdom after winning; ability suppression. |

## Hope Bearer `celestial_hope_bearer` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 7 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Unbroken Hope |
| Category | previous-defeat |
| Activation | You lost the previous duel this set |
| Rules text | Unbroken Hope: If you lost the previous duel this set: your fighter gets Duel Power +4. |
| Role | All-rounder (comeback) |
| Stat budget | Total 19 (moderate): +4 Duel Power after a lost duel, from duel 2; Ash Paladin gets +2/+2 for the same condition. |
| Synergy combinations | Last Light and Divine Blessing; Heavenly Host tiers. |
| Intended counter-play | Win the duel after it has been played, or play it after its side won; Broadside cancels the bonus. |

## Seraph Blade `celestial_seraph_blade` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 7 / 6 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Ward of Silence |
| Category | opponent-based |
| Activation | Always (acts when the opponent has a pair or chain) |
| Rules text | Ward of Silence: The opposing battle-order synergy is suppressed; your fighter gets ATK +1. |
| Role | Disruptor (battle order) |
| Stat budget | Total 19 (moderate): the opponent's pair or chain of this duel is suppressed, and +1 ATK; nothing more against a side without a battle-order synergy. |
| Synergy combinations | Blessed Blade with Samurai; answers same-faction chains. |
| Intended counter-play | Play out of order (no pair to lose); ability suppression; its 8/6/6 line is ordinary. |

## Sanctum Guardian `celestial_sanctum_guardian` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 5 / 8 / 4 (total 17) |
| Strength | STRONG |
| Ability | Wall of Faith |
| Category | anti-counter, passive |
| Activation | Always |
| Rules text | Wall of Faith: The opposing fighter gets no counter bonus; your fighter gets DEF +2. |
| Role | Defender (unbreakable) |
| Stat budget | Total 17 (strong): the opponent never gets a counter bonus against it, and it gets +2 DEF; its low ATK and SPD keep its own power modest. The first proposal (a one-charge shield instead of the DEF) won 27–37% of its duels, because the shield rarely met a harmful effect; the first refinement (5/9/4) overshot to 70% with the synergy bot. |
| Synergy combinations | Heavenly Host tiers; Sacred Oath with Knight; Iron Fortress. |
| Intended counter-play | Win on stats: it is a 5/8/4 fighter; Speed stance beats its Defense on SPD (only the bonus is gone); ability suppression removes both parts. |

## Dawn Valkyrie `celestial_dawn_valkyrie` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 7 / 5 / 6 (total 18) |
| Strength | STRONG |
| Ability | Turn the Tide |
| Category | score-based |
| Activation | You are behind in the set |
| Rules text | Turn the Tide: If you are behind in the set: your fighter gets Duel Power +5. |
| Role | Striker (comeback) |
| Stat budget | Total 18 (strong): +5 Duel Power only while behind in the set; it is an 18-total fighter otherwise. Measured for deliberate losing (specification 11). |
| Synergy combinations | Divine Blessing, Last Light; Blessed Hunt with Beast. |
| Intended counter-play | Stay level or ahead; Broadside and power reductions; ability suppression. |

## Radiant Archon `celestial_radiant_archon` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 7 / 6 / 5 (total 18) |
| Strength | STRONG |
| Ability | Judgment |
| Category | magic-negation, previous-defeat |
| Activation | Always (ATK); you lost the previous duel this set (suppression) |
| Rules text | Judgment: Your fighter gets ATK +2. If you lost the previous duel this set: the opposing fighter's ability is suppressed. |
| Role | Disruptor (comeback) |
| Stat budget | Total 18 (strong; 17 in the first proposal, 33% of its duels under random play): +2 ATK every duel, and after a lost duel the opposing ability is suppressed. |
| Synergy combinations | Hope Bearer and Dawn Valkyrie in a comeback order; Heavenly Host tiers. |
| Intended counter-play | Send a fighter whose value is in its stats rather than its ability; it is a 9/6/5 line. |

## Seraphim `celestial_seraphim` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 5 / 6 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Sixfold Wings |
| Category | passive |
| Activation | Always |
| Rules text | Sixfold Wings: Your fighter is protected from the next 2 harmful opposing effects; your fighter gets ATK +2, DEF +1, SPD +1. |
| Role | All-rounder (blessed) |
| Stat budget | Total 16 (exceptional): +2 ATK, +1 DEF, +1 SPD and protection from the next two harmful opposing effects of any kind, every duel. |
| Synergy combinations | Heavenly Host tiers; Purify for four charges; Halo and Veil. |
| Intended counter-play | It is a 7/7/6 fighter after the bonus: win on stats; ability suppression removes the protection. |

## Aurora Empress `celestial_aurora_empress` — new

| | |
|---|---|
| Faction | Celestial |
| ATK / DEF / SPD | 6 / 5 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Miracle |
| Category | score-based |
| Activation | Always (ATK); you are behind in the set (every stat) |
| Rules text | Miracle: Your fighter gets ATK +2. If you are behind in the set: your fighter gets ATK +2, DEF +2, SPD +2. |
| Role | Commander (comeback) |
| Stat budget | Total 16 (exceptional): +2 ATK every duel (an 8/5/5 line), and +2 to every stat while behind (10/7/7). |
| Synergy combinations | Divine Blessing; Sacred Oath and Blessed Blade. |
| Intended counter-play | Keep the lead before it is played; multi-stat curses; ability suppression. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Divine Blessing** `celestial-divine-blessing` | enhancement | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. | Blessing: +1 to every stat, +2 to every stat while behind. | The universal +3 anchor spread over three stats; twice the anchor only while behind (comeback). |
| **Purify** `celestial-purify` | protection | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. | Purification: prevents the next two harmful opposing stat, power or transformation effects; +1 DEF. | Two filtered charges instead of Spell Shield's one of any kind; stance and counter effects pass. It prevents effects, it never removes one that has already resolved (Q-24). |
| **Last Light** `celestial-last-light` | strike | Your fighter gets Duel Power +2. If you lost the previous duel this set: your fighter gets Duel Power +3. Only Celestial fighters can use this card. | Comeback strike: +2 Duel Power, +5 after a lost duel. | Below the anchor normally, above it after a defeat; Broadside-sized only when the side needs it. |

## Synergies involving Celestial

| Synergy | Structure | Rules text |
|---|---|---|
| **Heavenly Host I** `celestial-host-i` | Celestial tier I | Celestial tier I: with exactly 2 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Heavenly Host II** `celestial-host-ii` | Celestial tier II | Celestial tier II: with 3 or 4 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +1. |
| **Heavenly Host III** `celestial-host-iii` | Celestial tier III | Celestial tier III: with 5 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +2; your fighter is protected from the next harmful opposing effect of kind stat. |
| **Sacred Oath (Knight)** `sacred-oath-knight` | partnership Celestial–Knight, Knight side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Sacred Oath (Celestial)** `sacred-oath-celestial` | partnership Celestial–Knight, Celestial side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Blessed Blade (Samurai)** `blessed-blade-samurai` | partnership Celestial–Samurai, Samurai side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets SPD +1. |
| **Blessed Blade (Celestial)** `blessed-blade-celestial` | partnership Celestial–Samurai, Celestial side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1. |
| **Sacred Grove (Beast)** `sacred-grove-beast` | partnership Beast–Celestial, Beast side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets DEF +1. |
| **Sacred Grove (Celestial)** `sacred-grove-celestial` | partnership Beast–Celestial, Celestial side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Celestial)** `halo-and-veil-celestial` | partnership Celestial–Spirit, Celestial side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Spirit)** `halo-and-veil-spirit` | partnership Celestial–Spirit, Spirit side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Guardian Choir** `guardian-choir` | pair Celestial → Celestial | Battle order Celestial → Celestial: when your fighter of the previous duel of this set was a Celestial and this one is a Celestial, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Holy Vanguard** `holy-vanguard` | pair Knight → Celestial | Battle order Knight → Celestial: when your fighter of the previous duel of this set was a Knight and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Shield** `blessed-shield` | pair Celestial → Knight | Battle order Celestial → Knight: when your fighter of the previous duel of this set was a Celestial and this one is a Knight, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Guarded Prayer** `guarded-prayer` | pair Samurai → Celestial | Battle order Samurai → Celestial: when your fighter of the previous duel of this set was a Samurai and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Stance** `blessed-stance` | pair Celestial → Samurai | Battle order Celestial → Samurai: when your fighter of the previous duel of this set was a Celestial and this one is a Samurai, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Grove Blessing** `grove-blessing` | pair Beast → Celestial | Battle order Beast → Celestial: when your fighter of the previous duel of this set was a Beast and this one is a Celestial, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Blessed Hunt** `blessed-hunt` | pair Celestial → Beast | Battle order Celestial → Beast: when your fighter of the previous duel of this set was a Celestial and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Purified Spirit** `purified-spirit` | pair Celestial → Spirit | Battle order Celestial → Spirit: when your fighter of the previous duel of this set was a Celestial and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Spirit Light** `spirit-light` | pair Spirit → Celestial | Battle order Spirit → Celestial: when your fighter of the previous duel of this set was a Spirit and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Heavenly Chorus** `heavenly-chorus` | chain Celestial → Celestial → Celestial | Chain Celestial → Celestial → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Celestial → Celestial pair. Your fighter gets ATK +1, DEF +2. |
| **Sacred Mist** `sacred-mist` | chain Celestial → Spirit → Celestial | Chain Celestial → Spirit → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Celestial pair. Your fighter gets DEF +2, SPD +1. |
