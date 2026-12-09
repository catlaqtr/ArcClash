package com.arcclash.backend.game.v3;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.PartnershipMap;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Subject;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.model.Target;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * A complete synthetic expansion for tests and the simulation harness: the twelve factions and the
 * approved partnership map of specification 9.3, 15 characters per faction, 24 universal and 12
 * faction magic cards, synthetic events, all 36 faction tiers, both sides of the 24 partnerships,
 * the 12 same-faction and 48 cross-faction pairs and 24 chains. Every value is synthetic and
 * deterministic; this is <b>not</b> game content and says nothing about the balance of the real
 * expansion (specification 19).
 */
public final class SyntheticExpansion {

    public static final PartnershipMap MAP = PartnershipMap.EXPANSION_1;
    public static final List<String> FACTIONS = MAP.factions();
    public static final int CHARACTERS_PER_FACTION = 15;

    private static final ContentRuleset RULESET = build();

    private SyntheticExpansion() {
    }

    public static ContentRuleset ruleset() {
        return RULESET;
    }

    public static String slug(String faction) {
        return faction.toLowerCase(Locale.ROOT);
    }

    /** The character ids of a faction, in order. */
    public static List<String> characterIds(String faction) {
        List<String> ids = new ArrayList<>();
        for (int i = 1; i <= CHARACTERS_PER_FACTION; i++) {
            ids.add(characterId(faction, i));
        }
        return ids;
    }

    public static String characterId(String faction, int index) {
        return String.format(Locale.ROOT, "syn-%s-%02d", slug(faction), index);
    }

    /**
     * A deck of 21 characters taken from the factions in turn (the first faction first), and eight
     * magic cards: the faction cards of the first two factions and six universal cards.
     */
    public static ContentDeck deck(List<String> factions, int universalOffset) {
        List<String> characters = new ArrayList<>();
        int[] next = new int[factions.size()];
        int f = 0;
        while (characters.size() < ContentDeck.CHARACTERS) {
            String faction = factions.get(f % factions.size());
            int index = f % factions.size();
            if (next[index] < CHARACTERS_PER_FACTION) {
                characters.add(characterId(faction, ++next[index]));
            }
            f++;
        }
        List<String> magic = new ArrayList<>();
        for (int i = 0; i < Math.min(2, factions.size()); i++) {
            magic.add("syn-magic-" + slug(factions.get(i)));
        }
        int u = 0;
        while (magic.size() < ContentDeck.MAGIC) {
            magic.add(String.format(Locale.ROOT, "syn-universal-%02d", (universalOffset + u++) % 24 + 1));
        }
        return new ContentDeck(characters, magic);
    }

    // ================================================================ content

    private static ContentRuleset build() {
        List<CharacterCard> characters = new ArrayList<>();
        for (int fi = 0; fi < FACTIONS.size(); fi++) {
            String faction = FACTIONS.get(fi);
            for (int i = 1; i <= CHARACTERS_PER_FACTION; i++) {
                characters.add(character(faction, fi, i));
            }
        }
        List<SourceDefinition> magic = new ArrayList<>();
        for (int i = 1; i <= 24; i++) {
            magic.add(universalMagic(i));
        }
        for (String faction : FACTIONS) {
            magic.add(new SourceDefinition("syn-magic-" + slug(faction), faction + " Focus", SourceKind.MAGIC, faction,
                    "enhancement", Set.of(), false, List.of(always(stat(Target.SELF, statOf(faction), 4)))));
        }
        Map<String, SynergyShape> shapes = new LinkedHashMap<>();
        List<SourceDefinition> synergies = new ArrayList<>();
        for (String faction : FACTIONS) {
            Stat stat = statOf(faction);
            for (SynergyShape.Tier tier : SynergyShape.Tier.values()) {
                int amount = tier.ordinal() + 1;
                List<EffectSpec> effects = new ArrayList<>(List.of(stat(Target.SELF, stat, amount)));
                if (tier == SynergyShape.Tier.III) {
                    effects.add(power(Target.SELF, 1));
                }
                add(synergies, shapes, "syn-tier-" + slug(faction) + "-" + tier.name().toLowerCase(Locale.ROOT),
                        faction + " Tier " + tier, SourceKind.ROSTER_SYNERGY,
                        new SynergyShape.FactionTier(faction, tier), always(effects.toArray(EffectSpec[]::new)));
            }
            add(synergies, shapes, "syn-pair-" + slug(faction) + "-" + slug(faction), faction + " Relay",
                    SourceKind.BATTLE_ORDER_SYNERGY, new SynergyShape.Pair(faction, faction), always(power(Target.SELF, 1)));
        }
        for (List<String> partnership : MAP.partnerships()) {
            String a = partnership.get(0);
            String b = partnership.get(1);
            for (String beneficiary : partnership) {
                String partner = beneficiary.equals(a) ? b : a;
                add(synergies, shapes, "syn-partners-" + slug(a) + "-" + slug(b) + "-for-" + slug(beneficiary),
                        a + " and " + b, SourceKind.ROSTER_SYNERGY, new SynergyShape.Partnership(a, b, beneficiary),
                        always(stat(Target.SELF, statOf(partner), 1)));
                add(synergies, shapes, "syn-pair-" + slug(partner) + "-" + slug(beneficiary), partner + " to "
                                + beneficiary, SourceKind.BATTLE_ORDER_SYNERGY, new SynergyShape.Pair(partner, beneficiary),
                        always(stat(Target.SELF, statOf(beneficiary), 1)));
            }
        }
        for (SynergyShape.Chain chain : chains()) {
            add(synergies, shapes, "syn-chain-" + slug(chain.first()) + "-" + slug(chain.second()) + "-"
                            + slug(chain.third()), chain.first() + " to " + chain.second() + " to " + chain.third(),
                    SourceKind.BATTLE_ORDER_SYNERGY, chain, always(power(Target.SELF, 3)));
        }
        return new ContentRuleset("synthetic-expansion", 4, characters, magic, events(), synergies, shapes);
    }

