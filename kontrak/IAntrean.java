package kontrak;

import entitas.Reservasi;

// Kontrak antrean reservasi (FIFO).
public interface IAntrean {
    /** I.S. antrean boleh kosong. F.S. reservasi masuk di belakang. */
    void enqueue(Reservasi reservasi);

    /** I.S. antrean boleh kosong. F.S. elemen terdepan keluar dan dikembalikan, atau null. */
    Reservasi dequeue();

    /** I.S. antrean boleh kosong. F.S. mengembalikan elemen terdepan tanpa mengeluarkan, atau null. */
    Reservasi ambilPertama();
}
