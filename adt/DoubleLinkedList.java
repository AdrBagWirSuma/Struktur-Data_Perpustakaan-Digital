package adt;

/** ADT double linked list generik. Setiap data harus punya kunci string lewat Keyed. */
public class DoubleLinkedList<T extends Keyed> {

    /** Simpul berisi data dan penunjuk ke simpul sebelum dan sesudahnya. */
    private static class Node<E> {
        E data;
        Node<E> prev;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** I.S. list terdefinisi. F.S. data ditambahkan di akhir list. */
    public void insertLast(T data) {
        Node<T> baru = new Node<>(data);
        if (head == null) {
            head = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
        }
        tail = baru;
        size++;
    }

    /** I.S. list boleh kosong. F.S. mengembalikan data dengan kunci tersebut, atau null jika tidak ada. */
    public T find(String key) {
        Node<T> cur = head;
        while (cur != null && !cur.data.getKey().equals(key)) {
            cur = cur.next;
        }
        return cur == null ? null : cur.data;
    }

    /** I.S. list boleh kosong. F.S. data dengan kunci tersebut dihapus. Mengembalikan true jika ada yang dihapus. */
    public boolean delete(String key) {
        Node<T> cur = head;
        while (cur != null && !cur.data.getKey().equals(key)) {
            cur = cur.next;
        }
        if (cur == null) {
            return false;
        }
        if (cur.prev == null) {
            head = cur.next;
        } else {
            cur.prev.next = cur.next;
        }
        if (cur.next == null) {
            tail = cur.prev;
        } else {
            cur.next.prev = cur.prev;
        }
        size--;
        return true;
    }

    /** I.S. index boleh di luar batas. F.S. mengembalikan data pada index tersebut, atau null jika di luar batas. */
    public T getAt(int index) {
        Node<T> cur = head;
        int i = 0;
        while (cur != null && i < index) {
            cur = cur.next;
            i++;
        }
        return cur == null ? null : cur.data;
    }

    /** I.S. list terdefinisi. F.S. mengembalikan jumlah data di list. */
    public int size() {
        return size;
    }
}
