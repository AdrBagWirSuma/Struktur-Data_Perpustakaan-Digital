
package repository;

import adt.BST;
import entitas.Buku;
import kontrak.IStatistikKatalog;
import kontrak.IRepositoryBuku;

public class KatalogBST implements IRepositoryBuku,
        IStatistikKatalog {

    private BST bst;

    public KatalogBST() {
        bst = new BST();
    }

    // Menambahkan buku
    @Override
    public boolean tambah(Buku buku) {
        boolean hasil = false;

        if (buku != null) {
            hasil = bst.insert(buku);
        }

        return hasil;
    }

    // Mencari buku berdasarkan kode
    @Override
    public Buku cari(String kode) {
        return bst.search(kode);
    }

    // Mengubah data buku
    @Override
    public boolean ubah(Buku buku) {
        boolean hasil = false;

        if (buku != null) {
            Buku lama = bst.search(buku.getKode());

            if (lama != null) {
                bst.delete(buku.getKode());
                bst.insert(buku);
                hasil = true;
            }
        }

        return hasil;
    }

    // Menghapus buku
    @Override
    public boolean hapus(String kode) {
        return bst.delete(kode);
    }

    // Mengambil seluruh data buku
    @Override
    public Buku[] semua() {
        return bst.inOrder();
    }

    // Mencari berdasarkan judul
    public Buku[] cariJudul(String judul) {
        Buku[] data = bst.inOrder();
        Buku[] hasil = new Buku[data.length];
        int jumlah = 0;

        for (int i = 0; i < data.length; i++) {
            if (data[i].getJudul().toLowerCase()
                    .contains(judul.toLowerCase())) {
                hasil[jumlah] = data[i];
                jumlah++;
            }
        }

        Buku[] hasilAkhir = new Buku[jumlah];

        for (int i = 0; i < jumlah; i++) {
            hasilAkhir[i] = hasil[i];
        }

        return hasilAkhir;
    }

    // Mencari berdasarkan penulis
    public Buku[] cariPenulis(String penulis) {
        Buku[] data = bst.inOrder();
        Buku[] hasil = new Buku[data.length];
        int jumlah = 0;

        for (int i = 0; i < data.length; i++) {
            if (data[i].getPenulis().toLowerCase()
                    .contains(penulis.toLowerCase())) {
                hasil[jumlah] = data[i];
                jumlah++;
            }
        }

        Buku[] hasilAkhir = new Buku[jumlah];

        for (int i = 0; i < jumlah; i++) {
            hasilAkhir[i] = hasil[i];
        }

        return hasilAkhir;
    }

    // Statistik BST
    @Override
    public int jumlahNode() {
        return bst.jumlahNode();
    }

    @Override
    public int tinggi() {
        return bst.tinggi();
    }

    @Override
    public Buku minimum() {
        return bst.minimum();
    }

    @Override
    public Buku maksimum() {
        return bst.maksimum();
    }

    // Traversal BST
    @Override
    public Buku[] inOrder() {
        return bst.inOrder();
    }

    @Override
    public Buku[] preOrder() {
        return bst.preOrder();
    }

    @Override
    public Buku[] postOrder() {
        return bst.postOrder();
    }
}
