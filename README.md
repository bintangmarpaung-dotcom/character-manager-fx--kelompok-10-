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

- Java JDK 21
- JavaFX 21
- FXML
- Maven
- Scene Builder
- Visual Studio Code
- Git dan GitHub

## Cara Menjalankan Aplikasi

Pastikan Java JDK 21 dan Maven sudah terpasang pada komputer.

Clone repository:

```bash
git clone https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-.git
```

Masuk ke folder proyek:

```bash
cd character-manager-fx--kelompok-10-

cd CharacterManagerFX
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
├── CharacterManagerFX/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── com/unpri/charactermanager/
│       │   │       ├── CharacterManagerApp.java
│       │   │       ├── model/
│       │   │       │   ├── Character.java
│       │   │       │   ├── CharacterType.java
│       │   │       │   └── CharacterManager.java
│       │   │       └── view/
│       │   │           └── CharacterController.java
│       │   └── resources/
│       │       └── com/unpri/charactermanager/view/
│       │           └── CharacterView.fxml
│       └── test/
│           └── java/
│               └── com/unpri/charactermanager/model/
│                   └── ModelCheck.java
│
├── README.md
├── CONTRACT.md
└── .gitignore
```

## Alur MVC (Tombol Simpan)

Alur kerja aplikasi ketika pengguna menekan tombol Simpan:

1. **View:** Pengguna memasukkan data karakter dan menekan tombol Simpan.
2. **Controller:** `CharacterController.handleSave()` menerima input dari View.
3. **Model:** Controller memanggil `CharacterManager.addCharacter()` untuk menambahkan karakter.
4. **Controller:** Controller memanggil `refreshList()` untuk memperbarui tampilan.
5. **View:** Daftar karakter, jumlah karakter, dan rata-rata level diperbarui.

Tabel `fx:id` sesuai CONTRACT.md:

| fx:id | Fungsi |
|---|---|
| `nameField` | Input nama karakter |
| `typeCombo` | Memilih tipe karakter |
| `levelSpinner` | Mengatur level karakter |
| `messageLabel` | Menampilkan pesan |
| `cardsBox` | Menampilkan daftar karakter |
| `countLabel` | Menampilkan jumlah karakter |
| `avgLevelLabel` | Menampilkan rata-rata level |
| `statusLabel` | Menampilkan status aplikasi |

## Implementasi View / FXML

Bagian View pada Character Manager v0.7 dibuat menggunakan JavaFX dan FXML dengan bantuan Scene Builder. FXML digunakan untuk menyusun tampilan aplikasi, sedangkan `fx:controller` menghubungkan tampilan dengan kelas Controller.

Komponen antarmuka yang digunakan meliputi:

- **TextField:** menerima input nama karakter.
- **ComboBox:** menyediakan pilihan tipe karakter.
- **Spinner:** mengatur level karakter.
- **Button:** menjalankan aksi penyimpanan dan reset.
- **Label:** menampilkan pesan, status aplikasi, jumlah karakter, dan rata-rata level.
- **Container daftar karakter:** menampilkan karakter yang telah berhasil ditambahkan.

Setiap komponen yang membutuhkan akses dari Controller diberikan `fx:id` sesuai dengan kesepakatan pada CONTRACT.md. Event pada tombol dihubungkan melalui atribut `onAction` agar interaksi pengguna dapat diproses oleh Controller.

File FXML disimpan pada:

`CharacterManagerFX/src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml`

Implementasi View bertanggung jawab terhadap penyusunan dan penyajian antarmuka, sedangkan proses validasi dan pengolahan data dilakukan melalui Controller dan Model.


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

### Fitur Tambahan Kelompok: Character Card

Aplikasi memiliki fitur Character Card untuk menampilkan informasi setiap karakter dalam bentuk kartu. Informasi yang ditampilkan meliputi nama, role, level, HP, ATK, dan Mana.

Fitur ini diimplementasikan pada method `createCard()` di CharacterController.java. Method `refreshList()` memperbarui tampilan kartu secara otomatis setelah karakter berhasil ditambahkan.

