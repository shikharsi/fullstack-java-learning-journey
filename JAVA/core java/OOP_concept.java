class Sum{
    int p;
    public int add(int a,int b){
        return a+b;
    }
    public int add(int a,int b,int c){
        return a+b+c;
    }
}
class Student{
    int roll_no;
    String name;
    int marks;
}
public class OOP_concept {
    public static void main(String[] args) {
        int num1=13;
        int num2=54;
        Sum s=new Sum();
        System.out.println(s.add(num1,num2));
        System.out.println(s.add(num1,num2,99));

        //Array
        int arr[]={2,7,8,9};
        int arr1[]=new int[4];
        arr1[0]=6;
        arr1[1]=2;
        arr1[2]=4;
        arr1[3]=1;
        for(int i=0;i<4;i++){
            System.out.println("arr => "+arr[i]);
            System.out.println("arr1 => "+arr1[i]);
        }

        //Multi dimension Array with random value
        int a[][]=new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                a[i][j]=(int)(Math.random()*100);
            }
        }
        System.out.println("Multi dimension Array");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }

        System.out.println("Enhanced loop");
        for(int n[] : a){
            for(int m:n){
                System.out.print(m+"  ");
            }
            System.out.println();
        }
        //Jagged Array
        int nums[][]=new int[3][];
        nums[0]=new int[3];
        nums[1]=new int[2];
        nums[2]=new int[4];
        
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums[i].length;j++){
                nums[i][j]=(int)(Math.random()*100);
                // System.out.println(i+"=>"+j+"->"+nums[i].length);
            }
        }
        System.out.println("Jagged Array");
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums[i].length;j++){
                System.out.print(nums[i][j]+"  ");
            }
            System.out.println();
        }

        //Array object
        Student s1=new Student();
        s1.roll_no=1;
        s1.name="Shikhar";
        s1.marks=87;

        Student s2=new Student();
        s2.roll_no=2;
        s2.name="Ayush";
        s2.marks=67;

        Student s3=new Student();
        s3.roll_no=3;
        s3.name="Rajat";
        s3.marks=77;

        Student Students[]=new Student[3];
        Students[0]=s1;
        Students[1]=s2;
        Students[2]=s3;
        //foreach loop
        for(Student x :Students){
            System.out.println(x.name+" => "+x.marks);
        }

    }
}
