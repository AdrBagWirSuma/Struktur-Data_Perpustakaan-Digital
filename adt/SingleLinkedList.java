package adt;

public class SingleLinkedList<T extends Keyed> {

    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private int size;

    public void insertFirst(T data) {
        Node<T> baru = new Node<>(data);
        baru.next = head;
        head = baru;
        size++;
    }

    public void insertLast(T data) {
        Node<T> baru = new Node<>(data);
        if (head == null) {
            head = baru;
        } else {
            Node<T> cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = baru;
        }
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
        Node<T> prev = null;
        Node<T> cur = head;
        while (cur != null && !cur.data.getKey().equals(key)) {
            prev = cur;
            cur = cur.next;
        }
        if (cur == null) {
            return false;
        }
        if (prev == null) {
            head = cur.next;
        } else {
            prev.next = cur.next;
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
