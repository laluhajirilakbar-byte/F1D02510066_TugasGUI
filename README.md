# 🍽️ Aplikasi Kasir Kantin Kampus (Java Swing GUI)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Java Swing](https://img.shields.io/badge/GUI-Java%20Swing-007396?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Selesai-27AE60?style=for-the-badge)

Aplikasi desktop kasir sederhana berbasis **Java Swing** yang dirancang untuk mensimulasikan proses pemesanan makanan, pencetakan struk otomatis, pengelolaan riwayat transaksi, hingga perhitungan total omzet di kantin kampus. Proyek ini dibuat sebagai tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

---

## 📋 Daftar Isi
- [Identitas Mahasiswa](#-identitas-mahasiswa)
- [Fitur Utama](#-fitur-utama)
- [Daftar Menu & Perhitungan Harga](#-daftar-menu--perhitungan-harga)
- [Komponen Java Swing yang Digunakan](#-komponen-java-swing-yang-digunakan)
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