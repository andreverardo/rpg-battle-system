package com.andreverardo.rpgbattle.weapons;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Weapon {
    private final String name;
    private final double minDamage;
    private final double maxDamage;
    
    protected Weapon(String name, double minDamage, double maxDamage) {
        validateName(name);
        validateDamageRange(minDamage, maxDamage);
        this.name = name;
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
    }

    private void validateDamageRange(double minDamage, double maxDamage) {
        if(minDamage >= maxDamage) {
            throw new IllegalArgumentException("The minimum damage cannot be greater than or equal to the maximum damage.");
        }
        if (minDamage < 0) {
            throw new IllegalArgumentException("Minimum damage cannot be negative.");
        }
    }

    public double rollDamage() {
        return ThreadLocalRandom.current().nextDouble(minDamage, maxDamage);
    }

    public String getName() {
        return name;
    }
}
