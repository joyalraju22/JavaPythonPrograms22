import java.util.*;
class Stringprgrm{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
	System.out.println("Enter a String:");
	String a= s.next();
	System.out.println("First Character:"+a.charAt(0));
	System.out.println("Upeercase:"+a.toUpperCase());
	System.out.println("Length:"+a.length());
	System.out.println("First 3");
	if (a.length() >= 3)
	{
	 System.out.println("Last 3 characters: " + a.substring(a.length() - 3));
 	} 
	else 
	{
 	System.out.println("String too short for last 3 characters.");
 	}
}
}
