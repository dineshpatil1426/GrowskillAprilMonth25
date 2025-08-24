package interviewquestion;

public class EvenIdexCharater {

	public static void main(String[] args) {
		
		
		String s="manasqa";
		String [] arr=s.split("");
		
		//odd Charter
		for(int i=0;i<arr.length;i++) {
			if(i%2!=0) {
				System.out.print(arr[i]);
			}
		}
		System.out.println();
		//Even charter
		for(int i=0; i<arr.length;i++) {
			if(i%2==0) {
				System.out.print(arr[i]);
			}
		}
	
		/*
		for(int i=0;i<s.length();i++) {
			
			if(i%2==0) {
				System.out.print(s.charAt(i));
			}
		}
		*/
		

	}

}
