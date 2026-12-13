# ArcClash Expansion — Decision Review

**For:** the record of how the expansion decisions were made
**Date:** 2026-12-06 (final)
**Refers to:** `docs/expansion/specification.md` v1.0 and `docs/plans/expansion-roadmap.md` v1.0
(this review was first written against v0.1 of both)
**Status:** **final.** All 26 questions and the complete partnership map were approved by the owner on
2026-12-06; the decisions are recorded under each question and in specification section 0.1. The
"Earlier position" lines keep the history of preliminary answers.

Every question says whether it needs a **product decision** (the owner decides) or is
**engineering** (Claude decides, reports, and the owner can still overrule). Product questions
marked *low stakes* are rules details with a safe default; they can be approved together in one
step.

---

## Part 1 — The 26 questions

### Q-1 · Counter-cycle reversal by battlefield events

- **Decision required:** may an event reverse the LOCKED counter cycle for its own duel?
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
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved** — temporary reversal through specific events,
  the default cycle preserved.

### Q-2 · One faction per character

- **Decision required:** does every character belong to exactly one faction?
- **Why it matters:** 12 × 15 = 180, faction magic, tier counts and battle-order matching all assume
  it.
- **Alternatives:** (a) exactly one; (b) some dual-faction characters; (c) one faction plus
  non-faction traits used only by specific effects (possible later).
- **Recommendation:** (a).
- **Gameplay:** clear counting; at most one battle-order pair and one chain can match a duel.
- **Technical:** the validator enforces it for new rulesets; the engine keeps its set type so old
  rulesets are unchanged.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved** (general direction).
- **Owner decision (2026-12-06): approved** — every character belongs to exactly one faction.

### Q-3 · Abilities act only when their fighter is committed

- **Decision required:** does an ability work only in the duel its own fighter plays?
- **Why it matters:** roster-wide abilities would act from hidden, unplayed fighters (leaking them)
  and would duplicate roster synergies.
- **Alternatives:** (a) only when committed; (b) some "aura" abilities active while drafted;
  (c) also after the fighter is consumed.
- **Recommendation:** (a).
- **Gameplay:** every ability is a one-duel event the player times; roster-wide play belongs to
  synergies.
- **Technical:** matches how the engine collects abilities today; no hidden state to protect.
- **Type:** product.
- **Owner decision (2026-12-06): approved.** Abilities activate only in their fighter's duel; they may read
  previous duel results, previously played fighters, roster composition and the current score, and
  create no persistent effects in later duels (initially).

### Q-4 · Information revealed by applied synergies and abilities

- **Decision required:** is it acceptable that an applied synergy or ability reveals the condition it met
  (for example "Ninja tier III: five Ninjas drafted")?
- **Why it matters:** the effect itself is visible, so its size already reveals the tier; hiding
  the name does not hide the information.
- **Alternatives:** (a) show the applied synergy or ability and its condition; (b) show only the
  amounts; (c) design synergies that reveal nothing (impossible while effects are visible).
- **Recommendation:** (a).
- **Gameplay:** inference from revealed effects becomes part of the skill.
- **Technical:** the shared log names sources, never cards; previews show only one's own synergies;
  hidden-information tests per view.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved**, with the constraint that unrevealed character
  identities, unused magic and private deck information are never revealed.

### Q-5 · Private decks

- **Decision required:** are deck lists private?
- **Why it matters:** with custom decks, the deck list is strategic information; today the CPU reads
  the shared starter deck.
- **Alternatives:** (a) private; (b) public (open decklists); (c) revealed after the match.
- **Recommendation:** (a).
- **Gameplay:** scouting comes only from revealed cards.
- **Technical:** the CPU's event choice stops reading the opponent's deck and estimates from the
  public collection and revealed cards; new ADR replacing that part of ADR-0003; the old strategy
  stays for old matches.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved** — the CPU never inspects hidden deck
  contents.

### Q-6 · Magic selection when few cards fit the drafted roster

- **Decision required:** may any two of the eight be selected, even unusable ones?
- **Why it matters:** faction magic can be dead for a roster; the game must never get stuck.
- **Alternatives:** (a) always any two, with warnings; (b) a deck rule of at least two universal
  cards; (c) fewer than two when fewer fit (contradicts "exactly two").
