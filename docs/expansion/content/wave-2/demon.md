# Demon — Wave 2 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 2 (Samurai, Demon, Undead, Beast) as development content; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave2` by `Wave2CatalogExportTest`; do not edit by hand.

**Identity.** Curses, sacrifice, disruption and high-risk power. Demons carry the highest printed ATK of the wave and the lowest DEF; many abilities trade their own DEF or SPD for power, curse the opponent's stats, suppress its ability, or gamble.

**Partners** (`PartnershipMap.EXPANSION_1`): Dragon (later wave), Mage (available), Ninja (available), Undead (available).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Imp Trickster, Cinder Fiend, Shade Cultist, Brimstone Brute |
| MODERATE | Malice Seer, Blood Reaver, Pact Broker, Chaos Imp, Night Terror, Doom Herald |
| STRONG | Hellfire Warlock, Soul Taker, Dread Marquis |
| EXCEPTIONAL | Archfiend, Abyss Lord |

| Category | Characters |
|---|---|
| battlefield-event-based | Night Terror |
| magic-amplification | Shade Cultist, Pact Broker |
| magic-negation | Abyss Lord |
| opponent-based | Cinder Fiend, Abyss Lord |
| passive | Malice Seer, Blood Reaver, Dread Marquis |
| score-based | Brimstone Brute |
| stance-based | Imp Trickster |
| stat-based | Doom Herald |
| stat-manipulation | Chaos Imp, Hellfire Warlock, Soul Taker, Archfiend |

## Imp Trickster `demon_imp_trickster` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 9 / 4 / 8 (total 21) |
| Strength | WEAK |
| Ability | Reckless Glee |
| Category | stance-based |
| Activation | You chose Attack stance |
| Rules text | Reckless Glee: If you chose Attack stance: your fighter gets ATK +2, DEF -1. |
| Role | Attacker (reckless) |
| Stat budget | Total 21 (weak): in Attack stance +2 ATK for -1 DEF, a net +3 Duel Power with a weaker guard. |
| Synergy combinations | Demon tiers; Shadow Pact with Ninja. |
| Intended counter-play | Defense stance counters its Attack; its DEF 3 after the ability is easy to exploit. |

## Cinder Fiend `demon_cinder_fiend` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 8 / 6 / 7 (total 21) |
| Strength | WEAK |
| Ability | Scorched Skin |
| Category | opponent-based |
| Activation | The opponent chose Attack stance |
| Rules text | Scorched Skin: If the opponent chose Attack stance: the opposing fighter gets ATK -2. |
| Role | All-rounder (punishes attackers) |
| Stat budget | Total 21 (weak): -2 ATK on an opponent in Attack stance (-4 Duel Power in that stance). |
| Synergy combinations | Demon tiers; Unholy Covenant with Undead. |
| Intended counter-play | Play Speed or Defense against it; protection blocks the reduction. |

## Shade Cultist `demon_shade_cultist` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Dark Offering |
| Category | magic-amplification |
| Activation | You played a curse magic card |
| Rules text | Dark Offering: If you played a curse magic card: your fighter gets ATK +3. |
| Role | Caster (curses) |
| Stat budget | Total 21 (weak): +3 ATK only in a duel in which it plays a curse magic card (two magic per set). |
| Synergy combinations | Curse magic: Hex of Ruin, Grave Chill, Savage Bite and the universal curses; Forbidden Arts with Mage. |
| Intended counter-play | Suppress its magic (Counterspell, Null Weaver) to stop both the curse and the bonus. |

## Brimstone Brute `demon_brimstone_brute` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 9 / 6 / 7 (total 22) |
| Strength | WEAK |
| Ability | Gloat |
| Category | score-based |
| Activation | You are ahead in the set |
| Rules text | Gloat: If you are ahead in the set: your fighter gets ATK +2. |
| Role | Attacker (front-runner) |
| Stat budget | Total 22 (weak): +2 ATK only while its side leads the set. |
| Synergy combinations | Demon tiers; Hellfire Procession after another Demon. |
| Intended counter-play | Keep the score level or ahead; Defense counters its Attack. |

