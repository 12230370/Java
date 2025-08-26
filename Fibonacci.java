//Write a program to print Fibonacci Series: 1, 1, 2, 3, 5, 8, ....

import java.util.Scanner;
class Fibonacci
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms(more than 2):");
		int n=sc.nextInt();
		int a=1,b=1,c=0;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a);
			if(i!=n)	System.out.print(", ");
			c=a+b;
			a=b;b=c;
		}
		System.out.println();
	}
}