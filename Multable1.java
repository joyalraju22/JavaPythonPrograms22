import java.util.*;
class Multable1{
    public static void main(String args[]) {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
	System.out.println("---for loop---");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the No:");
       int num=s.nextInt();
       for(int i=1;i<=10;i++){
            System.out.println(num+"*"+i+"="+(num*i));
	}
}
}
