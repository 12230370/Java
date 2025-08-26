//Write a program that accepts marksin five subjects and calculate the total percentage marks

import java.util.Scanner;
class FiveSubjects
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner (System.in);

		System.out.println("OUT OF 100");

		System.out.print("Enter mark of 1st subject : ");
		double a= sc.nextDouble();

		System.out.print("Enter mark of 2nd subject : ");
		double b= sc.nextDouble();

		System.out.print("Enter mark of 3rd subject : ");
		double c= sc.nextDouble();

		System.out.print("Enter mark of 4th subject : ");
		double d= sc.nextDouble();

		System.out.print("Enter mark of 5th subject : ");
		double e= sc.nextDouble();

		double sum=a+b+c+d+e;
		System.out.println("Total marks = "+sum);

		double percent= sum/5;
		System.out.println("Obtained percentage = "+percent+"%");
	}
}