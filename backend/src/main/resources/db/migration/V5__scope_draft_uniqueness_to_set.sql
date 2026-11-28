-- Draft rules are per set (LOCKED, design section 3.3):
--   * Every Championship set is a fresh draft from the full 21-card deck, so a character
--     drafted in an earlier set may be drafted again in a later set.
--   * Within one set, a character can be offered at most once: rejected cards never return.
--
-- V3/V4 scoped these constraints incorrectly. Applied migrations are never edited, so the
-- constraints are replaced here.
--
-- Note: local development databases that contain draft data created before this fix may hold
-- duplicate offers within a set and make this migration fail. No such data was ever deployed;
-- reset the local database instead (see README).

ALTER TABLE match_draft_picks
    DROP CONSTRAINT match_draft_picks_match_id_player_side_character_id_key;

ALTER TABLE match_draft_picks
    ADD CONSTRAINT uq_draft_picks_set_character
        UNIQUE (match_id, player_side, set_number, character_id);

ALTER TABLE match_draft_offers
    DROP CONSTRAINT match_draft_offers_match_id_player_side_character_id_set_nu_key;

ALTER TABLE match_draft_offers
    ADD CONSTRAINT uq_draft_offers_set_character
        UNIQUE (match_id, player_side, set_number, character_id);
