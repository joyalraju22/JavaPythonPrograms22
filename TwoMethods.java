import java.util.*;
class TwoMethods{
	public static int add(int a,int b){
		return a+b;
	}
	public static void greet(String a){
		System.out.println("Hey  "+a);
	}
    public static void main(String args[]){
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
	System.out.println("Enter Num1:");
	int a= s.nextInt();
	System.out.println("Enter Num2:");
	int b= s.nextInt();
	System.out.println("Enter Your Name:");
	String c= s.next();
	int result= add(a,b);
	greet(c);
}
}
