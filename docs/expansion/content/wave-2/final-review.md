# Wave 2 content review (2026-12-12)

> Review of the development pack `dev-e5-wave2` against the approved expansion specification v1.0,
> the roadmap, the partnership map and the Wave 1 conventions (specification 19, step 7). Balance is
> not the goal: comprehensive balancing is E10, and the current CPU strategies cannot judge it.

## Approval (owner, 2026-12-12)

The owner approved the **complete Wave 2 collection as development content**, subject to future
comprehensive balancing, and all seven decisions below:

- **W2-1:** Blood Pact, Dread Marquis, Alpha Wolf and Chaos Imp with their current values. Abilities
  above +4 are acceptable when justified by meaningful drawbacks, activation conditions, randomness
  and appropriate stat budgets; there is no universal +4 cap.
- **W2-2:** the revised Perfect Parry.
- **W2-3:** the Demon and Undead tier III progression.
- **W2-4:** *Four New Banners* as the ready-made development deck.
- **W2-5:** Crimson Ambush and Final Hunt.
- **W2-6:** identical base stat distributions when the abilities provide meaningful strategic
  differences.
- **W2-7:** the Undead grammar correction ("an Undead").

No balance change follows the approval. The content is unchanged from the reviewed pack (content
hash `c47a7e5c4843…`); nothing is published, `expansion-1` is not created and `prototype-2` stays
the default for new matches.

## Result

The pack meets every approved rule this review checks. The review found **no content defect**:
no stat, strength class, effect value, synergy or rules-text change is proposed. It found and fixed
**four documentation defects** (no content values changed):

| # | Finding | Fix |
|---|---|---|
| F1 | Pact Broker's combination note, Blood Pact's balance note and Duel Lab D3's question still gave the first proposal's "+8 ATK" | corrected to the measured ATK +9 in all (Blood Pact +5 amplified to +7, Pact Broker +2); sheets regenerated |
| F2 | Duel Lab S3's question still described the first proposal's Perfect Parry (own counter bonus +2) | rewritten for the current card (fixed before submission, 2026-12-11) |
| F3 | The findings quoted Flame Blade at 63.3% / 19.8% and Wave 1 faction magic at 55–81% / 6–45% | corrected to the final run: 63.0% / 18.5% and 42–81% / 7–45% |
| F4 | The findings and this review quoted Shogun's iteration-1 figures (33.7% / 24.1%) | corrected to the final run: 38.0% random, 37.9% synergy (n = 58) |

## Review checklist

