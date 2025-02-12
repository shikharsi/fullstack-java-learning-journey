package LikedList;
class Node{
    int data;
    Node next;

    public Node(int data){
        this.data=data;
        next=null;
    }
}
    
    public class Linklist {
        Node head=null;
    
        public void add(int data){
            Node n=new Node(data);
            Node current=head;

            if(head==null)
                head=n;
            else{
                while(current.next!=null){
                    current=current.next;
                }
                current.next=n;
            }
    }

        public void printList() {
            Node current=head;
            while(current!=null){
                System.out.print(current.data+" ");
                current=current.next;
            }
        }

        public void addFirst(int i) {
            Node n1=new Node(i);
            n1.next=head;
            head=n1;
        }

        public void delete(int i) {
            Node current=head;
            while(current!=null && current.next.data!=i){
                current=current.next;
            }
            if(current.next!=null)
                current.next=current.next.next;
        }
}
