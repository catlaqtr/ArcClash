# Wave 2 local playtesting guide

> Wave 2 is **approved development content** (owner, 2026-12-12), subject to comprehensive balancing,
> and not published. Development
> matches never count in statistics, and the simulation is no substitute for human play: these
> sessions are where the wave is judged.

## Which pack

| Pack (menu label) | Id | Use |
|---|---|---|
| E5 Wave 2 (approved development content) | `dev-e5-wave2` | **the approved Wave 2 content**: all eight factions, the approved Wave 1 content unchanged plus Samurai, Demon, Undead and Beast |
| E5 Wave 1 (approved development content) | `dev-e5-wave1` | the approved Wave 1 content alone, for comparison |
| Wave 1 comparison packs | `dev-e5-wave1-baseline-1`, `-r3b`, `-r3c`, `-held` | unchanged; see the [Wave 1 guide](../wave-1/playtesting.md) |

A match keeps the content it was created with: matches and saved decks from Wave 1 stay on Wave 1.

## Start

The local Docker stack already enables development content:

```powershell
docker compose --profile app up --build -d
```

Then open http://localhost:5173. Rebuilding keeps the database volume, every existing match and the
decks saved in the browser.

## Full matches against the CPU

1. In the main menu, under **Development content**, choose **Development pack → E5 Wave 2
   (approved development content)**.
2. Keep **Your deck** on the ready-made deck, or choose one of your Wave 2 decks.
3. Press **New development match**. The CPU always plays the ready deck *Four New Banners*
   (6 Samurai, 5 Demon, 5 Undead, 5 Beast; Perfect Parry, Hex of Ruin, Raise the Fallen, Feral Rage,
   Flame Blade, Iron Fortress, Armor Shatter, Spell Shield) with the basic development CPU until E7.
4. While drafting, the synergy preview shows the tiers, partnership, pair or chain each remaining
   fighter would complete; faction magic the server would refuse is disabled with its reason. After
   each reveal the replay explains every step.

## Building and copying decks

- **Collection** (menu) → *Cards from* → E5 Wave 2: all 120 characters and 32 magic cards, with faction
  chips for the eight factions, ability-category and effect filters and stat filters.
- **Decks** → choose E5 Wave 2 → *Copy the ready-made deck* or *New empty deck*. The analysis panel
  shows the reachable tiers, partnerships, pairs and chains and which faction magic has enough
  fighters.
- **Ready concepts:** [decks.md](decks.md) lists eight legal decks (one per new partnership, and an
  eight-faction deck). To try one, export any deck, replace its ids with the concept's ids and import
  it, or build it with the faction filter.
- **Wave 1 decks:** in **Decks**, press **Copy to…** on a Wave 1 deck, choose *E5 Wave 2* and
  **Copy as a new deck**. A new deck "<name> (E5 Wave 2)" appears; the Wave 1 deck is not changed.
  A deck whose cards are missing in the target is refused, with the missing cards named.

## Single duels in the Duel Lab

Open http://localhost:5173/practice/duel-lab, choose `dev-e5-wave2` in **Development pack**, then set
the event, both rosters, fighters, stances, magic, the earlier duels of the set and a seed. The same
request and seed always give the same result.

[duel-lab-scenarios.md](duel-lab-scenarios.md) lists 20 ready duels with their result:

| Area | Scenarios | What to judge |
|---|---|---|
| Samurai counters | S1 Sword Saint, S2 Kensei, S3 Blossom Duelist, S4 Thousand Cuts, X2 Stance Master against Paper Crane | Do counters feel earned by prediction? Is a +8 counter stack (S3, S4, X1) too much? |
| Demon sacrifice and disruption | D1 Archfiend with Blood Pact, D2 Abyss Lord against Kensei, D3 Pact Broker, D4 Damnation | Is high risk really risky? Does suppression feel fair? |
| Undead attrition and comebacks | U1 Death Shepherd in duel 5, U2 Revenant after two defeats, U3 Plague Bearer, U4 Cycle of Damnation | Do late-set and behind-in-the-score cards create comebacks without feeling inevitable? |
| Beast packs | B1 Alpha Wolf and Stampede, B2 Woolly Mammoth with Feral Rage, B3 Den Mother's shield, B4 Feeding Frenzy | Is pack-building worth it? Is the Mammoth answered by Defense? |
| New partnerships | X1 Silent Steel, X3 Forbidden Arts, X4 Code of Honor, U4 Unholy Covenant, B4 Wild Raiders | Are the +1 partnerships and their pairs a reason to build a duo? |

## What to test first

The simulation points at these; each is a question only human play can answer.

| Area | Try | Question |
|---|---|---|
| Samurai stance play | Sword Saint, Blossom Duelist, Parry Master, Kensei, Focused Strike against a human who varies stances | The bots never predict stances, so Samurai measure 43–49%. Does the faction feel strong when you read your opponent? |
| Mono-faction rosters | draft five Samurai (Shogun +6), five Beasts (Beast King, Alpha Wolf, Stampede) or five Undead | Still the strongest bot plan (the Wave 1 R3 question): too strong in human play? |
| Attack-only power | Woolly Mammoth, Twin Sword Ronin, Imp Trickster | Strong for bots that always attack with them: does a human answer with Defense? |
| Undead walls | Skeleton Sentry, Grave Digger, Crypt Guard in Defense | Like the Knight walls: are they too safe a pick, and does Speed punish them? |
| Demon risk | Archfiend, Dread Marquis, Blood Pact, Chaos Imp | Do the drawbacks matter, or are they free? Is Chaos Imp's randomness fun? |
| Undead history | Lich, Ghoul, Revenant, Raise the Fallen, Death Shepherd, Grave Chill | Do comeback cards reward falling behind too much, or too little? |
| Conditional cards | Venom Serpent, Yumi Archer, Oath Duelist, Pact Broker, Necro Acolyte, Shade Cultist | Weak for bots: are their conditions easy to set up deliberately? |
| Chains | Thousand Cuts, Cycle of Damnation, Feeding Frenzy, Crimson Ambush (Demon → Ninja → Samurai), Final Hunt (Undead → Beast → Samurai) | The bots almost never plan them: are they worth a battle order? |
| Readability | every new rules text in the reveal, "an Undead" and similar phrasing | Is any card unclear without the sheet? |

## Feedback that helps

For each session: the deck(s), the result, the cards or synergies that felt too strong, too weak or
unclear, and the moment it happened (the replay shows each step). A short list per faction is
enough. Open balance questions are on the
[E7 and E10 review backlog](final-review.md#e7-and-e10-review-backlog-owner-2026-12-12).

## Re-running the checks after changes

In `backend/` (the `-D` arguments are quoted so PowerShell passes them whole):

```powershell
./mvnw test "-Dtest=Wave2*" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave2Simulation" "-Dsimulation.wave2.seeds=2000" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave2CatalogExportTest,Wave2DuelLabScenariosTest" "-Darcclash.wave2.write=true" "-Djacoco.skip=true"
```

The first runs the pack, synergy, magic, deck-builder, scenario and sheet checks; the second writes
`backend/target/simulation/wave2/report.md`; the third regenerates the sheets after the pack or
`design-notes.json` changes. Then rebuild the Docker backend
(`docker compose --profile app up --build -d backend`) to play the change.
