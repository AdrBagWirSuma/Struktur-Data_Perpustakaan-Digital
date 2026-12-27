package entitas;

import adt.Keyed;

public class Buku implements Keyed {
    private final String kode;
    private final String judul;
    private final String penulis;
    private int eksemplar;

    public Buku(String kode, String judul, String penulis, int eksemplar) {
        this.kode = kode;
        this.judul = judul;
        this.penulis = penulis;
        this.eksemplar = eksemplar;
    }

    public String getKode() { return kode; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public int getEksemplar() { return eksemplar; }

    @Override
    public String getKey() { return kode; }
}
