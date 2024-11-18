import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetPractice {
    public static void main(String[] args) {
        Set<Integer> nums=new HashSet<Integer>();   // Set can't have dublicate value

        nums.add(44);
        nums.add(95);
        nums.add(22);
        nums.add(71);
        nums.add(52);
        nums.add(73);

        for(int i:nums){
            System.out.println(i);
        }
        System.out.println("=============== Tree =================");
        Set<Integer> treeNums=new TreeSet<Integer>();   // Set can't have dublicate value and tree can store it in sort format

        treeNums.add(44);
        treeNums.add(95);
        treeNums.add(22);
        treeNums.add(71);
        treeNums.add(52);
        treeNums.add(73);

        for(int i:treeNums){
            System.out.println(i);
        }

    }
}
