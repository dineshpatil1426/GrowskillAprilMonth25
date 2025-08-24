package corejavapractice;

//Java Program to Display Factors of a Number
// 60--> 1 2 3 4 5 6 10 12 15 20 30 60 
// 10 --> 1 2 5 10

public class FactorsOfNumber {

	public static void main(String[] args) {

		int num=60;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				System.out.print(i+" ");
			}
		}

	}

}