## Malice Seer `demon_malice_seer` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Malediction |
| Category | passive |
| Activation | Always |
| Rules text | Malediction: The opposing fighter gets ATK -1, DEF -1. |
| Role | Curser (steady) |
| Stat budget | Total 19 (moderate): -1 ATK and -1 DEF on every opponent, at least -3 Duel Power against any stance but Speed. |
| Synergy combinations | Demon tiers; Unholy Covenant with Undead. |
| Intended counter-play | Protection (Spell Shield, Dawn Ward, Aegis) absorbs it; Speed stance loses only 2. |

## Blood Reaver `demon_blood_reaver` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 8 / 4 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Blood Price |
| Category | passive |
| Activation | Always |
| Rules text | Blood Price: Your fighter gets ATK +3, DEF -2. |
| Role | Attacker (sacrifice) |
| Stat budget | Total 19 (moderate): +3 ATK for -2 DEF every duel; +4 Duel Power in Attack, -1 in Defense. |
| Synergy combinations | Blood Magic (Demon → Mage), Demon tiers. |
| Intended counter-play | Defense counters its Attack and its DEF 2 is easy to break; stance changes away from Attack waste it. |

## Pact Broker `demon_pact_broker` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Infernal Bargain |
| Category | magic-amplification |
| Activation | Always (ATK and DEF); you played a magic card (amplification) |
| Rules text | Infernal Bargain: Your fighter gets ATK +2, DEF -1. If you played a magic card: the beneficial amounts of your magic card get +2. |
| Role | Caster (amplifier) |
| Stat budget | Total 19 (moderate): +2 ATK for -1 DEF every duel, and +2 to its magic card's beneficial amounts when it plays one (Flame Weaver gives +2 always). |
| Synergy combinations | Blood Pact (ATK +9 in all: +5, amplified +2, and its own +2), Hex of Ruin, Forbidden Arts with Mage. |
| Intended counter-play | Suppress its magic card; its DEF 5 after the bargain is easy to break. |

## Chaos Imp `demon_chaos_imp` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Pandemonium |
| Category | stat-manipulation |
| Activation | Always (drawn during resolution) |
| Rules text | Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1. |
| Role | Gambler |
| Stat budget | Total 19 (moderate): an even draw between +5 and -1 Duel Power, +2 on average. |
| Synergy combinations | Demon tiers; any deck that accepts variance. |
| Intended counter-play | Nothing to predict: suppress the ability or play a fighter that wins either way. |

## Night Terror `demon_night_terror` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 7 / 5 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Feast of Shadows |
| Category | battlefield-event-based |
| Activation | The event has the tag night or the tag chaos |
| Rules text | Feast of Shadows: If the event is tagged night or the event is tagged chaos: your fighter gets ATK +2, DEF +2. |
| Role | All-rounder (night) |
| Stat budget | Total 19 (moderate): +2 ATK and +2 DEF under Blood Moon or Chaotic Battlefield (two of five events). |
| Synergy combinations | Demon tiers; Shadow Pact with Ninja. |
| Intended counter-play | Choose another event after winning a duel; outside those events it is a plain 7/5/7. |

## Doom Herald `demon_doom_herald` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 7 / 5 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Crack the Ward |
| Category | stat-based |
| Activation | The opposing fighter's printed DEF is more than your fighter's |
| Rules text | Crack the Ward: If the opposing fighter's printed DEF is more than your fighter's: the opposing fighter gets DEF -3. |
| Role | Breaker (against defenders) |
| Stat budget | Total 19 (moderate): -3 DEF on an opponent printed with more DEF than its own 5 (most Knight and Undead fighters). |
| Synergy combinations | Demon tiers; Unholy Covenant with Undead; Hellfire Procession. |
| Intended counter-play | Light-armoured fighters ignore it; protection blocks it. |

