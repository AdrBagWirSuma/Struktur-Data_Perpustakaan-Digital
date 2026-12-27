package adt;

public class Queue {
    class Node {
        Object data;
        Node next;

        Node(Object data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;
    Node tail;
    int jumlah;

    public Queue() {
        head = null;
        tail = null;
        jumlah = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return jumlah;
    }

    // masuk dari belakang (seperti insertLast)
    public void enqueue(Object data) {
        Node nn = new Node(data);
        if (isEmpty()) {
            head = tail = nn;
        } else {
            tail.next = nn;
            tail = nn;
        }
        jumlah++;
    }

    // keluar dari depan (seperti deleteFirst). Mengembalikan null jika kosong.
    public Object dequeue() {
        Object hasil = null;
        if (!isEmpty()) {
            hasil = head.data;
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
            jumlah--;
        }
        return hasil;
    }

    // membaca elemen ke-idx dari depan (0 = depan) tanpa menghapus. I.S.: 0 <= idx < size().
    public Object get(int idx) {
        Node cur = head;
        int i = 0;
        while (i < idx) {
            cur = cur.next;
            i++;
        }
        return cur.data;
    }

    // menghapus elemen pertama yang sama dengan data (seperti delete). Mengembalikan true jika ada yang dihapus.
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
