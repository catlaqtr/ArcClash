# ArcClash Expansion — Decision Review

**For:** the owner's explicit review before the specification is finalized
**Date:** 2026-12-06
**Refers to:** `docs/expansion/specification.md` v0.1 and `docs/plans/expansion-roadmap.md` v0.1
**Status:** review material. Nothing is implemented. Preliminary owner positions of 2026-12-06 are
recorded; the specification becomes v1.0 only when the owner finalizes it.

Every question says whether it needs a **product decision** (the owner decides) or is
**engineering** (Claude decides, reports, and the owner can still overrule). Product questions
marked *low stakes* are rules details with a safe default; they can be approved together in one
step.

---

## Part 1 — The 26 questions

### Q-1 · Counter-cycle reversal by battlefield events

- **Decision:** may an event reverse the LOCKED counter cycle for its own duel?
- **Why it matters:** the cycle is the core of stance prediction; it is LOCKED in the master design
  and in `CLAUDE.md`.
- **Alternatives:** (a) never; (b) events only, for their own duel; (c) magic and abilities as well.
- **Recommendation:** (b). One or more reversals mean "reversed" (no double reversal back); event
  suppression with duel-wide reach removes the reversal.
- **Gameplay:** the event is public before commitment, so reversal is a known twist that rewards
  adapting, not a gamble. Counter-based abilities follow the active cycle. The duel screen must show
  the reversed cycle unmistakably.
- **Technical:** one effect kind; the counter-rule phase reads the duel's active cycle; tests for all
  nine stance pairs under both cycles; master 4.2 and `CLAUDE.md` rule 5 amended.
- **Type:** product. **Owner (preliminary): approved** — temporary reversal through specific events,
  the default cycle preserved.

### Q-2 · One faction per character

- **Decision:** does every character belong to exactly one faction?
- **Why it matters:** 12 × 15 = 180, faction magic, tier counts and battle-order matching all assume
  it.
- **Alternatives:** (a) exactly one; (b) some dual-faction characters; (c) one faction plus
  non-faction traits used only by specific effects (possible later).
- **Recommendation:** (a).
- **Gameplay:** clear counting; at most one battle-order pair and one chain can match a duel.
- **Technical:** the validator enforces it for new rulesets; the engine keeps its set type so old
  rulesets are unchanged.
- **Type:** product. **Owner (preliminary): approved** (general direction).

### Q-3 · Abilities act only when their fighter is committed

- **Decision:** does an ability work only in the duel its own fighter plays?
- **Why it matters:** roster-wide abilities would act from hidden, unplayed fighters (leaking them)
  and would duplicate roster synergies.
- **Alternatives:** (a) only when committed; (b) some "aura" abilities active while drafted;
  (c) also after the fighter is consumed.
- **Recommendation:** (a).
- **Gameplay:** every ability is a one-duel event the player times; roster-wide play belongs to
  synergies.
- **Technical:** matches how the engine collects abilities today; no hidden state to protect.
- **Type:** product.

### Q-4 · Information revealed by applied synergies and abilities

- **Decision:** is it acceptable that an applied synergy or ability reveals the condition it met
  (for example "Ninja tier III: five Ninjas drafted")?
- **Why it matters:** the effect itself is visible, so its size already reveals the tier; hiding
  the name does not hide the information.
- **Alternatives:** (a) show the applied synergy or ability and its condition; (b) show only the
  amounts; (c) design synergies that reveal nothing (impossible while effects are visible).
- **Recommendation:** (a).
- **Gameplay:** inference from revealed effects becomes part of the skill.
- **Technical:** the shared log names sources, never cards; previews show only one's own synergies;
  hidden-information tests per view.
- **Type:** product. **Owner (preliminary): approved**, with the constraint that unrevealed character
  identities, unused magic and private deck information are never revealed.

### Q-5 · Private decks

- **Decision:** are deck lists private?
- **Why it matters:** with custom decks, the deck list is strategic information; today the CPU reads
  the shared starter deck.
- **Alternatives:** (a) private; (b) public (open decklists); (c) revealed after the match.
- **Recommendation:** (a).
- **Gameplay:** scouting comes only from revealed cards.
- **Technical:** the CPU's event choice stops reading the opponent's deck and estimates from the
  public collection and revealed cards; new ADR replacing that part of ADR-0003; the old strategy
  stays for old matches.
