# Content format for contract-v3 rulesets

**Status:** implemented in E2 (engine and format only). No playable ruleset uses it yet; real
content is written and approved in content waves (`docs/expansion/specification.md` section 19).
Reference: specification sections 6 and 7, ADR-0006 and ADR-0007.

A contract-v3 ruleset is one JSON document. `ContentDocuments.read` (backend,
`com.arcclash.backend.content.data`) turns it into the immutable model, `ContentValidator` checks it,
and `RulesText` generates the card text from it. The synthetic test ruleset
`backend/src/test/resources/content/synthetic-v3.json` shows every construct in use; it is test
content, not game content.

## Document

```json
{
  "contentFormat": 1,
  "version": "expansion-1-dev",
  "counterBonus": 4,
  "characters": [ ... ],
  "magic": [ ... ],
  "events": [ ... ],
  "synergies": [ ... ]
}
```

Every field is required and every list may be empty, except that the validator needs at least three
events. Unknown fields, duplicate keys, fractions and wrong types are refused with the JSON path of
the value (for example `$.characters[3].ability.clauses[0].effects[1].amount`).

## Ids

Lower-case letters and digits joined by `-` or `_` (`ninja_moon_veil`, `flame-blade`). Character ids
are unique among characters; magic, event and synergy ids are unique among all three. An ability has
no id of its own: it takes its character's id. An id is never reused for a different card.

## Characters

```json
{
  "id": "test-ninja-01", "name": "Test Ninja 1", "faction": "Ninja",
  "stats": { "attack": 8, "defense": 7, "speed": 6 }, "strength": "WEAK",
  "ability": { "name": "Opening Strike", "tags": ["stat-enhancement"], "clauses": [ ... ] }
}
```

- Each stat 1–10; total 15–22 (errors). `strength` is `WEAK` (total 21–22), `MODERATE` (19–20),
  `STRONG` (17–18) or `EXCEPTIONAL` (15–16); a total outside the declared band is a warning.
- Exactly one faction and exactly one ability; the ability has at most two effect components in all
  its clauses together (`MULTI_STAT_CHANGE` and `RANDOM_ONE_OF` count as one each).
- Factions are known by the characters: a faction named anywhere else must be the faction of at
  least one character of the ruleset.

## Sources (abilities, magic, events, synergies)

```jsonc
{
  "id": "test-hex", "name": "Test Hex",
  "faction": "Ninja",              // magic only, optional: only fighters of this faction may use it
  "category": "curse",             // optional; read by OWN/OPPONENT_MAGIC_COMMITTED and EVENT_CATEGORY
  "tags": ["weather"],             // optional; read only by EVENT_TAG
  "unsuppressible": true,          // optional, rare; listed in every validation report
  "kind": "ROSTER_SYNERGY",        // synergies only: ROSTER_SYNERGY or BATTLE_ORDER_SYNERGY
  "synergy": { ... },              // synergies only, optional: the structure (see "Synergy structure")
  "clauses": [ ... ]               // at least one
}
```

### Clauses

```json
{ "checkpoint": "REVEAL", "condition": { "kind": "ALWAYS" }, "effects": [ ... ] }
```

`checkpoint` (default `REVEAL`) is when the condition is evaluated: `REVEAL`, `AFTER_STATS` (after
the additive changes, the floor and the transformations) or `AFTER_STANCES`. A clause may only
produce effects of later phases:

| Checkpoint | Allowed effects |
|---|---|
| `REVEAL` | all |
| `AFTER_STATS` | stance, counter and power effects |
| `AFTER_STANCES` | counter and power effects |

`SUPPRESS`, `AMPLIFY`, `COUNTER_CYCLE_REVERSE`, `SHIELD`, `REDIRECT` and `STANCE_LOCK` therefore
always use `REVEAL`. A condition must be readable at the clause's checkpoint: current stats from
`AFTER_STATS`, final stances and counters from `AFTER_STANCES`.

