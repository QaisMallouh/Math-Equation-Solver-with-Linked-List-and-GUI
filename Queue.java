

public class Queue {
    LinkedList list;
    public Queue() {
        list = new LinkedList();
    }
    public void enQueue(Object data) {
        list.addLast(data);
    }
    public Object deQueue() {
        if(!isEmpty())
            return list.removeFirst();
        else return null;
    }
    public Object front() {
        if(!isEmpty())
            return list.get(0);
        else return null;
    }
    public int size() {
        return list.size();
    }
    public boolean isEmpty() {
        return size()==0?true:false;
    }
}
