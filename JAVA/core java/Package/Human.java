package Package;

//Encapsulation
public class Human {
    private int age;
    private String name;

    //constructor
    public Human(){
        age=12;
        name="Shikhar";
        System.out.println("In Constructor...");
    }
    //parameterised constructor
    public Human(int a,String n){
        this.age=a;
        this.name=n;
        System.out.println("In Parameterised Constructor...");
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

