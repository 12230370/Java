// Write a java program that enters temperature in celsius and converts that into Fahrenheit

import java.util.Scanner;
class CelsiusToFahrenheit
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter temperature in Celcius : ");
		double celsius = sc.nextDouble();

		double fahrenheit = (celsius * 1.8)+ 32;
		System.out.println("\nin Fahrenheit : "+fahrenheit);
	}
}