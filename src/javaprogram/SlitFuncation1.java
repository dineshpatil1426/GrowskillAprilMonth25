package javaprogram;

public class SlitFuncation1 {

	public static void main(String[] args) {
		
		String s = "Manas Java and Selenium classes";
		String[] arr = s.split(" ");
		
		for(int i=0;i<arr.length;i++) {
			
			String value=arr[i];
			if(value.contains("e")) {
				System.out.println(value);
			}
			
		}

	}

}
