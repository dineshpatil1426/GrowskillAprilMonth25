package array_collection;

import java.util.Scanner;

public class ArrayDescending {

	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the Size of Array:");
		int size = s1.nextInt();
		System.out.println("Enter the " + size + "of value");
		int[] arr = new int[size];

		// loop to accept data into array
		for (int i = 0; i < size; i++) {
			arr[i] = s1.nextInt();
		}

		s1.close();

		for (int i = 0; i < size; i++) {
			for (int j = i + 1; j < size; j++) {
				if (arr[i] < arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.print("Descending array is :");
		for(int result: arr) {
			System.out.print(result+" ");
		}

	}

}
