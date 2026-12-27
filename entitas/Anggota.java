package entitas;

// Induk semua anggota. Aturan pinjam diisi oleh anak kelasnya.
public abstract class Anggota {
    private String id;
    private String nama;

    /** I.S. sembarang. F.S. anggota terbentuk. */
    public Anggota(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan id. */
    public String getId() {
        return id;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan nama. */
    public String getNama() {
        return nama;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan nama jenis anggota. */
    public abstract String getJenis();

    /** I.S. objek terdefinisi. F.S. mengembalikan maksimal buku dipinjam. */
    public abstract int getBatasPinjam();

    /** I.S. objek terdefinisi. F.S. mengembalikan lama pinjam (hari). */
    public abstract int getLamaPinjam();

    /** I.S. objek terdefinisi. F.S. mengembalikan denda per hari (rupiah). */
    public abstract int getDendaPerHari();
}
