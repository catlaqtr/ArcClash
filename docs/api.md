# ArcClash PvE API (Phase 2)

Base paths: `/api/matches` (matches) and `/api/content` (public reference content). JSON over HTTP.
All responses about a match carry `Cache-Control: no-store`, because they contain private player
data.

> **Prototype authorization.** Access uses per-match participant tokens
> ([ADR-0002](decisions/ADR-0002-prototype-participant-tokens.md)). They are **not** production
> authentication. Accounts, authentication and match ownership must be completed before any public
> deployment (design Milestone 7).

## Flow

```
POST /api/matches                      → DRAFTING (CPU already drafted; your first offer is ready)
POST …/draft-picks          ×5         → MAGIC_SELECTION
POST …/magic-selection                 → AWAITING_DUEL_SUBMISSION (random public event, CPU committed)
POST …/duel-submissions                → result; then one of:
      MATCH_COMPLETE                     (a side reached 3 duel wins)
      AWAITING_DUEL_SUBMISSION           (you won: the CPU chose the next event)
      EVENT_SELECTION → POST …/event-choice → AWAITING_DUEL_SUBMISSION   (you lost)
```

Every command returns your updated **match view**. The view's `awaiting` field says what the server
expects next: `YOUR_DRAFT_PICK`, `YOUR_MAGIC_SELECTION`, `YOUR_EVENT_CHOICE`,
`YOUR_DUEL_SUBMISSION` or `NOTHING`.

## Authentication

Send the participant token on every match-specific request:

```
Authorization: Bearer <participantToken>
```

The token is accepted only in this header, never in the URL.

| Situation | Response |
|---|---|
| Header missing | 401 `participant-token-required` (`WWW-Authenticate: Bearer`) |
| Header or token malformed | 401 `participant-token-malformed` |
| Token unknown, or belongs to another match | 404 `match-not-found` (existence is not revealed) |

No request names a player side; the token decides who acts. The CPU has no token, so it can never
be acted for.

## Endpoints

### Current content — `GET /api/content/current`

Public and read-only: no token, no player data. `Cache-Control: no-cache`.

It describes the content **new** matches pin (`StarterContent.FOR_NEW_MATCHES`): the starter deck,
the event pool, the synergy tables and the counter rules, for the starter deck overview and rules
reference. It is separate from match snapshots. **An existing match always renders its own pinned
content from its match view, never from this resource**; after a content change this resource shows
the new content while older matches keep theirs.

```json
{
  "rulesetVersion": "prototype-2",
  "factions": ["Knight", "Mage", "Ninja", "Pirate"],
  "characters": [ { "id": "ninja_moon_veil", "name": "Moon Veil", "factions": ["Ninja"], "attack": 5, "defense": 7, "speed": 9 }, … ],
  "magic": [ { "id": "flame-blade", "name": "Flame Blade", "description": "Your fighter gains +3 ATK.",
               "effects": [ { "kind": "STAT_CHANGE", "target": "SELF", "stat": "ATTACK", "amount": 3 } ] }, … ],
  "events": [ { "id": "knights-kingdom", "name": "Knight's Kingdom", "description": "…",
                "effects": [ { "kind": "STAT_CHANGE", "target": "FACTION_FIGHTERS", "faction": "Knight", "stat": "DEFENSE", "amount": 3 },
                             { "kind": "STAT_CHANGE", "target": "FACTION_FIGHTERS", "faction": "Pirate", "stat": "ATTACK", "amount": -1 } ] }, … ],
  "rosterSynergies": [ { "id": "ninja-pack", "faction": "Ninja",
                         "tiers": [ { "minimumCount": 2, "name": "Ninja Pack I", "effects": [ … ] },
                                    { "minimumCount": 3, "name": "Ninja Pack II", "effects": [ … ] } ] }, … ],
  "battleOrderSynergies": [ { "id": "surprise-raid", "name": "Surprise Raid", "fromFaction": "Ninja", "toFaction": "Pirate",
                              "effects": [ … ] }, … ],
  "counterCycle": [ { "stance": "ATTACK", "beats": "SPEED" }, { "stance": "DEFENSE", "beats": "ATTACK" },
                    { "stance": "SPEED", "beats": "DEFENSE" } ],
  "counterBonus": 4
}
```

- `characters` (21) and `magic` (8) are in deck order, `events` in pool order. Characters have the
  same shape as cards in the match view.
- Only the highest roster tier reached applies; a battle-order synergy applies to your fighter of
  `toFaction` when your previous fighter in the set was `fromFaction`.

**Effects** use one vocabulary for magic, events and synergies. Fields that do not apply are
omitted.

| `kind` | Other fields |
|---|---|
| `STAT_CHANGE` | `target`, `stat`, `amount` (and `faction` for `FACTION_FIGHTERS`) |
| `POWER_CHANGE` | `target`, `amount` (direct Duel Power) |
| `SWAP` | `target`, `first`, `second` |
| `SHIELD` | `target` (`SELF`) |
| `FORCE_STANCE` | `target`, `stance` |
| `RANDOMIZE_STANCE`, `CANCEL_COUNTER_BONUS` | `target` |

`target` is `SELF` or `OPPONENT` relative to the card's owner, or `ALL_FIGHTERS` /
`FACTION_FIGHTERS` for events. A `POST` returns 405 `method-not-allowed`.

### Create a match — `POST /api/matches`

```json
{ "mode": "QUICK_DUEL" }
```

`mode` is `QUICK_DUEL` (one set) or `CHAMPIONSHIP` (E8: best of three sets, the first to two set
wins; every set a fresh draft and magic choice with the same deck, see `sets` in the view). Both
work for Standard and development matches, with every CPU and deck option.

