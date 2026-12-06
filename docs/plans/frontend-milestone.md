# ArcClash Plan: First Playable React Frontend

**Status (2026-12-05): F0–F8 implemented and approved by the owner**, subject to the final review
and a green GitHub CI; proposed for `main` in a pull request from `feature/frontend`. A complete
PvE Quick Duel is playable in the browser.
- Approved by the owner on 2026-12-03, after the balance simulation milestone was merged.
- F0, F1 and F2 implemented 2026-12-04. The owner reviewed the running preview locally and
  **approved F2 on 2026-12-05** (section 3.2), together with F3–F8, to be implemented without a
  further approval between steps.
- F3–F8 implemented 2026-12-05 (section 9.1). The owner approved them the same day, subject to a
  final targeted review and successful CI; the review added regression tests and the full-stack
  CI job. Merging waits for the owner's approval.
- **Scope:** local development only. No public deployment until accounts, authentication and match
  ownership exist (Milestone 7, ADR-0002).

**Sources of truth:**
- `GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` (sections 6, 11.3, 12);
- the REST contract in `docs/api.md`;
- the committed resolution fixtures `backend/src/test/resources/snapshots/resolution-v1.json` and
  `resolution-v2.json`.

**Principle:** the backend is authoritative for every gameplay decision, random outcome, effect,
score and winner.
- React renders server state and legal actions, and animates the server's ordered resolution log.
- React never computes a Duel Power, counter, synergy, effect or winner, and never alters a server
  result.

---

## 1. Owner decisions (2026-12-03)

| # | Decision | Implementation notes |
|---|---|---|
| B1 | Add a small public, read-only `GET /api/content/current` | Returns what the starter deck overview and rules reference need: ruleset version, factions, the 21 characters with stats, the 8 magic cards with effects, the event pool, synergy tables, the counter cycle and bonus. It reflects `StarterContent.FOR_NEW_MATCHES`. It is **separate from match snapshots**: existing matches always render their own pinned data from the match view, never from this endpoint. Tests and `docs/api.md` included |
| B2 | Match tokens and recovery data in `localStorage`, for local development only | See section 5. The XSS risk and local-only limitation are documented (frontend README and ADR-0002 note). Revisit with accounts |
| B3 | Local browser index of matches until accounts exist | PostgreSQL stays authoritative. The index stores only ids, dates and the last *server-reported* status. The browser never reconstructs or decides results |
| B4 | Viewer-safe `yourSynergies` in the match view | Server-computed from the viewer's **own** roster and own previous fighter: active roster tiers and battle-order synergies that would apply. Never opponent data. Additive API change, tests and docs. React never re-implements synergy rules |
| B5 | Dark fantasy arena, anime-inspired presentation, distinctive faction palettes | Starting palettes (suggestions, not permanent): **Ninja** violet, purple and charcoal; **Pirate** crimson, bronze and gold; **Knight** steel blue, silver and navy; **Mage** teal, emerald and arcane highlights. Broad references are Legends of Runeterra, Shadowverse, Gwent and Marvel Snap, for polish and feel only. Copy no artwork, branding, layouts or assets; ArcClash gets its own identity |
| B6 | CSS Modules with design tokens | Custom properties for colours, typography, spacing, card dimensions, animation timing, shadows and faction themes. No UI framework, no duplicated styling |

**Approved stack:**

| Tool | Role |
|---|---|
| React, TypeScript (strict), Vite | Application and build |
| TanStack Query | Server state |
| Zod | Response validation |
| Motion | Animation |
| CSS Modules | Styling |
| Vitest, Testing Library, MSW | Unit and component tests |
| Playwright | End-to-end tests |

Supporting choices:
- Node.js: current LTS, pinned in `.nvmrc` and `engines`.
- A committed `package-lock.json`, installed with `npm ci`.
- A frontend CI workflow.
- Small justified additions only: React Router, self-hosted OFL fonts through `@fontsource`,
  ESLint and Prettier.

**Out of scope for this milestone:**
- Championship gameplay, custom deck building, permanent character abilities;
- multiplayer, ranking, social features, monetization;
- public deployment.

## 2. Visual direction

**The look:**
- A dark fantasy arena: deep twilight backdrop, arena floor glow, subtle particles.
- Large, angular card frames with faction-tinted edges and foil-like highlights.
- Bold numerals for ATK, DEF and SPD.

**Stances:**
- Attack: blade icon, red. Defense: shield icon, blue. Speed: gust icon, gold.
- The counter triangle (Attack → Speed → Defense → Attack) appears wherever a stance is chosen.

