//Write a program to multiply 2 floating point numbers

import java.util.Scanner;
class FloatProduct
{
	public static void main(String args[])
	{
		Scanner sc= new Scanner(System.in);

		System.out.print("Enter 1st number : ");
		float a= sc.nextFloat();

		System.out.print("Enter 2nd number : ");
		float b= sc.nextFloat();

		float c=a*b;
		System.out.println ("Product="+c);
	}
}