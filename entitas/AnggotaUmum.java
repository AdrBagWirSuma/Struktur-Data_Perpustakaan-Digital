package entitas;

// Anggota Umum: maksimal 3 buku selama 14 hari.
public class AnggotaUmum extends Anggota {
    /** I.S. sembarang. F.S. anggota Umum terbentuk. */
    public AnggotaUmum(String id, String nama) {
        super(id, nama);
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan jenis. */
    @Override
    public String getJenis() {
        return "Umum";
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan batas pinjam. */
    @Override
    public int getBatasPinjam() {
        return 3;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan lama pinjam. */
    @Override
    public int getLamaPinjam() {
        return 14;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan denda per hari. */
    @Override
    public int getDendaPerHari() {
        return 1000;
    }
}
