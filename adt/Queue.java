package adt;

/** Antrean FIFO berbasis linked list (head = depan, tail = belakang). Data disimpan sebagai Object. */
public class Queue {
    /** Node dibuat static karena tidak perlu mengakses field milik objek Queue. */
    private static class Node {
        Object data;
        Node next;

        /** I.S. sembarang. F.S. node baru berisi data, next = null. */
        Node(Object data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int jumlah;

    /** I.S. sembarang. F.S. antrean kosong terbentuk. */
    public Queue() {
        head = null;
        tail = null;
        jumlah = 0;
    }

    /** I.S. antrean terdefinisi. F.S. mengembalikan true jika antrean kosong. */
    public boolean isEmpty() {
        return head == null;
    }

    /** I.S. antrean terdefinisi. F.S. mengembalikan banyak elemen. */
    public int size() {
        return jumlah;
    }

    /** I.S. antrean boleh kosong. F.S. data masuk di belakang (seperti insertLast). */
    public void enqueue(Object data) {
        Node nn = new Node(data);
        if (isEmpty()) {
            head = nn;
            tail = nn;
        } else {
            tail.next = nn;
            tail = nn;
        }
        jumlah++;
    }

    /** I.S. antrean boleh kosong. F.S. elemen terdepan keluar dan dikembalikan (seperti deleteFirst), atau null jika kosong. */
    public Object dequeue() {
        Object hasil = null;
        if (!isEmpty()) {
            hasil = head.data;
            if (head == tail) {
                head = null;
                tail = null;
            } else {
                head = head.next;
            }
            jumlah--;
        }
        return hasil;
    }

    /**
     * I.S. antrean boleh kosong, idx sembarang.
     * F.S. mengembalikan elemen ke-idx dari depan (0 = depan) tanpa menghapus,
     *      atau null jika idx di luar batas (idx < 0 atau idx >= size()).
     */
    public Object get(int idx) {
        Object hasil = null;
        if (idx >= 0 && idx < jumlah) {
            Node cur = head;
            int i = 0;
            while (i < idx) {
                cur = cur.next;
                i++;
            }
            hasil = cur.data;
        }
        return hasil;
    }

    /** I.S. antrean boleh kosong. F.S. elemen pertama yang sama dengan data dihapus; mengembalikan true jika ada yang dihapus. */
    public boolean remove(Object data) {
        Node prec = null;
        Node cur = head;
        boolean ketemu = false;
        while (cur != null && !ketemu) {
            if (cur.data.equals(data)) {
                ketemu = true;
            } else {
                prec = cur;
                cur = cur.next;
            }
        }
        if (ketemu) {
            if (cur == head) {
                head = cur.next;
            } else {
                prec.next = cur.next;
            }
            if (cur == tail) {
                tail = prec;
            }
            jumlah--;
        }
        return ketemu;
    }
}
