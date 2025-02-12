package LikedList;
public class LinkedList {
    public static void main(String[] args) {
        Linklist l=new Linklist();

        l.add(6);
        l.add(5);
        l.addFirst(2);
        l.add(9);
        l.add(25);
        l.delete(9);
        l.printList();
    }
}
