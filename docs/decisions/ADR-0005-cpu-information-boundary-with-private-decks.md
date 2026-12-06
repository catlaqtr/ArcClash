# ADR-0005: CPU information boundary with private decks

- **Status:** Accepted (owner decisions Q-5 and Q-19, 2026-12-06); to be implemented in expansion milestone E7. Extends ADR-0003; nothing changes for `prototype-1` and `prototype-2` matches.
- **Context:** Today both decks of a match are the same public starter deck, so knowing the opponent's deck reveals nothing. With custom decks (deck builder, E6) and prebuilt CPU decks (24, one per partnership), a deck list becomes private information. ADR-0003 already forbids the CPU from reading the opponent's draft, roster, unrevealed submissions and magic selection; it did not need to say anything about decks.

## Decision

1. **A player's deck list is private.** The CPU never reads the opponent's deck, draft offers, picks, roster, magic selection or pending submission. It may read only:
   - its own rows;
   - public information (the pinned ruleset, the score, the event and event offers);
   - revealed information (fighters, final stances, magic and resolutions of resolved duels, and synergies or abilities revealed by them).
2. **Decision contexts are still built only in `CpuTurns`**, from those sources; the context types carry no field that could hold a private opponent value. A test feeds two matches that differ only in the opponent's private data and asserts identical CPU contexts.
3. **CPU strategies are versioned and pinned** by the match (as `weighted-v1` is today), so an old match keeps its CPU behaviour when strategies improve.
4. **Prebuilt CPU decks follow the same deck rules as players** (21 + 8, no duplicates, any factions) and are validated by the same validator.
5. **Revealed synergies are public evidence:** a synergy or ability that applied in a resolved duel reveals the condition it met (expansion specification 9, Q-4), never the cards behind it; the CPU may use exactly that and nothing more.

## Consequences

- Difficulty comes from better reasoning over the same information, never from hidden data.
- Reviews of E7 include the hidden-information checklist of expansion specification 16.3.
