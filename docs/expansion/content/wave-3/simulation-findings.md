# Wave 3 simulation findings

> **Approved development content (owner, 2026-12-12).** Measured on the approved content (content hash
> `a50c36a1b4cf…`). Bots played these sets: their numbers point at cards and combinations for
> **human playtesting** and are not balance decisions. The new content was refined within the wave
> by the content-wave process (specification 0.2 and 19); the approved Wave 1 and Wave 2 content was
> **not** changed. Comprehensive balancing remains E10 work; the E7 and E10 backlog of Wave 2 is
> kept unchanged and Wave 3 adds to it ([final review](final-review.md#e7-and-e10-review-backlog-wave-3-additions-owner-2026-12-12)).

## Run

| Setting | Value |
|---|---|
| Content | cumulative development pack `dev-e5-wave3` (twelve factions), content hash `a50c36a1b4cf…` |
| Command | `./mvnw test -Dtest=Wave3Simulation -Dsimulation.wave3.seeds=2000 -Djacoco.skip=true` |
| Master seed | 20261211 (`Wave3Simulation.DEFAULT_MASTER_SEED`, the Wave 2 seed) |
| Sets | 2,000 seeds × 18 sets = 36,000 Quick Duels (six strategy pairings) |
| Decks | per seat world one of: the ready deck (four new factions), a partnership duo (one of the 24 partnerships, 11 + 10), a non-partner duo, a quad of four random factions (6 + 5 + 5 + 5), a random 21 of 180 |
| Strategies | `v3-random`, `v3-greedy`, `v3-synergy` (unchanged; see the CPU limits below) |
| Full reports | [final](simulation/report-2000-seeds.md) · [first proposal](simulation/first-proposal-report-2000-seeds.md) (`1dd892778fb6…`) · [first refinement](simulation/first-refinement-report-2000-seeds.md) (`8accc261079d…`) · Wave 2 reference: the committed [Wave 2 final report](../wave-2/simulation/report-2000-seeds.md) (same harness, seed and archetype rules) |

Columns as in the earlier waves: *duel win* is the win rate of the duels a card was played in;
*acted* is the share of those duels in which its ability changed something in the log; *decisive* is
the share in which removing the ability (same commitments, same random outcomes) changes the winner.
Win rates are associations shaped by when the bots play a card, not causal effects.

**Measurement change.** The harness's *acted* rule (`V3Collector.abilityActed`) now also counts an
effect turned by the fighter's redirect and event effects removed from its fighter. No Wave 1 or
Wave 2 card has either effect, so their numbers are unaffected, and *win* and *decisive* never used
the rule. Only the first-proposal report predates the change, and only Mist Maiden is undercounted
there (*acted 0.0%*, decisive 6.3%; 23.2% acted in the final report): the other redirect cards and
Temple Keeper have a second component that the old rule already counted.

## Reading the bots: known CPU limits

The limits recorded for Wave 2 hold unchanged, and Wave 3 meets them more often:

- **Stance rule.** `v3-greedy` and `v3-synergy` play the stance of the fighter's highest *printed*
  stat (ties: Attack, then Defense) and never predict the opponent. Cards that punish a predictable
  stance therefore look strong against them (Will-o'-Wisp randomises an *Attack* opponent: 61.5% /
  68.6%; Moon Hare is always played in Speed: 78.1% / 61.6%), and cards that need the right stance or
  read the opponent's look weak (Siege Frame, Sentry Turret, Assimilator). One printed point can move
  a card's bot stance: Halo Guard as 7/7/7 was played in Attack and fell from 63% to 38% with the
  greedy bot.
- **No disruption planning.** No bot holds a redirect, a purification or a negation for the opponent's
  curse or strong ability: Spirit and Celestial interception cards act only when the opponent happens
  to play something harmful (Mist Maiden acted 23%, Halo Guard 19%, Whispering Shade 10%).
- **No order planning.** Order-dependent cards (Dream Walker 16% acted under random play, 1–2% with
  the stance bots; Signal Relay; Steam Golem) and the two- and three-faction chains (0.7% of
  side-duels) are under-used.
- **Random play** (`v3-random`) removes the stance bias but plays every card in a random stance and
  spends magic at random, which penalises disruption cards whose value is to beat a *chosen* stance
  (Grand Illusionist 32.3%, Nine-Tailed Fox 41.9%, Sky Tyrant 35.1%) and low-total cards. The
  strength classes keep the earlier shape: WEAK 59.7% (Wave 2 61.1%), MODERATE 47.3% (47.2%), STRONG
  42.2% (44.4%), EXCEPTIONAL 41.5% (38.5%).

## Summary

1. **The engine and content hold.** Every set kept the locked rules (the harness checks its
   invariants on every set). All 60 new abilities act in bot games; the lowest activation is
   Whispering Shade (9.5% under random play: the opponent must commit a curse) and Lumen Priestess
   (11.8%). Every new faction magic card is decisive in 6–37% of the duels it is committed in under
   random play (earlier faction cards 7–45%, Spell Shield 4.5%).
2. **The new factions sit inside the earlier spread.** Under random play: Celestial 50.2%, Mech
   50.2%, Dragon 47.8%, Spirit 52.0%, against 44.9–52.3% for the eight earlier factions in the same
   run. With the stance bots: Celestial 51.2 / 49.3%, Mech 46.6 / 46.5%, Dragon 49.9 / 49.8%, Spirit
   51.9 / 54.2% (greedy / synergy); Knight remains the top faction with the synergy bot (61.5%).
3. **The approved content is unchanged** (`Wave3PackTest` compares every earlier definition); the
   earlier factions move with the larger field by up to 8 points under the stance bots (Undead
   59.2% → 52.9%, Beast 46.3% → 54.3% with the greedy bot) and about 5 points at most under random
   play (Pirate 53.1% → 48.0%). The spread under random play narrows from 10.1 points with eight factions
   to 7.4 with twelve (the low end is still Wave 1's Mage).
4. **Synergy structure behaves like Wave 2.** Under random play partnerships win 64.7% of side-duels
   (Wave 2 63.7%), same-faction pairs 61.7% (62.3%), cross pairs 56.6% (56.3%), tier II 61.2% (62.7%),
   same-faction chains 72.9% (71.3%). Five-of-one rosters remain the strongest plan with the synergy
   bot (76.4% of sets; Wave 2 78.9%): the R3 concern carries over unchanged.
5. **Twelve factions dilute rosters further.** Under random play 2+1+1+1 rosters win 30.3% of sets
   and 3+2 rosters 65.7%; with the synergy bot 2+1+1+1 rosters win 16.8% (Wave 2 14.7%). Partnership
   rosters qualify in 18.5% of side-duels under random play. This is a deck-building signal, not a
   card problem: the documented decks are duos for this reason.
6. **Stacking is no larger than in Wave 2.** A fighter carries at most three synergies (13.2% of
   side-duels under random play), the mean number of applied effects on a fighter is 3.06 (random) and
   3.59 (synergy), and own synergies decide 21.7% / 34.7% of duels (random / synergy). The new
   multiplier-like effect (Choir Herald's synergy amplification) is the one stacking case and was
   refined twice (below).

## Faction comparison (duel win rate when played)

| Faction | random W2 | random W3 | greedy W2 | greedy W3 | synergy W2 | synergy W3 |
|---|---|---|---|---|---|---|
| Ninja | 54.1% | 52.0% | 48.8% | 51.1% | 45.3% | 47.4% |
| Pirate | 53.1% | 48.0% | 51.9% | 47.2% | 50.9% | 49.1% |
| Knight | 51.1% | 49.7% | 59.4% | 54.1% | 64.8% | 61.5% |
| Mage | 44.0% | 44.9% | 46.6% | 45.1% | 46.7% | 44.7% |
| Samurai | 49.3% | 50.1% | 44.8% | 49.8% | 42.7% | 45.4% |
| Demon | 49.8% | 52.0% | 44.2% | 43.6% | 47.9% | 45.6% |
| Undead | 52.4% | 52.3% | 59.2% | 52.9% | 53.4% | 50.3% |
| Beast | 46.2% | 50.7% | 46.3% | 54.3% | 52.1% | 55.5% |
| **Celestial** | – | 50.2% | – | 51.2% | – | 49.3% |
| **Mech** | – | 50.2% | – | 46.6% | – | 46.5% |
| **Dragon** | – | 47.8% | – | 49.9% | – | 49.8% |
| **Spirit** | – | 52.0% | – | 51.9% | – | 54.2% |

W2 = the final Wave 2 run (`dev-e5-wave2`); W3 = this run (`dev-e5-wave3`).

| Synergy (side-duels, random self-play) | Wave 2 rate | Wave 2 win | Wave 3 rate | Wave 3 win |
|---|---|---|---|---|
| tier I | 35.4% | 48.2% | 33.8% | 49.5% |
| tier II | 35.1% | 62.7% | 34.4% | 61.2% |
| tier III | 1.1% | 73.8% | 1.2% | 74.9% |
| partnership | 18.0% | 63.7% | 18.5% | 64.7% |
| pair same-faction | 17.6% | 62.3% | 17.1% | 61.7% |
| pair cross-faction | 16.8% | 56.3% | 18.7% | 56.6% |
| chain 1-faction | 5.3% | 71.3% | 5.0% | 72.9% |
| chain 2-faction | 0.8% | 72.4% | 0.6% | 70.2% |
| chain 3-faction | 0.3% | 56.1% (n = 114) | 0.1% | 75.0% (n = 24) |

## Refinements made during the wave

The first proposal was measured with the same seeds, decks and strategies. Two iterations changed
only new Wave 3 content, kept every card in its strength band and every ability within two effect
components, and stopped once the remaining outliers were explained by the bots (the task asks not
to chase perfect balance). Numbers are duel win rates, random / synergy self-play.

| Card | First proposal | Proposal now | Reason |
|---|---|---|---|
| Choir Herald | WEAK 7 / 7 / 7 | STRONG 6 / 6 / 6 (same ability) | amplifying every own synergy by +1 stacks with tier, pair and chain: 77.6% / 66.5% as WEAK; still 74.6% with the synergy bot as a MODERATE 6 / 7 / 6; now 43.8% / 59.1% |
| Halo Guard | 7 / 8 / 7 (22) | 6 / 8 / 7 (21) | the strongest weak line, 65.7% / 55.1%; the first refinement (7 / 7 / 7) changed its bot stance and fell to 38% with the greedy bot; now 57.8% / 47.6% |
| Sanctum Guardian | 5 / 8 / 4; no counter bonus for the opponent, one-charge shield | 5 / 8 / 4; no counter bonus, DEF +2 | the shield rarely met a harmful effect: 26.5% / 36.8%; now 36.8% / 66.7% (the first refinement, 5 / 9 / 4, overshot to 70% with the synergy bot) |
| Radiant Archon | 6 / 6 / 5 (17) | 7 / 6 / 5 (18) | 33.1% / 47.8% → 43.2% / 50.9% |
| Lumen Priestess | with a protection card: ATK +2, DEF +1 | with a protection or enhancement card | acted 7–9%, decisive 2–5%; acted 12% random and 37% synergy now |
| Siege Frame | 7 / 6 / 4; +3 DEF against Attack, +3 ATK against Speed | 7 / 7 / 4; +4 / +4 | 29.1% / 41.3% → 37.7% / 47.5% (nothing against Defense, a bot-stance effect) |
| Sentry Turret | 7 / 8 / 4 (19) | 7 / 8 / 5 (20) | 40.8% / 28.6% → 48.6% / 42.7% |
| Colossus Zero | 7 / 4 / 4; DEF +3; in Attack all SPD → ATK | 7 / 4 / 5; ATK +2, DEF +2; in Attack all SPD → ATK | outside Attack stance it had almost nothing: 30.3% / 30.8% → 41.4% / 69.2% (n = 26) |
| Moon Hare | 6 / 5 / 9 (20) | 6 / 5 / 8 (19) | always played in Speed by the stance bots: 67.2% / 71.0% → 78.1% (n = 64) / 61.6%; kept under observation |
| Grand Illusionist | 6 / 4 / 7 (17) | 6 / 5 / 7 (18) | 32.4% random; still 32.3% random, 63.2% synergy |
| Nine-Tailed Fox | randomise the opposing stance; the opponent gets no counter bonus | randomise the opposing stance; ATK +1, DEF +1, SPD +1 | two disruptions on a 5 / 4 / 7 body: 20.9% random; the first refinement (+2 to every stat) overshot (64.0% / 86.2%); now 41.9% / 55.2% |
| Phantom Ward (magic) | redirect one harmful effect | redirect one harmful effect, SPD +2 | decisive 5.8% / 3.3% like Spell Shield; now 17.9% / 29.1% |

## Candidates for human playtesting (not changed)

| Card | Observation | Why it was left |
|---|---|---|
| Will-o'-Wisp (WEAK) | 57.2% random, 61.5% greedy, 68.6% synergy | randomises an *Attack* opponent; the bots attack predictably, a human chooses the stance knowing the Wisp is in the roster |
| Moon Hare (MODERATE) | 78.1% greedy (n = 64), 61.6% synergy | the bots always play its SPD in Speed stance and never answer with Attack |
| Fox Spirit (WEAK) | 76.7% random, 45.8% synergy | a random +2 on a 21-point body; high only under random play |
| Sanctum Guardian, Sky Tyrant, Grand Illusionist, Wind Kami (STRONG) | 32–40% random, 61–72% synergy | disruption whose value depends on the opponent's *chosen* stance, counter or event; random play removes the choice |
| Mind Fog (magic) | decisive 31.6% random, 56.9% synergy | stance randomisation punishes the bots' fixed stance rule (Shadow Feint 38.4% / 46.8% in the same run) |
| Dream Walker, Signal Relay, Steam Golem | acted 1–21% | order conditions the bots do not plan; WEAK cards with full stat lines |
| Whispering Shade | acted 9.5% | needs an opposing curse; a deliberate answer card |
| Mech as a faction | 46.5–50.2% | conversion and opponent-reading cards need the stance choice a human makes; the Duel Lab scenarios M1–M4 show them working in hand-set duels |
| Five-of-one rosters | 76.4% of sets in synergy self-play | the Wave 1 R3 question, unchanged; Wave 3 tiers follow the approved progression |

## Interaction review

- **Purification and protection** prevent effects before they apply; a resolved effect is never
  removed. Halo Guard (stat only) lets power effects through; Mercy Cleric (two charges, stat and
  power), Purify (two charges, stat, power and transformation) and Seraphim (two of any kind) differ
  in charges and kinds (`Wave3PackTest`; Duel Lab C1, C2).
- **Protection before redirection** (specification 7.6): a curse that Mist Maiden turns back on a
  Celestial is then stopped by that Celestial's own purification (Duel Lab S2, exact test). A
  redirect never targets the side that controls it.
- **Suppression:** Whispering Shade suppresses only curses; Spirit Silence and Spirit Sovereign
  suppress abilities, Seraph Blade the opposing battle-order synergy, Signal Jammer the opposing
  roster synergies (logged as `SOURCE_SUPPRESSED`, also in the synergy activation table: up to 50 suppressed
  selections per synergy type in random self-play).
- **Events:** Temple Keeper removes the event's effects from its own fighter only; Sky Tyrant
  suppresses the event for the whole duel. Event-conditioned abilities activate with the share of
  their events among the five retained ones: universal-stat (Blood Moon, Heavy Fog: Ember Hatchling
  acted 36.7%), weather (Heavy Fog, Wind Festival: Sky Wyrmling 31.9%), special-mechanic or faction
  (three of five: Arena Drake 60.1%). No event uses the high-risk category yet; wave 4 brings 31 new
  events, which will change these rates.
- **Random stance changes and stance locks:** Spirit illusions are drawn by the server's random
  source and logged as `RANDOM_OUTCOME`; a stance lock (Stone Wall) blocks them (Duel Lab S3).
- **Multiplication and stacking:** Wave 3 adds no multiplier; Choir Herald's amplification is the
  only new stacking source (refined above).

## Faction magic (random self-play)

| Card | Committed | Side wins | Decisive |
|---|---|---|---|
| Shadow Feint | 73 | 45.2% | 38.4% |
| Flame Blade | 1002 | 65.0% | 23.5% |
| Spell Shield | 1031 | 46.8% | 4.5% |
| Divine Blessing | 91 | 76.9% | 25.3% |
| Purify | 251 | 59.0% | 14.3% |
| Last Light | 58 | 72.4% | 22.4% |
| Overclock | 78 | 51.3% | 6.4% |
| Adaptive Shift | 221 | 44.3% | 14.9% |
| Countermeasure | 97 | 53.6% | 26.8% |
| Dragonfire | 247 | 58.7% | 22.3% |
| Dragonscale | 76 | 73.7% | 36.8% |
| Tyrant's Roar | 101 | 67.3% | 19.8% |
| Phantom Ward | 58 | 70.7% | 17.9% |
| Spirit Silence | 67 | 56.7% | 30.5% |
| Mind Fog | 193 | 67.4% | 31.6% |

## Faction magic (synergy self-play)

| Card | Committed | Side wins | Decisive |
|---|---|---|---|
| Shadow Feint | 79 | 64.6% | 46.8% |
| Flame Blade | 2342 | 48.6% | 19.6% |
| Spell Shield | 829 | 34.7% | 12.3% |
| Divine Blessing | 76 | 71.1% | 25.0% |
| Purify | 90 | 73.3% | 13.3% |
| Last Light | 58 | 82.8% | 29.3% |
| Overclock | 87 | 64.4% | 23.0% |
| Adaptive Shift | 74 | 48.6% | 8.1% |
| Countermeasure | 70 | 68.6% | 34.3% |
| Dragonfire | 116 | 73.3% | 27.6% |
| Dragonscale | 95 | 78.9% | 23.2% |
| Tyrant's Roar | 102 | 52.0% | 15.7% |
| Phantom Ward | 57 | 82.5% | 29.1% |
| Spirit Silence | 88 | 79.5% | 23.5% |
| Mind Fog | 74 | 74.3% | 56.9% |

Shadow Feint, Flame Blade and Spell Shield are earlier cards shown for reference.

## New characters

| Character | Strength | Total | Random: duel win (n) | acted | decisive | Greedy: duel win (n) | Synergy: duel win (n) | Synergy: decisive |
|---|---|---|---|---|---|---|---|---|
| Dawn Acolyte | WEAK | 21 | 58.0% (407) | 25.6% | 4.9% | 53.6% (999) | 52.7% (715) | 9.2% |
| Halo Guard | WEAK | 21 | 57.8% (431) | 18.6% | 3.7% | 52.6% (919) | 47.6% (687) | 4.2% |
| Sunlit Lancer | WEAK | 21 | 54.4% (136) | 13.2% | 3.7% | 45.9% (381) | 46.4% (261) | 7.7% |
| Star Pilgrim | WEAK | 21 | 64.4% (435) | 70.3% | 10.6% | 50.8% (860) | 32.2% (721) | 5.8% |
| Choir Herald | STRONG | 18 | 43.8% (153) | 79.1% | 13.7% | 23.5% (17) | 59.1% (66) | 48.5% |
| Mercy Cleric | MODERATE | 19 | 51.0% (471) | 96.8% | 17.9% | 43.9% (98) | 66.3% (383) | 29.8% |
| Lumen Priestess | MODERATE | 19 | 41.2% (170) | 11.8% | 2.9% | 44.1% (59) | 50.0% (114) | 6.1% |
| Temple Keeper | MODERATE | 20 | 51.6% (153) | 59.5% | 8.5% | 59.3% (123) | 53.3% (167) | 20.4% |
| Hope Bearer | MODERATE | 19 | 42.9% (466) | 39.5% | 10.5% | 55.6% (72) | 48.2% (334) | 11.1% |
| Seraph Blade | MODERATE | 19 | 52.3% (109) | 94.5% | 13.8% | 39.0% (59) | 65.3% (101) | 30.7% |
| Sanctum Guardian | STRONG | 17 | 36.8% (492) | 96.3% | 16.9% | 100.0% (2) | 66.7% (147) | 40.8% |
| Dawn Valkyrie | STRONG | 18 | 42.6% (141) | 29.8% | 11.3% | 26.7% (15) | 41.9% (62) | 25.8% |
| Radiant Archon | STRONG | 18 | 43.2% (155) | 100.0% | 22.6% | 55.6% (18) | 50.9% (55) | 34.0% |
| Seraphim | EXCEPTIONAL | 16 | 53.8% (145) | 98.6% | 46.0% | 100.0% (2) | 54.8% (42) | 42.5% |
| Aurora Empress | EXCEPTIONAL | 16 | 52.1% (117) | 98.3% | 31.6% | 0.0% (2) | 53.6% (28) | 32.1% |
| Scrap Drone | WEAK | 21 | 60.7% (410) | 75.6% | 15.6% | 51.3% (920) | 43.6% (695) | 16.4% |
| Rivet Trooper | WEAK | 21 | 68.2% (132) | 30.3% | 5.3% | 44.6% (354) | 43.5% (283) | 3.5% |
| Gear Scout | WEAK | 21 | 49.4% (474) | 33.3% | 5.7% | 43.7% (886) | 47.9% (610) | 19.0% |
| Steam Golem | WEAK | 21 | 61.5% (130) | 18.5% | 3.1% | 53.3% (368) | 45.8% (273) | 1.5% |
| Signal Relay | WEAK | 21 | 56.8% (139) | 20.9% | 1.4% | 45.0% (249) | 58.0% (262) | 20.6% |
| Logic Core | MODERATE | 20 | 49.7% (449) | 52.6% | 11.1% | 41.5% (207) | 52.3% (348) | 17.2% |
| Power Converter | MODERATE | 19 | 43.0% (158) | 36.1% | 5.1% | 46.2% (26) | 44.0% (84) | 20.2% |
| Sentry Turret | MODERATE | 20 | 48.6% (467) | 30.6% | 13.3% | 39.8% (274) | 42.7% (377) | 9.0% |
| Field Engineer | MODERATE | 19 | 46.3% (134) | 41.8% | 13.4% | 15.6% (32) | 33.7% (89) | 14.6% |
| Signal Jammer | MODERATE | 20 | 56.4% (133) | 69.9% | 10.5% | 55.4% (112) | 52.9% (140) | 21.4% |
| Tactical Analyzer | MODERATE | 19 | 47.4% (135) | 54.8% | 10.4% | 36.6% (41) | 27.2% (92) | 16.3% |
| Assimilator | STRONG | 18 | 50.0% (138) | 69.6% | 24.6% | 50.0% (4) | 25.0% (52) | 21.2% |
| Siege Frame | STRONG | 18 | 37.7% (422) | 68.0% | 18.0% | 60.0% (10) | 47.5% (181) | 22.7% |
| Omega Prototype | EXCEPTIONAL | 16 | 52.0% (152) | 97.4% | 42.8% | – | 66.7% (60) | 50.0% |
| Colossus Zero | EXCEPTIONAL | 16 | 41.4% (145) | 97.9% | 26.9% | – | 69.2% (26) | 53.8% |
| Ember Hatchling | WEAK | 21 | 48.3% (447) | 36.7% | 2.9% | 42.1% (913) | 53.2% (678) | 8.8% |
| Drake Rider | WEAK | 21 | 51.0% (147) | 36.7% | 4.1% | 66.0% (338) | 60.1% (268) | 11.6% |
| Scale Guard | WEAK | 21 | 58.5% (472) | 26.7% | 4.4% | 53.5% (1078) | 41.2% (708) | 7.1% |
| Sky Wyrmling | WEAK | 21 | 63.2% (185) | 31.9% | 7.6% | 47.5% (354) | 39.9% (268) | 15.3% |
| Hoard Keeper | WEAK | 21 | 54.7% (161) | 26.1% | 5.6% | 44.3% (393) | 48.4% (314) | 11.1% |
| Flame Wyvern | MODERATE | 19 | 43.0% (516) | 88.6% | 14.9% | 39.3% (84) | 50.8% (315) | 17.8% |
| Arena Drake | MODERATE | 20 | 63.8% (138) | 60.1% | 15.9% | 68.6% (121) | 60.8% (166) | 25.3% |
| Bronze Dragon | MODERATE | 19 | 38.8% (423) | 71.2% | 13.7% | 43.3% (97) | 50.8% (303) | 12.2% |
| Jade Serpent | MODERATE | 20 | 52.9% (157) | 40.8% | 11.5% | 46.3% (134) | 43.4% (166) | 12.0% |
| Ash Wyrm | MODERATE | 19 | 38.2% (165) | 20.0% | 3.0% | 50.6% (89) | 43.9% (123) | 13.0% |
| Blood Drake | MODERATE | 19 | 41.7% (144) | 32.6% | 1.4% | 57.9% (57) | 58.5% (106) | 18.9% |
| Sky Tyrant | STRONG | 18 | 35.1% (539) | 100.0% | 14.5% | 72.7% (11) | 61.6% (177) | 32.2% |
| Elder Wyrm | STRONG | 17 | 49.4% (154) | 100.0% | 27.3% | 0.0% (4) | 51.4% (70) | 24.3% |
| Ancient Dragon | EXCEPTIONAL | 15 | 54.4% (158) | 97.5% | 36.7% | – | 39.3% (28) | 25.0% |
| Dragon Emperor | EXCEPTIONAL | 16 | 57.7% (163) | 93.9% | 36.8% | – | 60.9% (46) | 39.1% |
| Will-o'-Wisp | WEAK | 21 | 57.2% (432) | 28.5% | 12.1% | 61.5% (936) | 68.6% (719) | 31.3% |
| Mist Maiden | WEAK | 21 | 61.8% (456) | 23.2% | 6.6% | 49.2% (916) | 47.5% (686) | 5.1% |
| Fox Spirit | WEAK | 21 | 76.7% (172) | 98.8% | 16.3% | 50.8% (327) | 45.8% (240) | 21.3% |
| Whispering Shade | WEAK | 21 | 63.5% (137) | 9.5% | 0.7% | 49.1% (330) | 45.7% (256) | 2.3% |
| Dream Walker | WEAK | 21 | 54.1% (414) | 16.2% | 1.9% | 45.1% (1082) | 50.3% (712) | 0.3% |
| Phantom Dancer | MODERATE | 20 | 47.5% (446) | 36.5% | 12.6% | 56.5% (230) | 55.3% (421) | 24.2% |
| Mirror Spirit | MODERATE | 19 | 50.7% (471) | 98.3% | 18.3% | 62.9% (62) | 53.6% (250) | 27.8% |
| Spirit Medium | MODERATE | 19 | 51.0% (147) | 94.6% | 13.6% | 41.2% (34) | 47.9% (96) | 19.8% |
| Yurei | MODERATE | 19 | 37.4% (139) | 25.9% | 7.9% | 47.9% (73) | 41.8% (110) | 6.4% |
| Moon Hare | MODERATE | 19 | 43.7% (142) | 40.8% | 15.5% | 78.1% (64) | 61.6% (112) | 11.6% |
| Grand Illusionist | STRONG | 18 | 32.3% (133) | 97.0% | 44.3% | 60.0% (10) | 63.2% (76) | 48.6% |
| Wind Kami | STRONG | 18 | 39.8% (171) | 95.3% | 13.5% | 14.3% (14) | 72.3% (83) | 33.7% |
| Shapeshifter | STRONG | 17 | 54.1% (135) | 97.0% | 31.9% | 0.0% (6) | 54.5% (44) | 40.9% |
| Nine-Tailed Fox | EXCEPTIONAL | 16 | 41.9% (136) | 98.5% | 36.0% | 100.0% (2) | 55.2% (29) | 63.0% |
| Spirit Sovereign | EXCEPTIONAL | 16 | 39.6% (149) | 100.0% | 13.8% | – | 52.0% (25) | 47.8% |
