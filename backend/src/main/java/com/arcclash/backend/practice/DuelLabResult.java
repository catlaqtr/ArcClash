package com.arcclash.backend.practice;

import com.arcclash.backend.game.duel.CharacterStats;
import com.arcclash.backend.game.duel.PlayerSide;
import com.arcclash.backend.game.duel.Stance;
import com.arcclash.backend.match.view.MatchView.DuelResultView;
import com.arcclash.backend.match.view.MatchView.FighterPreviewView;
import com.arcclash.backend.match.view.MatchView.StatsView;

/**
 * The resolved Duel Lab duel: the normal contract-v3 duel result and explanation log, each side's
 * selected synergies and final calculation, and the seed that reproduces it. Nothing was stored.
 */
public record DuelLabResult(String ruleset, String contentHash, long seed, int duelNumber, int playerOneWins,
                            int playerTwoWins, PlayerSide priorityHolder, DuelResultView duel,
                            FighterPreviewView playerOneSynergies, FighterPreviewView playerTwoSynergies,
                            Calculation playerOne, Calculation playerTwo) {

    /** One side's final numbers, as the engine computed them. */
    public record Calculation(StatsView baseStats, StatsView finalStats, Stance submittedStance, Stance finalStance,
                              int baseTotal, int stanceStatValue, boolean countered, int counterBonus,
                              boolean counterBonusCancelled, int directPowerModifier, int power) {
    }

    static StatsView stats(CharacterStats stats) {
        return new StatsView(stats.getAttack(), stats.getDefense(), stats.getSpeed());
    }
}
