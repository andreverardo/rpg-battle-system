package com.andreverardo.rpgbattle.characters;

import com.andreverardo.rpgbattle.weapons.Wand;
import com.andreverardo.rpgbattle.weapons.Weapon;

public class Wizard extends Character {
    public Wizard() {
        super(110, null, 110, CharacterClass.WIZARD, new Wand());
    }

    public Wizard(String name) {
        super(110, name, 110, CharacterClass.WIZARD, new Wand());
    }
}
