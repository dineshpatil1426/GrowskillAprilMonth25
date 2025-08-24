package javaprogram;

import java.util.Scanner;

public class StringResvese {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		String s1 = s.next();
		System.out.println("Enter the String :");


		for (int i = s1.length() - 1; i >= 0; i--) {
			System.out.println(s1.charAt(i));
		}

		String[] arr = s1.split(" ");
		for (int j = arr.length - 1; j >= 0; j--) {
			System.out.println(arr[j]);

		}
		s.close();
	}

}
