# Wave 4 content review (2026-12-12)

> Review of the development pack `dev-e5-wave4` against the approved expansion specification v1.0,
> the roadmap, the partnership map and the conventions of Waves 1 to 3 (specification 19, step 7).
> Balance is not the goal: comprehensive balancing is E10, with the complete collection and improved
> CPU strategies.

## Approval (owner, 2026-12-12)

The owner approved **the complete Wave 4 collection as development content**, subject to
comprehensive balancing, and all eight decisions below:

- **W4-1:** keep all eight retained universal magic cards unchanged; revisit Mirror Curse and Spell
  Shield during comprehensive balancing.
- **W4-2:** Wind Festival changes from Ninja SPD +1 to +3, in Wave 4 only.
- **W4-3:** Titan's Forge stays at ATK ×2; ×1.5 is recorded as a possible alternative for E10.
- **W4-4:** the simultaneous suppression interactions (below) are consistent with specification 7.4,
  Q-10 and Q-25; the approved suppression architecture is not changed.
- **W4-5:** the preliminary simulation findings on deliberate-loss incentives are accepted, without
  treating them as definitive proof that no exploit exists.
- **W4-6:** Holy Crusade and Ghost in the Machine are the final two chains.
- **W4-7:** all refinements of iteration I1.
- **W4-8:** *Crusade Arsenal* is the ready-made development deck.

No gameplay or balance value changes after the approval: `dev-e5-wave4` keeps content hash
`fd2e747e0752…`. Only the pack's label and description, the generated sheets' banners and two
design notes (corrected in the final targeted review) changed. **All 420 gameplay definitions of the
expansion are implemented and approved as development content.** Nothing is published;
`expansion-1` is not created and `prototype-2` stays the default for new matches.

## Result

The pack is the first **complete expansion collection**: `ContentValidator.validateComplete`
accepts it without errors (Wave 3 reported only `CHAIN_COUNT`). It meets every approved rule this
review checks. Within the cumulative pack the approved Wind Festival adjustment (W4-2) is the one
intentional exception to unchanged earlier content; the historical packs themselves are unchanged.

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

| # | Decision | Outcome | Evidence |
|---|---|---|---|
| **W4-1** | The 8 retained universal cards | **Approved: all unchanged.** Mirror Curse (decisive 15.7–18.4%, win 35–45%) and Spell Shield (decisive 1.4–10.5%) measure weakest, as in Wave 3; revisited in comprehensive balancing | `Wave4PackTest`, [findings](simulation-findings.md) |
| **W4-2** | Wind Festival (retained event) | **Approved: Ninja SPD +1 → +3, in Wave 4 only** (`dev-e5-wave1` to `dev-e5-wave3` keep +1); favoured Ninja 69–79% afterwards, within the range of the other faction events | `Wave4PackTest` |
| **W4-3** | Titan's Forge (each fighter ATK ×2) | **Approved: ×2.** Public, symmetric; duels under it are ordinary (higher total wins 58% / 50% / 54%), but every measured winner's Duel Power above 72 happened under it (highest 94). ×1.5 is the recorded E10 alternative | per-event maxima in the [reports](simulation/report-2000-seeds.md), `Wave4InteractionTest` |
| **W4-4** | Simultaneous suppression applied to events | **Approved as consistent with 7.4, Q-10 and Q-25**, architecture unchanged; each point pinned by `Wave4SuppressionTest` (below) | `Wave4SuppressionTest`, `wave4.spec.ts` |
| **W4-5** | Deliberate loss | **Accepted as preliminary evidence, not proof:** the chooser wins 47–49%; the duel-1 winner still wins 68–71% of sets, as in Wave 3 | [findings](simulation-findings.md) |
| **W4-6** | The two last chains | **Approved:** Holy Crusade (Celestial → Knight → Dragon, DEF +2 ATK +1) and Ghost in the Machine (Spirit → Undead → Mech, SPD +2 DEF +1) | `Wave4PackTest`, `Wave4InteractionTest` |
| **W4-7** | Refinement I1 | **Approved:** Siphon gains own DEF −1; Awakening +2 → +3; Infernal Eclipse ATK +3 → ATK +2 SPD +1; Heaven's Gate DEF +1 → +2; Mountain Pass and Meteor Shower tagged `weather` | [findings](simulation-findings.md) |
| **W4-8** | Ready deck | **Approved:** *Crusade Arsenal* | `Wave4DeckBuilderTest` |

## Final targeted review (2026-12-12)

### Counts and coverage

