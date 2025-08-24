package array_collection;

import java.util.Scanner;

public class ElementFromArray {

	public static void main(String[] args) {
		
		int[] age = {47, 32, 26, 51, 62, 34, 29, 44,60};
		
		System.out.println(" Enter Number :");
		Scanner s1=new Scanner(System.in);
		
		int num= s1.nextInt();
		boolean f1=false;
		for(int i=0; i<age.length;i++) {
			
			if(num==age[i]) {
				f1=true;
				//System.out.println("Number is Available");
			}
			
		}
		if(f1==false) {
			System.out.println("Number is no Available");
		}else {
			System.out.println("Number is Available");
		}

	}

}
