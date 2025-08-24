package interviewquestion;

//Max/min number from an array. Write a method that will accept an array of int as an argument and it returns the max/min number from a given array.

public class MaxMinNumOfArray {

	public static void main(String[] args) {
		
		int[] arr= {45,65,98,85,32,56,10,72};
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]<arr[j]) {
					
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				
			}
			
		}
		System.out.println("Max : "+arr[0]+" " +" Min: "+ arr[arr.length-1]);

	}

}
