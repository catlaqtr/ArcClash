# ArcClash Implementation Status

**Last verified:** 2026-12-15 (E9 Draft Arena) on `feature/e9-draft-arena` with `./mvnw verify`: 1446 tests, all
passing (including the smoke and unit tests of the simulation harnesses and the `cpu2` golden
decisions; large runs are opt-in).
This includes PostgreSQL integration, migration, real-HTTP acceptance, concurrency and restart tests
via Testcontainers. Coverage: 96.4% of instructions, 89.3% of branches. Server-side randomness in tests is
seeded and the seed is logged; replay a run with `-Darcclash.test.seed=<seed>`.

**Frontend last verified:** 2026-12-15 (E9 Draft Arena) on `feature/e9-draft-arena`: format, lint, typecheck,
298 unit and component tests, production build, 12 preview and 49 full-stack Playwright tests, all
passing (including complete best-of-three Championships and complete Draft Arena runs).
- The full-stack tests run against the real backend and PostgreSQL, with local development content
  switched on, both locally and in CI (`fullstack-e2e.yml`).
- They play complete Quick Duels through the real screens, a complete contract-v3 development
  match, and the Duel Lab (also on a phone, and by keyboard alone with reduced motion).
- They also cover match creation through the dev server, and the E6 deck builder: building,
  keeping, exporting and importing a deck, a complete development match with it, and edits that
  leave the match unchanged.
- A backend run from source still connects to the PostgreSQL container on `localhost:5434`, bound
  to `127.0.0.1`.