- **Recommendation:** (a), with (b) in reserve if playtests show frequent dead selections.
- **Gameplay:** no stuck state; dead cards are a deck-building cost made visible early.
- **Technical:** selection validation unchanged; compatibility checked at submission; warnings in
  the builder, the selection screen and the duel screen.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved** — clear compatibility warnings; only matching
  fighters may use faction magic.

### Q-7 · Shared faction partnership map

- **Decision required:** one map of four partners per faction for both cross-faction roster synergies and
  directed battle-order pairs; which pairs?
- **Why it matters:** it decides which faction combinations are rewarded and what players learn.
- **Alternatives:** (a) one shared map; (b) separate maps for roster and battle order; (c) a
  different set of pairs.
- **Recommendation:** (a), starting from the table in specification 9.3, provisional until
  `expansion-1` is published.
- **Gameplay:** one learnable map; 4 partners × 2 directions = the 48 directed pairs.
- **Technical:** the validator checks four partners per faction and the pair counts.
- **Type:** product. **Earlier position (2026-12-06, preliminary): direction approved** (shared map, four partners,
  Ninja–Pirate and Knight–Mage kept). **Still open:** the other 22 pairs — needed before wave 2.
- **Owner decision (2026-12-06): approved** — four partners per faction, 24 roster partnerships, 48
  directed pairs, Ninja–Pirate and Knight–Mage kept. The complete map of specification 9.3 (all 24
  partnerships, 48 directed battle-order combinations) approved on 2026-12-06.

### Q-8 · Chain structure

- **Decision required:** what shape do the 24 three-fighter chains take?
- **Why it matters:** chains are the strongest order reward; their shape decides deck variety.
- **Alternatives:** (a) any triples; (b) same-faction chains allowed; (c) three different factions
  along two partner pairs, each faction the middle of exactly two chains.
- **Recommendation:** (c).
- **Gameplay:** chains reward three-faction rosters played in order; every faction takes part
  equally.
- **Technical:** unique chains, so at most one can match; the deck builder lists them per deck.
- **Type:** product.
- **Owner decision (2026-12-06): recommendation (c) not approved.** Exactly 24 explicitly defined chains
  in three allowed patterns: same faction (Samurai → Samurai → Samurai), two factions
  (Mage → Spirit → Mage), three factions (Ninja → Pirate → Samurai). A qualifying chain replaces the
  two-fighter bonus; nothing is generated for other sequences (specification 10).

### Q-9 · Which score do score-based conditions read

- **Decision required:** the current set's duel score, or the Championship set score?
- **Why it matters:** comeback abilities behave differently in Championship otherwise.
- **Alternatives:** (a) current set's duel score; (b) set score; (c) both, as separate conditions.
- **Recommendation:** (a); a set-score condition can be added later if a card needs it.
- **Gameplay:** every set plays the same in Quick Duel and Championship.
- **Technical:** the history resets per set; no cross-set state in conditions.
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — score-based abilities read the current set's duel score, not the Championship set score.

### Q-10 · Simultaneous suppression and its priority rules

- **Decision required:** how suppressions interact.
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
- **Type:** product. **Earlier position (2026-12-06, preliminary): direction approved**; this list is the explicit priority
  set for confirmation.
- **Owner decision (2026-12-06): approved** — all six rules; unsuppressible sources declared explicitly and
  rare; every interaction in the log; `prototype-1` and `prototype-2` unchanged. Precise definitions:
  specification 7.4.

### Q-11 · Protection before redirection; one redirection per effect

- **Decision required:** order of protection and redirection, and how often an effect may be redirected.
- **Why it matters:** redirection without limits can loop.
- **Alternatives:** (a) protection first, at most one redirection; (b) redirection first; (c)
  redirection chains.
- **Recommendation:** (a); a redirected effect counts as the redirector's, so the new target's
  protection can stop it.
