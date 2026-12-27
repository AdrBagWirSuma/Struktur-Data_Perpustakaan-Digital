package cli;

import entitas.Anggota;
import entitas.Peminjaman;
import entitas.Reservasi;
import service.DendaService;
import service.Hasil;
import service.PeminjamanService;
import service.ReservasiService;

/** Menu anggota: hanya input dan output, semua aturan ada di service. */
public class MenuPeminjam {
    private final InputHelper input;
    private final PeminjamanService peminjaman;
    private final ReservasiService reservasi;
    private final DendaService denda;

    /** I.S. semua parameter terdefinisi. F.S. menu siap dipakai. */
    public MenuPeminjam(InputHelper input, PeminjamanService peminjaman,
                        ReservasiService reservasi, DendaService denda) {
        this.input = input;
        this.peminjaman = peminjaman;
        this.reservasi = reservasi;
        this.denda = denda;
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
                    System.out.println("Fitur cari judul/penulis dan rekomendasi menunggu KatalogService (Anggota 2 & 3).");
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
}
