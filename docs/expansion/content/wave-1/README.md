# E5 Content Wave 1 (Ninja, Pirate, Knight, Mage)

> **Approved development content (owner, 2026-12-10).** The owner approved Wave 1 (variant A: the
> first proposal with balance iteration 1 and the Gilded Grab rename) as development content. Every
> value remains subject to comprehensive balancing after the remaining factions and the advanced CPU
> strategies (roadmap E5, E10). It exists only as the local development pack `dev-e5-wave1`: nothing is
> published, `expansion-1` does not exist yet, and `prototype-2` stays the default for new matches.

## Balance iteration 1 (approved 2026-12-10)

`dev-e5-wave1` is the first proposal with the owner's first balance iteration and one naming
correction, and nothing else:

| Card | First proposal | Iteration 1 |
|---|---|---|
| Stone Wall | 5 / 10 / 6, WEAK | 4 / 10 / 5, MODERATE |
| Iron Charger | 7 / 8 / 7 | 7 / 8 / 6 |
| Shield Maiden | 6 / 9 / 6 | 6 / 8 / 7 |
| Unbroken Line (Knight chain) | DEF +3 and one shield charge | DEF +3 (Shield Wall pair: DEF +2) |
| Cutlass Brawler | 9 / 7 / 6 | 8 / 7 / 6 |
| Arcane Scholar | 8 / 7 / 7 | 8 / 6 / 7 |
| Plunder (Pirate magic) | steals up to 3 ATK | steals up to 2 ATK |
| Gold Tooth's ability | named Plunder, like the Pirate magic card | named **Gilded Grab** (name only: id, effect and values unchanged; variant `GG`) |

The first proposal is frozen as `wave1-baseline-1` (`backend/src/test/resources/content/wave1-baseline-1/`,
content hash `4ea886fb9fbf…` pinned by `Wave1BaselineTest`), and `Wave1BaselineTest` checks that
`dev-e5-wave1` equals the baseline with exactly these changes (variants `I1` and `GG`). The R3 experiments B
and C, the frozen baseline and the comparison results are in [balance experiments](balance-experiments.md);
the baseline and both experiments are also playable as the comparison packs `dev-e5-wave1-baseline-1`,
`dev-e5-wave1-r3b` and `dev-e5-wave1-r3c` (experimental, not proposals), and the held candidates
(Void Oracle 5/7/5 reclassified STRONG, R5b without its Kage Master change, R8) as `dev-e5-wave1-held`.

The [final content review](final-review.md) checks the pack against the specification and lists the
remaining balance concerns for later milestones.

## What the wave contains

| Part | Count | Where |
|---|---|---|
| Characters | 60: 15 per faction (the 21 prototype characters keep their ids, names and factions; 39 new) | faction sheets, [catalog](catalog.md) |
| Abilities | 60, exactly one automatic ability per character; the factions use 8 (Mage) to 12 (Ninja) of the 16 categories | faction sheets |
| Faction magic | 12, three per faction | [magic and synergies](magic-and-synergies.md) |
| Universal magic | the 8 retained cards at prototype-2 values (wave 4 rebalances them) | [magic and synergies](magic-and-synergies.md) |
| Events | the 5 retained events at prototype-2 values, with categories and tags (wave 4 rebalances them) | [catalog](catalog.md) |
| Synergies | 12 faction tiers, 2 partnerships (4 entries), 4 same-faction pairs, 4 directed cross pairs, 8 chains | [magic and synergies](magic-and-synergies.md) |
| Ready-made decks | 5 legal decks; the first is the pack's deck for development matches | [decks](decks.md), [catalog](catalog.md#ready-made-decks) |

Faction sheets: [Ninja](ninja.md) · [Pirate](pirate.md) · [Knight](knight.md) · [Mage](mage.md).
Each card lists its stats and total, strength class, ability and category, activation condition,
the server's own rules text, its strategic role, the reasoning for its stat budget and its synergy
combinations. Retained cards also show their prototype-2 stats.

Testing: [simulation findings](simulation-findings.md) (with recommended adjustments), the
[Duel Lab scenarios](duel-lab-scenarios.md), the
[balance experiments](balance-experiments.md) that measure R1–R8 against the frozen baseline
`wave1-baseline-1`, and the [playtesting guide](playtesting.md).

## Design rules followed

- **Stats** 1–10 each; totals by strength class (specification 5.2): WEAK 21–22, MODERATE 19–20,
  STRONG 17–18, EXCEPTIONAL 15–16. Each faction has all four classes (WEAK 4–5, MODERATE 5–7, STRONG 2–3, EXCEPTIONAL 2).
