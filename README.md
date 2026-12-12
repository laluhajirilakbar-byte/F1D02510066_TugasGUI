# 🍽️ Aplikasi Kasir Kantin Kampus (Java Swing GUI)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-007396?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Selesai-27AE60?style=for-the-badge)

Aplikasi desktop kasir sederhana berbasis **Java Swing** yang dirancang untuk mensimulasikan proses pemesanan makanan, pencetakan struk otomatis, pengelolaan riwayat transaksi, hingga perhitungan total omzet di kantin kampus. Proyek ini dibuat sebagai tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

---

## 📋 Daftar Isi
- [Identitas Mahasiswa](#-identitas-mahasiswa)
- [Screenshot Aplikasi](#-screenshot-aplikasi)
- [5 Komponen Utama GUI (Class / Interface)](#-5-komponen-utama-gui-class--interface)
- [Fitur Utama](#-fitur-utama)
- [Daftar Menu & Perhitungan Harga](#-daftar-menu--perhitungan-harga)
- [Komponen Pendukung Lainnya](#-komponen-pendukung-lainnya)
- [Struktur Method & Logika Program](#-struktur-method--logika-program)
- [Cara Menjalankan Program](#-cara-menjalankan-program)
- [Panduan Penggunaan](#-panduan-penggunaan)

---

## 👤 Identitas Mahasiswa
| Informasi | Keterangan |
| :--- | :--- |
| **Nama** | Lalu Hajiril Akbar |
| **NIM** | `F1D02510066` |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (PBO) |
| **Repository** | [F1D02510066_TugasGUI](https://github.com/laluhajirilakbar-byte/F1D02510066_TugasGUI) |

---
## 🖼️ Screenshot Aplikasi

### 1. Tampilan Awal Aplikasi (Form Input Pesanan)
![Tampilan Awal Aplikasi](Screenshot1.png)

### 2. Tampilan Setelah Pesanan Diproses (Struk & Riwayat Transaksi)
![Tampilan Hasil Transaksi](Screenshot2.png)
---

## 🧩 5 Komponen Utama GUI (Class / Interface)

Berikut adalah 5 komponen utama (beserta jenis *class* atau *interface*-nya) yang menjadi fondasi dalam aplikasi `KasirKantinGUI`:

1. **`JFrame` (`Class` — `javax.swing.JFrame`)**
   Berfungsi sebagai *top-level container* (jendela utama) aplikasi. Kelas `KasirKantinGUI` mewarisi (`extends`) `JFrame` untuk mengatur judul jendela, ukuran (`790 × 560`), posisi di tengah layar, warna latar belakang, serta menampung seluruh komponen GUI di dalamnya.
2. **`ActionListener` (`Interface` — `java.awt.event.ActionListener`)**
   Berfungsi sebagai penghubung interaksi pengguna (*event handling*). Kelas `KasirKantinGUI` mengimplementasikan (`implements`) *interface* ini melalui *method* `actionPerformed(ActionEvent e)` untuk merespons klik pada tombol (**Pesan**, **Reset**, **Hapus**, **Keluar**) serta item pada menu bar.
3. **`JTable` & `DefaultTableModel` (`Class` — `javax.swing.JTable`)**
   Berfungsi untuk menampilkan data riwayat transaksi secara terstruktur dalam bentuk baris dan kolom (*Pembeli, Menu, Qty, Tipe, Total*). `DefaultTableModel` digunakan untuk menambah baris pesanan baru dan menghapus baris yang dipilih secara dinamis.
4. **`JButton` (`Class` — `javax.swing.JButton`)**
   Berfungsi sebagai tombol aksi utama bagi kasir untuk menjalankan perintah **Pesan**, **Reset**, **Hapus Baris Terpilih**, dan **Keluar** yang masing-masing terhubung dengan `ActionListener`.
5. **`JOptionPane` (`Class` — `javax.swing.JOptionPane`)**
   Berfungsi untuk menampilkan jendela dialog interaktif, seperti peringatan validasi input kosong (`WARNING_MESSAGE`), notifikasi transaksi berhasil (`INFORMATION_MESSAGE`), info program, serta konfirmasi keluar aplikasi (`YES_NO_OPTION`).

---

## ✨ Fitur Utama
1. **Form Input Pesanan Lengkap**
   Mendukung pengisian nama pembeli, PIN kasir (terenkripsi dengan masking karakter), tipe pesanan (*Makan Sini* atau *Bungkus*), pilihan menu utama, jumlah porsi (`1`–`20`), menu tambahan (*topping*), level pedas (`0`–`5`), serta catatan khusus pembeli.
2. **Validasi Input Otomatis**
   Mencegah transaksi kosong dengan menampilkan dialog peringatan (`JOptionPane`) apabila **Nama Pembeli** atau **PIN Kasir** belum diisi.
3. **Cetak Struk Instan**
   Menampilkan rincian transaksi terakhir secara rapi menggunakan font `Monospaced` pada area struk yang bersifat *read-only*.
4. **Tabel Riwayat Pesanan & Hapus Transaksi**
   Setiap pesanan yang diproses otomatis masuk ke dalam tabel riwayat (`JTable`). Kasir juga dapat memilih baris tertentu untuk dihapus jika terjadi kesalahan input.
5. **Kalkulasi Total Omzet Real-Time**
   Label **Total Omzet** di pojok kanan bawah akan otomatis bertambah saat pesanan baru masuk dan berkurang saat ada baris riwayat yang dihapus.
6. **Menu Bar & Konfirmasi Keluar**
   Dilengkapi menu navigasi **File** (*Reset Form*, *Keluar*) dan **Info** (*Tentang Program*), serta dialog konfirmasi `YES/NO` sebelum menutup aplikasi.

---

## 🍜 Daftar Menu & Perhitungan Harga

| Kategori | Nama Item | Harga |
| :--- | :--- | :---: |
| **Menu Utama** | Nasi Goreng | Rp 15.000 |
| **Menu Utama** | Mie Ayam | Rp 12.000 |
| **Menu Utama** | Ayam Geprek | Rp 16.000 |
| **Menu Utama** | Bakso | Rp 13.000 |
| **Tambahan** | Es Teh | Rp 4.000 |
| **Tambahan** | Kerupuk | Rp 2.000 |
| **Tambahan** | Telur Dadar | Rp 5.000 |

**Rumus Perhitungan Total Bayar:**
```text
Total Bayar = (Harga Menu Utama × Jumlah Porsi) + Total Harga Tambahan
```

---

## 🛠️ Komponen Pendukung Lainnya

| Komponen | Fungsi dalam Aplikasi |
| :--- | :--- |
| `JPanel` | Panel header aplikasi di bagian atas jendela. |
| `JMenuBar`, `JMenu`, `JMenuItem` | Navigasi bar atas (*File* → Reset Form, Keluar; *Info* → Tentang Program). |
| `JTextField` & `JPasswordField` | Input teks untuk nama pembeli dan input tertutup untuk PIN kasir. |
| `JRadioButton` & `ButtonGroup` | Pilihan tunggal tipe pesanan (*Makan Sini* sebagai default, atau *Bungkus*). |
| `JComboBox` | Dropdown untuk memilih 4 menu utama beserta harganya. |
| `JSpinner` | Pengatur jumlah porsi dengan batas minimum `1` dan maksimum `20`. |
| `JCheckBox` | Pilihan ganda untuk menu tambahan (Es Teh, Kerupuk, Telur Dadar). |
| `JSlider` | Pengatur level kepedasan dari skala `0` sampai `5` (default `1`) lengkap dengan angka dan tick. |
| `JTextArea` & `JScrollPane` | Input catatan pembeli (dengan *line wrap*) dan tampilan struk pesanan terakhir. |

---

## ⚙️ Struktur Method & Logika Program

Seluruh logika berada di dalam kelas `KasirKantinGUI` yang mewarisi `JFrame` dan mengimplementasikan `ActionListener`:

* `KasirKantinGUI()` — Constructor yang mengatur properti jendela, palet warna antarmuka, layout komponen, dan elemen tabel.
* `tampilkan()` — Mendaftarkan `ActionListener` ke seluruh tombol serta menu bar, lalu menampilkan jendela aplikasi.
* `actionPerformed(ActionEvent e)` — Pusat penanganan *event* yang mengarahkan aksi tombol/menu ke method terkait.
* `prosesPesanan()` — Memvalidasi input, menghitung total bayar, mencetak struk, menambahkan data ke `JTable`, dan memperbarui omzet.
* `resetForm()` — Mengembalikan seluruh kolom input ke nilai awal dan mengarahkan kursor kembali ke kolom *Nama Pembeli*.
* `hapusPesanan()` — Menghapus baris yang sedang dipilih pada `JTable` dan menghitung ulang total omzet.
* `hitungTotalOmzet()` — Menjumlahkan seluruh nilai pada kolom `Total (Rp)` di dalam tabel riwayat.
* `keluarAplikasi()` — Menampilkan dialog konfirmasi sebelum menghentikan program dengan `System.exit(0)`.

---

## 🚀 Cara Menjalankan Program

### Prasyarat
Pastikan **Java Development Kit (JDK)** sudah terinstal di perangkatmu. Cek dengan perintah:
```bash
java -version
```

### Langkah Menjalankan
1. **Clone repository ini:**
   ```bash
   git clone [https://github.com/laluhajirilakbar-byte/F1D02510066_TugasGUI.git](https://github.com/laluhajirilakbar-byte/F1D02510066_TugasGUI.git)
   ```
2. **Masuk ke direktori proyek:**
   ```bash
   cd F1D02510066_TugasGUI
   ```
3. **Compile file Java:**
   ```bash
   javac KasirKantinGUI.java
   ```
4. **Jalankan aplikasi:**
   ```bash
   java KasirKantinGUI
   ```

---

## 📖 Panduan Penggunaan
1. Masukkan **Nama Pembeli** dan **PIN Kasir**.
2. Pilih **Tipe Pesanan**, **Menu**, **Jumlah Porsi**, **Tambahan** (opsional), **Level Pedas**, dan **Catatan** (opsional).
3. Klik tombol **Pesan** (hijau) untuk memproses transaksi. Struk akan muncul di kanan atas dan data masuk ke tabel riwayat.
4. Klik tombol **Reset** (oranye) atau menu *File → Reset Form* untuk membersihkan form bagi pembeli berikutnya.
5. Jika ingin membatalkan transaksi tertentu, klik barisnya di tabel **Riwayat Pesanan** lalu tekan **Hapus Baris Terpilih**.
6. Klik **Keluar** (merah) atau *File → Keluar* untuk menutup aplikasi.

