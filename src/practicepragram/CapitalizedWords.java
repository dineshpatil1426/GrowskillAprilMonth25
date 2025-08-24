package practicepragram;

import java.util.Scanner;

public class CapitalizedWords {
	
	static void capitalizeChar(String str) {
	
		str=str.replace(" ", "");
		int capitalizeCount=0;
		int lowercaseCount=0;
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)>='A' && str.charAt(i)<='Z'){
				capitalizeCount++;
			}else{
				lowercaseCount++;
			}
			
		}
		System.out.println(capitalizeCount);
		System.out.println(lowercaseCount);
	}

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the String:");
		String  str1=s.nextLine();
		capitalizeChar(str1);
		s.close();
	}

}
