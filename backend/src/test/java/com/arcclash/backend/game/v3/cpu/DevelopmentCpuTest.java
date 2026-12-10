package com.arcclash.backend.game.v3.cpu;

import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentRuleset;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3;
import com.arcclash.backend.game.v3.match.QuickDuelRulesV3Test;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DevelopmentCpuTest {
    private static final ContentRuleset LAB = QuickDuelRulesV3Test.load();

    @Test
    void theCpuOnlyCommitsMagicTheSubmissionRulesAccept() {
        List<CharacterCard> remaining = LAB.characters().subList(0, 5);
        List<SourceDefinition> magic = List.of(LAB.magicCard("lab-smoke-bomb").orElseThrow(),
                LAB.magicCard("lab-flame-edge").orElseThrow());
        int withMagic = 0;
        for (SourceDefinition event : LAB.events()) {
            for (long seed = 0; seed < 200; seed++) {
                DevelopmentCpu.Decision decision = new DevelopmentCpu(new SeededRandomSource(seed)).duel(event, remaining, magic);
                CharacterCard fighter = LAB.character(decision.fighterId()).orElseThrow();
                assertThat(remaining).contains(fighter);
                if (decision.magicId() != null) {
                    withMagic++;
                    assertThat(QuickDuelRulesV3.magicRefusal(event, LAB.magicCard(decision.magicId()).orElseThrow(),
                            fighter, decision.stance())).as(event.id() + " " + decision).isEmpty();
                }
            }
        }
        assertThat(withMagic).isPositive();
    }

    @Test
    void theCpuDraftsFromItsOwnOfferAndSelectsTwoOfItsOwnMagicCards() {
        DevelopmentCpu cpu = new DevelopmentCpu(new SeededRandomSource(1));
        List<CharacterCard> offer = LAB.characters().subList(3, 6);
        assertThat(offer).contains(cpu.draftPick(offer));
        List<SourceDefinition> deck = LAB.magic().subList(0, 8);
        assertThat(cpu.magic(deck, LAB.characters().subList(0, 5))).hasSize(2).doesNotHaveDuplicates()
                .isSubsetOf(deck.stream().map(SourceDefinition::id).toList());
        assertThat(Stance.values()).isNotEmpty();
    }
}
