package repository;

import adt.Queue;
import entitas.Reservasi;
import kontrak.IAntrean;

/** Adaptor: IAntrean memakai adt.Queue. Data dari Queue (Object) diubah kembali menjadi Reservasi. */
public class AntreanReservasi implements IAntrean {
    private final Queue antrean = new Queue();

    public void enqueue(Reservasi r) {
        antrean.enqueue(r);
    }

    public Reservasi dequeue() {
        return (Reservasi) antrean.dequeue();
    }

    public boolean isEmpty() {
        return antrean.isEmpty();
    }

    // mengambil reservasi paling depan untuk buku ini, lalu menghapusnya dari antrean
    public Reservasi ambilPertama(String kodeBuku) {
        Reservasi hasil = cariPertama(kodeBuku);
        if (hasil != null) {
            antrean.remove(hasil);
        }
        return hasil;
    }

    public int jumlahUntukBuku(String kodeBuku) {
        int hitung = 0;
        int i = 0;
        while (i < antrean.size()) {
            Reservasi r = (Reservasi) antrean.get(i);
            if (r.getKodeBuku().equals(kodeBuku)) {
                hitung++;
            }
            i++;
        }
        return hitung;
    }

    // mencari reservasi pertama untuk buku ini tanpa menghapusnya
    private Reservasi cariPertama(String kodeBuku) {
        Reservasi hasil = null;
        int i = 0;
        while (i < antrean.size() && hasil == null) {
            Reservasi r = (Reservasi) antrean.get(i);
            if (r.getKodeBuku().equals(kodeBuku)) {
                hasil = r;
            } else {
                i++;
            }
        }
        return hasil;
    }
}