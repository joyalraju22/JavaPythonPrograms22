import java.util.*;
class sumofdigits{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter N:");
       int num=s.nextInt();
	int t=num;
	int r=0;
	int sum=0;
	while(num!=0)
	{
	r=num%10;
	num=num/10;
	sum=sum+r;
	}
	System.out.println("Sum ="+sum);
	}
}
