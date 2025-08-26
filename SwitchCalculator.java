//Write a program to make a simple calculator using switch case

import java.util.Scanner;

class SwitchCalculator {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int a = sc.nextInt();

		System.out.print("Enter another number: ");
		int b = sc.nextInt();

		System.out.print("Enter operator(+,-,*,/): ");
		char op = sc.next().charAt(0);

		switch (op) {
			case '+':
				System.out.println("Addition=" + (a + b));
				break;
			case '-':
				System.out.println("Substraction=" + (a - b));
				break;
			case '*':
				System.out.println("Product=" + (a * b));
				break;
			case '/':
				if (b == 0)
					System.out.println("Division not possible");
				else
					System.out.println("Quotient=" + (a / b) + " Remainder=" + (a % b));
				break;
			default:
				System.out.println("Wrong choice");
				return;
		}
	}
}