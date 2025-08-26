//Write a program to find the size of int,float,double,and char

import java.util.Scanner;

class DataSize {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.println("int : " + Integer.BYTES + " bytes");
		System.out.println("float : " + Float.BYTES + " bytes");
		System.out.println("double : " + Double.BYTES + " bytes");
		System.out.println("char : " + Character.BYTES+ " bytes");
	}
}