package interviewquestion;

/*
	Public Sapient QA Interview Question (3-5 yrs)
	Write a Java program to move all zeros to the left in the array
	int[] arr = {1, 3, 0, 6, 0, 7, 0, 8, 9};
 */
public class InterviewQ1 {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 0, 5, 0, 88, 0, 10, 0 };		
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
					}
				}
			System.out.print(arr[i]);
			System.out.print(",");
			}
			
	}

}
