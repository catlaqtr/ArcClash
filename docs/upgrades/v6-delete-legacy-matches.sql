-- DESTRUCTIVE, LOCAL DEVELOPMENT DATA ONLY. Run manually, after reviewing the output of
-- v6-list-legacy-matches.sql. See docs/upgrades/V6-legacy-matches.md.
--
-- Deletes every LEGACY match and all rows that belong to it. Matches created by Phase 2 or later
-- are never touched. Runs as one transaction: either everything below is applied or nothing is.
BEGIN;

CREATE TEMPORARY TABLE v6_legacy_matches ON COMMIT DROP AS
SELECT id FROM matches WHERE status = 'LEGACY';

-- Phase 2 tables never reference legacy matches; these deletes are defensive.
DELETE FROM match_duel_submissions WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_duels WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_event_offers WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_magic_selections WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_sets WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_participants WHERE match_id IN (SELECT id FROM v6_legacy_matches);

DELETE FROM match_draft_picks WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM match_draft_offers WHERE match_id IN (SELECT id FROM v6_legacy_matches);
DELETE FROM matches WHERE id IN (SELECT id FROM v6_legacy_matches);

COMMIT;
