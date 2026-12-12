# Wave 3 content review (2026-12-12)

> Review of the development pack `dev-e5-wave3` against the approved expansion specification v1.0,
> the roadmap, the partnership map and the Wave 1 and Wave 2 conventions (specification 19, step 7).
> Balance is not the goal: comprehensive balancing is E10, and the current CPU strategies cannot
> judge it. **Status: provisional proposal awaiting the owner's review**; nothing is approved,
> published or merged.

## Result

The pack meets every approved rule this review checks, with one deliberate gap the owner is asked
to confirm: 22 of the approved 24 chains (decision W3-1). With Wave 3 the collection has all twelve
factions, all 36 tiers, all 24 partnerships (48 entries), all 12 same-faction pairs and all 48
directed cross pairs; `ContentValidator.validateComplete` reports only `CHAIN_COUNT`.

## Review checklist

| Area | Result | Evidence |
|---|---|---|
| **Stat budgets** (5.2: stats 1–10; WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16) | met for all 60: no `STRENGTH_MISMATCH`; each new faction has all four classes (WEAK 4–5, MODERATE 5–6, STRONG 2–4, EXCEPTIONAL 2) | `Wave3PackTest`, [catalog](catalog.md) |
| **Effect complexity** (Q-20: at most two components; checkpoints allowed per effect) | met: 23 new abilities use two components, none more; every effect at an allowed checkpoint (current-stat comparisons at AFTER_STATS with power effects only) | `ContentValidator`, `Wave3PackTest` |
| **Distinct identities** (5.1, specialisations) | met: Celestial protection, purification and comebacks (9 categories); Mech scaling, conversion and opponent-based adjustment (8); Dragon dominance, events, thresholds and trade-offs (6); Spirit stance illusions, redirection, negation and randomness (9) | faction sheets, [category coverage](category-coverage.md) |
| **Category coverage** (≥ 5 per faction; each of 16 categories in ≥ 3 of 12 factions) | met as final targets with all twelve factions | `Wave3PackTest`, [category coverage](category-coverage.md) |
| **No strictly dominated card** | met: every shared stat line differs in ability or condition; close relatives checked (Hope Bearer / Ash Paladin, Radiant Archon / Lich, Yurei / Wraith, Lumen Priestess / Arcane Scholar) | faction sheets |
| **The fifteen remaining partnerships** | met: exactly `PartnershipMap.EXPANSION_1` (Ninja–Spirit, Pirate–Mech, Knight–Celestial, Knight–Dragon, Mage–Spirit, Mage–Mech, Samurai–Dragon, Samurai–Celestial, Demon–Dragon, Undead–Spirit, Undead–Mech, Beast–Dragon, Beast–Celestial, Beast–Mech, Celestial–Spirit); +1 to one stat per side; every faction now has four partners | `Wave3PackTest`, [magic and synergies](magic-and-synergies.md) |
| **Directed pairs** | met: both directions of every new partnership (30), each worth two stat points or the equivalent (Hellfire Breath: opposing DEF −2; Haunted Grave: DEF +1, opposing ATK −1; Ethereal Focus: ATK +1 and own magic +1) | same |
| **Tier progression** (1 / 2 / 3 stat points) | met for all four; Celestial tier III adds one stat-purification charge as its non-stat extra | same |
| **Chain replacement and strength** | met: every chain replaces the pair of its last two factions and is worth more (no `CHAIN_NOT_STRONGER`, no `CHAIN_REPEATS_PAIR`); Iron Dominion (Mech → Beast → Dragon) replaces Primal Roar | `ContentValidator`, `Wave3SynergyAndMagicTest` |
| **Purification** | met: prevents eligible harmful effects before they apply (Q-24 shield variant), never removes resolved effects; kinds filter what is prevented | `Wave3PackTest`, Duel Lab C1, C2, S2 |
| **Redirection, protection and suppression order** | met: protection is applied before redirection (7.6); a redirected curse can be stopped by the new target's purification; suppression is logged with its source | `Wave3PackTest`, Duel Lab S1, S2, S4, S5 |
| **No falsified information** | met: Spirit illusions change the *opposing* fighter's stance at resolution by a logged server random outcome; no card hides or alters revealed choices | `Wave3PackTest`, Duel Lab S3 |
| **Battle history only** | met: comeback, upgrade and order conditions read the current set's resolved duels; nothing persists between duels | content audit |
| **Stacking** | no stacking beyond the earlier range: highest Duel Power in any Wave 3 run 72 (Wave 2 runs 68, the approved Lionheart / Woolly Mammoth reach 78 in the Duel Lab); one new amplifier (Choir Herald) refined twice | [simulation findings](simulation-findings.md) |
| **Generated rules text** | accurate for all 60 abilities, 12 magic cards and 82 synergy entries (each read against its data) | [catalog](catalog.md) |
| **Intended counter-play** | present for all 60 new characters; `Wave3CatalogExportTest` fails if one is missing | faction sheets |
| **Exact preservation of Wave 1 and Wave 2** | met: every earlier definition in `dev-e5-wave3` equals `dev-e5-wave2`; no file of `dev-e5-wave1`, `dev-e5-wave2`, the comparison packs, the frozen baseline, the golden files, the snapshot fixtures or the migrations changed on this branch | `Wave3PackTest`, branch diff |
| **Earlier decks into Wave 3** | met: every documented Wave 1 and Wave 2 deck is valid in Wave 3 with the same partnerships; **Copy to…** never changes the original | `Wave3DeckBuilderTest`, `wave3.spec.ts` |
| **Historical matches and rulesets** | met: 442 matches stored (404 standard, 38 development; 418 at the Wave 2 review, only new test matches added since), the four stored ruleset documents unchanged (`dev-e4-lab`, both `dev-e5-wave1` contents, `dev-e5-wave2` `c47a7e5c4843…`) | database check |

