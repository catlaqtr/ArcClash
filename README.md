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
    game/      pure, framework-free rules: duel engine, draft, magic, events, match scoring
    match/     Spring layer: REST controllers, services, JPA entities, repositories
    config/    Spring wiring for the game domain
    web/       API error handling
  src/main/resources/db/migration/   Flyway migrations (never edit an applied migration)
compose.yaml  local PostgreSQL 17
docs/         status and catalog documentation
```

A React + TypeScript frontend is planned but not started.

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

> **Upgrading an existing local database:** migration V5 fixes the draft uniqueness rules. Draft
> data created by earlier builds can contain repeated offers and make V5 fail. The failure leaves
> the database unchanged, and nothing is ever deleted automatically. To find the affected drafts and
> choose a manual fix (targeted reset, full reset, or keeping the old data), follow
> [docs/upgrades/V5-draft-uniqueness.md](docs/upgrades/V5-draft-uniqueness.md).

## Tests

```bash
cd backend
./mvnw verify
```

This runs the unit tests and the PostgreSQL integration tests (Testcontainers starts a
`postgres:17` container automatically, so Docker must be running) and writes a coverage report to
`backend/target/site/jacoco/index.html`.

The same command runs in GitHub Actions for every push to `main` and every pull request
(`.github/workflows/backend-ci.yml`).

## Current API (development only)

The API is an early, unauthenticated development surface and is **not safe to expose
publicly** — see the known limitations in [docs/STATUS.md](docs/STATUS.md).

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/matches` | Create a match (`{"mode": "QUICK_DUEL" \| "CHAMPIONSHIP"}`) |
| GET | `/api/matches/{id}` | Match summary |
| POST | `/api/matches/{id}/start-drafting` | Move a new match into drafting |
| POST | `/api/matches/{id}/draft/offers` | Get (or create once) the current three-card offer |
| POST | `/api/matches/{id}/draft/picks` | Pick one character from the current offer |
| POST | `/api/matches/{id}/start-playing` | Placeholder transition to IN_PROGRESS (client-driven; to be replaced) |
| POST | `/api/matches/{id}/finish` | Placeholder transition to FINISHED (client-driven; to be replaced) |

Errors are returned as `{"error": "<message>"}` with 400, 404, 409 or 500.