Confirmed from the pack and pinned by `Wave4PackTest`: 180 characters, each with exactly one
automatic ability (180 abilities); 12 factions with 15 characters each; 24 universal and 36 faction
magic cards; 36 events in the approved 8 / 12 / 10 / 6 distribution; 36 roster tiers; 24 reciprocal
partnerships (48 source definitions, one per side); 12 same-faction and 48 directed cross-faction
battle-order pairs; 24 chains: **420 logical gameplay definitions** and **168 synergy source
definitions**. All **sixteen ability categories** (anti-counter, battle-order, battlefield-event-based,
counter-based, magic-amplification, magic-negation, opponent-based, passive, previous-defeat,
previous-victory, roster-based, score-based, stance-based, stance-manipulation, stat-based,
stat-manipulation) and all **twenty magic categories** are covered.

**Chains:** every faction takes part in at least three of the 24 chains (Ninja 5; Beast, Knight,
Mage, Pirate, Undead 4; Celestial, Demon, Dragon, Mech, Samurai, Spirit 3); 12 are same-faction, 5
two-faction and 7 three-faction. Every chain replaces the pair of its last two factions and is
stronger than it (`ContentValidator`: no `CHAIN_NOT_STRONGER` or `CHAIN_REPEATS_PAIR`). Both new
chains follow the approved partnership map at each step (Celestial–Knight, Knight–Dragon;
Spirit–Undead, Undead–Mech). Three earlier approved chains include a step between non-partners
(Arcane Ambush: Mage → Ninja; Silent Vanguard: Ninja → Knight; Final Hunt: Undead → Beast → Samurai),
which W3-1 allows: three-faction chains carry no additional partnership restriction.

### Simultaneous suppression (W4-4)

Each point the owner listed is a test in `Wave4SuppressionTest`, on the real pack:

| Point | Result |
|---|---|
| Silent Sanctum stays effective when Sky Tyrant suppresses the event | confirmed: the event is suppressed by Sky Tyrant, both magic cards by the event; Flame Blade is refused at submission for Sky Tyrant (Q-25) |
| Silencing Seal suppresses Sky Tyrant's other effects but not its simultaneous event suppression | confirmed: no ATK +2, and Blood Moon stays cancelled for both fighters |
| Null Field and Sky Tyrant suppress each other | confirmed |
| One simultaneous pass | confirmed: every suppression activates before any target is suppressed, all before any other effect; a source hit twice is suppressed once and the log names both suppressors. Event clauses are evaluated per fighter, so Null Field logs one activation per side |
| Suppressed sources contribute no other effects | confirmed: suppressed Eye of Calm gives no DEF +1, suppressed Counterspell no ATK +1, suppressed Sky Tyrant no ATK +2 and no Titan's Forge doubling. A suppressed source's own suppression still acts (rule 3): suppressed Counterspell still suppresses the opposing Eye of Calm |
| Suppressed, legally committed magic is consumed | confirmed: Flame Blade suppressed by Null Weaver is used up (`SuppressedMagicConsumed`); its submission was legal because an opposing ability is private |
| Certain suppression is refused without consumption | confirmed for all 60 magic cards under all 36 events: refused (`MAGIC_SUPPRESSED_BY_EVENT`, "Nothing was used.") exactly under Silent Sanctum, never under another event |
| Unsuppressible sources and bypass conditions | confirmed: a test-only unsuppressible copy of Flame Blade is never refused, logged as *suppression ignored* and keeps its ATK +3 (no Wave 4 source is unsuppressible); Whispering Shade suppresses an opposing curse but not Flame Blade; a conditional event suppression is certain only when the player's own fighter decides it, never when it depends on the opponent |
| The active event keeps its identity | confirmed: with Blood Moon cancelled by Sky Tyrant, Grail Seeker's "the event is Blood Moon" still holds (ATK +2); Ember Hatchling still sees Hailstorm as a universal stat event while Hailstorm's DEF −2 is gone |

**Player-facing explanations:** the duel log narrates every step ("*Null Field (battlefield event) is
suppressed by …: it has no effect this duel.*", "*… cannot be suppressed: … has no effect on it.*",
"*… was suppressed in combat and is still used up for …*"), checked in the browser by
`wave4.spec.ts`; the duel screen disables a certainly suppressed magic card with "*Silent Sanctum
would suppress Flame Blade with this fighter and stance.*", and the API returns the client-safe
"*The active battlefield event would suppress this magic card with your chosen fighter and stance.
Nothing was used.*" (shown by the Duel Lab, checked by `wave4.spec.ts`).

### Interactions

