package cli;

import java.util.Scanner;

/** Pembungkus Scanner dan validasi input. Tidak berisi aturan bisnis. */
public class InputHelper {
    private final Scanner input;

    /** I.S. input terdefinisi. F.S. helper siap dipakai. */
    public InputHelper(Scanner input) {
        this.input = input;
    }

    /** I.S. sembarang. F.S. label tercetak; mengembalikan satu baris masukan (sudah di-trim), atau "" jika masukan habis. */
    public String baca(String label) {
        System.out.print(label);
        String teks = "";
        if (input.hasNextLine()) {
            teks = input.nextLine().trim();
        }
        return teks;
    }

    /**
     * I.S. min <= max.
     * F.S. meminta ulang sampai pengguna memasukkan bilangan bulat di rentang [min, max], lalu mengembalikannya.
     *      Jika masukan habis, mengembalikan min (pada menu, min = 0 berarti keluar).
     */
    public int bacaAngka(String label, int min, int max) {
        int hasil = min;
        boolean valid = false;
        boolean habis = false;
        while (!valid && !habis) {
            System.out.print(label);
            if (input.hasNextLine()) {
                String teks = input.nextLine().trim();
                if (teks.matches("-?[0-9]{1,9}")
                        && Integer.parseInt(teks) >= min && Integer.parseInt(teks) <= max) {
                    hasil = Integer.parseInt(teks);
                    valid = true;
                } else {
                    System.out.println("Masukkan angka " + min + " sampai " + max + ".");
                }
            } else {
                habis = true;
            }
        }
        return hasil;
    }
}
