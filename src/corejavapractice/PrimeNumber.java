package corejavapractice;

import java.util.Scanner;

//Java Program to Check Whether a Number is Prime or Not
public class PrimeNumber {

	public static void main(String[] args) {
		
		Scanner s= new Scanner(System.in);
		System.out.println("pls Enter a Number:");
		int num=s.nextInt();
		boolean flag=false;
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
			 flag=true;
			 break;
			}
		}
		if(!flag) {
			System.out.println(num+" is Prime Number");
		}else {
			System.out.println(num+" is not Prime Number");
		}
		s.close();
		
	}

}
