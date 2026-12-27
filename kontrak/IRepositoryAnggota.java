package kontrak;

import entitas.Anggota;
import entitas.Buku;

public interface IRepositoryAnggota {
    void tambah(Anggota anggota);
    Anggota cari(String id);
    boolean hapus(String id);
    void catatPinjam(Anggota anggota, Buku buku, String tglPinjam, String tglKembali);
}
