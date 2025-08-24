package ooops_cancept;

interface Software {
	
	public void startDate();

	public void endDate();

	public void fee();
}

class School1 implements Software{

	@Override
	public void startDate() {
		System.out.println("June 14th");
	}

	@Override
	public void endDate() {
		System.out.println("April 28th");
	}

	@Override
	public void fee() {
		System.out.println("80000");
	}
	
	public void sport() {
		System.out.println("Criket");
	}
	
}

public class School2InterfaceProgram implements Software {
	
	@Override
	public void startDate() {
		System.out.println("June 01th");
		
	}

	@Override
	public void endDate() {
		System.out.println("April 1th");
		
	}

	@Override
	public void fee() {
		System.out.println("50000");
		
	}

	public static void main(String[] args) {
		
			Software s1= new School1(); // upcasting 
			
			s1.startDate();
			s1.endDate();
			s1.fee();
			
			School1 s2=(School1)s1; // downCasting 
			
			//School1 s2 = new School1();
			s2.sport();
			
			Software s3 = new  School2InterfaceProgram();
			s3.startDate();
			s3.endDate();
			s3.fee();
			
	
	}

	

}
