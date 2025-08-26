//Write a program to print the Series: 2, -4, 6, -8, 10, ....,(nth) term

import java.util.Scanner;
class PatternPrint3
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms:");
		int n=sc.nextInt();
		int a=2;
		for(int i=1;i<=n;i++)
		{
			if(i%2==0)	System.out.print("-");
			System.out.print(a);
			if(i!=n)	System.out.print(", ");
			a+=2;
		}
		System.out.println();
	}
}