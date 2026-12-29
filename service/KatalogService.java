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
        Buku[] semua = katalog.semua();
        Buku[] hasil = new Buku[semua.length];
        int n = 0;
        if (asal != null) {
            int i = 0;
            while (i < semua.length) {
                Buku b = semua[i];
                boolean bukanAsal = !b.getKode().equals(asal.getKode());
                boolean penulisSama = b.getPenulis().equalsIgnoreCase(asal.getPenulis());
                boolean belumDipinjam = repoAnggota.cariPinjam(idAnggota, b.getKode()) == null;
                if (bukanAsal && penulisSama && belumDipinjam) {
                    hasil[n] = b;
                    n++;
                }
                i++;
            }
        }
        return Arrays.copyOf(hasil, n);
    }
}
