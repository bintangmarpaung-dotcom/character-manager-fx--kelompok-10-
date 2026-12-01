
package com.unpri.charactermanager.model;

public class ModelCheck {

    private static int passed = 0;

    private static void check(String description, boolean condition) {
        if (!condition) {
            throw new AssertionError("GAGAL: " + description);
        }

        passed++;
        System.out.println("LULUS: " + description);
    }

    private static void expectError(String description, Runnable action) {
        try {
            action.run();
            throw new AssertionError("GAGAL: " + description);
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("LULUS: " + description);
        }
    }

    public static void main(String[] args) {

        // 1. Membuat karakter dengan data valid
        Character character =
                new Character("Aria", CharacterType.WARRIOR, 10);

        check("Karakter valid berhasil dibuat",
                character.getName().equals("Aria"));

        // 2. Nama karakter dibersihkan dengan trim
        Character trimmed =
                new Character("  Bima  ", CharacterType.WARRIOR, 5);

        check("Nama karakter menggunakan trim",
                trimmed.getName().equals("Bima"));

        // 3. Nama kosong harus ditolak
        expectError("Nama kosong ditolak",
                () -> new Character(" ", CharacterType.WARRIOR, 5));

        // 4. Tipe null harus ditolak
        expectError("Tipe null ditolak",
                () -> new Character("Citra", null, 5));

        // 5. Level di luar rentang harus ditolak
        expectError("Level di bawah 1 ditolak",
                () -> new Character("Dika", CharacterType.WARRIOR, 0));

        // Level maksimum karakter adalah 99
        Character maxLevel =
        new Character("Doni", CharacterType.WARRIOR, 99);

        check("Level maksimum 99 diterima",
        maxLevel.getLevel() == 99);

        // Level minimum karakter adalah 1
        Character minLevel =
        new Character("Dewi", CharacterType.WARRIOR, 1);

        check("Level minimum 1 diterima",
        minLevel.getLevel() == 1);

        // 6. MAGE tidak boleh memiliki level di atas 60
        expectError("MAGE level di atas 60 ditolak",
                () -> new Character("Eka", CharacterType.MAGE, 61));

        CharacterManager manager = new CharacterManager();

        // 7. Karakter berhasil ditambahkan
        check("Karakter berhasil ditambahkan",
                manager.addCharacter(character));

        // 8. Nama duplikat ditolak
        check("Nama duplikat ditolak",
                !manager.addCharacter(
                        new Character("aria", CharacterType.MAGE, 10)));

        check("Nama duplikat dengan huruf besar-kecil ditolak",
        !manager.addCharacter(
                new Character("ARIA", CharacterType.WARRIOR, 10)));

        // 9. Jumlah karakter benar
        check("Jumlah karakter benar",
                manager.getTotalCharacters() == 1);

        // 10. Rata-rata level benar
        manager.addCharacter(trimmed);

        check("Rata-rata level benar",
                manager.getAverageLevel() == 7.5);

        // 11. Daftar yang dikembalikan merupakan salinan
        manager.getAllCharacters().clear();

        check("Daftar karakter terlindungi",
                manager.getTotalCharacters() == 2);

        // 12. Rata-rata daftar kosong adalah nol
        CharacterManager emptyManager = new CharacterManager();

        check("Rata-rata daftar kosong adalah 0",
                emptyManager.getAverageLevel() == 0.0);

        System.out.println("\nTotal pemeriksaan lulus: " + passed);
    }
}