## Decisions for the owner

| # | Decision | Recommendation | Evidence |
|---|---|---|---|
| **W3-1** | **Chains: 22 now, 2 left for wave 4**, or all 24 in Wave 3 | 22 now: the roadmap gives wave 4 "the remaining chains (24 in all)", and two open slots let wave 4 attach chains to its new events and universal magic; every faction is already in at least two chains | `validateComplete` reports only `CHAIN_COUNT` |
| **W3-2** | **Purification as kind-filtered protection**: Halo Guard (stat only), Mercy Cleric (stat and power, two charges), Purify (stat, power, transformation, two charges), Heavenly Host III (stat, one charge) | approve: it follows Q-24 (purification is a shield variant) and keeps purification from being a universal immunity | Duel Lab C1, C2, S2 |
| **W3-3** | **Event cancellation**: Sky Tyrant suppresses the public event for the whole duel (both fighters); Temple Keeper removes the event's effects from its own fighter only | approve both as Dragon battlefield dominance and Celestial sanctuary; the event stays publicly shown, the cancellation is revealed with the fighter | Duel Lab C4, D1 |
| **W3-4** | **Redirection in content** for the first time (Mist Maiden, Mirror Spirit, Wind Kami, Spirit Sovereign, Phantom Ward) | approve: the engine rule (7.6) is approved and tested since E2; the cards keep one or two charges | Duel Lab S1, S2, S5 |
| **W3-5** | **Duel Power above +4**: Dawn Valkyrie +5 (only while behind) and Dragon Emperor +5 (only against lower printed ATK, on a 16-point body) | approve under the W2-1 guidance (conditions and stat budget justify it) | [findings](simulation-findings.md): 42.6% / 57.7% random |
| **W3-6** | **Choir Herald** keeps its synergy amplification as a STRONG 6 / 6 / 6 | approve, or replace the ability if the owner prefers no synergy amplifier before E10 | refined twice: 77.6% → 43.8% random, 66.5% → 59.1% synergy |
| **W3-7** | ***Final Banners*** as the pack's ready-made deck (the CPU's deck until E7) | approve | [decks](decks.md) |

## Additions to the E7 and E10 backlog

The Wave 2 backlog is kept unchanged. Wave 3 adds, for E7 (CPU) and E10 (balance), without any change
now:

- **CPU:** hold interception (redirect, purification, negation) for an expected opposing curse or
  ability; answer predictable stance users (Will-o'-Wisp, Moon Hare) and stance illusions; plan
  battle orders (Dream Walker, Signal Relay, the two- and three-faction chains).
- **Balance:** the disruption cards whose measured value depends on the opponent's choice (Sanctum
  Guardian, Sky Tyrant, Grand Illusionist, Wind Kami, Nine-Tailed Fox, Mind Fog); Fox Spirit under
  random play; Mech as a faction (46.5–50.2%); five-of-one rosters (the R3 question); event-based
  abilities once wave 4's 31 events exist.

## Rules text

No readability problems found. "Will-o'-Wisp" keeps its apostrophe in names and ids are ASCII
(`spirit_will_o_wisp`).
