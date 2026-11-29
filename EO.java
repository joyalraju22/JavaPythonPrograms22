import java.util.*;

class EO{
    public static void main(String args[])
    {
      Scanner s=new Scanner(System.in);
	      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      System.out.println("Enter a number :");
      int a= s.nextInt();
      if(a%2==0)
         {
            System.out.println("Number is Even!");
         }
       else if(a==0)
         {
           System.out.println("Number is Zero!");
         }
	else
	{
	   System.out.println("Number is Odd!");
	}
     }
}
