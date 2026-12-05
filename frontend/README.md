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

3. Open <http://localhost:5173/>.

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

| Command                                   | What it does                                                                                               |
| ----------------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `npm run dev`                             | Dev server with hot reload on <http://localhost:5173>                                                      |
| `npm run build`                           | Typecheck and production build into `dist/`                                                                |
| `npm run preview`                         | Serves `dist/` on <http://localhost:4173> with the production security headers; `/preview` works there too |
| `npm run typecheck`                       | `tsc -b` over the app, tests and config files                                                              |
| `npm run lint`                            | ESLint (type-checked rules); warnings fail                                                                 |
| `npm run format` / `format:check`         | Prettier                                                                                                   |
| `npm test`                                | Unit and component tests (Vitest, Testing Library, MSW); no backend needed                                 |
| `npm run test:e2e`                        | All Playwright projects; `fullstack` needs the backend running                                             |
| `npx playwright test --project=preview`   | The `/preview` checkpoint end to end; no backend needed                                                    |
| `npx playwright test --project=fullstack` | Match creation across tabs against the real backend                                                        |
| `npm run screenshots`                     | Desktop and phone screenshots of the preview into `screenshots/`                                           |

Playwright uses Chromium. Run `npx playwright install chromium` once on a new machine.

## Project layout

```
src/api/        client.ts (the only module that calls the backend), schemas.ts (Zod), errors and problem mapping
src/session/    idempotency keys, credential store, local match index, pending creation, cross-tab lock, createMatch
src/match/      useMatchView (version ordering), single-flight command runner
src/app/        services and providers, router
src/styles/     design tokens (colours, type, spacing, card sizes, motion) and global styles
src/art/        original procedural art: portraits, faction emblems, magic sigils, event scenes, icons
src/components/ cards, card back, event card and banner, stance picker, counter diagram, scoreboard, power meter, buttons
src/duel/       stepTimeline.ts (pure: server steps to presentation beats), DuelStage, replay controls
src/settings/   presentation settings: motion preference and replay speed
src/preview/    the /preview checkpoint: scenes and their demonstration data
src/screens/    screens (currently a development landing page)
e2e/            Playwright tests; e2e/harness is a test-only page served by the dev server
```

## Credentials and local data

What this browser stores, all under `localStorage` keys starting with `arcclash.v1.`:

| Key                             | Content                                                                              |
| ------------------------------- | ------------------------------------------------------------------------------------ |
| `token.<matchId>`               | The confirmed participant token of a match                                           |
| `candidate.<matchId>.<attempt>` | A token received but not yet confirmed (only during creation)                        |
| `pending-creation`              | The idempotency key and body of an unfinished creation (until confirmed)             |
| `match.<matchId>`               | Index entry: ids, dates and the last server-reported status. Never a token or a view |
| `lease.<name>`                  | The cross-tab lock fallback (only without Web Locks)                                 |
| `settings`                      | Motion preference and replay speed. No match data                                    |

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
- **Forgetting:** the development landing page has "Forget stored matches and credentials". It
  removes every `arcclash.v1.` key from this browser. Clearing the site data in the browser does
  the same. The matches stay on the server; without the token this browser can no longer open them.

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
