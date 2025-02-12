package StackNQueue;

public class Stack {
    private int[] arr;
    int size;
    int top;
    public Stack(int n){
        arr=new int[n];
        size=n;
        top=-1;
    }

    public void push(int n){
        if(top<size-1)
            arr[++top]=n;
        else
            System.out.println(" Stack overflow");
    }

    public void printStack(){
        for(int i:arr){
            System.out.print(i+" ");
        }
        System.out.println();
    }

    public int pop() {
        if(top>-1)
            return arr[top--];
        else{
            System.out.println("Stack underflow");
            return 0;
        }
    }

    public int peek() {
        return arr[top];
    }

}
