# Samurai — Wave 2 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

**Identity.** Precision, counter bonuses, anti-counter effects and stance mastery. Samurai are even-statted (average total about 19, SPD about 6.3): their power comes from winning the stance game, by changing or locking their own stance, raising their counter bonus and denying the opponent's, and from reading the opponent's printed stats and the set score.

**Partners** (`PartnershipMap.EXPANSION_1`): Celestial (later wave), Dragon (later wave), Knight (available), Ninja (available).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Ronin Drifter, Bamboo Sentinel, Dojo Disciple, Blossom Duelist, Lantern Watch |
| MODERATE | Stance Master, Echo Blade, Parry Master, Yumi Archer, Clan Bannerman, Oath Duelist |
| STRONG | Twin Sword Ronin, Sword Saint |
| EXCEPTIONAL | Kensei, Shogun |

| Category | Characters |
|---|---|
| anti-counter | Bamboo Sentinel, Parry Master, Kensei |
| battle-order | Echo Blade |
| battlefield-event-based | Lantern Watch |
| counter-based | Blossom Duelist, Sword Saint |
| previous-victory | Dojo Disciple |
| roster-based | Clan Bannerman, Shogun |
| score-based | Oath Duelist |
| stance-based | Ronin Drifter, Stance Master, Twin Sword Ronin |
| stance-manipulation | Stance Master, Sword Saint, Shogun |
| stat-based | Yumi Archer |

## Ronin Drifter `samurai_ronin_drifter` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Wandering Edge |
| Category | stance-based |
| Activation | You chose Speed stance |
| Rules text | Wandering Edge: If you chose Speed stance: the opposing fighter gets ATK -2. |
| Role | Speedster (stance reader) |
| Stat budget | Total 21 (weak): -2 ATK on the opponent only in Speed stance, the stance Attack counters, so it softens the duels it would lose. |
| Synergy combinations | Samurai → Ninja pair (Blade Cover); Silent Steel partnership with Ninja. |
| Intended counter-play | Defense stance is not affected (its ATK reduction matters little there); a Speed opponent ignores it, or suppress the ability. |

## Bamboo Sentinel `samurai_bamboo_sentinel` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 6 / 8 / 8 (total 22) |
| Strength | WEAK |
| Ability | Bending Reed |
| Category | anti-counter |
| Activation | The opponent's final stance counters yours |
| Rules text | Bending Reed: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets counter bonus -2 (never below 0). |
| Role | Defender (counter insurance) |
| Stat budget | Total 22 (weak): halves the opposing counter bonus only when it is countered (about a third of duels); Moon Veil cancels it fully at 21. |
| Synergy combinations | Code of Honor with Knight; Samurai tiers. |
| Intended counter-play | Play a stance it does not expect: its reduction only works when you counter it; plain stat gains are untouched. |

## Dojo Disciple `samurai_dojo_disciple` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 7 / 7 (total 21) |
| Strength | WEAK |
| Ability | Discipline |
| Category | previous-victory |
| Activation | You won the previous duel this set |
| Rules text | Discipline: If you won the previous duel this set: your fighter gets ATK +1, SPD +1. |
| Role | All-rounder (momentum) |
| Stat budget | Total 21 (weak): +1 ATK and +1 SPD only after a won duel, from duel 2. |
| Synergy combinations | Flowing Blades and Thousand Cuts after another Samurai; Samurai tiers. |
| Intended counter-play | Win the duel before it, or play it after a loss; Weakening effects outweigh +1/+1. |

## Blossom Duelist `samurai_blossom_duelist` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 8 / 7 / 7 (total 22) |
| Strength | WEAK |
| Ability | Petal Cut |
| Category | counter-based |
| Activation | Your final stance counters the opponent's |
| Rules text | Petal Cut: After stances are final, if your fighter counters the opposing fighter: your fighter gets counter bonus +2 (never below 0). |
| Role | Duelist (counter specialist) |
| Stat budget | Total 22 (weak): +2 counter bonus only when it counters (about a third of duels); Corsair Duelist gets +3 at 21. |
| Synergy combinations | Samurai counter tools: Perfect Parry, Focused Strike, the Samurai pair and chain. |
| Intended counter-play | Avoid being countered: mirror its likely stance (Attack, its highest stat) or cancel counter bonuses (Smoke Screen, Moonlit Escape). |

