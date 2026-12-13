# E7 command latency through HTTP (complete path)

> Measured on 2026-12-12 against the local Docker stack (backend container, PostgreSQL container,
> Windows host) with `http_latency.py 15`: 15 development matches per difficulty, random personality
> and deck, fixed simple human choices. Each time is a full round trip: HTTP, token check, row lock,
> loading the match, the rules, the CPU's decision where the command triggers one, storage and the
> view. Which commands include a CPU decision: creation (the CPU's first pick), every draft pick (the
> CPU's next pick), magic selection (the CPU's magic and its duel-1 commitment), event choice (the
> CPU's commitment) and a duel submission (the resolution, then the CPU's event choice when it lost,
> or its next commitment).

| Difficulty | Command | Count | p50 ms | p95 ms | max ms |
|---|---|---|---|---|---|
| beginner | create (CPU drafts its first pick) | 15 | 23.8 | 50.2 | 50.2 |
| beginner | draft pick | 75 | 8.6 | 10.8 | 11.8 |
| beginner | magic selection (CPU commits duel 1) | 15 | 9.4 | 11.9 | 11.9 |
| beginner | duel submission (resolve; CPU may choose the event and commit) | 61 | 10.6 | 13.6 | 14.1 |
| beginner | event choice (CPU commits) | 29 | 9.5 | 13.3 | 14.0 |
| easy | create (CPU drafts its first pick) | 15 | 22.6 | 31.5 | 31.5 |
| easy | draft pick | 75 | 7.9 | 10.6 | 11.6 |
| easy | magic selection (CPU commits duel 1) | 15 | 9.2 | 11.4 | 11.4 |
| easy | duel submission (resolve; CPU may choose the event and commit) | 50 | 9.5 | 12.6 | 13.5 |
| easy | event choice (CPU commits) | 30 | 9.1 | 11.4 | 12.1 |
| normal | create (CPU drafts its first pick) | 15 | 22.9 | 26.5 | 26.5 |
| normal | draft pick | 75 | 8.3 | 11.1 | 12.5 |
| normal | magic selection (CPU commits duel 1) | 15 | 15.2 | 17.8 | 17.8 |
| normal | duel submission (resolve; CPU may choose the event and commit) | 48 | 9.5 | 15.7 | 18.7 |
| normal | event choice (CPU commits) | 30 | 12.3 | 14.7 | 14.8 |
| hard | create (CPU drafts its first pick) | 15 | 23.5 | 35.0 | 35.0 |
| hard | draft pick | 75 | 8.3 | 12.3 | 13.0 |
| hard | magic selection (CPU commits duel 1) | 15 | 20.4 | 24.2 | 24.2 |
| hard | duel submission (resolve; CPU may choose the event and commit) | 45 | 9.2 | 13.0 | 19.0 |
| hard | event choice (CPU commits) | 30 | 13.5 | 19.1 | 20.2 |
| expert | create (CPU drafts its first pick) | 15 | 22.0 | 26.2 | 26.2 |
| expert | draft pick | 75 | 8.3 | 12.5 | 13.7 |
| expert | magic selection (CPU commits duel 1) | 15 | 35.8 | 78.9 | 78.9 |
| expert | duel submission (resolve; CPU may choose the event and commit) | 48 | 9.5 | 18.5 | 32.2 |
| expert | event choice (CPU commits) | 30 | 19.6 | 36.5 | 58.5 |
