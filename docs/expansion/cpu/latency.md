# E7 CPU decision latency

> Measured on the development machine, single-threaded after a warm-up: `40` seeds × 4 sets × 6 personalities per difficulty against cpu2-hard-adaptive, both seats on the 24 CPU decks of `dev-e5-wave4`. Each time runs from the CPU's input views to its answer (view construction, opponent model, every hypothetical duel on the real engine). Java 21.0.12.1, 20 processors.

| Difficulty | Decision | Count | p50 ms | p95 ms | p99 ms | max ms | Target p95 | Met |
|---|---|---|---|---|---|---|---|---|
| beginner | draft pick | 4800 | 0.02 | 0.05 | 0.08 | 0.41 |  |  |
| beginner | all decisions | 14548 | 0.04 | 0.08 | 0.11 | 0.41 | ≤ 20 | yes |
| beginner | magic selection | 960 | 0.03 | 0.04 | 0.05 | 0.14 |  |  |
| beginner | duel commitment | 3447 | 0.05 | 0.09 | 0.12 | 0.26 | ≤ 20 | yes |
| beginner | duel 1 | 960 | 0.06 | 0.10 | 0.13 | 0.22 |  |  |
| beginner | event choice | 1894 | 0.05 | 0.09 | 0.12 | 0.41 |  |  |
| beginner | duel 2 | 960 | 0.05 | 0.09 | 0.13 | 0.24 |  |  |
| beginner | duel 3 | 960 | 0.05 | 0.09 | 0.12 | 0.18 |  |  |
| beginner | duel 4 | 396 | 0.05 | 0.08 | 0.10 | 0.27 |  |  |
| beginner | duel 5 | 171 | 0.04 | 0.07 | 0.10 | 0.13 |  |  |
| easy | draft pick | 4800 | 0.02 | 0.04 | 0.06 | 0.22 |  |  |
| easy | all decisions | 15187 | 0.09 | 0.38 | 0.44 | 1.45 | ≤ 20 | yes |
| easy | magic selection | 960 | 0.03 | 0.03 | 0.04 | 0.23 |  |  |
| easy | duel commitment | 3880 | 0.19 | 0.41 | 0.46 | 1.45 | ≤ 20 | yes |
| easy | duel 1 | 960 | 0.37 | 0.45 | 0.52 | 1.45 |  |  |
| easy | event choice | 1667 | 0.17 | 0.24 | 0.30 | 1.19 |  |  |
| easy | duel 2 | 960 | 0.24 | 0.32 | 0.39 | 0.64 |  |  |
| easy | duel 3 | 960 | 0.13 | 0.22 | 0.28 | 0.99 |  |  |
| easy | duel 4 | 681 | 0.09 | 0.14 | 0.18 | 0.21 |  |  |
| easy | duel 5 | 319 | 0.06 | 0.09 | 0.12 | 0.16 |  |  |
| normal | draft pick | 4800 | 0.03 | 0.05 | 0.07 | 0.86 |  |  |
| normal | all decisions | 15507 | 1.28 | 5.75 | 6.34 | 8.12 | ≤ 20 | yes |
| normal | magic selection | 960 | 2.33 | 2.78 | 3.53 | 7.70 |  |  |
| normal | duel commitment | 4055 | 2.48 | 6.07 | 6.53 | 8.12 | ≤ 20 | yes |
| normal | duel 1 | 960 | 5.58 | 6.49 | 6.93 | 8.12 |  |  |
| normal | duel 2 | 960 | 3.49 | 4.71 | 5.75 | 6.47 |  |  |
| normal | event choice | 1637 | 1.51 | 2.14 | 2.51 | 3.44 |  |  |
| normal | duel 3 | 960 | 1.48 | 2.89 | 3.34 | 4.32 |  |  |
| normal | duel 4 | 761 | 1.00 | 1.83 | 2.06 | 2.55 |  |  |
| normal | duel 5 | 414 | 0.57 | 0.84 | 1.21 | 1.70 |  |  |
| hard | draft pick | 4400 | 0.03 | 0.06 | 0.08 | 0.26 |  |  |
| hard | all decisions | 14214 | 1.98 | 9.37 | 10.33 | 13.71 | ≤ 100 | yes |
| hard | magic selection | 880 | 2.33 | 3.15 | 3.60 | 6.15 |  |  |
| hard | duel commitment | 3753 | 3.73 | 9.89 | 10.56 | 13.71 | ≤ 100 | yes |
| hard | duel 1 | 880 | 9.07 | 10.47 | 11.22 | 13.71 |  |  |
| hard | duel 2 | 880 | 5.73 | 7.35 | 9.17 | 10.79 |  |  |
| hard | event choice | 1428 | 2.67 | 3.86 | 4.21 | 5.02 |  |  |
| hard | duel 3 | 880 | 2.36 | 4.77 | 5.55 | 7.07 |  |  |
| hard | duel 4 | 756 | 1.58 | 2.64 | 3.14 | 3.65 |  |  |
| hard | duel 5 | 357 | 0.87 | 1.05 | 1.60 | 1.91 |  |  |
| expert | draft pick | 4800 | 0.03 | 0.06 | 0.08 | 0.29 |  |  |
| expert | all decisions | 15530 | 3.07 | 22.37 | 23.93 | 27.83 | ≤ 300 | yes |
| expert | magic selection | 960 | 2.28 | 2.75 | 3.62 | 4.34 |  |  |
| expert | duel commitment | 4105 | 9.10 | 23.26 | 24.56 | 27.82 | ≤ 300 | yes |
| expert | duel 1 | 960 | 21.78 | 24.40 | 25.74 | 27.83 |  |  |
| expert | event choice | 1560 | 2.56 | 3.82 | 4.47 | 5.62 |  |  |
| expert | duel 2 | 960 | 13.71 | 17.26 | 21.05 | 21.94 |  |  |
| expert | duel 3 | 960 | 5.99 | 10.55 | 11.78 | 15.64 |  |  |
| expert | duel 4 | 816 | 3.72 | 5.98 | 6.95 | 8.17 |  |  |
| expert | duel 5 | 409 | 1.84 | 2.58 | 3.51 | 3.95 |  |  |
