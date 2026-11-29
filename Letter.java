import java.util.*;

class Letter
{
    public static void main(String args[])
    {
      System.out.println("Name : Joyal Raju ");
        System.out.println("Roll no: 22");
        System.out.println("------------------------");
      Scanner s=new Scanner(System.in);
      System.out.println("Enter the Letter :");
     char a=s.next().charAt(0);
       if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U')
	{
	System.out.println("Vowel!");
	}
	else
	{
	System.out.println("Consonant!");
	}
	}    
}