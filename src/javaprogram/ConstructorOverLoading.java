package javaprogram;

public class ConstructorOverLoading {
	
	int x;
	int z;
	
	String x1;
	String z1;
	
	ConstructorOverLoading(int a,int b){
		 x=a;
		 z=b;
		System.out.println(x+" "+z);
	}
	ConstructorOverLoading(String str,String str1){
		 x1=str;
		 z1=str1;
		System.out.println(x+" "+z);
	}
	

	public static void main(String[] args) {
		
		ConstructorOverLoading obj1= new ConstructorOverLoading(10, 20);
		ConstructorOverLoading obj2= new ConstructorOverLoading("Dinesh", "Patil");

	}

}
