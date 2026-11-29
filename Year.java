import java.util.*;

class Year{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the Year :");
       int a=s.nextInt();
       if((a%100!=0 && a%4==0)||(a%400==0))
        {
           System.out.println("Leap Year!");
        } 
	else
        {
           System.out.println("Not Leap Year!");
	}
    }
}