| Interaction | Behaviour (pinned by `Wave4InteractionTest` unless named) |
|---|---|
| **Titan's Forge with multiplication, conversion, amplification and stealing** | Phase order 7.2: additions first, then single-fighter transformations in source order (the event before magic), then stealing. Berserker Draught's ×1.5 has no effect after the event's ×2 (a stat is multiplied once; its DEF −2 stays a cost). Reckless Charge converts after the doubling (Iron Guard: ATK 5 × 2 = 10, plus DEF 10 → ATK 20, DEF 0). Siphon steals after the doubling (12 against 14; its DEF −1 is not doubled). Awakening's amplified +5 is an addition and therefore doubled. |
| **Event suppression with ability and magic suppression** | see W4-4 above (`Wave4SuppressionTest`). |
| **Random outcomes** | each random event draws once per fighter after both commitments; the `RandomOutcome` step records source, side, bound and value; the same seed replays identically; seeds 1–40 reach every outcome; the published chances ("each 1 in 3") match the bounds. |
| **Event cancellation and counter-cycle reversal** | Sky Tyrant cancels the event for both fighters, including Inverted Realm's reversal; Eye of Calm removes the event's effects from its own fighter only and keeps duel-wide rules such as the reversal; under a random event no draw counts for its fighter. |
| **Purification, protection and redirection** | Heaven's Gate shields Celestial fighters only. Rebound turns a power curse (Hex of Weakness) back; protection comes first, so Sacred Ground's shield negates the curse before Rebound can turn it. |
| **Amplification** | Awakening adds +3 to each beneficial amount of the own ability; Silencing Seal on the same fighter leaves nothing to amplify. Battle Hymn amplifies Holy Crusade's amounts; under Severed Bonds it amplifies nothing. |
| **Stance and counter** | Provoke cannot move a stance-locked fighter. Fateful Clash and War Horn stack to a counter bonus of 10; Even Ground cancels every counter bonus, War Horn's included. |
| **Copying earlier decks** | every documented Wave 1 to 3 deck is valid in Wave 4 with identical magic names and texts; **Copy to…** says so before copying and never changes the original (`Wave4DeckBuilderTest`, `Decks.test.tsx`, `wave4.spec.ts`). |
| **Event-based activation after the expanded pool** | measured per character in the [findings](simulation-findings.md#event-conditioned-abilities-of-approved-characters-dilution-not-changed): conditions naming one or two events now rarely hold (Storm Shuriken 4.1%, Grail Seeker 6.6%, Ley Walker 4.1%); tag and category conditions hold more often. Backlog. |

### Measured, constructed and theoretical Duel Power

These are three different things and are reported separately:

- **Measured** (2000-seed simulations, all six pairings): the highest winner's Duel Power is **94**,
  and it occurred under **Titan's Forge**. The report now records the maximum per event. The six
  highest pairing maxima (94, 90, 82, 80, 79, 76) all occurred under Titan's Forge; under every other
  event the highest is 72 (War Drums), the same as Wave 3's measured maximum (72, under Knight's
  Kingdom and Blood Moon). The highest measured counter bonus is 12 (Wave 3: 10).
- **Constructed** (engine-verified examples, not proven maximums): a search over every character with
  a five-of-its-faction roster, two earlier own-faction duels and every legal magic card, against a
  countered Iron Guard, found **105** under Titan's Forge (Sabertooth with Pack Call: ATK 22 doubled to
  44) and **78** without it (Woolly Mammoth under Blood Moon, as in Wave 3). A Samurai stack reaches a
  counter bonus of **16** under Fateful Clash (base 4, Fateful Clash 4, Blossom Duelist, War Horn, tier
  III and Thousand Cuts 2 each). All three are pinned by `Wave4InteractionTest`.
- **Theoretical maximums** are **not established**: the search does not vary the opponent, mixed
  rosters or every history, so higher values may exist. The events sheet's earlier "+14" for the
  Samurai counter stack understated the constructed 16 and was corrected.

### Fixes made in the final targeted review

- Design notes: the Fateful Clash note now gives the engine-verified 16 (it said +14) and the
  measured 12; the Titan's Forge note states the measured 94 and the constructed 105 instead of
  "40+"; the Mirror Curse and Spell Shield notes record W4-1.
- The proposal's attribution of the 94 to Titan's Forge (in the simulation findings and this review)
  was reasoned from the resolution order, not measured. The simulation now records the highest
  winner's Duel Power per event, and the attribution rests on that measurement. The findings no
  longer attribute the measured counter bonus of 12 to Fateful Clash, because no per-event
  measurement supports it.
- The events and universal magic sheets (generated from the design notes) carry the corrected
  notes; every generated sheet carries the approved banner.
- No gameplay value changed.

## E7 and E10 review backlog: Wave 4 additions (owner, 2026-12-12)

