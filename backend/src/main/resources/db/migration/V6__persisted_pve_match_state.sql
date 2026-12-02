-- V6: authoritative, persisted PvE match state (Phase 2).
--
-- Matches created before this migration stored only partial draft data with client-chosen
-- player sides. They cannot be resumed by the server-authoritative gameplay API, so they are
-- classified as LEGACY. No row and no column is deleted; the pre-V6 columns stay for those rows.
-- Optional manual cleanup: docs/upgrades/V6-legacy-matches.md.

-- 1. matches ---------------------------------------------------------------------------------

ALTER TABLE matches ALTER COLUMN status TYPE VARCHAR(40);
ALTER TABLE matches ALTER COLUMN status DROP DEFAULT;
UPDATE matches SET status = 'LEGACY';

ALTER TABLE matches
    ADD COLUMN version            BIGINT      NOT NULL DEFAULT 0,
    ADD COLUMN current_set_number INTEGER,
    ADD COLUMN ruleset_version    VARCHAR(40),
    ADD COLUMN ruleset_snapshot   JSONB,
    ADD COLUMN winner_side        VARCHAR(20),
    ADD COLUMN completed_at       TIMESTAMPTZ,
    ADD COLUMN updated_at         TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    ADD COLUMN creation_key_hash  VARCHAR(64);

