import java.util.*;

class swap {
public static void main(String args[])
   {
     System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");

     Scanner s=new Scanner(System.in);
     System.out.println("Enter num1:");
     int a=s.nextInt();
     System.out.println("Enter num2:"); 
     int b=s.nextInt();
     System.out.println("Original a="+a);
     System.out.println("Original b="+b);
     int t=a;
     a=b;
     b=t;
     System.out.println("After swap a="+a);
     System.out.println("After swap b="+b);
    }
}     
