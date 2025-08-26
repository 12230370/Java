//Write a program to swap two numbers without using third variable

import java.util.Scanner;

class Swap2nd {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter value of a : ");
		int a = sc.nextInt();
		System.out.print("Enter value of b : ");
		int b = sc.nextInt();

		a = a + b;
		b = a - b;
		a = a - b;
		System.out.println("AFTER SWAPPING\n");

		System.out.println("value of a = " + a);
		System.out.println("value of b = " + b);
	}
}