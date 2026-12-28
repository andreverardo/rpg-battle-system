package com.andreverardo.rpgbattle.engine;

import com.andreverardo.rpgbattle.characters.*;
import com.andreverardo.rpgbattle.characters.Character;


public class PlayerFactory {
    public static Character createPlayer(String name, int classChoice){
        return switch (classChoice) {
            case 1 -> new Warrior(name);
            case 2 -> new Wizard(name);
            case 3 -> new Assassin(name);
            case 4 -> new Hunter(name);
            default -> null;
        };
    }
}
