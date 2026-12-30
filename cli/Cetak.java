package cli;

import entitas.Buku;
import entitas.Peminjaman;
import entitas.Reservasi;
import service.DendaService;

/** Format tampilan daftar di terminal. Hanya mencetak, tidak mengubah data. */
public final class Cetak {

    /** I.S. -. F.S. kelas ini tidak bisa dibuat objeknya (semua method static). */
    private Cetak() {
    }

    /** I.S. b terdefinisi. F.S. mengembalikan status buku: "Tersedia", "Sebagian dipinjam", atau "Habis". */
    public static String statusBuku(Buku b) {
        String status;
        if (b.getTersedia() == 0) {
            status = "Habis";
        } else if (b.getTersedia() < b.getEksemplar()) {
            status = "Sebagian dipinjam";
        } else {
            status = "Tersedia";
        }
        return status;
    }

    /** I.S. b boleh null. F.S. satu baris data buku tercetak, atau pesan jika null. */
    public static void buku(Buku b) {
        if (b == null) {
            System.out.println("(buku tidak ditemukan)");
        } else {
            System.out.println("[" + b.getKode() + "] " + b.getJudul() + " - " + b.getPenulis()
                    + " | stok " + b.getTersedia() + "/" + b.getEksemplar()
                    + " | " + statusBuku(b));
        }
    }

    /** I.S. daftar boleh null atau kosong. F.S. semua buku tercetak, atau pesan jika kosong. */
    public static void daftarBuku(Buku[] daftar) {
        if (daftar == null || daftar.length == 0) {
            System.out.println("(tidak ada buku)");
        } else {
            int i = 0;
            while (i < daftar.length) {
                buku(daftar[i]);
                i++;
            }
        }
    }

    /** I.S. p terdefinisi. F.S. satu baris data pinjaman tercetak, termasuk keterlambatan dan denda jika ada. */
    public static void pinjaman(Peminjaman p, int hariIni, DendaService denda) {
        String teks = "[" + p.getBuku().getKode() + "] " + p.getBuku().getJudul()
                + " | pinjam hari ke-" + p.getHariPinjam()
                + " | jatuh tempo hari ke-" + p.getJatuhTempo()
                + " | perpanjangan: " + p.getStatus();
        int telat = denda.hariTerlambat(p, hariIni);
        if (telat > 0) {
            teks = teks + " | TERLAMBAT " + telat + " hari, denda Rp" + denda.hitungDenda(p, hariIni);
        }
        System.out.println(teks);
    }

    /** I.S. daftar boleh null atau kosong. F.S. semua pinjaman tercetak, atau pesan jika kosong. */
    public static void daftarPinjaman(Peminjaman[] daftar, int hariIni, DendaService denda) {
        if (daftar == null || daftar.length == 0) {
            System.out.println("(tidak ada pinjaman)");
        } else {
            int i = 0;
            while (i < daftar.length) {
                pinjaman(daftar[i], hariIni, denda);
                i++;
            }
        }
    }

    /** I.S. daftar boleh null atau kosong. F.S. riwayat pinjaman tercetak, atau pesan jika kosong. */
    public static void riwayat(Peminjaman[] daftar) {
        if (daftar == null || daftar.length == 0) {
            System.out.println("(belum ada riwayat)");
        } else {
            int i = 0;
            while (i < daftar.length) {
                Peminjaman p = daftar[i];
                System.out.println("  " + p.getBuku().getKode() + " " + p.getBuku().getJudul()
                        + " (pinjam hari ke-" + p.getHariPinjam() + ", jatuh tempo hari ke-" + p.getJatuhTempo() + ")");
                i++;
            }
        }
    }

    /** I.S. r boleh null. F.S. data reservasi tercetak, atau pesan jika null. */
    public static void reservasi(Reservasi r) {
        if (r == null) {
            System.out.println("(antrean kosong)");
        } else {
            System.out.println("Anggota " + r.getAnggota().getId() + " (" + r.getAnggota().getNama() + ")"
                    + " menunggu buku [" + r.getBuku().getKode() + "] " + r.getBuku().getJudul()
                    + " sejak hari ke-" + r.getHariDaftar());
        }
    }
}