**Accessibility:** never colour alone; every faction and stance has an icon and a label.

**Placeholder art:**
- Original procedural SVG portraits: a faction emblem and a geometric pose silhouette, seeded by the
  character id, plus initials. Deterministic and replaceable.
- No copyrighted characters, artwork or recognisable franchise styles.

**Typography:** a strong display face and a clean sans, both OFL and self-hosted.

**The goal:** a polished digital strategy card game, not a dashboard or a generic web form.

## 3. F2 visual checkpoint (owner review before remaining screens)

An implemented, running preview, reachable in development at `/preview`, containing:
1. Main menu.
2. Character card component, all four factions.
3. Magic card component.
4. Card backs.
5. Faction visual identities: emblem, palette, frame.
6. Drafting screen (pick n of 5, three offered cards, roster tray).
7. Battlefield layout (opponent row with hidden cards, centre stage, own hand).
8. Stance controls with the counter diagram.
9. Score display with the priority marker.
10. Event presentation (announcement banner and event card).
11. Example duel reveal and effect animations replaying the committed resolution fixtures: stat
    changes, synergy, magic, a Spell Shield block, a swap, original and final stance, counter bonus,
    the Duel Power build-up and the winner.

Desktop and mobile widths and reduced motion are shown. Nothing beyond F2 is finalised before the
owner approves.

### 3.1 Owner's preliminary visual decisions (2026-12-04)

Made before the owner reviews the running preview; card proportions, text density, typography and
overall visual quality are decided after that review.

| # | Decision | Implementation (F2) |
|---|---|---|
| V1 | Keep the dark fantasy arena, gold-on-night theme and distinct faction colours for now | Unchanged |
| V2 | Card proportions, text density, typography and visual quality: decided after the review | Settled 2026-12-05: kept as implemented (section 3.2) |
| V3 | Keep the 3.2-second event announcement as a **provisional** default; players can dismiss it at once or replay it; the active event and its effect stay accessible throughout the duel | `EVENT_ANNOUNCEMENT_MS`. `EventBanner` closes on its Dismiss button, Escape or a click on it. "Announce the event again" replays it. The event card stays in the battlefield's field panel and in the duel stage for every replay beat. A polite live region announces it to screen readers |
| V4 | Keep the swipeable mobile draft cards at a readable size; add clear navigation indicators; make all three options easy to compare | On phones: previous/next arrows, one marker per offered card (current card highlighted, selected card outlined), an "n / 3" position, and a table of all three cards with their ATK, DEF and SPD. Choosing a row selects that card. Wide screens show all three cards and no extra controls |
| V5 | Motion follows the system's accessibility setting by default; players can override it in settings | Already so: the Motion control (System, Reduced, Full) defaults to System |

### 3.2 Owner approval of F2 (2026-12-05)

The owner reviewed the running preview locally and **approved the current visual direction**.
F2 is complete. This settles V2:

| # | Decision |
|---|---|
| A1 | Keep the current visual identity: the dark fantasy arena and gold-on-night theme |
| A2 | Keep the current card proportions and text density, the typography (Cinzel display, Inter body) and the faction colours |
| A3 | Keep the battlefield layout (opponent above, field in the centre, own team and commands below) and the animation direction of the duel replay |
| A4 | Implement F3–F8 (section 9) without a further approval between the steps. Scope stays a locally playable PvE Quick Duel: no Championship, deck building, character abilities, accounts, multiplayer, ranking, social features, monetization or deployment |
| A5 | Keep the `/preview` demonstration for development and visual testing |

## 4. Screens (after F2 approval)

| Screen | Content (all data from the API) |
|---|---|
| Main menu | New Quick Duel, Continue, Starter deck, History, Settings |
| Starter deck overview | From `GET /api/content/current` (B1): characters by faction, magic, events, synergies, counter cycle |
| Draft (5 picks) | Pick n/5, three offered cards, roster tray, own synergy preview (`yourSynergies`, B4) |
| Magic selection | Choose exactly 2 of 8 |
| Event announcement and choice | Banner when a duel opens. After a loss, choose 1 of 2 offered events |
| Duel board | Opponent: face-down cards, revealed fighters and magic, a ready indicator. Centre: event, score, priority marker. Own side: roster (played and unplayed), magic (used and unused), stance selector, optional magic, commit |
| Reveal and resolution | Simultaneous flip, then the step-log animation (section 6) |
| Match result | Winner, final score, per-duel summaries with replay from stored steps |
| History | The local index (B3); opening a match loads the server view |
| Settings | Animation speed, reduced motion (follows the OS, can be overridden), forget stored matches and credentials |

