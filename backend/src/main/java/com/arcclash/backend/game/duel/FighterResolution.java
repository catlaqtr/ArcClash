package com.arcclash.backend.game.duel;

/**
 * Final numbers for one fighter in a resolved duel.
 *
 * @param side                 the player
 * @param characterId          the revealed fighter
 * @param baseStats            catalog stats before any effect
 * @param finalStats           stats after all modifiers and the floor at 0
 * @param submittedStance      the stance the player committed
 * @param finalStance          the stance used for scoring (equal to the submitted stance until
 *                             stance-changing effects exist)
 * @param baseTotal            final ATK + DEF + SPD
 * @param stanceStatValue      the final stat matching the final stance, counted a second time
 * @param counterBonus         counter bonus received (0 if the stance did not counter)
 * @param directPowerModifier  sum of explicit direct Duel Power modifiers
 * @param finalPower           the Duel Power compared to decide the winner
 */
public record FighterResolution(
        PlayerSide side,
        String characterId,
        CharacterStats baseStats,
        CharacterStats finalStats,
        Stance submittedStance,
        Stance finalStance,
        int baseTotal,
        int stanceStatValue,
        int counterBonus,
        int directPowerModifier,
        int finalPower
) {
    public boolean receivedCounterBonus() {
        return counterBonus > 0;
    }
}
