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
        
    }
}
