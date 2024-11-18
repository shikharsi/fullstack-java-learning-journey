// class - class  -> extends
// interface - class -> implements
// interface - interface -> extends

interface A{
    int age=25;      ////In interface functions are always static and final
    String name="Shikhar";
    void show();  //In interface functions are always abstract and public
    void config();
}
interface X{
    void run();
}
interface Y extends X{
    void walk();
}

class B implements A,Y{

    public void show() {
        System.out.println("In Show..");
    }

    public void config() {
        System.out.println("In Config..");
    }

    public void run() {
        System.out.println("In run..");
    }

    public void walk() {
        System.out.println("In walk..");
    }

}

public class Interface {
    public static void main(String[] args) {
        A obj;
        obj=new B();
        obj.show();
        obj.config();
        
        Y obj1=new B();   // obj can't access interface Y functions So need to create new
        obj1.walk();
        obj1.run();
        
        System.out.println(A.name);
    }
}
