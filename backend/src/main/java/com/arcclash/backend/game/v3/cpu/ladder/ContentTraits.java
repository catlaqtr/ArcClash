package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.Target;

import java.util.List;
import java.util.stream.Stream;

/**
 * What a public card or event does, read from its printed data: the CPU's personality tilts use it.
 * Pure functions of public content.
 */
final class ContentTraits {

    private ContentTraits() {
    }

    private static Stream<EffectSpec> effects(SourceDefinition source) {
        return source.clauses().stream().map(Clause::effects).flatMap(List::stream).flatMap(ContentTraits::flatten);
    }

    private static Stream<EffectSpec> flatten(EffectSpec effect) {
        if (effect instanceof EffectSpec.RandomOneOf random) {
            return Stream.concat(Stream.of(effect), random.outcomes().stream().flatMap(ContentTraits::flatten));
        }
        return Stream.of(effect);
    }

    static boolean hasRandomOutcome(SourceDefinition source) {
        return effects(source).anyMatch(e -> e instanceof EffectSpec.RandomOneOf
                || e instanceof EffectSpec.RandomizeStance);
    }

    static boolean amplifies(SourceDefinition source) {
        return effects(source).anyMatch(EffectSpec.Amplify.class::isInstance);
    }

    static boolean suppressesAllSynergies(SourceDefinition source) {
        return effects(source).anyMatch(e -> e instanceof EffectSpec.Suppress s
                && s.scope() == EffectSpec.SuppressScope.ALL_SYNERGIES);
    }

    /** Whether the source raises a stat of fighters on its own side (or all fighters). */
    static boolean raises(SourceDefinition source, Stat stat) {
        return effects(source).anyMatch(e -> switch (e) {
            case EffectSpec.StatChange c -> c.stat() == stat && c.amount().base() > 0
                    && c.target().kind() != Target.Kind.OPPONENT;
            case EffectSpec.MultiStatChange m -> m.target().kind() != Target.Kind.OPPONENT
                    && m.amounts().containsKey(stat) && m.amounts().get(stat).base() > 0;
            case EffectSpec.Multiply m -> m.stat() == stat && m.target().kind() != Target.Kind.OPPONENT;
            default -> false;
        });
    }

    /** Offensive magic: raises own power or lowers the opponent's. */
    static boolean offensive(SourceDefinition magic) {
        String category = magic.category() == null ? "" : magic.category();
        return switch (category) {
            case "enhancement", "strike", "curse", "theft" -> true;
            default -> false;
        };
    }

    static boolean protective(SourceDefinition magic) {
        String category = magic.category() == null ? "" : magic.category();
        return category.equals("protection") || category.equals("negation");
    }

    static boolean tactical(SourceDefinition magic) {
        String category = magic.category() == null ? "" : magic.category();
        return category.equals("stance") || category.equals("negation");
    }

    /** A personality's weight for a magic card (1 is neutral). */
    static double magicAffinity(SourceDefinition magic, PersonalityProfile profile) {
        double weight = 1.0;
        if (offensive(magic)) {
            weight *= profile.offenseMagic();
        }
        if (protective(magic)) {
            weight *= profile.protectionMagic();
        }
        if (tactical(magic)) {
            weight *= profile.tacticalMagic();
        }
        if (amplifies(magic)) {
            weight *= profile.amplifyMagic();
        }
        if (hasRandomOutcome(magic)) {
            weight *= profile.randomMagic();
        }
        return weight;
    }

    /** A personality's tilt for choosing an event (a few hundredths of a win probability). */
    static double eventTilt(SourceDefinition event, PersonalityProfile profile) {
        double tilt = 0;
        if ("high-risk".equals(event.category())) {
            tilt += profile.highRiskEvents();
        }
        if (raises(event, Stat.ATTACK)) {
            tilt += profile.attackEvents();
        }
        if (raises(event, Stat.DEFENSE)) {
            tilt += profile.defenseEvents();
        }
        if (suppressesAllSynergies(event)) {
            tilt -= 0.04 * (profile.synergyWeight() - 1.0);
        }
        return tilt;
    }
}