ALTER TABLE matches
    ADD CONSTRAINT uq_matches_creation_key UNIQUE (creation_key_hash),
    ADD CONSTRAINT chk_matches_status CHECK (status IN (
        'LEGACY', 'DRAFTING', 'MAGIC_SELECTION', 'EVENT_SELECTION', 'AWAITING_DUEL_SUBMISSION', 'MATCH_COMPLETE')),
    ADD CONSTRAINT chk_matches_winner_side CHECK (winner_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    -- NULL-safe: every active-match column must be present (a NULL comparison would pass a CHECK).
    ADD CONSTRAINT chk_matches_active_state CHECK (status = 'LEGACY' OR (current_set_number IS NOT NULL
        AND current_set_number >= 1 AND ruleset_version IS NOT NULL AND ruleset_snapshot IS NOT NULL)),
    ADD CONSTRAINT chk_matches_completion CHECK (
        (status = 'MATCH_COMPLETE') = (winner_side IS NOT NULL AND completed_at IS NOT NULL));

COMMENT ON COLUMN matches.finished IS 'Pre-V6 legacy column; unused since V6 (see status).';
COMMENT ON COLUMN matches.player_one_set_wins IS 'Pre-V6 legacy column; unused since V6 (see match_sets).';
COMMENT ON COLUMN matches.player_two_set_wins IS 'Pre-V6 legacy column; unused since V6 (see match_sets).';
COMMENT ON COLUMN matches.ruleset_snapshot IS 'Rules values and event pool pinned at creation.';
COMMENT ON COLUMN matches.creation_key_hash IS 'SHA-256 of the client Idempotency-Key used to create the match.';

-- Draft ids may be longer than the original 20 characters in future content (widening only).
ALTER TABLE match_draft_offers ALTER COLUMN character_id TYPE VARCHAR(40);
ALTER TABLE match_draft_picks ALTER COLUMN character_id TYPE VARCHAR(40);

-- 2. participants ----------------------------------------------------------------------------

CREATE TABLE match_participants (
    id                UUID PRIMARY KEY,
    match_id          UUID        NOT NULL REFERENCES matches (id),
    seat              VARCHAR(20) NOT NULL CHECK (seat IN ('PLAYER_ONE', 'PLAYER_TWO')),
    kind              VARCHAR(10) NOT NULL CHECK (kind IN ('HUMAN', 'CPU')),
    access_token_hash    VARCHAR(64),
    access_token_used_at TIMESTAMPTZ,
    cpu_strategy         VARCHAR(40),
    deck_snapshot        JSONB       NOT NULL,
    CONSTRAINT uq_participants_seat UNIQUE (match_id, seat),
    CONSTRAINT uq_participants_token UNIQUE (access_token_hash),
    CONSTRAINT chk_participants_human_token CHECK ((kind = 'HUMAN') = (access_token_hash IS NOT NULL)),
    CONSTRAINT chk_participants_token_use CHECK (access_token_used_at IS NULL OR kind = 'HUMAN'),
    CONSTRAINT chk_participants_cpu_strategy CHECK ((kind = 'CPU') = (cpu_strategy IS NOT NULL))
);

COMMENT ON COLUMN match_participants.access_token_hash IS 'SHA-256 of the participant token; the token itself is never stored.';
COMMENT ON COLUMN match_participants.access_token_used_at IS
    'First request authorized by the current token. Once set, a creation retry can no longer replace the token.';
COMMENT ON COLUMN match_participants.deck_snapshot IS 'The 21+8 deck pinned at creation.';

-- 3. sets -----------------------------------------------------------------------------------

CREATE TABLE match_sets (
    id                      UUID PRIMARY KEY,
    match_id                UUID        NOT NULL REFERENCES matches (id),
    set_number              INTEGER     NOT NULL CHECK (set_number >= 1),
    initial_priority_holder VARCHAR(20) NOT NULL CHECK (initial_priority_holder IN ('PLAYER_ONE', 'PLAYER_TWO')),
    player_one_wins         INTEGER     NOT NULL DEFAULT 0 CHECK (player_one_wins BETWEEN 0 AND 3),
    player_two_wins         INTEGER     NOT NULL DEFAULT 0 CHECK (player_two_wins BETWEEN 0 AND 3),
    winner_side             VARCHAR(20) CHECK (winner_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    CONSTRAINT uq_sets_number UNIQUE (match_id, set_number),
    -- CASE keeps the check NULL-safe: the winner is recorded exactly when a side has 3 wins.
    CONSTRAINT chk_sets_winner_matches_score CHECK (CASE
        WHEN winner_side IS NULL THEN player_one_wins < 3 AND player_two_wins < 3
        WHEN winner_side = 'PLAYER_ONE' THEN player_one_wins = 3 AND player_two_wins < 3
        ELSE player_two_wins = 3 AND player_one_wins < 3 END)
);

-- 4. magic selections (2 per player per set) ------------------------------------------------

CREATE TABLE match_magic_selections (
    id          UUID PRIMARY KEY,
    match_id    UUID        NOT NULL REFERENCES matches (id),
    set_number  INTEGER     NOT NULL CHECK (set_number >= 1),
    player_side VARCHAR(20) NOT NULL CHECK (player_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    slot        INTEGER     NOT NULL CHECK (slot BETWEEN 1 AND 2),
    magic_id    VARCHAR(40) NOT NULL,
    -- At most two different cards per player per set (LOCKED).
    CONSTRAINT uq_magic_selections_slot UNIQUE (match_id, set_number, player_side, slot),
    CONSTRAINT uq_magic_selections UNIQUE (match_id, set_number, player_side, magic_id)
);

-- 5. event offers ---------------------------------------------------------------------------

CREATE TABLE match_event_offers (
    id            UUID PRIMARY KEY,
    match_id      UUID        NOT NULL REFERENCES matches (id),
    set_number    INTEGER     NOT NULL CHECK (set_number >= 1),
    duel_number   INTEGER     NOT NULL CHECK (duel_number BETWEEN 1 AND 5),
    chooser_side  VARCHAR(20) CHECK (chooser_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    option_number INTEGER     NOT NULL CHECK (option_number BETWEEN 1 AND 2),
    event_id      VARCHAR(40) NOT NULL,
    CONSTRAINT uq_event_offers_option UNIQUE (match_id, set_number, duel_number, option_number),
    CONSTRAINT uq_event_offers_event UNIQUE (match_id, set_number, duel_number, event_id),
    -- Duel 1: one server-random event, no chooser. Later duels: options for the previous loser.
    CONSTRAINT chk_event_offers_chooser CHECK ((duel_number = 1) = (chooser_side IS NULL)),
    CONSTRAINT chk_event_offers_first_duel_single CHECK (duel_number > 1 OR option_number = 1)
);

-- 6. duels ----------------------------------------------------------------------------------

CREATE TABLE match_duels (
    id              UUID PRIMARY KEY,
    match_id        UUID        NOT NULL REFERENCES matches (id),
    set_number      INTEGER     NOT NULL CHECK (set_number >= 1),
    duel_number     INTEGER     NOT NULL CHECK (duel_number BETWEEN 1 AND 5),
    event_id        VARCHAR(40) NOT NULL,
    priority_holder VARCHAR(20) NOT NULL CHECK (priority_holder IN ('PLAYER_ONE', 'PLAYER_TWO')),
    winner_side     VARCHAR(20) CHECK (winner_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    tie_break       VARCHAR(20) CHECK (tie_break IN ('NONE', 'FINAL_SPEED', 'PRIORITY_MARKER')),
    resolution      JSONB,
    resolved_at     TIMESTAMPTZ,
    CONSTRAINT uq_duels_number UNIQUE (match_id, set_number, duel_number),
    CONSTRAINT uq_duels_scope UNIQUE (id, match_id, set_number),
    -- Every duel's event was offered (and persisted) before the duel started.
    CONSTRAINT fk_duels_event_offer FOREIGN KEY (match_id, set_number, duel_number, event_id)
        REFERENCES match_event_offers (match_id, set_number, duel_number, event_id),
    -- A duel is resolved exactly once: all result columns are written together and never partially.
    CONSTRAINT chk_duels_resolution_complete CHECK (
        (winner_side IS NULL AND tie_break IS NULL AND resolution IS NULL AND resolved_at IS NULL)
        OR (winner_side IS NOT NULL AND tie_break IS NOT NULL AND resolution IS NOT NULL AND resolved_at IS NOT NULL))
);

COMMENT ON COLUMN match_duels.resolution IS 'Immutable resolution: final numbers and ordered explanation steps.';

-- 7. duel submissions -----------------------------------------------------------------------

CREATE TABLE match_duel_submissions (
    id           UUID PRIMARY KEY,
    duel_id      UUID        NOT NULL,
    match_id     UUID        NOT NULL REFERENCES matches (id),
    set_number   INTEGER     NOT NULL CHECK (set_number >= 1),
    player_side  VARCHAR(20) NOT NULL CHECK (player_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
    character_id VARCHAR(40) NOT NULL,
    stance       VARCHAR(10) NOT NULL CHECK (stance IN ('ATTACK', 'DEFENSE', 'SPEED')),
    magic_id     VARCHAR(40),
    submitted_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_submissions_duel_scope FOREIGN KEY (duel_id, match_id, set_number)
        REFERENCES match_duels (id, match_id, set_number),
    -- A fighter must have been drafted by that player in that set.
    CONSTRAINT fk_submissions_drafted_fighter FOREIGN KEY (match_id, player_side, set_number, character_id)
        REFERENCES match_draft_picks (match_id, player_side, set_number, character_id),
    -- Magic must be one of that player's two selected cards for that set (not checked when NULL).
    CONSTRAINT fk_submissions_selected_magic FOREIGN KEY (match_id, set_number, player_side, magic_id)
        REFERENCES match_magic_selections (match_id, set_number, player_side, magic_id),
    CONSTRAINT uq_submissions_per_duel UNIQUE (duel_id, player_side),
    -- A fighter fights at most once per set (LOCKED).
    CONSTRAINT uq_submissions_fighter UNIQUE (match_id, set_number, player_side, character_id)
);

-- A selected magic card is committed at most once per set (LOCKED).
CREATE UNIQUE INDEX uq_submissions_magic
    ON match_duel_submissions (match_id, set_number, player_side, magic_id)
    WHERE magic_id IS NOT NULL;
