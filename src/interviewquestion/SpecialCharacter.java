package interviewquestion;

import java.util.Scanner;

public class SpecialCharacter {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter the name: ");
		String str = s.next();
		str.toLowerCase();
		printSpecailCharter(str);
		s.close();
	}

	public static void printSpecailCharter(String str) {
		String str1 = "";
		for (int i = 0; i < str.length(); i++) {			
			
			if (str.charAt(i) == 'a') {
				str1 = str1 + '@';
			} else if (str.charAt(i) == 's') {
				str1 = str1 + '$';
			} else if (str.charAt(i) == 'i') {
				str1 = str1 + '!';
			} else if (str.charAt(i) == 'l') {
				str1 = str1 + '1';
			}else if (str.charAt(i) == 'o') {
				str1 = str1 + '0';
			}else if (str.charAt(i) == 'c') {
				str1 = str1 + '(';
			}else {
				str1 = str1 + str.charAt(i);
			}
		}
		
		System.out.println("Specail Charter string is : " + str1);

	}
}