## Hellfire Warlock `demon_hellfire_warlock` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 7 / 4 / 6 (total 17) |
| Strength | STRONG |
| Ability | Hellfire Curse |
| Category | stat-manipulation |
| Activation | Always |
| Rules text | Hellfire Curse: The opposing fighter gets DEF ×0.5 (rounded down). |
| Role | Curser (armour breaker) |
| Stat budget | Total 17 (strong): halves the opposing DEF (rounded down) after the additive changes: -3 to -5 against defenders. |
| Synergy combinations | Doom Herald and Demon curses; Forbidden Arts with Mage. |
| Intended counter-play | Low-DEF opponents lose little; protection (transformations) blocks it; ability suppression. |

## Soul Taker `demon_soul_taker` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 7 / 4 / 7 (total 18) |
| Strength | STRONG |
| Ability | Soul Siphon |
| Category | stat-manipulation |
| Activation | Always |
| Rules text | Soul Siphon: Your fighter steals up to 2 DEF from the opposing fighter. |
| Role | Thief (DEF) |
| Stat budget | Total 18 (strong): steals up to 2 DEF, a 4-point DEF swing every duel (Gold Tooth steals ATK at the same total). |
| Synergy combinations | Demon tiers; Unholy Covenant. |
| Intended counter-play | Protection blocks the theft; Attack and Speed stances care less about DEF. |

## Dread Marquis `demon_dread_marquis` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 8 / 4 / 6 (total 18) |
| Strength | STRONG |
| Ability | Price of Power |
| Category | passive |
| Activation | Always |
| Rules text | Price of Power: Your fighter gets Duel Power +6; your fighter gets SPD -2. |
| Role | Bruiser (high risk) |
| Stat budget | Total 18 (strong): +6 Duel Power every duel for -2 SPD, which costs ties and the Speed stance. |
| Synergy combinations | Demon tiers; Hellish Haste (Demon → Ninja) restores tempo. |
| Intended counter-play | Win ties on SPD; Speed-stance and SPD-reliant fighters exploit its SPD 4; power reductions (Broadside). |

## Archfiend `demon_archfiend` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 6 / 3 / 6 (total 15) |
| Strength | EXCEPTIONAL |
| Ability | Infernal Sacrifice |
| Category | stat-manipulation |
| Activation | Always |
| Rules text | Infernal Sacrifice: Your fighter gets ATK ×2 (rounded down); your fighter gets DEF -3. |
| Role | Bruiser (all-in) |
| Stat budget | Total 15 (exceptional): ATK doubled after the additive changes (6 → 12) for its whole DEF; +12 Duel Power in Attack stance, little in Defense. |
| Synergy combinations | Blood Pact and Feral Rage before the doubling; Demon tier III. |
| Intended counter-play | Defense stance counters its Attack; ATK reductions before the doubling are doubled too; ability suppression. |

## Abyss Lord `demon_abyss_lord` — new

| | |
|---|---|
| Faction | Demon |
| ATK / DEF / SPD | 6 / 5 / 5 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Cursed Crown |
| Category | magic-negation, opponent-based |
| Activation | Always |
| Rules text | Cursed Crown: The opposing fighter's ability is suppressed; the opposing fighter gets ATK -3. |
| Role | Disruptor |
| Stat budget | Total 16 (exceptional): suppresses the opposing ability and gives -3 ATK every duel. |
| Synergy combinations | Demon tiers; Unholy Covenant. |
| Intended counter-play | Its own 6/5/5 line is low: magic and synergies still work against it; protection blocks the ATK reduction. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Blood Pact** `demon-blood-pact` | enhancement | Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card. | Sacrifice: +5 ATK for -2 DEF. | +3 net stats with a weaker guard; with Pact Broker ATK +7 from the card and +9 in all (amplification raises only the beneficial part). |
| **Hex of Ruin** `demon-hex-of-ruin` | curse | The opposing fighter gets ATK -2, DEF -2. Only Demon fighters can use this card. | Curse: -2 ATK and -2 DEF on the opponent. | Four stat points, above the universal -3 curses because it needs a Demon; shieldable. |
| **Damnation** `demon-damnation` | negation | The opposing fighter's ability is suppressed; your fighter gets ATK +2, DEF -1. Only Demon fighters can use this card. | Ability negation with a sacrifice: suppresses the opposing ability; +2 ATK, -1 DEF. | Value depends on the opposing ability; +2/-1 keeps it useful against plain fighters. |

