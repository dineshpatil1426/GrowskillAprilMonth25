package javaprogram;

public class SlitFuncation {

	public static void main(String[] args) {
		
		
		String s = "Manas Java ";

		String[] arr = s.split(" ");
		
		for(int i=arr.length-1; i>=0;i--) {
			System.out.println(arr[i]);
		}
		
		
	}

}
