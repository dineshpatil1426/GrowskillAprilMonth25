package javaprogram;

public class PrimeNumber {

	public static void main(String[] args) {

		int n = 25, flag = 0;

		for (int j = 2; j <= n / 2; j++) {
			if (n % j == 0) {
				flag = 1;
				break;
			}
		}

		if (flag == 0) {
			System.out.println("Prime");
		} else {
			System.out.println("Not Prime");
		}

	}

}
