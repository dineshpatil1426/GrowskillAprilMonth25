package interviewquestion;

import java.util.Scanner;

public class SwapValues {

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the number1 value:");
		int a=s.nextInt();
		System.out.println("Enter the number2 value:");
		int b=s.nextInt();
		System.out.println("Before swap num:" +a+" "+b);
		
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		/*
		int temp =a;
		a=b;
		b=temp;
		*/
		
		System.out.println("After swap num:" +a+" "+b);
		
		s.close();

	}

}
