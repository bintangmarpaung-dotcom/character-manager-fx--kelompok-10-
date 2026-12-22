
package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {

    private final ArrayList<Character> characters = new ArrayList<>();

    // Menambahkan karakter baru
    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }

        // Mencegah nama karakter duplikat (tidak membedakan huruf besar/kecil)
        if (isNameTaken(character.getName())) {
            return false;
        }

        characters.add(character);
        return true;
    }

    // Memeriksa apakah nama karakter sudah digunakan
    public boolean isNameTaken(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // Mencari karakter berdasarkan nama (case-insensitive)
    public Character findByName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    // Menghapus karakter berdasarkan nama
    public boolean removeCharacter(String name) {
        Character target = findByName(name);

        if (target == null) {
            return false;
        }

        return characters.remove(target);
    }

    // Mencari semua karakter berdasarkan role
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        if (type == null) {
            return result;
        }

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    // Mengambil seluruh karakter dalam bentuk salinan daftar
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // Mengambil jumlah seluruh karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // Menghitung rata-rata level seluruh karakter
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
