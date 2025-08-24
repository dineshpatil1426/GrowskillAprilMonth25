package javaprogram;

import java.util.Scanner;

public class PalindromNumber {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = s.nextInt();

		int rem;
		int sum = 0;
		int total = num;

		while (num > 0) {

			rem = num % 10;
			sum = sum * 10 + rem;
			num = num / 10;
		}

		if (total == sum) {
			System.out.println("It's palindrom Number");
		} else {
			System.out.println("It's  not palindrom Number");
		}
	}

}
