package interviewquestion;

public class ArrayInterview1 {

	public static void main(String[] args) {

		int[] arr = { 4, 5, 6, 2 };
		
		//OP: {13, 12, 11, 15}
		
		// Chat GPT Login 
		int [] result= new int [arr.length];
		
		for(int i=0;i<arr.length;i++) {
			result[i]=17-arr[i];
		}
		
		
		for (int val : result) {
            System.out.print(val + " ");
        }
		
		
		// My Logic For Long time 
		/*
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					int temp = 0;
					for (int k = 0; k < arr.length; k++) {
						if (arr[k] != arr[i]) {
							temp = temp + arr[k];
						}
					}
					System.out.print(temp);
				}
			}

		}
*/
	}

}
