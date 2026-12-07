//A routine or emergency request (might need change)
public class Request {
    public enum Type { ROUTINE, EMERGENCY }
    public enum State { PENDING, ASSIGNED, COMPLETED, CANCELLED }

    public final String id;
    public final String destination;
    public final int arrival;          // arrival sequence number (assigned by Dispatcher)
    public final Type type;
    public final String packageId;     // routine only (null for emergency)
    public final int urgency;          // emergency only: 1..5 (0 for routine)
    public State state = State.PENDING;
    public String assignedVehicleId = null;

    public Request(String id, String destination, int arrival, Type type, String packageId, int urgency) {
        this.id = id; 
        this.destination = destination; 
        this.arrival = arrival;
        this.type = type; 
        this.packageId = packageId; 
        this.urgency = urgency;
    }
    @Override public String toString() {
        return id + "[" + type + " dest=" + destination + " arr=" + arrival + (type == Type.EMERGENCY ? " urg=" + urgency : " pkg=" + packageId) + " " + state + (assignedVehicleId != null ? " veh=" + assignedVehicleId : "") + "]";
    }
}