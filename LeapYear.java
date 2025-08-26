//Write a program to check leap year

import java.util.Scanner;

class LeapYear {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Year:");
		int a = sc.nextInt();

		if ((a % 100 == 0) && (a % 400 != 0))
			System.out.println(a + " is not a Leap Year");
		else if (a % 4 == 0)
			System.out.println(a + " is a Leap Year");
		else
			System.out.println(a + " is not a Leap Year");
	}
}