# Migration V7 and stored format 3: what changes, and the limits of a rollback

Migration `V7__ruleset_documents_and_development_matches.sql` (E4, ADR-0009) adds:
- the immutable `ruleset_documents` table;
- `matches.ruleset_hash` and `matches.development`;
- the `statistics_matches` view.

Contract-v3 matches pin their ruleset by hash and store their decks and resolutions as format-3
documents (`ContractV3Codec`).

## What V7 preserves

- **Additive only.** No existing row or column changes meaning, and nothing is deleted.
- **Pinning.** Every match from before V7 keeps its inline ruleset snapshot (format 1 or 2) and has
  no hash.
- **The relaxed check.** The widened `chk_matches_active_state` accepts exactly one of the two
  pinning forms (snapshot or hash), so all existing rows satisfy it unchanged.
- **Legacy matches** stay `LEGACY` (`V6-legacy-matches.md`).
- **Verified on the local database** (E4 review, 2026-12-08), with the opt-in read-only
  `LocalDatabaseRecoveryCheck`:
  - every non-legacy match loads through the production `MatchStateStore` and assembles into its
    player's view: 201 `prototype-2` and 6 `dev-e4-lab` matches;
  - the 2 legacy matches remain classified and are not resumable, by design.

## Rollback limitations

There is **no down migration, by design.**
- Undoing V7 would mean dropping `ruleset_documents` and the new columns, which deletes every
  contract-v3 match and its pinned ruleset.
- A format-3 document cannot be converted to format 2: it belongs to a different resolution
  contract (ADR-0007).

**Running code from before V7 on a V7 database** was verified on a scratch copy of the local
database, using the `main` build (`90e6477`):

| | Result |
|---|---|
| Startup | Starts normally (Flyway leaves the newer applied migration alone; the extra columns do not disturb schema validation) |
| Prototype matches (formats 1 and 2) | Served normally (`200`) |
| New standard matches | Created normally (`201`); the new columns take their defaults |
| Contract-v3 matches (development matches today) | `500 internal-error` with the fixed client-safe text. The server log reads `stored deck snapshot has unsupported format version 3`. Nothing is changed or lost: they work again when the new version returns |

Consequences:
- **Upgrade and roll back all instances together.** Mixed versions would answer v3 matches
  differently depending on the instance.
- **Documents are permanent.**
  - Stored ruleset documents can never be updated or deleted: a trigger refuses it, because
    matches pin them by hash.
  - Development documents therefore accumulate in a local database. Each is small, and an edited
    development pack adds a new document instead of replacing the old one.
  - Removing them is not supported. The only clean slate for a **local** database is a fresh
    database volume, which also removes every match.
- **Production and development matches.**
  - Under the `production` profile development content cannot be switched on.
  - Every stored development match is refused (`404 development-content-unavailable`), so a
    database copied from a local environment never serves development content in production.
- **Format 3 is final for its documents.** A later change to the stored meaning needs a new format
  version with its own fixtures (`SnapshotDocuments`); existing format-3 documents are never
  rewritten.