- **Gameplay:** Spirit redirection is strong but answerable.
- **Technical:** finite charges, no loops.
- **Type:** product, *low stakes*. **Earlier position (2026-12-06, preliminary): loop prevention approved.**
- **Owner decision (2026-12-06): approved** — Spell Shield before redirection; at most one redirection; the new target's protection
  can block a redirected effect if eligible; original provenance kept in the log; no repeated
  activation.

### Q-12 · Stat multiplication limits

- **Decision required:** which factors, which rounding, how often.
- **Why it matters:** repeated multiplication explodes values.
- **Alternatives:** (a) no multiplication; (b) factors ½, 3⁄2 and 2, rounded down, once per fighter
  stat per duel; (c) free factors and stacking.
- **Recommendation:** (b).
- **Gameplay:** doubling stays a big moment, never a runaway.
- **Technical:** integer results; a second multiplication is logged as without effect.
- **Type:** product, *low stakes*. **Earlier position (2026-12-06, preliminary): direction approved.**
- **Owner decision (2026-12-06): approved** — ×0.5, ×1.5 and ×2, rounded down, at most once per fighter stat per duel;
  deterministic conflict handling without a player-one advantage (the first multiplication in the
  per-fighter order applies); the existing stat-floor rule unchanged.

### Q-13 · When a random event outcome is rolled

- **Decision required:** at the event's announcement (known before commitment) or during resolution
  (a gamble)?
- **Why it matters:** announcement keeps the game about prediction; resolution adds risk.
- **Alternatives:** (a) announcement only; (b) resolution only; (c) declared per event.
- **Recommendation:** (c), preferring announcement; resolution-time randomness mainly for the
  high-risk events.
- **Gameplay:** players adapt to announced outcomes; high-risk events stay risky.
- **Technical:** announcement outcomes are stored with the active event and shown in both views;
  resolution outcomes are recorded in the duel log; neither is ever re-rolled.
- **Type:** product.
- **Owner decision (2026-12-06): recommendation (c) not approved.** The event and all its rules are public
  before commitment; random combat outcomes are drawn only during resolution, after both players
  have committed, and recorded permanently; reloads, reconnects, retries and replays never re-roll.

### Q-14 · One faction event per faction

- **Decision required:** are the 12 faction events one per faction?
- **Why it matters:** fairness of the pool; the loser's choice of events.
- **Alternatives:** (a) one per faction; (b) uneven; (c) events naming several factions.
- **Recommendation:** (a); an event may also hinder another faction, as Knight's Kingdom does.
- **Gameplay:** no faction is favoured by the event pool.
- **Technical:** validator count.
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — exactly one faction event per faction; strengthening one faction while weakening
  another is used sparingly and checked for fairness by simulation.

### Q-15 · Rollout and incremental playtesting

- **Decision required:** when new matches switch to `expansion-1`, and how incomplete content can be played.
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
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved**, including the local development path.
- **Owner decision (2026-12-06): approved** — a ready-made deck per wave; development matches marked,
  pinned to their exact content and excluded from statistics; `prototype-2` stays available
  (specification 13.5).

### Q-16 · Draft Arena format

- **Decision required:** deck draft, run length, opponents, what happens afterwards.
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
- **Settled since:** CPU difficulty rises with wins; the arena deck may be copied afterwards (below).
- **Technical:** run state in new tables (additive migration); CPU arena drafting.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved provisionally.**
- **Owner decision (2026-12-06): approved** — including CPU difficulty rising with wins (0–1 Easy, 2–3
  Normal, 4–5 Hard, 6 Expert, provisional), a random prebuilt CPU deck and a random personality per
  encounter with repetition avoided where practical, and copying the arena deck into the deck builder
  after the run (specification 13.4).

### Q-17 · Practice: Duel Lab first

- **Decision required:** what Practice contains first.
- **Alternatives:** (a) Duel Lab first, practice matches later if wanted; (b) practice matches
  first; (c) both at once.
- **Recommendation:** (a).
- **Gameplay:** any duel configurable and explained in the real engine; nothing recorded.
- **Technical:** stateless; no new tables.
- **Type:** product (scope). **Earlier position (2026-12-06, preliminary): moving Practice earlier approved.**
- **Owner decision (2026-12-06): approved** — Practice begins with the Duel Lab on the real engine; no effect on match history,
  rankings or progression; full practice matches not required initially.

