# E6 — Custom deck builder and card collection: implementation plan

- **Status:** authorized by the owner on 2026-12-10 ("Begin E6 — Custom Deck Builder"), after Wave 1
  was approved as development content and merged (pull request #14). Branch
  `feature/e6-deck-builder`; local only until the owner approves a push.
- **Sources:** expansion specification v1.0 (4.1–4.4, 8.3, 9, 10, 13.1, 13.5, 14, 16.1 TD-6/TD-8/TD-11,
  16.2, 16.3), roadmap v1.0 (E6), ADR-0003, ADR-0005, ADR-0006, ADR-0008, ADR-0009, `docs/api.md`.

## 1. Scope

In scope (owner's E6 request):

1. **Collection browser** for a selected ruleset: characters and magic, search, faction, ability
   category, effect category and stat filters, sorting (name, ATK, DEF, SPD, total), full card
   details with the server's generated rules text, faction magic eligibility, in-deck versus
   available cards. Every card is available; nothing is unlocked.
2. **Deck construction:** create, name, edit, duplicate and delete several decks; 21 unique
   characters and 8 unique magic, no duplicates, no faction restriction; incomplete decks are saved
   as drafts and cannot start matches.
3. **Deck analysis** from the server: faction distribution, average and distribution of stats,
   ability categories, potential tiers, partnerships, same-faction and directed cross-faction pairs,
   chains, magic compatibility warnings; potential, never "active".
4. **Browser persistence** (Q-18, TD-8): decks in `localStorage`, versioned export and import with
   validation; no credential ever in a deck or an export.
5. **Quick Duel integration:** choose a valid custom deck (or the ready-made deck) before creating a
   development match; the server validates and pins the exact deck; the CPU never sees it.
6. **Screens** in the existing visual identity, responsive and keyboard accessible.

Not in scope (owner): rebalancing Wave 1, Wave 2, advanced CPU (E7), Championship (E8), Draft Arena
(E9), accounts (E12), multiplayer, final artwork, publishing `expansion-1`, pushing or merging.

## 2. Decisions (ENGINEERING; smallest reversible choices)

| # | Decision | Why |
|---|---|---|
| D1 | Custom decks are offered for the rulesets new matches can pin under contract v3: today the **development packs** (development content on). Standard `prototype-2` keeps its fixed starter deck and its creation path unchanged | `prototype-2` has exactly 21 + 8 cards, so its only legal deck is the starter deck; the v2 path and its golden files stay untouched; the owner asked for custom decks in development matches |
| D2 | Stateless endpoints `GET /api/decks/collection/{ruleset}`, `POST /api/decks/validation` and `POST /api/decks/analysis` (spec 14); they read only the request and the ruleset, store nothing, and are 404 `development-content-unavailable` whenever the ruleset is not offered (development content off, unknown pack, the `production` profile) | spec 14, TD-8, 16.3 "deck endpoints"; no new problem code for one meaning |
| D3 | Validation reuses `ContentValidator.validateDeck` (spec 4.2 errors `DECK_SIZE`, `DUPLICATE_CARD`, `UNKNOWN_CARD`; warnings `FACTION_MAGIC_UNUSABLE`, `FACTION_MAGIC_RARE`, `FEW_UNIVERSAL_MAGIC`) | one validator for packs, CPU decks (ADR-0005 §4) and players |
| D4 | Analysis is a pure function `game.v3.deck.DeckAnalysis` over the ruleset, the deck and the synergy catalog; it uses the rules' own thresholds (`SynergyShape.Tier`, the partnership condition of `SynergyPreview`, `SynergyEngine.ROSTER_SIZE`) and only reports what a five-fighter roster drawn from the deck **could** reach | the frontend computes no game rule; "potential" is the only claim a deck can support |
| D5 | A synergy is **potential** when the real `SynergyEngine` selects it for some five-fighter roster the deck can supply and some order of play: the analysis enumerates the roster faction compositions (a few hundred at most) and asks the engine. A deck of 21 Ninja therefore reaches Ninja tier III but never tier I (which needs exactly two) | no selection rule is restated; never more than the ruleset offers |
| D6 | Collection resource: the existing card and magic views plus `strength`, `abilityCategories` (the ability's tags), `category` (magic) and `effectKinds` (the distinct effect kinds of the card's clauses), the synergies, the ready-made deck, the deck size rules; `ETag` = content hash | filters need categories; no change to match views |
| D7 | `POST /api/matches` gains an optional `deck: {characterIds, magicIds}`, valid only with `developmentPack` (otherwise 422 `custom-deck-unsupported`); an invalid deck is 422 `invalid-deck` (fixed text) and creates nothing; at most 64 ids per list and 80 characters per id (400 otherwise) | spec 14 "match creation takes the deck's card ids"; bounded input |
| D8 | The human's participant stores the custom deck as its format-3 deck snapshot with the pack's content hash; the CPU keeps the pack's ready-made deck; a creation replay must repeat the same deck (else `idempotency-key-reused`) | per-participant snapshots already exist (E4); no migration; editing a saved deck can never reach a match |
| D9 | Browser storage: one key `arcclash.v1.decks` holding `{version: 1, decks: [...]}`; each deck has `id`, `name`, `rulesetVersion`, `contentHash` (of its last edit), `characterIds`, `magicIds`, `createdAt`, `updatedAt`. Unreadable stored data is moved aside to `arcclash.v1.decks-unreadable` (never deleted) and reported | survives refreshes; nothing lost silently |
| D10 | Export file `arcclash-deck` version 1: `{format, version, name, ruleset: {version, contentHash}, characterIds, magicIds}` only, as a `.json` download or copied text; import accepts a file or pasted text up to 64 KB, refuses malformed JSON, wrong format or version, unknown rulesets, duplicate or unknown cards, and keeps the deck as a draft when it is merely incomplete. A content-hash difference is a notice, never a silent change | spec 16.2 "re-validated, never silently altered" |
| D11 | A deck whose ruleset changed or that holds retired ids stays stored; the editor marks missing cards and the server's validation blocks match creation until it is edited | spec 4.2 "an id retired by a later ruleset makes the deck invalid until edited" |
| D12 | Screens: `/decks` (deck list, import), `/decks/:deckId` (collection and deck side by side on wide screens; Collection, Deck and Analysis tabs on phones) and `/collection` (browse without a deck); the main menu's development section gains a deck choice. No new dependency; CSS grid with `content-visibility` for the collection (TD-11), measured at 180 cards | spec 14 and TD-11 |
| D13 | Hidden information: the deck endpoints answer only about the caller's request; match views keep showing only the viewer's own deck and the opponent's resolved duels; the v3 CPU reads only its own deck (a test compares CPU decisions of matches differing only in the human's deck) | ADR-0003, ADR-0005, 16.3 |

## 3. Work

1. Backend: `DeckAnalysis` (pure), deck controller and DTOs, creation with a deck, problem codes,
   tests (unit, web, PostgreSQL integration, production isolation, CPU boundary).
2. Frontend: deck store and export/import (zod), API client and schemas, collection browser,
   deck editor, analysis panel, deck list, menu integration; unit tests.
3. Playwright (full stack): build, save, refresh, export/import, invalid imports, start and finish a
   Quick Duel with a custom deck, deck edits leave the match unchanged, phone and keyboard use.
4. Documentation: `docs/api.md`, `docs/STATUS.md`, the roadmap, the frontend README; this plan's
   result section.

## 4. Acceptance

- Deck rules and warnings tested on server and client; no deck stored by the server.
- A complete Quick Duel with a custom deck through the real screens.
- Existing matches unchanged by deck edits; `prototype-1`/`prototype-2` matches, golden files and
  snapshot fixtures untouched; `prototype-2` stays the default.
- Collection rendering measured with 180 cards on a phone-sized viewport.
- `./mvnw verify`, the frontend checks and both Playwright projects pass.

## 5. Result (2026-12-10, branch `feature/e6-deck-builder`, local commits, not pushed)

**Backend.**
- `GET /api/decks/collection/{ruleset}`, `POST /api/decks/validation` and `POST /api/decks/analysis`
  (`deck/`), offered for development packs only and 404 elsewhere; nothing is stored.
- `game.v3.deck.DeckAnalysis` (pure): composition, stat averages and distributions, ability
  categories, and potential tiers (with their exact draft ranges), partnerships, pairs and chains
  found by enumerating every roster composition the deck can supply through the real
  `SynergyEngine`; magic compatibility with the offered chance. Cross-checked by brute force over
  card subsets for 40 random decks.
- Match creation takes an optional `deck` with a development pack: validated with
  `ContentValidator.validateDeck` (422 `deck-size`, `duplicate-card`, `unknown-card`; 422
  `custom-deck-unsupported` without a pack), pinned as the human's deck snapshot, the CPU keeping
  the ready-made deck; part of the idempotent body. No migration; prototype matches, golden files
  and snapshot fixtures untouched; `prototype-2` stays the default.

**Frontend.**
- `/decks` (saved decks: new, copy of the ready-made deck, import from file or pasted code,
  duplicate, export as a file or a copied code, delete with confirmation), `/decks/{id}` (the
  builder: collection, deck and analysis side by side, tabs on a phone; saved as you edit) and
  `/collection`; a **Decks** navigation entry; in the menu's development section, **Your deck**
  (ready-made or a valid saved deck; drafts listed but not selectable) and a **Deck builder** link.
- Filters and sorting run in the browser; every rule, finding and analysis comes from the server.
  Findings are phrased from their code and path with card names; unknown codes show the server text.
- Storage (`arcclash.v1.decks`, version 1) and the export format (`arcclash-deck` v1) as D9 and D10;
  "Forget all matches" keeps decks.
- The deck screens are a lazily loaded chunk (43 kB), and the build splits the libraries into
  `react` and `vendor` chunks, so no chunk reaches Vite's 500 kB warning (the app chunk was 495 kB
  before E6).

**Verification.** `./mvnw verify`: 785 tests, 0 failures (coverage 96.5% / 89.2%). Frontend:
format, lint, typecheck, 242 unit and component tests, build; Playwright: 12 preview and 27
full-stack tests (4 new in `e2e/decks.spec.ts`). Search, clear and sort over a 180-character
collection on a 390 × 844 viewport: about 0.5 s against the dev server.

**Limitations.** Decks live in one browser until accounts and server decks (E12); custom decks
only for development packs; the CPU always plays the pack's ready-made deck (E7 brings CPU decks);
the analysis lists what is reachable, not how likely it is in a draft.

