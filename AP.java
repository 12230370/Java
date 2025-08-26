//write a program to find out the sum of AP series

import java.util.Scanner;
class AP
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		int a,d,n;
		System.out.print("Enter 1st term:");
		a=sc.nextInt();

		System.out.print("Enter Common Difference:");
		d=sc.nextInt();

		System.out.print("Enter number of terms:");
		n=sc.nextInt();

		int sum=0;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a);
			if(i!=n)	System.out.print(", ");
			sum=sum+a;
			a=a+d;
		}
		System.out.println("\nSum of series upto "+n+" terms="+sum);
	}
}