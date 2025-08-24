
package interviewquestion;

public class InterviewQ5 {

	public static void main(String[] args) {

		int[] arr1 = { 10, 20, 0, 5, 0, 88, 0, 10, 0 };
		int[] arr2 = new int[arr1.length];
		int j=0;
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]==0) {
				arr2[j]=arr1[i];
				j++;
			}
		}
		
		for(int i=0;i<arr1.length;i++) {
			if(arr1[i]!=0) {
				arr2[j]=arr1[i];
				j++;
			}
		}
		
		for(int data:arr2) {
			System.out.print(data+" ");
		}

	}

}
