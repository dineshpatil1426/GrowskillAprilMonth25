package ooops_cancept;


class GrandParent{
	public void land() {
		System.out.println("Land");
	}
}
class parent1 extends GrandParent{
	public void gold() {
		System.out.println("gold");
	}
}

public class MultiLevelInheritance extends parent1 {
	
	public void shares() {
		System.out.println("shares");
	}

	public static void main(String[] args) {
		
		MultiLevelInheritance obj= new MultiLevelInheritance();
		obj.land();
		obj.gold();
		obj.shares();
	}

}
