# ADR-0007: Resolution contract v3

- **Status:** Accepted (expansion decisions Q-10 to Q-13, Q-20, Q-24, Q-25 and TD-4, 2026-12-06); the engine is implemented in E2. No playable ruleset uses it until the owner approves `expansion-1` content.
- **Context:** Contract v2 (master design section 5.5, `DuelEngine`) orders effects of one phase by source type and then by controller, player one first. With cross-fighter transformations (steal, equalize), multiplication, suppression, amplification and redirection, ordering by seat would let the seat decide outcomes (expansion conflict C-11). The approved expansion also needs condition trees, checkpoints, protection charges, recorded random outcomes and a richer log.

## Decision

1. **Every ruleset declares a resolution contract.** `prototype-1` and `prototype-2` resolve under v2 with the unchanged `DuelEngine`; v3 is a separate engine chosen by the ruleset. Golden files pin both prototypes (`prototype-1` since Phase 2; `prototype-2` captured from the v2 implementation before any v3 work, never regenerated).
2. **Phases R0–R10 with checkpoints** (expansion specification 7.2): reveal and collection (with the Q-25 check at submission); source control (suppression); amplification; reveal clauses (protection, redirection and stance lock set up); additive stat changes summed and floored once; single-fighter transformations (swap, convert, multiply), then cross-fighter transformations (steal, equalize); after-stats clauses; stances and stance locks; after-stances clauses; counter rules; direct power; comparison. Conditions are evaluated at the checkpoint their clause declares (reveal, after stats, after stances).
3. **Order without a player-one advantage:** effects on one fighter resolve in the order neutral sources, the fighter's own controller, the opposing controller; then source type, source id and printed order. Effects that move values between fighters (steal, equalize) are computed from the values before the step and applied simultaneously.
4. **Source control is simultaneous:** all suppressions are decided from the state before the suppression step, so mutual suppression cancels both; unsuppressible sources are declared explicitly; suppressed magic is still consumed; an event whose effects are suppressed is still the active event for conditions.
5. **Amplification is additive and non-recursive:** it affects only beneficial amounts of its controller's own sources and never another amplifier.
6. **Interception:** protection (with charges and kinds, consumed in application order) acts before redirection; an effect is redirected at most once, keeps its original provenance in the log, and can be blocked by the new target's protection; no extra resolution pass.
7. **Multiplication** only by ×0.5, ×1.5 or ×2, rounded down, at most once per fighter stat; the first in per-fighter order applies, later ones are logged as without effect.
8. **Random outcomes** are drawn only during resolution, after both commitments, through the injected `RandomSource`, and recorded in the resolution so a stored duel is never re-rolled.
9. **Every collected effect is accounted for in the log:** applied, negated, suppressed, redirected or without effect.
10. **Momentum and history** are conditions over the battle history of the current set; no effect persists between duels.

## Consequences

- Swapping the seats mirrors the outcome, except where the tie-priority marker legitimately decides a full tie; invariant tests assert this with equivalent random inputs.
- v2 stays the reference for existing matches and is never reinterpreted.

## Implementation (E2)

- **Contract selection:** `game.ruleset.ResolutionContract` (`V2`, `V3`); `Ruleset.contract()` is `V2` for `prototype-1` and `prototype-2`; a contract-v3 ruleset is a `game.v3.content.ContentRuleset`. `DuelEngine` and the v2 effect types are unchanged; `MatchDuelCoordinator` still resolves only v2.
- **Model (`game.v3.model`):** `SourceDefinition` (id, name, kind, optional faction, category, tags, `unsuppressible`, clauses); `Clause` (checkpoint, condition, effects); the sealed `Condition` (`ALL_OF`, `ANY_OF`, `NOT` and 27 leaves, each declaring its `ConditionInput`s and earliest checkpoint) and `EffectSpec` (19 kinds, each with its phase and interceptable family `InterceptKind`); `Amount` (base + per unit × a bounded count); `Target`.
- **Engine (`game.v3.engine`):** `DuelEngineV3.resolve(DuelSetupV3, RandomSource)` returns a `ResolutionV3`: winner, tie-break, both `FighterResultV3`, the ordered `StepV3` log and the `EffectRecord` ledger (outcome `APPLIED`, `NEGATED`, `BLOCKED_BY_LOCK`, `REDIRECTED` or `WITHOUT_EFFECT`, with the redirection provenance). Every random draw is a `StepV3.RandomOutcome` (stage, side, bound, value).
- **Order details decided in E2:** within one fighter's effects, after group, source kind, source id, clause and printed order, an original comes before a redirected effect, so that two players using the same card never depend on the seat. Event clauses are evaluated fighter by fighter (player one's fighter, then player two's), and a random choice of an event is drawn separately for each fighter. Only the order of draws follows the seats; swapping the seats with the same draws reordered accordingly mirrors the outcome (`DuelEngineV3InvariantTest`).
- **Duel-wide event rules:** a counter-cycle reversal applies when its clause holds; the validator requires its condition to read only the event and the duel number, so it is the same for both fighters.
- **Q-25:** `MagicSuppressionCheck.certainlySuppressed(event, magic, fighter, stance)` decides only from the public event and the player's own submission; any condition on the opponent, the score, the history or the roster makes it uncertain; an unsuppressible card is never refused.
- **Not in E2:** which synergies apply to a duel (tiers, cross-faction synergies, pairs and chains) is decided by the synergy engine of E3; `DuelSetupV3` takes the synergy sources as given. The submission-time rule violations (`MAGIC_FACTION_MISMATCH`, `MAGIC_SUPPRESSED_BY_EVENT`) are wired into match commands in E4; until then the engine treats a faction mismatch as a programming error.
