# Wave 2 simulation findings

> **Approved development content (owner, 2026-12-12).** These findings were measured on the content
> the owner then approved unchanged (content hash `c47a7e5c4843…`); the committed reports carry the
> proposal title they were run under. Bots played these sets: their numbers point at cards and
> combinations for **human playtesting** and are not balance decisions. Before approval the new
> content was refined within the wave by the content-wave process (specification 0.2 and 19); the
> approved Wave 1 content was **not** changed. Comprehensive balancing remains E10 work; the open
> items are on the [E7 and E10 review backlog](final-review.md#e7-and-e10-review-backlog-owner-2026-12-12).

## Run

| Setting | Value |
|---|---|
| Content | cumulative development pack `dev-e5-wave2` (eight factions), content hash `c47a7e5c4843…` |
| Command | `./mvnw test -Dtest=Wave2Simulation -Dsimulation.wave2.seeds=2000 -Djacoco.skip=true` |
| Master seed | 20261211 (`Wave2Simulation.DEFAULT_MASTER_SEED`) |
| Sets | 2,000 seeds × 18 sets = 36,000 Quick Duels (six strategy pairings) |
| Decks | per seat world one of: the ready deck (four new factions), a partnership duo (one of the nine available partnerships, 11 + 10), a non-partner duo, a quad of four random factions (6 + 5 + 5 + 5), a random 21 of 120 |
| Strategies | `v3-random`, `v3-greedy`, `v3-synergy` (unchanged from Wave 1; see the CPU limits below) |
| Full reports | [final](simulation/report-2000-seeds.md) · [first proposal](simulation/first-proposal-report-2000-seeds.md) · [Wave 1 reference rerun](simulation/wave1-reference-report-2000-seeds.md) (`Wave1Simulation`, 2,000 seeds, master seed 20261209, pack `dev-e5-wave1` unchanged) |

Columns as in Wave 1: *duel win* is the win rate of the duels a card was played in; *acted* is the
share of those duels in which its ability changed something in the log; *decisive* is the share in
which removing the ability (same commitments, same random outcomes) changes the winner. Win rates
are associations shaped by when the bots play a card, not causal effects.

## Reading the bots: known CPU limits

- **Stance rule.** `v3-greedy` and `v3-synergy` play the stance of the fighter's highest *printed*
  stat (ties: Attack, then Defense). Fighters with one high stat (especially DEF-heavy Knights and
  Undead, whose Defense counters the many Attack-stance fighters) gain, and even-statted fighters
  (most Samurai) lose: their doubled stat is about 7 against an attacker's 9. Abilities that change
  stats after the choice (Shogun, Lich, Beast King) are not seen by the rule. No bot predicts the
  opponent's stance, so Samurai counter tools (Sword Saint, Blossom Duelist, Focused Strike, the
  Samurai counter-bonus synergies) are worth less in bot play than against a human.
- **No chain or order planning.** `v3-synergy` plays the fighter with the strongest synergies now; it
  never saves a fighter to complete a chain or a battle-order condition later, so the two- and
  three-faction chains (0.3% of side-duels) and order-dependent abilities (Echo Blade, Howling Warg,
  Sabertooth, Crypt Guard) are under-used.
- **Magic timing.** `v3-greedy` spends magic at once and `v3-random` at random; conditional
  amplifiers (Pact Broker, Necro Acolyte) and the curse-conditioned Shade Cultist depend on it.
- **Random play** (`v3-random`) removes the stance bias but plays every card in a random stance, which
  penalises stance-conditioned and low-total cards (Woolly Mammoth, Twin Sword Ronin, all exceptional
  cards). Under random play the strength classes keep the Wave 1 shape: WEAK 61.1% (Wave 1 62.5%),
  MODERATE 47.2% (47.3%), STRONG 44.4% (45.3%), EXCEPTIONAL 38.5% (42.5%).

## Summary

1. **The engine and content hold.** Every set kept the locked rules (the harness checks its
   invariants on every set), all 60 new abilities act in bot games (lowest: Revenant 8.5%, which
   needs two lost duels in a row), and every new faction magic card is decisive in 11–27% of the
   duels it is committed in (Wave 1 faction cards 7–45% in the same run).
2. **The new factions sit inside the Wave 1 spread.** Under random play: Samurai 49.3%, Demon
   49.8%, Undead 52.4%, Beast 46.2%, against Wave 1's 44.0–54.1% in the same run. Under the
   stance-biased bots Undead (59.2% greedy, 53.4% synergy) follows the Knights (59.4%, 64.8%), and
   Samurai trail (44.8%, 42.7%): both are the stance rule above, not a card outlier.
