public class LogNode {
    int eventNo;
    String desc; //description
    LogNode next;
    LogNode prev;

    public LogNode(int eventNo, String desc){
        this.eventNo=eventNo;
        this.desc=desc;
    }
}
