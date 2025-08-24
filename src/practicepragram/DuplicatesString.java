package practicepragram;

import java.util.Scanner;

public class DuplicatesString {
	
	static void findDuplicateString(String str) {
		
		String [] arr=str.split("");
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].equals(arr[j])) {
					System.out.print(arr[i]);
				}
			}
		}
	}

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the String:");
		String  str1=s.nextLine();
		
		findDuplicateString(str1);
		s.close();
	}

}
