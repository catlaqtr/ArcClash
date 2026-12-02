# ArcClash Card Catalog

**Status: all content on this page is PROVISIONAL.** Names, factions, stats and effect values are
working content for development and playtesting, not locked design (see
`GAME_DESIGN_AND_SYSTEM_ARCHITECTURE.md` section 2). Deck sizes (21 characters + 8 magic) are
LOCKED.

Source of truth in code — keep this page in sync when they change:

- Characters: `backend/src/main/java/com/arcclash/backend/game/character/CharacterCatalog.java`
- Magic: `backend/src/main/java/com/arcclash/backend/game/magic/MagicCardCatalog.java`

Until saved decks exist, both players use this fixed starter deck.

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
custom decks later. Every named deck lists its cards explicitly, so adding a card never changes an
existing deck, and running matches keep the definitions pinned at creation.

### Starter deck in play (ruleset `prototype-1`, 8 cards)

Each set a player chooses any 2 of these 8; each chosen card can be committed once per set, at most
one per duel. Effects apply to the committed fighters of that duel only. "Self" is the caster's
fighter; "opponent" is the opposing fighter.

| ID | Name | Effect |
|---|---|---|
| `flame-blade` | Flame Blade | Self +3 ATK |
| `iron-fortress` | Iron Fortress | Self +3 DEF |
| `lightning-dash` | Lightning Dash | Self +3 SPD |
| `dual-momentum` | Dual Momentum | Self +2 ATK and +2 SPD |
| `weakening-curse` | Weakening Curse | Opponent −3 ATK |
| `armor-shatter` | Armor Shatter | Opponent −3 DEF |
| `time-snare` | Time Snare | Opponent −3 SPD |
| `winters-grasp` | Winter's Grasp | Opponent −2 DEF and −2 SPD |

Stat changes count twice when they hit the stat matching the fighter's final stance. Stats are
floored at 0 after all additive changes are summed.

### Approved, not yet in play

Approved provisionally on 2026-12-02 (D1). They are defined in the catalog, but no new match uses
them until the storage format (D10) and rollout (D11) decisions are made.

| ID | Name | Effect |
|---|---|---|
| `mirror-curse` | Mirror Curse | Swap the opposing fighter's **current** ATK and DEF (transformation stage, after additive changes and the floor) |
| `spell-shield` | Spell Shield | Negate one harmful card, ability or synergy the opponent aims at your fighter this duel. Battlefield events and your own effects cannot be negated. A negated card is still consumed |

**Revised starter deck (approved, not yet in play):** Flame Blade, Iron Fortress, Lightning Dash,
Mirror Curse, Weakening Curse, Armor Shatter, Time Snare and Spell Shield. Mirror Curse and Spell
Shield replace Dual Momentum and Winter's Grasp.

Spell Shield rules (D6):
- The shield negates the first eligible harmful source in resolution order, meaning one opposing
  card, ability or synergy with a harmful effect on your fighter.
- Harmful means: a negative stat change, negative direct Duel Power, a stat swap, a stance change
  or counter cancellation.
- All of that source's harmful effects on your fighter are negated; its other effects still apply.
- The duel log explains what was blocked and why.

**Change history**

- 2026-12-02: Mirror Curse and Spell Shield defined; revised starter deck approved (not yet in play).
- 2026-11-28 — Removed *Spirit Burst* (+5 direct Duel Power) to bring the magic deck to the LOCKED
  size of 8 (owner decision D1). The engine still supports direct Duel Power modifiers.

## Battlefield events (4)

Every duel has one public event, announced before either player commits. The first duel of each
set gets a random event from the whole pool. After every non-final duel, the previous loser
chooses one of two distinct random events; the event that was just active is never offered, but
earlier events may return. Event effects apply to the two committed fighters of that duel only,
before magic (design section 5.5).

| ID | Name | Effect |
|---|---|---|
| `blood-moon` | Blood Moon | All fighters +2 ATK |
| `heavy-fog` | Heavy Fog | All fighters −2 SPD (summed with other changes, then floored at 0) |
| `knights-kingdom` | Knight's Kingdom | Knight fighters +3 DEF; Pirate fighters −1 ATK |
| `wind-festival` | Wind Festival | Ninja fighters +1 SPD |

Source in code: `backend/src/main/java/com/arcclash/backend/game/event/BattlefieldEventCatalog.java`.
The four events above form the fixed event pool of ruleset `prototype-1`.

**Approved, not yet in play** (D9, 2026-12-02; no event pool contains it until the rollout decision):

| ID | Name | Effect |
|---|---|---|
| `chaotic-battlefield` | Chaotic Battlefield | Both fighters' **current** ATK and DEF are swapped (transformation stage). As a public event it can never be negated |

*Magic Seal* is deferred until its interaction with protection, magic cancellation and consumption
is designed.

**Change history**

- 2026-12-02: Chaotic Battlefield defined (not yet in a pool).
- 2026-11-28: initial four events approved by the owner (values PROVISIONAL).

## Synergies

Roster and battle-order synergy **mechanisms** exist; no ruleset in play has synergies yet. The
approved rules are listed below; the proposed values for every faction and battle order await owner
review (`docs/plans/phase3-effect-system.md`).
- A roster synergy counts the five drafted fighters, including consumed ones.
- The highest tier replaces lower ones (D3).
- A battle-order synergy uses the player's own previous fighter in the set, whether it won or lost,
  with none in duel 1 (D4).

## Versioning

Every match pins a snapshot of the ruleset (counter bonus and event pool) and of both decks at
creation. Changing values here therefore affects only matches created afterwards. Bump the ruleset
version in `Ruleset.java` whenever rule values change.
