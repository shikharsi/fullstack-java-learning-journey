class Phone{
    String name;
    int price;
    static String type;

    //Static block:- It always execute first and only once
    static{
        type="keypad";
        System.out.println("In static");
    }
    //constructor: it's having default values for onject
    Phone(){
        name="";
        price=200;
        type="call";
        System.out.println("In constructor");
    }
    public void show(){
        System.out.println(name+" : "+price+" -> "+type);
    }

    public static void show1(Phone obj){
        System.out.println("In Static "+obj.name+" : "+obj.price+" -> "+type);
    }
}
public class String_Static {
    public static void main(String[] args) {
        String sc=new String("Shikhar");
        String sc1=" Singhal";
        System.out.println(sc);
        System.out.println(sc.hashCode());
        System.out.println(sc.charAt(4));
        System.out.println(sc.concat(sc1));
        //Muttable/Immutable
        //we can't change string in java, we can assign new value to the var
        // Immutable(we can't change):- String Buffer, String builder
        // Mutable(we can change):- String
        StringBuffer sb =new StringBuffer();
        StringBuffer sb1 =new StringBuffer("shikhar");
        System.out.println(sb.capacity()+"==>"+sb.length());
        System.out.println(sb1.capacity()+"==>"+sb1.length());
        sb.append(sb1);
        sb.insert(7, " Singhal");
        System.out.println(sb);
        sb.delete(7, 8);
        System.out.println(sb);

        //Static
        //If we add static in var/class so it will make common for all obj. Or we can't multiple static var have multiple value
        // Phone.type="fold";
        Phone p1=new Phone();
        p1.name="Apple";
        p1.price=120000;
        // p1.type="Smartphone";

        Phone p2=new Phone();
        p2.name="Samsung";
        p2.price=70000;
        // p2.type="Smartphone";

        p1.show();
        p2.show();
        Phone.type="Smartphone";
        Phone.show1(p1);
        Phone.show1(p2);
    }
}
