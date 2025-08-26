//Write a program to check Strong number

import java.util.Scanner;

class StrongNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number(not equal to 0):");
		int a = sc.nextInt();
		System.out.print("Sum of factorials of digits=");
		int b = a, sum = 0, digit;
		while (a > 0) {
			digit = a % 10;
			int product = 1;
			for (int i = 1; i <= digit; i++) {
				product = product * i;
			}
			System.out.print(product);
			if (a > 9)
				System.out.print(" + ");
			sum = sum + product;
			a = a / 10;
		}
		System.out.println("= " + sum);
		if (sum == b)
			System.out.println(b + " is a Strong number");
		else
			System.out.println(b + " is not a Strong number");
	}
}