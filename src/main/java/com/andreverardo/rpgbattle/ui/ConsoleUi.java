package com.andreverardo.rpgbattle.ui;

import com.andreverardo.rpgbattle.characters.Character;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ConsoleUi {
    private ResourceBundle bundle;
    private final Scanner scanner = new Scanner(System.in);

    public void chooseLanguage() {
        Locale selectedLocale = null;
        this.bundle = ResourceBundle.getBundle("messages", Locale.getDefault());
        System.out.println(this.bundle.getString("menu.language"));
        int languageChoice = scanner.nextInt();
        scanner.nextLine();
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

    public String requestPlayerName() {
        System.out.println(this.bundle.getString("player.name.request"));
        String playerName = scanner.nextLine().trim();
        while (playerName.isBlank()) {
            System.out.println(this.bundle.getString("player.name.isblank"));
            System.out.println(this.bundle.getString("player.name.request"));
            playerName = scanner.nextLine().trim();
        }
        return playerName;
    }

    public int requestCharacterClass() {
        System.out.println(this.bundle.getString("player.class.request"));
        int classChoice;
        do {
            while(!scanner.hasNextInt()){
                System.out.println(this.bundle.getString("player.class.error.invalid_type_int"));
                scanner.nextLine();
            }
            classChoice = scanner.nextInt();
            if (classChoice > 4 || classChoice <= 0) {
                System.out.println(this.bundle.getString("player.class.error.out_of_range"));
            }
            scanner.nextLine();

        } while(classChoice > 4 || classChoice <= 0);

        return classChoice;
    }

    public String resolveCharacterName(Character character) {
        if (character.hasCustomName()) {
            return character.getName();
        } else {
            return switch (character.getCharacterClass()) {
                case WARRIOR -> this.bundle.getString("class.warrior");
                case WIZARD -> this.bundle.getString("class.wizard");
                case HUNTER -> this.bundle.getString("class.hunter");
                case ASSASSIN -> this.bundle.getString("class.assassin");
            };
        }
    }
}
