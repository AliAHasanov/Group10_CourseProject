public class RoutineQueue {
    QNode front;
    QNode rear;

    void enqueue(QNode x){
        if(front==null){
            front=x;
            rear=x;
        }
        else{ //O(n) rn but could be O(1)?? idk come back here later
            rear=rear.next;
            rear=x;
        }
    }

    QNode dequeue(){
        QNode target=front;
        if(front==null){
            return null;
        }
        else if(front==rear){
            front=null;
            rear=null;
            return target;
        }
        else{
            front=front.next;
            return target;
        }
    }

    QNode peek(){
        if(front==null){
            return null;
        }
        else{
            return front;
        }
        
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