3. **The approved Wave 1 content is unchanged** (`Wave2PackTest` compares every Wave 1 definition
   byte for byte); its factions move by at most four points with the larger field, the same
   direction for every strategy (Pirate 49.2% → 53.1% under random play, Mage 46.7% → 44.0%).
4. **Synergy structure behaves like Wave 1.** Partnerships win 63.7% of side-duels under random play
   (Wave 1 61.4%), same-faction pairs 62.3% (59.0%), cross pairs 56.3% (55.7%), tier II 62.7%
   (59.2%). Tier III and five-of-one rosters remain the strongest roster plan in synergy self-play
   (78.9% of sets; Wave 1 75.2%): the Wave 1 R3 concern carries over unchanged and is still for the
   owner's separate R3 decision.
5. **Eight factions dilute mixed rosters.** In synergy self-play 2+1+1+1 rosters win 14.7% of sets
   (Wave 1 25.0%): with more factions a scattered draft completes fewer tiers and partnerships. This
   is a deck-building signal, not a card problem.

## Faction comparison (duel win rate when played)

| Faction | random W1 | random W2 | greedy W1 | greedy W2 | synergy W1 | synergy W2 |
|---|---|---|---|---|---|---|
| Ninja | 51.9% | 54.1% | 46.6% | 48.8% | 44.3% | 45.3% |
| Pirate | 49.2% | 53.1% | 46.5% | 51.9% | 48.8% | 50.9% |
| Knight | 52.1% | 51.1% | 59.8% | 59.4% | 62.1% | 64.8% |
| Mage | 46.7% | 44.0% | 47.2% | 46.6% | 45.6% | 46.7% |
| **Samurai** | – | 49.3% | – | 44.8% | – | 42.7% |
| **Demon** | – | 49.8% | – | 44.2% | – | 47.9% |
| **Undead** | – | 52.4% | – | 59.2% | – | 53.4% |
| **Beast** | – | 46.2% | – | 46.3% | – | 52.1% |

