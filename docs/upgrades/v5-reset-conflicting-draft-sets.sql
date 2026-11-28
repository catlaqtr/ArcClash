-- DESTRUCTIVE, LOCAL DEVELOPMENT DATA ONLY. Run manually, after reviewing the output of
-- v5-find-conflicting-draft-sets.sql. See docs/upgrades/V5-draft-uniqueness.md.
--
-- Deletes the stored draft offers and picks of exactly the (match, player, set) combinations
-- that the find query reports, so those drafts can be done again. Matches and all other draft
-- data are kept. Runs as one transaction: either everything below is applied or nothing is.
BEGIN;

CREATE TEMPORARY TABLE v5_conflicting_draft_sets ON COMMIT DROP AS
SELECT DISTINCT match_id, player_side, set_number
FROM match_draft_offers
GROUP BY match_id, player_side, set_number, character_id
HAVING COUNT(*) > 1;

DELETE FROM match_draft_picks AS pick
USING v5_conflicting_draft_sets AS conflict
WHERE pick.match_id = conflict.match_id
  AND pick.player_side = conflict.player_side
  AND pick.set_number = conflict.set_number;

DELETE FROM match_draft_offers AS offer
USING v5_conflicting_draft_sets AS conflict
WHERE offer.match_id = conflict.match_id
  AND offer.player_side = conflict.player_side
  AND offer.set_number = conflict.set_number;

COMMIT;
