package com.arcclash.backend.e2e;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/** Minimal real-HTTP client for acceptance tests (no Spring test support involved). */
final class HttpApiClient {
    static final ObjectMapper JSON = JsonMapper.builder().build();

    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    private final String baseUrl;

    HttpApiClient(int port) {
        this.baseUrl = "http://localhost:" + port;
    }

    record Response(int status, Map<String, java.util.List<String>> headers, String raw, JsonNode body) {
        String header(String name) {
            return headers.entrySet().stream().filter(e -> e.getKey().equalsIgnoreCase(name))
                    .map(e -> e.getValue().getFirst()).findFirst().orElse(null);
        }
    }

    /** A created match as seen by its human participant. */
    record Player(UUID matchId, String token) {
        String authorization() {
            return "Bearer " + token;
        }
    }

    Response send(String method, String path, String authorization, Object body, Map<String, String> extraHeaders) {
        try {
            HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path)).timeout(Duration.ofSeconds(30));
            if (authorization != null) {
                request.header("Authorization", authorization);
            }
            extraHeaders.forEach(request::header);
            if (body == null) {
                request.method(method, HttpRequest.BodyPublishers.noBody());
            } else {
                request.header("Content-Type", "application/json")
                        .method(method, HttpRequest.BodyPublishers.ofString(
                                body instanceof String s ? s : JSON.writeValueAsString(body)));
            }
            HttpResponse<String> response = http.send(request.build(), HttpResponse.BodyHandlers.ofString());
            JsonNode json = response.body().isBlank() ? null : JSON.readTree(response.body());
            return new Response(response.statusCode(), response.headers().map(), response.body(), json);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    Response createMatch(String mode, String idempotencyKey) {
        return send("POST", "/api/matches", null, Map.of("mode", mode),
                idempotencyKey == null ? Map.of() : Map.of("Idempotency-Key", idempotencyKey));
    }

    Player createQuickDuel() {
        Response response = createMatch("QUICK_DUEL", null);
        if (response.status() != 201) {
            throw new IllegalStateException("creation failed: " + response.raw());
        }
        return new Player(UUID.fromString(response.body().get("matchId").asString()),
                response.body().get("participantToken").asString());
    }

    Response view(Player player) {
        return send("GET", "/api/matches/" + player.matchId(), player.authorization(), null, Map.of());
    }

    Response command(Player player, String action, Object body) {
        return send("POST", "/api/matches/" + player.matchId() + "/" + action, player.authorization(), body, Map.of());
    }

    /** The command the view awaits, with random legal choices taken only from the caller's own view. */
    static Command nextCommand(JsonNode view, Random random) {
        int set = view.get("setNumber").asInt();
        return switch (view.get("awaiting").asString()) {
            case "YOUR_DRAFT_PICK" -> {
                JsonNode offer = view.get("draft").get("currentOffer");
                yield new Command("draft-picks", Map.of("setNumber", set, "pickNumber",
                        view.get("draft").get("pickNumber").asInt(),
                        "characterId", offer.get(random.nextInt(offer.size())).get("id").asString()));
            }
            case "YOUR_MAGIC_SELECTION" -> {
                JsonNode deck = view.get("magic").get("deck");
                int first = random.nextInt(deck.size());
                int second = (first + 1 + random.nextInt(deck.size() - 1)) % deck.size();
                yield new Command("magic-selection", Map.of("setNumber", set, "magicIds",
                        java.util.List.of(deck.get(first).get("id").asString(), deck.get(second).get("id").asString())));
            }
            case "YOUR_EVENT_CHOICE" -> {
                JsonNode options = view.get("eventChoice");
                yield new Command("event-choice", Map.of("setNumber", set, "duelNumber",
                        view.get("duelNumber").asInt() + 1,
                        "eventId", options.get(random.nextInt(options.size())).get("id").asString()));
            }
            case "YOUR_DUEL_SUBMISSION" -> {
                java.util.List<String> fighters = new java.util.ArrayList<>();
                view.get("roster").forEach(entry -> {
                    if (!entry.get("played").asBoolean()) {
                        fighters.add(entry.get("character").get("id").asString());
                    }
                });
                java.util.List<String> magic = new java.util.ArrayList<>();
                view.get("magic").get("selected").forEach(entry -> {
                    if (!entry.get("used").asBoolean()) {
                        magic.add(entry.get("card").get("id").asString());
                    }
                });
                Map<String, Object> body = new java.util.LinkedHashMap<>();
                body.put("setNumber", set);
                body.put("duelNumber", view.get("duelNumber").asInt());
                body.put("characterId", fighters.get(random.nextInt(fighters.size())));
                body.put("stance", java.util.List.of("ATTACK", "DEFENSE", "SPEED").get(random.nextInt(3)));
                if (!magic.isEmpty() && random.nextBoolean()) {
                    body.put("magicId", magic.get(random.nextInt(magic.size())));
                }
                yield new Command("duel-submissions", body);
            }
            default -> throw new IllegalStateException("nothing to do: " + view.get("awaiting").asString());
        };
    }

    record Command(String action, Map<String, Object> body) {
    }

    static String randomToken(Random random) {
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_";
        StringBuilder token = new StringBuilder();
        for (int i = 0; i < 43; i++) {
            token.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return token.toString();
    }
}