### Q-18 · Decks in the browser until accounts

- **Decision required:** where decks live before accounts exist.
- **Alternatives:** (a) the browser, with export and import; (b) a temporary server ownership model.
- **Recommendation:** (a).
- **Gameplay:** decks are per browser until accounts; export protects them.
- **Technical:** the server validates and pins decks at match creation; no throw-away ownership code.
- **Type:** product. **Earlier position (2026-12-06, preliminary): approved.**
- **Owner decision (2026-12-06): approved and confirmed** — browser storage (import and export) until accounts; server-side validation and
  immutable match deck snapshots.

### Q-19 · The 24 CPU decks

- **Decision required:** how the prebuilt CPU decks are organized.
- **Alternatives:** (a) one per partner pair; (b) two per faction; (c) free archetypes.
- **Recommendation:** (a): every faction appears in four decks and every partnership is shown off.
- **Technical:** decks are content, validated like player decks.
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — one deck per partnership; every faction a primary faction in four decks; other
  factions where useful; the same unrestricted deck rules as players.

### Q-20 · At most two clauses per ability

- **Decision required:** how complex an ability may be.
- **Alternatives:** (a) one clause; (b) at most two; (c) unlimited.
- **Recommendation:** (b): allows "effect plus drawback" or "base effect plus conditional bonus".
- **Gameplay:** readable cards; explainable duels.
- **Technical:** validator limit.
- **Type:** product.
- **Owner decision (2026-12-06): approved, worded as effect components:** at most two effect components
  per ability; one atomic multi-stat effect counts as one; activation conditions do not count.

### Q-21 · The 21 existing characters

- **Decision required:** what is kept when they are rebalanced.
- **Alternatives:** (a) keep ids, names and factions; new stats and abilities only in
  `expansion-1`; (b) redesign them.
- **Recommendation:** (a).
- **Technical:** old matches keep the old definitions automatically (pinned).
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — ids, names and factions kept; expanded stats and abilities only in the new ruleset and
  its versioned development builds; historical rulesets and matches preserved.

### Q-22 · Dual Momentum and Winter's Grasp

- **Decision required:** do the two retired `prototype-1` cards return?
- **Alternatives:** (a) stay retired, candidates for the 16 new universal cards; (b) return.
- **Recommendation:** (a).
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — retired from the existing rulesets; may be considered among the 16 new universal
  cards, subject to balance and content approval.

### Q-23 · Tie-break

- **Decision required:** keep "higher final SPD, then the alternating marker" for `expansion-1`?
- **Why it matters:** P7: under convergent play the marker decides many ties.
- **Alternatives:** (a) keep and measure again; (b) add a rule now.
- **Recommendation:** (a): more varied content should reduce ties; decide with data in E10.
- **Type:** product (PROVISIONAL rule).
- **Owner decision (2026-12-06): approved** — the tie-break is kept and re-evaluated with simulations and
  human playtests once expanded content exists, the priority marker (P7) in particular.

### Q-24 · Purification

- **Decision required:** does Celestial purification prevent or remove harmful effects?
- **Alternatives:** (a) prevention, a protection variant; (b) removal after application.
- **Recommendation:** (a); removal would need a second resolution pass.
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — prevents eligible harmful effects, never removes resolved ones; no additional pass.

### Q-25 · Magic under an event that suppresses it

- **Decision required:** what happens to magic committed while the public event unconditionally suppresses it?
- **Alternatives:** (a) refuse the submission, nothing consumed; (b) allow it and consume the card;
  (c) allow it and refund.
- **Recommendation:** (a): the event is public before commitment, so committing would only be a
  mistake.
- **Type:** product, *low stakes*.
- **Owner decision (2026-12-06): approved** — refused only when public information and the player's own submission guarantee
  complete suppression; the refusal explains why and consumes nothing; unexpected suppression in
  combat still consumes; bypass and immunity respected; no private opponent information used.

### Q-26 · How content is approved

- **Decision required:** the unit of approval for abilities and values.
- **Why it matters:** the owner wants no unnecessary checkpoints.
- **Alternatives:** (a) per card; (b) per faction design sheet, values approved per wave; (c) only
  the finished collection.
