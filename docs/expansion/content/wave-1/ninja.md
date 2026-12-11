# Ninja — Wave 1 design sheet

> **Approved development content (2026-12-10), not published.** The owner approved Wave 1 as development content; every value remains subject to comprehensive balancing after the remaining factions and the advanced CPU strategies (expansion roadmap E5, E10), and `expansion-1` is not published. Generated from the development pack `dev-e5-wave1` by `Wave1CatalogExportTest`; do not edit by hand.

**Identity.** Speed, deception, ambushes and stance manipulation. Ninjas are the fastest faction (average printed SPD about 7.5) but Wave 1 keeps SPD gains small (P3): their power comes from forcing, randomising and escaping stances, from ambush follow-ups after another Ninja, and from SPD theft.

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10.

| Strength | Characters |
|---|---|
| WEAK | Mist Runner, Moon Veil, Steel Leaf, Night Hawk, Storm Shuriken |
| MODERATE | Shadow Blade, Ember Step, Twin Kunai, Smoke Dancer, Venom Needle |
| STRONG | Silent Fang, Jade Viper, Hollow Mask |
| EXCEPTIONAL | Paper Crane, Kage Master |

| Category | Characters |
|---|---|
| anti-counter | Mist Runner, Moon Veil |
| battle-order | Shadow Blade, Kage Master |
| battlefield-event-based | Storm Shuriken |
| counter-based | Night Hawk |
| opponent-based | Steel Leaf |
| passive | Venom Needle |
| previous-victory | Twin Kunai |
| roster-based | Kage Master |
| stance-based | Ember Step |
| stance-manipulation | Paper Crane, Smoke Dancer |
| stat-based | Silent Fang |
| stat-manipulation | Jade Viper, Hollow Mask |

## Shadow Blade `ninja_shadow_blade` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 8 / 4 / 8 (total 20) |
| Prototype-2 stats | 8 / 4 / 9 (total 21, no ability) |
| Strength | MODERATE |
| Ability | Ambush Strike |
| Category | battle-order |
| Activation | Your previous fighter this set was a Ninja |
| Rules text | Ambush Strike: If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| Role | Attacker (ambush follow-up) |
| Stat budget | Total 20 (moderate): +2 ATK only from duel 2 and only after a Ninja, about half of its duels in a Ninja roster. |
| Synergy combinations | Ninja → Ninja pair (Shadow Relay) and the Ninja chain; Ninja tiers. |
| Intended counter-play | Its bonus needs a Ninja before it, so it is predictable from the battle order; Defense stance beats its Attack, or ability suppression (Hex Binder, Void Oracle). |

## Mist Runner `ninja_mist_runner` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 5 / 7 / 9 (total 21) |
| Prototype-2 stats | 6 / 5 / 10 (total 21, no ability) |
| Strength | WEAK |
| Ability | Fade |
| Category | anti-counter |
| Activation | The opponent's final stance counters yours |
| Rules text | Fade: After stances are final, if the opposing fighter counters your fighter: your fighter gets Duel Power +3. |
| Role | Speedster (evasive) |
| Stat budget | Total 21 (weak): +3 Duel Power only when countered (about one duel in three), never enough to turn a counter on its own. SPD 9 is the faction's ceiling (P3). |
| Synergy combinations | Pirate → Ninja pair (Tide Ambush); a safe follow-up after a lost duel. |
| Intended counter-play | Its Duel Power +3 only comes when countered, so countering it still nets you only +1 (+4 against its +3): play for stats instead, or cancel it with ability suppression (Hex Binder, Void Oracle). |

## Silent Fang `ninja_silent_fang` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 9 / 2 / 7 (total 18) |
| Prototype-2 stats | 9 / 3 / 8 (total 20, no ability) |
| Strength | STRONG |
| Ability | Silent Kill |
| Category | stat-based |
| Activation | Its printed SPD is higher than the opponent's printed SPD |
| Rules text | Silent Kill: If your fighter's printed SPD is more than the opposing fighter's: your fighter gets Duel Power +4. |
| Role | Glass-cannon assassin |
| Stat budget | Total 18 (strong): +4 Duel Power against slower fighters (printed SPD 7 beats about half the collection); DEF 2 is the price. |
| Synergy combinations | Strong against Knights and Mages (low SPD); Ninja tier II for SPD. |
| Intended counter-play | Field a fighter with printed SPD 7 or more to switch Silent Kill off; against its likely Attack line (ATK 9, DEF 2) Defense stance wins the counter (Defense beats Attack); ability suppression (Hex Binder, Void Oracle). |

