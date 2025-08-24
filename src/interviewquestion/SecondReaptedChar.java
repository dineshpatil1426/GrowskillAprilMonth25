package interviewquestion;

public class SecondReaptedChar {

	public static void main(String[] args) {
		
		String s = "avevaa";
		String s2="";

		String[] arr = s.split("");

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					
					if(!s2.contains(arr[i])) {
						s2=s2+arr[i];
					}
					
				}
			}
		}
		System.out.println(s2.charAt(1));

	}

}
