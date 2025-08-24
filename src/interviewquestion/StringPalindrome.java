package interviewquestion;


//String palindrome. A palindrome is a word, phrase, number, or sequence of words that reads the same backward as forward.
public class StringPalindrome {

	public static void main(String[] args) {
		
		String str1="aba";
		String rev="";
		
		for(int i=str1.length()-1;i>=0;i--) {
			rev=rev+str1.charAt(i);
		}
		
		if(str1.equals(rev)) {
			System.out.println("it's palidrom String");
		}else {
			System.out.println("it's not palidrom String");
		}
	}

}
