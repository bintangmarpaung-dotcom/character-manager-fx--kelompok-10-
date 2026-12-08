# CONTRACT.md — Character Manager v0.7

Dokumen ini menjadi kesepakatan teknis antara Model, View, dan Controller agar ketiga anggota dapat bekerja secara paralel.

## 1. Model (Milik: Micka)

Folder:
`CharacterManagerFX/src/main/java/com/unpri/charactermanager/model/`

Class:
- Character
- CharacterType
- CharacterManager

Method CharacterManager:

| Method | Keterangan |
|---|---|
| addCharacter(Character) | Menambahkan karakter, false jika duplikat |
| getAllCharacters() | Mengambil salinan daftar karakter |
| getTotalCharacters() | Menghitung jumlah karakter |
| isNameTaken(String) | Memeriksa nama yang sudah digunakan |
| getAverageLevel() | Menghitung rata-rata level, 0 jika kosong |

Aturan:
- Model tidak boleh mengimpor javafx.* maupun javax.swing.*.
- - Aturan bisnis dan validasi Model v0.6 dipertahankan. Penyesuaian package dan API dilakukan sesuai kontrak v0.7.
- Model Manager membuat ModelCheck dengan minimal 6 pemeriksaan.

## 2. View / FXML (Milik: Bintang)

Berkas:
`CharacterManagerFX/src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml`

fx:controller:
`com.unpri.charactermanager.view.CharacterController`

| fx:id | Tipe node | Fungsi |
|---|---|---|
| nameField | TextField | Input nama |
| typeCombo | ComboBox | Pilihan CharacterType |
| levelSpinner | Spinner | Input level |
| messageLabel | Label | Pesan error atau sukses |
| cardsBox | VBox | Wadah kartu karakter |
| countLabel | Label | Jumlah karakter |
| avgLevelLabel | Label | Rata-rata level |
| statusLabel | Label | Ringkasan status |

Tombol dan event:

| Komponen | onAction |
|---|---|
| Simpan | #handleSave |
| Reset | #handleReset |
| nameField | #handleSave |

## 3. Controller (Milik: Ravita)

Class:
`com.unpri.charactermanager.view.CharacterController`

Lokasi:
`CharacterManagerFX/src/main/java/com/unpri/charactermanager/view/CharacterController.java`

| Method | Keterangan |
|---|---|
| initialize() | Mengisi typeCombo dan mengatur Spinner |
| setManager(CharacterManager) | Menerima Model dari CharacterManagerApp |
| handleSave() | Membaca input, memanggil Model, lalu refreshList() |
| handleReset() | Mengosongkan input dan pesan |
| refreshList() | Memperbarui kartu, countLabel, dan avgLevelLabel |

## 4. Aturan Perubahan

- Perubahan nama fx:id atau method wajib melalui Pull Request yang disetujui ketiga anggota.
- Pull Request yang mengubah kontrak diberi label `contract`.
- Setiap anggota hanya mengubah file sesuai tanggung jawab perannya.
- Integrasi ke main dilakukan melalui Pull Request dan code review.