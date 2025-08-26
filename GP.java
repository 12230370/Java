//Write a program to calculate the sum of GP series

import java.util.Scanner;
class GP
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter 1st term:");
		int a=sc.nextInt();
		System.out.print("Enter Common ratio:");
		int r=sc.nextInt();
		System.out.print("Enter number of terms:");
		int n=sc.nextInt();

		int sum=0;
		for(int i=1;i<=n;i++)
		{
			sum=sum+a;
			System.out.print(a);
			if(i!=n)	System.out.print(", ");
			a=a*r;
		}
		System.out.println("\nSum of GP upto "+n+"  terms="+sum);
	}
}