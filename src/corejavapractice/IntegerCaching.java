package corejavapractice;

//when we compare two integer numbers using == operator and what is Integer caching in java.
public class IntegerCaching {

	public static void main(String[] args) {
		
		
		 // Range is -128 to 127
		Integer num1=190;
		Integer num2=190;
		
		if(num1==num2) {
			System.out.println("both are equal" );
		}else {
			System.out.println("both are not equal" );
		}
		
	}

}
