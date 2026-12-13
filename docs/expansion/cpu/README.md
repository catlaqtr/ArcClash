# E7 CPU opponents: algorithms, personalities and measurements

> Development content, implemented 2026-12-12 on `feature/e7-advanced-cpu` and awaiting the owner's review. The
> design is ADR-0010 and the plan is `docs/plans/expansion-e7-advanced-cpu.md`; the 24 decks are in
> `../content/cpu-decks.md`. All numbers here are measurements on development content with
> development strategies; they are not balance evidence and changed no content.

Files in this folder:
- `evaluation.md`: the `CpuLadderSimulation` report (500 seeds per match, about 2,000 sets).
- `latency.md` (every decision of complete sets) and `latency-cputurns.md` (the `CpuTurns` path
  from stored rows at duel 1): the latency benchmarks.
- `latency-http.md`: round trips of the match commands through HTTP and PostgreSQL on the local
  Docker stack, measured with `http_latency.py`.

## Difficulties

Every difficulty receives the same views: the CPU's own deck, offers, roster, magic and history;
the public collection, events and score; and the opponent's resolved duels. Difficulty comes only
from the reasoning: no difficulty gets a stat bonus, an extra resource, hidden information or a
different rule.

| Difficulty | How it decides |
|---|---|
| **Beginner** | Mostly random legal choices: a fighter weighted mildly by strength, its strongest stance 60% of the time, magic about one duel in five; random draft (mildly by stat total), magic and events. |
| **Easy** | Greedy for its own immediate Duel Power. Each legal fighter, stance and magic is resolved on the real engine against a neutral opponent, and the highest own power is played. Drafts the highest total; chooses the event that most raises its best power. |
| **Normal** | Plays against plausible opponents. Each legal action is resolved against the 6 most plausible opponent fighters from the public collection (weighted by revealed factions and partnerships) in every stance. It values the next duel's pair or chain, times magic by the score and remaining duels, and drafts for stats plus synergy potential, ability strength and stance coverage. |
| **Hard** | An opponent model from revealed information. It scores against the 10 most plausible opponent fighters, each in all three stances weighted by the revealed tendencies: how often the opponent played its fighter's peak-stat stance, plus its stance habits. Every action is scored on the real engine (suppression, protection, redirection and random events included) by weighted win probability and margin. It plans pairs and chains over its remaining fighters, keeps strength for later duels, and holds magic unless it clearly helps or the set is on the line. Events and magic selection are evaluated the same way. |
| **Expert** | Hard's judgement, deeper and looking ahead. It scores against 20 modelled fighters and shortlists 5 fighter-and-magic candidates. Each candidate plays out the rest of the set in 16 sampled hidden worlds: opponent rosters and magic consistent with what was revealed, drawn from the public collection with a focus faction. The set-win rate adjusts Hard's utility. The stance is mixed: a blend of the best response to the model (trusted more with every observed duel) and an approximate equilibrium of the 3×3 stance game, so it is hard to read. Drafts, magic and events as Hard. |

Budgets are counts (`Budget.STANDARD`), never time; every random number comes from the match's
injected `RandomSource`, so a seed reproduces every decision.

## Personalities

A personality is a bounded weight profile over the same scoring: it changes the style, never the
tier, and every personality samples among near-equal options.

| Personality | Profile |
|---|---|
| **Aggressive** | Attack stance bias; offensive magic (enhancement, strike, curse, theft) weighted up; events that raise attack; risk-seeking; plays its strongest fighters early; drafts towards ATK. |
| **Defensive** | Defense stance bias; protection and negation weighted up; holds magic longer; avoids high-risk events; risk-averse; saves strength for later; drafts towards DEF. |
| **Tactical** | Trusts its prediction of your stance and fighter most (prediction trust 1.4); values stance and answer magic; low temperature; slight Speed lean. |
| **Combo Specialist** | Synergy weight 1.7: drafts and orders fighters for tiers, partnerships, pairs and chains; values amplification. |
| **Gambler** | Seeks variance: high-risk events, random-effect magic, bold guesses; the highest temperature (least predictable); trusts its predictions least. |
| **Adaptive** | Balanced; shifts towards whatever counters your revealed habits (prediction trust 1.15). |

## Measurements (summary; every table with its intervals is in `evaluation.md`)

Each matchup was about 2,000 sets on the 24 CPU decks, with seats, draft worlds and decks
mirrored. The ± values are 95% intervals.

**Ladder (Adaptive)** — set win of the first named:

| | Beginner | Easy | Normal | Hard |
|---|---|---|---|---|
| **Easy** | 82.7% ± 2.2 | | | |
| **Normal** | | 63.0% ± 2.6 | | |
| **Hard** | | 64.1% ± 2.7 | 55.7% ± 2.5 | |
| **Expert** | | | 59.9% ± 2.5 | 52.2% ± 2.3 (not separated) |

