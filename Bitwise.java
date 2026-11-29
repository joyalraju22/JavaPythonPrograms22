import java.util.*;
class Bitwise{
    public static void main(String args[])
    {
	Scanner s=new Scanner(System.in);
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
	System.out.print("Enter first integer: ");
        int a = s.nextInt();
        System.out.print("Enter second integer: ");
        int b = s.nextInt();
        System.out.println("Bitwise AND: " + (a & b));
        System.out.println("Bitwise OR: " + (a | b));
        System.out.println("Bitwise XOR: " + (a ^ b));
        System.out.println("Left shift a by 2: " + (a << 2));
        System.out.println("Right shift a by 2: " + (a >> 2));
    }
}
