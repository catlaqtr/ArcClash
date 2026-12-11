# Wave 1 final content review (2026-12-10)

> Review of the development pack `dev-e5-wave1` (first proposal + balance iteration 1) against the
> approved expansion specification v1.0, before the owner's review of the complete wave. Balance is
> not the goal of this review: comprehensive balancing continues after the remaining factions and the
> advanced CPU strategies exist.

## Approval (owner, 2026-12-10)

The owner approved variant A as the Wave 1 **development content**, with two final corrections:
Gold Tooth's ability renamed Gilded Grab (Q1 below), and the held-candidates experimental pack
corrected to the requested Void Oracle 5/7/5 STRONG. Wave 1 remains subject to future comprehensive
balancing; it is not published and `expansion-1` is not created (specification 0.1, content wave
approvals).

## Result

The pack meets every approved rule the specification sets for wave 1. The review found two
documentation defects and one test gap, all fixed without changing any card value; the one naming
question was decided by the owner. No balance value changed.

| # | Finding | Kind | Resolution |
|---|---|---|---|
| F1 | The faction sheets had no **intended counter-play** per character, which specification 19 step 1 requires of a design sheet | documentation defect | fixed: a counter-play line for all 60 characters in `design-notes.json`, rendered as "Intended counter-play" in the faction sheets; `Wave1CatalogExportTest` now fails if one is missing |
| F2 | The wave's **synergy and chain tests** (specification 19 step 4) covered the structure, not each synergy; faction magic had no per-card interaction test | test gap | fixed: `Wave1SynergyAndMagicTest` (44 tests) shows the real `SynergyEngine` selecting each of the 32 synergies for a roster or battle order of its shape, each changing some legal duel, every chain replacing the pair of its last two factions, and each of the 12 faction magic cards changing some legal duel |
| F3 | The README said flat amounts stay at +4 or below; Assassin's Mark gives Duel Power +5 (conditional: current SPD higher, specification 8.5 allows conditional cards above the anchor) | documentation defect | fixed: the README now says flat *stat* changes stay at +4 and names the one +5 power card |
| Q1 | Gold Tooth's ability and the Pirate magic card are both named **Plunder**; with both in one duel the log reads "Plunder steals 2 ATK" twice (Duel Lab P1, P2) | naming question, not a rule violation | **resolved by the owner:** the ability is renamed **Gilded Grab** (variant `GG`; id, effect and values unchanged); the magic card keeps the name Plunder; the log now reads "Gilded Grab (ability) steals 2 ATTACK; Plunder (magic) steals 2 ATTACK" |

## Checklist against the specification

