// Write a program to check Perfect number
import java.util.Scanner;
class PerfectNumber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter a number:");
		int a=sc.nextInt();
		int sum=0;
		for(int i=1;i<a;i++)
		{
			if(a%i==0)
			{
				sum=sum+i;
				if(i!=1)	System.out.print(" + ");
				System.out.print(i);

			}
		}
		System.out.println(" = "+sum);
		if(sum==a)	System.out.println(a+" is a Perfect number");
		else	System.out.println(a+" is not a Perfect number");
	}
}