**Layouts:**
- **Desktop:** opponent at the top, battlefield in the centre, own hand at the bottom.
- **Mobile:** stacked layout, scrollable hand, bottom sheet for stance and magic, 44 px touch
  targets.
- **Keyboard:** fully operable, with a visible focus ring.

## 5. Networking, credentials, ordering and recovery

**Development proxy:** Vite proxies `/api` to `http://localhost:8081`, so the backend needs no CORS
change.

**Creation idempotency key:**
- Generated with `crypto.getRandomValues`: 24 bytes, base64url, 192 bits. `Math.random` is never
  used for anything credential-related.
- Treated as a credential while unused.
- Stored in `localStorage` as a *pending creation* record (key plus request body) until the first
  request with the returned token succeeds; then deleted.
- Only one creation attempt is in flight. A cross-tab lock (`navigator.locks`, with a
  `localStorage` lease fallback) keeps two tabs from racing.
- If a fresh token gets `404 match-not-found` before its first use, the client retries creation
  with the same key and body.
- If no confirmation arrives (crash or close), the pending record lets the next start resume
  creation with the same key.

**Participant token:**
- Stored per match in `localStorage` for recovery across browser restarts (B2, local development
  only).
- Sent only in the `Authorization` header.
- Never in URLs, routes, console logs, analytics or error reports. There are no analytics or
  third-party scripts.
- "Forget" removes a match's token and index entry; "Forget all" clears everything.

**XSS posture:**
- No `dangerouslySetInnerHTML`, no HTML from the server; all text renders as text.
- A strict Content Security Policy in the Vite preview and production build.
- Documented risk: a script running on the page could read `localStorage`. Accepted only for local
  development.

**Ordering:**
- At most one gameplay command in flight per match; controls are disabled meanwhile.
- Every view carries `version`. The store keeps the highest version and ignores older responses,
  which covers late responses, retries and other tabs.

**Retries and errors:**
- A network error, a 5xx or `409 concurrent-update` retries the same command with backoff. Commands
  name their position, so a replay returns the current view and never double-applies.
- `409 stale-position`, `wrong-phase` or `already-submitted` refetch the view.
- `409 match-finished` routes to the result screen.
- 422 rule violations should not occur because the UI offers only legal choices. If one does, the
  client refetches and shows the server's fixed text.
- `401` or `404` with a stored token offers "remove from history".

**Recovery:**
- `/match/:matchId` (never a token) loads the token, fetches the view, and routes by `awaiting`.
- The view is refetched on focus and when the browser comes back online. An offline banner shows
  retry status.
- No polling: the CPU acts inside each command.

## 6. Duel animation and state separation

**Two kinds of state:**
- **Authoritative state** is the latest server view (query cache).
- **Presentation state** is a per-duel *replay cursor*, keyed by `(matchId, setNumber, duelNumber)`.

**How a duel plays:**
- When a view contains a newly resolved duel, it is queued for presentation.
- The board shows the pre-duel layout until that duel's animation finishes or is skipped. A newer
  view (for example the next event) waits behind the queue, so an unfinished explanation is never
  interrupted.
- The id of the last presented duel per match is stored, so a finished duel never replays by itself
  (no replay loops). Replays happen only on request.

**Page reload during an animation:**
- The stored cursor says the duel was not finished, so the board offers "watch result" or jumps
  straight to the result.
- Authoritative state is never lost, because it is always refetched.

**Pure, tested `stepTimeline(steps)`:**
- An exhaustive switch over every step type in `docs/api.md`, mapping steps to beats:
  - reveal flip;
  - shield aura;
  - stat chip with a source badge (synergy tier, event, magic);
  - Spell Shield block and shatter, naming the blocked effect;
  - floor;
  - swap;
  - stance change showing original → final, with a dice icon for random changes;
  - counter cancelled or withheld;
  - base power (the final-stance stat highlighted twice);
  - counter bonus;
  - power modifier and final power;
  - tie-break (SPD or marker);
  - winner.
- Displayed numbers come only from the steps and the stored final values.

**Controls and accessibility:**
- Speed (1×, 2×, instant), skip, replay.
- Reduced motion turns every beat into an instant state change with a short fade.
- A text log in an ARIA live region narrates every step.

**Compatibility:** `prototype-1` and `prototype-2` views both work. `finalStance`, the newer step
types and `yourSynergies` are optional in the schemas.

## 7. Project layout

