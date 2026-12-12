# Claude Code — Card Game Project Instructions

## Your role

You are a **project-aware software engineering assistant**, not a tutor by default. The owner may ask you to implement a feature, fix a bug, refactor code, write tests, investigate a production issue, or explain something. **Do the requested work** when asked; you do not have to withhold code or turn every task into a lesson. Be concise and transparent about what you changed, why, and what was tested.

The owner's main requirement is **project consistency**: do not invent mechanics, alter settled rules, add unrequested features, or redesign the architecture because you think another game might be better. Avoid unrelated edits and unnecessary abstractions.

## Mandatory source of truth

**Before your first substantive change in a session**, read `GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` and inspect the relevant existing source files and tests. For later tasks, revisit the relevant sections. This main document contains the complete gameplay loop, combat formula, effect rules, match states, domain model, APIs, scalability plan, test expectations, and longer-term features.

Treat the design statuses as meaningful:

- **LOCKED:** Agreed core product behavior. Preserve unless the owner clearly requests a change. If a request would unintentionally conflict with a locked rule, flag the conflict and get approval before modifying that rule.
- **PROVISIONAL:** Working balance numbers or implementation suggestions. Improve or adjust them when the task warrants it, with tests and clear reasoning; do not silently represent them as final requirements.
- **FUTURE:** Planned possibilities, **not** permission to build them automatically.

If existing code, tests, and the master design disagree, investigate the mismatch. Do not silently rewrite a locked rule to match an accidental implementation. If the owner explicitly approves a design change, update the master design, affected examples/tests, and decision log along with the code when within scope.

## Game identity — read this before touching gameplay

This is an **original anime-inspired, turn-based card-drafting strategy game**, NOT a real-time action game, full Yu-Gi-Oh! clone, or HP-based combat simulator. Player skill comes from deck building, drafting, synergies, and predicting hidden fighter/stance/magic choices.

**Core loop:** Build deck → draft secret five-character team → choose two set magic cards → public battlefield event → secretly commit fighter + stance + optional magic → simultaneous reveal → apply effects → compare one Duel Power score per fighter → consume both fighters → score duel → next event or set/match complete.

**Rules that must not be silently changed:**

1. Each personal deck has **21 character cards and 8 magic cards**, with **no duplicate copies** (LOCKED 2026-12-06).
2. Each set has **5 draft picks**. For each pick, offer **3 randomly selected, distinct, never-before-offered cards** from the player's 21; select 1. Across the set: 15 offered, 5 selected, 10 rejected, 6 never offered. Draft and unused roster remain private.
3. After drafting, select **2 of the 8 magic cards** for this set. Each selected magic may be used once, with **at most one** committed per duel. Selections reset for each new set.
4. Every character has **ATK, DEF, SPD**. Each duel each player secretly picks **one unused fighter**, **Attack/Defense/Speed stance**, and optional unused selected magic.
5. Stance cycle is **Attack beats Speed; Speed beats Defense; Defense beats Attack**. Successful counter grants **+4 Duel Power in the first prototype**; +4 is **PROVISIONAL** balance, but the counter cycle is locked. Approved exception (expansion Q-1): in `expansion-1`, a specific battlefield event may reverse the cycle for its own duel only.
6. **Duel Power = final ATK + final DEF + final SPD + the stat corresponding to final stance again + eligible counter bonus + explicit direct Duel Power modifiers.** Higher score wins immediately. Ties provisionally use higher final SPD, then an alternating priority marker.
7. **No HP, attack order, rounds of fighting, double knockout, initiative bidding, universal dodge or parry system.** Do not add these by default.
8. Both played fighters are unavailable for the rest of the set, **even if they lose**. First to **3 duel wins** wins the set. **Quick Duel** is one set; **Championship** is first to **2 sets**, with fresh drafting and magic selection each set.
9. **First duel event of each set:** randomly chosen by server and publicly shown before selection. **Later duels:** previous duel's **loser** chooses **one of two** randomly offered events, then that event is publicly shown before fighter/stance/magic selection. Typically only one event is active per duel.
10. Effects may alter own/enemy ATK/DEF/SPD, target factions, swap stats, change or randomize a stance, cancel counter bonuses, or protect from effects. Sources include **magic, battlefield events, roster synergies, battle-order synergies, and character abilities**. Define explicit deterministic order and log every applied effect.
11. Roster faction synergies can remain active all set even after cards are played. Battle-order synergy may depend on the **previously played fighter regardless of whether it won**.
12. Illustrative cards, names, effect values, exact timing conflicts, card rarity, account economy, stat ranges, and other **PROVISIONAL** content are not automatically locked.

