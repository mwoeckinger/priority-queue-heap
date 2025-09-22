package at.fhooe.swe4.woeckinger;

public class IntHeapTest extends PQueueInterfaceTest {
    protected PQueue<Integer> createPQueue() {
        return new Heap<>();
    }
}
