import java.util.*;
class Fibonacci
{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter N:");
       int num=s.nextInt();
	System.out.println("0");
	System.out.println("1");
       int prev=0;
	int next=1;
       while(next<=num)
	{
	  int sum=prev+next;	
	  System.out.println(sum);
	  prev=next;
	  next=sum;	
	}
     }
}
