package test.adt;

import adt.Queue;

/** Tes unit antrean tanpa JUnit. */
public class QueueTest {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue("A");
        q.enqueue("B");
        q.enqueue("C");
        check(q.size() == 3, "size setelah 3 enqueue");
        check("A".equals(q.dequeue()), "FIFO: A keluar dulu");
        check("B".equals(q.dequeue()), "lalu B");
        check(q.size() == 1, "sisa 1 elemen");
        check("C".equals(q.dequeue()), "lalu C");
        check(q.isEmpty(), "antrean kosong");
        check(q.dequeue() == null, "dequeue saat kosong mengembalikan null");
        System.out.println("Selesai.");
    }

    private static void check(boolean kondisi, String nama) {
        System.out.println((kondisi ? "PASS " : "FAIL ") + nama);
    }
}