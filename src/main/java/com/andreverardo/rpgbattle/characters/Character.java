package com.andreverardo.rpgbattle.characters;

import com.andreverardo.rpgbattle.weapons.Weapon;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public abstract class Character {
    private static final double MIN_DEFENSE_MITIGATION = 0.4;
    private static final double MAX_DEFENSE_MITIGATION = 0.7;
    private String name;
    private double currentHealth;
    private double maxHealth;
    private Weapon weapon;
    private CharacterClass characterClass;

    public Character(double currentHealth, String name, double maxHealth, CharacterClass characterClass, Weapon weapon) {
        this.currentHealth = currentHealth;
        this.name = name;
        this.maxHealth = maxHealth;
        validateHealthLimits(currentHealth, maxHealth);
        this.characterClass = Objects.requireNonNull(characterClass);
        this.weapon = Objects.requireNonNull(weapon);
    }

    public boolean hasCustomName() {
        return name != null && !name.isBlank();
    }

    private void validateHealthLimits(double currentHealth, double maxHealth) {
        if(maxHealth <= 0 || currentHealth <= 0) {
            throw new IllegalArgumentException("Maximum health or current health must be greater than 0 during character creation.");
        }
        if(currentHealth > maxHealth) {
            throw new IllegalArgumentException("Current health cannot be greater than maximum health.");
        }
    }

    public void attack(Character target) {
       double damageDealt = this.weapon.rollDamage();
        target.takeDamage(damageDealt);
    }

    private boolean rollDefense() {
        return ThreadLocalRandom.current().nextBoolean();
    }

    private void takeDamage(double damage) {
        boolean defended = rollDefense();
        if (defended) {
            damage = calculateDamageReduction(damage);
        }
         currentHealth = Math.max(0, currentHealth - damage);
    }

    private double calculateDamageReduction (double damage) {
        double mitigationRate = ThreadLocalRandom.current().nextDouble(MIN_DEFENSE_MITIGATION, MAX_DEFENSE_MITIGATION);
        double reducedDamage = mitigationRate * damage;
        return (damage - reducedDamage);
    }

    public boolean isAlive(){
        return currentHealth > 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCurrentHealth() {
        return currentHealth;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public CharacterClass getCharacterClass() {
        return characterClass;
    }
}