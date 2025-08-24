package newpackage;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Number ");

		int num = sc.nextInt();
		int temp=0;
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				temp++;
			}
				
		}
		
		
		
	}

}
