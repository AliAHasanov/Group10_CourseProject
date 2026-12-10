class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class VehicleList {

    private Node head;
    private Node tail;

    public VehicleList() {
        head = null;
        tail = null;
    }

    // (no destructor: Java's garbage collector frees unreachable nodes)

    // --- SEARCH
    // returns true if the value is NOT in the list (same meaning as the C++ version)
    public boolean lookUp(int target) {
        Node cur = head;

        while (cur != null) {
            if (cur.data == target) return false;
            cur = cur.next;
        }
        return true;
    }

    // --- INSERT
    public void insertEnd(int data){
        Node newNode = new Node(data);
        if (head == null){ //edge case
            head = newNode;
            tail = newNode;
        }
        else{
            if (lookUp(data)){ //UNIQUE VALUES
                tail.next = newNode;
                tail = newNode;
            }
            // else: rejected duplicate, newNode is simply dropped (GC frees it)
        }
    }

    public void insertFront(int data){
        Node newNode = new Node(data);
        if (head == null){ //edge case
            head = newNode;
            tail = newNode;
        }
        else{
            if (lookUp(data)){ //UNIQUE VALUES
                newNode.next = head;
                head = newNode;}
            // else: rejected duplicate, newNode is simply dropped (GC frees it)
        }
    }

    public void insertAfter(int data, int target){
        Node newNode = new Node(data);
        Node cur = head;

        while (cur != null && cur.data != target){
            cur = cur.next;
        }

        if (cur == null || !lookUp(data)){ //target missing, or duplicate value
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

    public void deleteNode(int data){
        if (head == null) return;

        Node cur = head;
        Node prev = null;

        while (cur != null && cur.data != data){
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
            System.out.print(cur.data + " ");
            cur = cur.next;
        }
    }
}
