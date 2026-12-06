# ADR-0007: Resolution contract v3

- **Status:** Accepted (expansion decisions Q-10 to Q-13, Q-20, Q-24, Q-25 and TD-4, 2026-12-06); the engine is implemented in E2. No playable ruleset uses it until the owner approves `expansion-1` content.
- **Context:** Contract v2 (master design section 5.5, `DuelEngine`) orders effects of one phase by source type and then by controller, player one first. With cross-fighter transformations (steal, equalize), multiplication, suppression, amplification and redirection, ordering by seat would let the seat decide outcomes (expansion conflict C-11). The approved expansion also needs condition trees, checkpoints, protection charges, recorded random outcomes and a richer log.

## Decision

1. **Every ruleset declares a resolution contract.** `prototype-1` and `prototype-2` resolve under v2 with the unchanged `DuelEngine`; v3 is a separate engine chosen by the ruleset. Golden files pin both prototypes (`prototype-1` since Phase 2; `prototype-2` captured from the v2 implementation before any v3 work, never regenerated).
2. **Phases R0–R10 with checkpoints** (expansion specification 7.2): collection and Q-25 checks; source control (suppression); amplification; additive stat changes summed and floored once; multiplication; cross-fighter transformations; swaps; stances and stance locks; counter rules; direct power; comparison. Conditions are evaluated at the checkpoint their clause declares (reveal, after stats, after stances).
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
