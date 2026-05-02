public class LinkedList {
    private Node head;
    int num=0;

    public LinkedList() {
        this.head = null;
    }

    public LinkedList(Object data) {
        this.head = new Node(data);
    }



    public boolean addFirst(Object data) {
        if(head==null){
            head = new Node(data);
            num++;
            return true;
        }
        Node newNode = new Node(data);
        newNode.setNext(head);
        head = newNode;
        num++;
        return true;

    }

    public boolean addLast(Object data) {
        if(head==null){
            head = new Node(data);
            num++;
            return true;
        }
        Node w = new Node(data);
        Node temp = head;
        while(temp.getNext()!=null){
            temp = temp.getNext();

        }
        temp.setNext(w);
        num++;
        return true;

    }
    public boolean addByIndex(int index, Object data) {
        if(head==null){
            return false;
        }
        Node temp = head;
        Node newNode = new Node(data);
        while (index > 0&&temp!=null) {
            temp = temp.getNext();
            index--;
        }
        if(index!=0){
            return false;
        }
        newNode.setNext(temp.getNext());
        temp.setNext(newNode);
        num++;
        return true;
    }
    public Object removeFirst() {
        if(head==null){
            return false;
        }
        Node temp = head;
        head = head.getNext();
        num--;
        return temp.getData();
    }
    public Object removeLast() {
        if(head==null){
            return false;
        }
        Node temp = head;
        while (temp.getNext().getNext()!=null) {
            temp = temp.getNext();
        }
        Node tD=temp.getNext();
        temp.setNext(null);
        return tD.getData();
    }
    public Object removeByIndex(int index, Object data) {
        if(head==null||index<0){
            return null;
        }
        Node temp = head;
        Node temppre=null;
        while (index>0&&temp!=null) {
            temppre = temp;
            temp = temp.getNext();
            index--;
        }
        if(index!=0){
            return null;
        }
        temppre.setNext(temp.getNext());
        return temppre.getData();
    }
    public int size() {
        return num;
    }

    public Object get(int index) {
        Node temp = head;
        while (index>0&&temp!=null) {
            temp = temp.getNext();
            index--;
        }
        if(index!=0){
            return null;
        }
        return temp.getData();
    }
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.getData() + " -> ");
            temp = temp.getNext();
        }
        System.out.println("null");
    }
    public boolean set(int index, Object data) {
        Node temp = head;
        while (index > 0 && temp != null) {
            temp = temp.getNext();
            index--;
        }
        if (temp == null) {
            return false; 
        }
        temp.setData(data);
        return true;
    }



}
