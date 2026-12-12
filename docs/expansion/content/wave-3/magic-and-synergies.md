# Wave 3 magic and synergies

> **Provisional proposal, development content only, not published.** Wave 3 (Celestial, Mech, Dragon, Spirit) awaits the owner's review; every Wave 3 value is PROVISIONAL, the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

## New faction magic

Three cards per new faction, usable only by a fighter of that faction (rule 8.2), measured against the +3 anchor of Flame Blade; faction and conditional cards may exceed it. The eight universal cards keep their prototype-2 values (universal magic is wave 4 work) and the Wave 1 and Wave 2 faction cards are unchanged.

| Card | Eligibility | Category | Rules text | Role | Balance note |
|---|---|---|---|---|---|
| **Divine Blessing** `celestial-divine-blessing` | Celestial fighters only. | enhancement | Your fighter gets ATK +1, DEF +1, SPD +1. If you are behind in the set: your fighter gets ATK +1, DEF +1, SPD +1. Only Celestial fighters can use this card. | Blessing: +1 to every stat, +2 to every stat while behind. | The universal +3 anchor spread over three stats; twice the anchor only while behind (comeback). |
| **Purify** `celestial-purify` | Celestial fighters only. | protection | Your fighter is protected from the next 2 harmful opposing effects of kind stat or power or transformation; your fighter gets DEF +1. Only Celestial fighters can use this card. | Purification: prevents the next two harmful opposing stat, power or transformation effects; +1 DEF. | Two filtered charges instead of Spell Shield's one of any kind; stance and counter effects pass. It prevents effects, it never removes one that has already resolved (Q-24). |
| **Last Light** `celestial-last-light` | Celestial fighters only. | strike | Your fighter gets Duel Power +2. If you lost the previous duel this set: your fighter gets Duel Power +3. Only Celestial fighters can use this card. | Comeback strike: +2 Duel Power, +5 after a lost duel. | Below the anchor normally, above it after a defeat; Broadside-sized only when the side needs it. |
| **Overclock** `mech-overclock` | Mech fighters only. | enhancement | Your fighter gets ATK +1 and +1 per duel already played this set. Only Mech fighters can use this card. | Upgrade: +1 ATK and +1 more per duel already played (1–5). | Below the anchor in duels 1–2, at it in duel 3, above it late; Chronomancer's ability as a card. |
| **Adaptive Shift** `mech-adaptive-shift` | Mech fighters only. | enhancement | Your fighter converts up to 3 SPD into ATK; your fighter gets ATK +1. Only Mech fighters can use this card. | Conversion: moves up to 3 SPD into ATK, then +1 ATK. | +5 Duel Power in Attack stance, +1 in Defense, -2 in Speed: an Attack-stance card the player must commit to. |
| **Countermeasure** `mech-countermeasure` | Mech fighters only. | curse | Both fighters' ATK become the lower of the two; your fighter gets DEF +2. Only Mech fighters can use this card. | Tactical adjustment: both fighters' ATK become the lower of the two; +2 DEF. | Worth the ATK gap against strong attackers, nothing against weak ones; +2 DEF keeps it useful in Defense stance. |
| **Dragonfire** `dragon-dragonfire` | Dragon fighters only. | strike | Your fighter gets Duel Power +3. If the event is a universal-stat event: your fighter gets Duel Power +2. Only Dragon fighters can use this card. | Strike: +3 Duel Power, +5 under a universal stat event. | At the anchor normally, above it under Blood Moon or Heavy Fog (two of the five retained events). |
| **Dragonscale** `dragon-dragonscale` | Dragon fighters only. | enhancement | Your fighter gets DEF +4, SPD -1. Only Dragon fighters can use this card. | Armour: +4 DEF for -1 SPD. | One point above Iron Fortress with a small speed drawback. |
| **Tyrant's Roar** `dragon-tyrants-roar` | Dragon fighters only. | curse | If your fighter's printed ATK is more than the opposing fighter's: the opposing fighter gets ATK -2, DEF -2. Only Dragon fighters can use this card. | Dominance curse: -2 ATK and -2 DEF on an opponent printed with less ATK. | Hex of Ruin's four points, but only when the Dragon already has the higher printed ATK. |
| **Phantom Ward** `spirit-phantom-ward` | Spirit fighters only. | protection | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. | Redirection: the next harmful opposing effect on your fighter is turned on the opposing fighter; +2 SPD. | Spell Shield that also hurts the opponent, plus +2 SPD so it is never empty; the first proposal (the redirect alone) was decisive in 3–6% of its duels, like Spell Shield. |
| **Spirit Silence** `spirit-spirit-silence` | Spirit fighters only. | negation | The opposing fighter's ability is suppressed; your fighter gets SPD +1. Only Spirit fighters can use this card. | Ability negation: the opposing ability is suppressed; +1 SPD. | Value depends on the opposing ability; Damnation's negation without its sacrifice, with a smaller bonus. |
| **Mind Fog** `spirit-mind-fog` | Spirit fighters only. | stance | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. | Illusion: the opponent changes to one of its two other stances at random; -2 SPD on the opponent. | Shadow Feint with the SPD change on the opponent; a stance lock blocks the stance change. |

