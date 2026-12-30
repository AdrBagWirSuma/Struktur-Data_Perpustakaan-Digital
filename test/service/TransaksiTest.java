package test.service;

import entitas.Anggota;
import entitas.AnggotaPremium;
import entitas.AnggotaUmum;
import entitas.Buku;
import entitas.Peminjaman;
import entitas.Reservasi;
import kontrak.IAntrean;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;
import repository.AntreanReservasi;
import service.DendaService;
import service.Hasil;
import service.PeminjamanService;
import service.ReservasiService;
import service.VerifikasiService;

/** Tes unit transaksi (PeminjamanService dan ReservasiService) tanpa JUnit. */
public class TransaksiTest {

    /** Stub IRepositoryBuku berbasis array untuk pengujian unit tanpa bergantung pada BST. */
    private static class StubKatalog implements IRepositoryBuku {
        private Buku[] data;
        private int jumlah;

        /** I.S. kapasitas > 0. F.S. katalog tiruan kosong terbentuk. */
        StubKatalog(int kapasitas) {
            data = new Buku[kapasitas];
            jumlah = 0;
        }

        /** I.S. jumlah < kapasitas. F.S. buku tersimpan di array. */
        @Override
        public void tambah(Buku buku) {
            if (jumlah < data.length) {
                data[jumlah] = buku;
                jumlah++;
            }
        }

        /** I.S. data boleh kosong. F.S. mengembalikan buku berkode sama, atau null. */
        @Override
        public Buku cari(String kode) {
            Buku hasil = null;
            int i = 0;
            while (i < jumlah && hasil == null) {
                if (data[i].getKode().equals(kode)) {
                    hasil = data[i];
                }
                i++;
            }
            return hasil;
        }

        /** I.S. buku boleh tidak ada. F.S. buku dengan kode tersebut dihapus dari array. */
        @Override
        public void hapus(String kode) {
            int idx = -1;
            int i = 0;
            while (i < jumlah && idx == -1) {
                if (data[i].getKode().equals(kode)) {
                    idx = i;
                }
                i++;
            }
            if (idx != -1) {
                int j = idx;
                while (j < jumlah - 1) {
                    data[j] = data[j + 1];
                    j++;
                }
                data[jumlah - 1] = null;
                jumlah--;
            }
        }

        /** I.S. data boleh kosong. F.S. mengembalikan salinan array berisi semua buku. */
        @Override
        public Buku[] semua() {
            Buku[] hasil = new Buku[jumlah];
            int i = 0;
            while (i < jumlah) {
                hasil[i] = data[i];
                i++;
            }
            return hasil;
        }
    }

    /** Stub IRepositoryAnggota berbasis array untuk pengujian unit tanpa bergantung pada MLL02. */
    private static class StubAnggota implements IRepositoryAnggota {
        private Anggota[] anggota;
        private int jumlahAnggota;
        private Peminjaman[] pinjaman;
        private int jumlahPinjaman;

        /** I.S. kapasitas > 0. F.S. repository anggota tiruan kosong terbentuk. */
        StubAnggota(int kapasitas) {
            anggota = new Anggota[kapasitas];
            jumlahAnggota = 0;
            pinjaman = new Peminjaman[kapasitas];
            jumlahPinjaman = 0;
        }

        /** I.S. jumlahAnggota < kapasitas. F.S. anggota tersimpan. */
        @Override
        public void tambah(Anggota a) {
            if (jumlahAnggota < anggota.length) {
                anggota[jumlahAnggota] = a;
                jumlahAnggota++;
            }
        }

        /** I.S. data boleh kosong. F.S. mengembalikan anggota ber-ID sama, atau null. */
        @Override
        public Anggota cari(String id) {
            Anggota hasil = null;
            int i = 0;
            while (i < jumlahAnggota && hasil == null) {
                if (anggota[i].getId().equals(id)) {
                    hasil = anggota[i];
                }
                i++;
            }
            return hasil;
        }

        /** I.S. anggota boleh tidak ada. F.S. anggota dihapus dari array. */
        @Override
        public void hapus(String id) {
            int idx = -1;
            int i = 0;
            while (i < jumlahAnggota && idx == -1) {
                if (anggota[i].getId().equals(id)) {
                    idx = i;
                }
                i++;
            }
            if (idx != -1) {
                int j = idx;
                while (j < jumlahAnggota - 1) {
                    anggota[j] = anggota[j + 1];
                    j++;
                }
                anggota[jumlahAnggota - 1] = null;
                jumlahAnggota--;
            }
        }