## Lantern Watch `samurai_lantern_watch` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 7 / 7 (total 21) |
| Strength | WEAK |
| Ability | Storm Vigil |
| Category | battlefield-event-based |
| Activation | The event has the tag weather |
| Rules text | Storm Vigil: If the event is tagged weather: your fighter gets ATK +1, DEF +2. |
| Role | Defender (weather) |
| Stat budget | Total 21 (weak): +2 DEF and +1 ATK only under a weather event (Heavy Fog, Wind Festival; two of the five retained events). |
| Synergy combinations | Samurai tiers; Code of Honor with Knight. |
| Intended counter-play | Choose another event after winning; under weather it is a 7/9/7 line, beaten by Speed. |

## Stance Master `samurai_stance_master` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 6 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Unbroken Form |
| Category | stance-based, stance-manipulation |
| Activation | Always (stance lock); you chose Attack stance (ATK) |
| Rules text | Unbroken Form: Opposing effects cannot change your fighter's stance. If you chose Attack stance: your fighter gets ATK +2. |
| Role | Attacker (stance mastery) |
| Stat budget | Total 19 (moderate): its stance cannot be changed, and +2 ATK in Attack stance (doubled by the stance). |
| Synergy combinations | Knight → Samurai pair (Guarded Strike); Samurai tiers. |
| Intended counter-play | Defense beats its Attack; ability suppression removes the lock and the bonus. |

## Echo Blade `samurai_echo_blade` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 8 / 5 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Echoing Steel |
| Category | battle-order |
| Activation | Your previous fighter this set was a Samurai or a Knight |
| Rules text | Echoing Steel: If your previous fighter this set was a Samurai or your previous fighter this set was a Knight: your fighter gets ATK +2. |
| Role | Attacker (follow-up) |
| Stat budget | Total 19 (moderate): +2 ATK from duel 2 after a Samurai or a Knight, its partner faction. |
| Synergy combinations | Flowing Blades (Samurai → Samurai), Guarded Strike (Knight → Samurai), Thousand Cuts. |
| Intended counter-play | Its order is predictable; Defense beats its Attack. |

## Parry Master `samurai_parry_master` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 6 / 7 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Turn the Blade |
| Category | anti-counter |
| Activation | The opponent's final stance counters yours |
| Rules text | Turn the Blade: After stances are final, if the opposing fighter counters your fighter: the opposing fighter gets no counter bonus; your fighter gets Duel Power +2. |
| Role | Defender (anti-counter) |
| Stat budget | Total 19 (moderate): when countered it cancels the bonus and gains +2 power (a 6-point swing in about a third of duels). |
| Synergy combinations | Samurai tiers; Code of Honor with Knight. |
| Intended counter-play | Do not counter it: win on stats instead (its 6/7/6 line is modest), or suppress the ability. |

## Yumi Archer `samurai_yumi_archer` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 4 / 8 (total 19) |
| Strength | MODERATE |
| Ability | Gap in the Armor |
| Category | stat-based |
| Activation | The opposing fighter's printed DEF is at most 6 |
| Rules text | Gap in the Armor: If the opposing fighter's printed DEF is at most 6: your fighter gets ATK +3. |
| Role | Striker (against light armour) |
| Stat budget | Total 19 (moderate): +3 ATK against opponents printed with DEF 6 or less (most fighters outside the Knight and Undead lines). |
| Synergy combinations | Silent Steel with Ninja; Samurai tiers. |
| Intended counter-play | Answer it with a high-DEF fighter (Knights, Undead); its DEF 4 loses to Speed and Attack. |