Optional header: `Idempotency-Key: <32–128 chars of A-Z a-z 0-9 - _>`.

- **It is a credential.** Until your participant token is first used, anyone who presents the
  same key and body can obtain a new token for the match. Treat it like a password.
  - Send it only in this header, never in a URL.
  - Never log it.
  - Discard it once your first request with the token has succeeded.
- **Generate it from a cryptographically secure random generator with at least 128 bits of
  entropy.** For example, use 24 random bytes encoded as base64url without padding (32
  characters, 192 bits), or 16 random bytes as 32 hex characters (128 bits).
  - A single random UUID is **not enough**: a version-4 UUID carries only 122 random bits.
  - Timestamps, counters, hashes of user data and other derived values are not acceptable.
- **The server cannot measure entropy.** It rejects only keys that are obviously not random:
  fewer than 8 distinct characters, such as `0000…` or the nil UUID. Passing that check (or the
  length check) does **not** show that a key is random enough.

- **201 Created** with `Location: /api/matches/{id}`. The body is the only place the token is
  ever shown:

  ```json
  { "matchId": "…", "participantToken": "…43 chars…", "tokenType": "Bearer", "match": { …view… } }
  ```

- **200 OK:** a retry with the same `Idempotency-Key` and body, while the previously issued token
  has **never been used**, within 10 minutes and before your first draft pick. You get the **same
  match with a newly issued token**, and earlier tokens stop working.
  - Your first request with a token (any endpoint, even a rejected command) ends this for good.
    After that the key can never replace your token.
  - If you sent several attempts at once, only the token of the last completed attempt works. If
    a token from a creation response gets 404 `match-not-found` before you ever used it, retry
    with the same key to get a fresh one.
- **409 `creation-replay-expired`:** a retry after your token was used, after 10 minutes or after
  your first pick. Use the token you have, or create a new match.
- **422 `idempotency-key-reused`:** the same key with a different body.
- **400 `idempotency-key-malformed`:** the key doesn't have the required format.
- **422 `unsupported-match-mode`:** a mode the server's policy does not offer. Since E8 both modes
  are offered, so the code is only reachable on a server configured with a narrower policy; nothing
  is created.
- **400:** an unknown or missing mode value.

#### Development matches (E4, local only)

```json
{ "mode": "QUICK_DUEL", "developmentPack": "dev-e4-lab" }
```

`developmentPack` (optional, at most 40 characters) plays the match on a local development
ruleset under resolution contract v3. Without it, matches use the Standard ruleset (`prototype-2`),
as before.
- **404 `development-content-unavailable`:** development content is switched off on this server
  (the default, and always in production), or the pack is unknown.
- An existing development match stays playable when development content is later switched off
  locally (its ruleset is stored), but every request for it is 404
  `development-content-unavailable` on a server running the `production` profile.
- The pack is part of the request body, so a creation retry must repeat it. A different pack with
  the same `Idempotency-Key` is 422 `idempotency-key-reused`.

#### Custom decks (E6, development packs only)

```json
{ "mode": "QUICK_DUEL", "developmentPack": "dev-e5-wave1",
  "deck": { "characterIds": [ …21 ids… ], "magicIds": [ …8 ids… ] } }
```

`deck` (optional) is the player's own deck for the match; without it the player gets the pack's
ready-made deck. Unless a CPU deck is chosen (E7, below), the CPU plays the pack's ready-made deck; it never reads the player's.
- The server validates the deck against the pack's ruleset (spec 4.1) and stores it as the
  player's deck snapshot of this match. Nothing the browser does later (editing or deleting the
  saved deck) changes the match.
- **422 `deck-size`:** not exactly 21 characters and 8 magic cards. **422 `duplicate-card`:** a
  card listed twice. **422 `unknown-card`:** a card the ruleset does not have. Nothing is created.
- **422 `custom-deck-unsupported`:** `deck` without `developmentPack`. Standard matches use the
  fixed starter deck.
- **400 `invalid-request`:** a list longer than 64 ids, a blank id or an id longer than 80
  characters.
- The deck is part of the request body: a creation retry must repeat it exactly. A different
  deck with the same `Idempotency-Key` is 422 `idempotency-key-reused`.
- Faction magic stays usable only by eligible fighters during the match; a deck with faction
  magic and no fighter of that faction is valid (a warning in the deck builder, never a refusal).

#### CPU opponent (E7, development packs with CPU decks)

```json
{ "mode": "QUICK_DUEL", "developmentPack": "dev-e5-wave4",
  "cpu": { "difficulty": "hard", "personality": "tactical", "deck": "cpu-ninja-pirate" } }
```

`cpu` (optional) chooses the CPU opponent: one of the five difficulties (`beginner`, `easy`,
`normal`, `hard`, `expert`), one of the six personalities (`aggressive`, `defensive`, `tactical`,
`combo`, `gambler`, `adaptive`) or `random`, and one of the pack's CPU decks or `random`. A
missing `personality` or `deck` means `random`. The ids are listed by the development content endpoint.
- The match pins the ladder strategy `cpu2-<difficulty>-<personality>` and the CPU deck's 21
  characters and 8 magic cards as the CPU's deck snapshot. A later change to the deck file never
  changes the match.
- `random` choices are drawn by the server when the match is created, pinned, and kept on a
  creation retry. Until the match is complete, the view does not say what was drawn.
- Without `cpu`, a development match keeps the E4 development CPU (`dev-basic-v3`) with the
  pack's ready-made deck, as before.
