// interface Computer {        //we can also use interface
//     void code();
// }

abstract class Computer {
    public abstract void code();
}

class Laptop extends Computer{
    public void code(){
        System.out.println("code, compile, run");
    }
}

class Desktop extends Computer{
    public void code(){
        System.out.println("code, compile, run : faster");
    }
}

class Developer{
    public void devApp(Computer lap){
        lap.code();
    }
}

public class Demo {
    public static void main(String[] args) {
        Computer lap=new Laptop();
        Computer desk=new Desktop();
        Developer shik=new Developer();
        shik.devApp(lap);
        shik.devApp(desk);
    }
}
