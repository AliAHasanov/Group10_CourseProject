public class Vehicle {
    public final String id;
    public String location;
    public final boolean canRoutine, canEmergency;
    public boolean busy = false;
    public String currentRequestId = null;

    public Vehicle(String id, String location, boolean canRoutine, boolean canEmergency) {
        this.id = id; 
        this.location = location; 
        this.canRoutine = canRoutine; 
        this.canEmergency = canEmergency;
    }
    public boolean eligibleFor(Request.Type t) {
        return t == Request.Type.ROUTINE ? canRoutine : canEmergency;
    }
    @Override public String toString() {
        return id + "[at " + location + " " + (busy ? "busy" : "available") + " R=" + canRoutine + " E=" + canEmergency + "]";
    }
}