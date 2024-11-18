import java.util.ArrayList;
import java.util.List;

public class First {
    public static void main(String[] args) {
        List<Integer> nums=new ArrayList<Integer>();

        nums.add(3);
        nums.add(8);
        nums.add(5);
        nums.add(2);

        System.out.println(nums.size()+" => "+ nums.indexOf(5)+" => "+nums.get(2));
        System.out.println(nums);

        for(int i:nums){
            System.out.println(i);
        }
    }
}
