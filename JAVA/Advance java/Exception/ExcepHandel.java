class shikharException extends Exception{
    public shikharException(String str){
        super(str);
    }
}
public class ExcepHandel {
    public static void main(String[] args) {
        int i=20;
        int j=0;
        int nums[]=new int[5];
        String str=null;
        System.out.println("Start..");
        
        try{
            j=18/i;
            if(j==0){
                throw new shikharException("In if Block shikhar");
                // throw new ArithmeticException("In If block");
            }
            System.out.println(str.length());
            System.out.println(nums[1]);
            System.out.println(nums[5]);
        }
        catch(ArithmeticException e){
            System.out.println("Can't devide by zero "+e);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Choosed value out of Array "+e);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("Byeee"+j);
    }    
}
