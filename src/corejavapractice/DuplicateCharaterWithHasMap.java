package corejavapractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

//How to Print count of duplicate characters from String? || #Hackerrank
public class DuplicateCharaterWithHasMap {

	public static void main(String[] args) {
		printDuplicateCharater("A");
		printDuplicateCharater("");
		printDuplicateCharater(null);
		printDuplicateCharater("java");
		printDuplicateCharater("Naveen");
		printDuplicateCharater("tomorrow");
		printDuplicateCharater("tesla");
		printDuplicateCharater("100");
		printDuplicateCharater("007 james bond");
		printDuplicateCharater(" ");

	}

	public static void printDuplicateCharater(String str) {

		if (str == null) {
			System.out.println("string is Null");
			return;
		}
		if (str.isEmpty()) {
			System.out.println("String is Empty");
			return;
		}
		if (str.length() == 1) {
			System.out.println("single Char string");
		}

		char[] words = str.toCharArray();
		Map<Character, Integer> charMap = new HashMap<Character, Integer>();

		for (Character ch : words) {
			if (charMap.containsKey(ch)) {
				charMap.put(ch, charMap.get(ch) + 1);
			} else {
				charMap.put(ch, 1);
			}
		}

		// Print the map

		Set<Map.Entry<Character, Integer>> entrySet = charMap.entrySet();
		for (Map.Entry<Character, Integer> entry : entrySet) {
			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}
		}
	}

}
