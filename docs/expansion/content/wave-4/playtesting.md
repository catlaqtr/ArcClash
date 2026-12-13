# Wave 4 local playtesting guide

> Wave 4 is **approved development content** (owner, 2026-12-12), subject to comprehensive
> balancing; development content only and not published.
> Development matches never count in statistics, and the simulation is no substitute for human
> play: these sessions are where the wave is judged.

## Which pack

| Pack (menu label) | Id | Use |
|---|---|---|
| E5 Wave 4 (approved development content) | `dev-e5-wave4` | **Wave 4**: the complete collection, the approved Waves 1 to 3 plus 24 universal magic cards, 36 events and 24 chains |
| E5 Wave 3 (approved development content) | `dev-e5-wave3` | the approved twelve-faction content with the 8 retained universal cards and 5 retained events, for comparison |
| E5 Wave 2 / Wave 1 (approved development content) | `dev-e5-wave2`, `dev-e5-wave1` | unchanged |
| Wave 1 comparison packs | `dev-e5-wave1-baseline-1`, `-r3b`, `-r3c`, `-held` | unchanged; see the [Wave 1 guide](../wave-1/playtesting.md) |

A match keeps the content it was created with: matches and saved decks of earlier packs stay on
their pack.

## Start

The local Docker stack already enables development content:

```powershell
docker compose --profile app up --build -d
```

Then open http://localhost:5173. Rebuilding keeps the database volume, every existing match and the
decks saved in the browser.

## Full matches against the CPU

1. In the main menu, under **Development content**, choose **Development pack → E5 Wave 4
   (approved development content)**.
2. Keep **Your deck** on the ready-made deck, or choose one of your Wave 4 decks.
3. Under **CPU opponent** (E7, approved 2026-12-13), choose the **Difficulty** (Beginner, Easy,
   Normal, Hard, Expert), the **Personality** (or Random) and the **CPU deck** (one of the 24 approved
   CPU decks, or Random). A random personality or deck is revealed after the match. Then press **New
   development match**. The match screen names the opponent. Matches created before E7, or through
   the API without a `cpu` option, keep the basic development CPU with the ready deck *Crusade
   Arsenal*.
4. **Events:** the first event of each set is drawn by the server; after each duel the loser picks
   one of two offered events. Every event shows its full rules before commitment, including the
   chance of each random outcome ("one at random (each 1 in 3) of: …"). After the reveal the duel log
   names each draw ("*Wild Surge (battlefield event): the server drew 2 of 3 — stat change.*").
5. Under **Silent Sanctum** magic is disabled at submission with its reason; nothing is consumed.

## Building and copying decks

- **Collection** (menu) → *Cards from* → E5 Wave 4: all 240 cards (180 characters, 60 magic). The
  **Magic** view has *Universal* and per-faction chips and the twenty category filters.
- **Decks** → choose E5 Wave 4 → *Copy the ready-made deck* or *New empty deck*. The analysis panel
  shows reachable tiers, partnerships, pairs and chains, Holy Crusade and Ghost in the Machine
  included.
- **Earlier decks:** in **Decks**, press **Copy to…** on a Wave 1, 2 or 3 deck and choose
  *E5 Wave 4*. Before copying, the panel says which magic cards work differently in Wave 4, with the
  old and the new text, or "Every magic card of this deck works the same in E5 Wave 4 …" (true for
  every earlier deck: no retained card changed). **Copy as a new deck** creates a
  new deck; the original is never changed.
- [decks.md](decks.md) lists the ready deck with its intended plan.

## Single duels in the Duel Lab

Open http://localhost:5173/practice/duel-lab, choose `dev-e5-wave4` in **Development pack**, then set
the event, both rosters, fighters, stances, magic, the earlier duels of the set and a seed. The same
request and seed always give the same result, random event draws included.

[duel-lab-scenarios.md](duel-lab-scenarios.md) lists 18 ready duels with their result:

