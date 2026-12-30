package adt;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;

/** ADT MLL-02: parent (anggota) dan child (buku) di single linked list, relasi peminjaman di double linked list. */
public class MLL02 {
    private final SingleLinkedList<AnggotaEntri> parent = new SingleLinkedList<>();
    private final SingleLinkedList<BukuEntri> child = new SingleLinkedList<>();
    private final DoubleLinkedList<PeminjamanEntri> relasi = new DoubleLinkedList<>();

    /** I.S. anggota terdefinisi. F.S. anggota ditambahkan di akhir list parent. */
    public void tambahAnggota(Anggota a) {
        parent.insertLast(new AnggotaEntri(a));
    }

    /** I.S. buku terdefinisi. F.S. buku ditambahkan di awal list child. */
    public void tambahBuku(Buku b) {
        child.insertFirst(new BukuEntri(b));
    }

    /** I.S. peminjaman terdefinisi. F.S. relasi peminjaman ditambahkan di akhir list relasi. */
    public void catatPinjam(Peminjaman p) {
        relasi.insertLast(new PeminjamanEntri(p));
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan anggota dengan id tersebut, atau null. */
    public Anggota cariAnggota(String id) {
        AnggotaEntri e = parent.find(id);
        return e == null ? null : e.anggota;
    }

    /** I.S. kode boleh tidak ada. F.S. mengembalikan buku dengan kode tersebut, atau null. */
    public Buku cariBuku(String kode) {
        BukuEntri e = child.find(kode);
        return e == null ? null : e.buku;
    }

    /** I.S. id dan kode boleh tidak ada. F.S. mengembalikan relasi pinjam tersebut, atau null. */
    public Peminjaman cariPinjam(String idAnggota, String kodeBuku) {
        PeminjamanEntri e = relasi.find(idAnggota + "|" + kodeBuku);
        return e == null ? null : e.pinjam;
    }

    /** I.S. id boleh tidak ada. F.S. anggota beserta seluruh relasinya terhapus. Mengembalikan true jika anggota ada. */
    public boolean hapusAnggota(String id) {
        boolean ada = parent.delete(id);
        int i = 0;
        while (i < relasi.size()) {
            Peminjaman p = relasi.getAt(i).pinjam;
            if (p.getAnggota().getId().equals(id)) {
                relasi.delete(kunci(p));
            } else {
                i++;
            }
        }
        return ada;
    }

    /** I.S. kode boleh tidak ada. F.S. buku beserta seluruh relasinya terhapus. Mengembalikan true jika buku ada. */
    public boolean hapusBuku(String kode) {
        boolean ada = child.delete(kode);
        int i = 0;
        while (i < relasi.size()) {
            Peminjaman p = relasi.getAt(i).pinjam;
            if (p.getBuku().getKode().equals(kode)) {
                relasi.delete(kunci(p));
            } else {
                i++;
            }
        }
        return ada;
    }

    /** I.S. relasi boleh tidak ada. F.S. relasi pinjam tersebut terhapus. Mengembalikan true jika relasi ada. */
    public boolean hapusRelasi(String idAnggota, String kodeBuku) {
        return relasi.delete(idAnggota + "|" + kodeBuku);
    }

    /** I.S. data boleh kosong. F.S. mengembalikan seluruh relasi pinjaman dalam array. */
    public Peminjaman[] semuaPinjaman() {
        Peminjaman[] hasil = new Peminjaman[relasi.size()];
        for (int i = 0; i < relasi.size(); i++) {
            hasil[i] = relasi.getAt(i).pinjam;
        }
        return hasil;
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan jumlah buku yang sedang dipinjam anggota tersebut. */
    public int hitungBukuDipinjam(String idAnggota) {
        int jumlah = 0;
        for (int i = 0; i < relasi.size(); i++) {
            if (relasi.getAt(i).pinjam.getAnggota().getId().equals(idAnggota)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /** I.S. kode boleh tidak ada. F.S. mengembalikan jumlah anggota yang sedang meminjam buku tersebut. */
    public int hitungPeminjam(String kodeBuku) {
        int jumlah = 0;
        for (int i = 0; i < relasi.size(); i++) {
            if (relasi.getAt(i).pinjam.getBuku().getKode().equals(kodeBuku)) {
                jumlah++;
            }
        }
        return jumlah;
    }

    /** I.S. data boleh kosong. F.S. mencetak setiap anggota beserta judul buku yang dipinjamnya. */
    public void tampilkanAnggota() {
        for (int i = 0; i < parent.size(); i++) {
            Anggota a = parent.getAt(i).anggota;
            System.out.println(a.getId() + " " + a.getNama() + " (" + a.getJenis() + ")");
            for (int j = 0; j < relasi.size(); j++) {
                Peminjaman p = relasi.getAt(j).pinjam;
                if (p.getAnggota().getId().equals(a.getId())) {
                    System.out.println("    - " + p.getBuku().getJudul());
                }
            }
        }
    }

    /** I.S. data boleh kosong. F.S. mencetak setiap buku beserta nama peminjamnya. */
    public void tampilkanBuku() {
        for (int i = 0; i < child.size(); i++) {
            Buku b = child.getAt(i).buku;
            System.out.println(b.getKode() + " " + b.getJudul() + " (eksemplar: " + b.getEksemplar() + ")");
            for (int j = 0; j < relasi.size(); j++) {
                Peminjaman p = relasi.getAt(j).pinjam;
                if (p.getBuku().getKode().equals(b.getKode())) {
                    System.out.println("    - " + p.getAnggota().getNama());
                }
            }
        }
    }

    /** I.S. p terdefinisi. F.S. mengembalikan kunci relasi p dengan format id|kode. */
    private static String kunci(Peminjaman p) {
        return p.getAnggota().getId() + "|" + p.getBuku().getKode();
    }

    /** Pembungkus anggota agar bisa disimpan di SingleLinkedList lewat Keyed. */
    private static class AnggotaEntri implements Keyed {
        final Anggota anggota;

        AnggotaEntri(Anggota anggota) {
            this.anggota = anggota;
        }

        /** I.S. entri terdefinisi. F.S. mengembalikan kunci entri. */
        @Override
        public String getKey() {
            return anggota.getId();
        }
    }

    /** Pembungkus buku agar bisa disimpan di SingleLinkedList lewat Keyed. */
    private static class BukuEntri implements Keyed {
        final Buku buku;

        BukuEntri(Buku buku) {
            this.buku = buku;
        }

        /** I.S. entri terdefinisi. F.S. mengembalikan kunci entri. */
        @Override
        public String getKey() {
            return buku.getKode();
        }
    }

    /** Pembungkus relasi pinjam agar bisa disimpan di DoubleLinkedList lewat Keyed. */
    private static class PeminjamanEntri implements Keyed {
        final Peminjaman pinjam;

        PeminjamanEntri(Peminjaman pinjam) {
            this.pinjam = pinjam;
        }

        /** I.S. entri terdefinisi. F.S. mengembalikan kunci entri. */
        @Override
        public String getKey() {
            return kunci(pinjam);
        }
    }
}
