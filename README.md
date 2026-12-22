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

Model tidak bergantung pada JavaFX maupun Java Swing.

Pemeriksaan dilakukan menggunakan perintah PowerShell:

```powershell
Select-String -Path "src\main\java\com\unpri\charactermanager\model\*.java" -Pattern "import\s+(javafx|javax\.swing)\."
```

**Hasil:** Tidak ditemukan import JavaFX maupun Java Swing pada ketiga file Model.

## Bukti Pengujian Model

Pengujian dilakukan menggunakan `ModelCheck.java` dengan hasil:

- 15 pemeriksaan berhasil (LULUS).
- Tidak ditemukan kegagalan pengujian.

Bukti screenshot: `CharacterManagerFX/Bukti-ModelCheck.png`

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

## Perbandingan Model v0.6 dan v0.7

Pada migrasi dari v0.6 ke v0.7, aturan validasi dan perhitungan karakter tetap dipertahankan.

Perubahan dilakukan pada API `CharacterManager` untuk menyesuaikan kebutuhan arsitektur MVC versi 0.7:

- `addCharacter()` berubah dari `void` menjadi `boolean`.
- Penambahan karakter dengan nama duplikat mengembalikan `false`.
- `calculateAverageLevel()` disesuaikan menjadi `getAverageLevel()`.
- Ditambahkan `getTotalCharacters()`.
- `CharacterManager` ditempatkan pada package `model`.

Perubahan tersebut bertujuan menyesuaikan API Model dengan kebutuhan integrasi Controller tanpa mengubah aturan utama validasi karakter dan perhitungan level.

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

**Merge Strategy:**
Merge commit.

**Pull Request yang sudah di-merge:**

