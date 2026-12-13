# ADR-0010: Advanced CPU ladder (contract v3)

- **Status:** Accepted (owner, 2026-12-13; implemented 2026-12-12 on `feature/e7-advanced-cpu`, refined 2026-12-13). All 30 `cpu2` strategies and the 24 CPU decks are approved for development matches (specification 0.1 E7-A1 to E7-A5). Implements ADR-0005 for contract-v3 matches; nothing changes for `prototype-1`, `prototype-2` or matches pinned to `dev-basic-v3`.
- **Context:** Expansion specification 12 asks for five difficulties and six personalities that differ only in their reasoning, never in information, resources or rules. It also asks for 24 prebuilt CPU decks and reproducible decisions within latency budgets. The decisions must be pinned by matches, so a stored match keeps its CPU behaviour when strategies improve. Until E7, contract-v3 development matches used `dev-basic-v3`, a random development CPU with the pack's ready deck.

## Decision

1. **A strategy generation, pinned per match.**
   - Every ladder strategy has the id `cpu2-<difficulty>-<personality>`, 30 in all, stored in `match_participants.strategy_id`.
   - `cpu2` is the generation. A change of behaviour is a new generation (`cpu3-…`), never an edit, because a golden file pins every `cpu2` decision (`golden/cpu2-dev-e5-wave4-decisions.txt`).
   - One exception before E7 was merged: the owner's refinement round (2026-12-13) refined Expert. Only the `cpu2-expert-*` golden lines were re-recorded, once; the other 24 strategies' lines are byte-identical (E7-D13). The one unfinished local development test match with an Expert strategy keeps its committed decisions (E7-A3).
   - **Versioning policy (owner, 2026-12-13):** all 30 `cpu2` strategies are frozen from E7's approval. A later behavioural change, in any milestone, is a new strategy version that new matches choose; a pinned strategy is never changed silently.
   - `weighted-v1` (prototype matches) and `dev-basic-v3` (development matches without a CPU choice) are unchanged and still served.
2. **Pure domain, typed views.**
   - The ladder lives in `game.v3.cpu.ladder`, without Spring, JPA, web, clock or system properties.
   - It sees the match only through views: `CpuDraftView`, `CpuMagicView`, `CpuEventView`, `CpuDuelView`, `CpuSetState` and `RevealedDuel`, plus `PublicKnowledge` (the pinned ruleset and its synergy catalog).
   - Their record components are whitelisted by a test. None can hold an opponent's deck, offers, picks, roster, magic selection or pending submission.
   - `CpuTurns` is the only main-code class that constructs the views. It builds them from the CPU's own rows, the public event and offers, the score and the opponent's resolved duels (submitted and final stance, magic, result).
3. **Reasoning, not information.** Every difficulty receives identical views.
   - Normal, Hard and Expert evaluate their options with the real `DuelEngineV3` and `SynergyEngine` against modelled opponents.
   - The opponent model is built from the public collection, weighted by revealed factions and partnerships, with stance tendencies from revealed duels.
   - Expert's sampled hidden worlds come from the same public model. Nothing reads the opponent's private rows; tests check this by reflection, by source scan and behaviourally (two matches that differ only in the human's private data give identical decisions).
4. **Determinism and budgets.**
   - All randomness comes from the injected `RandomSource`. Hypothetical duels use `SeededRandomSource` streams seeded from the CPU's own draws, never from the match's future draws.
   - Each decision draws its evaluation seeds once (common random numbers).
   - Budgets are fixed counts (`Budget.STANDARD`), never wall-clock time or threads, so with a controlled, seeded `RandomSource` (tests, simulations) a seed reproduces every decision on any machine. Production matches draw from the server's secure random source and are not replayable from a seed; their decisions are stored with the match. When a count is reached, the remaining candidates keep their heuristic order.
5. **Commitment timing is unchanged.** The CPU commits its secret choice when the duel opens (`ExpansionMatchFlow.startDuel`), before the human can submit, and decides inside the command transaction after the match row is locked.
6. **CPU decks are pack data.**
   - The 24 decks (one per approved partnership) are `cpu-decks.json` beside the ruleset of `dev-e5-wave4`. The ruleset hash `fd2e747e0752` is unchanged.
   - On loading, each deck is validated with the player deck rules (`ContentValidator.validateDeck`), against the partnership map and the chain it names.
   - The chosen deck is pinned as the CPU's deck snapshot (`match_participants.deck_snapshot`, plus `cpu_deck_id`). Editing a deck file never changes an existing match.
7. **Opponent configuration in the match.**
   - Migration V8 adds `cpu_deck_id`, `cpu_deck_randomized` and `cpu_personality_randomized` to `match_participants` (additive; older rows stay `NULL`/`false`).
   - Random choices are drawn from the injected `RandomSource` at creation, pinned, and replayed by the idempotency key; a different `cpu` body with the same key is refused.
   - Views show the difficulty, plus the personality and deck that the player chose. A randomly drawn personality or deck stays hidden until the match is complete, because the deck name would narrow the CPU's private deck list.

## Consequences

- Old matches keep their behaviour: prototype matches keep `weighted-v1`, development matches without a choice keep `dev-basic-v3`, and the `cpu2` golden file catches any change to the ladder.
- The CPU decks and the ladder are development content: they load only with development content enabled and are offered only for packs that contain CPU decks. `prototype-2` stays the default, and `expansion-1` is not published.
- Difficulty is measured, not asserted. `CpuLadderSimulation` and the latency benchmarks are opt-in and reproducible; their results are in `docs/expansion/cpu/`.
