package javaprogram;

public class LogicalOperater {

	public static void main(String[] args) {
		 int a = 10;
		 int b = 5;
		 int c = 20;
		 
		 System.out.println("******************");
		 //Conditional operater
		 System.out.println(a>b);
		 System.out.println("******************");
		//Using Logical operater && || 
		 System.out.println(a>b || a>c);
		 System.out.println(a>b && a>c);
		 System.out.println("******************");
		 
		 //Logical operator Multiple Conditions
		 System.out.println((a>=b || a<=c) && (a!=c && a>=c));
		 
		 
	}

}
