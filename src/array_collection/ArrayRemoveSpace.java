package array_collection;

public class ArrayRemoveSpace {

	public static void main(String[] args) {
	
		String str ="java is object oriented Programing language";
		
		String str1="";
		
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)!= ' ') {
				str1=str1+str.charAt(i);
			}
		}
		System.out.println(str1);
		
	}

}
