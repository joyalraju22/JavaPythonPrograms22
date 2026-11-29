import java.util.*;
class Temp{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the Temperature in Celsius :");
        double c = s.nextDouble();
        double f = (c * 9/5) + 32;
        System.out.printf("Temp in Fahrenheit: "+f);
    }
}
