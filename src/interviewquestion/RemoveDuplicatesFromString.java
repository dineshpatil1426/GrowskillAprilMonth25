package interviewquestion;

public class RemoveDuplicatesFromString {

	public void RemoveDuplicates(String s) {
		
		String[] arr = s.split("");
		String str2 = "";
		

		for (int i = 0; i < arr.length; i++) {
			if (!str2.contains(arr[i])) {
				str2 = str2 + arr[i];
			}
		}
		System.out.println("String S2 without duplicates: " + str2);
	}

	public static void main(String[] args) {
		RemoveDuplicatesFromString obj = new RemoveDuplicatesFromString();
		String str1 = "HappyNewyear";
		obj.RemoveDuplicates(str1);

	}
}
