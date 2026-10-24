
package com.arcclash.backend.game.effect;

public class MagicEffectResolver {

    public MagicEffectResult resolve(
            String firstCardId,
            String secondCardId) {

        Bonuses first = new Bonuses();
        Bonuses second = new Bonuses();

        applyCard(firstCardId, first, second);
        applyCard(secondCardId, second, first);

        return new MagicEffectResult(
                first.toModifier(),
                second.toModifier()
        );
    }

    private void applyCard(
            String cardId,
            Bonuses owner,
            Bonuses opponent) {

        if (cardId == null) {
            return;
        }

        switch (cardId) {
            case "flame-blade" ->
                    owner.attack += 3;

            case "iron-fortress" ->
                    owner.defense += 3;

            case "lightning-dash" ->
                    owner.speed += 3;

            case "spirit-burst" ->
                    owner.power += 5;

            case "weakening-curse" ->
                    opponent.attack -= 3;

            case "armor-shatter" ->
                    opponent.defense -= 3;

            case "time-snare" ->
                    opponent.speed -= 3;

            case "dual-momentum" -> {
                owner.attack += 2;
                owner.speed += 2;
            }

            case "winters-grasp" -> {
                opponent.defense -= 2;
                opponent.speed -= 2;
            }

            default -> throw new IllegalArgumentException(
                    "Unknown magic card: " + cardId
            );
        }
    }

    private static class Bonuses {
        int attack;
        int defense;
        int speed;
        int power;

        DuelModifier toModifier() {
            return new DuelModifier(
                    attack,
                    defense,
                    speed,
                    power
            );
        }
    }
}
