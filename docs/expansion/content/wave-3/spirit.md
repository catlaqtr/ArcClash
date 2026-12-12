# Spirit — Wave 3 design sheet

> **Approved development content (2026-12-12), not published.** The owner approved Wave 3 (Celestial, Mech, Dragon, Spirit) as development content with decisions W3-1 to W3-7; every value remains subject to comprehensive balancing (expansion roadmap E7, E10), the approved Wave 1 and Wave 2 content is copied unchanged, and `expansion-1` is not published. Generated from the development pack `dev-e5-wave3` by `Wave3CatalogExportTest`; do not edit by hand.

**Identity.** Illusions, redirection, counter disruption and magic negation. Spirits are the fastest faction of the wave and the most fragile (average SPD about 7.7, DEF about 5.2); their abilities change the opponent's stance at random, turn harmful effects back on the opponent, lower or cancel counter bonuses, suppress curses, magic or abilities, and draw some of their bonuses at random. Nothing hides or falsifies revealed information.

**Partners** (`PartnershipMap.EXPANSION_1`): Celestial (wave 3), Mage (wave 1), Ninja (wave 1), Undead (wave 2).

**Stat budget.** Every character's ATK + DEF + SPD lies in its strength band (specification 5.2): WEAK 21–22, MODERATE 19–20, STRONG 17–18, EXCEPTIONAL 15–16; the stronger the ability, the fewer stat points. Each stat is 1–10. Every ability has at most two effect components.

| Strength | Characters |
|---|---|
| WEAK | Will-o'-Wisp, Mist Maiden, Fox Spirit, Whispering Shade, Dream Walker |
| MODERATE | Phantom Dancer, Mirror Spirit, Spirit Medium, Yurei, Moon Hare |
| STRONG | Grand Illusionist, Wind Kami, Shapeshifter |
| EXCEPTIONAL | Nine-Tailed Fox, Spirit Sovereign |

| Category | Characters |
|---|---|
| anti-counter | Spirit Medium |
| battle-order | Dream Walker |
| magic-negation | Whispering Shade, Grand Illusionist, Spirit Sovereign |
| opponent-based | Will-o'-Wisp |
| passive | Mist Maiden, Mirror Spirit, Wind Kami, Nine-Tailed Fox, Spirit Sovereign |
| previous-defeat | Phantom Dancer, Yurei |
| stance-based | Moon Hare |
| stance-manipulation | Will-o'-Wisp, Phantom Dancer, Grand Illusionist, Nine-Tailed Fox |
| stat-manipulation | Fox Spirit, Yurei, Shapeshifter |

## Will-o'-Wisp `spirit_will_o_wisp` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 7 / 8 (total 21) |
| Strength | WEAK |
| Ability | Flicker |
| Category | opponent-based, stance-manipulation |
| Activation | The opponent chose Attack stance |
| Rules text | Flicker: If the opponent chose Attack stance: the opposing fighter changes to one of the two other stances at random. |
| Role | Disruptor (against attackers) |
| Stat budget | Total 21 (weak): an opponent in Attack stance changes to Defense or Speed at random, drawn during resolution. |
| Synergy combinations | Veiled Path with Ninja; Spirit Veil tiers. |
| Intended counter-play | Defense or Speed are not affected; a stance lock (Stone Wall, Hold the Line) blocks it. |

## Mist Maiden `spirit_mist_maiden` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Mirror Mist |
| Category | passive |
| Activation | Always (one charge, stat effects only) |
| Rules text | Mirror Mist: The next harmful opposing effect of kind stat on your fighter is turned on the opposing fighter. |
| Role | Disruptor (redirection) |
| Stat budget | Total 21 (weak): the next harmful opposing stat effect on it is turned on the opposing fighter; nothing against an opponent without one. |
| Synergy combinations | Halo and Veil with Celestial; Spirit Veil tiers. |
| Intended counter-play | Power and stance effects pass; play no curse against it; ability suppression. |

## Fox Spirit `spirit_fox_spirit` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 8 / 5 / 8 (total 21) |
| Strength | WEAK |
| Ability | Trickster's Gambit |
| Category | stat-manipulation |
| Activation | Always (outcome drawn at resolution) |
| Rules text | Trickster's Gambit: One at random of: your fighter gets ATK +2 / your fighter gets DEF +2 / your fighter gets SPD +2. |
| Role | All-rounder (unpredictable) |
| Stat budget | Total 21 (weak): +2 to one stat drawn at random during resolution (doubled when it matches its stance). |
| Synergy combinations | Spirit Veil tiers; Veiled Path with Ninja. |
| Intended counter-play | Its expected value is small: win on its DEF 5. |