## Clan Bannerman `samurai_clan_bannerman` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 6 / 7 / 6 (total 19) |
| Strength | MODERATE |
| Ability | Clan Colors |
| Category | roster-based |
| Activation | You drafted at least 3 Samurai fighters |
| Rules text | Clan Colors: If you drafted at least 3 Samurai fighters: your fighter gets ATK +1, DEF +1, SPD +1. |
| Role | All-rounder (formation) |
| Stat budget | Total 19 (moderate): +1 to every stat with three or more Samurai drafted. |
| Synergy combinations | Samurai tiers II and III; a Samurai-heavy deck. |
| Intended counter-play | In a mixed roster it is a 6/7/6 fighter; multi-stat reductions (Malediction, Wail) undo it. |

## Oath Duelist `samurai_oath_duelist` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 6 / 7 (total 20) |
| Strength | MODERATE |
| Ability | Duel of Honor |
| Category | score-based |
| Activation | The set score is level |
| Rules text | Duel of Honor: If the set score is level: your fighter gets ATK +2, DEF +1. |
| Role | All-rounder (even score) |
| Stat budget | Total 20 (moderate): +2 ATK and +1 DEF while the set score is level (duel 1 and every tied score). |
| Synergy combinations | Samurai tiers; Silent Steel and Code of Honor. |
| Intended counter-play | Take the lead before it is played; Defense beats its Attack. |

## Twin Sword Ronin `samurai_twin_sword_ronin` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 4 / 7 (total 18) |
| Strength | STRONG |
| Ability | Two Heavens |
| Category | stance-based |
| Activation | You chose Attack stance |
| Rules text | Two Heavens: If you chose Attack stance: your fighter gets ATK +2, SPD +2. |
| Role | Attacker (all-in) |
| Stat budget | Total 18 (strong): +2 ATK and +2 SPD in Attack stance, worth +6 Duel Power there and nothing in the other stances. |
| Synergy combinations | Guarded Strike and Opening Feint pairs; Samurai tiers. |
| Intended counter-play | Defense counters its only good stance; its DEF 4 punishes Speed and Attack curses. |

## Sword Saint `samurai_sword_saint` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 6 / 6 / 6 (total 18) |
| Strength | STRONG |
| Ability | No-Mind |
| Category | counter-based, stance-manipulation |
| Activation | The opponent chose Defense stance (it changes to Speed) or Attack stance (it changes to Defense) |
| Rules text | No-Mind: If the opponent chose Defense stance: your fighter changes to Speed stance. If the opponent chose Attack stance: your fighter changes to Defense stance. |
| Role | Duelist (reads the opponent) |
| Stat budget | Total 18 (strong): changes its own stance to counter an opponent in Defense or Attack, so it counters in about two thirds of duels; its even 6/6/6 line loses little when its stance changes. |
| Synergy combinations | Samurai counter tools (Perfect Parry, Focused Strike); Samurai tiers. |
| Intended counter-play | Choose Speed: it then keeps its own stance and Attack would counter it; suppress the ability; Smoke Screen or Moonlit Escape cancel its counter bonus. |

## Kensei `samurai_kensei` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 7 / 4 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Way of the Sword |
| Category | anti-counter |
| Activation | Always |
| Rules text | Way of the Sword: The opposing fighter gets no counter bonus; your fighter gets ATK +3. |
| Role | Attacker (unshakable) |
| Stat budget | Total 16 (exceptional): the opponent never gets a counter bonus against it, and +3 ATK every duel. |
| Synergy combinations | Samurai tiers; Flowing Blades and Thousand Cuts. |
| Intended counter-play | Win on stats: its line is 10/4/5 after the bonus; DEF reductions and Defense stance beat it; ability suppression. |

## Shogun `samurai_shogun` — new

