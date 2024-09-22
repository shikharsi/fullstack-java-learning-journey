import Package.Human;

//Inheritanse
class Calc{
    public Calc(){
        System.out.println("In calc");
    }

    public Calc(int n){
        System.out.println("In calc int");
    }

    public int add(int a, int b){
        return a+b;
    }

    public int sub(int a, int b){
        return a-b;
    }
}

class AdvCalc extends Calc{
    public AdvCalc(){
        super();
        System.out.println("In Adv");
    }

    public AdvCalc(int n){
        this();
        System.out.println("In Adv int");
    }
    //Overriding
    public int add(int a, int b){
        return a+b+1;
    }

    public int mul(int a, int b){
        return a*b;
    }

    public int div(int a, int b){
        return a/b;
    }
}

//Main
public class OOPS {
    public static void main(String[] args) {
        //Encapsulation
        Human obj=new Human();
        Human obj1=new Human(24,"Rajat");
        System.out.println(obj.getName()+" "+obj.getAge());
        System.out.println(obj1.getName()+" "+obj1.getAge());
        obj.setAge(26);
        obj.setName("Shivam");
        System.out.println(obj.getName()+" "+obj.getAge());

        //Inheritance
        Calc c1=new Calc();
        AdvCalc c2=new AdvCalc();
        int r1=c1.add(4, 5);
        int r2=c1.sub(30, 20);
        int r3=c2.mul(5, 4);
        int r4=c2.div(55, 11);
        int r5=c2.add(7,7);
        int r6=c2.sub(6,5);
        System.out.println(r1+" "+r2+" "+r3+" "+r4+" "+r5+" "+r6);
        // Because of Ambiguity Multiple Inheritance is not working in JAVA.
        // Final var help us to set value to var which noone can change 
        // Final class can't be inherited
        // Final method can't be override

        //Upcasting and downcasting is working as implcit type conversion of class
    }
}
