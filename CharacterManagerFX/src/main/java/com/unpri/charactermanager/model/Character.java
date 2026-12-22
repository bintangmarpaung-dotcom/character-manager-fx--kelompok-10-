
package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {
    private String name;
    private CharacterType type;
    private int level;
    private int hp;
    private int atk;
    private int mana;
    private boolean isAlive;

    public Character(String name, CharacterType type, int level) {
        validateCharacter(name, type, level);

        this.name = name.trim();
        this.type = type;
        this.level = level;
        this.hp = 100 + (level * 10);
        this.atk = 20 + (level * 3);
        this.mana = 50;
        this.isAlive = true;
    }

    private void validateCharacter(String name, CharacterType type, int level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }

        if (type == null) {
            throw new IllegalArgumentException("Role wajib dipilih");
        }

        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus 1-99");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException("MAGE maksimal level 60");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }

        this.name = name.trim();
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        validateCharacter(this.name, this.type, level);

        this.level = level;
        this.hp = 100 + (level * 10);
        this.atk = 20 + (level * 3);
    }

    public int getHp() {
        return hp;
    }

    public int getAtk() {
        return atk;
    }

    public int getMana() {
        return mana;
    }

    public boolean isAlive() {
        return isAlive;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Character character = (Character) o;
        return name.equalsIgnoreCase(character.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase());
    }

    @Override
    public String toString() {
        return "Character{name='" + name
                + "', type=" + type
                + ", level=" + level
                + ", hp=" + hp
                + ", atk=" + atk
                + ", mana=" + mana
                + ", isAlive=" + isAlive + "}";
    }
}
