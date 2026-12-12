package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.game.random.SeededRandomSource;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.engine.DuelEngineV3;
import com.arcclash.backend.game.v3.engine.DuelSetupV3;
import com.arcclash.backend.game.v3.engine.ResolutionV3;
import com.arcclash.backend.game.v3.engine.SideSetup;
import com.arcclash.backend.game.v3.model.DuelResult;
import com.arcclash.backend.game.v3.model.HistoryEntry;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.model.SynergyShape;
import com.arcclash.backend.game.v3.synergy.ShapedSynergy;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.game.v3.synergy.SynergySelection;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static com.arcclash.backend.ruleset.development.Wave3PackTest.WAVE;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * The Wave 3 synergy and chain tests and one interaction test per new faction magic card
 * (specification 19, step 4), on the cumulative twelve-faction pack: each of its 166 synergy entries
 * (the earlier waves' again, since the new factions now share the catalog) is selected by the real
 * {@link SynergyEngine}
 * for a roster or battle order that matches its shape, and changes some legal duel; a chain replaces
 * the pair of its last two factions; each new faction magic card changes some legal duel when its own
 * faction commits it.
 */
class Wave3SynergyAndMagicTest {

    private static final SynergyCatalog CATALOG = SynergyCatalog.from(WAVE);

    static Stream<String> synergyIds() {
        return WAVE.synergies().stream().map(SourceDefinition::id);
    }

    static Stream<String> factionMagicIds() {
        return WAVE.magic().stream().filter(magic -> magic.faction() != null && Wave3PackTest.NEW_FACTIONS.contains(magic.faction()))
                .map(SourceDefinition::id);
    }

    @ParameterizedTest
    @MethodSource("synergyIds")
    void everySynergyIsSelectedForItsShapeAndChangesSomeLegalDuel(String id) {
        SynergyShape shape = WAVE.shapeOf(id).orElseThrow();
        Situation situation = situation(shape);
        SynergySelection selection = SynergyEngine.select(CATALOG, situation.roster(), situation.history(),
                situation.fighterFaction());
        assertThat(selection.sources()).extracting(SourceDefinition::id).as(id + " is selected").contains(id);
        if (shape instanceof SynergyShape.Chain chain) {
            Optional<String> pair = CATALOG.pair(chain.second(), chain.third()).map(s -> s.source().id());
            assertThat(selection.replacedPair().map(s -> s.source().id())).as("the chain replaces its pair")
                    .isEqualTo(pair);
            // A chain whose last two factions have no pair (Final Hunt: Beast → Samurai) replaces nothing.
            pair.ifPresent(p -> assertThat(selection.sources()).extracting(SourceDefinition::id)
                    .as("the replaced pair does not apply").doesNotContain(p));
        }
        assertThat(RulesText.of(WAVE.synergies().stream().filter(s -> s.id().equals(id)).findFirst().orElseThrow()))
                .isNotBlank();
        assertThat(firstActivation(situation, null, id)).as(id + " never changes a duel").isPresent();
    }

    @ParameterizedTest
    @MethodSource("factionMagicIds")
    void everyFactionMagicCardChangesSomeLegalDuel(String id) {
        SourceDefinition magic = WAVE.magicCard(id).orElseThrow();
        String faction = magic.faction();
        Situation situation = new Situation(Collections.nCopies(5, faction), List.of(), faction);
        assertThat(firstActivation(situation, magic, id)).as(id + " never changes a duel").isPresent();
    }

    /** A roster and an own history of earlier duels that match the shape; the committed fighter's faction. */
    private record Situation(List<String> roster, List<HistoryEntry> history, String fighterFaction) {
    }

    private static Situation situation(SynergyShape shape) {
        return switch (shape) {
            case SynergyShape.FactionTier tier -> {
                int count = switch (tier.tier()) {
                    case I -> 2;
                    case II -> 3;
                    case III -> 5;
                };
                List<String> roster = new ArrayList<>(Collections.nCopies(count, tier.faction()));
                // Fill with distinct other factions, one each, so no partnership or other tier interferes.
                Wave3PackTest.FACTIONS.stream().filter(f -> !f.equals(tier.faction())).limit(5 - count)
                        .forEach(roster::add);
                yield new Situation(roster, List.of(), tier.faction());
            }
            case SynergyShape.Partnership partnership -> {
                String other = Wave3PackTest.FACTIONS.stream()
                        .filter(f -> !f.equals(partnership.first()) && !f.equals(partnership.second())).findFirst()
                        .orElseThrow();
                yield new Situation(List.of(partnership.first(), partnership.first(), partnership.second(),
                        partnership.second(), other), List.of(), partnership.beneficiary());
            }
            case SynergyShape.Pair pair -> new Situation(rosterOf(pair.from(), pair.to()),
                    List.of(new HistoryEntry(pair.from(), Stance.ATTACK, DuelResult.WON)), pair.to());
            case SynergyShape.Chain chain -> new Situation(rosterOf(chain.first(), chain.second(), chain.third()),
                    List.of(new HistoryEntry(chain.first(), Stance.ATTACK, DuelResult.WON),
                            new HistoryEntry(chain.second(), Stance.DEFENSE, DuelResult.LOST)), chain.third());
        };
    }

    /** Five drafted fighters containing every listed faction. */
    private static List<String> rosterOf(String... factions) {
        List<String> roster = new ArrayList<>(List.of(factions));
        while (roster.size() < 5) {
            roster.add(factions[factions.length - 1]);
        }
        return roster;
    }

    private static Optional<ResolutionV3> firstActivation(Situation situation, SourceDefinition magic, String sourceId) {
        DuelEngineV3 engine = new DuelEngineV3();
        SourceDefinition event = WAVE.event("blood-moon").orElseThrow();
        int ownWins = (int) situation.history().stream().filter(h -> h.result() == DuelResult.WON).count();
        List<HistoryEntry> opponentHistory = situation.history().stream().map(h -> new HistoryEntry("Knight",
                Stance.DEFENSE, h.result() == DuelResult.WON ? DuelResult.LOST : DuelResult.WON)).toList();
        int opponentWins = situation.history().size() - ownWins;
        for (CharacterCard fighter : WAVE.characters()) {
            if (!fighter.faction().equals(situation.fighterFaction())) {
                continue;
            }
            for (CharacterCard opponent : WAVE.characters()) {
                for (Stance own : Stance.values()) {
                    for (Stance theirs : Stance.values()) {
                        SideSetup mine = SynergyEngine.withSynergies(CATALOG, new SideSetup(fighter, own, magic,
                                List.of(), situation.roster(), situation.history(), ownWins));
                        SideSetup other = new SideSetup(opponent, theirs, null, List.of(),
                                Collections.nCopies(5, opponent.faction()), opponentHistory, opponentWins);
                        ResolutionV3 resolution = engine.resolve(new DuelSetupV3(WAVE.counterBonus(), event, mine, other,
                                situation.history().size() + 1, PlayerSide.PLAYER_ONE), new SeededRandomSource(1));
                        if (Wave3PackTest.acted(resolution, sourceId)) {
                            return Optional.of(resolution);
                        }
                    }
                }
            }
        }
        return Optional.empty();
    }
}
