package at.fhooe.swe4.woeckinger;

public class IntDHeap16Test extends PQueueInterfaceTest {
    protected PQueue<Integer> createPQueue() {
        return new DHeap<>(16);
    }
}
