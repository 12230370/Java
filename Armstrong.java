//Write a program to check whether a number is an Armstrong Number or not

import java.util.Scanner;

class Armstrong {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number:");
		int n = sc.nextInt();
		int m = n, sum = 0, digit;
		while (n > 0) {
			digit = n % 10;
			sum = sum + (digit * digit * digit);
			n = n / 10;
		}
		if (sum == m)
			System.out.println(m + " is an Armstrong number");
		else
			System.out.println(m + " is not an Armstrong number");
	}
}