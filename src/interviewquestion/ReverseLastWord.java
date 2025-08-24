package interviewquestion;


//Input : I Love Java Programming
// output : I Love Java gnimmargorP
public class ReverseLastWord {

	public static void main(String[] args) {

		String str = "I Love Java Programming ";

		String[] arr = str.split(" ");
		String str1="";
		for (int i = 0; i < arr.length; i++) {
			boolean isflag = false;
			if (arr[3].equals(arr[i])) {
				isflag = true;
				str1=arr[i];
				for (int j=str1.length()-1; j>= 0; j--) {
					System.out.print(str1.charAt(j));
				}
			}

			if (!isflag) {
				System.out.print(arr[i] + " ");
			}
		}

	}

}
