import java.util.*;
class MatMult{
    public static void main(String args[])   {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
	int[][] a = {{2,1}, {5,4}};
	 int[][] b = {{2,3}, {6,7}};
 	int[][] result = new int[2][2];
 	for (int i = 0; i < 2; i++) {
 	for (int j = 0; j < 2; j++) {
 	result[i][j] = a[i][0]*b[0][j] + a[i][1]*b[1][j];
 	}
 	}
 	System.out.println("Resultant Matrix:");
 	for (int i = 0; i < 2; i++) {
 	for (int j = 0; j < 2; j++) {
 		System.out.print(result[i][j]+" ");
 	}
		System.out.println();
	}
}
}
