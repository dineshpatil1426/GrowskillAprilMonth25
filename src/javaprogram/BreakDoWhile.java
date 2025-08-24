package javaprogram;

public class BreakDoWhile {

	public static void main(String[] args) {

		int i = 1;

		do {

			if (i == 3) {
				break;
			}
			System.out.println("i Value is: " + i);
			i++;
		} while (i < 5);

	}

}