- **Type:** product. **Owner (preliminary): approved** — the CPU never inspects hidden deck
  contents.

### Q-6 · Magic selection when few cards fit the drafted roster

- **Decision:** may any two of the eight be selected, even unusable ones?
- **Why it matters:** faction magic can be dead for a roster; the game must never get stuck.
- **Alternatives:** (a) always any two, with warnings; (b) a deck rule of at least two universal
  cards; (c) fewer than two when fewer fit (contradicts "exactly two").
- **Recommendation:** (a), with (b) in reserve if playtests show frequent dead selections.
- **Gameplay:** no stuck state; dead cards are a deck-building cost made visible early.
- **Technical:** selection validation unchanged; compatibility checked at submission; warnings in
  the builder, the selection screen and the duel screen.
- **Type:** product. **Owner (preliminary): approved** — clear compatibility warnings; only matching
  fighters may use faction magic.

### Q-7 · Shared faction partnership map

- **Decision:** one map of four partners per faction for both cross-faction roster synergies and
  directed battle-order pairs; which pairs?
- **Why it matters:** it decides which faction combinations are rewarded and what players learn.
- **Alternatives:** (a) one shared map; (b) separate maps for roster and battle order; (c) a
  different set of pairs.
- **Recommendation:** (a), starting from the table in specification 9.3, provisional until
  `expansion-1` is published.
- **Gameplay:** one learnable map; 4 partners × 2 directions = the 48 directed pairs.
- **Technical:** the validator checks four partners per faction and the pair counts.
- **Type:** product. **Owner (preliminary): direction approved** (shared map, four partners,
  Ninja–Pirate and Knight–Mage kept). **Still open:** the other 22 pairs — needed before wave 2.

### Q-8 · Chain structure

- **Decision:** what shape do the 24 three-fighter chains take?
- **Why it matters:** chains are the strongest order reward; their shape decides deck variety.
- **Alternatives:** (a) any triples; (b) same-faction chains allowed; (c) three different factions
  along two partner pairs, each faction the middle of exactly two chains.
- **Recommendation:** (c).
- **Gameplay:** chains reward three-faction rosters played in order; every faction takes part
  equally.
- **Technical:** unique chains, so at most one can match; the deck builder lists them per deck.
- **Type:** product.

### Q-9 · Which score do score-based conditions read

- **Decision:** the current set's duel score, or the Championship set score?
- **Why it matters:** comeback abilities behave differently in Championship otherwise.
- **Alternatives:** (a) current set's duel score; (b) set score; (c) both, as separate conditions.
- **Recommendation:** (a); a set-score condition can be added later if a card needs it.
- **Gameplay:** every set plays the same in Quick Duel and Championship.
- **Technical:** the history resets per set; no cross-set state in conditions.
- **Type:** product, *low stakes*.

### Q-10 · Simultaneous suppression and its priority rules

- **Decision:** how suppressions interact.
- **Why it matters:** mutual suppression (a magic suppressing an ability that negates that magic)
  must have one clear outcome.
- **Alternatives:** (a) simultaneous; (b) a source-type priority (for example event, magic, ability,
  synergy); (c) repeated evaluation until nothing changes.
- **Recommendation:** (a), with these explicit priorities:
  1. intrinsic immunity beats suppression;
  2. suppression is decided before amplification and before any other effect;
  3. a suppressed source's own suppressions still apply — mutual suppression stops both;
  4. suppressed magic is consumed;
  5. protection (Spell Shield) does not stop suppression;
  6. an event-based condition stays true while the event's effects are suppressed.
- **Gameplay:** "both cards resolve at the same moment": easy to explain, no order surprises.
- **Technical:** one evaluation, no fixed point, no recursion.
- **Type:** product. **Owner (preliminary): direction approved**; this list is the explicit priority
  set for confirmation.

### Q-11 · Protection before redirection; one redirection per effect

- **Decision:** order of protection and redirection, and how often an effect may be redirected.
- **Why it matters:** redirection without limits can loop.
- **Alternatives:** (a) protection first, at most one redirection; (b) redirection first; (c)
  redirection chains.
- **Recommendation:** (a); a redirected effect counts as the redirector's, so the new target's
  protection can stop it.
- **Gameplay:** Spirit redirection is strong but answerable.
- **Technical:** finite charges, no loops.
- **Type:** product, *low stakes*. **Owner (preliminary): loop prevention approved.**

