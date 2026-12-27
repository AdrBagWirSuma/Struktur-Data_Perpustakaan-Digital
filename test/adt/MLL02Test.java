package test.adt;

import adt.MLL02;
import entitas.Anggota;
import entitas.Buku;

public class MLL02Test {

    public static void main(String[] args) {
        MLL02 m = new MLL02();
        Anggota a1 = new Anggota("A1", "Sari", "Umum");
        Anggota a2 = new Anggota("A2", "Budi", "Premium");
        Buku b1 = new Buku("B1", "Struktur Data", "Wirth", 2);
        Buku b2 = new Buku("B2", "Algoritma", "Cormen", 1);
        Buku b3 = new Buku("B3", "Java Dasar", "Wirth", 1);

        m.tambahAnggota(a1);
        m.tambahAnggota(a2);
        m.tambahBuku(b1);
        m.tambahBuku(b2);
        m.tambahBuku(b3);
        m.tambahRelasi(a1, b1, "2026-12-01", "2026-12-15");
        m.tambahRelasi(a1, b2, "2026-12-01", "2026-12-15");
        m.tambahRelasi(a2, b1, "2026-12-02", "2026-12-16");

        check("cari anggota", m.cariAnggota("A2") == a2);
        check("cari buku tidak ada", m.cariBuku("XX") == null);
        check("sedang meminjam", m.sedangMeminjam("A1", "B1"));
        check("tidak sedang meminjam", !m.sedangMeminjam("A2", "B2"));
        check("hitung buku dipinjam A1 = 2", m.hitungBukuDipinjam("A1") == 2);
        check("hitung peminjam B1 = 2", m.hitungPeminjam("B1") == 2);
        check("buku terfavorit = B1", m.bukuTerfavorit() == b1);
        check("hapus relasi", m.hapusRelasi("A2", "B1") && !m.sedangMeminjam("A2", "B1"));
        check("hapus anggota ikut hapus relasi", m.hapusAnggota("A1") && m.hitungBukuDipinjam("A1") == 0);
        check("hapus buku ikut hapus relasi", m.hapusBuku("B1") && m.hitungPeminjam("B1") == 0);
        check("hapus anggota tidak ada", !m.hapusAnggota("ZZ"));

        System.out.println("Semua uji MLL02 lulus.");
    }

    private static void check(String nama, boolean kondisi) {
        if (!kondisi) {
            throw new IllegalStateException("GAGAL: " + nama);
        }
        System.out.println("OK  " + nama);
    }
}
