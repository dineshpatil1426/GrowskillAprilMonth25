package corejavapractice;

//How many String Objects will be created? - String Objects & String Constant Pool
public class StringObject {

	public static void main(String[] args) {
		
		// In the Heap Memory created only one object in the String Constant Pool
		String s1="Hello word";
		String s2="Hello word";
		String s3=s1;
		
		// In the Heap Memory created Two object in the String Constant Pool
		String n1= new String("Hello word");
		String n2= new String("Hello word");
		
	
		System.out.println(s1==s2);
		System.out.println(s2==s3);
		System.out.println(s1==s3);
		
		System.out.println(n1==n2);
		System.out.println(n1==s1);
	}

}