### Q-12 · Stat multiplication limits

- **Decision:** which factors, which rounding, how often.
- **Why it matters:** repeated multiplication explodes values.
- **Alternatives:** (a) no multiplication; (b) factors ½, 3⁄2 and 2, rounded down, once per fighter
  stat per duel; (c) free factors and stacking.
- **Recommendation:** (b).
- **Gameplay:** doubling stays a big moment, never a runaway.
- **Technical:** integer results; a second multiplication is logged as without effect.
- **Type:** product, *low stakes*. **Owner (preliminary): direction approved.**

### Q-13 · When a random event outcome is rolled

- **Decision:** at the event's announcement (known before commitment) or during resolution
  (a gamble)?
- **Why it matters:** announcement keeps the game about prediction; resolution adds risk.
- **Alternatives:** (a) announcement only; (b) resolution only; (c) declared per event.
- **Recommendation:** (c), preferring announcement; resolution-time randomness mainly for the
  high-risk events.
- **Gameplay:** players adapt to announced outcomes; high-risk events stay risky.
- **Technical:** announcement outcomes are stored with the active event and shown in both views;
  resolution outcomes are recorded in the duel log; neither is ever re-rolled.
- **Type:** product.

### Q-14 · One faction event per faction

- **Decision:** are the 12 faction events one per faction?
- **Why it matters:** fairness of the pool; the loser's choice of events.
- **Alternatives:** (a) one per faction; (b) uneven; (c) events naming several factions.
- **Recommendation:** (a); an event may also hinder another faction, as Knight's Kingdom does.
- **Gameplay:** no faction is favoured by the event pool.
- **Technical:** validator count.
- **Type:** product, *low stakes*.

### Q-15 · Rollout and incremental playtesting

- **Decision:** when new matches switch to `expansion-1`, and how incomplete content can be played.
- **Why it matters:** the owner wants to play every wave, while published rulesets must never
  change.
- **Alternatives:** (a) one switch at the end, nothing playable before; (b) publish each wave as a
  ruleset; (c) one switch at the end, plus a local development path.
