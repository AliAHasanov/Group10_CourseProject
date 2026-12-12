public class RoutineQueue {
    QNode front;
    QNode rear;
    int size = 0;

    int size() { return size; }
    QNode getFront() { return front; }

    void enqueue(Request request) {
        if (request == null) return;
        enqueue(new QNode(request));
    }

    void enqueue(QNode x) {
        if (x == null) return;
        if (front == null) {
            front = x;
            rear = x;
        } else {
            rear.next = x;
            rear = x;
        }
        size++;
    }

    QNode dequeue(){
        QNode target = front;
        if(front == null){
            return null;
        }
        else if(front==rear){
            front=null;
            rear=null;
        }
        else{
            front=front.next;
        }
        target.next = null;
        size--;
        return target;
    }

    QNode peek(){
        if(front==null){
            return null;
        }
        else{
            return front;
        }
        
    }

    boolean remove(String id) {
        if (id == null || front == null) return false;

        QNode current = front;
        QNode prev = null;

        while (current != null) {
            if (id.equals(current.requestData.id)) {
                if (current == front) front = front.next;
                else prev.next = current.next;
                if (current == rear) rear = prev;
                current.next = null;
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    boolean cancel(String id){
        QNode current=front;
        QNode prev=null;
        if(current==null){
            return false;
        }
        else if(front==rear){
            if(id.equals(front.requestData.id)){
                front.requestData.state = Request.State.CANCELLED;
                front=null;
                rear=null;
                return true;
            }
        }
        else{
                while(current!=null){
                    if(id.equals(current.requestData.id)){
                        current.requestData.state = Request.State.CANCELLED;
                        if(current==front){
                            front=front.next;
                            current.next=null;
                            return true;
                        }
                        else if(current==rear){
                            rear=prev;
                            rear.next=null;
                            return true;
                        }
                        else{
                            prev.next=current.next;
                            current.next=null;
                            return true;
                        }
                    }
                    else{
                        prev=current;
                        current=current.next;
                    }
                }
            }
            return false;
        }
    }
