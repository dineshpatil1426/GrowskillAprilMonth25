package interviewquestion;

public class DuplicateCharater {

	public static void main(String[] args) {
		
		String s = "avevaa";
		String s2="";

		String[] arr = s.split("");

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					
					if(!s2.contains(arr[i])) {
					System.out.print(arr[i]);
					}
					s2=s2+arr[i];
				}
			}
		}
	}

}
