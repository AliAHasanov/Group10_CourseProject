public class Graph {
    private static class EdgeNode {
        int neighbor; // index of the building at the other end
        int weight;
        EdgeNode next;

        EdgeNode(int neighbor, int weight, EdgeNode next) {
            this.neighbor = neighbor;
            this.weight = weight;
            this.next = next;
        }
    }

    public static class RouteResult {
        public final boolean reachable;// route exists
        public final int cost;
        public final String[] path;// building names in order

        RouteResult(boolean reachable, int cost, String[] path) {
            this.reachable = reachable;
            this.cost = cost;
            this.path = path;
        }

        @Override
        public String toString() {
            if (!reachable) {
                return "UNREACHABLE";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < path.length; i++) {
                if (i > 0) sb.append("-");
                sb.append(path[i]);
            }
            sb.append(" (cost ").append(cost).append(")");
            return sb.toString();
        }
    }
    //--GRAPH DATA
    private static final int INFINITY = Integer.MAX_VALUE; //

    private String[] names;
    private EdgeNode[] adjacency;
    private int buildingCount;

    public Graph() {
        names = new String[8];
        adjacency = new EdgeNode[8];
        buildingCount = 0;
    }

    //--BUILDINGS
    public int indexOf(String name) {
        for (int i = 0; i < buildingCount; i++) {
            if (names[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }

    public boolean hasBuilding(String name) {
        return indexOf(name) != -1;
    }

    public void addBuilding(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Building name must not be empty");
        }
        if (hasBuilding(name)) {
            throw new IllegalArgumentException("Duplicate building: " + name);
        }
        if (buildingCount == names.length) {
            grow();   //if arrays are full make them twice big
        }
        names[buildingCount] = name;
        adjacency[buildingCount] = null;   // no roads yet
        buildingCount++;
    }

    // make both arrays twice as big and copy the old content over
    private void grow() {
        String[] newNames = new String[names.length * 2];
        EdgeNode[] newAdj = new EdgeNode[adjacency.length * 2];
        for (int i = 0; i < buildingCount; i++) {
            newNames[i] = names[i];
            newAdj[i] = adjacency[i];
        }
        names = newNames;
        adjacency = newAdj;
    }

    public int getBuildingCount() {
        return buildingCount;
    }

    //--ROADS

    public void addRoad(String a, String b, int weight) {
        if (weight < 0) {
            //refuse negative weight
            throw new IllegalArgumentException("Negative weight not allowed: " + weight);
        }
        int ia = indexOf(a);
        int ib = indexOf(b);
        if (ia == -1) {
            throw new IllegalArgumentException("Unknown building: " + a);
        }
        if (ib == -1) {
            throw new IllegalArgumentException("Unknown building: " + b);
        }
        if (ia == ib) {
            throw new IllegalArgumentException("A road cannot start and end at the same building: " + a);
        }

        //store the road in both chains.
        adjacency[ia] = new EdgeNode(ib, weight, adjacency[ia]);
        adjacency[ib] = new EdgeNode(ia, weight, adjacency[ib]);
    }

    //---DIJKSTRA
    public RouteResult shortestPath(String from, String to) {
        int start = indexOf(from);
        int end = indexOf(to);
        if (start == -1) {
            throw new IllegalArgumentException("Unknown building: " + from);
        }
        if (end == -1) {
            throw new IllegalArgumentException("Unknown building: " + to);
        }

        int[] distance = new int[buildingCount];
        int[] previous = new int[buildingCount];
        boolean[] visited = new boolean[buildingCount];
        for (int i = 0; i < buildingCount; i++) {
            distance[i] = INFINITY;
            previous[i] = -1;
            visited[i] = false;
        }
        distance[start] = 0;

        while (true) {
            // find the unvisited building with the smallest distance.
            int current = -1;
            for (int i = 0; i < buildingCount; i++) {
                if (!visited[i] && distance[i] != INFINITY) {
                    if (current == -1 || distance[i] < distance[current]) {
                        current = i;
                    }
                }
            }

            if (current == -1) {
                break;
            }

            visited[current] = true;

            if (current == end) {
                break;
            }

            //relax every road that leaves this building.
            EdgeNode road = adjacency[current];
            while (road != null) {
                int neighbor = road.neighbor;
                if (!visited[neighbor]) {
                    int newCost = distance[current] + road.weight;
                    if (newCost < distance[neighbor]) {
                        distance[neighbor] = newCost;// found a cheaper way
                        previous[neighbor] = current;
                    }
                }
                road = road.next;
            }
        }

        // return "unreachable" instead of crashing if there is no route
        if (distance[end] == INFINITY) {
            return new RouteResult(false, 0, new String[0]);
        }

        return new RouteResult(true, distance[end], buildPath(previous, start, end));
    }

    //BACKWARDS
    private String[] buildPath(int[] previous, int start, int end) {
        // First count how many buildings are on the path.
        int length = 0;
        int step = end;
        while (step != -1) {
            length++;
            step = previous[step];
        }

        // Fill the array from the BACK to the front. That does the
        // "reverse" for us, so we do not need a second pass.
        String[] path = new String[length];
        step = end;
        for (int i = length - 1; i >= 0; i--) {
            path[i] = names[step];
            step = previous[step];
        }
        return path;
    }
    
    //--BFS
    public boolean isReachable(String from, String to) {
        int start = indexOf(from);
        int end = indexOf(to);
        if (start == -1 || end == -1) {
            return false;
        }

        boolean[] seen = new boolean[buildingCount];
        int[] queue = new int[buildingCount];   // each building enters at most once
        int head = 0;   // next place to read from
        int tail = 0;   // next place to write to

        queue[tail++] = start;
        seen[start] = true;

        while (head < tail) {
            int current = queue[head++];
            if (current == end) {
                return true;
            }
            EdgeNode road = adjacency[current];
            while (road != null) {
                if (!seen[road.neighbor]) {
                    seen[road.neighbor] = true;
                    queue[tail++] = road.neighbor;
                }
                road = road.next;
            }
        }
        return false;
    }

    /*
    public static void main(String[] args) {
        Graph g = new Graph();
        g.addBuilding("A");
        g.addBuilding("B");
        g.addBuilding("C");
        g.addBuilding("D");
        g.addBuilding("Z");               // Z has no roads -> unreachable
        g.addRoad("A", "B", 2);
        g.addRoad("B", "C", 3);
        g.addRoad("C", "D", 2);
        g.addRoad("A", "D", 10);          // a longer direct road, should NOT be chosen

        System.out.println("A -> D : " + g.shortestPath("A", "D"));   // A-B-C-D (cost 7)
        System.out.println("D -> A : " + g.shortestPath("D", "A"));   // D-C-B-A (cost 7)
        System.out.println("A -> A : " + g.shortestPath("A", "A"));   // A (cost 0)
        System.out.println("A -> Z : " + g.shortestPath("A", "Z"));   // UNREACHABLE
        System.out.println("reachable A,Z? " + g.isReachable("A", "Z")); // false
        System.out.println("reachable A,D? " + g.isReachable("A", "D")); // true

        try {
            g.addRoad("A", "B", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            g.addRoad("A", "Q", 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            g.addBuilding("A");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }*/
}