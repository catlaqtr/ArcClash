package com.arcclash.backend.practice;

import jakarta.validation.Valid;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Practice mode (expansion specification 13.3). Needs no token: nothing is stored or attributed. */
@RestController
@RequestMapping("/api/practice")
public class PracticeController {
    private final DuelLabService duelLab;

    public PracticeController(DuelLabService duelLab) {
        this.duelLab = duelLab;
    }

    /** Resolves one configured duel on the real engine; stores nothing. */
    @PostMapping("/duel-lab")
    public ResponseEntity<DuelLabResult> duelLab(@Valid @RequestBody DuelLabRequest request) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(duelLab.resolve(request));
    }
}
