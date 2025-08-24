package interviewquestion;

public class VovelCons {

	public static void main(String[] args) {

		String s = "GrowskillIt";
		String s1 = s.toLowerCase();

		int vovel = 0;
		int consonent = 0;
		char ch = ' ';

		for (int i = 0; i < s1.length(); i++) {
			ch = s1.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'o') {
				vovel++;
			} else {
				consonent++;
			}

		}

		System.out.println("Vovel count is : " + vovel);
		System.out.println("Consonet count is : " + consonent);

	}

}
