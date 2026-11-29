import java.util.*;
class Transpose{
    public static void main(String args[])  {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
	int[][] a = {{4,6}, {2,1}};
	System.out.println("---Matrix A---");
 	for(int i=0;i<2;i++){
		for(int j=0;j<2;j++){
			System.out.print(a[i][j]);
		}
		System.out.println();
	}
	System.out.println("---Transpose of A---");
	for(int i=0;i<2;i++){
		for(int j=0;j<2;j++){
			System.out.print(a[j][i]);
		}
		System.out.println();
	}
}
}
