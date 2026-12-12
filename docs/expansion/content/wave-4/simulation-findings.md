# Wave 4 simulation findings

> **Approved development content (owner, 2026-12-12), subject to comprehensive balancing.** The
> measurements below were taken for the proposal; the approved pack is the refined proposal
> unchanged (content hash `fd2e747e0752…`). They are measurements of the local development pack
> `dev-e5-wave4` with the limited development CPUs. They are evidence for the owner's review and for
> human playtesting, not balance verdicts. The previously approved content (all 180 characters, the
> 36 faction magic cards, the tiers, partnerships, pairs and the 22 earlier chains) was measured but
> **not changed**; every refinement below touches new Wave 4 content only.

## Run

```bash
cd backend
./mvnw test -Dtest=Wave4Simulation -Dsimulation.wave4.seeds=2000 -Djacoco.skip=true
./mvnw test -Dtest=Wave3Simulation -Dsimulation.wave3.seeds=2000 -Djacoco.skip=true   # comparison
```

- Harness v2 and master seed 20261211, as for Wave 2 and Wave 3; the same deck archetypes (`ready`,
  `duo`, `pair-duo`, `quad`, `random`) over the 180 characters. Two differences: every archetype
  draws its universal magic from all **24** universal cards (Wave 3: the 8 retained ones), and the
  ready deck is *Crusade Arsenal* (7 Knight, 7 Celestial, 7 Dragon, eight new universal cards).
- 2000 seeds × six pairings (three self-plays, three cross pairings), 4000 sets per self-play.
- New measures (this wave adds them to `V3Collector` and the report, the Wave 1 to 3 deck plans are
  unchanged): per event and event category the **chooser's** (previous loser's) duel win rate, how
  often the fighter with the **higher printed stat total** still wins, the margin, the **favoured
  faction's** win rate under its own faction event and the activation of **event-conditioned
  abilities**; the **duel-1 winner's set win rate** (deliberate-loss check) and the **counter bonus**
  of countering fighters.
- Committed reports in [`simulation/`](simulation/):
  - [`first-proposal-report-2000-seeds.md`](simulation/first-proposal-report-2000-seeds.md):
    the first proposal (content hash `b3edb760cca6…`);
  - [`report-2000-seeds.md`](simulation/report-2000-seeds.md): the proposal after refinement I1
    (content hash `fd2e747e0752…`, the approved pack), rerun in the final targeted review with one
    added column, the highest winner's Duel Power under each event (every other number identical);
  - [`wave3-reference-report-2000-seeds.md`](simulation/wave3-reference-report-2000-seeds.md): the
    approved Wave 3 pack (`a50c36a1b4cf…`) rerun with the extended harness, so that every new
    measure has a Wave 3 value (the per-event Duel Power column included).

## Reading the bots: known CPU limits

The bots are the ones of Waves 1 to 3 (`v3-random`, `v3-greedy`, `v3-synergy`). None of them plans
around the *opposing* fighter's ability, reads an event's random outcomes or chooses magic for a
specific interaction. Cards whose value lies exactly there measure low: **Silencing Seal**,
**Eye of Calm**, **Rebound**, **Awakening**, **Battle Hymn** and the retained **Spell Shield** and
**Mirror Curse**. `v3-greedy` and `v3-synergy` always commit magic, so their "side with magic wins"
is 50% by construction. The loser chooses events by the bots' existing heuristic. As agreed for
this wave, the content was **not** tuned towards perfect balance with these CPUs.

## Summary (refined proposal, random / greedy / synergy self-play; Wave 3 in brackets)

