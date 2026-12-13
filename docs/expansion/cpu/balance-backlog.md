# E7 balance backlog: what the stronger CPUs show (record only, 2026-12-13)

> **Preserved by the owner's E7 approval (2026-12-13, E7-A5):** every entry below and in the earlier
> wave backlogs stays open for E10. No gameplay content and no CPU deck is rebalanced now, and every
> statistical conclusion stays qualified where samples are small or populations differ.

> **No card, ability, magic, event or synergy value changed in E7.** All comprehensive balancing
> stays in E10. This page puts the E7 measurements next to the earlier wave findings. The populations
> differ: earlier rows are from the greedy, synergy and random bots on the Wave 1–4 sim decks; E7 rows
> are from Hard Adaptive self-play on the 24 CPU decks. So the comparisons are **observations, not
> controlled experiments**. A concern that looks smaller under E7 may have shrunk because the players
> changed, the decks changed, or both. The E7 measure is in [evaluation.md](evaluation.md#e7-and-e10-concerns-measured-hard-adaptive-self-play-record-only-no-rebalancing)
> (500 seeds, 2,000 sets, cluster-robust 95% intervals).

The earlier backlogs stay in force unchanged:
[Wave 4](../content/wave-4/final-review.md#e7-and-e10-review-backlog-wave-4-additions-owner-2026-12-12),
[Wave 3](../content/wave-3/final-review.md#e7-and-e10-review-backlog-wave-3-additions-owner-2026-12-12),
[Wave 2](../content/wave-2/final-review.md#e7-and-e10-review-backlog-owner-2026-12-12),
[Wave 1](../content/wave-1/final-review.md#remaining-balance-concerns-for-later-milestones).

## Earlier concerns under the E7 CPUs

| Concern | Earlier measure (bots) | E7 measure (Hard Adaptive self-play) | Reading |
|---|---|---|---|
| **Same-faction roster dominance** | five-of-one rosters win 75.2% (W1), 78.9% (W2), 76.4% (W3) of sets in synergy self-play | four or five of one faction: **54.2% ± 4.5** (n = 548); three of a faction 49.6% ± 1.9 | **Appears much reduced**, but still slightly above 50%. Its main source was a bot that drafts by roster shape against one that does not. With both sides planning, the edge mostly disappears. Still worth testing with humans. |
| **Weak fully mixed rosters** | 2+1+1+1 rosters win 25.0% (W1), 14.7% (W2) | at most two of a faction: **31.5% ± 11.2** (n = 92) | **Unresolved.** Still clearly weak, and rare: the CPU decks have 2–3 factions, so such rosters are uncommon. |
| **Defense-stance bias** | Defense stance wins 61.4–66.1% with the greedy and synergy bots | Defense wins **47.6% ± 1.7**, Attack 52.1% ± 1.5, Speed 50.1% ± 2.6 | **Appears resolved as a balance concern.** It was the bots' rule of playing the highest printed stat, as recorded in Wave 2. |
| **Speed underrepresentation** | Speed wins 39.0–41.7% (W2) | Speed is chosen in **21.6% ± 1.4** of duels (Attack 42.0, Defense 36.4), but wins 50.1% when chosen | **Partly reduced.** Speed is no longer weak when played, but still the least chosen stance. Few cards peak in Speed, and the CPUs lean to a fighter's best stats. Content distribution (E10), not the counter cycle. |
| **Rare cross-faction chains** | two-faction chains 0.3–0.9% and three-faction chains 0.1–0.7% of side-duels (W2) | some chain active in **44.5% ± 2.4** of duels 3+. Per chain over 2,000 sets: Ghost in the Machine 1, Arcane Ambush 4, Holy Crusade 4 activations; the others 19–40 | **Partly reduced.** Chain play is now common: the CPUs plan battle order (the Combo personality most: 48.5% of duels 3+ at Hard against `v3-greedy-power`). The three chains of the cascade decks stay very rare, because they need a third-faction splash in the drafted roster. |
| **Underperforming tactical answer cards** (B4-7) | Silencing Seal decisive 6.5–11.4%, Eye of Calm 6.6–15.0%, Rebound 5.5–16.1%, Spell Shield 1.4–10.5%, Mirror Curse 15.7–18.4% | category win rates when committed: negation **53.5% ± 8.5**, protection 50.3% ± 6.0; theft 43.2% ± 7.8, strike 43.6% ± 6.1, curse 46.1% ± 5.7; enhancement 59.0% ± 2.0 | **Mixed.** Negation and protection are now about even when a CPU that reads the opponent holds them. Theft, strike and curse sit below 50%. Enhancement is strongest and also the most common card type in the CPU decks (92 of 192 magic slots). Per-card decisiveness was not re-measured. |
| **Pack Call** (W2, with same-faction dominance) | committing side 90.5% (synergy self-play, n = 84), 65.1% (random) | committing side **64.7% ± 15.8** (n = 68) | **Reduced from the synergy-bot figure, unresolved.** The interval is wide (it spans 49–80%). |
| **Titan's Forge** (B4-1) | every measured winner's Duel Power above 72 under it (highest 94); constructed 105 | chooser wins **53.3% ± 11.4** (n = 135) | **Unresolved.** No chooser advantage is visible, but E7 did not re-measure the Duel Power stacking, which is the actual concern. |
| **Faction events and their favoured fighters** (B4-2, B4-3) | favoured fighter 50–93% across the faction events (median 72%) | favoured fighter **68.4% ± 7.0** (n = 608) | **Unresolved.** A similar level under stronger play. Choosing a faction event as the duel-1 loser is worth 53.5% ± 3.9 to the chooser. |
| **Deliberate-loss incentives** (B4-9) | the bots show none; Underdog's Arena chooser 56–61% | overall event chooser **53.2% ± 2.1**; losing duel 1 leaves a **27.5% ± 3.5** set-win chance | **Appears reduced.** A duel loss costs far more than the event choice gains. No E7 strategy is built to lose deliberately, so a human may still find a narrow case. |
| **Event-dependent abilities** (B4-4 to B4-6) | Storm Shuriken acted 4.1%, Grail Seeker 6.6%, Ley Walker 4.1% with 36 events | event chooser wins 48.1% (high-risk) to 54.9% (special-mechanic); per-ability activation was not re-measured | **Unresolved.** Activation depends on the event pool, not on CPU skill: the same content gives the same rarity. E10. |
| **Counter stacking** (W2 Samurai) | counter bonus up to 10 found (W2), 16 constructed (W4) | mean counter bonus when countering **4.30 ± 0.06** | **Unresolved as a ceiling, rare in play.** The stacks almost never occur. |

## New observations from E7 (record only)

| # | Observation | Measure | Where it belongs |
|---|---|---|---|
| E7-B1 | **Primary factions under Hard self-play** | Knight 44.4% ± 5.5, Pirate 44.5% ± 6.5, Samurai 43.3% ± 6.3 lowest; Demon 55.4% ± 6.5 highest. Knight led under the earlier bots (55.4–62.1% in W1), which shows how much these figures depend on the players. | E10, with human play |
| E7-B2 | **Deck archetypes** (countermeasure and gambit underperform) | countermeasure 37.9% ± 7.3 and gambit 39.9% ± 8.3 weakest; relay 56.4% ± 7.3 and concord 56.0% ± 8.2 strongest. Per deck the intervals are ±12–16 points, so no single deck is established as weak or strong. | accepted for now (E7-A4); E10 |
| E7-B3 | **Splash-faction magic compatibility** (nine decks) | 1–2 faction magic cards usable by only 4–5 splash fighters. They help only when a splash fighter is drafted; the CPU never selects magic its roster cannot use. | accepted (E7-A4); E10 |
| E7-B4 | **Enhancement-heavy CPU decks** (Awakening in 18 decks) | 92 of 192 slots; Awakening in 18 decks, Berserker Draught and Battle Hymn in 12 each; 50 of the 60 magic cards appear somewhere | accepted (E7-A4); E10 |
| E7-B5 | **Expert's edge is opponent-specific** | the refined Expert beats Hard by about +2.4 ± 1.7 points (pooled) and the first Expert 51.9% ± 1.3 head-to-head ([expert-refinement.md](expert-refinement.md)) | accepted (E7-A2); a later strategy version, if ever |
| E7-B6 | **Tactical Expert not separated from Tactical Hard** | 51.1% ± 2.3 (2,000 sets); the other five personalities are separated (52.3–55.7%) | accepted (E7-A2); human playtesting, a later strategy version if needed |
| E7-B7 | **Personality distinctness** | Aggressive and Defensive differ clearly (stance mix total-variation distance 0.224). Tactical, Combo, Gambler and Adaptive have nearly the same stance mix (0.01–0.06) and differ mainly in prediction, synergy, event and magic choices: chains 38.1–48.5%, high-risk events 13.2–22.8% (Hard against `v3-greedy-power`) | human playtesting; a later strategy version if players cannot tell them apart |
| E7-B8 | **Optional future CPU improvements** | candidates that did not help in the refinement round: magic timing in the lookahead, a level-1 stance model, more modelled fighters | optional; only after human playtesting and comprehensive balancing, as a new strategy version (E7-A3) |

The owner's E7 approval names these items for E10 (each is above or in the earlier backlogs):
- **Rosters:** fully mixed roster underperformance; same-faction roster advantages.
- **Stances and chains:** Speed stance underrepresentation; rare cross-faction chains.
- **CPU decks:**
  - underperforming countermeasure and gambit archetypes;
  - enhancement-heavy CPU decks, with Awakening in 18 decks;
  - splash-faction magic compatibility;
  - Knight, Pirate and Samurai deck performance.
- **Cards and events:**
  - underperforming theft, strike and curse magic;
  - Pack Call;
  - Titan's Forge and extreme stacking;
  - faction-specific event advantages;
  - event-dependent abilities.
- **CPU behaviour:** personality distinctness; Expert Tactical's remaining weakness.
- **Incentives:** potential deliberate-loss incentives.
