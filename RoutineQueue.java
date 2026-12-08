public class RoutineQueue {
    QNode front;
    QNode rear;

    void enqueue(QNode x){
        if(front==null){
            front=x;
            rear=x;
        }
        else{
            QNode current=front;
            while(current.next!=null){
                current=current.next;
            }
            current.next=x;
            rear=x;
        }
    }
}
