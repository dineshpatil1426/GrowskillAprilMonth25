package javaprogram;

public class ContinueDoWhileLoop {

	public static void main(String[] args) {
		/*
		 * int i=1; do {
		 * 
		 * if(i==3) { i++; continue; } System.out.println("i value is : "+i); i++;
		 * }while(i<5);
		 */
		/*
		 * for(int i=1; i<=10;i++) { System.out.println(i*2); }
		 * 
		 * int i=1; while(i<100) {
		 * 
		 * if(i%2==0) { System.out.println("value is even"+i); }
		 * 
		 * }
		 */
		/*
		 * int a=10; int b=20;
		 * 
		 * System.out.println(a+b-10); System.out.println(b-10);
		 */

		int num = 25;
		boolean flag = false;

		if (num == 0 || num == 1) {
			flag = true;
		}

		for (int i = 2; i <= num / 2; ++i) {

			if (num % i == 0) {
				flag = true;
				break;
			}
		}

		if (!flag)
			System.out.println(num + " is a prime number.");
		else
			System.out.println(num + " is not a prime number.");

	}

}