## Whispering Shade `spirit_whispering_shade` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 7 / 6 / 8 (total 21) |
| Strength | WEAK |
| Ability | Muffled Curse |
| Category | magic-negation |
| Activation | The opponent played a curse magic card |
| Rules text | Muffled Curse: If the opponent played a curse magic card: the opposing magic card is suppressed. |
| Role | Disruptor (anti-curse) |
| Stat budget | Total 21 (weak): an opposing curse magic card is suppressed (and still consumed); other magic is unaffected. |
| Synergy combinations | Astral Weave with Mage; Spirit Veil tiers. |
| Intended counter-play | Use enhancement or strike magic against it. |

## Dream Walker `spirit_dream_walker` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 6 / 9 (total 21) |
| Strength | WEAK |
| Ability | Lucid Step |
| Category | battle-order |
| Activation | Your previous fighter this set was a Spirit or a Ninja |
| Rules text | Lucid Step: If your previous fighter this set was a Spirit or your previous fighter this set was a Ninja: your fighter gets SPD +2. |
| Role | Speedster (follow-up) |
| Stat budget | Total 21 (weak): +2 SPD after a Spirit or a Ninja, from duel 2. |
| Synergy combinations | Vanishing Act (Ninja → Spirit), Haunting Procession, Spirit Parade. |
| Intended counter-play | Attack counters its Speed; Time Snare. |

## Phantom Dancer `spirit_phantom_dancer` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 7 / 5 / 8 (total 20) |
| Strength | MODERATE |
| Ability | Haunting Waltz |
| Category | previous-defeat, stance-manipulation |
| Activation | You lost the previous duel this set |
| Rules text | Haunting Waltz: If you lost the previous duel this set: the opposing fighter changes to one of the two other stances at random; your fighter gets SPD +1. |
| Role | Disruptor (after a defeat) |
| Stat budget | Total 20 (moderate): after a lost duel the opponent changes to one of its two other stances at random, and +1 SPD; Smoke Dancer randomizes every duel at 19. |
| Synergy combinations | Restless Souls with Undead; Spirit Veil tiers. |
| Intended counter-play | A stance lock; win the duel before it. |

## Mirror Spirit `spirit_mirror_spirit` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Reflection |
| Category | passive |
| Activation | Always (one charge) |
| Rules text | Reflection: The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +1. |
| Role | Disruptor (redirection) |
| Stat budget | Total 19 (moderate): the next harmful opposing effect of any kind on it is turned on the opposing fighter, and +1 SPD. |
| Synergy combinations | Halo and Veil with Celestial; Phantom Ward. |
| Intended counter-play | Make the first harmful effect a small one; protection on your own fighter blocks the redirected effect; ability suppression. |

## Spirit Medium `spirit_spirit_medium` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 6 / 7 (total 19) |
| Strength | MODERATE |
| Ability | Dissonance |
| Category | anti-counter |
| Activation | Always (acts when the opponent counters) |
| Rules text | Dissonance: The opposing fighter gets counter bonus -2 (never below 0); your fighter gets SPD +1. |
| Role | Disruptor (counter bonus) |
| Stat budget | Total 19 (moderate): the opposing counter bonus is 2 lower (never below 0) in every duel, and +1 SPD. |
| Synergy combinations | Astral Weave with Mage; Spirit Veil tiers. |
| Intended counter-play | Win on stats rather than by countering; it is a 6/6/8 fighter. |

## Yurei `spirit_yurei` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 7 / 4 / 8 (total 19) |
| Strength | MODERATE |
| Ability | Vengeful Echo |
| Category | previous-defeat, stat-manipulation |
| Activation | You lost the previous duel this set |
| Rules text | Vengeful Echo: If you lost the previous duel this set: your fighter steals up to 2 ATK from the opposing fighter. |
| Role | Striker (after a defeat) |
| Stat budget | Total 19 (moderate): after a lost duel it steals up to 2 ATK from the opponent (a 4-point swing). |
| Synergy combinations | Restless Souls with Undead; Spirit Veil tiers. |
| Intended counter-play | Win the duel before it; its DEF 4 loses to Speed and Attack. |

## Moon Hare `spirit_moon_hare` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 5 / 8 (total 19) |
| Strength | MODERATE |
| Ability | Lunar Hop |
| Category | stance-based |
| Activation | You chose Speed stance |
| Rules text | Lunar Hop: If you chose Speed stance: your fighter gets DEF +2, SPD +1. |
| Role | Speedster (guarded) |
| Stat budget | Total 19 (moderate; 20 in the first proposal, 67–71% of its duels with the stance-rule bots, which always play its SPD 9 in Speed stance): +1 SPD and +2 DEF in Speed stance. |
| Synergy combinations | Spirit Veil tiers; Halo and Veil. |
| Intended counter-play | Attack counters its Speed; its ATK 6 is low. |