- **Recommendation:** (b). Two checkpoints per wave: the design sheets before the data is written,
  and the wave (with its simulation report) before it joins the development ruleset.
- **Type:** product (process).
- **Owner decision (2026-12-06): approved** — the owner approves complete content waves; Claude drafts
  provisional content and values, simulates and refines on its own; final approval stays with the
  owner.

### Summary

| Questions | State |
|---|---|
| all 26 | approved, final on 2026-12-06 (Q-8 and Q-13 differently from the recommendation) |
| partnership map (specification 9.3) | approved on 2026-12-06: 24 partnerships, 48 directed combinations |
| clarification | momentum, previous victories, defeats and consecutive attacks are battle-history activation conditions, never persistent effects between duels (specification 5.3, 6.3) |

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
| C-7 | Abilities "infrastructure only" in `CLAUDE.md` | approval per content wave; `CLAUDE.md` updated with v1.0 | resolved by Q-26; `CLAUDE.md` updated |
| C-8 | Magic Seal deferred vs approved suppression | suppression semantics defined | resolved by Q-10 |
| C-9 | No per-card priority field | phase rules settle conflicts | engineering |
| C-10 | Protection planned up front cannot see later effects | first eligible effect in application order (v3 only) | engineering |
| C-11 | Player one's effects first: seat bias | per-fighter order, simultaneous cross-fighter transforms | resolved (no seat advantage, Q-12) |
| C-12 | Exactly two magic vs faction magic | any two, with warnings | resolved by Q-6 |
| C-13 | "Eligible" events undefined | pool minus the event just active | engineering (keeps the LOCKED rule) |
| C-14 | Score in Championship | current set | resolved by Q-9 |
| C-15 | Redirection, purification outside the category lists | interception, protection variant | resolved by Q-11, Q-24 |
| C-16 | Multiplication vs no cap | structural limits | resolved by Q-12 |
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

## Part 4 — What Claude decides without a checkpoint (owner agreement, 2026-12-06)

Claude decides and reports: routine implementation details, data formats, validation mechanisms,
database structure, API structure, internal CPU algorithms, testing strategy, component
organization, performance optimization and placeholder artwork; drafting provisional content and
balance values, running simulations and refining proposals.

The owner is asked only for: significant product decisions, changes to approved gameplay rules,
major architectural changes, new external services or dependencies, irreversible operations
(pushing, merging, deploying, deleting data) and the final approval of each content wave.

---

## Part 5 — Where the decisions went

- Specification v0.2: section 0.1 (decision record), 0.2 (working agreement), 5.2 (Q-3, Q-20), 6.2
  and 6.4 (effect components, `MULTI_STAT_CHANGE`, random outcomes at resolution), 7.4
  (suppression), 9.3 (partnership map), 10 (chains), 11 (randomness), 13.4 (Draft Arena), 13.5
  (development content), 19 (wave approval), 22 (states).
- Roadmap v0.2: approval points, the development path in E4, waves with ready-made decks and chains,
  the Arena scope in E9, procedural placeholders from E4, the tie-break re-evaluation in E10.
- PR #10 stays a separate milestone; the expansion documents live only on `feature/expansion-spec`.

---

## Part 6 — Content-wave decisions

Each content wave is approved once, as a whole (Q-26); the approval and the decisions taken with it
are recorded in specification 0.1 and in the wave's final review.

**Wave 1 (2026-12-10):** approved as development content with balance iteration 1 and the Gilded
Grab rename (`docs/expansion/content/wave-1/final-review.md`).

**Wave 2 (2026-12-12):** the complete collection approved as development content, subject to future
comprehensive balancing, with these decisions (`docs/expansion/content/wave-2/final-review.md`):

