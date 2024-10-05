@FunctionalInterface
interface A{
    void show(int i);
}


//return in Lamda exp
@FunctionalInterface
interface B{
    int add(int i,int j);
}

public class LamdaExp {
    public static void main(String[] args) {
        //A obj=(int i)->System.out.println("In Show....."+i);
        A obj=i->System.out.println("In Show....."+i);
        obj.show(5);


        ////return in Lamda exp
        // B obj1=new B(){
        //     public int add(int i, int j){
        //         return i+j;
        //     }
        // };
        B obj1=(i,j)-> i+j;
        System.out.println(obj1.add(5,9 ));
    }
}