### Kompromi Sementara

Pada sprint ini, pengaturan style masih ditulis langsung di kode Java atau FXML. Selain itu, Controller masih memanggil `CharacterManager` secara langsung untuk mengelola data karakter. Kedua hal tersebut merupakan kompromi sementara dalam pengembangan aplikasi v0.7. Pendekatan ini digunakan agar integrasi Model, View, dan Controller dapat berjalan sesuai kebutuhan proyek.

## Screenshot Aplikasi

### 1. Tampilan Aplikasi Kosong
![Aplikasi Kosong](docs/01-kosong.png)

### 2. Tampilan Setelah Karakter Ditambahkan
![Aplikasi dengan Data Karakter](docs/02-data.png)

### 3. Tampilan Pesan Kesalahan
![Validasi Kesalahan](docs/03-error.png)

### 4. Desain FXML di Scene Builder
![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih

Model tidak bergantung pada JavaFX maupun Java Swing.

Pemeriksaan dilakukan menggunakan perintah PowerShell:

Select-String -Path "CharacterManagerFX\src\main\java\com\unpri\charactermanager\model\*.java" -Pattern "import\s+(javafx|javax\.swing)\."

**Hasil:** Tidak ditemukan import JavaFX maupun Java Swing pada ketiga file Model.

## Bukti Pengujian Model

Pengujian dilakukan menggunakan `ModelCheck.java` dengan hasil:

- 15 pemeriksaan berhasil (LULUS).
- Tidak ditemukan kegagalan pengujian.



## Model API

Model terdiri dari tiga kelas utama:

**1. Character.java**
- `Character(String name, CharacterType type, int level)` — membuat karakter baru.
- `getName()` — mengambil nama karakter.
- `getType()` — mengambil tipe karakter.
- `getLevel()` — mengambil level karakter.
- `getHp()` — mengambil HP karakter.
- `getAtk()` — mengambil attack karakter.
- `getMana()` — mengambil mana karakter.
- `isAlive()` — memeriksa status hidup karakter.

**2. CharacterType.java**

Menyediakan empat tipe karakter:
- WARRIOR
- MAGE
- ARCHER
- ROGUE

**3. CharacterManager.java**

| Method | Fungsi |
|---|---|
| `addCharacter(Character)` | Menambahkan karakter, mengembalikan false jika nama duplikat. |
| `isNameTaken(String)` | Memeriksa apakah nama sudah digunakan. |
| `getAllCharacters()` | Mengembalikan salinan daftar karakter. |
| `getTotalCharacters()` | Menghitung jumlah karakter. |
| `getAverageLevel()` | Menghitung rata-rata level, mengembalikan 0 jika daftar kosong. |

### Perbandingan Model v0.6 dan v0.7

Pada Character Manager v0.6, Model terdiri dari class `Character`, enum `CharacterType`, dan `CharacterManager`. Pada migrasi ke v0.7, ketiga komponen tersebut tetap dipertahankan dengan penyesuaian API agar sesuai dengan kebutuhan integrasi JavaFX dan kontrak tim.

| Komponen | v0.6 | v0.7 |
|---|---|---|
| `Character` | Menyimpan data karakter dan menerapkan validasi nama, tipe, level, serta aturan khusus MAGE | Struktur data dan aturan validasi utama dipertahankan |
| `CharacterType` | Berisi WARRIOR, MAGE, ARCHER, dan ROGUE | Tetap menggunakan empat tipe tersebut |
| Package `CharacterManager` | `com.unpri.charactermanager.service` | `com.unpri.charactermanager.model` |
| `addCharacter()` | Menggunakan return type `void` dan menolak duplikasi dengan exception | Menggunakan return type `boolean`; mengembalikan `false` jika nama sudah digunakan |
| `getAllCharacters()` | Mengembalikan salinan daftar karakter menggunakan `new ArrayList<>(characters)` | Tetap mengembalikan salinan daftar karakter |
| `getTotalCharacters()` | Belum tersedia | Ditambahkan untuk mendapatkan jumlah karakter |
| Perhitungan rata-rata level | Menggunakan nama `calculateAverageLevel()` | Menggunakan nama `getAverageLevel()` sesuai kontrak |
| `ModelCheck` | Belum menjadi pemeriksaan Model khusus v0.7 | Ditambahkan dengan 15 pemeriksaan untuk menguji validasi dan fungsi Model |

### Hasil Perbandingan Kode Model (`diff -r`)

Berdasarkan perbandingan folder Model v0.6 dan v0.7, file `Character.java` dan `CharacterType.java` tidak menunjukkan perbedaan. File `CharacterManager.java` muncul sebagai file baru pada package Model v0.7 karena pada versi v0.6 kelas tersebut berada di package `service`. Perbandingan `CharacterManager.java` menunjukkan penyesuaian package dan API sesuai CONTRACT v0.7.

### Bukti Perubahan Model v0.6 ke v0.7

| Bagian | Model v0.6 | Model v0.7 |
|---|---|---|
| Package CharacterManager | `com.unpri.charactermanager.service` | `com.unpri.charactermanager.model` |
| addCharacter() | `void`, duplikat menyebabkan exception | `boolean`, mengembalikan `false` jika duplikat |
| Rata-rata level | `calculateAverageLevel()` | `getAverageLevel()` |
| Jumlah karakter | Belum tersedia | `getTotalCharacters()` |
| Pengujian Model | Belum menggunakan ModelCheck | ModelCheck dengan 15 pemeriksaan |

**Kesimpulan:**

Migrasi dari v0.6 ke v0.7 mempertahankan aturan bisnis utama pada Model. Penyesuaian dilakukan terutama pada API `CharacterManager`, yaitu perubahan return type `addCharacter()`, penambahan `getTotalCharacters()`, dan penyesuaian nama method rata-rata level menjadi `getAverageLevel()`. Selain itu, `CharacterManager` ditempatkan dalam package `model` agar struktur proyek mengikuti arsitektur MVC yang disepakati.

Model juga diuji menggunakan `ModelCheck` yang menghasilkan 15 pemeriksaan lulus. Seluruh class Model tidak menggunakan import JavaFX maupun Swing sehingga tidak bergantung pada toolkit tampilan.

## Tabel Pengujian

Pengujian dilakukan untuk memastikan aplikasi berjalan sesuai dengan perilaku Character Manager v0.6 dan ketentuan pengembangan v0.7.

| No. | Input / Skenario | Hasil yang Diharapkan | Hasil Nyata | Lapisan yang Menangkap |
|---|---|---|---|---|
| 1 | Nama kosong | Pesan "Nama wajib diisi" | Pesan "Nama tidak boleh kosong" | Model (validasi), Controller (menangkap exception dan menampilkan pesan) |
| 2 | Level 0 | Pesan level tidak valid | Level 0 tidak bisa diterima oleh aplikasi | Model (validasi), Controller (menangkap exception dan menampilkan pesan) |
| 3 | Level di atas 99 | Pesan level tidak valid | Level 100 tidak bisa diterima oleh aplikasi | Model (validasi), Controller (menangkap exception dan menampilkan pesan) |
| 4 | Level berupa huruf | Pesan kesalahan tampil dan aplikasi tidak crash | Muncul pesan "Level harus berupa angka" | Controller (validasi input dan penanganan kesalahan) |
| 5 | Nama karakter valid | Karakter berhasil ditambahkan | Muncul pesan "Karakter Zilong berhasil disimpan" | Controller (memproses penyimpanan), Model (mengelola data karakter) |
| 6 | Nama karakter duplikat | Pesan kesalahan duplikasi tampil | Muncul pesan "Nama karakter sudah digunakan." | Model (memeriksa nama duplikat), Controller (menangani hasil dan menampilkan pesan) |
| 7 | Karakter dengan tipe WARRIOR | Karakter ditambahkan dengan tipe yang sesuai | Karakter Ragnar berhasil disimpan | Controller (memproses penyimpanan), Model (mengelola data karakter) |
| 8 | Tombol Reset | Input dan pesan kembali kosong tanpa menyimpan data | Kolom nama kosong, pilihan tipe kembali ke awal, dan level kembali ke nilai awal | Controller (mengatur proses reset), View (menampilkan perubahan form) |
| 9 | Rata-rata level | Nilai rata-rata diperbarui sesuai data karakter | Aplikasi menampilkan jumlah 7 karakter dengan rata-rata level 21,1. | Model (menghitung rata-rata level), Controller (mengambil data statistik), View (menampilkan hasil). |
| 10 | Daftar karakter kosong | Rata-rata level bernilai 0 | ModelCheck berhasil menguji bahwa rata-rata level pada daftar kosong adalah 0. | Model (CharacterManager menghitung rata-rata level). |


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

**Pull Request yang sudah di-merge:**

**Merge Strategy:**
Merge commit.

### Pull Request dan Kolaborasi Git

Seluruh Pull Request anggota Kelompok 10 telah berhasil di-merge ke branch `main`.

| Anggota | Pull Request | Status |
|---|---|---|
| Micka (Model Manager) | [PR #1 – Model Implementation](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/1) | Merged |
| Micka (Model Manager) | [PR #2 – ModelCheck Validation](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/2) | Merged |
| Micka (Model Manager) | [PR #8 – Model Skeleton Documentation](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/8) | Merged |
| Bintang (View Manager) | [PR #3 – Character View FXML](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/3) | Merged |
| Bintang (View Manager) | [PR #4 – View Layout](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/4) | Merged |
| Bintang (View Manager) | [PR #7 – View Integration](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/7) | Merged |
| Ravita (Controller Manager) | [PR #5 – Character Management Controller](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/5) | Merged |
| Ravita (Controller Manager) | [PR #6 – Controller Entry Point](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/6) | Merged |

**Release:** Tag Git `v0.7` telah dibuat dan berhasil dikirim ke repository GitHub.

## Pembagian Kerja

| Anggota | Tanggung Jawab |
|---|---|
| Micka — Model Manager | Mengelola kelas `Character`, `CharacterType`, dan `CharacterManager`. Memastikan aturan bisnis Model tetap terjaga, menyesuaikan API dengan kebutuhan v0.7, memastikan Model tidak bergantung pada JavaFX maupun Java Swing, serta membuat dan menjalankan `ModelCheck.java` dengan 15 pemeriksaan yang berhasil. |
| Bintang — View Manager | Membuat tampilan `CharacterView.fxml` menggunakan Scene Builder, mengatur komponen antarmuka, serta memastikan `fx:id` dan action sesuai dengan CONTRACT. |
| Ravita — Controller Manager | Mengatur `pom.xml`, membuat `CharacterManagerApp.java` dan `CharacterController.java`, menghubungkan View dengan Model, serta mengatur proses penyimpanan, reset, dan pembaruan daftar. |

## Analisis Individu

Tautan Google Docs analisis individu setiap anggota:

- **Micka:** [https://docs.google.com/document/d/1bdekSnkt0Bz_mgCVDd5YtrFAaHnEHIp9Nh7-fqIeVIg/edit?usp=sharing]
- **Bintang:** [https://docs.google.com/document/d/1r2RzDEduqWtVqxTH_6bDtRJcTSjoeVsdp2cp8VsGhTg/edit?usp=sharing]
- **Ravita:** [https://docs.google.com/document/d/1nsN_Q9jkoS1XZoFBjaVgtoy2Kvcvms6YxmAcb0Zjvsw/edit?usp=sharing]

Setiap anggota membuat analisis individu sesuai ketentuan tugas AP22 dengan panjang minimal 500 kata.

---

**Link Slide Presentasi** https://docs.google.com/presentation/d/1zvALQWgeJNI5P-9tcPh5WHQMsy_oX03T/edit?usp=sharing&ouid=107640005673538678991&rtpof=true&sd=true

**Repository GitHub:** https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-

**Versi Proyek:** v0.7
