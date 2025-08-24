package corejavapractice;
//Java Program to Check Armstrong Number
public class ArmstrongNumber {

	public static void main(String[] args) {

		int num=153;
		int actualNum=num;
		int rem;
		double result=0;
		
		while(actualNum!=0) {
			
			  rem=actualNum%10;
			  result=result + Math.pow(rem, 3);
			  actualNum=actualNum/10;
		}
		if(result==num) {
			System.out.println(num+ " is a Armstrong Number ");
		}else {
			System.out.println(num+ " is not a Armstrong Number ");
		}
		
	}

}
