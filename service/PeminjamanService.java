package service;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;
import entitas.Reservasi;
import kontrak.IAntrean;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;

/**
 * Transaksi pinjam, kembali, ajukan perpanjangan, cek stok, dan data pinjaman anggota.
 * Hanya bergantung pada interface di kontrak/ (Dependency Inversion).
 */
public class PeminjamanService {
    private final IRepositoryBuku katalog;
    private final IRepositoryAnggota repoAnggota;
    private final IAntrean antrean;

    /** I.S. katalog, repoAnggota, dan antrean terdefinisi. F.S. service terbentuk. */
    public PeminjamanService(IRepositoryBuku katalog, IRepositoryAnggota repoAnggota, IAntrean antrean) {
        this.katalog = katalog;
        this.repoAnggota = repoAnggota;
        this.antrean = antrean;
    }

    /** I.S. data boleh kosong. F.S. mengembalikan anggota dengan ID tersebut, atau null. */
    public Anggota cariAnggota(String id) {
        return repoAnggota.cari(id);
    }

    /** I.S. data boleh kosong. F.S. mengembalikan buku dengan kode tersebut (untuk cek stok), atau null. */
    public Buku cekBuku(String kode) {
        return katalog.cari(kode);
    }

    /** I.S. data boleh kosong. F.S. mengembalikan semua buku di katalog. */
    public Buku[] daftarBuku() {
        return katalog.semua();
    }

    /**
     * I.S. data anggota dan buku boleh ada atau tidak.
     * F.S. jika semua syarat terpenuhi, stok buku berkurang 1, relasi pinjam tercatat, hasil Hasil.SUKSES.
     *      Jika tidak, data tetap dan hasilnya alasan gagal.
     */
    public String pinjam(String idAnggota, String kodeBuku, int hariIni) {
        Anggota a = repoAnggota.cari(idAnggota);
        Buku b = katalog.cari(kodeBuku);
        String pesan = cekSyaratPinjam(a, b, true);
        if (pesan.equals(Hasil.SUKSES)) {
            catatPinjam(a, b, hariIni);
        }
        return pesan;
    }

    /**
     * Dipakai menu perpustakawan setelah VerifikasiService.setujuiReservasi() mengeluarkan reservasi dari antrean.
     * I.S. reservasi sudah keluar dari antrean.
     * F.S. sama seperti pinjam(), tetapi tanpa cek prioritas antrean (karena anggota ini memang yang disetujui).
     */
    public String pinjamDariReservasi(Reservasi r, int hariIni) {
        String pesan = cekSyaratPinjam(r.getAnggota(), r.getBuku(), false);
        if (pesan.equals(Hasil.SUKSES)) {
            catatPinjam(r.getAnggota(), r.getBuku(), hariIni);
        }
        return pesan;
    }

    /**
     * I.S. a dan b boleh null.
     * F.S. mengembalikan Hasil.SUKSES jika semua syarat terpenuhi, atau pesan syarat pertama yang gagal.
     */
    private String cekSyaratPinjam(Anggota a, Buku b, boolean cekAntrean) {
        String pesan = Hasil.SUKSES;
        if (a == null) {
            pesan = "Anggota tidak ditemukan.";
        } else if (b == null) {
            pesan = "Buku tidak ditemukan.";
        } else if (repoAnggota.cariPinjam(a.getId(), b.getKode()) != null) {
            pesan = "Anda sudah meminjam buku ini.";
        } else if (repoAnggota.hitungPinjam(a.getId()) >= a.getBatasPinjam()) {
            pesan = "Batas pinjam tercapai (maks " + a.getBatasPinjam() + " buku).";
        } else if (b.getTersedia() == 0) {
            pesan = "Buku habis. Silakan masuk antrean reservasi.";
        } else if (cekAntrean && !bolehMenurutAntrean(a, b)) {
            pesan = "Buku ini diprioritaskan untuk anggota terdepan di antrean reservasi.";
        }
        return pesan;
    }

    /**
     * I.S. a dan b terdefinisi.
     * F.S. mengembalikan false hanya jika anggota terdepan antrean sedang menunggu buku ini dan
     *      anggota tersebut bukan a. Selain itu true.
     */
    private boolean bolehMenurutAntrean(Anggota a, Buku b) {
        Reservasi depan = antrean.ambilPertama();
        return depan == null
                || !depan.getBuku().getKode().equals(b.getKode())
                || depan.getAnggota().getId().equals(a.getId());
    }

