# Wave 1 local playtesting guide

> The Wave 1 content is a provisional proposal. Development matches never count in statistics, and
> the simulation is no substitute for human play: these sessions are where the wave is judged.

## Start

The local Docker stack already enables development content:

```powershell
docker compose --profile app up --build -d
```

Then open http://localhost:5173. (Without Docker: start the backend with
`ARCCLASH_DEVELOPMENT_CONTENT_ENABLED=true` and the frontend with `npm run dev`; see `CLAUDE.md`.)
Rebuilding keeps the database volume and every existing match.

## Full matches against the CPU

1. In the main menu, under **Development content**, choose **Development pack → E5 Wave 1
   (provisional proposal)**. The first pack (the E4 lab fixtures) stays the default.
2. Press **New development match**. Both players use the pack's ready deck, *Four Banners* (6 Ninja,
   5 Pirate, 5 Knight, 5 Mage; Assassin's Mark, Plunder, Aegis, Arcane Surge, Flame Blade, Iron
   Fortress, Armor Shatter, Spell Shield). The match is a contract-v3 Quick Duel against the basic
   development CPU, marked as a development match.
3. While drafting, the synergy preview shows the tiers, partnership, pair or chain each remaining
   fighter would complete; magic the server would refuse (faction cards on another faction) is
   disabled with its reason. After each reveal the replay explains every step.

## Single duels in the Duel Lab

Open http://localhost:5173/practice/duel-lab (or **Duel Lab** in the menu), choose **E5 Wave 1** in
**Development pack**, then set the event, both rosters, fighters, stances, magic, the earlier duels of
the set and a seed. The same request and seed always give the same result. The other four decks in
the [catalog](catalog.md#ready-made-decks) (Raiders, Arcane Bastion, Iron Tide, Tricksters) are good
sources of rosters.

## What to test first

The simulation points at these; each is a question only human play can answer.

| Area | Try | Question |
|---|---|---|
| Knight walls | Stone Wall, Iron Charger, Shield Maiden, Lionheart in Defense stance, especially under Knight's Kingdom | Are Knights too safe a pick? Does Speed punish them as it should? |
| Mono-faction rosters | draft five of one faction (tier III, same-faction pair and chain) | Is going all-in on one faction too strong compared with a partnership duo? |
| Speed stance and Ninja | Paper Crane, Ember Step, Silent Fang, Kage Master; Wind Festival | Do Ninjas feel fast and tricky, or is Speed simply the weakest stance? |
| Negation | Void Oracle, Hex Binder, Sea Witch, Null Weaver, Silver Templar against Lionheart, Dread Admiral or a committed Plunder | Are negation cards worth a pick when the opponent may not commit magic? |
| Stealing | Plunder, Gold Tooth, Dread Admiral, Jade Viper, Reef Warden | Does theft feel strong but answerable (shields, Spell Shield, Aegis)? |
| Mage magic | Flame Weaver, Archmage, Arcane Scholar with Arcane Surge or Flame Blade | Is saving magic for an amplifier a real decision? |
| Cross-faction chains | Ninja → Pirate → Ninja (Hit and Run), Knight → Mage → Knight, Mage → Ninja → Pirate, Ninja → Knight → Mage (Duel Lab with history) | The bots almost never built these: are they worth planning? |
| Random effects | Kraken Caller, Smoke Dancer, Shadow Feint | Is the randomness fun or frustrating? |
| Readability | every rules text in the reveal | Is any card unclear without the sheet? |

## Feedback that helps

For each session: the deck(s), the result, the cards or synergies that felt too strong, too weak or
unclear, and the moment it happened (the replay shows each step). Note any decision that felt
automatic or impossible. A short list per faction is enough; the [findings](simulation-findings.md)
list the adjustments already recommended (R1–R8), so a playtest can confirm or reject each.

## Re-running the checks after changes

In `backend/` (the `-D` arguments are quoted so PowerShell passes them whole):

```powershell
./mvnw test "-Dtest=Wave1*" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave1Simulation" "-Dsimulation.wave1.seeds=2000" "-Djacoco.skip=true"
```

```powershell
./mvnw test "-Dtest=Wave1CatalogExportTest" "-Darcclash.wave1.write=true" "-Djacoco.skip=true"
```

The first runs the pack, deck and sheet checks; the second writes
`backend/target/simulation/wave1/report.md`; the third regenerates the sheets from the pack.
