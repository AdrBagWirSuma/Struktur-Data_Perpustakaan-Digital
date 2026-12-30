package service;

import entitas.Anggota;
import entitas.Buku;
import entitas.Reservasi;
import kontrak.IAntrean;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;

/**
 * Mengatur pendaftaran antrean reservasi.
 * Persetujuan dan penolakan reservasi ada di VerifikasiService (tugas Ketua).
 */
public class ReservasiService {
    private final IAntrean antrean;
    private final IRepositoryBuku katalog;
    private final IRepositoryAnggota repoAnggota;

    /** I.S. antrean, katalog, dan repoAnggota terdefinisi. F.S. service terbentuk. */
    public ReservasiService(IAntrean antrean, IRepositoryBuku katalog, IRepositoryAnggota repoAnggota) {
        this.antrean = antrean;
        this.katalog = katalog;
        this.repoAnggota = repoAnggota;
    }

    /**
     * I.S. antrean boleh kosong.
     * F.S. jika anggota dan buku ada, buku sedang habis, dan anggota belum meminjam buku itu,
     *      reservasi masuk di belakang antrean dan hasilnya Hasil.SUKSES. Jika tidak, antrean tetap
     *      dan hasilnya alasan gagal.
     */
    public String daftar(String idAnggota, String kodeBuku, int hariIni) {
        Anggota a = repoAnggota.cari(idAnggota);
        Buku b = katalog.cari(kodeBuku);
        String pesan = Hasil.SUKSES;
        if (a == null) {
            pesan = "Anggota tidak ditemukan.";
        } else if (b == null) {
            pesan = "Buku tidak ditemukan.";
        } else if (b.getTersedia() > 0) {
            pesan = "Buku masih tersedia, silakan langsung meminjam.";
        } else if (repoAnggota.cariPinjam(idAnggota, kodeBuku) != null) {
            pesan = "Anda sedang meminjam buku ini.";
        } else {
            antrean.enqueue(new Reservasi(a, b, hariIni));
        }
        return pesan;
    }

    /** I.S. antrean boleh kosong. F.S. mengembalikan reservasi terdepan tanpa mengeluarkannya, atau null. */
    public Reservasi lihatDepan() {
        return antrean.ambilPertama();
    }
}
