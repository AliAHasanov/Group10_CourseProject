import java.util.ArrayList;

public class EmergencyHeap {
    private ArrayList<Request> heap = new ArrayList<>();
    //constructor for the heap
    public EmergencyHeap() {
        this.heap = new ArrayList<>();
    }
    //parent, left child, right child
    private int parent(int i) {
        return (i - 1) / 2;
    }

    private int leftChild(int i) {
        return 2 * i + 1;
    }

    private int rightChild(int i) {
        return 2 * i + 2;
    }
    //till here

    //swap method
    private void swap(int i, int j) {
        Request temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    //if one request has a higher priority, they will be ranked higher
    private boolean outranks(Request a, Request b) {
        if (a.urgency != b.urgency) {
            return a.urgency > b.urgency;
        }
        return a.arrival < b.arrival;
    }
    //siftUp and siftDown methods to keep the priority
    private void siftUp(int i) {
        while (i > 0){
            int p = parent(i);
            if (outranks(heap.get(i), heap.get(p))) {
                swap(i, p);
                i = p;
            } else {
                break;
            }
        }
    }

    private void siftDown(int i) {
        int n = heap.size();
        while (leftChild(i) < n) {
            int best = leftChild(i);
            int r = rightChild(i);
            if (r < n && outranks(heap.get(r), heap.get(best))) {
                best = r;
            }
            if (outranks(heap.get(best), heap.get(i))) {
                swap(i, best);
                i = best;
            } else {
                break;
            }
        }
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public Request peek() {
        if(heap.isEmpty()) return null;
        return heap.get(0);
    }

    public void insert(Request request) {
        if (request == null) {
            return;
        }
        heap.add(request);
        siftUp(heap.size() - 1);
    }

    public Request extractMax() {
        if (heap.isEmpty()) return null;
        Request top = heap.get(0);
        Request last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return top;
    }

    public boolean remove (String targetId) {
        if (targetId == null) return false;

        int index = -1;

        for (int i = 0; i < heap.size(); i++) {
            if (heap.get(i).id.equals(targetId)) {
                index = i;
                break;
            }
        }

        if (index == -1) return false;
        
        Request last = heap.remove(heap.size() - 1);
        if (index < heap.size()) {
            heap.set(index, last);
            siftUp(index);
            siftDown(index);
        }
        return true;

    }
    
}
