# E7 CPU decision latency

> Measured on the development machine, single-threaded after a warm-up: `40` seeds × 4 sets × 6 personalities per difficulty against cpu2-hard-adaptive, both seats on the 24 CPU decks of `dev-e5-wave4`. Each time runs from the CPU's input views to its answer (view construction, opponent model, every hypothetical duel on the real engine). Java 21.0.12.1, 20 processors.

| Difficulty | Decision | Count | p50 ms | p95 ms | p99 ms | max ms | Target p95 | Met |
|---|---|---|---|---|---|---|---|---|
| beginner | draft pick | 4800 | 0.03 | 0.11 | 0.20 | 0.74 |  |  |
| beginner | all decisions | 14548 | 0.06 | 0.19 | 0.28 | 1.66 | ≤ 20 | yes |
| beginner | magic selection | 960 | 0.03 | 0.09 | 0.12 | 0.24 |  |  |
| beginner | duel commitment | 3447 | 0.08 | 0.22 | 0.30 | 1.66 | ≤ 20 | yes |
| beginner | duel 1 | 960 | 0.09 | 0.24 | 0.33 | 0.57 |  |  |
| beginner | event choice | 1894 | 0.07 | 0.20 | 0.27 | 0.64 |  |  |
| beginner | duel 2 | 960 | 0.08 | 0.23 | 0.31 | 1.66 |  |  |
| beginner | duel 3 | 960 | 0.07 | 0.21 | 0.30 | 0.49 |  |  |
| beginner | duel 4 | 396 | 0.07 | 0.20 | 0.35 | 0.46 |  |  |
| beginner | duel 5 | 171 | 0.06 | 0.17 | 0.22 | 0.44 |  |  |
| easy | draft pick | 4800 | 0.04 | 0.11 | 0.21 | 0.57 |  |  |
| easy | all decisions | 15187 | 0.14 | 0.74 | 1.13 | 2.70 | ≤ 20 | yes |
| easy | magic selection | 960 | 0.04 | 0.09 | 0.14 | 0.18 |  |  |
| easy | duel commitment | 3880 | 0.28 | 0.97 | 1.27 | 2.00 | ≤ 20 | yes |
| easy | duel 1 | 960 | 0.48 | 1.18 | 1.58 | 2.01 |  |  |
| easy | event choice | 1667 | 0.24 | 0.64 | 0.91 | 2.70 |  |  |
| easy | duel 2 | 960 | 0.32 | 0.82 | 1.10 | 1.88 |  |  |
| easy | duel 3 | 960 | 0.20 | 0.52 | 0.74 | 1.87 |  |  |
| easy | duel 4 | 681 | 0.14 | 0.38 | 0.52 | 0.81 |  |  |
| easy | duel 5 | 319 | 0.09 | 0.23 | 0.33 | 0.36 |  |  |
| normal | draft pick | 4800 | 0.04 | 0.12 | 0.21 | 1.87 |  |  |
| normal | all decisions | 15507 | 1.75 | 9.45 | 15.04 | 30.44 | ≤ 20 | yes |
| normal | magic selection | 960 | 2.97 | 6.93 | 8.90 | 11.11 |  |  |
| normal | duel commitment | 4055 | 3.62 | 12.15 | 16.15 | 30.44 | ≤ 20 | yes |
| normal | duel 1 | 960 | 7.27 | 15.88 | 18.61 | 30.44 |  |  |
| normal | duel 2 | 960 | 4.57 | 10.05 | 12.71 | 16.05 |  |  |
| normal | event choice | 1637 | 2.05 | 4.86 | 5.57 | 9.06 |  |  |
| normal | duel 3 | 960 | 2.53 | 6.48 | 7.84 | 13.38 |  |  |
| normal | duel 4 | 761 | 1.30 | 3.71 | 5.02 | 5.99 |  |  |
| normal | duel 5 | 414 | 0.70 | 1.95 | 2.71 | 4.19 |  |  |
| hard | draft pick | 4400 | 0.05 | 0.14 | 0.23 | 0.55 |  |  |
| hard | all decisions | 14214 | 2.61 | 15.42 | 24.60 | 32.92 | ≤ 100 | yes |
| hard | magic selection | 880 | 2.94 | 6.95 | 8.78 | 14.46 |  |  |
| hard | duel commitment | 3753 | 5.59 | 19.36 | 26.10 | 32.92 | ≤ 100 | yes |
| hard | duel 1 | 880 | 12.11 | 25.66 | 29.67 | 32.92 |  |  |
| hard | duel 2 | 880 | 7.53 | 17.03 | 19.99 | 24.67 |  |  |
| hard | event choice | 1428 | 3.59 | 8.96 | 10.75 | 17.38 |  |  |
| hard | duel 3 | 880 | 3.84 | 8.85 | 13.53 | 17.01 |  |  |
| hard | duel 4 | 756 | 1.99 | 4.90 | 7.36 | 9.52 |  |  |
| hard | duel 5 | 357 | 1.07 | 2.71 | 3.43 | 4.54 |  |  |
| expert | draft pick | 4800 | 0.05 | 0.13 | 0.23 | 0.88 |  |  |
| expert | all decisions | 15434 | 4.71 | 98.73 | 135.87 | 186.04 | ≤ 300 | yes |
| expert | magic selection | 960 | 2.88 | 7.01 | 8.88 | 11.51 |  |  |
| expert | duel commitment | 4077 | 25.31 | 114.00 | 145.25 | 186.04 | ≤ 300 | yes |
| expert | duel 1 | 960 | 88.57 | 141.95 | 165.09 | 186.04 |  |  |
| expert | event choice | 1520 | 3.32 | 8.12 | 10.29 | 13.63 |  |  |
| expert | duel 2 | 960 | 53.57 | 100.60 | 113.33 | 154.14 |  |  |
| expert | duel 3 | 960 | 10.97 | 40.80 | 65.62 | 109.00 |  |  |
| expert | duel 4 | 816 | 5.81 | 15.68 | 26.79 | 40.55 |  |  |
| expert | duel 5 | 381 | 2.95 | 7.09 | 9.74 | 14.92 |  |  |
