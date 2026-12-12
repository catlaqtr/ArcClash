# Wave 4 battlefield events

> **Approved development content (2026-12-12), not published.** The owner approved Wave 4 (universal magic, events, the last two chains) and the complete collection as development content with decisions W4-1 to W4-8; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 to 3 content is copied unchanged apart from the approved Wind Festival adjustment, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave4` by `Wave4CatalogExportTest`; do not edit by hand.

Thirty-six events: 8 universal stat, 12 faction (exactly one per faction), 10 special mechanic and 6 high-risk. The approved event rules are unchanged: an event lasts one duel; the first event of a set is drawn at random by the server; after each duel the loser chooses one of two distinct events, never the event of the duel just played (older events may return); events are public before anyone commits and are not part of any deck. Random outcomes are listed with their chances in the rules text, drawn by the server only after both players committed, once per fighter, and recorded in the duel log, so a retry, reload or replay never draws again. Suppression by an event is symmetric; the counter-cycle reversal lasts its own duel only.

## universal-stat

| Event | Tags | Rules text | Decision it creates | Fairness | Wave |
|---|---|---|---|---|---|
| **Blood Moon** `blood-moon` | night | Each fighter gets ATK +2. | Attack stance gains most (+4); favours high-ATK fighters and Attack counters. | Symmetric. | retained, unchanged |
| **Heavy Fog** `heavy-fog` | weather | Each fighter gets SPD -2. | Speed stance loses most (-4); Defense and Attack become safer. | Symmetric. | retained, unchanged |
| **Hailstorm** `hailstorm` | weather | Each fighter gets DEF -2. | Defense stance loses 4; attackers and runners gain relative value. | Symmetric. | 4 (new) |
| **Tailwind** `tailwind` | weather | Each fighter gets SPD +2. | Speed stance gains 4; the opposite of Heavy Fog. | Symmetric. | 4 (new) |
| **Fortress Ruins** `fortress-ruins` | terrain | Each fighter gets DEF +2. | Defense stance gains 4; the opposite of Hailstorm. | Symmetric. | 4 (new) |
| **Scorching Sun** `scorching-sun` | day, weather | Each fighter gets ATK +1, SPD -1. | Shifts value from Speed to Attack stance without changing totals. | Symmetric. | 4 (new) |
| **Starlit Night** `starlit-night` | night | Each fighter gets DEF +1, SPD +1. | Raises both non-Attack stances; Attack stance gains only the +2 total. | Symmetric. | 4 (new) |
| **War Drums** `war-drums` | festival | Each fighter gets ATK +1, SPD +1. | Raises Attack and Speed stances; Defense gains only the +2 total. | Symmetric. | 4 (new) |

## faction

| Event | Tags | Rules text | Decision it creates | Fairness | Wave |
|---|---|---|---|---|---|
| **Knight's Kingdom** `knights-kingdom` | knight | Each Knight fighter gets DEF +3; each Pirate fighter gets ATK -1. | Knights in Defense stance gain 6; the one approved event that also weakens a faction (11, Q-14). | Checked by simulation: the Knight win rate under it and the Pirate penalty. | retained, unchanged |
| **Wind Festival** `wind-festival` | ninja, weather | Each Ninja fighter gets SPD +3. | Ninjas in Speed stance gain 6, like Knights in Defense under Knight's Kingdom. | Rebalanced so every faction event is worth about three stat points to its faction. | retained, **changed** |
| **Smugglers' Cove** `smugglers-cove` | pirate, sea | Each Pirate fighter gets ATK +2, SPD +1. | Pirates in Attack stance gain 5. | Three stat points to one faction. | 4 (new) |
| **Ley Line Convergence** `ley-line-convergence` | arcane, mage | Each Mage fighter gets ATK +2. For each fighter, if it is a Mage and its player played a magic card: it gets Duel Power +1. | Rewards spending a magic card with a Mage this duel. | Two stat points plus one conditional point. | 4 (new) |
| **Cherry Blossom Court** `cherry-blossom-court` | samurai | Each Samurai fighter gets ATK +2, DEF +1. | Samurai in Attack stance gain 5. No counter-bonus change, so the Samurai +10 stack (backlog) is not extended. | Three stat points to one faction. | 4 (new) |
| **Infernal Eclipse** `infernal-eclipse` | demon, night | Each Demon fighter gets ATK +2, SPD +1. | Demons in Attack stance gain 5. | Refined (I1): ATK +3 alone gave the favoured Demon 76-85% (the highest of the new faction events); split like the other faction events. | 4 (new) |
| **Restless Graveyard** `restless-graveyard` | night, undead | Each Undead fighter gets DEF +3. | Undead in Defense stance gain 6. | Three stat points to one faction. | 4 (new) |
| **Untamed Wilds** `untamed-wilds` | beast | Each Beast fighter gets ATK +1, SPD +2. | Beasts in Speed stance gain 5. | Three stat points to one faction. | 4 (new) |
| **Heaven's Gate** `heavens-gate` | celestial | For each fighter, if it is a Celestial: it is protected from the next harmful opposing effect of kind stat or power; it gets DEF +2. | Purification as the Celestial identity: worth the curse it stops (often 3), plus DEF +2. | Refined (I1): with DEF +1 it was the weakest faction event (favoured Celestial 58-65%), since the shield needs an opposing curse. | 4 (new) |
| **Scrap Foundry** `scrap-foundry` | mech | Each Mech fighter gets ATK +1, DEF +2. | Mechs in Defense stance gain 5. | Three stat points to one faction. | 4 (new) |
| **Dragon's Peak** `dragons-peak` | dragon | Each Dragon fighter gets ATK +2, DEF +1. | Dragons in Attack stance gain 5. | Three stat points to one faction. | 4 (new) |
| **Lantern Festival** `lantern-festival` | night, spirit | Each Spirit fighter gets DEF +1, SPD +2. | Spirits in Speed stance gain 5. | Three stat points to one faction. | 4 (new) |

## special-mechanic

| Event | Tags | Rules text | Decision it creates | Fairness | Wave |
|---|---|---|---|---|---|
| **Chaotic Battlefield** `chaotic-battlefield` | chaos | Each fighter swaps ATK and DEF. | High-DEF fighters attack, high-ATK fighters defend; stances must be re-read. | Symmetric. | retained, unchanged |
| **Inverted Realm** `inverted-realm` | chaos | The counter cycle is reversed for this duel (Attack beats Defense, Defense beats Speed, Speed beats Attack). | Every stance prediction must be inverted; approved for events only, for their own duel (Q-1). | Symmetric. | 4 (new) |
| **Silent Sanctum** `silent-sanctum` | sanctum | All magic cards are suppressed. | Nobody should spend magic: the server refuses a card that is certain to be suppressed and consumes nothing (Q-25). | Symmetric; a duel of fighters, abilities and synergies only. | 4 (new) |
| **Null Field** `null-field` | arcane | All abilities are suppressed. | Raw stats, magic and synergies decide; high-total WEAK fighters gain, EXCEPTIONAL fighters lose their compensation. | Symmetric; measured for strength-class win rates. | 4 (new) |
| **Severed Bonds** `severed-bonds` | void | All synergies are suppressed. | The answer to tier III rosters for one duel; mixed rosters lose nothing. | Symmetric; the chooser decides when synergy rosters lose their edge. | 4 (new) |
| **Even Ground** `even-ground` | honor | Each fighter gets no counter bonus. | Stance only doubles a stat; the best stat line wins. | Symmetric. | 4 (new) |
| **Quicksand** `quicksand` | terrain | Each fighter converts up to 2 SPD into DEF. | Speed stance loses 4, Defense gains 4; totals unchanged. | Symmetric. | 4 (new) |
| **Sacred Ground** `sacred-ground` | sanctum | Each fighter is protected from the next harmful opposing effect. | The first curse, power reduction or stance change of each side fails; enhancements and second effects still work. | Symmetric. | 4 (new) |
| **Underdog's Arena** `underdogs-arena` | crowd | For each fighter, if its player is behind in the set: it gets ATK +1, DEF +1. | A small comeback; checked for deliberate-loss incentives (losing costs a third of the set for two stat points). | Helps the trailing side only; never active at level score. | 4 (new) |
| **Mountain Pass** `mountain-pass` | terrain, weather | For each fighter, if its player chose Defense stance: it gets DEF +2. | Defense becomes +4 safer; Speed counters it still. | Symmetric. | 4 (new) |

## high-risk

| Event | Tags | Rules text | Decision it creates | Fairness | Wave |
|---|---|---|---|---|---|
| **Wild Surge** `wild-surge` | arcane, chaos | For each fighter: one at random (each 1 in 3) of: it gets ATK +3 / it gets DEF +3 / it gets SPD +3. | A fighter in its own stance gains 6 one time in three; balanced stat lines lose least. | Symmetric in expectation; drawn separately for each fighter. | 4 (new) |
| **Titan's Forge** `titans-forge` | forge | Each fighter gets ATK ×2 (rounded down). | High-ATK fighters in Attack stance gain most (measured highest winner's Duel Power 94; a constructed stack reaches 105); Defense stance, which beats Attack, is the main answer. A multiplication applies once per fighter stat, so Archfiend does not double twice. | Deterministic but extreme; favours ATK-heavy factions (Demon, Dragon). | 4 (new) |
| **Fateful Clash** `fateful-clash` | honor | Each fighter gets counter bonus +4 (never below 0). | Stance prediction decides. A constructed Samurai stack reaches a counter bonus of 16 (base 4, Fateful Clash 4, Blossom Duelist, War Horn, tier III and Thousand Cuts 2 each; measured maximum in the simulation 12). | Symmetric. | 4 (new) |
| **Dimensional Rift** `dimensional-rift` | chaos | For each fighter: one at random (each 1 in 2) of: it swaps ATK and SPD / it swaps DEF and SPD. | Speed stance becomes a gamble; fighters with even stats lose least. | Symmetric in expectation; drawn per fighter. | 4 (new) |
| **Meteor Shower** `meteor-shower` | sky, weather | For each fighter: one at random (each 1 in 3) of: it gets ATK -3 / it gets DEF -3 / it gets SPD -3. | The stance stat is hit one time in three (-6); event suppression (Eye of Calm, Sky Tyrant) is the answer. | Symmetric in expectation; drawn per fighter. | 4 (new) |
| **Gambler's Moon** `gamblers-moon` | chaos, night | For each fighter: one at random (each 1 in 2) of: it gets Duel Power +4 / it gets Duel Power -2. | A 6-point coin flip per fighter on top of the duel; the stronger commitment still wins most duels (measured). | Symmetric in expectation; drawn per fighter. | 4 (new) |

## Changed retained events

- **Wind Festival**: SPD +1 was a third of Knight's Kingdom (+3) and of every new faction event; +3 gives the twelve faction events one budget. Now: Each Ninja fighter gets SPD +3.

## Faction events

| Faction | Event |
|---|---|
| Ninja | Wind Festival |
| Pirate | Smugglers' Cove |
| Knight | Knight's Kingdom |
| Mage | Ley Line Convergence |
| Samurai | Cherry Blossom Court |
| Demon | Infernal Eclipse |
| Undead | Restless Graveyard |
| Beast | Untamed Wilds |
| Celestial | Heaven's Gate |
| Mech | Scrap Foundry |
| Dragon | Dragon's Peak |
| Spirit | Lantern Festival |