| Area | Scenarios | What to judge |
|---|---|---|
| New universal magic | U1 Battle Hymn, U2 Awakening on Sky Tyrant, U3–U4 Provoke (into a counter, against Stone Wall's lock), U5 War Horn, U6 Rebound, U7 Second Wind | Is each card a real alternative to the +3 anchors, or a dead draw outside its niche? |
| Suppression, cancellation, reversal | E1 Silent Sanctum against Sky Tyrant, E2 Null Field, E3 Inverted Realm, E4 Eye of Calm in the Inverted Realm, E5 Severed Bonds | Is it clear in the replay who suppressed what, and why magic was refused (W4-4)? |
| High-risk events | H1 Wild Surge, H2 Gambler's Moon with Eye of Calm, H3 Titan's Forge with Berserker Draught, H4 Fateful Clash with War Horn | Are the chances readable before commitment? Is Titan's Forge too swingy (W4-3)? |
| The new chains | C1 Holy Crusade, C2 Ghost in the Machine | Worth the battle order they demand? |

## Playing against the E7 CPUs

The 30 strategies (`cpu2-<difficulty>-<personality>`) and the 24 CPU decks are approved development
content and frozen: a match keeps the strategy and deck it was created with. Things to look for:

- **The ladder:** does each difficulty feel stronger than the one below?
  - In simulation each beats the one below.
  - Expert beats Hard only modestly (about 52–56%).
  - Tactical Expert is not separated from Tactical Hard (E7-B5, E7-B6).
- **Personalities:** can you tell them apart?
  - Aggressive and Defensive differ clearly in stance.
  - Tactical, Combo, Gambler and Adaptive differ mainly in prediction, chains, events and magic (E7-B7).
- **The decks:**
  - Do countermeasure and gambit decks feel weak (E7-B2)?
  - Does splash magic ever matter (E7-B3)?
  - Do Knight, Pirate and Samurai decks struggle (E7-B1)?
- **Hidden information:** the CPU commits before you can submit and never sees your deck, roster,
  magic selection or pending choice. Report anything that looks like the CPU "knew" your move.

The measurements and the open questions are in `docs/expansion/cpu/` (README, `balance-backlog.md`).

## Championships (E8)

Approved by the owner on 2026-12-13 (E8-A1 to E8-A3): best of three stays, and its pacing is one
of the things to judge here; the CPU may remember what you revealed in earlier sets, nothing else.

Choose **Championship** under *Match format* in the menu before creating a match; it applies to the
Standard button and to the development section alike, with every CPU and deck option. A
Championship is best of three sets with the same deck; every set is a fresh draft of five, a fresh
choice of two magic, a new random first event and a new priority marker. Only the set score
carries over. Things to look for:

- **Between sets:** the set result screen (the set, the set score, what resets) appears once after
  the deciding reveal; "Draft set N" continues. Reload there, during a draft and after the end: the
  match must resume at the same place, with the same offers and nothing rerolled.
- **Pacing:** does a best of three (up to 15 duels) feel too long or the right length?
- **The CPU across sets:** it keeps its deck, difficulty and personality. It remembers what you
  revealed in earlier sets (public information) but nothing else carries over. Does it adapt
  believably in sets 2 and 3?
- **Readability:** is the set score on the draft, magic and duel screens clear next to the duel
  score of the current set?
- **History:** a Championship is one entry, with its set score.

## Draft Arena (E9)

Implemented on `feature/e9-draft-arena` (2026-12-13), pending the owner's review. In the menu's
development section, **Draft Arena** (shown when a pack has CPU decks) opens the introduction;
**Start a new run** drafts a temporary deck on `dev-e5-wave4`:

1. **21 character picks**, each one of three offered characters from the whole collection (no card
   is ever offered twice in a run). The side panel shows the picks by faction; *Synergies and deck
   analysis* shows the server's analysis of the picks so far.
2. **8 magic picks**, each one of three: universal magic or faction magic of a faction you drafted,
   with how many of your fighters can use it.
3. **Encounters:** each is a normal Quick Duel with your arena deck. The dashboard shows the record,
   the encounters, the next difficulty and the deck; after each encounter its result screen offers
   **Next encounter** in one click. Wins before an encounter set its CPU difficulty: 0–1 Easy, 2–3
   Normal, 4–5 Hard, 6 Expert. The CPU deck (never repeated in a run) and the personality (never the
   same twice in a row) are drawn at random and revealed when the encounter ends.
4. The run ends at **7 wins or 3 losses** (at most 9 encounters). **Copy the deck to the deck
   builder** then saves it as a new, independent deck; *Abandon run…* (with a confirmation) ends a
   run early. Nothing is rewarded, unlocked or counted in statistics.

Things to look for:

- **Draft decisions:** are three offers per pick enough to build a coherent deck, or do runs end
  up as mixed piles? Does the faction distribution panel help?
- **Magic draft:** with faction magic limited to drafted factions, are the offers interesting, or
  mostly universal?
- **Difficulty curve:** do Easy → Normal → Hard → Expert feel like a steady climb? Is 7 wins
  reachable but hard? (The thresholds are PROVISIONAL and belong to E10 balancing.)
- **Resume:** reload during a draft, between encounters and mid-encounter: the same offer and
  encounter must come back; nothing is ever redrawn.
- **The copied deck:** is it a deck you would keep and tune in the deck builder?

## What to test first

| Area | Try | Question |
|---|---|---|
| Event choice | lose a duel on purpose, then choose the event | Is the choice ever worth a lost duel (W4-5, B4-9)? The bots say no (chooser wins 47–49%), which is evidence, not proof. |
| Comebacks | Underdog's Arena, Second Wind | Do they reward falling behind too much? |
| High-risk events | Wild Surge, Meteor Shower, Gambler's Moon, Dimensional Rift, Titan's Forge, Fateful Clash | Do players read the chances and adapt fighter and stance, or ignore them? (B4-8) |
| Faction events | your faction's event from a mixed roster; Infernal Eclipse with Demons | Is a ~3-point faction event a reason to choose it, and is any one too strong (B4-2, B4-3)? |
| Answer cards | Silencing Seal, Eye of Calm, Rebound, Spell Shield, Awakening | The bots never aim them: are they good when held for the right moment (B4-7)? |
| Stacking | Titan's Forge with an ATK tier III and a chain; Fateful Clash with Samurai counter sources | Does Duel Power 90+ feel like a highlight or a broken duel (B4-1)? |
| Event-based characters | Storm Shuriken, Grail Seeker, Ley Walker, Ancient Dragon | With 36 events their conditions rarely hold: are they still worth a pick (B4-4 to B4-6)? |
| Readability | every new rules text and draw message | Is any card or event unclear without the sheet? |

## Feedback that helps

For each session: the deck(s), the result, the cards or events that felt too strong, too weak or
unclear, and the moment it happened (the replay shows each step). The approved decisions and the backlog
are in the [final review](final-review.md#the-eight-decisions).

## Re-running the checks after changes

In `backend/` (the `-D` arguments are quoted so PowerShell passes them whole):

```powershell
./mvnw test "-Dtest=Wave4*" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave4Simulation" "-Dsimulation.wave4.seeds=2000" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave4CatalogExportTest,Wave4DuelLabScenariosTest" "-Darcclash.wave4.write=true" "-Djacoco.skip=true"
```

The first runs the pack, interaction, deck-builder, scenario and sheet checks (`Wave4*` also
matches `Wave4Simulation`, which skips itself without `-Dsimulation.wave4.seeds`); the second writes
`backend/target/simulation/wave4/report.md`; the third regenerates the sheets after the pack or
`design-notes.json` changes. Then rebuild the Docker backend
(`docker compose --profile app up --build -d backend`) to play the change.
