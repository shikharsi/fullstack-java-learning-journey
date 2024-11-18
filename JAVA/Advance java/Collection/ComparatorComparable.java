import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Students implements Comparable<Students>{
    String name;
    int age;

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Students [name=" + name + ", age=" + age + "]";
    }

    @Override
    public int compareTo(Students that) {
        if(this.age>that.age)
            return 1;
        else
            return -1;
    }
}

public class ComparatorComparable {
    public static void main(String[] args) {

        // Comparator<Integer> com=new Comparator<Integer>() {
        //     public int compare(Integer i,Integer j){
        //         if(i%10>j%10)
        //             return 1;
        //         else
        //             return -1;
        //     }
        // };

        // List<Integer> nums=new ArrayList<>();
        // nums.add(43);
        // nums.add(31);
        // nums.add(72);
        // nums.add(29);

        // System.out.println(nums);

        // Collections.sort(nums,com);

        // System.out.println(nums);


        Comparator<Students> com=(i,j)-> i.age>j.age ? 1 : -1;     // Method with Lamda expression

        List<Students> studs=new ArrayList<>();
        studs.add(new Students("Shikhar", 22));
        studs.add(new Students("Ayush", 27));
        studs.add(new Students("Shivam", 26));
        studs.add(new Students("Rajat", 20));
        // Collections.sort(studs,com);     //Comparator
         Collections.sort(studs);     //Comparable
        for(Students s: studs){
            System.out.println(s);
        }

    }    
}
