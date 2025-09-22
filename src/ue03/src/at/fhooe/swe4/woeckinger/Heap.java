package at.fhooe.swe4.woeckinger;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class Heap<T extends Comparable<T>> implements PQueue<T> {

    private final List<T> values = new ArrayList<>();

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
        if(values.isEmpty()) {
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
        sb.append("heap: ").append(values);
        return sb.toString();
    }

    private boolean less(T a, T b) {
        return a.compareTo(b) < 0;
    }

    private static int parent(int i) {
        return (i - 1) / 2;
    }

    private static int left(int i) {
        return 2 * i + 1;
    }

    private static int right(int i) {
        return 2 * i + 2;
    }

    private void upHeap() {
        int i = values.size() - 1;
        T x = values.get(i);
        while (i != 0 && less(x, values.get(parent(i)))) {
            values.set(i, values.get(parent(i)));
            i = parent(i);
        }
        values.set(i, x);
    }

    private void downHeap() {
        assert !values.isEmpty();
        int i = 0;
        T x = values.get(i);
        while (left(i) < values.size()) {
            int indexOfSmallerChild = smallerChild(i);
            if (!less( values.get(indexOfSmallerChild), x)) {
                break;
            }
            values.set(i, values.get(indexOfSmallerChild));
            i = indexOfSmallerChild;
        }
        values.set(i, x);
    }

    private int smallerChild(int i) {
        int indexOfSmallerChild = left(i);
        if (right(i) < values.size() && less(values.get(right(i)),values.get(indexOfSmallerChild))) {
            indexOfSmallerChild = right(i);
        }
        return indexOfSmallerChild;
    }

    private boolean isHeap() {
        int i = 1;
        while (i < values.size()) {
            if (less(values.get(i), values.get(parent(i)))) {
                return false;
            }
            i++;
        }
        return true;
    }


}