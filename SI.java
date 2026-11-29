import java.util.*;

class SI {
 public static void main(String args[])
  {
       System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
    Scanner s=new Scanner(System.in);
    System.out.println("Enter Priciple:");
    int P=s.nextInt();
    System.out.println("Enter R:");
    int R=s.nextInt();
    System.out.println("Enter T:");
    int T=s.nextInt();
    System.out.println("The SI is "+(P*R*T)/100);
  }
}
