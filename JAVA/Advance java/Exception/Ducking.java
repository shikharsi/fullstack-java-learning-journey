class A{
    public void show() throws ClassNotFoundException{
        // try{
            Class.forName("Calc");
        // }
        // catch(ClassNotFoundException e){
        //     System.out.println("Not able to find the class "+e);
        // }
    }
}

public class Ducking {

    static{
        System.out.println("Class Loaded....");
    }
    public static void main(String[] args) {
        A obj=new A();
        try {
            obj.show();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
