package com.arcclash.backend.match.access;

import com.arcclash.backend.match.access.ParticipantTokens.IssuedToken;
import org.junit.jupiter.api.Test;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ParticipantTokensTest {

    private final ParticipantTokens tokens = new ParticipantTokens();

    @Test
    void issuedTokensAreUniqueAndOnlyTheirHashIsExposedByToString() {
        Set<String> issued = new HashSet<>();
        for (int i = 0; i < 1_000; i++) {
            IssuedToken token = tokens.issue();
            assertThat(tokens.isWellFormedToken(token.token())).isTrue();
            assertThat(token.hash()).isEqualTo(tokens.hash(token.token())).hasSize(64);
            assertThat(token.toString()).doesNotContain(token.token());
            issued.add(token.token());
        }
        assertThat(issued).hasSize(1_000);
    }

    @Test
    void randomlyGeneratedIdempotencyKeysAreAccepted() {
        SecureRandom random = new SecureRandom();
        for (int i = 0; i < 10_000; i++) {
            byte[] bytes = new byte[24];
            random.nextBytes(bytes);
            assertThat(tokens.isWellFormedIdempotencyKey(UUID.randomUUID().toString())).isTrue();
            assertThat(tokens.isWellFormedIdempotencyKey(Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)))
                    .isTrue();
        }
    }

    @Test
    void malformedOrObviouslyNonRandomIdempotencyKeysAreRejected() {
        assertThat(tokens.isWellFormedIdempotencyKey(null)).isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("a".repeat(31) + "b")).as("constant").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("0".repeat(32))).isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("ab".repeat(16))).as("repeating pattern").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey(new UUID(0, 0).toString())).as("nil UUID").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee")).isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("abcdefgh".repeat(3))).as("too short").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("abcdefgh".repeat(17))).as("too long").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("abcdefgh".repeat(4) + "!")).as("invalid character").isFalse();
        assertThat(tokens.isWellFormedIdempotencyKey("abcdefgh".repeat(4))).as("8 distinct characters").isTrue();
    }
}
