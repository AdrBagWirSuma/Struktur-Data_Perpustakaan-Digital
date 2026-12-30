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
import service.VerifikasiService;

/** Menu perpustakawan: hanya input dan output, semua aturan ada di service. */
public class MenuPerpustakawan {
    private final InputHelper input;
    private final VerifikasiService verifikasi;
    private final PeminjamanService peminjaman;
    private final ReservasiService reservasi;
    private final DendaService denda;
    private final KatalogService katalogService;
    private final KatalogBST katalog;

    /** I.S. semua parameter terdefinisi. F.S. menu siap dipakai. */
    public MenuPerpustakawan(InputHelper input, VerifikasiService verifikasi, PeminjamanService peminjaman,
                             ReservasiService reservasi, DendaService denda,
                             KatalogService katalogService, KatalogBST katalog) {
        this.input = input;
        this.verifikasi = verifikasi;
        this.peminjaman = peminjaman;
        this.reservasi = reservasi;
        this.denda = denda;
        this.katalogService = katalogService;
        this.katalog = katalog;
    }

    /** I.S. hari simulasi terdefinisi. F.S. menu berulang sampai perpustakawan memilih 0. */
    public void jalankan(int hari) {
        int pilih = -1;
        while (pilih != 0) {
            tampilkanMenu();
            pilih = input.bacaAngka("Pilih: ", 0, 5);
            if (pilih == 1) {
                verifikasiPerpanjangan(hari);
            } else if (pilih == 2) {
                prosesReservasi(hari);
            } else if (pilih == 3) {
                cekBuku();
            } else if (pilih == 4) {
                lihatPeminjam(hari);
            } else if (pilih == 5) {
                katalogDanLaporan(hari);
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

    /** I.S. hari terdefinisi. F.S. semua permintaan perpanjangan yang menunggu tercetak; perpustakawan lalu memproses satu permintaan atau membatalkan. */
    private void verifikasiPerpanjangan(int hari) {
        Peminjaman[] menunggu = peminjaman.semuaPerpanjanganMenunggu();
        if (menunggu.length == 0) {
            System.out.println("(tidak ada permintaan perpanjangan yang menunggu)");
        } else {
            System.out.println("Permintaan perpanjangan yang menunggu:");
            int i = 0;
            while (i < menunggu.length) {
                System.out.print(menunggu[i].getAnggota().getId() + " " + menunggu[i].getAnggota().getNama() + ": ");
                Cetak.pinjaman(menunggu[i], hari, denda);
                i++;
            }
            String id = input.baca("ID anggota: ");
            Peminjaman[] daftar = peminjaman.perpanjanganMenunggu(id);
            if (daftar.length == 0) {
                System.out.println("(tidak ada permintaan perpanjangan untuk anggota ini)");
            } else {
                Cetak.daftarPinjaman(daftar, hari, denda);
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
            System.out.println("Riwayat pengembalian:");
            Cetak.riwayat(peminjaman.riwayatPinjaman(id));
        }
    }

    /** I.S. hari terdefinisi. F.S. operasi pengelolaan katalog, pencarian, statistik BST, atau daftar terlambat dijalankan sampai memilih 0. */
    private void katalogDanLaporan(int hari) {
        int aksi = -1;
        while (aksi != 0) {
            System.out.println("\n-- Katalog & Laporan --");
            System.out.println("1. Tambah buku  2. Ubah buku  3. Hapus buku  4. Cari judul/penulis"
                    + "  5. Terfavorit  6. Statistik BST  7. Anggota terlambat  0. Kembali");
            aksi = input.bacaAngka("Pilih: ", 0, 7);
            if (aksi == 1) {
                String kode = input.baca("Kode buku: ");
                if (katalog.cari(kode) != null) {
                    System.out.println("Kode buku sudah terdaftar.");
                } else {
                    String judul = input.baca("Judul: ");
                    String penulis = input.baca("Penulis: ");
                    int total = input.bacaAngka("Jumlah eksemplar: ", 1, 999);
                    katalog.tambah(new Buku(kode, judul, penulis, total));
                    System.out.println("Buku ditambahkan.");
                }
            } else if (aksi == 2) {
                String kode = input.baca("Kode buku: ");
                Buku lama = katalog.cari(kode);
                if (lama == null) {
                    System.out.println("Buku tidak ditemukan.");
                } else {
                    String judul = input.baca("Judul baru: ");
                    String penulis = input.baca("Penulis baru: ");
                    int minTotal = lama.getEksemplar() - lama.getTersedia();
                    int total = input.bacaAngka("Jumlah eksemplar baru (min " + minTotal + "): ", minTotal, 999);
                    lama.setJudul(judul);
                    lama.setPenulis(penulis);
                    lama.setEksemplar(total);
                    System.out.println("Data buku diperbarui.");
                }
            } else if (aksi == 3) {
                String kode = input.baca("Kode buku: ");
                Buku b = katalog.cari(kode);
                if (b == null) {
                    System.out.println("Buku tidak ditemukan.");
                } else if (b.getTersedia() < b.getEksemplar()) {
                    System.out.println("Buku sedang dipinjam, tidak bisa dihapus.");
                } else {
                    katalog.hapus(kode);
                    System.out.println("Buku dihapus.");
                }
            } else if (aksi == 4) {
                String kata = input.baca("Kata kunci (judul/penulis): ");
                System.out.println("Cocok judul:");
                Cetak.daftarBuku(katalog.cariJudul(kata));
                System.out.println("Cocok penulis:");
                Cetak.daftarBuku(katalog.cariPenulis(kata));
            } else if (aksi == 5) {
                Buku favorit = katalogService.bukuTerfavorit();
                if (favorit == null) {
                    System.out.println("Belum ada data buku.");
                } else {
                    System.out.println("Terfavorit: " + favorit.getJudul()
                            + " (dipinjam " + favorit.getFrekuensi() + " kali)");
                }
            } else if (aksi == 6) {
                System.out.println("Jumlah node : " + katalog.jumlah());
                System.out.println("Tinggi pohon: " + katalog.tinggi());
                System.out.println("Kode terkecil:");
                Cetak.buku(katalog.min());
                System.out.println("Kode terbesar:");
                Cetak.buku(katalog.max());
                System.out.println("In-order:");
                Cetak.daftarBuku(katalog.inOrder());
                System.out.println("Pre-order:");
                Cetak.daftarBuku(katalog.preOrder());
                System.out.println("Post-order:");
                Cetak.daftarBuku(katalog.postOrder());
            } else if (aksi == 7) {
                Peminjaman[] terlambat = denda.daftarTerlambat(hari);
                if (terlambat.length == 0) {
                    System.out.println("(tidak ada anggota yang terlambat)");
                } else {
                    for (int i = 0; i < terlambat.length; i++) {
                        Peminjaman p = terlambat[i];
                        System.out.print(p.getAnggota().getId() + " (" + p.getAnggota().getNama() + ") -> ");
                        Cetak.pinjaman(p, hari, denda);
                    }
                }
            }
        }
    }
}
