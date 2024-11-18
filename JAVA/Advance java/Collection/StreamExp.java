import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StreamExp {
    public static void main(String[] args) {
        int size=10_000;
        List<Integer> nums=new ArrayList<>(size);
        Random ran=new Random();
        for(int i=1;i<=size;i++){
            nums.add(ran.nextInt(100));
        }
        // System.out.println(nums);


        // int sum1=nums.stream()
        //             .map(i->i*2)
        //             .reduce(0,(c,e)->c+e);
        long StartSeq=System.currentTimeMillis();
        int sum2=nums.stream()
                    .map(n->{
                        try {
                            Thread.sleep(1);
                        } catch (Exception e) {
                        }
                        return n*2;
                    })
                    .mapToInt(o->o)
                    .sum();
        long EndSeq=System.currentTimeMillis();

        long StartPara=System.currentTimeMillis();
        int sum3=nums.parallelStream()
                    .map(n->{
                        try {
                            Thread.sleep(1);
                        } catch (Exception e) {
                        }
                        return n*2;
                    })
                    .mapToInt(o->o)
                    .sum();
        long EndPara=System.currentTimeMillis();

        System.out.println(sum2+"  -> "+ sum3);
        System.out.println("Seq : "+(EndSeq-StartSeq));
        System.out.println("Para : "+(EndPara-StartPara));
    }
}
