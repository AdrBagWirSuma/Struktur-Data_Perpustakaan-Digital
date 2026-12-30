
package repository;

import adt.BST;
import entitas.Buku;
import kontrak.IRepositoryBuku;
import kontrak.IStatistikKatalog;

public class KatalogBST implements IRepositoryBuku,
        IStatistikKatalog {

    private BST bst;

    public KatalogBST() {
        bst = new BST();
    }

    // Menambahkan buku
    @Override
    public void tambah(Buku buku) {
        if (buku != null) {
            bst.insert(buku);
        }
    }

    // Mencari buku berdasarkan kode
    @Override
    public Buku cari(String kode) {
        return bst.search(kode);
    }

    // Menghapus buku berdasarkan kode
    @Override
    public void hapus(String kode) {
        bst.delete(kode);
    }

    // Mengambil semua buku
    @Override
    public Buku[] semua() {
        return bst.inOrder();
    }

    // Mengubah data buku
    public boolean ubah(Buku buku) {
        boolean berhasil = false;

        if (buku != null) {
            Buku lama = bst.search(buku.getKode());

            if (lama != null) {
                bst.delete(buku.getKode());
                bst.insert(buku);
                berhasil = true;
            }
        }

        return berhasil;
    }

    // Mencari buku berdasarkan judul
    public Buku[] cariJudul(String judul) {
        Buku[] data = bst.inOrder();
        Buku[] sementara = new Buku[data.length];
        int jumlahHasil = 0;

        if (judul != null) {
            for (int i = 0; i < data.length; i++) {
                if (data[i].getJudul().toLowerCase()
                        .contains(judul.toLowerCase())) {
                    sementara[jumlahHasil] = data[i];
                    jumlahHasil++;
                }
            }
        }

        Buku[] hasil = new Buku[jumlahHasil];

        for (int i = 0; i < jumlahHasil; i++) {
            hasil[i] = sementara[i];
        }

        return hasil;
    }

    // Mencari buku berdasarkan penulis
    public Buku[] cariPenulis(String penulis) {
        Buku[] data = bst.inOrder();
        Buku[] sementara = new Buku[data.length];
        int jumlahHasil = 0;

        if (penulis != null) {
            for (int i = 0; i < data.length; i++) {
                if (data[i].getPenulis().toLowerCase()
                        .contains(penulis.toLowerCase())) {
                    sementara[jumlahHasil] = data[i];
                    jumlahHasil++;
                }
            }
        }

        Buku[] hasil = new Buku[jumlahHasil];

        for (int i = 0; i < jumlahHasil; i++) {
            hasil[i] = sementara[i];
        }

        return hasil;
    }

    // Menghitung jumlah node
    @Override
    public int jumlah() {
        return bst.jumlahNode();
    }

    // Menghitung tinggi pohon
    @Override
    public int tinggi() {
        return bst.tinggi();
    }

    // Mengambil buku dengan kode terkecil
    @Override
    public Buku min() {
        return bst.minimum();
    }

    // Mengambil buku dengan kode terbesar
    @Override
    public Buku max() {
        return bst.maksimum();
    }

    // Traversal In-Order
    @Override
    public Buku[] inOrder() {
        return bst.inOrder();
    }

    // Traversal Pre-Order
    @Override
    public Buku[] preOrder() {
        return bst.preOrder();
    }

    // Traversal Post-Order
    @Override
    public Buku[] postOrder() {
        return bst.postOrder();
    }
}
