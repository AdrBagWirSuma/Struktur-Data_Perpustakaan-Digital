package service;

import adt.SingleLinkedList;
import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;
import kontrak.IRepositoryAnggota;
import kontrak.IRepositoryBuku;

/** Transaksi pinjam, kembali, perpanjangan, dan data peminjam. */
public class PeminjamanService {
    private final IRepositoryBuku katalog;
    private final IRepositoryAnggota anggota;
    private final ReservasiService.Aturan reservasi;

    public PeminjamanService(IRepositoryBuku katalog, IRepositoryAnggota anggota, ReservasiService.Aturan reservasi) {
        this.katalog = katalog;
        this.anggota = anggota;
        this.reservasi = reservasi;
    }

    public Anggota cariAnggota(String id) {
        return anggota.cari(id);
    }

    /** Mengembalikan Hasil.SUKSES atau alasan gagal. */
    public String pinjam(String idAnggota, String kodeBuku, int hariIni) {
        Anggota a = anggota.cari(idAnggota);
        Buku b = katalog.cari(kodeBuku);
        String pesan = cekSyaratPinjam(a, b, idAnggota, kodeBuku);
        if (pesan.equals(Hasil.SUKSES)) {
            b.pinjamSatu();
            anggota.catatPinjam(new Peminjaman(a, b, hariIni, hariIni + a.getLamaPinjam()));
            reservasi.selesaiDisetujui(kodeBuku, idAnggota);
        }
        return pesan;
    }

    /** Semua syarat dicek berurutan. Pesan pertama yang gagal yang dikembalikan. */
    private String cekSyaratPinjam(Anggota a, Buku b, String idAnggota, String kodeBuku) {
        String pesan = Hasil.SUKSES;
        if (a == null) {
            pesan = "Anggota tidak ditemukan.";
        } else if (b == null) {
            pesan = "Buku tidak ditemukan.";
        } else if (anggota.cariPinjamanAktif(idAnggota, kodeBuku) != null) {
            pesan = "Anda sudah meminjam buku ini.";
        } else if (hitungPinjamAktif(idAnggota) >= a.getMaksPinjam()) {
            pesan = "Batas pinjam tercapai (maks " + a.getMaksPinjam() + " buku).";
        } else if (b.getTersedia() == 0) {
            pesan = "Buku habis. Silakan masuk antrean reservasi.";
        } else if (!reservasi.bolehPinjam(kodeBuku, idAnggota)) {
            pesan = "Buku ini diprioritaskan untuk anggota lain di antrean.";
        }
        return pesan;
    }

    /** Mengembalikan pinjaman yang dikembalikan, atau null jika tidak ada pinjaman aktif. */
    public Peminjaman kembalikan(String idAnggota, String kodeBuku, int hariIni) {
        Peminjaman p = anggota.cariPinjamanAktif(idAnggota, kodeBuku);
        if (p != null) {
            p.getBuku().kembalikanSatu();
            p.tandaiKembali(hariIni);
        }
        return p;
    }

    public String ajukanPerpanjangan(String idAnggota, String kodeBuku) {
        Peminjaman p = anggota.cariPinjamanAktif(idAnggota, kodeBuku);
        String pesan = Hasil.SUKSES;
        if (p == null) {
            pesan = "Tidak ada pinjaman aktif untuk buku ini.";
        } else if (!p.getStatusPerpanjangan().equals(Peminjaman.PERP_NONE)) {
            pesan = "Perpanjangan untuk pinjaman ini sudah pernah diajukan.";
        } else {
            p.setStatusPerpanjangan(Peminjaman.PERP_MENUNGGU);
        }
        return pesan;
    }

    public SingleLinkedList<Peminjaman> riwayat(String idAnggota) {
        return anggota.pinjamanAnggota(idAnggota);
    }

    public int hitungPinjamAktif(String idAnggota) {
        SingleLinkedList<Peminjaman> riwayat = anggota.pinjamanAnggota(idAnggota);
        int hitung = 0;
        int i = 0;
        while (i < riwayat.size()) {
            if (riwayat.get(i).isAktif()) {
                hitung++;
            }
            i++;
        }
        return hitung;
    }

    public SingleLinkedList<Peminjaman> daftarTerlambat(int hariIni) {
        SingleLinkedList<Peminjaman> semua = anggota.semuaPinjaman();
        SingleLinkedList<Peminjaman> hasil = new SingleLinkedList<>();
        int i = 0;
        while (i < semua.size()) {
            Peminjaman p = semua.get(i);
            if (p.isAktif() && hariIni > p.getTglJatuhTempo()) {
                hasil.addLast(p);
            }
            i++;
        }
        return hasil;
    }
}