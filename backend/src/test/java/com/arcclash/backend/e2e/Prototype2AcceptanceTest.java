package com.arcclash.backend.e2e;

import com.arcclash.backend.TestcontainersConfiguration;
import com.arcclash.backend.e2e.HttpApiClient.Command;
import com.arcclash.backend.e2e.HttpApiClient.Player;
import com.arcclash.backend.e2e.HttpApiClient.Response;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.match.entity.MatchDraftOfferEntity;
import com.arcclash.backend.match.entity.MatchDraftPickEntity;
import com.arcclash.backend.match.entity.MatchDuelEntity;
import com.arcclash.backend.match.entity.MatchDuelSubmissionEntity;
import com.arcclash.backend.match.repository.MatchDraftOfferRepository;
import com.arcclash.backend.match.repository.MatchDraftPickRepository;
import com.arcclash.backend.match.repository.MatchDuelRepository;
import com.arcclash.backend.match.repository.MatchDuelSubmissionRepository;
import com.arcclash.backend.match.repository.MatchEventOfferRepository;
import com.arcclash.backend.match.repository.MatchMagicSelectionRepository;
import com.arcclash.backend.match.repository.MatchRepository;
import com.arcclash.backend.match.repository.MatchSetRepository;
import com.arcclash.backend.match.service.MatchInvariants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import tools.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Phase 3 over real HTTP: new matches pin ruleset prototype-2 (D11), store version-2 documents
 * (D10), explain synergies without revealing the opponent's roster, and consume a committed magic
 * card even when Spell Shield negates it (D6).
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfiguration.class)
class Prototype2AcceptanceTest {

    private static final PlayerSide HUMAN = PlayerSide.PLAYER_ONE;
    private static final PlayerSide CPU = PlayerSide.PLAYER_TWO;
    private static final Set<String> PROTOTYPE_2_EVENTS =
            Set.of("blood-moon", "heavy-fog", "knights-kingdom", "wind-festival", "chaotic-battlefield");
    private static final List<String> REVISED_MAGIC = List.of("flame-blade", "iron-fortress", "lightning-dash",
            "mirror-curse", "weakening-curse", "armor-shatter", "time-snare", "spell-shield");
    private static final Set<String> SYNERGY_TYPES = Set.of("ROSTER_SYNERGY", "BATTLE_ORDER_SYNERGY");

    @LocalServerPort
    private int port;
    @Autowired
    private MatchRepository matches;
    @Autowired
    private MatchSetRepository sets;
    @Autowired
    private MatchDraftOfferRepository offers;
    @Autowired
    private MatchDraftPickRepository picks;
    @Autowired
    private MatchMagicSelectionRepository magic;
    @Autowired
    private MatchEventOfferRepository eventOffers;
    @Autowired
    private MatchDuelRepository duels;
    @Autowired
    private MatchDuelSubmissionRepository submissions;
    @Autowired
    private JdbcTemplate jdbc;

    private HttpApiClient api;
    private MatchInvariants invariants;

    @BeforeEach
    void setUp() {
        api = new HttpApiClient(port);
        invariants = new MatchInvariants(matches, sets, offers, picks, magic, eventOffers, duels, submissions);
    }

