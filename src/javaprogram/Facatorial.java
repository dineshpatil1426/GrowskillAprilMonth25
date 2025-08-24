package javaprogram;

import java.util.Scanner;

public class Facatorial {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
				
		System.out.println("Enter the Number ");
		
		int num= sc.nextInt();
		
		int f=1;
		/*
		while (num!=0) {
			f=f*num;
			num--;
		}
		*/
		// Using for Loop
		
		for(int i=num;i>0;i--){
			f=f*i;
		}
		
		System.out.println("Facatorial is : "+f);

		
		sc.close();

	}

}
