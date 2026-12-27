
package adt;

import entitas.Buku;

public class BST {

    private static class Node {
        Buku info;
        Node left;
        Node right;

        Node(Buku info) {
            this.info = info;
            left = null;
            right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    // Insert buku
    public boolean insert(Buku buku) {
        boolean[] berhasil = {false};
        root = insertRec(root, buku, berhasil);
        return berhasil[0];
    }

    private Node insertRec(Node node, Buku buku,
                           boolean[] berhasil) {
        if (node == null) {
            berhasil[0] = true;
            return new Node(buku);
        }

        int hasil = buku.getKode().compareTo(node.info.getKode());

        if (hasil < 0) {
            node.left = insertRec(node.left, buku, berhasil);
        } else if (hasil > 0) {
            node.right = insertRec(node.right, buku, berhasil);
        }

        return node;
    }

    // Search buku berdasarkan kode
    public Buku search(String kode) {
        return searchRec(root, kode);
    }

    private Buku searchRec(Node node, String kode) {
        if (node == null) {
            return null;
        }

        int hasil = kode.compareTo(node.info.getKode());

        if (hasil == 0) {
            return node.info;
        } else if (hasil < 0) {
            return searchRec(node.left, kode);
        } else {
            return searchRec(node.right, kode);
        }
    }

    // Delete buku
    public boolean delete(String kode) {
        boolean[] berhasil = {false};
        root = deleteRec(root, kode, berhasil);
        return berhasil[0];
    }

    private Node deleteRec(Node node, String kode,
                           boolean[] berhasil) {
        if (node == null) {
            return null;
        }

        int hasil = kode.compareTo(node.info.getKode());

        if (hasil < 0) {
            node.left = deleteRec(node.left, kode, berhasil);
        } else if (hasil > 0) {
            node.right = deleteRec(node.right, kode, berhasil);
        } else {
            berhasil[0] = true;

            // Kasus 1: Tidak memiliki anak
            if (node.left == null && node.right == null) {
                return null;
            }

            // Kasus 2: Memiliki satu anak
            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            // Kasus 3: Memiliki dua anak
            Node pengganti = findMinNode(node.right);
            node.info = pengganti.info;

            node.right = deleteRec(
                node.right,
                pengganti.info.getKode(),
                new boolean[]{false}
            );
        }

        return node;
    }

    // Mencari node terkecil
    private Node findMinNode(Node node) {
        if (node == null || node.left == null) {
            return node;
        }

        return findMinNode(node.left);
    }

    // Minimum
    public Buku minimum() {
        Node node = findMinNode(root);
        Buku hasil = null;

        if (node != null) {
            hasil = node.info;
        }

        return hasil;
    }

    // Maksimum
    public Buku maksimum() {
        Node node = root;

        while (node != null && node.right != null) {
            node = node.right;
        }

        Buku hasil = null;

        if (node != null) {
            hasil = node.info;
        }

        return hasil;
    }

    // Menghitung tinggi pohon
    public int tinggi() {
        return tinggiRec(root);
    }

    private int tinggiRec(Node node) {
        int hasil = 0;

        if (node != null) {
            int kiri = tinggiRec(node.left);
            int kanan = tinggiRec(node.right);

            hasil = 1 + Math.max(kiri, kanan);
        }

        return hasil;
    }

    // Menghitung jumlah node
    public int jumlahNode() {
        return jumlahNodeRec(root);
    }

    private int jumlahNodeRec(Node node) {
        int hasil = 0;

        if (node != null) {
            hasil = 1 + jumlahNodeRec(node.left)
                      + jumlahNodeRec(node.right);
        }

        return hasil;
    }

    // In-Order
    public Buku[] inOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        inOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void inOrderRec(Node node, Buku[] hasil,
                            int[] indeks) {
        if (node != null) {
            inOrderRec(node.left, hasil, indeks);
            hasil[indeks[0]] = node.info;
            indeks[0]++;
            inOrderRec(node.right, hasil, indeks);
        }
    }

    // Pre-Order
    public Buku[] preOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        preOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void preOrderRec(Node node, Buku[] hasil,
                             int[] indeks) {
        if (node != null) {
            hasil[indeks[0]] = node.info;
            indeks[0]++;
            preOrderRec(node.left, hasil, indeks);
            preOrderRec(node.right, hasil, indeks);
        }
    }

    // Post-Order
    public Buku[] postOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        postOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void postOrderRec(Node node, Buku[] hasil,
                              int[] indeks) {
        if (node != null) {
            postOrderRec(node.left, hasil, indeks);
            postOrderRec(node.right, hasil, indeks);
            hasil[indeks[0]] = node.info;
            indeks[0]++;
        }
    }
}

package adt;

import entitas.Buku;

public class BST {

    private static class Node {
        Buku info;
        Node left;
        Node right;

