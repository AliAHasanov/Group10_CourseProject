public class AuditLog {
    LogNode head;
    LogNode tail;
    int nextEventNo=1;

    void append(String desc){
        LogNode current=new LogNode(nextEventNo, desc);
        if(head==null){
            head=current;
            tail=current;
        }
        else{
            tail.next=current;
            current.prev=tail;
            tail=current;            
        }
        nextEventNo++;
    }

    void display(){
        LogNode current=head;
        if(current==null){
            return;
        }
        else{
            while(current!=null){
                System.out.println("Event number: " + current.eventNo + " " + "Event description: " + current.desc);
                current=current.next;

            }
        }
    }
}
