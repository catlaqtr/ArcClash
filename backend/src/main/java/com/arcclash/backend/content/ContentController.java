package com.arcclash.backend.content;

import com.arcclash.backend.game.ruleset.StarterContent;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public, read-only reference content (owner decision B1). Needs no token and holds no player
 * data. It describes what <em>new</em> matches use; existing matches keep their pinned content,
 * which their match views carry.
 */
@RestController
@RequestMapping("/api/content")
public class ContentController {
    private final ContentView current;

    /** @param newMatchContent the content new matches pin; immutable, so the view is built once */
    public ContentController(StarterContent newMatchContent) {
        this.current = ContentViews.of(newMatchContent);
    }

    /** {@code no-cache}: clients revalidate, so a new ruleset is never hidden by a stale copy. */
    @GetMapping("/current")
    public ResponseEntity<ContentView> current() {
        return ResponseEntity.ok().cacheControl(CacheControl.noCache()).body(current);
    }
}
