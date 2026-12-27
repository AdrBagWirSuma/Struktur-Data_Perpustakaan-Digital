package kontrak;

import entitas.Buku;

// Kontrak penyimpanan buku.
public interface IRepositoryBuku {
    /** I.S. kode belum ada. F.S. buku tersimpan. */
    void tambah(Buku buku);

    /** I.S. data boleh kosong. F.S. mengembalikan buku, atau null jika tidak ada. */
    Buku cari(String kode);

    /** I.S. buku boleh tidak ada. F.S. buku dengan kode itu terhapus. */
    void hapus(String kode);

    /** I.S. data boleh kosong. F.S. mengembalikan semua buku. */
    Buku[] semua();
}
