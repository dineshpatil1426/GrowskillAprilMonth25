package interviewquestion;

import java.util.Scanner;

//Number palindrome. A palindrome is a word, phrase, number, or sequence of words that reads the same backward as forward.

public class PalidromnNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number :");

		int num = sc.nextInt();

		int rem;
		int sum = 0;
		int total=num;

		while (num > 0) {

			rem = num % 10;
			sum = sum * 10 + rem;
			num = num / 10;
		}
		
	
		if(sum==total) {
			System.out.println("it's palidrom Number");
		}else {
			System.out.println("it's not palidrom Number");
		}
		sc.close();
	}

}
