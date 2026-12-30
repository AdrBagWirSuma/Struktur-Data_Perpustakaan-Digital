package kontrak;

import entitas.Buku;

public interface IStatistikKatalog {
    /** I.S. pohon boleh kosong. F.S. mengembalikan jumlah node. */
    int jumlah();

    /** I.S. pohon boleh kosong. F.S. mengembalikan tinggi pohon. */
    int tinggi();

    /** I.S. pohon boleh kosong. F.S. mengembalikan buku berkode terkecil, atau null. */
    Buku min();

    /** I.S. pohon boleh kosong. F.S. mengembalikan buku berkode terbesar, atau null. */
    Buku max();

    /** I.S. pohon boleh kosong. F.S. mengembalikan buku urut in-order. */
    Buku[] inOrder();

    /** I.S. pohon boleh kosong. F.S. mengembalikan buku urut pre-order. */
    Buku[] preOrder();

    /** I.S. pohon boleh kosong. F.S. mengembalikan buku urut post-order. */
    Buku[] postOrder();
}
