// package Projects.skeleton-sp25.proj1b.src.deque;

// proj1b/src/deque/ArrayDeque61B.java
package deque;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class ArrayDeque61B<T> implements Deque61B<T>, Iterable<T> {

    private T[] items;
    private int size;
    private int nextFirst;
    private int nextLast;

    private static final int MIN_CAPACITY = 8;

    @SuppressWarnings("unchecked")
    public ArrayDeque61B() {
        items = (T[]) new Object[MIN_CAPACITY];
        size = 0;
        nextFirst = 0;
        nextLast = 1;
    }

    private int minusOne(int i) {
        return Math.floorMod(i - 1, items.length);
    }

    private int plusOne(int i) {
        return Math.floorMod(i + 1, items.length);
    }

    private int firstIndex() {
        return plusOne(nextFirst);
    }

    private int lastIndex() {
        return minusOne(nextLast);
    }

    private boolean isFull() {
        return size == items.length;
    }

    private void resize(int capacity) {
        @SuppressWarnings("unchecked")
        T[] newItems = (T[]) new Object[capacity];

        for (int i = 0; i < size; i += 1) {
            newItems[i] = get(i);
        }

        items = newItems;
        nextFirst = capacity - 1;
        nextLast = size;
    }

    private void maybeResizeUp() {
        if (isFull()) {
            resize(items.length * 2);
        }
    }

    private void maybeResizeDown() {
        if (items.length >= 16 && size <= items.length / 4) {
            int newCap = Math.max(MIN_CAPACITY, items.length / 2);
            resize(newCap);
        }
    }

    @Override
    public void addFirst(T x) {
        maybeResizeUp();
        items[nextFirst] = x;
        nextFirst = minusOne(nextFirst);
        size += 1;
    }

    @Override
    public void addLast(T x) {
        maybeResizeUp();
        items[nextLast] = x;
        nextLast = plusOne(nextLast);
        size += 1;
    }

    @Override
    public List<T> toList() {
        List<T> out = new ArrayList<>();
        for (int i = 0; i < size; i += 1) {
            out.add(get(i));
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
        if (size == 0) {
            return null;
        }

        int idx = firstIndex();
        T val = items[idx];
        items[idx] = null;

        nextFirst = idx;
        size -= 1;
        maybeResizeDown();
        return val;
    }

    @Override
    public T removeLast() {
        if (size == 0) {
            return null;
        }

        int idx = lastIndex();
        T val = items[idx];
        items[idx] = null;

        nextLast = idx;
        size -= 1;
        maybeResizeDown();
        return val;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        int physical = Math.floorMod(firstIndex() + index, items.length);
        return items[physical];
    }

    @Override
    public T getRecursive(int index) {
        throw new UnsupportedOperationException("No need to implement getRecursive for proj 1b");
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int pos = 0;

            @Override
            public boolean hasNext() {
                return pos < size;
            }

            @Override
            public T next() {
                T v = get(pos);
                pos += 1;
                return v;
            }
        };
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Deque61B<?> o)) {
            return false;
        }
        if (this.size() != o.size()) {
            return false;
        }
        for (int i = 0; i < this.size(); i += 1) {
            if (!Objects.equals(this.get(i), o.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return toList().toString();
    }

    public static void main(String[] args) {
        ArrayDeque61B<Integer> d = new ArrayDeque61B<>();
        for (int i = 0; i < 20; i += 1)
            d.addLast(i);
        System.out.println(d.toList());
        System.out.println(Maximizer61B.max(d));
        for (int i = 0; i < 18; i += 1)
            d.removeFirst();
        System.out.println(d.toList());
    }
}