- The CPU never reads the player's deck, offers, picks, roster, magic selection or pending
  submission, whatever the difficulty (ADR-0010). It commits its choice when the duel opens.
- **422 `cpu-options-unsupported`:** `cpu` without `developmentPack`, or with a pack that has no
  CPU decks. **422 `cpu-option-unknown`:** an unknown difficulty, personality or deck. Nothing is
  created.
- **400 `invalid-request`:** a blank `difficulty`, or a value longer than 20 characters (60 for
  `deck`).
- `cpu` is part of the request body: a creation retry must repeat it exactly. A different `cpu`
  with the same `Idempotency-Key` is 422 `idempotency-key-reused`.

### Development content — `GET /api/development/content`

Only when the server runs with `arcclash.development-content.enabled=true` (local development);
otherwise 404 `development-content-unavailable`.

```json
{ "packs": [ { "id": "dev-e4-lab", "label": "…", "description": "…", "rulesetVersion": "dev-e4-lab",
               "contentHash": "…64 hex…", "counterBonus": 4, "factions": [ … ],
               "characters": [ { "id": "…", "name": "…", "factions": [ … ], "attack": 7, "defense": 5,
                                 "speed": 8, "ability": { "name": "…", "rulesText": "…" } }, … ],
               "magic": [ { "id": "…", "name": "…", "description": "…", "faction": "Ninja",
                            "unsuppressible": true }, … ],
               "events": [ … ], "synergies": [ …SynergyInfo… ],
               "deck": { "characterIds": [ … ], "magicIds": [ … ] }, "warnings": 0,
               "cpu": { "difficulties": [ { "id": "beginner", "name": "Beginner", "description": "…" }, … ],
                        "personalities": [ { "id": "aggressive", "name": "Aggressive", "description": "…" }, … ],
                        "decks": [ { "id": "cpu-ninja-pirate", "name": "…", "archetype": "…",
                                     "primaryFactions": [ "Ninja", "Pirate" ], "splashFaction": "Mage",
                                     "suggestedPersonality": "combo", "theme": "…", "strengths": "…",
                                     "weaknesses": "…", "combinations": "…", "intendedChain": "…" }, … ] } } ] }
```

Development packs are provisional test fixtures, not game content. Their texts come from the
server's rules-text generator. `cpu` (E7) is present only for packs with CPU decks (today
`dev-e5-wave4`). It lists the CPU opponent options with their descriptions. Each deck is
described without its card list, which stays private to the CPU; `splashFaction` and
`intendedChain` may be `null`.

### Decks (E6) — collection, validation and analysis

Only for rulesets that accept custom decks: today the local development packs, so these endpoints
are 404 `development-content-unavailable` when development content is off (always in
production) or the ruleset is unknown or not offered (`prototype-2` included). They store nothing:
saved decks live in the browser until accounts exist (spec 4.4).

#### `GET /api/decks/collection/{ruleset}`

Every card of the ruleset (all available; nothing is unlocked) with the data the builder
filters on, the generated rules texts and the deck sizes. `ETag` is the content hash
(`Cache-Control: no-cache`); `If-None-Match` with it answers 304.

```json
{ "ruleset": "dev-e5-wave1", "label": "…", "description": "…", "contentHash": "…64 hex…",
  "development": true, "counterBonus": 4,
  "deckRules": { "characters": 21, "magic": 8, "rosterSize": 5 },
  "factions": [ "Ninja", "Pirate", "Knight", "Mage" ],
  "characters": [ { "id": "ninja_shadow_blade", "name": "Shadow Blade", "faction": "Ninja",
                    "attack": 8, "defense": 4, "speed": 8, "total": 20, "strength": "MODERATE",
                    "ability": { "name": "Ambush Strike", "rulesText": "…" },
                    "abilityCategories": [ "battle-order" ], "effectKinds": [ "STAT_CHANGE" ] }, … ],
  "magic": [ { "id": "ninja-shadow-feint", "name": "Shadow Feint", "description": "…",
               "faction": "Ninja", "category": "stance", "unsuppressible": false,
               "effectKinds": [ "RANDOMIZE_STANCE", "STAT_CHANGE" ] }, … ],
  "synergies": [ …SynergyInfo… ],
  "readyMadeDeck": { "characterIds": [ … ], "magicIds": [ … ] } }
```

`faction` of a magic card is absent for universal magic. `abilityCategories` are the ability's
tags; `effectKinds` the kinds of its effect clauses.

#### `POST /api/decks/validation`

```json
{ "ruleset": "dev-e5-wave1", "characterIds": [ … ], "magicIds": [ … ] }
```

The same checks as match creation, as findings (`Cache-Control: no-store`). `valid` is true
exactly when there is no error; warnings never block a match.

```json
{ "ruleset": "dev-e5-wave1", "contentHash": "…", "valid": false,
  "errors": [ { "code": "DUPLICATE_CARD", "path": "characterIds[1]", "message": "…" } ],
  "warnings": [ { "code": "FACTION_MAGIC_UNUSABLE", "path": "magicIds[0]", "message": "…" } ] }
```

