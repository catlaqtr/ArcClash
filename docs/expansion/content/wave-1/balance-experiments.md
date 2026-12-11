# Wave 1 balance experiments (R1–R8)

> **Measurement only.** Variants rewrite content values **in memory** in the simulation (test code),
> on the frozen baseline `wave1-baseline-1`. The bots' numbers flag candidates for human playtesting;
> they never decide content (CLAUDE.md). Only the owner's approved balance iteration 1 is applied to
> `dev-e5-wave1`; everything else here stays experimental.

## Part 3: the held candidates as one experimental pack (2026-12-10)

Variant A (`I1`, with the name-only correction `GG`: Gold Tooth's ability is Gilded Grab) is the
approved Wave 1 development content. The held candidates are playable together as
`dev-e5-wave1-held`, generated from the baseline with variant `HC` = `I1` + `VOd` + `R5c` + `R8`
(plus `GG`):

- **Void Oracle 5 / 7 / 5, reclassified STRONG** (VOd), the owner's requested version; its double
  negation unchanged (`Wave1BaselineTest` checks the ability and the 5/7/5 STRONG line). The first
  held pack used 5 / 7 / 4 EXCEPTIONAL (VOb); it is kept for comparison as variant `HCb`.
- **R5c** = R5b without its Kage Master change: Flame Weaver amplify 2 + ATK +1; Vow Keeper 5/7/4,
  one shield charge + DEF +3; Powder Monkey opposing DEF −3 only. The owner keeps Kage Master
  unchanged until a better proposal exists, and `Wave1BaselineTest` checks it.
- **R8**: Aegis one shield charge + DEF +2.

Same seeds, decks and strategies as parts 1 and 2 (2,000 seeds, 36,000 sets; full table:
[simulation/held-candidates-comparison-2000-seeds.md](simulation/held-candidates-comparison-2000-seeds.md)).
The rename `GG` changes no outcome, so the runs measure the variants without it.

| Measure (pooled) | Baseline | A | Held candidates (`HC`, Void Oracle 5/7/5 STRONG) | First held pack (`HCb`, 5/7/4 EXCEPTIONAL) |
|---|---|---|---|---|
| Faction spread | 11.4 pts | 8.9 | 8.3 | 8.5 |
| Faction spread, synergy self-play | 22.8 pts | 17.8 | 18.0 | 18.0 |
| Mage duel win | 46.4 | 46.4 | 47.0 [46.6–47.5] | 46.9 [46.4–47.3] |
| EXCEPTIONAL cards | 39.2 | 40.2 | 42.9 [41.7–44.2] (Void Oracle no longer counted) | 41.3 [40.2–42.5] |
| STRONG cards | 45.4 | 46.1 | 45.7 [45.0–46.5] | 46.3 |
| Void Oracle (n ≈ 1,600–1,700) | 22.7 | 22.9 [20.1–25.9] | **37.0 [33.8–40.2]**; ability decisive 11.4 [9.5–13.8] | 29.3 [26.3–32.5]; decisive 8.8 |
| Flame Weaver | 34.3 | 35.2 | 42.7 [40.9–44.6] | 42.7 |
| Vow Keeper (n ≈ 1,500) | 35.1 | 35.9 | 41.8 [38.3–45.3] | 42.6 |
| Powder Monkey (n ≈ 1,850) | 31.2 | 31.2 | 37.2 [34.1–40.3] | 37.1 |
| Kage Master (unchanged) | 34.0 | 34.7 | 34.5 | 34.6 |
| Aegis decisive (n ≈ 1,640) | 8.8 | 10.3 | 15.2 [12.9–17.7] | 15.1 |
| Five-of-one rosters, set win (synergy) | 74.2 | 75.2 | 75.5 | 75.3 |
| 2+2+1 rosters (n ≈ 670) | 26.3 | 25.5 | 24.9 | 25.2 |
| Characters outside 40–60% (informational) | 24 | 21 | 20 | 19 |

The held changes lift their own cards by 6–14 points and leave the factions and roster profiles where
A put them. At 5/7/5 Void Oracle gains 14 points over A, twice the 5/7/4 gain. In the Duel Lab, Aegis
with one charge now stops Gilded Grab but not Plunder (scenario P2 flips to the Pirate), and Void
Oracle beats Lionheart 27–26 in N1. They stay experimental until targeted playtesting.

## Part 2: balance iteration 1 and the R3 investigation (2026-12-10)

The owner approved R1b, R2b and the Plunder part of R6 as **balance iteration 1** (`I1`, applied to
`dev-e5-wave1`; see the [README](README.md#balance-iteration-1-approved-2026-12-10)) and asked for R3
to be investigated separately on top of it. Full table:
[simulation/iteration-1-comparison-2000-seeds.md](simulation/iteration-1-comparison-2000-seeds.md)
(every character and magic card, 95% intervals and sample sizes).

```bash
cd backend
./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Dsimulation.wave1.base=baseline \
  "-Dsimulation.wave1.experiments=I1;I1+T3;I1+T3b;I1+CP;I1+T3b+CP;I1+VOa;I1+VOb;I1+VOc;I1+VOd;I1+R5b;I1+R8" \
  -Djacoco.skip=true
```

Same master seed (20261209), 2,000 seeds, the same decks and the same three strategies as part 1.
Brackets are cluster-robust 95% intervals; `n` counts trials.

### Variants of part 2

| Name | Exact change |
|---|---|
| **A = `I1`** | R1b (Stone Wall 4/10/5 MODERATE, Iron Charger 7/8/6, Shield Maiden 6/8/7, Unbroken Line DEF +3 without the shield) + R2b (Cutlass Brawler 8/7/6, Arcane Scholar 8/6/7) + Plunder steals 2 |
| **B = `I1+T3b`** | tier III keeps exactly one point over tier II (Mage: one point and its amplify), but that point moves off the faction's main attacking stat: Ninja Pack III ATK +2 SPD +1 → ATK +1 DEF +1 SPD +1; Pirate Crew III ATK +3 → ATK +2 SPD +1; Mage Circle III ATK +2 DEF +1, amplify 1 → ATK +1 DEF +2, amplify 1; Knight Guard III unchanged (its extra point, ATK, is already off DEF) |
| **C = `I1+T3b+CP`** | B plus cross-faction pairs one point higher: Surprise Raid ATK +2 → +3, Tide Ambush ATK +1 SPD +1 → ATK +2 SPD +1, Warded Charge DEF +2 → +3, Shielded Casting ATK +2 → +3. Partnerships unchanged; same-faction pairs and chains unchanged. A chain rises only where it would otherwise no longer beat the pair it replaces (specification 10): Hit and Run ATK +2 SPD +1 → ATK +3 SPD +1, Arcane Ambush ATK +3 → +4, Silent Vanguard ATK +2 DEF +1 → ATK +3 DEF +1; Spellguard Formation (ATK +1 DEF +3) still beats Warded Charge (DEF +3) unchanged |
| `I1+CP` | CP without T3b, to separate the two |
| `I1+T3` (reference only) | the part-1 T3 on top of A. **Not a candidate:** it makes tier III equal to tier II for Ninja, Pirate and Knight (`Wave1BaselineTest` records this) |
| `I1+VOa`–`I1+VOd` | Void Oracle stat-budget probes, its double negation unchanged: VOa 5/6/5, VOb 5/7/4, VOc 6/6/4 (all EXCEPTIONAL, 16), VOd 5/7/5 reclassified STRONG (17) |
| `I1+R5b`, `I1+R8` | the held candidates R5b and R8 on top of A |

**Tier III against tier II.** Under the approved tier ladder every tier III already prints exactly one
point more than tier II (Mage: one point plus amplify 1), the smallest whole-point margin. A tier III
that is one point lower (T3) therefore equals tier II, which the owner ruled out. B is the largest
reduction that keeps the margin: the point stays, but moves to a stat that the stance doubles less
often. `Wave1BaselineTest` checks that A, B, C and `I1+CP` keep each tier above the one below and every
chain above its pair.

**Unbroken Line.** DEF +3 against Shield Wall's DEF +2: one point more, the same margin as Hundred
Shadows, Grand Ritual, Hit and Run, Arcane Ambush and Silent Vanguard over their pairs (Full Broadside
and Spellguard Formation are two points over). `ContentValidator` raises no `CHAIN_NOT_STRONGER`. When
active it still wins 76.5% [75.4–77.6] of its side-duels (79.0% before).

### Results

| Measure | Baseline | A | B | C | `I1+CP` | `I1+T3` (ref.) |
|---|---|---|---|---|---|---|
| Faction spread, pooled | 11.4 pts | 8.9 | 9.0 | 8.6 | 8.6 | 9.3 |
| Faction spread, synergy self-play | 22.8 pts | 17.8 | 18.2 | 17.9 | 17.5 | 19.0 |
| Knight duel win, pooled | 57.8 [57.4–58.3] | 55.4 [54.9–55.8] | 55.4 [55.0–55.9] | 55.1 [54.7–55.6] | 55.1 [54.6–55.6] | 55.6 |
| Five-of-one roster set win (synergy, n ≈ 1,970) | 74.2 [71.8–76.5] | 75.2 [72.8–77.5] | 73.8 [71.4–76.1] | 72.4 [69.9–74.7] | 74.1 [71.7–76.4] | 63.7 [61.1–66.3] |
| 4+1 (n ≈ 2,090) | 42.5 | 43.4 | 43.8 | 42.2 | 41.8 | 48.2 |
| 3+2 (n ≈ 2,670) | 49.3 [47.1–51.5] | 47.5 [45.4–49.7] | 48.3 [46.1–50.4] | 49.1 [46.9–51.2] | 48.2 | 51.3 |
| 3+1+1 (n ≈ 595) | 26.2 [21.8–31.1] | 28.5 [23.9–33.5] | 28.3 | 29.8 [25.1–34.9] | 30.3 | 31.0 |
| 2+2+1 (n ≈ 670) | 26.3 [22.2–30.9] | 25.5 [21.4–30.2] | 25.5 | 30.3 [25.9–35.1] | 29.3 | 27.0 |
| Partner duo decks, set win (pooled) | 69.8 [68.8–70.7] | 69.4 | 69.5 | 70.4 [69.5–71.4] | 70.4 | 68.9 |
| Non-partner duo decks | 54.3 [53.4–55.3] | 54.4 | 54.3 | 52.3 [51.3–53.2] | 52.3 | 53.4 |
| Tier III win when selected (synergy) | 62.7 | 62.6 | 61.8 | 61.1 | 61.9 | 55.2 |
| Tier II win when selected (synergy) | 48.8 | 49.3 | 49.6 | 49.0 | 48.8 | 52.1 |
| Partnership win (synergy) | 51.7 | 51.5 | 51.8 | 53.8 | 53.3 | 54.0 |
| Cross pair win (pooled, n ≈ 38,000) | 52.2 [51.5–52.8] | 52.2 | 52.3 | 57.9 [57.3–58.5] | 57.8 | 52.9 |
| Same-faction chain win (pooled, n ≈ 41,000) | 71.4 | 71.5 | 71.5 | 70.2 | 70.2 | 70.8 |
| Two-faction chain win (pooled, n ≈ 5,100) | 65.2 [63.4–67.0] | 63.4 | 63.5 | 64.8 [63.0–66.6] | 64.7 | 63.7 |
| Three-faction chain win (pooled, n ≈ 2,050) | 47.3 [44.2–50.5] | 45.7 [42.7–48.7] | 45.7 | 53.0 [49.9–55.9] | 53.0 | 46.0 |
| Three-faction chain win (synergy, n ≈ 40) | 44.7 [25.6–65.5] | 46.3 [28.9–64.7] | 46.2 | 65.8 [44.7–82.1] | 65.0 | 52.4 |

Chain activation (share of side-duels with a chain, identical in every variant because no bot plans
for a chain): same-faction 14.4% pooled (5.5% random play, 33.5% synergy play); two-faction 1.8%
(2.4%, 0.7%); three-faction 0.7% (1.0%, 0.1%). Per chain when selected (pooled, A → C): Hit and Run
59.6 → 64.2 (n ≈ 2,830), Spellguard Formation 68.0 → 65.6 (n ≈ 2,310), Arcane Ambush 45.0 → 53.3
(n ≈ 925), Silent Vanguard 46.3 → 52.7 (n ≈ 1,130); intervals about ±2.5 to ±4.5 points.

| Card (pooled duel win, n ≈ per run) | Baseline | A | B | C |
|---|---|---|---|---|
| Stone Wall (n 6,696 → 3,272) | 72.4 [70.9–73.9] | 55.5 [53.1–57.9] | 55.7 | 55.2 |
| Iron Charger | 67.8 [66.5–69.2] | 60.6 [59.0–62.2] | 60.5 | 60.4 |
| Shield Maiden | 67.0 | 64.7 [63.2–66.3] | 64.8 | 64.1 |
| Cutlass Brawler | 64.3 | 55.6 [53.9–57.2] | 55.1 | 55.7 |
| Arcane Scholar | 60.6 | 51.6 [49.9–53.3] | 51.3 | 51.3 |
| Night Hawk (unchanged) | 51.8 | 57.8 [56.4–59.2] | 57.7 | 58.1 |
| Dawn Sentinel (unchanged) | 63.0 | 64.8 | 64.8 | 64.6 |
| Reef Warden (unchanged) | 64.5 | 67.2 | 67.2 | 67.3 |
| Void Oracle | 22.7 [20.0–25.7] | 22.9 | 23.0 | 22.6 |
| Plunder decisive (n ≈ 1,790) | 31.9 [29.0–35.0] | 23.6 [21.0–26.5] | 24.5 | 25.8 |

Stone Wall is drafted half as often after its change: the greedy bot drafts by stat total, and 19
is now below most of the cards it is offered.

### Void Oracle without losing its double negation

Its ability already uses both of the two effect components a character may have (Q-20), so only its
stat budget or its strength class can change. It acts in 100% of its duels (nearly every opponent has
an ability) but decides only 8.0% [6.3–10.1].

| Variant | Stats | Class | Duel win (pooled, n ≈ 1,650) | Ability decisive |
|---|---|---|---|---|
| A | 5 / 6 / 4 | EXCEPTIONAL 15 | 22.9 [20.1–25.9] | 8.0 |
| VOa | 5 / 6 / 5 | EXCEPTIONAL 16 | 28.4 [25.5–31.5] | 9.3 |
| VOb | 5 / 7 / 4 | EXCEPTIONAL 16 | 29.5 [26.6–32.7] | 8.6 |
| VOc | 6 / 6 / 4 | EXCEPTIONAL 16 | 27.9 [25.0–31.0] | 10.0 |
| VOd | 5 / 7 / 5 | STRONG 17 | 36.9 [33.7–40.1] | 11.0 |

Inside the EXCEPTIONAL band the best probe (VOb) gains about 6.5 points; reclassifying the double
negation as STRONG (17 points) gains 14. Bots never commit magic into it on purpose or hold it for a
big ability, so the human value of the card is likely higher than measured (Duel Lab N1–N2).

### Held candidates on top of A

| Card | A | `I1+R5b` | `I1+R8` |
|---|---|---|---|
| Flame Weaver | 35.2 | 42.8 [40.9–44.6] | 35.2 |
| Vow Keeper | 35.9 | 42.5 [39.1–46.0] | 36.2 |
| Powder Monkey | 31.2 | 37.4 [34.3–40.5] | 31.1 |
| Aegis decisive | 10.3 [8.4–12.5] | 10.4 | 14.8 [12.6–17.4] |

### Reading part 2

- **Iteration 1 did what it was meant to.** Stone Wall, Iron Charger, Cutlass Brawler, Arcane Scholar
  and Plunder moved by more than their intervals; the faction spread fell from 11.4 to 8.9 points
  pooled and from 22.8 to 17.8 in synergy self-play. Nothing else in the pack changed.
- **B alone does almost nothing** for five-of-one rosters (75.2 → 73.8, inside the interval). With
  tier III held one point above tier II, the tier is no longer the lever it was in part 1.
- **C helps mixed rosters modestly and measurably**: 2+2+1 25.5 → 30.3 and three-faction chains
  45.7 → 53.0 pooled, while five-of-one rosters fall only 75.2 → 72.4 (intervals overlap).
  Cross pairs gain 5.7 points when active; the partnership win rises 2.3 points because Wave 1's
  four cross pairs all belong to the two partnerships.
- **A structural limit of Wave 1**: every cross-faction pair (Ninja → Pirate, Pirate → Ninja,
  Mage → Knight, Knight → Mage) belongs to a partnership, so strengthening cross pairs helps partner
  decks (+1.0 point) and cannot help non-partner mixes, which lose 2.1 points. Non-partner decks
  only gain through the two three-faction chains.
- **Same-faction chains are the most frequent strong synergy**: active in a third of synergy-bot
  duels and winning 70–77% when active. The owner ruled out weakening them while strengthening
  cross chains substantially, so they are left as they are; human play should judge them.
- **No variant changes the Defense stance's lead** (58.3% pooled in A) or the remaining Knight lead
  in synergy self-play (62.1%), which comes from the bots' stance rule (part 1).

## Part 1 (first review, 2026-12-09): baseline and method

| Setting | Value |
|---|---|
| Frozen baseline | `backend/src/test/resources/content/wave1-baseline-1/` (`wave1-baseline-1`), a byte copy of the first Wave 1 proposal |
| Baseline content hash | `4ea886fb9fbfd8da7354509538c87e626fca85ea1e63412777d9aea8ced7b9e8`, pinned by `Wave1BaselineTest` |
| Variants | `Wave1Variants` (test code); `Wave1BaselineTest` checks each is valid content with no `STRENGTH_MISMATCH` or `CHAIN_NOT_STRONGER` warning and the baseline's cards and ready deck |
| Seeds and strategies | master seed 20261209, 2,000 seeds × 18 sets = 36,000 Quick Duels per run; `v3-random`, `v3-greedy`, `v3-synergy`, all six pairings |
| Decks | built once from the baseline with the same deck stream, so every run meets the same decks |
| Full table | [simulation/experiments-2000-seeds.md](simulation/experiments-2000-seeds.md) (every variant, every measure) |

```bash
cd backend
./mvnw test -Dtest=Wave1Simulation -Dsimulation.wave1.seeds=2000 -Dsimulation.wave1.base=baseline \
  "-Dsimulation.wave1.experiments=R1;R1b;R2;R2b;T3;SF;CF;CF2;T3+SF;T3+CF;T3+CF2;SF+CF;T3+SF+CF;T3+SF+CF2;R4;R5;R5b;R6;R7;R8;PKG" \
  -Djacoco.skip=true
```

Output: `backend/target/simulation/wave1/experiments/<run>/` (report and metrics per run) and
`comparison.md`. Variants combine with `+` and apply left to right. Any later balance iteration is
compared against `wave1-baseline-1` the same way.

## Part 1: Variant definitions

Stats are ATK / DEF / SPD. "+1 point" means one stat point of printed value.

| Variant | Exact change against the baseline |
|---|---|
| **R1** | Stone Wall 5/10/6 WEAK → 4/10/5 MODERATE; Iron Charger 7/8/7 → 7/7/7; Shield Maiden 6/9/6 → 6/8/7; Knight Guard III ATK +1 DEF +2 → DEF +2; Unbroken Line DEF +3 and one shield → DEF +3 |
| **R1b** | R1 without the tier III change (tested in T3) and with Iron Charger 7/8/6 instead of 7/7/7 |
| **R2** | Cutlass Brawler 9/7/6 → 8/7/6; Arcane Scholar 8/7/7 → 8/6/7; Night Hawk 8/6/8 → 7/6/8; Iron Charger → 7/7/7 |
| **R2b** | Cutlass Brawler → 8/7/6 and Arcane Scholar → 8/6/7 only |
| **T3** | tier III one point lower: Ninja ATK +2 SPD +1 → ATK +2; Pirate ATK +3 → ATK +2; Knight ATK +1 DEF +2 → ATK +1 DEF +1; Mage ATK +2 DEF +1 + amplify 1 → ATK +1 DEF +1 + amplify 1 |
| **SF** | same-faction pairs and chains one point lower: Shadow Relay ATK +1 SPD +1 → ATK +1; Boarding Wave ATK +2 → ATK +1; Shield Wall DEF +2 → DEF +1; Arcane Resonance ATK +1 DEF +1 → ATK +1; Hundred Shadows → ATK +1 SPD +1; Full Broadside (ATK +2, opposing DEF −2) → ATK +2; Unbroken Line → DEF +2; Grand Ritual (ATK +2 DEF +1 + amplify 1) → ATK +1 DEF +1 |
| **CF** | every cross-faction synergy one point higher: both partnerships (Raiders' Accord Ninja ATK +2, Pirate ATK +1 SPD +1; Warded Arcanum Knight ATK +1 DEF +1, Mage ATK +1 DEF +1), the four cross pairs (Surprise Raid ATK +3, Tide Ambush ATK +2 SPD +1, Warded Charge DEF +3, Shielded Casting ATK +3) and the four cross chains (Hit and Run ATK +3 SPD +1, Spellguard Formation ATK +2 DEF +3, Arcane Ambush ATK +4, Silent Vanguard ATK +3 DEF +1) |
| **CF2** | CF without the partnership changes (cross pairs and chains only) |
| **R4** | Void Oracle 5/6/4 → 5/6/5, suppress opposing ability + DEF +2 (no magic suppression); Sea Witch suppress opposing magic + ATK +1; Hex Binder suppress opposing ability + ATK +1 |
| **R5** | Flame Weaver amplify 2 + ATK +1; Kage Master ATK +1 per drafted Ninja (**its second clause was dropped by mistake; see R5b**); Vow Keeper 5/7/3 → 5/7/4, one shield charge + DEF +3; Powder Monkey opposing DEF −3 only |
| **R5b** | R5 with Kage Master keeping its second clause (ATK +1 per drafted Ninja; ATK +2 after a Ninja) |
| **R6** | Plunder steals 2 ATK instead of 3; Rally Banner DEF +1 + 1 per Knight → DEF +1 per Knight |
| **R7** | Ninja Pack I SPD +1 → ATK +1 |
| **R8** | Aegis two shield charges + DEF +1 → one charge + DEF +2 |
| **PKG** | T3 + SF + CF2 + R1b + R2b + R4 + R5b + R6 + R8 (the candidate package; later entries win on overlaps) |

Two deviations from the R table in [simulation-findings.md](simulation-findings.md): R1 here keeps
Unbroken Line at DEF +3 without a shield rather than DEF +2 with a shield (the validator compares
printed values, so DEF +2 plus a shield against Shield Wall's DEF +2 raises `CHAIN_NOT_STRONGER`), and
Knight Guard III became DEF +2 rather than DEF +2 SPD +1.

## Part 1: Key results

Pooled = all six pairings; synergy = `v3-synergy` self-play. The full table has every pairing.

| Measure | base | R1 | R1b | R2b | T3 | SF | CF | CF2 | T3+CF | T3+CF2 | T3+SF+CF | T3+SF+CF2 | R4 | R5b | R6 | R7 | R8 | PKG |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Faction spread, pooled (pts) | 11.4 | 5.1 | 6.8 | 13.3 | 11.9 | 11.3 | 11.0 | 11.2 | 11.3 | 11.6 | 11.1 | 11.3 | 11.3 | 11.3 | 11.4 | 11.5 | 11.5 | 9.2 |
| Knight duel win, pooled | 57.8 | 53.1 | 54.4 | 58.5 | 58.1 | 57.8 | 57.5 | 57.7 | 57.7 | 58.0 | 57.6 | 57.8 | 57.7 | 57.8 | 57.9 | 57.8 | 57.9 | 56.3 |
| Knight duel win, synergy | 64.6 | 58.4 | 61.3 | 65.1 | 65.6 | 64.1 | 64.4 | 64.7 | 65.4 | 65.7 | 64.7 | 65.0 | 64.5 | 64.5 | 64.8 | 64.7 | 64.6 | 65.5 |
| Roster 5 set win (synergy) | 74.2 | 74.9 | 75.6 | 74.4 | 64.1 | 73.5 | 69.7 | 73.1 | 58.1 | 62.9 | 54.5 | 60.1 | 74.5 | 74.3 | 73.7 | 74.2 | 74.2 | 57.5 |
| Roster 4+1 | 42.5 | 41.8 | 42.4 | 43.2 | 46.3 | 41.2 | 38.0 | 41.4 | 41.7 | 45.1 | 41.6 | 44.6 | 42.5 | 42.5 | 42.5 | 42.2 | 42.5 | 45.9 |
| Roster 3+2 | 49.3 | 49.1 | 48.1 | 48.5 | 52.6 | 48.4 | 53.5 | 49.4 | 57.4 | 52.8 | 57.7 | 52.8 | 49.2 | 49.2 | 49.5 | 49.3 | 49.3 | 53.3 |
| Roster 3+1+1 | 26.2 | 26.8 | 27.5 | 27.4 | 29.5 | 29.0 | 25.8 | 27.8 | 29.2 | 31.2 | 33.3 | 35.7 | 25.8 | 26.6 | 26.5 | 26.5 | 26.2 | 35.2 |
| Roster 2+2+1 | 26.3 | 26.0 | 25.5 | 25.7 | 28.6 | 33.3 | 37.4 | 31.1 | 41.4 | 33.6 | 47.9 | 39.3 | 26.2 | 25.9 | 26.6 | 26.8 | 26.3 | 41.1 |
| Deck duo set win, pooled | 69.8 | 69.7 | 69.6 | 69.5 | 69.2 | 68.8 | 73.4 | 70.9 | 72.8 | 70.4 | 71.8 | 69.4 | 70.1 | 69.9 | 69.7 | 69.7 | 69.7 | 69.5 |
| Deck pair-duo | 54.3 | 54.3 | 54.5 | 54.7 | 53.5 | 53.5 | 49.7 | 52.3 | 48.8 | 51.4 | 47.7 | 50.3 | 54.4 | 54.3 | 54.3 | 54.5 | 54.4 | 49.8 |
| Deck ready | 36.9 | 37.6 | 37.3 | 37.3 | 37.3 | 37.2 | 37.6 | 37.4 | 38.1 | 37.7 | 38.6 | 38.2 | 36.6 | 37.0 | 36.8 | 37.1 | 36.9 | 39.1 |
| Tier III win (synergy) | 62.7 | 62.1 | 63.0 | 62.5 | 55.8 | 62.3 | 60.0 | 62.0 | 52.6 | 55.2 | 51.0 | 53.9 | 62.7 | 62.7 | 62.4 | 62.7 | 62.7 | 52.3 |
| Partnership win (synergy) | 51.7 | 52.7 | 51.7 | 51.5 | 54.0 | 53.7 | 60.4 | 53.5 | 63.6 | 55.7 | 66.2 | 57.9 | 51.8 | 51.6 | 51.8 | 51.8 | 51.7 | 58.5 |
| Cross pair win (synergy) | 45.6 | 46.8 | 45.3 | 44.0 | 47.5 | 52.3 | 55.5 | 52.2 | 57.0 | 53.6 | 64.6 | 60.4 | 45.3 | 44.9 | 45.9 | 45.2 | 45.6 | 59.5 |
| 2-faction chain win (synergy) | 47.9 | 48.4 | 48.4 | 42.0 | 50.5 | 63.9 | 66.5 | 61.1 | 68.9 | 62.5 | 79.0 | 78.1 | 47.9 | 47.9 | 47.9 | 48.4 | 47.9 | 76.0 |
| SPEED stance win, pooled | 37.8 | 37.9 | 38.4 | 39.3 | 37.7 | 37.6 | 37.7 | 37.7 | 37.5 | 37.5 | 37.5 | 37.4 | 38.0 | 37.7 | 37.8 | 37.3 | 37.8 | 39.1 |
| EXCEPTIONAL win, pooled | 39.2 | 40.1 | 40.0 | 39.6 | 39.6 | 38.7 | 40.0 | 39.6 | 40.4 | 39.9 | 39.4 | 39.0 | 40.9 | 39.7 | 39.2 | 39.0 | 39.3 | 42.6 |
| Characters outside 40–60% | 24 | 22 | 22 | 21 | 22 | 28 | 24 | 24 | 23 | 24 | 25 | 26 | 23 | 22 | 26 | 23 | 24 | 20 |

| Card (pooled duel win; magic: decisive rate) | base | R1 | R1b | R2 | R2b | R4 | R5 | R5b | R6 | R8 | PKG |
|---|---|---|---|---|---|---|---|---|---|---|---|
| Stone Wall | 72.4 | 53.4 | 54.4 | 70.5 | 72.4 | 72.4 | 72.3 | 72.3 | 72.5 | 72.4 | 55.0 |
| Iron Charger | 67.8 | 44.0 | 59.0 | 48.0 | 68.6 | 67.8 | 67.7 | 67.7 | 68.0 | 67.8 | 60.7 |
| Shield Maiden | 67.0 | 61.8 | 62.5 | 67.9 | 68.7 | 66.8 | 66.9 | 66.9 | 67.0 | 66.9 | 63.8 |
| Cutlass Brawler | 64.3 | 68.2 | 67.9 | 56.0 | 54.2 | 64.2 | 64.3 | 64.3 | 64.4 | 64.4 | 55.3 |
| Arcane Scholar | 60.6 | 64.3 | 63.6 | 51.5 | 48.0 | 60.4 | 60.5 | 60.5 | 60.7 | 60.6 | 51.1 |
| Night Hawk | 51.8 | 56.7 | 56.0 | 48.0 | 53.2 | 51.7 | 51.8 | 51.8 | 51.9 | 51.8 | 59.1 |
| Void Oracle | 22.7 | 23.4 | 23.0 | 23.5 | 22.5 | 37.7 | 22.8 | 22.7 | 22.8 | 22.7 | 39.4 |
| Sea Witch | 31.9 | 32.7 | 32.6 | 31.7 | 32.2 | 37.1 | 31.5 | 31.5 | 31.5 | 31.9 | 34.9 |
| Hex Binder | 34.1 | 34.6 | 35.0 | 34.1 | 33.6 | 40.2 | 34.0 | 34.0 | 34.1 | 34.1 | 40.4 |
| Flame Weaver | 34.3 | 35.6 | 35.2 | 35.9 | 34.7 | 34.3 | 41.6 | 41.6 | 34.3 | 34.3 | 43.3 |
| Kage Master | 34.0 | 33.9 | 34.3 | 34.4 | 34.6 | 33.7 | 29.1 | 34.6 | 34.0 | 34.0 | 34.8 |
| Vow Keeper | 35.1 | 37.5 | 35.8 | 36.8 | 34.7 | 35.4 | 41.3 | 41.3 | 35.1 | 35.4 | 43.4 |
| Powder Monkey | 31.2 | 31.5 | 31.2 | 31.4 | 30.9 | 31.0 | 36.6 | 36.6 | 30.7 | 31.0 | 36.2 |
| Plunder (decisive) | 31.9 | 32.1 | 31.9 | 30.3 | 30.8 | 31.7 | 32.3 | 32.2 | 22.7 | 31.9 | 26.7 |
| Rally Banner (decisive) | 18.5 | 21.3 | 20.0 | 18.5 | 18.3 | 18.6 | 18.9 | 19.2 | 15.2 | 18.6 | 18.6 |
| Aegis (decisive) | 8.8 | 11.2 | 10.5 | 8.8 | 9.0 | 8.8 | 9.1 | 9.0 | 8.8 | 12.5 | 15.4 |

The roster-profile shares stay identical across runs (5: 24.9%, 4+1: 26.1%, 3+2: 33.1%, 3+1+1:
7.5%, 2+2+1: 8.5%): the synergy bot drafts by roster shape and does not react to synergy values.

## Part 1: Additional baseline measures

| Measure | WEAK | MODERATE | STRONG | EXCEPTIONAL |
|---|---|---|---|---|
| Ability acted (pooled) | 40.4% | 46.6% | 78.6% | 90.0% |
| Ability decisive (pooled) | 6.1% | 8.8% | 16.9% | 22.4% |
| Duel win, random self-play | 63.2% | 46.6% | 45.0% | 42.0% |

| Stat | Average (60 cards) | Ninja | Pirate | Knight | Mage |
|---|---|---|---|---|---|
| ATK | 6.77 | 6.53 | 7.00 | 6.47 | 7.07 |
| DEF | 6.27 | 5.13 | 5.80 | 8.00 | 6.13 |
| SPD | 6.08 | 7.47 | 6.33 | 4.73 | 5.80 |

Highest printed stat (the bots' stance; ties go to Attack, then Defense): ATK 33 cards, DEF 17, SPD
10. Knights: DEF 12 of 15. Ninjas: ATK 8, SPD 6, DEF 1.

Three-fighter chain selections (per side-duel): random self-play 2.4% two-faction and 1.0%
three-faction; synergy self-play 0.6% and 0.1%, because that bot drafts single-faction rosters.

## Part 1: Conclusions

### Card-specific findings

- **Stone Wall** (5/10/6 WEAK, stance lock and DEF +1) is the clearest single outlier: 72.4% pooled
  and 64.0% even under random play, so it is not only a bot artifact. 4/10/5 MODERATE brings it to
  53–55% in every combination tested. **Evidence: strong.**
- **Iron Charger at 7/7/7 is a measurement trap**: with ATK equal to DEF the bots switch it to Attack
  stance, and its rate falls to 44% (R1) or 48% (R2) for that reason alone. 7/8/6 (R1b) gives 59%.
- **Cutlass Brawler and Arcane Scholar** at total 21 (R2b) fall from 64.3 and 60.6 to 54.2 and 48.0.
  Night Hawk at 7/6/8 becomes a Speed-stance card for the bots, so R2's Night Hawk change measures
  the stance rule, not the card: leave Night Hawk out.
- **Negation cards** (R4) improve: Void Oracle 22.7 → 37.7, Hex Binder 34.1 → 40.2, Sea Witch
  31.9 → 37.1. Bots never play around negation, and many of their opponents bring no ability or
  magic worth negating, so negation is undervalued here; it needs human play to judge.
- **R5b**: Flame Weaver 34.3 → 41.6, Vow Keeper 35.1 → 41.3, Powder Monkey 31.2 → 36.6. **Kage Master
  is not fixed by any tested change** (R5: 29.1 because R5 dropped its second clause by mistake; R5b:
  34.6). It needs a different proposal (stats or a different scaling), not R5.
- **Plunder** (R6, steal 2): decisive 31.9% → 22.7%, now beside Arcane Surge (25.0%). A 3-point
  steal moves 6 points of Duel Power and more in Attack stance, larger than the +4 counter bonus.
  **Rally Banner** at base 0 changes little (18.5% → 15.2%); its 74% side-win rate follows Knight
  strength, not the card.
- **Aegis** (R8, one charge + DEF +2): decisive 8.8% → 12.5%. **Spell Shield** (7.5%) is wave 4.
- **Paper Crane** (30.6%), **Kraken Caller** (37.7%), **Alchemist** (38.3%) and **Ember Step**
  (39.0%) were not in R1–R8. Paper Crane's forced Defense often hands a Knight or a high-DEF fighter
  its best stance, so a counter it wins may still lose the duel; it needs its own variant.

### Systemic findings

- **Same-faction dominance comes from tier III, not from pairs.** Lowering tier III by one point (T3)
  moves five-of-one rosters from 74.2% to 64.1%; lowering same-faction pairs and chains (SF) alone
  barely changes them (73.5%). Raising cross-faction synergies alone does less (CF 69.7%, CF2
  73.1%). **The combination works best**: T3 + CF2 62.9%, T3 + SF + CF2 60.1%, T3 + SF + CF 54.5%.
- **Raising the partnerships (CF) moves dominance rather than removing it**: duo decks rise to
  72–73% and non-partner duos fall below 50%, and partnerships win 60–66% when active. CF2 (cross
  pairs and chains, partnerships unchanged) keeps duo and pair-duo decks near their baseline.
- **Cross-faction chains overshoot when stacked**: with SF and CF2 together, two-faction chains win
  78% when active (base 47.9%; n about 200 per run in synergy self-play). That points to raising
  cross pairs and either the chains or the same-faction reduction, not both at full strength.
- **Stat budget versus ability strength**: under random play stat total decides (total 22 wins
  65.6%, total 15 wins 36.7%), and EXCEPTIONAL abilities that act in 90% of duels decide only 22%.
  The approved bands (5.2) stay; within them, WEAK cards at 21 rather than 22 and EXCEPTIONAL at 16
  rather than 15 narrow the gap (PKG lifts EXCEPTIONAL from 39.2% to 42.6%).
- **Speed and Ninja**: Speed stance wins 37.8% pooled in every variant, and R7 changes Ninja by
  0.1 point. Speed doubles the lowest average stat (SPD 6.08 against ATK 6.77), and under the bots'
  stance rule Speed is played mostly by fighters that are weak elsewhere. Ninja wins 51.4% under
  random play, so its weakness is mostly the bots' stance rule.
- **Mage** stays 45–47% in every variant; its weak cards are the negation and magic-dependent ones
  (R4, R5b lift it to 47.1% in PKG).
- **Three-fighter chains are rare by construction**: they need a third or later duel, a roster with
  the right factions and the right order. Their value is not what limits them.

### Limitations of the simulation strategies

- **The bots' stance rule drives the Knight result.** Greedy and synergy bots always play their
  highest printed stat; 33 of 60 cards play Attack, and 12 of 15 Knights play Defense, which counters
  Attack. No bot predicts or counters a stance. Knights win 51–53% under random play in every
  variant, and Defense wins 57–60% pooled in every variant, Knight changes included. The remaining
  Knight lead in synergy self-play (65.5% in PKG) is this artifact, not card strength.
- **The synergy bot drafts by roster shape only**, so the roster shares never change and it never
  plans a chain; mixed rosters appear only from quad and random decks or failed drafts.
- **Bots commit magic at once** and never hold protection or negation for the right duel.
- Win rates are associations shaped by when the bots play a card; per-card measures in combinations
  inherit all of the above.

## Part 1: candidate package (superseded)

> Superseded on 2026-12-10: the owner approved only R1b, R2b and Plunder at 2 (part 2) and held the
> rest.

PKG (T3 + SF + CF2 + R1b + R2b + R4 + R5b + R6 + R8) against the baseline: faction spread 11.4 →
9.2 points pooled; five-of-one rosters 74.2% → 57.5%; 2 + 2 + 1 rosters 26.3% → 41.1%; characters
outside 40–60% 24 → 20 (range 22.7–72.4% → 30.4–68.2%); Plunder decisive 31.9% → 26.7%; Aegis
8.8% → 15.4%. Two-faction chains at 76% when active are its main new risk. Every number here is bot
play on 2,000 seeds; human playtests decide.
