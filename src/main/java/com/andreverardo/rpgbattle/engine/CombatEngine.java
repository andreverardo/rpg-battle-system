package com.andreverardo.rpgbattle.engine;

import com.andreverardo.rpgbattle.ui.ConsoleUi;

public class CombatEngine {
    static void main(String[] args) {
        ConsoleUi ui = new ConsoleUi();
        ui.chooseLanguage();
        String playerName = ui.requestPlayerName();
    }
}