## Ember Step `ninja_ember_step` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 7 / 6 / 7 (total 20) |
| Prototype-2 stats | 7 / 5 / 8 (total 20, no ability) |
| Strength | MODERATE |
| Ability | Flicker |
| Category | stance-based |
| Activation | You submit Speed stance |
| Rules text | Flicker: If you chose Speed stance: your fighter gets ATK +1, SPD +1. |
| Role | Tempo all-rounder |
| Stat budget | Total 20 (moderate): in Speed stance +1 ATK and +1 SPD (worth +3 with SPD doubled); predictable, which the opponent can answer with Attack. |
| Synergy combinations | Wind Festival; Ninja tiers; after a Pirate (Tide Ambush). |
| Intended counter-play | Only gains in Speed stance: Attack stance (Attack beats Speed) punishes the obvious choice. |

## Moon Veil `ninja_moon_veil` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 5 / 8 / 8 (total 21) |
| Prototype-2 stats | 5 / 7 / 9 (total 21, no ability) |
| Strength | WEAK |
| Ability | Moonlit Escape |
| Category | anti-counter |
| Activation | The opponent's final stance counters yours |
| Rules text | Moonlit Escape: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus. |
| Role | Defensive deceiver |
| Stat budget | Total 21 (weak): cancels the opponent's counter bonus when countered (about a third of duels; worth 4). |
| Synergy combinations | A safe pick into a predicted counter; Ninja tiers. |
| Intended counter-play | It cancels only your counter bonus: win on stats with a high-total fighter instead of relying on the counter, or stop the cancellation with protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield). |

## Steel Leaf `ninja_steel_leaf` — retained

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 7 / 7 / 7 (total 21) |
| Prototype-2 stats | 7 / 7 / 7 (total 21, no ability) |
| Strength | WEAK |
| Ability | Leaf Guard |
| Category | opponent-based |
| Activation | The opponent submits Attack stance |
| Rules text | Leaf Guard: If the opponent chose Attack stance: your fighter gets DEF +2. |
| Role | Balanced all-rounder |
| Stat budget | Total 21 (weak): even 7/7/7; +2 DEF only against an attacking opponent. |
| Synergy combinations | Fits any roster; Ninja–Pirate partnership. |
| Intended counter-play | Only reacts to Attack stance: choose Defense or Speed against it. |

## Twin Kunai `ninja_twin_kunai` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 8 / 4 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Second Strike |
| Category | previous-victory |
| Activation | You won the previous duel |
| Rules text | Second Strike: If you won the previous duel this set: your fighter gets ATK +3. |
| Role | Momentum attacker |
| Stat budget | Total 19 (moderate): +3 ATK after a won duel (never in duel 1); rewards pressing an advantage. |
| Synergy combinations | After a strong opener; Ninja → Ninja pair. |
| Intended counter-play | Needs a won previous duel: after you win, it is just 8/4/7; after you lose, expect it and play Defense stance or ability suppression (Hex Binder, Void Oracle). |

## Paper Crane `ninja_paper_crane` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 5 / 4 / 7 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Crane Feint |
| Category | stance-manipulation |
| Activation | You submit Speed stance |
| Rules text | Crane Feint: If you chose Speed stance: the opposing fighter changes to Defense stance. |
| Role | Trickster (stance control) |
| Stat budget | Total 16 (exceptional): in Speed stance it forces the opponent into Defense, which Speed counters (+4) and usually costs the opponent its doubled stat. Low stats, a Spell Shield or a stance lock answer it. |
| Synergy combinations | Ninja tier II; Speed magic; strong against attackers. |
| Intended counter-play | Its forced Defense is blocked by Stone Wall's lock, Hold the Line and any protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); a high-DEF fighter loses little when forced into Defense; Attack stance beats its Speed. |

