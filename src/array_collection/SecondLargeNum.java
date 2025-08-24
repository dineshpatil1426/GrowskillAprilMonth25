package array_collection;

public class SecondLargeNum {

	public static void main(String[] args) {
		
		
		int[] age = {47, 32, 26, 55, 62, 34, 29, 44, 60 ,22};
		
		for(int i=0;i<age.length;i++) {
			for(int j=i+1;j<age.length;j++) {
				if(age[i]>age[j]) {
					int temp=age[i];
					age[i]=age[j];
					age[j]=temp;
				}
			}
			
		}
		//System.out.println(age[1]+" ");
		System.out.println(age[age.length-2]+" ");
		
	

	}

}
