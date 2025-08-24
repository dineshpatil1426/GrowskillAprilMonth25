package javaprogram;

class GrandParent{
	public void house() {
		System.out.println("House");
	}
}

class parent1 extends GrandParent{
	public void land() {
		System.out.println("Land");
	}
}

public class MultiLevelInheritance extends parent1 {
	
	public void gold() {
		System.out.println("gold");
	}

	public static void main(String[] args) {
		
		MultiLevelInheritance obj1 = new MultiLevelInheritance();
		
		obj1.house();
		obj1.land();
		obj1.gold();
		

	}

}
