# ArcClash Phase 3 Plan: Effect System, Synergies and Abilities

**Status (2026-12-02): complete.**
- All decisions D1–D11 are approved and implemented on `feature/phase3-effect-system` (not pushed).
- New matches pin ruleset `prototype-2`. Prototype-1 matches are unchanged.
- **Final decisions differ from the earlier proposals in two places:**
  - D6 protection blocks one *individual* effect, not a whole source (owner clarification).
  - D10 version-2 storage and D11 `prototype-2` rollout were approved as proposed (sections 6 and 7).
- The authoritative documentation is the design document v1.5, ADR-0004, `docs/card-catalog.md`,
  `docs/api.md` and `docs/STATUS.md`. This plan is kept as the record of how Phase 3 was planned.

**Basis:** design document v1.4, sections 3.5, 4.2–4.4, 5.1–5.6, 8, 15.1–15.2, 16 (Milestone 4),
18 and 20.

---

## 1. Decisions and their state

| # | Decision | State |
|---|---|---|
| D1 | Mirror Curse and Spell Shield replace Dual Momentum and Winter's Grasp in the starter deck (provisional). The catalog may grow beyond 8; existing matches keep their pinned definitions | Approved, in play in prototype-2 |
| D2 | Two-tier faction synergies and battle-order synergies | Approved with the values in section 5; implemented in prototype-2 |
| D3 | Highest tier replaces lower tiers; no stacking without explicit approval | Approved, implemented |
| D4 | Battle order uses the player's own previous fighter, won or lost; none in duel 1; reset per set | Approved, implemented |
| D5 | Ability mechanism with comprehensive tests; no character abilities; no scripting language | Approved, implemented |
| D6 | Spell Shield blocks one **individual** eligible harmful opposing effect; never events, friendly or self-inflicted effects; committed magic is consumed even when blocked; the log explains it | Approved and clarified (per effect, not per source), implemented |
| D7 | Random stance change picks one of the two stances other than the current one; injected randomness; outcome persisted; counters on the final stance | Approved, implemented; the outcome is persisted in version-2 resolutions |
| D8 | Swaps after additive modifiers and the floor; on current values; deterministic ordering | Approved, implemented |
| D9 | Chaotic Battlefield approved provisionally (swaps both fighters' current ATK/DEF at the transformation stage); Magic Seal deferred | Approved, in the prototype-2 pool |
| D10 | Storage format version 2 (section 6) | Approved, implemented |
| D11 | Ruleset prototype-2 for new matches (section 7) | Approved, implemented |

---

## 2. Implemented resolution contract (timing contract v2)

| # | Phase | Logged step(s) |
|---|---|---|
| 1 | Reveal fighters and submitted stances | `FIGHTER_REVEALED` |
| 2 | Protection raised before anything applies | `PROTECTION_GRANTED` |
| 3 | Additive stat modifiers (summed per stat) | `STAT_MODIFIED` or `EFFECT_NEGATED` |
| 4 | Floor each summed stat at 0 once | `STAT_FLOORED` |
| 5 | Transformations: swaps of current, floored values; buffs move with the value (D8) | `STATS_SWAPPED` or `EFFECT_NEGATED` |
| 6 | Stance changes: forced, or random among the two others relative to the **current** stance (D7) | `STANCE_CHANGED` (`random` true/false) or `EFFECT_NEGATED` |
| 7 | Counter-rule changes: counter-bonus cancellation | `COUNTER_BONUS_CANCELLED` or `EFFECT_NEGATED` |
| 8 | Power: base with the final stance; counter on both final stances (withheld if cancelled); direct modifiers | `BASE_POWER_CALCULATED`, `COUNTER_BONUS_APPLIED` / `COUNTER_BONUS_WITHHELD`, `POWER_MODIFIED`, `FINAL_POWER` |
| 9 | Decide: power, final SPD, priority marker | `TIE_BROKEN`, `WINNER_DECLARED` |

### 2.1 Deterministic order

Within a phase, effects are ordered by:

1. source type: roster synergy, then battle-order synergy, battlefield event, character ability and magic;
2. controller: neutral, then player one, then player two;
3. source id.

A source's own effects keep their printed order. The result never depends on input, collection or
database order. A test interleaves the sources at random 200 times and gets identical resolutions.
Play order for battle-order synergies comes from an explicit sort by duel number.

Consequences for several transformations or stance changes on one fighter:
- **Swaps** apply in that order; the same pair swapped twice cancels out.
- **Stance changes** apply in that order and the last one counts. A random change is relative to the
  stance current at that moment.

### 2.2 Spell Shield and protection (D6), exact rules

> **Superseded:** the owner chose per-effect blocking. A protection negates the first eligible
> harmful *effect*, and a swap is one effect. The authoritative rules are in design section 5.5;
> the per-source text below is the original proposal.

- **Activation:** protections are raised at the start of resolution. Each one then intercepts the
  first eligible harmful source at the moment its first effect would apply.
- **Eligibility:** the source is controlled by the protected player's **opponent** and has at least
  one **harmful** effect on the protected fighter.
  - Harmful is judged by kind and sign, never by outcome: a negative stat change, negative direct
    Duel Power, a stat swap, a forced or random stance change, or counter cancellation.
  - Public events have no controller and are never eligible. Neither are the player's own effects.
- **Granularity:** the unit is one **source**: one magic card, one ability or one synergy. All of
  that source's harmful effects on the protected fighter are negated; its other effects, such as a
  self-buff for its caster, still apply. With the current content every harmful card has a single
  effect, so this equals "one effect". The rule only matters for future multi-effect sources.
  **Owner check:** tell me if you prefer per-effect granularity.
- **Several harmful sources:** the shield takes the first one in resolution order (phase first,
  then the source order above). Several protections each take the next unclaimed source.
- **Consumption:** a legally committed magic card is consumed even when it is negated or cancelled.
- **Log:** `PROTECTION_GRANTED` names the shield. `EFFECT_NEGATED` names the protected side, the
  shield, the negated effect with its source, and the reason `HARMFUL_EFFECT_FROM_OPPONENT`.

### 2.3 Verification in place

- **Reference examples:**
  - A, B and C unchanged.
  - **D native**: the event gives +1 SPD, a roster synergy +2 SPD, and Mirror Curse swaps the
    Knight's ATK/DEF, for 29–27 with the exact step list.
- **Effect tests:** every effect type, the full 3×3 stance matrix under forced stances, the conflict
  rules, protection eligibility and order, and seeded reproducibility.
- **Interaction test:** one scenario combines a synergy, battle order, event swap, ability stance
  change, magic debuff, shield, counter and tie-break, with the exact step list.
- **Historical behaviour:** two golden files from `main` (c602689), both reproduced exactly:
  - 500 seeded `prototype-1` resolution documents, byte for byte;
  - 300 seeded `weighted-v1` CPU decision sets.

---

## 3. What is implemented (commits on the Phase 3 branch)

1. `docs(access)`: idempotency keys are credentials needing at least 128 bits of CSPRNG entropy.
2. `refactor(effect)`: one printed-effect vocabulary (`PrintedEffect` / `EffectTarget`) for magic,
   abilities and synergies.
3. `feat(engine)`: the phased engine, swaps, stance changes, counter cancellation, protection, the
   deterministic order and the golden resolution test.
4. `feat(rules)`:
   - synergy and ability mechanisms;
   - the coordinator uses the pinned `Ruleset` (duel rules and synergies) and the injected
     `RandomSource`;
   - the CPU evaluates with the pinned rules and only its own roster and previous fighter;
   - the golden CPU test.
5. `feat(content)`: Mirror Curse, Spell Shield and the revised starter deck (D1), plus Chaotic
   Battlefield (D9), **defined but not in play**. The `prototype-1` deck and pool are fixed by
   explicit ids.
6. `docs`: design document v1.4, card catalog, STATUS, CLAUDE.md, README and this plan.

The codec **refuses** to persist anything new: abilities, synergies, the new effect kinds and the
new steps. A pinned match can therefore never silently lose information before D10.

---

## 4. Established versus provisional

| Topic | Status |
|---|---|
| Effect sources, kinds and logging; final-stance counters; roster synergy on the full drafted roster; battle order on the previous fighter regardless of result; hidden roster | LOCKED (design) |
| D3–D8 rules above | Adopted 2026-12-02 |
| Phase order and in-phase ordering | PROVISIONAL (design 5.5), implemented |
| Mirror Curse, Spell Shield, Chaotic Battlefield, all synergy values and names | PROVISIONAL content |
| CPU heuristics for the new effects (Mirror Curse ≈ 2, Shield ≈ 3, stance disruption ≈ 2 power) | PROVISIONAL |

---

## 5. Proposed synergy values (D2: please review)

All values are **PROVISIONAL** until gameplay simulation and balance testing. The tier names are
what the duel log shows.

### 5.1 Roster synergies

Rules (approved):
- Each synergy counts its faction among all five drafted fighters, consumed ones included.
- The highest tier reached applies; tiers do not stack.
- It affects the committed fighter only when that fighter has the faction.

| Faction | Tier I: 2 drafted | Tier II: 3+ drafted | Log names |
|---|---|---|---|
| Ninja | +1 SPD | +2 SPD | Ninja Pack I / II (approved starting point) |
| Knight | +1 DEF | +2 DEF | Knight Guard I / II |
| Pirate | +1 ATK | +2 ATK | Pirate Crew I / II |
| Mage | +1 ATK | +1 ATK and +1 DEF | Mage Circle I / II |

Reasoning:
- Each faction's bonus follows its stat identity in the current catalog: Ninjas fast, Knights
  durable, Pirates hit hard. Mages are ATK-heavy with low DEF, so tier II adds survivability instead
  of more ATK, which also limits stacking with Flame Blade.
- A bonus on the stat a stance doubles is worth double (design 4.4): +2 SPD on a Speed-stance
  Ninja is +4 Duel Power, the same as a stance counter.
- The catalog is Ninja-heavy: 6 Ninjas against 5 of each other faction (D8). Ninja tiers are
  therefore reached most often.

### 5.2 Battle-order synergies

These come from design 5.3. They apply on the player's own previous fighter in the same set.

| Previous → current | Log name | Effect on the current fighter |
|---|---|---|
| Ninja → Pirate | Surprise Raid (design name) | +2 ATK |
| Pirate → Ninja | Tide Ambush (proposed name) | +2 SPD |
| Mage → Knight | Warded Charge (proposed name) | +2 DEF |
| Knight → Mage | Shielded Casting (proposed name) | +2 ATK |

No other transitions, including same-faction chains, give a bonus.

**Stacking caution:**
- In the worst case, tier II (+2), a matching battle order (+2) and a +3 magic all land on the
  doubled stat. That is 7 stat points, or +14 Duel Power, against a +4 counter bonus.
- Simulation should check whether this makes stance prediction irrelevant. If it does, the likely
  fixes are lower battle-order values (+1) or tier II at +1 plus a different stat.

---

## 6. D10: storage format proposal (please decide)

Background:
- Stored documents are JSONB with `formatVersion: 1`.
- The format-1 rules allow additive optional fields; a new meaning needs a new version.
- You asked to version new snapshot formats and effect semantics where necessary.

### Recommendation: format version 2 for documents that contain Phase 3 content

1. **Deck document v2.**
   - `characters[].abilities`: `id`, `name`, `description`, `condition {kind: ALWAYS | WHEN_SUBMITTED_STANCE | WHEN_EVENT | WHEN_OPPONENT_FACTION, stance?, eventId?, faction?}` and `effects`.
   - Effect documents gain the kinds `SWAP` (`stat`, `secondStat`), `SHIELD`, `FORCE_STANCE` (`stance`), `RANDOMIZE_STANCE` and `CANCEL_COUNTER_BONUS`, each with `target` `SELF` or `OPPONENT`.
2. **Ruleset document v2.**
   - `rosterSynergies`: `id`, `faction`, `tiers[minimumCount, name, effects]`.
   - `battleOrderSynergies`: `id`, `name`, `fromFaction`, `toFaction`, `effects`.
   - Event effects gain the kind `SWAP_ALL`.
3. **Resolution document v2.**
   - New step types, all with typed fields:
     - `PROTECTION_GRANTED`
     - `EFFECT_NEGATED`, carrying the negated effect's kind, target, source and values, plus `reason`
     - `STATS_SWAPPED`, with `before` and `after`
     - `STANCE_CHANGED`, with `from`, `to` and `random`
     - `COUNTER_BONUS_CANCELLED`
     - `COUNTER_BONUS_WITHHELD`
   - Fighter documents gain `counterBonusCancelled`.
   - **The actual random outcome is persisted** in `STANCE_CHANGED` (`to`, `random: true`). The
     resolution document is written once and never changes, so replays and explanations always
     show the outcome that happened. No new table or column is needed.
4. **Writer policy** *(superseded in the Phase 3 review: the match's ruleset decides the version
   of every document, prototype-1 → 1 and prototype-2 → 2; see ADR-0004)*. The original proposal
   was the lowest version that can express each document:
   - `prototype-1` matches keep writing **v1**. Their documents stay byte-identical, which the
     golden test proves.
   - Only documents with new content are v2.
   - A rollback to older code can still read every `prototype-1` match. A v2 document is refused
     as unreadable (500) instead of misread.
5. **Readers** support v1 and v2 forever. I will commit v2 fixtures next to the v1 ones and never
   edit them.
6. **No Flyway migration** is needed: everything lives in existing JSONB columns. The previous
   fighter is derived from existing submission rows.

**Alternatives:**
- (a) Keep format 1 and add the new kinds additively. This is simpler, but older code would
  reject or misread new kinds without a clear version signal.
- (b) Always write v2 after the change. This loses the byte-identical v1 guarantee for running
  `prototype-1` matches.

---

## 7. D11: rollout proposal (please decide)

### Recommendation: a new pinned ruleset `prototype-2` for new matches only

1. **`prototype-2` contents.**
   - The counter bonus (+4, unchanged).
   - The `prototype-1` events plus **Chaotic Battlefield**.
   - The approved **synergies** from section 5 (once you approve the values).
   - New matches also pin the **revised starter deck** (D1) in their deck snapshots.
2. **New matches only.**
   - Match creation pins `prototype-2` and the revised deck.
   - Existing `prototype-1` matches keep their pinned ruleset, deck and CPU behaviour exactly; the
     two golden tests guard this.
   - Engine paths for new content are no-ops when the content is absent.
3. **One code constant** selects the ruleset for new matches. No runtime flag or new
   infrastructure. Rolling back means a deployment that sets the constant back.
4. **CPU.**
   - `weighted-v1` already handles the new effects. On `prototype-1` content its decisions are
     proven unchanged.
   - Any future heuristic tuning for Phase 3 content should become a new strategy id
     (`weighted-v2`), so running matches keep their pinned behaviour.
5. **API and view (additive):**
   - `duels[].playerOne/playerTwo.finalStance`;
   - the new `steps[].type` values;
   - `rulesetVersion: "prototype-2"`.

   `docs/api.md` is updated at rollout.
6. **Tests at rollout:**
   - the full e2e, concurrency, restart and soak suites on `prototype-2` matches;
   - a mixed database with `prototype-1` and `prototype-2` matches;
   - the view-vs-database privacy checks with synergy steps (the opponent's roster is never
     listed);
   - the v1/v2 fixtures.

**Alternatives:**
- (a) Keep `prototype-1` for new matches until a balance simulation exists. The safest option, but
  nothing new is playable.
- (b) Add a configuration property to choose the ruleset for new matches. Easier switching, at the
  cost of more configuration surface.

If simulation first matters to you, I suggest (a) plus a small CPU-vs-CPU simulation harness in
tests as the next task. That would be a separate request.

---

## 8. Remaining work after D10/D11 approval

| Step | Work | Tests |
|---|---|---|
| R1 | Codec v2 (section 6) for decks, rulesets and resolutions; v2 fixtures | v1 and v2 fixtures; byte-identical v1 for `prototype-1`; v2 round trips including random outcomes |
| R2 | Ruleset `prototype-2` with the approved synergy values; creation pins it and the revised deck | Creation, pinning and mixed-version database |
| R3 | View: `finalStance`; new step types in `api.md` | Exact view-vs-database checks; no hidden roster in synergy steps |
| R4 | e2e, concurrency, restart and soak on `prototype-2`, including Spell Shield consumption and random-stance persistence over HTTP | Full suite |
| R5 | Docs: design decision log for D10/D11 and the final values; card catalog "in play"; STATUS | — |

Out of scope for this milestone: frontend, public deployment, authentication expansion, multiplayer
(owner instruction).