Who a clause is about: an ability, magic card or synergy speaks for its controller (`SELF`,
`OPPONENT`). An event clause is evaluated once for each fighter as its subject and targets
`ALL_FIGHTERS` (that fighter) or `{"kind": "FACTION_FIGHTERS", "faction": "Knight"}` (that fighter
if it is a Knight); in its conditions "own" means the subject fighter's side.

### Amounts

A whole number, or a scaled amount `{"base": 1, "perUnit": 1, "scale": "OWN_WINS"}` meaning
`base + perUnit × count` (`base` defaults to 0). Scales: `OWN_WINS`, `OWN_DEFEATS`, `OPPONENT_WINS`,
`DUELS_PLAYED` (duel number − 1), `OWN_ROSTER_FACTION_COUNT` (optional `"faction"`, default the own
fighter's faction), `OWN_DISTINCT_FACTIONS`. An amount that is always 0 is an error.

### Effects

| Kind | Fields | Notes |
|---|---|---|
| `STAT_CHANGE` | `target`, `stat`, `amount` | additive; summed and floored at 0 once |
| `MULTI_STAT_CHANGE` | `target`, `amounts` (`{"ATTACK": 1, "SPEED": -1}`, two or three stats) | one component |
| `POWER_CHANGE` | `target`, `amount` | direct Duel Power |
| `SWAP` | `target`, `first`, `second` | two different stats |
| `STAT_CONVERT` | `target`, `from`, `to`, `amount` (positive, or `"ALL"`) | moves at most what the stat holds |
| `STAT_MULTIPLY` | `target`, `stat`, `factor` (`HALF`, `ONE_AND_A_HALF`, `DOUBLE`) | rounded down; once per fighter stat |
| `STAT_STEAL` | `stat`, `amount` (positive) | own fighter takes from the opponent; not for events |
| `STAT_EQUALIZE` | `stat`, `mode` (`OWN_TO_OPPONENT`, `BOTH_TO_LOWER`, `BOTH_TO_AVERAGE`) | not for events |
| `FORCE_STANCE` | `target`, `stance` | |
| `RANDOMIZE_STANCE` | `target` | one of the two other stances, drawn during resolution |
| `STANCE_LOCK` | — | opposing changes to the own stance are negated; not for events |
| `CANCEL_COUNTER_BONUS` | `target` | wins over a bonus change |
| `COUNTER_BONUS_CHANGE` | `target`, `amount` | never below 0 |
| `COUNTER_CYCLE_REVERSE` | — | events only; condition may read only the event and the duel number |
| `SHIELD` | `charges` (default 1), `kinds` (default all: `STAT`, `POWER`, `TRANSFORMATION`, `STANCE`, `COUNTER`) | protects the own fighter (events: the subject fighter) |
| `REDIRECT` | `charges` (default 1), `kinds` | not for events |
| `SUPPRESS` | `scope`, `reach` | cards: `OPPONENT_MAGIC`, `OPPONENT_ABILITY`, `OPPONENT_ROSTER_SYNERGIES`, `OPPONENT_BATTLE_ORDER_SYNERGY`, `EVENT` (with `reach` `OWN_FIGHTER` or `DUEL`); events: `ALL_MAGIC`, `ALL_ABILITIES`, `ALL_SYNERGIES` |
| `AMPLIFY` | `scope` (`OWN_MAGIC`, `OWN_ABILITY`, `OWN_SYNERGIES`), `amount` (positive) | not for events; never of the source itself |
| `RANDOM_ONE_OF` | `outcomes` (two or more plain effects) | equally likely; drawn during resolution and recorded; events draw per fighter |

### Conditions

`{"kind": ...}` with the fields below; compose with `ALL_OF` / `ANY_OF` (`"conditions": [...]`, two or
more) and `NOT` (`"condition": {...}`).

| Kind | Fields |
|---|---|
| `ALWAYS` | — |
| `OWN_SUBMITTED_STANCE`, `OPPONENT_SUBMITTED_STANCE` | `stance` |
| `OWN_FINAL_STANCE`, `OPPONENT_FINAL_STANCE` | `stance` (from `AFTER_STANCES`) |
| `COUNTERS_OPPONENT`, `COUNTERED_BY_OPPONENT` | — (from `AFTER_STANCES`) |
| `EVENT_IS` | `event` (an event id of the ruleset) |
| `EVENT_CATEGORY`, `EVENT_TAG` | `category`, `tag` |
| `OWN_FIGHTER_FACTION`, `OPPONENT_FACTION` | `faction` |
| `STAT_COMPARE` | `subject` (`OWN`, `OPPONENT`), `stat`, `basis` (`BASE`, or `CURRENT` from `AFTER_STATS`), `comparison`, and `value` or `"otherFighter": true` |
| `ROSTER_FACTION_COUNT` | `faction` (or `"OWN_FACTION"`), `comparison`, `count` |
| `ROSTER_DISTINCT_FACTIONS` | `comparison`, `count` |
| `PREVIOUS_OWN_FIGHTER_FACTION`, `OPPONENT_PREVIOUS_FIGHTER_FACTION` | `faction` |
| `PREVIOUS_OWN_STANCE` | `stance` |
| `PREVIOUS_OWN_RESULT` | `result` (`WON`, `LOST`) |
| `OWN_CONSECUTIVE_RESULTS` | `result`, `comparison`, `count` |
| `OWN_CONSECUTIVE_STANCES` | `stance`, `comparison`, `count` |
| `SCORE_STATE` | `standing` (`BEHIND`, `LEVEL`, `AHEAD`) |
| `OWN_WINS`, `OPPONENT_WINS` | `comparison`, `count` |
| `DUEL_NUMBER` | `comparison`, `number` |
| `OWN_MAGIC_COMMITTED`, `OPPONENT_MAGIC_COMMITTED` | optional `category` |

Comparisons: `AT_LEAST`, `AT_MOST`, `EXACTLY`, `MORE_THAN`, `LESS_THAN`.

Momentum, previous victories and defeats, and consecutive attacks are written with the history
conditions above. They read the resolved duels of the current set; nothing persists between duels.

No condition can read the opponent's unrevealed roster, draft, magic selection or deck, or any random
outcome; such names are refused with that reason.

## Synergy structure

A synergy's `synergy` object says where it belongs; the synergy rules (`game.v3.synergy.SynergyEngine`,
ADR-0008) select by it, and `DuelEngineV3` resolves the selected sources like any other. A synergy
without it is never selected (E2 test content); it is a warning in development content and an error
in a complete expansion.