## Smoke Dancer `ninja_smoke_dancer` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 6 / 5 / 8 (total 19) |
| Strength | MODERATE |
| Ability | Smoke Dance |
| Category | stance-manipulation |
| Activation | Every duel |
| Rules text | Smoke Dance: The opposing fighter changes to one of the two other stances at random. |
| Role | Chaos disruptor |
| Stat budget | Total 19 (moderate): the opponent's stance becomes one of its two other stances at random; it denies prediction and usually the opponent's doubled stat. |
| Synergy combinations | Pairs with counter-based cards on later duels; Ninja–Pirate partnership. |
| Intended counter-play | The random stance is blocked by Stone Wall's lock, Hold the Line and any protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); balanced fighters lose least from a random stance. |

## Night Hawk `ninja_night_hawk` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 8 / 6 / 8 (total 22) |
| Strength | WEAK |
| Ability | Hawk Dive |
| Category | counter-based |
| Activation | Your final stance counters the opponent's |
| Rules text | Hawk Dive: After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +2. |
| Role | Stat-heavy striker |
| Stat budget | Total 22 (weak): high stats, a small bonus when it counters. |
| Synergy combinations | Blood Moon; Ninja → Pirate pair. |
| Intended counter-play | Its bonus needs a successful counter: avoid the stance it is likely to counter. Moon Veil, Shield Maiden or Smoke Screen cancel its counter bonus but not its own Duel Power +2; ability suppression (Hex Binder, Void Oracle) does. |

## Venom Needle `ninja_venom_needle` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 6 / 5 / 8 (total 19) |
| Strength | MODERATE |
| Ability | Paralytic Dart |
| Category | passive |
| Activation | Every duel |
| Rules text | Paralytic Dart: The opposing fighter gets SPD -2. |
| Role | Debuffer |
| Stat budget | Total 19 (moderate): opponent −2 SPD every duel (−4 against Speed stance, and it often decides the tie-break). |
| Synergy combinations | With Silent Fang and Assassin's Mark (SPD comparisons). |
| Intended counter-play | SPD -2 is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); fighters that do not rely on SPD (Defense or Attack stance) lose little. |

## Storm Shuriken `ninja_storm_shuriken` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Wind Rider |
| Category | battlefield-event-based |
| Activation | The event is Wind Festival or the event is Heavy Fog |
| Rules text | Wind Rider: If the event is wind-festival or the event is heavy-fog: your fighter gets ATK +3. |
| Role | Event specialist |
| Stat budget | Total 21 (weak): +3 ATK under two of the five events; otherwise a plain 7/6/8. |
| Synergy combinations | Wind Festival, Heavy Fog; the loser's event choice. |
| Intended counter-play | Only active under Wind Festival or Heavy Fog: the loser choosing the event can avoid offering it. |

## Jade Viper `ninja_jade_viper` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 7 / 4 / 7 (total 18) |
| Strength | STRONG |
| Ability | Venom Bite |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Venom Bite: Your fighter steals up to 2 SPD from the opposing fighter. |
| Role | Tempo thief |
| Stat budget | Total 18 (strong): steals 2 SPD every duel, a 4-point swing that also wins tie-breaks. |
| Synergy combinations | Ninja tiers; a Ninja steal to complement the Pirate ATK steals. |
| Intended counter-play | The steal is stopped by protection (Dawn Ward, Runic Ward, Holy Bulwark, Aegis, Spell Shield); low-SPD fighters lose little. |

## Hollow Mask `ninja_hollow_mask` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 4 / 6 / 7 (total 17) |
| Strength | STRONG |
| Ability | Borrowed Face |
| Category | stat-manipulation |
| Activation | Every duel |
| Rules text | Borrowed Face: Your fighter's ATK becomes the opposing fighter's. |
| Role | Mimic (anti-attacker) |
| Stat budget | Total 17 (strong): its ATK becomes the opponent's ATK; printed ATK 4 makes that a gain against almost everyone, most against attackers. |
| Synergy combinations | Attack stance against Pirates; Ninja tiers. |
| Intended counter-play | Borrows your ATK: send a low-ATK, high-DEF fighter and play Defense stance, or use ability suppression (Hex Binder, Void Oracle). |

