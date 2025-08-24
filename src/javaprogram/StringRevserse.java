package javaprogram;

import java.util.Scanner;

public class StringRevserse {

	public static void main(String[] args) {
		/*
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * System.out.println("Enter the string  :");
		 * 
		 * String str = sc.next(); String reverse =""; for(int i =
		 * str.length()-1;i>=0;i--) { reverse += str.charAt(i);
		 * 
		 * 
		 * if(reverse.equals(str)) { System.out.println("it's palidrom string"); }else {
		 * System.out.println("it's not palidrom string"); } }
		 */

		String s = "GrowSkillIT";
		String reverse = "";
		System.out.println(s);
		for (int i = s.length() - 1; i >= 0; i--) {
			reverse += s.charAt(i);
		}
		if (reverse.equals(s)) {
			System.out.println("Its Palindrome");
		} else {
			System.out.println("Not a Palindrome");
		}
		String[] arr = s.split("");
		for (int j = arr.length - 1; j >= 0; j--) {
			System.out.print(arr[j] + "");
		}

	}

}
