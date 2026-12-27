package service;

import entitas.Peminjaman;

// Tugasnya satu: menghitung keterlambatan dan denda.
public class DendaService {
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
}
