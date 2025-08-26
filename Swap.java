//Write a program to swap two numbers

import java.util.Scanner;

class Swap

{
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter value of a : ");
		int a = sc.nextInt();

		System.out.print("Enter value of b : ");
		int b = sc.nextInt();

		int c = a;
		a = b;
		b = c;

		System.out.println("\nAFTER SWAPPING\n");

		System.out.println("value of a = " + a);
		System.out.println("value of b = " + b);
	}
}