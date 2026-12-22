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
