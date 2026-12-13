package com.arcclash.backend.game.v3.cpu.ladder;

import com.arcclash.backend.game.duel.Stance;

/**
 * A personality's weights over the shared scoring (expansion specification 12.2). Every term is
 * bounded: a stance bias or an event tilt is a few hundredths of a win probability, so a
 * personality changes the style and never lifts or drops a difficulty tier.
 *
 * @param attackBias        utility added to choosing Attack stance
 * @param defenseBias       utility added to choosing Defense stance
 * @param speedBias         utility added to choosing Speed stance
 * @param offenseMagic      weight of offensive magic (enhancement, strike, curse, theft)
 * @param protectionMagic   weight of protection and negation magic
 * @param tacticalMagic     weight of stance and answer magic
 * @param amplifyMagic      weight of amplification
 * @param randomMagic       weight of magic with random outcomes
 * @param synergyWeight     weight of tiers, partnerships, pairs and chains in drafting and ordering
 * @param risk              preference for spread in the outcome (positive seeks variance)
 * @param highRiskEvents    tilt towards high-risk events
 * @param attackEvents      tilt towards events that raise attack
 * @param defenseEvents     tilt towards events that raise defence
 * @param magicEagerness    shift of the spend-or-hold threshold (positive spends earlier)
 * @param temperature       factor on the difficulty's softmax temperature
 * @param predictionTrust   exponent on the revealed stance tendencies (Hard and Expert)
 * @param earlyStrength     utility for fielding strong fighters early (negative saves them)
 * @param draftAttack       draft weight of ATK
 * @param draftDefense      draft weight of DEF
 * @param draftSpeed        draft weight of SPD
 */
public record PersonalityProfile(double attackBias, double defenseBias, double speedBias, double offenseMagic,
                                 double protectionMagic, double tacticalMagic, double amplifyMagic,
                                 double randomMagic, double synergyWeight, double risk, double highRiskEvents,
                                 double attackEvents, double defenseEvents, double magicEagerness,
                                 double temperature, double predictionTrust, double earlyStrength,
                                 double draftAttack, double draftDefense, double draftSpeed) {

    static final PersonalityProfile BALANCED = new PersonalityProfile(0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0,
            1, 1, 0, 0, 0, 0);

    static PersonalityProfile of(CpuPersonality personality) {
        return switch (personality) {
            case AGGRESSIVE -> new PersonalityProfile(0.05, -0.02, 0.0, 1.3, 0.8, 0.9, 1.0, 1.0, 1.0, 0.3, 0.02,
                    0.05, -0.02, 0.05, 1.0, 1.0, 0.04, 0.4, 0.0, 0.1);
            case DEFENSIVE -> new PersonalityProfile(-0.02, 0.05, 0.0, 0.85, 1.35, 1.0, 1.0, 0.8, 1.0, -0.4, -0.06,
                    -0.02, 0.05, -0.05, 0.9, 1.0, -0.04, 0.0, 0.4, 0.0);
            case TACTICAL -> new PersonalityProfile(0.0, 0.0, 0.01, 1.0, 1.1, 1.4, 1.0, 0.9, 1.0, 0.0, -0.02, 0.0, 0.0,
                    0.0, 0.7, 1.4, 0.0, 0.0, 0.0, 0.2);
            case COMBO -> new PersonalityProfile(0.0, 0.0, 0.0, 1.0, 0.95, 0.9, 1.5, 1.0, 1.7, 0.0, 0.0, 0.0, 0.0,
                    0.0, 1.0, 1.0, -0.02, 0.0, 0.0, 0.0);
            case GAMBLER -> new PersonalityProfile(0.0, 0.0, 0.0, 1.15, 0.8, 1.0, 1.0, 1.5, 0.9, 0.8, 0.1, 0.0, 0.0,
                    0.08, 1.8, 0.8, 0.02, 0.1, 0.0, 0.1);
            case ADAPTIVE -> new PersonalityProfile(0, 0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1.0, 1.15, 0, 0, 0, 0);
        };
    }

    public double stanceBias(Stance stance) {
        return switch (stance) {
            case ATTACK -> attackBias;
            case DEFENSE -> defenseBias;
            case SPEED -> speedBias;
        };
    }

    /**
     * Adaptive: moves towards the counter of the opponent's revealed habits. An opponent who attacks
     * often meets Defense (which beats Attack), one who defends meets Speed, one who is fast meets
     * Attack; an opponent who uses magic often raises the value of protection. With no evidence the
     * profile stays balanced.
     */
    PersonalityProfile adaptedTo(OpponentTendencies tendencies) {
        if (tendencies.observations() == 0) {
            return this;
        }
        double confidence = Math.min(1.0, tendencies.observations() / 4.0);
        double attack = 0.06 * confidence * (tendencies.share(Stance.SPEED) - 1.0 / 3);
        double defense = 0.06 * confidence * (tendencies.share(Stance.ATTACK) - 1.0 / 3);
        double speed = 0.06 * confidence * (tendencies.share(Stance.DEFENSE) - 1.0 / 3);
        double protection = 1.0 + 0.4 * confidence * tendencies.magicRate();
        return new PersonalityProfile(attack * 3, defense * 3, speed * 3, offenseMagic, protection, tacticalMagic,
                amplifyMagic, randomMagic, synergyWeight, risk, highRiskEvents, attackEvents, defenseEvents,
                magicEagerness, temperature, predictionTrust, earlyStrength, draftAttack, draftDefense, draftSpeed);
    }
}
