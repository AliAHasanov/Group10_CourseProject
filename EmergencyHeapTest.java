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
}
