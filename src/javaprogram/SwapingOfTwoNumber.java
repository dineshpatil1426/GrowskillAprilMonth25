package javaprogram;

import java.util.Scanner;

public class SwapingOfTwoNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Value of a:");

		int a = sc.nextInt();

		System.out.println("Enter the Value of b:");

		int b = sc.nextInt();

		System.out.println("Before Swapping a=" + a + " and b= " + b);
		
		/*
		 * a = a + b; //(10+20)=30 
		 * b = a - b; //(30-20)=10 
		 * a = a - b; //(30-10)=20
		 */
		
		// Using third Variable
		int temp = a;
		a = b;
		b = temp;

		System.out.println("After Swapping a=" + a + " and b= " + b);

	}

}
