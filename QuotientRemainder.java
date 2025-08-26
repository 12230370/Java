//Write a program to find quotient and remainder

import java.util.Scanner;

class QuotientRemainder {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter value of DIVIDEND:");
		int a = sc.nextInt();
		System.out.print("Enter DIVISOR:");
		int b = sc.nextInt();

		int q = a / b;
		int r = a % b;
		System.out.println("Quotient=" + q);
		System.out.println("Remainder=" + r);
	}
}