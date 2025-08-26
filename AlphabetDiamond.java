/*Write a java program to display the following structure
             A
           A B A
         A B C B A
       A B C D C B A
         A B C B A
           A B A
             A
__________________________*/
import java.util.Scanner;
class AlphabetDiamond
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter level number of Number Diamond:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			if(i==n)	continue;
			for(int j=n-i;j>=1;j--)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++)
			{
				if(j==i)	continue;
				System.out.print((char)(64+j)+" ");
			}
			for(int j=i;j>=1;j--)
			{
				System.out.print((char)(64+j)+" ");
			}
			System.out.println();
		}

		for(int i=n;i>=1;i--)
		{
			for(int j=1;j<=n-i;j++)
				System.out.print("  ");
			for(int j=1;j<=i;j++)
			{
				if(j==i)	continue;
				System.out.print((char)(64+j)+" ");
			}
			for(int j=i;j>=1;j--)
				System.out.print((char)(64+j)+" ");
			System.out.println();
		}
	}
}