| Measure | Wave 4 | Wave 3 |
|---|---|---|
| Chooser (previous loser) wins the duel | 49.4% / 47.9% / 47.4% | 47.8% / 46.4% / 47.7% |
| Winner of duel 1 wins the set | 68.8% / 68.0% / 70.5% | 68.6% / 70.0% / 71.6% |
| Own magic decided the duel | see the reports (first proposal: 17.4% / 21.1% / 20.2%) | 19.2% / 22.2% / 20.9% |
| Counter bonus of a countering fighter | mean 4.18–4.26; max 10 / 10 / 12 | mean 4.05–4.13; max 8 / 8 / 10 |
| Winner's Duel Power | mean 34.6 / 37.3 / 39.1; max 82 / 76 / 90 | mean 33.4 / 36.3 / 37.7; max 58 / 60 / 68 |
| Highest Duel Power in any pairing | 94 | 72 |
| Highest counter bonus in any pairing | 12 | 10 |
| Faction duel win rate when played, spread | 44.9–52.7% / 44.9–55.1% / 42.7–57.5% | 44.9–52.3% / 43.6–54.3% / 44.7–61.5% |
| Own synergies decided the duel | 21.9% (random), 34.5% (synergy) | 21.7%, 34.7% |

**Readings:**

1. **Events do not take the game over.** With 36 events instead of 5 the chooser's win rate moved by
   at most 1.6 points and stays below 50%; the duel-1 winner's set win rate is unchanged within
   noise. The fighter with the higher printed total still wins 58–64% of duels under every category
   in random self-play (each category within 6 points of the others).
2. **No deliberate-loss incentive was found.** Choosing the next event is worth less than the duel
   given up: the chooser wins 47–49% of the following duels, and the duel-1 winner still wins the set
   68–71% of the time (Wave 3: 69–72%). The strongest chooser event, **Underdog's Arena**, gives the
   trailing side 56–61%, which is still far less than the lost point costs. See also the final
   review, decision W4-5.
3. **High-risk events add variance, as intended.** They have the lowest "higher total wins" (58.3%
   random) and the widest margins (mean 6.8, sd 5.4, against 5.4–5.7 and sd 4.3–4.5 for the other
   categories), with the chooser at 47–49%: risky for both, profitable for neither.
4. **Stacking reaches further than before:** measured Duel Power 94 (Wave 3: 72), counter bonus 12
   (Wave 3: 10). **Measured, per event:** the six highest pairing maxima of the winner's Duel Power
   (94, 90, 82, 80, 79, 76) all occurred under **Titan's Forge**; under every other event the highest
   is 72 (War Drums), equal to Wave 3's measured maximum (72, Knight's Kingdom and Blood Moon). Titan's
   Forge doubles ATK after the additions (synergy tiers and chains included) and Attack stance counts
   ATK twice. Win rates under it are ordinary (higher total wins 58% / 50% / 54%). The report does not
   break the counter-bonus maximum down by event, so the 12 is not attributed to a source. **Constructed**
   (engine-verified examples, not proven maximums): Duel Power 105 under Titan's Forge, 78 without it,
   and a Samurai counter bonus of 16 under Fateful Clash (final review). Theoretical maximums are not
   established. Decision W4-3.
5. **Faction balance is unchanged.** The spread of faction win rates matches Wave 3. Knight,
   Celestial and Dragon are played twice as often because the ready deck uses them.

## Refinement I1 (applied)

Only Wave 4 values were changed; the first-proposal report keeps the original numbers.

| Content | First proposal | Measured (random / greedy / synergy) | Refined | Measured after |
|---|---|---|---|---|
| **Siphon** (theft) | steal ATK 2 | decisive 28.4% / 32.0% / 32.3%, the highest universal card with every bot (Flame Blade 19–29%) | steal ATK 2, own **DEF −1** | 20.2% / 22.1% / 27.2% |
| **Awakening** (ability amplification) | own ability amounts **+2** | decisive 7.4% / 7.5% / 8.5%, below Spell Shield with greedy | **+3** | 9.9% / 12.1% / 11.0% |
| **Infernal Eclipse** (Demon event) | Demon ATK +3 | favoured Demon 81.7% / 76.4% / 85.2% (n = 60 / 55 / 27) | ATK **+2 and SPD +1** (split like the other faction events) | 85.0% / 74.5% / 92.6%: no measurable change at these sample sizes |
| **Heaven's Gate** (Celestial event) | shield 1 (stat, power) and DEF +1 | favoured Celestial 62.5% / 57.9% / 65.0%, the weakest faction event | shield 1 and DEF **+2** | 68.9% / 71.6% / 71.8% |
| **Mountain Pass**, **Meteor Shower** | tags `terrain`; `sky` | approved weather abilities acted far less than in Wave 3 (see below) | tag **`weather`** added to both | Lantern Watch acted 14.1% → 20.3%, Sky Wyrmling 14.9% → 18.6% (random) |