        /** I.S. jumlahPinjaman < kapasitas. F.S. relasi pinjaman tersimpan. */
        @Override
        public void catatPinjam(Peminjaman p) {
            if (jumlahPinjaman < pinjaman.length) {
                pinjaman[jumlahPinjaman] = p;
                jumlahPinjaman++;
            }
        }

        /** I.S. data boleh kosong. F.S. mengembalikan relasi pinjaman cocok, atau null. */
        @Override
        public Peminjaman cariPinjam(String idAnggota, String kodeBuku) {
            Peminjaman hasil = null;
            int i = 0;
            while (i < jumlahPinjaman && hasil == null) {
                if (pinjaman[i].getAnggota().getId().equals(idAnggota)
                        && pinjaman[i].getBuku().getKode().equals(kodeBuku)) {
                    hasil = pinjaman[i];
                }
                i++;
            }
            return hasil;
        }

        /** I.S. data boleh kosong. F.S. mengembalikan jumlah buku yang dipinjam anggota. */
        @Override
        public int hitungPinjam(String idAnggota) {
            int hitung = 0;
            int i = 0;
            while (i < jumlahPinjaman) {
                if (pinjaman[i].getAnggota().getId().equals(idAnggota)) {
                    hitung++;
                }
                i++;
            }
            return hitung;
        }

        /** I.S. relasi boleh ada atau tidak. F.S. relasi pinjam tersebut dihapus dari array jika ada. */
        @Override
        public void hapusPinjam(String idAnggota, String kodeBuku) {
            int idx = -1;
            int i = 0;
            while (i < jumlahPinjaman && idx == -1) {
                if (pinjaman[i].getAnggota().getId().equals(idAnggota)
                        && pinjaman[i].getBuku().getKode().equals(kodeBuku)) {
                    idx = i;
                }
                i++;
            }
            if (idx != -1) {
                int j = idx;
                while (j < jumlahPinjaman - 1) {
                    pinjaman[j] = pinjaman[j + 1];
                    j++;
                }
                pinjaman[jumlahPinjaman - 1] = null;
                jumlahPinjaman--;
            }
        }

        /** I.S. id boleh tidak ada. F.S. mengembalikan array kosong (stub tidak menyimpan riwayat). */
        @Override
        public Peminjaman[] riwayatAnggota(String idAnggota) {
            return new Peminjaman[0];
        }

        /** I.S. data boleh kosong. F.S. mengembalikan salinan array semua relasi pinjaman aktif. */
        @Override
        public Peminjaman[] semuaPinjaman() {
            Peminjaman[] hasil = new Peminjaman[jumlahPinjaman];
            int i = 0;
            while (i < jumlahPinjaman) {
                hasil[i] = pinjaman[i];
                i++;
            }
            return hasil;
        }
    }

