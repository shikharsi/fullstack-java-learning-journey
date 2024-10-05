class A{
    public void show(){
        System.out.println("In Show..");
    }

    class B{
        public void config(){
            System.out.println("In Config..");
        } 
    }

    static class C{
        public void check(){
            System.out.println("In Check..");
        } 
    }
}


//Anonymus class
class Anonymus{
    public void show(){
        System.out.println("In Class Show..");
    }
}


// Use of Abstract and Anonymus together
abstract class test{
    public abstract void config();
}

public class InnerClass {
    public static void main(String[] args) {
        A obj=new A();
        obj.show();
        A.B obj1=obj.new B();
        obj1.config();
        A.C obj2=new A.C();
        obj2.check();


        //Anonymus
        Anonymus ob=new Anonymus(){
            public void show(){
                System.out.println("In Anonymus Show..");
            }
        };
        ob.show();


        // Use of Abstract and Anonymus together
        test t=new test(){
            public void config() {
                System.out.println("In Anonymus config...");
            }
        };
        t.config();
    }
}
