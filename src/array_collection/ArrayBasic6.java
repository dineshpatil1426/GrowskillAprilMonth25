package array_collection;

public class ArrayBasic6 {

	public static void main(String[] args) {
		
		int[] age = {47, 32, 26, 51, 62, 34, 29, 44,60};
		
		for(int result: age) {
			
			if(result%5==0) {
				break;
				//continue;
			}
			System.out.println(result+" ");
		}

	}

}
