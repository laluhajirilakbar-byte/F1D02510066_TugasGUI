# Aplikasi Kasir Kantin Kampus (Java Swing GUI)

Aplikasi desktop sederhana berbasis **Java Swing** untuk simulasi pencatatan pesanan dan perhitungan transaksi di kantin kampus. Proyek ini dibuat untuk memenuhi tugas mata kuliah Pemrograman Berorientasi Objek (PBO).

## Identitas Mahasiswa
* **Nama:** Lalu Hajiril Akbar
* **NIM:** F1D02510066
* **Mata Kuliah:** Pemrograman Berorientasi Objek (PBO)

## Fitur Utama
* **Input Data Pesanan:** Mencatat nama pembeli, PIN kasir, tipe pesanan (*Makan Sini* / *Bungkus*), pilihan menu, jumlah porsi (1–20), tambahan (*topping*), level pedas (0–5), serta catatan khusus.
* **Validasi Input:** Menampilkan peringatan (`JOptionPane`) apabila nama pembeli atau PIN kasir belum diisi.
* **Cetak Struk Otomatis:** Menampilkan rincian pesanan terakhir lengkap dengan total pembayaran secara otomatis pada area struk.
* **Riwayat Pesanan & Total Omzet:** Menyimpan setiap transaksi ke dalam tabel riwayat (`JTable`), menghitung total omzet secara otomatis, serta mendukung penghapusan baris transaksi yang dipilih.
* **Menu Bar & Navigasi:** Dilengkapi menu *File* (Reset Form, Keluar) dan *Info* (Tentang Program), serta konfirmasi sebelum keluar dari aplikasi.

## Daftar Menu & Harga
| Kategori | Item | Harga |
| :--- | :--- | :--- |
| **Menu Utama** | Nasi Goreng | Rp 15.000 |
| **Menu Utama** | Mie Ayam | Rp 12.000 |
| **Menu Utama** | Ayam Geprek | Rp 16.000 |
| **Menu Utama** | Bakso | Rp 13.000 |
| **Tambahan** | Es Teh | Rp 4.000 |
| **Tambahan** | Kerupuk | Rp 2.000 |
| **Tambahan** | Telur Dadar | Rp 5.000 |

## Komponen Java Swing yang Digunakan
* `JFrame` & `JPanel` (Container utama dan header)
* `JMenuBar`, `JMenu`, `JMenuItem` (Menu bar aplikasi)
* `JLabel`, `JTextField`, `JPasswordField`, `JTextArea` (Input & output teks)
* `JRadioButton` & `ButtonGroup` (Pilihan tipe pesanan)
* `JComboBox` (Dropdown daftar menu)
* `JSpinner` (Pengatur jumlah porsi)
* `JCheckBox` (Pilihan menu tambahan)
* `JSlider` (Pengatur level pedas 0–5)
* `JButton` & `ActionListener` (Aksi tombol Pesan, Reset, Hapus, Keluar)
* `JTable`, `DefaultTableModel`, `JScrollPane` (Tabel riwayat pesanan)
* `JOptionPane` (Dialog peringatan, informasi, dan konfirmasi)

## Cara Menjalankan Program
1. Pastikan **JDK (Java Development Kit)** sudah terinstal di perangkat.
2. Clone repository ini atau unduh file `KasirKantinGUI.java`:
   ```bash
   git clone [https://github.com/username/nama-repo.git](https://github.com/username/nama-repo.git)
   cd nama-repo