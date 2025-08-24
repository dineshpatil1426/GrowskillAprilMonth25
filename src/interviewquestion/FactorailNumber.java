package interviewquestion;

import java.util.Scanner;

public class FactorailNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number :");

		int num = sc.nextInt();
		
		// 6! 6*5*4*3*2*1=720
		
		int f=1;
		
		while(num>0) {
			f=f*num;
			num--;
		}
		/*
		for(int i=num;i>0;i--) {
			f=f*i;
		}
		*/
		System.out.println("Sum of Factotial Number "+f);
		sc.close();

	}

}