    /**
     * 24 chains of the three allowed patterns: every faction three times in a row (12), six two-faction
     * chains and six three-faction chains; every faction takes part in at least three.
     */
    public static List<SynergyShape.Chain> chains() {
        List<SynergyShape.Chain> chains = new ArrayList<>();
        for (String faction : FACTIONS) {
            chains.add(new SynergyShape.Chain(faction, faction, faction));
        }
        for (int i = 0; i < 6; i++) {
            String a = FACTIONS.get(i);
            String b = MAP.partnersOf(a).getFirst();
            chains.add(new SynergyShape.Chain(a, b, a));
        }
        for (int i = 0; i < 6; i++) {
            chains.add(new SynergyShape.Chain(FACTIONS.get(6 + i), FACTIONS.get(i), FACTIONS.get((i + 3) % 12)));
        }
        return chains;
    }

    private static void add(List<SourceDefinition> synergies, Map<String, SynergyShape> shapes, String id, String name,
                            SourceKind kind, SynergyShape shape, Clause clause) {
        synergies.add(SourceDefinition.of(id, name, kind, clause));
        shapes.put(id, shape);
    }

    private static CharacterCard character(String faction, int factionIndex, int index) {
        Stat main = statOf(faction);
        int[] values = {6, 6, 6};
        values[main.ordinal()] = 8;
        int total = 20 - (index % 2);
        // 8 + 6 + 6 = 20; the odd cards lower their weakest stat by one: 19.
        if (total == 19) {
            values[(main.ordinal() + 1) % 3]--;
        }
        CharacterStats stats = new CharacterStats(values[0], values[1], values[2]);
        String id = characterId(faction, index);
        SourceDefinition ability = SourceDefinition.of(id, "Ability " + index, SourceKind.CHARACTER_ABILITY,
                ability(faction, factionIndex, index));
        return new CharacterCard(id, faction + " " + index, faction, stats, AbilityStrength.MODERATE, ability);
    }

