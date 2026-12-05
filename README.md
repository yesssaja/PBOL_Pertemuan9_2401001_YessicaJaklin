# PBOL_Pertemuan9_251402001_YessicaJaklin

Aplikasi desktop **Galeri Hewan** berbasis Java Swing (`JFrame`) untuk tugas individu **Praktikum Pemrograman Berorientasi Objek Lanjutan (PBOL) Pertemuan 9** dengan topik *Menus, Mouse Events & Project Preparation*.


**Nama :**  Yessica Jaklin

**NIM :** 251402001

**Sesi :** A1

## Deskripsi Aplikasi

**Galeri Hewan** menampilkan tiga kartu hewan (**Anjing**, **Kucing**, dan **Ubur-ubur**) beserta suara masing-masing. Pengguna dapat berinteraksi dengan aplikasi melalui **menu bar**, **aksi mouse** (hover dan klik pada gambar hewan), **tombol sapa**, serta **dialog konfirmasi keluar**.

Topik Java Swing yang diterapkan pada proyek ini meliputi:
- `JMenuBar`, `JMenu`, dan `JMenuItem`
- `MouseListener` / `MouseAdapter`
- `WindowListener` / `WindowAdapter`
- `JOptionPane`

## Fitur Utama

### 1. Pengaturan Frame
- Class utama mewarisi (`extends`) `JFrame`.
- Judul jendela `"Galeri Hewan"` dengan ukuran `750 × 480` piksel dan posisi muncul di tengah layar.
- Menggunakan `BorderLayout` dengan jarak antarkomponen serta Look and Feel bawaan sistem operasi.

### 2. Menu Bar dan Menu Item
- **Menu `File`**:
  - **Sapa Semua Hewan**: menampilkan dialog berisi pesan `"Semua hewan senang disapa olehmu!"`.
  - Garis pemisah (*separator*).
  - **Keluar**: memanggil dialog konfirmasi keluar yang sama dengan tombol `X` pada jendela.
- **Menu `Bantuan`**:
  - **Cara Interaksi**: menampilkan dialog berjudul `"Petunjuk"` berisi tiga poin panduan penggunaan aplikasi (hover gambar, klik gambar, dan klik tombol `"Sapa Mereka!"`).

### 3. Kartu Hewan
- Panel tengah menggunakan `GridLayout` 1 baris × 3 kolom, berlatar belakang putih, dengan jarak (*padding*) di setiap sisi.
- Seluruh kartu dibuat melalui satu method yang dipanggil berulang dengan parameter berbeda.
- Setiap gambar diubah ukurannya (*resize*, bukan dipotong) menjadi `190 × 190` piksel dengan label suara berhuruf tebal di bawahnya.
- Jika file gambar tidak ditemukan, aplikasi tetap berjalan tanpa error dan menampilkan teks pengganti `[nama file tidak ditemukan]` berlatar abu-abu.
  
### 4. Mouse Event pada Gambar Hewan
Kursor berubah menjadi bentuk tangan saat diarahkan ke gambar hewan.

| Event | Kondisi | Perilaku |
| :--- | :--- | :--- |
| `mouseEntered` | Kursor masuk ke area gambar | Gambar diberi border biru, teks suara berubah biru, dan ditambah tanda seru (misal `"Guk Guk!"`). |
| `mouseExited` | Kursor keluar dari area gambar | Border, warna teks, dan teks suara kembali seperti semula (tanda seru dihapus). |
| `mouseClicked` | Gambar diklik | Muncul dialog berjudul `"Sapa <nama hewan>"` dengan pesan `"<nama hewan> berkata: \"<sapaan>\""` (sapaan berbeda untuk setiap hewan). |

### 5. Tombol Sapa dan Konfirmasi Keluar
- Tombol **`Sapa Mereka!`** di bagian bawah (selebar jendela, huruf tebal, kursor tangan) menampilkan dialog berjudul `"Sapaan Terkirim"` berisi sapaan keempat baris untuk seluruh hewan.
- Menutup jendela melalui tombol **`X`** atau menu **`Keluar`** memanggil satu method bersama (`WindowListener` / `WindowAdapter`) yang menampilkan dialog konfirmasi Ya/Tidak berjudul `"Konfirmasi Keluar"` dengan pesan `"Kamu yakin gamau sapa mereka :("`.
  - Memilih **Ya** akan menutup aplikasi.
  - Memilih **Tidak** akan membiarkan jendela tetap terbuka.
