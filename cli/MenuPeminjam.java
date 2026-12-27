package cli;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;
import service.DendaService;
import service.Hasil;
import service.KatalogService;
import service.PeminjamanService;
import service.ReservasiService;

/** Menu anggota: hanya input dan output, semua aturan ada di service. */
public class MenuPeminjam {
    private final InputHelper input;
    private final PeminjamanService peminjaman;
    private final KatalogService katalog;
    private final ReservasiService reservasi;
    private final DendaService denda;

    public MenuPeminjam(InputHelper input, PeminjamanService peminjaman, KatalogService katalog,
                        ReservasiService reservasi, DendaService denda) {
        this.input = input;
        this.peminjaman = peminjaman;
        this.katalog = katalog;
        this.reservasi = reservasi;
        this.denda = denda;
    }

    public void jalankan(int hari) {
        String id = input.baca("Masukkan ID anggota: ");
        Anggota a = peminjaman.cariAnggota(id);
        if (a == null) {
            System.out.println("ID anggota tidak terdaftar.");
        } else {
            System.out.println("Selamat datang, " + a.getNama() + " (" + a.getJenis() + ")");
            int pilih = -1;
            while (pilih != 0) {
                tampilkanMenu();
                pilih = input.bacaAngka("Pilih: ", 0, 7);
                if (pilih == 1) cariStok();
                else if (pilih == 2) pinjam(id, hari);
                else if (pilih == 3) kembalikan(id, hari);
                else if (pilih == 4) perpanjang(id);
                else if (pilih == 5) masukAntrean(id, hari);
                else if (pilih == 6) rekomendasi();
                else if (pilih == 7) riwayat(id, hari);
            }
        }
    }

    private void tampilkanMenu() {
        System.out.println("\n--- MENU ANGGOTA ---");
        System.out.println("1. Cari buku / lihat stok");
        System.out.println("2. Pinjam buku");
        System.out.println("3. Kembalikan buku");
        System.out.println("4. Ajukan perpanjangan");
        System.out.println("5. Masuk antrean reservasi");
        System.out.println("6. Rekomendasi buku");
        System.out.println("7. Riwayat pinjaman saya");
        System.out.println("0. Kembali");
    }

    private void cariStok() {
        String kata = input.baca("Cari (kode/judul/penulis): ");
        Cetak.daftarBuku(katalog.cari(kata));
    }

    private void pinjam(String id, int hari) {
        String kode = input.baca("Kode buku: ");
        String pesan = peminjaman.pinjam(id, kode, hari);
        if (pesan.equals(Hasil.SUKSES)) {
            System.out.println("Berhasil meminjam buku " + kode + ".");
        } else {
            System.out.println(pesan);
        }
    }

    private void kembalikan(String id, int hari) {
        String kode = input.baca("Kode buku: ");
        Peminjaman p = peminjaman.kembalikan(id, kode, hari);
        if (p == null) {
            System.out.println("Tidak ada pinjaman aktif untuk buku ini.");
        } else {
            System.out.println("Buku dikembalikan. Denda: Rp" + denda.hitungDenda(p, hari));
            int antrean = reservasi.jumlahAntrean(kode);
            if (antrean > 0) {
                System.out.println("Buku ini punya " + antrean + " orang di antrean.");
            }
        }
    }

    private void perpanjang(String id) {
        String kode = input.baca("Kode buku: ");
        String pesan = peminjaman.ajukanPerpanjangan(id, kode);
        if (pesan.equals(Hasil.SUKSES)) {
            System.out.println("Permintaan dikirim, menunggu persetujuan perpustakawan.");
        } else {
            System.out.println(pesan);
        }
    }

    private void masukAntrean(String id, int hari) {
        String kode = input.baca("Kode buku yang habis: ");
        System.out.println(reservasi.daftar(id, kode, hari));
    }

    private void rekomendasi() {
        String kode = input.baca("Kode buku acuan: ");
        System.out.println("Dari penulis yang sama:");
        Cetak.daftarBuku(katalog.rekomendasiPenulis(kode));
        Buku favorit = katalog.bukuTerfavorit();
        if (favorit != null) {
            System.out.println("Paling sering dipinjam: " + favorit.getJudul() + " (" + favorit.getFrekuensi() + "x)");
        }
    }

    private void riwayat(String id, int hari) {
        Cetak.daftarPinjaman(peminjaman.riwayat(id), hari);
    }
}