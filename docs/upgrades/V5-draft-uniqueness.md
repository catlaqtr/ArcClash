# Upgrading a local database to migration V5 (draft uniqueness per set)

Migration `V5__scope_draft_uniqueness_to_set.sql` fixes the database constraints for the LOCKED
draft rules (design section 3.3):

- **Picks:** a character can be drafted again in a later Championship set. This is a *relaxed*
  constraint, so existing pick data is always compatible.
- **Offers:** within one set, a character can be offered at most once. This is a *new* constraint.
  Builds before the fix re-offered rejected characters, so offer data they created can violate it.

**Who is affected:** only local development databases that hold draft data created by an earlier
build. Fresh databases, CI and Testcontainers are unaffected. No production database exists.

Nothing is ever deleted automatically. Every option below is a manual decision.

## Symptom

The backend fails to start, and Flyway reports that migration 5 failed with a unique-constraint
error such as `could not create unique index "uq_draft_offers_set_character"`.

PostgreSQL runs the migration in a single transaction. A failed V5 therefore leaves the
database exactly as it was, at version 4. No partial changes are made, no failed entry is recorded,
and `flyway repair` is not needed. This behaviour is covered by `V5DraftUniquenessMigrationTest`.

## Step 1 — find the conflicting drafts (read-only)

From the repository root, with the Compose database running:

```bash
docker compose exec -T postgres psql -U arcclash -d arcclash < docs/upgrades/v5-find-conflicting-draft-sets.sql
```

Each row is one player's draft in one set (`match_id`, `player_side`, `set_number`) that
offered the listed characters more than once. If the query returns no rows, V5 will apply cleanly.

## Step 2 — choose how to proceed

Optional but recommended first: back up the local database.

```bash
docker compose exec -T postgres pg_dump -U arcclash arcclash > arcclash-local-backup.sql
```

**Option A: reset only the conflicting drafts (keeps everything else).** This deletes the stored
offers and picks of exactly the drafts reported in step 1, so those drafts can be redone. Matches
and all other draft data stay. The script runs as one transaction.

```bash
docker compose exec -T postgres psql -U arcclash -d arcclash < docs/upgrades/v5-reset-conflicting-draft-sets.sql
```

Run the step-1 query again; it should return no rows. Then start the backend normally, and
Flyway applies V5.

**Option B: start from an empty local database.** This deletes the whole local database volume,
including every match:

```bash
docker compose down -v
docker compose up -d
```

**Option C: keep the old data untouched.** Do not upgrade this database. Point the backend at a
different, empty database instead.
