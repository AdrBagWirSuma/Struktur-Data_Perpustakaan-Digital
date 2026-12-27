package adt;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;

public class MLL02 {
    private final SingleLinkedList<Anggota> parent = new SingleLinkedList<>();
    private final SingleLinkedList<Buku> child = new SingleLinkedList<>();
    private final DoubleLinkedList<Peminjaman> relasi = new DoubleLinkedList<>();

    public void tambahAnggota(Anggota a) {
        parent.insertLast(a);
    }

    public void tambahBuku(Buku b) {
        child.insertFirst(b);
    }

    public void tambahRelasi(Anggota a, Buku b, String tglPinjam, String tglKembali) {
        relasi.insertLast(new Peminjaman(a, b, tglPinjam, tglKembali));
    }

    public Anggota cariAnggota(String id) {
        return parent.find(id);
    }

    public Buku cariBuku(String kode) {
        return child.find(kode);
    }

    public boolean sedangMeminjam(String idAnggota, String kodeBuku) {
        return relasi.find(idAnggota + "|" + kodeBuku) != null;
    }

    public boolean hapusAnggota(String id) {
        boolean ada = parent.delete(id);
        int i = 0;
        while (i < relasi.size()) {
            Peminjaman p = relasi.getAt(i);
            if (p.getAnggota().getKey().equals(id)) {
                relasi.delete(p.getKey());
            } else {
                i++;
            }
        }
        return ada;
    }

    public boolean hapusBuku(String kode) {
        boolean ada = child.delete(kode);
        int i = 0;
        while (i < relasi.size()) {
            Peminjaman p = relasi.getAt(i);
            if (p.getBuku().getKey().equals(kode)) {
                relasi.delete(p.getKey());
            } else {
                i++;
            }
        }
        return ada;
    }

    public boolean hapusRelasi(String idAnggota, String kodeBuku) {
        return relasi.delete(idAnggota + "|" + kodeBuku);
    }

    public int hitungBukuDipinjam(String idAnggota) {
        int jumlah = 0;
        for (int i = 0; i < relasi.size(); i++) {
            if (relasi.getAt(i).getAnggota().getKey().equals(idAnggota)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public int hitungPeminjam(String kodeBuku) {
        int jumlah = 0;
        for (int i = 0; i < relasi.size(); i++) {
            if (relasi.getAt(i).getBuku().getKey().equals(kodeBuku)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public Buku bukuTerfavorit() {
        Buku terbaik = null;
        int terbanyak = -1;
        for (int i = 0; i < child.size(); i++) {
            Buku b = child.getAt(i);
            int jumlah = hitungPeminjam(b.getKey());
            if (jumlah > terbanyak) {
                terbanyak = jumlah;
                terbaik = b;
            }
        }
        return terbaik;
    }

    public void tampilkanRekomendasi(String penulis, String idAnggota) {
        for (int i = 0; i < child.size(); i++) {
            Buku b = child.getAt(i);
            boolean penulisSama = b.getPenulis().equalsIgnoreCase(penulis);
            if (penulisSama && !sedangMeminjam(idAnggota, b.getKode())) {
                System.out.println("  " + b.getKode() + " - " + b.getJudul());
            }
        }
    }

    public void tampilkanAnggota() {
        for (int i = 0; i < parent.size(); i++) {
            Anggota a = parent.getAt(i);
            System.out.println(a.getId() + " " + a.getNama() + " (" + a.getJenis() + ")");
            for (int j = 0; j < relasi.size(); j++) {
                Peminjaman p = relasi.getAt(j);
                if (p.getAnggota().getKey().equals(a.getKey())) {
                    System.out.println("    - " + p.getBuku().getJudul());
                }
            }
        }
    }

    public void tampilkanBuku() {
        for (int i = 0; i < child.size(); i++) {
            Buku b = child.getAt(i);
            System.out.println(b.getKode() + " " + b.getJudul() + " (eksemplar: " + b.getEksemplar() + ")");
            for (int j = 0; j < relasi.size(); j++) {
                Peminjaman p = relasi.getAt(j);
                if (p.getBuku().getKey().equals(b.getKey())) {
                    System.out.println("    - " + p.getAnggota().getNama());
                }
            }
        }
    }
}
