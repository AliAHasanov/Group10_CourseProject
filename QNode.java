public class QNode {
    Request requestData;
    QNode next;
    
    public QNode(Request requestData){
        this.requestData=requestData;
    }
}
