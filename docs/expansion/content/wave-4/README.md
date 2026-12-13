# E5 Content Wave 4 (universal magic, events, the last chains)

> **Approved development content (owner, 2026-12-12)**, together with the complete collection,
> subject to future comprehensive balancing (E7, E10) with the complete collection and improved CPU
> strategies; the eight decisions W4-1 to W4-8 are recorded in the [final review](final-review.md).
> All 420 gameplay definitions of the expansion are implemented. It exists only as the local
> development pack `dev-e5-wave4`: nothing is published, `expansion-1` does not exist (publishing it
> is a separate decision), `prototype-2` stays the default for new matches, and the approved packs
> `dev-e5-wave1`, `dev-e5-wave2`, `dev-e5-wave3` and the Wave 1 comparison packs stay exactly as they
> were and remain playable.

## What the wave contains

`dev-e5-wave4` is the **complete expansion collection**: the approved Waves 1 to 3 copied unchanged
(`Wave4PackTest` compares every definition of `dev-e5-wave3` with its copy, in the same order; the
only intended difference is Wind Festival, a retained event this wave reviews) plus the Wave 4
content of the roadmap.

| Part | Wave 4 adds | Pack total | Where |
|---|---|---|---|
| Universal magic | 16 new cards; the 8 retained ones reviewed and **kept unchanged** | 24 | [universal magic](universal-magic.md) |
| Faction magic | none (unchanged) | 36 | [Wave 1](../wave-1/catalog.md), [2](../wave-2/catalog.md), [3](../wave-3/catalog.md) catalogs |
| Magic categories | the five missing categories filled (ability amplification, synergy amplification, stance manipulation, counter enhancement, event suppression) | all **20** of specification 8.4 | [category coverage](magic-category-coverage.md) |
| Battlefield events | 31 new; the 5 retained ones reviewed, **Wind Festival changed** (Ninja SPD +1 → +3) | 36: 8 universal stat, 12 faction (one per faction), 10 special mechanic, 6 high-risk | [events](events.md) |
| Three-fighter chains | **Holy Crusade** (Celestial → Knight → Dragon) and **Ghost in the Machine** (Spirit → Undead → Mech) | **24** (complete) | [chains](chains.md) |
| Characters, tiers, partnerships, pairs | none (unchanged) | 180, 36, 24 (48 entries), 12 + 48 | earlier catalogs |
| Decks | the ready deck *Crusade Arsenal* (7 Knight, 7 Celestial, 7 Dragon; eight new universal cards; Holy Crusade available) | | [decks](decks.md) |

**Counts:** 12 factions, 180 characters, 60 magic cards (24 universal, 36 faction), 36 events, 36
tiers, 24 partnerships, 12 same-faction pairs, 48 directed pairs and 24 chains: **420 logical
definitions**; the 144 logical synergies are **168 source definitions** (each partnership has one
entry per side). `ContentValidator.validateComplete` accepts the pack without errors: it is the
first complete expansion collection.

Generated sheets (from the pack and [`design-notes.json`](design-notes.json); regenerate, never edit
by hand): [catalog](catalog.md), [universal magic](universal-magic.md), [events](events.md),
[chains](chains.md), [category coverage](magic-category-coverage.md), [decks](decks.md) and the
[Duel Lab scenarios](duel-lab-scenarios.md).

Reviewing: [final review](final-review.md) (checklist, the eight approved decisions, the final
targeted review with the suppression checks and measured versus constructed Duel Power, E7/E10
backlog additions), [simulation findings](simulation-findings.md) (with the refinement made
during the wave) and the [playtesting guide](playtesting.md).

## Design rules followed

- **Universal magic as tactical alternatives, not upgrades.** The 8 retained cards are the anchor
  (one stat ±3, or a protection or swap). Every new card is either a different *shape* at the same
  budget (Dual Momentum: ATK +2, SPD +2, DEF −1; Winter's Grasp: opposing DEF −2, SPD −1; Focus:
  Duel Power +3; Hex of Weakness: opposing Duel Power −3), a *conditional* card worth more when its
  condition holds and little otherwise (Second Wind, War Horn, Awakening, Battle Hymn, Equal
  Footing), a *trade-off* (Berserker Draught, Reckless Charge, Siphon after I1), or an *answer* to a
  specific threat (Silencing Seal, Eye of Calm, Rebound, Provoke). No new card is a retained card
  with a larger number.
- **The retained cards keep their identities and values** (W4-1). The measured weak cards (Mirror
  Curse, Spell Shield) are revisited in comprehensive balancing, not silently buffed. Because a retained card *could* change in
  a later wave, **Copy to…** now lists any magic card whose name or rules text differs in the target
  pack before and after the copy (none differ between Wave 3 and Wave 4).
- **Faction magic is unchanged**, as are all approved characters, tiers, partnerships, pairs and the
  22 earlier chains.
- **Events** keep every approved rule: one duel each; the first event of a set random; the previous
  loser chooses between two distinct eligible events; the event of the previous duel is never offered
  again (older ones may return); all rules and chances are public before commitment; random outcomes
  are drawn by the server after both commitments, recorded in the duel log and never rerolled; event
  suppression is symmetric; Inverted Realm reverses the counter cycle for its own duel only; events
  are not part of decks.
- **One budget per faction event:** about three stat points to the faction's own fighters, shaped to
  the faction's identity (Heaven's Gate: a purification charge and DEF; Ley Line Convergence: ATK and
  power with own magic). This is why Wind Festival moves from SPD +1 to +3 in Wave 4 (W4-2); the historical packs keep +1.
- **High-risk events create decisions** rather than coin flips: their chances are printed ("each 1 in
  3") so a player can choose a balanced fighter, a stance that avoids the risky stat, or an answer
  (Eye of Calm, Sky Tyrant, Temple Keeper).
- **The two last chains** go to the factions with the fewest chains (Celestial and Spirit had two
  each, their own included); both are three-faction chains along approved partnerships and replace
  the pair of their last two factions (Lance of the Wyrm, Reanimated Parts) with a stronger effect.

## Interface

- **Rules text** states the chance of each random event outcome ("one at random (each 1 in 3) of:
  …", "a random stance (each 1 in 2)"); approved cards in the player's voice are unchanged.
- The duel log narrates each draw: "*Wild Surge (battlefield event): the server drew 2 of 3 — stat change.*".
- **Copy to…** shows "Changed in *pack*: …" with the old and new text, or "Every magic card of this
  deck works the same in *pack*.", before copying; the original deck is never changed.
- Placeholder artwork as in the earlier waves; no new art.

## Commands

```bash
cd backend
./mvnw test "-Dtest=Wave4*Test"                                         # pack, interactions, deck builder, sheets, Duel Lab
./mvnw test "-Dtest=Wave4CatalogExportTest,Wave4DuelLabScenariosTest" -Darcclash.wave4.write=true   # regenerate the sheets
./mvnw test -Dtest=Wave4Simulation -Dsimulation.wave4.seeds=2000 -Djacoco.skip=true                # → target/simulation/wave4
```

The authoring scripts are not in the repository: the pack is the source of truth.
