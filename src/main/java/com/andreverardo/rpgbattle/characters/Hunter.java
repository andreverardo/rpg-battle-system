package com.andreverardo.rpgbattle.characters;

import com.andreverardo.rpgbattle.weapons.Handaxe;

public class Hunter extends Character {
    public Hunter() {
        super(130, null, 130, CharacterClass.HUNTER, new Handaxe());
    }

    public Hunter(String name) {
        super(130, name, 130, CharacterClass.HUNTER, new Handaxe());
    }
}

