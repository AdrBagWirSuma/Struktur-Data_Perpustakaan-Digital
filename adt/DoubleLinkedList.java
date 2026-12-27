package adt;

public class DoubleLinkedList<T extends Keyed> {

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

    public T find(String key) {
        Node<T> cur = head;
        while (cur != null && !cur.data.getKey().equals(key)) {
            cur = cur.next;
        }
        return cur == null ? null : cur.data;
    }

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

    public T getAt(int index) {
        Node<T> cur = head;
        int i = 0;
        while (cur != null && i < index) {
            cur = cur.next;
            i++;
        }
        return cur == null ? null : cur.data;
    }

    public int size() {
        return size;
    }
}
