package service;

import entitas.Buku;
import java.util.Arrays;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;

/**
 * Rekomendasi buku dengan penulis sama dan buku terfavorit.
 * Hanya bergantung pada interface di kontrak/ (Dependency Inversion).
 */
public class KatalogService {
    private final IRepositoryBuku katalog;
    private final IRepositoryAnggota repoAnggota;

    /** I.S. katalog dan repoAnggota terdefinisi. F.S. service terbentuk. */
    public KatalogService(IRepositoryBuku katalog, IRepositoryAnggota repoAnggota) {
        this.katalog = katalog;
        this.repoAnggota = repoAnggota;
    }

    /** I.S. katalog boleh kosong. F.S. mengembalikan buku dengan frekuensi pinjam tertinggi, atau null jika katalog kosong. */
    public Buku bukuTerfavorit() {
        Buku[] semua = katalog.semua();
        Buku terbaik = null;
        int i = 0;
        while (i < semua.length) {
            if (terbaik == null || semua[i].getFrekuensi() > terbaik.getFrekuensi()) {
                terbaik = semua[i];
            }
            i++;
        }
        return terbaik;
    }

    /**
     * I.S. kodeAsal dan idAnggota boleh tidak ada.
     * F.S. mengembalikan buku lain dengan penulis sama yang belum dipinjam anggota tersebut.
     *      Mengembalikan array kosong jika buku asal tidak ada.
     */
    public Buku[] rekomendasi(String kodeAsal, String idAnggota) {
        Buku asal = katalog.cari(kodeAsal);
        if (asal == null) {
            return new Buku[0];
        }
        return filterRekomendasi(asal.getPenulis(), asal.getKode(), idAnggota, false);
    }

    /**
     * I.S. namaPenulis dan idAnggota terdefinisi.
     * F.S. mengembalikan buku dari penulis tersebut (pencocokan sebagian, abaikan huruf besar/kecil)
     *      yang belum sedang dipinjam anggota tersebut.
     */
    public Buku[] rekomendasiPenulis(String namaPenulis, String idAnggota) {
        if (namaPenulis == null || namaPenulis.trim().isEmpty()) {
            return new Buku[0];
        }
        return filterRekomendasi(namaPenulis.trim(), null, idAnggota, true);
    }

    /** I.S. targetPenulis terdefinisi. F.S. mengembalikan daftar buku cocok yang belum dipinjam anggota. */
    private Buku[] filterRekomendasi(String targetPenulis, String kodeKecuali,
                                       String idAnggota, boolean cocokSebagian) {
        Buku[] semua = katalog.semua();
        Buku[] hasil = new Buku[semua.length];
        int n = 0;
        String kata = targetPenulis.toLowerCase();
        int i = 0;
        while (i < semua.length) {
            Buku b = semua[i];
            boolean bukanAsal = kodeKecuali == null || !b.getKode().equals(kodeKecuali);
            boolean penulisCocok = cocokSebagian
                    ? b.getPenulis().toLowerCase().contains(kata)
                    : b.getPenulis().equalsIgnoreCase(targetPenulis);
            boolean belumDipinjam = repoAnggota.cariPinjam(idAnggota, b.getKode()) == null;
            if (bukanAsal && penulisCocok && belumDipinjam) {
                hasil[n] = b;
                n++;
            }
            i++;
        }
        return Arrays.copyOf(hasil, n);
    }
}