```jsonc
{"type": "FACTION_TIER", "faction": "Ninja", "tier": "II"}                          // ROSTER_SYNERGY
{"type": "PARTNERSHIP", "factions": ["Ninja", "Pirate"], "beneficiary": "Pirate"}   // ROSTER_SYNERGY
{"type": "PAIR", "order": ["Ninja", "Pirate"]}                                      // BATTLE_ORDER_SYNERGY
{"type": "CHAIN", "order": ["Ninja", "Pirate", "Ninja"]}                            // BATTLE_ORDER_SYNERGY
```

- **Tiers:** content names the tier; the thresholds are rules, not content: tier I with exactly 2
  drafted fighters of the faction, II with 3 or 4, III with 5. Only that one tier applies, to the
  owner's committed fighter of that faction; consumed fighters count. Any other field (for example a
  `minimum`) is refused.
- **Partnerships:** one entry per side. The two factions are written in alphabetical order whatever
  the author wrote; `beneficiary` is one of them and the only faction that gets this entry's effects.
  It applies when the drafted roster holds at least two fighters of each faction, and stacks with the
  tier.
- **Pairs:** directed, from the own fighter of the previous duel of the set to the committed one,
  whatever the previous result. A cross-faction pair follows a partnership of the approved map.
- **Chains:** the own fighters of the two previous duels of the set and the committed one, in order;
  one, two or three distinct factions. A chain replaces the pair of its last two factions (if that pair
  exists). Battle-order effects last the current duel only.
