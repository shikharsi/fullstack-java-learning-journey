class A extends Thread{
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("hi");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) { e.printStackTrace();}
        }
    }
}

class B extends Thread{
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("hello");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) { e.printStackTrace();}
        }
    }
}

public class MultipleThread {
    public static void main(String[] args) {
        A obj1=new A();
        B obj2=new B();

        // System.out.println(obj1.getPriority());
        obj2.setPriority(Thread.MAX_PRIORITY);   //10
        obj1.start();
        obj2.start();
    }
}

// in multiple threads we need to extend threads first than we need to call start function which will trigger run...