package com.andreverardo.rpgbattle.characters;

import com.andreverardo.rpgbattle.weapons.Dagger;

public class Assassin extends Character {
    public Assassin() {
        super(90, null, 90, CharacterClass.ASSASSIN, new Dagger());
    }

    public Assassin(String name) {
        super(90, name, 90, CharacterClass.ASSASSIN, new Dagger());
    }

}
