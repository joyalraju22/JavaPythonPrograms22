import java.util.*;
class Quadratic{
    public static void main(String args[])    {
	Scanner s=new Scanner(System.in);
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 9");
        System.out.println("------------------------");
	 Scanner sc = new Scanner(System.in);
        System.out.print("Enter coefficient a: ");
        double a = sc.nextDouble();
        System.out.print("Enter coefficient b: ");
        double b = sc.nextDouble();
        System.out.print("Enter coefficient c: ");
        double c = sc.nextDouble();
        double discriminant = b * b - 4 * a * c;
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.println("Two real and distinct roots: " + root1 + " and " + root2);
        } else if (discriminant == 0) {
            double root = -b / (2 * a);
            System.out.println("One real and equal root: " + root);
        } else {
            System.out.println("No real roots. Roots are imaginary.");
        }
    }
}
