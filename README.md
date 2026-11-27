# Character Manager v0.7 — Kelompok 10

## Deskripsi Proyek

Character Manager v0.7 merupakan pengembangan dari aplikasi Character Manager v0.6 yang sebelumnya menggunakan Java Swing. Pada versi 0.7, aplikasi dimigrasikan menggunakan JavaFX dan FXML dengan menerapkan pola arsitektur Model-View-Controller (MVC).

Pengembangan ini bertujuan untuk memisahkan bagian Model, View, dan Controller agar setiap bagian memiliki tanggung jawab masing-masing serta memungkinkan anggota kelompok bekerja secara paralel melalui Git dan GitHub.

## Identitas Kelompok

- **Nama Proyek:** Character Manager v0.7
- **Kode Kelompok:** Kelompok 10
- **Repository:** [character-manager-fx--kelompok-10-](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-)

## Anggota dan Peran

| Nama | NIM | Peran | Username GitHub | Branch |
|---|---|---|---|---|
| Micka | 253303621226 | Model Manager | mickapasaribu84-prog | `feature/model` |
| Bintang | 253303621210 | View Manager / Team Lead | bintangmarpaung-dotcom | `feature/view` |
| Ravita | 253303621209 | Controller Manager | vita23rav | `feature/controller` |

## Teknologi

- Java 17
- JavaFX 21
- FXML
- Maven
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## Cara Menjalankan Aplikasi

Pastikan Java JDK 17 dan Maven sudah terpasang pada komputer.

Clone repository:

```bash
git clone https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-.git
```

Masuk ke folder proyek:

```bash
cd character-manager-fx--kelompok-10-
```

Jalankan aplikasi menggunakan Maven:

```bash
mvn javafx:run
```

## Struktur Project

Struktur project yang digunakan:

```text
character-manager-fx--kelompok-10-/
│
├── pom.xml
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/unpri/charactermanager/
│   │   │       ├── CharacterManagerApp.java
│   │   │       ├── model/
│   │   │       │   ├── Character.java
│   │   │       │   ├── CharacterType.java
│   │   │       │   └── CharacterManager.java
│   │   │       └── view/
│   │   │           └── CharacterController.java
│   │   │
│   │   └── resources/
│   │       └── com/unpri/charactermanager/view/
│   │           └── CharacterView.fxml
│   │
│   └── test/
│       └── java/
│           └── ModelCheck.java
│
├── README.md
├── CONTRACT.md
└── .gitignore
```

*Catatan: Struktur di atas merupakan rancangan awal. Sesuaikan dengan struktur folder dan package yang benar-benar digunakan pada project akhir.*

## Alur MVC (Tombol Simpan)

Alur kerja aplikasi ketika pengguna menekan tombol Simpan:

1. **View:** Pengguna memasukkan data karakter dan menekan tombol Simpan.
2. **Controller:** `CharacterController.handleSave()` menerima input dari View.
3. **Model:** Controller memanggil `CharacterManager.addCharacter()` untuk menambahkan karakter.
4. **Controller:** Controller memanggil `refreshList()` untuk memperbarui tampilan.
5. **View:** Daftar karakter, jumlah karakter, dan rata-rata level diperbarui.

Alur singkat:

```text
View (Klik Simpan)
        |
        v
Controller.handleSave()
        |
        v
Model.addCharacter()
        |
        v
Controller.refreshList()
        |
        v
View (Daftar dan status diperbarui)
```

## Screenshot Aplikasi

Tambahkan screenshot hasil aplikasi setelah implementasi selesai.

| No. | Screenshot | Keterangan |
|---|---|---|
| 1 | `docs/01-kosong.png` | Tampilan aplikasi ketika belum ada karakter |
| 2 | `docs/02-data.png` | Tampilan aplikasi setelah karakter ditambahkan |
| 3 | `docs/03-error.png` | Tampilan pesan kesalahan validasi |
| 4 | `docs/04-scene-builder.png` | Tampilan desain FXML di Scene Builder |

## Bukti Model Bersih

Model harus berdiri sendiri dan tidak bergantung pada JavaFX maupun Java Swing.

Perintah untuk memeriksa Model:

```bash
grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
```

