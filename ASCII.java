import java.util.*;
class ASCII{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
       System.out.println("------------------------");
  Scanner s=new Scanner(System.in);
  System.out.print("Enter a character: ");
  char ch = s.next().charAt(0);
  int ascii = (int) ch;
  System.out.println("The ASCII value of '" + ch + "' is: " +ascii);
}	
}
