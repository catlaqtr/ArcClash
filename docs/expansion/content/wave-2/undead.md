# Undead — Wave 2 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

**Identity.** Attrition, weakening, previous defeats and comeback mechanics. Undead are slow and sturdy (average SPD about 5.9, DEF about 6.7); their abilities grow with the duels played, the duels they lost and the opponent's wins, and weaken the opposing fighter rather than raise their own.

**Partners** (`PartnershipMap.EXPANSION_1`): Demon (available), Mech (later wave), Pirate (available), Spirit (later wave).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Skeleton Sentry, Grave Digger, Restless Shade, Crypt Guard, Bone Archer |
| MODERATE | Ghoul, Plague Bearer, Wraith, Revenant, Necro Acolyte |
| STRONG | Grave Warden, Banshee, Gravebound Champion |
| EXCEPTIONAL | Lich, Death Shepherd |

| Category | Characters |
|---|---|
| anti-counter | Gravebound Champion |
| battle-order | Crypt Guard |
| battlefield-event-based | Bone Archer |
| magic-amplification | Necro Acolyte |
| passive | Banshee |
| previous-defeat | Grave Digger, Ghoul, Wraith, Revenant, Lich |
| score-based | Restless Shade, Ghoul, Necro Acolyte, Grave Warden, Gravebound Champion, Death Shepherd |
| stance-based | Skeleton Sentry |
| stat-manipulation | Plague Bearer |

## Skeleton Sentry `undead_skeleton_sentry` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 6 / 8 / 7 (total 21) |
| Strength | WEAK |
| Ability | Rattling Guard |
| Category | stance-based |
| Activation | You chose Defense stance |
| Rules text | Rattling Guard: If you chose Defense stance: the opposing fighter gets SPD -2. |
| Role | Defender |
| Stat budget | Total 21 (weak): in Defense stance -2 SPD on the opponent, blunting the Speed stance that counters Defense. |
| Synergy combinations | Undead tiers; Endless March after another Undead. |
| Intended counter-play | Attack is countered by it anyway; a large SPD lead still wins in Speed stance. |

## Grave Digger `undead_grave_digger` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 7 / 8 / 6 (total 21) |
| Strength | WEAK |
| Ability | Dig Deep |
| Category | previous-defeat |
| Activation | You lost the previous duel this set |
| Rules text | Dig Deep: If you lost the previous duel this set: your fighter gets DEF +3. |
| Role | Defender (comeback) |
| Stat budget | Total 21 (weak): +3 DEF only after a lost duel, from duel 2. |
| Synergy combinations | Undead tiers; Ghost Ship with Pirate. |
| Intended counter-play | Play it after a win of its side, or use Speed stance against its Defense. |

## Restless Shade `undead_restless_shade` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 6 / 7 / 8 (total 21) |
| Strength | WEAK |
| Ability | Lingering Chill |
| Category | score-based |
| Activation | Always (grows with the duels played) |
| Rules text | Lingering Chill: The opposing fighter gets SPD -1 per duel already played this set. |
| Role | Speedster (attrition) |
| Stat budget | Total 21 (weak): -1 SPD on the opponent per duel already played (0 in duel 1, up to -4 in duel 5). |
| Synergy combinations | Undead tiers; Death Shepherd and Grave Chill also grow with the set. |
| Intended counter-play | Play it out early, or answer it with ATK and DEF rather than SPD. |

## Crypt Guard `undead_crypt_guard` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 7 / 8 / 7 (total 22) |
| Strength | WEAK |
| Ability | Endless Watch |
| Category | battle-order |
| Activation | Your previous fighter this set was an Undead |
| Rules text | Endless Watch: If your previous fighter this set was an Undead: your fighter gets ATK +1, DEF +1. |
| Role | Defender (formation) |
| Stat budget | Total 22 (weak): +1 ATK and +1 DEF after another Undead, from duel 2. |
| Synergy combinations | Endless March and Army of the Dead; Undead tiers. |
| Intended counter-play | Speed counters its Defense; its bonus is small. |

## Bone Archer `undead_bone_archer` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Grave Volley |
| Category | battlefield-event-based |
| Activation | The event has the tag night or the tag weather |
| Rules text | Grave Volley: If the event is tagged night or the event is tagged weather: your fighter gets ATK +2. |
| Role | Attacker (gloom) |
| Stat budget | Total 21 (weak): +2 ATK under Blood Moon, Heavy Fog or Wind Festival (three of five events). |
| Synergy combinations | Ghost Ship with Pirate (Ghostly Boarding); Undead tiers. |
| Intended counter-play | Defense counters its Attack; the bonus is small. |