- **Recommendation:** (c):
  - the backend offers *development rulesets* (the current wave's content) only when a local-only
    setting is on; Docker Compose turns it on locally; it is off everywhere else;
  - each wave comes with a prebuilt development deck, so waves are playable before the deck builder
    exists; after wave 1 the deck builder works with the development ruleset too;
  - the menu shows a "development content" choice and the match screens a badge;
  - every development match stores the exact content it used (by hash), so later edits never change
    it; development matches never count in any record;
  - the Duel Lab can use development rulesets as well.
- **Gameplay:** every wave playable locally against the CPU as soon as it passes its checks.
- **Technical:** content-addressed storage makes this safe; no effect on deployed environments.
- **Type:** product. **Owner (preliminary): approved**, including the local development path.

### Q-16 · Draft Arena format

- **Decision:** deck draft, run length, opponents, what happens afterwards.
- **Why it matters:** the mode does not exist yet; its format is a product choice.
- **Alternatives:** see specification 13.4.
- **Recommendation and owner position:**
  - 21 character picks of one from three, then 8 magic picks of one from three; no card offered
    twice in a run (21 × 3 = 63 of 180 characters);
  - **every Arena match is a Quick Duel** with the arena deck (normal draft of five, two magic per
    set);
  - runs end at 7 wins or 3 losses;
  - magic offers: universal magic always available; faction magic offered only for factions already
    drafted.
  - **Validity guarantee:** 8 picks × 3 offers = 24 offers at most, and 24 universal cards exist, so
    every offer can always be filled with three distinct cards even if no faction magic qualifies.
    Characters are drafted first, so the factions are known before magic. The result always has
    21 + 8 unique cards: always a valid deck.
- **Still open:** CPU difficulty (rising with wins, or chosen by the player); whether the arena deck
  may be copied into the deck builder afterwards.
- **Technical:** run state in new tables (additive migration); CPU arena drafting.
- **Type:** product. **Owner (preliminary): approved provisionally.**

### Q-17 · Practice: Duel Lab first

- **Decision:** what Practice contains first.
- **Alternatives:** (a) Duel Lab first, practice matches later if wanted; (b) practice matches
  first; (c) both at once.
- **Recommendation:** (a).
- **Gameplay:** any duel configurable and explained in the real engine; nothing recorded.
- **Technical:** stateless; no new tables.
- **Type:** product (scope). **Owner (preliminary): moving Practice earlier approved.**

### Q-18 · Decks in the browser until accounts

- **Decision:** where decks live before accounts exist.
- **Alternatives:** (a) the browser, with export and import; (b) a temporary server ownership model.
- **Recommendation:** (a).
- **Gameplay:** decks are per browser until accounts; export protects them.
- **Technical:** the server validates and pins decks at match creation; no throw-away ownership code.
- **Type:** product. **Owner (preliminary): approved.**

### Q-19 · The 24 CPU decks

- **Decision:** how the prebuilt CPU decks are organized.
- **Alternatives:** (a) one per partner pair; (b) two per faction; (c) free archetypes.
- **Recommendation:** (a): every faction appears in four decks and every partnership is shown off.
- **Technical:** decks are content, validated like player decks.
- **Type:** product, *low stakes*.

### Q-20 · At most two clauses per ability

- **Decision:** how complex an ability may be.
- **Alternatives:** (a) one clause; (b) at most two; (c) unlimited.
- **Recommendation:** (b): allows "effect plus drawback" or "base effect plus conditional bonus".
- **Gameplay:** readable cards; explainable duels.
- **Technical:** validator limit.
- **Type:** product.

### Q-21 · The 21 existing characters

- **Decision:** what is kept when they are rebalanced.
- **Alternatives:** (a) keep ids, names and factions; new stats and abilities only in
  `expansion-1`; (b) redesign them.
- **Recommendation:** (a).
- **Technical:** old matches keep the old definitions automatically (pinned).
- **Type:** product, *low stakes*.

### Q-22 · Dual Momentum and Winter's Grasp

- **Decision:** do the two retired `prototype-1` cards return?
- **Alternatives:** (a) stay retired, candidates for the 16 new universal cards; (b) return.
- **Recommendation:** (a).
- **Type:** product, *low stakes*.

### Q-23 · Tie-break

- **Decision:** keep "higher final SPD, then the alternating marker" for `expansion-1`?
- **Why it matters:** P7: under convergent play the marker decides many ties.
- **Alternatives:** (a) keep and measure again; (b) add a rule now.
- **Recommendation:** (a): more varied content should reduce ties; decide with data in E10.
- **Type:** product (PROVISIONAL rule).

### Q-24 · Purification

- **Decision:** does Celestial purification prevent or remove harmful effects?
- **Alternatives:** (a) prevention, a protection variant; (b) removal after application.
- **Recommendation:** (a); removal would need a second resolution pass.
- **Type:** product, *low stakes*.

### Q-25 · Magic under an event that suppresses it

- **Decision:** what happens to magic committed while the public event unconditionally suppresses it?
- **Alternatives:** (a) refuse the submission, nothing consumed; (b) allow it and consume the card;
  (c) allow it and refund.
- **Recommendation:** (a): the event is public before commitment, so committing would only be a
  mistake.
- **Type:** product, *low stakes*.

### Q-26 · How content is approved

- **Decision:** the unit of approval for abilities and values.
- **Why it matters:** the owner wants no unnecessary checkpoints.
- **Alternatives:** (a) per card; (b) per faction design sheet, values approved per wave; (c) only
  the finished collection.
- **Recommendation:** (b). Two checkpoints per wave: the design sheets before the data is written,
  and the wave (with its simulation report) before it joins the development ruleset.
- **Type:** product (process).

### Summary

| Question | Type | Owner position |
|---|---|---|
| Q-1, Q-4, Q-5, Q-6, Q-15, Q-18 | product | approved (preliminary) |
| Q-16 | product | approved provisionally; CPU difficulty and copying the deck still open |
| Q-2, Q-7, Q-10, Q-11, Q-12, Q-17 | product | direction approved; Q-7's remaining pairs and Q-10's priority list to confirm |
| Q-3, Q-8, Q-13, Q-20, Q-23, Q-26 | product | open |
| Q-9, Q-14, Q-19, Q-21, Q-22, Q-24, Q-25 | product, low stakes | open; can be approved together |

---

## Part 2 — The 20 conflicts

| # | Conflict | Resolution | State |
|---|---|---|---|
| C-1 | Counter-reversal events vs the LOCKED cycle | events only, own duel | resolved by Q-1 |
| C-2 | Duplicates were open; now forbidden | becomes LOCKED | resolved by the brief |
| C-3 | Model allows several factions | one faction per character | resolved by Q-2 |
| C-4 | Old tiers 2 / 3+ vs new 2 / 3–4 / 5 | new tiers only in the new ruleset | resolved (versioning) |
| C-5 | Applied synergies reveal roster information | accepted as part of the reveal | resolved by Q-4 |
| C-6 | CPU reads the opponent's "public" deck | CPU stops; new ADR | resolved by Q-5 |
| C-7 | Abilities "infrastructure only" in `CLAUDE.md` | per-faction approval | Q-26 |
| C-8 | Magic Seal deferred vs approved suppression | suppression semantics defined | Q-10 |
| C-9 | No per-card priority field | phase rules settle conflicts | engineering |
| C-10 | Protection planned up front cannot see later effects | first eligible effect in application order (v3 only) | engineering |
| C-11 | Player one's effects first: seat bias | per-fighter order, simultaneous cross-fighter transforms | approved direction |
| C-12 | Exactly two magic vs faction magic | any two, with warnings | resolved by Q-6 |
| C-13 | "Eligible" events undefined | pool minus the event just active | engineering (keeps the LOCKED rule) |
| C-14 | Score in Championship | current set | Q-9 |
| C-15 | Redirection, purification outside the category lists | interception, protection variant | Q-11, Q-24 |
| C-16 | Multiplication vs no cap | structural limits | Q-12 |
| C-17 | Milestone numbering clash | E1–E16 | engineering |
| C-18 | Deck building after accounts in the master roadmap | browser decks first | resolved by Q-18 |
| C-19 | Content resource serves the starter deck | versioned collection resource | engineering |
| C-20 | `matches.mode` allows two modes | additive migration | engineering |

---

## Part 3 — The 12 technical decisions

| # | Decision | Who decides | State |
|---|---|---|---|
| TD-1 | Content as data files for new rulesets; old Java catalogs untouched | engineering | direction approved |
| TD-2 | Content validator; rules text generated from definitions; content hash | engineering | direction approved |
| TD-3 | Immutable, content-addressed ruleset storage; decks as ids + hash | engineering | direction approved |
| TD-4 | Resolution contract v3 per ruleset; v2 untouched | engineering | direction approved |
| TD-5 | Stored format version 3 with fixtures | engineering | follows ADR-0004 |
| TD-6 | API vocabulary v3, versioned cacheable content resource, owner-only explanations | engineering | — |
| TD-7 | Versioned, pinned CPU strategies; information-boundary ADR | engineering (the boundary itself follows Q-5) | — |
| TD-8 | Browser decks; stateless validation and analysis | engineering | approved (Q-18) |
| TD-9 | Development rulesets only locally and in the Duel Lab | owner | approved (Q-15) |
| TD-10 | Additive migrations only | engineering | existing rule |
| TD-11 | No new dependency without approval | owner, per dependency | existing rule |
| TD-12 | Performance budgets (engine, CPU latency, content load) | engineering; results reported | — |

---

## Part 4 — What Claude decides without a checkpoint

Within the approved specification, these are engineering details decided and reported, not
submitted for approval: data-file layout and field names; validator rules; log step names; API
shapes and error codes (client-safe, as today); database schema details of additive migrations;
test structure; CPU algorithm internals within the approved difficulty and personality behaviour;
performance budgets and how they are measured; frontend component structure; placeholder art
generation.

The owner's approval remains necessary for: rules visible to players; card, synergy and event content
and values (per Q-26); balance changes after simulation; new dependencies, infrastructure or
services; pushing, merging and deploying; any change to a LOCKED rule.

---

## Part 5 — Changes for specification v1.0 and roadmap v1.0

Applied when the owner finalizes, together with the answers to the open questions:

1. Preliminary approvals above recorded as decisions.
2. Q-15: the local development path, development decks per wave, the "development content" badge.
3. Q-16: Arena matches are Quick Duels; the magic-offer validity guarantee.
4. Artwork: planning starts early with procedurally generated placeholders (faction colour, symbol
   and card name); final art never blocks gameplay work.
5. Approval checkpoints reduced to those in Part 4.
6. PR #10 stays a separate milestone; the expansion documents and code live only on
   `feature/expansion-spec` and later expansion branches.
