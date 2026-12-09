# E4 — Practice mode (Duel Lab), development rulesets and v3 matches: implementation plan

- **Status:** authorized by the owner on 2026-12-08 ("Begin E4 — Practice mode and development
  rulesets"); **implemented** 2026-12-08 on branch `feature/e4-practice-mode` (committed locally,
  awaiting the owner's review; not pushed or merged). Result: section 5 and ADR-0009.
- **Sources:** expansion specification v1.0 (4.4, 7.4 Q-25, 8.2, 9.4, 10, 13.3, 13.5, 16), roadmap
  v1.0 (E4, rollout of rulesets), ADR-0004, ADR-0006, ADR-0007, ADR-0008, `docs/api.md`.

## 1. Scope

In scope (owner's E4 request):

1. **Content-addressed ruleset storage** (TD-3, TD-10): an immutable `ruleset_documents` table keyed
   by the SHA-256 content hash; matches of contract v3 pin version and hash; format-3 deck and
   resolution documents; formats 1 and 2 untouched.
2. **Local development content** (13.5, TD-9): development rulesets behind a local-only setting,
   off by default and refused by the `production` profile; a ready-made deck per pack; development
   matches pinned by hash, badged and excluded from statistics.
3. **v3 match orchestration:** Quick Duel PvE matches of an explicitly selected development ruleset
   resolved by `DuelEngineV3` with synergies selected by `SynergyEngine`; the v2 path unchanged.
4. **Magic validation at submission:** `MAGIC_FACTION_MISMATCH` (8.2) and `MAGIC_SUPPRESSED_BY_EVENT`
   (Q-25) as client-safe 422 rule violations that consume nothing.
5. **Owner-only synergy previews** (9.4, 10) in v3 match views.
6. **v3 combat presentation:** every v3 log step explained in the existing reveal and replay screens.
7. **Duel Lab** (13.3, Q-17): a stateless single-duel request on the real v3 engine and its screen.

Not in scope: real content (E5), deck building, Championship, Draft Arena, the CPU ladder of spec 12,
accounts, online play, ranked, publishing `expansion-1`. `prototype-2` stays the default.

## 2. Decisions (ENGINEERING; smallest reversible choices)

| # | Decision | Why |
|---|---|---|
| D1 | `ruleset_documents(content_hash PK, ruleset_version, contract, format_version, development, document TEXT, created_at)`; a trigger refuses `UPDATE` and `DELETE`; a partial unique index allows one hash per published version | immutability is structural; a development wave may have many hashes |
| D2 | The stored document is the format-3 ruleset document of `ContractV3Codec`; loading recomputes the hash and requires it to equal the key | corrupted or edited rows are refused |
| D3 | `matches.ruleset_hash` (nullable, FK) and `matches.development` (default false); the active-state check accepts exactly one of `ruleset_snapshot` and `ruleset_hash` | additive; every existing row stays valid |
| D4 | A view `statistics_matches` (non-legacy, non-development matches) is the only source for statistics | "excluded from statistics, now and later" without any statistics feature |
| D5 | Development packs live in `src/main/resources/content/development/<pack>/` (`ruleset.json` in the content format, `pack.json` with label, description and the ready-made deck), version prefix `dev-`; loaded only when `arcclash.development-content.enabled=true`; startup fails if it is enabled under the `production` profile; an invalid pack is skipped and logged | local-only, never published by accident |
| D6 | Publication guard: a non-development document can be stored only for `expansion-*` content that passes `validateComplete`, and never with a `dev-` version; development documents must pass `validate` | synthetic or partial content cannot become published |
| D7 | The E4 development pack `dev-e4-lab` is provisional fixture content: four existing factions, names prefixed "Lab", clearly labelled in the interface; not E5 content and not balance | demonstrate and test E4 only |
| D8 | v3 orchestration branches at the existing seams (`MatchProgression`, `MatchCommandService`, `MatchViewAssembler`) into an expansion path; the v2 statements are not reordered | v2 golden files and behaviour stay identical |
| D9 | Development opponent: a simple CPU `dev-basic-v3` that reads only its own rows and public data; documented as a development opponent, not the spec 12 ladder | development matches need an opponent; the ladder is a later milestone |
| D10 | Duel Lab: `POST /api/practice/duel-lab`, stateless, development rulesets only in E4 (no published v3 ruleset exists); the set score is derived from the configured history (each earlier duel names its winner), so it is always consistent | nothing stored; no inconsistent inputs |
| D11 | Views add `contract`, `development`, `rulesetHash`, `synergyPreview` (v3, owner only) and `magicChecks` (v3, owner only); duel results add `contract`; v3 steps are sent in their stored format-3 shape | additive; the client explains, never calculates |

## 3. Work packages

1. Migration V7, entity, repository and `RulesetDocumentStore` (store, load, verify, guard).
2. Development configuration, pack loader, `GET /api/development/content`, the `dev-e4-lab` pack.
3. Rule violations; pure v3 set rules (draft and event offers, magic selection, commitment validation).
4. Expansion orchestration: creation with a content choice, draft, magic, events, duel resolution,
   history and synergy selection, CPU; views with previews and magic checks.
5. Duel Lab service and endpoint.
6. Frontend: content choice and badge, v3 schemas and timeline, synergy preview, magic checks and
   rejection texts, Duel Lab screen.
7. Tests, Playwright (preview and full stack with development content), documentation.

## 4. Acceptance

- `./mvnw verify`, frontend checks, preview and full-stack Playwright pass; golden files and stored
  fixtures unchanged; `StarterContent.FOR_NEW_MATCHES` is `prototype-2`.
- Existing local matches load and play after the migration.
- A development match pins its document by hash and still resolves after the pack is edited.
- Rejected magic consumes nothing; committed magic suppressed during combat is consumed.
- Views never contain the opponent's unrevealed roster, picks, magic or previews.
- The Duel Lab stores nothing and gives the same result for the same seed.

## 5. Result (2026-12-08)

- **Backend:** `./mvnw verify` ran 633 tests, all passing (591 before E4), with 96.2% instruction
  and 88.8% branch coverage. Golden files and the committed snapshot fixtures are unchanged, and
  `StarterContent.FOR_NEW_MATCHES` is `prototype-2`.
  - New tests: the V7 migration, publication guards, the immutable store (hash check,
    trigger, an edited pack under a new hash), the development configuration (off by default,
    refused under `production`), the v3 set rules and magic refusals, the development CPU, complete
    development matches over HTTP (privacy, refused magic not consumed, replays without reroll,
    concurrency, creation replay, unknown pack), restart recovery with development content
    switched off, and the Duel Lab (determinism by seed, validation, nothing stored).
- **Frontend:** format, lint, typecheck, 188 unit and component tests and the production build all
  pass.
  - The tests cover a sample of every v3 step type, and real server responses captured from the
    Duel Lab, which check that every field the server sends is in the schema.
  - Preview (12) and full-stack (21) Playwright pass, including a complete development match and the Duel Lab
    against the real backend.
- **Found during full-stack testing and fixed:**
  - The frontend vocabulary lacked `subject` on `SUPPRESSION_ACTIVATED` and `CLAUSE_TRIGGERED` and
    `priorityHolder` on `TIE_BROKEN`; zod dropped them silently. The server-response contract test
    now guards against this.
  - The shared Playwright `lockIn` helper treated "Lock in" as a magic card when every magic card
    was refused.
- **Limitations:**
  - Development matches are Quick Duel only, against `dev-basic-v3`, a simple development
    opponent rather than the CPU ladder of specification 12.
  - The Duel Lab offers development rulesets only, since no v3 ruleset is published.
  - The `dev-e4-lab` pack is a provisional fixture for E4, not E5 content.
