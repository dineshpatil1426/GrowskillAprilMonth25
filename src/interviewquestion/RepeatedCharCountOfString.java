package interviewquestion;

//String Interview Question: Count the occurrences of a character in a String
public class RepeatedCharCountOfString {

	public static void main(String[] args) {

		String s = "Manas";
		String[] arr = s.split("");
		String s2 = "";
		int count = 1;

		for (int i = 0; i < arr.length; i++) {
			count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i].equals(arr[j])) {
					count++;	
				}
			}
			if (!s2.contains(arr[i])) {
				System.out.println(arr[i] + "=" + count);
				s2 = s2 + arr[i];
			}

		}

	}

}
