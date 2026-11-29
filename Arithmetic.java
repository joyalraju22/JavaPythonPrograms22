import java.util.*;
public class Arithmetic{
 public static void main(String[] args) {
 Scanner s = new Scanner(System.in);
 System.out.println("Name : Joyal Raju ");
 System.out.println("Roll no: 22");
 System.out.println("------------------------");
 System.out.println("Enter Num1:");
 int num1= s.nextInt();
 System.out.println("Enter Num2:");
 int num2= s.nextInt();
  	System.out.println("Sum="+(num1+num2));
	System.out.println("Difference="+(num1-num2));
	System.out.println("Product="+(num1*num2));
	System.out.println("Quotient="+(num1/num2));
	if(num1>num2){
	System.out.println(num1+" is Greater");
	}
	else{
	System.out.println(num2+" is Greater");
	}
 }
}
