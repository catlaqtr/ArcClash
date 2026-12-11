package com.arcclash.backend.deck;

import com.arcclash.backend.deck.DeckViews.AnalysisView;
import com.arcclash.backend.deck.DeckViews.CollectionCharacter;
import com.arcclash.backend.deck.DeckViews.CollectionMagic;
import com.arcclash.backend.deck.DeckViews.CollectionView;
import com.arcclash.backend.deck.DeckViews.DeckIds;
import com.arcclash.backend.deck.DeckViews.DeckRules;
import com.arcclash.backend.deck.DeckViews.Finding;
import com.arcclash.backend.deck.DeckViews.ValidationView;
import com.arcclash.backend.game.v3.content.CharacterCard;
import com.arcclash.backend.game.v3.content.ContentDeck;
import com.arcclash.backend.game.v3.content.ContentValidator;
import com.arcclash.backend.game.v3.content.RulesText;
import com.arcclash.backend.game.v3.content.ValidationProblem;
import com.arcclash.backend.game.v3.content.ValidationReport;
import com.arcclash.backend.game.v3.deck.DeckAnalysis;
import com.arcclash.backend.game.v3.model.Clause;
import com.arcclash.backend.game.v3.model.EffectSpec;
import com.arcclash.backend.game.v3.model.SourceDefinition;
import com.arcclash.backend.game.v3.synergy.SynergyCatalog;
import com.arcclash.backend.game.v3.synergy.SynergyEngine;
import com.arcclash.backend.match.error.MatchProblem;
import com.arcclash.backend.match.error.MatchProblemException;
import com.arcclash.backend.match.view.ExpansionViews;
import com.arcclash.backend.match.view.MatchView.AbilityView;
import com.arcclash.backend.ruleset.development.DevelopmentContent;
import com.arcclash.backend.ruleset.development.DevelopmentPack;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * The custom deck rules of expansion specification 4 and 14, for the rulesets that accept custom
 * decks: today the enabled development packs (E6 plan D1). Stateless: nothing about a deck is ever
 * stored here; a match pins its deck only at creation ({@code MatchCreationService}).
 */
@Service
public class DeckService {
    private final DevelopmentContent development;

    public DeckService(DevelopmentContent development) {
        this.development = development;
    }

    /** The ruleset a custom deck may be built for; 404 {@code development-content-unavailable} otherwise. */
    public DevelopmentPack ruleset(String ruleset) {
        return development.pack(ruleset)
                .orElseThrow(() -> new MatchProblemException(MatchProblem.DEVELOPMENT_CONTENT_UNAVAILABLE));
    }

    public CollectionView collection(String ruleset) {
        DevelopmentPack pack = ruleset(ruleset);
        var content = pack.ruleset();
        SynergyCatalog catalog = SynergyCatalog.from(content);
        return new CollectionView(content.version(), pack.label(), pack.description(), pack.contentHash(), true,
                content.counterBonus(),
                new DeckRules(ContentDeck.CHARACTERS, ContentDeck.MAGIC, SynergyEngine.ROSTER_SIZE),
                content.characters().stream().map(CharacterCard::faction).distinct().sorted().toList(),
                content.characters().stream().map(DeckService::character).toList(),
                content.magic().stream().map(DeckService::magic).toList(),
                catalog.synergies().stream().map(s -> ExpansionViews.synergy(content, s)).toList(),
                new DeckIds(pack.deck().characterIds(), pack.deck().magicIds()));
    }

    public ValidationView validate(DeckRequest request) {
        DevelopmentPack pack = ruleset(request.ruleset());
        return validation(pack, ContentValidator.validateDeck(pack.ruleset(), deck(request)));
    }

    public AnalysisView analyse(DeckRequest request) {
        DevelopmentPack pack = ruleset(request.ruleset());
        ContentDeck deck = deck(request);
        return new AnalysisView(pack.id(), pack.contentHash(),
                validation(pack, ContentValidator.validateDeck(pack.ruleset(), deck)),
                DeckAnalysis.analyse(pack.ruleset(), deck));
    }

    private static ContentDeck deck(DeckRequest request) {
        return new ContentDeck(request.characterIds(), request.magicIds());
    }

    private static ValidationView validation(DevelopmentPack pack, ValidationReport report) {
        return new ValidationView(pack.id(), pack.contentHash(), report.isValid(),
                report.errors().stream().map(DeckService::finding).toList(),
                report.warnings().stream().map(DeckService::finding).toList());
    }

    private static Finding finding(ValidationProblem problem) {
        return new Finding(problem.code(), problem.path(), problem.message());
    }

    private static CollectionCharacter character(CharacterCard card) {
        SourceDefinition ability = card.ability();
        return new CollectionCharacter(card.id(), card.name(), card.faction(), card.stats().getAttack(),
                card.stats().getDefense(), card.stats().getSpeed(), card.stats().total(), card.strength().name(),
                ability == null ? null : new AbilityView(ability.name(), RulesText.of(ability)),
                ability == null ? List.of() : ability.tags().stream().sorted().toList(),
                ability == null ? List.of() : effectKinds(ability));
    }

    private static CollectionMagic magic(SourceDefinition magic) {
        return new CollectionMagic(magic.id(), magic.name(), RulesText.of(magic), magic.faction(), magic.category(),
                magic.unsuppressible(), effectKinds(magic));
    }

    private static List<String> effectKinds(SourceDefinition source) {
        return source.clauses().stream().map(Clause::effects).flatMap(List::stream).map(EffectSpec::kind)
                .filter(Objects::nonNull).distinct().sorted().toList();
    }
}