| # | Decision |
|---|---|
| W2-1 | Blood Pact, Dread Marquis, Alpha Wolf and Chaos Imp approved with their current values: abilities above +4 are acceptable when justified by meaningful drawbacks, activation conditions, randomness and appropriate stat budgets; no universal +4 cap |
| W2-2 | Perfect Parry revised: cancels the opponent's counter bonus and gives ATK +2 (it no longer adds to the counter-bonus stack; other +10 combinations remain on the backlog) |
| W2-3 | Demon and Undead tier III count an opponent reduction as a stat point, keeping the 1 / 2 / 3 progression |
| W2-4 | *Four New Banners* (the four new factions) is the ready-made Wave 2 development deck |
| W2-5 | Crimson Ambush (Demon → Ninja → Samurai) and Final Hunt (Undead → Beast → Samurai): three-faction chains that do not follow partnerships |
| W2-6 | Identical base stat distributions are allowed when the abilities provide meaningful strategic differences |
| W2-7 | Rules text uses "an" before vowel-initial factions ("an Undead") |

Also recorded: the E7 and E10 review backlog (Pack Call in the formation, Archfiend's multiplication
with Blood Pact, Woolly Mammoth at 78 Duel Power, Samurai counter bonuses reaching +10 through other
combinations, same-faction roster dominance, defensive stance bias, weak mixed-faction rosters, rare
cross-faction chains, underperforming specialised characters). Highest Duel Power values from the
search are observations, not proven maximums or approved limits. A collection-wide rules-text
readability review should distinguish the current duel from previous duels; approved Wave 1 text
and historical content are not changed before it.

**Wave 3 (2026-12-12):** approved as development content, subject to future comprehensive
balancing, with these decisions (`docs/expansion/content/wave-3/final-review.md`):

| # | Decision |
|---|---|
| W3-1 | Keep 22 chains now; wave 4 adds the final two, chosen for faction coverage and strategic diversity, without additional partnership restrictions on three-faction chains |
| W3-2 | Purification is limited to specific eligible effect types; it prevents harmful effects and never retroactively removes resolved effects |
| W3-3 | Sky Tyrant cancels event effects for both fighters; Temple Keeper removes event effects from its own fighter only; the active event keeps its identity, and fighter-specific and duel-wide effects stay distinct |
| W3-4 | Redirection in content, with protection priority, the original effect's provenance, the new target's protection eligibility and at most one redirection per effect |
| W3-5 | Dawn Valkyrie's and Dragon Emperor's conditional +5 Duel Power |
| W3-6 | Choir Herald at 6 / 6 / 6, STRONG, with its synergy amplification |
| W3-7 | *Final Banners* is the ready-made Wave 3 development deck |

Also recorded, as additions to the E7 and E10 review backlog (the earlier entries stay): Spirit stance
manipulation benefiting from predictable CPU stances, Moon Hare's performance, underperforming Mech
stat conversion, Choir Herald's amplification and stacking potential, interactions of purification,
suppression and redirection, event-based activation rates that wave 4 will change, and same-faction
roster dominance. No further broad balance iteration at this stage.

**Wave 4 (2026-12-12):** approved as development content together with the complete collection
(all 420 gameplay definitions implemented in `dev-e5-wave4`), subject to future comprehensive
balancing, with these decisions (`docs/expansion/content/wave-4/final-review.md`):

