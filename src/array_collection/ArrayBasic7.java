package array_collection;

public class ArrayBasic7 {

	public static void main(String[] args) {
		
		int [] arr= {4,2,7,1};
		//op:2,3,5,8
		
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			
		}
		for(int data: arr) {
			System.out.println(data+1+" ");
		}
	}

}
