class Counter{
    int count;
    public synchronized void increment(){      //syncronized is helping to trigger increment by 1 thread at 1 time
        count++;
    }
}

public class RaceCondition {
    public static void main(String[] args) throws InterruptedException {
        Counter cc=new Counter();
        Runnable obj1=()->{
            for(int i=1;i<=10000;i++){
                cc.increment();
            }
        };
        Runnable obj2=()->{
            for(int i=1;i<=10000;i++){
                cc.increment();
            }
        };

        Thread t1=new Thread(obj1);
        Thread t2=new Thread(obj2);

        t1.start();
        t2.start();
        
        t1.join();
        t2.join();
        
        System.out.println(cc.count);
    }
}
