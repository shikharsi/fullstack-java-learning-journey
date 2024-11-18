import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Finally {
    public static void main(String[] args) throws NumberFormatException, IOException {
        int num=0;
        // BufferedReader br=null;
        System.out.println("Enter a number : ");
        
        // Try with resources  -> It will clos connection Automatically on BufferReader-> Reader-> Closeable-> Autocloseable
        try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in))){
            num=Integer.parseInt(br.readLine());
             System.out.println(num);
        }


        // Try with finally
        // try{
        //     br=new BufferedReader(new InputStreamReader(System.in));
        //     num=Integer.parseInt(br.readLine());
        //     System.out.println(num);
        // }
        // finally{
        //     br.close();
        // }
    }
}
