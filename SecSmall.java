import java.util.*;
class SecSmall{
    public static void main(String args[])  {
	Scanner s=new Scanner(System.in);
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
System.out.print("Enter number of elements in array: ");
        int n = s.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        Arrays.sort(arr);
        if (n >= 2) {
            System.out.println("Second smallest element: " + arr[1]);
        } else {
            System.out.println("Array should have at least two elements.");
        }
    }
}
