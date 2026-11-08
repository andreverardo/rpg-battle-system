package com.andreverardo.rpgbattle.ui;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ConsoleUi {
    private ResourceBundle bundle;
    private Scanner scanner = new Scanner(System.in);

    public void chooseLanguage(){
        Locale selectedLocale = null;
        this.bundle = ResourceBundle.getBundle("messages", Locale.getDefault());
        System.out.println(this.bundle.getString("menu.language"));
        int languageChoice = scanner.nextInt();
        switch (languageChoice) {
            case 1:
                selectedLocale = new Locale("pt", "BR");
                break;
            case 2:
                selectedLocale = new Locale("en", "US");
                break;
            default:
                selectedLocale = new Locale("pt", "BR");
        }
        this.bundle = ResourceBundle.getBundle("messages", selectedLocale);
    }

    public String requestPlayerName(){
        System.out.println(this.bundle.getString("player.name.request"));
        String playerName = scanner.next();
        return playerName;
    }
}
