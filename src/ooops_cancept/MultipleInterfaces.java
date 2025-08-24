package ooops_cancept;

interface FirstInterface {
	public void mymethod();
}

interface SecondInterface {
	public void myOtherMethod();
}


public class MultipleInterfaces implements FirstInterface,SecondInterface {

	@Override
	public void myOtherMethod() {
		System.out.println("Some Text");
		
	}

	@Override
	public void mymethod() {
		
		System.out.println("Some other Text");
	}
	
	
	public static void main(String[] args) {
		
		MultipleInterfaces obj = new MultipleInterfaces();
		obj.mymethod();
		obj.myOtherMethod();
		
		

	}

	

}
