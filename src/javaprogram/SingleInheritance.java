package javaprogram;


class Parent2{
	
	public void lands()
	{
		System.out.println("Land");
	}
}


public class SingleInheritance extends Parent2 {
	
	public void gold() {
		System.out.println("gold");
	}

	public static void main(String[] args) {
		
		SingleInheritance obj= new SingleInheritance();
		
		obj.lands();
	}

}
