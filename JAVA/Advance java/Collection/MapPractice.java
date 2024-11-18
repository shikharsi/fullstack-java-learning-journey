import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class MapPractice {
    public static void main(String[] args) {
        Map<String,Integer> students=new HashMap<>();    //In map keys are working as set so they r unique
        //Map<String,Integer> students=new Hashtable<>();    // Hashtable is used to add syncronised automatically -> only 1 thread can use at a time
        students.put("Shikhar", 77);
        students.put("Ayush", 66);
        students.put("Shivan", 70);
        students.put("Rajat", 87);
        students.put("Ayush", 96);
        System.out.println(students);

        System.out.println(students.keySet());

        for(String key:students.keySet()){
            System.out.println(key+" : "+students.get(key));
        }
    }
}