## Ghoul `undead_ghoul` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Feast on the Fallen |
| Category | previous-defeat, score-based |
| Activation | Always (grows with your defeats) |
| Rules text | Feast on the Fallen: Your fighter gets ATK +1 and +1 per duel you lost this set. |
| Role | Attacker (comeback) |
| Stat budget | Total 19 (moderate): +1 ATK and +1 per duel its side lost this set (1–3). |
| Synergy combinations | Undead tiers; Raise the Fallen; Unholy Covenant. |
| Intended counter-play | Win early; Defense counters its Attack. |

## Plague Bearer `undead_plague_bearer` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 5 / 8 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Rot |
| Category | stat-manipulation |
| Activation | Always |
| Rules text | Rot: Both fighters' ATK become their average (rounded down). |
| Role | Defender (leveller) |
| Stat budget | Total 19 (moderate): both fighters' ATK become their average: against an ATK 9 opponent, 9 and 5 become 7 and 7. |
| Synergy combinations | Undead tiers; Endless March. |
| Intended counter-play | Low-ATK opponents lose nothing; protection (transformations) blocks it. |

## Wraith `undead_wraith` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 7 / 5 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Soul Chill |
| Category | previous-defeat |
| Activation | You lost the previous duel this set |
| Rules text | Soul Chill: If you lost the previous duel this set: the opposing fighter gets ATK -3. |
| Role | Curser (revenge) |
| Stat budget | Total 19 (moderate): -3 ATK on the opponent after a lost duel, from duel 2. |
| Synergy combinations | Undead tiers; Unholy Covenant. |
| Intended counter-play | Play Speed or Defense against it; protection blocks it; win the duel before. |

## Revenant `undead_revenant` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 7 / 7 / 5 (total 19) |
| Strength | MODERATE |
| Ability | Return from the Grave |
| Category | previous-defeat |
| Activation | You lost at least 2 duels in a row just before this one |
| Rules text | Return from the Grave: If you lost at least 2 duels in a row just before this one: your fighter gets ATK +3, DEF +3. |
| Role | All-rounder (last resort) |
| Stat budget | Total 19 (moderate): +3 ATK and +3 DEF only after at least two defeats in a row, a 0–2 or 1–3 rescue. |
| Synergy combinations | Undead tiers; Ghoul and Lich also grow with defeats. |
| Intended counter-play | It needs two lost duels in a row: lose one in between, or keep your lead and accept one hard duel. |

## Necro Acolyte `undead_necro_acolyte` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Grave Magic |
| Category | magic-amplification, score-based |
| Activation | You are not ahead in the set |
| Rules text | Grave Magic: Unless you are ahead in the set: your fighter gets ATK +2; the beneficial amounts of your magic card get +2. |
| Role | Caster (comeback) |
| Stat budget | Total 19 (moderate): unless its side leads, +2 ATK and +2 to its magic card's beneficial amounts. |
| Synergy combinations | Raise the Fallen, Grave Chill; Ghost Ship and Unholy Covenant. |
| Intended counter-play | Take the lead before it is played; suppress its magic. |

