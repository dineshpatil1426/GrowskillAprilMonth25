package javaprogram;

class A{
	public void land() {
		System.out.println("land");
	}
}
class b extends A{
	public void house() {
		System.out.println("House");
	}
}

class c extends A{
	public void gold() {
		System.out.println("gold");
	}
}



public class HybridInheritance extends b {
	public void shop() {
		System.out.println("shop");
	}
	

	public static void main(String[] args) {
		
		HybridInheritance obj = new HybridInheritance();
		obj.land();
		obj.house();
		obj.shop();
		c obj1= new c();
		obj1.land();
		obj1.gold();
		
		

	}

}
