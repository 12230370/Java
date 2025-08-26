//Write a program to check whether a character is vowel or consonant

import java.util.Scanner;

class VowelConsonant {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a letter from English alphabet: ");
		char ch = sc.next().charAt(0);

		if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O'
				|| ch == 'u' || ch == 'U')
			System.out.println(ch + " is a VOWEL");
		else {
			if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))
				System.out.println(ch + " is a CONSONANT");
			else
				System.out.println(ch + " is not a letter from English Alphabet");
		}
	}
}