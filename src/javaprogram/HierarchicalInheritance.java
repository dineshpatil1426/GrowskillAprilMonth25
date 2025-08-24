package javaprogram;


class Parent3{
	public void Land() {
		System.out.println("land");
	}
}
class child1 extends Parent3{
	public void house() {
		System.out.println("House");
	}
	
}

public class HierarchicalInheritance extends Parent3 {
	
	public void gold() {
		System.out.println("gold");
	}

	public static void main(String[] args) {
		
		HierarchicalInheritance obj3= new HierarchicalInheritance();
		obj3.Land();
		obj3.gold();
		child1 chd1 = new child1();
		chd1.Land();
		chd1.house();
		
	}

}
