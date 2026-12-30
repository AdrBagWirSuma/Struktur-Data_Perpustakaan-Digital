package cli;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;
import entitas.Reservasi;
import repository.KatalogBST;
import service.DendaService;
import service.Hasil;
import service.KatalogService;
import service.PeminjamanService;
import service.ReservasiService;

/** Menu anggota: hanya input dan output, semua aturan ada di service. */
public class MenuPeminjam {
    private final InputHelper input;
    private final PeminjamanService peminjaman;
    private final ReservasiService reservasi;
    private final DendaService denda;
    private final KatalogService katalogService;
    private final KatalogBST katalog;

    /** I.S. semua parameter terdefinisi. F.S. menu siap dipakai. */
    public MenuPeminjam(InputHelper input, PeminjamanService peminjaman,
                        ReservasiService reservasi, DendaService denda,
                        KatalogService katalogService, KatalogBST katalog) {
        this.input = input;
        this.peminjaman = peminjaman;
        this.reservasi = reservasi;
        this.denda = denda;
        this.katalogService = katalogService;
        this.katalog = katalog;
    }

    /** I.S. hari simulasi terdefinisi. F.S. menu berulang sampai anggota memilih 0, atau berhenti jika ID tidak terdaftar. */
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
                if (pilih == 1) {
                    cekStok();
                } else if (pilih == 2) {
                    pinjam(id, hari);
                } else if (pilih == 3) {
                    kembalikan(id, hari);
                } else if (pilih == 4) {
                    perpanjang(id);
                } else if (pilih == 5) {
                    masukAntrean(id, hari);
                } else if (pilih == 6) {
                    cariDanRekomendasi(id);
                } else if (pilih == 7) {
                    Cetak.daftarPinjaman(peminjaman.pinjamanAnggota(id), hari, denda);
                }
            }
        }
    }

    /** I.S. -. F.S. daftar pilihan menu tercetak. */
    private void tampilkanMenu() {
        System.out.println("\n--- MENU ANGGOTA ---");
        System.out.println("1. Cek stok dan status buku");
        System.out.println("2. Pinjam buku");
        System.out.println("3. Kembalikan buku");
        System.out.println("4. Ajukan perpanjangan");
        System.out.println("5. Masuk antrean reservasi");
        System.out.println("6. Cari judul/penulis & rekomendasi");
        System.out.println("7. Pinjaman saya");
        System.out.println("0. Kembali");
    }

    /** I.S. -. F.S. jika kode kosong semua buku tercetak; jika tidak, buku dengan kode itu tercetak. */
    private void cekStok() {
        String kode = input.baca("Kode buku (kosongkan untuk lihat semua): ");
        if (kode.isEmpty()) {
            Cetak.daftarBuku(peminjaman.daftarBuku());
        } else {
            Cetak.buku(peminjaman.cekBuku(kode));
        }
    }

    /** I.S. -. F.S. buku dipinjam jika syarat terpenuhi; pesan hasil tercetak. */
    private void pinjam(String id, int hari) {
        String kode = input.baca("Kode buku: ");
        String pesan = peminjaman.pinjam(id, kode, hari);
        if (pesan.equals(Hasil.SUKSES)) {
            System.out.println("Berhasil meminjam buku " + kode + ".");
        } else {
            System.out.println(pesan);
        }
    }

    /** I.S. -. F.S. buku dikembalikan jika ada pinjamannya; denda dan info antrean tercetak. */
    private void kembalikan(String id, int hari) {
        String kode = input.baca("Kode buku: ");
        Peminjaman p = peminjaman.kembalikan(id, kode, hari);
        if (p == null) {
            System.out.println("Tidak ada pinjaman aktif untuk buku ini.");
        } else {
            System.out.println("Buku dikembalikan. Denda: Rp" + denda.hitungDenda(p, hari));
            Reservasi depan = reservasi.lihatDepan();
            if (depan != null && depan.getBuku().getKode().equals(kode)) {
                System.out.println("Buku ini sedang ditunggu anggota di antrean reservasi.");
            }
        }
    }

    /** I.S. -. F.S. status perpanjangan menjadi MENUNGGU jika boleh; pesan hasil tercetak. */
    private void perpanjang(String id) {
        String kode = input.baca("Kode buku: ");
        String pesan = peminjaman.ajukanPerpanjangan(id, kode);
        if (pesan.equals(Hasil.SUKSES)) {
            System.out.println("Permintaan dikirim, menunggu persetujuan perpustakawan.");
        } else {
            System.out.println(pesan);
        }
    }

    /** I.S. -. F.S. anggota masuk antrean jika buku habis; pesan hasil tercetak. */
    private void masukAntrean(String id, int hari) {
        String kode = input.baca("Kode buku yang habis: ");
        String pesan = reservasi.daftar(id, kode, hari);
        if (pesan.equals(Hasil.SUKSES)) {
            System.out.println("Berhasil masuk antrean reservasi.");
        } else {
            System.out.println(pesan);
        }
    }

    /** I.S. id terdefinisi. F.S. hasil pencarian judul/penulis atau rekomendasi tercetak sampai memilih 0. */
    private void cariDanRekomendasi(String id) {
        int sub = -1;
        while (sub != 0) {
            System.out.println("\n-- Cari & Rekomendasi --");
            System.out.println("1. Cari judul  2. Cari penulis  3. Rekomendasi buku  0. Kembali");
            sub = input.bacaAngka("Pilih: ", 0, 3);
            if (sub == 1) {
                String judul = input.baca("Kata kunci judul: ");
                Cetak.daftarBuku(katalog.cariJudul(judul));
            } else if (sub == 2) {
                String penulis = input.baca("Kata kunci penulis: ");
                Cetak.daftarBuku(katalog.cariPenulis(penulis));
            } else if (sub == 3) {
                menuRekomendasi(id);
            }
        }
    }

    /** I.S. id terdefinisi. F.S. rekomendasi berdasarkan penulis sama atau buku paling sering dipinjam tercetak sampai memilih 0. */
    private void menuRekomendasi(String id) {
        int pilihRek = -1;
        while (pilihRek != 0) {
            System.out.println("\n-- Rekomendasi Buku --");
            System.out.println("1. Dari penulis yang sama (kode buku / nama penulis)");
            System.out.println("2. Buku paling sering dipinjam");
            System.out.println("0. Kembali");
            pilihRek = input.bacaAngka("Pilih: ", 0, 2);
            if (pilihRek == 1) {
                String masukan = input.baca("Masukkan kode buku acuan atau nama penulis: ");
                Buku acuan = katalog.cari(masukan);
                if (acuan != null) {
                    System.out.println("Rekomendasi dari penulis yang sama (" + acuan.getPenulis() + "):");
                    Cetak.daftarBuku(katalogService.rekomendasi(masukan, id));
                } else {
                    System.out.println("Rekomendasi buku dari penulis \"" + masukan + "\" (belum Anda pinjam):");
                    Cetak.daftarBuku(katalogService.rekomendasiPenulis(masukan, id));
                }
            } else if (pilihRek == 2) {
                Buku favorit = katalogService.bukuTerfavorit();
                if (favorit == null || favorit.getFrekuensi() == 0) {
                    System.out.println("Belum ada buku yang pernah dipinjam.");
                } else {
                    System.out.println("Buku paling sering dipinjam:");
                    Cetak.buku(favorit);
                    System.out.println("Dipinjam sebanyak " + favorit.getFrekuensi() + " kali.");
                }
            }
        }
    }
}
