package com.arcclash.backend.game.v3.match;

import com.arcclash.backend.content.data.ContentDocuments;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.rules.GameRuleException;
import com.arcclash.backend.game.rules.RuleViolation;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** The contract-v3 Quick Duel submission and selection rules (expansion specification 7.3, 7.4, Q-25). */
public class QuickDuelRulesV3Test {
    static final ContentRuleset LAB = load();

    public static ContentRuleset load() {
        try (InputStream in = QuickDuelRulesV3Test.class.getResourceAsStream("/content/development/dev-e4-lab/ruleset.json")) {
            return ContentDocuments.read(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private static final List<String> ROSTER = List.of("lab-ninja-alpha", "lab-ninja-beta", "lab-pirate-alpha",
            "lab-knight-alpha", "lab-mage-alpha");
    private static final List<String> MAGIC = List.of("lab-smoke-bomb", "lab-flame-edge");

    private static SourceDefinition event(String id) {
        return LAB.event(id).orElseThrow();
    }

    private static SourceDefinition magic(String id) {
        return LAB.magicCard(id).orElseThrow();
    }

    private static CharacterCard character(String id) {
        return LAB.character(id).orElseThrow();
    }

    private static QuickDuelRulesV3.OwnSet own(List<String> played, List<String> usedMagic) {
        return new QuickDuelRulesV3.OwnSet(ROSTER, played, MAGIC, usedMagic);
    }

    private static RuleViolation violation(Runnable call) {
        try {
            call.run();
        } catch (GameRuleException e) {
            return e.violation();
        }
        throw new AssertionError("no violation");
    }

    @Test
    void factionMagicIsRefusedForAFighterOfAnotherFaction() {
        assertThat(QuickDuelRulesV3.magicRefusal(event("lab-training-ground"), magic("lab-smoke-bomb"),
                character("lab-pirate-alpha"), Stance.ATTACK)).contains(RuleViolation.MAGIC_FACTION_MISMATCH);
        assertThat(QuickDuelRulesV3.magicRefusal(event("lab-training-ground"), magic("lab-smoke-bomb"),
                character("lab-ninja-alpha"), Stance.ATTACK)).isEmpty();
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of(), List.of()), event("lab-training-ground"),
                "lab-pirate-alpha", Stance.SPEED, "lab-smoke-bomb"))).isEqualTo(RuleViolation.MAGIC_FACTION_MISMATCH);
    }

    @Test
    void certainEventSuppressionIsRefusedButOnlyWhenTheOwnSubmissionDecidesIt() {
        // lab-null-zone always suppresses all magic; lab-quiet-blades only for a fighter submitted in Attack.
        for (Stance stance : Stance.values()) {
            assertThat(QuickDuelRulesV3.magicRefusal(event("lab-null-zone"), magic("lab-flame-edge"),
                    character("lab-knight-alpha"), stance)).contains(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
            assertThat(QuickDuelRulesV3.magicRefusal(event("lab-quiet-blades"), magic("lab-flame-edge"),
                    character("lab-knight-alpha"), stance))
                    .isEqualTo(stance == Stance.ATTACK ? Optional.of(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT) : Optional.empty());
        }
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of(), List.of()), event("lab-quiet-blades"),
                "lab-knight-alpha", Stance.ATTACK, "lab-flame-edge"))).isEqualTo(RuleViolation.MAGIC_SUPPRESSED_BY_EVENT);
    }

    @Test
    void anUnsuppressibleCardIsNeverRefusedForSuppression() {
        for (Stance stance : Stance.values()) {
            assertThat(QuickDuelRulesV3.magicRefusal(event("lab-null-zone"), magic("lab-sealed-scroll"),
                    character("lab-mage-alpha"), stance)).isEmpty();
        }
    }

    @Test
    void theFactionCheckComesBeforeTheSuppressionCheck() {
        assertThat(QuickDuelRulesV3.magicRefusal(event("lab-null-zone"), magic("lab-smoke-bomb"),
                character("lab-pirate-alpha"), Stance.DEFENSE)).contains(RuleViolation.MAGIC_FACTION_MISMATCH);
    }

    @Test
    void ownershipAndConsumptionRulesComeFirst() {
        var ground = event("lab-training-ground");
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of(), List.of()), ground, "lab-mage-beta",
                Stance.SPEED, null))).isEqualTo(RuleViolation.CHARACTER_NOT_IN_ROSTER);
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of("lab-ninja-alpha"), List.of()), ground,
                "lab-ninja-alpha", Stance.SPEED, null))).isEqualTo(RuleViolation.CHARACTER_ALREADY_PLAYED);
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of(), List.of()), ground, "lab-ninja-alpha",
                Stance.SPEED, "lab-hex"))).isEqualTo(RuleViolation.MAGIC_NOT_SELECTED);
        assertThat(violation(() -> QuickDuelRulesV3.validate(LAB, own(List.of(), List.of("lab-smoke-bomb")), ground,
                "lab-ninja-alpha", Stance.SPEED, "lab-smoke-bomb"))).isEqualTo(RuleViolation.MAGIC_ALREADY_USED);
        var accepted = QuickDuelRulesV3.validate(LAB, own(List.of(), List.of()), ground, "lab-ninja-alpha", Stance.SPEED,
                "lab-smoke-bomb");
        assertThat(accepted.fighter().id()).isEqualTo("lab-ninja-alpha");
        assertThat(accepted.magic().id()).isEqualTo("lab-smoke-bomb");
    }

    @Test
    void selectionRulesMatchTheLockedQuickDuelRules() {
        List<String> deck = LAB.characters().stream().map(CharacterCard::id).toList();
        var random = new SeededRandomSource(7);
        List<String> offered = new java.util.ArrayList<>();
        for (int pick = 0; pick < 5; pick++) {
            List<String> offer = QuickDuelRulesV3.draftOffer(deck, offered, random);
            assertThat(offer).hasSize(3).doesNotHaveDuplicates();
            assertThat(offer).noneMatch(offered::contains);
            offered.addAll(offer);
        }
        assertThat(new HashSet<>(offered)).hasSize(15);
        assertThat(violation(() -> QuickDuelRulesV3.requireOffered(offered.subList(0, 3), offered.get(5))))
                .isEqualTo(RuleViolation.CHARACTER_NOT_OFFERED);

        List<String> magicDeck = List.of("lab-flame-edge", "lab-hex", "lab-ward", "lab-sealed-scroll", "lab-smoke-bomb",
                "lab-cannonade", "lab-oath", "lab-surge");
        assertThat(QuickDuelRulesV3.selectMagic(magicDeck, List.of("lab-hex", "lab-ward"))).containsExactly("lab-hex", "lab-ward");
        assertThat(violation(() -> QuickDuelRulesV3.selectMagic(magicDeck, List.of("lab-hex"))))
                .isEqualTo(RuleViolation.INVALID_MAGIC_SELECTION);
        assertThat(violation(() -> QuickDuelRulesV3.selectMagic(magicDeck, List.of("lab-hex", "lab-hex"))))
                .isEqualTo(RuleViolation.INVALID_MAGIC_SELECTION);
        assertThat(violation(() -> QuickDuelRulesV3.selectMagic(magicDeck, List.of("lab-hex", "lab-quickstep"))))
                .isEqualTo(RuleViolation.INVALID_MAGIC_SELECTION);

        List<String> events = LAB.events().stream().map(SourceDefinition::id).toList();
        for (int i = 0; i < 50; i++) {
            List<String> options = QuickDuelRulesV3.eventOffer(events, "lab-null-zone", random);
            assertThat(options).hasSize(2).doesNotHaveDuplicates().doesNotContain("lab-null-zone");
            assertThat(QuickDuelRulesV3.chooseEvent(options, options.get(1))).isEqualTo(options.get(1));
        }
        assertThat(violation(() -> QuickDuelRulesV3.chooseEvent(List.of("lab-null-zone", "lab-mirror-day"),
                "lab-stance-storm"))).isEqualTo(RuleViolation.EVENT_NOT_OFFERED);
    }
}
