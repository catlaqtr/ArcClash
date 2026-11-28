-- READ-ONLY. Lists every (match, player, set) whose stored draft offered the same character
-- more than once. Such rows were produced by builds before the V5 draft fix and make
-- migration V5 fail. See docs/upgrades/V5-draft-uniqueness.md.
SELECT match_id,
       player_side,
       set_number,
       string_agg(character_id, ', ' ORDER BY character_id) AS repeated_characters
FROM (
    SELECT match_id, player_side, set_number, character_id
    FROM match_draft_offers
    GROUP BY match_id, player_side, set_number, character_id
    HAVING COUNT(*) > 1
) repeated
GROUP BY match_id, player_side, set_number
ORDER BY match_id, player_side, set_number;
