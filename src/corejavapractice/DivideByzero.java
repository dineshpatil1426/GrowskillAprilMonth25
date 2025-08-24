package corejavapractice;

//What will be the output when you divide a number by zero?
		
public class DivideByzero {

	public static void main(String[] args) {
 
      // System.out.println(10/0); 	// Exception  java.lang.ArithmeticException: / by zero
         System.out.println(11.0/0); 	// output:  Infinity
         System.out.println(16.55f/0); 	// output:  Infinity
         System.out.println(10/0.0);    // output:  Infinity
         System.out.println(19.99999d/0); // output:  Infinity
      // System.out.println(0/0);        //  Exception  java.lang.ArithmeticException: / by zero
         System.out.println(0.0/0);      // output:  NaN
         System.out.println(0.0/0.0);    // output:  NaN
         System.out.println(13.55/0.0);  // output:  Infinity
         System.out.println(-5.0/0.0);
         System.out.println('a'/0);      //  Exception  java.lang.ArithmeticException: / by zero
	}

}