Error codes: `DECK_SIZE` (path `characterIds` or `magicIds`), `DUPLICATE_CARD`, `UNKNOWN_CARD`.
Warning codes: `FACTION_MAGIC_UNUSABLE` (no fighter of the magic's faction), `FACTION_MAGIC_RARE`
(one or two), `FEW_UNIVERSAL_MAGIC`. `message` is a developer text; clients phrase findings from
`code` and `path`. Lists are bounded as at creation (400).

#### `POST /api/decks/analysis`

The same body; the validation above plus an analysis computed by the rules engine
(`game.v3.deck.DeckAnalysis`). Unknown and repeated ids are left out of the analysis.

```json
{ "ruleset": "…", "contentHash": "…", "validation": { …as above… },
  "analysis": {
    "characterCount": 21, "magicCount": 8,
    "factions": [ { "faction": "Ninja", "characters": 6, "magic": 1 }, … ],
    "stats": { "averageAttack": 7.4, "averageDefense": 5.6, "averageSpeed": 6.0, "averageTotal": 19.1,
               "distribution": [ { "stat": "ATTACK", "values": [ { "value": 5, "count": 2 }, … ] }, … ] },
    "abilityCategories": [ { "category": "stat-manipulation", "count": 4 }, … ],
    "tiers": [ { "synergyId": "…", "faction": "Ninja", "tier": "II", "minimumCount": 3,
                 "maximumCount": 4, "deckCount": 6 } ],
    "partnerships": [ { "synergyId": "…", "first": "Ninja", "second": "Pirate", "beneficiary": "Ninja" } ],
    "pairs": [ { "synergyId": "…", "from": "Ninja", "to": "Pirate", "sameFaction": false } ],
    "chains": [ { "synergyId": "…", "first": "Ninja", "second": "Pirate", "third": "Knight" } ],
    "magic": [ { "magicId": "…", "faction": "Mage", "eligibleCharacters": 5,
                 "offeredChance": 0.998, "status": "USABLE" } ] } }
```

Synergies here are **potential**: a synergy is listed when the real `SynergyEngine` selects it for
some five-fighter roster the deck can supply and some order of play. Whether it applies in a match
depends on the roster actually drafted and the order fighters are played. `offeredChance` is the
chance that at least one eligible character is among the 15 offered in a set (null for universal
magic); `status` is `UNIVERSAL`, `USABLE`, `RARE` (one or two eligible) or `UNUSABLE`.

### Duel Lab — `POST /api/practice/duel-lab`

A single stateless duel on the real contract-v3 engine (`SynergyEngine` and `DuelEngineV3`). It
needs development content to be switched on, needs no token, and stores and counts nothing.

```json
{ "ruleset": "dev-e4-lab", "seed": 4242, "eventId": "…", "priorityHolder": "PLAYER_ONE",
  "playerOne": { "roster": [ 5 ids ], "fighterId": "…", "stance": "ATTACK", "magicId": "…" },
  "playerTwo": { "roster": [ 5 ids ], "fighterId": "…", "stance": "DEFENSE" },
  "history": [ { "winner": "PLAYER_ONE",
                 "playerOne": { "fighterId": "…", "finalStance": "SPEED" },
                 "playerTwo": { "fighterId": "…", "finalStance": "DEFENSE" } } ] }
```

- `history` holds up to four earlier duels of the set, in order. They give the score, the fighters
  already used and the battle-order history.
- Bounded input: exactly five roster ids per side, at most four history duels, ids of at most 80
  characters (the ruleset id at most 40); anything else is 400 `invalid-request` before any rule
  runs. One request resolves exactly one duel.
- `seed` (0 to 2^53 − 1) is optional. If it is missing, the server chooses one below 2^52 and returns it. The
  same request and seed always give the same result.
- **200:** `{ruleset, contentHash, seed, duelNumber, playerOneWins, playerTwoWins, priorityHolder,
  duel, playerOneSynergies, playerTwoSynergies, playerOne, playerTwo}`.
  - `duel` is a contract-v3 duel result, as in match views.
  - `playerOneSynergies` and `playerTwoSynergies` are the synergies the server selected:
    `{characterId, tier, partnership, battleOrder, replacedPair}`.
  - `playerOne` and `playerTwo` are the final calculations: `baseStats`, `finalStats`,
    `submittedStance`, `finalStance`, `baseTotal`, `stanceStatValue`, `countered`, `counterBonus`,
    `counterBonusCancelled`, `directPowerModifier`, `power`.
- **422 `invalid-practice-setup`** with a fixed reason (unknown event or card, a duplicate roster
  entry, a history fighter outside the roster or used twice, a set already won).
- **422 rule violations** as in real play: `character-not-in-roster`, `character-already-played`,
  `magic-faction-mismatch`, `magic-suppressed-by-event`.
- **404 `development-content-unavailable`** when switched off or for an unknown pack.
- Responses are `Cache-Control: no-store`.

### Draft Arena (E9, development packs with CPU decks) — `/api/arena/runs`

A run drafts one temporary deck (21 characters, then 8 magic, one of three offers per pick) and plays
it in Quick Duel encounters against CPU opponents until 7 wins or 3 losses (spec 13.4). Local
development only: every run is a development run and is refused when development content is off.

**Create a run — `POST /api/arena/runs`**, `Idempotency-Key` header required, body
`{"developmentPack":"dev-e5-wave4"}`. 201 with `Location` and
`{"runId":"…","participantToken":"…","tokenType":"Bearer","run":{…}}` (the run view below). The run token works like a
match token: send it as `Authorization: Bearer …` on every run request, store it, never put it in a
URL. A retry with the same key and body before the token's first use, within 10 minutes and before
the first pick returns the same run with a fresh token (200); otherwise the rules of match creation
apply (`creation-replay-expired`, `idempotency-key-reused`). 422 `arena-unsupported` for a pack
without CPU decks or too small for a run (today only `dev-e5-wave4` qualifies); 404
`development-content-unavailable` when development content is off.

**Read the run — `GET /api/arena/runs/{runId}`.** Responses are `Cache-Control: no-store`.

| Field | Meaning |
|---|---|
| `runId`, `status`, `rulesetVersion`, `development`, `version` | `status`: `CHARACTER_DRAFT`, `MAGIC_DRAFT`, `ENCOUNTERS`, `COMPLETE`, `ABANDONED`. `version` strictly increases with every change |
| `wins`, `losses`, `winsToComplete` (7), `lossesToEliminate` (3), `maxEncounters` (9) | The record and the limits |
| `draft` | Only while drafting: `kind` (`CHARACTER`, `MAGIC`), `pickNumber`, `picks` (21 or 8), `offer` (3 card ids, stored: a reload never changes it) |
| `deck` | `characterIds`, `magicIds` picked so far, in pick order; `complete` once 21 + 8 |
| `nextEncounter` | Only between encounters of an active run: `encounterNumber`, `difficulty` |
| `openEncounter` | The number of the encounter being played, or `null` |
| `encounters` | Every encounter: `encounterNumber`, `matchId`, `difficulty`, `outcome` (`WIN`, `LOSS`, `ABANDONED`, `null` while open), `yourDuelWins`, `opponentDuelWins`; `personality`, `strategy` and `cpuDeck` (`id`, `name`, `archetype`, `primaryFactions`) are `null` until the encounter's match is complete |
| `endReason` | `SEVEN_WINS`, `THREE_LOSSES`, `ABANDONED`, or `null` |
| `createdAt`, `completedAt` | Timestamps |

Card ids are those of the pack's public content (`GET /api/decks/collection/{ruleset}`).

**Commands** (all position-keyed like match commands; a repeat with the same content is a replay
returning the current view, a different card for the same pick is 409 `already-submitted`, an old
position 409 `stale-position`, the wrong phase 409 `wrong-phase`, a finished run 409
`arena-finished`):

| Endpoint | Body | Effect |
|---|---|---|
| `POST /api/arena/runs/{id}/character-picks` | `{"pickNumber":1,"characterId":"…"}` | Takes one of the three offered characters (422 `card-not-offered` otherwise); the next offer, or after pick 21 the first magic offer, is drawn and stored in the same transaction |
| `POST /api/arena/runs/{id}/magic-picks` | `{"pickNumber":1,"magicId":"…"}` | The same for magic; after pick 8 the deck is complete and the run moves to `ENCOUNTERS` |
| `POST /api/arena/runs/{id}/encounters` | `{"encounterNumber":1}` | Opens the next encounter: draws the CPU deck and personality, stores them and creates its Quick Duel. 200 `{"runId":"…","encounterNumber":n,"matchId":"…","participantToken":"…","tokenType":"Bearer","run":{…},"match":{…}}` (`match`: the encounter's match view); the match is then played with the ordinary match endpoints and that token. Repeating it for the open encounter re-issues a token only while the previous one was never used; afterwards 409 `encounter-in-progress` |
| `POST /api/arena/runs/{id}/abandon` | `{"confirm":true}` | Ends the run as `ABANDONED` (422 `abandon-unconfirmed` without `confirm: true`). An open encounter is marked abandoned and its match token stops working; its match keeps its state. Repeating it is a replay; a complete run is 409 `arena-finished` |

When an encounter's match completes, the same transaction records its outcome and the run's record;
the seventh win or third loss completes the run. The drawn opponent is fixed when the encounter
opens and never redrawn. Arena encounters are development matches and carry
`arena: {"runId":"…","encounterNumber":n}` in their match view (`null` for every other match); they
and their runs are never counted in statistics.

### Read your view — `GET /api/matches/{matchId}`

It never generates or changes anything in the match. (The first request with a new token, including
this one, records that the token is in use; see creation retries above.) All of a view's data comes
from one consistent database snapshot, even while commands on the same match commit.

### Commands

Each command names the position it fills. That detects stale clients and makes retries safe.

| Endpoint | Body |
|---|---|
| `POST /api/matches/{id}/draft-picks` | `{"setNumber":1,"pickNumber":1,"characterId":"ninja_moon_veil"}` |
| `POST /api/matches/{id}/magic-selection` | `{"setNumber":1,"magicIds":["flame-blade","time-snare"]}` |
| `POST /api/matches/{id}/event-choice` | `{"setNumber":1,"duelNumber":2,"eventId":"heavy-fog"}` |
| `POST /api/matches/{id}/duel-submissions` | `{"setNumber":1,"duelNumber":1,"characterId":"ninja_moon_veil","stance":"SPEED","magicId":"flame-blade"}` (`magicId` optional) |

Rules enforced:
- A pick must come from your current offer.
- Magic: exactly 2 different cards from your 8.
- An event must be one of the two you were offered.
- A fighter fights once per set; each selected magic card is used once per set, at most one per
  duel. A committed card is consumed when the duel resolves, even if Spell Shield negates it; using
  it again gives 422 `magic-already-used`.
- `stance` is `ATTACK`, `DEFENSE` or `SPEED`.

## Retries and concurrency

- **Same position, same content** (e.g. a lost response): a **replay**. 200 with your current view
  (never older than the original response); nothing changes. The token is checked first, as on
  every request.
- **Same position, different content:** 409 `already-submitted`.
- **Not the current position:** 409 `stale-position`. Reload the view.
- **Wrong phase for the command:** 409 `wrong-phase`. A finished match returns 409
  `match-finished`.
- **Concurrent requests on one match are serialized on the server.** Identical parallel requests
  all receive the same result with a single effect. A duel resolves exactly once, and no fighter or
  magic card is consumed twice.
- **Rejected commands (4xx) never consume anything.**

## The match view

All fields are always present (`null` or empty when not applicable).

| Field | Meaning |
|---|---|
| `matchId`, `mode`, `status`, `rulesetVersion` | Identity, format, phase, pinned ruleset: `prototype-2` for matches created since 2026-12-02, `prototype-1` for older ones. A match keeps its ruleset, cards and rules for its whole life |
| `you` | Your seat (`PLAYER_ONE`) |
| `setNumber`, `duelNumber` | Current set; current or latest duel of that set (`null` before duel 1) |
| `awaiting` | What the server waits for from you |
| `score` | `yourDuelWins`, `opponentDuelWins` (current set; reset at every set start), `yourSetWins`, `opponentSetWins` |
| `priorityHolder` | Who wins the next full tie (alternating marker) |
| `activeEvent` | The public event of the current/latest duel (`id`, `name`, `description`) |
| `draft` | Only while drafting: `pickNumber` and your `currentOffer` (3 cards) |
| `roster` | Your own drafted fighters this set, each with `played` (a new set starts with a new draft) |
| `magic` | `deck` (your 8 cards, only during magic selection) and `selected` (your 2, each with `used`) |
| `yourSynergies` | Your own synergies, computed by the server (see below). Never opponent data |
| `eventChoice` | Only when you must choose: your 2 options |
| `opponent` | `seat`, `kind` (`CPU`), `ready` (it has committed for the current duel; readiness only), `fightersRemaining`, `revealedFighters`, `revealedMagic`; `cpu` (E7, only for a ladder CPU): `strategy`, `difficulty`, `personality`, `personalityRandomized`, `deck` (`id`, `name`, `archetype`, `primaryFactions`), `deckRandomized`. A randomly drawn personality (and so `strategy`) or deck is `null` until the match is complete |
| `duels` | Every resolved duel: `event`, `winner`, `tieBreak`, and for both sides `fighter`, `stance` (submitted), `finalStance` (after stance-changing effects), `magic`, `finalStats`, `finalPower`, `counterBonus` and `directPowerModifier`; plus the ordered `steps` explanation log. Results are shown exactly as stored when the duel resolved, never recalculated |
| `arena` | E9: for a Draft Arena encounter `runId` and `encounterNumber`; `null` for every other match |
| `sets` | E8: every set started so far, in order: `setNumber`, `yourDuelWins`, `opponentDuelWins`, `winner` (`null` while the set is open). One entry for a Quick Duel |
| `winner` | Match winner once complete |
| `version` | Strictly increases with every change to the match; replays and rejected commands leave it unchanged. Responses can arrive out of order, so keep the view with the highest version |

Cards appear as `{id, name, factions, attack, defense, speed}`; magic and events as
`{id, name, description}`.

### `yourSynergies`

Computed by the server with the match's **pinned** synergy rules, from **your own** drafted roster
and **your own** previous fighter only. Which synergies apply to a fighter is decided by the same
rules the Duel Engine uses, so clients never re-implement synergy rules. Added after Phase 3; a
client must accept views without it.

```json
"yourSynergies": {
  "roster": [ { "id": "ninja-pack", "faction": "Ninja", "count": 2,
                "activeTier": { "minimumCount": 2, "name": "Ninja Pack I", "effects": [ … ] },
                "nextTier":   { "minimumCount": 3, "name": "Ninja Pack II", "effects": [ … ] } }, … ],
  "previousFighterId": "pirate_tide_raider",
  "battleOrder": [ { "id": "tide-ambush", "name": "Tide Ambush", "fromFaction": "Pirate", "toFaction": "Ninja", "effects": [ … ] } ],
  "fighters": [ { "characterId": "ninja_moon_veil",
                  "synergies": [ { "type": "ROSTER_SYNERGY", "id": "ninja-pack", "name": "Ninja Pack I", "effects": [ … ] },
                                 { "type": "BATTLE_ORDER_SYNERGY", "id": "tide-ambush", "name": "Tide Ambush", "effects": [ … ] } ] }, … ]
}
```

| Field | Meaning |
|---|---|
| `roster` | Every roster synergy of the pinned ruleset: `count` of your drafted fighters of the faction this set (consumed ones included; also during drafting), the `activeTier` reached (the only one that applies, or `null`) and the `nextTier` (or `null`) |
| `previousFighterId` | Your fighter from the latest resolved duel of this set; `null` before your first duel of the set |
| `battleOrder` | Battle-order synergies your previous fighter triggers: each applies if your next fighter belongs to `toFaction` |
| `fighters` | Once your roster is complete and the match is not over: each of your unplayed fighters with the synergies (`type`, `id`, `name`, `effects`) that would apply if you committed it in the next duel. `name` is what the duel log would show |

Prototype-1 matches have no synergies: `roster` and `battleOrder` are empty and every fighter's
`synergies` list is empty.

**Privacy guarantee:** the view types have no field that could carry the opponent's draft offers or
picks, unplayed roster, magic selection or unrevealed commitment. Everything about the opponent
comes from resolved duels. Acceptance tests compare every response exactly against the stored rows.

Each `steps` entry has a `type`. Steps appear in the order the engine applied them (design section
5.5), so the frontend can animate them in order.

| Type | Fields (besides `type`) | Meaning |
|---|---|---|
| `FIGHTER_REVEALED` | `side`, `characterId`, `baseStats`, `stance` | A fighter and its submitted stance |
| `PROTECTION_GRANTED` | `side`, `source` | A protection (e.g. Spell Shield) guards the side's fighter |
| `STAT_MODIFIED` | `side`, `source`, `stat`, `amount`, `before`, `after` | An additive stat change (running total, not yet floored) |
| `EFFECT_NEGATED` | `side`, `protection`, `negated` (`kind`, `target`, `source`, plus `stat`/`amount`, `first`/`second` or `stance`), `reason` | A protection blocked this one effect; `reason` is `HARMFUL_EFFECT_FROM_OPPONENT` |
| `STAT_FLOORED` | `side`, `stat`, `summedValue`, `after` | A negative sum raised to 0 |
| `STATS_SWAPPED` | `side`, `source`, `first`, `second`, `before`, `after` | Two current stats swapped (e.g. Mirror Curse, Chaotic Battlefield) |
| `STANCE_CHANGED` | `side`, `source`, `from`, `to`, `random` | A stance change; `random: true` records a server-chosen outcome |
| `COUNTER_BONUS_CANCELLED` | `side`, `source` | The side will get no counter bonus this duel |
| `BASE_POWER_CALCULATED` | `side`, `finalStats`, `finalStance`, `baseTotal`, `stanceStatValue`, `power` | ATK + DEF + SPD plus the final-stance stat again |
| `COUNTER_BONUS_APPLIED` | `side`, `stance`, `opponentStance`, `bonus`, `before`, `after` | The final stance countered the opponent's |
| `COUNTER_BONUS_WITHHELD` | `side`, `stance`, `opponentStance`, `bonus` | It countered, but the bonus was cancelled |
| `POWER_MODIFIED` | `side`, `source`, `amount`, `before`, `after` | A direct Duel Power change |
| `FINAL_POWER` | `side`, `power` | Final Duel Power |
| `TIE_BROKEN` | `rule`, `winner`, `playerOneFinalSpeed`, `playerTwoFinalSpeed`, `priorityHolder` | Equal power: final SPD, then the priority marker |
| `WINNER_DECLARED` | `winner`, `winnerPower`, `loserPower` | The single winner |

A `source` is `{type, id, name, controller}`.
- `type` is `ROSTER_SYNERGY`, `BATTLE_ORDER_SYNERGY`, `BATTLEFIELD_EVENT`, `CHARACTER_ABILITY` or
  `MAGIC`.
- `controller` is `null` for events.
- **Synergy privacy:** for a synergy, `name` is the tier that applied (e.g. `Ninja Pack II`). It
  explains the bonus on the revealed fighter but never lists the roster behind it.

Prototype-1 matches only ever produce the Phase 2 step types (`FIGHTER_REVEALED`, `STAT_MODIFIED`,
`STAT_FLOORED`, `BASE_POWER_CALCULATED`, `COUNTER_BONUS_APPLIED`, `POWER_MODIFIED`, `FINAL_POWER`,
`TIE_BROKEN`, `WINNER_DECLARED`).

### Contract-v3 fields (E4)

| Field | Meaning |
|---|---|
| `contract` | `V2` (prototype rulesets, `DuelEngine`) or `V3` (content-as-data rulesets, `DuelEngineV3`). A match keeps its contract for life |
| `development` | `true` for a match on local development content. It is never counted in statistics, and clients must mark it |
| `rulesetHash` | V3 only: the content hash of the pinned ruleset document |
| `synergyPreview` | V3 only: your own synergy preview (below). `yourSynergies` is `null` for V3 matches |
| `magicChecks` | V3 only, while your duel submission is awaited: `{magicId, characterId, stance, refusal}` for each of your unused selected magic cards, unplayed fighters and stances. `refusal` is `magic-faction-mismatch`, `magic-suppressed-by-event` or `null`, exactly as the server would decide the submission |

V2 views gain only `contract: "V2"` and `development: false`. The V3-only fields are omitted, so
contract-v2 JSON is otherwise unchanged. In V3 matches, cards may carry `ability` (`{name, rulesText}`)
and magic cards `faction` and `unsuppressible`.

`synergyPreview` is computed from **your own** drafted roster and **your own** duels of this set
only:
- `factions`: per faction `count`, `activeTier`, `nextTierAt` and the `activeSynergy`;
- `rosterSynergies`: the tier and partnership synergies that apply;
- `partnerships`: each eligible cross-faction partnership with your `counts` and `active`;
- `previousFactions`: your fighters' factions so far this set, in order;
- `battleOrder`: each reachable pair or chain with the number of factions already `matched` and,
  for a chain, the pair it `replacesPair`;
- `nextDuel`: for each unplayed fighter, the `tier`, `partnership` and `battleOrder` synergy the
  server would select, and a `replacedPair`.

A synergy is `{id, name, kind, structure (FACTION_TIER | PARTNERSHIP | PAIR | CHAIN), factions,
tier, beneficiary, rulesText}`. Conditions in the rules text are checked during the duel.

**Privacy:** neither the opponent's roster nor their preview appears anywhere. Their synergies show
only in resolved duels, as the sources that applied.

### Contract-v3 duel results

A duel in a V3 match has `"contract": "V3"` and its `steps` use the format-3 vocabulary. A V3
`source` is `{id, name, kind, controller}`, where `kind` is `CHARACTER_ABILITY`, `MAGIC`, `EVENT`,
`ROSTER_SYNERGY` or `BATTLE_ORDER_SYNERGY`.

| Type | Fields (besides `type`) |
|---|---|
| `FIGHTER_REVEALED` | `side`, `characterId`, `faction`, `baseStats`, `stance` |
| `SUPPRESSION_ACTIVATED` | `suppressor`, `clauseIndex`, `scope`, `reach` |
| `SOURCE_SUPPRESSED` / `SUPPRESSION_IGNORED` | `target`, `by` |
| `EVENT_EFFECTS_REMOVED` | `side`, `event`, `by` |
| `SOURCE_AMPLIFIED` | `target`, `by`, `amount` |
| `CLAUSE_TRIGGERED` | `source`, `clauseIndex`, `checkpoint` |
| `RANDOM_OUTCOME` | `source`, `stage`, `side`, `bound`, `value`, `outcome` (drawn once, stored) |
| `PROTECTION_GRANTED` / `REDIRECT_GRANTED` | `side`, `source`, `charges`, `kinds` |
| `STANCE_LOCK_GRANTED` | `side`, `source` |
| `COUNTER_CYCLE_REVERSED` | `source` |
| `EFFECT_NEGATED` | `effectId`, `side`, `source`, `kind`, `protection` |
| `STANCE_CHANGE_BLOCKED` | `effectId`, `side`, `source`, `lock` |
| `EFFECT_REDIRECTED` | `effectId`, `newEffectId`, `source`, `kind`, `from`, `to`, `redirect` |
| `EFFECT_WITHOUT_EFFECT` | `effectId`, `side`, `source`, `kind`, `reason` |
| `STAT_MODIFIED` | `effectId`, `side`, `source`, `stat`, `amount`, `before`, `after` |
| `STAT_FLOORED` | `side`, `stat`, `summedValue` |
| `STATS_SWAPPED` | `effectId`, `side`, `source`, `first`, `second`, `before`, `after` |
| `STAT_CONVERTED` | `effectId`, `side`, `source`, `from`, `to`, `moved`, `before`, `after` |
| `STAT_MULTIPLIED` | `effectId`, `side`, `source`, `stat`, `factor`, `before`, `after` |
| `STAT_STOLEN` | `effectId`, `from`, `to`, `source`, `stat`, `requested`, `moved` |
| `STATS_EQUALIZED` | `effectId`, `source`, `stat`, `mode`, `playerOneDelta`, `playerTwoDelta` |
| `CROSS_TRANSFORMATION_APPLIED` | `side`, `stat`, `before`, `after`, `capped` |
| `STANCE_CHANGED` | `effectId`, `side`, `source`, `from`, `to`, `random` |
| `COUNTER_BONUS_CANCELLED` | `effectId`, `side`, `source` |
| `COUNTER_BONUS_CHANGED` | `effectId`, `side`, `source`, `amount` |
| `BASE_POWER_CALCULATED` | `side`, `finalStats`, `finalStance`, `baseTotal`, `stanceStatValue`, `power` |
| `COUNTER_BONUS_APPLIED` | `side`, `stance`, `opponentStance`, `reversedCycle`, `bonus`, `before`, `after` |
| `COUNTER_BONUS_WITHHELD` | `side`, `stance`, `opponentStance`, `reversedCycle` |
| `POWER_MODIFIED` | `effectId`, `side`, `source`, `amount`, `before`, `after` |
| `FINAL_POWER` | `side`, `power` |
| `TIE_BROKEN` | `rule`, `winner`, `playerOneFinalSpeed`, `playerTwoFinalSpeed` |
| `WINNER_DECLARED` | `winner`, `winnerPower`, `loserPower` |
| `SUPPRESSED_MAGIC_CONSUMED` | `side`, `magic` (after the winner: a card suppressed during resolution is still used up) |

The duel's summary fields (`finalStats`, `finalPower`, `counterBonus`, `directPowerModifier`)
are as for V2. Clients present the stored values and never recalculate them.

## Errors

All errors are RFC 9457 problems (`application/problem+json`):

```json
{
  "type": "urn:arcclash:problem:stale-position",
  "title": "Stale position",
  "status": 409,
  "detail": "This action is not for the current pick or duel. Reload the match and try again.",
  "instance": "/api/matches/…/draft-picks",
  "code": "stale-position"
}
```

`detail` is always a fixed text and never echoes request input, tokens or hidden state.

| Status | Codes |
|---|---|
| 400 | `invalid-request` (validation, wrong parameter format), `malformed-request` (unreadable JSON), `idempotency-key-malformed` |
| 401 | `participant-token-required`, `participant-token-malformed` |
| 404 | `match-not-found`, `arena-run-not-found` (E9), `not-found` (unknown path), `development-content-unavailable` |
| 405 / 415 | `method-not-allowed`, `unsupported-media-type` |
| 409 | `wrong-phase`, `stale-position`, `already-submitted`, `match-finished`, `legacy-match`, `creation-replay-expired`, `concurrent-update`; Draft Arena (E9): `arena-finished`, `encounter-in-progress` |
| 422 | `unsupported-match-mode`, `idempotency-key-reused`, `custom-deck-unsupported`, `cpu-options-unsupported`, `cpu-option-unknown` (E7); deck refusals at creation (E6): `deck-size`, `duplicate-card`, `unknown-card`; rule violations: `character-not-offered`, `character-not-in-roster`, `character-already-played`, `invalid-magic-selection`, `magic-not-selected`, `magic-already-used`, `event-not-offered`, `magic-faction-mismatch` and `magic-suppressed-by-event` (contract v3; nothing is used); `invalid-practice-setup` (Duel Lab); Draft Arena (E9): `arena-unsupported`, `card-not-offered`, `abandon-unconfirmed` |
| 500 | `internal-error` (details are only logged) |

## Example session

```bash
curl -s -X POST localhost:8081/api/matches -H 'Content-Type: application/json' -d '{"mode":"QUICK_DUEL"}'
```

```bash
curl -s localhost:8081/api/matches/$MATCH -H "Authorization: Bearer $TOKEN"
```

```bash
curl -s -X POST localhost:8081/api/matches/$MATCH/draft-picks -H "Authorization: Bearer $TOKEN" \
  -H 'Content-Type: application/json' -d '{"setNumber":1,"pickNumber":1,"characterId":"ninja_moon_veil"}'
```
