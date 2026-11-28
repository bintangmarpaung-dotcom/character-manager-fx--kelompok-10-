
package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters = new ArrayList<>();

    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }

        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public boolean isNameTaken(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }

        String target = name.trim();

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(target)) {
                return true;
            }
        }

        return false;
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        int totalLevel = 0;

        for (Character character : characters) {
            totalLevel += character.getLevel();
        }

        return (double) totalLevel / characters.size();
    }
}
