package array_collection;


public class ArrayBasic5 {

	public static void main(String[] args) {
		
		int[] age = {40, 32, 26, 51, 62, 34, 29, 44,60};
		
		for(int data : age ) {
			
			if(data!=34 && data!=44) {
				System.out.println(data);
			}
			
			
		}
		
	}

}