    /** I.S. sembarang. F.S. seluruh skenario uji transaksi dijalankan dan hasilnya tercetak. */
    public static void main(String[] args) {
        StubKatalog katalog = new StubKatalog(10);
        StubAnggota repoAnggota = new StubAnggota(10);
        IAntrean antrean = new AntreanReservasi();

        katalog.tambah(new Buku("B1", "Struktur Data", "Rinaldi", 1));
        katalog.tambah(new Buku("B2", "Algoritma", "Cormen", 2));
        katalog.tambah(new Buku("B3", "Basis Data", "Elmasri", 2));
        katalog.tambah(new Buku("B4", "Jaringan", "Tanenbaum", 2));

        repoAnggota.tambah(new AnggotaUmum("A1", "Sari"));
        repoAnggota.tambah(new AnggotaPremium("A2", "Budi"));
        repoAnggota.tambah(new AnggotaUmum("A3", "Cici"));

        PeminjamanService ps = new PeminjamanService(katalog, repoAnggota, antrean);
        ReservasiService rs = new ReservasiService(antrean, katalog, repoAnggota);
        VerifikasiService vs = new VerifikasiService(repoAnggota, antrean);
        DendaService ds = new DendaService();

        // 1. Pinjam buku normal & validasi
        check(ps.pinjam("A1", "B1", 1).equals(Hasil.SUKSES), "A1 berhasil pinjam B1");
        check(katalog.cari("B1").getTersedia() == 0, "stok B1 menjadi 0");
        check(!ps.pinjam("A1", "B1", 1).equals(Hasil.SUKSES), "A1 tidak boleh pinjam B1 dua kali");
        check(!ps.pinjam("A2", "B1", 1).equals(Hasil.SUKSES), "A2 gagal pinjam B1 karena stok habis");
        check(!ps.pinjam("A99", "B2", 1).equals(Hasil.SUKSES), "anggota tidak terdaftar ditolak");
        check(!ps.pinjam("A1", "B99", 1).equals(Hasil.SUKSES), "buku tidak ditemukan ditolak");

        // 2. Cek batas pinjam AnggotaUmum (maks 3 buku)
        check(ps.pinjam("A1", "B2", 1).equals(Hasil.SUKSES), "A1 pinjam buku ke-2 (B2)");
        check(ps.pinjam("A1", "B3", 1).equals(Hasil.SUKSES), "A1 pinjam buku ke-3 (B3)");
        check(!ps.pinjam("A1", "B4", 1).equals(Hasil.SUKSES), "A1 ditolak saat melebihi batas 3 buku");
        check(ps.pinjamanAnggota("A1").length == 3, "pinjamanAnggota A1 mengembalikan 3 pinjaman");

        // 3. Antrean reservasi
        check(!rs.daftar("A2", "B2", 1).equals(Hasil.SUKSES), "tidak boleh antre buku yang masih tersedia");
        check(!rs.daftar("A1", "B1", 1).equals(Hasil.SUKSES), "peminjam B1 tidak boleh ikut antre B1");
        check(rs.daftar("A2", "B1", 2).equals(Hasil.SUKSES), "A2 berhasil masuk antrean B1");
        check(rs.lihatDepan() != null && rs.lihatDepan().getAnggota().getId().equals("A2"),
                "antrean terdepan adalah A2");

        // 4. Ajukan dan verifikasi perpanjangan
        check(ps.ajukanPerpanjangan("A1", "B1").equals(Hasil.SUKSES), "A1 ajukan perpanjangan B1");
        check(!ps.ajukanPerpanjangan("A1", "B1").equals(Hasil.SUKSES), "pengajuan perpanjangan kedua ditolak");
        check(ps.perpanjanganMenunggu("A1").length == 1, "ada 1 perpanjangan menunggu milik A1");
        check(ps.semuaPerpanjanganMenunggu().length == 1, "daftar semua perpanjangan menunggu berisi 1");
        check(vs.verifikasiPerpanjangan("A1", "B1", true), "VerifikasiService menyetujui perpanjangan A1");
        check(repoAnggota.cariPinjam("A1", "B1").getJatuhTempo() == 22, "jatuh tempo B1 = 1 + 14 + 7 = 22");

        // 5. Pengembalian, denda, dan prioritas antrean
        Peminjaman kembali = ps.kembalikan("A1", "B1", 25);
        check(kembali != null, "A1 mengembalikan B1");
        check(katalog.cari("B1").getTersedia() == 1, "stok B1 kembali menjadi 1");
        check(ds.hitungDenda(kembali, 25) == 3000, "denda telat 3 hari = Rp3000");
        check(!ps.pinjam("A3", "B1", 25).equals(Hasil.SUKSES),
                "A3 ditolak karena B1 diprioritaskan untuk antrean terdepan (A2)");

        // 6. Persetujuan reservasi dan langsung pinjam
        Reservasi disetujui = vs.setujuiReservasi();
        check(disetujui != null && disetujui.getAnggota().getId().equals("A2"),
                "VerifikasiService menyetujui reservasi A2");
        check(ps.pinjamDariReservasi(disetujui, 25).equals(Hasil.SUKSES),
                "A2 berhasil meminjam B1 dari hasil reservasi");
        check(katalog.cari("B1").getTersedia() == 0, "stok B1 kembali 0 setelah dipinjam A2");
        check(rs.lihatDepan() == null, "antrean sekarang kosong");

        System.out.println("Selesai.");
    }

    /** I.S. kondisi dan nama terdefinisi. F.S. mencetak PASS jika kondisi true, FAIL jika false. */
    private static void check(boolean kondisi, String nama) {
        System.out.println((kondisi ? "PASS " : "FAIL ") + nama);
    }
}
