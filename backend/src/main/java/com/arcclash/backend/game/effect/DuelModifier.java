package com.arcclash.backend.game.effect;

public class DuelModifier {
    private final int attackBonus;
    private final int defenseBonus;
    private final int speedBonus;
    private final int powerBonus;

    public DuelModifier(int attackBonus, int defenseBonus, int speedBonus, int powerBonus) {
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.speedBonus = speedBonus;
        this.powerBonus = powerBonus;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    public int getDefenseBonus() {
        return defenseBonus;
    }

    public int getSpeedBonus() {
        return speedBonus;
    }

    public int getPowerBonus() {
        return powerBonus;
    }
}
