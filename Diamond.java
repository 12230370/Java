 /*Write a program to display the following diamond structure
    *
  * * *
* * * * *
  * * *
    *
________________________*/
import java.util.Scanner;
class Diamond
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Level of Diamond pattern:");
		int n=sc.nextInt();
		int m=n-1;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=n-i;j++)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=2*i-1;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=n;i++)
		{
			if(i==1)	continue;
			for(int j=1;j<i;j++)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=2*(n-i)+1;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
