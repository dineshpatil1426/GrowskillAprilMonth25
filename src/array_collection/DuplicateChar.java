package array_collection;

public class DuplicateChar {

	public static void main(String[] args) {
		
		String s="aveva";
		
		String[] arr=s.split("");
		
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].equals(arr[j])) {
					System.out.print(arr[i]);
				}
			}
			
		}

	}

}