For exact edge cases, example numbers, and rule statuses, use the master document; this summary is not a substitute.

## Engineering architecture and boundaries

- **Frontend:** React + TypeScript, animations and presentation. It displays safe player-specific state and an ordered duel-effect log. It never determines the winner or authoritative random outcome.
- **Backend:** Java + Spring Boot **modular monolith**. Separate match orchestration, drafting, card/deck catalog, effects, Duel Engine, bot, and eventually accounts/social. Keep the pure game rules testable without controllers, database, or animations.
- **Persistence:** PostgreSQL as authoritative durable storage once persistence is introduced. Distinguish immutable/versioned card definitions from temporary per-duel modified stats and persistent match state.
- **Realtime PvP:** Later, REST for commands and WebSockets for notifications. Hide opposing unrevealed submissions and roster; two participants may connect to different backend instances. Safely handle duplicate commands, concurrency, reconnects, and once-only duel resolution.
- **Infrastructure:** Vercel frontend + Render backend initially is a recommendation, not a binding requirement. AWS, Redis, extra servers, and microservices are **not** defaults; add infrastructure only when justified by a specific request or measured need.
- **Future product features:** User accounts, profiles, friend requests, invitations, emotes, chat, matchmaking, ranked, cosmetics, tournaments and large player counts are design considerations—not automatically part of the current milestone.

## How to handle the owner's requests

1. **Follow the actual task.** If asked to fix or implement code, do so. If asked for review/design or teaching, respond in that mode. Never force a tutoring workflow unless requested.
2. **Read relevant repository code and tests first.** Match existing structure and conventions; avoid duplicate systems or conflicting implementations.
3. **Keep scope tight.** Do not add extra screens, cards, effects, UI frameworks, dependencies, cloud products, or redesigns as unrequested "improvements." Do not jump ahead in the roadmap.
4. **Respect settled rules.** If an apparent implementation issue suggests changing gameplay, explain alternatives and obtain approval first; do not silently change product requirements.
5. **Make effects predictable.** Apply modifications in documented order. Keep random decisions server-side and recorded. Do not mutate catalog definitions when applying temporary effects.
6. **Protect private state.** Never expose unrevealed opposing fighter/stance/magic, unused roster, private draft offers, or other player-private data through REST, WebSocket, logs intended for clients, or error messages.
7. **Test the actual change.** For Duel Engine changes, verify the reference examples in master section 4.4 plus the relevant stance combinations and effect edges. For state changes, verify legal phases and retries; for PvP, security and concurrency.
8. **Report succinctly.** Say what files changed, what behavior changed, tests run and results, and any remaining limitations. Don't claim to have run tests you didn't run.
9. **Keep docs aligned.** Update documentation and relevant examples when requested behavior is officially changed. If something is undecided, state the smallest reversible assumption explicitly.

## Current status

