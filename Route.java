import java.util.List;

//Result of a shortest-path query
public class Route {
    public final boolean reachable;
    public final List<String> path;  // null if unreachable
    public final int cost;           // -1 if unreachable
    public Route(boolean reachable, List<String> path, int cost) {
        this.reachable = reachable; 
        this.path = path; 
        this.cost = cost;
    }
    @Override public String toString() {
        return reachable ? String.join("-", path) + " cost=" + cost : "UNREACHABLE";
    }
}