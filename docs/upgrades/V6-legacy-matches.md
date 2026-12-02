# Matches created before migration V6 (legacy matches)

Migration `V6__persisted_pve_match_state.sql` introduces the server-authoritative match model of
Phase 2. Matches created before it are incompatible with that model:
- they have no participants or tokens;
- their draft data was created with client-chosen player sides;
- they have no sets, magic or duel state.

They are therefore **classified, not migrated**:

- V6 sets their status to `LEGACY`. No row and no column is deleted. The pre-V6 columns
  (`finished`, `player_one_set_wins`, `player_two_set_wins`) and their draft offers and picks are
  kept as they were.
- The gameplay API cannot resume them. They have no participant token, so every request returns
  `404 match-not-found`; a resume attempt by any other route is rejected with `legacy-match`.
- New matches are unaffected and can coexist with legacy rows indefinitely.

`V6PersistedMatchStateMigrationTest` verifies all of this on a fresh database and on
representative pre-V6 data.

## Optional manual cleanup

Nothing is ever deleted automatically. If you want to remove legacy rows from a **local
development** database:

1. List them (read-only), from the repository root with the Compose database running:

   ```bash
   docker compose exec -T postgres psql -U arcclash -d arcclash < docs/upgrades/v6-list-legacy-matches.sql
   ```

2. Optionally back up first:

   ```bash
   docker compose exec -T postgres pg_dump -U arcclash arcclash > arcclash-local-backup.sql
   ```

3. Delete all legacy matches and their rows, in one transaction:

   ```bash
   docker compose exec -T postgres psql -U arcclash -d arcclash < docs/upgrades/v6-delete-legacy-matches.sql
   ```

Matches created by Phase 2 or later are never touched by these scripts. To start completely fresh
instead, `docker compose down -v` deletes the whole local database volume.

The legacy columns stay in the schema; a later migration may drop them once you decide that
legacy data is no longer needed anywhere.
