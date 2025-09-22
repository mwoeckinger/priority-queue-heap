package at.fhooe.swe4.woeckinger;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class DHeap<T extends Comparable<T>> implements PQueue<T> {

    private final List<T> values = new ArrayList<>();
    private final int d;

    public DHeap(int d) {
        if (d < 2) throw new IllegalArgumentException("d must be at least 2");
        this.d = d;
    }

    public DHeap() {
        d = 2;
    }

    @Override
    public boolean isEmpty() {
        return values.isEmpty();
    }

    @Override
    public T peek() {
        return isEmpty() ? null : values.get(0);
    }

    @Override
    public void enqueue(T value) {
        assert isHeap();
        values.add(value);
        upHeap();
    }

    @Override
    public T dequeue() {
        assert isHeap();
        if (values.isEmpty()) {
            throw new NoSuchElementException("cannot dequeue from empty queue");
        }
        T top = values.get(0);
        int last = values.size() - 1;
        values.set(0, values.get(last));
        values.remove(last);
        if (!values.isEmpty()) {
            downHeap();
        }
        assert isHeap();
        return top;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("heap: ").append((values));
        return sb.toString();
    }

    private boolean less(T a, T b) {
        return a.compareTo(b) < 0;
    }

    private int parent(int i) {
        return (i - 1) / d;
    }

    private int child(int i, int j) {
        return d * i + j + 1;
    }

    private void upHeap() {
        int i = values.size() - 1;
        T x = values.get(i);
        while (i > 0 && less(x, values.get(parent(i)))) {
            values.set(i, values.get(parent(i)));
            i = parent(i);
        }
        values.set(i, x);
    }

    private void downHeap() {
        assert !values.isEmpty();
        int i = 0;
        T x = values.get(i);
        int minChild = smallerChild(i);
        while (minChild != -1 && less(values.get(minChild), x)) {
            values.set(i, values.get(minChild));
            i = minChild;
            minChild = smallerChild(i);
        }
        values.set(i, x);
    }

    private int smallerChild(int i) {
        int firstChild = child(i, 0);
        if (firstChild >= values.size()) return -1;

        int min = firstChild;
        for (int j = 1; j < d; j++) {
            int c = child(i, j);
            if (c < values.size() && less(values.get(c), values.get(min))) {
                min = c;
            }
        }
        return min;
    }

    private boolean isHeap() {
        for (int i = 1; i < values.size(); i++) {
            if (less(values.get(i), values.get(parent(i)))) {
                return false;
            }
        }
        return true;
    }
}