    /** I.S. syarat pinjam sudah terpenuhi. F.S. stok berkurang 1 dan relasi pinjam tersimpan di repository. */
    private void catatPinjam(Anggota a, Buku b, int hariIni) {
        b.pinjamSatu();
        repoAnggota.catatPinjam(new Peminjaman(a, b, hariIni));
    }

    /**
     * I.S. pinjaman boleh ada atau tidak.
     * F.S. jika ada, stok buku bertambah 1, relasi pinjam dipindah ke riwayat, dan pinjaman dikembalikan (untuk hitung denda);
     *      jika tidak, null.
     */
    public Peminjaman kembalikan(String idAnggota, String kodeBuku, int hariIni) {
        Peminjaman p = repoAnggota.cariPinjam(idAnggota, kodeBuku);
        if (p != null) {
            p.getBuku().kembalikanSatu();
            repoAnggota.hapusPinjam(idAnggota, kodeBuku);
        }
        return p;
    }

    /**
     * I.S. pinjaman boleh ada atau tidak.
     * F.S. jika ada dan belum pernah diajukan, status menjadi MENUNGGU dan hasil Hasil.SUKSES.
     *      Jika tidak, status tetap dan hasilnya alasan gagal.
     */
    public String ajukanPerpanjangan(String idAnggota, String kodeBuku) {
        Peminjaman p = repoAnggota.cariPinjam(idAnggota, kodeBuku);
        String pesan = Hasil.SUKSES;
        if (p == null) {
            pesan = "Tidak ada pinjaman aktif untuk buku ini.";
        } else if (p.getStatus() != Peminjaman.Status.BELUM_DIAJUKAN) {
            pesan = "Perpanjangan untuk pinjaman ini sudah pernah diajukan (status: " + p.getStatus() + ").";
        } else {
            p.setStatus(Peminjaman.Status.MENUNGGU);
        }
        return pesan;
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan riwayat pinjaman anggota yang sudah dikembalikan. */
    public Peminjaman[] riwayatPinjaman(String idAnggota) {
        return repoAnggota.riwayatAnggota(idAnggota);
    }

    /**
     * I.S. data boleh kosong.
     * F.S. mengembalikan semua pinjaman milik anggota ini (array, bisa panjang 0).
     *      Dicari dengan memeriksa setiap buku di katalog memakai cariPinjam(), karena kontrak
     *      IRepositoryAnggota tidak punya method "daftar pinjaman anggota".
     */
    public Peminjaman[] pinjamanAnggota(String idAnggota) {
        Buku[] semua = katalog.semua();
        int n = 0;
        int i = 0;
        while (i < semua.length) {
            if (repoAnggota.cariPinjam(idAnggota, semua[i].getKode()) != null) {
                n++;
            }
            i++;
        }
        Peminjaman[] hasil = new Peminjaman[n];
        int k = 0;
        i = 0;
        while (i < semua.length) {
            Peminjaman p = repoAnggota.cariPinjam(idAnggota, semua[i].getKode());
            if (p != null) {
                hasil[k] = p;
                k++;
            }
            i++;
        }
        return hasil;
    }

    /** I.S. data boleh kosong. F.S. mengembalikan seluruh pinjaman dengan perpanjangan berstatus MENUNGGU dari semua anggota. */
    public Peminjaman[] semuaPerpanjanganMenunggu() {
        Peminjaman[] semua = repoAnggota.semuaPinjaman();
        int jumlah = 0;
        int i = 0;
        while (i < semua.length) {
            if (semua[i].getStatus() == Peminjaman.Status.MENUNGGU) {
                jumlah++;
            }
            i++;
        }
        Peminjaman[] hasil = new Peminjaman[jumlah];
        int n = 0;
        i = 0;
        while (i < semua.length) {
            if (semua[i].getStatus() == Peminjaman.Status.MENUNGGU) {
                hasil[n] = semua[i];
                n++;
            }
            i++;
        }
        return hasil;
    }

    /** I.S. data boleh kosong. F.S. mengembalikan pinjaman anggota ini yang perpanjangannya berstatus MENUNGGU. */
    public Peminjaman[] perpanjanganMenunggu(String idAnggota) {
        Peminjaman[] semua = pinjamanAnggota(idAnggota);
        int n = 0;
        int i = 0;
        while (i < semua.length) {
            if (semua[i].getStatus() == Peminjaman.Status.MENUNGGU) {
                n++;
            }
            i++;
        }
        Peminjaman[] hasil = new Peminjaman[n];
        int k = 0;
        i = 0;
        while (i < semua.length) {
            if (semua[i].getStatus() == Peminjaman.Status.MENUNGGU) {
                hasil[k] = semua[i];
                k++;
            }
            i++;
        }
        return hasil;
    }
}