## New synergies

The Wave 3 share of the approved structure (specification 9 and 10, ADR-0008): tiers I–III for each new faction (following the earlier progression: tier I one stat point, tier II two, tier III three plus at most one extra component), the fifteen remaining partnerships of `PartnershipMap.EXPANSION_1` with +1 per side and both directed pairs, four same-faction pairs, and six chains (each new faction takes part in two; each chain is stronger than the pair it replaces). With them the collection has 22 of the approved 24 chains; the last two are left for wave 4 (decision W3-1 in the final review). The 84 Wave 1 and Wave 2 synergy entries are unchanged. Tier thresholds and the partnership map are rules, not content.

| Synergy | Structure | Rules text |
|---|---|---|
| **Heavenly Host I** `celestial-host-i` | Celestial tier I | Celestial tier I: with exactly 2 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Heavenly Host II** `celestial-host-ii` | Celestial tier II | Celestial tier II: with 3 or 4 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +1. |
| **Heavenly Host III** `celestial-host-iii` | Celestial tier III | Celestial tier III: with 5 Celestial fighters drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1, DEF +2; your fighter is protected from the next harmful opposing effect of kind stat. |
| **Mech Assembly I** `mech-assembly-i` | Mech tier I | Mech tier I: with exactly 2 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Mech Assembly II** `mech-assembly-ii` | Mech tier II | Mech tier II: with 3 or 4 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1. |
| **Mech Assembly III** `mech-assembly-iii` | Mech tier III | Mech tier III: with 5 Mech fighters drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Dragon Roost I** `dragon-roost-i` | Dragon tier I | Dragon tier I: with exactly 2 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Dragon Roost II** `dragon-roost-ii` | Dragon tier II | Dragon tier II: with 3 or 4 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2. |
| **Dragon Roost III** `dragon-roost-iii` | Dragon tier III | Dragon tier III: with 5 Dragon fighters drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +2, DEF +1. |
| **Spirit Veil I** `spirit-veil-i` | Spirit tier I | Spirit tier I: with exactly 2 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Spirit Veil II** `spirit-veil-ii` | Spirit tier II | Spirit tier II: with 3 or 4 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +1. |
| **Spirit Veil III** `spirit-veil-iii` | Spirit tier III | Spirit tier III: with 5 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +2. |
| **Veiled Path (Ninja)** `veiled-path-ninja` | partnership Ninja–Spirit, Ninja side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Veiled Path (Spirit)** `veiled-path-spirit` | partnership Ninja–Spirit, Spirit side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Salvage Crew (Pirate)** `salvage-crew-pirate` | partnership Mech–Pirate, Pirate side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Pirate fighter. Your fighter gets DEF +1. |
| **Salvage Crew (Mech)** `salvage-crew-mech` | partnership Mech–Pirate, Mech side | Mech and Pirate partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets ATK +1. |
| **Sacred Oath (Knight)** `sacred-oath-knight` | partnership Celestial–Knight, Knight side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets ATK +1. |
| **Sacred Oath (Celestial)** `sacred-oath-celestial` | partnership Celestial–Knight, Celestial side | Celestial and Knight partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets DEF +1. |
| **Wyvern Riders (Knight)** `wyvern-riders-knight` | partnership Dragon–Knight, Knight side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Knight fighter. Your fighter gets SPD +1. |
| **Wyvern Riders (Dragon)** `wyvern-riders-dragon` | partnership Dragon–Knight, Dragon side | Dragon and Knight partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets DEF +1. |
| **Astral Weave (Mage)** `astral-weave-mage` | partnership Mage–Spirit, Mage side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets SPD +1. |
| **Astral Weave (Spirit)** `astral-weave-spirit` | partnership Mage–Spirit, Spirit side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets ATK +1. |
| **Arcane Engine (Mage)** `arcane-engine-mage` | partnership Mage–Mech, Mage side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets DEF +1. |
| **Arcane Engine (Mech)** `arcane-engine-mech` | partnership Mage–Mech, Mech side | Mage and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Dragon Blade (Samurai)** `dragon-blade-samurai` | partnership Dragon–Samurai, Samurai side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets ATK +1. |
| **Dragon Blade (Dragon)** `dragon-blade-dragon` | partnership Dragon–Samurai, Dragon side | Dragon and Samurai partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets SPD +1. |
| **Blessed Blade (Samurai)** `blessed-blade-samurai` | partnership Celestial–Samurai, Samurai side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Samurai fighter. Your fighter gets SPD +1. |
| **Blessed Blade (Celestial)** `blessed-blade-celestial` | partnership Celestial–Samurai, Celestial side | Celestial and Samurai partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets ATK +1. |
| **Infernal Wyrm (Demon)** `infernal-wyrm-demon` | partnership Demon–Dragon, Demon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Demon fighter. Your fighter gets ATK +1. |
| **Infernal Wyrm (Dragon)** `infernal-wyrm-dragon` | partnership Demon–Dragon, Dragon side | Demon and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Restless Souls (Undead)** `restless-souls-undead` | partnership Spirit–Undead, Undead side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets SPD +1. |
| **Restless Souls (Spirit)** `restless-souls-spirit` | partnership Spirit–Undead, Spirit side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Necro-Engine (Undead)** `necro-engine-undead` | partnership Mech–Undead, Undead side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets ATK +1. |
| **Necro-Engine (Mech)** `necro-engine-mech` | partnership Mech–Undead, Mech side | Mech and Undead partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets DEF +1. |
| **Primal Dominion (Beast)** `primal-dominion-beast` | partnership Beast–Dragon, Beast side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets SPD +1. |
| **Primal Dominion (Dragon)** `primal-dominion-dragon` | partnership Beast–Dragon, Dragon side | Beast and Dragon partnership: with at least two of each drafted this set (played ones included), for your Dragon fighter. Your fighter gets ATK +1. |
| **Sacred Grove (Beast)** `sacred-grove-beast` | partnership Beast–Celestial, Beast side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets DEF +1. |
| **Sacred Grove (Celestial)** `sacred-grove-celestial` | partnership Beast–Celestial, Celestial side | Beast and Celestial partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Iron Pack (Beast)** `iron-pack-beast` | partnership Beast–Mech, Beast side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Beast fighter. Your fighter gets ATK +1. |
| **Iron Pack (Mech)** `iron-pack-mech` | partnership Beast–Mech, Mech side | Beast and Mech partnership: with at least two of each drafted this set (played ones included), for your Mech fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Celestial)** `halo-and-veil-celestial` | partnership Celestial–Spirit, Celestial side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Spirit)** `halo-and-veil-spirit` | partnership Celestial–Spirit, Spirit side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Guardian Choir** `guardian-choir` | pair Celestial → Celestial | Battle order Celestial → Celestial: when your fighter of the previous duel of this set was a Celestial and this one is a Celestial, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Assembly Line** `assembly-line` | pair Mech → Mech | Battle order Mech → Mech: when your fighter of the previous duel of this set was a Mech and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Wing and Claw** `wing-and-claw` | pair Dragon → Dragon | Battle order Dragon → Dragon: when your fighter of the previous duel of this set was a Dragon and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Haunting Procession** `haunting-procession` | pair Spirit → Spirit | Battle order Spirit → Spirit: when your fighter of the previous duel of this set was a Spirit and this one is a Spirit, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Vanishing Act** `vanishing-act` | pair Ninja → Spirit | Battle order Ninja → Spirit: when your fighter of the previous duel of this set was a Ninja and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Phantom Strike** `phantom-strike` | pair Spirit → Ninja | Battle order Spirit → Ninja: when your fighter of the previous duel of this set was a Spirit and this one is a Ninja, whatever the result. Your fighter gets ATK +2. |
| **Scrap Haul** `scrap-haul` | pair Pirate → Mech | Battle order Pirate → Mech: when your fighter of the previous duel of this set was a Pirate and this one is a Mech, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Targeting Data** `targeting-data` | pair Mech → Pirate | Battle order Mech → Pirate: when your fighter of the previous duel of this set was a Mech and this one is a Pirate, whatever the result. Your fighter gets ATK +2. |
| **Holy Vanguard** `holy-vanguard` | pair Knight → Celestial | Battle order Knight → Celestial: when your fighter of the previous duel of this set was a Knight and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Shield** `blessed-shield` | pair Celestial → Knight | Battle order Celestial → Knight: when your fighter of the previous duel of this set was a Celestial and this one is a Knight, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Lance of the Wyrm** `lance-of-the-wyrm` | pair Knight → Dragon | Battle order Knight → Dragon: when your fighter of the previous duel of this set was a Knight and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon Guard** `dragon-guard` | pair Dragon → Knight | Battle order Dragon → Knight: when your fighter of the previous duel of this set was a Dragon and this one is a Knight, whatever the result. Your fighter gets DEF +2. |
| **Spirit Binding** `spirit-binding` | pair Mage → Spirit | Battle order Mage → Spirit: when your fighter of the previous duel of this set was a Mage and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Ethereal Focus** `ethereal-focus` | pair Spirit → Mage | Battle order Spirit → Mage: when your fighter of the previous duel of this set was a Spirit and this one is a Mage, whatever the result. Your fighter gets ATK +1; the beneficial amounts of your magic card get +1. |
| **Runic Circuit** `runic-circuit` | pair Mage → Mech | Battle order Mage → Mech: when your fighter of the previous duel of this set was a Mage and this one is a Mech, whatever the result. Your fighter gets ATK +2. |
| **Calibrated Spell** `calibrated-spell` | pair Mech → Mage | Battle order Mech → Mage: when your fighter of the previous duel of this set was a Mech and this one is a Mage, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Tempered Fang** `tempered-fang` | pair Samurai → Dragon | Battle order Samurai → Dragon: when your fighter of the previous duel of this set was a Samurai and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Edge** `dragons-edge` | pair Dragon → Samurai | Battle order Dragon → Samurai: when your fighter of the previous duel of this set was a Dragon and this one is a Samurai, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Guarded Prayer** `guarded-prayer` | pair Samurai → Celestial | Battle order Samurai → Celestial: when your fighter of the previous duel of this set was a Samurai and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Blessed Stance** `blessed-stance` | pair Celestial → Samurai | Battle order Celestial → Samurai: when your fighter of the previous duel of this set was a Celestial and this one is a Samurai, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Hellfire Breath** `hellfire-breath` | pair Demon → Dragon | Battle order Demon → Dragon: when your fighter of the previous duel of this set was a Demon and this one is a Dragon, whatever the result. The opposing fighter gets DEF -2. |
| **Scorched Pact** `scorched-pact` | pair Dragon → Demon | Battle order Dragon → Demon: when your fighter of the previous duel of this set was a Dragon and this one is a Demon, whatever the result. Your fighter gets ATK +2. |
| **Restless Dead** `restless-dead` | pair Undead → Spirit | Battle order Undead → Spirit: when your fighter of the previous duel of this set was an Undead and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Haunted Grave** `haunted-grave` | pair Spirit → Undead | Battle order Spirit → Undead: when your fighter of the previous duel of this set was a Spirit and this one is an Undead, whatever the result. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Reanimated Parts** `reanimated-parts` | pair Undead → Mech | Battle order Undead → Mech: when your fighter of the previous duel of this set was an Undead and this one is a Mech, whatever the result. Your fighter gets DEF +2. |
| **Galvanized Dead** `galvanized-dead` | pair Mech → Undead | Battle order Mech → Undead: when your fighter of the previous duel of this set was a Mech and this one is an Undead, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Primal Roar** `primal-roar` | pair Beast → Dragon | Battle order Beast → Dragon: when your fighter of the previous duel of this set was a Beast and this one is a Dragon, whatever the result. Your fighter gets ATK +2. |
| **Dragon's Pack** `dragons-pack` | pair Dragon → Beast | Battle order Dragon → Beast: when your fighter of the previous duel of this set was a Dragon and this one is a Beast, whatever the result. Your fighter gets ATK +1, DEF +1. |
| **Grove Blessing** `grove-blessing` | pair Beast → Celestial | Battle order Beast → Celestial: when your fighter of the previous duel of this set was a Beast and this one is a Celestial, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Blessed Hunt** `blessed-hunt` | pair Celestial → Beast | Battle order Celestial → Beast: when your fighter of the previous duel of this set was a Celestial and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Iron Instinct** `iron-instinct` | pair Beast → Mech | Battle order Beast → Mech: when your fighter of the previous duel of this set was a Beast and this one is a Mech, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Cybernetic Claws** `cybernetic-claws` | pair Mech → Beast | Battle order Mech → Beast: when your fighter of the previous duel of this set was a Mech and this one is a Beast, whatever the result. Your fighter gets ATK +2. |
| **Purified Spirit** `purified-spirit` | pair Celestial → Spirit | Battle order Celestial → Spirit: when your fighter of the previous duel of this set was a Celestial and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Spirit Light** `spirit-light` | pair Spirit → Celestial | Battle order Spirit → Celestial: when your fighter of the previous duel of this set was a Spirit and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Heavenly Chorus** `heavenly-chorus` | chain Celestial → Celestial → Celestial | Chain Celestial → Celestial → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Celestial → Celestial pair. Your fighter gets ATK +1, DEF +2. |
| **Full Assembly** `full-assembly` | chain Mech → Mech → Mech | Chain Mech → Mech → Mech: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Mech → Mech pair. Your fighter gets ATK +1, DEF +1, SPD +1. |
| **Dragonflight** `dragonflight` | chain Dragon → Dragon → Dragon | Chain Dragon → Dragon → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Dragon → Dragon pair. Your fighter gets ATK +2, DEF +1. |
| **Spirit Parade** `spirit-parade` | chain Spirit → Spirit → Spirit | Chain Spirit → Spirit → Spirit: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Spirit pair. Your fighter gets ATK +1, SPD +2. |
| **Sacred Mist** `sacred-mist` | chain Celestial → Spirit → Celestial | Chain Celestial → Spirit → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Celestial pair. Your fighter gets DEF +2, SPD +1. |
| **Iron Dominion** `iron-dominion` | chain Mech → Beast → Dragon | Chain Mech → Beast → Dragon: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Beast → Dragon pair. Your fighter gets ATK +2, DEF +1. |

