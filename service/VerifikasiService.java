package service;

import entitas.Peminjaman;
import entitas.Reservasi;
import kontrak.IAntrean;
import kontrak.IRepositoryAnggota;

// Keputusan perpustakawan: perpanjangan dan reservasi.
public class VerifikasiService {
    private IRepositoryAnggota repoAnggota;
    private IAntrean antrean;

    /** I.S. repository dan antrean terdefinisi. F.S. service terbentuk. */
    public VerifikasiService(IRepositoryAnggota repoAnggota, IAntrean antrean) {
        this.repoAnggota = repoAnggota;
        this.antrean = antrean;
    }

    /**
     * I.S. pengajuan boleh ada atau tidak.
     * F.S. jika status MENUNGGU: disetujui (jatuh tempo +7) atau ditolak, hasil true.
     */
    public boolean verifikasiPerpanjangan(String idAnggota, String kodeBuku, boolean setuju) {
        Peminjaman pinjam = repoAnggota.cariPinjam(idAnggota, kodeBuku);
        boolean ada = pinjam != null && pinjam.getStatus() == Peminjaman.Status.MENUNGGU;
        if (ada && setuju) {
            pinjam.setStatus(Peminjaman.Status.DISETUJUI);
            pinjam.perpanjang(7);
        } else if (ada) {
            pinjam.setStatus(Peminjaman.Status.DITOLAK);
        }
        return ada;
    }

    /**
     * I.S. antrean boleh kosong.
     * F.S. jika stok ada dan batas pinjam belum penuh, antrean terdepan keluar dan
     * dikembalikan. Jika tidak, hasil null dan antrean tetap. Pinjaman dibuat di service lain.
     */
    public Reservasi setujuiReservasi() {
        Reservasi depan = antrean.ambilPertama();
        Reservasi hasil = null;
        if (depan != null && depan.getBuku().getTersedia() > 0
                && repoAnggota.hitungPinjam(depan.getAnggota().getId())
                        < depan.getAnggota().getBatasPinjam()) {
            hasil = antrean.dequeue();
        }
        return hasil;
    }

    /** I.S. antrean boleh kosong. F.S. elemen terdepan dibuang dan dikembalikan, atau null. */
    public Reservasi tolakReservasi() {
        return antrean.dequeue();
    }
}
