# ArcClash Card Catalog

**Status: all content on this page is PROVISIONAL.** Names, factions, stats and effect values are
working content for development and playtesting, not locked design (see
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` section 2). Deck sizes (21 characters + 8 magic) are
LOCKED.

Source of truth in code — keep this page in sync when they change:

- Characters: `backend/src/main/java/com/arcclash/backend/game/character/CharacterCatalog.java`
- Magic: `backend/src/main/java/com/arcclash/backend/game/magic/MagicCardCatalog.java`
- Events: `backend/src/main/java/com/arcclash/backend/game/event/BattlefieldEventCatalog.java`
- Synergies: `backend/src/main/java/com/arcclash/backend/game/synergy/SynergyCatalog.java`
- Rulesets: `backend/src/main/java/com/arcclash/backend/game/ruleset/Ruleset.java` and `StarterContent.java`

**Rulesets.** Every match pins a ruleset and both players' starter deck at creation:
- **`prototype-2`** (since 2026-12-02, decision D11): every newly created match.
- **`prototype-1`**: matches created before that keep it for their whole life.

Until saved decks exist, both players use the starter deck of their match's ruleset. Both rulesets
share the 21 characters below.

## Characters (21)

| ID | Name | Faction | ATK | DEF | SPD | Total |
|---|---|---|---:|---:|---:|---:|
| `ninja_shadow_blade` | Shadow Blade | Ninja | 8 | 4 | 9 | 21 |
| `ninja_mist_runner` | Mist Runner | Ninja | 6 | 5 | 10 | 21 |
| `ninja_silent_fang` | Silent Fang | Ninja | 9 | 3 | 8 | 20 |
| `ninja_ember_step` | Ember Step | Ninja | 7 | 5 | 8 | 20 |
| `ninja_moon_veil` | Moon Veil | Ninja | 5 | 7 | 9 | 21 |
| `ninja_steel_leaf` | Steel Leaf | Ninja | 7 | 7 | 7 | 21 |
| `pirate_storm_captain` | Storm Captain | Pirate | 8 | 6 | 6 | 20 |
| `pirate_reef_warden` | Reef Warden | Pirate | 5 | 9 | 5 | 19 |
| `pirate_tide_raider` | Tide Raider | Pirate | 8 | 5 | 8 | 21 |
| `pirate_blackwake` | Blackwake | Pirate | 9 | 5 | 5 | 19 |
| `pirate_salt_scout` | Salt Scout | Pirate | 6 | 5 | 9 | 20 |
| `mage_flame_weaver` | Flame Weaver | Mage | 9 | 3 | 6 | 18 |
| `mage_frost_seer` | Frost Seer | Mage | 6 | 7 | 6 | 19 |
| `mage_rune_keeper` | Rune Keeper | Mage | 7 | 8 | 4 | 19 |
| `mage_star_sage` | Star Sage | Mage | 8 | 5 | 6 | 19 |
| `mage_storm_caller` | Storm Caller | Mage | 9 | 4 | 7 | 20 |
| `knight_iron_guard` | Iron Guard | Knight | 5 | 10 | 3 | 18 |
| `knight_sun_lancer` | Sun Lancer | Knight | 8 | 7 | 5 | 20 |
| `knight_stone_wall` | Stone Wall | Knight | 4 | 10 | 4 | 18 |
| `knight_dawn_sentinel` | Dawn Sentinel | Knight | 7 | 8 | 5 | 20 |
| `knight_ash_paladin` | Ash Paladin | Knight | 7 | 9 | 4 | 20 |

**Balance note (open):** faction counts and stat totals are uneven — Ninja 6 cards, average total
20.67; Pirate 19.8; Knight 19.2; Mage 19.0. The design suggests roughly equal-sum archetypes for
the first prototype (section 18). Kept as-is for now (owner decision D8, 2026-11-28); a
data-driven balance pass is planned once matches can be simulated.

Characters have no abilities. The ability mechanism exists (typed conditions and effects), but
abilities are designed and balanced separately before any character gets one (owner decision D5,
2026-12-02).

## Magic

A player's deck has exactly 8 magic cards (LOCKED). The catalog itself may hold more cards, for
custom decks later. Each set a player chooses any 2 of their 8; each chosen card can be committed
once per set, at most one per duel. Effects apply to the committed fighters of that duel only.
"Self" is the caster's fighter; "opponent" is the opposing fighter. A legally committed card is
consumed when the duel resolves, even if its effect is negated.

| ID | Name | Effect | prototype-1 | prototype-2 |
|---|---|---|:---:|:---:|
| `flame-blade` | Flame Blade | Self +3 ATK | ✓ | ✓ |
| `iron-fortress` | Iron Fortress | Self +3 DEF | ✓ | ✓ |
| `lightning-dash` | Lightning Dash | Self +3 SPD | ✓ | ✓ |
| `dual-momentum` | Dual Momentum | Self +2 ATK and +2 SPD | ✓ | |
| `mirror-curse` | Mirror Curse | Swap the opposing fighter's **current** ATK and DEF (one transformation, after additive changes and the floor) | | ✓ |
| `weakening-curse` | Weakening Curse | Opponent −3 ATK | ✓ | ✓ |
| `armor-shatter` | Armor Shatter | Opponent −3 DEF | ✓ | ✓ |
| `time-snare` | Time Snare | Opponent −3 SPD | ✓ | ✓ |
| `winters-grasp` | Winter's Grasp | Opponent −2 DEF and −2 SPD | ✓ | |
| `spell-shield` | Spell Shield | Negate the first harmful effect the opponent aims at your fighter this duel. Battlefield events and your own effects cannot be negated | | ✓ |

Stat changes count twice when they hit the stat matching the fighter's final stance. Stats are
floored at 0 after all additive changes are summed.

**Spell Shield rules (D6, design section 5.5):**
- **What it blocks:** exactly one individual effect, namely the first eligible harmful effect in
  resolution order. Other effects of the same card still apply.
- **One effect:** a stat swap counts as a single effect.
- **What is harmful,** judged by kind and sign, not by outcome: a negative stat change, negative
  direct Duel Power, a swap, a stance change or counter cancellation.
- **Only from the opponent:** events, friendly effects and self-inflicted effects are never blocked.
- **In the log:** the duel log names the blocked effect, its source and the reason.

**Change history**

- 2026-12-02: Mirror Curse and Spell Shield replace Dual Momentum and Winter's Grasp in the
  prototype-2 starter deck (D1, provisional). Spell Shield blocks one individual effect (D6).
- 2026-11-28: Removed *Spirit Burst* (+5 direct Duel Power) to bring the magic deck to the LOCKED
  size of 8 (owner decision D1). The engine still supports direct Duel Power modifiers.

## Battlefield events

Every duel has one public event, announced before either player commits.
- The first duel of each set gets a random event from the ruleset's pool.
- After every non-final duel, the previous loser chooses one of two distinct random events. The
  event that was just active is never offered, but earlier events may return.
- Event effects apply to the two committed fighters of that duel only. Additive changes come
  before magic; swaps come at the transformation stage (design section 5.5).
- Public events can never be negated.

| ID | Name | Effect | prototype-1 | prototype-2 |
|---|---|---|:---:|:---:|
| `blood-moon` | Blood Moon | All fighters +2 ATK | ✓ | ✓ |
| `heavy-fog` | Heavy Fog | All fighters −2 SPD (summed with other changes, then floored at 0) | ✓ | ✓ |
| `knights-kingdom` | Knight's Kingdom | Knight fighters +3 DEF; Pirate fighters −1 ATK | ✓ | ✓ |
| `wind-festival` | Wind Festival | Ninja fighters +1 SPD | ✓ | ✓ |
| `chaotic-battlefield` | Chaotic Battlefield | Both fighters' **current** ATK and DEF are swapped (transformation stage) | | ✓ |

*Magic Seal* is deferred until its interaction with protection, magic cancellation and consumption
is designed.

**Change history**

- 2026-12-02: Chaotic Battlefield added to the prototype-2 pool (D9, provisional).
- 2026-11-28: initial four events approved by the owner (values PROVISIONAL).

## Synergies (prototype-2)

Approved 2026-12-02 (D2–D4). All values are PROVISIONAL until gameplay simulation and balance
testing.

**Faction synergies:**
- They count the faction among all five drafted fighters, including consumed ones.
- Only the highest tier reached applies; tiers do not stack.
- A tier applies to a committed fighter of that faction.
- A fighter with several factions counts for each one.

| Faction | Tier I: 2 drafted | Tier II: 3 or more drafted | Log names |
|---|---|---|---|
| Ninja | +1 SPD | +2 SPD | Ninja Pack I / II |
| Knight | +1 DEF | +2 DEF | Knight Guard I / II |
| Pirate | +1 ATK | +2 ATK | Pirate Crew I / II |
| Mage | +1 ATK | +1 ATK and +1 DEF | Mage Circle I / II |

**Battle-order synergies:**
- They look at the player's own previously played fighter in the same set, whether it won or lost.
- There is none in the first duel of a set.

| Previous → current | Name | Effect on the current fighter |
|---|---|---|
| Ninja → Pirate | Surprise Raid | +2 ATK |
| Pirate → Ninja | Tide Ambush | +2 SPD |
| Mage → Knight | Warded Charge | +2 DEF |
| Knight → Mage | Shielded Casting | +2 ATK |

The duel log names the synergy and tier that applied to a revealed fighter, never the roster behind
it.

**Recorded stacking risk:** a tier-II synergy, a battle-order synergy and a +3 magic card on the
doubled stat can add +14 Duel Power. This is recorded for the balance-testing milestone (design
section 4.5); the formula and counter bonus are unchanged.

## Versioning

Every match pins its ruleset (counter bonus, event pool, synergies) and both decks at creation, as
versioned JSON snapshots (`docs/decisions/ADR-0004-versioned-rulesets-and-snapshot-format.md`).
Changing values here affects only matches created afterwards.
- Never change the content of a ruleset or deck that matches already use.
- To change rule values, define a new ruleset version and point `StarterContent.FOR_NEW_MATCHES`
  at it.
