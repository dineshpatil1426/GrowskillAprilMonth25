package javaprogram;

import java.util.Scanner;

public class ScClassString {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Your First Name:");

		String fn = sc.next();

		System.out.println("Enter Your Last name :");
		String ln = sc.next();

		System.out.println("Your Full Name is : " + fn + " " + ln);
		sc.close();

	}

}
