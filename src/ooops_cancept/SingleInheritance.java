package ooops_cancept;

class Parent {
	public void land() {
		System.out.println("Land");
	}
}

public class SingleInheritance extends Parent {

	public void gold() {
		System.out.println("Gold");
	}

	public static void main(String[] args) {
		SingleInheritance obj= new SingleInheritance();
		obj.land();
		obj.gold();
	}

}
