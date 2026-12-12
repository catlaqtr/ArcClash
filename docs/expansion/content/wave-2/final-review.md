# Wave 2 content review (2026-12-11)

> Self-review of the provisional development pack `dev-e5-wave2` against the approved expansion
> specification v1.0, the roadmap, the partnership map and the Wave 1 conventions, before the
> owner's wave review (specification 19, step 7). **Nothing here is approved.** Balance is not the
> goal: comprehensive balancing is E10.

## Result

The proposal meets every approved rule the specification sets for a content wave. Seven design
choices go beyond what Wave 1 did or what the specification fixes; they are listed under
[Decisions for the owner](#decisions-for-the-owner) so the review can confirm or reject each one.
No approved rule, Wave 1 value, ruleset, deck, golden file, snapshot fixture or migration changed.

## Checklist against the specification

| Specification | Requirement | Result | Evidence |
|---|---|---|---|
| 1, 5, 19 | 15 characters per new faction (60), exactly one automatic ability each | met | `Wave2PackTest` |
| 5.2 | stats 1–10; total matches the declared strength (21–22 / 19–20 / 17–18 / 15–16) | met: no `STRENGTH_MISMATCH`; every faction has all four classes | `ContentValidator`, `Wave2PackTest` |
| 5.2 Q-2 | one faction per character | met | content format |
| 5.2 Q-3, CLAUDE.md | momentum, victory, defeat and consecutive conditions read the battle history; nothing persists between duels | met: previous result, consecutive results, previous faction and stance, score, defeats and duels played are all history conditions or scaled amounts | condition vocabulary, `ContentValidator` |
| 5.2 Q-20 | at most two effect components per ability | met: 16 new abilities use two, none more | audit of the pack |
| 5.1 | faction identities (Samurai precision, counters, stance mastery; Demon sacrifice, curses, high-risk power; Undead attrition, defeated fighters, weakening; Beast packs, strength, consecutive attacks) | met | [README](README.md#design-rules-followed), faction sheets |
| 5.3 (guidance) | ≥ 5 of the 16 categories per faction; every category in ≥ 3 of the 12 factions | met with eight factions already: Samurai 10, Demon 9, Undead 9, Beast 10; every category in 3–7 factions | [category coverage](category-coverage.md), `Wave2PackTest` |
| 8 | three faction magic cards per faction, usable only by that faction; universal magic unchanged | met: 12 new, the 8 universal cards byte-identical | `Wave2PackTest`, `QuickDuelRulesV3.magicRefusal` |
| 9.1 | tier I (2), II (3–4), III (5); only the highest applies; consumed fighters count | met: engine rules unchanged; values follow the 1 / 2 / 3 progression | `Wave2SynergyAndMagicTest` |
| 9.2, 9.3 | only the approved partnership map | met: the 9 partnerships among the eight factions are exactly `PartnershipMap.EXPANSION_1` restricted to them (the 7 new ones: Ninja–Samurai, Ninja–Demon, Pirate–Undead, Pirate–Beast, Knight–Samurai, Mage–Demon, Demon–Undead) | `Wave2PackTest` |
| 10 Q-7 | pairs: partnerships in both directions plus A → A | met: 26 pairs (8 same-faction, 18 directed cross) | `Wave2PackTest` |
| 10 Q-8 | chains: exactly 24 in the end, three patterns, each stronger than the pair it replaces, every faction in several | met for this wave: 16 of 24 (Wave 2 adds 4 same-faction, 2 two-faction, 2 three-faction); every faction in ≥ 3; validator reports no weaker chain | `Wave2PackTest`, `Wave2SynergyAndMagicTest` |
| 13.5, ADR-0006 | development content only, never the default | met: `dev-e5-wave2` loads only with development content enabled; `StarterContent.FOR_NEW_MATCHES` stays `prototype-2`; `expansion-1` not created | `DevelopmentContentConfigurationTest`, `DeckServiceTest` |
| 19 steps 1–6 | design sheets, data, validator and rules text, interaction tests, Duel Lab checks, simulation and refinement | met | this folder, the tests in the README |
| Roadmap E5 | earlier waves stay playable; Wave 1 not rebalanced | met: `dev-e5-wave1` and its four comparison packs unchanged; Wave 1 values copied unchanged into Wave 2 | `Wave2PackTest`, `Wave1BaselineTest` |
| E6 | collection, deck builder, analysis and custom Quick Duel work with 120 cards; saved decks never modified | met: explicit **Copy to…** creates a new deck; existing decks and matches untouched | `Wave2DeckBuilderTest`, `wave2.spec.ts`, `Decks.test.tsx` |

## Decisions for the owner

| # | Choice | Why | Alternative |
|---|---|---|---|
| W2-1 | **Flat amounts above +4** on four new cards: Blood Pact (ATK +5, DEF −2), Dread Marquis (Duel Power +6, SPD −2), Alpha Wolf (Duel Power +5 with ≥ 3 Beasts drafted), Chaos Imp (Duel Power +5 or −1 at random). Wave 1 kept flat stat changes at +4 (only Assassin's Mark gives +5 power) | the Demon identity is "high-risk power" with a drawback (8.5 allows conditional cards above the anchor); Alpha Wolf is conditional on a pack. Net values stay at +3 to +5 | cap at +4 and raise the drawbacks' share; measured effect in the findings |
| W2-2 | **Perfect Parry** (Samurai magic, protection) cancels the opponent's counter bonus and gives ATK +2, instead of the first proposal's own counter bonus +2 | the first proposal stacked Samurai counters to +10 (Duel Lab S3) and was the weakest new magic (45.1%) | keep the counter-stacking version, or cancel only |
| W2-3 | **Tier III values** of Demon (ATK +1, opponent DEF −2) and Undead (DEF +1, opponent ATK −2) count an opponent reduction as a stat point | follows the approved 1 / 2 / 3 progression; the first proposal's 4 points broke it | count reductions at half weight |
| W2-4 | **Ready deck *Four New Banners*** uses only the four new factions, so the CPU showcases them | a development match against the CPU then plays Wave 2 cards every duel | a mixed eight-faction ready deck (documented as *Eight Banners*) |
| W2-5 | **Two three-faction chains** do not follow partnerships (Demon → Ninja → Samurai, Undead → Beast → Samurai); Final Hunt replaces no pair because Beast → Samurai has none | allowed by 10 Q-8 ("a chain does not have to follow partnerships"); they give Samurai a third chain | partnership-only chains |
| W2-6 | **Shared stat lines** inside a faction (Beast: Sabertooth, Hunting Panther and Howling Warg at 8 / 5 / 6; Demon: Malice Seer, Pact Broker and Chaos Imp at 6 / 6 / 7) | different abilities and conditions, so none is dominated; Wave 1 has the same pattern after iteration 1 | vary one stat per card |
| W2-7 | **Rules-text article** ("is an Undead", "was an Undead"): a one-line `RulesText` change, no Wave 1 text changes | correct English for vowel-initial factions (Undead now, Celestial later) | keep "a Undead" |

## Remaining concerns (for playtesting and E10)

- **CPU limits dominate the bot numbers:** the highest-printed-stat stance rule favours DEF-heavy
  Knights and Undead and penalises the counter-based Samurai; no bot plans chains or battle order.
  Samurai (42.7–49.3%) should be judged by human play; E7 brings stance prediction.
- **Five-of-one rosters** remain the strongest bot plan (78.9% of sets in synergy self-play; Wave 1
  75.2%): the open Wave 1 R3 question applies to the new tiers too.
- **Attack-only multipliers** (Woolly Mammoth 94.8% in synergy self-play, n = 97; Twin Sword Ronin)
  look like Lionheart in Wave 1: strong against bots that never defend in time.
- **Low-activation cards** by design (Revenant 8.5%, Shade Cultist 11.6%, Sabertooth 14.6%).
- **Exceptional cards under random stances** (Lich 28.1%, Archfiend 29.2%, Shogun 38.0%) repeat the
  Wave 1 pattern (exceptional 42.5%); conditional moderate cards drop to 16–34% under the
  stance-biased bots (Venom Serpent, Yumi Archer, Pact Broker, Necro Acolyte).
- **Mixed rosters weaken with eight factions** (2+1+1+1: 14.7% in synergy self-play): a deck-building
  signal to judge in play.

## Not in this wave (by instruction)

Universal magic and events (wave 4), Celestial, Mech, Dragon and Spirit (waves 3 and 4), the last 8
chains, the advanced CPU (E7), Championship and Draft Arena, publication of `expansion-1`.
