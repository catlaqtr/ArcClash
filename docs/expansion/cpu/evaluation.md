# E7 CPU evaluation

> Measurement only (CLAUDE.md): no content is changed because of these numbers. Development pack `dev-e5-wave4` (fd2e747e0752), both seats playing one of the 24 CPU decks drawn per draft world. 500 seeds per match, master seed 2026121207; each seed plays both draft worlds with both seat assignments (4 sets; 2 in self-play). Intervals are cluster-robust 95% intervals with the seed as the cluster. Reproducible: yes (the first match replayed with the same seeds gave identical sums).

## Difficulty ladder (Adaptive personality)

| Match | Sets | Set win of the first | Duel win | Verdict |
|---|---|---|---|---|
| cpu2-easy-adaptive vs cpu2-beginner-adaptive | 2000 | 82.7% ± 2.2 | 74.3% ± 1.5 | better (interval above 50%) |
| cpu2-normal-adaptive vs cpu2-easy-adaptive | 2000 | 63.0% ± 2.6 | 56.9% ± 1.3 | better (interval above 50%) |
| cpu2-hard-adaptive vs cpu2-normal-adaptive | 2000 | 55.7% ± 2.5 | 53.5% ± 1.1 | better (interval above 50%) |
| cpu2-expert-adaptive vs cpu2-hard-adaptive | 2000 | 52.3% ± 2.3 | 51.3% ± 1.0 | better (interval above 50%) |
| cpu2-expert-adaptive vs cpu2-normal-adaptive | 2000 | 60.9% ± 2.5 | 55.9% ± 1.2 | better (interval above 50%) |
| cpu2-hard-adaptive vs cpu2-easy-adaptive | 2000 | 64.1% ± 2.7 | 58.7% ± 1.4 | better (interval above 50%) |

## Every difficulty against the existing development strategies (dev-basic-v3 is the E4 development CPU)

| Match | Sets | Set win of the first | Duel win | Verdict |
|---|---|---|---|---|
| cpu2-beginner-adaptive vs dev-basic-v3 | 2000 | 50.4% ± 2.8 | 50.4% ± 1.4 | not separated |
| cpu2-beginner-adaptive vs v3-random | 2000 | 60.1% ± 2.9 | 55.4% ± 1.4 | better (interval above 50%) |
| cpu2-beginner-adaptive vs v3-greedy | 2000 | 35.3% ± 2.9 | 39.6% ± 1.5 | **worse** (interval below 50%) |
| cpu2-beginner-adaptive vs v3-synergy | 2000 | 18.4% ± 2.3 | 30.4% ± 1.4 | **worse** (interval below 50%) |
| cpu2-beginner-adaptive vs v3-greedy-power | 2000 | 13.2% ± 2.0 | 21.2% ± 1.5 | **worse** (interval below 50%) |
| cpu2-easy-adaptive vs dev-basic-v3 | 2000 | 84.3% ± 2.1 | 75.2% ± 1.4 | better (interval above 50%) |
| cpu2-easy-adaptive vs v3-random | 2000 | 87.9% ± 1.9 | 78.0% ± 1.4 | better (interval above 50%) |
| cpu2-easy-adaptive vs v3-greedy | 2000 | 71.2% ± 2.6 | 64.7% ± 1.4 | better (interval above 50%) |
| cpu2-easy-adaptive vs v3-synergy | 2000 | 55.9% ± 2.9 | 55.9% ± 1.3 | better (interval above 50%) |
| cpu2-easy-adaptive vs v3-greedy-power | 2000 | 43.4% ± 2.5 | 45.6% ± 1.2 | **worse** (interval below 50%) |
| cpu2-normal-adaptive vs dev-basic-v3 | 2000 | 90.5% ± 1.7 | 80.1% ± 1.4 | better (interval above 50%) |
| cpu2-normal-adaptive vs v3-random | 2000 | 92.4% ± 1.6 | 82.0% ± 1.4 | better (interval above 50%) |
| cpu2-normal-adaptive vs v3-greedy | 2000 | 82.5% ± 2.2 | 72.0% ± 1.4 | better (interval above 50%) |
| cpu2-normal-adaptive vs v3-synergy | 2000 | 71.0% ± 2.6 | 64.1% ± 1.3 | better (interval above 50%) |
| cpu2-normal-adaptive vs v3-greedy-power | 2000 | 57.1% ± 2.7 | 53.1% ± 1.3 | better (interval above 50%) |
| cpu2-hard-adaptive vs dev-basic-v3 | 2000 | 90.4% ± 1.7 | 80.3% ± 1.3 | better (interval above 50%) |
| cpu2-hard-adaptive vs v3-random | 2000 | 92.4% ± 1.6 | 82.3% ± 1.4 | better (interval above 50%) |
| cpu2-hard-adaptive vs v3-greedy | 2000 | 82.8% ± 2.3 | 73.1% ± 1.5 | better (interval above 50%) |
| cpu2-hard-adaptive vs v3-synergy | 2000 | 72.5% ± 2.5 | 65.9% ± 1.3 | better (interval above 50%) |
| cpu2-hard-adaptive vs v3-greedy-power | 2000 | 62.3% ± 2.7 | 56.0% ± 1.3 | better (interval above 50%) |
| cpu2-expert-adaptive vs dev-basic-v3 | 2000 | 90.4% ± 1.6 | 80.8% ± 1.3 | better (interval above 50%) |
| cpu2-expert-adaptive vs v3-random | 2000 | 92.5% ± 1.5 | 82.7% ± 1.3 | better (interval above 50%) |
| cpu2-expert-adaptive vs v3-greedy | 2000 | 86.1% ± 1.9 | 74.3% ± 1.4 | better (interval above 50%) |
| cpu2-expert-adaptive vs v3-synergy | 2000 | 71.0% ± 2.6 | 64.2% ± 1.3 | better (interval above 50%) |
| cpu2-expert-adaptive vs v3-greedy-power | 2000 | 63.8% ± 2.6 | 56.7% ± 1.3 | better (interval above 50%) |

