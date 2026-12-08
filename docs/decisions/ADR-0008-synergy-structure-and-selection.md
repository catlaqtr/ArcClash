# ADR-0008: Synergy structure as data, selected before contract-v3 resolution

- **Status:** Accepted for E3 (2026-12-07; implements the approved expansion rules of specification sections 9 and 10, decisions Q-4, Q-7, Q-8 and Q-9, with no product decision of its own). No playable ruleset uses it until the owner approves `expansion-1` content.
- **Context:** The expansion has three kinds of synergy:
  - faction tiers I–III;
  - 24 cross-faction partnerships, each needing two fighters of both factions;
  - battle order: 12 same-faction pairs, 48 directed cross-faction pairs and 24 authored chains, where a chain replaces its pair.

  E2 made every synergy an ordinary contract-v3 source: `DuelEngineV3` resolves whatever synergy sources it is given, with conditions, suppression, amplification and interception. It did not decide *which* synergies apply. That decision needs each synergy's structure (faction, tier, partner, order). The structure must be checkable against the approved partnership map and must not leak an opponent's roster.

## Decision

1. **Structure is data on the synergy entry.** A synergy may carry one optional `synergy` object:
   - `FACTION_TIER` (faction, tier `I`/`II`/`III`);
   - `PARTNERSHIP` (two factions, the beneficiary);
   - `PAIR` (from, to);
   - `CHAIN` (three factions in order).

   `ContentRuleset.synergyShapes` maps synergy ids to their `SynergyShape`. Absent shapes change neither the canonical document nor the content hash, so E2 documents and the committed format-3 fixture still read unchanged.
2. **Tier thresholds are rules, not content.** Content names the tier. The counts (exactly 2; 3–4; 5) are constants of `SynergyShape.Tier`, so content cannot misstate them.
3. **One source per partnership side.** A partnership is two synergy sources: same two factions, each naming the faction it benefits. Each side keeps its own effects, name and log provenance. Only the committed fighter of a participating faction gets its side, and only its own side: the selection looks up the side whose beneficiary is the fighter's faction, so a missing side is never replaced by the other one.

   A complete expansion therefore has **144 logical synergies in 168 source definitions**:

   | Synergy | Logical | Sources |
   |---|---|---|
   | Faction tiers (12 × I, II, III) | 36 | 36 |
   | Cross-faction partnerships | 24 | 48 (two sides each) |
   | Same-faction pairs | 12 | 12 |
   | Directed cross-faction pairs | 48 | 48 |
   | Chains | 24 | 24 |
   | **Total** | **144** | **168** |
4. **Selection is a pure pre-pass to resolution.** `SynergyEngine.select` reads one side's own data:
   - its drafted roster (consumed fighters included);
   - its own history of the current set;
   - the committed fighter's faction.

   It returns a `SynergySelection` with provenance: at most one tier, at most one partnership side, and at most one battle-order synergy, where a matching chain replaces its pair. `SynergyEngine.withSynergies` puts those sources into the `SideSetup`; `DuelEngineV3` is unchanged. The synergy package computes nothing of a duel, so suppression, amplification, protection and the log work for synergies exactly as for any other source.
5. **The approved map is a checked constant.** `PartnershipMap.EXPANSION_1` holds the 24 partnerships of specification 9.3 and verifies four reciprocal partners per faction.
6. **Two validation modes.**
   - `ContentValidator.validate`: development content. Structural errors (unknown faction, wrong kind for the shape, two synergies in one place) are errors. Gaps, unapproved partnerships or pairs, and unstructured synergies are warnings.
   - `validateComplete(ruleset, map)`: a complete expansion. All 12 factions with 3 tiers each, the 24 approved partnerships with both sides, 12 + 48 pairs, 24 chains, and no unstructured synergy.

   Both add authoring warnings for chains that repeat their pair or are not nominally stronger than it. Those warnings are heuristics; they are never balance evidence.
7. **Information boundary.** Selection and the owner-only `SynergyPreview` take one side's own data only: no method takes a `DuelSetupV3` or a second side. The duel log names an applied or suppressed synergy and nothing about the roster behind it.

## Consequences

- Synergy content is authored, validated, hashed and stored like every other v3 source; format 3 needs no new version.
- A wrong or incomplete map is caught before play, not discovered in a match.
- The selection is deterministic and independent of catalog order. It is tested exhaustively over every legal five-fighter faction composition (4,368) and every sequence of up to three factions.
- Views do not show previews yet. `SynergyPreview` is the domain part of the successor of `yourSynergies`; E4 exposes it when v3 matches exist.

## Implementation (E3)

- **Model:** `game.v3.model.SynergyShape` (sealed: `FactionTier`, `Partnership`, `Pair`, `Chain`) and `PartnershipMap`.
- **Synergy rules:** `game.v3.synergy`:
  - `ShapedSynergy`, `SynergyCatalog` (lookups by place; two synergies in one place are refused);
  - `SynergySelection`, `SynergyEngine`, `SynergyPreview`.
- **Format:** `content.data.ContentDocuments` reads and writes the optional `synergy` object with strict paths.
- **Rules text:** `RulesText.of(synergy, shape)` adds when the synergy applies.
- **Validation:** `ContentValidator` (codes in `docs/content-format.md`).
- **Publication gate (E4 onwards):** nothing loads a playable contract-v3 ruleset yet. The loader that does must refuse an `expansion-1` ruleset unless `validateComplete(ruleset, PartnershipMap.EXPANSION_1)` reports no errors, so incomplete or unstructured development content cannot be published as the expansion. Development rulesets (spec 13.5) are checked with `validate` and stay marked as development content. Synthetic content lives in test scope only.
- **Not in E3:** match orchestration, views and the API (E4 onwards). `prototype-1` and `prototype-2` keep their contract-v2 synergy rules (`game.synergy`), unchanged.
