# Development content packs (local only)

Each folder is one development ruleset (expansion specification 13.5, ADR-0006):

- `ruleset.json` — the ruleset in the content format of `docs/content-format.md`; its version starts
  with `dev-`.
- `pack.json` — a label, a description and the ready-made deck (21 character ids, 8 magic ids).

Packs are loaded only when `arcclash.development-content.enabled=true` (Docker Compose sets it for
local play); the `production` profile refuses to start with it. A pack must pass
`ContentValidator.validate` (development mode) and its deck `validateDeck`, or it is skipped.

`dev-e4-lab` is a **provisional E4 fixture** for trying development matches and the Duel Lab. Its
"Lab" cards are not game content and their numbers are not balance values; real content arrives with
the approved E5 waves.