## Progression in every personality

| Match | Sets | Set win of the first | Duel win | Verdict |
|---|---|---|---|---|
| cpu2-easy-aggressive vs cpu2-beginner-aggressive | 2000 | 80.8% ± 2.3 | 72.9% ± 1.5 | better (interval above 50%) |
| cpu2-normal-aggressive vs cpu2-easy-aggressive | 2000 | 62.5% ± 2.6 | 57.2% ± 1.3 | better (interval above 50%) |
| cpu2-hard-aggressive vs cpu2-normal-aggressive | 2000 | 60.9% ± 2.4 | 55.5% ± 1.1 | better (interval above 50%) |
| cpu2-expert-aggressive vs cpu2-hard-aggressive | 2000 | 53.6% ± 2.2 | 52.1% ± 1.0 | better (interval above 50%) |
| cpu2-easy-defensive vs cpu2-beginner-defensive | 2000 | 83.1% ± 2.2 | 74.6% ± 1.5 | better (interval above 50%) |
| cpu2-normal-defensive vs cpu2-easy-defensive | 2000 | 60.8% ± 2.7 | 55.8% ± 1.4 | better (interval above 50%) |
| cpu2-hard-defensive vs cpu2-normal-defensive | 2000 | 54.0% ± 2.4 | 52.1% ± 1.1 | better (interval above 50%) |
| cpu2-expert-defensive vs cpu2-hard-defensive | 2000 | 53.1% ± 2.2 | 51.8% ± 1.0 | better (interval above 50%) |
| cpu2-easy-tactical vs cpu2-beginner-tactical | 2000 | 83.7% ± 2.2 | 74.9% ± 1.5 | better (interval above 50%) |
| cpu2-normal-tactical vs cpu2-easy-tactical | 2000 | 63.2% ± 2.7 | 57.4% ± 1.4 | better (interval above 50%) |
| cpu2-hard-tactical vs cpu2-normal-tactical | 2000 | 58.2% ± 2.3 | 54.0% ± 1.1 | better (interval above 50%) |
| cpu2-expert-tactical vs cpu2-hard-tactical | 2000 | 51.1% ± 2.3 | 50.5% ± 1.0 | not separated |
| cpu2-easy-combo vs cpu2-beginner-combo | 2000 | 83.3% ± 2.2 | 74.8% ± 1.5 | better (interval above 50%) |
| cpu2-normal-combo vs cpu2-easy-combo | 2000 | 64.3% ± 2.6 | 57.6% ± 1.4 | better (interval above 50%) |
| cpu2-hard-combo vs cpu2-normal-combo | 2000 | 57.7% ± 2.5 | 53.9% ± 1.1 | better (interval above 50%) |
| cpu2-expert-combo vs cpu2-hard-combo | 2000 | 55.7% ± 2.3 | 52.7% ± 1.0 | better (interval above 50%) |
| cpu2-easy-gambler vs cpu2-beginner-gambler | 2000 | 81.1% ± 2.3 | 73.2% ± 1.5 | better (interval above 50%) |
| cpu2-normal-gambler vs cpu2-easy-gambler | 2000 | 58.8% ± 2.7 | 54.6% ± 1.3 | better (interval above 50%) |
| cpu2-hard-gambler vs cpu2-normal-gambler | 2000 | 59.4% ± 2.3 | 55.3% ± 1.0 | better (interval above 50%) |
| cpu2-expert-gambler vs cpu2-hard-gambler | 2000 | 54.9% ± 2.3 | 52.8% ± 1.0 | better (interval above 50%) |