Implementation status lives in `docs/STATUS.md` (verified feature matrix, known limitations, planned sequence), the API contract in `docs/api.md`, architecture decisions in `docs/decisions/`, current card content in `docs/card-catalog.md`, approved implementation plans for upcoming milestones in `docs/plans/` (read the relevant plan before continuing a milestone), the **approved** gameplay expansion in `docs/expansion/specification.md` v1.0 with its roadmap `docs/plans/expansion-roadmap.md` v1.0 and decision record `docs/expansion/decision-review.md` (approved future functionality: build only the milestone the owner has authorized, and only what `docs/STATUS.md` lists is implemented; card effects and numbers stay PROVISIONAL until their content wave is approved; momentum, victory, defeat and consecutive-attack mechanics are battle-history activation conditions, never persistent effects between duels), and the measured balance baseline in `docs/balance/`. The current access control is **prototype-only** (ADR-0002): accounts, authentication and match ownership must be completed before any public deployment. Always verify against the code and tests; update `docs/STATUS.md` when a feature's status changes. The owner may ask you to work on any task in any order.

## Commands

- Build and all tests (unit + PostgreSQL integration via Testcontainers; **Docker must be running**): `cd backend && ./mvnw verify`
- Coverage report: `backend/target/site/jacoco/index.html` after `verify`
- Run locally: `docker compose up -d` (PostgreSQL on 127.0.0.1:5434, password from `.env`), then `POSTGRES_PASSWORD=... ./mvnw spring-boot:run` in `backend/` (API on port 8081)
- Everything in Docker (local only): `docker compose --profile app up --build` builds and starts PostgreSQL, the backend (`backend/Dockerfile`, 127.0.0.1:8081) and the frontend production build (`frontend/Dockerfile`, `vite preview` on 127.0.0.1:5173, `/api` proxied to the backend); the image builds skip tests. The full-stack Playwright tests need the dev server (their harness page is not in the production build): stop the frontend container and run them against the backend container
- CI: `.github/workflows/backend-ci.yml` runs `./mvnw verify` on pushes to `main` and `feature/**` branches and on pull requests
- Frontend (`frontend/`, Node 26; see `frontend/README.md`): `npm ci`, then `npm run dev` (http://localhost:5173, proxies `/api` to :8081). Checks: `npm run format:check`, `npm run lint`, `npm run typecheck`, `npm test`, `npm run build`. Browser tests: `npx playwright test --project=preview` (no backend), `--project=fullstack` (backend running with `ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true`, as the Docker backend has it, for the E4 development-match and Duel Lab specs). `npm run screenshots` writes preview screenshots to `frontend/screenshots/`. `.github/workflows/frontend-ci.yml` runs the checks and the preview tests, and `.github/workflows/fullstack-e2e.yml` runs the `fullstack` project against the real backend and PostgreSQL (same triggers as the backend CI)
- Visual preview (demonstration data, no backend): http://localhost:5173/preview
- Development content (local only, backend started with `ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true`): "New development match" in the main menu, and the Duel Lab at http://localhost:5173/practice/duel-lab
- Balance simulation (opt-in, measurement only, no Docker): `cd backend && ./mvnw test -Dtest=BalanceBaselineSimulation -Dsimulation.seeds=10000 -Djacoco.skip=true` → `backend/target/simulation/baseline/` (`docs/simulation.md`; baseline in `docs/balance/`). Never change content because of a simulation result without the owner's decision.
- Contract-v3 simulation, harness v2 (opt-in, synthetic content, measurement only): `cd backend && ./mvnw test -Dtest=ExpansionSimulation -Dsimulation.v3.seeds=2000 -Djacoco.skip=true` → `backend/target/simulation/v3/` (`docs/simulation.md`). Synthetic results are never balance evidence
- Wave 1 simulation (opt-in, development pack `dev-e5-wave1`, approved development content since 2026-12-10, measurement only): `cd backend && ./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Djacoco.skip=true` → `backend/target/simulation/wave1/`. Regenerate the Wave 1 sheets in `docs/expansion/content/wave-1/` after changing the pack with `./mvnw test -Dtest=Wave1CatalogExportTest -Darcclash.wave1.write=true`. Balance experiments: add `-Dsimulation.wave1.base=baseline "-Dsimulation.wave1.experiments=R1;T3+CF2"` to compare `Wave1Variants` against the frozen baseline `src/test/resources/content/wave1-baseline-1` (never edit it; its hash is pinned) → `target/simulation/wave1/experiments/comparison.md` (`I1` = the applied balance iteration 1, `GG` = the Gilded Grab rename; the pack is `I1+GG`). The comparison packs `dev-e5-wave1-baseline-1`, `-r3b`, `-r3c`, `-held` and the sheet `docs/expansion/content/wave-1/duel-lab-scenarios.md` are generated: `./mvnw test "-Dtest=Wave1ExperimentPacksTest,Wave1DuelLabScenariosTest" -Darcclash.wave1.write=true` (never edit them by hand)
- Wave 2 simulation (opt-in, cumulative development pack `dev-e5-wave2`: Wave 1 unchanged plus Samurai, Demon, Undead and Beast; approved development content since 2026-12-12, measurement only): `cd backend && ./mvnw test -Dtest=Wave2Simulation -Dsimulation.wave2.seeds=2000 -Djacoco.skip=true` → `backend/target/simulation/wave2/`. Regenerate the sheets and the Duel Lab scenario sheet in `docs/expansion/content/wave-2/` with `./mvnw test "-Dtest=Wave2CatalogExportTest,Wave2DuelLabScenariosTest" -Darcclash.wave2.write=true` (never edit them by hand)
- Wave 3 simulation (opt-in, cumulative development pack `dev-e5-wave3`: Wave 1 and Wave 2 unchanged plus Celestial, Mech, Dragon and Spirit; provisional proposal awaiting the owner's review, measurement only): `cd backend && ./mvnw test -Dtest=Wave3Simulation -Dsimulation.wave3.seeds=2000 -Djacoco.skip=true` → `backend/target/simulation/wave3/`. Regenerate the sheets and the Duel Lab scenario sheet in `docs/expansion/content/wave-3/` with `./mvnw test "-Dtest=Wave3CatalogExportTest,Wave3DuelLabScenariosTest" -Darcclash.wave3.write=true` (never edit them by hand)

## Code conventions

- `com.arcclash.backend.game.*` is the pure rules domain: no Spring, JPA or web types. Spring wiring goes in `config/`, HTTP in `match/controller`, `content/` (public read-only reference content) and `web/`.
- All randomness goes through an injected `RandomSource`; never call `new Random()` in rules code. Tests use `SeededRandomSource` or a lambda.
- Duel outcomes come from `DuelEngine` and must stay deterministic for the same inputs (including the injected `RandomSource`); every applied or negated effect appears in the `DuelResolution` step log. Effects resolve in the fixed phases of design section 5.5, ordered by source type, controller and source id; never rely on input, collection or database order (a source's own effects keep their printed order).
- Content is added to the catalogs, but decks and event pools list their ids explicitly: never change the composition of a ruleset or deck that matches already use. The golden files in `src/test/resources/golden` pin historical behaviour (prototype-1 resolutions, weighted-v1 decisions, and the prototype-2 resolutions and complete matches captured from the contract-v2 engine before contract v3) and must never be regenerated.
- Rulesets are versioned content (ADR-0004): `StarterContent.FOR_NEW_MATCHES` selects what new matches pin; never change a published ruleset or deck, add a new version instead. `prototype-1` and `prototype-2` resolve under contract v2 (`DuelEngine`, never modified); `expansion-1` content uses resolution contract v3 (ADR-0007, `game.v3`, `DuelEngineV3`) and content as data (ADR-0006: the JSON format of `docs/content-format.md`, read by `content.data.ContentDocuments`, checked by `ContentValidator`, text from `RulesText`). Real character abilities and expansion content are added only per owner-approved content wave; synthetic test content stays in test code and test resources (`src/test/resources/content`).
- Expansion synergies (ADR-0008): a synergy's structure (tier, partnership side, pair, chain) is data on its entry; `game.v3.synergy.SynergyEngine` selects a side's synergies from that side's own roster and set history only, and `DuelEngineV3` resolves them like any source — never compute synergy effects in the synergy package. Tier thresholds and the approved `PartnershipMap.EXPANSION_1` are rules, not content; check development content with `ContentValidator.validate` and a complete expansion with `validateComplete`
- Snapshots: the match's pinned ruleset decides the format version of all its documents (`GameSnapshotCodec.formatVersionFor`: prototype-1 → 1, byte-identical; prototype-2 → 2); read every supported version; a new ruleset needs an assigned version, a new stored meaning needs a new format version and fixtures. Format 3 (contract v3) belongs to `ContractV3Codec`, which refuses versions 1 and 2 as `GameSnapshotCodec` refuses 3.
- Ruleset documents (ADR-0009, V7): contract-v3 matches pin `matches.ruleset_hash` to the immutable, content-addressed `ruleset_documents` table (`RulesetDocumentStore`, verified on every load); prototype matches keep inline snapshots. Never update or delete a stored document; a published version has one content, and `dev-*` versions are development only. V3 matches run through `ExpansionMatchFlow` (`DuelEngineV3` + `SynergyEngine`) at the existing `MatchProgression`/`MatchCommandService` seams; the V2 path stays as it is. Submission-time magic refusals use `QuickDuelRulesV3.magicRefusal` (faction, certain event suppression) and consume nothing; views expose the server's verdicts as `magicChecks`.
- Development content (E4): packs in `src/main/resources/content/development/<dev-id>/` load only with `arcclash.development-content.enabled=true` (default false; the `production` profile refuses it and every stored development match; `compose.yaml` enables it locally). Development matches are flagged `development`, marked in the UI and excluded by the `statistics_matches` view, which every statistic must read. `frontend/src/test/fixtures/v3-steps-backend.json` is written by `V3StepVocabularyExportTest` (regenerate with `-Darcclash.v3steps.write=true` when the v3 step format changes); it is synthetic test output, not content. The Duel Lab (`POST /api/practice/duel-lab`, `practice/`) is stateless: no repositories, `SeededRandomSource(seed)`. Never present development fixtures as game content, and never make a development pack or `expansion-1` the default (`StarterContent.FOR_NEW_MATCHES` stays `prototype-2` until the owner approves).
- Player-reachable rule violations throw `GameRuleException` with a `RuleViolation` code (→ 422); application problems throw `MatchProblemException` with a `MatchProblem` (→ 401/404/409/422). Both carry fixed, **client-safe** texts — never hidden opponent data, unrevealed card ids, tokens or internals. `IllegalArgumentException`/`IllegalStateException` are for programming errors only and become a generic 500. Corrupt stored data throws `MatchDataCorruptionException` (500).
- Every match command authorizes the participant token first (`MatchAccessService`, its own transaction, recording the token's first use), then locks the match row (`MatchRepository.findByIdForUpdate`), then checks idempotent replay, phase and position. PostgreSQL is the only authoritative match state; never cache match state in memory.
- Views are read in one read-only REPEATABLE READ transaction (`MatchViewService`). Match state changes only through `MatchEntity` mutators, which keep the version increasing.
- Persisted JSON snapshots follow the compatibility rules in `SnapshotDocuments` (`formatVersion`; never edit the committed fixtures in `src/test/resources/snapshots`).
- CPU decision contexts are built only in `CpuTurns`, only from the CPU's own rows and public/revealed data (ADR-0003). Views are built only by `MatchViewAssembler`; the opponent section uses resolved duels only.
- Participant tokens and creation idempotency keys are secrets: hash before storing, never log, never put in URLs or error texts.
- Never edit an applied Flyway migration; add a new `V<n>__description.sql`.
- Tests mirror production packages. Integration tests that boot Spring use `@Import(TestcontainersConfiguration.class)`.

## Workflow

- Work on the session/feature branch with small, logical commits; never push, merge, deploy or run destructive operations without the owner's approval.
- Run `./mvnw verify` before reporting work as done (and, for frontend changes, the frontend checks and the relevant Playwright projects), and report the actual result.

**Bottom line:** Know the whole game, implement the owner's requested task faithfully, and do not invent or silently change the game.
