package kontrak;

import entitas.Anggota;
import entitas.Peminjaman;

// Kontrak data anggota dan relasi pinjamnya.
public interface IRepositoryAnggota {
    /** I.S. ID belum ada. F.S. anggota tersimpan. */
    void tambah(Anggota anggota);

    /** I.S. data boleh kosong. F.S. mengembalikan anggota, atau null. */
    Anggota cari(String id);

    /** I.S. anggota boleh tidak ada. F.S. anggota dan relasinya terhapus. */
    void hapus(String id);

    /** I.S. relasi belum ada. F.S. relasi pinjam tersimpan. */
    void catatPinjam(Peminjaman pinjam);

    /** I.S. data boleh kosong. F.S. mengembalikan relasi, atau null. */
    Peminjaman cariPinjam(String idAnggota, String kodeBuku);

    /** I.S. data boleh kosong. F.S. mengembalikan jumlah buku yang dipinjam anggota. */
    int hitungPinjam(String idAnggota);
}
