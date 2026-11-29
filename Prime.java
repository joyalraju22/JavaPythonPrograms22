import java.util.*;
class Prime{
    public static void main(String args[])  {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter N:");
       int num=s.nextInt();
	int c=0;
	if(num==1){
		System.out.println("Primeee!");
	}
	for(int i=1;i<=num;i++){
	   if(num%i==0){
			 c=c+1;
		}
	}
	if(c>2){
		System.out.println("Not Prime!");
	}
	else{
 		System.out.println("Prime!");
	}
}
}
