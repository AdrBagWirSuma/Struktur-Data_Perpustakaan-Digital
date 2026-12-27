package entitas;

// Satu elemen antrean reservasi.
public class Reservasi {
    private Anggota anggota;
    private Buku buku;
    private int hariDaftar;

    /** I.S. anggota dan buku terdefinisi. F.S. reservasi terbentuk. */
    public Reservasi(Anggota anggota, Buku buku, int hariDaftar) {
        this.anggota = anggota;
        this.buku = buku;
        this.hariDaftar = hariDaftar;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan anggota. */
    public Anggota getAnggota() {
        return anggota;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan buku. */
    public Buku getBuku() {
        return buku;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan hariDaftar. */
    public int getHariDaftar() {
        return hariDaftar;
    }
}
