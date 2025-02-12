package StackNQueue;

public class StackMain {
    public static void main(String[] args) {
        Stack s=new Stack(5);

        s.push(10);
        s.push(19);
        s.push(13);
        s.push(29);
        System.out.println(s.pop());
        s.push(33);
        s.push(11);
        System.out.println(s.peek());

        s.printStack();
    }
}
