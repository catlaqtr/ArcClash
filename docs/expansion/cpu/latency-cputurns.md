# E7 CpuTurns latency (application path, duel 1)

> 40 repetitions per decision, strategy and CPU deck sample (every 6th deck), after a warm-up; Java 21.0.12.1.

| Difficulty | Decision | Count | p50 ms | p95 ms | max ms |
|---|---|---|---|---|---|
| beginner | draft pick | 960 | 0.04 | 0.05 | 0.13 |
| beginner | magic selection | 960 | 0.01 | 0.02 | 0.12 |
| beginner | event choice | 960 | 0.02 | 0.02 | 0.06 |
| beginner | duel commitment (duel 1) | 960 | 0.02 | 0.02 | 0.09 |
| easy | draft pick | 960 | 0.04 | 0.05 | 0.22 |
| easy | magic selection | 960 | 0.02 | 0.02 | 0.15 |
| easy | event choice | 960 | 0.22 | 0.25 | 1.29 |
| easy | duel commitment (duel 1) | 960 | 0.26 | 0.33 | 1.42 |
| normal | draft pick | 960 | 0.08 | 0.12 | 0.35 |
| normal | magic selection | 960 | 2.33 | 2.85 | 6.04 |
| normal | event choice | 960 | 2.02 | 2.42 | 4.80 |
| normal | duel commitment (duel 1) | 960 | 4.09 | 5.56 | 8.53 |
| hard | draft pick | 960 | 0.08 | 0.11 | 0.27 |
| hard | magic selection | 960 | 2.25 | 2.69 | 4.56 |
| hard | event choice | 960 | 3.78 | 4.55 | 5.97 |
| hard | duel commitment (duel 1) | 960 | 6.78 | 8.71 | 11.48 |
| expert | draft pick | 960 | 0.07 | 0.09 | 0.25 |
| expert | magic selection | 960 | 2.21 | 2.74 | 5.66 |
| expert | event choice | 960 | 3.70 | 4.63 | 7.14 |
| expert | duel commitment (duel 1) | 960 | 17.47 | 21.64 | 30.05 |
