package adt;

import entitas.Anggota;
import entitas.Buku;
import entitas.Peminjaman;

/**
 * ADT MLL-02: parent (anggota) dan child (buku) di single linked list, relasi aktif dan riwayat di double linked list.
 * Child list disediakan sesuai syarat MLL-02. Data buku yang dipakai aplikasi tetap di katalog BST (KatalogBST).
 */
public class MLL02 {
    private final SingleLinkedList<AnggotaEntri> parent = new SingleLinkedList<>();
    private final SingleLinkedList<BukuEntri> child = new SingleLinkedList<>();
    private final DoubleLinkedList<PeminjamanEntri> relasi = new DoubleLinkedList<>();
    private final DoubleLinkedList<PeminjamanEntri> riwayat = new DoubleLinkedList<>();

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

    /** I.S. id boleh tidak ada. F.S. anggota beserta seluruh relasi dan riwayatnya terhapus. Mengembalikan true jika anggota ada. */
    public boolean hapusAnggota(String id) {
        boolean ada = parent.delete(id);
        hapusDari(relasi, true, id);
        hapusDari(riwayat, true, id);
        return ada;
    }

    /** I.S. kode boleh tidak ada. F.S. buku beserta seluruh relasi dan riwayatnya terhapus. Mengembalikan true jika buku ada. */
    public boolean hapusBuku(String kode) {
        boolean ada = child.delete(kode);
        hapusDari(relasi, false, kode);
        hapusDari(riwayat, false, kode);
        return ada;
    }

    /** I.S. daftar boleh kosong. F.S. setiap relasi yang cocok dengan nilai (id anggota jika dariAnggota, kode buku jika tidak) terhapus. */
    private static void hapusDari(DoubleLinkedList<PeminjamanEntri> daftar, boolean dariAnggota, String nilai) {
        int i = 0;
        while (i < daftar.size()) {
            Peminjaman p = daftar.getAt(i).pinjam;
            String cocok = dariAnggota ? p.getAnggota().getId() : p.getBuku().getKode();
            if (cocok.equals(nilai)) {
                daftar.delete(kunci(p));
            } else {
                i++;
            }
        }
    }

    /** I.S. id dan kode boleh tidak ada. F.S. jika relasi ada, relasi itu dipindah dari daftar aktif ke riwayat. Mengembalikan true jika dipindah. */
    public boolean pindahKeRiwayat(String idAnggota, String kodeBuku) {
        Peminjaman p = cariPinjam(idAnggota, kodeBuku);
        if (p == null) {
            return false;
        }
        relasi.delete(kunci(p));
        riwayat.insertLast(new PeminjamanEntri(p));
        return true;
    }

    /** I.S. id boleh tidak ada. F.S. mengembalikan riwayat pinjaman anggota tersebut dalam array (bisa kosong). */
    public Peminjaman[] riwayatAnggota(String idAnggota) {
        int jumlah = 0;
        for (int i = 0; i < riwayat.size(); i++) {
            if (riwayat.getAt(i).pinjam.getAnggota().getId().equals(idAnggota)) {
                jumlah++;
            }
        }
        Peminjaman[] hasil = new Peminjaman[jumlah];
        int n = 0;
        for (int i = 0; i < riwayat.size(); i++) {
            Peminjaman p = riwayat.getAt(i).pinjam;
            if (p.getAnggota().getId().equals(idAnggota)) {
                hasil[n] = p;
                n++;
            }
        }
        return hasil;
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
