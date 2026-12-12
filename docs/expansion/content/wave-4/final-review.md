# Wave 4 content review (2026-12-12)

> Review of the development pack `dev-e5-wave4` against the approved expansion specification v1.0,
> the roadmap, the partnership map and the conventions of Waves 1 to 3 (specification 19, step 7).
> **Provisional proposal, not approved.** Balance is not the goal: comprehensive balancing is E10,
> and the current CPU strategies cannot judge it.

## Result

The pack is the first **complete expansion collection**: `ContentValidator.validateComplete`
accepts it without errors (Wave 3 reported only `CHAIN_COUNT`). It meets every approved rule this
review checks. Eight decisions are open for the owner (below); the approved content is unchanged
apart from the reviewed retained event Wind Festival (decision W4-2).

## Review checklist

| Area | Result | Evidence |
|---|---|---|
| **Counts** | 12 factions, 180 characters, 24 universal and 36 faction magic, 36 events (8 universal stat, 12 faction, 10 special mechanic, 6 high-risk), 36 tiers, 24 partnerships (48 entries), 12 same-faction pairs, 48 directed pairs, 24 chains: 420 logical definitions, 168 synergy source definitions | `Wave4PackTest`, [catalog](catalog.md) |
| **Twenty magic categories** (8.4) | all covered; the new universal cards fill the five that were missing (ability amplification, synergy amplification, stance manipulation, counter enhancement, event suppression) | `Wave4PackTest`, [category coverage](magic-category-coverage.md) |
| **One faction event per faction** | met: exactly one event favours each of the twelve factions, each worth about three stat points to its own fighters | `Wave4PackTest`, [events](events.md) |
| **Tactical alternatives, no strictly stronger card** | met: every new universal card differs in shape, condition, trade-off or answer from the +3 anchors; none is an anchor with a larger number; Siphon received a cost in I1 because it measured above the anchors with every bot | [universal magic](universal-magic.md), [findings](simulation-findings.md) |
| **Retained universal cards** | all 8 reviewed and kept with identical names and rules text | `Wave4PackTest`, `Wave4DeckBuilderTest` (every earlier deck's magic reads the same in Wave 4) |
| **Retained events** | Blood Moon, Heavy Fog, Knight's Kingdom and Chaotic Battlefield unchanged; Wind Festival changed (W4-2) | `Wave4PackTest` |
| **Faction magic, characters, tiers, partnerships, pairs, 22 earlier chains** | unchanged, compared definition by definition with `dev-e5-wave3` | `Wave4PackTest` |
| **Event rules** (one duel; random first event; loser chooses one of two distinct eligible events; the previous event never offered again; public rules and chances; server draws after commitment, recorded, never rerolled; symmetric suppression; reversal for its own duel; not in decks) | met; no rule code changed: the offer is `QuickDuelRulesV3.eventOffer`, the draws are `RandomOutcome` steps; 4000 offers over the 36 events reach every event and never repeat the previous one | `Wave4InteractionTest` |
| **Published chances** | event rules text states the chance of each random outcome ("each 1 in 3"); card texts in the player's voice unchanged | `Wave4PackTest`, `RulesTextTest`, `wave4.spec.ts` |
| **Chains** (replacement, strength, partnership map) | met: Holy Crusade replaces Lance of the Wyrm (Knight → Dragon), Ghost in the Machine replaces Reanimated Parts (Undead → Mech); both stronger than the pair they replace, along approved partnerships; no `CHAIN_NOT_STRONGER`, no `CHAIN_REPEATS_PAIR` | `ContentValidator`, `Wave4InteractionTest` |
| **Deck builder** | all 240 cards, universal and faction magic filters, category, synergy analysis (both new chains), import/export, **Copy to…** from every earlier wave with the magic-change notice | `Wave4DeckBuilderTest`, `Decks.test.tsx`, `wave4.spec.ts` |
| **Ready deck** | *Crusade Arsenal* is legal (21 characters, 8 magic, no duplicates) and uses eight new universal cards | `Wave4DeckBuilderTest`, [decks](decks.md) |
| **Historical content** | no file of the earlier packs, the comparison packs, the frozen baseline, the golden files, the snapshot fixtures or the migrations changed on this branch | branch diff |
| **Generated rules text** | read against the data for all 16 new cards, 31 new events and 2 chains | [catalog](catalog.md) |

## The eight decisions

| # | Decision | Proposal | Alternatives |
|---|---|---|---|
| **W4-1** | The 8 retained universal cards | **Keep all unchanged.** Mirror Curse (decisive 15.7–18.4%, win 35–45%) and Spell Shield (decisive 1.4–10.5%) measure weakest, as in Wave 3, but both are answers the bots cannot aim; changing them would change an existing deck's behaviour (the copy notice would list them) | Spell Shield also protects from events or two effects; Mirror Curse also cancels the opposing counter bonus (each a new identity, so not proposed) |
| **W4-2** | Wind Festival (retained event) | **Ninja SPD +1 → +3**, the budget of Knight's Kingdom and every new faction event; favoured Ninja 69–79% afterwards, within the range of the others | keep +1 (then the Ninja event is a third of every other faction event) |
| **W4-3** | Titan's Forge (each fighter ATK ×2) | **Keep.** It is public before commitment, symmetric, and the duels under it are ordinary (higher total wins 58% / 50% / 54%), but it lifts the highest Duel Power from 72 to 94: an event resolves after synergies, so tier and chain ATK is doubled too | ATK ×1.5 (rounded down); or "the highest printed stat ×2" |
| **W4-4** | Simultaneous suppression applied to events (spec 7.4 rule 3) | **Confirm as the consistent reading** (no rule change): Sky Tyrant suppresses Silent Sanctum, yet the event's own magic suppression still acts, so magic stays refused at submission (Q-25); Silencing Seal on Sky Tyrant leaves the event cancelled; Null Field and Sky Tyrant suppress each other | special-case events that cancel suppression (a rule change, not proposed) |
| **W4-5** | Deliberate loss and comeback events | **No change:** choosing the event is worth less than the lost duel (the chooser wins 47–49%; the duel-1 winner still wins 68–71% of sets, as in Wave 3). Underdog's Arena (chooser 56–61%) and Second Wind are deliberate comeback tools; neither can be reached without being behind | limit Underdog's Arena to a two-duel deficit |
| **W4-6** | The two last chains | **Holy Crusade** (Celestial → Knight → Dragon, DEF +2 ATK +1) and **Ghost in the Machine** (Spirit → Undead → Mech, SPD +2 DEF +1): Celestial and Spirit had the fewest chains, both are three-faction chains (the rarest form) | any other pair of approved three-faction paths |
| **W4-7** | Refinement I1 | Siphon gains own DEF −1; Awakening +2 → +3; Infernal Eclipse ATK +3 → ATK +2 SPD +1; Heaven's Gate DEF +1 → +2; Mountain Pass and Meteor Shower tagged `weather` | the first proposal (archived report) |
| **W4-8** | Ready deck | *Crusade Arsenal* (7 Knight, 7 Celestial, 7 Dragon; Dual Momentum, Winter's Grasp, Battle Hymn, Provoke, Eye of Calm, Siphon, Second Wind, Rebound) | a deck built on another new chain |

## Rules interactions reviewed

Each line is pinned by `Wave4InteractionTest` (18 tests) or a Duel Lab scenario.

| Interaction | Behaviour |
|---|---|
| **Suppression and immunity** | Silent Sanctum refuses magic at submission (`MAGIC_SUPPRESSED_BY_EVENT`, nothing consumed), even for a Sky Tyrant, whose suppression of the event acts at the same moment (W4-4). Null Field suppresses both abilities; Awakening then amplifies nothing. Severed Bonds suppresses every synergy; Battle Hymn then amplifies nothing. A source suppressed by two sources is suppressed once. |
| **Event cancellation and removal** | Sky Tyrant cancels the event for both fighters, including Inverted Realm's reversal; Eye of Calm removes the event's effects from its own fighter only and keeps duel-wide rules; under a random event no draw counts for its fighter. |
| **Purification, protection and redirection** | Heaven's Gate shields Celestial fighters only. Rebound turns a power curse (Hex of Weakness) back; protection comes first, so Sacred Ground's shield stops the curse before Rebound can turn it. |
| **Amplification** | Awakening adds +3 to each beneficial amount of the own ability; Silencing Seal on the same fighter leaves nothing to amplify. Battle Hymn amplifies Holy Crusade's amounts. |
| **Multiplication and conversion** | A stat is multiplied once per fighter: under Titan's Forge the event doubles ATK first, so Berserker Draught's ×1.5 has no effect and its DEF −2 is a pure cost (logged as without effect). Reckless Charge and Quicksand convert in the fixed order. |
| **Stance and counter** | Provoke cannot move a stance-locked fighter. Fateful Clash and War Horn stack to a counter bonus of 10; Even Ground cancels every counter bonus, War Horn's included. Inverted Realm reverses the cycle for its own duel only. |
| **Random determinism** | Each random event draws once per fighter after both commitments; the `RandomOutcome` step records source, side, bound and value; the same seed replays identically; seeds 1–40 reach every outcome. |
| **Magic consumption** | Magic refused at submission (Silent Sanctum) stays unused. Magic that reaches the duel and is suppressed there is consumed and logged (`SuppressedMagicConsumed`), for both sides alike. |
| **Comeback conditions** | Second Wind's bonus and Underdog's Arena reward only the side whose previous duel was lost or that is behind. |

## E7 and E10 review backlog: Wave 4 additions (proposed)

Recorded, not acted on. The complete earlier backlog stays in force unchanged
([Wave 3](../wave-3/final-review.md#e7-and-e10-review-backlog-wave-3-additions-owner-2026-12-12),
[Wave 2](../wave-2/final-review.md#e7-and-e10-review-backlog-owner-2026-12-12),
[Wave 1](../wave-1/final-review.md#remaining-balance-concerns-for-later-milestones)).

| # | Concern | Measure (refined run) | Where it belongs |
|---|---|---|---|
| B4-1 | **Extreme stacking** | highest Duel Power 94 (Wave 3: 72), highest counter bonus 12 (Wave 3: 10); Titan's Forge with ATK tiers and chains; Fateful Clash with counter sources | E10, human play (W4-3) |
| B4-2 | **Dilution of approved event-conditioned abilities** | with 36 events: Storm Shuriken acted 4.1% (Wave 3: 34.3%), Grail Seeker 6.6% (36.9%), Ley Walker 4.1% (45.7%); Ancient Dragon 39.3% duel win (54.4%), its reward needs a universal stat event | E10 (approved characters are not changed in Wave 4) |
| B4-3 | **Answer cards the CPU cannot aim** | Silencing Seal decisive 6.5–11.4%, Eye of Calm 6.6–15.0%, Rebound 5.5–16.1%, Awakening 9.9–12.1%, Spell Shield 1.4–10.5% | E7 (CPU that reads the opposing ability and the event) |
| B4-4 | **Event choice by humans** | the bots choose events by heuristic; humans may value choosing more, which is where a deliberate-loss incentive would show | human play, E7 |
| B4-5 | **Infernal Eclipse** | favoured Demon 75–93% (n = 27–60) before and after I1 | human play, E10 |
| B4-6 | **Reckless Charge variance** | most decisive new card (24.8–30.3%) with a 40–45% win rate | human play |

## Rules text

All new rules texts are generated by `RulesText` from the data; the only generator change is the
chance clause in the event voice ("one at random (each 1 in 3) of: …", "a random stance (each 1 in
2)"). The player's voice, and so every approved card text, is unchanged; the synthetic rules-text
fixture and one Duel Lab fixture were updated for the new event wording.

## Preservation

- Database (Docker volume `arcclash_postgres_data`, before this review's verification runs): 493
  matches (49 development); ruleset documents `dev-e4-lab` `8c2bb977b754…`, `dev-e5-wave1`
  `4ea886fb9fbf…` and `0605e7ba1dd1…`, `dev-e5-wave2` `c47a7e5c4843…`, `dev-e5-wave3`
  `a50c36a1b4cf…`, all unchanged. After the verification runs: 520 matches (56 development; only
  new test matches added), the same five documents unchanged plus `dev-e5-wave4` `fd2e747e0752…`.
- Branches (the 14 earlier ones and this one), `stash@{0}` and the volume are intact; the Docker
  stack was rebuilt with `docker compose --profile app up --build -d` and keeps running.
- `prototype-2` stays `StarterContent.FOR_NEW_MATCHES`; `expansion-1` is not created.

## Verification (2026-12-12)

| Check | Result |
|---|---|
| `./mvnw verify` (unit and PostgreSQL integration tests) | BUILD SUCCESS, 1323 tests, 0 failures, 0 errors; coverage 96.6% of instructions, 89.4% of branches |
| Frontend `format:check`, `lint`, `typecheck`, `npm test`, `build` | all pass; 254 unit tests in 37 files |
| Playwright `preview` | 12 passed |
| Playwright `fullstack` (rebuilt Docker backend, development content enabled) | 37 passed: 36 in the full run; the Wave 4 draw-message test failed there on its own regex (the log names the source as "Wild Surge (battlefield event)") and passed after the fix (all 4 Wave 4 specs) |