The tags change no effect: they only decide which approved abilities that read `weather` see the
event. Both events are about weather (a mountain storm pass, falling meteors), and their rules text
is unchanged.

## Event-conditioned abilities of approved characters: dilution (not changed)

Twelve approved characters have an ability conditioned on an event, an event tag or an event
category. With 36 events the condition is met less often, because each event is active in about
2.8% of the duels instead of 20%. Approved characters were not changed (scope); the effect is
recorded for E10.

| Character | Condition | Acted, random self-play (W4 / W3) | Duel win rate, random (W4 / W3) |
|---|---|---|---|
| Storm Shuriken (Ninja) | Wind Festival or Heavy Fog | 4.1% / 34.3% | 59.2% / 74.8% |
| Grail Seeker (Knight) | Knight's Kingdom or Blood Moon | 6.6% / 36.9% | 52.2% / 51.2% |
| Ley Walker (Mage) | Chaotic Battlefield or Heavy Fog | 4.1% / 45.7% | 60.8% / 61.7% |
| Lantern Watch (Samurai) | tag `weather` (7 events after I1) | 20.3% / 43.3% | 58.6% / 60.0% |
| Night Terror (Demon) | tag `night` or `chaos` | 28.6% / 44.3% | 51.9% / 55.7% |
| Bone Archer (Undead) | tag `night` or `weather` | 48.1% / 61.1% | 70.4% / 87.0% |
| Wild Boar (Beast) | tag `night` | 13.6% / 13.9% | 69.8% / 61.1% |
| Temple Keeper (Celestial) | tag `weather` or `chaos` | 35.4% / 59.5% | 54.1% / 51.6% |
| Ember Hatchling (Dragon) | category universal-stat | 21.0% / 36.7% | 59.1% / 48.3% |
| Sky Wyrmling (Dragon) | tag `weather` | 18.6% / 31.9% | 61.3% / 63.2% |
| Arena Drake (Dragon) | category special-mechanic or faction | 50.9% / 60.1% | 63.4% / 63.8% |
| Ancient Dragon (Dragon) | second clause: category universal-stat | 94.0% / 97.5% (first clause unconditioned) | 39.3% / 54.4% |

The three abilities that name specific events (Storm Shuriken, Grail Seeker, Ley Walker) cannot be
helped by tags; their win rates mostly come from their stats. **Ancient Dragon** lost the most
(54.4% → 39.3%): its trade-off clause is unconditioned while its reward needs a universal stat event
(8 of 36 instead of 2 of 5). Backlog item B4-2 in the final review.

## Events

Per category, refined proposal:

| Category | Chooser wins (r / g / s) | Higher stat total wins (r / g / s) | Margin, random | Event-conditioned abilities acted (r / g / s) |
|---|---|---|---|---|
| universal stat (8) | 50.3% / 47.5% / 45.6% | 60.4% / 50.9% / 45.2% | mean 5.63, sd 4.37 | 42.2% / 41.7% / 39.4% |
| faction (12) | 48.2% / 47.1% / 48.3% | 60.7% / 51.1% / 48.6% | mean 5.65, sd 4.46 | 23.8% / 12.5% / 18.8% |
| special mechanic (10) | 50.7% / 48.5% / 47.8% | 63.8% / 54.4% / 49.0% | mean 5.44, sd 4.30 | 23.6% / 9.2% / 15.9% |
| high-risk (6) | 48.3% / 49.2% / 47.3% | 58.1% / 53.1% / 47.2% | mean 6.78, sd 5.38 | 20.2% / 9.2% / 14.4% |

The weather tags of I1 raised the event-conditioned activation under special mechanic and high-risk
events (first proposal, random: 20.3% and 15.1%).

**Faction events: favoured faction's duel win rate under its own event** (refined, r / g / s;
n = 27–132 per cell, so the intervals are wide, ±8 to ±16 points):

