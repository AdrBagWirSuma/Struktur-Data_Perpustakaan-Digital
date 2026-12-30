package service;

import entitas.Peminjaman;
import java.util.Arrays;
import kontrak.IRepositoryAnggota;

// Tugasnya menghitung keterlambatan, denda, dan daftar pinjaman yang terlambat.
public class DendaService {
    private final IRepositoryAnggota repoAnggota;

    /** I.S. sembarang. F.S. service terbentuk tanpa repository (hanya hitung denda per pinjaman). */
    public DendaService() {
        this(null);
    }

    /** I.S. repoAnggota terdefinisi. F.S. service siap menghitung denda dan mencari keterlambatan. */
    public DendaService(IRepositoryAnggota repoAnggota) {
        this.repoAnggota = repoAnggota;
    }

    /** I.S. peminjaman terdefinisi. F.S. mengembalikan hari terlambat (minimal 0). */
    public int hariTerlambat(Peminjaman pinjam, int hariIni) {
        int terlambat = hariIni - pinjam.getJatuhTempo();
        if (terlambat < 0) {
            terlambat = 0;
        }
        return terlambat;
    }

    /** I.S. peminjaman terdefinisi. F.S. mengembalikan denda dalam rupiah. */
    public int hitungDenda(Peminjaman pinjam, int hariIni) {
        return hariTerlambat(pinjam, hariIni) * pinjam.getAnggota().getDendaPerHari();
    }

    /** I.S. repoAnggota terdefinisi. F.S. mengembalikan semua pinjaman yang melewati jatuh tempo pada hariIni. */
    public Peminjaman[] daftarTerlambat(int hariIni) {
        if (repoAnggota == null) {
            return new Peminjaman[0];
        }
        Peminjaman[] semua = repoAnggota.semuaPinjaman();
        Peminjaman[] sementara = new Peminjaman[semua.length];
        int jumlah = 0;
        for (int i = 0; i < semua.length; i++) {
            if (hariTerlambat(semua[i], hariIni) > 0) {
                sementara[jumlah] = semua[i];
                jumlah++;
            }
        }
        return Arrays.copyOf(sementara, jumlah);
    }
}