## Grand Illusionist `spirit_grand_illusionist` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 5 / 7 (total 18) |
| Strength | STRONG |
| Ability | Hall of Mirrors |
| Category | magic-negation, stance-manipulation |
| Activation | Always |
| Rules text | Hall of Mirrors: The opposing fighter changes to one of the two other stances at random; the opposing magic card is suppressed. |
| Role | Disruptor (stance and magic) |
| Stat budget | Total 18 (strong; 17 in the first proposal, 32% of its duels under random play): the opponent changes to one of its two other stances at random and its magic card is suppressed; both are the moderate Smoke Dancer and Null Weaver effects at once. |
| Synergy combinations | Astral Weave with Mage; Spirit Veil tiers. |
| Intended counter-play | A stance lock keeps the stance; ability suppression; it is a 6/5/7 fighter. |

## Wind Kami `spirit_wind_kami` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 4 / 8 (total 18) |
| Strength | STRONG |
| Ability | Turning Gale |
| Category | passive |
| Activation | Always (two charges) |
| Rules text | Turning Gale: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; your fighter gets SPD +1. |
| Role | Disruptor (redirection) |
| Stat budget | Total 18 (strong): the next two harmful opposing effects on it are turned on the opposing fighter, and +1 SPD. |
| Synergy combinations | Halo and Veil with Celestial; Restless Souls with Undead. |
| Intended counter-play | Win on stats without curses; ability suppression; its DEF 4. |

## Shapeshifter `spirit_shapeshifter` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 6 / 5 / 6 (total 17) |
| Strength | STRONG |
| Ability | Thousand Faces |
| Category | stat-manipulation |
| Activation | Always (outcome drawn at resolution) |
| Rules text | Thousand Faces: One at random of: your fighter gets ATK +4 / your fighter gets DEF +4 / your fighter gets SPD +4. |
| Role | All-rounder (unpredictable) |
| Stat budget | Total 17 (strong): +4 to one stat drawn at random during resolution; in a given stance one draw in three is doubled. |
| Synergy combinations | Spirit Veil tiers; Mind Fog. |
| Intended counter-play | Plan for the average (+4 to a stat): its printed line is 6/5/6. |

## Nine-Tailed Fox `spirit_nine_tailed_fox` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 5 / 4 / 7 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Foxfire Illusion |
| Category | passive, stance-manipulation |
| Activation | Always |
| Rules text | Foxfire Illusion: The opposing fighter changes to one of the two other stances at random; your fighter gets ATK +1, DEF +1, SPD +1. |
| Role | Disruptor (illusion) |
| Stat budget | Total 16 (exceptional): the opponent changes to one of its two other stances at random, and it gets +1 to every stat (a 6/5/8 line). The first proposal cancelled the opposing counter bonus instead of the stats and won 21% of its duels under random play (two disruptions on a 5/4/7 body); the first refinement gave +2 to every stat and overshot (64% random, 86% synergy). |
| Synergy combinations | Spirit Veil tiers; Veiled Path with Ninja. |
| Intended counter-play | A stance lock keeps the stance; ability suppression removes both parts and leaves a 5/4/7 fighter. |

## Spirit Sovereign `spirit_spirit_sovereign` — new

| | |
|---|---|
| Faction | Spirit |
| ATK / DEF / SPD | 5 / 5 / 6 (total 16) |
| Strength | EXCEPTIONAL |
| Ability | Rebounding Soul |
| Category | magic-negation, passive |
| Activation | Always |
| Rules text | Rebounding Soul: The next 2 harmful opposing effects on your fighter are turned on the opposing fighter; the opposing fighter's ability is suppressed. |
| Role | Disruptor (control) |
| Stat budget | Total 16 (exceptional): the opposing ability is suppressed, and the next two harmful opposing effects on it (from magic or synergies) are turned on the opposing fighter. |
| Synergy combinations | Halo and Veil with Celestial; Restless Souls with Undead. |
| Intended counter-play | Win on stats: it is a 5/5/6 fighter; play no curse against it. |

## Faction magic

| Card | Category | Rules text | Role | Balance note |
|---|---|---|---|---|
| **Phantom Ward** `spirit-phantom-ward` | protection | The next harmful opposing effect on your fighter is turned on the opposing fighter; your fighter gets SPD +2. Only Spirit fighters can use this card. | Redirection: the next harmful opposing effect on your fighter is turned on the opposing fighter; +2 SPD. | Spell Shield that also hurts the opponent, plus +2 SPD so it is never empty; the first proposal (the redirect alone) was decisive in 3–6% of its duels, like Spell Shield. |
| **Spirit Silence** `spirit-spirit-silence` | negation | The opposing fighter's ability is suppressed; your fighter gets SPD +1. Only Spirit fighters can use this card. | Ability negation: the opposing ability is suppressed; +1 SPD. | Value depends on the opposing ability; Damnation's negation without its sacrifice, with a smaller bonus. |
| **Mind Fog** `spirit-mind-fog` | stance | The opposing fighter changes to one of the two other stances at random; the opposing fighter gets SPD -2. Only Spirit fighters can use this card. | Illusion: the opponent changes to one of its two other stances at random; -2 SPD on the opponent. | Shadow Feint with the SPD change on the opponent; a stance lock blocks the stance change. |

