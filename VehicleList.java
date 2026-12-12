public class VehicleList {

    // nested, so it does not clash with the BST's Node class
    public static class Node {
        public Vehicle v;
        public Node next;

        Node(Vehicle v) {
            this.v = v;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public VehicleList() {
        head = null;
        tail = null;
    }

    // --- SEARCH
    // returns true if the ID is NOT in the list
    public boolean lookUp(String target) {
        Node cur = head;

        while (cur != null) {
            if (cur.v.id.equals(target)) return false;
            cur = cur.next;
        }
        return true;
    }

    // returns the vehicle with this ID, or null if there is none
    public Vehicle find(String id) {
        Node cur = head;

        while (cur != null) {
            if (cur.v.id.equals(id)) return cur.v;
            cur = cur.next;
        }
        return null;
    }

    // first node of the list, so the Dispatcher can walk through all vehicles
    public Node first() {
        return head;
    }

    // --- INSERT
    public boolean insert(Vehicle data){
        Node newNode = new Node(data);
        if (head == null){ //edge case
            head = newNode;
            tail = newNode;
        }
        else{
            if (lookUp(data.id)){ //UNIQUE IDs
                tail.next = newNode;
                tail = newNode;
            }
            else return false; // rejected duplicate
        }
        return true;
    }

    public void insertFront(Vehicle data){
        Node newNode = new Node(data);
        if (head == null){ //edge case
            head = newNode;
            tail = newNode;
        }
        else{
            if (lookUp(data.id)){ //UNIQUE IDs
                newNode.next = head;
                head = newNode;}
            // else: rejected duplicate
        }
    }

    public void insertAfter(Vehicle data, String target){
        Node newNode = new Node(data);
        Node cur = head;

        while (cur != null && !cur.v.id.equals(target)){
            cur = cur.next;
        }

        if (cur == null || !lookUp(data.id)){ //target missing, or duplicate ID
            return;
        }

        Node oldNode = cur.next;
        cur.next = newNode;
        newNode.next = oldNode;

        if (cur == tail) { //edge case
        tail = newNode;
        }
    }

    // --- DELETE
    public void deleteEnd(){
        if (head == null) return;
        else if (head.next == null){
            head = null;
            tail = null;
        }
        else {
            Node cur = head;
            while (cur.next != tail) cur = cur.next;
                tail = cur;
                tail.next = null;
        }
    }

    public void deleteFront(){
        if (head == null) return;
        else if (head.next == null){
            head = null;
            tail = null;
        }
        else{ //REWORK
            Node newHead = head.next;
            head = newHead;
        }
    }

    public void remove(String id){
        if (head == null) return;

        Node cur = head;
        Node prev = null;

        while (cur != null && !cur.v.id.equals(id)){
            prev = cur;
            cur = cur.next;
        }

        if (cur == null) return;

        if (prev == null) {
            head = cur.next;
        }
        else {
            prev.next = cur.next;
        }

        if (cur == tail) tail = prev;
    }

    // --- PRINT
    public void printList(){
        Node cur = head;
        while (cur != null){
            System.out.println(cur.v);
            cur = cur.next;
        }
    }
}