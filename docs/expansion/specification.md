# ArcClash Gameplay Expansion — Specification

**Document version:** 1.0 — **approved by the owner on 2026-12-06** (drafts 0.1–0.3: 2026-12-05/06)
**Defines:** ruleset `expansion-1`, stored format version 3
**Status:** approved specification of **future** functionality. What is built is tracked in
`docs/STATUS.md`; the game that players can play today is still `prototype-2`, described by
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` (v2.0, which records this expansion as approved and not yet
implemented). Individual card effects and every numerical value stay **PROVISIONAL** until the
content wave that contains them is approved (Q-26).
**Companion:** `docs/plans/expansion-roadmap.md` (phased implementation plan)

---

## 0. How to read this document

| Label | Meaning |
|---|---|
| **APPROVED** | A product decision of the owner (expansion brief of 2026-12-05, decisions of 2026-12-06, section 0.1). An approved *category* of effect is not an approved *value*: no number in this document is final unless it says so. |
| **LOCKED** | A rule of the current master design that the expansion keeps unchanged. |
| **PROPOSED** | Awaits the owner's approval before it is built. |
| **ENGINEERING** | Decided by Claude under the working agreement (0.2): within the approved rules, may be refined during implementation and is reported, not submitted for approval. |
| **GUIDANCE** | Content-authoring guidance; the content itself is approved wave by wave (Q-26). |
| **PROVISIONAL** | A number for drafting and balance work; expected to change with simulation and playtests. |
| **ILLUSTRATIVE** | An example that explains a rule. Not content and not a value. |
| **Q-n** | A product question; section 0.1 records the decisions, section 22 lists all 26. |
| **C-n** | A conflict or gap found between the brief, the master design and the code (section 3). |
| **TD-n** | A technical decision (section 16). |

**Approval (2026-12-06):** the master design v2.0 records the approved expansion and its decision
log entry; ADR-0005 to ADR-0007 record the technical decisions; `CLAUDE.md` records the changed
LOCKED summary rules (C-1, C-2). No label **PROPOSED** remains in this version.

### 0.1 Decision record

Owner decisions on the 26 questions, all approved on 2026-12-06.

| # | Decision | Date | State |
|---|---|---|---|
| Q-1 | Specific battlefield events may reverse the counter cycle temporarily, for their own duel; the default cycle is preserved | 2026-12-06 | **approved** |
| Q-2 | Every character belongs to exactly one faction | 2026-12-06 | **approved** |
| Q-3 | An ability activates only in the duel its fighter plays. It may read previous duel results, previously played fighters, roster composition and the current score, but creates no effect that persists into later duels (initially) | 2026-12-06 | **approved** |
| Q-4 | Activated synergies may reveal indirect information during combat; unrevealed character identities, unused magic and private deck information are never revealed | 2026-12-06 | **approved** |
| Q-5 | Custom decks are private; the CPU never inspects hidden opponent deck contents | 2026-12-06 | **approved** |
| Q-6 | Any two of the eight magic may be selected, with clear compatibility warnings; only matching fighters may use faction magic | 2026-12-06 | **approved** |
| Q-7 | Four partners per faction: 24 unordered roster partnerships, 48 directed cross-faction battle-order pairs; Ninja–Pirate and Knight–Mage kept; the remaining 22 as listed in 9.3 (map approved 2026-12-06) | 2026-12-06 | **approved**, with the complete map of 9.3 |
| Q-8 | Exactly 24 explicitly defined three-fighter chains, in any of three patterns: same faction (Samurai → Samurai → Samurai), two factions (Mage → Spirit → Mage), three factions (Ninja → Pirate → Samurai). A qualifying chain replaces the two-fighter bonus. No synergy is generated automatically for other sequences | 2026-12-06 | **approved** (replaces the v0.1 recommendation) |
| Q-9 | Score-based abilities read the current set's duel score, not the Championship set score | 2026-12-06 | **approved** |
| Q-10 | The six suppression priority rules, defined precisely in 7.4; unsuppressible sources explicitly declared and rare; every interaction explained in the log; `prototype-1` and `prototype-2` unchanged | 2026-12-06 | **approved** |
| Q-11 | Spell Shield acts before redirection; an effect is redirected at most once; the new target's protection can block a redirected effect if eligible; the log keeps the effect's original provenance; no repeated activation (7.6) | 2026-12-06 | **approved** |
| Q-12 | Multiplication by ×0.5, ×1.5 or ×2, rounded down, at most once per fighter stat per duel; deterministic conflict handling without any player-one advantage; the existing stat-floor rule unchanged (6.5, 7.3) | 2026-12-06 | **approved** |
| Q-13 | The event and all its rules are public before players commit. Random combat outcomes (random stance changes, stat swaps, power modifiers and the like) are drawn only after both players have committed, during resolution, and recorded permanently; reloads, reconnects, retried commands and replays never re-roll | 2026-12-06 | **approved** (replaces the v0.1 recommendation) |
| Q-14 | Exactly one faction event per faction; strengthening one faction while weakening another is allowed but used sparingly and checked for fairness by simulation | 2026-12-06 | **approved** |
| Q-15 | Local-only playtesting path for incomplete content (13.5); a ready-made deck per wave; development matches clearly marked, pinned to their exact content, excluded from ordinary and competitive statistics; `prototype-2` stays available; `expansion-1` becomes the default only after the complete collection is implemented, tested and approved | 2026-12-06 | **approved** |
| Q-16 | Draft Arena as in 13.4, including the Arena CPU: a random prebuilt deck and a random personality per encounter, difficulty rising with wins, repetition avoided where practical | 2026-12-06 | **approved** |
| Q-17 | Practice begins with the Duel Lab on the real engine; it never affects match history, rankings or progression; full practice matches not required initially | 2026-12-06 | **approved** |
| Q-18 | Decks are stored in the browser, with import and export, until accounts exist; the server validates decks and pins immutable snapshots at match creation | 2026-12-06 | **approved** (confirmed) |
| Q-19 | One prebuilt CPU deck per partnership (24); every faction is a primary faction in four decks; other factions may be added where useful; CPU decks follow the same unrestricted deck rules as players | 2026-12-06 | **approved** |
| Q-20 | At most two effect components per ability; a single atomic multi-stat effect counts as one; activation conditions do not count; the architecture stays extensible, readability first | 2026-12-06 | **approved** |
| Q-21 | The 21 existing characters keep ids, names and factions; their expanded stats and abilities belong only to the new ruleset and its versioned development builds; historical rulesets and matches preserved | 2026-12-06 | **approved** |
| Q-22 | Dual Momentum and Winter's Grasp stay retired from the existing rulesets; they may be considered among the 16 new universal cards, subject to balance and content approval | 2026-12-06 | **approved** |
| Q-23 | The existing tie-break is kept; it is re-evaluated (P7) by simulation and human playtests once expanded content exists | 2026-12-06 | **approved** |
| Q-24 | Purification prevents eligible harmful effects and never removes resolved ones; no additional resolution pass | 2026-12-06 | **approved** |
| Q-25 | Magic that public information guarantees to be entirely suppressed cannot be submitted; the refusal explains why and consumes nothing; unexpected suppression or blocking during combat still consumes committed magic; the check respects bypass and immunity and never uses private opponent information (7.4) | 2026-12-06 | **approved** |
| Q-26 | Content is approved by complete waves (section 19), not per card or value | 2026-12-06 | **approved** |

All 26 questions are decided, and the complete partnership map of 9.3 is approved (2026-12-06).

**E7 approval (owner, 2026-12-13):**

| # | Decision | Date | State |
|---|---|---|---|
| E7-A1 | The E7 implementation is approved: the 30 `cpu2` strategies, five difficulties × six personalities (ADR-0010) | 2026-12-13 | **approved** |
| E7-A2 | The refined Expert (E7-D13) stays in `cpu2`. The modest gain over Hard is accepted, including Tactical Expert's remaining lack of separation from Tactical Hard. No further Expert optimization or `cpu3` now; future CPU improvements are an optional backlog item, subject to human playtesting and comprehensive balancing | 2026-12-13 | **approved** |
| E7-A3 | All 30 `cpu2` strategies are frozen from E7's approval; future behavioural changes get new strategy versions (12.4). The disclosed exception before approval is accepted: the Expert golden lines were re-recorded once, and one unfinished local development test match keeps its committed decisions | 2026-12-13 | **approved** |
| E7-A4 | The 24 CPU decks are approved as development content, unchanged, subject to comprehensive balancing; their composition conventions apply to these prebuilt decks only, never to player decks (12.5) | 2026-12-13 | **approved** |
| E7-A5 | The E7/E10 balance backlog is preserved without rebalancing any content or CPU deck now (`docs/expansion/cpu/balance-backlog.md`) | 2026-12-13 | **approved** |

**E8 approval (owner, 2026-12-13):** E8 Championship Mode is approved (13.2; `docs/plans/expansion-e8-championship.md`).

| # | Decision | Date | State |
|---|---|---|---|
| E8-A1 | Pacing: the approved best-of-three format stays, at most 15 duels; pacing is evaluated later in human playtesting | 2026-12-13 | **approved** |
| E8-A2 | CPU memory across sets: the CPU may remember the opponent's legally revealed fighters, stances and other permitted public information from earlier sets. All gameplay conditions, resources, synergies and battle-order history reset between sets, and the CPU never reads information that was not revealed (13.2) | 2026-12-13 | **approved** |
| E8-A3 | Championship is offered for Standard and development matches. `prototype-2` content, historical rulesets and existing Quick Duel behaviour stay unchanged; the frozen `cpu2` strategies are not modified | 2026-12-13 | **approved** |

**Clarification (owner, 2026-12-06):** faction mechanics about momentum, previous victories,
defeats or consecutive attacks use the battle history as **activation conditions** of the ability of
the fighter being played (section 6.3); they never create persistent ability effects between duels
(Q-3).

**Content wave approvals (Q-26):**

| Wave | Decision | Date | State |
|---|---|---|---|
| 1 (Ninja, Pirate, Knight, Mage) | approved as development content (`dev-e5-wave1`: the first proposal with balance iteration 1 and Gold Tooth's ability renamed Gilded Grab), subject to future comprehensive balancing after the remaining factions and advanced CPU strategies; not published, `expansion-1` not created (`docs/expansion/content/wave-1/`) | 2026-12-10 | **approved** (development content) |
| 2 (Samurai, Demon, Undead, Beast) | approved as development content (`dev-e5-wave2`, cumulative with the approved Wave 1 content unchanged; the seven review decisions W2-1 to W2-7 approved, including abilities above +4 when justified by drawbacks, conditions, randomness and stat budgets, with no universal +4 cap), subject to future comprehensive balancing (E7/E10 review backlog); not published, `expansion-1` not created (`docs/expansion/content/wave-2/`) | 2026-12-12 | **approved** (development content) |
| 3 (Celestial, Mech, Dragon, Spirit) | approved as development content (`dev-e5-wave3`, cumulative with the approved Wave 1 and Wave 2 content unchanged; the seven review decisions W3-1 to W3-7 approved: 22 of the 24 chains now with the final two in wave 4, purification limited to eligible effect types and preventing rather than removing effects, Sky Tyrant's duel-wide and Temple Keeper's own-fighter event cancellation, redirection under 7.6 with at most one redirection per effect, Dawn Valkyrie's and Dragon Emperor's conditional +5, Choir Herald as a STRONG synergy amplifier, *Final Banners* as the ready deck), subject to future comprehensive balancing (E7/E10 review backlog); not published, `expansion-1` not created (`docs/expansion/content/wave-3/`) | 2026-12-12 | **approved** (development content) |
| 4 (universal magic, events, the last two chains) | approved as development content together with the complete collection (`dev-e5-wave4`, cumulative with the approved Waves 1 to 3 unchanged apart from the approved Wind Festival adjustment; all 420 gameplay definitions: 12 factions, 180 characters with abilities, 24 universal and 36 faction magic, 36 events in the 8/12/10/6 distribution, 36 tiers, 24 partnerships, 12 same-faction and 48 cross-faction pairs, 24 chains; 168 synergy source definitions). The eight review decisions W4-1 to W4-8 approved: the 8 retained universal cards kept unchanged (Mirror Curse and Spell Shield revisited in comprehensive balancing), Wind Festival Ninja SPD +1 → +3 in Wave 4 only, Titan's Forge at ATK ×2 (×1.5 recorded as an E10 alternative), the simultaneous-suppression interactions under 7.4 (Q-10, Q-25) confirmed without changing the architecture, the preliminary deliberate-loss findings accepted as evidence, not proof, Holy Crusade and Ghost in the Machine as the final chains, refinement I1, *Crusade Arsenal* as the ready deck. Subject to future comprehensive balancing with the complete collection and improved CPU strategies (E7/E10 review backlog); not published, `expansion-1` not created (`docs/expansion/content/wave-4/`) | 2026-12-12 | **approved** (development content) |

### 0.2 Working agreement (owner, 2026-12-06)

Claude decides on its own, and reports: routine implementation details, data formats, validation
mechanisms, database structure, API structure, internal CPU algorithms, testing strategy, component
organization, performance optimization and placeholder artwork. Claude may draft provisional content
and balance values, run simulations and refine proposals without asking.

The owner is asked only for: significant product decisions, changes to approved gameplay rules,
major architectural changes, new external services or dependencies, irreversible operations
(including pushing, merging and deploying), and final content approval per wave.

---

## 1. The expansion in numbers

| Content | Total | Composition (APPROVED) | Exists today (`prototype-2`) | Still to author |
|---|---|---|---|---|
| Factions | 12 | Ninja, Pirate, Knight, Mage, Samurai, Demon, Undead, Beast, Celestial, Mech, Dragon, Spirit | 4 | 8 |
| Characters | 180 | 15 per faction | 21 (Ninja 6, Pirate 5, Mage 5, Knight 5), to be retained and rebalanced | 159 |
| Character abilities | 180 | exactly one per character | 0 (infrastructure only) | 180 |
| Magic cards | 60 | 24 universal + 36 faction (3 per faction) | 8 in the revised starter deck, all universal | 52 |
| Roster synergies | 60 | 36 faction tier effects (12 × 3 tiers) + 24 cross-faction | 8 tier effects (4 factions × 2 tiers) | 52, and the 8 rebalanced |
| Battle-order synergies | 84 | 12 same-faction pairs + 48 directed cross-faction pairs + 24 three-fighter chains | 4 directed pairs | 80 |
| Synergy effects in total | 144 | 60 + 84 | 12 | 132 |
| Battlefield events | 36 | 8 universal stat + 12 faction + 10 special mechanic + 6 high-risk | 5 | 31 |
| CPU | 5 difficulties, 6 personalities, 24 prebuilt decks | | 1 strategy (`weighted-v1`), the starter deck | all |
| Game modes | 4 | Quick Duel, Championship, Practice, Draft Arena | Quick Duel | 3 |

**Arithmetic checked:** 12 × 15 = 180; 24 + 36 = 60; 12 × 3 + 24 = 60; 12 + 48 + 24 = 84;
60 + 84 = 144; 8 + 12 + 10 + 6 = 36; 12 factions × 4 partners ÷ 2 = 24 cross-faction pairs;
12 × 4 outgoing = 48 directed pairs. In all: 420 definitions to own, plus 24 decks.

**Consequences of the approved numbers** (derived, not new rules):

- **At most one cross-faction roster synergy is active per player and set.** It needs at least two
  drafted fighters of each of its two factions, and 2 + 2 + 2 > 5. Splits that activate one:
  2 + 2 (+ 1 other) and 3 + 2.
- **Tier III (five of one faction) rules out every cross-faction roster synergy.** The strongest
  roster combination a fighter can receive is faction tier II plus one cross-faction synergy.
- If every character has exactly one faction (C-3), **at most one two-fighter battle-order synergy
  and at most one chain can match a duel** (pairs and chains are unique). Two-fighter synergies can
  apply from duel 2 of a set, chains from duel 3, so a Quick Duel set has at most three chain duels
  per player.

---

## 2. What stays as it is

**LOCKED and unchanged:** 21 + 8 deck; five picks of one from three distinct, never-before-offered
characters per set, private; exactly two magic per set, at most one per duel, each once per set,
consumed even when blocked; ATK, DEF, SPD; three stances; secret simultaneous commitment; the Duel
Power formula; the counter cycle as the default (see C-1); both fighters consumed; first to three
duel wins; Championship first to two sets; the event flow; no HP, rounds, initiative or dodge.
The +4 counter bonus and the tie-break (final SPD, then the alternating marker) stay PROVISIONAL.

**Implementation decisions kept:** D1–D11 of the master decision log; timing contract v2 for
`prototype-1` and `prototype-2`, forever; decks and rulesets pinned at match creation; server
authority over every outcome and random draw; the CPU information boundary (ADR-0003), revised
for private decks (C-6).

**Compatibility (APPROVED):** the expansion is a **new ruleset**. Matches pinned to `prototype-1`
or `prototype-2` keep their cards, rules, CPU strategy and stored format forever; golden files and
snapshot fixtures stay untouched; old matches are never reinterpreted with new definitions.

---

## 3. Conflicts and gaps found

All twenty are resolved by the decisions in 0.1 or by engineering; the decision review lists their
state.

| # | Finding | Resolution |
|---|---|---|
| C-1 | **Counter-cycle reversal events vs the LOCKED counter cycle.** The brief approves events that reverse the cycle; the master design and `CLAUDE.md` lock "Attack beats Speed; Speed beats Defense; Defense beats Attack". | Record a scoped exception: the cycle stays the LOCKED default; only a battlefield event may reverse it, for its own duel. Amend master 4.2 and `CLAUDE.md` rule 5 on approval. **Q-1** |
| C-2 | Duplicates were an open question (master 3.1, 18); the brief settles them. | "No duplicates" becomes LOCKED; update the decision register. |
| C-3 | The model allows several factions per character (`Set<String>`, master 3.1 "faction(s)"); 12 × 15 = 180 and faction-only magic assume one. | Exactly one faction per character in `expansion-1`, enforced by the content validator. The engine keeps the set type for old rulesets. **Q-2** |
| C-4 | `prototype-2` tiers are 2 → I and 3+ → II; the brief has I = 2, II = 3–4, III = 5. | No conflict for running matches: the new tiers exist only in the new ruleset. |
| C-5 | **Applied synergies reveal hidden roster information.** Today the duel log names the synergy and tier that applied. Under the new tiers, "tier III" tells the opponent that all five drafted fighters share a faction; a cross-faction synergy reveals at least two of each; a roster-based ability reveals its condition. The brief asks for no hidden-roster exposure in previews. | Treat it as part of the reveal: an applied synergy or ability reveals the condition it met (never which cards), and the rules text says so. Previews show only the viewer's own synergies. **Q-4** |
| C-6 | ADR-0003 lets the CPU read "the opponent's publicly known deck list", which is true only while everybody plays the same starter deck. | Custom decks are private; the CPU stops reading the opponent's deck and estimates from revealed cards and the public collection (new ADR). **Q-5** |
| C-7 | `CLAUDE.md`: "Character abilities stay infrastructure-only until the owner approves specific abilities." The brief approves one ability per character. | No conflict: the approval covers the rule, not the abilities. Each faction's abilities pass the content approval gate (section 19). |
| C-8 | Magic Seal is deferred until its interaction with protection, cancellation and consumption is designed; the brief approves magic suppression by events. | Section 7.4 defines suppression (suppressed magic is consumed; Spell Shield does not stop suppression). Magic Seal can return as one of the special events. |
| C-9 | Master 18: no explicit priority field, "add one only when a card needs it". | Keep it that way: conflicts are settled by phase rules (section 7.7), not per-card priorities. |
| C-10 | v2 protection matches the first eligible harmful effect in source order, planned before resolution. Effects triggered later in the duel (counter-based abilities) cannot be planned up front. | In contract v3 a protection charge is consumed by the first eligible harmful effect in *application* order. Contract v2 stays as it is for old rulesets. |
| C-11 | v2 orders effects of one phase by controller, player one first. With cross-fighter transformations (steal, equalize) and opposing effects on one fighter, the seat would decide outcomes. | Contract v3 orders by target fighter (own effects, then the opponent's) and resolves cross-fighter transformations simultaneously (section 7.3). |
| C-12 | Exactly two magic per set + faction-only magic: a drafted roster can have fewer than two compatible magic cards. | Selection never depends on the roster, so a valid deck can always continue (section 8.3). **Q-6** |
| C-13 | "Two random eligible distinct events": eligibility beyond "not the previous event" is undefined. | Eligible = in the pinned pool and not the event just active. No roster-based eligibility (it would leak private rosters). |
| C-14 | Score-based abilities in Championship: duel score or set score? | The current set's duel score. **Q-9** |
| C-15 | Spirit "effect redirection" and Celestial "purification" are faction themes outside both approved category lists. | Redirection becomes an interception effect, purification a protection variant (section 7.6). **Q-24** |
| C-16 | "Stat multiplication" and "no arbitrary cap" vs "prevent uncontrolled multiplication". | No global cap; structural limits instead: one multiplication per fighter stat per duel, a small set of factors, additive-only amplification (sections 6.5, 7.5). **Q-12** |
| C-17 | Master section 16 numbers milestones M0–M10 (M8 = decks + Championship + public PvE); the brief proposes 16 new milestones. | The roadmap numbers them E1–E16 and, on approval, replaces master M8–M10. |
| C-18 | Master 16 places deck building after accounts; the brief places it before. | Decks are kept in the browser until accounts exist; the server validates and pins them at match creation (TD-8). **Q-18** |
| C-19 | `GET /api/content/current` serves the shared starter deck; with custom decks it must serve the collection. | Versioned, cacheable content resource (TD-6); the starter deck stays available for `prototype-2`. |
| C-20 | `matches.mode` allows only `QUICK_DUEL` and `CHAMPIONSHIP` (V1 check constraint). | A new migration widens it for Draft Arena (and Practice if practice matches are ever stored). E9: not needed, since arena encounters are `QUICK_DUEL` matches linked to their run (V10, ADR-0011). |

---

## 4. Decks and the collection

### 4.1 Rules (APPROVED)

- A deck has exactly 21 unique characters and 8 unique magic cards; no duplicates.
- No restriction on faction composition.
- Every card is permanently available to every player: no unlocking, no pay-to-win.
- The backend validates a deck and pins its contents when a match starts.

### 4.2 Validation (ENGINEERING)

| Check | Result |
|---|---|
| 21 characters, 8 magic, no repeated id | error |
| every id exists in the ruleset the match will pin | error (an id retired by a later ruleset makes the deck invalid until edited) |
| faction magic without any character of that faction | warning |
| faction magic with only one or two characters of that faction | warning, with the chance of never being offered one (section 8.3) |
| fewer than two universal magic | warning |

Errors are player-reachable rule violations (`GameRuleException`, 422) with fixed client-safe
reasons such as `DECK_SIZE`, `DUPLICATE_CARD`, `UNKNOWN_CARD`. Warnings never block.

### 4.3 Card identity (ENGINEERING)

A card id is a stable identity across rulesets (existing conventions: `ninja_moon_veil`,
`flame-blade`, `blood-moon`, `ninja-pack`). A ruleset version decides what an id means; a deck is a
list of ids; a match pins the definitions. A rename keeps the id.

### 4.4 Privacy and storage

- **Deck lists are private** (APPROVED, **Q-5**): the opponent learns only revealed cards.
- **Before accounts** (APPROVED, TD-8, **Q-18**): decks live in the browser with an export/import
  code; the server stores no deck, only the snapshot a match pins. After accounts (E12) decks move to
  the server with ownership, and local decks can be imported.

---

## 5. Factions and characters

### 5.1 Factions

APPROVED: twelve factions with the identities below; factions specialize but do not own
mechanics exclusively; each faction offers several archetypes. The other two columns are
GUIDANCE.

| Faction | Identity (APPROVED) | Ability categories it leans on | Model features it needs |
|---|---|---|---|
| Ninja | speed, deception, ambushes, stance manipulation | stance manipulation, battle-order, stat-based, anti-counter | opponent stance changes, previous-fighter and duel-number conditions |
| Pirate | aggression, attack, stealing, disruption | stat manipulation, opponent-based, previous victory | `STAT_STEAL`, opponent reductions |
| Knight | defense, protection, resistance, formations | roster-based, passive, anti-counter | protection charges, `STANCE_LOCK`, roster counts |
| Mage | magic manipulation, transformations, negation | magic amplification, magic negation, stat manipulation | `AMPLIFY` own magic, `SUPPRESS` opposing magic, swap/convert |
| Samurai | precision, counters, stance mastery | counter-based, stance-based, anti-counter | `COUNTER_BONUS_CHANGE`, `STANCE_LOCK`, after-stance checkpoint |
| Demon | sacrifice, curses, high-risk power | stat manipulation, opponent-based, score-based | self-drawback with power, opponent reductions |
| Undead | attrition, defeated fighters, opponent weakening | previous defeat, score-based, roster-based | defeats count, scaled amounts, opponent reductions |
| Beast | pack combinations, strength, consecutive attacks | roster-based, battle-order, stance-based | roster counts, previous-stance condition |
| Celestial | blessings, purification, protection, comeback | score-based, previous defeat, passive | protection (purification), score conditions |
| Mech | adaptation, upgrades, stat conversion | stat manipulation, opponent-based, score-based | `STAT_CONVERT`, amounts scaled by duel number, reaction to the revealed opponent |
| Dragon | conditional power, battlefield dominance | event-based, stat-based, opponent-based | event conditions, thresholds, direct power |
| Spirit | illusions, stance disruption, effect redirection | stance manipulation, anti-counter, magic negation | `REDIRECT`, random stance changes, `STANCE_LOCK` |

"Illusions" is read as stance disruption and randomization; nothing hides or falsifies revealed
information (GUIDANCE).

**Coverage rule (GUIDANCE, PROVISIONAL):** each faction's 15 abilities use at least five of the
sixteen categories, and every category appears in at least three factions.

### 5.2 Character rules

- APPROVED: ATK, DEF and SPD each 1–10; stat total 15–22 according to ability strength; exactly one
  named ability, activated automatically.

  | Ability strength | Stat total (APPROVED guideline) |
  |---|---|
  | weak | 21–22 |
  | moderate | 19–20 |
  | strong | 17–18 |
  | exceptional | 15–16 |

- ENGINEERING: each character declares its strength; the validator rejects stats outside 1–10 or totals
  outside 15–22 and warns when the total does not match the declared strength.
- APPROVED (**Q-2**): every character belongs to exactly one faction.
- APPROVED (**Q-3**): an ability activates only in the duel in which its own fighter is committed. A
  drafted but unplayed or consumed fighter's ability does nothing. An ability may read previous duel
  results, previously played fighters, roster composition and the current score, but it creates no
  effect that persists into later duels (initially).
- APPROVED (**Q-20**): an ability has at most **two effect components**. A single atomic multi-stat
  effect (`MULTI_STAT_CHANGE`) counts as one component; activation conditions and checkpoints do not
  count. The effect architecture stays extensible; readable abilities come first.
- APPROVED (**Q-21**): the 21 existing characters are retained and rebalanced, with abilities; they
  keep their ids, names and factions; their expanded stats and abilities belong only to the new
  ruleset and its versioned development builds; historical rulesets and matches are preserved.
  Today's totals (Ninja 20–21, Pirate 19–21, Mage 18–20, Knight 18–20) all lie in 15–22; under the
  strength guideline the 21-total cards need weak abilities or lower stats (finding P2).

### 5.3 The sixteen ability categories (APPROVED) in the model

The categories are authoring and filter tags; behaviour comes only from conditions and effects
(section 6). Interpretation: GUIDANCE.

| Category | Meaning | Conditions and effects | Checkpoint |
|---|---|---|---|
| Passive | always on while committed | `ALWAYS` | reveal |
| Stance-based | depends on own stance | `OWN_SUBMITTED_STANCE` / `OWN_FINAL_STANCE` | reveal / after stances |
| Counter-based | own final stance counters | `COUNTERS_OPPONENT` | after stances |
| Anti-counter | opponent's final stance counters own | `COUNTERED_BY_OPPONENT`, e.g. cancel its bonus | after stances |
| Opponent-based | the revealed opponent | `OPPONENT_FACTION`, `OPPONENT_SUBMITTED_STANCE`, base stats, magic committed | reveal |
| Stat-based | stat thresholds and comparisons | `STAT_COMPARE` (base or current values) | reveal (base) / after stats (current) |
| Stat manipulation | beyond additive changes | swap, convert, steal, multiply, equalize | reveal |
| Stance manipulation | changes or locks stances | `FORCE_STANCE`, `RANDOMIZE_STANCE`, `STANCE_LOCK` | reveal |
| Magic amplification | strengthens own committed magic | `AMPLIFY` own magic | reveal |
| Magic negation | stops opposing magic | `SUPPRESS` opposing magic | reveal (source control) |
| Roster-based | own drafted roster, consumed fighters included | `ROSTER_FACTION_COUNT`, `ROSTER_DISTINCT_FACTIONS` | reveal |
| Battle-order | own previous fighters this set | `PREVIOUS_OWN_FIGHTER_FACTION`, `PREVIOUS_OWN_STANCE` | reveal |
| Previous victory | own previous duel won | `PREVIOUS_OWN_RESULT(WON)` | reveal |
| Previous defeat | own previous duel lost | `PREVIOUS_OWN_RESULT(LOST)` | reveal |
| Score-based | current set score | `SCORE_STATE`, win counts, scaled amounts | reveal |
| Battlefield event-based | the active event | `EVENT_IS`, `EVENT_CATEGORY`, `EVENT_TAG` | reveal |

Momentum, previous victories, previous defeats and consecutive attacks are expressed **only** as
these battle-history activation conditions of the fighter being played (owner, 2026-12-06): for
example "if your last two duels were won" is `OWN_CONSECUTIVE_RESULTS(WON, AT_LEAST, 2)`, and
"consecutive attacks" is `OWN_CONSECUTIVE_STANCES(ATTACK, AT_LEAST, n)`. No ability stores a value,
counter or effect that carries from one duel into a later one (Q-3).

Conditions about previous duels are false in duel 1 of a set; history resets between sets
(APPROVED for battle order; for score by Q-9; applied to every history condition, so each set
plays alike).

---

## 6. Effect model v3 (ENGINEERING, within the approved direction: declarative, validated content)

### 6.1 Principles

- One declarative vocabulary for every source: magic, events, roster and battle-order synergies,
  abilities (APPROVED: reusable, composable definitions).
- Typed conditions and typed effects only: no scripting language, no free arithmetic (keeps
  decision D5).
- Content is data, validated when loaded; rules text is generated from the structure so the text
  and the behaviour cannot disagree (TD-1, TD-2).

### 6.2 Shape of a source

```
id, name, kind            EVENT | ROSTER_SYNERGY | BATTLE_ORDER_SYNERGY | CHARACTER_ABILITY | MAGIC
faction                   magic only, optional: usable only by fighters of this faction
category tags             for filters and coverage, never for behaviour
unsuppressible            optional declared flag, rare and reported per wave (section 7.4)
clauses (1..n)
  checkpoint              REVEAL | AFTER_STATS | AFTER_STANCES
  condition               a tree of ALL_OF / ANY_OF / NOT over leaf conditions; default ALWAYS
  effects                 an ordered list of typed effects (each one an effect component)
