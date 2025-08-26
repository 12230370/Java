//Write a program to convert decimal to binary

import java.util.Scanner;

class DecimalBinary {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Decimal number(more than 0):");
		int n = sc.nextInt();
		int m = n;
		String sum = "", sum1, a = "1", b = "0";
		while (n > 0) {
			if (n % 2 == 0)
				sum += b;
			else
				sum += a;
			n = n / 2;
		}
		sum1 = new StringBuilder(sum).reverse().toString();
		System.out.println("Binary Conversion=" + sum1);
	}
}