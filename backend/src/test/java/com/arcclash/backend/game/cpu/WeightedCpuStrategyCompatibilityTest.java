package com.arcclash.backend.game.cpu;

import com.arcclash.backend.game.character.CharacterDefinition;
import com.arcclash.backend.game.deck.Deck;
import com.arcclash.backend.game.duel.DuelRules;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.event.BattlefieldEventDefinition;
import com.arcclash.backend.game.magic.MagicCardDefinition;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.ruleset.Ruleset;
import com.arcclash.backend.game.synergy.SynergyRules;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Matches pin their CPU strategy ({@code weighted-v1}), so its decisions on prototype-1 content
 * must never change. The committed file holds 300 seeded draft, magic, event and duel decisions
 * made by the code on main before Phase 3 (commit c602689); this test must reproduce them exactly.
 * Never regenerate the file: a mismatch means the pinned CPU's behaviour changed.
 */
class WeightedCpuStrategyCompatibilityTest {

    @Test
    void weightedV1DecidesExactlyAsBeforePhase3() throws IOException {
        List<String> expected = golden();
        Deck deck = Deck.starter();
        List<BattlefieldEventDefinition> events = Ruleset.PROTOTYPE_1.events();
        WeightedCpuStrategy cpu = new WeightedCpuStrategy(new SeededRandomSource(777));
        Random r = new Random(4242);
        for (int i = 0; i < expected.size(); i++) {
            List<CharacterDefinition> shuffled = new ArrayList<>(deck.characters());
            Collections.shuffle(shuffled, r);
            List<CharacterDefinition> offer = shuffled.subList(0, 3);
            List<CharacterDefinition> roster = shuffled.subList(3, 8);
            StringBuilder line = new StringBuilder();
            line.append(cpu.chooseDraftPick(new CpuDraftContext(offer, List.of())).getId()).append(';');
            List<MagicCardDefinition> magic = cpu.chooseMagic(new CpuMagicContext(deck.magic(), roster));
            line.append(magic.get(0).getId()).append(',').append(magic.get(1).getId()).append(';');
            int e = r.nextInt(4);
            List<BattlefieldEventDefinition> options = List.of(events.get(e), events.get((e + 1 + r.nextInt(3)) % 4));
            List<CharacterDefinition> available = roster.subList(0, 1 + r.nextInt(5));
            line.append(cpu.chooseEvent(new CpuEventContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE, options,
                    available, shuffled.subList(8, 8 + 1 + r.nextInt(13)))).getId()).append(';');
            List<RevealedAction> history = new ArrayList<>();
            int h = r.nextInt(4);
            for (int k = 0; k < h; k++) {
                history.add(new RevealedAction(shuffled.get(13 + k), Stance.values()[r.nextInt(3)], null));
            }
            List<MagicCardDefinition> availableMagic = magic.subList(0, r.nextInt(3));
            BattlefieldEventDefinition active = events.get(r.nextInt(4));
            CpuDuelDecision d = cpu.chooseDuel(new CpuDuelContext(PlayerSide.PLAYER_TWO, DuelRules.PROTOTYPE,
                    SynergyRules.NONE, active, roster, available, null, availableMagic, history, r.nextInt(3), r.nextInt(3)));
            line.append(d.fighter().getId()).append(',').append(d.stance()).append(',')
                    .append(d.magic() == null ? "-" : d.magic().getId());

            assertThat(line.toString()).as("decision set %d", i).isEqualTo(expected.get(i));
        }
    }

    private static List<String> golden() throws IOException {
        try (InputStream in = WeightedCpuStrategyCompatibilityTest.class
                .getResourceAsStream("/golden/weighted-v1-prototype1-decisions.txt")) {
            if (in == null) {
                throw new IOException("missing golden decisions");
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().toList();
        }
    }
}
