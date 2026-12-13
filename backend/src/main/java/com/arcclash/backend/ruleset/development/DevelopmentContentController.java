package com.arcclash.backend.ruleset.development;

import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.cpu.ladder.CpuDifficulty;
import com.arcclash.backend.game.v3.cpu.ladder.CpuPersonality;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.view.ExpansionViews;
import com.arcclash.backend.match.view.MatchView.CardView;
import com.arcclash.backend.match.view.MatchView.EventView;
import com.arcclash.backend.match.view.MatchView.MagicCardView;
import com.arcclash.backend.match.view.MatchView.SynergyInfoView;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * The local development content (expansion specification 13.5): public, read-only descriptions of
 * the enabled development packs, for the "Development content" menu choice and the Duel Lab. Holds
 * no player data. {@code 404 development-content-unavailable} when development content is off.
 */
@RestController
@RequestMapping("/api/development")
public class DevelopmentContentController {
    private final DevelopmentContent development;

    public DevelopmentContentController(DevelopmentContent development) {
        this.development = development;
    }

    /**
     * One pack: its content (with generated rules text) and its ready-made deck.
     *
     * @param cpu E7: the CPU opponent options, only for a pack with CPU decks
     */
    public record PackView(String id, String label, String description, String rulesetVersion, String contentHash,
                           int counterBonus, List<String> factions, List<CardView> characters, List<MagicCardView> magic,
                           List<EventView> events, List<SynergyInfoView> synergies, DeckView deck, int warnings,
                           @JsonInclude(JsonInclude.Include.NON_NULL) CpuOptionsView cpu) {
    }

    /** E7: what a player may choose for the CPU opponent. CPU decks are described, never listed card by card. */
    public record CpuOptionsView(List<OptionView> difficulties, List<OptionView> personalities,
                                 List<CpuDeckView> decks) {
    }

    public record OptionView(String id, String name, String description) {
    }

    public record CpuDeckView(String id, String name, String archetype, List<String> primaryFactions,
                              String splashFaction, String suggestedPersonality, String theme, String strengths,
                              String weaknesses, String combinations, String intendedChain) {
    }

    public record DeckView(List<String> characterIds, List<String> magicIds) {
    }

    public record DevelopmentContentView(List<PackView> packs) {
    }

    @GetMapping("/content")
    public ResponseEntity<DevelopmentContentView> content() {
        if (!development.isEnabled()) {
            throw new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE);
        }
        List<PackView> packs = development.packs().stream().map(DevelopmentContentController::view).toList();
        return ResponseEntity.ok().cacheControl(CacheControl.noCache()).body(new DevelopmentContentView(packs));
    }

    static PackView view(DevelopmentPack pack) {
        var ruleset = pack.ruleset();
        SynergyCatalog catalog = SynergyCatalog.from(ruleset);
        return new PackView(pack.id(), pack.label(), pack.description(), ruleset.version(), pack.contentHash(),
                ruleset.counterBonus(), ruleset.characters().stream().map(CharacterCard::faction).distinct().sorted().toList(),
                ruleset.characters().stream().map(ExpansionViews::card).toList(),
                ruleset.magic().stream().map(ExpansionViews::magic).toList(),
                ruleset.events().stream().map(ExpansionViews::event).toList(),
                catalog.synergies().stream().map(s -> ExpansionViews.synergy(ruleset, s)).toList(),
                new DeckView(pack.deck().characterIds(), pack.deck().magicIds()), pack.report().warnings().size(),
                pack.cpuDecks().isEmpty() ? null : cpuOptions(pack));
    }

    static CpuOptionsView cpuOptions(DevelopmentPack pack) {
        return new CpuOptionsView(
                java.util.Arrays.stream(CpuDifficulty.values())
                        .map(d -> new OptionView(d.id(), d.displayName(), d.description())).toList(),
                java.util.Arrays.stream(CpuPersonality.values())
                        .map(p -> new OptionView(p.id(), p.displayName(), p.description())).toList(),
                pack.cpuDecks().stream().map(d -> new CpuDeckView(d.id(), d.name(), d.archetype(), d.primaryFactions(),
                        d.splashFaction(), d.suggestedPersonality().id(), d.theme(), d.strengths(), d.weaknesses(),
                        d.combinations(), d.intendedChain() == null ? null
                        : pack.ruleset().synergies().stream().filter(s -> s.id().equals(d.intendedChain()))
                        .map(s -> s.name()).findFirst().orElse(d.intendedChain()))).toList());
    }
}
