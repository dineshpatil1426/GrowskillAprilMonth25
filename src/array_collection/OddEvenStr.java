package array_collection;

public class OddEvenStr {

	public static void main(String[] args) {
		
		String str ="Manasqa";
		
		String[] arr=str.split("");
		
		for(int i=0;i<arr.length;i++) {
			if(i% 2==0) {
				System.out.print(arr[i]);
			}
		}
		
	}

}
