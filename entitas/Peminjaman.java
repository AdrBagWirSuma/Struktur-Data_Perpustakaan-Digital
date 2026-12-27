package entitas;

import adt.Keyed;

public class Peminjaman implements Keyed {
    private final Anggota anggota;
    private final Buku buku;
    private final String tglPinjam;
    private final String tglKembali;

    public Peminjaman(Anggota anggota, Buku buku, String tglPinjam, String tglKembali) {
        this.anggota = anggota;
        this.buku = buku;
        this.tglPinjam = tglPinjam;
        this.tglKembali = tglKembali;
    }

    public Anggota getAnggota() { return anggota; }
    public Buku getBuku() { return buku; }
    public String getTglPinjam() { return tglPinjam; }
    public String getTglKembali() { return tglKembali; }

    @Override
    public String getKey() { return anggota.getKey() + "|" + buku.getKey(); }
}
