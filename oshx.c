
#include<stdio.h>
int main()
{
	int i,l=0;
	char ch[100];
	printf("enter the string :");
	scanf("%s",ch);
	for(i=0; ch[i]!='\0'; i++)
	{
		if(ch[i]=='a'|| ch[i]=='e'|| ch[i]=='i'|| ch[i]=='o'|| ch[i]=='u')
		{
			l=l+1;
		}
	}
	printf("no of characters = %d",l);
	return 0;
}

