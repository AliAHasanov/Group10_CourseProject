import java.util.ArrayList;

public class EmergencyHeap {
    private ArrayList<Request> heap = new ArrayList<>();

    public EmergencyHeap() {
        this.heap = new ArrayList<>();
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int leftChild(int i) {
        return 2 * i + 1;
    }

    private int rightChild(int i) {
        return 2 * i + 2;
    }
    private void swap(int i, int j) {
        Request temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public boolean outranks(Request a, Request b) {
        if (a.urgency != b.urgency) {
            return a.urgency > b.urgency;
        }
        return a.arrival < b.arrival;
    }
}
