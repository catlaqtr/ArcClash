package com.arcclash.backend.game.v3;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.duel.Stat;
import com.arcclash.backend.game.v3.content.AbilityStrength;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.Amount;
import com.arcclash.backend.game.v3.model.Checkpoint;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.Comparison;
import com.arcclash.backend.game.v3.model.Condition;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SourceKind;
import com.arcclash.backend.game.v3.model.Target;

import java.util.List;
import java.util.Set;

/** Test builders for contract-v3 content and duels. Synthetic content only, never game content. */
public final class V3 {

    public static final CharacterCard NINJA = fighter("shadow_ninja", "Ninja", 8, 3, 7);
    public static final CharacterCard KNIGHT = fighter("iron_knight", "Knight", 5, 9, 4);

    /** An event whose only clause never triggers: a duel without event effects. */
    public static final SourceDefinition CALM = SourceDefinition.of("calm", "Calm", SourceKind.EVENT,
            new Clause(Checkpoint.REVEAL, new Condition.DuelNumber(Comparison.MORE_THAN, 99),
                    List.of(new EffectSpec.PowerChange(Target.ALL_FIGHTERS, Amount.of(1)))));

    private V3() {
    }

    public static CharacterCard fighter(String id, String faction, int atk, int def, int spd) {
        return new CharacterCard(id, id, faction, new CharacterStats(atk, def, spd), AbilityStrength.MODERATE, null);
    }

    public static CharacterCard withAbility(CharacterCard card, SourceDefinition ability) {
        return new CharacterCard(card.id(), card.name(), card.faction(), card.stats(), card.strength(), ability);
    }

    public static Clause always(EffectSpec... effects) {
        return Clause.always(effects);
    }

    public static Clause when(Condition condition, EffectSpec... effects) {
        return new Clause(Checkpoint.REVEAL, condition, List.of(effects));
    }

    public static Clause at(Checkpoint checkpoint, Condition condition, EffectSpec... effects) {
        return new Clause(checkpoint, condition, List.of(effects));
    }

    public static SourceDefinition event(String id, Clause... clauses) {
        return SourceDefinition.of(id, id, SourceKind.EVENT, clauses);
    }

    public static SourceDefinition magic(String id, Clause... clauses) {
        return SourceDefinition.of(id, id, SourceKind.MAGIC, clauses);
    }

    public static SourceDefinition unsuppressible(SourceDefinition source) {
        return new SourceDefinition(source.id(), source.name(), source.kind(), source.faction(), source.category(),
                source.tags(), true, source.clauses());
    }

    public static SourceDefinition ability(String id, Clause... clauses) {
        return SourceDefinition.of(id, id, SourceKind.CHARACTER_ABILITY, clauses);
    }

    public static SourceDefinition rosterSynergy(String id, Clause... clauses) {
        return SourceDefinition.of(id, id, SourceKind.ROSTER_SYNERGY, clauses);
    }

    public static SourceDefinition battleOrderSynergy(String id, Clause... clauses) {
        return SourceDefinition.of(id, id, SourceKind.BATTLE_ORDER_SYNERGY, clauses);
    }

    public static EffectSpec stat(Target target, Stat stat, int amount) {
        return new EffectSpec.StatChange(target, stat, Amount.of(amount));
    }

    public static EffectSpec power(Target target, int amount) {
        return new EffectSpec.PowerChange(target, Amount.of(amount));
    }

    public static EffectSpec shield() {
        return EffectSpec.Shield.spellShield();
    }

    public static SideSetup side(CharacterCard fighter, Stance stance) {
        return SideSetup.simple(fighter, stance, null);
    }

    public static SideSetup side(CharacterCard fighter, Stance stance, SourceDefinition magic) {
        return SideSetup.simple(fighter, stance, magic);
    }

    public static SideSetup side(CharacterCard fighter, Stance stance, SourceDefinition magic,
                                 SourceDefinition... synergies) {
        return new SideSetup(fighter, stance, magic, List.of(synergies), List.of(fighter.faction()), List.of(), 0);
    }

    public static DuelSetupV3 duel(SideSetup one, SideSetup two) {
        return new DuelSetupV3(4, CALM, one, two, 1, PlayerSide.PLAYER_ONE);
    }

    public static DuelSetupV3 duel(SourceDefinition event, SideSetup one, SideSetup two) {
        return new DuelSetupV3(4, event, one, two, 1, PlayerSide.PLAYER_ONE);
    }

    public static Set<String> none() {
        return Set.of();
    }
}
