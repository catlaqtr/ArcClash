# E5 Content Wave 1 — proposal (Ninja, Pirate, Knight, Mage)

> **Provisional proposal, awaiting the owner's review of the complete wave.** Every character,
> ability, stat, magic card, synergy and value here is PROVISIONAL (roadmap E5, specification 19).
> It exists only as the local development pack `dev-e5-wave1`. Nothing is published, `expansion-1`
> does not exist yet, and `prototype-2` stays the default for new matches.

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
[balance experiments](balance-experiments.md) that measure R1–R8 against the frozen baseline
`wave1-baseline-1`, and the [playtesting guide](playtesting.md).

## Design rules followed

- **Stats** 1–10 each; totals by strength class (specification 5.2): WEAK 21–22, MODERATE 19–20,
  STRONG 17–18, EXCEPTIONAL 15–16. Each faction has all four classes (WEAK 4–5, MODERATE 5–6, STRONG 2–3, EXCEPTIONAL 2).
- **Abilities** have at most two effect components, use only the checkpoints their effects allow, and
  act on one duel only; momentum, victory and defeat conditions read the set's battle history and
  never persist between duels.
- **No strictly superior card:** a higher total always comes with a weaker or narrower ability;
  seven stat lines are shared, each time by cards with different abilities and roles (for example
  Ash Paladin, Silver Templar and Frost Seer at 7 / 8 / 4).
- **Balance findings of the prototype** (specification 17.1): SPD gains stay small (P3: the Ninja tier
  II and the Tide Ambush pair trade +2 SPD for ATK and SPD); Mage gets amplification, negation and
  transformation tools (P1); flat amounts stay at +4 or below, only amounts that scale with the
  roster or the set (up to +5 or +6 in a full formation), multiplication, conversion and theft go
  further, and stacking is measured (P4).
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
