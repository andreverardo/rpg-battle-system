package com.andreverardo.rpgbattle.engine;

import com.andreverardo.rpgbattle.characters.Character;
import com.andreverardo.rpgbattle.ui.ConsoleUi;

public class CombatEngine {
    static void main(String[] args) {
        ConsoleUi ui = new ConsoleUi();
        ui.chooseLanguage();
        String playerName = ui.requestPlayerName();
        Character player = PlayerFactory.createPlayer(playerName, ui.requestCharacterClass());
        Character randomEnemy = EnemyFactory.createRandomEnemy();
        System.out.println(player);
        System.out.println(randomEnemy);

    }
}
