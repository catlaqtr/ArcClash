-- V8: the E7 CPU opponent configuration (expansion specification 12, ADR-0010). Additive only: every
-- existing participant keeps its meaning (no CPU deck id, nothing randomized).
--
-- The strategy id (cpu_strategy, e.g. 'cpu2-hard-tactical') already pins the strategy generation,
-- difficulty and personality; the CPU's exact deck is pinned in deck_snapshot as before. These columns
-- record which catalogued CPU deck was chosen and whether the player asked for a random personality
-- or deck, which the match view keeps hidden until the match is over.

ALTER TABLE match_participants
    ADD COLUMN cpu_deck_id                VARCHAR(60),
    ADD COLUMN cpu_deck_randomized        BOOLEAN NOT NULL DEFAULT FALSE,
    ADD COLUMN cpu_personality_randomized BOOLEAN NOT NULL DEFAULT FALSE,
    ADD CONSTRAINT chk_participants_cpu_configuration CHECK (kind = 'CPU'
        OR (cpu_deck_id IS NULL AND NOT cpu_deck_randomized AND NOT cpu_personality_randomized)),
    ADD CONSTRAINT chk_participants_cpu_deck_randomized CHECK (NOT cpu_deck_randomized OR cpu_deck_id IS NOT NULL);

COMMENT ON COLUMN match_participants.cpu_deck_id IS
    'E7: the catalogued CPU deck (cpu-decks.json of the pinned pack) whose card list deck_snapshot pins; NULL for earlier CPUs.';
COMMENT ON COLUMN match_participants.cpu_deck_randomized IS
    'E7: the player asked for a random CPU deck; the view hides the deck until the match is over.';
COMMENT ON COLUMN match_participants.cpu_personality_randomized IS
    'E7: the player asked for a random personality; the view hides it until the match is over.';
