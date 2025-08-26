//Write a program whether a number is positive or negative

import java.util.Scanner;
class PositiveNegative
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter an integer : ");
		int a=sc.nextInt();

		if(a<0)
			System.out.println(a+" is a negative number");
		else if(a>0)
			System.out.println(a+" is a positive number");
		else
			System.out.println(a+" is neither negative nor positive");
	}
}