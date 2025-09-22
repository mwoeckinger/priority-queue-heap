package at.fhooe.swe4.woeckinger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public abstract class PQueueInterfaceTest<T> {

    private PQueue<Integer> queue;

    @BeforeEach
    void setUp() {
        queue = createPQueue();
    }

    protected abstract PQueue<Integer> createPQueue();

    @AfterEach
    void tearDown() {
        queue = null;
    }

    @Test
    void testEmptyHeap() {
        assertTrue(queue.isEmpty());
        assertNull(queue.peek());
        assertThrows(NoSuchElementException.class, queue::dequeue);
    }

    @Test
    void testOneElement() {
        queue.enqueue(42);
        assertFalse(queue.isEmpty());
        assertEquals(42, queue.peek());
        assertEquals(42, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testTwoElementsInOrder() {
        queue.enqueue(10);
        queue.enqueue(20);
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
    }

    @Test
    void testNegatives() {
        queue.enqueue(-10);
        queue.enqueue(-20);
        assertEquals(-20, queue.dequeue());
        assertEquals(-10, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testTwoElementsReverseOrder() {
        queue.enqueue(2);
        queue.enqueue(1);
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertTrue(queue.isEmpty());
    }
    @Test
    void testNegativesReverse() {
        queue.enqueue(-2);
        queue.enqueue(-1);
        assertEquals(-2, queue.dequeue());
        assertEquals(-1, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testEqualPriorityElements() {
        queue.enqueue(5);
        queue.enqueue(5);
        queue.enqueue(5);
        assertEquals(5, queue.dequeue());
        assertEquals(5, queue.dequeue());
        assertEquals(5, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void testRandomOrder() {
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < 1000; i++) values.add(i);
        Collections.shuffle(values);
        for (int v : values) queue.enqueue(v);

        for (int i = 0; i < 1000; i++) {
            assertEquals(i, queue.dequeue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void testPeek() {
        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);

        assertEquals(1, queue.peek());
        assertEquals(1, queue.peek());
        assertEquals(1, queue.dequeue());
    }

    @Test
    void testRandomElementsEnqeueDequeue() {
        int n = 10000;
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            queue.enqueue(rand.nextInt());
        }

        int last = queue.dequeue();
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            assertTrue(current >= last);
            last = current;
        }
    }

    @Test
    void toStringTest() {
        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);
        String expected = "heap: [1, 3, 2]";
        assertEquals(expected, queue.toString());
    }


}