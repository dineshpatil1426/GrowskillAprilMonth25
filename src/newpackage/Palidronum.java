package newpackage;

import java.util.Scanner;

public class Palidronum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number ");

		int num = sc.nextInt();

		int rem ;
		int sum = 0;
		int temp=num;

		while (num != 0) {

			rem = num % 10;

			sum = sum * 10 + rem;

			num = num / 10;

		}
		
		if(temp==sum) {
			System.out.println(temp + " is a palindrome.");
		}else {
			System.out.println(temp + " is not a palindrome.");
		}
			
	}

}
