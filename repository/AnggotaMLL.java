package repository;

import adt.MLL02;
import entitas.Anggota;
import entitas.Buku;
import kontrak.IRepositoryAnggota;

public class AnggotaMLL implements IRepositoryAnggota {
    private final MLL02 data;

    public AnggotaMLL(MLL02 data) {
        this.data = data;
    }

    @Override
    public void tambah(Anggota anggota) {
        data.tambahAnggota(anggota);
    }

    @Override
    public Anggota cari(String id) {
        return data.cariAnggota(id);
    }

    @Override
    public boolean hapus(String id) {
        return data.hapusAnggota(id);
    }

    @Override
    public void catatPinjam(Anggota anggota, Buku buku, String tglPinjam, String tglKembali) {
        data.tambahRelasi(anggota, buku, tglPinjam, tglKembali);
    }
}
