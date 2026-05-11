# Tugas Praktik 1 - Aplikasi Restoran Sederhana

**Nama Mahasiswa:** Husni Fatah  
**Mata Kuliah:** Pemrograman Berbasis Desktop  
**Program Studi:** Sistem Informasi

---

## Deskripsi Proyek

Proyek ini adalah aplikasi kasir berbasis _Command Line Interface_ (CLI) yang dibangun menggunakan Java. Aplikasi ini dirancang untuk mensimulasikan proses pemesanan di restoran, mulai dari menampilkan menu, mengolah input pesanan, hingga mencetak struk pembayaran dengan perhitungan pajak, biaya pelayanan, dan skema promo otomatis.

## Capaian Indikator Tugas

Aplikasi ini telah memenuhi tiga indikator utama sesuai instruksi tugas:

1. **Implementasi Tipe Data & Variabel:** Menggunakan `String` untuk nama menu, `double` untuk harga dan pajak, serta `int` untuk jumlah pesanan.
2. **Implementasi Array & String:** Mengelola database menu menggunakan _Array of Objects_ dan memproses input teks menggunakan metode _String_.
3. **Struktur Keputusan:** Menggunakan logika `if-else` untuk menghitung diskon 10% (belanja > 100rb) dan promo beli 1 gratis 1 (belanja > 50rb).

## Detail Implementasi

- **Tanpa Looping:** Sesuai instruksi, program diproses secara prosedural tanpa struktur pengulangan.
- **Statis Input:** Program menerima maksimal 4 menu pesanan per transaksi.
- **Biaya Tambahan:**
  - Pajak: 10% dari total harga menu.
  - Pelayanan: Rp 20.000,- (Fixed).

## Struktur File

- `Menu.java`: Menyimpan atribut menu (Nama, Harga, Kategori).
- `Main.java`: Berisi logika utama, database menu, dan fungsi cetak struk.

## Cara Menjalankan (Environment: Kali Linux)

1. Buka terminal di folder proyek.
2. Kompilasi kode:
   ```bash
   javac Menu.java Main.java
   ```
