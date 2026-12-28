package cli;

import entitas.Anggota;
import entitas.Peminjaman;
import entitas.Reservasi;
import service.DendaService;
import service.Hasil;
import service.PeminjamanService;
import service.ReservasiService;
import service.VerifikasiService;

/** Menu perpustakawan: hanya input dan output, semua aturan ada di service. */
public class MenuPerpustakawan {
    private final InputHelper input;
    private final VerifikasiService verifikasi;
    private final PeminjamanService peminjaman;
    private final ReservasiService reservasi;
    private final DendaService denda;

    /** I.S. semua parameter terdefinisi. F.S. menu siap dipakai. */
    public MenuPerpustakawan(InputHelper input, VerifikasiService verifikasi, PeminjamanService peminjaman,
                             ReservasiService reservasi, DendaService denda) {
        this.input = input;
        this.verifikasi = verifikasi;
        this.peminjaman = peminjaman;
        this.reservasi = reservasi;
        this.denda = denda;
    }

    /** I.S. hari simulasi terdefinisi. F.S. menu berulang sampai perpustakawan memilih 0. */
    public void jalankan(int hari) {
        int pilih = -1;
        while (pilih != 0) {
            tampilkanMenu();
            pilih = input.bacaAngka("Pilih: ", 0, 5);
            if (pilih == 1) {
                verifikasiPerpanjangan();
            } else if (pilih == 2) {
                prosesReservasi(hari);
            } else if (pilih == 3) {
                cekBuku();
            } else if (pilih == 4) {
                lihatPeminjam(hari);
            } else if (pilih == 5) {
                System.out.println("Kelola buku, cari judul/penulis, buku terfavorit, dan statistik BST "
                        + "menunggu KatalogService (Anggota 2 & 3). Daftar anggota terlambat menunggu Ketua.");
            }
        }
    }

    /** I.S. -. F.S. daftar pilihan menu tercetak. */
    private void tampilkanMenu() {
        System.out.println("\n--- MENU PERPUSTAKAWAN ---");
        System.out.println("1. Verifikasi perpanjangan");
        System.out.println("2. Proses antrean reservasi");
        System.out.println("3. Cek stok buku");
        System.out.println("4. Lihat data peminjam");
        System.out.println("5. Fitur katalog & laporan lain");
        System.out.println("0. Kembali");
    }

    /** I.S. -. F.S. pengajuan perpanjangan anggota disetujui/ditolak lewat VerifikasiService, atau tidak berubah. */
    private void verifikasiPerpanjangan() {
        String id = input.baca("ID anggota: ");
        Peminjaman[] daftar = peminjaman.perpanjanganMenunggu(id);
        if (daftar.length == 0) {
            System.out.println("(tidak ada permintaan perpanjangan untuk anggota ini)");
        } else {
            Cetak.daftarPinjaman(daftar, 0, denda);
            String kode = input.baca("Kode buku yang diproses: ");
            String ans = input.baca("Setujui (s) / tolak (t) / batal (Enter): ").toLowerCase();
            if (ans.equals("s") || ans.equals("t")) {
                boolean ada = verifikasi.verifikasiPerpanjangan(id, kode, ans.equals("s"));
                if (!ada) {
                    System.out.println("Tidak ada permintaan MENUNGGU untuk buku itu.");
                } else if (ans.equals("s")) {
                    System.out.println("Disetujui. Jatuh tempo diperpanjang 7 hari.");
                } else {
                    System.out.println("Ditolak.");
                }
            }
        }
    }

    /**
     * I.S. antrean boleh kosong.
     * F.S. reservasi terdepan disetujui (lalu langsung dibuatkan pinjaman), ditolak, atau dibiarkan.
     */
    private void prosesReservasi(int hari) {
        Reservasi depan = reservasi.lihatDepan();
        Cetak.reservasi(depan);
        if (depan != null) {
            String ans = input.baca("Setujui (s) / tolak (t) / batal (Enter): ").toLowerCase();
            if (ans.equals("s")) {
                Reservasi disetujui = verifikasi.setujuiReservasi();
                if (disetujui == null) {
                    System.out.println("Belum bisa disetujui: stok buku masih habis atau batas pinjam anggota penuh.");
                } else {
                    String pesan = peminjaman.pinjamDariReservasi(disetujui, hari);
                    System.out.println(pesan.equals(Hasil.SUKSES)
                            ? "Disetujui. Buku langsung dipinjamkan ke anggota " + disetujui.getAnggota().getId() + "."
                            : "Reservasi keluar dari antrean, tetapi gagal meminjam: " + pesan);
                }
            } else if (ans.equals("t")) {
                verifikasi.tolakReservasi();
                System.out.println("Reservasi ditolak dan dikeluarkan dari antrean.");
            }
        }
    }

    /** I.S. -. F.S. jika kode kosong semua buku tercetak; jika tidak, buku dengan kode itu tercetak. */
    private void cekBuku() {
        String kode = input.baca("Kode buku (kosongkan untuk lihat semua): ");
        if (kode.isEmpty()) {
            Cetak.daftarBuku(peminjaman.daftarBuku());
        } else {
            Cetak.buku(peminjaman.cekBuku(kode));
        }
    }

    /** I.S. -. F.S. data anggota beserta pinjaman, status perpanjangan, dan dendanya tercetak. */
    private void lihatPeminjam(int hari) {
        String id = input.baca("ID anggota: ");
        Anggota a = peminjaman.cariAnggota(id);
        if (a == null) {
            System.out.println("Anggota tidak ditemukan.");
        } else {
            System.out.println(a.getId() + " - " + a.getNama() + " (" + a.getJenis()
                    + ", maks " + a.getBatasPinjam() + " buku, " + a.getLamaPinjam() + " hari)");
            Cetak.daftarPinjaman(peminjaman.pinjamanAnggota(id), hari, denda);
        }
    }
}
