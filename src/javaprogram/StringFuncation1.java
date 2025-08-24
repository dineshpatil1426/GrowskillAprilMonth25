package javaprogram;

public class StringFuncation1 {

	public static void main(String[] args) {

		String s1="Dinesh QA";
		String s2="DINESH QA";
		String s3="         DINESH QA         ";
		String s4="";
		
		System.out.println(s1.length());
		
		System.out.println(s1.startsWith("D"));
		
		System.out.println(s1.endsWith("QA"));
		
		System.out.println(s2.toLowerCase());
		
		System.out.println(s1.toUpperCase());
		
		System.out.println(s2.equals(s3));
		
		System.out.println(s1.equalsIgnoreCase(s3));
		
		System.out.println(s1.contains("Di"));
		
		System.out.println(s3.isEmpty());
		
		System.out.println(s3.replace("QA", "AUTOMATION QA"));
		
		System.out.println(s1.charAt(3));
		
		System.out.println(s1.indexOf("s"));
		
		System.out.println(s3);
		
		System.out.println(s3.trim());
		
		

	}

}
