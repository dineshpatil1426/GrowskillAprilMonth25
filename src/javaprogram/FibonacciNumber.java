package javaprogram;

public class FibonacciNumber {

	public static void main(String[] args) {
		
		int a=0; 
		int b=1;
		int n=10;
		System.out.print(a+" ");	
		System.out.print(b+" ");	
		for(int i=1;i<n;i++) {
			
			int c=b+a;
			System.out.print(c+" ");
			a=b;
			b=c;
		}
			
		
		

	}

}
