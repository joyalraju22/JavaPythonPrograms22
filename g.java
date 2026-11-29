import java.util.*;

class g{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the 3 Nos. :");
       int a=s.nextInt();
       int b=s.nextInt();
       int c=s.nextInt();
       int g = (a>b)?(a>c?a:b):(b>c?b:c);
        System.out.printf("The greatest is "+g);
    }
}
