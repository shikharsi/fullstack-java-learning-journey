package StackNQueue;

public class QueueMain {
    public static void main(String[] args) {
        Queue queue=new Queue(5);

        queue.dequeue();
        queue.enqueue(10);
        queue.enqueue(30);
        queue.enqueue(20);
        queue.enqueue(10);
        queue.enqueue(30);
        queue.enqueue(20);
        System.out.println(queue.peek());
        queue.dequeue();
        queue.enqueue(66);
        
        queue.printQueue();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        queue.enqueue(30);
        queue.enqueue(20);
        queue.enqueue(10);
        queue.enqueue(30);
        queue.printQueue();
    }
}
