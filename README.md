# ArcClash

ArcClash is an original, anime-inspired, turn-based **card-drafting duel game**. Players build a
21-character + 8-magic deck, secretly draft a five-fighter team each set, choose two magic cards,
and then predict each other's hidden fighter, stance (Attack / Defense / Speed) and magic. One
transparent Duel Power calculation decides every duel — no HP bars, no combat simulation.

- **Game rules and architecture (source of truth):** [GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md](GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md)
- **What is implemented today:** [docs/STATUS.md](docs/STATUS.md)
- **Current card content (provisional):** [docs/card-catalog.md](docs/card-catalog.md)
- **Guidance for AI collaborators:** [CLAUDE.md](CLAUDE.md)

## Repository layout

```
backend/   Java 21 + Spring Boot 4 modular monolith (Maven)
  src/main/java/com/arcclash/backend/
    game/      pure, framework-free rules: duel engine and effects, draft, magic, events,
               synergies, abilities, match scoring
    match/     Spring layer: REST API, orchestration (state machine, CPU turns), access, JPA persistence
    config/    Spring wiring for the game domain
    web/       API error handling
  src/main/resources/db/migration/   Flyway migrations (never edit an applied migration)
frontend/  React + TypeScript + Vite client (local development only), see frontend/README.md
compose.yaml  local PostgreSQL 17
docs/         status, API contract, card catalog, decisions (ADRs), upgrade guides
```

The React frontend is in progress (`docs/plans/frontend-milestone.md`); a complete match can
already be played over the REST API. Frontend setup and commands: [frontend/README.md](frontend/README.md).

## Prerequisites

- JDK 21
- Docker (local PostgreSQL via Compose, and Testcontainers for the integration tests)

Maven is provided by the wrapper (`backend/mvnw`, or `backend\mvnw.cmd` on Windows).

## Running locally

1. Create your local environment file and choose a password:

   ```bash
   cp .env.example .env
   ```

2. Start PostgreSQL (listens on host port **5434**):

   ```bash
   docker compose up -d
   ```

3. Start the backend with the same password in its environment (listens on port **8081**):

   ```bash
   cd backend
   POSTGRES_PASSWORD=<your password> ./mvnw spring-boot:run
   ```

   On Windows PowerShell: `$env:POSTGRES_PASSWORD="<your password>"; .\mvnw.cmd spring-boot:run`

Flyway applies the database migrations on startup.

> **Upgrading an existing local database:** nothing is ever deleted automatically.
> - **V5** fixes the draft uniqueness rules. Draft data from earlier builds can contain repeated
>   offers and make V5 fail. The failure leaves the database unchanged; see
>   [docs/upgrades/V5-draft-uniqueness.md](docs/upgrades/V5-draft-uniqueness.md) for the manual
>   fixes.
> - **V6** classifies all earlier matches as `LEGACY`. They are kept but cannot be resumed; optional
>   cleanup is in [docs/upgrades/V6-legacy-matches.md](docs/upgrades/V6-legacy-matches.md).

## Tests

```bash
cd backend
./mvnw verify
```

This runs the unit tests and the PostgreSQL integration, migration, real-HTTP acceptance,
concurrency and restart-recovery tests (Testcontainers starts `postgres:17` containers
automatically, so Docker must be running; about a minute in total). It also writes a coverage
report to `backend/target/site/jacoco/index.html`.

The same command runs in GitHub Actions for every push to `main` and every pull request
(`.github/workflows/backend-ci.yml`).

**Balance simulation (opt-in, no Docker needed):** plays CPU-versus-CPU Quick Duels through the real
rules engine and writes a measurement report to `backend/target/simulation/baseline/`. See
[docs/simulation.md](docs/simulation.md).

```bash
cd backend
./mvnw test -Dtest=BalanceBaselineSimulation -Dsimulation.seeds=10000 -Djacoco.skip=true
```

## Playing a match over the API

A complete, playable **PvE Quick Duel** is available over REST. New matches use ruleset
`prototype-2`: faction and battle-order synergies, Chaotic Battlefield, and Mirror Curse and Spell
Shield in the starter deck. The full contract is in [docs/api.md](docs/api.md).

```bash
curl -s -X POST localhost:8081/api/matches -H 'Content-Type: application/json' -d '{"mode":"QUICK_DUEL"}'
```

The response contains `matchId` and a `participantToken`. Send the token on every later request
as `Authorization: Bearer <token>`. Then follow the view's `awaiting` field: draft picks → magic
selection → duel submissions (and event choices after a lost duel) until `MATCH_COMPLETE`.

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/matches` | Create a Quick Duel; returns the participant token once |
| GET | `/api/matches/{id}` | Your viewer-specific match view |
| POST | `/api/matches/{id}/draft-picks` | Pick one character from your current offer |
| POST | `/api/matches/{id}/magic-selection` | Select 2 of your 8 magic cards |
| POST | `/api/matches/{id}/event-choice` | Choose the next event after losing a duel |
| POST | `/api/matches/{id}/duel-submissions` | Commit fighter, stance and optional magic; the duel resolves |

Errors are RFC 9457 problems (`application/problem+json`) with a stable `code`.

> **Prototype authorization only.** Participant tokens are a temporary mechanism
> ([ADR-0002](docs/decisions/ADR-0002-prototype-participant-tokens.md)). Accounts, authentication
> and match ownership must be completed before any public deployment.

## Documentation map

- [docs/STATUS.md](docs/STATUS.md): what is implemented and verified, known limitations, roadmap
- [docs/api.md](docs/api.md): API contract, views, error codes, retries
- [docs/card-catalog.md](docs/card-catalog.md): characters, magic and events (provisional values)
- [docs/simulation.md](docs/simulation.md) and [docs/balance/](docs/balance/): balance simulation and the measured baseline
- [docs/plans/](docs/plans/): approved implementation plans
- [docs/decisions/](docs/decisions/): architecture decision records
- [docs/upgrades/](docs/upgrades/): manual steps for existing local databases (V5, V6)
