package com.arcclash.backend.game.v3.engine;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;

/** One side's numbers after a contract-v3 duel. */
public record FighterResultV3(PlayerSide side, String characterId, CharacterStats baseStats, CharacterStats finalStats,
                              Stance submittedStance, Stance finalStance, int baseTotal, int stanceStatValue,
                              boolean countered, int counterBonus, boolean counterBonusCancelled,
                              int directPowerModifier, int power) {
}