- Every step is separated except Expert against Hard. Expert's edge over Hard is small: about +2
  points, with the interval reaching 50%. Expert beats Normal by more than Hard does (59.9% against
  55.7%).
- The same ordering holds in each personality. Expert against Hard is separated for Combo (52.6%)
  and Gambler (54.6%); for Aggressive, Defensive and Tactical it is not separated (50.7–52.1%).
- **Normal against `v3-greedy-power`:** 57.1% ± 2.7, the acceptance criterion of spec 12.6.
  Easy loses to it (43.4%): greedy power is Easy's greedy idea measured against a typical
  opponent (so curses count) with a magic selection by gain.
- **Against `dev-basic-v3`,** the E4 development CPU: Beginner 50.4%, Easy 84.3%, Normal
  90.5%, Hard 90.4%, Expert 91.0%.

**Decision quality against `v3-greedy-power`** (Beginner → Expert):
- own stance counters: 31% → 27% → 33% → 37% → 34%;
- countered: 31% → 26% → 23% → 21% → 22%;
- chain active in duels 3+: 19% → 26% → 36% → 43% → 44%;
- the event chooser wins: 22% → 47% → 57% → 61% → 60%;
- largest faction drafted: 2.9 → 2.8 → 3.2 → 3.4 → 3.4;
- magic used per set: 0.6 for Beginner, about 2.0 from Normal up.

**Personalities (Hard):** they are distinguishable in style and close in strength (60–65% against
greedy-power).
- Stance mix: Aggressive submits Attack 59%, Defensive submits Defense 47%, Tactical has the
  most Speed (20%).
- Chains: Combo has the most active chains (48.5%), Gambler the fewest (38.1%) and the largest
  share of high-risk events when choosing (22.8%). Defensive chooses high-risk events least (10.3%),
  commits magic in duel 1 least often (92.4%), and drafts the most mixed rosters after Gambler.
- Tactical, Combo, Gambler and Adaptive have similar stance mixes (total-variation distance
  0.01–0.06). They differ in prediction trust, synergy, event and magic choices, which these
  aggregates show only partly.

**Fairness and reproducibility:**
- In Hard Adaptive self-play, seat 1 wins 49.4% ± 1.7.
- Every faction's four decks stay within about 44–55%; Knight, Pirate and Samurai decks are the
  lowest at about 44%.
- The countermeasure (37.9%) and gambit (39.9%) archetypes are the weakest, and relay and concord
  (about 56%) the strongest.
- A replay with the same seeds gives identical sums, and the 30 strategies reproduce 240
  golden sets.

**Latency** (p95, single-threaded decision, every decision of complete sets; targets
20/20/20/100/300 ms): Beginner 0.08, Easy 0.38, Normal 5.8, Hard 9.4, Expert 22.4 ms.
- Through `CpuTurns` at duel 1: Normal 5.6, Hard 8.7, Expert 21.6 ms.
- Complete HTTP round trips on the local Docker stack: every command at every difficulty is at
  most 79 ms p95 (Expert's magic selection, which includes its duel-1 commitment).
- Creating a match takes 22–50 ms p95 at every difficulty. That is match setup and storage; the
  CPU's first pick is under 0.2 ms.

**E7/E10 backlog concerns, measured** (Hard Adaptive self-play, record only):
- **Rosters:** same-faction rosters (4–5 of one faction) win 54.2% ± 4.5, while mixed rosters
  (at most 2 per faction, rare: n = 92) win 31.5% ± 11.2.
- **Stances:** final stance shares are Attack 42%, Defense 36% and Speed 22%; their win rates
  are 52%, 48% and 50%. The Defense bias of earlier waves is not reproduced by these CPUs; Speed is
  underplayed.
- **Chains:** a chain is active in 44.5% of duels 3+. The three cross-faction chains planned into
  the cascade decks are rare: Ghost in the Machine 1, Arcane Ambush 4 and Holy Crusade 4
  activations in 2,000 sets.
- **Magic by category** (win rate of the committing side): enhancement 59%, negation 54%,
  protection 50%, curse 46%, strike 44%, theft 43%. Answer cards are not yet played well by the CPU.
- **Pack Call** wins 64.7% ± 15.8 (n = 68). **Titan's Forge** chooser wins 53.3% ± 11.4.
- **Counters:** the bonus when countering averages 4.30 ± 0.06 (a little stacking above +4).
- **Faction events:** the favoured fighter wins 68.4% ± 7.0 when only one side's fighter is
  favoured.
- **Event choice:** the event chooser wins 53.2% ± 2.1 (by category 48–55%).
- **Deliberate loss:** after losing duel 1, a side wins the set 27.5% ± 3.5. Losing duel 1 on
  purpose to choose an event is not profitable.
