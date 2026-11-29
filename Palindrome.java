import java.util.*;
class Palindrome{
      public static void main(String args[])   {
      Scanner s=new Scanner(System.in);
      System.out.println("Enter N:");
      int a=s.nextInt();
      int t=a;
      int rev=0;
      while(a!=0){
	int r=a%10;
	a=a/10;
        rev=(rev*10)+r;
	}
	System.out.println("Reversed :"+rev);
	if(rev==t){
		System.out.println("Palindrome!");
	}
	else{
	      	System.out.println("Not Palindrome!");
	}
}
}
