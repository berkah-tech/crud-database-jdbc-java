# Aplikasi CRUD Data Barang JDBC

Aplikasi konsol **Java** untuk mengelola data barang pada basis data **MySQL** (`dbbarang`) menggunakan koneksi **JDBC**.

## Fitur Utama
1. Lihat Semua Data Barang (`SELECT`)
2. Detail Data Barang berdasarkan ID
3. Cari Data Barang berdasarkan kata kunci nama
4. Tambah Data Barang (`INSERT`)
5. Update Data Barang (`UPDATE`)
6. Hapus Data Barang (*soft delete* `isActive = '0'`)

## Prasyarat & Cara Menjalankan
1. Aktifkan MySQL (misal lewat XAMPP) dan buat database `dbbarang` dengan tabel `tb_barang`.
2. Pastikan driver `mysql-connector-j` ada pada classpath, lalu kompilasi dan jalankan `App.java`.

**Pembuat**: Berkah Ihsanul Fatahillah (NIM 202515016 — D4 TRPL, Politeknik Kelapa Sawit Citra Widya Edukasi)
