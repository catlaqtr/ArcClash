# E7 Expert refinement experiment (2026-12-13)

> Measurement only, synthetic play between CPU strategies on `dev-e5-wave4` with the 24 CPU decks.
> Nothing here is balance evidence for the content (E10).

**Question.** In the first E7 evaluation, Expert won 52.2% ± 2.3 against Hard (Adaptive, 2,000 sets,
master seed 2026121207), an interval that includes 50%. The owner asked for one focused attempt at
a better Expert, a limited comparison with the current Expert on independent seeds, and no endless
tuning.

**Method** (`ExpertRefinementExperiment`, opt-in; variants in the test-only `ExpertVariants`):

- Every variant is the same `LadderCpu` with another fixed `Budget`. It plays the same mirrored
  rotation as the E7 evaluation: per seed, 4 sets with both draft worlds and both seats, each seat on
  one of the 24 CPU decks, against `cpu2-hard-adaptive`.
- Differences are paired by seed (same seeds, decks and worlds). The seed is the unit of the 95%
  interval: per seed, the variant's set-win share minus the baseline's over the same 4 sets.
- A head-to-head of each variant against the baseline uses the next master seed.
- **Tuning seeds:** master seed 7001, 250 seeds (1,000 sets per row).
- **Evaluation seeds:** master seed 2026121301, which no tuning run touched, 500 seeds (2,000
  sets per row), for one candidate chosen before that run.
- The earlier Expert tuning (2026-12-12) used master seed 2026121207, the seed of the committed
  evaluation. The experiment therefore avoids it for selection.

**Candidates.** Each candidate targets a gap in Expert's opponent model, not more computation of the
same kind:

| Id | Change (Expert only; Hard and every other difficulty unchanged) |
|---|---|
| `M` | **Opponent magic:** the modelled opponents (fighter × stance) also commit magic. For each, 2 public magic cards its fighter could use share the opponent's public chance of committing magic (unused selection count over remaining fighters). Hard's model has no opponent magic at all. Certainly suppressed magic is never sampled. |
| `E` | **Event focus:** each modelled opponent fighter's plausibility is multiplied by exp(0.15 × (its own best Duel Power under the public event − the mean)), so fighters the event favours are expected more often. |
| `ME` | Both. |
| `S`, `MS`, `MSE` | **Magic timing in the lookahead:** each fighter's with-magic and without-magic variants both enter the shortlist (8), so the play-outs judge holding magic. |
| `ME3`, `M3E3` | Stronger settings: event focus 0.3; 3 magic samples. |
| `M30E` | `ME` with 30 instead of 20 modelled fighters (more computation). |
| `K`, `MEK*` | **Level-1 stance model:** a share (0.3/0.5/0.7) of each modelled fighter's stance distribution comes from the stance that would beat the CPU's own remaining fighters. |

**Tuning results** (master seed 7001, 1,000 sets per row; the current Expert, `initial`, won 52.2% ± 3.4
against Hard on these seeds):

| Variant | Against Hard | Paired difference | Head-to-head against `initial` |
|---|---|---|---|
| `M` | 54.0% ± 3.1 | +1.8 ± 3.7 | 54.0% ± 3.1 |
| `E` | 54.0% ± 3.2 | +1.8 ± 2.6 | 49.0% ± 2.3 |
| `ME` | 54.8% ± 3.4 | +2.6 ± 3.7 | 53.2% ± 2.9 |
| `S` | 51.9% ± 3.4 | −0.3 ± 1.7 | 49.2% ± 1.1 |
| `MS` | 54.1% ± 3.2 | +1.9 ± 3.7 | 53.3% ± 3.0 |
| `MSE` | 53.8% ± 3.4 | +1.6 ± 3.7 | 52.0% ± 2.8 |
| `ME3` | 54.7% ± 3.3 | +2.5 ± 3.8 | 52.8% ± 3.1 |
| `M3E3` | 54.2% ± 3.4 | +2.0 ± 3.8 | 49.3% ± 2.8 |
| `M30E` | 55.9% ± 3.3 | +3.7 ± 3.9 | 50.3% ± 3.0 |
| `K` | 51.2% ± 3.3 | −1.0 ± 3.1 | 49.7% ± 2.6 |
| `MEK` (0.5) | 51.8% ± 3.2 | −0.4 ± 3.9 | 52.3% ± 2.9 |
| `MEK3` (0.3) | 54.8% ± 3.3 | +2.6 ± 3.9 | 52.3% ± 3.2 |
| `MEK7` (0.7) | 53.4% ± 3.2 | +1.2 ± 4.2 | 51.4% ± 3.1 |

