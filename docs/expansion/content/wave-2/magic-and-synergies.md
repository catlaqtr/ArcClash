# Wave 2 magic and synergies

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

## New faction magic

Three cards per new faction, usable only by a fighter of that faction (rule 8.2), measured against the +3 anchor of Flame Blade; faction and conditional cards may exceed it. The eight universal cards keep their prototype-2 values (universal magic is wave 4 work) and the Wave 1 faction cards are unchanged.

| Card | Eligibility | Category | Rules text | Role | Balance note |
|---|---|---|---|---|---|
| **Perfect Parry** `samurai-perfect-parry` | Samurai fighters only. | protection | The opposing fighter gets no counter bonus; your fighter gets ATK +2. Only Samurai fighters can use this card. | Counter insurance: the opponent gets no counter bonus; +2 ATK. | Below the +3 anchor in stats, plus 4 whenever the opponent counters (about a third of duels). |
| **Focused Strike** `samurai-focused-strike` | Samurai fighters only. | strike | Your fighter gets ATK +1. After stances are final, if your fighter counters the opposing fighter: your fighter gets Duel Power +4. Only Samurai fighters can use this card. | Conditional power: +1 ATK, and +4 Duel Power when your stance counters. | +4 above the anchor only when it counters (Sword Saint makes that likely); +1 ATK otherwise. |
| **Unwavering Blade** `samurai-unwavering-blade` | Samurai fighters only. | enhancement | Opposing effects cannot change your fighter's stance; your fighter gets ATK +3. Only Samurai fighters can use this card. | Stance lock and +3 ATK. | The universal +3 anchor in ATK plus immunity to stance tricks (Hold the Line does the same for DEF). |
| **Blood Pact** `demon-blood-pact` | Demon fighters only. | enhancement | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. | Sacrifice: +5 ATK for -2 DEF. | +3 net stats with a weaker guard; with Pact Broker ATK +7 from the card and +9 in all (amplification raises only the beneficial part). |
| **Hex of Ruin** `demon-hex-of-ruin` | Demon fighters only. | curse | The opposing fighter gets ATK -2, DEF -2. Only Demon fighters can use this card. | Curse: -2 ATK and -2 DEF on the opponent. | Four stat points, above the universal -3 curses because it needs a Demon; shieldable. |
| **Damnation** `demon-damnation` | Demon fighters only. | negation | The opposing fighter's ability is suppressed; your fighter gets ATK +2, DEF -1. Only Demon fighters can use this card. | Ability negation with a sacrifice: suppresses the opposing ability; +2 ATK, -1 DEF. | Value depends on the opposing ability; +2/-1 keeps it useful against plain fighters. |
| **Grave Chill** `undead-grave-chill` | Undead fighters only. | curse | The opposing fighter gets ATK -1 and -1 per duel already played this set. Only Undead fighters can use this card. | Attrition curse: -1 ATK and -1 more per duel already played (-1 to -5). | Below the anchor early, above it late; the Undead plan is to hold it. |
| **Raise the Fallen** `undead-raise-the-fallen` | Undead fighters only. | enhancement | Your fighter gets ATK +2 and +1 per duel you lost this set. Only Undead fighters can use this card. | Comeback: +2 ATK and +1 per duel your side lost (2–4). | At the anchor after one defeat; with Lich and Ghoul it carries a losing set. |
| **Deathless** `undead-deathless` | Undead fighters only. | protection | Your fighter is protected from the next harmful opposing effect. If you are behind in the set: your fighter gets DEF +3. Only Undead fighters can use this card. | Protection; +3 DEF while behind. | Spell Shield plus a comeback DEF bonus. |
| **Feral Rage** `beast-feral-rage` | Beast fighters only. | enhancement | Your fighter gets ATK +2, SPD +2. Only Beast fighters can use this card. | +2 ATK and +2 SPD. | Four stat points; SPD +2 is the largest SPD gain of the wave, measured for P3. |
| **Pack Call** `beast-pack-call` | Beast fighters only. | enhancement | Your fighter gets ATK +1 and +1 per Beast fighter you drafted. Only Beast fighters can use this card. | Formation: +1 ATK plus 1 per Beast drafted (2–6). | Rally Banner for ATK: below the anchor in a mixed roster, above it in a Beast pack. |
| **Savage Bite** `beast-savage-bite` | Beast fighters only. | curse | The opposing fighter gets DEF -2. If you won the previous duel this set: the opposing fighter gets DEF -2. Only Beast fighters can use this card. | Momentum curse: -2 DEF on the opponent, -4 after a won duel. | Mirrors Victory Rum as a curse. |

## New synergies

The Wave 2 share of the approved structure (specification 9 and 10, ADR-0008): tiers I–III for each new faction (following the Wave 1 progression: tier I one stat point, tier II two, tier III three plus at most one extra component), the seven newly available partnerships of `PartnershipMap.EXPANSION_1` with +1 per side and both directed pairs, four same-faction pairs, and eight chains (each new faction takes part in three; each chain is stronger than the pair it replaces). The 32 Wave 1 synergies are unchanged. Tier thresholds and the partnership map are rules, not content.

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

## Partnerships available with eight factions

| Partnership | Wave | Pairs |
|---|---|---|
| Beast–Pirate | 2 (new) | Unleashed (Pirate → Beast), Feral Raid (Beast → Pirate) |
| Demon–Mage | 2 (new) | Dark Ritual (Mage → Demon), Blood Magic (Demon → Mage) |
| Demon–Ninja | 2 (new) | Poisoned Ambush (Ninja → Demon), Hellish Haste (Demon → Ninja) |
| Demon–Undead | 2 (new) | Raised by Fire (Demon → Undead), Grave Offering (Undead → Demon) |
| Knight–Mage | 1 | Warded Charge (Mage → Knight), Shielded Casting (Knight → Mage) |
| Knight–Samurai | 2 (new) | Guarded Strike (Knight → Samurai), Honor Guard (Samurai → Knight) |
| Ninja–Pirate | 1 | Surprise Raid (Ninja → Pirate), Tide Ambush (Pirate → Ninja) |
| Ninja–Samurai | 2 (new) | Opening Feint (Ninja → Samurai), Blade Cover (Samurai → Ninja) |
| Pirate–Undead | 2 (new) | Drowned Crew (Pirate → Undead), Ghostly Boarding (Undead → Pirate) |

Partnerships with Dragon, Spirit, Mech and Celestial (13 of the 22) belong to waves 3 and 4.
