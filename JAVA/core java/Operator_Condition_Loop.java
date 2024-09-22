public class Operator_Condition_Loop {
    public static void main(String ar[]){
        //Operators
        int num1=13;
        int num2=45;
        int result=num1+num2;
        int result1=num2-num1;
        int result2=num1*num2;
        int result3=num2/num1;
        int result4=num2%num1;
        System.out.println("Sum=> "+result+" Subtract=> "+result1+" Multiple=> "+result2+" Devide=> "+result3+" Reminder=> "+result4);
        //Increment operators
        num1++;
        ++num2;
        System.out.println(num1 +" "+num2);
        num1+=num2;
        System.out.println(num1);
        //conditional operators
        num1=34;
        num2=23;
        System.out.println(num1==num2);
        System.out.println(num1>num2);
        System.out.println(num1<num2);
        System.out.println(num1<=34);
        System.out.println(num1>=34);
        System.out.println(num1!=num2);
        //logical operators
        System.out.println(num1<=34 && num1>num2);
        System.out.println(num1>=39 || num1>num2);
        System.out.println(!(num1!=num2));
        // conditional statements
        if(num1>num2)
            System.out.println(num1+" Is greater");
        else if(num2>num1)
            System.out.println(num2+" Is greater");
        else
            System.out.println(num1+"Is equal to "+num2);
        //Ternary operator
        int ans= num1>num2 ? num1:num2>num1?num2:num2;
        System.out.println(ans+" Is greater");
        //Switch statement
        int n=4;
        switch(n){
            case 1:
                System.out.println("Monday"); 
                break;
            case 2:
                System.out.println("Tuesday"); 
                break;
            case 3:
                System.out.println("Wednesday");
                break; 
            case 4:
                System.out.println("Thursday"); 
                break;
            case 5:
                System.out.println("Friday"); 
                break;
            case 6:
                System.out.println("Saturday"); 
                break;
            case 7:
                System.out.println("Sunday"); 
                break;
            default:
            System.out.println("Enter valid number"); 
        }
        //loop
        for(int i=0;i<5;i++)
            System.out.println("Number is "+i);

        //while loop
        n=1;
        while(n<=5){
            System.out.println("while Number is "+n);
            n++;
        }

        //do while
        //n=6; //from while 
        do{
            System.out.println("do while Number is "+n);
            n++;
        }while(n<10);
    }
}
