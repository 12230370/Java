//Write a program to print Tribonacci Series: 1, 1, 1, 3, 5, 9, 17,....

import java.util.Scanner;
class Tribonacci
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter number of terms(more than 3):");
		int n=sc.nextInt();
		int a=1,b=1,c=1,d=0;
		for(int i=1;i<=n;i++)
		{
			System.out.print(a);
			if(i!=n)	System.out.print(", ");
			d=a+b+c;
			a=b;b=c;c=d;
		}
		System.out.println();
	}
}