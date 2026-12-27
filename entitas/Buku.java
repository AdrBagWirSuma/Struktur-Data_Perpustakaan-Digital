package entitas;

// Data satu judul buku.
public class Buku {
    private String kode;
    private String judul;
    private String penulis;
    private int eksemplar;   // jumlah buku yang dimiliki
    private int tersedia;    // jumlah yang masih di rak
    private int frekuensi;   // berapa kali dipinjam

    /** I.S. eksemplar >= 0. F.S. buku terbentuk, semua eksemplar tersedia. */
    public Buku(String kode, String judul, String penulis, int eksemplar) {
        this.kode = kode;
        this.judul = judul;
        this.penulis = penulis;
        this.eksemplar = eksemplar;
        this.tersedia = eksemplar;
        this.frekuensi = 0;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan kode. */
    public String getKode() {
        return kode;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan judul. */
    public String getJudul() {
        return judul;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan penulis. */
    public String getPenulis() {
        return penulis;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan eksemplar. */
    public int getEksemplar() {
        return eksemplar;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan tersedia. */
    public int getTersedia() {
        return tersedia;
    }

    /** I.S. objek terdefinisi. F.S. mengembalikan frekuensi. */
    public int getFrekuensi() {
        return frekuensi;
    }

    /** I.S. judul lama. F.S. judul diganti. */
    public void setJudul(String judul) {
        this.judul = judul;
    }

    /** I.S. penulis lama. F.S. penulis diganti. */
    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    /** I.S. jumlahBaru >= jumlah yang sedang dipinjam. F.S. eksemplar dan tersedia disesuaikan. */
    public void setEksemplar(int jumlahBaru) {
        int dipinjam = eksemplar - tersedia;
        eksemplar = jumlahBaru;
        tersedia = jumlahBaru - dipinjam;
    }

    /** I.S. tersedia > 0. F.S. tersedia berkurang 1, frekuensi bertambah 1. */
    public void pinjamSatu() {
        tersedia = tersedia - 1;
        frekuensi = frekuensi + 1;
    }

    /** I.S. ada buku yang dipinjam. F.S. tersedia bertambah 1. */
    public void kembalikanSatu() {
        tersedia = tersedia + 1;
    }
}
