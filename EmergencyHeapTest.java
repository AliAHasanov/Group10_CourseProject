import java.util.ArrayList;
public class EmergencyHeapTest {
    private static int passedTests = 0;
    private static int failedTests = 0;

    private static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("passed: " + testName);
            passedTests++;
        } else {
            System.out.println("failed: " + testName);
            failedTests++;
        }
    }
    //testing new emergency request
    private static Request emergency(String id, String dest, int urgency, int arrival) {
        return new Request(id, dest, arrival, Request.Type.EMERGENCY, null, urgency);
    }

    public static void main(String[] args) {
        // 1 - empty heap tests
        EmergencyHeap heap = new EmergencyHeap();

        check("Empty heap is empty or not", heap.isEmpty());
        check("Empty peek returns null", heap.peek() == null);
        check("Empty extractMax returns null", heap.ExtractMax() == null);
        check("Empty remove returns false", !heap.remove("E1"));

        // 2 - single element insert and extract tests
        Request e1 = emergency("E1",  "D", 5, 1);
        heap.insert(e1);

        check("Single element size is 1", heap.size() == 1);
        check("Peeking the single element returns E1", heap.peek().equals(e1));
        check("Extracting the max returns E1 too", heap.ExtractMax().equals(e1));
        check("Heap would be empty after extraction", heap.isEmpty());

        // 3 - equal urgency, FIFO, but different arrival
        heap.insert(emergency("E3", "C", 5, 3));
        heap.insert(emergency("E1", "A", 5, 1));
        heap.insert(emergency("E4", "D", 5, 4));
        heap.insert(emergency("E2", "B", 5, 2));

        check("First element is E1, because of earlier time", heap.ExtractMax().id.equals("E1"));
        check("Second should be E2", heap.ExtractMax().id.equals("E2"));
        check("Third one is E3", heap.ExtractMax().id.equals("E3"));
        check("Last element is going to be E4", heap.ExtractMax().id.equals("E4"));

        // 4 - mixed urgency and times tests
        heap.insert(emergency("E1", "A", 2, 1));
        heap.insert(emergency("E2", "B", 5, 2));
        heap.insert(emergency("E3", "C", 5, 3));
        heap.insert(emergency("E4", "D", 4, 4));
        heap.insert(emergency("E5", "E", 5, 5));

        check("Mixed urgency, first is E2 (u = 5, arr = 2", heap.ExtractMax().id.equals("E2"));
        check("Mixed urgency, second is E3 (u = 5, arr = 3", heap.ExtractMax().id.equals("E3"));
        check("Mixed urgency, third is E5 (u = 5, arr = 5", heap.ExtractMax().id.equals("E5"));
        check("Mixed urgency, the fourth one is E4 (u = 4, arr = 4", heap.ExtractMax().id.equals("E4"));
        check("Mixed urgency, last one is E1 (u = 2, arr = 1", heap.ExtractMax().id.equals("E1"));
        

    }
}
