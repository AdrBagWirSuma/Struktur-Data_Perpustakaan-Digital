package test.adt;

import adt.MLL02;
import entitas.AnggotaPremium;
import entitas.AnggotaUmum;
import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;

/** Tes unit MLL-02 tanpa JUnit. Jalankan dengan: java test.adt.MLL02Test */
public class MLL02Test {

    /** I.S. -. F.S. seluruh pengecekan MLL-02 dijalankan dan hasilnya tercetak. */
    public static void main(String[] args) {
        MLL02 m = new MLL02();
        Anggota a1 = new AnggotaUmum("A1", "Sari");
        Anggota a2 = new AnggotaPremium("A2", "Budi");
        Buku b1 = new Buku("B1", "Struktur Data", "Wirth", 2);
        Buku b2 = new Buku("B2", "Algoritma", "Cormen", 1);
        Buku b3 = new Buku("B3", "Java Dasar", "Wirth", 1);

        m.tambahAnggota(a1);
        m.tambahAnggota(a2);
        m.tambahBuku(b1);
        m.tambahBuku(b2);
        m.tambahBuku(b3);
        Peminjaman p1 = new Peminjaman(a1, b1, 1);
        m.catatPinjam(p1);
        m.catatPinjam(new Peminjaman(a1, b2, 1));
        m.catatPinjam(new Peminjaman(a2, b1, 2));

        check("cari anggota", m.cariAnggota("A2") == a2);
        check("cari buku tidak ada", m.cariBuku("XX") == null);
        check("cari pinjam mengembalikan objek yang sama", m.cariPinjam("A1", "B1") == p1);
        check("tidak sedang meminjam", m.cariPinjam("A2", "B2") == null);
        check("hitung buku dipinjam A1 = 2", m.hitungBukuDipinjam("A1") == 2);
        check("hitung peminjam B1 = 2", m.hitungPeminjam("B1") == 2);
        check("pindah ke riwayat", m.pindahKeRiwayat("A1", "B2") && m.cariPinjam("A1", "B2") == null && m.riwayatAnggota("A1").length == 1);
        check("riwayat tidak dihitung sebagai pinjaman aktif", m.hitungBukuDipinjam("A1") == 1);
        check("hapus relasi", m.hapusRelasi("A2", "B1") && m.cariPinjam("A2", "B1") == null);
        check("hapus anggota ikut hapus relasi", m.hapusAnggota("A1") && m.hitungBukuDipinjam("A1") == 0);
        check("hapus anggota ikut hapus riwayat", m.riwayatAnggota("A1").length == 0);
        check("hapus buku ikut hapus relasi", m.hapusBuku("B1") && m.hitungPeminjam("B1") == 0);
        check("hapus anggota tidak ada", !m.hapusAnggota("ZZ"));

        System.out.println("Semua uji MLL02 lulus.");
    }

    /** I.S. kondisi terdefinisi. F.S. mencetak OK jika benar; melempar pengecualian jika salah. */
    private static void check(String nama, boolean kondisi) {
        if (!kondisi) {
            throw new IllegalStateException("GAGAL: " + nama);
        }
        System.out.println("OK  " + nama);
    }
}
