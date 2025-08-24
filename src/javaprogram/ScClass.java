package javaprogram;

import java.util.Scanner;

public class ScClass {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Value of a:");

		int a = sc.nextInt();

		System.out.println("Enter the Value of b:");

		int b = sc.nextInt();

		System.out.println("Enter the Value of c:");

		int c = sc.nextInt();

		System.out.println("Addition of value of a,b and c: " + (a + b + c));
		System.out.println("Multiplication of value of a,b and c: " + (a * b * c));
		
		sc.close();
	}

}
