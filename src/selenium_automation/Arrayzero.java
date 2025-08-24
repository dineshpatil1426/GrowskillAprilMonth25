package selenium_automation;

import java.util.ArrayList;

public class Arrayzero {

	public static void main(String[] args) {

		int[] a = { 1, 2, 3, 0, 4, 5, 0, 23, 0, 79, 30, 6, 0 };

		ArrayList<Integer> a1 = new ArrayList<Integer>();

		for (int i = 0; i < a.length; i++){

			if (a[i] == 0){
				a1.add(a[i]);
			}
		}

		for (int i = 0; i < a.length; i++)
		{
			if (a[i] != 0){

				a1.add(a[i]);
			}

		}

		for (int data : a1){

			System.out.print(data + " ");
		}

	}

}
