import java.util.*;
class Multable2{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
	System.out.println("---while loop---");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the No:");
       int num=s.nextInt();
	int i=1;
       while(i<=10)	{
            System.out.println(num+"*"+i+"="+(num*i));
	    i++;	
	}
}
}
