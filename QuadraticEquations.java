//Write a program to find all roots of a quadratic equation

import java.util.Scanner;

class QuadraticEquations {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter coefficient of x^2 : ");
		double a = sc.nextDouble();
		System.out.print("Enter coefficient of x : ");
		double b = sc.nextDouble();
		System.out.print("Enter 3rd coefficient : ");
		double c = sc.nextDouble();

		System.out.println("\nQUADRATIC EQUATION:\n		" + a + "(x^2) + " + b + "x + " + c + " = 0");

		double d = (b * b) - (4 * a * c);
		double x1, x2, dr;
		if (d < 0)
			System.out.println("No real roots....\n");
		else {
			dr = Math.sqrt(d);
			x1 = ((-1) * b + dr) / (2 * a);
			System.out.println("1st root = " + x1);
			x2 = ((-1) * b - dr) / (2 * a);
			System.out.println("2nd root = " + x2);
		}
	}
}