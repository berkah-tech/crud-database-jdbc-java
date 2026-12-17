import java.util.Scanner;
import com.view.cView;

public class App {
    public static void main(String[] args) throws Exception {

        while(true){

            System.out.print("\n=== MENU ===\n"
            + "1. Lihat Semua Data Barang\n"
            + "2. Detail Data Barang\n"
            + "3. Cari Data Barang\n"
            + "4. Tambah Data Barang\n"
            + "5. Update Data Barang\n"
            + "6. Hapus Data Barang\n"
            + "0. Exit\n"
            + "Pilih[1/2/3/4/5/6/0] : ");

            // pakai satu Scanner yang sama dengan cView agar input tidak bentrok
            String pilihan = cView.input.nextLine().trim();

            if( pilihan.equalsIgnoreCase("0") ){
                System.out.println("Terimakasih!!");
                break;
            }

            switch (pilihan) {
                case "1" :
                    cView.getAllData();
                    break;
                case "2" :
                    cView.detailData();
                    break;
                case "3" :
                    cView.cariData();
                    break;
                case "4" :
                    cView.tambahData();
                    break;
                case "5" :
                    cView.updateData();
                    break;
                case "6" :
                    cView.hapusData();
                    break;
                default:
                    System.out.println("Pilihan salah!!");
                    break;
            }
        }

        cView.input.close();
    }
}