| Specification | Requirement | Result | Evidence |
|---|---|---|---|
| 1, 5 | 15 characters per faction (60), exactly one ability each | met | `Wave1PackTest` |
| 5.2 | stats 1–10; total 15–22 matching the declared strength (21–22 weak, 19–20 moderate, 17–18 strong, 15–16 exceptional) | met: no `STRENGTH_MISMATCH` | `ContentValidator`, `Wave1PackTest` |
| 5.2 Q-2 | one faction per character | met | content format |
| 5.2 Q-3 | an ability acts only in its own duel; history is read, nothing persists | met: only battle-history conditions (previous result, previous faction, score, duels played) | condition vocabulary, `ContentValidator` |
| 5.2 Q-20 | at most two effect components per ability | met: maximum 2 (Kage Master, Lionheart, Archmage, Void Oracle, Powder Monkey, Dread Admiral, Stone Wall, Dawn Sentinel, Vow Keeper) | audit of the pack |
| 5.2 Q-21 | the 21 existing characters keep ids, names and factions; old rulesets untouched | met | `Wave1PackTest`; `prototype-2` and the golden files unchanged |
| 5.1 | faction identities | met: Ninja speed and stance tricks, Pirate theft and aggression, Knight protection and formations, Mage amplification, negation and transformation | sheets |
| 5.1 coverage (guidance) | ≥ 5 of the 16 categories per faction | met: Ninja 12, Pirate 11, Knight 11, Mage 8 | `Wave1PackTest` |
| 5.1 coverage (guidance) | every category in ≥ 3 factions | **not yet** (expected): magic amplification appears only in Mage; anti-counter, stat-based, opponent-based, previous victory/defeat and stance manipulation in two factions. The rule spans twelve factions; waves 2 and 3 complete it | audit |
| 8.1 | 3 faction magic per faction; faction cards only for their faction; the 8 retained universal cards | met (12 + 8); rebalancing the universal cards is wave 4 | `Wave1PackTest`, `QuickDuelRulesV3.magicRefusal` |
| 8.5 (provisional) | magic anchor about +3 to one stat; conditional and faction cards may exceed it | met; the strongest unconditional faction card, Plunder, reduced to 2 in iteration 1 | sheets, simulation |
| 9.1 | tiers I/II/III at 2, 3–4, 5 drafted fighters | met: 12 tier effects; thresholds are engine rules | `SynergyEngine`, F2 tests |
| 9.2, 9.3 | cross-faction roster synergies only on approved partnerships | met: Ninja–Pirate and Knight–Mage, both sides | `Wave1PackTest`, F2 tests |
| 10 | same-faction pairs, directed cross pairs on partnerships, chains of the three patterns, chain worth more than its pair, every faction in several chains | met: 4 + 4 pairs; 8 chains (4 same-faction, 2 two-faction, 2 three-faction); no `CHAIN_NOT_STRONGER`; Ninja and Mage in 4 chains, Pirate and Knight in 3 | `Wave1PackTest`, F2 tests |
| 4.1, 4.2 | ready deck 21 + 8, no duplicates, legal | met for all five decks | `Wave1PackTest`, `Wave1CatalogExportTest` |
| 4.3, 19 | id conventions; ids never reused for another card | met: no retired id (Dual Momentum, Winter's Grasp, the prototype tier ids) reused | audit |
| 13.5 | development content local only, never the default | met: `prototype-2` stays the default; development matches are flagged and excluded from statistics | `StarterContent`, existing tests |
| 18 | validator over the content; one interaction test per ability; generated rules text | met: 60 ability tests, 44 synergy and magic tests, rules text from `RulesText` | `Wave1PackTest`, `Wave1SynergyAndMagicTest` |
| 19 steps 1–6 | design sheets, data, validator and catalog, interaction tests, Duel Lab checks, simulation report | met after F1 and F2 | this folder |

Ability categories are authoring tags (5.3). Three tags were checked by hand and kept: Hex Binder is
tagged magic negation although it suppresses the opposing *ability* (the sixteen character categories
have no ability-negation category; 8.4 has one for magic cards); Kraken Caller's random curse is tagged
stat manipulation; Chronomancer, which grows with the duels played, is tagged score-based.

## The current balance (variant A)

`dev-e5-wave1` is the first proposal plus balance iteration 1 (R1b, R2b, Plunder 2) and the Gilded
Grab rename, as approved.
Bot measurements, 2,000 seeds (36,000 sets) against the frozen baseline: faction spread 11.4 → 8.9
points pooled and 22.8 → 17.8 in synergy self-play; Knight duels 57.8% → 55.4%. Details in
[balance experiments](balance-experiments.md).

## Remaining balance concerns, for later milestones

These are recorded, not acted on: the owner decided that comprehensive balancing follows the
remaining factions and the advanced CPU strategies (E7, E9, E10).

| Concern | Measure (variant A, pooled bot play) | Why it waits |
|---|---|---|
| Five-of-one-faction rosters | win 75.2% of sets in synergy self-play; same-faction chains active in a third of those duels and winning 70–77% | the synergy bot drafts by roster shape and never plans mixed orders; R3 experiment C helps only modestly; human play and the advanced CPU must judge it |
| Knight lead | 55.4% of duels pooled, 62.1% in synergy self-play, 52.1% under random play | mostly the bots' rule of playing their highest stat (Defense stance wins 58.3%); not a card finding until the advanced CPU chooses stances |
| High performers left unchanged | Reef Warden 67.2%, Dawn Sentinel 64.8%, Shield Maiden 64.7%, Oathkeeper 61.8%, Night Hawk 57.8% (rose as the field weakened) | specialised and defensive cards; the 40–60% range is not a target for every card |
| Void Oracle | 22.9% of duels; its double negation acts in every duel but decides 8% | held: the held-candidates pack tests the requested 5/7/5 STRONG (37.0% [33.8–40.2], decisive 11.4%); 5/7/4 EXCEPTIONAL reached 29.3%; bots never play around it |
| Low performers held (R5b, R8) | Flame Weaver 35.2%, Vow Keeper 35.9%, Powder Monkey 31.2%, Kage Master 34.7%; Aegis decisive 10.3% | held for targeted playtesting in `dev-e5-wave1-held`; Kage Master waits for a better proposal |
| Under observation | Paper Crane 31.8%, Kraken Caller 38.4%, Alchemist 40.0%, Ember Step 39.3% (acts in 9% of duels) | they depend on prediction and stance choice, which the bots do not model |
| Spell Shield | decisive in 7.1% of its duels | universal magic is wave 4 |
| Cross-faction synergies | every Wave 1 cross pair belongs to a partnership, so strengthening cross pairs helps only partner decks; non-partner mixes have only the three-faction chains | structural until waves 2–3 add the other 22 partnerships and wave 4 the remaining chains |
| Rare chains | three-faction chains active in 0.1% of synergy-bot duels (n ≈ 40, interval about ±20 points) | too rare to measure with the current bots; Duel Lab C1, C2 and M1 cover them by hand |

## Experimental packs (playable locally, not proposals)

| Pack | Content | Purpose |
|---|---|---|
| `dev-e5-wave1-baseline-1` | the first proposal, frozen | compare old and new values |
| `dev-e5-wave1-r3b` | A + T3b | R3 experiment B |
| `dev-e5-wave1-r3c` | A + T3b + cross pairs +1 | R3 experiment C |
| `dev-e5-wave1-held` | A + Void Oracle 5/7/5 STRONG + R5b without its Kage Master change + R8 | the held candidates (the first version with 5/7/4 EXCEPTIONAL is kept as simulation variant `HCb`) |

All four are generated from the frozen baseline by `Wave1ExperimentPacksTest` (all but the frozen
baseline carry the Gilded Grab rename), which checks their
content hashes, and every one is covered by the [Duel Lab scenarios](duel-lab-scenarios.md).
