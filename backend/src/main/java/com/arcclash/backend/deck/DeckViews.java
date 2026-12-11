package com.arcclash.backend.deck;

import com.arcclash.backend.game.v3.deck.DeckAnalysis;
import com.arcclash.backend.match.view.MatchView.AbilityView;
import com.arcclash.backend.match.view.MatchView.SynergyInfoView;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

/** Responses of the deck endpoints. They describe public content and the caller's own request only. */
public final class DeckViews {

    private DeckViews() {
    }

    /**
     * The collection of a ruleset that accepts custom decks: every card (all available, nothing
     * unlocked), its generated rules text and the categories the builder filters by.
     *
     * @param readyMadeDeck the pack's ready-made deck, the CPU's deck in its matches
     */
    public record CollectionView(String ruleset, String label, String description, String contentHash,
                                 boolean development, int counterBonus, DeckRules deckRules, List<String> factions,
                                 List<CollectionCharacter> characters, List<CollectionMagic> magic,
                                 List<SynergyInfoView> synergies, DeckIds readyMadeDeck) {
    }

    /** @param rosterSize fighters drafted per set; the potential synergies assume it */
    public record DeckRules(int characters, int magic, int rosterSize) {
    }

    /**
     * @param abilityCategories the ability's category tags (empty without an ability)
     * @param effectKinds       the distinct effect kinds of the ability's clauses
     */
    public record CollectionCharacter(String id, String name, String faction, int attack, int defense, int speed,
                                      int total, String strength,
                                      @JsonInclude(JsonInclude.Include.NON_NULL) AbilityView ability,
                                      List<String> abilityCategories, List<String> effectKinds) {
    }

    /** @param faction faction magic only fighters of this faction may use, else {@code null} (universal) */
    public record CollectionMagic(String id, String name, String description,
                                  @JsonInclude(JsonInclude.Include.NON_NULL) String faction,
                                  @JsonInclude(JsonInclude.Include.NON_NULL) String category,
                                  boolean unsuppressible, List<String> effectKinds) {
    }

    public record DeckIds(List<String> characterIds, List<String> magicIds) {
    }

    /** One finding of the deck validation (specification 4.2): errors block matches, warnings never. */
    public record Finding(String code, String path, String message) {
    }

    public record ValidationView(String ruleset, String contentHash, boolean valid, List<Finding> errors,
                                 List<Finding> warnings) {
    }

    /** The validation and what a roster drafted from the deck could reach; nothing here is active. */
    public record AnalysisView(String ruleset, String contentHash, ValidationView validation,
                               DeckAnalysis.Result analysis) {
    }
}
