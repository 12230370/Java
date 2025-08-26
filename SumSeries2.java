//Write a program to print sum of series :  1/(1*1*1) - 1/(2*2*2) + 1/(3*3*3) - 1/(4*4*4) . . . .1/(n*n*n)

import java.util.Scanner;
class SumSeries2
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms:");
		int n=sc.nextInt();

		double sum=0,a,a1;
		for(int i=1;i<=n;i++)
		{
			a=1.0/(i*i*i);
			if(i%2==0)
			{
				a1=(-1)*a;
				System.out.print(" -1/("+i+"*"+i+"*"+i+")  ");
			}
			else
			{
				a1=a;
				System.out.print(" +1/("+i+"*"+i+"*"+i+")  ");
			}
			sum=sum+a1;
		}
		System.out.println("="+sum);
		System.out.println ("Sum of the series upto "+n+" terms="+sum);
	}
}