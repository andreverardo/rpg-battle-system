package com.andreverardo.rpgbattle.engine;

import com.andreverardo.rpgbattle.characters.*;
import com.andreverardo.rpgbattle.characters.Character;


public class PlayerFactory {
    public static Character createPlayer(String name, int classChoice){
        switch (classChoice){
            case 1:
                return new Warrior(name);
            case 2:
                return new Wizard(name);
            case 3:
                return new Assassin(name);
            case 4:
                return new Hunter(name);
            default:
                return null;
        }
    }
}
