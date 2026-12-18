-- V10: E9 Draft Arena (expansion specification 13.4, Q-16). Additive only: no existing row changes
-- meaning. A run drafts one temporary deck (21 characters, then 8 magic, one of three offers each),
-- then plays Quick Duel encounters with it until 7 wins or 3 losses. Encounters are ordinary
-- matches linked to their run; the run's record is updated in the transaction that completes an
-- encounter's match.

CREATE TABLE arena_runs (
    id                    UUID PRIMARY KEY,
    status                VARCHAR(20)  NOT NULL
        CHECK (status IN ('CHARACTER_DRAFT', 'MAGIC_DRAFT', 'ENCOUNTERS', 'COMPLETE', 'ABANDONED')),
    version               BIGINT       NOT NULL DEFAULT 0,
    ruleset_version       VARCHAR(40)  NOT NULL,
    ruleset_hash          VARCHAR(64)  NOT NULL REFERENCES ruleset_documents (content_hash),
    development           BOOLEAN      NOT NULL,
    wins                  INTEGER      NOT NULL DEFAULT 0 CHECK (wins BETWEEN 0 AND 7),
    losses                INTEGER      NOT NULL DEFAULT 0 CHECK (losses BETWEEN 0 AND 3),
    deck_snapshot         JSONB,
    end_reason            VARCHAR(20)  CHECK (end_reason IN ('SEVEN_WINS', 'THREE_LOSSES', 'ABANDONED')),
    access_token_hash     VARCHAR(64)  NOT NULL,
    access_token_used_at  TIMESTAMPTZ,
    creation_key_hash     VARCHAR(64),
    created_at            TIMESTAMPTZ  NOT NULL,
    updated_at            TIMESTAMPTZ  NOT NULL,
    completed_at          TIMESTAMPTZ,
    CONSTRAINT uq_arena_runs_access_token UNIQUE (access_token_hash),
    CONSTRAINT uq_arena_runs_creation_key UNIQUE (creation_key_hash),
    CONSTRAINT chk_arena_runs_not_both_limits CHECK (NOT (wins = 7 AND losses = 3)),
    -- Finished exactly when an end reason and a completion time are recorded.
    CONSTRAINT chk_arena_runs_finished CHECK ((status IN ('COMPLETE', 'ABANDONED')) = (end_reason IS NOT NULL)
        AND (end_reason IS NOT NULL) = (completed_at IS NOT NULL)),
    -- A complete run ended at its seventh win or third loss; an active run has reached neither.
    CONSTRAINT chk_arena_runs_complete_record CHECK (status <> 'COMPLETE'
        OR (end_reason = 'SEVEN_WINS' AND wins = 7) OR (end_reason = 'THREE_LOSSES' AND losses = 3)),
    CONSTRAINT chk_arena_runs_abandoned_reason CHECK (status <> 'ABANDONED' OR end_reason = 'ABANDONED'),
    CONSTRAINT chk_arena_runs_active_record CHECK (status IN ('COMPLETE', 'ABANDONED') OR (wins < 7 AND losses < 3)),
    -- No encounter before the deck is complete, and the completed deck is kept from then on.
    CONSTRAINT chk_arena_runs_drafting_record CHECK (status NOT IN ('CHARACTER_DRAFT', 'MAGIC_DRAFT')
        OR (wins = 0 AND losses = 0 AND deck_snapshot IS NULL)),
    CONSTRAINT chk_arena_runs_deck CHECK (status NOT IN ('ENCOUNTERS', 'COMPLETE') OR deck_snapshot IS NOT NULL),
    CONSTRAINT chk_arena_runs_development_pinned CHECK (development = (ruleset_version LIKE 'dev-%'))
);

-- Every offered card of the run's deck draft, rejected ones included.
CREATE TABLE arena_offers (
    id          UUID PRIMARY KEY,
    run_id      UUID        NOT NULL REFERENCES arena_runs (id),
    kind        VARCHAR(10) NOT NULL CHECK (kind IN ('CHARACTER', 'MAGIC')),
    pick_number INTEGER     NOT NULL,
    slot        INTEGER     NOT NULL CHECK (slot BETWEEN 1 AND 3),
    card_id     VARCHAR(60) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL,
    CONSTRAINT chk_arena_offers_pick CHECK ((kind = 'CHARACTER' AND pick_number BETWEEN 1 AND 21)
        OR (kind = 'MAGIC' AND pick_number BETWEEN 1 AND 8)),
    CONSTRAINT uq_arena_offers_slot UNIQUE (run_id, kind, pick_number, slot),
    -- No card is ever offered twice in a run.
    CONSTRAINT uq_arena_offers_card UNIQUE (run_id, kind, card_id),
    CONSTRAINT uq_arena_offers_pick_card UNIQUE (run_id, kind, pick_number, card_id)
);

