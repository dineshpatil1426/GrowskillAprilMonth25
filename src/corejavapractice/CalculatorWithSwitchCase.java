package corejavapractice;

import java.util.Scanner;
//Java Program to Make a Simple Calculator Using switch...case
public class CalculatorWithSwitchCase {

	public static void main(String[] args) {

		Scanner s= new Scanner(System.in);
		System.out.println("Enter Two Number");
		
		double first=s.nextInt();
		double second=s.nextInt();
		double result=0;
		
		System.out.println("Please Enter a Operater:(+,-,*,/)");
		char opearater=s.next().charAt(0);
		
		switch (opearater) {
		case '+':
			result=first+second;
			break;
		case '-':
			result=first-second;
			break;
		case '*':
			result=first*second;
			break;
		case '/':
			result=first/second;
			break;

		default:
			System.out.println("Please Enter Corect Operater");
			break;
		}
		System.out.println(result);
		s.close();
	}

}
