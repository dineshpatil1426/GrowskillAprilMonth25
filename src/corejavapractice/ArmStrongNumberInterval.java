package corejavapractice;

//Java Program to Check Armstrong Number  Between Two Intervals
public class ArmStrongNumberInterval {

	public static void main(String[] args) {
		
		int low=2;
		int high=410;
		int rem;
		
		
		while(low<high) {
			
			int value = String.valueOf(low).length();
			int actualnum=low;
			double result=0;
			
			while(actualnum!=0) {
			rem=actualnum%10;
			result=result+Math.pow(rem, value);
			actualnum=actualnum/10;
			}
			
			if(result==low) {
				System.out.print(low+" ");
			}
			low++;
		}
		

	}

}
