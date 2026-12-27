package repository;

import adt.Queue;
import entitas.Reservasi;
import kontrak.IAntrean;

/** Adaptor: IAntrean (kontrak Ketua) memakai adt.Queue. Data dari Queue (Object) diubah kembali menjadi Reservasi. */
public class AntreanReservasi implements IAntrean {
    private final Queue antrean;

    /** I.S. sembarang. F.S. antrean reservasi kosong terbentuk. */
    public AntreanReservasi() {
        antrean = new Queue();
    }

    /** I.S. antrean boleh kosong. F.S. reservasi masuk di belakang. */
    @Override
    public void enqueue(Reservasi reservasi) {
        antrean.enqueue(reservasi);
    }

    /** I.S. antrean boleh kosong. F.S. reservasi terdepan keluar dan dikembalikan, atau null. */
    @Override
    public Reservasi dequeue() {
        return (Reservasi) antrean.dequeue();
    }

    /** I.S. antrean boleh kosong. F.S. mengembalikan reservasi terdepan tanpa mengeluarkannya, atau null. */
    @Override
    public Reservasi ambilPertama() {
        return (Reservasi) antrean.get(0);
    }
}
