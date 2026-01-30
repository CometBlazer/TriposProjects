// package Projects.skeleton-sp25.proj1a.src;
// proj1a/src/LinkedListDeque61B.java

import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T> {

    private class Node {
        private T item;
        private Node next;
        private Node prev;

        private Node(T item, Node next, Node prev) {
            this.item = item;
            this.next = next;
            this.prev = prev;
        }
    }

    private Node sentinel;
    private int size;

    public LinkedListDeque61B() {
        sentinel = new Node(null, null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }

    @Override
    public void addFirst(T x) {
        Node first = sentinel.next;
        Node newNode = new Node(x, first, sentinel);
        sentinel.next = newNode;
        first.prev = newNode;
        size += 1;
    }

    @Override
    public void addLast(T x) {
        Node last = sentinel.prev;
        Node newNode = new Node(x, sentinel, last);
        last.next = newNode;
        sentinel.prev = newNode;
        size += 1;
    }

    @Override
    public List<T> toList() {
        List<T> out = new ArrayList<>();
        Node p = sentinel.next;
        while (p != sentinel) {
            out.add(p.item);
            p = p.next;
        }
        return out;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public T removeFirst() {
        if (size == 0)
            return null;
        Node first = sentinel.next;
        Node second = first.next;

        sentinel.next = second;
        second.prev = sentinel;

        first.next = null;
        first.prev = null;

        size -= 1;
        return first.item;
    }

    @Override
    public T removeLast() {
        if (size == 0)
            return null;
        Node last = sentinel.prev;
        Node secondLast = last.prev;

        sentinel.prev = secondLast;
        secondLast.next = sentinel;

        last.next = null;
        last.prev = null;

        size -= 1;
        return last.item;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size)
            return null;
        Node p = sentinel.next;
        for (int i = 0; i < index; i += 1) {
            p = p.next;
        }
        return p.item;
    }

    @Override
    public T getRecursive(int index) {
        if (index < 0 || index >= size)
            return null;
        return getRecursiveHelper(sentinel.next, index);
    }

    private T getRecursiveHelper(Node node, int index) {
        if (index == 0)
            return node.item;
        return getRecursiveHelper(node.next, index - 1);
    }

    public static void main(String[] args) {
        System.out.println("hello world");
    }
}
