package interviewquestion;

import java.util.Scanner;

//Array reverse. Write a method that will take an array as an argument and reverse it.

public class ReveserArrayString {

	public static void main(String[] args) {
		
		Scanner s =new Scanner(System.in);
		System.out.println("Enter the string:");
		String str1=s.next();
		String [] arr=str1.split("");
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
		s.close();
	}

}
