# ADR-0003: CPU information boundary

- **Status:** Accepted (owner decision 2026-11-28; implemented in Phase 2)
- **Context:** The PvE opponent must play legally and never use the human's hidden information
  (design section 12.4). The behaviour should be simple now, with room for difficulty levels
  later.

## Decision

- **Pure strategy interface.** `game.cpu.CpuStrategy` is pure and framework-free, with four
  decisions: draft pick, magic selection, event choice and duel commitment. `WeightedCpuStrategy`
  ("weighted-v1") scores options with rule-based heuristics and samples with softmax weights from
  the injected `RandomSource`. Its weights are PROVISIONAL.
- **Contexts with no room for hidden data.** The strategy only receives context records that
  carry the CPU's own private state and public information:
  - offered and active events;
  - the score;
  - the opponent's **revealed** fighters, stances and magic from resolved duels;
  - the publicly known deck list.

  The records have no field for the human's draft offers, picks, unplayed roster, magic selection
  or pending submission.
- **One context builder.** `match.service.CpuTurns` is the only code that builds these contexts
  from persisted rows, and it reads only the rows listed above.
- **The CPU commits first.** Its duel choice is stored as soon as the duel's event is public,
  before the human can submit, so the human's choice for that duel does not exist yet.
- **Tests:**
  - CPU decisions are identical for two match states that differ only in the human's hidden data,
    and a CPU that reads the hidden roster fails that test;
  - every CPU decision is legal across thousands of random contexts;
  - `DomainPurityTest` keeps the strategy free of framework and persistence imports.

## Consequences

- New difficulty levels are new `CpuStrategy` implementations recorded on the CPU participant
  (`cpu_strategy`).
- If custom decks become private, the "publicly known deck list" input must be revisited; in
  Phase 2 both players use the public starter deck.
