package javaprogram;

public class StringDummy {
	
	static {
		 System.out.println("Static Block");
		 }

	public static void main(String[] args) {
		String str = "Java";
		 str.concat("Great");
		 System.out.println(str);
		 System.out.println("Main Method");	
		 
		 final int i = 1;
		 System.out.println(i + 1);

	}

}
