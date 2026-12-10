# ADR-0009: Ruleset document storage, development content and contract-v3 matches

- **Status:** Accepted (E4, 2026-12-08)
- **Context:** ADR-0004 (versioned rulesets), ADR-0006 (content as data, content hash), ADR-0007
  (resolution contract v3), ADR-0008 (synergy selection); expansion specification 13.3, 13.5 and
  TD-3/TD-10; roadmap E4.

## Context

Contract-v2 matches carry their ruleset and decks inline as snapshots (formats 1 and 2). Contract-v3
rulesets are whole content documents of tens of kilobytes. Copying one into every match is
wasteful, and nothing stops two different documents from claiming the same version. E4 also needs a
way to play and test incomplete content waves locally without ever publishing them, and a stateless
Duel Lab on the real engine.

## Decision

1. **Content-addressed, immutable ruleset documents.** Migration V7 adds `ruleset_documents`,
   keyed by the SHA-256 content hash of the canonical document (ADR-0006).
   - A row is written once (`INSERT … ON CONFLICT DO NOTHING`) and a trigger refuses every
     `UPDATE` and `DELETE`.
   - A published version has exactly one content (partial unique index). Publishing different
     content under a version that already exists is refused (`RulesetRejectedException`), never
     overwritten.
   - `RulesetPublication` guards every store. A published document must have an `expansion-*`
     version and pass `ContentValidator.validateComplete` against the approved partnership map. A
     development document must have a `dev-*` version and pass `ContentValidator.validate`.
   - Development rulesets are exactly the versions named `dev-*` (check constraint). A published
     version can never be `dev-*`, and a `dev-*` document can never be stored as published, so
     synthetic content cannot be published by accident.
   - Every load verifies the stored hash, the format version (3), the ruleset version and the
     document's own validity (`ContentValidator`); a mismatch is `MatchDataCorruptionException`.
     Verified documents are cached by hash, which is safe because they never change.
2. **Contract-v3 matches pin by hash.** `matches.ruleset_hash` references the document; the widened
   `chk_matches_active_state` requires exactly one of the inline snapshot (formats 1 and 2) or the
   hash (format 3). Each side's deck is stored as a format-3 deck snapshot that repeats the ruleset
   version and hash and is checked against them on load. Existing matches, formats 1 and 2, their
   fixtures and the V2 code path are unchanged.
3. **Development content is local only.**
   - Packs live in `backend/src/main/resources/content/development/<dev-id>/` (`ruleset.json` and
     `pack.json` with a label, description and ready-made deck).
   - They load only when `arcclash.development-content.enabled=true`. The default is `false`, and
     the `production` profile refuses to start with it switched on.
   - Packs must pass `ContentValidator.validate` (structurally valid; incomplete waves allowed, with
     warnings counted).
   - `compose.yaml` switches it on for the local Docker stack only.
   - Development matches set `matches.development`, which must be pinned by hash. Every view
     carries `development`, and the UI marks them.
   - All statistics read `statistics_matches`, which excludes legacy and development matches.
   - A running development match continues after a restart even with development content switched
     off, because its ruleset document is in the database; no new development match can be
     created. Under the `production` profile every stored development match is refused with 404
     `development-content-unavailable` (E4 review): a production environment never serves
     development content, even when a database copied from a local or staging environment contains
     some.
   - Loading a v3 match verifies its ruleset document (hash, version and `ContentValidator.validate`)
     and both decks (`ContentValidator.validateDeck`) against the pinned ruleset; a failure is
     `MatchDataCorruptionException` (500), never a partial game.
4. **One orchestration, two engines.** `ExpansionMatchFlow` follows the v2 state machine at its
   existing seams (`MatchProgression`, `MatchCommandService`) and resolves with `DuelEngineV3` and
   `SynergyEngine`. Each side's synergies come from that side's own roster and set history only.
   - The CPU (`dev-basic-v3`, development only) commits before the human and sees only its own
     rows and public data (ADR-0003). Its decisions, like the v2 CPU's, are made only in `CpuTurns`.
   - Random outcomes are drawn once inside the locked transaction and stored in the resolution, so
     replays and retries never reroll.
   - Prototype matches keep `DuelEngine` and contract v2.
5. **Submission-time magic refusals** (specification 9.3). A commitment is refused with 422 and
   consumes nothing if:
   - the magic's faction requirement is not met (`magic-faction-mismatch`); or
   - the public event would certainly suppress the card (`magic-suppressed-by-event`), as decided
     by `MagicSuppressionCheck`, which honours immunity and the unsuppressible bypass.
   - Suppression that only arises during resolution (for example from the opponent's ability)
     still consumes the card (`SUPPRESSED_MAGIC_CONSUMED`).
   - The view's `magicChecks` lists the server's own verdict per fighter and stance, so the client
     never re-implements the rules.
6. **The Duel Lab is stateless.** `POST /api/practice/duel-lab` builds one duel from the request
   (development rulesets only) and runs the real `SynergyEngine` and `DuelEngineV3` with
   `SeededRandomSource(seed)`. It validates exactly as real play does and touches no repository.

## Consequences

- A ruleset document can never be changed or removed in place. A correction is a new version, or
  for development a new hash.
- Expansion-1 is not playable yet: only development packs reach the v3 path, and new standard
  matches still pin `prototype-2` (`StarterContent.FOR_NEW_MATCHES`).
- Code from before V7 cannot load v3 matches. Rolling back leaves them unreadable until the new
  version returns; prototype matches are unaffected. V7 has no down migration, by design: undoing
  it would delete v3 matches and their documents. The limits and the verified rollback behaviour
  are in `docs/upgrades/V7-ruleset-documents.md`.
- E5 waves can be tried locally as `dev-*` packs, without publishing, until the owner approves a
  published version.