On the tuning seeds no candidate is separated from the current Expert. Magic timing (`S`) and the
level-1 stance model (`K`) add nothing, so they were removed rather than kept as unused settings.
Stronger settings and more modelled fighters (`M30E`, 50% more evaluations) do not clearly add to
`ME`. **`ME` was chosen for the evaluation run** because it improved both comparisons at the
standard computation, and it was the only candidate run on the evaluation seeds.

**Evaluation result** (master seed 2026121301, 2,000 sets per row, run once):

| Strategy | Against Hard (Adaptive) |
|---|---|
| Current Expert (`initial`) | 51.1% ± 2.3 (not separated) |
| Candidate `ME` | **55.5% ± 2.2** (separated) |
| Paired difference `ME` − `initial` | **+4.4 ± 2.4 points** (separated) |
| Head-to-head `ME` against `initial` | 50.1% ± 2.1 (no difference) |

**Decision.** `ME` is adopted as `Budget.STANDARD` (opponent magic 2, event focus 0.15). In a single
pre-chosen comparison on independent seeds it is the first Expert separated from Hard, with a
separated paired improvement.

**Confirmation after the decision** (no further selection; same `ME`):

- **The committed evaluation, regenerated** ([evaluation.md](evaluation.md), master seed 2026121207,
  2,000 sets per row). Only the Expert rows changed:

  | Personality | Expert against Hard before | After |
  |---|---|---|
  | Adaptive | 52.2% ± 2.3 (not separated) | 52.3% ± 2.3 (separated, only just) |
  | Aggressive | 52.1% ± 2.3 (not separated) | 53.6% ± 2.2 |
  | Defensive | 51.0% ± 2.2 (not separated) | 53.1% ± 2.2 |
  | Tactical | 50.7% ± 2.1 (not separated) | 51.1% ± 2.3 (not separated) |
  | Combo | 52.6% ± 2.1 | 55.7% ± 2.3 |
  | Gambler | 54.6% ± 2.3 | 54.9% ± 2.3 |

  Expert against Normal is 60.9% ± 2.5 (before 59.9%). Hard and every other row are identical.
- **Paired, on those seeds** (`ExpertRefinementExperiment`, master 2026121207): `ME` − `initial`
  against Hard is +0.2 ± 2.5 points. The first Expert was tuned on these seeds (m = 20 was the best
  of six settings there), so this figure leans towards the old Expert. Head-to-head on the fresh
  seed 2026121208: `ME` wins 52.7% ± 1.9.
- **All three seed sets together** (inverse-variance pooling of the paired differences against
  Hard): the clean evaluation and the confirmation give **+2.4 ± 1.7 points**; adding the tuning
  run gives +2.4 ± 1.6. Head-to-head against the old Expert, pooled over the three runs:
  **51.9% ± 1.3**.

**Reading.** The refinement is a modest, consistent gain of about 2–3 points against Hard, never a
loss in any personality or seed set, and slightly ahead of the old Expert head-to-head. It is not a
large step. Tactical Expert is still not separated from Tactical Hard, and Adaptive only just. The
single evaluation's +4.4 was at the high end of what the confirmation supports.

**Limitation.** The gain over the old Expert head-to-head is small (51.9% ± 1.3 pooled; 50.1% on the
evaluation seeds). The gain is a better
model of how a Hard-like opponent plays (its magic and the event's favourites), not a generally
stronger player. Further gains would need a different kind of reasoning: candidates `S` and `K` were
the attempts at magic timing and level-1 prediction, and neither helped. Per the owner, no new
strategy generation is started now.

**Golden decisions.** `golden/cpu2-dev-e5-wave4-decisions.txt` was re-recorded for the Expert lines
only, once, before E7 is merged. cpu2 exists only in development matches. The local database holds 96
cpu2 matches, all development. Of its 19 Expert matches, 18 are complete; one (created by a test run)
is still drafting and would continue with the refined Expert. Its stored decisions stay as they are.
40 of the 60 `cpu2-expert-*` lines changed, and the 180 lines of the other 24
strategies are byte-identical. After E7's approval, cpu2 is frozen: a behaviour change is a new
generation (ADR-0010).
