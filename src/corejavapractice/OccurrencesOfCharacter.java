package corejavapractice;

//String Interview Question: Count the occurrences of a character in a String

public class OccurrencesOfCharacter {

	public static void main(String[] args) {
		String str = "i love coding and testing";
		getCharOccurrences(str, 'o');
		getCharCount(str, 'o');
		getcharCountWithStream(str, "o");

	}

	public static void getcharCountWithStream(String str, String val) {
		long count = str.chars().mapToObj(e -> String.valueOf((char) e)).filter(e -> e.equals(val)).count();
		System.out.println(val + ":" + count);
	}

	public static void getCharCount(String str, char val) {
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) == val) {
				count++;
			}

		}
		if (count > 1) {
			System.out.println(val + ":" + count);
		}
	}

	public static void getCharOccurrences(String str, char val) {
		int count = 0;

		for (char ch : str.toCharArray()) {
			if (ch == val) {
				count++;
			}
		}

		System.out.println(val + ":" + count);

	}

}
