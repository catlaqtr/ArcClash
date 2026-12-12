# E5 Content Wave 3 (Celestial, Mech, Dragon, Spirit)

> **Approved development content (owner, 2026-12-12)**, subject to future comprehensive balancing
> (E7, E10), with the seven decisions W3-1 to W3-7 recorded in the [final review](final-review.md).
> It exists only as the local development pack `dev-e5-wave3`: nothing is published, `expansion-1`
> does not exist, `prototype-2` stays the default for new matches, and the approved packs
> `dev-e5-wave1` and `dev-e5-wave2` and the Wave 1 comparison packs stay as they were and remain
> playable.

## What the wave contains

`dev-e5-wave3` is **cumulative**: the approved Wave 1 and Wave 2 content copied unchanged
(`Wave3PackTest` compares every character, magic card, event and synergy of `dev-e5-wave2` with
its copy, byte for byte and in the same order) plus the last four factions of the specification.

| Part | Wave 3 adds | Pack total | Where |
|---|---|---|---|
| Characters | 60: 15 per faction (WEAK / MODERATE / STRONG / EXCEPTIONAL: Celestial 4 / 5 / 4 / 2, Mech and Dragon 5 / 6 / 2 / 2, Spirit 5 / 5 / 3 / 2) | 180 of twelve factions | faction sheets, [catalog](catalog.md) |
| Abilities | 60, exactly one automatic ability each; 6–9 of the 16 categories per new faction | 180 | faction sheets, [category coverage](category-coverage.md) |
| Faction magic | 12, three per new faction | 36 | [magic and synergies](magic-and-synergies.md) |
| Universal magic | none (wave 4) | the 8 retained cards, unchanged | [catalog](catalog.md) |
| Events | none (wave 4) | the 5 retained events, unchanged | [catalog](catalog.md) |
| Roster tiers | 12 (three per new faction) | 36 (complete) | [magic and synergies](magic-and-synergies.md) |
| Cross-faction roster partnerships | the 15 remaining partnerships (30 entries, one per side) | 24 (48 entries; complete, every faction has its four partners) | [magic and synergies](magic-and-synergies.md#all-twenty-four-partnerships) |
| Battle-order pairs | 4 same-faction, 30 directed cross pairs (the 15 partnerships both ways) | 60 (12 same-faction, 48 cross; complete) | [magic and synergies](magic-and-synergies.md) |
| Three-fighter chains | 6: four same-faction, one two-faction, one three-faction | 22 of the approved 24 (2 reserved for wave 4, decision W3-1) | [magic and synergies](magic-and-synergies.md) |
| Decks | the ready deck *Final Banners*, 7 partnership concepts and a twelve-faction deck, all legal | | [decks](decks.md) |

Faction sheets: [Celestial](celestial.md) · [Mech](mech.md) · [Dragon](dragon.md) · [Spirit](spirit.md).
Each card lists its stats and total, strength class, ability and category, activation condition,
the server's own rules text, ability strength, strategic role, stat-budget reasoning, intended
synergy combinations and intended counter-play.

Reviewing: [final content review](final-review.md) (checklist against the specification, the
approved decisions, the final targeted review, the E7/E10 backlog additions), [simulation findings](simulation-findings.md)
(with the refinements made during the wave), [Duel Lab scenarios](duel-lab-scenarios.md) and the
[playtesting guide](playtesting.md).

## Design rules followed

- **Stats** 1–10 each; totals by strength class (specification 5.2): WEAK 21–22, MODERATE 19–20,
  STRONG 17–18, EXCEPTIONAL 15–16. The approved bands and the two-component limit are unchanged.
- **Abilities** have at most two effect components, act on one duel only, and read the set's battle
  history (previous result, previous fighter's faction and stance, score, duels played) without
  persisting anything between duels.
- **Faction identities** (specification 5.1; specialisations, not exclusive restrictions):
  - *Celestial*: blessings and protection (Halo Guard, Mercy Cleric, Seraphim, Heavenly Host III,
    Purify), purification that **prevents** eligible harmful effects before they apply and never
    removes a resolved one (the approved Q-24 shield variant), comebacks (Dawn Acolyte, Hope Bearer,
    Dawn Valkyrie, Aurora Empress, Divine Blessing, Last Light) and score- and defeat-based abilities.
  - *Mech*: upgrades that scale with the duels played (Scrap Drone, Omega Prototype, Overclock),
    stat conversion for the chosen stance (Gear Scout, Power Converter, Colossus Zero, Adaptive
    Shift), opponent-based adjustment (Assimilator, Siege Frame, Sentry Turret, Countermeasure),
    tactical tools (Signal Jammer, Logic Core) and duel progression (Tactical Analyzer).
  - *Dragon*: battlefield dominance (Sky Tyrant cancels the event, Arena Drake and Ember Hatchling
    use it), conditional power on printed ATK (Bronze Dragon, Dragon Emperor, Tyrant's Roar), stat
    thresholds (Elder Wyrm's current ATK ≥ 10, Ash Wyrm) and big effects with trade-offs (Blood
    Drake, Ancient Dragon, Dragonscale). Dragons have the highest average printed ATK, 7.6, of the
    twelve factions.
  - *Spirit*: illusions through stance manipulation (Will-o'-Wisp, Phantom Dancer, Grand Illusionist,
    Nine-Tailed Fox, Mind Fog), redirection (Mist Maiden, Mirror Spirit, Wind Kami, Spirit Sovereign,
    Phantom Ward: the first redirection content), counter disruption (Spirit Medium), magic and
    ability negation (Whispering Shade, Spirit Silence) and random draws (Fox Spirit, Shapeshifter).
    Every random outcome is drawn by the server and logged; nothing hides or falsifies revealed
    information.
- **No strictly dominated card:** a higher total always comes with a weaker or narrower ability;
  cards that share a stat line differ in ability, condition and role. Cards close to an earlier card
  were checked against it (Hope Bearer against Ash Paladin, Radiant Archon against Lich, Yurei
  against Wraith, Lumen Priestess against Arcane Scholar).
- **Magic:** three cards per new faction with different roles; the 24 earlier faction cards and the
  8 universal cards are unchanged (universal rebalancing is wave 4).
- **Synergies:** only the approved partnership map (`PartnershipMap.EXPANSION_1`, unchanged); tiers
  follow the approved 1 / 2 / 3 stat-point progression (Celestial tier III adds a one-charge stat
  purification as its one non-stat extra, as Wave 1's Mage tier does); partnerships give +1 to one
  stat per side; cross pairs are worth two stat points each; every chain is worth more than the
  pair it replaces; earlier synergy values unchanged.
- **Chains:** 6 of the remaining 8 (22 of 24 used). Same-faction chains for each new faction
  (Heavenly Chorus, Full Assembly, Dragonflight, Spirit Parade), one two-faction chain on a new
  partnership (Sacred Mist: Celestial → Spirit → Celestial) and one three-faction chain (Iron
  Dominion: Mech → Beast → Dragon; three-faction chains carry no partnership restriction). Each new
  faction takes part in two chains. The last two are left for wave 4, whose roadmap entry lists "the
  remaining chains"; approved as decision W3-1 (the final two are chosen in wave 4 for faction
  coverage and strategic diversity).
- **New engine capabilities in content** (all were already supported and tested with synthetic
  content in E2/E3; no engine change in this wave): redirection, kind-filtered protection, event
  suppression (for one fighter or the whole duel), suppression of opposing roster synergies and of
  the battle-order synergy, synergy amplification, stat conversion, stance randomisation of the
  opponent, and the conditions *opponent committed magic*, *duel number*, *distinct factions
  drafted*, *event category* and *current stat comparison*.
- **Rules text** is generated by the server (`RulesText`), unchanged.
- **Art:** procedural placeholder portraits and new emblems and colours for the four new factions
  (Celestial radiant ring, Mech gear, Dragon horned eye, Spirit circling wisps); no final artwork.

## Deck builder (E6) with Wave 3

- The collection, deck editor and analysis list all 180 characters and 44 magic cards of
  `dev-e5-wave3`, with the twelve faction filters, faction styling, the new ability and effect
  categories, all 24 partnerships, 60 pairs and 22 chains, and faction-magic compatibility.
- **Earlier decks are never changed.** Saved decks stay on the ruleset they were built for. **Copy
  to…** creates a *new* deck for `dev-e5-wave3`; every Wave 1 and Wave 2 card exists there
  unchanged, so every Wave 1 and Wave 2 deck copies, with the same partnerships
  (`Wave3DeckBuilderTest`, `wave3.spec.ts`).
- Custom decks play development Quick Duels on `dev-e5-wave3`; the CPU plays the pack's ready deck
  (*Final Banners*) until E7.

## Validation results

| Check | Result |
|---|---|
| `ContentValidator.validate` (development) | 0 errors, 0 warnings |
| `ContentValidator.validateComplete` | the only error is `CHAIN_COUNT` (22 of 24 chains, decision W3-1); no `CHAIN_COVERAGE` warning: every faction is in at least two chains |
| `Wave3PackTest` (82 tests) | earlier content copied unchanged; counts per faction, class and band; unique ids and names; ≥ 5 categories per faction and every category in ≥ 3 of the twelve factions (now final); 3 faction magic per faction; the complete synergy structure (36 tiers, all 24 partnerships with both sides, 12 same-faction and 48 directed cross pairs, 22 chains); one interaction test per new ability (60); exact-value tests for purification, redirection (and a redirected curse stopped by the new target's purification), event removal and cancellation, synergy suppression and amplification, copying, conversion, upgrades, thresholds, dominance, stance illusions against a lock and curse suppression |
| `Wave3SynergyAndMagicTest` (178 tests) | each of the 166 synergy entries is selected by the real `SynergyEngine` for a roster or battle order of its shape and changes some legal duel; every chain replaces its pair (where one exists); each of the 12 new faction magic cards changes some legal duel |
| `Wave3CatalogExportTest` | the sheets match the pack; every new card and magic card has design notes; every documented deck is legal |
| `Wave3DuelLabScenariosTest` | the [20 Duel Lab scenarios](duel-lab-scenarios.md) resolve as documented on `dev-e5-wave3` |
| `Wave3DeckBuilderTest` | the deck builder's collection, validation and analysis on 180 cards; every documented deck valid with its partnership, pairs and a chain reachable; every Wave 1 and Wave 2 deck valid in Wave 3 with the same partnerships |
| Frontend unit tests | faction styles and CSS scopes for all twelve factions |
| Playwright `wave3.spec.ts` (real backend) | 180-card collection and the new faction filters; a Wave 2 deck copied into Wave 3 with the original unchanged; a Wave 3 partnership deck (Sacred Oath) imported, analysed and played in a complete Quick Duel against the CPU's ready deck |
| Simulation | 36,000 Quick Duels per run, see the [findings](simulation-findings.md) |

## Files

- Pack: `backend/src/main/resources/content/development/dev-e5-wave3/` (`ruleset.json`, `pack.json`).
- Design notes (roles, budgets, combinations, counter-play, decks): [design-notes.json](design-notes.json).
  The Markdown sheets are generated from the pack and these notes (in `backend/`):
  `./mvnw test -Dtest=Wave3CatalogExportTest -Darcclash.wave3.write=true`.
- Duel Lab scenarios: `backend/src/test/resources/content/wave3-duel-lab-scenarios.json`, sheet written by
  `./mvnw test -Dtest=Wave3DuelLabScenariosTest -Darcclash.wave3.write=true`.
- Simulation: `Wave3Simulation` (opt-in) and the committed reports in [simulation/](simulation/).