W1 = the Wave 1 reference rerun (`dev-e5-wave1` alone); W2 = the final Wave 2 run. Spread under random
play: Wave 1 alone 5.4 points, eight factions 10.1 (the low end is Wave 1's Mage).

| Synergy (side-duels, random self-play) | Wave 1 rate | Wave 1 win | Wave 2 rate | Wave 2 win |
|---|---|---|---|---|
| tier I | 38.2% | 48.3% | 35.4% | 48.2% |
| tier II | 37.8% | 59.2% | 35.1% | 62.7% |
| tier III | 1.4% | 80.7% | 1.1% | 73.8% |
| partnership | 21.5% | 61.4% | 18.0% | 63.7% |
| pair same-faction | 18.6% | 59.0% | 17.6% | 62.3% |
| pair cross-faction | 16.1% | 55.7% | 16.8% | 56.3% |
| chain 1-faction | 5.5% | 70.6% | 5.3% | 71.3% |

## Refinements made before approval

The first proposal (content hash `90bf6b3f2925…`, [report](simulation/first-proposal-report-2000-seeds.md))
was measured with the same seeds, decks and strategies. Two iterations changed only new Wave 2
content, kept every card in its strength band and every ability within two effect components, and
stopped once the remaining outliers were explained by the bots (the task asks not to chase perfect
balance):

| Card | First proposal | Proposal now | Reason (first proposal → now, random / synergy self-play) |
|---|---|---|---|
| Alpha Wolf | +5 power with ≥ 4 Beasts drafted | with ≥ 3 Beasts | acted in 5.5% of its duels; 26.1% → 32.1%, 40.4% → 61.1% |
| Necro Acolyte | if behind: amplify own magic +2 | unless ahead: ATK +2 and amplify +2 | acted 7.5% and was decisive 0.9%; 35.7% → 50.7% random |
| Pact Broker | with magic: amplify +3, DEF −1 | ATK +2, DEF −1; with magic: amplify +2 | decisive 2.5%; 42.6% → 48.1% random |
| Venom Serpent | if opposing printed ATK ≥ 8 | ≥ 7 | acted 28% → 62%; 47.1% → 52.1% random |
| Yumi Archer | if opposing printed DEF ≤ 5 | ≤ 6 | acted 37% → 70%; 42.4% → 51.9% random |
| Sabertooth | previous stance Attack **and** chose Attack | previous stance Attack | acted 7.0% → 14.6% |
| Howling Warg | ATK +2 after a Pirate or Beast | ATK +3 | 36.0% random with a rarely met order condition |
| Kensei | 6 / 4 / 5 (15) | 7 / 4 / 5 (16) | 36.8% → 46.4% random, still EXCEPTIONAL |
| Shogun | 5 / 6 / 5; ATK +1 per Samurai | 6 / 5 / 5; ATK +1, +1 per Samurai | Attack is now its highest printed stat (the bots' stance) and it is not empty outside Samurai rosters; 35.2% → 38.0% random, 21.2% → 37.9% synergy (n = 58) |
| Skeleton Sentry | 6 / 9 / 6 | 6 / 8 / 7 | DEF-heavy WEAK card at 65.6% / 70.0% / 75.2%; now 65.7% / 70.5% / 75.2%, kept under observation |
| Crypt Guard | 6 / 9 / 7 (22) | 7 / 8 / 7 (22) | same stance effect; 60.7% → 60.1% random, 60.7% → 54.1% synergy |
| Grey Wolf | 8 / 6 / 8 | 9 / 6 / 7 | Beast identity (raw strength); greedy 31.9% → 43.8% |
| Hunting Panther | 7 / 5 / 7 | 8 / 5 / 6 | its Attack stance is the one that counters the Speed opponents it hunts |
| Perfect Parry (magic) | cancel opposing counter bonus; own counter bonus +2 | cancel opposing counter bonus; ATK +2 | 45.1% win when committed, decisive 9.8% → 60.7% and 25.7%; also removes Perfect Parry's own +2 from the counter-bonus stack seen in the Duel Lab (S3); other combinations can still reach +10 (final review, stacking item 3) |
| Demon Legion III | ATK +2, opposing DEF −2 | ATK +1, opposing DEF −2 | four stat points broke the approved 1 / 2 / 3 tier progression |
| Undead Horde III | DEF +2, opposing ATK −2 | DEF +1, opposing ATK −2 | same |

## Candidates for human playtesting (not changed)

| Card | Observation | Why it was left |
|---|---|---|
| Woolly Mammoth (STRONG) | 26.3% random, 94.8% synergy (n = 97) | ATK × 1.5 only in Attack stance: the bots always attack with it and are never punished, a human opponent predicts it and defends. Same pattern as the approved Lionheart (60% / 90%) |
| Twin Sword Ronin (STRONG) | 36.0% random, 61.5% synergy | Attack-only bonus; same pattern |
| Skeleton Sentry, Grave Digger (WEAK, Undead) | 66–75% in the stance-biased bots | DEF-heavy WEAK cards like the approved Shield Maiden and Reef Warden; a human answers Defense with Speed |
| Shogun, Lich, Archfiend (EXCEPTIONAL) | 38.0%, 28.1%, 29.2% random | the known low-total pattern of exceptional cards under random stances (Wave 1 exceptional 42.5%); Shogun is a five-Samurai formation card (ATK +6, stance lock) that bots rarely draft around; all three do better in synergy self-play (37.9%, 70.6%, 64.7%, small samples) |
| Venom Serpent, Yumi Archer, Oath Duelist, Pact Broker, Necro Acolyte, Shade Cultist | 16–34% in synergy self-play | even stats or conditional abilities that the stance and magic rules of the bots cannot use; around 50% under random play |
| Revenant | acted 8.5% | a deliberate last-resort card (two lost duels in a row) |
| Samurai as a faction | 42.7–49.3% | the counter-based identity needs stance prediction, which no current bot does; the Duel Lab scenarios S1–S4 and X1 show it working in hand-set duels |
| Five-of-one rosters | 78.9% of sets in synergy self-play | the Wave 1 R3 question, unchanged; Wave 2 tiers follow the approved progression |

## Faction magic (random self-play)

| Card | Committed | Side wins | Decisive |
|---|---|---|---|
| Perfect Parry | 257 | 60.7% | 25.7% |
| Focused Strike | 118 | 55.1% | 11.0% |
| Unwavering Blade | 109 | 65.1% | 18.3% |
| Blood Pact | 152 | 63.2% | 21.7% |
| Hex of Ruin | 246 | 71.1% | 26.8% |
| Damnation | 149 | 69.1% | 23.8% |
| Grave Chill | 134 | 67.9% | 20.1% |
| Raise the Fallen | 258 | 63.2% | 20.2% |
| Deathless | 144 | 65.3% | 10.7% |
| Feral Rage | 274 | 61.3% | 26.6% |
| Pack Call | 106 | 65.1% | 19.8% |
| Savage Bite | 122 | 70.5% | 16.4% |

For comparison in the same run: Flame Blade (the +3 anchor) 63.0% and 18.5%; Wave 1 faction cards
42–81% and 7–45%. Focused Strike is the weakest new card in bot play because its +4 needs a counter,
which no bot plans for.
