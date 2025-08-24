package practicepragram;

import java.util.Scanner;

//Write a Java Program to count the number of characters in a given String.
public class CountNumOfChar {
	
	static void countOfNumCharater(String str) {
		
		str=str.replace(" ", "");
		int characterCount =str.length();
		System.out.println("Total number of characters (Not including spaces): "+characterCount);
	}

	public static void main(String[] args) {

		Scanner s= new Scanner(System.in);
		System.out.println("Enter the String:");
		String  str1=s.nextLine();
		countOfNumCharater(str1);
		s.close();

	}

}
