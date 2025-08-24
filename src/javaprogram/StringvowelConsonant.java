package javaprogram;

public class StringvowelConsonant {

	public static void main(String[] args) {
		
		String s = "GrowSkill IT"; 
		int vowel = 0, cons = 0;
		s = s.replaceAll(" ", "");
		for(int i = 0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(Character.isLetter(ch)) {
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
					vowel++;
				} else {
					cons++;
				}
			}
		}
		System.out.println(vowel);
		System.out.println(cons);

	}

}
