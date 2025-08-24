package javaprogram;


public class MethodOverloading extends simple  {
	
	 public void calculator1(Double a,int b) {
		 double c=a+b;
		 System.out.println(c);
	 }
	
	public static void main(String[] args) {
	
		MethodOverloading obj = new MethodOverloading();
		//obj.calculator2(10, 20);
		//obj.calculator(50, 50, 5);
		obj.calculator1(10.5, 5);

		
	}
	
	

}

class simple {
	public void calculator1(Double a,int b,int d) {
		 double c=a+b+d;
		 System.out.println(c);
	 }
}
