package newpackage;

import javaprogram.AccessSpecifierNonStaticVar3;

public class AccessSpecifierNonStaticVarDiffPack5 {
	
	/*
	public static void  m1(int ab) {
		
		int sum=ab+ab;
		System.out.println(sum);
	}
*/
	public static void main(String[] args) {
		
		AccessSpecifierNonStaticVar3 obj= new AccessSpecifierNonStaticVar3();
		
		System.out.println(obj.a);
		
		//m1(obj.a);

	}

}
