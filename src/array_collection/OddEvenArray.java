package array_collection;

public class OddEvenArray {

	public static void main(String[] args) {
		
		int even=0;
		int odd=0;
		int[] age = {47, 32, 26, 55, 62, 34, 29, 44, 60 ,22};
		
		
		for(int data:age) {
			if(data%2==0) {
				even++;
			}else {
				odd++;
			}
			
		}
		System.out.println();
		System.out.println();

	}

}