## Grave Warden `undead_grave_warden` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 6 / 8 / 4 (total 18) |
| Strength | STRONG |
| Ability | Toll of the Grave |
| Category | score-based |
| Activation | Always (grows with the opponent's wins) |
| Rules text | Toll of the Grave: The opposing fighter gets ATK -2 and -1 per duel the opponent won this set. |
| Role | Defender (attrition) |
| Stat budget | Total 18 (strong): -2 ATK on the opponent and -1 more per duel the opponent won this set (-2 to -4). |
| Synergy combinations | Undead tiers; Endless March. |
| Intended counter-play | Speed counters its Defense and its SPD is 4; protection blocks it. |

## Banshee `undead_banshee` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 6 / 5 / 7 (total 18) |
| Strength | STRONG |
| Ability | Wail |
| Category | passive |
| Activation | Always |
| Rules text | Wail: The opposing fighter gets ATK -2, DEF -2. |
| Role | Curser |
| Stat budget | Total 18 (strong): -2 ATK and -2 DEF on every opponent. |
| Synergy combinations | Undead tiers; Unholy Covenant with Demon curses. |
| Intended counter-play | Protection absorbs it; Speed stance loses least. |

## Gravebound Champion `undead_gravebound_champion` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 7 / 6 / 5 (total 18) |
| Strength | STRONG |
| Ability | Undying Will |
| Category | anti-counter, score-based |
| Activation | You are not ahead in the set |
| Rules text | Undying Will: Unless you are ahead in the set: your fighter gets ATK +2, DEF +2; the opposing fighter gets no counter bonus. |
| Role | All-rounder (holds the line) |
| Stat budget | Total 18 (strong): unless its side leads, +2 ATK, +2 DEF and no counter bonus for the opponent. |
| Synergy combinations | Undead tiers; Ghost Ship with Pirate. |
| Intended counter-play | Take the lead before it is played; ability suppression. |

## Lich `undead_lich` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 5 / 6 / 4 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Phylactery |
| Category | previous-defeat |
| Activation | Always (grows with your defeats) |
| Rules text | Phylactery: Your fighter gets ATK +1 and +1 per duel you lost this set; your fighter gets DEF +1 and +1 per duel you lost this set. |
| Role | All-rounder (grows with defeats) |
| Stat budget | Total 15 (exceptional): +1 ATK and +1 DEF, and +1 each per duel its side lost (+1/+1 to +3/+3). |
| Synergy combinations | Raise the Fallen; Undead tiers; Necro Acolyte. |
| Intended counter-play | Win the early duels so it stays small; Speed counters its Defense; its SPD is 4. |

## Death Shepherd `undead_death_shepherd` — new

| | |
|---|---|
| Faction | Undead |
| ATK / DEF / SPD | 5 / 5 / 5 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Harvest of Years |
| Category | score-based |
| Activation | Always (grows with the duels played) |
| Rules text | Harvest of Years: The opposing fighter gets ATK -1 and -1 per duel already played this set; the opposing fighter gets DEF -1 and -1 per duel already played this set. |
| Role | Curser (attrition) |
| Stat budget | Total 15 (exceptional): -1 ATK and -1 DEF on the opponent, and -1 more each per duel already played (-1/-1 in duel 1, -5/-5 in duel 5). |
| Synergy combinations | Restless Shade and Grave Chill also grow with the set; Undead tiers. |
| Intended counter-play | Force it out early (it is a 5/5/5 fighter in duel 1); protection blocks it. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Grave Chill** `undead-grave-chill` | curse | The opposing fighter gets ATK -1 and -1 per duel already played this set. Only Undead fighters can use this card. | Attrition curse: -1 ATK and -1 more per duel already played (-1 to -5). | Below the anchor early, above it late; the Undead plan is to hold it. |
| **Raise the Fallen** `undead-raise-the-fallen` | enhancement | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. | Comeback: +2 ATK and +1 per duel your side lost (2–4). | At the anchor after one defeat; with Lich and Ghoul it carries a losing set. |
| **Deathless** `undead-deathless` | protection | Your fighter is protected from the next harmful opposing effect. If you are behind in the set: your fighter gets DEF +3. Only Undead fighters can use this card. | Protection; +3 DEF while behind. | Spell Shield plus a comeback DEF bonus. |

## Synergies involving Undead

| Synergy | Structure | Rules text |
|---|---|---|
| **Undead Horde I** `undead-horde-i` | Undead tier I | Undead tier I: with exactly 2 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1. |
| **Undead Horde II** `undead-horde-ii` | Undead tier II | Undead tier II: with 3 or 4 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Undead Horde III** `undead-horde-iii` | Undead tier III | Undead tier III: with 5 Undead fighters drafted this set (played ones included), for your Undead fighter. Your fighter gets DEF +1; the opposing fighter gets ATK -2. |
| **Ghost Ship (Pirate)** `ghost-ship-pirate` | partnership Pirate–Undead, Pirate side | Pirate and Undead partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets DEF +1. |
| **Ghost Ship (Undead)** `ghost-ship-undead` | partnership Pirate–Undead, Undead side | Pirate and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets ATK +1. |
| **Unholy Covenant (Demon)** `unholy-covenant-demon` | partnership Demon–Undead, Demon side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. The opposing fighter gets DEF -1. |
| **Unholy Covenant (Undead)** `unholy-covenant-undead` | partnership Demon–Undead, Undead side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. The opposing fighter gets ATK -1. |
| **Endless March** `endless-march` | pair Undead → Undead | Battle order Undead → Undead: when your fighter of the previous duel of this set was an Undead and this one is an Undead, whatever the result. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Drowned Crew** `drowned-crew` | pair Pirate → Undead | Battle order Pirate → Undead: when your fighter of the previous duel of this set was a Pirate and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Ghostly Boarding** `ghostly-boarding` | pair Undead → Pirate | Battle order Undead → Pirate: when your fighter of the previous duel of this set was an Undead and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Raised by Fire** `raised-by-fire` | pair Demon → Undead | Battle order Demon → Undead: when your fighter of the previous duel of this set was a Demon and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Grave Offering** `grave-offering` | pair Undead → Demon | Battle order Undead → Demon: when your fighter of the previous duel of this set was an Undead and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Army of the Dead** `army-of-the-dead` | chain Undead → Undead → Undead | Chain Undead → Undead → Undead: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Undead → Undead pair. Your fighter gets DEF +2; the opposing fighter gets ATK -2. |
| **Cycle of Damnation** `cycle-of-damnation` | chain Demon → Undead → Demon | Chain Demon → Undead → Demon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Undead → Demon pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Final Hunt** `final-hunt` | chain Undead → Beast → Samurai | Chain Undead → Beast → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Your fighter gets ATK +2, DEF +1. |
