//Write a program to print sum of series
// 1+ (1+2)+ (1+2+3)+ . . . (1+2+3+...+n)

import java.util.Scanner;
class SumSeries
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms:");
		int n=sc.nextInt();

		int sum=0;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				if(j==1)
				System.out.print("(");
				System.out.print(j);
				if(j!=i)	System.out.print("+");
				else	System.out.print(")");
				sum=sum+j;
			}
			if(i!=n)	System.out.print("+");
		}
		System.out.println("="+sum);
		System.out.println("Sum of the series upto "+n+"th term="+sum);
	}
}