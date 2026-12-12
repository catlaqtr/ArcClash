# Wave 3 content review (2026-12-12)

> Review of the development pack `dev-e5-wave3` against the approved expansion specification v1.0,
> the roadmap, the partnership map and the Wave 1 and Wave 2 conventions (specification 19, step 7).
> Balance is not the goal: comprehensive balancing is E10, and the current CPU strategies cannot
> judge it.

## Approval (owner, 2026-12-12)

The owner approved **Wave 3 as development content**, subject to future comprehensive balancing,
and all seven decisions below:

- **W3-1:** keep 22 chains now. The final two are added in wave 4, chosen for faction coverage and
  strategic diversity.
- **W3-2:** purification limited to specific eligible effect types. Purification prevents harmful
  effects; it never retroactively removes resolved effects.
- **W3-3:** Sky Tyrant cancels the event's effects for both fighters; Temple Keeper removes the
  event's effects from its own fighter only. The approved event suppression rules stay: the active
  event keeps its identity, and fighter-specific and duel-wide effects stay distinct.
- **W3-4:** redirection, with protection priority, the original effect's provenance, the new
  target's protection eligibility and at most one redirection per effect.
- **W3-5:** Dawn Valkyrie's and Dragon Emperor's conditional +5 Duel Power.
- **W3-6:** Choir Herald at 6 / 6 / 6, STRONG, with its synergy amplification.
- **W3-7:** *Final Banners* as the ready-made Wave 3 development deck.

No balance change follows the approval. The content is unchanged from the reviewed pack (content
hash `a50c36a1b4cf…`); nothing is published, `expansion-1` is not created and `prototype-2` stays
the default for new matches.

## Result

The pack meets every approved rule this review checks, with one deliberate gap the owner confirmed
(W3-1): 22 of the approved 24 chains. With Wave 3 the collection has all twelve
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
| **Historical matches and rulesets** | met: 468 matches stored at the final targeted review (424 standard, 44 development; 418 at the Wave 2 review, only new test matches added since), the four earlier ruleset documents unchanged (`dev-e4-lab` `8c2bb977b754…`, `dev-e5-wave1` `0605e7ba1dd1…` and `4ea886fb9fbf…`, `dev-e5-wave2` `c47a7e5c4843…`) and `dev-e5-wave3` `a50c36a1b4cf…` stored as a fifth | database check |

## The seven decisions

| # | Decision | Outcome | Evidence |
|---|---|---|---|
| **W3-1** | Chains: 22 now, 2 left for wave 4, or all 24 in Wave 3 | **Approved: 22 now.** Wave 4 adds the final two, chosen for faction coverage and strategic diversity; no additional partnership restriction on three-faction chains | `validateComplete` reports only `CHAIN_COUNT` |
| **W3-2** | Purification as kind-filtered protection: Halo Guard (stat only), Mercy Cleric (stat and power, two charges), Purify (stat, power, transformation, two charges), Heavenly Host III (stat, one charge) | **Approved.** Purification prevents eligible harmful effects before they apply and never removes a resolved effect | Duel Lab C1, C2, S2; `Wave3InteractionTest` |
| **W3-3** | Event cancellation: Sky Tyrant suppresses the event for the whole duel; Temple Keeper removes the event's effects from its own fighter only | **Approved.** The active event keeps its identity (still shown, logged as suppressed or removed); duel-wide and fighter-specific effects stay distinct | Duel Lab C4, D1; `Wave3InteractionTest` |
| **W3-4** | Redirection in content for the first time (Mist Maiden, Mirror Spirit, Wind Kami, Spirit Sovereign, Phantom Ward) | **Approved**, with protection before redirection, the original source kept on the turned effect, the new target's protection applying, and at most one redirection per effect | Duel Lab S1, S2, S5; `Wave3InteractionTest` |
| **W3-5** | Duel Power above +4: Dawn Valkyrie +5 (only while behind) and Dragon Emperor +5 (only against lower printed ATK) | **Approved** under the W2-1 guidance | [findings](simulation-findings.md): 42.6% / 57.7% random |
| **W3-6** | Choir Herald keeps its synergy amplification as a STRONG 6 / 6 / 6 | **Approved**; its stacking stays on the backlog | refined twice: 77.6% → 43.8% random, 66.5% → 59.1% synergy |
| **W3-7** | *Final Banners* as the pack's ready-made deck (the CPU's deck until E7) | **Approved** | [decks](decks.md) |

## Final targeted review (2026-12-12)

Requested by the owner with the approval. Each item was checked again on the approved pack, by the
tests named and by an independent script over the pack's JSON.

| Check | Result | Evidence |
|---|---|---|
| All 180 characters inside the stat budgets and the two-component limit | met: no stat outside 1–10, every total inside its strength band, no ability with more than two components | `Wave3PackTest`, script |
| All 24 partnerships equal the approved map; four partners per faction | met: the 24 partnerships (48 entries, both sides each) are exactly `PartnershipMap.EXPANSION_1`; every faction has four | `Wave3PackTest`, script |
| All 60 battle-order pairs | met: 12 same-faction pairs and 48 cross pairs, each cross pair between partners and present in both directions, no duplicate | `Wave3PackTest`, script |
| All 22 chains follow the replacement and strength rules | met: each replaces the pair of its last two factions and is stronger (no `CHAIN_NOT_STRONGER`, `CHAIN_REPEATS_PAIR`); Final Hunt replaces no pair (approved W2-5) | `ContentValidator`, `Wave3SynergyAndMagicTest` |
| Purification, redirection, event suppression and amplification together | met: see the interaction tests below | `Wave3InteractionTest` (13 tests) |
| Suppression, protection and magic consumption | met: suppression comes first (a suppressed redirect or shield is never granted), protection before redirection, an effect is redirected at most once, a suppressed magic card is still consumed | `Wave3InteractionTest` |
| The simulation measurement change | correct and not misleading: see below | `V3Collector`, reports |
| Wave 1 and Wave 2 unchanged | met: every earlier definition in `dev-e5-wave3` equals `dev-e5-wave2`; no file of the earlier packs, their documents, the comparison packs, the frozen baseline, the golden files, the snapshot fixtures or the migrations changed on this branch | `Wave3PackTest`, branch diff |
| Twelve distinct identities | met: each faction keeps at least five approved categories with its own specialisation (Celestial 9, Mech 8, Dragon 6, Spirit 9 for the new four); no new character is a copy of another with the same ability and stats at least as high | [category coverage](category-coverage.md), script |

