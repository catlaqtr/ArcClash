# ADR-0006: Content as data and content-addressed rulesets

- **Status:** Accepted (expansion technical decisions TD-1, TD-2, TD-3 and TD-5, 2026-12-06). The content format, loader, validator, rules-text generator and stored format 3 are implemented in E2; the database table for content-addressed ruleset documents is added in E4, when the first match can use a v3 ruleset.
- **Context:** `prototype-1` and `prototype-2` are Java catalogs (about thirty definitions). The approved expansion has about 420 definitions (180 characters, 72 magic, 36 events, synergies and chains). As Java code they would be hard to review, and every match would copy tens of kilobytes of ruleset into its snapshot.

## Decision

1. **Expansion content is data.** Rulesets of resolution contract v3 are written as versioned JSON documents. A loader outside the pure domain (the domain imports only `java.*` and its own packages) turns them into immutable definition types of `com.arcclash.backend.game`. The Java catalogs of `prototype-1` and `prototype-2` stay as they are.
2. **A pure validator** rejects invalid content with clear messages before a match can see it:
   - ids, references and uniqueness;
   - stat ranges and totals, one faction per character;
   - the two-component limit for abilities (Q-20);
   - checkpoint and phase consistency;
   - conditions that would read the opponent's private data or a random outcome;
   - parameter ranges (for example the approved multipliers ×0.5, ×1.5, ×2).
3. **Rules text is generated** from the definitions, so text and behaviour cannot disagree.
4. **Content is identified by a hash:** a canonical serialization of a ruleset document gives a SHA-256 content hash. In E4 a published ruleset is stored once, keyed by this hash; a match records version and hash, and a format-3 deck snapshot holds card ids plus the ruleset hash. Old matches keep their inline snapshots.
5. **Stored format version 3** for rulesets, decks and resolutions of contract v3 (ADR-0004 rules): versions 1, 2 and 3 readable; unknown versions rejected; committed fixtures never edited; a later change of meaning becomes version 4.
6. **No new dependency:** Jackson (already present) parses the JSON; the validator is hand-written.

## Consequences

- Content reviews are diffs of data files; a content wave can be validated and simulated without code changes.
- "Never change a published ruleset" becomes structural: a changed document has a different hash.

## Implementation (E2)

- **Format:** `content.data.ContentDocuments` reads and writes the JSON content format (`contentFormat` 1), described for authors in `docs/content-format.md`. Reading is strict: unknown fields, duplicate keys, fractions, wrong types and unknown kinds are errors with the JSON path; condition names that would read the opponent's unrevealed roster, draft, magic selection or deck, or a random outcome, are refused with that reason. The model itself cannot express such conditions (`ConditionInput` has no input for them).
- **Canonical form and hash:** `ContentDocuments.write` gives one compact document per ruleset (fixed field order, defaults written out, absent optional values left out, sets sorted); `ContentDocuments.hash` is the lower-case hex SHA-256 of its UTF-8 bytes. Documents that mean the same have the same hash.
- **Validator:** `game.v3.content.ContentValidator` (pure) returns a `ValidationReport` of `ValidationProblem`s (severity, stable code, path, message) and the list of unsuppressible sources; `validateDeck` checks decks (specification 4.2) and warns about rarely usable faction magic with the chance of specification 8.3. The validator is complete with respect to the engine: content it accepts resolves, and every content error the engine would raise is reported by it first (`ContentValidatorTest`). Synergy structure (tiers, the partner graph, pairs and chains) is validated with the synergy engine in E3. *(E3, 2026-12-07: a synergy entry may carry an optional `synergy` structure; absent, the canonical document and hash are unchanged. `validate` checks development content, `validateComplete` a complete expansion against the approved map; ADR-0008, `docs/content-format.md`.)*
- **Rules text:** `game.v3.content.RulesText` generates the text of cards, abilities, events and synergies from their structure.
- **Stored format 3:** `match.snapshot.ContractV3Codec` writes and reads the ruleset document (contract, version, content hash checked on reading, canonical content), the deck document (card ids, ruleset version and hash) and the resolution document (complete log with every random draw, ledger with provenance). `GameSnapshotCodec` keeps versions 1 and 2; each codec refuses the other's versions. Fixtures `ruleset-v3.json`, `deck-v3.json` and `resolution-v3.json` are committed and never edited.
- **Test content:** `src/test/resources/content/synthetic-v3.json` is synthetic test content (not game content) that uses every effect, condition, scale, scope and checkpoint; its hash and its generated rules text are pinned by tests. Real content arrives only with an approved content wave (E5).
- **Not in E2:** the start-up loader of a playable ruleset and the ruleset-document table (E4).