## Decision quality by difficulty (against v3-greedy-power)

| Difficulty | Set win | Duel win | Own stance counters | Countered | Pair active (duels 2+) | Chain active (duels 3+) | Magic used per set | Win when magic committed | Event chooser wins | Roster stat total | Largest faction |
|---|---|---|---|---|---|---|---|---|---|---|---|
| cpu2-beginner-adaptive | 13.2% ± 2.0 | 21.2% ± 1.5 | 31.4% ± 1.5 | 30.6% ± 1.5 | 76.1% ± 1.6 | 18.6% ± 2.1 | 0.58 ± 0.04 | 34.1% ± 3.8 | 22.3% ± 1.8 | 20.06 ± 0.04 | 2.92 ± 0.04 |
| cpu2-easy-adaptive | 43.4% ± 2.5 | 45.6% ± 1.2 | 26.8% ± 1.3 | 26.2% ± 1.4 | 77.1% ± 1.4 | 26.1% ± 1.9 | 1.83 ± 0.03 | 46.5% ± 1.8 | 46.7% ± 2.1 | 20.93 ± 0.02 | 2.80 ± 0.04 |
| cpu2-normal-adaptive | 57.1% ± 2.7 | 53.1% ± 1.3 | 33.0% ± 1.5 | 22.5% ± 1.4 | 73.1% ± 1.5 | 36.0% ± 2.1 | 1.98 ± 0.01 | 49.9% ± 2.0 | 57.0% ± 2.2 | 20.14 ± 0.04 | 3.18 ± 0.04 |
| cpu2-hard-adaptive | 62.3% ± 2.7 | 56.0% ± 1.3 | 36.8% ± 1.5 | 21.4% ± 1.3 | 69.0% ± 1.5 | 43.0% ± 2.2 | 1.99 ± 0.01 | 52.3% ± 2.0 | 60.8% ± 2.1 | 20.17 ± 0.04 | 3.38 ± 0.05 |
| cpu2-expert-adaptive | 63.8% ± 2.6 | 56.7% ± 1.3 | 35.0% ± 1.4 | 23.2% ± 1.3 | 68.1% ± 1.5 | 45.1% ± 2.2 | 1.99 ± 0.00 | 52.8% ± 2.0 | 60.7% ± 2.2 | 20.23 ± 0.03 | 3.41 ± 0.05 |

## Personality distinctness (Hard, against v3-greedy-power)

