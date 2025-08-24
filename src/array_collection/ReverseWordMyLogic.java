package array_collection;

public class ReverseWordMyLogic {

	public static String reverseWords(String input) {
		if (input == null || input.isEmpty()) {
			return input;
		}

		// Split the string by spaces
		String[] words = input.trim().split("\\s+");

		// Use StringBuilder to reverse the word order
		StringBuilder reversed = new StringBuilder();

		for (int i = words.length - 1; i >= 0; i--) {
			reversed.append(words[i]);

			if (i != 0) {
				reversed.append(" ");
			}
		}

		return reversed.toString();
	}

	public static void main(String[] args) {

		String sentence = "Dinesh patil";
		String result = reverseWords(sentence);

		System.out.println("Original: " + sentence);
		System.out.println("Reversed: " + result);

	}

}