CREATE TABLE arena_picks (
    id          UUID PRIMARY KEY,
    run_id      UUID        NOT NULL REFERENCES arena_runs (id),
    kind        VARCHAR(10) NOT NULL CHECK (kind IN ('CHARACTER', 'MAGIC')),
    pick_number INTEGER     NOT NULL,
    card_id     VARCHAR(60) NOT NULL,
    picked_at   TIMESTAMPTZ NOT NULL,
    CONSTRAINT uq_arena_picks_position UNIQUE (run_id, kind, pick_number),
    CONSTRAINT uq_arena_picks_card UNIQUE (run_id, kind, card_id),
    -- Only a card of that pick's offer can be picked.
    CONSTRAINT fk_arena_picks_offer FOREIGN KEY (run_id, kind, pick_number, card_id)
        REFERENCES arena_offers (run_id, kind, pick_number, card_id)
);

CREATE TABLE arena_encounters (
    id               UUID PRIMARY KEY,
    run_id           UUID        NOT NULL REFERENCES arena_runs (id),
    encounter_number INTEGER     NOT NULL CHECK (encounter_number BETWEEN 1 AND 9),
    match_id         UUID        NOT NULL REFERENCES matches (id),
    wins_before      INTEGER     NOT NULL CHECK (wins_before BETWEEN 0 AND 6),
    losses_before    INTEGER     NOT NULL CHECK (losses_before BETWEEN 0 AND 2),
    difficulty       VARCHAR(20) NOT NULL,
    personality      VARCHAR(20) NOT NULL,
    strategy         VARCHAR(60) NOT NULL,
    cpu_deck_id      VARCHAR(60) NOT NULL,
    outcome          VARCHAR(10) CHECK (outcome IN ('WIN', 'LOSS', 'ABANDONED')),
    started_at       TIMESTAMPTZ NOT NULL,
    finished_at      TIMESTAMPTZ,
    CONSTRAINT chk_arena_encounters_number CHECK (encounter_number = wins_before + losses_before + 1),
    CONSTRAINT chk_arena_encounters_finished CHECK ((outcome IS NULL) = (finished_at IS NULL)),
    CONSTRAINT uq_arena_encounters_number UNIQUE (run_id, encounter_number),
    CONSTRAINT uq_arena_encounters_match UNIQUE (match_id),
    -- No CPU deck twice in one run.
    CONSTRAINT uq_arena_encounters_cpu_deck UNIQUE (run_id, cpu_deck_id)
);

-- At most one open encounter per run.
CREATE UNIQUE INDEX uq_arena_encounters_open ON arena_encounters (run_id) WHERE outcome IS NULL;

ALTER TABLE matches
    ADD COLUMN arena_run_id           UUID REFERENCES arena_runs (id),
    ADD COLUMN arena_encounter_number INTEGER,
    ADD CONSTRAINT chk_matches_arena_link CHECK ((arena_run_id IS NULL) = (arena_encounter_number IS NULL)),
    ADD CONSTRAINT chk_matches_arena_quick_duel CHECK (arena_run_id IS NULL OR mode = 'QUICK_DUEL');

COMMENT ON TABLE arena_runs IS
    'E9: one Draft Arena run: its pinned ruleset, deck draft state, completed deck, record and end.';
COMMENT ON TABLE arena_encounters IS
    'E9: one encounter of a run: its match and the drawn opponent (shown only after that match is over).';
COMMENT ON COLUMN matches.arena_run_id IS
    'E9: the Draft Arena run this match is an encounter of; NULL for ordinary matches.';

-- Statistics: arena encounters are counted with their run, never as ordinary matches. The column list
-- of statistics_matches only grows (new matches columns appear at its end), so the set and duel views
-- built on it stay valid.
CREATE OR REPLACE VIEW statistics_matches AS
    SELECT * FROM matches WHERE status <> 'LEGACY' AND NOT development AND arena_run_id IS NULL;

CREATE VIEW statistics_arena_runs AS
    SELECT id, ruleset_version, status, end_reason, wins, losses, created_at, completed_at
    FROM arena_runs
    WHERE NOT development AND status IN ('COMPLETE', 'ABANDONED');

COMMENT ON VIEW statistics_arena_runs IS
    'E9: finished non-development Draft Arena runs, one row per run; their encounters are not in statistics_matches.';
