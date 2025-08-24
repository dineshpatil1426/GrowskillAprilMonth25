package array_collection;

public class SumOfArray {

	public static void main(String[] args) {
			
		int [] arr= {11,15,25,62,88,90,77,99};
		String [] arr2= {"Dinesh","Hitesh","Chetan","Mukesh","Guarav"};
		
		System.out.println(arr2[0]);
		
		for(int data: arr) {
			System.out.print(data+" ");
		}
		
		System.out.println();
		int sum=0;
		for(int i:arr) {
			sum+=i;
		}
		/*
		for (int i=0; i <arr.length; i++) {
			sum+=arr[i];
		}*/
		System.out.println(sum);
		
		int avg=sum/arr.length;
		System.out.println(avg);
		
		
		
	}

}
