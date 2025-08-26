//Write a program to check whether a number is Palindrome

import java.util.Scanner;
class Palindrome
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter a number:");
		int a=sc.nextInt();
		int sum=0,digit,b=a;
		while(a>0)
		{
			digit=a%10;
			sum=sum*10+digit;
			a=a/10;
		}
		System.out.print("Reversed number="+sum);
		if(sum==b)	System.out.println("\n"+b+" is a Palindrome number");
		else	System.out.println("\n"+b+" is not a Palindrome number");
	}
}