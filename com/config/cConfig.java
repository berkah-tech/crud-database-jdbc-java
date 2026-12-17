package com.config;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class cConfig {

  // ini untuk mendefinisikan koneksi database kita
  private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
  private static final String DB_URL = "jdbc:mysql://localhost:3306/dbbarang";
  private static final String USER = "root";
  private static final String PASS = "";

  // ini untuk instansiasi object dari class yang sudah diimport
  private static Connection connect;
  private static Statement statement;
  private static ResultSet resultData;

  // ini adalah method static connection
  private static void connection()
  {
    // method untuk melakukan koneksi ke database
    try {
      // registrasi driver yang akan dipakai
      Class.forName(JDBC_DRIVER);

      // buat koneksi ke database
      connect = DriverManager.getConnection(DB_URL, USER, PASS);
    } catch (Exception e) {
      // kalo ada error saat koneksi
      // maka tampilkan errornya
      e.printStackTrace();
    }
  }

  // 1. Method Lihat Semua Data Barang
  public static String getAllData()
  {
    cConfig.connection();

    // isi nilai default dari variabel data
    String data = "Maaf data tidak ada";

    try {
      // buat object statement yang ambil dari koneksi
      statement = connect.createStatement();

      // query select all data from database
      String query = "SELECT * FROM tb_barang WHERE isActive = '1'";

      // eksekusi query-nya
      resultData = statement.executeQuery(query);

      // set variabel data jadi kosong
      data = "";

      // looping pengisian variabel data
      while( resultData.next() ){
        data += "ID Barang : " + resultData.getInt("id_barang") + ", Nama Barang : " + resultData.getString("nama_barang") + ", Stok Barang : " + resultData.getInt("stok_barang") + ", Harga Barang : " + resultData.getInt("harga_barang") + "\n";
      }

      // close statement dan connection
      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

  // 2. Method Detail Data Barang (Berdasarkan ID)
  public static String detailData(int id)
  {
    cConfig.connection();
    String data = "Maaf data dengan ID " + id + " tidak ditemukan";

    try {
      statement = connect.createStatement();
      String query = "SELECT * FROM tb_barang WHERE id_barang = " + id + " AND isActive = 1";
      resultData = statement.executeQuery(query);

      if( resultData.next() ){
        data = "ID Barang    : " + resultData.getInt("id_barang") + "\n"
             + "Nama Barang  : " + resultData.getString("nama_barang") + "\n"
             + "Stok Barang  : " + resultData.getInt("stok_barang") + "\n"
             + "Harga Barang : " + resultData.getInt("harga_barang");
      }

      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

  // 3. Method Cari Data Barang (Berdasarkan Kata Kunci Nama)
  public static String cariData(String keyword)
  {
    cConfig.connection();
    String data = "";

    try {
      statement = connect.createStatement();
      String query = "SELECT * FROM tb_barang WHERE isActive = '1' AND nama_barang LIKE '%" + keyword + "%'" ;
      resultData = statement.executeQuery(query);

      while( resultData.next() ){
        data += "ID Barang : " + resultData.getInt("id_barang") + ", Nama Barang : " + resultData.getString("nama_barang") + ", Stok Barang : " + resultData.getInt("stok_barang") + ", Harga Barang : " + resultData.getInt("harga_barang") + "\n";
      }

      if( data.isEmpty() ){
        data = "Maaf data dengan kata kunci '" + keyword + "' tidak ada";
      }

      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

  // 4. Method Tambah Data Barang
  public static boolean tambahData(String nama, int stok, int harga)
  {
    cConfig.connection();
    boolean data = false;

    try {
      statement = connect.createStatement();
      String query = "INSERT INTO tb_barang (nama_barang, stok_barang, harga_barang, isActive) VALUES ('" + nama + "', " + stok + ", " + harga + ", '1')";

      if( statement.executeUpdate(query) > 0 ){
        data = true;
      }

      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

  // 5. Method Update Data Barang
  public static boolean updateData(int id, String nama, int stok, int harga)
  {
    cConfig.connection();
    boolean data = false;

    try {
      statement = connect.createStatement();
      String query = "UPDATE tb_barang SET nama_barang = '" + nama + "', stok_barang = " + stok + ", harga_barang = " + harga + " WHERE id_barang = " + id + " AND isActive = 1";

      if( statement.executeUpdate(query) > 0 ){
        data = true;
      }

      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

  // 6. Method Hapus Data Barang
  public static boolean hapusData(int id)
  {
    cConfig.connection();
    boolean data = false;

    try {
      statement = connect.createStatement();

      String query = "UPDATE tb_barang SET isActive = '0' WHERE id_barang = " + id;
      // executeUpdate mengembalikan jumlah baris yang terhapus
      if( statement.executeUpdate(query) > 0 ){
        data = true;
      }

      statement.close();
      connect.close();

    } catch (Exception e) {
      e.printStackTrace();
    }

    return data;
  }

}