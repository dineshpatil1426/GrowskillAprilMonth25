package interviewquestion;

import java.util.Scanner;

public class AmstrongNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number :");

		int num = sc.nextInt();
		
		// Astrom number 153 =1+125+27=153

		int rem;
		int sum = 0;
		int total=num;

		while (num > 0) {

			rem = num % 10;
			sum = sum  +( rem*rem*rem);
			num = num / 10;
		}
		
	
		if(sum==total) {
			System.out.println("it's AmstrongNumber Number");
		}else {
			System.out.println("it's not AmstrongNumber Number");
		}
		sc.close();

	}

}
