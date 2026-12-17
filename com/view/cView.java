package com.view;

import java.util.Scanner;
import com.config.cConfig;

public class cView {
    // public agar bisa dipakai juga oleh App (satu Scanner untuk seluruh program)
    public static Scanner input = new Scanner(System.in);

    // 1. Lihat Semua Data
    public static void getAllData() {
        System.out.println("\n::: DATA BARANG :::");
        System.out.println(cConfig.getAllData());
    }

    // 2. Detail Data Barang (Berdasarkan ID)
    public static void detailData() {
        System.out.println("\n::: DETAIL DATA BARANG :::");
        System.out.print("Masukkan ID Barang : ");
        int id = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter setelah nextInt

        System.out.println(cConfig.detailData(id));
    }

    // 3. Cari Data Barang (Berdasarkan Nama)
    public static void cariData() {
        System.out.println("\n::: CARI DATA BARANG :::");
        System.out.print("Masukkan Kata Kunci Nama Barang : ");
        String keyword = input.nextLine();

        System.out.println(cConfig.cariData(keyword));
    }

    // 4. Tambah Data Barang
    public static void tambahData() {
        System.out.println("\n::: TAMBAH DATA BARANG :::");
        System.out.print("Masukkan Nama Barang  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Stok Barang  : ");
        int stok = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

        System.out.print("Masukkan Harga Barang : ");
        int harga = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

        if (cConfig.tambahData(nama, stok, harga)) {
            System.out.println("Data Barang berhasil ditambahkan!");
        } else {
            System.out.println("Data Barang gagal ditambahkan!");
        }
    }

    // 5. Update Data Barang
    public static void updateData() {
        System.out.println("\n::: UPDATE DATA BARANG :::");
        System.out.print("Masukkan ID Barang yang akan diupdate : ");
        int id = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

        System.out.print("Masukkan Nama Barang Baru  : ");
        String nama = input.nextLine();

        System.out.print("Masukkan Stok Barang Baru  : ");
        int stok = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

        System.out.print("Masukkan Harga Barang Baru : ");
        int harga = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

        if (cConfig.updateData(id, nama, stok, harga)) {
            System.out.println("Data Barang berhasil diupdate!");
        } else {
            System.out.println("Data Barang gagal diupdate! Pastikan ID Barang ditemukan.");
        }
    }

    // 6. Hapus Data Barang
    public static void hapusData() {
        System.out.println("\n::: HAPUS DATA BARANG :::");
        System.out.print("Masukkan ID Barang yang akan dihapus : ");
        int id = input.nextInt();
        input.nextLine(); // Bersihkan sisa enter

            if (cConfig.hapusData(id)) {
                System.out.println("Data Barang berhasil dihapus!");
                getAllData(); // Tampilkan data setelah dihapus
            } else {
                System.out.println("Data Barang gagal dihapus! Pastikan ID Barang ditemukan.");
            }
    }
}