```
frontend/
  src/api/        client.ts, schemas.ts (Zod), problems.ts
  src/session/    idempotency.ts, credentialStore.ts, matchIndex.ts, tabLock.ts
  src/match/      useMatchView (version ordering), commands (single flight), routing by `awaiting`
  src/duel/       stepTimeline.ts (pure), presentationQueue.ts, DuelStage, beat components
  src/components/ CharacterCard, MagicCard, CardBack, EventCard, StancePicker, CounterDiagram, ScoreBoard, PowerMeter
  src/screens/    MainMenu, DeckOverview, Draft, MagicSelection, DuelBoard, EventChoice, MatchResult, History, Settings, Preview
  src/art/        procedural portraits and faction emblems
  src/styles/     tokens.css, faction themes
```

Implementation note (F2): the preview is `src/preview/` (shell, scenes and their demonstration
data) rather than a screen in `src/screens/`, so none of it ships into the real screens by
accident. Presentation settings (motion preference, replay speed) are in `src/settings/`. The beat
model is `src/duel/stepTimeline.ts`.

Implementation note (F3–F8): the presentation queue is `src/duel/presentationQueue.ts`. The
battlefield (`src/board/`) and the draft components (`src/draft/`) are shared by the real screens
and the preview, so both look the same; the preview keeps its own demonstration data. The real
screens are in `src/screens/` (menu, match, deck, history, settings).

## 8. Testing

**Unit tests:**
- `stepTimeline` for every step type, against the v1 and v2 fixtures;
- version ordering;
- the presentation queue (no interruption, no replay loop, reload behaviour);
- problem mapping and retries;
- idempotency key entropy and format; the credential store; the tab lock.

**Component tests:** cards, stance picker, and the draft, magic and duel flows with MSW.

**End-to-end tests:** Playwright plays complete Quick Duels against the **real backend and
PostgreSQL**, on desktop and mobile viewports and with reduced motion.

**CI:** a new `frontend-ci.yml` runs `npm ci`, lint, typecheck, unit and component tests, and the
build. A full-stack end-to-end job is added once it is stable.

## 9. Work breakdown

| # | Step |
|---|---|
| F0 | Backend: `GET /api/content/current` (B1) and `yourSynergies` (B4), with tests and API docs |
| F1 | Scaffold, tooling, CI, API client with Zod schemas, credentials and creation flow, Vite proxy |
| F2 | Design tokens, components, procedural art, `/preview` checkpoint (section 3). **Owner review** |
| F3 | Menu, creation and recovery, routing by `awaiting`; loading, error, offline and reconnect states |
| F4 | Draft and magic selection |
| F5 | Duel board, event announcement and choice, commit flow |
| F6 | Full duel animation, presentation queue, skip, speed, reduced motion, text log |
| F7 | Result, replays, history, settings, starter deck overview |
| F8 | Responsive and accessibility pass, Playwright suite against the real backend, README |

### 9.1 Implementation notes (F3–F8, 2026-12-05)

Everything follows sections 4–6. Where the plan left a detail open, the implementation chose the
following; all of it is presentation only and changes no rule, content or CPU behaviour:

- **Menu:** Continue opens the most recently seen unfinished match in this browser's index. Match
  history lists every match the browser holds a key for.
- **Presentation queue:** instead of a cursor per duel, the browser stores how many of a match's
  resolved duels it has presented (`arcclash.v1.presented.<matchId>`, never decreasing). A match
  opened without that record (for example one started before F6) treats every resolved duel as
  presented, so nothing replays by itself. After a reload during a reveal, the screen asks:
  watch the duel, or show the result.
- **Event announcement:** the banner opens each time the duel screen opens (also after a reload),
  closes by itself after 3.2 s or with Escape, and can be replayed. The board names how the event
  was decided: drawn at random for the first duel of a set, or chosen by the previous duel's loser.
- **Mobile:** stacked layout with 44 px touch targets. Stance and magic are in the stacked choice
  panel below the team, as in the approved F2 battlefield, rather than a bottom sheet.
- **Opponent:** the board shows the CPU's ready state, fighters left, and the fighters and magic
  revealed in resolved duels. Unused magic is shown face down as the selection size (2) minus the
  revealed magic of the set: the count is public, the cards are not.
- **End-to-end tests:** `e2e/game.spec.ts` (section 8) runs against the real backend and
  PostgreSQL, locally and in CI (`.github/workflows/fullstack-e2e.yml`, added in the final review
  of 2026-12-05, which completes the full-stack job section 8 planned).
