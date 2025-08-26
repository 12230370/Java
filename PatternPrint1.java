//Write a program to print Series: 1, 12, 123, 1234, ....(nth) term

import java.util.Scanner;
class PatternPrint1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter number of terms:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
				System.out.print(j);
			if(i!=n)	System.out.print(", ");
		}
		System.out.println();
	}
}