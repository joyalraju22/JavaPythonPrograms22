import java.util.*;
class Marks{
    public static void main(String args[])  {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
	int max=0;
	int sum=0;
	int avg=0;
      int[] a = {23,45,64,93,56};
	for(int i=0;i<5;i++){
			System.out.print(a[i]+" ");
			sum=sum+a[i];	
			if(a[i]>max)
			{
				max=a[i];
			}
		}
	avg=sum/5;
	System.out.println("Highest marks is :"+max);
	System.out.println("Average is :"+avg);
}
}