## All twenty-four partnerships

| Partnership | Wave | Pairs |
|---|---|---|
| Beast–Celestial | 3 (new) | Grove Blessing (Beast → Celestial), Blessed Hunt (Celestial → Beast) |
| Beast–Dragon | 3 (new) | Primal Roar (Beast → Dragon), Dragon's Pack (Dragon → Beast) |
| Beast–Mech | 3 (new) | Iron Instinct (Beast → Mech), Cybernetic Claws (Mech → Beast) |
| Beast–Pirate | 2 | Unleashed (Pirate → Beast), Feral Raid (Beast → Pirate) |
| Celestial–Knight | 3 (new) | Holy Vanguard (Knight → Celestial), Blessed Shield (Celestial → Knight) |
| Celestial–Samurai | 3 (new) | Guarded Prayer (Samurai → Celestial), Blessed Stance (Celestial → Samurai) |
| Celestial–Spirit | 3 (new) | Purified Spirit (Celestial → Spirit), Spirit Light (Spirit → Celestial) |
| Demon–Dragon | 3 (new) | Hellfire Breath (Demon → Dragon), Scorched Pact (Dragon → Demon) |
| Demon–Mage | 2 | Dark Ritual (Mage → Demon), Blood Magic (Demon → Mage) |
| Demon–Ninja | 2 | Poisoned Ambush (Ninja → Demon), Hellish Haste (Demon → Ninja) |
| Demon–Undead | 2 | Raised by Fire (Demon → Undead), Grave Offering (Undead → Demon) |
| Dragon–Knight | 3 (new) | Lance of the Wyrm (Knight → Dragon), Dragon Guard (Dragon → Knight) |
| Dragon–Samurai | 3 (new) | Tempered Fang (Samurai → Dragon), Dragon's Edge (Dragon → Samurai) |
| Knight–Mage | 1 | Warded Charge (Mage → Knight), Shielded Casting (Knight → Mage) |
| Knight–Samurai | 2 | Guarded Strike (Knight → Samurai), Honor Guard (Samurai → Knight) |
| Mage–Mech | 3 (new) | Runic Circuit (Mage → Mech), Calibrated Spell (Mech → Mage) |
| Mage–Spirit | 3 (new) | Spirit Binding (Mage → Spirit), Ethereal Focus (Spirit → Mage) |
| Mech–Pirate | 3 (new) | Scrap Haul (Pirate → Mech), Targeting Data (Mech → Pirate) |
| Mech–Undead | 3 (new) | Reanimated Parts (Undead → Mech), Galvanized Dead (Mech → Undead) |
| Ninja–Pirate | 1 | Surprise Raid (Ninja → Pirate), Tide Ambush (Pirate → Ninja) |
| Ninja–Samurai | 2 | Opening Feint (Ninja → Samurai), Blade Cover (Samurai → Ninja) |
| Ninja–Spirit | 3 (new) | Vanishing Act (Ninja → Spirit), Phantom Strike (Spirit → Ninja) |
| Pirate–Undead | 2 | Drowned Crew (Pirate → Undead), Ghostly Boarding (Undead → Pirate) |
| Spirit–Undead | 3 (new) | Restless Dead (Undead → Spirit), Haunted Grave (Spirit → Undead) |

After Wave 3 every faction has its four partners; wave 4 adds no partnership.
