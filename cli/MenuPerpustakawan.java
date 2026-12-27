package cli;

import adt.SingleLinkedList;
import entitas.Peminjaman;
import entitas.Reservasi;
import service.Hasil;
import service.KatalogService;
import service.PeminjamanService;
import service.VerifikasiService;

/** Menu perpustakawan: hanya input dan output. */
public class MenuPerpustakawan {
    private final InputHelper input;
    private final VerifikasiService verifikasi;
    private final PeminjamanService peminjaman;
    private final KatalogService katalog;

    public MenuPerpustakawan(InputHelper input, VerifikasiService verifikasi,
                             PeminjamanService peminjaman, KatalogService katalog) {
        this.input = input;
        this.verifikasi = verifikasi;
        this.peminjaman = peminjaman;
        this.katalog = katalog;
    }

    public void jalankan(int hari) {
        int pilih = -1;
        while (pilih != 0) {
            tampilkanMenu();
            pilih = input.bacaAngka("Pilih: ", 0, 8);
            if (pilih == 1) verifikasiPerpanjangan();
            else if (pilih == 2) prosesReservasi();
            else if (pilih == 3) kelolaBuku();
            else if (pilih == 4) cariBuku();
            else if (pilih == 5) lihatPeminjam(hari);
            else if (pilih == 6) Cetak.daftarPinjaman(peminjaman.daftarTerlambat(hari), hari);
            else if (pilih == 7) tampilkanFavorit();
            else if (pilih == 8) tampilkanStatistik();
        }
    }

    private void tampilkanMenu() {
        System.out.println("\n--- MENU PERPUSTAKAWAN ---");
        System.out.println("1. Verifikasi perpanjangan");
        System.out.println("2. Proses reservasi");
        System.out.println("3. Kelola buku");
        System.out.println("4. Cari buku");
        System.out.println("5. Lihat data peminjam");
        System.out.println("6. Anggota terlambat");
        System.out.println("7. Buku paling sering dipinjam");
        System.out.println("8. Statistik katalog (BST)");
        System.out.println("0. Kembali");
    }

    private void verifikasiPerpanjangan() {
        SingleLinkedList<Peminjaman> daftar = verifikasi.perpanjanganMenunggu();
        if (daftar.isEmpty()) {
            System.out.println("(tidak ada permintaan)");
        }
        int i = 0;
        while (i < daftar.size()) {
            Peminjaman p = daftar.get(i);
            System.out.println(p);
            String ans = input.baca("Setujui (s) / tolak (t) / lewati (Enter): ").toLowerCase();
            if (ans.equals("s")) {
                verifikasi.setujuiPerpanjangan(p);
                System.out.println("Disetujui. Jatuh tempo baru: hari ke-" + p.getTglJatuhTempo());
            } else if (ans.equals("t")) {
                verifikasi.tolakPerpanjangan(p);
                System.out.println("Ditolak.");
            }
            i++;
        }
    }

    private void prosesReservasi() {
        String kode = input.baca("Kode buku yang baru dikembalikan: ");
        Reservasi r = verifikasi.setujuiReservasi(kode);
        if (r == null) {
            System.out.println("Tidak ada reservasi yang bisa diproses.");
        } else {
            System.out.println("Disetujui: anggota " + r.getIdAnggota() + " mendapat prioritas meminjam " + kode + ".");
        }
    }

    private void kelolaBuku() {
        System.out.println("1. Tambah  2. Ubah  3. Hapus");
        int aksi = input.bacaAngka("Pilih: ", 1, 3);
        String kode = input.baca("Kode buku: ");
        String pesan;
        if (aksi == 1) {
            String judul = input.baca("Judul: ");
            String penulis = input.baca("Penulis: ");
            int total = input.bacaAngka("Jumlah eksemplar: ", 1, 999);
            pesan = katalog.tambahBuku(kode, judul, penulis, total);
        } else if (aksi == 2) {
            String judul = input.baca("Judul baru: ");
            String penulis = input.baca("Penulis baru: ");
            int total = input.bacaAngka("Jumlah eksemplar baru: ", 1, 999);
            pesan = katalog.ubahBuku(kode, judul, penulis, total);
        } else {
            pesan = katalog.hapusBuku(kode);
        }
        System.out.println(pesan.equals(Hasil.SUKSES) ? "Berhasil." : pesan);
    }

    private void cariBuku() {
        String kata = input.baca("Cari (kode/judul/penulis): ");
        Cetak.daftarBuku(katalog.cari(kata));
    }

    private void lihatPeminjam(int hari) {
        String id = input.baca("ID anggota: ");
        Cetak.daftarPinjaman(peminjaman.riwayat(id), hari);
    }

    private void tampilkanFavorit() {
        entitas.Buku b = katalog.bukuTerfavorit();
        if (b == null) {
            System.out.println("Belum ada data.");
        } else {
            System.out.println(b.getJudul() + " (dipinjam " + b.getFrekuensi() + " kali)");
        }
    }

    private void tampilkanStatistik() {
        System.out.println("Jumlah node : " + katalog.jumlah());
        System.out.println("Tinggi pohon: " + katalog.tinggi());
        System.out.println("In-order:");
        Cetak.daftarBuku(katalog.semua());
        System.out.println("Pre-order:");
        Cetak.daftarBuku(katalog.preOrder());
        System.out.println("Post-order:");
        Cetak.daftarBuku(katalog.postOrder());
    }
}