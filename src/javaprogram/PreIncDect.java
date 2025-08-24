package javaprogram;

public class PreIncDect {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 20;
		int c = 5;
		int i = 10;
		
		// Using  Pre-Increment & Post Increment
		/*
		System.out.println(++c + c++ + ++i + ++a + i++ + ++b);
		System.out.println(b++ + ++c + a++ + ++i);
		System.out.println(b+c*i);
		System.out.println(a+b+c+i);
		*/
		/*
		System.out.println("************Using Pre-Decrement & Post Increment********");
		// Using Pre-Decrement & Post Increment
		System.out.println(--c + c++ + --i + --a + i++ + --b);
		System.out.println(b++ + --c + a++ + ++i);
		System.out.println(b+c*i);
		System.out.println(a+b+c+i);
		*/
		/*
		// Using  Pre-Increment &  Post-Decrement 		
		System.out.println("************Using  Pre-Increment &  Post-Decrement********");
		System.out.println(c-- + ++c + ++i + ++a + i-- + ++b);
		System.out.println(b-- + ++c + a-- + ++i);
		System.out.println(b+c*i);
		System.out.println(a+b+c+i);
		*/
		
		// Using  Pre-Decrement &  Post-Decrement 		
		System.out.println("************Using  Pre-Increment &  Post-Decrement********");
		System.out.println(c-- + --c + --i + --a + i-- + --b);
		System.out.println(b-- + --c + a-- + --i);
		System.out.println(b+c*i);
		System.out.println(a+b+c+i);
				
		

	}

}