- **One synergy per place:** two synergies with the same structure are an error.
- **Counting:** a complete expansion has 144 logical synergies in 168 entries, because each of the 24
  partnerships is written as two entries, one per beneficiary (ADR-0008).
- **Rules text:** `RulesText.of(ruleset, synergy)` states when the synergy is selected; a chain names
  the pair it replaces only if the ruleset has that pair.

## Checking content

- `ContentValidator.validate(ruleset)` — errors make the content unusable, warnings never block; the
  report also lists every unsuppressible source. It treats the ruleset as **development content**:
  synergy gaps are allowed.
- `ContentValidator.validateComplete(ruleset, PartnershipMap.EXPANSION_1)` — the same checks for a
  **complete expansion**: missing structure and anything outside the approved map become errors,
  and the counts below are required.

| Code | Development | Complete | Meaning |
|---|---|---|---|
| `SYNERGY_KIND` | error | error | the structure's kind (roster or battle order) differs from the entry's `kind` |
| `UNKNOWN_FACTION` | error | error | a structure names a faction no character has |
| `SYNERGY_PLACE` | error | error | two synergies with the same structure |
| `SYNERGY_UNSTRUCTURED` | warning | error | no `synergy` object, so it is never selected |
| `PARTNERSHIP_NOT_APPROVED` | warning | error | the two factions are not partners in the approved map |
| `PAIR_NOT_PARTNERS` | warning | error | a cross-faction pair between factions that are not partners |
| `CHAIN_REPEATS_PAIR` | warning | warning | a chain with exactly the clauses of the pair it replaces |
| `CHAIN_NOT_STRONGER` | warning | warning | a chain whose printed helpful amounts do not exceed its pair's (a heuristic, never a balance result) |
| `COMPLETE_FACTIONS` | – | error | not exactly the twelve factions of the map |
| `MISSING_TIER` | – | error | a faction without all of tiers I, II and III |
| `PARTNERSHIP_COUNT`, `MISSING_PARTNERSHIP`, `PARTNER_COUNT` | – | error | not the 24 partnerships with both sides, four partners per faction |
| `PAIR_COUNT` | – | error | not 12 same-faction and 48 directed cross-faction pairs |
| `CHAIN_COUNT` | – | error | not exactly 24 chains |
| `CHAIN_COVERAGE` | – | warning | a faction takes part in fewer than two chains |

  Static validation proves structure, never balance.
- `ContentValidator.validateDeck(ruleset, deck)` — 21 characters and 8 magic cards, no repeats, every
  id in the ruleset; warnings for faction magic without or with few characters of its faction and for
  fewer than two universal magic cards.
- `RulesText.of(...)` — the generated text; review it with every content wave.
- `ContentDocuments.hash(ruleset)` — the content hash of the canonical document; a published
  ruleset's hash is pinned by a test.

## Development packs (E4)

Local development content lives in `backend/src/main/resources/content/development/<id>/`. The
`<id>` must be the ruleset `version` and start with `dev-`. Each pack has two files:

- `ruleset.json`: a ruleset document in this format. It must pass `ContentValidator.validate`, so
  incomplete waves are fine and warnings are counted but never block.
- `pack.json`: `label`, `description` and a ready-made `deck` (`characterIds`: 21,
  `magicIds`: 8, from the ruleset).

Packs load only with `arcclash.development-content.enabled=true` (ADR-0009). They are stored as
development ruleset documents, never as published ones, and the database refuses a `dev-*`
version as published. Changing a pack changes its content hash: existing development matches keep
the document they pinned. The included `dev-e4-lab` pack is a provisional fixture for trying E4,
not game content; `dev-e5-wave1` holds the proposed E5 Wave 1 content (provisional, not approved;
`docs/expansion/content/wave-1/`). Packs load in id order, and the first is the menu's default.
