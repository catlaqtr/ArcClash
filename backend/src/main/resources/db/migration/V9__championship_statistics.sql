-- V9: E8 Championship (expansion specification 13.2). Additive only: no existing row or column changes.
--
-- A Championship is ONE match of two or three sets; each set is one match_sets row (unique per match
-- and set number since V6) and each duel one match_duels row. Match wins, set wins and duel wins are
-- therefore counted from three different tables, and a set is never a match of its own.
--
-- 1. A third set is the most any format needs (Quick Duel 1, Championship 3): the database refuses a
--    fourth even if the orchestration ever tried to create one.
-- 2. statistics_sets and statistics_duels read only through statistics_matches (V7), so legacy and
--    local development matches never count in set or duel statistics either. (The pre-V6 columns
--    matches.player_*_set_wins and finished stay unused, as commented in V6.)

ALTER TABLE match_sets
    ADD CONSTRAINT chk_sets_number_at_most_three CHECK (set_number <= 3);

-- Decided sets of countable matches; mode tells a Quick Duel set from a Championship set.
CREATE VIEW statistics_sets AS
    SELECT s.match_id, m.mode, s.set_number, s.player_one_wins, s.player_two_wins, s.winner_side
    FROM match_sets s
    JOIN statistics_matches m ON m.id = s.match_id
    WHERE s.winner_side IS NOT NULL;

-- Resolved duels of countable matches (without the stored resolution document).
CREATE VIEW statistics_duels AS
    SELECT d.match_id, m.mode, d.set_number, d.duel_number, d.event_id, d.winner_side, d.tie_break, d.resolved_at
    FROM match_duels d
    JOIN statistics_matches m ON m.id = d.match_id
    WHERE d.winner_side IS NOT NULL;

COMMENT ON VIEW statistics_sets IS
    'E8: decided sets of statistics_matches only (never legacy or development); one row per set, not per match.';
COMMENT ON VIEW statistics_duels IS
    'E8: resolved duels of statistics_matches only (never legacy or development); one row per duel.';
