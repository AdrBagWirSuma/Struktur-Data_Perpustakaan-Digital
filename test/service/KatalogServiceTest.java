package test.service;

import adt.MLL02;
import entitas.Anggota;
import entitas.AnggotaPremium;
import entitas.AnggotaUmum;
import entitas.Buku;
import repository.AnggotaMLL;
import repository.AntreanReservasi;
import repository.KatalogBST;
import service.Hasil;
import service.KatalogService;
import service.PeminjamanService;

public class KatalogServiceTest {

    public static void main(String[] args) {
        KatalogBST katalog = new KatalogBST();
        AnggotaMLL repoAnggota = new AnggotaMLL(new MLL02());
        PeminjamanService pinjam = new PeminjamanService(katalog, repoAnggota, new AntreanReservasi());
        KatalogService service = new KatalogService(katalog, repoAnggota);

        check("katalog kosong tanpa terfavorit", service.bukuTerfavorit() == null);

        Buku b1 = new Buku("B1", "Struktur Data", "Wirth", 2);
        Buku b2 = new Buku("B2", "Algoritma", "Cormen", 1);
        Buku b3 = new Buku("B3", "Java Dasar", "Wirth", 1);
        katalog.tambah(b1);
        katalog.tambah(b2);
        katalog.tambah(b3);
        Anggota a1 = new AnggotaUmum("A1", "Sari");
        Anggota a2 = new AnggotaPremium("A2", "Budi");
        repoAnggota.tambah(a1);
        repoAnggota.tambah(a2);

        check("pinjam A1 B1", pinjam.pinjam("A1", "B1", 1).equals(Hasil.SUKSES));
        check("pinjam A2 B1", pinjam.pinjam("A2", "B1", 1).equals(Hasil.SUKSES));
        check("pinjam A1 B3", pinjam.pinjam("A1", "B3", 1).equals(Hasil.SUKSES));

        check("buku terfavorit = B1 (dipinjam 2 kali)", service.bukuTerfavorit() == b1);
        Buku[] rekA2 = service.rekomendasi("B1", "A2");
        check("rekomendasi B1 untuk A2 = [B3]", rekA2.length == 1 && rekA2[0] == b3);
        check("rekomendasi B1 untuk A1 kosong (B3 sudah dipinjam)", service.rekomendasi("B1", "A1").length == 0);
        check("rekomendasi buku tidak ada kosong", service.rekomendasi("XX", "A2").length == 0);
        Buku[] rekPenulisA2 = service.rekomendasiPenulis("wirth", "A2");
        check("rekomendasi penulis Wirth untuk A2 = [B3]", rekPenulisA2.length == 1 && rekPenulisA2[0] == b3);

        System.out.println("Semua uji KatalogService lulus.");
    }

    private static void check(String nama, boolean kondisi) {
        if (!kondisi) {
            throw new IllegalStateException("GAGAL: " + nama);
        }
        System.out.println("OK  " + nama);
    }
}