**Interaction tests** (`Wave3InteractionTest`, all with the real engine and real synergies):

- An effect is redirected once only, even when its new target also holds a redirect.
- Protection comes before redirection: a negated curse leaves the redirect unused.
- Suppression comes before both: Spirit Sovereign suppresses Mist Maiden's redirect and turns the
  curse back itself; Spirit Silence suppresses Seraphim before its shield exists.
- Purification never touches event effects; Purify lets a stance change through and prevents its
  stat part.
- Sky Tyrant and Temple Keeper in one duel: the event is suppressed once, Temple Keeper's own DEF +2
  still applies; under Chaotic Battlefield Temple Keeper keeps its stats while the opponent's are
  swapped.
- Choir Herald amplifies nothing that Signal Jammer suppressed, and amplifies Heavenly Host III's
  amounts but not its purification charge.
- A suppressed magic card is consumed (`SUPPRESSED_MAGIC_CONSUMED`).

**The refined cards** (eleven characters and Phantom Ward) were checked for unintended
interactions; none was found:

- Lumen Priestess counts a committed protection or enhancement card even when that card is
  suppressed, as Arcane Scholar does: its condition reads the commitment.
- Colossus Zero's conversion reads the submitted stance, so a later illusion does not undo it.
- Sentry Turret's SPD curse is purified by Halo Guard and turned back by Mist Maiden.
- Nine-Tailed Fox, Sanctum Guardian and Phantom Ward resolve as their refined text.
- Halo Guard, Radiant Archon, Siege Frame, Moon Hare and Grand Illusionist changed only stats or
  conditions already covered by `Wave3PackTest`.

**The measurement change.** `V3Collector.abilityActed` now also counts an effect turned by a
fighter's redirect and event effects removed from its fighter. No Wave 1 or Wave 2 definition has
either effect (checked over both packs), so every earlier card's *acted* figure and every
comparison with the Wave 2 report is unaffected. *Win*, *decisive* and every faction or synergy
figure never used the rule. Of the committed Wave 3 reports, only the first proposal predates the
change, and among its cards only Mist Maiden is undercounted (acted 0.0% there, 23.2% in the final
report); the other redirect cards and Temple Keeper have a second component the old rule already
counted (Mirror Spirit 98.3% in both).

**Defects found:** none in content, engine or tests. The findings now name Mist Maiden as the only
card the old rule undercounted.

## E7 and E10 review backlog: Wave 3 additions (owner, 2026-12-12)

Recorded, not acted on: no further balance iteration at this stage. The complete earlier backlog
remains in force unchanged
([Wave 2](../wave-2/final-review.md#e7-and-e10-review-backlog-owner-2026-12-12),
[Wave 1](../wave-1/final-review.md#remaining-balance-concerns-for-later-milestones)).
Wave 3 adds:

| Concern | Measure (Wave 3 final run) | Where it belongs |
|---|---|---|
| **Spirit stance manipulation and predictable CPU stances** | the bots play the highest printed stat, so illusions meet a known stance: Will-o'-Wisp 57.2% random, 61.5% greedy, 68.6% synergy; Mind Fog decisive 31.6% random, 56.9% synergy; Phantom Dancer 56.5% greedy | E7 (stance choice and prediction), then E10 |
| **Moon Hare** | always played in Speed and never answered with Attack: 78.1% greedy (n = 64), 61.6% synergy, 43.7% random | E7, E10, human play |
| **Underperforming Mech stat conversion** | Mech 46.5–50.2% as a faction; Power Converter 43.0% random, 44.0% synergy; Assimilator 25.0% synergy (n = 52); Gear Scout 47.9% synergy; Adaptive Shift 44.3% side wins | E7 (deliberate stances), E10 |
| **Choir Herald's amplification and stacking** | the one new stacking source: amplifies every own synergy's amounts by 1 (not charges); 43.8% random, 59.1% synergy, decisive 48.5% with the synergy bot | E10; human play with five-Celestial rosters |
| **Purification, suppression and redirection together** | the bots never hold interception: Mist Maiden acted 23.2%, Halo Guard 18.6%, Whispering Shade 9.5%; the order is fixed by 7.6 and tested | E7 (holding answers), E10 |
| **Event-based activation rates** | measured with the five retained events only: Ember Hatchling acted 36.7%, Sky Wyrmling 31.9%, Arena Drake 60.1%; wave 4's 31 events will change them substantially | re-measure after wave 4, then E10 |
| **Same-faction roster dominance** | five-of-one rosters win 76.4% of sets in synergy self-play (Wave 2 78.9%, Wave 1 75.2%) | human play and E10 (the R3 question) |

The roadmap's E7 and E10 entries point to this backlog.

## Rules text

No readability problems found. "Will-o'-Wisp" keeps its apostrophe in names and ids are ASCII
(`spirit_will_o_wisp`).
