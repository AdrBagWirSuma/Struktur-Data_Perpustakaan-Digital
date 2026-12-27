package entitas;

// Anggota Premium: maksimal 5 buku selama 21 hari.
public class AnggotaPremium extends Anggota {
    /** I.S. sembarang. F.S. anggota Premium terbentuk. */
    public AnggotaPremium(String id, String nama) {
        super(id, nama);
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan jenis. */
    @Override
    public String getJenis() {
        return "Premium";
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan batas pinjam. */
    @Override
    public int getBatasPinjam() {
        return 5;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan lama pinjam. */
    @Override
    public int getLamaPinjam() {
        return 21;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan denda per hari. */
    @Override
    public int getDendaPerHari() {
        return 1000;
    }
}
