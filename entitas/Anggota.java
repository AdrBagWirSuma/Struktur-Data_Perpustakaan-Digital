package entitas;

import adt.Keyed;

public class Anggota implements Keyed {
    private final String id;
    private final String nama;
    private final String jenis;

    public Anggota(String id, String nama, String jenis) {
        this.id = id;
        this.nama = nama;
        this.jenis = jenis;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getJenis() { return jenis; }

    @Override
    public String getKey() { return id; }
}
