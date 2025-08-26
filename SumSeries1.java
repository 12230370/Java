//Write a program to print sum of series
// 1/(1*1) + 1/(2*2) + 1/(3*3) + - - - - + 1/(n*n).

import java.util.Scanner;
class SumSeries1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms:");
		int n=sc.nextInt();
		double sum=0,a1;
		for(int i=1;i<=n;i++)
		{
			System.out.print("  1/("+i+"*"+i+")  ");
			if(i!=n)	System.out.print("+");
			a1=(1.0/(i*i));
			sum=sum+a1;
		}
		if(n!=0)	System.out.println("="+sum);
		System.out.println("Sum of the series upto "+n+" terms="+sum);
	}
}