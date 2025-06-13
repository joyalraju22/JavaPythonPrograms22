
#include<stdio.h>
int main()
{
	int a,l=0;
	char ch[100];
	printf("enter the string :");
	scanf("%s",ch);
	for(a=0; ch[a]!='\0'; a++)
	{
		if(ch[a]=='a'|| ch[a]=='e'|| ch[a]=='i'|| ch[a]=='o'|| ch[a]=='u')
		{
			l=l+1;
		}
	}
	printf("no of characters = %d",l);
	return 0;
}