| # | Decision |
|---|---|
| W4-1 | Keep all eight retained universal magic cards unchanged; revisit Mirror Curse and Spell Shield during comprehensive balancing |
| W4-2 | Wind Festival changes from Ninja SPD +1 to +3, in Wave 4 only (the historical packs keep +1) |
| W4-3 | Titan's Forge stays at ATK ×2; ×1.5 is recorded as a possible alternative for E10 |
| W4-4 | The simultaneous suppression interactions are consistent with 7.4, Q-10 and Q-25: Silent Sanctum's suppression stays effective when Sky Tyrant suppresses the event; Silencing Seal suppresses Sky Tyrant's other effects but not its simultaneous event suppression; Null Field and Sky Tyrant suppress each other; one simultaneous pass; suppressed sources contribute nothing else; suppressed, legally committed magic is consumed; certainly suppressed submissions are refused without consumption; unsuppressible sources and bypass conditions are respected; the active event keeps its identity. The approved suppression architecture is unchanged |
| W4-5 | The preliminary simulation findings on deliberate-loss incentives are accepted, not as definitive proof that no exploit exists |
| W4-6 | Holy Crusade (Celestial → Knight → Dragon) and Ghost in the Machine (Spirit → Undead → Mech) are the final two chains |
| W4-7 | All refinements of iteration I1 (Siphon, Awakening, Infernal Eclipse, Heaven's Gate, the two weather tags) |
| W4-8 | *Crusade Arsenal* is the ready-made Wave 4 development deck |

Also recorded, as additions to the E7 and E10 review backlog (the earlier entries stay): Titan's Forge
and extreme Attack stacking; Infernal Eclipse's reported 75–93% favoured-fighter win rate; faction
events possibly giving excessive advantages; Storm Shuriken's activation falling from 34% to 4%;
Ancient Dragon's win rate falling from 54% to 39%; other event-dependent abilities becoming too
situational; underperforming tactical answer cards; high-risk event variance; possible
deliberate-loss strategies under an advanced CPU and human play. Comprehensive balancing must use the
complete collection and improved CPU strategies. Measured Duel Power values (highest 94, under
Titan's Forge) are observations, distinct from constructed examples (105 under Titan's Forge) and
from theoretical maximums, which are not established.

**E7 — advanced CPU opponents (2026-12-13):** approved (specification 0.1 E7-A1 to E7-A5, section
12; ADR-0010; `docs/plans/expansion-e7-advanced-cpu.md`; `docs/expansion/cpu/`):

| # | Decision |
|---|---|
| E7-A1 | The E7 implementation is approved: the 30 `cpu2` strategies (Beginner, Easy, Normal, Hard, Expert × Aggressive, Defensive, Tactical, Combo Specialist, Gambler, Adaptive) |
| E7-A2 | The refined Expert stays in `cpu2`: its modelled opponents also commit magic and favour the event's fighters (E7-D13). The owner accepts the modest measured gain over Hard (pooled +2.4 ± 1.7 points), including Tactical Expert not being separated from Tactical Hard (51.1% ± 2.3). No further Expert optimization and no `cpu3` now; further CPU improvement is an optional backlog item, subject to human playtesting and comprehensive balancing |
| E7-A3 | **Strategy versioning:** all 30 `cpu2` strategies are frozen from this approval, pinned by `golden/cpu2-dev-e5-wave4-decisions.txt`; a behavioural change in any later milestone is a new strategy version, never a silent change. **Recorded exception (before approval):** the Expert refinement re-recorded only the 60 `cpu2-expert-*` golden lines (40 changed; the other 180 byte-identical). The one unfinished local match with an Expert strategy, `170eb55e…` (`cpu2-expert-tactical`), is a development test match created before the refinement. Its committed decisions (the CPU's five draft picks; no magic or duel yet) are unchanged |
| E7-A4 | The 24 CPU decks are approved as development content, unchanged, subject to comprehensive balancing. Accepted: splash-faction magic where enough compatible fighters support it, the enhancement-heavy magic distribution, the suggested-personality distribution, shared archetype-level strengths and weaknesses, and preliminary archetype performance differences. The decks' composition conventions are specific to these prebuilt CPU decks; player decks keep the unrestricted rules |
| E7-A5 | The complete E7/E10 balance backlog is preserved; no gameplay content or CPU deck is rebalanced now; statistical conclusions stay qualified where samples are small or populations differ |

**E8 — Championship (2026-12-13):** approved (specification 0.1 E8-A1 to E8-A3, section 13.2;
`docs/plans/expansion-e8-championship.md`):

| # | Decision |
|---|---|
| E8-A1 | Pacing: the approved best-of-three format stays, at most 15 duels; pacing is evaluated later in human playtesting |
| E8-A2 | CPU memory across sets: the CPU may remember the opponent's legally revealed fighters, stances and other permitted public information from earlier sets. All gameplay conditions, resources, synergies and battle-order history reset between sets, and the CPU never reads information that was not revealed. The `cpu2` opponent model's use of earlier sets' reveals (tendencies, faction evidence, fighters revealed before) is this permitted public information; its gameplay inputs (own history, magic, remaining fighters, the opponent's history used by conditions) are per set |
| E8-A3 | Championship is offered for Standard and development matches. `prototype-2` content, historical rulesets and existing Quick Duel behaviour stay unchanged; the frozen `cpu2` strategies are not modified |
