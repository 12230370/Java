//Write a program to calculate factorial of a number

import java.util.Scanner;
class Factorial
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter a number:");
		int n=sc.nextInt();
		int product=1,b=n;
		while(n>=1)
		{
			product=product*n;
			n--;
		}
		System.out.println(b+"! ="+product);
	}
}