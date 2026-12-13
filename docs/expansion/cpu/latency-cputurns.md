# E7 CpuTurns latency (application path, duel 1)

> 40 repetitions per decision, strategy and CPU deck sample (every 6th deck), after a warm-up; Java 21.0.12.1.

| Difficulty | Decision | Count | p50 ms | p95 ms | max ms |
|---|---|---|---|---|---|
| beginner | draft pick | 960 | 0.04 | 0.09 | 0.43 |
| beginner | magic selection | 960 | 0.01 | 0.04 | 0.47 |
| beginner | event choice | 960 | 0.02 | 0.04 | 0.20 |
| beginner | duel commitment (duel 1) | 960 | 0.02 | 0.05 | 0.29 |
| easy | draft pick | 960 | 0.05 | 0.14 | 0.38 |
| easy | magic selection | 960 | 0.02 | 0.06 | 0.23 |
| easy | event choice | 960 | 0.27 | 0.70 | 1.99 |
| easy | duel commitment (duel 1) | 960 | 0.35 | 0.89 | 2.75 |
| normal | draft pick | 960 | 0.11 | 0.24 | 0.60 |
| normal | magic selection | 960 | 2.77 | 6.66 | 10.09 |
| normal | event choice | 960 | 2.42 | 5.65 | 10.02 |
| normal | duel commitment (duel 1) | 960 | 5.58 | 12.59 | 18.52 |
| hard | draft pick | 960 | 0.11 | 0.23 | 0.39 |
| hard | magic selection | 960 | 2.80 | 6.70 | 10.55 |
| hard | event choice | 960 | 4.86 | 10.71 | 17.11 |
| hard | duel commitment (duel 1) | 960 | 9.22 | 20.42 | 27.46 |
| expert | draft pick | 960 | 0.09 | 0.20 | 0.53 |
| expert | magic selection | 960 | 2.71 | 6.68 | 11.80 |
| expert | event choice | 960 | 4.75 | 10.85 | 15.72 |
| expert | duel commitment (duel 1) | 960 | 68.39 | 117.02 | 155.58 |
