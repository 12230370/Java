//Write a program to generate prime numbers between 1 & the given number

import java.util.Scanner;

class PrimeNumbers {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Value To Get Prime No.:");
		int n = sc.nextInt();
		System.out.println("Prime numbers are:");
		int num = 0;
		for (int i = 2; i <= n; i++) {
			int count = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0)
					count++;
			}
			if (count == 2) {
				if (i != 2)
					System.out.print(", ");
				System.out.print(i);
				num++;
			}
		}
		System.out.println("\n" + num + " prime numbers");
	}
}