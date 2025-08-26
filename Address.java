//WRITE A PROGRAM TO DISPLAY YOUR NAME AND ADDRESS

import java.util.Scanner;

class Address {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Your name : ");
		String name = sc.nextLine();

		System.out.print("Enter State name : ");
		String state = sc.nextLine();

		System.out.print("Enter District name : ");
		String district = sc.nextLine();

		System.out.print("Enter Block name : ");
		String block = sc.nextLine();

		System.out.print("Enter Village name : ");
		String village = sc.nextLine();

		System.out.println("\nName : " + name);
		System.out.println("\nVillage : " + village);
		System.out.println("\nBlock : " + block);
		System.out.println("\nBlock : " + district);
		System.out.println("\nState : " + state);

	}
}