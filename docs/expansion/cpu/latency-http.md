# E7 command latency through HTTP (complete path)

> Measured on 2026-12-13, after the Expert refinement (E7-D13) and a rebuild of the backend image, against the local Docker stack (backend container, PostgreSQL container,
> Windows host) with `http_latency.py 15`: 15 development matches per difficulty, random personality
> and deck, fixed simple human choices. Each time is a full round trip: HTTP, token check, row lock,
> loading the match, the rules, the CPU's decision where the command triggers one, storage and the
> view. Which commands include a CPU decision: creation (the CPU's first pick), every draft pick (the
> CPU's next pick), magic selection (the CPU's magic and its duel-1 commitment), event choice (the
> CPU's commitment) and a duel submission (the resolution, then the CPU's event choice when it lost,
> or its next commitment).

| Difficulty | Command | Count | p50 ms | p95 ms | max ms |
|---|---|---|---|---|---|
| beginner | create (CPU drafts its first pick) | 15 | 30.4 | 91.8 | 91.8 |
| beginner | draft pick | 75 | 11.2 | 15.5 | 16.6 |
| beginner | magic selection (CPU commits duel 1) | 15 | 12.4 | 16.7 | 16.7 |
| beginner | duel submission (resolve; CPU may choose the event and commit) | 56 | 13.4 | 17.9 | 21.5 |
| beginner | event choice (CPU commits) | 25 | 12.5 | 15.5 | 17.1 |
| easy | create (CPU drafts its first pick) | 15 | 28.4 | 46.5 | 46.5 |
| easy | draft pick | 75 | 9.8 | 19.9 | 22.0 |
| easy | magic selection (CPU commits duel 1) | 15 | 10.6 | 26.4 | 26.4 |
| easy | duel submission (resolve; CPU may choose the event and commit) | 50 | 11.5 | 19.8 | 20.8 |
| easy | event choice (CPU commits) | 30 | 10.5 | 20.7 | 24.7 |
| normal | create (CPU drafts its first pick) | 15 | 28.1 | 34.8 | 34.8 |
| normal | draft pick | 75 | 10.1 | 15.4 | 18.8 |
| normal | magic selection (CPU commits duel 1) | 15 | 20.0 | 23.5 | 23.5 |
| normal | duel submission (resolve; CPU may choose the event and commit) | 49 | 12.0 | 21.5 | 21.8 |
| normal | event choice (CPU commits) | 30 | 14.8 | 20.7 | 26.3 |
| hard | create (CPU drafts its first pick) | 15 | 26.1 | 36.4 | 36.4 |
| hard | draft pick | 75 | 9.9 | 15.3 | 19.1 |
| hard | magic selection (CPU commits duel 1) | 15 | 22.7 | 39.0 | 39.0 |
| hard | duel submission (resolve; CPU may choose the event and commit) | 49 | 11.4 | 20.3 | 25.1 |
| hard | event choice (CPU commits) | 30 | 17.7 | 27.8 | 35.9 |
| expert | create (CPU drafts its first pick) | 15 | 24.1 | 36.6 | 36.6 |
| expert | draft pick | 75 | 9.1 | 13.2 | 21.8 |
| expert | magic selection (CPU commits duel 1) | 15 | 121.5 | 168.2 | 168.2 |
| expert | duel submission (resolve; CPU may choose the event and commit) | 49 | 11.1 | 26.7 | 32.6 |
| expert | event choice (CPU commits) | 30 | 47.1 | 124.0 | 148.3 |
