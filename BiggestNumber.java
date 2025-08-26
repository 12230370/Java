//Write a program to find biggest number from three given numbers

import java.util.Scanner;

class BiggestNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter 1st number: ");
		int a = sc.nextInt();
		System.out.print("Enter 2nd number: ");
		int b = sc.nextInt();
		System.out.print("Enter 3rd number: ");
		int c = sc.nextInt();
		System.out.print("\nBiggest number is : ");

		if (a >= b && a >= c)
			System.out.println(a);
		else if (b >= a && b >= c)
			System.out.println(b);
		else
			System.out.println(c);
	}
}