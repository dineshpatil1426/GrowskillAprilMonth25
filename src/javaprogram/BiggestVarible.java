package javaprogram;

public class BiggestVarible {

	public static void main(String[] args) {
		
		int a=60;
		int b=50;
		int c=45;
		int d=40;
		
		if(a>b && a>c && a>d) {
			System.out.println("A is Biggest Vairable");
		}else 
			if (b>c && b>d) {
			System.out.println("B is Biggest Vairable");
		}else 
			if(c>d) {
				System.out.println("C is Biggest Vairable");
			}
		else {
			System.out.println("D is Biggest Vairable");
			}
		

	}

}