- **Abilities** have at most two effect components, use only the checkpoints their effects allow, and
  act on one duel only; momentum, victory and defeat conditions read the set's battle history and
  never persist between duels.
- **No strictly superior card:** a higher total always comes with a weaker or narrower ability;
  nine stat lines are shared, each time by cards with different abilities and roles (for example
  Ash Paladin, Silver Templar and Frost Seer at 7 / 8 / 4). Iteration 1 added two shared lines inside
  one faction and class: Cutlass Brawler and Iron Hook (8 / 7 / 6), Iron Charger and Oathkeeper
  (7 / 8 / 6).
- **Balance findings of the prototype** (specification 17.1): SPD gains stay small (P3: the Ninja tier
  II and the Tide Ambush pair trade +2 SPD for ATK and SPD); Mage gets amplification, negation and
  transformation tools (P1); flat stat changes stay at +4 or below, only amounts that scale with
  the roster or the set (up to +5 or +6 in a full formation), multiplication, conversion and theft
  go further, and stacking is measured (P4). The one flat Duel Power change above +4 is Assassin's
  Mark (+5, only when the fighter's current SPD is higher, specification 8.5).
- **Faction identities:** Ninja speed, deception and stance manipulation; Pirate aggression, theft
  and disruption; Knight defense, protection and formations; Mage magic amplification, stat
  manipulation and negation.
- **Synergies:** only the approved partnership map (`PartnershipMap.EXPANSION_1`); the only partner
  pairs among Wave 1 factions are Ninja–Pirate and Knight–Mage, so cross pairs and the cross
  partnerships use those two. Chains cover all three patterns (four same-faction, two two-faction,
  two three-faction) and every faction takes part in at least three. The remaining 16 chains of the
  24 belong to later waves.
- **Art:** procedural placeholder portraits, emblems and sigils are drawn from each card's id and
  faction, so every new card has one; no final artwork was started.

## Validation results

| Check | Result |
|---|---|
| `ContentValidator.validate` (development) | 0 errors, 0 warnings (no strength mismatch, no chain weaker than its pair) |
| Ready deck (`validateDeck`) and the four other decks | legal |
| `Wave1BaselineTest` | the baseline hash is unchanged; the pack is the baseline plus iteration 1; every experiment is valid content with no chain weaker than its pair, and the compared variants keep each tier above the one below |
| `Wave1ExperimentPacksTest`, `Wave1DuelLabScenariosTest` | the comparison packs match the baseline and their variants; the [Duel Lab scenarios](duel-lab-scenarios.md) match the real Duel Lab on all five Wave 1 packs |
| `Wave1SynergyAndMagicTest` (44 tests) | each of the 32 synergies is selected by the real synergy engine for a roster or battle order of its shape and changes some legal duel; every chain replaces its pair; each of the 12 faction magic cards changes some legal duel |
| `Wave1PackTest` (71 tests) | counts per faction and class, totals inside their bands, the 21 retained ids, names and factions, ≥ 5 categories per faction, 3 faction magic per faction, the synergy structure, **one interaction test per ability** (each of the 60 changes some legal duel), exact values for Paper Crane, Lionheart, Dread Admiral, Kraken Caller and Stone Wall's lock |
| `Wave1CatalogExportTest` | the sheets match the pack; every card and magic card has design notes; every documented deck is legal |
| `Wave1DeckPlanTest` | every deck the simulation builds is legal |
| Duel Lab on the real backend | 11 checks of the unusual abilities, see the findings |
| Simulation | 36,000 Quick Duels, see the findings |

`ContentValidator.validateComplete` is not run on Wave 1: it checks a complete expansion (all twelve
factions, 24 chains), which wave 1 is not by design.

## Files

- Pack: `backend/src/main/resources/content/development/dev-e5-wave1/` (`ruleset.json` in the
  content format of `docs/content-format.md`, `pack.json` with the ready deck).
- Design notes (roles, budgets, combinations, decks): [design-notes.json](design-notes.json). The
  Markdown sheets are generated from the pack and these notes:
  `./mvnw test -Dtest=Wave1CatalogExportTest -Darcclash.wave1.write=true` (in `backend/`).
- Simulation: `Wave1Simulation` (opt-in) and the committed report
  [simulation/report-2000-seeds.md](simulation/report-2000-seeds.md).