**Hasil pemeriksaan:** [Isi hasil pemeriksaan setelah perintah dijalankan].

Model dinyatakan bersih apabila tidak ditemukan penggunaan package JavaFX maupun Java Swing di dalam folder Model.

## Tabel Pengujian

Pengujian dilakukan untuk memastikan aplikasi berjalan sesuai dengan perilaku Character Manager v0.6 dan ketentuan pengembangan v0.7.

| No. | Input / Skenario | Hasil yang Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Pesan "Nama wajib diisi" | [Isi setelah diuji] | [Isi] |
| 2 | Level 0 | Pesan level tidak valid | [Isi setelah diuji] | [Isi] |
| 3 | Level di atas 99 | Pesan level tidak valid | [Isi setelah diuji] | [Isi] |
| 4 | Level berupa huruf | Pesan kesalahan tampil dan aplikasi tidak crash | [Isi setelah diuji] | [Isi] |
| 5 | Nama karakter valid | Karakter berhasil ditambahkan | [Isi setelah diuji] | [Isi] |
| 6 | Nama karakter duplikat | Pesan kesalahan duplikasi tampil | [Isi setelah diuji] | [Isi] |
| 7 | Karakter dengan tipe WARRIOR | Karakter ditambahkan dengan tipe yang sesuai | [Isi setelah diuji] | [Isi] |
| 8 | Tombol Reset | Input dan pesan kembali kosong tanpa menyimpan data | [Isi setelah diuji] | [Isi] |
| 9 | Rata-rata level | Nilai rata-rata diperbarui sesuai data karakter | [Isi setelah diuji] | [Isi] |
| 10 | Daftar karakter kosong | Rata-rata level bernilai 0 | [Isi setelah diuji] | [Isi] |

*Catatan: Hasil nyata harus diisi berdasarkan pengujian aplikasi yang benar-benar dilakukan, bukan perkiraan.*

## Kolaborasi Git

Pengembangan proyek dilakukan secara kolaboratif menggunakan Git dan GitHub.

Setiap anggota bekerja pada branch sesuai dengan perannya masing-masing. Perubahan kode diajukan melalui Pull Request (PR) ke branch `main` dan harus melalui proses code review sebelum digabungkan.

**Aturan kolaborasi:**

- Tidak melakukan commit langsung ke branch `main`.
- Setiap anggota menggunakan branch sesuai perannya.
- Menggunakan format Conventional Commits.
- Setiap anggota membuat minimal 5 commit bermakna.
- Setiap anggota membuat minimal 2 Pull Request.
- Setiap Pull Request harus mendapatkan minimal 1 approval sebelum di-merge.
- Melakukan review silang antaranggota.

**Merge Strategy:** [Isi strategi yang digunakan: Squash and merge / Merge commit].

**Pull Request yang sudah di-merge:**

1. [PR Model Manager — isi tautan PR]
2. [PR View Manager — isi tautan PR]
3. [PR Controller Manager — isi tautan PR]
4. [PR tambahan — isi jika ada]

## Pembagian Kerja

| Anggota | Tanggung Jawab |
|---|---|
| Micka — Model Manager | Mengelola kelas `Character`, `CharacterType`, dan `CharacterManager`, memastikan Model tidak bergantung pada JavaFX atau Swing, serta membuat `ModelCheck` dengan minimal 6 pemeriksaan. |
| Bintang — View Manager | Membuat tampilan `CharacterView.fxml` menggunakan Scene Builder, mengatur komponen antarmuka, serta memastikan `fx:id` dan action sesuai dengan CONTRACT. |
| Ravita — Controller Manager | Mengatur `pom.xml`, membuat `CharacterManagerApp.java` dan `CharacterController.java`, menghubungkan View dengan Model, serta mengatur proses penyimpanan, reset, dan pembaruan daftar. |

## Analisis Individu

Tautan Google Docs analisis individu setiap anggota:

- **Micka:** [Masukkan tautan Google Docs]
- **Bintang:** [Masukkan tautan Google Docs]
- **Ravita:** [Masukkan tautan Google Docs]

Setiap anggota membuat analisis individu sesuai ketentuan tugas AP22 dengan panjang minimal 500 kata.

---

**Repository GitHub:** https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-

**Versi Proyek:** v0.7
