package StackNQueue;

public class Queue {
    int[] arr;
    int r,f,size;
    public Queue(int i) {
        arr=new int[i];
        f=r=-1;
        size=i;
    }

    public boolean isEmpty(){
        return f==-1;
    }

    public boolean isFull(){
        return (r+1)%size==f;
    }

    public int peek(){
        return arr[f];
    }

    public void printQueue(){
        if(isEmpty()){
            System.out.println("Queue is empty..");
        }
        else{
            int n=f;
            while(n!=r){
                System.out.print(arr[n]+" ");
                n=(n+1)%size;
            }
            System.out.println(arr[r]);
        }
    }

    public void enqueue(int val){
        if(isFull()){
            System.out.println("Queue is Full. Can't insert.");
        }
        else{
            if(f==-1)
                f=0;
            r=(r+1)%size;
            arr[r]=val;
            System.out.println("Inserted successfully.. "+ val);
        }
    }

    public int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is Empty..");
        }else{
            int n=arr[f];
            f=(f+1)%size;
            System.out.println("Deleted successfully.. "+ n);
            return n;
        }
        return 0;
    }

































    // private int[] queue;
    // private int front, rear, size;

    // // Constructor to initialize the queue
    // public Queue(int size) {
    //     this.size = size;
    //     queue = new int[size];
    //     front = -1;
    //     rear = -1;
    // }

    // // Check if the queue is empty
    // public boolean isEmpty() {
    //     return front == -1;
    // }

    // // Check if the queue is full
    // public boolean isFull() {
    //     return (rear + 1) % size == front;
    // }

    // // Enqueue operation to add element to the queue
    // public void enqueue(int value) {
    //     if (isFull()) {
    //         System.out.println("Queue is full! Cannot enqueue.");
    //     } else {
    //         if (front == -1) {  // If queue is empty
    //             front = 0;
    //         }
    //         rear = (rear + 1) % size;
    //         queue[rear] = value;
    //         System.out.println("Enqueued " + value);
    //     }
    // }

    // // Dequeue operation to remove element from the queue
    // public void dequeue() {
    //     if (isEmpty()) {
    //         System.out.println("Queue is empty! Cannot dequeue.");
    //     } else {
    //         int dequeuedValue = queue[front];
    //         if (front == rear) {  // Only one element was in the queue
    //             front = rear = -1;
    //         } else {
    //             front = (front + 1) % size;
    //         }
    //         System.out.println("Dequeued " + dequeuedValue);
    //     }
    // }

    // // Peek operation to view the front element
    // public void peek() {
    //     if (isEmpty()) {
    //         System.out.println("Queue is empty!");
    //     } else {
    //         System.out.println("Front element is " + queue[front]);
    //     }
    // }

    // // Display the elements in the queue
    // public void display() {
    //     if (isEmpty()) {
    //         System.out.println("Queue is empty!");
    //     } else {
    //         int i = front;
    //         System.out.print("Queue elements: ");
    //         while (i != rear) {
    //             System.out.print(queue[i] + " ");
    //             i = (i + 1) % size;
    //         }
    //         System.out.println(queue[rear]);
    //     }
    // }
    
}