| Event | Faction | Bonus | Favoured wins |
|---|---|---|---|
| Knight's Kingdom (retained) | Knight | unchanged | 70.6% / 83.5% / 85.9% |
| Wind Festival (retained, changed) | Ninja | SPD +1 → **+3** | 69.4% / 75.9% / 76.0% |
| Smugglers' Cove | Pirate | ATK +2, SPD +1 | 71.7% / 79.6% / 71.9% |
| Ley Line Convergence | Mage | ATK +2; power +1 with own magic | 50.0% / 76.3% / 63.6% |
| Cherry Blossom Court | Samurai | ATK +2, DEF +1 | 71.9% / 80.0% / 68.3% |
| Infernal Eclipse | Demon | ATK +2, SPD +1 (I1) | 85.0% / 74.5% / 92.6% |
| Restless Graveyard | Undead | DEF +3 | 77.0% / 58.7% / 61.1% |
| Untamed Wilds | Beast | ATK +1, SPD +2 | 66.2% / 70.0% / 81.7% |
| Heaven's Gate | Celestial | shield 1 and DEF +2 (I1) | 68.9% / 71.6% / 71.8% |
| Scrap Foundry | Mech | ATK +1, DEF +2 | 63.1% / 73.8% / 69.0% |
| Dragon's Peak | Dragon | ATK +2, DEF +1 | 65.0% / 80.3% / 77.2% |
| Lantern Festival | Spirit | DEF +1, SPD +2 | 74.3% / 81.3% / 68.2% |

**Fairness.** Every faction has exactly one event worth about three stat points to its own
fighters. The favoured fighter wins 50–93% (median 72% over the 36 cells) against any opponent (the measure includes
same-faction mirrors, where both benefit), which
is the purpose of a faction event; it is chosen only by the previous loser, offered to it in about
5.6% of offers, and public before commitment, so the opponent can answer with its own fighter and
stance. No faction event moves the chooser's rate outside the range of the other categories (38.9–55.4%), and
Dragon's Peak, the lowest (38.9% random), shows that a faction event mostly helps the faction rather
than the chooser.

