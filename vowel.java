import java.util.Scanner;
public class vowel
{
	public static void main(String args[])
	{
		System.out.println("Enter the character");
		Scanner s=new Scanner(System.in);
		char a=s.next().charAt(0);
		if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U')
		{
			System.out.println(a+ "is vowel");
		}
		else
		{
			System.out.println(a+ " is consonant");
		}
	}
}

