CREATE TABLE match_draft_offers(
                                  id UUID PRIMARY KEY,
                                  match_id UUID NOT NULL REFERENCES matches(id),
                                  player_side VARCHAR(20) NOT NULL,
                                  CHECK (player_side IN ('PLAYER_ONE', 'PLAYER_TWO')),
                                  set_number INTEGER NOT NULL CHECK (set_number > 0),
                                  pick_number INTEGER NOT NULL CHECK (pick_number BETWEEN 1 AND 5),
                                  character_id VARCHAR(20) NOT NULL,
                                  option_number INTEGER NOT NULL CHECK (option_number BETWEEN 1 AND 3),
                                  UNIQUE (match_id, player_side,set_number,pick_number,option_number),
                                  UNIQUE (match_id, player_side,character_id,set_number,pick_number)



);