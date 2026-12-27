package service;

import adt.SingleLinkedList;
import entitas.Buku;
import entitas.Reservasi;
import kontrak.IAntrean;
import kontrak.IRepositoryBuku;

/** Mengatur antrean reservasi dan daftar reservasi yang sudah disetujui. */
public class ReservasiService implements ReservasiService.Aturan {

    /** Kontrak kecil yang dibutuhkan PeminjamanService. */
    public interface Aturan {
        boolean bolehPinjam(String kodeBuku, String idAnggota);
        void selesaiDisetujui(String kodeBuku, String idAnggota);
    }

    private final IAntrean antrean;
    private final IRepositoryBuku katalog;
    private final SingleLinkedList<Reservasi> disetujui = new SingleLinkedList<>();

    public ReservasiService(IAntrean antrean, IRepositoryBuku katalog) {
        this.antrean = antrean;
        this.katalog = katalog;
    }

    /** Anggota masuk antrean hanya jika buku sedang habis. */
    public String daftar(String idAnggota, String kodeBuku, int hariIni) {
        Buku b = katalog.cari(kodeBuku);
        String pesan;
        if (b == null) {
            pesan = "Buku tidak ditemukan.";
        } else if (b.getTersedia() > 0) {
            pesan = "Buku masih tersedia, silakan langsung meminjam.";
        } else {
            antrean.enqueue(new Reservasi(idAnggota, kodeBuku, hariIni));
            pesan = "Masuk antrean. Posisi Anda: " + antrean.jumlahUntukBuku(kodeBuku);
        }
        return pesan;
    }

    public int jumlahAntrean(String kodeBuku) {
        return antrean.jumlahUntukBuku(kodeBuku);
    }

    /** Dipanggil perpustakawan saat buku dikembalikan. F.S.: reservasi terdepan masuk daftar disetujui. */
    public Reservasi setujuiPertama(String kodeBuku) {
        Buku b = katalog.cari(kodeBuku);
        Reservasi r = null;
        if (b != null && b.getTersedia() > 0) {
            r = antrean.ambilPertama(kodeBuku);
            if (r != null) {
                disetujui.addLast(r);
            }
        }
        return r;
    }

    /** Jika buku ini sudah disetujui untuk anggota lain, hasilnya false. */
    public boolean bolehPinjam(String kodeBuku, String idAnggota) {
        String pemilik = cariPemilik(kodeBuku);
        return pemilik == null || pemilik.equals(idAnggota);
    }

    /** F.S.: reservasi yang disetujui untuk anggota dan buku ini dihapus. */
    public void selesaiDisetujui(String kodeBuku, String idAnggota) {
        Reservasi cocok = null;
        int i = 0;
        while (i < disetujui.size()) {
            Reservasi r = disetujui.get(i);
            if (cocok == null && r.getKodeBuku().equals(kodeBuku) && r.getIdAnggota().equals(idAnggota)) {
                cocok = r;
            }
            i++;
        }
        if (cocok != null) {
            disetujui.remove(cocok);
        }
    }

    /** Mengembalikan ID anggota pemilik reservasi untuk buku ini, atau null jika tidak ada. */
    private String cariPemilik(String kodeBuku) {
        String pemilik = null;
        int i = 0;
        while (i < disetujui.size()) {
            Reservasi r = disetujui.get(i);
            if (pemilik == null && r.getKodeBuku().equals(kodeBuku)) {
                pemilik = r.getIdAnggota();
            }
            i++;
        }
        return pemilik;
    }
}