Recorded, not acted on. The complete earlier backlog stays in force unchanged
([Wave 3](../wave-3/final-review.md#e7-and-e10-review-backlog-wave-3-additions-owner-2026-12-12),
[Wave 2](../wave-2/final-review.md#e7-and-e10-review-backlog-owner-2026-12-12),
[Wave 1](../wave-1/final-review.md#remaining-balance-concerns-for-later-milestones)).
Comprehensive balancing must use the complete collection and improved CPU strategies. Wave 4 adds:

| # | Concern | Measure | Where it belongs |
|---|---|---|---|
| B4-1 | **Titan's Forge and extreme Attack stacking** | every measured winner's Duel Power above 72 happened under Titan's Forge (highest 94); constructed 105; ×1.5 is the recorded alternative (W4-3) | E10, human play |
| B4-2 | **Infernal Eclipse** | favoured Demon 75–93% (n = 27–60) before and after I1 | E10, human play |
| B4-3 | **Faction events possibly giving excessive advantages** | favoured fighter 50–93% across the twelve faction events (median 72%) | E10, human play |
| B4-4 | **Storm Shuriken** | activation 34.3% → 4.1% with 36 events (duel win 74.8% → 59.2%) | E10 |
| B4-5 | **Ancient Dragon** | duel win 54.4% → 39.3%; its reward needs a universal stat event (8 of 36) | E10 |
| B4-6 | **Other event-dependent abilities becoming too situational** | Grail Seeker 36.9% → 6.6% acted, Ley Walker 45.7% → 4.1%, Lantern Watch 43.3% → 20.3%, Sky Wyrmling 31.9% → 18.6%, Ember Hatchling 36.7% → 21.0% | E10 |
| B4-7 | **Underperforming tactical answer cards** | Silencing Seal decisive 6.5–11.4%, Eye of Calm 6.6–15.0%, Rebound 5.5–16.1%, Awakening 9.9–12.1%, Spell Shield 1.4–10.5%, Mirror Curse 15.7–18.4% (W4-1) | E7 (a CPU that reads the opposing ability and the event), E10 |
| B4-8 | **High-risk event variance** | widest margins (mean 6.8, sd 5.4, against about 5.5 and sd 4.4); lowest "higher total wins" (58%) | human play, E10 |
| B4-9 | **Possible deliberate-loss strategies** | the bots show none (W4-5), but they choose events by heuristic; an advanced CPU or a human may value the event choice more (Underdog's Arena: chooser 56–61%) | E7, human play |

The roadmap's E7 and E10 entries point to this backlog.

## Rules text

All new rules texts are generated by `RulesText` from the data; the only generator change is the
chance clause in the event voice ("one at random (each 1 in 3) of: …", "a random stance (each 1 in
2)"). The player's voice, and so every approved card text, is unchanged; the synthetic rules-text
fixture and one Duel Lab fixture were updated for the new event wording.

## Preservation

- **Historical packs:** no file of `dev-e4-lab`, `dev-e5-wave1`, `dev-e5-wave2`, `dev-e5-wave3`, the
  Wave 1 comparison packs or the frozen baseline changed on this branch; within `dev-e5-wave4` every
  earlier definition equals its `dev-e5-wave3` original except the approved Wind Festival (W4-2).
- **Database** (Docker volume `arcclash_postgres_data`): 493 matches (49 development) before the
  first verification runs; the six stored ruleset documents (`dev-e4-lab` `8c2bb977b754…`,
  `dev-e5-wave1` `4ea886fb9fbf…` and `0605e7ba1dd1…`, `dev-e5-wave2` `c47a7e5c4843…`, `dev-e5-wave3`
  `a50c36a1b4cf…`) unchanged; the verification runs only add test matches and the `dev-e5-wave4`
  document `fd2e747e0752…`. The final counts are in the pull request.
- Branches, `stash@{0}` and the volume are intact; the Docker stack is rebuilt with
  `docker compose --profile app up --build -d` and keeps running.
- `prototype-2` stays `StarterContent.FOR_NEW_MATCHES`; `expansion-1` is not created.

## Verification (2026-12-12, after the approval)

| Check | Result |
|---|---|
| `./mvnw verify` (unit and PostgreSQL integration tests) | BUILD SUCCESS, 1336 tests, 0 failures, 0 errors; coverage 96.6% of instructions, 89.4% of branches |
| Frontend `format:check`, `lint`, `typecheck`, `npm test`, `build` | all pass; 254 unit tests in 37 files |
| Playwright `preview` | 12 passed |
| Playwright `fullstack` (Docker backend, development content enabled) | 38 passed, the 5 Wave 4 specs included |
