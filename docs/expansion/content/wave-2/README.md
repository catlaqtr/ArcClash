# E5 Content Wave 2 (Samurai, Demon, Undead, Beast)

> **Approved development content (owner, 2026-12-12).** The owner approved the complete Wave 2
> collection and all seven review decisions (W2-1 to W2-7, [final review](final-review.md)) as
> development content. Every value remains subject to comprehensive balancing (roadmap E7, E10).
> It exists only as the local development pack `dev-e5-wave2`: nothing is published,
> `expansion-1` does not exist, `prototype-2` stays the default for new matches, and the approved
> Wave 1 pack `dev-e5-wave1` and its comparison packs stay as they were and remain playable.

## What the wave contains

`dev-e5-wave2` is **cumulative**: the approved Wave 1 content copied unchanged (`Wave2PackTest`
compares every Wave 1 character, magic card, event and synergy with `dev-e5-wave1`) plus four new
factions.

| Part | Wave 2 adds | Pack total | Where |
|---|---|---|---|
| Characters | 60: 15 per faction (Samurai, Demon and Undead 5 / 6 / 2 / 2 or 4 / 6 / 3 / 2 or 5 / 5 / 3 / 2 WEAK / MODERATE / STRONG / EXCEPTIONAL; Beast 5 / 6 / 2 / 2) | 120 of eight factions | faction sheets, [catalog](catalog.md) |
| Abilities | 60, exactly one automatic ability each; 9–10 of the 16 categories per new faction | 120 | faction sheets, [category coverage](category-coverage.md) |
| Faction magic | 12, three per new faction | 24 | [magic and synergies](magic-and-synergies.md) |
| Universal magic | none (wave 4) | the 8 retained cards, unchanged | [catalog](catalog.md) |
| Events | none (wave 4) | the 5 retained events, unchanged | [catalog](catalog.md) |
| Roster tiers | 12 (three per new faction) | 24 | [magic and synergies](magic-and-synergies.md) |
| Cross-faction roster partnerships | the 7 newly available partnerships (14 entries, one per side) | 9 (18 entries) | [magic and synergies](magic-and-synergies.md#partnerships-available-with-eight-factions) |
| Battle-order pairs | 4 same-faction, 14 directed cross pairs (the 7 partnerships both ways) | 26 (8 same-faction, 18 cross) | [magic and synergies](magic-and-synergies.md) |
| Three-fighter chains | 8: four same-faction, two two-faction, two three-faction | 16 of the approved 24 | [magic and synergies](magic-and-synergies.md) |
| Decks | the ready deck *Four New Banners* and 8 documented concepts, all legal | | [decks](decks.md) |

Faction sheets: [Samurai](samurai.md) · [Demon](demon.md) · [Undead](undead.md) · [Beast](beast.md).
Each card lists its stats and total, strength class, ability and category, activation condition,
the server's own rules text, ability strength, strategic role, stat-budget reasoning, intended
synergy combinations and intended counter-play.

Reviewing: [final content review](final-review.md) (checklist against the specification, the seven
approved decisions, measured stacking, the balance backlog), [simulation findings](simulation-findings.md)
(with the refinements made before approval), [Duel Lab scenarios](duel-lab-scenarios.md) and the
[playtesting guide](playtesting.md).

## Design rules followed

- **Stats** 1–10 each; totals by strength class (specification 5.2): WEAK 21–22, MODERATE 19–20,
  STRONG 17–18, EXCEPTIONAL 15–16. The approved bands and the two-component limit are unchanged.
- **Abilities** have at most two effect components, act on one duel only, and read the set's battle
  history (previous result, previous fighter's faction, previous stance, defeats, score, duels played)
  without persisting anything between duels.
- **Faction identities** (specification 5.1):
  - *Samurai*: precision, counter bonuses, anti-counter and stance mastery (Blossom Duelist, Sword
    Saint, Kensei, Parry Master, Stance Master, Shogun; magic Perfect Parry, Focused Strike,
    Unwavering Blade).
  - *Demon*: curses, sacrifice (the largest self-boosts carry a drawback: Blood Reaver, Dread
    Marquis, Archfiend, Blood Pact), disruption (Abyss Lord, Damnation) and high-risk power
    (Chaos Imp).
  - *Undead*: attrition (amounts scaled by duels played), weakening, previous defeats (Ghoul, Lich,
    Revenant, Raise the Fallen) and comebacks (score-conditioned Necro Acolyte, Gravebound Champion,
    Deathless).
  - *Beast*: pack synergy (Den Mother, Alpha Wolf, Beast King, Pack Call, Wild Pack), aggression
    (Attack-stance and previous-Attack cards) and raw strength (the highest average printed ATK, 7.5, of the eight
    factions).
- **No strictly dominated card:** a higher total always comes with a weaker or narrower ability;
  where two cards share a stat line (for example Echo Blade, Ghoul, Sabertooth, Hunting Panther and
  Howling Warg at 8 / 5 / 6) their abilities, conditions and roles differ.
- **Magic:** the three cards of each new faction play different roles (Beast's two enhancements are a
  flat Feral Rage and a pack-scaled Pack Call, as Wave 1's Knight has two protection cards); the 8
  universal cards are unchanged (their rebalancing is wave 4).
- **Synergies:** only the approved partnership map (`PartnershipMap.EXPANSION_1`, unchanged); tiers
  follow the approved 1 / 2 / 3 stat-point progression (tier III may add one non-stat extra, as
  Wave 1's Mage tier); partnerships give +1 to one stat per side, like Wave 1; every chain is worth
  more than the pair it replaces; Wave 1 synergy values unchanged.
- **Chains:** 8 of the remaining 16 (16 of 24 used). Same-faction chains for each new faction; two
  two-faction chains on new partnerships (Demon → Undead → Demon, Beast → Pirate → Beast); two
  three-faction chains (Demon → Ninja → Samurai, Undead → Beast → Samurai). Every one of the eight
  factions now takes part in at least three chains; the last 8 stay for waves 3 and 4 (Dragon,
  Spirit, Mech, Celestial).
- **Rules text** is generated by the server (`RulesText`); the one engine-side change of this wave
  is the article before a faction name ("an Undead"), which changes no Wave 1 text.
- **Art:** procedural placeholder portraits, emblems and colours for the four new factions; no final
  artwork.

## Deck builder (E6) with Wave 2

- The collection, deck editor and analysis list all 120 characters and 32 magic cards of
  `dev-e5-wave2`, with the eight faction filters, the new ability and effect categories, the new
  partnerships, pairs and chains, and faction-magic compatibility.
- **Wave 1 decks are never changed.** Saved decks stay on the ruleset they were built for. The deck
  list offers **Copy to…** on every deck: it creates a *new* deck for the chosen ruleset (named
  "<deck> (<ruleset>)") only when every card exists there, and otherwise refuses and lists the
  missing cards; the original deck is untouched. Every Wave 1 card exists unchanged in Wave 2, so
  every Wave 1 deck copies.
- Custom decks play development Quick Duels on `dev-e5-wave2`; the CPU plays the pack's ready deck
  (*Four New Banners*) until E7.

## Validation results

| Check | Result |
|---|---|
| `ContentValidator.validate` (development) | 0 errors, 0 warnings (no strength mismatch, no chain weaker than its pair) |
| `Wave2PackTest` (75 tests) | Wave 1 copied unchanged; counts per faction, class and band; unique ids and names; ≥ 5 categories per faction and every category in ≥ 3 factions; 3 faction magic per faction; the synergy structure (24 tiers, 9 partnerships equal to the map, 26 pairs, 16 chains, every faction in ≥ 3 chains); **one interaction test per new ability** (each of the 60 changes some legal duel); exact values for Sword Saint, Kensei, Archfiend, Death Shepherd, Lich, Revenant, Beast King, Woolly Mammoth, Chaos Imp and Abyss Lord |
| `Wave2SynergyAndMagicTest` | each of the 84 synergies is selected by the real `SynergyEngine` for a roster or battle order of its shape and changes some legal duel; every chain replaces its pair (where one exists); each of the 12 new faction magic cards changes some legal duel |
| `Wave2CatalogExportTest` | the sheets match the pack; every new card and magic card has design notes; every documented deck is legal |
| `Wave2DuelLabScenariosTest` | the [20 Duel Lab scenarios](duel-lab-scenarios.md) resolve as documented on `dev-e5-wave2` |
| `Wave2DeckBuilderTest` | the deck builder's collection, validation and analysis on 120 cards; every documented deck valid with its partnership, pairs and a chain reachable; every Wave 1 deck valid in Wave 2 with the same partnerships |
| Frontend unit tests | faction styles for all eight factions, the deck copy (wider and narrower target), deck store |
| Playwright `wave2.spec.ts` (real backend) | 120-card collection and the new faction filters; a Wave 1 deck copied into Wave 2 with the original unchanged; a Wave 2 partnership deck imported, analysed and played in a complete Quick Duel against the CPU's ready deck |
| Simulation | 36,000 Quick Duels, see the [findings](simulation-findings.md) |

## Files

- Pack: `backend/src/main/resources/content/development/dev-e5-wave2/` (`ruleset.json`, `pack.json`).
- Design notes (roles, budgets, combinations, counter-play, decks): [design-notes.json](design-notes.json).
  The Markdown sheets are generated from the pack and these notes (in `backend/`):
  `./mvnw test -Dtest=Wave2CatalogExportTest -Darcclash.wave2.write=true`.
- Duel Lab scenarios: `backend/src/test/resources/content/wave2-duel-lab-scenarios.json`, sheet written by
  `./mvnw test -Dtest=Wave2DuelLabScenariosTest -Darcclash.wave2.write=true`.
- Simulation: `Wave2Simulation` (opt-in) and the committed reports in [simulation/](simulation/).
