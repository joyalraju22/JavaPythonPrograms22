import java.util.Scanner;
public class Vowel1 
{
    public static void main(String[] args) 
{
	System.out.println("\nEnter a character: ");
        Scanner s = new Scanner(System.in);
	char a = s.next().charAt(0);
        if(a == 'a' || a == 'e' || a == 'i' || a == 'o' || a =='u' 
	|| a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U'){
	 System.out.println(a+ " is a Vowel");
              }
	else{
	 System.out.println(a+ " is a Consonant");
	}
    }
}
