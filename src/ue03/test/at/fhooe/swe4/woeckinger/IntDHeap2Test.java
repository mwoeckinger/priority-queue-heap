package at.fhooe.swe4.woeckinger;

public class IntDHeap2Test extends PQueueInterfaceTest {
    protected PQueue<Integer> createPQueue() {
        return new DHeap<>(2);
    }
}
