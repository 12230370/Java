//Write a program to convert decimal to binary

import java.util.Scanner;
class DecimalBinary1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Decimal number:");
		int n=sc.nextInt();
		String a=Integer.toBinaryString(n);
		System.out.println("Binary Conversion="+a);
	}
}