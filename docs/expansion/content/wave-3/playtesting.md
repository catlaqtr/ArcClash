# Wave 3 local playtesting guide

> Wave 3 is **approved development content** (owner, 2026-12-12), subject to comprehensive
> balancing; development content only and not published. Development matches never count in statistics, and the simulation is no substitute for
> human play: these sessions are where the wave is judged.

## Which pack

| Pack (menu label) | Id | Use |
|---|---|---|
| E5 Wave 3 (approved development content) | `dev-e5-wave3` | **Wave 3**: all twelve factions, the approved Wave 1 and Wave 2 content unchanged plus Celestial, Mech, Dragon and Spirit |
| E5 Wave 2 (approved development content) | `dev-e5-wave2` | the approved eight-faction content, for comparison |
| E5 Wave 1 (approved development content) | `dev-e5-wave1` | the approved Wave 1 content alone |
| Wave 1 comparison packs | `dev-e5-wave1-baseline-1`, `-r3b`, `-r3c`, `-held` | unchanged; see the [Wave 1 guide](../wave-1/playtesting.md) |

A match keeps the content it was created with: matches and saved decks from Wave 1 and Wave 2 stay
on their pack.

## Start

The local Docker stack already enables development content and is running with this branch:

```powershell
docker compose --profile app up --build -d
```

Then open http://localhost:5173. Rebuilding keeps the database volume, every existing match and the
decks saved in the browser.

## Full matches against the CPU

1. In the main menu, under **Development content**, choose **Development pack → E5 Wave 3
   (approved development content)**.
2. Keep **Your deck** on the ready-made deck, or choose one of your Wave 3 decks.
3. Press **New development match**. The CPU always plays the ready deck *Final Banners*
   (6 Celestial, 5 Mech, 5 Dragon, 5 Spirit; Purify, Adaptive Shift, Dragonfire, Mind Fog, Flame
   Blade, Iron Fortress, Armor Shatter, Spell Shield) with the basic development CPU until E7.
4. While drafting, the synergy preview shows the tiers, partnership, pair or chain each remaining
   fighter would complete; faction magic the server would refuse is disabled with its reason. After
   each reveal the replay explains every step, including purifications, redirections and removed or
   cancelled events.

## Building and copying decks

- **Collection** (menu) → *Cards from* → E5 Wave 3: all 180 characters and 44 magic cards, with
  faction chips for all twelve factions, ability-category and effect filters and stat filters.
- **Decks** → choose E5 Wave 3 → *Copy the ready-made deck* or *New empty deck*. The analysis panel
  shows the reachable tiers, partnerships, pairs and chains and which faction magic has enough
  fighters.
- **Ready concepts:** [decks.md](decks.md) lists nine legal decks (the ready deck, seven partnership
  duos and a twelve-faction deck). To try one, export any deck, replace its ids with the concept's
  ids and import it, or build it with the faction filter.
- **Wave 1 and Wave 2 decks:** in **Decks**, press **Copy to…** on an earlier deck, choose *E5 Wave 3*
  and **Copy as a new deck**. A new deck appears; the original is not changed. Every earlier card
  exists in Wave 3, so every earlier deck copies.

## Single duels in the Duel Lab

Open http://localhost:5173/practice/duel-lab, choose `dev-e5-wave3` in **Development pack**, then set
the event, both rosters, fighters, stances, magic, the earlier duels of the set and a seed. The same
request and seed always give the same result.

[duel-lab-scenarios.md](duel-lab-scenarios.md) lists 20 ready duels with their result:

| Area | Scenarios | What to judge |
|---|---|---|
| Celestial purification and comebacks | C1 Halo Guard, C2 Purify against Hex of Ruin, C3 Dawn Valkyrie at 0–2, C4 Temple Keeper in the fog | Is purification readable (what it stops and what it lets through)? Do comebacks feel earned? |
| Mech conversion and upgrades | M1 Colossus Zero, M2 Omega Prototype in duel 4, M3 Assimilator, M4 Signal Jammer | Are conversions worth the stance commitment? Is "late in the set" a real plan? |
| Dragon dominance | D1 Sky Tyrant cancels Blood Moon, D2 Elder Wyrm's threshold, D3 Dragon Emperor with Tyrant's Roar, D4 Dragonflight | Does event cancellation feel fair when the event was public? Are printed-ATK conditions clear? |
| Spirit illusions and redirection | S1 Mist Maiden, S2 redirection against purification, S3 Nine-Tailed Fox against a lock, S4 Whispering Shade, S5 Spirit Sovereign | Is a randomised stance fun or frustrating? Is a turned curse understandable in the replay? |
| New partnerships and chains | X1 Sacred Oath, X2 Iron Dominion, X3 Sacred Mist | Are the +1 partnerships and their pairs a reason to build a duo? |

## What to test first

The simulation points at these; each is a question only human play can answer.

| Area | Try | Question |
|---|---|---|
| Stance illusions | Will-o'-Wisp, Phantom Dancer, Grand Illusionist, Nine-Tailed Fox, Mind Fog | Strong against bots that always attack: against a human who knows they are in the roster, are they still worth a pick? Is randomness fun? |
| Interception | Mist Maiden, Mirror Spirit, Wind Kami, Halo Guard, Mercy Cleric, Purify, Phantom Ward, Whispering Shade | The bots never play around them. Does a human hold curses back, and is that interesting? |
| Synergy amplification | Choir Herald in a Celestial tier II or III roster with Guardian Choir or Heavenly Chorus | The one stacking source of the wave: is it too strong in a five-Celestial roster (W3-6)? |
| Event control | Sky Tyrant, Temple Keeper, Arena Drake, Ember Hatchling, Sky Wyrmling, Dragonfire | Does cancelling a public event feel fair (W3-3)? Do event-based cards matter with only five events? |
| Mech adaptation | Gear Scout, Power Converter, Colossus Zero, Adaptive Shift, Siege Frame, Assimilator | Weak for bots (46.5–50.2%): are conversion and opponent-reading cards strong when the stance is chosen deliberately? |
| Comebacks | Dawn Acolyte, Hope Bearer, Dawn Valkyrie, Aurora Empress, Last Light, Divine Blessing | Do comeback cards reward falling behind too much, or too little? |
| Dragon power | Dragon Emperor, Bronze Dragon, Elder Wyrm, Tyrant's Roar | Are +5 and the printed-ATK conditions too swingy (W3-5)? |
| Mono-faction rosters | five Celestials, five Mechs, five Dragons or five Spirits | Still the strongest bot plan (the R3 question): too strong in human play? |
| Readability | every new rules text in the reveal | Is any card unclear without the sheet? |

## Feedback that helps

For each session: the deck(s), the result, the cards or synergies that felt too strong, too weak or
unclear, and the moment it happened (the replay shows each step). A short list per faction is
enough. The approved decisions and the E7/E10 backlog are in the [final review](final-review.md#the-seven-decisions).

## Re-running the checks after changes

In `backend/` (the `-D` arguments are quoted so PowerShell passes them whole):

```powershell
./mvnw test "-Dtest=Wave3*" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave3Simulation" "-Dsimulation.wave3.seeds=2000" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave3CatalogExportTest,Wave3DuelLabScenariosTest" "-Darcclash.wave3.write=true" "-Djacoco.skip=true"
```

The first runs the pack, synergy, magic, deck-builder, scenario and sheet checks; the second writes
`backend/target/simulation/wave3/report.md`; the third regenerates the sheets after the pack or
`design-notes.json` changes. Then rebuild the Docker backend
(`docker compose --profile app up --build -d backend`) to play the change.