## Synergies involving Spirit

| Synergy | Structure | Rules text |
|---|---|---|
| **Spirit Veil I** `spirit-veil-i` | Spirit tier I | Spirit tier I: with exactly 2 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Spirit Veil II** `spirit-veil-ii` | Spirit tier II | Spirit tier II: with 3 or 4 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +1. |
| **Spirit Veil III** `spirit-veil-iii` | Spirit tier III | Spirit tier III: with 5 Spirit fighters drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1, SPD +2. |
| **Veiled Path (Ninja)** `veiled-path-ninja` | partnership Ninja–Spirit, Ninja side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Ninja fighter. Your fighter gets ATK +1. |
| **Veiled Path (Spirit)** `veiled-path-spirit` | partnership Ninja–Spirit, Spirit side | Ninja and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets SPD +1. |
| **Astral Weave (Mage)** `astral-weave-mage` | partnership Mage–Spirit, Mage side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Mage fighter. Your fighter gets SPD +1. |
| **Astral Weave (Spirit)** `astral-weave-spirit` | partnership Mage–Spirit, Spirit side | Mage and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets ATK +1. |
| **Restless Souls (Undead)** `restless-souls-undead` | partnership Spirit–Undead, Undead side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Undead fighter. Your fighter gets SPD +1. |
| **Restless Souls (Spirit)** `restless-souls-spirit` | partnership Spirit–Undead, Spirit side | Spirit and Undead partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Halo and Veil (Celestial)** `halo-and-veil-celestial` | partnership Celestial–Spirit, Celestial side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Celestial fighter. Your fighter gets SPD +1. |
| **Halo and Veil (Spirit)** `halo-and-veil-spirit` | partnership Celestial–Spirit, Spirit side | Celestial and Spirit partnership: with at least two of each drafted this set (played ones included), for your Spirit fighter. Your fighter gets DEF +1. |
| **Haunting Procession** `haunting-procession` | pair Spirit → Spirit | Battle order Spirit → Spirit: when your fighter of the previous duel of this set was a Spirit and this one is a Spirit, whatever the result. Your fighter gets DEF +1, SPD +1. |
| **Vanishing Act** `vanishing-act` | pair Ninja → Spirit | Battle order Ninja → Spirit: when your fighter of the previous duel of this set was a Ninja and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Phantom Strike** `phantom-strike` | pair Spirit → Ninja | Battle order Spirit → Ninja: when your fighter of the previous duel of this set was a Spirit and this one is a Ninja, whatever the result. Your fighter gets ATK +2. |
| **Spirit Binding** `spirit-binding` | pair Mage → Spirit | Battle order Mage → Spirit: when your fighter of the previous duel of this set was a Mage and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Ethereal Focus** `ethereal-focus` | pair Spirit → Mage | Battle order Spirit → Mage: when your fighter of the previous duel of this set was a Spirit and this one is a Mage, whatever the result. Your fighter gets ATK +1; the beneficial amounts of your magic card get +1. |
| **Restless Dead** `restless-dead` | pair Undead → Spirit | Battle order Undead → Spirit: when your fighter of the previous duel of this set was an Undead and this one is a Spirit, whatever the result. Your fighter gets ATK +1, SPD +1. |
| **Haunted Grave** `haunted-grave` | pair Spirit → Undead | Battle order Spirit → Undead: when your fighter of the previous duel of this set was a Spirit and this one is an Undead, whatever the result. Your fighter gets DEF +1; the opposing fighter gets ATK -1. |
| **Purified Spirit** `purified-spirit` | pair Celestial → Spirit | Battle order Celestial → Spirit: when your fighter of the previous duel of this set was a Celestial and this one is a Spirit, whatever the result. Your fighter gets SPD +2. |
| **Spirit Light** `spirit-light` | pair Spirit → Celestial | Battle order Spirit → Celestial: when your fighter of the previous duel of this set was a Spirit and this one is a Celestial, whatever the result. Your fighter gets DEF +2. |
| **Spirit Parade** `spirit-parade` | chain Spirit → Spirit → Spirit | Chain Spirit → Spirit → Spirit: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Spirit pair. Your fighter gets ATK +1, SPD +2. |
| **Sacred Mist** `sacred-mist` | chain Celestial → Spirit → Celestial | Chain Celestial → Spirit → Celestial: when your fighters of the two previous duels of this set and this one follow this order, whatever the results. Replaces the Spirit → Celestial pair. Your fighter gets DEF +2, SPD +1. |