| Personality | Set win | Attack | Defense | Speed (submitted stance) | Magic per set | Magic in duel 1 | High-risk event when choosing | Pair active (duels 2+) | Chain active (duels 3+) | Peak-stat stance | Largest faction |
|---|---|---|---|---|---|---|---|---|---|---|---|
| cpu2-hard-aggressive | 64.0% ± 2.7 | 59.4% ± 1.8 | 25.5% ± 1.7 | 15.1% ± 1.3 | 1.99 ± 0.01 | 97.0% ± 1.4 | 17.0% ± 1.9 | 68.4% ± 1.5 | 44.3% ± 2.2 | 73.4% ± 1.3 | 3.42 ± 0.05 |
| cpu2-hard-defensive | 60.9% ± 2.8 | 37.1% ± 1.8 | 47.0% ± 2.0 | 15.9% ± 1.4 | 1.95 ± 0.01 | 92.4% ± 1.8 | 10.3% ± 1.6 | 68.7% ± 1.5 | 43.1% ± 2.2 | 70.9% ± 1.3 | 3.34 ± 0.05 |
| cpu2-hard-tactical | 64.6% ± 2.7 | 47.0% ± 1.8 | 33.4% ± 1.8 | 19.6% ± 1.5 | 1.98 ± 0.01 | 96.1% ± 1.5 | 13.2% ± 1.7 | 67.9% ± 1.5 | 45.3% ± 2.2 | 71.8% ± 1.3 | 3.42 ± 0.05 |
| cpu2-hard-combo | 63.7% ± 2.6 | 48.2% ± 1.9 | 34.3% ± 1.9 | 17.5% ± 1.5 | 1.98 ± 0.01 | 96.1% ± 1.5 | 15.4% ± 1.8 | 66.0% ± 1.6 | 48.5% ± 2.3 | 72.0% ± 1.3 | 3.49 ± 0.05 |
| cpu2-hard-gambler | 60.2% ± 2.7 | 48.5% ± 1.8 | 33.2% ± 1.8 | 18.3% ± 1.5 | 2.00 ± 0.00 | 97.1% ± 1.4 | 22.8% ± 2.3 | 71.7% ± 1.5 | 38.1% ± 2.1 | 70.8% ± 1.3 | 3.28 ± 0.05 |
| cpu2-hard-adaptive | 62.3% ± 2.7 | 43.9% ± 1.8 | 39.3% ± 1.9 | 16.8% ± 1.4 | 1.99 ± 0.01 | 95.8% ± 1.5 | 15.2% ± 1.7 | 69.0% ± 1.5 | 43.0% ± 2.2 | 70.0% ± 1.3 | 3.38 ± 0.05 |

Total-variation distance between the submitted-stance mixes (0 = identical, 1 = disjoint):

| | aggressive | defensive | tactical | combo | gambler | adaptive |
|---|---|---|---|---|---|---|
| aggressive | 0.000 | 0.224 | 0.124 | 0.113 | 0.110 | 0.155 |
| defensive | 0.224 | 0.000 | 0.136 | 0.127 | 0.138 | 0.077 |
| tactical | 0.124 | 0.136 | 0.000 | 0.021 | 0.014 | 0.059 |
| combo | 0.113 | 0.127 | 0.021 | 0.000 | 0.011 | 0.050 |
| gambler | 0.110 | 0.138 | 0.014 | 0.011 | 0.000 | 0.060 |
| adaptive | 0.155 | 0.077 | 0.059 | 0.050 | 0.060 | 0.000 |

## Decks, factions and fairness (Hard Adaptive self-play)

Seat 1 wins the set: 49.4% ± 1.7 (fair seats: about 50%).

| Deck | Set win of the seat playing it |
|---|---|
| cpu-beast-celestial | 56.9% ± 13.2 |
| cpu-beast-dragon | 42.6% ± 15.6 |
| cpu-beast-mech | 56.0% ± 14.2 |
| cpu-beast-pirate | 51.6% ± 15.4 |
| cpu-celestial-knight | 43.9% ± 13.8 |
| cpu-celestial-samurai | 48.9% ± 13.2 |
| cpu-celestial-spirit | 56.8% ± 15.3 |
| cpu-demon-dragon | 63.2% ± 14.5 |
| cpu-demon-mage | 51.4% ± 14.8 |
| cpu-demon-ninja | 48.7% ± 15.1 |
| cpu-demon-undead | 58.3% ± 12.8 |
| cpu-dragon-knight | 51.7% ± 11.6 |
| cpu-dragon-samurai | 48.0% ± 12.4 |
| cpu-knight-mage | 43.0% ± 12.5 |
| cpu-knight-samurai | 37.2% ± 12.5 |
| cpu-mage-mech | 58.8% ± 14.7 |
| cpu-mage-spirit | 40.8% ± 14.2 |
| cpu-mech-pirate | 32.9% ± 13.9 |
| cpu-mech-undead | 62.2% ± 14.0 |
| cpu-ninja-pirate | 53.7% ± 11.8 |
| cpu-ninja-samurai | 36.2% ± 15.4 |
| cpu-ninja-spirit | 63.3% ± 12.4 |
| cpu-pirate-undead | 35.7% ± 13.7 |
| cpu-spirit-undead | 48.8% ± 13.8 |