| Area | Result | Evidence |
|---|---|---|
| **Stat budgets** (5.2: stats 1–10; WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16) | met for all 60: no `STRENGTH_MISMATCH`; each new faction has all four classes (WEAK 4–5, MODERATE 5–6, STRONG 2–3, EXCEPTIONAL 2) | `ContentValidator`, `Wave2PackTest` |
| **Effect complexity** (Q-20: at most two components; checkpoints allowed per effect) | met: 16 new abilities use two components, none more; every effect at an allowed checkpoint | audit of the pack, `ContentValidator` |
| **Distinct identities and strategic diversity** | met. Samurai: counter bonus, anti-counter, stance lock and stance change (10 categories). Demon: self-drawback power, curses, suppression, randomness (9). Undead: duels-played attrition, defeats, comeback conditions, opponent reductions (9). Beast: roster counts, battle order, Attack stance, the highest average printed ATK, 7.5 (10). Where two new abilities use the same effect kind, their amounts, conditions or classes differ (for example Malice Seer's opposing ATK −1 / DEF −1 at MODERATE against Banshee's −2 / −2 at STRONG) | faction sheets, [category coverage](category-coverage.md) |
| **Category coverage** (5.3 guidance: ≥ 5 per faction; each of 16 categories in ≥ 3 of 12 factions) | met with eight factions: 8–12 categories per faction; every category in 3–7 factions; the six categories Wave 1 left in one or two factions now reach three or more | [category coverage](category-coverage.md) |
| **The nine available partnerships** | met: exactly `PartnershipMap.EXPANSION_1` restricted to the eight factions — Ninja–Pirate, Knight–Mage (Wave 1, unchanged) and Ninja–Samurai, Ninja–Demon, Pirate–Undead, Pirate–Beast, Knight–Samurai, Mage–Demon, Demon–Undead; one side entry each (+1 to one stat, or an opponent reduction of 1 for Unholy Covenant's Demon side); both directed pairs of each | `Wave2PackTest`, [magic and synergies](magic-and-synergies.md) |
| **Tier progression** (I 2 drafted, II 3–4, III 5; Wave 1's 1 / 2 / 3 stat points) | met: Samurai 1 / 2 / 3 (+ counter bonus +2 at III, a non-stat extra as Mage has in Wave 1); Demon 1 / 2 / 3 and Undead 1 / 2 / 3 counting an opponent reduction as a point; Beast 1 / 2 / 3 | `Wave2SynergyAndMagicTest`, W2-3 |
| **Chain replacement and strength** | met: every chain replaces the pair of its last two factions where one exists and is worth more (Thousand Cuts > Flowing Blades, Infernal Rite > Hellfire Procession, Army of the Dead > Endless March, Stampede > Pack Hunt, Cycle of Damnation > Grave Offering, Feeding Frenzy > Unleashed, Crimson Ambush > Opening Feint); Final Hunt replaces nothing (no Beast → Samurai pair) | `ContentValidator` (no weaker-chain warning), `Wave2SynergyAndMagicTest` |
| **Stacking and unintended interactions** | no interaction beyond the approved Wave 1 range: the highest Duel Power found for any new card is 78 (Woolly Mammoth), equal to the approved Lionheart's 78; Archfiend with Blood Pact reaches 75. Three interactions to watch are listed under [stacking](#stacking-and-interactions) | Duel Lab search, below |
| **Generated rules text** | accurate for all 60 abilities, 12 magic cards and 52 synergies (each read against its data); two readability notes, not errors, under [rules text](#rules-text) | [catalog](catalog.md) |
| **Intended counter-play** | present for all 60 new characters (`counter` in `design-notes.json`, "Intended counter-play" in the sheets); `Wave2CatalogExportTest` fails if one is missing | faction sheets |
| **Exact preservation of Wave 1** | met: every Wave 1 character, magic card, event and synergy in `dev-e5-wave2` equals `dev-e5-wave1`; since `main`, no file of `dev-e5-wave1`, its four comparison packs, the frozen baseline, `dev-e4-lab` or the Wave 1 documents changed | `Wave2PackTest`, `git diff main` |
| **Wave 1 decks into Wave 2** | met: **Copy to…** creates a new deck only when every card exists in the target, and never changes the original; every documented Wave 1 deck is valid in Wave 2 with the same partnerships | `deckStore.test.ts`, `Decks.test.tsx`, `Wave2DeckBuilderTest`, Playwright `wave2.spec.ts` |
| **Historical matches and rulesets** | met: 418 matches stored (393 before Wave 2; only new test matches were added), the four stored ruleset documents unchanged (`dev-e4-lab`, both `dev-e5-wave1` contents, `dev-e5-wave2`); no golden file, snapshot fixture, migration, prototype content or partnership map changed; `StarterContent.FOR_NEW_MATCHES` is `prototype-2`; `expansion-1` not created | database, `git diff main`, `./mvnw verify` (968 tests) |

## The seven decisions

| # | Decision | Recommendation | Evidence |
|---|---|---|---|
| **W2-1** | Four cards above +4: Blood Pact, Dread Marquis, Alpha Wolf, Chaos Imp | **Approved** with current values. Recommendation was: keep all four unchanged for playtesting. Each has a drawback, a condition or randomness, and none stacks beyond the approved Wave 1 range | [W2-1](#w2-1-the-four-cards-above-4) |
| **W2-2** | Perfect Parry: cancel the opponent's counter bonus and ATK +2, instead of the first proposal's own counter bonus +2 | **Approved.** Recommendation was: accept. It removed **Perfect Parry's own contribution** to counter-bonus stacking (the first proposal's +2 on a Samurai counter, part of the +10 seen in Duel Lab S3); it does not prevent every +10 combination (see stacking, item 3). It also brought the weakest new magic card into line | first proposal: 45.1% win when committed, decisive 9.8%; now 60.7% and 25.7% (random self-play; the other new faction magic 55–71%). The Samurai counter bonus can still reach +10 without it (below) |
| **W2-3** | Demon and Undead tier III count an opponent reduction as a stat point (ATK +1 and opponent DEF −2; DEF +1 and opponent ATK −2) | **Approved.** Recommendation was: accept. It keeps the approved 1 / 2 / 3 progression; the first proposal's four points broke it | the first proposal's tier III gave 4 points; Wave 2 tier III wins 73.8% of side-duels under random play (Wave 1 80.7%) |
| **W2-4** | *Four New Banners* as the ready-made deck | **Approved** (preliminary approval 2026-12-12, confirmed) | the CPU plays Wave 2 cards in every duel of a development match |
| **W2-5** | Two three-faction chains that do not follow partnerships (Crimson Ambush Demon → Ninja → Samurai; Final Hunt Undead → Beast → Samurai, which replaces no pair) | **Approved.** Recommendation was: accept. Specification 10 Q-8 allows non-partner chains, and they give Samurai its third chain and non-partner mixes a reward | `Wave2SynergyAndMagicTest` selects and resolves both; bots activate three-faction chains in 0.1–0.7% of side-duels, so only human play can judge them |
| **W2-6** | Shared stat lines inside a faction (Beast 8 / 5 / 6: Sabertooth, Hunting Panther, Howling Warg; Demon 6 / 6 / 7: Malice Seer, Pact Broker, Chaos Imp) | **Approved.** Recommendation was: accept. Different conditions and effects, so no card is strictly dominated; Wave 1 has the same pattern after iteration 1 | random self-play: Sabertooth 41.8% (acts 14.6%), Panther 39.4% (29.4%), Warg 37.1% (22.9%); Malice Seer 50.8% (94.0%), Pact Broker 48.1% (99.2%), Chaos Imp 54.4% (97.5%) |
| **W2-7** | The rules-text article ("an Undead") | **Approved.** Recommendation was: accept. A one-line `RulesText` change; correct English for vowel-initial factions; no Wave 1 text changes | Wave 1 sheets regenerate identically; `./mvnw verify` passes |

## W2-1: the four cards above +4

| | Blood Pact (Demon magic) | Dread Marquis | Alpha Wolf | Chaos Imp |
|---|---|---|---|---|
| Stats, class | magic card, enhancement; Demon fighters only | 8 / 4 / 6 = 18, STRONG | 7 / 5 / 6 = 18, STRONG | 6 / 6 / 7 = 19, MODERATE |
| Effects | ATK +5, DEF −2 (one effect: a multi-stat change) | Duel Power +6; SPD −2 | Duel Power +5 | one at random, even odds: Duel Power +5 or −1 |
| Condition | none (committed by its owner) | none | at least 3 Beasts drafted this set (played ones count) | none |
| Drawback or limit | −2 DEF (−4 Duel Power if its fighter plays Defense stance); uses the duel's one magic slot | −2 SPD: its SPD 4 loses SPD tie-breaks and Speed stance | nothing without the pack; stats 7 / 5 / 6 below a STRONG average | expected value +2; a −1 can lose a won duel |
| Rules text | "Your fighter gets ATK +5, DEF -2. Only Demon fighters can use this card." | "Price of Power: Your fighter gets Duel Power +6; your fighter gets SPD -2." | "Pack Tactics: If you drafted at least 3 Beast fighters: your fighter gets Duel Power +5." | "Pandemonium: One at random of: your fighter gets Duel Power +5 / your fighter gets Duel Power -1." |
| Acts (random self-play) | every commitment | 97.8% | 25.3% (89.9% in synergy self-play, which drafts packs) | 97.5% |
| Decisive (random / synergy self-play) | 21.7% / 21.0% | 15.4% / 28.2% | 8.0% / 30.8% | 18.4% / 18.9% |
| Duel win rate (random / greedy / synergy) | side wins 63.2% / 50.0% (n = 4) / 59.0% | 38.5% / 53.6% (n = 28) / 54.4% | 32.1% / 0.0% (n = 9) / 61.1% | 54.4% / 31.6% / 40.6% |
| Reference | Flame Blade (+3 anchor): 63.0% / 46.7%, decisive 18.5% / 23.1% | STRONG class 44.4% (random) | STRONG class 44.4% | MODERATE class 47.2% |
| Highest Duel Power found (below) | **75** on Archfiend; **58** on any other Demon | 53 | 62 | 53 |
| Intended counter-play | magic suppression (Counterspell, Sea Witch, Silver Templar, Null Weaver, Void Oracle); Defense stance counters the Attack it is built for; Speed punishes its lower DEF | win the SPD tie-break, or play Speed stance against its SPD 4; ability suppression; power reductions (Broadside −4) | outside a Beast pack it is a plain 7 / 5 / 6; ability suppression (Abyss Lord, Damnation, Hex Binder, Void Oracle), power reductions (Broadside −4), or Defense against its Attack | nothing to predict: ability suppression (Abyss Lord, Damnation, Hex Binder, Void Oracle), or a fighter that wins either way |

The −1 outcome of Chaos Imp and the DEF and SPD drawbacks are **not amplified** (specification 7.5:
amplification raises beneficial amounts only), so Pact Broker or Dark Ritual never deepen a
drawback.

## Stacking and interactions

**Method.** Each card was searched in the real Duel Lab (`dev-e5-wave2`) over legal setups: the
roster, up to four earlier duels (battle order, score, previous stances), the event, the stance,
the magic card and the seed, with the opponent in the stance the card counters. 2,500 random setups
per card, then hill-climbing from the best six. The figures are the highest values **found** by this search: observations, not proven maximums
and not approved global limits (a wider search may find higher values). Typical Duel Power is in the mid-30s (median of the random setups 33–41).

| Card | Highest Duel Power found | How |
|---|---|---|
| **Blood Pact on Archfiend** | **75** | ATK (6 + 2 Blood Moon + 5 Blood Pact + 1 Demon Legion II + 2 Infernal Rite) × 2 = 32; DEF 0; counter +4 |
| Blood Pact on another Demon | 58 | Brimstone Brute, Blood Moon, Forbidden Arts, Dark Ritual (amplifies Blood Pact +1) |
| Dread Marquis | 53 | Blood Pact, Blood Moon, Dark Ritual; +6 direct |
| Alpha Wolf | 62 | five Beasts: Pack Call (+6 ATK), Wild Pack III, Stampede, Blood Moon; +5 direct |
| Chaos Imp | 53 | Blood Pact, Blood Moon, Infernal Rite; +5 drawn |
| *Approved Wave 1, for reference* | Lionheart **78**, Stone Wall 64, Archmage 61, Dread Admiral 60, Kage Master 54 | |
| *Other Wave 2 cards* | Woolly Mammoth **78**, Beast King 67, Grey Wolf 65, Shogun 62, Blossom Duelist 60, Kensei 57, Blood Reaver 54, Lich 51 | |

Interactions to watch (none exceeds the approved range, none is proposed for change):

1. **Archfiend doubles after the additive changes** (specification 7: transformations after
   additive stats), so every ATK bonus before it counts twice: Blood Pact, Blood Moon, tiers, pairs
   and chains. Its counter-play doubles too: ATK reductions are doubled, and its DEF falls to 0.
2. **Pack Call scales with Beasts** (ATK +1 and +1 per Beast, up to +6) and is the strongest new
   magic card in the formation bot: 90.5% side wins and decisive 45.2% in synergy self-play (n = 84),
   65.1% and 19.8% under random play. It is part of every Beast maximum above. Wave 1 accepted roster-scaled amounts up
   to +6 in a full formation; this is a five-of-one concern (below), not a separate card defect.
3. **The Samurai counter bonus reaches +10** without any magic: Blossom Duelist (+2) with Samurai
   Dojo III (+2) and Thousand Cuts (+2) on the base +4, only when it counters. Its highest Duel Power
   found is 60. The revised Perfect Parry no longer adds to this stack (W2-2); other combinations
   still reach +10, which the owner keeps on the backlog.

## Rules text

All rules text is generated by `RulesText` from the data and was read against the data for every
new ability, magic card and synergy. It is accurate. Two readability concerns remain; both come from
wording the generator already uses for approved Wave 1 cards. **Recorded for a future
collection-wide readability review (owner, 2026-12-12); approved Wave 1 rules text and historical
content are not changed now.**

| # | Concern | Cards |
|---|---|---|
| RT-1 | "If you played a curse magic card" / "If you played a magic card" mean the card committed **in this duel**; a player could read "played" as earlier in the set | Shade Cultist, Pact Broker; Wave 1 uses the same wording |
| RT-2 | Either-or conditions repeat their subject: "If your previous fighter this set was a Samurai or your previous fighter this set was a Knight" | Echo Blade, Howling Warg, Night Terror, Bone Archer |

Principle for that review (owner): rules text should clearly distinguish effects and conditions that
refer to the **current duel** from those that refer to **previous duels** of the set.

## E7 and E10 review backlog (owner, 2026-12-12)

Recorded, not acted on: no further balance change at this stage; comprehensive balancing is E10,
after the remaining factions and the advanced CPU (E7). The Wave 1 entries remain in force
([Wave 1 final review](../wave-1/final-review.md#remaining-balance-concerns-for-later-milestones)).
Highest Duel Power values are search observations, not proven maximums or approved limits.

| Concern | Measure (Wave 2 final run; Wave 1 for comparison) | Where it belongs |
|---|---|---|
| **Pack Call in the formation** | 90.5% side wins and decisive 45.2% when committed in synergy self-play (n = 84); 65.1% and 19.8% under random play; ATK up to +6 with five Beasts | E10, with same-faction dominance |
| **Archfiend's ATK multiplication and Blood Pact stacking** | ATK doubles after every additive change, so Blood Pact, Blood Moon, tiers, pairs and chains count twice: 75 Duel Power found (Archfiend random self-play 29.2%, synergy 64.7%, n = 51) | E10; human playtesting |
| **Woolly Mammoth reaching 78 Duel Power** | 78 found with five Beasts, Pack Call, Blood Moon and Stampede (equal to the approved Lionheart's 78); 94.8% in synergy self-play (n = 97), 26.3% random | E10; human play (Defense answers it) |
| **Samurai counter bonus reaching +10 through other combinations** | Blossom Duelist +2, Samurai Dojo III +2 and Thousand Cuts +2 on the base +4, when it counters (60 Duel Power found); the revised Perfect Parry no longer contributes | E10 (with the counter-bonus study at +4 / +6 / +8) |
| **Same-faction roster dominance** (the Wave 1 R3 question) | five-of-one rosters win 78.9% of sets in synergy self-play (Wave 1 75.2%); tier III wins 65.8% of side-duels | human play and E10; the R3 experiments B and C stay available in `dev-e5-wave1-r3b`/`-r3c` |
| **Defensive stance bias** | greedy and synergy bots play the highest printed stat: Defense stance wins 61.4–61.8% (Wave 1 63.2–66.1%), Speed 39.0–41.7%; Knights 64.8% and Undead 53.4% in synergy self-play, Samurai 42.7% | E7 (stance choice and prediction), then E10 |
| **Weak mixed-faction rosters** | 2+1+1+1 rosters win 14.7% of sets in synergy self-play (Wave 1 25.0%) | E7 deck archetypes, E10 |
| **Rare cross-faction chains** | two-faction chains active in 0.3–0.9% of side-duels and three-faction chains in 0.1–0.7% (Wave 1 0.7–2.4% and 0.1–1.0%); no bot plans battle order | E7 (order planning), E10; Duel Lab S4, U4, B4 cover them by hand |
| **Underperforming specialised characters** | Samurai under the current CPUs 42.7–49.3%; exceptional cards under random stances 38.5% (Lich 28.1%, Archfiend 29.2%, Shogun 38.0%); conditional moderate cards in synergy self-play (Venom Serpent 16.1%, Yumi Archer 27.6%, Pact Broker 31.6%, Necro Acolyte 32.5%); low activation by design (Revenant 8.5%, Shade Cultist 11.6%, Sabertooth 14.6%); Twin Sword Ronin 36.0% random | E7, E10, human playtesting |

The roadmap's E7 and E10 entries point to this backlog.

## Not in this wave (by instruction)

Universal magic and events (wave 4), Celestial, Mech, Dragon and Spirit (waves 3 and 4), the last 8
chains, the advanced CPU (E7), Championship and Draft Arena, publication of `expansion-1`.
