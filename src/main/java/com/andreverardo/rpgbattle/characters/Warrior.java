package com.andreverardo.rpgbattle.characters;

import com.andreverardo.rpgbattle.weapons.Sword;

public class Warrior extends Character {
    public Warrior() {
        super(150.0, null, 150.0, CharacterClass.WARRIOR, new Sword());
    }

    public Warrior(String name) {
        super(150.0, name, 150.0, CharacterClass.WARRIOR, new Sword());
    }
}
