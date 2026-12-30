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

    @Override
    public void tambah(Buku buku) {
        if (buku != null) {
            bst.insert(buku);
        }
    }

    @Override
    public Buku cari(String kode) {
        return bst.search(kode);
    }

    @Override
    public void hapus(String kode) {
        bst.delete(kode);
    }

    @Override
    public Buku[] semua() {
        return bst.inOrder();
    }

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

    @Override
    public int jumlah() {
        return bst.jumlahNode();
    }

    @Override
    public int tinggi() {
        return bst.tinggi();
    }

    @Override
    public Buku min() {
        return bst.minimum();
    }

    @Override
    public Buku max() {
        return bst.maksimum();
    }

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
