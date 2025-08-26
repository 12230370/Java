//Write a program to find reverse of a number

import java.util.Scanner;
class ReverseNumber
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.print("Enter a number:");
		String n=sc.next();
		String m=new StringBuilder(n).reverse().toString();
		System.out.println("Reversed Number = "+m);
	}
}