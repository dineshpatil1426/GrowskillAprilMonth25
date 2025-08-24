package javaprogram;

interface interface1{
	
	public void print();
}

public class InterfaceClass implements interface1 {

	public static void main(String[] args) {
		 interface1 obj1= new InterfaceClass();
		 obj1.print();

	}

	@Override
	public void print() {
		System.out.println("Print Method");
		
	}

}
