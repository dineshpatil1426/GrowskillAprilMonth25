package array_collection;

public class ArrayBasic4 {

	public static void main(String[] args) {
		
		int[] age = {40, 32, 26, 51, 62, 34, 29, 44,60};
		int sum=0;
		/*
		for(int i=0;i<age.length;i++) {
			sum+=age[i];
		}
		*/
		for(int date:age) {
			sum+=date;
		}
		
		System.out.println("Sum of age "+sum);
		
		int avg=sum/age.length;
		
		System.out.println("Average of " +avg);



	}

}
