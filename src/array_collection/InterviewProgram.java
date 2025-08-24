package array_collection;

public class InterviewProgram {
	
	
	public static void pair(int sum) {
		
		/*op: total sum of 20 in array
		7 13
		11 9
		8 12*/
		
		
		int[] arr = {4, 5, 7, 11, 9, 13, 8, 12};
		for(int i=0;i<arr.length; i++) {
			for(int j=i+1;j<arr.length;j++) {
				 
				 if(arr[i]+arr[j]==sum) {
					 System.out.println(arr[i]+" "+arr[j]);
				 }
				
			}
		}
	}

	public static void main(String[] args) {
		pair(20);

	}

}