## Synergies involving Demon

| Synergy | Structure | Rules text |
|---|---|---|
| **Demon Legion I** `demon-legion-i` | Demon tier I | Demon tier I: with exactly 2 Demon fighters drafted this set (played ones included), for your Demon fighter. The opposing fighter gets DEF -1. |
| **Demon Legion II** `demon-legion-ii` | Demon tier II | Demon tier II: with 3 or 4 Demon fighters drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1; the opposing fighter gets DEF -1. |
| **Demon Legion III** `demon-legion-iii` | Demon tier III | Demon tier III: with 5 Demon fighters drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1; the opposing fighter gets DEF -2. |
| **Shadow Pact (Ninja)** `shadow-pact-ninja` | partnership Demon–Ninja, Ninja side | Demon and Ninja partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Shadow Pact (Demon)** `shadow-pact-demon` | partnership Demon–Ninja, Demon side | Demon and Ninja partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets SPD +1. |
| **Forbidden Arts (Mage)** `forbidden-arts-mage` | partnership Demon–Mage, Mage side | Demon and Mage partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets ATK +1. |
| **Forbidden Arts (Demon)** `forbidden-arts-demon` | partnership Demon–Mage, Demon side | Demon and Mage partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets DEF +1. |
| **Unholy Covenant (Demon)** `unholy-covenant-demon` | partnership Demon–Undead, Demon side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. The opposing fighter gets DEF -1. |
| **Unholy Covenant (Undead)** `unholy-covenant-undead` | partnership Demon–Undead, Undead side | Demon and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. The opposing fighter gets ATK -1. |
| **Hellfire Procession** `hellfire-procession` | pair Demon → Demon | Battle order Demon → Demon: when your fighter of the previous duel of this set was a Demon and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Poisoned Ambush** `poisoned-ambush` | pair Ninja → Demon | Battle order Ninja → Demon: when your fighter of the previous duel of this set was a Ninja and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Hellish Haste** `hellish-haste` | pair Demon → Ninja | Battle order Demon → Ninja: when your fighter of the previous duel of this set was a Demon and this one is a Ninja, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Dark Ritual** `dark-ritual` | pair Mage → Demon | Battle order Mage → Demon: when your fighter of the previous duel of this set was a Mage and this one is a Demon, whatever the result. Your fighter gets ATK +1; the beneficial amounts of your magic card get +1. |
| **Blood Magic** `blood-magic` | pair Demon → Mage | Battle order Demon → Mage: when your fighter of the previous duel of this set was a Demon and this one is a Mage, whatever the result. Your fighter gets ATK +2. |
| **Raised by Fire** `raised-by-fire` | pair Demon → Undead | Battle order Demon → Undead: when your fighter of the previous duel of this set was a Demon and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Grave Offering** `grave-offering` | pair Undead → Demon | Battle order Undead → Demon: when your fighter of the previous duel of this set was an Undead and this one is a Demon, whatever the result. The opposing fighter gets DEF -2. |
| **Infernal Rite** `infernal-rite` | chain Demon → Demon → Demon | Chain Demon → Demon → Demon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Demon → Demon pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Cycle of Damnation** `cycle-of-damnation` | chain Demon → Undead → Demon | Chain Demon → Undead → Demon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Undead → Demon pair. Your fighter gets ATK +2; the opposing fighter gets DEF -2. |
| **Crimson Ambush** `crimson-ambush` | chain Demon → Ninja → Samurai | Chain Demon → Ninja → Samurai: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Ninja → Samurai pair. Your fighter gets ATK +2, SPD +1; your fighter gets counter bonus +2 (never below 0). |
