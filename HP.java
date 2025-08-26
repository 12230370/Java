//Write a program to find out the sum of given HP series
/*A Harmonic Progression(HP)
is a sequence of numbers, in which the reciprocals of the terms form an Arithmetic Progression*/

import java.util.Scanner;

class HP {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Reciprocal of 1st term:");
		int a = sc.nextInt();
		if (a == 0) {
			System.out.println("Not Valid");
			return;
		}
		System.out.print("Enter Common difference between Reciprocals of terms:");
		int d = sc.nextInt();
		System.out.print("Enter number of terms:");
		int n = sc.nextInt();

		double sum = 0, a1;
		for (int i = 1; i <= n; i++) {
			a1 = 1.0 / (a);
			sum = sum + a1;
			System.out.print("1/(" + a + ")");
			if (i != n)
				System.out.print(", ");
			a = a + d;
		}
		System.out.println("\nSum of HP upto " + n + " terms=" + sum);
	}
}