**Special and high-risk events, chooser wins (r / g / s):** Underdog's Arena 59.5% / 56.1% / 61.4%
(by design: it helps the side that is behind, and the chooser always is); Severed Bonds 59.4% /
50.2% / – (the synergy bot never chooses it; the random bot's rosters have fewer synergies to lose);
all others 38.9–55.4%. Null Field has the highest "higher total wins" (74.3% random): without abilities the printed stats
decide more, as intended.

## Universal magic (refined proposal)

Win rate of the side that used the card / rate at which the card decided the duel (the winner flips
without it), random / greedy / synergy self-play.

| Card | Status | Random | Greedy | Synergy |
|---|---|---|---|---|
| Flame Blade | retained | 68.0 / 18.9 | 54.9 / 29.7 | 51.2 / 24.4 |
| Iron Fortress | retained | 62.1 / 19.9 | 56.3 / 28.9 | 48.1 / 21.0 |
| Lightning Dash | retained | 63.6 / 22.7 | 55.9 / 26.9 | 46.0 / 20.3 |
| Mirror Curse | retained | 45.3 / 15.8 | 39.6 / 15.7 | 35.5 / 18.4 |
| Weakening Curse | retained | 62.9 / 19.4 | 55.2 / 27.3 | 45.5 / 19.5 |
| Armor Shatter | retained | 66.2 / 19.8 | 53.2 / 23.7 | 41.3 / 21.0 |
| Time Snare | retained | 62.7 / 17.5 | 54.1 / 23.9 | 39.0 / 19.7 |
| Spell Shield | retained | 38.3 / 1.4 | 40.6 / 10.5 | 30.9 / 8.1 |
| Dual Momentum | new | 70.1 / 26.1 | 59.0 / 26.5 | 57.8 / 21.8 |
| Winter's Grasp | new | 67.0 / 18.0 | 54.5 / 24.5 | 47.0 / 14.6 |
| Battle Hymn | new | 57.9 / 10.5 | 45.6 / 11.0 | 43.1 / 22.5 |
| Awakening | new, I1 | 63.4 / 9.9 | 41.8 / 12.1 | 36.5 / 11.0 |
| Provoke | new | 43.5 / 18.4 | 36.1 / 24.1 | 32.2 / 18.8 |
| War Horn | new | 58.1 / 15.8 | 46.2 / 11.6 | 34.6 / 11.0 |
| Eye of Calm | new | 49.9 / 12.3 | 33.8 / 15.0 | 24.2 / 6.6 |
| Siphon | new, I1 | 62.4 / 20.2 | 54.9 / 22.1 | 49.6 / 27.2 |
| Equal Footing | new | 37.4 / 15.3 | 42.4 / 18.3 | 31.3 / 17.2 |
| Berserker Draught | new | 55.7 / 9.5 | 54.0 / 16.8 | 41.8 / 20.3 |
| Reckless Charge | new | 44.5 / 30.3 | 39.9 / 24.8 | 39.8 / 29.0 |
| Hex of Weakness | new | 62.1 / 18.2 | 51.9 / 18.5 | 37.4 / 12.5 |
| Second Wind | new | 64.0 / 16.6 | 56.4 / 27.3 | 50.3 / 23.4 |
| Silencing Seal | new | 51.9 / 11.4 | 39.2 / 6.5 | 37.4 / 10.5 |
| Focus | new | 62.2 / 14.8 | 48.2 / 18.4 | 43.5 / 17.0 |
| Rebound | new | 57.7 / 5.5 | 42.0 / 16.1 | 34.5 / 9.0 |

Win rates of the "situational" cards (Provoke, Equal Footing, Reckless Charge, Mirror Curse) are
low but their decisive rates are ordinary or high: they swing the duels where they fit and lose
the ones where the bots play them blindly. **Reckless Charge** is the most decisive new card
(24.8–30.3%) and the most often wrong one (win 40–45%): a high-variance stance card, kept.

The retained **Spell Shield** remains the least decisive universal card (1.4–10.5%; Wave 3:
4.5–10.8%), and the retained **Mirror Curse** the one with the lowest win rate beside the situational
cards (35–45%; decisive 15.7–18.4%, Wave 3: 9.8–15.1%). Both were kept unchanged (decision W4-1).

All 36 faction magic cards were measured and are unchanged; their values are in the reports.

## Rosters, partnerships and chains

| Measure (random self-play) | Wave 4 | Wave 3 |
|---|---|---|
| Rosters 3+2 (set win rate) | 61.4% | 65.7% |
| Rosters 4+1 | 59.6% | 61.6% |
| Rosters 1+1+1+1+1 (five factions) | 22.0% | 24.3% |
| Partnership active on a fighter | 24.5% of fighters, duel win 62.0% | 18.5%, 64.7% |
| Three-faction chain active | 179 times, duel win 53.6% | 24 times, 75.0% |
| Fighters with 3 synergies, duel win | 63.3% | 67.1% |

The two new chains made three-faction chains seven times as frequent (the ready deck is built for
Holy Crusade). Same-faction rosters still beat mixed ones by a wide margin, as in Wave 3; the gap
narrowed slightly because universal magic is now drawn from 24 cards for every archetype.

## Characters

Characters flagged above or below the expected range (the report's flags), random / greedy /
synergy self-play: Wave 4 12 high and 13 low / 5 and 5 / 14 and 13; Wave 3 14 and 12 / 8 and 3 /
8 and 7. The flags move with the deck mix (the ready deck changed), not with new character content;
no approved character was changed.

## Candidates for human playtesting (not changed)

- **Titan's Forge** with high-ATK synergy rosters (every measured Duel Power above 72, W4-3, B4-1).
- **Infernal Eclipse**: the favoured Demon still wins 75–93% (n ≤ 60); a second refinement would
  need larger samples or human play.
- **Underdog's Arena** and the deliberate-loss question in human play: humans may value choosing the
  event more than the bots do.
- **Silencing Seal**, **Eye of Calm**, **Rebound**, **Battle Hymn**, **Awakening**: answers to
  specific threats that the bots cannot target.
- **Wild Surge**, **Gambler's Moon**, **Meteor Shower**, **Dimensional Rift**: whether players read
  the published chances before committing.
