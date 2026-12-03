# ADR-0004: Versioned rulesets and snapshot format version 2

- **Status:** Accepted (owner decisions D10 and D11, 2026-12-02; implemented in Phase 3)
- **Context:** Phase 3 adds new kinds of game content:
  - character abilities (infrastructure only), faction and battle-order synergies;
  - stat swaps, stance changes, counter cancellation and protection;
  - an event that swaps stats.

  Matches pin their ruleset and decks as JSONB snapshots and store an immutable resolution
  document for every duel (ADR-0001). Running Phase 2 matches must keep their exact behaviour, and
  their stored results must never be recalculated under newer rules.

## Decision

1. **Rulesets are versioned content.**
   - `prototype-1`: Phase 2 content. Four events, no synergies, the original starter deck.
   - `prototype-2`: Phase 3 content.
     - the approved faction and battle-order synergies;
     - the four events plus Chaotic Battlefield;
     - the revised starter deck with Mirror Curse and Spell Shield;
     - the phased resolution semantics.
   - Decks and event pools list their ids explicitly, so the catalogs can grow without changing an
     existing ruleset.
2. **One switch for new matches.** `StarterContent.FOR_NEW_MATCHES` is `PROTOTYPE_2`. It is
   exposed as the `newMatchContent` bean, so tests can create prototype-1 matches. There is no
   property, endpoint or runtime feature flag. Changing it affects only matches created
   afterwards.
3. **Snapshot format version 2.**
   - **Contents:** decks with abilities or new effect kinds, rulesets with synergies or swap
     events, and resolutions with the Phase 3 steps and `counterBonusCancelled`
     (`SnapshotDocuments`).
   - **The match's pinned ruleset decides the version of all its documents** (its ruleset
     snapshot, both deck snapshots, every resolution), as approved in D10.
     - **prototype-1 → version 1**, byte-identical to Phase 2 output.
     - **prototype-2 → version 2**, even for a document whose content version 1 could express.
     - The mapping lives in `GameSnapshotCodec.formatVersionFor`. A new ruleset must be assigned a
       version there before matches can pin it.
     - Content a match's version cannot store (Phase 3 effects in a prototype-1 match) is refused
       as a programming error, never silently written in another version.
     - (An earlier draft chose the version per document by its content. The Phase 3 review
       replaced that with this ruleset-keyed policy, so the stored format can never depend on which
       effects a duel happened to use.)
   - **Random outcomes** (random stance changes) are persisted in the resolution's
     `STANCE_CHANGED` step (`to`, `random: true`).
   - **No migration:** everything lives in the existing JSONB columns.
4. **Readers.**
   - Versions 1 and 2 are read forever.
   - A version-1 document carrying version-2 content is corrupt.
   - An unknown version is rejected as unreadable (500 `internal-error`, logged) and is never
     guessed at.
   - Committed fixtures of both versions must keep decoding (`src/test/resources/snapshots`).
5. **Historical behaviour is pinned by golden tests** (`src/test/resources/golden`, never
   regenerated):
   - 500 seeded prototype-1 resolution documents from before Phase 3 are reproduced byte for
     byte;
   - 300 seeded `weighted-v1` CPU decision sets are reproduced exactly.

## Consequences

- Prototype-1 matches keep their cards, events, CPU behaviour, rules and stored format across
  upgrades. A restart test proves this: a prototype-1 match continues after the default changed.
- **Rollback limitation.** Code from before Phase 3 reads only version 1.
  - Rolled back to that code, prototype-2 matches cannot be loaded: their requests fail with 500
    `internal-error` until the new version is deployed again. Nothing is modified or lost,
    because the old code fails while loading the match, before any write.
  - Prototype-1 matches keep working after a rollback, and new matches created by the old code are
    prototype-1.
  - Mixed-version deployments behave the same way per request, so all instances must be upgraded
    together. Today there is a single instance.
- Future rule changes need a new ruleset version, never an edit of a published one. A new stored
  meaning needs a new format version with a reader for every older version.