1. [PR #1 — Model Implementation](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/1)
   [PR #2 — Model Boundary and Duplicate Validation](https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-/pull/2)

2. PR Model Manager — menunggu review dan approval.

3. PR View Manager — menunggu pengajuan.

4. PR Controller Manager — menunggu pengajuan.

## Pembagian Kerja

| Anggota | Tanggung Jawab |
|---|---|
| Micka — Model Manager | Mengelola kelas `Character`, `CharacterType`, dan `CharacterManager`. Memastikan aturan bisnis Model tetap terjaga, menyesuaikan API dengan kebutuhan v0.7, memastikan Model tidak bergantung pada JavaFX maupun Java Swing, serta membuat dan menjalankan `ModelCheck.java` dengan 15 pemeriksaan yang berhasil. |
| Bintang — View Manager | Membuat tampilan `CharacterView.fxml` menggunakan Scene Builder, mengatur komponen antarmuka, serta memastikan `fx:id` dan action sesuai dengan CONTRACT. |
| Ravita — Controller Manager | Mengatur `pom.xml`, membuat `CharacterManagerApp.java` dan `CharacterController.java`, menghubungkan View dengan Model, serta mengatur proses penyimpanan, reset, dan pembaruan daftar. |

## Analisis Individu

Tautan Google Docs analisis individu setiap anggota:

- **Micka:** [https://docs.google.com/document/d/1bdekSnkt0Bz_mgCVDd5YtrFAaHnEHIp9Nh7-fqIeVIg/edit?usp=sharing]
- **Bintang:** [Masukkan tautan Google Docs]
- **Ravita:** [Masukkan tautan Google Docs]

Setiap anggota membuat analisis individu sesuai ketentuan tugas AP22 dengan panjang minimal 500 kata.

---

**Repository GitHub:** https://github.com/bintangmarpaung-dotcom/character-manager-fx--kelompok-10-

**Versi Proyek:** v0.7

# Java Visual Character Manager — TP19
## Sprint #8: Event Handling (JavaFX)

### 1. Informasi Proyek

| Keterangan | Detail |
|---|---|
| Nama Proyek | Character Manager FX |
| Jenis Tugas | Individu |
| Repository | Repository Kelompok 10 |
| Versi Dasar | v0.7 |
| Versi Pengembangan | TP19 / v0.8 |
| Bahasa Pemrograman | Java |
| GUI Framework | JavaFX |
| Layout | FXML |
| Build Tool | Maven |
| JDK | Java 21 |
| JavaFX | JavaFX 21 |

### 2. Deskripsi TP19

TP19 merupakan pengembangan aplikasi Character Manager menggunakan JavaFX dengan fokus pada Event Handling.

Pengembangan ini menerapkan beberapa konsep event JavaFX, yaitu ActionEvent, MouseEvent, KeyEvent, ChangeListener, serta interaksi antara komponen antarmuka dan Model melalui Controller.

Pengembangan dilakukan dengan mempertahankan struktur MVC (Model-View-Controller) dari proyek sebelumnya.

### 3. Fitur yang Diimplementasikan

- **Name Counter:** Menampilkan jumlah karakter yang diketik pada kolom nama dalam format n/20 menggunakan ChangeListener.
- **Save Button State:** Tombol Simpan dinonaktifkan ketika kolom nama kosong dan aktif ketika nama diisi.
- **Clear Error While Typing:** Pesan kesalahan dibersihkan ketika pengguna mulai mengetik kembali.
- **Reset Form:** Mengosongkan form dan mengembalikan nilai awal.
- **Escape Key:** Tombol Escape digunakan untuk mereset form.
- **Card Hover:** Kartu karakter berubah tampilan ketika pointer diarahkan ke kartu.
- **Card Selection:** Klik pada kartu digunakan untuk memilih atau membatalkan pilihan karakter.
- **Double-Click Card:** Double-click pada kartu menyalin nama karakter ke kolom input dan memindahkan fokus ke kolom tersebut.
- **Delete Character:** Tombol Hapus hanya aktif ketika terdapat kartu yang dipilih.
- **Role Filter:** Menampilkan karakter berdasarkan tipe atau role menggunakan `findByType()`.
- **Display Counter:** Menampilkan jumlah karakter yang ditampilkan dibandingkan jumlah seluruh karakter.
- **Tooltip:** Menampilkan informasi karakter seperti nama, role, HP, ATK, dan Mana ketika pointer diarahkan ke kartu.

### 4. Bukti Implementasi

#### 4.1 Name Counter

![Name Counter](docs/tp19/01-name-counter.png)

Counter memperlihatkan jumlah karakter yang diketik pada kolom nama.

#### 4.2 Card Hover

![Card Hover](docs/tp19/02-card-hover.png)

Kartu karakter memberikan respons visual ketika pointer diarahkan ke atas kartu.

#### 4.3 Card Selected

![Card Selected](docs/tp19/03-card-selected.png)

Kartu yang dipilih memiliki tampilan berbeda dan informasi status pilihan ditampilkan pada aplikasi.

#### 4.4 Active Role Filter

![Active Filter](docs/tp19/04-active-filter.png)

Filter role menampilkan karakter sesuai tipe yang dipilih dan memperbarui jumlah karakter yang ditampilkan.

### 5. Struktur MVC

| Bagian | Tanggung Jawab |
|---|---|
| Model | Mengelola data karakter, pencarian berdasarkan tipe, dan penghapusan karakter. |
| View | Menampilkan antarmuka menggunakan JavaFX dan FXML. |
| Controller | Menangani event, menghubungkan View dengan Model, dan memperbarui tampilan. |

### 6. Peta Event Handler

| Komponen | Event / Listener | Handler / Implementasi | Fungsi |
|---|---|---|---|
| Save Button | ActionEvent | `handleSave()` | Menyimpan karakter baru. |
| Name Field | ActionEvent | `handleSave()` | Menjalankan proses simpan ketika Enter ditekan. |
| Reset Button | ActionEvent | `handleReset()` | Mengembalikan form ke kondisi awal. |
| Delete Button | ActionEvent | `handleDelete()` | Menghapus karakter yang dipilih. |
| Filter ComboBox | ActionEvent | `handleFilter()` | Memfilter karakter berdasarkan role. |
| Name Field | KeyEvent | `handleNameKey()` | Menangani tombol Escape untuk reset form. |
| Name Field | ChangeListener | `textProperty()` | Memperbarui name counter dan status tombol Save. |
| Character Card | MouseEvent | `setOnMouseEntered()` | Memberikan efek hover. |
| Character Card | MouseEvent | `setOnMouseExited()` | Mengembalikan tampilan kartu ketika pointer keluar. |
| Character Card | MouseEvent | `setOnMouseClicked()` | Memilih kartu atau menangani double-click. |
| Character Card | Tooltip | `Tooltip.install()` | Menampilkan informasi karakter ketika pointer diarahkan ke kartu. |

#### Penjelasan

Implementasi TP19 menggunakan beberapa mekanisme event handling JavaFX.

- `ActionEvent` digunakan untuk menangani tindakan tombol dan pemilihan filter.
- `KeyEvent` digunakan untuk mendeteksi tombol Escape pada kolom nama.
- `MouseEvent` digunakan untuk interaksi hover, pemilihan kartu, dan double-click.
- `ChangeListener` digunakan untuk memantau perubahan teks secara langsung pada kolom nama.
- `Tooltip` digunakan untuk memberikan informasi tambahan mengenai karakter.

### 7. Tabel Pengujian (Testing Matrix)

Pengujian dilakukan untuk memastikan seluruh interaksi JavaFX berjalan sesuai hasil yang diharapkan. Pengujian mencakup interaksi dasar AP26 dan dua perilaku tambahan yang dikembangkan secara mandiri.

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Konsep Event |
|---:|---|---|---|---|
| 1 | Membuka aplikasi dengan kolom nama kosong | Counter menunjukkan 0/20 dan tombol Simpan nonaktif. | LULUS — Counter 0/20 dan tombol Simpan nonaktif | ChangeListener |
| 2 | Mengetik nama karakter | Counter berubah sesuai jumlah karakter dan tombol Simpan aktif. | LULUS — Counter berubah menjadi 5/20 dan tombol Simpan aktif | ChangeListener |
| 3 | Mengetik kembali setelah muncul pesan kesalahan | Pesan kesalahan dibersihkan. | LULUS — Pesan kesalahan langsung dibersihkan ketika pengguna mengetik kembali | ChangeListener |
| 4 | Menyimpan karakter dengan tombol Simpan | Karakter baru ditambahkan ke daftar. | LULUS — Gandalf berhasil ditambahkan ke daftar, form kembali kosong, counter menjadi 0/20, dan tombol Simpan nonaktif | ActionEvent |
| 5 | Menekan Enter pada kolom nama | Proses penyimpanan dijalankan. | LULUS — Menekan Enter pada kolom nama berhasil menjalankan proses penyimpanan karakter Boromir | ActionEvent |
| 6 | Menekan tombol Reset | Form kembali ke kondisi awal. | LULUS — Form berhasil direset, nama kosong, counter 0/20, tipe kembali ke pilihan awal, level menjadi 1, dan tombol Simpan nonaktif | ActionEvent |
| 7 | Menekan tombol Escape pada kolom nama | Form direset dan event ditangani. | LULUS — Tombol Escape berhasil mereset form melalui KeyEvent dan mengembalikan seluruh nilai ke kondisi awal | KeyEvent |
| 8 | Mengarahkan pointer ke kartu karakter | Kartu menampilkan efek hover. | LULUS — Kartu Gandalf berubah warna ketika pointer diarahkan ke kartu melalui MouseEvent | MouseEvent |
| 9 | Menggerakkan pointer keluar dari kartu | Tampilan kartu kembali normal atau tetap selected jika dipilih. | LULUS — Kartu kembali ke warna normal setelah pointer keluar. Jika kartu dipilih, tampilan selected tetap dipertahankan | MouseEvent |
| 10 | Mengeklik kartu karakter | Kartu terpilih dan status pilihan diperbarui. | LULUS — Kartu Gandalf berubah menjadi selected, status menampilkan Dipilih: Gandalf, dan tombol Hapus aktif | MouseEvent |
| 11 | Mengeklik kembali kartu yang sudah dipilih | Pilihan kartu dibatalkan. | LULUS — Pilihan Gandalf berhasil dibatalkan, kartu kembali normal, status pilihan dihapus, dan tombol Hapus nonaktif | MouseEvent |
| 12 | Memastikan tombol Hapus saat tidak ada kartu terpilih | Tombol Hapus nonaktif. | LULUS — Tombol Hapus nonaktif ketika tidak ada kartu karakter yang dipilih | State / Controller |
| 13 | Memilih kartu lalu menekan Hapus | Karakter terpilih dihapus dari Model dan daftar diperbarui. | LULUS — Gandalf berhasil dihapus dari Model dan daftar kartu diperbarui. Status pilihan dibersihkan dan tombol Hapus kembali nonaktif | ActionEvent |
| 14 | Memilih salah satu role pada filter | Hanya karakter dengan role tersebut yang ditampilkan. | LULUS — Filter ARCHER hanya menampilkan karakter dengan role ARCHER dan header jumlah karakter diperbarui sesuai hasil filter | ActionEvent |
| 15 | Mengembalikan filter ke Semua Role | Seluruh karakter ditampilkan kembali. | LULUS — Filter berhasil dikembalikan ke Semua Role dan seluruh karakter ditampilkan kembali | ActionEvent |
| 16 | Melakukan double-click pada kartu karakter | Nama karakter disalin ke kolom nama dan fokus berpindah ke kolom tersebut. | LULUS — Double-click kartu Boromir menyalin nama ke kolom input, memindahkan fokus ke kolom nama, dan counter menunjukkan 7/20 | MouseEvent |
| 17 | Mengarahkan pointer ke kartu karakter | Tooltip menampilkan informasi nama, role, HP, ATK, dan Mana. | LULUS — Tooltip muncul ketika pointer diarahkan ke kartu dan menampilkan nama, role, HP, ATK, serta Mana karakter | Tooltip / MouseEvent |

**Catatan:** Kasus 16 dan 17 merupakan dua perilaku tambahan yang dikembangkan secara mandiri. Kolom hasil aktual diisi berdasarkan pengujian langsung, bukan berdasarkan perkiraan.

### 8. Regression Testing v0.7

Pengujian regresi dilakukan untuk memastikan fitur dasar versi v0.7 tetap berjalan setelah pengembangan TP19.

| No. | Fitur yang Diuji | Hasil Aktual | Status |
|---:|---|---|---|
| 1 | Menambahkan karakter baru | Karakter baru berhasil ditambahkan ke daftar karakter. | LULUS |
| 2 | Validasi nama karakter duplikat | Sistem berhasil menolak penambahan karakter dengan nama yang sudah digunakan. | LULUS |
| 3 | Menghitung rata-rata level | Aplikasi berhasil menampilkan rata-rata level karakter sesuai data yang tersedia. | LULUS |

**Kesimpulan:** Ketiga fitur dasar v0.7 yang diuji tetap berjalan dengan baik setelah pengembangan TP19.

### 9. Analisis TP19

Dokumen analisis TP19 (Part D) membahas model Event JavaFX, perbandingan registrasi handler, event capturing dan bubbling, ChangeListener, penerapan MVC, serta alur proses Save dan evaluasi implementasi.

**Link Google Docs:** https://docs.google.com/document/d/13nDgYlY5lvXknK21VkdCz4QIyOsO1eUR83UKIM0Jglk/edit?usp=sharing