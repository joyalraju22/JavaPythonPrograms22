import java.util.*;
class Factorial{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the No:");
       int num=s.nextInt();
	int f=1;
       for(int i=1;i<=num;i++)
	{	
	    f=f*i;
	}
	System.out.println("Factorial ="+f);
}
}
