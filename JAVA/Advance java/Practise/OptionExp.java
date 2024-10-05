import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


//Constructor refrence
class Student{
    private String name;
    private int age;
    public Student() {
    }
    public Student(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }
}


public class OptionExp {
    public static void main(String[] args) {
        List<String> str=Arrays.asList("Shikhar","Ayush","Shivam","Rajat");

        //Optional class
        Optional<String> result= str.stream()
                        .filter(n->n.contains("j"))
                        .findFirst();
        System.out.println(result.orElse("Not Found"));


        // Method Refrence

        List<String> names= str.stream()
                            .map(String::toUpperCase)
                            .collect(Collectors.toList());

        System.out.println(names);
        str.forEach(System.out::println);



        //Constructor refrence
        List<Student> students=new ArrayList<>();
        // for(String name:str){
        //     students.add(new Student(name));
        // }
        // students=str.stream()
        //             .map(name->new Student(name))
        //             .collect(Collectors.toList());

        students=str.stream()
                    .map(Student::new)
                    .collect(Collectors.toList());

        System.out.println(students);
    }
}
