package corejavapractice;

//Interview Question : Pass null argument with method overloading with String and Object types

//Object is a parent class and string is a child class. While resolving the overloading method, the compiler always uses the presidency 
//for the child type argument. So, the compiler will call the method with the string argument. 

public class NullArgument {
	
	public static void test(Object o) {
		System.out.println("object argument ");
	}
	
	public static void test(String s) {
		System.out.println("string  argument ");
	}

	public static void main(String[] args) {

		test(null);
				

	}

}
