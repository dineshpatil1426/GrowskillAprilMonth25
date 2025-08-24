package interviewquestion;

// Write a program to merge two sorted arrays.
//Input: a[] = {1,3,5,7,9} b[]={2,4,6,8}
//Output: C[]={1,2,3,4,5,6,7,8,9}

public class MergeTwoSortedArray {

	public static void main(String[] args) {
		
		int[] a={1,3,5,7,9};
		int[] b={2,4,6,8};
		int[] c= new int[a.length +b.length];
		
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[a.length+i]=b[i];
		}
		
		/* short cut
		System.arraycopy(a, 0, c, 0, a.length);
		System.arraycopy(b, 0, c, a.length, b.length);
		*/
		for(int i=0;i<c.length;i++) {
			for(int j=i+1;j<c.length;j++) {
				if(c[i]>c[j]) {
					int temp=c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
			System.out.print(c[i]+" ");
		}
		

	}

}
