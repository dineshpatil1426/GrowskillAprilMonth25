package interviewquestion;

//Find the second min/max number from an array. Write a method that accepts int array as an argument and returns second or n min/max number from the given array.
public class SecondMaxMinNumOfArray {

	public static void main(String[] args) {
	
		int[] arr= {45,65,98,85,32,56,10,72};
		
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		System.out.println("Min:"+arr[1]+" "+"Max:"+arr[arr.length-2]);
	}

}
