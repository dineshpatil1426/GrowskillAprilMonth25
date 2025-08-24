package array_collection;

import java.util.Scanner;

public class ArrayDuplicate {

	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the Size of Array:");
		int size = s1.nextInt();
		System.out.println("Enter the " + size + " of value");
		int[] arr = new int[size];

		// loop to accept data into array
		for (int i = 0; i < size; i++) {
			arr[i] = s1.nextInt();
		}
		s1.close();
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					System.out.print(arr[i]+" ");
				}
			}
		}

	}

}
