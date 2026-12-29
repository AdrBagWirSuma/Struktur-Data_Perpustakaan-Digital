package repository;

import adt.MLL02;
import entitas.Anggota;
import entitas.Peminjaman;
import kontrak.IRepositoryAnggota;

/** Adaptor yang mengimplementasikan IRepositoryAnggota dengan memakai ADT MLL02. */
public class AnggotaMLL implements IRepositoryAnggota {
    private final MLL02 data;

    /** I.S. data terdefinisi. F.S. adaptor siap dipakai. */
    public AnggotaMLL(MLL02 data) {
        this.data = data;
    }

    /** I.S. anggota belum ada. F.S. anggota tersimpan di MLL02. */
    @Override
    public void tambah(Anggota anggota) {
        data.tambahAnggota(anggota);
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan anggota, atau null. */
    @Override
    public Anggota cari(String id) {
        return data.cariAnggota(id);
    }

    /** I.S. id boleh tidak ada. F.S. anggota dan relasinya terhapus. */
    @Override
    public void hapus(String id) {
        data.hapusAnggota(id);
    }

    /** I.S. relasi belum ada. F.S. relasi pinjam tersimpan di MLL02. */
    @Override
    public void catatPinjam(Peminjaman pinjam) {
        data.catatPinjam(pinjam);
    }

    /** I.S. id dan kode boleh tidak ada. F.S. mengembalikan relasi pinjam, atau null. */
    @Override
    public Peminjaman cariPinjam(String idAnggota, String kodeBuku) {
        return data.cariPinjam(idAnggota, kodeBuku);
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan jumlah buku yang dipinjam anggota tersebut. */
    @Override
    public int hitungPinjam(String idAnggota) {
        return data.hitungBukuDipinjam(idAnggota);
    }
}
