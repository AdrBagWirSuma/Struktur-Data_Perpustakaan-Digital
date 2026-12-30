package entitas;

// Isi satu node relasi: siapa meminjam buku apa. Tanggal berupa nomor hari.
public class Peminjaman {
    public enum Status { BELUM_DIAJUKAN, MENUNGGU, DISETUJUI, DITOLAK }

    private Anggota anggota;
    private Buku buku;
    private int hariPinjam;
    private int jatuhTempo;
    private Status status;   // status perpanjangan

    /** I.S. anggota dan buku terdefinisi. F.S. jatuh tempo = hari pinjam + lama pinjam. */
    public Peminjaman(Anggota anggota, Buku buku, int hariPinjam) {
        this.anggota = anggota;
        this.buku = buku;
        this.hariPinjam = hariPinjam;
        this.jatuhTempo = hariPinjam + anggota.getLamaPinjam();
        this.status = Status.BELUM_DIAJUKAN;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan anggota. */
    public Anggota getAnggota() {
        return anggota;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan buku. */
    public Buku getBuku() {
        return buku;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan hariPinjam. */
    public int getHariPinjam() {
        return hariPinjam;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan jatuhTempo. */
    public int getJatuhTempo() {
        return jatuhTempo;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan status. */
    public Status getStatus() {
        return status;
    }

    /** I.S. status lama. F.S. status diganti. */
    public void setStatus(Status status) {
        this.status = status;
    }

    /** I.S. jatuh tempo lama. F.S. jatuh tempo mundur sebanyak tambahan hari. */
    public void perpanjang(int tambahan) {
        jatuhTempo = jatuhTempo + tambahan;
    }
}
