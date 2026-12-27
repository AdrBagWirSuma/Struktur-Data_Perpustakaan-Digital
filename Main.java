import cli.MenuUtama;
import java.util.Scanner;

// Titik masuk program. Semua objek dirakit di sini (dependency injection).
public class Main {
    /** I.S. program belum jalan. F.S. menu utama dijalankan sampai pengguna keluar. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Repository dan service dirakit di sini setelah kode anggota lain selesai.
        MenuUtama menu = new MenuUtama(input);
        menu.jalankan();
    }
}
