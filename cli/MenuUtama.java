package cli;

import java.util.Scanner;

// Menu awal: pilih peran dan atur waktu simulasi.
public class MenuUtama {
    private Scanner input;
    private MenuPeminjam menuPeminjam;
    private MenuPerpustakawan menuPerpustakawan;
    private int hariIni;

    /** I.S. input terdefinisi. F.S. menu siap tanpa submenu, hari simulasi = 1. */
    public MenuUtama(Scanner input) {
        this(input, null, null);
    }

    /** I.S. input terdefinisi. F.S. menu siap dengan submenu peminjam dan perpustakawan, hari simulasi = 1. */
    public MenuUtama(Scanner input, MenuPeminjam menuPeminjam, MenuPerpustakawan menuPerpustakawan) {
        this.input = input;
        this.menuPeminjam = menuPeminjam;
        this.menuPerpustakawan = menuPerpustakawan;
        this.hariIni = 1;
    }

    /** I.S. menu siap. F.S. menu berulang sampai pengguna memilih 0. */
    public void jalankan() {
        boolean selesai = false;
        while (!selesai) {
            System.out.println("\n=== PERPUSTAKAAN DIGITAL (hari ke-" + hariIni + ") ===");
            System.out.println("1. Peminjam\n2. Perpustakawan\n3. Atur hari\n0. Keluar");
            String pilih = baca("Pilih: ");
            switch (pilih) {
                case "1" -> {
                    if (menuPeminjam != null) {
                        menuPeminjam.jalankan(hariIni);
                    } else {
                        System.out.println("Menu peminjam belum tersedia.");
                    }
                }
                case "2" -> {
                    if (menuPerpustakawan != null) {
                        menuPerpustakawan.jalankan(hariIni);
                    } else {
                        System.out.println("Menu perpustakawan belum tersedia.");
                    }
                }
                case "3" -> aturHari();
                case "0" -> selesai = true;
                default -> System.out.println("Pilihan tidak dikenal.");
            }
        }
    }

    /** I.S. hari lama. F.S. hari diganti jika masukan berupa angka yang tidak mundur. */
    private void aturHari() {
        String teks = baca("Hari ke berapa: ");
        if (teks.matches("[0-9]{1,6}") && Integer.parseInt(teks) >= hariIni) {
            hariIni = Integer.parseInt(teks);
        } else {
            System.out.println("Masukkan angka minimal " + hariIni + ".");
        }
    }

    /** I.S. sembarang. F.S. mengembalikan satu baris masukan; "0" jika masukan habis. */
    private String baca(String label) {
        System.out.print(label);
        String teks = "0";
        if (input.hasNextLine()) {
            teks = input.nextLine().trim();
        }
        return teks;
    }
}
