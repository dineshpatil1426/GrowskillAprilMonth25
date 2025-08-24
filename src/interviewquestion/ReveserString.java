package interviewquestion;

//String reverse. Write a method that will take one string as an argument and will return the reverse version of this string.
public class ReveserString {

	public static void main(String[] args) {
		
		
		String p1="Dinesh";
		String p2="";
		
		for(int i=p1.length()-1;i>=0;i--) {
			char ch=p1.charAt(i);
			p2=p2+ch;
		}
		System.out.println(p2);
		

	}

}