| Primary faction | Set win of its four decks |
|---|---|
| Beast | 52.5% ± 6.9 |
| Celestial | 51.7% ± 6.4 |
| Demon | 55.4% ± 6.5 |
| Dragon | 51.1% ± 6.1 |
| Knight | 44.4% ± 5.5 |
| Mage | 47.8% ± 6.7 |
| Mech | 53.0% ± 6.9 |
| Ninja | 52.3% ± 6.4 |
| Pirate | 44.5% ± 6.5 |
| Samurai | 43.3% ± 6.3 |
| Spirit | 53.0% ± 6.8 |
| Undead | 52.1% ± 6.5 |

| Archetype | Set win |
|---|---|
| bulwark | 45.9% ± 7.8 |
| cascade | 55.2% ± 6.6 |
| concord | 56.0% ± 8.2 |
| countermeasure | 37.9% ± 7.3 |
| gambit | 39.9% ± 8.3 |
| relay | 56.4% ± 7.3 |
| tempo | 51.2% ± 7.5 |
| vanguard | 53.3% ± 7.4 |

## E7 and E10 concerns, measured (Hard Adaptive self-play; record only, no rebalancing)

| Concern | Measurement | Value |
|---|---|---|
| Same-faction dominance | roster: same-faction (4-5) wins | 54.2% ± 4.5 (n = 548) |
| Same-faction dominance | roster: three of a faction wins | 49.6% ± 1.9 (n = 1360) |
| Weak mixed rosters | roster: mixed (max 2) wins | 31.5% ± 11.2 (n = 92) |
| Defense bias | final stance: ATTACK | 42.0% ± 1.8 (n = 8340) |
| Defense bias | final stance wins: ATTACK | 52.1% ± 1.5 (n = 3502) |
| Defense bias | final stance: DEFENSE | 36.4% ± 1.7 (n = 8340) |
| Defense bias | final stance wins: DEFENSE | 47.6% ± 1.7 (n = 3038) |
| Defense bias | final stance: SPEED | 21.6% ± 1.4 (n = 8340) |
| Defense bias | final stance wins: SPEED | 50.1% ± 2.6 (n = 1800) |
| Rare cross-faction chains | order: chain active (duels 3+) | 44.5% ± 2.4 (n = 4340) |
| Rare cross-faction chains | activations of arcane-ambush | 4 |
| Rare cross-faction chains | activations of cycle-of-damnation | 29 |
| Rare cross-faction chains | activations of feeding-frenzy | 35 |
| Rare cross-faction chains | activations of ghost-in-the-machine | 1 |
| Rare cross-faction chains | activations of hit-and-run | 28 |
| Rare cross-faction chains | activations of holy-crusade | 4 |
| Rare cross-faction chains | activations of sacred-mist | 19 |
| Rare cross-faction chains | activations of spellguard-formation | 40 |
| Tactical answer cards | magic category wins: curse | 46.1% ± 5.7 (n = 453) |
| Tactical answer cards | magic category wins: enhancement | 59.0% ± 2.0 (n = 2185) |
| Tactical answer cards | magic category wins: negation | 53.5% ± 8.5 (n = 228) |
| Tactical answer cards | magic category wins: protection | 50.3% ± 6.0 (n = 439) |
| Tactical answer cards | magic category wins: stance | 50.0% ± 32.1 (n = 16) |
| Tactical answer cards | magic category wins: strike | 43.6% ± 6.1 (n = 388) |
| Tactical answer cards | magic category wins: theft | 43.2% ± 7.8 (n = 241) |
| Pack Call | Pack Call: committing side wins | 64.7% ± 15.8 (n = 68) |
| Titan's Forge | Titan's Forge: chooser wins | 53.3% ± 11.4 (n = 135) |
| Counter stacking | counter bonus when countering (mean) | 4.30 ± 0.06 (n = 2370) |
| Faction event advantages | faction event: favoured fighter wins | 68.4% ± 7.0 (n = 608) |
| Event-dependent abilities, event choice | event chooser wins, category faction | 53.5% ± 3.9 (n = 994) |
| Event-dependent abilities, event choice | event chooser wins, category high-risk | 48.1% ± 5.3 (n = 526) |
| Event-dependent abilities, event choice | event chooser wins, category special-mechanic | 54.9% ± 4.0 (n = 987) |
| Event-dependent abilities, event choice | event chooser wins, category universal-stat | 54.3% ± 4.8 (n = 663) |
| Deliberate loss | event: chooser wins | 53.2% ± 2.1 (n = 3170) |
| Deliberate loss | lost duel 1: set win | 27.5% ± 3.5 (n = 1000) |
