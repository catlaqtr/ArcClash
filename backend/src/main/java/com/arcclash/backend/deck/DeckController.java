package com.arcclash.backend.deck;

import com.arcclash.backend.deck.DeckViews.AnalysisView;
import com.arcclash.backend.deck.DeckViews.CollectionView;
import com.arcclash.backend.deck.DeckViews.ValidationView;
import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * The deck builder's server side (expansion specification 14, TD-8): the collection of a ruleset
 * that accepts custom decks, and stateless validation and analysis. No token, nothing stored: decks
 * live in the browser until accounts exist (Q-18), and a match pins its deck only when it is created.
 */
@RestController
@RequestMapping("/api/decks")
public class DeckController {
    private final DeckService decks;

    public DeckController(DeckService decks) {
        this.decks = decks;
    }

    /** Public content: every card of the ruleset. Revalidated by its content hash ({@code ETag}). */
    @GetMapping("/collection/{ruleset}")
    public ResponseEntity<CollectionView> collection(@PathVariable String ruleset,
                                                     @RequestHeader(value = "If-None-Match", required = false)
                                                     String ifNoneMatch) {
        CollectionView view = decks.collection(ruleset);
        String etag = "\"" + view.contentHash() + "\"";
        if (etag.equals(ifNoneMatch)) {
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED).eTag(etag).cacheControl(CacheControl.noCache())
                    .build();
        }
        return ResponseEntity.ok().eTag(etag).cacheControl(CacheControl.noCache()).body(view);
    }

    @PostMapping("/validation")
    public ResponseEntity<ValidationView> validation(@Valid @RequestBody DeckRequest request) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(decks.validate(request));
    }

    @PostMapping("/analysis")
    public ResponseEntity<AnalysisView> analysis(@Valid @RequestBody DeckRequest request) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(decks.analyse(request));
    }
}
