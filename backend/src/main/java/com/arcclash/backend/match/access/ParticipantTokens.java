package com.arcclash.backend.match.access;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import java.util.regex.Pattern;

/**
 * Prototype participant tokens (temporary authorization until accounts exist; see
 * docs/decisions/ADR-0002-prototype-participant-tokens.md).
 *
 * <p>A token is 32 bytes from {@link SecureRandom}, base64url-encoded without padding (43
 * characters, 256 bits). Only its SHA-256 hash is stored. Tokens travel only in the
 * {@code Authorization: Bearer} header and must never be logged.
 */
@Component
public class ParticipantTokens {

    private static final int TOKEN_BYTES = 32;
    private static final Pattern TOKEN_FORMAT = Pattern.compile("[A-Za-z0-9_-]{43}");
    private static final Pattern IDEMPOTENCY_KEY_FORMAT = Pattern.compile("[A-Za-z0-9_-]{32,128}");

    private final SecureRandom random = new SecureRandom();

    /** A fresh token and the hash to store. The plain token is returned to the client once. */
    public IssuedToken issue() {
        byte[] bytes = new byte[TOKEN_BYTES];
        random.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        return new IssuedToken(token, hash(token));
    }

    public boolean isWellFormedToken(String token) {
        return token != null && TOKEN_FORMAT.matcher(token).matches();
    }

    public boolean isWellFormedIdempotencyKey(String key) {
        return key != null && IDEMPOTENCY_KEY_FORMAT.matcher(key).matches();
    }

    /** Lower-case hex SHA-256 of a token or idempotency key. */
    public String hash(String secret) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(secret.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is unavailable", e);
        }
    }

    /** A newly issued token; {@link #toString()} never reveals the plain token. */
    public record IssuedToken(String token, String hash) {
        @Override
        public String toString() {
            return "IssuedToken[token=<redacted>, hash=" + hash + "]";
        }
    }
}
