class Hello{
    public static void main(String ap[]){
        //Print
        System.out.println("Hello World");
        //var
        int a=1;
        int b=23;
        int result=a+b;
        System.out.println(result);
        //types
        byte by=12;
        int i=123;
        float f = 12.3f;
        double d=123.4;
        long l=243555333l;
        char c='w';
        boolean bo=true;
        //literal
        int num1=0b101;
        //421  --  101 => 5
        System.out.println(num1);
        //type conversion
        int num=134;
        //implicit conversion
        long val = num;
        System.out.println(val);
        //explicit conversion
        byte bu=(byte)num;
        System.out.println(bu);
    }
}