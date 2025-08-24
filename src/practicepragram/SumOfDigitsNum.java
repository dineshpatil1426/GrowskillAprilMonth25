package practicepragram;

import java.util.Scanner;

public class SumOfDigitsNum {
	
	static void sumOfnum(int num) {
		
		int rem;
		int sum=0;
		
		
		while(num>0) {
			rem=num%10;
			sum=sum+rem;
			num=num/10;
		}
		System.out.println("sum of Digits:"+sum);
	}

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num1=s.nextInt();
		sumOfnum(num1);
		s.close();
	}

}
