# ArcClash frontend

React + TypeScript + Vite client for ArcClash. **Local development only** (ADR-0002): there are no
accounts yet, so match access rests on participant tokens stored in this browser. Do not deploy it
publicly before accounts, authentication and match ownership exist.

The backend is authoritative for every gameplay decision. This client renders server state and
legal actions and replays the server's ordered resolution log. It never computes a Duel Power,
counter, synergy, effect or winner.

## Prerequisites

- **Node.js 26 LTS** (`.nvmrc`; `package.json` enforces `>=26.13.0 <27`). On Windows install it
  from nodejs.org or with `nvm-windows` (`nvm install 26.14.0`, then `nvm use 26.14.0`).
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

The dev server listens on `localhost:5173` only and forwards `/api` to the backend on
`localhost:8081`, so the backend needs no CORS setup. Set `ARCCLASH_API_TARGET` to point the proxy
somewhere else. On macOS and Linux the commands are the same, with
`POSTGRES_PASSWORD=<your password> ./mvnw spring-boot:run` for the backend.

## Scripts

| Command | What it does |
|---|---|
| `npm run dev` | Dev server with hot reload on <http://localhost:5173> |
| `npm run build` | Typecheck and production build into `dist/` |
| `npm run preview` | Serves `dist/` on <http://localhost:4173> with the production security headers |
| `npm run typecheck` | `tsc -b` over the app, tests and config files |
| `npm run lint` | ESLint (type-checked rules); warnings fail |
| `npm run format` / `format:check` | Prettier |
| `npm test` | Unit and component tests (Vitest, Testing Library, MSW); no backend needed |
| `npm run test:e2e` | Playwright browser tests; the `fullstack` project needs the backend running |

Playwright uses Chromium. Run `npx playwright install chromium` once on a new machine.

## Project layout

```
src/api/        client.ts (the only module that calls the backend), schemas.ts (Zod), errors and problem mapping
src/session/    idempotency keys, credential store, local match index, pending creation, cross-tab lock, createMatch
src/match/      useMatchView (version ordering), single-flight command runner
src/app/        services and providers, router
src/screens/    screens (currently a development landing page)
e2e/            Playwright tests; e2e/harness is a test-only page served by the dev server
```

## Credentials and local data

What this browser stores, all under `localStorage` keys starting with `arcclash.v1.`:

| Key | Content |
|---|---|
| `token.<matchId>` | The confirmed participant token of a match |
| `candidate.<matchId>.<attempt>` | A token received but not yet confirmed (only during creation) |
| `pending-creation` | The idempotency key and body of an unfinished creation (until confirmed) |
| `match.<matchId>` | Index entry: ids, dates and the last server-reported status. Never a token or a view |
| `lease.<name>` | The cross-tab lock fallback (only without Web Locks) |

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
