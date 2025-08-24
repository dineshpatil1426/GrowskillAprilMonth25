package array_collection;

import java.util.Scanner;

public class ArrayPractice {

	public static void main(String[] args) {
		
		Scanner s1= new Scanner(System.in);
		System.out.println("Enter the Size of Array:");
		int size=s1.nextInt();
		System.out.println("Enter the "+size+ "of value");
		int [] arr = new int[size];
		
		//loop to accept data into array
		for(int i=0;i<size;i++){
			arr[i]=s1.nextInt();
		}
		
		for(int Result:arr) {
			System.out.print(Result+" ");
		}
		s1.close();
		System.out.println();
		System.out.print("Resvesr in array element:");
		
		for(int i=arr.length-1; i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
		

	}

}