    /** Fifteen ability templates, one per character of a faction (each with at most two components). */
    private static Clause ability(String faction, int factionIndex, int index) {
        Stat main = statOf(faction);
        return switch ((index + factionIndex) % 15) {
            case 0 -> always(stat(Target.SELF, main, 1));
            case 1 -> when(new Condition.OwnSubmittedStance(Stance.DEFENSE), stat(Target.SELF, Stat.DEFENSE, 2));
            case 2 -> at(Checkpoint.AFTER_STANCES, new Condition.Counters(Subject.OWN),
                    new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(2)));
            case 3 -> when(new Condition.PreviousOwnResult(DuelResult.LOST), power(Target.SELF, 2));
            case 4 -> when(new Condition.RosterFactionCount(null, Comparison.AT_LEAST, 3), stat(Target.SELF, Stat.SPEED, 2));
            case 5 -> always(stat(Target.OPPONENT, Stat.ATTACK, -1));
            case 6 -> when(new Condition.ScoreState(Condition.ScoreState.Standing.BEHIND), power(Target.SELF, 2));
            case 7 -> always(new EffectSpec.Amplify(EffectSpec.AmplifyScope.OWN_SYNERGIES, 1));
            case 8 -> at(Checkpoint.AFTER_STANCES, new Condition.Counters(Subject.OPPONENT),
                    new EffectSpec.CancelCounterBonus(Target.OPPONENT));
            case 9 -> when(new Condition.PreviousFighterFaction(Subject.OWN, faction), power(Target.SELF, 2));
            case 10 -> always(EffectSpec.Shield.spellShield());
            case 11 -> when(new Condition.OwnSubmittedStance(Stance.ATTACK), stat(Target.SELF, Stat.ATTACK, 2));
            case 12 -> always(new EffectSpec.Steal(Stat.SPEED, Amount.of(1)));
            case 13 -> always(new EffectSpec.PowerChange(Target.SELF, new Amount(0, 1, Amount.Scale.OWN_WINS, null)),
                    stat(Target.SELF, main, 1));
            default -> always(new EffectSpec.Suppress(EffectSpec.SuppressScope.OPPONENT_ROSTER_SYNERGIES, null));
        };
    }

    private static SourceDefinition universalMagic(int index) {
        String id = String.format(Locale.ROOT, "syn-universal-%02d", index);
        Clause clause = switch ((index - 1) % 12) {
            case 0 -> always(stat(Target.SELF, Stat.ATTACK, 3));
            case 1 -> always(stat(Target.SELF, Stat.DEFENSE, 3));
            case 2 -> always(stat(Target.SELF, Stat.SPEED, 3));
            case 3 -> always(stat(Target.OPPONENT, Stat.DEFENSE, -2));
            case 4 -> always(power(Target.SELF, 2));
            case 5 -> always(EffectSpec.Shield.spellShield());
            case 6 -> always(new EffectSpec.CounterBonusChange(Target.SELF, Amount.of(2)));
            case 7 -> always(new EffectSpec.ForceStance(Target.OPPONENT, Stance.DEFENSE));
            case 8 -> always(new EffectSpec.Suppress(EffectSpec.SuppressScope.OPPONENT_ABILITY, null));
            case 9 -> always(new EffectSpec.Amplify(EffectSpec.AmplifyScope.OWN_SYNERGIES, 1), power(Target.SELF, 1));
            case 10 -> always(new EffectSpec.Steal(Stat.SPEED, Amount.of(2)));
            default -> always(new EffectSpec.Suppress(EffectSpec.SuppressScope.OPPONENT_BATTLE_ORDER_SYNERGY, null),
                    power(Target.SELF, 1));
        };
        return new SourceDefinition(id, "Universal " + index, SourceKind.MAGIC, null, "universal", Set.of(), false,
                List.of(clause));
    }

    private static List<SourceDefinition> events() {
        return List.of(
                event("syn-event-calm", "neutral", always(power(Target.ALL_FIGHTERS, 1))),
                event("syn-event-fog", "neutral", always(stat(Target.ALL_FIGHTERS, Stat.SPEED, -1))),
                event("syn-event-knights", "faction", always(stat(Target.factionFighters("Knight"), Stat.DEFENSE, 2))),
                event("syn-event-chaos", "special", always(new EffectSpec.RandomizeStance(Target.ALL_FIGHTERS))),
                event("syn-event-mirror", "special", always(new EffectSpec.CounterCycleReverse())),
                event("syn-event-silence", "special", always(new EffectSpec.Suppress(
                        EffectSpec.SuppressScope.ALL_SYNERGIES, null))));
    }

    private static SourceDefinition event(String id, String category, Clause clause) {
        return new SourceDefinition(id, id, SourceKind.EVENT, null, category, Set.of(), false, List.of(clause));
    }

    /** Each faction leans on one stat, by its position in the sorted list. */
    public static Stat statOf(String faction) {
        return Stat.values()[FACTIONS.indexOf(faction) % 3];
    }

    private static Clause always(EffectSpec... effects) {
        return Clause.always(effects);
    }

    private static Clause when(Condition condition, EffectSpec... effects) {
        return new Clause(Checkpoint.REVEAL, condition, List.of(effects));
    }

    private static Clause at(Checkpoint checkpoint, Condition condition, EffectSpec... effects) {
        return new Clause(checkpoint, condition, List.of(effects));
    }

    private static EffectSpec stat(Target target, Stat stat, int amount) {
        return new EffectSpec.StatChange(target, stat, Amount.of(amount));
    }

    private static EffectSpec power(Target target, int amount) {
        return new EffectSpec.PowerChange(target, Amount.of(amount));
    }
}