This page records what the code actually does, verified by tests. Game rules live in
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` and the API contract in `docs/api.md`. Update this page
whenever a feature's status changes.

Legend: **Done** = implemented and covered by tests · **Partial** = exists with known gaps ·
**Not started**

## Playable today

A complete **PvE Quick Duel** over the REST API, from match creation to the final winner,
against a rule-based CPU (see `docs/api.md`).
- New matches play ruleset **prototype-2**: faction and battle-order synergies, Chaotic
  Battlefield, and the revised starter deck with Mirror Curse and Spell Shield.
- Older matches keep ruleset **prototype-1** unchanged.

The same Quick Duel is **playable in the browser** (React frontend, local development only; F3–F8
done 2026-12-05):
- main menu, draft, magic selection, event choice and the duel board;
- the reveal with the server's step log, then the result with duel replays;
- match history, settings and the starter deck overview.

Run it with `docker compose --profile app up --build` (root README) or from source
(`frontend/README.md`).

**Local development content (E4, 2026-12-08; local only, off by default).**
- With `arcclash.development-content.enabled=true` (the local Docker stack sets it), the menu also
  offers **"New development match"**: a Quick Duel on a provisional development pack (`dev-e4-lab`
  by default).
  - It is resolved under contract v3 (`DuelEngineV3` and `SynergyEngine`), with the own synergy
    preview and submission-time magic refusals.
  - It is marked as a development match and never counted in statistics.
- The **Duel Lab** (`/practice/duel-lab`) resolves one configured duel on the real engine and
  stores nothing.
- **E5 Wave 1, approved development content (2026-12-10; proposed 2026-12-09):** a second pack, `dev-e5-wave1`, holds
  the 60 Wave 1 characters with their abilities, faction magic and synergies, with the owner's
  balance iteration 1 and the Gilded Grab rename (2026-12-10); its values remain subject to
  comprehensive balancing after the remaining factions and advanced CPU strategies, and it is not
  published (`expansion-1` does not exist). With more than one pack the menu shows a **Development pack**
  choice (the first pack stays the default); the Duel Lab already had one. Four comparison packs
  sit beside it: `dev-e5-wave1-baseline-1` (the first proposal, frozen), the experimental R3
  packs `dev-e5-wave1-r3b` and `dev-e5-wave1-r3c`, and the held candidates `dev-e5-wave1-held`.
  Final content review: `docs/expansion/content/wave-1/final-review.md`. Playtesting guide:
  `docs/expansion/content/wave-1/playtesting.md`.
- **E5 Wave 2, approved development content (2026-12-12; proposed 2026-12-11; merged, PR #16):** a cumulative pack, `dev-e5-wave2`,
  holds all eight available factions: the approved Wave 1 content unchanged plus 60 Samurai, Demon,
  Undead and Beast characters with abilities, 12 faction magic, their tiers, the 7 newly available
  partnerships with their directed pairs, 4 same-faction pairs and 8 new chains (120 characters,
  32 magic, 84 synergies). Its ready deck *Four New Banners* uses only the new factions. The deck
  builder offers **Copy to…**, which copies a saved deck into another pack as a new deck when every
  card exists there (saved decks are never changed). Review documents:
  `docs/expansion/content/wave-2/` (README, final review with the seven approved decisions and the
  E7/E10 review backlog, simulation findings, playtesting guide). Subject to comprehensive
  balancing; not published.
- **E5 Wave 3, approved development content (2026-12-12; merged, PR #17):** a cumulative pack, `dev-e5-wave3`, holds all twelve factions: the
  approved Wave 1 and Wave 2 content unchanged plus 60 Celestial, Mech, Dragon and Spirit
  characters with abilities, 12 faction magic, their tiers, the 15 remaining partnerships with their
  directed pairs, 4 same-faction pairs and 6 new chains (180 characters, 44 magic, 166 synergy
  entries; 22 of the 24 approved chains, the last two added in wave 4 per decision W3-1). Its
  ready deck *Final Banners* uses only the new factions; every Wave 1 and Wave 2 deck copies into it.
  Review documents: `docs/expansion/content/wave-3/` (README, final review with the seven approved
  decisions, the final targeted review and the E7/E10 backlog additions, simulation findings,
  playtesting guide). Subject to comprehensive balancing; not published.
- **E5 Wave 4, approved development content (owner, 2026-12-12; merged, PR #18):** a cumulative pack, `dev-e5-wave4`, holds the complete expansion collection: the
  approved Waves 1 to 3 unchanged (apart from the approved Wind Festival adjustment) plus 16 new universal magic cards beside the 8 retained ones
  (24; all twenty magic categories covered), 31 new events beside the 5 retained ones (36: 8
  universal stat, 12 faction, 10 special mechanic, 6 high-risk; Wind Festival changed to Ninja SPD
  +3) and the last 2 chains (24): 420 logical definitions, 168 synergy source definitions,
  `validateComplete` without errors. Event rules text states the chance of each random outcome;
  **Copy to…** lists magic that works differently in the target pack. Ready deck *Crusade Arsenal*.
  **All 420 gameplay definitions of the expansion are implemented and approved as development
  content.** Review documents: `docs/expansion/content/wave-4/` (README, final review with the eight
  approved decisions W4-1 to W4-8, the final targeted review and the Wave 4 additions to the E7/E10
  backlog, simulation findings, playtesting guide). Subject to comprehensive balancing with the
  complete collection and improved CPU strategies; not published, `expansion-1` not created.
- **E5 content authoring completed (owner, 2026-12-12):** all 420 logical gameplay definitions are
  approved as development content, subject to comprehensive balancing.
- **Advanced CPU opponents (E7, approved by the owner 2026-12-13; merged into `main` on 2026-12-13,
  PR #19):** for packs with CPU decks (today `dev-e5-wave4`), the development section of the menu
  offers a **CPU opponent** choice with descriptions:
  - five difficulties (Beginner, Easy, Normal, Hard, Expert);
  - six personalities (Aggressive, Defensive, Tactical, Combo Specialist, Gambler, Adaptive) or Random;
  - the 24 CPU decks, one per approved partnership, or Random.

  The match pins the strategy `cpu2-<difficulty>-<personality>` and the CPU deck's snapshot. The
  match screen names the opponent; a randomly drawn personality or deck stays hidden until the
  match ends. Every difficulty sees only the CPU's own data, the public collection, events and score
  and the revealed duels (ADR-0010). Development matches without a choice keep `dev-basic-v3` with
  the ready deck. The decks are documented in `docs/expansion/content/cpu-decks.md` (approved as
  development content), and the evaluation, latency results and balance backlog are in
  `docs/expansion/cpu/`. All 30 `cpu2` strategies are frozen; a behavioural change is a new strategy
  version (specification 12.4).
- **Draft Arena (E9, implemented 2026-12-13 on `feature/e9-draft-arena`, pending the owner's
  review):** for packs with CPU decks (today `dev-e5-wave4`), the development section of the menu
  offers **Draft Arena** (`/arena`). A run drafts a temporary deck (21 characters, then 8 magic, one
  of three stored offers each, no card offered twice) and plays it in Quick Duel encounters until 7
  wins or 3 losses. The CPU difficulty follows the wins (0–1 Easy, 2–3 Normal, 4–5 Hard, 6 Expert),
  with a CPU deck never repeated in the run and a personality never the same twice in a row, drawn
  once, stored and revealed after the encounter. A run resumes after reloads and restarts, can be
  abandoned with a confirmation, and its finished deck can be copied into the deck builder. No
  rewards, unlocks, paid entry or ranking; runs and encounters never count in statistics
  (ADR-0011, `docs/plans/expansion-e9-draft-arena.md`).
- **Deck builder (E6, merged 2026-12-11):** `/decks` lists the decks saved in this browser
  and creates, imports and exports them; `/decks/{id}` is the builder (collection beside the deck
  and its analysis, tabs on a phone); `/collection` browses the cards without a deck. The
  development section of the menu offers **Your deck**: the pack's ready-made deck or a valid
  saved deck of that pack. Drafts are kept but cannot start a match.
- Standard matches still pin `prototype-2`, and `expansion-1` is not playable. The visual preview at `/preview` (F2, approved 2026-12-05) stays available
on demonstration data.

## Rules engine (`backend/.../game`, framework-free; enforced by `DomainPurityTest`)

| Area | Status | Notes |
|---|---|---|
| Stats, stances, counter cycle, Duel Power formula | Done | Section 4.4 examples A–C, full stance/power matrix |
| Counter bonus, stat floor, tie-break | Done | +4 (PROVISIONAL); summed-then-floored (D3); final SPD, then alternating marker (D4) |
| Duel explanation log | Done | Ordered steps in every resolution, including protection, negation and reason, swaps, stance changes with the persisted random outcome, cancelled or withheld counters; stored as versioned JSONB |
| Effect types | Done | Additive stat, direct power, stat swaps, forced/random stance changes, counter cancellation, protection (one atomic effect, D6); timing contract v2 (design 5.5); reference examples A–D verified (D with a real swap) |
| Historical behaviour | Done | Golden tests: 500 seeded prototype-1 resolutions and 300 weighted-v1 decision sets from before Phase 3 are reproduced exactly; since 2026-12-06 also 2,000 seeded prototype-2 resolutions and 300 complete prototype-2 Quick Duels, captured from the contract-v2 engine before contract v3 was built |
| Draft | Done | 3 never-before-offered cards per pick; 15/5/10/6 per set; fresh draft each set |
| Magic | Done | Free choice of 2 of 8; once per set; ≤ 1 per duel; consumed on resolution even if blocked; rejected submissions consume nothing |
| Battlefield events | Done | 4 PROVISIONAL events (all-fighter and faction effects); random first event; loser chooses 1 of 2, never the previous event |
| Set and match scoring | Done | First to 3; Quick Duel 1 set; Championship 2 of 3 (playable since E8) |
| CPU opponent | Done | Rule-based weighted strategy (weighted-v1); only its own and public information (ADR-0003) |
| Roster / battle-order synergies | Done | Approved values in ruleset prototype-2 (D2); highest tier only, full drafted roster (D3); own previous fighter, reset per set (D4) |
| Character abilities | Infrastructure only | Typed conditions and effects, fully tested; no character has an ability (D5) |
| Rulesets | Done | prototype-2 for new matches (D11); prototype-1 kept for existing matches; development rulesets (`dev-*`, contract v3) only when switched on locally (E4) |
| Contract-v3 set rules (E4) | Done | `QuickDuelRulesV3`: draft, magic selection, event offers and commitment validation with `magic-faction-mismatch` and certain `magic-suppressed-by-event` refusals (nothing consumed; immunity and the unsuppressible bypass honoured); suppression arising in combat still consumes the card |

## Backend service, API, persistence

| Area | Status | Notes |
|---|---|---|
| Server-authoritative lifecycle | Done | DRAFTING → MAGIC_SELECTION → (EVENT_SELECTION) → AWAITING_DUEL_SUBMISSION → MATCH_COMPLETE; CPU turns run in the same transaction |
| Authoritative persistence | Done | V6 normalized tables + JSONB snapshots and resolution logs (ADR-0001); state survives restarts |
| Pinned rules and cards | Done | Ruleset and deck snapshots per match; duels and CPU evaluation use the pinned rules, so running matches ignore later catalog and balance changes |
| Ruleset documents (E4, V7) | Done | Immutable content-addressed `ruleset_documents` (trigger refuses updates and deletes; one content per published version; `dev-*` only as development; publication requires `expansion-*` and complete validation); hash, version and validity verified on every load; contract-v3 matches pin by hash with format-3 deck snapshots (ADR-0009) |
| Development matches (E4) | Done (local only) | `developmentPack` on creation; `ExpansionMatchFlow` at the existing seams; development CPU `dev-basic-v3` (own and public data only); random outcomes drawn once and stored; idempotent replays and concurrency as for v2; continue after a restart even with development content switched off; excluded by the `statistics_matches` view |
| Duel Lab (E4) | Done (development rulesets) | `POST /api/practice/duel-lab`: stateless single duel on `SynergyEngine` and `DuelEngineV3` with `SeededRandomSource(seed)`; real validation; full log, selected synergies and final calculation; nothing stored |
| Snapshot format | Done | By the match's ruleset (D10): prototype-1 writes version 1 (byte-identical to Phase 2), prototype-2 writes version 2; both read forever; unknown versions rejected; committed fixtures of both (ADR-0004) |
| Idempotent retries | Done | Position-based replays (token checked first); creation retries via `Idempotency-Key` only until the token's first use |
| Concurrency protection | Done | Per-match row lock, `@Version` (increases on every change), database constraints; one resolution and one consumption under parallel requests; token replacement and first use cannot both win |
| Viewer-specific views | Done | Structural privacy; one consistent snapshot per view; verified exactly against the database in acceptance tests |
| Own synergy information (`yourSynergies`, B4) | Done | Server-computed from the viewer's own roster and previous fighter with the pinned rules; acceptance tests check it predicts exactly the synergy steps the engine then logs |
| Public content (`GET /api/content/current`, B1) | Done | Read-only reference content new matches pin; separate from match snapshots (an existing match keeps its pinned content) |
| Errors | Done | RFC 9457 problems with typed codes; no leaked internals |
| Access control | Partial — **prototype only** | Per-match participant tokens (ADR-0002). Not production authentication |
| Championship (E8) | Done; **approved and merged** (owner, 2026-12-13, E8-A1 to E8-A3; PR #20 as `f6fda3d`) | `mode: CHAMPIONSHIP` for Standard and development matches with every CPU and deck option; best of three, fresh draft, magic, first event and priority each set, only the set score carries over; the deciding duel completes the set and starts the next (or ends the match) in one transaction; view `sets`; V9: at most three sets, `statistics_sets` and `statistics_duels` (development excluded); menu format choice, set score on every set screen, set result and Championship result screens. Plan and result: `docs/plans/expansion-e8-championship.md` |
| Draft Arena (E9) | Done (development packs with CPU decks); **pending the owner's review** | V10: `arena_runs`, `arena_offers`, `arena_picks`, `arena_encounters` (unique offered card per run, picks only of offered cards, unique CPU deck per run, at most one open encounter, record checks), `matches.arena_run_id`; `/api/arena/runs` (create with `Idempotency-Key`, view, character and magic picks, encounters, abandon); run tokens as ADR-0002; offers and opponents drawn once and stored; each encounter an ordinary development Quick Duel with the run's deck and the drawn `cpu2` strategy and CPU deck; the result recorded once in the match's completing transaction (lock order match → run); `statistics_matches` excludes arena encounters, `statistics_arena_runs` (non-development runs only). ADR-0011; plan and result: `docs/plans/expansion-e9-draft-arena.md` |
| Accounts / authentication / match ownership | Not started | Required before any public deployment |
| Request-body size limit (security backlog) | Not started — **required before any public deployment** | JSON request bodies have no size limit of their own; lists such as deck ids are bounded only after parsing (found in the E6 review, 2026-12-11; owner: keep on the security backlog) |
| Rules-text readability review (content backlog) | Not started — before publication of `expansion-1` | A collection-wide review of generated rules text (`RulesText`): "If you played a magic card" means the card committed in the current duel, and either-or conditions repeat their subject (RT-1, RT-2 in `docs/expansion/content/wave-2/final-review.md`). Owner (2026-12-12): rules text should clearly distinguish the current duel from previous duels; approved Wave 1 text and historical content stay unchanged until then |
| Frontend foundation (F1) | Done (local development only) | React + TypeScript + Vite in `frontend/`: Zod-validated API client, credential store, crash- and race-safe match creation across tabs (Web Locks, best-effort lease fallback), version ordering, single-flight commands. See `frontend/README.md` |
| Frontend visual preview (F2) | Done, **approved by the owner 2026-12-05** | `/preview`: design system, original procedural art, cards, draft, battlefield, stance controls and duel replay of the stored backend resolutions. Demonstration data only; no backend needed. The owner's preliminary visual decisions (2026-12-04) are recorded in the plan, section 3.1: a dismissible, replayable event announcement (provisional 3.2 s) and phone draft navigation with a comparison of all three offered cards are implemented. The owner approved the visual direction on 2026-12-05 (plan, section 3.2) |
| Frontend game screens (F3–F8) | Done (local development only), 2026-12-05 | Approved by the owner on 2026-12-05 (`docs/plans/frontend-milestone.md`, section 9.1). PvE Quick Duel only. Menu with Continue; draft; magic selection; event choice after a lost duel; duel board with the event announcement, score, priority marker and only server-revealed opponent data; server-authoritative lock-in; reveal with play, step, skip, speed, reduced motion and the text log; a presentation queue that never interrupts a reveal or replays one by itself; result, duel replays, history, settings, starter deck. Recovery after reloads, browser and backend restarts; retries and stale-tab protection. Playwright plays complete matches against the real backend (desktop, phone, reduced motion, keyboard), locally and in CI |
| Frontend contract v3 (E4) | Done (local development only) | Development match entry and badge; the own synergy preview (tiers, partnerships, pairs and chains with the pair a chain replaces); magic the server would refuse disabled with a reason naming the event or faction; the reveal and replay explain all 35 v3 step types from the server's values (play, pause, step, skip, replay, speed, reduced motion, keyboard); the Duel Lab screen. V2 matches and replays unchanged |
| Frontend CI | Done | `.github/workflows/frontend-ci.yml`: format, lint, typecheck, unit tests, build, and the preview end-to-end tests. Runs on pushes to `main` and `feature/**` and on pull requests |
| Full-stack end-to-end CI | Done | `.github/workflows/fullstack-e2e.yml`, same triggers: PostgreSQL from `compose.yaml` (throwaway password per run), the backend jar on :8081 as run from source, and every `fullstack` Playwright test through the dev server: match creation and complete Quick Duels, so a change to either side cannot silently break browser gameplay |
| CI | Done | GitHub Actions runs `./mvnw verify` |
| Balance simulation | Done (measurement only) | Test-scope CPU-vs-CPU harness on the real domain with mirrored seeds and cluster-robust intervals; opt-in large runs; smoke run in CI (`docs/simulation.md`). Baseline: `docs/balance/prototype-2-baseline.md`. **Harness v2** (E3): contract v3 and the expansion synergy rules on synthetic content, opt-in `ExpansionSimulation`, smoke run `V3SimulationTest`; synthetic results are never balance evidence |
| Local Docker stack | Done (local development only) | `docker compose --profile app up --build`: PostgreSQL, the backend image and the frontend production build (`vite preview`, strict CSP, `/api` proxied), every port on `127.0.0.1` only (PostgreSQL included, since 2026-12-05), non-root containers, restarted with Docker unless stopped on purpose. Verified 2026-12-05: images build (also from a simulated Git for Windows checkout), Flyway migrates, 12 preview Playwright tests pass against the frontend container, and 6 full-stack tests pass against the backend container (through the dev server, whose harness page the production build omits). Rebuilt and verified again 2026-12-05 with F3–F8: the existing database volume and its matches were kept; 11 complete-game and 12 preview Playwright tests pass against the frontend and backend containers; a complete Quick Duel was played in the browser, with a backend container restart mid-match |
| Deployment | Not started | |

## Known limitations and security notes

1. **The prototype access control is not production authentication.**
   - Whoever holds a participant token controls that seat.
   - Tokens have no expiry or revocation.
   - There are no accounts and no rate limiting.
   - **Do not deploy publicly before Milestone 7 (accounts, authentication, match ownership).**
2. **Retry window.** A creation retry re-issues the token only while the current token has never
   been used, within 10 minutes and before the first pick. After that a lost token means the match
   cannot be resumed. Until first use, the `Idempotency-Key` is as powerful as the token: clients
   must generate it with at least 128 bits of cryptographically secure randomness (the server can
   only reject obviously non-random keys).
3. **Legacy matches.** Matches created before V6 are classified `LEGACY` and cannot be resumed
   (`docs/upgrades/V6-legacy-matches.md`). Optional manual cleanup scripts are provided.
4. **Local databases from before V5** may need the manual V5 recovery
   (`docs/upgrades/V5-draft-uniqueness.md`).
5. **No timeouts or forfeits.** Abandoned matches stay open indefinitely (timeouts are a PvP-phase
   decision).
6. **Provisional balance.** The CPU heuristics, event, magic and synergy values are untuned; the
   catalog is Ninja-heavy (D8).
   - **Measured, not changed:** the prototype-2 baseline (`docs/balance/prototype-2-baseline.md`,
     180,000 simulated matches) records potential problems P1–P9 for later investigation. Examples:
     the Mage faction is weak under every strategy, Speed-centred stacking, low Spell Shield and
     Mirror Curse value, and `weighted-v1` loses 77% of its matches to a simple greedy policy.
   - **Recorded stacking risk:** a tier-II synergy, a battle-order synergy and a +3 magic card on
     the doubled stat can add +14 Duel Power against a +4 counter. The baseline sees +14 under
     every strategy, and own boosts of 10+ in 6.4% of `weighted-v1` fighter-duels (design 4.5).
7. **Rollback.** Code from before Phase 3 cannot read version-2 documents. Rolled back, it serves
   prototype-1 matches normally but answers 500 for prototype-2 matches until the new version
   returns. Nothing is lost (ADR-0004). Upgrade all instances together.
8. **Development content is local only.**
   - The `dev-e4-lab` pack is a provisional fixture, not game content or balance.
   - Development matches are Quick Duel only, against the simple `dev-basic-v3` opponent rather
     than the CPU ladder.
   - The Duel Lab offers development rulesets only.
   - Existing development matches stay playable locally when development content is switched off,
     but a server with the `production` profile refuses them (404 `development-content-unavailable`).
   - **Rollback (V7, format 3):** code from before V7 still starts on a V7 database and serves
     prototype matches, but answers 500 for contract-v3 matches until the new version returns.
     There is no down migration and stored ruleset documents can never be deleted
     (`docs/upgrades/V7-ruleset-documents.md`).
9. **Not yet in content.** Character abilities, random or forced stance changes and counter
   cancellation exist in the engine but no published card uses them yet (only the local development fixture
   does); Magic Seal is deferred.
10. **Frontend credentials live in `localStorage`** (local development only). Any script running on
   the page could read them; the mitigations are no HTML injection, a strict Content Security
   Policy and no third-party scripts. Accounts with httpOnly cookies replace this before any public
   deployment (`frontend/README.md`).
11. **Frontend scope and gaps** (local development only).
    - The UI offers PvE Quick Duels, Championships (E8) and the Draft Arena (E9, development
      content only): no accounts or PvP. A Draft Arena run can be continued only in the browser
      that holds its key, like a match. Deck building
      (E6) works for development packs only.
    - A match can be continued only in the browser that holds its key.
    - Which reveals have been shown is remembered in this browser. A match without that record
      (for example one started before the frontend existed) shows its earlier duels as already
      presented; they can still be replayed.
    - The event announcement opens again whenever the duel screen is reopened (for example after a
      reload).
    - Two tabs of one match in one browser: if both lock in a duel, the server keeps the first
      choice and refuses the second (tested). The second tab then shows that duel's reveal, but
      does not say that its own choice was refused.
12. **Saved decks (E6) live in this browser** (`localStorage`, spec 4.4) until accounts and server
    decks exist (E12). Clearing site data deletes them; export a deck to keep a copy. Unreadable
    stored deck data is moved aside (`arcclash.v1.decks-unreadable`), never deleted. A deck keeps
    card ids a later ruleset no longer has and the builder marks them; a deck from a changed
    ruleset is re-validated, never silently changed. Custom decks are accepted only with a
    development pack (422 `custom-deck-unsupported` otherwise). A change the browser cannot keep
    (storage full or switched off, the 100-deck limit, a deck deleted in another tab) is reported,
    never shown as saved; two tabs editing the same deck: the last change wins.

## Progress against the design roadmap (section 16)

| Milestone | Status |
|---|---|
| M0 Preparation | Done |
| M1 Pure Duel Engine | Done |
| M2 Set and draft mechanics | Done |
| M3 Computer opponent and playable PvE | Done (Quick Duel over the API) |
| M4 Effect system | Done (prototype-2; abilities infrastructure only) |
| M5 REST + PostgreSQL | Done for PvE Quick Duel (with prototype access control) |
| M6 React UI | Done for the PvE Quick Duel (local development only): F0–F8 done and approved by the owner 2026-12-05; merged into `main` 2026-12-06 (PR #10) |
| M7 Accounts, authentication, match ownership | Not started — **required before any public deployment** |
| M8–M10 | Superseded on 2026-12-06 by the approved expansion roadmap (E1–E16, below) |

## Planned sequence

1. ~~Rules-correct core~~ (done 2026-11-28).
2. ~~Playable PvE Quick Duel via REST~~ (done 2026-11-28).
3. ~~Effect system expansion~~ (done 2026-12-02: ruleset prototype-2).
4. ~~Balance simulation baseline~~ (done 2026-12-03: measurement only, no content changes).
5. ~~React + TypeScript frontend with log-driven animations~~ (done 2026-12-05 for the PvE Quick
   Duel: F0–F2 on 2026-12-04, F3–F8 on 2026-12-05; plan: `docs/plans/frontend-milestone.md`).
6. From here on the order follows the approved expansion roadmap below. Accounts, authentication
   and match ownership (E12) still come before any public deployment (E13).

## Gameplay expansion: approved, mostly not yet implemented

Approved by the owner on 2026-12-06: specification `docs/expansion/specification.md` **v1.0**
(all 26 decisions, the complete partnership map), roadmap `docs/plans/expansion-roadmap.md` **v1.0**,
decision record `docs/expansion/decision-review.md`, ADR-0005 to ADR-0007. It defines a future
ruleset `expansion-1` (twelve factions, 180 characters with abilities, 72 magic cards, 36 events,
synergy tiers, 24 partnerships, 24 chains, CPU difficulties and personalities, deck builder,
Practice, Draft Arena). **Approved is not implemented:** players still play `prototype-2`, new
matches pin it, and the table below is the only record of what is built. Card effects and numbers
stay PROVISIONAL until their content wave is approved.

| Milestone | Status |
|---|---|
| E0 Merge PR #10, playtesting | Done (merged 2026-12-06); human playtesting continues |
| E1 Specification and architecture review | Done (2026-12-06) |
| E2 Expanded effect engine (contract v3), content as data, format 3 | Done at engine level (2026-12-06; approved and merged into `main` 2026-12-07, PR #11): `DuelEngineV3` with every effect kind and condition of specification 6 and the rules of section 7; the content format, `ContentValidator`, generated rules text and content hash; stored format 3 (`ContractV3Codec`); a synthetic test ruleset. `prototype-1` and `prototype-2` unchanged and pinned by golden files (the `prototype-2` file captured before any engine change). **Nothing playable uses it:** no ruleset, API, screen, CPU or database change; new matches still pin `prototype-2`. See ADR-0006, ADR-0007 and `docs/content-format.md` |
| E3 Expanded roster and battle-order synergy engine | Done at engine level (2026-12-07; approved and merged into `main` 2026-12-09, PR #12): synergy structure as data (tiers I–III, partnership sides, directed pairs, chains); `SynergyEngine` selects each side's synergies from its own roster and set history, a chain replacing its pair, and `DuelEngineV3` resolves them unchanged; the approved 24-partnership map as a checked constant; development and complete-expansion validation; owner-only previews in the domain; simulation harness v2. Final review done 2026-12-07 (chain rules text and counterfactual replay fixed; E3 plan, section 7). **Nothing playable uses it:** no API, view, screen, CPU or database change; new matches still pin `prototype-2`. See ADR-0008, `docs/content-format.md`, `docs/simulation.md` |
| E4 Practice mode: Duel Lab, development rulesets, contract-v3 matches | Done and merged (approved by the owner; pull request #13 merged into `main` on 2026-12-09 as `d53f8c5`): ADR-0009, migration V7, development packs, contract-v3 development matches, magic refusals, synergy previews, v3 reveal, Duel Lab. `prototype-2` stays the default; `expansion-1` is not playable. Plan, result and final review: `docs/plans/expansion-e4-practice-mode.md`; upgrade and rollback: `docs/upgrades/V7-ruleset-documents.md` |
| E5 Content wave 1 (Ninja, Pirate, Knight, Mage) | **Approved as development content** (owner, 2026-12-10; proposed 2026-12-09, merged into `main` on 2026-12-10, PR #14 as `e985b59`; subject to future comprehensive balancing; `expansion-1` not published): 60 characters with abilities, 12 faction magic, tiers, partnerships, pairs, chains and five legal decks as the development pack `dev-e5-wave1`; validated, simulated and documented in `docs/expansion/content/wave-1/`; R1–R8 measured against the frozen baseline `wave1-baseline-1` (test resources, hash pinned); balance iteration 1 (R1b, R2b, Plunder steals 2) approved and applied 2026-12-10, R3 experiments B and C and the held candidates (Void Oracle 5/7/5 STRONG, R5b without Kage Master, R8) playable as comparison packs, R7 rejected; final content review against the specification done 2026-12-10, remaining balance concerns recorded for later milestones (`balance-experiments.md`, `duel-lab-scenarios.md`, `final-review.md`). Every value is PROVISIONAL until the owner approves the complete wave; nothing is published, `prototype-2` stays the default |
| E6 Deck builder and card catalog | **Done and merged** (implemented 2026-12-10, final targeted review 2026-12-11; approved by the owner and merged into `main` on 2026-12-11, PR #15 as `4cb79db`): collection browser (search, faction, ability or magic category, effect and minimum-stat filters, sorting, card details with generated rules text and faction eligibility); several decks saved in the browser (create, name, edit, duplicate, delete; drafts allowed), versioned export and import (`arcclash-deck` v1); server validation and analysis (`/api/decks/*`: sizes, duplicates, unknown cards, faction-magic warnings; faction distribution, stat averages and distributions, ability categories, potential tiers, partnerships, pairs and chains from the real `SynergyEngine`, magic compatibility); choosing a valid custom deck for a development match, validated and pinned as the player's deck snapshot (the CPU keeps the ready-made deck and never reads the player's). Custom decks are offered for development packs only; `prototype-2` keeps its starter deck. Plan and result: `docs/plans/expansion-e6-deck-builder.md` |
| E5 Content wave 2 (Samurai, Demon, Undead, Beast) | **Completed; approved as development content** (owner, 2026-12-12; proposed 2026-12-11; merged into `main` on 2026-12-12, PR #16 as `8f83f84`; all seven review decisions W2-1 to W2-7 approved; subject to future comprehensive balancing, open items on the E7/E10 review backlog in `final-review.md`; `expansion-1` not published): cumulative development pack `dev-e5-wave2` (eight factions, 120 characters, 24 faction and 8 universal magic, 24 tiers, 9 partnerships, 26 pairs, 16 chains), Wave 1 copied unchanged; design sheets, catalog, category coverage, decks, 20 Duel Lab scenarios, simulation findings (36,000 Quick Duels, compared with Wave 1; two refinement iterations of new content only), final review and playtesting guide in `docs/expansion/content/wave-2/`; deck builder with 120 cards and eight factions, and an explicit copy of saved decks into another pack. Nothing is published, `prototype-2` stays the default |
| E5 Content wave 3 (Celestial, Mech, Dragon, Spirit) | **Completed; approved as development content** (owner, 2026-12-12; merged into `main` on 2026-12-12, PR #17 as `6979a7f`; all seven review decisions W3-1 to W3-7 approved; subject to future comprehensive balancing, Wave 3 additions to the E7/E10 review backlog in `final-review.md`; `expansion-1` not published): cumulative development pack `dev-e5-wave3` (twelve factions, 180 characters, 36 faction and 8 universal magic, 36 tiers, 24 partnerships, 60 pairs, 22 of 24 chains), Wave 1 and Wave 2 copied unchanged; design sheets, catalog, category coverage, decks, 20 Duel Lab scenarios, simulation findings (36,000 Quick Duels per run, compared with Wave 2; two refinement iterations of new content only), final review with the approved decisions, a final targeted review (13 interaction tests) and playtesting guide in `docs/expansion/content/wave-3/`; deck builder with 180 cards and twelve faction styles; the harness's *acted* measure now also counts redirects and removed event effects |
| E5 Content wave 4 (universal magic, events, the last chains) | **Completed; approved as development content** (owner, 2026-12-12; merged into `main` on 2026-12-12, PR #18 as `0c04ec6`; all eight review decisions W4-1 to W4-8 approved; subject to future comprehensive balancing, Wave 4 additions to the E7/E10 review backlog in `final-review.md`; `expansion-1` not published): development pack `dev-e5-wave4`, the complete collection: 12 factions, 180 characters with abilities, 24 universal and 36 faction magic, 36 events, 36 tiers, 24 partnerships, 60 pairs, 24 chains; all 420 gameplay definitions implemented and approved as development content |
| E5 Content authoring (all waves) | **Completed** (owner, 2026-12-12): all 420 logical gameplay definitions approved as development content, subject to comprehensive balancing; `expansion-1` not published |
| E7 Advanced CPU opponents | **Completed; approved as development content** (owner, 2026-12-13; specification 0.1 E7-A1 to E7-A5; implemented 2026-12-12 and refined 2026-12-13 merged into `main` on 2026-12-13, PR #19 as `b4bc608`; all 30 `cpu2` strategies frozen, the 24 CPU decks approved unchanged, subject to comprehensive balancing; open items on the E7/E10 backlog in `docs/expansion/cpu/balance-backlog.md`): ladder `cpu2` in `game.v3.cpu.ladder` (five difficulties × six personalities, real-engine evaluation against a public opponent model, Expert lookahead over sampled public worlds, fixed count budgets, ADR-0010); 24 CPU decks as `dev-e5-wave4` pack data (`cpu-decks.json`, generated sheet `docs/expansion/content/cpu-decks.md`, subject to approval); migration V8 (CPU deck and randomization flags); `POST /api/matches` option `cpu`, content `cpu` options, view `opponent.cpu`; the opponent choice in the menu and the opponent note on the match screen; information-boundary, legality, determinism, golden-decision, persistence and acceptance tests; Playwright `cpu.spec.ts`; opt-in `CpuLadderSimulation` and latency benchmarks with results in `docs/expansion/cpu/`; refinement round 2026-12-13: Expert's opponent model with opponent magic and event focus (E7-D13, `expert-refinement.md`), the deck review and the E7 balance backlog (`balance-backlog.md`). Plan and result: `docs/plans/expansion-e7-advanced-cpu.md` |
| E8 Championship | **Completed; approved and merged** (merged into `main` on 2026-12-13, PR #20 as `f6fda3d`; owner, 2026-12-13; decisions E8-A1 to E8-A3: best of three kept, pacing evaluated in playtesting; the CPU may remember legally revealed information from earlier sets while every gameplay condition resets; Championship for Standard and development matches; implemented on `feature/e8-championship`): Championship creation for Standard and development matches, set transitions and per-set resets, the set score and per-set results in the view, migration V9 (at most three sets; `statistics_sets`, `statistics_duels`), set result and Championship result screens, history; the CPU keeps its pinned configuration and models only public reveals across sets (`cpu2` unchanged). Plan and result: `docs/plans/expansion-e8-championship.md` |
| E9 Draft Arena | **Implemented; pending the owner's review** (authorized 2026-12-13; on `feature/e9-draft-arena`, not pushed or merged): spec 13.4 as approved (Q-16) with no added rule: 21 + 8 picks of one from three, never an offer twice, universal and drafted-faction magic with the valid-deck guarantee; Quick Duel encounters with the same deck until 7 wins or 3 losses; difficulty by wins (PROVISIONAL), a CPU deck never repeated and a personality never repeated consecutively, stored and hidden until each encounter ends; migration V10; `/api/arena/runs`; introduction, character and magic draft, dashboard, result and deck copy screens; arena encounter note and next-encounter hand-off on the match screens; statistics exclusion. `cpu2`, the CPU decks, content and historical rulesets unchanged. ADR-0011; plan and result: `docs/plans/expansion-e9-draft-arena.md` |
| E10–E16 | Not started; each starts only on the owner's authorization |
