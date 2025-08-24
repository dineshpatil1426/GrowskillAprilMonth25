package practicepragram;

import java.util.Scanner;

public class PrimeNumber {
	
	static void prime(int num) {
		int temp=0;
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				temp++;
			}
		}
		if(temp==0) {
			System.out.println("This Number is Prime");
		}else {
			System.out.println("This Number is Not Prime");
		}
		
	}

	public static void main(String[] args) {

		Scanner s= new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num1=s.nextInt();
		prime(num1);
		s.close();

	}

}
