package practicepragram;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num=s.nextInt();
		
		int rem;
		double sum=0;
		//int digits=String.valueOf(num).length();
		int total=num;
		
		
		while(num>0) {
			rem=num%10;
			sum=sum +(rem *rem*rem);
			//sum=sum+Math.pow(rem,digits);
			num=num/10;
		}
		
		if(total==sum) {
			System.out.println("it's Armstrong number");
		}else {
			System.out.println("it's not Armstrong number");
		}
		s.close();
	}

}
