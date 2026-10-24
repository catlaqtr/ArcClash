
CREATE TABLE matches (
                         id UUID PRIMARY KEY,
                         mode VARCHAR(20) NOT NULL
                             CHECK (mode IN ('QUICK_DUEL', 'CHAMPIONSHIP')),
                         player_one_set_wins INTEGER NOT NULL DEFAULT 0,
                         player_two_set_wins INTEGER NOT NULL DEFAULT 0,
                         finished BOOLEAN NOT NULL DEFAULT FALSE,
                         created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);