| | |
|---|---|
| Faction | Samurai |
| ATK / DEF / SPD | 6 / 5 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Iron Decree |
| Category | roster-based, stance-manipulation |
| Activation | Always |
| Rules text | Iron Decree: Opposing effects cannot change your fighter's stance; your fighter gets ATK +1 and +1 per Samurai fighter you drafted. |
| Role | Commander (formation) |
| Stat budget | Total 16 (exceptional): +1 ATK and +1 more per Samurai drafted (2–6) and a stance lock; modest outside a Samurai roster. |
| Synergy combinations | Samurai tier III, Clan Bannerman, the Samurai chain. |
| Intended counter-play | Its value is in the roster: in a mixed deck it is about an 8/5/5 fighter; ATK reductions and Defense stance. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Perfect Parry** `samurai-perfect-parry` | protection | The opposing fighter gets no counter bonus; your fighter gets ATK +2. Only Samurai fighters can use this card. | Counter insurance: the opponent gets no counter bonus; +2 ATK. | Below the +3 anchor in stats, plus 4 whenever the opponent counters (about a third of duels). |
| **Focused Strike** `samurai-focused-strike` | strike | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +4. Only Samurai fighters can use this card. | Conditional power: +1 ATK, and +4 Duel Power when your stance counters. | +4 above the anchor only when it counters (Sword Saint makes that likely); +1 ATK otherwise. |
| **Unwavering Blade** `samurai-unwavering-blade` | enhancement | Opposing effects cannot change your fighter's stance; your fighter gets ATK +3. Only Samurai fighters can use this card. | Stance lock and +3 ATK. | The universal +3 anchor in ATK plus immunity to stance tricks (Hold the Line does the same for DEF). |

## Synergies involving Samurai

| Synergy | Structure | Rules text |
|---|---|---|
| **Samurai Dojo I** `samurai-dojo-i` | Samurai tier I | Samurai tier I: with exactly 2 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Samurai Dojo II** `samurai-dojo-ii` | Samurai tier II | Samurai tier II: with 3 or 4 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1, SPD +1. |
| **Samurai Dojo III** `samurai-dojo-iii` | Samurai tier III | Samurai tier III: with 5 Samurai fighters drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Silent Steel (Ninja)** `silent-steel-ninja` | partnership Ninja–Samurai, Ninja side | Ninja and Samurai partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets DEF +1. |
| **Silent Steel (Samurai)** `silent-steel-samurai` | partnership Ninja–Samurai, Samurai side | Ninja and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Code of Honor (Knight)** `code-of-honor-knight` | partnership Knight–Samurai, Knight side | Knight and Samurai partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Code of Honor (Samurai)** `code-of-honor-samurai` | partnership Knight–Samurai, Samurai side | Knight and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets DEF +1. |
| **Flowing Blades** `flowing-blades` | pair Samurai → Samurai | Battle order Samurai → Samurai: when your fighter of the previous duel of this set was a Samurai and this one is a Samurai, whatever the result. Your fighter gets ATK +1; your fighter gets counter bonus +2 (never below 0). |
| **Opening Feint** `opening-feint` | pair Ninja → Samurai | Battle order Ninja → Samurai: when your fighter of the previous duel of this set was a Ninja and this one is a Samurai, whatever the result. Your fighter gets ATK +1; your fighter gets counter bonus +2 (never below 0). |
| **Blade Cover** `blade-cover` | pair Samurai → Ninja | Battle order Samurai → Ninja: when your fighter of the previous duel of this set was a Samurai and this one is a Ninja, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Guarded Strike** `guarded-strike` | pair Knight → Samurai | Battle order Knight → Samurai: when your fighter of the previous duel of this set was a Knight and this one is a Samurai, whatever the result. Your fighter gets ATK +2. |
| **Honor Guard** `honor-guard` | pair Samurai → Knight | Battle order Samurai → Knight: when your fighter of the previous duel of this set was a Samurai and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Thousand Cuts** `thousand-cuts` | chain Samurai → Samurai → Samurai | Chain Samurai → Samurai → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Samurai → Samurai pair. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Crimson Ambush** `crimson-ambush` | chain Demon → Ninja → Samurai | Chain Demon → Ninja → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Samurai pair. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
| **Final Hunt** `final-hunt` | chain Undead → Beast → Samurai | Chain Undead → Beast → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Your fighter gets ATK +2, DEF +1. |