    @Test
    void newMatchesPlayPrototypeTwoStoreVersionTwoAndExplainSynergiesPrivately() {
        int synergySteps = 0;
        for (long seed = 1; seed <= 6; seed++) {
            Random random = new Random(seed);
            Player player = api.createQuickDuel();
            JsonNode view = api.view(player).body();
            assertThat(view.get("rulesetVersion").asString()).isEqualTo("prototype-2");
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                if (view.get("awaiting").asString().equals("YOUR_MAGIC_SELECTION")) {
                    List<String> deck = new ArrayList<>();
                    view.get("magic").get("deck").forEach(card -> deck.add(card.get("id").asString()));
                    assertThat(deck).as("the revised starter deck (D1)").containsExactlyElementsOf(REVISED_MAGIC);
                }
                Command command = HttpApiClient.nextCommand(view, random);
                Response response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                view = response.body();
                assertRosterStaysHidden(view, player.matchId());
                invariants.assertConsistent(player.matchId());
            }

            assertThat(storedFormatVersions(player.matchId())).containsOnly("2");
            for (JsonNode duel : view.get("duels")) {
                assertThat(PROTOTYPE_2_EVENTS).contains(duel.get("event").get("id").asString());
                assertThat(duel.get("playerOne").has("finalStance")).isTrue();
                assertThat(duel.get("playerTwo").get("finalStance").asString())
                        .isIn("ATTACK", "DEFENSE", "SPEED");
                for (JsonNode step : duel.get("steps")) {
                    if (step.has("source") && SYNERGY_TYPES.contains(step.get("source").get("type").asString())) {
                        synergySteps++;
                    }
                }
            }
        }
        // Five drafted fighters from four factions always include a pair, so synergies apply regularly.
        assertThat(synergySteps).as("synergies are applied and explained").isPositive();
    }

    /**
     * B4: {@code yourSynergies} is computed from the caller's own roster and previous fighter only, and
     * names exactly the synergy effects the Duel Engine then applies to the committed fighter.
     */
    @Test
    void yourSynergiesPredictsExactlyWhatTheEngineAppliesAndShowsOnlyOwnData() {
        int predictedEffects = 0;
        int battleOrderPredictions = 0;
        for (long seed = 11; seed <= 18; seed++) {
            Random random = new Random(seed);
            Player player = api.createQuickDuel();
            JsonNode view = api.view(player).body();
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                assertOwnSynergiesOnly(view);
                Command command = HttpApiClient.nextCommand(view, random);
                Response response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                if (command.action().equals("duel-submissions")) {
                    String fighter = (String) command.body().get("characterId");
                    int duelNumber = (Integer) command.body().get("duelNumber");
                    List<String> predicted = predictedSynergyEffects(view, fighter);
                    List<String> applied = appliedSynergyEffects(response.body(), duelNumber);
                    assertThat(applied).as("seed %d duel %d", seed, duelNumber).containsExactlyElementsOf(predicted);
                    predictedEffects += predicted.size();
                    battleOrderPredictions += (int) predicted.stream()
                            .filter(p -> p.startsWith("BATTLE_ORDER_SYNERGY")).count();
                }
                view = response.body();
            }
            assertThat(view.get("yourSynergies").get("fighters")).as("nothing left to commit").isEmpty();
        }
        assertThat(predictedEffects).isPositive();
        assertThat(battleOrderPredictions).isPositive();
    }

    private void assertOwnSynergiesOnly(JsonNode view) {
        JsonNode synergies = view.get("yourSynergies");
        assertThat(fieldNames(synergies)).containsExactly("roster", "previousFighterId", "battleOrder", "fighters");
        List<String> drafted = new ArrayList<>();
        List<String> unplayed = new ArrayList<>();
        Map<String, Integer> factionCounts = new LinkedHashMap<>();
        for (JsonNode entry : view.get("roster")) {
            String id = entry.get("character").get("id").asString();
            drafted.add(id);
            if (!entry.get("played").asBoolean()) {
                unplayed.add(id);
            }
            entry.get("character").get("factions").forEach(f -> factionCounts.merge(f.asString(), 1, Integer::sum));
        }
        for (JsonNode progress : synergies.get("roster")) {
            assertThat(progress.get("count").asInt()).as(progress.get("id").asString())
                    .isEqualTo(factionCounts.getOrDefault(progress.get("faction").asString(), 0));
        }
        List<String> fighterIds = new ArrayList<>();
        synergies.get("fighters").forEach(f -> fighterIds.add(f.get("characterId").asString()));
        if (drafted.size() == 5) {
            assertThat(fighterIds).as("every unplayed own fighter, nothing else").containsExactlyElementsOf(unplayed);
        } else {
            assertThat(fighterIds).isEmpty();
            assertThat(synergies.get("battleOrder")).isEmpty();
        }
        JsonNode previous = synergies.get("previousFighterId");
        String ownLastPlayed = null;
        for (JsonNode duel : view.get("duels")) {
            if (duel.get("setNumber").asInt() == view.get("setNumber").asInt()) {
                ownLastPlayed = duel.get("playerOne").get("fighter").get("id").asString();
            }
        }
        assertThat(previous.isNull() ? null : previous.asString()).isEqualTo(ownLastPlayed);
    }

    /** "type id name stat amount" for every synergy effect the view predicts for the fighter. */
    private static List<String> predictedSynergyEffects(JsonNode view, String fighter) {
        List<String> effects = new ArrayList<>();
        for (JsonNode entry : view.get("yourSynergies").get("fighters")) {
            if (entry.get("characterId").asString().equals(fighter)) {
                for (JsonNode synergy : entry.get("synergies")) {
                    for (JsonNode effect : synergy.get("effects")) {
                        assertThat(effect.get("kind").asString()).isEqualTo("STAT_CHANGE");
                        assertThat(effect.get("target").asString()).isEqualTo("SELF");
                        effects.add(synergy.get("type").asString() + " " + synergy.get("id").asString() + " "
                                + synergy.get("name").asString() + " " + effect.get("stat").asString() + " "
                                + effect.get("amount").asInt());
                    }
                }
                return effects;
            }
        }
        throw new AssertionError("no synergy entry for the committed fighter " + fighter);
    }

    /** The same description for every synergy step of the human's fighter in the resolved duel's log. */
    private static List<String> appliedSynergyEffects(JsonNode view, int duelNumber) {
        List<String> effects = new ArrayList<>();
        for (JsonNode duel : view.get("duels")) {
            if (duel.get("setNumber").asInt() != 1 || duel.get("duelNumber").asInt() != duelNumber) {
                continue;
            }
            for (JsonNode step : duel.get("steps")) {
                if (step.has("source") && SYNERGY_TYPES.contains(step.get("source").get("type").asString())
                        && step.get("side").asString().equals(HUMAN.name())) {
                    JsonNode source = step.get("source");
                    effects.add(source.get("type").asString() + " " + source.get("id").asString() + " "
                            + source.get("name").asString() + " " + step.get("stat").asString() + " "
                            + step.get("amount").asInt());
                }
            }
        }
        return effects;
    }

    /**
     * D6 over HTTP: when Spell Shield negates a harmful card, the log names the blocked effect and
     * the reason, both committed cards are consumed, and the blocked card cannot be used again.
     */
    @Test
    void spellShieldNegationConsumesBothCommittedCards() {
        for (long seed = 1; seed <= 80; seed++) {
            boolean humanShields = seed % 2 == 0;
            List<String> plan = humanShields ? List.of("spell-shield", "flame-blade")
                    : List.of("weakening-curse", "mirror-curse");
            Random random = new Random(seed);
            Player player = api.createQuickDuel();
            JsonNode view = api.view(player).body();
            while (!view.get("awaiting").asString().equals("NOTHING")) {
                Command command = command(view, random, plan);
                Response response = api.command(player, command.action(), command.body());
                assertThat(response.status()).as(response.raw()).isEqualTo(200);
                view = response.body();
                JsonNode negation = findNegation(view);
                if (negation != null) {
                    verifyConsumption(player, view, negation);
                    return;
                }
            }
        }
        throw new AssertionError("no Spell Shield negation happened in 80 matches");
    }

    private void verifyConsumption(Player player, JsonNode view, JsonNode negation) {
        JsonNode step = negation.get("step");
        JsonNode duel = negation.get("duel");
        String blockedCard = step.get("negated").get("source").get("id").asString();
        PlayerSide blockedOwner = PlayerSide.valueOf(step.get("negated").get("source").get("controller").asString());
        PlayerSide shieldOwner = PlayerSide.valueOf(step.get("protection").get("controller").asString());
        assertThat(step.get("protection").get("id").asString()).isEqualTo("spell-shield");
        assertThat(step.get("reason").asString()).isEqualTo("HARMFUL_EFFECT_FROM_OPPONENT");
        assertThat(shieldOwner).isEqualTo(blockedOwner.opponent());

        // Both committed cards are recorded on the resolved duel's submissions, so both are consumed.
        int duelNumber = duel.get("duelNumber").asInt();
        UUID duelId = duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(player.matchId()).stream()
                .filter(d -> d.getSetNumber() == 1 && d.getDuelNumber() == duelNumber).findFirst().orElseThrow().getId();
        Map<PlayerSide, String> committed = new LinkedHashMap<>();
        submissions.findAllByMatchId(player.matchId()).stream().filter(s -> s.getDuelId().equals(duelId))
                .forEach(s -> committed.put(s.getPlayerSide(), s.getMagicId()));
        assertThat(committed.get(blockedOwner)).isEqualTo(blockedCard);
        assertThat(committed.get(shieldOwner)).isEqualTo("spell-shield");

        String humanCard = blockedOwner == HUMAN ? blockedCard : "spell-shield";
        String cpuCard = blockedOwner == CPU ? blockedCard : "spell-shield";
        assertThat(view.get("magic").get("selected")).anySatisfy(entry -> {
            assertThat(entry.get("card").get("id").asString()).isEqualTo(humanCard);
            assertThat(entry.get("used").asBoolean()).as("the human's committed card is consumed").isTrue();
        });
        List<String> revealed = new ArrayList<>();
        view.get("opponent").get("revealedMagic").forEach(card -> revealed.add(card.get("id").asString()));
        assertThat(revealed).as("the CPU's committed card is consumed and revealed").contains(cpuCard);

        // The human cannot commit the consumed card again.
        JsonNode current = view;
        if (current.get("awaiting").asString().equals("YOUR_EVENT_CHOICE")) {
            Command choice = HttpApiClient.nextCommand(current, new Random(1));
            current = api.command(player, choice.action(), choice.body()).body();
        }
        if (current.get("awaiting").asString().equals("YOUR_DUEL_SUBMISSION")) {
            String fighter = null;
            for (JsonNode entry : current.get("roster")) {
                if (!entry.get("played").asBoolean()) {
                    fighter = entry.get("character").get("id").asString();
                }
            }
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("setNumber", 1);
            body.put("duelNumber", current.get("duelNumber").asInt());
            body.put("characterId", fighter);
            body.put("stance", "ATTACK");
            body.put("magicId", humanCard);
            Response reuse = api.command(player, "duel-submissions", body);
            assertThat(reuse.status()).isEqualTo(422);
            assertThat(reuse.body().get("code").asString()).isEqualTo("magic-already-used");
        }
    }

    /** The first EFFECT_NEGATED step in the view, with its duel, or {@code null}. */
    private static JsonNode findNegation(JsonNode view) {
        for (JsonNode duel : view.get("duels")) {
            for (JsonNode step : duel.get("steps")) {
                if (step.get("type").asString().equals("EFFECT_NEGATED")) {
                    var holder = HttpApiClient.JSON.createObjectNode();
                    holder.set("duel", duel);
                    holder.set("step", step);
                    return holder;
                }
            }
        }
        return null;
    }

    /** Random legal commands, except that the human selects {@code plan} and casts its cards as early as possible. */
    private static Command command(JsonNode view, Random random, List<String> plan) {
        Command command = HttpApiClient.nextCommand(view, random);
        if (command.action().equals("magic-selection")) {
            return new Command("magic-selection", Map.of("setNumber", 1, "magicIds", plan));
        }
        if (command.action().equals("duel-submissions")) {
            Map<String, Object> body = new LinkedHashMap<>(command.body());
            body.remove("magicId");
            for (JsonNode entry : view.get("magic").get("selected")) {
                if (!entry.get("used").asBoolean()) {
                    body.put("magicId", entry.get("card").get("id").asString());
                    break;
                }
            }
            return new Command("duel-submissions", body);
        }
        return command;
    }

    /**
     * The view never contains the id of a CPU fighter that is still hidden: drafted, not yet revealed
     * in a resolved duel, and not visible to the human for its own reasons (both players draft from
     * the same 21 cards). Synergy explanations carry only the synergy's own fields.
     */
    private void assertRosterStaysHidden(JsonNode view, UUID matchId) {
        Set<String> humanVisible = new HashSet<>();
        offers.findAllByMatchIdOrderBySetNumberAscPickNumberAscOptionNumberAsc(matchId).stream()
                .filter(o -> o.getPlayerSide() == HUMAN).map(MatchDraftOfferEntity::getCharacterId)
                .forEach(humanVisible::add);
        Set<UUID> resolved = new HashSet<>();
        duels.findAllByMatchIdOrderBySetNumberAscDuelNumberAsc(matchId).stream().filter(MatchDuelEntity::isResolved)
                .forEach(d -> resolved.add(d.getId()));
        Set<String> revealed = new HashSet<>();
        submissions.findAllByMatchId(matchId).stream()
                .filter(s -> s.getPlayerSide() == CPU && resolved.contains(s.getDuelId()))
                .map(MatchDuelSubmissionEntity::getCharacterId).forEach(revealed::add);
        List<String> hidden = picks.findAllByMatchIdOrderBySetNumberAscPickNumberAsc(matchId).stream()
                .filter(p -> p.getPlayerSide() == CPU).map(MatchDraftPickEntity::getCharacterId)
                .filter(id -> !revealed.contains(id) && !humanVisible.contains(id)).toList();
        String json = view.toString();
        for (String id : hidden) {
            assertThat(json).as("hidden CPU fighter %s", id).doesNotContain("\"" + id + "\"");
        }
        for (JsonNode duel : view.get("duels")) {
            for (JsonNode step : duel.get("steps")) {
                if (step.has("source") && SYNERGY_TYPES.contains(step.get("source").get("type").asString())) {
                    assertThat(fieldNames(step.get("source"))).containsExactlyInAnyOrder("type", "id", "name", "controller");
                    assertThat(fieldNames(step)).containsExactlyInAnyOrder("type", "side", "source", "stat", "amount",
                            "before", "after");
                }
            }
        }
    }

    private static List<String> fieldNames(JsonNode node) {
        List<String> names = new ArrayList<>();
        node.propertyNames().forEach(names::add);
        return names;
    }

    private List<String> storedFormatVersions(UUID matchId) {
        List<String> versions = new ArrayList<>(jdbc.queryForList(
                "SELECT ruleset_snapshot ->> 'formatVersion' FROM matches WHERE id = ?", String.class, matchId));
        versions.addAll(jdbc.queryForList(
                "SELECT deck_snapshot ->> 'formatVersion' FROM match_participants WHERE match_id = ?", String.class, matchId));
        versions.addAll(jdbc.queryForList(
                "SELECT resolution ->> 'formatVersion' FROM match_duels WHERE match_id = ?", String.class, matchId));
        return versions;
    }
}
