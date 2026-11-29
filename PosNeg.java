import java.util.*;
class PosNeg{
    public static void main(String args[])
    {
      Scanner s=new Scanner(System.in);
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      System.out.println("Enter a number :");
      int a= s.nextInt();
      if(a>0)
         {
            System.out.println("Number is Positive!");
         }
       else if(a<0)
         {
           System.out.println("Number is Negative!");
         }
        else
         {
           System.out.println("Number is Zero!");
         }
     }
}