```

Today's `AbilityDefinition(condition, effects)` is one `REVEAL` clause, and today's magic, events
and synergies are one clause with `ALWAYS`, so existing content maps one to one.

For a character ability, the effect components of all its clauses together number at most two
(Q-20); for example one clause with two components, or two clauses with one component each.

ILLUSTRATIVE (shape only; names, stats and `N` are not content):

```json
{
  "id": "samurai_example", "name": "Example Duelist", "faction": "Samurai",
  "stats": { "attack": 7, "defense": 6, "speed": 6 }, "strength": "MODERATE",
  "ability": {
    "name": "Perfect Counter", "categories": ["COUNTER_BASED"],
    "clauses": [ {
      "checkpoint": "AFTER_STANCES",
      "condition": { "kind": "COUNTERS_OPPONENT" },
      "effects": [ { "kind": "COUNTER_BONUS_CHANGE", "target": "SELF", "amount": "N" } ]
    } ]
  }
}
```

### 6.3 Conditions

| Condition | Reads | Checkpoints | Today |
|---|---|---|---|
| `ALWAYS` | — | any | exists |
| `OWN_SUBMITTED_STANCE(s)` | own submitted stance | any | exists (`WhenSubmittedStance`) |
| `EVENT_IS(id)`, `EVENT_CATEGORY(c)`, `EVENT_TAG(t)` | active event (true even if its effects are suppressed) | any | `EVENT_IS` exists (`WhenEvent`) |
| `OPPONENT_FACTION(f)` | revealed opposing fighter | any | exists (`WhenOpponentFaction`) |
| `OWN_FIGHTER_FACTION(f)` | own committed fighter (for magic and event clauses) | any | new |
| `OPPONENT_SUBMITTED_STANCE(s)` | revealed opposing stance | any | new |
| `OWN_FINAL_STANCE(s)`, `OPPONENT_FINAL_STANCE(s)` | stances after the stance phase | after stances | new |
| `COUNTERS_OPPONENT`, `COUNTERED_BY_OPPONENT` | final stances under the duel's active cycle | after stances | new |
| `STAT_COMPARE(subject, stat, basis, comparator, value or other fighter)` | `BASE` printed stats, or `CURRENT` values | base: any; current: after stats or later | new |
| `ROSTER_FACTION_COUNT(faction or OWN_FACTION, comparator, n)`, `ROSTER_DISTINCT_FACTIONS(comparator, n)` | own drafted roster | any | new |
| `PREVIOUS_OWN_FIGHTER_FACTION(f)`, `PREVIOUS_OWN_STANCE(s)`, `PREVIOUS_OWN_RESULT(WON or LOST)` | own history this set (final stances) | any | new |
| `OWN_CONSECUTIVE_RESULTS(WON or LOST, comparator, n)`, `OWN_CONSECUTIVE_STANCES(s, comparator, n)` | own most recent duels this set, counted backwards until the first that differs | any | new |
| `OPPONENT_PREVIOUS_FIGHTER_FACTION(f)` | the opponent's revealed history | any | new |
| `SCORE_STATE(BEHIND, LEVEL, AHEAD)`, `OWN_WINS(cmp, n)`, `OPPONENT_WINS(cmp, n)`, `DUEL_NUMBER(cmp, n)` | current set | any | new |
| `OWN_MAGIC_COMMITTED(category?)`, `OPPONENT_MAGIC_COMMITTED(category?)` | revealed magic | any | new |

**Forbidden by the validator:** any condition that reads the opponent's unrevealed roster, draft,
magic selection or deck list, and any condition on a random outcome.

### 6.4 Effects

| Effect | Parameters | Phase | Harmful (protection-eligible) when | Today |
|---|---|---|---|---|
| `STAT_CHANGE` | target, stat, amount (optionally scaled) | additive | negative on the opponent | exists |
| `POWER_CHANGE` | target, amount (optionally scaled) | power | negative on the opponent | exists |
| `SWAP` | target, two stats | transformation | target is the opponent | exists |
| `SHIELD` | charges (default 1), kinds (default all eligible) | interception | never | exists (one charge, all kinds) |
| `FORCE_STANCE` | target, stance | stance | target is the opponent | exists |
| `RANDOMIZE_STANCE` | target | stance | target is the opponent | exists |
| `CANCEL_COUNTER_BONUS` | target | counter | target is the opponent | exists |
| `MULTI_STAT_CHANGE` | target, an amount per stat (two or three stats) — one atomic component | additive | any negative amount on the opponent | new |
| `STAT_CONVERT` | target, from, to, amount or `ALL` | transformation | target is the opponent | new |
| `STAT_STEAL` | stat, amount (from the opponent to own fighter) | transformation (cross-fighter) | always | new |
| `STAT_MULTIPLY` | target, stat, factor ∈ {×0.5, ×1.5, ×2} | transformation | target is the opponent | new |
| `STAT_EQUALIZE` | stat, mode: `OWN_TO_OPPONENT`, `BOTH_TO_LOWER`, `BOTH_TO_AVERAGE` | transformation (cross-fighter) | modes that can lower the opponent | new |
| `STANCE_LOCK` | own fighter | interception | never | new |
| `COUNTER_BONUS_CHANGE` | target, amount | counter | negative on the opponent | new |
| `COUNTER_CYCLE_REVERSE` | — (events only) | counter rules | never (events are never eligible) | new |
| `SUPPRESS` | scope, reach (section 7.4) | source control | handled by source control, not by `SHIELD` | new |
| `AMPLIFY` | scope: own magic, own ability or own synergies; amount | amplification | never | new |
| `REDIRECT` | charges (default 1), kinds | interception | never | new |
| `RANDOM_ONE_OF` | listed outcomes (public in the card text); drawn during resolution, after both commitments (Q-13) | per chosen outcome | per chosen outcome | new |

Targets: `SELF` and `OPPONENT` relative to the controller; for events `ALL_FIGHTERS` and
`FACTION_FIGHTERS(f)` (existing). A cross-faction synergy gives effects to the owner's fighter only
if it belongs to one of the two factions, each faction with its own effect list.

Events and the controller's own effects are never protection-eligible (decision D6, kept).

### 6.5 Amounts and rounding (APPROVED where marked; otherwise ENGINEERING)

- Integers only. A scaled amount is `base + perUnit × count`, where count is one of: own wins, own
  defeats, opponent wins, duel number − 1, own roster count of a faction, own distinct factions.
  The game structure bounds every count (at most 4 or 5).
- APPROVED (**Q-12**): `STAT_MULTIPLY` uses ×0.5, ×1.5 or ×2 and rounds down; **at most one
  multiplication per fighter stat per duel**. When several multiplications target the same fighter
  stat, the first in the order of 7.3 applies (event, then the fighter's own controller, then the
  opponent; never player one first); the others are logged as having no effect.
- `BOTH_TO_AVERAGE` rounds down.
- **Stat floor (LOCKED rule kept):** additive modifiers are summed and floored at 0 once, as today.
  The new transformations never create a negative value of their own: `STAT_STEAL` and
  `STAT_CONVERT` move at most what the stat holds, a multiplication of a non-negative value stays
  non-negative, and simultaneous cross-fighter losses on one stat are capped at the value it held
  (7.3). This is a bound on the new effects, not a change of the floor rule.
- No global cap on stats or Duel Power (APPROVED: stacking allowed initially). Magnitudes are kept
  in check by authoring budgets and simulation gates (section 17).

---

## 7. Resolution contract v3 (APPROVED principles: Q-10 to Q-13, Q-24, Q-25, no seat advantage; phase details ENGINEERING)

### 7.1 Scope

Contract v3 applies only to rulesets that declare it (`expansion-1` onwards). `prototype-1` and
`prototype-2` resolve with contract v2, unchanged byte for byte (golden files, TD-4).

### 7.2 Phases

| # | Phase | What happens | vs v2 |
|---|---|---|---|
| R0 | Validate and reveal | legality, including faction magic (section 8.2); both choices revealed | faction check new |
| R1 | Collect sources | the event; per side: highest faction tier, at most one cross-faction synergy, a chain if eligible else a two-fighter pair, the committed fighter's ability, committed magic | cross-faction and chains new |
| R2 | Source control | every `SUPPRESS` clause whose reveal-time condition holds applies, all at once (7.4) | new |
| R3 | Amplification | surviving `AMPLIFY` clauses raise amounts of surviving own sources once (7.5) | new |
| R4 | Reveal clauses | conditions of surviving reveal clauses evaluated; protection, redirect and lock set up | protection timing changed (C-10) |
| R5 | Additive | stat changes summed per stat, then floored at 0 once | as v2 |
| R6 | Transformations | single-fighter (swap, convert, multiply), then cross-fighter (steal, equalize) | 4 kinds new |
| CP1 | After-stats clauses | conditions on current stats; may only produce stance, counter or power effects | new |
| R7 | Stances | forced and random changes, the last one applied counts; a lock blocks opposing changes | lock new |
| CP2 | After-stances clauses | counter and anti-counter conditions; may only produce counter or power effects | new |
| R8 | Counter rules | the active cycle (reversed if a surviving event says so), who counters, cancellations, bonus changes | reversal and changes new |
| R9 | Power | final stats + final stance stat + counter bonus (rules value + changes) + direct modifiers | as v2 |
| R10 | Compare | higher wins; ties by final SPD, then the priority marker | as v2 |

### 7.3 Order within a phase

- Effects on one fighter apply in this order: **neutral (event), then the fighter's own controller,
  then the opposing controller**; within a group by source type (roster synergy, battle-order
  synergy, event, ability, magic), source id, then printed order. This keeps v2's source-type order
  but removes the player-one-first rule, so the seat never decides an outcome (C-11).
- **Cross-fighter transformations** (steal, equalize) are simultaneous: each reads the stats as they
  stood after the single-fighter transformations; one controller's effects use a running budget so a
  fighter never gives up more than it held; the deltas of both controllers are added, and the total
  loss of a stat is capped at the value it held before this step (the bound of 6.5).
- Effects produced at CP1 and CP2 join their phase in the same order.
- Never input, collection or database order (existing rule).

### 7.4 Source control: suppression (APPROVED, Q-10 and Q-25)

Applies only to contract v3. `prototype-1` and `prototype-2` have no suppression and keep resolving
exactly as today.

**Terms.**

- *Candidate sources:* everything collected in R1: the event, each side's roster and battle-order
  synergies, both committed fighters' abilities, both committed magic cards.
- *Suppression clause:* a clause with a `SUPPRESS` effect. Its condition may only use the reveal
  checkpoint.
- *Scope:* what a suppression targets: the opposing magic, the opposing ability, the opposing roster
  synergies, the opposing battle-order synergy, or the event; for events also all magic, all
  abilities or all synergies on both sides.
- *Reach* (event suppression only): `OWN_FIGHTER` or `DUEL` (below).
- *Unsuppressible:* a flag declared on a source definition. Never an effect, so it cannot itself be
  suppressed or granted during a duel.

**The six priority rules (APPROVED):**

1. An unsuppressible source is never suppressed.
2. Suppression is decided before amplification and before any other effect of the duel.
3. All suppressions happen at the same moment: a suppressed source's own suppressions still apply,
   so two sources that suppress each other are both suppressed.
4. Suppressed magic is still consumed.
5. Protection (Spell Shield and its variants) does not stop suppression.
6. An event whose effects are suppressed is still the active event for event-based conditions.

**The R2 procedure** (one pass, no repetition):

1. Evaluate the condition of every suppression clause of every candidate source, once, against the
   revealed state. Whether its own source will be suppressed does not matter (rule 3).
2. Each clause whose condition holds becomes an *active suppression*. Determine its targets among
   the candidates by scope and side.
3. A target that is unsuppressible stays (rule 1); the log says that the suppression was ignored and
   why.
4. Every other target is suppressed. A source hit by several active suppressions is suppressed once;
   the log names all of them.
5. A suppressed source contributes nothing else to the duel: no stat, transformation, stance, counter,
   power, protection, redirect or amplification effect, and none of its later checkpoints are
   evaluated. Its suppression clauses have already acted in step 1.

**Event suppression.**

- Reach `OWN_FIGHTER`: the event's effects on the suppressor's fighter are removed; its effects on
  the other fighter and its duel-wide rules (for example counter-cycle reversal) stay.
- Reach `DUEL`: the event has no effects at all in this duel, rule changes included.
- In both cases the event remains the active event: it stays on screen, and conditions that ask which
  event is active still see it (rule 6).
- An event that suppresses magic, abilities or synergies does so for both sides alike.

**Interaction with amplification.** Amplification (R3) only sees sources that survived R2. An
amplifier whose own source is suppressed does nothing; a suppressed source cannot be amplified;
amplification never changes what a suppression does (suppression has no amount), and it cannot
prevent suppression.

**Interaction with protection and redirection.** `SHIELD` and `REDIRECT` act on atomic effects (7.6),
after R2; they neither stop nor redirect a suppression (rule 5). A shield or redirect printed on a
suppressed source is never granted.

**Consumption.** Committed magic that is suppressed or blocked during combat is consumed when the
duel resolves, exactly as blocked magic is today (rule 4). A submission refused as invalid consumes
nothing (existing rule).

**Refusing magic that is certain to be suppressed (APPROVED, Q-25).** At submission the server
refuses a magic card when public information and the player's own submission alone guarantee that
the card will be entirely suppressed: the active event suppresses it unconditionally, or under a
condition decided only by the public event and the player's own fighter, stance and magic. The check
respects bypass and immunity (an unsuppressible card is never refused). It never uses the opponent's
private information, and a suppression that depends on the opponent's choices does not count as
certain. The refusal is a client-safe rule violation (code `MAGIC_SUPPRESSED_BY_EVENT`, 422) that
names the event; nothing is consumed. Unexpected suppression or blocking during combat still
consumes the committed magic.

**Unsuppressible sources.** Declared on the definition, shown in the generated rules text ("cannot
be suppressed"), counted by the validator and listed in every wave report so their number stays
small. PROVISIONAL guideline: only where suppression would make a card meaningless.

**The log.** Every interaction leaves a step: *suppression activated* (source, clause, scope),
*source suppressed* (target and every suppressing source), *suppression ignored* (target,
unsuppressible), *event effects removed for one fighter* (reach `OWN_FIGHTER`), and, at resolution,
the consumption of suppressed magic. The explanation timeline shows them before any stat change, in
this order.

### 7.5 Amplification

- Targets only the controller's own sources: own magic, own ability, own synergies.
- Adds its amount to every numeric amount of the targeted source **that benefits the controller**
  (positive on the own fighter, negative on the opponent), including scaled bases, steal and convert
  amounts and counter-bonus changes. Drawbacks are not amplified; stance, swap and multiplication
  factors are not affected.
- Amplifiers are never amplified. Several amplifiers on one source add up. No multiplicative
  amplification in `expansion-1`.

### 7.6 Interception: lock, protection, redirection

When an atomic effect is about to apply to a fighter, in this order:

1. **Stance lock:** an opposing stance change on a locked fighter is negated. Event stance changes
   still apply (events are never intercepted, D6).
2. **Protection (`SHIELD`):** a charge is consumed by the first eligible harmful opposing effect in
   application order (C-10); the effect is negated and logged; committed magic is still consumed.
3. **Redirection (`REDIRECT`, APPROVED, Q-11):** an eligible harmful opposing effect that was not
   negated is turned on the fighter of the side that controls it. It applies at the position the
   original would have taken. For eligibility it counts from then on as controlled by the redirecting
   side, so the new target's protection blocks it if eligible. It can never be redirected again, and
   it never activates its source a second time. The log keeps its **original provenance** (source,
   controller, original target) together with the redirecting source.

Purification (Celestial, APPROVED, **Q-24**) is a protection variant (more charges, or a kind filter
such as stat reductions). It prevents eligible harmful effects; it never removes an effect already
resolved, and it needs no additional resolution pass.

### 7.7 Contradictory effects

| Situation | Rule |
|---|---|
| two stance changes on one fighter | the last applied counts (v2) |
| stance change vs lock | the lock negates opposing changes |
| counter-bonus cancellation vs bonus change | cancellation wins |
| two counter-cycle reversals | a reversal is a state, not a toggle: one or more means reversed |
| suppression vs an unsuppressible source | the source is not suppressed |
| mutual suppression | both apply |
| a second multiplication of one fighter stat | no effect, logged |
| amplifying an amplifier | no effect |
| redirecting a redirected effect | impossible |
| protection and redirect both available | protection first |
| a transformation would make a stat negative | impossible: bounded (6.5) |
| event suppressed for one fighter vs a duel-wide rule change | the rule change stays |
| event-based condition while the event's effects are suppressed | the event is still active: the condition holds |

### 7.8 Termination and determinism guarantees

1. A fixed sequence of phases; every clause is evaluated exactly once, at its checkpoint; every
   source activates at most once per duel. No "whenever" triggers.
2. A clause may only produce effects of phases after its checkpoint (rejected by the validator
   otherwise); no effect creates clauses or reruns a phase.
3. Source control and amplification are evaluated once each; amplifiers are not amplified.
4. An effect is redirected at most once; protection and redirect charges are finite; a fighter stat is
   multiplied at most once.
5. Every random draw comes from the injected `RandomSource` in a fixed order, only during resolution
   after both players have committed (Q-13); it is recorded in the log and persisted with the
   resolution. Views, reloads, reconnects, retried commands and replays read the record and never
   re-roll.

So the work per duel is bounded by the number of clauses and effects, and the same inputs and random
stream always give the same resolution.

### 7.9 The duel log

New step kinds (ENGINEERING): source suppressed, source amplified, clause triggered, effect redirected,
stance change blocked by lock, stat converted, stat stolen, stat multiplied, stats equalized,
counter cycle reversed, counter bonus changed, random outcome, plus the existing kinds. Every step
names its source.

The shared log holds only what the reveal exposes (C-5). Explanations for the owner alone, such as
"your ability's condition was not met", are built into the owner's view, never into the shared log
(TD-6).

---

## 8. Magic

### 8.1 Rules (APPROVED)

- 60 cards: 24 universal, 36 faction (3 per faction).
- A faction card can only be used with a committed fighter of that faction.
- The eight current cards (Flame Blade, Iron Fortress, Lightning Dash, Mirror Curse, Weakening
  Curse, Armor Shatter, Time Snare, Spell Shield) are retained and rebalanced as universal cards.
  APPROVED (**Q-22**): Dual Momentum and Winter's Grasp stay retired from the existing rulesets; they
  may be considered among the 16 new universal cards, subject to balance and content approval.

### 8.2 Using faction magic (APPROVED rule; ENGINEERING details)

Checked at submission: a mismatch is a rule violation (new code `MAGIC_FACTION_MISMATCH`, 422) and
consumes nothing. The duel screen disables cards the chosen fighter cannot use; the CPU never
proposes them. No effect changes a fighter's faction.

### 8.3 Selecting magic when the roster has few compatible cards (APPROVED, **Q-6**)

**Problem.** A deck may hold faction magic whose faction is missing from the drafted roster, or
whose only fighter is already consumed.

**Rule:** selection never depends on the roster. The player always selects exactly two of
the eight (LOCKED count kept); a card nobody in the roster can use is legal but dead. Magic in a
duel is optional, so **a valid deck can always continue**: no stuck state exists.

Supporting measures: the selection screen shows, per card, how many drafted fighters can use it and
marks dead cards; the deck builder warns early (section 4.2), quoting the chance of being offered at
least one fighter of a faction that has *k* characters in the deck (15 of 21 cards are offered per
set):

| *k* characters of the faction | 1 | 2 | 3 | 4 |
|---|---|---|---|---|
| chance at least one is offered | 71.4 % | 92.9 % | 98.5 % | 99.7 % |

The chance is 1 − C(21 − *k*, 15) / C(21, 15), rounded to one decimal. (Corrected 2026-12-07: the
value for *k* = 4 was printed as 99.8 %; the exact value is 1 − 136/54264 ≈ 99.749 %. A numerical
correction only; no rule changed.)

Alternatives considered: (B) a deck rule of at least two universal magic cards: safe, but a deck
restriction the brief did not ask for; keep it in reserve if playtests show frequent dead
selections. (C) selecting fewer than two when fewer are usable: contradicts the APPROVED "exactly
two"; rejected.

### 8.4 The twenty categories (APPROVED) in the model

| Category | Model | Category | Model |
|---|---|---|---|
| stat enhancement | `STAT_CHANGE` + own | magic protection | `SHIELD` |
| stat reduction | `STAT_CHANGE` − opponent | ability suppression | `SUPPRESS` opposing ability |
| multi-stat enhancement | several `STAT_CHANGE` | ability amplification | `AMPLIFY` own ability |
| direct power increase | `POWER_CHANGE` + own | stance manipulation | `FORCE_STANCE` |
| direct power reduction | `POWER_CHANGE` − opponent | random stance manipulation | `RANDOMIZE_STANCE` |
| stat swapping | `SWAP` | counter enhancement | `COUNTER_BONUS_CHANGE` + own |
| stat conversion | `STAT_CONVERT` | counter cancellation | `CANCEL_COUNTER_BONUS` |
| stat stealing | `STAT_STEAL` | synergy amplification | `AMPLIFY` own synergies |
| stat multiplication | `STAT_MULTIPLY` | event suppression | `SUPPRESS` event |
| stat equalization | `STAT_EQUALIZE` | conditional effects | any effects behind a condition |

### 8.5 Authoring budget (PROVISIONAL, for first drafts only)

Anchored on today's cards: one magic card is worth about +3 to one stat, which is 3–6 Duel Power
depending on the stance. Conditional cards may exceed the anchor in proportion to how rarely their
condition holds; faction cards may be somewhat stronger than universal ones because they are
harder to use. Every value is proposed per wave and approved by the owner (section 19).

---

## 9. Roster synergies

### 9.1 Faction tiers (APPROVED)

Tier I with 2 drafted fighters of the faction, tier II with 3–4, tier III with 5. Only the highest
tier applies; consumed fighters count; active for the whole set. As today, a faction synergy
applies to the owner's committed fighter of that faction.

### 9.2 Cross-faction synergies (APPROVED)

24 synergies; each faction has 4 partners; active when at least two drafted fighters of each of the
two factions are in the roster; bonuses only for fighters of the two factions; they stack with
faction tiers; no three-faction synergies. ENGINEERING shape: an id, a name, the two factions and an
effect list per faction. The validator checks that every pair is unique and every faction has
exactly four partners.

### 9.3 Partnership map (APPROVED, Q-7, 2026-12-06)

Four partners per faction, 24 unordered partnerships for cross-faction roster synergies, the same 24
in both directions as the 48 directed battle-order pairs, Ninja–Pirate and Knight–Mage kept. The
other 22 were chosen so that one faction supplies what the other uses. The effects of each
partnership are content, approved with their wave.

| # | Partnership | Why they complement each other | State |
|---|---|---|---|
| 1 | Ninja – Pirate | speed and ambushes open the way for aggression; raiders | kept (exists in `prototype-2`) |
| 2 | Knight – Mage | protection shelters spellcasting; magic reinforces formations | kept (exists in `prototype-2`) |
| 3 | Ninja – Samurai | Ninja stance manipulation sets up Samurai counters | approved |
| 4 | Ninja – Spirit | deception and illusions: both disrupt the opponent's stance | approved |
| 5 | Ninja – Demon | ambushes deliver curses; speed offsets Demon drawbacks | approved |
| 6 | Pirate – Undead | stealing and attrition: both weaken the opponent | approved |
| 7 | Pirate – Beast | aggression and raw strength; consecutive attacks | approved |
| 8 | Pirate – Mech | stolen stats converted by Mech | approved |
| 9 | Knight – Celestial | protection and blessings: the defensive comeback core | approved |
| 10 | Knight – Samurai | "Defense beats Attack" meets counter mastery | approved |
| 11 | Knight – Dragon | formations hold while Dragons dominate | approved |
| 12 | Mage – Spirit | magic negation and effect redirection: control of opposing effects | approved |
| 13 | Mage – Mech | transformations and stat conversion: a stat-manipulation engine | approved |
| 14 | Mage – Demon | amplified magic fuelled by sacrifice | approved |
| 15 | Samurai – Dragon | precision and conditional power: both reward meeting conditions | approved |
| 16 | Samurai – Celestial | Celestial protection lets Samurai commit to counter stances | approved |
| 17 | Demon – Undead | curses and attrition; defeated fighters feed sacrifice | approved |
| 18 | Demon – Dragon | high-risk and conditional power: the burst pairing | approved |
| 19 | Undead – Spirit | defeated fighters and disruption: attrition that confuses | approved |
| 20 | Undead – Mech | both grow over the set (defeats, duel number) | approved |
| 21 | Beast – Dragon | strength and battlefield dominance | approved |
| 22 | Beast – Celestial | pack strength sustained by comeback blessings | approved |
| 23 | Beast – Mech | consecutive attacks and upgrades: momentum over the set | approved |
| 24 | Celestial – Spirit | purification and redirection: protective control | approved |

Resulting partners per faction (each exactly four):

| Faction | Partners |
|---|---|
| Ninja | Pirate, Samurai, Spirit, Demon |
| Pirate | Ninja, Undead, Beast, Mech |
| Knight | Mage, Celestial, Samurai, Dragon |
| Mage | Knight, Spirit, Mech, Demon |
| Samurai | Ninja, Knight, Dragon, Celestial |
| Demon | Ninja, Mage, Undead, Dragon |
| Undead | Pirate, Demon, Spirit, Mech |
| Beast | Pirate, Dragon, Celestial, Mech |
| Celestial | Knight, Samurai, Beast, Spirit |
| Mech | Pirate, Mage, Undead, Beast |
| Dragon | Knight, Samurai, Demon, Beast |
| Spirit | Ninja, Mage, Undead, Celestial |

Deliberately not partners: Celestial with Demon or Undead (opposed identities). The two directions of
a partnership are separate battle-order pairs and may have different effects (A → B is not B → A).

### 9.4 Stacking and previews

The strongest roster stack on one fighter is tier II plus one cross-faction synergy (section 1);
authoring budgets assume it. Previews in the draft and duel screens and in the deck builder show
only the viewer's own synergies; the opponent's synergies become known only when they apply (C-5).

---

## 10. Battle-order synergies

**APPROVED:** 12 same-faction pairs (for example Ninja → Ninja), 48 directed cross-faction pairs (4
outgoing per faction), 24 three-fighter chains. Order matters. The previous fighters count
whatever their result. A chain uses the same player's fighters of the current and the two previous
duels of the set. An eligible chain **replaces** the two-fighter bonus of the current duel, it does
not stack. Effects last the current duel only. History resets between sets. No four- or five-fighter
chains. Inspectable in the deck builder and during combat.

**Pairs (Q-7, APPROVED structure):** the 48 directed cross-faction pairs are the 24 partnerships of
9.3 in both directions; the 12 same-faction pairs are A → A for every faction.

**Chains (Q-8, APPROVED):**

- Exactly 24 chains, each defined explicitly. No chain or synergy is generated for other sequences.
- Three patterns are allowed: same faction (Samurai → Samurai → Samurai), two factions
  (Mage → Spirit → Mage), three factions (Ninja → Pirate → Samurai). A chain does not have to follow
  partnerships.
- A chain matches when the same player's fighters of the two previous duels of the set and of the
  current duel have its three factions in its order, whatever those duels' results.
- A qualifying chain **replaces** the two-fighter bonus of the current duel (for example the
  Samurai → Samurai pair inside Samurai → Samurai → Samurai). If no pair exists for the last two
  factions, nothing is replaced and the chain simply applies.
- ENGINEERING: chains are unique, so at most one matches; a chain should be worth more
  than the pair it replaces (validator warning); the mix of patterns is chosen with each wave's
  content and approved with the wave, aiming at every faction taking part in several chains.

The "battle-order" ability category is a separate source: an ability conditioned on the previous
fighter stacks with a pair or chain.

During combat the player sees which of their remaining fighters would complete a pair or chain;
the opponent's possible combinations are not shown (their roster is private).

---

## 11. Battlefield events

**APPROVED:** 36 events (8 universal stat, 12 faction-specific, 10 special mechanic, 6 high-risk);
the five current events retained and rebalanced; events may change stats, transform, apply
conditional effects, suppress magic, abilities or synergies, modify counters, reverse the counter
cycle, and use controlled random effects; each lasts one duel; duel 1 of a set draws at random;
after every non-final duel the previous loser chooses between two distinct random eligible events,
never the event just active; older events may return; events are not part of decks; distinctive
arena visuals and sound later.

**Where the current five belong (GUIDANCE):** Blood Moon and Heavy Fog are universal stat events;
Knight's Kingdom and Wind Festival faction events; Chaotic Battlefield a special mechanic event.

**Rules:**

- APPROVED (**Q-14**): exactly one faction event per faction. An event may strengthen one faction and
  weaken another, as Knight's Kingdom does, but this is used sparingly and its fairness is checked by
  simulation.
- ENGINEERING: eligible = the pinned pool minus the event just active (C-13; the LOCKED offer rule
  unchanged).
- Counter-cycle reversal only for events, only for their duel (C-1, **Q-1**, approved).
- **Controlled randomness (APPROVED, Q-13):** the event and all its rules, including every possible
  random outcome and its chance, are public before players choose their fighters, stances and magic.
  The random outcome itself (a random stance change, a random stat swap, a random power modifier and
  the like) is drawn by the server only during resolution, after both players have committed.
  `RANDOM_ONE_OF` lists its outcomes in the card text, equally likely unless printed otherwise. Every
  outcome is recorded in the duel log and stored with the resolution: reloading, reconnecting,
  retrying a command or replaying a duel never re-rolls it. The same holds for random effects of
  magic and abilities.
- Suppression by an event is symmetric, both sides alike (section 7.4).
- High-risk events are measured for swing and for the chooser's win rate (P8), and checked for
  deliberate-loss exploits together with previous-defeat and comeback abilities.
- Events carry categories and tags for event-based conditions.

---

## 12. CPU opponents

**E7 approval (owner, 2026-12-13):** E7 is approved: the 30 `cpu2` strategies (five difficulties ×
six personalities, including the refined Expert, decision E7-D13) and the 24 CPU decks of
`dev-e5-wave4` as development content, subject to future comprehensive balancing. The remaining
limitations and the E7/E10 backlog are in `docs/expansion/cpu/balance-backlog.md`; the decisions are
in 0.1 and in `docs/expansion/decision-review.md`.

### 12.1 Approved scope

Five difficulties (Beginner, Easy, Normal, Hard, Expert); 24 prebuilt CPU decks under the normal
deck rules; six personalities (Aggressive, Defensive, Tactical, Combo Specialist, Gambler,
Adaptive); the player selects or randomizes them; difficulty comes from better decisions, never
from bonuses; the CPU never reads unrevealed opponent information but may use public information,
revealed history, likely opponent choices and simulated futures; Java heuristics, legal-action
scoring, lookahead and simulation; no external AI service; tested for decision quality, difficulty
progression, latency, fairness and reproducibility.

### 12.2 Difficulty ladder (ENGINEERING within the approved scope)

| Difficulty | How it decides |
|---|---|
| Beginner | legal choices with light preferences (stat total, a fitting stance); magic rarely; random event choice |
| Easy | greedy own power for its own fighter; ignores counters and the opponent |
| Normal | heuristic scoring of every legal action against a uniform guess of the opponent (successor of `weighted-v1`); synergy-aware draft |
| Hard | opponent model from revealed history and public information (stance tendencies, likely fighters given the revealed factions); scores each action with the real duel engine against sampled opponent actions; plans pairs, chains and magic timing |
| Expert | Hard plus lookahead over the rest of the set: samples hidden opponent rosters consistent with what was revealed, simulates the remaining duels, and plays a **mixed** stance strategy (a deterministic best response in a simultaneous game can be exploited) |

Personalities are weight profiles over the same scoring (Aggressive: attack stance and offensive
magic; Defensive: defense and protection; Tactical: counter prediction and event choice; Combo
Specialist: synergies, chains, amplification; Gambler: high-variance choices and high-risk events;
Adaptive: shifts weights with the opponent's revealed tendencies). A personality changes the style,
never the difficulty tier: tests check that the ladder order holds for every personality.

### 12.3 Information boundary (APPROVED, Q-5; new ADR replacing parts of ADR-0003)

CPU contexts may hold: the CPU's own deck, offers, picks, roster, magic selection and history; the
public collection of the pinned ruleset; the active event and event offers; the score; the
opponent's revealed fighters, stances, magic and triggered effects. They never hold the opponent's
deck list (once decks are private, **Q-5**), draft offers, picks, roster, magic selection or pending
submission. Contexts are still built only in `CpuTurns`, and the CPU still commits before the human
can submit. Expert's sampling draws hidden rosters from the public collection, weighted by what was
revealed, never from the opponent's real roster.

### 12.4 Reproducibility, latency and versioning (ENGINEERING)

- All CPU randomness from the injected `RandomSource`; simulation budgets are fixed iteration
  counts, never wall-clock time. With a controlled, seeded `RandomSource` (tests, simulations, the
  Duel Lab) a seed reproduces every decision. Production matches draw from the server's secure
  random source and are not replayable from a seed, by design; their decisions are stored with the
  match instead, so reloads, retries and later code never change them.
- A strategy id names difficulty, personality and version (for example `cpu2-expert-tactical`, within
  the 40-character column) and is pinned per match; `weighted-v1` stays for old matches.
- **Strategy versioning (APPROVED, owner 2026-12-13):** all 30 `cpu2` strategies are frozen from E7's
  approval, pinned by `golden/cpu2-dev-e5-wave4-decisions.txt`. A future behavioural change is a new
  strategy version (for example `cpu3-…`) that new matches can choose. A pinned strategy is never
  changed silently. The single exception, before the approval, was the Expert refinement (E7-D13).
  Only the Expert golden lines were re-recorded. One unfinished local development test match with an
  Expert strategy existed then; its committed decisions are unchanged.
- Latency targets (PROVISIONAL, measured on the development machine and later the host): p95 per
  decision ≤ 20 ms up to Normal, ≤ 100 ms Hard, ≤ 300 ms Expert. The CPU decides inside the
  command transaction, so the budget also bounds how long the match row stays locked.

### 12.5 The 24 CPU decks (APPROVED, **Q-19**)

One deck per partnership (24). The two factions of the partnership are the deck's primary factions,
so every faction is a primary faction in exactly four decks; other factions may be added where
strategically useful. CPU decks follow the same unrestricted deck rules as players (21 + 8 unique
cards, no composition restriction). Each deck has an archetype tag and a suggested personality and is
pinned like any deck.

**Approved (owner, 2026-12-13):** the 24 decks of `dev-e5-wave4` (`cpu-decks.json`, sheet
`docs/expansion/content/cpu-decks.md`) as development content, unchanged, subject to future
comprehensive balancing. The approval accepts several properties; their findings stay on the E10
backlog:
- splash-faction magic where enough compatible fighters support it;
- the enhancement-heavy magic distribution;
- the suggested-personality distribution;
- the shared archetype-level strengths and weaknesses;
- the preliminary differences in archetype performance.

The composition conventions these decks follow are properties of these prebuilt CPU decks only,
checked on the CPU deck data by `CpuDecksTest`. They are: at least 16 characters of the primary
factions; at most three factions; faction magic backed by at least four of its fighters; each
archetype in three decks; a faction's four decks in four archetypes. **They are not deck rules:**
player-created decks keep the unrestricted rules above.

### 12.6 Tests

Legality of every decision; information boundary (contexts cannot reach hidden data, by type);
golden decision files per strategy version; ladder progression (each difficulty beats the one below
in mirrored seeded simulation; Normal beats `greedy-power`, which `weighted-v1` does not: P9);
personality distinctness on measured style metrics; latency benchmarks; fairness (no access to the
human's submission: the CPU commits first).

---

## 13. Game modes

Only four modes are approved: Quick Duel, Championship, Practice and Draft Arena. Tournament,
Survival and Challenge are not.

### 13.1 Quick Duel

As today: one set, first to three duel wins, with the player's own deck once decks exist.

### 13.2 Championship (APPROVED)

Best of three sets with the same deck; a fresh draft and a fresh choice of two magic each set; all
per-set state resets (used fighters, magic usage, battle history, history conditions); duel 1 of
each set draws a random event. ENGINEERING (existing behaviour): the tie-priority marker is drawn at random at each set
start (as stored today); the CPU keeps its deck, difficulty and personality for the whole match.
The persisted model already has sets; the work is in creation, transitions, views and screens.
APPROVED (E8-A2, 2026-12-13): only the set score carries over. The CPU's gameplay state (own
history, magic, remaining fighters, the opponent's history used by conditions) is per set; its
opponent model may use the opponent's revealed duels of earlier sets, which are public, legally
revealed information, never a gameplay condition (`docs/plans/expansion-e8-championship.md`).

### 13.3 Practice (APPROVED: configurable, real engine, separate from records)

APPROVED (**Q-17**): Practice begins with the Duel Lab on the real, authoritative combat engine. It
never affects ordinary match history, rankings or progression.

- **Duel Lab** (first): a stateless request that resolves one duel with everything configured:
  ruleset, event, both fighters, stances, magic, rosters, battle history, score, marker holder and
  an optional random seed. It returns the normal duel resolution and explanation. Nothing is
  stored; nothing counts towards records. All inputs come from the player, so nothing is hidden.
  Faction and selection rules are enforced as in real play.
- Full practice matches against a configured CPU are not required initially.

### 13.4 Draft Arena (APPROVED, Q-16)

**Run and deck:**

- A run starts by drafting one temporary deck: **21 unique character picks, then 8 unique magic
  picks**, each a choice of one from **three distinct offers**. Characters come first, so the drafted
  factions are known before magic is offered.
- Character offers come from the whole collection; ENGINEERING: no card is offered twice
  in one run (21 × 3 = 63 of 180).
- Magic offers contain universal magic and faction magic **only of factions already drafted**.
- **A valid deck is guaranteed:** at most 8 × 3 = 24 magic offers are made in a run and there are 24
  universal cards, so every offer can always be filled with three distinct, usable cards even if no
  faction magic qualifies; the result always has 21 + 8 unique cards.
- Every encounter is a **Quick Duel** with the same temporary deck for the whole run (with the normal
  per-set draft of five and two magic).
- The run ends at **7 wins or 3 losses**.
- After completing or ending a run, the player may **copy the arena deck into the deck builder**.
- Every card stays available to every player; nothing is unlocked or rewarded with cards.

**CPU difficulty rises with the player's wins in the run (PROVISIONAL):**

| Wins before the encounter | 0–1 | 2–3 | 4–5 | 6 |
|---|---|---|---|---|
| CPU difficulty | Easy | Normal | Hard | Expert |

**Arena CPU (APPROVED):** for every encounter the server picks one of the 24 prebuilt CPU decks and
one of the six personalities at random; the difficulty follows the table above, subject to balancing.
ENGINEERING: repetition is avoided where practical — no deck twice in one run (a run has at most nine
encounters) and never the same personality twice in a row; the draws are recorded with the run and
never re-rolled.

**Implementation (E9, 2026-12-13, pending the owner's review):** implemented as specified, with no
added rule: runs on development packs with CPU decks (`dev-e5-wave4`), each encounter an ordinary
Quick Duel development match with the run's deck; every offer and opponent draw stored when made; the
drawn personality and CPU deck hidden until the encounter's match is over, as for any random CPU
(E7); abandonment with explicit confirmation; arena encounters and runs excluded from statistics.
Architecture: ADR-0011; API: `docs/api.md`; plan and result: `docs/plans/expansion-e9-draft-arena.md`.

### 13.5 Local development content (APPROVED, Q-15)

- `prototype-2` stays the default and stays playable while expansion content is developed.
- Content of a wave in progress is offered as a *development ruleset* only when a local-only setting
  is on (Docker Compose turns it on for local play); it is off in every deployed environment.
- Every wave comes with a **ready-made playable deck**; after wave 1 the deck builder can build decks
  from development content as well.
- The menu offers "Standard" and "Development content"; development matches carry a visible badge.
- Every development match pins the **exact content** it used (by content hash), so later edits of the
  wave never change it.
- Development matches are excluded from ordinary and competitive statistics, now and later.
- The Duel Lab can use development content too.
- `expansion-1` becomes the default for new matches only after the complete collection is
  implemented, tested and approved.

---

## 14. Deck builder (APPROVED features)

Browse the collection; filter by card type, faction, stat, ability category and effect category;
create, name, edit, duplicate and delete decks; validation; faction composition; stat
distribution; potential roster and cross-faction synergies; battle-order pairs and chains; magic
compatibility warnings; several saved decks; choose a deck before a match. The backend validates
and pins the deck when a match starts.

APPROVED (**Q-18**, TD-8), details ENGINEERING:

- Decks are kept in the browser (with an export/import code) until accounts exist.
- `POST /api/decks/validation` and `POST /api/decks/analysis` are stateless and use the ruleset that
  new matches pin, so the builder never encodes rules of its own; filtering and sorting stay in the
  browser.
- Match creation takes the deck's card ids; the server resolves them against the pinned ruleset,
  validates and pins the snapshot (as today's deck snapshot).
- The collection is served by a versioned, cacheable content resource (TD-6). 180 cards need a
  responsive grid that stays fast on phones (measured before any new dependency).

---

## 15. Future online play (FUTURE; direction APPROVED)

Casual and ranked Quick Duel and Championship; private matches; Draft Arena; PvE. Ranks Bronze to
Grandmaster; skill-based matchmaking with MMR; turn timers; reconnection; surrender; seasons (three
months as the initial direction); leaderboards; replays; statistics; friends. All cards free;
cosmetics never affect gameplay; possibly experience, levels, achievements and profile
customization; cosmetic monetization perhaps later. Authentication, authorization and match
ownership are mandatory before any public deployment (ADR-0002).

Constraints carried forward (FUTURE, following the approved hidden-information rules): a ranked season pins its ruleset; replays and spectators use
the public log only and never show an unplayed roster, even after the match; a human opponent's deck
is private like a CPU's.

---

## 16. Architecture and compatibility

### 16.1 Technical decisions (ENGINEERING, recorded in ADR-0005 to ADR-0007)

| # | Decision | Why |
|---|---|---|
| TD-1 | **Content as data:** `expansion-1` content in versioned JSON files under the backend's resources, loaded at start-up into the existing immutable definition types. The Java catalogs of `prototype-1` and `prototype-2` stay untouched. | 420 definitions do not belong in Java code; reviewable diffs |
| TD-2 | **Content validator:** a build-time test and a start-up check: schema, ids, references, ranges, budgets, category coverage, checkpoint/phase consistency, the partner graph; rules text generated from the structure; a content hash per published ruleset pinned by a test. | catches errors before a match does; text and behaviour cannot disagree |
| TD-3 | **Content-addressed ruleset documents:** a published ruleset is stored once (new table keyed by its SHA-256); a match records version and hash; a format-3 deck snapshot is its card ids plus the ruleset hash. Old matches keep their inline snapshots. | 36 events and 144 synergies inline in every match, plus two decks with abilities, would cost tens of kilobytes per match; identity by hash makes "never change a published ruleset" structural |
| TD-4 | **Resolution contract v3** selected by the ruleset; the v2 path untouched and guarded by the golden files. | old matches never reinterpreted |
| TD-5 | **Stored format version 3** for `expansion-1`; new fixtures; versions 1, 2 and 3 all readable; unknown versions rejected (ADR-0004 rules). | ADR-0004 |
| TD-6 | **API:** effect and step vocabulary v3; `GET /api/content/{rulesetVersion}` immutable and cacheable (the current resource kept for `prototype-2`); views gain set score, history, chains and owner-only explanations. The frontend accepts only known kinds (it ships with the backend). | explain, never calculate |
| TD-7 | **CPU strategies versioned and pinned**; new ADR for the information boundary with private decks. | reproducibility, ADR-0003 |
| TD-8 | **Decks in the browser until accounts**; stateless validation and analysis endpoints. | no throw-away ownership model |
| TD-9 | **Duel Lab stateless**; a ruleset under development may be used only there and in local matches through a local-only setting, never in a deployed environment. | test content before publishing it |
| TD-10 | **Migrations additive only:** widen the `matches.mode` check, add the ruleset-document table and nullable columns; no rewrite of existing rows. | keep existing data |
| TD-11 | **No new dependency without approval.** Candidates and the alternative preferred first: JSON-schema library (hand-written validator), property-testing library (seeded loops in JUnit), list virtualization (CSS first). | owner rule |
| TD-12 | **Budgets:** a duel resolves in well under a millisecond; CPU latency as in 12.4; content loads once at start-up. | match row locks, hosting cost |

### 16.2 Compatibility and migration requirements

- `prototype-1` and `prototype-2` matches keep resolving, rendering and being stored exactly as today
  (golden files, fixtures, the frontend's handling of their views).
- `StarterContent.FOR_NEW_MATCHES` switches to `expansion-1` once, when the owner approves the
  complete collection; later balance changes are new versions (`expansion-1.1` and so on).
- Every migration is additive; it is tested against fixtures of every stored format and leaves the
  existing local database's matches readable.
- Card ids stay stable; a deck stored in a browser before a ruleset change is re-validated, never
  silently altered.

### 16.3 Hidden information checklist (every milestone)

| Place | Rule |
|---|---|
| content resources | the public collection only |
| match views | own private data; the opponent's resolved duels only |
| shared duel log | revealed choices and their applied effects; no unplayed roster, no unused magic |
| owner-only explanations | in the owner's view only |
| CPU contexts | section 12.3 |
| deck endpoints | the caller's own deck only; never stored before accounts |
| Duel Lab | only the caller's inputs |
| replays, spectators | the public log only |
| errors and server logs | fixed client-safe texts; no tokens, hidden ids or roster data |

---

## 17. Balance framework

### 17.1 Findings P1–P9 of the `prototype-2` baseline and what the expansion does with them

| # | Finding | Expansion response | Gate (PROVISIONAL) |
|---|---|---|---|
| P1 | Mage underperforms | Mage identity (magic manipulation) and abilities; totals set by ability strength | every faction within the win-rate band |
| P2 | Stat total dominates; Ninja strongest | totals tied to ability strength (15–22); 15 cards per faction | win rate per stat-total point measured; no total dominates |
| P3 | Speed-centred stacking | SPD sources counted per faction; SPD counts twice (Speed stance) and breaks ties: budget SPD more tightly | SPD share of mean power measured |
| P4 | The +14 stacking risk occurs | no cap (APPROVED); budgets per source; the tier II + cross-faction stack measured | distribution of own-effect boosts reported per wave |
| P5 | Spell Shield has low value | more harmful effects exist, which raises protection's value; charges and kind filters | decisive rate within the peer band |
| P6 | Mirror Curse needs prediction | rebalance; human playtests value prediction cards, bots cannot | playtest notes |
| P7 | The marker decides many ties under convergent play | more varied content should mean fewer ties; tie-break kept (APPROVED, **Q-23**) and re-evaluated with expanded content | tie rate and marker decisions per strategy |
| P8 | Chaotic Battlefield and Knight's Kingdom swing many duels; the chooser wins 53.6 % | swing budgets per event category, high-risk events labelled as such | chooser win rate; swing per event |
| P9 | `weighted-v1` is weak against `greedy-power` | the difficulty ladder | Normal beats `greedy-power` |

### 17.2 Counter bonus

The +4 stays for `expansion-1` drafts. +6 and +8 are evaluated as simulation-only rulesets after
the collection exists; a change needs the owner's decision and is a new ruleset version.

### 17.3 Simulation harness v2 (ENGINEERING)

Extends the existing opt-in harness with: custom and prebuilt decks, abilities, faction
combinations, magic interactions, pairs and chains, pluggable CPU difficulties and personalities,
and mirrored seeds as today. New metrics: win rate per faction and pair, pick and win rate per card,
decisive rate per card and synergy, effect-swing distribution, maximum stacks, tie rate, chooser
advantage, seat and marker bias, the value of losing a duel on purpose, the difficulty ladder.

Gates are PROVISIONAL and set by the owner per wave, for example: every faction between 45 % and
55 % in Normal-versus-Normal mirrored play; no card decisive far above its peers; the chooser's win
rate near 50 %. Content never changes because of a simulation result without the owner's decision
(existing rule).

---

## 18. Testing requirements

| Area | Tests |
|---|---|
| Engine | unit tests per effect and condition; a pairwise interaction matrix (every effect kind against every other on the same and on opposite fighters); the contradiction table of 7.7 as tests; reference examples of master 4.4 under v3 |
| Invariants | seeded randomized content and choices (property style, no new library): termination, determinism, stats never negative, exactly one winner, every collected effect accounted for in the log (applied, negated, suppressed, redirected or without effect), the seat never changes an outcome under swapped seats |
| Compatibility | v2 golden files unchanged; fixtures for formats 1, 2, 3; migration tests on fixture data |
| Content | the validator over all 420 definitions; one interaction test per ability; generated rules text reviewed |
| Hidden information | view and log tests per new feature: no unplayed roster, magic selection or deck list of the opponent |
| CPU | section 12.6 |
| Modes | state transitions, idempotent retries and concurrency per mode, Championship set resets |
| Frontend | unit tests for every new step kind; preview and full-stack Playwright for the deck builder, Duel Lab, CPU selection, Championship and Draft Arena; phone and keyboard; reduced motion |
| Performance | engine and CPU benchmarks; content load time |

---

## 19. Content-authoring workflow (APPROVED principle, Q-26; steps ENGINEERING)

The owner approves **complete content waves**, not individual cards or numbers. Within a wave Claude
drafts provisional content and values, runs simulations and refines the proposal on its own (0.2).

1. **Design sheets per faction** (Markdown tables in `docs/expansion/content/`): name, role,
   strength, stats, ability category, ability in plain words, intended counter-play. Abilities
   first, stats second: the stat total follows the ability's strength.
2. **Data files** in the content format; ids per the existing conventions.
3. **Validator and generated rules text**; a generated card catalog (`docs/card-catalog.md` style)
   shows the result.
4. **Interaction tests**: at least one duel test per ability, plus the wave's synergy and chain tests.
5. **Duel Lab and development-match checks** of anything unusual.
6. **Simulation report** of the wave against the previous report and the gates; refinement.
7. **Wave review by the owner** — the one approval point: design sheets, data, generated catalog,
   simulation report and the ready-made deck together. Approved content joins the development
   ruleset; changes requested go back to step 1.
8. **Publication** of the complete collection: a frozen ruleset version with its content hash.

**Waves (ENGINEERING plan):** wave 1 completes the four existing factions (39 new characters, abilities for
all 60, their faction magic, tiers, pairs and the chains among them); waves 2 and 3 add four factions
each, grouped to maximise partnerships inside and towards earlier waves; wave 4 brings the universal
magic, the new events and the remaining chains, up to exactly 24. The 22 new partnerships (9.3) are
approved before wave 2.

**Templates and conventions:** one file per faction for characters, one per faction for faction
magic, one each for universal magic, events, roster synergies, battle-order pairs and chains, and
CPU decks; card ids never reused for a different card; flavour text separate from rules text.

---

## 20. Risks

| Risk | Mitigation |
|---|---|
| Scope: 420 definitions plus 24 decks is far more than all content so far | waves with gates; the validator; generated documentation |
| Combinatorial balance (abilities × magic × synergies × events) | budgets, the simulation harness, invariant tests, Duel Lab, human playtests |
| Players cannot follow complex duels | at most two effect components per ability; generated rules text; the ordered explanation timeline; owner-only explanations |
| Engine regressions for old matches | v2 path untouched; golden files; fixtures |
| Hidden information leaks through triggers | condition vocabulary forbids opposing private data; the checklist; tests per feature |
| CPU too slow or too strong or weak | fixed budgets; latency tests; ladder gates |
| Storage growth | content-addressed rulesets |
| Art lead time for 180 + 60 + 36 assets | a parallel art track from the start (roadmap) |
| Version proliferation during balancing | one published version per approved balance pass; development rulesets only local |
| Deliberate losing to choose events or trigger comeback effects | the value of losing measured in simulation |
| Mobile performance with a large collection | measured grid performance before dependencies |

---

## 21. Content counts to track

The validator reports, per ruleset: characters per faction (15), strengths and totals, category
coverage, magic per faction (3) and universal (24), tier effects (36), cross-faction pairs (24),
directed pairs (48 + 12 same-faction), chains (24), events per category (8/12/10/6), CPU decks
(24).

---

## 22. The 26 questions

Section 0.1 records the decisions. All 26 are approved.

| # | Question | Recommendation | State |
|---|---|---|---|
| Q-1 | May battlefield events reverse the LOCKED counter cycle for their own duel? | Yes, events only, one duel | **approved** |
| Q-2 | Exactly one faction per character? | Yes | **approved** |
| Q-3 | Does an ability act only in the duel its fighter plays? | Yes | **approved** (no persistent effects) |
| Q-4 | May an applied synergy or ability reveal the condition it met? | Yes; never cards | **approved** |
| Q-5 | Are deck lists private? | Yes | **approved** |
| Q-6 | Any two of eight magic selectable, with warnings? | Yes | **approved** |
| Q-7 | One partnership map for roster synergies and directed pairs? | Yes; 22 pairs in 9.3 | **approved**, complete map |
| Q-8 | Chain patterns | — | **approved**: 24 explicit chains, same-, two- and three-faction |
| Q-9 | Score conditions read the current set's duel score? | Yes | **approved** |
| Q-10 | Suppression rules | the six rules of 7.4 | **approved** |
| Q-11 | Protection before redirection; at most one redirection per effect? | Yes | **approved** (provenance kept in the log) |
| Q-12 | Multiplication: ×0.5, ×1.5, ×2, rounded down, once per fighter stat per duel? | Yes | **approved** (×0.5, ×1.5, ×2; no seat advantage; floor rule kept) |
| Q-13 | Timing of random outcomes | — | **approved**: rules public before commitment, outcomes drawn at resolution and recorded |
| Q-14 | One faction event per faction? | Yes | **approved** (strengthen/weaken used sparingly, simulated) |
| Q-15 | Rollout and development content | — | **approved** (13.5) |
| Q-16 | Draft Arena format | — | **approved** (13.4), Arena CPU included |
| Q-17 | Practice: the Duel Lab first, practice matches only if wanted later? | Yes | **approved** |
| Q-18 | Decks in the browser until accounts? | Yes | **approved** (confirmed) |
| Q-19 | One CPU deck per partnership? | Yes | **approved** (four primary decks per faction) |
| Q-20 | Ability complexity | — | **approved**: at most two effect components |
| Q-21 | The 21 existing characters keep ids, names and factions, with new stats and abilities only in `expansion-1`? | Yes | **approved** |
| Q-22 | Dual Momentum and Winter's Grasp stay retired (candidates for the new universal cards)? | Yes | **approved** |
| Q-23 | Tie-break | — | **approved**: unchanged, re-evaluated with data |
| Q-24 | Purification prevents harmful effects and never removes applied ones? | Yes | **approved** |
| Q-25 | Refuse a magic submission that the public event suppresses unconditionally? | Yes; nothing consumed | **approved** (public information only; bypass and immunity respected) |
| Q-26 | Unit of content approval | — | **approved**: complete waves |
