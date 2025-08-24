package ooops_cancept;

class parent2{
	public void land() {
		System.out.println("land");
	}
	public void gold() {
		System.out.println("gold");
	}
}
class child1 extends parent2{
	public void shares() {
		System.out.println("shares");
	}
}

public class ChildHierarchical extends parent2 {
	public void house() {
		System.out.println("house");
	}
	
	
	public static void main(String[] args) {
		
		
		ChildHierarchical obj= new ChildHierarchical();
		child1 ch= new child1();
		ch.land();
		ch.gold();
		ch.shares();
		obj.land();
		obj.gold();
		obj.house();

	}

}
