//Write a program that accepts the radius of circle and calculates the area and perimeter of that circle

import java.util.Scanner;
class CIRCLE
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

        double pie=3.14;

		System.out.print("Enter value of radius : ");
		double r= sc.nextDouble();

		double a = pie*r*r;
		System.out.println("\nArea = "+a);

		double p = 2*pie*r;
		System.out.println("Perimeter = "+p);
	}
}