        Node(Buku info) {
            this.info = info;
            left = null;
            right = null;
        }
    }

    private Node root;

    public BST() {
        root = null;
    }

    // Insert buku
    public boolean insert(Buku buku) {
        boolean[] berhasil = {false};
        root = insertRec(root, buku, berhasil);
        return berhasil[0];
    }

    private Node insertRec(Node node, Buku buku,
                           boolean[] berhasil) {
        if (node == null) {
            berhasil[0] = true;
            return new Node(buku);
        }

        int hasil = buku.getKode().compareTo(node.info.getKode());

        if (hasil < 0) {
            node.left = insertRec(node.left, buku, berhasil);
        } else if (hasil > 0) {
            node.right = insertRec(node.right, buku, berhasil);
        }

        return node;
    }

    // Search buku berdasarkan kode
    public Buku search(String kode) {
        return searchRec(root, kode);
    }

    private Buku searchRec(Node node, String kode) {
        if (node == null) {
            return null;
        }

        int hasil = kode.compareTo(node.info.getKode());

        if (hasil == 0) {
            return node.info;
        } else if (hasil < 0) {
            return searchRec(node.left, kode);
        } else {
            return searchRec(node.right, kode);
        }
    }

    // Delete buku
    public boolean delete(String kode) {
        boolean[] berhasil = {false};
        root = deleteRec(root, kode, berhasil);
        return berhasil[0];
    }

    private Node deleteRec(Node node, String kode,
                           boolean[] berhasil) {
        if (node == null) {
            return null;
        }

        int hasil = kode.compareTo(node.info.getKode());

        if (hasil < 0) {
            node.left = deleteRec(node.left, kode, berhasil);
        } else if (hasil > 0) {
            node.right = deleteRec(node.right, kode, berhasil);
        } else {
            berhasil[0] = true;

            // Kasus 1: Tidak memiliki anak
            if (node.left == null && node.right == null) {
                return null;
            }

            // Kasus 2: Memiliki satu anak
            if (node.left == null) {
                return node.right;
            }

            if (node.right == null) {
                return node.left;
            }

            // Kasus 3: Memiliki dua anak
            Node pengganti = findMinNode(node.right);
            node.info = pengganti.info;

            node.right = deleteRec(
                node.right,
                pengganti.info.getKode(),
                new boolean[]{false}
            );
        }

        return node;
    }

    // Mencari node terkecil
    private Node findMinNode(Node node) {
        if (node == null || node.left == null) {
            return node;
        }

        return findMinNode(node.left);
    }

    // Minimum
    public Buku minimum() {
        Node node = findMinNode(root);
        Buku hasil = null;

        if (node != null) {
            hasil = node.info;
        }

        return hasil;
    }

    // Maksimum
    public Buku maksimum() {
        Node node = root;

        while (node != null && node.right != null) {
            node = node.right;
        }

        Buku hasil = null;

        if (node != null) {
            hasil = node.info;
        }

        return hasil;
    }

    // Menghitung tinggi pohon
    public int tinggi() {
        return tinggiRec(root);
    }

    private int tinggiRec(Node node) {
        int hasil = 0;

        if (node != null) {
            int kiri = tinggiRec(node.left);
            int kanan = tinggiRec(node.right);

            hasil = 1 + Math.max(kiri, kanan);
        }

        return hasil;
    }

    // Menghitung jumlah node
    public int jumlahNode() {
        return jumlahNodeRec(root);
    }

    private int jumlahNodeRec(Node node) {
        int hasil = 0;

        if (node != null) {
            hasil = 1 + jumlahNodeRec(node.left)
                      + jumlahNodeRec(node.right);
        }

        return hasil;
    }

    // In-Order
    public Buku[] inOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        inOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void inOrderRec(Node node, Buku[] hasil,
                            int[] indeks) {
        if (node != null) {
            inOrderRec(node.left, hasil, indeks);
            hasil[indeks[0]] = node.info;
            indeks[0]++;
            inOrderRec(node.right, hasil, indeks);
        }
    }

    // Pre-Order
    public Buku[] preOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        preOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void preOrderRec(Node node, Buku[] hasil,
                             int[] indeks) {
        if (node != null) {
            hasil[indeks[0]] = node.info;
            indeks[0]++;
            preOrderRec(node.left, hasil, indeks);
            preOrderRec(node.right, hasil, indeks);
        }
    }

    // Post-Order
    public Buku[] postOrder() {
        Buku[] hasil = new Buku[jumlahNode()];
        int[] indeks = {0};

        postOrderRec(root, hasil, indeks);

        return hasil;
    }

    private void postOrderRec(Node node, Buku[] hasil,
                              int[] indeks) {
        if (node != null) {
            postOrderRec(node.left, hasil, indeks);
            postOrderRec(node.right, hasil, indeks);
            hasil[indeks[0]] = node.info;
            indeks[0]++;
        }
    }
}
