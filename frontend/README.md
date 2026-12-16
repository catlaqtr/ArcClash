# ArcClash frontend

React + TypeScript + Vite client for ArcClash. **Local development only** (ADR-0002): there are no
accounts yet, so match access rests on participant tokens stored in this browser. Do not deploy it
publicly before accounts, authentication and match ownership exist.

The backend is authoritative for every gameplay decision. This client renders server state and
legal actions and replays the server's ordered resolution log. It never computes a Duel Power,
counter, synergy, effect or winner.

## Prerequisites

- **Node.js 26 LTS**, version **26.14.0** (`.nvmrc`; `package.json` enforces `>=26.13.0 <27` and
  `.npmrc` refuses other versions; CI reads `.nvmrc`). On Windows, see
  [Windows: run the visual preview](#windows-run-the-visual-preview).
- For anything that talks to the server: Docker Desktop and JDK 21, as described in the
  [root README](../README.md).

## Install

```bash
cd frontend
npm ci
```

`npm ci` installs the exact versions from the committed `package-lock.json`. `.npmrc` pins new
dependencies to exact versions and refuses an unsupported Node version.

## Run (Windows PowerShell)

1. Start PostgreSQL and the backend from the repository root (see the root README):

   ```powershell
   docker compose up -d
   cd backend
   $env:POSTGRES_PASSWORD="<your password>"; .\mvnw.cmd spring-boot:run
   ```

2. In a second terminal, start the dev server:

   ```powershell
   cd frontend
   npm run dev
   ```

3. Open <http://localhost:5173/>, choose the match format (**Quick Duel** or **Championship**) and
   start the match.

Without Node.js or a JDK, Docker runs the whole game, frontend included:
[Running everything in Docker](../README.md#running-everything-in-docker).

## Playing a Quick Duel

The game screens play a complete PvE Quick Duel (one set) or Championship (E8: best of three sets,
a fresh draft and magic choice every set) against the server's CPU. Every screen renders this
player's match view from the server. The server decides the offers, the events, the CPU's choices,
every duel and the winner; the client only shows legal choices and sends them.

| Screen          | URL                              | What it does                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Main menu       | `/`                              | The match format (Quick Duel or Championship, with an explanation) and New Quick Duel or New Championship, Continue (the latest unfinished match), Starter deck, Match history, Settings, and the server connection state; with development content, New development match (pack, your deck and, for packs with CPU decks, the E7 CPU opponent: difficulty, personality, CPU deck)                                           |
| Draft           | `/match/<id>`                    | Five picks of one from three offered cards, the private roster tray and its synergies as the server reports them                                                                                                                                                                                                                                                                                                             |
| Magic selection | `/match/<id>`                    | Choose 2 of the 8 magic cards for the set                                                                                                                                                                                                                                                                                                                                                                                    |
| Event choice    | `/match/<id>`                    | After losing a duel, choose the next duel's event from the two the server offered                                                                                                                                                                                                                                                                                                                                            |
| Battlefield     | `/match/<id>`                    | Event announcement, score and priority marker, the opponent's hidden hand, fought fighters and used magic, your team, stance and optional magic, then lock in                                                                                                                                                                                                                                                                |
| Reveal          | `/match/<id>`                    | The server's resolution of the duel, step by step (play, step, skip, speed, text log), or the result at once                                                                                                                                                                                                                                                                                                                 |
| Set result      | `/match/<id>`                    | E8, between the sets of a Championship: the decided set, the set score, what resets, then the next set's draft                                                                                                                                                                                                                                                                                                               |
| Result          | `/match/<id>`                    | Victory or defeat, the duel score, every duel of the match with a replay link; for a Championship the set score, every set and the duels of each set                                                                                                                                                                                                                                                                         |
| Duel replay     | `/match/<id>/duels/<set>/<duel>` | A resolved duel replayed from the stored steps                                                                                                                                                                                                                                                                                                                                                                               |
| Starter deck    | `/deck`                          | The current content (`GET /api/content/current`): how a duel is decided, factions and synergies, characters, magic, events                                                                                                                                                                                                                                                                                                   |
| Decks           | `/decks`, `/decks/<id>`          | E6: decks saved in this browser (new, copy of the ready-made deck, import, export, duplicate, delete) and the builder: collection, deck, analysis; **Copy to…** copies a deck into another pack as a new deck                                                                                                                                                                                                                |
| Collection      | `/collection`                    | E6: every card of a development pack, with filters, sorting and full card details                                                                                                                                                                                                                                                                                                                                            |
| History         | `/history`                       | The matches this browser holds keys for: continue, view the result, forget one                                                                                                                                                                                                                                                                                                                                               |
| Draft Arena     | `/arena`                         | E9, development content with CPU decks: how a run works, the difficulty table, start a run, this browser's runs                                                                                                                                                                                                                                                                                                              |
| Arena run       | `/arena/<runId>`                 | E9: the character draft (3 offers, N/21, picks by faction, deck analysis), the magic draft (3 offers, N/8, usable fighters), the dashboard (record, encounters, next difficulty, deck, start or continue an encounter, abandon with confirmation) and the result (record, encounters, deck, copy to the deck builder, new run). An encounter is played on `/match/<id>`, whose result offers the next encounter in one click |
| Settings        | `/settings`                      | Motion (follow the system, reduced, full), duel replay speed (1×, 2×, instant), forget all matches                                                                                                                                                                                                                                                                                                                           |

- **Routing follows the server.** `/match/<id>` shows the screen for the view's `awaiting`. A
  reload, a browser restart or a second tab continues where the match stands. The address carries
  the match id only, never a token.
- **Presentation queue** (`src/duel/presentationQueue.ts`): a newly resolved duel is presented
  before the next screen appears, so a reveal is never cut short by the next event or duel. This
  browser remembers how many resolved duels it has presented. A finished presentation never plays
  again by itself: replays are on request. After a reload during a reveal, the screen asks whether
  to watch the duel or show the result.
- **Hidden information:** the opponent's side shows only what the server's view contains: whether
  the CPU is ready, how many fighters it has left, and the fighters and magic already revealed in
  resolved duels.
- **Network failures:** a command that fails is retried safely (it names its position); if it
  still fails, a notice explains it and the controls stay usable. An offline banner shows while the
  browser is offline, and the view reloads on focus and when the connection returns.

## Visual preview (F2 checkpoint)

The preview at **<http://localhost:5173/preview>** needs only the dev server (`npm run dev`), with
no backend, Docker or database. It shows the visual direction on **demonstration data only**: a
snapshot of the server's public prototype-2 content
(`src/preview/fixtures/content-prototype-2.json`) and the backend's two stored duel resolutions
(`resolution-v1.json`, `resolution-v2.json`, exact copies of
`backend/src/test/resources/snapshots/` apart from line endings, checked by a test). A real match
always renders the server's match view; the preview decides nothing and makes no API calls.

| Scene       | URL                    | Shows                                                                                                                                                                                                                       |
| ----------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Menu        | `/preview`             | Branding, menu, card fan, the four factions                                                                                                                                                                                 |
| Cards       | `/preview/cards`       | Faction identities and synergies, all 21 characters, 8 magic cards, card states, card backs, 5 events                                                                                                                       |
| Draft       | `/preview/draft`       | Pick 3 of 5: three offered cards, confirm, the private roster tray, roster synergies. On a phone the cards swipe, with arrows, position markers and a table comparing all three                                             |
| Battlefield | `/preview/battlefield` | Opponent row (hidden hand, fought, magic), score and priority marker, event announcement (dismiss or replay it; the event stays on the board), stance picker with the counter cycle, optional magic, lock-in                |
| Duel        | `/preview/duel`        | Replay of a stored resolution: reveal, synergies, magic, a Spell Shield block, a stat swap, original and final stance, the counter bonus, Duel Power build-up and the winner, with play, step, skip, speed and the text log |

The v2 fixture contains two test-only character-ability sources ("Fixture Ability", "Fixture
Cancel"). The replay labels them as test fixtures: character abilities are not in the game.

Motion follows the operating system's reduced-motion setting unless the Motion control (System,
Reduced, Full) overrides it; the choice and the replay speed are the only things the preview
stores (`arcclash.v1.settings`).

`npm run screenshots` captures the scenes at 1440×900 and on an iPhone 13 profile into
`screenshots/` (ignored by git).

The dev server listens on `localhost:5173` only and forwards `/api` to the backend on
`localhost:8081`, so the backend needs no CORS setup. Set `ARCCLASH_API_TARGET` to point the proxy
somewhere else. On macOS and Linux the commands are the same, with
`POSTGRES_PASSWORD=<your password> ./mvnw spring-boot:run` for the backend.

## Windows: run the visual preview

These steps need only Git and Node.js: no Docker, JDK or backend. Use PowerShell.

To run everything instead, backend included, with Docker Desktop and without installing Node.js or
a JDK: get the branch (step 1), then follow
[Running everything in Docker](../README.md#running-everything-in-docker).

1. **Get the branch.** In an existing clone (commit or stash local changes first):

   ```powershell
   cd <path to your ArcClash clone>
   git fetch origin feature/frontend
   git switch feature/frontend
   git pull
   ```

   Without a clone, run `git clone https://github.com/catlaqtr/ArcClash.git`, then
   `cd ArcClash` and `git switch feature/frontend`.

   `frontend/.gitattributes` checks the frontend out with LF line endings, which the formatting
   check expects, even with Git for Windows' default `core.autocrlf=true`.

2. **Install Node.js 26.14.0** (the version in `frontend/.nvmrc`). Either:
   - the Windows installer for exactly this version:
     <https://nodejs.org/dist/v26.14.0/node-v26.14.0-x64.msi> (`node-v26.14.0-arm64.msi` on ARM
     machines), or
   - **nvm-windows**. It does not read `.nvmrc`, so name the version. `nvm use` may need an
     Administrator terminal.

     ```powershell
     nvm install 26.14.0
     nvm use 26.14.0
     ```

   Open a new PowerShell window and check:

   ```powershell
   node --version   # v26.14.0
   npm --version    # 11.21.3 (bundled with Node 26.14.0)
   ```

   If PowerShell reports that running scripts is disabled (`npm.ps1`), allow local scripts once
   with `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned`, or call `npm.cmd` and `npx.cmd`
   instead.

3. **Install the dependencies** (exact versions from `package-lock.json`):

   ```powershell
   cd frontend
   npm ci
   ```

4. **Run the preview:**

   ```powershell
   npm run dev
   ```

   Open <http://localhost:5173/preview>. Stop the server with `Ctrl+C`.

5. **Generate the screenshots.** Install Playwright's Chromium once (the build that matches the
   pinned `@playwright/test`), then capture. A dev server that is already running is reused,
   otherwise one is started and stopped automatically.

   ```powershell
   npx playwright install chromium
   npm run screenshots
   ```

   The 23 PNGs land in `frontend\screenshots\`: 16 desktop at 1440×900 (2× pixel density) and 7
   phone at 390×844 (iPhone 13 profile, 3×). `npx playwright test --project=preview` runs the preview's browser
   tests the same way.

## Scripts

| Command                                   | What it does                                                                                                                                                                                                       |
| ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `npm run dev`                             | Dev server with hot reload on <http://localhost:5173>                                                                                                                                                              |
| `npm run build`                           | Typecheck and production build into `dist/`                                                                                                                                                                        |
| `npm run preview`                         | Serves `dist/` on <http://localhost:4173> with the production security headers; `/preview` works there too                                                                                                         |
| `npm run typecheck`                       | `tsc -b` over the app, tests and config files                                                                                                                                                                      |
| `npm run lint`                            | ESLint (type-checked rules); warnings fail                                                                                                                                                                         |
| `npm run format` / `format:check`         | Prettier                                                                                                                                                                                                           |
| `npm test`                                | Unit and component tests (Vitest, Testing Library, MSW); no backend needed                                                                                                                                         |
| `npm run test:e2e`                        | All Playwright projects; `fullstack` needs the backend running                                                                                                                                                     |
| `npx playwright test --project=preview`   | The `/preview` checkpoint end to end; no backend needed                                                                                                                                                            |
| `npx playwright test --project=fullstack` | Match creation, complete Quick Duels and best-of-three Championships, a development match, the Duel Lab, the deck builder, the E7 CPU opponents and complete Draft Arena runs against the real backend; also in CI |
| `npm run screenshots`                     | Desktop and phone screenshots of the preview into `screenshots/`                                                                                                                                                   |

Playwright uses Chromium. Run `npx playwright install chromium` once on a new machine.

The `fullstack` project needs the backend on port 8081 (from source or the Docker backend
container) with local development content switched on (`ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true`;
the Docker backend has it) and the dev server, which Playwright starts or reuses (the creation tests' harness page
is not in the production build). GitHub Actions runs it for every push and pull request
(`.github/workflows/fullstack-e2e.yml`): PostgreSQL from `compose.yaml`, the backend jar started as
from source, and the dev server, so a change to either side cannot silently break browser
gameplay. `e2e/game.spec.ts` plays complete Quick Duels through the real
screens (`e2e/play.ts`) against the real backend and PostgreSQL:

- desktop, with one reveal watched to the end and the result checked against the server's own view;
- a phone viewport without sideways scrolling (the match, menu, starter deck, history and
  settings), and reduced motion;
- keyboard only, without a pointer;
- reloads in the draft and during a reveal, a browser restart with the stored keys, and a match
  this browser holds no key for;
- lost responses replayed safely (a draft pick and a duel lock-in: applied once, revealed once),
  an offline command that works once back online, and stale second tabs whose commands are
  refused (a draft pick, and a different fighter for a duel already locked in);
- no token in any address.

`e2e/decks.spec.ts` (E6) builds a Wave 1 deck that shares no card with the ready-made deck, keeps it
across a reload, exports and re-imports it, plays a complete development match with it (checking
that the draft and magic come from it and the CPU's revealed fighters from the ready-made deck),
then edits the deck and checks the finished match is unchanged. It also refuses malformed,
unknown-card and other-ruleset imports, builds by keyboard alone on a phone viewport, and times
search and sort over a 180-character collection.

`e2e/wave2.spec.ts` (E5 Wave 2) browses the 120-card `dev-e5-wave2` collection and its new
faction filters, copies a Wave 1 deck into Wave 2 with **Copy to…** (a new deck; the original is
unchanged) and imports, analyses and plays a Wave 2 partnership deck in a complete Quick Duel.

`e2e/wave3.spec.ts` (E5 Wave 3) does the same on the 180-card `dev-e5-wave3`
collection of all twelve factions: the four new faction filters, a Wave 2 deck copied into Wave 3
(the original unchanged), and a Wave 3 partnership deck (Sacred Oath) imported, analysed and played
in a complete Quick Duel.

`e2e/wave4.spec.ts` (E5 Wave 4, approved development content) checks the 240-card `dev-e5-wave4`
collection (60 magic, 24 universal), the 36 events with the published chance of each random outcome
and a recorded draw in the Duel Lab, the explanation of simultaneous suppression (Null Field and Sky
Tyrant) and the refusal of magic Silent Sanctum would certainly suppress, a Wave 3 deck copied into Wave 4 with the magic-change notice (the
original unchanged), and plays the Wave 4 ready deck in a complete Quick Duel.

`e2e/cpu.spec.ts` (E7) checks the CPU opponent options of `dev-e5-wave4` (five difficulties, six
personalities, 24 decks described without card lists). It plays a complete development match
against every difficulty, each with a chosen personality and CPU deck that the match screen names,
and checks that a random personality and deck stay hidden until the match is over.

`e2e/championship.spec.ts` (E8) plays complete best-of-three Championships through the real screens:
a Standard one, and a development one against a Normal CPU with a random personality and deck, with
the set result between sets and reloads while drafting, between sets and after the end.

`e2e/arena.spec.ts` (E9) plays a whole Draft Arena run on `dev-e5-wave4` through the real screens:
21 character and 8 magic picks (reloads must show the same stored offers), every encounter as a
Quick Duel with the one-click hand-off to the next until 7 wins or 3 losses, a mid-encounter
resume through the run, the result, and the deck copied into the deck builder; and a run abandoned
while drafting.

Each run creates new matches in the local database; nothing is deleted.

## Project layout

```
src/api/        client.ts (the only module that calls the backend), schemas.ts (Zod), errors and problem mapping
src/session/    idempotency keys, credential store, local match index, pending creation, cross-tab lock, createMatch, arena runs (arenaSession.ts)
src/match/      useMatchView (version ordering), single-flight command runner, routing by `awaiting`, match creation (both formats), Championship set score
src/app/        services and providers, router, the app shell, content and connection hooks
src/styles/     design tokens (colours, type, spacing, card sizes, motion) and global styles
src/art/        original procedural art: portraits, faction emblems, magic sigils, event scenes, icons
src/components/ cards, card back, event card and banner, stance picker, counter diagram, scoreboard, power meter, buttons
src/duel/       stepTimeline.ts (pure: server steps to presentation beats), presentationQueue.ts, DuelStage, replay controls
src/board/      the battlefield shared by the duel screen and the preview
src/draft/      the draft offer, roster tray and synergies shared by the draft screen and the preview
src/settings/   presentation settings: motion preference and replay speed
src/preview/    the /preview checkpoint: scenes and their demonstration data
src/arena/      E9: Draft Arena hooks (run view, commands, start, open an encounter) and texts
src/decks/      E6: deck storage, deck model (no duplicates, sizes), export/import format, collection filters, hooks
src/screens/    menu, match (draft, magic, event choice, duel, reveal, result, replay), deck, decks (E6 builder), arena (E9), history, settings
e2e/            Playwright tests and play.ts (plays a match through the screens); e2e/harness is a test-only page served by the dev server
```

## Credentials and local data

What this browser stores, all under `localStorage` keys starting with `arcclash.v1.`:

| Key                             | Content                                                                                                         |
| ------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `token.<matchId>`               | The confirmed participant token of a match                                                                      |
| `candidate.<matchId>.<attempt>` | A token received but not yet confirmed (only while creating a match or opening an arena encounter)              |
| `pending-creation`              | The idempotency key and body of an unfinished creation (until confirmed)                                        |
| `match.<matchId>`               | Index entry: ids, dates, the last server-reported status and duel score. Never a token or a view                |
| `presented.<matchId>`           | How many of the match's resolved duels this browser has presented (the presentation queue)                      |
| `arena.run.<runId>`             | E9: index entry of a Draft Arena run: id, pack, dates, last status and record. The run token is `token.<runId>` |
| `arena.pending`                 | E9: the idempotency key and pack of an unfinished run creation (until confirmed)                                |
| `lease.<name>`                  | The cross-tab lock fallback (only without Web Locks)                                                            |
| `settings`                      | Motion preference and replay speed. No match data                                                               |
| `decks`                         | E6: the saved decks (`{version: 1, decks: [...]}`): names, ruleset, card ids, dates. No secrets                 |
| `decks-unreadable`              | E6: stored deck data that could not be read, kept aside unchanged instead of deleted                            |

Rules the code follows:

- Tokens travel only in the `Authorization: Bearer` header and idempotency keys only in the
  `Idempotency-Key` header. Neither ever appears in a URL, a log, an error message or a screenshot.
  ESLint forbids `console`.
- Idempotency keys are 24 random bytes from `crypto.getRandomValues` (192 bits, 32 base64url
  characters). `Math.random` is banned by lint.
- No unsafe HTML: React renders all text as text. `dangerouslySetInnerHTML`, `innerHTML` and
  `outerHTML` are banned by lint. The production build sets a strict Content Security Policy:
  same-origin scripts, styles, fonts and API calls only, with no inline scripts and no third-party
  hosts.
- **Forgetting:** Match history forgets one match (its token, index entry and presentation
  record) after a confirmation. Settings → "Forget all matches" removes every `arcclash.v1.` key
  except the presentation settings and the saved decks (delete decks in the deck builder). Clearing the site data in the browser removes everything. The
  matches stay on the server; without the token this browser can no longer open them.

**Known risk (accepted for local development, revisit with accounts):** anything stored in
`localStorage` is readable by any script running on the page. A single cross-site-scripting bug
would expose every stored token. The mitigations above (no HTML injection, strict CSP, no
third-party scripts) reduce that risk but do not remove it. Accounts with httpOnly session cookies
replace this storage before any public deployment (ADR-0002, Milestone 7).

## Creating a match safely

Creation must survive lost responses, crashes and several open tabs without losing the token or
creating surprise duplicates. The steps (`src/session/createMatch.ts`):

1. **One creation at a time across tabs.** The Web Locks API (`navigator.locks`) grants the
   creation lock to one tab and releases it automatically if that tab closes or crashes. Without
   Web Locks, a lease in `localStorage` is used: write, wait, verify, renewed while alive, expiring
   8 s after a crash. **The fallback is best effort, not atomic.** `localStorage` has no
   compare-and-swap, so two tabs can still race. Correctness does not depend on either lock.
2. **The pending creation is written before the first request.** It holds the idempotency key and
   the body, so after a crash the next attempt replays the same request. The server returns the
   same match instead of a new one.
3. **Every received token is kept** as its own candidate, so concurrent attempts never overwrite
   each other. A retry before the token's first use returns a new token and invalidates the
   earlier one.
4. **Confirmation:** the first successful `GET` with a candidate confirms it. Superseded tokens
   get `404` and are skipped. Only then are the candidates and the pending key deleted.
5. **Worst case** after an unlucky race without Web Locks: an extra, unused match on the server.
   Never a lost or leaked credential for the match the player continues.

The behaviour is tested in two places:

- `src/session/*.test.ts`, with an in-memory backend emulating the server's rules;
- `e2e/creation.spec.ts`, with real Chromium tabs against the real backend:
  - a lost response;
  - a tab closed mid-request while another tab waits for the lock;
  - two tabs resuming one creation;
  - two tabs creating at once;
  - the lease fallback, including a crashed lease holder.

## Responses, ordering and retries

- **Validation:** every response is checked with Zod. Unknown fields are ignored. Unknown step
  types from a newer server are kept and narrated generically.
- **Ordering:** views carry an increasing `version`, and the client keeps the highest version seen,
  so a late response can never move the board backwards.
- **Commands are single-flight per match.** An identical command shares the request in flight; a
  different one is refused until it finishes.
- **Retries:** transient failures (network, 5xx, `concurrent-update`) are retried with backoff.
  Because commands name their position (set, pick or duel), a retry is a safe replay.
- **Problem codes** map to actions in `src/api/problems.ts`: reload on `stale-position` /
  `wrong-phase` / `already-submitted`, the result on `match-finished`, a lost-access state for
  rejected tokens, and the server's fixed text for rule violations.
