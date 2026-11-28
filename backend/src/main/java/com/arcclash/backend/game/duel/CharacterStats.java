package com.arcclash.backend.game.duel;

import java.util.Objects;

/** Immutable, non-negative ATK/DEF/SPD values (base card stats or final duel stats). */
public final class CharacterStats {
    private final int attack;
    private final int defense;
    private final int speed;

    public CharacterStats(int attack, int defense, int speed) {
        if (attack < 0) {
            throw new IllegalArgumentException("attack cannot be negative");
        }
        if (defense < 0) {
            throw new IllegalArgumentException("defense cannot be negative");
        }
        if (speed < 0) {
            throw new IllegalArgumentException("speed cannot be negative");
        }
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public int get(Stat stat) {
        return switch (stat) {
            case ATTACK -> attack;
            case DEFENSE -> defense;
            case SPEED -> speed;
        };
    }

    /** ATK + DEF + SPD. */
    public int total() {
        return attack + defense + speed;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CharacterStats other
                && attack == other.attack
                && defense == other.defense
                && speed == other.speed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(attack, defense, speed);
    }

    @Override
    public String toString() {
        return "ATK " + attack + " / DEF " + defense + " / SPD " + speed;
    }
}