## Kage Master `ninja_kage_master` — new

| | |
|---|---|
| Faction | Ninja |
| ATK / DEF / SPD | 6 / 3 / 6 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Shadow Army |
| Category | battle-order, roster-based |
| Activation | Every duel; your previous fighter this set was a Ninja |
| Rules text | Shadow Army: Your fighter gets SPD +1 per Ninja fighter you drafted. If your previous fighter this set was a Ninja: your fighter gets ATK +2. |
| Role | Ninja commander |
| Stat budget | Total 15 (exceptional): +1 SPD per Ninja in the roster (1–5) and +2 ATK after a Ninja; weak outside a Ninja roster. |
| Synergy combinations | Ninja tier II/III, the Ninja pair and chain. |
| Intended counter-play | Strong only in Ninja-heavy rosters after a Ninja; its DEF 3 is weak against Speed stance; ability suppression (Hex Binder, Void Oracle) removes both bonuses. |

## Faction magic

| Card | Rules text | Role | Balance note |
|---|---|---|---|
| **Shadow Feint** `ninja-shadow-feint` | The opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. Only Ninja fighters can use this card. | Random stance manipulation: spoils the opponent's prediction. | The random change is shieldable; +1 SPD keeps it useful when blocked. |
| **Smoke Screen** `ninja-smoke-screen` | The opposing fighter gets no counter bonus; your fighter gets DEF +2. Only Ninja fighters can use this card. | Counter cancellation: a safe play when a counter is expected. | Worth 4 when countered, +2 DEF otherwise. |
| **Assassin's Mark** `ninja-assassins-mark` | After stats are set, if your fighter's current SPD is more than the opposing fighter's: your fighter gets Duel Power +5. Only Ninja fighters can use this card. | Conditional power: +5 if the own fighter is faster after stat changes. | Above the +3 anchor because it can fail; SPD debuffs and Frost Seer stop it. |

## Synergies involving Ninja

| Synergy | Structure | Rules text |
|---|---|---|
| **Ninja Pack I** `ninja-pack-i` | Ninja tier I | Ninja tier I: with exactly 2 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets SPD +1. |
| **Ninja Pack II** `ninja-pack-ii` | Ninja tier II | Ninja tier II: with 3 or 4 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1, SPD +1. |
| **Ninja Pack III** `ninja-pack-iii` | Ninja tier III | Ninja tier III: with 5 Ninja fighters drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +2, SPD +1. |
| **Raiders' Accord (Ninja)** `raiders-accord-ninja` | partnership Ninja–Pirate, Ninja side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Raiders' Accord (Pirate)** `raiders-accord-pirate` | partnership Ninja–Pirate, Pirate side | Ninja and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets SPD +1. |
| **Shadow Relay** `shadow-relay` | pair Ninja → Ninja | Battle order Ninja → Ninja: when your fighter of the previous duel of this set was a Ninja and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Surprise Raid** `surprise-raid` | pair Ninja → Pirate | Battle order Ninja → Pirate: when your fighter of the previous duel of this set was a Ninja and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Tide Ambush** `tide-ambush` | pair Pirate → Ninja | Battle order Pirate → Ninja: when your fighter of the previous duel of this set was a Pirate and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Hundred Shadows** `hundred-shadows` | chain Ninja → Ninja → Ninja | Chain Ninja → Ninja → Ninja: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Ninja pair. Your fighter gets ATK +2, SPD +1. |
| **Hit and Run** `hit-and-run` | chain Ninja → Pirate → Ninja | Chain Ninja → Pirate → Ninja: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Pirate → Ninja pair. Your fighter gets ATK +2, SPD +1. |
| **Arcane Ambush** `arcane-ambush` | chain Mage → Ninja → Pirate | Chain Mage → Ninja → Pirate: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Pirate pair. Your fighter gets ATK +3. |
| **Silent Vanguard** `silent-vanguard` | chain Ninja → Knight → Mage | Chain Ninja → Knight → Mage: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Knight → Mage pair. Your fighter gets ATK +2, DEF +1. |
