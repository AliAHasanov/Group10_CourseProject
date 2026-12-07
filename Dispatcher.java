import java.util.ArrayList;

//Owns the request registry and keeps the routine queue, emergency heap, vehicle roster and audit log consistent
public class Dispatcher {
    public static class DispatchException extends RuntimeException { 
        public DispatchException(String m){super(m);} 
    }
    
    public interface PackageLookup {
         boolean exists(String packageId); 
        }

    public static class Result {
        public final boolean assigned; 
        public final Request request;
        public final Vehicle vehicle;
        public final Route route; 
        public final String message;

        Result(boolean a, Request r, Vehicle v, Route rt, String m){
            assigned=a;
            request=r;
            vehicle=v;
            route=rt;
            message=m;
        }
    }

    private final Graph graph;
    private final VehicleList vehicles;
    private final RoutineQueue routine = new RoutineQueue();
    private final EmergencyHeap emergency = new EmergencyHeap();
    private final AuditLog log;
    private final PackageLookup packages;      // may be null (skips package-existence check)
    private final ArrayList<Request> registry = new ArrayList<>();
    private int arrivalCounter = 0;

    public Dispatcher(Graph g, VehicleList v, AuditLog log, PackageLookup packages) {
        this.graph = g; 
        this.vehicles = v; 
        this.log = log; 
        this.packages = packages;
    }

    private DispatchException fail(String msg){ 
        log.append("ERROR " + msg);
        return new DispatchException(msg); 
    }

    public Request getRequest(String id){
        for (Request r : registry) if (r.id.equals(id)) return r; 
        return null; 
    }

    public int pendingRoutineCount(){ 
        return routine.size(); 
    }

    public int pendingEmergencyCount() { 
        return emergency.size(); 
    }

    public AuditLog auditLog() { 
        return log; 
    }

    public ArrayList<Request> allRequests() { 
        return new ArrayList<>(registry); 
    }


    // ---------- submit ----------
    public Request submitRoutine(String id, String dest, String packageId) {
        checkNewRequest(id, dest);
        if (packageId == null || packageId.isEmpty()) throw fail("Routine request " + id + " needs a package ID");
        if (packages != null && !packages.exists(packageId)) throw fail("Unknown package ID: " + packageId);
        Request r = new Request(id, dest, ++arrivalCounter, Request.Type.ROUTINE, packageId, 0);
        registry.add(r); 
        routine.enqueue(r);
        log.append("SUBMIT_ROUTINE " + id + " dest=" + dest + " pkg=" + packageId + " arr=" + r.arrival);
        return r;
    }
    public Request submitEmergency(String id, String dest, int urgency) {
        checkNewRequest(id, dest);
        if (urgency < 1 || urgency > 5) throw fail("Urgency must be 1..5 for " + id + " (got " + urgency + ")");
        Request r = new Request(id, dest, ++arrivalCounter, Request.Type.EMERGENCY, null, urgency);
        registry.add(r); 
        emergency.insert(r);
        log.append("SUBMIT_EMERGENCY " + id + " dest=" + dest + " urg=" + urgency + " arr=" + r.arrival);
        return r;
    }
    private void checkNewRequest(String id, String dest) {
        if (id == null || id.isEmpty()) throw fail("Request ID must not be empty");
        if (getRequest(id) != null) throw fail("Duplicate request ID: " + id);
        if (!graph.hasVertex(dest)) throw fail("Unknown destination vertex: " + dest);
    }
}